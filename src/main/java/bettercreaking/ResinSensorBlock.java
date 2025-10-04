package bettercreaking;

import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.util.Identifier;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.BlockView;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public class ResinSensorBlock extends Block {
    protected static BooleanProperty ACTIVATED = BooleanProperty.of("activated");

    public static final Identifier ID = Identifier.of("bettercreaking", "resin_sensor");
    public static final ResinSensorBlock resin_sensor = Registry.register(Registries.BLOCK, ID, new ResinSensorBlock());
    public static final Item resin_sensor_ITEM = Registry.register(Registries.ITEM, ID, new BlockItem(resin_sensor,
            new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, ID))));

    public static void init() {}

    public ResinSensorBlock() {
        super(AbstractBlock.Settings.copy(Blocks.PALE_OAK_WOOD).registryKey(RegistryKey.of(RegistryKeys.BLOCK, ID)).requiresTool());
        setDefaultState(getDefaultState().with(ACTIVATED, true));
    }

    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        ACTIVATED = BooleanProperty.of("activated");
        builder.add(ACTIVATED);
    }

    @Override
    public void onPlaced(World world, BlockPos pos, BlockState state, @Nullable LivingEntity placer, ItemStack itemStack) {
        world.scheduleBlockTick(pos, this, 20);
    }

    @Override
    protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
        world.scheduleBlockTick(pos, this, 20);
        boolean activated = state.get(ACTIVATED);
        for (PlayerEntity player : world.getPlayers()) {
            if (player.isSpectator() // No spectator
                    || player.squaredDistanceTo(pos.getX(), pos.getY(), pos.getZ()) > 4096 // Within 64 blocks
                    || !LivingEntity.NOT_WEARING_GAZE_DISGUISE_PREDICATE.test(player) // Not wearing a pumpkin
                    || player.getRotationVec(1.0F).normalize().dotProduct(pos.toCenterPos().subtract(player.getEyePos()).normalize()) <= 0.5 // Looking at the block
                    || world.raycast(new RaycastContext(player.getEyePos(), pos.toCenterPos().subtract(player.getRotationVec(1.0F).normalize()), RaycastContext.ShapeType.VISUAL, RaycastContext.FluidHandling.NONE, player))
                    .getType() != HitResult.Type.MISS) // Nothing in between
                continue;

            if (!activated) world.setBlockState(pos, state.with(ACTIVATED, true));
            return;
        }
        if (activated) world.setBlockState(pos, state.with(ACTIVATED, false));
    }

    @Override
    protected boolean emitsRedstonePower(BlockState state) {
        return true;
    }

    @Override
    protected int getWeakRedstonePower(BlockState state, BlockView world, BlockPos pos, Direction direction) {
        return state.get(ACTIVATED)? 15 : 0;
    }
}