package com.assaabloy.mobilekeys.api.internal.q;

import android.content.SharedPreferences;
import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes13.dex */
public interface r extends SharedPreferences {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class e {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static char[] a;
        private static final /* synthetic */ e[] b;
        private static int c;
        public static final e d;
        public static final e e;
        private static int f;
        private static int g;
        private static int i;

        /* JADX WARN: Code duplicated, block: B:10:0x0024  */
        /* JADX WARN: Code duplicated, block: B:8:0x001e  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0030). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(byte r6, int r7, int r8) {
            /*
                int r6 = 120 - r6
                int r7 = r7 * 4
                int r7 = 3 - r7
                byte[] r0 = com.assaabloy.mobilekeys.api.internal.q.r.e.$$a
                int r8 = r8 * 2
                int r1 = 1 - r8
                byte[] r1 = new byte[r1]
                r2 = 0
                int r8 = 0 - r8
                if (r0 != 0) goto L18
                r3 = r0
                r4 = r2
                r0 = r7
                r7 = r8
                goto L30
            L18:
                r3 = r2
            L19:
                byte r4 = (byte) r6
                r1[r3] = r4
                if (r3 != r8) goto L24
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L24:
                int r3 = r3 + 1
                int r7 = r7 + 1
                r4 = r0[r7]
                r5 = r7
                r7 = r6
                r6 = r4
                r4 = r3
                r3 = r0
                r0 = r5
            L30:
                int r6 = -r6
                int r6 = r6 + r7
                r7 = r0
                r0 = r3
                r3 = r4
                goto L19
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.q.r.e.$$c(byte, int, int):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            i = 0;
            f = 1;
            c = 0;
            g = 1;
            e();
            Object[] objArr = new Object[1];
            h(false, "\u0000\u0001\u0001\u0001", new int[]{0, 4, 44, 0}, objArr);
            d = new e(((String) objArr[0]).intern(), 0);
            Object[] objArr2 = new Object[1];
            h(true, "\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0000", new int[]{4, 9, 0, 0}, objArr2);
            e = new e(((String) objArr2[0]).intern(), 1);
            b = c();
            int i2 = f + 17;
            i = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
        }

        private e(String str, int i2) {
            super(str, i2);
        }

        private static /* synthetic */ e[] c() {
            int i2 = (c + 113) % 128;
            g = i2;
            e[] eVarArr = {d, e};
            c = (i2 + 11) % 128;
            return eVarArr;
        }

        static void e() {
            a = new char[]{31693, 31626, 31626, 31621, 31698, 31675, 31648, 31649, 31651, 31657, 31660, 31679, 31672};
        }

