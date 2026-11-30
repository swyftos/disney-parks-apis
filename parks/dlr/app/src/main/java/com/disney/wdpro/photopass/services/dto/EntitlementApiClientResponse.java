package com.disney.wdpro.photopass.services.dto;

import com.google.ar.core.ImageMetadata;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/EntitlementApiClientResponse;", "", "<init>", "()V", "entitlements", "", "Lcom/disney/wdpro/photopass/services/dto/EntitlementResponse;", "getEntitlements", "()Ljava/util/List;", "setEntitlements", "(Ljava/util/List;)V", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final class EntitlementApiClientResponse {

    @NotNull
    private List<EntitlementResponse> entitlements = CollectionsKt.emptyList();

    @NotNull
    public final List<EntitlementResponse> getEntitlements() {
        return this.entitlements;
    }

    public final void setEntitlements(@NotNull List<EntitlementResponse> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.entitlements = list;
    }
}
