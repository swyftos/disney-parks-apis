package com.assaabloy.seos.c.b;

import android.graphics.Color;
import android.graphics.PointF;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.crypto.EncryptionAlgorithm;
import com.assaabloy.seos.access.crypto.HashAlgorithm;
import com.assaabloy.seos.access.domain.AlgorithmInfo;
import com.assaabloy.seos.access.domain.KeyNumber;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.lang.reflect.Method;
import java.util.Random;

/* JADX INFO: loaded from: classes13.dex */
public final class x implements z {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10;
    private static int $11;
    private static char[] c;
    private static int e;
    private static int h;
    private final KeyNumber a;
    private final boolean b;
    private final boolean d;

    public static class b implements ac<x> {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$d = 0;
        private static int $10;
        private static int $11;
        private static int b;
        private static int c;
        private static char[] d;

        /* JADX WARN: Code duplicated, block: B:10:0x0023  */
        /* JADX WARN: Code duplicated, block: B:8:0x001d  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0025). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$e(int r6, short r7, int r8) {
            /*
                int r6 = 120 - r6
                int r8 = r8 * 4
                int r8 = 4 - r8
                int r7 = r7 * 2
                int r7 = r7 + 1
                byte[] r0 = com.assaabloy.seos.c.b.x.b.$$c
                byte[] r1 = new byte[r7]
                r2 = 0
                if (r0 != 0) goto L15
                r3 = r6
                r6 = r7
                r4 = r2
                goto L25
            L15:
                r3 = r2
            L16:
                int r4 = r3 + 1
                byte r5 = (byte) r6
                r1[r3] = r5
                if (r4 != r7) goto L23
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L23:
                r3 = r0[r8]
            L25:
                int r8 = r8 + 1
                int r6 = r6 + r3
                r3 = r4
                goto L16
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.b.x.b.$$e(int, short, int):java.lang.String");
        }

        static {
            init$1();
            $10 = 0;
            $11 = 1;
            init$0();
            b = 0;
            c = 1;
            d = new char[]{31695, 31630, 31653, 31679, 31647, 31622, 31624, 31677, 31675, 31618, 31650, 31677, 31620, 31625, 31629, 31601, 31655, 31677, 31645, 31621, 31621, 31675, 31678, 31618, 31618, 31619, 31619, 31638, 31639, 31619, 31619, 31647, 31622, 31653, 31694, 31648, 31648, 31694, 31649, 31628, 31651, 31579, 31592, 31585, 31568, 31576, 31579, 31572, 31571, 31576, 31591, 31590, 31579, 31579, 31574, 31569, 31576, 31577, 31569, 31690, 31646, 31639, 31638, 31643, 31620, 31644, 31637, 31646, 31646, 31643, 31642, 31654, 31658, 31616, 31659, 31652, 31635, 31686, 31620, 31617, 31641, 31658, 31695, 31654, 31623, 31652, 31679, 31644, 31618, 31622, 31617, 31647, 31645, 31638, 31541, 31566, 31564, 31539, 31549, 31539, 31539, 31547, 31539, 31541, 31548, 31549, 31542, 31571, 31573, 31540, 31541, 31536, 31564, 31539, 31549, 31579, 31573, 31544, 31541, 31565, 31566, 31571, 31575, 31538, 31539, 31546, 31541, 31538, 31575, 31579, 31520, 31520, 31579, 31572, 31571, 31573, 31719, 31679, 31617, 31616, 31641, 31673, 31649, 31622, 31622, 31649, 31677, 31640, 31643, 31616, 31641, 31640, 31677, 31674, 31645, 31619, 31641, 31634, 31636, 31634, 31634, 31641, 31639, 31633, 31639, 31640, 31636, 31720, 31719, 31649, 31622, 31622, 31649, 31677, 31640, 31643, 31616, 31641, 31640, 31677, 31673, 31636, 31635, 31643, 31646, 31675, 31649, 31619, 31641, 31634, 31638, 31643, 31642, 31675, 31649, 31619, 31641, 31634, 31638, 31643, 31642, 31635, 31639, 31646};
        }

        /* JADX WARN: Code duplicated, block: B:32:0x00ea A[Catch: all -> 0x01db, TryCatch #0 {all -> 0x01db, blocks: (B:10:0x0035, B:12:0x0048, B:14:0x007c, B:30:0x00d1, B:32:0x00ea, B:33:0x011f, B:43:0x0195, B:45:0x01a8, B:46:0x01d1, B:36:0x0133, B:38:0x014e, B:40:0x0181), top: B:73:0x0035 }] */
        /* JADX WARN: Code duplicated, block: B:35:0x0130  */
        /* JADX WARN: Code duplicated, block: B:38:0x014e A[Catch: all -> 0x01db, TryCatch #0 {all -> 0x01db, blocks: (B:10:0x0035, B:12:0x0048, B:14:0x007c, B:30:0x00d1, B:32:0x00ea, B:33:0x011f, B:43:0x0195, B:45:0x01a8, B:46:0x01d1, B:36:0x0133, B:38:0x014e, B:40:0x0181), top: B:73:0x0035 }] */
        /* JADX WARN: Code duplicated, block: B:39:0x0180  */
        private static void a(boolean z, String str, int[] iArr, Object[] objArr) throws Throwable {
            int i;
            char[] cArr;
            char c2;
            Object objE;
            Object objE2;
            String str2 = str;
            Object bytes = str2;
            if (str2 != null) {
                $11 = ($10 + 69) % 128;
                bytes = str2.getBytes("ISO-8859-1");
            }
            byte[] bArr = (byte[]) bytes;
            com.e.b.s sVar = new com.e.b.s();
            int i2 = 0;
            int i3 = iArr[0];
            int i4 = iArr[1];
            int i5 = 2;
            int i10 = iArr[2];
            int i11 = iArr[3];
            char[] cArr2 = d;
            Class cls = Integer.TYPE;
            if (cArr2 != null) {
                int length = cArr2.length;
                char[] cArr3 = new char[length];
                int i12 = 0;
                while (i12 < length) {
                    try {
                        int i13 = i5;
                        Object[] objArr2 = {Integer.valueOf(cArr2[i12])};
                        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(150973853);
                        if (objE3 == null) {
                            byte b2 = (byte) i2;
                            byte b3 = b2;
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1934 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), 20 - (KeyEvent.getMaxKeyCode() >> 16), (char) (ViewConfiguration.getEdgeSlop() >> 16), -1365535612, false, $$e(b2, b3, b3), new Class[]{cls});
                        }
                        cArr3[i12] = ((Character) ((Method) objE3).invoke(null, objArr2)).charValue();
                        i12++;
                        i5 = i13;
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
                cArr2 = cArr3;
            }
            byte[] bArr2 = bArr;
            int i14 = i5;
            char[] cArr4 = new char[i4];
            System.arraycopy(cArr2, i3, cArr4, 0, i4);
            if (bArr2 != null) {
                $11 = ($10 + 41) % 128;
                char[] cArr5 = new char[i4];
                sVar.e = 0;
                char c3 = 0;
                while (true) {
                    int i15 = sVar.e;
                    if (i15 >= i4) {
                        break;
                    }
                    int i16 = $10 + 75;
                    $11 = i16 % 128;
                    if (i16 % 2 != 0) {
                        c2 = 1;
                        if (bArr2[i15] == 1) {
                            char c4 = cArr4[i15];
                            Object[] objArr3 = new Object[i14];
                            objArr3[c2] = Integer.valueOf(c3);
                            objArr3[0] = Integer.valueOf(c4);
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-755456832);
                            if (objE2 == null) {
                                byte b4 = (byte) 2;
                                byte b5 = (byte) (b4 - 2);
                                objE2 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getWindowTouchSlop() >> 8) + 1659, View.getDefaultSize(0, 0) + 19, (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 1), 1956421081, false, $$e(b4, b5, b5), new Class[]{cls, cls});
                            }
                            cArr5[i15] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                        } else {
                            Object[] objArr4 = {Integer.valueOf(cArr4[i15]), Integer.valueOf(c3)};
                            objE = com.assaabloy.mobilekeys.api.internal.e.e(511204739);
                            if (objE == null) {
                                byte b10 = (byte) 3;
                                byte b11 = (byte) (b10 - 3);
                                objE = com.assaabloy.mobilekeys.api.internal.e.a((Process.myPid() >> 22) + 1621, (ViewConfiguration.getKeyRepeatDelay() >> 16) + 18, (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), -1206098790, false, $$e(b10, b11, b11), new Class[]{cls, cls});
                            }
                            cArr5[i15] = ((Character) ((Method) objE).invoke(null, objArr4)).charValue();
                        }
                    } else if (bArr2[i15] == 0) {
                        c2 = 1;
                        char c5 = cArr4[i15];
                        Object[] objArr5 = new Object[i14];
                        objArr5[c2] = Integer.valueOf(c3);
                        objArr5[0] = Integer.valueOf(c5);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-755456832);
                        if (objE2 == null) {
                            byte b12 = (byte) 2;
                            byte b13 = (byte) (b12 - 2);
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getWindowTouchSlop() >> 8) + 1659, View.getDefaultSize(0, 0) + 19, (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 1), 1956421081, false, $$e(b12, b13, b13), new Class[]{cls, cls});
                        }
                        cArr5[i15] = ((Character) ((Method) objE2).invoke(null, objArr5)).charValue();
                    } else {
                        Object[] objArr6 = {Integer.valueOf(cArr4[i15]), Integer.valueOf(c3)};
                        objE = com.assaabloy.mobilekeys.api.internal.e.e(511204739);
                        if (objE == null) {
                            byte b14 = (byte) 3;
                            byte b15 = (byte) (b14 - 3);
                            objE = com.assaabloy.mobilekeys.api.internal.e.a((Process.myPid() >> 22) + 1621, (ViewConfiguration.getKeyRepeatDelay() >> 16) + 18, (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), -1206098790, false, $$e(b14, b15, b15), new Class[]{cls, cls});
                        }
                        cArr5[i15] = ((Character) ((Method) objE).invoke(null, objArr6)).charValue();
                    }
                    c3 = cArr5[sVar.e];
                    Object[] objArr7 = {sVar, sVar};
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-258857249);
                    if (objE4 == null) {
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(421 - View.MeasureSpec.getSize(0), (ViewConfiguration.getScrollDefaultDelay() >> 16) + 55, (char) (KeyEvent.getMaxKeyCode() >> 16), 1458970566, false, "w", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE4).invoke(null, objArr7);
                    i14 = 2;
                }
                cArr4 = cArr5;
            }
            if (i11 > 0) {
                $11 = ($10 + 33) % 128;
                char[] cArr6 = new char[i4];
                System.arraycopy(cArr4, 0, cArr6, 0, i4);
                int i17 = i4 - i11;
                System.arraycopy(cArr6, 0, cArr4, i17, i11);
                System.arraycopy(cArr6, i11, cArr4, 0, i17);
            }
            if (z) {
                int i18 = $11 + 109;
                $10 = i18 % 128;
                if (i18 % 2 != 0) {
                    cArr = new char[i4];
                    i = 0;
                } else {
                    i = 0;
                    cArr = new char[i4];
                }
                sVar.e = i;
                while (true) {
                    int i19 = sVar.e;
                    if (i19 >= i4) {
                        break;
                    }
                    cArr[i19] = cArr4[(i4 - i19) - 1];
                    sVar.e = i19 + 1;
                }
                cArr4 = cArr;
            }
            if (i10 > 0) {
                sVar.e = 0;
                while (true) {
                    int i20 = sVar.e;
                    if (i20 >= i4) {
                        break;
                    }
                    cArr4[i20] = (char) (cArr4[i20] - iArr[2]);
                    sVar.e = i20 + 1;
                }
            }
            objArr[0] = new String(cArr4);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0028  */
        /* JADX WARN: Code duplicated, block: B:8:0x0020  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:11:0x0032). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0028
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static void f(int r6, short r7, byte r8, java.lang.Object[] r9) {
            /*
                int r8 = r8 * 4
                int r0 = 1 - r8
                int r6 = r6 * 3
                int r6 = 4 - r6
                int r7 = r7 * 2
                int r7 = 99 - r7
                byte[] r1 = com.assaabloy.seos.c.b.x.b.$$a
                byte[] r0 = new byte[r0]
                r2 = 0
                int r8 = 0 - r8
                if (r1 != 0) goto L1a
                r3 = r1
                r4 = r2
                r1 = r7
                r7 = r6
                goto L32
            L1a:
                r3 = r2
            L1b:
                byte r4 = (byte) r7
                r0[r3] = r4
                if (r3 != r8) goto L28
                java.lang.String r6 = new java.lang.String
                r6.<init>(r0, r2)
                r9[r2] = r6
                return
            L28:
                int r3 = r3 + 1
                r4 = r1[r6]
                r5 = r7
                r7 = r6
                r6 = r4
                r4 = r3
                r3 = r1
                r1 = r5
            L32:
                int r6 = r6 + r1
                int r7 = r7 + 1
                r1 = r7
                r7 = r6
                r6 = r1
                r1 = r3
                r3 = r4
                goto L1b
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.b.x.b.f(int, short, byte, java.lang.Object[]):void");
        }

        static void init$0() {
            $$a = new byte[]{110, -46, -31, -15};
            $$b = 156;
        }

        static void init$1() {
            $$c = new byte[]{44, -120, 57, -35};
            $$d = 117;
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0030, code lost:
        
            if (r3.b() == 0) goto L14;
         */
        @Override // com.assaabloy.seos.c.b.ac
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean b(com.assaabloy.seos.c.d.b r3) {
            /*
                r2 = this;
                boolean r2 = r3.l()
                r0 = 0
                if (r2 == 0) goto L43
                byte r2 = r3.c()
                r1 = -91
                if (r2 != r1) goto L24
                byte r2 = r3.b()
                r1 = 7
                if (r2 == r1) goto L32
                int r2 = com.assaabloy.seos.c.b.x.b.c
                int r2 = r2 + 91
                int r2 = r2 % 128
                com.assaabloy.seos.c.b.x.b.b = r2
                byte r2 = r3.b()
                if (r2 == 0) goto L32
            L24:
                byte r2 = r3.c()
                r1 = 21
                if (r2 != r1) goto L43
                byte r2 = r3.b()
                if (r2 != 0) goto L43
            L32:
                int r2 = com.assaabloy.seos.c.b.x.b.c
                int r2 = r2 + 65
                int r3 = r2 % 128
                com.assaabloy.seos.c.b.x.b.b = r3
                int r2 = r2 % 2
                r3 = 1
                if (r2 == 0) goto L42
                r2 = 33
                int r2 = r2 / r0
            L42:
                return r3
            L43:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.b.x.b.b(com.assaabloy.seos.c.d.b):boolean");
        }

        @Override // com.assaabloy.seos.c.b.ac
        public final /* bridge */ /* synthetic */ z c(com.assaabloy.seos.c.d.b bVar, byte[] bArr) throws Throwable {
            b = (c + 89) % 128;
            x xVarC = c(bVar);
            int i = c + 77;
            b = i % 128;
            if (i % 2 == 0) {
                return xVarC;
            }
            throw null;
        }

        @Override // com.assaabloy.seos.c.b.ac
        public final boolean e() {
            int i = b + 31;
            c = i % 128;
            return i % 2 != 0;
        }

        private static x c(com.assaabloy.seos.c.d.b bVar) throws Throwable {
            boolean z = bVar.b() == 7;
            byte bA = bVar.a();
            if (!z && bA != 0) {
                throw com.assaabloy.seos.c.j.x.b(bA);
            }
            if (bVar.e().length == 0) {
                try {
                    return new x(KeyNumber.fromKeyRef(bA), z, bVar.c() == 21);
                } catch (EnumConstantNotPresentException unused) {
                    throw com.assaabloy.seos.c.j.x.b(bA);
                }
            }
            Object[] objArr = new Object[1];
            a(false, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000", new int[]{0, 40, 11, 27}, objArr);
            throw com.assaabloy.seos.c.j.x.a(((String) objArr[0]).intern());
        }

        public static Object[] e(int i, int i2) throws Throwable {
            Object[] objArr;
            Object[] objArr2;
            String str;
            boolean zEquals;
            boolean zEquals2;
            String[] strArr;
            int i3;
            int i4 = c + 55;
            b = i4 % 128;
            try {
                if (i4 % 2 != 0) {
                    strArr = new String[4];
                    Object[] objArr3 = new Object[1];
                    a(false, "\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001", new int[]{40, 19, 61, 19}, objArr3);
                    strArr[0] = ((String) objArr3[0]).intern();
                    Object[] objArr4 = new Object[1];
                    a(true, "\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001", new int[]{59, 18, 0, 5}, objArr4);
                    strArr[0] = ((String) objArr4[0]).intern();
                    i3 = 1;
                } else {
                    Object[] objArr5 = new Object[1];
                    a(false, "\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001", new int[]{40, 19, 61, 19}, objArr5);
                    String strIntern = ((String) objArr5[0]).intern();
                    Object[] objArr6 = new Object[1];
                    a(false, "\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001", new int[]{59, 18, 0, 5}, objArr6);
                    strArr = new String[]{strIntern, ((String) objArr6[0]).intern()};
                    i3 = 0;
                }
                while (true) {
                    if (i3 >= 2) {
                        objArr = new Object[]{new int[]{i}, new int[]{i}, null, new int[1]};
                        int i5 = ~((int) SystemClock.uptimeMillis());
                        int i10 = i2 + ((((-27574076) + (((~(i5 | 729329071)) | (~((-1614851) | i5))) * (-184))) + ((((~((-729328684) | i5)) | 727713833) | (~(1615238 | i5))) * 184)) - 71576);
                        int i11 = i10 ^ (i10 << 13);
                        int i12 = i11 ^ (i11 >>> 17);
                        ((int[]) objArr[3])[0] = i12 ^ (i12 << 5);
                        break;
                    }
                    c = (b + 95) % 128;
                    String str2 = strArr[i3];
                    Object[] objArr7 = new Object[1];
                    a(true, "\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001", new int[]{77, 16, 6, 0}, objArr7);
                    Class<?> cls = Class.forName(((String) objArr7[0]).intern());
                    if (((Boolean) cls.getMethod(str2, null).invoke(cls, null)).booleanValue()) {
                        objArr = new Object[]{new int[]{i}, new int[]{i ^ 1}, null, new int[1]};
                        int iNextInt = new Random().nextInt();
                        int i13 = ~iNextInt;
                        int i14 = i2 + 1733337612 + ((iNextInt | 156373264) * 988) + (((~(424811450 | i13)) | 34463808) * (-1976)) + (((~(iNextInt | (-302901995))) | 156373264 | (~(302901994 | i13))) * 988) + 16;
                        int i15 = (i14 << 13) ^ i14;
                        int i16 = i15 ^ (i15 >>> 17);
                        ((int[]) objArr[3])[0] = i16 ^ (i16 << 5);
                        break;
                    }
                    i3++;
                }
            } catch (Exception unused) {
                objArr = new Object[]{new int[]{i}, new int[]{i ^ 2}, null, new int[1]};
                int iMyUid = Process.myUid();
                int i17 = ~iMyUid;
                int i18 = i2 + (-614125398) + ((iMyUid | 705573067) * (-859)) + (((~(iMyUid | (-4298))) | (~(705573067 | i17))) * 859) + (((~((-22140378) | i17)) | 22136080) * 859) + 16;
                int i19 = (i18 << 13) ^ i18;
                int i20 = i19 ^ (i19 >>> 17);
                ((int[]) objArr[3])[0] = i20 ^ (i20 << 5);
            }
            if (i != ((int[]) objArr[1])[0]) {
                return objArr;
            }
            try {
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1828678542);
                if (objE == null) {
                    int absoluteGravity = 1915 - Gravity.getAbsoluteGravity(0, 0);
                    int iRed = Color.red(0) + 19;
                    char windowTouchSlop = (char) (51163 - (ViewConfiguration.getWindowTouchSlop() >> 8));
                    byte b2 = (byte) 0;
                    byte b3 = b2;
                    Object[] objArr8 = new Object[1];
                    f(b2, b3, b3, objArr8);
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(absoluteGravity, iRed, windowTouchSlop, -895790441, false, (String) objArr8[0], new Class[0]);
                }
                long jLongValue = ((Long) ((Method) objE).invoke(null, null)).longValue();
                long j = -1735219958;
                long j2 = -560;
                long j3 = i;
                long j4 = -1;
                long j5 = j3 ^ j4;
                long j10 = (((long) (-559)) * j) + (((long) 561) * jLongValue) + (((j5 | j) ^ j4) * j2) + (((((jLongValue ^ j4) | j) | j3) ^ j4) * j2) + (((long) 560) * (((j5 | jLongValue) ^ j4) | (((j ^ j4) | jLongValue) ^ j4))) + ((long) 2084418781);
                int i21 = (int) (j10 >> 32);
                int i22 = ~i;
                if (((i21 & ((-1056208182) + (((~(i22 | 1211942864)) | (-1300090843)) * (-160)) + ((1211942864 | (~((-225283547) | i22))) * 160))) | (((int) j10) & (702027140 + (((~(993670451 | i22)) | 443555958) * (-933)) + (((~(443555958 | i22)) | 554308865) * 933) + 1902466618))) == 1) {
                    objArr2 = new Object[]{new int[]{i}, new int[]{i ^ 10}, null, new int[]{i ^ (i << 5)}};
                    int i23 = i2 + 277248812 + (((~((-49281) | i22)) | (~((-33557084) | i))) * (-302)) + ((~((-49281) | i)) * (-604)) + (((~((-33606364) | i)) | (-794876892)) * 302) + 16;
                    int i24 = (i23 << 13) ^ i23;
                    int i25 = i24 ^ (i24 >>> 17);
                    c = (b + 41) % 128;
                } else {
                    objArr2 = new Object[]{new int[]{i}, new int[]{i}, null, new int[1]};
                    int id = (int) Thread.currentThread().getId();
                    int i26 = (-450023666) + (((~((~id) | 120634988)) | (-934346622)) * (-245));
                    int i27 = ~(id | 120634988);
                    int i28 = i2 + i26 + (i27 * (-245)) + ((i27 | 848348433) * 245);
                    int i29 = (i28 << 13) ^ i28;
                    int i30 = i29 ^ (i29 >>> 17);
                    ((int[]) objArr2[3])[0] = i30 ^ (i30 << 5);
                }
                if (i != ((int[]) objArr2[1])[0]) {
                    b = (c + 59) % 128;
                    return objArr2;
                }
                try {
                    Object[] objArr9 = new Object[1];
                    a(true, "\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0000\u0000", new int[]{93, 40, 90, 0}, objArr9);
                    File file = new File(((String) objArr9[0]).intern());
                    if (file.canRead()) {
                        FileReader fileReader = new FileReader(file);
                        BufferedReader bufferedReader = new BufferedReader(fileReader);
                        try {
                            String line = bufferedReader.readLine();
                            Object[] objArr10 = new Object[1];
                            a(true, null, new int[]{133, 3, 53, 2}, objArr10);
                            if (line.equals(((String) objArr10[0]).intern())) {
                                fileReader.close();
                                bufferedReader.close();
                                str = null;
                            } else {
                                c = (b + 87) % 128;
                                fileReader.close();
                                bufferedReader.close();
                                str = line;
                            }
                        } catch (Throwable th2) {
                            fileReader.close();
                            bufferedReader.close();
                            throw th2;
                        }
                    } else {
                        int i31 = c + 103;
                        b = i31 % 128;
                        if (i31 % 2 != 0) {
                            throw null;
                        }
                        str = null;
                    }
                } catch (Exception unused2) {
                }
                try {
                    Object[] objArr11 = new Object[1];
                    a(false, "\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001", new int[]{136, 31, 0, 0}, objArr11);
                    File file2 = new File(((String) objArr11[0]).intern());
                    if (file2.canRead()) {
                        FileReader fileReader2 = new FileReader(file2);
                        BufferedReader bufferedReader2 = new BufferedReader(fileReader2);
                        try {
                            String line2 = bufferedReader2.readLine();
                            Object[] objArr12 = new Object[1];
                            a(true, "\u0001", new int[]{167, 1, 0, 0}, objArr12);
                            zEquals = line2.equals(((String) objArr12[0]).intern());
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
                } catch (Exception unused3) {
                    zEquals = false;
                }
                if (zEquals) {
                    try {
                        Object[] objArr13 = new Object[1];
                        a(false, "\u0001\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0001", new int[]{168, 36, 0, 0}, objArr13);
                        File file3 = new File(((String) objArr13[0]).intern());
                        if (file3.canRead()) {
                            FileReader fileReader3 = new FileReader(file3);
                            BufferedReader bufferedReader3 = new BufferedReader(fileReader3);
                            try {
                                String line3 = bufferedReader3.readLine();
                                Object[] objArr14 = new Object[1];
                                a(true, "\u0001", new int[]{167, 1, 0, 0}, objArr14);
                                zEquals2 = line3.equals(((String) objArr14[0]).intern());
                                fileReader3.close();
                                bufferedReader3.close();
                            } catch (Throwable th4) {
                                fileReader3.close();
                                bufferedReader3.close();
                                throw th4;
                            }
                        } else {
                            zEquals2 = false;
                        }
                    } catch (Exception unused4) {
                    }
                    if (zEquals2 && str != null) {
                        b = (c + 121) % 128;
                        Object[] objArr15 = {new int[]{i}, new int[]{i ^ 20}, str, new int[1]};
                        int i32 = ~Process.myUid();
                        int i33 = i2 + ((((-27574076) + (((~(i32 | (-576325185))) | (~((-389141) | i32))) * (-184))) + ((((~((-75888701) | i32)) | 75499560) | (~((-651824745) | i32))) * 184)) - 251729616);
                        int i34 = i33 ^ (i33 << 13);
                        int i35 = i34 ^ (i34 >>> 17);
                        ((int[]) objArr15[3])[0] = i35 ^ (i35 << 5);
                        return objArr15;
                    }
                }
                Object[] objArr16 = {new int[]{i}, new int[]{i}, null, new int[1]};
                int iNextInt2 = new Random().nextInt(1181678446);
                int i36 = i2 + (-1710790876) + (((~((-52227491) | iNextInt2)) | (-675485955)) * (-948)) + ((~((~iNextInt2) | (-2307))) * (-948)) + 2030132172;
                int i37 = i36 ^ (i36 << 13);
                int i38 = i37 ^ (i37 >>> 17);
                ((int[]) objArr16[3])[0] = i38 ^ (i38 << 5);
                return objArr16;
            } catch (Throwable th5) {
                Throwable cause = th5.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th5;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$e(byte r6, short r7, byte r8) {
        /*
            byte[] r0 = com.assaabloy.seos.c.b.x.$$c
            int r6 = r6 * 4
            int r1 = 1 - r6
            int r8 = r8 * 3
            int r8 = 4 - r8
            int r7 = 120 - r7
            byte[] r1 = new byte[r1]
            r2 = 0
            int r6 = 0 - r6
            if (r0 != 0) goto L18
            r3 = r0
            r4 = r2
            r0 = r8
            r8 = r6
            goto L2e
        L18:
            r3 = r2
        L19:
            byte r4 = (byte) r7
            r1[r3] = r4
            if (r3 != r6) goto L24
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L24:
            r4 = r0[r8]
            int r3 = r3 + 1
            r5 = r8
            r8 = r7
            r7 = r4
            r4 = r3
            r3 = r0
            r0 = r5
        L2e:
            int r0 = r0 + 1
            int r7 = -r7
            int r7 = r7 + r8
            r8 = r0
            r0 = r3
            r3 = r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.b.x.$$e(byte, short, byte):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        e = 0;
        h = 1;
        c = new char[]{31690, 31622, 31646, 31644, 31617, 31646, 31657, 31688, 31649, 31617, 31641, 31644, 31617, 31646, 31641, 31672, 31673, 31638, 31644, 31616, 31643, 31641, 31639, 31533, 31560, 31533, 31534, 31528, 31507, 31520, 31522, 31528, 31531, 31535, 31535, 31552, 31507, 31524, 31526, 31534, 31525, 31653, 31553, 31555, 31557, 31562, 31558, 31552, 31587, 31586, 31555, 31560, 31563, 31558, 31555, 31563, 31595, 31593, 31560, 31591, 31601, 31570, 31562, 31560, 31556, 31552, 31580, 31556, 31560, 31558, 31560, 31573, 31573, 31556, 31556, 31669, 31604, 31627, 31629, 31600, 31490, 31473, 31565, 31492, 31499, 31489, 31488, 31494, 31494, 31476, 31489, 31492, 31491, 31564, 31491, 31498, 31499, 31499, 31566, 31475, 31496, 31501, 31496, 31566, 31490, 31475, 31492, 31566, 31657, 31557, 31556, 31582, 31553, 31556, 31563, 31560, 31552, 31553, 31590, 31595, 31565, 31644};
    }

    public x(KeyNumber keyNumber, boolean z, boolean z2) {
        this.a = keyNumber;
        this.d = z;
        this.b = z2;
    }

    /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
        java.util.NoSuchElementException
        	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
        	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
        	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
        	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
        	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
        */
    public static java.lang.Object[] d(android.content.Context r36, int r37, int r38, int r39) {
        /*
            Method dump skipped, instruction units count: 1424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.b.x.d(android.content.Context, int, int, int):java.lang.Object[]");
    }

    private static void f(boolean z, String str, int[] iArr, Object[] objArr) throws Throwable {
        int i;
        int i2;
        float f;
        String str2 = str;
        $11 = ($10 + 21) % 128;
        Object bytes = str2;
        if (str2 != null) {
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        com.e.b.s sVar = new com.e.b.s();
        int i3 = 0;
        int i4 = iArr[0];
        int i5 = iArr[1];
        int i10 = iArr[2];
        int i11 = iArr[3];
        char[] cArr = c;
        Class cls = Integer.TYPE;
        float f2 = 0.0f;
        if (cArr != null) {
            $11 = ($10 + 29) % 128;
            int length = cArr.length;
            char[] cArr2 = new char[length];
            int i12 = 0;
            while (i12 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr[i12])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(150973853);
                    if (objE == null) {
                        f = f2;
                        byte b2 = (byte) i3;
                        byte b3 = b2;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(1934 - (PointF.length(f2, f2) > f ? 1 : (PointF.length(f2, f2) == f ? 0 : -1)), View.MeasureSpec.getMode(i3) + 20, (char) (ViewConfiguration.getScrollBarSize() >> 8), -1365535612, false, $$e(b2, b3, b3), new Class[]{cls});
                    } else {
                        f = f2;
                    }
                    cArr2[i12] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i12++;
                    f2 = f;
                    bArr = bArr;
                    i3 = 0;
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
        float f3 = f2;
        char[] cArr3 = new char[i5];
        System.arraycopy(cArr, i4, cArr3, 0, i5);
        if (bArr2 != null) {
            char[] cArr4 = new char[i5];
            sVar.e = 0;
            char c2 = 0;
            while (true) {
                int i13 = sVar.e;
                if (i13 >= i5) {
                    break;
                }
                if (bArr2[i13] == 1) {
                    Object[] objArr3 = {Integer.valueOf(cArr3[i13]), Integer.valueOf(c2)};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-755456832);
                    if (objE2 == null) {
                        byte b4 = (byte) 0;
                        byte b5 = (byte) (b4 + 2);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 1658, 19 - View.MeasureSpec.getMode(0), (char) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), 1956421081, false, $$e(b4, b5, (byte) (b5 - 2)), new Class[]{cls, cls});
                    }
                    cArr4[i13] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                } else {
                    Object[] objArr4 = {Integer.valueOf(cArr3[i13]), Integer.valueOf(c2)};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(511204739);
                    if (objE3 == null) {
                        byte b10 = (byte) 0;
                        byte b11 = (byte) (b10 + 3);
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(((byte) KeyEvent.getModifierMetaStateMask()) + 1622, 18 - Gravity.getAbsoluteGravity(0, 0), (char) (1 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))), -1206098790, false, $$e(b10, b11, (byte) (b11 - 3)), new Class[]{cls, cls});
                    }
                    cArr4[i13] = ((Character) ((Method) objE3).invoke(null, objArr4)).charValue();
                }
                c2 = cArr4[sVar.e];
                Object[] objArr5 = {sVar, sVar};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-258857249);
                if (objE4 == null) {
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(Color.blue(0) + 421, (TypedValue.complexToFloat(0) > f3 ? 1 : (TypedValue.complexToFloat(0) == f3 ? 0 : -1)) + 55, (char) (TypedValue.complexToFloat(0) > f3 ? 1 : (TypedValue.complexToFloat(0) == f3 ? 0 : -1)), 1458970566, false, "w", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
            }
            cArr3 = cArr4;
        }
        if (i11 > 0) {
            char[] cArr5 = new char[i5];
            i = 0;
            System.arraycopy(cArr3, 0, cArr5, 0, i5);
            int i14 = i5 - i11;
            System.arraycopy(cArr5, 0, cArr3, i14, i11);
            System.arraycopy(cArr5, i11, cArr3, 0, i14);
        } else {
            i = 0;
        }
        if (z) {
            char[] cArr6 = new char[i5];
            sVar.e = i;
            $11 = ($10 + 15) % 128;
            while (true) {
                int i15 = sVar.e;
                if (i15 >= i5) {
                    break;
                }
                int i16 = $10 + 57;
                $11 = i16 % 128;
                if (i16 % 2 == 0) {
                    cArr6[i15] = cArr3[(i5 >> i15) >> 1];
                    i2 = i15 % 1;
                } else {
                    cArr6[i15] = cArr3[(i5 - i15) - 1];
                    i2 = i15 + 1;
                }
                sVar.e = i2;
            }
            cArr3 = cArr6;
        }
        if (i10 > 0) {
            sVar.e = 0;
            while (true) {
                int i17 = sVar.e;
                if (i17 >= i5) {
                    break;
                }
                cArr3[i17] = (char) (cArr3[i17] - iArr[2]);
                sVar.e = i17 + 1;
            }
        }
        objArr[0] = new String(cArr3);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void g(short r6, int r7, int r8, java.lang.Object[] r9) {
        /*
            int r6 = 100 - r6
            int r7 = r7 * 2
            int r7 = 4 - r7
            int r8 = r8 * 3
            int r0 = 1 - r8
            byte[] r1 = com.assaabloy.seos.c.b.x.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            int r8 = 0 - r8
            if (r1 != 0) goto L17
            r3 = r1
            r4 = r2
            r1 = r7
            goto L2f
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r6
            r0[r3] = r4
            if (r3 != r8) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            r9[r2] = r6
            return
        L25:
            int r3 = r3 + 1
            r4 = r1[r7]
            r5 = r7
            r7 = r6
            r6 = r4
            r4 = r3
            r3 = r1
            r1 = r5
        L2f:
            int r6 = r6 + r7
            int r7 = r1 + 1
            r1 = r3
            r3 = r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.b.x.g(short, int, int, java.lang.Object[]):void");
    }

    static void init$0() {
        $$a = new byte[]{87, 1, 126, SeosApduFactory.INS_SELECT_ADF};
        $$b = 245;
    }

    static void init$1() {
        $$c = new byte[]{70, 124, 70, 66};
        $$d = 209;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x008b  */
    @Override // com.assaabloy.seos.c.b.z
    public final com.assaabloy.seos.c.g.a a(com.assaabloy.seos.c.g gVar) throws Throwable {
        com.assaabloy.seos.c.g.a cVar;
        boolean z;
        boolean z2;
        com.assaabloy.seos.c.d.a aVarP = gVar.p();
        if (this.d) {
            com.assaabloy.seos.c.j.r<com.assaabloy.seos.c.d.g> rVarPrivacyKey = aVarP.privacyKey(this.a);
            com.assaabloy.seos.c.l lVarD = gVar.d();
            if (rVarPrivacyKey.b()) {
                z = false;
            } else {
                rVarPrivacyKey = lVarD.privacyKey(this.a);
                z = true;
                aVarP = lVarD;
            }
            cVar = new com.assaabloy.seos.c.g.g(new AlgorithmInfo(EncryptionAlgorithm.AES_128, aVarP.a() ? HashAlgorithm.CMAC_AES : HashAlgorithm.SHA_256), aVarP.oid(), aVarP.diversifier(), rVarPrivacyKey, aVarP == lVarD);
        } else {
            cVar = new com.assaabloy.seos.c.g.c();
            z = false;
        }
        if (!z) {
            z2 = ((Boolean) com.assaabloy.seos.c.g.e(new Random().nextInt(952572419), new Object[]{gVar}, -1567719302, (int) Runtime.getRuntime().maxMemory(), (int) Runtime.getRuntime().freeMemory(), 1567719302, Thread.activeCount())).booleanValue() ? false : true;
        }
        gVar.b(aVarP, z2, true);
        return cVar;
    }
}
