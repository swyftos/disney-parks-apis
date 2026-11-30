package com.disney.wdpro.hawkeye.domain.guest.repository;

import com.disney.wdpro.hawkeye.domain.HawkeyeAssignableGuests;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.coroutines.MADispatchers;
import com.disney.wdpro.ma.support.authentication.LoginExtensionsKt;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.m3;
import kotlinx.coroutines.n;
import kotlinx.coroutines.p;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u001b2\u00020\u0001:\u0001\u0014B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0004\b\u000e\u0010\u000fJ(\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\f0\u0012j\b\u0012\u0004\u0012\u00020\f`\u00132\u0006\u0010\u0011\u001a\u00020\u0010H\u0096@¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0019R \u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/guest/repository/a;", "Lcom/disney/wdpro/hawkeye/domain/guest/repository/f;", "Lcom/squareup/otto/StickyEventBus;", "ottoBus", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "profileManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "dispatchers", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$ProfileDataEvent;", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeAssignableGuests;", "mapper", "<init>", "(Lcom/squareup/otto/StickyEventBus;Lcom/disney/wdpro/profile_ui/manager/ProfileManager;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/ma/coroutines/MADispatchers;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;)V", "", "productId", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "a", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/squareup/otto/StickyEventBus;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Companion", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a implements f {
    public static final long EXTRACT_PROFILE_DATA_TIMEOUT = 30000;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final MADispatchers dispatchers;

    @NotNull
    private final ModelMapper<ProfileManager.ProfileDataEvent, HawkeyeAssignableGuests> mapper;

    @NotNull
    private final StickyEventBus ottoBus;

    @NotNull
    private final ProfileManager profileManager;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.domain.guest.repository.HawkeyeDLRNoCacheGuestRepository", f = "HawkeyeDLRNoCacheGuestRepository.kt", i = {0}, l = {29}, m = "getAllAssignableGuests", n = {"productId"}, s = {"L$0"}, v = 1)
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
            return a.this.a(null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeAssignableGuests;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/hawkeye/domain/HawkeyeAssignableGuests;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.domain.guest.repository.HawkeyeDLRNoCacheGuestRepository$getAllAssignableGuests$response$1", f = "HawkeyeDLRNoCacheGuestRepository.kt", i = {}, l = {30}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super HawkeyeAssignableGuests>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.domain.guest.repository.a$c$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeAssignableGuests;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/hawkeye/domain/HawkeyeAssignableGuests;"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.hawkeye.domain.guest.repository.HawkeyeDLRNoCacheGuestRepository$getAllAssignableGuests$response$1$1", f = "HawkeyeDLRNoCacheGuestRepository.kt", i = {0}, l = {71}, m = "invokeSuspend", n = {"$i$f$suspendCancellableCoroutine"}, s = {"I$0"}, v = 1)
        @SourceDebugExtension({"SMAP\nHawkeyeDLRNoCacheGuestRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeDLRNoCacheGuestRepository.kt\ncom/disney/wdpro/hawkeye/domain/guest/repository/HawkeyeDLRNoCacheGuestRepository$getAllAssignableGuests$response$1$1\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,70:1\n426#2,11:71\n*S KotlinDebug\n*F\n+ 1 HawkeyeDLRNoCacheGuestRepository.kt\ncom/disney/wdpro/hawkeye/domain/guest/repository/HawkeyeDLRNoCacheGuestRepository$getAllAssignableGuests$response$1$1\n*L\n31#1:71,11\n*E\n"})
        static final class C0022a extends SuspendLambda implements Function2<p0, Continuation<? super HawkeyeAssignableGuests>, Object> {
            int I$0;
            Object L$0;
            int label;
            final /* synthetic */ a this$0;

            /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.domain.guest.repository.a$c$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            static final class C0023a implements Function1<Throwable, Unit> {
                final /* synthetic */ b $eventReceiver;
                final /* synthetic */ a this$0;

                C0023a(a aVar, b bVar) {
                    this.this$0 = aVar;
                    this.$eventReceiver = bVar;
                }

                public final void a(Throwable th) {
                    this.this$0.ottoBus.unregister(this.$eventReceiver);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    a((Throwable) obj);
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.domain.guest.repository.a$c$a$b */
            @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/hawkeye/domain/guest/repository/a$c$a$b", "", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$ProfileDataEvent;", "event", "", "a", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager$ProfileDataEvent;)V", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final class b {
                final /* synthetic */ n<HawkeyeAssignableGuests> $it;
                final /* synthetic */ a this$0;

                /* JADX WARN: Multi-variable type inference failed */
                b(n<? super HawkeyeAssignableGuests> nVar, a aVar) {
                    this.$it = nVar;
                    this.this$0 = aVar;
                }

                @Subscribe
                public final void a(ProfileManager.ProfileDataEvent event) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (event.isSuccess()) {
                        n<HawkeyeAssignableGuests> nVar = this.$it;
                        Result.Companion companion = Result.Companion;
                        nVar.resumeWith(Result.constructor-impl(this.this$0.mapper.map(event)));
                        this.this$0.ottoBus.unregister(this);
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0022a(a aVar, Continuation<? super C0022a> continuation) {
                super(2, continuation);
                this.this$0 = aVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0022a(this.this$0, continuation);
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
                a aVar = this.this$0;
                this.L$0 = aVar;
                this.I$0 = 0;
                this.label = 1;
                p pVar = new p(IntrinsicsKt.intercepted(this), 1);
                pVar.C();
                b bVar = new b(pVar, aVar);
                aVar.ottoBus.register(bVar);
                String loggedInUserSwid = LoginExtensionsKt.getLoggedInUserSwid(aVar.authenticationManager);
                if (loggedInUserSwid == null || loggedInUserSwid.length() <= 0) {
                    Boxing.boxBoolean(pVar.cancel(new IllegalStateException("Not authenticated or swid is null")));
                } else {
                    aVar.profileManager.fetchProfile(loggedInUserSwid);
                }
                pVar.v(new C0023a(aVar, bVar));
                Object objU = pVar.u();
                if (objU == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(this);
                }
                return objU == coroutine_suspended ? coroutine_suspended : objU;
            }

            public final Object invoke(p0 p0Var, Continuation<? super HawkeyeAssignableGuests> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new c(continuation);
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
            C0022a c0022a = new C0022a(a.this, null);
            this.label = 1;
            Object objE = m3.e(a.EXTRACT_PROFILE_DATA_TIMEOUT, c0022a, this);
            return objE == coroutine_suspended ? coroutine_suspended : objE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super HawkeyeAssignableGuests> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public a(@NotNull StickyEventBus stickyEventBus, @NotNull ProfileManager profileManager, @NotNull AuthenticationManager authenticationManager, @NotNull MADispatchers mADispatchers, @NotNull ModelMapper<ProfileManager.ProfileDataEvent, HawkeyeAssignableGuests> modelMapper) {
        Intrinsics.checkNotNullParameter(stickyEventBus, "ottoBus");
        Intrinsics.checkNotNullParameter(profileManager, "profileManager");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(mADispatchers, "dispatchers");
        Intrinsics.checkNotNullParameter(modelMapper, "mapper");
        this.ottoBus = stickyEventBus;
        this.profileManager = profileManager;
        this.authenticationManager = authenticationManager;
        this.dispatchers = mADispatchers;
        this.mapper = modelMapper;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.hawkeye.domain.guest.repository.f
    @Nullable
    public Object a(@NotNull String str, @NotNull Continuation<? super com.disney.wdpro.ma.support.core.result.Result<HawkeyeAssignableGuests>> continuation) {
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
        Object objG = bVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = bVar.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objG);
                l0 mainDispatcher = this.dispatchers.getMainDispatcher();
                c cVar = new c(null);
                bVar.L$0 = SpillingKt.nullOutSpilledVariable(str);
                bVar.label = 1;
                objG = kotlinx.coroutines.i.g(mainDispatcher, cVar, bVar);
                if (objG == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objG);
            }
            HawkeyeAssignableGuests hawkeyeAssignableGuests = (HawkeyeAssignableGuests) objG;
            return hawkeyeAssignableGuests != null ? new com.disney.wdpro.ma.support.core.result.Result.Success(hawkeyeAssignableGuests) : new com.disney.wdpro.ma.support.core.result.Result.Failure(new l());
        } catch (Exception e) {
            return new com.disney.wdpro.ma.support.core.result.Result.Failure(e);
        }
    }
}
