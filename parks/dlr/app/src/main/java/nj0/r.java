package nj0;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import n1.b3;
import n1.w;
import n1.w3;
import org.jetbrains.annotations.Nullable;
import p003jj0.Function1;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"", "b", "(Ln1/m;I)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class r {
    public static final void b(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(856382043);
        if (mVarA.e(i != 0, i & 1)) {
            if (w.P()) {
                w.Y(856382043, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.loading.PageBreakPlaceholder (PageBreakPlaceholder.kt:18)");
            }
            Function1.b(g.a.c(), mVarA, 6);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: nj0.q
                public final Object invoke(Object obj, Object obj2) {
                    return r.c(i, (n1.m) obj, ((Integer) obj2).intValue());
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
