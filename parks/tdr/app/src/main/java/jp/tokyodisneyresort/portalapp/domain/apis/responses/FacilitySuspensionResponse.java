package jp.tokyodisneyresort.portalapp.domain.apis.responses;

import io.realm.AbstractC1490c0;
import io.realm.InterfaceC1626x0;
import io.realm.W;
import io.realm.internal.o;
import jp.tokyodisneyresort.portalapp.domain.data.Suspension;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: FacilitySuspensionResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0096\b\u0018\u00002\u00020\u0001Bg\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR(\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001cR(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b \u0010\u0018\u001a\u0004\b!\u0010\u001a\"\u0004\b\"\u0010\u001cR(\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0018\u001a\u0004\b$\u0010\u001a\"\u0004\b%\u0010\u001cR(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b&\u0010\u0018\u001a\u0004\b'\u0010\u001a\"\u0004\b(\u0010\u001cR(\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b)\u0010\u0018\u001a\u0004\b*\u0010\u001a\"\u0004\b+\u0010\u001c¨\u0006,"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FacilitySuspensionResponse;", "Lio/realm/c0;", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/Suspension;", "attractions", "entertainments", "greetings", "shops", "restaurants", "serviceSpots", "<init>", "(Lio/realm/W;Lio/realm/W;Lio/realm/W;Lio/realm/W;Lio/realm/W;Lio/realm/W;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lio/realm/W;", "Zm", "()Lio/realm/W;", "setAttractions", "(Lio/realm/W;)V", "b", "an", "setEntertainments", "c", "bn", "setGreetings", "d", "en", "setShops", "e", "cn", "setRestaurants", "f", "dn", "setServiceSpots", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class FacilitySuspensionResponse extends AbstractC1490c0 implements InterfaceC1626x0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("attractions")
    private W<Suspension> attractions;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("entertainments")
    private W<Suspension> entertainments;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("greetings")
    private W<Suspension> greetings;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("shops")
    private W<Suspension> shops;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @c("restaurants")
    private W<Suspension> restaurants;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @c("serviceSpots")
    private W<Suspension> serviceSpots;

    /* JADX WARN: Multi-variable type inference failed */
    public FacilitySuspensionResponse() {
        this(null, null, null, null, null, null, 63, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public void C2(W w) {
        this.restaurants = w;
    }

    public void E2(W w) {
        this.entertainments = w;
    }

    /* JADX INFO: renamed from: G4, reason: from getter */
    public W getServiceSpots() {
        return this.serviceSpots;
    }

    public void L3(W w) {
        this.shops = w;
    }

    /* JADX INFO: renamed from: Q1, reason: from getter */
    public W getGreetings() {
        return this.greetings;
    }

    public void V3(W w) {
        this.attractions = w;
    }

    public W<Suspension> Zm() {
        return getAttractions();
    }

    public W<Suspension> an() {
        return getEntertainments();
    }

    public W<Suspension> bn() {
        return getGreetings();
    }

    public W<Suspension> cn() {
        return getRestaurants();
    }

    public W<Suspension> dn() {
        return getServiceSpots();
    }

    public W<Suspension> en() {
        return getShops();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FacilitySuspensionResponse)) {
            return false;
        }
        FacilitySuspensionResponse facilitySuspensionResponse = (FacilitySuspensionResponse) other;
        return t.a(Zm(), facilitySuspensionResponse.Zm()) && t.a(an(), facilitySuspensionResponse.an()) && t.a(bn(), facilitySuspensionResponse.bn()) && t.a(en(), facilitySuspensionResponse.en()) && t.a(cn(), facilitySuspensionResponse.cn()) && t.a(dn(), facilitySuspensionResponse.dn());
    }

    public int hashCode() {
        return (((((((((Zm().hashCode() * 31) + an().hashCode()) * 31) + bn().hashCode()) * 31) + en().hashCode()) * 31) + cn().hashCode()) * 31) + dn().hashCode();
    }

    public void k2(W w) {
        this.greetings = w;
    }

    public void k5(W w) {
        this.serviceSpots = w;
    }

    /* JADX INFO: renamed from: l3, reason: from getter */
    public W getShops() {
        return this.shops;
    }

    /* JADX INFO: renamed from: p2, reason: from getter */
    public W getEntertainments() {
        return this.entertainments;
    }

    /* JADX INFO: renamed from: r2, reason: from getter */
    public W getRestaurants() {
        return this.restaurants;
    }

    public String toString() {
        return "FacilitySuspensionResponse(attractions=" + Zm() + ", entertainments=" + an() + ", greetings=" + bn() + ", shops=" + en() + ", restaurants=" + cn() + ", serviceSpots=" + dn() + ")";
    }

    /* JADX INFO: renamed from: w3, reason: from getter */
    public W getAttractions() {
        return this.attractions;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ FacilitySuspensionResponse(W w, W w2, W w3, W w8, W w9, W w10, int i, k kVar) {
        this((i & 1) != 0 ? new W() : w, (i & 2) != 0 ? new W() : w2, (i & 4) != 0 ? new W() : w3, (i & 8) != 0 ? new W() : w8, (i & 16) != 0 ? new W() : w9, (i & 32) != 0 ? new W() : w10);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FacilitySuspensionResponse(W<Suspension> w, W<Suspension> w2, W<Suspension> w3, W<Suspension> w8, W<Suspension> w9, W<Suspension> w10) {
        t.f(w, "attractions");
        t.f(w2, "entertainments");
        t.f(w3, "greetings");
        t.f(w8, "shops");
        t.f(w9, "restaurants");
        t.f(w10, "serviceSpots");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        V3(w);
        E2(w2);
        k2(w3);
        L3(w8);
        C2(w9);
        k5(w10);
    }
}
