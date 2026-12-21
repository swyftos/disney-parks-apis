package com.allegion.accesssdk.models.requests;

import com.allegion.accesssdk.enums.CacheBehavior;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/allegion/accesssdk/models/requests/RetrieveRightsRequest;", "", "cacheBehavior", "Lcom/allegion/accesssdk/enums/CacheBehavior;", "(Lcom/allegion/accesssdk/enums/CacheBehavior;)V", "getCacheBehavior", "()Lcom/allegion/accesssdk/enums/CacheBehavior;", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class RetrieveRightsRequest {

    @NotNull
    private final CacheBehavior cacheBehavior;

    public RetrieveRightsRequest(@NotNull CacheBehavior cacheBehavior) {
        Intrinsics.checkNotNullParameter(cacheBehavior, "cacheBehavior");
        this.cacheBehavior = cacheBehavior;
    }

    @NotNull
    public final CacheBehavior getCacheBehavior() {
        return this.cacheBehavior;
    }
}
