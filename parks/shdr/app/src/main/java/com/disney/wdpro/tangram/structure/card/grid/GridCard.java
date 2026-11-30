package com.disney.wdpro.tangram.structure.card.grid;

import com.disney.wdpro.tangram.config.model.SimpleStyle;
import com.disney.wdpro.tangram.dataparser.concrete.Card;
import com.disney.wdpro.tangram.dataparser.concrete.Style;
import com.disney.wdpro.tangram.util.TangramUtils;
import com.disney.wdpro.tangram.vlayout.LayoutHelper;
import com.disney.wdpro.tangram.vlayout.layout.RangeGridLayoutHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0013\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0014J\b\u0010\u0013\u001a\u00020\u0011H\u0002J\u0014\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/tangram/structure/card/grid/GridCard;", "Lcom/disney/wdpro/tangram/dataparser/concrete/Card;", "mColumn", "", "<init>", "(I)V", "gridHelper", "Lcom/disney/wdpro/tangram/vlayout/layout/RangeGridLayoutHelper;", "getGridHelper", "()Lcom/disney/wdpro/tangram/vlayout/layout/RangeGridLayoutHelper;", "setGridHelper", "(Lcom/disney/wdpro/tangram/vlayout/layout/RangeGridLayoutHelper;)V", "parseStyle", "", "simpleStyle", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle;", "isValid", "", "()Z", "isValidCard", "convertLayoutHelper", "Lcom/disney/wdpro/tangram/vlayout/LayoutHelper;", "oldHelper", "Companion", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class GridCard extends Card {
    private static final String TAG = "GridCard";
    protected RangeGridLayoutHelper gridHelper;
    private int mColumn;

    public GridCard() {
        this(0, 1, null);
    }

    public GridCard(int i) {
        this.mColumn = i;
    }

    public /* synthetic */ GridCard(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i);
    }

    private final boolean isValidCard() {
        if (getMCells().isEmpty() || !TangramUtils.INSTANCE.isHeaderCell(getMCells().get(0).getStringType())) {
            return getMCells().size() > 0;
        }
        return getMCells().size() > 1;
    }

    @Override // com.disney.wdpro.tangram.dataparser.concrete.Card
    public LayoutHelper convertLayoutHelper(LayoutHelper oldHelper) {
        setGridHelper(new RangeGridLayoutHelper(this.mColumn, getMCells().size()));
        if (getStyle() instanceof GridStyle) {
            Style style = getStyle();
            Intrinsics.checkNotNull(style, "null cannot be cast to non-null type com.disney.wdpro.tangram.structure.card.grid.GridStyle");
            GridStyle gridStyle = (GridStyle) style;
            int column = this.mColumn;
            if (gridStyle.getColumn() > 0) {
                column = gridStyle.getColumn();
                getGridHelper().setSpanCount(gridStyle.getColumn());
            }
            getGridHelper().setVGap(gridStyle.getVGap());
            getGridHelper().setHGap(gridStyle.getHGap());
            getGridHelper().setAutoExpand(gridStyle.getAutoExpand());
            getGridHelper().setSpanSizeLookup(new CellSpanSizeLookup(getMCells(), column));
            gridStyle.getColsWeight();
            if (!(gridStyle.getColsWeight().length == 0)) {
                getGridHelper().setWeights(gridStyle.getColsWeight());
            }
            if (!Float.isNaN(gridStyle.getAspectRatio())) {
                getGridHelper().setAspectRatio(gridStyle.getAspectRatio());
            }
        }
        getGridHelper().getRootRangeStyle().onClearChildMap();
        return getGridHelper();
    }

    protected final RangeGridLayoutHelper getGridHelper() {
        RangeGridLayoutHelper rangeGridLayoutHelper = this.gridHelper;
        if (rangeGridLayoutHelper != null) {
            return rangeGridLayoutHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("gridHelper");
        return null;
    }

    @Override // com.disney.wdpro.tangram.dataparser.concrete.Card
    public boolean isValid() {
        if (!super.isValid()) {
            return false;
        }
        if (this.mColumn <= 0) {
            if (!(getStyle() instanceof GridStyle)) {
                return false;
            }
            Style style = getStyle();
            Intrinsics.checkNotNull(style, "null cannot be cast to non-null type com.disney.wdpro.tangram.structure.card.grid.GridStyle");
            if (((GridStyle) style).getColumn() <= 0) {
                return false;
            }
        }
        return isValidCard();
    }

    @Override // com.disney.wdpro.tangram.dataparser.concrete.Card
    protected void parseStyle(SimpleStyle simpleStyle) {
        GridStyle gridStyle = new GridStyle();
        gridStyle.parseWith(simpleStyle);
        setStyle(gridStyle);
        if (gridStyle.getColumn() > 0) {
            this.mColumn = gridStyle.getColumn();
        }
    }

    protected final void setGridHelper(RangeGridLayoutHelper rangeGridLayoutHelper) {
        Intrinsics.checkNotNullParameter(rangeGridLayoutHelper, "<set-?>");
        this.gridHelper = rangeGridLayoutHelper;
    }
}
