package ck0;

import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.j3;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.AllowedFileTypes;
import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.AttachmentConfiguration;
import g1.k7;
import g1.u7;
import i2.C0108v;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBottomSheetMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BottomSheetMenu.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/input/ComposableSingletons$BottomSheetMenuKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,286:1\n75#2:287\n75#2:288\n75#2:289\n1282#3,6:290\n1282#3,6:296\n1282#3,6:302\n*S KotlinDebug\n*F\n+ 1 BottomSheetMenu.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/input/ComposableSingletons$BottomSheetMenuKt\n*L\n159#1:287\n181#1:288\n200#1:289\n278#1:290,6\n279#1:296,6\n280#1:302,6\n*E\n"})
public final class e1 {
    public static final e1 a = new e1();
    private static Function2<Composer, Integer, Unit> b = s1.v.c(-13862384, false, new Function2() { // from class: ck0.u0
        public final Object invoke(Object obj, Object obj2) {
            return e1.x((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> c = s1.v.c(1652011311, false, new Function2() { // from class: ck0.v0
        public final Object invoke(Object obj, Object obj2) {
            return e1.q((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> d = s1.v.c(-439952135, false, new Function2() { // from class: ck0.w0
        public final Object invoke(Object obj, Object obj2) {
            return e1.z((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> e = s1.v.c(-1558132648, false, new Function2() { // from class: ck0.x0
        public final Object invoke(Object obj, Object obj2) {
            return e1.y((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> f = s1.v.c(185246091, false, new Function2() { // from class: ck0.y0
        public final Object invoke(Object obj, Object obj2) {
            return e1.r((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> g = s1.v.c(-1269079190, false, new Function2() { // from class: ck0.z0
        public final Object invoke(Object obj, Object obj2) {
            return e1.w((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> h = s1.v.c(845753822, false, new Function2() { // from class: ck0.a1
        public final Object invoke(Object obj, Object obj2) {
            return e1.s((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1652011311, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.ComposableSingletons$BottomSheetMenuKt.lambda$1652011311.<anonymous> (BottomSheetMenu.kt:161)");
            }
            j3.a(g3.r(Modifier.a, pk0.a.e.a.c()), composer, 6);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(185246091, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.ComposableSingletons$BottomSheetMenuKt.lambda$185246091.<anonymous> (BottomSheetMenu.kt:195)");
            }
            Modifier modifierR = g3.r(Modifier.a, pk0.a.e.a.c());
            u7 u7Var = u7.a;
            int i2 = u7.b;
            k7.d(pk0.k.k(u7Var, composer, i2).n(composer, 0), (String) null, modifierR, C0108v.b(((androidx.compose.ui.graphics.i0) composer.p(g1.n2.a())).z(), pk0.k.k(u7Var, composer, i2).n(composer, 0)), composer, 432, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(845753822, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.ComposableSingletons$BottomSheetMenuKt.lambda$845753822.<anonymous> (BottomSheetMenu.kt:274)");
            }
            Object objO = composer.O();
            Composer.a aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = new Function0() { // from class: ck0.b1
                    public final Object invoke() {
                        return e1.t();
                    }
                };
                composer.I(objO);
            }
            Function0 function0 = (Function0) objO;
            Object objO2 = composer.O();
            if (objO2 == aVar.a()) {
                objO2 = new Function1() { // from class: ck0.c1
                    public final Object invoke(Object obj) {
                        return e1.u((List) obj);
                    }
                };
                composer.I(objO2);
            }
            Function1 function1 = (Function1) objO2;
            Object objO3 = composer.O();
            if (objO3 == aVar.a()) {
                objO3 = new Function1() { // from class: ck0.d1
                    public final Object invoke(Object obj) {
                        return e1.v((String) obj);
                    }
                };
                composer.I(objO3);
            }
            q.u(true, 3, function0, function1, (Function1) objO3, new AttachmentConfiguration(false, (AllowedFileTypes) null, 0L, 7, (DefaultConstructorMarker) null), new androidx.compose.ui.window.j(false, false, (androidx.compose.ui.window.s) null, false, false, (String) null, 39, (DefaultConstructorMarker) null), composer, 1600950, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t() {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(List list) {
        Intrinsics.checkNotNullParameter(list, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w(Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1269079190, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.ComposableSingletons$BottomSheetMenuKt.lambda$-1269079190.<anonymous> (BottomSheetMenu.kt:202)");
            }
            j3.a(g3.r(Modifier.a, pk0.a.e.a.c()), composer, 6);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x(Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-13862384, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.ComposableSingletons$BottomSheetMenuKt.lambda$-13862384.<anonymous> (BottomSheetMenu.kt:154)");
            }
            Modifier modifierR = g3.r(Modifier.a, pk0.a.e.a.c());
            u7 u7Var = u7.a;
            int i2 = u7.b;
            k7.d(pk0.k.k(u7Var, composer, i2).A(composer, 0), (String) null, modifierR, C0108v.b(((androidx.compose.ui.graphics.i0) composer.p(g1.n2.a())).z(), pk0.k.k(u7Var, composer, i2).A(composer, 0)), composer, 432, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y(Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1558132648, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.ComposableSingletons$BottomSheetMenuKt.lambda$-1558132648.<anonymous> (BottomSheetMenu.kt:183)");
            }
            j3.a(g3.r(Modifier.a, pk0.a.e.a.c()), composer, 6);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z(Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-439952135, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.ComposableSingletons$BottomSheetMenuKt.lambda$-439952135.<anonymous> (BottomSheetMenu.kt:176)");
            }
            Modifier modifierR = g3.r(Modifier.a, pk0.a.e.a.c());
            u7 u7Var = u7.a;
            int i2 = u7.b;
            k7.d(pk0.k.k(u7Var, composer, i2).g(composer, 0), (String) null, modifierR, C0108v.b(((androidx.compose.ui.graphics.i0) composer.p(g1.n2.a())).z(), pk0.k.k(u7Var, composer, i2).g(composer, 0)), composer, 432, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    public final Function2<Composer, Integer, Unit> k() {
        return g;
    }

    public final Function2<Composer, Integer, Unit> l() {
        return b;
    }

    public final Function2<Composer, Integer, Unit> m() {
        return e;
    }

    public final Function2<Composer, Integer, Unit> n() {
        return d;
    }

    public final Function2<Composer, Integer, Unit> o() {
        return c;
    }

    public final Function2<Composer, Integer, Unit> p() {
        return f;
    }
}
