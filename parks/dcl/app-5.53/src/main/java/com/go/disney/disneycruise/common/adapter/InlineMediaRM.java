package com.go.disney.disneycruise.common.adapter;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InlineMediaRM.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000bJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\rR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0018\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/InlineMediaRM;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "", OnBoardMetricsAnalyticsConstants.MEDIA_TYPE, OnBoardMetricsAnalyticsConstants.MEDIA_PATH, "previewPath", "accessibilityDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "getViewType", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getMediaType", "getMediaPath", "getPreviewPath", "getAccessibilityDescription", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class InlineMediaRM implements RecyclerViewType {
    private final String accessibilityDescription;
    private final String mediaPath;
    private final String mediaType;
    private final String previewPath;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InlineMediaRM)) {
            return false;
        }
        InlineMediaRM inlineMediaRM = (InlineMediaRM) other;
        return Intrinsics.areEqual(this.mediaType, inlineMediaRM.mediaType) && Intrinsics.areEqual(this.mediaPath, inlineMediaRM.mediaPath) && Intrinsics.areEqual(this.previewPath, inlineMediaRM.previewPath) && Intrinsics.areEqual(this.accessibilityDescription, inlineMediaRM.accessibilityDescription);
    }

    public int getViewType() {
        return 173;
    }

    public int hashCode() {
        String str = this.mediaType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.mediaPath;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.previewPath;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.accessibilityDescription;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "InlineMediaRM(mediaType=" + this.mediaType + ", mediaPath=" + this.mediaPath + ", previewPath=" + this.previewPath + ", accessibilityDescription=" + this.accessibilityDescription + ')';
    }

    public InlineMediaRM(String str, String str2, String str3, String str4) {
        this.mediaType = str;
        this.mediaPath = str2;
        this.previewPath = str3;
        this.accessibilityDescription = str4;
    }

    public final String getMediaPath() {
        return this.mediaPath;
    }

    public final String getAccessibilityDescription() {
        return this.accessibilityDescription;
    }
}
