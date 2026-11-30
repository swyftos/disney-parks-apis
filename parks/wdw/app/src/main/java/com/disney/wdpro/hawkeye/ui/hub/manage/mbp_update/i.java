package com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update;

import com.disney.wdpro.eservices_ui.olci.viewmodels.ResortMessagingViewModel;
import com.disney.wdpro.ma.support.core.result.Result;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.m3;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import po0.d0;
import po0.h0;
import po0.s0;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0082@¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0082@¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u000e*\u00060\u0012j\u0002`\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J0\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0019H\u0096@¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001fR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010 R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010\u001a\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010%R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\"0&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006*"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/i;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/h;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/hawkeye/headless/api/c;", "headless", "Lcom/disney/wdpro/hawkeye/domain/mbp/update/a;", "getFirmwareImageUseCase", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/use_case/c;", "connectWithRetry", "<init>", "(Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/hawkeye/headless/api/c;Lcom/disney/wdpro/hawkeye/domain/mbp/update/a;Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/use_case/c;)V", "Lyt/a;", "mbpHub", "", "l", "(Lyt/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "j", "Lcom/disney/wdpro/ma/support/core/result/Result$Failure;", "Lcom/disney/wdpro/ma/support/core/result/MAFailure;", "k", "(Lcom/disney/wdpro/ma/support/core/result/Result$Failure;)V", "", "firmwareVersion", "firmwareUrl", "Llr/a$b$a;", "mbpConfiguration", "a", "(Lyt/a;Ljava/lang/String;Ljava/lang/String;Llr/a$b$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/hawkeye/headless/api/c;", "Lcom/disney/wdpro/hawkeye/domain/mbp/update/a;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/use_case/c;", "Lpo0/d0;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/g;", "_currentState", "Lpo0/d0;", "Llr/a$b$a;", "Lkotlinx/coroutines/flow/StateFlow;", "getCurrentState", "()Lkotlinx/coroutines/flow/StateFlow;", "currentState", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeFirmwareUpdateStateMachine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeFirmwareUpdateStateMachine.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeFirmwareUpdateStateMachineImpl\n+ 2 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,133:1\n62#2,2:134\n80#2,2:136\n*S KotlinDebug\n*F\n+ 1 HawkeyeFirmwareUpdateStateMachine.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeFirmwareUpdateStateMachineImpl\n*L\n118#1:134,2\n120#1:136,2\n*E\n"})
public final class i implements h {
    public static final int $stable = 8;

    @NotNull
    private final d0<g> _currentState;

    @NotNull
    private final com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case.c connectWithRetry;

    @NotNull
    private final com.disney.wdpro.analytics.o crashHelper;

    @NotNull
    private final com.disney.wdpro.hawkeye.domain.mbp.update.a getFirmwareImageUseCase;

    @NotNull
    private final com.disney.wdpro.hawkeye.headless.api.c headless;
    private lr.a.b.a mbpConfiguration;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.HawkeyeFirmwareUpdateStateMachineImpl", f = "HawkeyeFirmwareUpdateStateMachine.kt", i = {0}, l = {117}, m = "connectedWhenAvailable", n = {"mbpHub"}, s = {"L$0"}, v = 1)
    static final class a extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return i.this.j(null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.HawkeyeFirmwareUpdateStateMachineImpl", f = "HawkeyeFirmwareUpdateStateMachine.kt", i = {0, 1}, l = {ResortMessagingViewModel.EMAIL_MAX_LENGTH, 109}, m = "listenToConnection", n = {"mbpHub", "mbpHub"}, s = {"L$0", "L$0"}, v = 1)
    static final class b extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return i.this.l(null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lbu/a;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lbu/a;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.HawkeyeFirmwareUpdateStateMachineImpl$listenToConnection$2", f = "HawkeyeFirmwareUpdateStateMachine.kt", i = {}, l = {101}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super bu.a>, Object> {
        final /* synthetic */ yt.a $mbpHub;
        int label;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lbu/a;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lbu/a;"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.HawkeyeFirmwareUpdateStateMachineImpl$listenToConnection$2$1", f = "HawkeyeFirmwareUpdateStateMachine.kt", i = {}, l = {102}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super bu.a>, Object> {
            final /* synthetic */ yt.a $mbpHub;
            int label;

            /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.i$c$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lbu/a;", "it", "", "<anonymous>", "(Lbu/a;)Z"}, k = 3, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.HawkeyeFirmwareUpdateStateMachineImpl$listenToConnection$2$1$1", f = "HawkeyeFirmwareUpdateStateMachine.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class C0048a extends SuspendLambda implements Function2<bu.a, Continuation<? super Boolean>, Object> {
                /* synthetic */ Object L$0;
                int label;

                C0048a(Continuation<? super C0048a> continuation) {
                    super(2, continuation);
                }

                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(bu.a aVar, Continuation<? super Boolean> continuation) {
                    return create(aVar, continuation).invokeSuspend(Unit.INSTANCE);
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C0048a c0048a = new C0048a(continuation);
                    c0048a.L$0 = obj;
                    return c0048a;
                }

                public final Object invokeSuspend(Object obj) {
                    bu.a.b bVar = (bu.a) this.L$0;
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Boxing.boxBoolean((bVar instanceof bu.a.b) && bVar.a() == null);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(yt.a aVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.$mbpHub = aVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.$mbpHub, continuation);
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
                h0 h0VarB = this.$mbpHub.b();
                C0048a c0048a = new C0048a(null);
                this.label = 1;
                Object objC = po0.k.C(h0VarB, c0048a, this);
                return objC == coroutine_suspended ? coroutine_suspended : objC;
            }

            public final Object invoke(p0 p0Var, Continuation<? super bu.a> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(yt.a aVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.$mbpHub = aVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.$mbpHub, continuation);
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
            l0 l0VarA = g1.a();
            a aVar = new a(this.$mbpHub, null);
            this.label = 1;
            Object objG = kotlinx.coroutines.i.g(l0VarA, aVar, this);
            return objG == coroutine_suspended ? coroutine_suspended : objG;
        }

        public final Object invoke(p0 p0Var, Continuation<? super bu.a> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.HawkeyeFirmwareUpdateStateMachineImpl$start$2", f = "HawkeyeFirmwareUpdateStateMachine.kt", i = {0, 1, 1, 2, 2, 2}, l = {72, 83, 87}, m = "invokeSuspend", n = {"$this$coroutineScope", "$this$coroutineScope", "updateFile", "$this$coroutineScope", "updateFile", "updateResult"}, s = {"L$0", "L$0", "L$1", "L$0", "L$1", "L$2"}, v = 1)
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $firmwareUrl;
        final /* synthetic */ String $firmwareVersion;
        final /* synthetic */ lr.a.b.a $mbpConfiguration;
        final /* synthetic */ yt.a $mbpHub;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(lr.a.b.a aVar, String str, String str2, yt.a aVar2, Continuation<? super d> continuation) {
            super(2, continuation);
            this.$mbpConfiguration = aVar;
            this.$firmwareVersion = str;
            this.$firmwareUrl = str2;
            this.$mbpHub = aVar2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = i.this.new d(this.$mbpConfiguration, this.$firmwareVersion, this.$firmwareUrl, this.$mbpHub, continuation);
            dVar.L$0 = obj;
            return dVar;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:23:0x00a8  */
        /* JADX WARN: Code duplicated, block: B:26:0x00d2  */
        /* JADX WARN: Code duplicated, block: B:28:0x00d6  */
        /* JADX WARN: Code duplicated, block: B:31:0x00e7  */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x00cf, code lost:
        
            if (r9.l(r2, r6) == r0) goto L25;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            d dVar;
            byte[] bArr;
            Result.Failure failureA;
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                i.this.mbpConfiguration = this.$mbpConfiguration;
                i.this._currentState.h(g.IMAGE_DOWNLOAD);
                com.disney.wdpro.hawkeye.domain.mbp.update.a aVar = i.this.getFirmwareImageUseCase;
                String str = this.$firmwareVersion;
                String str2 = this.$firmwareUrl;
                this.L$0 = p0Var;
                this.label = 1;
                obj = aVar.a(str, str2, this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else if (i == 2) {
                bArr = (byte[]) this.L$1;
                ResultKt.throwOnFailure(obj);
                dVar = this;
                failureA = ct.a.a((ju.a) obj);
                if (failureA instanceof Result.Success) {
                    i.this._currentState.h(g.APPLYING);
                    i iVar = i.this;
                    yt.a aVar2 = dVar.$mbpHub;
                    dVar.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                    dVar.L$1 = SpillingKt.nullOutSpilledVariable(bArr);
                    dVar.L$2 = SpillingKt.nullOutSpilledVariable(failureA);
                    dVar.label = 3;
                } else {
                    if (failureA instanceof Result.Failure) {
                        throw new NoWhenBranchMatchedException();
                    }
                    Result.Failure failure = failureA;
                    failure.getException().getMessage();
                    i.this.k(failure);
                }
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            Result.Success success = (Result) obj;
            if (!(success instanceof Result.Success)) {
                if (!(success instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                Result.Failure failure2 = (Result.Failure) success;
                failure2.getException().toString();
                i.this.crashHelper.recordHandledException(failure2.getException());
                i.this._currentState.setValue(g.DOWNLOAD_FAILURE);
                return Unit.INSTANCE;
            }
            byte[] bArr2 = (byte[]) success.getData();
            i.this._currentState.h(g.UPLOADING);
            com.disney.wdpro.hawkeye.headless.api.c cVar = i.this.headless;
            yt.a aVar3 = this.$mbpHub;
            String str3 = this.$firmwareVersion;
            this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
            this.L$1 = SpillingKt.nullOutSpilledVariable(bArr2);
            this.label = 2;
            dVar = this;
            obj = cVar.l(aVar3, p0Var, str3, bArr2, dVar);
            if (obj != coroutine_suspended) {
                bArr = bArr2;
                failureA = ct.a.a((ju.a) obj);
                if (failureA instanceof Result.Success) {
                    i.this._currentState.h(g.APPLYING);
                    i iVar2 = i.this;
                    yt.a aVar4 = dVar.$mbpHub;
                    dVar.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                    dVar.L$1 = SpillingKt.nullOutSpilledVariable(bArr);
                    dVar.L$2 = SpillingKt.nullOutSpilledVariable(failureA);
                    dVar.label = 3;
                } else {
                    if (failureA instanceof Result.Failure) {
                        throw new NoWhenBranchMatchedException();
                    }
                    Result.Failure failure3 = failureA;
                    failure3.getException().getMessage();
                    i.this.k(failure3);
                }
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public i(@NotNull com.disney.wdpro.analytics.o oVar, @NotNull com.disney.wdpro.hawkeye.headless.api.c cVar, @NotNull com.disney.wdpro.hawkeye.domain.mbp.update.a aVar, @NotNull com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case.c cVar2) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(cVar, "headless");
        Intrinsics.checkNotNullParameter(aVar, "getFirmwareImageUseCase");
        Intrinsics.checkNotNullParameter(cVar2, "connectWithRetry");
        this.crashHelper = oVar;
        this.headless = cVar;
        this.getFirmwareImageUseCase = aVar;
        this.connectWithRetry = cVar2;
        this._currentState = s0.a(g.NOT_STARTED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(yt.a aVar, Continuation<? super Unit> continuation) {
        a aVar2;
        if (continuation instanceof a) {
            aVar2 = (a) continuation;
            int i = aVar2.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar2.label = i - Integer.MIN_VALUE;
            } else {
                aVar2 = new a(continuation);
            }
        } else {
            aVar2 = new a(continuation);
        }
        Object objA = aVar2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar2.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            this._currentState.h(g.RECONNECTING);
            com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case.c cVar = this.connectWithRetry;
            lr.a.b.a aVar3 = this.mbpConfiguration;
            if (aVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mbpConfiguration");
                aVar3 = null;
            }
            int iD = aVar3.d();
            aVar2.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
            aVar2.label = 1;
            objA = cVar.a(aVar, iD, aVar2);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
        }
        Result.Success success = (Result) objA;
        if (success instanceof Result.Success) {
            this._currentState.h(g.SUCCESS);
        }
        if (success instanceof Result.Failure) {
            this.crashHelper.recordHandledException(((Result.Failure) success).getException());
            this._currentState.h(g.FAILURE);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k(Result.Failure failure) {
        this.crashHelper.recordHandledException(failure.getException());
        this._currentState.h(g.FAILURE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0063, code lost:
    
        if (j(r7, r0) == r1) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(yt.a aVar, Continuation<? super Unit> continuation) {
        b bVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i = bVar.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                bVar.label = i - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object obj = bVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = bVar.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                c cVar = new c(aVar, null);
                bVar.L$0 = aVar;
                bVar.label = 1;
                if (m3.c(40000L, cVar, bVar) == coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 == 1) {
                aVar = (yt.a) bVar.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            bVar.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
            bVar.label = 2;
        } catch (Exception unused) {
            this._currentState.h(g.FAILURE);
        }
    }

    @Override // com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.h
    @Nullable
    public Object a(@NotNull yt.a aVar, @NotNull String str, @NotNull String str2, @NotNull lr.a.b.a aVar2, @NotNull Continuation<? super Unit> continuation) {
        Object objG = q0.g(new d(aVar2, str, str2, aVar, null), continuation);
        return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.h
    @NotNull
    public StateFlow<g> getCurrentState() {
        return this._currentState;
    }
}
