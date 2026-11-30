package com.disney.ix.asset.domain.model;

import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AssetFile.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"toDownloadInfo", "Lcom/disney/ix/asset/domain/model/DownloadInfo;", "Lcom/disney/ix/asset/domain/model/AssetFile;", "directory", "Ljava/io/File;", "assets_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AssetFileKt {
    public static final DownloadInfo toDownloadInfo(AssetFile assetFile, File directory) {
        Intrinsics.checkNotNullParameter(assetFile, "<this>");
        Intrinsics.checkNotNullParameter(directory, "directory");
        return new DownloadInfo(assetFile.getUrl(), assetFile.getFileSha256(), directory);
    }
}
