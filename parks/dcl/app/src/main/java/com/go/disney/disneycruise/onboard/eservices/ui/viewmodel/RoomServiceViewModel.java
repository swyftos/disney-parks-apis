package com.go.disney.disneycruise.onboard.eservices.ui.viewmodel;

import androidx.lifecycle.ViewModel;
import com.go.disney.disneycruise.onboard.eservices.data.RoomServiceRepository;

/* JADX INFO: loaded from: classes5.dex */
public class RoomServiceViewModel extends ViewModel {
    private final RoomServiceRepository repository;

    public RoomServiceViewModel(RoomServiceRepository roomServiceRepository) {
        this.repository = roomServiceRepository;
    }

    public String getRoomServiceUrl() {
        return this.repository.getRoomServiceUrl();
    }
}
