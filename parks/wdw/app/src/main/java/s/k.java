package s;

import android.content.Context;
import androidx.core.app.NotificationCompat;

/* JADX INFO: loaded from: classes.dex */
class k {
    static String a(Context context, int i6) {
        if (context == null) {
            return "";
        }
        if (i6 == 1) {
            return context.getString(s.fingerprint_error_hw_not_available);
        }
        if (i6 != 7) {
            switch (i6) {
                case NotificationCompat.Action.SEMANTIC_ACTION_THUMBS_DOWN /* 9 */:
                    break;
                case 10:
                    return context.getString(s.fingerprint_error_user_canceled);
                case 11:
                    return context.getString(s.fingerprint_error_no_fingerprints);
                case 12:
                    return context.getString(s.fingerprint_error_hw_not_present);
                default:
                    return context.getString(s.default_error_msg);
            }
        }
        return context.getString(s.fingerprint_error_lockout);
    }

    static boolean b(int i6) {
        switch (i6) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 7:
            case 8:
            case NotificationCompat.Action.SEMANTIC_ACTION_THUMBS_DOWN /* 9 */:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return true;
            case 6:
            default:
                return false;
        }
    }
}
