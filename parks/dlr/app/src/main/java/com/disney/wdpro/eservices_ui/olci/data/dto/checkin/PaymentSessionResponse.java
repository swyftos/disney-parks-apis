package com.disney.wdpro.eservices_ui.olci.data.dto.checkin;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u000f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\t\"\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PaymentSessionResponse;", "", "sessionToken", "", "hmac", "oauth", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSessionToken", "()Ljava/lang/String;", "getHmac", "getOauth", "setOauth", "(Ljava/lang/String;)V", "isNullOrEmpty", "", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class PaymentSessionResponse {
    public static final int $stable = 8;

    @Nullable
    private final String hmac;

    @Nullable
    private String oauth;

    @Nullable
    private final String sessionToken;

    public PaymentSessionResponse() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ PaymentSessionResponse copy$default(PaymentSessionResponse paymentSessionResponse, String str, String str2, String str3, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = paymentSessionResponse.getSessionToken();
        }
        if ((i & 2) != 0) {
            str2 = paymentSessionResponse.getHmac();
        }
        if ((i & 4) != 0) {
            str3 = paymentSessionResponse.getOauth();
        }
        return paymentSessionResponse.copy(str, str2, str3);
    }

    @Nullable
    public final String component1() {
        return getSessionToken();
    }

    @Nullable
    public final String component2() {
        return getHmac();
    }

    @Nullable
    public final String component3() {
        return getOauth();
    }

    @NotNull
    public final PaymentSessionResponse copy(@Nullable String sessionToken, @Nullable String hmac, @Nullable String oauth) {
        return new PaymentSessionResponse(sessionToken, hmac, oauth);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentSessionResponse)) {
            return false;
        }
        PaymentSessionResponse paymentSessionResponse = (PaymentSessionResponse) other;
        return Intrinsics.areEqual(getSessionToken(), paymentSessionResponse.getSessionToken()) && Intrinsics.areEqual(getHmac(), paymentSessionResponse.getHmac()) && Intrinsics.areEqual(getOauth(), paymentSessionResponse.getOauth());
    }

    @Nullable
    public String getHmac() {
        return this.hmac;
    }

    @Nullable
    public String getOauth() {
        return this.oauth;
    }

    @Nullable
    public String getSessionToken() {
        return this.sessionToken;
    }

    public int hashCode() {
        return ((((getSessionToken() == null ? 0 : getSessionToken().hashCode()) * 31) + (getHmac() == null ? 0 : getHmac().hashCode())) * 31) + (getOauth() != null ? getOauth().hashCode() : 0);
    }

    public boolean isNullOrEmpty() {
        String hmac;
        String oauth;
        String sessionToken = getSessionToken();
        return sessionToken == null || sessionToken.length() == 0 || (hmac = getHmac()) == null || hmac.length() == 0 || (oauth = getOauth()) == null || oauth.length() == 0;
    }

    public void setOauth(@Nullable String str) {
        this.oauth = str;
    }

    @NotNull
    public String toString() {
        return "PaymentSessionResponse(sessionToken=" + getSessionToken() + ", hmac=" + getHmac() + ", oauth=" + getOauth() + ")";
    }

    public PaymentSessionResponse(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.sessionToken = str;
        this.hmac = str2;
        this.oauth = str3;
    }

    public /* synthetic */ PaymentSessionResponse(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
    }
}
