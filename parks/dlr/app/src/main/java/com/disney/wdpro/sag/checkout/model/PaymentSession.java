package com.disney.wdpro.sag.checkout.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/sag/checkout/model/PaymentSession;", "", "accessToken", "", "hmacHash", "sessionToken", "appClientId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAccessToken", "()Ljava/lang/String;", "getHmacHash", "getSessionToken", "getAppClientId", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class PaymentSession {
    public static final int $stable = 0;

    @NotNull
    private final String accessToken;

    @NotNull
    private final String appClientId;

    @NotNull
    private final String hmacHash;

    @NotNull
    private final String sessionToken;

    public PaymentSession(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        Intrinsics.checkNotNullParameter(str, "accessToken");
        Intrinsics.checkNotNullParameter(str2, "hmacHash");
        Intrinsics.checkNotNullParameter(str3, "sessionToken");
        Intrinsics.checkNotNullParameter(str4, "appClientId");
        this.accessToken = str;
        this.hmacHash = str2;
        this.sessionToken = str3;
        this.appClientId = str4;
    }

    public static /* synthetic */ PaymentSession copy$default(PaymentSession paymentSession, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = paymentSession.accessToken;
        }
        if ((i & 2) != 0) {
            str2 = paymentSession.hmacHash;
        }
        if ((i & 4) != 0) {
            str3 = paymentSession.sessionToken;
        }
        if ((i & 8) != 0) {
            str4 = paymentSession.appClientId;
        }
        return paymentSession.copy(str, str2, str3, str4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccessToken() {
        return this.accessToken;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHmacHash() {
        return this.hmacHash;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSessionToken() {
        return this.sessionToken;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAppClientId() {
        return this.appClientId;
    }

    @NotNull
    public final PaymentSession copy(@NotNull String accessToken, @NotNull String hmacHash, @NotNull String sessionToken, @NotNull String appClientId) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(hmacHash, "hmacHash");
        Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
        Intrinsics.checkNotNullParameter(appClientId, "appClientId");
        return new PaymentSession(accessToken, hmacHash, sessionToken, appClientId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentSession)) {
            return false;
        }
        PaymentSession paymentSession = (PaymentSession) other;
        return Intrinsics.areEqual(this.accessToken, paymentSession.accessToken) && Intrinsics.areEqual(this.hmacHash, paymentSession.hmacHash) && Intrinsics.areEqual(this.sessionToken, paymentSession.sessionToken) && Intrinsics.areEqual(this.appClientId, paymentSession.appClientId);
    }

    @NotNull
    public final String getAccessToken() {
        return this.accessToken;
    }

    @NotNull
    public final String getAppClientId() {
        return this.appClientId;
    }

    @NotNull
    public final String getHmacHash() {
        return this.hmacHash;
    }

    @NotNull
    public final String getSessionToken() {
        return this.sessionToken;
    }

    public int hashCode() {
        return (((((this.accessToken.hashCode() * 31) + this.hmacHash.hashCode()) * 31) + this.sessionToken.hashCode()) * 31) + this.appClientId.hashCode();
    }

    @NotNull
    public String toString() {
        return "PaymentSession(accessToken=" + this.accessToken + ", hmacHash=" + this.hmacHash + ", sessionToken=" + this.sessionToken + ", appClientId=" + this.appClientId + ")";
    }
}
