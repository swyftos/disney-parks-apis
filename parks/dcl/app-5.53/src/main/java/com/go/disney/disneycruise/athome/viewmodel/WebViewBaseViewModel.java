package com.go.disney.disneycruise.athome.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.disney.id.android.OneID;
import com.disney.id.android.OneIDCallback;
import com.disney.id.android.OptionalConfigs;
import com.disney.id.android.Token;
import com.disney.id.android.TokenCallbackData;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.service.authentication.UserMinimumProfileProvider;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.hybrid.plugin.AuthTokenStore;
import com.go.disney.disneycruise.athome.model.hybrid.HybridResponse;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.data.model.ResponseData;
import com.go.disney.disneycruise.util.ResponseErrorHelper;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.wdpr.ee.ra.rahybrid.plugin.sso.SSOPlugin;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: WebViewBaseViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\b\u0007\u0018\u0000 52\u00020\u0001:\u00015B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&J\u0010\u0010'\u001a\u00020$2\b\u0010(\u001a\u0004\u0018\u00010)J-\u0010*\u001a\u00020$2\u0006\u0010+\u001a\u00020\u00142\b\u0010,\u001a\u0004\u0018\u00010-2\u0006\u0010.\u001a\u00020\u00142\u0006\u0010/\u001a\u00020\u0014¢\u0006\u0002\u00100J\u000e\u00101\u001a\u00020$2\u0006\u00102\u001a\u00020\u001bJ\u000e\u00103\u001a\u00020$2\u0006\u00104\u001a\u00020\u001bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R/\u0010\u0010\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0013\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u00120\u00120\u00118F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R,\u0010\u0017\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0013\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u00120\u00120\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001d8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001d8F¢\u0006\u0006\u001a\u0004\b\"\u0010\u001f¨\u00066"}, d2 = {"Lcom/go/disney/disneycruise/athome/viewmodel/WebViewBaseViewModel;", "Landroidx/lifecycle/ViewModel;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "userMinimumProfileProvider", "Lcom/disney/wdpro/service/authentication/UserMinimumProfileProvider;", "authTokenStore", "Lcom/go/disney/disneycruise/athome/hybrid/plugin/AuthTokenStore;", "atHomeAnalytics", "Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;", "responseErrorHelper", "Lcom/go/disney/disneycruise/util/ResponseErrorHelper;", "defaultDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "<init>", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/service/authentication/UserMinimumProfileProvider;Lcom/go/disney/disneycruise/athome/hybrid/plugin/AuthTokenStore;Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;Lcom/go/disney/disneycruise/util/ResponseErrorHelper;Lkotlinx/coroutines/CoroutineDispatcher;)V", "getSavedErrorResponseDataViewState", "Landroidx/lifecycle/LiveData;", "Lkotlin/Pair;", "Lcom/go/disney/disneycruise/athome/viewmodel/WebViewBaseViewState;", "", "getGetSavedErrorResponseDataViewState", "()Landroidx/lifecycle/LiveData;", "_savedErrorResponseData", "Landroidx/lifecycle/MutableLiveData;", "_fragmentVisibility", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "fragmentVisibility", "Lkotlinx/coroutines/flow/StateFlow;", "getFragmentVisibility", "()Lkotlinx/coroutines/flow/StateFlow;", "_showContentLoading", "showContentLoading", "getShowContentLoading", "refreshJwtTokenForCookie", "", "requestTokenReadyForSSOListener", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenReadyForSSOListener;", "refreshOneIdJwtToken", "getOneIDAccessTokenReadyForSSOListener", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$GetOneIDAccessTokenReadyForSSOListener;", "savedErrorResponseDataViewState", "description", AnalyticsConstants.WEB_FLOW_ERROR_CODE, "", "url", "correlationId", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "setFragmentVisibility", "visibility", "showProgressDialog", "show", "Companion", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Instrumented
public final class WebViewBaseViewModel extends ViewModel {
    private static final String STANDARD_JWT_NAME = "standard";
    private final MutableStateFlow<Boolean> _fragmentVisibility;
    private final MutableLiveData<Pair<WebViewBaseViewState, Pair<String, String>>> _savedErrorResponseData;
    private final MutableStateFlow<Boolean> _showContentLoading;
    private final AtHomeAnalytics atHomeAnalytics;
    private final AuthTokenStore authTokenStore;
    private final AuthenticationManager authenticationManager;
    private final CoroutineDispatcher defaultDispatcher;
    private final ResponseErrorHelper responseErrorHelper;
    private final UserMinimumProfileProvider userMinimumProfileProvider;
    public static final int $stable = 8;

