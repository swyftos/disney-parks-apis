package k1;

import android.view.View;
import androidx.compose.animation.f;
import androidx.compose.animation.h;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.p;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.c;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.window.a;
import androidx.compose.ui.window.j;
import androidx.compose.ui.window.s;
import com.twobigears.audio360.AudioEngine;
import g1.u7;
import i2.f0;
import i2.q;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import pk0.k;
import s1.v;
import u2.d0;
import w2.g;
import y1.e;
import z.h0;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u001aT\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0001\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0002\b\t2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\r\u0010\u000e\u001aj\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042-\u0010\n\u001a)\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00050\u0007H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a3\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0019²\u0006\u000e\u0010\u0018\u001a\u00020\u000b8\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "title", "Lkotlin/Function0;", "", "onClose", "Lkotlin/Function1;", "Lnj0/q0;", "Lkotlin/ExtensionFunctionType;", "content", "", "initialImmersiveMode", "r", "(Landroidx/compose/ui/Modifier;ILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;ZLandroidx/compose/runtime/Composer;II)V", "", "onClick", "Lkotlin/ParameterName;", "name", "showSnackBar", "o", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "E", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "immersiveMode", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nImmersibleScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImmersibleScreen.kt\ncom/salesforce/android/smi/ui/internal/common/component/ImmersibleScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 9 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,155:1\n1282#2,6:156\n1282#2,6:165\n1282#2,6:171\n1282#2,6:177\n1282#2,6:183\n1282#2,6:189\n85#3:162\n117#3,2:163\n87#4,6:195\n94#4:231\n80#5,6:201\n87#5,3:216\n90#5,2:225\n94#5:230\n80#5,6:243\n87#5,3:258\n90#5,2:267\n94#5:272\n391#6,9:207\n400#6,3:227\n391#6,9:249\n400#6,3:269\n4360#7,6:219\n4360#7,6:261\n75#8:232\n70#9:233\n67#9,9:234\n77#9:273\n*S KotlinDebug\n*F\n+ 1 ImmersibleScreen.kt\ncom/salesforce/android/smi/ui/internal/common/component/ImmersibleScreenKt\n*L\n46#1:156,6\n53#1:165,6\n56#1:171,6\n67#1:177,6\n70#1:183,6\n71#1:189,6\n46#1:162\n46#1:163,2\n90#1:195,6\n90#1:231\n90#1:201,6\n90#1:216,3\n90#1:225,2\n90#1:230\n119#1:243,6\n119#1:258,3\n119#1:267,2\n119#1:272\n90#1:207,9\n90#1:227,3\n119#1:249,9\n119#1:269,3\n90#1:219,6\n119#1:261,6\n117#1:232\n119#1:233\n119#1:234,9\n119#1:273\n*E\n"})
public final class p0 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(Function3 function3, final o1 o1Var, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (d.P()) {
                d.Y(-1261507246, i, -1, "com.salesforce.android.smi.ui.internal.common.component.ImmersibleScreen.<anonymous>.<anonymous> (ImmersibleScreen.kt:67)");
            }
            boolean zS = s(o1Var);
            boolean zChanged = composer.changed(o1Var);
            Object objO = composer.O();
            if (zChanged || objO == Composer.a.a()) {
                objO = new Function0() { // from class: nj0.m0
                    public final Object invoke() {
                        return p0.B(o1Var);
                    }
                };
                composer.I(objO);
            }
            Function0 function0 = (Function0) objO;
            Object objO2 = composer.O();
            if (objO2 == Composer.a.a()) {
                objO2 = new Function1() { // from class: nj0.n0
                    public final Object invoke(Object obj) {
                        return p0.C((String) obj);
                    }
                };
                composer.I(objO2);
            }
            function3.invoke(new ImmersibleScreenScope(zS, function0, (Function1) objO2), composer, 0);
            if (d.P()) {
                d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(o1 o1Var) {
        t(o1Var, !s(o1Var));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D(Modifier modifier, int i, Function0 function0, Function3 function3, boolean z, int i2, int i3, Composer composer, int i4) {
        r(modifier, i, function0, function3, z, composer, k2.a(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    private static final void E(final Modifier modifier, final Function0<Unit> function0, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i) {
        int i2;
        Composer composerD = composer.D(-872816543);
        if ((i & 6) == 0) {
            i2 = (composerD.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.R(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerD.R(function2) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if (composerD.g((i2 & 147) != 146, i2 & 1)) {
            if (d.P()) {
                d.Y(-872816543, i2, -1, "com.salesforce.android.smi.ui.internal.common.component.ImmersiveDialog (ImmersibleScreen.kt:107)");
            }
            a.a(function0, new j(false, false, (s) null, false, false, (String) null, 39, (DefaultConstructorMarker) null), v.e(1472778218, true, new Function2() { // from class: nj0.c0
                public final Object invoke(Object obj, Object obj2) {
                    return p0.F(modifier, function0, function2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerD, 54), composerD, ((i2 >> 3) & 14) | 432, 0);
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: nj0.d0
                public final Object invoke(Object obj, Object obj2) {
                    return p0.G(modifier, function0, function2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F(Modifier modifier, Function0 function0, Function2 function2, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (d.P()) {
                d.Y(1472778218, i, -1, "com.salesforce.android.smi.ui.internal.common.component.ImmersiveDialog.<anonymous> (ImmersibleScreen.kt:116)");
            }
            f0.c((View) composer.p(AndroidCompositionLocals_androidKt.k()), 0.0f, 1, null);
            Modifier modifierM = q.m(g3.f(modifier, 0.0f, 1, (Object) null), function0);
            d0 d0VarI = p.i(e.a.o(), false);
            int iHashCode = Long.hashCode(g.b(composer, 0));
            c0 c0VarI = composer.i();
            Modifier modifierE = c.e(composer, modifierM);
            g.a aVar = g.y0;
            Function0 function0A = aVar.a();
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
            q3.b(composerA, d0VarI, aVar.e());
            q3.b(composerA, c0VarI, aVar.g());
            Function2 function2B = aVar.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar.f());
            androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.a;
            function2.invoke(composer, 0);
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
    public static final Unit G(Modifier modifier, Function0 function0, Function2 function2, int i, Composer composer, int i2) {
        E(modifier, function0, function2, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void o(final Modifier modifier, final String str, final Function0<Unit> function0, final Function0<Unit> function1, final Function3<? super Function1<? super String, Unit>, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i) {
        int i2;
        Function0<Unit> function2;
        Composer composerD = composer.D(923719841);
        if ((i & 6) == 0) {
            i2 = (composerD.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerD.R(function0) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            function2 = function1;
            i2 |= composerD.R(function2) ? 2048 : 1024;
        } else {
            function2 = function1;
        }
        if ((i & 24576) == 0) {
            i2 |= composerD.R(function3) ? 16384 : 8192;
        }
        if (composerD.g((i2 & 9363) != 9362, i2 & 1)) {
            if (d.P()) {
                d.Y(923719841, i2, -1, "com.salesforce.android.smi.ui.internal.common.component.DefaultScreen (ImmersibleScreen.kt:83)");
            }
            m2.x(str, function2, k.k(u7.a, composerD, u7.b).k(composerD, 0), null, 0L, v.e(1599819250, true, new Function3() { // from class: nj0.e0
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return p0.p(modifier, function0, function3, (Function1) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerD, 54), composerD, ((i2 >> 3) & 14) | 196608 | ((i2 >> 6) & 112), 24);
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: nj0.f0
                public final Object invoke(Object obj, Object obj2) {
                    return p0.q(modifier, str, function0, function1, function3, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(Modifier modifier, Function0 function0, Function3 function3, Function1 function1, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(function1, "showSnackBar");
        if ((i & 6) == 0) {
            i |= composer.R(function1) ? 4 : 2;
        }
        if (composer.g((i & 19) != 18, i & 1)) {
            if (d.P()) {
                d.Y(1599819250, i, -1, "com.salesforce.android.smi.ui.internal.common.component.DefaultScreen.<anonymous> (ImmersibleScreen.kt:89)");
            }
            Modifier modifierF = g3.f(q.m(modifier, function0), 0.0f, 1, (Object) null);
            d0 d0VarA = b0.a(i.a.d(), e.a.g(), composer, 54);
            int iHashCode = Long.hashCode(g.b(composer, 0));
            c0 c0VarI = composer.i();
            Modifier modifierE = c.e(composer, modifierF);
            g.a aVar = g.y0;
            Function0 function0A = aVar.a();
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
            q3.b(composerA, d0VarA, aVar.e());
            q3.b(composerA, c0VarI, aVar.g());
            Function2 function2B = aVar.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar.f());
            androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
            function3.invoke(function1, composer, Integer.valueOf(i & 14));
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
    public static final Unit q(Modifier modifier, String str, Function0 function0, Function0 function1, Function3 function3, int i, Composer composer, int i2) {
        o(modifier, str, function0, function1, function3, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0091  */
    /* JADX WARN: Code duplicated, block: B:49:0x0093  */
    /* JADX WARN: Code duplicated, block: B:52:0x009c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x009e  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:60:0x00af  */
    /* JADX WARN: Code duplicated, block: B:63:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:68:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:71:0x0137  */
    /* JADX WARN: Code duplicated, block: B:73:0x013d  */
    /* JADX WARN: Code duplicated, block: B:76:0x0148  */
    /* JADX WARN: Code duplicated, block: B:78:? A[RETURN, SYNTHETIC] */
    public static final void r(Modifier modifier, final int i, final Function0<Unit> function0, Function3<? super ImmersibleScreenScope, ? super Composer, ? super Integer, Unit> function3, boolean z, Composer composer, final int i2, final int i3) {
        Modifier modifier2;
        int i4;
        boolean z2;
        boolean z3;
        final Modifier modifier3;
        final boolean z4;
        d3 d3VarF;
        boolean z5;
        boolean z6;
        Object objO;
        final Function3<? super ImmersibleScreenScope, ? super Composer, ? super Integer, Unit> function4 = function3;
        Intrinsics.checkNotNullParameter(function0, "onClose");
        Intrinsics.checkNotNullParameter(function4, "content");
        Composer composerD = composer.D(-974563635);
        int i5 = i3 & 1;
        if (i5 != 0) {
            i4 = i2 | 6;
            modifier2 = modifier;
        } else if ((i2 & 6) == 0) {
            modifier2 = modifier;
            i4 = (composerD.changed(modifier2) ? 4 : 2) | i2;
        } else {
            modifier2 = modifier;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= composerD.z(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= composerD.R(function0) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= composerD.R(function4) ? 2048 : 1024;
        }
        int i6 = i3 & 16;
        if (i6 == 0) {
            if ((i2 & 24576) == 0) {
                z2 = z;
                i4 |= composerD.w(z2) ? 16384 : 8192;
            }
            if ((i4 & 9363) != 9362) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerD.g(z3, i4 & 1)) {
                if (i5 != 0) {
                    modifier3 = Modifier.a;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    z5 = false;
                } else {
                    z5 = z2;
                }
                if (d.P()) {
                    d.Y(-974563635, i4, -1, "com.salesforce.android.smi.ui.internal.common.component.ImmersibleScreen (ImmersibleScreen.kt:44)");
                }
                z6 = (57344 & i4) == 16384;
                objO = composerD.O();
                if (z6 || objO == Composer.a.a()) {
                    objO = androidx.compose.runtime.d0.i(Boolean.valueOf(z5), (l3) null, 2, (Object) null);
                    composerD.I(objO);
                }
                final o1 o1Var = (o1) objO;
                boolean z7 = !s(o1Var);
                h hVarO = f.o((h0) null, 0.0f, 3, (Object) null);
                androidx.compose.animation.j jVarQ = f.q((h0) null, 0.0f, 3, (Object) null);
                Function3 function5 = new Function3() { // from class: nj0.b0
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return p0.u(modifier3, i, o1Var, function0, function4, (y.e) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                };
                function4 = function4;
                y.d.g(z7, (Modifier) null, hVarO, jVarQ, (String) null, v.e(-488825947, true, function5, composerD, 54), composerD, 200064, 18);
                y.d.g(s(o1Var), (Modifier) null, f.o((h0) null, 0.0f, 3, (Object) null), f.q((h0) null, 0.0f, 3, (Object) null), (String) null, v.e(913700700, true, new Function3() { // from class: nj0.g0
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return p0.y(modifier3, o1Var, function4, (y.e) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerD, 54), composerD, 200064, 18);
                if (d.P()) {
                    d.X();
                }
                z4 = z5;
            } else {
                composerD.r();
                modifier3 = modifier2;
                z4 = z2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: nj0.h0
                    public final Object invoke(Object obj, Object obj2) {
                        return p0.D(modifier3, i, function0, function4, z4, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 24576;
        z2 = z;
        if ((i4 & 9363) != 9362) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (composerD.g(z3, i4 & 1)) {
            if (i5 != 0) {
                modifier3 = Modifier.a;
            } else {
                modifier3 = modifier2;
            }
            if (i6 != 0) {
                z5 = false;
            } else {
                z5 = z2;
            }
            if (d.P()) {
                d.Y(-974563635, i4, -1, "com.salesforce.android.smi.ui.internal.common.component.ImmersibleScreen (ImmersibleScreen.kt:44)");
            }
            if ((57344 & i4) == 16384) {
            }
            objO = composerD.O();
            if (z6) {
                objO = androidx.compose.runtime.d0.i(Boolean.valueOf(z5), (l3) null, 2, (Object) null);
                composerD.I(objO);
            } else {
                objO = androidx.compose.runtime.d0.i(Boolean.valueOf(z5), (l3) null, 2, (Object) null);
                composerD.I(objO);
            }
            final o1 o1Var2 = (o1) objO;
            boolean z8 = !s(o1Var2);
            h hVarO2 = f.o((h0) null, 0.0f, 3, (Object) null);
            androidx.compose.animation.j jVarQ2 = f.q((h0) null, 0.0f, 3, (Object) null);
            Function3 function6 = new Function3() { // from class: nj0.b0
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return p0.u(modifier3, i, o1Var2, function0, function4, (y.e) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            };
            function4 = function4;
            y.d.g(z8, (Modifier) null, hVarO2, jVarQ2, (String) null, v.e(-488825947, true, function6, composerD, 54), composerD, 200064, 18);
            y.d.g(s(o1Var2), (Modifier) null, f.o((h0) null, 0.0f, 3, (Object) null), f.q((h0) null, 0.0f, 3, (Object) null), (String) null, v.e(913700700, true, new Function3() { // from class: nj0.g0
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return p0.y(modifier3, o1Var2, function4, (y.e) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerD, 54), composerD, 200064, 18);
            if (d.P()) {
                d.X();
            }
            z4 = z5;
        } else {
            composerD.r();
            modifier3 = modifier2;
            z4 = z2;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: nj0.h0
                public final Object invoke(Object obj, Object obj2) {
                    return p0.D(modifier3, i, function0, function4, z4, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean s(o1<Boolean> o1Var) {
        return ((Boolean) o1Var.getValue()).booleanValue();
    }

    private static final void t(o1<Boolean> o1Var, boolean z) {
        o1Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(Modifier modifier, int i, final o1 o1Var, Function0 function0, final Function3 function3, y.e eVar, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(eVar, "$this$AnimatedVisibility");
        if (d.P()) {
            d.Y(-488825947, i2, -1, "com.salesforce.android.smi.ui.internal.common.component.ImmersibleScreen.<anonymous> (ImmersibleScreen.kt:52)");
        }
        String strA = b3.h.a(i, composer, 0);
        boolean zChanged = composer.changed(o1Var);
        Object objO = composer.O();
        if (zChanged || objO == Composer.a.a()) {
            objO = new Function0() { // from class: nj0.i0
                public final Object invoke() {
                    return p0.v(o1Var);
                }
            };
            composer.I(objO);
        }
        o(modifier, strA, (Function0) objO, function0, v.e(-1729148826, true, new Function3() { // from class: nj0.j0
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return p0.w(function3, o1Var, (Function1) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }, composer, 54), composer, 24576);
        if (d.P()) {
            d.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(o1 o1Var) {
        t(o1Var, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w(Function3 function3, final o1 o1Var, Function1 function1, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(function1, "it");
        if ((i & 6) == 0) {
            i |= composer.R(function1) ? 4 : 2;
        }
        if (composer.g((i & 19) != 18, i & 1)) {
            if (d.P()) {
                d.Y(-1729148826, i, -1, "com.salesforce.android.smi.ui.internal.common.component.ImmersibleScreen.<anonymous>.<anonymous> (ImmersibleScreen.kt:53)");
            }
            boolean zS = s(o1Var);
            boolean zChanged = composer.changed(o1Var);
            Object objO = composer.O();
            if (zChanged || objO == Composer.a.a()) {
                objO = new Function0() { // from class: nj0.o0
                    public final Object invoke() {
                        return p0.x(o1Var);
                    }
                };
                composer.I(objO);
            }
            function3.invoke(new ImmersibleScreenScope(zS, (Function0) objO, function1), composer, 0);
            if (d.P()) {
                d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x(o1 o1Var) {
        t(o1Var, !s(o1Var));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y(Modifier modifier, final o1 o1Var, final Function3 function3, y.e eVar, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(eVar, "$this$AnimatedVisibility");
        if (d.P()) {
            d.Y(913700700, i, -1, "com.salesforce.android.smi.ui.internal.common.component.ImmersibleScreen.<anonymous> (ImmersibleScreen.kt:66)");
        }
        boolean zChanged = composer.changed(o1Var);
        Object objO = composer.O();
        if (zChanged || objO == Composer.a.a()) {
            objO = new Function0() { // from class: nj0.k0
                public final Object invoke() {
                    return p0.z(o1Var);
                }
            };
            composer.I(objO);
        }
        E(modifier, (Function0) objO, v.e(-1261507246, true, new Function2() { // from class: nj0.l0
            public final Object invoke(Object obj, Object obj2) {
                return p0.A(function3, o1Var, (Composer) obj, ((Integer) obj2).intValue());
            }
        }, composer, 54), composer, 384);
        if (d.P()) {
            d.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z(o1 o1Var) {
        t(o1Var, false);
        return Unit.INSTANCE;
    }
}
