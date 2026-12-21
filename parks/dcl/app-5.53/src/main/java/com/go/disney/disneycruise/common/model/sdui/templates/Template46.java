package com.go.disney.disneycruise.common.model.sdui.templates;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Template46.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0004R\u001f\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010#\u001a\u0004\u0018\u00010\u001e8\u0006¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b$\u0010\"¨\u0006%"}, d2 = {"Lcom/go/disney/disneycruise/common/model/sdui/templates/Template46;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "title", "Ljava/lang/String;", "getTitle", "", OnBoardMetricsAnalyticsConstants.SECTIONS, "Ljava/util/List;", "getSections", "()Ljava/util/List;", "requireScrollToEnd", "Ljava/lang/Boolean;", "getRequireScrollToEnd", "()Ljava/lang/Boolean;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template203;", "button", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template203;", "getButton", "()Lcom/go/disney/disneycruise/common/model/sdui/templates/Template203;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template415;", "stateAnalytics", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template415;", "getStateAnalytics", "()Lcom/go/disney/disneycruise/common/model/sdui/templates/Template415;", "dismissAnalytics", "getDismissAnalytics", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class Template46 extends Template {
    private final Template203 button;
    private final Template415 dismissAnalytics;
    private final Boolean requireScrollToEnd;
    private final List<Template> sections;
    private final Template415 stateAnalytics;
    private final String title;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Template46)) {
            return false;
        }
        Template46 template46 = (Template46) other;
        return Intrinsics.areEqual(this.title, template46.title) && Intrinsics.areEqual(this.sections, template46.sections) && Intrinsics.areEqual(this.requireScrollToEnd, template46.requireScrollToEnd) && Intrinsics.areEqual(this.button, template46.button) && Intrinsics.areEqual(this.stateAnalytics, template46.stateAnalytics) && Intrinsics.areEqual(this.dismissAnalytics, template46.dismissAnalytics);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<Template> list = this.sections;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool = this.requireScrollToEnd;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Template203 template203 = this.button;
        int iHashCode4 = (iHashCode3 + (template203 == null ? 0 : template203.hashCode())) * 31;
        Template415 template415 = this.stateAnalytics;
        int iHashCode5 = (iHashCode4 + (template415 == null ? 0 : template415.hashCode())) * 31;
        Template415 template416 = this.dismissAnalytics;
        return iHashCode5 + (template416 != null ? template416.hashCode() : 0);
    }

    @Override // com.go.disney.disneycruise.common.model.sdui.templates.Template
    public String toString() {
        return "Template46(title=" + this.title + ", sections=" + this.sections + ", requireScrollToEnd=" + this.requireScrollToEnd + ", button=" + this.button + ", stateAnalytics=" + this.stateAnalytics + ", dismissAnalytics=" + this.dismissAnalytics + ')';
    }

    public final String getTitle() {
        return this.title;
    }

    public final List<Template> getSections() {
        return this.sections;
    }

    public final Template203 getButton() {
        return this.button;
    }

    public final Template415 getStateAnalytics() {
        return this.stateAnalytics;
    }

    public final Template415 getDismissAnalytics() {
        return this.dismissAnalytics;
    }
}
