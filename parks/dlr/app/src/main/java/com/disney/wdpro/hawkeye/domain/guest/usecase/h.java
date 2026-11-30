package com.disney.wdpro.hawkeye.domain.guest.usecase;

import com.disney.wdpro.hawkeye.domain.HawkeyeAssignableGuests;
import com.disney.wdpro.hawkeye.domain.HawkeyeGuest;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa;
import com.disney.wdpro.ma.coroutines.MADispatchers;
import com.disney.wdpro.ma.support.core.result.Result;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.p0;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nH\u0096B¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/guest/usecase/h;", "Lcom/disney/wdpro/hawkeye/domain/guest/usecase/g;", "Lcom/disney/wdpro/hawkeye/domain/guest/repository/f;", "guestRepository", "Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "maDispatchers", "<init>", "(Lcom/disney/wdpro/hawkeye/domain/guest/repository/f;Lcom/disney/wdpro/ma/coroutines/MADispatchers;)V", "Lcom/disney/wdpro/ma/support/core/result/Result;", StringUtils.EMPTY, "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "invoke", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/hawkeye/domain/guest/repository/f;", "Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class h implements g {

    @NotNull
    private final com.disney.wdpro.hawkeye.domain.guest.repository.f guestRepository;

    @NotNull
    private final MADispatchers maDispatchers;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", StringUtils.EMPTY, "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.domain.guest.usecase.HawkeyeGetGuestNameFromProfileUseCaseImpl$invoke$2", f = "HawkeyeGetGuestNameFromProfileUseCase.kt", i = {}, l = {Alexa.ErrorResponse.Type.TEMPERATURE_VALUE_OUT_OF_RANGE_VALUE}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends String>>, Object> {
        int label;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return h.this.new a(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            String name;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            String str = StringUtils.EMPTY;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                com.disney.wdpro.hawkeye.domain.guest.repository.f fVar = h.this.guestRepository;
                this.label = 1;
                obj = fVar.a(StringUtils.EMPTY, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Result.Success success = (Result) obj;
            if (!(success instanceof Result.Success)) {
                if (success instanceof Result.Failure) {
                    return success;
                }
                throw new NoWhenBranchMatchedException();
            }
            HawkeyeGuest hawkeyeGuest = (HawkeyeGuest) CollectionsKt.firstOrNull(((HawkeyeAssignableGuests) success.getData()).a());
            if (hawkeyeGuest != null && (name = hawkeyeGuest.getName()) != null) {
                str = name;
            }
            return new Result.Success(str);
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<String>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public h(@NotNull com.disney.wdpro.hawkeye.domain.guest.repository.f fVar, @NotNull MADispatchers mADispatchers) {
        Intrinsics.checkNotNullParameter(fVar, "guestRepository");
        Intrinsics.checkNotNullParameter(mADispatchers, "maDispatchers");
        this.guestRepository = fVar;
        this.maDispatchers = mADispatchers;
    }

    @Override // com.disney.wdpro.hawkeye.domain.guest.usecase.g
    @Nullable
    public Object invoke(@NotNull Continuation<? super Result<String>> continuation) {
        return kotlinx.coroutines.i.g(this.maDispatchers.getIoDispatcher(), new a(null), continuation);
    }
}
