package com.disney.ix.asset.domain.model;

import com.couchbase.lite.internal.core.C4Constants;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AssetFile.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"toDownloadInfo", "Lcom/disney/ix/asset/domain/model/DownloadInfo;", "Lcom/disney/ix/asset/domain/model/AssetFile;", "directory", "Ljava/io/File;", "assets_release"}, k = 2, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class AssetFileKt {
    public static final DownloadInfo toDownloadInfo(AssetFile assetFile, File file) {
        Intrinsics.checkNotNullParameter(assetFile, "<this>");
        Intrinsics.checkNotNullParameter(file, "directory");
        return new DownloadInfo(assetFile.getUrl(), assetFile.getFileSha256(), file);
    }
}
