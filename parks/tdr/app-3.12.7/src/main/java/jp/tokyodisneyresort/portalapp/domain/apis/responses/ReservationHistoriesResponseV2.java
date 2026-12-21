package jp.tokyodisneyresort.portalapp.domain.apis.responses;

import io.realm.AbstractC3465c0;
import io.realm.InterfaceC3484f1;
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
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: ReservationHistoriesResponseV2.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b$\b\u0096\b\u0018\u00002\u00020\u0001B§\u0001\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0002\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0002\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0002\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0002\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0002\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0002\u0012\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b*\u0010%\u001a\u0004\b+\u0010'\"\u0004\b,\u0010)R(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b-\u0010%\u001a\u0004\b.\u0010'\"\u0004\b/\u0010)R(\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b0\u0010%\u001a\u0004\b1\u0010'\"\u0004\b2\u0010)R(\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b3\u0010%\u001a\u0004\b4\u0010'\"\u0004\b5\u0010)R(\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b6\u0010%\u001a\u0004\b7\u0010'\"\u0004\b8\u0010)R(\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b9\u0010%\u001a\u0004\b:\u0010'\"\u0004\b;\u0010)R(\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b<\u0010%\u001a\u0004\b=\u0010'\"\u0004\b>\u0010)R(\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b?\u0010%\u001a\u0004\b@\u0010'\"\u0004\bA\u0010)R(\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bB\u0010%\u001a\u0004\bC\u0010'\"\u0004\bD\u0010)¨\u0006E"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ReservationHistoriesResponseV2;", "Lio/realm/c0;", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/RestaurantReservationV2;", "restaurants", "Ljp/tokyodisneyresort/portalapp/domain/data/ShowRestaurantReservationV2;", "showRestaurants", "Ljp/tokyodisneyresort/portalapp/domain/data/HotelReservationV2;", "hotels", "Ljp/tokyodisneyresort/portalapp/domain/data/NehopsHotelReservation;", "nehopsHotels", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketReservationV2;", "tickets", "Ljp/tokyodisneyresort/portalapp/domain/data/GuideTourReservationV2;", "guideTours", "Ljp/tokyodisneyresort/portalapp/domain/data/BbqReservationV2;", "bbqs", "Ljp/tokyodisneyresort/portalapp/domain/data/ShowReservationV2;", "shows", "Ljp/tokyodisneyresort/portalapp/domain/data/GreetingReservationV2;", "greetings", "Ljp/tokyodisneyresort/portalapp/domain/data/ProgramReservationV2;", "programs", "<init>", "(Lio/realm/W;Lio/realm/W;Lio/realm/W;Lio/realm/W;Lio/realm/W;Lio/realm/W;Lio/realm/W;Lio/realm/W;Lio/realm/W;Lio/realm/W;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lio/realm/W;", "Ln", "()Lio/realm/W;", "setRestaurants", "(Lio/realm/W;)V", "b", "Mn", "setShowRestaurants", "c", "In", "setHotels", "d", "Jn", "setNehopsHotels", "e", "On", "setTickets", "f", "Hn", "setGuideTours", "g", "Fn", "setBbqs", "h", "Nn", "setShows", "i", "Gn", "setGreetings", "j", "Kn", "setPrograms", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class ReservationHistoriesResponseV2 extends AbstractC3465c0 implements InterfaceC3484f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("restaurants")
    private W<RestaurantReservationV2> restaurants;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("showRestaurants")
    private W<ShowRestaurantReservationV2> showRestaurants;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("hotels")
    private W<HotelReservationV2> hotels;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("nehopsHotels")
    private W<NehopsHotelReservation> nehopsHotels;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @c("tickets")
    private W<TicketReservationV2> tickets;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @c("guideTours")
    private W<GuideTourReservationV2> guideTours;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @c("bbqs")
    private W<BbqReservationV2> bbqs;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @c("shows")
    private W<ShowReservationV2> shows;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @c("greetings")
    private W<GreetingReservationV2> greetings;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @c("programs")
    private W<ProgramReservationV2> programs;

    /* JADX WARN: Multi-variable type inference failed */
    public ReservationHistoriesResponseV2() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public void Ac(W w10) {
        this.showRestaurants = w10;
    }

    public void C2(W w10) {
        this.restaurants = w10;
    }

    public W<BbqReservationV2> Fn() {
        return getBbqs();
    }

    public W<GreetingReservationV2> Gn() {
        return getGreetings();
    }

    public void Hg(W w10) {
        this.nehopsHotels = w10;
    }

    public W<GuideTourReservationV2> Hn() {
        return getGuideTours();
    }

    public W<HotelReservationV2> In() {
        return getHotels();
    }

    public W<NehopsHotelReservation> Jn() {
        return getNehopsHotels();
    }

    public W<ProgramReservationV2> Kn() {
        return getPrograms();
    }

    public W<RestaurantReservationV2> Ln() {
        return getRestaurants();
    }

    public W<ShowRestaurantReservationV2> Mn() {
        return getShowRestaurants();
    }

    public W<ShowReservationV2> Nn() {
        return getShows();
    }

    public void Ob(W w10) {
        this.shows = w10;
    }

    /* JADX INFO: renamed from: Of, reason: from getter */
    public W getHotels() {
        return this.hotels;
    }

    public W<TicketReservationV2> On() {
        return getTickets();
    }

    /* JADX INFO: renamed from: S1, reason: from getter */
    public W getGreetings() {
        return this.greetings;
    }

    public void S5(W w10) {
        this.tickets = w10;
    }

    public void Sd(W w10) {
        this.bbqs = w10;
    }

    public void Ui(W w10) {
        this.programs = w10;
    }

    /* JADX INFO: renamed from: Vm, reason: from getter */
    public W getNehopsHotels() {
        return this.nehopsHotels;
    }

    /* JADX INFO: renamed from: Ze, reason: from getter */
    public W getBbqs() {
        return this.bbqs;
    }

    public void a7(W w10) {
        this.guideTours = w10;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReservationHistoriesResponseV2)) {
            return false;
        }
        ReservationHistoriesResponseV2 reservationHistoriesResponseV2 = (ReservationHistoriesResponseV2) other;
        return C4448t.a(Ln(), reservationHistoriesResponseV2.Ln()) && C4448t.a(Mn(), reservationHistoriesResponseV2.Mn()) && C4448t.a(In(), reservationHistoriesResponseV2.In()) && C4448t.a(Jn(), reservationHistoriesResponseV2.Jn()) && C4448t.a(On(), reservationHistoriesResponseV2.On()) && C4448t.a(Hn(), reservationHistoriesResponseV2.Hn()) && C4448t.a(Fn(), reservationHistoriesResponseV2.Fn()) && C4448t.a(Nn(), reservationHistoriesResponseV2.Nn()) && C4448t.a(Gn(), reservationHistoriesResponseV2.Gn()) && C4448t.a(Kn(), reservationHistoriesResponseV2.Kn());
    }

    public int hashCode() {
        return (((((((((((((((((Ln().hashCode() * 31) + Mn().hashCode()) * 31) + In().hashCode()) * 31) + Jn().hashCode()) * 31) + On().hashCode()) * 31) + Hn().hashCode()) * 31) + Fn().hashCode()) * 31) + Nn().hashCode()) * 31) + Gn().hashCode()) * 31) + Kn().hashCode();
    }

    public void k2(W w10) {
        this.greetings = w10;
    }

    /* JADX INFO: renamed from: m6, reason: from getter */
    public W getTickets() {
        return this.tickets;
    }

    public void ma(W w10) {
        this.hotels = w10;
    }

    /* JADX INFO: renamed from: na, reason: from getter */
    public W getGuideTours() {
        return this.guideTours;
    }

    /* JADX INFO: renamed from: oa, reason: from getter */
    public W getPrograms() {
        return this.programs;
    }

    /* JADX INFO: renamed from: r2, reason: from getter */
    public W getRestaurants() {
        return this.restaurants;
    }

    public String toString() {
        return "ReservationHistoriesResponseV2(restaurants=" + Ln() + ", showRestaurants=" + Mn() + ", hotels=" + In() + ", nehopsHotels=" + Jn() + ", tickets=" + On() + ", guideTours=" + Hn() + ", bbqs=" + Fn() + ", shows=" + Nn() + ", greetings=" + Gn() + ", programs=" + Kn() + ")";
    }

    /* JADX INFO: renamed from: ub, reason: from getter */
    public W getShowRestaurants() {
        return this.showRestaurants;
    }

    /* JADX INFO: renamed from: zm, reason: from getter */
    public W getShows() {
        return this.shows;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ReservationHistoriesResponseV2(W w10, W w11, W w12, W w13, W w14, W w15, W w16, W w17, W w18, W w19, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? new W() : w10, (i10 & 2) != 0 ? new W() : w11, (i10 & 4) != 0 ? new W() : w12, (i10 & 8) != 0 ? new W() : w13, (i10 & 16) != 0 ? new W() : w14, (i10 & 32) != 0 ? new W() : w15, (i10 & 64) != 0 ? new W() : w16, (i10 & 128) != 0 ? new W() : w17, (i10 & 256) != 0 ? new W() : w18, (i10 & 512) != 0 ? new W() : w19);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ReservationHistoriesResponseV2(W<RestaurantReservationV2> restaurants, W<ShowRestaurantReservationV2> showRestaurants, W<HotelReservationV2> hotels, W<NehopsHotelReservation> nehopsHotels, W<TicketReservationV2> tickets, W<GuideTourReservationV2> guideTours, W<BbqReservationV2> bbqs, W<ShowReservationV2> shows, W<GreetingReservationV2> greetings, W<ProgramReservationV2> programs) {
        C4448t.f(restaurants, "restaurants");
        C4448t.f(showRestaurants, "showRestaurants");
        C4448t.f(hotels, "hotels");
        C4448t.f(nehopsHotels, "nehopsHotels");
        C4448t.f(tickets, "tickets");
        C4448t.f(guideTours, "guideTours");
        C4448t.f(bbqs, "bbqs");
        C4448t.f(shows, "shows");
        C4448t.f(greetings, "greetings");
        C4448t.f(programs, "programs");
        if (this instanceof o) {
            ((o) this).jj();
        }
        C2(restaurants);
        Ac(showRestaurants);
        ma(hotels);
        Hg(nehopsHotels);
        S5(tickets);
        a7(guideTours);
        Sd(bbqs);
        Ob(shows);
        k2(greetings);
        Ui(programs);
    }
}
