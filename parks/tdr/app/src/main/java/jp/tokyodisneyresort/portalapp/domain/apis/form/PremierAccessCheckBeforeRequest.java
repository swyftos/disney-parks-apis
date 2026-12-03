package jp.tokyodisneyresort.portalapp.domain.apis.form;

import io.realm.AbstractC1490c0;
import io.realm.InterfaceC1575n0;
import io.realm.W;
import io.realm.internal.o;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessOfferOption;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: PremierAccessCheckBeforeRequest.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0096\b\u0018\u00002\u00020\u0001BG\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\r\"\u0004\b\u0019\u0010\u001aR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\r\"\u0004\b\u001d\u0010\u001aR$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0017\u001a\u0004\b\u001f\u0010\r\"\u0004\b \u0010\u001aR$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0017\u001a\u0004\b\"\u0010\r\"\u0004\b#\u0010\u001aR(\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006*"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/form/PremierAccessCheckBeforeRequest;", "Lio/realm/c0;", "", "cautionTitle", "caution", "representationText", "limitText", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessOfferOption;", "offerOptions", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lio/realm/W;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "Zm", "setCautionTitle", "(Ljava/lang/String;)V", "b", "c4", "setCaution", "c", "cn", "setRepresentationText", "d", "an", "setLimitText", "e", "Lio/realm/W;", "bn", "()Lio/realm/W;", "setOfferOptions", "(Lio/realm/W;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class PremierAccessCheckBeforeRequest extends AbstractC1490c0 implements InterfaceC1575n0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("cautionTitle")
    private String cautionTitle;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("caution")
    private String caution;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("representationText")
    private String representationText;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("limitText")
    private String limitText;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @c("offerOptions")
    private W<PremierAccessOfferOption> offerOptions;

    /* JADX WARN: Multi-variable type inference failed */
    public PremierAccessCheckBeforeRequest() {
        this(null, null, null, null, null, 31, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public void Ae(String str) {
        this.representationText = str;
    }

    public void Fj(String str) {
        this.limitText = str;
    }

    public void G(String str) {
        this.caution = str;
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public String getCaution() {
        return this.caution;
    }

    /* JADX INFO: renamed from: Kj, reason: from getter */
    public String getRepresentationText() {
        return this.representationText;
    }

    /* JADX INFO: renamed from: Y5, reason: from getter */
    public W getOfferOptions() {
        return this.offerOptions;
    }

    public String Zm() {
        return getCautionTitle();
    }

    public String an() {
        return getLimitText();
    }

    public W<PremierAccessOfferOption> bn() {
        return getOfferOptions();
    }

    public String c4() {
        return getCaution();
    }

    public void ca(String str) {
        this.cautionTitle = str;
    }

    public String cn() {
        return getRepresentationText();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PremierAccessCheckBeforeRequest)) {
            return false;
        }
        PremierAccessCheckBeforeRequest premierAccessCheckBeforeRequest = (PremierAccessCheckBeforeRequest) other;
        return t.a(Zm(), premierAccessCheckBeforeRequest.Zm()) && t.a(c4(), premierAccessCheckBeforeRequest.c4()) && t.a(cn(), premierAccessCheckBeforeRequest.cn()) && t.a(an(), premierAccessCheckBeforeRequest.an()) && t.a(bn(), premierAccessCheckBeforeRequest.bn());
    }

    /* JADX INFO: renamed from: fe, reason: from getter */
    public String getLimitText() {
        return this.limitText;
    }

    public int hashCode() {
        return ((((((((Zm() == null ? 0 : Zm().hashCode()) * 31) + (c4() == null ? 0 : c4().hashCode())) * 31) + (cn() == null ? 0 : cn().hashCode())) * 31) + (an() != null ? an().hashCode() : 0)) * 31) + bn().hashCode();
    }

    public String toString() {
        return "PremierAccessCheckBeforeRequest(cautionTitle=" + Zm() + ", caution=" + c4() + ", representationText=" + cn() + ", limitText=" + an() + ", offerOptions=" + bn() + ")";
    }

    /* JADX INFO: renamed from: vj, reason: from getter */
    public String getCautionTitle() {
        return this.cautionTitle;
    }

    public void y6(W w) {
        this.offerOptions = w;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PremierAccessCheckBeforeRequest(String str, String str2, String str3, String str4, W w, int i, k kVar) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? new W() : w);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PremierAccessCheckBeforeRequest(String str, String str2, String str3, String str4, W<PremierAccessOfferOption> w) {
        t.f(w, "offerOptions");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        ca(str);
        G(str2);
        Ae(str3);
        Fj(str4);
        y6(w);
    }
}
