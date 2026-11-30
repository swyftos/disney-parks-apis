package com.go.disney.flutter.engines;

import android.app.Activity;
import android.net.Uri;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.go.disney.disneycruise.onboard.app.state.VoyageStateManager;
import com.go.disney.flutter.data.NativeParameterType;
import com.go.disney.flutter.data.mappers.FlutterJsonMapper;
import com.go.disney.flutter.listeners.FinderSearchListener;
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
import org.jivesoftware.smackx.mam.element.MamElements;

/* JADX INFO: compiled from: FinderSearchEngine.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b*\u0018\u0000 d2\u00020\u00012\u00020\u0002:\u0001dB\u007f\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\r¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001c\u0010\u001aJ\u001f\u0010!\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J!\u0010'\u001a\u00020\u00182\b\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J\u0019\u0010+\u001a\u00020\u00182\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0018H\u0016¢\u0006\u0004\b-\u0010\u001aJ\u000f\u0010.\u001a\u00020\u0003H\u0016¢\u0006\u0004\b.\u0010/J3\u00104\u001a\u00020\u00182\u0006\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010#2\b\u00101\u001a\u0004\u0018\u0001002\u0006\u00103\u001a\u000202H\u0016¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0018H\u0016¢\u0006\u0004\b6\u0010\u001aJ\u000f\u00107\u001a\u00020\u0018H\u0016¢\u0006\u0004\b7\u0010\u001aJ\u0017\u00109\u001a\u00020\u00182\u0006\u00108\u001a\u00020\rH\u0016¢\u0006\u0004\b9\u0010:J\u0015\u0010<\u001a\b\u0012\u0004\u0012\u00020\r0;H\u0016¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u0018H\u0016¢\u0006\u0004\b>\u0010\u001aR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010?\u001a\u0004\b@\u0010/\"\u0004\bA\u0010BR$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR$\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010C\u001a\u0004\bH\u0010E\"\u0004\bI\u0010GR$\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010C\u001a\u0004\bJ\u0010E\"\u0004\bK\u0010GR$\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010C\u001a\u0004\bL\u0010E\"\u0004\bM\u0010GR$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\u001c\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010SR\"\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\"\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR\u0016\u0010\u0015\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010c¨\u0006e"}, d2 = {"Lcom/go/disney/flutter/engines/FinderSearchEngine;", "Lcom/go/disney/flutter/engines/FlutterEngineBase;", "Lcom/go/disney/flutter/listeners/FinderSearchListener;", "Lcom/go/disney/flutter/managers/FlutterEngineManager;", "flutterEngineManager", "Lio/flutter/plugin/common/MethodChannel;", "refreshChannel", "nativeParameterChannel", "navigationChannel", "pageUpdateChannel", "", "shiptime", "Landroidx/lifecycle/MutableLiveData;", "", "isShowErrorBanner", "Lcom/go/disney/disneycruise/onboard/app/state/VoyageStateManager;", "voyageStateManager", "Lcom/go/disney/flutter/utils/FlutterUtils;", "flutterUtils", "Lcom/go/disney/flutter/data/mappers/FlutterJsonMapper;", "flutterJsonMapper", "isRefresh", "<init>", "(Lcom/go/disney/flutter/managers/FlutterEngineManager;Lio/flutter/plugin/common/MethodChannel;Lio/flutter/plugin/common/MethodChannel;Lio/flutter/plugin/common/MethodChannel;Lio/flutter/plugin/common/MethodChannel;Ljava/lang/String;Landroidx/lifecycle/MutableLiveData;Lcom/go/disney/disneycruise/onboard/app/state/VoyageStateManager;Lcom/go/disney/flutter/utils/FlutterUtils;Lcom/go/disney/flutter/data/mappers/FlutterJsonMapper;Z)V", "", "setupNativeParameterChannel", "()V", "setupUpdatePageChannel", "setupRefreshPageChannel", "Lcom/go/disney/flutter/data/NativeParameterType;", "type", "Lio/flutter/plugin/common/MethodChannel$Result;", MamElements.MamResultExtension.ELEMENT, "handleNativeParameterType", "(Lcom/go/disney/flutter/data/NativeParameterType;Lio/flutter/plugin/common/MethodChannel$Result;)V", "Lcom/go/disney/flutter/view/DclFlutterBaseFragment$DclFlutterFragmentListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/go/disney/flutter/view/DclFlutterViewModel;", "viewModel", "setupNavigationChannel", "(Lcom/go/disney/flutter/view/DclFlutterBaseFragment$DclFlutterFragmentListener;Lcom/go/disney/flutter/view/DclFlutterViewModel;)V", "Lio/flutter/embedding/engine/FlutterEngine;", "engine", "setupMethodChannels", "(Lio/flutter/embedding/engine/FlutterEngine;)V", "setUpMenuAction", "getEngineFlutterManager", "()Lcom/go/disney/flutter/managers/FlutterEngineManager;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Landroid/app/Activity;", "activity", "setupMethodChannelsHandlers", "(Lcom/go/disney/flutter/view/DclFlutterViewModel;Lcom/go/disney/flutter/view/DclFlutterBaseFragment$DclFlutterFragmentListener;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Landroid/app/Activity;)V", "popCurrentPage", "refreshInitialPage", "showBanner", "updateIsShowBanner", "(Z)V", "Landroidx/lifecycle/LiveData;", "getIsShowBanner", "()Landroidx/lifecycle/LiveData;", "disableTransitionAnimation", "Lcom/go/disney/flutter/managers/FlutterEngineManager;", "getFlutterEngineManager", "setFlutterEngineManager", "(Lcom/go/disney/flutter/managers/FlutterEngineManager;)V", "Lio/flutter/plugin/common/MethodChannel;", "getRefreshChannel", "()Lio/flutter/plugin/common/MethodChannel;", "setRefreshChannel", "(Lio/flutter/plugin/common/MethodChannel;)V", "getNativeParameterChannel", "setNativeParameterChannel", "getNavigationChannel", "setNavigationChannel", "getPageUpdateChannel", "setPageUpdateChannel", "Ljava/lang/String;", "getShiptime", "()Ljava/lang/String;", "setShiptime", "(Ljava/lang/String;)V", "Landroidx/lifecycle/MutableLiveData;", "Lcom/go/disney/disneycruise/onboard/app/state/VoyageStateManager;", "getVoyageStateManager", "()Lcom/go/disney/disneycruise/onboard/app/state/VoyageStateManager;", "setVoyageStateManager", "(Lcom/go/disney/disneycruise/onboard/app/state/VoyageStateManager;)V", "Lcom/go/disney/flutter/utils/FlutterUtils;", "getFlutterUtils", "()Lcom/go/disney/flutter/utils/FlutterUtils;", "setFlutterUtils", "(Lcom/go/disney/flutter/utils/FlutterUtils;)V", "Lcom/go/disney/flutter/data/mappers/FlutterJsonMapper;", "getFlutterJsonMapper", "()Lcom/go/disney/flutter/data/mappers/FlutterJsonMapper;", "setFlutterJsonMapper", "(Lcom/go/disney/flutter/data/mappers/FlutterJsonMapper;)V", "Z", "Companion", "dcl-flutter_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFinderSearchEngine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FinderSearchEngine.kt\ncom/go/disney/flutter/engines/FinderSearchEngine\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,225:1\n1#2:226\n*E\n"})
public final class FinderSearchEngine extends FlutterEngineBase implements FinderSearchListener {
    private FlutterEngineManager flutterEngineManager;
    private FlutterJsonMapper flutterJsonMapper;
    private FlutterUtils flutterUtils;
    private boolean isRefresh;
    private MutableLiveData<Boolean> isShowErrorBanner;
    private MethodChannel nativeParameterChannel;
    private MethodChannel navigationChannel;
    private MethodChannel pageUpdateChannel;
    private MethodChannel refreshChannel;
    private String shiptime;
    private VoyageStateManager voyageStateManager;

    /* JADX INFO: compiled from: FinderSearchEngine.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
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
                iArr[NativeParameterType.VOYAGE_NUMBER.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[NativeParameterType.VOYAGE_STATUS.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[NativeParameterType.SEARCH_LANDING_URL.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[NativeParameterType.SEARCH_RESULTS_URL.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.go.disney.flutter.engines.FlutterEngineBase
    public void setUpMenuAction() {
    }

    public /* synthetic */ FinderSearchEngine(FlutterEngineManager flutterEngineManager, MethodChannel methodChannel, MethodChannel methodChannel2, MethodChannel methodChannel3, MethodChannel methodChannel4, String str, MutableLiveData mutableLiveData, VoyageStateManager voyageStateManager, FlutterUtils flutterUtils, FlutterJsonMapper flutterJsonMapper, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(flutterEngineManager, (i & 2) != 0 ? null : methodChannel, (i & 4) != 0 ? null : methodChannel2, (i & 8) != 0 ? null : methodChannel3, (i & 16) != 0 ? null : methodChannel4, (i & 32) != 0 ? null : str, (i & 64) != 0 ? new MutableLiveData(Boolean.FALSE) : mutableLiveData, voyageStateManager, flutterUtils, flutterJsonMapper, (i & 1024) != 0 ? false : z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public FinderSearchEngine(FlutterEngineManager flutterEngineManager, MethodChannel methodChannel, MethodChannel methodChannel2, MethodChannel methodChannel3, MethodChannel methodChannel4, String str, MutableLiveData<Boolean> isShowErrorBanner, VoyageStateManager voyageStateManager, FlutterUtils flutterUtils, FlutterJsonMapper flutterJsonMapper, boolean z) {
        super(null, null, null, null, null, null, 63, null);
        Intrinsics.checkNotNullParameter(flutterEngineManager, "flutterEngineManager");
        Intrinsics.checkNotNullParameter(isShowErrorBanner, "isShowErrorBanner");
        Intrinsics.checkNotNullParameter(voyageStateManager, "voyageStateManager");
        Intrinsics.checkNotNullParameter(flutterUtils, "flutterUtils");
        Intrinsics.checkNotNullParameter(flutterJsonMapper, "flutterJsonMapper");
        this.flutterEngineManager = flutterEngineManager;
        this.refreshChannel = methodChannel;
        this.nativeParameterChannel = methodChannel2;
        this.navigationChannel = methodChannel3;
        this.pageUpdateChannel = methodChannel4;
        this.shiptime = str;
        this.isShowErrorBanner = isShowErrorBanner;
        this.voyageStateManager = voyageStateManager;
        this.flutterUtils = flutterUtils;
        this.flutterJsonMapper = flutterJsonMapper;
        this.isRefresh = z;
    }

    @Override // com.go.disney.flutter.engines.FlutterEngineBase
    public void setupMethodChannels(FlutterEngine engine) {
        BinaryMessenger binaryMessenger = setupCommonMethodChannels(engine);
        if (binaryMessenger != null) {
            StandardMethodCodec standardMethodCodec = StandardMethodCodec.INSTANCE;
            this.nativeParameterChannel = new MethodChannel(binaryMessenger, "com.disney.disneycruiseline/NativeParameter", standardMethodCodec, getTaskQueue());
            this.navigationChannel = new MethodChannel(binaryMessenger, "com.disney.disneycruiseline/Navigation", standardMethodCodec, getTaskQueue());
            this.pageUpdateChannel = new MethodChannel(binaryMessenger, "com.disney.disneycruiseline/PageUpdate", standardMethodCodec, getTaskQueue());
            this.refreshChannel = new MethodChannel(binaryMessenger, "com.disney.disneycruiseline/Refresh", standardMethodCodec, getTaskQueue());
        }
    }

    @Override // com.go.disney.flutter.engines.FlutterEngineBase
    /* JADX INFO: renamed from: getEngineFlutterManager, reason: from getter */
    public FlutterEngineManager getFlutterEngineManager() {
        return this.flutterEngineManager;
    }

    private final void setupNativeParameterChannel() {
        MethodChannel methodChannel = this.nativeParameterChannel;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler(new MethodChannel.MethodCallHandler() { // from class: com.go.disney.flutter.engines.FinderSearchEngine$$ExternalSyntheticLambda2
                @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
                public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
                    FinderSearchEngine.setupNativeParameterChannel$lambda$4(this.f$0, methodCall, result);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupNativeParameterChannel$lambda$4(FinderSearchEngine finderSearchEngine, MethodCall call, MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        if (Intrinsics.areEqual(call.method, "nativeParameter")) {
            Object obj = call.arguments;
            String str = obj instanceof String ? (String) obj : null;
            if (str != null) {
                NativeParameterType nativeParameterTypeFromType = NativeParameterType.INSTANCE.fromType(str);
                if (nativeParameterTypeFromType != null) {
                    finderSearchEngine.handleNativeParameterType(nativeParameterTypeFromType, result);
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

    private final void setupUpdatePageChannel() {
        MethodChannel methodChannel = this.pageUpdateChannel;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler(new MethodChannel.MethodCallHandler() { // from class: com.go.disney.flutter.engines.FinderSearchEngine$$ExternalSyntheticLambda1
                @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
                public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
                    FinderSearchEngine.setupUpdatePageChannel$lambda$5(this.f$0, methodCall, result);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupUpdatePageChannel$lambda$5(FinderSearchEngine finderSearchEngine, MethodCall call, MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, "<unused var>");
        if (Intrinsics.areEqual(call.method, "showErrorBanner")) {
            finderSearchEngine.isShowErrorBanner.postValue(Boolean.TRUE);
        }
    }

    private final void setupRefreshPageChannel() {
        MethodChannel methodChannel = this.refreshChannel;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler(new MethodChannel.MethodCallHandler() { // from class: com.go.disney.flutter.engines.FinderSearchEngine$$ExternalSyntheticLambda0
                @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
                public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
                    FinderSearchEngine.setupRefreshPageChannel$lambda$6(this.f$0, methodCall, result);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupRefreshPageChannel$lambda$6(FinderSearchEngine finderSearchEngine, MethodCall call, MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        if (Intrinsics.areEqual(call.method, "refresh")) {
            finderSearchEngine.isRefresh = true;
            result.success(null);
        } else {
            result.notImplemented();
        }
    }

    @Override // com.go.disney.flutter.engines.FlutterEngineBase
    public void setupMethodChannelsHandlers(DclFlutterViewModel viewModel, DclFlutterBaseFragment.DclFlutterFragmentListener listener, AuthenticationManager authenticationManager, Activity activity) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(activity, "activity");
        setupCommonMethodChannelsHandlers(viewModel, listener);
        setupNativeParameterChannel();
        setupNavigationChannel(listener, viewModel);
        setupUpdatePageChannel();
        setupRefreshPageChannel();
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
                result.success(this.flutterUtils.getVoyageNumber());
                break;
            case 14:
                result.success(this.voyageStateManager.getState().toString());
                break;
            case 15:
                result.success(this.flutterUtils.getSearchLandingURL());
                break;
            case 16:
                result.success(this.flutterUtils.getSearchResultsURL());
                break;
            default:
                result.success("");
                break;
        }
    }

    private final void setupNavigationChannel(final DclFlutterBaseFragment.DclFlutterFragmentListener listener, final DclFlutterViewModel viewModel) {
        MethodChannel methodChannel = this.navigationChannel;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler(new MethodChannel.MethodCallHandler() { // from class: com.go.disney.flutter.engines.FinderSearchEngine$$ExternalSyntheticLambda3
                @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
                public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
                    FinderSearchEngine.setupNavigationChannel$lambda$9(viewModel, listener, methodCall, result);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupNavigationChannel$lambda$9(DclFlutterViewModel dclFlutterViewModel, DclFlutterBaseFragment.DclFlutterFragmentListener dclFlutterFragmentListener, MethodCall call, MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        String str = call.method;
        if (Intrinsics.areEqual(str, "deeplinkToNative")) {
            Object obj = call.arguments;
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
            Object obj2 = call.arguments;
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Boolean");
            if (!((Boolean) obj2).booleanValue()) {
                dclFlutterViewModel.closeView(true);
                return;
            } else {
                dclFlutterViewModel.setHandleBackPress(true);
                return;
            }
        }
        result.notImplemented();
    }

    @Override // com.go.disney.flutter.engines.FlutterEngineBase
    public void popCurrentPage() {
        MethodChannel methodChannel = this.navigationChannel;
        if (methodChannel != null) {
            methodChannel.invokeMethod("popCurrentPage", null);
        }
    }

    @Override // com.go.disney.flutter.engines.FlutterEngineBase
    public void refreshInitialPage() {
        MethodChannel methodChannel = this.refreshChannel;
        if (methodChannel != null) {
            methodChannel.invokeMethod("refresh", null);
        }
        this.isRefresh = false;
    }

    @Override // com.go.disney.flutter.listeners.FinderSearchListener
    public void updateIsShowBanner(boolean showBanner) {
        this.isShowErrorBanner.setValue(Boolean.valueOf(showBanner));
    }

    @Override // com.go.disney.flutter.listeners.FinderSearchListener
    public LiveData<Boolean> getIsShowBanner() {
        return this.isShowErrorBanner;
    }

    @Override // com.go.disney.flutter.engines.FlutterEngineBase
    public void disableTransitionAnimation() {
        MethodChannel methodChannel = this.navigationChannel;
        if (methodChannel != null) {
            methodChannel.invokeMethod("disableTransitionAnimation", null);
        }
    }
}
