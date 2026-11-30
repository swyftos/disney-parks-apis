package kj0;

import ak0.x2;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import lj0.a;
import s1.v;
import uj0.b;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class j0 {
    public static final j0 a = new j0();
    private static Function3<Function2<? super Composer, ? super Integer, Unit>, Composer, Integer, Unit> b = v.c(-1100140500, false, new Function3() { // from class: yj0.g0
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return j0.g((Function2) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> c = v.c(-559447769, false, new Function2() { // from class: yj0.h0
        public final Object invoke(Object obj, Object obj2) {
            return j0.h((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> d = v.c(931268340, false, new Function2() { // from class: yj0.i0
        public final Object invoke(Object obj, Object obj2) {
            return j0.f((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (d.P()) {
                d.Y(931268340, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ComposableSingletons$AutomatedMessageContainerKt.lambda$931268340.<anonymous> (AutomatedMessageContainer.kt:158)");
            }
            i.i(new a.C0023a(b.f(b.a, null, 0L, true, null, null, 27, null)), false, composer, 48);
            if (d.P()) {
                d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(Function2 function2, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(function2, "it");
        if ((i & 6) == 0) {
            i |= composer.R(function2) ? 4 : 2;
        }
        if (composer.g((i & 19) != 18, i & 1)) {
            if (d.P()) {
                d.Y(-1100140500, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ComposableSingletons$AutomatedMessageContainerKt.lambda$-1100140500.<anonymous> (AutomatedMessageContainer.kt:90)");
            }
            function2.invoke(composer, Integer.valueOf(i & 14));
            if (d.P()) {
                d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (d.P()) {
                d.Y(-559447769, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ComposableSingletons$AutomatedMessageContainerKt.lambda$-559447769.<anonymous> (AutomatedMessageContainer.kt:119)");
            }
            x2.d(false, composer, 6);
            if (d.P()) {
                d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    public final Function3<Function2<? super Composer, ? super Integer, Unit>, Composer, Integer, Unit> d() {
        return b;
    }

    public final Function2<Composer, Integer, Unit> e() {
        return c;
    }
}
