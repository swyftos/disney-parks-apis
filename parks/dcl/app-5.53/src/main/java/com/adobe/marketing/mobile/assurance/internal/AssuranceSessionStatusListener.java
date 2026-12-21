package com.adobe.marketing.mobile.assurance.internal;

import kotlin.Metadata;

/* JADX INFO: compiled from: AssuranceSessionStatusListener.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0012\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H&J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H&¨\u0006\b"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/AssuranceSessionStatusListener;", "", "onSessionConnected", "", "onSessionDisconnected", AssuranceConstants.BlobKeys.RESPONSE_KEY_ERROR, "Lcom/adobe/marketing/mobile/assurance/internal/AssuranceConstants$AssuranceConnectionError;", "onSessionTerminated", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface AssuranceSessionStatusListener {
    void onSessionConnected();

    void onSessionDisconnected(AssuranceConstants.AssuranceConnectionError error);

    void onSessionTerminated(AssuranceConstants.AssuranceConnectionError error);
}
