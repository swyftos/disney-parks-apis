package fh0;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import com.twobigears.audio360.AudioEngine;
import kh0.n0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import s1.v;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class e {
    public static final e a = new e();
    private static Function5<n0.c, fh0.e, Modifier, Composer, Integer, Unit> b = v.c(-1511689556, false, new Function5() { // from class: sj0.d
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            return e.c((n0.c) obj, (e) obj2, (Modifier) obj3, (Composer) obj4, ((Integer) obj5).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(n0.c cVar, fh0.e eVar, Modifier modifier, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(cVar, "state");
        Intrinsics.checkNotNullParameter(eVar, "components");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        if ((i & 6) == 0) {
            i2 = (composer.changed(cVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composer.changed(eVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composer.changed(modifier) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if (composer.g((i2 & 1171) != 1170, i2 & 1)) {
            if (d.P()) {
                d.Y(-1511689556, i2, -1, "com.salesforce.android.smi.ui.internal.common.markdown.ComposableSingletons$MarkdownRootKt.lambda$-1511689556.<anonymous> (MarkdownRoot.kt:102)");
            }
            int i3 = (i2 >> 6) & 14;
            int i4 = i2 << 3;
            p.h(modifier, cVar, eVar, composer, i3 | (i4 & 112) | (i4 & 896));
            if (d.P()) {
                d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    public final Function5<n0.c, fh0.e, Modifier, Composer, Integer, Unit> b() {
        return b;
    }
}
