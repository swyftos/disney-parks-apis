package com.disney.wdpro.hawkeye.domain.products.repository;

import com.disney.wdpro.hawkeye.domain.HawkeyeHubGuest;
import com.disney.wdpro.hawkeye.domain.products.model.HawkeyeProduct;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.core.result.ResultKt;
import cu.GetProductsPayload;
import fu.ProductsResponse;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B+\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0004¢\u0006\u0004\b\t\u0010\nJ4\u0010\u000f\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\rj\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006`\u000e2\u0006\u0010\f\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R&\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/products/repository/c;", "Lcom/disney/wdpro/hawkeye/domain/products/repository/b;", "Lxt/a;", "apiClient", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lfu/z;", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/domain/products/model/HawkeyeProduct;", "mapper", "<init>", "(Lxt/a;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;)V", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest$d;", "mediaCategory", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "a", "(Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest$d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lxt/a;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class c implements b {

    @NotNull
    private final xt.a apiClient;

    @NotNull
    private final ModelMapper<ProductsResponse, List<HawkeyeProduct>> mapper;

    @Inject
    public c(@NotNull xt.a aVar, @NotNull ModelMapper<ProductsResponse, List<HawkeyeProduct>> modelMapper) {
        Intrinsics.checkNotNullParameter(aVar, "apiClient");
        Intrinsics.checkNotNullParameter(modelMapper, "mapper");
        this.apiClient = aVar;
        this.mapper = modelMapper;
    }

    @Override // com.disney.wdpro.hawkeye.domain.products.repository.b
    @Nullable
    public Object a(@NotNull HawkeyeHubGuest.d dVar, @NotNull Continuation<? super Result<? extends List<HawkeyeProduct>>> continuation) {
        try {
            Result.Success result = ResultKt.toResult(this.apiClient.a().f(new GetProductsPayload(new GetProductsPayload.QueryParameters(dVar.getValue()))));
            return result instanceof Result.Success ? new Result.Success(this.mapper.map(result.getData())) : new Result.Failure(new a(null, 1, null));
        } catch (Exception unused) {
            return new Result.Failure(new a(null, 1, null));
        }
    }
}
