package jp.tokyodisneyresort.portalapp.domain.apis.responses;

import io.realm.AbstractC3465c0;
import io.realm.InterfaceC3585t0;
import io.realm.W;
import io.realm.internal.o;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionV2;
import jp.tokyodisneyresort.portalapp.domain.data.Entertainment;
import jp.tokyodisneyresort.portalapp.domain.data.Greeting;
import jp.tokyodisneyresort.portalapp.domain.data.HotelSpot;
import jp.tokyodisneyresort.portalapp.domain.data.Restaurant;
import jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot;
import jp.tokyodisneyresort.portalapp.domain.data.Shop;
import jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto;
import jp.tokyodisneyresort.portalapp.domain.data.Station;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: FacilitiesResponseV4.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b!\b\u0096\b\u0018\u00002\u00020\u0001B\u0097\u0001\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0002\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0002\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0002\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0002\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0002\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b(\u0010#\u001a\u0004\b)\u0010%\"\u0004\b*\u0010'R(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b+\u0010#\u001a\u0004\b,\u0010%\"\u0004\b-\u0010'R(\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b.\u0010#\u001a\u0004\b/\u0010%\"\u0004\b0\u0010'R(\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b1\u0010#\u001a\u0004\b2\u0010%\"\u0004\b3\u0010'R(\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b4\u0010#\u001a\u0004\b5\u0010%\"\u0004\b6\u0010'R(\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b7\u0010#\u001a\u0004\b8\u0010%\"\u0004\b9\u0010'R(\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b:\u0010#\u001a\u0004\b;\u0010%\"\u0004\b<\u0010'R(\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b=\u0010#\u001a\u0004\b>\u0010%\"\u0004\b?\u0010'¨\u0006@"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FacilitiesResponseV4;", "Lio/realm/c0;", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;", "attractions", "Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;", "entertainments", "Ljp/tokyodisneyresort/portalapp/domain/data/Greeting;", "greetings", "Ljp/tokyodisneyresort/portalapp/domain/data/Shop;", "shops", "Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;", "restaurants", "Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpot;", "serviceSpots", "Ljp/tokyodisneyresort/portalapp/domain/data/HotelSpot;", "hotelSpots", "Ljp/tokyodisneyresort/portalapp/domain/data/Station;", "stations", "Ljp/tokyodisneyresort/portalapp/domain/data/SnapPhoto;", "snapPhotos", "<init>", "(Lio/realm/W;Lio/realm/W;Lio/realm/W;Lio/realm/W;Lio/realm/W;Lio/realm/W;Lio/realm/W;Lio/realm/W;Lio/realm/W;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lio/realm/W;", "Fn", "()Lio/realm/W;", "setAttractions", "(Lio/realm/W;)V", "b", "Gn", "setEntertainments", "c", "Hn", "setGreetings", "d", "Ln", "setShops", "e", "Jn", "setRestaurants", "f", "Kn", "setServiceSpots", "g", "In", "setHotelSpots", "h", "Nn", "setStations", "i", "Mn", "setSnapPhotos", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class FacilitiesResponseV4 extends AbstractC3465c0 implements InterfaceC3585t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("attractions")
    private W<AttractionV2> attractions;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("entertainments")
    private W<Entertainment> entertainments;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("greetings")
    private W<Greeting> greetings;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("shops")
    private W<Shop> shops;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @c("restaurants")
    private W<Restaurant> restaurants;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @c("serviceSpots")
    private W<ServiceSpot> serviceSpots;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @c("hotelSpots")
    private W<HotelSpot> hotelSpots;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @c("stations")
    private W<Station> stations;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @c("snapPhotos")
    private W<SnapPhoto> snapPhotos;

    /* JADX WARN: Multi-variable type inference failed */
    public FacilitiesResponseV4() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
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

    public W<AttractionV2> Fn() {
        return getAttractions();
    }

    /* JADX INFO: renamed from: G4, reason: from getter */
    public W getServiceSpots() {
        return this.serviceSpots;
    }

    public W<Entertainment> Gn() {
        return getEntertainments();
    }

    public void H4(W w10) {
        this.snapPhotos = w10;
    }

    public W<Greeting> Hn() {
        return getGreetings();
    }

    /* JADX INFO: renamed from: Ik, reason: from getter */
    public W getStations() {
        return this.stations;
    }

    public W<HotelSpot> In() {
        return getHotelSpots();
    }

    public W<Restaurant> Jn() {
        return getRestaurants();
    }

    public W<ServiceSpot> Kn() {
        return getServiceSpots();
    }

    public void L3(W w10) {
        this.shops = w10;
    }

    public W<Shop> Ln() {
        return getShops();
    }

    public W<SnapPhoto> Mn() {
        return getSnapPhotos();
    }

    public W<Station> Nn() {
        return getStations();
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
        if (!(other instanceof FacilitiesResponseV4)) {
            return false;
        }
        FacilitiesResponseV4 facilitiesResponseV4 = (FacilitiesResponseV4) other;
        return C4448t.a(Fn(), facilitiesResponseV4.Fn()) && C4448t.a(Gn(), facilitiesResponseV4.Gn()) && C4448t.a(Hn(), facilitiesResponseV4.Hn()) && C4448t.a(Ln(), facilitiesResponseV4.Ln()) && C4448t.a(Jn(), facilitiesResponseV4.Jn()) && C4448t.a(Kn(), facilitiesResponseV4.Kn()) && C4448t.a(In(), facilitiesResponseV4.In()) && C4448t.a(Nn(), facilitiesResponseV4.Nn()) && C4448t.a(Mn(), facilitiesResponseV4.Mn());
    }

    public int hashCode() {
        return (((((((((((((((Fn().hashCode() * 31) + Gn().hashCode()) * 31) + Hn().hashCode()) * 31) + Ln().hashCode()) * 31) + Jn().hashCode()) * 31) + Kn().hashCode()) * 31) + In().hashCode()) * 31) + Nn().hashCode()) * 31) + Mn().hashCode();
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

    /* JADX INFO: renamed from: pd, reason: from getter */
    public W getHotelSpots() {
        return this.hotelSpots;
    }

    /* JADX INFO: renamed from: r2, reason: from getter */
    public W getRestaurants() {
        return this.restaurants;
    }

    public void tc(W w10) {
        this.hotelSpots = w10;
    }

    public String toString() {
        return "FacilitiesResponseV4(attractions=" + Fn() + ", entertainments=" + Gn() + ", greetings=" + Hn() + ", shops=" + Ln() + ", restaurants=" + Jn() + ", serviceSpots=" + Kn() + ", hotelSpots=" + In() + ", stations=" + Nn() + ", snapPhotos=" + Mn() + ")";
    }

    /* JADX INFO: renamed from: v4, reason: from getter */
    public W getSnapPhotos() {
        return this.snapPhotos;
    }

    /* JADX INFO: renamed from: w3, reason: from getter */
    public W getAttractions() {
        return this.attractions;
    }

    public void w8(W w10) {
        this.stations = w10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ FacilitiesResponseV4(W w10, W w11, W w12, W w13, W w14, W w15, W w16, W w17, W w18, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? new W() : w10, (i10 & 2) != 0 ? new W() : w11, (i10 & 4) != 0 ? new W() : w12, (i10 & 8) != 0 ? new W() : w13, (i10 & 16) != 0 ? new W() : w14, (i10 & 32) != 0 ? new W() : w15, (i10 & 64) != 0 ? new W() : w16, (i10 & 128) != 0 ? new W() : w17, (i10 & 256) != 0 ? new W() : w18);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FacilitiesResponseV4(W<AttractionV2> attractions, W<Entertainment> entertainments, W<Greeting> greetings, W<Shop> shops, W<Restaurant> restaurants, W<ServiceSpot> serviceSpots, W<HotelSpot> hotelSpots, W<Station> stations, W<SnapPhoto> snapPhotos) {
        C4448t.f(attractions, "attractions");
        C4448t.f(entertainments, "entertainments");
        C4448t.f(greetings, "greetings");
        C4448t.f(shops, "shops");
        C4448t.f(restaurants, "restaurants");
        C4448t.f(serviceSpots, "serviceSpots");
        C4448t.f(hotelSpots, "hotelSpots");
        C4448t.f(stations, "stations");
        C4448t.f(snapPhotos, "snapPhotos");
        if (this instanceof o) {
            ((o) this).jj();
        }
        V3(attractions);
        E2(entertainments);
        k2(greetings);
        L3(shops);
        C2(restaurants);
        k5(serviceSpots);
        tc(hotelSpots);
        w8(stations);
        H4(snapPhotos);
    }
}
