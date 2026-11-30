package com.disney.wdpro.itinerary_cache.security;

import com.disney.wdpro.service.model.resort_dlr.DlrRoom;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public class SecurityDlrRoomWrapper extends SecurityWrapper<DlrRoom> {
    public SecurityDlrRoomWrapper(EncryptionHelper encryptionHelper, DlrRoom dlrRoom) {
        super(encryptionHelper, dlrRoom);
    }

    public SecurityDlrRoomWrapper(EncryptionHelper encryptionHelper) {
        super(encryptionHelper);
    }
}
