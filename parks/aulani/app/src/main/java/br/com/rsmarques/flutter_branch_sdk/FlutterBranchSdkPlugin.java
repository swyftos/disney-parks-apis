package br.com.rsmarques.flutter_branch_sdk;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import io.branch.indexing.BranchUniversalObject;
import io.branch.interfaces.IBranchLoggingCallbacks;
import io.branch.referral.Branch;
import io.branch.referral.BranchError;
import io.branch.referral.BranchLogger;
import io.branch.referral.Defines;
import io.branch.referral.QRCode.BranchQRCode;
import io.branch.referral.ServerRequestGetLATD;
import io.branch.referral.util.BranchEvent;
import io.branch.referral.util.LinkProperties;
import io.branch.referral.validators.IntegrationValidator;
import io.flutter.embedding.android.FlutterFragmentActivity;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.PluginRegistry;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
public class FlutterBranchSdkPlugin implements FlutterPlugin, MethodChannel.MethodCallHandler, EventChannel.StreamHandler, PluginRegistry.NewIntentListener, ActivityAware, Application.ActivityLifecycleCallbacks {
    private static final String DEBUG_NAME = "FlutterBranchSDK";
    private static final String EVENT_CHANNEL = "flutter_branch_sdk/event";
    private static final String LOG_CHANNEL = "flutter_branch_sdk/logStream";
    private static final String MESSAGE_CHANNEL = "flutter_branch_sdk/message";
    public static BranchJsonConfig branchJsonConfig;
    private static BranchLogger.BranchLogLevel currentLogLevel = BranchLogger.BranchLogLevel.VERBOSE;
    private static LogStreamHandler logStreamHandler;
    private Activity activity;
    private ActivityPluginBinding activityPluginBinding;
    private Context context;
    private MethodChannel methodChannel = null;
    private EventChannel eventChannel = null;
    private EventChannel logEventChannel = null;
    private final FlutterBranchSdkHelper branchSdkHelper = new FlutterBranchSdkHelper();
    private final JSONObject requestMetadata = new JSONObject();
    private final JSONObject facebookParameters = new JSONObject();
    private final JSONObject snapParameters = new JSONObject();
    private final ArrayList<String> preInstallParameters = new ArrayList<>();
    private final ArrayList<String> campaingParameters = new ArrayList<>();
    private Integer installReferrerTimeout = 0;
    private EventChannel.EventSink eventSink = null;
    private EventChannel.EventSink logEventSink = null;
    private Map<String, Object> sessionParams = null;
    private BranchError initialError = null;
    private final Branch.BranchReferralInitListener branchReferralInitListener = new Branch.BranchReferralInitListener() { // from class: br.com.rsmarques.flutter_branch_sdk.FlutterBranchSdkPlugin$$ExternalSyntheticLambda16
        public final void onInitFinished(JSONObject jSONObject, BranchError branchError) {
            this.f$0.lambda$new$0(jSONObject, branchError);
        }
    };
    private boolean isInitialized = false;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(JSONObject jSONObject, BranchError branchError) {
        LogUtils.debug(DEBUG_NAME, "triggered onInitFinished");
        if (branchError == null) {
            LogUtils.debug(DEBUG_NAME, "BranchReferralInitListener - params: " + Objects.requireNonNull(jSONObject));
            try {
                Map<String, Object> mapParamsToMap = this.branchSdkHelper.paramsToMap(jSONObject);
                this.sessionParams = mapParamsToMap;
                EventChannel.EventSink eventSink = this.eventSink;
                if (eventSink != null) {
                    eventSink.success(mapParamsToMap);
                    this.sessionParams = null;
                    return;
                }
                return;
            } catch (JSONException e) {
                LogUtils.debug(DEBUG_NAME, "BranchReferralInitListener - error to Map: " + e.getLocalizedMessage());
                return;
            }
        }
        if (branchError.getErrorCode() == -118) {
            LogUtils.debug(DEBUG_NAME, "BranchReferralInitListener : " + branchError.getMessage());
            try {
                Map<String, Object> mapParamsToMap2 = this.branchSdkHelper.paramsToMap(Branch.getInstance().getLatestReferringParams());
                this.sessionParams = mapParamsToMap2;
                EventChannel.EventSink eventSink2 = this.eventSink;
                if (eventSink2 != null) {
                    eventSink2.success(mapParamsToMap2);
                    this.sessionParams = null;
                    return;
                }
                return;
            } catch (JSONException e2) {
                LogUtils.debug(DEBUG_NAME, "BranchReferralInitListener - error to Map: " + e2.getLocalizedMessage());
                return;
            }
        }
        LogUtils.debug(DEBUG_NAME, "BranchReferralInitListener - error: " + branchError);
        EventChannel.EventSink eventSink3 = this.eventSink;
        if (eventSink3 != null) {
            eventSink3.error(String.valueOf(branchError.getErrorCode()), branchError.getMessage(), (Object) null);
            this.initialError = null;
        } else {
            this.initialError = branchError;
        }
    }

    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        LogUtils.debug(DEBUG_NAME, "triggered onAttachedToEngine");
        setupChannels(flutterPluginBinding.getBinaryMessenger(), flutterPluginBinding.getApplicationContext());
        branchJsonConfig = BranchJsonConfig.loadFromFile(this.context, flutterPluginBinding);
    }

    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        LogUtils.debug(DEBUG_NAME, "triggered onDetachedFromEngine");
        teardownChannels();
    }

    private void setupChannels(BinaryMessenger binaryMessenger, Context context) {
        LogUtils.debug(DEBUG_NAME, "triggered setupChannels");
        this.context = context;
        this.methodChannel = new MethodChannel(binaryMessenger, MESSAGE_CHANNEL);
        this.eventChannel = new EventChannel(binaryMessenger, EVENT_CHANNEL);
        this.logEventChannel = new EventChannel(binaryMessenger, LOG_CHANNEL);
        this.methodChannel.setMethodCallHandler(this);
        this.eventChannel.setStreamHandler(this);
        LogStreamHandler logStreamHandler2 = new LogStreamHandler();
        logStreamHandler = logStreamHandler2;
        this.logEventChannel.setStreamHandler(logStreamHandler2);
        FlutterBranchSdkInit.init(context);
    }

    private void setActivity(Activity activity) {
        LogUtils.debug(DEBUG_NAME, "triggered setActivity");
        this.activity = activity;
        activity.getApplication().registerActivityLifecycleCallbacks(this);
        if (this.activity == null || !FlutterFragmentActivity.class.isAssignableFrom(activity.getClass())) {
            return;
        }
        Branch.sessionBuilder(activity).withCallback(this.branchReferralInitListener).withData(activity.getIntent().getData()).init();
    }

    private void teardownChannels() {
        LogUtils.debug(DEBUG_NAME, "triggered teardownChannels");
        try {
            MethodChannel methodChannel = this.methodChannel;
            if (methodChannel != null) {
                methodChannel.setMethodCallHandler((MethodChannel.MethodCallHandler) null);
            }
            EventChannel eventChannel = this.eventChannel;
            if (eventChannel != null) {
                eventChannel.setStreamHandler((EventChannel.StreamHandler) null);
            }
            EventChannel eventChannel2 = this.logEventChannel;
            if (eventChannel2 != null) {
                eventChannel2.setStreamHandler((EventChannel.StreamHandler) null);
            }
        } catch (Exception e) {
            LogUtils.debug(DEBUG_NAME, "Error while tearing down channels: " + e.getMessage());
        }
        this.activityPluginBinding = null;
        this.activity = null;
        this.context = null;
        this.methodChannel = null;
        this.eventChannel = null;
        this.logEventChannel = null;
    }

    public void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        LogUtils.debug(DEBUG_NAME, "triggered onAttachedToActivity");
        this.activityPluginBinding = activityPluginBinding;
        setActivity(activityPluginBinding.getActivity());
        activityPluginBinding.addOnNewIntentListener(this);
    }

    public void onDetachedFromActivity() {
        LogUtils.debug(DEBUG_NAME, "triggered onDetachedFromActivity");
        this.activityPluginBinding.removeOnNewIntentListener(this);
        this.activity = null;
    }

    public void onDetachedFromActivityForConfigChanges() {
        LogUtils.debug(DEBUG_NAME, "triggered onDetachedFromActivityForConfigChanges");
        onDetachedFromActivity();
    }

    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        LogUtils.debug(DEBUG_NAME, "triggered onReattachedToActivityForConfigChanges");
        onAttachedToActivity(activityPluginBinding);
    }

    public void onListen(Object obj, EventChannel.EventSink eventSink) {
        LogUtils.debug(DEBUG_NAME, "triggered onListen");
        this.eventSink = new MainThreadEventSink(eventSink);
        Map<String, Object> map = this.sessionParams;
        if (map != null) {
            eventSink.success(map);
            this.sessionParams = null;
            this.initialError = null;
        } else {
            BranchError branchError = this.initialError;
            if (branchError != null) {
                eventSink.error(String.valueOf(branchError.getErrorCode()), this.initialError.getMessage(), (Object) null);
                this.sessionParams = null;
                this.initialError = null;
            }
        }
    }

    public void onCancel(Object obj) {
        LogUtils.debug(DEBUG_NAME, "triggered onCancel");
        this.eventSink = new MainThreadEventSink(null);
        this.initialError = null;
        this.sessionParams = null;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        LogUtils.debug(DEBUG_NAME, "triggered onActivityCreated: " + activity.getClass().getName());
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        LogUtils.debug(DEBUG_NAME, "triggered onActivityStarted: " + activity.getClass().getName());
        if (this.activity != activity) {
            return;
        }
        LogUtils.debug(DEBUG_NAME, "triggered SessionBuilder init");
        Branch.sessionBuilder(activity).withCallback(this.branchReferralInitListener).withData(activity.getIntent().getData()).init();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        LogUtils.debug(DEBUG_NAME, "triggered onActivityResumed: " + activity.getClass().getName());
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        LogUtils.debug(DEBUG_NAME, "triggered onActivityPaused: " + activity.getClass().getName());
        Branch.expectDelayedSessionInitialization(true);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        LogUtils.debug(DEBUG_NAME, "triggered onActivityStopped: " + activity.getClass().getName());
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        LogUtils.debug(DEBUG_NAME, "triggered onActivityDestroyed: " + activity.getClass().getName());
        if (this.activity == activity) {
            activity.getApplication().unregisterActivityLifecycleCallbacks(this);
        }
    }

    public boolean onNewIntent(Intent intent) {
        LogUtils.debug(DEBUG_NAME, "triggered onNewIntent");
        Activity activity = this.activity;
        if (activity == null) {
            return false;
        }
        activity.setIntent(intent);
        if (!intent.hasExtra("branch_force_new_session") || !intent.getBooleanExtra("branch_force_new_session", false)) {
            return true;
        }
        Branch.sessionBuilder(this.activity).withCallback(this.branchReferralInitListener).reInit();
        LogUtils.debug(DEBUG_NAME, "triggered SessionBuilder reInit");
        return true;
    }

    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        MethodResultWrapper methodResultWrapper = new MethodResultWrapper(result);
        String str = methodCall.method;
        str.hashCode();
        switch (str) {
            case "setConsumerProtectionAttributionLevel":
                setConsumerProtectionAttributionLevel(methodCall);
                break;
            case "getLastAttributedTouchData":
                getLastAttributedTouchData(methodCall, methodResultWrapper);
                break;
            case "setPreinstallPartner":
                setPreinstallPartner(methodCall);
                break;
            case "listOnSearch":
                listOnSearch(methodCall, methodResultWrapper);
                break;
            case "registerView":
                registerView(methodCall);
                break;
            case "setRequestMetadata":
                setRequestMetadata(methodCall);
                break;
            case "clearPartnerParameters":
                clearPartnerParameters();
                break;
            case "setConnectTimeout":
                setConnectTimeout(methodCall);
                break;
            case "getFirstReferringParams":
                getFirstReferringParams(methodResultWrapper);
                break;
            case "getLatestReferringParams":
                getLatestReferringParams(methodResultWrapper);
                break;
            case "trackContent":
                trackContent(methodCall);
                break;
            case "removeFromSearch":
                removeFromSearch(methodCall, methodResultWrapper);
                break;
            case "logout":
                logout();
                break;
            case "addSnapPartnerParameter":
                addSnapPartnerParameter(methodCall);
                break;
            case "addFacebookPartnerParameter":
                addFacebookPartnerParameter(methodCall);
                break;
            case "setRetryCount":
                setRetryCount(methodCall);
                break;
            case "trackContentWithoutBuo":
                trackContentWithoutBuo(methodCall);
                break;
            case "showShareSheet":
            case "shareWithLPLinkMetadata":
                showShareSheet(methodCall, methodResultWrapper);
                break;
            case "setDMAParamsForEEA":
                setDMAParamsForEEA(methodCall);
                break;
            case "init":
                setupBranch(methodCall, methodResultWrapper);
                break;
            case "setInstallReferrerTimeout":
                setInstallReferrerTimeout(methodCall);
                break;
            case "setRetryInterval":
                setRetryInterval(methodCall);
                break;
            case "setPreinstallCampaign":
                setPreinstallCampaign(methodCall);
                break;
            case "getQRCode":
                getQRCode(methodCall, methodResultWrapper);
                break;
            case "handleDeepLink":
                handleDeepLink(methodCall);
                break;
            case "setTrackingDisabled":
                break;
            case "validateSDKIntegration":
                validateSDKIntegration();
                break;
            case "setTimeout":
                setTimeout(methodCall);
                break;
            case "getShortUrl":
                getShortUrl(methodCall, methodResultWrapper);
                break;
            case "setIdentity":
                setIdentity(methodCall);
                break;
            case "isUserIdentified":
                isUserIdentified(methodResultWrapper);
                break;
            default:
                methodResultWrapper.notImplemented();
                break;
        }
    }

    private void setupBranch(MethodCall methodCall, MethodChannel.Result result) {
        boolean z;
        LogUtils.debug(DEBUG_NAME, "triggered setupBranch");
        if (!(methodCall.arguments instanceof Map)) {
            throw new IllegalArgumentException("Map argument expected");
        }
        if (this.isInitialized) {
            result.success(Boolean.TRUE);
        }
        BranchJsonConfig branchJsonConfig2 = branchJsonConfig;
        if (branchJsonConfig2 == null) {
            z = false;
        } else {
            if (!branchJsonConfig2.apiUrl.isEmpty()) {
                LogUtils.debug(DEBUG_NAME, "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
                LogUtils.debug(DEBUG_NAME, "The apiUrl parameter has been deprecated. Please use apiUrlAndroid instead. Check the documentation.");
                LogUtils.debug(DEBUG_NAME, "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
                throw new IllegalArgumentException("The apiUrl parameter has been deprecated. Please use apiUrlAndroid instead. Check the documentation.");
            }
            if (!branchJsonConfig.apiUrlAndroid.isEmpty()) {
                Branch.setAPIUrl(branchJsonConfig.apiUrlAndroid);
                LogUtils.debug(DEBUG_NAME, "Set API URL from branch-config.json: " + branchJsonConfig.apiUrlAndroid);
            }
            if (branchJsonConfig.enableLogging.booleanValue()) {
                BranchLogger.BranchLogLevel branchLogLevelMapLogLevel = mapLogLevel(branchJsonConfig.logLevel);
                currentLogLevel = branchLogLevelMapLogLevel;
                LogStreamHandler logStreamHandler2 = logStreamHandler;
                if (logStreamHandler2 != null) {
                    logStreamHandler2.enableBranchLogging(branchLogLevelMapLogLevel);
                }
                LogUtils.debug(DEBUG_NAME, "Set EnableLogging and LogLevel from branch-config.json: " + branchJsonConfig.logLevel);
                z = true;
            } else {
                z = false;
            }
            if (branchJsonConfig.installReferrerTimeout != null) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: br.com.rsmarques.flutter_branch_sdk.FlutterBranchSdkPlugin$$ExternalSyntheticLambda20
                    @Override // java.lang.Runnable
                    public final void run() {
                        Branch.getInstance().setInstallReferrerTimeout(FlutterBranchSdkPlugin.branchJsonConfig.installReferrerTimeout.intValue());
                    }
                });
                LogUtils.debug(DEBUG_NAME, "Set installReferrerTimeout from branch-config.json: " + branchJsonConfig.installReferrerTimeout + " ms");
            }
            if (!branchJsonConfig.branchKey.isEmpty()) {
                Branch.getInstance().setBranchKey(branchJsonConfig.branchKey);
                LogUtils.debug(DEBUG_NAME, "Set Branch Key from branch-config.json: " + branchJsonConfig.branchKey);
            } else if (branchJsonConfig.useTestInstance.booleanValue() && !branchJsonConfig.testKey.isEmpty()) {
                Branch.getInstance().setBranchKey(branchJsonConfig.testKey);
                LogUtils.debug(DEBUG_NAME, "Set Test Key from branch-config.json: " + branchJsonConfig.testKey);
            } else if (!branchJsonConfig.liveKey.isEmpty()) {
                Branch.getInstance().setBranchKey(branchJsonConfig.liveKey);
                LogUtils.debug(DEBUG_NAME, "Set Live Key from branch-config.json: " + branchJsonConfig.liveKey);
            }
        }
        HashMap map = (HashMap) methodCall.arguments;
        if (!z) {
            if (((Boolean) Objects.requireNonNull(map.get("enableLogging"))).booleanValue()) {
                String str = (String) map.get("logLevel");
                BranchLogger.BranchLogLevel branchLogLevelMapLogLevel2 = mapLogLevel(str);
                currentLogLevel = branchLogLevelMapLogLevel2;
                LogStreamHandler logStreamHandler3 = logStreamHandler;
                if (logStreamHandler3 != null) {
                    logStreamHandler3.enableBranchLogging(branchLogLevelMapLogLevel2);
                }
                LogUtils.debug(DEBUG_NAME, "Enabled logging with level: " + str);
            } else {
                Branch.disableLogging();
            }
        }
        if (this.requestMetadata.length() > 0) {
            Iterator<String> itKeys = this.requestMetadata.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    Branch.getInstance().setRequestMetadata(next, this.requestMetadata.getString(next));
                } catch (JSONException unused) {
                }
            }
        }
        if (this.facebookParameters.length() > 0) {
            Iterator<String> itKeys2 = this.facebookParameters.keys();
            while (itKeys2.hasNext()) {
                String next2 = itKeys2.next();
                try {
                    Branch.getInstance().addFacebookPartnerParameterWithName(next2, this.facebookParameters.getString(next2));
                } catch (JSONException unused2) {
                }
            }
        }
        if (this.snapParameters.length() > 0) {
            Iterator<String> itKeys3 = this.snapParameters.keys();
            while (itKeys3.hasNext()) {
                String next3 = itKeys3.next();
                try {
                    Branch.getInstance().addSnapPartnerParameterWithName(next3, this.snapParameters.getString(next3));
                } catch (JSONException unused3) {
                }
            }
        }
        if (!this.preInstallParameters.isEmpty()) {
            for (int i = 0; i < this.preInstallParameters.size(); i++) {
                Branch.getAutoInstance(this.context).setPreinstallPartner(this.preInstallParameters.get(i));
            }
        }
        if (!this.campaingParameters.isEmpty()) {
            for (int i2 = 0; i2 < this.campaingParameters.size(); i2++) {
                Branch.getAutoInstance(this.context).setPreinstallCampaign(this.campaingParameters.get(i2));
            }
        }
        if (this.installReferrerTimeout != null) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: br.com.rsmarques.flutter_branch_sdk.FlutterBranchSdkPlugin$$ExternalSyntheticLambda21
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$setupBranch$2();
                }
            });
        }
        String str2 = (String) Objects.requireNonNull((String) methodCall.argument("branchAttributionLevel"));
        if (!str2.isEmpty()) {
            Branch.getInstance().setConsumerProtectionAttributionLevel(Defines.BranchAttributionLevel.valueOf(str2));
        }
        LogUtils.debug(DEBUG_NAME, "notifyNativeToInit()");
        Branch.notifyNativeToInit();
        this.isInitialized = true;
        result.success(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupBranch$2() {
        Branch.getInstance().setInstallReferrerTimeout(this.installReferrerTimeout.intValue());
    }

    private void validateSDKIntegration() {
        IntegrationValidator.validate(this.activity);
    }

    private void getShortUrl(MethodCall methodCall, final MethodChannel.Result result) {
        if (!(methodCall.arguments instanceof Map)) {
            throw new IllegalArgumentException("Map argument expected");
        }
        HashMap map = (HashMap) methodCall.arguments;
        BranchUniversalObject branchUniversalObjectConvertToBUO = this.branchSdkHelper.convertToBUO((HashMap) Objects.requireNonNull(map.get("buo")));
        LinkProperties linkPropertiesConvertToLinkProperties = this.branchSdkHelper.convertToLinkProperties((HashMap) Objects.requireNonNull(map.get("lp")));
        final HashMap map2 = new HashMap();
        branchUniversalObjectConvertToBUO.generateShortUrl(this.activity, linkPropertiesConvertToLinkProperties, new Branch.BranchLinkCreateListener() { // from class: br.com.rsmarques.flutter_branch_sdk.FlutterBranchSdkPlugin$$ExternalSyntheticLambda14
            public final void onLinkCreate(String str, BranchError branchError) {
                FlutterBranchSdkPlugin.lambda$getShortUrl$3(map2, result, str, branchError);
            }
        });
    }

    static /* synthetic */ void lambda$getShortUrl$3(Map map, MethodChannel.Result result, String str, BranchError branchError) {
        if ((branchError != null || str == null) && (branchError == null || str == null)) {
            map.put("success", false);
            map.put("errorCode", String.valueOf(branchError != null ? branchError.getErrorCode() : -1));
            map.put("errorMessage", branchError != null ? branchError.getMessage() : "Error message not defined");
        } else {
            LogUtils.debug(DEBUG_NAME, "Branch link to share: " + str);
            map.put("success", true);
            map.put("url", str);
        }
        result.success(map);
    }

    private void showShareSheet(MethodCall methodCall, final MethodChannel.Result result) {
        String str;
        if (!(methodCall.arguments instanceof Map)) {
            throw new IllegalArgumentException("Map argument expected");
        }
        HashMap map = (HashMap) methodCall.arguments;
        BranchUniversalObject branchUniversalObjectConvertToBUO = this.branchSdkHelper.convertToBUO((HashMap) Objects.requireNonNull(map.get("buo")));
        LinkProperties linkPropertiesConvertToLinkProperties = this.branchSdkHelper.convertToLinkProperties((HashMap) Objects.requireNonNull(map.get("lp")));
        String str2 = (String) Objects.requireNonNull(map.get("messageText"));
        if (!map.containsKey("messageTitle")) {
            str = "";
        } else {
            str = (String) Objects.requireNonNull(map.get("messageTitle"));
        }
        String str3 = str;
        final HashMap map2 = new HashMap();
        Branch.getInstance().share(this.activity, branchUniversalObjectConvertToBUO, linkPropertiesConvertToLinkProperties, new Branch.BranchNativeLinkShareListener() { // from class: br.com.rsmarques.flutter_branch_sdk.FlutterBranchSdkPlugin.1
            public void onLinkShareResponse(String str4, BranchError branchError) {
                if (branchError != null) {
                    map2.put("success", Boolean.FALSE);
                    map2.put("errorCode", String.valueOf(branchError.getErrorCode()));
                    map2.put("errorMessage", branchError.getMessage());
                } else {
                    LogUtils.debug(FlutterBranchSdkPlugin.DEBUG_NAME, "Branch link share: " + str4);
                    map2.put("success", Boolean.TRUE);
                    map2.put("url", str4);
                }
                result.success(map2);
            }

            public void onChannelSelected(String str4) {
                LogUtils.debug(FlutterBranchSdkPlugin.DEBUG_NAME, "Branch link share channel: " + str4);
            }
        }, str3, str2);
    }

    private void registerView(MethodCall methodCall) {
        LogUtils.debug(DEBUG_NAME, "triggered registerView");
        if (!(methodCall.arguments instanceof Map)) {
            throw new IllegalArgumentException("Map argument expected");
        }
        final BranchUniversalObject branchUniversalObjectConvertToBUO = this.branchSdkHelper.convertToBUO((HashMap) Objects.requireNonNull(((HashMap) Objects.requireNonNull(methodCall.arguments)).get("buo")));
        Handler handler = new Handler(Looper.getMainLooper());
        Objects.requireNonNull(branchUniversalObjectConvertToBUO);
        handler.post(new Runnable() { // from class: br.com.rsmarques.flutter_branch_sdk.FlutterBranchSdkPlugin$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                branchUniversalObjectConvertToBUO.registerView();
            }
        });
    }

    private void listOnSearch(MethodCall methodCall, MethodChannel.Result result) {
        LogUtils.debug(DEBUG_NAME, "triggered listOnSearch");
        result.success(Boolean.TRUE);
    }

    private void removeFromSearch(MethodCall methodCall, MethodChannel.Result result) {
        LogUtils.debug(DEBUG_NAME, "triggered removeFromSearch");
        result.success(Boolean.TRUE);
    }

    private void trackContent(MethodCall methodCall) {
        LogUtils.debug(DEBUG_NAME, "triggered trackContent");
        if (!(methodCall.arguments instanceof Map)) {
            throw new IllegalArgumentException("Map argument expected");
        }
        HashMap map = (HashMap) methodCall.arguments;
        final ArrayList arrayList = new ArrayList();
        Iterator it = ((List) Objects.requireNonNull(map.get("buo"))).iterator();
        while (it.hasNext()) {
            arrayList.add(this.branchSdkHelper.convertToBUO((HashMap) it.next()));
        }
        final BranchEvent branchEventConvertToEvent = this.branchSdkHelper.convertToEvent((HashMap) Objects.requireNonNull(map.get("event")));
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: br.com.rsmarques.flutter_branch_sdk.FlutterBranchSdkPlugin$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$trackContent$4(branchEventConvertToEvent, arrayList);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$trackContent$4(BranchEvent branchEvent, List list) {
        branchEvent.addContentItems(list).logEvent(this.context);
    }

    private void trackContentWithoutBuo(MethodCall methodCall) {
        LogUtils.debug(DEBUG_NAME, "triggered trackContentWithoutBuo");
        if (!(methodCall.arguments instanceof Map)) {
            throw new IllegalArgumentException("Map argument expected");
        }
        final BranchEvent branchEventConvertToEvent = this.branchSdkHelper.convertToEvent((HashMap) Objects.requireNonNull(((HashMap) methodCall.arguments).get("event")));
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: br.com.rsmarques.flutter_branch_sdk.FlutterBranchSdkPlugin$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$trackContentWithoutBuo$5(branchEventConvertToEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$trackContentWithoutBuo$5(BranchEvent branchEvent) {
        branchEvent.logEvent(this.context);
    }

    private void setIdentity(MethodCall methodCall) {
        LogUtils.debug(DEBUG_NAME, "triggered setIdentity");
        if (!(methodCall.arguments instanceof Map)) {
            throw new IllegalArgumentException("Map argument expected");
        }
        final String str = (String) Objects.requireNonNull((String) methodCall.argument(AnalyticsAttribute.USER_ID_ATTRIBUTE));
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: br.com.rsmarques.flutter_branch_sdk.FlutterBranchSdkPlugin$$ExternalSyntheticLambda18
            @Override // java.lang.Runnable
            public final void run() {
                Branch.getInstance().setIdentity(str);
            }
        });
    }

    private void setRequestMetadata(MethodCall methodCall) {
        LogUtils.debug(DEBUG_NAME, "triggered setRequestMetadata");
        if (!(methodCall.arguments instanceof Map)) {
            throw new IllegalArgumentException("Map argument expected");
        }
        final String str = (String) Objects.requireNonNull((String) methodCall.argument("key"));
        final String str2 = (String) Objects.requireNonNull((String) methodCall.argument("value"));
        if (this.requestMetadata.has(str) && str2.isEmpty()) {
            this.requestMetadata.remove(str);
        } else {
            try {
                this.requestMetadata.put(str, str2);
            } catch (JSONException unused) {
                return;
            }
        }
        if (this.isInitialized) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: br.com.rsmarques.flutter_branch_sdk.FlutterBranchSdkPlugin$$ExternalSyntheticLambda11
                @Override // java.lang.Runnable
                public final void run() {
                    Branch.getInstance().setRequestMetadata(str, str2);
                }
            });
        }
    }

    private void logout() {
        LogUtils.debug(DEBUG_NAME, "triggered logout");
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: br.com.rsmarques.flutter_branch_sdk.FlutterBranchSdkPlugin$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                Branch.getInstance().logout();
            }
        });
    }

    private void getLatestReferringParams(MethodChannel.Result result) {
        LogUtils.debug(DEBUG_NAME, "triggered getLatestReferringParams");
        try {
            result.success(this.branchSdkHelper.paramsToMap(Branch.getInstance().getLatestReferringParams()));
        } catch (JSONException e) {
            e.getMessage();
            result.error(DEBUG_NAME, e.getMessage(), (Object) null);
        }
    }

    private void getFirstReferringParams(MethodChannel.Result result) {
        LogUtils.debug(DEBUG_NAME, "triggered getFirstReferringParams");
        try {
            result.success(this.branchSdkHelper.paramsToMap(Branch.getInstance().getFirstReferringParams()));
        } catch (JSONException e) {
            e.getMessage();
            result.error(DEBUG_NAME, e.getMessage(), (Object) null);
        }
    }

    private void isUserIdentified(MethodChannel.Result result) {
        LogUtils.debug(DEBUG_NAME, "triggered isUserIdentified");
        result.success(Boolean.valueOf(Branch.getInstance().isUserIdentified()));
    }

    private void setConnectTimeout(MethodCall methodCall) {
        LogUtils.debug(DEBUG_NAME, "triggered setConnectTimeout");
        if (!(methodCall.arguments instanceof Map)) {
            throw new IllegalArgumentException("Map argument expected");
        }
        final int iIntValue = ((Integer) Objects.requireNonNull((Integer) methodCall.argument("connectTimeout"))).intValue();
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: br.com.rsmarques.flutter_branch_sdk.FlutterBranchSdkPlugin$$ExternalSyntheticLambda19
            @Override // java.lang.Runnable
            public final void run() {
                Branch.getInstance().setNetworkConnectTimeout(iIntValue);
            }
        });
    }

    private void setTimeout(MethodCall methodCall) {
        LogUtils.debug(DEBUG_NAME, "triggered setConnectTimeout");
        if (!(methodCall.arguments instanceof Map)) {
            throw new IllegalArgumentException("Map argument expected");
        }
        final int iIntValue = ((Integer) Objects.requireNonNull((Integer) methodCall.argument("timeout"))).intValue();
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: br.com.rsmarques.flutter_branch_sdk.FlutterBranchSdkPlugin$$ExternalSyntheticLambda10
            @Override // java.lang.Runnable
            public final void run() {
                Branch.getInstance().setNetworkTimeout(iIntValue);
            }
        });
    }

    private void setRetryCount(MethodCall methodCall) {
        LogUtils.debug(DEBUG_NAME, "triggered setRetryCount");
        if (!(methodCall.arguments instanceof Map)) {
            throw new IllegalArgumentException("Map argument expected");
        }
        final int iIntValue = ((Integer) Objects.requireNonNull((Integer) methodCall.argument("retryCount"))).intValue();
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: br.com.rsmarques.flutter_branch_sdk.FlutterBranchSdkPlugin$$ExternalSyntheticLambda12
            @Override // java.lang.Runnable
            public final void run() {
                Branch.getInstance().setRetryCount(iIntValue);
            }
        });
    }

    private void setRetryInterval(MethodCall methodCall) {
        LogUtils.debug(DEBUG_NAME, "triggered setRetryInterval");
        if (!(methodCall.arguments instanceof Map)) {
            throw new IllegalArgumentException("Map argument expected");
        }
        final int iIntValue = ((Integer) Objects.requireNonNull((Integer) methodCall.argument("retryInterval"))).intValue();
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: br.com.rsmarques.flutter_branch_sdk.FlutterBranchSdkPlugin$$ExternalSyntheticLambda9
            @Override // java.lang.Runnable
            public final void run() {
                Branch.getInstance().setRetryInterval(iIntValue);
            }
        });
    }

    private void setInstallReferrerTimeout(MethodCall methodCall) {
        LogUtils.debug(DEBUG_NAME, "triggered setInstallReferrerTimeout");
        if (!(methodCall.arguments instanceof Map)) {
            throw new IllegalArgumentException("Map argument expected");
        }
        final int iIntValue = ((Integer) Objects.requireNonNull((Integer) methodCall.argument("timeoutMs"))).intValue();
        if (!this.isInitialized) {
            this.installReferrerTimeout = Integer.valueOf(iIntValue);
        } else if (iIntValue >= 0) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: br.com.rsmarques.flutter_branch_sdk.FlutterBranchSdkPlugin$$ExternalSyntheticLambda13
                @Override // java.lang.Runnable
                public final void run() {
                    Branch.getInstance().setInstallReferrerTimeout(iIntValue);
                }
            });
        } else {
            LogUtils.debug(DEBUG_NAME, "setInstallReferrerTimeout: timeoutMs must be 0 or greater (negative values are not allowed)");
        }
    }

    private void getLastAttributedTouchData(MethodCall methodCall, final MethodChannel.Result result) {
        LogUtils.debug(DEBUG_NAME, "triggered getLastAttributedTouchData");
        final HashMap map = new HashMap();
        if (methodCall.hasArgument("attributionWindow")) {
            Branch.getInstance().getLastAttributedTouchData(new ServerRequestGetLATD.BranchLastAttributedTouchDataListener() { // from class: br.com.rsmarques.flutter_branch_sdk.FlutterBranchSdkPlugin$$ExternalSyntheticLambda3
                public final void onDataFetched(JSONObject jSONObject, BranchError branchError) {
                    this.f$0.lambda$getLastAttributedTouchData$14(map, result, jSONObject, branchError);
                }
            }, ((Integer) Objects.requireNonNull((Integer) methodCall.argument("attributionWindow"))).intValue());
        } else {
            Branch.getInstance().getLastAttributedTouchData(new ServerRequestGetLATD.BranchLastAttributedTouchDataListener() { // from class: br.com.rsmarques.flutter_branch_sdk.FlutterBranchSdkPlugin$$ExternalSyntheticLambda4
                public final void onDataFetched(JSONObject jSONObject, BranchError branchError) {
                    this.f$0.lambda$getLastAttributedTouchData$15(map, result, jSONObject, branchError);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getLastAttributedTouchData$14(Map map, MethodChannel.Result result, JSONObject jSONObject, BranchError branchError) {
        if (branchError == null) {
            map.put("success", Boolean.TRUE);
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("latd", jSONObject);
                map.put("data", this.branchSdkHelper.paramsToMap(jSONObject2));
            } catch (JSONException e) {
                LogUtils.debug(DEBUG_NAME, e.getLocalizedMessage());
            }
        } else {
            map.put("success", Boolean.FALSE);
            map.put("errorCode", String.valueOf(branchError.getErrorCode()));
            map.put("errorMessage", branchError.getMessage());
        }
        result.success(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getLastAttributedTouchData$15(Map map, MethodChannel.Result result, JSONObject jSONObject, BranchError branchError) {
        if (branchError == null) {
            map.put("success", Boolean.TRUE);
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("latd", jSONObject);
                map.put("data", this.branchSdkHelper.paramsToMap(jSONObject2));
            } catch (JSONException e) {
                LogUtils.debug(DEBUG_NAME, e.getLocalizedMessage());
            }
        } else {
            map.put("success", Boolean.FALSE);
            map.put("errorCode", String.valueOf(branchError.getErrorCode()));
            map.put("errorMessage", branchError.getMessage());
        }
        result.success(map);
    }

    private void getQRCode(MethodCall methodCall, final MethodChannel.Result result) {
        LogUtils.debug(DEBUG_NAME, "triggered getQRCodeAsData");
        if (!(methodCall.arguments instanceof Map)) {
            throw new IllegalArgumentException("Map argument expected");
        }
        HashMap map = (HashMap) methodCall.arguments;
        BranchUniversalObject branchUniversalObjectConvertToBUO = this.branchSdkHelper.convertToBUO((HashMap) Objects.requireNonNull(map.get("buo")));
        LinkProperties linkPropertiesConvertToLinkProperties = this.branchSdkHelper.convertToLinkProperties((HashMap) Objects.requireNonNull(map.get("lp")));
        BranchQRCode branchQRCodeConvertToQRCode = this.branchSdkHelper.convertToQRCode((HashMap) Objects.requireNonNull(map.get("qrCodeSettings")));
        final HashMap map2 = new HashMap();
        try {
            branchQRCodeConvertToQRCode.getQRCodeAsData(this.context, branchUniversalObjectConvertToBUO, linkPropertiesConvertToLinkProperties, new BranchQRCode.BranchQRCodeDataHandler<byte[]>() { // from class: br.com.rsmarques.flutter_branch_sdk.FlutterBranchSdkPlugin.2
                public void onSuccess(byte[] bArr) {
                    map2.put("success", Boolean.TRUE);
                    map2.put("result", bArr);
                    result.success(map2);
                }

                public void onFailure(Exception exc) {
                    map2.put("success", Boolean.FALSE);
                    map2.put("errorCode", "-1");
                    map2.put("errorMessage", exc.getMessage());
                    result.success(map2);
                }
            });
        } catch (IOException e) {
            map2.put("success", Boolean.FALSE);
            map2.put("errorCode", "-1");
            map2.put("errorMessage", e.getMessage());
            result.success(map2);
        }
    }

    private void handleDeepLink(MethodCall methodCall) {
        LogUtils.debug(DEBUG_NAME, "triggered handleDeepLink");
        if (!(methodCall.arguments instanceof Map)) {
            throw new IllegalArgumentException("Map argument expected");
        }
        String str = (String) methodCall.argument("url");
        Intent intent = new Intent(this.context, this.activity.getClass());
        intent.putExtra("branch", str);
        intent.putExtra("branch_force_new_session", true);
        this.activity.startActivity(intent);
    }

    private void addFacebookPartnerParameter(MethodCall methodCall) {
        LogUtils.debug(DEBUG_NAME, "triggered addFacebookPartnerParameter");
        if (!(methodCall.arguments instanceof Map)) {
            throw new IllegalArgumentException("Map argument expected");
        }
        final String str = (String) Objects.requireNonNull((String) methodCall.argument("key"));
        final String str2 = (String) Objects.requireNonNull((String) methodCall.argument("value"));
        if (this.facebookParameters.has(str) && str2.isEmpty()) {
            this.facebookParameters.remove(str);
        } else {
            try {
                this.facebookParameters.put(str, str2);
            } catch (JSONException e) {
                LogUtils.debug(DEBUG_NAME, e.getLocalizedMessage());
            }
        }
        if (this.isInitialized) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: br.com.rsmarques.flutter_branch_sdk.FlutterBranchSdkPlugin$$ExternalSyntheticLambda7
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$addFacebookPartnerParameter$16(str, str2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addFacebookPartnerParameter$16(String str, String str2) {
        Branch.getAutoInstance(this.context).addFacebookPartnerParameterWithName(str, str2);
    }

    private void clearPartnerParameters() {
        LogUtils.debug(DEBUG_NAME, "triggered clearPartnerParameters");
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: br.com.rsmarques.flutter_branch_sdk.FlutterBranchSdkPlugin$$ExternalSyntheticLambda17
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$clearPartnerParameters$17();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$clearPartnerParameters$17() {
        Branch.getAutoInstance(this.context).clearPartnerParameters();
    }

    private void setPreinstallCampaign(MethodCall methodCall) {
        LogUtils.debug(DEBUG_NAME, "triggered setPreinstallCampaign");
        if (!(methodCall.arguments instanceof Map)) {
            throw new IllegalArgumentException("Map argument expected");
        }
        final String str = (String) Objects.requireNonNull((String) methodCall.argument("value"));
        this.campaingParameters.add(str);
        if (this.isInitialized) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: br.com.rsmarques.flutter_branch_sdk.FlutterBranchSdkPlugin$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$setPreinstallCampaign$18(str);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setPreinstallCampaign$18(String str) {
        Branch.getAutoInstance(this.context).setPreinstallCampaign(str);
    }

    private void setPreinstallPartner(MethodCall methodCall) {
        LogUtils.debug(DEBUG_NAME, "triggered setPreinstallPartner");
        if (!(methodCall.arguments instanceof Map)) {
            throw new IllegalArgumentException("Map argument expected");
        }
        final String str = (String) Objects.requireNonNull((String) methodCall.argument("value"));
        this.preInstallParameters.add(str);
        if (this.isInitialized) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: br.com.rsmarques.flutter_branch_sdk.FlutterBranchSdkPlugin$$ExternalSyntheticLambda15
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$setPreinstallPartner$19(str);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setPreinstallPartner$19(String str) {
        Branch.getAutoInstance(this.context).setPreinstallPartner(str);
    }

    private void addSnapPartnerParameter(MethodCall methodCall) {
        LogUtils.debug(DEBUG_NAME, "triggered addSnapPartnerParameter");
        if (!(methodCall.arguments instanceof Map)) {
            throw new IllegalArgumentException("Map argument expected");
        }
        final String str = (String) Objects.requireNonNull((String) methodCall.argument("key"));
        final String str2 = (String) Objects.requireNonNull((String) methodCall.argument("value"));
        if (this.snapParameters.has(str) && str2.isEmpty()) {
            this.snapParameters.remove(str);
        } else {
            try {
                this.snapParameters.put(str, str2);
            } catch (JSONException e) {
                LogUtils.debug(DEBUG_NAME, e.getLocalizedMessage());
            }
        }
        if (this.isInitialized) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: br.com.rsmarques.flutter_branch_sdk.FlutterBranchSdkPlugin$$ExternalSyntheticLambda8
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$addSnapPartnerParameter$20(str, str2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addSnapPartnerParameter$20(String str, String str2) {
        Branch.getAutoInstance(this.context).addSnapPartnerParameterWithName(str, str2);
    }

    private void setDMAParamsForEEA(MethodCall methodCall) {
        LogUtils.debug(DEBUG_NAME, "triggered setDMAParamsForEEA");
        if (!(methodCall.arguments instanceof Map)) {
            throw new IllegalArgumentException("Map argument expected");
        }
        Branch.getInstance().setDMAParamsForEEA(Boolean.TRUE.equals(methodCall.argument("eeaRegion")), Boolean.TRUE.equals(methodCall.argument("adPersonalizationConsent")), Boolean.TRUE.equals(methodCall.argument("adUserDataUsageConsent")));
    }

    private void setConsumerProtectionAttributionLevel(MethodCall methodCall) {
        LogUtils.debug(DEBUG_NAME, "triggered setConsumerProtectionAttributionLevel");
        if (!(methodCall.arguments instanceof Map)) {
            throw new IllegalArgumentException("Map argument expected");
        }
        Branch.getInstance().setConsumerProtectionAttributionLevel(Defines.BranchAttributionLevel.valueOf((String) methodCall.argument("branchAttributionLevel")));
    }

    private BranchLogger.BranchLogLevel mapLogLevel(String str) {
        if (str == null) {
            return BranchLogger.BranchLogLevel.VERBOSE;
        }
        str.hashCode();
        switch (str) {
            case "INFO":
            case "WARNING":
                return BranchLogger.BranchLogLevel.INFO;
            case "NONE":
                Branch.disableLogging();
                return BranchLogger.BranchLogLevel.VERBOSE;
            case "DEBUG":
                return BranchLogger.BranchLogLevel.DEBUG;
            case "ERROR":
                return BranchLogger.BranchLogLevel.ERROR;
            case "VERBOSE":
                return BranchLogger.BranchLogLevel.VERBOSE;
            default:
                LogUtils.debug(DEBUG_NAME, "Unknown log level: " + str + ", defaulting to VERBOSE");
                return BranchLogger.BranchLogLevel.VERBOSE;
        }
    }

    private static class LogStreamHandler implements EventChannel.StreamHandler {
        private static final int MAX_BUFFER_SIZE = 500;
        private final Object bufferLock;
        private final List<String> logBuffer;
        private MainThreadEventSink logEventSink;
        private IBranchLoggingCallbacks loggingCallbacks;

        private LogStreamHandler() {
            this.logEventSink = null;
            this.logBuffer = new ArrayList();
            this.bufferLock = new Object();
            this.loggingCallbacks = null;
        }

        public void onListen(Object obj, EventChannel.EventSink eventSink) {
            LogUtils.debug(FlutterBranchSdkPlugin.DEBUG_NAME, "LogStreamHandler: triggered onListen for LOG_CHANNEL");
            this.logEventSink = new MainThreadEventSink(eventSink);
            synchronized (this.bufferLock) {
                if (!this.logBuffer.isEmpty()) {
                    LogUtils.debug(FlutterBranchSdkPlugin.DEBUG_NAME, "LogStreamHandler: sending " + this.logBuffer.size() + " buffered messages");
                    Iterator<String> it = this.logBuffer.iterator();
                    while (it.hasNext()) {
                        this.logEventSink.success(it.next());
                    }
                    this.logBuffer.clear();
                }
            }
        }

        public void onCancel(Object obj) {
            LogUtils.debug(FlutterBranchSdkPlugin.DEBUG_NAME, "LogStreamHandler: triggered onCancel for LOG_CHANNEL");
            this.logEventSink = null;
            Branch.disableLogging();
        }

        public void enableBranchLogging(BranchLogger.BranchLogLevel branchLogLevel) {
            LogUtils.debug(FlutterBranchSdkPlugin.DEBUG_NAME, "LogStreamHandler: enableBranchLogging with level " + branchLogLevel);
            if (this.loggingCallbacks == null) {
                this.loggingCallbacks = new IBranchLoggingCallbacks() { // from class: br.com.rsmarques.flutter_branch_sdk.FlutterBranchSdkPlugin.LogStreamHandler.1
                    public void onBranchLog(String str, String str2) {
                        String str3 = "[Branch " + str2 + "] " + str;
                        if (LogStreamHandler.this.logEventSink != null) {
                            LogStreamHandler.this.logEventSink.success(str3);
                            return;
                        }
                        synchronized (LogStreamHandler.this.bufferLock) {
                            if (LogStreamHandler.this.logBuffer.size() >= LogStreamHandler.MAX_BUFFER_SIZE) {
                                LogStreamHandler.this.logBuffer.remove(0);
                                LogStreamHandler.this.logBuffer.add("⚠️ [Branch] Log buffer full (500 messages), dropping oldest messages");
                                LogUtils.debug(FlutterBranchSdkPlugin.DEBUG_NAME, "⚠️ [Branch] Log buffer full (500 messages), dropping oldest messages");
                            }
                            LogStreamHandler.this.logBuffer.add(str3);
                        }
                    }
                };
            }
            Branch.enableLogging(this.loggingCallbacks, branchLogLevel);
        }
    }
}
