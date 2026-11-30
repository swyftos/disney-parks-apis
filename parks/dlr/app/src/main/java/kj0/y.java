package kj0;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class y {

    @NotNull
    public static final y a = new y();

    @NotNull
    private static Function2<n1.m, Integer, Unit> b = v1.v.c(-1788207364, false, new Function2() { // from class: kj0.x
        public final Object invoke(Object obj, Object obj2) {
            return y.c((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1788207364, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.ComposableSingletons$ProgressIndicatorEntryKt.lambda$-1788207364.<anonymous> (ProgressIndicatorEntry.kt:75)");
            }
            p003jj0.h.j(0.0f, 0L, 0, mVar, 0, 7);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final Function2<n1.m, Integer, Unit> b() {
        return b;
    }
}
