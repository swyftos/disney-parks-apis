package com.go.disney.disneycruise.common.model.sdui.templates;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Template42.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0002\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\u0002\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001f\u0010\u001eR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010 \u001a\u0004\b!\u0010\r¨\u0006\""}, d2 = {"Lcom/go/disney/disneycruise/common/model/sdui/templates/Template42;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template;", OnBoardMetricsAnalyticsConstants.HEADER, "", OnBoardMetricsAnalyticsConstants.SECTIONS, "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template415;", "stateAnalytics", "dismissAnalytics", "", "theme", "<init>", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template;Ljava/util/List;Lcom/go/disney/disneycruise/common/model/sdui/templates/Template415;Lcom/go/disney/disneycruise/common/model/sdui/templates/Template415;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template;", "getHeader", "()Lcom/go/disney/disneycruise/common/model/sdui/templates/Template;", "Ljava/util/List;", "getSections", "()Ljava/util/List;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template415;", "getStateAnalytics", "()Lcom/go/disney/disneycruise/common/model/sdui/templates/Template415;", "getDismissAnalytics", "Ljava/lang/String;", "getTheme", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class Template42 extends Template {
    private final Template415 dismissAnalytics;
    private final Template header;
    private final List<Template> sections;
    private final Template415 stateAnalytics;
    private final String theme;

    public Template42() {
        this(null, null, null, null, null, 31, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Template42)) {
            return false;
        }
        Template42 template42 = (Template42) other;
        return Intrinsics.areEqual(this.header, template42.header) && Intrinsics.areEqual(this.sections, template42.sections) && Intrinsics.areEqual(this.stateAnalytics, template42.stateAnalytics) && Intrinsics.areEqual(this.dismissAnalytics, template42.dismissAnalytics) && Intrinsics.areEqual(this.theme, template42.theme);
    }

    public int hashCode() {
        Template template = this.header;
        int iHashCode = (template == null ? 0 : template.hashCode()) * 31;
        List<Template> list = this.sections;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Template415 template415 = this.stateAnalytics;
        int iHashCode3 = (iHashCode2 + (template415 == null ? 0 : template415.hashCode())) * 31;
        Template415 template416 = this.dismissAnalytics;
        int iHashCode4 = (iHashCode3 + (template416 == null ? 0 : template416.hashCode())) * 31;
        String str = this.theme;
        return iHashCode4 + (str != null ? str.hashCode() : 0);
    }

    @Override // com.go.disney.disneycruise.common.model.sdui.templates.Template
    public String toString() {
        return "Template42(header=" + this.header + ", sections=" + this.sections + ", stateAnalytics=" + this.stateAnalytics + ", dismissAnalytics=" + this.dismissAnalytics + ", theme=" + this.theme + ')';
    }

    public final Template getHeader() {
        return this.header;
    }

    public final List<Template> getSections() {
        return this.sections;
    }

    public final Template415 getStateAnalytics() {
        return this.stateAnalytics;
    }

    public final Template415 getDismissAnalytics() {
        return this.dismissAnalytics;
    }

    public /* synthetic */ Template42(Template template, List list, Template415 template415, Template415 template416, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : template, (i & 2) != 0 ? null : list, (i & 4) != 0 ? null : template415, (i & 8) != 0 ? null : template416, (i & 16) != 0 ? "default" : str);
    }

    public final String getTheme() {
        return this.theme;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Template42(Template template, List<? extends Template> list, Template415 template415, Template415 template416, String str) {
        this.header = template;
        this.sections = list;
        this.stateAnalytics = template415;
        this.dismissAnalytics = template416;
        this.theme = str;
    }
}
