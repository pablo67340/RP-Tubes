package com.rptubes.tube;

import net.minecraft.world.item.DyeColor;

//? if forgelike {
/**
 * RedPower paint palette: 0 = unpainted, 1-16 = vanilla dye metadata + 1.
 * RGB values match OG RenderTube / GuiSorter swatches.
 */
public final class PaintColors {
//?} else {
/*/^*
 * RedPower paint palette: 0 = unpainted, 1-16 = vanilla dye id + 1.
 * RGB values match OG RenderTube / GuiSorter swatches.
 ^/
public final class PaintColors {
*///?}
    public static final int[] RGB = {
            0xFFFFFF, 0xFF8000, 0xFF00FF, 0x6C6CFF, 0xFFFF00, 0x00FF00, 0xFF6666, 0x535353,
            0x939393, 0x00FFFF, 0x8000FF, 0x0000FF, 0x4F2100, 0x008000, 0xFF0000, 0x1F1F1F
    };

    // Base colours the *_paint overlay textures were made against, and how much dye shows over them.
    private static final int TUBE_BASE = 0xE4951E;
    private static final int MAG_BASE = 0x3C3355;
    private static final float PAINT_MIX = 0.6f;

    private PaintColors() {
    }

    //? if fabric && >=1.20.6 {
    /*public static int rgb(int paint) {
    *///?} else {
    /** Packed 0xRRGGBB for paint 1-16, or white if unpainted. */
    public static int rgb(int paint) {
    //?}
        if (paint <= 0 || paint > 16) {
            return 0xFFFFFF;
        }
        return RGB[paint - 1];
    }

    /**
     * Tint for the tube paint overlay. The overlay textures are greyscale relative to the tube's
     * base colour, so unpainted tubes keep their normal look and paint blends the dye over it.
     */
    public static int tubeTint(int paint, boolean mag) {
        int base = mag ? MAG_BASE : TUBE_BASE;
        if (paint <= 0 || paint > 16) {
            return base;
        }
        int dye = RGB[paint - 1];
        int out = 0;
        for (int shift = 16; shift >= 0; shift -= 8) {
            int b = (base >> shift) & 0xFF;
            int d = (dye >> shift) & 0xFF;
            out |= Math.round(b + (d - b) * PAINT_MIX) << shift;
        }
        return out;
    }

    public static int fromDye(DyeColor dye) {
        return dye == null ? 0 : dye.getId() + 1;
    }
}
