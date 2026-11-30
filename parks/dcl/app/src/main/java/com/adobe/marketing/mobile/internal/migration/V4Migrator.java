package com.adobe.marketing.mobile.internal.migration;

import android.content.Context;
import android.content.SharedPreferences;
import com.adobe.marketing.mobile.MobilePrivacyStatus;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.NamedCollection;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.newrelic.agent.android.agentdata.HexAttribute;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: V4Migrator.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\u0006\u0010\u0011\u001a\u00020\u0012J\b\u0010\u0013\u001a\u00020\u0012H\u0002J\b\u0010\u0014\u001a\u00020\u0012H\u0002J\b\u0010\u0015\u001a\u00020\u0012H\u0002J\b\u0010\u0016\u001a\u00020\u0012H\u0002R\u0014\u0010\u0003\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0005R\u0014\u0010\u0007\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u001d\u0010\b\u001a\u0004\u0018\u00010\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/adobe/marketing/mobile/internal/migration/V4Migrator;", "", "()V", "isConfigurationMigrationRequired", "", "()Z", "isMigrationRequired", "isVisitorIdMigrationRequired", "v4SharedPreferences", "Landroid/content/SharedPreferences;", "getV4SharedPreferences", "()Landroid/content/SharedPreferences;", "v4SharedPreferences$delegate", "Lkotlin/Lazy;", "convertMsToSec", "", HexAttribute.HEX_ATTR_TIMESTAMP_MS, "migrate", "", "migrateConfigurationLocalStorage", "migrateLocalStorage", "migrateVisitorId", "removeV4Databases", "Companion", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nV4Migrator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 V4Migrator.kt\ncom/adobe/marketing/mobile/internal/migration/V4Migrator\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,461:1\n1855#2,2:462\n*S KotlinDebug\n*F\n+ 1 V4Migrator.kt\ncom/adobe/marketing/mobile/internal/migration/V4Migrator\n*L\n430#1:462,2\n*E\n"})
public final class V4Migrator {
    private static final String LOG_TAG = "MobileCore/V4Migrator";

