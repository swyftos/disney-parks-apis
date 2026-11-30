package com.disney.commerce.hkdlcommercelib.repos.services;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.features.membership.data.RemoteProfileRoleBenefitsDataSource;
import com.disney.commerce.hkdlcommercelib.features.productdetail.model.ProductInventoryResponse;
import com.disney.commerce.hkdlcommercelib.models.responses.BaseServiceListResponse;
import com.disney.commerce.hkdlcommercelib.models.responses.BaseServiceResponse;
import com.disney.commerce.hkdlcommercelib.models.responses.ProductResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.Response;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u0007H§@¢\u0006\u0002\u0010\bJ$\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\u00032\b\b\u0001\u0010\f\u001a\u00020\u0007H§@¢\u0006\u0002\u0010\b¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/repos/services/ProductService;", C4Constants.LogDomain.DEFAULT, "list", "Lretrofit2/Response;", "Lcom/disney/commerce/hkdlcommercelib/models/responses/BaseServiceListResponse;", "Lcom/disney/commerce/hkdlcommercelib/models/responses/ProductResponse;", RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_LANGUAGE, C4Constants.LogDomain.DEFAULT, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "inventory", "Lcom/disney/commerce/hkdlcommercelib/models/responses/BaseServiceResponse;", "Lcom/disney/commerce/hkdlcommercelib/features/productdetail/model/ProductInventoryResponse;", "productId", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface ProductService {
    @GET("/uds/svc/products/{productId}/inventory/?skipDetails=true")
    Object inventory(@Path("productId") String str, Continuation<? super Response<BaseServiceResponse<ProductInventoryResponse>>> continuation);

    @GET("/uds/svc/v2/products/?productChannel=MOBILE_APP")
    Object list(@Query(RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_LANGUAGE) String str, Continuation<? super Response<BaseServiceListResponse<ProductResponse>>> continuation);
}
