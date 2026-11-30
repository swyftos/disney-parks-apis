package com.disney.id.android.telemetry;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.os.Build;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.bridge.IdentityBridge;
import com.disney.id.android.core.configuration.IdentityConfig;
import com.disney.id.android.core.configuration.IdentityOptions;
import com.disney.id.android.core.deviceregistration.RegisteredDevice;
import com.disney.id.android.core.deviceregistration.RegisteredDeviceHolder;
import com.disney.id.android.core.scalp.SiteConfigHolder;
import com.disney.id.android.core.swid.SWID;
import com.disney.id.android.dependencyinjection.DIDagger;
import com.disney.id.android.dependencyinjection.DIModule;
import com.disney.id.android.error.TelemetryErrorCategory;
import com.disney.id.android.error.TelemetryErrorCode;
import com.disney.id.android.storage.LocalStorage;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.uxproxy.UXProxyConstants;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\b\u0001\u0018\u0000 S2\u00020\u0001:\u0001SB\u0007¢\u0006\u0004\b\u0002\u0010\u0003JL\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u0001012\u0006\u00109\u001a\u00020:2\b\u0010;\u001a\u0004\u0018\u0001012\b\u0010<\u001a\u0004\u0018\u0001012\b\u0010=\u001a\u0004\u0018\u0001012\b\u0010>\u001a\u0004\u0018\u0001012\b\u0010?\u001a\u0004\u0018\u00010@H\u0002J\b\u0010A\u001a\u000201H\u0002JT\u0010B\u001a\u00020C2\b\u00108\u001a\u0004\u0018\u0001012\u0006\u00109\u001a\u00020:2\b\u0010;\u001a\u0004\u0018\u0001012\b\u0010<\u001a\u0004\u0018\u00010D2\b\u0010=\u001a\u0004\u0018\u00010E2\u0006\u0010F\u001a\u00020G2\b\u0010>\u001a\u0004\u0018\u0001012\b\u0010?\u001a\u0004\u0018\u00010@H\u0016JB\u0010H\u001a\u00020I2\u0006\u0010J\u001a\u00020C2\b\u0010<\u001a\u0004\u0018\u00010D2\b\u0010=\u001a\u0004\u0018\u00010E2\b\u0010;\u001a\u0004\u0018\u0001012\b\u0010K\u001a\u0004\u0018\u0001012\b\u0010>\u001a\u0004\u0018\u000101H\u0016J\u0018\u0010L\u001a\u00020I2\u0006\u0010M\u001a\u0002012\u0006\u0010N\u001a\u00020OH\u0016J@\u0010P\u001a\u00020I2\u0006\u0010J\u001a\u00020C2\b\u0010<\u001a\u0004\u0018\u00010D2\b\u0010=\u001a\u0004\u0018\u00010E2\b\u0010;\u001a\u0004\u0018\u0001012\u0006\u0010Q\u001a\u00020G2\b\u0010K\u001a\u0004\u0018\u000101H\u0016J\b\u0010R\u001a\u00020IH\u0016R$\u0010\u0004\u001a\u00020\u00058\u0000@\u0000X\u0081.¢\u0006\u0014\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u000b\u001a\u00020\f8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0011\u001a\u00020\u00128\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0017\u001a\u00020\u00188\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001e\u0010\u001d\u001a\u00020\u001e8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001e\u0010#\u001a\u00020$8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001e\u0010)\u001a\u00020*8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R(\u0010/\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010100j\n\u0012\u0006\u0012\u0004\u0018\u000101`28VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u00104R\u000e\u00105\u001a\u000201X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006T"}, d2 = {"Lcom/disney/id/android/telemetry/IdentityTelemetry;", "Lcom/disney/id/android/telemetry/Telemetry;", "<init>", "()V", "unsecureStorage", "Lcom/disney/id/android/storage/LocalStorage;", "getUnsecureStorage$IdentitySDK_release$annotations", "getUnsecureStorage$IdentitySDK_release", "()Lcom/disney/id/android/storage/LocalStorage;", "setUnsecureStorage$IdentitySDK_release", "(Lcom/disney/id/android/storage/LocalStorage;)V", "registeredDeviceHolder", "Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;", "getRegisteredDeviceHolder$IdentitySDK_release", "()Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;", "setRegisteredDeviceHolder$IdentitySDK_release", "(Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;)V", "swid", "Lcom/disney/id/android/core/swid/SWID;", "getSwid$IdentitySDK_release", "()Lcom/disney/id/android/core/swid/SWID;", "setSwid$IdentitySDK_release", "(Lcom/disney/id/android/core/swid/SWID;)V", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Landroid/content/Context;", "getContext$IdentitySDK_release", "()Landroid/content/Context;", "setContext$IdentitySDK_release", "(Landroid/content/Context;)V", "eventQueue", "Lcom/disney/id/android/telemetry/EventQueue;", "getEventQueue$IdentitySDK_release", "()Lcom/disney/id/android/telemetry/EventQueue;", "setEventQueue$IdentitySDK_release", "(Lcom/disney/id/android/telemetry/EventQueue;)V", "identityConfig", "Lcom/disney/id/android/core/configuration/IdentityConfig;", "getIdentityConfig$IdentitySDK_release", "()Lcom/disney/id/android/core/configuration/IdentityConfig;", "setIdentityConfig$IdentitySDK_release", "(Lcom/disney/id/android/core/configuration/IdentityConfig;)V", "siteConfigHolder", "Lcom/disney/id/android/core/scalp/SiteConfigHolder;", "getSiteConfigHolder$IdentitySDK_release", "()Lcom/disney/id/android/core/scalp/SiteConfigHolder;", "setSiteConfigHolder$IdentitySDK_release", "(Lcom/disney/id/android/core/scalp/SiteConfigHolder;)V", "sdkInstallId", "Ljava/util/concurrent/atomic/AtomicReference;", C4Constants.LogDomain.DEFAULT, "Landroidx/lifecycle/AtomicReference;", "getSdkInstallId", "()Ljava/util/concurrent/atomic/AtomicReference;", "mobileLaunchID", "createEvent", "Lcom/disney/id/android/telemetry/TelemetryEvent;", IdentityBridge.CONVERSATION_ID, "action", "Lcom/disney/id/android/telemetry/EventAction;", OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO, "errorCategory", "errorCodes", "tags", "identityOptions", "Lcom/disney/id/android/core/configuration/IdentityOptions;", "getConnectivityType", "startEvent", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "Lcom/disney/id/android/error/TelemetryErrorCategory;", "Lcom/disney/id/android/error/TelemetryErrorCode;", "finishImmediately", C4Constants.LogDomain.DEFAULT, "appendCodes", C4Constants.LogDomain.DEFAULT, "telemetryEventKey", "scope", "recordHttpStatus", "transactionId", "httpStatus", C4Constants.LogDomain.DEFAULT, "finishEvent", "disableThrottling", "close", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nIdentityTelemetry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IdentityTelemetry.kt\ncom/disney/id/android/telemetry/IdentityTelemetry\n+ 2 LocalStorage.kt\ncom/disney/id/android/storage/LocalStorageKt\n*L\n1#1,245:1\n111#2:246\n*S KotlinDebug\n*F\n+ 1 IdentityTelemetry.kt\ncom/disney/id/android/telemetry/IdentityTelemetry\n*L\n109#1:246\n*E\n"})
public final class IdentityTelemetry implements Telemetry {

