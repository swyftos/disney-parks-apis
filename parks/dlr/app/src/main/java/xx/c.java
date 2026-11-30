package xx;

import c1.t3;
import c1.z3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import n1.w;
import org.jetbrains.annotations.NotNull;
import v1.v;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
public final class c {

    @NotNull
    public static final c INSTANCE = new c();

    /* JADX INFO: renamed from: lambda$-978849206, reason: not valid java name */
    @NotNull
    private static Function2<n1.m, Integer, Unit> f3lambda$978849206 = v.c(-978849206, false, new Function2() { // from class: xx.a
        public final Object invoke(Object obj, Object obj2) {
            return c.f((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    @NotNull
    private static Function2<n1.m, Integer, Unit> lambda$1037850357 = v.c(1037850357, false, new Function2() { // from class: xx.b
        public final Object invoke(Object obj, Object obj2) {
            return c.e((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(1037850357, i, -1, "com.disney.wdpro.hawkeye.ui.link.confirmation.composables.ComposableSingletons$HawkeyeLinkingConfirmationComposableKt.lambda$1037850357.<anonymous> (HawkeyeLinkingConfirmationComposable.kt:239)");
            }
            t3.c(e3.d.c(gu.j.ic_onboarding_close, mVar, 0), e3.h.a(gu.p.close_button, mVar, 0), (androidx.compose.ui.e) null, z3.a.a(mVar, z3.b).n(), mVar, 0, 4);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-978849206, i, -1, "com.disney.wdpro.hawkeye.ui.link.confirmation.composables.ComposableSingletons$HawkeyeLinkingConfirmationComposableKt.lambda$-978849206.<anonymous> (HawkeyeLinkingConfirmationComposable.kt:226)");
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
    public final Function2<n1.m, Integer, Unit> c() {
        return f3lambda$978849206;
    }

    @NotNull
    public final Function2<n1.m, Integer, Unit> d() {
        return lambda$1037850357;
    }
}
