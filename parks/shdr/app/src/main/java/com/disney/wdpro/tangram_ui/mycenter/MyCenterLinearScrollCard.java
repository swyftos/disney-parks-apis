package com.disney.wdpro.tangram_ui.mycenter;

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
import com.disney.wdpro.tangram.structure.card.wrapper.BaseWrapperCard;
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
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000 \u001d2\u00020\u0001:\u0003\u001b\u001c\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\"\u0010\u0010\u001a\u00020\f2\u0018\u0010\u0011\u001a\u0014\u0012\u000e\u0012\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00140\u0013\u0018\u00010\u0012H\u0016J\u0012\u0010\u0015\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u0012\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/tangram_ui/mycenter/MyCenterLinearScrollCard;", "Lcom/disney/wdpro/tangram/structure/card/wrapper/BaseWrapperCard;", "<init>", "()V", "defaultGaPx", "", "defaultMarginGap", "segment", "Lcom/disney/wdpro/tangram/config/model/SegmentBean;", "linearScrollCell", "Lcom/disney/wdpro/tangram_ui/mycenter/MyCenterLinearScrollCell;", "parseWith", "", "segmentBean", "resolver", "Lcom/disney/wdpro/tangram/MVHelper;", "setCells", "cells", "", "Lcom/disney/wdpro/tangram/structure/BaseCell;", "Landroid/view/View;", "parseStyle", "simpleStyle", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle;", "convertLayoutHelper", "Lcom/disney/wdpro/tangram/vlayout/LayoutHelper;", "oldHelper", "LinearScrollCardStyle", "CustomerData", "Companion", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class MyCenterLinearScrollCard extends BaseWrapperCard {
    private static final String LOG_TAG = "LinearScrollCard";
    private final int defaultGaPx;
    private final int defaultMarginGap;
    private MyCenterLinearScrollCell linearScrollCell;
    private SegmentBean segment;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÂ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÂ\u0003¢\u0006\u0002\u0010\u000eJ&\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u0011\u0010\b\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\f\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/tangram_ui/mycenter/MyCenterLinearScrollCard$CustomerData;", "", "_columnCount", "", "_random", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "columnCount", "getColumnCount", "()I", "random", "getRandom", "component1", "()Ljava/lang/Integer;", "component2", UIProperty.action_type_copy, "(Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/disney/wdpro/tangram_ui/mycenter/MyCenterLinearScrollCard$CustomerData;", "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "toString", "", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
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

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0014\u0010\f\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/tangram_ui/mycenter/MyCenterLinearScrollCard$LinearScrollCardStyle;", "Lcom/disney/wdpro/tangram/dataparser/concrete/Style;", "<init>", "()V", "defaultMarginLeft", "", "getDefaultMarginLeft", "()D", "defaultMarginTop", "getDefaultMarginTop", "defaultMarginRight", "getDefaultMarginRight", "defaultMarginBottom", "getDefaultMarginBottom", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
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

    public MyCenterLinearScrollCard() {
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

    /* JADX WARN: Code duplicated, block: B:13:0x0031  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.tangram.dataparser.concrete.Card
    public void parseStyle(SimpleStyle simpleStyle) {
        SimpleStyle.MarginWrap margin;
        SimpleStyle.Margin section;
        Integer horizon;
        LinearScrollCardStyle linearScrollCardStyle = new LinearScrollCardStyle();
        linearScrollCardStyle.parseWith(simpleStyle);
        MyCenterLinearScrollCell myCenterLinearScrollCell = this.linearScrollCell;
        Integer num = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (myCenterLinearScrollCell == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linearScrollCell");
            myCenterLinearScrollCell = null;
        }
        myCenterLinearScrollCell.setStyle(linearScrollCardStyle);
        if (simpleStyle == null) {
            new CustomerData(num, objArr2 == true ? 1 : 0, 3, objArr == true ? 1 : 0);
        } else {
            JsonElement jsonElement = simpleStyle.get_customDataJsonElement();
            if (((CustomerData) (jsonElement == null ? null : TangramUtils.gson.fromJson(jsonElement.toString(), CustomerData.class))) == null) {
                new CustomerData(num, objArr2 == true ? 1 : 0, 3, objArr == true ? 1 : 0);
            }
        }
        myCenterLinearScrollCell.setMaxRows(1);
        int iIntValue = 0;
        myCenterLinearScrollCell.setHasIndicator(false);
        if (simpleStyle != null && (margin = simpleStyle.getMargin()) != null && (section = margin.getSection()) != null && (horizon = section.getHorizon()) != null) {
            iIntValue = Integer.valueOf(Style.INSTANCE.dp2px(horizon.intValue())).intValue();
        }
        myCenterLinearScrollCell.setHGap(iIntValue);
        if (myCenterLinearScrollCell.getHGap() == 0) {
            myCenterLinearScrollCell.setHGap(this.defaultGaPx);
        }
        myCenterLinearScrollCell.setMarginGap(this.defaultMarginGap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.tangram.dataparser.concrete.Card
    public void parseWith(SegmentBean segmentBean, MVHelper resolver) {
        Intrinsics.checkNotNullParameter(segmentBean, "segmentBean");
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        this.segment = segmentBean;
        BaseData baseDataInitByDate = segmentBean.initByDate(segmentBean);
        baseDataInitByDate.setStringType(getStringType() + BaseWrapperCell.SUFFIX_KEY);
        baseDataInitByDate.setTitle(segmentBean.getTitle());
        baseDataInitByDate.setName(segmentBean.getName());
        baseDataInitByDate.setTrackingData(segmentBean.getTrackingData());
        BaseCell<?> baseCellCreateWrapperCell = Card.INSTANCE.createWrapperCell(this, resolver, baseDataInitByDate, getServiceManager());
        Intrinsics.checkNotNull(baseCellCreateWrapperCell, "null cannot be cast to non-null type com.disney.wdpro.tangram_ui.mycenter.MyCenterLinearScrollCell");
        this.linearScrollCell = (MyCenterLinearScrollCell) baseCellCreateWrapperCell;
        super.parseWith(segmentBean, resolver);
        try {
            MyCenterLinearScrollCell myCenterLinearScrollCell = this.linearScrollCell;
            if (myCenterLinearScrollCell == null) {
                Intrinsics.throwUninitializedPropertyAccessException("linearScrollCell");
                myCenterLinearScrollCell = null;
            }
            MyCenterLinearScrollCell myCenterLinearScrollCell2 = this.linearScrollCell;
            if (myCenterLinearScrollCell2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("linearScrollCell");
                myCenterLinearScrollCell2 = null;
            }
            resolver.parseCellWrapper(myCenterLinearScrollCell, myCenterLinearScrollCell2.getBaseData());
            List<BaseCell<? extends View>> cells = super.getCells();
            if (cells != null && !cells.isEmpty()) {
                MyCenterLinearScrollCell myCenterLinearScrollCell3 = this.linearScrollCell;
                if (myCenterLinearScrollCell3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("linearScrollCell");
                    myCenterLinearScrollCell3 = null;
                }
                List<BaseCell<? extends View>> cells2 = super.getCells();
                BaseData baseData = super.getBaseData();
                Intrinsics.checkNotNull(baseData, "null cannot be cast to non-null type com.disney.wdpro.tangram.config.model.SegmentBean");
                myCenterLinearScrollCell3.initWrapper(cells2, (SegmentBean) baseData);
                MyCenterLinearScrollCell myCenterLinearScrollCell4 = this.linearScrollCell;
                if (myCenterLinearScrollCell4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("linearScrollCell");
                    myCenterLinearScrollCell4 = null;
                }
                super.setCells(CollectionsKt.listOf(myCenterLinearScrollCell4));
            }
            MyCenterLinearScrollCell myCenterLinearScrollCell5 = this.linearScrollCell;
            MyCenterLinearScrollCell myCenterLinearScrollCell6 = myCenterLinearScrollCell5;
            if (myCenterLinearScrollCell5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("linearScrollCell");
                myCenterLinearScrollCell6 = 0;
            }
            myCenterLinearScrollCell6.setMFooter(getMFooter());
            MyCenterLinearScrollCell myCenterLinearScrollCell7 = this.linearScrollCell;
            MyCenterLinearScrollCell myCenterLinearScrollCell8 = myCenterLinearScrollCell7;
            if (myCenterLinearScrollCell7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("linearScrollCell");
                myCenterLinearScrollCell8 = 0;
            }
            myCenterLinearScrollCell8.setMHeader(getMHeader());
        } catch (Exception e) {
            Log.getStackTraceString(e);
            super.setCells(null);
        }
    }

    @Override // com.disney.wdpro.tangram.dataparser.concrete.Card
    public void setCells(List<? extends BaseCell<? extends View>> cells) {
        MyCenterLinearScrollCell myCenterLinearScrollCell = null;
        if (cells == null || cells.isEmpty()) {
            super.setCells(null);
        } else {
            BaseCell baseCell = (BaseCell) CollectionsKt.firstOrNull((List) cells);
            if (baseCell instanceof LinearScrollCell) {
                MyCenterLinearScrollCell myCenterLinearScrollCell2 = this.linearScrollCell;
                if (myCenterLinearScrollCell2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("linearScrollCell");
                    myCenterLinearScrollCell2 = null;
                }
                LinearScrollCell linearScrollCell = (LinearScrollCell) baseCell;
                myCenterLinearScrollCell2.setCells(linearScrollCell.getCells());
                myCenterLinearScrollCell2.setMHeader(linearScrollCell.getMHeader());
                myCenterLinearScrollCell2.setMFooter(linearScrollCell.getMFooter());
            } else {
                MyCenterLinearScrollCell myCenterLinearScrollCell3 = this.linearScrollCell;
                if (myCenterLinearScrollCell3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("linearScrollCell");
                    myCenterLinearScrollCell3 = null;
                }
                myCenterLinearScrollCell3.setCells(cells);
            }
            MyCenterLinearScrollCell myCenterLinearScrollCell4 = this.linearScrollCell;
            if (myCenterLinearScrollCell4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("linearScrollCell");
            } else {
                myCenterLinearScrollCell = myCenterLinearScrollCell4;
            }
            super.setCells(CollectionsKt.listOf(myCenterLinearScrollCell));
        }
        notifyDataChange();
    }
}
