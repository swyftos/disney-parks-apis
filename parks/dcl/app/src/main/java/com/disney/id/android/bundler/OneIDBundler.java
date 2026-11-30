package com.disney.id.android.bundler;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.preference.PreferenceManager;
import android.util.AtomicFile;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.adobe.marketing.mobile.internal.configuration.ConfigurationDownloader;
import com.disney.id.android.Config;
import com.disney.id.android.ConfigHandler;
import com.disney.id.android.Guest;
import com.disney.id.android.GuestHandler;
import com.disney.id.android.OneID;
import com.disney.id.android.OneIDError;
import com.disney.id.android.Profile;
import com.disney.id.android.SWID;
import com.disney.id.android.dagger.OneIDDagger;
import com.disney.id.android.lightbox.LightboxActivity;
import com.disney.id.android.localdata.ExposedStorage;
import com.disney.id.android.logging.Logger;
import com.disney.id.android.services.BundlerService;
import com.disney.id.android.tracker.EventAction;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.tracker.Tracker;
import com.disney.id.android.tracker.TrackerEventKey;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.twilio.voice.Constants;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.UninitializedPropertyAccessException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: compiled from: OneIDBundler.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 x2\u00020\u0001:\u0002yxB\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ!\u0010\u0014\u001a\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\u000eJ3\u0010\u001e\u001a\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0004H\u0016¢\u0006\u0004\b#\u0010\u000eJ'\u0010)\u001a\u00020\u00132\b\u0010%\u001a\u0004\u0018\u00010$2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&H\u0016¢\u0006\u0004\b)\u0010*R\u0016\u0010+\u001a\u00020\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010-\u001a\u00020\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010,R\u0018\u0010/\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00102\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00104\u001a\u00020\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u0010,R\u0014\u00106\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u00109\u001a\u0002088\u0002X\u0082D¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010<\u001a\u00020;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010>\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\"\u0010A\u001a\u00020@8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\"\u0010H\u001a\u00020G8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\"\u0010O\u001a\u00020N8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\"\u0010V\u001a\u00020U8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\"\u0010]\u001a\u00020\\8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR\"\u0010d\u001a\u00020c8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bd\u0010e\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR\"\u0010k\u001a\u00020j8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bk\u0010l\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR\"\u0010r\u001a\u00020q8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\br\u0010s\u001a\u0004\bt\u0010u\"\u0004\bv\u0010w¨\u0006z"}, d2 = {"Lcom/disney/id/android/bundler/OneIDBundler;", "Lcom/disney/id/android/bundler/Bundler;", "<init>", "()V", "", "clientId", "bundleVersion", AssuranceConstants.DeeplinkURLKeys.START_URL_QUERY_KEY_ENVIRONMENT, "lang", "Ljava/net/URL;", "cssOverideUrl", "buildBundleFilePath", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/net/URL;)Ljava/lang/String;", "compileURL", "()Ljava/lang/String;", "readBundle", "conversationId", "Lcom/disney/id/android/bundler/Bundler$Listener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "downloadBundle", "(Ljava/lang/String;Lcom/disney/id/android/bundler/Bundler$Listener;)V", "Ljava/io/InputStream;", "bundleInputStream", "Lcom/disney/id/android/tracker/OneIDTrackerEvent;", "event", "writeBundle", "(Ljava/io/InputStream;Lcom/disney/id/android/tracker/OneIDTrackerEvent;)V", "getIfNoneMatchHeader", "baseBundlerURL", "initialize", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/id/android/bundler/Bundler$Listener;)V", "", "hasBundle", "()Z", "getBundleVersion", "Lcom/disney/id/android/tracker/TrackerEventKey;", "conversationEventKey", "Lcom/disney/id/android/bundler/BundlerCallback;", "Lcom/disney/id/android/bundler/BundlerCallbackData;", "callback", "getBundle", "(Lcom/disney/id/android/tracker/TrackerEventKey;Lcom/disney/id/android/bundler/BundlerCallback;)V", "baseURL", "Ljava/lang/String;", "version", "Ljava/io/File;", "bundleFile", "Ljava/io/File;", "Landroid/content/SharedPreferences;", "sharedPreferences", "Landroid/content/SharedPreferences;", "storedETagKey", "Ljava/util/concurrent/Semaphore;", "bundleGuardian", "Ljava/util/concurrent/Semaphore;", "", "timeoutInSeconds", "J", "Lcom/disney/id/android/bundler/OneIDBundler$BundleState;", "bundleState", "Lcom/disney/id/android/bundler/OneIDBundler$BundleState;", "isBundleLoaded", "Z", "Lcom/disney/id/android/logging/Logger;", "logger", "Lcom/disney/id/android/logging/Logger;", "getLogger$OneID_release", "()Lcom/disney/id/android/logging/Logger;", "setLogger$OneID_release", "(Lcom/disney/id/android/logging/Logger;)V", "Lcom/disney/id/android/ConfigHandler;", "configHandler", "Lcom/disney/id/android/ConfigHandler;", "getConfigHandler$OneID_release", "()Lcom/disney/id/android/ConfigHandler;", "setConfigHandler$OneID_release", "(Lcom/disney/id/android/ConfigHandler;)V", "Lcom/disney/id/android/SWID;", "swid", "Lcom/disney/id/android/SWID;", "getSwid$OneID_release", "()Lcom/disney/id/android/SWID;", "setSwid$OneID_release", "(Lcom/disney/id/android/SWID;)V", "Lcom/disney/id/android/tracker/Tracker;", "tracker", "Lcom/disney/id/android/tracker/Tracker;", "getTracker$OneID_release", "()Lcom/disney/id/android/tracker/Tracker;", "setTracker$OneID_release", "(Lcom/disney/id/android/tracker/Tracker;)V", "Lcom/disney/id/android/services/BundlerService;", "bundlerService", "Lcom/disney/id/android/services/BundlerService;", "getBundlerService$OneID_release", "()Lcom/disney/id/android/services/BundlerService;", "setBundlerService$OneID_release", "(Lcom/disney/id/android/services/BundlerService;)V", "Lcom/disney/id/android/GuestHandler;", "guestHandler", "Lcom/disney/id/android/GuestHandler;", "getGuestHandler$OneID_release", "()Lcom/disney/id/android/GuestHandler;", "setGuestHandler$OneID_release", "(Lcom/disney/id/android/GuestHandler;)V", "Landroid/content/Context;", "appContext", "Landroid/content/Context;", "getAppContext$OneID_release", "()Landroid/content/Context;", "setAppContext$OneID_release", "(Landroid/content/Context;)V", "Lcom/disney/id/android/localdata/ExposedStorage;", "exposedStorage", "Lcom/disney/id/android/localdata/ExposedStorage;", "getExposedStorage$OneID_release", "()Lcom/disney/id/android/localdata/ExposedStorage;", "setExposedStorage$OneID_release", "(Lcom/disney/id/android/localdata/ExposedStorage;)V", "Companion", "BundleState", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class OneIDBundler implements Bundler {
    private static final String TAG = OneIDBundler.class.getSimpleName();

    @Inject
    public Context appContext;
    private String baseURL;
    private File bundleFile;

    @Inject
    public BundlerService bundlerService;

    @Inject
    public ConfigHandler configHandler;

    @Inject
    public ExposedStorage exposedStorage;

    @Inject
    public GuestHandler guestHandler;
    private boolean isBundleLoaded;

    @Inject
    public Logger logger;
    private SharedPreferences sharedPreferences;
    private String storedETagKey;

    @Inject
    public SWID swid;

    @Inject
    public Tracker tracker;
    private String version;
    private final Semaphore bundleGuardian = new Semaphore(1, true);
    private final long timeoutInSeconds = 5;
    private BundleState bundleState = BundleState.Uninitialized;

    /* JADX INFO: compiled from: OneIDBundler.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/disney/id/android/bundler/OneIDBundler$BundleState;", "", "(Ljava/lang/String;I)V", "Uninitialized", "Initializing", "Downloading", "FailedDownload", "ReadyNew", "ReadyCached", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public enum BundleState {
        Uninitialized,
        Initializing,
        Downloading,
        FailedDownload,
        ReadyNew,
        ReadyCached;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    }

    public OneIDBundler() {
        OneIDDagger.getComponent().inject(this);
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(getAppContext$OneID_release());
        Intrinsics.checkNotNullExpressionValue(defaultSharedPreferences, "getDefaultSharedPreferences(...)");
        this.sharedPreferences = defaultSharedPreferences;
    }

    public final Logger getLogger$OneID_release() {
        Logger logger = this.logger;
        if (logger != null) {
            return logger;
        }
        Intrinsics.throwUninitializedPropertyAccessException("logger");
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

    public final SWID getSwid$OneID_release() {
        SWID swid = this.swid;
        if (swid != null) {
            return swid;
        }
        Intrinsics.throwUninitializedPropertyAccessException("swid");
        return null;
    }

    public final Tracker getTracker$OneID_release() {
        Tracker tracker = this.tracker;
        if (tracker != null) {
            return tracker;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tracker");
        return null;
    }

    public final BundlerService getBundlerService$OneID_release() {
        BundlerService bundlerService = this.bundlerService;
        if (bundlerService != null) {
            return bundlerService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bundlerService");
        return null;
    }

    public final GuestHandler getGuestHandler$OneID_release() {
        GuestHandler guestHandler = this.guestHandler;
        if (guestHandler != null) {
            return guestHandler;
        }
        Intrinsics.throwUninitializedPropertyAccessException("guestHandler");
        return null;
    }

    public final Context getAppContext$OneID_release() {
        Context context = this.appContext;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appContext");
        return null;
    }

    public final ExposedStorage getExposedStorage$OneID_release() {
        ExposedStorage exposedStorage = this.exposedStorage;
        if (exposedStorage != null) {
            return exposedStorage;
        }
        Intrinsics.throwUninitializedPropertyAccessException("exposedStorage");
        return null;
    }

    private final String buildBundleFilePath(String clientId, String bundleVersion, String env, String lang, URL cssOverideUrl) {
        String path;
        String str = getAppContext$OneID_release().getFilesDir().getPath() + "/Bundle." + env + "." + clientId + "." + bundleVersion + "." + lang;
        if (cssOverideUrl != null && (path = cssOverideUrl.getPath()) != null) {
            str = ((Object) str) + "." + path.hashCode();
        }
        String string = getExposedStorage$OneID_release().getString("uiVersion", null);
        if (string == null || string.length() == 0) {
            return str;
        }
        return ((Object) str) + "." + StringsKt.replace$default(string, ".", "_", false, 4, (Object) null);
    }

    @Override // com.disney.id.android.bundler.Bundler
    public void initialize(String conversationId, String bundleVersion, String baseBundlerURL, Bundler.Listener listener) {
        BundleState bundleState;
        Intrinsics.checkNotNullParameter(bundleVersion, "bundleVersion");
        Intrinsics.checkNotNullParameter(baseBundlerURL, "baseBundlerURL");
        Config config = getConfigHandler$OneID_release().get();
        this.version = bundleVersion;
        this.baseURL = baseBundlerURL;
        this.bundleFile = new File(buildBundleFilePath(config.getClientId(), bundleVersion, config.getEnvironment().name(), config.getLanguage(), config.getCssOverrideUrl()));
        this.storedETagKey = "storedETagKey" + bundleVersion;
        this.bundleState = BundleState.Initializing;
        if (listener != null) {
            downloadBundle(conversationId, listener);
            return;
        }
        if (hasBundle()) {
            bundleState = BundleState.ReadyCached;
        } else {
            bundleState = BundleState.FailedDownload;
        }
        this.bundleState = bundleState;
    }

    private final String compileURL() {
        Profile profile;
        Config config = getConfigHandler$OneID_release().get();
        String string = config.getEnvironment().toString();
        String str = OneID.Environment.STG == config.getEnvironment() ? "STAGE" : string;
        String str2 = this.baseURL;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("baseURL");
            str2 = null;
        }
        Uri.Builder builderBuildUpon = Uri.parse(str2).buildUpon();
        Intrinsics.checkNotNullExpressionValue(builderBuildUpon, "buildUpon(...)");
        builderBuildUpon.appendPath(config.getClientId() + "-" + str).appendPath(config.getLanguage());
        String str3 = this.version;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("version");
            str3 = null;
        }
        if (Intrinsics.areEqual(str3, "v2")) {
            builderBuildUpon.appendQueryParameter(AssuranceConstants.AssuranceEventType.CLIENT, Constants.PLATFORM_ANDROID).appendQueryParameter("include", "l10n,config,html,js").appendQueryParameter(ConfigurationDownloader.CONFIG_CACHE_NAME, string).appendQueryParameter("content", string).appendQueryParameter("l10n", string).appendQueryParameter("ui", com.newrelic.agent.android.util.Constants.INSTRUMENTATION_PROVIDER_ATTRIBUTE);
        }
        builderBuildUpon.appendQueryParameter("version", "4.12.5");
        String string2 = getExposedStorage$OneID_release().getString("uiVersion", null);
        if (string2 != null) {
            builderBuildUpon.appendQueryParameter("uiVersion", string2);
        }
        URL cssOverrideUrl = config.getCssOverrideUrl();
        if (cssOverrideUrl != null) {
            builderBuildUpon.appendQueryParameter("cssOverride", cssOverrideUrl.toString());
        }
        Guest guest = getGuestHandler$OneID_release().get();
        if (guest != null && (profile = guest.getProfile()) != null) {
            builderBuildUpon.appendQueryParameter("ageBand", profile.getAgeBand());
            String countryCodeDetected = profile.getCountryCodeDetected();
            if (countryCodeDetected != null) {
                builderBuildUpon.appendQueryParameter("countryCode", countryCodeDetected);
            }
        }
        String string3 = builderBuildUpon.toString();
        Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
        return string3;
    }

    @Override // com.disney.id.android.bundler.Bundler
    public boolean hasBundle() {
        File file = this.bundleFile;
        if (file != null) {
            return file.exists();
        }
        return false;
    }

    @Override // com.disney.id.android.bundler.Bundler
    public String getBundleVersion() {
        String str = this.version;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("version");
        return null;
    }

    @Override // com.disney.id.android.bundler.Bundler
    public void getBundle(TrackerEventKey conversationEventKey, BundlerCallback<BundlerCallbackData> callback) {
        File file;
        File file2;
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            try {
                if (!this.bundleGuardian.tryAcquire(this.timeoutInSeconds, TimeUnit.SECONDS)) {
                    throw new TimeoutException();
                }
                BundleState bundleState = this.bundleState;
                if (bundleState != BundleState.ReadyNew && bundleState != BundleState.ReadyCached) {
                    Logger logger$OneID_release = getLogger$OneID_release();
                    String TAG2 = TAG;
                    Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                    Logger.DefaultImpls.e$default(logger$OneID_release, TAG2, "getBundle was called but the bundlerState was not set to a ready state", null, 4, null);
                    if (conversationEventKey != null) {
                        Tracker.DefaultImpls.finishEvent$default(getTracker$OneID_release(), conversationEventKey, true, "BUNDLE_READ_ERROR", "CLIENT_FAILURE", "bundlestate(" + this.bundleState + ")", false, 32, null);
                    }
                    callback.onFailure(new BundlerCallbackData(null, null, BundlerCallbackData.ErrorType.RuntimeError, false, null, 19, null));
                    this.bundleGuardian.release();
                    return;
                }
                try {
                    String bundle = readBundle();
                    if (bundle == null) {
                        File file3 = this.bundleFile;
                        throw new IOException("Bundle file not read or empty // " + (file3 != null ? file3.getName() : null));
                    }
                    this.isBundleLoaded = true;
                    Logger logger$OneID_release2 = getLogger$OneID_release();
                    String TAG3 = TAG;
                    Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
                    Logger.DefaultImpls.i$default(logger$OneID_release2, TAG3, "About to return a cached version of the Bundle", null, 4, null);
                    try {
                        callback.onSuccess(new BundlerCallbackData(bundle, compileURL(), null, true, null, 20, null));
                    } catch (UninitializedPropertyAccessException e) {
                        if (hasBundle() && (file2 = this.bundleFile) != null) {
                            file2.delete();
                        }
                        Logger logger$OneID_release3 = getLogger$OneID_release();
                        String TAG4 = TAG;
                        Intrinsics.checkNotNullExpressionValue(TAG4, "TAG");
                        logger$OneID_release3.e(TAG4, "OneIDBundler not properly initialized.  Bundle cache deleted.", e);
                        if (conversationEventKey != null) {
                            Tracker.DefaultImpls.finishEvent$default(getTracker$OneID_release(), conversationEventKey, false, "BUNDLE_READ_ERROR", "CLIENT_FAILURE", "ioexception(" + e.getMessage() + ")", false, 32, null);
                        }
                        callback.onFailure(new BundlerCallbackData(null, null, BundlerCallbackData.ErrorType.ReadError, false, e, 3, null));
                    }
                    this.bundleGuardian.release();
                } catch (IOException e2) {
                    if (hasBundle() && (file = this.bundleFile) != null) {
                        file.delete();
                    }
                    Logger logger$OneID_release4 = getLogger$OneID_release();
                    String TAG5 = TAG;
                    Intrinsics.checkNotNullExpressionValue(TAG5, "TAG");
                    logger$OneID_release4.e(TAG5, "An IOException occurred while trying to read the cached bundle", e2);
                    if (conversationEventKey != null) {
                        Tracker.DefaultImpls.finishEvent$default(getTracker$OneID_release(), conversationEventKey, false, "BUNDLE_READ_ERROR", "CLIENT_FAILURE", "ioexception(" + e2.getMessage() + ")", false, 32, null);
                    }
                    callback.onFailure(new BundlerCallbackData(null, null, BundlerCallbackData.ErrorType.ReadError, false, e2, 3, null));
                }
            } catch (Throwable th) {
                this.bundleGuardian.release();
                throw th;
            }
        } catch (Exception e3) {
            if (e3 instanceof TimeoutException) {
                Logger logger$OneID_release5 = getLogger$OneID_release();
                String TAG6 = TAG;
                Intrinsics.checkNotNullExpressionValue(TAG6, "TAG");
                Logger.DefaultImpls.e$default(logger$OneID_release5, TAG6, "A timeout occurred while waiting to get access to the cached Bundle", null, 4, null);
                if (conversationEventKey != null) {
                    Tracker.DefaultImpls.finishEvent$default(getTracker$OneID_release(), conversationEventKey, false, "BUNDLE_READ_ERROR", "CLIENT_FAILURE", "timeoutexception(" + e3.getMessage() + ")", false, 32, null);
                }
                callback.onFailure(new BundlerCallbackData(null, null, BundlerCallbackData.ErrorType.RuntimeError, false, e3, 3, null));
            } else {
                Logger logger$OneID_release6 = getLogger$OneID_release();
                String TAG7 = TAG;
                Intrinsics.checkNotNullExpressionValue(TAG7, "TAG");
                Logger.DefaultImpls.e$default(logger$OneID_release6, TAG7, "A non-timeout error occurred before trying to read the cached Bundle", null, 4, null);
                if (conversationEventKey != null) {
                    Tracker.DefaultImpls.finishEvent$default(getTracker$OneID_release(), conversationEventKey, true, "BUNDLE_READ_ERROR", "CLIENT_FAILURE", "exception(" + e3.getMessage() + ")", false, 32, null);
                }
                callback.onFailure(new BundlerCallbackData(null, null, BundlerCallbackData.ErrorType.RuntimeError, false, e3, 3, null));
            }
        }
    }

    private final String readBundle() throws FileNotFoundException {
        FileInputStream fileInputStreamOpenRead = new AtomicFile(this.bundleFile).openRead();
        if (fileInputStreamOpenRead == null) {
            return null;
        }
        try {
            String text = TextStreamsKt.readText(new InputStreamReader(fileInputStreamOpenRead, Charsets.UTF_8));
            CloseableKt.closeFinally(fileInputStreamOpenRead, null);
            return text;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(fileInputStreamOpenRead, th);
                throw th2;
            }
        }
    }

    private final void downloadBundle(String conversationId, final Bundler.Listener listener) {
        Exception exc;
        try {
            try {
                if (!this.bundleGuardian.tryAcquire(this.timeoutInSeconds, TimeUnit.SECONDS)) {
                    throw new TimeoutException();
                }
                final String strCompileURL = compileURL();
                Tracker tracker$OneID_release = getTracker$OneID_release();
                EventAction eventAction = EventAction.SERVICE_DOWNLOAD_BUNDLE;
                String str = getSwid$OneID_release().get();
                String str2 = this.version;
                if (str2 == null) {
                    try {
                        Intrinsics.throwUninitializedPropertyAccessException("version");
                        str2 = null;
                    } catch (Exception e) {
                        exc = e;
                    }
                }
                final TrackerEventKey trackerEventKeyStartTransactionEvent$default = Tracker.DefaultImpls.startTransactionEvent$default(tracker$OneID_release, conversationId, eventAction, str, "bundle(" + str2 + ")", null, 16, null);
                final OneIDTrackerEvent event = getTracker$OneID_release().getEvent(trackerEventKeyStartTransactionEvent$default);
                Call<ResponseBody> callRequestBundle = getBundlerService$OneID_release().requestBundle(strCompileURL, event != null ? event.getTransactionId$OneID_release() : null, getIfNoneMatchHeader());
                this.bundleState = BundleState.Downloading;
                callRequestBundle.enqueue(new Callback<ResponseBody>() { // from class: com.disney.id.android.bundler.OneIDBundler.downloadBundle.1
                    @Override // retrofit2.Callback
                    public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                        Bundler.Listener listener2;
                        Intrinsics.checkNotNullParameter(call, "call");
                        Intrinsics.checkNotNullParameter(response, "response");
                        boolean z = false;
                        try {
                            try {
                                OneIDTrackerEvent event2 = OneIDBundler.this.getTracker$OneID_release().getEvent(trackerEventKeyStartTransactionEvent$default);
                                if (event2 != null) {
                                    OneIDTrackerEvent.appendCodes$OneID_release$default(event2, null, null, "httpstatus(" + response.code() + ")", 3, null);
                                }
                                int iCode = response.code();
                                if (response.isSuccessful()) {
                                    SharedPreferences sharedPreferences = OneIDBundler.this.sharedPreferences;
                                    String str3 = OneIDBundler.this.storedETagKey;
                                    if (str3 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("storedETagKey");
                                        str3 = null;
                                    }
                                    String string = sharedPreferences.getString(str3, null);
                                    boolean zHasBundle = OneIDBundler.this.hasBundle();
                                    if (string != null && zHasBundle && LightboxActivity.INSTANCE.isPresenting$OneID_release().get()) {
                                        Tracker.DefaultImpls.finishEvent$default(OneIDBundler.this.getTracker$OneID_release(), trackerEventKeyStartTransactionEvent$default, false, null, null, null, false, 62, null);
                                        Logger logger$OneID_release = OneIDBundler.this.getLogger$OneID_release();
                                        String str4 = OneIDBundler.TAG;
                                        Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$cp(...)");
                                        Logger.DefaultImpls.d$default(logger$OneID_release, str4, "The lightbox is presenting. The Bundle is current (200 code)", null, 4, null);
                                        OneIDBundler oneIDBundler = OneIDBundler.this;
                                        BundleState bundleState = BundleState.ReadyCached;
                                        oneIDBundler.bundleState = bundleState;
                                        OneIDBundler.this.bundleGuardian.release();
                                        OneIDBundler.this.bundleGuardian.release();
                                        BundleState bundleState2 = OneIDBundler.this.bundleState;
                                        BundleState bundleState3 = BundleState.ReadyNew;
                                        if (bundleState2 == bundleState3 || OneIDBundler.this.bundleState == bundleState) {
                                            listener.onComplete(OneIDBundler.this.bundleState == bundleState3);
                                            return;
                                        }
                                        return;
                                    }
                                    try {
                                        BuildersKt.runBlocking(Dispatchers.getDefault(), new OneIDBundler$downloadBundle$1$onResponse$1(response, OneIDBundler.this, event, trackerEventKeyStartTransactionEvent$default, null));
                                    } catch (IOException e2) {
                                        Logger logger$OneID_release2 = OneIDBundler.this.getLogger$OneID_release();
                                        String str5 = OneIDBundler.TAG;
                                        Intrinsics.checkNotNullExpressionValue(str5, "access$getTAG$cp(...)");
                                        logger$OneID_release2.e(str5, "An IOException occurred writing out the Bundle", e2);
                                        Tracker.DefaultImpls.finishEvent$default(OneIDBundler.this.getTracker$OneID_release(), trackerEventKeyStartTransactionEvent$default, false, OneIDError.UNKNOWN, "CLIENT_FAILURE", "error(" + e2.getMessage() + ")", false, 32, null);
                                    }
                                } else if (iCode == 304) {
                                    Tracker.DefaultImpls.finishEvent$default(OneIDBundler.this.getTracker$OneID_release(), trackerEventKeyStartTransactionEvent$default, false, null, null, null, false, 62, null);
                                    Logger logger$OneID_release3 = OneIDBundler.this.getLogger$OneID_release();
                                    String str6 = OneIDBundler.TAG;
                                    Intrinsics.checkNotNullExpressionValue(str6, "access$getTAG$cp(...)");
                                    Logger.DefaultImpls.d$default(logger$OneID_release3, str6, "The Bundle is current (304 code)", null, 4, null);
                                    OneIDBundler.this.bundleState = BundleState.ReadyCached;
                                } else if (iCode == 400) {
                                    Tracker.DefaultImpls.finishEvent$default(OneIDBundler.this.getTracker$OneID_release(), trackerEventKeyStartTransactionEvent$default, false, "UNEXPECTED_RESPONSE", "SERVICE_INTERACTION_ERROR", "url(" + strCompileURL + ")", false, 34, null);
                                    OneIDBundler.this.bundleState = BundleState.FailedDownload;
                                    Logger logger$OneID_release4 = OneIDBundler.this.getLogger$OneID_release();
                                    String str7 = OneIDBundler.TAG;
                                    Intrinsics.checkNotNullExpressionValue(str7, "access$getTAG$cp(...)");
                                    Logger.DefaultImpls.e$default(logger$OneID_release4, str7, "Something was not configured properly in the bundle request. URL: " + strCompileURL, null, 4, null);
                                } else {
                                    OneIDBundler.this.getTracker$OneID_release().finishEvent(trackerEventKeyStartTransactionEvent$default, false, "UNEXPECTED_RESPONSE", "SERVICE_INTERACTION_ERROR", "url(" + strCompileURL + ")", true);
                                    OneIDBundler.this.bundleState = BundleState.FailedDownload;
                                    Logger logger$OneID_release5 = OneIDBundler.this.getLogger$OneID_release();
                                    String str8 = OneIDBundler.TAG;
                                    Intrinsics.checkNotNullExpressionValue(str8, "access$getTAG$cp(...)");
                                    Logger.DefaultImpls.e$default(logger$OneID_release5, str8, "Service returned error " + response.code() + ". URL: " + strCompileURL, null, 4, null);
                                }
                                OneIDBundler.this.bundleGuardian.release();
                                BundleState bundleState4 = OneIDBundler.this.bundleState;
                                BundleState bundleState5 = BundleState.ReadyNew;
                                if (bundleState4 == bundleState5 || OneIDBundler.this.bundleState == BundleState.ReadyCached) {
                                    listener2 = listener;
                                    if (OneIDBundler.this.bundleState == bundleState5) {
                                        z = true;
                                    }
                                    listener2.onComplete(z);
                                }
                            } catch (Exception e3) {
                                Tracker.DefaultImpls.finishEvent$default(OneIDBundler.this.getTracker$OneID_release(), trackerEventKeyStartTransactionEvent$default, true, "INVALID_RESPONSE", "CLIENT_FAILURE", "throwable(" + e3.getMessage() + ")", false, 32, null);
                                Logger logger$OneID_release6 = OneIDBundler.this.getLogger$OneID_release();
                                String str9 = OneIDBundler.TAG;
                                Intrinsics.checkNotNullExpressionValue(str9, "access$getTAG$cp(...)");
                                logger$OneID_release6.e(str9, "An unknown Exception occurred in the download bundle response", e3);
                                OneIDBundler.this.bundleGuardian.release();
                                BundleState bundleState6 = OneIDBundler.this.bundleState;
                                BundleState bundleState7 = BundleState.ReadyNew;
                                if (bundleState6 != bundleState7 && OneIDBundler.this.bundleState != BundleState.ReadyCached) {
                                    return;
                                }
                                listener2 = listener;
                                if (OneIDBundler.this.bundleState == bundleState7) {
                                }
                            }
                        } catch (Throwable th) {
                            OneIDBundler.this.bundleGuardian.release();
                            BundleState bundleState8 = OneIDBundler.this.bundleState;
                            BundleState bundleState9 = BundleState.ReadyNew;
                            if (bundleState8 == bundleState9 || OneIDBundler.this.bundleState == BundleState.ReadyCached) {
                                listener.onComplete(OneIDBundler.this.bundleState == bundleState9);
                            }
                            throw th;
                        }
                    }

                    @Override // retrofit2.Callback
                    public void onFailure(Call<ResponseBody> call, Throwable t) {
                        Intrinsics.checkNotNullParameter(call, "call");
                        Intrinsics.checkNotNullParameter(t, "t");
                        OneIDTrackerEvent event2 = OneIDBundler.this.getTracker$OneID_release().getEvent(trackerEventKeyStartTransactionEvent$default);
                        if (event2 != null) {
                            event2.appendCodes$OneID_release(null, null, "throwable(" + t.getMessage() + ")");
                        }
                        Logger logger$OneID_release = OneIDBundler.this.getLogger$OneID_release();
                        String str3 = OneIDBundler.TAG;
                        Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$cp(...)");
                        Logger.DefaultImpls.e$default(logger$OneID_release, str3, "This is throwable message: " + t.getLocalizedMessage(), null, 4, null);
                        if (t instanceof IOException) {
                            OneIDBundler.this.bundleState = BundleState.FailedDownload;
                            Logger logger$OneID_release2 = OneIDBundler.this.getLogger$OneID_release();
                            String str4 = OneIDBundler.TAG;
                            Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$cp(...)");
                            Logger.DefaultImpls.e$default(logger$OneID_release2, str4, "A connection error occurred", null, 4, null);
                        } else {
                            OneIDBundler.this.bundleState = BundleState.FailedDownload;
                            Logger logger$OneID_release3 = OneIDBundler.this.getLogger$OneID_release();
                            String str5 = OneIDBundler.TAG;
                            Intrinsics.checkNotNullExpressionValue(str5, "access$getTAG$cp(...)");
                            Logger.DefaultImpls.e$default(logger$OneID_release3, str5, "Call Failed", null, 4, null);
                        }
                        listener.onFailure(trackerEventKeyStartTransactionEvent$default);
                        OneIDBundler.this.bundleGuardian.release();
                    }
                });
                return;
            } catch (Exception e2) {
                e = e2;
                exc = e;
            }
        } catch (Exception e3) {
            e = e3;
        }
        exc = e;
        if (exc instanceof TimeoutException) {
            Logger logger$OneID_release = getLogger$OneID_release();
            String TAG2 = TAG;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            Logger.DefaultImpls.e$default(logger$OneID_release, TAG2, "A timeout occurred while waiting to get access to the cached Bundle", null, 4, null);
            return;
        }
        Logger logger$OneID_release2 = getLogger$OneID_release();
        String TAG3 = TAG;
        Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
        Logger.DefaultImpls.e$default(logger$OneID_release2, TAG3, "An unknown Exception occurred trying to download the bundle", null, 4, null);
        this.bundleGuardian.release();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void writeBundle(InputStream bundleInputStream, OneIDTrackerEvent event) throws IOException {
        File file = this.bundleFile;
        Unit unit = null;
        if (file != null) {
            AtomicFile atomicFile = new AtomicFile(file);
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            try {
                try {
                    writeBundle$lambda$14$attemptWrite(objectRef, atomicFile, bundleInputStream);
                } catch (IOException unused) {
                    if (objectRef.element != 0) {
                        atomicFile.failWrite((FileOutputStream) objectRef.element);
                        if (event != null) {
                            event.appendCodes$OneID_release(null, null, "bundleRemoved(" + this.bundleFile + ")");
                        }
                    }
                    try {
                        writeBundle$lambda$14$attemptWrite(objectRef, atomicFile, bundleInputStream);
                    } catch (Exception e) {
                        if (objectRef.element != 0) {
                            atomicFile.failWrite((FileOutputStream) objectRef.element);
                        }
                        throw new IOException("Failed to write the bundle file", e);
                    }
                } catch (Exception e2) {
                    throw new IOException("Failed to write the bundle file", e2);
                }
                bundleInputStream.close();
                unit = Unit.INSTANCE;
            } catch (Throwable th) {
                bundleInputStream.close();
                throw th;
            }
        }
        if (unit == null) {
            throw new IOException("The bundle file was not initialized");
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [T, java.io.FileOutputStream] */
    private static final void writeBundle$lambda$14$attemptWrite(Ref.ObjectRef<FileOutputStream> objectRef, AtomicFile atomicFile, InputStream inputStream) throws IOException {
        ?? StartWrite = atomicFile.startWrite();
        objectRef.element = StartWrite;
        Closeable closeable = (Closeable) StartWrite;
        try {
            FileOutputStream fileOutputStream = (FileOutputStream) closeable;
            if (fileOutputStream != null) {
                ByteStreamsKt.copyTo$default(inputStream, fileOutputStream, 0, 2, null);
                fileOutputStream.flush();
            }
            atomicFile.finishWrite(fileOutputStream);
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(closeable, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(closeable, th);
                throw th2;
            }
        }
    }

    private final String getIfNoneMatchHeader() {
        SharedPreferences sharedPreferences = this.sharedPreferences;
        String str = this.storedETagKey;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("storedETagKey");
            str = null;
        }
        String string = sharedPreferences.getString(str, null);
        boolean zHasBundle = hasBundle();
        if (string != null && zHasBundle) {
            return string;
        }
        if (zHasBundle) {
            return null;
        }
        return "0xDEADBEEF";
    }
}
