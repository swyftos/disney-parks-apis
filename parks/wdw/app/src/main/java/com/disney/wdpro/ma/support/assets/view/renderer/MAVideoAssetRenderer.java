package com.disney.wdpro.ma.support.assets.view.renderer;

import android.view.View;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.video.MASimpleVideoView;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u0003H&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/assets/view/renderer/MAVideoAssetRenderer;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "drawAsset", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "videoAsset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAVideoAsset;", "videoView", "Lcom/disney/wdpro/ma/support/assets/view/video/MASimpleVideoView;", "placeholderView", "Landroid/view/View;", "clearState", "ma-assets_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MAVideoAssetRenderer {
    void clearState();

    void drawAsset(@NotNull MAAssetType.MAVideoAsset videoAsset, @NotNull MASimpleVideoView videoView, @NotNull View placeholderView);
}
