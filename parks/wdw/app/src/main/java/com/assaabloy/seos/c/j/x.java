package com.assaabloy.seos.c.j;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.seos.access.apdu.StatusWord;
import com.assaabloy.seos.access.internal.util.HexUtils;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes13.dex */
public final class x {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10;
    private static int $11;
    private static int[] a;
    private static char[] c;
    private static int d;
    private static int e;

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$e(short r6, int r7, byte r8) {
        /*
            int r8 = r8 + 66
            int r7 = r7 * 3
            int r7 = 4 - r7
            int r6 = r6 * 4
            int r6 = r6 + 1
            byte[] r0 = com.assaabloy.seos.c.j.x.$$c
            byte[] r1 = new byte[r6]
            r2 = 0
            if (r0 != 0) goto L15
            r4 = r8
            r3 = r2
            r8 = r7
            goto L28
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r8
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r6) goto L23
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L23:
            r4 = r0[r7]
            r5 = r8
            r8 = r7
            r7 = r5
        L28:
            int r4 = -r4
            int r7 = r7 + r4
            int r8 = r8 + 1
            r5 = r8
            r8 = r7
            r7 = r5
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.j.x.$$e(short, int, byte):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        e = 0;
        d = 1;
        c = new char[]{31637, 31533, 31514, 31515, 31490, 31492, 31517, 31510, 31517, 31548, 31546, 31514, 31515, 31515, 31513, 31515, 31518, 31518, 31517, 31492, 31547, 31542, 31517, 31545, 31539, 31515, 31488, 31519, 31513, 31513, 31515, 31540, 31540, 31508, 31516, 31516, 31538, 31541, 31513, 31513, 31514, 31514, 31704, 31670, 31687, 31682, 31666, 31684, 31659, 31618, 31643, 31638, 31642, 31682, 31636, 31644, 31643, 31636, 31641, 31646, 31646, 31657, 31658, 31643, 31638, 31639, 31646, 31643, 31635, 31652, 31659, 31646, 31680, 31639, 31641, 31643, 31616, 31644, 31638, 31673, 31678, 31617, 31648, 31689, 31652, 31635, 31643, 31646, 31689, 31643, 31636, 31634, 31641, 31619, 31641, 31641, 31617, 31641, 31643, 31618, 31619, 31644, 31673, 31675, 31642, 31643, 31638, 31634, 31641, 31619, 31649, 31675, 31646, 31643, 31635, 31636, 31673, 31677, 31640, 31641, 31616, 31643, 31640, 31677, 31649, 31622, 31622, 31649, 31720};
        a = new int[]{-98283648, -629658795, -1060258999, 1137837920, -41772009, -1581291705, 776221276, -504703270, 1677494345, -1073245404, -1616907760, 406245204, -1655902859, 661017944, -1341603524, 597030797, 1613412803, 1823467262};
    }

    public static com.assaabloy.seos.c.a a() throws Throwable {
        Object obj;
        int i = d + 25;
        e = i % 128;
        if (i % 2 != 0) {
            Object[] objArr = new Object[1];
            f(false, "\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000", new int[]{0, 42, 130, 0}, objArr);
            obj = objArr[0];
        } else {
            Object[] objArr2 = new Object[1];
            f(false, "\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000", new int[]{0, 42, 130, 0}, objArr2);
            obj = objArr2[0];
        }
        return a(((String) obj).intern());
    }

    public static com.assaabloy.seos.c.a b(String str) {
        com.assaabloy.seos.c.a aVar = new com.assaabloy.seos.c.a(str, StatusWord.UNKNOWN);
        e = (d + 117) % 128;
        return aVar;
    }

    public static com.assaabloy.seos.c.a c(String str) {
        com.assaabloy.seos.c.a aVar = new com.assaabloy.seos.c.a(str, StatusWord.CONDITIONS_NOT_SATISFIED);
        d = (e + 119) % 128;
        return aVar;
    }

    private static com.assaabloy.seos.c.a d(Byte b, Byte b2) throws Throwable {
        String strIntern;
        int i;
        if (b == null || b2 == null) {
            if (b != null) {
                StringBuilder sb = new StringBuilder();
                Object[] objArr = new Object[1];
                j(new int[]{-2045756269, -977525288}, (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 3, objArr);
                sb.append(((String) objArr[0]).intern());
                sb.append(HexUtils.toHex(b.byteValue()));
                strIntern = sb.toString();
                i = e + 31;
            } else if (b2 != null) {
                StringBuilder sb2 = new StringBuilder();
                Object[] objArr2 = new Object[1];
                f(true, "\u0000\u0001\u0001", new int[]{42, 3, 0, 1}, objArr2);
                sb2.append(((String) objArr2[0]).intern());
                sb2.append(HexUtils.toHex(b2.byteValue()));
                strIntern = sb2.toString();
                i = e + 39;
            } else {
                Object[] objArr3 = new Object[1];
                j(new int[]{-2110375667, -1068621996, 1091370202, -337235935}, 5 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), objArr3);
                strIntern = ((String) objArr3[0]).intern();
                e = (d + 105) % 128;
            }
            d = i % 128;
        } else {
            StringBuilder sb3 = new StringBuilder();
            Object[] objArr4 = new Object[1];
            j(new int[]{-2045756269, -977525288}, View.MeasureSpec.makeMeasureSpec(0, 0) + 3, objArr4);
            sb3.append(((String) objArr4[0]).intern());
            sb3.append(HexUtils.toHex(b.byteValue()));
            Object[] objArr5 = new Object[1];
            j(new int[]{1229926129, 1569414238, 1687065827, 2087578426}, View.resolveSizeAndState(0, 0, 0) + 5, objArr5);
            sb3.append(((String) objArr5[0]).intern());
            sb3.append(HexUtils.toHex(b2.byteValue()));
            strIntern = sb3.toString();
        }
        StringBuilder sb4 = new StringBuilder();
        Object[] objArr6 = new Object[1];
        f(false, "\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0001", new int[]{45, 8, 0, 2}, objArr6);
        sb4.append(((String) objArr6[0]).intern());
        sb4.append(strIntern);
        return new com.assaabloy.seos.c.a(sb4.toString(), StatusWord.INCORRECT_P1P2);
    }

    public static /* synthetic */ Object e(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i10) {
        int i11 = (~(i | i2)) | i10;
        int i12 = ~i;
        int i13 = ~((~i10) | i12 | i2);
        int i14 = (~(i2 | i10)) | (~(i12 | (~i2)));
        int i15 = i + i10 + i4 + (1616745821 * i3) + (2077170981 * i5);
        int i16 = i15 * i15;
        int i17 = ((-162656556) * i) + 1587019776 + (806482222 * i10) + ((-484569389) * i11) + (i13 * 484569389) + (484569389 * i14) + (321912832 * i4) + ((-395313152) * i3) + (904921088 * i5) + (345505792 * i16);
        int i18 = (i * (-1558553916)) + 318941677 + (i10 * (-1558553002)) + (i11 * (-457)) + (i13 * 457) + (i14 * 457) + (i4 * (-1558553459)) + (i3 * 397062201) + (i5 * 609114465) + (i16 * (-138936320));
        int i19 = i17 + (i18 * i18 * 1630011392);
        if (i19 == 1) {
            return d(objArr);
        }
        if (i19 != 2) {
            return c(objArr);
        }
        com.assaabloy.seos.c.a aVar = new com.assaabloy.seos.c.a((String) objArr[0], StatusWord.FILE_NOT_FOUND);
        d = (e + 11) % 128;
        return aVar;
    }

    private static void f(boolean z, String str, int[] iArr, Object[] objArr) throws Throwable {
        int i;
        String str2 = str;
        Object bytes = str2;
        if (str2 != null) {
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        com.e.b.s sVar = new com.e.b.s();
        int i2 = 0;
        int i3 = iArr[0];
        int i4 = iArr[1];
        int i5 = iArr[2];
        int i10 = iArr[3];
        char[] cArr = c;
        Class cls = Integer.TYPE;
        if (cArr != null) {
            int length = cArr.length;
            char[] cArr2 = new char[length];
            int i11 = 0;
            while (i11 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr[i11])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(150973853);
                    if (objE == null) {
                        byte b = (byte) i2;
                        byte b2 = b;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getTapTimeout() >> 16) + 1934, 20 - (ViewConfiguration.getDoubleTapTimeout() >> 16), (char) ((-1) - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING)), -1365535612, false, $$e(b, b2, (byte) (b2 | 54)), new Class[]{cls});
                    }
                    cArr2[i11] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i11++;
                    bArr = bArr;
                    i2 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            cArr = cArr2;
        }
        byte[] bArr2 = bArr;
        char[] cArr3 = new char[i4];
        System.arraycopy(cArr, i3, cArr3, 0, i4);
        if (bArr2 != null) {
            char[] cArr4 = new char[i4];
            sVar.e = 0;
            char c2 = 0;
            while (true) {
                int i12 = sVar.e;
                if (i12 >= i4) {
                    break;
                }
                if (bArr2[i12] == 1) {
                    $10 = ($11 + 41) % 128;
                    Object[] objArr3 = {Integer.valueOf(cArr3[i12]), Integer.valueOf(c2)};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-755456832);
                    if (objE2 == null) {
                        byte b3 = (byte) 0;
                        byte b4 = b3;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1658 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), (ViewConfiguration.getDoubleTapTimeout() >> 16) + 19, (char) TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), 1956421081, false, $$e(b3, b4, (byte) (b4 | 52)), new Class[]{cls, cls});
                    }
                    cArr4[i12] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                } else {
                    Object[] objArr4 = {Integer.valueOf(cArr3[i12]), Integer.valueOf(c2)};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(511204739);
                    if (objE3 == null) {
                        byte b5 = (byte) 0;
                        byte b10 = b5;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(((Process.getThreadPriority(0) + 20) >> 6) + 1621, ((Process.getThreadPriority(0) + 20) >> 6) + 18, (char) View.MeasureSpec.getSize(0), -1206098790, false, $$e(b5, b10, (byte) (b10 | 51)), new Class[]{cls, cls});
                    }
                    cArr4[i12] = ((Character) ((Method) objE3).invoke(null, objArr4)).charValue();
                }
                c2 = cArr4[sVar.e];
                Object[] objArr5 = {sVar, sVar};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-258857249);
                if (objE4 == null) {
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(422 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), 54 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), (char) ((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) - 1), 1458970566, false, "w", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
            }
            cArr3 = cArr4;
        }
        if (i10 > 0) {
            int i13 = $11 + 15;
            $10 = i13 % 128;
            if (i13 % 2 != 0) {
                char[] cArr5 = new char[i4];
                i = 0;
                System.arraycopy(cArr3, 0, cArr5, 1, i4);
                System.arraycopy(cArr5, 1, cArr3, i4 % i10, i10);
                System.arraycopy(cArr5, i10, cArr3, 0, i4 * i10);
            } else {
                i = 0;
                char[] cArr6 = new char[i4];
                System.arraycopy(cArr3, 0, cArr6, 0, i4);
                int i14 = i4 - i10;
                System.arraycopy(cArr6, 0, cArr3, i14, i10);
                System.arraycopy(cArr6, i10, cArr3, 0, i14);
            }
        } else {
            i = 0;
        }
        if (z) {
            char[] cArr7 = new char[i4];
            sVar.e = i;
            while (true) {
                int i15 = sVar.e;
                if (i15 >= i4) {
                    break;
                }
                cArr7[i15] = cArr3[(i4 - i15) - 1];
                sVar.e = i15 + 1;
            }
            cArr3 = cArr7;
        }
        if (i5 > 0) {
            sVar.e = 0;
            while (true) {
                int i16 = sVar.e;
                if (i16 >= i4) {
                    break;
                }
                int i17 = $11 + 39;
                $10 = i17 % 128;
                if (i17 % 2 != 0) {
                    cArr3[i16] = (char) (cArr3[i16] * iArr[2]);
                } else {
                    cArr3[i16] = (char) (cArr3[i16] - iArr[2]);
                    i16++;
                }
                sVar.e = i16;
            }
        }
        String str3 = new String(cArr3);
        $11 = ($10 + 9) % 128;
        objArr[0] = str3;
    }

    public static com.assaabloy.seos.c.a g(String str) {
        Object[] objArr = {str};
        return (com.assaabloy.seos.c.a) e(941738960, Thread.currentThread().getPriority(), objArr, (int) Process.getStartElapsedRealtime(), (int) SystemClock.uptimeMillis(), (int) Runtime.getRuntime().freeMemory(), -941738958);
    }

    public static com.assaabloy.seos.c.a h(String str) {
        com.assaabloy.seos.c.a aVar = new com.assaabloy.seos.c.a(str, StatusWord.SECURE_MESSAGING_INCORRECT);
        int i = e + 51;
        d = i % 128;
        if (i % 2 == 0) {
            int i2 = 7 / 0;
        }
        return aVar;
    }

    public static com.assaabloy.seos.c.a i(String str) {
        com.assaabloy.seos.c.a aVar = new com.assaabloy.seos.c.a(str, StatusWord.SECURE_MESSAGING_OBJECT_MISSING);
        e = (d + 109) % 128;
        return aVar;
    }

    static void init$0() {
        $$a = new byte[]{82, 53, 19, 66};
        $$b = 81;
    }

    static void init$1() {
        $$c = new byte[]{17, -77, 27, -122};
        $$d = 66;
    }

    private static void j(int[] iArr, int i, Object[] objArr) throws Throwable {
        long j;
        com.e.b.n nVar = new com.e.b.n();
        char[] cArr = new char[4];
        int i2 = 2;
        char[] cArr2 = new char[iArr.length * 2];
        int[] iArr2 = a;
        Class cls = Integer.TYPE;
        int i3 = 16;
        int i4 = 0;
        if (iArr2 != null) {
            int length = iArr2.length;
            int[] iArr3 = new int[length];
            int i5 = 0;
            j = 0;
            while (i5 < length) {
                int i10 = $10 + 111;
                $11 = i10 % 128;
                if (i10 % i2 == 0) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(iArr2[i5])};
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(451735595);
                        if (objE == null) {
                            byte b = (byte) i4;
                            byte b2 = b;
                            objE = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getJumpTapTimeout() >> i3) + 2217, (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 19, (char) Gravity.getAbsoluteGravity(i4, i4), -1131886286, false, $$e(b, b2, (byte) (b2 + 2)), new Class[]{cls});
                        }
                        iArr3[i5] = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                        i5 <<= 1;
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                } else {
                    i2 = i2;
                    i3 = i3;
                    Object[] objArr3 = {Integer.valueOf(iArr2[i5])};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(451735595);
                    if (objE2 == null) {
                        byte b3 = (byte) 0;
                        byte b4 = b3;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(2218 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), Drawable.resolveOpacity(0, 0) + 20, (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16), -1131886286, false, $$e(b3, b4, (byte) (b4 + 2)), new Class[]{cls});
                    }
                    iArr3[i5] = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                    i5++;
                }
                $10 = ($11 + 65) % 128;
                i2 = i2;
                i3 = i3;
                i4 = 0;
            }
            iArr2 = iArr3;
        } else {
            j = 0;
        }
        int i11 = i2;
        int i12 = i3;
        int length2 = iArr2.length;
        int[] iArr4 = new int[length2];
        int[] iArr5 = a;
        if (iArr5 != null) {
            $11 = ($10 + 21) % 128;
            int length3 = iArr5.length;
            int[] iArr6 = new int[length3];
            int i13 = 0;
            while (i13 < length3) {
                Object[] objArr4 = {Integer.valueOf(iArr5[i13])};
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(451735595);
                if (objE3 == null) {
                    byte b5 = (byte) 0;
                    byte b10 = b5;
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(Color.argb(0, 0, 0, 0) + 2217, (KeyEvent.getMaxKeyCode() >> 16) + 20, (char) TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), -1131886286, false, $$e(b5, b10, (byte) (b10 + 2)), new Class[]{cls});
                }
                iArr6[i13] = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                i13++;
                cArr = cArr;
                iArr5 = iArr5;
            }
            iArr5 = iArr6;
        }
        char[] cArr3 = cArr;
        char c2 = 0;
        System.arraycopy(iArr5, 0, iArr4, 0, length2);
        nVar.d = 0;
        while (true) {
            int i14 = nVar.d;
            if (i14 >= iArr.length) {
                objArr[0] = new String(cArr2, 0, i);
                return;
            }
            int i15 = iArr[i14];
            char c3 = (char) (i15 >> 16);
            cArr3[c2] = c3;
            char c4 = (char) i15;
            char c5 = 1;
            cArr3[1] = c4;
            char c10 = (char) (iArr[i14 + 1] >> 16);
            cArr3[i11] = c10;
            char c11 = (char) iArr[i14 + 1];
            cArr3[3] = c11;
            nVar.e = (c3 << 16) + c4;
            nVar.b = (c10 << 16) + c11;
            com.e.b.n.a(iArr4);
            int i16 = 0;
            while (i16 < i12) {
                int i17 = nVar.e ^ iArr4[i16];
                nVar.e = i17;
                int iD = com.e.b.n.d(i17);
                Object[] objArr5 = new Object[4];
                objArr5[3] = nVar;
                objArr5[i11] = nVar;
                objArr5[c5] = Integer.valueOf(iD);
                objArr5[0] = nVar;
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(92779548);
                if (objE4 == null) {
                    byte b11 = (byte) 0;
                    byte b12 = b11;
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(1199 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), 18 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (char) (ViewConfiguration.getJumpTapTimeout() >> 16), -1545368315, false, $$e(b11, b12, b12), new Class[]{Object.class, cls, Object.class, Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                nVar.e = nVar.b;
                nVar.b = iIntValue;
                i16++;
                c5 = c5;
                i12 = 16;
            }
            char c12 = c5;
            int i18 = nVar.e;
            int i19 = nVar.b;
            nVar.e = i19;
            nVar.b = i18;
            i12 = 16;
            int i20 = i18 ^ iArr4[16];
            nVar.b = i20;
            int i21 = i19 ^ iArr4[17];
            nVar.e = i21;
            cArr3[0] = (char) (i21 >>> 16);
            cArr3[c12] = (char) i21;
            cArr3[i11] = (char) (i20 >>> 16);
            cArr3[3] = (char) i20;
            com.e.b.n.a(iArr4);
            int i22 = nVar.d;
            cArr2[i22 * 2] = cArr3[0];
            cArr2[(i22 * 2) + 1] = cArr3[c12];
            cArr2[(i22 * 2) + 2] = cArr3[i11];
            cArr2[(i22 * 2) + 3] = cArr3[3];
            int i23 = i11;
            Object[] objArr6 = new Object[i23];
            objArr6[c12] = nVar;
            objArr6[0] = nVar;
            Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1813404730);
            if (objE5 == null) {
                byte b13 = (byte) 0;
                byte b14 = b13;
                objE5 = com.assaabloy.mobilekeys.api.internal.e.a((Process.myTid() >> 22) + 1199, (SystemClock.uptimeMillis() > j ? 1 : (SystemClock.uptimeMillis() == j ? 0 : -1)) + 17, (char) View.combineMeasuredStates(0, 0), -898472669, false, $$e(b13, b14, (byte) (b14 + 1)), new Class[]{Object.class, Object.class});
            }
            ((Method) objE5).invoke(null, objArr6);
            i11 = i23;
            c2 = 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0028  */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:11:0x002f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0028
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void k(byte r6, short r7, byte r8, java.lang.Object[] r9) {
        /*
            int r7 = r7 * 2
            int r0 = r7 + 1
            int r6 = r6 * 2
            int r6 = r6 + 4
            byte[] r1 = com.assaabloy.seos.c.j.x.$$a
            int r8 = r8 * 4
            int r8 = 99 - r8
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L17
            r4 = r8
            r3 = r2
            r8 = r6
            goto L2f
        L17:
            r3 = r8
            r8 = r6
            r6 = r3
            r3 = r2
        L1b:
            byte r4 = (byte) r6
            r0[r3] = r4
            if (r3 != r7) goto L28
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            r9[r2] = r6
            return
        L28:
            int r3 = r3 + 1
            r4 = r1[r8]
            r5 = r8
            r8 = r6
            r6 = r5
        L2f:
            int r6 = r6 + 1
            int r8 = r8 + r4
            r5 = r8
            r8 = r6
            r6 = r5
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.j.x.k(byte, short, byte, java.lang.Object[]):void");
    }

    public static com.assaabloy.seos.c.a a(String str) {
        com.assaabloy.seos.c.a aVar = new com.assaabloy.seos.c.a(str, StatusWord.WRONG_DATA);
        e = (d + 75) % 128;
        return aVar;
    }

    public static com.assaabloy.seos.c.a b(byte b) throws Throwable {
        d = (e + 103) % 128;
        com.assaabloy.seos.c.a aVarD = d(null, Byte.valueOf(b));
        int i = e + 85;
        d = i % 128;
        if (i % 2 != 0) {
            return aVarD;
        }
        throw null;
    }

    private static /* synthetic */ Object c(Object[] objArr) throws Throwable {
        Object[] objArr2 = new Object[1];
        j(new int[]{827267616, 565352398, -91460073, -1039435488, -1748736825, -1576130395, -699356251, 1093516919, -2124781821, 713928949, -648890260, 95603119, -619297177, -1948147565, -1404178570, 616486427}, 30 - (Process.myPid() >> 22), objArr2);
        com.assaabloy.seos.c.a aVar = new com.assaabloy.seos.c.a(((String) objArr2[0]).intern(), StatusWord.parse(new byte[]{104, -124}));
        int i = e + 99;
        d = i % 128;
        if (i % 2 != 0) {
            return aVar;
        }
        throw null;
    }

    public static com.assaabloy.seos.c.a a(byte b, byte b2) throws Throwable {
        e = (d + 3) % 128;
        com.assaabloy.seos.c.a aVarD = d(Byte.valueOf(b), Byte.valueOf(b2));
        e = (d + 53) % 128;
        return aVarD;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x044e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:0x0372 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0192  */
    /* JADX WARN: Code duplicated, block: B:25:0x019a  */
    /* JADX WARN: Code duplicated, block: B:29:0x01a7 A[Catch: all -> 0x0546, TRY_ENTER, TryCatch #4 {all -> 0x0546, blocks: (B:26:0x019d, B:29:0x01a7, B:31:0x01e6), top: B:95:0x019d }] */
    /* JADX WARN: Code duplicated, block: B:30:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:34:0x02af  */
    /* JADX WARN: Code duplicated, block: B:36:0x030c  */
    /* JADX WARN: Code duplicated, block: B:39:0x0371 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x0397  */
    /* JADX WARN: Code duplicated, block: B:43:0x039a A[Catch: Exception -> 0x03e4, TRY_LEAVE, TryCatch #9 {Exception -> 0x03e4, blocks: (B:40:0x0372, B:43:0x039a, B:46:0x03ce, B:47:0x03d5, B:49:0x03dd, B:50:0x03e3, B:44:0x03a4), top: B:103:0x0372, inners: #8 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x03ce A[Catch: Exception -> 0x03e4, TRY_ENTER, TryCatch #9 {Exception -> 0x03e4, blocks: (B:40:0x0372, B:43:0x039a, B:46:0x03ce, B:47:0x03d5, B:49:0x03dd, B:50:0x03e3, B:44:0x03a4), top: B:103:0x0372, inners: #8 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x03d5 A[Catch: Exception -> 0x03e4, TryCatch #9 {Exception -> 0x03e4, blocks: (B:40:0x0372, B:43:0x039a, B:46:0x03ce, B:47:0x03d5, B:49:0x03dd, B:50:0x03e3, B:44:0x03a4), top: B:103:0x0372, inners: #8 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0416  */
    /* JADX WARN: Code duplicated, block: B:55:0x0418 A[Catch: Exception -> 0x0416, TRY_LEAVE, TryCatch #5 {Exception -> 0x0416, blocks: (B:52:0x03ec, B:55:0x0418, B:57:0x043d, B:59:0x0445, B:60:0x044b, B:56:0x0422), top: B:97:0x03ec, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0475  */
    /* JADX WARN: Code duplicated, block: B:65:0x0477 A[Catch: Exception -> 0x0475, TRY_LEAVE, TryCatch #7 {Exception -> 0x0475, blocks: (B:62:0x044e, B:65:0x0477, B:67:0x049c, B:69:0x04a4, B:70:0x04aa, B:66:0x0481), top: B:100:0x044e, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:74:0x04b6  */
    public static Object[] b(int i, int i2) throws Throwable {
        long j;
        Object[] objArr;
        Object objE;
        long j2;
        int i3;
        int i4;
        Object[] objArr2;
        String line;
        boolean zEquals;
        boolean zEquals2;
        File file;
        FileReader fileReader;
        BufferedReader bufferedReader;
        File file2;
        FileReader fileReader2;
        BufferedReader bufferedReader2;
        File file3;
        FileReader fileReader3;
        BufferedReader bufferedReader3;
        Object[] objArr3;
        d = (e + 41) % 128;
        char c2 = 19;
        try {
            Object[] objArr4 = new Object[1];
            f(true, "\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0000", new int[]{53, 19, 0, 0}, objArr4);
            String strIntern = ((String) objArr4[0]).intern();
            j = 0;
            try {
                Object[] objArr5 = new Object[1];
                j(new int[]{-1909527657, -454282402, 489170458, -2095279758, -522408530, 2079551852, 994670508, 867611205, 909312312, 1446397448}, (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 17, objArr5);
                String[] strArr = {strIntern, ((String) objArr5[0]).intern()};
                int i5 = 0;
                while (true) {
                    if (i5 >= 2) {
                        objArr = new Object[]{new int[]{i}, new int[]{i}, null, new int[]{i ^ (i << 5)}};
                        int i10 = ~(111994913 | i);
                        int i11 = i2 + (((1152690312 + (((-615718532) | i10) * (-220))) + ((i10 | (-650116772)) * 220)) - 1447298660);
                        int i12 = (i11 << 13) ^ i11;
                        int i13 = i12 ^ (i12 >>> 17);
                        break;
                    }
                    d = (e + 25) % 128;
                    String str = strArr[i5];
                    char c3 = c2;
                    try {
                        Object[] objArr6 = new Object[1];
                        f(false, "\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000", new int[]{72, 16, 0, 0}, objArr6);
                        Class<?> cls = Class.forName(((String) objArr6[0]).intern());
                        if (((Boolean) cls.getMethod(str, null).invoke(cls, null)).booleanValue()) {
                            e = (d + 39) % 128;
                            objArr = new Object[]{new int[]{i}, new int[]{i ^ 1}, null, new int[1]};
                            int elapsedCpuTime = (int) Process.getElapsedCpuTime();
                            int i14 = ~elapsedCpuTime;
                            int i15 = i2 + 426015009 + (((~(elapsedCpuTime | 150590026)) | (~((-577123419) | i14))) * 333) + (((~((-577123419) | elapsedCpuTime)) | (~(i14 | 150590026))) * 333) + 16;
                            int i16 = (i15 << 13) ^ i15;
                            int i17 = i16 ^ (i16 >>> 17);
                            ((int[]) objArr[3])[0] = i17 ^ (i17 << 5);
                            break;
                        }
                        i5++;
                        c2 = c3;
                    } catch (Exception unused) {
                        objArr = new Object[]{new int[]{i}, new int[]{i ^ 2}, null, new int[1]};
                        int startUptimeMillis = (int) Process.getStartUptimeMillis();
                        int i18 = ~startUptimeMillis;
                        int i19 = i2 + (-1328965368) + ((459269791 | i18) * (-369)) + (((~((-324936848) | i18)) | 402776597) * (-369)) + (((~(startUptimeMillis | 324936847)) | 134332944 | (~(i18 | (-56493195)))) * 369) + 16;
                        int i20 = (i19 << 13) ^ i19;
                        int i21 = i20 ^ (i20 >>> 17);
                        ((int[]) objArr[3])[0] = i21 ^ (i21 << 5);
                    }
                }
            } catch (Exception unused2) {
                objArr = new Object[]{new int[]{i}, new int[]{i ^ 2}, null, new int[1]};
                int startUptimeMillis2 = (int) Process.getStartUptimeMillis();
                int i110 = ~startUptimeMillis2;
                int i111 = i2 + (-1328965368) + ((459269791 | i110) * (-369)) + (((~((-324936848) | i110)) | 402776597) * (-369)) + (((~(startUptimeMillis2 | 324936847)) | 134332944 | (~(i110 | (-56493195)))) * 369) + 16;
                int i22 = (i111 << 13) ^ i111;
                int i23 = i22 ^ (i22 >>> 17);
                ((int[]) objArr[3])[0] = i23 ^ (i23 << 5);
                if (i != ((int[]) objArr[1])[0]) {
                    d = (e + 91) % 128;
                    return objArr;
                }
                try {
                    objE = com.assaabloy.mobilekeys.api.internal.e.e(1828678542);
                    if (objE == null) {
                        int trimmedLength = 1915 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING);
                        int i24 = (SystemClock.elapsedRealtimeNanos() > j ? 1 : (SystemClock.elapsedRealtimeNanos() == j ? 0 : -1)) + 18;
                        char cBlue = (char) (51163 - Color.blue(0));
                        byte b = (byte) 0;
                        byte b2 = b;
                        Object[] objArr7 = new Object[1];
                        k(b, b2, b2, objArr7);
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(trimmedLength, i24, cBlue, -895790441, false, (String) objArr7[0], new Class[0]);
                    }
                    long jLongValue = ((Long) ((Method) objE).invoke(null, null)).longValue();
                    long j3 = -243907669;
                    long j4 = 886;
                    long j5 = -1;
                    long j10 = jLongValue ^ j5;
                    long jElapsedRealtime = (int) SystemClock.elapsedRealtime();
                    long j11 = (((j3 ^ j5) | j10) ^ j5) | ((j10 | jElapsedRealtime) ^ j5);
                    long j12 = jElapsedRealtime ^ j5;
                    long j13 = j12 | j3;
                    j2 = (((long) 1773) * j3) + (((long) (-885)) * jLongValue) + ((j11 | ((j13 | jLongValue) ^ j5)) * j4) + (((long) (-1772)) * (j3 | ((j12 | jLongValue) ^ j5))) + (j4 * (j13 ^ j5)) + ((long) 593106492);
                    int elapsedCpuTime2 = (int) Process.getElapsedCpuTime();
                    int i25 = ~(913355509 | elapsedCpuTime2);
                    int i26 = ~elapsedCpuTime2;
                    int i27 = i25 | (~((-1944385376) | i26));
                    int i28 = ~((-913355510) | i26);
                    i3 = ((int) (j2 >> 32)) & (872692562 + ((i27 | i28) * (-516)) + (((~(elapsedCpuTime2 | 2012542975)) | (~((-68157601) | i26))) * 516) + ((68157600 | i28) * 516));
                    i4 = (int) Runtime.getRuntime().totalMemory();
                    if (((((int) j2) & (2088992125 + (((-1344869702) | i4) * 376) + (((~((~i4) | 1027492812)) | (-2101305294)) * (-376)) + (((~(i4 | (-1027492813))) | 1830248073) * 376))) | i3) == 1) {
                        e = (d + 103) % 128;
                        objArr2 = new Object[]{new int[]{i}, new int[]{i ^ 10}, null, new int[]{i ^ (i << 5)}};
                        int i29 = (~((-380409559) | i)) | 346031814;
                        int i30 = ~i;
                        int i31 = i2 + (-65543192) + ((i29 | (~(381681630 | i30))) * 886) + (((~(380409558 | i30)) | 347303886) * (-1772)) + ((~(i30 | 347303886)) * 886) + 16;
                        int i32 = (i31 << 13) ^ i31;
                        int i33 = i32 ^ (i32 >>> 17);
                    } else {
                        objArr2 = new Object[]{new int[]{i}, new int[]{i}, null, new int[1]};
                        int iActiveCount = Thread.activeCount();
                        int i34 = ~((-581050667) | iActiveCount);
                        int i35 = ~iActiveCount;
                        int i36 = i34 | (~(146662778 | i35));
                        int i37 = ~(581050666 | i35);
                        int i38 = i2 + 1533564260 + ((i36 | i37) * (-516)) + (((~(iActiveCount | (-10494251))) | (~((-136168529) | i35))) * 516) + ((136168528 | i37) * 516);
                        int i39 = (i38 << 13) ^ i38;
                        int i40 = i39 ^ (i39 >>> 17);
                        ((int[]) objArr2[r10])[0] = i40 ^ (i40 << 5);
                    }
                    if (i != ((int[]) objArr2[1])[0]) {
                        return objArr2;
                    }
                    try {
                        Object[] objArr8 = new Object[1];
                        f(true, "\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0000\u0000", new int[]{88, 40, 0, 0}, objArr8);
                        file3 = new File(((String) objArr8[0]).intern());
                        if (file3.canRead()) {
                            fileReader3 = new FileReader(file3);
                            bufferedReader3 = new BufferedReader(fileReader3);
                            try {
                                line = bufferedReader3.readLine();
                                objArr3 = new Object[1];
                                j(new int[]{1407206329, -657978839}, TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 3, objArr3);
                                if (line.equals(((String) objArr3[0]).intern())) {
                                    fileReader3.close();
                                    bufferedReader3.close();
                                    e = (d + 3) % 128;
                                    line = null;
                                } else {
                                    fileReader3.close();
                                    bufferedReader3.close();
                                }
                            } catch (Throwable th2) {
                                fileReader3.close();
                                bufferedReader3.close();
                                throw th2;
                            }
                        } else {
                            line = null;
                        }
                    } catch (Exception unused3) {
                    }
                    try {
                        Object[] objArr9 = new Object[1];
                        j(new int[]{-1013620264, -1477947591, -1058883724, -1556416737, -1658508930, 468489119, 263603638, 1097219594, -1848228629, -592104269, 1124116541, -1598441706, -1593661988, 286851287, -1880347193, -1164637239}, AndroidCharacter.getMirror('0') - 17, objArr9);
                        file2 = new File(((String) objArr9[0]).intern());
                        if (file2.canRead()) {
                            fileReader2 = new FileReader(file2);
                            bufferedReader2 = new BufferedReader(fileReader2);
                            try {
                                String line2 = bufferedReader2.readLine();
                                Object[] objArr10 = new Object[1];
                                f(true, "\u0001", new int[]{128, 1, 0, 0}, objArr10);
                                zEquals = line2.equals(((String) objArr10[0]).intern());
                                fileReader2.close();
                                bufferedReader2.close();
                            } catch (Throwable th3) {
                                fileReader2.close();
                                bufferedReader2.close();
                                throw th3;
                            }
                        } else {
                            zEquals = false;
                        }
                    } catch (Exception unused4) {
                        zEquals = false;
                    }
                    if (zEquals) {
                        try {
                            Object[] objArr11 = new Object[1];
                            j(new int[]{1123949158, 597781747, -803565834, 672291792, 590017664, 647766240, -335534212, -897109362, -1907281286, -1221136485, -259606227, 562867847, -1907281286, -1221136485, -259606227, 562867847, -1507164082, -2101816250}, View.resolveSize(0, 0) + 36, objArr11);
                            file = new File(((String) objArr11[0]).intern());
                            if (file.canRead()) {
                                fileReader = new FileReader(file);
                                bufferedReader = new BufferedReader(fileReader);
                                try {
                                    String line3 = bufferedReader.readLine();
                                    Object[] objArr12 = new Object[1];
                                    f(true, "\u0001", new int[]{128, 1, 0, 0}, objArr12);
                                    zEquals2 = line3.equals(((String) objArr12[0]).intern());
                                    fileReader.close();
                                    bufferedReader.close();
                                } catch (Throwable th4) {
                                    fileReader.close();
                                    bufferedReader.close();
                                    throw th4;
                                }
                            } else {
                                zEquals2 = false;
                            }
                        } catch (Exception unused5) {
                            zEquals2 = false;
                        }
                        if (zEquals2) {
                            e = (d + 19) % 128;
                            if (line != null) {
                                Object[] objArr13 = {new int[]{i}, new int[]{i ^ 20}, line, new int[]{i ^ (i << 5)}};
                                int i41 = i2 + ((((~((-537912995) | i)) | 168824832) * 449) - 1557896062) + (((~((-537912995) | (~i))) | 168824832) * 449) + 16;
                                int i42 = i41 ^ (i41 << 13);
                                int i43 = i42 ^ (i42 >>> 17);
                                return objArr13;
                            }
                        }
                    }
                    Object[] objArr14 = {new int[]{i}, new int[]{i}, null, new int[]{i ^ (i << 5)}};
                    int i44 = i2 + ((((~((-302596097) | i)) | 18252824) * 449) - 1205114252) + (((~((~i) | (-302596097))) | 18252824) * 449);
                    int i45 = i44 ^ (i44 << 13);
                    int i46 = i45 ^ (i45 >>> 17);
                    return objArr14;
                } catch (Throwable th5) {
                    Throwable cause = th5.getCause();
                    if (cause != null) {
                        throw cause;
                    }
                    throw th5;
                }
            }
        } catch (Exception unused6) {
            j = 0;
        }
        if (i != ((int[]) objArr[1])[0]) {
            d = (e + 91) % 128;
            return objArr;
        }
        objE = com.assaabloy.mobilekeys.api.internal.e.e(1828678542);
        if (objE == null) {
            int trimmedLength2 = 1915 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING);
            int i210 = (SystemClock.elapsedRealtimeNanos() > j ? 1 : (SystemClock.elapsedRealtimeNanos() == j ? 0 : -1)) + 18;
            char cBlue2 = (char) (51163 - Color.blue(0));
            byte b3 = (byte) 0;
            byte b4 = b3;
            Object[] objArr15 = new Object[1];
            k(b3, b4, b4, objArr15);
            objE = com.assaabloy.mobilekeys.api.internal.e.a(trimmedLength2, i210, cBlue2, -895790441, false, (String) objArr15[0], new Class[0]);
        }
        long jLongValue2 = ((Long) ((Method) objE).invoke(null, null)).longValue();
        long j14 = -243907669;
        long j15 = 886;
        long j16 = -1;
        long j17 = jLongValue2 ^ j16;
        long jElapsedRealtime2 = (int) SystemClock.elapsedRealtime();
        long j18 = (((j14 ^ j16) | j17) ^ j16) | ((j17 | jElapsedRealtime2) ^ j16);
        long j19 = jElapsedRealtime2 ^ j16;
        long j110 = j19 | j14;
        j2 = (((long) 1773) * j14) + (((long) (-885)) * jLongValue2) + ((j18 | ((j110 | jLongValue2) ^ j16)) * j15) + (((long) (-1772)) * (j14 | ((j19 | jLongValue2) ^ j16))) + (j15 * (j110 ^ j16)) + ((long) 593106492);
        int elapsedCpuTime3 = (int) Process.getElapsedCpuTime();
        int i211 = ~(913355509 | elapsedCpuTime3);
        int i212 = ~elapsedCpuTime3;
        int i213 = i211 | (~((-1944385376) | i212));
        int i214 = ~((-913355510) | i212);
        i3 = ((int) (j2 >> 32)) & (872692562 + ((i213 | i214) * (-516)) + (((~(elapsedCpuTime3 | 2012542975)) | (~((-68157601) | i212))) * 516) + ((68157600 | i214) * 516));
        i4 = (int) Runtime.getRuntime().totalMemory();
        if (((((int) j2) & (2088992125 + (((-1344869702) | i4) * 376) + (((~((~i4) | 1027492812)) | (-2101305294)) * (-376)) + (((~(i4 | (-1027492813))) | 1830248073) * 376))) | i3) == 1) {
            e = (d + 103) % 128;
            objArr2 = new Object[]{new int[]{i}, new int[]{i ^ 10}, null, new int[]{i33 ^ (i33 << 5)}};
            int i215 = (~((-380409559) | i)) | 346031814;
            int i310 = ~i;
            int i311 = i2 + (-65543192) + ((i215 | (~(381681630 | i310))) * 886) + (((~(380409558 | i310)) | 347303886) * (-1772)) + ((~(i310 | 347303886)) * 886) + 16;
            int i312 = (i311 << 13) ^ i311;
            int i313 = i312 ^ (i312 >>> 17);
        } else {
            objArr2 = new Object[]{new int[]{i}, new int[]{i}, null, new int[1]};
            int iActiveCount2 = Thread.activeCount();
            int i314 = ~((-581050667) | iActiveCount2);
            int i315 = ~iActiveCount2;
            int i316 = i314 | (~(146662778 | i315));
            int i317 = ~(581050666 | i315);
            int i318 = i2 + 1533564260 + ((i316 | i317) * (-516)) + (((~(iActiveCount2 | (-10494251))) | (~((-136168529) | i315))) * 516) + ((136168528 | i317) * 516);
            int i319 = (i318 << 13) ^ i318;
            int i47 = i319 ^ (i319 >>> 17);
            ((int[]) objArr2[r10])[0] = i47 ^ (i47 << 5);
        }
        if (i != ((int[]) objArr2[1])[0]) {
            return objArr2;
        }
        Object[] objArr16 = new Object[1];
        f(true, "\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0000\u0000", new int[]{88, 40, 0, 0}, objArr16);
        file3 = new File(((String) objArr16[0]).intern());
        if (file3.canRead()) {
            line = null;
        } else {
            fileReader3 = new FileReader(file3);
            bufferedReader3 = new BufferedReader(fileReader3);
            line = bufferedReader3.readLine();
            objArr3 = new Object[1];
            j(new int[]{1407206329, -657978839}, TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 3, objArr3);
            if (line.equals(((String) objArr3[0]).intern())) {
                fileReader3.close();
                bufferedReader3.close();
            } else {
                fileReader3.close();
                bufferedReader3.close();
                e = (d + 3) % 128;
                line = null;
            }
        }
        Object[] objArr17 = new Object[1];
        j(new int[]{-1013620264, -1477947591, -1058883724, -1556416737, -1658508930, 468489119, 263603638, 1097219594, -1848228629, -592104269, 1124116541, -1598441706, -1593661988, 286851287, -1880347193, -1164637239}, AndroidCharacter.getMirror('0') - 17, objArr17);
        file2 = new File(((String) objArr17[0]).intern());
        if (file2.canRead()) {
            zEquals = false;
        } else {
            fileReader2 = new FileReader(file2);
            bufferedReader2 = new BufferedReader(fileReader2);
            String line4 = bufferedReader2.readLine();
            Object[] objArr18 = new Object[1];
            f(true, "\u0001", new int[]{128, 1, 0, 0}, objArr18);
            zEquals = line4.equals(((String) objArr18[0]).intern());
            fileReader2.close();
            bufferedReader2.close();
        }
        if (zEquals) {
            Object[] objArr19 = new Object[1];
            j(new int[]{1123949158, 597781747, -803565834, 672291792, 590017664, 647766240, -335534212, -897109362, -1907281286, -1221136485, -259606227, 562867847, -1907281286, -1221136485, -259606227, 562867847, -1507164082, -2101816250}, View.resolveSize(0, 0) + 36, objArr19);
            file = new File(((String) objArr19[0]).intern());
            if (file.canRead()) {
                zEquals2 = false;
            } else {
                fileReader = new FileReader(file);
                bufferedReader = new BufferedReader(fileReader);
                String line5 = bufferedReader.readLine();
                Object[] objArr110 = new Object[1];
                f(true, "\u0001", new int[]{128, 1, 0, 0}, objArr110);
                zEquals2 = line5.equals(((String) objArr110[0]).intern());
                fileReader.close();
                bufferedReader.close();
            }
            if (zEquals2) {
                e = (d + 19) % 128;
                if (line != null) {
                    Object[] objArr111 = {new int[]{i}, new int[]{i ^ 20}, line, new int[]{i43 ^ (i43 << 5)}};
                    int i48 = i2 + ((((~((-537912995) | i)) | 168824832) * 449) - 1557896062) + (((~((-537912995) | (~i))) | 168824832) * 449) + 16;
                    int i49 = i48 ^ (i48 << 13);
                    int i410 = i49 ^ (i49 >>> 17);
                    return objArr111;
                }
            }
        }
        Object[] objArr112 = {new int[]{i}, new int[]{i}, null, new int[]{i46 ^ (i46 << 5)}};
        int i411 = i2 + ((((~((-302596097) | i)) | 18252824) * 449) - 1205114252) + (((~((~i) | (-302596097))) | 18252824) * 449);
        int i412 = i411 ^ (i411 << 13);
        int i413 = i412 ^ (i412 >>> 17);
        return objArr112;
    }

    public static com.assaabloy.seos.c.a a(byte b) throws Throwable {
        int i = e + 109;
        d = i % 128;
        int i2 = i % 2;
        com.assaabloy.seos.c.a aVarD = d(Byte.valueOf(b), null);
        if (i2 == 0) {
            int i3 = 14 / 0;
        }
        int i4 = d + 91;
        e = i4 % 128;
        if (i4 % 2 == 0) {
            return aVarD;
        }
        throw null;
    }

    public static com.assaabloy.seos.c.a b() {
        return (com.assaabloy.seos.c.a) e(1406719817, (int) Runtime.getRuntime().totalMemory(), new Object[0], Thread.currentThread().getPriority(), Process.myPid(), (int) Process.getStartUptimeMillis(), -1406719817);
    }

    public static com.assaabloy.seos.c.a e(String str) {
        com.assaabloy.seos.c.a aVar = new com.assaabloy.seos.c.a(str, StatusWord.parse(new byte[]{106, -123}));
        int i = d + 35;
        e = i % 128;
        if (i % 2 != 0) {
            int i2 = 51 / 0;
        }
        return aVar;
    }

    public static com.assaabloy.seos.c.a d(String str) {
        com.assaabloy.seos.c.a aVar = new com.assaabloy.seos.c.a(str, StatusWord.SECURITY_STATUS_NOT_SATISFIED);
        int i = e + 111;
        d = i % 128;
        if (i % 2 == 0) {
            int i2 = 51 / 0;
        }
        return aVar;
    }

    private static /* synthetic */ Object d(Object[] objArr) throws Throwable {
        Object[] objArr2 = new Object[1];
        j(new int[]{-1575833816, 1237717892, -1309471504, 1336821269, -819385997, 533133600, -767334450, 201485302, 726315547, -1072428907, -1066717890, 973918997}, 21 - (ViewConfiguration.getDoubleTapTimeout() >> 16), objArr2);
        com.assaabloy.seos.c.a aVar = new com.assaabloy.seos.c.a(((String) objArr2[0]).intern(), StatusWord.FILE_FULL);
        int i = d + 91;
        e = i % 128;
        if (i % 2 != 0) {
            int i2 = 78 / 0;
        }
        return aVar;
    }

    public static com.assaabloy.seos.c.a d() {
        return (com.assaabloy.seos.c.a) e(1300331398, Thread.activeCount(), new Object[0], (int) Process.getElapsedCpuTime(), (int) Process.getStartUptimeMillis(), Process.myUid(), -1300331397);
    }
}
