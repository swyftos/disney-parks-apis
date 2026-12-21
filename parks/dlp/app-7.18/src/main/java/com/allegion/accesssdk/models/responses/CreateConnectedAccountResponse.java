package com.allegion.accesssdk.models.responses;

import com.allegion.accesssdk.models.ConnectedAccountCore;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\b\u0010\u000e\u001a\u00020\u000fH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/allegion/accesssdk/models/responses/CreateConnectedAccountResponse;", "", "connectedAccountCore", "Lcom/allegion/accesssdk/models/ConnectedAccountCore;", "(Lcom/allegion/accesssdk/models/ConnectedAccountCore;)V", "getConnectedAccountCore", "()Lcom/allegion/accesssdk/models/ConnectedAccountCore;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class CreateConnectedAccountResponse {

    @NotNull
    private final ConnectedAccountCore connectedAccountCore;

    public static /* synthetic */ CreateConnectedAccountResponse copy$default(CreateConnectedAccountResponse createConnectedAccountResponse, ConnectedAccountCore connectedAccountCore, int i, Object obj) {
        if ((i & 1) != 0) {
            connectedAccountCore = createConnectedAccountResponse.connectedAccountCore;
        }
        return createConnectedAccountResponse.copy(connectedAccountCore);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ConnectedAccountCore getConnectedAccountCore() {
        return this.connectedAccountCore;
    }

    @NotNull
    public final CreateConnectedAccountResponse copy(@NotNull ConnectedAccountCore connectedAccountCore) {
        Intrinsics.checkNotNullParameter(connectedAccountCore, "connectedAccountCore");
        return new CreateConnectedAccountResponse(connectedAccountCore);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CreateConnectedAccountResponse) && Intrinsics.areEqual(this.connectedAccountCore, ((CreateConnectedAccountResponse) other).connectedAccountCore);
    }

    public int hashCode() {
        return this.connectedAccountCore.hashCode();
    }

    public CreateConnectedAccountResponse(@NotNull ConnectedAccountCore connectedAccountCore) {
        Intrinsics.checkNotNullParameter(connectedAccountCore, "connectedAccountCore");
        this.connectedAccountCore = connectedAccountCore;
    }

    @NotNull
    public final ConnectedAccountCore getConnectedAccountCore() {
        return this.connectedAccountCore;
    }

    @NotNull
    public String toString() {
        return "CreateConnectedAccountResponse: connectedAccountCore: [" + this.connectedAccountCore + "]";
    }
}
