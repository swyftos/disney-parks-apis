package jp.tokyodisneyresort.portalapp.domain.apis.responses;

import io.realm.AbstractC3465c0;
import io.realm.InterfaceC3607x0;
import io.realm.W;
import io.realm.internal.o;
import jp.tokyodisneyresort.portalapp.domain.data.Suspension;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: FacilitySuspensionResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0096\b\u0018\u00002\u00020\u0001Bg\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR(\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001cR(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b \u0010\u0018\u001a\u0004\b!\u0010\u001a\"\u0004\b\"\u0010\u001cR(\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0018\u001a\u0004\b$\u0010\u001a\"\u0004\b%\u0010\u001cR(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b&\u0010\u0018\u001a\u0004\b'\u0010\u001a\"\u0004\b(\u0010\u001cR(\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b)\u0010\u0018\u001a\u0004\b*\u0010\u001a\"\u0004\b+\u0010\u001c¨\u0006,"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FacilitySuspensionResponse;", "Lio/realm/c0;", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/Suspension;", "attractions", "entertainments", "greetings", "shops", "restaurants", "serviceSpots", "<init>", "(Lio/realm/W;Lio/realm/W;Lio/realm/W;Lio/realm/W;Lio/realm/W;Lio/realm/W;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lio/realm/W;", "Fn", "()Lio/realm/W;", "setAttractions", "(Lio/realm/W;)V", "b", "Gn", "setEntertainments", "c", "Hn", "setGreetings", "d", "Kn", "setShops", "e", "In", "setRestaurants", "f", "Jn", "setServiceSpots", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class FacilitySuspensionResponse extends AbstractC3465c0 implements InterfaceC3607x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("attractions")
    private W<Suspension> attractions;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("entertainments")
    private W<Suspension> entertainments;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("greetings")
    private W<Suspension> greetings;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("shops")
    private W<Suspension> shops;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @c("restaurants")
    private W<Suspension> restaurants;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @c("serviceSpots")
    private W<Suspension> serviceSpots;

    /* JADX WARN: Multi-variable type inference failed */
    public FacilitySuspensionResponse() {
        this(null, null, null, null, null, null, 63, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public void C2(W w10) {
        this.restaurants = w10;
    }

    public void E2(W w10) {
        this.entertainments = w10;
    }

    public W<Suspension> Fn() {
        return getAttractions();
    }

    /* JADX INFO: renamed from: G4, reason: from getter */
    public W getServiceSpots() {
        return this.serviceSpots;
    }

    public W<Suspension> Gn() {
        return getEntertainments();
    }

    public W<Suspension> Hn() {
        return getGreetings();
    }

    public W<Suspension> In() {
        return getRestaurants();
    }

    public W<Suspension> Jn() {
        return getServiceSpots();
    }

    public W<Suspension> Kn() {
        return getShops();
    }

    public void L3(W w10) {
        this.shops = w10;
    }

    /* JADX INFO: renamed from: S1, reason: from getter */
    public W getGreetings() {
        return this.greetings;
    }

    public void V3(W w10) {
        this.attractions = w10;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FacilitySuspensionResponse)) {
            return false;
        }
        FacilitySuspensionResponse facilitySuspensionResponse = (FacilitySuspensionResponse) other;
        return C4448t.a(Fn(), facilitySuspensionResponse.Fn()) && C4448t.a(Gn(), facilitySuspensionResponse.Gn()) && C4448t.a(Hn(), facilitySuspensionResponse.Hn()) && C4448t.a(Kn(), facilitySuspensionResponse.Kn()) && C4448t.a(In(), facilitySuspensionResponse.In()) && C4448t.a(Jn(), facilitySuspensionResponse.Jn());
    }

    public int hashCode() {
        return (((((((((Fn().hashCode() * 31) + Gn().hashCode()) * 31) + Hn().hashCode()) * 31) + Kn().hashCode()) * 31) + In().hashCode()) * 31) + Jn().hashCode();
    }

    public void k2(W w10) {
        this.greetings = w10;
    }

    public void k5(W w10) {
        this.serviceSpots = w10;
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
        return "FacilitySuspensionResponse(attractions=" + Fn() + ", entertainments=" + Gn() + ", greetings=" + Hn() + ", shops=" + Kn() + ", restaurants=" + In() + ", serviceSpots=" + Jn() + ")";
    }

    /* JADX INFO: renamed from: w3, reason: from getter */
    public W getAttractions() {
        return this.attractions;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ FacilitySuspensionResponse(W w10, W w11, W w12, W w13, W w14, W w15, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? new W() : w10, (i10 & 2) != 0 ? new W() : w11, (i10 & 4) != 0 ? new W() : w12, (i10 & 8) != 0 ? new W() : w13, (i10 & 16) != 0 ? new W() : w14, (i10 & 32) != 0 ? new W() : w15);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FacilitySuspensionResponse(W<Suspension> attractions, W<Suspension> entertainments, W<Suspension> greetings, W<Suspension> shops, W<Suspension> restaurants, W<Suspension> serviceSpots) {
        C4448t.f(attractions, "attractions");
        C4448t.f(entertainments, "entertainments");
        C4448t.f(greetings, "greetings");
        C4448t.f(shops, "shops");
        C4448t.f(restaurants, "restaurants");
        C4448t.f(serviceSpots, "serviceSpots");
        if (this instanceof o) {
            ((o) this).jj();
        }
        V3(attractions);
        E2(entertainments);
        k2(greetings);
        L3(shops);
        C2(restaurants);
        k5(serviceSpots);
    }
}
