package com.disney.ix.asset.domain.usecase;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.ix.asset.ext.FileKt;
import java.io.File;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IsValidAssetUseCase.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/ix/asset/domain/usecase/IsValidAssetUseCase;", "", "assetExistsUseCase", "Lcom/disney/ix/asset/domain/usecase/AssetExistsUseCase;", "<init>", "(Lcom/disney/ix/asset/domain/usecase/AssetExistsUseCase;)V", "invoke", "", "asset", "Ljava/io/File;", "checksum", "", "assets_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class IsValidAssetUseCase {
    private final AssetExistsUseCase assetExistsUseCase;

    @Inject
    public IsValidAssetUseCase(AssetExistsUseCase assetExistsUseCase) {
        Intrinsics.checkNotNullParameter(assetExistsUseCase, "assetExistsUseCase");
        this.assetExistsUseCase = assetExistsUseCase;
    }

    public final boolean invoke(File asset, String checksum) {
        Intrinsics.checkNotNullParameter(asset, "asset");
        Intrinsics.checkNotNullParameter(checksum, "checksum");
        return this.assetExistsUseCase.invoke(asset) && FileKt.verifySHA256Digest(asset, checksum);
    }
}
