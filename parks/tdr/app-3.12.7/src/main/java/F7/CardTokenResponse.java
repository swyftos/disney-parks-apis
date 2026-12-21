package F7;

import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: F7.b, reason: from toString */
/* JADX INFO: compiled from: CardTokenResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\f\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u0017R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001c\u0010\f\"\u0004\b\u001d\u0010\u0017R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0015\u001a\u0004\b\u001f\u0010\f\"\u0004\b \u0010\u0017R\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0015\u001a\u0004\b\"\u0010\f\"\u0004\b#\u0010\u0017R\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0015\u001a\u0004\b%\u0010\f\"\u0004\b&\u0010\u0017¨\u0006'"}, d2 = {"LF7/b;", "", "", "token", "tokenExpireDate", "reqCardNumber", "status", "code", "message", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "setToken", "(Ljava/lang/String;)V", "b", "getTokenExpireDate", "setTokenExpireDate", "c", "getReqCardNumber", "setReqCardNumber", "d", "getStatus", "setStatus", "e", "getCode", "setCode", "f", "getMessage", "setMessage", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CardTokenResponse {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("token")
    private String token;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("token_expire_date")
    private String tokenExpireDate;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("req_card_number")
    private String reqCardNumber;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("status")
    private String status;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("code")
    private String code;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("message")
    private String message;

    public CardTokenResponse() {
        this(null, null, null, null, null, null, 63, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getToken() {
        return this.token;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardTokenResponse)) {
            return false;
        }
        CardTokenResponse cardTokenResponse = (CardTokenResponse) other;
        return C4448t.a(this.token, cardTokenResponse.token) && C4448t.a(this.tokenExpireDate, cardTokenResponse.tokenExpireDate) && C4448t.a(this.reqCardNumber, cardTokenResponse.reqCardNumber) && C4448t.a(this.status, cardTokenResponse.status) && C4448t.a(this.code, cardTokenResponse.code) && C4448t.a(this.message, cardTokenResponse.message);
    }

    public int hashCode() {
        return (((((((((this.token.hashCode() * 31) + this.tokenExpireDate.hashCode()) * 31) + this.reqCardNumber.hashCode()) * 31) + this.status.hashCode()) * 31) + this.code.hashCode()) * 31) + this.message.hashCode();
    }

    public String toString() {
        return "CardTokenResponse(token=" + this.token + ", tokenExpireDate=" + this.tokenExpireDate + ", reqCardNumber=" + this.reqCardNumber + ", status=" + this.status + ", code=" + this.code + ", message=" + this.message + ")";
    }

    public CardTokenResponse(String token, String tokenExpireDate, String reqCardNumber, String status, String code, String message) {
        C4448t.f(token, "token");
        C4448t.f(tokenExpireDate, "tokenExpireDate");
        C4448t.f(reqCardNumber, "reqCardNumber");
        C4448t.f(status, "status");
        C4448t.f(code, "code");
        C4448t.f(message, "message");
        this.token = token;
        this.tokenExpireDate = tokenExpireDate;
        this.reqCardNumber = reqCardNumber;
        this.status = status;
        this.code = code;
        this.message = message;
    }

    public /* synthetic */ CardTokenResponse(String str, String str2, String str3, String str4, String str5, String str6, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? "" : str3, (i10 & 8) != 0 ? "" : str4, (i10 & 16) != 0 ? "" : str5, (i10 & 32) != 0 ? "" : str6);
    }
}
