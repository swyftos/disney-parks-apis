package com.disney.wdpro.ma.orion.compose.ui.genieintro;

import androidx.compose.foundation.layout.i3;
import com.disney.wdpro.ma.jetpack.compose.composable.assets.MAAssetComposableKt;
import com.disney.wdpro.ma.jetpack.compose.composable.assets.MAImageComposableKt;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import n1.b3;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u000f\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroLandingImageModel;", "landingImageModel", "", "MAGenieIntroLandingImageComposable", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroLandingImageModel;Ln1/m;II)V", "MAGenieIntroLandingImageComposablePreview", "(Ln1/m;I)V", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAGenieIntroLandingImageComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAGenieIntroLandingImageComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroLandingImageComposableKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,82:1\n1282#2,6:83\n1282#2,6:89\n70#3:95\n68#3,8:96\n77#3:135\n80#4,6:104\n87#4,3:119\n90#4,2:128\n94#4:134\n391#5,9:110\n400#5:130\n401#5,2:132\n4360#6,6:122\n113#7:131\n*S KotlinDebug\n*F\n+ 1 MAGenieIntroLandingImageComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroLandingImageComposableKt\n*L\n32#1:83,6\n36#1:89,6\n38#1:95\n38#1:96,8\n38#1:135\n38#1:104,6\n38#1:119,3\n38#1:128,2\n38#1:134\n38#1:110,9\n38#1:130\n38#1:132,2\n38#1:122,6\n43#1:131\n*E\n"})
public final class MAGenieIntroLandingImageComposableKt {
    public static final void MAGenieIntroLandingImageComposable(@Nullable androidx.compose.ui.e eVar, @NotNull final MAGenieIntroLandingImageModel mAGenieIntroLandingImageModel, @Nullable n1.m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        final androidx.compose.ui.e eVar3;
        androidx.compose.ui.e eVarC;
        Intrinsics.checkNotNullParameter(mAGenieIntroLandingImageModel, "landingImageModel");
        n1.m mVarA = mVar.A(307701678);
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
            i3 |= mVarA.P(mAGenieIntroLandingImageModel) ? 32 : 16;
        }
        if (mVarA.e((i3 & 19) != 18, i3 & 1)) {
            eVar3 = i4 != 0 ? androidx.compose.ui.e.a : eVar2;
            if (n1.w.P()) {
                n1.w.Y(307701678, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.genieintro.MAGenieIntroLandingImageComposable (MAGenieIntroLandingImageComposable.kt:29)");
            }
            if (StringsKt.isBlank(mAGenieIntroLandingImageModel.getAccessibilityText())) {
                mVarA.s(1280818435);
                Object objN = mVarA.N();
                if (objN == n1.m.a.a()) {
                    objN = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.a1
                        public final Object invoke(Object obj) {
                            return MAGenieIntroLandingImageComposableKt.MAGenieIntroLandingImageComposable$lambda$1$0((g3.g0) obj);
                        }
                    };
                    mVarA.G(objN);
                }
                eVarC = g3.u.c(eVar3, (Function1) objN);
                mVarA.q();
            } else {
                mVarA.s(1280700449);
                boolean zP = mVarA.P(mAGenieIntroLandingImageModel);
                Object objN2 = mVarA.N();
                if (zP || objN2 == n1.m.a.a()) {
                    objN2 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.z0
                        public final Object invoke(Object obj) {
                            return MAGenieIntroLandingImageComposableKt.MAGenieIntroLandingImageComposable$lambda$0$0(mAGenieIntroLandingImageModel, (g3.g0) obj);
                        }
                    };
                    mVarA.G(objN2);
                }
                eVarC = g3.u.f(eVar3, false, (Function1) objN2, 1, (Object) null);
                mVarA.q();
            }
            androidx.compose.ui.e eVarH = i3.h(eVar3, 0.0f, 1, (Object) null);
            x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(b2.e.a.e(), false);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarH);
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
            z4.b(mVarA2, d0VarI, aVar.e());
            z4.b(mVarA2, i0VarF, aVar.g());
            Function2 function2B = aVar.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            MAImageComposableKt.MAImageTypeComposable(i3.t(androidx.compose.ui.e.a, x3.h.h(64), x3.h.h(80)), new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon(mAGenieIntroLandingImageModel.getPlaceholder(), 0.0f, new MAColorType.MAIntColor(androidx.compose.ui.graphics.k0.j(MAHyperionColors.INSTANCE.getCoolGrey().getColor700-0d7_KjU())), 2, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null), (String) null, (x2.h) null, mVarA, 6, 12);
            MAAssetComposableKt.MAAssetComposable(i3.h(eVarC, 0.0f, 1, (Object) null), mAGenieIntroLandingImageModel.getImageAsset(), (String) null, (x2.h) null, mVarA, 0, 12);
            mVarA.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
            eVar3 = eVar2;
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.b1
                public final Object invoke(Object obj, Object obj2) {
                    return MAGenieIntroLandingImageComposableKt.MAGenieIntroLandingImageComposable$lambda$3(eVar3, mAGenieIntroLandingImageModel, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAGenieIntroLandingImageComposable$lambda$0$0(MAGenieIntroLandingImageModel mAGenieIntroLandingImageModel, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, mAGenieIntroLandingImageModel.getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAGenieIntroLandingImageComposable$lambda$1$0(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAGenieIntroLandingImageComposable$lambda$3(androidx.compose.ui.e eVar, MAGenieIntroLandingImageModel mAGenieIntroLandingImageModel, int i, int i2, n1.m mVar, int i3) {
        MAGenieIntroLandingImageComposable(eVar, mAGenieIntroLandingImageModel, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void MAGenieIntroLandingImageComposablePreview(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(1153416688);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1153416688, i, -1, "com.disney.wdpro.ma.orion.compose.ui.genieintro.MAGenieIntroLandingImageComposablePreview (MAGenieIntroLandingImageComposable.kt:60)");
            }
            MAGenieIntroLandingImageComposable(i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), new MAGenieIntroLandingImageModel(new MAAssetType.MAImageAsset(new MAImageAssetType.MAImageUrl("https://secure.cdn1.wdpromedia.com/dam/genie/orion/genie-hero/xxxhdpi.png", (Integer) null, (Float) null, (MADrawableSpec) null), MAImageCropStrategy.NONE), "", "\uf8fe"), mVarA, 6, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.c1
                public final Object invoke(Object obj, Object obj2) {
                    return MAGenieIntroLandingImageComposableKt.MAGenieIntroLandingImageComposablePreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAGenieIntroLandingImageComposablePreview$lambda$0(int i, n1.m mVar, int i2) {
        MAGenieIntroLandingImageComposablePreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
