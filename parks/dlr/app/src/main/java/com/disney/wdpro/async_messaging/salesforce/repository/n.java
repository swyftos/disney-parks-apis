package com.disney.wdpro.async_messaging.salesforce.repository;

import androidx.lifecycle.e0;
import androidx.lifecycle.x;
import com.couchbase.lite.internal.BaseTLSIdentity;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.uxproxy.UXProxyConstants;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import n1.b3;
import n1.w;
import n1.w3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zm0.d0;
import zm0.s0;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003BC\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0013¢\u0006\u0004\b\u0019\u0010\u0017J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b!\u0010 J\u0010\u0010#\u001a\u00020\"H\u0096@¢\u0006\u0004\b#\u0010\u0015J\u000f\u0010$\u001a\u00020\u0013H\u0016¢\u0006\u0004\b$\u0010\u0017J\u0017\u0010'\u001a\u00020\u00132\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0013H\u0016¢\u0006\u0004\b,\u0010\u0017J\u001d\u0010/\u001a\u00020\u00132\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00130-H\u0017¢\u0006\u0004\b/\u00100R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00101R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00102R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00103R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00104R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00105R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u00106R\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u00106R\u001c\u00108\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010)078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u001f\u0010;\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010)0:8\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u0018\u0010@\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0018\u0010B\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010AR\u0018\u0010C\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010E\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010DR*\u0010G\u001a\u00020\u001a2\u0006\u0010F\u001a\u00020\u001a8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010\u001c\"\u0004\bJ\u0010K¨\u0006L"}, d2 = {"Lcom/disney/wdpro/async_messaging/salesforce/repository/n;", "Lnl/a;", "", "Lil/a;", "Lcom/disney/wdpro/async_messaging/salesforce/repository/b;", "badgeManager", "Lcom/disney/wdpro/async_messaging/salesforce/repository/a;", "authManager", "Lcom/disney/wdpro/async_messaging/salesforce/repository/l;", "salesForceClient", "Lcom/disney/wdpro/async_messaging/analytics/b;", "campaign", "Landroidx/lifecycle/x;", "asyncScope", "Lkotlinx/coroutines/l0;", "mainDispatcher", "ioDispatcher", "<init>", "(Lcom/disney/wdpro/async_messaging/salesforce/repository/b;Lcom/disney/wdpro/async_messaging/salesforce/repository/a;Lcom/disney/wdpro/async_messaging/salesforce/repository/l;Lcom/disney/wdpro/async_messaging/analytics/b;Landroidx/lifecycle/x;Lkotlinx/coroutines/l0;Lkotlinx/coroutines/l0;)V", "", BaseTLSIdentity.CERT_ATTRIBUTE_COUNTRY, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "z", "()V", "initialize", "t", "", "y", "()Z", "Landroidx/lifecycle/e0;", "owner", "onStart", "(Landroidx/lifecycle/e0;)V", "onPause", "", "a", "b", "Lcom/disney/wdpro/async_messaging/salesforce/android/smi/messaging/features/core/a;", "hiddenPreChat", "A", "(Lcom/disney/wdpro/async_messaging/salesforce/android/smi/messaging/features/core/a;)V", "", "u", "()Ljava/lang/String;", "x", "Lkotlin/Function0;", "onExit", "d", "(Lkotlin/jvm/functions/Function0;Ln1/m;I)V", "Lcom/disney/wdpro/async_messaging/salesforce/repository/b;", "Lcom/disney/wdpro/async_messaging/salesforce/repository/a;", "Lcom/disney/wdpro/async_messaging/salesforce/repository/l;", "Lcom/disney/wdpro/async_messaging/analytics/b;", "Landroidx/lifecycle/x;", "Lkotlinx/coroutines/l0;", "Lzm0/d0;", "_surveyUrl", "Lzm0/d0;", "Lkotlinx/coroutines/flow/StateFlow;", "surveyUrl", "Lkotlinx/coroutines/flow/StateFlow;", "w", "()Lkotlinx/coroutines/flow/StateFlow;", "Lkotlinx/coroutines/f2;", "job", "Lkotlinx/coroutines/f2;", "surveyJob", "lastShownSurveyEntryId", "Ljava/lang/String;", "lastEmittedSurveyEntryId", "value", "showBadging", "Z", UXProxyConstants.DeviceCapabilities.VERSION_KEY, "B", "(Z)V", "async-messaging_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class n implements nl.a, il.a {
    public static final int $stable = 8;

    @NotNull
    private final d0<String> _surveyUrl;

    @NotNull
    private final x asyncScope;

    @NotNull
    private final com.disney.wdpro.async_messaging.salesforce.repository.a authManager;

    @NotNull
    private final com.disney.wdpro.async_messaging.salesforce.repository.b badgeManager;

    @NotNull
    private final com.disney.wdpro.async_messaging.analytics.b campaign;

    @NotNull
    private final l0 ioDispatcher;

    @Nullable
    private f2 job;

    @Nullable
    private String lastEmittedSurveyEntryId;

    @Nullable
    private String lastShownSurveyEntryId;

    @NotNull
    private final l0 mainDispatcher;

    @NotNull
    private final l salesForceClient;
    private boolean showBadging;

    @Nullable
    private f2 surveyJob;

    @NotNull
    private final StateFlow<String> surveyUrl;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.async_messaging.salesforce.repository.SalesForceRepository$initialize$1", f = "SalesForceRepository.kt", i = {0, 1}, l = {92, 95}, m = "invokeSuspend", n = {"token", "token"}, s = {"L$0", "L$0"}, v = 1)
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return n.this.new a(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0081, code lost:
        
            if (r6.C(r5) == r0) goto L19;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            String strB;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    strB = (String) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                n.this.salesForceClient.isInitialized();
                n.this.campaign.c();
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            n.this.authManager.isUserAuthenticated();
            if (n.this.authManager.isUserAuthenticated()) {
                strB = n.this.authManager.b();
                if (strB != null) {
                    l lVar = n.this.salesForceClient;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(strB);
                    this.label = 1;
                    if (lVar.f(strB, this) != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                new Exception("no FCM token");
            }
            n.this.campaign.c();
            return Unit.INSTANCE;
            n.this.z();
            com.disney.wdpro.async_messaging.salesforce.repository.b bVar = n.this.badgeManager;
            n nVar = n.this;
            bVar.b(nVar, nVar.asyncScope);
            n nVar2 = n.this;
            this.L$0 = SpillingKt.nullOutSpilledVariable(strB);
            this.label = 2;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.async_messaging.salesforce.repository.SalesForceRepository$logOut$1", f = "SalesForceRepository.kt", i = {}, l = {179, 180}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return n.this.new b(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0057, code lost:
        
            if (r5.e(true, r4) == r0) goto L18;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                n.this.badgeManager.a(new String[]{"BADGE_IN_LIVE_CHAT"});
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            f2 f2Var = n.this.surveyJob;
            if (f2Var != null) {
                f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
            }
            n.this.surveyJob = null;
            n.this.lastShownSurveyEntryId = null;
            n.this.lastEmittedSurveyEntryId = null;
            com.disney.wdpro.async_messaging.salesforce.repository.a aVar = n.this.authManager;
            this.label = 1;
            if (aVar.a(true, this) != coroutine_suspended) {
            }
            return coroutine_suspended;
            l lVar = n.this.salesForceClient;
            this.label = 2;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.async_messaging.salesforce.repository.SalesForceRepository$observeConversation$1", f = "SalesForceRepository.kt", i = {}, l = {147}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(n nVar, int i) {
            if (nVar.getShowBadging()) {
                nVar.badgeManager.b(nVar, nVar.asyncScope);
            }
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return n.this.new c(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                l lVar = n.this.salesForceClient;
                final n nVar = n.this;
                Function1<? super Integer, Unit> function1 = new Function1() { // from class: com.disney.wdpro.async_messaging.salesforce.repository.o
                    public final Object invoke(Object obj2) {
                        return n.c.c(nVar, ((Integer) obj2).intValue());
                    }
                };
                this.label = 1;
                if (lVar.j(function1, this) == coroutine_suspended) {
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

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.async_messaging.salesforce.repository.SalesForceRepository$startSurveyListener$2", f = "SalesForceRepository.kt", i = {}, l = {112}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(n nVar, SurveyInterceptEvent surveyInterceptEvent) {
            if (Intrinsics.areEqual(surveyInterceptEvent.getEntryId(), nVar.lastShownSurveyEntryId)) {
                surveyInterceptEvent.getEntryId();
                return Unit.INSTANCE;
            }
            nVar.lastEmittedSurveyEntryId = surveyInterceptEvent.getEntryId();
            nVar._surveyUrl.setValue(surveyInterceptEvent.getUrl());
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return n.this.new d(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                l lVar = n.this.salesForceClient;
                final n nVar = n.this;
                Function1<? super SurveyInterceptEvent, Unit> function1 = new Function1() { // from class: com.disney.wdpro.async_messaging.salesforce.repository.p
                    public final Object invoke(Object obj2) {
                        return n.d.c(nVar, (SurveyInterceptEvent) obj2);
                    }
                };
                this.label = 1;
                if (lVar.d(function1, this) == coroutine_suspended) {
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

    @Inject
    public n(@NotNull com.disney.wdpro.async_messaging.salesforce.repository.b bVar, @NotNull com.disney.wdpro.async_messaging.salesforce.repository.a aVar, @NotNull l lVar, @NotNull com.disney.wdpro.async_messaging.analytics.b bVar2, @NotNull x xVar, @NotNull l0 l0Var, @NotNull l0 l0Var2) {
        Intrinsics.checkNotNullParameter(bVar, "badgeManager");
        Intrinsics.checkNotNullParameter(aVar, "authManager");
        Intrinsics.checkNotNullParameter(lVar, "salesForceClient");
        Intrinsics.checkNotNullParameter(bVar2, "campaign");
        Intrinsics.checkNotNullParameter(xVar, "asyncScope");
        Intrinsics.checkNotNullParameter(l0Var, "mainDispatcher");
        Intrinsics.checkNotNullParameter(l0Var2, "ioDispatcher");
        this.badgeManager = bVar;
        this.authManager = aVar;
        this.salesForceClient = lVar;
        this.campaign = bVar2;
        this.asyncScope = xVar;
        this.mainDispatcher = l0Var;
        this.ioDispatcher = l0Var2;
        d0<String> d0VarA = s0.a((Object) null);
        this._surveyUrl = d0VarA;
        this.surveyUrl = zm0.k.c(d0VarA);
        this.showBadging = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object C(Continuation<? super Unit> continuation) {
        f2 f2Var = this.surveyJob;
        if (f2Var != null) {
            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
        }
        this.surveyJob = kotlinx.coroutines.i.d(this.asyncScope, this.ioDispatcher, (r0) null, new d(null), 2, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(n nVar, Function0 function0, int i, n1.m mVar, int i2) {
        nVar.d(function0, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z() {
        f2 f2Var = this.job;
        if (f2Var != null) {
            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
        }
        this.job = kotlinx.coroutines.i.d(this.asyncScope, this.mainDispatcher, (r0) null, new c(null), 2, (Object) null);
    }

    public void A(@NotNull com.disney.wdpro.async_messaging.salesforce.android.smi.messaging.features.core.a hiddenPreChat) {
        Intrinsics.checkNotNullParameter(hiddenPreChat, "hiddenPreChat");
        this.salesForceClient.h(hiddenPreChat);
    }

    public void B(boolean z) {
        this.showBadging = z;
        if (z) {
            return;
        }
        this.badgeManager.a(new String[]{"BADGE_IN_LIVE_CHAT", "BADGE_IN_BOTTOM_BAR"});
    }

    @Override // nl.c
    @Nullable
    public Object a(@NotNull Continuation<? super Integer> continuation) {
        return this.salesForceClient.b(continuation);
    }

    @Override // nl.b
    public void b() {
        kotlinx.coroutines.i.d(this.asyncScope, this.mainDispatcher, (r0) null, new b(null), 2, (Object) null);
    }

    public void d(@NotNull final Function0<Unit> function0, @Nullable n1.m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(function0, "onExit");
        n1.m mVarA = mVar.A(108243836);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(this) ? 32 : 16;
        }
        if (mVarA.e((i2 & 19) != 18, i2 & 1)) {
            if (w.P()) {
                w.Y(108243836, i2, -1, "com.disney.wdpro.async_messaging.salesforce.repository.SalesForceRepository.SalesForceUi (SalesForceRepository.kt:193)");
            }
            this.salesForceClient.i(function0, mVarA, i2 & 14);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.async_messaging.salesforce.repository.m
                public final Object invoke(Object obj, Object obj2) {
                    return n.e(this.a, function0, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @Override // nl.b
    public void initialize() {
        kotlinx.coroutines.i.d(this.asyncScope, this.mainDispatcher, (r0) null, new a(null), 2, (Object) null);
    }

    public /* bridge */ void onCreate(@NotNull e0 e0Var) {
        super.onCreate(e0Var);
    }

    public /* bridge */ void onDestroy(@NotNull e0 e0Var) {
        super.onDestroy(e0Var);
    }

    public void onPause(@NotNull e0 owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        if (y()) {
            this.salesForceClient.g();
        }
    }

    public /* bridge */ void onResume(@NotNull e0 e0Var) {
        super.onResume(e0Var);
    }

    public void onStart(@NotNull e0 owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        if (y()) {
            this.salesForceClient.c(this.asyncScope);
        }
    }

    public /* bridge */ void onStop(@NotNull e0 e0Var) {
        super.onStop(e0Var);
    }

    public final void t() {
        this.lastShownSurveyEntryId = this.lastEmittedSurveyEntryId;
        this.lastEmittedSurveyEntryId = null;
        this._surveyUrl.setValue((Object) null);
    }

    @NotNull
    public String u() {
        return this.salesForceClient.getConversationId();
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public boolean getShowBadging() {
        return this.showBadging;
    }

    @NotNull
    public final StateFlow<String> w() {
        return this.surveyUrl;
    }

    public void x() {
        this.salesForceClient.a();
    }

    public boolean y() {
        return this.salesForceClient.isInitialized();
    }

    public /* synthetic */ n(com.disney.wdpro.async_messaging.salesforce.repository.b bVar, com.disney.wdpro.async_messaging.salesforce.repository.a aVar, l lVar, com.disney.wdpro.async_messaging.analytics.b bVar2, x xVar, l0 l0Var, l0 l0Var2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar, aVar, lVar, bVar2, xVar, l0Var, (i & 64) != 0 ? g1.b() : l0Var2);
    }
}
