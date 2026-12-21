package com.adobe.marketing.mobile.assurance.internal;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AssuranceSharedState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u0019\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\fH\u0000¢\u0006\u0002\b\rJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/AssuranceSharedState;", "", "clientId", "", AssuranceConstants.SocketURLKeys.SESSION_ID, "(Ljava/lang/String;Ljava/lang/String;)V", "getClientId", "()Ljava/lang/String;", "integrationId", "getIntegrationId", "getSessionId", "asMap", "", "asMap$assurance_phoneRelease", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class AssuranceSharedState {
    private final String clientId;
    private final String sessionId;

    public static /* synthetic */ AssuranceSharedState copy$default(AssuranceSharedState assuranceSharedState, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = assuranceSharedState.clientId;
        }
        if ((i & 2) != 0) {
            str2 = assuranceSharedState.sessionId;
        }
        return assuranceSharedState.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getClientId() {
        return this.clientId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    public final AssuranceSharedState copy(String clientId, String sessionId) {
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(sessionId, AssuranceConstants.SocketURLKeys.SESSION_ID);
        return new AssuranceSharedState(clientId, sessionId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AssuranceSharedState)) {
            return false;
        }
        AssuranceSharedState assuranceSharedState = (AssuranceSharedState) other;
        return Intrinsics.areEqual(this.clientId, assuranceSharedState.clientId) && Intrinsics.areEqual(this.sessionId, assuranceSharedState.sessionId);
    }

    public int hashCode() {
        return (this.clientId.hashCode() * 31) + this.sessionId.hashCode();
    }

    public String toString() {
        return "AssuranceSharedState(clientId=" + this.clientId + ", sessionId=" + this.sessionId + ')';
    }

    public AssuranceSharedState(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "clientId");
        Intrinsics.checkNotNullParameter(str2, AssuranceConstants.SocketURLKeys.SESSION_ID);
        this.clientId = str;
        this.sessionId = str2;
    }

    public final String getClientId() {
        return this.clientId;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    private final String getIntegrationId() {
        if (!StringsKt.isBlank(this.clientId) && !StringsKt.isBlank(this.sessionId)) {
            return this.sessionId + '|' + this.clientId;
        }
        return "";
    }

    public final Map<String, Object> asMap$assurance_phoneRelease() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!StringsKt.isBlank(this.clientId)) {
            linkedHashMap.put("clientid", this.clientId);
        }
        if (!StringsKt.isBlank(this.sessionId)) {
            linkedHashMap.put("sessionid", this.sessionId);
        }
        if (!StringsKt.isBlank(getIntegrationId())) {
            linkedHashMap.put(AssuranceConstants.SharedStateKeys.ASSURANCE_STATE_INTEGRATION_ID, getIntegrationId());
        }
        return linkedHashMap;
    }
}
