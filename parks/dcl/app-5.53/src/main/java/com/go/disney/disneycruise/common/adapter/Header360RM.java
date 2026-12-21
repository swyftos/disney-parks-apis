package com.go.disney.disneycruise.common.adapter;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.ActionEvent;
import com.go.disney.disneycruise.common.model.sdui.templates.Template415;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Header360RM.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0001\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0012J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u0014R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001d\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001e\u0010\u0014R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001f\u0010\u0014R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u001b\u001a\u0004\b#\u0010\u0014R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u001b\u001a\u0004\b$\u0010\u0014R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010(\u001a\u0004\b)\u0010\u0012¨\u0006*"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/Header360RM;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "", OnBoardMetricsAnalyticsConstants.MEDIA_TYPE, OnBoardMetricsAnalyticsConstants.MEDIA_PATH, "previewPath", "accessibilityDescription", "Lcom/go/disney/disneycruise/common/model/ActionEvent;", OnBoardMetricsAnalyticsConstants.ACTION, "label", "accessibilityLabel", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template415;", "exitAnalytics", "", "placeholder", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/common/model/ActionEvent;Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/common/model/sdui/templates/Template415;I)V", "getViewType", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getMediaType", "getMediaPath", "getPreviewPath", "getAccessibilityDescription", "Lcom/go/disney/disneycruise/common/model/ActionEvent;", "getAction", "()Lcom/go/disney/disneycruise/common/model/ActionEvent;", "getLabel", "getAccessibilityLabel", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template415;", "getExitAnalytics", "()Lcom/go/disney/disneycruise/common/model/sdui/templates/Template415;", "I", "getPlaceholder", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class Header360RM implements RecyclerViewType {
    private final String accessibilityDescription;
    private final String accessibilityLabel;
    private final ActionEvent action;
    private final Template415 exitAnalytics;
    private final String label;
    private final String mediaPath;
    private final String mediaType;
    private final int placeholder;
    private final String previewPath;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Header360RM)) {
            return false;
        }
        Header360RM header360RM = (Header360RM) other;
        return Intrinsics.areEqual(this.mediaType, header360RM.mediaType) && Intrinsics.areEqual(this.mediaPath, header360RM.mediaPath) && Intrinsics.areEqual(this.previewPath, header360RM.previewPath) && Intrinsics.areEqual(this.accessibilityDescription, header360RM.accessibilityDescription) && Intrinsics.areEqual(this.action, header360RM.action) && Intrinsics.areEqual(this.label, header360RM.label) && Intrinsics.areEqual(this.accessibilityLabel, header360RM.accessibilityLabel) && Intrinsics.areEqual(this.exitAnalytics, header360RM.exitAnalytics) && this.placeholder == header360RM.placeholder;
    }

    public int getViewType() {
        return 179;
    }

    public int hashCode() {
        String str = this.mediaType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.mediaPath;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.previewPath;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.accessibilityDescription;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        ActionEvent actionEvent = this.action;
        int iHashCode5 = (((((iHashCode4 + (actionEvent == null ? 0 : actionEvent.hashCode())) * 31) + this.label.hashCode()) * 31) + this.accessibilityLabel.hashCode()) * 31;
        Template415 template415 = this.exitAnalytics;
        return ((iHashCode5 + (template415 != null ? template415.hashCode() : 0)) * 31) + Integer.hashCode(this.placeholder);
    }

    public String toString() {
        return "Header360RM(mediaType=" + this.mediaType + ", mediaPath=" + this.mediaPath + ", previewPath=" + this.previewPath + ", accessibilityDescription=" + this.accessibilityDescription + ", action=" + this.action + ", label=" + this.label + ", accessibilityLabel=" + this.accessibilityLabel + ", exitAnalytics=" + this.exitAnalytics + ", placeholder=" + this.placeholder + ')';
    }

    public Header360RM(String str, String str2, String str3, String str4, ActionEvent actionEvent, String str5, String str6, Template415 template415, int i) {
        Intrinsics.checkNotNullParameter(str5, "label");
        Intrinsics.checkNotNullParameter(str6, "accessibilityLabel");
        this.mediaType = str;
        this.mediaPath = str2;
        this.previewPath = str3;
        this.accessibilityDescription = str4;
        this.action = actionEvent;
        this.label = str5;
        this.accessibilityLabel = str6;
        this.exitAnalytics = template415;
        this.placeholder = i;
    }

    public final String getMediaPath() {
        return this.mediaPath;
    }

    public final String getAccessibilityDescription() {
        return this.accessibilityDescription;
    }

    public final ActionEvent getAction() {
        return this.action;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getAccessibilityLabel() {
        return this.accessibilityLabel;
    }
}