    @NotNull
    public static final String BROWSER_AGENT_KEY = "com.identity.browseragent";

    @NotNull
    public static final String INSTALL_ID_KEY = "sdk_install_id_key";

    @NotNull
    private static final String TAG = "IdentityTelemetry";

    @Inject
    public Context context;

    @Inject
    public EventQueue eventQueue;

    @Inject
    public IdentityConfig identityConfig;

    @NotNull
    private final String mobileLaunchID;

    @Inject
    public RegisteredDeviceHolder registeredDeviceHolder;

    @Inject
    public SiteConfigHolder siteConfigHolder;

    @Inject
    public SWID swid;

    @Inject
    public LocalStorage unsecureStorage;
    public static final int $stable = 8;

    public IdentityTelemetry() {
        DIDagger.INSTANCE.getComponent$IdentitySDK_release().inject(this);
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.mobileLaunchID = string;
    }

    private final TelemetryEvent createEvent(String conversationId, EventAction action, String info, String errorCategory, String errorCodes, String tags, IdentityOptions identityOptions) {
        String string;
        String str;
        String str2 = getSwid$IdentitySDK_release().get();
        String strName = action.getThrottle().name();
        String strValueOf = String.valueOf(new Date().getTime());
        String connectivityType = getConnectivityType();
        String str3 = Build.MANUFACTURER + " " + Build.MODEL;
        String str4 = "android " + Build.VERSION.RELEASE;
        Locale locale = Locale.ROOT;
        String lowerCase = str4.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String lowerCase2 = "android 5.5.7".toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        String lowerCase3 = getIdentityConfig$IdentitySDK_release().getClientId().toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
        String language = getIdentityConfig$IdentitySDK_release().getLanguage();
        String string2 = StringsKt.startsWith$default(action.getActionName(), "service", false, 2, (Object) null) ? UUID.randomUUID().toString() : null;
        String detectedCountry = getSiteConfigHolder$IdentitySDK_release().getDetectedCountry();
        RegisteredDevice registeredDevice = getRegisteredDeviceHolder$IdentitySDK_release().get();
        String deviceId = registeredDevice != null ? registeredDevice.getDeviceId() : null;
        String strGenerateReportingValueString$IdentitySDK_release = identityOptions != null ? identityOptions.generateReportingValueString$IdentitySDK_release() : null;
        String str5 = (String) getUnsecureStorage$IdentitySDK_release().getOptional(BROWSER_AGENT_KEY, null, String.class, null);
        String actionName = action.getActionName();
        String string3 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
        if (conversationId == null) {
            string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        } else {
            string = conversationId;
        }
        String str6 = this.mobileLaunchID;
        String str7 = getSdkInstallId().get();
        if (str7 != null) {
            String lowerCase4 = str7.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
            str = lowerCase4;
        } else {
            str = null;
        }
        return new TelemetryEvent(actionName, str5, string3, lowerCase3, connectivityType, string, detectedCountry, deviceId, errorCategory, errorCodes, strValueOf, strValueOf, info, str3, str6, lowerCase, "0", str, lowerCase2, str2, strName, strValueOf, string2, false, strGenerateReportingValueString$IdentitySDK_release, identityOptions != null ? identityOptions.getReportingContext$IdentitySDK_release() : null, identityOptions != null ? identityOptions.getReportingSource$IdentitySDK_release() : null, null, tags, language, null, 1216348160, null);
    }

