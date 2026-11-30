package com.disney.id.android;

import android.content.Context;
import android.content.res.Resources;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.internal.configuration.ConfigurationDownloader;
import com.disney.id.android.dagger.OneIDDagger;
import com.disney.id.android.extensions.JSONExtensionsKt;
import com.disney.id.android.localdata.ExposedStorage;
import com.disney.id.android.logging.Logger;
import com.disney.id.android.scalp.SiteConfigAndL10nProvider;
import com.disney.id.android.tracker.EventAction;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.tracker.Tracker;
import com.disney.id.android.tracker.TrackerEventKey;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: OneIDSCALPController.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u0081\u00012\u00020\u0001:\u0004\u0081\u0001\u0082\u0001B\u0005¢\u0006\u0002\u0010\u0002J&\u0010Q\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040R2\u0006\u0010S\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0002J\u0010\u0010T\u001a\u00020-2\u0006\u0010(\u001a\u00020\u001dH\u0002J\b\u0010U\u001a\u00020VH\u0016J(\u0010W\u001a\"\u0012\u0004\u0012\u00020Y\u0012\u0004\u0012\u00020\u001d\u0018\u00010Xj\u0010\u0012\u0004\u0012\u00020Y\u0012\u0004\u0012\u00020\u001d\u0018\u0001`ZH\u0016J\b\u0010[\u001a\u00020\u0004H\u0016J\b\u0010\\\u001a\u00020\u0004H\u0016J\n\u0010]\u001a\u0004\u0018\u00010\u001dH\u0016J\n\u0010^\u001a\u0004\u0018\u00010_H\u0016J\n\u0010`\u001a\u0004\u0018\u00010\u0004H\u0016J\n\u0010a\u001a\u0004\u0018\u00010\u0004H\u0016J\n\u0010b\u001a\u0004\u0018\u00010_H\u0016J\n\u0010c\u001a\u0004\u0018\u00010_H\u0016J\u0010\u0010d\u001a\u00020\u00042\u0006\u0010e\u001a\u00020\u0004H\u0016J\u0012\u0010f\u001a\u0004\u0018\u00010_2\u0006\u0010g\u001a\u00020\u0004H\u0016J\n\u0010h\u001a\u0004\u0018\u00010\u001dH\u0016J\n\u0010i\u001a\u0004\u0018\u00010\u001dH\u0016J\u001e\u0010j\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010N\u001a\u0004\u0018\u00010\u0004H\u0016J\u001a\u0010k\u001a\u00020V2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010l\u001a\u00020\u0004H\u0016J\b\u0010m\u001a\u00020VH\u0016J\b\u0010n\u001a\u00020VH\u0016J\u0010\u0010o\u001a\u00020V2\u0006\u0010p\u001a\u00020qH\u0016J,\u0010r\u001a\u00020-2\b\u0010s\u001a\u0004\u0018\u00010\u00042\u0006\u0010t\u001a\u00020u2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010v\u001a\u00020wH\u0017J\u001a\u0010x\u001a\u00020-2\u0006\u0010S\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0016J\u001d\u0010y\u001a\u00020-2\u0006\u0010t\u001a\u00020u2\u0006\u0010z\u001a\u00020\u0004H\u0000¢\u0006\u0002\b{J\u0010\u0010|\u001a\u00020-2\u0006\u0010}\u001a\u00020\u001dH\u0002J \u0010~\u001a\u0004\u0018\u00010\u007f2\u0006\u0010t\u001a\u00020u2\u0006\u0010z\u001a\u00020\u0004H\u0000¢\u0006\u0003\b\u0080\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u001e\u0010\u000e\u001a\u00020\u000f8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R/\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u00158V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001c\u001a\u00020\u001dX\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001e\u0010\"\u001a\u00020#8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001c\u0010(\u001a\u0004\u0018\u00010\u001dX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u001f\"\u0004\b*\u0010!R2\u0010+\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0012\u0004\u0012\u00020-\u0018\u00010,X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001e\u00102\u001a\u0002038\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u0010\u00108\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u00109\u001a\u00020:8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u001c\u0010?\u001a\u0004\u0018\u00010\u001dX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010\u001f\"\u0004\bA\u0010!R\u001e\u0010B\u001a\u00020C8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\u001e\u0010H\u001a\u00020I8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u001c\u0010N\u001a\u0004\u0018\u00010\u0004X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010\u0006\"\u0004\bP\u0010\b¨\u0006\u0083\u0001"}, d2 = {"Lcom/disney/id/android/OneIDSCALPController;", "Lcom/disney/id/android/SCALPController;", "()V", "ageBand", "", "getAgeBand", "()Ljava/lang/String;", "setAgeBand", "(Ljava/lang/String;)V", "assertedCountry", "getAssertedCountry", "setAssertedCountry", "configCallback", "Lcom/disney/id/android/OneIDSCALPController$SCALPListener;", "configHandler", "Lcom/disney/id/android/ConfigHandler;", "getConfigHandler$OneID_release", "()Lcom/disney/id/android/ConfigHandler;", "setConfigHandler$OneID_release", "(Lcom/disney/id/android/ConfigHandler;)V", "<set-?>", "Lcom/disney/id/android/SCALPController$SiteConfigDownloadStatus;", "isLoaded", "()Lcom/disney/id/android/SCALPController$SiteConfigDownloadStatus;", "setLoaded", "(Lcom/disney/id/android/SCALPController$SiteConfigDownloadStatus;)V", "isLoaded$delegate", "Lkotlin/properties/ReadWriteProperty;", "localizedStrings", "Lorg/json/JSONObject;", "getLocalizedStrings$OneID_release", "()Lorg/json/JSONObject;", "setLocalizedStrings$OneID_release", "(Lorg/json/JSONObject;)V", "logger", "Lcom/disney/id/android/logging/Logger;", "getLogger$OneID_release", "()Lcom/disney/id/android/logging/Logger;", "setLogger$OneID_release", "(Lcom/disney/id/android/logging/Logger;)V", "mobileConfig", "getMobileConfig$OneID_release", "setMobileConfig$OneID_release", "onLoadedChanged", "Lkotlin/Function2;", "", "getOnLoadedChanged", "()Lkotlin/jvm/functions/Function2;", "setOnLoadedChanged", "(Lkotlin/jvm/functions/Function2;)V", "oneIDStorage", "Lcom/disney/id/android/localdata/ExposedStorage;", "getOneIDStorage$OneID_release", "()Lcom/disney/id/android/localdata/ExposedStorage;", "setOneIDStorage$OneID_release", "(Lcom/disney/id/android/localdata/ExposedStorage;)V", "previouslyUsedLanguageCode", "scalpConfigHandler", "Lcom/disney/id/android/SCALPConfigHandler;", "getScalpConfigHandler$OneID_release", "()Lcom/disney/id/android/SCALPConfigHandler;", "setScalpConfigHandler$OneID_release", "(Lcom/disney/id/android/SCALPConfigHandler;)V", OneIDSCALPController.SITE_CONFIG_KEY, "getSiteConfig$OneID_release", "setSiteConfig$OneID_release", "swid", "Lcom/disney/id/android/SWID;", "getSwid$OneID_release", "()Lcom/disney/id/android/SWID;", "setSwid$OneID_release", "(Lcom/disney/id/android/SWID;)V", "tracker", "Lcom/disney/id/android/tracker/Tracker;", "getTracker$OneID_release", "()Lcom/disney/id/android/tracker/Tracker;", "setTracker$OneID_release", "(Lcom/disney/id/android/tracker/Tracker;)V", "uiVersion", "getUiVersion", "setUiVersion", "buildCacheKey", "Lkotlin/Pair;", "version", "cacheMobileConfig", "canAutogenerateUsername", "", "getAgeBands", "Ljava/util/HashMap;", "Lcom/disney/id/android/AgeBand;", "Lkotlin/collections/HashMap;", "getBundleVersion", "getBundlerURL", "getCompliance", "getCountries", "Lorg/json/JSONArray;", "getCountryCode", "getDetectedCountry", "getLegalDisclosures", "getMarketingEntities", "getMessage", "textId", "getNewslettersForCampaignId", "campaignId", "getRegisterFields", "getSiteConfig", "hasCachedMobileConfig", "hasPromotionId", "promotionID", "isBiometricEnabled", "isExpiredNotificationEnabled", "isHeadlessAllowed", "eventKey", "Lcom/disney/id/android/tracker/TrackerEventKey;", "load", "conversationId", "context", "Landroid/content/Context;", "listener", "Lcom/disney/id/android/SCALPController$LoadListener;", "loadFromCache", "loadL10NFromLocalFile", "languagePref", "loadL10NFromLocalFile$OneID_release", "populateController", ConfigurationDownloader.CONFIG_CACHE_NAME, "resourceStreamForLanguagePref", "Ljava/io/InputStream;", "resourceStreamForLanguagePref$OneID_release", "Companion", "SCALPListener", "OneID_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class OneIDSCALPController implements SCALPController {
    private static final String ADULT_KEY = "ADULT";
    private static final String AGE_BANDS_KEY = "ageBands";
    private static final String AUTO_GENERATE_USERNAME_KEY = "autoGenerateUsername";
    private static final String BUNDLER_URL_KEY = "bundlerURL";
    private static final String BUNDLE_VERSION_KEY = "useVersion";
    private static final String COMPLIANCE_KEY = "compliance";
    private static final String COUNTRIES_KEY = "countries";
    private static final String COUNTRY_KEY = "country";
    private static final String CREATE_KEY = "CREATE";
    private static final String DEFAULT_CONFIG_USE_VERSION = "v2";
    private static final String DISCLOSURES_KEY = "disclosures";
    private static final String ENABLED_KEY = "enabled";
    private static final String ENTITIES_KEY = "entities";
    private static final String EXPIRED_NOTIFICATION_KEY = "expiredNotification";
    private static final String HEADLESS_KEY = "headless";
    private static final String L10N_KEY = "l10n";
    private static final String L10N_MESSAGE_KEY = "message";
    private static final String L10N_MOBILE_KEY = "mobile";
    private static final String LEGAL_KEY = "legal";
    private static final String LOCALIZED_STRINGS_RESOURCE_NAME_FORMAT = "did_%s";
    private static final String MARKETING_KEY = "marketing";
    private static final String NEWSLETTERS_KEY = "newsletters";
    private static final String NOTIFICATION_EXPIRED_KEY = "notificationExpiredEnabled";
    private static final String SESSION_KEY = "session";
    private static final String SITE_CONFIG_KEY = "siteConfig";
    private static final String TOUCH_ID_KEY = "touchId";
    private static final String UIVERSION_KEY = "uiVersion";
    private static final String UI_CONFIG_KEY = "uiConfig";
    public static final String USE_VERSION_2 = "v2";
    public static final String USE_VERSION_4 = "v4";
    public static final String USE_VERSION_DEFAULT = "default";
    private String ageBand;
    private String assertedCountry;
    private SCALPListener configCallback;

    @Inject
    public ConfigHandler configHandler;

    /* JADX INFO: renamed from: isLoaded$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty isLoaded;
    public JSONObject localizedStrings;

    @Inject
    public Logger logger;
    private JSONObject mobileConfig;
    private Function2<? super SCALPController.SiteConfigDownloadStatus, ? super SCALPController.SiteConfigDownloadStatus, Unit> onLoadedChanged;

    @Inject
    public ExposedStorage oneIDStorage;
    private String previouslyUsedLanguageCode;

    @Inject
    public SCALPConfigHandler scalpConfigHandler;
    private JSONObject siteConfig;

    @Inject
    public SWID swid;

    @Inject
    public Tracker tracker;
    private String uiVersion;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(OneIDSCALPController.class, "isLoaded", "isLoaded()Lcom/disney/id/android/SCALPController$SiteConfigDownloadStatus;", 0))};
    private static final String TAG = "OneIDSCALPController";

    /* JADX INFO: compiled from: OneIDSCALPController.kt */
    @Metadata(k = 3, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SCALPController.SiteConfigDownloadStatus.values().length];
            try {
                iArr[SCALPController.SiteConfigDownloadStatus.FailedToDownload.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SCALPController.SiteConfigDownloadStatus.Downloaded.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public OneIDSCALPController() {
        Delegates delegates = Delegates.INSTANCE;
        final Object obj = null;
        this.isLoaded = new ObservableProperty<SCALPController.SiteConfigDownloadStatus>(obj) { // from class: com.disney.id.android.OneIDSCALPController$special$$inlined$observable$1
            protected void afterChange(KProperty<?> property, SCALPController.SiteConfigDownloadStatus oldValue, SCALPController.SiteConfigDownloadStatus newValue) {
                Intrinsics.checkNotNullParameter(property, "property");
                SCALPController.SiteConfigDownloadStatus siteConfigDownloadStatus = newValue;
                SCALPController.SiteConfigDownloadStatus siteConfigDownloadStatus2 = oldValue;
                Function2<SCALPController.SiteConfigDownloadStatus, SCALPController.SiteConfigDownloadStatus, Unit> onLoadedChanged = this.getOnLoadedChanged();
                if (onLoadedChanged != null) {
                    onLoadedChanged.invoke(siteConfigDownloadStatus2, siteConfigDownloadStatus);
                }
            }
        };
        OneIDDagger.getComponent().inject(this);
    }

    @Override // com.disney.id.android.SCALPController
    public SCALPController.SiteConfigDownloadStatus isLoaded() {
        return (SCALPController.SiteConfigDownloadStatus) this.isLoaded.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.disney.id.android.SCALPController
    public void setLoaded(SCALPController.SiteConfigDownloadStatus siteConfigDownloadStatus) {
        this.isLoaded.setValue(this, $$delegatedProperties[0], siteConfigDownloadStatus);
    }

    @Override // com.disney.id.android.SCALPController
    public Function2<SCALPController.SiteConfigDownloadStatus, SCALPController.SiteConfigDownloadStatus, Unit> getOnLoadedChanged() {
        return this.onLoadedChanged;
    }

    @Override // com.disney.id.android.SCALPController
    public void setOnLoadedChanged(Function2<? super SCALPController.SiteConfigDownloadStatus, ? super SCALPController.SiteConfigDownloadStatus, Unit> function2) {
        this.onLoadedChanged = function2;
    }

    public final ExposedStorage getOneIDStorage$OneID_release() {
        ExposedStorage exposedStorage = this.oneIDStorage;
        if (exposedStorage != null) {
            return exposedStorage;
        }
        Intrinsics.throwUninitializedPropertyAccessException("oneIDStorage");
        return null;
    }

    public final void setOneIDStorage$OneID_release(ExposedStorage exposedStorage) {
        Intrinsics.checkNotNullParameter(exposedStorage, "<set-?>");
        this.oneIDStorage = exposedStorage;
    }

    public final Logger getLogger$OneID_release() {
        Logger logger = this.logger;
        if (logger != null) {
            return logger;
        }
        Intrinsics.throwUninitializedPropertyAccessException("logger");
        return null;
    }

    public final void setLogger$OneID_release(Logger logger) {
        Intrinsics.checkNotNullParameter(logger, "<set-?>");
        this.logger = logger;
    }

    public final ConfigHandler getConfigHandler$OneID_release() {
        ConfigHandler configHandler = this.configHandler;
        if (configHandler != null) {
            return configHandler;
        }
        Intrinsics.throwUninitializedPropertyAccessException("configHandler");
        return null;
    }

    public final void setConfigHandler$OneID_release(ConfigHandler configHandler) {
        Intrinsics.checkNotNullParameter(configHandler, "<set-?>");
        this.configHandler = configHandler;
    }

    public final SWID getSwid$OneID_release() {
        SWID swid = this.swid;
        if (swid != null) {
            return swid;
        }
        Intrinsics.throwUninitializedPropertyAccessException("swid");
        return null;
    }

    public final void setSwid$OneID_release(SWID swid) {
        Intrinsics.checkNotNullParameter(swid, "<set-?>");
        this.swid = swid;
    }

    public final Tracker getTracker$OneID_release() {
        Tracker tracker = this.tracker;
        if (tracker != null) {
            return tracker;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tracker");
        return null;
    }

    public final void setTracker$OneID_release(Tracker tracker) {
        Intrinsics.checkNotNullParameter(tracker, "<set-?>");
        this.tracker = tracker;
    }

    public final SCALPConfigHandler getScalpConfigHandler$OneID_release() {
        SCALPConfigHandler sCALPConfigHandler = this.scalpConfigHandler;
        if (sCALPConfigHandler != null) {
            return sCALPConfigHandler;
        }
        Intrinsics.throwUninitializedPropertyAccessException("scalpConfigHandler");
        return null;
    }

    public final void setScalpConfigHandler$OneID_release(SCALPConfigHandler sCALPConfigHandler) {
        Intrinsics.checkNotNullParameter(sCALPConfigHandler, "<set-?>");
        this.scalpConfigHandler = sCALPConfigHandler;
    }

    /* JADX INFO: renamed from: getMobileConfig$OneID_release, reason: from getter */
    public final JSONObject getMobileConfig() {
        return this.mobileConfig;
    }

    public final void setMobileConfig$OneID_release(JSONObject jSONObject) {
        this.mobileConfig = jSONObject;
    }

    public final JSONObject getSiteConfig$OneID_release() {
        return this.siteConfig;
    }

    public final void setSiteConfig$OneID_release(JSONObject jSONObject) {
        this.siteConfig = jSONObject;
    }

    public final JSONObject getLocalizedStrings$OneID_release() {
        JSONObject jSONObject = this.localizedStrings;
        if (jSONObject != null) {
            return jSONObject;
        }
        Intrinsics.throwUninitializedPropertyAccessException("localizedStrings");
        return null;
    }

    public final void setLocalizedStrings$OneID_release(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<set-?>");
        this.localizedStrings = jSONObject;
    }

    public final String getAgeBand() {
        return this.ageBand;
    }

    public final void setAgeBand(String str) {
        this.ageBand = str;
    }

    @Override // com.disney.id.android.SCALPController
    public String getAssertedCountry() {
        return this.assertedCountry;
    }

    @Override // com.disney.id.android.SCALPController
    public void setAssertedCountry(String str) {
        this.assertedCountry = str;
    }

    @Override // com.disney.id.android.SCALPController
    public String getUiVersion() {
        return this.uiVersion;
    }

    @Override // com.disney.id.android.SCALPController
    public void setUiVersion(String str) {
        this.uiVersion = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: OneIDSCALPController.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0015H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0016"}, d2 = {"Lcom/disney/id/android/OneIDSCALPController$SCALPListener;", "Lcom/disney/id/android/scalp/SiteConfigAndL10nProvider$Listener;", "controller", "Lcom/disney/id/android/OneIDSCALPController;", "transactionEventKey", "Lcom/disney/id/android/tracker/TrackerEventKey;", "listener", "Lcom/disney/id/android/SCALPController$LoadListener;", "(Lcom/disney/id/android/OneIDSCALPController;Lcom/disney/id/android/tracker/TrackerEventKey;Lcom/disney/id/android/SCALPController$LoadListener;)V", "getController", "()Lcom/disney/id/android/OneIDSCALPController;", "getListener", "()Lcom/disney/id/android/SCALPController$LoadListener;", "getTransactionEventKey", "()Lcom/disney/id/android/tracker/TrackerEventKey;", "onConfigLoadFailure", "", "error", "", "onConfigLoadSuccess", ConfigurationDownloader.CONFIG_CACHE_NAME, "Lorg/json/JSONObject;", "OneID_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    static final class SCALPListener implements SiteConfigAndL10nProvider.Listener {
        private final OneIDSCALPController controller;
        private final SCALPController.LoadListener listener;
        private final TrackerEventKey transactionEventKey;

        public SCALPListener(OneIDSCALPController oneIDSCALPController, TrackerEventKey trackerEventKey, SCALPController.LoadListener loadListener) {
            Intrinsics.checkNotNullParameter(oneIDSCALPController, "controller");
            Intrinsics.checkNotNullParameter(trackerEventKey, "transactionEventKey");
            Intrinsics.checkNotNullParameter(loadListener, "listener");
            this.controller = oneIDSCALPController;
            this.transactionEventKey = trackerEventKey;
            this.listener = loadListener;
        }

        public final OneIDSCALPController getController() {
            return this.controller;
        }

        public final SCALPController.LoadListener getListener() {
            return this.listener;
        }

        public final TrackerEventKey getTransactionEventKey() {
            return this.transactionEventKey;
        }

        @Override // com.disney.id.android.scalp.SiteConfigAndL10nProvider.Listener
        public void onConfigLoadSuccess(JSONObject config) {
            Intrinsics.checkNotNullParameter(config, ConfigurationDownloader.CONFIG_CACHE_NAME);
            this.controller.populateController(config);
            this.controller.cacheMobileConfig(config);
            Tracker.DefaultImpls.finishEvent$default(this.controller.getTracker$OneID_release(), this.transactionEventKey, false, null, null, null, false, 62, null);
            this.listener.configLoadComplete(this.controller.getBundleVersion(), this.controller.getBundlerURL());
        }

        @Override // com.disney.id.android.scalp.SiteConfigAndL10nProvider.Listener
        public void onConfigLoadFailure(String error) {
            Intrinsics.checkNotNullParameter(error, "error");
            Logger logger$OneID_release = this.controller.getLogger$OneID_release();
            String str = OneIDSCALPController.TAG;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$cp(...)");
            Logger.DefaultImpls.e$default(logger$OneID_release, str, error, null, 4, null);
            OneIDTrackerEvent event = this.controller.getTracker$OneID_release().getEvent(this.transactionEventKey);
            if (event != null) {
                event.appendCodes$OneID_release(null, null, "error(" + error + ")");
            }
            BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), (CoroutineContext) null, (CoroutineStart) null, new OneIDSCALPController$SCALPListener$onConfigLoadFailure$1(this, null), 3, (Object) null);
            this.listener.configLoadError(this.transactionEventKey, error);
        }
    }

    private final Pair<String, String> buildCacheKey(String version, String ageBand) {
        Config config = getConfigHandler$OneID_release().get();
        if (ageBand == null) {
            ageBand = "";
        }
        String assertedCountry = getAssertedCountry();
        String str = assertedCountry != null ? assertedCountry : "";
        String str2 = "mobileConfig:" + version + ":" + config.getClientId() + ":" + config.getEnvironment().name() + ":" + config.getLanguage() + ":" + ageBand + ":" + str;
        return new Pair<>(str2, str2 + ":ts");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void cacheMobileConfig(JSONObject mobileConfig) {
        String string = getOneIDStorage$OneID_release().getString("uiVersion", null);
        if (string == null) {
            string = "default";
        }
        Pair<String, String> pairBuildCacheKey = buildCacheKey(string, this.ageBand);
        String str = (String) pairBuildCacheKey.component1();
        getOneIDStorage$OneID_release().putLong((String) pairBuildCacheKey.component2(), new Date().getTime());
        ExposedStorage oneIDStorage$OneID_release = getOneIDStorage$OneID_release();
        String string2 = !(mobileConfig instanceof JSONObject) ? mobileConfig.toString() : JSONObjectInstrumentation.toString(mobileConfig);
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        oneIDStorage$OneID_release.putString(str, string2);
    }

    @Override // com.disney.id.android.SCALPController
    public String hasCachedMobileConfig(String ageBand, String uiVersion) {
        String str = uiVersion;
        if (str == null || str.length() == 0) {
            uiVersion = "default";
        }
        if (getOneIDStorage$OneID_release().contains((String) buildCacheKey(uiVersion, ageBand).component1())) {
            return uiVersion;
        }
        return null;
    }

    @Override // com.disney.id.android.SCALPController
    public void loadFromCache(String version, String ageBand) {
        Intrinsics.checkNotNullParameter(version, "version");
        String string$default = ExposedStorage.DefaultImpls.getString$default(getOneIDStorage$OneID_release(), (String) buildCacheKey(version, ageBand).component1(), null, 2, null);
        if (string$default != null) {
            populateController(new JSONObject(string$default));
            this.ageBand = ageBand;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void populateController(JSONObject config) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        this.mobileConfig = config;
        this.siteConfig = config.optJSONObject(SITE_CONFIG_KEY);
        getScalpConfigHandler$OneID_release().setDetectedCountry(getDetectedCountry());
        JSONObject jSONObjectOptJSONObject3 = config.optJSONObject(L10N_KEY);
        if (jSONObjectOptJSONObject3 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject(L10N_MOBILE_KEY)) != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("message")) != null) {
            setLocalizedStrings$OneID_release(jSONObjectOptJSONObject2);
        }
        getTracker$OneID_release().setLightboxVersion(getBundleVersion());
        BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2(null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.disney.id.android.OneIDSCALPController$populateController$2, reason: invalid class name */
    /* JADX INFO: compiled from: OneIDSCALPController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.id.android.OneIDSCALPController$populateController$2", f = "OneIDSCALPController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OneIDSCALPController.this.new AnonymousClass2(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            OneIDSCALPController.this.setLoaded(SCALPController.SiteConfigDownloadStatus.Downloaded);
            return Unit.INSTANCE;
        }
    }

    @Override // com.disney.id.android.SCALPController
    public void load(String conversationId, Context context, String ageBand, SCALPController.LoadListener listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.ageBand = ageBand;
        Config config = getConfigHandler$OneID_release().get();
        String language = config.getLanguage();
        String str = this.previouslyUsedLanguageCode;
        if (str == null || !Intrinsics.areEqual(str, language)) {
            loadL10NFromLocalFile$OneID_release(context, language);
            this.previouslyUsedLanguageCode = language;
        }
        SiteConfigAndL10nProvider siteConfigAndL10nProvider = new SiteConfigAndL10nProvider(config.getClientId(), config.getEnvironment().toString(), language, ageBand, getAssertedCountry(), getUiVersion(), context, null, 128, null);
        TrackerEventKey trackerEventKeyStartTransactionEvent$default = Tracker.DefaultImpls.startTransactionEvent$default(getTracker$OneID_release(), conversationId, EventAction.SERVICE_DOWNLOAD_CONFIG, getSwid$OneID_release().get(), null, null, 24, null);
        SCALPListener sCALPListener = new SCALPListener(this, trackerEventKeyStartTransactionEvent$default, listener);
        this.configCallback = sCALPListener;
        siteConfigAndL10nProvider.getConfig$OneID_release(sCALPListener, trackerEventKeyStartTransactionEvent$default);
    }

    @Override // com.disney.id.android.SCALPController
    public String getBundleVersion() {
        String stringSafely;
        JSONObject jSONObject = this.mobileConfig;
        return (jSONObject == null || (stringSafely = JSONExtensionsKt.getStringSafely(jSONObject, BUNDLE_VERSION_KEY)) == null) ? "v2" : stringSafely;
    }

    @Override // com.disney.id.android.SCALPController
    public String getBundlerURL() {
        String str = EnvironmentConfiguration.INSTANCE.configurationFor(getConfigHandler$OneID_release().get().getEnvironment()).getBundlerURL() + "/v2";
        JSONObject jSONObject = this.mobileConfig;
        String strOptString = jSONObject != null ? jSONObject.optString(BUNDLER_URL_KEY, str) : null;
        return strOptString == null ? str : strOptString;
    }

    @Override // com.disney.id.android.SCALPController
    public String getMessage(String textId) {
        Intrinsics.checkNotNullParameter(textId, "textId");
        String strOptString = getLocalizedStrings$OneID_release().optString(textId, textId);
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        return strOptString;
    }

    @Override // com.disney.id.android.SCALPController
    public JSONArray getLegalDisclosures() {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObject = this.siteConfig;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject(LEGAL_KEY)) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(ADULT_KEY)) == null) {
            return null;
        }
        return jSONObjectOptJSONObject2.optJSONArray(DISCLOSURES_KEY);
    }

    @Override // com.disney.id.android.SCALPController
    public JSONArray getMarketingEntities() {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObject = this.siteConfig;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject(MARKETING_KEY)) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(ADULT_KEY)) == null) {
            return null;
        }
        return jSONObjectOptJSONObject2.optJSONArray(ENTITIES_KEY);
    }

    @Override // com.disney.id.android.SCALPController
    public JSONObject getCompliance() {
        JSONObject jSONObject = this.siteConfig;
        if (jSONObject != null) {
            return jSONObject.optJSONObject(COMPLIANCE_KEY);
        }
        return null;
    }

    @Override // com.disney.id.android.SCALPController
    public JSONArray getCountries() {
        JSONObject compliance = getCompliance();
        if (compliance != null) {
            return compliance.optJSONArray(COUNTRIES_KEY);
        }
        return null;
    }

    @Override // com.disney.id.android.SCALPController
    public String getDetectedCountry() {
        HashMap<AgeBand, JSONObject> ageBands = getAgeBands();
        if (ageBands == null) {
            return null;
        }
        JSONObject jSONObject = ageBands.get(AgeBand.ADULT);
        if (jSONObject != null) {
            Intrinsics.checkNotNull(jSONObject);
            String stringSafely = JSONExtensionsKt.getStringSafely(jSONObject, "country");
            if (stringSafely != null) {
                return stringSafely;
            }
        }
        JSONObject jSONObject2 = ageBands.get(AgeBand.TEEN);
        if (jSONObject2 != null) {
            Intrinsics.checkNotNull(jSONObject2);
            String stringSafely2 = JSONExtensionsKt.getStringSafely(jSONObject2, "country");
            if (stringSafely2 != null) {
                return stringSafely2;
            }
        }
        JSONObject jSONObject3 = ageBands.get(AgeBand.CHILD);
        if (jSONObject3 == null) {
            return null;
        }
        Intrinsics.checkNotNull(jSONObject3);
        String stringSafely3 = JSONExtensionsKt.getStringSafely(jSONObject3, "country");
        if (stringSafely3 != null) {
            return stringSafely3;
        }
        return null;
    }

    @Override // com.disney.id.android.SCALPController
    public JSONArray getNewslettersForCampaignId(String campaignId) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        Intrinsics.checkNotNullParameter(campaignId, "campaignId");
        JSONObject jSONObject = this.siteConfig;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("newsletters")) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(ADULT_KEY)) == null) {
            return null;
        }
        return jSONObjectOptJSONObject2.optJSONArray(campaignId);
    }

    @Override // com.disney.id.android.SCALPController
    public String getCountryCode() {
        return getDetectedCountry();
    }

    @Override // com.disney.id.android.SCALPController
    public JSONObject getRegisterFields() {
        JSONObject jSONObject;
        HashMap<AgeBand, JSONObject> ageBands = getAgeBands();
        if (ageBands == null || (jSONObject = ageBands.get(AgeBand.ADULT)) == null) {
            return null;
        }
        return jSONObject.optJSONObject(CREATE_KEY);
    }

    @Override // com.disney.id.android.SCALPController
    public JSONObject getSiteConfig() {
        return this.siteConfig;
    }

    @Override // com.disney.id.android.SCALPController
    public boolean canAutogenerateUsername() {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObject = this.siteConfig;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject(UI_CONFIG_KEY)) == null) {
            return false;
        }
        return jSONObjectOptJSONObject.optBoolean(AUTO_GENERATE_USERNAME_KEY);
    }

    @Override // com.disney.id.android.SCALPController
    public HashMap<AgeBand, JSONObject> getAgeBands() {
        JSONObject jSONObjectOptJSONObject;
        HashMap<AgeBand, JSONObject> map = new HashMap<>();
        JSONObject compliance = getCompliance();
        if (compliance != null && (jSONObjectOptJSONObject = compliance.optJSONObject(AGE_BANDS_KEY)) != null) {
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(AgeBand.ADULT.getValue());
            if (jSONObjectOptJSONObject2 != null) {
                Intrinsics.checkNotNull(jSONObjectOptJSONObject2);
                map.put(AgeBand.ADULT, jSONObjectOptJSONObject2);
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject(AgeBand.TEEN.getValue());
            if (jSONObjectOptJSONObject3 != null) {
                Intrinsics.checkNotNull(jSONObjectOptJSONObject3);
                map.put(AgeBand.TEEN, jSONObjectOptJSONObject3);
            }
            JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject.optJSONObject(AgeBand.CHILD.getValue());
            if (jSONObjectOptJSONObject4 != null) {
                Intrinsics.checkNotNull(jSONObjectOptJSONObject4);
                map.put(AgeBand.CHILD, jSONObjectOptJSONObject4);
            }
        }
        if (map.size() > 0) {
            return map;
        }
        return null;
    }

    public final InputStream resourceStreamForLanguagePref$OneID_release(Context context, String languagePref) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(languagePref, "languagePref");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.US, LOCALIZED_STRINGS_RESOURCE_NAME_FORMAT, Arrays.copyOf(new Object[]{languagePref}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        String strReplace$default = StringsKt.replace$default(str, '-', '_', false, 4, (Object) null);
        Locale locale = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
        String lowerCase = strReplace$default.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        try {
            return context.getResources().openRawResource(context.getResources().getIdentifier(lowerCase, "raw", context.getPackageName()));
        } catch (Resources.NotFoundException e) {
            Logger logger$OneID_release = getLogger$OneID_release();
            String str2 = TAG;
            Intrinsics.checkNotNullExpressionValue(str2, "TAG");
            logger$OneID_release.e(str2, "Unable to find resource stream for language: " + languagePref, e);
            return null;
        } catch (Exception e2) {
            Logger logger$OneID_release2 = getLogger$OneID_release();
            String str3 = TAG;
            Intrinsics.checkNotNullExpressionValue(str3, "TAG");
            logger$OneID_release2.e(str3, "Error opening stream for language: " + languagePref, e2);
            return null;
        }
    }

    public final void loadL10NFromLocalFile$OneID_release(Context context, String languagePref) {
        JSONObject jSONObjectOptJSONObject;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(languagePref, "languagePref");
        InputStream inputStreamResourceStreamForLanguagePref$OneID_release = resourceStreamForLanguagePref$OneID_release(context, languagePref);
        if (inputStreamResourceStreamForLanguagePref$OneID_release == null) {
            inputStreamResourceStreamForLanguagePref$OneID_release = resourceStreamForLanguagePref$OneID_release(context, Config.LANGUAGE_DEFAULT);
        }
        if (inputStreamResourceStreamForLanguagePref$OneID_release != null) {
            Reader inputStreamReader = new InputStreamReader(inputStreamResourceStreamForLanguagePref$OneID_release, Charsets.UTF_8);
            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            try {
                String text = TextStreamsKt.readText(bufferedReader);
                CloseableKt.closeFinally(bufferedReader, (Throwable) null);
                if (text.length() > 0) {
                    try {
                        JSONObject jSONObjectOptJSONObject2 = new JSONObject(text).optJSONObject(L10N_MOBILE_KEY);
                        if (jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("message")) == null) {
                            return;
                        }
                        Intrinsics.checkNotNull(jSONObjectOptJSONObject);
                        setLocalizedStrings$OneID_release(jSONObjectOptJSONObject);
                    } catch (JSONException e) {
                        Logger logger$OneID_release = getLogger$OneID_release();
                        String str = TAG;
                        Intrinsics.checkNotNullExpressionValue(str, "TAG");
                        logger$OneID_release.e(str, "Unable to serialize locally stored text file to JSON", e);
                    }
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(bufferedReader, th);
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.id.android.SCALPController
    public boolean isHeadlessAllowed(TrackerEventKey eventKey) throws NoWhenBranchMatchedException {
        OneIDTrackerEvent event;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        Intrinsics.checkNotNullParameter(eventKey, "eventKey");
        SCALPController.SiteConfigDownloadStatus siteConfigDownloadStatusIsLoaded = isLoaded();
        int i = siteConfigDownloadStatusIsLoaded == null ? -1 : WhenMappings.$EnumSwitchMapping$0[siteConfigDownloadStatusIsLoaded.ordinal()];
        boolean zOptBoolean = false;
        if (i == -1) {
            Logger logger$OneID_release = getLogger$OneID_release();
            String str = TAG;
            Intrinsics.checkNotNullExpressionValue(str, "TAG");
            Logger.DefaultImpls.e$default(logger$OneID_release, str, "SiteConfig data is not downloaded yet", null, 4, null);
            return false;
        }
        if (i == 1) {
            Logger logger$OneID_release2 = getLogger$OneID_release();
            String str2 = TAG;
            Intrinsics.checkNotNullExpressionValue(str2, "TAG");
            Logger.DefaultImpls.e$default(logger$OneID_release2, str2, "SiteConfig data failed to download", null, 4, null);
            return false;
        }
        if (i == 2) {
            JSONObject jSONObject = this.siteConfig;
            if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject(UI_CONFIG_KEY)) != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(HEADLESS_KEY)) != null) {
                zOptBoolean = jSONObjectOptJSONObject2.optBoolean(ENABLED_KEY);
            }
            if (!zOptBoolean && (event = getTracker$OneID_release().getEvent(eventKey)) != null) {
                OneIDTrackerEvent.appendCodes$OneID_release$default(event, "HEADLESS_DISALLOWED", OneIDTrackerEvent.ERROR_CATEGORY_FAILURE_BY_DESIGN, null, 4, null);
            }
            return zOptBoolean;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.disney.id.android.SCALPController
    public boolean isBiometricEnabled() {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObject = this.siteConfig;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject(UI_CONFIG_KEY)) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(TOUCH_ID_KEY)) == null) {
            return false;
        }
        return jSONObjectOptJSONObject2.optBoolean(ENABLED_KEY);
    }

    @Override // com.disney.id.android.SCALPController
    public boolean hasPromotionId(String ageBand, String promotionID) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        Intrinsics.checkNotNullParameter(promotionID, "promotionID");
        JSONObject jSONObject = this.siteConfig;
        String strOptString = (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("newsletters")) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(ageBand)) == null) ? null : jSONObjectOptJSONObject2.optString(promotionID);
        String str = strOptString;
        return (str == null || StringsKt.isBlank(str) || Intrinsics.areEqual(strOptString, "[]")) ? false : true;
    }

    @Override // com.disney.id.android.SCALPController
    public boolean isExpiredNotificationEnabled() {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        if (getOneIDStorage$OneID_release().getBoolean(NOTIFICATION_EXPIRED_KEY, false)) {
            return true;
        }
        JSONObject jSONObject = this.siteConfig;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject(SESSION_KEY)) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(EXPIRED_NOTIFICATION_KEY)) == null) {
            return false;
        }
        return jSONObjectOptJSONObject2.optBoolean(ENABLED_KEY);
    }
}
