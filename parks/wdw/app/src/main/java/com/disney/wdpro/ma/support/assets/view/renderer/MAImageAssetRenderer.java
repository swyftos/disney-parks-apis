package com.disney.wdpro.ma.support.assets.view.renderer;

import android.widget.ImageView;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.images.MADrawable;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/assets/view/renderer/MAImageAssetRenderer;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "drawImage", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "imageAsset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAImageAsset;", "imageView", "Landroid/widget/ImageView;", "placeholder", "Lcom/disney/wdpro/ma/support/images/MADrawable;", "ma-assets_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MAImageAssetRenderer {

    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void drawImage$default(MAImageAssetRenderer mAImageAssetRenderer, MAAssetType.MAImageAsset mAImageAsset, ImageView imageView, MADrawable mADrawable, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawImage");
        }
        if ((i & 4) != 0) {
            mADrawable = null;
        }
        mAImageAssetRenderer.drawImage(mAImageAsset, imageView, mADrawable);
    }

    void drawImage(@NotNull MAAssetType.MAImageAsset imageAsset, @NotNull ImageView imageView, @Nullable MADrawable placeholder);
}
