package io.szktas.uef_compat.mixin;

import cn.mcmod_mmf.mmlib.client.model.pojo.BedrockModelPOJO;
import net.minecraft.client.model.geom.PartPose;
import net.tracen.umapyoi.client.model.UmaPlayerModel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(UmaPlayerModel.class)
public class UmaPlayerModelMixin {
    @Inject(method = "loadModel",
            at = @At(
                    value = "INVOKE",
                    target = "Lcn/mcmod_mmf/mmlib/client/model/BedrockHumanoidModel;loadModel(Lcn/mcmod_mmf/mmlib/client/model/pojo/BedrockModelPOJO;)V",
                    shift = At.Shift.AFTER,
                    remap = false
            ),
            remap = false
    )
    public void injectAfterLoadModelInSuper(BedrockModelPOJO pojo, CallbackInfo ci) {
        UmaPlayerModel<?> zThis = (UmaPlayerModel<?>) (Object) this;

        zThis.getModelMap().values().forEach(p -> p.setInitialPose(PartPose.offsetAndRotation(
                p.x,
                p.y,
                p.z,
                p.xRot,
                p.yRot,
                p.zRot
        )));
    }
}
