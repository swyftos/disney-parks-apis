package com.disney.wdpro.photopass.services.model.titus.request;

import com.disney.wdpro.dine.util.DineCrashHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes34.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/photopass/services/model/titus/request/ConfirmOrderSessionData;", "", DineCrashHelper.DINE_APP_CLIENT_ID, "", DineCrashHelper.DINE_APP_SESSION_TOKEN, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getClientId", "()Ljava/lang/String;", "getSessionToken", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "photopass-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ConfirmOrderSessionData {

    @NotNull
    private final String clientId;

    @NotNull
    private final String sessionToken;

    public ConfirmOrderSessionData(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, DineCrashHelper.DINE_APP_CLIENT_ID);
        Intrinsics.checkNotNullParameter(str2, DineCrashHelper.DINE_APP_SESSION_TOKEN);
        this.clientId = str;
        this.sessionToken = str2;
    }

    public static /* synthetic */ ConfirmOrderSessionData copy$default(ConfirmOrderSessionData confirmOrderSessionData, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = confirmOrderSessionData.clientId;
        }
        if ((i & 2) != 0) {
            str2 = confirmOrderSessionData.sessionToken;
        }
        return confirmOrderSessionData.copy(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getClientId() {
        return this.clientId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSessionToken() {
        return this.sessionToken;
    }

    @NotNull
    public final ConfirmOrderSessionData copy(@NotNull String clientId, @NotNull String sessionToken) {
        Intrinsics.checkNotNullParameter(clientId, DineCrashHelper.DINE_APP_CLIENT_ID);
        Intrinsics.checkNotNullParameter(sessionToken, DineCrashHelper.DINE_APP_SESSION_TOKEN);
        return new ConfirmOrderSessionData(clientId, sessionToken);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConfirmOrderSessionData)) {
            return false;
        }
        ConfirmOrderSessionData confirmOrderSessionData = (ConfirmOrderSessionData) other;
        return Intrinsics.areEqual(this.clientId, confirmOrderSessionData.clientId) && Intrinsics.areEqual(this.sessionToken, confirmOrderSessionData.sessionToken);
    }

    @NotNull
    public final String getClientId() {
        return this.clientId;
    }

    @NotNull
    public final String getSessionToken() {
        return this.sessionToken;
    }

    public int hashCode() {
        return (this.clientId.hashCode() * 31) + this.sessionToken.hashCode();
    }

    @NotNull
    public String toString() {
        return "ConfirmOrderSessionData(clientId=" + this.clientId + ", sessionToken=" + this.sessionToken + ")";
    }
}
