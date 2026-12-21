package com.go.disney.disneycruise.common.model.sdui.templates;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.sdui.Media;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Template442.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u001b\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/go/disney/disneycruise/common/model/sdui/templates/Template442;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template;", "", "Lcom/go/disney/disneycruise/common/model/sdui/Media;", OnBoardMetricsAnalyticsConstants.SECTIONS, "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template415;", "stateAnalytics", "dismissAnalytics", "<init>", "(Ljava/util/List;Lcom/go/disney/disneycruise/common/model/sdui/templates/Template415;Lcom/go/disney/disneycruise/common/model/sdui/templates/Template415;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getSections", "()Ljava/util/List;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template415;", "getStateAnalytics", "()Lcom/go/disney/disneycruise/common/model/sdui/templates/Template415;", "getDismissAnalytics", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class Template442 extends Template {
    private final Template415 dismissAnalytics;
    private final List<Media> sections;
    private final Template415 stateAnalytics;

    public Template442() {
        this(null, null, null, 7, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Template442)) {
            return false;
        }
        Template442 template442 = (Template442) other;
        return Intrinsics.areEqual(this.sections, template442.sections) && Intrinsics.areEqual(this.stateAnalytics, template442.stateAnalytics) && Intrinsics.areEqual(this.dismissAnalytics, template442.dismissAnalytics);
    }

    public int hashCode() {
        List<Media> list = this.sections;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Template415 template415 = this.stateAnalytics;
        int iHashCode2 = (iHashCode + (template415 == null ? 0 : template415.hashCode())) * 31;
        Template415 template416 = this.dismissAnalytics;
        return iHashCode2 + (template416 != null ? template416.hashCode() : 0);
    }

    @Override // com.go.disney.disneycruise.common.model.sdui.templates.Template
    public String toString() {
        return "Template442(sections=" + this.sections + ", stateAnalytics=" + this.stateAnalytics + ", dismissAnalytics=" + this.dismissAnalytics + ')';
    }

    public /* synthetic */ Template442(List list, Template415 template415, Template415 template416, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list, (i & 2) != 0 ? null : template415, (i & 4) != 0 ? null : template416);
    }

    public final List<Media> getSections() {
        return this.sections;
    }

    public Template442(List<Media> list, Template415 template415, Template415 template416) {
        this.sections = list;
        this.stateAnalytics = template415;
        this.dismissAnalytics = template416;
    }
}
