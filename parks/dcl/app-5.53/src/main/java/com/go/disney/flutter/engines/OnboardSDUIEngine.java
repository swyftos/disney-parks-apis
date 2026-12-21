package com.go.disney.flutter.engines;

import android.app.Activity;
import android.net.Uri;
import androidx.lifecycle.MutableLiveData;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.app.state.VoyageStateManager;
import com.go.disney.flutter.data.NativeParameterType;
import com.go.disney.flutter.data.mappers.FlutterJsonMapper;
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
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: OnboardSDUIEngine.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b(\u0018\u0000 T2\u00020\u00012\u00020\u0002:\u0001TB]\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u001b\u001a\u00020\u00142\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010!\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0014H\u0002¢\u0006\u0004\b#\u0010\u0016J\u0019\u0010&\u001a\u00020\u00142\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0014H\u0016¢\u0006\u0004\b(\u0010\u0016J\u000f\u0010)\u001a\u00020\u0003H\u0016¢\u0006\u0004\b)\u0010*J3\u0010/\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010,\u001a\u0004\u0018\u00010+2\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0014H\u0016¢\u0006\u0004\b1\u0010\u0016J\u000f\u00102\u001a\u00020\u0014H\u0016¢\u0006\u0004\b2\u0010\u0016J\u000f\u00103\u001a\u00020\u0014H\u0016¢\u0006\u0004\b3\u0010\u0016R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u00104\u001a\u0004\b5\u0010*\"\u0004\b6\u00107R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR$\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010B\u001a\u0004\bG\u0010D\"\u0004\bH\u0010FR$\u0010\f\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010B\u001a\u0004\bI\u0010D\"\u0004\bJ\u0010FR(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010K\u001a\u0004\b\u000f\u0010L\"\u0004\bM\u0010NR\"\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010S¨\u0006U"}, d2 = {"Lcom/go/disney/flutter/engines/OnboardSDUIEngine;", "Lcom/go/disney/flutter/engines/FlutterEngineBase;", "", "Lcom/go/disney/flutter/managers/FlutterEngineManager;", "flutterEngineManager", "Lcom/go/disney/flutter/data/mappers/FlutterJsonMapper;", "flutterJsonMapper", "Lcom/go/disney/flutter/utils/FlutterUtils;", "flutterUtils", "Lio/flutter/plugin/common/MethodChannel;", "nativeParameterChannel", "navigationChannel", "pageUpdateChannel", "Landroidx/lifecycle/MutableLiveData;", "", "isShowErrorBanner", "Lcom/go/disney/disneycruise/onboard/app/state/VoyageStateManager;", "voyageStateManager", "<init>", "(Lcom/go/disney/flutter/managers/FlutterEngineManager;Lcom/go/disney/flutter/data/mappers/FlutterJsonMapper;Lcom/go/disney/flutter/utils/FlutterUtils;Lio/flutter/plugin/common/MethodChannel;Lio/flutter/plugin/common/MethodChannel;Lio/flutter/plugin/common/MethodChannel;Landroidx/lifecycle/MutableLiveData;Lcom/go/disney/disneycruise/onboard/app/state/VoyageStateManager;)V", "", "setupNativeParameterChannel", "()V", "Lcom/go/disney/flutter/view/DclFlutterBaseFragment$DclFlutterFragmentListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/go/disney/flutter/view/DclFlutterViewModel;", "viewModel", "setupNavigationChannel", "(Lcom/go/disney/flutter/view/DclFlutterBaseFragment$DclFlutterFragmentListener;Lcom/go/disney/flutter/view/DclFlutterViewModel;)V", "Lcom/go/disney/flutter/data/NativeParameterType;", "type", "Lio/flutter/plugin/common/MethodChannel$Result;", "result", "handleNativeParameterType", "(Lcom/go/disney/flutter/data/NativeParameterType;Lio/flutter/plugin/common/MethodChannel$Result;)V", "setupUpdatePageChannel", "Lio/flutter/embedding/engine/FlutterEngine;", "engine", "setupMethodChannels", "(Lio/flutter/embedding/engine/FlutterEngine;)V", "setUpMenuAction", "getEngineFlutterManager", "()Lcom/go/disney/flutter/managers/FlutterEngineManager;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Landroid/app/Activity;", "activity", "setupMethodChannelsHandlers", "(Lcom/go/disney/flutter/view/DclFlutterViewModel;Lcom/go/disney/flutter/view/DclFlutterBaseFragment$DclFlutterFragmentListener;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Landroid/app/Activity;)V", "popCurrentPage", "refreshInitialPage", "disableTransitionAnimation", "Lcom/go/disney/flutter/managers/FlutterEngineManager;", "getFlutterEngineManager", "setFlutterEngineManager", "(Lcom/go/disney/flutter/managers/FlutterEngineManager;)V", "Lcom/go/disney/flutter/data/mappers/FlutterJsonMapper;", "getFlutterJsonMapper", "()Lcom/go/disney/flutter/data/mappers/FlutterJsonMapper;", "setFlutterJsonMapper", "(Lcom/go/disney/flutter/data/mappers/FlutterJsonMapper;)V", "Lcom/go/disney/flutter/utils/FlutterUtils;", "getFlutterUtils", "()Lcom/go/disney/flutter/utils/FlutterUtils;", "setFlutterUtils", "(Lcom/go/disney/flutter/utils/FlutterUtils;)V", "Lio/flutter/plugin/common/MethodChannel;", "getNativeParameterChannel", "()Lio/flutter/plugin/common/MethodChannel;", "setNativeParameterChannel", "(Lio/flutter/plugin/common/MethodChannel;)V", "getNavigationChannel", "setNavigationChannel", "getPageUpdateChannel", "setPageUpdateChannel", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;", "setShowErrorBanner", "(Landroidx/lifecycle/MutableLiveData;)V", "Lcom/go/disney/disneycruise/onboard/app/state/VoyageStateManager;", "getVoyageStateManager", "()Lcom/go/disney/disneycruise/onboard/app/state/VoyageStateManager;", "setVoyageStateManager", "(Lcom/go/disney/disneycruise/onboard/app/state/VoyageStateManager;)V", "Companion", "dcl-flutter_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nOnboardSDUIEngine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnboardSDUIEngine.kt\ncom/go/disney/flutter/engines/OnboardSDUIEngine\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,212:1\n1#2:213\n*E\n"})
public final class OnboardSDUIEngine extends FlutterEngineBase {
    private FlutterEngineManager flutterEngineManager;
    private FlutterJsonMapper flutterJsonMapper;
    private FlutterUtils flutterUtils;
    private MutableLiveData<Boolean> isShowErrorBanner;
    private MethodChannel nativeParameterChannel;
    private MethodChannel navigationChannel;
    private MethodChannel pageUpdateChannel;
    private VoyageStateManager voyageStateManager;

