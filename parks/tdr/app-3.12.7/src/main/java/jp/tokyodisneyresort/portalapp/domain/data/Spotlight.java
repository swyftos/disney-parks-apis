package jp.tokyodisneyresort.portalapp.domain.data;

import L7.B0;
import io.realm.AbstractC3465c0;
import io.realm.InterfaceC3493g4;
import io.realm.internal.o;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: Spotlight.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0096\b\u0018\u00002\u00020\u0001BI\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u000f\"\u0004\b!\u0010\"R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010\t\u001a\u00020\b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u0010\n\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b/\u0010\u001f\u001a\u0004\b0\u0010\u000f\"\u0004\b1\u0010\"R$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b2\u0010\u001f\u001a\u0004\b3\u0010\u000f\"\u0004\b4\u0010\"R(\u0010;\u001a\u0004\u0018\u0001052\b\u00106\u001a\u0004\u0018\u0001058V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b7\u00108\"\u0004\b9\u0010:¨\u0006<"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/Spotlight;", "Lio/realm/c0;", "Ljp/tokyodisneyresort/portalapp/domain/data/SpotlightBanner;", "banner", "", "bodyTextUrl", "Ljp/tokyodisneyresort/portalapp/domain/data/SpotlightButton;", "button", "", "weight", "analyticsName", "spotlightIdentifierValue", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/SpotlightBanner;Ljava/lang/String;Ljp/tokyodisneyresort/portalapp/domain/data/SpotlightButton;JLjava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/SpotlightBanner;", "Gn", "()Ljp/tokyodisneyresort/portalapp/domain/data/SpotlightBanner;", "setBanner", "(Ljp/tokyodisneyresort/portalapp/domain/data/SpotlightBanner;)V", "b", "Ljava/lang/String;", "Hn", "setBodyTextUrl", "(Ljava/lang/String;)V", "c", "Ljp/tokyodisneyresort/portalapp/domain/data/SpotlightButton;", "In", "()Ljp/tokyodisneyresort/portalapp/domain/data/SpotlightButton;", "setButton", "(Ljp/tokyodisneyresort/portalapp/domain/data/SpotlightButton;)V", "d", "J", "U9", "()J", "setWeight", "(J)V", "e", "Fn", "setAnalyticsName", "f", "Kn", "setSpotlightIdentifierValue", "LL7/B0;", "value", "Jn", "()LL7/B0;", "setSpotlightId", "(LL7/B0;)V", "spotlightId", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class Spotlight extends AbstractC3465c0 implements InterfaceC3493g4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("banner")
    private SpotlightBanner banner;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("bodyTextUrl")
    private String bodyTextUrl;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("button")
    private SpotlightButton button;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("weight")
    private long weight;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @c("analyticsName")
    private String analyticsName;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @c("spotlightId")
    private String spotlightIdentifierValue;

    /* JADX WARN: Multi-variable type inference failed */
    public Spotlight() {
        this(null, null, null, 0L, null, null, 63, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public String Fn() {
        return getAnalyticsName();
    }

    public SpotlightBanner Gn() {
        return getBanner();
    }

    public String Hn() {
        return getBodyTextUrl();
    }

    public SpotlightButton In() {
        return getButton();
    }

    public B0 Jn() {
        for (B0 b10 : B0.values()) {
            if (C4448t.a(b10.getValue(), Kn())) {
                return b10;
            }
        }
        return null;
    }

    public String Kn() {
        return getSpotlightIdentifierValue();
    }

    public long U9() {
        return getWeight();
    }

    public void Yi(String str) {
        this.bodyTextUrl = str;
    }

    public void ca(String str) {
        this.spotlightIdentifierValue = str;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public long getWeight() {
        return this.weight;
    }

    /* JADX INFO: renamed from: ef, reason: from getter */
    public SpotlightBanner getBanner() {
        return this.banner;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Spotlight)) {
            return false;
        }
        Spotlight spotlight = (Spotlight) other;
        return C4448t.a(Gn(), spotlight.Gn()) && C4448t.a(Hn(), spotlight.Hn()) && C4448t.a(In(), spotlight.In()) && U9() == spotlight.U9() && C4448t.a(Fn(), spotlight.Fn()) && C4448t.a(Kn(), spotlight.Kn());
    }

    /* JADX INFO: renamed from: fi, reason: from getter */
    public String getSpotlightIdentifierValue() {
        return this.spotlightIdentifierValue;
    }

    public int hashCode() {
        return ((((((((((Gn() == null ? 0 : Gn().hashCode()) * 31) + Hn().hashCode()) * 31) + (In() == null ? 0 : In().hashCode())) * 31) + Long.hashCode(U9())) * 31) + Fn().hashCode()) * 31) + (Kn() != null ? Kn().hashCode() : 0);
    }

    public void hj(SpotlightButton spotlightButton) {
        this.button = spotlightButton;
    }

    public void j(long j10) {
        this.weight = j10;
    }

    public void q(String str) {
        this.analyticsName = str;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public String getAnalyticsName() {
        return this.analyticsName;
    }

    public String toString() {
        return "Spotlight(banner=" + Gn() + ", bodyTextUrl=" + Hn() + ", button=" + In() + ", weight=" + U9() + ", analyticsName=" + Fn() + ", spotlightIdentifierValue=" + Kn() + ")";
    }

    /* JADX INFO: renamed from: u7, reason: from getter */
    public String getBodyTextUrl() {
        return this.bodyTextUrl;
    }

    /* JADX INFO: renamed from: yk, reason: from getter */
    public SpotlightButton getButton() {
        return this.button;
    }

    public void zb(SpotlightBanner spotlightBanner) {
        this.banner = spotlightBanner;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ Spotlight(SpotlightBanner spotlightBanner, String str, SpotlightButton spotlightButton, long j10, String str2, String str3, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? null : spotlightBanner, (i10 & 2) != 0 ? "" : str, (i10 & 4) != 0 ? null : spotlightButton, (i10 & 8) != 0 ? 0L : j10, (i10 & 16) != 0 ? "" : str2, (i10 & 32) != 0 ? null : str3);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Spotlight(SpotlightBanner spotlightBanner, String bodyTextUrl, SpotlightButton spotlightButton, long j10, String analyticsName, String str) {
        C4448t.f(bodyTextUrl, "bodyTextUrl");
        C4448t.f(analyticsName, "analyticsName");
        if (this instanceof o) {
            ((o) this).jj();
        }
        zb(spotlightBanner);
        Yi(bodyTextUrl);
        hj(spotlightButton);
        j(j10);
        q(analyticsName);
        ca(str);
    }
}
