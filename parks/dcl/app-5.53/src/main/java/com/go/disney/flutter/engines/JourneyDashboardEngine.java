package com.go.disney.flutter.engines;

import android.app.Activity;
import android.net.Uri;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.util.AtHomeStateEngine;
import com.go.disney.flutter.data.NativeParameterType;
import com.go.disney.flutter.data.mappers.FlutterJsonMapper;
import com.go.disney.flutter.listeners.JourneyDashboardListener;
import com.go.disney.flutter.managers.FlutterEngineManager;
import com.go.disney.flutter.utils.FlutterUtils;
import com.go.disney.flutter.view.DclFlutterBaseFragment;
import com.go.disney.flutter.view.DclFlutterViewModel;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.StandardMethodCodec;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JourneyDashboardEngine.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b!\u0018\u0000 A2\u00020\u00012\u00020\u0002:\u0001AB[\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ3\u0010#\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0014H\u0016¢\u0006\u0004\b%\u0010\u0018J\u000f\u0010&\u001a\u00020\u0014H\u0016¢\u0006\u0004\b&\u0010\u0018J\u000f\u0010'\u001a\u00020\u0014H\u0016¢\u0006\u0004\b'\u0010\u0018R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010(\u001a\u0004\b)\u0010\u001a\"\u0004\b*\u0010+R\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010,R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R$\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u00102\u001a\u0004\b7\u00104\"\u0004\b8\u00106R$\u0010\f\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u00102\u001a\u0004\b9\u00104\"\u0004\b:\u00106R$\u0010\r\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u00102\u001a\u0004\b;\u00104\"\u0004\b<\u00106R\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010=\u001a\u0004\b\u000f\u0010>\"\u0004\b?\u0010@¨\u0006B"}, d2 = {"Lcom/go/disney/flutter/engines/JourneyDashboardEngine;", "Lcom/go/disney/flutter/engines/FlutterEngineBase;", "Lcom/go/disney/flutter/listeners/JourneyDashboardListener;", "Lcom/go/disney/flutter/managers/FlutterEngineManager;", "flutterEngineManager", "Lcom/go/disney/flutter/utils/FlutterUtils;", "flutterUtils", "Lcom/go/disney/flutter/data/mappers/FlutterJsonMapper;", "flutterJsonMapper", "Lio/flutter/plugin/common/MethodChannel;", "refreshChannel", "closeViewChannel", "nativeParameterChannel", "navigationChannel", "", "isRefresh", "<init>", "(Lcom/go/disney/flutter/managers/FlutterEngineManager;Lcom/go/disney/flutter/utils/FlutterUtils;Lcom/go/disney/flutter/data/mappers/FlutterJsonMapper;Lio/flutter/plugin/common/MethodChannel;Lio/flutter/plugin/common/MethodChannel;Lio/flutter/plugin/common/MethodChannel;Lio/flutter/plugin/common/MethodChannel;Z)V", "Lio/flutter/embedding/engine/FlutterEngine;", "engine", "", "setupMethodChannels", "(Lio/flutter/embedding/engine/FlutterEngine;)V", "setUpMenuAction", "()V", "getEngineFlutterManager", "()Lcom/go/disney/flutter/managers/FlutterEngineManager;", "Lcom/go/disney/flutter/view/DclFlutterViewModel;", "viewModel", "Lcom/go/disney/flutter/view/DclFlutterBaseFragment$DclFlutterFragmentListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Landroid/app/Activity;", "activity", "setupMethodChannelsHandlers", "(Lcom/go/disney/flutter/view/DclFlutterViewModel;Lcom/go/disney/flutter/view/DclFlutterBaseFragment$DclFlutterFragmentListener;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Landroid/app/Activity;)V", "popCurrentPage", "refreshInitialPage", "disableTransitionAnimation", "Lcom/go/disney/flutter/managers/FlutterEngineManager;", "getFlutterEngineManager", "setFlutterEngineManager", "(Lcom/go/disney/flutter/managers/FlutterEngineManager;)V", "Lcom/go/disney/flutter/utils/FlutterUtils;", "Lcom/go/disney/flutter/data/mappers/FlutterJsonMapper;", "getFlutterJsonMapper", "()Lcom/go/disney/flutter/data/mappers/FlutterJsonMapper;", "setFlutterJsonMapper", "(Lcom/go/disney/flutter/data/mappers/FlutterJsonMapper;)V", "Lio/flutter/plugin/common/MethodChannel;", "getRefreshChannel", "()Lio/flutter/plugin/common/MethodChannel;", "setRefreshChannel", "(Lio/flutter/plugin/common/MethodChannel;)V", "getCloseViewChannel", "setCloseViewChannel", "getNativeParameterChannel", "setNativeParameterChannel", "getNavigationChannel", "setNavigationChannel", "Z", "()Z", "setRefresh", "(Z)V", "Companion", "dcl-flutter_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class JourneyDashboardEngine extends FlutterEngineBase implements JourneyDashboardListener {
    private MethodChannel closeViewChannel;
    private FlutterEngineManager flutterEngineManager;
    private FlutterJsonMapper flutterJsonMapper;
    private FlutterUtils flutterUtils;
    private boolean isRefresh;
    private MethodChannel nativeParameterChannel;
    private MethodChannel navigationChannel;
    private MethodChannel refreshChannel;

    /* JADX INFO: compiled from: JourneyDashboardEngine.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[NativeParameterType.values().length];
            try {
                iArr[NativeParameterType.AUTH_TOKEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NativeParameterType.RESERVATION_ID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[NativeParameterType.AT_HOME_CONFIG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[NativeParameterType.CORRELATION_ID.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[NativeParameterType.STATEROOMS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[NativeParameterType.CONVERSATION_ID.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[NativeParameterType.SHIP_NAME.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[NativeParameterType.PROXY_SERVER.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[NativeParameterType.PROXY_PORT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[NativeParameterType.DCL_CONFIG_PATH.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[NativeParameterType.DCL_BASE_URL.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[NativeParameterType.AT_HOME_STATE_ENGINE.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[NativeParameterType.SWID.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[NativeParameterType.CONNECT_MAX_TIME.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.go.disney.flutter.engines.FlutterEngineBase
    public void disableTransitionAnimation() {
    }

    @Override // com.go.disney.flutter.engines.FlutterEngineBase
    public void popCurrentPage() {
    }

    @Override // com.go.disney.flutter.engines.FlutterEngineBase
    public void setUpMenuAction() {
    }

    public /* synthetic */ JourneyDashboardEngine(FlutterEngineManager flutterEngineManager, FlutterUtils flutterUtils, FlutterJsonMapper flutterJsonMapper, MethodChannel methodChannel, MethodChannel methodChannel2, MethodChannel methodChannel3, MethodChannel methodChannel4, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(flutterEngineManager, flutterUtils, flutterJsonMapper, (i & 8) != 0 ? null : methodChannel, (i & 16) != 0 ? null : methodChannel2, (i & 32) != 0 ? null : methodChannel3, (i & 64) != 0 ? null : methodChannel4, (i & 128) != 0 ? false : z);
    }

    /* JADX INFO: renamed from: isRefresh, reason: from getter */
    public final boolean getIsRefresh() {
        return this.isRefresh;
    }

    public final void setRefresh(boolean z) {
        this.isRefresh = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public JourneyDashboardEngine(FlutterEngineManager flutterEngineManager, FlutterUtils flutterUtils, FlutterJsonMapper flutterJsonMapper, MethodChannel methodChannel, MethodChannel methodChannel2, MethodChannel methodChannel3, MethodChannel methodChannel4, boolean z) {
        super(null, null, null, null, null, null, 63, null);
        Intrinsics.checkNotNullParameter(flutterEngineManager, "flutterEngineManager");
        Intrinsics.checkNotNullParameter(flutterUtils, "flutterUtils");
        Intrinsics.checkNotNullParameter(flutterJsonMapper, "flutterJsonMapper");
        this.flutterEngineManager = flutterEngineManager;
        this.flutterUtils = flutterUtils;
        this.flutterJsonMapper = flutterJsonMapper;
        this.refreshChannel = methodChannel;
        this.closeViewChannel = methodChannel2;
        this.nativeParameterChannel = methodChannel3;
        this.navigationChannel = methodChannel4;
        this.isRefresh = z;
    }

    @Override // com.go.disney.flutter.engines.FlutterEngineBase
    public void setupMethodChannels(FlutterEngine engine) {
        BinaryMessenger binaryMessenger = setupCommonMethodChannels(engine);
        this.nativeParameterChannel = binaryMessenger != null ? new MethodChannel(binaryMessenger, "com.disney.disneycruiseline/NativeParameter", StandardMethodCodec.INSTANCE, getTaskQueue()) : null;
        this.navigationChannel = binaryMessenger != null ? new MethodChannel(binaryMessenger, "com.disney.disneycruiseline/Navigation", StandardMethodCodec.INSTANCE, getTaskQueue()) : null;
        this.refreshChannel = binaryMessenger != null ? new MethodChannel(binaryMessenger, "com.disney.disneycruiseline/Refresh", StandardMethodCodec.INSTANCE, getTaskQueue()) : null;
        this.closeViewChannel = binaryMessenger != null ? new MethodChannel(binaryMessenger, "closeView", StandardMethodCodec.INSTANCE, getTaskQueue()) : null;
        setOpenInBrowserChannel(binaryMessenger != null ? new MethodChannel(binaryMessenger, "com.disney.disneycruiseline/OpenInBrowser", StandardMethodCodec.INSTANCE, getTaskQueue()) : null);
    }

    @Override // com.go.disney.flutter.engines.FlutterEngineBase
    /* JADX INFO: renamed from: getEngineFlutterManager, reason: from getter */
    public FlutterEngineManager getFlutterEngineManager() {
        return this.flutterEngineManager;
    }

    @Override // com.go.disney.flutter.engines.FlutterEngineBase
    public void setupMethodChannelsHandlers(final DclFlutterViewModel viewModel, final DclFlutterBaseFragment.DclFlutterFragmentListener listener, final AuthenticationManager authenticationManager, final Activity activity) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(activity, "activity");
        setupCommonMethodChannelsHandlers(viewModel, listener);
        MethodChannel methodChannel = this.nativeParameterChannel;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler(new MethodChannel.MethodCallHandler() { // from class: com.go.disney.flutter.engines.JourneyDashboardEngine$$ExternalSyntheticLambda0
                public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
                    JourneyDashboardEngine.setupMethodChannelsHandlers$lambda$9(this.f$0, authenticationManager, viewModel, methodCall, result);
                }
            });
        }
        MethodChannel methodChannel2 = this.closeViewChannel;
        if (methodChannel2 != null) {
            methodChannel2.setMethodCallHandler(new MethodChannel.MethodCallHandler() { // from class: com.go.disney.flutter.engines.JourneyDashboardEngine$$ExternalSyntheticLambda1
                public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
                    JourneyDashboardEngine.setupMethodChannelsHandlers$lambda$10(activity, methodCall, result);
                }
            });
        }
        MethodChannel methodChannel3 = this.navigationChannel;
        if (methodChannel3 != null) {
            methodChannel3.setMethodCallHandler(new MethodChannel.MethodCallHandler() { // from class: com.go.disney.flutter.engines.JourneyDashboardEngine$$ExternalSyntheticLambda2
                public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
                    JourneyDashboardEngine.setupMethodChannelsHandlers$lambda$12(viewModel, listener, methodCall, result);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupMethodChannelsHandlers$lambda$9(JourneyDashboardEngine journeyDashboardEngine, AuthenticationManager authenticationManager, DclFlutterViewModel dclFlutterViewModel, MethodCall methodCall, MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(methodCall, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        if (Intrinsics.areEqual(methodCall.method, "nativeParameter")) {
            Object obj = methodCall.arguments;
            String str = obj instanceof String ? (String) obj : null;
            if (str != null) {
                NativeParameterType nativeParameterTypeFromType = NativeParameterType.INSTANCE.fromType(str);
                if (nativeParameterTypeFromType != null) {
                    switch (WhenMappings.$EnumSwitchMapping$0[nativeParameterTypeFromType.ordinal()]) {
                        case 1:
                            if (authenticationManager != null) {
                                dclFlutterViewModel.getAccessToken(authenticationManager, result);
                            }
                            break;
                        case 2:
                            result.success("");
                            break;
                        case 3:
                            result.success("");
                            break;
                        case 4:
                            result.success("");
                            break;
                        case 5:
                            result.success("");
                            break;
                        case 6:
                            result.success("");
                            break;
                        case 7:
                            result.success("");
                            break;
                        case 8:
                            result.success(Intrinsics.areEqual(journeyDashboardEngine.getFlutterProxyConfigurations().getProxyIP(), "0") ? "" : journeyDashboardEngine.getFlutterProxyConfigurations().getProxyIP());
                            break;
                        case 9:
                            result.success(String.valueOf(journeyDashboardEngine.getFlutterProxyConfigurations().getProxyPort()));
                            break;
                        case 10:
                            result.success(journeyDashboardEngine.flutterUtils.getUrlDashboardPath());
                            break;
                        case 11:
                            result.success(journeyDashboardEngine.flutterUtils.getReservationBaseUrlFlutter());
                            break;
                        case 12:
                            AtHomeStateEngine atHomeStateEngine = journeyDashboardEngine.flutterUtils.getAtHomeStateEngine();
                            result.success(atHomeStateEngine != null ? atHomeStateEngine.getState() : null);
                            break;
                        case 13:
                            result.success(journeyDashboardEngine.flutterUtils.getSWID());
                            break;
                        case 14:
                            result.success(journeyDashboardEngine.flutterUtils.getVendomaticConnectionMaxTime());
                            break;
                        default:
                            result.success("");
                            break;
                    }
                    return;
                }
                result.notImplemented();
                return;
            }
            return;
        }
        result.notImplemented();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupMethodChannelsHandlers$lambda$10(Activity activity, MethodCall methodCall, MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(methodCall, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        if (Intrinsics.areEqual(methodCall.method, "closeView")) {
            activity.finish();
        } else {
            result.notImplemented();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupMethodChannelsHandlers$lambda$12(DclFlutterViewModel dclFlutterViewModel, DclFlutterBaseFragment.DclFlutterFragmentListener dclFlutterFragmentListener, MethodCall methodCall, MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(methodCall, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        String str = methodCall.method;
        if (Intrinsics.areEqual(str, "deeplinkToNative")) {
            Object obj = methodCall.arguments;
            String str2 = obj instanceof String ? (String) obj : null;
            if (str2 == null || dclFlutterFragmentListener == null) {
                return;
            }
            Uri uri = Uri.parse(str2);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            dclFlutterFragmentListener.deeplinkWith(uri);
            return;
        }
        if (Intrinsics.areEqual(str, "setShouldHandleBackPress")) {
            Object obj2 = methodCall.arguments;
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Boolean");
            dclFlutterViewModel.setHandleBackPress(((Boolean) obj2).booleanValue());
            return;
        }
        result.notImplemented();
    }

    @Override // com.go.disney.flutter.engines.FlutterEngineBase
    public void refreshInitialPage() {
        MethodChannel methodChannel = this.refreshChannel;
        if (methodChannel != null) {
            methodChannel.invokeMethod("refresh", (Object) null);
        }
        this.isRefresh = false;
    }
}
