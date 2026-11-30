package com.disney.wdpro.ma.orion.compose.ui.experiences.modify;

import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.graphics.x1;
import c1.oa;
import com.disney.wdpro.ma.jetpack.compose.composable.assets.MAAssetComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.R;
import com.disney.wdpro.ma.orion.compose.ui.common.warning.OrionWarningMessageIconKt;
import com.disney.wdpro.ma.orion.compose.ui.review.detail.ReviewDetailEmptyStateComposableDefaults;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import j3.g3;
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
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u000f\u0010\t\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "icon", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "message", "", "OrionNoExperiencesComposable", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ln1/m;I)V", "modifyIconSize", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;)Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "OrionNoExperiencesComposablePreview", "(Ln1/m;I)V", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionNoExperiencesComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionNoExperiencesComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/experiences/modify/OrionNoExperiencesComposableKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,94:1\n113#2:95\n113#2:133\n113#2:134\n113#2:135\n87#3:96\n84#3,9:97\n94#3:139\n80#4,6:106\n87#4,3:121\n90#4,2:130\n94#4:138\n391#5,9:112\n400#5:132\n401#5,2:136\n4360#6,6:124\n*S KotlinDebug\n*F\n+ 1 OrionNoExperiencesComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/experiences/modify/OrionNoExperiencesComposableKt\n*L\n50#1:95\n54#1:133\n59#1:134\n60#1:135\n45#1:96\n45#1:97,9\n45#1:139\n45#1:106,6\n45#1:121,3\n45#1:130,2\n45#1:138\n45#1:112,9\n45#1:132\n45#1:136,2\n45#1:124,6\n*E\n"})
public final class OrionNoExperiencesComposableKt {
    public static final void OrionNoExperiencesComposable(@NotNull final MAAssetType mAAssetType, @NotNull final TextWithAccessibility textWithAccessibility, @Nullable n1.m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(mAAssetType, "icon");
        Intrinsics.checkNotNullParameter(textWithAccessibility, "message");
        n1.m mVarA = mVar.A(1628940558);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(mAAssetType) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(textWithAccessibility) ? 32 : 16;
        }
        if (mVarA.e((i2 & 19) != 18, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1628940558, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.experiences.modify.OrionNoExperiencesComposable (OrionNoExperiencesComposable.kt:43)");
            }
            b2.e.b bVarG = b2.e.a.g();
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarR = p2.r(androidx.compose.foundation.h.d(i3.f(aVar, 0.0f, 1, (Object) null), androidx.compose.ui.graphics.i0.b.k(), (x1) null, 2, (Object) null), 0.0f, x3.h.h(100), 0.0f, 0.0f, 13, (Object) null);
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), bVarG, mVarA, 48);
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
            MAAssetComposableKt.MAAssetComposable(p2.r(aVar, 0.0f, 0.0f, 0.0f, x3.h.h(20), 7, (Object) null), modifyIconSize(mAAssetType), (String) null, (x2.h) null, mVarA, 6, 12);
            float f = 24;
            oa.l(textWithAccessibility.getText(), p2.r(aVar, x3.h.h(f), 0.0f, x3.h.h(f), 0.0f, 10, (Object) null), e3.a.a(R.color.hyperion_color_slate_900, mVarA, 0), x3.w.i(18), (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(u3.j.b.a()), x3.w.i(27), 0, false, 0, 0, (Function1) null, (g3) null, mVarA, 3120, 6, 129520);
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
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.experiences.modify.j0
                public final Object invoke(Object obj, Object obj2) {
                    return OrionNoExperiencesComposableKt.OrionNoExperiencesComposable$lambda$1(mAAssetType, textWithAccessibility, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionNoExperiencesComposable$lambda$1(MAAssetType mAAssetType, TextWithAccessibility textWithAccessibility, int i, n1.m mVar, int i2) {
        OrionNoExperiencesComposable(mAAssetType, textWithAccessibility, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void OrionNoExperiencesComposablePreview(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(613277361);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(613277361, i, -1, "com.disney.wdpro.ma.orion.compose.ui.experiences.modify.OrionNoExperiencesComposablePreview (OrionNoExperiencesComposable.kt:83)");
            }
            OrionNoExperiencesComposable(new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon(OrionWarningMessageIconKt.ORION_WARNING_ICON, 0.0f, new MAColorType.MAHexColor(ReviewDetailEmptyStateComposableDefaults.EMPTY_STATE_PEPTASIA_ASSET_HEX_COLOR_CODE), 2, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null), new TextWithAccessibility("There are currently no available experiences at this park.", (String) null, 2, (DefaultConstructorMarker) null), mVarA, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.experiences.modify.i0
                public final Object invoke(Object obj, Object obj2) {
                    return OrionNoExperiencesComposableKt.OrionNoExperiencesComposablePreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionNoExperiencesComposablePreview$lambda$0(int i, n1.m mVar, int i2) {
        OrionNoExperiencesComposablePreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final MAAssetType modifyIconSize(MAAssetType mAAssetType) {
        if (!(mAAssetType instanceof MAAssetType.MAImageAsset)) {
            return mAAssetType;
        }
        MAAssetType.MAImageAsset mAImageAsset = (MAAssetType.MAImageAsset) mAAssetType;
        if (!(mAImageAsset.getImageType() instanceof MAImageAssetType.MAPeptasiaIcon)) {
            return mAAssetType;
        }
        MAImageAssetType.MAPeptasiaIcon imageType = mAImageAsset.getImageType();
        Intrinsics.checkNotNull(imageType, "null cannot be cast to non-null type com.disney.wdpro.ma.support.images.MAImageAssetType.MAPeptasiaIcon");
        return new MAAssetType.MAImageAsset(MAImageAssetType.MAPeptasiaIcon.copy$default(imageType, (String) null, 38.0f, (MAColorType) null, 5, (Object) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
    }
}
