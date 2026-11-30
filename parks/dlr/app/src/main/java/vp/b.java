package vp;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import n1.m;
import n1.w;
import org.jetbrains.annotations.NotNull;
import v1.v;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
public final class b {

    @NotNull
    public static final b INSTANCE = new b();

    @NotNull
    private static Function2<m, Integer, Unit> lambda$1695848379 = v.c(1695848379, false, new Function2() { // from class: vp.a
        public final Object invoke(Object obj, Object obj2) {
            return b.c((m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(1695848379, i, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.swipe.ComposableSingletons$FnBSwipeToRevealKt.lambda$1695848379.<anonymous> (FnBSwipeToReveal.kt:75)");
            }
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final Function2<m, Integer, Unit> b() {
        return lambda$1695848379;
    }
}
