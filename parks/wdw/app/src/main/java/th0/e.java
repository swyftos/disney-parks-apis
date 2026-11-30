package th0;

import androidx.compose.ui.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import n1.m;
import n1.w;
import org.jetbrains.annotations.NotNull;
import v1.v;
import yh0.n0;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class e {

    @NotNull
    public static final e a = new e();

    @NotNull
    private static Function5<n0.c, th0.e, androidx.compose.ui.e, m, Integer, Unit> b = v.c(-1511689556, false, new Function5() { // from class: vk0.d
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            return e.c((n0.c) obj, (e) obj2, (e) obj3, (m) obj4, ((Integer) obj5).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(n0.c cVar, th0.e eVar, androidx.compose.ui.e eVar2, m mVar, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(cVar, "state");
        Intrinsics.checkNotNullParameter(eVar, "components");
        Intrinsics.checkNotNullParameter(eVar2, "modifier");
        if ((i & 6) == 0) {
            i2 = (mVar.changed(cVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVar.changed(eVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVar.changed(eVar2) ? 256 : 128;
        }
        if (mVar.e((i2 & 1171) != 1170, i2 & 1)) {
            if (w.P()) {
                w.Y(-1511689556, i2, -1, "com.salesforce.android.smi.ui.internal.common.markdown.ComposableSingletons$MarkdownRootKt.lambda$-1511689556.<anonymous> (MarkdownRoot.kt:102)");
            }
            int i3 = (i2 >> 6) & 14;
            int i4 = i2 << 3;
            p.h(eVar2, cVar, eVar, mVar, i3 | (i4 & 112) | (i4 & 896));
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final Function5<n0.c, th0.e, androidx.compose.ui.e, m, Integer, Unit> b() {
        return b;
    }
}
