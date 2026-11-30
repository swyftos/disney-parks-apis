package com.salesforce.android.smi.ui.internal.screens.chatfeed;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import g1.k7;
import g1.u7;
import i2.C0108v;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class b0 {
    public static final b0 a = new b0();
    private static Function2<Composer, Integer, Unit> b = s1.v.c(890520555, false, new Function2() { // from class: com.salesforce.android.smi.ui.internal.screens.chatfeed.a0
        public final Object invoke(Object obj, Object obj2) {
            return b0.c((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(890520555, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.ComposableSingletons$ChatFeedScreenKt.lambda$890520555.<anonymous> (ChatFeedScreen.kt:308)");
            }
            u7 u7Var = u7.a;
            int i2 = u7.b;
            k7.d(pk0.k.k(u7Var, composer, i2).z(composer, 0), b3.h.a(kj0.h.O0, composer, 0), (Modifier) null, C0108v.b(pk0.k.j(u7Var, composer, i2).getOptions().getParticipantClientMenuItemIcon(), pk0.k.k(u7Var, composer, i2).z(composer, 0)), composer, 0, 4);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    public final Function2<Composer, Integer, Unit> b() {
        return b;
    }
}
