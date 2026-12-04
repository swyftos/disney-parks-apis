package jp.tokyodisneyresort.portalapp.domain.apis.responses;

import io.realm.AbstractC1490c0;
import io.realm.InterfaceC1592q0;
import io.realm.internal.o;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: CreditCardResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0096\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\t\"\u0004\b\u0015\u0010\u0016R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\t\"\u0004\b\u0019\u0010\u0016R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0013\u001a\u0004\b\u001b\u0010\t\"\u0004\b\u001c\u0010\u0016¨\u0006\u001d"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/responses/CreditCardResponse;", "Lio/realm/c0;", "", "cardNumber", "cardExpire", "cardholderName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "an", "setCardNumber", "(Ljava/lang/String;)V", "b", "Zm", "setCardExpire", "c", "bn", "setCardholderName", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class CreditCardResponse extends AbstractC1490c0 implements InterfaceC1592q0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("cardNumber")
    private String cardNumber;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("cardExpire")
    private String cardExpire;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("cardholderName")
    private String cardholderName;

    /* JADX WARN: Multi-variable type inference failed */
    public CreditCardResponse() {
        this(null, null, null, 7, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX INFO: renamed from: Wb, reason: from getter */
    public String getCardNumber() {
        return this.cardNumber;
    }

    public void Wg(String str) {
        this.cardNumber = str;
    }

    public void Wi(String str) {
        this.cardholderName = str;
    }

    public String Zm() {
        return getCardExpire();
    }

    public String an() {
        return getCardNumber();
    }

    public String bn() {
        return getCardholderName();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreditCardResponse)) {
            return false;
        }
        CreditCardResponse creditCardResponse = (CreditCardResponse) other;
        return t.a(an(), creditCardResponse.an()) && t.a(Zm(), creditCardResponse.Zm()) && t.a(bn(), creditCardResponse.bn());
    }

    public int hashCode() {
        return ((((an() == null ? 0 : an().hashCode()) * 31) + (Zm() == null ? 0 : Zm().hashCode())) * 31) + (bn() != null ? bn().hashCode() : 0);
    }

    public void hf(String str) {
        this.cardExpire = str;
    }

    /* JADX INFO: renamed from: kg, reason: from getter */
    public String getCardExpire() {
        return this.cardExpire;
    }

    /* JADX INFO: renamed from: mb, reason: from getter */
    public String getCardholderName() {
        return this.cardholderName;
    }

    public String toString() {
        return "CreditCardResponse(cardNumber=" + an() + ", cardExpire=" + Zm() + ", cardholderName=" + bn() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ CreditCardResponse(String str, String str2, String str3, int i, k kVar) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CreditCardResponse(String str, String str2, String str3) {
        if (this instanceof o) {
            ((o) this).Ki();
        }
        Wg(str);
        hf(str2);
        Wi(str3);
    }
}
