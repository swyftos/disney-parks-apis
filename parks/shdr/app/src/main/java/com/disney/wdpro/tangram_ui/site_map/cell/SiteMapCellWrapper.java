package com.disney.wdpro.tangram_ui.site_map.cell;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.util.DensityUtils;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram.config.model.SegmentBean;
import com.disney.wdpro.tangram.config.model.SimpleStyle;
import com.disney.wdpro.tangram.dataparser.concrete.Style;
import com.disney.wdpro.tangram.structure.BaseCell;
import com.disney.wdpro.tangram.util.TangramUtils;
import com.disney.wdpro.tangram_ui.basicCell.BaseCompositeCellWrapper;
import com.disney.wdpro.tangram_ui.site_map.adapter.SiteMapItemAdapter;
import com.disney.wdpro.tangram_ui.site_map.utils.GridSpacingItemDecoration;
import com.disney.wdpro.tangram_ui.site_map.view.SiteMapCellView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/tangram_ui/site_map/cell/SiteMapCellWrapper;", "Lcom/disney/wdpro/tangram_ui/basicCell/BaseCompositeCellWrapper;", "Lcom/disney/wdpro/tangram_ui/site_map/view/SiteMapCellView;", "<init>", "()V", "initWrapperView", "", "wrapperView", "cardData", "Lcom/disney/wdpro/tangram/config/model/SegmentBean;", "getCardStyle", "Lcom/disney/wdpro/tangram/dataparser/concrete/Style;", "SiteMapCellStyle", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SiteMapCellWrapper extends BaseCompositeCellWrapper<SiteMapCellView> {

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0014\u0010\f\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/tangram_ui/site_map/cell/SiteMapCellWrapper$SiteMapCellStyle;", "Lcom/disney/wdpro/tangram/dataparser/concrete/Style;", "<init>", "()V", "defaultMarginTop", "", "getDefaultMarginTop", "()D", "defaultMarginLeft", "getDefaultMarginLeft", "defaultMarginRight", "getDefaultMarginRight", "defaultMarginBottom", "getDefaultMarginBottom", "parseWith", "", "simpleStyle", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle;", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class SiteMapCellStyle extends Style {
        private final double defaultMarginTop;
        private final double defaultMarginLeft = 4.0d;
        private final double defaultMarginRight = 4.0d;
        private final double defaultMarginBottom = 2.0d;

        @Override // com.disney.wdpro.tangram.dataparser.concrete.Style
        public double getDefaultMarginBottom() {
            return this.defaultMarginBottom;
        }

        @Override // com.disney.wdpro.tangram.dataparser.concrete.Style
        public double getDefaultMarginLeft() {
            return this.defaultMarginLeft;
        }

        @Override // com.disney.wdpro.tangram.dataparser.concrete.Style
        public double getDefaultMarginRight() {
            return this.defaultMarginRight;
        }

        @Override // com.disney.wdpro.tangram.dataparser.concrete.Style
        public double getDefaultMarginTop() {
            return this.defaultMarginTop;
        }

        @Override // com.disney.wdpro.tangram.dataparser.concrete.Style
        public void parseWith(SimpleStyle simpleStyle) {
            SimpleStyle.StyleBean styleBean;
            SimpleStyle.Layout layout;
            SimpleStyle.MarginWrap margin;
            SimpleStyle.Margin section;
            if (simpleStyle != null && (styleBean = simpleStyle.getStyleBean()) != null && (layout = styleBean.getLayout()) != null && (margin = layout.getMargin()) != null && (section = margin.getSection()) != null) {
                section.setBottom(0);
            }
            super.parseWith(simpleStyle);
        }
    }

    @Override // com.disney.wdpro.tangram_ui.basicCell.BaseCompositeCellWrapper, com.disney.wdpro.tangram.structure.cell.BaseCompositeCell, com.disney.wdpro.tangram.structure.cell.CardAgency
    public Style getCardStyle() {
        return new SiteMapCellStyle();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.disney.wdpro.tangram.structure.cell.BaseCompositeCell
    public void initWrapperView(SiteMapCellView wrapperView, SegmentBean cardData) {
        Intrinsics.checkNotNullParameter(wrapperView, "wrapperView");
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = cardData.getItems();
        List<BaseData> items = cardData.getItems();
        if (items != null && items.size() > 0 && TangramUtils.INSTANCE.isHeaderCell(items.get(0).getStringType())) {
            wrapperView.getViewBinding().itemTitle.setText(items.get(0).getTitle());
            List list = (List) ref$ObjectRef.element;
            if (list != null && list.size() > 0) {
                ref$ObjectRef.element = list.subList(1, list.size());
            }
        }
        DensityUtils densityUtils = DensityUtils.INSTANCE;
        Context context = wrapperView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        GridSpacingItemDecoration gridSpacingItemDecoration = new GridSpacingItemDecoration(4, densityUtils.dipToPx(context, 16.0f), false);
        RecyclerView recyclerView = wrapperView.getViewBinding().itemRecyclerView;
        final GridLayoutManager gridLayoutManager = new GridLayoutManager(wrapperView.getContext(), 4);
        recyclerView.setLayoutManager(gridLayoutManager);
        int itemDecorationCount = recyclerView.getItemDecorationCount();
        for (int i = 0; i < itemDecorationCount; i++) {
            recyclerView.removeItemDecorationAt(i);
        }
        recyclerView.addItemDecoration(gridSpacingItemDecoration);
        SiteMapItemAdapter siteMapItemAdapter = new SiteMapItemAdapter((List) ref$ObjectRef.element);
        recyclerView.setAdapter(siteMapItemAdapter);
        siteMapItemAdapter.setOnItemClickListener(new SiteMapItemAdapter.SiteMapItemClickListener() { // from class: com.disney.wdpro.tangram_ui.site_map.cell.SiteMapCellWrapper$initWrapperView$2$1
            @Override // com.disney.wdpro.tangram_ui.site_map.adapter.SiteMapItemAdapter.SiteMapItemClickListener
            public void itemOnClick(int position) {
                View viewFindViewByPosition = gridLayoutManager.findViewByPosition(position);
                if (viewFindViewByPosition != null) {
                    SiteMapCellWrapper siteMapCellWrapper = this;
                    List list2 = (List) ref$ObjectRef.element;
                    BaseCell.handleClickAndTrackEvents$default(siteMapCellWrapper, viewFindViewByPosition, list2 != null ? (BaseData) list2.get(position) : null, 0, 4, null);
                }
            }
        });
    }
}
