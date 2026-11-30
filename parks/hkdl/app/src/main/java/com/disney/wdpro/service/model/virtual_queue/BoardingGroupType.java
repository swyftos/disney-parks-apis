package com.disney.wdpro.service.model.virtual_queue;

import com.disney.wdpro.service.model.cag.AffiliatedGuestsResponse;
import com.disney.wdpro.virtualqueue.service.model.Conflict;
import com.google.common.base.v;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public enum BoardingGroupType {
    PRIMARY(AffiliatedGuestsResponse.Guest.SUBTYPE_PRIMARY),
    BACKUP("BACKUP"),
    UNKNOWN(Conflict.UNKNOWN_CONFLICT_TYPE);

    private final String boardingGroupType;

    BoardingGroupType(String str) {
        this.boardingGroupType = str;
    }

    public static BoardingGroupType findBoardingGroupType(String str) {
        BoardingGroupType boardingGroupType = UNKNOWN;
        if (!v.b(str)) {
            for (BoardingGroupType boardingGroupType2 : values()) {
                if (boardingGroupType2.getValue().equalsIgnoreCase(str)) {
                    return boardingGroupType2;
                }
            }
        }
        return boardingGroupType;
    }

    public String getValue() {
        return this.boardingGroupType;
    }
}
