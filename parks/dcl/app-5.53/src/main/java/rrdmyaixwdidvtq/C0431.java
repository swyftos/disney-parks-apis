package rrdmyaixwdidvtq;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import kotlin.Metadata;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕΰΰΰΰϕΰ, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/inmobile/sse/utilities/BiometricUtil;", "", "()V", "biometricErrorString", "", AnalyticsConstants.WEB_FLOW_ERROR_CODE, "", "biometricErrorString$sse_stNormalRelease", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class C0431 {

    /* JADX INFO: renamed from: ф04440444фффф, reason: contains not printable characters */
    public static int f176404440444 = 0;

    /* JADX INFO: renamed from: ф0444ф0444ффф, reason: contains not printable characters */
    public static int f176504440444 = 2;

    /* JADX INFO: renamed from: фф0444фффф, reason: contains not printable characters */
    public static int f17660444 = 24;

    /* JADX INFO: renamed from: ффф0444ффф, reason: contains not printable characters */
    public static int f17670444 = 1;

    /* JADX INFO: renamed from: ѸѸ0478Ѹ04780478Ѹ, reason: contains not printable characters */
    public static final C0431 f1768047804780478 = new C0431();

    static {
        int iM369504440444 = m369504440444();
        int i = f17670444;
        if ((iM369504440444 * (iM369504440444 + i)) % f176504440444 != 0) {
            int i2 = f17660444;
            if (((i + i2) * i2) % m36960444() != f176404440444) {
                f17660444 = m369504440444();
                f176404440444 = 46;
            }
            f17660444 = m369504440444();
            f176404440444 = m369504440444();
        }
    }

    private C0431() {
    }

    /* JADX INFO: renamed from: ф044404440444ффф, reason: contains not printable characters */
    public static int m3694044404440444() {
        return 0;
    }

    /* JADX INFO: renamed from: фф04440444ффф, reason: contains not printable characters */
    public static int m369504440444() {
        return 77;
    }

    /* JADX INFO: renamed from: фффф0444фф, reason: contains not printable characters */
    public static int m36960444() {
        return 2;
    }

    /* JADX INFO: renamed from: ЃЃ04030403ЃЃЃ, reason: contains not printable characters */
    public final String m369704030403(int i) {
        int i2 = f17660444;
        if (((f17670444 + i2) * i2) % f176504440444 != m3694044404440444()) {
            f17660444 = 62;
            f176404440444 = m369504440444();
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
            case 5:
                return "BIOMETRIC_ERROR_CANCELED";
            case 6:
            default:
                return "BIOMETRIC_ERROR_UNKNOWN";
            case 7:
                return "BIOMETRIC_ERROR_LOCKOUT";
            case 8:
                int i3 = f17660444;
                if (((f17670444 + i3) * i3) % f176504440444 != f176404440444) {
                    f17660444 = m369504440444();
                    f176404440444 = 25;
                }
                return "BIOMETRIC_ERROR_VENDOR";
            case 9:
                return "BIOMETRIC_ERROR_LOCKOUT_PERMANENT";
            case 10:
                return "BIOMETRIC_ERROR_USER_CANCELED";
            case 11:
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
