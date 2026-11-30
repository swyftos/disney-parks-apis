package ak0;

import androidx.compose.foundation.layout.g3;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import g1.af;
import g1.k7;
import g1.u7;
import i2.C0108v;
import k1.q3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.i3;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPreChatEntry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreChatEntry.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/entry/ComposableSingletons$PreChatEntryKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,68:1\n70#2:69\n68#2,8:70\n77#2:108\n80#3,6:78\n87#3,3:93\n90#3,2:102\n94#3:107\n391#4,9:84\n400#4,3:104\n4360#5,6:96\n*S KotlinDebug\n*F\n+ 1 PreChatEntry.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/entry/ComposableSingletons$PreChatEntryKt\n*L\n30#1:69\n30#1:70,8\n30#1:108\n30#1:78,6\n30#1:93,3\n30#1:102,2\n30#1:107\n30#1:84,9\n30#1:104,3\n30#1:96,6\n*E\n"})
public final class w {
    public static final w a = new w();
    private static Function2<Composer, Integer, Unit> b = s1.v.c(-1885099283, false, new Function2() { // from class: ak0.t
        public final Object invoke(Object obj, Object obj2) {
            return w.g((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> c = s1.v.c(-898079352, false, new Function2() { // from class: ak0.u
        public final Object invoke(Object obj, Object obj2) {
            return w.h((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> d = s1.v.c(60317897, false, new Function2() { // from class: ak0.v
        public final Object invoke(Object obj, Object obj2) {
            return w.f((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(60317897, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.ComposableSingletons$PreChatEntryKt.lambda$60317897.<anonymous> (PreChatEntry.kt:64)");
            }
            f1.b(composer, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1885099283, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.ComposableSingletons$PreChatEntryKt.lambda$-1885099283.<anonymous> (PreChatEntry.kt:29)");
            }
            Modifier modifierR = androidx.compose.foundation.layout.o2.r(g3.d(Modifier.a, 0.0f, 1, (Object) null), pk0.a.c.a.a(), 0.0f, 0.0f, 0.0f, 14, (Object) null);
            u2.d0 d0VarI = androidx.compose.foundation.layout.p.i(y1.e.a.e(), false);
            int iHashCode = Long.hashCode(k1.g.b(composer, 0));
            k1.c0 c0VarI = composer.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer, modifierR);
            w2.g.a aVar = w2.g.y0;
            Function0 function0A = aVar.a();
            if (composer.E() == null) {
                k1.g.d();
            }
            composer.n();
            if (composer.C()) {
                composer.V(function0A);
            } else {
                composer.j();
            }
            Composer composerA = q3.a(composer);
            q3.b(composerA, d0VarI, aVar.e());
            q3.b(composerA, c0VarI, aVar.g());
            Function2 function2B = aVar.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar.f());
            androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.a;
            u7 u7Var = u7.a;
            int i2 = u7.b;
            k7.d(pk0.k.k(u7Var, composer, i2).C(composer, 0), (String) null, (Modifier) null, C0108v.b(pk0.k.j(u7Var, composer, i2).getCommon().getIconForeground(), pk0.k.k(u7Var, composer, i2).C(composer, 0)), composer, 48, 4);
            composer.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-898079352, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.ComposableSingletons$PreChatEntryKt.lambda$-898079352.<anonymous> (PreChatEntry.kt:47)");
            }
            Modifier modifierY = g3.y(Modifier.a, 0.0f, pk0.a.e.a.b(), 1, (Object) null);
            String strA = b3.h.a(kj0.h.X0, composer, 0);
            u7 u7Var = u7.a;
            int i2 = u7.b;
            af.g(strA, modifierY, pk0.k.j(u7Var, composer, i2).getChatFeed().getSentBubbleText(), (i3) null, 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, u7Var.e(composer, i2).c(), composer, 48, 0, 131064);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    public final Function2<Composer, Integer, Unit> d() {
        return b;
    }

    public final Function2<Composer, Integer, Unit> e() {
        return c;
    }
}
