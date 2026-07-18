/*
 * Copyright (c) 2026 GeyserMC. http://geysermc.org
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in
 * all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN
 * THE SOFTWARE.
 *
 * @author GeyserMC
 * @link https://github.com/GeyserMC/Geyser
 */

package org.geysermc.geyser.translator.collision;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.geysermc.geyser.translator.collision.fixes.BambooCollision;
import org.junit.jupiter.api.Test;

public class BambooCollisionTest {

    /**
     * Expected values were computed independently with vanilla's offset algorithm
     * ({@code Mth#getSeed} + {@code BlockBehaviour.OffsetType#XZ} clamped to bamboo's 0.125 maximum), including
     * Java's int overflow and float division semantics. They must match bit-for-bit, since any deviation from the
     * server's collision box position can make the server reject movement near bamboo.
     */
    @Test
    public void testJavaBambooOffsets() {
        assertOffsets(0, 0, -0.125, -0.125);
        assertOffsets(1, 0, 0.11666667461395264, -0.01666666567325592);
        assertOffsets(0, 1, -0.125, 0.083333343267440796);
        assertOffsets(-1, -1, -0.083333328366279602, -0.083333328366279602);
        assertOffsets(7, -3, -0.083333328366279602, -0.125);
        assertOffsets(100, -100, 0.125, -0.083333328366279602);
        assertOffsets(-557, 665, 0.125, -0.11666665971279144);
        assertOffsets(-556, 664, -0.125, -0.083333328366279602);
        assertOffsets(-558, 666, 0.11666667461395264, 0.016666680574417114);
        assertOffsets(123456, -654321, -0.125, -0.083333328366279602);
        // Large coordinates, where the int overflow in the X term of the position seed matters
        assertOffsets(30000000, 30000000, -0.049999997019767761, 0.11666667461395264);
        assertOffsets(-30000000, 12550820, 0.11666667461395264, 0.125);
    }

    private void assertOffsets(int x, int z, double expectedX, double expectedZ) {
        assertEquals(expectedX, BambooCollision.getOffsetX(x, z), "X offset at x=" + x + " z=" + z);
        assertEquals(expectedZ, BambooCollision.getOffsetZ(x, z), "Z offset at x=" + x + " z=" + z);
    }
}
