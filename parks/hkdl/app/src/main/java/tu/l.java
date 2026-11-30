package tu;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import ez.m;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import s1.v;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
public final class l {
    public static final l INSTANCE = new l();

    /* JADX INFO: renamed from: lambda$-518309665, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f2lambda$518309665 = v.c(-518309665, false, new Function2() { // from class: hz.i
        public final Object invoke(Object obj, Object obj2) {
            return l.g((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$192220832 = v.c(192220832, false, new Function2() { // from class: hz.j
        public final Object invoke(Object obj, Object obj2) {
            return l.e((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-2107121069, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f1lambda$2107121069 = v.c(-2107121069, false, new Function2() { // from class: hz.k
        public final Object invoke(Object obj, Object obj2) {
            return l.f((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (d.P()) {
                d.Y(192220832, i, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.ComposableSingletons$MobileOrderListAppBarKt.lambda$192220832.<anonymous> (MobileOrderListAppBar.kt:121)");
            }
            m.e(null, "Reset", null, composer, 48, 5);
            if (d.P()) {
                d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (d.P()) {
                d.Y(-2107121069, i, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.ComposableSingletons$MobileOrderListAppBarKt.lambda$-2107121069.<anonymous> (MobileOrderListAppBar.kt:134)");
            }
            if (d.P()) {
                d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (d.P()) {
                d.Y(-518309665, i, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.ComposableSingletons$MobileOrderListAppBarKt.lambda$-518309665.<anonymous> (MobileOrderListAppBar.kt:44)");
            }
            if (d.P()) {
                d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    public final Function2<Composer, Integer, Unit> d() {
        return f2lambda$518309665;
    }
}
