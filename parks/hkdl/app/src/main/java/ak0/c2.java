package ak0;

import androidx.compose.runtime.Composer;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.SessionStatus;
import k1.d3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"", "timestamp", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/SessionStatus;", "status", "", "b", "(JLcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/SessionStatus;Landroidx/compose/runtime/Composer;I)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class c2 {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[SessionStatus.values().length];
            try {
                iArr[SessionStatus.Ended.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            a = iArr;
        }
    }

    public static final void b(long j, final SessionStatus sessionStatus, Composer composer, final int i) {
        int i2;
        final long j2;
        Intrinsics.checkNotNullParameter(sessionStatus, "status");
        Composer composerD = composer.D(-1999028529);
        if ((i & 6) == 0) {
            i2 = (composerD.A(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.z(sessionStatus.ordinal()) ? 32 : 16;
        }
        if (composerD.g((i2 & 19) != 18, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1999028529, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.SessionStatusEntry (SessionStatusEntry.kt:14)");
            }
            if (a.a[sessionStatus.ordinal()] == 1) {
                composerD.v(-1216030938);
                j2 = j;
                d0.e(j2, false, Integer.valueOf(kj0.h.n1), null, composerD, (i2 & 14) | 48, 8);
                composerD.t();
            } else {
                j2 = j;
                composerD.v(-1216027661);
                composerD.t();
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            j2 = j;
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ak0.b2
                public final Object invoke(Object obj, Object obj2) {
                    return c2.c(j2, sessionStatus, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(long j, SessionStatus sessionStatus, int i, Composer composer, int i2) {
        b(j, sessionStatus, composer, k1.k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
