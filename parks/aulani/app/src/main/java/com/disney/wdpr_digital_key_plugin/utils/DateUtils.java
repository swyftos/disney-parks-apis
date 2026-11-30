package com.disney.wdpr_digital_key_plugin.utils;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DateUtils.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpr_digital_key_plugin/utils/DateUtils;", "", "<init>", "()V", "getServerFormattedDate", "Ljava/util/Date;", "date", "", "wdpr_digital_key_plugin_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class DateUtils {
    @Inject
    public DateUtils() {
    }

    public final Date getServerFormattedDate(String date) {
        Intrinsics.checkNotNullParameter(date, "date");
        Date date2 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US).parse(date);
        Intrinsics.checkNotNullExpressionValue(date2, "parse(...)");
        return date2;
    }
}
