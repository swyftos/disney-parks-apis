package jq0;

import com.disney.wdpro.opp.dine.common.DinePlanGuestStatus;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrderState;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/inmobile/sse/utilities/BiometricUtil;", "", "<init>", "()V", "", "errorCode", "", "biometricErrorString$sse_stNormalRelease", "(I)Ljava/lang/String;", "biometricErrorString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class w0 {

    @NotNull
    public static final w0 a = new w0();
    public static int b = 24;
    public static int c = 0;
    public static int d = 1;
    public static int e = 2;

    static {
        int iC = c();
        int i = d;
        if ((iC * (iC + i)) % e != 0) {
            int i2 = b;
            if (((i + i2) * i2) % d() != c) {
                b = c();
                c = 46;
            }
            b = c();
            c = c();
        }
    }

    private w0() {
    }

    public static int b() {
        return 0;
    }

    public static int c() {
        return 77;
    }

    public static int d() {
        return 2;
    }

    @NotNull
    public final String a(int i) {
        int i2 = b;
        if (((d + i2) * i2) % e != b()) {
            b = 62;
            c = c();
        }
        switch (i) {
            case 1:
                return "BIOMETRIC_ERROR_HW_UNAVAILABLE";
            case 2:
                return "BIOMETRIC_ERROR_UNABLE_TO_PROCESS";
            case 3:
                return "BIOMETRIC_ERROR_TIMEOUT";
            case 4:
                return "BIOMETRIC_ERROR_NO_SPACE";
            case DinePlanGuestStatus.MULTIPLE_RESERVATIONS /* 5 */:
                return "BIOMETRIC_ERROR_CANCELED";
            case OppOrderState.CANCELLED /* 6 */:
            default:
                return "BIOMETRIC_ERROR_UNKNOWN";
            case OppOrderState.REFUNDED /* 7 */:
                return "BIOMETRIC_ERROR_LOCKOUT";
            case 8:
                int i3 = b;
                if (((d + i3) * i3) % e != c) {
                    b = c();
                    c = 25;
                }
                return "BIOMETRIC_ERROR_VENDOR";
            case OppOrderState.REFUND_FAILED /* 9 */:
                return "BIOMETRIC_ERROR_LOCKOUT_PERMANENT";
            case OppOrderState.SETTLEMENT_FAILED /* 10 */:
                return "BIOMETRIC_ERROR_USER_CANCELED";
            case OppOrderState.NOT_COLLECTED /* 11 */:
                return "BIOMETRIC_ERROR_NO_BIOMETRICS";
            case 12:
                return "BIOMETRIC_ERROR_HW_NOT_PRESENT";
            case 13:
                return "BIOMETRIC_ERROR_NEGATIVE_BUTTON";
            case 14:
                return "BIOMETRIC_ERROR_NO_DEVICE_CREDENTIAL";
            case 15:
                return "BIOMETRIC_ERROR_SECURITY_UPDATE_REQUIRED";
        }
    }
}
