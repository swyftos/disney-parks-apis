package com.allegion.accesssdk.models.responses;

import com.allegion.accesssdk.models.BLERight;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005R\u0019\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/allegion/accesssdk/models/responses/RetrieveRightsResponse;", "", "rights", "", "Lcom/allegion/accesssdk/models/BLERight;", "([Lcom/allegion/accesssdk/models/BLERight;)V", "bleRights", "getBleRights", "()[Lcom/allegion/accesssdk/models/BLERight;", "[Lcom/allegion/accesssdk/models/BLERight;", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class RetrieveRightsResponse {

    @NotNull
    private final BLERight[] bleRights;

    public RetrieveRightsResponse(@NotNull BLERight[] bLERightArr) {
        Intrinsics.checkNotNullParameter(bLERightArr, "rights");
        this.bleRights = bLERightArr;
    }

    @NotNull
    public final BLERight[] getBleRights() {
        return this.bleRights;
    }
}
