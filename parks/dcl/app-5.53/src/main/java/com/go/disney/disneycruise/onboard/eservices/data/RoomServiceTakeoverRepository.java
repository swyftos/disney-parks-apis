package com.go.disney.disneycruise.onboard.eservices.data;

import com.go.disney.disneycruise.onboard.eservices.cache.RoomServiceSettings;
import com.go.disney.disneycruise.onboard.eservices.ui.vo.RoomServiceTakeover;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class RoomServiceTakeoverRepository {
    private final RemoteConfig remoteConfig;
    private final RoomServiceSettings roomServiceSettings;

    public RoomServiceTakeoverRepository(RemoteConfig remoteConfig, RoomServiceSettings roomServiceSettings) {
        this.remoteConfig = remoteConfig;
        this.roomServiceSettings = roomServiceSettings;
    }

    public RoomServiceTakeover getRoomServiceTakeover() {
        return new RoomServiceTakeover(this.remoteConfig.getRoomServiceTakeoverImage(), this.remoteConfig.getRoomServiceTakeoverTitle(), this.remoteConfig.getRoomServiceTakeoverDescription(), this.remoteConfig.getRoomServiceTakeoverCTA());
    }

    public void setInfoAcknowledged() {
        this.roomServiceSettings.setInfoAcknowledged();
    }
}
