package rrdmyaixwdidvtq;

import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import kotlin.Metadata;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕΰΰΰΰϕΰ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/inmobile/sse/utilities/BiometricUtil;", "", "()V", "biometricErrorString", "", AnalyticsConstants.WEB_FLOW_ERROR_CODE, "", "biometricErrorString$sse_stNormalRelease", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class C0664 {

    /* JADX INFO: renamed from: ф04440444фффф, reason: contains not printable characters */
    public static int f442704440444 = 0;

    /* JADX INFO: renamed from: ф0444ф0444ффф, reason: contains not printable characters */
    public static int f442804440444 = 2;

    /* JADX INFO: renamed from: фф0444фффф, reason: contains not printable characters */
    public static int f44290444 = 24;

    /* JADX INFO: renamed from: ффф0444ффф, reason: contains not printable characters */
    public static int f44300444 = 1;

    /* JADX INFO: renamed from: ѸѸ0478Ѹ04780478Ѹ, reason: contains not printable characters */
    public static final C0664 f4431047804780478 = new C0664();

    static {
        int iM1102504440444 = m1102504440444();
        int i = f44300444;
        if ((iM1102504440444 * (iM1102504440444 + i)) % f442804440444 != 0) {
            int i2 = f44290444;
            if (((i + i2) * i2) % m110260444() != f442704440444) {
                f44290444 = m1102504440444();
                f442704440444 = 46;
            }
            f44290444 = m1102504440444();
            f442704440444 = m1102504440444();
        }
    }

    private C0664() {
    }

    /* JADX INFO: renamed from: ф044404440444ффф, reason: contains not printable characters */
    public static int m11024044404440444() {
        return 0;
    }

    /* JADX INFO: renamed from: фф04440444ффф, reason: contains not printable characters */
    public static int m1102504440444() {
        return 77;
    }

    /* JADX INFO: renamed from: фффф0444фф, reason: contains not printable characters */
    public static int m110260444() {
        return 2;
    }

    /* JADX INFO: renamed from: ЃЃ04030403ЃЃЃ, reason: contains not printable characters */
    public final String m1102704030403(int i) {
        int i2 = f44290444;
        if (((f44300444 + i2) * i2) % f442804440444 != m11024044404440444()) {
            f44290444 = 62;
            f442704440444 = m1102504440444();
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
                int i3 = f44290444;
                if (((f44300444 + i3) * i3) % f442804440444 != f442704440444) {
                    f44290444 = m1102504440444();
                    f442704440444 = 25;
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
