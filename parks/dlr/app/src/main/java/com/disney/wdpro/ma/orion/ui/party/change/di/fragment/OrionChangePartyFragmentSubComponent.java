package com.disney.wdpro.ma.orion.ui.party.change.di.fragment;

import com.disney.wdpro.ma.orion.ui.party.change.ui.OrionChangePartyFragment;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001\u0006J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/change/di/fragment/OrionChangePartyFragmentSubComponent;", "", "inject", "", "fragment", "Lcom/disney/wdpro/ma/orion/ui/party/change/ui/OrionChangePartyFragment;", "Builder", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionChangePartyFragmentSubComponent {

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004H&J\b\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/change/di/fragment/OrionChangePartyFragmentSubComponent$Builder;", "", "partyModule", "module", "Lcom/disney/wdpro/ma/orion/ui/party/change/di/fragment/OrionChangePartyFragmentModule;", "build", "Lcom/disney/wdpro/ma/orion/ui/party/change/di/fragment/OrionChangePartyFragmentSubComponent;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Builder {
        @NotNull
        OrionChangePartyFragmentSubComponent build();

        @NotNull
        Builder partyModule(@NotNull OrionChangePartyFragmentModule module);
    }

    void inject(@NotNull OrionChangePartyFragment fragment);
}
