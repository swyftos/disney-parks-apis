package com.disney.wdpro.itinerary_cache.security;

import com.disney.wdpro.service.model.resort.Room;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public class SecurityRoomWrapper extends SecurityWrapper<Room> {
    public SecurityRoomWrapper(EncryptionHelper encryptionHelper, Room room) {
        super(encryptionHelper, room);
    }

    public SecurityRoomWrapper(EncryptionHelper encryptionHelper) {
        super(encryptionHelper);
    }
}
