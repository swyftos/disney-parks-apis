package apptentive.com.android.feedback.utils;

import apptentive.com.android.core.TypeAliasesKt;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DateUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001e\u0010\u0000\u001a\u00020\u00012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0001H\u0007\u001a\u0014\u0010\u0006\u001a\u00020\u00012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004H\u0007¨\u0006\u0007"}, d2 = {"convertToDate", "", "timeInterval", "", "Lapptentive/com/android/core/TimeInterval;", "pattern", "convertToGroupDate", "apptentive-feedback_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class DateUtilsKt {
    public static /* synthetic */ String convertToDate$default(double d, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "MM/dd/yyyy";
        }
        return convertToDate(d, str);
    }

    public static final String convertToDate(double d, String str) {
        Intrinsics.checkNotNullParameter(str, "pattern");
        String str2 = new SimpleDateFormat(str, Locale.US).format(new Date(TypeAliasesKt.toMilliseconds(d)));
        Intrinsics.checkNotNullExpressionValue(str2, "dateFormat.format(Date(t…liseconds(timeInterval)))");
        return str2;
    }

    public static final String convertToGroupDate(double d) {
        long milliseconds = TypeAliasesKt.toMilliseconds(d);
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(milliseconds);
        if (calendar2.get(1) < calendar.get(1)) {
            String str = new SimpleDateFormat("MMMM d, yyyy", Locale.getDefault()).format(new Date(milliseconds));
            Intrinsics.checkNotNullExpressionValue(str, "{\n            val dateFo…ate(createdAt))\n        }");
            return str;
        }
        if (milliseconds < calendar.getTimeInMillis() - (((long) 6) * 86400000)) {
            String str2 = new SimpleDateFormat("MMMM d", Locale.getDefault()).format(new Date(milliseconds));
            Intrinsics.checkNotNullExpressionValue(str2, "{\n            val dateFo…ate(createdAt))\n        }");
            return str2;
        }
        String str3 = new SimpleDateFormat("EEEE, MMMM d", Locale.getDefault()).format(new Date(milliseconds));
        Intrinsics.checkNotNullExpressionValue(str3, "{\n            val dateFo…ate(createdAt))\n        }");
        return str3;
    }
}
