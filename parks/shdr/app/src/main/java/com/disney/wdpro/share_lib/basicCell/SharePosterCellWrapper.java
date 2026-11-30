package com.disney.wdpro.share_lib.basicCell;

import android.app.Activity;
import android.content.Context;
import android.text.Html;
import com.disney.shdr.geo_location.R;
import com.disney.wdpro.share_lib.ShareUIUtils;
import com.disney.wdpro.share_lib.di.ShareUIComponentProvider;
import com.disney.wdpro.share_lib.entity.FacilityPosterInfo;
import com.disney.wdpro.share_lib.widget.SharePosterView;
import com.disney.wdpro.support.barcode.BarcodeImageGenerator;
import com.disney.wdpro.support.widget.TextFlowLayout;
import com.disney.wdpro.tangram.config.model.SegmentBean;
import com.disney.wdpro.tangram_ui.basicCell.BaseCompositeCellWrapper;
import com.google.android.material.textview.MaterialTextView;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u0010\u0010\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0002H\u0002R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/share_lib/basicCell/SharePosterCellWrapper;", "Lcom/disney/wdpro/tangram_ui/basicCell/BaseCompositeCellWrapper;", "Lcom/disney/wdpro/share_lib/widget/SharePosterView;", "<init>", "()V", "barcodeImageGenerator", "Lcom/disney/wdpro/support/barcode/BarcodeImageGenerator;", "getBarcodeImageGenerator", "()Lcom/disney/wdpro/support/barcode/BarcodeImageGenerator;", "setBarcodeImageGenerator", "(Lcom/disney/wdpro/support/barcode/BarcodeImageGenerator;)V", "initHeader", "", "wrapperView", "cardData", "Lcom/disney/wdpro/tangram/config/model/SegmentBean;", "initWrapperView", "initPosterView", "sharePosterView", "share-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SharePosterCellWrapper extends BaseCompositeCellWrapper<SharePosterView> {

    @Inject
    public BarcodeImageGenerator barcodeImageGenerator;

    private final void initPosterView(SharePosterView sharePosterView) {
        sharePosterView.setLabelRes(Integer.valueOf(R.drawable.ic_launcher), sharePosterView.getContext().getString(com.disney.wdpro.share_lib.R.string.share_app_name));
        FacilityPosterInfo sharePosterData = ShareUIUtils.INSTANCE.getSharePosterData();
        if (sharePosterData != null) {
            sharePosterView.loadPoster(sharePosterData.getPosterUrl());
            ((MaterialTextView) sharePosterView.findViewById(com.disney.wdpro.share_lib.R.id.titleTv)).setText(Html.fromHtml(sharePosterData.getFacilityName()));
            List<String> tags = sharePosterData.getTags();
            if (tags != null) {
                ((TextFlowLayout) sharePosterView.findViewById(com.disney.wdpro.share_lib.R.id.textFlowLayout)).initData(tags);
            }
        }
    }

    public final BarcodeImageGenerator getBarcodeImageGenerator() {
        BarcodeImageGenerator barcodeImageGenerator = this.barcodeImageGenerator;
        if (barcodeImageGenerator != null) {
            return barcodeImageGenerator;
        }
        Intrinsics.throwUninitializedPropertyAccessException("barcodeImageGenerator");
        return null;
    }

    @Override // com.disney.wdpro.tangram_ui.basicCell.BaseCompositeCellWrapper, com.disney.wdpro.tangram.structure.cell.BaseCompositeCell
    public void initHeader(SharePosterView wrapperView, SegmentBean cardData) {
        Intrinsics.checkNotNullParameter(wrapperView, "wrapperView");
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        super.initHeader(wrapperView, cardData);
        Context context = wrapperView.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        Object application = activity != null ? activity.getApplication() : null;
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.share_lib.di.ShareUIComponentProvider");
        ((ShareUIComponentProvider) application).getShareUIComponent().inject(this);
    }

    @Override // com.disney.wdpro.tangram.structure.cell.BaseCompositeCell
    public void initWrapperView(SharePosterView wrapperView, SegmentBean cardData) {
        Intrinsics.checkNotNullParameter(wrapperView, "wrapperView");
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        initPosterView(wrapperView);
    }

    public final void setBarcodeImageGenerator(BarcodeImageGenerator barcodeImageGenerator) {
        Intrinsics.checkNotNullParameter(barcodeImageGenerator, "<set-?>");
        this.barcodeImageGenerator = barcodeImageGenerator;
    }
}
