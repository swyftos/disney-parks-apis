package com.disney.wdpro.ma.jetpack.compose.composable.error_banner;

import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.r2;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.x1;
import com.disney.wdpro.ma.jetpack.compose.common.MAPadding;
import com.disney.wdpro.ma.jetpack.compose.common.MATextStyleConfig;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.google.ar.core.ImageMetadata;
import k1.d3;
import k1.k2;
import k1.q0;
import k1.q3;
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

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\r\u0010\u0000\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0002\u001a\u0015\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\u0003¢\u0006\u0002\u0010\u0006\u001a\u0015\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\u0003¢\u0006\u0002\u0010\u0006\u001a\u0015\u0010\b\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\u0003¢\u0006\u0002\u0010\u0006\u001a\u0015\u0010\t\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\u0003¢\u0006\u0002\u0010\u0006¨\u0006\n"}, d2 = {"ErrorBannerState", "", "(Landroidx/compose/runtime/Composer;I)V", "messageBanner", "isVisible", "Lcom/disney/wdpro/ma/jetpack/compose/composable/error_banner/Visibility;", "(Lcom/disney/wdpro/ma/jetpack/compose/composable/error_banner/Visibility;Landroidx/compose/runtime/Composer;I)V", "messageTitleBanner", "closeMessageBanner", "closeRetryMessageBanner", "ma-jetpack-compose_release"}, k = ImageMetadata.COLOR_CORRECTION_GAINS, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAErrorBannerComposableHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAErrorBannerComposableHelper.kt\ncom/disney/wdpro/ma/jetpack/compose/composable/error_banner/MAErrorBannerComposableHelperKt\n+ 2 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,211:1\n607#2:212\n604#2,6:213\n1282#3,3:219\n1285#3,3:223\n1282#3,6:226\n1282#3,6:232\n1282#3,6:238\n1282#3,6:244\n1282#3,6:287\n1282#3,6:293\n1282#3,6:299\n1282#3,6:305\n1282#3,6:315\n1282#3,6:322\n1282#3,6:329\n1282#3,6:336\n1282#3,6:342\n1282#3,6:348\n605#4:222\n87#5:250\n84#5,9:251\n94#5:314\n80#6,6:260\n87#6,3:275\n90#6,2:284\n94#6:313\n391#7,9:266\n400#7:286\n401#7,2:311\n4360#8,6:278\n113#9:321\n113#9:328\n113#9:335\n*S KotlinDebug\n*F\n+ 1 MAErrorBannerComposableHelper.kt\ncom/disney/wdpro/ma/jetpack/compose/composable/error_banner/MAErrorBannerComposableHelperKt\n*L\n29#1:212\n29#1:213,6\n29#1:219,3\n29#1:223,3\n30#1:226,6\n31#1:232,6\n32#1:238,6\n33#1:244,6\n38#1:287,6\n48#1:293,6\n58#1:299,6\n63#1:305,6\n95#1:315,6\n131#1:322,6\n167#1:329,6\n204#1:336,6\n206#1:342,6\n208#1:348,6\n29#1:222\n34#1:250\n34#1:251,9\n34#1:314\n34#1:260,6\n34#1:275,3\n34#1:284,2\n34#1:313\n34#1:266,9\n34#1:286\n34#1:311,2\n34#1:278,6\n115#1:321\n151#1:328\n188#1:335\n*E\n"})
public final class MAErrorBannerComposableHelperKt {
    public static final void ErrorBannerState(Composer composer, final int i) {
        final Visibility visibility;
        Composer composerD = composer.D(-778094069);
        if (composerD.g(i != 0, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-778094069, i, -1, "com.disney.wdpro.ma.jetpack.compose.composable.error_banner.ErrorBannerState (MAErrorBannerComposableHelper.kt:27)");
            }
            Object objO = composerD.O();
            Composer.a aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = q0.k(EmptyCoroutineContext.INSTANCE, composerD);
                composerD.I(objO);
            }
            final p0 p0Var = (p0) objO;
            Object objO2 = composerD.O();
            if (objO2 == aVar.a()) {
                objO2 = new Visibility(false);
                composerD.I(objO2);
            }
            final Visibility visibility2 = (Visibility) objO2;
            Object objO3 = composerD.O();
            if (objO3 == aVar.a()) {
                objO3 = new Visibility(false);
                composerD.I(objO3);
            }
            final Visibility visibility3 = (Visibility) objO3;
            Object objO4 = composerD.O();
            if (objO4 == aVar.a()) {
                objO4 = new Visibility(false);
                composerD.I(objO4);
            }
            final Visibility visibility4 = (Visibility) objO4;
            Object objO5 = composerD.O();
            if (objO5 == aVar.a()) {
                objO5 = new Visibility(false);
                composerD.I(objO5);
            }
            Visibility visibility5 = (Visibility) objO5;
            y1.e.b bVarG = y1.e.a.g();
            Modifier modifierF = g3.f(Modifier.a, 0.0f, 1, (Object) null);
            u2.d0 d0VarA = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), bVarG, composerD, 48);
            int iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierF);
            w2.g.a aVar2 = w2.g.y0;
            Function0 function0A = aVar2.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarA, aVar2.e());
            q3.b(composerA, c0VarI, aVar2.g());
            Function2 function2B = aVar2.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar2.f());
            androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
            boolean zR = composerD.R(p0Var);
            Object objO6 = composerD.O();
            if (zR || objO6 == aVar.a()) {
                objO6 = new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.n
                    public final Object invoke() {
                        return MAErrorBannerComposableHelperKt.ErrorBannerState$lambda$4$0$0(p0Var, visibility2);
                    }
                };
                composerD.I(objO6);
            }
            ComposableSingletons$MAErrorBannerComposableHelperKt composableSingletons$MAErrorBannerComposableHelperKt = ComposableSingletons$MAErrorBannerComposableHelperKt.INSTANCE;
            b1.b0.c((Function0) objO6, (Modifier) null, false, (e0.m) null, (b1.y) null, (x1) null, (androidx.compose.foundation.t) null, (b1.w) null, (r2) null, composableSingletons$MAErrorBannerComposableHelperKt.getLambda$1622940133$ma_jetpack_compose_release(), composerD, 805306368, 510);
            boolean zR2 = composerD.R(p0Var);
            Object objO7 = composerD.O();
            if (zR2 || objO7 == aVar.a()) {
                objO7 = new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.o
                    public final Object invoke() {
                        return MAErrorBannerComposableHelperKt.ErrorBannerState$lambda$4$1$0(p0Var, visibility3);
                    }
                };
                composerD.I(objO7);
            }
            b1.b0.c((Function0) objO7, (Modifier) null, false, (e0.m) null, (b1.y) null, (x1) null, (androidx.compose.foundation.t) null, (b1.w) null, (r2) null, composableSingletons$MAErrorBannerComposableHelperKt.m53getLambda$501890354$ma_jetpack_compose_release(), composerD, 805306368, 510);
            Object objO8 = composerD.O();
            if (objO8 == aVar.a()) {
                objO8 = new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.p
                    public final Object invoke() {
                        return MAErrorBannerComposableHelperKt.ErrorBannerState$lambda$4$2$0(visibility4);
                    }
                };
                composerD.I(objO8);
            }
            b1.b0.c((Function0) objO8, (Modifier) null, false, (e0.m) null, (b1.y) null, (x1) null, (androidx.compose.foundation.t) null, (b1.w) null, (r2) null, composableSingletons$MAErrorBannerComposableHelperKt.m51getLambda$1175957139$ma_jetpack_compose_release(), composerD, 805306374, 510);
            boolean zR3 = composerD.R(p0Var);
            Object objO9 = composerD.O();
            if (zR3 || objO9 == aVar.a()) {
                visibility = visibility5;
                objO9 = new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.q
                    public final Object invoke() {
                        return MAErrorBannerComposableHelperKt.ErrorBannerState$lambda$4$3$0(p0Var, visibility);
                    }
                };
                composerD.I(objO9);
            } else {
                visibility = visibility5;
            }
            b1.b0.c((Function0) objO9, (Modifier) null, false, (e0.m) null, (b1.y) null, (x1) null, (androidx.compose.foundation.t) null, (b1.w) null, (r2) null, composableSingletons$MAErrorBannerComposableHelperKt.m52getLambda$1850023924$ma_jetpack_compose_release(), composerD, 805306368, 510);
            composerD.l();
            messageBanner(visibility2, composerD, 6);
            messageTitleBanner(visibility3, composerD, 6);
            closeMessageBanner(visibility4, composerD, 6);
            closeRetryMessageBanner(visibility, composerD, 6);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.r
                public final Object invoke(Object obj, Object obj2) {
                    return MAErrorBannerComposableHelperKt.ErrorBannerState$lambda$5(i, (Composer) obj, ((Integer) obj2).intValue());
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
    public static final Unit ErrorBannerState$lambda$5(int i, Composer composer, int i2) {
        ErrorBannerState(composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void closeMessageBanner(final Visibility visibility, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerD = composer.D(-1740434665);
        if ((i & 6) == 0) {
            i2 = (composerD.changed(visibility) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerD.g((i2 & 3) != 2, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1740434665, i2, -1, "com.disney.wdpro.ma.jetpack.compose.composable.error_banner.closeMessageBanner (MAErrorBannerComposableHelper.kt:135)");
            }
            TextWithAccessibility textWithAccessibility = new TextWithAccessibility("Something went wrong", (String) null, 2, (DefaultConstructorMarker) null);
            r3.j.a aVar = r3.j.b;
            int iF = aVar.f();
            MAHyperionTypography.Companion companion = MAHyperionTypography.INSTANCE;
            MAHyperionTypography.HyperionFontWeight hyperionFontWeight = MAHyperionTypography.HyperionFontWeight.BLACK_900;
            MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
            MATextStyleConfig mATextStyleConfig = new MATextStyleConfig(textWithAccessibility, iF, MAHyperionTypography.Companion.m81getTextStyleXOJAsU$default(companion, hyperionFontWeight, 16, mAHyperionColors.getSlate().getColor900(), null, 24, 8, null), new MAPadding(0.0f, u3.h.h(4), 0.0f, 0.0f, 13, null), null);
            MATextStyleConfig mATextStyleConfig2 = new MATextStyleConfig(new TextWithAccessibility("We’re unable to load your details. Please try again.", (String) null, 2, (DefaultConstructorMarker) null), aVar.f(), MAHyperionTypography.Companion.m81getTextStyleXOJAsU$default(companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 16, mAHyperionColors.getSlate().getColor400(), null, 24, 8, null), null, 8, null);
            Object objO = composerD.O();
            if (objO == Composer.a.a()) {
                objO = new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.k
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerD.I(objO);
            }
            composer2 = composerD;
            MAErrorBannerComposableKt.MAErrorBannerComposable(new MABannerConfig.BannerMessageWithCloseORRetry(mATextStyleConfig, mATextStyleConfig2, visibility, false, (Function0) objO, null, null, 104, null), null, composer2, 0, 2);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer2 = composerD;
            composer2.r();
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.l
                public final Object invoke(Object obj, Object obj2) {
                    return MAErrorBannerComposableHelperKt.closeMessageBanner$lambda$1(visibility, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit closeMessageBanner$lambda$1(Visibility visibility, int i, Composer composer, int i2) {
        closeMessageBanner(visibility, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void closeRetryMessageBanner(final Visibility visibility, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerD = composer.D(-2021156317);
        if ((i & 6) == 0) {
            i2 = (composerD.changed(visibility) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerD.g((i2 & 3) != 2, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-2021156317, i2, -1, "com.disney.wdpro.ma.jetpack.compose.composable.error_banner.closeRetryMessageBanner (MAErrorBannerComposableHelper.kt:172)");
            }
            TextWithAccessibility textWithAccessibility = new TextWithAccessibility("Something went wrong", (String) null, 2, (DefaultConstructorMarker) null);
            r3.j.a aVar = r3.j.b;
            int iF = aVar.f();
            MAHyperionTypography.Companion companion = MAHyperionTypography.INSTANCE;
            MAHyperionTypography.HyperionFontWeight hyperionFontWeight = MAHyperionTypography.HyperionFontWeight.BLACK_900;
            MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
            MATextStyleConfig mATextStyleConfig = new MATextStyleConfig(textWithAccessibility, iF, MAHyperionTypography.Companion.m81getTextStyleXOJAsU$default(companion, hyperionFontWeight, 16, mAHyperionColors.getSlate().getColor900(), null, 24, 8, null), new MAPadding(0.0f, u3.h.h(4), 0.0f, 0.0f, 13, null), null);
            MATextStyleConfig mATextStyleConfig2 = new MATextStyleConfig(new TextWithAccessibility("We’re unable to load your details. Please try again.We’re unable to load your details. Please try again.We’re unable to load your details. Please try again.We’re unable to load your details. Please try again.We’re unable to load your details. Please try again.We’re unable to load your details. Please try again.We’re unable to load your details. Please try again.", (String) null, 2, (DefaultConstructorMarker) null), aVar.f(), MAHyperionTypography.Companion.m81getTextStyleXOJAsU$default(companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 16, mAHyperionColors.getSlate().getColor400(), null, 24, 8, null), null, 8, null);
            Object objO = composerD.O();
            Composer.a aVar2 = Composer.a;
            if (objO == aVar2.a()) {
                objO = new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.u
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerD.I(objO);
            }
            Function0 function0 = (Function0) objO;
            Object objO2 = composerD.O();
            if (objO2 == aVar2.a()) {
                objO2 = new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.h
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerD.I(objO2);
            }
            Function0 function1 = (Function0) objO2;
            Object objO3 = composerD.O();
            if (objO3 == aVar2.a()) {
                objO3 = new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.i
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerD.I(objO3);
            }
            composer2 = composerD;
            MAErrorBannerComposableKt.MAErrorBannerComposable(new MABannerConfig.BannerMessageWithCloseORRetry(mATextStyleConfig, mATextStyleConfig2, visibility, false, function0, function1, (Function0) objO3, 8, null), null, composer2, 0, 2);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer2 = composerD;
            composer2.r();
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.j
                public final Object invoke(Object obj, Object obj2) {
                    return MAErrorBannerComposableHelperKt.closeRetryMessageBanner$lambda$3(visibility, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit closeRetryMessageBanner$lambda$3(Visibility visibility, int i, Composer composer, int i2) {
        closeRetryMessageBanner(visibility, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void messageBanner(final Visibility visibility, Composer composer, final int i) {
        int i2;
        Composer composerD = composer.D(-2104262061);
        if ((i & 6) == 0) {
            i2 = (composerD.changed(visibility) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerD.g((i2 & 3) != 2, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-2104262061, i2, -1, "com.disney.wdpro.ma.jetpack.compose.composable.error_banner.messageBanner (MAErrorBannerComposableHelper.kt:78)");
            }
            MATextStyleConfig mATextStyleConfig = new MATextStyleConfig(new TextWithAccessibility("We’re unable to load your details. Please try again.", (String) null, 2, (DefaultConstructorMarker) null), r3.j.b.f(), MAHyperionTypography.Companion.m81getTextStyleXOJAsU$default(MAHyperionTypography.INSTANCE, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 16, MAHyperionColors.INSTANCE.getSlate().getColor400(), null, 24, 8, null), null, 8, null);
            Object objO = composerD.O();
            if (objO == Composer.a.a()) {
                objO = new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.s
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerD.I(objO);
            }
            MAErrorBannerComposableKt.MAErrorBannerComposable(new MABannerConfig.BannerMessage(null, mATextStyleConfig, visibility, false, (Function0) objO, 9, null), null, composerD, 0, 2);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.t
                public final Object invoke(Object obj, Object obj2) {
                    return MAErrorBannerComposableHelperKt.messageBanner$lambda$1(visibility, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit messageBanner$lambda$1(Visibility visibility, int i, Composer composer, int i2) {
        messageBanner(visibility, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void messageTitleBanner(final Visibility visibility, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerD = composer.D(1268490169);
        if ((i & 6) == 0) {
            i2 = (composerD.changed(visibility) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerD.g((i2 & 3) != 2, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1268490169, i2, -1, "com.disney.wdpro.ma.jetpack.compose.composable.error_banner.messageTitleBanner (MAErrorBannerComposableHelper.kt:99)");
            }
            TextWithAccessibility textWithAccessibility = new TextWithAccessibility("Something went wrong", (String) null, 2, (DefaultConstructorMarker) null);
            r3.j.a aVar = r3.j.b;
            int iF = aVar.f();
            MAHyperionTypography.Companion companion = MAHyperionTypography.INSTANCE;
            MAHyperionTypography.HyperionFontWeight hyperionFontWeight = MAHyperionTypography.HyperionFontWeight.BLACK_900;
            MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
            MATextStyleConfig mATextStyleConfig = new MATextStyleConfig(textWithAccessibility, iF, MAHyperionTypography.Companion.m81getTextStyleXOJAsU$default(companion, hyperionFontWeight, 16, mAHyperionColors.getSlate().getColor900(), null, 24, 8, null), new MAPadding(0.0f, u3.h.h(4), 0.0f, 0.0f, 13, null), null);
            MATextStyleConfig mATextStyleConfig2 = new MATextStyleConfig(new TextWithAccessibility("We’re unable to load your details. Please try again.", (String) null, 2, (DefaultConstructorMarker) null), aVar.f(), MAHyperionTypography.Companion.m81getTextStyleXOJAsU$default(companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 16, mAHyperionColors.getSlate().getColor400(), null, 24, 8, null), null, 8, null);
            Object objO = composerD.O();
            if (objO == Composer.a.a()) {
                objO = new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.g
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerD.I(objO);
            }
            composer2 = composerD;
            MAErrorBannerComposableKt.MAErrorBannerComposable(new MABannerConfig.BannerMessage(mATextStyleConfig, mATextStyleConfig2, visibility, false, (Function0) objO, 8, null), null, composer2, 0, 2);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer2 = composerD;
            composer2.r();
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.m
                public final Object invoke(Object obj, Object obj2) {
                    return MAErrorBannerComposableHelperKt.messageTitleBanner$lambda$1(visibility, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit messageTitleBanner$lambda$1(Visibility visibility, int i, Composer composer, int i2) {
        messageTitleBanner(visibility, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
