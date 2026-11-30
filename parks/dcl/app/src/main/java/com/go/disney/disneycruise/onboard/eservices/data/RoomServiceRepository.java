package com.go.disney.disneycruise.onboard.eservices.data;

import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.onboard.eservices.ui.vo.RoomServiceCardItem;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;

/* JADX INFO: loaded from: classes5.dex */
public class RoomServiceRepository {
    private static final String QUERY_PARAM_DELIMITER = "?token=";
    private static final String URL_FORMAT = "%s%s%s";
    private final GuestData guestData;
    private final RemoteConfig remoteConfig;

    public RoomServiceRepository(RemoteConfig remoteConfig, GuestData guestData) {
        this.remoteConfig = remoteConfig;
        this.guestData = guestData;
    }

    public String getRoomServiceUrl() {
        return getRoomServiceUrlFromConfig();
    }

    private String getRoomServiceUrlFromConfig() {
        return String.format(URL_FORMAT, this.remoteConfig.getRoomServiceWebViewURL(), QUERY_PARAM_DELIMITER, getAuthenticatedGuestToken());
    }

    private String getAuthenticatedGuestToken() {
        return this.guestData.getToken();
    }

    public RoomServiceCardItem getRoomServiceCardItem() {
        return new RoomServiceCardItem(this.remoteConfig.getRoomServiceCardTitle(), this.remoteConfig.getRoomServiceCardImage(), this.remoteConfig.getRoomServiceCardDescription(), this.remoteConfig.getRoomServiceCardCTA());
    }

    public boolean isRoomServiceEnabled() {
        return this.remoteConfig.isRoomServiceToggleEnabled();
    }

    public boolean isCoveCafeServiceEnabled() {
        return this.remoteConfig.isCoveCafeToggleEnabled();
    }

    public String getCoveCafeMinVersion() {
        return this.remoteConfig.getCoveCafeMinVersion();
    }

    public boolean isAdult() {
        return this.guestData.isAdult();
    }
}
