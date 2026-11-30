package com.go.disney.disneycruise.onboard.eservices.data;

import com.go.disney.disneycruise.onboard.eservices.cache.RoomServiceSettings;
import com.go.disney.disneycruise.onboard.eservices.ui.vo.RoomServiceTakeover;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;

/* JADX INFO: loaded from: classes5.dex */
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
