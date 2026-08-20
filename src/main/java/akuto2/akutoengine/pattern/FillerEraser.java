package akuto2.akutoengine.pattern;

import net.minecraft.item.ItemStack;

import akuto2.akutoengine.tiles.TileFillerEX;

public class FillerEraser extends FillerPatternCore {

    public FillerEraser() {
        super(1);
    }

    @Override
    public boolean iteratePattern(TileFillerEX fillerEX, ItemStack stack) {
        return erase(fillerEX, stack);
    }

    @Override
    public void initialize(TileFillerEX fillerEX) {
        super.initialize(fillerEX);
        fillerEX.cy = fillerEX.ey;
        fillerEX.setPower(24, 256);
    }
}
