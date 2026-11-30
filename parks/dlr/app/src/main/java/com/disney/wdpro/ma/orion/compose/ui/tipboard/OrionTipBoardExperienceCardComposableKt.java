package com.disney.wdpro.ma.orion.compose.ui.tipboard;

import androidx.compose.foundation.e1;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.t;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.x1;
import c1.g6;
import c1.k0;
import c1.oa;
import com.coroutines.MMEConstants;
import com.disney.wdpro.ma.jetpack.compose.composable.assets.MAAssetComposableKt;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.orion.compose.ui.R;
import com.disney.wdpro.ma.orion.compose.ui.common.warning.OrionAssetWithBackgroundConfig;
import com.disney.wdpro.ma.orion.compose.ui.common.warning.OrionWarningMessageIconKt;
import com.disney.wdpro.ma.orion.compose.ui.tipboard.OrionTipBoardExperienceCardComposableKt;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import e3.a;
import f0.l;
import g3.g0;
import g3.u;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b2;
import n1.b3;
import n1.h0;
import n1.i0;
import n1.i4;
import n1.j4;
import n1.m;
import n1.w;
import n1.w3;
import n1.x2;
import n1.z4;
import n3.e0;
import n3.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u3.k;
import v1.v;
import x2.d0;
import x3.h;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\tH\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0019\u0010\u0011\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0015²\u0006\u000e\u0010\u0014\u001a\u00020\u00138\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionTipBoardExperienceCardDataConfig;", MMEConstants.ML_MODEL, "", "OrionTipBoardExperienceCardComposable", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionTipBoardExperienceCardDataConfig;Ln1/m;II)V", "Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionExperienceHeaderDetailsContentConfig;", "detailsModel", "Lkotlin/Function0;", "debounceClick", "OrionTipBoardExperienceCardDetailsComposable", "(Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionExperienceHeaderDetailsContentConfig;Lkotlin/jvm/functions/Function0;Ln1/m;I)V", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "textWithAccessibility", "OrionTipBoardExperienceCardClosedStatusComposable", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ln1/m;I)V", "PreviewOrionTipBoardExperienceCardComposable", "(Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionTipBoardExperienceCardDataConfig;Ln1/m;I)V", "", "lastClickTime", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionTipBoardExperienceCardComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionTipBoardExperienceCardComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionTipBoardExperienceCardComposableKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 10 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,246:1\n113#2:247\n113#2:335\n113#2:346\n113#2:347\n113#2:348\n113#2:353\n113#2:391\n113#2:392\n113#2:393\n113#2:394\n113#2:395\n113#2:396\n113#2:419\n113#2:429\n113#2:468\n1282#3,6:248\n1282#3,6:254\n1282#3,6:329\n1282#3,6:336\n1282#3,6:401\n1282#3,6:407\n1282#3,6:413\n1282#3,6:420\n99#4,6:260\n106#4:352\n99#4:354\n96#4,9:355\n106#4:400\n80#5,6:266\n87#5,3:281\n90#5,2:290\n80#5,6:302\n87#5,3:317\n90#5,2:326\n94#5:344\n94#5:351\n80#5,6:364\n87#5,3:379\n90#5,2:388\n94#5:399\n80#5,6:440\n87#5,3:455\n90#5,2:464\n94#5:472\n391#6,9:272\n400#6:292\n391#6,9:308\n400#6:328\n401#6,2:342\n401#6,2:349\n391#6,9:370\n400#6:390\n401#6,2:397\n391#6,9:446\n400#6:466\n401#6,2:470\n4360#7,6:284\n4360#7,6:320\n4360#7,6:382\n4360#7,6:458\n87#8:293\n85#8,8:294\n94#8:345\n87#8:430\n84#8,9:431\n94#8:473\n85#9:426\n117#9,2:427\n1869#10:467\n1870#10:469\n*S KotlinDebug\n*F\n+ 1 OrionTipBoardExperienceCardComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionTipBoardExperienceCardComposableKt\n*L\n115#1:247\n144#1:335\n154#1:346\n158#1:347\n159#1:348\n170#1:353\n177#1:391\n178#1:392\n180#1:393\n182#1:394\n183#1:395\n188#1:396\n81#1:419\n84#1:429\n93#1:468\n118#1:248,6\n122#1:254,6\n134#1:329,6\n145#1:336,6\n66#1:401,6\n67#1:407,6\n77#1:413,6\n80#1:420,6\n110#1:260,6\n110#1:352\n169#1:354\n169#1:355,9\n169#1:400\n110#1:266,6\n110#1:281,3\n110#1:290,2\n125#1:302,6\n125#1:317,3\n125#1:326,2\n125#1:344\n110#1:351\n169#1:364,6\n169#1:379,3\n169#1:388,2\n169#1:399\n83#1:440,6\n83#1:455,3\n83#1:464,2\n83#1:472\n110#1:272,9\n110#1:292\n125#1:308,9\n125#1:328\n125#1:342,2\n110#1:349,2\n169#1:370,9\n169#1:390\n169#1:397,2\n83#1:446,9\n83#1:466\n83#1:470,2\n110#1:284,6\n125#1:320,6\n169#1:382,6\n83#1:458,6\n125#1:293\n125#1:294,8\n125#1:345\n83#1:430\n83#1:431,9\n83#1:473\n66#1:426\n66#1:427,2\n90#1:467\n90#1:469\n*E\n"})
public final class OrionTipBoardExperienceCardComposableKt {
    private static final void OrionTipBoardExperienceCardClosedStatusComposable(final TextWithAccessibility textWithAccessibility, m mVar, final int i) {
        int i2;
        m mVarA = mVar.A(931924902);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(textWithAccessibility) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(931924902, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.tipboard.OrionTipBoardExperienceCardClosedStatusComposable (OrionTipBoardExperienceCardComposable.kt:167)");
            }
            e.a aVar = e.a;
            float f = 6;
            e eVarR = p2.r(aVar, 0.0f, h.h(f), 0.0f, 0.0f, 13, (Object) null);
            d0 d0VarB = c3.b(j.a.j(), b2.e.a.i(), mVarA, 48);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            e eVarE = c.e(mVarA, eVarR);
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
            z4.b(mVarA2, d0VarB, aVar2.e());
            z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar2.f());
            g3 g3Var = g3.a;
            OrionWarningMessageIconKt.m276OrionAssetWithBackgroundComposable3JVO9M(a.a(R.color.hyperion_violet_200, mVarA, 0), OrionTipBoardExperienceCardComposableDefaults.INSTANCE.getWarningAssetType(), new OrionAssetWithBackgroundConfig(h.h(38), h.h(32), h.h(150), h.h(18), p2.f(h.h(10), h.h(f)), null), mVarA, 0);
            oa.l(textWithAccessibility.getText(), p2.r(aVar, h.h(8), 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 14, MAHyperionColors.INSTANCE.getSlate().getColor900-0d7_KjU(), (n3.m) null, (Integer) null, 24, (Object) null), mVarA, 48, 0, 65532);
            mVarA = mVarA;
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: n00.m
                public final Object invoke(Object obj, Object obj2) {
                    return OrionTipBoardExperienceCardComposableKt.OrionTipBoardExperienceCardClosedStatusComposable$lambda$1(textWithAccessibility, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionTipBoardExperienceCardClosedStatusComposable$lambda$1(TextWithAccessibility textWithAccessibility, int i, m mVar, int i2) {
        OrionTipBoardExperienceCardClosedStatusComposable(textWithAccessibility, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void OrionTipBoardExperienceCardComposable(@Nullable final e eVar, @NotNull final OrionTipBoardExperienceCardDataConfig orionTipBoardExperienceCardDataConfig, @Nullable m mVar, final int i, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(orionTipBoardExperienceCardDataConfig, MMEConstants.ML_MODEL);
        m mVarA = mVar.A(157779456);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (mVarA.changed(eVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.P(orionTipBoardExperienceCardDataConfig) ? 32 : 16;
        }
        if (mVarA.e((i3 & 19) != 18, i3 & 1)) {
            if (i4 != 0) {
                eVar = e.a;
            }
            if (w.P()) {
                w.Y(157779456, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.tipboard.OrionTipBoardExperienceCardComposable (OrionTipBoardExperienceCardComposable.kt:62)");
            }
            h0.c(g6.f().d((Object) null), v.e(1217010368, true, new Function2() { // from class: n00.l
                public final Object invoke(Object obj, Object obj2) {
                    return OrionTipBoardExperienceCardComposableKt.OrionTipBoardExperienceCardComposable$lambda$0(orionTipBoardExperienceCardDataConfig, eVar, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), mVarA, x2.i | 48);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: n00.o
                public final Object invoke(Object obj, Object obj2) {
                    return OrionTipBoardExperienceCardComposableKt.OrionTipBoardExperienceCardComposable$lambda$1(eVar, orionTipBoardExperienceCardDataConfig, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionTipBoardExperienceCardComposable$lambda$0(final OrionTipBoardExperienceCardDataConfig orionTipBoardExperienceCardDataConfig, final e eVar, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(1217010368, i, -1, "com.disney.wdpro.ma.orion.compose.ui.tipboard.OrionTipBoardExperienceCardComposable.<anonymous> (OrionTipBoardExperienceCardComposable.kt:64)");
            }
            Object objN = mVar.N();
            m.a aVar = m.a;
            if (objN == aVar.a()) {
                objN = j4.i(0L, (i4) null, 2, (Object) null);
                mVar.G(objN);
            }
            final b2 b2Var = (b2) objN;
            boolean zP = mVar.P(orionTipBoardExperienceCardDataConfig);
            Object objN2 = mVar.N();
            if (zP || objN2 == aVar.a()) {
                objN2 = new Function0() { // from class: n00.p
                    public final Object invoke() {
                        return OrionTipBoardExperienceCardComposableKt.OrionTipBoardExperienceCardComposable$lambda$0$0$3$0(orionTipBoardExperienceCardDataConfig, b2Var);
                    }
                };
                mVar.G(objN2);
            }
            final Function0 function0 = (Function0) objN2;
            e eVarH = i3.h(eVar, 0.0f, 1, (Object) null);
            Object objN3 = mVar.N();
            if (objN3 == aVar.a()) {
                objN3 = new Function1() { // from class: n00.q
                    public final Object invoke(Object obj) {
                        return OrionTipBoardExperienceCardComposableKt.OrionTipBoardExperienceCardComposable$lambda$0$0$4$0((g0) obj);
                    }
                };
                mVar.G(objN3);
            }
            e eVarE = u.e(eVarH, false, (Function1) objN3);
            float fH = h.h(0);
            Object objN4 = mVar.N();
            if (objN4 == aVar.a()) {
                objN4 = new Function0() { // from class: n00.r
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN4);
            }
            k0.b((Function0) objN4, eVarE, false, (x1) null, 0L, 0L, (t) null, fH, (f0.m) null, v.e(-1146939166, true, new Function2() { // from class: n00.s
                public final Object invoke(Object obj, Object obj2) {
                    return OrionTipBoardExperienceCardComposableKt.OrionTipBoardExperienceCardComposable$lambda$0$0$6(eVar, orionTipBoardExperienceCardDataConfig, function0, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVar, 54), mVar, 817889286, 380);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    private static final long OrionTipBoardExperienceCardComposable$lambda$0$0$1(b2<Long> b2Var) {
        return ((Number) b2Var.getValue()).longValue();
    }

    private static final void OrionTipBoardExperienceCardComposable$lambda$0$0$2(b2<Long> b2Var, long j) {
        b2Var.setValue(Long.valueOf(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionTipBoardExperienceCardComposable$lambda$0$0$3$0(OrionTipBoardExperienceCardDataConfig orionTipBoardExperienceCardDataConfig, b2 b2Var) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - OrionTipBoardExperienceCardComposable$lambda$0$0$1(b2Var) >= 1000) {
            OrionTipBoardExperienceCardComposable$lambda$0$0$2(b2Var, jCurrentTimeMillis);
            orionTipBoardExperienceCardDataConfig.getOnClick().invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionTipBoardExperienceCardComposable$lambda$0$0$4$0(g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, "");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionTipBoardExperienceCardComposable$lambda$0$0$6(e eVar, OrionTipBoardExperienceCardDataConfig orionTipBoardExperienceCardDataConfig, Function0 function0, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-1146939166, i, -1, "com.disney.wdpro.ma.orion.compose.ui.tipboard.OrionTipBoardExperienceCardComposable.<anonymous>.<anonymous>.<anonymous> (OrionTipBoardExperienceCardComposable.kt:82)");
            }
            float f = 16;
            e eVarR = p2.r(eVar, 0.0f, 0.0f, 0.0f, h.h(f), 7, (Object) null);
            d0 d0VarA = c0.a(j.a.k(), b2.e.a.k(), mVar, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            i0 i0VarF = mVar.f();
            e eVarE = c.e(mVar, eVarR);
            g.a aVar = g.k0;
            Function0 function0A = aVar.a();
            if (mVar.B() == null) {
                n1.h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarA, aVar.e());
            z4.b(mVarA, i0VarF, aVar.g());
            Function2 function2B = aVar.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, aVar.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            OrionTipBoardExperienceCardDetailsComposable(orionTipBoardExperienceCardDataConfig.getDetails(), function0, mVar, 0);
            mVar.s(266084147);
            Iterator<T> it = orionTipBoardExperienceCardDataConfig.getActionItems().iterator();
            while (it.hasNext()) {
                OrionTipBoardActionItemComposableKt.OrionTipBoardActionItemComposable(p2.r(e.a, h.h(f), h.h(8), h.h(f), 0.0f, 8, (Object) null), (OrionActionItemConfigurationModel) it.next(), mVar, 0, 0);
            }
            mVar.q();
            mVar.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionTipBoardExperienceCardComposable$lambda$1(e eVar, OrionTipBoardExperienceCardDataConfig orionTipBoardExperienceCardDataConfig, int i, int i2, m mVar, int i3) {
        OrionTipBoardExperienceCardComposable(eVar, orionTipBoardExperienceCardDataConfig, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void OrionTipBoardExperienceCardDetailsComposable(final OrionExperienceHeaderDetailsContentConfig orionExperienceHeaderDetailsContentConfig, Function0<Unit> function0, m mVar, final int i) {
        int i2;
        final Function0<Unit> function1;
        m mVar2;
        e eVar;
        m mVarA = mVar.A(1867062196);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(orionExperienceHeaderDetailsContentConfig) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(function0) ? 32 : 16;
        }
        if (mVarA.e((i2 & 19) != 18, i2 & 1)) {
            if (w.P()) {
                w.Y(1867062196, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.tipboard.OrionTipBoardExperienceCardDetailsComposable (OrionTipBoardExperienceCardComposable.kt:107)");
            }
            j jVar = j.a;
            j.f fVarH = jVar.h();
            b2.e.a aVar = b2.e.a;
            b2.e.c cVarL = aVar.l();
            e eVar2 = e.a;
            float f = 16;
            e eVarQ = p2.q(i3.h(eVar2, 0.0f, 1, (Object) null), h.h(f), h.h(f), h.h(f), h.h(6));
            Object objN = mVarA.N();
            m.a aVar2 = m.a;
            if (objN == aVar2.a()) {
                objN = l.a();
                mVarA.G(objN);
            }
            e eVarF = androidx.compose.foundation.z.f(eVarQ, (f0.m) objN, (e1) null, false, (String) null, g3.j.j(g3.j.b.a()), function0, 12, (Object) null);
            function1 = function0;
            Object objN2 = mVarA.N();
            if (objN2 == aVar2.a()) {
                objN2 = new Function1() { // from class: n00.t
                    public final Object invoke(Object obj) {
                        return OrionTipBoardExperienceCardComposableKt.OrionTipBoardExperienceCardDetailsComposable$lambda$1$0((g0) obj);
                    }
                };
                mVarA.G(objN2);
            }
            e eVarE = u.e(eVarF, true, (Function1) objN2);
            d0 d0VarB = c3.b(fVarH, cVarL, mVarA, 54);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            e eVarE2 = c.e(mVarA, eVarE);
            g.a aVar3 = g.k0;
            Function0 function0A = aVar3.a();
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
            z4.b(mVarA2, d0VarB, aVar3.e());
            z4.b(mVarA2, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE2, aVar3.f());
            g3 g3Var = g3.a;
            j.f fVarE = jVar.e();
            e eVarD = f3.d(g3Var, eVar2, 1.0f, false, 2, (Object) null);
            d0 d0VarA = c0.a(fVarE, aVar.k(), mVarA, 6);
            int iHashCode2 = Long.hashCode(n1.h.b(mVarA, 0));
            i0 i0VarF2 = mVarA.f();
            e eVarE3 = c.e(mVarA, eVarD);
            Function0 function0A2 = aVar3.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A2);
            } else {
                mVarA.g();
            }
            m mVarA3 = z4.a(mVarA);
            z4.b(mVarA3, d0VarA, aVar3.e());
            z4.b(mVarA3, i0VarF2, aVar3.g());
            Function2 function2B2 = aVar3.b();
            if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                mVarA3.G(Integer.valueOf(iHashCode2));
                mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA3, eVarE3, aVar3.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            mVarA.s(764435683);
            final String header = orionExperienceHeaderDetailsContentConfig.getHeader();
            j3.g3 headerStyle = orionExperienceHeaderDetailsContentConfig.getHeaderStyle();
            boolean zChanged = mVarA.changed(header);
            Object objN3 = mVarA.N();
            if (zChanged || objN3 == aVar2.a()) {
                objN3 = new Function1() { // from class: n00.u
                    public final Object invoke(Object obj) {
                        return OrionTipBoardExperienceCardComposableKt.OrionTipBoardExperienceCardDetailsComposable$lambda$2$0$0$0$0(header, (g0) obj);
                    }
                };
                mVarA.G(objN3);
            }
            oa.l(header, u.c(eVar2, (Function1) objN3), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, headerStyle, mVarA, 0, 0, 65532);
            Unit unit = Unit.INSTANCE;
            mVarA.q();
            if (orionExperienceHeaderDetailsContentConfig.getSubHeader().length() > 0) {
                mVarA.s(-2071948758);
                String subHeader = orionExperienceHeaderDetailsContentConfig.getSubHeader();
                j3.g3 subHeaderStyle = orionExperienceHeaderDetailsContentConfig.getSubHeaderStyle();
                e eVarR = p2.r(eVar2, 0.0f, h.h(2), 0.0f, 0.0f, 13, (Object) null);
                eVar = eVar2;
                boolean zP = mVarA.P(orionExperienceHeaderDetailsContentConfig);
                Object objN4 = mVarA.N();
                if (zP || objN4 == aVar2.a()) {
                    objN4 = new Function1() { // from class: n00.v
                        public final Object invoke(Object obj) {
                            return OrionTipBoardExperienceCardComposableKt.OrionTipBoardExperienceCardDetailsComposable$lambda$2$0$1$0(orionExperienceHeaderDetailsContentConfig, (g0) obj);
                        }
                    };
                    mVarA.G(objN4);
                }
                oa.l(subHeader, u.c(eVarR, (Function1) objN4), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, subHeaderStyle, mVarA, 0, 0, 65532);
            } else {
                eVar = eVar2;
                mVarA.s(-2078233388);
            }
            mVarA.q();
            TextWithAccessibility closedStatus = orionExperienceHeaderDetailsContentConfig.getClosedStatus();
            if (closedStatus == null) {
                mVarA.s(-2071544550);
            } else {
                mVarA.s(-2071544549);
                OrionTipBoardExperienceCardClosedStatusComposable(closedStatus, mVarA, 0);
            }
            mVarA.q();
            mVarA.i();
            l3.a(i3.w(eVar, h.h(f)), mVarA, 6);
            MAAssetComposableKt.MAAssetComposable(f2.e.a(i3.r(eVar, h.h(48)), o0.h.d(h.h(10))), new MAAssetType.MAImageAsset(orionExperienceHeaderDetailsContentConfig.getAssetType(), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null), (String) null, x2.h.a.a(), mVarA, 3072, 4);
            mVar2 = mVarA;
            mVar2.i();
            if (w.P()) {
                w.X();
            }
        } else {
            function1 = function0;
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: n00.w
                public final Object invoke(Object obj, Object obj2) {
                    return OrionTipBoardExperienceCardComposableKt.OrionTipBoardExperienceCardDetailsComposable$lambda$3(orionExperienceHeaderDetailsContentConfig, function1, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionTipBoardExperienceCardDetailsComposable$lambda$1$0(g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionTipBoardExperienceCardDetailsComposable$lambda$2$0$0$0$0(String str, g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        g3.d0.f0(g0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionTipBoardExperienceCardDetailsComposable$lambda$2$0$1$0(OrionExperienceHeaderDetailsContentConfig orionExperienceHeaderDetailsContentConfig, g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        g3.d0.f0(g0Var, orionExperienceHeaderDetailsContentConfig.getSubHeader());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionTipBoardExperienceCardDetailsComposable$lambda$3(OrionExperienceHeaderDetailsContentConfig orionExperienceHeaderDetailsContentConfig, Function0 function0, int i, m mVar, int i2) {
        OrionTipBoardExperienceCardDetailsComposable(orionExperienceHeaderDetailsContentConfig, function0, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void PreviewOrionTipBoardExperienceCardComposable(@NotNull final OrionTipBoardExperienceCardDataConfig orionTipBoardExperienceCardDataConfig, @Nullable m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(orionTipBoardExperienceCardDataConfig, MMEConstants.ML_MODEL);
        m mVarA = mVar.A(1192829269);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(orionTipBoardExperienceCardDataConfig) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(1192829269, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.tipboard.PreviewOrionTipBoardExperienceCardComposable (OrionTipBoardExperienceCardComposable.kt:240)");
            }
            OrionTipBoardExperienceCardComposable(null, orionTipBoardExperienceCardDataConfig, mVarA, (i2 << 3) & 112, 1);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: n00.n
                public final Object invoke(Object obj, Object obj2) {
                    return OrionTipBoardExperienceCardComposableKt.PreviewOrionTipBoardExperienceCardComposable$lambda$0(orionTipBoardExperienceCardDataConfig, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewOrionTipBoardExperienceCardComposable$lambda$0(OrionTipBoardExperienceCardDataConfig orionTipBoardExperienceCardDataConfig, int i, m mVar, int i2) {
        PreviewOrionTipBoardExperienceCardComposable(orionTipBoardExperienceCardDataConfig, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
