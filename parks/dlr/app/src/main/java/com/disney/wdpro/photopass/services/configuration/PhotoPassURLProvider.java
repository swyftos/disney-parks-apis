package com.disney.wdpro.photopass.services.configuration;

import com.google.ar.core.ImageMetadata;
import kotlin.Deprecated;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\bf\u0018\u00002\u00020\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u00038'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00038'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0014\u0010\b\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005R\u0014\u0010\n\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0005R\u0014\u0010\f\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0005¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/photopass/services/configuration/PhotoPassURLProvider;", "", "photoPassServiceUrl", "", "getPhotoPassServiceUrl", "()Ljava/lang/String;", "photoPassV2ServiceUrl", "getPhotoPassV2ServiceUrl", "photoPassEzPrintsUrl", "getPhotoPassEzPrintsUrl", "photoPassBaseServiceUrl", "getPhotoPassBaseServiceUrl", "lexVASBaseServiceUrl", "getLexVASBaseServiceUrl", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public interface PhotoPassURLProvider {
    @Nullable
    String getLexVASBaseServiceUrl();

    @Nullable
    String getPhotoPassBaseServiceUrl();

    @Nullable
    String getPhotoPassEzPrintsUrl();

    @Deprecated(message = "Eventually this needs to be replaced with photoPassServiceUrl but we need confirmation from Services first")
    @Nullable
    String getPhotoPassServiceUrl();

    @Deprecated(message = "Eventually this needs to be replaced with photoPassServiceUrl but we need confirmation from Services first")
    @Nullable
    String getPhotoPassV2ServiceUrl();
}
