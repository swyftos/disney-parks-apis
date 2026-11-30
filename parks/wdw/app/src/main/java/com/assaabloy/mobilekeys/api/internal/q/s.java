package com.assaabloy.mobilekeys.api.internal.q;

import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes13.dex */
interface s {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class c {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static final c[] a;
        private static final /* synthetic */ c[] b;
        private static c c;
        public static final c d;
        private static c e;
        private static int f;
        private static int g;
        private static int[] h;
        private static int i;
        private static int j;

        /* JADX WARN: Code duplicated, block: B:10:0x0023  */
        /* JADX WARN: Code duplicated, block: B:8:0x001d  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0027). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(byte r5, int r6, int r7) {
            /*
                int r5 = r5 * 3
                int r5 = 4 - r5
                int r6 = r6 * 3
                int r0 = 1 - r6
                int r7 = 68 - r7
                byte[] r1 = com.assaabloy.mobilekeys.api.internal.q.s.c.$$a
                byte[] r0 = new byte[r0]
                r2 = 0
                int r6 = 0 - r6
                if (r1 != 0) goto L17
                r4 = r7
                r3 = r2
                r7 = r6
                goto L27
            L17:
                r3 = r2
            L18:
                byte r4 = (byte) r7
                r0[r3] = r4
                if (r3 != r6) goto L23
                java.lang.String r5 = new java.lang.String
                r5.<init>(r0, r2)
                return r5
            L23:
                int r3 = r3 + 1
                r4 = r1[r5]
            L27:
                int r7 = r7 + r4
                int r5 = r5 + 1
                goto L18
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.q.s.c.$$c(byte, int, int):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            j = 0;
            f = 1;
            i = 0;
            g = 1;
            a();
            Object[] objArr = new Object[1];
            k(new int[]{1654026524, 2100416477, -1551078406, -66511710, 1881069835, 1409301188, 130816100, -1424457262}, (ViewConfiguration.getTapTimeout() >> 16) + 14, objArr);
            d = new c(((String) objArr[0]).intern(), 0);
            Object[] objArr2 = new Object[1];
            k(new int[]{1654026524, 2100416477, -1551078406, -66511710, 1881069835, 1409301188, 346705262, -1127630986}, 13 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), objArr2);
            e = new c(((String) objArr2[0]).intern(), 1);
            Object[] objArr3 = new Object[1];
            k(new int[]{1654026524, 2100416477, -1551078406, -66511710, 1881069835, 1409301188, -1609069672, 211453910}, View.MeasureSpec.getSize(0) + 14, objArr3);
            c = new c(((String) objArr3[0]).intern(), 2);
            b = b();
            a = values();
            int i2 = j + 125;
            f = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
        }

        private c(String str, int i2) {
            super(str, i2);
        }

        static void a() {
            h = new int[]{-284100349, 39794957, 1301031615, -254669277, -270545318, 1794261141, -1028852992, 191980802, 935494434, -154254507, -76084271, 911022000, -209660307, 1460545602, -204632620, -636818619, 1609891455, 823302039};
        }

        private static /* synthetic */ c[] b() {
            c[] cVarArr;
            int i2 = g + 83;
            int i3 = i2 % 128;
            i = i3;
            if (i2 % 2 != 0) {
                cVarArr = new c[2];
                cVarArr[0] = d;
                cVarArr[0] = e;
                cVarArr[4] = c;
            } else {
                cVarArr = new c[]{d, e, c};
            }
            g = (i3 + 55) % 128;
            return cVarArr;
        }

        static void init$0() {
            $$a = new byte[]{46, 8, 38, 105};
            $$b = 253;
        }

