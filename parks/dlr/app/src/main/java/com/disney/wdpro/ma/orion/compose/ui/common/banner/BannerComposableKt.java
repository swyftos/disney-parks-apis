package com.disney.wdpro.ma.orion.compose.ui.common.banner;

import androidx.compose.ui.e;
import com.disney.wdpro.ma.jetpack.compose.composable.error_banner.MABannerConfig;
import com.disney.wdpro.ma.jetpack.compose.composable.error_banner.MAErrorBannerComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.common.banner.BannerComposableKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import n1.b3;
import n1.m;
import n1.w;
import n1.w3;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/common/banner/BannerState;", "bannerState", "", "OrionBannerComposable", "(Lcom/disney/wdpro/ma/orion/compose/ui/common/banner/BannerState;Ln1/m;I)V", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class BannerComposableKt {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void OrionBannerComposable(@Nullable final BannerState bannerState, @Nullable m mVar, final int i) throws NoWhenBranchMatchedException {
        int i2;
        m mVarA = mVar.A(-1114755693);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? mVarA.changed(bannerState) : mVarA.P(bannerState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(-1114755693, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.common.banner.OrionBannerComposable (BannerComposable.kt:8)");
            }
            if (bannerState == null) {
                mVarA.s(-999637541);
            } else {
                mVarA.s(-999637540);
                if (bannerState instanceof BannerState.InteractiveBanner) {
                    mVarA.s(1322961745);
                    MAErrorBannerComposableKt.MAErrorBannerComposable(((BannerState.InteractiveBanner) bannerState).getErrorBannerConfig(), (e) null, mVarA, MABannerConfig.$stable, 2);
                    mVarA.q();
                } else {
                    if (!(bannerState instanceof BannerState.RetryBanner)) {
                        mVarA.s(-234419854);
                        mVarA.q();
                        throw new NoWhenBranchMatchedException();
                    }
                    mVarA.s(1323086024);
                    RetryBannerComposableKt.RetryBannerComposable(((BannerState.RetryBanner) bannerState).getModel(), null, mVarA, 0, 2);
                    mVarA.q();
                }
            }
            mVarA.q();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: nz.a
                public final Object invoke(Object obj, Object obj2) {
                    return BannerComposableKt.OrionBannerComposable$lambda$1(bannerState, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit OrionBannerComposable$lambda$1(BannerState bannerState, int i, m mVar, int i2) throws NoWhenBranchMatchedException {
        OrionBannerComposable(bannerState, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
