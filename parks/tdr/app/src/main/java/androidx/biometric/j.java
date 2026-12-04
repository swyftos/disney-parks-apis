package androidx.biometric;

import android.content.Context;
import android.util.Log;

/* JADX INFO: compiled from: ErrorUtils.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class j {
    static String a(Context context, int i5) {
        if (context == null) {
            return "";
        }
        if (i5 == 1) {
            return context.getString(R$string.fingerprint_error_hw_not_available);
        }
        if (i5 != 7) {
            switch (i5) {
                case 9:
                    break;
                case 10:
                    return context.getString(R$string.fingerprint_error_user_canceled);
                case 11:
                    return context.getString(R$string.fingerprint_error_no_fingerprints);
                case 12:
                    return context.getString(R$string.fingerprint_error_hw_not_present);
                default:
                    Log.e("BiometricUtils", "Unknown error code: " + i5);
                    return context.getString(R$string.default_error_msg);
            }
        }
        return context.getString(R$string.fingerprint_error_lockout);
    }

    static boolean b(int i5) {
        switch (i5) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case p123z0.e.DOUBLE_FIELD_NUMBER /* 7 */:
            case p123z0.e.BYTES_FIELD_NUMBER /* 8 */:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return true;
            case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
            default:
                return false;
        }
    }
}
