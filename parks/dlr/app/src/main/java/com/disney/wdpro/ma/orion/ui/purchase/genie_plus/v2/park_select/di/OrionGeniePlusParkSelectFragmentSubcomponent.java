package com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.park_select.di;

import com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.park_select.OrionGeniePlusParkSelectFragment;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001\u0006J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/di/OrionGeniePlusParkSelectFragmentSubcomponent;", "", "inject", "", "fragment", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/OrionGeniePlusParkSelectFragment;", "Builder", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionGeniePlusParkSelectFragmentSubcomponent {

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004H&J\b\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/di/OrionGeniePlusParkSelectFragmentSubcomponent$Builder;", "", "parkSelectModule", "module", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/di/OrionGeniePlusParkSelectFragmentModule;", "build", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/di/OrionGeniePlusParkSelectFragmentSubcomponent;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Builder {
        @NotNull
        OrionGeniePlusParkSelectFragmentSubcomponent build();

        @NotNull
        Builder parkSelectModule(@NotNull OrionGeniePlusParkSelectFragmentModule module);
    }

    void inject(@NotNull OrionGeniePlusParkSelectFragment fragment);
}
