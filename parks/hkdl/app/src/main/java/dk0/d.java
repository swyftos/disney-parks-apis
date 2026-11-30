package dk0;

import androidx.compose.runtime.Composer;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import s1.v;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class d {
    public static final d a = new d();
    private static Function2<Composer, Integer, Unit> b = v.c(-2058916284, false, new Function2() { // from class: dk0.a
        public final Object invoke(Object obj, Object obj2) {
            return d.e((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> c = v.c(-362906671, false, new Function2() { // from class: dk0.b
        public final Object invoke(Object obj, Object obj2) {
            return d.f((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> d = v.c(-484987384, false, new Function2() { // from class: dk0.c
        public final Object invoke(Object obj, Object obj2) {
            return d.g((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-2058916284, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.loading.ComposableSingletons$ComposedEntryPlaceholderKt.lambda$-2058916284.<anonymous> (ComposedEntryPlaceholder.kt:45)");
            }
            m.f(composer, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit f(Composer composer, int i) throws NoWhenBranchMatchedException {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-362906671, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.loading.ComposableSingletons$ComposedEntryPlaceholderKt.lambda$-362906671.<anonymous> (ComposedEntryPlaceholder.kt:95)");
            }
            m.h(true, 0.0f, 0.0f, composer, 6, 6);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit g(Composer composer, int i) throws NoWhenBranchMatchedException {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-484987384, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.loading.ComposableSingletons$ComposedEntryPlaceholderKt.lambda$-484987384.<anonymous> (ComposedEntryPlaceholder.kt:104)");
            }
            m.h(false, 0.0f, 0.0f, composer, 6, 6);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    public final Function2<Composer, Integer, Unit> d() {
        return b;
    }
}
