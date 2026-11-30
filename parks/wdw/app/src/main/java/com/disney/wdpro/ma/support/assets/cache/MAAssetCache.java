package com.disney.wdpro.ma.support.assets.cache;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0015\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\tJ\u0013\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00028\u0000¢\u0006\u0002\u0010\u0010R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "T", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "assetMapper", "Lcom/disney/wdpro/ma/support/assets/cache/MAContentToAssetTypeMapper;", "<init>", "(Lcom/disney/wdpro/ma/support/assets/cache/MAContentToAssetTypeMapper;)V", "assetMap", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "get", "assetId", "refresh", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "documentWithAssets", "(Ljava/lang/Object;)V", "ma-assets_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAAssetCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAAssetCache.kt\ncom/disney/wdpro/ma/support/assets/cache/MAAssetCache\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,27:1\n1#2:28\n*E\n"})
public final class MAAssetCache<T> {

    @Nullable
    private volatile Map<String, ? extends MAAssetType> assetMap;

    @NotNull
    private final MAContentToAssetTypeMapper<T> assetMapper;

    public MAAssetCache(@NotNull MAContentToAssetTypeMapper<T> mAContentToAssetTypeMapper) {
        Intrinsics.checkNotNullParameter(mAContentToAssetTypeMapper, "assetMapper");
        this.assetMapper = mAContentToAssetTypeMapper;
    }

    @Nullable
    public final synchronized MAAssetType get(@NotNull String assetId) {
        Map<String, ? extends MAAssetType> map;
        Intrinsics.checkNotNullParameter(assetId, "assetId");
        map = this.assetMap;
        return map != null ? map.get(assetId) : null;
    }

    public final synchronized void refresh(T documentWithAssets) throws MAContentToAssetTypeMapper.MABadDocumentException {
        this.assetMap = this.assetMapper.map(documentWithAssets);
    }
}
