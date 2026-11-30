package com.disney.id.android;

import android.content.Context;
import android.content.res.Resources;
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
import com.go.disney.disneycruise.athome.vendomatic.ConfigValueConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.util.Constants;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: OneIDSCALPController.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u0086\u00012\u00020\u0001:\u0004\u0086\u0001\u0087\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00072\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ%\u0010\u0012\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J3\u0010\u001b\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001a\u001a\u00020\u0019H\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u0004H\u0016¢\u0006\u0004\b!\u0010\"J\u0011\u0010#\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b#\u0010$J\u0011\u0010%\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b%\u0010\u001eJ/\u0010)\u001a\"\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\n\u0018\u00010&j\u0010\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\n\u0018\u0001`(H\u0016¢\u0006\u0004\b)\u0010*J!\u0010/\u001a\u0004\u0018\u00010,2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010+\u001a\u00020\u0004H\u0000¢\u0006\u0004\b-\u0010.J\u001f\u00102\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010+\u001a\u00020\u0004H\u0000¢\u0006\u0004\b0\u00101J\u000f\u00104\u001a\u000203H\u0016¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u000203H\u0016¢\u0006\u0004\b6\u00105R/\u0010;\u001a\u0004\u0018\u0001072\b\u00108\u001a\u0004\u0018\u0001078V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R:\u0010@\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u000107\u0012\u0006\u0012\u0004\u0018\u000107\u0012\u0004\u0012\u00020\f\u0018\u00010?8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\"\u0010G\u001a\u00020F8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\"\u0010N\u001a\u00020M8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\"\u0010U\u001a\u00020T8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\"\u0010\\\u001a\u00020[8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\"\u0010c\u001a\u00020b8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\"\u0010j\u001a\u00020i8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bj\u0010k\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010p\u001a\u0004\bq\u0010$\"\u0004\br\u0010\u000eR$\u0010s\u001a\u0004\u0018\u00010\n8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bs\u0010p\u001a\u0004\bt\u0010$\"\u0004\bu\u0010\u000eR\u0018\u0010v\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010wR\"\u0010x\u001a\u00020\n8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\bx\u0010p\u001a\u0004\by\u0010$\"\u0004\bz\u0010\u000eR$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010w\u001a\u0004\b{\u0010\u001e\"\u0004\b|\u0010}R%\u0010~\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0013\n\u0004\b~\u0010w\u001a\u0004\b\u007f\u0010\u001e\"\u0005\b\u0080\u0001\u0010}R&\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0014\n\u0004\b\u0011\u0010w\u001a\u0005\b\u0081\u0001\u0010\u001e\"\u0005\b\u0082\u0001\u0010}R\u001a\u0010\u0084\u0001\u001a\u00030\u0083\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001¨\u0006\u0088\u0001"}, d2 = {"Lcom/disney/id/android/OneIDSCALPController;", "Lcom/disney/id/android/SCALPController;", "<init>", "()V", "", "version", "ageBand", "Lkotlin/Pair;", "buildCacheKey", "(Ljava/lang/String;Ljava/lang/String;)Lkotlin/Pair;", "Lorg/json/JSONObject;", "mobileConfig", "", "cacheMobileConfig", "(Lorg/json/JSONObject;)V", ConfigurationDownloader.CONFIG_CACHE_NAME, "populateController", "uiVersion", "hasCachedMobileConfig", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "loadFromCache", "(Ljava/lang/String;Ljava/lang/String;)V", "conversationId", "Landroid/content/Context;", "context", "Lcom/disney/id/android/SCALPController$LoadListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "load", "(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;Lcom/disney/id/android/SCALPController$LoadListener;)V", "getBundleVersion", "()Ljava/lang/String;", "getBundlerURL", "textId", "getMessage", "(Ljava/lang/String;)Ljava/lang/String;", "getCompliance", "()Lorg/json/JSONObject;", "getDetectedCountry", "Ljava/util/HashMap;", "Lcom/disney/id/android/AgeBand;", "Lkotlin/collections/HashMap;", "getAgeBands", "()Ljava/util/HashMap;", "languagePref", "Ljava/io/InputStream;", "resourceStreamForLanguagePref$OneID_release", "(Landroid/content/Context;Ljava/lang/String;)Ljava/io/InputStream;", "resourceStreamForLanguagePref", "loadL10NFromLocalFile$OneID_release", "(Landroid/content/Context;Ljava/lang/String;)V", "loadL10NFromLocalFile", "", "isBiometricEnabled", "()Z", "isExpiredNotificationEnabled", "Lcom/disney/id/android/SCALPController$SiteConfigDownloadStatus;", "<set-?>", "isLoaded$delegate", "Lkotlin/properties/ReadWriteProperty;", "isLoaded", "()Lcom/disney/id/android/SCALPController$SiteConfigDownloadStatus;", "setLoaded", "(Lcom/disney/id/android/SCALPController$SiteConfigDownloadStatus;)V", "Lkotlin/Function2;", "onLoadedChanged", "Lkotlin/jvm/functions/Function2;", "getOnLoadedChanged", "()Lkotlin/jvm/functions/Function2;", "setOnLoadedChanged", "(Lkotlin/jvm/functions/Function2;)V", "Lcom/disney/id/android/localdata/ExposedStorage;", "oneIDStorage", "Lcom/disney/id/android/localdata/ExposedStorage;", "getOneIDStorage$OneID_release", "()Lcom/disney/id/android/localdata/ExposedStorage;", "setOneIDStorage$OneID_release", "(Lcom/disney/id/android/localdata/ExposedStorage;)V", "Lcom/disney/id/android/logging/Logger;", "logger", "Lcom/disney/id/android/logging/Logger;", "getLogger$OneID_release", "()Lcom/disney/id/android/logging/Logger;", "setLogger$OneID_release", "(Lcom/disney/id/android/logging/Logger;)V", "Lcom/disney/id/android/ConfigHandler;", "configHandler", "Lcom/disney/id/android/ConfigHandler;", "getConfigHandler$OneID_release", "()Lcom/disney/id/android/ConfigHandler;", "setConfigHandler$OneID_release", "(Lcom/disney/id/android/ConfigHandler;)V", "Lcom/disney/id/android/SWID;", "swid", "Lcom/disney/id/android/SWID;", "getSwid$OneID_release", "()Lcom/disney/id/android/SWID;", "setSwid$OneID_release", "(Lcom/disney/id/android/SWID;)V", "Lcom/disney/id/android/tracker/Tracker;", "tracker", "Lcom/disney/id/android/tracker/Tracker;", "getTracker$OneID_release", "()Lcom/disney/id/android/tracker/Tracker;", "setTracker$OneID_release", "(Lcom/disney/id/android/tracker/Tracker;)V", "Lcom/disney/id/android/SCALPConfigHandler;", "scalpConfigHandler", "Lcom/disney/id/android/SCALPConfigHandler;", "getScalpConfigHandler$OneID_release", "()Lcom/disney/id/android/SCALPConfigHandler;", "setScalpConfigHandler$OneID_release", "(Lcom/disney/id/android/SCALPConfigHandler;)V", "Lorg/json/JSONObject;", "getMobileConfig$OneID_release", "setMobileConfig$OneID_release", "siteConfig", "getSiteConfig$OneID_release", "setSiteConfig$OneID_release", "previouslyUsedLanguageCode", "Ljava/lang/String;", "localizedStrings", "getLocalizedStrings$OneID_release", "setLocalizedStrings$OneID_release", "getAgeBand", "setAgeBand", "(Ljava/lang/String;)V", "assertedCountry", "getAssertedCountry", "setAssertedCountry", "getUiVersion", "setUiVersion", "Lcom/disney/id/android/OneIDSCALPController$SCALPListener;", "configCallback", "Lcom/disney/id/android/OneIDSCALPController$SCALPListener;", "Companion", "SCALPListener", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nOneIDSCALPController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OneIDSCALPController.kt\ncom/disney/id/android/OneIDSCALPController\n+ 2 Delegates.kt\nkotlin/properties/Delegates\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,589:1\n33#2,3:590\n1#3:593\n*S KotlinDebug\n*F\n+ 1 OneIDSCALPController.kt\ncom/disney/id/android/OneIDSCALPController\n*L\n35#1:590,3\n*E\n"})
public final class OneIDSCALPController implements SCALPController {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(OneIDSCALPController.class, "isLoaded", "isLoaded()Lcom/disney/id/android/SCALPController$SiteConfigDownloadStatus;", 0))};
    private static final String TAG = OneIDSCALPController.class.getSimpleName();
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

    public OneIDSCALPController() {
        Delegates delegates = Delegates.INSTANCE;
        final Object obj = null;
        this.isLoaded = new ObservableProperty<SCALPController.SiteConfigDownloadStatus>(obj) { // from class: com.disney.id.android.OneIDSCALPController$special$$inlined$observable$1
            @Override // kotlin.properties.ObservableProperty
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

    public void setLoaded(SCALPController.SiteConfigDownloadStatus siteConfigDownloadStatus) {
        this.isLoaded.setValue(this, $$delegatedProperties[0], siteConfigDownloadStatus);
    }

    public Function2<SCALPController.SiteConfigDownloadStatus, SCALPController.SiteConfigDownloadStatus, Unit> getOnLoadedChanged() {
        return this.onLoadedChanged;
    }

    public final ExposedStorage getOneIDStorage$OneID_release() {
        ExposedStorage exposedStorage = this.oneIDStorage;
        if (exposedStorage != null) {
            return exposedStorage;
        }
        Intrinsics.throwUninitializedPropertyAccessException("oneIDStorage");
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

    public final SCALPConfigHandler getScalpConfigHandler$OneID_release() {
        SCALPConfigHandler sCALPConfigHandler = this.scalpConfigHandler;
        if (sCALPConfigHandler != null) {
            return sCALPConfigHandler;
        }
        Intrinsics.throwUninitializedPropertyAccessException("scalpConfigHandler");
        return null;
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
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/id/android/OneIDSCALPController$SCALPListener;", "Lcom/disney/id/android/scalp/SiteConfigAndL10nProvider$Listener;", "Lcom/disney/id/android/OneIDSCALPController;", "controller", "Lcom/disney/id/android/tracker/TrackerEventKey;", "transactionEventKey", "Lcom/disney/id/android/SCALPController$LoadListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Lcom/disney/id/android/OneIDSCALPController;Lcom/disney/id/android/tracker/TrackerEventKey;Lcom/disney/id/android/SCALPController$LoadListener;)V", "Lorg/json/JSONObject;", ConfigurationDownloader.CONFIG_CACHE_NAME, "", "onConfigLoadSuccess", "(Lorg/json/JSONObject;)V", "", "error", "onConfigLoadFailure", "(Ljava/lang/String;)V", "Lcom/disney/id/android/OneIDSCALPController;", "getController", "()Lcom/disney/id/android/OneIDSCALPController;", "Lcom/disney/id/android/tracker/TrackerEventKey;", "getTransactionEventKey", "()Lcom/disney/id/android/tracker/TrackerEventKey;", "Lcom/disney/id/android/SCALPController$LoadListener;", "getListener", "()Lcom/disney/id/android/SCALPController$LoadListener;", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    static final class SCALPListener implements SiteConfigAndL10nProvider.Listener {
        private final OneIDSCALPController controller;
        private final SCALPController.LoadListener listener;
        private final TrackerEventKey transactionEventKey;

        public SCALPListener(OneIDSCALPController controller, TrackerEventKey transactionEventKey, SCALPController.LoadListener listener) {
            Intrinsics.checkNotNullParameter(controller, "controller");
            Intrinsics.checkNotNullParameter(transactionEventKey, "transactionEventKey");
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.controller = controller;
            this.transactionEventKey = transactionEventKey;
            this.listener = listener;
        }

        public final OneIDSCALPController getController() {
            return this.controller;
        }

        @Override // com.disney.id.android.scalp.SiteConfigAndL10nProvider.Listener
        public void onConfigLoadSuccess(JSONObject config) {
            Intrinsics.checkNotNullParameter(config, "config");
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
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new OneIDSCALPController$SCALPListener$onConfigLoadFailure$1(this, null), 3, null);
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
        String strComponent1 = pairBuildCacheKey.component1();
        getOneIDStorage$OneID_release().putLong(pairBuildCacheKey.component2(), new Date().getTime());
        ExposedStorage oneIDStorage$OneID_release = getOneIDStorage$OneID_release();
        String string2 = mobileConfig == null ? mobileConfig.toString() : JSONObjectInstrumentation.toString(mobileConfig);
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        oneIDStorage$OneID_release.putString(strComponent1, string2);
    }

    @Override // com.disney.id.android.SCALPController
    public String hasCachedMobileConfig(String ageBand, String uiVersion) {
        if (uiVersion == null || uiVersion.length() == 0) {
            uiVersion = "default";
        }
        if (getOneIDStorage$OneID_release().contains(buildCacheKey(uiVersion, ageBand).component1())) {
            return uiVersion;
        }
        return null;
    }

    @Override // com.disney.id.android.SCALPController
    public void loadFromCache(String version, String ageBand) {
        Intrinsics.checkNotNullParameter(version, "version");
        String string$default = ExposedStorage.DefaultImpls.getString$default(getOneIDStorage$OneID_release(), buildCacheKey(version, ageBand).component1(), null, 2, null);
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
        this.siteConfig = config.optJSONObject("siteConfig");
        getScalpConfigHandler$OneID_release().setDetectedCountry(getDetectedCountry());
        JSONObject jSONObjectOptJSONObject3 = config.optJSONObject("l10n");
        if (jSONObjectOptJSONObject3 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject(Constants.INSTRUMENTATION_PROVIDER_ATTRIBUTE)) != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("message")) != null) {
            setLocalizedStrings$OneID_release(jSONObjectOptJSONObject2);
        }
        getTracker$OneID_release().setLightboxVersion(getBundleVersion());
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass2(null), 3, null);
    }

    /* JADX INFO: renamed from: com.disney.id.android.OneIDSCALPController$populateController$2, reason: invalid class name */
    /* JADX INFO: compiled from: OneIDSCALPController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.OneIDSCALPController$populateController$2", f = "OneIDSCALPController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OneIDSCALPController.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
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
        return (jSONObject == null || (stringSafely = JSONExtensionsKt.getStringSafely(jSONObject, "useVersion")) == null) ? "v2" : stringSafely;
    }

    @Override // com.disney.id.android.SCALPController
    public String getBundlerURL() {
        String str = EnvironmentConfiguration.INSTANCE.configurationFor(getConfigHandler$OneID_release().get().getEnvironment()).getBundlerURL() + "/v2";
        JSONObject jSONObject = this.mobileConfig;
        String strOptString = jSONObject != null ? jSONObject.optString("bundlerURL", str) : null;
        return strOptString == null ? str : strOptString;
    }

    @Override // com.disney.id.android.SCALPController
    public String getMessage(String textId) {
        Intrinsics.checkNotNullParameter(textId, "textId");
        String strOptString = getLocalizedStrings$OneID_release().optString(textId, textId);
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        return strOptString;
    }

    public JSONObject getCompliance() {
        JSONObject jSONObject = this.siteConfig;
        if (jSONObject != null) {
            return jSONObject.optJSONObject("compliance");
        }
        return null;
    }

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

    public HashMap<AgeBand, JSONObject> getAgeBands() {
        JSONObject jSONObjectOptJSONObject;
        HashMap<AgeBand, JSONObject> map = new HashMap<>();
        JSONObject compliance = getCompliance();
        if (compliance != null && (jSONObjectOptJSONObject = compliance.optJSONObject("ageBands")) != null) {
            AgeBand ageBand = AgeBand.ADULT;
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(ageBand.getValue());
            if (jSONObjectOptJSONObject2 != null) {
                Intrinsics.checkNotNull(jSONObjectOptJSONObject2);
                map.put(ageBand, jSONObjectOptJSONObject2);
            }
            AgeBand ageBand2 = AgeBand.TEEN;
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject(ageBand2.getValue());
            if (jSONObjectOptJSONObject3 != null) {
                Intrinsics.checkNotNull(jSONObjectOptJSONObject3);
                map.put(ageBand2, jSONObjectOptJSONObject3);
            }
            AgeBand ageBand3 = AgeBand.CHILD;
            JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject.optJSONObject(ageBand3.getValue());
            if (jSONObjectOptJSONObject4 != null) {
                Intrinsics.checkNotNull(jSONObjectOptJSONObject4);
                map.put(ageBand3, jSONObjectOptJSONObject4);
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
        String str = String.format(Locale.US, "did_%s", Arrays.copyOf(new Object[]{languagePref}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        String strReplace$default = StringsKt.replace$default(str, '-', '_', false, 4, (Object) null);
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = strReplace$default.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        try {
            return context.getResources().openRawResource(context.getResources().getIdentifier(lowerCase, "raw", context.getPackageName()));
        } catch (Resources.NotFoundException e) {
            Logger logger$OneID_release = getLogger$OneID_release();
            String TAG2 = TAG;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            logger$OneID_release.e(TAG2, "Unable to find resource stream for language: " + languagePref, e);
            return null;
        } catch (Exception e2) {
            Logger logger$OneID_release2 = getLogger$OneID_release();
            String TAG3 = TAG;
            Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
            logger$OneID_release2.e(TAG3, "Error opening stream for language: " + languagePref, e2);
            return null;
        }
    }

    public final void loadL10NFromLocalFile$OneID_release(Context context, String languagePref) {
        JSONObject jSONObjectOptJSONObject;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(languagePref, "languagePref");
        InputStream inputStreamResourceStreamForLanguagePref$OneID_release = resourceStreamForLanguagePref$OneID_release(context, languagePref);
        if (inputStreamResourceStreamForLanguagePref$OneID_release == null) {
            inputStreamResourceStreamForLanguagePref$OneID_release = resourceStreamForLanguagePref$OneID_release(context, ConfigValueConstants.LANGUAGE_CODE_DEFAULT);
        }
        if (inputStreamResourceStreamForLanguagePref$OneID_release != null) {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamResourceStreamForLanguagePref$OneID_release, Charsets.UTF_8), 8192);
            try {
                String text = TextStreamsKt.readText(bufferedReader);
                CloseableKt.closeFinally(bufferedReader, null);
                if (text.length() > 0) {
                    try {
                        JSONObject jSONObjectOptJSONObject2 = new JSONObject(text).optJSONObject(Constants.INSTRUMENTATION_PROVIDER_ATTRIBUTE);
                        if (jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("message")) == null) {
                            return;
                        }
                        Intrinsics.checkNotNull(jSONObjectOptJSONObject);
                        setLocalizedStrings$OneID_release(jSONObjectOptJSONObject);
                    } catch (JSONException e) {
                        Logger logger$OneID_release = getLogger$OneID_release();
                        String TAG2 = TAG;
                        Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                        logger$OneID_release.e(TAG2, "Unable to serialize locally stored text file to JSON", e);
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

    @Override // com.disney.id.android.SCALPController
    public boolean isBiometricEnabled() {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObject = this.siteConfig;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("uiConfig")) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("touchId")) == null) {
            return false;
        }
        return jSONObjectOptJSONObject2.optBoolean("enabled");
    }

    @Override // com.disney.id.android.SCALPController
    public boolean isExpiredNotificationEnabled() {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        if (getOneIDStorage$OneID_release().getBoolean("notificationExpiredEnabled", false)) {
            return true;
        }
        JSONObject jSONObject = this.siteConfig;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("session")) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("expiredNotification")) == null) {
            return false;
        }
        return jSONObjectOptJSONObject2.optBoolean("enabled");
    }
}
