package F7;

import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: F7.a, reason: from toString */
/* JADX INFO: compiled from: CardTokenForm.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\f\"\u0004\b\u001b\u0010\u0018R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u001d\u0010\f\"\u0004\b\u001e\u0010\u0018R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0015\u001a\u0004\b \u0010\f\"\u0004\b!\u0010\u0018R\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u0015\u001a\u0004\b#\u0010\f\"\u0004\b$\u0010\u0018R\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b%\u0010\u0015\u001a\u0004\b&\u0010\f\"\u0004\b'\u0010\u0018¨\u0006("}, d2 = {"LF7/a;", "", "", "cardNumber", "cardHolderName", "cardExpire", "securityCode", "tokenApiKey", "lang", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getCardNumber", "setCardNumber", "(Ljava/lang/String;)V", "b", "getCardHolderName", "setCardHolderName", "c", "getCardExpire", "setCardExpire", "d", "getSecurityCode", "setSecurityCode", "e", "getTokenApiKey", "setTokenApiKey", "f", "getLang", "setLang", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CardTokenForm {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("card_number")
    private String cardNumber;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("cardholder_name")
    private String cardHolderName;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("card_expire")
    private String cardExpire;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("security_code")
    private String securityCode;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("token_api_key")
    private String tokenApiKey;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("lang")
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
        return C4448t.a(this.cardNumber, cardTokenForm.cardNumber) && C4448t.a(this.cardHolderName, cardTokenForm.cardHolderName) && C4448t.a(this.cardExpire, cardTokenForm.cardExpire) && C4448t.a(this.securityCode, cardTokenForm.securityCode) && C4448t.a(this.tokenApiKey, cardTokenForm.tokenApiKey) && C4448t.a(this.lang, cardTokenForm.lang);
    }

    public int hashCode() {
        return (((((((((this.cardNumber.hashCode() * 31) + this.cardHolderName.hashCode()) * 31) + this.cardExpire.hashCode()) * 31) + this.securityCode.hashCode()) * 31) + this.tokenApiKey.hashCode()) * 31) + this.lang.hashCode();
    }

    public String toString() {
        return "CardTokenForm(cardNumber=" + this.cardNumber + ", cardHolderName=" + this.cardHolderName + ", cardExpire=" + this.cardExpire + ", securityCode=" + this.securityCode + ", tokenApiKey=" + this.tokenApiKey + ", lang=" + this.lang + ")";
    }

    public CardTokenForm(String cardNumber, String cardHolderName, String cardExpire, String securityCode, String tokenApiKey, String lang) {
        C4448t.f(cardNumber, "cardNumber");
        C4448t.f(cardHolderName, "cardHolderName");
        C4448t.f(cardExpire, "cardExpire");
        C4448t.f(securityCode, "securityCode");
        C4448t.f(tokenApiKey, "tokenApiKey");
        C4448t.f(lang, "lang");
        this.cardNumber = cardNumber;
        this.cardHolderName = cardHolderName;
        this.cardExpire = cardExpire;
        this.securityCode = securityCode;
        this.tokenApiKey = tokenApiKey;
        this.lang = lang;
    }

    public /* synthetic */ CardTokenForm(String str, String str2, String str3, String str4, String str5, String str6, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? "" : str3, (i10 & 8) != 0 ? "" : str4, (i10 & 16) != 0 ? "" : str5, (i10 & 32) != 0 ? "" : str6);
    }
}
