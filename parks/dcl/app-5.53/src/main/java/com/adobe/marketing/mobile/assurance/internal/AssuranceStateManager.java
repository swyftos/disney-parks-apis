package com.adobe.marketing.mobile.assurance.internal;

import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.EventSource;
import com.adobe.marketing.mobile.EventType;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.SharedStateResolution;
import com.adobe.marketing.mobile.SharedStateResult;
import com.adobe.marketing.mobile.SharedStateStatus;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.adobe.marketing.mobile.services.DataStoring;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.adobe.marketing.mobile.util.DataReader;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AssuranceStateManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u0000 )2\u00020\u0001:\u0001)B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0017\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\n\u001a\u00020\u000bH\u0001J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0001J\b\u0010\u000f\u001a\u00020\u0010H\u0001J&\u0010\u0011\u001a\u00020\u00102\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u0010H\u0002J\u0010\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0017H\u0001J\b\u0010\u0018\u001a\u00020\u0010H\u0001J\u001e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u0010H\u0002J\u0012\u0010\u001c\u001a\u00020\u00172\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0002J\u0012\u0010\u001f\u001a\u00020\u000b2\b\u0010 \u001a\u0004\u0018\u00010\tH\u0001J8\u0010!\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u00102\u0016\u0010#\u001a\u0012\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00132\u0006\u0010$\u001a\u00020\u0010H\u0002J\u0012\u0010%\u001a\u00020\u000b2\b\u0010&\u001a\u0004\u0018\u00010\u0010H\u0001J\u0010\u0010'\u001a\u00020\u00102\u0006\u0010(\u001a\u00020\u0010H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/AssuranceStateManager;", "", "extensionApi", "Lcom/adobe/marketing/mobile/ExtensionApi;", "(Lcom/adobe/marketing/mobile/ExtensionApi;)V", "assuranceSharedStateManager", "Lcom/adobe/marketing/mobile/assurance/internal/AssuranceSharedStateManager;", "(Lcom/adobe/marketing/mobile/ExtensionApi;Lcom/adobe/marketing/mobile/assurance/internal/AssuranceSharedStateManager;)V", "lastSDKEvent", "Lcom/adobe/marketing/mobile/Event;", "clearAssuranceSharedState", "", "getAllExtensionStateData", "", "Lcom/adobe/marketing/mobile/assurance/internal/AssuranceEvent;", "getClientId", "", "getFriendlyExtensionName", "extensionsMap", "", "extensionName", "getOrgId", "urlEncoded", "", "getSessionId", "getStateForExtension", "stateOwner", "eventName", "isSharedStateSet", "result", "Lcom/adobe/marketing/mobile/SharedStateResult;", "onSDKEvent", TextModalViewModel.CODE_POINT_EVENT, "prepareSharedStateEvent", "owner", "stateContent", "stateType", "shareAssuranceSharedState", "sessionID", "urlEncode", MessagingConstants.ContentCard.UIKeys.CONTENT, "Companion", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nAssuranceStateManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AssuranceStateManager.kt\ncom/adobe/marketing/mobile/assurance/internal/AssuranceStateManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,324:1\n1855#2,2:325\n*S KotlinDebug\n*F\n+ 1 AssuranceStateManager.kt\ncom/adobe/marketing/mobile/assurance/internal/AssuranceStateManager\n*L\n186#1:325,2\n*E\n"})
public final class AssuranceStateManager {
    private static final String LOG_TAG = "AssuranceStateManager";
    private final AssuranceSharedStateManager assuranceSharedStateManager;
    private final ExtensionApi extensionApi;
    private Event lastSDKEvent;

    /* JADX WARN: Illegal instructions before constructor call */
    public AssuranceStateManager(ExtensionApi extensionApi) {
        Intrinsics.checkNotNullParameter(extensionApi, "extensionApi");
        DataStoring dataStoreService = ServiceProvider.getInstance().getDataStoreService();
        Intrinsics.checkNotNullExpressionValue(dataStoreService, "getInstance().dataStoreService");
        this(extensionApi, new AssuranceSharedStateManager(dataStoreService));
    }

