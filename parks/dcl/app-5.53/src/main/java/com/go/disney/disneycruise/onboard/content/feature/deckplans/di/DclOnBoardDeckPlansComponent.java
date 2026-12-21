package com.go.disney.disneycruise.onboard.content.feature.deckplans.di;

import com.go.disney.disneycruise.onboard.content.feature.deckplans.analytics.DeckPlansAnalytics;
import com.go.disney.disneycruise.onboard.content.feature.deckplans.ui.DeckImageFragment;
import com.go.disney.disneycruise.onboard.content.feature.deckplans.ui.DeckPlansFragment;
import dagger.Subcomponent;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@DclOnBoardDeckPlansScope
@Subcomponent
public interface DclOnBoardDeckPlansComponent {
    void inject(DeckImageFragment deckImageFragment);

    void inject(DeckPlansFragment deckPlansFragment);

    DeckPlansAnalytics provideDeckPlansAnalytics();
}
