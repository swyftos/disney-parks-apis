package p075f8;

import D7.q;
import D7.r;
import Ia.b;
import io.realm.C3483f0;
import io.realm.M;
import java.io.IOException;
import java.util.Date;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.ParkInfoService;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.ParkConditionResponseV3;
import jp.tokyodisneyresort.portalapp.domain.data.ParkAreaCoordinateV2;
import jp.tokyodisneyresort.portalapp.domain.data.ParkOperationCalendar;
import jp.tokyodisneyresort.portalapp.domain.data.ParkScheduleV2;
import jp.tokyodisneyresort.portalapp.domain.data.TicketSaleCondition;
import jp.tokyodisneyresort.portalapp.utils.B0;
import p139k7.a;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.N;
import p337za.G;
import retrofit2.Response;

/* JADX INFO: compiled from: ParkLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0012\u0010\u000eJ\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\t¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010!\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lf8/f;", "", "Ljp/tokyodisneyresort/portalapp/domain/apis/ParkInfoService;", "parkInfoService", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/ParkInfoService;)V", "Lza/G;", "e", "()V", "LD7/r;", "j", "()LD7/r;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ParkConditionResponseV3;", "k", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ParkConditionResponseV3;", "parkCondition", "p", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ParkConditionResponseV3;)V", "h", "", "i", "()Z", "Ljava/util/Date;", "date", "", "Ljp/tokyodisneyresort/portalapp/domain/data/ParkOperationCalendar;", "f", "(Ljava/util/Date;)Ljava/util/List;", "parkCalendarsResponse", "n", "(LD7/r;)V", "LD7/q;", "parkAreaCoordinateResponse", "l", "(LD7/q;)V", "a", "Ljp/tokyodisneyresort/portalapp/domain/apis/ParkInfoService;", "getParkInfoService", "()Ljp/tokyodisneyresort/portalapp/domain/apis/ParkInfoService;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ParkInfoService parkInfoService;

    @a
    public f(ParkInfoService parkInfoService) {
        C4448t.f(parkInfoService, "parkInfoService");
        this.parkInfoService = parkInfoService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.util.List] */
    public static final void g(M m10, Date date, N n10, M m11) {
        n10.f47257a = m10.W0(m10.x1(ParkOperationCalendar.class).v("date", date).w());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(M m10, q qVar, M m11) {
        m10.x1(ParkAreaCoordinateV2.class).w().a();
        m10.u1(qVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(M m10, r rVar, M m11) {
        m10.x1(ParkOperationCalendar.class).w().a();
        m10.u1(rVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(M m10, ParkConditionResponseV3 parkConditionResponseV3, M m11) {
        m10.x1(ParkScheduleV2.class).w().a();
        m10.x1(TicketSaleCondition.class).w().a();
        C3483f0<ParkConditionResponseV3> c3483f0W = m10.x1(ParkConditionResponseV3.class).w();
        for (ParkConditionResponseV3 parkConditionResponseV4 : c3483f0W) {
            parkConditionResponseV4.Gn().n();
            parkConditionResponseV4.Hn().n();
        }
        c3483f0W.a();
        m10.r1(parkConditionResponseV3);
    }

    public final void e() throws ServerErrorException, IOException {
        Response<q> responseExecute = this.parkInfoService.requestParkAreas().execute();
        if (responseExecute.code() != 200) {
            C4448t.c(responseExecute);
            throw p334z7.a.b(responseExecute, null, 1, null);
        }
        q qVarBody = responseExecute.body();
        if (qVarBody != null) {
            l(qVarBody);
        } else {
            C4448t.c(responseExecute);
            throw p334z7.a.b(responseExecute, null, 1, null);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [T, java.util.List] */
    public final List<ParkOperationCalendar> f(final Date date) throws IOException {
        C4448t.f(date, "date");
        final N n10 = new N();
        n10.f47257a = C4423q.k();
        final M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: f8.d
                @Override // io.realm.M.a
                public final void a(M m10) {
                    f.g(mC, date, n10, m10);
                }
            });
            G g10 = G.f62060a;
            b.a(mC, null);
            return (List) n10.f47257a;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b.a(mC, th);
                throw th2;
            }
        }
    }

    public final ParkConditionResponseV3 h() throws IOException {
        M mC = B0.f46809a.c();
        try {
            ParkConditionResponseV3 parkConditionResponseV3 = (ParkConditionResponseV3) mC.x1(ParkConditionResponseV3.class).x();
            ParkConditionResponseV3 parkConditionResponseV4 = parkConditionResponseV3 != null ? (ParkConditionResponseV3) mC.N0(parkConditionResponseV3) : null;
            b.a(mC, null);
            return parkConditionResponseV4;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b.a(mC, th);
                throw th2;
            }
        }
    }

    public final boolean i() throws IOException {
        M mC = B0.f46809a.c();
        try {
            boolean z10 = mC.x1(ParkAreaCoordinateV2.class).g() > 0;
            b.a(mC, null);
            return z10;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b.a(mC, th);
                throw th2;
            }
        }
    }

    public final r j() throws ServerErrorException {
        r rVarBody = this.parkInfoService.requestParkCalendars().execute().body();
        if (rVarBody != null) {
            return rVarBody;
        }
        throw new ServerErrorException(null, null, 3, null);
    }

    public final ParkConditionResponseV3 k() throws ServerErrorException {
        ParkConditionResponseV3 parkConditionResponseV3Body = this.parkInfoService.requestParkConditions().execute().body();
        if (parkConditionResponseV3Body != null) {
            return parkConditionResponseV3Body;
        }
        throw new ServerErrorException(null, null, 3, null);
    }

    public final void l(final q parkAreaCoordinateResponse) throws IOException {
        C4448t.f(parkAreaCoordinateResponse, "parkAreaCoordinateResponse");
        final M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: f8.b
                @Override // io.realm.M.a
                public final void a(M m10) {
                    f.m(mC, parkAreaCoordinateResponse, m10);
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

    public final void n(final r parkCalendarsResponse) throws IOException {
        C4448t.f(parkCalendarsResponse, "parkCalendarsResponse");
        final M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: f8.e
                @Override // io.realm.M.a
                public final void a(M m10) {
                    f.o(mC, parkCalendarsResponse, m10);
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

    public final void p(final ParkConditionResponseV3 parkCondition) throws IOException {
        C4448t.f(parkCondition, "parkCondition");
        final M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: f8.c
                @Override // io.realm.M.a
                public final void a(M m10) {
                    f.q(mC, parkCondition, m10);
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
