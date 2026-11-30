package com.assaabloy.mobilekeys.api.ble;

import com.assaabloy.mobilekeys.common.tools.HexUtils;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class OpeningResult {
    private final OpeningStatus openingStatus;
    private final OpeningType openingType;
    private final byte[] statusPayload;

    public OpeningResult(OpeningStatus openingStatus, OpeningType openingType) {
        this.openingType = openingType;
        this.openingStatus = openingStatus;
        this.statusPayload = null;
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
        StringBuilder sb = new StringBuilder("OpeningResult{openingStatus=");
        sb.append(this.openingStatus);
        sb.append(", statusPayload=");
        sb.append(HexUtils.toHex(this.statusPayload));
        sb.append(", openingType=");
        sb.append(this.openingType);
        sb.append('}');
        return sb.toString();
    }

    public OpeningResult(OpeningStatus openingStatus, byte[] bArr, OpeningType openingType) {
        this.openingType = openingType;
        this.openingStatus = openingStatus;
        this.statusPayload = bArr == null ? new byte[0] : bArr;
    }
}
