package p179n8;

import Ka.l;
import java.util.List;
import jc.a;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: ReservationTicketSyncLogging.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0019\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0001H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\b\u001a\u00020\u0002*\u00020\u0001H\u0002¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"", "Ln8/b;", "", "d", "(Ljava/util/List;)Ljava/lang/String;", "Lza/G;", "b", "(Ln8/b;)V", "c", "(Ln8/b;)Ljava/lang/String;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class e {
    public static final void b(ReservationTicketSyncError reservationTicketSyncError) {
        C4448t.f(reservationTicketSyncError, "<this>");
        a.INSTANCE.h("reservationTicketSync").b("[ABORT] " + c(reservationTicketSyncError), new Object[0]);
    }

    private static final String c(ReservationTicketSyncError reservationTicketSyncError) {
        u step = reservationTicketSyncError.getStep();
        String simpleName = reservationTicketSyncError.getException().getClass().getSimpleName();
        String message = reservationTicketSyncError.getException().getMessage();
        if (message == null) {
            message = "";
        }
        return "step=" + step + " exception=" + simpleName + ":" + message;
    }

    public static final String d(List<ReservationTicketSyncError> list) {
        C4448t.f(list, "<this>");
        if (list.isEmpty()) {
            return "[]";
        }
        return "[\n" + C4423q.v0(list, ",\n", null, null, 0, null, new l() { // from class: n8.d
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return e.e((ReservationTicketSyncError) obj);
            }
        }, 30, null) + "\n]";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence e(ReservationTicketSyncError it) {
        C4448t.f(it, "it");
        return c(it);
    }
}
