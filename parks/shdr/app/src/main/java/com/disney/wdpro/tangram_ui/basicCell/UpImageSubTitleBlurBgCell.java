package com.disney.wdpro.tangram_ui.basicCell;

import android.widget.ImageView;
import android.widget.TextView;
import com.baidu.location.LocationConst;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram.config.model.SimpleStyle;
import com.disney.wdpro.tangram.structure.StructuralCell;
import com.disney.wdpro.tangram.structure.StructuralCellHelperKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0002H\u0016J\u0018\u0010\r\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0012H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/tangram_ui/basicCell/UpImageSubTitleBlurBgCell;", "Lcom/disney/wdpro/tangram/structure/StructuralCell;", "Lcom/disney/wdpro/tangram_ui/basicCell/UpImageSubTitleBlurBgCellView;", "<init>", "()V", "title", "Landroid/widget/TextView;", "subTitle", "image", "Landroid/widget/ImageView;", "initView", "", "view", "parseCellViewData", "baseData", "Lcom/disney/wdpro/tangram/config/model/BaseData;", "parseCellViewStyle", "simpleStyle", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle;", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class UpImageSubTitleBlurBgCell extends StructuralCell<UpImageSubTitleBlurBgCellView> {
    private ImageView image;
    private TextView subTitle;
    private TextView title;

    @Override // com.disney.wdpro.tangram.structure.StructuralCell
    public void initView(UpImageSubTitleBlurBgCellView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.initView(view);
        view.setOnClickListener(this);
        this.title = view.getTitleTextView();
        this.subTitle = view.getSubTitleTextView();
        this.image = view.getImageView();
    }

    @Override // com.disney.wdpro.tangram.structure.StructuralCell
    public void parseCellViewData(UpImageSubTitleBlurBgCellView view, BaseData baseData) {
        ImageView imageView;
        String subTitle;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(baseData, "baseData");
        view.getRoundedConstraintLayout().setRound(20.0f);
        ImageView imageView2 = this.image;
        TextView textView = null;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("image");
            imageView = null;
        } else {
            imageView = imageView2;
        }
        String image = baseData.getImage();
        SimpleStyle simpleStyle = baseData.getSimpleStyle();
        StructuralCellHelperKt.setImageStyle$default(this, imageView, image, simpleStyle != null ? simpleStyle.getSize() : null, 0, null, 0, null, LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA, null);
        TextView textView2 = this.title;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("title");
            textView2 = null;
        }
        StructuralCellHelperKt.setTitleStyle(this, textView2, baseData);
        TextView textView3 = this.subTitle;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subTitle");
            textView3 = null;
        }
        StructuralCellHelperKt.setSubTitleStyle(this, textView3, baseData);
        TextView textView4 = this.subTitle;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subTitle");
        } else {
            textView = textView4;
        }
        textView.setVisibility(baseData.getSubTitle() == null || (subTitle = baseData.getSubTitle()) == null || StringsKt.isBlank(subTitle) ? 8 : 0);
    }

    @Override // com.disney.wdpro.tangram.structure.StructuralCell
    public void parseCellViewStyle(UpImageSubTitleBlurBgCellView view, SimpleStyle simpleStyle) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(simpleStyle, "simpleStyle");
    }
}