    /* JADX INFO: renamed from: v4SharedPreferences$delegate, reason: from kotlin metadata */
    private final Lazy v4SharedPreferences = LazyKt.lazy(new Function0<SharedPreferences>() { // from class: com.adobe.marketing.mobile.internal.migration.V4Migrator$v4SharedPreferences$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final SharedPreferences invoke() {
            Context applicationContext = ServiceProvider.getInstance().getAppContextService().getApplicationContext();
            if (applicationContext != null) {
                return applicationContext.getSharedPreferences(MigrationConstants.V4.DATASTORE_NAME, 0);
            }
            return null;
        }
    });

    private final SharedPreferences getV4SharedPreferences() {
        return (SharedPreferences) this.v4SharedPreferences.getValue();
    }

    private final boolean isMigrationRequired() {
        SharedPreferences v4SharedPreferences = getV4SharedPreferences();
        if (v4SharedPreferences != null) {
            return v4SharedPreferences.contains(MigrationConstants.V4.Lifecycle.INSTALL_DATE);
        }
        return false;
    }

    private final boolean isConfigurationMigrationRequired() {
        SharedPreferences v4SharedPreferences = getV4SharedPreferences();
        if (v4SharedPreferences != null) {
            return v4SharedPreferences.contains(MigrationConstants.V4.Configuration.GLOBAL_PRIVACY_KEY);
        }
        return false;
    }

    private final boolean isVisitorIdMigrationRequired() {
        NamedCollection namedCollection = ServiceProvider.getInstance().getDataStoreService().getNamedCollection(MigrationConstants.V5.Identity.DATASTORE_NAME);
        if (namedCollection != null) {
            return namedCollection.contains(MigrationConstants.V5.Identity.VISITOR_ID);
        }
        return false;
    }

    public final void migrate() {
        if (getV4SharedPreferences() == null) {
            Log.debug(CoreConstants.LOG_TAG, LOG_TAG, "%s (v4 shared preferences), failed to migrate v4 storage", Log.UNEXPECTED_NULL_VALUE);
        }
        if (isMigrationRequired()) {
            Log.debug(CoreConstants.LOG_TAG, LOG_TAG, "Migrating Adobe SDK v4 SharedPreferences for use with AEP SDK.", new Object[0]);
            migrateLocalStorage();
            migrateConfigurationLocalStorage();
            removeV4Databases();
            Log.debug(CoreConstants.LOG_TAG, LOG_TAG, "Full migration of v4 SharedPreferences successful.", new Object[0]);
        } else if (isConfigurationMigrationRequired()) {
            Log.debug(CoreConstants.LOG_TAG, LOG_TAG, "Migrating Adobe SDK v4 Configuration SharedPreferences for use with AEP SDK.", new Object[0]);
            migrateConfigurationLocalStorage();
            Log.debug(CoreConstants.LOG_TAG, LOG_TAG, "Full migration of v4 Configuration SharedPreferences successful.", new Object[0]);
        }
        if (isVisitorIdMigrationRequired()) {
            Log.debug(CoreConstants.LOG_TAG, LOG_TAG, "Migrating visitor identifier from Identity to Analytics.", new Object[0]);
            migrateVisitorId();
            Log.debug(CoreConstants.LOG_TAG, LOG_TAG, "Full migration of visitor identifier from Identity to Analytics successful.", new Object[0]);
        }
    }

    private final void migrateLocalStorage() {
        SharedPreferences v4SharedPreferences = getV4SharedPreferences();
        if (v4SharedPreferences == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = v4SharedPreferences.edit();
        NamedCollection namedCollection = ServiceProvider.getInstance().getDataStoreService().getNamedCollection(MigrationConstants.V5.MobileServices.DATASTORE_NAME);
        long j = v4SharedPreferences.getLong(MigrationConstants.V4.Lifecycle.INSTALL_DATE, 0L);
        if (j > 0) {
            namedCollection.setLong(MigrationConstants.V5.MobileServices.DEFAULTS_KEY_INSTALLDATE, convertMsToSec(j));
        }
        namedCollection.setString("ADMS_Referrer_ContextData_Json_String", v4SharedPreferences.getString("ADMS_Referrer_ContextData_Json_String", null));
        namedCollection.setString("utm_source", v4SharedPreferences.getString("utm_source", null));
        namedCollection.setString("utm_medium", v4SharedPreferences.getString("utm_medium", null));
        namedCollection.setString("utm_term", v4SharedPreferences.getString("utm_term", null));
        namedCollection.setString("utm_content", v4SharedPreferences.getString("utm_content", null));
        namedCollection.setString("utm_campaign", v4SharedPreferences.getString("utm_campaign", null));
        namedCollection.setString("trackingcode", v4SharedPreferences.getString("trackingcode", null));
        namedCollection.setString("messagesBlackList", v4SharedPreferences.getString("messagesBlackList", null));
        editorEdit.remove("utm_source");
        editorEdit.remove("utm_medium");
        editorEdit.remove("utm_term");
        editorEdit.remove("utm_content");
        editorEdit.remove("utm_campaign");
        editorEdit.remove("trackingcode");
        editorEdit.remove("messagesBlackList");
        editorEdit.apply();
        Log.debug(CoreConstants.LOG_TAG, LOG_TAG, "Migration complete for Mobile Services data.", new Object[0]);
        ServiceProvider.getInstance().getDataStoreService().getNamedCollection(MigrationConstants.V5.Acquisition.DATASTORE_NAME).setString("ADMS_Referrer_ContextData_Json_String", v4SharedPreferences.getString("ADMS_Referrer_ContextData_Json_String", null));
        editorEdit.remove("ADMS_Referrer_ContextData_Json_String");
        editorEdit.apply();
        Log.debug(CoreConstants.LOG_TAG, LOG_TAG, "Migration complete for Acquisition data.", new Object[0]);
        NamedCollection namedCollection2 = ServiceProvider.getInstance().getDataStoreService().getNamedCollection("AnalyticsDataStorage");
        namedCollection2.setString("ADOBEMOBILE_STOREDDEFAULTS_AID", v4SharedPreferences.getString("ADOBEMOBILE_STOREDDEFAULTS_AID", null));
        namedCollection2.setBoolean("ADOBEMOBILE_STOREDDEFAULTS_IGNORE_AID", v4SharedPreferences.getBoolean("ADOBEMOBILE_STOREDDEFAULTS_IGNORE_AID", false));
        namedCollection2.setString("ADOBEMOBILE_STOREDDEFAULTS_VISITOR_IDENTIFIER", v4SharedPreferences.getString(MigrationConstants.V4.Identity.VISITOR_ID, null));
        editorEdit.remove("ADOBEMOBILE_STOREDDEFAULTS_AID");
        editorEdit.remove("ADOBEMOBILE_STOREDDEFAULTS_IGNORE_AID");
        editorEdit.remove(MigrationConstants.V4.Analytics.LAST_KNOWN_TIMESTAMP);
        editorEdit.apply();
        Log.debug(CoreConstants.LOG_TAG, LOG_TAG, "Migration complete for Analytics data.", new Object[0]);
        ServiceProvider.getInstance().getDataStoreService().getNamedCollection(MigrationConstants.V5.AudienceManager.DATASTORE_NAME).setString("AAMUserId", v4SharedPreferences.getString("AAMUserId", null));
        editorEdit.remove("AAMUserId");
        editorEdit.remove("AAMUserProfile");
        editorEdit.apply();
        Log.debug(CoreConstants.LOG_TAG, LOG_TAG, "Migration complete for Audience Manager data.", new Object[0]);
        NamedCollection namedCollection3 = ServiceProvider.getInstance().getDataStoreService().getNamedCollection(MigrationConstants.V5.Identity.DATASTORE_NAME);
        namedCollection3.setString(MigrationConstants.V5.Identity.MID, v4SharedPreferences.getString(MigrationConstants.V4.Identity.MID, null));
        namedCollection3.setString(MigrationConstants.V5.Identity.BLOB, v4SharedPreferences.getString(MigrationConstants.V4.Identity.BLOB, null));
        namedCollection3.setString(MigrationConstants.V5.Identity.HINT, v4SharedPreferences.getString(MigrationConstants.V4.Identity.HINT, null));
        namedCollection3.setString(MigrationConstants.V5.Identity.VISITOR_IDS, v4SharedPreferences.getString(MigrationConstants.V4.Identity.VISITOR_IDS, null));
        namedCollection3.setBoolean(MigrationConstants.V5.Identity.PUSH_ENABLED, v4SharedPreferences.getBoolean(MigrationConstants.V4.Identity.PUSH_ENABLED, false));
        editorEdit.remove(MigrationConstants.V4.Identity.MID);
        editorEdit.remove(MigrationConstants.V4.Identity.BLOB);
        editorEdit.remove(MigrationConstants.V4.Identity.HINT);
        editorEdit.remove(MigrationConstants.V4.Identity.VISITOR_ID);
        editorEdit.remove(MigrationConstants.V4.Identity.VISITOR_IDS);
        editorEdit.remove(MigrationConstants.V4.Identity.VISITOR_ID_SYNC);
        editorEdit.remove(MigrationConstants.V4.Identity.VISITOR_ID_TTL);
        editorEdit.remove(MigrationConstants.V4.Identity.ADVERTISING_IDENTIFIER);
        editorEdit.remove(MigrationConstants.V4.Identity.PUSH_IDENTIFIER);
        editorEdit.remove(MigrationConstants.V4.Identity.PUSH_ENABLED);
        editorEdit.remove(MigrationConstants.V4.Identity.AID_SYNCED);
        editorEdit.apply();
        Log.debug(CoreConstants.LOG_TAG, LOG_TAG, "Migration complete for Identity (Visitor ID Service) data.", new Object[0]);
        NamedCollection namedCollection4 = ServiceProvider.getInstance().getDataStoreService().getNamedCollection(MigrationConstants.V5.Lifecycle.DATASTORE_NAME);
        if (j > 0) {
            namedCollection4.setLong(MigrationConstants.V5.Lifecycle.INSTALL_DATE, convertMsToSec(j));
        }
        namedCollection4.setString(MigrationConstants.V5.Lifecycle.LAST_VERSION, v4SharedPreferences.getString(MigrationConstants.V4.Lifecycle.LAST_VERSION, null));
        long j2 = v4SharedPreferences.getLong(MigrationConstants.V4.Lifecycle.LAST_USED_DATE, 0L);
        if (j2 > 0) {
            namedCollection4.setLong(MigrationConstants.V5.Lifecycle.LAST_USED_DATE, convertMsToSec(j2));
        }
        namedCollection4.setInt(MigrationConstants.V5.Lifecycle.LAUNCHES, v4SharedPreferences.getInt(MigrationConstants.V4.Lifecycle.LAUNCHES, 0));
        namedCollection4.setBoolean(MigrationConstants.V5.Lifecycle.SUCCESFUL_CLOSE, v4SharedPreferences.getBoolean(MigrationConstants.V4.Lifecycle.SUCCESFUL_CLOSE, false));
        editorEdit.remove(MigrationConstants.V4.Lifecycle.INSTALL_DATE);
        editorEdit.remove(MigrationConstants.V4.Lifecycle.LAST_VERSION);
        editorEdit.remove(MigrationConstants.V4.Lifecycle.LAST_USED_DATE);
        editorEdit.remove(MigrationConstants.V4.Lifecycle.LAUNCHES);
        editorEdit.remove(MigrationConstants.V4.Lifecycle.SUCCESFUL_CLOSE);
        editorEdit.remove(MigrationConstants.V4.Lifecycle.CONTEXT_DATA);
        editorEdit.remove("ADMS_SessionStart");
        editorEdit.remove(MigrationConstants.V4.Lifecycle.PAUSE_DATE);
        editorEdit.remove(MigrationConstants.V4.Lifecycle.LAUNCHES_AFTER_UPGRADE);
        editorEdit.remove(MigrationConstants.V4.Lifecycle.UPGRADE_DATE);
        editorEdit.remove(MigrationConstants.V4.Lifecycle.OS);
        editorEdit.remove(MigrationConstants.V4.Lifecycle.APPLICATION_ID);
        editorEdit.apply();
        Log.debug(CoreConstants.LOG_TAG, LOG_TAG, "Migration complete for Lifecycle data.", new Object[0]);
        NamedCollection namedCollection5 = ServiceProvider.getInstance().getDataStoreService().getNamedCollection(MigrationConstants.V5.Target.DATASTORE_NAME);
        namedCollection5.setString(MigrationConstants.V5.Target.TNT_ID, v4SharedPreferences.getString(MigrationConstants.V4.Target.TNT_ID, null));
        namedCollection5.setString(MigrationConstants.V5.Target.THIRD_PARTY_ID, v4SharedPreferences.getString(MigrationConstants.V4.Target.THIRD_PARTY_ID, null));
        namedCollection5.setString(MigrationConstants.V5.Target.SESSION_ID, v4SharedPreferences.getString(MigrationConstants.V4.Target.SESSION_ID, null));
        namedCollection5.setString(MigrationConstants.V5.Target.EDGE_HOST, v4SharedPreferences.getString(MigrationConstants.V4.Target.EDGE_HOST, null));
        editorEdit.remove(MigrationConstants.V4.Target.TNT_ID);
        editorEdit.remove(MigrationConstants.V4.Target.THIRD_PARTY_ID);
        editorEdit.remove(MigrationConstants.V4.Target.SESSION_ID);
        editorEdit.remove(MigrationConstants.V4.Target.EDGE_HOST);
        editorEdit.remove(MigrationConstants.V4.Target.LAST_TIMESTAMP);
        editorEdit.remove(MigrationConstants.V4.Target.COOKIE_EXPIRES);
        editorEdit.remove(MigrationConstants.V4.Target.COOKIE_VALUE);
        editorEdit.apply();
        Log.debug(CoreConstants.LOG_TAG, LOG_TAG, "Migrating complete for Target data.", new Object[0]);
    }

    private final void migrateConfigurationLocalStorage() {
        MobilePrivacyStatus mobilePrivacyStatus;
        SharedPreferences v4SharedPreferences = getV4SharedPreferences();
        if (v4SharedPreferences == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = v4SharedPreferences.edit();
        NamedCollection namedCollection = ServiceProvider.getInstance().getDataStoreService().getNamedCollection("AdobeMobile_ConfigState");
        int i = v4SharedPreferences.getInt(MigrationConstants.V4.Configuration.GLOBAL_PRIVACY_KEY, -1);
        if (i >= 0 && i < 3) {
            if (i == 0) {
                mobilePrivacyStatus = MobilePrivacyStatus.OPT_IN;
            } else if (i == 1) {
                mobilePrivacyStatus = MobilePrivacyStatus.OPT_OUT;
            } else if (i == 2) {
                mobilePrivacyStatus = MobilePrivacyStatus.UNKNOWN;
            } else {
                mobilePrivacyStatus = MobilePrivacyStatus.UNKNOWN;
            }
            String string = namedCollection.getString("config.overridden.map", null);
            if (string != null) {
                try {
                    JSONObject jSONObject = new JSONObject(string);
                    if (!jSONObject.has("global.privacy")) {
                        jSONObject.put("global.privacy", mobilePrivacyStatus.getValue());
                        namedCollection.setString("config.overridden.map", JSONObjectInstrumentation.toString(jSONObject));
                    } else {
                        Log.debug(CoreConstants.LOG_TAG, LOG_TAG, "V5 configuration data already contains setting for global privacy. V4 global privacy not migrated.", new Object[0]);
                    }
                } catch (JSONException e) {
                    Log.error(CoreConstants.LOG_TAG, LOG_TAG, "Failed to serialize v5 configuration data. Unable to migrate v4 configuration data to v5. %s", e.getLocalizedMessage());
                }
            } else {
                HashMap map = new HashMap();
                map.put("global.privacy", mobilePrivacyStatus.getValue());
                namedCollection.setString("config.overridden.map", JSONObjectInstrumentation.toString(new JSONObject((Map<?, ?>) map)));
            }
        }
        editorEdit.remove(MigrationConstants.V4.Configuration.GLOBAL_PRIVACY_KEY);
        editorEdit.apply();
        Log.debug(CoreConstants.LOG_TAG, LOG_TAG, "Migration complete for Configuration data.", new Object[0]);
    }

    private final void migrateVisitorId() {
        NamedCollection namedCollection = ServiceProvider.getInstance().getDataStoreService().getNamedCollection(MigrationConstants.V5.Identity.DATASTORE_NAME);
        NamedCollection namedCollection2 = ServiceProvider.getInstance().getDataStoreService().getNamedCollection("AnalyticsDataStorage");
        if (namedCollection == null || namedCollection2 == null) {
            Log.debug(CoreConstants.LOG_TAG, LOG_TAG, "%s (Identity or Analytics data store), failed to migrate visitor id.", Log.UNEXPECTED_NULL_VALUE);
            return;
        }
        if (!namedCollection2.contains("ADOBEMOBILE_STOREDDEFAULTS_VISITOR_IDENTIFIER")) {
            namedCollection2.setString("ADOBEMOBILE_STOREDDEFAULTS_VISITOR_IDENTIFIER", namedCollection.getString(MigrationConstants.V5.Identity.VISITOR_ID, null));
        }
        namedCollection.remove(MigrationConstants.V5.Identity.VISITOR_ID);
    }

    private final void removeV4Databases() {
        File applicationCacheDir = ServiceProvider.getInstance().getDeviceInfoService().getApplicationCacheDir();
        if (applicationCacheDir == null) {
            Log.debug(CoreConstants.LOG_TAG, LOG_TAG, "%s (cache directory), failed to delete V4 databases", Log.UNEXPECTED_NULL_VALUE);
            return;
        }
        for (String str : MigrationConstants.V4.INSTANCE.getDATABASE_NAMES()) {
            try {
                File file = new File(applicationCacheDir, str);
                if (file.exists() && file.delete()) {
                    Log.debug(CoreConstants.LOG_TAG, LOG_TAG, "Removed V4 database %s successfully", str);
                }
            } catch (SecurityException e) {
                Log.debug(CoreConstants.LOG_TAG, LOG_TAG, "Failed to delete V4 database with name %s (%s)", str, e);
            }
        }
    }

    private final long convertMsToSec(long timestampMs) {
        return timestampMs / ((long) 1000);
    }
}
