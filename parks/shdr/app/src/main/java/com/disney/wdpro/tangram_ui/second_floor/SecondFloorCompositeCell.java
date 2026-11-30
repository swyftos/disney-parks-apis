package com.disney.wdpro.tangram_ui.second_floor;

import android.view.View;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.tangram.BaseTangramEngine;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram.config.model.SegmentBean;
import com.disney.wdpro.tangram.config.viewModel.TangramViewModel;
import com.disney.wdpro.tangram.dataparser.concrete.Style;
import com.disney.wdpro.tangram_ui.basicCell.BaseCompositeCellWrapper;
import com.google.gson.annotations.SerializedName;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0010\u0011B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0018\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/tangram_ui/second_floor/SecondFloorCompositeCell;", "Lcom/disney/wdpro/tangram_ui/basicCell/BaseCompositeCellWrapper;", "Landroid/view/View;", "<init>", "()V", "cardData", "Lcom/disney/wdpro/tangram/config/model/SegmentBean;", "initWrapperView", "", "wrapperView", "parseCellViewData", "view", "baseData", "Lcom/disney/wdpro/tangram/config/model/BaseData;", "getCardStyle", "Lcom/disney/wdpro/tangram/dataparser/concrete/Style;", "SecondFloorStyle", "CustomSecondFlowData", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SecondFloorCompositeCell extends BaseCompositeCellWrapper<View> {
    private SegmentBean cardData;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÂ\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÂ\u0003J&\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\u0004\n\u0002\u0010\bR\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\t\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\f\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/tangram_ui/second_floor/SecondFloorCompositeCell$CustomSecondFlowData;", "", "_timeInterval", "", "_modeSelection", "", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;)V", "Ljava/lang/Integer;", "getTimeInterval", "getGetTimeInterval", "()Ljava/lang/Integer;", "modeSelection", "getModeSelection", "()Ljava/lang/String;", "component1", "component2", UIProperty.action_type_copy, "(Ljava/lang/Integer;Ljava/lang/String;)Lcom/disney/wdpro/tangram_ui/second_floor/SecondFloorCompositeCell$CustomSecondFlowData;", "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "toString", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class CustomSecondFlowData {

        @SerializedName("modeSelection")
        private final String _modeSelection;

        @SerializedName("timeInterval")
        private final Integer _timeInterval;

        /* JADX WARN: Multi-variable type inference failed */
        public CustomSecondFlowData() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public CustomSecondFlowData(Integer num, String str) {
            this._timeInterval = num;
            this._modeSelection = str;
        }

        public /* synthetic */ CustomSecondFlowData(Integer num, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        private final Integer get_timeInterval() {
            return this._timeInterval;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        private final String get_modeSelection() {
            return this._modeSelection;
        }

        public static /* synthetic */ CustomSecondFlowData copy$default(CustomSecondFlowData customSecondFlowData, Integer num, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                num = customSecondFlowData._timeInterval;
            }
            if ((i & 2) != 0) {
                str = customSecondFlowData._modeSelection;
            }
            return customSecondFlowData.copy(num, str);
        }

        public final CustomSecondFlowData copy(Integer _timeInterval, String _modeSelection) {
            return new CustomSecondFlowData(_timeInterval, _modeSelection);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CustomSecondFlowData)) {
                return false;
            }
            CustomSecondFlowData customSecondFlowData = (CustomSecondFlowData) other;
            return Intrinsics.areEqual(this._timeInterval, customSecondFlowData._timeInterval) && Intrinsics.areEqual(this._modeSelection, customSecondFlowData._modeSelection);
        }

        public final Integer getGetTimeInterval() {
            return this._timeInterval;
        }

        public final String getModeSelection() {
            return this._modeSelection;
        }

        public int hashCode() {
            Integer num = this._timeInterval;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            String str = this._modeSelection;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        public String toString() {
            return "CustomSecondFlowData(_timeInterval=" + this._timeInterval + ", _modeSelection=" + this._modeSelection + ")";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/tangram_ui/second_floor/SecondFloorCompositeCell$SecondFloorStyle;", "Lcom/disney/wdpro/tangram/dataparser/concrete/Style;", "<init>", "()V", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class SecondFloorStyle extends Style {
    }

    @Override // com.disney.wdpro.tangram_ui.basicCell.BaseCompositeCellWrapper, com.disney.wdpro.tangram.structure.cell.BaseCompositeCell, com.disney.wdpro.tangram.structure.cell.CardAgency
    public Style getCardStyle() {
        return new SecondFloorStyle();
    }

    @Override // com.disney.wdpro.tangram.structure.cell.BaseCompositeCell
    public void initWrapperView(View wrapperView, SegmentBean cardData) {
        Intrinsics.checkNotNullParameter(wrapperView, "wrapperView");
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        this.cardData = cardData;
    }

    @Override // com.disney.wdpro.tangram.structure.cell.BaseCompositeCell, com.disney.wdpro.tangram.structure.StructuralCell
    public void parseCellViewData(View view, BaseData baseData) {
        List<BaseData> items;
        TangramViewModel viewModel;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(baseData, "baseData");
        super.parseCellViewData(view, baseData);
        SegmentBean segmentBean = this.cardData;
        if (segmentBean == null || (items = segmentBean.getItems()) == null || items.isEmpty()) {
            return;
        }
        baseData.setRouter(items.get(0).getRouter());
        baseData.setBackground(items.get(0).getBackground());
        baseData.setImage(items.get(0).getImage());
        baseData.setTitle(items.get(0).getTitle());
        baseData.setText(items.get(0).getText());
        BaseTangramEngine<?, ?> engine = getEngine();
        if (engine == null || (viewModel = engine.getViewModel()) == null) {
            return;
        }
        viewModel.setBaseData(baseData);
    }
}
