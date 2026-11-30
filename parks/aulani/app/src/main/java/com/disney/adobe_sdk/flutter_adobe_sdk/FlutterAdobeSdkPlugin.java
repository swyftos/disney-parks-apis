package com.disney.adobe_sdk.flutter_adobe_sdk;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.adobe.marketing.mobile.AdobeCallback;
import com.adobe.marketing.mobile.Analytics;
import com.adobe.marketing.mobile.Assurance;
import com.adobe.marketing.mobile.Campaign;
import com.adobe.marketing.mobile.CampaignClassic;
import com.adobe.marketing.mobile.Edge;
import com.adobe.marketing.mobile.EdgeCallback;
import com.adobe.marketing.mobile.EdgeEventHandle;
import com.adobe.marketing.mobile.ExperienceEvent;
import com.adobe.marketing.mobile.Lifecycle;
import com.adobe.marketing.mobile.LoggingMode;
import com.adobe.marketing.mobile.Messaging;
import com.adobe.marketing.mobile.MobileCore;
import com.adobe.marketing.mobile.Places;
import com.adobe.marketing.mobile.Signal;
import com.adobe.marketing.mobile.UserProfile;
import com.adobe.marketing.mobile.WrapperType;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.edge.consent.Consent;
import com.adobe.marketing.mobile.edge.identity.AuthenticatedState;
import com.adobe.marketing.mobile.edge.identity.Identity;
import com.adobe.marketing.mobile.edge.identity.IdentityItem;
import com.adobe.marketing.mobile.edge.identity.IdentityMap;
import com.disney.id.android.ui.IdentityActivity;
import com.disney.wdpro.digital_key_core.utils.ButtonStyle;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: FlutterAdobeSdkPlugin.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 +2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001+B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0002J.\u0010\u0016\u001a\u00020\u000f2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u000b2\u0010\b\u0002\u0010\u0018\u001a\n\u0018\u00010\u0019j\u0004\u0018\u0001`\u001a2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\b\u0010\u001b\u001a\u00020\u001cH\u0002J\u0018\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0016\u0010\u001f\u001a\u00020\u000f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000f0!H\u0002J\u0010\u0010\"\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020$H\u0016J\u0010\u0010%\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020$H\u0016J\u0010\u0010&\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020'H\u0016J\b\u0010(\u001a\u00020\u000fH\u0016J\u0010\u0010)\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020'H\u0016J\b\u0010*\u001a\u00020\u000fH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/disney/adobe_sdk/flutter_adobe_sdk/FlutterAdobeSdkPlugin;", "Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "Lio/flutter/embedding/engine/plugins/activity/ActivityAware;", "<init>", "()V", "channel", "Lio/flutter/plugin/common/MethodChannel;", "flutterActivity", "Landroid/app/Activity;", "globalFireBaseToken", "", "context", "Landroid/content/Context;", "onMethodCall", "", "call", "Lio/flutter/plugin/common/MethodCall;", "result", "Lio/flutter/plugin/common/MethodChannel$Result;", "checkStatus", "", "handleError", "errorMessage", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "askForPushNotificationPermission", "", "initSdk", "appId", "runOnUiThread", "run", "Lkotlin/Function0;", "onAttachedToEngine", "binding", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "onDetachedFromEngine", "onAttachedToActivity", "Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;", "onDetachedFromActivityForConfigChanges", "onReattachedToActivityForConfigChanges", "onDetachedFromActivity", "Companion", "flutter_adobe_sdk_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class FlutterAdobeSdkPlugin implements MethodChannel.MethodCallHandler, FlutterPlugin, ActivityAware {
    private MethodChannel channel;
    private Context context;
    private Activity flutterActivity;
    private String globalFireBaseToken = "";
    private static final AdobeLifecycleCallbacks adobeLifecycleCallbacks = new AdobeLifecycleCallbacks();
    private static final String TAG = "FlutterAdobeSdkPlugin";

    /* JADX INFO: compiled from: FlutterAdobeSdkPlugin.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Method.values().length];
            try {
                iArr[Method.CheckStatus.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Method.ResetIdentities.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Method.CollectPii.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Method.SyncAdobeCampaignClassic.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Method.SendIdentityMapEvent.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Method.InitSdk.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Method.SetLinkageFields.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[Method.ClearLinkageFields.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[Method.AskForPushNotificationPermission.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public void onDetachedFromActivity() {
    }

    public void onDetachedFromActivityForConfigChanges() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onMethodCall(MethodCall call, MethodChannel.Result result) throws NoWhenBranchMatchedException {
        Exception exc;
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        try {
            try {
                Method.Companion companion = Method.INSTANCE;
                String str = call.method;
                Intrinsics.checkNotNullExpressionValue(str, "method");
                Method methodFromMethodName = companion.fromMethodName(str);
                String str2 = "";
                try {
                    try {
                        switch (WhenMappings.$EnumSwitchMapping$0[methodFromMethodName.ordinal()]) {
                            case 1:
                                result.success(Integer.valueOf(checkStatus()));
                                return;
                            case 2:
                                MobileCore.resetIdentities();
                                result.success((Object) null);
                                return;
                            case 3:
                                Map map = (Map) call.argument(Keys.INSTANCE.getPII());
                                if (map != null) {
                                    MobileCore.collectPii(map);
                                    result.success((Object) null);
                                    return;
                                } else {
                                    result.error(Keys.INSTANCE.getCHANNEL_ID_ADOBE_SDK() + "-CollectPii", "Invalid PII to be collected", (Object) null);
                                    return;
                                }
                            case 4:
                                String str3 = (String) call.argument(Keys.INSTANCE.getSWID());
                                if (str3 == null) {
                                    str3 = "";
                                }
                                String str4 = (String) call.argument(Keys.INSTANCE.getACS_SUBSCRIBED_LISTS());
                                if (str4 == null) {
                                    str4 = "";
                                }
                                HashMap map2 = new HashMap();
                                map2.put("SWID", str3);
                                map2.put("acsSubscribedLists", str4);
                                Log.d("AdobeRegisterDevice", str4);
                                if (!TextUtils.isEmpty(this.globalFireBaseToken)) {
                                    String str5 = this.globalFireBaseToken;
                                    if (str5 != null) {
                                        str2 = str5;
                                    }
                                    CampaignClassic.registerDevice(str2, str3, map2);
                                }
                                result.success((Object) null);
                                return;
                            case 5:
                                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                                objectRef.element = "";
                                final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                                objectRef2.element = "";
                                final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                                objectRef3.element = "";
                                final Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
                                objectRef4.element = "";
                                final Ref.ObjectRef objectRef5 = new Ref.ObjectRef();
                                objectRef5.element = "";
                                String str6 = (String) call.argument(Keys.INSTANCE.getSWID());
                                if (str6 != null) {
                                    objectRef.element = str6;
                                }
                                String str7 = (String) call.argument(Keys.INSTANCE.getIS_LOGGED_IN());
                                if (str7 != null) {
                                    objectRef2.element = str7;
                                }
                                String str8 = (String) call.argument(Keys.INSTANCE.getAPP_ID());
                                if (str8 != null) {
                                    objectRef3.element = str8;
                                }
                                String str9 = (String) call.argument(Keys.INSTANCE.getDATA_SET_IDENTIFIER());
                                if (str9 != null) {
                                    objectRef4.element = str9;
                                }
                                String str10 = (String) call.argument(Keys.INSTANCE.getACS_SUBSCRIBED_LISTS());
                                if (str10 != null) {
                                    objectRef5.element = str10;
                                }
                                Identity.getExperienceCloudId(new AdobeCallback<String>() { // from class: com.disney.adobe_sdk.flutter_adobe_sdk.FlutterAdobeSdkPlugin.onMethodCall.9
                                    @Override // com.adobe.marketing.mobile.AdobeCallback
                                    public void call(String p0) {
                                        if (p0 != null) {
                                            AuthenticatedState authenticatedState = Intrinsics.areEqual(objectRef2.element, "true") ? AuthenticatedState.AUTHENTICATED : AuthenticatedState.LOGGED_OUT;
                                            IdentityItem identityItem = new IdentityItem((String) objectRef.element, authenticatedState, false);
                                            IdentityItem identityItem2 = new IdentityItem(p0, authenticatedState, false);
                                            IdentityMap identityMap = new IdentityMap();
                                            identityMap.addItem(identityItem, "SWID");
                                            identityMap.addItem(identityItem2, "ECID");
                                            Identity.updateIdentities(identityMap);
                                            HashMap map3 = new HashMap();
                                            HashMap map4 = new HashMap();
                                            HashMap map5 = map4;
                                            map5.put("id", objectRef.element);
                                            map5.put(ButtonStyle.PRIMARY, false);
                                            map5.put("authenticatedState", authenticatedState.getName());
                                            HashMap map6 = new HashMap();
                                            HashMap map7 = map6;
                                            map7.put("id", p0);
                                            map7.put(ButtonStyle.PRIMARY, false);
                                            map7.put("authenticatedState", authenticatedState.getName());
                                            HashMap map8 = map3;
                                            map8.put("ECID", new HashMap[]{map6});
                                            map8.put("SWID", new HashMap[]{map4});
                                            Log.d("ECID", map6.toString());
                                            Log.d("SWID", map4.toString());
                                            HashMap map9 = new HashMap();
                                            HashMap map10 = map9;
                                            map10.put("platform", "fcm");
                                            map10.put("appID", objectRef3.element);
                                            map10.put("token", this.globalFireBaseToken);
                                            HashMap map11 = new HashMap();
                                            HashMap map12 = map11;
                                            map12.put("id", p0);
                                            HashMap map13 = new HashMap();
                                            map13.put("code", "ECID");
                                            map12.put("namespace", map13);
                                            map12.put("authenticatedState", authenticatedState.getName());
                                            map10.put(IdentityActivity.ROOT_VIEW_DESCRIPTION, map11);
                                            Log.d("pushNotificationDetailsJson", map9.toString());
                                            final HashMap map14 = new HashMap();
                                            HashMap map15 = map14;
                                            map15.put("identityMap", map3);
                                            if (Intrinsics.areEqual(objectRef2.element, "true")) {
                                                map15.put("eventType", "authLogin");
                                            } else {
                                                map15.put("eventType", "authLogout");
                                            }
                                            map15.put("pushNotificationDetails", new HashMap[]{map9});
                                            Edge.sendEvent(new ExperienceEvent.Builder().setXdmSchema(map15, (String) objectRef4.element).build(), new EdgeCallback() { // from class: com.disney.adobe_sdk.flutter_adobe_sdk.FlutterAdobeSdkPlugin$onMethodCall$9$call$1
                                                @Override // com.adobe.marketing.mobile.EdgeCallback
                                                public void onComplete(List<EdgeEventHandle> p1) {
                                                    Log.d("Send XDM onComplete", map14.toString());
                                                    if (p1 != null) {
                                                        for (EdgeEventHandle edgeEventHandle : p1) {
                                                            Log.d("Send XDM onComplete MutableList " + edgeEventHandle, edgeEventHandle.toString());
                                                        }
                                                    }
                                                }
                                            });
                                            HashMap map16 = new HashMap();
                                            map16.put("SWID", Intrinsics.areEqual(objectRef2.element, "true") ? (String) objectRef.element : "SWIDNotPassed");
                                            map16.put("acsSubscribedLists", objectRef5.element);
                                            Log.d("AdobeRegisterDevice", (String) objectRef5.element);
                                            if (TextUtils.isEmpty(this.globalFireBaseToken)) {
                                                return;
                                            }
                                            String str11 = this.globalFireBaseToken;
                                            if (str11 == null) {
                                                str11 = "";
                                            }
                                            CampaignClassic.registerDevice(str11, Intrinsics.areEqual(objectRef2.element, "true") ? (String) objectRef.element : "SWIDNotPassed", map16);
                                        }
                                    }
                                });
                                result.success((Object) null);
                                return;
                            case 6:
                                String str11 = (String) call.argument(Keys.INSTANCE.getFIRE_BASE_TOKEN());
                                if (str11 != null) {
                                    this.globalFireBaseToken = str11;
                                }
                                String str12 = (String) call.argument(Keys.INSTANCE.getAPP_ID());
                                if (str12 != null) {
                                    initSdk(str12, result);
                                    return;
                                } else {
                                    result.error(Keys.INSTANCE.getCHANNEL_ID_ADOBE_SDK() + "-InitSdk", "Invalid appId to initialize", (Object) null);
                                    return;
                                }
                            case OTResponseCode.CORRUPTED_DATA_RESPONSE /* 7 */:
                                Map map3 = (Map) call.argument(Keys.INSTANCE.getLINKAGE_FIELDS());
                                if (map3 != null) {
                                    Campaign.setLinkageFields(map3);
                                    result.success((Object) null);
                                    return;
                                } else {
                                    result.error(Keys.INSTANCE.getCHANNEL_ID_ADOBE_SDK() + "-SetLinkageFields", "Invalid Linkage Fields to be set", (Object) null);
                                    return;
                                }
                            case 8:
                                Campaign.resetLinkageFields();
                                MobileCore.collectPii(MapsKt.mapOf(new Pair[]{TuplesKt.to("userKey", (Object) null), TuplesKt.to("pushPlatform", "fcm"), TuplesKt.to("cusSWID", (Object) null), TuplesKt.to("cusListSubscribe", "")}));
                                result.success((Object) null);
                                return;
                            case OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA /* 9 */:
                                result.success(Boolean.valueOf(askForPushNotificationPermission()));
                                return;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                    } catch (Exception e) {
                        e = e;
                    }
                } catch (Exception e2) {
                    exc = e2;
                }
            } catch (NoSuchElementException unused) {
                result.notImplemented();
                return;
            }
        } catch (Exception e3) {
            e = e3;
        }
        e = e3;
        exc = e;
        handleError(exc.getMessage(), exc, result);
    }

    private final int checkStatus() {
        if (MobileCore.getApplication() == null) {
            adobeLifecycleCallbacks.setStatus(AdobeSdkPluginStatus.NOT_INITIALIZED);
        }
        return adobeLifecycleCallbacks.getStatus().getIndex();
    }

    static /* synthetic */ void handleError$default(FlutterAdobeSdkPlugin flutterAdobeSdkPlugin, String str, Exception exc, MethodChannel.Result result, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            exc = null;
        }
        flutterAdobeSdkPlugin.handleError(str, exc, result);
    }

    private final void handleError(final String errorMessage, final Exception exception, final MethodChannel.Result result) {
        runOnUiThread(new Function0() { // from class: com.disney.adobe_sdk.flutter_adobe_sdk.FlutterAdobeSdkPlugin$$ExternalSyntheticLambda2
            public final Object invoke() {
                return FlutterAdobeSdkPlugin.handleError$lambda$11(result, exception, errorMessage);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleError$lambda$11(MethodChannel.Result result, Exception exc, String str) {
        String message;
        String str2 = TAG;
        if (exc != null && (message = exc.getMessage()) != null) {
            str = message;
        } else if (str == null) {
            str = "An unknown error has occurred in Flutter Adobe Sdk Plugin";
        }
        result.error(str2, str, (Object) null);
        return Unit.INSTANCE;
    }

    private final boolean askForPushNotificationPermission() {
        if (Build.VERSION.SDK_INT >= 33) {
            Context context = this.context;
            Activity activity = null;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            if (ContextCompat.checkSelfPermission(context, "android.permission.POST_NOTIFICATIONS") == -1) {
                Activity activity2 = this.flutterActivity;
                if (activity2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("flutterActivity");
                    activity2 = null;
                }
                if (ActivityCompat.shouldShowRequestPermissionRationale(activity2, "android.permission.POST_NOTIFICATIONS")) {
                    return true;
                }
                Activity activity3 = this.flutterActivity;
                if (activity3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("flutterActivity");
                } else {
                    activity = activity3;
                }
                activity.requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"}, 101);
            }
        }
        return false;
    }

    private final void initSdk(String appId, MethodChannel.Result result) {
        try {
            if (MobileCore.getApplication() == null) {
                throw new Exception("Context must be set before calling SDK methods");
            }
            MobileCore.setLogLevel(LoggingMode.WARNING);
            MobileCore.configureWithAppID(appId);
            List listListOf = CollectionsKt.listOf(new Class[]{Messaging.EXTENSION, Edge.EXTENSION, Assurance.EXTENSION, CampaignClassic.EXTENSION, Consent.EXTENSION, Identity.EXTENSION, com.adobe.marketing.mobile.Identity.EXTENSION, Places.EXTENSION, Lifecycle.EXTENSION, Signal.EXTENSION, Analytics.EXTENSION, Campaign.EXTENSION, UserProfile.EXTENSION});
            MobileCore.setWrapperType(WrapperType.FLUTTER);
            MobileCore.registerExtensions(listListOf, new AdobeCallback() { // from class: com.disney.adobe_sdk.flutter_adobe_sdk.FlutterAdobeSdkPlugin$$ExternalSyntheticLambda0
                @Override // com.adobe.marketing.mobile.AdobeCallback
                public final void call(Object obj) {
                    Log.d("AdobeSDK", "Adobe sdk started");
                }
            });
            adobeLifecycleCallbacks.setStatus(AdobeSdkPluginStatus.INITIALIZED);
            result.success((Object) null);
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            Log.e(TAG, message);
            result.error("Adobe-InvalidInitException", message, (Object) null);
        }
    }

    private final void runOnUiThread(final Function0<Unit> run) {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.disney.adobe_sdk.flutter_adobe_sdk.FlutterAdobeSdkPlugin$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                run.invoke();
            }
        });
    }

    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.channel = new MethodChannel(binding.getBinaryMessenger(), Keys.INSTANCE.getCHANNEL_ID_ADOBE_SDK());
        Context applicationContext = binding.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.context = applicationContext;
        Context applicationContext2 = binding.getApplicationContext();
        MethodChannel methodChannel = null;
        Application application = applicationContext2 instanceof Application ? (Application) applicationContext2 : null;
        if (application != null) {
            MobileCore.setApplication(application);
            application.registerActivityLifecycleCallbacks(adobeLifecycleCallbacks);
        }
        MethodChannel methodChannel2 = this.channel;
        if (methodChannel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("channel");
        } else {
            methodChannel = methodChannel2;
        }
        methodChannel.setMethodCallHandler(this);
    }

    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        MethodChannel methodChannel = this.channel;
        if (methodChannel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("channel");
            methodChannel = null;
        }
        methodChannel.setMethodCallHandler((MethodChannel.MethodCallHandler) null);
    }

    public void onAttachedToActivity(ActivityPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Activity activity = binding.getActivity();
        Intrinsics.checkNotNullExpressionValue(activity, "getActivity(...)");
        this.flutterActivity = activity;
    }

    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Activity activity = binding.getActivity();
        Intrinsics.checkNotNullExpressionValue(activity, "getActivity(...)");
        this.flutterActivity = activity;
    }
}
