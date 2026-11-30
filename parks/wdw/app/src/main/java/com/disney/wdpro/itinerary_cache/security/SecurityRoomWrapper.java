package com.disney.wdpro.itinerary_cache.security;

import com.disney.wdpro.service.model.resort.Room;

/* JADX INFO: loaded from: classes5.dex */
public class SecurityRoomWrapper extends SecurityWrapper<Room> {
    public SecurityRoomWrapper(EncryptionHelper encryptionHelper, Room room) {
        super(encryptionHelper, room);
    }

    public SecurityRoomWrapper(EncryptionHelper encryptionHelper) {
        super(encryptionHelper);
    }
}