    public AssuranceStateManager(ExtensionApi extensionApi, AssuranceSharedStateManager assuranceSharedStateManager) {
        Intrinsics.checkNotNullParameter(extensionApi, "extensionApi");
        Intrinsics.checkNotNullParameter(assuranceSharedStateManager, "assuranceSharedStateManager");
        this.extensionApi = extensionApi;
        this.assuranceSharedStateManager = assuranceSharedStateManager;
    }

    @JvmName(name = "getSessionId")
    public final String getSessionId() {
        return this.assuranceSharedStateManager.getAssuranceSharedState().getSessionId();
    }

    @JvmName(name = "getClientId")
    public final String getClientId() {
        return this.assuranceSharedStateManager.getAssuranceSharedState().getClientId();
    }

    @JvmName(name = "onSDKEvent")
    public final void onSDKEvent(Event event) {
        this.lastSDKEvent = event;
    }

    @JvmName(name = "shareAssuranceSharedState")
    public final void shareAssuranceSharedState(String sessionID) {
        this.assuranceSharedStateManager.setSessionId(sessionID);
        Map<String, Object> mapAsMap$assurance_phoneRelease = this.assuranceSharedStateManager.getAssuranceSharedState().asMap$assurance_phoneRelease();
        Log.debug("Assurance", LOG_TAG, "Assurance shared state updated: \n " + mapAsMap$assurance_phoneRelease, new Object[0]);
        this.extensionApi.createSharedState(mapAsMap$assurance_phoneRelease, this.lastSDKEvent);
    }

    @JvmName(name = "clearAssuranceSharedState")
    public final void clearAssuranceSharedState() {
        this.assuranceSharedStateManager.setSessionId(null);
        this.extensionApi.createSharedState(MapsKt.emptyMap(), null);
        Log.debug("Assurance", LOG_TAG, "Assurance shared state cleared", new Object[0]);
    }

    @JvmName(name = "getOrgId")
    public final String getOrgId(boolean urlEncoded) {
        SharedStateResult sharedState = this.extensionApi.getSharedState("com.adobe.module.configuration", this.lastSDKEvent, false, SharedStateResolution.ANY);
        if (!isSharedStateSet(sharedState)) {
            Log.error("Assurance", LOG_TAG, "SDK configuration is not available to read OrgId", new Object[0]);
            return "";
        }
        Map<String, Object> value = sharedState != null ? sharedState.getValue() : null;
        if (value == null || value.isEmpty()) {
            Log.error("Assurance", LOG_TAG, "SDK configuration is not available to read OrgId", new Object[0]);
            return "";
        }
        String strOptString = DataReader.optString(value, "experienceCloud.org", "");
        if (strOptString == null || strOptString.length() == 0) {
            Log.debug("Assurance", LOG_TAG, "Org id is null or empty", new Object[0]);
            return "";
        }
        if (!urlEncoded) {
            Intrinsics.checkNotNullExpressionValue(strOptString, "{\n            orgId\n        }");
            return strOptString;
        }
        Intrinsics.checkNotNullExpressionValue(strOptString, "orgId");
        return urlEncode(strOptString);
    }

    @JvmName(name = "getAllExtensionStateData")
    public final List<AssuranceEvent> getAllExtensionStateData() {
        ArrayList arrayList = new ArrayList();
        SharedStateResult sharedState = this.extensionApi.getSharedState("com.adobe.module.eventhub", this.lastSDKEvent, false, SharedStateResolution.ANY);
        if (isSharedStateSet(sharedState)) {
            Map<String, Object> value = sharedState != null ? sharedState.getValue() : null;
            if (value != null && !value.isEmpty()) {
                arrayList.addAll(getStateForExtension("com.adobe.module.eventhub", "EventHub State"));
                Map<String, ? extends Object> mapOptTypedMap = DataReader.optTypedMap(Object.class, value, "extensions", (Map) null);
                if (mapOptTypedMap != null) {
                    for (String str : mapOptTypedMap.keySet()) {
                        Intrinsics.checkNotNullExpressionValue(str, "extensionName");
                        arrayList.addAll(getStateForExtension(str, getFriendlyExtensionName(mapOptTypedMap, str) + " State"));
                    }
                }
            }
        }
        return arrayList;
    }

