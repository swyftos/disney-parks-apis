package com.disney.hkdlcore.couchbase;

import com.couchbase.lite.internal.core.C4Constants;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Singleton
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/hkdlcore/couchbase/HKDLConfigRepoManager;", C4Constants.LogDomain.DEFAULT, "configInfoRepository", "Lcom/disney/hkdlcore/couchbase/HKDLConfigInfoRepository;", "<init>", "(Lcom/disney/hkdlcore/couchbase/HKDLConfigInfoRepository;)V", "getConfigInfoRepository", "()Lcom/disney/hkdlcore/couchbase/HKDLConfigInfoRepository;", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class HKDLConfigRepoManager {
    public static final int $stable = 8;
    private final HKDLConfigInfoRepository configInfoRepository;

    @Inject
    public HKDLConfigRepoManager(HKDLConfigInfoRepository hKDLConfigInfoRepository) {
        Intrinsics.checkNotNullParameter(hKDLConfigInfoRepository, "configInfoRepository");
        this.configInfoRepository = hKDLConfigInfoRepository;
    }

    public final HKDLConfigInfoRepository getConfigInfoRepository() {
        return this.configInfoRepository;
    }
}
