package kj0;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import n1.b3;
import n1.w3;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"", "b", "(Ln1/m;I)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class f1 {
    public static final void b(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(890228521);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(890228521, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.PreChatBubbleEntry (PreChatEntry.kt:24)");
            }
            w wVar = w.a;
            p003jj0.y0.h(null, true, "PRE_CHAT_SUBMISSION", null, wVar.d(), null, 0.0f, false, null, wVar.e(), mVarA, 805331376, 489);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: kj0.e1
                public final Object invoke(Object obj, Object obj2) {
                    return f1.c(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(int i, n1.m mVar, int i2) {
        b(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
