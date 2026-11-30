package com.disney.wdpro.tangram_ui.site_map.cell;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.tangram.BaseTangramEngine;
import com.disney.wdpro.tangram.TangramEngine;
import com.disney.wdpro.tangram.config.model.SegmentBean;
import com.disney.wdpro.tangram.config.model.SimpleStyle;
import com.disney.wdpro.tangram.config.viewModel.TangramViewModel;
import com.disney.wdpro.tangram.dataparser.concrete.Style;
import com.disney.wdpro.tangram_ui.basicCell.BaseCompositeCellWrapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/tangram_ui/site_map/cell/TabLayoutCellWrapper;", "Lcom/disney/wdpro/tangram_ui/basicCell/BaseCompositeCellWrapper;", "Landroid/view/View;", "<init>", "()V", "initWrapperView", "", "wrapperView", "cardData", "Lcom/disney/wdpro/tangram/config/model/SegmentBean;", "getCardStyle", "Lcom/disney/wdpro/tangram/dataparser/concrete/Style;", "SiteMapCellStyle", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TabLayoutCellWrapper extends BaseCompositeCellWrapper<View> {

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/tangram_ui/site_map/cell/TabLayoutCellWrapper$SiteMapCellStyle;", "Lcom/disney/wdpro/tangram/dataparser/concrete/Style;", "<init>", "()V", "parseWith", "", "simpleStyle", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle;", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class SiteMapCellStyle extends Style {
        @Override // com.disney.wdpro.tangram.dataparser.concrete.Style
        public void parseWith(SimpleStyle simpleStyle) {
            SimpleStyle.StyleBean styleBean;
            SimpleStyle.Layout layout;
            SimpleStyle.MarginWrap margin;
            SimpleStyle.Margin section;
            if (simpleStyle != null && (styleBean = simpleStyle.getStyleBean()) != null && (layout = styleBean.getLayout()) != null && (margin = layout.getMargin()) != null && (section = margin.getSection()) != null) {
                section.setBottom(10);
            }
            super.parseWith(simpleStyle);
        }
    }

    @Override // com.disney.wdpro.tangram_ui.basicCell.BaseCompositeCellWrapper, com.disney.wdpro.tangram.structure.cell.BaseCompositeCell, com.disney.wdpro.tangram.structure.cell.CardAgency
    public Style getCardStyle() {
        return new SiteMapCellStyle();
    }

    @Override // com.disney.wdpro.tangram.structure.cell.BaseCompositeCell
    public void initWrapperView(View wrapperView, SegmentBean cardData) {
        BaseTangramEngine<?, ?> engine;
        TangramViewModel viewModel;
        Intrinsics.checkNotNullParameter(wrapperView, "wrapperView");
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        BaseTangramEngine<?, ?> engine2 = getEngine();
        Intrinsics.checkNotNull(engine2, "null cannot be cast to non-null type com.disney.wdpro.tangram.TangramEngine");
        RecyclerView contentView = ((TangramEngine) engine2).getContentView();
        if (contentView == null || contentView.getScrollState() != 0 || (engine = getEngine()) == null || (viewModel = engine.getViewModel()) == null) {
            return;
        }
        viewModel.setSiteMapTabData(cardData);
    }
}
