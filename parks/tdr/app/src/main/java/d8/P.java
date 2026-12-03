package D8;

import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FastPassEntitlementResponseV6;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.GetEntryRequestOfferHistoriesResponseV2;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoNewImageResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.ReservationHistoriesResponseV2;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupV3;
import jp.tokyodisneyresort.portalapp.domain.realm.RadioNodeTokenRealmObject;
import jp.tokyodisneyresort.portalapp.domain.realm.UserInfoRealmObject;
import p066w8.RequestStatus;

/* JADX INFO: compiled from: UserStore.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class P extends r7.a<User> {
    public final hc.a<RequestStatus> b;
    public final hc.a<Z7.g> c;
    public final hc.a<UserInfoRealmObject> d;
    public final hc.a<List<? extends P7.e>> e;
    public final hc.a<B8.a<User>> f;
    public final hc.a<B8.a<User>> g;
    public final hc.a<ReservationHistoriesResponseV2> h;
    public final hc.a<TicketGroupV3> i;
    public final hc.a<GetEntryRequestOfferHistoriesResponseV2> j;
    public final hc.a<FastPassEntitlementResponseV6> k;
    public final hc.a<PhotoNewImageResponse> l;
    public final hc.a<Boolean> m;
    public final hc.a<List<O7.i>> n;
    public final hc.a<RadioNodeTokenRealmObject> o;

    public P() {
        ((r7.a) this).a = new User();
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
        this.l = hc.a.B();
        this.m = hc.a.B();
        this.n = hc.a.B();
        this.o = hc.a.B();
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public User a() {
        User user = new User();
        user.a(((User) ((r7.a) this).a).getRequestStatus());
        user.u(((User) ((r7.a) this).a).getLoginSession());
        user.B(((User) ((r7.a) this).a).getUserInfo());
        user.A(((User) ((r7.a) this).a).n());
        user.t(((User) ((r7.a) this).a).f());
        user.p(((User) ((r7.a) this).a).b());
        user.x(((User) ((r7.a) this).a).getReservation());
        user.z(((User) ((r7.a) this).a).getTicketGroup());
        user.y(((User) ((r7.a) this).a).getTicketEntryHistories());
        user.r(((User) ((r7.a) this).a).getFastPassEntitlement());
        user.v(((User) ((r7.a) this).a).getPhotosNew());
        user.s(((User) ((r7.a) this).a).getHasVisitedTicket());
        user.q(((User) ((r7.a) this).a).c());
        user.w(((User) ((r7.a) this).a).getRadioNodeToken());
        return user;
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void c(User user) {
        if (user.getRequestStatus() != null && (((User) ((r7.a) this).a).getRequestStatus() == null || !((User) ((r7.a) this).a).getRequestStatus().equals(user.getRequestStatus()))) {
            ((User) ((r7.a) this).a).a(user.getRequestStatus());
            this.b.e(user.getRequestStatus());
        }
        if (user.getLoginSession() != null && (((User) ((r7.a) this).a).getLoginSession() == null || !((User) ((r7.a) this).a).getLoginSession().equals(user.getLoginSession()))) {
            ((User) ((r7.a) this).a).u(user.getLoginSession());
            this.c.e(user.getLoginSession());
        }
        if (((User) ((r7.a) this).a).getUserInfo() == null || !((User) ((r7.a) this).a).getUserInfo().equals(user.getUserInfo())) {
            ((User) ((r7.a) this).a).B(user.getUserInfo());
            this.d.e(user.getUserInfo());
        }
        if (user.n() != null && (((User) ((r7.a) this).a).n() == null || !((User) ((r7.a) this).a).n().equals(user.n()))) {
            ((User) ((r7.a) this).a).A(user.n());
            this.e.e(user.n());
        }
        if (((User) ((r7.a) this).a).f() == null || !((User) ((r7.a) this).a).f().equals(user.f())) {
            ((User) ((r7.a) this).a).t(user.f());
            this.f.e(user.f());
        }
        if (((User) ((r7.a) this).a).b() == null || !((User) ((r7.a) this).a).b().equals(user.b())) {
            ((User) ((r7.a) this).a).p(user.b());
            this.g.e(user.b());
        }
        if (((User) ((r7.a) this).a).getReservation() == null || !((User) ((r7.a) this).a).getReservation().equals(user.getReservation())) {
            ((User) ((r7.a) this).a).x(user.getReservation());
            this.h.e(user.getReservation());
        }
        if (((User) ((r7.a) this).a).getTicketGroup() == null || !((User) ((r7.a) this).a).getTicketGroup().equals(user.getTicketGroup())) {
            ((User) ((r7.a) this).a).z(user.getTicketGroup());
            this.i.e(user.getTicketGroup());
        }
        if (((User) ((r7.a) this).a).getTicketEntryHistories() == null || !((User) ((r7.a) this).a).getTicketEntryHistories().equals(user.getTicketEntryHistories())) {
            ((User) ((r7.a) this).a).y(user.getTicketEntryHistories());
            this.j.e(user.getTicketEntryHistories());
        }
        if (((User) ((r7.a) this).a).getFastPassEntitlement() == null || !((User) ((r7.a) this).a).getFastPassEntitlement().equals(user.getFastPassEntitlement())) {
            ((User) ((r7.a) this).a).r(user.getFastPassEntitlement());
            this.k.e(user.getFastPassEntitlement());
        }
        if (((User) ((r7.a) this).a).getPhotosNew() == null || !((User) ((r7.a) this).a).getPhotosNew().equals(user.getPhotosNew())) {
            ((User) ((r7.a) this).a).v(user.getPhotosNew());
            this.l.e(user.getPhotosNew());
        }
        if (((User) ((r7.a) this).a).getHasVisitedTicket() == null || !((User) ((r7.a) this).a).getHasVisitedTicket().equals(user.getHasVisitedTicket())) {
            ((User) ((r7.a) this).a).s(user.getHasVisitedTicket());
            this.m.e(user.getHasVisitedTicket());
        }
        if (user.c() != null && (((User) ((r7.a) this).a).c() == null || !((User) ((r7.a) this).a).c().equals(user.c()))) {
            ((User) ((r7.a) this).a).q(user.c());
            this.n.e(user.c());
        }
        if (((User) ((r7.a) this).a).getRadioNodeToken() == null || !((User) ((r7.a) this).a).getRadioNodeToken().equals(user.getRadioNodeToken())) {
            ((User) ((r7.a) this).a).w(user.getRadioNodeToken());
            this.o.e(user.getRadioNodeToken());
        }
    }
}
