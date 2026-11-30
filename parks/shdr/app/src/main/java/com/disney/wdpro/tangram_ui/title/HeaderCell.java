package com.disney.wdpro.tangram_ui.title;

import android.widget.Button;
import android.widget.LinearLayout;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram.config.model.SimpleStyle;
import com.disney.wdpro.tangram.dataparser.concrete.Card;
import com.disney.wdpro.tangram.dataparser.concrete.Style;
import com.disney.wdpro.tangram.structure.StructuralCell;
import com.disney.wdpro.tangram.structure.StructuralCellHelperKt;
import com.disney.wdpro.tangram.structure.card.grid.GridCard;
import com.disney.wdpro.tangram.structure.card.grid.GridStyle;
import com.disney.wdpro.tangram.util.TangramUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0018\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/tangram_ui/title/HeaderCell;", "Lcom/disney/wdpro/tangram/structure/StructuralCell;", "Lcom/disney/wdpro/tangram_ui/title/HeaderCellView;", "<init>", "()V", "initView", "", "view", "parseCellViewData", "baseData", "Lcom/disney/wdpro/tangram/config/model/BaseData;", "parseCellViewStyle", "simpleStyle", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle;", "unbindView", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HeaderCell extends StructuralCell<HeaderCellView> {
    @Override // com.disney.wdpro.tangram.structure.StructuralCell
    public void initView(HeaderCellView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.getSubTitleLayout().setOnClickListener(this);
    }

    @Override // com.disney.wdpro.tangram.structure.StructuralCell
    public void parseCellViewData(HeaderCellView view, BaseData baseData) {
        String subTitle;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(baseData, "baseData");
        String title = baseData.getTitle();
        if ((title == null || StringsKt.isBlank(title)) && ((subTitle = baseData.getSubTitle()) == null || StringsKt.isBlank(subTitle))) {
            view.getCardTitleLayout().setVisibility(8);
            return;
        }
        view.getCardTitleLayout().setVisibility(0);
        StructuralCellHelperKt.setTitleStyle(this, view.getTitle(), baseData);
        StructuralCellHelperKt.setSubTitleStyle(this, view.getSubTitle(), baseData);
        String subTitle2 = baseData.getSubTitle();
        boolean z = subTitle2 == null || StringsKt.isBlank(subTitle2);
        view.getSubTitleLayout().setVisibility(z ? 8 : 0);
        view.getSubTileImage().setVisibility(z ? 8 : 0);
        view.getDividerView().setVisibility(z ? 8 : 0);
        AccessibilityUtil.setAccessibilityDelegate(view.getSubTitle(), Button.class.getName());
    }

    @Override // com.disney.wdpro.tangram.structure.StructuralCell
    public void parseCellViewStyle(HeaderCellView view, SimpleStyle simpleStyle) {
        int vGap;
        Integer right;
        Integer bottom;
        Integer left;
        Integer top;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(simpleStyle, "simpleStyle");
        if (getParentCard() instanceof GridCard) {
            Card parentCard = getParentCard();
            Intrinsics.checkNotNull(parentCard, "null cannot be cast to non-null type com.disney.wdpro.tangram.structure.card.grid.GridCard");
            Style style = ((GridCard) parentCard).getStyle();
            Intrinsics.checkNotNull(style, "null cannot be cast to non-null type com.disney.wdpro.tangram.structure.card.grid.GridStyle");
            vGap = ((GridStyle) style).getVGap();
        } else {
            vGap = 0;
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        SimpleStyle.MarginWrap margin = simpleStyle.getMargin();
        SimpleStyle.Margin section = margin != null ? margin.getSection() : null;
        Style.Companion companion = Style.INSTANCE;
        double dIntValue = TangramUtils.DEFAULT_ZERO_MARGIN;
        layoutParams.topMargin = companion.dp2px((section == null || (top = section.getTop()) == null) ? 0.0d : top.intValue());
        layoutParams.leftMargin = companion.dp2px((section == null || (left = section.getLeft()) == null) ? 0.0d : left.intValue());
        layoutParams.bottomMargin = companion.dp2px((section == null || (bottom = section.getBottom()) == null) ? 18.0d : bottom.intValue()) - vGap;
        if (section != null && (right = section.getRight()) != null) {
            dIntValue = right.intValue();
        }
        layoutParams.rightMargin = companion.dp2px(dIntValue);
        view.setLayoutParams(layoutParams);
    }

    @Override // com.disney.wdpro.tangram.structure.StructuralCell, com.disney.wdpro.tangram.structure.BaseCell
    public void unbindView(HeaderCellView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.unbindView(view);
        view.setOnLongClickListener(null);
    }
}
