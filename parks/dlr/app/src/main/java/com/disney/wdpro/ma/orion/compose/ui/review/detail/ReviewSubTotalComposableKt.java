package com.disney.wdpro.ma.orion.compose.ui.review.detail;

import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import c1.oa;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTheme;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0005\u001a\u00020\u00022\b\b\u0001\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewSubTotalData;", "data", "", "ReviewSubTotalComposable", "(Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewSubTotalData;Ln1/m;I)V", "ReviewSubTotalComposablePreview", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nReviewSubTotalComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReviewSubTotalComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewSubTotalComposableKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,84:1\n113#2:85\n113#2:181\n87#3:86\n84#3,9:87\n94#3:226\n80#4,6:96\n87#4,3:111\n90#4,2:120\n80#4,6:138\n87#4,3:153\n90#4,2:162\n94#4:179\n80#4,6:192\n87#4,3:207\n90#4,2:216\n94#4:221\n94#4:225\n391#5,9:102\n400#5:122\n391#5,9:144\n400#5:164\n401#5,2:177\n391#5,9:198\n400#5,3:218\n401#5,2:223\n4360#6,6:114\n4360#6,6:156\n4360#6,6:210\n1282#7,6:123\n1282#7,6:165\n1282#7,6:171\n99#8:129\n97#8,8:130\n106#8:180\n99#8:182\n96#8,9:183\n106#8:222\n*S KotlinDebug\n*F\n+ 1 ReviewSubTotalComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewSubTotalComposableKt\n*L\n27#1:85\n59#1:181\n27#1:86\n27#1:87,9\n27#1:226\n27#1:96,6\n27#1:111,3\n27#1:120,2\n28#1:138,6\n28#1:153,3\n28#1:162,2\n28#1:179\n59#1:192,6\n59#1:207,3\n59#1:216,2\n59#1:221\n27#1:225\n27#1:102,9\n27#1:122\n28#1:144,9\n28#1:164\n28#1:177,2\n59#1:198,9\n59#1:218,3\n27#1:223,2\n27#1:114,6\n28#1:156,6\n59#1:210,6\n31#1:123,6\n38#1:165,6\n49#1:171,6\n28#1:129\n28#1:130,8\n28#1:180\n59#1:182\n59#1:183,9\n59#1:222\n*E\n"})
public final class ReviewSubTotalComposableKt {
    public static final void ReviewSubTotalComposable(@NotNull final ReviewSubTotalData reviewSubTotalData, @Nullable n1.m mVar, final int i) {
        int i2;
        n1.m mVar2;
        Intrinsics.checkNotNullParameter(reviewSubTotalData, "data");
        n1.m mVarA = mVar.A(1443766785);
        if ((i & 6) == 0) {
            i2 = i | (mVarA.P(reviewSubTotalData) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1443766785, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.review.detail.ReviewSubTotalComposable (ReviewSubTotalComposable.kt:25)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarO = p2.o(aVar, x3.h.h(16), x3.h.h(24));
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
            androidx.compose.foundation.layout.j.m mVarK = jVar.k();
            b2.e.a aVar2 = b2.e.a;
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(mVarK, aVar2.k(), mVarA, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarO);
            z2.g.a aVar3 = z2.g.k0;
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
            n1.m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarA, aVar3.e());
            z4.b(mVarA2, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar3.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            androidx.compose.ui.e eVarH = i3.h(aVar, 0.0f, 1, (Object) null);
            boolean zP = mVarA.P(reviewSubTotalData);
            Object objN = mVarA.N();
            if (zP || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.detail.n0
                    public final Object invoke(Object obj) {
                        return ReviewSubTotalComposableKt.ReviewSubTotalComposable$lambda$0$0$0(reviewSubTotalData, (g3.g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            androidx.compose.ui.e eVarE2 = g3.u.e(eVarH, true, (Function1) objN);
            x2.d0 d0VarB = c3.b(jVar.h(), aVar2.l(), mVarA, 6);
            int iHashCode2 = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF2 = mVarA.f();
            androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA, eVarE2);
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
            n1.m mVarA3 = z4.a(mVarA);
            z4.b(mVarA3, d0VarB, aVar3.e());
            z4.b(mVarA3, i0VarF2, aVar3.g());
            Function2 function2B2 = aVar3.b();
            if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                mVarA3.G(Integer.valueOf(iHashCode2));
                mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA3, eVarE3, aVar3.f());
            g3 g3Var = g3.a;
            String text = reviewSubTotalData.getSubtotalText().getText();
            Object objN2 = mVarA.N();
            n1.m.a aVar4 = n1.m.a;
            if (objN2 == aVar4.a()) {
                objN2 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.detail.o0
                    public final Object invoke(Object obj) {
                        return ReviewSubTotalComposableKt.ReviewSubTotalComposable$lambda$0$1$0$0((g3.g0) obj);
                    }
                };
                mVarA.G(objN2);
            }
            androidx.compose.ui.e eVarC = g3.u.c(aVar, (Function1) objN2);
            MAHyperionTheme mAHyperionTheme = MAHyperionTheme.INSTANCE;
            int i3 = MAHyperionTheme.$stable;
            MAHyperionTypography typography = mAHyperionTheme.getTypography(mVarA, i3);
            int i4 = MAHyperionTypography.$stable;
            j3.g3 avenirHeavy700 = typography.getAvenirHeavy700(mVarA, i4);
            MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
            oa.l(text, eVarC, mAHyperionColors.getSlate().getColor900-0d7_KjU(), x3.w.i(16), (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, x3.w.i(24), 0, false, 0, 0, (Function1) null, avenirHeavy700, mVarA, 3072, 6, 64496);
            String subtotalValue = reviewSubTotalData.getSubtotalValue();
            Object objN3 = mVarA.N();
            if (objN3 == aVar4.a()) {
                objN3 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.detail.p0
                    public final Object invoke(Object obj) {
                        return ReviewSubTotalComposableKt.ReviewSubTotalComposable$lambda$0$1$1$0((g3.g0) obj);
                    }
                };
                mVarA.G(objN3);
            }
            oa.l(subtotalValue, g3.u.c(aVar, (Function1) objN3), mAHyperionColors.getSlate().getColor900-0d7_KjU(), x3.w.i(16), (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, x3.w.i(24), 0, false, 0, 0, (Function1) null, mAHyperionTheme.getTypography(mVarA, i3).getAvenirHeavy700(mVarA, i4), mVarA, 3072, 6, 64496);
            mVarA.i();
            androidx.compose.ui.e eVarR = p2.r(aVar, 0.0f, x3.h.h(4), 0.0f, 0.0f, 13, (Object) null);
            x2.d0 d0VarB2 = c3.b(jVar.j(), aVar2.l(), mVarA, 0);
            int iHashCode3 = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF3 = mVarA.f();
            androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA, eVarR);
            Function0 function0A3 = aVar3.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A3);
            } else {
                mVarA.g();
            }
            n1.m mVarA4 = z4.a(mVarA);
            z4.b(mVarA4, d0VarB2, aVar3.e());
            z4.b(mVarA4, i0VarF3, aVar3.g());
            Function2 function2B3 = aVar3.b();
            if (mVarA4.z() || !Intrinsics.areEqual(mVarA4.N(), Integer.valueOf(iHashCode3))) {
                mVarA4.G(Integer.valueOf(iHashCode3));
                mVarA4.c(Integer.valueOf(iHashCode3), function2B3);
            }
            z4.b(mVarA4, eVarE4, aVar3.f());
            mVar2 = mVarA;
            oa.l(reviewSubTotalData.getDisclaimerText().getText(), (androidx.compose.ui.e) null, mAHyperionColors.getSlate().getColor900-0d7_KjU(), x3.w.i(14), (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, x3.w.i(21), 0, false, 0, 0, (Function1) null, mAHyperionTheme.getTypography(mVarA, i3).getAvenirRoman400(mVarA, i4), mVar2, 3072, 6, 64498);
            mVar2.i();
            mVar2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.detail.q0
                public final Object invoke(Object obj, Object obj2) {
                    return ReviewSubTotalComposableKt.ReviewSubTotalComposable$lambda$1(reviewSubTotalData, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReviewSubTotalComposable$lambda$0$0$0(ReviewSubTotalData reviewSubTotalData, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, reviewSubTotalData.getSubtotalText().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReviewSubTotalComposable$lambda$0$1$0$0(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReviewSubTotalComposable$lambda$0$1$1$0(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReviewSubTotalComposable$lambda$1(ReviewSubTotalData reviewSubTotalData, int i, n1.m mVar, int i2) {
        ReviewSubTotalComposable(reviewSubTotalData, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void ReviewSubTotalComposablePreview(@NotNull final ReviewSubTotalData reviewSubTotalData, @Nullable n1.m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(reviewSubTotalData, "data");
        n1.m mVarA = mVar.A(-399939749);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(reviewSubTotalData) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-399939749, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.review.detail.ReviewSubTotalComposablePreview (ReviewSubTotalComposable.kt:80)");
            }
            ReviewSubTotalComposable(reviewSubTotalData, mVarA, i2 & 14);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.detail.m0
                public final Object invoke(Object obj, Object obj2) {
                    return ReviewSubTotalComposableKt.ReviewSubTotalComposablePreview$lambda$0(reviewSubTotalData, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReviewSubTotalComposablePreview$lambda$0(ReviewSubTotalData reviewSubTotalData, int i, n1.m mVar, int i2) {
        ReviewSubTotalComposablePreview(reviewSubTotalData, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
