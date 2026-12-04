package com.allegion.accesssdk.actions;

import com.allegion.accesssdk.models.AlDeviceSearchResponse;
import io.reactivex.Observable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
interface IAlDeviceSearchService {
    Observable<AlDeviceSearchResponse> startScanner(int i);

    void stopScanner();
}
