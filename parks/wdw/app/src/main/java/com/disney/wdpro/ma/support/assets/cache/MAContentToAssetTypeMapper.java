package com.disney.wdpro.ma.support.assets.cache;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\tJ!\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0007\u001a\u00028\u0000H&¢\u0006\u0002\u0010\b¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/assets/cache/MAContentToAssetTypeMapper;", "T", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "map", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "documentWithAssets", "(Ljava/lang/Object;)Ljava/util/Map;", "MABadDocumentException", "ma-assets_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MAContentToAssetTypeMapper<T> {

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/ma/support/assets/cache/MAContentToAssetTypeMapper$MABadDocumentException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Ljava/lang/String;)V", "ma-assets_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class MABadDocumentException extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MABadDocumentException(@NotNull String str) {
            super(str);
            Intrinsics.checkNotNullParameter(str, "message");
        }
    }

    @NotNull
    Map<String, MAAssetType> map(T documentWithAssets) throws MABadDocumentException;
}
