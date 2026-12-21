package com.go.disney.disneycruise.onboard.content.feature.deckplans.data;

import androidx.lifecycle.LiveData;
import com.go.disney.disneycruise.data.content.model.ShipDeck;
import com.go.disney.disneycruise.onboard.content.data.local.ContentDatabase;
import com.go.disney.disneycruise.onboard.content.feature.deckplans.di.DclOnBoardDeckPlansScope;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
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
