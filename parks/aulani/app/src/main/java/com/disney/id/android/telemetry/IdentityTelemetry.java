package com.disney.id.android.telemetry;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.os.Build;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.assaabloy.mobilekeys.api.EndpointInfo;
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
import com.disney.wdpro.analytics.GuestFacingErrorEvent;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: IdentityTelemetry.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000 M2\u00020\u0001:\u0001MB\u0007¢\u0006\u0004\b\u0002\u0010\u0003JB\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u0001012\u0006\u00109\u001a\u00020:2\b\u0010;\u001a\u0004\u0018\u0001012\b\u0010<\u001a\u0004\u0018\u0001012\b\u0010=\u001a\u0004\u0018\u0001012\b\u0010>\u001a\u0004\u0018\u00010?H\u0002J\b\u0010@\u001a\u000201H\u0002JJ\u0010A\u001a\u00020B2\b\u00108\u001a\u0004\u0018\u0001012\u0006\u00109\u001a\u00020:2\b\u0010;\u001a\u0004\u0018\u0001012\b\u0010<\u001a\u0004\u0018\u00010C2\b\u0010=\u001a\u0004\u0018\u00010D2\u0006\u0010E\u001a\u00020F2\b\u0010>\u001a\u0004\u0018\u00010?H\u0016J.\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020B2\b\u0010<\u001a\u0004\u0018\u00010C2\b\u0010=\u001a\u0004\u0018\u00010D2\b\u0010;\u001a\u0004\u0018\u000101H\u0016J6\u0010J\u001a\u00020H2\u0006\u0010I\u001a\u00020B2\b\u0010<\u001a\u0004\u0018\u00010C2\b\u0010=\u001a\u0004\u0018\u00010D2\b\u0010;\u001a\u0004\u0018\u0001012\u0006\u0010K\u001a\u00020FH\u0016J\b\u0010L\u001a\u00020HH\u0016R$\u0010\u0004\u001a\u00020\u00058\u0000@\u0000X\u0081.¢\u0006\u0014\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u000b\u001a\u00020\f8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0011\u001a\u00020\u00128\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0017\u001a\u00020\u00188\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001e\u0010\u001d\u001a\u00020\u001e8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001e\u0010#\u001a\u00020$8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001e\u0010)\u001a\u00020*8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R(\u0010/\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010100j\n\u0012\u0006\u0012\u0004\u0018\u000101`28VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u00104R\u000e\u00105\u001a\u000201X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006N"}, d2 = {"Lcom/disney/id/android/telemetry/IdentityTelemetry;", "Lcom/disney/id/android/telemetry/Telemetry;", "<init>", "()V", "unsecureStorage", "Lcom/disney/id/android/storage/LocalStorage;", "getUnsecureStorage$IdentitySDK_release$annotations", "getUnsecureStorage$IdentitySDK_release", "()Lcom/disney/id/android/storage/LocalStorage;", "setUnsecureStorage$IdentitySDK_release", "(Lcom/disney/id/android/storage/LocalStorage;)V", "registeredDeviceHolder", "Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;", "getRegisteredDeviceHolder$IdentitySDK_release", "()Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;", "setRegisteredDeviceHolder$IdentitySDK_release", "(Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;)V", "swid", "Lcom/disney/id/android/core/swid/SWID;", "getSwid$IdentitySDK_release", "()Lcom/disney/id/android/core/swid/SWID;", "setSwid$IdentitySDK_release", "(Lcom/disney/id/android/core/swid/SWID;)V", "context", "Landroid/content/Context;", "getContext$IdentitySDK_release", "()Landroid/content/Context;", "setContext$IdentitySDK_release", "(Landroid/content/Context;)V", "eventQueue", "Lcom/disney/id/android/telemetry/EventQueue;", "getEventQueue$IdentitySDK_release", "()Lcom/disney/id/android/telemetry/EventQueue;", "setEventQueue$IdentitySDK_release", "(Lcom/disney/id/android/telemetry/EventQueue;)V", "identityConfig", "Lcom/disney/id/android/core/configuration/IdentityConfig;", "getIdentityConfig$IdentitySDK_release", "()Lcom/disney/id/android/core/configuration/IdentityConfig;", "setIdentityConfig$IdentitySDK_release", "(Lcom/disney/id/android/core/configuration/IdentityConfig;)V", "siteConfigHolder", "Lcom/disney/id/android/core/scalp/SiteConfigHolder;", "getSiteConfigHolder$IdentitySDK_release", "()Lcom/disney/id/android/core/scalp/SiteConfigHolder;", "setSiteConfigHolder$IdentitySDK_release", "(Lcom/disney/id/android/core/scalp/SiteConfigHolder;)V", "sdkInstallId", "Ljava/util/concurrent/atomic/AtomicReference;", "", "Landroidx/lifecycle/AtomicReference;", "getSdkInstallId", "()Ljava/util/concurrent/atomic/AtomicReference;", "mobileLaunchID", "createEvent", "Lcom/disney/id/android/telemetry/TelemetryEvent;", "conversationId", "action", "Lcom/disney/id/android/telemetry/EventAction;", OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO, GuestFacingErrorEvent.ATTRIBUTE_ERROR_CATEGORY_KEY, "errorCodes", "identityOptions", "Lcom/disney/id/android/core/configuration/IdentityOptions;", "getConnectivityType", "startEvent", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "Lcom/disney/id/android/error/TelemetryErrorCategory;", "Lcom/disney/id/android/error/TelemetryErrorCode;", "finishImmediately", "", "appendCodes", "", "telemetryEventKey", "finishEvent", "disableThrottling", "close", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class IdentityTelemetry implements Telemetry {
    public static final String BROWSER_AGENT_KEY = "com.identity.browseragent";
    public static final String INSTALL_ID_KEY = "sdk_install_id_key";
    private static final String TAG = "IdentityTelemetry";

    @Inject
    public Context context;

    @Inject
    public EventQueue eventQueue;

    @Inject
    public IdentityConfig identityConfig;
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

    @Named(DIModule.UNSECURE_STORAGE)
    public static /* synthetic */ void getUnsecureStorage$IdentitySDK_release$annotations() {
    }

    public IdentityTelemetry() {
        DIDagger.INSTANCE.getComponent$IdentitySDK_release().inject(this);
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.mobileLaunchID = string;
    }

    public final LocalStorage getUnsecureStorage$IdentitySDK_release() {
        LocalStorage localStorage = this.unsecureStorage;
        if (localStorage != null) {
            return localStorage;
        }
        Intrinsics.throwUninitializedPropertyAccessException("unsecureStorage");
        return null;
    }

    public final void setUnsecureStorage$IdentitySDK_release(LocalStorage localStorage) {
        Intrinsics.checkNotNullParameter(localStorage, "<set-?>");
        this.unsecureStorage = localStorage;
    }

    public final RegisteredDeviceHolder getRegisteredDeviceHolder$IdentitySDK_release() {
        RegisteredDeviceHolder registeredDeviceHolder = this.registeredDeviceHolder;
        if (registeredDeviceHolder != null) {
            return registeredDeviceHolder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("registeredDeviceHolder");
        return null;
    }

    public final void setRegisteredDeviceHolder$IdentitySDK_release(RegisteredDeviceHolder registeredDeviceHolder) {
        Intrinsics.checkNotNullParameter(registeredDeviceHolder, "<set-?>");
        this.registeredDeviceHolder = registeredDeviceHolder;
    }

    public final SWID getSwid$IdentitySDK_release() {
        SWID swid = this.swid;
        if (swid != null) {
            return swid;
        }
        Intrinsics.throwUninitializedPropertyAccessException("swid");
        return null;
    }

    public final void setSwid$IdentitySDK_release(SWID swid) {
        Intrinsics.checkNotNullParameter(swid, "<set-?>");
        this.swid = swid;
    }

    public final Context getContext$IdentitySDK_release() {
        Context context = this.context;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("context");
        return null;
    }

    public final void setContext$IdentitySDK_release(Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.context = context;
    }

    public final EventQueue getEventQueue$IdentitySDK_release() {
        EventQueue eventQueue = this.eventQueue;
        if (eventQueue != null) {
            return eventQueue;
        }
        Intrinsics.throwUninitializedPropertyAccessException("eventQueue");
        return null;
    }

    public final void setEventQueue$IdentitySDK_release(EventQueue eventQueue) {
        Intrinsics.checkNotNullParameter(eventQueue, "<set-?>");
        this.eventQueue = eventQueue;
    }

    public final IdentityConfig getIdentityConfig$IdentitySDK_release() {
        IdentityConfig identityConfig = this.identityConfig;
        if (identityConfig != null) {
            return identityConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("identityConfig");
        return null;
    }

    public final void setIdentityConfig$IdentitySDK_release(IdentityConfig identityConfig) {
        Intrinsics.checkNotNullParameter(identityConfig, "<set-?>");
        this.identityConfig = identityConfig;
    }

    public final SiteConfigHolder getSiteConfigHolder$IdentitySDK_release() {
        SiteConfigHolder siteConfigHolder = this.siteConfigHolder;
        if (siteConfigHolder != null) {
            return siteConfigHolder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("siteConfigHolder");
        return null;
    }

    public final void setSiteConfigHolder$IdentitySDK_release(SiteConfigHolder siteConfigHolder) {
        Intrinsics.checkNotNullParameter(siteConfigHolder, "<set-?>");
        this.siteConfigHolder = siteConfigHolder;
    }

    @Override // com.disney.id.android.telemetry.Telemetry
    public AtomicReference<String> getSdkInstallId() {
        return getEventQueue$IdentitySDK_release().getSdkInstallId();
    }

    private final TelemetryEvent createEvent(String conversationId, EventAction action, String info, String errorCategory, String errorCodes, IdentityOptions identityOptions) {
        String str;
        String str2 = getSwid$IdentitySDK_release().get();
        boolean z = !StringsKt.startsWith$default(str2, '{', false, 2, (Object) null);
        String strName = action.getThrottle().name();
        String strValueOf = String.valueOf(new Date().getTime());
        String connectivityType = getConnectivityType();
        String str3 = Build.MANUFACTURER + " " + Build.MODEL;
        String str4 = "Android " + Build.VERSION.RELEASE;
        String env = getIdentityConfig$IdentitySDK_release().getEnvironment().getEnv();
        Locale locale = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
        String upperCase = env.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str5 = String.format("%s-%s", Arrays.copyOf(new Object[]{getIdentityConfig$IdentitySDK_release().getClientId(), upperCase}, 2));
        Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
        String string = StringsKt.startsWith$default(action.getActionName(), "service", false, 2, (Object) null) ? UUID.randomUUID().toString() : null;
        String detectedCountry = getSiteConfigHolder$IdentitySDK_release().getDetectedCountry();
        RegisteredDevice registeredDevice = getRegisteredDeviceHolder$IdentitySDK_release().get();
        String deviceId = registeredDevice != null ? registeredDevice.getDeviceId() : null;
        String strGenerateReportingValueString = identityOptions != null ? identityOptions.generateReportingValueString() : null;
        String str6 = (String) getUnsecureStorage$IdentitySDK_release().getOptional(BROWSER_AGENT_KEY, null, String.class, null);
        String reportingSource = null;
        String actionName = action.getActionName();
        String string2 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        if (conversationId == null) {
            String string3 = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
            str = string3;
        } else {
            str = conversationId;
        }
        String str7 = this.mobileLaunchID;
        String str8 = getSdkInstallId().get();
        String reportingContext = identityOptions != null ? identityOptions.getReportingContext() : null;
        if (identityOptions != null) {
            reportingSource = identityOptions.getReportingSource();
        }
        return new TelemetryEvent(actionName, z, str6, string2, str5, connectivityType, str, detectedCountry, deviceId, errorCategory, errorCodes, strValueOf, strValueOf, info, str3, str7, str4, EndpointInfo.UNPERSONALIZED_ENDPOINT_ID, str8, "Android 5.0.1", str2, strName, strValueOf, string, false, strGenerateReportingValueString, reportingContext, reportingSource, 16777216, null);
    }

    private final String getConnectivityType() {
        Object systemService = getContext$IdentitySDK_release().getSystemService("connectivity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
        if (networkCapabilities != null) {
            if (networkCapabilities.hasTransport(1)) {
                return "wifi";
            }
            if (networkCapabilities.hasTransport(0)) {
                return "cellular";
            }
            if (networkCapabilities.hasTransport(3)) {
                return "ethernet";
            }
            return networkCapabilities.hasTransport(4) ? "vpn" : AnalyticsConstants.ANALYTICS_REQUEST_PRIVACY_MODE_UNKNOWN;
        }
        return "network (disconnected)";
    }

    @Override // com.disney.id.android.telemetry.Telemetry
    public TelemetryEventKey startEvent(String conversationId, EventAction action, String info, TelemetryErrorCategory errorCategory, TelemetryErrorCode errorCodes, boolean finishImmediately, IdentityOptions identityOptions) {
        Intrinsics.checkNotNullParameter(action, "action");
        TelemetryEvent telemetryEventCreateEvent = createEvent(conversationId, action, info, errorCategory != null ? errorCategory.getDescription() : null, errorCodes != null ? errorCodes.getDescription() : null, identityOptions);
        EventQueue.startEvent$default(getEventQueue$IdentitySDK_release(), telemetryEventCreateEvent, finishImmediately, 0L, 4, null);
        return new TelemetryEventKey(telemetryEventCreateEvent.getEventId(), telemetryEventCreateEvent.getConversationId(), telemetryEventCreateEvent.getTransactionId(), action);
    }

    @Override // com.disney.id.android.telemetry.Telemetry
    public void appendCodes(TelemetryEventKey telemetryEventKey, TelemetryErrorCategory errorCategory, TelemetryErrorCode errorCodes, String info) {
        Intrinsics.checkNotNullParameter(telemetryEventKey, "telemetryEventKey");
        getEventQueue$IdentitySDK_release().appendEventCodes(telemetryEventKey, errorCategory, errorCodes, info);
    }

    @Override // com.disney.id.android.telemetry.Telemetry
    public void finishEvent(TelemetryEventKey telemetryEventKey, TelemetryErrorCategory errorCategory, TelemetryErrorCode errorCodes, String info, boolean disableThrottling) {
        Intrinsics.checkNotNullParameter(telemetryEventKey, "telemetryEventKey");
        EventQueue.finishEvent$default(getEventQueue$IdentitySDK_release(), telemetryEventKey, errorCategory, errorCodes, info, disableThrottling, 0L, 32, null);
    }

    @Override // com.disney.id.android.telemetry.Telemetry
    public void close() {
        getEventQueue$IdentitySDK_release().close();
    }
}
