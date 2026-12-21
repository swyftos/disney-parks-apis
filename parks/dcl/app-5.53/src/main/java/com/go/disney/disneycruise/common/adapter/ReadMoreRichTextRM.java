package com.go.disney.disneycruise.common.adapter;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.ActionEvent;
import com.go.disney.disneycruise.common.model.sdui.templates.Template38;
import com.go.disney.disneycruise.common.model.sdui.templates.Template431;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReadMoreRichTextRM.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000fJ\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010\u0011R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b \u0010\u0011R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/ReadMoreRichTextRM;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template431;", "previewContent", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template38;", "fullContent", "", "expandLabel", "accessibilityExpandLabel", "Lcom/go/disney/disneycruise/common/model/ActionEvent;", OnBoardMetricsAnalyticsConstants.ACTION, "<init>", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template431;Lcom/go/disney/disneycruise/common/model/sdui/templates/Template38;Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/common/model/ActionEvent;)V", "", "getViewType", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template431;", "getPreviewContent", "()Lcom/go/disney/disneycruise/common/model/sdui/templates/Template431;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template38;", "getFullContent", "()Lcom/go/disney/disneycruise/common/model/sdui/templates/Template38;", "Ljava/lang/String;", "getExpandLabel", "getAccessibilityExpandLabel", "Lcom/go/disney/disneycruise/common/model/ActionEvent;", "getAction", "()Lcom/go/disney/disneycruise/common/model/ActionEvent;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class ReadMoreRichTextRM implements RecyclerViewType {
    private final String accessibilityExpandLabel;
    private final ActionEvent action;
    private final String expandLabel;
    private final Template38 fullContent;
    private final Template431 previewContent;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReadMoreRichTextRM)) {
            return false;
        }
        ReadMoreRichTextRM readMoreRichTextRM = (ReadMoreRichTextRM) other;
        return Intrinsics.areEqual(this.previewContent, readMoreRichTextRM.previewContent) && Intrinsics.areEqual(this.fullContent, readMoreRichTextRM.fullContent) && Intrinsics.areEqual(this.expandLabel, readMoreRichTextRM.expandLabel) && Intrinsics.areEqual(this.accessibilityExpandLabel, readMoreRichTextRM.accessibilityExpandLabel) && Intrinsics.areEqual(this.action, readMoreRichTextRM.action);
    }

    public int getViewType() {
        return 172;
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
        ActionEvent actionEvent = this.action;
        return iHashCode4 + (actionEvent != null ? actionEvent.hashCode() : 0);
    }

    public String toString() {
        return "ReadMoreRichTextRM(previewContent=" + this.previewContent + ", fullContent=" + this.fullContent + ", expandLabel=" + this.expandLabel + ", accessibilityExpandLabel=" + this.accessibilityExpandLabel + ", action=" + this.action + ')';
    }

    public ReadMoreRichTextRM(Template431 template431, Template38 template38, String str, String str2, ActionEvent actionEvent) {
        this.previewContent = template431;
        this.fullContent = template38;
        this.expandLabel = str;
        this.accessibilityExpandLabel = str2;
        this.action = actionEvent;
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

    public final ActionEvent getAction() {
        return this.action;
    }
}
