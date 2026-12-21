package co.ujet.android.service.common;

import co.ujet.android.UjetTokenCallback;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"co/ujet/android/service/common/CustomDataDelegate$requestSignedCustomData$1", "Lco/ujet/android/UjetTokenCallback;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class CustomDataDelegate$requestSignedCustomData$1 implements UjetTokenCallback {
    public final /* synthetic */ CustomDataDelegate a;
    public final /* synthetic */ CustomDataCallback b;

    public CustomDataDelegate$requestSignedCustomData$1(CustomDataDelegate customDataDelegate, CustomDataCallback customDataCallback) {
        this.a = customDataDelegate;
        this.b = customDataCallback;
    }

    @Override // co.ujet.android.UjetTokenCallback
    public final void onError() {
        this.a.b = true;
        CustomDataCallback customDataCallback = this.b;
        if (customDataCallback != null) {
            customDataCallback.a(null);
        }
        this.a.a.removeCallbacksAndMessages(null);
    }

    @Override // co.ujet.android.UjetTokenCallback
    public final void onToken(String str) {
        this.a.b = true;
        CustomDataCallback customDataCallback = this.b;
        if (customDataCallback != null) {
            customDataCallback.a(str);
        }
        this.a.a.removeCallbacksAndMessages(null);
    }
}
