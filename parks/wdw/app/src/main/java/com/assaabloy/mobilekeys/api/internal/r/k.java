package com.assaabloy.mobilekeys.api.internal.r;

import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.MobileKeysCallback;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes13.dex */
public class k extends e {
    private static final byte[] $$d = null;
    private static final int $$e = 0;
    private static final byte[] $$k = null;
    private static final int $$l = 0;
    private static int $10;
    private static int $11;
    private static int b;
    private static char c;
    private static int d;
    private static char[] e;

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$m(int r7, short r8, byte r9) {
        /*
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.r.k.$$k
            int r9 = r9 + 69
            int r7 = r7 * 3
            int r7 = r7 + 4
            int r8 = r8 * 2
            int r8 = r8 + 1
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L16
            r3 = r0
            r5 = r2
            r0 = r9
            r9 = r7
            goto L2b
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r9
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r8) goto L24
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L24:
            r3 = r0[r7]
            r6 = r9
            r9 = r7
            r7 = r3
            r3 = r0
            r0 = r6
        L2b:
            int r7 = -r7
            int r7 = r7 + r0
            int r9 = r9 + 1
            r0 = r9
            r9 = r7
            r7 = r0
            r0 = r3
            r3 = r5
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.r.k.$$m(int, short, byte):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        d = 0;
        b = 1;
        e = new char[]{49155, 62951, 49152, 62970, 62967, 62972, 62945, 62965, 62935, 49167, 62909, 49165, 62964, 62954, 62973, 62948, 62962, 62968, 49166, 49162, 62960, 49153, 49163, 62908, 62944, 62975, 62950, 62924, 62882, 49160, 62966, 62928, 62961, 62947, 62933, 49164};
        c = (char) 49167;
    }

    public k(String str, String str2, com.assaabloy.mobilekeys.api.internal.b.a aVar, com.assaabloy.mobilekeys.api.internal.f.c cVar, com.assaabloy.mobilekeys.api.internal.l.e.a aVar2, MobileKeysCallback mobileKeysCallback, com.assaabloy.mobilekeys.api.internal.statistics.h hVar) {
        super(str, str2, aVar, cVar, aVar2, mobileKeysCallback, hVar);
    }

    private static void i(byte b2, int i, String str, Object[] objArr) throws Throwable {
        int i2;
        char c2;
        int length;
        char[] cArr;
        $11 = ($10 + 101) % 128;
        char[] charArray = str != null ? str.toCharArray() : str;
        com.e.b.f fVar = new com.e.b.f();
        char[] cArr2 = e;
        Class cls = Integer.TYPE;
        char c3 = '0';
        char c4 = 2;
        int i3 = 0;
        if (cArr2 != null) {
            int i4 = $10 + 119;
            $11 = i4 % 128;
            if (i4 % 2 == 0) {
                length = cArr2.length;
                cArr = new char[length];
            } else {
                length = cArr2.length;
                cArr = new char[length];
            }
            int i5 = 0;
            while (i5 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr2[i5])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-725354824);
                    if (objE == null) {
                        int i10 = (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 2117;
                        int i11 = (CdmaCellLocation.convertQuartSecToDecDegrees(i3) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(i3) == 0.0d ? 0 : -1)) + 20;
                        char cLastIndexOf = (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, c3) + 15339);
                        byte b3 = (byte) i3;
                        byte b4 = b3;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(i10, i11, cLastIndexOf, 1923600289, false, $$m(b3, b4, (byte) (b4 + 1)), new Class[]{cls});
                    }
                    cArr[i5] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i5++;
                    $10 = ($11 + 49) % 128;
                    c4 = c4;
                    c3 = '0';
                    i3 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            cArr2 = cArr;
        }
        char c5 = c4;
        Object[] objArr3 = {Integer.valueOf(c)};
        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-725354824);
        char c10 = '\b';
        if (objE2 == null) {
            byte b5 = (byte) 0;
            byte b10 = b5;
            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 2118, (ViewConfiguration.getScrollBarSize() >> 8) + 20, (char) (15338 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0)), 1923600289, false, $$m(b5, b10, (byte) (b10 + 1)), new Class[]{cls});
        }
        char cCharValue = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
        char[] cArr3 = new char[i];
        if (i % 2 != 0) {
            $10 = ($11 + 67) % 128;
            i2 = i - 1;
            cArr3[i2] = (char) (charArray[i2] - b2);
        } else {
            i2 = i;
        }
        char c11 = 1;
        if (i2 > 1) {
            fVar.a = 0;
            while (true) {
                int i12 = fVar.a;
                if (i12 >= i2) {
                    break;
                }
                char c12 = charArray[i12];
                fVar.c = c12;
                char c13 = charArray[i12 + 1];
                fVar.d = c13;
                if (c12 == c13) {
                    cArr3[i12] = (char) (c12 - b2);
                    cArr3[i12 + 1] = (char) (c13 - b2);
                    c2 = c10;
                    c11 = c11;
                } else {
                    Object[] objArr4 = new Object[13];
                    objArr4[12] = fVar;
                    objArr4[11] = Integer.valueOf(cCharValue);
                    objArr4[10] = fVar;
                    objArr4[9] = fVar;
                    objArr4[c10] = Integer.valueOf(cCharValue);
                    objArr4[7] = fVar;
                    objArr4[6] = fVar;
                    objArr4[5] = Integer.valueOf(cCharValue);
                    objArr4[4] = fVar;
                    objArr4[3] = fVar;
                    objArr4[c5] = Integer.valueOf(cCharValue);
                    objArr4[c11] = fVar;
                    c2 = c10;
                    objArr4[0] = fVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1841057700);
                    if (objE3 == null) {
                        int i13 = (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 2387;
                        int scrollDefaultDelay = 17 - (ViewConfiguration.getScrollDefaultDelay() >> 16);
                        char size = (char) (4679 - View.MeasureSpec.getSize(0));
                        Class cls2 = Integer.TYPE;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(i13, scrollDefaultDelay, size, -875006275, false, "H", new Class[]{Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                    int i14 = fVar.j;
                    if (iIntValue == i14) {
                        Object[] objArr5 = new Object[11];
                        objArr5[10] = fVar;
                        objArr5[9] = Integer.valueOf(cCharValue);
                        objArr5[c2] = fVar;
                        objArr5[7] = Integer.valueOf(cCharValue);
                        objArr5[6] = Integer.valueOf(cCharValue);
                        objArr5[5] = fVar;
                        objArr5[4] = fVar;
                        objArr5[3] = Integer.valueOf(cCharValue);
                        objArr5[c5] = Integer.valueOf(cCharValue);
                        objArr5[c11] = fVar;
                        objArr5[0] = fVar;
                        Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(484423241);
                        if (objE4 == null) {
                            int iIndexOf = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 1200;
                            int doubleTapTimeout = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 18;
                            char c14 = (char) (1 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)));
                            byte b11 = (byte) 0;
                            byte b12 = b11;
                            String str$$m = $$m(b11, b12, b12);
                            Class cls3 = Integer.TYPE;
                            objE4 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf, doubleTapTimeout, c14, -1162113200, false, str$$m, new Class[]{Object.class, Object.class, cls3, cls3, Object.class, Object.class, cls3, cls3, Object.class, cls3, Object.class});
                        }
                        int iIntValue2 = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                        int i15 = (fVar.e * cCharValue) + fVar.j;
                        int i16 = fVar.a;
                        cArr3[i16] = cArr2[iIntValue2];
                        cArr3[i16 + 1] = cArr2[i15];
                    } else {
                        int i17 = fVar.b;
                        int i18 = fVar.e;
                        if (i17 == i18) {
                            $10 = ($11 + 113) % 128;
                            int i19 = ((fVar.h + cCharValue) - 1) % cCharValue;
                            fVar.h = i19;
                            int i20 = ((i14 + cCharValue) - 1) % cCharValue;
                            fVar.j = i20;
                            int i21 = (i18 * cCharValue) + i20;
                            int i22 = fVar.a;
                            cArr3[i22] = cArr2[(i17 * cCharValue) + i19];
                            cArr3[i22 + 1] = cArr2[i21];
                        } else {
                            int i23 = (i17 * cCharValue) + i14;
                            int i24 = (i18 * cCharValue) + fVar.h;
                            int i25 = fVar.a;
                            cArr3[i25] = cArr2[i23];
                            cArr3[i25 + 1] = cArr2[i24];
                        }
                    }
                }
                fVar.a += 2;
                c10 = c2;
                c11 = c11;
            }
        }
        for (int i26 = 0; i26 < i; i26++) {
            cArr3[i26] = (char) (cArr3[i26] ^ 13722);
        }
        objArr[0] = new String(cArr3);
    }

    static void init$0() {
        $$d = new byte[]{9, 36, 11, -12};
        $$e = 40;
    }

    static void init$1() {
        $$k = new byte[]{78, -25, 50, -74};
        $$l = 36;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0027  */
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x0030). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0027
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void n(int r6, int r7, byte r8, java.lang.Object[] r9) {
        /*
            int r6 = r6 * 4
            int r0 = r6 + 1
            int r8 = r8 * 3
            int r8 = 99 - r8
            int r7 = r7 * 2
            int r7 = 3 - r7
            byte[] r1 = com.assaabloy.mobilekeys.api.internal.r.k.$$d
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L17
            r3 = r1
            r4 = r2
            r1 = r6
            goto L30
        L17:
            r3 = r2
        L18:
            int r7 = r7 + 1
            byte r4 = (byte) r8
            r0[r3] = r4
            if (r3 != r6) goto L27
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            r9[r2] = r6
            return
        L27:
            r4 = r1[r7]
            int r3 = r3 + 1
            r5 = r1
            r1 = r8
            r8 = r4
            r4 = r3
            r3 = r5
        L30:
            int r8 = -r8
            int r8 = r8 + r1
            r1 = r3
            r3 = r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.r.k.n(int, int, byte, java.lang.Object[]):void");
    }

    @Override // com.assaabloy.mobilekeys.api.internal.r.e, com.assaabloy.mobilekeys.api.internal.r.d
    protected final com.assaabloy.mobilekeys.api.internal.f.a d(com.assaabloy.mobilekeys.api.internal.f.c cVar) throws com.assaabloy.mobilekeys.api.internal.f.f {
        d = (b + 23) % 128;
        com.assaabloy.mobilekeys.api.internal.f.a aVarE = cVar.e(o.c(a(), e()), null, com.assaabloy.mobilekeys.api.internal.f.c.e.b, h());
        int i = b + 25;
        d = i % 128;
        if (i % 2 == 0) {
            return aVarE;
        }
        throw null;
    }

    /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
        java.util.NoSuchElementException
        	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
        	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
        	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
        	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
        	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
        */
    public static java.lang.Object[] d(int r33, int r34) {
        /*
            Method dump skipped, instruction units count: 1395
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.r.k.d(int, int):java.lang.Object[]");
    }
}
