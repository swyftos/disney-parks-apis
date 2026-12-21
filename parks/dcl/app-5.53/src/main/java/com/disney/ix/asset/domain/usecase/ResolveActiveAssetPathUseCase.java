package com.disney.ix.asset.domain.usecase;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.ix.asset.domain.provider.PathProvider;
import java.io.File;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ResolveActiveAssetPathUseCase.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0086\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/ix/asset/domain/usecase/ResolveActiveAssetPathUseCase;", "", "pathProvider", "Lcom/disney/ix/asset/domain/provider/PathProvider;", "<init>", "(Lcom/disney/ix/asset/domain/provider/PathProvider;)V", "invoke", "Ljava/io/File;", "gameId", "", "assets_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ResolveActiveAssetPathUseCase {
    private final PathProvider pathProvider;

    @Inject
    public ResolveActiveAssetPathUseCase(PathProvider pathProvider) {
        Intrinsics.checkNotNullParameter(pathProvider, "pathProvider");
        this.pathProvider = pathProvider;
    }

    public final File invoke(String gameId) {
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        return FilesKt.resolve(this.pathProvider.getPath(), gameId);
    }
}