        private static void k(int[] iArr, int i2, Object[] objArr) throws Throwable {
            int i3;
            long j2;
            int length;
            int[] iArr2;
            int length2;
            int[] iArr3;
            String str = ResidentOffersDataFactory.EMPTY_STRING;
            com.e.b.n nVar = new com.e.b.n();
            char[] cArr = new char[4];
            int i4 = 2;
            char[] cArr2 = new char[iArr.length * 2];
            int[] iArr4 = h;
            Class cls = Integer.TYPE;
            int i5 = 16;
            int i10 = 0;
            if (iArr4 != null) {
                int i11 = $11 + 15;
                i3 = 451735595;
                $10 = i11 % 128;
                if (i11 % 2 != 0) {
                    length2 = iArr4.length;
                    iArr3 = new int[length2];
                } else {
                    length2 = iArr4.length;
                    iArr3 = new int[length2];
                }
                int i12 = 0;
                j2 = 0;
                while (i12 < length2) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(iArr4[i12])};
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(451735595);
                        if (objE == null) {
                            byte b2 = (byte) i10;
                            byte b3 = b2;
                            objE = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getDoubleTapTimeout() >> 16) + 2217, (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 19, (char) ((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) - 1), -1131886286, false, $$c(b2, b3, b3), new Class[]{cls});
                        }
                        iArr3[i12] = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                        i12++;
                        i4 = i4;
                        i5 = i5;
                        i10 = 0;
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                }
                iArr4 = iArr3;
            } else {
                i3 = 451735595;
                j2 = 0;
            }
            int i13 = i4;
            int i14 = i5;
            int length3 = iArr4.length;
            int[] iArr5 = new int[length3];
            int[] iArr6 = h;
            if (iArr6 != null) {
                int i15 = $11 + 95;
                $10 = i15 % 128;
                if (i15 % 2 != 0) {
                    length = iArr6.length;
                    iArr2 = new int[length];
                } else {
                    length = iArr6.length;
                    iArr2 = new int[length];
                }
                int i16 = 0;
                while (i16 < length) {
                    Object[] objArr3 = {Integer.valueOf(iArr6[i16])};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i3);
                    if (objE2 == null) {
                        int pressedStateDuration = 2217 - (ViewConfiguration.getPressedStateDuration() >> 16);
                        int offsetBefore = TextUtils.getOffsetBefore(str, 0) + 20;
                        char cKeyCodeFromString = (char) KeyEvent.keyCodeFromString(str);
                        byte b4 = (byte) 0;
                        byte b5 = b4;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(pressedStateDuration, offsetBefore, cKeyCodeFromString, -1131886286, false, $$c(b4, b5, b5), new Class[]{cls});
                    }
                    iArr2[i16] = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                    i16++;
                    str = str;
                    cArr = cArr;
                }
                iArr6 = iArr2;
            }
            char[] cArr3 = cArr;
            char c2 = 0;
            System.arraycopy(iArr6, 0, iArr5, 0, length3);
            nVar.d = 0;
            while (true) {
                int i17 = nVar.d;
                if (i17 >= iArr.length) {
                    objArr[0] = new String(cArr2, 0, i2);
                    return;
                }
                int i18 = iArr[i17];
                char c3 = (char) (i18 >> 16);
                cArr3[c2] = c3;
                char c4 = (char) i18;
                cArr3[1] = c4;
                char c5 = (char) (iArr[i17 + 1] >> 16);
                cArr3[i13] = c5;
                char c10 = (char) iArr[i17 + 1];
                cArr3[3] = c10;
                nVar.e = (c3 << 16) + c4;
                nVar.b = (c5 << 16) + c10;
                com.e.b.n.a(iArr5);
                int i19 = 0;
                while (i19 < i14) {
                    $10 = ($11 + 47) % 128;
                    int i20 = nVar.e ^ iArr5[i19];
                    nVar.e = i20;
                    int iD = com.e.b.n.d(i20);
                    Object[] objArr4 = new Object[4];
                    objArr4[3] = nVar;
                    objArr4[i13] = nVar;
                    objArr4[1] = Integer.valueOf(iD);
                    objArr4[0] = nVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(92779548);
                    if (objE3 == null) {
                        byte b10 = (byte) 0;
                        byte b11 = b10;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1199 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (SystemClock.uptimeMillis() > j2 ? 1 : (SystemClock.uptimeMillis() == j2 ? 0 : -1)) + 17, (char) View.combineMeasuredStates(0, 0), -1545368315, false, $$c(b10, b11, (byte) (b11 + 2)), new Class[]{Object.class, cls, Object.class, Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                    nVar.e = nVar.b;
                    nVar.b = iIntValue;
                    i19++;
                    $10 = ($11 + 123) % 128;
                    i14 = 16;
                }
                int i21 = nVar.e;
                int i22 = nVar.b;
                nVar.e = i22;
                nVar.b = i21;
                i14 = 16;
                int i23 = i21 ^ iArr5[16];
                nVar.b = i23;
                int i24 = iArr5[17] ^ i22;
                nVar.e = i24;
                cArr3[0] = (char) (i24 >>> 16);
                cArr3[1] = (char) i24;
                cArr3[i13] = (char) (i23 >>> 16);
                cArr3[3] = (char) i23;
                com.e.b.n.a(iArr5);
                int i25 = nVar.d;
                cArr2[i25 * 2] = cArr3[0];
                cArr2[(i25 * 2) + 1] = cArr3[1];
                cArr2[(i25 * 2) + 2] = cArr3[i13];
                cArr2[(i25 * 2) + 3] = cArr3[3];
                int i26 = i13;
                Object[] objArr5 = new Object[i26];
                objArr5[1] = nVar;
                objArr5[0] = nVar;
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1813404730);
                if (objE4 == null) {
                    byte b12 = (byte) 0;
                    byte b13 = b12;
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 1198, 19 - (SystemClock.elapsedRealtime() > j2 ? 1 : (SystemClock.elapsedRealtime() == j2 ? 0 : -1)), (char) ((Process.getThreadPriority(0) + 20) >> 6), -898472669, false, $$c(b12, b13, (byte) (b13 + 1)), new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
                i13 = i26;
                c2 = 0;
            }
        }

        public static c valueOf(String str) {
            g = (i + 1) % 128;
            c cVar = (c) Enum.valueOf(c.class, str);
            int i2 = g + 43;
            i = i2 % 128;
            if (i2 % 2 == 0) {
                return cVar;
            }
            throw null;
        }

        public static c[] values() {
            i = (g + 5) % 128;
            c[] cVarArr = (c[]) b.clone();
            i = (g + 73) % 128;
            return cVarArr;
        }

        final c e() {
            i = (g + 93) % 128;
            c[] cVarArr = a;
            c cVar = cVarArr[(ordinal() + 1) % cVarArr.length];
            int i2 = g + 99;
            i = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 52 / 0;
            }
            return cVar;
        }

        static c b(String str, c cVar) {
            c[] cVarArr;
            int length;
            int i2 = i + 51;
            g = i2 % 128;
            if (i2 % 2 == 0) {
                cVarArr = a;
                length = cVarArr.length;
            } else {
                cVarArr = a;
                length = cVarArr.length;
            }
            for (int i3 = 0; i3 < length; i3++) {
                c cVar2 = cVarArr[i3];
                if (cVar2.toString().equalsIgnoreCase(str)) {
                    g = (i + 17) % 128;
                    return cVar2;
                }
            }
            return cVar;
        }
    }

    String b(String str) throws ApiException;

    void c() throws ApiException;

    e d(byte[] bArr, String str) throws ApiException;

    byte[] d(e eVar) throws ApiException;
}
