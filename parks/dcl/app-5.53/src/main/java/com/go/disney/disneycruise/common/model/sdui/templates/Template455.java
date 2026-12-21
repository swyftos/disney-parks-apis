package com.go.disney.disneycruise.common.model.sdui.templates;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Template455.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/go/disney/disneycruise/common/model/sdui/templates/Template455;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template;", "", "theme", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template430;", "title", "", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template456;", OnBoardMetricsAnalyticsConstants.ITEMS, "<init>", "(Ljava/lang/String;Lcom/go/disney/disneycruise/common/model/sdui/templates/Template430;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTheme", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template430;", "getTitle", "()Lcom/go/disney/disneycruise/common/model/sdui/templates/Template430;", "Ljava/util/List;", "getItems", "()Ljava/util/List;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class Template455 extends Template {
    private final List<Template456> items;
    private final String theme;
    private final Template430 title;

    public Template455() {
        this(null, null, null, 7, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Template455)) {
            return false;
        }
        Template455 template455 = (Template455) other;
        return Intrinsics.areEqual(this.theme, template455.theme) && Intrinsics.areEqual(this.title, template455.title) && Intrinsics.areEqual(this.items, template455.items);
    }

    public int hashCode() {
        String str = this.theme;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Template430 template430 = this.title;
        int iHashCode2 = (iHashCode + (template430 == null ? 0 : template430.hashCode())) * 31;
        List<Template456> list = this.items;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    @Override // com.go.disney.disneycruise.common.model.sdui.templates.Template
    public String toString() {
        return "Template455(theme=" + this.theme + ", title=" + this.title + ", items=" + this.items + ')';
    }

    public /* synthetic */ Template455(String str, Template430 template430, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : template430, (i & 4) != 0 ? null : list);
    }

    public final String getTheme() {
        return this.theme;
    }

    public final Template430 getTitle() {
        return this.title;
    }

    public final List<Template456> getItems() {
        return this.items;
    }

    public Template455(String str, Template430 template430, List<Template456> list) {
        this.theme = str;
        this.title = template430;
        this.items = list;
    }
}