    private final String getConnectivityType() {
        Object systemService = getContext$IdentitySDK_release().getSystemService("connectivity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
        if (networkCapabilities == null) {
            return "network (disconnected)";
        }
        if (networkCapabilities.hasTransport(1)) {
            return "wifi";
        }
        if (networkCapabilities.hasTransport(0)) {
            return "cellular";
        }
        if (networkCapabilities.hasTransport(3)) {
            return "ethernet";
        }
        return networkCapabilities.hasTransport(4) ? "vpn" : UXProxyConstants.Telemetry.UNKNOWN_VALUE;
    }

    @Named(DIModule.UNSECURE_STORAGE)
    public static /* synthetic */ void getUnsecureStorage$IdentitySDK_release$annotations() {
    }

    @Override // com.disney.id.android.telemetry.Telemetry
    public void appendCodes(@NotNull TelemetryEventKey telemetryEventKey, @Nullable TelemetryErrorCategory errorCategory, @Nullable TelemetryErrorCode errorCodes, @Nullable String info, @Nullable String scope, @Nullable String tags) {
        Intrinsics.checkNotNullParameter(telemetryEventKey, "telemetryEventKey");
        getEventQueue$IdentitySDK_release().appendEventCodes(telemetryEventKey, errorCategory, errorCodes, info, scope, tags);
    }

    @Override // com.disney.id.android.telemetry.Telemetry
    public void close() {
        getEventQueue$IdentitySDK_release().close();
    }

    @Override // com.disney.id.android.telemetry.Telemetry
    public void finishEvent(@NotNull TelemetryEventKey telemetryEventKey, @Nullable TelemetryErrorCategory errorCategory, @Nullable TelemetryErrorCode errorCodes, @Nullable String info, boolean disableThrottling, @Nullable String scope) {
        Intrinsics.checkNotNullParameter(telemetryEventKey, "telemetryEventKey");
        EventQueue.finishEvent$default(getEventQueue$IdentitySDK_release(), telemetryEventKey, errorCategory, errorCodes, info, disableThrottling, scope, 0L, 64, null);
    }

    @NotNull
    public final Context getContext$IdentitySDK_release() {
        Context context = this.context;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException(OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        return null;
    }

    @NotNull
    public final EventQueue getEventQueue$IdentitySDK_release() {
        EventQueue eventQueue = this.eventQueue;
        if (eventQueue != null) {
            return eventQueue;
        }
        Intrinsics.throwUninitializedPropertyAccessException("eventQueue");
        return null;
    }

    @NotNull
    public final IdentityConfig getIdentityConfig$IdentitySDK_release() {
        IdentityConfig identityConfig = this.identityConfig;
        if (identityConfig != null) {
            return identityConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("identityConfig");
        return null;
    }

    @NotNull
    public final RegisteredDeviceHolder getRegisteredDeviceHolder$IdentitySDK_release() {
        RegisteredDeviceHolder registeredDeviceHolder = this.registeredDeviceHolder;
        if (registeredDeviceHolder != null) {
            return registeredDeviceHolder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("registeredDeviceHolder");
        return null;
    }

    @Override // com.disney.id.android.telemetry.Telemetry
    @NotNull
    public AtomicReference<String> getSdkInstallId() {
        return getEventQueue$IdentitySDK_release().getSdkInstallId();
    }

    @NotNull
    public final SiteConfigHolder getSiteConfigHolder$IdentitySDK_release() {
        SiteConfigHolder siteConfigHolder = this.siteConfigHolder;
        if (siteConfigHolder != null) {
            return siteConfigHolder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("siteConfigHolder");
        return null;
    }

    @NotNull
    public final SWID getSwid$IdentitySDK_release() {
        SWID swid = this.swid;
        if (swid != null) {
            return swid;
        }
        Intrinsics.throwUninitializedPropertyAccessException("swid");
        return null;
    }

    @NotNull
    public final LocalStorage getUnsecureStorage$IdentitySDK_release() {
        LocalStorage localStorage = this.unsecureStorage;
        if (localStorage != null) {
            return localStorage;
        }
        Intrinsics.throwUninitializedPropertyAccessException("unsecureStorage");
        return null;
    }

    @Override // com.disney.id.android.telemetry.Telemetry
    public void recordHttpStatus(@NotNull String transactionId, int httpStatus) {
        Intrinsics.checkNotNullParameter(transactionId, "transactionId");
        getEventQueue$IdentitySDK_release().recordHttpStatus(transactionId, httpStatus);
    }

    public final void setContext$IdentitySDK_release(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.context = context;
    }

    public final void setEventQueue$IdentitySDK_release(@NotNull EventQueue eventQueue) {
        Intrinsics.checkNotNullParameter(eventQueue, "<set-?>");
        this.eventQueue = eventQueue;
    }

    public final void setIdentityConfig$IdentitySDK_release(@NotNull IdentityConfig identityConfig) {
        Intrinsics.checkNotNullParameter(identityConfig, "<set-?>");
        this.identityConfig = identityConfig;
    }

    public final void setRegisteredDeviceHolder$IdentitySDK_release(@NotNull RegisteredDeviceHolder registeredDeviceHolder) {
        Intrinsics.checkNotNullParameter(registeredDeviceHolder, "<set-?>");
        this.registeredDeviceHolder = registeredDeviceHolder;
    }

    public final void setSiteConfigHolder$IdentitySDK_release(@NotNull SiteConfigHolder siteConfigHolder) {
        Intrinsics.checkNotNullParameter(siteConfigHolder, "<set-?>");
        this.siteConfigHolder = siteConfigHolder;
    }

    public final void setSwid$IdentitySDK_release(@NotNull SWID swid) {
        Intrinsics.checkNotNullParameter(swid, "<set-?>");
        this.swid = swid;
    }

    public final void setUnsecureStorage$IdentitySDK_release(@NotNull LocalStorage localStorage) {
        Intrinsics.checkNotNullParameter(localStorage, "<set-?>");
        this.unsecureStorage = localStorage;
    }

    @Override // com.disney.id.android.telemetry.Telemetry
    @NotNull
    public TelemetryEventKey startEvent(@Nullable String conversationId, @NotNull EventAction action, @Nullable String info, @Nullable TelemetryErrorCategory errorCategory, @Nullable TelemetryErrorCode errorCodes, boolean finishImmediately, @Nullable String tags, @Nullable IdentityOptions identityOptions) {
        Intrinsics.checkNotNullParameter(action, "action");
        TelemetryEvent telemetryEventCreateEvent = createEvent(conversationId, action, info, errorCategory != null ? errorCategory.getDescription() : null, errorCodes != null ? errorCodes.getDescription() : null, tags, identityOptions);
        EventQueue.startEvent$default(getEventQueue$IdentitySDK_release(), telemetryEventCreateEvent, finishImmediately, 0L, 4, null);
        return new TelemetryEventKey(telemetryEventCreateEvent.getEventId(), telemetryEventCreateEvent.getConversationId(), telemetryEventCreateEvent.getTransactionId(), action);
    }
}
