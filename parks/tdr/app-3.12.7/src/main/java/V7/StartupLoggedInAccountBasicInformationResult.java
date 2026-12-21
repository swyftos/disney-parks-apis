package V7;

import java.util.List;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: V7.L, reason: from toString */
/* JADX INFO: compiled from: StartupDataSyncLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u00040\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R%\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\n0\u00028F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0018¨\u0006\u001d"}, d2 = {"LV7/L;", "LW7/c;", "", "Ljava/lang/Exception;", "Lkotlin/Exception;", "directInformationExceptions", "LV7/O;", "ticketRelatedResult", "<init>", "(Ljava/util/List;LV7/O;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ljava/util/List;", "a", "()Ljava/util/List;", "c", "LV7/O;", "()LV7/O;", "registeredTicketEncryptNos", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class StartupLoggedInAccountBasicInformationResult extends W7.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<Exception> directInformationExceptions;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final StartupReservedDataSyncResult ticketRelatedResult;

    /* JADX WARN: Multi-variable type inference failed */
    public StartupLoggedInAccountBasicInformationResult() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public final List<Exception> a() {
        return this.directInformationExceptions;
    }

    public final List<String> b() {
        return this.ticketRelatedResult.c();
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final StartupReservedDataSyncResult getTicketRelatedResult() {
        return this.ticketRelatedResult;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StartupLoggedInAccountBasicInformationResult)) {
            return false;
        }
        StartupLoggedInAccountBasicInformationResult startupLoggedInAccountBasicInformationResult = (StartupLoggedInAccountBasicInformationResult) other;
        return C4448t.a(this.directInformationExceptions, startupLoggedInAccountBasicInformationResult.directInformationExceptions) && C4448t.a(this.ticketRelatedResult, startupLoggedInAccountBasicInformationResult.ticketRelatedResult);
    }

    public int hashCode() {
        return (this.directInformationExceptions.hashCode() * 31) + this.ticketRelatedResult.hashCode();
    }

    public String toString() {
        return "StartupLoggedInAccountBasicInformationResult(directInformationExceptions=" + this.directInformationExceptions + ", ticketRelatedResult=" + this.ticketRelatedResult + ")";
    }

    public /* synthetic */ StartupLoggedInAccountBasicInformationResult(List list, StartupReservedDataSyncResult startupReservedDataSyncResult, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? C4423q.k() : list, (i10 & 2) != 0 ? new StartupReservedDataSyncResult(null, null, null, null, 15, null) : startupReservedDataSyncResult);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public StartupLoggedInAccountBasicInformationResult(List<? extends Exception> directInformationExceptions, StartupReservedDataSyncResult ticketRelatedResult) {
        super(C4423q.J0(directInformationExceptions, ticketRelatedResult.a()));
        C4448t.f(directInformationExceptions, "directInformationExceptions");
        C4448t.f(ticketRelatedResult, "ticketRelatedResult");
        this.directInformationExceptions = directInformationExceptions;
        this.ticketRelatedResult = ticketRelatedResult;
    }
}