    public /* synthetic */ WebViewBaseViewModel(AuthenticationManager authenticationManager, UserMinimumProfileProvider userMinimumProfileProvider, AuthTokenStore authTokenStore, AtHomeAnalytics atHomeAnalytics, ResponseErrorHelper responseErrorHelper, CoroutineDispatcher coroutineDispatcher, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(authenticationManager, userMinimumProfileProvider, authTokenStore, atHomeAnalytics, responseErrorHelper, (i & 32) != 0 ? Dispatchers.getIO() : coroutineDispatcher);
    }

    public WebViewBaseViewModel(AuthenticationManager authenticationManager, UserMinimumProfileProvider userMinimumProfileProvider, AuthTokenStore authTokenStore, AtHomeAnalytics atHomeAnalytics, ResponseErrorHelper responseErrorHelper, CoroutineDispatcher coroutineDispatcher) {
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(userMinimumProfileProvider, "userMinimumProfileProvider");
        Intrinsics.checkNotNullParameter(authTokenStore, "authTokenStore");
        Intrinsics.checkNotNullParameter(atHomeAnalytics, "atHomeAnalytics");
        Intrinsics.checkNotNullParameter(responseErrorHelper, "responseErrorHelper");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "defaultDispatcher");
        this.authenticationManager = authenticationManager;
        this.userMinimumProfileProvider = userMinimumProfileProvider;
        this.authTokenStore = authTokenStore;
        this.atHomeAnalytics = atHomeAnalytics;
        this.responseErrorHelper = responseErrorHelper;
        this.defaultDispatcher = coroutineDispatcher;
        this._savedErrorResponseData = new MutableLiveData<>();
        this._fragmentVisibility = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this._showContentLoading = StateFlowKt.MutableStateFlow(Boolean.TRUE);
    }

    public final LiveData<Pair<WebViewBaseViewState, Pair<String, String>>> getGetSavedErrorResponseDataViewState() {
        return this._savedErrorResponseData;
    }

    public final StateFlow<Boolean> getFragmentVisibility() {
        return FlowKt.asStateFlow(this._fragmentVisibility);
    }

    public final StateFlow<Boolean> getShowContentLoading() {
        return FlowKt.asStateFlow(this._showContentLoading);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.viewmodel.WebViewBaseViewModel$refreshJwtTokenForCookie$1, reason: invalid class name */
    /* JADX INFO: compiled from: WebViewBaseViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.viewmodel.WebViewBaseViewModel$refreshJwtTokenForCookie$1", f = "WebViewBaseViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ SSOPlugin.RequestTokenReadyForSSOListener $requestTokenReadyForSSOListener;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(SSOPlugin.RequestTokenReadyForSSOListener requestTokenReadyForSSOListener, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$requestTokenReadyForSSOListener = requestTokenReadyForSSOListener;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WebViewBaseViewModel.this.new AnonymousClass1(this.$requestTokenReadyForSSOListener, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                String accessToken = WebViewBaseViewModel.this.authTokenStore.getAccessToken();
                String str = "";
                if (accessToken == null) {
                    accessToken = "";
                }
                try {
                    UserMinimumProfileProvider userMinimumProfileProvider = WebViewBaseViewModel.this.userMinimumProfileProvider;
                    String userSwid = WebViewBaseViewModel.this.authenticationManager.getUserSwid();
                    if (userSwid != null) {
                        str = userSwid;
                    }
                    String strRefreshJwtToken = userMinimumProfileProvider.refreshJwtToken(str, accessToken, WebViewBaseViewModel.STANDARD_JWT_NAME);
                    SSOPlugin.RequestTokenReadyForSSOListener requestTokenReadyForSSOListener = this.$requestTokenReadyForSSOListener;
                    if (requestTokenReadyForSSOListener != null) {
                        requestTokenReadyForSSOListener.onJWTReadyForSSO(strRefreshJwtToken);
                    }
                } catch (Exception e) {
                    WebViewBaseViewModel.this.atHomeAnalytics.recordHandledException(e);
                    SSOPlugin.RequestTokenReadyForSSOListener requestTokenReadyForSSOListener2 = this.$requestTokenReadyForSSOListener;
                    if (requestTokenReadyForSSOListener2 != null) {
                        requestTokenReadyForSSOListener2.onJWTReadyForSSO((String) null);
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void refreshJwtTokenForCookie(SSOPlugin.RequestTokenReadyForSSOListener requestTokenReadyForSSOListener) {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), this.defaultDispatcher, (CoroutineStart) null, new AnonymousClass1(requestTokenReadyForSSOListener, null), 2, (Object) null);
    }

    public final void refreshOneIdJwtToken(final SSOPlugin.GetOneIDAccessTokenReadyForSSOListener getOneIDAccessTokenReadyForSSOListener) {
        Gson gson = new Gson();
        OneID.Companion companion = OneID.Companion;
        final String json = GsonInstrumentation.toJson(gson, OneID.getGuest$default(companion.shared(), (OptionalConfigs) null, 1, (Object) null));
        OneID.getToken$default(companion.shared(), new OneIDCallback<TokenCallbackData>() { // from class: com.go.disney.disneycruise.athome.viewmodel.WebViewBaseViewModel.refreshOneIdJwtToken.1
            public void onSuccess(TokenCallbackData data) {
                Intrinsics.checkNotNullParameter(data, "data");
                SSOPlugin.GetOneIDAccessTokenReadyForSSOListener getOneIDAccessTokenReadyForSSOListener2 = getOneIDAccessTokenReadyForSSOListener;
                if (getOneIDAccessTokenReadyForSSOListener2 != null) {
                    Token token = data.getToken();
                    getOneIDAccessTokenReadyForSSOListener2.onOneIDAccessTokenReadyForSSO(token != null ? token.getAccessToken() : null, json);
                }
            }

            public void onFailure(TokenCallbackData data) {
                Intrinsics.checkNotNullParameter(data, "data");
                SSOPlugin.GetOneIDAccessTokenReadyForSSOListener getOneIDAccessTokenReadyForSSOListener2 = getOneIDAccessTokenReadyForSSOListener;
                if (getOneIDAccessTokenReadyForSSOListener2 != null) {
                    getOneIDAccessTokenReadyForSSOListener2.onOneIDAccessTokenReadyForSSO((String) null, (String) null);
                }
            }
        }, (OptionalConfigs) null, false, 6, (Object) null);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.viewmodel.WebViewBaseViewModel$savedErrorResponseDataViewState$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebViewBaseViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.viewmodel.WebViewBaseViewModel$savedErrorResponseDataViewState$1", f = "WebViewBaseViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @Instrumented
    static final class C05271 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $correlationId;
        final /* synthetic */ String $description;
        final /* synthetic */ Integer $errorCode;
        final /* synthetic */ String $url;
        int label;
        final /* synthetic */ WebViewBaseViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05271(String str, Integer num, String str2, String str3, WebViewBaseViewModel webViewBaseViewModel, Continuation<? super C05271> continuation) {
            super(2, continuation);
            this.$description = str;
            this.$errorCode = num;
            this.$correlationId = str2;
            this.$url = str3;
            this.this$0 = webViewBaseViewModel;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C05271(this.$description, this.$errorCode, this.$correlationId, this.$url, this.this$0, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Integer numBoxInt;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                HybridResponse hybridResponse = (HybridResponse) GsonInstrumentation.fromJson(new Gson(), this.$description, HybridResponse.class);
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                Integer num = this.$errorCode;
                objectRef.element = num;
                if (num == null) {
                    try {
                        String errorCode = hybridResponse.getErrors().get(0).getErrorCode();
                        Intrinsics.checkNotNullExpressionValue(errorCode, "getErrorCode(...)");
                        numBoxInt = Boxing.boxInt(Integer.parseInt(errorCode));
                    } catch (NumberFormatException unused) {
                        numBoxInt = Boxing.boxInt(0);
                    }
                    objectRef.element = numBoxInt;
                }
                this.this$0.responseErrorHelper.saveResponseData(this.$correlationId, new ResponseData(this.$correlationId, ((Integer) objectRef.element).toString(), this.$description, this.$url));
                Unit unit = Unit.INSTANCE;
                WebViewBaseViewModel webViewBaseViewModel = this.this$0;
                if (StringsKt.equals("401", ((Integer) objectRef.element).toString(), true)) {
                    webViewBaseViewModel._savedErrorResponseData.postValue(new Pair(UNAUTHORIZED_ERROR.INSTANCE, new Pair("", "")));
                } else {
                    webViewBaseViewModel._savedErrorResponseData.postValue(new Pair(SERVICE_ERROR.INSTANCE, new Pair(hybridResponse.getErrors().get(0).getMessageTitle(), hybridResponse.getErrors().get(0).getMessage())));
                }
            } catch (JsonSyntaxException e) {
                this.this$0.atHomeAnalytics.recordHandledException(e);
                this.this$0._savedErrorResponseData.postValue(new Pair(EXCEPTION_ERROR.INSTANCE, new Pair("", "")));
            }
            return Unit.INSTANCE;
        }
    }

    public final void savedErrorResponseDataViewState(String description, Integer errorCode, String url, String correlationId) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(correlationId, "correlationId");
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), this.defaultDispatcher, (CoroutineStart) null, new C05271(description, errorCode, correlationId, url, this, null), 2, (Object) null);
    }

    public final void setFragmentVisibility(boolean visibility) {
        this._fragmentVisibility.setValue(Boolean.valueOf(visibility));
    }

    public final void showProgressDialog(boolean show) {
        this._showContentLoading.setValue(Boolean.valueOf(show));
    }
}
