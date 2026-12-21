package com.go.disney.flutter.engines;

import android.app.Activity;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.flutter.data.NativeParameterType;
import com.go.disney.flutter.data.model.DclFlutterExploreData;
import com.go.disney.flutter.managers.FlutterEngineManager;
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

/* JADX INFO: compiled from: SecretSettingsEngine.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\u0018\u0000 ;2\u00020\u0001:\u0001;BM\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J3\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0010H\u0016¢\u0006\u0004\b!\u0010\u0014J\u000f\u0010\"\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\"\u0010\u0014J\u000f\u0010#\u001a\u00020\u0010H\u0016¢\u0006\u0004\b#\u0010\u0014R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u0016\"\u0004\b&\u0010'R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010(\u001a\u0004\b-\u0010*\"\u0004\b.\u0010,R$\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010(\u001a\u0004\b/\u0010*\"\u0004\b0\u0010,R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:¨\u0006<"}, d2 = {"Lcom/go/disney/flutter/engines/SecretSettingsEngine;", "Lcom/go/disney/flutter/engines/FlutterEngineBase;", "Lcom/go/disney/flutter/managers/FlutterEngineManager;", "flutterEngineManager", "Lio/flutter/plugin/common/MethodChannel;", "nativeParameterChannel", "navigationChannel", "refreshChannel", "Lcom/go/disney/flutter/data/model/DclFlutterExploreData;", "exploreData", "", "reservationId", "<init>", "(Lcom/go/disney/flutter/managers/FlutterEngineManager;Lio/flutter/plugin/common/MethodChannel;Lio/flutter/plugin/common/MethodChannel;Lio/flutter/plugin/common/MethodChannel;Lcom/go/disney/flutter/data/model/DclFlutterExploreData;Ljava/lang/String;)V", "Lio/flutter/embedding/engine/FlutterEngine;", "engine", "", "setupMethodChannels", "(Lio/flutter/embedding/engine/FlutterEngine;)V", "setUpMenuAction", "()V", "getEngineFlutterManager", "()Lcom/go/disney/flutter/managers/FlutterEngineManager;", "Lcom/go/disney/flutter/view/DclFlutterViewModel;", "viewModel", "Lcom/go/disney/flutter/view/DclFlutterBaseFragment$DclFlutterFragmentListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Landroid/app/Activity;", "activity", "setupMethodChannelsHandlers", "(Lcom/go/disney/flutter/view/DclFlutterViewModel;Lcom/go/disney/flutter/view/DclFlutterBaseFragment$DclFlutterFragmentListener;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Landroid/app/Activity;)V", "popCurrentPage", "refreshInitialPage", "disableTransitionAnimation", "Lcom/go/disney/flutter/managers/FlutterEngineManager;", "getFlutterEngineManager", "setFlutterEngineManager", "(Lcom/go/disney/flutter/managers/FlutterEngineManager;)V", "Lio/flutter/plugin/common/MethodChannel;", "getNativeParameterChannel", "()Lio/flutter/plugin/common/MethodChannel;", "setNativeParameterChannel", "(Lio/flutter/plugin/common/MethodChannel;)V", "getNavigationChannel", "setNavigationChannel", "getRefreshChannel", "setRefreshChannel", "Lcom/go/disney/flutter/data/model/DclFlutterExploreData;", "getExploreData", "()Lcom/go/disney/flutter/data/model/DclFlutterExploreData;", "setExploreData", "(Lcom/go/disney/flutter/data/model/DclFlutterExploreData;)V", "Ljava/lang/String;", "getReservationId", "()Ljava/lang/String;", "setReservationId", "(Ljava/lang/String;)V", "Companion", "dcl-flutter_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class SecretSettingsEngine extends FlutterEngineBase {
    private DclFlutterExploreData exploreData;
    private FlutterEngineManager flutterEngineManager;
    private MethodChannel nativeParameterChannel;
    private MethodChannel navigationChannel;
    private MethodChannel refreshChannel;
    private String reservationId;

    /* JADX INFO: compiled from: SecretSettingsEngine.kt */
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

    public /* synthetic */ SecretSettingsEngine(FlutterEngineManager flutterEngineManager, MethodChannel methodChannel, MethodChannel methodChannel2, MethodChannel methodChannel3, DclFlutterExploreData dclFlutterExploreData, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(flutterEngineManager, (i & 2) != 0 ? null : methodChannel, (i & 4) != 0 ? null : methodChannel2, (i & 8) != 0 ? null : methodChannel3, (i & 16) != 0 ? null : dclFlutterExploreData, (i & 32) != 0 ? null : str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public SecretSettingsEngine(FlutterEngineManager flutterEngineManager, MethodChannel methodChannel, MethodChannel methodChannel2, MethodChannel methodChannel3, DclFlutterExploreData dclFlutterExploreData, String str) {
        super(null, null, null, null, null, null, 63, null);
        Intrinsics.checkNotNullParameter(flutterEngineManager, "flutterEngineManager");
        this.flutterEngineManager = flutterEngineManager;
        this.nativeParameterChannel = methodChannel;
        this.navigationChannel = methodChannel2;
        this.refreshChannel = methodChannel3;
        this.exploreData = dclFlutterExploreData;
        this.reservationId = str;
    }

    @Override // com.go.disney.flutter.engines.FlutterEngineBase
    public void setupMethodChannels(FlutterEngine engine) {
        BinaryMessenger binaryMessenger = setupCommonMethodChannels(engine);
        this.nativeParameterChannel = binaryMessenger != null ? new MethodChannel(binaryMessenger, "com.disney.disneycruiseline/NativeParameter", StandardMethodCodec.INSTANCE, getTaskQueue()) : null;
        this.navigationChannel = binaryMessenger != null ? new MethodChannel(binaryMessenger, "com.disney.disneycruiseline/Navigation", StandardMethodCodec.INSTANCE, getTaskQueue()) : null;
        MethodChannel methodChannel = binaryMessenger != null ? new MethodChannel(binaryMessenger, "com.disney.disneycruiseline/Refresh", StandardMethodCodec.INSTANCE, getTaskQueue()) : null;
        this.refreshChannel = methodChannel;
        if (methodChannel != null) {
            methodChannel.invokeMethod("refresh", (Object) null);
        }
    }

    @Override // com.go.disney.flutter.engines.FlutterEngineBase
    /* JADX INFO: renamed from: getEngineFlutterManager, reason: from getter */
    public FlutterEngineManager getFlutterEngineManager() {
        return this.flutterEngineManager;
    }

    @Override // com.go.disney.flutter.engines.FlutterEngineBase
    public void setupMethodChannelsHandlers(final DclFlutterViewModel viewModel, DclFlutterBaseFragment.DclFlutterFragmentListener listener, final AuthenticationManager authenticationManager, Activity activity) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(activity, "activity");
        setupCommonMethodChannelsHandlers(viewModel, listener);
        MethodChannel methodChannel = this.nativeParameterChannel;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler(new MethodChannel.MethodCallHandler() { // from class: com.go.disney.flutter.engines.SecretSettingsEngine$$ExternalSyntheticLambda0
                public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
                    SecretSettingsEngine.setupMethodChannelsHandlers$lambda$7(this.f$0, authenticationManager, viewModel, methodCall, result);
                }
            });
        }
        MethodChannel methodChannel2 = this.navigationChannel;
        if (methodChannel2 != null) {
            methodChannel2.setMethodCallHandler(new MethodChannel.MethodCallHandler() { // from class: com.go.disney.flutter.engines.SecretSettingsEngine$$ExternalSyntheticLambda1
                public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
                    SecretSettingsEngine.setupMethodChannelsHandlers$lambda$9(viewModel, methodCall, result);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupMethodChannelsHandlers$lambda$7(SecretSettingsEngine secretSettingsEngine, AuthenticationManager authenticationManager, DclFlutterViewModel dclFlutterViewModel, MethodCall methodCall, MethodChannel.Result result) {
        String reservationId;
        String atHomeConfig;
        String correlationId;
        String staterooms;
        String conversationId;
        String shipName;
        String proxyServer;
        String proxyPort;
        Intrinsics.checkNotNullParameter(methodCall, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        if (Intrinsics.areEqual(methodCall.method, "nativeParameter")) {
            Object obj = methodCall.arguments;
            String str = obj instanceof String ? (String) obj : null;
            if (str != null) {
                NativeParameterType nativeParameterTypeFromType = NativeParameterType.INSTANCE.fromType(str);
                if (nativeParameterTypeFromType != null) {
                    String str2 = "";
                    switch (WhenMappings.$EnumSwitchMapping$0[nativeParameterTypeFromType.ordinal()]) {
                        case 1:
                            if (authenticationManager != null) {
                                dclFlutterViewModel.getAccessToken(authenticationManager, result);
                            }
                            break;
                        case 2:
                            DclFlutterExploreData dclFlutterExploreData = secretSettingsEngine.exploreData;
                            if (dclFlutterExploreData != null && (reservationId = dclFlutterExploreData.getReservationId()) != null) {
                                str2 = reservationId;
                            }
                            result.success(str2);
                            break;
                        case 3:
                            DclFlutterExploreData dclFlutterExploreData2 = secretSettingsEngine.exploreData;
                            if (dclFlutterExploreData2 != null && (atHomeConfig = dclFlutterExploreData2.getAtHomeConfig()) != null) {
                                str2 = atHomeConfig;
                            }
                            result.success(str2);
                            break;
                        case 4:
                            DclFlutterExploreData dclFlutterExploreData3 = secretSettingsEngine.exploreData;
                            if (dclFlutterExploreData3 != null && (correlationId = dclFlutterExploreData3.getCorrelationId()) != null) {
                                str2 = correlationId;
                            }
                            result.success(str2);
                            break;
                        case 5:
                            DclFlutterExploreData dclFlutterExploreData4 = secretSettingsEngine.exploreData;
                            if (dclFlutterExploreData4 != null && (staterooms = dclFlutterExploreData4.getStaterooms()) != null) {
                                str2 = staterooms;
                            }
                            result.success(str2);
                            break;
                        case 6:
                            DclFlutterExploreData dclFlutterExploreData5 = secretSettingsEngine.exploreData;
                            if (dclFlutterExploreData5 != null && (conversationId = dclFlutterExploreData5.getConversationId()) != null) {
                                str2 = conversationId;
                            }
                            result.success(str2);
                            break;
                        case 7:
                            DclFlutterExploreData dclFlutterExploreData6 = secretSettingsEngine.exploreData;
                            if (dclFlutterExploreData6 != null && (shipName = dclFlutterExploreData6.getShipName()) != null) {
                                str2 = shipName;
                            }
                            result.success(str2);
                            break;
                        case 8:
                            DclFlutterExploreData dclFlutterExploreData7 = secretSettingsEngine.exploreData;
                            if (dclFlutterExploreData7 != null && (proxyServer = dclFlutterExploreData7.getProxyServer()) != null) {
                                str2 = proxyServer;
                            }
                            result.success(str2);
                            break;
                        case 9:
                            DclFlutterExploreData dclFlutterExploreData8 = secretSettingsEngine.exploreData;
                            if (dclFlutterExploreData8 != null && (proxyPort = dclFlutterExploreData8.getProxyPort()) != null) {
                                str2 = proxyPort;
                            }
                            result.success(str2);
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
    public static final void setupMethodChannelsHandlers$lambda$9(DclFlutterViewModel dclFlutterViewModel, MethodCall methodCall, MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(methodCall, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        if (Intrinsics.areEqual(methodCall.method, "deeplinkToNative")) {
            Object obj = methodCall.arguments;
            String str = obj instanceof String ? (String) obj : null;
            if (str != null) {
                dclFlutterViewModel.deepLinkNavigation(str);
                return;
            }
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
    }
}
