package com.go.disney.disneycruise.common.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MediaData.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Deprecated(message = "Use com.go.disney.disneycruise.common.model.Media class instead after SDUI integration")
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0019B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0005\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/go/disney/disneycruise/common/model/MediaData;", "", "Lcom/go/disney/disneycruise/common/model/MediaData$MediaType;", OnBoardMetricsAnalyticsConstants.MEDIA_TYPE, "", OnBoardMetricsAnalyticsConstants.MEDIA_PATH, "<init>", "(Lcom/go/disney/disneycruise/common/model/MediaData$MediaType;Ljava/lang/String;)V", "Ljava/lang/String;", "getMediaPath", "()Ljava/lang/String;", "setMediaPath", "(Ljava/lang/String;)V", "Lcom/go/disney/disneycruise/common/model/MediaData$MediaType;", "getMediaType", "()Lcom/go/disney/disneycruise/common/model/MediaData$MediaType;", "setMediaType", "(Lcom/go/disney/disneycruise/common/model/MediaData$MediaType;)V", "", "mediaAsset", "I", "getMediaAsset", "()I", "setMediaAsset", "(I)V", "MediaType", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class MediaData {
    private int mediaAsset;
    public String mediaPath;
    private MediaType mediaType;

    /* JADX INFO: compiled from: MediaData.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/go/disney/disneycruise/common/model/MediaData$MediaType;", "", "<init>", "(Ljava/lang/String;I)V", "STATIC", "ANIMATION", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public enum MediaType {
        STATIC,
        ANIMATION;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    }

    public final String getMediaPath() {
        String str = this.mediaPath;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException(OnBoardMetricsAnalyticsConstants.MEDIA_PATH);
        return null;
    }

    public final void setMediaPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mediaPath = str;
    }

    public final MediaType getMediaType() {
        return this.mediaType;
    }

    public final int getMediaAsset() {
        return this.mediaAsset;
    }

    public MediaData(MediaType mediaType, String str) {
        Intrinsics.checkNotNullParameter(mediaType, OnBoardMetricsAnalyticsConstants.MEDIA_TYPE);
        Intrinsics.checkNotNullParameter(str, OnBoardMetricsAnalyticsConstants.MEDIA_PATH);
        this.mediaType = mediaType;
        setMediaPath(str);
    }
}
