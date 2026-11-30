package nj0;

import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import i1.z7;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import n1.w;
import org.jetbrains.annotations.NotNull;
import v1.v;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class g {

    @NotNull
    public static final g a = new g();

    @NotNull
    private static Function3<f3, n1.m, Integer, Unit> b = v.c(-1452747528, false, new Function3() { // from class: nj0.e
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return g.e((f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
        }
    });

    @NotNull
    private static Function2<n1.m, Integer, Unit> c = v.c(1202120529, false, new Function2() { // from class: nj0.f
        public final Object invoke(Object obj, Object obj2) {
            return g.d((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(1202120529, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.loading.ComposableSingletons$PageBreakPlaceholderKt.lambda$1202120529.<anonymous> (PageBreakPlaceholder.kt:35)");
            }
            r.b(mVar, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(f3 f3Var, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(f3Var, "$this$PageBreak");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (w.P()) {
                w.Y(-1452747528, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.loading.ComposableSingletons$PageBreakPlaceholderKt.lambda$-1452747528.<anonymous> (PageBreakPlaceholder.kt:20)");
            }
            androidx.compose.ui.e eVarP = p2.p(androidx.compose.ui.e.a, 0.0f, zj0.a.c.a.e(), 1, (Object) null);
            zj0.a.e eVar = zj0.a.e.a;
            l3.a(wi0.b.c(i3.t(eVarP, eVar.b(), eVar.a()), zj0.k.j(z7.a, mVar, z7.b).getLoading().getTextPlaceholder(), o0.h.d(zj0.a.d.a.a()), null, null, 0, 0.0f, 0, 124, null), mVar, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final Function3<f3, n1.m, Integer, Unit> c() {
        return b;
    }
}
