package com.disney.wdpro.ma.jetpack.compose.composable.error_banner;

import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.s2;
import androidx.compose.ui.graphics.x1;
import c1.j0;
import com.disney.wdpro.ma.jetpack.compose.common.MAPadding;
import com.disney.wdpro.ma.jetpack.compose.common.MATextStyleConfig;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import n1.b3;
import n1.w3;
import n1.z0;
import n1.z4;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0017\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u0007\u0010\u0006\u001a\u0017\u0010\b\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\b\u0010\u0006\u001a\u0017\u0010\t\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"", "ErrorBannerState", "(Ln1/m;I)V", "Lcom/disney/wdpro/ma/jetpack/compose/composable/error_banner/Visibility;", "isVisible", "messageBanner", "(Lcom/disney/wdpro/ma/jetpack/compose/composable/error_banner/Visibility;Ln1/m;I)V", "messageTitleBanner", "closeMessageBanner", "closeRetryMessageBanner", "ma-jetpack-compose_release"}, k = BERTags.INTEGER, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAErrorBannerComposableHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAErrorBannerComposableHelper.kt\ncom/disney/wdpro/ma/jetpack/compose/composable/error_banner/MAErrorBannerComposableHelperKt\n+ 2 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,211:1\n607#2:212\n604#2,6:213\n1282#3,3:219\n1285#3,3:223\n1282#3,6:226\n1282#3,6:232\n1282#3,6:238\n1282#3,6:244\n1282#3,6:287\n1282#3,6:293\n1282#3,6:299\n1282#3,6:305\n1282#3,6:315\n1282#3,6:322\n1282#3,6:329\n1282#3,6:336\n1282#3,6:342\n1282#3,6:348\n605#4:222\n87#5:250\n84#5,9:251\n94#5:314\n80#6,6:260\n87#6,3:275\n90#6,2:284\n94#6:313\n391#7,9:266\n400#7:286\n401#7,2:311\n4360#8,6:278\n113#9:321\n113#9:328\n113#9:335\n*S KotlinDebug\n*F\n+ 1 MAErrorBannerComposableHelper.kt\ncom/disney/wdpro/ma/jetpack/compose/composable/error_banner/MAErrorBannerComposableHelperKt\n*L\n29#1:212\n29#1:213,6\n29#1:219,3\n29#1:223,3\n30#1:226,6\n31#1:232,6\n32#1:238,6\n33#1:244,6\n38#1:287,6\n48#1:293,6\n58#1:299,6\n63#1:305,6\n95#1:315,6\n131#1:322,6\n167#1:329,6\n204#1:336,6\n206#1:342,6\n208#1:348,6\n29#1:222\n34#1:250\n34#1:251,9\n34#1:314\n34#1:260,6\n34#1:275,3\n34#1:284,2\n34#1:313\n34#1:266,9\n34#1:286\n34#1:311,2\n34#1:278,6\n115#1:321\n151#1:328\n188#1:335\n*E\n"})
public final class MAErrorBannerComposableHelperKt {
    public static final void ErrorBannerState(@Nullable n1.m mVar, final int i) {
        final Visibility visibility;
        n1.m mVarA = mVar.A(-778094069);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-778094069, i, -1, "com.disney.wdpro.ma.jetpack.compose.composable.error_banner.ErrorBannerState (MAErrorBannerComposableHelper.kt:27)");
            }
            Object objN = mVarA.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = z0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                mVarA.G(objN);
            }
            final p0 p0Var = (p0) objN;
            Object objN2 = mVarA.N();
            if (objN2 == aVar.a()) {
                objN2 = new Visibility(false);
                mVarA.G(objN2);
            }
            final Visibility visibility2 = (Visibility) objN2;
            Object objN3 = mVarA.N();
            if (objN3 == aVar.a()) {
                objN3 = new Visibility(false);
                mVarA.G(objN3);
            }
            final Visibility visibility3 = (Visibility) objN3;
            Object objN4 = mVarA.N();
            if (objN4 == aVar.a()) {
                objN4 = new Visibility(false);
                mVarA.G(objN4);
            }
            final Visibility visibility4 = (Visibility) objN4;
            Object objN5 = mVarA.N();
            if (objN5 == aVar.a()) {
                objN5 = new Visibility(false);
                mVarA.G(objN5);
            }
            Visibility visibility5 = (Visibility) objN5;
            b2.e.b bVarG = b2.e.a.g();
            androidx.compose.ui.e eVarF = i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null);
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), bVarG, mVarA, 48);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarF);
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
            boolean zP = mVarA.P(p0Var);
            Object objN6 = mVarA.N();
            if (zP || objN6 == aVar.a()) {
                objN6 = new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.n
                    public final Object invoke() {
                        return MAErrorBannerComposableHelperKt.ErrorBannerState$lambda$4$0$0(p0Var, visibility2);
                    }
                };
                mVarA.G(objN6);
            }
            ComposableSingletons$MAErrorBannerComposableHelperKt composableSingletons$MAErrorBannerComposableHelperKt = ComposableSingletons$MAErrorBannerComposableHelperKt.INSTANCE;
            j0.c((Function0) objN6, (androidx.compose.ui.e) null, false, (f0.m) null, (c1.g0) null, (x1) null, (androidx.compose.foundation.t) null, (c1.e0) null, (s2) null, composableSingletons$MAErrorBannerComposableHelperKt.getLambda$1622940133$ma_jetpack_compose_release(), mVarA, 805306368, 510);
            boolean zP2 = mVarA.P(p0Var);
            Object objN7 = mVarA.N();
            if (zP2 || objN7 == aVar.a()) {
                objN7 = new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.o
                    public final Object invoke() {
                        return MAErrorBannerComposableHelperKt.ErrorBannerState$lambda$4$1$0(p0Var, visibility3);
                    }
                };
                mVarA.G(objN7);
            }
            j0.c((Function0) objN7, (androidx.compose.ui.e) null, false, (f0.m) null, (c1.g0) null, (x1) null, (androidx.compose.foundation.t) null, (c1.e0) null, (s2) null, composableSingletons$MAErrorBannerComposableHelperKt.m247getLambda$501890354$ma_jetpack_compose_release(), mVarA, 805306368, 510);
            Object objN8 = mVarA.N();
            if (objN8 == aVar.a()) {
                objN8 = new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.p
                    public final Object invoke() {
                        return MAErrorBannerComposableHelperKt.ErrorBannerState$lambda$4$2$0(visibility4);
                    }
                };
                mVarA.G(objN8);
            }
            j0.c((Function0) objN8, (androidx.compose.ui.e) null, false, (f0.m) null, (c1.g0) null, (x1) null, (androidx.compose.foundation.t) null, (c1.e0) null, (s2) null, composableSingletons$MAErrorBannerComposableHelperKt.m245getLambda$1175957139$ma_jetpack_compose_release(), mVarA, 805306374, 510);
            boolean zP3 = mVarA.P(p0Var);
            Object objN9 = mVarA.N();
            if (zP3 || objN9 == aVar.a()) {
                visibility = visibility5;
                objN9 = new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.q
                    public final Object invoke() {
                        return MAErrorBannerComposableHelperKt.ErrorBannerState$lambda$4$3$0(p0Var, visibility);
                    }
                };
                mVarA.G(objN9);
            } else {
                visibility = visibility5;
            }
            j0.c((Function0) objN9, (androidx.compose.ui.e) null, false, (f0.m) null, (c1.g0) null, (x1) null, (androidx.compose.foundation.t) null, (c1.e0) null, (s2) null, composableSingletons$MAErrorBannerComposableHelperKt.m246getLambda$1850023924$ma_jetpack_compose_release(), mVarA, 805306368, 510);
            mVarA.i();
            messageBanner(visibility2, mVarA, 6);
            messageTitleBanner(visibility3, mVarA, 6);
            closeMessageBanner(visibility4, mVarA, 6);
            closeRetryMessageBanner(visibility, mVarA, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.r
                public final Object invoke(Object obj, Object obj2) {
                    return MAErrorBannerComposableHelperKt.ErrorBannerState$lambda$5(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ErrorBannerState$lambda$4$0$0(p0 p0Var, Visibility visibility) {
        kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new MAErrorBannerComposableHelperKt$ErrorBannerState$1$1$1$1(visibility, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ErrorBannerState$lambda$4$1$0(p0 p0Var, Visibility visibility) {
        kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new MAErrorBannerComposableHelperKt$ErrorBannerState$1$2$1$1(visibility, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ErrorBannerState$lambda$4$2$0(Visibility visibility) {
        visibility.setValue(!visibility.getValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ErrorBannerState$lambda$4$3$0(p0 p0Var, Visibility visibility) {
        kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new MAErrorBannerComposableHelperKt$ErrorBannerState$1$4$1$1(visibility, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ErrorBannerState$lambda$5(int i, n1.m mVar, int i2) {
        ErrorBannerState(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void closeMessageBanner(final Visibility visibility, n1.m mVar, final int i) {
        int i2;
        n1.m mVar2;
        n1.m mVarA = mVar.A(-1740434665);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(visibility) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1740434665, i2, -1, "com.disney.wdpro.ma.jetpack.compose.composable.error_banner.closeMessageBanner (MAErrorBannerComposableHelper.kt:135)");
            }
            TextWithAccessibility textWithAccessibility = new TextWithAccessibility("Something went wrong", (String) null, 2, (DefaultConstructorMarker) null);
            u3.j.a aVar = u3.j.b;
            int iF = aVar.f();
            MAHyperionTypography.Companion companion = MAHyperionTypography.INSTANCE;
            MAHyperionTypography.HyperionFontWeight hyperionFontWeight = MAHyperionTypography.HyperionFontWeight.BLACK_900;
            MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
            MATextStyleConfig mATextStyleConfig = new MATextStyleConfig(textWithAccessibility, iF, MAHyperionTypography.Companion.m276getTextStyleXOJAsU$default(companion, hyperionFontWeight, 16, mAHyperionColors.getSlate().getColor900(), null, 24, 8, null), new MAPadding(0.0f, x3.h.h(4), 0.0f, 0.0f, 13, null), null);
            MATextStyleConfig mATextStyleConfig2 = new MATextStyleConfig(new TextWithAccessibility("We’re unable to load your details. Please try again.", (String) null, 2, (DefaultConstructorMarker) null), aVar.f(), MAHyperionTypography.Companion.m276getTextStyleXOJAsU$default(companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 16, mAHyperionColors.getSlate().getColor400(), null, 24, 8, null), null, 8, null);
            Object objN = mVarA.N();
            if (objN == n1.m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.k
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVarA.G(objN);
            }
            mVar2 = mVarA;
            MAErrorBannerComposableKt.MAErrorBannerComposable(new MABannerConfig.BannerMessageWithCloseORRetry(mATextStyleConfig, mATextStyleConfig2, visibility, false, (Function0) objN, null, null, 104, null), null, mVar2, 0, 2);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.l
                public final Object invoke(Object obj, Object obj2) {
                    return MAErrorBannerComposableHelperKt.closeMessageBanner$lambda$1(visibility, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit closeMessageBanner$lambda$1(Visibility visibility, int i, n1.m mVar, int i2) {
        closeMessageBanner(visibility, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void closeRetryMessageBanner(final Visibility visibility, n1.m mVar, final int i) {
        int i2;
        n1.m mVar2;
        n1.m mVarA = mVar.A(-2021156317);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(visibility) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-2021156317, i2, -1, "com.disney.wdpro.ma.jetpack.compose.composable.error_banner.closeRetryMessageBanner (MAErrorBannerComposableHelper.kt:172)");
            }
            TextWithAccessibility textWithAccessibility = new TextWithAccessibility("Something went wrong", (String) null, 2, (DefaultConstructorMarker) null);
            u3.j.a aVar = u3.j.b;
            int iF = aVar.f();
            MAHyperionTypography.Companion companion = MAHyperionTypography.INSTANCE;
            MAHyperionTypography.HyperionFontWeight hyperionFontWeight = MAHyperionTypography.HyperionFontWeight.BLACK_900;
            MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
            MATextStyleConfig mATextStyleConfig = new MATextStyleConfig(textWithAccessibility, iF, MAHyperionTypography.Companion.m276getTextStyleXOJAsU$default(companion, hyperionFontWeight, 16, mAHyperionColors.getSlate().getColor900(), null, 24, 8, null), new MAPadding(0.0f, x3.h.h(4), 0.0f, 0.0f, 13, null), null);
            MATextStyleConfig mATextStyleConfig2 = new MATextStyleConfig(new TextWithAccessibility("We’re unable to load your details. Please try again.We’re unable to load your details. Please try again.We’re unable to load your details. Please try again.We’re unable to load your details. Please try again.We’re unable to load your details. Please try again.We’re unable to load your details. Please try again.We’re unable to load your details. Please try again.", (String) null, 2, (DefaultConstructorMarker) null), aVar.f(), MAHyperionTypography.Companion.m276getTextStyleXOJAsU$default(companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 16, mAHyperionColors.getSlate().getColor400(), null, 24, 8, null), null, 8, null);
            Object objN = mVarA.N();
            n1.m.a aVar2 = n1.m.a;
            if (objN == aVar2.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.u
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVarA.G(objN);
            }
            Function0 function0 = (Function0) objN;
            Object objN2 = mVarA.N();
            if (objN2 == aVar2.a()) {
                objN2 = new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.h
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVarA.G(objN2);
            }
            Function0 function1 = (Function0) objN2;
            Object objN3 = mVarA.N();
            if (objN3 == aVar2.a()) {
                objN3 = new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.i
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVarA.G(objN3);
            }
            mVar2 = mVarA;
            MAErrorBannerComposableKt.MAErrorBannerComposable(new MABannerConfig.BannerMessageWithCloseORRetry(mATextStyleConfig, mATextStyleConfig2, visibility, false, function0, function1, (Function0) objN3, 8, null), null, mVar2, 0, 2);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.j
                public final Object invoke(Object obj, Object obj2) {
                    return MAErrorBannerComposableHelperKt.closeRetryMessageBanner$lambda$3(visibility, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit closeRetryMessageBanner$lambda$3(Visibility visibility, int i, n1.m mVar, int i2) {
        closeRetryMessageBanner(visibility, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void messageBanner(final Visibility visibility, n1.m mVar, final int i) {
        int i2;
        n1.m mVarA = mVar.A(-2104262061);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(visibility) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-2104262061, i2, -1, "com.disney.wdpro.ma.jetpack.compose.composable.error_banner.messageBanner (MAErrorBannerComposableHelper.kt:78)");
            }
            MATextStyleConfig mATextStyleConfig = new MATextStyleConfig(new TextWithAccessibility("We’re unable to load your details. Please try again.", (String) null, 2, (DefaultConstructorMarker) null), u3.j.b.f(), MAHyperionTypography.Companion.m276getTextStyleXOJAsU$default(MAHyperionTypography.INSTANCE, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 16, MAHyperionColors.INSTANCE.getSlate().getColor400(), null, 24, 8, null), null, 8, null);
            Object objN = mVarA.N();
            if (objN == n1.m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.s
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVarA.G(objN);
            }
            MAErrorBannerComposableKt.MAErrorBannerComposable(new MABannerConfig.BannerMessage(null, mATextStyleConfig, visibility, false, (Function0) objN, 9, null), null, mVarA, 0, 2);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.t
                public final Object invoke(Object obj, Object obj2) {
                    return MAErrorBannerComposableHelperKt.messageBanner$lambda$1(visibility, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit messageBanner$lambda$1(Visibility visibility, int i, n1.m mVar, int i2) {
        messageBanner(visibility, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void messageTitleBanner(final Visibility visibility, n1.m mVar, final int i) {
        int i2;
        n1.m mVar2;
        n1.m mVarA = mVar.A(1268490169);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(visibility) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1268490169, i2, -1, "com.disney.wdpro.ma.jetpack.compose.composable.error_banner.messageTitleBanner (MAErrorBannerComposableHelper.kt:99)");
            }
            TextWithAccessibility textWithAccessibility = new TextWithAccessibility("Something went wrong", (String) null, 2, (DefaultConstructorMarker) null);
            u3.j.a aVar = u3.j.b;
            int iF = aVar.f();
            MAHyperionTypography.Companion companion = MAHyperionTypography.INSTANCE;
            MAHyperionTypography.HyperionFontWeight hyperionFontWeight = MAHyperionTypography.HyperionFontWeight.BLACK_900;
            MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
            MATextStyleConfig mATextStyleConfig = new MATextStyleConfig(textWithAccessibility, iF, MAHyperionTypography.Companion.m276getTextStyleXOJAsU$default(companion, hyperionFontWeight, 16, mAHyperionColors.getSlate().getColor900(), null, 24, 8, null), new MAPadding(0.0f, x3.h.h(4), 0.0f, 0.0f, 13, null), null);
            MATextStyleConfig mATextStyleConfig2 = new MATextStyleConfig(new TextWithAccessibility("We’re unable to load your details. Please try again.", (String) null, 2, (DefaultConstructorMarker) null), aVar.f(), MAHyperionTypography.Companion.m276getTextStyleXOJAsU$default(companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 16, mAHyperionColors.getSlate().getColor400(), null, 24, 8, null), null, 8, null);
            Object objN = mVarA.N();
            if (objN == n1.m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.g
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVarA.G(objN);
            }
            mVar2 = mVarA;
            MAErrorBannerComposableKt.MAErrorBannerComposable(new MABannerConfig.BannerMessage(mATextStyleConfig, mATextStyleConfig2, visibility, false, (Function0) objN, 8, null), null, mVar2, 0, 2);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.m
                public final Object invoke(Object obj, Object obj2) {
                    return MAErrorBannerComposableHelperKt.messageTitleBanner$lambda$1(visibility, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit messageTitleBanner$lambda$1(Visibility visibility, int i, n1.m mVar, int i2) {
        messageTitleBanner(visibility, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
