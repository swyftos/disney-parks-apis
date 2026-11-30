package wu;

import com.disney.wdpro.eservices_ui.key.ui.fragments.ResortKeyFragment;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0001\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "a", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;)Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "hawkeye-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class a {
    @NotNull
    public static final MAAssetType a(@NotNull MAAssetType mAAssetType) {
        Intrinsics.checkNotNullParameter(mAAssetType, "<this>");
        if (!(mAAssetType instanceof MAAssetType.MAImageAsset)) {
            return mAAssetType;
        }
        MAAssetType.MAImageAsset mAImageAsset = (MAAssetType.MAImageAsset) mAAssetType;
        MAImageAssetType.MAPeptasiaIcon imageType = mAImageAsset.getImageType();
        return imageType instanceof MAImageAssetType.MAPeptasiaIcon ? MAAssetType.MAImageAsset.copy$default(mAImageAsset, MAImageAssetType.MAPeptasiaIcon.copy$default(imageType, (String) null, ResortKeyFragment.ALPHA_INVISIBLE, (MAColorType) null, 5, (Object) null), (MAImageCropStrategy) null, 2, (Object) null) : mAImageAsset;
    }
}
