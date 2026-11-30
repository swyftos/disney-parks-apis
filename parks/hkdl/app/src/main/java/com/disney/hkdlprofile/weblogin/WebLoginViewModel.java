package com.disney.hkdlprofile.weblogin;

import android.app.Application;
import android.content.Context;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import androidx.lifecycle.u1;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlprofile.constants.HKDLProfileConstants;
import com.disney.hkdlprofile.data.model.AuthorizeData;
import com.disney.hkdlprofile.di.HKDLProfileComponent;
import com.disney.hkdlprofile.di.HKDLProfileUIComponentProvider;
import com.disney.hkdlprofile.domain.WebLoginUseCase;
import com.disney.hkdlprofile.model.HKDLProfileEnvironmentKt;
import com.disney.hkdlprofile.model.WebCoordinatorConfig;
import com.disney.hkdlprofile.model.WebCoordinatorEntryPoint;
import com.disney.hkdlprofile.model.WebCoordinatorPlugin;
import com.disney.hkdlprofile.utils.HKDLProfileUtils;
import com.disney.hkdlprofile.webview.HKDLProfileWebServices;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.wdpr.ee.ra.rahybrid.coordinator.HybridCoordinator;
import com.wdpr.ee.ra.rahybrid.hybridFactory.HybridFactory;
import com.wdpr.ee.ra.rahybrid.model.HybridWebConfig;
import java.io.UnsupportedEncodingException;
import java.net.HttpCookie;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import kn0.g;
import kn0.j;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import ln0.d0;
import ln0.i;
import ln0.k;
import ln0.s0;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 >2\u00020\u0001:\u0001>B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0018¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001fR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00140 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00140#8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020(0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\"R\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00020(0#8\u0006¢\u0006\f\n\u0004\b*\u0010%\u001a\u0004\b+\u0010'R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020(0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010\"R\u001d\u0010-\u001a\b\u0012\u0004\u0012\u00020(0#8\u0006¢\u0006\f\n\u0004\b-\u0010%\u001a\u0004\b.\u0010'R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020(0/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u001d\u00103\u001a\b\u0012\u0004\u0012\u00020(028\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u001c\u00108\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001070 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010\"R\u001f\u00109\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001070#8\u0006¢\u0006\f\n\u0004\b9\u0010%\u001a\u0004\b:\u0010'R\u001a\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00180/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u00101R\u001d\u0010<\u001a\b\u0012\u0004\u0012\u00020\u0018028\u0006¢\u0006\f\n\u0004\b<\u00104\u001a\u0004\b=\u00106¨\u0006?"}, d2 = {"Lcom/disney/hkdlprofile/weblogin/WebLoginViewModel;", "Landroidx/lifecycle/r1;", "Landroid/content/Context;", "applicationContext", "Lcom/disney/hkdlprofile/domain/WebLoginUseCase;", "webLoginUseCase", "Lqm/n;", "crashHelper", "<init>", "(Landroid/content/Context;Lcom/disney/hkdlprofile/domain/WebLoginUseCase;Lqm/n;)V", "Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", "webConfig", "()Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", "", "Ljava/net/HttpCookie;", "createCookies", "()Ljava/util/List;", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "makeCoordinator", "()Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "", WebLoginActivity.KEY_JWT, "", "isExternalIntent", "", "handleAuthCode", "(Ljava/lang/String;Z)V", "refresh", "()V", "Landroid/content/Context;", "Lcom/disney/hkdlprofile/domain/WebLoginUseCase;", "Lqm/n;", "Lln0/d0;", "_toolBarTitle", "Lln0/d0;", "Lkotlinx/coroutines/flow/StateFlow;", "toolBarTitle", "Lkotlinx/coroutines/flow/StateFlow;", "getToolBarTitle", "()Lkotlinx/coroutines/flow/StateFlow;", "", "_showLoading", "showLoading", "getShowLoading", "_showWebView", "showWebView", "getShowWebView", "Lkn0/g;", "_finishWithResultEvent", "Lkn0/g;", "Lln0/i;", "finishWithResultEvent", "Lln0/i;", "getFinishWithResultEvent", "()Lln0/i;", "Lcom/disney/hkdlprofile/weblogin/EmptyStatus;", "_emptyViewStatus", "emptyViewStatus", "getEmptyViewStatus", "_forceRefreshEvent", "forceRefreshEvent", "getForceRefreshEvent", "Companion", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nWebLoginViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebLoginViewModel.kt\ncom/disney/hkdlprofile/weblogin/WebLoginViewModel\n+ 2 InitializerViewModelFactory.kt\nandroidx/lifecycle/viewmodel/InitializerViewModelFactoryKt\n*L\n1#1,166:1\n32#2:167\n69#2,2:168\n*S KotlinDebug\n*F\n+ 1 WebLoginViewModel.kt\ncom/disney/hkdlprofile/weblogin/WebLoginViewModel\n*L\n46#1:167\n47#1:168,2\n*E\n"})
public final class WebLoginViewModel extends r1 {
    public static final String CALLBACK = "hkdl://hkdlprofile/login-success";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final u1.c Factory;
    private final d0<EmptyStatus> _emptyViewStatus;
    private final g<Integer> _finishWithResultEvent;
    private final g<Unit> _forceRefreshEvent;
    private final d0<Integer> _showLoading;
    private final d0<Integer> _showWebView;
    private final d0<String> _toolBarTitle;
    private final Context applicationContext;
    private final n crashHelper;
    private final StateFlow<EmptyStatus> emptyViewStatus;
    private final i<Integer> finishWithResultEvent;
    private final i<Unit> forceRefreshEvent;
    private final StateFlow<Integer> showLoading;
    private final StateFlow<Integer> showWebView;
    private final StateFlow<String> toolBarTitle;
    private final WebLoginUseCase webLoginUseCase;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/hkdlprofile/weblogin/WebLoginViewModel$Companion;", "", "<init>", "()V", "Landroidx/lifecycle/u1$c;", "Factory", "Landroidx/lifecycle/u1$c;", "getFactory", "()Landroidx/lifecycle/u1$c;", "", "CALLBACK", "Ljava/lang/String;", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final u1.c getFactory() {
            return WebLoginViewModel.Factory;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.hkdlprofile.weblogin.WebLoginViewModel$handleAuthCode$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlprofile.weblogin.WebLoginViewModel$handleAuthCode$1", f = "WebLoginViewModel.kt", i = {}, l = {92}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isExternalIntent;
        final /* synthetic */ String $jwt;
        int label;
        final /* synthetic */ WebLoginViewModel this$0;

