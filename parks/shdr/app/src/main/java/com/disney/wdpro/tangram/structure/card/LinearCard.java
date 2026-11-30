package com.disney.wdpro.tangram.structure.card;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.tangram.config.model.SimpleStyle;
import com.disney.wdpro.tangram.dataparser.concrete.Card;
import com.disney.wdpro.tangram.dataparser.concrete.Style;
import com.disney.wdpro.tangram.util.TangramUtils;
import com.disney.wdpro.tangram.vlayout.LayoutHelper;
import com.disney.wdpro.tangram.vlayout.layout.LinearLayoutHelper;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0014J\u0012\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/tangram/structure/card/LinearCard;", "Lcom/disney/wdpro/tangram/dataparser/concrete/Card;", "<init>", "()V", "defaultDivideHeight", "", "getDefaultDivideHeight", "()I", "parseStyle", "", "simpleStyle", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle;", "convertLayoutHelper", "Lcom/disney/wdpro/tangram/vlayout/LayoutHelper;", "oldHelper", "LinearCardData", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class LinearCard extends Card {
    private final int defaultDivideHeight = Style.INSTANCE.dp2px(10.0d);

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J\u001a\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/tangram/structure/card/LinearCard$LinearCardData;", "", "divideHeight", "", "<init>", "(Ljava/lang/Integer;)V", "getDivideHeight", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", UIProperty.action_type_copy, "(Ljava/lang/Integer;)Lcom/disney/wdpro/tangram/structure/card/LinearCard$LinearCardData;", "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "toString", "", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final /* data */ class LinearCardData {

        @SerializedName("divide_height")
        private final Integer divideHeight;

        /* JADX WARN: Multi-variable type inference failed */
        public LinearCardData() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public LinearCardData(Integer num) {
            this.divideHeight = num;
        }

        public /* synthetic */ LinearCardData(Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : num);
        }

        public static /* synthetic */ LinearCardData copy$default(LinearCardData linearCardData, Integer num, int i, Object obj) {
            if ((i & 1) != 0) {
                num = linearCardData.divideHeight;
            }
            return linearCardData.copy(num);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Integer getDivideHeight() {
            return this.divideHeight;
        }

        public final LinearCardData copy(Integer divideHeight) {
            return new LinearCardData(divideHeight);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LinearCardData) && Intrinsics.areEqual(this.divideHeight, ((LinearCardData) other).divideHeight);
        }

        public final Integer getDivideHeight() {
            return this.divideHeight;
        }

        public int hashCode() {
            Integer num = this.divideHeight;
            if (num == null) {
                return 0;
            }
            return num.hashCode();
        }

        public String toString() {
            return "LinearCardData(divideHeight=" + this.divideHeight + ")";
        }
    }

    @Override // com.disney.wdpro.tangram.dataparser.concrete.Card
    public LayoutHelper convertLayoutHelper(LayoutHelper oldHelper) {
        Integer divideHeight;
        LinearLayoutHelper linearLayoutHelper = oldHelper instanceof LinearLayoutHelper ? (LinearLayoutHelper) oldHelper : new LinearLayoutHelper();
        linearLayoutHelper.setItemCount(getMCells().size());
        SimpleStyle simpleStyle = getBaseData().getSimpleStyle();
        Style style = getStyle();
        if (style != null && simpleStyle != null) {
            linearLayoutHelper.setBgColor(style.getBgColor());
            JsonElement customDataJsonElement = getBaseData().getCustomDataJsonElement();
            LinearCardData linearCardData = (LinearCardData) (customDataJsonElement == null ? null : TangramUtils.gson.fromJson(customDataJsonElement.toString(), LinearCardData.class));
            linearLayoutHelper.setDividerHeight((linearCardData == null || (divideHeight = linearCardData.getDivideHeight()) == null) ? getDefaultDivideHeight() : divideHeight.intValue());
            if (!Float.isNaN(style.getAspectRatio())) {
                linearLayoutHelper.setAspectRatio(style.getAspectRatio());
            }
            linearLayoutHelper.setMargin(style.getMargin()[0], style.getMargin()[1], style.getMargin()[2], style.getMargin()[3]);
            linearLayoutHelper.setPadding(style.getPadding()[0], style.getPadding()[1], style.getPadding()[2], style.getPadding()[3]);
        }
        return linearLayoutHelper;
    }

    public int getDefaultDivideHeight() {
        return this.defaultDivideHeight;
    }

    @Override // com.disney.wdpro.tangram.dataparser.concrete.Card
    protected void parseStyle(SimpleStyle simpleStyle) {
        LinearCardStyle linearCardStyle = new LinearCardStyle();
        linearCardStyle.parseWith(simpleStyle);
        setStyle(linearCardStyle);
    }
}
