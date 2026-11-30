package com.assaabloy.mobilekeys.api.internal.readback;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.assaabloy.mobilekeys.api.MobileKey;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.s;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public class c {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int a;
    private static int b;
    private static final Log4KeysLogger c;
    private static char[] d;
    private static int f;
    private static int i;
    private final com.assaabloy.mobilekeys.api.internal.l.e.a e;

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0024). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0022
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(int r6, int r7, byte r8) {
        /*
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.readback.c.$$a
            int r6 = r6 * 3
            int r6 = r6 + 1
            int r8 = 120 - r8
            int r7 = r7 + 4
            byte[] r1 = new byte[r6]
            r2 = 0
            if (r0 != 0) goto L12
            r3 = r6
            r5 = r2
            goto L24
        L12:
            r3 = r2
        L13:
            int r7 = r7 + 1
            byte r4 = (byte) r8
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r6) goto L22
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L22:
            r3 = r0[r7]
        L24:
            int r8 = r8 + r3
            r3 = r5
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.readback.c.$$c(int, int, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        i = 0;
        f = 1;
        b = 0;
        a = 1;
        b();
        Intrinsics.checkNotNullParameter(c.class, ResidentOffersDataFactory.EMPTY_STRING);
        try {
            Object[] objArr = {c.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            if (objE == null) {
                objE = com.assaabloy.mobilekeys.api.internal.e.a(704 - ((Process.getThreadPriority(0) + 20) >> 6), 42 - (Process.myPid() >> 22), (char) (TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 4770), -1006623861, false, "b", new Class[]{Class.class});
            }
            c = (Log4KeysLogger) ((Method) objE).invoke(null, objArr);
            f = (i + 25) % 128;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    public c(com.assaabloy.mobilekeys.api.internal.l.e.a aVar) {
        this.e = aVar;
    }

    static void b() {
        d = new char[]{31681, 31634, 31633, 31635, 31634, 31635, 31659, 31659, 31636, 31640, 31642, 31637, 31635, 31667, 31669, 31710, 31631, 31599, 31569, 31574, 31572, 31568, 31630, 31631, 31574, 31580, 31605, 31619, 31608, 31602, 31627, 31641, 31609, 31560, 31571, 31591, 31599, 31598, 31599, 31597, 31598, 31571};
    }

    private void e(List<MobileKey> list) throws Throwable {
        for (MobileKey mobileKey : list) {
            b = (a + 95) % 128;
            try {
                String readbackURL = mobileKey.getReadbackURL();
                if (readbackURL != null && readbackURL.length() > 0) {
                    new d(this.e, mobileKey.getExternalId(), mobileKey.getIdentifier().value()).a(readbackURL);
                }
                a = (b + 3) % 128;
            } catch (Exception e) {
                Log4KeysLogger log4KeysLogger = c;
                Object[] objArr = new Object[1];
                g(false, "\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000", new int[]{15, 27, 60, 19}, objArr);
                log4KeysLogger.warn(((String) objArr[0]).intern(), mobileKey.getIdentifier().value(), e);
            }
        }
    }

    private static void g(boolean z, String str, int[] iArr, Object[] objArr) throws Throwable {
        int i2;
        int i3;
        String str2 = str;
        Object bytes = str2;
        if (str2 != null) {
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        s sVar = new s();
        int i4 = 0;
        int i5 = iArr[0];
        int i10 = iArr[1];
        int i11 = iArr[2];
        int i12 = iArr[3];
        char[] cArr = d;
        Class cls = Integer.TYPE;
        if (cArr != null) {
            int length = cArr.length;
            char[] cArr2 = new char[length];
            int i13 = 0;
            while (i13 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr[i13])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(150973853);
                    if (objE == null) {
                        int iKeyCodeFromString = 1934 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING);
                        int i14 = 21 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1));
                        char cArgb = (char) Color.argb(i4, i4, i4, i4);
                        byte b2 = (byte) i4;
                        byte b3 = (byte) (b2 - 1);
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(iKeyCodeFromString, i14, cArgb, -1365535612, false, $$c(b2, b3, (byte) (b3 + 1)), new Class[]{cls});
                    }
                    cArr2[i13] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i13++;
                    bArr = bArr;
                    i4 = 0;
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
        char[] cArr3 = new char[i10];
        System.arraycopy(cArr, i5, cArr3, 0, i10);
        if (bArr2 != null) {
            char[] cArr4 = new char[i10];
            sVar.e = 0;
            char c2 = 0;
            while (true) {
                int i15 = sVar.e;
                if (i15 >= i10) {
                    break;
                }
                if (bArr2[i15] == 1) {
                    Object[] objArr3 = {Integer.valueOf(cArr3[i15]), Integer.valueOf(c2)};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-755456832);
                    if (objE2 == null) {
                        byte b4 = (byte) 0;
                        byte b5 = (byte) (b4 - 1);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1659 - Drawable.resolveOpacity(0, 0), KeyEvent.getDeadChar(0, 0) + 19, (char) (Process.myTid() >> 22), 1956421081, false, $$c(b4, b5, (byte) (b5 + 3)), new Class[]{cls, cls});
                    }
                    cArr4[i15] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                } else {
                    Object[] objArr4 = {Integer.valueOf(cArr3[i15]), Integer.valueOf(c2)};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(511204739);
                    if (objE3 == null) {
                        byte b10 = (byte) 0;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1621 - (ViewConfiguration.getTapTimeout() >> 16), (ViewConfiguration.getScrollBarSize() >> 8) + 18, (char) (1 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))), -1206098790, false, $$c(b10, (byte) (b10 - 1), $$a[2]), new Class[]{cls, cls});
                    }
                    cArr4[i15] = ((Character) ((Method) objE3).invoke(null, objArr4)).charValue();
                }
                c2 = cArr4[sVar.e];
                Object[] objArr5 = {sVar, sVar};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-258857249);
                if (objE4 == null) {
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 421, View.MeasureSpec.getMode(0) + 55, (char) (Process.myPid() >> 22), 1458970566, false, "w", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
            }
            cArr3 = cArr4;
        }
        if (i12 > 0) {
            $11 = ($10 + 45) % 128;
            char[] cArr5 = new char[i10];
            i2 = 0;
            System.arraycopy(cArr3, 0, cArr5, 0, i10);
            int i16 = i10 - i12;
            System.arraycopy(cArr5, 0, cArr3, i16, i12);
            System.arraycopy(cArr5, i12, cArr3, 0, i16);
        } else {
            i2 = 0;
        }
        if (z) {
            char[] cArr6 = new char[i10];
            while (true) {
                sVar.e = i2;
                int i17 = sVar.e;
                if (i17 >= i10) {
                    break;
                }
                cArr6[i17] = cArr3[(i10 - i17) - 1];
                i2 = i17 + 1;
            }
            cArr3 = cArr6;
        }
        if (i11 > 0) {
            sVar.e = 0;
            while (true) {
                int i18 = sVar.e;
                if (i18 >= i10) {
                    break;
                }
                int i19 = $10 + 101;
                $11 = i19 % 128;
                if (i19 % 2 == 0) {
                    cArr3[i18] = (char) (cArr3[i18] * iArr[3]);
                    i3 = i18 % 1;
                } else {
                    cArr3[i18] = (char) (cArr3[i18] - iArr[2]);
                    i3 = i18 + 1;
                }
                sVar.e = i3;
            }
        }
        objArr[0] = new String(cArr3);
    }

    static void init$0() {
        $$a = new byte[]{48, 24, 3, -68};
        $$b = 206;
    }

    public final synchronized void a() {
        try {
            try {
                e(new com.assaabloy.mobilekeys.api.internal.m.a(this.e).d());
                int i2 = b + 59;
                a = i2 % 128;
                if (i2 % 2 == 0) {
                    throw null;
                }
            } catch (Exception e) {
                Log4KeysLogger log4KeysLogger = c;
                Object[] objArr = new Object[1];
                g(true, "\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001", new int[]{0, 15, 0, 7}, objArr);
                log4KeysLogger.warn(((String) objArr[0]).intern(), (Throwable) e);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
