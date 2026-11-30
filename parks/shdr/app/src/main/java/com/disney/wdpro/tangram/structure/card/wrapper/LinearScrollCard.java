package com.disney.wdpro.tangram.structure.card.wrapper;

import android.util.Log;
import android.view.View;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.tangram.MVHelper;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram.config.model.SegmentBean;
import com.disney.wdpro.tangram.config.model.SimpleStyle;
import com.disney.wdpro.tangram.dataparser.concrete.Card;
import com.disney.wdpro.tangram.dataparser.concrete.Style;
import com.disney.wdpro.tangram.structure.BaseCell;
import com.disney.wdpro.tangram.structure.cell.BaseWrapperCell;
import com.disney.wdpro.tangram.structure.cell.LinearScrollCell;
import com.disney.wdpro.tangram.util.TangramUtils;
import com.disney.wdpro.tangram.vlayout.LayoutHelper;
import com.disney.wdpro.tangram.vlayout.layout.GridLayoutHelper;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000 \u001d2\u00020\u0001:\u0003\u001b\u001c\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\"\u0010\u0010\u001a\u00020\f2\u0018\u0010\u0011\u001a\u0014\u0012\u000e\u0012\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00140\u0013\u0018\u00010\u0012H\u0016J\u0012\u0010\u0015\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u0012\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/tangram/structure/card/wrapper/LinearScrollCard;", "Lcom/disney/wdpro/tangram/structure/card/wrapper/BaseWrapperCard;", "<init>", "()V", "defaultGaPx", "", "defaultMarginGap", "segment", "Lcom/disney/wdpro/tangram/config/model/SegmentBean;", "linearScrollCell", "Lcom/disney/wdpro/tangram/structure/cell/LinearScrollCell;", "parseWith", "", "segmentBean", "resolver", "Lcom/disney/wdpro/tangram/MVHelper;", "setCells", "cells", "", "Lcom/disney/wdpro/tangram/structure/BaseCell;", "Landroid/view/View;", "parseStyle", "simpleStyle", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle;", "convertLayoutHelper", "Lcom/disney/wdpro/tangram/vlayout/LayoutHelper;", "oldHelper", "LinearScrollCardStyle", "CustomerData", "Companion", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class LinearScrollCard extends BaseWrapperCard {
    private static final String LOG_TAG = "LinearScrollCard";
    private final int defaultGaPx;
    private final int defaultMarginGap;
    private LinearScrollCell linearScrollCell;
    private SegmentBean segment;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÂ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÂ\u0003¢\u0006\u0002\u0010\u000eJ&\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u0011\u0010\b\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\f\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/tangram/structure/card/wrapper/LinearScrollCard$CustomerData;", "", "_columnCount", "", "_random", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "columnCount", "getColumnCount", "()I", "random", "getRandom", "component1", "()Ljava/lang/Integer;", "component2", UIProperty.action_type_copy, "(Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/disney/wdpro/tangram/structure/card/wrapper/LinearScrollCard$CustomerData;", "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "toString", "", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final /* data */ class CustomerData {

        @SerializedName("colmnCount")
        private final Integer _columnCount;

        @SerializedName("random")
        private final Integer _random;

        /* JADX WARN: Multi-variable type inference failed */
        public CustomerData() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public CustomerData(Integer num, Integer num2) {
            this._columnCount = num;
            this._random = num2;
        }

        public /* synthetic */ CustomerData(Integer num, Integer num2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        private final Integer get_columnCount() {
            return this._columnCount;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        private final Integer get_random() {
            return this._random;
        }

        public static /* synthetic */ CustomerData copy$default(CustomerData customerData, Integer num, Integer num2, int i, Object obj) {
            if ((i & 1) != 0) {
                num = customerData._columnCount;
            }
            if ((i & 2) != 0) {
                num2 = customerData._random;
            }
            return customerData.copy(num, num2);
        }

        public final CustomerData copy(Integer _columnCount, Integer _random) {
            return new CustomerData(_columnCount, _random);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CustomerData)) {
                return false;
            }
            CustomerData customerData = (CustomerData) other;
            return Intrinsics.areEqual(this._columnCount, customerData._columnCount) && Intrinsics.areEqual(this._random, customerData._random);
        }

        public final int getColumnCount() {
            Integer num = this._columnCount;
            if (num != null) {
                return num.intValue();
            }
            return 0;
        }

        public final int getRandom() {
            Integer num = this._random;
            if (num != null) {
                return num.intValue();
            }
            return 0;
        }

        public int hashCode() {
            Integer num = this._columnCount;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            Integer num2 = this._random;
            return iHashCode + (num2 != null ? num2.hashCode() : 0);
        }

        public String toString() {
            return "CustomerData(_columnCount=" + this._columnCount + ", _random=" + this._random + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0014\u0010\f\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/tangram/structure/card/wrapper/LinearScrollCard$LinearScrollCardStyle;", "Lcom/disney/wdpro/tangram/dataparser/concrete/Style;", "<init>", "()V", "defaultMarginLeft", "", "getDefaultMarginLeft", "()D", "defaultMarginTop", "getDefaultMarginTop", "defaultMarginRight", "getDefaultMarginRight", "defaultMarginBottom", "getDefaultMarginBottom", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class LinearScrollCardStyle extends Style {
        private final double defaultMarginBottom = 40.0d;
        private final double defaultMarginLeft;
        private final double defaultMarginRight;
        private final double defaultMarginTop;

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
    }

    public LinearScrollCard() {
        Style.Companion companion = Style.INSTANCE;
        this.defaultGaPx = companion.dp2px(8.0d);
        this.defaultMarginGap = companion.dp2px(14.0d);
    }

    @Override // com.disney.wdpro.tangram.dataparser.concrete.Card
    public LayoutHelper convertLayoutHelper(LayoutHelper oldHelper) {
        GridLayoutHelper gridLayoutHelper = new GridLayoutHelper(1, getMCells().size());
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

    /* JADX WARN: Code duplicated, block: B:13:0x0039  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.tangram.dataparser.concrete.Card
    public void parseStyle(SimpleStyle simpleStyle) {
        CustomerData customerData;
        int[] margin;
        int[] margin2;
        SimpleStyle.SizeWrap size;
        SimpleStyle.LayoutParam section;
        SimpleStyle.MarginWrap margin3;
        SimpleStyle.Margin section2;
        Integer horizon;
        setStyle(new LinearScrollCardStyle());
        LinearScrollCardStyle linearScrollCardStyle = new LinearScrollCardStyle();
        linearScrollCardStyle.parseWith(simpleStyle);
        LinearScrollCell linearScrollCell = this.linearScrollCell;
        SegmentBean segmentBean = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        if (linearScrollCell == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linearScrollCell");
            linearScrollCell = null;
        }
        linearScrollCell.setStyle(linearScrollCardStyle);
        if (simpleStyle == null) {
            customerData = new CustomerData(objArr3 == true ? 1 : 0, objArr2 == true ? 1 : 0, 3, objArr == true ? 1 : 0);
        } else {
            JsonElement jsonElement = simpleStyle.get_customDataJsonElement();
            customerData = (CustomerData) (jsonElement == null ? null : TangramUtils.gson.fromJson(jsonElement.toString(), CustomerData.class));
            if (customerData == null) {
                customerData = new CustomerData(objArr3 == true ? 1 : 0, objArr2 == true ? 1 : 0, 3, objArr == true ? 1 : 0);
            }
        }
        linearScrollCell.setMaxRows(1);
        linearScrollCell.setHasIndicator(false);
        linearScrollCell.setHGap((simpleStyle == null || (margin3 = simpleStyle.getMargin()) == null || (section2 = margin3.getSection()) == null || (horizon = section2.getHorizon()) == null) ? 0 : Integer.valueOf(Style.INSTANCE.dp2px(horizon.intValue())).intValue());
        if (linearScrollCell.getHGap() == 0) {
            linearScrollCell.setHGap(this.defaultGaPx);
        }
        linearScrollCell.setMarginGap(this.defaultMarginGap);
        Integer height = (simpleStyle == null || (section = simpleStyle.getSection()) == null) ? null : section.getHeight();
        if (simpleStyle != null && (size = simpleStyle.getSize()) != null) {
            size.getSection();
        }
        double itemWidth = Double.NaN;
        linearScrollCell.setItemHeight(height != null ? Style.INSTANCE.dp2px(height.intValue()) : Double.NaN);
        int columnCount = customerData.getColumnCount();
        if (columnCount > 0) {
            Style style = getStyle();
            int i = (style == null || (margin2 = style.getMargin()) == null) ? 0 : margin2[0];
            Style style2 = getStyle();
            int i2 = (style2 == null || (margin = style2.getMargin()) == null) ? 0 : margin[2];
            double hGap = (linearScrollCell.getHGap() * (columnCount - 1)) + i + i2 + (this.defaultMarginGap * 2);
            SegmentBean segmentBean2 = this.segment;
            if (segmentBean2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("segment");
            } else {
                segmentBean = segmentBean2;
            }
            List<BaseData> items = segmentBean.getItems();
            if ((items != null ? items.size() - 1 : 0) > columnCount) {
                hGap = (linearScrollCell.getHGap() * columnCount) + i + i2 + this.defaultMarginGap;
            }
            itemWidth = TangramUtils.INSTANCE.getItemWidth(columnCount, hGap);
        }
        linearScrollCell.setItemWidth(itemWidth);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.tangram.dataparser.concrete.Card
    public void parseWith(SegmentBean segmentBean, MVHelper resolver) {
        Intrinsics.checkNotNullParameter(segmentBean, "segmentBean");
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        this.segment = segmentBean;
        BaseData baseDataInitByDate = segmentBean.initByDate(segmentBean);
        baseDataInitByDate.setStringType(getStringType() + BaseWrapperCell.SUFFIX_KEY);
        BaseCell<?> baseCellCreateWrapperCell = Card.INSTANCE.createWrapperCell(this, resolver, baseDataInitByDate, getServiceManager());
        Intrinsics.checkNotNull(baseCellCreateWrapperCell, "null cannot be cast to non-null type com.disney.wdpro.tangram.structure.cell.LinearScrollCell");
        this.linearScrollCell = (LinearScrollCell) baseCellCreateWrapperCell;
        super.parseWith(segmentBean, resolver);
        try {
            LinearScrollCell linearScrollCell = this.linearScrollCell;
            if (linearScrollCell == null) {
                Intrinsics.throwUninitializedPropertyAccessException("linearScrollCell");
                linearScrollCell = null;
            }
            LinearScrollCell linearScrollCell2 = this.linearScrollCell;
            if (linearScrollCell2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("linearScrollCell");
                linearScrollCell2 = null;
            }
            resolver.parseCellWrapper(linearScrollCell, linearScrollCell2.getBaseData());
            List<BaseCell<? extends View>> cells = super.getCells();
            if (cells != null && !cells.isEmpty()) {
                LinearScrollCell linearScrollCell3 = this.linearScrollCell;
                if (linearScrollCell3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("linearScrollCell");
                    linearScrollCell3 = null;
                }
                List<BaseCell<? extends View>> cells2 = super.getCells();
                BaseData baseData = super.getBaseData();
                Intrinsics.checkNotNull(baseData, "null cannot be cast to non-null type com.disney.wdpro.tangram.config.model.SegmentBean");
                linearScrollCell3.initWrapper(cells2, (SegmentBean) baseData);
                LinearScrollCell linearScrollCell4 = this.linearScrollCell;
                if (linearScrollCell4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("linearScrollCell");
                    linearScrollCell4 = null;
                }
                super.setCells(CollectionsKt.listOf(linearScrollCell4));
            }
            LinearScrollCell linearScrollCell5 = this.linearScrollCell;
            LinearScrollCell linearScrollCell6 = linearScrollCell5;
            if (linearScrollCell5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("linearScrollCell");
                linearScrollCell6 = 0;
            }
            linearScrollCell6.setMFooter(getMFooter());
            LinearScrollCell linearScrollCell7 = this.linearScrollCell;
            LinearScrollCell linearScrollCell8 = linearScrollCell7;
            if (linearScrollCell7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("linearScrollCell");
                linearScrollCell8 = 0;
            }
            linearScrollCell8.setMHeader(getMHeader());
        } catch (Exception e) {
            Log.getStackTraceString(e);
            super.setCells(null);
        }
    }

    @Override // com.disney.wdpro.tangram.dataparser.concrete.Card
    public void setCells(List<? extends BaseCell<? extends View>> cells) {
        LinearScrollCell linearScrollCell = null;
        if (cells == null || cells.isEmpty()) {
            super.setCells(null);
        } else {
            BaseCell baseCell = (BaseCell) CollectionsKt.firstOrNull((List) cells);
            if (baseCell instanceof LinearScrollCell) {
                LinearScrollCell linearScrollCell2 = this.linearScrollCell;
                if (linearScrollCell2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("linearScrollCell");
                    linearScrollCell2 = null;
                }
                LinearScrollCell linearScrollCell3 = (LinearScrollCell) baseCell;
                linearScrollCell2.setCells(linearScrollCell3.getCells());
                linearScrollCell2.setMHeader(linearScrollCell3.getMHeader());
                linearScrollCell2.setMFooter(linearScrollCell3.getMFooter());
            } else {
                LinearScrollCell linearScrollCell4 = this.linearScrollCell;
                if (linearScrollCell4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("linearScrollCell");
                    linearScrollCell4 = null;
                }
                linearScrollCell4.setCells(cells);
            }
            LinearScrollCell linearScrollCell5 = this.linearScrollCell;
            if (linearScrollCell5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("linearScrollCell");
            } else {
                linearScrollCell = linearScrollCell5;
            }
            super.setCells(CollectionsKt.listOf(linearScrollCell));
        }
        notifyDataChange();
    }
}
