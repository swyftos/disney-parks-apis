package com.disney.wdpro.ma.orion.compose.ui.review.detail;

import androidx.compose.foundation.e1;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import c1.oa;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.api.v1.Defaults;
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
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u001ag\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u00042!\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004H\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u0019\u0010\u000e\u001a\u00020\t2\b\b\u0001\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/MAReviewDetailProductDisplayData;", "data", "Lkotlin/Function1;", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/OrderItemDetails;", "Lkotlin/ParameterName;", "name", "item", "", "onSeeImportantDetailsClicked", "onRemoveClicked", "MAReviewDetailProductsDisplayComposable", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/MAReviewDetailProductDisplayData;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ln1/m;II)V", "ReviewDetailProductsDisplayComposablePreview", "(Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/MAReviewDetailProductDisplayData;Ln1/m;I)V", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAReviewDetailProductsDisplayComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAReviewDetailProductsDisplayComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/review/detail/MAReviewDetailProductsDisplayComposableKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,189:1\n113#2:190\n113#2:191\n113#2:235\n113#2:242\n113#2:279\n113#2:320\n113#2:339\n87#3:192\n84#3,9:193\n94#3:365\n80#4,6:202\n87#4,3:217\n90#4,2:226\n80#4,6:252\n87#4,3:267\n90#4,2:276\n94#4:282\n80#4,6:293\n87#4,3:308\n90#4,2:317\n94#4:360\n94#4:364\n391#5,9:208\n400#5:228\n391#5,9:258\n400#5:278\n401#5,2:280\n391#5,9:299\n400#5:319\n401#5,2:358\n401#5,2:362\n4360#6,6:220\n4360#6,6:270\n4360#6,6:311\n1282#7,6:229\n1282#7,6:236\n1282#7,6:321\n1282#7,6:327\n1282#7,6:333\n1282#7,6:340\n1282#7,6:346\n1282#7,6:352\n1282#7,6:366\n1282#7,6:372\n99#8:243\n97#8,8:244\n106#8:283\n99#8:284\n97#8,8:285\n106#8:361\n*S KotlinDebug\n*F\n+ 1 MAReviewDetailProductsDisplayComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/review/detail/MAReviewDetailProductsDisplayComposableKt\n*L\n43#1:190\n44#1:191\n62#1:235\n78#1:242\n95#1:279\n114#1:320\n135#1:339\n40#1:192\n40#1:193,9\n40#1:365\n40#1:202,6\n40#1:217,3\n40#1:226,2\n75#1:252,6\n75#1:267,3\n75#1:276,2\n75#1:282\n107#1:293,6\n107#1:308,3\n107#1:317,2\n107#1:360\n40#1:364\n40#1:208,9\n40#1:228\n75#1:258,9\n75#1:278\n75#1:280,2\n107#1:299,9\n107#1:319\n107#1:358,2\n40#1:362,2\n40#1:220,6\n75#1:270,6\n107#1:311,6\n47#1:229,6\n64#1:236,6\n117#1:321,6\n116#1:327,6\n120#1:333,6\n138#1:340,6\n137#1:346,6\n141#1:352,6\n186#1:366,6\n187#1:372,6\n75#1:243\n75#1:244,8\n75#1:283\n107#1:284\n107#1:285,8\n107#1:361\n*E\n"})
public final class MAReviewDetailProductsDisplayComposableKt {
    public static final void MAReviewDetailProductsDisplayComposable(@Nullable androidx.compose.ui.e eVar, @NotNull final MAReviewDetailProductDisplayData mAReviewDetailProductDisplayData, @NotNull final Function1<? super OrderItemDetails, Unit> function1, @NotNull final Function1<? super OrderItemDetails, Unit> function2, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        n1.m mVar2;
        final androidx.compose.ui.e eVar2;
        Intrinsics.checkNotNullParameter(mAReviewDetailProductDisplayData, "data");
        Intrinsics.checkNotNullParameter(function1, "onSeeImportantDetailsClicked");
        Intrinsics.checkNotNullParameter(function2, "onRemoveClicked");
        n1.m mVarA = mVar.A(-545425824);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (mVarA.changed(eVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.P(mAReviewDetailProductDisplayData) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.P(function1) ? 256 : Gestures.TYPE_LONG_PRESS;
        }
        if ((i & 3072) == 0) {
            i3 |= mVarA.P(function2) ? 2048 : Defaults.RESPONSE_BODY_LIMIT;
        }
        if (mVarA.e((i3 & 1171) != 1170, i3 & 1)) {
            androidx.compose.ui.e eVar3 = i4 != 0 ? androidx.compose.ui.e.a : eVar;
            if (n1.w.P()) {
                n1.w.Y(-545425824, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.review.detail.MAReviewDetailProductsDisplayComposable (MAReviewDetailProductsDisplayComposable.kt:38)");
            }
            float f = 20;
            androidx.compose.ui.e eVarP = p2.p(p2.r(i3.h(eVar3, 0.0f, 1, (Object) null), 0.0f, x3.h.h(f), 0.0f, 0.0f, 13, (Object) null), x3.h.h(16), 0.0f, 2, (Object) null);
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
            androidx.compose.foundation.layout.j.m mVarK = jVar.k();
            b2.e.a aVar = b2.e.a;
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(mVarK, aVar.k(), mVarA, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarP);
            z2.g.a aVar2 = z2.g.k0;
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
            n1.m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarA, aVar2.e());
            z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar2.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            androidx.compose.ui.e.a aVar3 = androidx.compose.ui.e.a;
            boolean zP = mVarA.P(mAReviewDetailProductDisplayData);
            Object objN = mVarA.N();
            if (zP || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.detail.a
                    public final Object invoke(Object obj) {
                        return MAReviewDetailProductsDisplayComposableKt.MAReviewDetailProductsDisplayComposable$lambda$0$0$0(mAReviewDetailProductDisplayData, (g3.g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            androidx.compose.ui.e eVarF = g3.u.f(aVar3, false, (Function1) objN, 1, (Object) null);
            String text = mAReviewDetailProductDisplayData.getProductOptionsText().getText();
            androidx.compose.ui.e eVar4 = eVar3;
            MAHyperionTypography.Companion companion = MAHyperionTypography.Companion;
            MAHyperionTypography.HyperionFontWeight hyperionFontWeight = MAHyperionTypography.HyperionFontWeight.HEAVY_700;
            MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
            int i5 = i3;
            oa.l(text, eVarF, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight, 16, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (n3.m) null, 24, 8, (Object) null), mVarA, 0, 0, 65532);
            float f2 = 8;
            androidx.compose.ui.e eVarR = p2.r(aVar3, 0.0f, x3.h.h(f2), 0.0f, 0.0f, 13, (Object) null);
            boolean zP2 = mVarA.P(mAReviewDetailProductDisplayData);
            Object objN2 = mVarA.N();
            if (zP2 || objN2 == n1.m.a.a()) {
                objN2 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.detail.b
                    public final Object invoke(Object obj) {
                        return MAReviewDetailProductsDisplayComposableKt.MAReviewDetailProductsDisplayComposable$lambda$0$1$0(mAReviewDetailProductDisplayData, (g3.g0) obj);
                    }
                };
                mVarA.G(objN2);
            }
            oa.l(mAReviewDetailProductDisplayData.getValidDateLabel().getText(), g3.u.f(eVarR, false, (Function1) objN2, 1, (Object) null), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight, 14, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (n3.m) null, 21, 8, (Object) null), mVarA, 0, 0, 65532);
            androidx.compose.ui.e eVarR2 = p2.r(i3.h(aVar3, 0.0f, 1, (Object) null), 0.0f, x3.h.h(f2), 0.0f, 0.0f, 13, (Object) null);
            x2.d0 d0VarB = c3.b(jVar.h(), aVar.l(), mVarA, 6);
            int iHashCode2 = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF2 = mVarA.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA, eVarR2);
            Function0 function0A2 = aVar2.a();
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
            z4.b(mVarA3, d0VarB, aVar2.e());
            z4.b(mVarA3, i0VarF2, aVar2.g());
            Function2 function2B2 = aVar2.b();
            if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                mVarA3.G(Integer.valueOf(iHashCode2));
                mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA3, eVarE2, aVar2.f());
            g3 g3Var = g3.a;
            androidx.compose.ui.e eVarD = f3.d(g3Var, aVar3, 1.0f, false, 2, (Object) null);
            String guestNames = mAReviewDetailProductDisplayData.getGuestNames();
            MAHyperionTypography.HyperionFontWeight hyperionFontWeight2 = MAHyperionTypography.HyperionFontWeight.ROMAN_400;
            j3.g3 g3Var2 = MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight2, 14, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (n3.m) null, 21, 8, (Object) null);
            u3.j.a aVar4 = u3.j.b;
            oa.l(guestNames, eVarD, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(aVar4.f()), 0L, 0, false, 0, 0, (Function1) null, g3Var2, mVarA, 0, 0, 65020);
            oa.l(mAReviewDetailProductDisplayData.getOrderItemDetails().getSubTotalPrice(), g3Var.b(p2.r(aVar3, x3.h.h(f), 0.0f, 0.0f, 0.0f, 14, (Object) null), aVar.a()), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(aVar4.b()), 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight, 16, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (n3.m) null, 24, 8, (Object) null), mVarA, 0, 0, 65020);
            mVarA.i();
            androidx.compose.ui.e eVarH = i3.h(aVar3, 0.0f, 1, (Object) null);
            x2.d0 d0VarB2 = c3.b(jVar.h(), aVar.l(), mVarA, 6);
            int iHashCode3 = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF3 = mVarA.f();
            androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA, eVarH);
            Function0 function0A3 = aVar2.a();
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
            z4.b(mVarA4, d0VarB2, aVar2.e());
            z4.b(mVarA4, i0VarF3, aVar2.g());
            Function2 function2B3 = aVar2.b();
            if (mVarA4.z() || !Intrinsics.areEqual(mVarA4.N(), Integer.valueOf(iHashCode3))) {
                mVarA4.G(Integer.valueOf(iHashCode3));
                mVarA4.c(Integer.valueOf(iHashCode3), function2B3);
            }
            z4.b(mVarA4, eVarE3, aVar2.f());
            float f3 = 4;
            androidx.compose.ui.e eVarP2 = p2.p(aVar3, 0.0f, x3.h.h(f3), 1, (Object) null);
            Object objN3 = mVarA.N();
            n1.m.a aVar5 = n1.m.a;
            if (objN3 == aVar5.a()) {
                objN3 = f0.l.a();
                mVarA.G(objN3);
            }
            f0.m mVar3 = (f0.m) objN3;
            boolean zP3 = ((i5 & 896) == 256) | mVarA.P(mAReviewDetailProductDisplayData);
            Object objN4 = mVarA.N();
            if (zP3 || objN4 == aVar5.a()) {
                objN4 = new Function0() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.detail.c
                    public final Object invoke() {
                        return MAReviewDetailProductsDisplayComposableKt.MAReviewDetailProductsDisplayComposable$lambda$0$3$1$0(function1, mAReviewDetailProductDisplayData);
                    }
                };
                mVarA.G(objN4);
            }
            androidx.compose.ui.e eVarF2 = androidx.compose.foundation.z.f(eVarP2, mVar3, (e1) null, false, (String) null, (g3.j) null, (Function0) objN4, 28, (Object) null);
            boolean zP4 = mVarA.P(mAReviewDetailProductDisplayData);
            Object objN5 = mVarA.N();
            if (zP4 || objN5 == aVar5.a()) {
                objN5 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.detail.d
                    public final Object invoke(Object obj) {
                        return MAReviewDetailProductsDisplayComposableKt.MAReviewDetailProductsDisplayComposable$lambda$0$3$2$0(mAReviewDetailProductDisplayData, (g3.g0) obj);
                    }
                };
                mVarA.G(objN5);
            }
            oa.l(mAReviewDetailProductDisplayData.getImportantDetailsCTA().getText(), g3.u.c(eVarF2, (Function1) objN5), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(aVar4.f()), 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight2, 14, mAHyperionColors.getBlue().getColor700-0d7_KjU(), (n3.m) null, 21, 8, (Object) null), mVarA, 0, 0, 65020);
            androidx.compose.ui.e eVarP3 = p2.p(aVar3, 0.0f, x3.h.h(f3), 1, (Object) null);
            Object objN6 = mVarA.N();
            if (objN6 == aVar5.a()) {
                objN6 = f0.l.a();
                mVarA.G(objN6);
            }
            f0.m mVar4 = (f0.m) objN6;
            boolean zP5 = mVarA.P(mAReviewDetailProductDisplayData) | ((i5 & 7168) == 2048);
            Object objN7 = mVarA.N();
            if (zP5 || objN7 == aVar5.a()) {
                objN7 = new Function0() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.detail.e
                    public final Object invoke() {
                        return MAReviewDetailProductsDisplayComposableKt.MAReviewDetailProductsDisplayComposable$lambda$0$3$4$0(function2, mAReviewDetailProductDisplayData);
                    }
                };
                mVarA.G(objN7);
            }
            androidx.compose.ui.e eVarF3 = androidx.compose.foundation.z.f(eVarP3, mVar4, (e1) null, false, (String) null, (g3.j) null, (Function0) objN7, 28, (Object) null);
            boolean zP6 = mVarA.P(mAReviewDetailProductDisplayData);
            Object objN8 = mVarA.N();
            if (zP6 || objN8 == aVar5.a()) {
                objN8 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.detail.f
                    public final Object invoke(Object obj) {
                        return MAReviewDetailProductsDisplayComposableKt.MAReviewDetailProductsDisplayComposable$lambda$0$3$5$0(mAReviewDetailProductDisplayData, (g3.g0) obj);
                    }
                };
                mVarA.G(objN8);
            }
            mVar2 = mVarA;
            oa.l(mAReviewDetailProductDisplayData.getRemoveCTA().getText(), g3.u.c(eVarF3, (Function1) objN8), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(aVar4.b()), 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight, 14, mAHyperionColors.getBlue().getColor700-0d7_KjU(), (n3.m) null, 21, 8, (Object) null), mVar2, 0, 0, 65020);
            mVar2.i();
            mVar2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar2 = eVar4;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            eVar2 = eVar;
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.detail.g
                public final Object invoke(Object obj, Object obj2) {
                    return MAReviewDetailProductsDisplayComposableKt.MAReviewDetailProductsDisplayComposable$lambda$1(eVar2, mAReviewDetailProductDisplayData, function1, function2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAReviewDetailProductsDisplayComposable$lambda$0$0$0(MAReviewDetailProductDisplayData mAReviewDetailProductDisplayData, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.u(g0Var);
        g3.d0.f0(g0Var, mAReviewDetailProductDisplayData.getProductOptionsText().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAReviewDetailProductsDisplayComposable$lambda$0$1$0(MAReviewDetailProductDisplayData mAReviewDetailProductDisplayData, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, mAReviewDetailProductDisplayData.getValidDateLabel().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAReviewDetailProductsDisplayComposable$lambda$0$3$1$0(Function1 function1, MAReviewDetailProductDisplayData mAReviewDetailProductDisplayData) {
        function1.invoke(mAReviewDetailProductDisplayData.getOrderItemDetails());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAReviewDetailProductsDisplayComposable$lambda$0$3$2$0(MAReviewDetailProductDisplayData mAReviewDetailProductDisplayData, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        g3.d0.q0(g0Var, g3.j.b.a());
        g3.d0.f0(g0Var, mAReviewDetailProductDisplayData.getImportantDetailsCTA().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAReviewDetailProductsDisplayComposable$lambda$0$3$4$0(Function1 function1, MAReviewDetailProductDisplayData mAReviewDetailProductDisplayData) {
        function1.invoke(mAReviewDetailProductDisplayData.getOrderItemDetails());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAReviewDetailProductsDisplayComposable$lambda$0$3$5$0(MAReviewDetailProductDisplayData mAReviewDetailProductDisplayData, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        g3.d0.q0(g0Var, g3.j.b.a());
        g3.d0.f0(g0Var, mAReviewDetailProductDisplayData.getRemoveCTA().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAReviewDetailProductsDisplayComposable$lambda$1(androidx.compose.ui.e eVar, MAReviewDetailProductDisplayData mAReviewDetailProductDisplayData, Function1 function1, Function1 function2, int i, int i2, n1.m mVar, int i3) {
        MAReviewDetailProductsDisplayComposable(eVar, mAReviewDetailProductDisplayData, function1, function2, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void ReviewDetailProductsDisplayComposablePreview(@NotNull MAReviewDetailProductDisplayData mAReviewDetailProductDisplayData, @Nullable n1.m mVar, final int i) {
        int i2;
        final MAReviewDetailProductDisplayData mAReviewDetailProductDisplayData2;
        Intrinsics.checkNotNullParameter(mAReviewDetailProductDisplayData, "data");
        n1.m mVarA = mVar.A(-210714195);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(mAReviewDetailProductDisplayData) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-210714195, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.review.detail.ReviewDetailProductsDisplayComposablePreview (MAReviewDetailProductsDisplayComposable.kt:182)");
            }
            Object objN = mVarA.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.detail.h
                    public final Object invoke(Object obj) {
                        return MAReviewDetailProductsDisplayComposableKt.ReviewDetailProductsDisplayComposablePreview$lambda$0$0((OrderItemDetails) obj);
                    }
                };
                mVarA.G(objN);
            }
            Function1 function1 = (Function1) objN;
            Object objN2 = mVarA.N();
            if (objN2 == aVar.a()) {
                objN2 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.detail.i
                    public final Object invoke(Object obj) {
                        return MAReviewDetailProductsDisplayComposableKt.ReviewDetailProductsDisplayComposablePreview$lambda$1$0((OrderItemDetails) obj);
                    }
                };
                mVarA.G(objN2);
            }
            mAReviewDetailProductDisplayData2 = mAReviewDetailProductDisplayData;
            MAReviewDetailProductsDisplayComposable(null, mAReviewDetailProductDisplayData2, function1, (Function1) objN2, mVarA, ((i2 << 3) & 112) | 3456, 1);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mAReviewDetailProductDisplayData2 = mAReviewDetailProductDisplayData;
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.detail.j
                public final Object invoke(Object obj, Object obj2) {
                    return MAReviewDetailProductsDisplayComposableKt.ReviewDetailProductsDisplayComposablePreview$lambda$2(mAReviewDetailProductDisplayData2, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReviewDetailProductsDisplayComposablePreview$lambda$0$0(OrderItemDetails orderItemDetails) {
        Intrinsics.checkNotNullParameter(orderItemDetails, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReviewDetailProductsDisplayComposablePreview$lambda$1$0(OrderItemDetails orderItemDetails) {
        Intrinsics.checkNotNullParameter(orderItemDetails, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReviewDetailProductsDisplayComposablePreview$lambda$2(MAReviewDetailProductDisplayData mAReviewDetailProductDisplayData, int i, n1.m mVar, int i2) {
        ReviewDetailProductsDisplayComposablePreview(mAReviewDetailProductDisplayData, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
