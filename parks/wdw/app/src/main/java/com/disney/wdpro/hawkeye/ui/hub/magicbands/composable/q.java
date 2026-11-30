package com.disney.wdpro.hawkeye.ui.hub.magicbands.composable;

import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.graphics.k0;
import androidx.compose.ui.graphics.x1;
import c1.oa;
import c1.v7;
import c1.z3;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonComposableKt;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonConfiguration;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonIconConfiguration;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonTextContentConfiguration;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonType;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.looksery.sdk.touch.Gestures;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.i0;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a+\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/hawkeye/ui/hub/magicbands/k$a$a;", "data", "Landroidx/compose/ui/graphics/i0;", "color", "", "d", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/hawkeye/ui/hub/magicbands/k$a$a;JLn1/m;II)V", "hawkeye-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeMagicBandsEmptyStateComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMagicBandsEmptyStateComposable.kt\ncom/disney/wdpro/hawkeye/ui/hub/magicbands/composable/HawkeyeMagicBandsEmptyStateComposableKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,125:1\n1282#2,6:126\n1282#2,6:132\n113#3:138\n113#3:177\n113#3:220\n113#3:221\n113#3:222\n113#3:223\n113#3:224\n87#4:139\n83#4,10:140\n94#4:181\n87#4:182\n83#4,10:183\n94#4:228\n80#5,6:150\n87#5,3:165\n90#5,2:174\n94#5:180\n80#5,6:193\n87#5,3:208\n90#5,2:217\n94#5:227\n391#6,9:156\n400#6:176\n401#6,2:178\n391#6,9:199\n400#6:219\n401#6,2:225\n4360#7,6:168\n4360#7,6:211\n*S KotlinDebug\n*F\n+ 1 HawkeyeMagicBandsEmptyStateComposable.kt\ncom/disney/wdpro/hawkeye/ui/hub/magicbands/composable/HawkeyeMagicBandsEmptyStateComposableKt\n*L\n42#1:126,6\n58#1:132,6\n71#1:138\n77#1:177\n95#1:220\n96#1:221\n97#1:222\n103#1:223\n104#1:224\n75#1:139\n75#1:140,10\n75#1:181\n79#1:182\n79#1:183,10\n79#1:228\n75#1:150,6\n75#1:165,3\n75#1:174,2\n75#1:180\n79#1:193,6\n79#1:208,3\n79#1:217,2\n79#1:227\n75#1:156,9\n75#1:176\n75#1:178,2\n79#1:199,9\n79#1:219\n79#1:225,2\n75#1:168,6\n79#1:211,6\n*E\n"})
public final class q {
    /* JADX WARN: Code duplicated, block: B:33:0x0062  */
    /* JADX WARN: Code duplicated, block: B:34:0x0064  */
    /* JADX WARN: Code duplicated, block: B:37:0x006d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x006f  */
    /* JADX WARN: Code duplicated, block: B:39:0x0077  */
    /* JADX WARN: Code duplicated, block: B:41:0x007b  */
    /* JADX WARN: Code duplicated, block: B:44:0x008b  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:54:? A[RETURN, SYNTHETIC] */
    public static final void d(@Nullable androidx.compose.ui.e eVar, @NotNull final com.disney.wdpro.hawkeye.ui.hub.magicbands.k.a.MagicBandPlusListEmptyState magicBandPlusListEmptyState, long j, @Nullable n1.m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        long jD;
        boolean z;
        final androidx.compose.ui.e eVar3;
        final long j2;
        w3 w3VarC;
        int i4;
        androidx.compose.ui.e eVar4;
        Intrinsics.checkNotNullParameter(magicBandPlusListEmptyState, "data");
        n1.m mVarA = mVar.A(-517311825);
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = (mVarA.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.P(magicBandPlusListEmptyState) ? 32 : 16;
        }
        int i6 = i2 & 4;
        if (i6 == 0) {
            if ((i & 384) == 0) {
                jD = j;
                i3 |= mVarA.x(jD) ? 256 : Gestures.TYPE_LONG_PRESS;
            }
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i3 & 1)) {
                if (i5 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                    i4 = i6;
                } else {
                    i4 = i6;
                    eVar4 = eVar2;
                }
                if (i4 != 0) {
                    jD = k0.d(4294310908L);
                }
                long j3 = jD;
                if (n1.w.P()) {
                    n1.w.Y(-517311825, i3, -1, "com.disney.wdpro.hawkeye.ui.hub.magicbands.composable.HawkeyeMagicBandsEmptyState (HawkeyeMagicBandsEmptyStateComposable.kt:67)");
                }
                v7.c(eVar4, z3.a.b(mVarA, z3.b).d(), j3, 0L, (androidx.compose.foundation.t) null, x3.h.h(6), v1.v.e(1130746347, true, new Function2() { // from class: com.disney.wdpro.hawkeye.ui.hub.magicbands.composable.n
                    public final Object invoke(Object obj, Object obj2) {
                        return q.e(magicBandPlusListEmptyState, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA, 54), mVarA, (i3 & 14) | 1769472 | (i3 & 896), 24);
                if (n1.w.P()) {
                    n1.w.X();
                }
                eVar3 = eVar4;
                j2 = j3;
            } else {
                mVarA.n();
                eVar3 = eVar2;
                j2 = jD;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.hawkeye.ui.hub.magicbands.composable.o
                    public final Object invoke(Object obj, Object obj2) {
                        return q.g(eVar3, magicBandPlusListEmptyState, j2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        jD = j;
        if ((i3 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA.e(z, i3 & 1)) {
            if (i5 != 0) {
                eVar4 = androidx.compose.ui.e.a;
                i4 = i6;
            } else {
                i4 = i6;
                eVar4 = eVar2;
            }
            if (i4 != 0) {
                jD = k0.d(4294310908L);
            }
            long j4 = jD;
            if (n1.w.P()) {
                n1.w.Y(-517311825, i3, -1, "com.disney.wdpro.hawkeye.ui.hub.magicbands.composable.HawkeyeMagicBandsEmptyState (HawkeyeMagicBandsEmptyStateComposable.kt:67)");
            }
            v7.c(eVar4, z3.a.b(mVarA, z3.b).d(), j4, 0L, (androidx.compose.foundation.t) null, x3.h.h(6), v1.v.e(1130746347, true, new Function2() { // from class: com.disney.wdpro.hawkeye.ui.hub.magicbands.composable.n
                public final Object invoke(Object obj, Object obj2) {
                    return q.e(magicBandPlusListEmptyState, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), mVarA, (i3 & 14) | 1769472 | (i3 & 896), 24);
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar3 = eVar4;
            j2 = j4;
        } else {
            mVarA.n();
            eVar3 = eVar2;
            j2 = jD;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.hawkeye.ui.hub.magicbands.composable.o
                public final Object invoke(Object obj, Object obj2) {
                    return q.g(eVar3, magicBandPlusListEmptyState, j2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(final com.disney.wdpro.hawkeye.ui.hub.magicbands.k.a.MagicBandPlusListEmptyState magicBandPlusListEmptyState, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1130746347, i, -1, "com.disney.wdpro.hawkeye.ui.hub.magicbands.composable.HawkeyeMagicBandsEmptyState.<anonymous> (HawkeyeMagicBandsEmptyStateComposable.kt:74)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVar, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, aVar);
            z2.g.a aVar2 = z2.g.k0;
            Function0 function0A = aVar2.a();
            if (mVar.B() == null) {
                n1.h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            n1.m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarA, aVar2.e());
            z4.b(mVarA, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, aVar2.f());
            g0 g0Var = g0.a;
            v7.c((androidx.compose.ui.e) null, (x1) null, 0L, 0L, (androidx.compose.foundation.t) null, x3.h.h(6), v1.v.e(1373196793, true, new Function2() { // from class: com.disney.wdpro.hawkeye.ui.hub.magicbands.composable.p
                public final Object invoke(Object obj, Object obj2) {
                    return q.f(magicBandPlusListEmptyState, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVar, 54), mVar, 1769472, 31);
            k.i(null, magicBandPlusListEmptyState.getLearnMoreTitle(), magicBandPlusListEmptyState.e(), magicBandPlusListEmptyState.d(), mVar, 0, 1);
            mVar.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(com.disney.wdpro.hawkeye.ui.hub.magicbands.k.a.MagicBandPlusListEmptyState magicBandPlusListEmptyState, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1373196793, i, -1, "com.disney.wdpro.hawkeye.ui.hub.magicbands.composable.HawkeyeMagicBandsEmptyState.<anonymous>.<anonymous>.<anonymous> (HawkeyeMagicBandsEmptyStateComposable.kt:78)");
            }
            b2.e.a aVar = b2.e.a;
            b2.e.b bVarG = aVar.g();
            androidx.compose.ui.e.a aVar2 = androidx.compose.ui.e.a;
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), bVarG, mVar, 48);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, aVar2);
            z2.g.a aVar3 = z2.g.k0;
            Function0 function0A = aVar3.a();
            if (mVar.B() == null) {
                n1.h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            n1.m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarA, aVar3.e());
            z4.b(mVarA, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, aVar3.f());
            g0 g0Var = g0.a;
            float f = 19;
            oa.l(magicBandPlusListEmptyState.getDescription().getText(), p2.r(g0Var.b(i3.h(aVar2, 0.0f, 1, (Object) null), aVar.g()), x3.h.h(f), x3.h.h(21), x3.h.h(f), 0.0f, 8, (Object) null), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(u3.j.b.a()), 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 14, MAHyperionColors.INSTANCE.getSlate().getColor900-0d7_KjU(), (n3.m) null, 21, 8, (Object) null), mVar, 0, 0, 65020);
            androidx.compose.ui.e eVarB = g0Var.b(aVar2, aVar.g());
            float f2 = 16;
            MAHyperionButtonComposableKt.MAHyperionButtonComposable(i3.h(i3.i(p2.q(eVarB, x3.h.h(f2), x3.h.h(f2), x3.h.h(f2), x3.h.h(24)), x3.h.h(44)), 0.0f, 1, (Object) null), MAHyperionButtonType.SECONDARY.INSTANCE, magicBandPlusListEmptyState.b(), true, (MAHyperionButtonConfiguration) null, magicBandPlusListEmptyState.getCta().getAccessibilityText(), new MAHyperionButtonTextContentConfiguration(magicBandPlusListEmptyState.getCta().getText(), (MAHyperionTypography.HyperionFontWeight) null, 0, (n3.m) null, 14, (DefaultConstructorMarker) null), (MAHyperionButtonIconConfiguration) null, 0L, (c1.g0) null, mVar, (MAHyperionButtonType.SECONDARY.$stable << 3) | 3072 | (MAHyperionButtonTextContentConfiguration.$stable << 18), 912);
            mVar.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(androidx.compose.ui.e eVar, com.disney.wdpro.hawkeye.ui.hub.magicbands.k.a.MagicBandPlusListEmptyState magicBandPlusListEmptyState, long j, int i, int i2, n1.m mVar, int i3) {
        d(eVar, magicBandPlusListEmptyState, j, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
