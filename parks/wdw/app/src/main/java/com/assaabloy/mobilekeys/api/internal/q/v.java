package com.assaabloy.mobilekeys.api.internal.q;

import android.graphics.ImageFormat;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Random;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
class v extends b {
    private static final byte[] $$d = null;
    private static final int $$e = 0;
    private static int $10;
    private static int $11;
    private static final Log4KeysLogger a;
    private static int b;
    private static int c;
    private static char[] e;
    private static int f;
    private static int g;
    private final q d;

    private static String $$f(int i, byte b2, int i2) {
        int i3 = i + 117;
        int i4 = i2 * 2;
        int i5 = (b2 * 2) + 4;
        byte[] bArr = $$d;
        byte[] bArr2 = new byte[i4 + 1];
        int i10 = -1;
        if (bArr == null) {
            i3 += i4;
            i5++;
        }
        while (true) {
            i10++;
            bArr2[i10] = (byte) i3;
            if (i10 == i4) {
                return new String(bArr2, 0);
            }
            i3 += bArr[i5];
            i5++;
        }
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        f = 0;
        g = 1;
        b = 0;
        c = 1;
        e();
        Intrinsics.checkNotNullParameter(v.class, ResidentOffersDataFactory.EMPTY_STRING);
        try {
            Object[] objArr = {v.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            if (objE == null) {
                objE = com.assaabloy.mobilekeys.api.internal.e.a(703 - ((byte) KeyEvent.getModifierMetaStateMask()), 41 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0), (char) (4770 - ExpandableListView.getPackedPositionType(0L)), -1006623861, false, "b", new Class[]{Class.class});
            }
            a = (Log4KeysLogger) ((Method) objE).invoke(null, objArr);
            g = (f + 1) % 128;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    public v(q qVar) {
        this.d = qVar;
    }

    static void e() {
        e = new char[]{31603, 31475, 31493, 31495, 31474, 31473, 31500, 31472, 31534, 31527, 31501, 31495, 31521, 31525, 31503, 31503, 31473, 31532, 31524, 31499, 31500, 31503, 31475, 31477, 31478, 31499, 31497, 31498, 31523, 31523, 31500, 31498, 31521};
    }

    private static void h(boolean z, String str, int[] iArr, Object[] objArr) throws Throwable {
        int i;
        String str2 = str;
        $11 = ($10 + 7) % 128;
        Object bytes = str2;
        if (str2 != null) {
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        com.e.b.s sVar = new com.e.b.s();
        int i2 = 0;
        int i3 = iArr[0];
        byte b2 = 1;
        int i4 = iArr[1];
        int i5 = 2;
        int i10 = iArr[2];
        int i11 = iArr[3];
        char[] cArr = e;
        Class cls = Integer.TYPE;
        if (cArr != null) {
            int length = cArr.length;
            char[] cArr2 = new char[length];
            int i12 = 0;
            while (i12 < length) {
                try {
                    byte b3 = b2;
                    Object[] objArr2 = {Integer.valueOf(cArr[i12])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(150973853);
                    if (objE == null) {
                        byte b4 = (byte) 3;
                        byte b5 = (byte) (b4 - 3);
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(KeyEvent.getDeadChar(i2, i2) + 1934, TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, i2) + 20, (char) (1 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1))), -1365535612, false, $$f(b4, b5, b5), new Class[]{cls});
                    }
                    cArr2[i12] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i12++;
                    $10 = ($11 + 17) % 128;
                    b2 = b3;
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
        byte b10 = b2;
        char[] cArr3 = new char[i4];
        System.arraycopy(cArr, i3, cArr3, 0, i4);
        if (bArr2 != null) {
            char[] cArr4 = new char[i4];
            sVar.e = 0;
            char c2 = 0;
            while (true) {
                int i13 = sVar.e;
                if (i13 >= i4) {
                    break;
                }
                if (bArr2[i13] == b10) {
                    int i14 = $11 + 51;
                    $10 = i14 % 128;
                    if (i14 % 2 != 0) {
                        char c3 = cArr3[i13];
                        Object[] objArr3 = new Object[i5];
                        objArr3[1] = Integer.valueOf(c2);
                        objArr3[0] = Integer.valueOf(c3);
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-755456832);
                        if (objE2 == null) {
                            int mode = View.MeasureSpec.getMode(0) + 1659;
                            int bitsPerPixel = 18 - ImageFormat.getBitsPerPixel(0);
                            char modifierMetaStateMask = (char) ((-1) - ((byte) KeyEvent.getModifierMetaStateMask()));
                            byte b11 = (byte) ($$e & 3);
                            byte b12 = (byte) (b11 - 1);
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(mode, bitsPerPixel, modifierMetaStateMask, 1956421081, false, $$f(b11, b12, b12), new Class[]{cls, cls});
                        }
                        cArr4[i13] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                        int i15 = 80 / 0;
                    } else {
                        Object[] objArr4 = {Integer.valueOf(cArr3[i13]), Integer.valueOf(c2)};
                        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-755456832);
                        if (objE3 == null) {
                            int threadPriority = ((Process.getThreadPriority(0) + 20) >> 6) + 1659;
                            int edgeSlop = (ViewConfiguration.getEdgeSlop() >> 16) + 19;
                            char maxKeyCode = (char) (KeyEvent.getMaxKeyCode() >> 16);
                            byte b13 = (byte) ($$e & 3);
                            byte b14 = (byte) (b13 - 1);
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(threadPriority, edgeSlop, maxKeyCode, 1956421081, false, $$f(b13, b14, b14), new Class[]{cls, cls});
                        }
                        cArr4[i13] = ((Character) ((Method) objE3).invoke(null, objArr4)).charValue();
                    }
                } else {
                    Object[] objArr5 = {Integer.valueOf(cArr3[i13]), Integer.valueOf(c2)};
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(511204739);
                    if (objE4 == null) {
                        byte b15 = (byte) 0;
                        byte b16 = b15;
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getEdgeSlop() >> 16) + 1621, 18 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), (char) (AndroidCharacter.getMirror('0') - '0'), -1206098790, false, $$f(b15, b16, b16), new Class[]{cls, cls});
                    }
                    cArr4[i13] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                }
                c2 = cArr4[sVar.e];
                Object[] objArr6 = {sVar, sVar};
                Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-258857249);
                if (objE5 == null) {
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(421 - (ViewConfiguration.getFadingEdgeLength() >> 16), AndroidCharacter.getMirror('0') + 7, (char) (KeyEvent.getMaxKeyCode() >> 16), 1458970566, false, "w", new Class[]{Object.class, Object.class});
                }
                ((Method) objE5).invoke(null, objArr6);
                i5 = 2;
                b10 = 1;
            }
            cArr3 = cArr4;
        }
        if (i11 > 0) {
            char[] cArr5 = new char[i4];
            i = 0;
            System.arraycopy(cArr3, 0, cArr5, 0, i4);
            int i16 = i4 - i11;
            System.arraycopy(cArr5, 0, cArr3, i16, i11);
            System.arraycopy(cArr5, i11, cArr3, 0, i16);
        } else {
            i = 0;
        }
        if (z) {
            $11 = ($10 + 65) % 128;
            char[] cArr6 = new char[i4];
            while (true) {
                sVar.e = i;
                int i17 = sVar.e;
                if (i17 >= i4) {
                    break;
                }
                cArr6[i17] = cArr3[(i4 - i17) - 1];
                i = i17 + 1;
            }
            cArr3 = cArr6;
        }
        if (i10 > 0) {
            sVar.e = 0;
            while (true) {
                int i18 = sVar.e;
                if (i18 >= i4) {
                    break;
                }
                cArr3[i18] = (char) (cArr3[i18] - iArr[2]);
                sVar.e = i18 + 1;
            }
        }
        objArr[0] = new String(cArr3);
    }

    static void init$0() {
        $$d = new byte[]{83, -75, 117, 11};
        $$e = 141;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.q.s
    public final String b(String str) {
        c = (b + 79) % 128;
        return null;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.q.s
    public final void c() {
        b = (c + 71) % 128;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.q.s
    public final e d(byte[] bArr, String str) throws Throwable {
        int i = c + 15;
        b = i % 128;
        if (i % 2 != 0) {
            Arrays.equals(q.c, this.d.a());
            throw null;
        }
        byte[] bArrA = this.d.a();
        if (!Arrays.equals(q.c, bArrA)) {
            byte[] bArrA2 = c.a();
            byte[] bArrB = c.b(bArr, bArrA, bArrA2);
            Arrays.fill(bArrA, (byte) 0);
            e eVar = new e(bArrB, bArrA2, null);
            c = (b + 77) % 128;
            return eVar;
        }
        Log4KeysLogger log4KeysLogger = a;
        Object[] objArr = new Object[1];
        h(true, "\u0000\u0000\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001", new int[]{0, 33, 145, 3}, objArr);
        log4KeysLogger.error(((String) objArr[0]).intern());
        Object[] objArr2 = new Object[1];
        h(true, "\u0000\u0000\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001", new int[]{0, 33, 145, 3}, objArr2);
        throw new SecurityException(((String) objArr2[0]).intern());
    }

    @Override // com.assaabloy.mobilekeys.api.internal.q.s
    public final byte[] d(e eVar) throws ApiException {
        c = (b + 27) % 128;
        byte[] bArrA = this.d.a();
        byte[] bArrE = c.e((byte[]) e.b(-2117353304, new Object[]{eVar}, new Random().nextInt(), Thread.activeCount(), (int) Runtime.getRuntime().maxMemory(), Thread.currentThread().getPriority(), 2117353307), bArrA, eVar.c());
        Arrays.fill(bArrA, (byte) 0);
        int i = b + 119;
        c = i % 128;
        if (i % 2 != 0) {
            return bArrE;
        }
        throw null;
    }
}
