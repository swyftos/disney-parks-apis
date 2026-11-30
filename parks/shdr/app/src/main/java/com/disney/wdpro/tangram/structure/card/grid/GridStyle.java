package com.disney.wdpro.tangram.structure.card.grid;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.tangram.config.model.SimpleStyle;
import com.disney.wdpro.tangram.dataparser.concrete.Style;
import com.disney.wdpro.tangram.util.TangramUtils;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0014\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001*B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)H\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0014\u0010\f\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013R\u001a\u0010\u0017\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0011\"\u0004\b\u001f\u0010\u0013R\u001a\u0010 \u001a\u00020!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006+"}, d2 = {"Lcom/disney/wdpro/tangram/structure/card/grid/GridStyle;", "Lcom/disney/wdpro/tangram/dataparser/concrete/Style;", "<init>", "()V", "defaultMarginBottom", "", "getDefaultMarginBottom", "()D", "defaultMarginRight", "getDefaultMarginRight", "defaultMarginTop", "getDefaultMarginTop", "defaultMarginLeft", "getDefaultMarginLeft", "vGap", "", "getVGap", "()I", "setVGap", "(I)V", "hGap", "getHGap", "setHGap", "autoExpand", "", "getAutoExpand", "()Z", "setAutoExpand", "(Z)V", UIProperty.type_column, "getColumn", "setColumn", "colsWeight", "", "getColsWeight", "()[F", "setColsWeight", "([F)V", "parseWith", "", "simpleStyle", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle;", "GridStyleData", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GridStyle extends Style {
    private boolean autoExpand;
    private int column;
    private final double defaultMarginTop;
    private int hGap;
    private int vGap;
    private final double defaultMarginBottom = 40.0d;
    private final double defaultMarginRight = 14.0d;
    private final double defaultMarginLeft = 14.0d;
    private float[] colsWeight = new float[0];

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÂ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÂ\u0003¢\u0006\u0002\u0010\u001aJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÂ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÂ\u0003¢\u0006\u0002\u0010\u0018J>\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020\u00052\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\u0003HÖ\u0001J\t\u0010\"\u001a\u00020#HÖ\u0001R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\u0004\n\u0002\u0010\nR\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0002X\u0083\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\u0004\n\u0002\u0010\nR\u0014\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\u0004\n\u0002\u0010\nR\u000e\u0010\f\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\r\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\u0015\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u000f¨\u0006$"}, d2 = {"Lcom/disney/wdpro/tangram/structure/card/grid/GridStyle$GridStyleData;", "", "_column", "", "_autoExpand", "", "_hGap", "_vGap", "<init>", "(Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "Ljava/lang/Boolean;", "defaultGap", UIProperty.type_column, "getColumn", "()I", "autoExpand", "getAutoExpand", "()Z", "hGap", "getHGap", "vGap", "getVGap", "component1", "()Ljava/lang/Integer;", "component2", "()Ljava/lang/Boolean;", "component3", "component4", UIProperty.action_type_copy, "(Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/disney/wdpro/tangram/structure/card/grid/GridStyle$GridStyleData;", "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "toString", "", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class GridStyleData {

        @SerializedName("autoExpand")
        private final Boolean _autoExpand;

        @SerializedName("colmnCount")
        private final Integer _column;

        @SerializedName("hGap")
        private final Integer _hGap;

        @SerializedName("vGap")
        private final Integer _vGap;
        private final int defaultGap;

        public GridStyleData() {
            this(null, null, null, null, 15, null);
        }

        public GridStyleData(Integer num, Boolean bool, Integer num2, Integer num3) {
            this._column = num;
            this._autoExpand = bool;
            this._hGap = num2;
            this._vGap = num3;
            this.defaultGap = Style.INSTANCE.dp2px(8.0d);
        }

        public /* synthetic */ GridStyleData(Integer num, Boolean bool, Integer num2, Integer num3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : bool, (i & 4) != 0 ? null : num2, (i & 8) != 0 ? null : num3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        private final Integer get_column() {
            return this._column;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        private final Boolean get_autoExpand() {
            return this._autoExpand;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        private final Integer get_hGap() {
            return this._hGap;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        private final Integer get_vGap() {
            return this._vGap;
        }

        public static /* synthetic */ GridStyleData copy$default(GridStyleData gridStyleData, Integer num, Boolean bool, Integer num2, Integer num3, int i, Object obj) {
            if ((i & 1) != 0) {
                num = gridStyleData._column;
            }
            if ((i & 2) != 0) {
                bool = gridStyleData._autoExpand;
            }
            if ((i & 4) != 0) {
                num2 = gridStyleData._hGap;
            }
            if ((i & 8) != 0) {
                num3 = gridStyleData._vGap;
            }
            return gridStyleData.copy(num, bool, num2, num3);
        }

        public final GridStyleData copy(Integer _column, Boolean _autoExpand, Integer _hGap, Integer _vGap) {
            return new GridStyleData(_column, _autoExpand, _hGap, _vGap);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GridStyleData)) {
                return false;
            }
            GridStyleData gridStyleData = (GridStyleData) other;
            return Intrinsics.areEqual(this._column, gridStyleData._column) && Intrinsics.areEqual(this._autoExpand, gridStyleData._autoExpand) && Intrinsics.areEqual(this._hGap, gridStyleData._hGap) && Intrinsics.areEqual(this._vGap, gridStyleData._vGap);
        }

        public final boolean getAutoExpand() {
            Boolean bool = this._autoExpand;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        }

        public final int getColumn() {
            Integer num = this._column;
            if (num != null) {
                return num.intValue();
            }
            return 0;
        }

        public final int getHGap() {
            Integer num = this._hGap;
            return num != null ? num.intValue() : this.defaultGap;
        }

        public final int getVGap() {
            Integer num = this._vGap;
            return num != null ? num.intValue() : this.defaultGap;
        }

        public int hashCode() {
            Integer num = this._column;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            Boolean bool = this._autoExpand;
            int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
            Integer num2 = this._hGap;
            int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
            Integer num3 = this._vGap;
            return iHashCode3 + (num3 != null ? num3.hashCode() : 0);
        }

        public String toString() {
            return "GridStyleData(_column=" + this._column + ", _autoExpand=" + this._autoExpand + ", _hGap=" + this._hGap + ", _vGap=" + this._vGap + ")";
        }
    }

    public final boolean getAutoExpand() {
        return this.autoExpand;
    }

    public final float[] getColsWeight() {
        return this.colsWeight;
    }

    public final int getColumn() {
        return this.column;
    }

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

    public final int getHGap() {
        return this.hGap;
    }

    public final int getVGap() {
        return this.vGap;
    }

    @Override // com.disney.wdpro.tangram.dataparser.concrete.Style
    public void parseWith(SimpleStyle simpleStyle) {
        super.parseWith(simpleStyle);
        if (simpleStyle == null) {
            return;
        }
        JsonElement jsonElement = simpleStyle.get_customDataJsonElement();
        GridStyleData gridStyleData = (GridStyleData) (jsonElement == null ? null : TangramUtils.gson.fromJson(jsonElement.toString(), GridStyleData.class));
        if (gridStyleData == null) {
            gridStyleData = new GridStyleData(null, null, null, null, 15, null);
        }
        this.vGap = gridStyleData.getVGap();
        this.hGap = gridStyleData.getHGap();
        this.autoExpand = gridStyleData.getAutoExpand();
        this.column = gridStyleData.getColumn();
    }

    public final void setAutoExpand(boolean z) {
        this.autoExpand = z;
    }

    public final void setColsWeight(float[] fArr) {
        Intrinsics.checkNotNullParameter(fArr, "<set-?>");
        this.colsWeight = fArr;
    }

    public final void setColumn(int i) {
        this.column = i;
    }

    public final void setHGap(int i) {
        this.hGap = i;
    }

    public final void setVGap(int i) {
        this.vGap = i;
    }
}
