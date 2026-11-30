package com.go.disney.disneycruise.onboard.content.feature.shiptips.di;

import com.go.disney.disneycruise.onboard.content.feature.shiptips.ui.ShipTipDetailsFragment;
import com.go.disney.disneycruise.onboard.content.feature.shiptips.ui.ShipTipsFragment;
import dagger.Subcomponent;

/* JADX INFO: loaded from: classes5.dex */
@Subcomponent(modules = {DclOnBoardShipTipsModule.class})
@DclOnBoardShipTipsScope
public interface DclOnBoardShipTipsComponent {
    void inject(ShipTipDetailsFragment shipTipDetailsFragment);

    void inject(ShipTipsFragment shipTipsFragment);
}
