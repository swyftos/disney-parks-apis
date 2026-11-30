package ak0;

import androidx.compose.runtime.Composer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class y {
    public static final y a = new y();
    private static Function2<Composer, Integer, Unit> b = s1.v.c(-1788207364, false, new Function2() { // from class: ak0.x
        public final Object invoke(Object obj, Object obj2) {
            return y.c((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1788207364, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.ComposableSingletons$ProgressIndicatorEntryKt.lambda$-1788207364.<anonymous> (ProgressIndicatorEntry.kt:75)");
            }
            p003zj0.h.j(0.0f, 0L, 0, composer, 0, 7);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    public final Function2<Composer, Integer, Unit> b() {
        return b;
    }
}
