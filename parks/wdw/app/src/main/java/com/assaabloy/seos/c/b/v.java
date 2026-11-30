package com.assaabloy.seos.c.b;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;
import com.assaabloy.seos.access.crypto.EncryptionAlgorithm;
import com.assaabloy.seos.access.crypto.HashAlgorithm;
import com.assaabloy.seos.access.domain.AlgorithmInfo;
import com.assaabloy.seos.access.domain.KeyNumber;
import com.assaabloy.seos.access.domain.Oid;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;

/* JADX INFO: loaded from: classes13.dex */
public final class v implements z {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static long b;
    private static int d;
    private static int f;
    private final com.assaabloy.seos.c.j.r<KeyNumber> a;
    private final boolean c;
    private final List<Oid> e;

    public static final class b implements ac<v> {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$d = 0;
        private static int $10;
        private static int $11;
        private static char[] c;
        private static int d;
        private static int e;

        /* JADX WARN: Code duplicated, block: B:10:0x0021  */
        /* JADX WARN: Code duplicated, block: B:8:0x001b  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0021 -> B:11:0x0025). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0021
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$e(int r5, short r6, short r7) {
            /*
                int r5 = r5 + 117
                int r7 = r7 * 4
                int r0 = r7 + 1
                byte[] r1 = com.assaabloy.seos.c.b.v.b.$$c
                int r6 = r6 * 3
                int r6 = 4 - r6
                byte[] r0 = new byte[r0]
                r2 = 0
                if (r1 != 0) goto L15
                r4 = r5
                r5 = r7
                r3 = r2
                goto L25
            L15:
                r3 = r2
            L16:
                byte r4 = (byte) r5
                r0[r3] = r4
                if (r3 != r7) goto L21
                java.lang.String r5 = new java.lang.String
                r5.<init>(r0, r2)
                return r5
            L21:
                r4 = r1[r6]
                int r3 = r3 + 1
            L25:
                int r6 = r6 + 1
                int r5 = r5 + r4
                goto L16
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.b.v.b.$$e(int, short, short):java.lang.String");
        }

        static {
            init$1();
            $10 = 0;
            $11 = 1;
            init$0();
            d = 0;
            e = 1;
            c = new char[]{31464, 31459, 31460, 31443, 31458, 31460, 31469, 31469, 31470, 31490, 31441, 31460, 31462, 31462, 31444, 31457, 31460, 31491, 31442, 31691, 31644, 31637, 31646, 31646, 31643, 31642, 31654, 31658, 31616, 31659, 31652, 31635, 31643, 31646, 31639, 31638, 31643, 31683, 31646, 31643, 31635, 31652, 31689, 31648, 31617, 31678, 31673, 31638, 31644, 31616, 31643, 31641, 31639, 31679, 31537, 31510, 31510, 31537, 31565, 31528, 31531, 31504, 31529, 31528, 31565, 31561, 31524, 31523, 31531, 31534, 31563, 31537, 31507, 31529, 31522, 31526, 31531, 31530, 31563, 31561, 31532, 31507, 31506, 31531, 31529, 31505, 31529, 31529, 31507, 31529, 31522, 31524, 31531, 31687, 31647, 31647, 31719, 31679, 31617, 31616, 31641, 31673, 31649, 31622, 31622, 31649, 31677, 31640, 31643, 31616, 31641, 31640, 31677, 31674, 31645, 31619, 31641, 31634, 31636, 31634, 31634, 31641, 31639, 31633, 31639, 31640, 31636, 31720, 31650, 31574, 31573, 31598, 31570, 31577, 31609, 31612, 31553, 31553, 31612, 31608, 31571, 31574, 31579, 31572, 31571, 31608, 31604, 31599, 31598, 31574, 31577, 31606, 31612, 31582, 31572, 31597, 31569, 31574, 31573, 31606, 31612, 31582, 31572, 31597};
        }

        private static void a(boolean z, String str, int[] iArr, Object[] objArr) throws Throwable {
            char[] cArr;
            char[] cArr2;
            char c2;
            String str2 = str;
            Object bytes = str2;
            if (str2 != null) {
                bytes = str2.getBytes("ISO-8859-1");
            }
            byte[] bArr = (byte[]) bytes;
            com.e.b.s sVar = new com.e.b.s();
            int i = 0;
            int i2 = iArr[0];
            int i3 = iArr[1];
            int i4 = 2;
            int i5 = iArr[2];
            int i10 = iArr[3];
            char[] cArr3 = c;
            Class cls = Integer.TYPE;
            if (cArr3 != null) {
                int length = cArr3.length;
                char[] cArr4 = new char[length];
                int i11 = 0;
                while (i11 < length) {
                    $11 = ($10 + 89) % 128;
                    try {
                        Object[] objArr2 = {Integer.valueOf(cArr3[i11])};
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(150973853);
                        if (objE == null) {
                            byte b = (byte) 3;
                            byte b2 = (byte) (b - 3);
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(1933 - ((byte) KeyEvent.getModifierMetaStateMask()), 20 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i), (char) (ViewConfiguration.getWindowTouchSlop() >> 8), -1365535612, false, $$e(b, b2, b2), new Class[]{cls});
                        }
                        cArr4[i11] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                        i11++;
                        bArr = bArr;
                        i = 0;
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                }
                cArr3 = cArr4;
            }
            byte[] bArr2 = bArr;
            char[] cArr5 = new char[i3];
            System.arraycopy(cArr3, i2, cArr5, 0, i3);
            if (bArr2 != null) {
                int i12 = $11 + 57;
                $10 = i12 % 128;
                if (i12 % 2 != 0) {
                    cArr2 = new char[i3];
                    sVar.e = 0;
                    c2 = 1;
                } else {
                    cArr2 = new char[i3];
                    sVar.e = 0;
                    c2 = 0;
                }
                while (true) {
                    int i13 = sVar.e;
                    if (i13 >= i3) {
                        break;
                    }
                    int i14 = $10 + 37;
                    int i15 = i14 % 128;
                    $11 = i15;
                    if (i14 % 2 != 0 ? bArr2[i13] != 1 : bArr2[i13] != 0) {
                        Object[] objArr3 = {Integer.valueOf(cArr5[i13]), Integer.valueOf(c2)};
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(511204739);
                        if (objE2 == null) {
                            byte b3 = (byte) 0;
                            byte b4 = b3;
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1621 - Drawable.resolveOpacity(0, 0), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 18, (char) Color.blue(0), -1206098790, false, $$e(b3, b4, b4), new Class[]{cls, cls});
                        }
                        cArr2[i13] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                    } else {
                        int i16 = i15 + 79;
                        $10 = i16 % 128;
                        if (i16 % 2 != 0) {
                            char c3 = cArr5[i13];
                            Object[] objArr4 = new Object[i4];
                            objArr4[1] = Integer.valueOf(c2);
                            objArr4[0] = Integer.valueOf(c3);
                            Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-755456832);
                            if (objE3 == null) {
                                byte b5 = (byte) 1;
                                byte b10 = (byte) (b5 - 1);
                                objE3 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getKeyRepeatDelay() >> 16) + 1659, KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 19, (char) ((-1) - ((byte) KeyEvent.getModifierMetaStateMask())), 1956421081, false, $$e(b5, b10, b10), new Class[]{cls, cls});
                            }
                            cArr2[i13] = ((Character) ((Method) objE3).invoke(null, objArr4)).charValue();
                            int i17 = 58 / 0;
                        } else {
                            Object[] objArr5 = {Integer.valueOf(cArr5[i13]), Integer.valueOf(c2)};
                            Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-755456832);
                            if (objE4 == null) {
                                byte b11 = (byte) 1;
                                byte b12 = (byte) (b11 - 1);
                                objE4 = com.assaabloy.mobilekeys.api.internal.e.a(1658 - ((byte) KeyEvent.getModifierMetaStateMask()), 19 - Color.green(0), (char) Color.alpha(0), 1956421081, false, $$e(b11, b12, b12), new Class[]{cls, cls});
                            }
                            cArr2[i13] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                        }
                    }
                    c2 = cArr2[sVar.e];
                    Object[] objArr6 = {sVar, sVar};
                    Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-258857249);
                    if (objE5 == null) {
                        objE5 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getEdgeSlop() >> 16) + 421, View.resolveSizeAndState(0, 0, 0) + 55, (char) ((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) - 1), 1458970566, false, "w", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE5).invoke(null, objArr6);
                    i4 = 2;
                }
                cArr5 = cArr2;
            }
            if (i10 > 0) {
                char[] cArr6 = new char[i3];
                System.arraycopy(cArr5, 0, cArr6, 0, i3);
                int i18 = i3 - i10;
                System.arraycopy(cArr6, 0, cArr5, i18, i10);
                System.arraycopy(cArr6, i10, cArr5, 0, i18);
            }
            if (z) {
                int i19 = $10 + 35;
                $11 = i19 % 128;
                if (i19 % 2 == 0) {
                    cArr = new char[i3];
                    sVar.e = 1;
                } else {
                    cArr = new char[i3];
                    sVar.e = 0;
                }
                while (true) {
                    int i20 = sVar.e;
                    if (i20 >= i3) {
                        break;
                    }
                    int i21 = $10 + 89;
                    $11 = i21 % 128;
                    if (i21 % 2 == 0) {
                        cArr[i20] = cArr5[i3 - i20];
                        sVar.e = i20;
                    } else {
                        cArr[i20] = cArr5[(i3 - i20) - 1];
                        sVar.e = i20 + 1;
                    }
                }
                cArr5 = cArr;
            }
            if (i5 > 0) {
                sVar.e = 0;
                while (true) {
                    int i22 = sVar.e;
                    if (i22 >= i3) {
                        break;
                    }
                    $11 = ($10 + 89) % 128;
                    cArr5[i22] = (char) (cArr5[i22] - iArr[2]);
                    sVar.e = i22 + 1;
                }
            }
            objArr[0] = new String(cArr5);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0027  */
        /* JADX WARN: Code duplicated, block: B:8:0x001f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x002e). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0027
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static void f(byte r7, int r8, byte r9, java.lang.Object[] r10) {
            /*
                int r7 = r7 * 2
                int r7 = 99 - r7
                int r9 = r9 * 2
                int r9 = 1 - r9
                byte[] r0 = com.assaabloy.seos.c.b.v.b.$$a
                int r8 = r8 * 4
                int r8 = 4 - r8
                byte[] r1 = new byte[r9]
                r2 = 0
                if (r0 != 0) goto L17
                r3 = r0
                r5 = r2
                r0 = r8
                goto L2e
            L17:
                r3 = r2
            L18:
                byte r4 = (byte) r7
                int r5 = r3 + 1
                r1[r3] = r4
                if (r5 != r9) goto L27
                java.lang.String r7 = new java.lang.String
                r7.<init>(r1, r2)
                r10[r2] = r7
                return
            L27:
                r3 = r0[r8]
                r6 = r8
                r8 = r7
                r7 = r3
                r3 = r0
                r0 = r6
            L2e:
                int r7 = -r7
                int r7 = r7 + r8
                int r8 = r0 + 1
                r0 = r3
                r3 = r5
                goto L18
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.b.v.b.f(byte, int, byte, java.lang.Object[]):void");
        }

        static void init$0() {
            $$a = new byte[]{44, -21, -35, 109};
            $$b = 122;
        }

        static void init$1() {
            $$c = new byte[]{108, -28, 44, 28};
            $$d = 116;
        }

        @Override // com.assaabloy.seos.c.b.ac
        public final boolean b(com.assaabloy.seos.c.d.b bVar) {
            if (bVar.l()) {
                int i = d + 95;
                e = i % 128;
                if (i % 2 != 0 ? bVar.b() == 4 : bVar.b() == 3) {
                    if (bVar.c() == -91) {
                        return true;
                    }
                    d = (e + 119) % 128;
                    return bVar.c() == 21;
                }
            }
            return false;
        }

        @Override // com.assaabloy.seos.c.b.ac
        public final /* synthetic */ z c(com.assaabloy.seos.c.d.b bVar, byte[] bArr) {
            v vVarB;
            int i = d + 113;
            e = i % 128;
            if (i % 2 == 0) {
                vVarB = b(bVar, bArr);
                int i2 = 19 / 0;
            } else {
                vVarB = b(bVar, bArr);
            }
            int i3 = d + 11;
            e = i3 % 128;
            if (i3 % 2 != 0) {
                return vVarB;
            }
            throw null;
        }

