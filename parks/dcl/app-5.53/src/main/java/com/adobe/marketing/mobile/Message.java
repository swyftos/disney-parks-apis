package com.adobe.marketing.mobile;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public interface Message {
    void dismiss();

    default boolean getAutoTrack() {
        return true;
    }

    String getId();

    void setAutoTrack(boolean z);

    void show();

    void track(String str, MessagingEdgeEventType messagingEdgeEventType);
}
