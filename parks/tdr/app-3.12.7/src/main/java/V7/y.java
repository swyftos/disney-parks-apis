package V7;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.ReservationHistoriesResponseV2;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p179n8.ReservationHistorySyncResult;
import p179n8.ReservationTicketSyncError;
import p205p8.TicketGroupFetchResult;
import p205p8.TicketGroupUpdateError;

/* JADX INFO: compiled from: ReservationTicketPreparationLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0017B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0010J\u001b\u0010\u0015\u001a\u00020\u00142\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u0012¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"LV7/y;", "", "Ln8/r;", "reservationTicketSyncLogic", "LP7/b;", "experienceShareLogic", "Ld8/n;", "onlineCheckInLogic", "<init>", "(Ln8/r;LP7/b;Ld8/n;)V", "", "caller", "LV7/B;", "g", "(Ljava/lang/String;)LV7/B;", "i", "()LV7/B;", "e", "", "results", "LV7/N;", "d", "(Ljava/util/List;)LV7/N;", "a", "Ln8/r;", "b", "LP7/b;", "c", "Ld8/n;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class y {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final a f12193d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final p179n8.r reservationTicketSyncLogic;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final P7.b experienceShareLogic;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final p049d8.n onlineCheckInLogic;

    /* JADX INFO: compiled from: ReservationTicketPreparationLogic.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LV7/y$a;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class a {
        public /* synthetic */ a(C4440k c4440k) {
            this();
        }

        private a() {
        }
    }

    @p139k7.a
    public y(p179n8.r reservationTicketSyncLogic, P7.b experienceShareLogic, p049d8.n onlineCheckInLogic) {
        C4448t.f(reservationTicketSyncLogic, "reservationTicketSyncLogic");
        C4448t.f(experienceShareLogic, "experienceShareLogic");
        C4448t.f(onlineCheckInLogic, "onlineCheckInLogic");
        this.reservationTicketSyncLogic = reservationTicketSyncLogic;
        this.experienceShareLogic = experienceShareLogic;
        this.onlineCheckInLogic = onlineCheckInLogic;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G f(y yVar) throws ServerErrorException, IOException {
        yVar.experienceShareLogic.b(yVar.experienceShareLogic.n());
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r5v1, types: [T, n8.a] */
    public static final p337za.G h(p144kotlin.jvm.internal.N n10, y yVar, String str) throws IOException {
        ?? O10 = yVar.reservationTicketSyncLogic.o(true, false, str);
        n10.f47257a = O10;
        ReservationHistoriesResponseV2 reservationResponse = O10.getReservationResponse();
        if (reservationResponse != null) {
            yVar.onlineCheckInLogic.y();
            yVar.onlineCheckInLogic.i0(reservationResponse);
        }
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, p8.b] */
    public static final p337za.G j(p144kotlin.jvm.internal.N n10, y yVar) {
        n10.f47257a = yVar.reservationTicketSyncLogic.z();
        return p337za.G.f62060a;
    }

    public final StartupReservationTicketPreparationResult d(List<ReservationTicketPreparationTaskResult> results) {
        C4448t.f(results, "results");
        LinkedHashMap linkedHashMap = new LinkedHashMap(Pa.f.c(p144kotlin.collections.M.d(C4423q.v(results, 10)), 16));
        for (Object obj : results) {
            linkedHashMap.put(((ReservationTicketPreparationTaskResult) obj).getTask(), obj);
        }
        ReservationTicketPreparationTaskResult reservationTicketPreparationTaskResult = (ReservationTicketPreparationTaskResult) p144kotlin.collections.M.i(linkedHashMap, A.RESERVATION_HISTORY);
        ReservationTicketPreparationTaskResult reservationTicketPreparationTaskResult2 = (ReservationTicketPreparationTaskResult) p144kotlin.collections.M.i(linkedHashMap, A.TICKET_GROUPS);
        return new StartupReservationTicketPreparationResult(ReservationHistorySyncResult.b(reservationTicketPreparationTaskResult.getReservationHistoryResult(), null, null, C4423q.J0(reservationTicketPreparationTaskResult.getReservationHistoryResult().c(), C4423q.o(reservationTicketPreparationTaskResult2.getTicketGroupError())), null, 11, null), reservationTicketPreparationTaskResult2.getTicketGroupFetchResult(), reservationTicketPreparationTaskResult2.getException(), reservationTicketPreparationTaskResult.getException(), ((ReservationTicketPreparationTaskResult) p144kotlin.collections.M.i(linkedHashMap, A.EXPERIENCE_SHARE)).getException());
    }

    public final ReservationTicketPreparationTaskResult e() throws Exception {
        return new ReservationTicketPreparationTaskResult(A.EXPERIENCE_SHARE, null, null, null, jp.tokyodisneyresort.portalapp.utils.Q.h("ReservationTicketPreparationLogic", new Ka.a() { // from class: V7.w
            @Override // Ka.a
            public final Object invoke() {
                return y.f(this.f12190a);
            }
        }), 14, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, n8.a] */
    public final ReservationTicketPreparationTaskResult g(final String caller) throws Exception {
        C4448t.f(caller, "caller");
        final p144kotlin.jvm.internal.N n10 = new p144kotlin.jvm.internal.N();
        n10.f47257a = new ReservationHistorySyncResult(null, null, null, null, 15, null);
        return new ReservationTicketPreparationTaskResult(A.RESERVATION_HISTORY, (ReservationHistorySyncResult) n10.f47257a, null, null, jp.tokyodisneyresort.portalapp.utils.Q.h("ReservationTicketPreparationLogic", new Ka.a() { // from class: V7.v
            @Override // Ka.a
            public final Object invoke() {
                return y.h(n10, this, caller);
            }
        }), 12, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, p8.b] */
    public final ReservationTicketPreparationTaskResult i() throws Exception {
        final p144kotlin.jvm.internal.N n10 = new p144kotlin.jvm.internal.N();
        n10.f47257a = new TicketGroupFetchResult(null, null, 3, null);
        Exception excH = jp.tokyodisneyresort.portalapp.utils.Q.h("ReservationTicketPreparationLogic", new Ka.a() { // from class: V7.x
            @Override // Ka.a
            public final Object invoke() {
                return y.j(n10, this);
            }
        });
        A a10 = A.TICKET_GROUPS;
        T t10 = n10.f47257a;
        TicketGroupFetchResult ticketGroupFetchResult = (TicketGroupFetchResult) t10;
        TicketGroupUpdateError error = ((TicketGroupFetchResult) t10).getError();
        return new ReservationTicketPreparationTaskResult(a10, null, ticketGroupFetchResult, error != null ? new ReservationTicketSyncError(p179n8.u.FETCH_TICKET_GROUPS_BEFORE_REGISTER, error.getException()) : null, excH, 2, null);
    }
}
