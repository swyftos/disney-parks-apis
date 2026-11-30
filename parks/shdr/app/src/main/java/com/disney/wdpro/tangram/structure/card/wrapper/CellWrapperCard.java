package com.disney.wdpro.tangram.structure.card.wrapper;

import android.util.Log;
import android.view.View;
import com.disney.wdpro.tangram.MVHelper;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram.config.model.SegmentBean;
import com.disney.wdpro.tangram.config.model.SimpleStyle;
import com.disney.wdpro.tangram.dataparser.concrete.Card;
import com.disney.wdpro.tangram.dataparser.concrete.Style;
import com.disney.wdpro.tangram.structure.BaseCell;
import com.disney.wdpro.tangram.structure.cell.BaseWrapperCell;
import com.disney.wdpro.tangram.vlayout.LayoutHelper;
import com.disney.wdpro.tangram.vlayout.layout.GridLayoutHelper;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\"\u0010\r\u001a\u00020\b2\u0018\u0010\u000e\u001a\u0014\u0012\u000e\u0012\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00060\u0010\u0018\u00010\u000fH\u0016J\u0012\u0010\u0011\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\u0012\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016R\u0016\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/tangram/structure/card/wrapper/CellWrapperCard;", "Lcom/disney/wdpro/tangram/structure/card/wrapper/BaseWrapperCard;", "<init>", "()V", "cellWrapper", "Lcom/disney/wdpro/tangram/structure/cell/BaseWrapperCell;", "Landroid/view/View;", "parseWith", "", "segmentBean", "Lcom/disney/wdpro/tangram/config/model/SegmentBean;", "resolver", "Lcom/disney/wdpro/tangram/MVHelper;", "setCells", "cells", "", "Lcom/disney/wdpro/tangram/structure/BaseCell;", "parseStyle", "simpleStyle", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle;", "convertLayoutHelper", "Lcom/disney/wdpro/tangram/vlayout/LayoutHelper;", "oldHelper", "Companion", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class CellWrapperCard extends BaseWrapperCard {
    private static final String LOG_TAG = "CellWrapperCard";
    private BaseWrapperCell<? extends View> cellWrapper;

    @Override // com.disney.wdpro.tangram.dataparser.concrete.Card
    public LayoutHelper convertLayoutHelper(LayoutHelper oldHelper) {
        GridLayoutHelper gridLayoutHelper = new GridLayoutHelper(1);
        gridLayoutHelper.setItemCount(getCells().size());
        if (getStyle() != null) {
            Style style = getStyle();
            Intrinsics.checkNotNull(style);
            if (!Float.isNaN(style.getAspectRatio())) {
                Style style2 = getStyle();
                Intrinsics.checkNotNull(style2);
                gridLayoutHelper.setAspectRatio(style2.getAspectRatio());
            }
        }
        return gridLayoutHelper;
    }

    @Override // com.disney.wdpro.tangram.dataparser.concrete.Card
    public void parseStyle(SimpleStyle simpleStyle) {
        BaseWrapperCell<? extends View> baseWrapperCell = this.cellWrapper;
        BaseWrapperCell<? extends View> baseWrapperCell2 = null;
        if (baseWrapperCell == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cellWrapper");
            baseWrapperCell = null;
        }
        Style cardStyle = baseWrapperCell.getCardStyle();
        cardStyle.parseWith(simpleStyle);
        setStyle(cardStyle);
        BaseWrapperCell<? extends View> baseWrapperCell3 = this.cellWrapper;
        if (baseWrapperCell3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cellWrapper");
        } else {
            baseWrapperCell2 = baseWrapperCell3;
        }
        baseWrapperCell2.setStyle(baseWrapperCell2.getNewStyle());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.tangram.dataparser.concrete.Card
    public void parseWith(SegmentBean segmentBean, MVHelper resolver) {
        Intrinsics.checkNotNullParameter(segmentBean, "segmentBean");
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        BaseData baseDataInitByDate = segmentBean.initByDate(segmentBean);
        baseDataInitByDate.setStringType(getStringType() + BaseWrapperCell.SUFFIX_KEY);
        BaseCell<?> baseCellCreateWrapperCell = Card.INSTANCE.createWrapperCell(this, resolver, baseDataInitByDate, getServiceManager());
        Intrinsics.checkNotNull(baseCellCreateWrapperCell, "null cannot be cast to non-null type com.disney.wdpro.tangram.structure.cell.BaseWrapperCell<*>");
        this.cellWrapper = (BaseWrapperCell) baseCellCreateWrapperCell;
        super.parseWith(segmentBean, resolver);
        try {
            List<BaseCell<? extends View>> cells = super.getCells();
            if (cells != null && !cells.isEmpty()) {
                BaseWrapperCell<? extends View> baseWrapperCell = this.cellWrapper;
                if (baseWrapperCell == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cellWrapper");
                    baseWrapperCell = null;
                }
                List<BaseCell<? extends View>> cells2 = super.getCells();
                BaseData baseData = super.getBaseData();
                Intrinsics.checkNotNull(baseData, "null cannot be cast to non-null type com.disney.wdpro.tangram.config.model.SegmentBean");
                baseWrapperCell.initWrapper(cells2, (SegmentBean) baseData);
                BaseWrapperCell<? extends View> baseWrapperCell2 = this.cellWrapper;
                if (baseWrapperCell2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cellWrapper");
                    baseWrapperCell2 = null;
                }
                super.setCells(CollectionsKt.listOf(baseWrapperCell2));
            }
            BaseWrapperCell<? extends View> baseWrapperCell3 = this.cellWrapper;
            BaseWrapperCell baseWrapperCell4 = baseWrapperCell3;
            if (baseWrapperCell3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cellWrapper");
                baseWrapperCell4 = 0;
            }
            baseWrapperCell4.setMFooter(getMFooter());
            BaseWrapperCell<? extends View> baseWrapperCell5 = this.cellWrapper;
            BaseWrapperCell baseWrapperCell6 = baseWrapperCell5;
            if (baseWrapperCell5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cellWrapper");
                baseWrapperCell6 = 0;
            }
            baseWrapperCell6.setMHeader(getMHeader());
        } catch (Exception e) {
            Log.getStackTraceString(e);
            super.setCells(null);
        }
    }

    @Override // com.disney.wdpro.tangram.dataparser.concrete.Card
    public void setCells(List<? extends BaseCell<? extends View>> cells) {
        List<? extends BaseCell<? extends View>> list = cells;
        BaseWrapperCell<? extends View> baseWrapperCell = null;
        if (list == null || list.isEmpty()) {
            super.setCells(null);
        } else {
            BaseWrapperCell<? extends View> baseWrapperCell2 = this.cellWrapper;
            if (baseWrapperCell2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cellWrapper");
                baseWrapperCell2 = null;
            }
            baseWrapperCell2.setCells(cells);
            BaseWrapperCell<? extends View> baseWrapperCell3 = this.cellWrapper;
            if (baseWrapperCell3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cellWrapper");
            } else {
                baseWrapperCell = baseWrapperCell3;
            }
            super.setCells(CollectionsKt.listOf(baseWrapperCell));
        }
        notifyDataChange();
    }
}
