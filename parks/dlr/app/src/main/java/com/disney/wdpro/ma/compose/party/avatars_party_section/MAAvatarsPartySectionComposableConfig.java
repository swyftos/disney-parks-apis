package com.disney.wdpro.ma.compose.party.avatars_party_section;

import androidx.compose.ui.e;
import com.disney.wdpro.ma.compose.party.avatars_party_section.MAAvatarsPartySectionComposableConfig;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import n1.b3;
import n1.m;
import n1.w;
import n1.w3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.recommender.ui.common.compose.RecommenderAvatarStackComposeUIKt, reason: from Kotlin metadata */
/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/ma/compose/party/avatars_party_section/MAAvatarsPartySectionComposableConfig;", "config", "", "RecommenderAvatarStackComposeUIPreview", "(Lcom/disney/wdpro/ma/compose/party/avatars_party_section/MAAvatarsPartySectionComposableConfig;Ln1/m;I)V", "recommender-lib_release"}, k = ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class MAAvatarsPartySectionComposableConfig {
    public static final void RecommenderAvatarStackComposeUIPreview(@NotNull final com.disney.wdpro.ma.compose.party.avatars_party_section.MAAvatarsPartySectionComposableConfig mAAvatarsPartySectionComposableConfig, @Nullable m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(mAAvatarsPartySectionComposableConfig, "config");
        m mVarA = mVar.A(-1385722585);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? mVarA.changed(mAAvatarsPartySectionComposableConfig) : mVarA.P(mAAvatarsPartySectionComposableConfig) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(-1385722585, i2, -1, "com.disney.wdpro.recommender.ui.common.compose.RecommenderAvatarStackComposeUIPreview (RecommenderAvatarStackComposeUI.kt:37)");
            }
            MAAvatarsPartySectionComposableKt.MAAvatarsPartySectionComposable(e.a, mAAvatarsPartySectionComposableConfig, mVarA, ((i2 << 3) & 112) | (com.disney.wdpro.ma.compose.party.avatars_party_section.MAAvatarsPartySectionComposableConfig.$stable << 3) | 6, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: o50.b
                public final Object invoke(Object obj, Object obj2) {
                    return MAAvatarsPartySectionComposableConfig.RecommenderAvatarStackComposeUIPreview$lambda$0(mAAvatarsPartySectionComposableConfig, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecommenderAvatarStackComposeUIPreview$lambda$0(com.disney.wdpro.ma.compose.party.avatars_party_section.MAAvatarsPartySectionComposableConfig mAAvatarsPartySectionComposableConfig, int i, m mVar, int i2) {
        RecommenderAvatarStackComposeUIPreview(mAAvatarsPartySectionComposableConfig, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
