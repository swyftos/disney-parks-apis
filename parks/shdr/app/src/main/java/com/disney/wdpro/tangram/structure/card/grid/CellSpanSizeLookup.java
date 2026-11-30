package com.disney.wdpro.tangram.structure.card.grid;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.tangram.structure.BaseCell;
import com.disney.wdpro.tangram.util.TangramUtils;
import com.disney.wdpro.tangram.vlayout.layout.GridLayoutHelper;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001:\u0001\rB!\u0012\u0010\u0010\u0002\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0016R\u001e\u0010\u0002\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/tangram/structure/card/grid/CellSpanSizeLookup;", "Lcom/disney/wdpro/tangram/vlayout/layout/GridLayoutHelper$SpanSizeLookup;", "mCells", "", "Lcom/disney/wdpro/tangram/structure/BaseCell;", "mTotalColumn", "", "<init>", "(Ljava/util/List;I)V", "getMCells", "()Ljava/util/List;", "getSpanSize", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "SpanSizeCustomData", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class CellSpanSizeLookup extends GridLayoutHelper.SpanSizeLookup {
    private final List<BaseCell<?>> mCells;
    private final int mTotalColumn;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÂ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÂ\u0003¢\u0006\u0002\u0010\u0013J&\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\u0004\n\u0002\u0010\bR\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0002X\u0083\u0004¢\u0006\u0004\n\u0002\u0010\tR\u0011\u0010\n\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/tangram/structure/card/grid/CellSpanSizeLookup$SpanSizeCustomData;", "", "_displayBlock", "", "_spanSize", "", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Integer;)V", "Ljava/lang/Boolean;", "Ljava/lang/Integer;", "displayBlock", "getDisplayBlock", "()Z", "spanSize", "getSpanSize", "()I", "component1", "()Ljava/lang/Boolean;", "component2", "()Ljava/lang/Integer;", UIProperty.action_type_copy, "(Ljava/lang/Boolean;Ljava/lang/Integer;)Lcom/disney/wdpro/tangram/structure/card/grid/CellSpanSizeLookup$SpanSizeCustomData;", "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "toString", "", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class SpanSizeCustomData {

        @SerializedName("displayBlock")
        private final Boolean _displayBlock;

        @SerializedName("spanSize")
        private final Integer _spanSize;

        /* JADX WARN: Multi-variable type inference failed */
        public SpanSizeCustomData() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public SpanSizeCustomData(Boolean bool, Integer num) {
            this._displayBlock = bool;
            this._spanSize = num;
        }

        public /* synthetic */ SpanSizeCustomData(Boolean bool, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : bool, (i & 2) != 0 ? null : num);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        private final Boolean get_displayBlock() {
            return this._displayBlock;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        private final Integer get_spanSize() {
            return this._spanSize;
        }

        public static /* synthetic */ SpanSizeCustomData copy$default(SpanSizeCustomData spanSizeCustomData, Boolean bool, Integer num, int i, Object obj) {
            if ((i & 1) != 0) {
                bool = spanSizeCustomData._displayBlock;
            }
            if ((i & 2) != 0) {
                num = spanSizeCustomData._spanSize;
            }
            return spanSizeCustomData.copy(bool, num);
        }

        public final SpanSizeCustomData copy(Boolean _displayBlock, Integer _spanSize) {
            return new SpanSizeCustomData(_displayBlock, _spanSize);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SpanSizeCustomData)) {
                return false;
            }
            SpanSizeCustomData spanSizeCustomData = (SpanSizeCustomData) other;
            return Intrinsics.areEqual(this._displayBlock, spanSizeCustomData._displayBlock) && Intrinsics.areEqual(this._spanSize, spanSizeCustomData._spanSize);
        }

        public final boolean getDisplayBlock() {
            Boolean bool = this._displayBlock;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        }

        public final int getSpanSize() {
            Integer num = this._spanSize;
            if (num != null) {
                return num.intValue();
            }
            return 1;
        }

        public int hashCode() {
            Boolean bool = this._displayBlock;
            int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
            Integer num = this._spanSize;
            return iHashCode + (num != null ? num.hashCode() : 0);
        }

        public String toString() {
            return "SpanSizeCustomData(_displayBlock=" + this._displayBlock + ", _spanSize=" + this._spanSize + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CellSpanSizeLookup(List<? extends BaseCell<?>> mCells, int i) {
        Intrinsics.checkNotNullParameter(mCells, "mCells");
        this.mCells = mCells;
        this.mTotalColumn = i;
    }

    protected final List<BaseCell<?>> getMCells() {
        return this.mCells;
    }

    @Override // com.disney.wdpro.tangram.vlayout.layout.GridLayoutHelper.SpanSizeLookup
    public int getSpanSize(int position) {
        int startPosition = position - getStartPosition();
        if (startPosition < 0 || startPosition >= this.mCells.size()) {
            return 0;
        }
        BaseCell<?> baseCell = this.mCells.get(startPosition);
        if (startPosition == 0 && TangramUtils.INSTANCE.isHeaderCell(baseCell.getStringType())) {
            return this.mTotalColumn;
        }
        if (startPosition == this.mCells.size() - 1 && TangramUtils.INSTANCE.isFooterCell(baseCell.getStringType())) {
            return this.mTotalColumn;
        }
        JsonElement customDataJsonElement = baseCell.getBaseData().getCustomDataJsonElement();
        SpanSizeCustomData spanSizeCustomData = (SpanSizeCustomData) (customDataJsonElement == null ? null : TangramUtils.gson.fromJson(customDataJsonElement.toString(), SpanSizeCustomData.class));
        if (spanSizeCustomData != null) {
            return spanSizeCustomData.getDisplayBlock() ? this.mTotalColumn : RangesKt.coerceAtLeast(spanSizeCustomData.getSpanSize(), 1);
        }
        return 1;
    }
}
