package com.disney.wdpro.ma.jetpack.compose.composable.error_banner;

import a0.v2;
import androidx.compose.foundation.e1;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.graphics.x1;
import c1.oa;
import com.disney.wdpro.ma.jetpack.compose.common.MATextStyleConfig;
import com.disney.wdpro.ma.jetpack.compose.composable.assets.MAAssetComposableKt;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import n1.z4;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\u000b\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00072\u0006\u0010\n\u001a\u00020\tH\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a%\u0010\u000e\u001a\u00020\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u00072\u0006\u0010\n\u001a\u00020\tH\u0003¢\u0006\u0004\b\u000e\u0010\f\u001a'\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0019\u0010\u0018\u001a\u00020\u00042\b\b\u0001\u0010\u0017\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/jetpack/compose/composable/error_banner/MABannerConfig;", "maBannerConfig", "Landroidx/compose/ui/e;", "modifier", "", "MAErrorBannerComposable", "(Lcom/disney/wdpro/ma/jetpack/compose/composable/error_banner/MABannerConfig;Landroidx/compose/ui/e;Ln1/m;II)V", "Lkotlin/Function0;", "retryActionListener", "Lcom/disney/wdpro/ma/jetpack/compose/composable/error_banner/Visibility;", "isVisible", "RetryButtonComposable", "(Lkotlin/jvm/functions/Function0;Lcom/disney/wdpro/ma/jetpack/compose/composable/error_banner/Visibility;Ln1/m;I)V", "closeActionListener", "CloseButtonComposable", "Lcom/disney/wdpro/ma/jetpack/compose/common/MATextStyleConfig;", "title", "message", "Lx3/h;", "width", "TitleMessageComposable-TDGSqEk", "(Lcom/disney/wdpro/ma/jetpack/compose/common/MATextStyleConfig;Lcom/disney/wdpro/ma/jetpack/compose/common/MATextStyleConfig;FLn1/m;I)V", "TitleMessageComposable", "data", "PreviewErrorBannerWithRetryComposable", "(Lcom/disney/wdpro/ma/jetpack/compose/composable/error_banner/MABannerConfig;Ln1/m;I)V", "ma-jetpack-compose_release"}, k = BERTags.INTEGER, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAErrorBannerComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAErrorBannerComposable.kt\ncom/disney/wdpro/ma/jetpack/compose/composable/error_banner/MAErrorBannerComposableKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,271:1\n1282#2,6:272\n1282#2,6:314\n1282#2,6:320\n1282#2,6:330\n1282#2,6:336\n1282#2,6:342\n1282#2,6:388\n1282#2,6:394\n70#3:278\n68#3,8:279\n77#3:329\n80#4,6:287\n87#4,3:302\n90#4,2:311\n94#4:328\n80#4,6:361\n87#4,3:376\n90#4,2:385\n94#4:402\n80#4,6:414\n87#4,3:429\n90#4,2:438\n80#4,6:454\n87#4,3:469\n90#4,2:478\n94#4:483\n94#4:487\n391#5,9:293\n400#5:313\n401#5,2:326\n391#5,9:367\n400#5:387\n401#5,2:400\n391#5,9:420\n400#5:440\n391#5,9:460\n400#5,3:480\n401#5,2:485\n4360#6,6:305\n4360#6,6:379\n4360#6,6:432\n4360#6,6:472\n113#7:348\n113#7:349\n113#7:350\n113#7:441\n113#7:442\n113#7:443\n113#7:444\n113#7:445\n113#7:446\n113#7:447\n87#8:351\n84#8,9:352\n94#8:403\n99#9:404\n96#9,9:405\n99#9,6:448\n106#9:484\n106#9:488\n*S KotlinDebug\n*F\n+ 1 MAErrorBannerComposable.kt\ncom/disney/wdpro/ma/jetpack/compose/composable/error_banner/MAErrorBannerComposableKt\n*L\n63#1:272,6\n81#1:314,6\n88#1:320,6\n136#1:330,6\n149#1:336,6\n171#1:342,6\n211#1:388,6\n227#1:394,6\n74#1:278\n74#1:279,8\n74#1:329\n74#1:287,6\n74#1:302,3\n74#1:311,2\n74#1:328\n192#1:361,6\n192#1:376,3\n192#1:385,2\n192#1:402\n95#1:414,6\n95#1:429,3\n95#1:438,2\n114#1:454,6\n114#1:469,3\n114#1:478,2\n114#1:483\n95#1:487\n74#1:293,9\n74#1:313\n74#1:326,2\n192#1:367,9\n192#1:387\n192#1:400,2\n95#1:420,9\n95#1:440\n114#1:460,9\n114#1:480,3\n95#1:485,2\n74#1:305,6\n192#1:379,6\n95#1:432,6\n114#1:472,6\n195#1:348\n196#1:349\n197#1:350\n102#1:441\n103#1:442\n106#1:443\n107#1:444\n117#1:445\n118#1:446\n119#1:447\n192#1:351\n192#1:352,9\n192#1:403\n95#1:404\n95#1:405,9\n114#1:448,6\n114#1:484\n95#1:488\n*E\n"})
public final class MAErrorBannerComposableKt {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void CloseButtonComposable(final Function0<Unit> function0, final Visibility visibility, n1.m mVar, final int i) throws NoWhenBranchMatchedException {
        int i2;
        n1.m mVarA = mVar.A(-2098720655);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.changed(visibility) ? 32 : 16;
        }
        if (mVarA.e((i2 & 19) != 18, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-2098720655, i2, -1, "com.disney.wdpro.ma.jetpack.compose.composable.error_banner.CloseButtonComposable (MAErrorBannerComposable.kt:164)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            f0.m mVarA2 = f0.l.a();
            boolean z = ((i2 & 112) == 32) | ((i2 & 14) == 4);
            Object objN = mVarA.N();
            if (z || objN == n1.m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.v
                    public final Object invoke() {
                        return MAErrorBannerComposableKt.CloseButtonComposable$lambda$0$0(visibility, function0);
                    }
                };
                mVarA.G(objN);
            }
            MAAssetComposableKt.MAAssetComposable(androidx.compose.foundation.z.f(aVar, mVarA2, (e1) null, false, (String) null, (g3.j) null, (Function0) objN, 28, (Object) null), new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue300", 28.0f, new MAColorType.MAHexColor("#FFFFFF")), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null), null, null, mVarA, 0, 12);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.a0
                public final Object invoke(Object obj, Object obj2) {
                    return MAErrorBannerComposableKt.CloseButtonComposable$lambda$1(function0, visibility, i, (n1.m) obj, ((Integer) obj2).intValue());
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
    public static final Unit CloseButtonComposable$lambda$1(Function0 function0, Visibility visibility, int i, n1.m mVar, int i2) throws NoWhenBranchMatchedException {
        CloseButtonComposable(function0, visibility, mVar, b3.a(i | 1));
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
    public static final void MAErrorBannerComposable(@NotNull final MABannerConfig mABannerConfig, @Nullable androidx.compose.ui.e eVar, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        androidx.compose.ui.e eVar2;
        int i4;
        boolean z;
        final androidx.compose.ui.e eVar3;
        w3 w3VarC;
        final androidx.compose.ui.e eVar4;
        final Ref.ObjectRef objectRef;
        final Ref.ObjectRef objectRef2;
        androidx.compose.ui.e eVarF;
        Object objN;
        n1.m.a aVar;
        androidx.compose.ui.e eVarJ;
        androidx.compose.ui.e eVarD;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        Object objN2;
        Object objN3;
        boolean z2;
        Object objN4;
        Intrinsics.checkNotNullParameter(mABannerConfig, "maBannerConfig");
        n1.m mVarA2 = mVar.A(-934560194);
        if ((i & 6) == 0) {
            i3 = (mVarA2.changed(mABannerConfig) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 == 0) {
            if ((i & 48) == 0) {
                eVar2 = eVar;
                i3 |= mVarA2.changed(eVar2) ? 32 : 16;
            }
            i4 = i3;
            if ((i4 & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA2.e(z, i4 & 1)) {
                if (i5 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (n1.w.P()) {
                    n1.w.Y(-934560194, i4, -1, "com.disney.wdpro.ma.jetpack.compose.composable.error_banner.MAErrorBannerComposable (MAErrorBannerComposable.kt:50)");
                }
                objectRef = new Ref.ObjectRef();
                objectRef2 = new Ref.ObjectRef();
                if (mABannerConfig.getScreenContentInteractive()) {
                    eVarF = i3.h(eVar4, 0.0f, 1, (Object) null);
                } else {
                    eVarF = i3.f(eVar4, 0.0f, 1, (Object) null);
                }
                androidx.compose.ui.e eVar5 = eVarF;
                androidx.compose.ui.graphics.i0.a aVar2 = androidx.compose.ui.graphics.i0.b;
                androidx.compose.ui.e eVarD2 = androidx.compose.foundation.h.d(eVar5, aVar2.i(), (x1) null, 2, (Object) null);
                objN = mVarA2.N();
                aVar = n1.m.a;
                if (objN == aVar.a()) {
                    objN = new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.h0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    mVarA2.G(objN);
                }
                eVarJ = androidx.compose.foundation.z.j(eVarD2, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN, 14, (Object) null);
                eVarD = androidx.compose.foundation.h.d(eVar5, aVar2.i(), (x1) null, 2, (Object) null);
                if (mABannerConfig instanceof MABannerConfig.BannerMessageWithCloseORRetry) {
                    MABannerConfig.BannerMessageWithCloseORRetry bannerMessageWithCloseORRetry = (MABannerConfig.BannerMessageWithCloseORRetry) mABannerConfig;
                    objectRef.element = bannerMessageWithCloseORRetry.getClose();
                    objectRef2.element = bannerMessageWithCloseORRetry.getRetry();
                }
                if (!mABannerConfig.getShouldDismiss().getValue()) {
                    eVarJ = eVarD;
                }
                x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(b2.e.a.b(), false);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                n1.i0 i0VarF = mVarA2.f();
                androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA2, eVarJ);
                z2.g.a aVar3 = z2.g.k0;
                function0A = aVar3.a();
                if (mVarA2.B() == null) {
                    n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.z()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarI, aVar3.e());
                z4.b(mVarA, i0VarF, aVar3.g());
                function2B = aVar3.b();
                if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE, aVar3.f());
                androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
                boolean value = mABannerConfig.getShouldDismiss().getValue();
                v2 v2VarL = a0.l.l(600, 0, a0.g0.e(), 2, (Object) null);
                objN2 = mVarA2.N();
                if (objN2 == aVar.a()) {
                    objN2 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.i0
                        public final Object invoke(Object obj) {
                            return Integer.valueOf(MAErrorBannerComposableKt.MAErrorBannerComposable$lambda$1$0$0(((Integer) obj).intValue()));
                        }
                    };
                    mVarA2.G(objN2);
                }
                androidx.compose.animation.h hVarC = androidx.compose.animation.f.C(v2VarL, (Function1) objN2).c(androidx.compose.animation.f.o((a0.h0) null, 0.0f, 3, (Object) null));
                v2 v2VarL2 = a0.l.l(600, 0, a0.g0.e(), 2, (Object) null);
                objN3 = mVarA2.N();
                if (objN3 == aVar.a()) {
                    objN3 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.w
                        public final Object invoke(Object obj) {
                            return Integer.valueOf(MAErrorBannerComposableKt.MAErrorBannerComposable$lambda$1$1$0(((Integer) obj).intValue()));
                        }
                    };
                    mVarA2.G(objN3);
                }
                eVar3 = eVar4;
                z.d.g(value, (androidx.compose.ui.e) null, hVarC, androidx.compose.animation.f.H(v2VarL2, (Function1) objN3).c(androidx.compose.animation.f.q((a0.h0) null, 0.0f, 3, (Object) null)), (String) null, v1.v.e(-471688544, true, new Function3() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.x
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return MAErrorBannerComposableKt.MAErrorBannerComposable$lambda$1$2(eVar4, objectRef2, objectRef, mABannerConfig, (z.e) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA2, 54), mVarA2, 196608, 18);
                mVarA2.i();
                boolean value2 = mABannerConfig.getShouldDismiss().getValue();
                z2 = (i4 & 14) == 4;
                objN4 = mVarA2.N();
                if (z2 || objN4 == aVar.a()) {
                    objN4 = new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.y
                        public final Object invoke() {
                            return MAErrorBannerComposableKt.MAErrorBannerComposable$lambda$2$0(mABannerConfig);
                        }
                    };
                    mVarA2.G(objN4);
                }
                d.m.g(value2, (Function0) objN4, mVarA2, 0, 0);
                if (n1.w.P()) {
                    n1.w.X();
                }
            } else {
                mVarA2.n();
                eVar3 = eVar2;
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.z
                    public final Object invoke(Object obj, Object obj2) {
                        return MAErrorBannerComposableKt.MAErrorBannerComposable$lambda$3(mABannerConfig, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        eVar2 = eVar;
        i4 = i3;
        if ((i4 & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA2.e(z, i4 & 1)) {
            if (i5 != 0) {
                eVar4 = androidx.compose.ui.e.a;
            } else {
                eVar4 = eVar2;
            }
            if (n1.w.P()) {
                n1.w.Y(-934560194, i4, -1, "com.disney.wdpro.ma.jetpack.compose.composable.error_banner.MAErrorBannerComposable (MAErrorBannerComposable.kt:50)");
            }
            objectRef = new Ref.ObjectRef();
            objectRef2 = new Ref.ObjectRef();
            if (mABannerConfig.getScreenContentInteractive()) {
                eVarF = i3.h(eVar4, 0.0f, 1, (Object) null);
            } else {
                eVarF = i3.f(eVar4, 0.0f, 1, (Object) null);
            }
            androidx.compose.ui.e eVar6 = eVarF;
            androidx.compose.ui.graphics.i0.a aVar4 = androidx.compose.ui.graphics.i0.b;
            androidx.compose.ui.e eVarD3 = androidx.compose.foundation.h.d(eVar6, aVar4.i(), (x1) null, 2, (Object) null);
            objN = mVarA2.N();
            aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.h0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVarA2.G(objN);
            }
            eVarJ = androidx.compose.foundation.z.j(eVarD3, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN, 14, (Object) null);
            eVarD = androidx.compose.foundation.h.d(eVar6, aVar4.i(), (x1) null, 2, (Object) null);
            if (mABannerConfig instanceof MABannerConfig.BannerMessageWithCloseORRetry) {
                MABannerConfig.BannerMessageWithCloseORRetry bannerMessageWithCloseORRetry2 = (MABannerConfig.BannerMessageWithCloseORRetry) mABannerConfig;
                objectRef.element = bannerMessageWithCloseORRetry2.getClose();
                objectRef2.element = bannerMessageWithCloseORRetry2.getRetry();
            }
            if (!mABannerConfig.getShouldDismiss().getValue()) {
                eVarJ = eVarD;
            }
            x2.d0 d0VarI2 = androidx.compose.foundation.layout.q.i(b2.e.a.b(), false);
            iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
            n1.i0 i0VarF2 = mVarA2.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA2, eVarJ);
            z2.g.a aVar5 = z2.g.k0;
            function0A = aVar5.a();
            if (mVarA2.B() == null) {
                n1.h.d();
            }
            mVarA2.k();
            if (mVarA2.z()) {
                mVarA2.T(function0A);
            } else {
                mVarA2.g();
            }
            mVarA = z4.a(mVarA2);
            z4.b(mVarA, d0VarI2, aVar5.e());
            z4.b(mVarA, i0VarF2, aVar5.g());
            function2B = aVar5.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE2, aVar5.f());
            androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.a;
            boolean value3 = mABannerConfig.getShouldDismiss().getValue();
            v2 v2VarL3 = a0.l.l(600, 0, a0.g0.e(), 2, (Object) null);
            objN2 = mVarA2.N();
            if (objN2 == aVar.a()) {
                objN2 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.i0
                    public final Object invoke(Object obj) {
                        return Integer.valueOf(MAErrorBannerComposableKt.MAErrorBannerComposable$lambda$1$0$0(((Integer) obj).intValue()));
                    }
                };
                mVarA2.G(objN2);
            }
            androidx.compose.animation.h hVarC2 = androidx.compose.animation.f.C(v2VarL3, (Function1) objN2).c(androidx.compose.animation.f.o((a0.h0) null, 0.0f, 3, (Object) null));
            v2 v2VarL4 = a0.l.l(600, 0, a0.g0.e(), 2, (Object) null);
            objN3 = mVarA2.N();
            if (objN3 == aVar.a()) {
                objN3 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.w
                    public final Object invoke(Object obj) {
                        return Integer.valueOf(MAErrorBannerComposableKt.MAErrorBannerComposable$lambda$1$1$0(((Integer) obj).intValue()));
                    }
                };
                mVarA2.G(objN3);
            }
            eVar3 = eVar4;
            z.d.g(value3, (androidx.compose.ui.e) null, hVarC2, androidx.compose.animation.f.H(v2VarL4, (Function1) objN3).c(androidx.compose.animation.f.q((a0.h0) null, 0.0f, 3, (Object) null)), (String) null, v1.v.e(-471688544, true, new Function3() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.x
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MAErrorBannerComposableKt.MAErrorBannerComposable$lambda$1$2(eVar4, objectRef2, objectRef, mABannerConfig, (z.e) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA2, 54), mVarA2, 196608, 18);
            mVarA2.i();
            boolean value4 = mABannerConfig.getShouldDismiss().getValue();
            if ((i4 & 14) == 4) {
            }
            objN4 = mVarA2.N();
            if (z2) {
                objN4 = new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.y
                    public final Object invoke() {
                        return MAErrorBannerComposableKt.MAErrorBannerComposable$lambda$2$0(mABannerConfig);
                    }
                };
                mVarA2.G(objN4);
            } else {
                objN4 = new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.y
                    public final Object invoke() {
                        return MAErrorBannerComposableKt.MAErrorBannerComposable$lambda$2$0(mABannerConfig);
                    }
                };
                mVarA2.G(objN4);
            }
            d.m.g(value4, (Function0) objN4, mVarA2, 0, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA2.n();
            eVar3 = eVar2;
        }
        w3VarC = mVarA2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.z
                public final Object invoke(Object obj, Object obj2) {
                    return MAErrorBannerComposableKt.MAErrorBannerComposable$lambda$3(mABannerConfig, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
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
    public static final Unit MAErrorBannerComposable$lambda$1$2(androidx.compose.ui.e eVar, Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, MABannerConfig mABannerConfig, z.e eVar2, n1.m mVar, int i) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(eVar2, "$this$AnimatedVisibility");
        if (n1.w.P()) {
            n1.w.Y(-471688544, i, -1, "com.disney.wdpro.ma.jetpack.compose.composable.error_banner.MAErrorBannerComposable.<anonymous>.<anonymous> (MAErrorBannerComposable.kt:94)");
        }
        androidx.compose.ui.e eVarD = androidx.compose.foundation.h.d(eVar, MAHyperionColors.INSTANCE.getBlue().getColor900(), (x1) null, 2, (Object) null);
        b2.e.a aVar = b2.e.a;
        b2.e.c cVarI = aVar.i();
        androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
        x2.d0 d0VarB = c3.b(jVar.j(), cVarI, mVar, 48);
        int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
        n1.i0 i0VarF = mVar.f();
        androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarD);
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
        z4.b(mVarA, d0VarB, aVar2.e());
        z4.b(mVarA, i0VarF, aVar2.g());
        Function2 function2B = aVar2.b();
        if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
            mVarA.G(Integer.valueOf(iHashCode));
            mVarA.c(Integer.valueOf(iHashCode), function2B);
        }
        z4.b(mVarA, eVarE, aVar2.f());
        g3 g3Var = g3.a;
        androidx.compose.foundation.layout.j.f fVarF = jVar.f();
        float f = 28;
        float fH = x3.h.h(f);
        float fH2 = x3.h.h(290);
        if (objectRef.element != null && objectRef2.element != null) {
            fVarF = jVar.g();
            fH = x3.h.h(0);
            fH2 = x3.h.h(270);
        }
        m248TitleMessageComposableTDGSqEk(mABannerConfig.getTitle(), mABannerConfig.getMessage(), fH2, mVar, 0);
        float f2 = 19;
        androidx.compose.ui.e eVarH = i3.h(p2.q(eVar, x3.h.h(f), x3.h.h(f2), fH, x3.h.h(f2)), 0.0f, 1, (Object) null);
        x2.d0 d0VarB2 = c3.b(fVarF, aVar.i(), mVar, 48);
        int iHashCode2 = Long.hashCode(n1.h.b(mVar, 0));
        n1.i0 i0VarF2 = mVar.f();
        androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVar, eVarH);
        Function0 function0A2 = aVar2.a();
        if (mVar.B() == null) {
            n1.h.d();
        }
        mVar.k();
        if (mVar.z()) {
            mVar.T(function0A2);
        } else {
            mVar.g();
        }
        n1.m mVarA2 = z4.a(mVar);
        z4.b(mVarA2, d0VarB2, aVar2.e());
        z4.b(mVarA2, i0VarF2, aVar2.g());
        Function2 function2B2 = aVar2.b();
        if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode2))) {
            mVarA2.G(Integer.valueOf(iHashCode2));
            mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
        }
        z4.b(mVarA2, eVarE2, aVar2.f());
        Function0 function0 = (Function0) objectRef.element;
        if (function0 == null) {
            mVar.s(254207838);
        } else {
            mVar.s(254207839);
            RetryButtonComposable(function0, mABannerConfig.getShouldDismiss(), mVar, 0);
        }
        mVar.q();
        Function0 function1 = (Function0) objectRef2.element;
        if (function1 == null) {
            mVar.s(254350686);
        } else {
            mVar.s(254350687);
            CloseButtonComposable(function1, mABannerConfig.getShouldDismiss(), mVar, 0);
        }
        mVar.q();
        mVar.i();
        mVar.i();
        if (n1.w.P()) {
            n1.w.X();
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
    public static final Unit MAErrorBannerComposable$lambda$3(MABannerConfig mABannerConfig, androidx.compose.ui.e eVar, int i, int i2, n1.m mVar, int i3) {
        MAErrorBannerComposable(mABannerConfig, eVar, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void PreviewErrorBannerWithRetryComposable(@NotNull final MABannerConfig mABannerConfig, @Nullable n1.m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(mABannerConfig, "data");
        n1.m mVarA = mVar.A(-2062141503);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(mABannerConfig) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-2062141503, i2, -1, "com.disney.wdpro.ma.jetpack.compose.composable.error_banner.PreviewErrorBannerWithRetryComposable (MAErrorBannerComposable.kt:267)");
            }
            MAErrorBannerComposable(mABannerConfig, null, mVarA, i2 & 14, 2);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.b0
                public final Object invoke(Object obj, Object obj2) {
                    return MAErrorBannerComposableKt.PreviewErrorBannerWithRetryComposable$lambda$0(mABannerConfig, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewErrorBannerWithRetryComposable$lambda$0(MABannerConfig mABannerConfig, int i, n1.m mVar, int i2) {
        PreviewErrorBannerWithRetryComposable(mABannerConfig, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void RetryButtonComposable(final Function0<Unit> function0, final Visibility visibility, n1.m mVar, final int i) throws NoWhenBranchMatchedException {
        int i2;
        n1.m mVarA = mVar.A(-449627871);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.changed(visibility) ? 32 : 16;
        }
        if (mVarA.e((i2 & 19) != 18, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-449627871, i2, -1, "com.disney.wdpro.ma.jetpack.compose.composable.error_banner.RetryButtonComposable (MAErrorBannerComposable.kt:142)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            f0.m mVarA2 = f0.l.a();
            boolean z = ((i2 & 112) == 32) | ((i2 & 14) == 4);
            Object objN = mVarA.N();
            if (z || objN == n1.m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.f0
                    public final Object invoke() {
                        return MAErrorBannerComposableKt.RetryButtonComposable$lambda$0$0(visibility, function0);
                    }
                };
                mVarA.G(objN);
            }
            MAAssetComposableKt.MAAssetComposable(androidx.compose.foundation.z.f(aVar, mVarA2, (e1) null, false, (String) null, (g3.j) null, (Function0) objN, 28, (Object) null), new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue321", 28.0f, new MAColorType.MAHexColor("#FFFFFF")), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null), null, null, mVarA, 0, 12);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.g0
                public final Object invoke(Object obj, Object obj2) {
                    return MAErrorBannerComposableKt.RetryButtonComposable$lambda$1(function0, visibility, i, (n1.m) obj, ((Integer) obj2).intValue());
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
    public static final Unit RetryButtonComposable$lambda$1(Function0 function0, Visibility visibility, int i, n1.m mVar, int i2) throws NoWhenBranchMatchedException {
        RetryButtonComposable(function0, visibility, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: TitleMessageComposable-TDGSqEk, reason: not valid java name */
    private static final void m248TitleMessageComposableTDGSqEk(final MATextStyleConfig mATextStyleConfig, final MATextStyleConfig mATextStyleConfig2, final float f, n1.m mVar, final int i) {
        int i2;
        n1.m mVar2;
        n1.m mVarA = mVar.A(-52853352);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(mATextStyleConfig) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(mATextStyleConfig2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.u(f) ? 256 : 128;
        }
        if (mVarA.e((i2 & 147) != 146, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-52853352, i2, -1, "com.disney.wdpro.ma.jetpack.compose.composable.error_banner.TitleMessageComposable (MAErrorBannerComposable.kt:190)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            float f2 = 19;
            androidx.compose.ui.e eVarR = p2.r(aVar, x3.h.h(16), x3.h.h(f2), 0.0f, x3.h.h(f2), 4, (Object) null);
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarR);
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
            String text = mATextStyleConfig.getTextWithAccessibility().getText();
            int iM211getTextAligne0LSkKk = mATextStyleConfig.m211getTextAligne0LSkKk();
            j3.g3 fontStyle = mATextStyleConfig.getFontStyle();
            androidx.compose.ui.e eVarQ = p2.q(aVar, mATextStyleConfig.getPadding().m206getStartD9Ej5fM(), mATextStyleConfig.getPadding().m207getTopD9Ej5fM(), mATextStyleConfig.getPadding().m205getEndD9Ej5fM(), mATextStyleConfig.getPadding().m204getBottomD9Ej5fM());
            boolean zP = mVarA.P(mATextStyleConfig);
            Object objN = mVarA.N();
            if (zP || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.c0
                    public final Object invoke(Object obj) {
                        return MAErrorBannerComposableKt.TitleMessageComposable_TDGSqEk$lambda$0$0$0(mATextStyleConfig, (g3.g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            oa.l(text, g3.u.f(eVarQ, false, (Function1) objN, 1, (Object) null), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(iM211getTextAligne0LSkKk), 0L, 0, false, 0, 0, (Function1) null, fontStyle, mVarA, 0, 0, 65020);
            String text2 = mATextStyleConfig2.getTextWithAccessibility().getText();
            int iM211getTextAligne0LSkKk2 = mATextStyleConfig2.m211getTextAligne0LSkKk();
            j3.g3 fontStyle2 = mATextStyleConfig2.getFontStyle();
            androidx.compose.ui.e eVarY = i3.y(p2.q(aVar, mATextStyleConfig2.getPadding().m206getStartD9Ej5fM(), mATextStyleConfig2.getPadding().m207getTopD9Ej5fM(), mATextStyleConfig2.getPadding().m205getEndD9Ej5fM(), mATextStyleConfig2.getPadding().m204getBottomD9Ej5fM()), 0.0f, f, 1, (Object) null);
            boolean zP2 = mVarA.P(mATextStyleConfig2);
            Object objN2 = mVarA.N();
            if (zP2 || objN2 == n1.m.a.a()) {
                objN2 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.d0
                    public final Object invoke(Object obj) {
                        return MAErrorBannerComposableKt.TitleMessageComposable_TDGSqEk$lambda$0$1$0(mATextStyleConfig2, (g3.g0) obj);
                    }
                };
                mVarA.G(objN2);
            }
            mVar2 = mVarA;
            oa.l(text2, g3.u.f(eVarY, false, (Function1) objN2, 1, (Object) null), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(iM211getTextAligne0LSkKk2), 0L, 0, false, 0, 0, (Function1) null, fontStyle2, mVar2, 0, 0, 65020);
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
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.error_banner.e0
                public final Object invoke(Object obj, Object obj2) {
                    return MAErrorBannerComposableKt.TitleMessageComposable_TDGSqEk$lambda$1(mATextStyleConfig, mATextStyleConfig2, f, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TitleMessageComposable_TDGSqEk$lambda$0$0$0(MATextStyleConfig mATextStyleConfig, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, mATextStyleConfig.getTextWithAccessibility().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TitleMessageComposable_TDGSqEk$lambda$0$1$0(MATextStyleConfig mATextStyleConfig, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, mATextStyleConfig.getTextWithAccessibility().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TitleMessageComposable_TDGSqEk$lambda$1(MATextStyleConfig mATextStyleConfig, MATextStyleConfig mATextStyleConfig2, float f, int i, n1.m mVar, int i2) {
        m248TitleMessageComposableTDGSqEk(mATextStyleConfig, mATextStyleConfig2, f, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