        private static void h(boolean z, String str, int[] iArr, Object[] objArr) throws Throwable {
            byte[] bArr;
            int i2;
            char[] cArr;
            int length;
            char[] cArr2;
            int i3;
            String str2 = str;
            int i4 = 2;
            Object bytes = str2;
            if (str2 != null) {
                int i5 = $11 + 89;
                $10 = i5 % 128;
                if (i5 % 2 != 0) {
                    str2.getBytes("ISO-8859-1");
                    throw null;
                }
                bytes = str2.getBytes("ISO-8859-1");
            }
            byte[] bArr2 = (byte[]) bytes;
            com.e.b.s sVar = new com.e.b.s();
            int i10 = iArr[0];
            int i11 = iArr[1];
            int i12 = iArr[2];
            int i13 = iArr[3];
            char[] cArr3 = a;
            Class cls = Integer.TYPE;
            if (cArr3 != null) {
                int i14 = $11 + 91;
                $10 = i14 % 128;
                if (i14 % 2 != 0) {
                    length = cArr3.length;
                    cArr2 = new char[length];
                    i3 = 1;
                } else {
                    length = cArr3.length;
                    cArr2 = new char[length];
                    i3 = 0;
                }
                while (i3 < length) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(cArr3[i3])};
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(150973853);
                        if (objE == null) {
                            byte b2 = (byte) 0;
                            byte b3 = b2;
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(1934 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), 20 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), -1365535612, false, $$c(b2, b3, b3), new Class[]{cls});
                        }
                        cArr2[i3] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                        i3++;
                        bArr2 = bArr2;
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                }
                bArr = bArr2;
                $10 = ($11 + 67) % 128;
                cArr3 = cArr2;
            } else {
                bArr = bArr2;
                i4 = 2;
            }
            char[] cArr4 = new char[i11];
            System.arraycopy(cArr3, i10, cArr4, 0, i11);
            if (bArr != null) {
                char[] cArr5 = new char[i11];
                sVar.e = 0;
                char c2 = 0;
                while (true) {
                    int i15 = sVar.e;
                    if (i15 >= i11) {
                        cArr4 = cArr5;
                        break;
                    }
                    if (bArr[i15] == 1) {
                        int i16 = $11 + 51;
                        $10 = i16 % 128;
                        if (i16 % 2 != 0) {
                            char c3 = cArr4[i15];
                            Object[] objArr3 = new Object[i4];
                            objArr3[1] = Integer.valueOf(c2);
                            objArr3[0] = Integer.valueOf(c3);
                            Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-755456832);
                            if (objE2 == null) {
                                int i17 = (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 1658;
                                int iAxisFromString = MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 20;
                                char c4 = (char) (1 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)));
                                byte b4 = (byte) ($$b & 15);
                                byte b5 = (byte) (b4 - 2);
                                objE2 = com.assaabloy.mobilekeys.api.internal.e.a(i17, iAxisFromString, c4, 1956421081, false, $$c(b4, b5, b5), new Class[]{cls, cls});
                            }
                            cArr5[i15] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                            throw null;
                        }
                        Object[] objArr4 = {Integer.valueOf(cArr4[i15]), Integer.valueOf(c2)};
                        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-755456832);
                        if (objE3 == null) {
                            int mode = View.MeasureSpec.getMode(0) + 1659;
                            int i18 = 19 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                            char cIndexOf = (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 1);
                            byte b10 = (byte) ($$b & 15);
                            byte b11 = (byte) (b10 - 2);
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(mode, i18, cIndexOf, 1956421081, false, $$c(b10, b11, b11), new Class[]{cls, cls});
                        }
                        cArr5[i15] = ((Character) ((Method) objE3).invoke(null, objArr4)).charValue();
                    } else {
                        Object[] objArr5 = {Integer.valueOf(cArr4[i15]), Integer.valueOf(c2)};
                        Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(511204739);
                        if (objE4 == null) {
                            byte b12 = (byte) 3;
                            byte b13 = (byte) (b12 - 3);
                            objE4 = com.assaabloy.mobilekeys.api.internal.e.a(View.resolveSize(0, 0) + 1621, TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 18, (char) Color.alpha(0), -1206098790, false, $$c(b12, b13, b13), new Class[]{cls, cls});
                        }
                        cArr5[i15] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                    }
                    c2 = cArr5[sVar.e];
                    Object[] objArr6 = {sVar, sVar};
                    Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-258857249);
                    if (objE5 == null) {
                        objE5 = com.assaabloy.mobilekeys.api.internal.e.a(421 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 54, (char) TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), 1458970566, false, "w", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE5).invoke(null, objArr6);
                    i4 = 2;
                }
            }
            if (i13 > 0) {
                int i19 = $10 + 19;
                $11 = i19 % 128;
                if (i19 % 2 == 0) {
                    char[] cArr6 = new char[i11];
                    System.arraycopy(cArr4, 0, cArr6, 1, i11);
                    System.arraycopy(cArr6, 0, cArr4, i11 * i13, i13);
                    System.arraycopy(cArr6, i13, cArr4, 1, i11 - i13);
                } else {
                    char[] cArr7 = new char[i11];
                    System.arraycopy(cArr4, 0, cArr7, 0, i11);
                    int i20 = i11 - i13;
                    System.arraycopy(cArr7, 0, cArr4, i20, i13);
                    System.arraycopy(cArr7, i13, cArr4, 0, i20);
                }
            }
            if (z) {
                int i21 = $11 + 71;
                $10 = i21 % 128;
                if (i21 % 2 != 0) {
                    cArr = new char[i11];
                    i2 = 0;
                } else {
                    i2 = 0;
                    cArr = new char[i11];
                }
                sVar.e = i2;
                while (true) {
                    int i22 = sVar.e;
                    if (i22 >= i11) {
                        break;
                    }
                    cArr[i22] = cArr4[(i11 - i22) - 1];
                    sVar.e = i22 + 1;
                }
                cArr4 = cArr;
            }
            if (i12 > 0) {
                sVar.e = 0;
                while (true) {
                    int i23 = sVar.e;
                    if (i23 >= i11) {
                        break;
                    }
                    cArr4[i23] = (char) (cArr4[i23] - iArr[2]);
                    sVar.e = i23 + 1;
                }
            }
            objArr[0] = new String(cArr4);
        }

        static void init$0() {
            $$a = new byte[]{99, 85, 114, 58};
            $$b = 226;
        }

        public static e valueOf(String str) {
            int i2 = c + 97;
            g = i2 % 128;
            if (i2 % 2 == 0) {
                Enum.valueOf(e.class, str);
                throw null;
            }
            e eVar = (e) Enum.valueOf(e.class, str);
            g = (c + 43) % 128;
            return eVar;
        }

        public static e[] values() {
            e[] eVarArr;
            int i2 = c + 85;
            g = i2 % 128;
            if (i2 % 2 == 0) {
                eVarArr = (e[]) b.clone();
                int i3 = 12 / 0;
            } else {
                eVarArr = (e[]) b.clone();
            }
            int i4 = g + 5;
            c = i4 % 128;
            if (i4 % 2 == 0) {
                return eVarArr;
            }
            throw null;
        }
    }
}
