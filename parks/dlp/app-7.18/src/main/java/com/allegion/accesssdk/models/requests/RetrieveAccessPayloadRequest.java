package com.allegion.accesssdk.models.requests;

import com.allegion.accesssdk.enums.CacheBehavior;
import com.allegion.accesssdk.models.BLERight;
import com.allegion.accesssdk.models.PayloadRequestMetadata;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/allegion/accesssdk/models/requests/RetrieveAccessPayloadRequest;", "", "right", "Lcom/allegion/accesssdk/models/BLERight;", "payloadRequestMetadata", "", "Lcom/allegion/accesssdk/models/PayloadRequestMetadata;", "cacheBehavior", "Lcom/allegion/accesssdk/enums/CacheBehavior;", "(Lcom/allegion/accesssdk/models/BLERight;[Lcom/allegion/accesssdk/models/PayloadRequestMetadata;Lcom/allegion/accesssdk/enums/CacheBehavior;)V", "getCacheBehavior", "()Lcom/allegion/accesssdk/enums/CacheBehavior;", "getPayloadRequestMetadata", "()[Lcom/allegion/accesssdk/models/PayloadRequestMetadata;", "[Lcom/allegion/accesssdk/models/PayloadRequestMetadata;", "getRight", "()Lcom/allegion/accesssdk/models/BLERight;", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class RetrieveAccessPayloadRequest {

    @NotNull
    private final CacheBehavior cacheBehavior;

    @NotNull
    private final PayloadRequestMetadata[] payloadRequestMetadata;

    @NotNull
    private final BLERight right;

    public RetrieveAccessPayloadRequest(@NotNull BLERight bLERight, @NotNull PayloadRequestMetadata[] payloadRequestMetadataArr, @NotNull CacheBehavior cacheBehavior) {
        Intrinsics.checkNotNullParameter(bLERight, "right");
        Intrinsics.checkNotNullParameter(payloadRequestMetadataArr, "payloadRequestMetadata");
        Intrinsics.checkNotNullParameter(cacheBehavior, "cacheBehavior");
        this.right = bLERight;
        this.payloadRequestMetadata = payloadRequestMetadataArr;
        this.cacheBehavior = cacheBehavior;
    }

    @NotNull
    public final BLERight getRight() {
        return this.right;
    }

    @NotNull
    public final PayloadRequestMetadata[] getPayloadRequestMetadata() {
        return this.payloadRequestMetadata;
    }

    @NotNull
    public final CacheBehavior getCacheBehavior() {
        return this.cacheBehavior;
    }
}