    /* JADX INFO: compiled from: OnboardSDUIEngine.kt */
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
                iArr[NativeParameterType.PROXY_SERVER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[NativeParameterType.PROXY_PORT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[NativeParameterType.DCL_CONFIG_PATH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[NativeParameterType.DCL_BASE_URL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[NativeParameterType.DELAY_TIME.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[NativeParameterType.MAX_AMOUNT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[NativeParameterType.CONNECT_MAX_TIME.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[NativeParameterType.CORRELATION_ID.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[NativeParameterType.CONVERSATION_ID.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[NativeParameterType.STATEROOMS.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[NativeParameterType.APP_VERSION.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[NativeParameterType.SYSTEM_DATE_OVERRIDE.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[NativeParameterType.VOYAGE_NUMBER.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[NativeParameterType.VOYAGE_STATUS.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[NativeParameterType.GENERIC_SDUI_ENDPOINT.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.go.disney.flutter.engines.FlutterEngineBase
    public void setUpMenuAction() {
    }

    public /* synthetic */ OnboardSDUIEngine(FlutterEngineManager flutterEngineManager, FlutterJsonMapper flutterJsonMapper, FlutterUtils flutterUtils, MethodChannel methodChannel, MethodChannel methodChannel2, MethodChannel methodChannel3, MutableLiveData mutableLiveData, VoyageStateManager voyageStateManager, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(flutterEngineManager, flutterJsonMapper, flutterUtils, (i & 8) != 0 ? null : methodChannel, (i & 16) != 0 ? null : methodChannel2, (i & 32) != 0 ? null : methodChannel3, (i & 64) != 0 ? new MutableLiveData(Boolean.FALSE) : mutableLiveData, voyageStateManager);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public OnboardSDUIEngine(FlutterEngineManager flutterEngineManager, FlutterJsonMapper flutterJsonMapper, FlutterUtils flutterUtils, MethodChannel methodChannel, MethodChannel methodChannel2, MethodChannel methodChannel3, MutableLiveData<Boolean> mutableLiveData, VoyageStateManager voyageStateManager) {
        super(null, null, null, null, null, null, 63, null);
        Intrinsics.checkNotNullParameter(flutterEngineManager, "flutterEngineManager");
        Intrinsics.checkNotNullParameter(flutterJsonMapper, "flutterJsonMapper");
        Intrinsics.checkNotNullParameter(flutterUtils, "flutterUtils");
        Intrinsics.checkNotNullParameter(mutableLiveData, "isShowErrorBanner");
        Intrinsics.checkNotNullParameter(voyageStateManager, "voyageStateManager");
        this.flutterEngineManager = flutterEngineManager;
        this.flutterJsonMapper = flutterJsonMapper;
        this.flutterUtils = flutterUtils;
        this.nativeParameterChannel = methodChannel;
        this.navigationChannel = methodChannel2;
        this.pageUpdateChannel = methodChannel3;
        this.isShowErrorBanner = mutableLiveData;
        this.voyageStateManager = voyageStateManager;
    }

    @Override // com.go.disney.flutter.engines.FlutterEngineBase
    public void setupMethodChannels(FlutterEngine engine) {
        BinaryMessenger binaryMessenger = setupCommonMethodChannels(engine);
        if (binaryMessenger != null) {
            StandardMethodCodec standardMethodCodec = StandardMethodCodec.INSTANCE;
            this.nativeParameterChannel = new MethodChannel(binaryMessenger, "com.disney.disneycruiseline/NativeParameter", standardMethodCodec, getTaskQueue());
            this.navigationChannel = new MethodChannel(binaryMessenger, "com.disney.disneycruiseline/Navigation", standardMethodCodec, getTaskQueue());
            this.pageUpdateChannel = new MethodChannel(binaryMessenger, "com.disney.disneycruiseline/PageUpdate", standardMethodCodec, getTaskQueue());
        }
    }

    @Override // com.go.disney.flutter.engines.FlutterEngineBase
    /* JADX INFO: renamed from: getEngineFlutterManager, reason: from getter */
    public FlutterEngineManager getFlutterEngineManager() {
        return this.flutterEngineManager;
    }

    @Override // com.go.disney.flutter.engines.FlutterEngineBase
    public void setupMethodChannelsHandlers(DclFlutterViewModel viewModel, DclFlutterBaseFragment.DclFlutterFragmentListener listener, AuthenticationManager authenticationManager, Activity activity) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(activity, "activity");
        setupCommonMethodChannelsHandlers(viewModel, listener);
        setupNativeParameterChannel();
        setupNavigationChannel(listener, viewModel);
        setupUpdatePageChannel();
    }

    private final void setupNativeParameterChannel() {
        MethodChannel methodChannel = this.nativeParameterChannel;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler(new MethodChannel.MethodCallHandler() { // from class: com.go.disney.flutter.engines.OnboardSDUIEngine$$ExternalSyntheticLambda1
                public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
                    OnboardSDUIEngine.setupNativeParameterChannel$lambda$4(this.f$0, methodCall, result);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupNativeParameterChannel$lambda$4(OnboardSDUIEngine onboardSDUIEngine, MethodCall methodCall, MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(methodCall, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        if (Intrinsics.areEqual(methodCall.method, "nativeParameter")) {
            Object obj = methodCall.arguments;
            String str = obj instanceof String ? (String) obj : null;
            if (str != null) {
                NativeParameterType nativeParameterTypeFromType = NativeParameterType.INSTANCE.fromType(str);
                if (nativeParameterTypeFromType != null) {
                    onboardSDUIEngine.handleNativeParameterType(nativeParameterTypeFromType, result);
                    return;
                } else {
                    result.notImplemented();
                    return;
                }
            }
            return;
        }
        result.notImplemented();
    }

    private final void setupNavigationChannel(final DclFlutterBaseFragment.DclFlutterFragmentListener listener, final DclFlutterViewModel viewModel) {
        MethodChannel methodChannel = this.navigationChannel;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler(new MethodChannel.MethodCallHandler() { // from class: com.go.disney.flutter.engines.OnboardSDUIEngine$$ExternalSyntheticLambda0
                public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
                    OnboardSDUIEngine.setupNavigationChannel$lambda$6(viewModel, listener, methodCall, result);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupNavigationChannel$lambda$6(DclFlutterViewModel dclFlutterViewModel, DclFlutterBaseFragment.DclFlutterFragmentListener dclFlutterFragmentListener, MethodCall methodCall, MethodChannel.Result result) {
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
            if (((Boolean) obj2).booleanValue()) {
                return;
            }
            dclFlutterViewModel.closeView(true);
            return;
        }
        result.notImplemented();
    }

    private final void handleNativeParameterType(NativeParameterType type, MethodChannel.Result result) {
        switch (WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
            case 1:
                result.success(this.flutterUtils.getAuthTokenOnboard());
                break;
            case 2:
                String proxyIP = getFlutterProxyConfigurations().getProxyIP();
                if (Intrinsics.areEqual(proxyIP, "0")) {
                    proxyIP = null;
                }
                result.success(proxyIP != null ? proxyIP : "");
                break;
            case 3:
                result.success(String.valueOf(getFlutterProxyConfigurations().getProxyPort()));
                break;
            case 4:
                result.success(this.flutterUtils.getDashboardEndpointFlutter());
                break;
            case 5:
                result.success(this.flutterUtils.getBaseUrlFlutter());
                break;
            case 6:
                result.success(this.flutterUtils.getRequestRetryDelayFlutter());
                break;
            case 7:
                result.success(this.flutterUtils.getRequestRetryAttempsFlutter());
                break;
            case 8:
                result.success(this.flutterUtils.getHttpRequestConnectionTimeoutFlutter());
                break;
            case 9:
                result.success(this.flutterUtils.getCorrelationId());
                break;
            case 10:
                result.success(this.flutterUtils.getConversationId());
                break;
            case 11:
                result.success(this.flutterUtils.getStateroom());
                break;
            case 12:
                result.success(this.flutterUtils.getAppVersion());
                break;
            case 13:
                if (this.flutterUtils.isContextualDashboardDateOverride()) {
                    result.success(this.flutterUtils.getContextualDashboardDateOverride());
                } else {
                    result.success("");
                }
                break;
            case 14:
                result.success(this.flutterUtils.getVoyageNumber());
                break;
            case 15:
                result.success(this.voyageStateManager.getState().toString());
                break;
            case 16:
                result.success(this.flutterUtils.getGenericSDUIEndpoint());
                break;
            default:
                result.success("");
                break;
        }
    }

    private final void setupUpdatePageChannel() {
        MethodChannel methodChannel = this.pageUpdateChannel;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler(new MethodChannel.MethodCallHandler() { // from class: com.go.disney.flutter.engines.OnboardSDUIEngine$$ExternalSyntheticLambda2
                public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
                    OnboardSDUIEngine.setupUpdatePageChannel$lambda$8(this.f$0, methodCall, result);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupUpdatePageChannel$lambda$8(OnboardSDUIEngine onboardSDUIEngine, MethodCall methodCall, MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(methodCall, "call");
        Intrinsics.checkNotNullParameter(result, "<unused var>");
        if (Intrinsics.areEqual(methodCall.method, "showErrorBanner")) {
            onboardSDUIEngine.isShowErrorBanner.postValue(Boolean.TRUE);
        }
    }

    @Override // com.go.disney.flutter.engines.FlutterEngineBase
    public void popCurrentPage() {
        MethodChannel methodChannel = this.navigationChannel;
        if (methodChannel != null) {
            methodChannel.invokeMethod("popCurrentPage", (Object) null);
        }
    }

    @Override // com.go.disney.flutter.engines.FlutterEngineBase
    public void refreshInitialPage() {
        MethodChannel methodChannel = this.pageUpdateChannel;
        if (methodChannel != null) {
            methodChannel.invokeMethod("updateReady", (Object) null);
        }
    }

    @Override // com.go.disney.flutter.engines.FlutterEngineBase
    public void disableTransitionAnimation() {
        MethodChannel methodChannel = this.navigationChannel;
        if (methodChannel != null) {
            methodChannel.invokeMethod("disableTransitionAnimation", (Object) null);
        }
    }
}
