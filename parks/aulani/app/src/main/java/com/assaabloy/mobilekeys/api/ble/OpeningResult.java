package com.assaabloy.mobilekeys.api.ble;

import com.android.tools.r8.GeneratedOutlineSupport;
import com.assaabloy.mobilekeys.common.tools.HexUtils;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class OpeningResult {
    private final OpeningStatus openingStatus;
    private final OpeningType openingType;
    private final byte[] statusPayload;

    public OpeningResult(OpeningStatus openingStatus, OpeningType openingType) {
        this.openingType = openingType;
        this.openingStatus = openingStatus;
        this.statusPayload = null;
    }

    public OpeningResult(OpeningStatus openingStatus, byte[] bArr, OpeningType openingType) {
        this.openingType = openingType;
        this.openingStatus = openingStatus;
        this.statusPayload = bArr == null ? new byte[0] : bArr;
    }

    public OpeningStatus getOpeningStatus() {
        return this.openingStatus;
    }

    public OpeningType getOpeningType() {
        return this.openingType;
    }

    public byte[] getStatusPayload() {
        return this.statusPayload;
    }

    public String toString() {
        return GeneratedOutlineSupport.outline1("OpeningResult{openingStatus=").append(this.openingStatus).append(", statusPayload=").append(HexUtils.toHex(this.statusPayload)).append(", openingType=").append(this.openingType).append('}').toString();
    }
}
