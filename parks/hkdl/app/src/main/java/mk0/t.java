package mk0;

import android.content.Context;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.v1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.salesforce.android.smi.network.data.domain.prechat.termsAndConditions.TermsAndConditions;
import com.twobigears.audio360.AudioEngine;
import d3.f0;
import d3.u;
import g1.af;
import g1.u7;
import g3.i0;
import g3.z2;
import k1.c0;
import k1.d3;
import k1.g2;
import k1.h2;
import k1.k2;
import k1.q3;
import k3.y;
import k3.z;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import s1.v;
import u2.d0;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a5\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lcom/salesforce/android/smi/network/data/domain/prechat/termsAndConditions/TermsAndConditions;", "termsAndConditions", "", "readOnly", "displayValidationErrors", "", "e", "(Landroidx/compose/ui/Modifier;Lcom/salesforce/android/smi/network/data/domain/prechat/termsAndConditions/TermsAndConditions;ZZLandroidx/compose/runtime/Composer;II)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTermsAndConditionsField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TermsAndConditionsField.kt\ncom/salesforce/android/smi/ui/internal/screens/prechat/fields/TermsAndConditionsFieldKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,85:1\n75#2:86\n75#2:87\n1282#3,6:88\n87#4:94\n84#4,9:95\n94#4:134\n80#5,6:104\n87#5,3:119\n90#5,2:128\n94#5:133\n391#6,9:110\n400#6,3:130\n4360#7,6:122\n*S KotlinDebug\n*F\n+ 1 TermsAndConditionsField.kt\ncom/salesforce/android/smi/ui/internal/screens/prechat/fields/TermsAndConditionsFieldKt\n*L\n32#1:86\n33#1:87\n38#1:88,6\n35#1:94\n35#1:95,9\n35#1:134\n35#1:104,6\n35#1:119,3\n35#1:128,2\n35#1:133\n35#1:110,9\n35#1:130,3\n35#1:122,6\n*E\n"})
public final class t {
    /* JADX WARN: Code duplicated, block: B:33:0x005f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0064  */
    /* JADX WARN: Code duplicated, block: B:37:0x0068  */
    /* JADX WARN: Code duplicated, block: B:39:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x0073  */
    /* JADX WARN: Code duplicated, block: B:44:0x007e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0080  */
    /* JADX WARN: Code duplicated, block: B:48:0x0089 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x008b  */
    /* JADX WARN: Code duplicated, block: B:50:0x008f  */
    /* JADX WARN: Code duplicated, block: B:52:0x0092  */
    /* JADX WARN: Code duplicated, block: B:53:0x0094  */
    /* JADX WARN: Code duplicated, block: B:55:0x0097  */
    /* JADX WARN: Code duplicated, block: B:56:0x0099  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:62:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:67:0x0111  */
    /* JADX WARN: Code duplicated, block: B:70:0x011d  */
    /* JADX WARN: Code duplicated, block: B:71:0x0121  */
    /* JADX WARN: Code duplicated, block: B:74:0x0140  */
    /* JADX WARN: Code duplicated, block: B:76:0x014e  */
    /* JADX WARN: Code duplicated, block: B:79:0x016b  */
    /* JADX WARN: Code duplicated, block: B:81:0x0175  */
    /* JADX WARN: Code duplicated, block: B:84:0x019b  */
    /* JADX WARN: Code duplicated, block: B:86:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:89:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:91:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:94:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:96:? A[RETURN, SYNTHETIC] */
    public static final void e(Modifier modifier, final TermsAndConditions termsAndConditions, boolean z, boolean z2, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        boolean z3;
        int i4;
        boolean z4;
        int i5;
        boolean z5;
        final Modifier modifier3;
        final boolean z6;
        final boolean z7;
        d3 d3VarF;
        Modifier modifier4;
        boolean z8;
        kj0.l lVar;
        final Context context;
        boolean zR;
        Object objO;
        int iHashCode;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        final String label;
        Intrinsics.checkNotNullParameter(termsAndConditions, "termsAndConditions");
        Composer composerD = composer.D(149841277);
        int i6 = i2 & 1;
        if (i6 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (composerD.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.R(termsAndConditions) ? 32 : 16;
        }
        int i7 = i2 & 4;
        if (i7 == 0) {
            if ((i & 384) == 0) {
                z3 = z;
                i3 |= composerD.w(z3) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    z4 = z2;
                    if (composerD.w(z4)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                if ((i3 & 1171) != 1170) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (composerD.g(z5, i3 & 1)) {
                    if (i6 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i7 != 0) {
                        z6 = false;
                    } else {
                        z6 = z3;
                    }
                    if (i4 != 0) {
                        z8 = false;
                    } else {
                        z8 = z4;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(149841277, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.fields.TermsAndConditionsField (TermsAndConditionsField.kt:30)");
                    }
                    lVar = (kj0.l) composerD.p(g2.c());
                    context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
                    Modifier modifierH = g3.h(modifier4, 0.0f, 1, (Object) null);
                    zR = composerD.R(termsAndConditions) | composerD.R(context);
                    objO = composerD.O();
                    if (zR || objO == Composer.a.a()) {
                        objO = new Function1() { // from class: mk0.p
                            public final Object invoke(Object obj) {
                                return t.f(termsAndConditions, context, (f0) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    Modifier modifierE = u.e(modifierH, true, (Function1) objO);
                    d0 d0VarA = b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
                    iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                    c0 c0VarI = composerD.i();
                    Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierE);
                    w2.g.a aVar = w2.g.y0;
                    function0A = aVar.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, d0VarA, aVar.e());
                    q3.b(composerA, c0VarI, aVar.g());
                    function2B = aVar.b();
                    if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE2, aVar.f());
                    androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
                    label = termsAndConditions.getLabel();
                    if (label == null) {
                        composerD.v(-1872469287);
                    } else {
                        composerD.v(-1872469286);
                        lVar.d(label, v.e(51004163, true, new Function2() { // from class: mk0.q
                            public final Object invoke(Object obj, Object obj2) {
                                return t.g(label, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerD, 54), composerD, 48);
                    }
                    composerD.t();
                    if (Intrinsics.areEqual(termsAndConditions.isTermsAndConditionsRequired(), Boolean.TRUE)) {
                        composerD.v(-1871976200);
                        lk0.e.e(termsAndConditions, i2.r.c(Modifier.a, composerD, 6), z8, z6, false, composerD, ((i3 >> 3) & 910) | ((i3 << 3) & 7168), 16);
                    } else {
                        composerD.v(-1874665605);
                    }
                    composerD.t();
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    z7 = z8;
                    modifier3 = modifier4;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    z6 = z3;
                    z7 = z4;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: mk0.r
                        public final Object invoke(Object obj, Object obj2) {
                            return t.i(modifier3, termsAndConditions, z6, z7, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            z4 = z2;
            if ((i3 & 1171) != 1170) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (composerD.g(z5, i3 & 1)) {
                if (i6 != 0) {
                    modifier4 = Modifier.a;
                } else {
                    modifier4 = modifier2;
                }
                if (i7 != 0) {
                    z6 = false;
                } else {
                    z6 = z3;
                }
                if (i4 != 0) {
                    z8 = false;
                } else {
                    z8 = z4;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(149841277, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.fields.TermsAndConditionsField (TermsAndConditionsField.kt:30)");
                }
                lVar = (kj0.l) composerD.p(g2.c());
                context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
                Modifier modifierH2 = g3.h(modifier4, 0.0f, 1, (Object) null);
                zR = composerD.R(termsAndConditions) | composerD.R(context);
                objO = composerD.O();
                if (zR) {
                    objO = new Function1() { // from class: mk0.p
                        public final Object invoke(Object obj) {
                            return t.f(termsAndConditions, context, (f0) obj);
                        }
                    };
                    composerD.I(objO);
                } else {
                    objO = new Function1() { // from class: mk0.p
                        public final Object invoke(Object obj) {
                            return t.f(termsAndConditions, context, (f0) obj);
                        }
                    };
                    composerD.I(objO);
                }
                Modifier modifierE3 = u.e(modifierH2, true, (Function1) objO);
                d0 d0VarA2 = b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI2 = composerD.i();
                Modifier modifierE4 = androidx.compose.ui.c.e(composerD, modifierE3);
                w2.g.a aVar2 = w2.g.y0;
                function0A = aVar2.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarA2, aVar2.e());
                q3.b(composerA, c0VarI2, aVar2.g());
                function2B = aVar2.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE4, aVar2.f());
                androidx.compose.foundation.layout.f0 f0Var2 = androidx.compose.foundation.layout.f0.a;
                label = termsAndConditions.getLabel();
                if (label == null) {
                    composerD.v(-1872469287);
                } else {
                    composerD.v(-1872469286);
                    lVar.d(label, v.e(51004163, true, new Function2() { // from class: mk0.q
                        public final Object invoke(Object obj, Object obj2) {
                            return t.g(label, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerD, 54), composerD, 48);
                }
                composerD.t();
                if (Intrinsics.areEqual(termsAndConditions.isTermsAndConditionsRequired(), Boolean.TRUE)) {
                    composerD.v(-1871976200);
                    lk0.e.e(termsAndConditions, i2.r.c(Modifier.a, composerD, 6), z8, z6, false, composerD, ((i3 >> 3) & 910) | ((i3 << 3) & 7168), 16);
                } else {
                    composerD.v(-1874665605);
                }
                composerD.t();
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                z7 = z8;
                modifier3 = modifier4;
            } else {
                composerD.r();
                modifier3 = modifier2;
                z6 = z3;
                z7 = z4;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: mk0.r
                    public final Object invoke(Object obj, Object obj2) {
                        return t.i(modifier3, termsAndConditions, z6, z7, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        z3 = z;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                z4 = z2;
                if (composerD.w(z4)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            if ((i3 & 1171) != 1170) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (composerD.g(z5, i3 & 1)) {
                if (i6 != 0) {
                    modifier4 = Modifier.a;
                } else {
                    modifier4 = modifier2;
                }
                if (i7 != 0) {
                    z6 = false;
                } else {
                    z6 = z3;
                }
                if (i4 != 0) {
                    z8 = false;
                } else {
                    z8 = z4;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(149841277, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.fields.TermsAndConditionsField (TermsAndConditionsField.kt:30)");
                }
                lVar = (kj0.l) composerD.p(g2.c());
                context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
                Modifier modifierH3 = g3.h(modifier4, 0.0f, 1, (Object) null);
                zR = composerD.R(termsAndConditions) | composerD.R(context);
                objO = composerD.O();
                if (zR) {
                    objO = new Function1() { // from class: mk0.p
                        public final Object invoke(Object obj) {
                            return t.f(termsAndConditions, context, (f0) obj);
                        }
                    };
                    composerD.I(objO);
                } else {
                    objO = new Function1() { // from class: mk0.p
                        public final Object invoke(Object obj) {
                            return t.f(termsAndConditions, context, (f0) obj);
                        }
                    };
                    composerD.I(objO);
                }
                Modifier modifierE5 = u.e(modifierH3, true, (Function1) objO);
                d0 d0VarA3 = b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI3 = composerD.i();
                Modifier modifierE6 = androidx.compose.ui.c.e(composerD, modifierE5);
                w2.g.a aVar3 = w2.g.y0;
                function0A = aVar3.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarA3, aVar3.e());
                q3.b(composerA, c0VarI3, aVar3.g());
                function2B = aVar3.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE6, aVar3.f());
                androidx.compose.foundation.layout.f0 f0Var3 = androidx.compose.foundation.layout.f0.a;
                label = termsAndConditions.getLabel();
                if (label == null) {
                    composerD.v(-1872469287);
                } else {
                    composerD.v(-1872469286);
                    lVar.d(label, v.e(51004163, true, new Function2() { // from class: mk0.q
                        public final Object invoke(Object obj, Object obj2) {
                            return t.g(label, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerD, 54), composerD, 48);
                }
                composerD.t();
                if (Intrinsics.areEqual(termsAndConditions.isTermsAndConditionsRequired(), Boolean.TRUE)) {
                    composerD.v(-1871976200);
                    lk0.e.e(termsAndConditions, i2.r.c(Modifier.a, composerD, 6), z8, z6, false, composerD, ((i3 >> 3) & 910) | ((i3 << 3) & 7168), 16);
                } else {
                    composerD.v(-1874665605);
                }
                composerD.t();
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                z7 = z8;
                modifier3 = modifier4;
            } else {
                composerD.r();
                modifier3 = modifier2;
                z6 = z3;
                z7 = z4;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: mk0.r
                    public final Object invoke(Object obj, Object obj2) {
                        return t.i(modifier3, termsAndConditions, z6, z7, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        z4 = z2;
        if ((i3 & 1171) != 1170) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (composerD.g(z5, i3 & 1)) {
            if (i6 != 0) {
                modifier4 = Modifier.a;
            } else {
                modifier4 = modifier2;
            }
            if (i7 != 0) {
                z6 = false;
            } else {
                z6 = z3;
            }
            if (i4 != 0) {
                z8 = false;
            } else {
                z8 = z4;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(149841277, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.fields.TermsAndConditionsField (TermsAndConditionsField.kt:30)");
            }
            lVar = (kj0.l) composerD.p(g2.c());
            context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
            Modifier modifierH4 = g3.h(modifier4, 0.0f, 1, (Object) null);
            zR = composerD.R(termsAndConditions) | composerD.R(context);
            objO = composerD.O();
            if (zR) {
                objO = new Function1() { // from class: mk0.p
                    public final Object invoke(Object obj) {
                        return t.f(termsAndConditions, context, (f0) obj);
                    }
                };
                composerD.I(objO);
            } else {
                objO = new Function1() { // from class: mk0.p
                    public final Object invoke(Object obj) {
                        return t.f(termsAndConditions, context, (f0) obj);
                    }
                };
                composerD.I(objO);
            }
            Modifier modifierE7 = u.e(modifierH4, true, (Function1) objO);
            d0 d0VarA4 = b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
            iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI4 = composerD.i();
            Modifier modifierE8 = androidx.compose.ui.c.e(composerD, modifierE7);
            w2.g.a aVar4 = w2.g.y0;
            function0A = aVar4.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            composerA = q3.a(composerD);
            q3.b(composerA, d0VarA4, aVar4.e());
            q3.b(composerA, c0VarI4, aVar4.g());
            function2B = aVar4.b();
            if (composerA.C()) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            } else {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE8, aVar4.f());
            androidx.compose.foundation.layout.f0 f0Var4 = androidx.compose.foundation.layout.f0.a;
            label = termsAndConditions.getLabel();
            if (label == null) {
                composerD.v(-1872469287);
            } else {
                composerD.v(-1872469286);
                lVar.d(label, v.e(51004163, true, new Function2() { // from class: mk0.q
                    public final Object invoke(Object obj, Object obj2) {
                        return t.g(label, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerD, 54), composerD, 48);
            }
            composerD.t();
            if (Intrinsics.areEqual(termsAndConditions.isTermsAndConditionsRequired(), Boolean.TRUE)) {
                composerD.v(-1871976200);
                lk0.e.e(termsAndConditions, i2.r.c(Modifier.a, composerD, 6), z8, z6, false, composerD, ((i3 >> 3) & 910) | ((i3 << 3) & 7168), 16);
            } else {
                composerD.v(-1874665605);
            }
            composerD.t();
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            z7 = z8;
            modifier3 = modifier4;
        } else {
            composerD.r();
            modifier3 = modifier2;
            z6 = z3;
            z7 = z4;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: mk0.r
                public final Object invoke(Object obj, Object obj2) {
                    return t.i(modifier3, termsAndConditions, z6, z7, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(TermsAndConditions termsAndConditions, Context context, f0 f0Var) {
        String string;
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        if (termsAndConditions.isChecked()) {
            string = context.getString(kj0.h.s1);
            Intrinsics.checkNotNull(string);
        } else {
            string = context.getString(kj0.h.u1);
            Intrinsics.checkNotNull(string);
        }
        d3.d0.d0(f0Var, string);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(final String str, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(51004163, i, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.fields.TermsAndConditionsField.<anonymous>.<anonymous>.<anonymous> (TermsAndConditionsField.kt:48)");
            }
            k1.g2 g2VarI = af.i();
            u7 u7Var = u7.a;
            int i2 = u7.b;
            k1.b0.c(g2VarI.d(z2.c(u7Var.e(composer, i2).c(), pk0.k.j(u7Var, composer, i2).getPreChat().getPrechatText(), 0L, (k3.d0) null, (y) null, (z) null, (k3.l) null, (String) null, 0L, (r3.a) null, (r3.q) null, (n3.e) null, 0L, (r3.k) null, (v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777214, (Object) null)), v.e(-1056229821, true, new Function2() { // from class: mk0.s
                public final Object invoke(Object obj, Object obj2) {
                    return t.h(str, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, h2.i | 48);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(String str, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1056229821, i, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.fields.TermsAndConditionsField.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TermsAndConditionsField.kt:53)");
            }
            fh0.p.e(null, str, null, null, null, null, composer, 0, 61);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(Modifier modifier, TermsAndConditions termsAndConditions, boolean z, boolean z2, int i, int i2, Composer composer, int i3) {
        e(modifier, termsAndConditions, z, z2, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
