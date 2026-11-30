package com.disney.flutter.oneid_flutter;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.internal.configuration.ConfigurationDownloader;
import com.disney.flutter.oneid_flutter.common.ConstantsKt;
import com.disney.flutter.oneid_flutter.common.GuestCallBackDelegate;
import com.disney.flutter.oneid_flutter.common.OneIdStateDelegate;
import com.disney.flutter.oneid_flutter.model.EventResult;
import com.disney.flutter.oneid_flutter.model.EventType;
import com.disney.flutter.oneid_flutter.model.OneIDConfiguration;
import com.disney.id.android.Config;
import com.disney.id.android.OneID;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.net.URL;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OneidFlutterPlugin.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000Ç\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000*\u0005\u0018\u001d #&\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+H\u0016J\u0012\u0010,\u001a\u00020)2\b\b\u0001\u0010-\u001a\u00020.H\u0016J\b\u0010/\u001a\u00020)H\u0016J\b\u00100\u001a\u00020)H\u0016J\u0012\u00101\u001a\u00020)2\b\b\u0001\u0010*\u001a\u00020.H\u0016J\u0010\u00102\u001a\u00020)2\u0006\u0010*\u001a\u00020+H\u0016J\u0012\u00103\u001a\u00020)2\b\u00104\u001a\u0004\u0018\u000105H\u0016J\u001c\u00106\u001a\u00020)2\b\u00104\u001a\u0004\u0018\u0001052\b\u00107\u001a\u0004\u0018\u00010\u000fH\u0016J\u001c\u00108\u001a\u00020)2\b\b\u0001\u00109\u001a\u00020:2\b\b\u0001\u0010;\u001a\u00020<H\u0016J2\u0010=\u001a\u00020)2\n\b\u0002\u0010>\u001a\u0004\u0018\u00010?2\u0010\b\u0002\u0010@\u001a\n\u0018\u00010Aj\u0004\u0018\u0001`B2\n\b\u0002\u0010;\u001a\u0004\u0018\u00010<H\u0002J\b\u0010C\u001a\u00020)H\u0007J\u0006\u0010D\u001a\u00020)J\u0018\u0010E\u001a\u00020)2\u0006\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020<H\u0002J\u0018\u0010F\u001a\u00020)2\u0006\u0010G\u001a\u00020\u00112\u0006\u0010;\u001a\u00020<H\u0002J\u0012\u0010H\u001a\u00020)2\b\b\u0001\u0010;\u001a\u00020<H\u0002J\u001c\u0010I\u001a\u00020)2\u0006\u0010J\u001a\u00020K2\n\b\u0002\u0010;\u001a\u0004\u0018\u00010<H\u0002J\u0012\u0010L\u001a\u00020)2\b\b\u0001\u0010;\u001a\u00020<H\u0002J\u0012\u0010M\u001a\u00020)2\b\b\u0001\u0010;\u001a\u00020<H\u0002JB\u0010N\u001a\u00020)2\u001a\u0010O\u001a\u0016\u0012\f\u0012\n\u0018\u00010Aj\u0004\u0018\u0001`B\u0012\u0004\u0012\u00020)0P2\b\b\u0002\u0010Q\u001a\u00020R2\u0012\u0010S\u001a\u000e\u0012\u0004\u0012\u00020T\u0012\u0004\u0012\u00020)0PH\u0002J\b\u0010U\u001a\u00020)H\u0002J\u0012\u0010V\u001a\u00020)2\b\b\u0001\u0010;\u001a\u00020<H\u0002J\u0010\u0010(\u001a\u00020)2\u0006\u0010\r\u001a\u00020\bH\u0002J\b\u0010W\u001a\u00020)H\u0002J\u0016\u0010X\u001a\u00020)2\f\u0010Y\u001a\b\u0012\u0004\u0012\u00020)0ZH\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0014R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001eR\u0010\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0004\n\u0002\u0010!R\u0010\u0010\"\u001a\u00020#X\u0082\u0004¢\u0006\u0004\n\u0002\u0010$R\u0010\u0010%\u001a\u00020&X\u0082\u0004¢\u0006\u0004\n\u0002\u0010'¨\u0006["}, d2 = {"Lcom/disney/flutter/oneid_flutter/OneidFlutterPlugin;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;", "Lio/flutter/embedding/engine/plugins/activity/ActivityAware;", "Lio/flutter/plugin/common/EventChannel$StreamHandler;", "<init>", "()V", "applicationContext", "Landroid/content/Context;", "channel", "Lio/flutter/plugin/common/MethodChannel;", "eventChannel", "Lio/flutter/plugin/common/EventChannel;", "context", "eventListener", "Lio/flutter/plugin/common/EventChannel$EventSink;", "oneIdConfiguration", "Lcom/disney/flutter/oneid_flutter/model/OneIDConfiguration;", "highTrustExpiration", "", "Ljava/lang/Long;", "stateCallback", "Lcom/disney/flutter/oneid_flutter/common/OneIdStateDelegate;", "launchProfileCallback", "com/disney/flutter/oneid_flutter/OneidFlutterPlugin$launchProfileCallback$1", "Lcom/disney/flutter/oneid_flutter/OneidFlutterPlugin$launchProfileCallback$1;", "guestCallBackData", "Lcom/disney/flutter/oneid_flutter/common/GuestCallBackDelegate;", "launchReauthCallback", "com/disney/flutter/oneid_flutter/OneidFlutterPlugin$launchReauthCallback$1", "Lcom/disney/flutter/oneid_flutter/OneidFlutterPlugin$launchReauthCallback$1;", "loginCallback", "com/disney/flutter/oneid_flutter/OneidFlutterPlugin$loginCallback$1", "Lcom/disney/flutter/oneid_flutter/OneidFlutterPlugin$loginCallback$1;", "registrationCallback", "com/disney/flutter/oneid_flutter/OneidFlutterPlugin$registrationCallback$1", "Lcom/disney/flutter/oneid_flutter/OneidFlutterPlugin$registrationCallback$1;", "delegateImplementation", "com/disney/flutter/oneid_flutter/OneidFlutterPlugin$delegateImplementation$1", "Lcom/disney/flutter/oneid_flutter/OneidFlutterPlugin$delegateImplementation$1;", "onAttachedToActivity", "", "binding", "Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;", "onAttachedToEngine", "flutterPluginBinding", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "onDetachedFromActivity", "onDetachedFromActivityForConfigChanges", "onDetachedFromEngine", "onReattachedToActivityForConfigChanges", "onCancel", "arguments", "", "onListen", "events", "onMethodCall", "call", "Lio/flutter/plugin/common/MethodCall;", "result", "Lio/flutter/plugin/common/MethodChannel$Result;", "handleError", "errorMessage", "", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "handleLogin", "handleLogOut", "initialize", "initDidSession", "oneIDConfiguration", ConstantsKt.CREATE_ACCOUNT, "createDidSessionAndStart", ConfigurationDownloader.CONFIG_CACHE_NAME, "Lcom/disney/id/android/Config;", "doLogin", ConstantsKt.ATTEMPT_LOGOUT, "getSessionData", "onError", "Lkotlin/Function1;", "serverUpdate", "", "callback", "Lcom/disney/flutter/oneid_flutter/model/EventResult;", "launchProfile", "launchReAuth", "onDetached", "runOnUiThread", "run", "Lkotlin/Function0;", "oneid_flutter_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class OneidFlutterPlugin implements FlutterPlugin, MethodChannel.MethodCallHandler, ActivityAware, EventChannel.StreamHandler {
    private Context applicationContext;
    private MethodChannel channel;
    private Context context;
    private EventChannel eventChannel;
    private EventChannel.EventSink eventListener;
    private GuestCallBackDelegate guestCallBackData;
    private Long highTrustExpiration;
    private OneIDConfiguration oneIdConfiguration;
    private OneIdStateDelegate stateCallback;
    private final OneidFlutterPlugin$launchProfileCallback$1 launchProfileCallback = new OneidFlutterPlugin$launchProfileCallback$1(this);
    private final OneidFlutterPlugin$launchReauthCallback$1 launchReauthCallback = new OneidFlutterPlugin$launchReauthCallback$1(this);
    private final OneidFlutterPlugin$loginCallback$1 loginCallback = new OneidFlutterPlugin$loginCallback$1(this);
    private final OneidFlutterPlugin$registrationCallback$1 registrationCallback = new OneidFlutterPlugin$registrationCallback$1(this);
    private final OneidFlutterPlugin$delegateImplementation$1 delegateImplementation = new OneidFlutterPlugin$delegateImplementation$1(this);

    /* JADX INFO: compiled from: OneidFlutterPlugin.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Method.values().length];
            try {
                iArr[Method.CreateAccount.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Method.GetSessionData.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Method.Initialize.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Method.IsLowTrust.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Method.IsLoggedIn.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Method.LaunchProfile.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Method.Login.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[Method.Logout.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public void onAttachedToActivity(ActivityPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Log.d(ConstantsKt.ONE_ID_TAG, "onAttachedToActivity");
        Activity activity = binding.getActivity();
        Intrinsics.checkNotNullExpressionValue(activity, "getActivity(...)");
        onAttachedToActivity(activity);
    }

    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        Intrinsics.checkNotNullParameter(flutterPluginBinding, "flutterPluginBinding");
        Log.d(ConstantsKt.ONE_ID_TAG, "onAttachedToEngine");
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), OneidFlutterPluginKt.ONE_ID_CHANNEL);
        this.channel = methodChannel;
        methodChannel.setMethodCallHandler(this);
        Context applicationContext = flutterPluginBinding.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.applicationContext = applicationContext;
        EventChannel eventChannel = new EventChannel(flutterPluginBinding.getBinaryMessenger(), OneidFlutterPluginKt.ONE_ID_EVENT_CHANNEL);
        this.eventChannel = eventChannel;
        eventChannel.setStreamHandler(this);
    }

    public void onDetachedFromActivity() {
        Log.d(ConstantsKt.ONE_ID_TAG, "onDetachedFromActivity");
        onDetached();
    }

    public void onDetachedFromActivityForConfigChanges() {
        Log.d(ConstantsKt.ONE_ID_TAG, "onDetachedFromActivityForConfigChanges");
        onDetached();
    }

    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Log.d(ConstantsKt.ONE_ID_TAG, "onDetachedFromEngine");
        onCancel(null);
        MethodChannel methodChannel = this.channel;
        if (methodChannel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("channel");
            methodChannel = null;
        }
        methodChannel.setMethodCallHandler((MethodChannel.MethodCallHandler) null);
        onDetached();
    }

    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Log.d(ConstantsKt.ONE_ID_TAG, "onReattachedToActivityForConfigChanges");
        Activity activity = binding.getActivity();
        Intrinsics.checkNotNullExpressionValue(activity, "getActivity(...)");
        onAttachedToActivity(activity);
    }

    public void onCancel(Object arguments) {
        this.eventListener = null;
    }

    public void onListen(Object arguments, EventChannel.EventSink events) {
        this.eventListener = events;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public void onMethodCall(MethodCall call, final MethodChannel.Result result) throws NoWhenBranchMatchedException {
        Object obj;
        Exception exc;
        Object obj2;
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        try {
            Method.Companion companion = Method.INSTANCE;
            String str = call.method;
            Intrinsics.checkNotNullExpressionValue(str, "method");
            Method methodFromMethodName = companion.fromMethodName(str);
            int[] iArr = WhenMappings.$EnumSwitchMapping$0;
            try {
                try {
                    switch (iArr[methodFromMethodName.ordinal()]) {
                        case 1:
                            createAccount(result);
                            return;
                        case 2:
                            getSessionData$default(this, new Function1() { // from class: com.disney.flutter.oneid_flutter.OneidFlutterPlugin$$ExternalSyntheticLambda0
                                public final Object invoke(Object obj3) {
                                    return OneidFlutterPlugin.onMethodCall$lambda$0(this.f$0, result, (Exception) obj3);
                                }
                            }, false, new Function1() { // from class: com.disney.flutter.oneid_flutter.OneidFlutterPlugin$$ExternalSyntheticLambda2
                                public final Object invoke(Object obj3) {
                                    return OneidFlutterPlugin.onMethodCall$lambda$2(this.f$0, result, (EventResult) obj3);
                                }
                            }, 2, null);
                            return;
                        case 3:
                            initialize(call, result);
                            return;
                        case 4:
                            result.success(Boolean.valueOf(OneID.INSTANCE.shared().isLowTrust()));
                            return;
                        case 5:
                            result.success(Boolean.valueOf(OneID.INSTANCE.shared().isLoggedIn()));
                            return;
                        case 6:
                            launchProfile();
                            return;
                        case OTResponseCode.CORRUPTED_DATA_RESPONSE /* 7 */:
                            if (OneID.INSTANCE.shared().isLoggedIn()) {
                                launchReAuth(result);
                                return;
                            } else {
                                doLogin(result);
                                return;
                            }
                        case 8:
                            doLogout(result);
                            return;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                } catch (Exception e) {
                    exc = e;
                    obj2 = this;
                }
            } catch (Exception e2) {
                e = e2;
                obj = iArr;
            }
        } catch (Exception e3) {
            e = e3;
            obj = this;
        }
        e = e3;
        obj = this;
        exc = e;
        obj2 = obj;
        handleError$default(obj2, null, exc, result, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onMethodCall$lambda$0(OneidFlutterPlugin oneidFlutterPlugin, MethodChannel.Result result, Exception exc) {
        handleError$default(oneidFlutterPlugin, null, exc, result, 1, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onMethodCall$lambda$2(OneidFlutterPlugin oneidFlutterPlugin, final MethodChannel.Result result, final EventResult eventResult) {
        Intrinsics.checkNotNullParameter(eventResult, "it");
        oneidFlutterPlugin.runOnUiThread(new Function0() { // from class: com.disney.flutter.oneid_flutter.OneidFlutterPlugin$$ExternalSyntheticLambda3
            public final Object invoke() {
                return OneidFlutterPlugin.onMethodCall$lambda$2$lambda$1(result, eventResult);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onMethodCall$lambda$2$lambda$1(MethodChannel.Result result, EventResult eventResult) {
        result.success(eventResult.serialize());
        return Unit.INSTANCE;
    }

    static /* synthetic */ void handleError$default(OneidFlutterPlugin oneidFlutterPlugin, String str, Exception exc, MethodChannel.Result result, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            exc = null;
        }
        if ((i & 4) != 0) {
            result = null;
        }
        oneidFlutterPlugin.handleError(str, exc, result);
    }

    private final void handleError(final String errorMessage, final Exception exception, final MethodChannel.Result result) {
        runOnUiThread(new Function0() { // from class: com.disney.flutter.oneid_flutter.OneidFlutterPlugin$$ExternalSyntheticLambda1
            public final Object invoke() {
                return OneidFlutterPlugin.handleError$lambda$3(result, exception, errorMessage, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleError$lambda$3(MethodChannel.Result result, Exception exc, String str, OneidFlutterPlugin oneidFlutterPlugin) {
        String message;
        String message2;
        if (result != null) {
            if (exc != null && (message2 = exc.getMessage()) != null) {
                str = message2;
            } else if (str == null) {
                str = "An unknown error has occurred in OneID Plugin";
            }
            result.error(ConstantsKt.ONE_ID_TAG, str, (Object) null);
        } else {
            EventChannel.EventSink eventSink = oneidFlutterPlugin.eventListener;
            if (eventSink != null) {
                if (exc != null && (message = exc.getMessage()) != null) {
                    str = message;
                } else if (str == null) {
                    str = "An unknown error has occurred in OneID Plugin";
                }
                eventSink.error(ConstantsKt.ONE_ID_TAG, str, (Object) null);
            }
        }
        return Unit.INSTANCE;
    }

    public final void handleLogin() {
        getSessionData$default(this, new Function1() { // from class: com.disney.flutter.oneid_flutter.OneidFlutterPlugin$$ExternalSyntheticLambda8
            public final Object invoke(Object obj) {
                return OneidFlutterPlugin.handleLogin$lambda$4(this.f$0, (Exception) obj);
            }
        }, false, new Function1() { // from class: com.disney.flutter.oneid_flutter.OneidFlutterPlugin$$ExternalSyntheticLambda9
            public final Object invoke(Object obj) {
                return OneidFlutterPlugin.handleLogin$lambda$6(this.f$0, (EventResult) obj);
            }
        }, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleLogin$lambda$4(OneidFlutterPlugin oneidFlutterPlugin, Exception exc) {
        handleError$default(oneidFlutterPlugin, null, exc, null, 5, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleLogin$lambda$6(final OneidFlutterPlugin oneidFlutterPlugin, final EventResult eventResult) {
        Intrinsics.checkNotNullParameter(eventResult, "it");
        oneidFlutterPlugin.runOnUiThread(new Function0() { // from class: com.disney.flutter.oneid_flutter.OneidFlutterPlugin$$ExternalSyntheticLambda10
            public final Object invoke() {
                return OneidFlutterPlugin.handleLogin$lambda$6$lambda$5(this.f$0, eventResult);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleLogin$lambda$6$lambda$5(OneidFlutterPlugin oneidFlutterPlugin, EventResult eventResult) {
        EventChannel.EventSink eventSink = oneidFlutterPlugin.eventListener;
        if (eventSink != null) {
            eventSink.success(eventResult.serialize());
        }
        return Unit.INSTANCE;
    }

    public final void handleLogOut() {
        EventChannel.EventSink eventSink = this.eventListener;
        if (eventSink != null) {
            eventSink.success(new EventResult(EventType.Logout, null, null, 6, null).serialize());
        }
    }

    private final void initialize(MethodCall call, MethodChannel.Result result) {
        Log.d(ConstantsKt.ONE_ID_TAG, "initialize");
        OneIDConfiguration oneIDConfigurationFromCall = OneIDConfiguration.INSTANCE.fromCall(call);
        if (oneIDConfigurationFromCall != null) {
            initDidSession(oneIDConfigurationFromCall, result);
        } else {
            handleError$default(this, ConstantsKt.MISSING_PARAMETERS, null, result, 2, null);
        }
    }

    private final void initDidSession(OneIDConfiguration oneIDConfiguration, MethodChannel.Result result) {
        OneID.Environment environment;
        String cssOverrideUrl;
        Log.d(ConstantsKt.ONE_ID_TAG, "initDidSession");
        this.oneIdConfiguration = oneIDConfiguration;
        if (oneIDConfiguration == null || (environment = oneIDConfiguration.getEnvironment()) == null) {
            environment = OneID.Environment.STG;
        }
        OneID.Environment environment2 = environment;
        String clientId = oneIDConfiguration.getClientId();
        OneIDConfiguration oneIDConfiguration2 = this.oneIdConfiguration;
        createDidSessionAndStart(new Config(environment2, clientId, Config.LANGUAGE_DEFAULT, (oneIDConfiguration2 == null || (cssOverrideUrl = oneIDConfiguration2.getCssOverrideUrl()) == null) ? null : new URL(cssOverrideUrl), null, 16, null), result);
    }

    private final void createAccount(MethodChannel.Result result) {
        try {
            Context context = this.context;
            if (context != null) {
                OneID.launchRegistration$default(OneID.INSTANCE.shared(), context, this.registrationCallback, null, 4, null);
            }
            result.success((Object) null);
        } catch (Exception unused) {
            handleError$default(this, "Null didSession found at createAccount", null, null, 6, null);
        }
    }

    static /* synthetic */ void createDidSessionAndStart$default(OneidFlutterPlugin oneidFlutterPlugin, Config config, MethodChannel.Result result, int i, Object obj) {
        if ((i & 2) != 0) {
            result = null;
        }
        oneidFlutterPlugin.createDidSessionAndStart(config, result);
    }

    private final void createDidSessionAndStart(Config config, final MethodChannel.Result result) {
        if (this.context == null) {
            handleError$default(this, "Null Context found at DidSession construction", null, null, 6, null);
            return;
        }
        this.stateCallback = new OneIdStateDelegate(new Function0() { // from class: com.disney.flutter.oneid_flutter.OneidFlutterPlugin$$ExternalSyntheticLambda6
            public final Object invoke() {
                return OneidFlutterPlugin.createDidSessionAndStart$lambda$11(result);
            }
        }, new Function0() { // from class: com.disney.flutter.oneid_flutter.OneidFlutterPlugin$$ExternalSyntheticLambda7
            public final Object invoke() {
                return OneidFlutterPlugin.createDidSessionAndStart$lambda$12(result);
            }
        });
        OneID.Companion companion = OneID.INSTANCE;
        OneidFlutterPlugin$delegateImplementation$1 oneidFlutterPlugin$delegateImplementation$1 = this.delegateImplementation;
        Context context = this.applicationContext;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("applicationContext");
            context = null;
        }
        OneID.Companion.initialize$default(companion, config, oneidFlutterPlugin$delegateImplementation$1, context, null, this.stateCallback, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createDidSessionAndStart$lambda$11(MethodChannel.Result result) {
        if (result != null) {
            result.success(true);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createDidSessionAndStart$lambda$12(MethodChannel.Result result) {
        if (result != null) {
            result.success(false);
        }
        return Unit.INSTANCE;
    }

    private final void doLogin(MethodChannel.Result result) {
        try {
            Context context = this.context;
            if (context != null) {
                OneID.launchLogin$default(OneID.INSTANCE.shared(), context, this.loginCallback, null, 4, null);
                result.success((Object) null);
            }
        } catch (Exception unused) {
            handleError$default(this, "Null didSession found at doLogin", null, null, 6, null);
        }
    }

    private final void doLogout(MethodChannel.Result result) {
        try {
            OneID.logout$default(OneID.INSTANCE.shared(), null, 1, null);
            this.highTrustExpiration = null;
            result.success(Boolean.valueOf(!OneID.INSTANCE.shared().isLoggedIn()));
        } catch (Exception unused) {
            handleError$default(this, "Null didSession found at doLogout", null, null, 6, null);
        }
    }

    static /* synthetic */ void getSessionData$default(OneidFlutterPlugin oneidFlutterPlugin, Function1 function1, boolean z, Function1 function2, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        oneidFlutterPlugin.getSessionData(function1, z, function2);
    }

    private final void getSessionData(final Function1<? super Exception, Unit> onError, final boolean serverUpdate, final Function1<? super EventResult, Unit> callback) {
        Context context;
        try {
            this.guestCallBackData = new GuestCallBackDelegate(onError, callback, this.highTrustExpiration, serverUpdate, new Function0() { // from class: com.disney.flutter.oneid_flutter.OneidFlutterPlugin$$ExternalSyntheticLambda5
                public final Object invoke() {
                    return OneidFlutterPlugin.getSessionData$lambda$14(serverUpdate, this, onError, callback);
                }
            });
            Log.d(ConstantsKt.ONE_ID_TAG, "getSessionData");
            if (OneID.INSTANCE.shared().isLoggedIn()) {
                Log.d(ConstantsKt.ONE_ID_TAG, "getSessionData Login");
                OneID oneIDShared = OneID.INSTANCE.shared();
                Context context2 = this.applicationContext;
                GuestCallBackDelegate guestCallBackDelegate = null;
                if (context2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("applicationContext");
                    context = null;
                } else {
                    context = context2;
                }
                GuestCallBackDelegate guestCallBackDelegate2 = this.guestCallBackData;
                if (guestCallBackDelegate2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("guestCallBackData");
                } else {
                    guestCallBackDelegate = guestCallBackDelegate2;
                }
                OneID.getGuest$default(oneIDShared, context, guestCallBackDelegate, true, false, null, 24, null);
                return;
            }
            Log.d(ConstantsKt.ONE_ID_TAG, "getSessionData Logout");
            callback.invoke(new EventResult(EventType.Logout, null, null, 6, null));
        } catch (Exception unused) {
            Log.d(ConstantsKt.ONE_ID_TAG, "getSessionData Logout");
            callback.invoke(new EventResult(EventType.Logout, null, null, 6, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getSessionData$lambda$14(boolean z, OneidFlutterPlugin oneidFlutterPlugin, Function1 function1, Function1 function2) {
        if (z) {
            oneidFlutterPlugin.getSessionData(function1, false, function2);
        }
        return Unit.INSTANCE;
    }

    private final void launchProfile() {
        try {
            Context context = this.context;
            if (context != null) {
                OneID.launchProfile$default(OneID.INSTANCE.shared(), context, this.launchProfileCallback, null, 4, null);
            }
        } catch (Exception e) {
            handleError$default(this, e.getMessage(), null, null, 6, null);
        }
    }

    private final void launchReAuth(MethodChannel.Result result) {
        try {
            Context context = this.context;
            if (context != null) {
                OneID.launchReauth$default(OneID.INSTANCE.shared(), context, this.launchReauthCallback, null, 4, null);
            }
            result.success((Object) null);
        } catch (Exception e) {
            handleError$default(this, e.getMessage(), null, null, 6, null);
        }
    }

    private final void onAttachedToActivity(Context context) {
        OneID.Environment environment;
        String cssOverrideUrl;
        this.context = context;
        OneIDConfiguration oneIDConfiguration = this.oneIdConfiguration;
        if (oneIDConfiguration != null) {
            if (oneIDConfiguration == null || (environment = oneIDConfiguration.getEnvironment()) == null) {
                environment = OneID.Environment.STG;
            }
            OneID.Environment environment2 = environment;
            String clientId = oneIDConfiguration.getClientId();
            OneIDConfiguration oneIDConfiguration2 = this.oneIdConfiguration;
            createDidSessionAndStart$default(this, new Config(environment2, clientId, Config.LANGUAGE_DEFAULT, (oneIDConfiguration2 == null || (cssOverrideUrl = oneIDConfiguration2.getCssOverrideUrl()) == null) ? null : new URL(cssOverrideUrl), null, 16, null), null, 2, null);
        }
    }

    private final void onDetached() {
        this.context = null;
        this.highTrustExpiration = null;
        onCancel(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void runOnUiThread(final Function0<Unit> run) {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.disney.flutter.oneid_flutter.OneidFlutterPlugin$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                run.invoke();
            }
        });
    }
}
