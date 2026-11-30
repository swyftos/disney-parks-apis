package com.disney.wdpro.ma.orion.compose.ui.common.warning;

import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.t;
import androidx.compose.ui.graphics.x1;
import c1.v7;
import com.disney.wdpro.ma.jetpack.compose.composable.assets.MAAssetComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.R;
import com.disney.wdpro.ma.orion.compose.ui.common.warning.OrionWarningMessageIconKt;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.looksery.sdk.touch.Gestures;
import e3.a;
import f2.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import n1.b3;
import n1.m;
import n1.w;
import n1.w3;
import o0.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.v;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a'\u0010\t\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u000f\u0010\n\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b\"\u0014\u0010\r\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/compose/ui/graphics/i0;", "backgroundColor", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "assetType", "Lcom/disney/wdpro/ma/orion/compose/ui/common/warning/OrionAssetWithBackgroundConfig;", "config", "", "OrionAssetWithBackgroundComposable-3J-VO9M", "(JLcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/orion/compose/ui/common/warning/OrionAssetWithBackgroundConfig;Ln1/m;I)V", "OrionAssetWithBackgroundComposable", "OrionErrorMessageIconPreview", "(Ln1/m;I)V", "", "ORION_WARNING_ICON", "Ljava/lang/String;", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class OrionWarningMessageIconKt {

    @NotNull
    public static final String ORION_WARNING_ICON = "\ue240";

    /* JADX INFO: renamed from: OrionAssetWithBackgroundComposable-3J-VO9M, reason: not valid java name */
    public static final void m276OrionAssetWithBackgroundComposable3JVO9M(final long j, @NotNull final MAAssetType mAAssetType, @NotNull final OrionAssetWithBackgroundConfig orionAssetWithBackgroundConfig, @Nullable m mVar, final int i) {
        long j2;
        int i2;
        Intrinsics.checkNotNullParameter(mAAssetType, "assetType");
        Intrinsics.checkNotNullParameter(orionAssetWithBackgroundConfig, "config");
        m mVarA = mVar.A(987926894);
        if ((i & 6) == 0) {
            j2 = j;
            i2 = (mVarA.x(j2) ? 4 : 2) | i;
        } else {
            j2 = j;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(mAAssetType) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.changed(orionAssetWithBackgroundConfig) ? 256 : Gestures.TYPE_LONG_PRESS;
        }
        if (mVarA.e((i2 & 147) != 146, i2 & 1)) {
            if (w.P()) {
                w.Y(987926894, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.common.warning.OrionAssetWithBackgroundComposable (OrionWarningMessageIcon.kt:29)");
            }
            v7.c(e.a(i3.i(i3.w(androidx.compose.ui.e.a, orionAssetWithBackgroundConfig.m275getSurfaceWidthD9Ej5fM()), orionAssetWithBackgroundConfig.m274getSurfaceHeightD9Ej5fM()), h.d(orionAssetWithBackgroundConfig.m273getRoundedCornerShapeSizeD9Ej5fM())), (x1) null, j2, 0L, (t) null, 0.0f, v.e(1963580338, true, new Function2() { // from class: qz.b
                public final Object invoke(Object obj, Object obj2) {
                    return OrionWarningMessageIconKt.OrionAssetWithBackgroundComposable_3J_VO9M$lambda$0(orionAssetWithBackgroundConfig, mAAssetType, (m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), mVarA, ((i2 << 6) & 896) | 1572864, 58);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: qz.c
                public final Object invoke(Object obj, Object obj2) {
                    return OrionWarningMessageIconKt.OrionAssetWithBackgroundComposable_3J_VO9M$lambda$1(j, mAAssetType, orionAssetWithBackgroundConfig, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionAssetWithBackgroundComposable_3J_VO9M$lambda$0(OrionAssetWithBackgroundConfig orionAssetWithBackgroundConfig, MAAssetType mAAssetType, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(1963580338, i, -1, "com.disney.wdpro.ma.orion.compose.ui.common.warning.OrionAssetWithBackgroundComposable.<anonymous> (OrionWarningMessageIcon.kt:37)");
            }
            MAAssetComposableKt.MAAssetComposable(p2.l(i3.r(androidx.compose.ui.e.a, orionAssetWithBackgroundConfig.m272getAssetSizeD9Ej5fM()), orionAssetWithBackgroundConfig.getAssetPaddingValues()), mAAssetType, (String) null, (x2.h) null, mVar, 0, 12);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionAssetWithBackgroundComposable_3J_VO9M$lambda$1(long j, MAAssetType mAAssetType, OrionAssetWithBackgroundConfig orionAssetWithBackgroundConfig, int i, m mVar, int i2) {
        m276OrionAssetWithBackgroundComposable3JVO9M(j, mAAssetType, orionAssetWithBackgroundConfig, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void OrionErrorMessageIconPreview(@Nullable m mVar, final int i) {
        m mVarA = mVar.A(-1773582707);
        if (mVarA.e(i != 0, i & 1)) {
            if (w.P()) {
                w.Y(-1773582707, i, -1, "com.disney.wdpro.ma.orion.compose.ui.common.warning.OrionErrorMessageIconPreview (OrionWarningMessageIcon.kt:58)");
            }
            m276OrionAssetWithBackgroundComposable3JVO9M(a.a(R.color.hyperion_violet_200, mVarA, 0), new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon(ORION_WARNING_ICON, 16.8269f, new MAColorType.MAResourceColor(R.color.hyperion_violet_900)), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null), new OrionAssetWithBackgroundConfig(0.0f, 0.0f, 0.0f, 0.0f, null, 31, null), mVarA, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: qz.a
                public final Object invoke(Object obj, Object obj2) {
                    return OrionWarningMessageIconKt.OrionErrorMessageIconPreview$lambda$0(i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionErrorMessageIconPreview$lambda$0(int i, m mVar, int i2) {
        OrionErrorMessageIconPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
