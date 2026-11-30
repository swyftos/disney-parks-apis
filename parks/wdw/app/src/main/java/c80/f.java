package c80;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: classes27.dex */
@Instrumented
public class f {
    public static final byte[] RAND_A_BYTES_DEFAULT = {94, -6, -5, -98, -116, -21, -80, -50, -1, 122, 63, 83, -22, -83, -20, -71};
    private static final String TAG = "PICCOperationsUtil";

    public static String a(byte[] bArr) {
        return d.INSTANCE.a(bArr);
    }

    public static String b(String str, String str2) throws Exception {
        byte[] bArrC = b.c(str);
        byte[] bArrC2 = b.c(str2);
        byte[] bArrB = new a().b(b.a(RAND_A_BYTES_DEFAULT, b.e(new a().c(bArrC2, null, bArrC))), bArrC2, bArrC);
        String upperCase = b.g(bArrB).toUpperCase();
        LogInstrumentation.d(TAG, "ACTUAL SOP  -->  " + a(bArrB).toUpperCase() + "  VJ   " + b.g(bArrB).toUpperCase());
        return upperCase;
    }

    public static byte[] c(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[bArr.length + bArr2.length];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        return bArr3;
    }

    public static byte[] d(byte[] bArr, byte[] bArr2) {
        return new byte[]{bArr[0], bArr[1], bArr[2], bArr[3], bArr2[0], bArr2[1], bArr2[2], bArr2[3], bArr[12], bArr[13], bArr[14], bArr[15], bArr2[12], bArr2[13], bArr2[14], bArr2[15]};
    }
}
