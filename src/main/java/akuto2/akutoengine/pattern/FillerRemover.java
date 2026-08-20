package akuto2.akutoengine.pattern;

import net.minecraft.item.ItemStack;

import akuto2.akutoengine.tiles.TileFillerEX;

public class FillerRemover extends FillerPatternCore {

    public FillerRemover() {
        super(2);
    }

    @Override
    public boolean iteratePattern(TileFillerEX fillerEX, ItemStack stack) {
        return emptyDU(fillerEX, stack);
    }

    @Override
    public void initialize(TileFillerEX fillerEX) {
        fillerEX.initRotationPosition();
        fillerEX.setPower(32, 2);
    }
}
