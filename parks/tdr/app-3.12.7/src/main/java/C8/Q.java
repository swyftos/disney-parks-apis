package C8;

import L7.DataUtilization;
import Y7.LoginSession;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FastPassEntitlementResponseV6;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.GetEntryRequestOfferHistoriesResponseV2;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoNewImageResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.ReservationHistoriesResponseV2;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupV3;
import jp.tokyodisneyresort.portalapp.domain.realm.RadioNodeTokenRealmObject;
import jp.tokyodisneyresort.portalapp.domain.realm.UserInfoRealmObject;
import p283v8.RequestStatus;

/* JADX INFO: compiled from: UserStore.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class Q extends p178n7.a<User> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final hc.a<RequestStatus> f1216b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final hc.a<LoginSession> f1217c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final hc.a<UserInfoRealmObject> f1218d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final hc.a<List<? extends M7.e>> f1219e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final hc.a<A8.a<User>> f1220f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final hc.a<A8.a<User>> f1221g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final hc.a<ReservationHistoriesResponseV2> f1222h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final hc.a<TicketGroupV3> f1223i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final hc.a<GetEntryRequestOfferHistoriesResponseV2> f1224j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final hc.a<FastPassEntitlementResponseV6> f1225k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final hc.a<PhotoNewImageResponse> f1226l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final hc.a<Boolean> f1227m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final hc.a<List<DataUtilization>> f1228n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final hc.a<RadioNodeTokenRealmObject> f1229o;

    /* JADX WARN: Type inference failed for: r0v0, types: [C8.P, T] */
    public Q() {
        this.f48859a = new User();
        this.f1216b = hc.a.B();
        this.f1217c = hc.a.B();
        this.f1218d = hc.a.B();
        this.f1219e = hc.a.B();
        this.f1220f = hc.a.B();
        this.f1221g = hc.a.B();
        this.f1222h = hc.a.B();
        this.f1223i = hc.a.B();
        this.f1224j = hc.a.B();
        this.f1225k = hc.a.B();
        this.f1226l = hc.a.B();
        this.f1227m = hc.a.B();
        this.f1228n = hc.a.B();
        this.f1229o = hc.a.B();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p178n7.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public User a() {
        User user = new User();
        user.a(((User) this.f48859a).getRequestStatus());
        user.u(((User) this.f48859a).getLoginSession());
        user.B(((User) this.f48859a).getUserInfo());
        user.A(((User) this.f48859a).n());
        user.t(((User) this.f48859a).f());
        user.p(((User) this.f48859a).b());
        user.x(((User) this.f48859a).getReservation());
        user.z(((User) this.f48859a).getTicketGroup());
        user.y(((User) this.f48859a).getTicketEntryHistories());
        user.r(((User) this.f48859a).getFastPassEntitlement());
        user.v(((User) this.f48859a).getPhotosNew());
        user.s(((User) this.f48859a).getHasVisitedTicket());
        user.q(((User) this.f48859a).c());
        user.w(((User) this.f48859a).getRadioNodeToken());
        return user;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p178n7.a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void c(User user) {
        if (user.getRequestStatus() != null && (((User) this.f48859a).getRequestStatus() == null || !((User) this.f48859a).getRequestStatus().equals(user.getRequestStatus()))) {
            ((User) this.f48859a).a(user.getRequestStatus());
            this.f1216b.e(user.getRequestStatus());
        }
        if (user.getLoginSession() != null && (((User) this.f48859a).getLoginSession() == null || !((User) this.f48859a).getLoginSession().equals(user.getLoginSession()))) {
            ((User) this.f48859a).u(user.getLoginSession());
            this.f1217c.e(user.getLoginSession());
        }
        if (((User) this.f48859a).getUserInfo() == null || !((User) this.f48859a).getUserInfo().equals(user.getUserInfo())) {
            ((User) this.f48859a).B(user.getUserInfo());
            this.f1218d.e(user.getUserInfo());
        }
        if (user.n() != null && (((User) this.f48859a).n() == null || !((User) this.f48859a).n().equals(user.n()))) {
            ((User) this.f48859a).A(user.n());
            this.f1219e.e(user.n());
        }
        if (((User) this.f48859a).f() == null || !((User) this.f48859a).f().equals(user.f())) {
            ((User) this.f48859a).t(user.f());
            this.f1220f.e(user.f());
        }
        if (((User) this.f48859a).b() == null || !((User) this.f48859a).b().equals(user.b())) {
            ((User) this.f48859a).p(user.b());
            this.f1221g.e(user.b());
        }
        if (((User) this.f48859a).getReservation() == null || !((User) this.f48859a).getReservation().equals(user.getReservation())) {
            ((User) this.f48859a).x(user.getReservation());
            this.f1222h.e(user.getReservation());
        }
        if (((User) this.f48859a).getTicketGroup() == null || !((User) this.f48859a).getTicketGroup().equals(user.getTicketGroup())) {
            ((User) this.f48859a).z(user.getTicketGroup());
            this.f1223i.e(user.getTicketGroup());
        }
        if (((User) this.f48859a).getTicketEntryHistories() == null || !((User) this.f48859a).getTicketEntryHistories().equals(user.getTicketEntryHistories())) {
            ((User) this.f48859a).y(user.getTicketEntryHistories());
            this.f1224j.e(user.getTicketEntryHistories());
        }
        if (((User) this.f48859a).getFastPassEntitlement() == null || !((User) this.f48859a).getFastPassEntitlement().equals(user.getFastPassEntitlement())) {
            ((User) this.f48859a).r(user.getFastPassEntitlement());
            this.f1225k.e(user.getFastPassEntitlement());
        }
        if (((User) this.f48859a).getPhotosNew() == null || !((User) this.f48859a).getPhotosNew().equals(user.getPhotosNew())) {
            ((User) this.f48859a).v(user.getPhotosNew());
            this.f1226l.e(user.getPhotosNew());
        }
        if (((User) this.f48859a).getHasVisitedTicket() == null || !((User) this.f48859a).getHasVisitedTicket().equals(user.getHasVisitedTicket())) {
            ((User) this.f48859a).s(user.getHasVisitedTicket());
            this.f1227m.e(user.getHasVisitedTicket());
        }
        if (user.c() != null && (((User) this.f48859a).c() == null || !((User) this.f48859a).c().equals(user.c()))) {
            ((User) this.f48859a).q(user.c());
            this.f1228n.e(user.c());
        }
        if (((User) this.f48859a).getRadioNodeToken() == null || !((User) this.f48859a).getRadioNodeToken().equals(user.getRadioNodeToken())) {
            ((User) this.f48859a).w(user.getRadioNodeToken());
            this.f1229o.e(user.getRadioNodeToken());
        }
    }
}
