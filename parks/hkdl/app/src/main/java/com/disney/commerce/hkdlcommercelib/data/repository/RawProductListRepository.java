package com.disney.commerce.hkdlcommercelib.data.repository;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.data.datasource.RemoteProductListDataSource;
import com.disney.commerce.hkdlcommercelib.features.membership.data.RemoteProfileRoleBenefitsDataSource;
import com.disney.commerce.hkdlcommercelib.models.responses.ProductResponse;
import com.disney.hkdlcore.di.managers.NetworkManager;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0086@¢\u0006\u0002\u0010\tJ\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/data/repository/RawProductListRepository;", C4Constants.LogDomain.DEFAULT, "remoteProductListDataSource", "Lcom/disney/commerce/hkdlcommercelib/data/datasource/RemoteProductListDataSource;", "<init>", "(Lcom/disney/commerce/hkdlcommercelib/data/datasource/RemoteProductListDataSource;)V", "getRemoteProductList", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/models/responses/ProductResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRemoteProductListByPoiCode", RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE, C4Constants.LogDomain.DEFAULT, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class RawProductListRepository {
    public static final int $stable = NetworkManager.$stable;
    private final RemoteProductListDataSource remoteProductListDataSource;

    @Inject
    public RawProductListRepository(RemoteProductListDataSource remoteProductListDataSource) {
        Intrinsics.checkNotNullParameter(remoteProductListDataSource, "remoteProductListDataSource");
        this.remoteProductListDataSource = remoteProductListDataSource;
    }

    public final Object getRemoteProductList(Continuation<? super List<ProductResponse>> continuation) {
        return this.remoteProductListDataSource.getProductList(continuation);
    }

    public final Object getRemoteProductListByPoiCode(String str, Continuation<? super List<ProductResponse>> continuation) {
        return this.remoteProductListDataSource.getProductListByPoiCode(str, continuation);
    }
}
