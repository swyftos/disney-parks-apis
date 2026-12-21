package com.go.disney.disneycruise.common.model.sdui.templates;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Template43.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R$\u0010\u0002\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0002\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R*\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010\u0005\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u001d\u0010\u0015\"\u0004\b\u001e\u0010\u0017¨\u0006\u001f"}, d2 = {"Lcom/go/disney/disneycruise/common/model/sdui/templates/Template43;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template;", OnBoardMetricsAnalyticsConstants.HEADER, "", OnBoardMetricsAnalyticsConstants.SECTIONS, "stateAnalytics", "<init>", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template;Ljava/util/List;Lcom/go/disney/disneycruise/common/model/sdui/templates/Template;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template;", "getHeader", "()Lcom/go/disney/disneycruise/common/model/sdui/templates/Template;", "setHeader", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template;)V", "Ljava/util/List;", "getSections", "()Ljava/util/List;", "setSections", "(Ljava/util/List;)V", "getStateAnalytics", "setStateAnalytics", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class Template43 extends Template {
    private Template header;
    private List<? extends Template> sections;
    private Template stateAnalytics;

    public Template43() {
        this(null, null, null, 7, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Template43)) {
            return false;
        }
        Template43 template43 = (Template43) other;
        return Intrinsics.areEqual(this.header, template43.header) && Intrinsics.areEqual(this.sections, template43.sections) && Intrinsics.areEqual(this.stateAnalytics, template43.stateAnalytics);
    }

    public int hashCode() {
        Template template = this.header;
        int iHashCode = (template == null ? 0 : template.hashCode()) * 31;
        List<? extends Template> list = this.sections;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Template template2 = this.stateAnalytics;
        return iHashCode2 + (template2 != null ? template2.hashCode() : 0);
    }

    @Override // com.go.disney.disneycruise.common.model.sdui.templates.Template
    public String toString() {
        return "Template43(header=" + this.header + ", sections=" + this.sections + ", stateAnalytics=" + this.stateAnalytics + ')';
    }

    public /* synthetic */ Template43(Template template, List list, Template template2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : template, (i & 2) != 0 ? null : list, (i & 4) != 0 ? null : template2);
    }

    public final Template getHeader() {
        return this.header;
    }

    public final List<Template> getSections() {
        return this.sections;
    }

    public final Template getStateAnalytics() {
        return this.stateAnalytics;
    }

    public Template43(Template template, List<? extends Template> list, Template template2) {
        this.header = template;
        this.sections = list;
        this.stateAnalytics = template2;
    }
}
