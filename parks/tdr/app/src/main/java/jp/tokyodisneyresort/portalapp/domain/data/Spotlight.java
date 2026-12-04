package jp.tokyodisneyresort.portalapp.domain.data;

import O7.B0;
import io.realm.AbstractC1490c0;
import io.realm.InterfaceC1494c4;
import io.realm.internal.o;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: Spotlight.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0096\b\u0018\u00002\u00020\u0001BI\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u000f\"\u0004\b!\u0010\"R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010\t\u001a\u00020\b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u0010\n\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b/\u0010\u001f\u001a\u0004\b0\u0010\u000f\"\u0004\b1\u0010\"R$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b2\u0010\u001f\u001a\u0004\b3\u0010\u000f\"\u0004\b4\u0010\"R(\u0010;\u001a\u0004\u0018\u0001052\b\u00106\u001a\u0004\u0018\u0001058V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b7\u00108\"\u0004\b9\u0010:¨\u0006<"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/Spotlight;", "Lio/realm/c0;", "Ljp/tokyodisneyresort/portalapp/domain/data/SpotlightBanner;", "banner", "", "bodyTextUrl", "Ljp/tokyodisneyresort/portalapp/domain/data/SpotlightButton;", "button", "", "weight", "analyticsName", "spotlightIdentifierValue", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/SpotlightBanner;Ljava/lang/String;Ljp/tokyodisneyresort/portalapp/domain/data/SpotlightButton;JLjava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/SpotlightBanner;", "an", "()Ljp/tokyodisneyresort/portalapp/domain/data/SpotlightBanner;", "setBanner", "(Ljp/tokyodisneyresort/portalapp/domain/data/SpotlightBanner;)V", "b", "Ljava/lang/String;", "bn", "setBodyTextUrl", "(Ljava/lang/String;)V", "c", "Ljp/tokyodisneyresort/portalapp/domain/data/SpotlightButton;", "cn", "()Ljp/tokyodisneyresort/portalapp/domain/data/SpotlightButton;", "setButton", "(Ljp/tokyodisneyresort/portalapp/domain/data/SpotlightButton;)V", "d", "J", "N9", "()J", "setWeight", "(J)V", "e", "Zm", "setAnalyticsName", "f", "en", "setSpotlightIdentifierValue", "LO7/B0;", "value", "dn", "()LO7/B0;", "setSpotlightId", "(LO7/B0;)V", "spotlightId", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class Spotlight extends AbstractC1490c0 implements InterfaceC1494c4 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("banner")
    private SpotlightBanner banner;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("bodyTextUrl")
    private String bodyTextUrl;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("button")
    private SpotlightButton button;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("weight")
    private long weight;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @c("analyticsName")
    private String analyticsName;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @c("spotlightId")
    private String spotlightIdentifierValue;

    /* JADX WARN: Multi-variable type inference failed */
    public Spotlight() {
        this(null, null, null, 0L, null, null, 63, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public void Ai(String str) {
        this.bodyTextUrl = str;
    }

    /* JADX INFO: renamed from: Jh, reason: from getter */
    public String getSpotlightIdentifierValue() {
        return this.spotlightIdentifierValue;
    }

    public void Ji(SpotlightButton spotlightButton) {
        this.button = spotlightButton;
    }

    public long N9() {
        return getWeight();
    }

    /* JADX INFO: renamed from: Oe, reason: from getter */
    public SpotlightBanner getBanner() {
        return this.banner;
    }

    public void V9(String str) {
        this.spotlightIdentifierValue = str;
    }

    /* JADX INFO: renamed from: Yj, reason: from getter */
    public SpotlightButton getButton() {
        return this.button;
    }

    public String Zm() {
        return getAnalyticsName();
    }

    public SpotlightBanner an() {
        return getBanner();
    }

    public String bn() {
        return getBodyTextUrl();
    }

    public SpotlightButton cn() {
        return getButton();
    }

    public B0 dn() {
        for (B0 b0 : B0.values()) {
            if (t.a(b0.getValue(), en())) {
                return b0;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public long getWeight() {
        return this.weight;
    }

    public String en() {
        return getSpotlightIdentifierValue();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Spotlight)) {
            return false;
        }
        Spotlight spotlight = (Spotlight) other;
        return t.a(an(), spotlight.an()) && t.a(bn(), spotlight.bn()) && t.a(cn(), spotlight.cn()) && N9() == spotlight.N9() && t.a(Zm(), spotlight.Zm()) && t.a(en(), spotlight.en());
    }

    public void h(long j) {
        this.weight = j;
    }

    public int hashCode() {
        return ((((((((((an() == null ? 0 : an().hashCode()) * 31) + bn().hashCode()) * 31) + (cn() == null ? 0 : cn().hashCode())) * 31) + Long.hashCode(N9())) * 31) + Zm().hashCode()) * 31) + (en() != null ? en().hashCode() : 0);
    }

    public void pb(SpotlightBanner spotlightBanner) {
        this.banner = spotlightBanner;
    }

    public void q(String str) {
        this.analyticsName = str;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public String getAnalyticsName() {
        return this.analyticsName;
    }

    /* JADX INFO: renamed from: t7, reason: from getter */
    public String getBodyTextUrl() {
        return this.bodyTextUrl;
    }

    public String toString() {
        return "Spotlight(banner=" + an() + ", bodyTextUrl=" + bn() + ", button=" + cn() + ", weight=" + N9() + ", analyticsName=" + Zm() + ", spotlightIdentifierValue=" + en() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ Spotlight(SpotlightBanner spotlightBanner, String str, SpotlightButton spotlightButton, long j, String str2, String str3, int i, k kVar) {
        this((i & 1) != 0 ? null : spotlightBanner, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? null : spotlightButton, (i & 8) != 0 ? 0L : j, (i & 16) != 0 ? "" : str2, (i & 32) != 0 ? null : str3);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Spotlight(SpotlightBanner spotlightBanner, String str, SpotlightButton spotlightButton, long j, String str2, String str3) {
        t.f(str, "bodyTextUrl");
        t.f(str2, "analyticsName");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        pb(spotlightBanner);
        Ai(str);
        Ji(spotlightButton);
        h(j);
        q(str2);
        V9(str3);
    }
}
