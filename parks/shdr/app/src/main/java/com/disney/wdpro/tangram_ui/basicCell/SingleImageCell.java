package com.disney.wdpro.tangram_ui.basicCell;

import android.view.ViewGroup;
import com.bumptech.glide.Glide;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.support.R;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram.config.model.SimpleStyle;
import com.disney.wdpro.tangram.structure.StructuralCell;
import com.disney.wdpro.tangram.util.TangramUtils;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0018\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\rH\u0016J(\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\rH\u0002J\u0010\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/tangram_ui/basicCell/SingleImageCell;", "Lcom/disney/wdpro/tangram/structure/StructuralCell;", "Lcom/disney/wdpro/tangram_ui/basicCell/SingleImageCellView;", "<init>", "()V", "initView", "", "view", "parseCellViewStyle", "simpleStyle", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle;", "parseCellViewData", "baseData", "Lcom/disney/wdpro/tangram/config/model/BaseData;", "setImageViewSize", "imageWidth", "", "imageHeight", "unbindView", "CustomData", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SingleImageCell extends StructuralCell<SingleImageCellView> {

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÂ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÂ\u0003¢\u0006\u0002\u0010\u000bJ&\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0083\u000e¢\u0006\u0004\n\u0002\u0010\u0007R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0083\u000e¢\u0006\u0004\n\u0002\u0010\u0007R(\u0010\t\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u00038F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR(\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u00038F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/tangram_ui/basicCell/SingleImageCell$CustomData;", "", "_width", "", "_height", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "Ljava/lang/Integer;", UIProperty.action_value, UIProperty.width, "getWidth", "()Ljava/lang/Integer;", "setWidth", "(Ljava/lang/Integer;)V", UIProperty.height, "getHeight", "setHeight", "component1", "component2", UIProperty.action_type_copy, "(Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/disney/wdpro/tangram_ui/basicCell/SingleImageCell$CustomData;", "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "toString", "", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class CustomData {

        @SerializedName(UIProperty.height)
        private Integer _height;

        @SerializedName(UIProperty.width)
        private Integer _width;

        /* JADX WARN: Multi-variable type inference failed */
        public CustomData() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public CustomData(Integer num, Integer num2) {
            this._width = num;
            this._height = num2;
        }

        public /* synthetic */ CustomData(Integer num, Integer num2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        private final Integer get_width() {
            return this._width;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        private final Integer get_height() {
            return this._height;
        }

        public static /* synthetic */ CustomData copy$default(CustomData customData, Integer num, Integer num2, int i, Object obj) {
            if ((i & 1) != 0) {
                num = customData._width;
            }
            if ((i & 2) != 0) {
                num2 = customData._height;
            }
            return customData.copy(num, num2);
        }

        public final CustomData copy(Integer _width, Integer _height) {
            return new CustomData(_width, _height);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CustomData)) {
                return false;
            }
            CustomData customData = (CustomData) other;
            return Intrinsics.areEqual(this._width, customData._width) && Intrinsics.areEqual(this._height, customData._height);
        }

        public final Integer getHeight() {
            return this._height;
        }

        public final Integer getWidth() {
            return this._width;
        }

        public int hashCode() {
            Integer num = this._width;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            Integer num2 = this._height;
            return iHashCode + (num2 != null ? num2.hashCode() : 0);
        }

        public final void setHeight(Integer num) {
            this._height = num;
        }

        public final void setWidth(Integer num) {
            this._width = num;
        }

        public String toString() {
            return "CustomData(_width=" + this._width + ", _height=" + this._height + ")";
        }
    }

    private final void setImageViewSize(int imageWidth, int imageHeight, SingleImageCellView view, BaseData baseData) {
        int i = view.getResources().getDisplayMetrics().widthPixels;
        int i2 = (int) ((i / imageWidth) * imageHeight);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = i2;
        view.setLayoutParams(layoutParams);
        Glide.with(view.getContext()).load(baseData.getImage()).override(i, i2).placeholder(R.drawable.image_mulan_placeholder_loading).error(R.drawable.image_mulan_placeholder_error).into(view.getSingleImage());
    }

    @Override // com.disney.wdpro.tangram.structure.StructuralCell
    public void initView(SingleImageCellView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setOnClickListener(this);
    }

    @Override // com.disney.wdpro.tangram.structure.StructuralCell
    public void parseCellViewData(SingleImageCellView view, BaseData baseData) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(baseData, "baseData");
        viewAccessibilitySelect(view, baseData);
        handleViewForAccessibilityConfig(view.getSingleImage(), baseData);
        JsonElement customDataJsonElement = baseData.getCustomDataJsonElement();
        CustomData customData = (CustomData) (customDataJsonElement == null ? null : TangramUtils.gson.fromJson(customDataJsonElement.toString(), CustomData.class));
        Integer width = customData != null ? customData.getWidth() : null;
        Intrinsics.checkNotNull(width);
        int iIntValue = width.intValue();
        Integer height = customData.getHeight();
        Intrinsics.checkNotNull(height);
        setImageViewSize(iIntValue, height.intValue(), view, baseData);
    }

    @Override // com.disney.wdpro.tangram.structure.StructuralCell
    public void parseCellViewStyle(SingleImageCellView view, SimpleStyle simpleStyle) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(simpleStyle, "simpleStyle");
    }

    @Override // com.disney.wdpro.tangram.structure.StructuralCell, com.disney.wdpro.tangram.structure.BaseCell
    public void unbindView(SingleImageCellView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.unbindView(view);
        view.setOnClickListener(null);
    }
}
