package kj0;

import ak0.d0;
import androidx.compose.foundation.e1;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.z;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.c;
import d3.j;
import e0.l;
import e0.m;
import java.util.logging.Level;
import java.util.logging.Logger;
import k1.c0;
import k1.d3;
import k1.g;
import k1.k2;
import k1.q3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p000sk0.a;
import s1.v;
import y1.e;

/* JADX INFO: renamed from: yj0.l3, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a:\u0010\t\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u0002H\u0001¢\u0006\u0004\b\t\u0010\n\u001a1\u0010\r\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0018\u0010\f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000b\u0012\u0004\u0012\u00020\u00070\u0002H\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a:\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\u0010\"\u001c\u0010\u0015\u001a\n \u0012*\u0004\u0018\u00010\u00110\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lkj0/a;", "entry", "Lkotlin/Function1;", "Lsk0/a;", "Lkotlin/ParameterName;", "name", "mode", "", "navigateToPreChat", "i", "(Lkj0/a;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "Lkotlin/Function0;", "container", "f", "(Lkj0/a;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "m", "(Lkj0/a;Lkotlin/jvm/functions/Function1;)V", "Ljava/util/logging/Logger;", "kotlin.jvm.PlatformType", "a", "Ljava/util/logging/Logger;", "logger", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSyntheticEntryContainer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyntheticEntryContainer.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/SyntheticEntryContainerKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,105:1\n1282#2,6:106\n1282#2,6:112\n99#3,6:118\n106#3:154\n80#4,6:124\n87#4,3:139\n90#4,2:148\n94#4:153\n391#5,9:130\n400#5,3:150\n4360#6,6:142\n*S KotlinDebug\n*F\n+ 1 SyntheticEntryContainer.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/SyntheticEntryContainerKt\n*L\n38#1:106,6\n40#1:112,6\n50#1:118,6\n50#1:154\n50#1:124,6\n50#1:139,3\n50#1:148,2\n50#1:153\n50#1:130,9\n50#1:150,3\n50#1:142,6\n*E\n"})
public final class C0110l3 {
    private static final Logger a = Logger.getLogger("SyntheticEntryContainer");

    private static final void f(final a aVar, final Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i) {
        int i2;
        Composer composerD = composer.D(438222857);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerD.changed(aVar) : composerD.R(aVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.R(function3) ? 32 : 16;
        }
        if (composerD.g((i2 & 19) != 18, i2 & 1)) {
            if (d.P()) {
                d.Y(438222857, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.RenderEntryType (SyntheticEntryContainer.kt:63)");
            }
            if (aVar instanceof a.c) {
                composerD.v(225376711);
                function3.invoke(p1.a.f(), composerD, Integer.valueOf((i2 & 112) | 6));
                composerD.t();
            } else if (aVar instanceof a.b) {
                composerD.v(225380130);
                function3.invoke(v.e(-1916514941, true, new Function2() { // from class: yj0.j3
                    public final Object invoke(Object obj, Object obj2) {
                        return C0110l3.g(aVar, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerD, 54), composerD, Integer.valueOf((i2 & 112) | 6));
                composerD.t();
            } else {
                composerD.v(-1603075416);
                composerD.t();
                a.log(Level.INFO, "Can not render incompatible entry of type: " + aVar.getContentType());
            }
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: yj0.k3
                public final Object invoke(Object obj, Object obj2) {
                    return C0110l3.h(aVar, function3, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(a aVar, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (d.P()) {
                d.Y(-1916514941, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.RenderEntryType.<anonymous> (SyntheticEntryContainer.kt:70)");
            }
            d0.e(((a.b) aVar).getTimestamp(), false, null, null, composer, 0, 14);
            if (d.P()) {
                d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(a aVar, Function3 function3, int i, Composer composer, int i2) {
        f(aVar, function3, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void i(final a aVar, final Function1<? super a, Unit> function1, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(aVar, "entry");
        Intrinsics.checkNotNullParameter(function1, "navigateToPreChat");
        Composer composerD = composer.D(-1433121890);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerD.changed(aVar) : composerD.R(aVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.R(function1) ? 32 : 16;
        }
        if (composerD.g((i2 & 19) != 18, i2 & 1)) {
            if (d.P()) {
                d.Y(-1433121890, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.SyntheticEntryContainer (SyntheticEntryContainer.kt:30)");
            }
            f(aVar, v.e(483931871, true, new Function3() { // from class: yj0.g3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return C0110l3.j(aVar, function1, (Function2) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerD, 54), composerD, (i2 & 14) | 48);
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: yj0.h3
                public final Object invoke(Object obj, Object obj2) {
                    return C0110l3.l(aVar, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(final a aVar, final Function1 function1, Function2 function2, Composer composer, int i) {
        int i2;
        Modifier modifierP;
        Intrinsics.checkNotNullParameter(function2, "content");
        if ((i & 6) == 0) {
            i2 = i | (composer.R(function2) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (composer.g((i2 & 19) != 18, i2 & 1)) {
            if (d.P()) {
                d.Y(483931871, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.SyntheticEntryContainer.<anonymous> (SyntheticEntryContainer.kt:32)");
            }
            if (aVar instanceof a.c) {
                composer.v(-1390707371);
                Modifier.a aVar2 = Modifier.a;
                Object objO = composer.O();
                Composer.a aVar3 = Composer.a;
                if (objO == aVar3.a()) {
                    objO = l.a();
                    composer.I(objO);
                }
                m mVar = (m) objO;
                boolean zR = composer.R(aVar) | composer.changed(function1);
                Object objO2 = composer.O();
                if (zR || objO2 == aVar3.a()) {
                    objO2 = new Function0() { // from class: yj0.i3
                        public final Object invoke() {
                            return C0110l3.k(aVar, function1);
                        }
                    };
                    composer.I(objO2);
                }
                modifierP = o2.p(g3.h(z.f(aVar2, mVar, (e1) null, false, (String) null, (j) null, (Function0) objO2, 28, (Object) null), 0.0f, 1, (Object) null), 0.0f, pk0.a.c.a.f(), 1, (Object) null);
                composer.t();
            } else {
                composer.v(-1390345880);
                composer.t();
                modifierP = o2.p(g3.h(Modifier.a, 0.0f, 1, (Object) null), 0.0f, pk0.a.c.a.f(), 1, (Object) null);
            }
            i iVar = i.a;
            float f = pk0.a.c.a.f();
            e.a aVar4 = e.a;
            u2.d0 d0VarB = b3.b(iVar.s(f, aVar4.g()), aVar4.a(), composer, 54);
            int iHashCode = Long.hashCode(g.b(composer, 0));
            c0 c0VarI = composer.i();
            Modifier modifierE = c.e(composer, modifierP);
            w2.g.a aVar5 = w2.g.y0;
            Function0 function0A = aVar5.a();
            if (composer.E() == null) {
                g.d();
            }
            composer.n();
            if (composer.C()) {
                composer.V(function0A);
            } else {
                composer.j();
            }
            Composer composerA = q3.a(composer);
            q3.b(composerA, d0VarB, aVar5.e());
            q3.b(composerA, c0VarI, aVar5.g());
            Function2 function2B = aVar5.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar5.f());
            f3 f3Var = f3.a;
            function2.invoke(composer, Integer.valueOf(i2 & 14));
            composer.l();
            if (d.P()) {
                d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(a aVar, Function1 function1) {
        m(aVar, function1);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(a aVar, Function1 function1, int i, Composer composer, int i2) {
        i(aVar, function1, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void m(a aVar, Function1<? super a, Unit> function1) {
        if (aVar instanceof a.c) {
            function1.invoke(a.SubmissionReceipt);
        }
    }
}
