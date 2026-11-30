package com.disney.wdpro.photopass.services.model.titus;

import com.disney.wdpro.dine.util.DineCrashHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes34.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/photopass/services/model/titus/TitusPaymentSession;", "", DineCrashHelper.DINE_APP_SESSION_TOKEN, "", "status", "hmac", "hmacVersion", DineCrashHelper.DINE_APP_CLIENT_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSessionToken", "()Ljava/lang/String;", "getStatus", "getHmac", "getHmacVersion", "getClientId", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "photopass-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class TitusPaymentSession {

    @NotNull
    private final String clientId;

    @NotNull
    private final String hmac;

    @NotNull
    private final String hmacVersion;

    @NotNull
    private final String sessionToken;

    @NotNull
    private final String status;

    public TitusPaymentSession(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
        Intrinsics.checkNotNullParameter(str, DineCrashHelper.DINE_APP_SESSION_TOKEN);
        Intrinsics.checkNotNullParameter(str2, "status");
        Intrinsics.checkNotNullParameter(str3, "hmac");
        Intrinsics.checkNotNullParameter(str4, "hmacVersion");
        Intrinsics.checkNotNullParameter(str5, DineCrashHelper.DINE_APP_CLIENT_ID);
        this.sessionToken = str;
        this.status = str2;
        this.hmac = str3;
        this.hmacVersion = str4;
        this.clientId = str5;
    }

    public static /* synthetic */ TitusPaymentSession copy$default(TitusPaymentSession titusPaymentSession, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = titusPaymentSession.sessionToken;
        }
        if ((i & 2) != 0) {
            str2 = titusPaymentSession.status;
        }
        if ((i & 4) != 0) {
            str3 = titusPaymentSession.hmac;
        }
        if ((i & 8) != 0) {
            str4 = titusPaymentSession.hmacVersion;
        }
        if ((i & 16) != 0) {
            str5 = titusPaymentSession.clientId;
        }
        String str6 = str5;
        String str7 = str3;
        return titusPaymentSession.copy(str, str2, str7, str4, str6);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSessionToken() {
        return this.sessionToken;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getHmac() {
        return this.hmac;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getHmacVersion() {
        return this.hmacVersion;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getClientId() {
        return this.clientId;
    }

    @NotNull
    public final TitusPaymentSession copy(@NotNull String sessionToken, @NotNull String status, @NotNull String hmac, @NotNull String hmacVersion, @NotNull String clientId) {
        Intrinsics.checkNotNullParameter(sessionToken, DineCrashHelper.DINE_APP_SESSION_TOKEN);
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(hmac, "hmac");
        Intrinsics.checkNotNullParameter(hmacVersion, "hmacVersion");
        Intrinsics.checkNotNullParameter(clientId, DineCrashHelper.DINE_APP_CLIENT_ID);
        return new TitusPaymentSession(sessionToken, status, hmac, hmacVersion, clientId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TitusPaymentSession)) {
            return false;
        }
        TitusPaymentSession titusPaymentSession = (TitusPaymentSession) other;
        return Intrinsics.areEqual(this.sessionToken, titusPaymentSession.sessionToken) && Intrinsics.areEqual(this.status, titusPaymentSession.status) && Intrinsics.areEqual(this.hmac, titusPaymentSession.hmac) && Intrinsics.areEqual(this.hmacVersion, titusPaymentSession.hmacVersion) && Intrinsics.areEqual(this.clientId, titusPaymentSession.clientId);
    }

    @NotNull
    public final String getClientId() {
        return this.clientId;
    }

    @NotNull
    public final String getHmac() {
        return this.hmac;
    }

    @NotNull
    public final String getHmacVersion() {
        return this.hmacVersion;
    }

    @NotNull
    public final String getSessionToken() {
        return this.sessionToken;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        return (((((((this.sessionToken.hashCode() * 31) + this.status.hashCode()) * 31) + this.hmac.hashCode()) * 31) + this.hmacVersion.hashCode()) * 31) + this.clientId.hashCode();
    }

    @NotNull
    public String toString() {
        return "TitusPaymentSession(sessionToken=" + this.sessionToken + ", status=" + this.status + ", hmac=" + this.hmac + ", hmacVersion=" + this.hmacVersion + ", clientId=" + this.clientId + ")";
    }
}
