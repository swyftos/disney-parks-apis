package com.disney.wdpro.share_lib.basicCell;

import android.text.TextUtils;
import com.disney.wdpro.share_lib.ShareUIUtils;
import com.disney.wdpro.share_lib.entity.FacilityPosterInfo;
import com.disney.wdpro.share_lib.widget.SharePosterFooterView;
import com.disney.wdpro.support.qrcode.GlideQRCodeImageGenerator;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram.config.model.SegmentBean;
import com.disney.wdpro.tangram_ui.basicCell.BaseCompositeCellWrapper;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/share_lib/basicCell/SharePosterFooterCellWrapper;", "Lcom/disney/wdpro/tangram_ui/basicCell/BaseCompositeCellWrapper;", "Lcom/disney/wdpro/share_lib/widget/SharePosterFooterView;", "<init>", "()V", "initWrapperView", "", "wrapperView", "cardData", "Lcom/disney/wdpro/tangram/config/model/SegmentBean;", "share-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SharePosterFooterCellWrapper extends BaseCompositeCellWrapper<SharePosterFooterView> {
    @Override // com.disney.wdpro.tangram.structure.cell.BaseCompositeCell
    public void initWrapperView(SharePosterFooterView wrapperView, SegmentBean cardData) {
        Intrinsics.checkNotNullParameter(wrapperView, "wrapperView");
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        List<BaseData> items = cardData.getItems();
        if (items != null && !items.isEmpty()) {
            List<BaseData> items2 = cardData.getItems();
            Intrinsics.checkNotNull(items2);
            BaseData baseData = items2.get(0);
            wrapperView.getViewBinding().descriptionTv.setText(baseData.getTitle());
            wrapperView.getViewBinding().subDescriptionTv.setText(baseData.getSubTitle());
        }
        FacilityPosterInfo sharePosterData = ShareUIUtils.INSTANCE.getSharePosterData();
        String linkQRCode = sharePosterData != null ? sharePosterData.getLinkQRCode() : null;
        if (TextUtils.isEmpty(linkQRCode)) {
            return;
        }
        GlideQRCodeImageGenerator glideQRCodeImageGenerator = new GlideQRCodeImageGenerator();
        Intrinsics.checkNotNull(linkQRCode);
        wrapperView.getViewBinding().qrCodeIv.setImageBitmap(glideQRCodeImageGenerator.generateCommonQrCode(linkQRCode));
        wrapperView.getViewBinding().qrCodeIv.setVisibility(0);
    }
}
