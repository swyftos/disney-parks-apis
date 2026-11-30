package av;

import com.disney.wdpro.eservices_ui.key.ui.fragments.ResortKeyFragment;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ms.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a;\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00002\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"", "assetId", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Lms/l;", "assetCache", "peptasiaCodePlaceholder", "peptasiaHexCodeColor", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAImageAsset;", "a", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAImageAsset;", "hawkeye-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class a {
    @NotNull
    public static final MAAssetType.MAImageAsset a(@NotNull String str, @NotNull MAAssetCache<l> mAAssetCache, @NotNull String str2, @Nullable String str3) {
        Intrinsics.checkNotNullParameter(str, "assetId");
        Intrinsics.checkNotNullParameter(mAAssetCache, "assetCache");
        Intrinsics.checkNotNullParameter(str2, "peptasiaCodePlaceholder");
        MAAssetType.MAImageAsset mAImageAsset = mAAssetCache.get(str);
        MAAssetType.MAImageAsset mAImageAsset2 = mAImageAsset instanceof MAAssetType.MAImageAsset ? mAImageAsset : null;
        if (mAImageAsset2 == null) {
            mAImageAsset2 = new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon(str2, ResortKeyFragment.ALPHA_INVISIBLE, (MAColorType) null, 6, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
        }
        if (str3 == null) {
            return mAImageAsset2;
        }
        MAImageAssetType.MAPeptasiaIcon imageType = mAImageAsset2.getImageType();
        Intrinsics.checkNotNull(imageType, "null cannot be cast to non-null type com.disney.wdpro.ma.support.images.MAImageAssetType.MAPeptasiaIcon");
        return new MAAssetType.MAImageAsset(MAImageAssetType.MAPeptasiaIcon.copy$default(imageType, (String) null, ResortKeyFragment.ALPHA_INVISIBLE, new MAColorType.MAHexColor(str3), 1, (Object) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ MAAssetType.MAImageAsset b(String str, MAAssetCache mAAssetCache, String str2, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = "\uf8fe";
        }
        if ((i & 8) != 0) {
            str3 = null;
        }
        return a(str, mAAssetCache, str2, str3);
    }
}
