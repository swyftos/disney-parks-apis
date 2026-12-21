package com.adobe.marketing.mobile;

import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public abstract class ExtensionApi {
    public abstract SharedStateResolver createPendingSharedState(Event event);

    public abstract SharedStateResolver createPendingXDMSharedState(Event event);

    public abstract void createSharedState(Map<String, Object> map, Event event);

    public abstract void createXDMSharedState(Map<String, Object> map, Event event);

    public abstract void dispatch(Event event);

    public abstract void getHistoricalEvents(EventHistoryRequest[] eventHistoryRequestArr, boolean z, EventHistoryResultHandler<Integer> eventHistoryResultHandler);

    public abstract SharedStateResult getSharedState(String str, Event event, boolean z, SharedStateResolution sharedStateResolution);

    public abstract SharedStateResult getXDMSharedState(String str, Event event, boolean z, SharedStateResolution sharedStateResolution);

    public abstract void registerEventListener(String str, String str2, ExtensionEventListener extensionEventListener);

    public abstract void startEvents();

    public abstract void stopEvents();

    public abstract void unregisterExtension();
}
