package com.go.disney.disneycruise.onboard.eservices.ui.viewmodel;

import androidx.lifecycle.ViewModel;
import com.go.disney.disneycruise.onboard.eservices.data.RoomServiceRepository;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class RoomServiceViewModel extends ViewModel {
    private final RoomServiceRepository repository;

    public RoomServiceViewModel(RoomServiceRepository roomServiceRepository) {
        this.repository = roomServiceRepository;
    }

    public String getRoomServiceUrl() {
        return this.repository.getRoomServiceUrl();
    }
}
