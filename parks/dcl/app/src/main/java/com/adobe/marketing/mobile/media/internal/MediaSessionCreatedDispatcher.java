package com.adobe.marketing.mobile.media.internal;

import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.EventType;
import com.adobe.marketing.mobile.ExtensionApi;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
class MediaSessionCreatedDispatcher {
    private final ExtensionApi extensionApi;

    MediaSessionCreatedDispatcher(ExtensionApi extensionApi) {
        this.extensionApi = extensionApi;
    }

    void dispatchSessionCreatedEvent(String str, String str2) {
        HashMap map = new HashMap();
        map.put("sessionid", str);
        map.put("mediaservice.sessionid", str2);
        this.extensionApi.dispatch(new Event.Builder("Media::SessionCreated", EventType.MEDIA, "com.adobe.eventsource.media.sessioncreated").setEventData(map).build());
    }
}
