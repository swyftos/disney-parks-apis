package com.disney.wdpro.mmdp.di.header;

import com.disney.wdpro.mmdp.allset.di.MmdpAllSetFragmentSubComponent;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.foundation.MmdpFoundationFlowActivity;
import com.disney.wdpro.mmdp.landing.di.MmdpLandingFragmentSubComponent;
import com.disney.wdpro.mmdp.learnmore.di.MmdpLearnMoreFragmentSubComponent;
import com.disney.wdpro.mmdp.manage.di.MmdpManagePassesSubComponent;
import com.disney.wdpro.mmdp.partyselection.di.MmdpPartySelectionFragmentSubComponent;
import com.disney.wdpro.mmdp.stack.MmdpStackFlowActivity;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\fH&J\b\u0010\r\u001a\u00020\u000eH&J\b\u0010\u000f\u001a\u00020\u0010H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/mmdp/di/header/MmdpActivitySubComponent;", "", "inject", "", "activity", "Lcom/disney/wdpro/mmdp/stack/MmdpStackFlowActivity;", "Lcom/disney/wdpro/mmdp/foundation/MmdpFoundationFlowActivity;", "landingFragmentComponent", "Lcom/disney/wdpro/mmdp/landing/di/MmdpLandingFragmentSubComponent$Builder;", "allSetFragmentComponent", "Lcom/disney/wdpro/mmdp/allset/di/MmdpAllSetFragmentSubComponent$Builder;", "partySelectionFragmentComponent", "Lcom/disney/wdpro/mmdp/partyselection/di/MmdpPartySelectionFragmentSubComponent$Builder;", "learnMoreFragmentComponent", "Lcom/disney/wdpro/mmdp/learnmore/di/MmdpLearnMoreFragmentSubComponent$Builder;", "managePassesFragmentComponent", "Lcom/disney/wdpro/mmdp/manage/di/MmdpManagePassesSubComponent$Builder;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public interface MmdpActivitySubComponent {
    @NotNull
    MmdpAllSetFragmentSubComponent.Builder allSetFragmentComponent();

    void inject(@NotNull MmdpFoundationFlowActivity activity);

    void inject(@NotNull MmdpStackFlowActivity activity);

    @NotNull
    MmdpLandingFragmentSubComponent.Builder landingFragmentComponent();

    @NotNull
    MmdpLearnMoreFragmentSubComponent.Builder learnMoreFragmentComponent();

    @NotNull
    MmdpManagePassesSubComponent.Builder managePassesFragmentComponent();

    @NotNull
    MmdpPartySelectionFragmentSubComponent.Builder partySelectionFragmentComponent();
}
