package com.disney.hkdlcore.data.repository;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.data.datasource.LocalPoiLocationConfigDataSource;
import com.disney.hkdlcore.data.datasource.RemotePoiLocationConfigDataSource;
import com.disney.hkdlcore.data.model.PoiLocationConfig;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\fJ\u0016\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/hkdlcore/data/repository/PoiLocationConfigRepository;", C4Constants.LogDomain.DEFAULT, "remotePoiLocationConfigDataSource", "Lcom/disney/hkdlcore/data/datasource/RemotePoiLocationConfigDataSource;", "localPoiLocationConfigDataSource", "Lcom/disney/hkdlcore/data/datasource/LocalPoiLocationConfigDataSource;", "<init>", "(Lcom/disney/hkdlcore/data/datasource/RemotePoiLocationConfigDataSource;Lcom/disney/hkdlcore/data/datasource/LocalPoiLocationConfigDataSource;)V", "getRemotePoiLocationConfig", "Lcom/disney/hkdlcore/data/model/PoiLocationConfig;", "url", C4Constants.LogDomain.DEFAULT, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLocalPoiLocationConfigWithException", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class PoiLocationConfigRepository {
    public static final int $stable = 8;
    private final LocalPoiLocationConfigDataSource localPoiLocationConfigDataSource;
    private final RemotePoiLocationConfigDataSource remotePoiLocationConfigDataSource;

    @Inject
    public PoiLocationConfigRepository(RemotePoiLocationConfigDataSource remotePoiLocationConfigDataSource, LocalPoiLocationConfigDataSource localPoiLocationConfigDataSource) {
        Intrinsics.checkNotNullParameter(remotePoiLocationConfigDataSource, "remotePoiLocationConfigDataSource");
        Intrinsics.checkNotNullParameter(localPoiLocationConfigDataSource, "localPoiLocationConfigDataSource");
        this.remotePoiLocationConfigDataSource = remotePoiLocationConfigDataSource;
        this.localPoiLocationConfigDataSource = localPoiLocationConfigDataSource;
    }

    public final Object getLocalPoiLocationConfigWithException(String str, Continuation<? super PoiLocationConfig> continuation) {
        return this.localPoiLocationConfigDataSource.getPoiLocationConfigJsonFromFileStorage(str);
    }

    public final Object getRemotePoiLocationConfig(String str, Continuation<? super PoiLocationConfig> continuation) {
        return this.remotePoiLocationConfigDataSource.getPoiLocationConfig(str, continuation);
    }
}
