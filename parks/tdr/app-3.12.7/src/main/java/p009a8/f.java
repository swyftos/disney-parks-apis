package p009a8;

import A7.MobileOrderAvailableTicketRequest;
import Ia.b;
import io.realm.M;
import io.realm.RealmQuery;
import java.io.IOException;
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
import jp.tokyodisneyresort.portalapp.utils.B0;
import jp.tokyodisneyresort.portalapp.utils.r;
import p139k7.a;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p311xa.C5737p;
import p337za.G;

/* JADX INFO: compiled from: MobileOrderLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001c\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u001e\u001a\u00020\u001a¢\u0006\u0004\b\u001f\u0010\u001dJ!\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u00132\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u0013¢\u0006\u0004\b#\u0010$J/\u0010(\u001a\u00020'2\b\u0010%\u001a\u0004\u0018\u00010\u001a2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00132\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b(\u0010)J\u0015\u0010*\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020'¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020\b¢\u0006\u0004\b,\u0010-R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/¨\u00060"}, d2 = {"La8/f;", "", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenMobileOrderService;", "ctokenMobileOrderService", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenMobileOrderService;)V", "Lio/realm/M;", "realm", "Lza/G;", "f", "(Lio/realm/M;)V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/MobileOrderGetOrderResponse;", "n", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/MobileOrderGetOrderResponse;", "response", "q", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/MobileOrderGetOrderResponse;)V", "Ljava/util/Date;", "date", "", "Ljp/tokyodisneyresort/portalapp/domain/data/MobileOrderOrderInfo;", "i", "(Ljava/util/Date;)Ljava/util/List;", "l", "()Ljava/util/List;", "k", "", "orderId", "g", "(Ljava/lang/String;)Ljp/tokyodisneyresort/portalapp/domain/data/MobileOrderOrderInfo;", "url", "h", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "tickets", "La8/j;", "j", "(Ljava/util/List;)Ljava/util/List;", "facilityCode", "encryptTicketNoList", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/MobileOrderAvailableTicketResponse;", "m", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)Ljp/tokyodisneyresort/portalapp/domain/apis/responses/MobileOrderAvailableTicketResponse;", "o", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/MobileOrderAvailableTicketResponse;)V", "d", "()V", "a", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenMobileOrderService;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final CtokenMobileOrderService ctokenMobileOrderService;

    @a
    public f(CtokenMobileOrderService ctokenMobileOrderService) {
        C4448t.f(ctokenMobileOrderService, "ctokenMobileOrderService");
        this.ctokenMobileOrderService = ctokenMobileOrderService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(M m10, M m11) {
        m10.x1(MobileOrderAvailableInfo.class).w().a();
        m10.x1(MobileOrderAvailableTicketResponse.class).w().a();
    }

    private final void f(M realm) {
        realm.x1(MobileOrderOrderInfo.class).w().a();
        realm.x1(MobileOrderGetOrderResponse.class).w().a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(MobileOrderAvailableTicketResponse mobileOrderAvailableTicketResponse, M m10, M m11) {
        for (MobileOrderAvailableInfo mobileOrderAvailableInfo : mobileOrderAvailableTicketResponse.Fn()) {
            MobileOrderAvailableInfo mobileOrderAvailableInfo2 = (MobileOrderAvailableInfo) m10.x1(MobileOrderAvailableInfo.class).t("ticketNo", mobileOrderAvailableInfo.zh()).x();
            if (mobileOrderAvailableInfo2 == null) {
                mobileOrderAvailableInfo2 = (MobileOrderAvailableInfo) m10.g1(MobileOrderAvailableInfo.class);
            }
            mobileOrderAvailableInfo2.Jn(mobileOrderAvailableInfo.zh());
            mobileOrderAvailableInfo2.Hn(mobileOrderAvailableInfo.Fn());
            mobileOrderAvailableInfo2.In(mobileOrderAvailableInfo.Gn());
            MobileOrderAvailableTicketResponse mobileOrderAvailableTicketResponse2 = (MobileOrderAvailableTicketResponse) m10.x1(MobileOrderAvailableTicketResponse.class).x();
            if (mobileOrderAvailableTicketResponse2 == null) {
                mobileOrderAvailableTicketResponse2 = (MobileOrderAvailableTicketResponse) m10.g1(MobileOrderAvailableTicketResponse.class);
            }
            mobileOrderAvailableTicketResponse2.Fn().add(mobileOrderAvailableInfo2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(f fVar, M m10, MobileOrderGetOrderResponse mobileOrderGetOrderResponse, M m11) {
        fVar.f(m10);
        m10.r1(mobileOrderGetOrderResponse);
    }

    public final void d() {
        final M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: a8.d
                @Override // io.realm.M.a
                public final void a(M m10) {
                    f.e(mC, m10);
                }
            });
            G g10 = G.f62060a;
            b.a(mC, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b.a(mC, th);
                throw th2;
            }
        }
    }

    public final MobileOrderOrderInfo g(String orderId) throws IOException {
        C4448t.f(orderId, "orderId");
        M mC = B0.f46809a.c();
        try {
            MobileOrderOrderInfo mobileOrderOrderInfo = (MobileOrderOrderInfo) mC.x1(MobileOrderOrderInfo.class).t("orderId", orderId).x();
            MobileOrderOrderInfo mobileOrderOrderInfo2 = mobileOrderOrderInfo != null ? (MobileOrderOrderInfo) mC.N0(mobileOrderOrderInfo) : null;
            b.a(mC, null);
            return mobileOrderOrderInfo2;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b.a(mC, th);
                throw th2;
            }
        }
    }

    public final MobileOrderOrderInfo h(String url) throws IOException {
        C4448t.f(url, "url");
        M mC = B0.f46809a.c();
        try {
            MobileOrderOrderInfo mobileOrderOrderInfo = (MobileOrderOrderInfo) mC.x1(MobileOrderOrderInfo.class).t("url", url).x();
            MobileOrderOrderInfo mobileOrderOrderInfo2 = mobileOrderOrderInfo != null ? (MobileOrderOrderInfo) mC.N0(mobileOrderOrderInfo) : null;
            b.a(mC, null);
            return mobileOrderOrderInfo2;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b.a(mC, th);
                throw th2;
            }
        }
    }

    public final List<MobileOrderOrderInfo> i(Date date) throws IOException {
        C4448t.f(date, "date");
        M mC = B0.f46809a.c();
        try {
            List<MobileOrderOrderInfo> listW0 = mC.W0(mC.x1(MobileOrderOrderInfo.class).c("startAt", C5737p.j(date), C5737p.k(date)).w());
            b.a(mC, null);
            C4448t.e(listW0, "use(...)");
            return listW0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b.a(mC, th);
                throw th2;
            }
        }
    }

    public final List<MobileOrderTicket> j(List<? extends TicketGroupTicketV3> tickets) throws IOException {
        C4448t.f(tickets, "tickets");
        M mC = B0.f46809a.c();
        try {
            ArrayList arrayList = new ArrayList(C4423q.v(tickets, 10));
            Iterator<T> it = tickets.iterator();
            while (true) {
                String strGn = null;
                if (!it.hasNext()) {
                    b.a(mC, null);
                    return arrayList;
                }
                TicketGroupTicketV3 ticketGroupTicketV3 = (TicketGroupTicketV3) it.next();
                RealmQuery realmQueryX1 = mC.x1(MobileOrderAvailableInfo.class);
                TicketInfoV7 ticketInfoV7Hn = ticketGroupTicketV3.Hn();
                MobileOrderAvailableInfo mobileOrderAvailableInfo = (MobileOrderAvailableInfo) realmQueryX1.t("ticketNo", ticketInfoV7Hn != null ? ticketInfoV7Hn.zh() : null).x();
                boolean zFn = mobileOrderAvailableInfo != null ? mobileOrderAvailableInfo.Fn() : true;
                if (mobileOrderAvailableInfo != null) {
                    strGn = mobileOrderAvailableInfo.Gn();
                }
                arrayList.add(new MobileOrderTicket(ticketGroupTicketV3, null, null, zFn, strGn, 6, null));
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b.a(mC, th);
                throw th2;
            }
        }
    }

    public final List<Date> k() throws IOException {
        Date dateB = r.b();
        M mC = B0.f46809a.c();
        try {
            List listW0 = mC.W0(mC.x1(MobileOrderOrderInfo.class).z("startAt", dateB).w());
            b.a(mC, null);
            C4448t.e(listW0, "use(...)");
            ArrayList arrayList = new ArrayList(C4423q.v(listW0, 10));
            Iterator it = listW0.iterator();
            while (it.hasNext()) {
                arrayList.add(C5737p.j(((MobileOrderOrderInfo) it.next()).Hn()));
            }
            return C4423q.b0(arrayList);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b.a(mC, th);
                throw th2;
            }
        }
    }

    public final List<MobileOrderOrderInfo> l() {
        return i(new Date());
    }

    public final MobileOrderAvailableTicketResponse m(String facilityCode, List<String> encryptTicketNoList, String orderId) {
        C4448t.f(encryptTicketNoList, "encryptTicketNoList");
        if (facilityCode == null || orderId == null) {
            throw new IllegalArgumentException("invalid facility code or orderId null");
        }
        MobileOrderAvailableTicketResponse mobileOrderAvailableTicketResponseBody = this.ctokenMobileOrderService.requestMobileOrderAvailableTicket(new MobileOrderAvailableTicketRequest(facilityCode, encryptTicketNoList, orderId)).execute().body();
        if (mobileOrderAvailableTicketResponseBody != null) {
            return mobileOrderAvailableTicketResponseBody;
        }
        throw new ServerErrorException(null, null, 3, null);
    }

    public final MobileOrderGetOrderResponse n() throws ServerErrorException {
        MobileOrderGetOrderResponse mobileOrderGetOrderResponseBody = this.ctokenMobileOrderService.requestMobileOrderOrders().execute().body();
        if (mobileOrderGetOrderResponseBody != null) {
            return mobileOrderGetOrderResponseBody;
        }
        throw new ServerErrorException(null, null, 3, null);
    }

    public final void o(final MobileOrderAvailableTicketResponse response) {
        C4448t.f(response, "response");
        final M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: a8.e
                @Override // io.realm.M.a
                public final void a(M m10) {
                    f.p(response, mC, m10);
                }
            });
            G g10 = G.f62060a;
            b.a(mC, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b.a(mC, th);
                throw th2;
            }
        }
    }

    public final void q(final MobileOrderGetOrderResponse response) throws IOException {
        C4448t.f(response, "response");
        final M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: a8.c
                @Override // io.realm.M.a
                public final void a(M m10) {
                    f.r(this.f14769a, mC, response, m10);
                }
            });
            G g10 = G.f62060a;
            b.a(mC, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b.a(mC, th);
                throw th2;
            }
        }
    }
}
