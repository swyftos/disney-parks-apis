package com.go.disney.disneycruise.dcl_vga.manager;

import android.app.Application;
import android.content.Context;
import co.ujet.android.UjetErrorListener;
import co.ujet.android.UjetEventListener;
import co.ujet.android.UjetEventType;
import co.ujet.android.UjetOption;
import co.ujet.android.UjetPayloadType;
import co.ujet.android.UjetPreferredChannel;
import co.ujet.android.UjetStartOptions;
import co.ujet.android.UjetTokenCallback;
import co.ujet.android.modulemanager.common.ui.UjetStylesOptions;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.utils.Constants;
import com.go.disney.disneycruise.dcl_vga.adapter.UjetSDKWrapper;
import com.go.disney.disneycruise.dcl_vga.analytics.VirtualAssistantAnalyticsManager;
import com.go.disney.disneycruise.dcl_vga.data.remote.models.VirtualAssistantAuthenticationResponse;
import com.go.disney.disneycruise.dcl_vga.domain.UjetCustomDataMapper;
import com.go.disney.disneycruise.dcl_vga.domain.VgaEvent;
import com.go.disney.disneycruise.dcl_vga.domain.VirtualAssistantRepository;
import com.go.disney.disneycruise.dcl_vga.util.Utils;
import com.go.disney.disneycruise.dcl_vga.util.VirtualAssistantUISettings;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.twilio.conversations.ConversationsClient;
import java.util.HashMap;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: VirtualAssistantManagerImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 42\u00020\u0001:\u00014BI\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J)\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00192\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001b¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010\"\u001a\u00020\u00162\b\u0010!\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\"\u0010#J3\u0010*\u001a\u00020\u00162\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0$2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010,R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010-R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010.R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010/R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00100R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00101R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u00102R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u00103¨\u00065"}, d2 = {"Lcom/go/disney/disneycruise/dcl_vga/manager/VirtualAssistantManagerImpl;", "Lcom/go/disney/disneycruise/dcl_vga/manager/VirtualAssistantManager;", "Landroid/content/Context;", "context", "Lcom/go/disney/disneycruise/dcl_vga/adapter/UjetSDKWrapper;", "ujetSDK", "Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "remoteConfig", "Lcom/go/disney/disneycruise/dcl_vga/domain/VirtualAssistantRepository;", "authenticationRepository", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "Lkotlinx/coroutines/CoroutineDispatcher;", "defaultDispatcher", "Lcom/go/disney/disneycruise/dcl_vga/analytics/VirtualAssistantAnalyticsManager;", "analyticsManager", "Lcom/go/disney/disneycruise/dcl_vga/domain/UjetCustomDataMapper;", "ujetCustomDataMapper", "<init>", "(Landroid/content/Context;Lcom/go/disney/disneycruise/dcl_vga/adapter/UjetSDKWrapper;Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;Lcom/go/disney/disneycruise/dcl_vga/domain/VirtualAssistantRepository;Lkotlinx/coroutines/CoroutineScope;Lkotlinx/coroutines/CoroutineDispatcher;Lcom/go/disney/disneycruise/dcl_vga/analytics/VirtualAssistantAnalyticsManager;Lcom/go/disney/disneycruise/dcl_vga/domain/UjetCustomDataMapper;)V", "Landroid/app/Application;", "application", "", "initialize", "(Landroid/app/Application;)V", "Lco/ujet/android/UjetEventType;", "eventType", "", "", "", "eventData", "setEventListener", "(Lco/ujet/android/UjetEventType;Ljava/util/Map;)V", "shipName", "startAgent", "(Ljava/lang/String;)V", "", "payload", "Lco/ujet/android/UjetPayloadType;", "payloadType", "Lco/ujet/android/UjetTokenCallback;", "tokenCallback", "onSignPayloadRequest", "(Ljava/util/Map;Lco/ujet/android/UjetPayloadType;Lco/ujet/android/UjetTokenCallback;)V", "Landroid/content/Context;", "Lcom/go/disney/disneycruise/dcl_vga/adapter/UjetSDKWrapper;", "Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "Lcom/go/disney/disneycruise/dcl_vga/domain/VirtualAssistantRepository;", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlinx/coroutines/CoroutineDispatcher;", "Lcom/go/disney/disneycruise/dcl_vga/analytics/VirtualAssistantAnalyticsManager;", "Lcom/go/disney/disneycruise/dcl_vga/domain/UjetCustomDataMapper;", "Companion", "dcl-vga_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class VirtualAssistantManagerImpl implements VirtualAssistantManager {
    private static final int LOG_LEVEL = ConversationsClient.LogLevel.DEBUG.ordinal();
    private final VirtualAssistantAnalyticsManager analyticsManager;
    private final VirtualAssistantRepository authenticationRepository;
    private final Context context;
    private final CoroutineScope coroutineScope;
    private final CoroutineDispatcher defaultDispatcher;
    private final RemoteConfig remoteConfig;
    private final UjetCustomDataMapper ujetCustomDataMapper;
    private final UjetSDKWrapper ujetSDK;

    /* JADX INFO: compiled from: VirtualAssistantManagerImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[UjetPayloadType.values().length];
            try {
                iArr[UjetPayloadType.AuthToken.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[UjetPayloadType.CustomData.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public VirtualAssistantManagerImpl(Context context, UjetSDKWrapper ujetSDKWrapper, RemoteConfig remoteConfig, VirtualAssistantRepository virtualAssistantRepository, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, VirtualAssistantAnalyticsManager virtualAssistantAnalyticsManager, UjetCustomDataMapper ujetCustomDataMapper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ujetSDKWrapper, "ujetSDK");
        Intrinsics.checkNotNullParameter(remoteConfig, "remoteConfig");
        Intrinsics.checkNotNullParameter(virtualAssistantRepository, "authenticationRepository");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "defaultDispatcher");
        Intrinsics.checkNotNullParameter(virtualAssistantAnalyticsManager, "analyticsManager");
        Intrinsics.checkNotNullParameter(ujetCustomDataMapper, "ujetCustomDataMapper");
        this.context = context;
        this.ujetSDK = ujetSDKWrapper;
        this.remoteConfig = remoteConfig;
        this.authenticationRepository = virtualAssistantRepository;
        this.coroutineScope = coroutineScope;
        this.defaultDispatcher = coroutineDispatcher;
        this.analyticsManager = virtualAssistantAnalyticsManager;
        this.ujetCustomDataMapper = ujetCustomDataMapper;
    }

    @Override // com.go.disney.disneycruise.dcl_vga.manager.VirtualAssistantManager
    public void initialize(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        UjetOption.Builder hideDownloadChatTranscript = new UjetOption.Builder().setDarkModeEnabled(false).setAutoMinimizeCallView(false).setShowAgentIconBorderEnabled(false).setStaticFontSizeInPickerView(false).setHideMediaAttachmentInChat(true).setHideStatusBar(false).setHideStartNewConversation(false).setBlockChatTerminationByEndUser(true).setLandscapeOrientationDisabled(true).setUjetStylesOptions(new UjetStylesOptions.Builder().setChatQuickReplyButtonsStyle(UjetStylesOptions.Companion.QuickReplyButtonsStyle.INDIVIDUAL).setChatStyles(VirtualAssistantUISettings.INSTANCE.getChatStyles()).build()).setIgnoreReadPhoneStatePermission(true).setHideDownloadChatTranscript(1);
        if (Utils.INSTANCE.isDebuggable()) {
            hideDownloadChatTranscript.setLogLevel(LOG_LEVEL);
        }
        this.ujetSDK.setUjetErrorListener(new UjetErrorListener() { // from class: com.go.disney.disneycruise.dcl_vga.manager.VirtualAssistantManagerImpl$$ExternalSyntheticLambda0
            public final boolean onError(int i) {
                return VirtualAssistantManagerImpl.initialize$lambda$0(this.f$0, i);
            }
        });
        this.ujetSDK.init(application, hideDownloadChatTranscript.build());
        this.ujetSDK.setUjetEventNotificationListener(new UjetEventListener() { // from class: com.go.disney.disneycruise.dcl_vga.manager.VirtualAssistantManagerImpl$$ExternalSyntheticLambda1
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void onEvent(UjetEventType ujetEventType, HashMap map) throws NoWhenBranchMatchedException {
                this.f$0.setEventListener(ujetEventType, map);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final boolean initialize$lambda$0(VirtualAssistantManagerImpl virtualAssistantManagerImpl, int i) throws NoWhenBranchMatchedException {
        VirtualAssistantAnalyticsManager virtualAssistantAnalyticsManager = virtualAssistantManagerImpl.analyticsManager;
        Utils utils = Utils.INSTANCE;
        String ujetErrorName = utils.getUjetErrorName(i);
        String partialCompanyKey = utils.getPartialCompanyKey(virtualAssistantManagerImpl.context);
        String partialCompanyUrl = utils.getPartialCompanyUrl(virtualAssistantManagerImpl.context);
        String urlCcaiToken = virtualAssistantManagerImpl.remoteConfig.getUrlCcaiToken();
        Intrinsics.checkNotNullExpressionValue(urlCcaiToken, "getUrlCcaiToken(...)");
        virtualAssistantAnalyticsManager.trackNewRelicEvent(new VgaEvent.VgaError(ujetErrorName, partialCompanyKey, partialCompanyUrl, urlCcaiToken));
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void setEventListener(UjetEventType eventType, Map<String, ? extends Object> eventData) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(eventData, "eventData");
        if (eventType == UjetEventType.MessageLinkClicked) {
            VirtualAssistantAnalyticsManager virtualAssistantAnalyticsManager = this.analyticsManager;
            String str = (String) eventData.get(AnalyticsConstants.LINK);
            if (str == null) {
                str = "";
            }
            Utils utils = Utils.INSTANCE;
            String partialCompanyKey = utils.getPartialCompanyKey(this.context);
            String partialCompanyUrl = utils.getPartialCompanyUrl(this.context);
            String urlCcaiToken = this.remoteConfig.getUrlCcaiToken();
            Intrinsics.checkNotNullExpressionValue(urlCcaiToken, "getUrlCcaiToken(...)");
            virtualAssistantAnalyticsManager.trackNewRelicEvent(new VgaEvent.DeeplinkClick(str, partialCompanyKey, partialCompanyUrl, urlCcaiToken));
            this.analyticsManager.trackDeeplinkOpening();
            this.authenticationRepository.setIsDeeplinkPressed();
            this.ujetSDK.hideSdk();
        }
    }

    @Override // com.go.disney.disneycruise.dcl_vga.manager.VirtualAssistantManager
    public void startAgent(String shipName) {
        UjetStartOptions ujetStartOptionsBuild = new UjetStartOptions.Builder().setMenuKey(this.remoteConfig.getDCLMenuKey()).setSkipSplashEnabled(true).setPreferredChannel(UjetPreferredChannel.UjetPreferredChannelChat).setUnsignedCustomData(this.ujetCustomDataMapper.ujetOnboardCustomData()).build();
        this.analyticsManager.trackVirtualAssistantState();
        this.ujetSDK.start(ujetStartOptionsBuild);
    }

    @Override // com.go.disney.disneycruise.dcl_vga.manager.VirtualAssistantManager
    public void onSignPayloadRequest(Map<String, Object> payload, UjetPayloadType payloadType, UjetTokenCallback tokenCallback) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(payloadType, "payloadType");
        Intrinsics.checkNotNullParameter(tokenCallback, "tokenCallback");
        int i = WhenMappings.$EnumSwitchMapping$0[payloadType.ordinal()];
        if (i == 1) {
            BuildersKt.launch$default(this.coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(tokenCallback, null), 3, (Object) null);
        } else if (i == 2) {
            tokenCallback.onToken((String) null);
        } else {
            tokenCallback.onError();
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_vga.manager.VirtualAssistantManagerImpl$onSignPayloadRequest$1, reason: invalid class name */
    /* JADX INFO: compiled from: VirtualAssistantManagerImpl.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_vga.manager.VirtualAssistantManagerImpl$onSignPayloadRequest$1", f = "VirtualAssistantManagerImpl.kt", i = {}, l = {Constants.DEFAULT_CARD_HEIGHT}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ UjetTokenCallback $tokenCallback;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(UjetTokenCallback ujetTokenCallback, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$tokenCallback = ujetTokenCallback;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VirtualAssistantManagerImpl.this.new AnonymousClass1(this.$tokenCallback, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_vga.manager.VirtualAssistantManagerImpl$onSignPayloadRequest$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: VirtualAssistantManagerImpl.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/go/disney/disneycruise/dcl_vga/data/remote/models/VirtualAssistantAuthenticationResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        @DebugMetadata(c = "com.go.disney.disneycruise.dcl_vga.manager.VirtualAssistantManagerImpl$onSignPayloadRequest$1$1", f = "VirtualAssistantManagerImpl.kt", i = {}, l = {131}, m = "invokeSuspend", n = {}, s = {})
        static final class C00191 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super VirtualAssistantAuthenticationResponse>, Object> {
            int label;
            final /* synthetic */ VirtualAssistantManagerImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00191(VirtualAssistantManagerImpl virtualAssistantManagerImpl, Continuation<? super C00191> continuation) {
                super(2, continuation);
                this.this$0 = virtualAssistantManagerImpl;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00191(this.this$0, continuation);
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super VirtualAssistantAuthenticationResponse> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                VirtualAssistantRepository virtualAssistantRepository = this.this$0.authenticationRepository;
                this.label = 1;
                Object objAuthenticate$default = VirtualAssistantRepository.DefaultImpls.authenticate$default(virtualAssistantRepository, null, this, 1, null);
                return objAuthenticate$default == coroutine_suspended ? coroutine_suspended : objAuthenticate$default;
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineDispatcher coroutineDispatcher = VirtualAssistantManagerImpl.this.defaultDispatcher;
                C00191 c00191 = new C00191(VirtualAssistantManagerImpl.this, null);
                this.label = 1;
                obj = BuildersKt.withContext(coroutineDispatcher, c00191, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            UjetTokenCallback ujetTokenCallback = this.$tokenCallback;
            VirtualAssistantManagerImpl virtualAssistantManagerImpl = VirtualAssistantManagerImpl.this;
            VirtualAssistantAuthenticationResponse virtualAssistantAuthenticationResponse = (VirtualAssistantAuthenticationResponse) obj;
            if (virtualAssistantAuthenticationResponse.getIsSuccessful()) {
                ujetTokenCallback.onToken(virtualAssistantAuthenticationResponse.getToken());
            } else {
                ujetTokenCallback.onError();
            }
            VirtualAssistantAnalyticsManager virtualAssistantAnalyticsManager = virtualAssistantManagerImpl.analyticsManager;
            String payload = virtualAssistantAuthenticationResponse.getPayload();
            String statusCode = virtualAssistantAuthenticationResponse.getStatusCode();
            String responseTime = virtualAssistantAuthenticationResponse.getResponseTime();
            Utils utils = Utils.INSTANCE;
            String partialCompanyKey = utils.getPartialCompanyKey(virtualAssistantManagerImpl.context);
            String partialCompanyUrl = utils.getPartialCompanyUrl(virtualAssistantManagerImpl.context);
            String urlCcaiToken = virtualAssistantManagerImpl.remoteConfig.getUrlCcaiToken();
            Intrinsics.checkNotNullExpressionValue(urlCcaiToken, "getUrlCcaiToken(...)");
            virtualAssistantAnalyticsManager.trackNewRelicEvent(new VgaEvent.TokenRequest(payload, statusCode, responseTime, partialCompanyKey, partialCompanyUrl, urlCcaiToken));
            return Unit.INSTANCE;
        }
    }
}
