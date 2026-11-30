package com.disney.wdpro.my_plans_ui.ui.activity;

import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.profile_ui.lightbox.LightBoxCallbacks;
import com.disney.wdpro.profile_ui.lightbox.LightBoxNavigationEntry;
import com.wdpr.ee.ra.rahybrid.plugin.sso.SSOPlugin;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zm0.d0;
import zm0.s0;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 (2\u00020\u0001:\u0001(B%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tH\u0082@¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fH\u0082@¢\u0006\u0004\b\r\u0010\u000bJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\t¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001d\u0010\u001cR\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000f\u0010\u001eR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00020 0#8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/ui/activity/ItineraryHybridViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "Lkotlinx/coroutines/l0;", "ioDispatcher", "mainDispatcher", "<init>", "(Lcom/disney/wdpro/httpclient/authentication/f;Lkotlinx/coroutines/l0;Lkotlinx/coroutines/l0;)V", "", "shouldShowSecondarySignIn", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "fetchAccessToken", "Lcom/disney/wdpro/aligator/c;", "navigator", "", "setNavigator", "(Lcom/disney/wdpro/aligator/c;)V", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenReadyForSSOListener;", "requestTokenReadyForSSOListener", "requestTokenForSSO", "(Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenReadyForSSOListener;)V", "isUserAuthenticated", "()Z", "Lcom/disney/wdpro/httpclient/authentication/f;", "Lkotlinx/coroutines/l0;", "getIoDispatcher", "()Lkotlinx/coroutines/l0;", "getMainDispatcher", "Lcom/disney/wdpro/aligator/c;", "Lzm0/d0;", "Lcom/disney/wdpro/my_plans_ui/ui/activity/ItineraryHybridUiState;", "_uiState", "Lzm0/d0;", "Lkotlinx/coroutines/flow/StateFlow;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "Companion", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ItineraryHybridViewModel extends r1 {
    private static final String TAG = ItineraryHybridViewModel.class.getSimpleName();

    @NotNull
    private final d0<ItineraryHybridUiState> _uiState;

    @NotNull
    private final com.disney.wdpro.httpclient.authentication.f authenticationManager;

    @NotNull
    private final l0 ioDispatcher;

    @NotNull
    private final l0 mainDispatcher;
    private com.disney.wdpro.aligator.c navigator;

    @NotNull
    private final StateFlow<ItineraryHybridUiState> uiState;

    /* JADX INFO: renamed from: com.disney.wdpro.my_plans_ui.ui.activity.ItineraryHybridViewModel$fetchAccessToken$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/lang/String;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.my_plans_ui.ui.activity.ItineraryHybridViewModel$fetchAccessToken$2", f = "ItineraryHybridViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super String>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ItineraryHybridViewModel.this.new AnonymousClass2(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String accessToken = ItineraryHybridViewModel.this.authenticationManager.getAccessToken();
            return accessToken == null ? "" : accessToken;
        }

        public final Object invoke(p0 p0Var, Continuation<? super String> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.my_plans_ui.ui.activity.ItineraryHybridViewModel$requestTokenForSSO$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.my_plans_ui.ui.activity.ItineraryHybridViewModel$requestTokenForSSO$1", f = "ItineraryHybridViewModel.kt", i = {0, 1, 1, 2}, l = {51, 53, 56}, m = "invokeSuspend", n = {"accessToken", "accessToken", "showSecondarySignIn", "accessToken"}, s = {"L$0", "L$0", "Z$0", "L$0"}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ SSOPlugin.RequestTokenReadyForSSOListener $requestTokenReadyForSSOListener;
        Object L$0;
        boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(SSOPlugin.RequestTokenReadyForSSOListener requestTokenReadyForSSOListener, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$requestTokenReadyForSSOListener = requestTokenReadyForSSOListener;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ItineraryHybridViewModel.this.new AnonymousClass1(this.$requestTokenReadyForSSOListener, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:30:0x0067 A[Catch: Exception -> 0x001a, TryCatch #0 {Exception -> 0x001a, blocks: (B:8:0x0015, B:37:0x008f, B:38:0x0092, B:40:0x0098, B:42:0x009c, B:43:0x00a0, B:15:0x0029, B:33:0x007a, B:18:0x0031, B:28:0x005f, B:30:0x0067, B:21:0x0038, B:23:0x0040, B:25:0x0052, B:34:0x007e, B:44:0x00ac), top: B:49:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:32:0x0079  */
        /* JADX WARN: Code duplicated, block: B:38:0x0092 A[Catch: Exception -> 0x001a, PHI: r1
  0x0092: PHI (r1v7 java.lang.String) = (r1v3 java.lang.String), (r1v6 java.lang.String), (r1v9 java.lang.String) binds: [B:29:0x0065, B:33:0x007a, B:37:0x008f] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x001a, blocks: (B:8:0x0015, B:37:0x008f, B:38:0x0092, B:40:0x0098, B:42:0x009c, B:43:0x00a0, B:15:0x0029, B:33:0x007a, B:18:0x0031, B:28:0x005f, B:30:0x0067, B:21:0x0038, B:23:0x0040, B:25:0x0052, B:34:0x007e, B:44:0x00ac), top: B:49:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:40:0x0098 A[Catch: Exception -> 0x001a, TryCatch #0 {Exception -> 0x001a, blocks: (B:8:0x0015, B:37:0x008f, B:38:0x0092, B:40:0x0098, B:42:0x009c, B:43:0x00a0, B:15:0x0029, B:33:0x007a, B:18:0x0031, B:28:0x005f, B:30:0x0067, B:21:0x0038, B:23:0x0040, B:25:0x0052, B:34:0x007e, B:44:0x00ac), top: B:49:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:42:0x009c A[Catch: Exception -> 0x001a, TryCatch #0 {Exception -> 0x001a, blocks: (B:8:0x0015, B:37:0x008f, B:38:0x0092, B:40:0x0098, B:42:0x009c, B:43:0x00a0, B:15:0x0029, B:33:0x007a, B:18:0x0031, B:28:0x005f, B:30:0x0067, B:21:0x0038, B:23:0x0040, B:25:0x0052, B:34:0x007e, B:44:0x00ac), top: B:49:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:43:0x00a0 A[Catch: Exception -> 0x001a, TryCatch #0 {Exception -> 0x001a, blocks: (B:8:0x0015, B:37:0x008f, B:38:0x0092, B:40:0x0098, B:42:0x009c, B:43:0x00a0, B:15:0x0029, B:33:0x007a, B:18:0x0031, B:28:0x005f, B:30:0x0067, B:21:0x0038, B:23:0x0040, B:25:0x0052, B:34:0x007e, B:44:0x00ac), top: B:49:0x0009 }] */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x008c, code lost:
        
            if (r6 == r0) goto L36;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            String str;
            boolean zBooleanValue;
            SSOPlugin.RequestTokenReadyForSSOListener requestTokenReadyForSSOListener;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i != 0) {
                    if (i == 1) {
                        str = (String) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        zBooleanValue = ((Boolean) obj).booleanValue();
                        if (zBooleanValue) {
                            ItineraryHybridViewModel itineraryHybridViewModel = ItineraryHybridViewModel.this;
                            this.L$0 = SpillingKt.nullOutSpilledVariable(str);
                            this.Z$0 = zBooleanValue;
                            this.label = 2;
                            obj = itineraryHybridViewModel.fetchAccessToken(this);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else if (StringsKt.isBlank(str)) {
                            ItineraryHybridViewModel.this._uiState.setValue(ItineraryHybridUiState.Error.INSTANCE);
                        } else {
                            requestTokenReadyForSSOListener = this.$requestTokenReadyForSSOListener;
                            if (requestTokenReadyForSSOListener != null) {
                                requestTokenReadyForSSOListener.onJWTReadyForSSO(str);
                            }
                        }
                    } else if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        str = (String) obj;
                        if (StringsKt.isBlank(str)) {
                            requestTokenReadyForSSOListener = this.$requestTokenReadyForSSOListener;
                            if (requestTokenReadyForSSOListener != null) {
                                requestTokenReadyForSSOListener.onJWTReadyForSSO(str);
                            }
                        } else {
                            ItineraryHybridViewModel.this._uiState.setValue(ItineraryHybridUiState.Error.INSTANCE);
                        }
                    }
                    str = (String) obj;
                    if (StringsKt.isBlank(str)) {
                        requestTokenReadyForSSOListener = this.$requestTokenReadyForSSOListener;
                        if (requestTokenReadyForSSOListener != null) {
                            requestTokenReadyForSSOListener.onJWTReadyForSSO(str);
                        }
                    } else {
                        ItineraryHybridViewModel.this._uiState.setValue(ItineraryHybridUiState.Error.INSTANCE);
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    if (ItineraryHybridViewModel.this.isUserAuthenticated()) {
                        str = "";
                        if (ItineraryHybridViewModel.this.authenticationManager.getTrustLevel().isNotHigh()) {
                            ItineraryHybridViewModel itineraryHybridViewModel2 = ItineraryHybridViewModel.this;
                            this.L$0 = "";
                            this.label = 1;
                            obj = itineraryHybridViewModel2.shouldShowSecondarySignIn(this);
                            if (obj != coroutine_suspended) {
                                zBooleanValue = ((Boolean) obj).booleanValue();
                                if (zBooleanValue) {
                                    ItineraryHybridViewModel itineraryHybridViewModel3 = ItineraryHybridViewModel.this;
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(str);
                                    this.Z$0 = zBooleanValue;
                                    this.label = 2;
                                    obj = itineraryHybridViewModel3.fetchAccessToken(this);
                                    if (obj == coroutine_suspended) {
                                    }
                                    str = (String) obj;
                                    if (StringsKt.isBlank(str)) {
                                        requestTokenReadyForSSOListener = this.$requestTokenReadyForSSOListener;
                                        if (requestTokenReadyForSSOListener != null) {
                                            requestTokenReadyForSSOListener.onJWTReadyForSSO(str);
                                        }
                                    } else {
                                        ItineraryHybridViewModel.this._uiState.setValue(ItineraryHybridUiState.Error.INSTANCE);
                                    }
                                } else if (StringsKt.isBlank(str)) {
                                    requestTokenReadyForSSOListener = this.$requestTokenReadyForSSOListener;
                                    if (requestTokenReadyForSSOListener != null) {
                                        requestTokenReadyForSSOListener.onJWTReadyForSSO(str);
                                    }
                                } else {
                                    ItineraryHybridViewModel.this._uiState.setValue(ItineraryHybridUiState.Error.INSTANCE);
                                }
                            }
                        } else {
                            ItineraryHybridViewModel itineraryHybridViewModel4 = ItineraryHybridViewModel.this;
                            this.L$0 = SpillingKt.nullOutSpilledVariable("");
                            this.label = 3;
                            obj = itineraryHybridViewModel4.fetchAccessToken(this);
                        }
                        return coroutine_suspended;
                    }
                    ItineraryHybridViewModel.this._uiState.setValue(ItineraryHybridUiState.Error.INSTANCE);
                }
            } catch (Exception e) {
                e.getMessage();
                ItineraryHybridViewModel.this._uiState.setValue(ItineraryHybridUiState.Error.INSTANCE);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public ItineraryHybridViewModel(@NotNull com.disney.wdpro.httpclient.authentication.f fVar, @Named("ioDispatcher") @NotNull l0 l0Var, @Named("mainDispatcher") @NotNull l0 l0Var2) {
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        Intrinsics.checkNotNullParameter(l0Var, "ioDispatcher");
        Intrinsics.checkNotNullParameter(l0Var2, "mainDispatcher");
        this.authenticationManager = fVar;
        this.ioDispatcher = l0Var;
        this.mainDispatcher = l0Var2;
        d0<ItineraryHybridUiState> d0VarA = s0.a(ItineraryHybridUiState.Default.INSTANCE);
        this._uiState = d0VarA;
        this.uiState = d0VarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object fetchAccessToken(Continuation<? super String> continuation) {
        return kotlinx.coroutines.i.g(this.ioDispatcher, new AnonymousClass2(null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object shouldShowSecondarySignIn(Continuation<? super Boolean> continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        com.disney.wdpro.aligator.c cVar = this.navigator;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigator");
            cVar = null;
        }
        cVar.o(LightBoxNavigationEntry.Companion.getBuilderForSecondarySignIn(this).withCallbacks(new LightBoxCallbacks() { // from class: com.disney.wdpro.my_plans_ui.ui.activity.ItineraryHybridViewModel$shouldShowSecondarySignIn$2$1
            public boolean onCancel() {
                Continuation<Boolean> continuation2 = safeContinuation;
                Result.Companion companion = Result.Companion;
                continuation2.resumeWith(Result.constructor-impl(Boolean.FALSE));
                return super.onCancel();
            }

            public boolean onError() {
                Continuation<Boolean> continuation2 = safeContinuation;
                Result.Companion companion = Result.Companion;
                continuation2.resumeWith(Result.constructor-impl(Boolean.FALSE));
                return super.onError();
            }

            public boolean onSuccess() {
                Continuation<Boolean> continuation2 = safeContinuation;
                Result.Companion companion = Result.Companion;
                continuation2.resumeWith(Result.constructor-impl(Boolean.TRUE));
                return super.onSuccess();
            }
        }).build());
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    @NotNull
    public final l0 getIoDispatcher() {
        return this.ioDispatcher;
    }

    @NotNull
    public final l0 getMainDispatcher() {
        return this.mainDispatcher;
    }

    @NotNull
    public final StateFlow<ItineraryHybridUiState> getUiState() {
        return this.uiState;
    }

    public final boolean isUserAuthenticated() {
        return this.authenticationManager.isUserAuthenticated();
    }

    public final void requestTokenForSSO(@Nullable SSOPlugin.RequestTokenReadyForSSOListener requestTokenReadyForSSOListener) {
        kotlinx.coroutines.i.d(s1.a(this), this.mainDispatcher, (r0) null, new AnonymousClass1(requestTokenReadyForSSOListener, null), 2, (Object) null);
    }

    public final void setNavigator(@NotNull com.disney.wdpro.aligator.c navigator) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        this.navigator = navigator;
    }
}
