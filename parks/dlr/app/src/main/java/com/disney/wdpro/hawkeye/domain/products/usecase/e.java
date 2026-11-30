package com.disney.wdpro.hawkeye.domain.products.usecase;

import com.disney.wdpro.hawkeye.domain.products.model.HawkeyeProduct;
import com.disney.wdpro.ma.coroutines.MADispatchers;
import com.disney.wdpro.ma.support.core.result.Result;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ(\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e2\u0006\u0010\u000b\u001a\u00020\nH\u0096B¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/products/usecase/e;", "Lcom/disney/wdpro/hawkeye/domain/products/usecase/d;", "Lcom/disney/wdpro/hawkeye/domain/products/repository/e;", "repository", "Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "dispatchers", "Los/e;", "reporter", "<init>", "(Lcom/disney/wdpro/hawkeye/domain/products/repository/e;Lcom/disney/wdpro/ma/coroutines/MADispatchers;Los/e;)V", "Lcom/disney/wdpro/hawkeye/domain/products/usecase/c;", "input", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/hawkeye/domain/products/model/HawkeyeProduct;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "a", "(Lcom/disney/wdpro/hawkeye/domain/products/usecase/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/hawkeye/domain/products/repository/e;", "Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "Los/e;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class e implements d {

    @NotNull
    private final MADispatchers dispatchers;

    @NotNull
    private final os.e reporter;

    @NotNull
    private final com.disney.wdpro.hawkeye.domain.products.repository.e repository;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/hawkeye/domain/products/model/HawkeyeProduct;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.domain.products.usecase.HawkeyeUpdateProductUseCaseImpl$invoke$2", f = "HawkeyeUpdateProductUseCase.kt", i = {0, 0, 0, 0}, l = {ut.a.MULC_PAGE_COUNT_ALT}, m = "invokeSuspend", n = {"guestId", "xbandId", "vid", "action"}, s = {"L$0", "L$1", "L$2", "L$3"}, v = 1)
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends HawkeyeProduct>>, Object> {
        final /* synthetic */ HawkeyeUpdateProductStateUseCaseRequestData $input;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        final /* synthetic */ e this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(HawkeyeUpdateProductStateUseCaseRequestData hawkeyeUpdateProductStateUseCaseRequestData, e eVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$input = hawkeyeUpdateProductStateUseCaseRequestData;
            this.this$0 = eVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$input, this.this$0, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            String guestId;
            String vid;
            is.a aVar;
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                guestId = this.$input.getGuestId();
                String xbandId = this.$input.getXbandId();
                vid = this.$input.getVid();
                if (vid == null) {
                    vid = StringUtils.EMPTY;
                }
                is.a action = this.$input.getAction();
                this.this$0.reporter.a(guestId, xbandId, vid, action.name());
                com.disney.wdpro.hawkeye.domain.products.repository.e eVar = this.this$0.repository;
                this.L$0 = guestId;
                this.L$1 = xbandId;
                this.L$2 = vid;
                this.L$3 = action;
                this.label = 1;
                Object objA = eVar.a(xbandId, action, this);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
                aVar = action;
                str = xbandId;
                obj = objA;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar = (is.a) this.L$3;
                vid = (String) this.L$2;
                String str2 = (String) this.L$1;
                guestId = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
                str = str2;
            }
            String str3 = vid;
            e eVar2 = this.this$0;
            Result.Failure failure = (Result) obj;
            if (failure instanceof Result.Success) {
                eVar2.reporter.f(guestId, str, str3, aVar.name());
                return obj;
            }
            if (!(failure instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            os.e eVar3 = eVar2.reporter;
            String strName = aVar.name();
            String message = failure.getException().getMessage();
            eVar3.h(guestId, str, str3, strName, message == null ? StringUtils.EMPTY : message);
            return obj;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<HawkeyeProduct>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public e(@NotNull com.disney.wdpro.hawkeye.domain.products.repository.e eVar, @NotNull MADispatchers mADispatchers, @NotNull os.e eVar2) {
        Intrinsics.checkNotNullParameter(eVar, "repository");
        Intrinsics.checkNotNullParameter(mADispatchers, "dispatchers");
        Intrinsics.checkNotNullParameter(eVar2, "reporter");
        this.repository = eVar;
        this.dispatchers = mADispatchers;
        this.reporter = eVar2;
    }

    @Override // com.disney.wdpro.hawkeye.domain.products.usecase.d
    @Nullable
    public Object a(@NotNull HawkeyeUpdateProductStateUseCaseRequestData hawkeyeUpdateProductStateUseCaseRequestData, @NotNull Continuation<? super Result<HawkeyeProduct>> continuation) {
        return i.g(this.dispatchers.getIoDispatcher(), new a(hawkeyeUpdateProductStateUseCaseRequestData, this, null), continuation);
    }
}
