package th0;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import n1.m;
import n1.w;
import org.jetbrains.annotations.NotNull;
import p002wk0.d;
import v1.v;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class c {

    @NotNull
    public static final c a = new c();

    @NotNull
    private static Function3<d, m, Integer, Unit> b = v.c(-2002692904, false, new Function3() { // from class: vk0.a
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return c.e((d) obj, (m) obj2, ((Integer) obj3).intValue());
        }
    });

    @NotNull
    private static Function3<d, m, Integer, Unit> c = v.c(-247039660, false, new Function3() { // from class: vk0.b
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return c.f((d) obj, (m) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(d dVar, m mVar, int i) {
        Intrinsics.checkNotNullParameter(dVar, "it");
        if ((i & 6) == 0) {
            i |= mVar.changed(dVar) ? 4 : 2;
        }
        if (mVar.e((i & 19) != 18, i & 1)) {
            if (w.P()) {
                w.Y(-2002692904, i, -1, "com.salesforce.android.smi.ui.internal.common.markdown.ComposableSingletons$InternalMarkdownComponentsKt.lambda$-2002692904.<anonymous> (InternalMarkdownComponents.kt:51)");
            }
            d.c(dVar, mVar, i & 14);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(d dVar, m mVar, int i) {
        Intrinsics.checkNotNullParameter(dVar, "it");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (w.P()) {
                w.Y(-247039660, i, -1, "com.salesforce.android.smi.ui.internal.common.markdown.ComposableSingletons$InternalMarkdownComponentsKt.lambda$-247039660.<anonymous> (InternalMarkdownComponents.kt:53)");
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
    public final Function3<d, m, Integer, Unit> c() {
        return b;
    }

    @NotNull
    public final Function3<d, m, Integer, Unit> d() {
        return c;
    }
}
