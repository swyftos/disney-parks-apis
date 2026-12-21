package V7;

import java.util.List;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p179n8.ReservationHistorySyncResult;

/* JADX INFO: renamed from: V7.G, reason: from toString */
/* JADX INFO: compiled from: StartupDataSyncLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u00040\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R%\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019¨\u0006\u001a"}, d2 = {"LV7/G;", "", "", "Ljava/lang/Exception;", "Lkotlin/Exception;", "directInformationExceptions", "LV7/N;", "reservationTicketPreparationResult", "<init>", "(Ljava/util/List;LV7/N;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "b", "LV7/N;", "()LV7/N;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class StartupBasicInformationPreparationResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<Exception> directInformationExceptions;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final StartupReservationTicketPreparationResult reservationTicketPreparationResult;

    /* JADX WARN: Multi-variable type inference failed */
    public StartupBasicInformationPreparationResult() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public final List<Exception> a() {
        return this.directInformationExceptions;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final StartupReservationTicketPreparationResult getReservationTicketPreparationResult() {
        return this.reservationTicketPreparationResult;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StartupBasicInformationPreparationResult)) {
            return false;
        }
        StartupBasicInformationPreparationResult startupBasicInformationPreparationResult = (StartupBasicInformationPreparationResult) other;
        return C4448t.a(this.directInformationExceptions, startupBasicInformationPreparationResult.directInformationExceptions) && C4448t.a(this.reservationTicketPreparationResult, startupBasicInformationPreparationResult.reservationTicketPreparationResult);
    }

    public int hashCode() {
        return (this.directInformationExceptions.hashCode() * 31) + this.reservationTicketPreparationResult.hashCode();
    }

    public String toString() {
        return "StartupBasicInformationPreparationResult(directInformationExceptions=" + this.directInformationExceptions + ", reservationTicketPreparationResult=" + this.reservationTicketPreparationResult + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StartupBasicInformationPreparationResult(List<? extends Exception> directInformationExceptions, StartupReservationTicketPreparationResult reservationTicketPreparationResult) {
        C4448t.f(directInformationExceptions, "directInformationExceptions");
        C4448t.f(reservationTicketPreparationResult, "reservationTicketPreparationResult");
        this.directInformationExceptions = directInformationExceptions;
        this.reservationTicketPreparationResult = reservationTicketPreparationResult;
    }

    public /* synthetic */ StartupBasicInformationPreparationResult(List list, StartupReservationTicketPreparationResult startupReservationTicketPreparationResult, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? C4423q.k() : list, (i10 & 2) != 0 ? new StartupReservationTicketPreparationResult(new ReservationHistorySyncResult(null, null, null, null, 15, null), null, null, null, null, 6, null) : startupReservationTicketPreparationResult);
    }
}
