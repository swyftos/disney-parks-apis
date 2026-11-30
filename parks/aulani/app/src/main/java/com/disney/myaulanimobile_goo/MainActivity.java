package com.disney.myaulanimobile_goo;

import android.app.Activity;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.adobe.marketing.mobile.CampaignClassic;
import com.adobe.marketing.mobile.MobileCore;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.disney.wdpr_digital_key_plugin.utils.ConstantsKt;
import com.disney.wdpro.commons.adobe.AdobeNotificationTrackingHelper;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.review.ReviewInfo;
import com.google.android.play.core.review.ReviewManager;
import com.google.android.play.core.review.ReviewManagerFactory;
import com.google.firebase.iid.FirebaseInstanceId;
import com.google.firebase.iid.InstanceIdResult;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import io.flutter.embedding.android.FlutterActivity;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugins.GeneratedPluginRegistrant;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0006\u0018\u0000 62\u00020\u00012\u00020\u0002:\u00016B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\b\u0010\u0014\u001a\u00020\u000eH\u0002J\u0010\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0018\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u0006H\u0002J\u0012\u0010\u001c\u001a\u00020\u00102\b\b\u0002\u0010\u001d\u001a\u00020\u000eH\u0002J\b\u0010\u001e\u001a\u00020\u0010H\u0002J\u0018\u0010\u001f\u001a\u00020\u00102\u0006\u0010 \u001a\u00020!2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0012\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0006H\u0002J\b\u0010%\u001a\u00020\u0010H\u0002J\u0010\u0010&\u001a\u00020#2\u0006\u0010'\u001a\u00020#H\u0002J\u0010\u0010(\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010)\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\b\u0010*\u001a\u00020\u0010H\u0002J\u0010\u0010+\u001a\u00020\u00102\u0006\u0010,\u001a\u00020-H\u0014J\b\u0010.\u001a\u00020\u0010H\u0002J\u001c\u0010/\u001a\u00020\u00102\b\u00100\u001a\u0004\u0018\u0001012\b\u00102\u001a\u0004\u0018\u00010\nH\u0016J\u0012\u00103\u001a\u00020\u00102\b\u00100\u001a\u0004\u0018\u000101H\u0016J\b\u00104\u001a\u00020\u0010H\u0014J\b\u00105\u001a\u00020\u0010H\u0014R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/disney/myaulanimobile_goo/MainActivity;", "Lio/flutter/embedding/android/FlutterActivity;", "Lio/flutter/plugin/common/EventChannel$StreamHandler;", "<init>", "()V", "channel", "", "eventChannel", "Lio/flutter/plugin/common/EventChannel;", "eventListener", "Lio/flutter/plugin/common/EventChannel$EventSink;", "broadcastReceiver", "Landroid/content/BroadcastReceiver;", "isFlutterActivityResumed", "", "configureFlutterEngine", "", "flutterEngine", "Lio/flutter/embedding/engine/FlutterEngine;", "setUpExtensionHandler", "isCameraPermanentlyDenied", "areNotificationsEnabled", "result", "Lio/flutter/plugin/common/MethodChannel$Result;", "verifyHasEmailApp", "canOpenEmailApp", "recipientEmail", "emailSubject", "openSettings", "isForNFC", "openCameraSettings", "openUrl", "call", "Lio/flutter/plugin/common/MethodCall;", "parseUriFromDestination", "Lorg/json/JSONObject;", "url", "handleTracking", "tagBranchLinkIfNeeded", AssuranceConstants.AssuranceEventKeys.PAYLOAD, "getNotificationValue", "getQRDestination", "checkBlueToothPermission", "onNewIntent", "intent", "Landroid/content/Intent;", "clearIntent", "onListen", "arguments", "", "events", "onCancel", "onResume", "onDestroy", "Companion", "app_distributionRelease"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class MainActivity extends FlutterActivity implements EventChannel.StreamHandler {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String NOTIFICATION_CHANNEL = "disney.flutter.app.notifications";
    public static final String NOTIFICATION_INTENT = "disney.flutter.app.notifications";
    public static final String QR_PAYLOAD = "qr_payload";
    private static final String TAG;
    private BroadcastReceiver broadcastReceiver;
    private final String channel = "disney.flutter.app";
    private EventChannel eventChannel;
    private EventChannel.EventSink eventListener;
    private boolean isFlutterActivityResumed;

    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/myaulanimobile_goo/MainActivity$Companion;", "", "<init>", "()V", "TAG", "", "getTAG", "()Ljava/lang/String;", "NOTIFICATION_INTENT", "NOTIFICATION_CHANNEL", "QR_PAYLOAD", "app_distributionRelease"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String getTAG() {
            return MainActivity.TAG;
        }
    }

    static {
        Intrinsics.checkNotNullExpressionValue("MainActivity", "getSimpleName(...)");
        TAG = "MainActivity";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void configureFlutterEngine(FlutterEngine flutterEngine) {
        Intrinsics.checkNotNullParameter(flutterEngine, "flutterEngine");
        GeneratedPluginRegistrant.registerWith(flutterEngine);
        FirebaseInstanceId.getInstance().getInstanceId().addOnCompleteListener(new OnCompleteListener() { // from class: com.disney.myaulanimobile_goo.MainActivity$$ExternalSyntheticLambda1
            public final void onComplete(Task task) {
                MainActivity.configureFlutterEngine$lambda$1(task);
            }
        });
        this.broadcastReceiver = new BroadcastReceiver() { // from class: com.disney.myaulanimobile_goo.MainActivity.configureFlutterEngine.2
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context p0, Intent p1) {
                Bundle extras;
                String string;
                if (p1 == null || (extras = p1.getExtras()) == null || (string = extras.getString(OreFirebaseMessagingService.NOTIFICATION_PAYLOAD)) == null) {
                    return;
                }
                MainActivity mainActivity = MainActivity.this;
                try {
                    JSONObject jSONObjectTagBranchLinkIfNeeded = mainActivity.tagBranchLinkIfNeeded(new JSONObject(string));
                    if (jSONObjectTagBranchLinkIfNeeded instanceof JSONObject) {
                        JSONObject jSONObject = jSONObjectTagBranchLinkIfNeeded;
                        string = JSONObjectInstrumentation.toString(jSONObjectTagBranchLinkIfNeeded);
                    } else {
                        string = jSONObjectTagBranchLinkIfNeeded.toString();
                    }
                } catch (Exception unused) {
                }
                Intrinsics.checkNotNull(string);
                EventChannel.EventSink eventSink = mainActivity.eventListener;
                if (eventSink != null) {
                    eventSink.success(string);
                }
            }
        };
        EventChannel eventChannel = new EventChannel(flutterEngine.getDartExecutor().getBinaryMessenger(), "disney.flutter.app.notifications");
        this.eventChannel = eventChannel;
        eventChannel.setStreamHandler(this);
        setUpExtensionHandler(flutterEngine);
        new MethodChannel(flutterEngine.getDartExecutor().getBinaryMessenger(), OnetrustConsentHandler.CHANNEL_NAME).setMethodCallHandler(new OnetrustConsentHandler((Context) this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureFlutterEngine$lambda$1(Task task) {
        String token;
        Intrinsics.checkNotNullParameter(task, "task");
        if (!task.isSuccessful()) {
            Log.w(TAG, "Firebase getInstanceId failed", task.getException());
            return;
        }
        InstanceIdResult instanceIdResult = (InstanceIdResult) task.getResult();
        if (instanceIdResult == null || (token = instanceIdResult.getToken()) == null) {
            return;
        }
        Log.d(OreFirebaseMessagingService.INSTANCE.getTAG(), "Adobe - FCM push identifier: " + token);
        MobileCore.setPushIdentifier(token);
    }

    private final void setUpExtensionHandler(FlutterEngine flutterEngine) {
        new MethodChannel(flutterEngine.getDartExecutor().getBinaryMessenger(), this.channel).setMethodCallHandler(new MethodChannel.MethodCallHandler() { // from class: com.disney.myaulanimobile_goo.MainActivity$$ExternalSyntheticLambda2
            public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
                MainActivity.setUpExtensionHandler$lambda$5(this.f$0, methodCall, result);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final void setUpExtensionHandler$lambda$5(final MainActivity mainActivity, MethodCall methodCall, MethodChannel.Result result) {
        String str;
        Intrinsics.checkNotNullParameter(methodCall, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        String str2 = methodCall.method;
        if (str2 != null) {
            switch (str2.hashCode()) {
                case -2077544392:
                    if (str2.equals("disney.flutter.app.restart_app")) {
                        Activity activity = mainActivity.getActivity();
                        Intent launchIntentForPackage = activity.getPackageManager().getLaunchIntentForPackage(activity.getPackageName());
                        if (launchIntentForPackage != null) {
                            launchIntentForPackage.addFlags(268468224);
                        }
                        activity.startActivity(launchIntentForPackage);
                        Runtime.getRuntime().exit(0);
                        result.success((Object) null);
                        return;
                    }
                    break;
                case -1851126864:
                    if (str2.equals("disney.flutter.app.getQRDestination")) {
                        mainActivity.getQRDestination(result);
                        return;
                    }
                    break;
                case -1760428074:
                    if (str2.equals("disney.flutter.app.end_automatic_pass_suppression")) {
                        result.success(false);
                        return;
                    }
                    break;
                case -1522272845:
                    if (str2.equals("disney.flutter.app.general_settings")) {
                        mainActivity.openCameraSettings();
                        return;
                    }
                    break;
                case -457944798:
                    if (str2.equals("disney.flutter.app.request_automatic_pass_suppression")) {
                        result.success(false);
                        return;
                    }
                    break;
                case -16397227:
                    if (str2.equals("disney.flutter.app.destination")) {
                        mainActivity.getNotificationValue(result);
                        return;
                    }
                    break;
                case 114152978:
                    if (str2.equals("disney.flutter.app.camera_was_denied")) {
                        result.success(Boolean.valueOf(mainActivity.isCameraPermanentlyDenied()));
                        return;
                    }
                    break;
                case 385404007:
                    if (str2.equals("disney.flutter.app.request_in_app_review")) {
                        final ReviewManager reviewManagerCreate = ReviewManagerFactory.create(mainActivity.getContext());
                        Intrinsics.checkNotNullExpressionValue(reviewManagerCreate, "create(...)");
                        Task taskRequestReviewFlow = reviewManagerCreate.requestReviewFlow();
                        Intrinsics.checkNotNullExpressionValue(taskRequestReviewFlow, "requestReviewFlow(...)");
                        taskRequestReviewFlow.addOnCompleteListener(new OnCompleteListener() { // from class: com.disney.myaulanimobile_goo.MainActivity$$ExternalSyntheticLambda3
                            public final void onComplete(Task task) {
                                MainActivity.setUpExtensionHandler$lambda$5$lambda$3(reviewManagerCreate, mainActivity, task);
                            }
                        });
                        result.success((Object) null);
                        return;
                    }
                    break;
                case 443412000:
                    if (str2.equals("disney.flutter.app.has_email_app")) {
                        mainActivity.verifyHasEmailApp(result);
                        return;
                    }
                    break;
                case 1006067975:
                    if (str2.equals("disney.flutter.app.get_adobe_token")) {
                        String token = FirebaseInstanceId.getInstance().getToken();
                        if (token == null) {
                            token = "";
                        }
                        result.success(token);
                        return;
                    }
                    break;
                case 1284078193:
                    if (str2.equals("disney.flutter.app.notifications_enabled")) {
                        mainActivity.areNotificationsEnabled(result);
                        return;
                    }
                    break;
                case 1656123708:
                    if (str2.equals("disney.flutter.app.settings")) {
                        Boolean bool = (Boolean) methodCall.argument("isForNFC");
                        mainActivity.openSettings(bool != null ? bool.booleanValue() : false);
                        result.success(false);
                        return;
                    }
                    break;
                case 1920551692:
                    if (str2.equals("disney.flutter.app.launch")) {
                        mainActivity.openUrl(methodCall, result);
                        return;
                    }
                    break;
                case 2089138529:
                    if (str2.equals("disney.flutter.app.close_app")) {
                        mainActivity.getActivity().finishAndRemoveTask();
                        return;
                    }
                    break;
                case 2127876514:
                    if (str2.equals("disney.flutter.app.open_email_app")) {
                        String str3 = (String) methodCall.argument("recipientEmail");
                        String str4 = (String) methodCall.argument("emailSubject");
                        String str5 = str3;
                        if (str5 == null || str5.length() == 0 || (str = str4) == null || str.length() == 0) {
                            result.error("INVALID_ARGUMENTS", "Recipient email not provided.", (Object) null);
                            return;
                        } else {
                            mainActivity.canOpenEmailApp(str3, str4);
                            result.success(true);
                            return;
                        }
                    }
                    break;
            }
        }
        result.notImplemented();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpExtensionHandler$lambda$5$lambda$3(ReviewManager reviewManager, MainActivity mainActivity, Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (task.isSuccessful()) {
            Task taskLaunchReviewFlow = reviewManager.launchReviewFlow(mainActivity.getActivity(), (ReviewInfo) task.getResult());
            Intrinsics.checkNotNullExpressionValue(taskLaunchReviewFlow, "launchReviewFlow(...)");
            taskLaunchReviewFlow.addOnCompleteListener(new OnCompleteListener() { // from class: com.disney.myaulanimobile_goo.MainActivity$$ExternalSyntheticLambda0
                public final void onComplete(Task task2) {
                    Intrinsics.checkNotNullParameter(task2, "<unused var>");
                }
            });
        }
    }

    private final boolean isCameraPermanentlyDenied() {
        return getActivity().shouldShowRequestPermissionRationale("android.permission.CAMERA");
    }

    private final void areNotificationsEnabled(MethodChannel.Result result) {
        Object systemService = getContext().getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        if (!notificationManager.areNotificationsEnabled()) {
            result.success(false);
        }
        Iterator<NotificationChannel> it = notificationManager.getNotificationChannels().iterator();
        while (it.hasNext()) {
            if (it.next().getImportance() == 0) {
                result.success(false);
            }
        }
        result.success(true);
    }

    private final void verifyHasEmailApp(MethodChannel.Result result) {
        List<ResolveInfo> listQueryIntentActivities;
        PackageManager packageManager = getApplicationContext().getPackageManager();
        if (Build.VERSION.SDK_INT >= 33) {
            listQueryIntentActivities = packageManager.queryIntentActivities(getIntent(), PackageManager.ResolveInfoFlags.of(65536L));
        } else {
            listQueryIntentActivities = packageManager.queryIntentActivities(getIntent(), ArrayPool.STANDARD_BUFFER_SIZE_BYTES);
        }
        Intrinsics.checkNotNull(listQueryIntentActivities);
        result.success(Boolean.valueOf(listQueryIntentActivities.size() > 0));
    }

    private final void canOpenEmailApp(String recipientEmail, String emailSubject) {
        startActivity(new Intent("android.intent.action.SENDTO", Uri.parse("mailto:" + recipientEmail + "?subject=" + emailSubject)));
    }

    static /* synthetic */ void openSettings$default(MainActivity mainActivity, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        mainActivity.openSettings(z);
    }

    private final void openSettings(boolean isForNFC) {
        Intent intent = new Intent();
        if (!isForNFC) {
            intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
        } else {
            intent.setAction("android.settings.NFC_SETTINGS");
        }
        intent.addFlags(268435456);
        intent.putExtra("app_package", getPackageName());
        intent.putExtra("app_uid", getApplicationInfo().uid);
        intent.putExtra("android.provider.extra.APP_PACKAGE", getPackageName());
        startActivity(intent);
    }

    private final void openCameraSettings() {
        Intent intent = new Intent();
        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.addFlags(268435456);
        intent.addFlags(1073741824);
        intent.addFlags(8388608);
        intent.setData(Uri.fromParts("package", getActivity().getPackageName(), null));
        startActivity(intent);
    }

    private final void openUrl(MethodCall call, MethodChannel.Result result) {
        String str = (String) call.argument("url");
        if (Intrinsics.areEqual(call.argument("strictlyExternalBrowser"), true)) {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
            result.success((Object) null);
            return;
        }
        getActivity();
        if (str != null) {
            CustomTabsIntent customTabsIntentBuild = new CustomTabsIntent.Builder().build();
            Intrinsics.checkNotNullExpressionValue(customTabsIntentBuild, "build(...)");
            customTabsIntentBuild.launchUrl(getActivity(), Uri.parse(str));
        }
        result.success((Object) null);
    }

    private final JSONObject parseUriFromDestination(String url) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            String strDecode = Uri.decode(url);
            if (!Intrinsics.areEqual(Uri.parse(strDecode).getHost(), "digital_key") && !Intrinsics.areEqual(Uri.parse(strDecode).getLastPathSegment(), "digital_key") && !Intrinsics.areEqual(Uri.parse(strDecode).getHost(), "aulani-resort-app") && !Intrinsics.areEqual(Uri.parse(strDecode).getLastPathSegment(), "aulani-resort-app")) {
                if (!Intrinsics.areEqual(Uri.parse(strDecode).getHost(), "selfencode") && !Intrinsics.areEqual(Uri.parse(strDecode).getLastPathSegment(), "selfencode")) {
                    jSONObject.put(OreFirebaseMessagingService.ORE_ROUTING, String.valueOf(Uri.parse(strDecode).getQueryParameter("OreRouting")));
                    return jSONObject;
                }
                jSONObject2.put(OreFirebaseMessagingService.ORE_ROUTING, "{'destination': {'destinationType': 'inapprouting', 'url': '" + url + "'}}");
                return jSONObject2;
            }
            jSONObject2.put(OreFirebaseMessagingService.ORE_ROUTING, "{'destination': {'destinationType': 'digitalkey'}}");
            return jSONObject2;
        } catch (Exception unused) {
            return jSONObject;
        }
    }

    private final void handleTracking() {
        String string;
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        JSONObject uriFromDestination = parseUriFromDestination(intent.getDataString());
        if (uriFromDestination.has(OreFirebaseMessagingService.ORE_ROUTING) && (string = uriFromDestination.getString(OreFirebaseMessagingService.ORE_ROUTING)) != null && string.length() != 0) {
            getActivity().getIntent().putExtra(QR_PAYLOAD, uriFromDestination.getString(OreFirebaseMessagingService.ORE_ROUTING));
            return;
        }
        Bundle extras = intent.getExtras();
        if (extras != null) {
            try {
                String string2 = extras.getString("_dId");
                String string3 = extras.getString("_mId");
                String string4 = extras.getString("mobileEventName");
                String string5 = extras.getString("sendingSystem");
                boolean z = string5 != null && Intrinsics.areEqual(string5, "ACC");
                HashMap map = new HashMap();
                if (string2 != null && string3 != null) {
                    map.put("deliveryId", string2);
                    map.put("broadlogId", string3);
                    map.put("action", AdobeNotificationTrackingHelper.ACTION_CLICKED);
                    String str = "tracking";
                    MobileCore.trackAction(z ? "tracking" : "trackingACC", map);
                    map.put("action", AdobeNotificationTrackingHelper.ACTION_OPENED);
                    if (!z) {
                        str = "trackingACC";
                    }
                    MobileCore.trackAction(str, map);
                    if (z) {
                        map.put("_dId", string2);
                        map.put("_mId", string3);
                        CampaignClassic.trackNotificationClick(map);
                        CampaignClassic.trackNotificationReceive(map);
                    }
                    if (string4 != null) {
                        MobileCore.trackAction(string4, MapsKt.emptyMap());
                    }
                }
                Log.d(TAG, "Notification tracked");
            } catch (Exception e) {
                Log.e(TAG, "Notification parsing failed: " + e.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final JSONObject tagBranchLinkIfNeeded(JSONObject payload) throws JSONException {
        if (payload.has(OreFirebaseMessagingService.DESTINATION)) {
            JSONObject jSONObjectOptJSONObject = payload.optJSONObject(OreFirebaseMessagingService.DESTINATION);
            String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("url") : null;
            String str = strOptString;
            if (str != null && str.length() != 0 && (StringsKt.contains$default(str, "test-app.link", false, 2, (Object) null) || StringsKt.contains$default(str, "app.link", false, 2, (Object) null) || StringsKt.contains$default(str, "qr.disneyaulani.com", false, 2, (Object) null))) {
                payload.put("_isBranchLink", true);
                payload.put("_branchUrl", strOptString);
            }
        }
        return payload;
    }

    private final void getNotificationValue(MethodChannel.Result result) {
        String string;
        Bundle extras;
        String string2;
        String string3;
        Bundle extras2;
        Bundle extras3;
        Bundle extras4;
        try {
            Intent intent = getActivity().getIntent();
            String string4 = (intent == null || (extras4 = intent.getExtras()) == null) ? null : extras4.getString(OreFirebaseMessagingService.NOTIFICATION_PAYLOAD);
            if (string4 == null) {
                Intent intent2 = getActivity().getIntent();
                if (intent2 != null && (extras = intent2.getExtras()) != null && (string2 = extras.getString(OreFirebaseMessagingService.ORE_ROUTING)) != null) {
                    JSONObject jSONObject = new JSONObject(string2);
                    Intent intent3 = getActivity().getIntent();
                    String string5 = (intent3 == null || (extras3 = intent3.getExtras()) == null) ? null : extras3.getString(OreFirebaseMessagingService.CMP_TEXT);
                    if (string5 != null) {
                        string5.length();
                    }
                    Intent intent4 = getActivity().getIntent();
                    jSONObject.put(OreFirebaseMessagingService.CMP_TEXT, (intent4 == null || (extras2 = intent4.getExtras()) == null) ? null : extras2.getString(OreFirebaseMessagingService.CMP_TEXT));
                    if (jSONObject instanceof JSONObject) {
                        string3 = JSONObjectInstrumentation.toString(jSONObject);
                    } else {
                        string3 = jSONObject.toString();
                    }
                    result.success(string3);
                    return;
                }
                MainActivity mainActivity = this;
                result.success((Object) null);
                return;
            }
            JSONObject jSONObjectTagBranchLinkIfNeeded = tagBranchLinkIfNeeded(new JSONObject(string4));
            clearIntent();
            if (jSONObjectTagBranchLinkIfNeeded instanceof JSONObject) {
                JSONObject jSONObject2 = jSONObjectTagBranchLinkIfNeeded;
                string = JSONObjectInstrumentation.toString(jSONObjectTagBranchLinkIfNeeded);
            } else {
                string = jSONObjectTagBranchLinkIfNeeded.toString();
            }
            result.success(string);
        } catch (Exception unused) {
            result.error("PayLoad error", "Payload is not correctly formed", (Object) null);
        }
    }

    private final void getQRDestination(MethodChannel.Result result) {
        String string;
        Bundle extras;
        try {
            Intent intent = getActivity().getIntent();
            String string2 = (intent == null || (extras = intent.getExtras()) == null) ? null : extras.getString(QR_PAYLOAD);
            if (string2 != null) {
                JSONObject jSONObject = new JSONObject(string2);
                clearIntent();
                if (jSONObject instanceof JSONObject) {
                    string = JSONObjectInstrumentation.toString(jSONObject);
                } else {
                    string = jSONObject.toString();
                }
                result.success(string);
                return;
            }
            result.success("{}");
        } catch (Exception unused) {
            result.error("QR PayLoad error", "Payload for QR redirection is not correctly formed", (Object) null);
        }
    }

    private final void checkBlueToothPermission() {
        if (ContextCompat.checkSelfPermission(getActivity(), "android.permission.BLUETOOTH_SCAN") == 0 && ContextCompat.checkSelfPermission(getActivity(), "android.permission.BLUETOOTH_CONNECT") == 0 && ContextCompat.checkSelfPermission(getActivity(), "android.permission.BLUETOOTH_ADVERTISE") == 0) {
            return;
        }
        ActivityCompat.requestPermissions(getActivity(), new String[]{"android.permission.BLUETOOTH_SCAN", "android.permission.BLUETOOTH_CONNECT", "android.permission.BLUETOOTH_ADVERTISE", "android.permission.BLUETOOTH", "android.permission.BLUETOOTH_ADMIN"}, ConstantsKt.REQUEST_LOCATION_RESULT_CODE);
    }

    protected void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        setIntent(intent);
        Uri data = intent.getData();
        if (data != null) {
            String string = data.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            String str = string;
            if (StringsKt.contains$default(str, "test-app.link", false, 2, (Object) null) || StringsKt.contains$default(str, "app.link", false, 2, (Object) null) || StringsKt.contains$default(str, "qr.disneyaulani.com", false, 2, (Object) null)) {
                intent.putExtra("branch_force_new_session", true);
            }
        }
    }

    private final void clearIntent() {
        getActivity().getIntent().replaceExtras(new Bundle());
        getActivity().getIntent().setAction("");
        getActivity().getIntent().setData(null);
        getActivity().getIntent().setFlags(0);
    }

    public void onListen(Object arguments, EventChannel.EventSink events) {
        this.eventListener = events;
    }

    public void onCancel(Object arguments) {
        this.eventListener = null;
    }

    protected void onResume() {
        super.onResume();
        handleTracking();
        if (Build.VERSION.SDK_INT >= 33) {
            registerReceiver(this.broadcastReceiver, new IntentFilter("disney.flutter.app.notifications"), 2);
        } else {
            registerReceiver(this.broadcastReceiver, new IntentFilter("disney.flutter.app.notifications"));
        }
        this.isFlutterActivityResumed = true;
    }

    protected void onDestroy() {
        unregisterReceiver(this.broadcastReceiver);
        super.onDestroy();
    }
}
