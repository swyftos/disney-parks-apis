package com.go.disney.disneycruise.common.model.sdui.templates;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Template38.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001f\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b \u0010\u001fR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010!\u001a\u0004\b\"\u0010\u000e¨\u0006#"}, d2 = {"Lcom/go/disney/disneycruise/common/model/sdui/templates/Template38;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template210;", OnBoardMetricsAnalyticsConstants.HEADER, "", OnBoardMetricsAnalyticsConstants.SECTIONS, "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template415;", "stateAnalytics", "dismissAnalytics", "", "theme", "<init>", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template210;Ljava/util/List;Lcom/go/disney/disneycruise/common/model/sdui/templates/Template415;Lcom/go/disney/disneycruise/common/model/sdui/templates/Template415;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template210;", "getHeader", "()Lcom/go/disney/disneycruise/common/model/sdui/templates/Template210;", "Ljava/util/List;", "getSections", "()Ljava/util/List;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template415;", "getStateAnalytics", "()Lcom/go/disney/disneycruise/common/model/sdui/templates/Template415;", "getDismissAnalytics", "Ljava/lang/String;", "getTheme", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class Template38 extends Template {
    private final Template415 dismissAnalytics;
    private final Template210 header;
    private final List<Template> sections;
    private final Template415 stateAnalytics;
    private final String theme;

    public Template38() {
        this(null, null, null, null, null, 31, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Template38)) {
            return false;
        }
        Template38 template38 = (Template38) other;
        return Intrinsics.areEqual(this.header, template38.header) && Intrinsics.areEqual(this.sections, template38.sections) && Intrinsics.areEqual(this.stateAnalytics, template38.stateAnalytics) && Intrinsics.areEqual(this.dismissAnalytics, template38.dismissAnalytics) && Intrinsics.areEqual(this.theme, template38.theme);
    }

    public int hashCode() {
        Template210 template210 = this.header;
        int iHashCode = (template210 == null ? 0 : template210.hashCode()) * 31;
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
        return "Template38(header=" + this.header + ", sections=" + this.sections + ", stateAnalytics=" + this.stateAnalytics + ", dismissAnalytics=" + this.dismissAnalytics + ", theme=" + this.theme + ')';
    }

    public /* synthetic */ Template38(Template210 template210, List list, Template415 template415, Template415 template416, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : template210, (i & 2) != 0 ? null : list, (i & 4) != 0 ? null : template415, (i & 8) != 0 ? null : template416, (i & 16) != 0 ? null : str);
    }

    public final Template210 getHeader() {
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

    public final String getTheme() {
        return this.theme;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Template38(Template210 template210, List<? extends Template> list, Template415 template415, Template415 template416, String str) {
        this.header = template210;
        this.sections = list;
        this.stateAnalytics = template415;
        this.dismissAnalytics = template416;
        this.theme = str;
    }
}
