package com.disney.hkdlprofile.data.repository;

import com.disney.hkdlprofile.data.datasource.RemoteMagicAccessesDataSource;
import com.disney.hkdlprofile.data.model.MagicAccessesResponse;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/hkdlprofile/data/repository/MagicAccessesRepository;", "", "dataSource", "Lcom/disney/hkdlprofile/data/datasource/RemoteMagicAccessesDataSource;", "<init>", "(Lcom/disney/hkdlprofile/data/datasource/RemoteMagicAccessesDataSource;)V", "getMagicAccesses", "Lcom/disney/hkdlprofile/data/model/MagicAccessesResponse;", "profileA2sAccessToken", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MagicAccessesRepository {
    private final RemoteMagicAccessesDataSource dataSource;

    @Inject
    public MagicAccessesRepository(RemoteMagicAccessesDataSource remoteMagicAccessesDataSource) {
        Intrinsics.checkNotNullParameter(remoteMagicAccessesDataSource, "dataSource");
        this.dataSource = remoteMagicAccessesDataSource;
    }

    public final Object getMagicAccesses(String str, Continuation<? super MagicAccessesResponse> continuation) {
        return this.dataSource.getMagicAccesses(str, continuation);
    }
}
