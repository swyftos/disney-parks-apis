package jp.tokyodisneyresort.portalapp.domain.apis.responses;

import io.realm.AbstractC1490c0;
import io.realm.InterfaceC1606t0;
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
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: FacilitiesResponseV4.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b!\b\u0096\b\u0018\u00002\u00020\u0001B\u0097\u0001\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0002\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0002\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0002\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0002\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0002\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b(\u0010#\u001a\u0004\b)\u0010%\"\u0004\b*\u0010'R(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b+\u0010#\u001a\u0004\b,\u0010%\"\u0004\b-\u0010'R(\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b.\u0010#\u001a\u0004\b/\u0010%\"\u0004\b0\u0010'R(\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b1\u0010#\u001a\u0004\b2\u0010%\"\u0004\b3\u0010'R(\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b4\u0010#\u001a\u0004\b5\u0010%\"\u0004\b6\u0010'R(\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b7\u0010#\u001a\u0004\b8\u0010%\"\u0004\b9\u0010'R(\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b:\u0010#\u001a\u0004\b;\u0010%\"\u0004\b<\u0010'R(\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b=\u0010#\u001a\u0004\b>\u0010%\"\u0004\b?\u0010'¨\u0006@"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FacilitiesResponseV4;", "Lio/realm/c0;", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;", "attractions", "Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;", "entertainments", "Ljp/tokyodisneyresort/portalapp/domain/data/Greeting;", "greetings", "Ljp/tokyodisneyresort/portalapp/domain/data/Shop;", "shops", "Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;", "restaurants", "Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpot;", "serviceSpots", "Ljp/tokyodisneyresort/portalapp/domain/data/HotelSpot;", "hotelSpots", "Ljp/tokyodisneyresort/portalapp/domain/data/Station;", "stations", "Ljp/tokyodisneyresort/portalapp/domain/data/SnapPhoto;", "snapPhotos", "<init>", "(Lio/realm/W;Lio/realm/W;Lio/realm/W;Lio/realm/W;Lio/realm/W;Lio/realm/W;Lio/realm/W;Lio/realm/W;Lio/realm/W;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lio/realm/W;", "Zm", "()Lio/realm/W;", "setAttractions", "(Lio/realm/W;)V", "b", "an", "setEntertainments", "c", "bn", "setGreetings", "d", "fn", "setShops", "e", "dn", "setRestaurants", "f", "en", "setServiceSpots", "g", "cn", "setHotelSpots", "h", "hn", "setStations", "i", "gn", "setSnapPhotos", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class FacilitiesResponseV4 extends AbstractC1490c0 implements InterfaceC1606t0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("attractions")
    private W<AttractionV2> attractions;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("entertainments")
    private W<Entertainment> entertainments;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("greetings")
    private W<Greeting> greetings;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("shops")
    private W<Shop> shops;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @c("restaurants")
    private W<Restaurant> restaurants;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @c("serviceSpots")
    private W<ServiceSpot> serviceSpots;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @c("hotelSpots")
    private W<HotelSpot> hotelSpots;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @c("stations")
    private W<Station> stations;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @c("snapPhotos")
    private W<SnapPhoto> snapPhotos;

    /* JADX WARN: Multi-variable type inference failed */
    public FacilitiesResponseV4() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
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

    public void H4(W w) {
        this.snapPhotos = w;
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

    public W<AttractionV2> Zm() {
        return getAttractions();
    }

    public W<Entertainment> an() {
        return getEntertainments();
    }

    public W<Greeting> bn() {
        return getGreetings();
    }

    /* JADX INFO: renamed from: cd, reason: from getter */
    public W getHotelSpots() {
        return this.hotelSpots;
    }

    public W<HotelSpot> cn() {
        return getHotelSpots();
    }

    public W<Restaurant> dn() {
        return getRestaurants();
    }

    public W<ServiceSpot> en() {
        return getServiceSpots();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FacilitiesResponseV4)) {
            return false;
        }
        FacilitiesResponseV4 facilitiesResponseV4 = (FacilitiesResponseV4) other;
        return t.a(Zm(), facilitiesResponseV4.Zm()) && t.a(an(), facilitiesResponseV4.an()) && t.a(bn(), facilitiesResponseV4.bn()) && t.a(fn(), facilitiesResponseV4.fn()) && t.a(dn(), facilitiesResponseV4.dn()) && t.a(en(), facilitiesResponseV4.en()) && t.a(cn(), facilitiesResponseV4.cn()) && t.a(hn(), facilitiesResponseV4.hn()) && t.a(gn(), facilitiesResponseV4.gn());
    }

    public W<Shop> fn() {
        return getShops();
    }

    public W<SnapPhoto> gn() {
        return getSnapPhotos();
    }

    public int hashCode() {
        return (((((((((((((((Zm().hashCode() * 31) + an().hashCode()) * 31) + bn().hashCode()) * 31) + fn().hashCode()) * 31) + dn().hashCode()) * 31) + en().hashCode()) * 31) + cn().hashCode()) * 31) + hn().hashCode()) * 31) + gn().hashCode();
    }

    public void hc(W w) {
        this.hotelSpots = w;
    }

    public W<Station> hn() {
        return getStations();
    }

    /* JADX INFO: renamed from: ik, reason: from getter */
    public W getStations() {
        return this.stations;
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

    public void s8(W w) {
        this.stations = w;
    }

    public String toString() {
        return "FacilitiesResponseV4(attractions=" + Zm() + ", entertainments=" + an() + ", greetings=" + bn() + ", shops=" + fn() + ", restaurants=" + dn() + ", serviceSpots=" + en() + ", hotelSpots=" + cn() + ", stations=" + hn() + ", snapPhotos=" + gn() + ")";
    }

    /* JADX INFO: renamed from: v4, reason: from getter */
    public W getSnapPhotos() {
        return this.snapPhotos;
    }

    /* JADX INFO: renamed from: w3, reason: from getter */
    public W getAttractions() {
        return this.attractions;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ FacilitiesResponseV4(W w, W w2, W w3, W w8, W w9, W w10, W w11, W w12, W w13, int i, k kVar) {
        this((i & 1) != 0 ? new W() : w, (i & 2) != 0 ? new W() : w2, (i & 4) != 0 ? new W() : w3, (i & 8) != 0 ? new W() : w8, (i & 16) != 0 ? new W() : w9, (i & 32) != 0 ? new W() : w10, (i & 64) != 0 ? new W() : w11, (i & 128) != 0 ? new W() : w12, (i & 256) != 0 ? new W() : w13);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FacilitiesResponseV4(W<AttractionV2> w, W<Entertainment> w2, W<Greeting> w3, W<Shop> w8, W<Restaurant> w9, W<ServiceSpot> w10, W<HotelSpot> w11, W<Station> w12, W<SnapPhoto> w13) {
        t.f(w, "attractions");
        t.f(w2, "entertainments");
        t.f(w3, "greetings");
        t.f(w8, "shops");
        t.f(w9, "restaurants");
        t.f(w10, "serviceSpots");
        t.f(w11, "hotelSpots");
        t.f(w12, "stations");
        t.f(w13, "snapPhotos");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        V3(w);
        E2(w2);
        k2(w3);
        L3(w8);
        C2(w9);
        k5(w10);
        hc(w11);
        s8(w12);
        H4(w13);
    }
}
