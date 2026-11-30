package com.disney.ix.asset.domain.usecase;

import com.disney.ix.asset.domain.model.FetchStatus;
import com.disney.ix.asset.domain.service.AssetDownloadService;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: GetAssetProgressUseCase.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nH\u0086\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/ix/asset/domain/usecase/GetAssetProgressUseCase;", "", "downloadService", "Lcom/disney/ix/asset/domain/service/AssetDownloadService;", "<init>", "(Lcom/disney/ix/asset/domain/service/AssetDownloadService;)V", "invoke", "Lkotlinx/coroutines/flow/Flow;", "Lcom/disney/ix/asset/domain/model/FetchStatus;", "url", "", "assets_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GetAssetProgressUseCase {
    private final AssetDownloadService downloadService;

    @Inject
    public GetAssetProgressUseCase(AssetDownloadService downloadService) {
        Intrinsics.checkNotNullParameter(downloadService, "downloadService");
        this.downloadService = downloadService;
    }

    public final Flow<FetchStatus> invoke(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return this.downloadService.observeStatus(url);
    }
}
