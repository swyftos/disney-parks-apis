package I7;

import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;

/* JADX INFO: renamed from: I7.b, reason: from toString */
/* JADX INFO: compiled from: CardTokenResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\f\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u0017R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001c\u0010\f\"\u0004\b\u001d\u0010\u0017R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0015\u001a\u0004\b\u001f\u0010\f\"\u0004\b \u0010\u0017R\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0015\u001a\u0004\b\"\u0010\f\"\u0004\b#\u0010\u0017R\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0015\u001a\u0004\b%\u0010\f\"\u0004\b&\u0010\u0017¨\u0006'"}, d2 = {"LI7/b;", "", "", "token", "tokenExpireDate", "reqCardNumber", "status", "code", "message", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "setToken", "(Ljava/lang/String;)V", "b", "getTokenExpireDate", "setTokenExpireDate", "c", "getReqCardNumber", "setReqCardNumber", "d", "getStatus", "setStatus", "e", "getCode", "setCode", "f", "getMessage", "setMessage", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CardTokenResponse {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @p050r6.c("token")
    private String token;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @p050r6.c("token_expire_date")
    private String tokenExpireDate;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @p050r6.c("req_card_number")
    private String reqCardNumber;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @p050r6.c("status")
    private String status;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @p050r6.c("code")
    private String code;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    @p050r6.c("message")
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
        return t.a(this.token, cardTokenResponse.token) && t.a(this.tokenExpireDate, cardTokenResponse.tokenExpireDate) && t.a(this.reqCardNumber, cardTokenResponse.reqCardNumber) && t.a(this.status, cardTokenResponse.status) && t.a(this.code, cardTokenResponse.code) && t.a(this.message, cardTokenResponse.message);
    }

    public int hashCode() {
        return (((((((((this.token.hashCode() * 31) + this.tokenExpireDate.hashCode()) * 31) + this.reqCardNumber.hashCode()) * 31) + this.status.hashCode()) * 31) + this.code.hashCode()) * 31) + this.message.hashCode();
    }

    public String toString() {
        return "CardTokenResponse(token=" + this.token + ", tokenExpireDate=" + this.tokenExpireDate + ", reqCardNumber=" + this.reqCardNumber + ", status=" + this.status + ", code=" + this.code + ", message=" + this.message + ")";
    }

    public CardTokenResponse(String str, String str2, String str3, String str4, String str5, String str6) {
        t.f(str, "token");
        t.f(str2, "tokenExpireDate");
        t.f(str3, "reqCardNumber");
        t.f(str4, "status");
        t.f(str5, "code");
        t.f(str6, "message");
        this.token = str;
        this.tokenExpireDate = str2;
        this.reqCardNumber = str3;
        this.status = str4;
        this.code = str5;
        this.message = str6;
    }

    public /* synthetic */ CardTokenResponse(String str, String str2, String str3, String str4, String str5, String str6, int i, k kVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? "" : str6);
    }
}