    private final List<AssuranceEvent> getStateForExtension(String stateOwner, String eventName) {
        ArrayList arrayList = new ArrayList();
        ExtensionApi extensionApi = this.extensionApi;
        Event event = this.lastSDKEvent;
        SharedStateResolution sharedStateResolution = SharedStateResolution.ANY;
        SharedStateResult sharedState = extensionApi.getSharedState(stateOwner, event, false, sharedStateResolution);
        if (isSharedStateSet(sharedState)) {
            Map<String, Object> value = sharedState != null ? sharedState.getValue() : null;
            if (value != null && !value.isEmpty()) {
                arrayList.add(prepareSharedStateEvent(stateOwner, eventName, sharedState != null ? sharedState.getValue() : null, AssuranceConstants.PayloadDataKeys.STATE_DATA));
            }
        }
        SharedStateResult xDMSharedState = this.extensionApi.getXDMSharedState(stateOwner, this.lastSDKEvent, false, sharedStateResolution);
        if (isSharedStateSet(xDMSharedState)) {
            Map<String, Object> value2 = xDMSharedState != null ? xDMSharedState.getValue() : null;
            if (value2 != null && !value2.isEmpty()) {
                arrayList.add(prepareSharedStateEvent(stateOwner, eventName, xDMSharedState != null ? xDMSharedState.getValue() : null, AssuranceConstants.PayloadDataKeys.XDM_STATE_DATA));
            }
        }
        return arrayList;
    }

    private final AssuranceEvent prepareSharedStateEvent(String owner, String eventName, Map<String, ? extends Object> stateContent, String stateType) {
        HashMap map = new HashMap();
        map.put(AssuranceConstants.GenericEventPayloadKey.ACP_EXTENSION_EVENT_NAME, eventName);
        map.put(AssuranceConstants.GenericEventPayloadKey.ACP_EXTENSION_EVENT_TYPE, EventType.HUB);
        map.put(AssuranceConstants.GenericEventPayloadKey.ACP_EXTENSION_EVENT_SOURCE, EventSource.SHARED_STATE);
        map.put(AssuranceConstants.GenericEventPayloadKey.ACP_EXTENSION_EVENT_DATA, MapsKt.mapOf(TuplesKt.to("stateowner", owner)));
        HashMap map2 = new HashMap();
        map2.put(stateType, stateContent);
        map.put("metadata", map2);
        return new AssuranceEvent(AssuranceConstants.AssuranceEventType.GENERIC, map);
    }

    private final String getFriendlyExtensionName(Map<String, ? extends Object> extensionsMap, String extensionName) {
        try {
            Object obj = extensionsMap.get(extensionName);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
            Object obj2 = ((Map) obj).get("friendlyName");
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
            return (String) obj2;
        } catch (Exception unused) {
            return extensionName;
        }
    }

    private final String urlEncode(String content) {
        try {
            String strEncode = URLEncoder.encode(content, "UTF-8");
            Intrinsics.checkNotNullExpressionValue(strEncode, "{\n            URLEncoder…ntent, \"UTF-8\")\n        }");
            return strEncode;
        } catch (UnsupportedEncodingException e) {
            Log.debug("Assurance", LOG_TAG, "Error while encoding the content. Error %s", e.getLocalizedMessage());
            return "";
        }
    }

    private final boolean isSharedStateSet(SharedStateResult result) {
        return result != null && result.getStatus() == SharedStateStatus.SET;
    }
}
