package com.go.disney.disneycruise.onboard.content.feature.deckplans.data;

import androidx.lifecycle.LiveData;
import com.go.disney.disneycruise.data.content.model.ShipDeck;
import com.go.disney.disneycruise.onboard.content.data.local.ContentDatabase;
import com.go.disney.disneycruise.onboard.content.feature.deckplans.di.DclOnBoardDeckPlansScope;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes5.dex */
@DclOnBoardDeckPlansScope
public class DeckPlansRepository {
    private final ContentDatabase contentDatabase;

    @Inject
    public DeckPlansRepository(ContentDatabase contentDatabase) {
        this.contentDatabase = contentDatabase;
    }

    public LiveData<List<ShipDeck>> getDeckPlansLiveData() {
        return this.contentDatabase.deckPlansDao().getDeckPlansLiveData();
    }
}
