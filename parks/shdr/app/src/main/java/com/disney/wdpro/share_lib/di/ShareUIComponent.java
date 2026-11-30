package com.disney.wdpro.share_lib.di;

import com.disney.wdpro.share_lib.basicCell.SharePosterCellWrapper;
import com.disney.wdpro.share_lib.fragment.ShareDialogFragment;
import com.disney.wdpro.share_lib.fragment.SharePosterFragment;
import com.disney.wdpro.share_lib.manager.ShareServiceManager;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0006H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\nH&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/share_lib/di/ShareUIComponent;", "", "inject", "", "fragment", "Lcom/disney/wdpro/share_lib/fragment/ShareDialogFragment;", "Lcom/disney/wdpro/share_lib/fragment/SharePosterFragment;", "sharePosterCellWrapper", "Lcom/disney/wdpro/share_lib/basicCell/SharePosterCellWrapper;", "getShareServiceManager", "Lcom/disney/wdpro/share_lib/manager/ShareServiceManager;", "share-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ShareUIComponent {
    ShareServiceManager getShareServiceManager();

    void inject(SharePosterCellWrapper sharePosterCellWrapper);

    void inject(ShareDialogFragment fragment);

    void inject(SharePosterFragment fragment);
}
