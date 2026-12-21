package com.adobe.marketing.mobile.internal.configuration;

import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.adobe.marketing.mobile.internal.util.FileUtils;
import com.adobe.marketing.mobile.internal.util.JSONExtensionsKt;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.NamedCollection;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.adobe.marketing.mobile.services.caching.CacheResult;
import com.adobe.marketing.mobile.util.StreamUtils;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.io.File;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: compiled from: ConfigurationStateManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u0000 <2\u00020\u0001:\u0001<B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0017\b\u0011\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\r\u0010\u0017\u001a\u00020\u0018H\u0000¢\u0006\u0002\b\u0019J\b\u0010\u001a\u001a\u00020\u0018H\u0002J%\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00122\u0006\u0010\u001c\u001a\u00020\nH\u0001¢\u0006\u0002\b\u001dJ\u0018\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\n2\u0006\u0010 \u001a\u00020\nH\u0002J\u0018\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0012H\u0002J\u0015\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\nH\u0000¢\u0006\u0002\b%J%\u0010&\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00122\u0006\u0010'\u001a\u00020\nH\u0001¢\u0006\u0002\b(J \u0010)\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00122\u0006\u0010$\u001a\u00020\nH\u0002J\u001b\u0010*\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0012H\u0000¢\u0006\u0002\b+J1\u0010,\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00122\u0014\u0010-\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0012H\u0001¢\u0006\u0002\b.J%\u0010/\u001a\u00020\u00182\u0016\u0010-\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0012H\u0001¢\u0006\u0002\b0J9\u00101\u001a\u00020\u00182\u0006\u0010$\u001a\u00020\n2\"\u00102\u001a\u001e\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0012\u0012\u0004\u0012\u00020\u001803H\u0000¢\u0006\u0002\b4J\u0015\u00105\u001a\u00020#2\u0006\u00106\u001a\u00020\nH\u0000¢\u0006\u0002\b7J\u0015\u00108\u001a\u00020#2\u0006\u0010\u001c\u001a\u00020\nH\u0000¢\u0006\u0002\b9J#\u0010:\u001a\u00020\u00182\u0014\u0010-\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0012H\u0000¢\u0006\u0002\b;R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\t8\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R:\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00122\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0012@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u001c\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006="}, d2 = {"Lcom/adobe/marketing/mobile/internal/configuration/ConfigurationStateManager;", "", "appIdManager", "Lcom/adobe/marketing/mobile/internal/configuration/AppIdManager;", "(Lcom/adobe/marketing/mobile/internal/configuration/AppIdManager;)V", "configDownloader", "Lcom/adobe/marketing/mobile/internal/configuration/ConfigurationDownloader;", "(Lcom/adobe/marketing/mobile/internal/configuration/AppIdManager;Lcom/adobe/marketing/mobile/internal/configuration/ConfigurationDownloader;)V", "configDownloadMap", "", "", "Ljava/util/Date;", "currentConfiguration", "getCurrentConfiguration$core_phoneRelease$annotations", "()V", "getCurrentConfiguration$core_phoneRelease", "()Ljava/util/Map;", "<set-?>", "", "environmentAwareConfiguration", "getEnvironmentAwareConfiguration$core_phoneRelease", "programmaticConfiguration", "unmergedConfiguration", "clearProgrammaticConfig", "", "clearProgrammaticConfig$core_phoneRelease", "computeEnvironmentAwareConfig", "getConfigFromFile", "filePath", "getConfigFromFile$core_phoneRelease", "getKeyForEnvironment", "baseKey", AssuranceConstants.DataStoreKeys.ENVIRONMENT, "getPersistedProgrammaticConfig", "hasConfigExpired", "", "appId", "hasConfigExpired$core_phoneRelease", "loadBundledConfig", "bundledConfigFileName", "loadBundledConfig$core_phoneRelease", "loadCachedConfig", "loadInitialConfig", "loadInitialConfig$core_phoneRelease", "mapToEnvironmentAwareKeys", ConfigurationDownloader.CONFIG_CACHE_NAME, "mapToEnvironmentAwareKeys$core_phoneRelease", "replaceConfiguration", "replaceConfiguration$core_phoneRelease", "updateConfigWithAppId", "completion", "Lkotlin/Function1;", "updateConfigWithAppId$core_phoneRelease", "updateConfigWithFileAsset", "fileAssetName", "updateConfigWithFileAsset$core_phoneRelease", "updateConfigWithFilePath", "updateConfigWithFilePath$core_phoneRelease", "updateProgrammaticConfig", "updateProgrammaticConfig$core_phoneRelease", "Companion", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nConfigurationStateManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConfigurationStateManager.kt\ncom/adobe/marketing/mobile/internal/configuration/ConfigurationStateManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,547:1\n1#2:548\n1855#3,2:549\n1855#3,2:551\n*S KotlinDebug\n*F\n+ 1 ConfigurationStateManager.kt\ncom/adobe/marketing/mobile/internal/configuration/ConfigurationStateManager\n*L\n479#1:549,2\n511#1:551,2\n*E\n"})
public final class ConfigurationStateManager {
    private static final String BUILD_ENVIRONMENT = "build.environment";
    private static final long CONFIGURATION_TTL_MS = 15000;
    private static final String CONFIGURATION_URL_BASE = "https://assets.adobedtm.com/%s.json";
    public static final String CONFIG_BUNDLED_FILE_NAME = "ADBMobileConfig.json";
    public static final String CONFIG_MANIFEST_APPID_KEY = "ADBMobileAppID";
    public static final String DATASTORE_KEY = "AdobeMobile_ConfigState";
    private static final String ENVIRONMENT_PREFIX_DELIMITER = "__";
    private static final String LOG_TAG = "ConfigurationStateManager";
    public static final String PERSISTED_APPID = "config.appID";
    public static final String PERSISTED_OVERRIDDEN_CONFIG = "config.overridden.map";
    private final AppIdManager appIdManager;
    private final Map<String, Date> configDownloadMap;
    private final ConfigurationDownloader configDownloader;
    private final Map<String, Object> currentConfiguration;
    private Map<String, ? extends Object> environmentAwareConfiguration;
    private final Map<String, Object> programmaticConfiguration;
    private final Map<String, Object> unmergedConfiguration;

