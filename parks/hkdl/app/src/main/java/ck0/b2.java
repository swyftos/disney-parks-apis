package ck0;

import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.AllowedFileTypes;
import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.AttachmentConfiguration;
import g1.af;
import g1.u7;
import g3.z2;
import java.util.List;
import k1.q3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.i3;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChatFeedInputBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChatFeedInputBar.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/input/ComposableSingletons$ChatFeedInputBarKt\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,397:1\n99#2:398\n96#2,9:399\n106#2:438\n80#3,6:408\n87#3,3:423\n90#3,2:432\n94#3:437\n80#3,6:450\n87#3,3:465\n90#3,2:474\n94#3:497\n80#3,6:510\n87#3,3:525\n90#3,2:534\n94#3:557\n80#3,6:570\n87#3,3:585\n90#3,2:594\n94#3:617\n80#3,6:630\n87#3,3:645\n90#3,2:654\n94#3:677\n80#3,6:690\n87#3,3:705\n90#3,2:714\n94#3:737\n80#3,6:750\n87#3,3:765\n90#3,2:774\n94#3:779\n391#4,9:414\n400#4,3:434\n391#4,9:456\n400#4:476\n401#4,2:495\n391#4,9:516\n400#4:536\n401#4,2:555\n391#4,9:576\n400#4:596\n401#4,2:615\n391#4,9:636\n400#4:656\n401#4,2:675\n391#4,9:696\n400#4:716\n401#4,2:735\n391#4,9:756\n400#4,3:776\n4360#5,6:426\n4360#5,6:468\n4360#5,6:528\n4360#5,6:588\n4360#5,6:648\n4360#5,6:708\n4360#5,6:768\n87#6:439\n83#6,10:440\n94#6:498\n87#6:499\n83#6,10:500\n94#6:558\n87#6:559\n83#6,10:560\n94#6:618\n87#6:619\n83#6,10:620\n94#6:678\n87#6:679\n83#6,10:680\n94#6:738\n87#6:739\n83#6,10:740\n94#6:780\n1282#7,6:477\n1282#7,6:483\n1282#7,6:489\n1282#7,6:537\n1282#7,6:543\n1282#7,6:549\n1282#7,6:597\n1282#7,6:603\n1282#7,6:609\n1282#7,6:657\n1282#7,6:663\n1282#7,6:669\n1282#7,6:717\n1282#7,6:723\n1282#7,6:729\n*S KotlinDebug\n*F\n+ 1 ChatFeedInputBar.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/input/ComposableSingletons$ChatFeedInputBarKt\n*L\n105#1:398\n105#1:399,9\n105#1:438\n105#1:408,6\n105#1:423,3\n105#1:432,2\n105#1:437\n302#1:450,6\n302#1:465,3\n302#1:474,2\n302#1:497\n320#1:510,6\n320#1:525,3\n320#1:534,2\n320#1:557\n338#1:570,6\n338#1:585,3\n338#1:594,2\n338#1:617\n356#1:630,6\n356#1:645,3\n356#1:654,2\n356#1:677\n374#1:690,6\n374#1:705,3\n374#1:714,2\n374#1:737\n392#1:750,6\n392#1:765,3\n392#1:774,2\n392#1:779\n105#1:414,9\n105#1:434,3\n302#1:456,9\n302#1:476\n302#1:495,2\n320#1:516,9\n320#1:536\n320#1:555,2\n338#1:576,9\n338#1:596\n338#1:615,2\n356#1:636,9\n356#1:656\n356#1:675,2\n374#1:696,9\n374#1:716\n374#1:735,2\n392#1:756,9\n392#1:776,3\n105#1:426,6\n302#1:468,6\n320#1:528,6\n338#1:588,6\n356#1:648,6\n374#1:708,6\n392#1:768,6\n302#1:439\n302#1:440,10\n302#1:498\n320#1:499\n320#1:500,10\n320#1:558\n338#1:559\n338#1:560,10\n338#1:618\n356#1:619\n356#1:620,10\n356#1:678\n374#1:679\n374#1:680,10\n374#1:738\n392#1:739\n392#1:740,10\n392#1:780\n306#1:477,6\n307#1:483,6\n309#1:489,6\n324#1:537,6\n325#1:543,6\n327#1:549,6\n342#1:597,6\n343#1:603,6\n345#1:609,6\n360#1:657,6\n361#1:663,6\n363#1:669,6\n378#1:717,6\n379#1:723,6\n381#1:729,6\n*E\n"})
public final class b2 {
    public static final b2 a = new b2();
    private static Function2<Composer, Integer, Unit> b = s1.v.c(-700431932, false, new Function2() { // from class: ck0.f1
        public final Object invoke(Object obj, Object obj2) {
            return b2.S((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> c = s1.v.c(-1947812899, false, new Function2() { // from class: ck0.q1
        public final Object invoke(Object obj, Object obj2) {
            return b2.J((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> d = s1.v.c(-1794343280, false, new Function2() { // from class: ck0.t1
        public final Object invoke(Object obj, Object obj2) {
            return b2.F((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> e = s1.v.c(-418229269, false, new Function2() { // from class: ck0.u1
        public final Object invoke(Object obj, Object obj2) {
            return b2.O((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> f = s1.v.c(2141188137, false, new Function2() { // from class: ck0.v1
        public final Object invoke(Object obj, Object obj2) {
            return b2.x((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> g = s1.v.c(-1500283959, false, new Function2() { // from class: ck0.w1
        public final Object invoke(Object obj, Object obj2) {
            return b2.B((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> h = s1.v.c(-204336118, false, new Function2() { // from class: ck0.x1
        public final Object invoke(Object obj, Object obj2) {
            return b2.N((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A() {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1500283959, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.ComposableSingletons$ChatFeedInputBarKt.lambda$-1500283959.<anonymous> (ChatFeedInputBar.kt:373)");
            }
            Modifier.a aVar = Modifier.a;
            u2.d0 d0VarA = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composer, 0);
            int iHashCode = Long.hashCode(k1.g.b(composer, 0));
            k1.c0 c0VarI = composer.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer, aVar);
            w2.g.a aVar2 = w2.g.y0;
            Function0 function0A = aVar2.a();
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
            q3.b(composerA, d0VarA, aVar2.e());
            q3.b(composerA, c0VarI, aVar2.g());
            Function2 function2B = aVar2.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar2.f());
            androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
            com.salesforce.android.smi.ui.internal.screens.chatfeed.y.a aVar3 = com.salesforce.android.smi.ui.internal.screens.chatfeed.y.a.ChatFeed;
            AttachmentConfiguration attachmentConfiguration = new AttachmentConfiguration(true, (AllowedFileTypes) null, 0L, 6, (DefaultConstructorMarker) null);
            Object objO = composer.O();
            Composer.a aVar4 = Composer.a;
            if (objO == aVar4.a()) {
                objO = new Function2() { // from class: ck0.y1
                    public final Object invoke(Object obj, Object obj2) {
                        return b2.C((String) obj, (List) obj2);
                    }
                };
                composer.I(objO);
            }
            Function2 function2 = (Function2) objO;
            Object objO2 = composer.O();
            if (objO2 == aVar4.a()) {
                objO2 = new Function0() { // from class: ck0.z1
                    public final Object invoke() {
                        return b2.D();
                    }
                };
                composer.I(objO2);
            }
            Function0 function0 = (Function0) objO2;
            Object objO3 = composer.O();
            if (objO3 == aVar4.a()) {
                objO3 = new Function0() { // from class: ck0.a2
                    public final Object invoke() {
                        return b2.E();
                    }
                };
                composer.I(objO3);
            }
            t0.V(aVar3, attachmentConfiguration, function2, function0, false, (Function0) objO3, null, null, null, null, null, composer, 224646, 0, 1984);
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
    public static final Unit C(String str, List list) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(list, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D() {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E() {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F(Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1794343280, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.ComposableSingletons$ChatFeedInputBarKt.lambda$-1794343280.<anonymous> (ChatFeedInputBar.kt:319)");
            }
            Modifier.a aVar = Modifier.a;
            u2.d0 d0VarA = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composer, 0);
            int iHashCode = Long.hashCode(k1.g.b(composer, 0));
            k1.c0 c0VarI = composer.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer, aVar);
            w2.g.a aVar2 = w2.g.y0;
            Function0 function0A = aVar2.a();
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
            q3.b(composerA, d0VarA, aVar2.e());
            q3.b(composerA, c0VarI, aVar2.g());
            Function2 function2B = aVar2.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar2.f());
            androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
            com.salesforce.android.smi.ui.internal.screens.chatfeed.y.a aVar3 = com.salesforce.android.smi.ui.internal.screens.chatfeed.y.a.ChatFeed;
            AttachmentConfiguration attachmentConfiguration = new AttachmentConfiguration(false, (AllowedFileTypes) null, 0L, 6, (DefaultConstructorMarker) null);
            Object objO = composer.O();
            Composer.a aVar4 = Composer.a;
            if (objO == aVar4.a()) {
                objO = new Function2() { // from class: ck0.j1
                    public final Object invoke(Object obj, Object obj2) {
                        return b2.G((String) obj, (List) obj2);
                    }
                };
                composer.I(objO);
            }
            Function2 function2 = (Function2) objO;
            Object objO2 = composer.O();
            if (objO2 == aVar4.a()) {
                objO2 = new Function0() { // from class: ck0.k1
                    public final Object invoke() {
                        return b2.H();
                    }
                };
                composer.I(objO2);
            }
            Function0 function0 = (Function0) objO2;
            Object objO3 = composer.O();
            if (objO3 == aVar4.a()) {
                objO3 = new Function0() { // from class: ck0.l1
                    public final Object invoke() {
                        return b2.I();
                    }
                };
                composer.I(objO3);
            }
            t0.V(aVar3, attachmentConfiguration, function2, function0, false, (Function0) objO3, null, null, null, null, null, composer, 224646, 0, 1984);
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
    public static final Unit G(String str, List list) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(list, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit H() {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit I() {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit J(Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1947812899, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.ComposableSingletons$ChatFeedInputBarKt.lambda$-1947812899.<anonymous> (ChatFeedInputBar.kt:301)");
            }
            Modifier.a aVar = Modifier.a;
            u2.d0 d0VarA = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composer, 0);
            int iHashCode = Long.hashCode(k1.g.b(composer, 0));
            k1.c0 c0VarI = composer.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer, aVar);
            w2.g.a aVar2 = w2.g.y0;
            Function0 function0A = aVar2.a();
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
            q3.b(composerA, d0VarA, aVar2.e());
            q3.b(composerA, c0VarI, aVar2.g());
            Function2 function2B = aVar2.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar2.f());
            androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
            com.salesforce.android.smi.ui.internal.screens.chatfeed.y.a aVar3 = com.salesforce.android.smi.ui.internal.screens.chatfeed.y.a.ChatFeed;
            AttachmentConfiguration attachmentConfiguration = new AttachmentConfiguration(true, (AllowedFileTypes) null, 0L, 6, (DefaultConstructorMarker) null);
            Object objO = composer.O();
            Composer.a aVar4 = Composer.a;
            if (objO == aVar4.a()) {
                objO = new Function2() { // from class: ck0.m1
                    public final Object invoke(Object obj, Object obj2) {
                        return b2.K((String) obj, (List) obj2);
                    }
                };
                composer.I(objO);
            }
            Function2 function2 = (Function2) objO;
            Object objO2 = composer.O();
            if (objO2 == aVar4.a()) {
                objO2 = new Function0() { // from class: ck0.n1
                    public final Object invoke() {
                        return b2.L();
                    }
                };
                composer.I(objO2);
            }
            Function0 function0 = (Function0) objO2;
            Object objO3 = composer.O();
            if (objO3 == aVar4.a()) {
                objO3 = new Function0() { // from class: ck0.o1
                    public final Object invoke() {
                        return b2.M();
                    }
                };
                composer.I(objO3);
            }
            t0.V(aVar3, attachmentConfiguration, function2, function0, false, (Function0) objO3, null, null, null, null, null, composer, 224646, 0, 1984);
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
    public static final Unit K(String str, List list) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(list, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit L() {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit M() {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit N(Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-204336118, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.ComposableSingletons$ChatFeedInputBarKt.lambda$-204336118.<anonymous> (ChatFeedInputBar.kt:391)");
            }
            Modifier.a aVar = Modifier.a;
            u2.d0 d0VarA = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composer, 0);
            int iHashCode = Long.hashCode(k1.g.b(composer, 0));
            k1.c0 c0VarI = composer.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer, aVar);
            w2.g.a aVar2 = w2.g.y0;
            Function0 function0A = aVar2.a();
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
            q3.b(composerA, d0VarA, aVar2.e());
            q3.b(composerA, c0VarI, aVar2.g());
            Function2 function2B = aVar2.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar2.f());
            androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
            t0.b0(new AttachmentConfiguration(true, (AllowedFileTypes) null, 0L, 6, (DefaultConstructorMarker) null), composer, 0);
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
    public static final Unit O(Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-418229269, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.ComposableSingletons$ChatFeedInputBarKt.lambda$-418229269.<anonymous> (ChatFeedInputBar.kt:337)");
            }
            Modifier.a aVar = Modifier.a;
            u2.d0 d0VarA = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composer, 0);
            int iHashCode = Long.hashCode(k1.g.b(composer, 0));
            k1.c0 c0VarI = composer.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer, aVar);
            w2.g.a aVar2 = w2.g.y0;
            Function0 function0A = aVar2.a();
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
            q3.b(composerA, d0VarA, aVar2.e());
            q3.b(composerA, c0VarI, aVar2.g());
            Function2 function2B = aVar2.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar2.f());
            androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
            com.salesforce.android.smi.ui.internal.screens.chatfeed.y.a aVar3 = com.salesforce.android.smi.ui.internal.screens.chatfeed.y.a.MidSessionPreChatRequired;
            AttachmentConfiguration attachmentConfiguration = new AttachmentConfiguration(true, (AllowedFileTypes) null, 0L, 6, (DefaultConstructorMarker) null);
            Object objO = composer.O();
            Composer.a aVar4 = Composer.a;
            if (objO == aVar4.a()) {
                objO = new Function2() { // from class: ck0.p1
                    public final Object invoke(Object obj, Object obj2) {
                        return b2.P((String) obj, (List) obj2);
                    }
                };
                composer.I(objO);
            }
            Function2 function2 = (Function2) objO;
            Object objO2 = composer.O();
            if (objO2 == aVar4.a()) {
                objO2 = new Function0() { // from class: ck0.r1
                    public final Object invoke() {
                        return b2.Q();
                    }
                };
                composer.I(objO2);
            }
            Function0 function0 = (Function0) objO2;
            Object objO3 = composer.O();
            if (objO3 == aVar4.a()) {
                objO3 = new Function0() { // from class: ck0.s1
                    public final Object invoke() {
                        return b2.R();
                    }
                };
                composer.I(objO3);
            }
            t0.V(aVar3, attachmentConfiguration, function2, function0, false, (Function0) objO3, null, null, null, null, null, composer, 224646, 0, 1984);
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
    public static final Unit P(String str, List list) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(list, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Q() {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit R() {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit S(Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-700431932, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.ComposableSingletons$ChatFeedInputBarKt.lambda$-700431932.<anonymous> (ChatFeedInputBar.kt:104)");
            }
            Modifier.a aVar = Modifier.a;
            u7 u7Var = u7.a;
            int i2 = u7.b;
            Modifier modifierN = androidx.compose.foundation.layout.o2.n(androidx.compose.foundation.h.d(aVar, pk0.k.j(u7Var, composer, i2).getChatFeed().getClosedConversationBackground(), (androidx.compose.ui.graphics.x1) null, 2, (Object) null), pk0.a.c.a.b());
            u2.d0 d0VarB = b3.b(androidx.compose.foundation.layout.i.a.j(), y1.e.a.l(), composer, 0);
            int iHashCode = Long.hashCode(k1.g.b(composer, 0));
            k1.c0 c0VarI = composer.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer, modifierN);
            w2.g.a aVar2 = w2.g.y0;
            Function0 function0A = aVar2.a();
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
            q3.b(composerA, d0VarB, aVar2.e());
            q3.b(composerA, c0VarI, aVar2.g());
            Function2 function2B = aVar2.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar2.f());
            f3 f3Var = f3.a;
            af.g(b3.h.a(kj0.h.p, composer, 0), g3.h(aVar, 0.0f, 1, (Object) null), pk0.k.j(u7Var, composer, i2).getChatFeed().getClosedConversationText(), (i3) null, 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, r3.j.h(r3.j.b.a()), 0L, 0, false, 0, 0, (Function1) null, (z2) null, composer, 48, 0, 261112);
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
    public static final Unit x(Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(2141188137, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.input.ComposableSingletons$ChatFeedInputBarKt.lambda$2141188137.<anonymous> (ChatFeedInputBar.kt:355)");
            }
            Modifier.a aVar = Modifier.a;
            u2.d0 d0VarA = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composer, 0);
            int iHashCode = Long.hashCode(k1.g.b(composer, 0));
            k1.c0 c0VarI = composer.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer, aVar);
            w2.g.a aVar2 = w2.g.y0;
            Function0 function0A = aVar2.a();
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
            q3.b(composerA, d0VarA, aVar2.e());
            q3.b(composerA, c0VarI, aVar2.g());
            Function2 function2B = aVar2.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar2.f());
            androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
            com.salesforce.android.smi.ui.internal.screens.chatfeed.y.a aVar3 = com.salesforce.android.smi.ui.internal.screens.chatfeed.y.a.Closed;
            AttachmentConfiguration attachmentConfiguration = new AttachmentConfiguration(false, (AllowedFileTypes) null, 0L, 6, (DefaultConstructorMarker) null);
            Object objO = composer.O();
            Composer.a aVar4 = Composer.a;
            if (objO == aVar4.a()) {
                objO = new Function2() { // from class: ck0.g1
                    public final Object invoke(Object obj, Object obj2) {
                        return b2.y((String) obj, (List) obj2);
                    }
                };
                composer.I(objO);
            }
            Function2 function2 = (Function2) objO;
            Object objO2 = composer.O();
            if (objO2 == aVar4.a()) {
                objO2 = new Function0() { // from class: ck0.h1
                    public final Object invoke() {
                        return b2.z();
                    }
                };
                composer.I(objO2);
            }
            Function0 function0 = (Function0) objO2;
            Object objO3 = composer.O();
            if (objO3 == aVar4.a()) {
                objO3 = new Function0() { // from class: ck0.i1
                    public final Object invoke() {
                        return b2.A();
                    }
                };
                composer.I(objO3);
            }
            t0.V(aVar3, attachmentConfiguration, function2, function0, false, (Function0) objO3, null, null, null, null, null, composer, 224646, 0, 1984);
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
    public static final Unit y(String str, List list) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(list, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z() {
        return Unit.INSTANCE;
    }

    public final Function2<Composer, Integer, Unit> w() {
        return b;
    }
}
