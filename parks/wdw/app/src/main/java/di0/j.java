package di0;

import com.disney.wdpro.family_and_friends_ui.util.Constants;
import com.disney.wdpro.friendsservices.utils.TimeUtility;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class j {
    private static String a(int i) {
        if (i == 0) {
            return "EEEE, MMMM d, yyyy";
        }
        if (i == 1) {
            return TimeUtility.MONTH_DAY_YEAR;
        }
        if (i == 2) {
            return TimeUtility.SHORT_MONTH_DAY_YEAR;
        }
        if (i == 3) {
            return "M/d/yy";
        }
        throw new IllegalArgumentException("Unknown DateFormat style: " + i);
    }

    private static String b(int i) {
        if (i == 0 || i == 1) {
            return "h:mm:ss a z";
        }
        if (i == 2) {
            return "h:mm:ss a";
        }
        if (i == 3) {
            return "h:mm a";
        }
        throw new IllegalArgumentException("Unknown DateFormat style: " + i);
    }

    public static DateFormat c(int i, int i2) {
        return new SimpleDateFormat(a(i) + Constants.WHITE_SPACE_STRING + b(i2), Locale.US);
    }
}
