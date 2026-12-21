package com.appdynamics.eumagent.runtime.p000private;

import ch.qos.logback.core.CoreConstants;
import com.appdynamics.eumagent.runtime.crashes.ProcMapInfo;
import com.appdynamics.eumagent.runtime.logging.ADLog;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class ab {
    private static BigInteger c = new BigInteger("ffffffffffffffff", 16);
    final a[] a;
    final boolean b;

    static class b {
        public String a;
        public long b;

        b(String str, long j) {
            this.a = str;
            this.b = j;
        }

        public final String toString() {
            return this.a + " + " + this.b;
        }
    }

    class a {
        public final BigInteger a;
        public final ProcMapInfo.a b;
        public final long c;
        public b d;

        a(BigInteger bigInteger, ProcMapInfo.a aVar) {
            this.a = bigInteger;
            this.b = aVar;
            if (aVar != null) {
                this.c = bigInteger.subtract(aVar.a).longValue();
            } else {
                this.c = 0L;
            }
        }
    }

    ab(BigInteger[] bigIntegerArr, ProcMapInfo procMapInfo) {
        ProcMapInfo.a value;
        Map.Entry<BigInteger, ProcMapInfo.a> entryFloorEntry;
        int length = bigIntegerArr.length;
        a[] aVarArr = new a[length];
        boolean z = false;
        for (int i = 0; i < length; i++) {
            BigInteger bigInteger = bigIntegerArr[i];
            if (c.equals(bigInteger)) {
                if (i != 31) {
                    throw new IllegalArgumentException("Found truncation mark at position: ".concat(String.valueOf(i)));
                }
                aVarArr = (a[]) Arrays.copyOf(aVarArr, i);
                z = true;
                break;
            }
            if (bigInteger == null || BigInteger.ZERO.equals(bigInteger) || c.equals(bigInteger) || (entryFloorEntry = procMapInfo.a.floorEntry(bigInteger)) == null || entryFloorEntry.getKey() == null || (value = entryFloorEntry.getValue()) == null || bigInteger.compareTo(value.b) >= 0) {
                value = null;
            }
            aVarArr[i] = new a(bigInteger, value);
        }
        this.b = z;
        this.a = aVarArr;
        ADLog.log(1, "Native Stack frames found: %d", aVarArr.length);
    }

    public final String toString() {
        return "NativeStackInfo{stackFrames=" + Arrays.toString(this.a) + ", isTruncated=" + this.b + CoreConstants.CURLY_RIGHT;
    }
}
