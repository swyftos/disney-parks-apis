package com.adobe.marketing.mobile;

import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public abstract class ExtensionApi {
    public abstract SharedStateResolver a(Event event);

    public abstract SharedStateResolver b(Event event);

    public abstract void c(Map<String, Object> map, Event event);

    public abstract void d(Map<String, Object> map, Event event);

    public abstract void e(Event event);

    public abstract void f(EventHistoryRequest[] eventHistoryRequestArr, boolean z, AdobeCallbackWithError<EventHistoryResult[]> adobeCallbackWithError);

    public abstract SharedStateResult g(String str, Event event, boolean z, SharedStateResolution sharedStateResolution);

    public abstract SharedStateResult h(String str, Event event, boolean z, SharedStateResolution sharedStateResolution);

    public abstract void i(Event event, AdobeCallbackWithError<Boolean> adobeCallbackWithError);

    public abstract void j(String str, String str2, ExtensionEventListener extensionEventListener);

    public abstract void k();

    public abstract void l();
}
