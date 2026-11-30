package com.disney.wdpro.ma.orion.compose.ui.review.detail;

import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.graphics.x1;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonComposableKt;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonConfiguration;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonIconConfiguration;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonTextContentConfiguration;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonType;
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
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u001a5\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u0019\u0010\u000b\u001a\u00020\u00062\b\b\u0001\u0010\n\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/MAReviewDetailCTAModel;", "reviewDetailCTAModel", "Lkotlin/Function1;", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/MAReviewDetailCTAAction;", "", "ctaAction", "MAReviewDetailCTAComposable", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/MAReviewDetailCTAModel;Lkotlin/jvm/functions/Function1;Ln1/m;II)V", "config", "Preview_MAReviewDetailCTAComposable", "(Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/MAReviewDetailCTAModel;Ln1/m;I)V", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nReviewDetailCTAComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReviewDetailCTAComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailCTAComposableKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,93:1\n113#2:94\n113#2:95\n113#2:132\n113#2:133\n113#2:134\n113#2:135\n113#2:136\n113#2:143\n113#2:144\n113#2:145\n113#2:146\n113#2:147\n113#2:148\n87#3:96\n85#3,8:97\n94#3:158\n80#4,6:105\n87#4,3:120\n90#4,2:129\n94#4:157\n391#5,9:111\n400#5:131\n401#5,2:155\n4360#6,6:123\n1282#7,6:137\n1282#7,6:149\n1282#7,6:159\n*S KotlinDebug\n*F\n+ 1 ReviewDetailCTAComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailCTAComposableKt\n*L\n33#1:94\n34#1:95\n44#1:132\n45#1:133\n46#1:134\n47#1:135\n48#1:136\n54#1:143\n61#1:144\n62#1:145\n63#1:146\n64#1:147\n65#1:148\n30#1:96\n30#1:97,8\n30#1:158\n30#1:105,6\n30#1:120,3\n30#1:129,2\n30#1:157\n30#1:111,9\n30#1:131\n30#1:155,2\n30#1:123,6\n39#1:137,6\n56#1:149,6\n90#1:159,6\n*E\n"})
public final class ReviewDetailCTAComposableKt {
    public static final void MAReviewDetailCTAComposable(@Nullable androidx.compose.ui.e eVar, @NotNull final MAReviewDetailCTAModel mAReviewDetailCTAModel, @NotNull final Function1<? super MAReviewDetailCTAAction, Unit> function1, @Nullable n1.m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        final androidx.compose.ui.e eVar3;
        Intrinsics.checkNotNullParameter(mAReviewDetailCTAModel, "reviewDetailCTAModel");
        Intrinsics.checkNotNullParameter(function1, "ctaAction");
        n1.m mVarA = mVar.A(-967784357);
        int i4 = i2 & 1;
        if (i4 != 0) {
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
            i3 |= mVarA.P(mAReviewDetailCTAModel) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.P(function1) ? 256 : Gestures.TYPE_LONG_PRESS;
        }
        int i5 = i3;
        if (mVarA.e((i5 & 147) != 146, i5 & 1)) {
            androidx.compose.ui.e eVar4 = i4 != 0 ? androidx.compose.ui.e.a : eVar2;
            if (n1.w.P()) {
                n1.w.Y(-967784357, i5, -1, "com.disney.wdpro.ma.orion.compose.ui.review.detail.MAReviewDetailCTAComposable (ReviewDetailCTAComposable.kt:28)");
            }
            androidx.compose.ui.e eVar5 = eVar4;
            float f = 16;
            androidx.compose.ui.e eVarN = p2.n(androidx.compose.foundation.h.d(eVar4, androidx.compose.ui.graphics.i0.b.k(), (x1) null, 2, (Object) null), x3.h.h(f));
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.r(x3.h.h(f)), b2.e.a.k(), mVarA, 6);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarN);
            z2.g.a aVar = z2.g.k0;
            Function0 function0A = aVar.a();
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
            z4.b(mVarA2, d0VarA, aVar.e());
            z4.b(mVarA2, i0VarF, aVar.g());
            Function2 function2B = aVar.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            androidx.compose.ui.e.a aVar2 = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarH = i3.h(aVar2, 0.0f, 1, (Object) null);
            MAHyperionButtonType.SECONDARY secondary = MAHyperionButtonType.SECONDARY.INSTANCE;
            boolean secondaryCTAEnabled = mAReviewDetailCTAModel.getSecondaryCTAEnabled();
            MAHyperionButtonTextContentConfiguration mAHyperionButtonTextContentConfiguration = new MAHyperionButtonTextContentConfiguration(mAReviewDetailCTAModel.getSecondaryCTAText().getText(), (MAHyperionTypography.HyperionFontWeight) null, 0, (n3.m) null, 14, (DefaultConstructorMarker) null);
            String accessibilityText = mAReviewDetailCTAModel.getSecondaryCTAText().getAccessibilityText();
            c1.f0 f0Var = c1.f0.a;
            float f2 = 0;
            float fH = x3.h.h(f2);
            float fH2 = x3.h.h(f2);
            float fH3 = x3.h.h(f2);
            float fH4 = x3.h.h(f2);
            float fH5 = x3.h.h(f2);
            int i6 = c1.f0.l;
            c1.g0 g0VarB = f0Var.b(fH, fH2, fH3, fH4, fH5, mVarA, (i6 << 15) | 28086, 0);
            int i7 = i5 & 896;
            boolean z = i7 == 256;
            Object objN = mVarA.N();
            if (z || objN == n1.m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.detail.b0
                    public final Object invoke() {
                        return ReviewDetailCTAComposableKt.MAReviewDetailCTAComposable$lambda$0$0$0(function1);
                    }
                };
                mVarA.G(objN);
            }
            int i8 = (MAHyperionButtonType.SECONDARY.$stable << 3) | 6;
            int i9 = MAHyperionButtonTextContentConfiguration.$stable;
            MAHyperionButtonComposableKt.MAHyperionButtonComposable(eVarH, secondary, (Function0) objN, secondaryCTAEnabled, (MAHyperionButtonConfiguration) null, accessibilityText, mAHyperionButtonTextContentConfiguration, (MAHyperionButtonIconConfiguration) null, 0L, g0VarB, mVarA, i8 | (i9 << 18), 400);
            androidx.compose.ui.e eVarR = p2.r(i3.h(aVar2, 0.0f, 1, (Object) null), 0.0f, 0.0f, 0.0f, x3.h.h(15), 7, (Object) null);
            MAHyperionButtonType.PRIMARY primary = MAHyperionButtonType.PRIMARY.INSTANCE;
            boolean primaryCTAEnabled = mAReviewDetailCTAModel.getPrimaryCTAEnabled();
            MAHyperionButtonTextContentConfiguration mAHyperionButtonTextContentConfiguration2 = new MAHyperionButtonTextContentConfiguration(mAReviewDetailCTAModel.getPrimaryCTAText().getText(), (MAHyperionTypography.HyperionFontWeight) null, 0, (n3.m) null, 14, (DefaultConstructorMarker) null);
            String accessibilityText2 = mAReviewDetailCTAModel.getPrimaryCTAText().getAccessibilityText();
            c1.g0 g0VarB2 = f0Var.b(x3.h.h(f2), x3.h.h(f2), x3.h.h(f2), x3.h.h(f2), x3.h.h(f2), mVarA, (i6 << 15) | 28086, 0);
            boolean z2 = i7 == 256;
            Object objN2 = mVarA.N();
            if (z2 || objN2 == n1.m.a.a()) {
                objN2 = new Function0() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.detail.c0
                    public final Object invoke() {
                        return ReviewDetailCTAComposableKt.MAReviewDetailCTAComposable$lambda$0$1$0(function1);
                    }
                };
                mVarA.G(objN2);
            }
            MAHyperionButtonComposableKt.MAHyperionButtonComposable(eVarR, primary, (Function0) objN2, primaryCTAEnabled, (MAHyperionButtonConfiguration) null, accessibilityText2, mAHyperionButtonTextContentConfiguration2, (MAHyperionButtonIconConfiguration) null, 0L, g0VarB2, mVarA, (MAHyperionButtonType.PRIMARY.$stable << 3) | 6 | (i9 << 18), 400);
            mVarA = mVarA;
            mVarA.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar3 = eVar5;
        } else {
            mVarA.n();
            eVar3 = eVar2;
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.detail.d0
                public final Object invoke(Object obj, Object obj2) {
                    return ReviewDetailCTAComposableKt.MAReviewDetailCTAComposable$lambda$1(eVar3, mAReviewDetailCTAModel, function1, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAReviewDetailCTAComposable$lambda$0$0$0(Function1 function1) {
        function1.invoke(MAReviewDetailCTAAction.SecondaryCTAAction.INSTANCE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAReviewDetailCTAComposable$lambda$0$1$0(Function1 function1) {
        function1.invoke(MAReviewDetailCTAAction.PrimaryCTAAction.INSTANCE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAReviewDetailCTAComposable$lambda$1(androidx.compose.ui.e eVar, MAReviewDetailCTAModel mAReviewDetailCTAModel, Function1 function1, int i, int i2, n1.m mVar, int i3) {
        MAReviewDetailCTAComposable(eVar, mAReviewDetailCTAModel, function1, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void Preview_MAReviewDetailCTAComposable(@NotNull MAReviewDetailCTAModel mAReviewDetailCTAModel, @Nullable n1.m mVar, final int i) {
        int i2;
        final MAReviewDetailCTAModel mAReviewDetailCTAModel2;
        Intrinsics.checkNotNullParameter(mAReviewDetailCTAModel, "config");
        n1.m mVarA = mVar.A(-66349028);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(mAReviewDetailCTAModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-66349028, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.review.detail.Preview_MAReviewDetailCTAComposable (ReviewDetailCTAComposable.kt:86)");
            }
            Object objN = mVarA.N();
            if (objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.detail.e0
                    public final Object invoke(Object obj) {
                        return ReviewDetailCTAComposableKt.Preview_MAReviewDetailCTAComposable$lambda$0$0((MAReviewDetailCTAAction) obj);
                    }
                };
                mVarA.G(objN);
            }
            mAReviewDetailCTAModel2 = mAReviewDetailCTAModel;
            MAReviewDetailCTAComposable(null, mAReviewDetailCTAModel2, (Function1) objN, mVarA, ((i2 << 3) & 112) | 384, 1);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mAReviewDetailCTAModel2 = mAReviewDetailCTAModel;
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.detail.f0
                public final Object invoke(Object obj, Object obj2) {
                    return ReviewDetailCTAComposableKt.Preview_MAReviewDetailCTAComposable$lambda$1(mAReviewDetailCTAModel2, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview_MAReviewDetailCTAComposable$lambda$0$0(MAReviewDetailCTAAction mAReviewDetailCTAAction) {
        Intrinsics.checkNotNullParameter(mAReviewDetailCTAAction, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview_MAReviewDetailCTAComposable$lambda$1(MAReviewDetailCTAModel mAReviewDetailCTAModel, int i, n1.m mVar, int i2) {
        Preview_MAReviewDetailCTAComposable(mAReviewDetailCTAModel, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
