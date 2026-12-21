package com.allegion.accesssdk.models.requests;

import com.allegion.accesssdk.interfaces.BaseAuthenticateRequest;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\n\u001a\u00020\u0003H\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/allegion/accesssdk/models/requests/ExtendedAuthenticateRequest;", "Lcom/allegion/accesssdk/interfaces/BaseAuthenticateRequest;", "idToken", "", "accessToken", "integrationID", "Ljava/util/UUID;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/UUID;)V", "getIntegrationID", "()Ljava/util/UUID;", "toString", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ExtendedAuthenticateRequest extends BaseAuthenticateRequest {

    @NotNull
    private final UUID integrationID;

    @NotNull
    public final UUID getIntegrationID() {
        return this.integrationID;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExtendedAuthenticateRequest(@NotNull String str, @NotNull String str2, @NotNull UUID uuid) {
        super(str, str2);
        Intrinsics.checkNotNullParameter(str, "idToken");
        Intrinsics.checkNotNullParameter(str2, "accessToken");
        Intrinsics.checkNotNullParameter(uuid, "integrationID");
        this.integrationID = uuid;
    }

    @Override // com.allegion.accesssdk.interfaces.BaseAuthenticateRequest
    @NotNull
    public String toString() {
        return new BaseAuthenticateRequest(getIdToken(), getAccessToken()) + " integrationID:[" + this.integrationID + "]";
    }
}
