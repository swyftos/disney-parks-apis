package V7;

import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p179n8.ReservationHistorySyncResult;
import p205p8.TicketGroupFetchResult;

/* JADX INFO: renamed from: V7.N, reason: from toString */
/* JADX INFO: compiled from: StartupDataSyncLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u0007\u0012\u000e\u0010\t\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u0007\u0012\u000e\u0010\n\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001f\u0010\b\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R\u001f\u0010\t\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010 \u001a\u0004\b\u0018\u0010!R\u001f\u0010\n\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u00078\u0006¢\u0006\f\n\u0004\b\"\u0010 \u001a\u0004\b#\u0010!¨\u0006$"}, d2 = {"LV7/N;", "LW7/c;", "Ln8/a;", "reservationHistoryResult", "Lp8/b;", "ticketGroupFetchResult", "Ljava/lang/Exception;", "Lkotlin/Exception;", "ticketGroupException", "reservationException", "experienceShareException", "<init>", "(Ln8/a;Lp8/b;Ljava/lang/Exception;Ljava/lang/Exception;Ljava/lang/Exception;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ln8/a;", "c", "()Ln8/a;", "Lp8/b;", "e", "()Lp8/b;", "d", "Ljava/lang/Exception;", "()Ljava/lang/Exception;", "f", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class StartupReservationTicketPreparationResult extends W7.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final ReservationHistorySyncResult reservationHistoryResult;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final TicketGroupFetchResult ticketGroupFetchResult;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final Exception ticketGroupException;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final Exception reservationException;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final Exception experienceShareException;

    public /* synthetic */ StartupReservationTicketPreparationResult(ReservationHistorySyncResult reservationHistorySyncResult, TicketGroupFetchResult ticketGroupFetchResult, Exception exc, Exception exc2, Exception exc3, int i10, C4440k c4440k) {
        this(reservationHistorySyncResult, (i10 & 2) != 0 ? null : ticketGroupFetchResult, (i10 & 4) != 0 ? null : exc, exc2, exc3);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Exception getExperienceShareException() {
        return this.experienceShareException;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Exception getReservationException() {
        return this.reservationException;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final ReservationHistorySyncResult getReservationHistoryResult() {
        return this.reservationHistoryResult;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Exception getTicketGroupException() {
        return this.ticketGroupException;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final TicketGroupFetchResult getTicketGroupFetchResult() {
        return this.ticketGroupFetchResult;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StartupReservationTicketPreparationResult)) {
            return false;
        }
        StartupReservationTicketPreparationResult startupReservationTicketPreparationResult = (StartupReservationTicketPreparationResult) other;
        return C4448t.a(this.reservationHistoryResult, startupReservationTicketPreparationResult.reservationHistoryResult) && C4448t.a(this.ticketGroupFetchResult, startupReservationTicketPreparationResult.ticketGroupFetchResult) && C4448t.a(this.ticketGroupException, startupReservationTicketPreparationResult.ticketGroupException) && C4448t.a(this.reservationException, startupReservationTicketPreparationResult.reservationException) && C4448t.a(this.experienceShareException, startupReservationTicketPreparationResult.experienceShareException);
    }

    public int hashCode() {
        int iHashCode = this.reservationHistoryResult.hashCode() * 31;
        TicketGroupFetchResult ticketGroupFetchResult = this.ticketGroupFetchResult;
        int iHashCode2 = (iHashCode + (ticketGroupFetchResult == null ? 0 : ticketGroupFetchResult.hashCode())) * 31;
        Exception exc = this.ticketGroupException;
        int iHashCode3 = (iHashCode2 + (exc == null ? 0 : exc.hashCode())) * 31;
        Exception exc2 = this.reservationException;
        int iHashCode4 = (iHashCode3 + (exc2 == null ? 0 : exc2.hashCode())) * 31;
        Exception exc3 = this.experienceShareException;
        return iHashCode4 + (exc3 != null ? exc3.hashCode() : 0);
    }

    public String toString() {
        return "StartupReservationTicketPreparationResult(reservationHistoryResult=" + this.reservationHistoryResult + ", ticketGroupFetchResult=" + this.ticketGroupFetchResult + ", ticketGroupException=" + this.ticketGroupException + ", reservationException=" + this.reservationException + ", experienceShareException=" + this.experienceShareException + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StartupReservationTicketPreparationResult(ReservationHistorySyncResult reservationHistoryResult, TicketGroupFetchResult ticketGroupFetchResult, Exception exc, Exception exc2, Exception exc3) {
        super(C4423q.n(exc, exc2, exc3));
        C4448t.f(reservationHistoryResult, "reservationHistoryResult");
        this.reservationHistoryResult = reservationHistoryResult;
        this.ticketGroupFetchResult = ticketGroupFetchResult;
        this.ticketGroupException = exc;
        this.reservationException = exc2;
        this.experienceShareException = exc3;
    }
}
