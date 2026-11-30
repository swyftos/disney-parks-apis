package com.disney.wdpro.photopasslib.util;

import com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailViewActivity;
import com.disney.wdpro.photopasslib.gallery.ui.model.MediaItemUI;
import com.disney.wdpro.photopasslib.gallery.ui.model.MediaType;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0007J,\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0017H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/photopasslib/util/AnalyticsReportingUtil;", "", "<init>", "()V", "TYPE_VIDEO", "", "TYPE_PICTURE", "ASSET_ID", "METADATA_SEMI_COLON_SEPARATOR", "METADATA_COLON_SEPARATOR", "CONTEXT_SUBJECTS", "reportingDateFormat", "Ljava/text/SimpleDateFormat;", "reportingTimeFormat", "getDifferenceDaysFromCurrentDate", "", "date", "Ljava/util/Date;", "trackAttractionAnalytics", "", PhotoPassDetailViewActivity.MEDIA_ITEM_UI, "Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaItemUI;", "guestPhotoListSize", "", "currentMediaPosition", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AnalyticsReportingUtil {

    @NotNull
    private static final String ASSET_ID = "assetid";

    @NotNull
    private static final String CONTEXT_SUBJECTS = "subjects";

    @NotNull
    private static final String METADATA_COLON_SEPARATOR = ":";

    @NotNull
    private static final String METADATA_SEMI_COLON_SEPARATOR = ";";

    @NotNull
    private static final String TYPE_PICTURE = "pic";

    @NotNull
    private static final String TYPE_VIDEO = "vid";

    @NotNull
    public static final AnalyticsReportingUtil INSTANCE = new AnalyticsReportingUtil();

    @NotNull
    private static final SimpleDateFormat reportingDateFormat = new SimpleDateFormat("yyyy/MM/dd", Locale.getDefault());

    @NotNull
    private static final SimpleDateFormat reportingTimeFormat = new SimpleDateFormat("h:mma", Locale.getDefault());
    public static final int $stable = 8;

    private AnalyticsReportingUtil() {
    }

    @JvmStatic
    public static final synchronized long getDifferenceDaysFromCurrentDate(@Nullable Date date) throws ParseException {
        int i;
        long j = 0;
        if (date == null) {
            return 0L;
        }
        try {
            Calendar calendar = Calendar.getInstance();
            Date time = calendar.getTime();
            SimpleDateFormat simpleDateFormat = reportingDateFormat;
            calendar.setTime(simpleDateFormat.parse(simpleDateFormat.format(time)));
            Object objClone = calendar.clone();
            Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type java.util.Calendar");
            Calendar calendar2 = (Calendar) objClone;
            calendar2.setTime(simpleDateFormat.parse(simpleDateFormat.format(date)));
            if (calendar.before(calendar2)) {
                Intrinsics.checkNotNull(calendar);
                i = -1;
            } else {
                calendar2 = calendar;
                calendar = calendar2;
                i = 1;
            }
            while (calendar.before(calendar2)) {
                calendar.add(5, 1);
                j++;
            }
            return j * ((long) i);
        } catch (Throwable th) {
            throw th;
        }
    }

    @JvmStatic
    @NotNull
    public static final Map<String, String> trackAttractionAnalytics(@NotNull MediaItemUI mediaItemUI, int guestPhotoListSize, int currentMediaPosition) {
        Intrinsics.checkNotNullParameter(mediaItemUI, PhotoPassDetailViewActivity.MEDIA_ITEM_UI);
        HashMap map = new HashMap();
        StringBuilder sb = new StringBuilder();
        Date captureDate = mediaItemUI.getCaptureDate();
        if (captureDate != null) {
            sb.append(reportingDateFormat.format(captureDate));
            sb.append(";");
            sb.append(reportingTimeFormat.format(captureDate));
            sb.append(";");
            try {
                sb.append(getDifferenceDaysFromCurrentDate(captureDate));
                sb.append(";");
            } catch (ParseException | Exception unused) {
            } finally {
                sb.append(mediaItemUI.getAttractionId());
                map.put("subjects", sb.toString());
            }
        }
        StringBuilder sb2 = new StringBuilder();
        if (MediaType.PICTURE == mediaItemUI.getMediaType()) {
            sb2.append(TYPE_PICTURE);
        } else {
            sb2.append(TYPE_VIDEO);
        }
        sb2.append(METADATA_COLON_SEPARATOR);
        sb2.append(mediaItemUI.getEncounterName());
        sb2.append(METADATA_COLON_SEPARATOR);
        sb2.append(mediaItemUI.getMediaId());
        sb2.append(METADATA_COLON_SEPARATOR);
        sb2.append(currentMediaPosition);
        sb2.append(METADATA_COLON_SEPARATOR);
        sb2.append(guestPhotoListSize);
        map.put("assetid", sb2.toString());
        return map;
    }
}
