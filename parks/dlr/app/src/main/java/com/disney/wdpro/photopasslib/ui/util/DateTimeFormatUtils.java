package com.disney.wdpro.photopasslib.ui.util;

import android.content.Context;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.profile_ui.utils.Constants;
import com.google.common.base.s;
import java.util.Formatter;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/util/DateTimeFormatUtils;", "", "<init>", "()V", "formatTime", "", "context", "Landroid/content/Context;", "timeMillis", "", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DateTimeFormatUtils {
    public static final int $stable = 0;

    @NotNull
    public static final DateTimeFormatUtils INSTANCE = new DateTimeFormatUtils();

    private DateTimeFormatUtils() {
    }

    @NotNull
    public final String formatTime(@Nullable Context context, int timeMillis) {
        s.u(context, "context cannot be null", new Object[0]);
        if (timeMillis < 0) {
            return "";
        }
        int i = timeMillis / Constants.MILLIS_PER_SECOND;
        int i2 = i % 60;
        int i3 = (i / 60) % 60;
        int i4 = i / 3600;
        Formatter formatter = new Formatter(new StringBuilder(), Locale.getDefault());
        if (i4 > 0) {
            String string = formatter.format(context != null ? context.getString(R.string.time_format_hour_min_sec) : null, Integer.valueOf(i4), Integer.valueOf(i3), Integer.valueOf(i2)).toString();
            Intrinsics.checkNotNull(string);
            return string;
        }
        String string2 = formatter.format(context != null ? context.getString(R.string.time_format_min_sec) : null, Integer.valueOf(i3), Integer.valueOf(i2)).toString();
        Intrinsics.checkNotNull(string2);
        return string2;
    }
}
