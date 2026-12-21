package fn10.mods.stealthsecurity.reg;

import fn10.mods.stealthsecurity.content.blocks.EndSickeningBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.data.loading.DatagenModLoader;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.jspecify.annotations.NonNull;

import java.util.HashMap;
import java.util.HashSet;
import java.util.function.Function;

import static fn10.mods.stealthsecurity.StealthSecurity.MODID;

public class SSBlocks {
    public static HashSet<DeferredBlock<? extends Block>> simpleBlocks = null;
    public static HashSet<DeferredBlock<? extends EndSickeningBlock>> endSickeningBlock = new HashSet<>();
    public static HashMap<String, DeferredBlock<? extends Block>> blockLangs = null;

    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MODID);


    public static DeferredBlock<EndSickeningBlock>
            FINIRANIUM_BLOCK = regSimpleFini("finiranium_block", "Finiranium Block",100),
            FINIRANIUM_ORE = regSimpleFini("finiranium_ore", "Finiranium Ore", 40);


    public static void reg(IEventBus bus) { BLOCKS.register(bus); }

    //-------------------------------------------

    private static <T extends Block> @NonNull DeferredBlock<T> regSimple(String id, String name, Function<BlockBehaviour.Properties, T> supp) {
        DeferredBlock<T> block = BLOCKS.registerBlock(id, supp);
        if (DatagenModLoader.isRunningDataGen()) {
            if (simpleBlocks == null) simpleBlocks = new HashSet<>();
            simpleBlocks.add(block);

            if (blockLangs == null) blockLangs = new HashMap<>();
            blockLangs.put(name,block);
        }
        SSItems.regSimpleBlockItem(id, block);

        return block;
    }
    private static @NonNull DeferredBlock<EndSickeningBlock> regSimpleFini(String id, String name, long buildup) {
        DeferredBlock<EndSickeningBlock> returning = regSimple(id, name, EndSickeningBlock::new);
        endSickeningBlock.add(returning);
        return returning;
    }
}
