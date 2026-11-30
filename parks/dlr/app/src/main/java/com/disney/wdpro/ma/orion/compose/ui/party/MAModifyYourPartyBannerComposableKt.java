package com.disney.wdpro.ma.orion.compose.ui.party;

import androidx.compose.ui.e;
import com.disney.wdpro.ma.jetpack.compose.composable.error_banner.MABannerConfig;
import com.disney.wdpro.ma.jetpack.compose.composable.error_banner.MAErrorBannerComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.party.MAModifyYourPartyBannerComposableKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import n1.b3;
import n1.m;
import n1.w;
import n1.w3;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/party/MAModifyYourPartyBannerState;", "bannerState", "", "MAModifyYourPartyBannerComposable", "(Lcom/disney/wdpro/ma/orion/compose/ui/party/MAModifyYourPartyBannerState;Ln1/m;I)V", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class MAModifyYourPartyBannerComposableKt {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void MAModifyYourPartyBannerComposable(@Nullable final MAModifyYourPartyBannerState mAModifyYourPartyBannerState, @Nullable m mVar, final int i) throws NoWhenBranchMatchedException {
        int i2;
        m mVarA = mVar.A(-912534522);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? mVarA.changed(mAModifyYourPartyBannerState) : mVarA.P(mAModifyYourPartyBannerState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(-912534522, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.party.MAModifyYourPartyBannerComposable (MAModifyYourPartyBannerComposable.kt:17)");
            }
            if (mAModifyYourPartyBannerState == null) {
                mVarA.s(1827147124);
            } else {
                mVarA.s(1827147125);
                if (mAModifyYourPartyBannerState instanceof MAModifyYourPartyBannerState.BannerWithDismiss) {
                    mVarA.s(933967857);
                    MAErrorBannerComposableKt.MAErrorBannerComposable(((MAModifyYourPartyBannerState.BannerWithDismiss) mAModifyYourPartyBannerState).getBannerConfig(), (e) null, mVarA, MABannerConfig.$stable, 2);
                    mVarA.q();
                } else {
                    if (!Intrinsics.areEqual(mAModifyYourPartyBannerState, MAModifyYourPartyBannerState.NoBanner.INSTANCE)) {
                        mVarA.s(1831241855);
                        mVarA.q();
                        throw new NoWhenBranchMatchedException();
                    }
                    mVarA.s(934082836);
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
            w3VarC.a(new Function2() { // from class: e00.a
                public final Object invoke(Object obj, Object obj2) {
                    return MAModifyYourPartyBannerComposableKt.MAModifyYourPartyBannerComposable$lambda$1(mAModifyYourPartyBannerState, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit MAModifyYourPartyBannerComposable$lambda$1(MAModifyYourPartyBannerState mAModifyYourPartyBannerState, int i, m mVar, int i2) throws NoWhenBranchMatchedException {
        MAModifyYourPartyBannerComposable(mAModifyYourPartyBannerState, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
