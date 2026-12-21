package jp.tokyodisneyresort.portalapp.domain.apis.form;

import io.realm.AbstractC3465c0;
import io.realm.InterfaceC3550n0;
import io.realm.W;
import io.realm.internal.o;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessOfferOption;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: PremierAccessCheckBeforeRequest.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0096\b\u0018\u00002\u00020\u0001BG\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\r\"\u0004\b\u0019\u0010\u001aR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\r\"\u0004\b\u001d\u0010\u001aR$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0017\u001a\u0004\b\u001f\u0010\r\"\u0004\b \u0010\u001aR$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0017\u001a\u0004\b\"\u0010\r\"\u0004\b#\u0010\u001aR(\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006*"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/form/PremierAccessCheckBeforeRequest;", "Lio/realm/c0;", "", "cautionTitle", "caution", "representationText", "limitText", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessOfferOption;", "offerOptions", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lio/realm/W;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "Fn", "setCautionTitle", "(Ljava/lang/String;)V", "b", "c4", "setCaution", "c", "In", "setRepresentationText", "d", "Gn", "setLimitText", "e", "Lio/realm/W;", "Hn", "()Lio/realm/W;", "setOfferOptions", "(Lio/realm/W;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class PremierAccessCheckBeforeRequest extends AbstractC3465c0 implements InterfaceC3550n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("cautionTitle")
    private String cautionTitle;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("caution")
    private String caution;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("representationText")
    private String representationText;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("limitText")
    private String limitText;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @c("offerOptions")
    private W<PremierAccessOfferOption> offerOptions;

    /* JADX WARN: Multi-variable type inference failed */
    public PremierAccessCheckBeforeRequest() {
        this(null, null, null, null, null, 31, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public String Fn() {
        return getCautionTitle();
    }

    public void G(String str) {
        this.caution = str;
    }

    public String Gn() {
        return getLimitText();
    }

    public W<PremierAccessOfferOption> Hn() {
        return getOfferOptions();
    }

    public String In() {
        return getRepresentationText();
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public String getCaution() {
        return this.caution;
    }

    public void Qe(String str) {
        this.representationText = str;
    }

    /* JADX INFO: renamed from: Vj, reason: from getter */
    public String getCautionTitle() {
        return this.cautionTitle;
    }

    /* JADX INFO: renamed from: Y5, reason: from getter */
    public W getOfferOptions() {
        return this.offerOptions;
    }

    public String c4() {
        return getCaution();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PremierAccessCheckBeforeRequest)) {
            return false;
        }
        PremierAccessCheckBeforeRequest premierAccessCheckBeforeRequest = (PremierAccessCheckBeforeRequest) other;
        return C4448t.a(Fn(), premierAccessCheckBeforeRequest.Fn()) && C4448t.a(c4(), premierAccessCheckBeforeRequest.c4()) && C4448t.a(In(), premierAccessCheckBeforeRequest.In()) && C4448t.a(Gn(), premierAccessCheckBeforeRequest.Gn()) && C4448t.a(Hn(), premierAccessCheckBeforeRequest.Hn());
    }

    public void fk(String str) {
        this.limitText = str;
    }

    public int hashCode() {
        return ((((((((Fn() == null ? 0 : Fn().hashCode()) * 31) + (c4() == null ? 0 : c4().hashCode())) * 31) + (In() == null ? 0 : In().hashCode())) * 31) + (Gn() != null ? Gn().hashCode() : 0)) * 31) + Hn().hashCode();
    }

    public void ja(String str) {
        this.cautionTitle = str;
    }

    /* JADX INFO: renamed from: kk, reason: from getter */
    public String getRepresentationText() {
        return this.representationText;
    }

    /* JADX INFO: renamed from: te, reason: from getter */
    public String getLimitText() {
        return this.limitText;
    }

    public String toString() {
        return "PremierAccessCheckBeforeRequest(cautionTitle=" + Fn() + ", caution=" + c4() + ", representationText=" + In() + ", limitText=" + Gn() + ", offerOptions=" + Hn() + ")";
    }

    public void y6(W w10) {
        this.offerOptions = w10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PremierAccessCheckBeforeRequest(String str, String str2, String str3, String str4, W w10, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? new W() : w10);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PremierAccessCheckBeforeRequest(String str, String str2, String str3, String str4, W<PremierAccessOfferOption> offerOptions) {
        C4448t.f(offerOptions, "offerOptions");
        if (this instanceof o) {
            ((o) this).jj();
        }
        ja(str);
        G(str2);
        Qe(str3);
        fk(str4);
        y6(offerOptions);
    }
}
