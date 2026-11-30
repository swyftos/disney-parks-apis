package com.go.disney.disneycruise.onboard.content.feature.spotlight.di;

import com.go.disney.disneycruise.onboard.content.feature.spotlight.ui.SpotlightDetailsFragment;
import dagger.Subcomponent;

/* JADX INFO: loaded from: classes5.dex */
@Subcomponent(modules = {DclOnBoardSpotlightModule.class})
@DclOnBoardSpotlightScope
public interface DclOnBoardSpotlightComponent {
    void inject(SpotlightDetailsFragment spotlightDetailsFragment);
}
