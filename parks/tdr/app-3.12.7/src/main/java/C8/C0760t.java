package C8;

import L7.K0;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.GetEntryRequestOfferHistoriesResponseV2;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoNewImageResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.ReservationHistoriesResponseV2;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupV3;
import p219q9.IgnoredLoadingError;
import p283v8.RequestStatus;

/* JADX INFO: renamed from: C8.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LoadingScreenStore.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class C0760t extends p178n7.a<LoadingScreen> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final hc.a<RequestStatus> f1342b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final hc.a<Boolean> f1343c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final hc.a<List<IgnoredLoadingError>> f1344d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final hc.a<List<? extends p246sa.l>> f1345e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final hc.a<List<? extends K0>> f1346f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final hc.a<A8.a<LoadingScreen>> f1347g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final hc.a<ReservationHistoriesResponseV2> f1348h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final hc.a<TicketGroupV3> f1349i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final hc.a<GetEntryRequestOfferHistoriesResponseV2> f1350j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final hc.a<PhotoNewImageResponse> f1351k;

    /* JADX WARN: Type inference failed for: r0v0, types: [C8.s, T] */
    public C0760t() {
        this.f48859a = new LoadingScreen();
        this.f1342b = hc.a.B();
        this.f1343c = hc.a.B();
        this.f1344d = hc.a.B();
        this.f1345e = hc.a.B();
        this.f1346f = hc.a.B();
        this.f1347g = hc.a.B();
        this.f1348h = hc.a.B();
        this.f1349i = hc.a.B();
        this.f1350j = hc.a.B();
        this.f1351k = hc.a.B();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p178n7.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public LoadingScreen a() {
        LoadingScreen loadingScreen = new LoadingScreen();
        loadingScreen.a(((LoadingScreen) this.f48859a).getRequestStatus());
        loadingScreen.m(((LoadingScreen) this.f48859a).getHasFinishedLoading());
        loadingScreen.n(((LoadingScreen) this.f48859a).d());
        loadingScreen.q(((LoadingScreen) this.f48859a).h());
        loadingScreen.t(((LoadingScreen) this.f48859a).k());
        loadingScreen.l(((LoadingScreen) this.f48859a).b());
        loadingScreen.p(((LoadingScreen) this.f48859a).getReservation());
        loadingScreen.s(((LoadingScreen) this.f48859a).getTicketGroup());
        loadingScreen.r(((LoadingScreen) this.f48859a).getTicketEntryHistories());
        loadingScreen.o(((LoadingScreen) this.f48859a).getPhotosNew());
        return loadingScreen;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p178n7.a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void c(LoadingScreen loadingScreen) {
        if (loadingScreen.getRequestStatus() != null && (((LoadingScreen) this.f48859a).getRequestStatus() == null || !((LoadingScreen) this.f48859a).getRequestStatus().equals(loadingScreen.getRequestStatus()))) {
            ((LoadingScreen) this.f48859a).a(loadingScreen.getRequestStatus());
            this.f1342b.e(loadingScreen.getRequestStatus());
        }
        if (loadingScreen.getHasFinishedLoading() != null && (((LoadingScreen) this.f48859a).getHasFinishedLoading() == null || !((LoadingScreen) this.f48859a).getHasFinishedLoading().equals(loadingScreen.getHasFinishedLoading()))) {
            ((LoadingScreen) this.f48859a).m(loadingScreen.getHasFinishedLoading());
            this.f1343c.e(loadingScreen.getHasFinishedLoading());
        }
        if (((LoadingScreen) this.f48859a).d() == null || !((LoadingScreen) this.f48859a).d().equals(loadingScreen.d())) {
            ((LoadingScreen) this.f48859a).n(loadingScreen.d());
            this.f1344d.e(loadingScreen.d());
        }
        if (loadingScreen.h() != null && (((LoadingScreen) this.f48859a).h() == null || !((LoadingScreen) this.f48859a).h().equals(loadingScreen.h()))) {
            ((LoadingScreen) this.f48859a).q(loadingScreen.h());
            this.f1345e.e(loadingScreen.h());
        }
        if (loadingScreen.k() != null && (((LoadingScreen) this.f48859a).k() == null || !((LoadingScreen) this.f48859a).k().equals(loadingScreen.k()))) {
            ((LoadingScreen) this.f48859a).t(loadingScreen.k());
            this.f1346f.e(loadingScreen.k());
        }
        if (((LoadingScreen) this.f48859a).b() == null || !((LoadingScreen) this.f48859a).b().equals(loadingScreen.b())) {
            ((LoadingScreen) this.f48859a).l(loadingScreen.b());
            this.f1347g.e(loadingScreen.b());
        }
        if (((LoadingScreen) this.f48859a).getReservation() == null || !((LoadingScreen) this.f48859a).getReservation().equals(loadingScreen.getReservation())) {
            ((LoadingScreen) this.f48859a).p(loadingScreen.getReservation());
            this.f1348h.e(loadingScreen.getReservation());
        }
        if (((LoadingScreen) this.f48859a).getTicketGroup() == null || !((LoadingScreen) this.f48859a).getTicketGroup().equals(loadingScreen.getTicketGroup())) {
            ((LoadingScreen) this.f48859a).s(loadingScreen.getTicketGroup());
            this.f1349i.e(loadingScreen.getTicketGroup());
        }
        if (((LoadingScreen) this.f48859a).getTicketEntryHistories() == null || !((LoadingScreen) this.f48859a).getTicketEntryHistories().equals(loadingScreen.getTicketEntryHistories())) {
            ((LoadingScreen) this.f48859a).r(loadingScreen.getTicketEntryHistories());
            this.f1350j.e(loadingScreen.getTicketEntryHistories());
        }
        if (((LoadingScreen) this.f48859a).getPhotosNew() == null || !((LoadingScreen) this.f48859a).getPhotosNew().equals(loadingScreen.getPhotosNew())) {
            ((LoadingScreen) this.f48859a).o(loadingScreen.getPhotosNew());
            this.f1351k.e(loadingScreen.getPhotosNew());
        }
    }
}
