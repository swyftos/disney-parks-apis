package com.go.disney.disneycruise.onboard.content.feature.deckplans.data.local;

import androidx.lifecycle.LiveData;
import com.go.disney.disneycruise.data.content.model.ShipDeck;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface DeckPlansDao {
    LiveData<List<ShipDeck>> getDeckPlansLiveData();
}
