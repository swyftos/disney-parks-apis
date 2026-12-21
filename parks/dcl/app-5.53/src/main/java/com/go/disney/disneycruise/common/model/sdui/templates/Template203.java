package com.go.disney.disneycruise.common.model.sdui.templates;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.sdui.Template414;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Template203.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u000b\"\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0018\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0019\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/go/disney/disneycruise/common/model/sdui/templates/Template203;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template;", "", "theme", "label", "accessibilityLabel", "Lcom/go/disney/disneycruise/common/model/sdui/Template414;", OnBoardMetricsAnalyticsConstants.ACTION, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/common/model/sdui/Template414;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTheme", "setTheme", "(Ljava/lang/String;)V", "getLabel", "getAccessibilityLabel", "Lcom/go/disney/disneycruise/common/model/sdui/Template414;", "getAction", "()Lcom/go/disney/disneycruise/common/model/sdui/Template414;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class Template203 extends Template {
    private final String accessibilityLabel;
    private final Template414 action;
    private final String label;
    private String theme;

    public Template203() {
        this(null, null, null, null, 15, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Template203)) {
            return false;
        }
        Template203 template203 = (Template203) other;
        return Intrinsics.areEqual(this.theme, template203.theme) && Intrinsics.areEqual(this.label, template203.label) && Intrinsics.areEqual(this.accessibilityLabel, template203.accessibilityLabel) && Intrinsics.areEqual(this.action, template203.action);
    }

    public int hashCode() {
        String str = this.theme;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.label;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.accessibilityLabel;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Template414 template414 = this.action;
        return iHashCode3 + (template414 != null ? template414.hashCode() : 0);
    }

    @Override // com.go.disney.disneycruise.common.model.sdui.templates.Template
    public String toString() {
        return "Template203(theme=" + this.theme + ", label=" + this.label + ", accessibilityLabel=" + this.accessibilityLabel + ", action=" + this.action + ')';
    }

    public /* synthetic */ Template203(String str, String str2, String str3, Template414 template414, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : template414);
    }

    public final String getTheme() {
        return this.theme;
    }

    public final void setTheme(String str) {
        this.theme = str;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getAccessibilityLabel() {
        return this.accessibilityLabel;
    }

    public final Template414 getAction() {
        return this.action;
    }

    public Template203(String str, String str2, String str3, Template414 template414) {
        this.theme = str;
        this.label = str2;
        this.accessibilityLabel = str3;
        this.action = template414;
    }
}
