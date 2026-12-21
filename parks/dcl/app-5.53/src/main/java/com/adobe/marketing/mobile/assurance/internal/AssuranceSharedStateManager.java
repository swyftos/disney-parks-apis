package com.adobe.marketing.mobile.assurance.internal;

import com.adobe.marketing.mobile.services.DataStoring;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.NamedCollection;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AssuranceSharedStateManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\bH\u0002J\b\u0010\u000f\u001a\u00020\bH\u0002J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\bH\u0002J\u0012\u0010\u0013\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0001R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/AssuranceSharedStateManager;", "", "dataStoreService", "Lcom/adobe/marketing/mobile/services/DataStoring;", "(Lcom/adobe/marketing/mobile/services/DataStoring;)V", "assuranceDataStore", "Lcom/adobe/marketing/mobile/services/NamedCollection;", "assuranceSharedState", "Lcom/adobe/marketing/mobile/assurance/internal/AssuranceSharedState;", "getAssuranceSharedState", "()Lcom/adobe/marketing/mobile/assurance/internal/AssuranceSharedState;", "setAssuranceSharedState", "(Lcom/adobe/marketing/mobile/assurance/internal/AssuranceSharedState;)V", "adjustPersistedState", "persistedState", "loadFromPersistence", "persist", "", "stateToPersist", "setSessionId", AssuranceConstants.SocketURLKeys.SESSION_ID, "", "Companion", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AssuranceSharedStateManager {
    private static final String LOG_TAG = "AssuranceSharedStateManager";
    private final NamedCollection assuranceDataStore;
    private AssuranceSharedState assuranceSharedState;

    public AssuranceSharedStateManager(DataStoring dataStoring) {
        Intrinsics.checkNotNullParameter(dataStoring, "dataStoreService");
        this.assuranceDataStore = dataStoring.getNamedCollection(AssuranceConstants.DataStoreKeys.DATASTORE_NAME);
        this.assuranceSharedState = adjustPersistedState(loadFromPersistence());
    }

    public final AssuranceSharedState getAssuranceSharedState() {
        return this.assuranceSharedState;
    }

    public final void setAssuranceSharedState(AssuranceSharedState assuranceSharedState) {
        Intrinsics.checkNotNullParameter(assuranceSharedState, "<set-?>");
        this.assuranceSharedState = assuranceSharedState;
    }

    @JvmName(name = "setSessionId")
    public final void setSessionId(String sessionId) {
        AssuranceSharedState assuranceSharedState = this.assuranceSharedState;
        if (sessionId == null) {
            sessionId = "";
        }
        AssuranceSharedState assuranceSharedStateCopy$default = AssuranceSharedState.copy$default(assuranceSharedState, null, sessionId, 1, null);
        this.assuranceSharedState = assuranceSharedStateCopy$default;
        persist(assuranceSharedStateCopy$default);
    }

    private final AssuranceSharedState loadFromPersistence() {
        NamedCollection namedCollection = this.assuranceDataStore;
        if (namedCollection == null) {
            return new AssuranceSharedState("", "");
        }
        String string = namedCollection.getString("clientid", "");
        String string2 = this.assuranceDataStore.getString("sessionid", "");
        Log.debug("Assurance", LOG_TAG, "Assurance state loaded, sessionID : " + string2 + " and clientId " + string + " from persistence.", new Object[0]);
        Intrinsics.checkNotNullExpressionValue(string, "persistedClientId");
        Intrinsics.checkNotNullExpressionValue(string2, "persistedSessionId");
        return new AssuranceSharedState(string, string2);
    }

    private final AssuranceSharedState adjustPersistedState(AssuranceSharedState persistedState) {
        if (persistedState.getClientId().length() == 0) {
            Log.warning("Assurance", LOG_TAG, "Assurance clientId persisted is empty, generating a new one.", new Object[0]);
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
            persistedState = new AssuranceSharedState(string, persistedState.getSessionId());
        }
        persist(persistedState);
        return persistedState;
    }

    private final void persist(AssuranceSharedState stateToPersist) {
        if (this.assuranceDataStore == null) {
            Log.warning("Assurance", LOG_TAG, "Assurance datastore is null, unable to persist assurance state.", new Object[0]);
            return;
        }
        if (StringsKt.isBlank(stateToPersist.getClientId())) {
            this.assuranceDataStore.remove("clientid");
        } else {
            this.assuranceDataStore.setString("clientid", stateToPersist.getClientId());
        }
        if (StringsKt.isBlank(stateToPersist.getSessionId())) {
            this.assuranceDataStore.remove("sessionid");
        } else {
            this.assuranceDataStore.setString("sessionid", stateToPersist.getSessionId());
        }
    }
}
