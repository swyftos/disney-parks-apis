package com.disney.wdpro.ma.orion.compose.ui.experiences.toggle;

import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.k0;
import c1.j8;
import c1.k8;
import c1.oa;
import c1.u8;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.orion.compose.ui.experiences.toggle.OrionLightningLaneToggleComposableKt;
import f2.l;
import g3.g0;
import g3.u;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b2;
import n1.b3;
import n1.h;
import n1.i0;
import n1.i4;
import n1.j4;
import n1.m;
import n1.w;
import n1.w3;
import n1.z4;
import n3.e0;
import n3.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u3.k;
import x2.d0;
import z2.g;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a#\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t²\u0006\u000e\u0010\b\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/experiences/toggle/OrionLightningLaneToggleComposableData;", "data", "Landroidx/compose/ui/e;", "modifier", "", "OrionLightningLaneToggleComposable", "(Lcom/disney/wdpro/ma/orion/compose/ui/experiences/toggle/OrionLightningLaneToggleComposableData;Landroidx/compose/ui/e;Ln1/m;II)V", "", "switchCheckedState", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionLightningLaneToggleComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionLightningLaneToggleComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/experiences/toggle/OrionLightningLaneToggleComposableKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,108:1\n1282#2,6:109\n1282#2,6:115\n1282#2,6:154\n99#3,6:121\n106#3:163\n80#4,6:127\n87#4,3:142\n90#4,2:151\n94#4:162\n391#5,9:133\n400#5:153\n401#5,2:160\n4360#6,6:145\n85#7:164\n117#7,2:165\n*S KotlinDebug\n*F\n+ 1 OrionLightningLaneToggleComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/experiences/toggle/OrionLightningLaneToggleComposableKt\n*L\n41#1:109,6\n46#1:115,6\n67#1:154,6\n43#1:121,6\n43#1:163\n43#1:127,6\n43#1:142,3\n43#1:151,2\n43#1:162\n43#1:133,9\n43#1:153\n43#1:160,2\n43#1:145,6\n41#1:164\n41#1:165,2\n*E\n"})
public final class OrionLightningLaneToggleComposableKt {
    /* JADX WARN: Code duplicated, block: B:23:0x0047  */
    /* JADX WARN: Code duplicated, block: B:24:0x0049  */
    /* JADX WARN: Code duplicated, block: B:27:0x0052 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0054  */
    /* JADX WARN: Code duplicated, block: B:29:0x0057  */
    /* JADX WARN: Code duplicated, block: B:32:0x005e  */
    /* JADX WARN: Code duplicated, block: B:35:0x0071  */
    /* JADX WARN: Code duplicated, block: B:38:0x008b  */
    /* JADX WARN: Code duplicated, block: B:39:0x008d  */
    /* JADX WARN: Code duplicated, block: B:44:0x009a  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:56:0x0113  */
    /* JADX WARN: Code duplicated, block: B:59:0x0205  */
    /* JADX WARN: Code duplicated, block: B:60:0x0208  */
    /* JADX WARN: Code duplicated, block: B:67:0x021a  */
    /* JADX WARN: Code duplicated, block: B:70:0x023e  */
    /* JADX WARN: Code duplicated, block: B:72:0x0244  */
    /* JADX WARN: Code duplicated, block: B:75:0x0250  */
    /* JADX WARN: Code duplicated, block: B:77:? A[RETURN, SYNTHETIC] */
    public static final void OrionLightningLaneToggleComposable(@NotNull final OrionLightningLaneToggleComposableData orionLightningLaneToggleComposableData, @Nullable e eVar, @Nullable m mVar, final int i, final int i2) {
        int i3;
        final e eVar2;
        boolean z;
        final OrionLightningLaneToggleComposableData orionLightningLaneToggleComposableData2;
        m mVar2;
        w3 w3VarC;
        e eVar3;
        Object objN;
        m.a aVar;
        final b2 b2Var;
        int i4;
        boolean z2;
        Object objN2;
        int iHashCode;
        Function0 function0A;
        m mVarA;
        Function2 function2B;
        boolean z3;
        Object objN3;
        Intrinsics.checkNotNullParameter(orionLightningLaneToggleComposableData, "data");
        m mVarA2 = mVar.A(-1829471754);
        if ((i & 6) == 0) {
            i3 = i | (mVarA2.changed(orionLightningLaneToggleComposableData) ? 4 : 2);
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 == 0) {
            if ((i & 48) == 0) {
                eVar2 = eVar;
                i3 |= mVarA2.changed(eVar2) ? 32 : 16;
            }
            if ((i3 & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA2.e(z, i3 & 1)) {
                if (i5 != 0) {
                    eVar3 = e.a;
                } else {
                    eVar3 = eVar2;
                }
                if (w.P()) {
                    w.Y(-1829471754, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.experiences.toggle.OrionLightningLaneToggleComposable (OrionLightningLaneToggleComposable.kt:39)");
                }
                objN = mVarA2.N();
                aVar = m.a;
                if (objN == aVar.a()) {
                    objN = j4.i(Boolean.valueOf(orionLightningLaneToggleComposableData.getChecked()), (i4) null, 2, (Object) null);
                    mVarA2.G(objN);
                }
                b2Var = (b2) objN;
                e eVarH = i3.h(eVar3, 0.0f, 1, (Object) null);
                i4 = i3 & 14;
                if (i4 == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objN2 = mVarA2.N();
                if (z2 || objN2 == aVar.a()) {
                    objN2 = new Function1() { // from class: g00.a
                        public final Object invoke(Object obj) {
                            return OrionLightningLaneToggleComposableKt.OrionLightningLaneToggleComposable$lambda$3$0(orionLightningLaneToggleComposableData, (g0) obj);
                        }
                    };
                    mVarA2.G(objN2);
                }
                e eVarF = u.f(eVarH, false, (Function1) objN2, 1, (Object) null);
                d0 d0VarB = c3.b(j.a.j(), b2.e.a.i(), mVarA2, 54);
                iHashCode = Long.hashCode(h.b(mVarA2, 0));
                i0 i0VarF = mVarA2.f();
                e eVarE = c.e(mVarA2, eVarF);
                g.a aVar2 = g.k0;
                function0A = aVar2.a();
                if (mVarA2.B() == null) {
                    h.d();
                }
                mVarA2.k();
                if (mVarA2.z()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarB, aVar2.e());
                z4.b(mVarA, i0VarF, aVar2.g());
                function2B = aVar2.b();
                if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE, aVar2.f());
                g3 g3Var = g3.a;
                String text = orionLightningLaneToggleComposableData.getTextConfiguration().getText();
                j3.g3 g3Var2 = MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, orionLightningLaneToggleComposableData.getTextConfiguration().getFontWeight(), orionLightningLaneToggleComposableData.getTextConfiguration().getFontSize(), orionLightningLaneToggleComposableData.getTextConfiguration().m293getTextColor0d7_KjU(), (n3.m) null, Integer.valueOf(orionLightningLaneToggleComposableData.getTextConfiguration().getLineHeight()), 8, (Object) null);
                e.a aVar3 = e.a;
                e eVar4 = eVar3;
                oa.l(text, f3.d(g3Var, aVar3, 1.0f, false, 2, (Object) null), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3Var2, mVarA2, 0, 0, 65532);
                e eVarA = l.a(aVar3, 1.2f);
                boolean zOrionLightningLaneToggleComposable$lambda$1 = OrionLightningLaneToggleComposable$lambda$1(b2Var);
                j8 j8VarA = k8.a.a(k0.d(4281363663L), k0.d(4290303487L), 0.0f, k0.d(4292072403L), k0.d(4290303487L), 0.0f, 0L, 0L, 0L, 0L, mVarA2, 27702, k8.b, 996);
                if (i4 == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objN3 = mVarA2.N();
                if (!z3 || objN3 == aVar.a()) {
                    orionLightningLaneToggleComposableData2 = orionLightningLaneToggleComposableData;
                    objN3 = new Function1() { // from class: g00.b
                        public final Object invoke(Object obj) {
                            return OrionLightningLaneToggleComposableKt.OrionLightningLaneToggleComposable$lambda$4$0$0(orionLightningLaneToggleComposableData2, b2Var, ((Boolean) obj).booleanValue());
                        }
                    };
                    mVarA2.G(objN3);
                } else {
                    orionLightningLaneToggleComposableData2 = orionLightningLaneToggleComposableData;
                }
                u8.i(zOrionLightningLaneToggleComposable$lambda$1, (Function1) objN3, eVarA, false, (f0.m) null, j8VarA, mVarA2, 384, 24);
                mVar2 = mVarA2;
                mVar2.i();
                if (w.P()) {
                    w.X();
                }
                eVar2 = eVar4;
            } else {
                orionLightningLaneToggleComposableData2 = orionLightningLaneToggleComposableData;
                mVar2 = mVarA2;
                mVar2.n();
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: g00.c
                    public final Object invoke(Object obj, Object obj2) {
                        return OrionLightningLaneToggleComposableKt.OrionLightningLaneToggleComposable$lambda$5(orionLightningLaneToggleComposableData2, eVar2, i, i2, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        eVar2 = eVar;
        if ((i3 & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA2.e(z, i3 & 1)) {
            if (i5 != 0) {
                eVar3 = e.a;
            } else {
                eVar3 = eVar2;
            }
            if (w.P()) {
                w.Y(-1829471754, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.experiences.toggle.OrionLightningLaneToggleComposable (OrionLightningLaneToggleComposable.kt:39)");
            }
            objN = mVarA2.N();
            aVar = m.a;
            if (objN == aVar.a()) {
                objN = j4.i(Boolean.valueOf(orionLightningLaneToggleComposableData.getChecked()), (i4) null, 2, (Object) null);
                mVarA2.G(objN);
            }
            b2Var = (b2) objN;
            e eVarH2 = i3.h(eVar3, 0.0f, 1, (Object) null);
            i4 = i3 & 14;
            if (i4 == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            objN2 = mVarA2.N();
            if (z2) {
                objN2 = new Function1() { // from class: g00.a
                    public final Object invoke(Object obj) {
                        return OrionLightningLaneToggleComposableKt.OrionLightningLaneToggleComposable$lambda$3$0(orionLightningLaneToggleComposableData, (g0) obj);
                    }
                };
                mVarA2.G(objN2);
            } else {
                objN2 = new Function1() { // from class: g00.a
                    public final Object invoke(Object obj) {
                        return OrionLightningLaneToggleComposableKt.OrionLightningLaneToggleComposable$lambda$3$0(orionLightningLaneToggleComposableData, (g0) obj);
                    }
                };
                mVarA2.G(objN2);
            }
            e eVarF2 = u.f(eVarH2, false, (Function1) objN2, 1, (Object) null);
            d0 d0VarB2 = c3.b(j.a.j(), b2.e.a.i(), mVarA2, 54);
            iHashCode = Long.hashCode(h.b(mVarA2, 0));
            i0 i0VarF2 = mVarA2.f();
            e eVarE2 = c.e(mVarA2, eVarF2);
            g.a aVar4 = g.k0;
            function0A = aVar4.a();
            if (mVarA2.B() == null) {
                h.d();
            }
            mVarA2.k();
            if (mVarA2.z()) {
                mVarA2.T(function0A);
            } else {
                mVarA2.g();
            }
            mVarA = z4.a(mVarA2);
            z4.b(mVarA, d0VarB2, aVar4.e());
            z4.b(mVarA, i0VarF2, aVar4.g());
            function2B = aVar4.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE2, aVar4.f());
            g3 g3Var3 = g3.a;
            String text2 = orionLightningLaneToggleComposableData.getTextConfiguration().getText();
            j3.g3 g3Var4 = MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, orionLightningLaneToggleComposableData.getTextConfiguration().getFontWeight(), orionLightningLaneToggleComposableData.getTextConfiguration().getFontSize(), orionLightningLaneToggleComposableData.getTextConfiguration().m293getTextColor0d7_KjU(), (n3.m) null, Integer.valueOf(orionLightningLaneToggleComposableData.getTextConfiguration().getLineHeight()), 8, (Object) null);
            e.a aVar5 = e.a;
            e eVar5 = eVar3;
            oa.l(text2, f3.d(g3Var3, aVar5, 1.0f, false, 2, (Object) null), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3Var4, mVarA2, 0, 0, 65532);
            e eVarA2 = l.a(aVar5, 1.2f);
            boolean zOrionLightningLaneToggleComposable$lambda$2 = OrionLightningLaneToggleComposable$lambda$1(b2Var);
            j8 j8VarA2 = k8.a.a(k0.d(4281363663L), k0.d(4290303487L), 0.0f, k0.d(4292072403L), k0.d(4290303487L), 0.0f, 0L, 0L, 0L, 0L, mVarA2, 27702, k8.b, 996);
            if (i4 == 4) {
                z3 = true;
            } else {
                z3 = false;
            }
            objN3 = mVarA2.N();
            if (z3) {
                orionLightningLaneToggleComposableData2 = orionLightningLaneToggleComposableData;
                objN3 = new Function1() { // from class: g00.b
                    public final Object invoke(Object obj) {
                        return OrionLightningLaneToggleComposableKt.OrionLightningLaneToggleComposable$lambda$4$0$0(orionLightningLaneToggleComposableData2, b2Var, ((Boolean) obj).booleanValue());
                    }
                };
                mVarA2.G(objN3);
            } else {
                orionLightningLaneToggleComposableData2 = orionLightningLaneToggleComposableData;
                objN3 = new Function1() { // from class: g00.b
                    public final Object invoke(Object obj) {
                        return OrionLightningLaneToggleComposableKt.OrionLightningLaneToggleComposable$lambda$4$0$0(orionLightningLaneToggleComposableData2, b2Var, ((Boolean) obj).booleanValue());
                    }
                };
                mVarA2.G(objN3);
            }
            u8.i(zOrionLightningLaneToggleComposable$lambda$2, (Function1) objN3, eVarA2, false, (f0.m) null, j8VarA2, mVarA2, 384, 24);
            mVar2 = mVarA2;
            mVar2.i();
            if (w.P()) {
                w.X();
            }
            eVar2 = eVar5;
        } else {
            orionLightningLaneToggleComposableData2 = orionLightningLaneToggleComposableData;
            mVar2 = mVarA2;
            mVar2.n();
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: g00.c
                public final Object invoke(Object obj, Object obj2) {
                    return OrionLightningLaneToggleComposableKt.OrionLightningLaneToggleComposable$lambda$5(orionLightningLaneToggleComposableData2, eVar2, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean OrionLightningLaneToggleComposable$lambda$1(b2<Boolean> b2Var) {
        return ((Boolean) b2Var.getValue()).booleanValue();
    }

    private static final void OrionLightningLaneToggleComposable$lambda$2(b2<Boolean> b2Var, boolean z) {
        b2Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionLightningLaneToggleComposable$lambda$3$0(OrionLightningLaneToggleComposableData orionLightningLaneToggleComposableData, g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, orionLightningLaneToggleComposableData.getContentDescription());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionLightningLaneToggleComposable$lambda$4$0$0(OrionLightningLaneToggleComposableData orionLightningLaneToggleComposableData, b2 b2Var, boolean z) {
        orionLightningLaneToggleComposableData.getOnCheckedChange().invoke(Boolean.valueOf(z));
        OrionLightningLaneToggleComposable$lambda$2(b2Var, z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionLightningLaneToggleComposable$lambda$5(OrionLightningLaneToggleComposableData orionLightningLaneToggleComposableData, e eVar, int i, int i2, m mVar, int i3) {
        OrionLightningLaneToggleComposable(orionLightningLaneToggleComposableData, eVar, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