        /* JADX INFO: renamed from: com.disney.hkdlprofile.weblogin.WebLoginViewModel$handleAuthCode$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.hkdlprofile.weblogin.WebLoginViewModel$handleAuthCode$1$1", f = "WebLoginViewModel.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2}, l = {99, 102, 104}, m = "invokeSuspend", n = {"$this$withContext", "$this$invokeSuspend_u24lambda_u240", "$i$a$-runCatching-WebLoginViewModel$handleAuthCode$1$1$1", "$this$withContext", "$this$invokeSuspend_u24lambda_u240", "data", "$i$a$-runCatching-WebLoginViewModel$handleAuthCode$1$1$1", "$this$withContext", "it", "$i$a$-onSuccess-WebLoginViewModel$handleAuthCode$1$1$2"}, s = {"L$0", "L$2", "I$0", "L$0", "L$1", "L$2", "I$0", "L$0", "L$2", "I$0"}, v = 1)
        static final class C00251 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ boolean $isExternalIntent;
            final /* synthetic */ String $jwt;
            int I$0;
            private /* synthetic */ Object L$0;
            Object L$1;
            Object L$2;
            int label;
            final /* synthetic */ WebLoginViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00251(boolean z, WebLoginViewModel webLoginViewModel, String str, Continuation<? super C00251> continuation) {
                super(2, continuation);
                this.$isExternalIntent = z;
                this.this$0 = webLoginViewModel;
                this.$jwt = str;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C00251 c00251 = new C00251(this.$isExternalIntent, this.this$0, this.$jwt, continuation);
                c00251.L$0 = obj;
                return c00251;
            }

