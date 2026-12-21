package com.disney.wdpro.ma.support.assets.view.renderer;

import android.view.View;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.video.MASimpleVideoView;
import kotlin.Metadata;

/* JADX INFO: compiled from: MAVideoAssetRenderer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J \u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/support/assets/view/renderer/MAVideoAssetRenderer;", "", "clearState", "", "drawAsset", "videoAsset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAVideoAsset;", "videoView", "Lcom/disney/wdpro/ma/support/assets/view/video/MASimpleVideoView;", "placeholderView", "Landroid/view/View;", "ma-assets_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface MAVideoAssetRenderer {
    void clearState();

    void drawAsset(MAAssetType.MAVideoAsset videoAsset, MASimpleVideoView videoView, View placeholderView);
}
