package s;

import android.content.Context;
import com.baidu.location.LocationClient;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
class k {
    static String a(Context context, int i6) {
        if (context == null) {
            return "";
        }
        if (i6 == 1) {
            return context.getString(s.f21544d);
        }
        if (i6 != 7) {
            switch (i6) {
                case LocationClient.LOC_DIAGNOSTIC_TYPE_FAIL_UNKNOWN /* 9 */:
                    break;
                case LocationClient.LOC_DIAGNOSTIC_TYPE_BETTER_OPEN_FINE_PERMISSION /* 10 */:
                    return context.getString(s.f21548h);
                case LocationClient.LOC_DIAGNOSTIC_TYPE_COARSE_FAIL /* 11 */:
                    return context.getString(s.f21547g);
                case 12:
                    return context.getString(s.f21545e);
                default:
                    return context.getString(s.f21542b);
            }
        }
        return context.getString(s.f21546f);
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
            case LocationClient.LOC_DIAGNOSTIC_TYPE_FAIL_UNKNOWN /* 9 */:
            case LocationClient.LOC_DIAGNOSTIC_TYPE_BETTER_OPEN_FINE_PERMISSION /* 10 */:
            case LocationClient.LOC_DIAGNOSTIC_TYPE_COARSE_FAIL /* 11 */:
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
