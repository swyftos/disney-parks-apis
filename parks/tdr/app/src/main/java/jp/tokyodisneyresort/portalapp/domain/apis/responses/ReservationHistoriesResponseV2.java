package jp.tokyodisneyresort.portalapp.domain.apis.responses;

import io.realm.AbstractC1490c0;
import io.realm.InterfaceC1509f1;
import io.realm.W;
import io.realm.internal.o;
import jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.GreetingReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.GuideTourReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelReservation;
import jp.tokyodisneyresort.portalapp.domain.data.ProgramReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.ShowRestaurantReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.TicketReservationV2;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: ReservationHistoriesResponseV2.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b$\b\u0096\b\u0018\u00002\u00020\u0001B§\u0001\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0002\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0002\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0002\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0002\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0002\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0002\u0012\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b*\u0010%\u001a\u0004\b+\u0010'\"\u0004\b,\u0010)R(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b-\u0010%\u001a\u0004\b.\u0010'\"\u0004\b/\u0010)R(\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b0\u0010%\u001a\u0004\b1\u0010'\"\u0004\b2\u0010)R(\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b3\u0010%\u001a\u0004\b4\u0010'\"\u0004\b5\u0010)R(\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b6\u0010%\u001a\u0004\b7\u0010'\"\u0004\b8\u0010)R(\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b9\u0010%\u001a\u0004\b:\u0010'\"\u0004\b;\u0010)R(\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b<\u0010%\u001a\u0004\b=\u0010'\"\u0004\b>\u0010)R(\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b?\u0010%\u001a\u0004\b@\u0010'\"\u0004\bA\u0010)R(\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bB\u0010%\u001a\u0004\bC\u0010'\"\u0004\bD\u0010)¨\u0006E"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ReservationHistoriesResponseV2;", "Lio/realm/c0;", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/RestaurantReservationV2;", "restaurants", "Ljp/tokyodisneyresort/portalapp/domain/data/ShowRestaurantReservationV2;", "showRestaurants", "Ljp/tokyodisneyresort/portalapp/domain/data/HotelReservationV2;", "hotels", "Ljp/tokyodisneyresort/portalapp/domain/data/NehopsHotelReservation;", "nehopsHotels", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketReservationV2;", "tickets", "Ljp/tokyodisneyresort/portalapp/domain/data/GuideTourReservationV2;", "guideTours", "Ljp/tokyodisneyresort/portalapp/domain/data/BbqReservationV2;", "bbqs", "Ljp/tokyodisneyresort/portalapp/domain/data/ShowReservationV2;", "shows", "Ljp/tokyodisneyresort/portalapp/domain/data/GreetingReservationV2;", "greetings", "Ljp/tokyodisneyresort/portalapp/domain/data/ProgramReservationV2;", "programs", "<init>", "(Lio/realm/W;Lio/realm/W;Lio/realm/W;Lio/realm/W;Lio/realm/W;Lio/realm/W;Lio/realm/W;Lio/realm/W;Lio/realm/W;Lio/realm/W;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lio/realm/W;", "fn", "()Lio/realm/W;", "setRestaurants", "(Lio/realm/W;)V", "b", "gn", "setShowRestaurants", "c", "cn", "setHotels", "d", "dn", "setNehopsHotels", "e", "in", "setTickets", "f", "bn", "setGuideTours", "g", "Zm", "setBbqs", "h", "hn", "setShows", "i", "an", "setGreetings", "j", "en", "setPrograms", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class ReservationHistoriesResponseV2 extends AbstractC1490c0 implements InterfaceC1509f1 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("restaurants")
    private W<RestaurantReservationV2> restaurants;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("showRestaurants")
    private W<ShowRestaurantReservationV2> showRestaurants;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("hotels")
    private W<HotelReservationV2> hotels;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("nehopsHotels")
    private W<NehopsHotelReservation> nehopsHotels;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @c("tickets")
    private W<TicketReservationV2> tickets;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @c("guideTours")
    private W<GuideTourReservationV2> guideTours;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @c("bbqs")
    private W<BbqReservationV2> bbqs;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @c("shows")
    private W<ShowReservationV2> shows;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @c("greetings")
    private W<GreetingReservationV2> greetings;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @c("programs")
    private W<ProgramReservationV2> programs;

    /* JADX WARN: Multi-variable type inference failed */
    public ReservationHistoriesResponseV2() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public void C2(W w) {
        this.restaurants = w;
    }

    public void Db(W w) {
        this.shows = w;
    }

    public void Ed(W w) {
        this.bbqs = w;
    }

    /* JADX INFO: renamed from: Je, reason: from getter */
    public W getBbqs() {
        return this.bbqs;
    }

    /* JADX INFO: renamed from: Q1, reason: from getter */
    public W getGreetings() {
        return this.greetings;
    }

    public void S5(W w) {
        this.tickets = w;
    }

    /* JADX INFO: renamed from: Wl, reason: from getter */
    public W getShows() {
        return this.shows;
    }

    public W<BbqReservationV2> Zm() {
        return getBbqs();
    }

    public void a7(W w) {
        this.guideTours = w;
    }

    public W<GreetingReservationV2> an() {
        return getGreetings();
    }

    public W<GuideTourReservationV2> bn() {
        return getGuideTours();
    }

    public W<HotelReservationV2> cn() {
        return getHotels();
    }

    public W<NehopsHotelReservation> dn() {
        return getNehopsHotels();
    }

    public W<ProgramReservationV2> en() {
        return getPrograms();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReservationHistoriesResponseV2)) {
            return false;
        }
        ReservationHistoriesResponseV2 reservationHistoriesResponseV2 = (ReservationHistoriesResponseV2) other;
        return t.a(fn(), reservationHistoriesResponseV2.fn()) && t.a(gn(), reservationHistoriesResponseV2.gn()) && t.a(cn(), reservationHistoriesResponseV2.cn()) && t.a(dn(), reservationHistoriesResponseV2.dn()) && t.a(in(), reservationHistoriesResponseV2.in()) && t.a(bn(), reservationHistoriesResponseV2.bn()) && t.a(Zm(), reservationHistoriesResponseV2.Zm()) && t.a(hn(), reservationHistoriesResponseV2.hn()) && t.a(an(), reservationHistoriesResponseV2.an()) && t.a(en(), reservationHistoriesResponseV2.en());
    }

    public void fa(W w) {
        this.hotels = w;
    }

    public W<RestaurantReservationV2> fn() {
        return getRestaurants();
    }

    /* JADX INFO: renamed from: ga, reason: from getter */
    public W getGuideTours() {
        return this.guideTours;
    }

    public W<ShowRestaurantReservationV2> gn() {
        return getShowRestaurants();
    }

    /* JADX INFO: renamed from: ha, reason: from getter */
    public W getPrograms() {
        return this.programs;
    }

    public int hashCode() {
        return (((((((((((((((((fn().hashCode() * 31) + gn().hashCode()) * 31) + cn().hashCode()) * 31) + dn().hashCode()) * 31) + in().hashCode()) * 31) + bn().hashCode()) * 31) + Zm().hashCode()) * 31) + hn().hashCode()) * 31) + an().hashCode()) * 31) + en().hashCode();
    }

    public W<ShowReservationV2> hn() {
        return getShows();
    }

    public W<TicketReservationV2> in() {
        return getTickets();
    }

    public void k2(W w) {
        this.greetings = w;
    }

    /* JADX INFO: renamed from: kb, reason: from getter */
    public W getShowRestaurants() {
        return this.showRestaurants;
    }

    /* JADX INFO: renamed from: m6, reason: from getter */
    public W getTickets() {
        return this.tickets;
    }

    public void oc(W w) {
        this.showRestaurants = w;
    }

    public void pg(W w) {
        this.nehopsHotels = w;
    }

    /* JADX INFO: renamed from: r2, reason: from getter */
    public W getRestaurants() {
        return this.restaurants;
    }

    /* JADX INFO: renamed from: rm, reason: from getter */
    public W getNehopsHotels() {
        return this.nehopsHotels;
    }

    public String toString() {
        return "ReservationHistoriesResponseV2(restaurants=" + fn() + ", showRestaurants=" + gn() + ", hotels=" + cn() + ", nehopsHotels=" + dn() + ", tickets=" + in() + ", guideTours=" + bn() + ", bbqs=" + Zm() + ", shows=" + hn() + ", greetings=" + an() + ", programs=" + en() + ")";
    }

    public void wi(W w) {
        this.programs = w;
    }

    /* JADX INFO: renamed from: xf, reason: from getter */
    public W getHotels() {
        return this.hotels;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ReservationHistoriesResponseV2(W w, W w2, W w3, W w8, W w9, W w10, W w11, W w12, W w13, W w14, int i, k kVar) {
        this((i & 1) != 0 ? new W() : w, (i & 2) != 0 ? new W() : w2, (i & 4) != 0 ? new W() : w3, (i & 8) != 0 ? new W() : w8, (i & 16) != 0 ? new W() : w9, (i & 32) != 0 ? new W() : w10, (i & 64) != 0 ? new W() : w11, (i & 128) != 0 ? new W() : w12, (i & 256) != 0 ? new W() : w13, (i & 512) != 0 ? new W() : w14);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ReservationHistoriesResponseV2(W<RestaurantReservationV2> w, W<ShowRestaurantReservationV2> w2, W<HotelReservationV2> w3, W<NehopsHotelReservation> w8, W<TicketReservationV2> w9, W<GuideTourReservationV2> w10, W<BbqReservationV2> w11, W<ShowReservationV2> w12, W<GreetingReservationV2> w13, W<ProgramReservationV2> w14) {
        t.f(w, "restaurants");
        t.f(w2, "showRestaurants");
        t.f(w3, "hotels");
        t.f(w8, "nehopsHotels");
        t.f(w9, "tickets");
        t.f(w10, "guideTours");
        t.f(w11, "bbqs");
        t.f(w12, "shows");
        t.f(w13, "greetings");
        t.f(w14, "programs");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        C2(w);
        oc(w2);
        fa(w3);
        pg(w8);
        S5(w9);
        a7(w10);
        Ed(w11);
        Db(w12);
        k2(w13);
        wi(w14);
    }
}
