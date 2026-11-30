package dl0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.SessionStatus;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import n1.b3;
import n1.w3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"", "timestamp", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/SessionStatus;", "status", "", "b", "(JLcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/SessionStatus;Ln1/m;I)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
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

    public static final void b(long j, @NotNull final SessionStatus sessionStatus, @Nullable n1.m mVar, final int i) {
        int i2;
        final long j2;
        Intrinsics.checkNotNullParameter(sessionStatus, "status");
        n1.m mVarA = mVar.A(-1999028529);
        if ((i & 6) == 0) {
            i2 = (mVarA.x(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.w(sessionStatus.ordinal()) ? 32 : 16;
        }
        if (mVarA.e((i2 & 19) != 18, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1999028529, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.SessionStatusEntry (SessionStatusEntry.kt:14)");
            }
            if (a.a[sessionStatus.ordinal()] == 1) {
                mVarA.s(-1216030938);
                j2 = j;
                d0.e(j2, false, Integer.valueOf(nk0.h.smi_session_status_changed_ended), null, mVarA, (i2 & 14) | 48, 8);
                mVarA.q();
            } else {
                j2 = j;
                mVarA.s(-1216027661);
                mVarA.q();
            }
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            j2 = j;
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: dl0.b2
                public final Object invoke(Object obj, Object obj2) {
                    return c2.c(j2, sessionStatus, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(long j, SessionStatus sessionStatus, int i, n1.m mVar, int i2) {
        b(j, sessionStatus, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
