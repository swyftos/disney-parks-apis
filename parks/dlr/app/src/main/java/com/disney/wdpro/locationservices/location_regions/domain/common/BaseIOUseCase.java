package com.disney.wdpro.locationservices.location_regions.domain.common;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u0000*\u0004\b\u0001\u0010\u00022\u00020\u0003B\u0011\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J(\u0010\f\u001a\u0012\u0012\u0004\u0012\u00028\u0001\u0012\b\u0012\u00060\nj\u0002`\u000b0\t2\u0006\u0010\b\u001a\u00028\u0000H\u0096B¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000e\u001a\u00028\u00012\u0006\u0010\b\u001a\u00028\u0000H¤@¢\u0006\u0004\b\u000e\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/domain/common/BaseIOUseCase;", "P", "R", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lkotlinx/coroutines/l0;", "dispatcher", "<init>", "(Lkotlinx/coroutines/l0;)V", "parameters", "Lcom/disney/wdpro/locationservices/location_regions/domain/common/Result;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "invoke", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "execute", "Lkotlinx/coroutines/l0;", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class BaseIOUseCase<P, R> {

    @NotNull
    private final l0 dispatcher;

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_regions.domain.common.BaseIOUseCase$invoke$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_regions.domain.common.BaseIOUseCase", f = "BaseIOUseCase.kt", i = {0, 0}, l = {20}, m = "invoke$suspendImpl", n = {"$this", "parameters"}, s = {"L$0", "L$1"}, v = 1)
    static final class AnonymousClass1<P, R> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ BaseIOUseCase<P, R> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(BaseIOUseCase<? super P, R> baseIOUseCase, Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
            this.this$0 = baseIOUseCase;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BaseIOUseCase.invoke$suspendImpl(this.this$0, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_regions.domain.common.BaseIOUseCase$invoke$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"R", "Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/locationservices/location_regions/domain/common/Result$Success;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/locationservices/location_regions/domain/common/Result$Success;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_regions.domain.common.BaseIOUseCase$invoke$2", f = "BaseIOUseCase.kt", i = {}, l = {21}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Result.Success<? extends R>>, Object> {
        final /* synthetic */ P $parameters;
        int label;
        final /* synthetic */ BaseIOUseCase<P, R> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(BaseIOUseCase<? super P, R> baseIOUseCase, P p, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = baseIOUseCase;
            this.$parameters = p;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, this.$parameters, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                kotlin.ResultKt.throwOnFailure(obj);
                BaseIOUseCase<P, R> baseIOUseCase = this.this$0;
                P p = this.$parameters;
                this.label = 1;
                obj = baseIOUseCase.execute(p, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.ResultKt.throwOnFailure(obj);
            }
            return new Result.Success(obj);
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result.Success<? extends R>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BaseIOUseCase() {
        l0 l0Var = null;
        this(l0Var, 1, l0Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    static /* synthetic */ <P, R> Object invoke$suspendImpl(BaseIOUseCase<? super P, R> baseIOUseCase, P p, Continuation<? super Result<? extends R, ? extends Exception>> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(baseIOUseCase, continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(baseIOUseCase, continuation);
        }
        Object objG = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                kotlin.ResultKt.throwOnFailure(objG);
                l0 l0Var = ((BaseIOUseCase) baseIOUseCase).dispatcher;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(baseIOUseCase, p, null);
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(baseIOUseCase);
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(p);
                anonymousClass1.label = 1;
                objG = i.g(l0Var, anonymousClass2, anonymousClass1);
                if (objG == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.ResultKt.throwOnFailure(objG);
            }
            return (Result) objG;
        } catch (Exception e) {
            return new Result.Error(e);
        }
    }

    @Nullable
    protected abstract Object execute(P p, @NotNull Continuation<? super R> continuation) throws RuntimeException;

    @Nullable
    public Object invoke(P p, @NotNull Continuation<? super Result<? extends R, ? extends Exception>> continuation) {
        return invoke$suspendImpl(this, p, continuation);
    }

    public BaseIOUseCase(@NotNull l0 l0Var) {
        Intrinsics.checkNotNullParameter(l0Var, "dispatcher");
        this.dispatcher = l0Var;
    }

    public /* synthetic */ BaseIOUseCase(l0 l0Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? g1.b() : l0Var);
    }
}
