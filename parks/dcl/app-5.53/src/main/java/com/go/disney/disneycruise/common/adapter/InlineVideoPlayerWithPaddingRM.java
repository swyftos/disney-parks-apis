package com.go.disney.disneycruise.common.adapter;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.ActionEvent;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InlineVideoPlayerWithPaddingRM.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0001\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0011\u0010\u000eJ\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0010R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0019\u0010\u0010R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u001a\u0010\u0010R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u001b\u0010\u0010R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u001f\u001a\u0004\b \u0010\u000e¨\u0006!"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/InlineVideoPlayerWithPaddingRM;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "", OnBoardMetricsAnalyticsConstants.MEDIA_TYPE, OnBoardMetricsAnalyticsConstants.MEDIA_PATH, "previewPath", "accessibilityDescription", "Lcom/go/disney/disneycruise/common/model/ActionEvent;", OnBoardMetricsAnalyticsConstants.ACTION, "", "placeholder", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/common/model/ActionEvent;I)V", "getViewType", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getMediaType", "getMediaPath", "getPreviewPath", "getAccessibilityDescription", "Lcom/go/disney/disneycruise/common/model/ActionEvent;", "getAction", "()Lcom/go/disney/disneycruise/common/model/ActionEvent;", "I", "getPlaceholder", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class InlineVideoPlayerWithPaddingRM implements RecyclerViewType {
    private final String accessibilityDescription;
    private final ActionEvent action;
    private final String mediaPath;
    private final String mediaType;
    private final int placeholder;
    private final String previewPath;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InlineVideoPlayerWithPaddingRM)) {
            return false;
        }
        InlineVideoPlayerWithPaddingRM inlineVideoPlayerWithPaddingRM = (InlineVideoPlayerWithPaddingRM) other;
        return Intrinsics.areEqual(this.mediaType, inlineVideoPlayerWithPaddingRM.mediaType) && Intrinsics.areEqual(this.mediaPath, inlineVideoPlayerWithPaddingRM.mediaPath) && Intrinsics.areEqual(this.previewPath, inlineVideoPlayerWithPaddingRM.previewPath) && Intrinsics.areEqual(this.accessibilityDescription, inlineVideoPlayerWithPaddingRM.accessibilityDescription) && Intrinsics.areEqual(this.action, inlineVideoPlayerWithPaddingRM.action) && this.placeholder == inlineVideoPlayerWithPaddingRM.placeholder;
    }

    public int getViewType() {
        return 186;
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
        return ((iHashCode4 + (actionEvent != null ? actionEvent.hashCode() : 0)) * 31) + Integer.hashCode(this.placeholder);
    }

    public String toString() {
        return "InlineVideoPlayerWithPaddingRM(mediaType=" + this.mediaType + ", mediaPath=" + this.mediaPath + ", previewPath=" + this.previewPath + ", accessibilityDescription=" + this.accessibilityDescription + ", action=" + this.action + ", placeholder=" + this.placeholder + ')';
    }

    public InlineVideoPlayerWithPaddingRM(String str, String str2, String str3, String str4, ActionEvent actionEvent, int i) {
        this.mediaType = str;
        this.mediaPath = str2;
        this.previewPath = str3;
        this.accessibilityDescription = str4;
        this.action = actionEvent;
        this.placeholder = i;
    }

    public final String getAccessibilityDescription() {
        return this.accessibilityDescription;
    }

    public final ActionEvent getAction() {
        return this.action;
    }
}
