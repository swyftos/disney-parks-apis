package com.disney.flutter_identity.flutter_identity_sdk;

import android.content.Context;
import android.util.Log;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.disney.flutter.oneid_flutter.common.ConstantsKt;
import com.disney.flutter_identity.flutter_identity_sdk.common.ExtensionsKt;
import com.disney.flutter_identity.flutter_identity_sdk.common.IdentityStatus;
import com.disney.flutter_identity.flutter_identity_sdk.common.MappersKt;
import com.disney.flutter_identity.flutter_identity_sdk.common.MethodName;
import com.disney.id.android.APIResult;
import com.disney.id.android.Config;
import com.disney.id.android.Identity;
import com.disney.id.android.bridge.BridgeResult;
import com.disney.id.android.core.configuration.Environment;
import com.disney.id.android.core.configuration.IdentityConfig;
import com.disney.id.android.core.consenttoken.ConsentToken;
import com.disney.id.android.core.state.IdentityEvent;
import com.disney.id.android.core.state.IdentityState;
import com.disney.id.android.core.token.Token;
import com.disney.id.android.error.IdentitySDKError;
import com.disney.id.android.error.IdentitySDKErrorCode;
import com.disney.id.android.lightbox.WebToNativeBridgeBase;
import com.disney.id.android.model.NotInitialized;
import com.disney.wdpro.commons.deeplink.DeepLinkResortHybrid;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: FlutterIdentitySdkPlugin.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 72\u00020\u00012\u00020\u00022\u00020\u0003:\u00017B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0018\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0018\u0010\u001f\u001a\u00020\u00142\u0006\u0010 \u001a\u00020!2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u001a\u0010\"\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010#\u001a\u0004\u0018\u00010$H\u0002J\u0010\u0010%\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010&\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010'\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010(\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010)\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0018\u0010*\u001a\u00020\u00142\u0006\u0010+\u001a\u00020,2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010-\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010.\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010/\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u00100\u001a\u00020\u00142\u0006\u00101\u001a\u00020\u0016H\u0016J\u0010\u00102\u001a\u00020\u00142\u0006\u00101\u001a\u000203H\u0016J\b\u00104\u001a\u00020\u0014H\u0016J\u0010\u00105\u001a\u00020\u00142\u0006\u00101\u001a\u000203H\u0016J\b\u00106\u001a\u00020\u0014H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Lcom/disney/flutter_identity/flutter_identity_sdk/FlutterIdentitySdkPlugin;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;", "Lio/flutter/embedding/engine/plugins/activity/ActivityAware;", "<init>", "()V", "channel", "Lio/flutter/plugin/common/MethodChannel;", "customScope", "Lkotlinx/coroutines/CoroutineScope;", "getCustomScope", "()Lkotlinx/coroutines/CoroutineScope;", "_status", "Lcom/disney/flutter_identity/flutter_identity_sdk/common/IdentityStatus;", "context", "Landroid/content/Context;", "eventObserver", "Lkotlinx/coroutines/Job;", "stateObserver", "onAttachedToEngine", "", "flutterPluginBinding", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "onMethodCall", "call", "Lio/flutter/plugin/common/MethodCall;", "result", "Lio/flutter/plugin/common/MethodChannel$Result;", "onIdentityEventChange", "eventChange", "Lcom/disney/id/android/core/state/IdentityEvent;", "onIdentityState", "state", "Lcom/disney/id/android/core/state/IdentityState;", "initialize", "arguments", "", BridgeResult.LOGIN, WebToNativeBridgeBase.LIGHTBOX_EVENT_LOGOUT, "isLoggedIn", "launchProfile", "isHighTrust", "getSessionData", "forceRefresh", "", BridgeResult.REAUTH, ConstantsKt.CREATE_ACCOUNT, "getConsentToken", "onDetachedFromEngine", "binding", "onAttachedToActivity", "Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;", "onDetachedFromActivityForConfigChanges", "onReattachedToActivityForConfigChanges", "onDetachedFromActivity", "Companion", "flutter_identity_sdk_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class FlutterIdentitySdkPlugin implements FlutterPlugin, MethodChannel.MethodCallHandler, ActivityAware {
    public static final String IDENTITY_TAG = "Flutter-Identity-SDK";
    private MethodChannel channel;
    private Context context;
    private Job eventObserver;
    private Job stateObserver;
    private final CoroutineScope customScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
    private IdentityStatus _status = IdentityStatus.INITIALIZING;

    /* JADX INFO: compiled from: FlutterIdentitySdkPlugin.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[MethodName.values().length];
            try {
                iArr[MethodName.INITIALIZE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MethodName.LOGIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MethodName.LOGOUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MethodName.IS_LOGGED_IN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[MethodName.LAUNCH_PROFILE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[MethodName.IS_HIGH_TRUST.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[MethodName.GET_SESSION_DATA.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[MethodName.CREATE_ACCOUNT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[MethodName.REAUTH.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[MethodName.GET_CONSENT_TOKEN.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[IdentityState.values().length];
            try {
                iArr2[IdentityState.NOT_INITIALIZED.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[IdentityState.INITIALIZING.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[IdentityState.PERMANENT_FAILURE.ordinal()] = 3;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[IdentityState.READY.ordinal()] = 4;
            } catch (NoSuchFieldError unused14) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public final CoroutineScope getCustomScope() {
        return this.customScope;
    }

    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        Intrinsics.checkNotNullParameter(flutterPluginBinding, "flutterPluginBinding");
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "flutter_identity_sdk");
        this.channel = methodChannel;
        methodChannel.setMethodCallHandler(this);
    }

    public void onMethodCall(MethodCall call, MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        MethodName.Companion companion = MethodName.INSTANCE;
        String str = call.method;
        Intrinsics.checkNotNullExpressionValue(str, "method");
        MethodName methodNameFromString = companion.fromString(str);
        switch (methodNameFromString == null ? -1 : WhenMappings.$EnumSwitchMapping$0[methodNameFromString.ordinal()]) {
            case 1:
                initialize(result, call.arguments);
                break;
            case 2:
                login(result);
                break;
            case 3:
                logout(result);
                break;
            case 4:
                isLoggedIn(result);
                break;
            case 5:
                launchProfile(result);
                break;
            case 6:
                isHighTrust(result);
                break;
            case OTResponseCode.CORRUPTED_DATA_RESPONSE /* 7 */:
                getSessionData(true, result);
                break;
            case 8:
                createAccount(result);
                break;
            case OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA /* 9 */:
                reauth(result);
                break;
            case 10:
                getConsentToken(result);
                break;
            default:
                result.notImplemented();
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onIdentityEventChange(IdentityEvent eventChange) {
        Log.d(IDENTITY_TAG, "Event Change: " + eventChange.name());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void onIdentityState(IdentityState state, MethodChannel.Result result) throws NoWhenBranchMatchedException {
        IdentityStatus identityStatus;
        Log.d(IDENTITY_TAG, "Identity state changed: " + state.name() + " with Result: " + result);
        int i = WhenMappings.$EnumSwitchMapping$1[state.ordinal()];
        if (i == 1 || i == 2) {
            identityStatus = IdentityStatus.INITIALIZING;
        } else if (i == 3) {
            identityStatus = IdentityStatus.FAILURE;
            Log.d(IDENTITY_TAG, "PERMANENT FAILURE...");
            result.error("500", "PERMANENT_FAILURE", "PERMANENT_FAILURE");
        } else {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            identityStatus = IdentityStatus.READY;
            try {
                Identity identityShared = Identity.INSTANCE.shared();
                Job job = this.eventObserver;
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
                this.eventObserver = BuildersKt.launch$default(this.customScope, Dispatchers.getDefault(), (CoroutineStart) null, new FlutterIdentitySdkPlugin$onIdentityState$2$1$1(identityShared, this, null), 2, (Object) null);
                Log.d(IDENTITY_TAG, "SDK Initialized...");
                if (this._status != IdentityStatus.READY) {
                    result.success("true");
                }
            } catch (Exception e) {
                Log.e(IDENTITY_TAG, IdentityStatus.FAILURE + " " + e.getMessage());
                result.error("500", e.getMessage(), e.getStackTrace());
            }
        }
        this._status = identityStatus;
    }

    private final void initialize(MethodChannel.Result result, Object arguments) {
        Log.d(IDENTITY_TAG, "Initialize with Result: " + result);
        Job job = this.stateObserver;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Map map = arguments instanceof Map ? (Map) arguments : null;
        Object obj = map != null ? map.get("clientId") : null;
        String str = obj instanceof String ? (String) obj : null;
        if (str == null) {
            str = "TPR-ORE-MOBILE.AND";
        }
        Object obj2 = map != null ? map.get(AssuranceConstants.DataStoreKeys.ENVIRONMENT) : null;
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        if (str2 == null) {
            str2 = "qa";
        }
        String lowerCase = str2.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        IdentityConfig identityConfig = new IdentityConfig(Intrinsics.areEqual(lowerCase, "prod") ? Environment.PROD.INSTANCE : Environment.QA.INSTANCE, str, Config.LANGUAGE_DEFAULT);
        this.stateObserver = BuildersKt.launch$default(this.customScope, (CoroutineContext) null, (CoroutineStart) null, new C00741(result, null), 3, (Object) null);
        BuildersKt.launch$default(this.customScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2(identityConfig, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.disney.flutter_identity.flutter_identity_sdk.FlutterIdentitySdkPlugin$initialize$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FlutterIdentitySdkPlugin.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.flutter_identity.flutter_identity_sdk.FlutterIdentitySdkPlugin$initialize$1", f = "FlutterIdentitySdkPlugin.kt", i = {}, l = {114}, m = "invokeSuspend", n = {}, s = {})
    static final class C00741 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MethodChannel.Result $result;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00741(MethodChannel.Result result, Continuation<? super C00741> continuation) {
            super(2, continuation);
            this.$result = result;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FlutterIdentitySdkPlugin.this.new C00741(this.$result, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<IdentityState> state = Identity.INSTANCE.getState();
                final FlutterIdentitySdkPlugin flutterIdentitySdkPlugin = FlutterIdentitySdkPlugin.this;
                final MethodChannel.Result result = this.$result;
                this.label = 1;
                if (state.collect(new FlowCollector() { // from class: com.disney.flutter_identity.flutter_identity_sdk.FlutterIdentitySdkPlugin.initialize.1.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((IdentityState) obj2, (Continuation<? super Unit>) continuation);
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public final Object emit(IdentityState identityState, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
                        flutterIdentitySdkPlugin.onIdentityState(identityState, result);
                        return Unit.INSTANCE;
                    }
                }, (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: com.disney.flutter_identity.flutter_identity_sdk.FlutterIdentitySdkPlugin$initialize$2, reason: invalid class name */
    /* JADX INFO: compiled from: FlutterIdentitySdkPlugin.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.flutter_identity.flutter_identity_sdk.FlutterIdentitySdkPlugin$initialize$2", f = "FlutterIdentitySdkPlugin.kt", i = {}, l = {120}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ IdentityConfig $config;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(IdentityConfig identityConfig, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$config = identityConfig;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FlutterIdentitySdkPlugin.this.new AnonymousClass2(this.$config, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Identity.Companion companion = Identity.INSTANCE;
                Context context = FlutterIdentitySdkPlugin.this.context;
                Intrinsics.checkNotNull(context);
                this.label = 1;
                if (companion.initialize(context, this.$config, FlutterIdentitySdkPlugin.this.getCustomScope(), (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.disney.flutter_identity.flutter_identity_sdk.FlutterIdentitySdkPlugin$login$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FlutterIdentitySdkPlugin.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.flutter_identity.flutter_identity_sdk.FlutterIdentitySdkPlugin$login$1", f = "FlutterIdentitySdkPlugin.kt", i = {1, 2, 2}, l = {126, 129, 130}, m = "invokeSuspend", n = {"apiResult", "apiResult", "guestDataResult"}, s = {"L$0", "L$0", "L$1"})
    static final class C00771 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MethodChannel.Result $result;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00771(MethodChannel.Result result, Continuation<? super C00771> continuation) {
            super(2, continuation);
            this.$result = result;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FlutterIdentitySdkPlugin.this.new C00771(this.$result, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:25:0x00a0  */
        /* JADX WARN: Code duplicated, block: B:31:0x00cc  */
        /* JADX WARN: Code duplicated, block: B:33:0x00d4  */
        public final Object invokeSuspend(Object obj) throws NotInitialized {
            APIResult aPIResult;
            APIResult aPIResult2;
            Object token$default;
            APIResult aPIResult3;
            APIResult aPIResult4;
            IdentitySDKError error;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Identity identityShared = Identity.INSTANCE.shared();
                Context context = FlutterIdentitySdkPlugin.this.context;
                Intrinsics.checkNotNull(context);
                this.label = 1;
                obj = Identity.launchIdentityFlow$default(identityShared, context, null, (Continuation) this, 2, null);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i == 2) {
                    aPIResult = (APIResult) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    aPIResult2 = (APIResult) obj;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(aPIResult);
                    this.L$1 = aPIResult2;
                    this.label = 3;
                    token$default = Identity.getToken$default(Identity.INSTANCE.shared(), null, false, (Continuation) this, 3, null);
                    if (token$default != coroutine_suspended) {
                        aPIResult3 = aPIResult2;
                        obj = token$default;
                    }
                    return coroutine_suspended;
                }
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aPIResult3 = (APIResult) this.L$1;
                ResultKt.throwOnFailure(obj);
            }
            aPIResult4 = (APIResult) obj;
            if (aPIResult3.getError() == null || aPIResult4.getError() != null) {
                MethodChannel.Result result = this.$result;
                error = aPIResult3.getError();
                if (error == null) {
                    error = aPIResult4.getError();
                }
                ExtensionsKt.identityError(result, error);
            } else {
                Map<String, ?> sessionMap = MappersKt.getSessionMap(aPIResult3, aPIResult4);
                Log.d(FlutterIdentitySdkPlugin.IDENTITY_TAG, "SessionData: " + sessionMap);
                this.$result.success(sessionMap);
            }
            return Unit.INSTANCE;
            aPIResult = (APIResult) obj;
            if (aPIResult.getError() == null && aPIResult.getValue() != null) {
                this.L$0 = SpillingKt.nullOutSpilledVariable(aPIResult);
                this.label = 2;
                obj = Identity.getGuest$default(Identity.INSTANCE.shared(), true, null, (Continuation) this, 2, null);
                if (obj != coroutine_suspended) {
                    aPIResult2 = (APIResult) obj;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(aPIResult);
                    this.L$1 = aPIResult2;
                    this.label = 3;
                    token$default = Identity.getToken$default(Identity.INSTANCE.shared(), null, false, (Continuation) this, 3, null);
                    if (token$default != coroutine_suspended) {
                        aPIResult3 = aPIResult2;
                        obj = token$default;
                        aPIResult4 = (APIResult) obj;
                        if (aPIResult3.getError() == null) {
                            MethodChannel.Result result2 = this.$result;
                            error = aPIResult3.getError();
                            if (error == null) {
                                error = aPIResult4.getError();
                            }
                            ExtensionsKt.identityError(result2, error);
                        } else {
                            MethodChannel.Result result3 = this.$result;
                            error = aPIResult3.getError();
                            if (error == null) {
                                error = aPIResult4.getError();
                            }
                            ExtensionsKt.identityError(result3, error);
                        }
                    }
                }
                return coroutine_suspended;
            }
            ExtensionsKt.identityError(this.$result, aPIResult.getError());
            Boxing.boxInt(Log.d(FlutterIdentitySdkPlugin.IDENTITY_TAG, "login error: " + aPIResult.getError()));
            return Unit.INSTANCE;
        }
    }

    private final void login(MethodChannel.Result result) {
        BuildersKt.launch$default(this.customScope, (CoroutineContext) null, (CoroutineStart) null, new C00771(result, null), 3, (Object) null);
    }

    private final void logout(MethodChannel.Result result) {
        Identity.logout$default(Identity.INSTANCE.shared(), null, 1, null);
        result.success(true);
    }

    private final void isLoggedIn(MethodChannel.Result result) {
        result.success(Boolean.valueOf(Identity.INSTANCE.shared().isLoggedIn()));
    }

    /* JADX INFO: renamed from: com.disney.flutter_identity.flutter_identity_sdk.FlutterIdentitySdkPlugin$launchProfile$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FlutterIdentitySdkPlugin.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.flutter_identity.flutter_identity_sdk.FlutterIdentitySdkPlugin$launchProfile$1", f = "FlutterIdentitySdkPlugin.kt", i = {1}, l = {158, 159}, m = "invokeSuspend", n = {"profileResult"}, s = {"L$0"})
    static final class C00761 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MethodChannel.Result $result;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00761(MethodChannel.Result result, Continuation<? super C00761> continuation) {
            super(2, continuation);
            this.$result = result;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FlutterIdentitySdkPlugin.this.new C00761(this.$result, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0067  */
        /* JADX WARN: Code duplicated, block: B:21:0x006f  */
        /* JADX WARN: Code duplicated, block: B:23:0x0075  */
        /* JADX WARN: Code duplicated, block: B:25:0x007d  */
        public final Object invokeSuspend(Object obj) throws NotInitialized {
            APIResult aPIResult;
            APIResult aPIResult2;
            IdentitySDKError error;
            IdentitySDKError error2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    aPIResult = (APIResult) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                aPIResult2 = (APIResult) obj;
                error = aPIResult.getError();
                if (error != null) {
                    ExtensionsKt.identityError(this.$result, error);
                    return Unit.INSTANCE;
                }
                error2 = aPIResult2.getError();
                if (error2 != null) {
                    ExtensionsKt.identityError(this.$result, error2);
                    return Unit.INSTANCE;
                }
                this.$result.success(MappersKt.getProfileMap(aPIResult, aPIResult2));
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            Identity identityShared = Identity.INSTANCE.shared();
            Context context = FlutterIdentitySdkPlugin.this.context;
            Intrinsics.checkNotNull(context);
            this.label = 1;
            obj = Identity.launchProfile$default(identityShared, context, null, (Continuation) this, 2, null);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
            APIResult aPIResult3 = (APIResult) obj;
            this.L$0 = aPIResult3;
            this.label = 2;
            Object token$default = Identity.getToken$default(Identity.INSTANCE.shared(), null, false, (Continuation) this, 3, null);
            if (token$default != coroutine_suspended) {
                aPIResult = aPIResult3;
                obj = token$default;
                aPIResult2 = (APIResult) obj;
                error = aPIResult.getError();
                if (error != null) {
                    ExtensionsKt.identityError(this.$result, error);
                    return Unit.INSTANCE;
                }
                error2 = aPIResult2.getError();
                if (error2 != null) {
                    ExtensionsKt.identityError(this.$result, error2);
                    return Unit.INSTANCE;
                }
                this.$result.success(MappersKt.getProfileMap(aPIResult, aPIResult2));
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }
    }

    private final void launchProfile(MethodChannel.Result result) {
        BuildersKt.launch$default(this.customScope, (CoroutineContext) null, (CoroutineStart) null, new C00761(result, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.disney.flutter_identity.flutter_identity_sdk.FlutterIdentitySdkPlugin$isHighTrust$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FlutterIdentitySdkPlugin.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.flutter_identity.flutter_identity_sdk.FlutterIdentitySdkPlugin$isHighTrust$1", f = "FlutterIdentitySdkPlugin.kt", i = {0}, l = {181}, m = "invokeSuspend", n = {"isLoggedIn"}, s = {"Z$0"})
    static final class C00751 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MethodChannel.Result $result;
        boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00751(MethodChannel.Result result, Continuation<? super C00751> continuation) {
            super(2, continuation);
            this.$result = result;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00751(this.$result, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                boolean zIsLoggedIn = Identity.INSTANCE.shared().isLoggedIn();
                if (!zIsLoggedIn) {
                    this.$result.success(Boxing.boxBoolean(false));
                } else {
                    this.Z$0 = zIsLoggedIn;
                    this.label = 1;
                    obj = Identity.getToken$default(Identity.INSTANCE.shared(), null, false, (Continuation) this, 3, null);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            APIResult aPIResult = (APIResult) obj;
            IdentitySDKError error = aPIResult.getError();
            if (error != null) {
                ExtensionsKt.identityError(this.$result, error);
                return Unit.INSTANCE;
            }
            Token token = (Token) aPIResult.getValue();
            String accessToken = token != null ? token.getAccessToken() : null;
            Intrinsics.checkNotNull(accessToken);
            boolean z = ExtensionsKt.getElapsedAuthTimeInMinutes(accessToken) < 30;
            Log.d(FlutterIdentitySdkPlugin.IDENTITY_TAG, "isHighTrust: " + z);
            this.$result.success(Boxing.boxBoolean(z));
            return Unit.INSTANCE;
        }
    }

    private final void isHighTrust(MethodChannel.Result result) {
        BuildersKt.launch$default(this.customScope, (CoroutineContext) null, (CoroutineStart) null, new C00751(result, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.disney.flutter_identity.flutter_identity_sdk.FlutterIdentitySdkPlugin$getSessionData$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FlutterIdentitySdkPlugin.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.flutter_identity.flutter_identity_sdk.FlutterIdentitySdkPlugin$getSessionData$1", f = "FlutterIdentitySdkPlugin.kt", i = {1}, l = {198, 199}, m = "invokeSuspend", n = {"guestDataResult"}, s = {"L$0"})
    static final class C00731 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $forceRefresh;
        final /* synthetic */ MethodChannel.Result $result;
        Object L$0;
        int label;
        final /* synthetic */ FlutterIdentitySdkPlugin this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00731(boolean z, MethodChannel.Result result, FlutterIdentitySdkPlugin flutterIdentitySdkPlugin, Continuation<? super C00731> continuation) {
            super(2, continuation);
            this.$forceRefresh = z;
            this.$result = result;
            this.this$0 = flutterIdentitySdkPlugin;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00731(this.$forceRefresh, this.$result, this.this$0, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0060  */
        /* JADX WARN: Code duplicated, block: B:23:0x0075  */
        /* JADX WARN: Code duplicated, block: B:26:0x007b  */
        /* JADX WARN: Code duplicated, block: B:28:0x0081  */
        /* JADX WARN: Code duplicated, block: B:30:0x0089  */
        public final Object invokeSuspend(Object obj) {
            APIResult aPIResult;
            APIResult aPIResult2;
            IdentitySDKError error;
            IdentitySDKError error2;
            MethodChannel.Result result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    aPIResult = (APIResult) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                aPIResult2 = (APIResult) obj;
                error = aPIResult.getError();
                if (error != null) {
                    boolean z = this.$forceRefresh;
                    FlutterIdentitySdkPlugin flutterIdentitySdkPlugin = this.this$0;
                    result = this.$result;
                    if (error.getCode() != IdentitySDKErrorCode.NO_CONNECTION && z) {
                        flutterIdentitySdkPlugin.getSessionData(false, result);
                    } else {
                        ExtensionsKt.identityError(result, error);
                    }
                    return Unit.INSTANCE;
                }
                error2 = aPIResult2.getError();
                if (error2 != null) {
                    ExtensionsKt.identityError(this.$result, error2);
                    return Unit.INSTANCE;
                }
                this.$result.success(MappersKt.getSessionMap(aPIResult, aPIResult2));
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = Identity.getGuest$default(Identity.INSTANCE.shared(), this.$forceRefresh, null, (Continuation) this, 2, null);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
            APIResult aPIResult3 = (APIResult) obj;
            this.L$0 = aPIResult3;
            this.label = 2;
            Object token$default = Identity.getToken$default(Identity.INSTANCE.shared(), null, false, (Continuation) this, 3, null);
            if (token$default != coroutine_suspended) {
                aPIResult = aPIResult3;
                obj = token$default;
                aPIResult2 = (APIResult) obj;
                error = aPIResult.getError();
                if (error != null) {
                    boolean z2 = this.$forceRefresh;
                    FlutterIdentitySdkPlugin flutterIdentitySdkPlugin2 = this.this$0;
                    result = this.$result;
                    if (error.getCode() != IdentitySDKErrorCode.NO_CONNECTION) {
                        ExtensionsKt.identityError(result, error);
                    } else {
                        ExtensionsKt.identityError(result, error);
                    }
                    return Unit.INSTANCE;
                }
                error2 = aPIResult2.getError();
                if (error2 != null) {
                    ExtensionsKt.identityError(this.$result, error2);
                    return Unit.INSTANCE;
                }
                this.$result.success(MappersKt.getSessionMap(aPIResult, aPIResult2));
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getSessionData(boolean forceRefresh, MethodChannel.Result result) {
        BuildersKt.launch$default(this.customScope, (CoroutineContext) null, (CoroutineStart) null, new C00731(forceRefresh, result, this, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.disney.flutter_identity.flutter_identity_sdk.FlutterIdentitySdkPlugin$reauth$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FlutterIdentitySdkPlugin.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.flutter_identity.flutter_identity_sdk.FlutterIdentitySdkPlugin$reauth$1", f = "FlutterIdentitySdkPlugin.kt", i = {1, 2, 2}, l = {221, 224, 225}, m = "invokeSuspend", n = {"apiResult", "apiResult", "guestDataResult"}, s = {"L$0", "L$0", "L$1"})
    static final class C00781 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MethodChannel.Result $result;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00781(MethodChannel.Result result, Continuation<? super C00781> continuation) {
            super(2, continuation);
            this.$result = result;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FlutterIdentitySdkPlugin.this.new C00781(this.$result, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:25:0x00a0  */
        /* JADX WARN: Code duplicated, block: B:31:0x00cc  */
        /* JADX WARN: Code duplicated, block: B:33:0x00d4  */
        public final Object invokeSuspend(Object obj) throws NotInitialized {
            APIResult aPIResult;
            APIResult aPIResult2;
            Object token$default;
            APIResult aPIResult3;
            APIResult aPIResult4;
            IdentitySDKError error;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Identity identityShared = Identity.INSTANCE.shared();
                Context context = FlutterIdentitySdkPlugin.this.context;
                Intrinsics.checkNotNull(context);
                this.label = 1;
                obj = Identity.launchReauth$default(identityShared, context, null, (Continuation) this, 2, null);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i == 2) {
                    aPIResult = (APIResult) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    aPIResult2 = (APIResult) obj;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(aPIResult);
                    this.L$1 = aPIResult2;
                    this.label = 3;
                    token$default = Identity.getToken$default(Identity.INSTANCE.shared(), null, false, (Continuation) this, 3, null);
                    if (token$default != coroutine_suspended) {
                        aPIResult3 = aPIResult2;
                        obj = token$default;
                    }
                    return coroutine_suspended;
                }
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aPIResult3 = (APIResult) this.L$1;
                ResultKt.throwOnFailure(obj);
            }
            aPIResult4 = (APIResult) obj;
            if (aPIResult3.getError() == null || aPIResult4.getError() != null) {
                MethodChannel.Result result = this.$result;
                error = aPIResult3.getError();
                if (error == null) {
                    error = aPIResult4.getError();
                }
                ExtensionsKt.identityError(result, error);
            } else {
                Map<String, ?> sessionMap = MappersKt.getSessionMap(aPIResult3, aPIResult4);
                Log.d(FlutterIdentitySdkPlugin.IDENTITY_TAG, "Reauth successful: " + sessionMap);
                this.$result.success(sessionMap);
            }
            return Unit.INSTANCE;
            aPIResult = (APIResult) obj;
            if (aPIResult.getError() == null && aPIResult.getValue() != null) {
                this.L$0 = SpillingKt.nullOutSpilledVariable(aPIResult);
                this.label = 2;
                obj = Identity.getGuest$default(Identity.INSTANCE.shared(), true, null, (Continuation) this, 2, null);
                if (obj != coroutine_suspended) {
                    aPIResult2 = (APIResult) obj;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(aPIResult);
                    this.L$1 = aPIResult2;
                    this.label = 3;
                    token$default = Identity.getToken$default(Identity.INSTANCE.shared(), null, false, (Continuation) this, 3, null);
                    if (token$default != coroutine_suspended) {
                        aPIResult3 = aPIResult2;
                        obj = token$default;
                        aPIResult4 = (APIResult) obj;
                        if (aPIResult3.getError() == null) {
                            MethodChannel.Result result2 = this.$result;
                            error = aPIResult3.getError();
                            if (error == null) {
                                error = aPIResult4.getError();
                            }
                            ExtensionsKt.identityError(result2, error);
                        } else {
                            MethodChannel.Result result3 = this.$result;
                            error = aPIResult3.getError();
                            if (error == null) {
                                error = aPIResult4.getError();
                            }
                            ExtensionsKt.identityError(result3, error);
                        }
                    }
                }
                return coroutine_suspended;
            }
            ExtensionsKt.identityError(this.$result, aPIResult.getError());
            Boxing.boxInt(Log.d(FlutterIdentitySdkPlugin.IDENTITY_TAG, "reauth error: " + aPIResult.getError()));
            return Unit.INSTANCE;
        }
    }

    private final void reauth(MethodChannel.Result result) {
        BuildersKt.launch$default(this.customScope, (CoroutineContext) null, (CoroutineStart) null, new C00781(result, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.disney.flutter_identity.flutter_identity_sdk.FlutterIdentitySdkPlugin$createAccount$1, reason: invalid class name */
    /* JADX INFO: compiled from: FlutterIdentitySdkPlugin.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.flutter_identity.flutter_identity_sdk.FlutterIdentitySdkPlugin$createAccount$1", f = "FlutterIdentitySdkPlugin.kt", i = {1, 2, 2}, l = {243, 246, 247}, m = "invokeSuspend", n = {"apiResult", "apiResult", "guestDataResult"}, s = {"L$0", "L$0", "L$1"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MethodChannel.Result $result;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(MethodChannel.Result result, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$result = result;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FlutterIdentitySdkPlugin.this.new AnonymousClass1(this.$result, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:25:0x00a0  */
        /* JADX WARN: Code duplicated, block: B:31:0x00cd  */
        /* JADX WARN: Code duplicated, block: B:33:0x00d5  */
        public final Object invokeSuspend(Object obj) throws NotInitialized {
            APIResult aPIResult;
            APIResult aPIResult2;
            Object token$default;
            APIResult aPIResult3;
            APIResult aPIResult4;
            IdentitySDKError error;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Identity identityShared = Identity.INSTANCE.shared();
                Context context = FlutterIdentitySdkPlugin.this.context;
                Intrinsics.checkNotNull(context);
                this.label = 1;
                obj = Identity.launchIdentityFlow$default(identityShared, context, null, (Continuation) this, 2, null);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i == 2) {
                    aPIResult = (APIResult) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    aPIResult2 = (APIResult) obj;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(aPIResult);
                    this.L$1 = aPIResult2;
                    this.label = 3;
                    token$default = Identity.getToken$default(Identity.INSTANCE.shared(), null, false, (Continuation) this, 3, null);
                    if (token$default != coroutine_suspended) {
                        aPIResult3 = aPIResult2;
                        obj = token$default;
                    }
                    return coroutine_suspended;
                }
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aPIResult3 = (APIResult) this.L$1;
                ResultKt.throwOnFailure(obj);
            }
            aPIResult4 = (APIResult) obj;
            if (aPIResult3.getError() == null || aPIResult4.getError() != null) {
                MethodChannel.Result result = this.$result;
                error = aPIResult3.getError();
                if (error == null) {
                    error = aPIResult4.getError();
                }
                ExtensionsKt.identityError(result, error);
            } else {
                Map<String, ?> sessionMap = MappersKt.getSessionMap(aPIResult3, aPIResult4);
                Log.d(FlutterIdentitySdkPlugin.IDENTITY_TAG, "registration successful: " + sessionMap);
                this.$result.success(sessionMap);
            }
            return Unit.INSTANCE;
            aPIResult = (APIResult) obj;
            if (aPIResult.getError() == null && aPIResult.getValue() != null) {
                this.L$0 = SpillingKt.nullOutSpilledVariable(aPIResult);
                this.label = 2;
                obj = Identity.getGuest$default(Identity.INSTANCE.shared(), true, null, (Continuation) this, 2, null);
                if (obj != coroutine_suspended) {
                    aPIResult2 = (APIResult) obj;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(aPIResult);
                    this.L$1 = aPIResult2;
                    this.label = 3;
                    token$default = Identity.getToken$default(Identity.INSTANCE.shared(), null, false, (Continuation) this, 3, null);
                    if (token$default != coroutine_suspended) {
                        aPIResult3 = aPIResult2;
                        obj = token$default;
                        aPIResult4 = (APIResult) obj;
                        if (aPIResult3.getError() == null) {
                            MethodChannel.Result result2 = this.$result;
                            error = aPIResult3.getError();
                            if (error == null) {
                                error = aPIResult4.getError();
                            }
                            ExtensionsKt.identityError(result2, error);
                        } else {
                            MethodChannel.Result result3 = this.$result;
                            error = aPIResult3.getError();
                            if (error == null) {
                                error = aPIResult4.getError();
                            }
                            ExtensionsKt.identityError(result3, error);
                        }
                    }
                }
                return coroutine_suspended;
            }
            ExtensionsKt.identityError(this.$result, aPIResult.getError());
            Boxing.boxInt(Log.d(FlutterIdentitySdkPlugin.IDENTITY_TAG, "registration error: " + aPIResult.getError()));
            return Unit.INSTANCE;
        }
    }

    private final void createAccount(MethodChannel.Result result) {
        BuildersKt.launch$default(this.customScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(result, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.disney.flutter_identity.flutter_identity_sdk.FlutterIdentitySdkPlugin$getConsentToken$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FlutterIdentitySdkPlugin.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.flutter_identity.flutter_identity_sdk.FlutterIdentitySdkPlugin$getConsentToken$1", f = "FlutterIdentitySdkPlugin.kt", i = {}, l = {265}, m = "invokeSuspend", n = {}, s = {})
    static final class C00721 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MethodChannel.Result $result;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00721(MethodChannel.Result result, Continuation<? super C00721> continuation) {
            super(2, continuation);
            this.$result = result;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00721(this.$result, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = Identity.getConsentToken$default(Identity.INSTANCE.shared(), null, (Continuation) this, 1, null);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            APIResult aPIResult = (APIResult) obj;
            if (aPIResult.getError() == null && aPIResult.getValue() != null) {
                Object value = aPIResult.getValue();
                Intrinsics.checkNotNull(value);
                ConsentToken consentToken = (ConsentToken) value;
                HashMap mapHashMapOf = MapsKt.hashMapOf(new Pair[]{TuplesKt.to("id", consentToken.getId()), TuplesKt.to(DeepLinkResortHybrid.ID_TYPE, consentToken.getIdType()), TuplesKt.to("oneTrustToken", consentToken.getOneTrustToken())});
                Log.d(FlutterIdentitySdkPlugin.IDENTITY_TAG, "ConsentToken retrieved successfully");
                this.$result.success(mapHashMapOf);
            } else {
                ExtensionsKt.identityError(this.$result, aPIResult.getError());
                Boxing.boxInt(Log.d(FlutterIdentitySdkPlugin.IDENTITY_TAG, "getConsentToken error: " + aPIResult.getError()));
            }
            return Unit.INSTANCE;
        }
    }

    private final void getConsentToken(MethodChannel.Result result) {
        BuildersKt.launch$default(this.customScope, (CoroutineContext) null, (CoroutineStart) null, new C00721(result, null), 3, (Object) null);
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
        this.context = binding.getActivity();
    }

    public void onDetachedFromActivityForConfigChanges() {
        this.context = null;
    }

    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.context = binding.getActivity();
    }

    public void onDetachedFromActivity() {
        this.context = null;
    }
}
