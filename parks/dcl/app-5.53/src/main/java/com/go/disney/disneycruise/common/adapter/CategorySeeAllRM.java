package com.go.disney.disneycruise.common.adapter;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.ActionEvent;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CategorySeeAllRM.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0011\u0010\u000eJ\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0010R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0019\u0010\u0010R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u001a\u0010\u0010R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u001b\u0010\u0010R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/CategorySeeAllRM;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "", "title", "linkText", "accessibilityLinkText", "accessibilityTitle", "Lcom/go/disney/disneycruise/common/model/ActionEvent;", OnBoardMetricsAnalyticsConstants.ACTION, "", "marginBottom", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/common/model/ActionEvent;Ljava/lang/Integer;)V", "getViewType", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "getLinkText", "getAccessibilityLinkText", "getAccessibilityTitle", "Lcom/go/disney/disneycruise/common/model/ActionEvent;", "getAction", "()Lcom/go/disney/disneycruise/common/model/ActionEvent;", "Ljava/lang/Integer;", "getMarginBottom", "()Ljava/lang/Integer;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class CategorySeeAllRM implements RecyclerViewType {
    private final String accessibilityLinkText;
    private final String accessibilityTitle;
    private final ActionEvent action;
    private final String linkText;
    private final Integer marginBottom;
    private final String title;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CategorySeeAllRM)) {
            return false;
        }
        CategorySeeAllRM categorySeeAllRM = (CategorySeeAllRM) other;
        return Intrinsics.areEqual(this.title, categorySeeAllRM.title) && Intrinsics.areEqual(this.linkText, categorySeeAllRM.linkText) && Intrinsics.areEqual(this.accessibilityLinkText, categorySeeAllRM.accessibilityLinkText) && Intrinsics.areEqual(this.accessibilityTitle, categorySeeAllRM.accessibilityTitle) && Intrinsics.areEqual(this.action, categorySeeAllRM.action) && Intrinsics.areEqual(this.marginBottom, categorySeeAllRM.marginBottom);
    }

    public int getViewType() {
        return 164;
    }

    public int hashCode() {
        int iHashCode = this.title.hashCode() * 31;
        String str = this.linkText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.accessibilityLinkText;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.accessibilityTitle;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ActionEvent actionEvent = this.action;
        int iHashCode5 = (iHashCode4 + (actionEvent == null ? 0 : actionEvent.hashCode())) * 31;
        Integer num = this.marginBottom;
        return iHashCode5 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "CategorySeeAllRM(title=" + this.title + ", linkText=" + this.linkText + ", accessibilityLinkText=" + this.accessibilityLinkText + ", accessibilityTitle=" + this.accessibilityTitle + ", action=" + this.action + ", marginBottom=" + this.marginBottom + ')';
    }

    public CategorySeeAllRM(String str, String str2, String str3, String str4, ActionEvent actionEvent, Integer num) {
        Intrinsics.checkNotNullParameter(str, "title");
        this.title = str;
        this.linkText = str2;
        this.accessibilityLinkText = str3;
        this.accessibilityTitle = str4;
        this.action = actionEvent;
        this.marginBottom = num;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getLinkText() {
        return this.linkText;
    }

    public final String getAccessibilityTitle() {
        return this.accessibilityTitle;
    }

    public final ActionEvent getAction() {
        return this.action;
    }

    public final Integer getMarginBottom() {
        return this.marginBottom;
    }
}
