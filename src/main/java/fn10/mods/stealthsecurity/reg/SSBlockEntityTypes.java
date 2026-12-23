package fn10.mods.stealthsecurity.reg;

import fn10.mods.stealthsecurity.content.blockentities.EndSickeningBlockEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.Set;
import java.util.function.Supplier;
import java.util.stream.Collectors;

import static fn10.mods.stealthsecurity.StealthSecurity.MODID;

public class SSBlockEntityTypes {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITY_TYPES = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, MODID);

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<EndSickeningBlockEntity>>
            END_SICKENING_BLOCK_ENTITY = regSimple("end_sickening_tile",
            EndSickeningBlockEntity::new,
            () -> SSBlocks.endSickeningBlock.stream().map((v) -> v.get()).collect(Collectors.toSet()));

    public static void reg(IEventBus bus) {
        BLOCK_ENTITY_TYPES.register(bus);
    }

    public static <T extends BlockEntity> DeferredHolder<BlockEntityType<?>, BlockEntityType<T>> regSimple(String name, BlockEntityType.BlockEntitySupplier<T> blockEntity, Supplier<Set<Block>> validBlocks) {
        return BLOCK_ENTITY_TYPES.register(name, () -> new BlockEntityType<>(blockEntity, validBlocks.get()));
    }
}
