package com.disney.wdpro.tangram_ui.basicCell;

import androidx.appcompat.widget.AppCompatTextView;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram.config.model.SimpleStyle;
import com.disney.wdpro.tangram.structure.StructuralCell;
import com.disney.wdpro.tangram.structure.StructuralCellHelperKt;
import com.disney.wdpro.tangram.util.TangramUtils;
import com.disney.wdpro.tangram_ui.R;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0002H\u0016J\u0018\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0018\u0010\u0011\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0013H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/tangram_ui/basicCell/GeneralTextCell;", "Lcom/disney/wdpro/tangram/structure/StructuralCell;", "Lcom/disney/wdpro/tangram_ui/basicCell/GeneralTextView;", "<init>", "()V", "generalTextView", "Landroidx/appcompat/widget/AppCompatTextView;", "initView", "", "view", "parseCellViewData", "baseData", "Lcom/disney/wdpro/tangram/config/model/BaseData;", "getGravityForTextView", "", "gravityStr", "", "parseCellViewStyle", "simpleStyle", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle;", "CustomData", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GeneralTextCell extends StructuralCell<GeneralTextView> {
    private AppCompatTextView generalTextView;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u0015\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/tangram_ui/basicCell/GeneralTextCell$CustomData;", "", "_alignment", "", "<init>", "(Ljava/lang/String;)V", "getAlignment", "getGetAlignment", "()Ljava/lang/String;", "component1", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final /* data */ class CustomData {

        @SerializedName("alignment")
        private final String _alignment;

        /* JADX WARN: Multi-variable type inference failed */
        public CustomData() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public CustomData(String str) {
            this._alignment = str;
        }

        public /* synthetic */ CustomData(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        private final String get_alignment() {
            return this._alignment;
        }

        public static /* synthetic */ CustomData copy$default(CustomData customData, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = customData._alignment;
            }
            return customData.copy(str);
        }

        public final CustomData copy(String _alignment) {
            return new CustomData(_alignment);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CustomData) && Intrinsics.areEqual(this._alignment, ((CustomData) other)._alignment);
        }

        public final String getGetAlignment() {
            return this._alignment;
        }

        public int hashCode() {
            String str = this._alignment;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return "CustomData(_alignment=" + this._alignment + ")";
        }
    }

    private final int getGravityForTextView(String gravityStr) {
        if (Intrinsics.areEqual(gravityStr, "center")) {
            return 17;
        }
        return Intrinsics.areEqual(gravityStr, "right") ? 5 : 3;
    }

    @Override // com.disney.wdpro.tangram.structure.StructuralCell
    public void initView(GeneralTextView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.generalTextView = (AppCompatTextView) view.findViewById(R.id.generalTextView);
    }

    @Override // com.disney.wdpro.tangram.structure.StructuralCell
    public void parseCellViewData(GeneralTextView view, BaseData baseData) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(baseData, "baseData");
        AppCompatTextView appCompatTextView = this.generalTextView;
        if (appCompatTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("generalTextView");
            appCompatTextView = null;
        }
        StructuralCellHelperKt.setTextStyle(this, appCompatTextView, baseData);
        JsonElement customDataJsonElement = baseData.getCustomDataJsonElement();
        CustomData customData = (CustomData) (customDataJsonElement == null ? null : TangramUtils.gson.fromJson(customDataJsonElement.toString(), CustomData.class));
        AppCompatTextView appCompatTextView2 = this.generalTextView;
        if (appCompatTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("generalTextView");
            appCompatTextView2 = null;
        }
        String getAlignment = customData != null ? customData.getGetAlignment() : null;
        Intrinsics.checkNotNull(getAlignment);
        appCompatTextView2.setGravity(getGravityForTextView(getAlignment));
    }

    @Override // com.disney.wdpro.tangram.structure.StructuralCell
    public void parseCellViewStyle(GeneralTextView view, SimpleStyle simpleStyle) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(simpleStyle, "simpleStyle");
    }
}
