package com.disney.commerce.hkdlcommercelib.features.membership.presentation;

import androidx.compose.runtime.Composer;
import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ComposableSingletons$MembershipTabRowKt {
    public static final ComposableSingletons$MembershipTabRowKt INSTANCE = new ComposableSingletons$MembershipTabRowKt();

    /* JADX INFO: renamed from: lambda$-1296454741, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f1lambda$1296454741 = s1.v.c(-1296454741, false, new Function2() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.a
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$MembershipTabRowKt.lambda__1296454741$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1296454741$lambda$0(Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1296454741, i, -1, "com.disney.commerce.hkdlcommercelib.features.membership.presentation.ComposableSingletons$MembershipTabRowKt.lambda$-1296454741.<anonymous> (MembershipTabRow.kt:29)");
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: getLambda$-1296454741$hkdl_commerce_lib_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m175getLambda$1296454741$hkdl_commerce_lib_release() {
        return f1lambda$1296454741;
    }
}
