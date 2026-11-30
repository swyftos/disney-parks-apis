package com.disney.wdpro.hawkeye.domain.guest.usecase;

import com.disney.wdpro.hawkeye.domain.guest.model.HawkeyeAssignableGuestsInfo;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.coroutines.MADispatchers;
import com.disney.wdpro.ma.support.authentication.LoginExtensionsKt;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.model.Profile;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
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
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0004\b\u000e\u0010\u000fJ \u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\f0\u0010j\b\u0012\u0004\u0012\u00020\f`\u0011H\u0096B¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0017R \u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/guest/usecase/c;", "Lcom/disney/wdpro/hawkeye/domain/guest/usecase/d;", "Lcom/squareup/otto/StickyEventBus;", "ottoBus", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "profileManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "dispatchers", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/hawkeye/domain/guest/usecase/l;", "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo$Guest;", "mapper", "<init>", "(Lcom/squareup/otto/StickyEventBus;Lcom/disney/wdpro/profile_ui/manager/ProfileManager;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/ma/coroutines/MADispatchers;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;)V", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "invoke", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/squareup/otto/StickyEventBus;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class c implements d {

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final MADispatchers dispatchers;

    @NotNull
    private final ModelMapper<HawkeyeProfileInformation, HawkeyeAssignableGuestsInfo.Guest> mapper;

    @NotNull
    private final StickyEventBus ottoBus;

    @NotNull
    private final ProfileManager profileManager;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.domain.guest.usecase.HawkeyeGetAccountUserFromProfileUseCase", f = "HawkeyeGetAccountUserUseCase.kt", i = {}, l = {41}, m = "invoke", n = {}, s = {}, v = 1)
    static final class a extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return c.this.invoke(this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo$Guest;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo$Guest;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.domain.guest.usecase.HawkeyeGetAccountUserFromProfileUseCase$invoke$response$1", f = "HawkeyeGetAccountUserUseCase.kt", i = {}, l = {hu.a.MULC_PAGE_COUNT_ALT}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super HawkeyeAssignableGuestsInfo.Guest>, Object> {
        int label;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo$Guest;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo$Guest;"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.hawkeye.domain.guest.usecase.HawkeyeGetAccountUserFromProfileUseCase$invoke$response$1$1", f = "HawkeyeGetAccountUserUseCase.kt", i = {0}, l = {79}, m = "invokeSuspend", n = {"$i$f$suspendCancellableCoroutine"}, s = {"I$0"}, v = 1)
        @SourceDebugExtension({"SMAP\nHawkeyeGetAccountUserUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeGetAccountUserUseCase.kt\ncom/disney/wdpro/hawkeye/domain/guest/usecase/HawkeyeGetAccountUserFromProfileUseCase$invoke$response$1$1\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,78:1\n426#2,11:79\n*S KotlinDebug\n*F\n+ 1 HawkeyeGetAccountUserUseCase.kt\ncom/disney/wdpro/hawkeye/domain/guest/usecase/HawkeyeGetAccountUserFromProfileUseCase$invoke$response$1$1\n*L\n43#1:79,11\n*E\n"})
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super HawkeyeAssignableGuestsInfo.Guest>, Object> {
            int I$0;
            Object L$0;
            int label;
            final /* synthetic */ c this$0;

            /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.domain.guest.usecase.c$b$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            static final class C0025a implements Function1<Throwable, Unit> {
                final /* synthetic */ C0026b $eventReceiver;
                final /* synthetic */ c this$0;

                C0025a(c cVar, C0026b c0026b) {
                    this.this$0 = cVar;
                    this.$eventReceiver = c0026b;
                }

                public final void a(Throwable th) {
                    this.this$0.ottoBus.unregister(this.$eventReceiver);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    a((Throwable) obj);
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.domain.guest.usecase.c$b$a$b, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/hawkeye/domain/guest/usecase/c$b$a$b", "", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$ProfileDataEvent;", "event", "", "a", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager$ProfileDataEvent;)V", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final class C0026b {
                final /* synthetic */ n<HawkeyeAssignableGuestsInfo.Guest> $it;
                final /* synthetic */ String $swid;
                final /* synthetic */ c this$0;

                /* JADX WARN: Multi-variable type inference failed */
                C0026b(String str, n<? super HawkeyeAssignableGuestsInfo.Guest> nVar, c cVar) {
                    this.$swid = str;
                    this.$it = nVar;
                    this.this$0 = cVar;
                }

                @Subscribe
                public final void a(ProfileManager.ProfileDataEvent event) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (event.isSuccess()) {
                        String str = this.$swid;
                        Object payload = event.getPayload();
                        Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
                        HawkeyeProfileInformation hawkeyeProfileInformation = new HawkeyeProfileInformation(str, (Profile) payload);
                        n<HawkeyeAssignableGuestsInfo.Guest> nVar = this.$it;
                        Result.Companion companion = Result.Companion;
                        nVar.resumeWith(Result.constructor-impl(this.this$0.mapper.map(hawkeyeProfileInformation)));
                        this.this$0.ottoBus.unregister(this);
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(c cVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = cVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, continuation);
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
                c cVar = this.this$0;
                this.L$0 = cVar;
                this.I$0 = 0;
                this.label = 1;
                p pVar = new p(IntrinsicsKt.intercepted(this), 1);
                pVar.C();
                String loggedInUserSwid = LoginExtensionsKt.getLoggedInUserSwid(cVar.authenticationManager);
                if (loggedInUserSwid == null || loggedInUserSwid.length() == 0) {
                    throw new IllegalStateException("Not authenticated or swid is null");
                }
                C0026b c0026b = new C0026b(loggedInUserSwid, pVar, cVar);
                cVar.ottoBus.register(c0026b);
                cVar.profileManager.fetchProfile(loggedInUserSwid);
                pVar.v(new C0025a(cVar, c0026b));
                Object objU = pVar.u();
                if (objU == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(this);
                }
                return objU == coroutine_suspended ? coroutine_suspended : objU;
            }

            public final Object invoke(p0 p0Var, Continuation<? super HawkeyeAssignableGuestsInfo.Guest> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return c.this.new b(continuation);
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
            a aVar = new a(c.this, null);
            this.label = 1;
            Object objE = m3.e(com.disney.wdpro.hawkeye.domain.guest.repository.a.EXTRACT_PROFILE_DATA_TIMEOUT, aVar, this);
            return objE == coroutine_suspended ? coroutine_suspended : objE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super HawkeyeAssignableGuestsInfo.Guest> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public c(@NotNull StickyEventBus stickyEventBus, @NotNull ProfileManager profileManager, @NotNull AuthenticationManager authenticationManager, @NotNull MADispatchers mADispatchers, @NotNull ModelMapper<HawkeyeProfileInformation, HawkeyeAssignableGuestsInfo.Guest> modelMapper) {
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
    @Override // com.disney.wdpro.hawkeye.domain.guest.usecase.d
    @Nullable
    public Object invoke(@NotNull Continuation<? super com.disney.wdpro.ma.support.core.result.Result<HawkeyeAssignableGuestsInfo.Guest>> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i = aVar.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.label = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object objG = aVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objG);
                l0 mainDispatcher = this.dispatchers.getMainDispatcher();
                b bVar = new b(null);
                aVar.label = 1;
                objG = kotlinx.coroutines.i.g(mainDispatcher, bVar, aVar);
                if (objG == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objG);
            }
            HawkeyeAssignableGuestsInfo.Guest guest = (HawkeyeAssignableGuestsInfo.Guest) objG;
            return guest != null ? new com.disney.wdpro.ma.support.core.result.Result.Success(guest) : new com.disney.wdpro.ma.support.core.result.Result.Failure(new k());
        } catch (Exception e) {
            return new com.disney.wdpro.ma.support.core.result.Result.Failure(e);
        }
    }
}
