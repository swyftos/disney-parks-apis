package com.adobe.marketing.mobile.assurance.internal;

import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.SharedStateResolution;
import com.adobe.marketing.mobile.SharedStateResult;
import com.adobe.marketing.mobile.SharedStateStatus;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\b\u0000\u0018\u0000 \u00182\u00020\u0001:\u0001-B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ%\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ?\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0016\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00112\u0006\u0010\u0013\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J-\u0010\u0018\u001a\u00020\t2\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00112\u0006\u0010\u0017\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\tH\u0001¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\tH\u0001¢\u0006\u0004\b$\u0010#J\u0019\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010%H\u0001¢\u0006\u0004\b(\u0010)J\u0019\u0010+\u001a\u00020'2\b\u0010*\u001a\u0004\u0018\u00010\tH\u0001¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020'H\u0001¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\t2\u0006\u0010/\u001a\u00020\u001fH\u0001¢\u0006\u0004\b0\u00101J\u0015\u00102\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0001¢\u0006\u0004\b2\u00103R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u00104R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00105R\u0018\u00107\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u00106¨\u00068"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/d0;", "", "Lcom/adobe/marketing/mobile/ExtensionApi;", "extensionApi", "<init>", "(Lcom/adobe/marketing/mobile/ExtensionApi;)V", "Lcom/adobe/marketing/mobile/assurance/internal/c0;", "assuranceSharedStateManager", "(Lcom/adobe/marketing/mobile/ExtensionApi;Lcom/adobe/marketing/mobile/assurance/internal/c0;)V", "", "stateOwner", "eventName", "", "Lcom/adobe/marketing/mobile/assurance/internal/k;", "g", "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;", "owner", "", "stateContent", "stateType", "j", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)Lcom/adobe/marketing/mobile/assurance/internal/k;", "extensionsMap", "extensionName", "d", "(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;", "content", "l", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/adobe/marketing/mobile/SharedStateResult;", "result", "", "h", "(Lcom/adobe/marketing/mobile/SharedStateResult;)Z", "f", "()Ljava/lang/String;", "c", "Lcom/adobe/marketing/mobile/Event;", TextModalViewModel.CODE_POINT_EVENT, "", "i", "(Lcom/adobe/marketing/mobile/Event;)V", "sessionID", "k", "(Ljava/lang/String;)V", "a", "()V", "urlEncoded", "e", "(Z)Ljava/lang/String;", "b", "()Ljava/util/List;", "Lcom/adobe/marketing/mobile/ExtensionApi;", "Lcom/adobe/marketing/mobile/assurance/internal/c0;", "Lcom/adobe/marketing/mobile/Event;", "lastSDKEvent", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nAssuranceStateManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AssuranceStateManager.kt\ncom/adobe/marketing/mobile/assurance/internal/AssuranceStateManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,324:1\n1855#2,2:325\n*S KotlinDebug\n*F\n+ 1 AssuranceStateManager.kt\ncom/adobe/marketing/mobile/assurance/internal/AssuranceStateManager\n*L\n186#1:325,2\n*E\n"})
public final class d0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final ExtensionApi extensionApi;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final c0 assuranceSharedStateManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    private Event lastSDKEvent;

    /* JADX WARN: Illegal instructions before constructor call */
    public d0(@NotNull ExtensionApi extensionApi) {
        Intrinsics.checkNotNullParameter(extensionApi, "extensionApi");
        ld.h hVarD = ld.k0.f().d();
        Intrinsics.checkNotNullExpressionValue(hVarD, "getInstance().dataStoreService");
        this(extensionApi, new c0(hVarD));
    }

    private final String d(Map<String, ? extends Object> extensionsMap, String extensionName) {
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

    private final List<k> g(String stateOwner, String eventName) {
        ArrayList arrayList = new ArrayList();
        ExtensionApi extensionApi = this.extensionApi;
        Event event = this.lastSDKEvent;
        SharedStateResolution sharedStateResolution = SharedStateResolution.ANY;
        SharedStateResult sharedStateResultG = extensionApi.g(stateOwner, event, false, sharedStateResolution);
        if (h(sharedStateResultG)) {
            Map<String, Object> mapB = sharedStateResultG != null ? sharedStateResultG.b() : null;
            if (mapB != null && !mapB.isEmpty()) {
                arrayList.add(j(stateOwner, eventName, sharedStateResultG != null ? sharedStateResultG.b() : null, "state.data"));
            }
        }
        SharedStateResult sharedStateResultH = this.extensionApi.h(stateOwner, this.lastSDKEvent, false, sharedStateResolution);
        if (h(sharedStateResultH)) {
            Map<String, Object> mapB2 = sharedStateResultH != null ? sharedStateResultH.b() : null;
            if (mapB2 != null && !mapB2.isEmpty()) {
                arrayList.add(j(stateOwner, eventName, sharedStateResultH != null ? sharedStateResultH.b() : null, "xdm.state.data"));
            }
        }
        return arrayList;
    }

    private final boolean h(SharedStateResult result) {
        return result != null && result.a() == SharedStateStatus.SET;
    }

    private final k j(String owner, String eventName, Map<String, ? extends Object> stateContent, String stateType) {
        HashMap map = new HashMap();
        map.put("ACPExtensionEventName", eventName);
        map.put("ACPExtensionEventType", "com.adobe.eventType.hub");
        map.put("ACPExtensionEventSource", "com.adobe.eventSource.sharedState");
        map.put("ACPExtensionEventData", MapsKt.mapOf(TuplesKt.to("stateowner", owner)));
        HashMap map2 = new HashMap();
        map2.put(stateType, stateContent);
        map.put("metadata", map2);
        return new k("generic", map);
    }

    private final String l(String content) {
        try {
            String strEncode = URLEncoder.encode(content, "UTF-8");
            Intrinsics.checkNotNullExpressionValue(strEncode, "{\n            URLEncoder…ntent, \"UTF-8\")\n        }");
            return strEncode;
        } catch (UnsupportedEncodingException e) {
            ld.t.a("Assurance", "AssuranceStateManager", "Error while encoding the content. Error %s", e.getLocalizedMessage());
            return "";
        }
    }

    @JvmName(name = "clearAssuranceSharedState")
    public final void a() {
        this.assuranceSharedStateManager.e(null);
        this.extensionApi.c(MapsKt.emptyMap(), null);
        ld.t.a("Assurance", "AssuranceStateManager", "Assurance shared state cleared", new Object[0]);
    }

    @JvmName(name = "getAllExtensionStateData")
    @NotNull
    public final List<k> b() {
        ArrayList arrayList = new ArrayList();
        SharedStateResult sharedStateResultG = this.extensionApi.g("com.adobe.module.eventhub", this.lastSDKEvent, false, SharedStateResolution.ANY);
        if (h(sharedStateResultG)) {
            Map<String, Object> mapB = sharedStateResultG != null ? sharedStateResultG.b() : null;
            if (mapB != null && !mapB.isEmpty()) {
                arrayList.addAll(g("com.adobe.module.eventhub", "EventHub State"));
                Map<String, ? extends Object> mapV = ae.b.v(Object.class, mapB, "extensions", null);
                if (mapV != null) {
                    for (String str : mapV.keySet()) {
                        Intrinsics.checkNotNullExpressionValue(str, "extensionName");
                        arrayList.addAll(g(str, d(mapV, str) + " State"));
                    }
                }
            }
        }
        return arrayList;
    }

    @JvmName(name = "getClientId")
    @NotNull
    public final String c() {
        return this.assuranceSharedStateManager.getAssuranceSharedState().getClientId();
    }

    @JvmName(name = "getOrgId")
    @NotNull
    public final String e(boolean urlEncoded) {
        SharedStateResult sharedStateResultG = this.extensionApi.g("com.adobe.module.configuration", this.lastSDKEvent, false, SharedStateResolution.ANY);
        if (!h(sharedStateResultG)) {
            ld.t.b("Assurance", "AssuranceStateManager", "SDK configuration is not available to read OrgId", new Object[0]);
            return "";
        }
        Map<String, Object> mapB = sharedStateResultG != null ? sharedStateResultG.b() : null;
        if (mapB == null || mapB.isEmpty()) {
            ld.t.b("Assurance", "AssuranceStateManager", "SDK configuration is not available to read OrgId", new Object[0]);
            return "";
        }
        String strQ = ae.b.q(mapB, "experienceCloud.org", "");
        if (strQ == null || strQ.length() == 0) {
            ld.t.a("Assurance", "AssuranceStateManager", "Org id is null or empty", new Object[0]);
            return "";
        }
        if (urlEncoded) {
            Intrinsics.checkNotNullExpressionValue(strQ, "orgId");
            return l(strQ);
        }
        Intrinsics.checkNotNullExpressionValue(strQ, "{\n            orgId\n        }");
        return strQ;
    }

    @JvmName(name = "getSessionId")
    @NotNull
    public final String f() {
        return this.assuranceSharedStateManager.getAssuranceSharedState().getSessionId();
    }

    @JvmName(name = "onSDKEvent")
    public final void i(@Nullable Event event) {
        this.lastSDKEvent = event;
    }

    @JvmName(name = "shareAssuranceSharedState")
    public final void k(@Nullable String sessionID) {
        this.assuranceSharedStateManager.e(sessionID);
        Map<String, Object> mapA = this.assuranceSharedStateManager.getAssuranceSharedState().a();
        ld.t.a("Assurance", "AssuranceStateManager", "Assurance shared state updated: \n " + mapA, new Object[0]);
        this.extensionApi.c(mapA, this.lastSDKEvent);
    }

    public d0(@NotNull ExtensionApi extensionApi, @NotNull c0 c0Var) {
        Intrinsics.checkNotNullParameter(extensionApi, "extensionApi");
        Intrinsics.checkNotNullParameter(c0Var, "assuranceSharedStateManager");
        this.extensionApi = extensionApi;
        this.assuranceSharedStateManager = c0Var;
    }
}
