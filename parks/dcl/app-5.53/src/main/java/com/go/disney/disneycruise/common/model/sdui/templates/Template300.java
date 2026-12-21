package com.go.disney.disneycruise.common.model.sdui.templates;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Template300.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0004R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0013\u001a\u0004\b\u001a\u0010\u0015R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0013\u001a\u0004\b\u001c\u0010\u0015R\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0013\u001a\u0004\b\u001e\u0010\u0015R\u0019\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/go/disney/disneycruise/common/model/sdui/templates/Template300;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", OnBoardMetricsAnalyticsConstants.ITEMS, "Ljava/util/List;", "getItems", "()Ljava/util/List;", "columns", "Ljava/lang/Integer;", "getColumns", "()Ljava/lang/Integer;", "backgroundColor", "Ljava/lang/String;", "getBackgroundColor", "spacing", "getSpacing", "horizontalPadding", "getHorizontalPadding", "verticalPadding", "getVerticalPadding", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template313;", "separator", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template313;", "getSeparator", "()Lcom/go/disney/disneycruise/common/model/sdui/templates/Template313;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class Template300 extends Template {
    private final String backgroundColor;
    private final Integer columns;
    private final Integer horizontalPadding;
    private final List<Template> items;
    private final Template313 separator;
    private final Integer spacing;
    private final Integer verticalPadding;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Template300)) {
            return false;
        }
        Template300 template300 = (Template300) other;
        return Intrinsics.areEqual(this.items, template300.items) && Intrinsics.areEqual(this.columns, template300.columns) && Intrinsics.areEqual(this.backgroundColor, template300.backgroundColor) && Intrinsics.areEqual(this.spacing, template300.spacing) && Intrinsics.areEqual(this.horizontalPadding, template300.horizontalPadding) && Intrinsics.areEqual(this.verticalPadding, template300.verticalPadding) && Intrinsics.areEqual(this.separator, template300.separator);
    }

    public int hashCode() {
        List<Template> list = this.items;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Integer num = this.columns;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.backgroundColor;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.spacing;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.horizontalPadding;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.verticalPadding;
        int iHashCode6 = (iHashCode5 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Template313 template313 = this.separator;
        return iHashCode6 + (template313 != null ? template313.hashCode() : 0);
    }

    @Override // com.go.disney.disneycruise.common.model.sdui.templates.Template
    public String toString() {
        return "Template300(items=" + this.items + ", columns=" + this.columns + ", backgroundColor=" + this.backgroundColor + ", spacing=" + this.spacing + ", horizontalPadding=" + this.horizontalPadding + ", verticalPadding=" + this.verticalPadding + ", separator=" + this.separator + ')';
    }

    public final List<Template> getItems() {
        return this.items;
    }

    public final Integer getColumns() {
        return this.columns;
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final Integer getSpacing() {
        return this.spacing;
    }

    public final Integer getHorizontalPadding() {
        return this.horizontalPadding;
    }

    public final Integer getVerticalPadding() {
        return this.verticalPadding;
    }

    public final Template313 getSeparator() {
        return this.separator;
    }
}