        /* JADX WARN: Code duplicated, block: B:52:0x03df  */
        /* JADX WARN: Code duplicated, block: B:54:0x03e8 A[Catch: Exception -> 0x03e6, TRY_ENTER, TRY_LEAVE, TryCatch #9 {Exception -> 0x03e6, blocks: (B:50:0x03bc, B:54:0x03e8, B:56:0x040c, B:58:0x0414, B:59:0x041a, B:55:0x03f2), top: B:101:0x03bc, inners: #2 }] */
        /* JADX WARN: Code duplicated, block: B:63:0x0441  */
        /* JADX WARN: Code duplicated, block: B:65:0x044a A[Catch: Exception -> 0x0448, TRY_ENTER, TRY_LEAVE, TryCatch #7 {Exception -> 0x0448, blocks: (B:61:0x041d, B:65:0x044a, B:67:0x046e, B:69:0x0476, B:70:0x047c, B:66:0x0454), top: B:98:0x041d, inners: #3 }] */
        /* JADX WARN: Code duplicated, block: B:98:0x041d A[EXC_TOP_SPLITTER, SYNTHETIC] */
        public static Object[] c(int i, int i2) throws Throwable {
            Object[] objArr;
            Object[] objArr2;
            String str;
            boolean zEquals;
            boolean zEquals2;
            File file;
            FileReader fileReader;
            BufferedReader bufferedReader;
            File file2;
            FileReader fileReader2;
            BufferedReader bufferedReader2;
            e = (d + 23) % 128;
            int i3 = 37;
            char c2 = 19;
            try {
                Object[] objArr3 = new Object[1];
                a(true, null, new int[]{0, 19, 175, 1}, objArr3);
                String strIntern = ((String) objArr3[0]).intern();
                Object[] objArr4 = new Object[1];
                a(false, "\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001", new int[]{19, 18, 0, 18}, objArr4);
                String[] strArr = {strIntern, ((String) objArr4[0]).intern()};
                int i4 = 0;
                while (true) {
                    if (i4 >= 2) {
                        objArr = new Object[]{new int[]{i}, new int[]{i}, null, new int[1]};
                        int i5 = ~((~((int) Process.getStartUptimeMillis())) | 882790126);
                        int i10 = i2 + (((1984584 | i5) * (-374)) - 1533810352) + ((i5 | 880805542) * 374);
                        int i11 = (i10 << 13) ^ i10;
                        int i12 = i11 ^ (i11 >>> 17);
                        ((int[]) objArr[3])[0] = i12 ^ (i12 << 5);
                        break;
                    }
                    String str2 = strArr[i4];
                    char c3 = c2;
                    try {
                        int[] iArr = {i3, 16, 0, 0};
                        int i13 = i3;
                        try {
                            Object[] objArr5 = new Object[1];
                            a(true, "\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001", iArr, objArr5);
                            Class<?> cls = Class.forName(((String) objArr5[0]).intern());
                            if (((Boolean) cls.getMethod(str2, null).invoke(cls, null)).booleanValue()) {
                                objArr = new Object[]{new int[]{i}, new int[]{i ^ 1}, null, new int[1]};
                                int id = (int) Thread.currentThread().getId();
                                int i14 = i2 + 1985365444 + (((-715120731) | id) * 376) + (((~((~id) | 687444853)) | (-721417088)) * (-376)) + (((~(id | (-687444854))) | 40268591) * 376) + 16;
                                int i15 = (i14 << 13) ^ i14;
                                int i16 = i15 ^ (i15 >>> 17);
                                ((int[]) objArr[3])[0] = i16 ^ (i16 << 5);
                                break;
                            }
                            i4++;
                            c2 = c3;
                            i3 = i13;
                        } catch (Exception unused) {
                            objArr = new Object[]{new int[]{i}, new int[]{i ^ 2}, null, new int[]{i ^ (i << 5)}};
                            int i17 = 1165417060 + (((~((-224877060) | i)) | 224397313 | (~((-502836386) | i))) * (-880));
                            int i18 = (~((-224877060) | (~i))) | 502836385;
                            int i19 = ~(224877059 | i);
                            int i20 = i2 + i17 + ((i18 | i19) * (-880)) + (i19 * 880) + 16;
                            int i21 = (i20 << 13) ^ i20;
                            int i22 = i21 ^ (i21 >>> 17);
                        }
                    } catch (Exception unused2) {
                    }
                }
            } catch (Exception unused3) {
            }
            if (i != ((int[]) objArr[1])[0]) {
                return objArr;
            }
            try {
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1828678542);
                if (objE == null) {
                    int absoluteGravity = 1915 - Gravity.getAbsoluteGravity(0, 0);
                    int iResolveSize = 19 - View.resolveSize(0, 0);
                    char longPressTimeout = (char) ((ViewConfiguration.getLongPressTimeout() >> 16) + 51163);
                    byte b = (byte) 0;
                    byte b2 = b;
                    Object[] objArr6 = new Object[1];
                    f(b, b2, b2, objArr6);
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(absoluteGravity, iResolveSize, longPressTimeout, -895790441, false, (String) objArr6[0], new Class[0]);
                }
                long jLongValue = ((Long) ((Method) objE).invoke(null, null)).longValue();
                long j = -191382571;
                long startUptimeMillis = (int) Process.getStartUptimeMillis();
                long j2 = -1;
                long j3 = startUptimeMillis ^ j2;
                long j4 = jLongValue ^ j2;
                long j5 = (((long) 758) * j) + (((long) (-756)) * jLongValue) + (((long) (-757)) * (j | j3)) + (((long) 1514) * (((j4 | j) | startUptimeMillis) ^ j2)) + (((long) 757) * ((((j ^ j2) | j4) ^ j2) | ((j4 | j3) ^ j2) | (((j | jLongValue) | startUptimeMillis) ^ j2))) + ((long) 540581394);
                int i23 = ~i;
                int i24 = ((int) (j5 >> 32)) & ((-1214646501) + (((~(i23 | 109909919)) | (-1335705504) | (~((-101520908) | i))) * 717) + (((~(109909919 | i)) | (~((-101520908) | i23)) | (-1335705504)) * 717));
                int i25 = (int) j5;
                int iActiveCount = Thread.activeCount();
                int i26 = ~((-1116423849) | iActiveCount);
                int i27 = ~iActiveCount;
                if ((i24 | (i25 & (595013805 + ((i26 | (~(1741317037 | i27))) * (-1808)) + (((~((-1116357289) | iActiveCount)) | (~(i27 | 1741383597))) * 904) + (((~(iActiveCount | (-1741317038))) | 66560 | (~(1116423848 | i27))) * 904)))) == 1) {
                    d = (e + 123) % 128;
                    objArr2 = new Object[]{new int[]{i}, new int[]{i ^ 10}, null, new int[1]};
                    int iUptimeMillis = (int) SystemClock.uptimeMillis();
                    int i28 = i2 + (-1463747652) + (((~((-490009669) | iUptimeMillis)) | (-524285541)) * (-502)) + ((~((~iUptimeMillis) | (-286581765))) * (-502)) + (((~(iUptimeMillis | (-237703777))) | (-490009669)) * 502) + 16;
                    int i29 = (i28 << 13) ^ i28;
                    int i30 = i29 ^ (i29 >>> 17);
                    ((int[]) objArr2[3])[0] = i30 ^ (i30 << 5);
                } else {
                    objArr2 = new Object[]{new int[]{i}, new int[]{i}, null, new int[]{i ^ (i << 5)}};
                    int i31 = i2 + (-1614502911) + (((~(i | 560105923)) | 167607521) * 191) + (((~(560105923 | i23)) | 144536608) * 191);
                    int i32 = (i31 << 13) ^ i31;
                    int i33 = i32 ^ (i32 >>> 17);
                }
                if (i != ((int[]) objArr2[1])[0]) {
                    int i34 = d + 125;
                    e = i34 % 128;
                    if (i34 % 2 == 0) {
                        int i35 = 56 / 0;
                    }
                    return objArr2;
                }
                try {
                    Object[] objArr7 = new Object[1];
                    a(false, "\u0001\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001", new int[]{53, 40, 112, 0}, objArr7);
                    File file3 = new File(((String) objArr7[0]).intern());
                    try {
                        if (file3.canRead()) {
                            FileReader fileReader3 = new FileReader(file3);
                            BufferedReader bufferedReader3 = new BufferedReader(fileReader3);
                            try {
                                String line = bufferedReader3.readLine();
                                Object[] objArr8 = new Object[1];
                                a(true, "\u0000\u0000\u0001", new int[]{93, 3, 0, 1}, objArr8);
                                if (line.equals(((String) objArr8[0]).intern())) {
                                    fileReader3.close();
                                    bufferedReader3.close();
                                } else {
                                    e = (d + 37) % 128;
                                    fileReader3.close();
                                    bufferedReader3.close();
                                    str = line;
                                }
                                Object[] objArr9 = new Object[1];
                                a(false, "\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001", new int[]{96, 31, 0, 0}, objArr9);
                                file2 = new File(((String) objArr9[0]).intern());
                                if (file2.canRead()) {
                                    fileReader2 = new FileReader(file2);
                                    bufferedReader2 = new BufferedReader(fileReader2);
                                    try {
                                        String line2 = bufferedReader2.readLine();
                                        Object[] objArr10 = new Object[1];
                                        a(false, "\u0001", new int[]{SignalFilter.MAX_RSSI, 1, 0, 1}, objArr10);
                                        zEquals = line2.equals(((String) objArr10[0]).intern());
                                        fileReader2.close();
                                        bufferedReader2.close();
                                    } catch (Throwable th2) {
                                        fileReader2.close();
                                        bufferedReader2.close();
                                        throw th2;
                                    }
                                } else {
                                    e = (d + 55) % 128;
                                    zEquals = false;
                                }
                                if (zEquals) {
                                    try {
                                        Object[] objArr11 = new Object[1];
                                        a(false, "\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000", new int[]{128, 36, 59, 6}, objArr11);
                                        file = new File(((String) objArr11[0]).intern());
                                        if (file.canRead()) {
                                            fileReader = new FileReader(file);
                                            bufferedReader = new BufferedReader(fileReader);
                                            try {
                                                String line3 = bufferedReader.readLine();
                                                Object[] objArr12 = new Object[1];
                                                a(false, "\u0001", new int[]{SignalFilter.MAX_RSSI, 1, 0, 1}, objArr12);
                                                zEquals2 = line3.equals(((String) objArr12[0]).intern());
                                                fileReader.close();
                                                bufferedReader.close();
                                            } catch (Throwable th3) {
                                                fileReader.close();
                                                bufferedReader.close();
                                                throw th3;
                                            }
                                        } else {
                                            e = (d + 35) % 128;
                                            zEquals2 = false;
                                        }
                                    } catch (Exception unused4) {
                                        zEquals2 = false;
                                    }
                                    if (zEquals2 && str != null) {
                                        e = (d + 115) % 128;
                                        Object[] objArr13 = {new int[]{i}, new int[]{i ^ 20}, str, new int[1]};
                                        int i36 = (int) Runtime.getRuntime().totalMemory();
                                        int i37 = i2 + (-1373460604) + (((~(i36 | 728519764)) | 806319) * (-668)) + ((728519764 | (~(806319 | i36))) * 1336) + ((i36 | 728522239) * 668) + 16;
                                        int i38 = i37 ^ (i37 << 13);
                                        int i39 = i38 ^ (i38 >>> 17);
                                        ((int[]) objArr13[3])[0] = i39 ^ (i39 << 5);
                                        return objArr13;
                                    }
                                }
                                Object[] objArr14 = {new int[]{i}, new int[]{i}, null, new int[]{i ^ (i << 5)}};
                                int i40 = i2 + (-1390082332) + (((~(41142551 | i23)) | (-804507584) | (~(i23 | 768855996))) * 464) + (((-763365033) | i) * (-464)) + (((~(i | 768855996)) | (-804507584)) * 464);
                                int i41 = i40 ^ (i40 << 13);
                                int i42 = i41 ^ (i41 >>> 17);
                                return objArr14;
                            } catch (Throwable th4) {
                                fileReader3.close();
                                bufferedReader3.close();
                                throw th4;
                            }
                        }
                        d = (e + 99) % 128;
                        Object[] objArr15 = new Object[1];
                        a(false, "\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001", new int[]{96, 31, 0, 0}, objArr15);
                        file2 = new File(((String) objArr15[0]).intern());
                        if (file2.canRead()) {
                            e = (d + 55) % 128;
                            zEquals = false;
                        } else {
                            fileReader2 = new FileReader(file2);
                            bufferedReader2 = new BufferedReader(fileReader2);
                            String line4 = bufferedReader2.readLine();
                            Object[] objArr16 = new Object[1];
                            a(false, "\u0001", new int[]{SignalFilter.MAX_RSSI, 1, 0, 1}, objArr16);
                            zEquals = line4.equals(((String) objArr16[0]).intern());
                            fileReader2.close();
                            bufferedReader2.close();
                        }
                    } catch (Exception unused5) {
                        zEquals = false;
                    }
                } catch (Exception unused6) {
                }
                str = null;
                if (zEquals) {
                    Object[] objArr17 = new Object[1];
                    a(false, "\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000", new int[]{128, 36, 59, 6}, objArr17);
                    file = new File(((String) objArr17[0]).intern());
                    if (file.canRead()) {
                        e = (d + 35) % 128;
                        zEquals2 = false;
                    } else {
                        fileReader = new FileReader(file);
                        bufferedReader = new BufferedReader(fileReader);
                        String line5 = bufferedReader.readLine();
                        Object[] objArr18 = new Object[1];
                        a(false, "\u0001", new int[]{SignalFilter.MAX_RSSI, 1, 0, 1}, objArr18);
                        zEquals2 = line5.equals(((String) objArr18[0]).intern());
                        fileReader.close();
                        bufferedReader.close();
                    }
                    if (zEquals2) {
                        e = (d + 115) % 128;
                        Object[] objArr19 = {new int[]{i}, new int[]{i ^ 20}, str, new int[1]};
                        int i310 = (int) Runtime.getRuntime().totalMemory();
                        int i311 = i2 + (-1373460604) + (((~(i310 | 728519764)) | 806319) * (-668)) + ((728519764 | (~(806319 | i310))) * 1336) + ((i310 | 728522239) * 668) + 16;
                        int i312 = i311 ^ (i311 << 13);
                        int i313 = i312 ^ (i312 >>> 17);
                        ((int[]) objArr19[3])[0] = i313 ^ (i313 << 5);
                        return objArr19;
                    }
                }
                Object[] objArr110 = {new int[]{i}, new int[]{i}, null, new int[]{i42 ^ (i42 << 5)}};
                int i43 = i2 + (-1390082332) + (((~(41142551 | i23)) | (-804507584) | (~(i23 | 768855996))) * 464) + (((-763365033) | i) * (-464)) + (((~(i | 768855996)) | (-804507584)) * 464);
                int i44 = i43 ^ (i43 << 13);
                int i45 = i44 ^ (i44 >>> 17);
                return objArr110;
            } catch (Throwable th5) {
                Throwable cause = th5.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th5;
            }
        }

