package V7;

import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p179n8.ReservationHistorySyncResult;
import p179n8.ReservationTicketSyncError;
import p205p8.TicketGroupFetchResult;

/* JADX INFO: renamed from: V7.B, reason: from toString */
/* JADX INFO: compiled from: ReservationTicketPreparationLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0010\b\u0002\u0010\f\u001a\n\u0018\u00010\nj\u0004\u0018\u0001`\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u001a\u0010\u001fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\"\u0010$\u001a\u0004\b \u0010%R\u001f\u0010\f\u001a\n\u0018\u00010\nj\u0004\u0018\u0001`\u000b8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)¨\u0006*"}, d2 = {"LV7/B;", "LW7/c;", "LV7/A;", "task", "Ln8/a;", "reservationHistoryResult", "Lp8/b;", "ticketGroupFetchResult", "Ln8/b;", "ticketGroupError", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "<init>", "(LV7/A;Ln8/a;Lp8/b;Ln8/b;Ljava/lang/Exception;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "LV7/A;", "c", "()LV7/A;", "Ln8/a;", "()Ln8/a;", "d", "Lp8/b;", "e", "()Lp8/b;", "Ln8/b;", "()Ln8/b;", "f", "Ljava/lang/Exception;", "a", "()Ljava/lang/Exception;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ReservationTicketPreparationTaskResult extends W7.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final A task;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final ReservationHistorySyncResult reservationHistoryResult;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final TicketGroupFetchResult ticketGroupFetchResult;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final ReservationTicketSyncError ticketGroupError;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final Exception exception;

    public /* synthetic */ ReservationTicketPreparationTaskResult(A a10, ReservationHistorySyncResult reservationHistorySyncResult, TicketGroupFetchResult ticketGroupFetchResult, ReservationTicketSyncError reservationTicketSyncError, Exception exc, int i10, C4440k c4440k) {
        this(a10, (i10 & 2) != 0 ? new ReservationHistorySyncResult(null, null, null, null, 15, null) : reservationHistorySyncResult, (i10 & 4) != 0 ? null : ticketGroupFetchResult, (i10 & 8) != 0 ? null : reservationTicketSyncError, (i10 & 16) != 0 ? null : exc);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Exception getException() {
        return this.exception;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final ReservationHistorySyncResult getReservationHistoryResult() {
        return this.reservationHistoryResult;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final A getTask() {
        return this.task;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final ReservationTicketSyncError getTicketGroupError() {
        return this.ticketGroupError;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final TicketGroupFetchResult getTicketGroupFetchResult() {
        return this.ticketGroupFetchResult;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReservationTicketPreparationTaskResult)) {
            return false;
        }
        ReservationTicketPreparationTaskResult reservationTicketPreparationTaskResult = (ReservationTicketPreparationTaskResult) other;
        return this.task == reservationTicketPreparationTaskResult.task && C4448t.a(this.reservationHistoryResult, reservationTicketPreparationTaskResult.reservationHistoryResult) && C4448t.a(this.ticketGroupFetchResult, reservationTicketPreparationTaskResult.ticketGroupFetchResult) && C4448t.a(this.ticketGroupError, reservationTicketPreparationTaskResult.ticketGroupError) && C4448t.a(this.exception, reservationTicketPreparationTaskResult.exception);
    }

    public int hashCode() {
        int iHashCode = ((this.task.hashCode() * 31) + this.reservationHistoryResult.hashCode()) * 31;
        TicketGroupFetchResult ticketGroupFetchResult = this.ticketGroupFetchResult;
        int iHashCode2 = (iHashCode + (ticketGroupFetchResult == null ? 0 : ticketGroupFetchResult.hashCode())) * 31;
        ReservationTicketSyncError reservationTicketSyncError = this.ticketGroupError;
        int iHashCode3 = (iHashCode2 + (reservationTicketSyncError == null ? 0 : reservationTicketSyncError.hashCode())) * 31;
        Exception exc = this.exception;
        return iHashCode3 + (exc != null ? exc.hashCode() : 0);
    }

    public String toString() {
        return "ReservationTicketPreparationTaskResult(task=" + this.task + ", reservationHistoryResult=" + this.reservationHistoryResult + ", ticketGroupFetchResult=" + this.ticketGroupFetchResult + ", ticketGroupError=" + this.ticketGroupError + ", exception=" + this.exception + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReservationTicketPreparationTaskResult(A task, ReservationHistorySyncResult reservationHistoryResult, TicketGroupFetchResult ticketGroupFetchResult, ReservationTicketSyncError reservationTicketSyncError, Exception exc) {
        super(C4423q.e(exc));
        C4448t.f(task, "task");
        C4448t.f(reservationHistoryResult, "reservationHistoryResult");
        this.task = task;
        this.reservationHistoryResult = reservationHistoryResult;
        this.ticketGroupFetchResult = ticketGroupFetchResult;
        this.ticketGroupError = reservationTicketSyncError;
        this.exception = exc;
    }
}