            /* JADX WARN: Code duplicated, block: B:34:0x00c7  */
            /* JADX WARN: Code duplicated, block: B:37:0x00ec  */
            /* JADX WARN: Code duplicated, block: B:41:0x00f6  */
            public final Object invokeSuspend(Object obj) {
                Object obj2;
                WebLoginViewModel webLoginViewModel;
                g gVar;
                Integer numBoxInt;
                Object obj3;
                WebLoginViewModel webLoginViewModel2;
                Throwable th;
                WebLoginViewModel webLoginViewModel3;
                p0 p0Var;
                int i;
                p0 p0Var2 = (p0) this.L$0;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = this.label;
                try {
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(obj);
                        boolean z = this.$isExternalIntent;
                        webLoginViewModel3 = this.this$0;
                        String str = this.$jwt;
                        Result.Companion companion = Result.Companion;
                        if (z) {
                            webLoginViewModel3._showWebView.setValue(Boxing.boxInt(8));
                            webLoginViewModel3._showLoading.setValue(Boxing.boxInt(0));
                        }
                        WebLoginUseCase webLoginUseCase = webLoginViewModel3.webLoginUseCase;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var2);
                        this.L$1 = webLoginViewModel3;
                        this.L$2 = SpillingKt.nullOutSpilledVariable(p0Var2);
                        this.I$0 = 0;
                        this.label = 1;
                        obj = webLoginUseCase.handleA2SAuthCodeJwt(str, this);
                        if (obj != coroutine_suspended) {
                            p0Var = p0Var2;
                            i = 0;
                        }
                        return coroutine_suspended;
                    }
                    if (i2 == 1) {
                        i = this.I$0;
                        p0Var = (p0) this.L$2;
                        webLoginViewModel3 = (WebLoginViewModel) this.L$1;
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (i2 == 2) {
                            ResultKt.throwOnFailure(obj);
                            obj2 = Result.constructor-impl(Unit.INSTANCE);
                            webLoginViewModel = this.this$0;
                            if (Result.isSuccess-impl(obj2)) {
                                gVar = webLoginViewModel._finishWithResultEvent;
                                numBoxInt = Boxing.boxInt(-1);
                                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var2);
                                this.L$1 = obj2;
                                this.L$2 = SpillingKt.nullOutSpilledVariable((Unit) obj2);
                                this.I$0 = 0;
                                this.label = 3;
                                if (gVar.o(numBoxInt, this) != coroutine_suspended) {
                                    obj3 = obj2;
                                }
                                return coroutine_suspended;
                            }
                            webLoginViewModel2 = this.this$0;
                            th = Result.exceptionOrNull-impl(obj2);
                            if (th != null) {
                                th.getLocalizedMessage();
                                webLoginViewModel2._emptyViewStatus.setValue(EmptyStatus.SystemError);
                                webLoginViewModel2.crashHelper.recordHandledException(new Exception(th));
                            }
                            return Unit.INSTANCE;
                        }
                        if (i2 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        obj3 = this.L$1;
                        ResultKt.throwOnFailure(obj);
                    }
                    obj2 = obj3;
                    webLoginViewModel2 = this.this$0;
                    th = Result.exceptionOrNull-impl(obj2);
                    if (th != null) {
                        th.getLocalizedMessage();
                        webLoginViewModel2._emptyViewStatus.setValue(EmptyStatus.SystemError);
                        webLoginViewModel2.crashHelper.recordHandledException(new Exception(th));
                    }
                    return Unit.INSTANCE;
                    WebLoginUseCase webLoginUseCase2 = webLoginViewModel3.webLoginUseCase;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var2);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(p0Var);
                    this.L$2 = SpillingKt.nullOutSpilledVariable((AuthorizeData) obj);
                    this.I$0 = i;
                    this.label = 2;
                    if (webLoginUseCase2.getHKDLUserProfile(this) != coroutine_suspended) {
                        obj2 = Result.constructor-impl(Unit.INSTANCE);
                        webLoginViewModel = this.this$0;
                        if (Result.isSuccess-impl(obj2)) {
                            gVar = webLoginViewModel._finishWithResultEvent;
                            numBoxInt = Boxing.boxInt(-1);
                            this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var2);
                            this.L$1 = obj2;
                            this.L$2 = SpillingKt.nullOutSpilledVariable((Unit) obj2);
                            this.I$0 = 0;
                            this.label = 3;
                            if (gVar.o(numBoxInt, this) != coroutine_suspended) {
                                obj3 = obj2;
                                obj2 = obj3;
                            }
                        }
                        webLoginViewModel2 = this.this$0;
                        th = Result.exceptionOrNull-impl(obj2);
                        if (th != null) {
                            th.getLocalizedMessage();
                            webLoginViewModel2._emptyViewStatus.setValue(EmptyStatus.SystemError);
                            webLoginViewModel2.crashHelper.recordHandledException(new Exception(th));
                        }
                        return Unit.INSTANCE;
                    }
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.Companion;
                    obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
                }
                return coroutine_suspended;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(boolean z, WebLoginViewModel webLoginViewModel, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$isExternalIntent = z;
            this.this$0 = webLoginViewModel;
            this.$jwt = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$isExternalIntent, this.this$0, this.$jwt, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                l0 l0VarB = g1.b();
                C00251 c00251 = new C00251(this.$isExternalIntent, this.this$0, this.$jwt, null);
                this.label = 1;
                if (kotlinx.coroutines.i.g(l0VarB, c00251, this) == coroutine_suspended) {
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

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.hkdlprofile.weblogin.WebLoginViewModel$refresh$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlprofile.weblogin.WebLoginViewModel$refresh$1", f = "WebLoginViewModel.kt", i = {}, l = {120}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C01711 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C01711(Continuation<? super C01711> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WebLoginViewModel.this.new C01711(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                WebLoginViewModel.this._emptyViewStatus.setValue((Object) null);
                WebLoginViewModel.this._showWebView.setValue(Boxing.boxInt(0));
                WebLoginViewModel.this._showLoading.setValue(Boxing.boxInt(8));
                g gVar = WebLoginViewModel.this._forceRefreshEvent;
                Unit unit = Unit.INSTANCE;
                this.label = 1;
                if (gVar.o(unit, this) == coroutine_suspended) {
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

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        t5.c cVar = new t5.c();
        cVar.a(Reflection.getOrCreateKotlinClass(WebLoginViewModel.class), new Function1() { // from class: com.disney.hkdlprofile.weblogin.e
            public final Object invoke(Object obj) {
                return WebLoginViewModel.Factory$lambda$0$0((t5.a) obj);
            }
        });
        Factory = cVar.b();
    }

    public WebLoginViewModel(Context context, WebLoginUseCase webLoginUseCase, n nVar) {
        Intrinsics.checkNotNullParameter(context, "applicationContext");
        Intrinsics.checkNotNullParameter(webLoginUseCase, "webLoginUseCase");
        Intrinsics.checkNotNullParameter(nVar, "crashHelper");
        this.applicationContext = context;
        this.webLoginUseCase = webLoginUseCase;
        this.crashHelper = nVar;
        d0<String> d0VarA = s0.a(ViewKt.localize(context, "Sign In"));
        this._toolBarTitle = d0VarA;
        this.toolBarTitle = d0VarA;
        d0<Integer> d0VarA2 = s0.a(8);
        this._showLoading = d0VarA2;
        this.showLoading = d0VarA2;
        d0<Integer> d0VarA3 = s0.a(0);
        this._showWebView = d0VarA3;
        this.showWebView = d0VarA3;
        g<Integer> gVarB = j.b(-2, (kn0.a) null, (Function1) null, 6, (Object) null);
        this._finishWithResultEvent = gVarB;
        this.finishWithResultEvent = k.W(gVarB);
        d0<EmptyStatus> d0VarA4 = s0.a((Object) null);
        this._emptyViewStatus = d0VarA4;
        this.emptyViewStatus = d0VarA4;
        g<Unit> gVarB2 = j.b(-2, (kn0.a) null, (Function1) null, 6, (Object) null);
        this._forceRefreshEvent = gVarB2;
        this.forceRefreshEvent = k.W(gVarB2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final WebLoginViewModel Factory$lambda$0$0(t5.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "$this$initializer");
        Object objA = aVar.a(u1.a.e);
        if (objA == null) {
            throw new IllegalStateException("Required value was null.");
        }
        Application application = (Application) objA;
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.hkdlprofile.di.HKDLProfileUIComponentProvider");
        HKDLProfileComponent hKDLProfileUiComponent = ((HKDLProfileUIComponentProvider) application).getHKDLProfileUiComponent();
        Context applicationContext = application.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return new WebLoginViewModel(applicationContext, hKDLProfileUiComponent.hkdlUseCaseManager().getWebLoginUseCase(), hKDLProfileUiComponent.hkdlCrashHelper());
    }

    private final List<HttpCookie> createCookies() {
        ArrayList arrayList = new ArrayList();
        HttpCookie httpCookie = new HttpCookie(HKDLProfileConstants.APIConstants.Cookie.COOKIES_KEY_HYBRID_NAV_BAR, HKDLProfileConstants.APIConstants.Cookie.HIDE_HYBRID_NAV_BAR);
        httpCookie.setHttpOnly(true);
        httpCookie.setSecure(true);
        arrayList.add(httpCookie);
        return arrayList;
    }

    private final HybridWebConfig webConfig() throws UnsupportedEncodingException {
        String str = "/a2s/svc/authenticate/?callback=" + URLEncoder.encode(CALLBACK, "utf-8") + "&client=hkdl-mobile&flow=profile";
        String str2 = HKDLProfileEnvironmentKt.hkdlProfileEnvironment(this.applicationContext).getHKDLProfileWebViewBaseUrl() + str;
        Gson gson = new Gson();
        Object objFromJson = GsonInstrumentation.fromJson(gson, GsonInstrumentation.toJson(gson, new WebCoordinatorConfig("hkdl_web_login_webview", CollectionsKt.listOf(new WebCoordinatorPlugin(WebLoginPlugin.ID)), CollectionsKt.listOf(new WebCoordinatorEntryPoint(HKDLProfileWebServices.ENTRY_POINT_WEB_VIEW, str2, 30, 30)))), HybridWebConfig.class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        return (HybridWebConfig) objFromJson;
    }

    public final StateFlow<EmptyStatus> getEmptyViewStatus() {
        return this.emptyViewStatus;
    }

    public final i<Integer> getFinishWithResultEvent() {
        return this.finishWithResultEvent;
    }

    public final i<Unit> getForceRefreshEvent() {
        return this.forceRefreshEvent;
    }

    public final StateFlow<Integer> getShowLoading() {
        return this.showLoading;
    }

    public final StateFlow<Integer> getShowWebView() {
        return this.showWebView;
    }

    public final StateFlow<String> getToolBarTitle() {
        return this.toolBarTitle;
    }

    public final void handleAuthCode(String jwt, boolean isExternalIntent) {
        Intrinsics.checkNotNullParameter(jwt, WebLoginActivity.KEY_JWT);
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass1(isExternalIntent, this, jwt, null), 3, (Object) null);
    }

    public final HybridCoordinator makeCoordinator() {
        HybridCoordinator hybridCoordinatorMakeCoordinator = HybridFactory.makeCoordinator(this.applicationContext, webConfig(), CollectionsKt.listOf(WebLoginPlugin.class), createCookies(), new HKDLProfileUtils().getDeviceDataForLoginParamHashMap(this.applicationContext));
        Intrinsics.checkNotNullExpressionValue(hybridCoordinatorMakeCoordinator, "makeCoordinator(...)");
        return hybridCoordinatorMakeCoordinator;
    }

    public final void refresh() {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C01711(null), 3, (Object) null);
    }
}
