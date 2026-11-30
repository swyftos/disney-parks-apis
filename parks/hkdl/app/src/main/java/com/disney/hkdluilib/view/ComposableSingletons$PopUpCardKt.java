package com.disney.hkdluilib.view;

import androidx.compose.foundation.layout.g3;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import b3.a;
import com.disney.hkdluilib.view.ComposableSingletons$PopUpCardKt;
import g1.k7;
import j70.c;
import j70.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import s1.v;
import u3.h;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPopUpCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PopUpCard.kt\ncom/disney/hkdluilib/view/ComposableSingletons$PopUpCardKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,81:1\n113#2:82\n*S KotlinDebug\n*F\n+ 1 PopUpCard.kt\ncom/disney/hkdluilib/view/ComposableSingletons$PopUpCardKt\n*L\n69#1:82\n*E\n"})
public final class ComposableSingletons$PopUpCardKt {
    public static final ComposableSingletons$PopUpCardKt INSTANCE = new ComposableSingletons$PopUpCardKt();
    private static Function2<Composer, Integer, Unit> lambda$1052783930 = v.c(1052783930, false, new Function2() { // from class: yl.b
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$PopUpCardKt.lambda_1052783930$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1052783930$lambda$0(Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (d.P()) {
                d.Y(1052783930, i, -1, "com.disney.hkdluilib.view.ComposableSingletons$PopUpCardKt.lambda$1052783930.<anonymous> (PopUpCard.kt:67)");
            }
            k7.d(b3.d.c(e.ic_close, composer, 0), (String) null, g3.r(Modifier.a, h.h(24)), a.a(c.hyperion_blue_700, composer, 0), composer, 432, 0);
            if (d.P()) {
                d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1052783930$hkdl_ui_lib_release() {
        return lambda$1052783930;
    }
}
