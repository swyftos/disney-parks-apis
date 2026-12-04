package com.allegion.accesssdk.listeners;

import com.allegion.accesssdk.models.AlAccessResponse;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public interface IAlAccessDeviceListener {
    void onPayloadError(Throwable th);

    void onPayloadStateChange(AlAccessResponse alAccessResponse);

    void onPayloadTimeout(AlAccessResponse alAccessResponse);
}
