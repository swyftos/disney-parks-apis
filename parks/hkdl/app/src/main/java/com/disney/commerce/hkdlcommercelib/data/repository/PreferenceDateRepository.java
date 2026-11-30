package com.disney.commerce.hkdlcommercelib.data.repository;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.data.datasource.PreferenceDateDataSource;
import java.util.Date;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/data/repository/PreferenceDateRepository;", C4Constants.LogDomain.DEFAULT, "preferenceDateDataSource", "Lcom/disney/commerce/hkdlcommercelib/data/datasource/PreferenceDateDataSource;", "<init>", "(Lcom/disney/commerce/hkdlcommercelib/data/datasource/PreferenceDateDataSource;)V", "getStoredUpdatedTime", "Ljava/util/Date;", "key", C4Constants.LogDomain.DEFAULT, "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class PreferenceDateRepository {
    public static final int $stable = 8;
    private final PreferenceDateDataSource preferenceDateDataSource;

    @Inject
    public PreferenceDateRepository(PreferenceDateDataSource preferenceDateDataSource) {
        Intrinsics.checkNotNullParameter(preferenceDateDataSource, "preferenceDateDataSource");
        this.preferenceDateDataSource = preferenceDateDataSource;
    }

    public final Date getStoredUpdatedTime(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.preferenceDateDataSource.getStoredUpdatedTime(key);
    }
}
