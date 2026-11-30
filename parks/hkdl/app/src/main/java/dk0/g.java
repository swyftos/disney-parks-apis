package dk0;

import androidx.compose.foundation.layout.e3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.j3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import g1.u7;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import s1.v;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class g {
    public static final g a = new g();
    private static Function3<e3, Composer, Integer, Unit> b = v.c(-1452747528, false, new Function3() { // from class: dk0.e
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return g.e((e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> c = v.c(1202120529, false, new Function2() { // from class: dk0.f
        public final Object invoke(Object obj, Object obj2) {
            return g.d((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1202120529, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.loading.ComposableSingletons$PageBreakPlaceholderKt.lambda$1202120529.<anonymous> (PageBreakPlaceholder.kt:35)");
            }
            r.b(composer, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(e3 e3Var, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(e3Var, "$this$PageBreak");
        if (composer.g((i & 17) != 16, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1452747528, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.loading.ComposableSingletons$PageBreakPlaceholderKt.lambda$-1452747528.<anonymous> (PageBreakPlaceholder.kt:20)");
            }
            Modifier modifierP = o2.p(Modifier.a, 0.0f, pk0.a.c.a.e(), 1, (Object) null);
            pk0.a.e eVar = pk0.a.e.a;
            j3.a(mj0.b.c(g3.t(modifierP, eVar.b(), eVar.a()), pk0.k.j(u7.a, composer, u7.b).getLoading().getTextPlaceholder(), n0.h.d(pk0.a.d.a.a()), null, null, 0, 0.0f, 0, 124, null), composer, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    public final Function3<e3, Composer, Integer, Unit> c() {
        return b;
    }
}
