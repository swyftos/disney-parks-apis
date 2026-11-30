package x70;

import c80.b;
import c80.c;
import c80.e;
import c80.f;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: classes27.dex */
@Instrumented
public class a {
    private static final String TAG = "DesfireEV1AdapterImpl";

    private static byte[] b(byte[] bArr) {
        int length = bArr.length;
        float f = length / 16.0f;
        if (f <= 0.0f) {
            return bArr;
        }
        int iCeil = (((int) Math.ceil(f)) * 16) - length;
        byte[] bArr2 = new byte[iCeil];
        for (int i = 0; i < iCeil; i++) {
            bArr2[i] = 0;
        }
        return b.a(bArr, bArr2);
    }

    private static byte[] c(byte[] bArr) {
        e eVar = new e();
        byte[] bArrB = eVar.b();
        LogInstrumentation.d(TAG, "WRITE_CMD_STEP1 : DesFire write command : " + f.a(bArrB));
        byte[] bArrA = eVar.a(bArr);
        LogInstrumentation.d(TAG, "WRITE_CMD_STEP2 : Get Data Length as 3 Bytes : " + f.a(bArrA));
        byte[] bArrC = f.c(bArrB, bArrA);
        LogInstrumentation.d(TAG, "WRITE_CMD_STEP3 : Append Command with length : " + f.a(bArrC));
        byte[] bArrC2 = f.c(bArrC, bArr);
        LogInstrumentation.d(TAG, "WRITE_CMD_STEP4 : Append Data with CommandPluslength as CRC32 Input : " + f.a(bArrC2));
        return bArrC2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <L, T> L a(T... tArr) throws Exception {
        return (L) f.b((String) tArr[0], (String) tArr[1]);
    }

    public byte[] d(byte[] bArr, byte[] bArr2) {
        return f.d(bArr, bArr2);
    }

    public byte[] e(byte[] bArr, byte[] bArr2) {
        byte[] bArrA = c.a(c(bArr));
        LogInstrumentation.d(TAG, "WRITE_CMD_STEP5 : Generated CRC32 is : " + f.a(bArrA));
        byte[] bArrC = f.c(bArr, bArrA);
        LogInstrumentation.d(TAG, "WRITE_CMD_STEP6 : Data Concatenated with CRC32 is : " + f.a(bArrC));
        byte[] bArrB = b(bArrC);
        LogInstrumentation.d(TAG, "WRITE_CMD_STEP7 : Data padding with 0 to make it divisible by 16 : " + f.a(bArrB));
        byte[] bArrE = new c80.a().e(bArrB, bArr2);
        LogInstrumentation.d(TAG, "WRITE_CMD_STEP8 : Encrypted Data to be encoded : " + f.a(bArrE));
        return bArrE;
    }
}
