package I7;

import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;

/* JADX INFO: renamed from: I7.a, reason: from toString */
/* JADX INFO: compiled from: CardTokenForm.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\f\"\u0004\b\u001b\u0010\u0018R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u001d\u0010\f\"\u0004\b\u001e\u0010\u0018R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0015\u001a\u0004\b \u0010\f\"\u0004\b!\u0010\u0018R\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u0015\u001a\u0004\b#\u0010\f\"\u0004\b$\u0010\u0018R\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b%\u0010\u0015\u001a\u0004\b&\u0010\f\"\u0004\b'\u0010\u0018¨\u0006("}, d2 = {"LI7/a;", "", "", "cardNumber", "cardHolderName", "cardExpire", "securityCode", "tokenApiKey", "lang", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getCardNumber", "setCardNumber", "(Ljava/lang/String;)V", "b", "getCardHolderName", "setCardHolderName", "c", "getCardExpire", "setCardExpire", "d", "getSecurityCode", "setSecurityCode", "e", "getTokenApiKey", "setTokenApiKey", "f", "getLang", "setLang", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CardTokenForm {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @p050r6.c("card_number")
    private String cardNumber;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @p050r6.c("cardholder_name")
    private String cardHolderName;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @p050r6.c("card_expire")
    private String cardExpire;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @p050r6.c("security_code")
    private String securityCode;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @p050r6.c("token_api_key")
    private String tokenApiKey;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    @p050r6.c("lang")
    private String lang;

    public CardTokenForm() {
        this(null, null, null, null, null, null, 63, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardTokenForm)) {
            return false;
        }
        CardTokenForm cardTokenForm = (CardTokenForm) other;
        return t.a(this.cardNumber, cardTokenForm.cardNumber) && t.a(this.cardHolderName, cardTokenForm.cardHolderName) && t.a(this.cardExpire, cardTokenForm.cardExpire) && t.a(this.securityCode, cardTokenForm.securityCode) && t.a(this.tokenApiKey, cardTokenForm.tokenApiKey) && t.a(this.lang, cardTokenForm.lang);
    }

    public int hashCode() {
        return (((((((((this.cardNumber.hashCode() * 31) + this.cardHolderName.hashCode()) * 31) + this.cardExpire.hashCode()) * 31) + this.securityCode.hashCode()) * 31) + this.tokenApiKey.hashCode()) * 31) + this.lang.hashCode();
    }

    public String toString() {
        return "CardTokenForm(cardNumber=" + this.cardNumber + ", cardHolderName=" + this.cardHolderName + ", cardExpire=" + this.cardExpire + ", securityCode=" + this.securityCode + ", tokenApiKey=" + this.tokenApiKey + ", lang=" + this.lang + ")";
    }

    public CardTokenForm(String str, String str2, String str3, String str4, String str5, String str6) {
        t.f(str, "cardNumber");
        t.f(str2, "cardHolderName");
        t.f(str3, "cardExpire");
        t.f(str4, "securityCode");
        t.f(str5, "tokenApiKey");
        t.f(str6, "lang");
        this.cardNumber = str;
        this.cardHolderName = str2;
        this.cardExpire = str3;
        this.securityCode = str4;
        this.tokenApiKey = str5;
        this.lang = str6;
    }

    public /* synthetic */ CardTokenForm(String str, String str2, String str3, String str4, String str5, String str6, int i, k kVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? "" : str6);
    }
}
