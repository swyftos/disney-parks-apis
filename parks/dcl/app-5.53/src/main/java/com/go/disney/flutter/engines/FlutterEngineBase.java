package com.go.disney.flutter.engines;

import android.app.Activity;
import android.view.MenuItem;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.network.ProxyConfigurations;
import com.go.disney.flutter.managers.FlutterEngineManager;
import com.go.disney.flutter.utils.AtHomeMenuHandler;
import com.go.disney.flutter.view.DclFlutterBaseFragment;
import com.go.disney.flutter.view.DclFlutterViewModel;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.dart.DartExecutor;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.StandardMethodCodec;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: FlutterEngineBase.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001f\b&\u0018\u0000 Q2\u00020\u0001:\u0001QBM\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H&¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H&¢\u0006\u0004\b\u0016\u0010\u0017J3\u0010 \u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH&¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0010H&¢\u0006\u0004\b\"\u0010\u0014J\u000f\u0010#\u001a\u00020\u0010H&¢\u0006\u0004\b#\u0010\u0014J\u000f\u0010$\u001a\u00020\u0010H&¢\u0006\u0004\b$\u0010\u0014J\u0017\u0010'\u001a\u00020\u00102\b\u0010&\u001a\u0004\u0018\u00010%¢\u0006\u0004\b'\u0010(J\u0019\u0010)\u001a\u0004\u0018\u00010\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b)\u0010*J\u001f\u0010+\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b+\u0010,J1\u00101\u001a\u00020\u00102\"\u00100\u001a\u001e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u00010-j\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u0001`/¢\u0006\u0004\b1\u00102J\u0015\u00105\u001a\u00020\u00102\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u00106J\r\u00107\u001a\u00020.¢\u0006\u0004\b7\u00108R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u00109\u001a\u0004\b>\u0010;\"\u0004\b?\u0010=R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u00109\u001a\u0004\b@\u0010;\"\u0004\bA\u0010=R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010GR\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\"\u00104\u001a\u0002038\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b4\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u00106¨\u0006R"}, d2 = {"Lcom/go/disney/flutter/engines/FlutterEngineBase;", "", "Lio/flutter/plugin/common/MethodChannel;", "analyticsChannel", "eventLoggerChannel", "openInBrowserChannel", "Lio/flutter/plugin/common/BinaryMessenger$TaskQueue;", "taskQueue", "Lio/flutter/plugin/common/BinaryMessenger;", "messenger", "Lcom/go/disney/flutter/utils/AtHomeMenuHandler;", "atHomeMenuHandler", "<init>", "(Lio/flutter/plugin/common/MethodChannel;Lio/flutter/plugin/common/MethodChannel;Lio/flutter/plugin/common/MethodChannel;Lio/flutter/plugin/common/BinaryMessenger$TaskQueue;Lio/flutter/plugin/common/BinaryMessenger;Lcom/go/disney/flutter/utils/AtHomeMenuHandler;)V", "Lio/flutter/embedding/engine/FlutterEngine;", "engine", "", "setupMethodChannels", "(Lio/flutter/embedding/engine/FlutterEngine;)V", "setUpMenuAction", "()V", "Lcom/go/disney/flutter/managers/FlutterEngineManager;", "getEngineFlutterManager", "()Lcom/go/disney/flutter/managers/FlutterEngineManager;", "Lcom/go/disney/flutter/view/DclFlutterViewModel;", "viewModel", "Lcom/go/disney/flutter/view/DclFlutterBaseFragment$DclFlutterFragmentListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Landroid/app/Activity;", "activity", "setupMethodChannelsHandlers", "(Lcom/go/disney/flutter/view/DclFlutterViewModel;Lcom/go/disney/flutter/view/DclFlutterBaseFragment$DclFlutterFragmentListener;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Landroid/app/Activity;)V", "popCurrentPage", "refreshInitialPage", "disableTransitionAnimation", "Landroid/view/MenuItem;", "item", "onTabBarItemTapped", "(Landroid/view/MenuItem;)V", "setupCommonMethodChannels", "(Lio/flutter/embedding/engine/FlutterEngine;)Lio/flutter/plugin/common/BinaryMessenger;", "setupCommonMethodChannelsHandlers", "(Lcom/go/disney/flutter/view/DclFlutterViewModel;Lcom/go/disney/flutter/view/DclFlutterBaseFragment$DclFlutterFragmentListener;)V", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "errorLog", "printFlutterLogs", "(Ljava/util/HashMap;)V", "Lcom/go/disney/disneycruise/network/ProxyConfigurations;", "flutterProxyConfigurations", "setProxyConfigurations", "(Lcom/go/disney/disneycruise/network/ProxyConfigurations;)V", "getEngineName", "()Ljava/lang/String;", "Lio/flutter/plugin/common/MethodChannel;", "getAnalyticsChannel", "()Lio/flutter/plugin/common/MethodChannel;", "setAnalyticsChannel", "(Lio/flutter/plugin/common/MethodChannel;)V", "getEventLoggerChannel", "setEventLoggerChannel", "getOpenInBrowserChannel", "setOpenInBrowserChannel", "Lio/flutter/plugin/common/BinaryMessenger$TaskQueue;", "getTaskQueue", "()Lio/flutter/plugin/common/BinaryMessenger$TaskQueue;", "setTaskQueue", "(Lio/flutter/plugin/common/BinaryMessenger$TaskQueue;)V", "Lio/flutter/plugin/common/BinaryMessenger;", "Lcom/go/disney/flutter/utils/AtHomeMenuHandler;", "getAtHomeMenuHandler", "()Lcom/go/disney/flutter/utils/AtHomeMenuHandler;", "setAtHomeMenuHandler", "(Lcom/go/disney/flutter/utils/AtHomeMenuHandler;)V", "Lcom/go/disney/disneycruise/network/ProxyConfigurations;", "getFlutterProxyConfigurations", "()Lcom/go/disney/disneycruise/network/ProxyConfigurations;", "setFlutterProxyConfigurations", "Companion", "dcl-flutter_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Instrumented
public abstract class FlutterEngineBase {
    private MethodChannel analyticsChannel;
    private AtHomeMenuHandler atHomeMenuHandler;
    private MethodChannel eventLoggerChannel;
    public ProxyConfigurations flutterProxyConfigurations;
    private BinaryMessenger messenger;
    private MethodChannel openInBrowserChannel;
    private BinaryMessenger.TaskQueue taskQueue;

    public FlutterEngineBase() {
        this(null, null, null, null, null, null, 63, null);
    }

    public abstract void disableTransitionAnimation();

    /* JADX INFO: renamed from: getEngineFlutterManager */
    public abstract FlutterEngineManager getFlutterEngineManager();

    public abstract void popCurrentPage();

    public abstract void refreshInitialPage();

    public abstract void setUpMenuAction();

    public abstract void setupMethodChannels(FlutterEngine engine);

    public abstract void setupMethodChannelsHandlers(DclFlutterViewModel viewModel, DclFlutterBaseFragment.DclFlutterFragmentListener listener, AuthenticationManager authenticationManager, Activity activity);

    public FlutterEngineBase(MethodChannel methodChannel, MethodChannel methodChannel2, MethodChannel methodChannel3, BinaryMessenger.TaskQueue taskQueue, BinaryMessenger binaryMessenger, AtHomeMenuHandler atHomeMenuHandler) {
        Intrinsics.checkNotNullParameter(atHomeMenuHandler, "atHomeMenuHandler");
        this.analyticsChannel = methodChannel;
        this.eventLoggerChannel = methodChannel2;
        this.openInBrowserChannel = methodChannel3;
        this.taskQueue = taskQueue;
        this.messenger = binaryMessenger;
        this.atHomeMenuHandler = atHomeMenuHandler;
    }

    public final void setOpenInBrowserChannel(MethodChannel methodChannel) {
        this.openInBrowserChannel = methodChannel;
    }

    public final BinaryMessenger.TaskQueue getTaskQueue() {
        return this.taskQueue;
    }

    public /* synthetic */ FlutterEngineBase(MethodChannel methodChannel, MethodChannel methodChannel2, MethodChannel methodChannel3, BinaryMessenger.TaskQueue taskQueue, BinaryMessenger binaryMessenger, AtHomeMenuHandler atHomeMenuHandler, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : methodChannel, (i & 2) != 0 ? null : methodChannel2, (i & 4) != 0 ? null : methodChannel3, (i & 8) != 0 ? null : taskQueue, (i & 16) != 0 ? null : binaryMessenger, (i & 32) != 0 ? new AtHomeMenuHandler(null, 1, null) : atHomeMenuHandler);
    }

    public final AtHomeMenuHandler getAtHomeMenuHandler() {
        return this.atHomeMenuHandler;
    }

    public final void onTabBarItemTapped(MenuItem item) {
        setUpMenuAction();
        if (item != null) {
            this.atHomeMenuHandler.handleMenuItem(item);
        }
    }

    public final ProxyConfigurations getFlutterProxyConfigurations() {
        ProxyConfigurations proxyConfigurations = this.flutterProxyConfigurations;
        if (proxyConfigurations != null) {
            return proxyConfigurations;
        }
        Intrinsics.throwUninitializedPropertyAccessException("flutterProxyConfigurations");
        return null;
    }

    public final void setFlutterProxyConfigurations(ProxyConfigurations proxyConfigurations) {
        Intrinsics.checkNotNullParameter(proxyConfigurations, "<set-?>");
        this.flutterProxyConfigurations = proxyConfigurations;
    }

    public final BinaryMessenger setupCommonMethodChannels(FlutterEngine engine) {
        DartExecutor dartExecutor;
        DartExecutor dartExecutor2;
        BinaryMessenger binaryMessenger;
        this.taskQueue = (engine == null || (dartExecutor2 = engine.getDartExecutor()) == null || (binaryMessenger = dartExecutor2.getBinaryMessenger()) == null) ? null : binaryMessenger.makeBackgroundTaskQueue();
        BinaryMessenger binaryMessenger2 = (engine == null || (dartExecutor = engine.getDartExecutor()) == null) ? null : dartExecutor.getBinaryMessenger();
        this.messenger = binaryMessenger2;
        this.analyticsChannel = binaryMessenger2 != null ? new MethodChannel(binaryMessenger2, "com.disney.disneycruiseline/Analytics", StandardMethodCodec.INSTANCE, this.taskQueue) : null;
        BinaryMessenger binaryMessenger3 = this.messenger;
        this.eventLoggerChannel = binaryMessenger3 != null ? new MethodChannel(binaryMessenger3, "com.disney.disneycruiseline/EventLogger", StandardMethodCodec.INSTANCE, this.taskQueue) : null;
        return this.messenger;
    }

    public final void setupCommonMethodChannelsHandlers(final DclFlutterViewModel viewModel, final DclFlutterBaseFragment.DclFlutterFragmentListener listener) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        MethodChannel methodChannel = this.analyticsChannel;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler(new MethodChannel.MethodCallHandler() { // from class: com.go.disney.flutter.engines.FlutterEngineBase$$ExternalSyntheticLambda0
                public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
                    FlutterEngineBase.setupCommonMethodChannelsHandlers$lambda$6(viewModel, methodCall, result);
                }
            });
        }
        MethodChannel methodChannel2 = this.eventLoggerChannel;
        if (methodChannel2 != null) {
            methodChannel2.setMethodCallHandler(new MethodChannel.MethodCallHandler() { // from class: com.go.disney.flutter.engines.FlutterEngineBase$$ExternalSyntheticLambda1
                public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
                    FlutterEngineBase.setupCommonMethodChannelsHandlers$lambda$11(viewModel, this, methodCall, result);
                }
            });
        }
        MethodChannel methodChannel3 = this.openInBrowserChannel;
        if (methodChannel3 != null) {
            methodChannel3.setMethodCallHandler(new MethodChannel.MethodCallHandler() { // from class: com.go.disney.flutter.engines.FlutterEngineBase$$ExternalSyntheticLambda2
                public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
                    FlutterEngineBase.setupCommonMethodChannelsHandlers$lambda$13(listener, methodCall, result);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupCommonMethodChannelsHandlers$lambda$6(DclFlutterViewModel dclFlutterViewModel, MethodCall methodCall, MethodChannel.Result result) {
        HashMap<String, Object> map;
        Intrinsics.checkNotNullParameter(methodCall, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        String str = methodCall.method;
        if (Intrinsics.areEqual(str, "trackAction")) {
            Object obj = methodCall.arguments;
            map = obj instanceof HashMap ? (HashMap) obj : null;
            if (map != null) {
                dclFlutterViewModel.trackActionAnalytics(map);
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(str, "trackState")) {
            Object obj2 = methodCall.arguments;
            map = obj2 instanceof HashMap ? (HashMap) obj2 : null;
            if (map != null) {
                dclFlutterViewModel.trackStateAnalytics(map);
                return;
            }
            return;
        }
        result.notImplemented();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final void setupCommonMethodChannelsHandlers$lambda$11(DclFlutterViewModel dclFlutterViewModel, FlutterEngineBase flutterEngineBase, MethodCall methodCall, MethodChannel.Result result) {
        HashMap<String, Object> map;
        Intrinsics.checkNotNullParameter(methodCall, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        String str = methodCall.method;
        if (str != null) {
            switch (str.hashCode()) {
                case -1709466289:
                    if (str.equals("successTrackerLog")) {
                        Object obj = methodCall.arguments;
                        map = obj instanceof HashMap ? (HashMap) obj : null;
                        if (map != null) {
                            dclFlutterViewModel.recordFlutterSuccessRequestEvent(flutterEngineBase.getEngineName(), map);
                            return;
                        }
                        return;
                    }
                    break;
                case -1630261996:
                    if (str.equals("errorTrackerLog")) {
                        Object obj2 = methodCall.arguments;
                        map = obj2 instanceof HashMap ? (HashMap) obj2 : null;
                        if (map != null) {
                            dclFlutterViewModel.recordFlutterErrorRequestEvent(flutterEngineBase.getEngineName(), map);
                            return;
                        }
                        return;
                    }
                    break;
                case -1070570125:
                    if (str.equals("logConsole")) {
                        Object obj3 = methodCall.arguments;
                        map = obj3 instanceof HashMap ? (HashMap) obj3 : null;
                        if (map != null) {
                            flutterEngineBase.printFlutterLogs(map);
                            return;
                        }
                        return;
                    }
                    break;
                case -991721531:
                    if (str.equals("logCustomEvent")) {
                        Object obj4 = methodCall.arguments;
                        map = obj4 instanceof HashMap ? (HashMap) obj4 : null;
                        if (map != null) {
                            dclFlutterViewModel.recordCustomEvent(map);
                            return;
                        }
                        return;
                    }
                    break;
            }
        }
        result.notImplemented();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupCommonMethodChannelsHandlers$lambda$13(DclFlutterBaseFragment.DclFlutterFragmentListener dclFlutterFragmentListener, MethodCall methodCall, MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(methodCall, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        if (Intrinsics.areEqual(methodCall.method, "openInBrowser")) {
            Object obj = methodCall.arguments;
            String str = obj instanceof String ? (String) obj : null;
            if (str == null || dclFlutterFragmentListener == null) {
                return;
            }
            dclFlutterFragmentListener.openInBrowser(str);
            return;
        }
        result.notImplemented();
    }

    public final void printFlutterLogs(HashMap<String, Object> errorLog) {
        Intrinsics.checkNotNullParameter(errorLog, "errorLog");
        for (Map.Entry<String, Object> entry : errorLog.entrySet()) {
            LogInstrumentation.d("FlutterConsole", entry.getKey() + ": " + entry.getValue());
        }
    }

    public final void setProxyConfigurations(ProxyConfigurations flutterProxyConfigurations) {
        Intrinsics.checkNotNullParameter(flutterProxyConfigurations, "flutterProxyConfigurations");
        setFlutterProxyConfigurations(flutterProxyConfigurations);
    }

    public final String getEngineName() {
        String name = getClass().getClasses()[0].getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return StringsKt.substringBeforeLast$default(StringsKt.substringAfterLast$default(name, ".", (String) null, 2, (Object) null), "$", (String) null, 2, (Object) null);
    }
}
