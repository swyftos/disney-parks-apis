package com.go.disney.disneycruise.onboard.content.feature.deckplans.ui.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import com.go.disney.disneycruise.data.content.model.ShipDeck;
import com.go.disney.disneycruise.onboard.content.feature.deckplans.data.DeckPlansRepository;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class DeckPlansViewModel extends ViewModel {
    private final DeckPlansRepository repository;
    private LiveData<List<ShipDeck>> shipDeckListLiveData;

    public DeckPlansViewModel(DeckPlansRepository repository) {
        this.repository = repository;
    }

    public LiveData<List<ShipDeck>> getDeckPlansLiveData() {
        if (this.shipDeckListLiveData == null) {
            this.shipDeckListLiveData = this.repository.getDeckPlansLiveData();
        }
        return this.shipDeckListLiveData;
    }
}
