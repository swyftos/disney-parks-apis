package com.assaabloy.seos.access.util;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.os.Process;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.internal.e;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.s;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes13.dex */
public class InvalidCounterException extends SeosException {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10;
    private static int $11;
    private static char[] b;
    private static int c;
    private static int e;
    private final short expectedCounter;

    /* JADX WARN: Code duplicated, block: B:10:0x0027  */
    /* JADX WARN: Code duplicated, block: B:8:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x0029). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0027
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$e(byte r5, int r6, byte r7) {
        /*
            int r5 = r5 * 3
            int r0 = 1 - r5
            int r6 = r6 * 2
            int r6 = r6 + 4
            byte[] r1 = com.assaabloy.seos.access.util.InvalidCounterException.$$c
            int r7 = 120 - r7
            byte[] r0 = new byte[r0]
            r2 = 0
            int r5 = 0 - r5
            r3 = r7
            if (r1 != 0) goto L17
            r4 = r2
            r7 = r6
            goto L29
        L17:
            r7 = r6
            r6 = r3
            r3 = r2
        L1a:
            byte r4 = (byte) r6
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r5) goto L27
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            return r5
        L27:
            r3 = r1[r7]
        L29:
            int r6 = r6 + r3
            int r7 = r7 + 1
            r3 = r4
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.util.InvalidCounterException.$$e(byte, int, byte):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        e = 0;
        c = 1;
        b = new char[]{31622, 31519, 31511, 31509, 31514, 31511, 31522, 31553, 31546, 31514, 31506, 31509, 31514, 31511, 31506, 31537, 31538, 31535, 31509, 31513, 31508, 31506, 31504, 31675, 31586, 31586, 31603, 31603, 31590, 31588, 31590, 31586, 31610, 31614, 31586, 31590, 31592, 31600, 31602, 31588, 31614, 31601, 31472, 31535, 31545, 31514, 31474, 31472, 31500, 31496, 31492, 31500, 31472, 31502, 31472, 31517, 31517, 31500, 31500, 31498, 31497, 31499, 31501, 31474, 31502, 31496, 31531, 31530, 31499, 31472, 31475, 31502, 31499, 31475, 31507, 31482, 31461, 31487, 31468, 31456, 31719, 31674, 31644, 31643, 31673, 31676, 31643, 31643, 31646, 31649, 31677, 31644, 31643, 31639, 31672, 31672, 31636, 31635, 31643, 31646, 31639, 31636, 31633, 31639, 31640, 31673, 31648, 31642, 31681, 31633, 31636, 31639, 31646, 31643, 31635, 31636, 31673, 31678, 31616, 31643, 31640, 31720};
    }

    public InvalidCounterException(short s) {
        super("Random ICC validation failed");
        this.expectedCounter = s;
    }

    private static void a(int[] iArr, boolean z, String str, Object[] objArr) throws Throwable {
        byte[] bArr;
        int i;
        int i2;
        String str2 = str;
        Object bytes = str2;
        if (str2 != null) {
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr2 = (byte[]) bytes;
        s sVar = new s();
        int i3 = 0;
        int i4 = iArr[0];
        int i5 = iArr[1];
        int i10 = 2;
        int i11 = iArr[2];
        int i12 = iArr[3];
        char[] cArr = b;
        Class cls = Integer.TYPE;
        if (cArr != null) {
            int length = cArr.length;
            char[] cArr2 = new char[length];
            $10 = ($11 + 35) % 128;
            int i13 = 0;
            while (i13 < length) {
                try {
                    int i14 = i10;
                    Object[] objArr2 = {Integer.valueOf(cArr[i13])};
                    Object objE = e.e(150973853);
                    if (objE == null) {
                        int iRed = 1934 - Color.red(i3);
                        int i15 = 19 - (ExpandableListView.getPackedPositionForChild(i3, i3) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(i3, i3) == 0L ? 0 : -1));
                        char cArgb = (char) Color.argb(i3, i3, i3, i3);
                        byte b2 = (byte) i3;
                        byte b3 = b2;
                        objE = e.a(iRed, i15, cArgb, -1365535612, false, $$e(b2, b3, b3), new Class[]{cls});
                    }
                    cArr2[i13] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i13++;
                    i10 = i14;
                    bArr2 = bArr2;
                    i3 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            bArr = bArr2;
            i = i10;
            $11 = ($10 + 119) % 128;
            cArr = cArr2;
        } else {
            bArr = bArr2;
            i = 2;
        }
        char[] cArr3 = new char[i5];
        System.arraycopy(cArr, i4, cArr3, 0, i5);
        if (bArr != null) {
            char[] cArr4 = new char[i5];
            sVar.e = 0;
            char c2 = 0;
            while (true) {
                int i16 = sVar.e;
                if (i16 >= i5) {
                    break;
                }
                if (bArr[i16] == 1) {
                    int i17 = $10 + 11;
                    $11 = i17 % 128;
                    if (i17 % 2 == 0) {
                        char c3 = cArr3[i16];
                        Object[] objArr3 = new Object[i];
                        objArr3[1] = Integer.valueOf(c2);
                        objArr3[0] = Integer.valueOf(c3);
                        Object objE2 = e.e(-755456832);
                        if (objE2 == null) {
                            byte b4 = (byte) 0;
                            byte b5 = b4;
                            objE2 = e.a(1659 - View.combineMeasuredStates(0, 0), (ViewConfiguration.getPressedStateDuration() >> 16) + 19, (char) (Process.myTid() >> 22), 1956421081, false, $$e(b4, b5, (byte) (b5 + 2)), new Class[]{cls, cls});
                        }
                        cArr4[i16] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                        int i18 = 59 / 0;
                    } else {
                        Object[] objArr4 = {Integer.valueOf(cArr3[i16]), Integer.valueOf(c2)};
                        Object objE3 = e.e(-755456832);
                        if (objE3 == null) {
                            byte b10 = (byte) 0;
                            byte b11 = b10;
                            objE3 = e.a(1659 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 20, (char) (ViewConfiguration.getScrollBarSize() >> 8), 1956421081, false, $$e(b10, b11, (byte) (b11 + 2)), new Class[]{cls, cls});
                        }
                        cArr4[i16] = ((Character) ((Method) objE3).invoke(null, objArr4)).charValue();
                    }
                } else {
                    Object[] objArr5 = {Integer.valueOf(cArr3[i16]), Integer.valueOf(c2)};
                    Object objE4 = e.e(511204739);
                    if (objE4 == null) {
                        byte b12 = (byte) 0;
                        byte b13 = b12;
                        objE4 = e.a((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 1621, 18 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0), (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16), -1206098790, false, $$e(b12, b13, (byte) (b13 + 3)), new Class[]{cls, cls});
                    }
                    cArr4[i16] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                }
                c2 = cArr4[sVar.e];
                Object[] objArr6 = {sVar, sVar};
                Object objE5 = e.e(-258857249);
                if (objE5 == null) {
                    objE5 = e.a(420 - ImageFormat.getBitsPerPixel(0), MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 56, (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0), 1458970566, false, "w", new Class[]{Object.class, Object.class});
                }
                ((Method) objE5).invoke(null, objArr6);
                i = 2;
            }
            cArr3 = cArr4;
        }
        if (i12 > 0) {
            char[] cArr5 = new char[i5];
            i2 = 0;
            System.arraycopy(cArr3, 0, cArr5, 0, i5);
            int i19 = i5 - i12;
            System.arraycopy(cArr5, 0, cArr3, i19, i12);
            System.arraycopy(cArr5, i12, cArr3, 0, i19);
        } else {
            i2 = 0;
        }
        if (z) {
            $11 = ($10 + 3) % 128;
            char[] cArr6 = new char[i5];
            sVar.e = i2;
            while (true) {
                int i20 = sVar.e;
                if (i20 >= i5) {
                    break;
                }
                $11 = ($10 + 111) % 128;
                cArr6[i20] = cArr3[(i5 - i20) - 1];
                sVar.e = i20 + 1;
            }
            cArr3 = cArr6;
        }
        if (i11 > 0) {
            sVar.e = 0;
            while (true) {
                int i21 = sVar.e;
                if (i21 >= i5) {
                    break;
                }
                int i22 = $11 + 21;
                $10 = i22 % 128;
                if (i22 % 2 != 0) {
                    cArr3[i21] = (char) (cArr3[i21] >>> iArr[3]);
                } else {
                    cArr3[i21] = (char) (cArr3[i21] - iArr[2]);
                    i21++;
                }
                sVar.e = i21;
            }
        }
        objArr[0] = new String(cArr3);
    }

    /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
        java.util.NoSuchElementException
        	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
        	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
        	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
        	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
        	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
        */
    public static java.lang.Object[] d(android.content.Context r33, int r34, int r35, int r36) {
        /*
            Method dump skipped, instruction units count: 2118
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.util.InvalidCounterException.d(android.content.Context, int, int, int):java.lang.Object[]");
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x0030). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void f(int r6, short r7, int r8, java.lang.Object[] r9) {
        /*
            byte[] r0 = com.assaabloy.seos.access.util.InvalidCounterException.$$a
            int r7 = r7 + 4
            int r8 = 100 - r8
            int r6 = r6 * 3
            int r1 = 1 - r6
            byte[] r1 = new byte[r1]
            r2 = 0
            int r6 = 0 - r6
            if (r0 != 0) goto L16
            r3 = r0
            r4 = r2
            r0 = r8
            r8 = r7
            goto L30
        L16:
            r3 = r2
        L17:
            int r7 = r7 + 1
            byte r4 = (byte) r8
            r1[r3] = r4
            if (r3 != r6) goto L26
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L26:
            int r3 = r3 + 1
            r4 = r0[r7]
            r5 = r8
            r8 = r7
            r7 = r4
            r4 = r3
            r3 = r0
            r0 = r5
        L30:
            int r7 = -r7
            int r7 = r7 + r0
            r0 = r8
            r8 = r7
            r7 = r0
            r0 = r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.util.InvalidCounterException.f(int, short, int, java.lang.Object[]):void");
    }

    static void init$0() {
        $$a = new byte[]{123, 37, 23, 109};
        $$b = 95;
    }

    static void init$1() {
        $$c = new byte[]{78, -25, 50, -74};
        $$d = 169;
    }

    public int expectedCounter() {
        int i = e;
        short s = this.expectedCounter;
        c = (i + 25) % 128;
        return s;
    }
}
