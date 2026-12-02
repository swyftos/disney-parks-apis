package jp.tokyodisneyresort.portalapp.domain.data;

import O7.x0;
import io.realm.AbstractC1490c0;
import io.realm.W;
import io.realm.W1;
import io.realm.internal.o;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: EntryRequestSeatTypeInfo.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0096\b\u0018\u00002\u00020\u0001Bi\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0010\"\u0004\b\u001c\u0010\u001dR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001f\u0010\u0010\"\u0004\b \u0010\u001dR$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b!\u0010\u001a\u001a\u0004\b\"\u0010\u0010\"\u0004\b#\u0010\u001dR$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001a\u001a\u0004\b%\u0010\u0010\"\u0004\b&\u0010\u001dR$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b'\u0010\u001a\u001a\u0004\b(\u0010\u0010\"\u0004\b)\u0010\u001dR$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b*\u0010\u001a\u001a\u0004\b+\u0010\u0010\"\u0004\b,\u0010\u001dR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b-\u0010\u001a\u001a\u0004\b.\u0010\u0010\"\u0004\b/\u0010\u001dR(\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R(\u0010<\u001a\u0004\u0018\u0001062\b\u00107\u001a\u0004\u0018\u0001068V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b8\u00109\"\u0004\b:\u0010;¨\u0006="}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestSeatTypeInfo;", "Lio/realm/c0;", "", "showSeatTypeValue", "caution", "cautionText1", "cautionText2", "cautionText3", "title", "seatNumberMessage", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestOfferOption;", "offerOptions", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lio/realm/W;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "fn", "setShowSeatTypeValue", "(Ljava/lang/String;)V", "b", "c4", "setCaution", "c", "Zm", "setCautionText1", "d", "an", "setCautionText2", "e", "bn", "setCautionText3", "f", "getTitle", "setTitle", "g", "dn", "setSeatNumberMessage", "h", "Lio/realm/W;", "cn", "()Lio/realm/W;", "setOfferOptions", "(Lio/realm/W;)V", "LO7/x0;", "value", "en", "()LO7/x0;", "setSeatType", "(LO7/x0;)V", "seatType", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class EntryRequestSeatTypeInfo extends AbstractC1490c0 implements W1 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("seatType")
    private String showSeatTypeValue;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("caution")
    private String caution;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("cautionText1")
    private String cautionText1;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("cautionText2")
    private String cautionText2;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @c("cautionText3")
    private String cautionText3;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @c("title")
    private String title;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @c("seatNumberMessage")
    private String seatNumberMessage;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @c("offerOptions")
    private W<EntryRequestOfferOption> offerOptions;

    /* JADX WARN: Multi-variable type inference failed */
    public EntryRequestSeatTypeInfo() {
        this(null, null, null, null, null, null, null, null, 255, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public void Cj(String str) {
        this.cautionText3 = str;
    }

    public void G(String str) {
        this.caution = str;
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public String getCaution() {
        return this.caution;
    }

    public void K2(String str) {
        this.showSeatTypeValue = str;
    }

    public void Ll(String str) {
        this.cautionText1 = str;
    }

    /* JADX INFO: renamed from: Mi, reason: from getter */
    public String getCautionText3() {
        return this.cautionText3;
    }

    /* JADX INFO: renamed from: T2, reason: from getter */
    public String getShowSeatTypeValue() {
        return this.showSeatTypeValue;
    }

    /* JADX INFO: renamed from: Y5, reason: from getter */
    public W getOfferOptions() {
        return this.offerOptions;
    }

    public String Zm() {
        return getCautionText1();
    }

    /* JADX INFO: renamed from: ah, reason: from getter */
    public String getCautionText2() {
        return this.cautionText2;
    }

    public String an() {
        return getCautionText2();
    }

    /* JADX INFO: renamed from: bk, reason: from getter */
    public String getCautionText1() {
        return this.cautionText1;
    }

    public String bn() {
        return getCautionText3();
    }

    public String c4() {
        return getCaution();
    }

    public W<EntryRequestOfferOption> cn() {
        return getOfferOptions();
    }

    public String dn() {
        return getSeatNumberMessage();
    }

    public x0 en() {
        for (x0 x0Var : x0.values()) {
            if (t.a(x0Var.getValue(), fn())) {
                return x0Var;
            }
        }
        return null;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EntryRequestSeatTypeInfo)) {
            return false;
        }
        EntryRequestSeatTypeInfo entryRequestSeatTypeInfo = (EntryRequestSeatTypeInfo) other;
        return t.a(fn(), entryRequestSeatTypeInfo.fn()) && t.a(c4(), entryRequestSeatTypeInfo.c4()) && t.a(Zm(), entryRequestSeatTypeInfo.Zm()) && t.a(an(), entryRequestSeatTypeInfo.an()) && t.a(bn(), entryRequestSeatTypeInfo.bn()) && t.a(getTitle(), entryRequestSeatTypeInfo.getTitle()) && t.a(dn(), entryRequestSeatTypeInfo.dn()) && t.a(cn(), entryRequestSeatTypeInfo.cn());
    }

    public String fn() {
        return getShowSeatTypeValue();
    }

    public String getTitle() {
        return getTitle();
    }

    public int hashCode() {
        return (((((((((((((fn().hashCode() * 31) + (c4() == null ? 0 : c4().hashCode())) * 31) + (Zm() == null ? 0 : Zm().hashCode())) * 31) + (an() == null ? 0 : an().hashCode())) * 31) + (bn() == null ? 0 : bn().hashCode())) * 31) + (getTitle() == null ? 0 : getTitle().hashCode())) * 31) + (dn() != null ? dn().hashCode() : 0)) * 31) + cn().hashCode();
    }

    public void i(String str) {
        this.title = str;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: k8, reason: from getter */
    public String getSeatNumberMessage() {
        return this.seatNumberMessage;
    }

    public void ll(String str) {
        this.seatNumberMessage = str;
    }

    public String toString() {
        return "EntryRequestSeatTypeInfo(showSeatTypeValue=" + fn() + ", caution=" + c4() + ", cautionText1=" + Zm() + ", cautionText2=" + an() + ", cautionText3=" + bn() + ", title=" + getTitle() + ", seatNumberMessage=" + dn() + ", offerOptions=" + cn() + ")";
    }

    public void xk(String str) {
        this.cautionText2 = str;
    }

    public void y6(W w) {
        this.offerOptions = w;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ EntryRequestSeatTypeInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, W w, int i, k kVar) {
        this((i & 1) != 0 ? "SITTING" : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7, (i & 128) != 0 ? new W() : w);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EntryRequestSeatTypeInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, W<EntryRequestOfferOption> w) {
        t.f(str, "showSeatTypeValue");
        t.f(w, "offerOptions");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        K2(str);
        G(str2);
        Ll(str3);
        xk(str4);
        Cj(str5);
        i(str6);
        ll(str7);
        y6(w);
    }
}
