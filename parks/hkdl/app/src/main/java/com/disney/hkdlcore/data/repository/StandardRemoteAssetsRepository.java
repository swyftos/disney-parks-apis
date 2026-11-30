package com.disney.hkdlcore.data.repository;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.data.datasource.RemoteStaticAssetsDataSource;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/hkdlcore/data/repository/StandardRemoteAssetsRepository;", C4Constants.LogDomain.DEFAULT, "standardRemoteStaticAssetsDataSource", "Lcom/disney/hkdlcore/data/datasource/RemoteStaticAssetsDataSource;", "<init>", "(Lcom/disney/hkdlcore/data/datasource/RemoteStaticAssetsDataSource;)V", "getTextFromUrl", C4Constants.LogDomain.DEFAULT, "url", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class StandardRemoteAssetsRepository {
    public static final int $stable = 8;
    private final RemoteStaticAssetsDataSource standardRemoteStaticAssetsDataSource;

    @Inject
    public StandardRemoteAssetsRepository(RemoteStaticAssetsDataSource remoteStaticAssetsDataSource) {
        Intrinsics.checkNotNullParameter(remoteStaticAssetsDataSource, "standardRemoteStaticAssetsDataSource");
        this.standardRemoteStaticAssetsDataSource = remoteStaticAssetsDataSource;
    }

    public final Object getTextFromUrl(String str, Continuation<? super String> continuation) {
        return this.standardRemoteStaticAssetsDataSource.getStaticAssets(str, continuation);
    }
}
