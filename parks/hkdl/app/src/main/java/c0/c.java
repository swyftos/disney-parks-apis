package c0;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import s1.v;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
public final class c {
    public static final c INSTANCE = new c();

    /* JADX INFO: renamed from: lambda$-1107693731, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f3lambda$1107693731 = v.c(-1107693731, false, new Function2() { // from class: oz.a
        public final Object invoke(Object obj, Object obj2) {
            return c.e((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-542049215, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f4lambda$542049215 = v.c(-542049215, false, new Function2() { // from class: oz.b
        public final Object invoke(Object obj, Object obj2) {
            return c.f((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (d.P()) {
                d.Y(-1107693731, i, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.ComposableSingletons$MediaStoryAccessibilityNavigationKt.lambda$-1107693731.<anonymous> (MediaStoryAccessibilityNavigation.kt:71)");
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
    public static final Unit f(Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (d.P()) {
                d.Y(-542049215, i, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.ComposableSingletons$MediaStoryAccessibilityNavigationKt.lambda$-542049215.<anonymous> (MediaStoryAccessibilityNavigation.kt:90)");
            }
            if (d.P()) {
                d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    public final Function2<Composer, Integer, Unit> c() {
        return f3lambda$1107693731;
    }

    public final Function2<Composer, Integer, Unit> d() {
        return f4lambda$542049215;
    }
}
