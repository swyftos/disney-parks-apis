package com.disney.commerce.hkdlcommercelib.data.repository;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.data.datasource.RemoteProductAvailabilityDataSource;
import com.disney.commerce.hkdlcommercelib.domain.entity.AvailabilityData;
import com.disney.hkdlcore.di.managers.NetworkManager;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/data/repository/ProductAvailabilityRepository;", C4Constants.LogDomain.DEFAULT, "remoteProductAvailabilityDataSource", "Lcom/disney/commerce/hkdlcommercelib/data/datasource/RemoteProductAvailabilityDataSource;", "<init>", "(Lcom/disney/commerce/hkdlcommercelib/data/datasource/RemoteProductAvailabilityDataSource;)V", "getAvailability", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/AvailabilityData;", "url", C4Constants.LogDomain.DEFAULT, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ProductAvailabilityRepository {
    public static final int $stable = NetworkManager.$stable;
    private final RemoteProductAvailabilityDataSource remoteProductAvailabilityDataSource;

    @Inject
    public ProductAvailabilityRepository(RemoteProductAvailabilityDataSource remoteProductAvailabilityDataSource) {
        Intrinsics.checkNotNullParameter(remoteProductAvailabilityDataSource, "remoteProductAvailabilityDataSource");
        this.remoteProductAvailabilityDataSource = remoteProductAvailabilityDataSource;
    }

    public final Object getAvailability(String str, Continuation<? super AvailabilityData> continuation) {
        return this.remoteProductAvailabilityDataSource.getAvailability(str, continuation);
    }
}
