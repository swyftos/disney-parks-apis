package D8;

import O7.K0;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.GetEntryRequestOfferHistoriesResponseV2;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoNewImageResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.ReservationHistoriesResponseV2;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupV3;
import p051r9.IgnoredLoadingError;
import p066w8.RequestStatus;

/* JADX INFO: compiled from: LoadingScreenStore.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class t extends r7.a<LoadingScreen> {
    public final hc.a<RequestStatus> b;
    public final hc.a<Boolean> c;
    public final hc.a<List<IgnoredLoadingError>> d;
    public final hc.a<List<? extends p058ta.l>> e;
    public final hc.a<List<? extends K0>> f;
    public final hc.a<B8.a<LoadingScreen>> g;
    public final hc.a<ReservationHistoriesResponseV2> h;
    public final hc.a<TicketGroupV3> i;
    public final hc.a<GetEntryRequestOfferHistoriesResponseV2> j;
    public final hc.a<PhotoNewImageResponse> k;

    public t() {
        ((r7.a) this).a = new LoadingScreen();
        this.b = hc.a.B();
        this.c = hc.a.B();
        this.d = hc.a.B();
        this.e = hc.a.B();
        this.f = hc.a.B();
        this.g = hc.a.B();
        this.h = hc.a.B();
        this.i = hc.a.B();
        this.j = hc.a.B();
        this.k = hc.a.B();
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public LoadingScreen a() {
        LoadingScreen loadingScreen = new LoadingScreen();
        loadingScreen.a(((LoadingScreen) ((r7.a) this).a).getRequestStatus());
        loadingScreen.m(((LoadingScreen) ((r7.a) this).a).getHasFinishedLoading());
        loadingScreen.n(((LoadingScreen) ((r7.a) this).a).d());
        loadingScreen.q(((LoadingScreen) ((r7.a) this).a).h());
        loadingScreen.t(((LoadingScreen) ((r7.a) this).a).k());
        loadingScreen.l(((LoadingScreen) ((r7.a) this).a).b());
        loadingScreen.p(((LoadingScreen) ((r7.a) this).a).getReservation());
        loadingScreen.s(((LoadingScreen) ((r7.a) this).a).getTicketGroup());
        loadingScreen.r(((LoadingScreen) ((r7.a) this).a).getTicketEntryHistories());
        loadingScreen.o(((LoadingScreen) ((r7.a) this).a).getPhotosNew());
        return loadingScreen;
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void c(LoadingScreen loadingScreen) {
        if (loadingScreen.getRequestStatus() != null && (((LoadingScreen) ((r7.a) this).a).getRequestStatus() == null || !((LoadingScreen) ((r7.a) this).a).getRequestStatus().equals(loadingScreen.getRequestStatus()))) {
            ((LoadingScreen) ((r7.a) this).a).a(loadingScreen.getRequestStatus());
            this.b.e(loadingScreen.getRequestStatus());
        }
        if (loadingScreen.getHasFinishedLoading() != null && (((LoadingScreen) ((r7.a) this).a).getHasFinishedLoading() == null || !((LoadingScreen) ((r7.a) this).a).getHasFinishedLoading().equals(loadingScreen.getHasFinishedLoading()))) {
            ((LoadingScreen) ((r7.a) this).a).m(loadingScreen.getHasFinishedLoading());
            this.c.e(loadingScreen.getHasFinishedLoading());
        }
        if (((LoadingScreen) ((r7.a) this).a).d() == null || !((LoadingScreen) ((r7.a) this).a).d().equals(loadingScreen.d())) {
            ((LoadingScreen) ((r7.a) this).a).n(loadingScreen.d());
            this.d.e(loadingScreen.d());
        }
        if (loadingScreen.h() != null && (((LoadingScreen) ((r7.a) this).a).h() == null || !((LoadingScreen) ((r7.a) this).a).h().equals(loadingScreen.h()))) {
            ((LoadingScreen) ((r7.a) this).a).q(loadingScreen.h());
            this.e.e(loadingScreen.h());
        }
        if (loadingScreen.k() != null && (((LoadingScreen) ((r7.a) this).a).k() == null || !((LoadingScreen) ((r7.a) this).a).k().equals(loadingScreen.k()))) {
            ((LoadingScreen) ((r7.a) this).a).t(loadingScreen.k());
            this.f.e(loadingScreen.k());
        }
        if (((LoadingScreen) ((r7.a) this).a).b() == null || !((LoadingScreen) ((r7.a) this).a).b().equals(loadingScreen.b())) {
            ((LoadingScreen) ((r7.a) this).a).l(loadingScreen.b());
            this.g.e(loadingScreen.b());
        }
        if (((LoadingScreen) ((r7.a) this).a).getReservation() == null || !((LoadingScreen) ((r7.a) this).a).getReservation().equals(loadingScreen.getReservation())) {
            ((LoadingScreen) ((r7.a) this).a).p(loadingScreen.getReservation());
            this.h.e(loadingScreen.getReservation());
        }
        if (((LoadingScreen) ((r7.a) this).a).getTicketGroup() == null || !((LoadingScreen) ((r7.a) this).a).getTicketGroup().equals(loadingScreen.getTicketGroup())) {
            ((LoadingScreen) ((r7.a) this).a).s(loadingScreen.getTicketGroup());
            this.i.e(loadingScreen.getTicketGroup());
        }
        if (((LoadingScreen) ((r7.a) this).a).getTicketEntryHistories() == null || !((LoadingScreen) ((r7.a) this).a).getTicketEntryHistories().equals(loadingScreen.getTicketEntryHistories())) {
            ((LoadingScreen) ((r7.a) this).a).r(loadingScreen.getTicketEntryHistories());
            this.j.e(loadingScreen.getTicketEntryHistories());
        }
        if (((LoadingScreen) ((r7.a) this).a).getPhotosNew() == null || !((LoadingScreen) ((r7.a) this).a).getPhotosNew().equals(loadingScreen.getPhotosNew())) {
            ((LoadingScreen) ((r7.a) this).a).o(loadingScreen.getPhotosNew());
            this.k.e(loadingScreen.getPhotosNew());
        }
    }
}
