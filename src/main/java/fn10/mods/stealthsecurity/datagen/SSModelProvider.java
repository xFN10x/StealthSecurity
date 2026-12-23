package fn10.mods.stealthsecurity.datagen;

import fn10.mods.stealthsecurity.reg.SSBlocks;
import fn10.mods.stealthsecurity.reg.SSItems;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ModelLocationUtils;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;

import static fn10.mods.stealthsecurity.StealthSecurity.MODID;

public class SSModelProvider extends ModelProvider {
    public SSModelProvider(PackOutput output) {
        super(output, MODID);
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        for (DeferredBlock<? extends Block> simpleBlock : SSBlocks.simpleBlocks) {
            Block block = simpleBlock.get();
            blockModels.createTrivialCube(block);
            blockModels.registerSimpleItemModel(block, ModelLocationUtils.getModelLocation(block));
        }

        for (DeferredItem<? extends Item> simpleBlock : SSItems.simpleItems) {
            Item block = simpleBlock.get();
            blockModels.registerSimpleFlatItemModel(block);
        }
    }
}
