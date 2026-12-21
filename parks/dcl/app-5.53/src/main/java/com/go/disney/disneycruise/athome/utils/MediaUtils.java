package com.go.disney.disneycruise.athome.utils;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.model.reservation.Media;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MediaUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/go/disney/disneycruise/athome/utils/MediaUtils;", "", "<init>", "()V", "WIDTH", "", "HEIGHT", "SMALL_WIDTH", "SMALL_HEIGHT", "getResizedImageUrl", "imageUrl", OnBoardMetricsAnalyticsConstants.MEDIA, "Lcom/go/disney/disneycruise/athome/model/reservation/Media;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class MediaUtils {
    public static final int $stable = 0;
    private static final String HEIGHT = "{height}";
    public static final MediaUtils INSTANCE = new MediaUtils();
    private static final String SMALL_HEIGHT = "216";
    private static final String SMALL_WIDTH = "384";
    private static final String WIDTH = "{width}";

    private MediaUtils() {
    }

    public final String getResizedImageUrl(String imageUrl, Media media) {
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        String transcodeTemplate = media != null ? media.getTranscodeTemplate() : null;
        return (transcodeTemplate == null || !StringsKt.contains$default(imageUrl, StringsKt.substringAfter$default(transcodeTemplate, HEIGHT, (String) null, 2, (Object) null), false, 2, (Object) null)) ? imageUrl : StringsKt.replace$default(StringsKt.replace$default(transcodeTemplate, WIDTH, SMALL_WIDTH, false, 4, (Object) null), HEIGHT, SMALL_HEIGHT, false, 4, (Object) null);
    }
}
