package io.szktas.uef_compat.adapter;

import io.szktas.uef_compat.client.model.UmaModelTransformer;
import net.minecraft.resources.ResourceLocation;

public interface IArmatureOverride {
    boolean umapyoi$getDoReplaceMesh();
    void umapyoi$setDoReplaceMesh(boolean setval);
    UmaModelTransformer.UmaMesh umapyoi$getMeshReplace();
    void umapyoi$setMeshReplace(UmaModelTransformer.UmaMesh setval);
    void umapyoi$setTexture(ResourceLocation location);
    void umapyoi$setEmissiveTexture(ResourceLocation location);
    ResourceLocation umapyoi$getTexture();
    ResourceLocation umapyoi$getEmissiveTexture();
}
