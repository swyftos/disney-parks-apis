package com.disney.commerce.hkdlcommercelib.data.repository;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.data.datasource.LocalCollectableDataSource;
import com.disney.commerce.hkdlcommercelib.domain.entity.CollectableConfig;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/data/repository/CollectableRepository;", C4Constants.LogDomain.DEFAULT, "localCollectableDataSource", "Lcom/disney/commerce/hkdlcommercelib/data/datasource/LocalCollectableDataSource;", "<init>", "(Lcom/disney/commerce/hkdlcommercelib/data/datasource/LocalCollectableDataSource;)V", "getCollectableConfig", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/CollectableConfig;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class CollectableRepository {
    public static final int $stable = 8;
    private final LocalCollectableDataSource localCollectableDataSource;

    @Inject
    public CollectableRepository(LocalCollectableDataSource localCollectableDataSource) {
        Intrinsics.checkNotNullParameter(localCollectableDataSource, "localCollectableDataSource");
        this.localCollectableDataSource = localCollectableDataSource;
    }

    public final Object getCollectableConfig(Continuation<? super CollectableConfig> continuation) {
        return this.localCollectableDataSource.getCollectableConfig();
    }
}
