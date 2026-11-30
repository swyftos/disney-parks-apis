package com.disney.id.android;

import android.content.Context;
import android.content.SharedPreferences;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.adobe.marketing.mobile.internal.configuration.ConfigurationDownloader;
import com.disney.id.android.dagger.OneIDDagger;
import com.disney.id.android.localdata.EncryptedSharedPreferences;
import com.disney.id.android.localdata.LocalStorage;
import com.disney.id.android.logging.Logger;
import com.disney.id.android.utils.GsonUtils;
import com.disney.id.android.version.LibraryVersion;
import com.disney.id.android.version.SemanticVersion;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.Iterator;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jivesoftware.smackx.bookmarks.Bookmarks;

/* JADX INFO: compiled from: MigrationHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\b\b\u0000\u0018\u0000 N2\u00020\u0001:\u0001NB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0016\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0015J9\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001e\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\u0003J\u000f\u0010\"\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\"\u0010#R\"\u0010%\u001a\u00020$8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010,\u001a\u00020+8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u00103\u001a\u0002028\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u0010:\u001a\u0002098\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010A\u001a\u00020@8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u0016\u0010H\u001a\u00020G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010J\u001a\u00020G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010IR\u0014\u0010M\u001a\u00020G8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bK\u0010L¨\u0006O"}, d2 = {"Lcom/disney/id/android/OneIDMigrationHandler;", "Lcom/disney/id/android/MigrationHandler;", "<init>", "()V", "Lcom/disney/id/android/version/LibraryVersion;", "from", "to", "Lcom/disney/id/android/MigrationInfo;", "migrateToVersionFour", "(Lcom/disney/id/android/version/LibraryVersion;Lcom/disney/id/android/version/LibraryVersion;)Lcom/disney/id/android/MigrationInfo;", "migrationInfo", "migrateBundler", "(Lcom/disney/id/android/MigrationInfo;)Lcom/disney/id/android/MigrationInfo;", "", "useVersion", "migrateBundlerByVersion", "(Ljava/lang/String;Lcom/disney/id/android/MigrationInfo;)Lcom/disney/id/android/MigrationInfo;", "Lcom/disney/id/android/Config;", ConfigurationDownloader.CONFIG_CACHE_NAME, "Ljava/io/File;", "getLatestBundleCache", "(Lcom/disney/id/android/Config;Ljava/lang/String;)Ljava/io/File;", "getPreviousCachedBundle", "clientId", AssuranceConstants.DeeplinkURLKeys.START_URL_QUERY_KEY_ENVIRONMENT, "lang", "Ljava/net/URL;", "cssOverideUrl", "buildBundleFileCachePath", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/net/URL;)Ljava/lang/String;", "buildBundleFileCachePathAsOf461", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "clearState", "migrate", "()Lcom/disney/id/android/MigrationInfo;", "Lcom/disney/id/android/localdata/LocalStorage;", Bookmarks.ELEMENT, "Lcom/disney/id/android/localdata/LocalStorage;", "getStorage$OneID_release", "()Lcom/disney/id/android/localdata/LocalStorage;", "setStorage$OneID_release", "(Lcom/disney/id/android/localdata/LocalStorage;)V", "Landroid/content/Context;", "context", "Landroid/content/Context;", "getContext$OneID_release", "()Landroid/content/Context;", "setContext$OneID_release", "(Landroid/content/Context;)V", "Lcom/disney/id/android/SWID;", "swidController", "Lcom/disney/id/android/SWID;", "getSwidController$OneID_release", "()Lcom/disney/id/android/SWID;", "setSwidController$OneID_release", "(Lcom/disney/id/android/SWID;)V", "Lcom/disney/id/android/ConfigHandler;", "configHandler", "Lcom/disney/id/android/ConfigHandler;", "getConfigHandler$OneID_release", "()Lcom/disney/id/android/ConfigHandler;", "setConfigHandler$OneID_release", "(Lcom/disney/id/android/ConfigHandler;)V", "Lcom/disney/id/android/logging/Logger;", "logger", "Lcom/disney/id/android/logging/Logger;", "getLogger$OneID_release", "()Lcom/disney/id/android/logging/Logger;", "setLogger$OneID_release", "(Lcom/disney/id/android/logging/Logger;)V", "", "guestMigrationAttempted", "Z", "guestMigrationFailed", "getShouldNotifyOfLogout", "()Z", "shouldNotifyOfLogout", "Companion", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nMigrationHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MigrationHandler.kt\ncom/disney/id/android/OneIDMigrationHandler\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,292:1\n215#2,2:293\n215#2,2:295\n1855#3,2:297\n*S KotlinDebug\n*F\n+ 1 MigrationHandler.kt\ncom/disney/id/android/OneIDMigrationHandler\n*L\n120#1:293,2\n193#1:295,2\n267#1:297,2\n*E\n"})
public final class OneIDMigrationHandler implements MigrationHandler {
    private static final String TAG = OneIDMigrationHandler.class.getSimpleName();

    @Inject
    public ConfigHandler configHandler;

    @Inject
    public Context context;
    private boolean guestMigrationAttempted;
    private boolean guestMigrationFailed;

    @Inject
    public Logger logger;

    @Inject
    public LocalStorage storage;

    @Inject
    public SWID swidController;

    public OneIDMigrationHandler() {
        OneIDDagger.getComponent().inject(this);
    }

    public final LocalStorage getStorage$OneID_release() {
        LocalStorage localStorage = this.storage;
        if (localStorage != null) {
            return localStorage;
        }
        Intrinsics.throwUninitializedPropertyAccessException(Bookmarks.ELEMENT);
        return null;
    }

    public final Context getContext$OneID_release() {
        Context context = this.context;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("context");
        return null;
    }

    public final SWID getSwidController$OneID_release() {
        SWID swid = this.swidController;
        if (swid != null) {
            return swid;
        }
        Intrinsics.throwUninitializedPropertyAccessException("swidController");
        return null;
    }

    public final ConfigHandler getConfigHandler$OneID_release() {
        ConfigHandler configHandler = this.configHandler;
        if (configHandler != null) {
            return configHandler;
        }
        Intrinsics.throwUninitializedPropertyAccessException("configHandler");
        return null;
    }

    public final Logger getLogger$OneID_release() {
        Logger logger = this.logger;
        if (logger != null) {
            return logger;
        }
        Intrinsics.throwUninitializedPropertyAccessException("logger");
        return null;
    }

    @Override // com.disney.id.android.MigrationHandler
    public boolean getShouldNotifyOfLogout() {
        return this.guestMigrationAttempted && this.guestMigrationFailed;
    }

    @Override // com.disney.id.android.MigrationHandler
    public void clearState() {
        this.guestMigrationAttempted = false;
        this.guestMigrationFailed = false;
    }

    @Override // com.disney.id.android.MigrationHandler
    public MigrationInfo migrate() throws IOException {
        MigrationInfo migrationInfo = new MigrationInfo();
        String str = getStorage$OneID_release().get("lastUpdatedVersion");
        if (str == null || str.length() == 0) {
            Map<String, ?> all = getContext$OneID_release().getSharedPreferences("did_local_data_enc", 0).getAll();
            Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
            if (!all.isEmpty()) {
                str = "3.x";
            }
        }
        LibraryVersion.Companion companion = LibraryVersion.INSTANCE;
        LibraryVersion libraryVersionVersionFromString = companion.versionFromString(str == null ? "" : str);
        LibraryVersion libraryVersionVersionFromString2 = companion.versionFromString("4.12.5");
        if (libraryVersionVersionFromString == null || libraryVersionVersionFromString2 == null) {
            getStorage$OneID_release().put("lastUpdatedVersion", "4.12.5");
            return migrationInfo;
        }
        if (libraryVersionVersionFromString.compareTo((SemanticVersion) libraryVersionVersionFromString2) >= 0) {
            getStorage$OneID_release().put("lastUpdatedVersion", "4.12.5");
            return migrationInfo;
        }
        if (Integer.compareUnsigned(libraryVersionVersionFromString.getMajor(), 4) < 0 && libraryVersionVersionFromString2.getMajor() == 4) {
            migrationInfo = migrateToVersionFour(libraryVersionVersionFromString, libraryVersionVersionFromString2);
        } else if (libraryVersionVersionFromString.getMajor() == 4 && libraryVersionVersionFromString2.getMajor() == 4) {
            migrationInfo = migrateBundler(migrationInfo);
            if (str != null && StringsKt.startsWith$default(str, "4.9.", false, 2, (Object) null)) {
                for (Map.Entry<String, ?> entry : getStorage$OneID_release().getAll().entrySet()) {
                    if (StringsKt.endsWith$default(entry.getKey(), "lastDateRetrieved", false, 2, (Object) null)) {
                        getStorage$OneID_release().remove(entry.getKey());
                    }
                }
            }
        }
        getStorage$OneID_release().put("lastUpdatedVersion", libraryVersionVersionFromString2.getDescription());
        return migrationInfo;
    }

    private final MigrationInfo migrateToVersionFour(LibraryVersion from, LibraryVersion to) {
        JsonObject asJsonObject;
        JsonObject asJsonObject2;
        JsonElement jsonElement;
        MigrationInfo migrationInfo = new MigrationInfo();
        SharedPreferences sharedPreferences = getContext$OneID_release().getSharedPreferences("OneIDTracker", 0);
        migrationInfo.setInfo("from(" + from.getDescription() + "),to(" + to.getDescription() + ")");
        SharedPreferences sharedPreferences2 = getContext$OneID_release().getSharedPreferences("DisneyID", 0);
        String string = sharedPreferences2.getString("did.anonSwid", null);
        if (string == null) {
            string = null;
        }
        String string2 = sharedPreferences2.getString("did.newrelic.uuid", null);
        if (string2 != null) {
            sharedPreferences.edit().putString("install_id_key", string2).apply();
        }
        SharedPreferences sharedPreferences3 = EncryptedSharedPreferences.INSTANCE.getSharedPreferences(getContext$OneID_release(), "did_local_data");
        String str = "did.session." + getConfigHandler$OneID_release().get().getClientId() + ".guest";
        String string3 = sharedPreferences3.getString(str, null);
        if (string3 != null) {
            try {
                this.guestMigrationAttempted = true;
                this.guestMigrationFailed = true;
                Gson gsonCreateStandardGson$default = GsonUtils.Companion.createStandardGson$default(GsonUtils.INSTANCE, false, false, false, 7, null);
                JsonElement jsonElement2 = (JsonElement) (gsonCreateStandardGson$default == null ? gsonCreateStandardGson$default.fromJson(string3, JsonElement.class) : GsonInstrumentation.fromJson(gsonCreateStandardGson$default, string3, JsonElement.class));
                String asString = (jsonElement2 == null || (asJsonObject = jsonElement2.getAsJsonObject()) == null || (asJsonObject2 = asJsonObject.getAsJsonObject("token")) == null || (jsonElement = asJsonObject2.get("swid")) == null) ? null : jsonElement.getAsString();
                if (asString != null) {
                    string = asString;
                }
            } catch (Exception e) {
                Logger logger$OneID_release = getLogger$OneID_release();
                String TAG2 = TAG;
                Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                logger$OneID_release.e(TAG2, "Error reading v3 guest object", e);
                migrationInfo.setCategory(OneIDError.UNKNOWN);
                migrationInfo.setCodes("INVALID_JSON");
                migrationInfo.setInfo(migrationInfo.getInfo() + "migrateSharedPrefsParseGuest(failure)");
            }
        }
        Map<String, ?> all = sharedPreferences3.getAll();
        Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            Intrinsics.checkNotNull(key);
            if (StringsKt.startsWith$default(key, "did.session.", false, 2, (Object) null)) {
                getStorage$OneID_release().put(StringsKt.substringAfter$default(key, "did.session.", (String) null, 2, (Object) null), String.valueOf(value));
            } else {
                getStorage$OneID_release().put(key, String.valueOf(value));
            }
            if (this.guestMigrationAttempted && Intrinsics.areEqual(key, str)) {
                this.guestMigrationFailed = false;
            }
        }
        if (string != null) {
            getSwidController$OneID_release().set(string);
            if (!StringsKt.startsWith$default(string, "{", false, 2, (Object) null)) {
                getSwidController$OneID_release().forceStore();
            }
        }
        sharedPreferences2.edit().clear().apply();
        sharedPreferences3.edit().clear().apply();
        return migrationInfo;
    }

    private final MigrationInfo migrateBundler(MigrationInfo migrationInfo) {
        return migrateBundlerByVersion("v4", migrateBundlerByVersion("v2", migrationInfo));
    }

    private final MigrationInfo migrateBundlerByVersion(String useVersion, MigrationInfo migrationInfo) {
        File latestBundleCache = getLatestBundleCache(getConfigHandler$OneID_release().get(), useVersion);
        if (latestBundleCache.exists()) {
            String info = migrationInfo.getInfo();
            migrationInfo.setInfo((info != null ? info : "") + "bundlerCacheMigration(latest)");
            return migrationInfo;
        }
        File previousCachedBundle = getPreviousCachedBundle(getConfigHandler$OneID_release().get(), useVersion);
        if (previousCachedBundle != null) {
            String info2 = migrationInfo.getInfo();
            if (info2 == null) {
                info2 = "";
            }
            migrationInfo.setInfo(info2 + "bundlerCache(from(" + previousCachedBundle.getPath() + "),(to" + latestBundleCache.getPath() + "))");
            try {
                previousCachedBundle.renameTo(latestBundleCache);
            } catch (Exception e) {
                Logger logger$OneID_release = getLogger$OneID_release();
                String TAG2 = TAG;
                Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                logger$OneID_release.e(TAG2, "Error copying bundler cache", e);
                migrationInfo.setCategory(OneIDError.UNKNOWN);
                migrationInfo.setCodes("INVALID_JSON");
                String info3 = migrationInfo.getInfo();
                migrationInfo.setInfo((info3 != null ? info3 : "") + "bundlerCacheMigration(failure)");
                Unit unit = Unit.INSTANCE;
            }
        }
        return migrationInfo;
    }

    private final File getLatestBundleCache(Config config, String useVersion) {
        return new File(buildBundleFileCachePath(config.getClientId(), useVersion, config.getEnvironment().getEnv(), config.getLanguage(), config.getCssOverrideUrl()));
    }

    private final File getPreviousCachedBundle(Config config, String useVersion) {
        Iterator it = CollectionsKt.listOf((Object[]) new String[]{buildBundleFileCachePath(config.getClientId(), useVersion, config.getEnvironment().getEnv(), config.getLanguage(), null), buildBundleFileCachePathAsOf461(config.getClientId(), useVersion)}).iterator();
        while (it.hasNext()) {
            File file = new File((String) it.next());
            if (file.exists()) {
                return file;
            }
        }
        return null;
    }

    private final String buildBundleFileCachePath(String clientId, String useVersion, String env, String lang, URL cssOverideUrl) {
        String path;
        String str = getContext$OneID_release().getFilesDir().getPath() + "/Bundle." + env + "." + clientId + "." + useVersion + "." + lang;
        if (cssOverideUrl == null || (path = cssOverideUrl.getPath()) == null) {
            return str;
        }
        return ((Object) str) + "." + path.hashCode();
    }

    private final String buildBundleFileCachePathAsOf461(String clientId, String useVersion) {
        return getContext$OneID_release().getFilesDir().getPath() + "/Bundle" + clientId + useVersion;
    }
}
