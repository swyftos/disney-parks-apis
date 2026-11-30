package com.assaabloy.seos.c.c;

import android.os.Process;
import android.os.SystemClock;
import com.assaabloy.seos.access.crypto.EccPrivateKey;
import com.assaabloy.seos.access.crypto.EncryptionAlgorithm;
import com.assaabloy.seos.access.crypto.SymmetricKey;
import com.assaabloy.seos.c.j.r;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public interface i {
    public static final i b = new i() { // from class: com.assaabloy.seos.c.c.i.1
        private static int a = 1;
        private static int c;

        private static /* synthetic */ Object c(Object[] objArr) {
            int i = a + 89;
            c = i % 128;
            if (i % 2 != 0) {
                r.e();
                throw null;
            }
            r rVarE = r.e();
            int i2 = c;
            int i3 = (i2 & 105) + (i2 | 105);
            a = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 40 / 0;
            }
            return rVarE;
        }

        public static /* synthetic */ Object d(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i10) {
            int i11 = i4 | i3;
            int i12 = ~i3;
            int i13 = ~i2;
            int i14 = ~(i12 | i13);
            int i15 = ~i4;
            int i16 = i14 | (~(i15 | i2));
            int i17 = ~(i13 | i4);
            int i18 = i16 | i17;
            int i19 = (~(i2 | i15 | i3)) | i17;
            int i20 = i4 + i3 + i10 + (1881146393 * i) + ((-1035018111) * i5);
            int i21 = i20 * i20;
            int i22 = ((i4 * (-1924067824)) - 304087040) + ((-1924067824) * i3) + (i11 * (-674303503)) + ((-674303503) * i18) + (674303503 * i19) + (1696595968 * i10) + (1612709888 * i) + ((-182452224) * i5) + ((-1611137024) * i21);
            int i23 = (i4 * (-928100048)) + 945860906 + (i3 * (-928100048)) + (i11 * (-189)) + (i18 * (-189)) + (i19 * 189) + (i10 * (-928100237)) + (i * (-1331189957)) + (i5 * 1329932787) + (i21 * 1550319616);
            int i24 = i22 + (i23 * i23 * 1690828800);
            if (i24 == 1) {
                return e(objArr);
            }
            if (i24 == 2) {
                return c(objArr);
            }
            int i25 = c;
            a = ((i25 ^ 91) + ((i25 & 91) << 1)) % 128;
            r rVarE = r.e();
            a = (c + 109) % 128;
            return rVarE;
        }

        private static /* synthetic */ Object e(Object[] objArr) {
            int i = c;
            int i2 = ((i ^ 89) - (~((i & 89) << 1))) - 1;
            a = i2 % 128;
            int i3 = i2 % 2;
            r rVarE = r.e();
            if (i3 == 0) {
                int i4 = 36 / 0;
            }
            a = (c + 3) % 128;
            return rVarE;
        }

        @Override // com.assaabloy.seos.c.c.i
        public final r<SymmetricKey> b(byte[] bArr) {
            return (r) d((int) Runtime.getRuntime().maxMemory(), new Object[]{this, bArr}, (int) Process.getElapsedCpuTime(), -332053874, 332053874, (int) Process.getStartElapsedRealtime(), Thread.activeCount());
        }

        @Override // com.assaabloy.seos.c.c.i
        public final r<EccPrivateKey> e(byte[] bArr) {
            return (r) d(Process.myTid(), new Object[]{this, bArr}, (int) Process.getStartUptimeMillis(), 1429772348, -1429772346, (int) Runtime.getRuntime().maxMemory(), Process.myPid());
        }

        @Override // com.assaabloy.seos.c.c.i
        public final r<SymmetricKey> d(EncryptionAlgorithm encryptionAlgorithm, byte[] bArr) {
            return (r) d(Process.myTid(), new Object[]{this, encryptionAlgorithm, bArr}, (int) SystemClock.elapsedRealtime(), 443103209, -443103208, (int) SystemClock.elapsedRealtime(), Process.myTid());
        }
    };

    r<SymmetricKey> b(byte[] bArr);

    r<SymmetricKey> d(EncryptionAlgorithm encryptionAlgorithm, byte[] bArr);

    r<EccPrivateKey> e(byte[] bArr);
}
