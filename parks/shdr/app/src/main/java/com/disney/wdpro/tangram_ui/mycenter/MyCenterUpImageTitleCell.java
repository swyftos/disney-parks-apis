package com.disney.wdpro.tangram_ui.mycenter;

import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram.config.model.SimpleStyle;
import com.disney.wdpro.tangram.structure.StructuralCell;
import com.disney.wdpro.tangram.structure.StructuralCellHelperKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016J\u0018\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0018\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/tangram_ui/mycenter/MyCenterUpImageTitleCell;", "Lcom/disney/wdpro/tangram/structure/StructuralCell;", "Lcom/disney/wdpro/tangram_ui/mycenter/MyCenterUpImageTitleCellView;", "<init>", "()V", "title", "Landroid/widget/TextView;", "image", "Landroid/widget/ImageView;", "initView", "", "view", "parseCellViewData", "baseData", "Lcom/disney/wdpro/tangram/config/model/BaseData;", "parseCellViewStyle", "simpleStyle", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle;", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyCenterUpImageTitleCell extends StructuralCell<MyCenterUpImageTitleCellView> {
    private ImageView image;
    private TextView title;

    @Override // com.disney.wdpro.tangram.structure.StructuralCell
    public void initView(MyCenterUpImageTitleCellView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.initView(view);
        view.setOnClickListener(this);
        this.title = view.getTitleTextView();
        this.image = view.getImageView();
    }

    @Override // com.disney.wdpro.tangram.structure.StructuralCell
    public void parseCellViewData(MyCenterUpImageTitleCellView view, BaseData baseData) {
        ImageView imageView;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(baseData, "baseData");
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
        StructuralCellHelperKt.setImageStyle$default(this, imageView, image, simpleStyle != null ? simpleStyle.getSize() : null, 0, null, 0, null, 120, null);
        TextView textView2 = this.title;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("title");
        } else {
            textView = textView2;
        }
        StructuralCellHelperKt.setTitleStyle(this, textView, baseData);
        AccessibilityUtil.setAccessibilityDelegate(view, baseData.getTitle(), Button.class.getName());
    }

    @Override // com.disney.wdpro.tangram.structure.StructuralCell
    public void parseCellViewStyle(MyCenterUpImageTitleCellView view, SimpleStyle simpleStyle) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(simpleStyle, "simpleStyle");
    }
}
