package com.disney.wdpro.locationservices.location_regions.data.repositories.common;

import com.couchbase.lite.internal.BaseTLSIdentity;
import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a*\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u0002H\u00020\u0003H\u0086@¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"request", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/BaseRepository$FetchOperation;", BaseTLSIdentity.CERT_ATTRIBUTE_ORGANIZATION, "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/BaseRepository;", C4Constants.LogDomain.DEFAULT, "(Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/BaseRepository;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "location-regions_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class BaseRepositoryKt {
    public static final <O> Object request(BaseRepository<Unit, O> baseRepository, Continuation<? super BaseRepository.FetchOperation<O>> continuation) {
        return baseRepository.request(Unit.INSTANCE, continuation);
    }
}
