package com.disney.wdpro.ma.orion.domain.repositories.planning.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PaymentSessionDomainModel;", "", "clientId", "", "sessionToken", "hmacToken", "hmacVersion", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getClientId", "()Ljava/lang/String;", "getSessionToken", "getHmacToken", "getHmacVersion", "()I", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PaymentSessionDomainModel {

    @NotNull
    private final String clientId;

    @NotNull
    private final String hmacToken;
    private final int hmacVersion;

    @NotNull
    private final String sessionToken;

    public PaymentSessionDomainModel(@NotNull String str, @NotNull String str2, @NotNull String str3, int i) {
        Intrinsics.checkNotNullParameter(str, "clientId");
        Intrinsics.checkNotNullParameter(str2, "sessionToken");
        Intrinsics.checkNotNullParameter(str3, "hmacToken");
        this.clientId = str;
        this.sessionToken = str2;
        this.hmacToken = str3;
        this.hmacVersion = i;
    }

    public static /* synthetic */ PaymentSessionDomainModel copy$default(PaymentSessionDomainModel paymentSessionDomainModel, String str, String str2, String str3, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = paymentSessionDomainModel.clientId;
        }
        if ((i2 & 2) != 0) {
            str2 = paymentSessionDomainModel.sessionToken;
        }
        if ((i2 & 4) != 0) {
            str3 = paymentSessionDomainModel.hmacToken;
        }
        if ((i2 & 8) != 0) {
            i = paymentSessionDomainModel.hmacVersion;
        }
        return paymentSessionDomainModel.copy(str, str2, str3, i);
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
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getHmacToken() {
        return this.hmacToken;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getHmacVersion() {
        return this.hmacVersion;
    }

    @NotNull
    public final PaymentSessionDomainModel copy(@NotNull String clientId, @NotNull String sessionToken, @NotNull String hmacToken, int hmacVersion) {
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
        Intrinsics.checkNotNullParameter(hmacToken, "hmacToken");
        return new PaymentSessionDomainModel(clientId, sessionToken, hmacToken, hmacVersion);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentSessionDomainModel)) {
            return false;
        }
        PaymentSessionDomainModel paymentSessionDomainModel = (PaymentSessionDomainModel) other;
        return Intrinsics.areEqual(this.clientId, paymentSessionDomainModel.clientId) && Intrinsics.areEqual(this.sessionToken, paymentSessionDomainModel.sessionToken) && Intrinsics.areEqual(this.hmacToken, paymentSessionDomainModel.hmacToken) && this.hmacVersion == paymentSessionDomainModel.hmacVersion;
    }

    @NotNull
    public final String getClientId() {
        return this.clientId;
    }

    @NotNull
    public final String getHmacToken() {
        return this.hmacToken;
    }

    public final int getHmacVersion() {
        return this.hmacVersion;
    }

    @NotNull
    public final String getSessionToken() {
        return this.sessionToken;
    }

    public int hashCode() {
        return (((((this.clientId.hashCode() * 31) + this.sessionToken.hashCode()) * 31) + this.hmacToken.hashCode()) * 31) + Integer.hashCode(this.hmacVersion);
    }

    @NotNull
    public String toString() {
        return "PaymentSessionDomainModel(clientId=" + this.clientId + ", sessionToken=" + this.sessionToken + ", hmacToken=" + this.hmacToken + ", hmacVersion=" + this.hmacVersion + ")";
    }
}
