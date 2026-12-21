package p179n8;

import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.ReservationHistoriesResponseV2;
import jp.tokyodisneyresort.portalapp.domain.data.TicketReservationV2;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p205p8.TicketGroupFetchResult;

/* JADX INFO: renamed from: n8.a, reason: from toString */
/* JADX INFO: compiled from: ReservationTicketSyncResult.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJJ\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b \u0010\u001fR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001a\u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Ln8/a;", "", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ReservationHistoriesResponseV2;", "reservationResponse", "", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketReservationV2;", "ticketReservations", "Ln8/b;", "errors", "Lp8/b;", "ticketGroupFetchResult", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ReservationHistoriesResponseV2;Ljava/util/List;Ljava/util/List;Lp8/b;)V", "a", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ReservationHistoriesResponseV2;Ljava/util/List;Ljava/util/List;Lp8/b;)Ln8/a;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ReservationHistoriesResponseV2;", "d", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ReservationHistoriesResponseV2;", "b", "Ljava/util/List;", "f", "()Ljava/util/List;", "c", "Lp8/b;", "e", "()Lp8/b;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ReservationHistorySyncResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final ReservationHistoriesResponseV2 reservationResponse;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<TicketReservationV2> ticketReservations;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<ReservationTicketSyncError> errors;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final TicketGroupFetchResult ticketGroupFetchResult;

    public ReservationHistorySyncResult() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ReservationHistorySyncResult b(ReservationHistorySyncResult reservationHistorySyncResult, ReservationHistoriesResponseV2 reservationHistoriesResponseV2, List list, List list2, TicketGroupFetchResult ticketGroupFetchResult, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            reservationHistoriesResponseV2 = reservationHistorySyncResult.reservationResponse;
        }
        if ((i10 & 2) != 0) {
            list = reservationHistorySyncResult.ticketReservations;
        }
        if ((i10 & 4) != 0) {
            list2 = reservationHistorySyncResult.errors;
        }
        if ((i10 & 8) != 0) {
            ticketGroupFetchResult = reservationHistorySyncResult.ticketGroupFetchResult;
        }
        return reservationHistorySyncResult.a(reservationHistoriesResponseV2, list, list2, ticketGroupFetchResult);
    }

    public final ReservationHistorySyncResult a(ReservationHistoriesResponseV2 reservationResponse, List<? extends TicketReservationV2> ticketReservations, List<ReservationTicketSyncError> errors, TicketGroupFetchResult ticketGroupFetchResult) {
        C4448t.f(errors, "errors");
        return new ReservationHistorySyncResult(reservationResponse, ticketReservations, errors, ticketGroupFetchResult);
    }

    public final List<ReservationTicketSyncError> c() {
        return this.errors;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final ReservationHistoriesResponseV2 getReservationResponse() {
        return this.reservationResponse;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final TicketGroupFetchResult getTicketGroupFetchResult() {
        return this.ticketGroupFetchResult;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReservationHistorySyncResult)) {
            return false;
        }
        ReservationHistorySyncResult reservationHistorySyncResult = (ReservationHistorySyncResult) other;
        return C4448t.a(this.reservationResponse, reservationHistorySyncResult.reservationResponse) && C4448t.a(this.ticketReservations, reservationHistorySyncResult.ticketReservations) && C4448t.a(this.errors, reservationHistorySyncResult.errors) && C4448t.a(this.ticketGroupFetchResult, reservationHistorySyncResult.ticketGroupFetchResult);
    }

    public final List<TicketReservationV2> f() {
        return this.ticketReservations;
    }

    public int hashCode() {
        ReservationHistoriesResponseV2 reservationHistoriesResponseV2 = this.reservationResponse;
        int iHashCode = (reservationHistoriesResponseV2 == null ? 0 : reservationHistoriesResponseV2.hashCode()) * 31;
        List<TicketReservationV2> list = this.ticketReservations;
        int iHashCode2 = (((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.errors.hashCode()) * 31;
        TicketGroupFetchResult ticketGroupFetchResult = this.ticketGroupFetchResult;
        return iHashCode2 + (ticketGroupFetchResult != null ? ticketGroupFetchResult.hashCode() : 0);
    }

    public String toString() {
        return "ReservationHistorySyncResult(reservationResponse=" + this.reservationResponse + ", ticketReservations=" + this.ticketReservations + ", errors=" + this.errors + ", ticketGroupFetchResult=" + this.ticketGroupFetchResult + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ReservationHistorySyncResult(ReservationHistoriesResponseV2 reservationHistoriesResponseV2, List<? extends TicketReservationV2> list, List<ReservationTicketSyncError> errors, TicketGroupFetchResult ticketGroupFetchResult) {
        C4448t.f(errors, "errors");
        this.reservationResponse = reservationHistoriesResponseV2;
        this.ticketReservations = list;
        this.errors = errors;
        this.ticketGroupFetchResult = ticketGroupFetchResult;
    }

    public /* synthetic */ ReservationHistorySyncResult(ReservationHistoriesResponseV2 reservationHistoriesResponseV2, List list, List list2, TicketGroupFetchResult ticketGroupFetchResult, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? null : reservationHistoriesResponseV2, (i10 & 2) != 0 ? null : list, (i10 & 4) != 0 ? C4423q.k() : list2, (i10 & 8) != 0 ? null : ticketGroupFetchResult);
    }
}
