package fn10.mods.stealthsecurity.reg;

import fn10.mods.stealthsecurity.content.items.TargetFiniraniumSensor;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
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
    public static ArrayList<DeferredItem<? extends Item>> simpleItems = null;

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);

    public static final DeferredItem<TargetFiniraniumSensor> TARGET_FINIRANIUM_SENSOR = regSimpleItem("target_finiranium_sensor", TargetFiniraniumSensor::new);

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

    protected static <T extends Item> @NonNull DeferredItem<T> regSimpleItem(String name, Function<Item.Properties, ? extends T> sup) {
        DeferredItem<T> item = ITEMS.registerItem(name, sup);
        if (DatagenModLoader.isRunningDataGen()) {
            if (simpleItems == null) simpleItems = new ArrayList<>();
            simpleItems.add(item);
        }
        return item;
    }


}