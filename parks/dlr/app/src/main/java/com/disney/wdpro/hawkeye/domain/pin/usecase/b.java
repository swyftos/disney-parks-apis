package com.disney.wdpro.hawkeye.domain.pin.usecase;

import bs.d;
import com.disney.wdpro.ma.coroutines.MADispatchers;
import com.disney.wdpro.ma.support.core.result.Result;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ8\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u000f0\u000ej\b\u0012\u0004\u0012\u00020\u000f`\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0096B¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/pin/usecase/b;", "Lcom/disney/wdpro/hawkeye/domain/pin/usecase/a;", "Lls/a;", "repository", "Lks/a;", "validator", "Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "maDispatchers", "<init>", "(Lls/a;Lks/a;Lcom/disney/wdpro/ma/coroutines/MADispatchers;)V", StringUtils.EMPTY, "guestId", "newPin", "newPinConfirmation", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lbs/d;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lls/a;", "Lks/a;", "Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b implements com.disney.wdpro.hawkeye.domain.pin.usecase.a {

    @NotNull
    private final MADispatchers maDispatchers;

    @NotNull
    private final ls.a repository;

    @NotNull
    private final ks.a validator;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lbs/d;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.domain.pin.usecase.HawkeyeSaveNewPinUseCaseImpl$invoke$2", f = "HawkeyeSaveNewPinUseCase.kt", i = {0}, l = {46}, m = "invokeSuspend", n = {"result"}, s = {"L$0"}, v = 1)
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends d>>, Object> {
        final /* synthetic */ String $guestId;
        final /* synthetic */ String $newPin;
        Object L$0;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.domain.pin.usecase.b$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class C0026a {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ks.a.EnumC0094a.values().length];
                try {
                    iArr[ks.a.EnumC0094a.PASS.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ks.a.EnumC0094a.FAIL.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, String str2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$newPin = str;
            this.$guestId = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b.this.new a(this.$newPin, this.$guestId, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Result.Success successA = b.this.validator.a(this.$newPin);
                if (!(successA instanceof Result.Success)) {
                    if (successA instanceof Result.Failure) {
                        return successA;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                int i2 = C0026a.$EnumSwitchMapping$0[((ks.a.EnumC0094a) successA.getData()).ordinal()];
                if (i2 != 1) {
                    if (i2 == 2) {
                        return new Result.Success(d.VALIDATION_FAILED);
                    }
                    throw new NoWhenBranchMatchedException();
                }
                ls.a aVar = b.this.repository;
                String str = this.$guestId;
                String str2 = this.$newPin;
                this.L$0 = SpillingKt.nullOutSpilledVariable(successA);
                this.label = 1;
                obj = aVar.a(str, str2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Result result = (Result) obj;
            if (result instanceof Result.Success) {
                return new Result.Success(d.SUCCESS);
            }
            if (result instanceof Result.Failure) {
                return result;
            }
            throw new NoWhenBranchMatchedException();
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<? extends d>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public b(@NotNull ls.a aVar, @NotNull ks.a aVar2, @NotNull MADispatchers mADispatchers) {
        Intrinsics.checkNotNullParameter(aVar, "repository");
        Intrinsics.checkNotNullParameter(aVar2, "validator");
        Intrinsics.checkNotNullParameter(mADispatchers, "maDispatchers");
        this.repository = aVar;
        this.validator = aVar2;
        this.maDispatchers = mADispatchers;
    }

    @Override // com.disney.wdpro.hawkeye.domain.pin.usecase.a
    @Nullable
    public Object a(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull Continuation<? super Result<? extends d>> continuation) {
        return !Intrinsics.areEqual(str2, str3) ? new Result.Success(d.PIN_MISMATCH) : i.g(this.maDispatchers.getIoDispatcher(), new a(str2, str, null), continuation);
    }
}
