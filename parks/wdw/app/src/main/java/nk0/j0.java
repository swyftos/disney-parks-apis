package nk0;

import dl0.x2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import n1.m;
import n1.w;
import ok0.a;
import org.jetbrains.annotations.NotNull;
import v1.v;
import xk0.b;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class j0 {

    @NotNull
    public static final j0 a = new j0();

    @NotNull
    private static Function3<Function2<? super m, ? super Integer, Unit>, m, Integer, Unit> b = v.c(-1100140500, false, new Function3() { // from class: bl0.g0
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return j0.g((Function2) obj, (m) obj2, ((Integer) obj3).intValue());
        }
    });

    @NotNull
    private static Function2<m, Integer, Unit> c = v.c(-559447769, false, new Function2() { // from class: bl0.h0
        public final Object invoke(Object obj, Object obj2) {
            return j0.h((m) obj, ((Integer) obj2).intValue());
        }
    });

    @NotNull
    private static Function2<m, Integer, Unit> d = v.c(931268340, false, new Function2() { // from class: bl0.i0
        public final Object invoke(Object obj, Object obj2) {
            return j0.f((m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(931268340, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ComposableSingletons$AutomatedMessageContainerKt.lambda$931268340.<anonymous> (AutomatedMessageContainer.kt:158)");
            }
            i.i(new a.C0038a(b.f(b.a, null, 0L, true, null, null, 27, null)), false, mVar, 48);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(Function2 function2, m mVar, int i) {
        Intrinsics.checkNotNullParameter(function2, "it");
        if ((i & 6) == 0) {
            i |= mVar.P(function2) ? 4 : 2;
        }
        if (mVar.e((i & 19) != 18, i & 1)) {
            if (w.P()) {
                w.Y(-1100140500, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ComposableSingletons$AutomatedMessageContainerKt.lambda$-1100140500.<anonymous> (AutomatedMessageContainer.kt:90)");
            }
            function2.invoke(mVar, Integer.valueOf(i & 14));
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-559447769, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ComposableSingletons$AutomatedMessageContainerKt.lambda$-559447769.<anonymous> (AutomatedMessageContainer.kt:119)");
            }
            x2.d(false, mVar, 6);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final Function3<Function2<? super m, ? super Integer, Unit>, m, Integer, Unit> d() {
        return b;
    }

    @NotNull
    public final Function2<m, Integer, Unit> e() {
        return c;
    }
}
