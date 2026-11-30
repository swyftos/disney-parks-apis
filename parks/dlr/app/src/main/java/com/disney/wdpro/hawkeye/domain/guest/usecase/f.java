package com.disney.wdpro.hawkeye.domain.guest.usecase;

import com.disney.wdpro.hawkeye.domain.guest.model.HawkeyeAssignableGuestsInfo;
import com.disney.wdpro.ma.coroutines.MADispatchers;
import com.disney.wdpro.ma.support.core.result.Result;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J2\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\nH\u0096B¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/guest/usecase/f;", "Lcom/disney/wdpro/hawkeye/domain/guest/usecase/e;", "Lcom/disney/wdpro/hawkeye/domain/guest/repository/b;", "repository", "Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "maDispatchers", "<init>", "(Lcom/disney/wdpro/hawkeye/domain/guest/repository/b;Lcom/disney/wdpro/ma/coroutines/MADispatchers;)V", "Lcom/disney/wdpro/hawkeye/domain/guest/usecase/e$a;", "productImageSearch", StringUtils.EMPTY, "forceUpdate", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "a", "(Lcom/disney/wdpro/hawkeye/domain/guest/usecase/e$a;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/hawkeye/domain/guest/repository/b;", "Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class f implements e {

    @NotNull
    private final MADispatchers maDispatchers;

    @NotNull
    private final com.disney.wdpro.hawkeye.domain.guest.repository.b repository;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.domain.guest.usecase.HawkeyeGetAssignableGuestsUseCaseImpl$invoke$2", f = "HawkeyeGetAssignableGuestsUseCaseImpl.kt", i = {}, l = {31}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends HawkeyeAssignableGuestsInfo>>, Object> {
        final /* synthetic */ boolean $forceUpdate;
        final /* synthetic */ e.ProductImageSearchParams $productImageSearch;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(e.ProductImageSearchParams productImageSearchParams, boolean z, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$productImageSearch = productImageSearchParams;
            this.$forceUpdate = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return f.this.new a(this.$productImageSearch, this.$forceUpdate, continuation);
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
            com.disney.wdpro.hawkeye.domain.guest.repository.b bVar = f.this.repository;
            e.ProductImageSearchParams productImageSearchParams = this.$productImageSearch;
            String productId = productImageSearchParams != null ? productImageSearchParams.getProductId() : null;
            e.ProductImageSearchParams productImageSearchParams2 = this.$productImageSearch;
            HawkeyeAssignableGuestsInfo.b productCategory = productImageSearchParams2 != null ? productImageSearchParams2.getProductCategory() : null;
            boolean z = this.$forceUpdate;
            this.label = 1;
            Object objJ = bVar.j(productId, productCategory, z, this);
            return objJ == coroutine_suspended ? coroutine_suspended : objJ;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<HawkeyeAssignableGuestsInfo>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public f(@NotNull com.disney.wdpro.hawkeye.domain.guest.repository.b bVar, @NotNull MADispatchers mADispatchers) {
        Intrinsics.checkNotNullParameter(bVar, "repository");
        Intrinsics.checkNotNullParameter(mADispatchers, "maDispatchers");
        this.repository = bVar;
        this.maDispatchers = mADispatchers;
    }

    @Override // com.disney.wdpro.hawkeye.domain.guest.usecase.e
    @Nullable
    public Object a(@Nullable e.ProductImageSearchParams productImageSearchParams, boolean z, @NotNull Continuation<? super Result<HawkeyeAssignableGuestsInfo>> continuation) {
        return kotlinx.coroutines.i.g(this.maDispatchers.getIoDispatcher(), new a(productImageSearchParams, z, null), continuation);
    }
}
