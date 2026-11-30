package com.adobe.marketing.mobile.edge.consent;

import com.adobe.marketing.mobile.EventSource;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.NamedCollection;
import com.adobe.marketing.mobile.util.JSONUtils;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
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

    boolean mergeAndPersist(Consents consents) {
        Consents currentConsents = getCurrentConsents();
        this.userOptedConsents.merge(consents);
        saveConsentsToPersistence(this.userOptedConsents);
        return !currentConsents.equalsIgnoreTimestamp(getCurrentConsents());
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

    boolean evaluateCollectConsentTransition() {
        String collectVal = getCurrentConsents().getCollectVal();
        if ("p".equals(collectVal)) {
            return false;
        }
        String lastDefinitiveCollectConsent = getLastDefinitiveCollectConsent();
        if (!equals(collectVal, lastDefinitiveCollectConsent)) {
            setLastDefinitiveCollectConsent(collectVal);
        }
        return "y".equals(collectVal) && !"y".equals(lastDefinitiveCollectConsent);
    }

    String getLastDefinitiveCollectConsent() {
        NamedCollection namedCollection = this.namedCollection;
        if (namedCollection == null) {
            return null;
        }
        return namedCollection.getString("consent.lastDefinitiveCollect", null);
    }

    private void setLastDefinitiveCollectConsent(String str) {
        NamedCollection namedCollection = this.namedCollection;
        if (namedCollection == null) {
            return;
        }
        if (str == null) {
            namedCollection.remove("consent.lastDefinitiveCollect");
        } else {
            namedCollection.setString("consent.lastDefinitiveCollect", str);
        }
    }

    private static boolean equals(String str, String str2) {
        if (str == null) {
            return str2 == null;
        }
        return str.equals(str2);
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
            return new Consents(JSONUtils.toMap(new JSONObject(string)));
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
            JSONObject jSONObject = new JSONObject(consents.asXDMMap());
            this.namedCollection.setString(EventSource.CONSENT_PREFERENCE, !(jSONObject instanceof JSONObject) ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject));
        }
    }
}
