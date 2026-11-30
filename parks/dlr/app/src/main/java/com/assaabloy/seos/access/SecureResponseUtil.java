package com.assaabloy.seos.access;

import com.assaabloy.seos.access.apdu.StatusWord;
import com.assaabloy.seos.access.internal.b.f;
import com.assaabloy.seos.access.internal.b.j;
import com.assaabloy.seos.access.internal.b.o;
import com.assaabloy.seos.access.internal.util.ArrayUtils;
import com.assaabloy.seos.access.internal.util.HexUtils;
import org.slf4j.Logger;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class SecureResponseUtil {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10;
    private static int $11;
    private static int a;
    private static int c;
    private static char[] d;

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$e(short r7, int r8, short r9) {
        /*
            int r7 = r7 + 4
            int r9 = r9 + 117
            int r8 = r8 * 4
            int r8 = 1 - r8
            byte[] r0 = com.assaabloy.seos.access.SecureResponseUtil.$$c
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L13
            r9 = r7
            r3 = r8
            r5 = r2
            goto L28
        L13:
            r3 = r2
        L14:
            int r7 = r7 + 1
            byte r4 = (byte) r9
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r8) goto L23
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L23:
            r3 = r0[r7]
            r6 = r9
            r9 = r7
            r7 = r6
        L28:
            int r3 = -r3
            int r7 = r7 + r3
            r3 = r9
            r9 = r7
            r7 = r3
            r3 = r5
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.SecureResponseUtil.$$e(short, int, short):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        a = 0;
        c = 1;
        d = new char[]{31678, 31593, 31590, 31601, 31632, 31625, 31593, 31585, 31588, 31593, 31590, 31585, 31616, 31617, 31614, 31588, 31592, 31587, 31585, 31615, 31586, 31598, 31590, 31680, 31634, 31638, 31642, 31646, 31616, 31656, 31658, 31644, 31638, 31643, 31642, 31642, 31659, 31659, 31646, 31644, 31646, 31689, 31645, 31645, 31662, 31662, 31617, 31647, 31617, 31645, 31637, 31641, 31645, 31617, 31619, 31659, 31690, 31648, 31617, 31650, 31652, 31620, 31644, 31647, 31620, 31617, 31644, 31675, 31676, 31641, 31647, 31619, 31646, 31644, 31642, 31689, 31645, 31636, 31638, 31641, 31684, 31643, 31643, 31676, 31673, 31643, 31644, 31674, 31673, 31642, 31648, 31673, 31640, 31639, 31633, 31636, 31639, 31646, 31643, 31635, 31636, 31672, 31672, 31639, 31643, 31644, 31677, 31649, 31682, 31673, 31678, 31616, 31643, 31640, 31639, 31633, 31636, 31639, 31646, 31643, 31635, 31720};
    }

    private SecureResponseUtil() {
    }

    /* JADX WARN: Code duplicated, block: B:72:0x024c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:72:0x024c -> B:68:0x0242). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void b(int[] r28, boolean r29, java.lang.String r30, java.lang.Object[] r31) {
        /*
            Method dump skipped, instruction units count: 609
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.SecureResponseUtil.b(int[], boolean, java.lang.String, java.lang.Object[]):void");
    }

    /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
        java.util.NoSuchElementException
        	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
        	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
        	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
        	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
        	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
        */
    public static java.lang.Object[] e(android.content.Context r31, int r32, int r33, int r34) {
        /*
            Method dump skipped, instruction units count: 2184
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.SecureResponseUtil.e(android.content.Context, int, int, int):java.lang.Object[]");
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void f(short r6, byte r7, byte r8, java.lang.Object[] r9) {
        /*
            byte[] r0 = com.assaabloy.seos.access.SecureResponseUtil.$$a
            int r7 = r7 * 2
            int r7 = r7 + 4
            int r6 = 100 - r6
            int r8 = r8 * 4
            int r1 = r8 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L16
            r3 = r0
            r4 = r2
            r0 = r7
            r7 = r8
            goto L2e
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r6
            r1[r3] = r4
            if (r3 != r8) goto L24
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L24:
            int r3 = r3 + 1
            r4 = r0[r7]
            r5 = r7
            r7 = r6
            r6 = r4
            r4 = r3
            r3 = r0
            r0 = r5
        L2e:
            int r0 = r0 + 1
            int r6 = -r6
            int r6 = r6 + r7
            r7 = r0
            r0 = r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.SecureResponseUtil.f(short, byte, byte, java.lang.Object[]):void");
    }

    static void init$0() {
        $$a = new byte[]{70, -45, 102, 25};
        $$b = 224;
    }

    static void init$1() {
        $$c = new byte[]{10, -106, 126, 55};
        $$d = 148;
    }

    static byte[] parseSecureData(o oVar, byte[] bArr, StatusWord statusWord, Logger logger) {
        f fVarD = f.d(bArr);
        oVar.b(fVarD, statusWord);
        byte[] bArrD = new byte[0];
        j jVarB = fVarD.b(f.b.CRYPTOGRAM);
        if (jVarB != null) {
            c = (a + 89) % 128;
            bArrD = oVar.d(ArrayUtils.copy(jVarB.b));
            HexUtils.toHex(bArrD);
        }
        int i = c + 105;
        a = i % 128;
        if (i % 2 == 0) {
            return bArrD;
        }
        throw null;
    }
}
