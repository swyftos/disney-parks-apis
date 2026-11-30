package com.go.disney.flutter.view;

import android.net.Uri;
import android.os.Bundle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.common.ext.HashMapExtensionsKt;
import com.go.disney.disneycruise.common.ext.KotlinExtensionsKt;
import com.go.disney.disneycruise.deeplink.config.DeepLinkData;
import com.go.disney.disneycruise.deeplink.manager.DeepLinkManager;
import com.go.disney.disneycruise.flutter.helpers.FlutterAppMetricsHelper;
import com.go.disney.disneycruise.flutter.helpers.FlutterSettingsHelper;
import com.go.disney.flutter.data.AuthTokenViewState;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import org.jivesoftware.smackx.mam.element.MamElements;

/* JADX INFO: compiled from: DclFlutterViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B3\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ1\u0010\u0014\u001a\u00020\u00132\"\u0010\u0012\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000ej\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010`\u0011¢\u0006\u0004\b\u0014\u0010\u0015J9\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u000f2\"\u0010\u0012\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000ej\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010`\u0011¢\u0006\u0004\b\u0017\u0010\u0018J9\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u000f2\"\u0010\u0012\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000ej\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010`\u0011¢\u0006\u0004\b\u0019\u0010\u0018J1\u0010\u001a\u001a\u00020\u00132\"\u0010\u0012\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000ej\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010`\u0011¢\u0006\u0004\b\u001a\u0010\u0015J1\u0010\u001b\u001a\u00020\u00132\"\u0010\u0012\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000ej\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010`\u0011¢\u0006\u0004\b\u001b\u0010\u0015J\u001d\u0010 \u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J'\u0010%\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\"2\b\u0010$\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b%\u0010&J\u0015\u0010(\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u000f¢\u0006\u0004\b(\u0010)J1\u0010*\u001a\u00020\u00132\"\u0010\u0012\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000ej\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010`\u0011¢\u0006\u0004\b*\u0010\u0015J\u0015\u0010,\u001a\u00020\u00132\u0006\u0010+\u001a\u00020\"¢\u0006\u0004\b,\u0010-J\u0015\u0010/\u001a\u00020\u00132\u0006\u0010.\u001a\u00020\"¢\u0006\u0004\b/\u0010-R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00100R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00101R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00102R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00103R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00104R\u001e\u00107\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u000306058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R \u0010:\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f09058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00108R\"\u0010<\u001a\u0010\u0012\f\u0012\n ;*\u0004\u0018\u00010\"0\"058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u00108R\"\u0010=\u001a\u0010\u0012\f\u0012\n ;*\u0004\u0018\u00010\"0\"058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u00108R0\u0010?\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0018\u00010>8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u001b\u0010H\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u0003060E8F¢\u0006\u0006\u001a\u0004\bF\u0010GR\u0017\u0010J\u001a\b\u0012\u0004\u0012\u00020\"0E8F¢\u0006\u0006\u001a\u0004\bI\u0010GR\u0017\u0010/\u001a\b\u0012\u0004\u0012\u00020\"0E8F¢\u0006\u0006\u001a\u0004\bK\u0010G¨\u0006L"}, d2 = {"Lcom/go/disney/flutter/view/DclFlutterViewModel;", "Landroidx/lifecycle/ViewModel;", "Lcom/go/disney/disneycruise/flutter/helpers/FlutterAppMetricsHelper;", "flutterAppMetricsHelper", "Lcom/go/disney/disneycruise/flutter/helpers/FlutterSettingsHelper;", "flutterSettingsHelper", "Lcom/go/disney/disneycruise/deeplink/manager/DeepLinkManager;", "deepLinkManager", "Lcom/go/disney/disneycruise/cache/GuestData;", "guestData", "Lkotlinx/coroutines/CoroutineDispatcher;", "dispatcher", "<init>", "(Lcom/go/disney/disneycruise/flutter/helpers/FlutterAppMetricsHelper;Lcom/go/disney/disneycruise/flutter/helpers/FlutterSettingsHelper;Lcom/go/disney/disneycruise/deeplink/manager/DeepLinkManager;Lcom/go/disney/disneycruise/cache/GuestData;Lkotlinx/coroutines/CoroutineDispatcher;)V", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "params", "", "recordCustomEvent", "(Ljava/util/HashMap;)V", "engine", "recordFlutterSuccessRequestEvent", "(Ljava/lang/String;Ljava/util/HashMap;)V", "recordFlutterErrorRequestEvent", "trackActionAnalytics", "trackStateAnalytics", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lio/flutter/plugin/common/MethodChannel$Result;", MamElements.MamResultExtension.ELEMENT, "getAccessToken", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lio/flutter/plugin/common/MethodChannel$Result;)V", "", "isUserAuthenticated", "token", "saveToken", "(ZLjava/lang/String;Lio/flutter/plugin/common/MethodChannel$Result;)V", "url", "deepLinkNavigation", "(Ljava/lang/String;)V", "addAnalyticsBaseContextData", "enabled", "setHandleBackPress", "(Z)V", "shouldClose", "closeView", "Lcom/go/disney/disneycruise/flutter/helpers/FlutterAppMetricsHelper;", "Lcom/go/disney/disneycruise/flutter/helpers/FlutterSettingsHelper;", "Lcom/go/disney/disneycruise/deeplink/manager/DeepLinkManager;", "Lcom/go/disney/disneycruise/cache/GuestData;", "Lkotlinx/coroutines/CoroutineDispatcher;", "Landroidx/lifecycle/MutableLiveData;", "Lcom/disney/wdpro/aligator/NavigationEntry;", "_navigationListener", "Landroidx/lifecycle/MutableLiveData;", "Lcom/go/disney/flutter/data/AuthTokenViewState;", "_authToken", "kotlin.jvm.PlatformType", "_shouldHandleBackPress", "_closeView", "", "analyticsBaseContextData", "Ljava/util/Map;", "getAnalyticsBaseContextData", "()Ljava/util/Map;", "setAnalyticsBaseContextData", "(Ljava/util/Map;)V", "Landroidx/lifecycle/LiveData;", "getNavigationListener", "()Landroidx/lifecycle/LiveData;", "navigationListener", "getShouldHandleBackPress", "shouldHandleBackPress", "getCloseView", "dcl-flutter_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DclFlutterViewModel extends ViewModel {
    private final MutableLiveData<AuthTokenViewState<String>> _authToken;
    private final MutableLiveData<Boolean> _closeView;
    private final MutableLiveData<NavigationEntry<?>> _navigationListener;
    private final MutableLiveData<Boolean> _shouldHandleBackPress;
    private Map<String, String> analyticsBaseContextData;
    private final DeepLinkManager deepLinkManager;
    private final CoroutineDispatcher dispatcher;
    private final FlutterAppMetricsHelper flutterAppMetricsHelper;
    private final FlutterSettingsHelper flutterSettingsHelper;
    private final GuestData guestData;

    @Inject
    public DclFlutterViewModel(FlutterAppMetricsHelper flutterAppMetricsHelper, FlutterSettingsHelper flutterSettingsHelper, DeepLinkManager deepLinkManager, GuestData guestData, @Named("FLUTTER_IO_DISPATCHER") CoroutineDispatcher dispatcher) {
        Intrinsics.checkNotNullParameter(flutterAppMetricsHelper, "flutterAppMetricsHelper");
        Intrinsics.checkNotNullParameter(flutterSettingsHelper, "flutterSettingsHelper");
        Intrinsics.checkNotNullParameter(deepLinkManager, "deepLinkManager");
        Intrinsics.checkNotNullParameter(guestData, "guestData");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.flutterAppMetricsHelper = flutterAppMetricsHelper;
        this.flutterSettingsHelper = flutterSettingsHelper;
        this.deepLinkManager = deepLinkManager;
        this.guestData = guestData;
        this.dispatcher = dispatcher;
        this._navigationListener = new MutableLiveData<>();
        this._authToken = new MutableLiveData<>();
        Boolean bool = Boolean.FALSE;
        this._shouldHandleBackPress = new MutableLiveData<>(bool);
        this._closeView = new MutableLiveData<>(bool);
    }

    public final LiveData<NavigationEntry<?>> getNavigationListener() {
        return this._navigationListener;
    }

    public final LiveData<Boolean> getShouldHandleBackPress() {
        return this._shouldHandleBackPress;
    }

    public final LiveData<Boolean> getCloseView() {
        return this._closeView;
    }

    public final void setAnalyticsBaseContextData(Map<String, String> map) {
        this.analyticsBaseContextData = map;
    }

    public final void recordCustomEvent(HashMap<String, Object> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (HashMapExtensionsKt.containsKeys(params, "name", AnalyticsAttribute.EVENT_TYPE_ATTRIBUTE, "attributes")) {
            this.flutterAppMetricsHelper.recordCustomEvent(params);
        }
    }

    public final void recordFlutterSuccessRequestEvent(String engine, HashMap<String, Object> params) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        Intrinsics.checkNotNullParameter(params, "params");
        this.flutterAppMetricsHelper.recordFlutterSuccessRequest(engine, params);
    }

    public final void recordFlutterErrorRequestEvent(String engine, HashMap<String, Object> params) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        Intrinsics.checkNotNullParameter(params, "params");
        this.flutterAppMetricsHelper.recordFlutterErrorRequest(engine, params);
    }

    public final void trackActionAnalytics(HashMap<String, Object> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.containsKey("action")) {
            String strValueOrDefaultString$default = KotlinExtensionsKt.valueOrDefaultString$default(params.get("action"), null, 1, null);
            addAnalyticsBaseContextData(params);
            this.flutterAppMetricsHelper.trackActionAnalytics(strValueOrDefaultString$default, params);
        }
    }

    public final void trackStateAnalytics(HashMap<String, Object> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.containsKey("state")) {
            String strValueOrDefaultString$default = KotlinExtensionsKt.valueOrDefaultString$default(params.get("state"), null, 1, null);
            addAnalyticsBaseContextData(params);
            this.flutterAppMetricsHelper.trackStateAnalytics(strValueOrDefaultString$default, params);
        }
    }

    /* JADX INFO: renamed from: com.go.disney.flutter.view.DclFlutterViewModel$getAccessToken$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DclFlutterViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.flutter.view.DclFlutterViewModel$getAccessToken$1", f = "DclFlutterViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C14391 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AuthenticationManager $authenticationManager;
        final /* synthetic */ MethodChannel.Result $result;
        int label;
        final /* synthetic */ DclFlutterViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14391(AuthenticationManager authenticationManager, DclFlutterViewModel dclFlutterViewModel, MethodChannel.Result result, Continuation<? super C14391> continuation) {
            super(2, continuation);
            this.$authenticationManager = authenticationManager;
            this.this$0 = dclFlutterViewModel;
            this.$result = result;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C14391(this.$authenticationManager, this.this$0, this.$result, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C14391) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.$authenticationManager.isUserAuthenticated()) {
                String tokenAuth = this.this$0.flutterSettingsHelper.getTokenAuth(this.$authenticationManager);
                this.this$0._authToken.postValue(new AuthTokenViewState.Success(tokenAuth));
                System.out.println((Object) tokenAuth);
                this.$result.success(tokenAuth);
            } else if (this.this$0.guestData.isAuthenticated()) {
                this.$result.success(this.this$0.guestData.getToken());
            } else {
                this.this$0._authToken.postValue(new AuthTokenViewState.NotAuthenticated());
                this.$result.notImplemented();
            }
            return Unit.INSTANCE;
        }
    }

    public final void getAccessToken(AuthenticationManager authenticationManager, MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(result, "result");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), this.dispatcher, null, new C14391(authenticationManager, this, result, null), 2, null);
    }

    /* JADX INFO: renamed from: com.go.disney.flutter.view.DclFlutterViewModel$saveToken$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DclFlutterViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.flutter.view.DclFlutterViewModel$saveToken$1", f = "DclFlutterViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C14401 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isUserAuthenticated;
        final /* synthetic */ MethodChannel.Result $result;
        final /* synthetic */ String $token;
        int label;
        final /* synthetic */ DclFlutterViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14401(boolean z, String str, DclFlutterViewModel dclFlutterViewModel, MethodChannel.Result result, Continuation<? super C14401> continuation) {
            super(2, continuation);
            this.$isUserAuthenticated = z;
            this.$token = str;
            this.this$0 = dclFlutterViewModel;
            this.$result = result;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C14401(this.$isUserAuthenticated, this.$token, this.this$0, this.$result, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C14401) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (!this.$isUserAuthenticated || this.$token == null) {
                this.this$0._authToken.postValue(new AuthTokenViewState.NotAuthenticated());
                this.$result.notImplemented();
            } else {
                this.this$0._authToken.postValue(new AuthTokenViewState.Success(this.$token));
                this.$result.success(this.$token);
            }
            return Unit.INSTANCE;
        }
    }

    public final void saveToken(boolean isUserAuthenticated, String token, MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(result, "result");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), this.dispatcher, null, new C14401(isUserAuthenticated, token, this, result, null), 2, null);
    }

    public final void deepLinkNavigation(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Uri uri = Uri.parse(url);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(new DeepLinkData(uri, new Bundle()), null), 3, null);
    }

    /* JADX INFO: renamed from: com.go.disney.flutter.view.DclFlutterViewModel$deepLinkNavigation$1, reason: invalid class name */
    /* JADX INFO: compiled from: DclFlutterViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.flutter.view.DclFlutterViewModel$deepLinkNavigation$1", f = "DclFlutterViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ DeepLinkData $deepLinkData;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(DeepLinkData deepLinkData, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$deepLinkData = deepLinkData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DclFlutterViewModel.this.new AnonymousClass1(this.$deepLinkData, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                DclFlutterViewModel.this._navigationListener.setValue(DclFlutterViewModel.this.deepLinkManager.getDeepLinkNavigation(this.$deepLinkData).get());
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void addAnalyticsBaseContextData(HashMap<String, Object> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Map<String, String> map = this.analyticsBaseContextData;
        if (map != null) {
            Object obj = params.get("attributes");
            if (obj != null) {
                Unit unit = null;
                HashMap map2 = obj instanceof HashMap ? (HashMap) obj : null;
                if (map2 != null) {
                    map2.putAll(map);
                    unit = Unit.INSTANCE;
                }
                if (unit != null) {
                    return;
                }
            }
            params.put("attributes", map);
        }
    }

    public final void setHandleBackPress(boolean enabled) {
        this._shouldHandleBackPress.postValue(Boolean.valueOf(enabled));
    }

    public final void closeView(boolean shouldClose) {
        this._closeView.postValue(Boolean.valueOf(shouldClose));
    }
}
