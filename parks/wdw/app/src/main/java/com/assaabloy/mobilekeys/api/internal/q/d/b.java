package com.assaabloy.mobilekeys.api.internal.q.d;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;
import com.assaabloy.mobilekeys.api.internal.e;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.s;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Method;
import org.bouncycastle.util.io.Streams;

/* JADX INFO: loaded from: classes13.dex */
public final class b {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int a;
    private static char[] c;
    private static int e;
    private final int b;
    private final InputStream d;

    /* JADX WARN: Code duplicated, block: B:10:0x001f  */
    /* JADX WARN: Code duplicated, block: B:8:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x001f -> B:11:0x002b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x001f
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(short r6, int r7, short r8) {
        /*
            int r6 = r6 + 117
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.q.d.b.$$a
            int r7 = r7 + 4
            int r8 = r8 * 4
            int r1 = r8 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L13
            r3 = r0
            r4 = r2
            r0 = r7
            goto L2b
        L13:
            r3 = r2
        L14:
            byte r4 = (byte) r6
            r1[r3] = r4
            if (r3 != r8) goto L1f
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L1f:
            int r7 = r7 + 1
            int r3 = r3 + 1
            r4 = r0[r7]
            r5 = r7
            r7 = r6
            r6 = r4
            r4 = r3
            r3 = r0
            r0 = r5
        L2b:
            int r6 = r6 + r7
            r7 = r0
            r0 = r3
            r3 = r4
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.q.d.b.$$c(short, int, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        a = 0;
        e = 1;
        c = new char[]{31615, 31466, 31458, 31463, 31469, 31459, 31485, 31460, 31461, 31485, 31515, 31515, 31458, 31458, 31489, 31495, 31459, 31490, 31489, 31458, 31463, 31466, 31461, 31458, 31466, 31468, 31490, 31519, 31456, 31458, 31463, 31457, 31460, 31686, 31640, 31641, 31642, 31645, 31646, 31668, 31666, 31646, 31620, 31642, 31636, 31643, 31644, 31636, 31652, 31674, 31674, 31683, 31667, 31642, 31618, 31617, 31641, 31666, 31675, 31647, 31638, 31641, 31671, 31684, 31643, 31618, 31643, 31638, 31642, 31638, 31666, 31670, 31645, 31646, 31642, 31667, 31667, 31642, 31616, 31647, 31670, 31666, 31636, 31637, 31639, 31643, 31643, 31646, 31644, 31673, 31676, 31640, 31641, 31642, 31645, 31646, 31668, 31704, 31652, 31663, 31670, 31698, 31674, 31674, 31683, 31667, 31642, 31618, 31617, 31641, 31666, 31673, 31643, 31635, 31634, 31638, 31643, 31642, 31667, 31670, 31640, 31641, 31642, 31645, 31646, 31602, 31478, 31479, 31475, 31532, 31532, 31475, 31481, 31480, 31535, 31531, 31501, 31502, 31472, 31476, 31476, 31479, 31477, 31506, 31509, 31473, 31474, 31475, 31478, 31479, 31533, 31535, 31479, 31481, 31476, 31531, 31507, 31479, 31501, 31472, 31504, 31538, 31547, 31537, 31530, 31502, 31479, 31484, 31687, 31642, 31667, 31668, 31646, 31645, 31642, 31641, 31640, 31670, 31673, 31643, 31641, 31617, 31618, 31640, 31665, 31667, 31642, 31671, 31674, 31620, 31618, 31671, 31702, 31702, 31670, 31639, 31635, 31643, 31619, 31619, 31673, 31666, 31636, 31644, 31618, 31618, 31619, 31618, 31616, 31641, 31665, 31709, 31679, 31641, 31617, 31642, 31506, 31489, 31507};
    }

    public b(byte[] bArr) {
        this.d = new ByteArrayInputStream(bArr);
        this.b = bArr.length;
    }

    private static void f(boolean z, String str, int[] iArr, Object[] objArr) throws Throwable {
        String str2 = str;
        Object bytes = str2;
        if (str2 != null) {
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        s sVar = new s();
        int i = 0;
        int i2 = iArr[0];
        int i3 = iArr[1];
        int i4 = iArr[2];
        int i5 = iArr[3];
        char[] cArr = c;
        char c2 = '0';
        Class cls = Integer.TYPE;
        if (cArr != null) {
            int length = cArr.length;
            char[] cArr2 = new char[length];
            int i10 = 0;
            while (i10 < length) {
                try {
                    int i11 = i;
                    Object[] objArr2 = {Integer.valueOf(cArr[i10])};
                    Object objE = e.e(150973853);
                    if (objE == null) {
                        int iLastIndexOf = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, c2) + 1935;
                        int iBlue = 20 - Color.blue(i11);
                        char packedPositionType = (char) ExpandableListView.getPackedPositionType(0L);
                        byte b = (byte) ($$b & 3);
                        byte b2 = (byte) (b - 4);
                        objE = e.a(iLastIndexOf, iBlue, packedPositionType, -1365535612, false, $$c(b, b2, (byte) (b2 + 1)), new Class[]{cls});
                    }
                    cArr2[i10] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i10++;
                    i = i11;
                    bArr = bArr;
                    cArr2 = cArr2;
                    c2 = '0';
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
        int i12 = i;
        char[] cArr3 = new char[i3];
        System.arraycopy(cArr, i2, cArr3, i12, i3);
        if (bArr2 != null) {
            $11 = ($10 + 79) % 128;
            char[] cArr4 = new char[i3];
            sVar.e = i12;
            char c3 = 0;
            while (true) {
                int i13 = sVar.e;
                if (i13 >= i3) {
                    break;
                }
                if (bArr2[i13] == 1) {
                    Object[] objArr3 = {Integer.valueOf(cArr3[i13]), Integer.valueOf(c3)};
                    Object objE2 = e.e(-755456832);
                    if (objE2 == null) {
                        int iAxisFromString = 1658 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING);
                        int offsetAfter = TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 19;
                        char c4 = (char) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 1);
                        byte b3 = (byte) ($$b & 1);
                        byte b4 = (byte) (-b3);
                        objE2 = e.a(iAxisFromString, offsetAfter, c4, 1956421081, false, $$c(b3, b4, (byte) (b4 + 1)), new Class[]{cls, cls});
                    }
                    cArr4[i13] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                } else {
                    Object[] objArr4 = {Integer.valueOf(cArr3[i13]), Integer.valueOf(c3)};
                    Object objE3 = e.e(511204739);
                    if (objE3 == null) {
                        byte b5 = (byte) 0;
                        byte b10 = (byte) (b5 - 1);
                        objE3 = e.a(1621 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), (ViewConfiguration.getEdgeSlop() >> 16) + 18, (char) Color.alpha(0), -1206098790, false, $$c(b5, b10, (byte) (b10 + 1)), new Class[]{cls, cls});
                    }
                    cArr4[i13] = ((Character) ((Method) objE3).invoke(null, objArr4)).charValue();
                }
                c3 = cArr4[sVar.e];
                Object[] objArr5 = {sVar, sVar};
                Object objE4 = e.e(-258857249);
                if (objE4 == null) {
                    objE4 = e.a((ViewConfiguration.getLongPressTimeout() >> 16) + 421, 55 - Color.alpha(0), (char) ((-1) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0)), 1458970566, false, "w", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
            }
            cArr3 = cArr4;
        }
        if (i5 > 0) {
            char[] cArr5 = new char[i3];
            System.arraycopy(cArr3, 0, cArr5, 0, i3);
            int i14 = i3 - i5;
            System.arraycopy(cArr5, 0, cArr3, i14, i5);
            System.arraycopy(cArr5, i5, cArr3, 0, i14);
            $10 = ($11 + 57) % 128;
        }
        if (z) {
            $11 = ($10 + 51) % 128;
            char[] cArr6 = new char[i3];
            sVar.e = 0;
            while (true) {
                int i15 = sVar.e;
                if (i15 >= i3) {
                    break;
                }
                cArr6[i15] = cArr3[(i3 - i15) - 1];
                sVar.e = i15 + 1;
            }
            cArr3 = cArr6;
        }
        if (i4 > 0) {
            sVar.e = 0;
            while (true) {
                int i16 = sVar.e;
                if (i16 >= i3) {
                    break;
                }
                cArr3[i16] = (char) (cArr3[i16] - iArr[2]);
                sVar.e = i16 + 1;
            }
        }
        objArr[0] = new String(cArr3);
    }

    static void init$0() {
        $$a = new byte[]{17, -32, 61, -42};
        $$b = 111;
    }

    public final d d() throws Throwable {
        int i = this.d.read();
        if (i > 0) {
            int iD = d(this.d, this.b);
            if ((i & 192) != 192) {
                e = (a + 21) % 128;
                if ((i & 64) != 0) {
                    byte[] bArr = new byte[iD];
                    Streams.readFully(this.d, bArr);
                    return new d(bArr, i);
                }
            }
            return null;
        }
        if (i == 0) {
            Object[] objArr = new Object[1];
            f(false, "\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001", new int[]{0, 33, 169, 0}, objArr);
            throw new IOException(((String) objArr[0]).intern());
        }
        int i2 = e + 87;
        a = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 95 / 0;
        }
        return null;
    }

    private static int d(InputStream inputStream, int i) throws Throwable {
        int i2 = inputStream.read();
        if ((i2 >>> 7) == 0) {
            int i3 = e + 77;
            a = i3 % 128;
            if (i3 % 2 == 0) {
                return i2;
            }
            throw null;
        }
        if (128 == i2) {
            a = (e + 65) % 128;
            return -1;
        }
        if (i2 < 0) {
            Object[] objArr = new Object[1];
            f(false, "\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000", new int[]{33, 30, 0, 15}, objArr);
            throw new EOFException(((String) objArr[0]).intern());
        }
        if (255 == i2) {
            Object[] objArr2 = new Object[1];
            f(false, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0000\u0000\u0000", new int[]{63, 38, 0, 0}, objArr2);
            throw new IOException(((String) objArr2[0]).intern());
        }
        int i4 = i2 & SignalFilter.MAX_RSSI;
        int i5 = 0;
        int i10 = 0;
        do {
            int i11 = inputStream.read();
            if (i11 < 0) {
                Object[] objArr3 = new Object[1];
                f(false, "\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000", new int[]{101, 24, 0, 0}, objArr3);
                throw new EOFException(((String) objArr3[0]).intern());
            }
            if ((i5 >>> 23) != 0) {
                Object[] objArr4 = new Object[1];
                f(false, "\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001", new int[]{125, 43, 153, 0}, objArr4);
                throw new IOException(((String) objArr4[0]).intern());
            }
            i5 = (i5 << 8) + i11;
            i10++;
        } while (i10 < i4);
        if (i5 < i) {
            int i12 = e + 17;
            a = i12 % 128;
            if (i12 % 2 == 0) {
                return i5;
            }
            throw null;
        }
        StringBuilder sb = new StringBuilder();
        Object[] objArr5 = new Object[1];
        f(true, "\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0001", new int[]{168, 47, 0, 42}, objArr5);
        sb.append(((String) objArr5[0]).intern());
        sb.append(i5);
        Object[] objArr6 = new Object[1];
        f(true, "\u0000\u0001\u0001\u0000", new int[]{215, 4, 180, 0}, objArr6);
        sb.append(((String) objArr6[0]).intern());
        sb.append(i);
        throw new IOException(sb.toString());
    }
}
