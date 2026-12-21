package com.cisa;

import com.allegion.accesssdk.actions.MobileAccessSDKManagerFactory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
abstract class AllegionSdk {
    static MobileAccessSDKManagerFactory factory() {
        return MobileAccessSDKManagerFactory.INSTANCE.getInstance();
    }
}
