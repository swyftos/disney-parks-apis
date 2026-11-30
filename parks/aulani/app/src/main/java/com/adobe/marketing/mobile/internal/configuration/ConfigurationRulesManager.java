package com.adobe.marketing.mobile.internal.configuration;

import com.adobe.marketing.mobile.AdobeCallback;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.adobe.marketing.mobile.launch.rulesengine.LaunchRule;
import com.adobe.marketing.mobile.launch.rulesengine.LaunchRulesEngine;
import com.adobe.marketing.mobile.launch.rulesengine.download.RulesLoadResult;
import com.adobe.marketing.mobile.launch.rulesengine.download.RulesLoader;
import com.adobe.marketing.mobile.launch.rulesengine.json.JSONRulesParser;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.NamedCollection;
import com.adobe.marketing.mobile.services.ServiceProvider;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ConfigurationRulesManager.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0017\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0015\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0000¢\u0006\u0002\b\u000eJ\u0015\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\rH\u0000¢\u0006\u0002\b\u0011J\u001d\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\rH\u0000¢\u0006\u0002\b\u0015J\u001a\u0010\u0016\u001a\u00020\u000b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0010\u001a\u00020\rH\u0002R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/adobe/marketing/mobile/internal/configuration/ConfigurationRulesManager;", "", "launchRulesEngine", "Lcom/adobe/marketing/mobile/launch/rulesengine/LaunchRulesEngine;", "(Lcom/adobe/marketing/mobile/launch/rulesengine/LaunchRulesEngine;)V", "rulesLoader", "Lcom/adobe/marketing/mobile/launch/rulesengine/download/RulesLoader;", "(Lcom/adobe/marketing/mobile/launch/rulesengine/LaunchRulesEngine;Lcom/adobe/marketing/mobile/launch/rulesengine/download/RulesLoader;)V", "configDataStore", "Lcom/adobe/marketing/mobile/services/NamedCollection;", "applyBundledRules", "", AssuranceConstants.BlobKeys.UPLOAD_PATH_API, "Lcom/adobe/marketing/mobile/ExtensionApi;", "applyBundledRules$core_phoneRelease", "applyCachedRules", "extensionApi", "applyCachedRules$core_phoneRelease", "applyDownloadedRules", "url", "", "applyDownloadedRules$core_phoneRelease", "replaceRules", "rulesJson", "Companion", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class ConfigurationRulesManager {
    public static final String BUNDLED_RULES_FILE_NAME = "ADBMobileConfig-rules.zip";
    private static final String LOG_TAG = "ConfigurationRulesManager";
    public static final String PERSISTED_RULES_URL = "config.last.rules.url";
    public static final String RULES_CACHE_NAME = "config.rules";
    private final NamedCollection configDataStore;
    private final LaunchRulesEngine launchRulesEngine;
    private final RulesLoader rulesLoader;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConfigurationRulesManager(LaunchRulesEngine launchRulesEngine) {
        this(launchRulesEngine, new RulesLoader(RULES_CACHE_NAME));
        Intrinsics.checkNotNullParameter(launchRulesEngine, "launchRulesEngine");
    }

    public ConfigurationRulesManager(LaunchRulesEngine launchRulesEngine, RulesLoader rulesLoader) {
        Intrinsics.checkNotNullParameter(launchRulesEngine, "launchRulesEngine");
        Intrinsics.checkNotNullParameter(rulesLoader, "rulesLoader");
        this.launchRulesEngine = launchRulesEngine;
        this.rulesLoader = rulesLoader;
        this.configDataStore = ServiceProvider.getInstance().getDataStoreService().getNamedCollection("AdobeMobile_ConfigState");
    }

    public final boolean applyCachedRules$core_phoneRelease(ExtensionApi extensionApi) {
        Intrinsics.checkNotNullParameter(extensionApi, "extensionApi");
        NamedCollection namedCollection = this.configDataStore;
        if (namedCollection == null) {
            Log.debug(ConfigurationExtension.TAG, LOG_TAG, "Cannot load rules from AdobeMobile_ConfigState. Cannot apply cached rules", new Object[0]);
            return false;
        }
        String string = namedCollection.getString(PERSISTED_RULES_URL, null);
        String str = string;
        if (str == null || StringsKt.isBlank(str)) {
            Log.debug(ConfigurationExtension.TAG, LOG_TAG, "Persisted rules url is null or empty. Cannot apply cached rules", new Object[0]);
            return false;
        }
        RulesLoadResult rulesLoadResultLoadFromCache = this.rulesLoader.loadFromCache(string);
        Intrinsics.checkNotNullExpressionValue(rulesLoadResultLoadFromCache, "rulesLoader.loadFromCache(persistedRulesUrl)");
        if (rulesLoadResultLoadFromCache.getReason() != RulesLoadResult.Reason.SUCCESS) {
            Log.debug(ConfigurationExtension.TAG, LOG_TAG, "Cannot apply cached rules - " + rulesLoadResultLoadFromCache.getReason(), new Object[0]);
            return false;
        }
        Log.trace(ConfigurationExtension.TAG, LOG_TAG, "Attempting to replace rules with cached rules", new Object[0]);
        return replaceRules(rulesLoadResultLoadFromCache.getData(), extensionApi);
    }

    public final boolean applyDownloadedRules$core_phoneRelease(final String url, final ExtensionApi extensionApi) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(extensionApi, "extensionApi");
        NamedCollection namedCollection = this.configDataStore;
        if (namedCollection == null) {
            Log.debug(ConfigurationExtension.TAG, LOG_TAG, "Cannot load rules from AdobeMobile_ConfigState. Cannot apply downloaded rules", new Object[0]);
            return false;
        }
        namedCollection.setString(PERSISTED_RULES_URL, url);
        this.rulesLoader.loadFromUrl(url, new AdobeCallback() { // from class: com.adobe.marketing.mobile.internal.configuration.ConfigurationRulesManager$$ExternalSyntheticLambda0
            @Override // com.adobe.marketing.mobile.AdobeCallback
            public final void call(Object obj) {
                ConfigurationRulesManager.applyDownloadedRules$lambda$0(url, this, extensionApi, (RulesLoadResult) obj);
            }
        });
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void applyDownloadedRules$lambda$0(String str, ConfigurationRulesManager configurationRulesManager, ExtensionApi extensionApi, RulesLoadResult rulesLoadResult) {
        Intrinsics.checkNotNullParameter(str, "$url");
        Intrinsics.checkNotNullParameter(configurationRulesManager, "this$0");
        Intrinsics.checkNotNullParameter(extensionApi, "$extensionApi");
        RulesLoadResult.Reason reason = rulesLoadResult.getReason();
        Intrinsics.checkNotNullExpressionValue(reason, "rulesDownloadResult.reason");
        Log.trace(ConfigurationExtension.TAG, LOG_TAG, "Rule Download result: " + reason, new Object[0]);
        if (reason == RulesLoadResult.Reason.NOT_MODIFIED) {
            Log.debug(ConfigurationExtension.TAG, LOG_TAG, "Rules from " + str + " have not been modified. Will not apply rules.", new Object[0]);
        } else {
            Log.trace(ConfigurationExtension.TAG, LOG_TAG, "Attempting to replace rules with downloaded rules.", new Object[0]);
            configurationRulesManager.replaceRules(rulesLoadResult.getData(), extensionApi);
        }
    }

    public final boolean applyBundledRules$core_phoneRelease(ExtensionApi api) {
        Intrinsics.checkNotNullParameter(api, AssuranceConstants.BlobKeys.UPLOAD_PATH_API);
        RulesLoadResult rulesLoadResultLoadFromAsset = this.rulesLoader.loadFromAsset(BUNDLED_RULES_FILE_NAME);
        Intrinsics.checkNotNullExpressionValue(rulesLoadResultLoadFromAsset, "rulesLoader.loadFromAsset(BUNDLED_RULES_FILE_NAME)");
        if (rulesLoadResultLoadFromAsset.getReason() != RulesLoadResult.Reason.SUCCESS) {
            Log.debug(ConfigurationExtension.TAG, LOG_TAG, "Cannot apply bundled rules - " + rulesLoadResultLoadFromAsset.getReason(), new Object[0]);
            return false;
        }
        Log.trace(ConfigurationExtension.TAG, LOG_TAG, "Attempting to replace rules with bundled rules", new Object[0]);
        return replaceRules(rulesLoadResultLoadFromAsset.getData(), api);
    }

    private final boolean replaceRules(String rulesJson, ExtensionApi extensionApi) {
        if (rulesJson == null) {
            Log.debug(ConfigurationExtension.TAG, LOG_TAG, "Rules file content is null. Cannot apply new rules.", new Object[0]);
            return false;
        }
        List<LaunchRule> list = JSONRulesParser.parse(rulesJson, extensionApi);
        if (list == null) {
            Log.debug(ConfigurationExtension.TAG, LOG_TAG, "Parsed rules are null. Cannot apply new rules.", new Object[0]);
            return false;
        }
        Log.trace(ConfigurationExtension.TAG, LOG_TAG, "Replacing rules.", new Object[0]);
        this.launchRulesEngine.replaceRules(list);
        return true;
    }
}
