package com.go.disney.disneycruise.onboard.content.feature.deckplans.di;

import com.go.disney.disneycruise.onboard.content.feature.deckplans.analytics.DeckPlansAnalytics;
import com.go.disney.disneycruise.onboard.content.feature.deckplans.ui.DeckImageFragment;
import com.go.disney.disneycruise.onboard.content.feature.deckplans.ui.DeckPlansFragment;
import dagger.Subcomponent;

/* JADX INFO: loaded from: classes5.dex */
@DclOnBoardDeckPlansScope
@Subcomponent
public interface DclOnBoardDeckPlansComponent {
    void inject(DeckImageFragment deckImageFragment);

    void inject(DeckPlansFragment deckPlansFragment);

    DeckPlansAnalytics provideDeckPlansAnalytics();
}
