package com.disney.wdpro.ma.jetpack.compose.composable.error_banner;

import androidx.compose.foundation.e1;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.x1;
import b1.y5;
import com.disney.wdpro.ma.jetpack.compose.common.MATextStyleConfig;
import com.disney.wdpro.ma.jetpack.compose.composable.assets.MAAssetComposableKt;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.google.ar.core.ImageMetadata;
import g3.z2;
import k1.d3;
import k1.k2;
import k1.q3;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import z.u2;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\u000b\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00072\u0006\u0010\n\u001a\u00020\tH\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a%\u0010\u000e\u001a\u00020\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u00072\u0006\u0010\n\u001a\u00020\tH\u0003¢\u0006\u0004\b\u000e\u0010\f\u001a'\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0019\u0010\u0018\u001a\u00020\u00042\b\b\u0001\u0010\u0017\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/jetpack/compose/composable/error_banner/MABannerConfig;", "maBannerConfig", "Landroidx/compose/ui/Modifier;", "modifier", "", "MAErrorBannerComposable", "(Lcom/disney/wdpro/ma/jetpack/compose/composable/error_banner/MABannerConfig;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Lkotlin/Function0;", "retryActionListener", "Lcom/disney/wdpro/ma/jetpack/compose/composable/error_banner/Visibility;", "isVisible", "RetryButtonComposable", "(Lkotlin/jvm/functions/Function0;Lcom/disney/wdpro/ma/jetpack/compose/composable/error_banner/Visibility;Landroidx/compose/runtime/Composer;I)V", "closeActionListener", "CloseButtonComposable", "Lcom/disney/wdpro/ma/jetpack/compose/common/MATextStyleConfig;", "title", "message", "Lu3/h;", "width", "TitleMessageComposable-TDGSqEk", "(Lcom/disney/wdpro/ma/jetpack/compose/common/MATextStyleConfig;Lcom/disney/wdpro/ma/jetpack/compose/common/MATextStyleConfig;FLandroidx/compose/runtime/Composer;I)V", "TitleMessageComposable", "data", "PreviewErrorBannerWithRetryComposable", "(Lcom/disney/wdpro/ma/jetpack/compose/composable/error_banner/MABannerConfig;Landroidx/compose/runtime/Composer;I)V", "ma-jetpack-compose_release"}, k = ImageMetadata.COLOR_CORRECTION_GAINS, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAErrorBannerComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAErrorBannerComposable.kt\ncom/disney/wdpro/ma/jetpack/compose/composable/error_banner/MAErrorBannerComposableKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,271:1\n1282#2,6:272\n1282#2,6:314\n1282#2,6:320\n1282#2,6:330\n1282#2,6:336\n1282#2,6:342\n1282#2,6:388\n1282#2,6:394\n70#3:278\n68#3,8:279\n77#3:329\n80#4,6:287\n87#4,3:302\n90#4,2:311\n94#4:328\n80#4,6:361\n87#4,3:376\n90#4,2:385\n94#4:402\n80#4,6:414\n87#4,3:429\n90#4,2:438\n80#4,6:454\n87#4,3:469\n90#4,2:478\n94#4:483\n94#4:487\n391#5,9:293\n400#5:313\n401#5,2:326\n391#5,9:367\n400#5:387\n401#5,2:400\n391#5,9:420\n400#5:440\n391#5,9:460\n400#5,3:480\n401#5,2:485\n4360#6,6:305\n4360#6,6:379\n4360#6,6:432\n4360#6,6:472\n113#7:348\n113#7:349\n113#7:350\n113#7:441\n113#7:442\n113#7:443\n113#7:444\n113#7:445\n113#7:446\n113#7:447\n87#8:351\n84#8,9:352\n94#8:403\n99#9:404\n96#9,9:405\n99#9,6:448\n106#9:484\n106#9:488\n*S KotlinDebug\n*F\n+ 1 MAErrorBannerComposable.kt\ncom/disney/wdpro/ma/jetpack/compose/composable/error_banner/MAErrorBannerComposableKt\n*L\n63#1:272,6\n81#1:314,6\n88#1:320,6\n136#1:330,6\n149#1:336,6\n171#1:342,6\n211#1:388,6\n227#1:394,6\n74#1:278\n74#1:279,8\n74#1:329\n74#1:287,6\n74#1:302,3\n74#1:311,2\n74#1:328\n192#1:361,6\n192#1:376,3\n192#1:385,2\n192#1:402\n95#1:414,6\n95#1:429,3\n95#1:438,2\n114#1:454,6\n114#1:469,3\n114#1:478,2\n114#1:483\n95#1:487\n74#1:293,9\n74#1:313\n74#1:326,2\n192#1:367,9\n192#1:387\n192#1:400,2\n95#1:420,9\n95#1:440\n114#1:460,9\n114#1:480,3\n95#1:485,2\n74#1:305,6\n192#1:379,6\n95#1:432,6\n114#1:472,6\n195#1:348\n196#1:349\n197#1:350\n102#1:441\n103#1:442\n106#1:443\n107#1:444\n117#1:445\n118#1:446\n119#1:447\n192#1:351\n192#1:352,9\n192#1:403\n95#1:404\n95#1:405,9\n114#1:448,6\n114#1:484\n95#1:488\n*E\n"})
public final class MAErrorBannerComposableKt {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void CloseButtonComposable(final Function0<Unit> function0, final Visibility visibility, Composer composer, final int i) throws NoWhenBranchMatchedException {
        int i2;
        Composer composerD = composer.D(-2098720655);
        if ((i & 6) == 0) {
            i2 = (composerD.R(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.changed(visibility) ? 32 : 16;
        }
        if (composerD.g((i2 & 19) != 18, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-2098720655, i2, -1, "com.disney.wdpro.ma.jetpack.compose.composable.error_banner.CloseButtonComposable (MAErrorBannerComposable.kt:164)");
            }
            Modifier.a aVar = Modifier.a;
            e0.m mVarA = e0.l.a();
            boolean z = ((i2 & 112) == 32) | ((i2 & 14) == 4);
            Object objO = composerD.O();
            if (z || objO == Composer.a.a()) {
                objO = new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.v
                    public final Object invoke() {
                        return MAErrorBannerComposableKt.CloseButtonComposable$lambda$0$0(visibility, function0);
                    }
                };
                composerD.I(objO);
            }
            MAAssetComposableKt.MAAssetComposable(androidx.compose.foundation.z.f(aVar, mVarA, (e1) null, false, (String) null, (d3.j) null, (Function0) objO, 28, (Object) null), new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue300", 28.0f, new MAColorType.MAHexColor("#FFFFFF")), null, 2, null), null, null, composerD, 0, 12);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.a0
                public final Object invoke(Object obj, Object obj2) {
                    return MAErrorBannerComposableKt.CloseButtonComposable$lambda$1(function0, visibility, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CloseButtonComposable$lambda$0$0(Visibility visibility, Function0 function0) {
        visibility.setValue(!visibility.getValue());
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit CloseButtonComposable$lambda$1(Function0 function0, Visibility visibility, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        CloseButtonComposable(function0, visibility, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0049  */
    /* JADX WARN: Code duplicated, block: B:25:0x004b  */
    /* JADX WARN: Code duplicated, block: B:28:0x0054 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0056  */
    /* JADX WARN: Code duplicated, block: B:30:0x0059  */
    /* JADX WARN: Code duplicated, block: B:33:0x0060  */
    /* JADX WARN: Code duplicated, block: B:36:0x0078  */
    /* JADX WARN: Code duplicated, block: B:38:0x007f  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:50:0x010e  */
    /* JADX WARN: Code duplicated, block: B:53:0x011a  */
    /* JADX WARN: Code duplicated, block: B:54:0x011e  */
    /* JADX WARN: Code duplicated, block: B:59:0x014b  */
    /* JADX WARN: Code duplicated, block: B:62:0x017f  */
    /* JADX WARN: Code duplicated, block: B:65:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:69:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:74:0x0201  */
    /* JADX WARN: Code duplicated, block: B:77:0x0214  */
    /* JADX WARN: Code duplicated, block: B:78:0x0218  */
    /* JADX WARN: Code duplicated, block: B:81:0x0222  */
    /* JADX WARN: Code duplicated, block: B:83:? A[RETURN, SYNTHETIC] */
    public static final void MAErrorBannerComposable(final MABannerConfig mABannerConfig, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        boolean z;
        final Modifier modifier3;
        d3 d3VarF;
        final Modifier modifier4;
        final Ref.ObjectRef objectRef;
        final Ref.ObjectRef objectRef2;
        Modifier modifierF;
        Object objO;
        Composer.a aVar;
        Modifier modifierJ;
        Modifier modifierD;
        int iHashCode;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        Object objO2;
        Object objO3;
        boolean z2;
        Object objO4;
        Intrinsics.checkNotNullParameter(mABannerConfig, "maBannerConfig");
        Composer composerD = composer.D(-934560194);
        if ((i & 6) == 0) {
            i3 = (composerD.changed(mABannerConfig) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 == 0) {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= composerD.changed(modifier2) ? 32 : 16;
            }
            i4 = i3;
            if ((i4 & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i4 & 1)) {
                if (i5 != 0) {
                    modifier4 = Modifier.a;
                } else {
                    modifier4 = modifier2;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-934560194, i4, -1, "com.disney.wdpro.ma.jetpack.compose.composable.error_banner.MAErrorBannerComposable (MAErrorBannerComposable.kt:50)");
                }
                objectRef = new Ref.ObjectRef();
                objectRef2 = new Ref.ObjectRef();
                if (mABannerConfig.getScreenContentInteractive()) {
                    modifierF = g3.h(modifier4, 0.0f, 1, (Object) null);
                } else {
                    modifierF = g3.f(modifier4, 0.0f, 1, (Object) null);
                }
                Modifier modifier5 = modifierF;
                androidx.compose.ui.graphics.i0.a aVar2 = androidx.compose.ui.graphics.i0.b;
                Modifier modifierD2 = androidx.compose.foundation.h.d(modifier5, aVar2.h(), (x1) null, 2, (Object) null);
                objO = composerD.O();
                aVar = Composer.a;
                if (objO == aVar.a()) {
                    objO = new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.h0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composerD.I(objO);
                }
                modifierJ = androidx.compose.foundation.z.j(modifierD2, false, (String) null, (d3.j) null, (e0.m) null, (Function0) objO, 14, (Object) null);
                modifierD = androidx.compose.foundation.h.d(modifier5, aVar2.h(), (x1) null, 2, (Object) null);
                if (mABannerConfig instanceof MABannerConfig.BannerMessageWithCloseORRetry) {
                    MABannerConfig.BannerMessageWithCloseORRetry bannerMessageWithCloseORRetry = (MABannerConfig.BannerMessageWithCloseORRetry) mABannerConfig;
                    objectRef.element = bannerMessageWithCloseORRetry.getClose();
                    objectRef2.element = bannerMessageWithCloseORRetry.getRetry();
                }
                if (!mABannerConfig.getShouldDismiss().getValue()) {
                    modifierJ = modifierD;
                }
                u2.d0 d0VarI = androidx.compose.foundation.layout.p.i(y1.e.a.b(), false);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                k1.c0 c0VarI = composerD.i();
                Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierJ);
                w2.g.a aVar3 = w2.g.y0;
                function0A = aVar3.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarI, aVar3.e());
                q3.b(composerA, c0VarI, aVar3.g());
                function2B = aVar3.b();
                if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE, aVar3.f());
                androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.a;
                boolean value = mABannerConfig.getShouldDismiss().getValue();
                u2 u2VarL = z.l.l(600, 0, z.g0.e(), 2, (Object) null);
                objO2 = composerD.O();
                if (objO2 == aVar.a()) {
                    objO2 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.i0
                        public final Object invoke(Object obj) {
                            return Integer.valueOf(MAErrorBannerComposableKt.MAErrorBannerComposable$lambda$1$0$0(((Integer) obj).intValue()));
                        }
                    };
                    composerD.I(objO2);
                }
                androidx.compose.animation.h hVarC = androidx.compose.animation.f.C(u2VarL, (Function1) objO2).c(androidx.compose.animation.f.o((z.h0) null, 0.0f, 3, (Object) null));
                u2 u2VarL2 = z.l.l(600, 0, z.g0.e(), 2, (Object) null);
                objO3 = composerD.O();
                if (objO3 == aVar.a()) {
                    objO3 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.w
                        public final Object invoke(Object obj) {
                            return Integer.valueOf(MAErrorBannerComposableKt.MAErrorBannerComposable$lambda$1$1$0(((Integer) obj).intValue()));
                        }
                    };
                    composerD.I(objO3);
                }
                modifier3 = modifier4;
                y.d.g(value, (Modifier) null, hVarC, androidx.compose.animation.f.H(u2VarL2, (Function1) objO3).c(androidx.compose.animation.f.q((z.h0) null, 0.0f, 3, (Object) null)), (String) null, s1.v.e(-471688544, true, new Function3() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.x
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return MAErrorBannerComposableKt.MAErrorBannerComposable$lambda$1$2(modifier4, objectRef2, objectRef, mABannerConfig, (y.e) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerD, 54), composerD, ImageMetadata.EDGE_MODE, 18);
                composerD.l();
                boolean value2 = mABannerConfig.getShouldDismiss().getValue();
                z2 = (i4 & 14) == 4;
                objO4 = composerD.O();
                if (z2 || objO4 == aVar.a()) {
                    objO4 = new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.y
                        public final Object invoke() {
                            return MAErrorBannerComposableKt.MAErrorBannerComposable$lambda$2$0(mABannerConfig);
                        }
                    };
                    composerD.I(objO4);
                }
                d.m.g(value2, (Function0) objO4, composerD, 0, 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            } else {
                composerD.r();
                modifier3 = modifier2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.z
                    public final Object invoke(Object obj, Object obj2) {
                        return MAErrorBannerComposableKt.MAErrorBannerComposable$lambda$3(mABannerConfig, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        modifier2 = modifier;
        i4 = i3;
        if ((i4 & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if (composerD.g(z, i4 & 1)) {
            if (i5 != 0) {
                modifier4 = Modifier.a;
            } else {
                modifier4 = modifier2;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-934560194, i4, -1, "com.disney.wdpro.ma.jetpack.compose.composable.error_banner.MAErrorBannerComposable (MAErrorBannerComposable.kt:50)");
            }
            objectRef = new Ref.ObjectRef();
            objectRef2 = new Ref.ObjectRef();
            if (mABannerConfig.getScreenContentInteractive()) {
                modifierF = g3.h(modifier4, 0.0f, 1, (Object) null);
            } else {
                modifierF = g3.f(modifier4, 0.0f, 1, (Object) null);
            }
            Modifier modifier6 = modifierF;
            androidx.compose.ui.graphics.i0.a aVar4 = androidx.compose.ui.graphics.i0.b;
            Modifier modifierD3 = androidx.compose.foundation.h.d(modifier6, aVar4.h(), (x1) null, 2, (Object) null);
            objO = composerD.O();
            aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.h0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerD.I(objO);
            }
            modifierJ = androidx.compose.foundation.z.j(modifierD3, false, (String) null, (d3.j) null, (e0.m) null, (Function0) objO, 14, (Object) null);
            modifierD = androidx.compose.foundation.h.d(modifier6, aVar4.h(), (x1) null, 2, (Object) null);
            if (mABannerConfig instanceof MABannerConfig.BannerMessageWithCloseORRetry) {
                MABannerConfig.BannerMessageWithCloseORRetry bannerMessageWithCloseORRetry2 = (MABannerConfig.BannerMessageWithCloseORRetry) mABannerConfig;
                objectRef.element = bannerMessageWithCloseORRetry2.getClose();
                objectRef2.element = bannerMessageWithCloseORRetry2.getRetry();
            }
            if (!mABannerConfig.getShouldDismiss().getValue()) {
                modifierJ = modifierD;
            }
            u2.d0 d0VarI2 = androidx.compose.foundation.layout.p.i(y1.e.a.b(), false);
            iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI2 = composerD.i();
            Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierJ);
            w2.g.a aVar5 = w2.g.y0;
            function0A = aVar5.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            composerA = q3.a(composerD);
            q3.b(composerA, d0VarI2, aVar5.e());
            q3.b(composerA, c0VarI2, aVar5.g());
            function2B = aVar5.b();
            if (composerA.C()) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            } else {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE2, aVar5.f());
            androidx.compose.foundation.layout.v vVar2 = androidx.compose.foundation.layout.v.a;
            boolean value3 = mABannerConfig.getShouldDismiss().getValue();
            u2 u2VarL3 = z.l.l(600, 0, z.g0.e(), 2, (Object) null);
            objO2 = composerD.O();
            if (objO2 == aVar.a()) {
                objO2 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.i0
                    public final Object invoke(Object obj) {
                        return Integer.valueOf(MAErrorBannerComposableKt.MAErrorBannerComposable$lambda$1$0$0(((Integer) obj).intValue()));
                    }
                };
                composerD.I(objO2);
            }
            androidx.compose.animation.h hVarC2 = androidx.compose.animation.f.C(u2VarL3, (Function1) objO2).c(androidx.compose.animation.f.o((z.h0) null, 0.0f, 3, (Object) null));
            u2 u2VarL4 = z.l.l(600, 0, z.g0.e(), 2, (Object) null);
            objO3 = composerD.O();
            if (objO3 == aVar.a()) {
                objO3 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.w
                    public final Object invoke(Object obj) {
                        return Integer.valueOf(MAErrorBannerComposableKt.MAErrorBannerComposable$lambda$1$1$0(((Integer) obj).intValue()));
                    }
                };
                composerD.I(objO3);
            }
            modifier3 = modifier4;
            y.d.g(value3, (Modifier) null, hVarC2, androidx.compose.animation.f.H(u2VarL4, (Function1) objO3).c(androidx.compose.animation.f.q((z.h0) null, 0.0f, 3, (Object) null)), (String) null, s1.v.e(-471688544, true, new Function3() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.x
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MAErrorBannerComposableKt.MAErrorBannerComposable$lambda$1$2(modifier4, objectRef2, objectRef, mABannerConfig, (y.e) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerD, 54), composerD, ImageMetadata.EDGE_MODE, 18);
            composerD.l();
            boolean value4 = mABannerConfig.getShouldDismiss().getValue();
            if ((i4 & 14) == 4) {
            }
            objO4 = composerD.O();
            if (z2) {
                objO4 = new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.y
                    public final Object invoke() {
                        return MAErrorBannerComposableKt.MAErrorBannerComposable$lambda$2$0(mABannerConfig);
                    }
                };
                composerD.I(objO4);
            } else {
                objO4 = new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.y
                    public final Object invoke() {
                        return MAErrorBannerComposableKt.MAErrorBannerComposable$lambda$2$0(mABannerConfig);
                    }
                };
                composerD.I(objO4);
            }
            d.m.g(value4, (Function0) objO4, composerD, 0, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
            modifier3 = modifier2;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.z
                public final Object invoke(Object obj, Object obj2) {
                    return MAErrorBannerComposableKt.MAErrorBannerComposable$lambda$3(mABannerConfig, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int MAErrorBannerComposable$lambda$1$0$0(int i) {
        return 600;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int MAErrorBannerComposable$lambda$1$1$0(int i) {
        return 600;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit MAErrorBannerComposable$lambda$1$2(Modifier modifier, Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, MABannerConfig mABannerConfig, y.e eVar, Composer composer, int i) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(eVar, "$this$AnimatedVisibility");
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-471688544, i, -1, "com.disney.wdpro.ma.jetpack.compose.composable.error_banner.MAErrorBannerComposable.<anonymous>.<anonymous> (MAErrorBannerComposable.kt:94)");
        }
        Modifier modifierD = androidx.compose.foundation.h.d(modifier, MAHyperionColors.INSTANCE.getBlue().getColor900(), (x1) null, 2, (Object) null);
        y1.e.a aVar = y1.e.a;
        y1.e.c cVarI = aVar.i();
        androidx.compose.foundation.layout.i iVar = androidx.compose.foundation.layout.i.a;
        u2.d0 d0VarB = b3.b(iVar.j(), cVarI, composer, 48);
        int iHashCode = Long.hashCode(k1.g.b(composer, 0));
        k1.c0 c0VarI = composer.i();
        Modifier modifierE = androidx.compose.ui.c.e(composer, modifierD);
        w2.g.a aVar2 = w2.g.y0;
        Function0 function0A = aVar2.a();
        if (composer.E() == null) {
            k1.g.d();
        }
        composer.n();
        if (composer.C()) {
            composer.V(function0A);
        } else {
            composer.j();
        }
        Composer composerA = q3.a(composer);
        q3.b(composerA, d0VarB, aVar2.e());
        q3.b(composerA, c0VarI, aVar2.g());
        Function2 function2B = aVar2.b();
        if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
            composerA.I(Integer.valueOf(iHashCode));
            composerA.e(Integer.valueOf(iHashCode), function2B);
        }
        q3.b(composerA, modifierE, aVar2.f());
        f3 f3Var = f3.a;
        androidx.compose.foundation.layout.i.f fVarF = iVar.f();
        float f = 28;
        float fH = u3.h.h(f);
        float fH2 = u3.h.h(290);
        if (objectRef.element != null && objectRef2.element != null) {
            fVarF = iVar.g();
            fH = u3.h.h(0);
            fH2 = u3.h.h(270);
        }
        m54TitleMessageComposableTDGSqEk(mABannerConfig.getTitle(), mABannerConfig.getMessage(), fH2, composer, 0);
        float f2 = 19;
        Modifier modifierH = g3.h(o2.q(modifier, u3.h.h(f), u3.h.h(f2), fH, u3.h.h(f2)), 0.0f, 1, (Object) null);
        u2.d0 d0VarB2 = b3.b(fVarF, aVar.i(), composer, 48);
        int iHashCode2 = Long.hashCode(k1.g.b(composer, 0));
        k1.c0 c0VarI2 = composer.i();
        Modifier modifierE2 = androidx.compose.ui.c.e(composer, modifierH);
        Function0 function0A2 = aVar2.a();
        if (composer.E() == null) {
            k1.g.d();
        }
        composer.n();
        if (composer.C()) {
            composer.V(function0A2);
        } else {
            composer.j();
        }
        Composer composerA2 = q3.a(composer);
        q3.b(composerA2, d0VarB2, aVar2.e());
        q3.b(composerA2, c0VarI2, aVar2.g());
        Function2 function2B2 = aVar2.b();
        if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
            composerA2.I(Integer.valueOf(iHashCode2));
            composerA2.e(Integer.valueOf(iHashCode2), function2B2);
        }
        q3.b(composerA2, modifierE2, aVar2.f());
        Function0 function0 = (Function0) objectRef.element;
        if (function0 == null) {
            composer.v(254207838);
        } else {
            composer.v(254207839);
            RetryButtonComposable(function0, mABannerConfig.getShouldDismiss(), composer, 0);
        }
        composer.t();
        Function0 function1 = (Function0) objectRef2.element;
        if (function1 == null) {
            composer.v(254350686);
        } else {
            composer.v(254350687);
            CloseButtonComposable(function1, mABannerConfig.getShouldDismiss(), composer, 0);
        }
        composer.t();
        composer.l();
        composer.l();
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAErrorBannerComposable$lambda$2$0(MABannerConfig mABannerConfig) {
        mABannerConfig.getShouldDismiss().setValue(!mABannerConfig.getShouldDismiss().getValue());
        mABannerConfig.getOnBackPress().invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAErrorBannerComposable$lambda$3(MABannerConfig mABannerConfig, Modifier modifier, int i, int i2, Composer composer, int i3) {
        MAErrorBannerComposable(mABannerConfig, modifier, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void PreviewErrorBannerWithRetryComposable(final MABannerConfig mABannerConfig, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(mABannerConfig, "data");
        Composer composerD = composer.D(-2062141503);
        if ((i & 6) == 0) {
            i2 = (composerD.changed(mABannerConfig) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerD.g((i2 & 3) != 2, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-2062141503, i2, -1, "com.disney.wdpro.ma.jetpack.compose.composable.error_banner.PreviewErrorBannerWithRetryComposable (MAErrorBannerComposable.kt:267)");
            }
            MAErrorBannerComposable(mABannerConfig, null, composerD, i2 & 14, 2);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.b0
                public final Object invoke(Object obj, Object obj2) {
                    return MAErrorBannerComposableKt.PreviewErrorBannerWithRetryComposable$lambda$0(mABannerConfig, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewErrorBannerWithRetryComposable$lambda$0(MABannerConfig mABannerConfig, int i, Composer composer, int i2) {
        PreviewErrorBannerWithRetryComposable(mABannerConfig, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void RetryButtonComposable(final Function0<Unit> function0, final Visibility visibility, Composer composer, final int i) throws NoWhenBranchMatchedException {
        int i2;
        Composer composerD = composer.D(-449627871);
        if ((i & 6) == 0) {
            i2 = (composerD.R(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.changed(visibility) ? 32 : 16;
        }
        if (composerD.g((i2 & 19) != 18, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-449627871, i2, -1, "com.disney.wdpro.ma.jetpack.compose.composable.error_banner.RetryButtonComposable (MAErrorBannerComposable.kt:142)");
            }
            Modifier.a aVar = Modifier.a;
            e0.m mVarA = e0.l.a();
            boolean z = ((i2 & 112) == 32) | ((i2 & 14) == 4);
            Object objO = composerD.O();
            if (z || objO == Composer.a.a()) {
                objO = new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.f0
                    public final Object invoke() {
                        return MAErrorBannerComposableKt.RetryButtonComposable$lambda$0$0(visibility, function0);
                    }
                };
                composerD.I(objO);
            }
            MAAssetComposableKt.MAAssetComposable(androidx.compose.foundation.z.f(aVar, mVarA, (e1) null, false, (String) null, (d3.j) null, (Function0) objO, 28, (Object) null), new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue321", 28.0f, new MAColorType.MAHexColor("#FFFFFF")), null, 2, null), null, null, composerD, 0, 12);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.g0
                public final Object invoke(Object obj, Object obj2) {
                    return MAErrorBannerComposableKt.RetryButtonComposable$lambda$1(function0, visibility, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RetryButtonComposable$lambda$0$0(Visibility visibility, Function0 function0) {
        visibility.setValue(!visibility.getValue());
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit RetryButtonComposable$lambda$1(Function0 function0, Visibility visibility, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        RetryButtonComposable(function0, visibility, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: TitleMessageComposable-TDGSqEk, reason: not valid java name */
    private static final void m54TitleMessageComposableTDGSqEk(final MATextStyleConfig mATextStyleConfig, final MATextStyleConfig mATextStyleConfig2, final float f, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerD = composer.D(-52853352);
        if ((i & 6) == 0) {
            i2 = (composerD.R(mATextStyleConfig) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.R(mATextStyleConfig2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerD.x(f) ? 256 : 128;
        }
        if (composerD.g((i2 & 147) != 146, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-52853352, i2, -1, "com.disney.wdpro.ma.jetpack.compose.composable.error_banner.TitleMessageComposable (MAErrorBannerComposable.kt:190)");
            }
            Modifier.a aVar = Modifier.a;
            float f2 = 19;
            Modifier modifierR = o2.r(aVar, u3.h.h(16), u3.h.h(f2), 0.0f, u3.h.h(f2), 4, (Object) null);
            u2.d0 d0VarA = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
            int iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierR);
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
            String text = mATextStyleConfig.getTextWithAccessibility().getText();
            int iM17getTextAligne0LSkKk = mATextStyleConfig.m17getTextAligne0LSkKk();
            z2 fontStyle = mATextStyleConfig.getFontStyle();
            Modifier modifierQ = o2.q(aVar, mATextStyleConfig.getPadding().m12getStartD9Ej5fM(), mATextStyleConfig.getPadding().m13getTopD9Ej5fM(), mATextStyleConfig.getPadding().m11getEndD9Ej5fM(), mATextStyleConfig.getPadding().m10getBottomD9Ej5fM());
            boolean zR = composerD.R(mATextStyleConfig);
            Object objO = composerD.O();
            if (zR || objO == Composer.a.a()) {
                objO = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.c0
                    public final Object invoke(Object obj) {
                        return MAErrorBannerComposableKt.TitleMessageComposable_TDGSqEk$lambda$0$0$0(mATextStyleConfig, (d3.f0) obj);
                    }
                };
                composerD.I(objO);
            }
            y5.l(text, d3.u.f(modifierQ, false, (Function1) objO, 1, (Object) null), 0L, 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, r3.j.h(iM17getTextAligne0LSkKk), 0L, 0, false, 0, 0, (Function1) null, fontStyle, composerD, 0, 0, 65020);
            String text2 = mATextStyleConfig2.getTextWithAccessibility().getText();
            int iM17getTextAligne0LSkKk2 = mATextStyleConfig2.m17getTextAligne0LSkKk();
            z2 fontStyle2 = mATextStyleConfig2.getFontStyle();
            Modifier modifierY = g3.y(o2.q(aVar, mATextStyleConfig2.getPadding().m12getStartD9Ej5fM(), mATextStyleConfig2.getPadding().m13getTopD9Ej5fM(), mATextStyleConfig2.getPadding().m11getEndD9Ej5fM(), mATextStyleConfig2.getPadding().m10getBottomD9Ej5fM()), 0.0f, f, 1, (Object) null);
            boolean zR2 = composerD.R(mATextStyleConfig2);
            Object objO2 = composerD.O();
            if (zR2 || objO2 == Composer.a.a()) {
                objO2 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.d0
                    public final Object invoke(Object obj) {
                        return MAErrorBannerComposableKt.TitleMessageComposable_TDGSqEk$lambda$0$1$0(mATextStyleConfig2, (d3.f0) obj);
                    }
                };
                composerD.I(objO2);
            }
            composer2 = composerD;
            y5.l(text2, d3.u.f(modifierY, false, (Function1) objO2, 1, (Object) null), 0L, 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, r3.j.h(iM17getTextAligne0LSkKk2), 0L, 0, false, 0, 0, (Function1) null, fontStyle2, composer2, 0, 0, 65020);
            composer2.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer2 = composerD;
            composer2.r();
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.e0
                public final Object invoke(Object obj, Object obj2) {
                    return MAErrorBannerComposableKt.TitleMessageComposable_TDGSqEk$lambda$1(mATextStyleConfig, mATextStyleConfig2, f, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TitleMessageComposable_TDGSqEk$lambda$0$0$0(MATextStyleConfig mATextStyleConfig, d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, mATextStyleConfig.getTextWithAccessibility().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TitleMessageComposable_TDGSqEk$lambda$0$1$0(MATextStyleConfig mATextStyleConfig, d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, mATextStyleConfig.getTextWithAccessibility().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TitleMessageComposable_TDGSqEk$lambda$1(MATextStyleConfig mATextStyleConfig, MATextStyleConfig mATextStyleConfig2, float f, int i, Composer composer, int i2) {
        m54TitleMessageComposableTDGSqEk(mATextStyleConfig, mATextStyleConfig2, f, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
