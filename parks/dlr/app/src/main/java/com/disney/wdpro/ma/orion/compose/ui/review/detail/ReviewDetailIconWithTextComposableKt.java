package com.disney.wdpro.ma.orion.compose.ui.review.detail;

import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import c1.oa;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.orion.compose.ui.R;
import com.disney.wdpro.ma.orion.compose.ui.common.warning.OrionAssetWithBackgroundConfig;
import com.disney.wdpro.ma.orion.compose.ui.common.warning.OrionWarningMessageIconKt;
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
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0006\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0006\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/IconWithTextConfig;", "config", "", "ReviewDetailIconWithTextComposable", "(Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/IconWithTextConfig;Ln1/m;I)V", "data", "Preview_ReviewDetailIconWithTextComposable", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nReviewDetailIconWithTextComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReviewDetailIconWithTextComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailIconWithTextComposableKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,78:1\n113#2:79\n113#2:80\n113#2:124\n113#2:125\n99#3:81\n96#3,9:82\n106#3:129\n80#4,6:91\n87#4,3:106\n90#4,2:115\n94#4:128\n391#5,9:97\n400#5:117\n401#5,2:126\n4360#6,6:109\n1282#7,6:118\n*S KotlinDebug\n*F\n+ 1 ReviewDetailIconWithTextComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailIconWithTextComposableKt\n*L\n39#1:79\n40#1:80\n55#1:124\n56#1:125\n36#1:81\n36#1:82,9\n36#1:129\n36#1:91,6\n36#1:106,3\n36#1:115,2\n36#1:128\n36#1:97,9\n36#1:117\n36#1:126,2\n36#1:109,6\n51#1:118,6\n*E\n"})
public final class ReviewDetailIconWithTextComposableKt {
    public static final void Preview_ReviewDetailIconWithTextComposable(@NotNull final IconWithTextConfig iconWithTextConfig, @Nullable n1.m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(iconWithTextConfig, "data");
        n1.m mVarA = mVar.A(733324336);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(iconWithTextConfig) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(733324336, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.review.detail.Preview_ReviewDetailIconWithTextComposable (ReviewDetailIconWithTextComposable.kt:72)");
            }
            ReviewDetailIconWithTextComposable(iconWithTextConfig, mVarA, i2 & 14);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.detail.j0
                public final Object invoke(Object obj, Object obj2) {
                    return ReviewDetailIconWithTextComposableKt.Preview_ReviewDetailIconWithTextComposable$lambda$0(iconWithTextConfig, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview_ReviewDetailIconWithTextComposable$lambda$0(IconWithTextConfig iconWithTextConfig, int i, n1.m mVar, int i2) {
        Preview_ReviewDetailIconWithTextComposable(iconWithTextConfig, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void ReviewDetailIconWithTextComposable(@NotNull final IconWithTextConfig iconWithTextConfig, @Nullable n1.m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(iconWithTextConfig, "config");
        n1.m mVarA = mVar.A(-594497287);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(iconWithTextConfig) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-594497287, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.review.detail.ReviewDetailIconWithTextComposable (ReviewDetailIconWithTextComposable.kt:33)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarP = p2.p(p2.r(i3.h(aVar, 0.0f, 1, (Object) null), 0.0f, x3.h.h(20), 0.0f, 0.0f, 13, (Object) null), x3.h.h(16), 0.0f, 2, (Object) null);
            x2.d0 d0VarB = c3.b(androidx.compose.foundation.layout.j.a.j(), b2.e.a.l(), mVarA, 0);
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
            z4.b(mVarA2, d0VarB, aVar2.e());
            z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar2.f());
            g3 g3Var = g3.a;
            OrionWarningMessageIconKt.m276OrionAssetWithBackgroundComposable3JVO9M(e3.a.a(R.color.hyperion_violet_200, mVarA, 0), iconWithTextConfig.getIcon(), new OrionAssetWithBackgroundConfig(0.0f, 0.0f, 0.0f, 0.0f, null, 31, null), mVarA, 0);
            String text = iconWithTextConfig.getText().getText();
            boolean zP = mVarA.P(iconWithTextConfig);
            Object objN = mVarA.N();
            if (zP || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.detail.k0
                    public final Object invoke(Object obj) {
                        return ReviewDetailIconWithTextComposableKt.ReviewDetailIconWithTextComposable$lambda$0$0$0(iconWithTextConfig, (g3.g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            oa.l(text, p2.r(g3.u.f(aVar, false, (Function1) objN, 1, (Object) null), x3.h.h(8), x3.h.h(2), 0.0f, 0.0f, 12, (Object) null), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(u3.j.b.f()), 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 14, androidx.compose.ui.graphics.i0.b.a(), (n3.m) null, 21, 8, (Object) null), mVarA, 0, 0, 65020);
            mVarA = mVarA;
            mVarA.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.detail.l0
                public final Object invoke(Object obj, Object obj2) {
                    return ReviewDetailIconWithTextComposableKt.ReviewDetailIconWithTextComposable$lambda$1(iconWithTextConfig, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReviewDetailIconWithTextComposable$lambda$0$0$0(IconWithTextConfig iconWithTextConfig, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, iconWithTextConfig.getText().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReviewDetailIconWithTextComposable$lambda$1(IconWithTextConfig iconWithTextConfig, int i, n1.m mVar, int i2) {
        ReviewDetailIconWithTextComposable(iconWithTextConfig, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
