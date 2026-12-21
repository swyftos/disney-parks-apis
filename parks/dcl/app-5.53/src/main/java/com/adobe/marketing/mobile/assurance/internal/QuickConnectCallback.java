package com.adobe.marketing.mobile.assurance.internal;

import kotlin.Metadata;

/* JADX INFO: compiled from: QuickConnectCallback.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH&¨\u0006\n"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/QuickConnectCallback;", "", "onError", "", AssuranceConstants.BlobKeys.RESPONSE_KEY_ERROR, "Lcom/adobe/marketing/mobile/assurance/internal/AssuranceConstants$AssuranceConnectionError;", "onSuccess", "sessionUUID", "", "token", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface QuickConnectCallback {
    void onError(AssuranceConstants.AssuranceConnectionError error);

    void onSuccess(String sessionUUID, String token);
}
