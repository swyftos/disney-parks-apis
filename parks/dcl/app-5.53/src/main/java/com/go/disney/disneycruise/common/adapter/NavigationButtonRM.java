package com.go.disney.disneycruise.common.adapter;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.ActionEvent;
import com.go.disney.disneycruise.common.model.sdui.templates.Template45;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NavigationButtonRM.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000f\u0010\fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/NavigationButtonRM;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "", "title", "Lcom/go/disney/disneycruise/common/model/ActionEvent;", OnBoardMetricsAnalyticsConstants.ACTION, "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template45;", "navigationItems", "<init>", "(Ljava/lang/String;Lcom/go/disney/disneycruise/common/model/ActionEvent;Lcom/go/disney/disneycruise/common/model/sdui/templates/Template45;)V", "", "getViewType", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "Lcom/go/disney/disneycruise/common/model/ActionEvent;", "getAction", "()Lcom/go/disney/disneycruise/common/model/ActionEvent;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template45;", "getNavigationItems", "()Lcom/go/disney/disneycruise/common/model/sdui/templates/Template45;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class NavigationButtonRM implements RecyclerViewType {
    private final ActionEvent action;
    private final Template45 navigationItems;
    private final String title;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NavigationButtonRM)) {
            return false;
        }
        NavigationButtonRM navigationButtonRM = (NavigationButtonRM) other;
        return Intrinsics.areEqual(this.title, navigationButtonRM.title) && Intrinsics.areEqual(this.action, navigationButtonRM.action) && Intrinsics.areEqual(this.navigationItems, navigationButtonRM.navigationItems);
    }

    public int getViewType() {
        return 168;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ActionEvent actionEvent = this.action;
        int iHashCode2 = (iHashCode + (actionEvent == null ? 0 : actionEvent.hashCode())) * 31;
        Template45 template45 = this.navigationItems;
        return iHashCode2 + (template45 != null ? template45.hashCode() : 0);
    }

    public String toString() {
        return "NavigationButtonRM(title=" + this.title + ", action=" + this.action + ", navigationItems=" + this.navigationItems + ')';
    }

    public NavigationButtonRM(String str, ActionEvent actionEvent, Template45 template45) {
        this.title = str;
        this.action = actionEvent;
        this.navigationItems = template45;
    }

    public final String getTitle() {
        return this.title;
    }

    public final ActionEvent getAction() {
        return this.action;
    }
}
