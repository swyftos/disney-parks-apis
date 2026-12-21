package com.adobe.marketing.mobile.edge.consent;

import com.adobe.marketing.mobile.EventSource;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.NamedCollection;
import com.adobe.marketing.mobile.util.JSONUtils;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Instrumented
final class ConsentManager {
    private static final String LOG_SOURCE = "ConsentManager";
    Consents defaultConsents;
    private final NamedCollection namedCollection;
    private Consents userOptedConsents;

    ConsentManager(NamedCollection namedCollection) {
        this.namedCollection = namedCollection;
        Consents consentsLoadConsentsFromPersistence = loadConsentsFromPersistence();
        this.userOptedConsents = consentsLoadConsentsFromPersistence;
        if (consentsLoadConsentsFromPersistence == null) {
            this.userOptedConsents = new Consents(new HashMap());
        }
    }

    void mergeAndPersist(Consents consents) {
        this.userOptedConsents.merge(consents);
        saveConsentsToPersistence(this.userOptedConsents);
    }

    boolean updateDefaultConsents(Consents consents) {
        Consents currentConsents = getCurrentConsents();
        this.defaultConsents = consents;
        return !currentConsents.equals(getCurrentConsents());
    }

    Consents getCurrentConsents() {
        Consents consents = this.defaultConsents;
        if (consents == null || consents.isEmpty()) {
            return new Consents(this.userOptedConsents);
        }
        Consents consents2 = new Consents(this.defaultConsents);
        consents2.merge(this.userOptedConsents);
        return consents2;
    }

    private Consents loadConsentsFromPersistence() {
        NamedCollection namedCollection = this.namedCollection;
        if (namedCollection == null) {
            Log.warning("Consent", LOG_SOURCE, "loadConsentsFromPersistence failed due to unexpected null namedCollection.", new Object[0]);
            return null;
        }
        String string = namedCollection.getString(EventSource.CONSENT_PREFERENCE, null);
        if (string == null) {
            Log.trace("Consent", LOG_SOURCE, "No previous consents were stored in persistence. Current consent is null.", new Object[0]);
            return null;
        }
        try {
            return new Consents((Map<String, Object>) JSONUtils.toMap(new JSONObject(string)));
        } catch (JSONException unused) {
            Log.debug("Consent", LOG_SOURCE, "Serialization error while reading consent jsonString from persistence. Unable to load saved consents from persistence.", new Object[0]);
            return null;
        }
    }

    private void saveConsentsToPersistence(Consents consents) {
        if (this.namedCollection == null) {
            Log.warning("Consent", LOG_SOURCE, "saveConsentsToPersistence failed due to unexpected null namedCollection.", new Object[0]);
        } else if (consents.isEmpty()) {
            this.namedCollection.remove(EventSource.CONSENT_PREFERENCE);
        } else {
            this.namedCollection.setString(EventSource.CONSENT_PREFERENCE, JSONObjectInstrumentation.toString(new JSONObject(consents.asXDMMap())));
        }
    }
}
