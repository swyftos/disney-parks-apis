package com.assaabloy.seos.c.j;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.os.Process;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.io.ByteArrayInputStream;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes13.dex */
public final class e {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int a;
    private static char c;
    private static int d;
    private static char[] e;
    private final ByteArrayInputStream b;

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(byte r7, int r8, byte r9) {
        /*
            byte[] r0 = com.assaabloy.seos.c.j.e.$$a
            int r8 = r8 * 4
            int r8 = 3 - r8
            int r7 = r7 * 3
            int r7 = r7 + 1
            int r9 = 70 - r9
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r0
            r5 = r2
            r0 = r8
            goto L2e
        L15:
            r3 = r9
            r9 = r8
            r8 = r3
            r3 = r2
        L19:
            byte r4 = (byte) r8
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r7) goto L26
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L26:
            int r9 = r9 + 1
            r3 = r0[r9]
            r6 = r0
            r0 = r9
            r9 = r3
            r3 = r6
        L2e:
            int r9 = -r9
            int r8 = r8 + r9
            r9 = r0
            r0 = r3
            r3 = r5
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.j.e.$$c(byte, int, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        a = 0;
        d = 1;
        e = new char[]{62911, 62944, 62972, 62975, 62949, 62901, 62896, 62897, 62946, 62900, 62945, 62898, 62961, 62951, 62967, 62950, 62903, 62899, 62970, 62902, 62973, 62910, 62954, 62966, 62962};
        c = (char) 49164;
    }

    public e(byte[] bArr) {
        this.b = new ByteArrayInputStream(bArr);
    }

    private static void f(byte b, int i, String str, Object[] objArr) throws Throwable {
        char[] charArray;
        int i2;
        int i3 = ($11 + 13) % 128;
        $10 = i3;
        int i4 = 2;
        if (str != null) {
            int i5 = i3 + 59;
            $11 = i5 % 128;
            if (i5 % 2 == 0) {
                str.toCharArray();
                throw null;
            }
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        com.e.b.f fVar = new com.e.b.f();
        char[] cArr2 = e;
        Class cls = Integer.TYPE;
        int i10 = -725354824;
        if (cArr2 != null) {
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            int i11 = 0;
            while (i11 < length) {
                int i12 = $10 + 73;
                $11 = i12 % 128;
                if (i12 % i4 == 0) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(cArr2[i11])};
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(i10);
                        if (objE == null) {
                            byte b2 = (byte) 0;
                            byte b3 = b2;
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(2119 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), 20 - (Process.myPid() >> 22), (char) (15338 - View.MeasureSpec.makeMeasureSpec(0, 0)), 1923600289, false, $$c(b2, b3, b3), new Class[]{cls});
                        }
                        cArr3[i11] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                } else {
                    i4 = i4;
                    i10 = i10;
                    Object[] objArr3 = {Integer.valueOf(cArr2[i11])};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i10);
                    if (objE2 == null) {
                        byte b4 = (byte) 0;
                        byte b5 = b4;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(2118 - View.MeasureSpec.getMode(0), View.resolveSize(0, 0) + 20, (char) (15339 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), 1923600289, false, $$c(b4, b5, b5), new Class[]{cls});
                    }
                    cArr3[i11] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                    i11++;
                }
                i10 = i10;
                i4 = i4;
            }
            cArr2 = cArr3;
        }
        int i13 = i4;
        int i14 = i10;
        Object[] objArr4 = {Integer.valueOf(c)};
        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(i14);
        if (objE3 == null) {
            byte b10 = (byte) 0;
            byte b11 = b10;
            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(ImageFormat.getBitsPerPixel(0) + 2119, Color.alpha(0) + 20, (char) (15338 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING)), 1923600289, false, $$c(b10, b11, b11), new Class[]{cls});
        }
        char cCharValue = ((Character) ((Method) objE3).invoke(null, objArr4)).charValue();
        char[] cArr4 = new char[i];
        if (i % 2 != 0) {
            i2 = i - 1;
            cArr4[i2] = (char) (cArr[i2] - b);
        } else {
            i2 = i;
        }
        char c2 = 1;
        if (i2 > 1) {
            fVar.a = 0;
            while (true) {
                int i15 = fVar.a;
                if (i15 >= i2) {
                    break;
                }
                char c3 = cArr[i15];
                fVar.c = c3;
                char c4 = cArr[i15 + 1];
                fVar.d = c4;
                if (c3 == c4) {
                    $10 = ($11 + 25) % 128;
                    cArr4[i15] = (char) (c3 - b);
                    cArr4[i15 + 1] = (char) (c4 - b);
                    c2 = c2;
                } else {
                    Object[] objArr5 = new Object[13];
                    objArr5[12] = fVar;
                    objArr5[11] = Integer.valueOf(cCharValue);
                    objArr5[10] = fVar;
                    objArr5[9] = fVar;
                    objArr5[8] = Integer.valueOf(cCharValue);
                    objArr5[7] = fVar;
                    objArr5[6] = fVar;
                    objArr5[5] = Integer.valueOf(cCharValue);
                    objArr5[4] = fVar;
                    objArr5[3] = fVar;
                    objArr5[i13] = Integer.valueOf(cCharValue);
                    objArr5[c2] = fVar;
                    objArr5[0] = fVar;
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1841057700);
                    if (objE4 == null) {
                        int i16 = (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 2385;
                        int deadChar = KeyEvent.getDeadChar(0, 0) + 17;
                        char cGreen = (char) (Color.green(0) + 4679);
                        Class cls2 = Integer.TYPE;
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(i16, deadChar, cGreen, -875006275, false, "H", new Class[]{Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                    int i17 = fVar.j;
                    if (iIntValue == i17) {
                        Object[] objArr6 = new Object[11];
                        objArr6[10] = fVar;
                        objArr6[9] = Integer.valueOf(cCharValue);
                        objArr6[8] = fVar;
                        objArr6[7] = Integer.valueOf(cCharValue);
                        objArr6[6] = Integer.valueOf(cCharValue);
                        objArr6[5] = fVar;
                        objArr6[4] = fVar;
                        objArr6[3] = Integer.valueOf(cCharValue);
                        objArr6[i13] = Integer.valueOf(cCharValue);
                        objArr6[c2] = fVar;
                        objArr6[0] = fVar;
                        Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(484423241);
                        if (objE5 == null) {
                            int minimumFlingVelocity = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 1199;
                            int iMyTid = (Process.myTid() >> 22) + 18;
                            char c5 = (char) (1 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)));
                            byte b12 = (byte) 0;
                            byte b13 = b12;
                            String str$$c = $$c(b12, b13, (byte) (b13 + 1));
                            Class cls3 = Integer.TYPE;
                            objE5 = com.assaabloy.mobilekeys.api.internal.e.a(minimumFlingVelocity, iMyTid, c5, -1162113200, false, str$$c, new Class[]{Object.class, Object.class, cls3, cls3, Object.class, Object.class, cls3, cls3, Object.class, cls3, Object.class});
                        }
                        int iIntValue2 = ((Integer) ((Method) objE5).invoke(null, objArr6)).intValue();
                        int i18 = (fVar.e * cCharValue) + fVar.j;
                        int i19 = fVar.a;
                        cArr4[i19] = cArr2[iIntValue2];
                        cArr4[i19 + 1] = cArr2[i18];
                    } else {
                        int i20 = fVar.b;
                        int i21 = fVar.e;
                        if (i20 == i21) {
                            int i22 = ($11 + 55) % 128;
                            $10 = i22;
                            int i23 = ((fVar.h + cCharValue) - 1) % cCharValue;
                            fVar.h = i23;
                            int i24 = ((i17 + cCharValue) - 1) % cCharValue;
                            fVar.j = i24;
                            int i25 = (i21 * cCharValue) + i24;
                            int i26 = fVar.a;
                            cArr4[i26] = cArr2[(i20 * cCharValue) + i23];
                            cArr4[i26 + 1] = cArr2[i25];
                            $11 = (i22 + 107) % 128;
                        } else {
                            int i27 = (i20 * cCharValue) + i17;
                            int i28 = (i21 * cCharValue) + fVar.h;
                            int i29 = fVar.a;
                            cArr4[i29] = cArr2[i27];
                            cArr4[i29 + 1] = cArr2[i28];
                        }
                    }
                }
                fVar.a += 2;
                c2 = c2;
            }
        }
        for (int i30 = 0; i30 < i; i30++) {
            cArr4[i30] = (char) (cArr4[i30] ^ 13722);
        }
        objArr[0] = new String(cArr4);
    }

    static void init$0() {
        $$a = new byte[]{3, -86, -122, -41};
        $$b = 234;
    }

    public final byte[] a(int i) throws Throwable {
        int i2 = a + 85;
        d = i2 % 128;
        if (i2 % 2 == 0) {
            this.b.available();
            throw null;
        }
        if (this.b.available() >= i) {
            byte[] bArr = new byte[i];
            this.b.read(bArr, 0, i);
            d = (a + 13) % 128;
            return bArr;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        Object[] objArr = new Object[1];
        f((byte) (30 - (ViewConfiguration.getTouchSlop() >> 8)), TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 23, "\u0016\u0011\u0017\f\u0015\u0003\u000f\f\u0003\r\u0012\u0014\u0003\u000b\u0018\r\u0002\u000f\u0000\u0016\u0002\u0017㗘", objArr);
        sb.append(((String) objArr[0]).intern());
        sb.append(this.b.available());
        Object[] objArr2 = new Object[1];
        f((byte) ((ViewConfiguration.getWindowTouchSlop() >> 8) + 16), 10 - View.MeasureSpec.getSize(0), "\u0013\u0016\t\u0004\u0017\b\u0016\u000e\b\u0003", objArr2);
        sb.append(((String) objArr2[0]).intern());
        throw new IndexOutOfBoundsException(sb.toString());
    }
}
