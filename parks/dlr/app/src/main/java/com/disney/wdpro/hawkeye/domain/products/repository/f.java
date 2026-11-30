package com.disney.wdpro.hawkeye.domain.products.repository;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.hawkeye.domain.products.model.HawkeyeProduct;
import com.disney.wdpro.ma.coroutines.MADispatchers;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.core.result.Result;
import cu.UpdateProductStatePayload;
import eu.UpdateProductBody;
import fu.Product;
import javax.inject.Inject;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B5\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ0\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0012j\b\u0012\u0004\u0012\u00020\u0006`\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0096@¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0017R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0018R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/products/repository/f;", "Lcom/disney/wdpro/hawkeye/domain/products/repository/e;", "Lxt/a;", "apiClient", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lfu/x;", "Lcom/disney/wdpro/hawkeye/domain/products/model/HawkeyeProduct;", "mapper", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "dispatchers", "<init>", "(Lxt/a;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/coroutines/MADispatchers;)V", StringUtils.EMPTY, "xbandId", "Lis/a;", "action", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "a", "(Ljava/lang/String;Lis/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lxt/a;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class f implements e {

    @NotNull
    private final xt.a apiClient;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final MADispatchers dispatchers;

    @NotNull
    private final ModelMapper<Product, HawkeyeProduct> mapper;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/hawkeye/domain/products/model/HawkeyeProduct;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.domain.products.repository.HawkeyeUpdateProductRepositoryImpl$updateState$2", f = "HawkeyeUpdateProductRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nHawkeyeUpdateProductRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeUpdateProductRepository.kt\ncom/disney/wdpro/hawkeye/domain/products/repository/HawkeyeUpdateProductRepositoryImpl$updateState$2\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n*L\n1#1,55:1\n27#2,5:56\n*S KotlinDebug\n*F\n+ 1 HawkeyeUpdateProductRepository.kt\ncom/disney/wdpro/hawkeye/domain/products/repository/HawkeyeUpdateProductRepositoryImpl$updateState$2\n*L\n33#1:56,5\n*E\n"})
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends HawkeyeProduct>>, Object> {
        final /* synthetic */ is.a $action;
        final /* synthetic */ String $xbandId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, is.a aVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$xbandId = str;
            this.$action = aVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return f.this.new a(this.$xbandId, this.$action, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            o oVar = f.this.crashHelper;
            f fVar = f.this;
            try {
                Result.Success result = com.disney.wdpro.ma.support.core.result.ResultKt.toResult(fVar.apiClient.a().c(new UpdateProductStatePayload(new UpdateProductStatePayload.PathParameters(this.$xbandId), new UpdateProductBody(UpdateProductBody.a.valueOf(this.$action.name())))));
                if (result instanceof Result.Success) {
                    return new Result.Success((HawkeyeProduct) fVar.mapper.map(result.getData()));
                }
                if (result instanceof Result.Failure) {
                    throw new g(((Result.Failure) result).getException().getMessage());
                }
                throw new NoWhenBranchMatchedException();
            } catch (Exception e) {
                oVar.recordHandledException(e);
                return new Result.Failure(e);
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<HawkeyeProduct>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public f(@NotNull xt.a aVar, @NotNull ModelMapper<Product, HawkeyeProduct> modelMapper, @NotNull o oVar, @NotNull MADispatchers mADispatchers) {
        Intrinsics.checkNotNullParameter(aVar, "apiClient");
        Intrinsics.checkNotNullParameter(modelMapper, "mapper");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(mADispatchers, "dispatchers");
        this.apiClient = aVar;
        this.mapper = modelMapper;
        this.crashHelper = oVar;
        this.dispatchers = mADispatchers;
    }

    @Override // com.disney.wdpro.hawkeye.domain.products.repository.e
    @Nullable
    public Object a(@NotNull String str, @NotNull is.a aVar, @NotNull Continuation<? super Result<HawkeyeProduct>> continuation) {
        return i.g(this.dispatchers.getIoDispatcher(), new a(str, aVar, null), continuation);
    }
}
