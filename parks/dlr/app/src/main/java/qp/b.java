package qp;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import n1.w;
import org.jetbrains.annotations.NotNull;
import v1.v;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
public final class b {

    @NotNull
    public static final b INSTANCE = new b();

    /* JADX INFO: renamed from: lambda$-1453787651, reason: not valid java name */
    @NotNull
    private static Function2<n1.m, Integer, Unit> f3lambda$1453787651 = v.c(-1453787651, false, new Function2() { // from class: qp.a
        public final Object invoke(Object obj, Object obj2) {
            return b.c((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-1453787651, i, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.dialog.ComposableSingletons$FnBHalfStackDialogKt.lambda$-1453787651.<anonymous> (FnBHalfStackDialog.kt:25)");
            }
            f.d(null, 0.0f, 0.0f, 0L, null, mVar, 0, 31);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final Function2<n1.m, Integer, Unit> b() {
        return f3lambda$1453787651;
    }
}
