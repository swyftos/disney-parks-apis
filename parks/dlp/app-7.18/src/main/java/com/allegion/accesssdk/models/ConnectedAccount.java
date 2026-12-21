package com.allegion.accesssdk.models;

import com.allegion.accesssdk.utilities.UUIDUtility;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00132\u00020\u00012\u00020\u0002:\u0001\u0013B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0010\u001a\u00020\u0005H\u0016J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\u0005R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0011\u0010\u0003\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/allegion/accesssdk/models/ConnectedAccount;", "Lcom/allegion/accesssdk/models/ConnectedAccountCore;", "Ljava/io/Serializable;", "connectedAccountCore", "accessToken", "", "(Lcom/allegion/accesssdk/models/ConnectedAccountCore;Ljava/lang/String;)V", "getAccessToken", "()Ljava/lang/String;", "setAccessToken", "(Ljava/lang/String;)V", "getConnectedAccountCore", "()Lcom/allegion/accesssdk/models/ConnectedAccountCore;", "isEmpty", "", "()Z", "toString", "updateAccessToken", "", "Companion", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ConnectedAccount extends ConnectedAccountCore implements Serializable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final ConnectedAccount empty;

    @NotNull
    private String accessToken;

    @NotNull
    private final ConnectedAccountCore connectedAccountCore;

    @NotNull
    public static final ConnectedAccount getEmpty() {
        return INSTANCE.getEmpty();
    }

    @NotNull
    public final ConnectedAccountCore getConnectedAccountCore() {
        return this.connectedAccountCore;
    }

    @NotNull
    public final String getAccessToken() {
        return this.accessToken;
    }

    public final void setAccessToken(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.accessToken = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConnectedAccount(@NotNull ConnectedAccountCore connectedAccountCore, @NotNull String str) {
        super(connectedAccountCore.getID(), connectedAccountCore.getDisplayName(), connectedAccountCore.getAssignmentIdentity(), connectedAccountCore.getIntegrationId());
        Intrinsics.checkNotNullParameter(connectedAccountCore, "connectedAccountCore");
        Intrinsics.checkNotNullParameter(str, "accessToken");
        this.connectedAccountCore = connectedAccountCore;
        this.accessToken = str;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/allegion/accesssdk/models/ConnectedAccount$Companion;", "", "()V", "empty", "Lcom/allegion/accesssdk/models/ConnectedAccount;", "getEmpty$annotations", "getEmpty", "()Lcom/allegion/accesssdk/models/ConnectedAccount;", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public static /* synthetic */ void getEmpty$annotations() {
        }

        private Companion() {
        }

        @NotNull
        public final ConnectedAccount getEmpty() {
            return ConnectedAccount.empty;
        }
    }

    static {
        UUIDUtility.Companion companion = UUIDUtility.INSTANCE;
        empty = new ConnectedAccount(new ConnectedAccountCore(companion.empty(), "", "", companion.empty()), "");
    }

    @Override // com.allegion.accesssdk.models.ConnectedAccountCore
    public boolean isEmpty() {
        return super.isEmpty() || this.accessToken.length() == 0;
    }

    public final void updateAccessToken(@NotNull String accessToken) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        this.accessToken = accessToken;
    }

    @Override // com.allegion.accesssdk.models.ConnectedAccountCore
    @NotNull
    public String toString() {
        return "ConnectedAccount: connectedAccountCore[" + this.connectedAccountCore + "], accessToken: [" + this.accessToken + "]";
    }
}
