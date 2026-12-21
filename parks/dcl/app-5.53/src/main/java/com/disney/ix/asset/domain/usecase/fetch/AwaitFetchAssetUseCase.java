package com.disney.ix.asset.domain.usecase.fetch;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.ix.asset.domain.model.AssetFile;
import com.disney.ix.asset.domain.model.AssetFileKt;
import com.disney.ix.asset.domain.model.DownloadInfo;
import com.disney.ix.asset.domain.model.DownloadResult;
import com.disney.ix.asset.domain.service.AssetDownloadService;
import java.io.File;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AwaitFetchAssetUseCase.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0086B¢\u0006\u0002\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/ix/asset/domain/usecase/fetch/AwaitFetchAssetUseCase;", "", "assetDownloadService", "Lcom/disney/ix/asset/domain/service/AssetDownloadService;", "<init>", "(Lcom/disney/ix/asset/domain/service/AssetDownloadService;)V", "invoke", "Lcom/disney/ix/asset/domain/model/DownloadResult;", "asset", "Lcom/disney/ix/asset/domain/model/AssetFile;", "destination", "Ljava/io/File;", "(Lcom/disney/ix/asset/domain/model/AssetFile;Ljava/io/File;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "assets_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class AwaitFetchAssetUseCase {
    private final AssetDownloadService assetDownloadService;

    @Inject
    public AwaitFetchAssetUseCase(AssetDownloadService assetDownloadService) {
        Intrinsics.checkNotNullParameter(assetDownloadService, "assetDownloadService");
        this.assetDownloadService = assetDownloadService;
    }

    public final Object invoke(AssetFile assetFile, File file, Continuation<? super DownloadResult> continuation) {
        DownloadInfo downloadInfo = AssetFileKt.toDownloadInfo(assetFile, new File(file, assetFile.getFileName()));
        this.assetDownloadService.queueDownload(downloadInfo);
        return this.assetDownloadService.await(downloadInfo, continuation);
    }
}
