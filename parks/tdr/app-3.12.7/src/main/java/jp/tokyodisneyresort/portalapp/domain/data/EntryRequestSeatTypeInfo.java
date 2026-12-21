package jp.tokyodisneyresort.portalapp.domain.data;

import L7.x0;
import io.realm.AbstractC3465c0;
import io.realm.W;
import io.realm.X1;
import io.realm.internal.o;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: EntryRequestSeatTypeInfo.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0096\b\u0018\u00002\u00020\u0001Bi\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0010\"\u0004\b\u001c\u0010\u001dR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001f\u0010\u0010\"\u0004\b \u0010\u001dR$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b!\u0010\u001a\u001a\u0004\b\"\u0010\u0010\"\u0004\b#\u0010\u001dR$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001a\u001a\u0004\b%\u0010\u0010\"\u0004\b&\u0010\u001dR$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b'\u0010\u001a\u001a\u0004\b(\u0010\u0010\"\u0004\b)\u0010\u001dR$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b*\u0010\u001a\u001a\u0004\b+\u0010\u0010\"\u0004\b,\u0010\u001dR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b-\u0010\u001a\u001a\u0004\b.\u0010\u0010\"\u0004\b/\u0010\u001dR(\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R(\u0010<\u001a\u0004\u0018\u0001062\b\u00107\u001a\u0004\u0018\u0001068V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b8\u00109\"\u0004\b:\u0010;¨\u0006="}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestSeatTypeInfo;", "Lio/realm/c0;", "", "showSeatTypeValue", "caution", "cautionText1", "cautionText2", "cautionText3", "title", "seatNumberMessage", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestOfferOption;", "offerOptions", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lio/realm/W;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "Ln", "setShowSeatTypeValue", "(Ljava/lang/String;)V", "b", "c4", "setCaution", "c", "Fn", "setCautionText1", "d", "Gn", "setCautionText2", "e", "Hn", "setCautionText3", "f", "getTitle", "setTitle", "g", "Jn", "setSeatNumberMessage", "h", "Lio/realm/W;", "In", "()Lio/realm/W;", "setOfferOptions", "(Lio/realm/W;)V", "LL7/x0;", "value", "Kn", "()LL7/x0;", "setSeatType", "(LL7/x0;)V", "seatType", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class EntryRequestSeatTypeInfo extends AbstractC3465c0 implements X1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("seatType")
    private String showSeatTypeValue;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("caution")
    private String caution;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("cautionText1")
    private String cautionText1;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("cautionText2")
    private String cautionText2;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @c("cautionText3")
    private String cautionText3;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @c("title")
    private String title;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @c("seatNumberMessage")
    private String seatNumberMessage;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @c("offerOptions")
    private W<EntryRequestOfferOption> offerOptions;

    /* JADX WARN: Multi-variable type inference failed */
    public EntryRequestSeatTypeInfo() {
        this(null, null, null, null, null, null, null, null, 255, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX INFO: renamed from: Bk, reason: from getter */
    public String getCautionText1() {
        return this.cautionText1;
    }

    public String Fn() {
        return getCautionText1();
    }

    public void G(String str) {
        this.caution = str;
    }

    public String Gn() {
        return getCautionText2();
    }

    public String Hn() {
        return getCautionText3();
    }

    public W<EntryRequestOfferOption> In() {
        return getOfferOptions();
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public String getCaution() {
        return this.caution;
    }

    public String Jn() {
        return getSeatNumberMessage();
    }

    public void K2(String str) {
        this.showSeatTypeValue = str;
    }

    public x0 Kn() {
        for (x0 x0Var : x0.values()) {
            if (C4448t.a(x0Var.getValue(), Ln())) {
                return x0Var;
            }
        }
        return null;
    }

    public String Ln() {
        return getShowSeatTypeValue();
    }

    public void Nl(String str) {
        this.seatNumberMessage = str;
    }

    /* JADX INFO: renamed from: T2, reason: from getter */
    public String getShowSeatTypeValue() {
        return this.showSeatTypeValue;
    }

    /* JADX INFO: renamed from: Y5, reason: from getter */
    public W getOfferOptions() {
        return this.offerOptions;
    }

    public void Yk(String str) {
        this.cautionText2 = str;
    }

    public String c4() {
        return getCaution();
    }

    public void ck(String str) {
        this.cautionText3 = str;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EntryRequestSeatTypeInfo)) {
            return false;
        }
        EntryRequestSeatTypeInfo entryRequestSeatTypeInfo = (EntryRequestSeatTypeInfo) other;
        return C4448t.a(Ln(), entryRequestSeatTypeInfo.Ln()) && C4448t.a(c4(), entryRequestSeatTypeInfo.c4()) && C4448t.a(Fn(), entryRequestSeatTypeInfo.Fn()) && C4448t.a(Gn(), entryRequestSeatTypeInfo.Gn()) && C4448t.a(Hn(), entryRequestSeatTypeInfo.Hn()) && C4448t.a(getTitle(), entryRequestSeatTypeInfo.getTitle()) && C4448t.a(Jn(), entryRequestSeatTypeInfo.Jn()) && C4448t.a(In(), entryRequestSeatTypeInfo.In());
    }

    public String getTitle() {
        return getTitle();
    }

    public void h(String str) {
        this.title = str;
    }

    public int hashCode() {
        return (((((((((((((Ln().hashCode() * 31) + (c4() == null ? 0 : c4().hashCode())) * 31) + (Fn() == null ? 0 : Fn().hashCode())) * 31) + (Gn() == null ? 0 : Gn().hashCode())) * 31) + (Hn() == null ? 0 : Hn().hashCode())) * 31) + (getTitle() == null ? 0 : getTitle().hashCode())) * 31) + (Jn() != null ? Jn().hashCode() : 0)) * 31) + In().hashCode();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: lj, reason: from getter */
    public String getCautionText3() {
        return this.cautionText3;
    }

    /* JADX INFO: renamed from: o8, reason: from getter */
    public String getSeatNumberMessage() {
        return this.seatNumberMessage;
    }

    public void om(String str) {
        this.cautionText1 = str;
    }

    public String toString() {
        return "EntryRequestSeatTypeInfo(showSeatTypeValue=" + Ln() + ", caution=" + c4() + ", cautionText1=" + Fn() + ", cautionText2=" + Gn() + ", cautionText3=" + Hn() + ", title=" + getTitle() + ", seatNumberMessage=" + Jn() + ", offerOptions=" + In() + ")";
    }

    /* JADX INFO: renamed from: vh, reason: from getter */
    public String getCautionText2() {
        return this.cautionText2;
    }

    public void y6(W w10) {
        this.offerOptions = w10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ EntryRequestSeatTypeInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, W w10, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? "SITTING" : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? new W() : w10);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EntryRequestSeatTypeInfo(String showSeatTypeValue, String str, String str2, String str3, String str4, String str5, String str6, W<EntryRequestOfferOption> offerOptions) {
        C4448t.f(showSeatTypeValue, "showSeatTypeValue");
        C4448t.f(offerOptions, "offerOptions");
        if (this instanceof o) {
            ((o) this).jj();
        }
        K2(showSeatTypeValue);
        G(str);
        om(str2);
        Yk(str3);
        ck(str4);
        h(str5);
        Nl(str6);
        y6(offerOptions);
    }
}
