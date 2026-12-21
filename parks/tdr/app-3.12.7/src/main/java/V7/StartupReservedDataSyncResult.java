package V7;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p179n8.ReservationTicketSyncError;

/* JADX INFO: renamed from: V7.O, reason: from toString */
/* JADX INFO: compiled from: StartupDataSyncLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u00060\u0002\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0002\u0012\u0010\b\u0002\u0010\n\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR(\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u00060\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u0017\u0010\u001aR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR\u001f\u0010\n\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u001f\u0010 \u001a\u0010\u0012\f\u0012\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u00060\u00028F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001a¨\u0006!"}, d2 = {"LV7/O;", "LW7/c;", "", "", "registeredTicketEncryptNos", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exceptions", "Ln8/b;", "reservationTicketSyncErrors", "ticketSyncException", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Exception;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ljava/util/List;", "c", "()Ljava/util/List;", "d", "e", "Ljava/lang/Exception;", "()Ljava/lang/Exception;", "a", "allExceptions", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class StartupReservedDataSyncResult extends W7.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<String> registeredTicketEncryptNos;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<Exception> exceptions;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<ReservationTicketSyncError> reservationTicketSyncErrors;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final Exception ticketSyncException;

    public StartupReservedDataSyncResult() {
        this(null, null, null, null, 15, null);
    }

    public final List<Exception> a() {
        List<Exception> listB = b();
        List<ReservationTicketSyncError> list = this.reservationTicketSyncErrors;
        ArrayList arrayList = new ArrayList(C4423q.v(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((ReservationTicketSyncError) it.next()).getException());
        }
        return C4423q.J0(C4423q.J0(listB, arrayList), C4423q.o(this.ticketSyncException));
    }

    public List<Exception> b() {
        return this.exceptions;
    }

    public final List<String> c() {
        return this.registeredTicketEncryptNos;
    }

    public final List<ReservationTicketSyncError> d() {
        return this.reservationTicketSyncErrors;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Exception getTicketSyncException() {
        return this.ticketSyncException;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StartupReservedDataSyncResult)) {
            return false;
        }
        StartupReservedDataSyncResult startupReservedDataSyncResult = (StartupReservedDataSyncResult) other;
        return C4448t.a(this.registeredTicketEncryptNos, startupReservedDataSyncResult.registeredTicketEncryptNos) && C4448t.a(this.exceptions, startupReservedDataSyncResult.exceptions) && C4448t.a(this.reservationTicketSyncErrors, startupReservedDataSyncResult.reservationTicketSyncErrors) && C4448t.a(this.ticketSyncException, startupReservedDataSyncResult.ticketSyncException);
    }

    public int hashCode() {
        int iHashCode = ((((this.registeredTicketEncryptNos.hashCode() * 31) + this.exceptions.hashCode()) * 31) + this.reservationTicketSyncErrors.hashCode()) * 31;
        Exception exc = this.ticketSyncException;
        return iHashCode + (exc == null ? 0 : exc.hashCode());
    }

    public String toString() {
        return "StartupReservedDataSyncResult(registeredTicketEncryptNos=" + this.registeredTicketEncryptNos + ", exceptions=" + this.exceptions + ", reservationTicketSyncErrors=" + this.reservationTicketSyncErrors + ", ticketSyncException=" + this.ticketSyncException + ")";
    }

    public /* synthetic */ StartupReservedDataSyncResult(List list, List list2, List list3, Exception exc, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? C4423q.k() : list, (i10 & 2) != 0 ? C4423q.k() : list2, (i10 & 4) != 0 ? C4423q.k() : list3, (i10 & 8) != 0 ? null : exc);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public StartupReservedDataSyncResult(List<String> registeredTicketEncryptNos, List<? extends Exception> exceptions, List<ReservationTicketSyncError> reservationTicketSyncErrors, Exception exc) {
        super(exceptions);
        C4448t.f(registeredTicketEncryptNos, "registeredTicketEncryptNos");
        C4448t.f(exceptions, "exceptions");
        C4448t.f(reservationTicketSyncErrors, "reservationTicketSyncErrors");
        this.registeredTicketEncryptNos = registeredTicketEncryptNos;
        this.exceptions = exceptions;
        this.reservationTicketSyncErrors = reservationTicketSyncErrors;
        this.ticketSyncException = exc;
    }
}
