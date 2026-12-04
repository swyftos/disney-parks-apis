package com.allegion.accesssdk.actions;

import com.allegion.accesssdk.models.AlAccessRequest;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
final class AlImmutableProvider {
    static AlImmutableDeviceAccessRequest build(AlAccessRequest alAccessRequest) {
        return new AlImmutableDeviceAccessRequest(alAccessRequest);
    }
}
