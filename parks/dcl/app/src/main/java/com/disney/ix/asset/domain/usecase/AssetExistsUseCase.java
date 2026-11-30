package com.disney.ix.asset.domain.usecase;

import java.io.File;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AssetExistsUseCase.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086\u0002¨\u0006\b"}, d2 = {"Lcom/disney/ix/asset/domain/usecase/AssetExistsUseCase;", "", "<init>", "()V", "invoke", "", "asset", "Ljava/io/File;", "assets_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AssetExistsUseCase {
    @Inject
    public AssetExistsUseCase() {
    }

    public final boolean invoke(File asset) {
        Intrinsics.checkNotNullParameter(asset, "asset");
        return asset.exists();
    }
}
