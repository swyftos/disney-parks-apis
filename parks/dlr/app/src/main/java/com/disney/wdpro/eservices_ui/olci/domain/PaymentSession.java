package com.disney.wdpro.eservices_ui.olci.domain;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/domain/PaymentSession;", "", "sessionToken", "", "hmac", "oauth", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSessionToken", "()Ljava/lang/String;", "getHmac", "getOauth", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PaymentSession {
    public static final int $stable = 0;

    @NotNull
    private final String hmac;

    @NotNull
    private final String oauth;

    @NotNull
    private final String sessionToken;

    public PaymentSession(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "sessionToken");
        Intrinsics.checkNotNullParameter(str2, "hmac");
        Intrinsics.checkNotNullParameter(str3, "oauth");
        this.sessionToken = str;
        this.hmac = str2;
        this.oauth = str3;
    }

    public static /* synthetic */ PaymentSession copy$default(PaymentSession paymentSession, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = paymentSession.sessionToken;
        }
        if ((i & 2) != 0) {
            str2 = paymentSession.hmac;
        }
        if ((i & 4) != 0) {
            str3 = paymentSession.oauth;
        }
        return paymentSession.copy(str, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSessionToken() {
        return this.sessionToken;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHmac() {
        return this.hmac;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOauth() {
        return this.oauth;
    }

    @NotNull
    public final PaymentSession copy(@NotNull String sessionToken, @NotNull String hmac, @NotNull String oauth) {
        Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
        Intrinsics.checkNotNullParameter(hmac, "hmac");
        Intrinsics.checkNotNullParameter(oauth, "oauth");
        return new PaymentSession(sessionToken, hmac, oauth);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentSession)) {
            return false;
        }
        PaymentSession paymentSession = (PaymentSession) other;
        return Intrinsics.areEqual(this.sessionToken, paymentSession.sessionToken) && Intrinsics.areEqual(this.hmac, paymentSession.hmac) && Intrinsics.areEqual(this.oauth, paymentSession.oauth);
    }

    @NotNull
    public final String getHmac() {
        return this.hmac;
    }

    @NotNull
    public final String getOauth() {
        return this.oauth;
    }

    @NotNull
    public final String getSessionToken() {
        return this.sessionToken;
    }

    public int hashCode() {
        return (((this.sessionToken.hashCode() * 31) + this.hmac.hashCode()) * 31) + this.oauth.hashCode();
    }

    @NotNull
    public String toString() {
        return "PaymentSession(sessionToken=" + this.sessionToken + ", hmac=" + this.hmac + ", oauth=" + this.oauth + ")";
    }
}
