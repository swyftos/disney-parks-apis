package b8;

import D7.MobileOrderAvailableTicketRequest;
import io.realm.M;
import io.realm.RealmQuery;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.CtokenMobileOrderService;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.MobileOrderAvailableTicketResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.MobileOrderGetOrderResponse;
import jp.tokyodisneyresort.portalapp.domain.data.MobileOrderAvailableInfo;
import jp.tokyodisneyresort.portalapp.domain.data.MobileOrderOrderInfo;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import jp.tokyodisneyresort.portalapp.utils.z0;
import kotlin.Metadata;
import kotlin.collections.q;
import kotlin.jvm.internal.t;
import ya.p;
import za.G;

/* JADX INFO: compiled from: MobileOrderLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001c\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u001e\u001a\u00020\u001a¢\u0006\u0004\b\u001f\u0010\u001dJ!\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u00132\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u0013¢\u0006\u0004\b#\u0010$J/\u0010(\u001a\u00020'2\b\u0010%\u001a\u0004\u0018\u00010\u001a2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00132\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b(\u0010)J\u0015\u0010*\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020'¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020\b¢\u0006\u0004\b,\u0010-R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/¨\u00060"}, d2 = {"Lb8/f;", "", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenMobileOrderService;", "ctokenMobileOrderService", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenMobileOrderService;)V", "Lio/realm/M;", "realm", "Lza/G;", "f", "(Lio/realm/M;)V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/MobileOrderGetOrderResponse;", "n", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/MobileOrderGetOrderResponse;", "response", "q", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/MobileOrderGetOrderResponse;)V", "Ljava/util/Date;", "date", "", "Ljp/tokyodisneyresort/portalapp/domain/data/MobileOrderOrderInfo;", "i", "(Ljava/util/Date;)Ljava/util/List;", "l", "()Ljava/util/List;", "k", "", "orderId", "g", "(Ljava/lang/String;)Ljp/tokyodisneyresort/portalapp/domain/data/MobileOrderOrderInfo;", "url", "h", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "tickets", "Lb8/j;", "j", "(Ljava/util/List;)Ljava/util/List;", "facilityCode", "encryptTicketNoList", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/MobileOrderAvailableTicketResponse;", "m", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)Ljp/tokyodisneyresort/portalapp/domain/apis/responses/MobileOrderAvailableTicketResponse;", "o", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/MobileOrderAvailableTicketResponse;)V", "d", "()V", "a", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenMobileOrderService;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class f {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final CtokenMobileOrderService ctokenMobileOrderService;

    @p042o7.a
    public f(CtokenMobileOrderService ctokenMobileOrderService) {
        t.f(ctokenMobileOrderService, "ctokenMobileOrderService");
        this.ctokenMobileOrderService = ctokenMobileOrderService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(M m, M m2) {
        m.x1(MobileOrderAvailableInfo.class).w().a();
        m.x1(MobileOrderAvailableTicketResponse.class).w().a();
    }

    private final void f(M realm) {
        realm.x1(MobileOrderOrderInfo.class).w().a();
        realm.x1(MobileOrderGetOrderResponse.class).w().a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(MobileOrderAvailableTicketResponse mobileOrderAvailableTicketResponse, M m, M m2) {
        for (MobileOrderAvailableInfo mobileOrderAvailableInfo : mobileOrderAvailableTicketResponse.Zm()) {
            MobileOrderAvailableInfo mobileOrderAvailableInfo2 = (MobileOrderAvailableInfo) m.x1(MobileOrderAvailableInfo.class).t("ticketNo", mobileOrderAvailableInfo.eh()).x();
            if (mobileOrderAvailableInfo2 == null) {
                mobileOrderAvailableInfo2 = (MobileOrderAvailableInfo) m.g1(MobileOrderAvailableInfo.class);
            }
            mobileOrderAvailableInfo2.dn(mobileOrderAvailableInfo.eh());
            mobileOrderAvailableInfo2.bn(mobileOrderAvailableInfo.Zm());
            mobileOrderAvailableInfo2.cn(mobileOrderAvailableInfo.an());
            MobileOrderAvailableTicketResponse mobileOrderAvailableTicketResponse2 = (MobileOrderAvailableTicketResponse) m.x1(MobileOrderAvailableTicketResponse.class).x();
            if (mobileOrderAvailableTicketResponse2 == null) {
                mobileOrderAvailableTicketResponse2 = (MobileOrderAvailableTicketResponse) m.g1(MobileOrderAvailableTicketResponse.class);
            }
            mobileOrderAvailableTicketResponse2.Zm().add(mobileOrderAvailableInfo2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(f fVar, M m, MobileOrderGetOrderResponse mobileOrderGetOrderResponse, M m2) {
        fVar.f(m);
        m.r1(mobileOrderGetOrderResponse);
    }

    public final void d() {
        final M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: b8.d
                @Override // io.realm.M.a
                public final void a(M m) {
                    f.e(mC, m);
                }
            });
            G g = G.a;
            Ia.b.a(mC, (Throwable) null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final MobileOrderOrderInfo g(String orderId) {
        t.f(orderId, "orderId");
        M mC = z0.a.c();
        try {
            MobileOrderOrderInfo mobileOrderOrderInfo = (MobileOrderOrderInfo) mC.x1(MobileOrderOrderInfo.class).t("orderId", orderId).x();
            MobileOrderOrderInfo mobileOrderOrderInfo2 = mobileOrderOrderInfo != null ? (MobileOrderOrderInfo) mC.U0(mobileOrderOrderInfo) : null;
            Ia.b.a(mC, (Throwable) null);
            return mobileOrderOrderInfo2;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final MobileOrderOrderInfo h(String url) {
        t.f(url, "url");
        M mC = z0.a.c();
        try {
            MobileOrderOrderInfo mobileOrderOrderInfo = (MobileOrderOrderInfo) mC.x1(MobileOrderOrderInfo.class).t("url", url).x();
            MobileOrderOrderInfo mobileOrderOrderInfo2 = mobileOrderOrderInfo != null ? (MobileOrderOrderInfo) mC.U0(mobileOrderOrderInfo) : null;
            Ia.b.a(mC, (Throwable) null);
            return mobileOrderOrderInfo2;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final List<MobileOrderOrderInfo> i(Date date) {
        t.f(date, "date");
        M mC = z0.a.c();
        try {
            List<MobileOrderOrderInfo> listW0 = mC.W0(mC.x1(MobileOrderOrderInfo.class).c("startAt", p.j(date), p.k(date)).w());
            Ia.b.a(mC, (Throwable) null);
            t.e(listW0, "use(...)");
            return listW0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final List<MobileOrderTicket> j(List<? extends TicketGroupTicketV3> tickets) {
        t.f(tickets, "tickets");
        M mC = z0.a.c();
        try {
            ArrayList arrayList = new ArrayList(q.v(tickets, 10));
            Iterator<T> it = tickets.iterator();
            while (true) {
                String strAn = null;
                if (!it.hasNext()) {
                    Ia.b.a(mC, (Throwable) null);
                    return arrayList;
                }
                TicketGroupTicketV3 ticketGroupTicketV3 = (TicketGroupTicketV3) it.next();
                RealmQuery realmQueryX1 = mC.x1(MobileOrderAvailableInfo.class);
                TicketInfoV7 ticketInfoV7Bn = ticketGroupTicketV3.bn();
                MobileOrderAvailableInfo mobileOrderAvailableInfo = (MobileOrderAvailableInfo) realmQueryX1.t("ticketNo", ticketInfoV7Bn != null ? ticketInfoV7Bn.eh() : null).x();
                boolean zZm = mobileOrderAvailableInfo != null ? mobileOrderAvailableInfo.Zm() : true;
                if (mobileOrderAvailableInfo != null) {
                    strAn = mobileOrderAvailableInfo.an();
                }
                arrayList.add(new MobileOrderTicket(ticketGroupTicketV3, null, null, zZm, strAn, 6, null));
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final List<Date> k() {
        Date dateB = jp.tokyodisneyresort.portalapp.utils.p.b();
        M mC = z0.a.c();
        try {
            List listW0 = mC.W0(mC.x1(MobileOrderOrderInfo.class).z("startAt", dateB).w());
            Ia.b.a(mC, (Throwable) null);
            t.e(listW0, "use(...)");
            ArrayList arrayList = new ArrayList(q.v(listW0, 10));
            Iterator it = listW0.iterator();
            while (it.hasNext()) {
                arrayList.add(p.j(((MobileOrderOrderInfo) it.next()).bn()));
            }
            return q.b0(arrayList);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final List<MobileOrderOrderInfo> l() {
        return i(new Date());
    }

    public final MobileOrderAvailableTicketResponse m(String facilityCode, List<String> encryptTicketNoList, String orderId) throws ServerErrorException {
        t.f(encryptTicketNoList, "encryptTicketNoList");
        if (facilityCode == null || orderId == null) {
            throw new IllegalArgumentException("invalid facility code or orderId null");
        }
        MobileOrderAvailableTicketResponse mobileOrderAvailableTicketResponse = (MobileOrderAvailableTicketResponse) this.ctokenMobileOrderService.requestMobileOrderAvailableTicket(new MobileOrderAvailableTicketRequest(facilityCode, encryptTicketNoList, orderId)).execute().body();
        if (mobileOrderAvailableTicketResponse != null) {
            return mobileOrderAvailableTicketResponse;
        }
        throw new ServerErrorException();
    }

    public final MobileOrderGetOrderResponse n() throws ServerErrorException {
        MobileOrderGetOrderResponse mobileOrderGetOrderResponse = (MobileOrderGetOrderResponse) this.ctokenMobileOrderService.requestMobileOrderOrders().execute().body();
        if (mobileOrderGetOrderResponse != null) {
            return mobileOrderGetOrderResponse;
        }
        throw new ServerErrorException();
    }

    public final void o(final MobileOrderAvailableTicketResponse response) {
        t.f(response, "response");
        final M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: b8.e
                @Override // io.realm.M.a
                public final void a(M m) {
                    f.p(response, mC, m);
                }
            });
            G g = G.a;
            Ia.b.a(mC, (Throwable) null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final void q(final MobileOrderGetOrderResponse response) {
        t.f(response, "response");
        final M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: b8.c
                @Override // io.realm.M.a
                public final void a(M m) {
                    f.r(this.a, mC, response, m);
                }
            });
            G g = G.a;
            Ia.b.a(mC, (Throwable) null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }
}
