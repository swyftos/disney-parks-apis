package com.allegion.accesssdk.actions;

import com.allegion.accesssdk.models.AlDeviceSearchRequest;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
final class AlImmutableDeviceSearchRequest {
    private final long searchTime;

    public AlImmutableDeviceSearchRequest(AlDeviceSearchRequest alDeviceSearchRequest) {
        this.searchTime = alDeviceSearchRequest.getSearchTime();
    }

    public long getSearchTime() {
        return this.searchTime;
    }
}
