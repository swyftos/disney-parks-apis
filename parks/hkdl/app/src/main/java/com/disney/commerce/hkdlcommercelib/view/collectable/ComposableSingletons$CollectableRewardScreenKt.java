package com.disney.commerce.hkdlcommercelib.view.collectable;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import g1.k7;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import s1.v;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ComposableSingletons$CollectableRewardScreenKt {
    public static final ComposableSingletons$CollectableRewardScreenKt INSTANCE = new ComposableSingletons$CollectableRewardScreenKt();
    private static Function2<Composer, Integer, Unit> lambda$1763996906 = v.c(1763996906, false, new Function2() { // from class: com.disney.commerce.hkdlcommercelib.view.collectable.k
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$CollectableRewardScreenKt.lambda_1763996906$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1763996906$lambda$0(Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1763996906, i, -1, "com.disney.commerce.hkdlcommercelib.view.collectable.ComposableSingletons$CollectableRewardScreenKt.lambda$1763996906.<anonymous> (CollectableRewardScreen.kt:84)");
            }
            k7.d(b3.d.c(R.drawable.close, composer, 0), (String) null, (Modifier) null, b3.a.a(R.color.hyperion_blue_700, composer, 0), composer, 48, 4);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1763996906$hkdl_commerce_lib_release() {
        return lambda$1763996906;
    }
}