    public static /* synthetic */ void getCurrentConfiguration$core_phoneRelease$annotations() {
    }

    public final Map<String, Object> getCurrentConfiguration$core_phoneRelease() {
        return this.currentConfiguration;
    }

    public final Map<String, Object> getEnvironmentAwareConfiguration$core_phoneRelease() {
        return this.environmentAwareConfiguration;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConfigurationStateManager(AppIdManager appIdManager) {
        this(appIdManager, new ConfigurationDownloader());
        Intrinsics.checkNotNullParameter(appIdManager, "appIdManager");
    }

    public ConfigurationStateManager(AppIdManager appIdManager, ConfigurationDownloader configurationDownloader) {
        Intrinsics.checkNotNullParameter(appIdManager, "appIdManager");
        Intrinsics.checkNotNullParameter(configurationDownloader, "configDownloader");
        this.unmergedConfiguration = new LinkedHashMap();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.programmaticConfiguration = linkedHashMap;
        this.currentConfiguration = new LinkedHashMap();
        this.environmentAwareConfiguration = MapsKt.emptyMap();
        this.configDownloadMap = new LinkedHashMap();
        this.appIdManager = appIdManager;
        this.configDownloader = configurationDownloader;
        Map<String, Object> persistedProgrammaticConfig = getPersistedProgrammaticConfig();
        if (persistedProgrammaticConfig != null) {
            linkedHashMap.putAll(persistedProgrammaticConfig);
        }
    }

    public final Map<String, Object> loadInitialConfig$core_phoneRelease() {
        Map<String, Object> mapLoadBundledConfig$core_phoneRelease;
        this.currentConfiguration.clear();
        String strLoadAppId$core_phoneRelease = this.appIdManager.loadAppId$core_phoneRelease();
        if (strLoadAppId$core_phoneRelease == null || strLoadAppId$core_phoneRelease.length() == 0) {
            Log.trace(ConfigurationExtension.TAG, LOG_TAG, "AppID from persistence and manifest is null.", new Object[0]);
            mapLoadBundledConfig$core_phoneRelease = loadBundledConfig$core_phoneRelease(CONFIG_BUNDLED_FILE_NAME);
        } else {
            mapLoadBundledConfig$core_phoneRelease = loadCachedConfig(strLoadAppId$core_phoneRelease);
            if (mapLoadBundledConfig$core_phoneRelease == null) {
                mapLoadBundledConfig$core_phoneRelease = loadBundledConfig$core_phoneRelease(CONFIG_BUNDLED_FILE_NAME);
            }
        }
        replaceConfiguration$core_phoneRelease(mapLoadBundledConfig$core_phoneRelease);
        return this.environmentAwareConfiguration;
    }

    public final Map<String, Object> loadBundledConfig$core_phoneRelease(String bundledConfigFileName) {
        Intrinsics.checkNotNullParameter(bundledConfigFileName, "bundledConfigFileName");
        Log.trace(ConfigurationExtension.TAG, LOG_TAG, "Attempting to load bundled config.", new Object[0]);
        String asString = StreamUtils.readAsString(ServiceProvider.getInstance().getDeviceInfoService().getAsset(bundledConfigFileName));
        if (asString == null || asString.length() == 0) {
            Log.debug(ConfigurationExtension.TAG, LOG_TAG, "Bundled config asset is not present/is empty. Cannot load bundled config.", new Object[0]);
            return null;
        }
        try {
            return JSONExtensionsKt.toMap(new JSONObject(new JSONTokener(asString)));
        } catch (JSONException e) {
            Log.debug(ConfigurationExtension.TAG, LOG_TAG, "Failed to load bundled config " + e, new Object[0]);
            return null;
        }
    }

    public final boolean updateConfigWithFileAsset$core_phoneRelease(String fileAssetName) {
        Intrinsics.checkNotNullParameter(fileAssetName, "fileAssetName");
        Map<String, Object> mapLoadBundledConfig$core_phoneRelease = loadBundledConfig$core_phoneRelease(fileAssetName);
        if (mapLoadBundledConfig$core_phoneRelease == null || mapLoadBundledConfig$core_phoneRelease.isEmpty()) {
            Log.debug(ConfigurationExtension.TAG, LOG_TAG, "Empty configuration found when processing JSON string.", new Object[0]);
            return false;
        }
        replaceConfiguration$core_phoneRelease(mapLoadBundledConfig$core_phoneRelease);
        return true;
    }

    public final boolean updateConfigWithFilePath$core_phoneRelease(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Map<String, Object> configFromFile$core_phoneRelease = getConfigFromFile$core_phoneRelease(filePath);
        if (configFromFile$core_phoneRelease == null) {
            Log.debug(ConfigurationExtension.TAG, LOG_TAG, "Unable to read config from provided file (content is invalid)", new Object[0]);
            return false;
        }
        replaceConfiguration$core_phoneRelease(configFromFile$core_phoneRelease);
        return true;
    }

    public final Map<String, Object> getConfigFromFile$core_phoneRelease(String filePath) {
        Map<String, Object> map;
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        String asString = FileUtils.readAsString(new File(filePath));
        if (asString == null || asString.length() == 0) {
            Log.debug(ConfigurationExtension.TAG, LOG_TAG, "Empty configuration from file path while configuring with file path.", new Object[0]);
            return null;
        }
        try {
            map = JSONExtensionsKt.toMap(new JSONObject(new JSONTokener(asString)));
        } catch (JSONException unused) {
            Log.warning(ConfigurationExtension.TAG, LOG_TAG, "Failed to parse JSON config from file while configuring with file path.", new Object[0]);
            map = null;
        }
        if (map != null && !map.isEmpty()) {
            return map;
        }
        Log.debug(ConfigurationExtension.TAG, LOG_TAG, "Empty configuration found when processing JSON string.", new Object[0]);
        return null;
    }

    private final Map<String, Object> getPersistedProgrammaticConfig() {
        NamedCollection namedCollection = ServiceProvider.getInstance().getDataStoreService().getNamedCollection("AdobeMobile_ConfigState");
        Intrinsics.checkNotNullExpressionValue(namedCollection, "getInstance().dataStoreS…Collection(DATASTORE_KEY)");
        String string = namedCollection.getString("config.overridden.map", null);
        if (string != null && string.length() != 0) {
            try {
                JSONObject jSONObject = new JSONObject(new JSONTokener(string));
                Log.trace(ConfigurationExtension.TAG, LOG_TAG, "Loaded persisted programmatic Configuration", new Object[0]);
                return JSONExtensionsKt.toMap(jSONObject);
            } catch (JSONException e) {
                Log.debug(ConfigurationExtension.TAG, LOG_TAG, "Unable to parse the Configuration from JSON Object. Exception: (" + e + ')', new Object[0]);
            }
        }
        return null;
    }

    private final Map<String, Object> loadCachedConfig(String appId) {
        Log.trace(ConfigurationExtension.TAG, LOG_TAG, "Attempting to load cached config.", new Object[0]);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(CONFIGURATION_URL_BASE, Arrays.copyOf(new Object[]{appId}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        CacheResult cacheResult = ServiceProvider.getInstance().getCacheService().get(ConfigurationDownloader.CONFIG_CACHE_NAME, str);
        String asString = StreamUtils.readAsString(cacheResult != null ? cacheResult.getData() : null);
        if (asString == null || asString.length() == 0) {
            Log.trace(ConfigurationExtension.TAG, LOG_TAG, "Cached config is null/empty.", new Object[0]);
            return null;
        }
        try {
            return JSONExtensionsKt.toMap(new JSONObject(new JSONTokener(asString)));
        } catch (JSONException e) {
            Log.debug(ConfigurationExtension.TAG, LOG_TAG, "Failed to load cached config " + e, new Object[0]);
            return null;
        }
    }

    public final void updateConfigWithAppId$core_phoneRelease(final String appId, final Function1<? super Map<String, ? extends Object>, Unit> completion) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(completion, "completion");
        if (StringsKt.isBlank(appId)) {
            Log.trace(ConfigurationExtension.TAG, LOG_TAG, "Attempting to set empty App Id into persistence.", new Object[0]);
            return;
        }
        this.appIdManager.saveAppIdToPersistence$core_phoneRelease(appId);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(CONFIGURATION_URL_BASE, Arrays.copyOf(new Object[]{appId}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        this.configDownloader.download(str, new Function1<Map<String, ? extends Object>, Unit>() { // from class: com.adobe.marketing.mobile.internal.configuration.ConfigurationStateManager$updateConfigWithAppId$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Map<String, ? extends Object>) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Map<String, ? extends Object> map) {
                if (map != null) {
                    this.this$0.replaceConfiguration$core_phoneRelease(map);
                    this.this$0.configDownloadMap.put(appId, new Date());
                    completion.invoke(this.this$0.getEnvironmentAwareConfiguration$core_phoneRelease());
                    return;
                }
                completion.invoke((Object) null);
            }
        });
    }

    public final void clearProgrammaticConfig$core_phoneRelease() {
        NamedCollection namedCollection = ServiceProvider.getInstance().getDataStoreService().getNamedCollection("AdobeMobile_ConfigState");
        Intrinsics.checkNotNullExpressionValue(namedCollection, "getInstance().dataStoreS…Collection(DATASTORE_KEY)");
        namedCollection.remove("config.overridden.map");
        this.programmaticConfiguration.clear();
        this.currentConfiguration.clear();
        this.currentConfiguration.putAll(this.unmergedConfiguration);
        computeEnvironmentAwareConfig();
        Log.trace(ConfigurationExtension.TAG, LOG_TAG, "Cleared programmatic configuration.", new Object[0]);
    }

    public final void replaceConfiguration$core_phoneRelease(Map<String, ? extends Object> config) {
        this.unmergedConfiguration.clear();
        if (config != null) {
            this.unmergedConfiguration.putAll(config);
        }
        this.currentConfiguration.clear();
        this.currentConfiguration.putAll(this.unmergedConfiguration);
        this.currentConfiguration.putAll(this.programmaticConfiguration);
        computeEnvironmentAwareConfig();
        Log.trace(ConfigurationExtension.TAG, LOG_TAG, "Replaced configuration.", new Object[0]);
    }

    public final void updateProgrammaticConfig$core_phoneRelease(Map<String, ? extends Object> config) {
        Intrinsics.checkNotNullParameter(config, ConfigurationDownloader.CONFIG_CACHE_NAME);
        this.programmaticConfiguration.putAll(mapToEnvironmentAwareKeys$core_phoneRelease(config));
        NamedCollection namedCollection = ServiceProvider.getInstance().getDataStoreService().getNamedCollection("AdobeMobile_ConfigState");
        Intrinsics.checkNotNullExpressionValue(namedCollection, "getInstance().dataStoreS…Collection(DATASTORE_KEY)");
        String string = JSONObjectInstrumentation.toString(new JSONObject(this.programmaticConfiguration));
        Intrinsics.checkNotNullExpressionValue(string, "JSONObject(programmaticConfiguration).toString()");
        namedCollection.setString("config.overridden.map", string);
        this.currentConfiguration.putAll(this.programmaticConfiguration);
        computeEnvironmentAwareConfig();
        Log.debug(ConfigurationExtension.TAG, LOG_TAG, "Updated programmatic configuration.", new Object[0]);
    }

    public final boolean hasConfigExpired$core_phoneRelease(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Date date = this.configDownloadMap.get(appId);
        return date == null || new Date(date.getTime() + CONFIGURATION_TTL_MS).compareTo(new Date()) < 0;
    }

    private final void computeEnvironmentAwareConfig() {
        Object obj = this.currentConfiguration.get(BUILD_ENVIRONMENT);
        String str = obj instanceof String ? (String) obj : null;
        if (str == null) {
            str = "";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<T> it = this.currentConfiguration.entrySet().iterator();
        while (it.hasNext()) {
            String str2 = (String) ((Map.Entry) it.next()).getKey();
            if (!StringsKt.startsWith$default(str2, ENVIRONMENT_PREFIX_DELIMITER, false, 2, (Object) null)) {
                String keyForEnvironment = getKeyForEnvironment(str2, str);
                if (this.currentConfiguration.get(keyForEnvironment) == null) {
                    keyForEnvironment = str2;
                }
                Object obj2 = this.currentConfiguration.get(keyForEnvironment);
                if (obj2 != null) {
                    linkedHashMap.put(str2, obj2);
                }
            }
        }
        this.environmentAwareConfiguration = linkedHashMap;
    }

    public final Map<String, Object> mapToEnvironmentAwareKeys$core_phoneRelease(Map<String, ? extends Object> config) {
        Intrinsics.checkNotNullParameter(config, ConfigurationDownloader.CONFIG_CACHE_NAME);
        Object obj = this.currentConfiguration.get(BUILD_ENVIRONMENT);
        String str = obj instanceof String ? (String) obj : null;
        if (str == null) {
            return config;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<T> it = config.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str2 = (String) entry.getKey();
            String keyForEnvironment = getKeyForEnvironment(str2, str);
            if (this.currentConfiguration.get(keyForEnvironment) != null) {
                str2 = keyForEnvironment;
            }
            linkedHashMap.put(str2, entry.getValue());
        }
        return linkedHashMap;
    }

    private final String getKeyForEnvironment(String baseKey, String environment) {
        if (environment.length() == 0) {
            return baseKey;
        }
        return ENVIRONMENT_PREFIX_DELIMITER + environment + ENVIRONMENT_PREFIX_DELIMITER + baseKey;
    }
}
