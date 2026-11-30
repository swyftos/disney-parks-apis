package com.disney.wdpro.ma.orion.compose.ui.pam.jam.components;

import androidx.compose.foundation.h;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import c1.oa;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.orion.compose.models.jam.pamModel.JamHeaderComposableConfig;
import com.disney.wdpro.ma.orion.compose.ui.pam.jam.components.MAPamJamHeaderComposeKt;
import g3.u;
import j3.g3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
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

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/orion/compose/models/jam/pamModel/JamHeaderComposableConfig;", "data", "", "MAPamJamHeaderComposable", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/orion/compose/models/jam/pamModel/JamHeaderComposableConfig;Ln1/m;II)V", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAPamJamHeaderCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAPamJamHeaderCompose.kt\ncom/disney/wdpro/ma/orion/compose/ui/pam/jam/components/MAPamJamHeaderComposeKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,73:1\n113#2:74\n113#2:75\n113#2:76\n113#2:77\n113#2:120\n87#3:78\n85#3,8:79\n94#3:130\n80#4,6:87\n87#4,3:102\n90#4,2:111\n94#4:129\n391#5,9:93\n400#5:113\n401#5,2:127\n4360#6,6:105\n1282#7,6:114\n1282#7,6:121\n*S KotlinDebug\n*F\n+ 1 MAPamJamHeaderCompose.kt\ncom/disney/wdpro/ma/orion/compose/ui/pam/jam/components/MAPamJamHeaderComposeKt\n*L\n31#1:74\n32#1:75\n33#1:76\n34#1:77\n45#1:120\n26#1:78\n26#1:79,8\n26#1:130\n26#1:87,6\n26#1:102,3\n26#1:111,2\n26#1:129\n26#1:93,9\n26#1:113\n26#1:127,2\n26#1:105,6\n42#1:114,6\n58#1:121,6\n*E\n"})
public final class MAPamJamHeaderComposeKt {
    /* JADX WARN: Code duplicated, block: B:74:0x021d  */
    /* JADX WARN: Code duplicated, block: B:76:0x0225  */
    /* JADX WARN: Code duplicated, block: B:79:0x028d  */
    public static final void MAPamJamHeaderComposable(@Nullable e eVar, @NotNull JamHeaderComposableConfig jamHeaderComposableConfig, @Nullable m mVar, final int i, final int i2) {
        e eVar2;
        int i3;
        m mVar2;
        final e eVar3;
        final JamHeaderComposableConfig jamHeaderComposableConfig2;
        boolean z;
        Object objN;
        final JamHeaderComposableConfig jamHeaderComposableConfig3 = jamHeaderComposableConfig;
        Intrinsics.checkNotNullParameter(jamHeaderComposableConfig3, "data");
        m mVarA = mVar.A(136380806);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = i | (mVarA.changed(eVar2) ? 4 : 2);
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? mVarA.changed(jamHeaderComposableConfig3) : mVarA.P(jamHeaderComposableConfig3) ? 32 : 16;
        }
        if (mVarA.e((i3 & 19) != 18, i3 & 1)) {
            e eVar4 = i4 != 0 ? e.a : eVar2;
            if (w.P()) {
                w.Y(136380806, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.pam.jam.components.MAPamJamHeaderComposable (MAPamJamHeaderCompose.kt:24)");
            }
            e eVarH = i3.h(eVar4, 0.0f, 1, (Object) null);
            i0.a aVar = i0.b;
            float f = 16;
            e eVarQ = p2.q(h.d(eVarH, aVar.k(), (x1) null, 2, (Object) null), x3.h.h(f), x3.h.h(20), x3.h.h(f), x3.h.h(f));
            d0 d0VarA = c0.a(j.a.e(), b2.e.a.k(), mVarA, 6);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            e eVarE = c.e(mVarA, eVarQ);
            g.a aVar2 = g.k0;
            Function0 function0A = aVar2.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarA, aVar2.e());
            z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar2.f());
            g0 g0Var = g0.a;
            e eVarD = h.d(i3.h(eVar4, 0.0f, 1, (Object) null), aVar.k(), (x1) null, 2, (Object) null);
            int i5 = i3 & 112;
            boolean z2 = i5 == 32 || ((i3 & 64) != 0 && mVarA.P(jamHeaderComposableConfig3));
            Object objN2 = mVarA.N();
            if (z2 || objN2 == m.a.a()) {
                objN2 = new Function1() { // from class: yz.j
                    public final Object invoke(Object obj) {
                        return MAPamJamHeaderComposeKt.MAPamJamHeaderComposable$lambda$0$0$0(jamHeaderComposableConfig3, (g3.g0) obj);
                    }
                };
                mVarA.G(objN2);
            }
            e eVarR = p2.r(u.f(eVarD, false, (Function1) objN2, 1, (Object) null), 0.0f, 0.0f, 0.0f, x3.h.h(8), 7, (Object) null);
            String text = jamHeaderComposableConfig3.getHeaderText().getText();
            MAHyperionTypography.Companion companion = MAHyperionTypography.Companion;
            MAHyperionTypography.HyperionFontWeight hyperionFontWeight = MAHyperionTypography.HyperionFontWeight.BLACK_900;
            MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
            g3 g3Var = MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight, 18, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (n3.m) null, 27, 8, (Object) null);
            int i6 = i3;
            eVar3 = eVar4;
            oa.l(text, eVarR, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3Var, mVarA, 0, 0, 65532);
            e eVarD2 = h.d(i3.h(eVar3, 0.0f, 1, (Object) null), aVar.k(), (x1) null, 2, (Object) null);
            if (i5 != 32) {
                if ((i6 & 64) != 0) {
                    jamHeaderComposableConfig2 = jamHeaderComposableConfig;
                    if (mVarA.P(jamHeaderComposableConfig2)) {
                    }
                    objN = mVarA.N();
                    if (z || objN == m.a.a()) {
                        objN = new Function1() { // from class: yz.k
                            public final Object invoke(Object obj) {
                                return MAPamJamHeaderComposeKt.MAPamJamHeaderComposable$lambda$0$1$0(jamHeaderComposableConfig2, (g3.g0) obj);
                            }
                        };
                        mVarA.G(objN);
                    }
                    jamHeaderComposableConfig3 = jamHeaderComposableConfig2;
                    mVar2 = mVarA;
                    oa.l(jamHeaderComposableConfig2.getSubHeading().getText(), u.f(eVarD2, false, (Function1) objN, 1, (Object) null), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 14, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (n3.m) null, 21, 8, (Object) null), mVar2, 0, 0, 65532);
                    mVar2.i();
                    if (w.P()) {
                        w.X();
                    }
                } else {
                    jamHeaderComposableConfig2 = jamHeaderComposableConfig;
                }
                z = false;
                objN = mVarA.N();
                if (z) {
                    objN = new Function1() { // from class: yz.k
                        public final Object invoke(Object obj) {
                            return MAPamJamHeaderComposeKt.MAPamJamHeaderComposable$lambda$0$1$0(jamHeaderComposableConfig2, (g3.g0) obj);
                        }
                    };
                    mVarA.G(objN);
                } else {
                    objN = new Function1() { // from class: yz.k
                        public final Object invoke(Object obj) {
                            return MAPamJamHeaderComposeKt.MAPamJamHeaderComposable$lambda$0$1$0(jamHeaderComposableConfig2, (g3.g0) obj);
                        }
                    };
                    mVarA.G(objN);
                }
                jamHeaderComposableConfig3 = jamHeaderComposableConfig2;
                mVar2 = mVarA;
                oa.l(jamHeaderComposableConfig2.getSubHeading().getText(), u.f(eVarD2, false, (Function1) objN, 1, (Object) null), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 14, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (n3.m) null, 21, 8, (Object) null), mVar2, 0, 0, 65532);
                mVar2.i();
                if (w.P()) {
                    w.X();
                }
            } else {
                jamHeaderComposableConfig2 = jamHeaderComposableConfig;
            }
            z = true;
            objN = mVarA.N();
            if (z) {
                objN = new Function1() { // from class: yz.k
                    public final Object invoke(Object obj) {
                        return MAPamJamHeaderComposeKt.MAPamJamHeaderComposable$lambda$0$1$0(jamHeaderComposableConfig2, (g3.g0) obj);
                    }
                };
                mVarA.G(objN);
            } else {
                objN = new Function1() { // from class: yz.k
                    public final Object invoke(Object obj) {
                        return MAPamJamHeaderComposeKt.MAPamJamHeaderComposable$lambda$0$1$0(jamHeaderComposableConfig2, (g3.g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            jamHeaderComposableConfig3 = jamHeaderComposableConfig2;
            mVar2 = mVarA;
            oa.l(jamHeaderComposableConfig2.getSubHeading().getText(), u.f(eVarD2, false, (Function1) objN, 1, (Object) null), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 14, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (n3.m) null, 21, 8, (Object) null), mVar2, 0, 0, 65532);
            mVar2.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
            eVar3 = eVar2;
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: yz.l
                public final Object invoke(Object obj, Object obj2) {
                    return MAPamJamHeaderComposeKt.MAPamJamHeaderComposable$lambda$1(eVar3, jamHeaderComposableConfig3, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAPamJamHeaderComposable$lambda$0$0$0(JamHeaderComposableConfig jamHeaderComposableConfig, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, jamHeaderComposableConfig.getHeaderText().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAPamJamHeaderComposable$lambda$0$1$0(JamHeaderComposableConfig jamHeaderComposableConfig, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, jamHeaderComposableConfig.getSubHeading().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAPamJamHeaderComposable$lambda$1(e eVar, JamHeaderComposableConfig jamHeaderComposableConfig, int i, int i2, m mVar, int i3) {
        MAPamJamHeaderComposable(eVar, jamHeaderComposableConfig, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
