package co.ujet.android;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public interface UjetRequestListener {
    String onRequestPushToken();

    void onSignPayloadRequest(Map<String, Object> map, UjetPayloadType ujetPayloadType, UjetTokenCallback ujetTokenCallback);
}
