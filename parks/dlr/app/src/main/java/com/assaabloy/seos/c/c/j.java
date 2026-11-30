package com.assaabloy.seos.c.c;

import android.os.Process;
import android.os.SystemClock;
import com.assaabloy.seos.access.crypto.EncryptionAlgorithm;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public interface j {
    public static final j c = new j() { // from class: com.assaabloy.seos.c.c.j.4
        private static int a = 1;
        private static int b;

        private static /* synthetic */ Object a(Object[] objArr) {
            byte[] bArr = (byte[]) objArr[2];
            int i = (b + 75) % 128;
            a = i;
            int i2 = i + 3;
            b = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 58 / 0;
            }
            return bArr;
        }

        public static /* synthetic */ Object b(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i10) {
            int i11 = ~((~i4) | i | i10);
            int i12 = ~((~i) | i4);
            int i13 = ~i10;
            int i14 = i12 | (~(i13 | i4));
            int i15 = ~(i13 | i);
            int i16 = i4 + i + i3 + ((-1568348280) * i5) + (1617068012 * i2);
            int i17 = i16 * i16;
            int i18 = (((-430874860) * i4) - 739508224) + (1544986862 * i) + (i11 * 987930861) + ((-987930861) * i14) + (987930861 * i15) + (557056000 * i3) + ((-1885339648) * i5) + (1743781888 * i2) + (858456064 * i17);
            int i19 = (i4 * (-973781596)) + 539565670 + (i * (-973779706)) + (i11 * 945) + (i14 * (-945)) + (i15 * 945) + (i3 * (-973780651)) + (i5 * 424585256) + (i2 * 537576796) + (i17 * 1078394880);
            int i20 = i18 + (i19 * i19 * 192741376);
            if (i20 == 1) {
                return a(objArr);
            }
            if (i20 == 2) {
                byte[] bArr = (byte[]) objArr[1];
                int i21 = a;
                int i22 = ((i21 | 112) << 1) - (i21 ^ 112);
                b = ((i22 ^ (-1)) + (i22 << 1)) % 128;
                return bArr;
            }
            byte[] bArr2 = (byte[]) objArr[1];
            int i23 = a;
            int i24 = i23 ^ 103;
            int i25 = -(-((i23 & 103) << 1));
            int i26 = ((i24 & i25) + (i25 | i24)) % 128;
            b = i26;
            int i27 = i26 & 3;
            int i28 = (i26 ^ 3) | i27;
            a = ((i27 ^ i28) + ((i27 & i28) << 1)) % 128;
            return bArr2;
        }

        @Override // com.assaabloy.seos.c.c.j
        public final byte[] c(byte[] bArr) {
            Object[] objArr = {this, bArr};
            int elapsedCpuTime = (int) Process.getElapsedCpuTime();
            return (byte[]) b(1448571851, Thread.currentThread().getPriority(), objArr, (int) Thread.currentThread().getId(), -1448571849, (int) Runtime.getRuntime().maxMemory(), elapsedCpuTime);
        }

        @Override // com.assaabloy.seos.c.c.j
        public final byte[] d(byte[] bArr) {
            Object[] objArr = {this, bArr};
            int elapsedCpuTime = (int) Process.getElapsedCpuTime();
            return (byte[]) b(482478118, (int) Process.getElapsedCpuTime(), objArr, Process.myTid(), -482478118, (int) SystemClock.uptimeMillis(), elapsedCpuTime);
        }

        @Override // com.assaabloy.seos.c.c.j
        public final byte[] a(EncryptionAlgorithm encryptionAlgorithm, byte[] bArr) {
            Object[] objArr = {this, encryptionAlgorithm, bArr};
            int iUptimeMillis = (int) SystemClock.uptimeMillis();
            return (byte[]) b(1363944547, (int) SystemClock.elapsedRealtime(), objArr, Process.myPid(), -1363944546, (int) Runtime.getRuntime().freeMemory(), iUptimeMillis);
        }
    };

    byte[] a(EncryptionAlgorithm encryptionAlgorithm, byte[] bArr);

    byte[] c(byte[] bArr);

    default void d(List<byte[]> list) {
    }

    byte[] d(byte[] bArr);
}
