package com.disney.wdpro.opp.dine.mvvm.wasabi.domain.backoff;

import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.wasabi.analytics.WasabiAnalyticsHelper;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.model.FoodPodPickupMaterialResult;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.model.PickupMaterialError;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.model.RemoteAutoVendedSettings;
import com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.WasabiFoodPodDebugLog;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlinx.coroutines.z0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 !2\u00020\u0001:\u0001!B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012$\b\u0002\u0010\u0006\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u000fJB\u0010\u001a\u001a\u00020\u001b2\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00130\u001c2\u001c\u0010\u001d\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001cH\u0086@¢\u0006\u0002\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010\u0006\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\""}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/backoff/AdaptiveBackoffExecutor;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "settings", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/model/RemoteAutoVendedSettings;", "random", "Lkotlin/random/Random;", "delayMs", "Lkotlin/Function2;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lkotlin/coroutines/Continuation;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/model/RemoteAutoVendedSettings;Lkotlin/random/Random;Lkotlin/jvm/functions/Function2;)V", "Lkotlin/jvm/functions/Function2;", "maxRetries", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getMaxRetries", "()I", "policyForError", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/backoff/PickupMaterialBackoffPolicy;", "error", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/model/PickupMaterialError;", "delaySecondsForPolicy", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "policy", "exponentialAttempt", "execute", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/model/FoodPodPickupMaterialResult;", "Lkotlin/Function1;", "operation", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "computeExponentialDelaySeconds", "attempt", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AdaptiveBackoffExecutor {
    private static final long MILLIS_PER_SECOND = 1000;

    @NotNull
    private final Function2<Long, Continuation<? super Unit>, Object> delayMs;

    @NotNull
    private final Random random;

    @NotNull
    private final RemoteAutoVendedSettings settings;
    public static final int $stable = 8;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.wasabi.domain.backoff.AdaptiveBackoffExecutor$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "it", FetchHomeLocationsUseCaseImpl.EMPTY_STRING}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.wasabi.domain.backoff.AdaptiveBackoffExecutor$1", f = "AdaptiveBackoffExecutor.kt", i = {0}, l = {27}, m = "invokeSuspend", n = {"it"}, s = {"J$0"}, v = 1)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<Long, Continuation<? super Unit>, Object> {
        /* synthetic */ long J$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
            anonymousClass1.J$0 = ((Number) obj).longValue();
            return anonymousClass1;
        }

        public final Object invoke(long j, Continuation<? super Unit> continuation) {
            return create(Long.valueOf(j), continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            long j = this.J$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.J$0 = j;
                this.label = 1;
                if (z0.b(j, this) == coroutine_suspended) {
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

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke(((Number) obj).longValue(), (Continuation<? super Unit>) obj2);
        }
    }

    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PickupMaterialBackoffPolicy.values().length];
            try {
                iArr[PickupMaterialBackoffPolicy.LINEAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PickupMaterialBackoffPolicy.EXPONENTIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PickupMaterialBackoffPolicy.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.wasabi.domain.backoff.AdaptiveBackoffExecutor$execute$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.wasabi.domain.backoff.AdaptiveBackoffExecutor", f = "AdaptiveBackoffExecutor.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {50, 74}, m = "execute", n = {"policyForError", "operation", "retriesUsed", "exponentialAttempt", "policyForError", "operation", WasabiAnalyticsHelper.KEY_RESULT, "policy", "retriesUsed", "exponentialAttempt", "delaySeconds"}, s = {"L$0", "L$1", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "D$0"}, v = 1)
    static final class C00711 extends ContinuationImpl {
        double D$0;
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C00711(Continuation<? super C00711> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AdaptiveBackoffExecutor.this.execute(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.wasabi.domain.backoff.AdaptiveBackoffExecutor$execute$2, reason: invalid class name */
    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<PickupMaterialError, PickupMaterialBackoffPolicy> {
        AnonymousClass2(Object obj) {
            super(1, obj, PickupMaterialBackoffPolicies.class, "forError", "forError(Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/model/PickupMaterialError;)Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/backoff/PickupMaterialBackoffPolicy;", 0);
        }

        public final PickupMaterialBackoffPolicy invoke(PickupMaterialError pickupMaterialError) {
            Intrinsics.checkNotNullParameter(pickupMaterialError, "p0");
            return ((PickupMaterialBackoffPolicies) ((CallableReference) this).receiver).forError(pickupMaterialError);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AdaptiveBackoffExecutor(@NotNull RemoteAutoVendedSettings remoteAutoVendedSettings, @NotNull Random random, @NotNull Function2<? super Long, ? super Continuation<? super Unit>, ? extends Object> function2) {
        Intrinsics.checkNotNullParameter(remoteAutoVendedSettings, "settings");
        Intrinsics.checkNotNullParameter(random, "random");
        Intrinsics.checkNotNullParameter(function2, "delayMs");
        this.settings = remoteAutoVendedSettings;
        this.random = random;
        this.delayMs = function2;
    }

    private final double computeExponentialDelaySeconds(int attempt) {
        double dMin = Math.min(this.settings.getExponentialBaseDelaySeconds() * Math.pow(this.settings.getExponentialMultiplier(), attempt), this.settings.getExponentialMaxDelaySeconds());
        return this.settings.getExponentialJitter() <= 0.0d ? dMin : dMin * ((((this.random.nextDouble() * 2.0d) - 1.0d) * this.settings.getExponentialJitter()) + 1.0d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object execute$default(AdaptiveBackoffExecutor adaptiveBackoffExecutor, Function1 function1, Function1 function2, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            function1 = new AnonymousClass2(PickupMaterialBackoffPolicies.INSTANCE);
        }
        return adaptiveBackoffExecutor.execute(function1, function2, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final double delaySecondsForPolicy(@NotNull PickupMaterialBackoffPolicy policy, int exponentialAttempt) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(policy, "policy");
        int i = WhenMappings.$EnumSwitchMapping$0[policy.ordinal()];
        if (i == 1) {
            return this.settings.getLinearDelaySeconds();
        }
        if (i == 2) {
            return computeExponentialDelaySeconds(exponentialAttempt);
        }
        if (i == 3) {
            return 0.0d;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:21:0x0084  */
    /* JADX WARN: Code duplicated, block: B:24:0x0096  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0132, code lost:
    
        if (r10.invoke(r12, r2) == r3) goto L46;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x0132 -> B:13:0x0043). Please report as a decompilation issue!!! */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object execute(@NotNull Function1<? super PickupMaterialError, ? extends PickupMaterialBackoffPolicy> function1, @NotNull Function1<? super Continuation<? super FoodPodPickupMaterialResult>, ? extends Object> function2, @NotNull Continuation<? super FoodPodPickupMaterialResult> continuation) throws NoWhenBranchMatchedException {
        C00711 c00711;
        int i;
        int i2;
        C00711 c00712;
        Function1<? super PickupMaterialError, ? extends PickupMaterialBackoffPolicy> function3;
        Function1<? super Continuation<? super FoodPodPickupMaterialResult>, ? extends Object> function4;
        Function1<? super PickupMaterialError, ? extends PickupMaterialBackoffPolicy> function5;
        Function1<? super Continuation<? super FoodPodPickupMaterialResult>, ? extends Object> function6;
        int i3;
        int i4;
        FoodPodPickupMaterialResult foodPodPickupMaterialResult;
        double linearDelaySeconds;
        int i5;
        Object objInvoke;
        if (continuation instanceof C00711) {
            c00711 = (C00711) continuation;
            int i6 = c00711.label;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                c00711.label = i6 - Integer.MIN_VALUE;
            } else {
                c00711 = new C00711(continuation);
            }
        } else {
            c00711 = new C00711(continuation);
        }
        Object obj = c00711.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = c00711.label;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj);
            i = 0;
            i2 = 0;
            c00712 = c00711;
            function3 = function1;
            function4 = function2;
            c00712.L$0 = function3;
            c00712.L$1 = function4;
            c00712.L$2 = null;
            c00712.L$3 = null;
            c00712.I$0 = i2;
            c00712.I$1 = i;
            c00712.label = 1;
            objInvoke = function4.invoke(c00712);
            if (objInvoke != coroutine_suspended) {
                function5 = function3;
                obj = objInvoke;
                int i8 = i2;
                function6 = function4;
                c00711 = c00712;
                i4 = i;
                i3 = i8;
                foodPodPickupMaterialResult = (FoodPodPickupMaterialResult) obj;
                if (foodPodPickupMaterialResult instanceof FoodPodPickupMaterialResult.Success) {
                }
                return foodPodPickupMaterialResult;
            }
            return coroutine_suspended;
        }
        if (i7 == 1) {
            i4 = c00711.I$1;
            i3 = c00711.I$0;
            function6 = (Function1) c00711.L$1;
            function5 = (Function1) c00711.L$0;
            ResultKt.throwOnFailure(obj);
            foodPodPickupMaterialResult = (FoodPodPickupMaterialResult) obj;
            if (!(foodPodPickupMaterialResult instanceof FoodPodPickupMaterialResult.Success) || (foodPodPickupMaterialResult instanceof FoodPodPickupMaterialResult.TransportFailure)) {
                return foodPodPickupMaterialResult;
            }
            if (!(foodPodPickupMaterialResult instanceof FoodPodPickupMaterialResult.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            FoodPodPickupMaterialResult.Failure failure = (FoodPodPickupMaterialResult.Failure) foodPodPickupMaterialResult;
            PickupMaterialBackoffPolicy pickupMaterialBackoffPolicy = (PickupMaterialBackoffPolicy) function5.invoke(failure.getError());
            if (pickupMaterialBackoffPolicy == PickupMaterialBackoffPolicy.NONE || i3 >= this.settings.getMaxRetries()) {
                WasabiFoodPodDebugLog.event("backoff.returnFailure", "error=" + failure.getError() + " retriesUsed=" + i3 + " policy=" + pickupMaterialBackoffPolicy);
                return foodPodPickupMaterialResult;
            }
            int i9 = WhenMappings.$EnumSwitchMapping$0[pickupMaterialBackoffPolicy.ordinal()];
            if (i9 == 1) {
                linearDelaySeconds = this.settings.getLinearDelaySeconds();
            } else {
                if (i9 != 2) {
                    if (i9 == 3) {
                        return foodPodPickupMaterialResult;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                linearDelaySeconds = computeExponentialDelaySeconds(i4);
                i4++;
            }
            i5 = i3 + 1;
            WasabiFoodPodDebugLog.event("backoff.retry", "error=" + failure.getError() + " retry=" + i5 + " delaySec=" + linearDelaySeconds);
            Function2<Long, Continuation<? super Unit>, Object> function7 = this.delayMs;
            Long lBoxLong = Boxing.boxLong((long) (((double) MILLIS_PER_SECOND) * linearDelaySeconds));
            c00711.L$0 = function5;
            c00711.L$1 = function6;
            c00711.L$2 = SpillingKt.nullOutSpilledVariable(foodPodPickupMaterialResult);
            c00711.L$3 = SpillingKt.nullOutSpilledVariable(pickupMaterialBackoffPolicy);
            c00711.I$0 = i5;
            c00711.I$1 = i4;
            c00711.D$0 = linearDelaySeconds;
            c00711.label = 2;
        } else {
            if (i7 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i4 = c00711.I$1;
            i5 = c00711.I$0;
            function6 = (Function1) c00711.L$1;
            function5 = (Function1) c00711.L$0;
            ResultKt.throwOnFailure(obj);
        }
        int i10 = i4;
        c00712 = c00711;
        function4 = function6;
        i2 = i5;
        i = i10;
        function3 = function5;
        c00712.L$0 = function3;
        c00712.L$1 = function4;
        c00712.L$2 = null;
        c00712.L$3 = null;
        c00712.I$0 = i2;
        c00712.I$1 = i;
        c00712.label = 1;
        objInvoke = function4.invoke(c00712);
        if (objInvoke != coroutine_suspended) {
            function5 = function3;
            obj = objInvoke;
            int i11 = i2;
            function6 = function4;
            c00711 = c00712;
            i4 = i;
            i3 = i11;
            foodPodPickupMaterialResult = (FoodPodPickupMaterialResult) obj;
            if (foodPodPickupMaterialResult instanceof FoodPodPickupMaterialResult.Success) {
            }
            return foodPodPickupMaterialResult;
        }
        return coroutine_suspended;
    }

    public final int getMaxRetries() {
        return this.settings.getMaxRetries();
    }

    @NotNull
    public final PickupMaterialBackoffPolicy policyForError(@NotNull PickupMaterialError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        return PickupMaterialBackoffPolicies.INSTANCE.forError(error);
    }

    public /* synthetic */ AdaptiveBackoffExecutor(RemoteAutoVendedSettings remoteAutoVendedSettings, Random random, Function2 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(remoteAutoVendedSettings, (i & 2) != 0 ? Random.Default : random, (i & 4) != 0 ? new AnonymousClass1(null) : function2);
    }
}
