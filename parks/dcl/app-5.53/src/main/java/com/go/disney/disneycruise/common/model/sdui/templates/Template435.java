package com.go.disney.disneycruise.common.model.sdui.templates;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.sdui.Template414;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Template435.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0004R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001b\u0010\u0004R\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lcom/go/disney/disneycruise/common/model/sdui/templates/Template435;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template431;", "previewContent", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template431;", "getPreviewContent", "()Lcom/go/disney/disneycruise/common/model/sdui/templates/Template431;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template38;", "fullContent", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template38;", "getFullContent", "()Lcom/go/disney/disneycruise/common/model/sdui/templates/Template38;", "expandLabel", "Ljava/lang/String;", "getExpandLabel", "accessibilityExpandLabel", "getAccessibilityExpandLabel", "Lcom/go/disney/disneycruise/common/model/sdui/Template414;", OnBoardMetricsAnalyticsConstants.ACTION, "Lcom/go/disney/disneycruise/common/model/sdui/Template414;", "getAction", "()Lcom/go/disney/disneycruise/common/model/sdui/Template414;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class Template435 extends Template {
    private final String accessibilityExpandLabel;
    private final Template414 action;
    private final String expandLabel;
    private final Template38 fullContent;
    private final Template431 previewContent;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Template435)) {
            return false;
        }
        Template435 template435 = (Template435) other;
        return Intrinsics.areEqual(this.previewContent, template435.previewContent) && Intrinsics.areEqual(this.fullContent, template435.fullContent) && Intrinsics.areEqual(this.expandLabel, template435.expandLabel) && Intrinsics.areEqual(this.accessibilityExpandLabel, template435.accessibilityExpandLabel) && Intrinsics.areEqual(this.action, template435.action);
    }

    public int hashCode() {
        Template431 template431 = this.previewContent;
        int iHashCode = (template431 == null ? 0 : template431.hashCode()) * 31;
        Template38 template38 = this.fullContent;
        int iHashCode2 = (iHashCode + (template38 == null ? 0 : template38.hashCode())) * 31;
        String str = this.expandLabel;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.accessibilityExpandLabel;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Template414 template414 = this.action;
        return iHashCode4 + (template414 != null ? template414.hashCode() : 0);
    }

    @Override // com.go.disney.disneycruise.common.model.sdui.templates.Template
    public String toString() {
        return "Template435(previewContent=" + this.previewContent + ", fullContent=" + this.fullContent + ", expandLabel=" + this.expandLabel + ", accessibilityExpandLabel=" + this.accessibilityExpandLabel + ", action=" + this.action + ')';
    }

    public final Template431 getPreviewContent() {
        return this.previewContent;
    }

    public final Template38 getFullContent() {
        return this.fullContent;
    }

    public final String getExpandLabel() {
        return this.expandLabel;
    }

    public final String getAccessibilityExpandLabel() {
        return this.accessibilityExpandLabel;
    }

    public final Template414 getAction() {
        return this.action;
    }
}