        private static v b(com.assaabloy.seos.c.d.b bVar, byte[] bArr) {
            com.assaabloy.seos.c.j.r rVarE;
            byte b = 0;
            boolean z = bVar.c() == 21;
            byte bA = bVar.a();
            if (z && bA != 0) {
                rVarE = com.assaabloy.seos.c.j.r.e();
            } else {
                try {
                    if (KeyNumber.isGlobalKeyRef(bA)) {
                        rVarE = com.assaabloy.seos.c.j.r.e();
                    } else {
                        rVarE = com.assaabloy.seos.c.j.r.a(KeyNumber.fromKeyRef(bA));
                    }
                } catch (EnumConstantNotPresentException | IllegalArgumentException unused) {
                    rVarE = com.assaabloy.seos.c.j.r.e();
                }
            }
            return new v(rVarE, com.assaabloy.seos.c.j.t.e(bArr), bVar.c() == 21, b);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(short r7, byte r8, int r9) {
        /*
            int r9 = r9 * 2
            int r9 = r9 + 4
            byte[] r0 = com.assaabloy.seos.c.b.v.$$a
            int r8 = r8 * 2
            int r8 = r8 + 1
            int r7 = r7 + 107
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L16
            r3 = r0
            r5 = r2
            r0 = r9
            r9 = r8
            goto L2b
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r7
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r8) goto L24
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L24:
            r3 = r0[r9]
            r6 = r9
            r9 = r7
            r7 = r3
            r3 = r0
            r0 = r6
        L2b:
            int r7 = -r7
            int r7 = r7 + r9
            int r9 = r0 + 1
            r0 = r3
            r3 = r5
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.b.v.$$c(short, byte, int):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        d = 0;
        f = 1;
        b = -5700277475467324178L;
    }

    /* synthetic */ v(com.assaabloy.seos.c.j.r rVar, List list, boolean z, byte b2) {
        this(rVar, list, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean e(boolean z, com.assaabloy.seos.c.d.a aVar) {
        int i = d + 87;
        f = i % 128;
        if (i % 2 != 0) {
            return z;
        }
        throw null;
    }

    private static void g(String str, int i, Object[] objArr) throws Throwable {
        char[] charArray;
        if (str != null) {
            int i2 = $10 + 69;
            $11 = i2 % 128;
            if (i2 % 2 == 0) {
                charArray = str.toCharArray();
                int i3 = 79 / 0;
            } else {
                charArray = str.toCharArray();
            }
        } else {
            charArray = str;
        }
        com.e.b.q qVar = new com.e.b.q();
        char[] cArrA = com.e.b.q.a(b ^ (-8505602535158831873L), charArray, i);
        qVar.b = 4;
        while (true) {
            int i4 = qVar.b;
            if (i4 >= cArrA.length) {
                objArr[0] = new String(cArrA, 4, cArrA.length - 4);
                return;
            }
            $11 = ($10 + 61) % 128;
            int i5 = i4 - 4;
            qVar.e = i5;
            try {
                Object[] objArr2 = {Long.valueOf(cArrA[i4] ^ cArrA[i4 % 4]), Long.valueOf(i5), Long.valueOf(b)};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-783806121);
                if (objE == null) {
                    int scrollDefaultDelay = (ViewConfiguration.getScrollDefaultDelay() >> 16) + 1982;
                    int iIndexOf = 18 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0');
                    char capsMode = (char) TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                    byte b2 = (byte) 1;
                    byte b3 = (byte) (b2 - 1);
                    String str$$c = $$c(b2, b3, b3);
                    Class cls = Long.TYPE;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(scrollDefaultDelay, iIndexOf, capsMode, 1999382606, false, str$$c, new Class[]{cls, cls, cls});
                }
                cArrA[i4] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {qVar, qVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-113631497);
                if (objE2 == null) {
                    byte b4 = (byte) 0;
                    byte b5 = b4;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(2079 - (ViewConfiguration.getEdgeSlop() >> 16), (ViewConfiguration.getTouchSlop() >> 8) + 20, (char) (56877 - ExpandableListView.getPackedPositionChild(0L)), 1600006126, false, $$c(b4, b5, b5), new Class[]{Object.class, Object.class});
                }
                ((Method) objE2).invoke(null, objArr3);
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        }
    }

    static void init$0() {
        $$a = new byte[]{70, -45, 102, 25};
        $$b = 194;
    }

    private v(com.assaabloy.seos.c.j.r<KeyNumber> rVar, List<Oid> list, boolean z) {
        this.a = rVar;
        this.e = list;
        this.c = z;
    }

    private com.assaabloy.seos.c.j.r<com.assaabloy.seos.c.d.a> b(com.assaabloy.seos.c.g gVar) {
        boolean z;
        Iterator it = com.assaabloy.seos.c.j.p.e((List) com.assaabloy.seos.c.g.e(new Random().nextInt(534482234), new Object[]{gVar}, 1061460840, (int) Runtime.getRuntime().freeMemory(), new Random().nextInt(395874858), -1061460839, (int) Runtime.getRuntime().totalMemory())).iterator();
        com.assaabloy.seos.c.d.a aVar = null;
        while (it.hasNext()) {
            int i = d + 89;
            f = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
            com.assaabloy.seos.c.d.a aVar2 = (com.assaabloy.seos.c.d.a) it.next();
            if (this.c || b(aVar2, this.a, gVar.c())) {
                boolean zD = aVar2.d(this.e);
                if (aVar == null) {
                    d = (f + 101) % 128;
                    z = true;
                } else {
                    z = false;
                }
                if (zD & z) {
                    aVar = aVar2;
                }
                d = (f + 69) % 128;
            }
        }
        return com.assaabloy.seos.c.j.r.e(aVar);
    }

    @Override // com.assaabloy.seos.c.b.z
    public final com.assaabloy.seos.c.g.a a(com.assaabloy.seos.c.g gVar) throws Throwable {
        com.assaabloy.seos.c.j.r<com.assaabloy.seos.c.d.g> rVarE;
        if (this.e.isEmpty()) {
            Object[] objArr = new Object[1];
            g("♂☃ꗱ彑閤혊\ue675斔Ἷᘋꚩ╉㼵䘙\udfbf囕曧\ue50d龳隉✧ꓱ帧휕\ue75f撅Ḱ", -TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), objArr);
            throw com.assaabloy.seos.c.j.x.a(((String) objArr[0]).intern());
        }
        com.assaabloy.seos.c.c.e eVarN = gVar.n();
        Oid.State stateOidState = gVar.p().oid().oidState();
        final boolean z = this.c || stateOidState != Oid.State.DISABLED;
        com.assaabloy.seos.c.l lVarD = gVar.d();
        com.assaabloy.seos.c.j.r<com.assaabloy.seos.c.d.a> rVarB = b(gVar);
        com.assaabloy.seos.c.d.a aVarC = rVarB.e(new com.assaabloy.seos.c.j.s() { // from class: com.assaabloy.seos.c.b.f1
            @Override // com.assaabloy.seos.c.j.s
            public final boolean test(Object obj) {
                return v.e(z, (com.assaabloy.seos.c.d.a) obj);
            }
        }).c(lVarD);
        AlgorithmInfo algorithmInfo = new AlgorithmInfo(EncryptionAlgorithm.AES_128, aVarC.a() ? HashAlgorithm.CMAC_AES : HashAlgorithm.SHA_256);
        if (this.c) {
            com.assaabloy.seos.c.j.g.b(gVar, com.assaabloy.seos.c.j.g.c.b);
            rVarE = com.assaabloy.seos.c.j.r.e();
        } else {
            com.assaabloy.seos.c.j.r<com.assaabloy.seos.c.d.g> rVarPrivacyKey = aVarC.privacyKey(this.a.c(KeyNumber.KEY_0));
            if (!rVarPrivacyKey.b()) {
                Object[] objArr2 = new Object[1];
                g("롺렸䋅㪔犁亵砞芝竹躨㢝쉶嫱\udebc먨칮\uf8c5Ȩ喙อ뤞䎀㮳侍祇莒篦轘㦛쌈묠켒履͌ﭪೋ먳䃃㣇䲊穰肗砒谌", -TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), objArr2);
                throw new IllegalStateException(((String) objArr2[0]).intern());
            }
            rVarE = rVarPrivacyKey;
        }
        if (stateOidState == Oid.State.ENABLED_ONE_USE && !this.c) {
            stateOidState = Oid.State.DISABLED;
        }
        com.assaabloy.seos.c.j.r rVarA = (com.assaabloy.seos.c.j.r) com.assaabloy.seos.c.c.e.c(128340139, new Object[]{eVarN}, (int) Process.getStartUptimeMillis(), Process.myTid(), -128340133, Thread.currentThread().getPriority(), (int) SystemClock.elapsedRealtime());
        if (!z && rVarB.b()) {
            rVarA = com.assaabloy.seos.c.j.r.a(rVarB.c().oid());
        }
        com.assaabloy.seos.c.c.e eVar = new com.assaabloy.seos.c.c.e(rVarA, (com.assaabloy.seos.c.j.r) com.assaabloy.seos.c.c.e.c(-2122087176, new Object[]{eVarN}, (int) Process.getStartUptimeMillis(), (int) Process.getStartElapsedRealtime(), 2122087179, (int) Thread.currentThread().getId(), Process.myTid()), ((Integer) com.assaabloy.seos.c.c.e.c(-1595065451, new Object[]{eVarN}, (int) Runtime.getRuntime().maxMemory(), (int) Runtime.getRuntime().totalMemory(), 1595065460, (int) Runtime.getRuntime().totalMemory(), (int) SystemClock.elapsedRealtime())).intValue(), (Map) com.assaabloy.seos.c.c.e.c(1903277903, new Object[]{eVarN}, (int) Process.getStartUptimeMillis(), (int) Process.getElapsedCpuTime(), -1903277889, (int) SystemClock.elapsedRealtime(), (int) Process.getElapsedCpuTime()));
        com.assaabloy.seos.c.c.g gVarH = gVar.h();
        gVarH.d(gVar.p(), stateOidState);
        gVarH.e(eVar);
        gVar.a(gVarH);
        gVar.b(aVarC, (((Boolean) com.assaabloy.seos.c.g.e(new Random().nextInt(952572419), new Object[]{gVar}, -1567719302, (int) Runtime.getRuntime().maxMemory(), (int) Runtime.getRuntime().freeMemory(), 1567719302, Thread.activeCount())).booleanValue() && rVarB.b()) ? false : true, this.c);
        return new com.assaabloy.seos.c.g.g(algorithmInfo, aVarC.oid(), aVarC.diversifier(), rVarE, aVarC == lVarD);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0031  */
    /* JADX WARN: Code duplicated, block: B:13:0x0037  */
    /* JADX WARN: Code duplicated, block: B:15:0x0060  */
    /* JADX WARN: Code duplicated, block: B:17:0x006a  */
    /* JADX WARN: Code duplicated, block: B:9:0x0025  */
    private static boolean b(com.assaabloy.seos.c.d.a aVar, com.assaabloy.seos.c.j.r<KeyNumber> rVar, final com.assaabloy.seos.c.n nVar) {
        int i;
        int i2 = f + 17;
        d = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 42 / 0;
            if (aVar.oid().active()) {
                i = f + 29;
                d = i % 128;
                if (i % 2 == 0) {
                    if (rVar.b()) {
                        d = (f + 59) % 128;
                        if (((Boolean) aVar.privacyKey(rVar.c()).c(new com.assaabloy.seos.c.j.n() { // from class: com.assaabloy.seos.c.b.g1
                            @Override // com.assaabloy.seos.c.j.n
                            public final Object apply(Object obj) {
                                return v.a(nVar, (com.assaabloy.seos.c.d.g) obj);
                            }
                        }).c(Boolean.FALSE)).booleanValue()) {
                            d = (f + 83) % 128;
                            return true;
                        }
                    }
                } else {
                    rVar.b();
                    throw null;
                }
            }
        } else if (aVar.oid().active()) {
            i = f + 29;
            d = i % 128;
            if (i % 2 == 0) {
                if (rVar.b()) {
                    d = (f + 59) % 128;
                    if (((Boolean) aVar.privacyKey(rVar.c()).c(new com.assaabloy.seos.c.j.n() { // from class: com.assaabloy.seos.c.b.g1
                        @Override // com.assaabloy.seos.c.j.n
                        public final Object apply(Object obj) {
                            return v.a(nVar, (com.assaabloy.seos.c.d.g) obj);
                        }
                    }).c(Boolean.FALSE)).booleanValue()) {
                        d = (f + 83) % 128;
                        return true;
                    }
                }
            } else {
                rVar.b();
                throw null;
            }
        }
        d = (f + 15) % 128;
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean a(com.assaabloy.seos.c.n nVar, com.assaabloy.seos.c.d.g gVar) {
        int i = d + 99;
        f = i % 128;
        if (i % 2 == 0) {
            ((Boolean) com.assaabloy.seos.c.j.b.c(new Object[]{nVar, gVar}, 137907108, (int) Runtime.getRuntime().freeMemory(), (int) Process.getStartUptimeMillis(), new Random().nextInt(1230606529), -137907104, (int) SystemClock.uptimeMillis())).booleanValue();
            throw null;
        }
        Boolean bool = (Boolean) com.assaabloy.seos.c.j.b.c(new Object[]{nVar, gVar}, 137907108, (int) Runtime.getRuntime().freeMemory(), (int) Process.getStartUptimeMillis(), new Random().nextInt(1230606529), -137907104, (int) SystemClock.uptimeMillis());
        bool.booleanValue();
        d = (f + 57) % 128;
        return bool;
    }
}
