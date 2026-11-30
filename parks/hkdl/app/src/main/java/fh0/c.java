package fh0;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import s1.v;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class c {
    public static final c a = new c();
    private static Function3<d, Composer, Integer, Unit> b = v.c(-2002692904, false, new Function3() { // from class: sj0.a
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return c.e((d) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function3<d, Composer, Integer, Unit> c = v.c(-247039660, false, new Function3() { // from class: sj0.b
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return c.f((d) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(d dVar, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(dVar, "it");
        if ((i & 6) == 0) {
            i |= composer.changed(dVar) ? 4 : 2;
        }
        if (composer.g((i & 19) != 18, i & 1)) {
            if (d.P()) {
                d.Y(-2002692904, i, -1, "com.salesforce.android.smi.ui.internal.common.markdown.ComposableSingletons$InternalMarkdownComponentsKt.lambda$-2002692904.<anonymous> (InternalMarkdownComponents.kt:51)");
            }
            p001tj0.d.c(dVar, composer, i & 14);
            if (d.P()) {
                d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(d dVar, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(dVar, "it");
        if (composer.g((i & 17) != 16, i & 1)) {
            if (d.P()) {
                d.Y(-247039660, i, -1, "com.salesforce.android.smi.ui.internal.common.markdown.ComposableSingletons$InternalMarkdownComponentsKt.lambda$-247039660.<anonymous> (InternalMarkdownComponents.kt:53)");
            }
            if (d.P()) {
                d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    public final Function3<d, Composer, Integer, Unit> c() {
        return b;
    }

    public final Function3<d, Composer, Integer, Unit> d() {
        return c;
    }
}
