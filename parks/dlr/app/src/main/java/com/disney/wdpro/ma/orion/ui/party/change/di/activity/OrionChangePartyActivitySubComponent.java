package com.disney.wdpro.ma.orion.ui.party.change.di.activity;

import com.disney.wdpro.ma.orion.ui.party.change.OrionChangePartyActivity;
import com.disney.wdpro.ma.orion.ui.party.change.di.fragment.OrionChangePartyFragmentSubComponent;
import com.disney.wdpro.ma.orion.ui.pricing_segments.di.MAPricingSegmentsFragmentSubcomponent;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/change/di/activity/OrionChangePartyActivitySubComponent;", "", "inject", "", "activity", "Lcom/disney/wdpro/ma/orion/ui/party/change/OrionChangePartyActivity;", "getChangePartySubComponentBuilder", "Lcom/disney/wdpro/ma/orion/ui/party/change/di/fragment/OrionChangePartyFragmentSubComponent$Builder;", "getPricingSegmentsSubcomponentBuilder", "Lcom/disney/wdpro/ma/orion/ui/pricing_segments/di/MAPricingSegmentsFragmentSubcomponent$Builder;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionChangePartyActivitySubComponent {
    @NotNull
    OrionChangePartyFragmentSubComponent.Builder getChangePartySubComponentBuilder();

    @NotNull
    MAPricingSegmentsFragmentSubcomponent.Builder getPricingSegmentsSubcomponentBuilder();

    void inject(@NotNull OrionChangePartyActivity activity);
}
