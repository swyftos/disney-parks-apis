package com.disney.wdpro.tangram_ui.hotGroup;

import android.widget.Button;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.disney.wdpro.support.util.glide.GlideUtilKt;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram.config.model.SimpleStyle;
import com.disney.wdpro.tangram.dataparser.concrete.Style;
import com.disney.wdpro.tangram.structure.StructuralCell;
import com.disney.wdpro.tangram.structure.StructuralCellHelperKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0002H\u0016J\u0018\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0018\u0010\r\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0002H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/tangram_ui/hotGroup/HotGroupItemCell;", "Lcom/disney/wdpro/tangram/structure/StructuralCell;", "Lcom/disney/wdpro/tangram_ui/hotGroup/HotGroupItemCellView;", "<init>", "()V", "itemRadius", "", "initView", "", "view", "parseCellViewData", "baseData", "Lcom/disney/wdpro/tangram/config/model/BaseData;", "parseCellViewStyle", "simpleStyle", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle;", "unbindView", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HotGroupItemCell extends StructuralCell<HotGroupItemCellView> {
    private final double itemRadius = 12.0d;

    @Override // com.disney.wdpro.tangram.structure.StructuralCell
    public void initView(HotGroupItemCellView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setOnClickListener(this);
    }

    @Override // com.disney.wdpro.tangram.structure.StructuralCell
    public void parseCellViewData(HotGroupItemCellView view, BaseData baseData) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(baseData, "baseData");
        view.getRoundedConstraintLayout().setRound(Style.INSTANCE.dp2px(this.itemRadius));
        GlideUtilKt.loadUriWithDisneyStyle$default(view.getImageView(), baseData.getImage(), null, 2, null);
        StructuralCellHelperKt.setTitleStyle(this, view.getTitleTextView(), baseData);
        AccessibilityUtil.setAccessibilityDelegate(view, baseData.getTitle(), Button.class.getName());
    }

    @Override // com.disney.wdpro.tangram.structure.StructuralCell
    public void parseCellViewStyle(HotGroupItemCellView view, SimpleStyle simpleStyle) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(simpleStyle, "simpleStyle");
    }

    @Override // com.disney.wdpro.tangram.structure.StructuralCell, com.disney.wdpro.tangram.structure.BaseCell
    public void unbindView(HotGroupItemCellView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.unbindView(view);
        view.setOnLongClickListener(null);
    }
}
