package com.disney.wdpro.tangram_ui.basicCell;

import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import com.bumptech.glide.Glide;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.disney.wdpro.support.widget.CircleImageView;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram.config.model.SimpleStyle;
import com.disney.wdpro.tangram.dataparser.concrete.Style;
import com.disney.wdpro.tangram.structure.StructuralCell;
import com.disney.wdpro.tangram.structure.StructuralCellHelperKt;
import com.disney.wdpro.tangram_ui.R;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016J\u0018\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0018\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/tangram_ui/basicCell/UpImageTitleCell;", "Lcom/disney/wdpro/tangram/structure/StructuralCell;", "Lcom/disney/wdpro/tangram_ui/basicCell/UpImageTitleCellView;", "<init>", "()V", "titleTextView", "Landroid/widget/TextView;", "imageView", "Lcom/disney/wdpro/support/widget/CircleImageView;", "initView", "", "view", "parseCellViewData", "baseData", "Lcom/disney/wdpro/tangram/config/model/BaseData;", "parseCellViewStyle", "simpleStyle", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle;", "unbindView", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class UpImageTitleCell extends StructuralCell<UpImageTitleCellView> {
    private CircleImageView imageView;
    private TextView titleTextView;

    @Override // com.disney.wdpro.tangram.structure.StructuralCell
    public void initView(UpImageTitleCellView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setOnClickListener(this);
        this.titleTextView = (TextView) view.findViewById(R.id.titleTextView);
        this.imageView = (CircleImageView) view.findViewById(R.id.imageView);
    }

    @Override // com.disney.wdpro.tangram.structure.StructuralCell
    public void parseCellViewData(UpImageTitleCellView view, BaseData baseData) {
        Integer height;
        Integer width;
        SimpleStyle.SizeWrap size;
        Map<String, SimpleStyle.LayoutParam> sizesMap;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(baseData, "baseData");
        SimpleStyle simpleStyle = baseData.getSimpleStyle();
        TextView textView = null;
        SimpleStyle.LayoutParam layoutParam = (simpleStyle == null || (size = simpleStyle.getSize()) == null || (sizesMap = size.getSizesMap()) == null) ? null : sizesMap.get(SimpleStyle.StyleParamEnum.KEY_STYLE_IMAGE.getType());
        CircleImageView circleImageView = this.imageView;
        if (circleImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageView");
            circleImageView = null;
        }
        ViewGroup.LayoutParams layoutParams = circleImageView.getLayoutParams();
        int iIntValue = 70;
        int iIntValue2 = (layoutParam == null || (width = layoutParam.getWidth()) == null) ? 70 : width.intValue();
        if (layoutParam != null && (height = layoutParam.getHeight()) != null) {
            iIntValue = height.intValue();
        }
        Style.Companion companion = Style.INSTANCE;
        layoutParams.width = companion.dp2px(iIntValue2 + 8);
        layoutParams.height = companion.dp2px(iIntValue + 8);
        circleImageView.setHasBorder(true);
        circleImageView.setBorderColor(-1);
        circleImageView.setBorderWidth(companion.dp2px(4));
        Glide.with(circleImageView.getContext()).load(baseData.getImage()).into(circleImageView);
        AccessibilityUtil.setAccessibilityDelegate(view, baseData.getTitle(), Button.class.getName());
        TextView textView2 = this.titleTextView;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleTextView");
        } else {
            textView = textView2;
        }
        StructuralCellHelperKt.setTitleStyle(this, textView, baseData);
    }

    @Override // com.disney.wdpro.tangram.structure.StructuralCell
    public void parseCellViewStyle(UpImageTitleCellView view, SimpleStyle simpleStyle) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(simpleStyle, "simpleStyle");
    }

    @Override // com.disney.wdpro.tangram.structure.StructuralCell, com.disney.wdpro.tangram.structure.BaseCell
    public void unbindView(UpImageTitleCellView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.unbindView(view);
        view.setOnClickListener(null);
    }
}
