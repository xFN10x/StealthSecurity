package fn10.mods.stealthsecurity.reg;

import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.data.loading.DatagenModLoader;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.jspecify.annotations.NonNull;

import java.util.ArrayList;
import java.util.function.Function;

import static fn10.mods.stealthsecurity.StealthSecurity.MODID;

public class SSItems {
    public static ArrayList<DeferredItem<BlockItem>> simpleBlockItems = null;

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);

    public static void reg(IEventBus bus) { ITEMS.register(bus); }

    //-------------------------------------------

    protected static @NonNull DeferredItem<BlockItem> regSimpleBlockItem(String name, DeferredBlock<? extends Block> block) {
        DeferredItem<BlockItem> item = ITEMS.registerSimpleBlockItem(name, block);
        if (DatagenModLoader.isRunningDataGen()) {
            if (simpleBlockItems == null) simpleBlockItems = new ArrayList<>();
            simpleBlockItems.add(item);
        }
        return item;
    }


}