package p179n8;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p311xa.C5744t;
import p311xa.PriorityExceptionSelection;

/* JADX INFO: compiled from: ReservationTicketSyncErrorExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\"\u0015\u0010\u0004\u001a\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003\"\u001d\u0010\b\u001a\u0004\u0018\u00010\u0000*\b\u0012\u0004\u0012\u00020\u00000\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\"\u0017\u0010\b\u001a\u0004\u0018\u00010\u0000*\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b\"\u0017\u0010\b\u001a\u0004\u0018\u00010\u0000*\u00020\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e\"\u0018\u0010\u0012\u001a\u00020\u0001*\u00020\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Ln8/b;", "", "a", "(Ln8/b;)Ljava/lang/String;", "detailMessage", "", "c", "(Ljava/util/List;)Ln8/b;", "topPriorityError", "Ln8/t;", "e", "(Ln8/t;)Ln8/b;", "Ln8/a;", "d", "(Ln8/a;)Ln8/b;", "", "b", "(Ljava/lang/Throwable;)Ljava/lang/String;", "syncErrorDetailMessage", "portalapp_v3.12.7_20261207_prdRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class c {
    public static final String a(ReservationTicketSyncError reservationTicketSyncError) {
        C4448t.f(reservationTicketSyncError, "<this>");
        return reservationTicketSyncError.getStep() + ":" + b(reservationTicketSyncError.getException());
    }

    private static final String b(Throwable th) {
        if (!(th instanceof ServerErrorException)) {
            return th.getClass().getSimpleName() + ":" + th.getMessage();
        }
        Throwable cause = th.getCause();
        if (cause != null) {
            String str = cause.getClass().getSimpleName() + ":" + cause.getMessage() + " [server=" + th.getMessage() + "]";
            if (str != null) {
                return str;
            }
        }
        return th.getClass().getSimpleName() + ":" + th.getMessage();
    }

    public static final ReservationTicketSyncError c(List<ReservationTicketSyncError> list) {
        C4448t.f(list, "<this>");
        ArrayList arrayList = new ArrayList(C4423q.v(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((ReservationTicketSyncError) it.next()).getException());
        }
        PriorityExceptionSelection priorityExceptionSelectionB = C5744t.b(arrayList);
        Object obj = null;
        if (priorityExceptionSelectionB == null) {
            return null;
        }
        for (Object obj2 : list) {
            ReservationTicketSyncError reservationTicketSyncError = (ReservationTicketSyncError) obj2;
            if (reservationTicketSyncError.getException() == priorityExceptionSelectionB.getMetadataSource() || C4448t.a(reservationTicketSyncError.getException(), priorityExceptionSelectionB.getMetadataSource())) {
                obj = obj2;
                break;
            }
        }
        return (ReservationTicketSyncError) obj;
    }

    public static final ReservationTicketSyncError d(ReservationHistorySyncResult reservationHistorySyncResult) {
        C4448t.f(reservationHistorySyncResult, "<this>");
        return c(reservationHistorySyncResult.c());
    }

    public static final ReservationTicketSyncError e(ReservationTicketSyncResult reservationTicketSyncResult) {
        C4448t.f(reservationTicketSyncResult, "<this>");
        return c(reservationTicketSyncResult.a());
    }
}
