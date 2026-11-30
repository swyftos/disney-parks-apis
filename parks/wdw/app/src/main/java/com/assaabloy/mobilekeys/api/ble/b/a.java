package com.assaabloy.mobilekeys.api.ble.b;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.internal.statistics.ai;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class a extends ai {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static char b;
    private static char d;
    private static char f;
    private static int g;
    private static int h;
    private static int i;
    private static char j;
    private static int l;

    @NotNull
    private final String a;
    private final long c;

    @NotNull
    private final String e;

    public static final class b {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static int[] a;
        private static int b;
        private static boolean c;
        private static char[] d;
        private static boolean e;

        /* JADX WARN: Code duplicated, block: B:10:0x0025  */
        /* JADX WARN: Code duplicated, block: B:8:0x001f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002f). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(short r6, byte r7, byte r8) {
            /*
                int r7 = 103 - r7
                int r6 = r6 * 3
                int r0 = 1 - r6
                int r8 = r8 * 4
                int r8 = 3 - r8
                byte[] r1 = com.assaabloy.mobilekeys.api.ble.b.a.b.$$a
                byte[] r0 = new byte[r0]
                r2 = 0
                int r6 = 0 - r6
                if (r1 != 0) goto L17
                r3 = r1
                r4 = r2
                r1 = r8
                goto L2f
            L17:
                r3 = r2
            L18:
                byte r4 = (byte) r7
                r0[r3] = r4
                int r8 = r8 + 1
                if (r3 != r6) goto L25
                java.lang.String r6 = new java.lang.String
                r6.<init>(r0, r2)
                return r6
            L25:
                int r3 = r3 + 1
                r4 = r1[r8]
                r5 = r8
                r8 = r7
                r7 = r4
                r4 = r3
                r3 = r1
                r1 = r5
            L2f:
                int r7 = -r7
                int r7 = r7 + r8
                r8 = r1
                r1 = r3
                r3 = r4
                goto L18
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.a.b.$$c(short, byte, byte):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            d = new char[]{10456, 10449, 10436, 10442, 10396, 10439, 10453, 10455, 10437, 10432, 10457, 10438, 10441, 10458, 10373, 10370, 10474, 10466, 10460, 10434, 10462, 10459, 10463, 10493, 10492, 10461, 10489, 10452, 10435, 10377, 10487, 10484, 10480, 10481, 10471, 10448};
            b = 359803058;
            e = true;
            c = true;
            a = new int[]{-848451, 155372176, 1009400512, -1891917381, 1621336989, 803767506, 308867733, 1815921068, 1595280622, 446618142, -1429655529, -1426105379, 1113642282, 1794222695, -2008870917, -1394026508, -299018398, 1774806886};
        }

        private b() {
        }

        /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
            java.util.NoSuchElementException
            	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
            	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
            	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
            	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
            	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
            */
        public static java.lang.Object[] d(android.content.Context r20, int r21, int r22) {
            /*
                Method dump skipped, instruction units count: 1394
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.a.b.d(android.content.Context, int, int):java.lang.Object[]");
        }

        /* JADX WARN: Code duplicated, block: B:8:0x0019  */
        private static void f(int[] iArr, int i, String str, String str2, Object[] objArr) throws Throwable {
            char[] charArray;
            String str3 = str2;
            int i2 = $10 + 3;
            int i3 = i2 % 128;
            $11 = i3;
            Object bytes = str3;
            if (i2 % 2 == 0) {
                int i4 = 57 / 0;
                if (str3 != null) {
                    bytes = str3;
                    $10 = (i3 + 77) % 128;
                    bytes = str3.getBytes("ISO-8859-1");
                }
            } else if (str3 != null) {
                bytes = str3;
                $10 = (i3 + 77) % 128;
                bytes = str3.getBytes("ISO-8859-1");
            }
            bytes = str3;
            byte[] bArr = (byte[]) bytes;
            if (str != null) {
                $10 = ($11 + 121) % 128;
                charArray = str.toCharArray();
            } else {
                charArray = str;
            }
            char[] cArr = charArray;
            com.e.b.i iVar = new com.e.b.i();
            char[] cArr2 = d;
            Class cls = Integer.TYPE;
            long j = 0;
            if (cArr2 != null) {
                int length = cArr2.length;
                char[] cArr3 = new char[length];
                int i5 = 0;
                while (i5 < length) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(cArr2[i5])};
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1324525669);
                        if (objE == null) {
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(Color.argb(0, 0, 0, 0) + 282, 46 - (ViewConfiguration.getJumpTapTimeout() >> 16), (char) ((ViewConfiguration.getZoomControlsTimeout() > j ? 1 : (ViewConfiguration.getZoomControlsTimeout() == j ? 0 : -1)) - 1), 392785538, false, "i", new Class[]{cls});
                        }
                        cArr3[i5] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                        i5++;
                        $11 = ($10 + 91) % 128;
                        j = j;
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
            long j2 = j;
            Object[] objArr3 = {Integer.valueOf(b)};
            Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1931699853);
            if (objE2 == null) {
                byte b2 = (byte) 0;
                byte b3 = b2;
                objE2 = com.assaabloy.mobilekeys.api.internal.e.a(Color.red(0) + 1678, KeyEvent.normalizeMetaState(0) + 20, (char) ((Process.myPid() >> 22) + 8384), 716742762, false, $$c(b2, b3, b3), new Class[]{cls});
            }
            int iIntValue = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
            int i10 = 451187971;
            if (c) {
                int length2 = bArr.length;
                iVar.d = length2;
                char[] cArr4 = new char[length2];
                iVar.a = 0;
                while (true) {
                    int i11 = iVar.a;
                    int i12 = iVar.d;
                    if (i11 >= i12) {
                        objArr[0] = new String(cArr4);
                        return;
                    }
                    cArr4[i11] = (char) (cArr2[bArr[(i12 - 1) - i11] + i] - iIntValue);
                    Object[] objArr4 = {iVar, iVar};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                    if (objE3 == null) {
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 236, TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 46, (char) (41136 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0')), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                }
            } else if (e) {
                int length3 = cArr.length;
                iVar.d = length3;
                char[] cArr5 = new char[length3];
                iVar.a = 0;
                while (true) {
                    int i13 = iVar.a;
                    int i14 = iVar.d;
                    if (i13 >= i14) {
                        objArr[0] = new String(cArr5);
                        return;
                    }
                    int i15 = $10 + 15;
                    int i16 = i10;
                    $11 = i15 % 128;
                    if (i15 % 2 == 0) {
                        cArr5[i13] = (char) (cArr2[cArr[(i14 >> 1) + i13] + i] / iIntValue);
                        Object[] objArr5 = {iVar, iVar};
                        Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(i16);
                        if (objE4 == null) {
                            objE4 = com.assaabloy.mobilekeys.api.internal.e.a(237 - (SystemClock.elapsedRealtime() > j2 ? 1 : (SystemClock.elapsedRealtime() == j2 ? 0 : -1)), TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 47, (char) (41137 - (ViewConfiguration.getTapTimeout() >> 16)), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                        }
                        ((Method) objE4).invoke(null, objArr5);
                    } else {
                        cArr5[i13] = (char) (cArr2[cArr[(i14 - 1) - i13] - i] - iIntValue);
                        Object[] objArr6 = {iVar, iVar};
                        Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(i16);
                        if (objE5 == null) {
                            objE5 = com.assaabloy.mobilekeys.api.internal.e.a(Drawable.resolveOpacity(0, 0) + 236, View.MeasureSpec.getSize(0) + 46, (char) (41136 - ImageFormat.getBitsPerPixel(0)), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                        }
                        ((Method) objE5).invoke(null, objArr6);
                    }
                    i10 = i16;
                }
            } else {
                int length4 = iArr.length;
                iVar.d = length4;
                char[] cArr6 = new char[length4];
                iVar.a = 0;
                while (true) {
                    int i17 = iVar.a;
                    int i18 = iVar.d;
                    if (i17 >= i18) {
                        objArr[0] = new String(cArr6);
                        return;
                    } else {
                        cArr6[i17] = (char) (cArr2[iArr[(i18 - 1) - i17] - i] - iIntValue);
                        iVar.a = i17 + 1;
                    }
                }
            }
        }

        private static void g(int[] iArr, int i, Object[] objArr) throws Throwable {
            long j;
            int i2;
            com.e.b.n nVar = new com.e.b.n();
            char[] cArr = new char[4];
            int i3 = 2;
            char[] cArr2 = new char[iArr.length * 2];
            int[] iArr2 = a;
            Class cls = Integer.TYPE;
            char c2 = 3;
            int i4 = 16;
            int i5 = 0;
            if (iArr2 != null) {
                j = 0;
                int length = iArr2.length;
                int[] iArr3 = new int[length];
                i2 = 451735595;
                $11 = ($10 + 3) % 128;
                int i10 = 0;
                while (i10 < length) {
                    char c3 = c2;
                    int i11 = $10 + 77;
                    int i12 = i3;
                    $11 = i11 % 128;
                    if (i11 % 2 == 0) {
                        try {
                            Object[] objArr2 = {Integer.valueOf(iArr2[i10])};
                            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(451735595);
                            if (objE == null) {
                                byte b2 = (byte) i5;
                                objE = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getTouchSlop() >> 8) + 2217, View.MeasureSpec.getMode(i5) + 20, (char) (ViewConfiguration.getEdgeSlop() >> 16), -1131886286, false, $$c(b2, (byte) (b2 | 35), b2), new Class[]{cls});
                            }
                            iArr3[i10] = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                        } catch (Throwable th2) {
                            Throwable cause = th2.getCause();
                            if (cause == null) {
                                throw th2;
                            }
                            throw cause;
                        }
                    } else {
                        i4 = i4;
                        Object[] objArr3 = {Integer.valueOf(iArr2[i10])};
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(451735595);
                        if (objE2 == null) {
                            byte b3 = (byte) 0;
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(2217 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0), Color.rgb(0, 0, 0) + 16777236, (char) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), -1131886286, false, $$c(b3, (byte) (b3 | 35), b3), new Class[]{cls});
                        }
                        iArr3[i10] = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                        i10++;
                    }
                    i3 = i12;
                    c2 = c3;
                    i4 = i4;
                    i5 = 0;
                }
                iArr2 = iArr3;
            } else {
                j = 0;
                i2 = 451735595;
            }
            int i13 = i3;
            char c4 = c2;
            int i14 = i4;
            int length2 = iArr2.length;
            int[] iArr4 = new int[length2];
            int[] iArr5 = a;
            if (iArr5 != null) {
                int length3 = iArr5.length;
                int[] iArr6 = new int[length3];
                int i15 = 0;
                while (i15 < length3) {
                    Object[] objArr4 = {Integer.valueOf(iArr5[i15])};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(i2);
                    if (objE3 == null) {
                        byte b4 = (byte) 0;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(2217 - Color.red(0), Color.alpha(0) + 20, (char) (ViewConfiguration.getJumpTapTimeout() >> 16), -1131886286, false, $$c(b4, (byte) (b4 | 35), b4), new Class[]{cls});
                    }
                    iArr6[i15] = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                    i15++;
                    cArr = cArr;
                }
                iArr5 = iArr6;
            }
            char[] cArr3 = cArr;
            char c5 = 0;
            System.arraycopy(iArr5, 0, iArr4, 0, length2);
            nVar.d = 0;
            while (true) {
                int i16 = nVar.d;
                if (i16 >= iArr.length) {
                    objArr[0] = new String(cArr2, 0, i);
                    return;
                }
                int i17 = iArr[i16];
                char c10 = (char) (i17 >> 16);
                cArr3[c5] = c10;
                char c11 = (char) i17;
                cArr3[1] = c11;
                char c12 = (char) (iArr[i16 + 1] >> 16);
                cArr3[i13] = c12;
                char c13 = (char) iArr[i16 + 1];
                cArr3[c4] = c13;
                nVar.e = (c10 << 16) + c11;
                nVar.b = (c12 << 16) + c13;
                com.e.b.n.a(iArr4);
                int i18 = 0;
                while (i18 < i14) {
                    int i19 = $11 + 17;
                    $10 = i19 % 128;
                    if (i19 % 2 != 0) {
                        int i20 = nVar.e ^ iArr4[i18];
                        nVar.e = i20;
                        int iD = com.e.b.n.d(i20);
                        Object[] objArr5 = new Object[4];
                        objArr5[c4] = nVar;
                        objArr5[i13] = nVar;
                        objArr5[1] = Integer.valueOf(iD);
                        objArr5[0] = nVar;
                        Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(92779548);
                        if (objE4 == null) {
                            byte b5 = (byte) 0;
                            objE4 = com.assaabloy.mobilekeys.api.internal.e.a(1199 - (ViewConfiguration.getEdgeSlop() >> 16), 17 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'), (char) (KeyEvent.getMaxKeyCode() >> 16), -1545368315, false, $$c(b5, (byte) (b5 | 37), b5), new Class[]{Object.class, cls, Object.class, Object.class});
                        }
                        int iIntValue = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                        nVar.e = nVar.b;
                        nVar.b = iIntValue;
                        i18 += 6;
                    } else {
                        int i21 = nVar.e ^ iArr4[i18];
                        nVar.e = i21;
                        int iD2 = com.e.b.n.d(i21);
                        Object[] objArr6 = new Object[4];
                        objArr6[c4] = nVar;
                        objArr6[i13] = nVar;
                        objArr6[1] = Integer.valueOf(iD2);
                        objArr6[0] = nVar;
                        Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(92779548);
                        if (objE5 == null) {
                            byte b10 = (byte) 0;
                            objE5 = com.assaabloy.mobilekeys.api.internal.e.a(View.getDefaultSize(0, 0) + 1199, 18 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) (1 - (SystemClock.elapsedRealtimeNanos() > j ? 1 : (SystemClock.elapsedRealtimeNanos() == j ? 0 : -1))), -1545368315, false, $$c(b10, (byte) (b10 | 37), b10), new Class[]{Object.class, cls, Object.class, Object.class});
                        }
                        int iIntValue2 = ((Integer) ((Method) objE5).invoke(null, objArr6)).intValue();
                        nVar.e = nVar.b;
                        nVar.b = iIntValue2;
                        i18++;
                    }
                    i14 = 16;
                }
                int i22 = nVar.e;
                int i23 = nVar.b;
                nVar.e = i23;
                nVar.b = i22;
                int i24 = i22 ^ iArr4[16];
                nVar.b = i24;
                int i25 = iArr4[17] ^ i23;
                nVar.e = i25;
                cArr3[0] = (char) (i25 >>> 16);
                cArr3[1] = (char) i25;
                cArr3[i13] = (char) (i24 >>> 16);
                cArr3[c4] = (char) i24;
                com.e.b.n.a(iArr4);
                int i26 = nVar.d;
                cArr2[i26 * 2] = cArr3[0];
                cArr2[(i26 * 2) + 1] = cArr3[1];
                cArr2[(i26 * 2) + 2] = cArr3[i13];
                cArr2[(i26 * 2) + 3] = cArr3[c4];
                int i27 = i13;
                Object[] objArr7 = new Object[i27];
                objArr7[1] = nVar;
                objArr7[0] = nVar;
                Object objE6 = com.assaabloy.mobilekeys.api.internal.e.e(1813404730);
                if (objE6 == null) {
                    i14 = 16;
                    byte b11 = (byte) 0;
                    objE6 = com.assaabloy.mobilekeys.api.internal.e.a(Color.blue(0) + 1199, TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 19, (char) (ViewConfiguration.getEdgeSlop() >> 16), -898472669, false, $$c(b11, (byte) (b11 | 36), b11), new Class[]{Object.class, Object.class});
                } else {
                    i14 = 16;
                }
                ((Method) objE6).invoke(null, objArr7);
                $10 = ($11 + 19) % 128;
                i13 = i27;
                c5 = 0;
            }
        }

        static void init$0() {
            $$a = new byte[]{38, SeosApduFactory.INS_GET_DATA, -39, 62};
            $$b = 14;
        }

        public /* synthetic */ b(byte b2) {
            this();
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0026). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0022
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(byte r5, short r6, short r7) {
        /*
            int r5 = r5 * 2
            int r5 = r5 + 4
            int r7 = r7 * 3
            int r0 = r7 + 1
            int r6 = r6 * 4
            int r6 = 114 - r6
            byte[] r1 = com.assaabloy.mobilekeys.api.ble.b.a.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L16
            r4 = r7
            r3 = r2
            goto L26
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r6
            r0[r3] = r4
            if (r3 != r7) goto L22
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            return r5
        L22:
            int r3 = r3 + 1
            r4 = r1[r5]
        L26:
            int r5 = r5 + 1
            int r4 = -r4
            int r6 = r6 + r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.a.$$c(byte, short, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        i = 0;
        l = 1;
        h = 0;
        g = 1;
        c();
        View.getDefaultSize(0, 0);
        ViewConfiguration.getMaximumFlingVelocity();
        ImageFormat.getBitsPerPixel(0);
        new b((byte) 0);
        l = (i + 123) % 128;
    }

    public a(@NotNull String str, @NotNull String str2, long j2) throws Throwable {
        Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(str2, ResidentOffersDataFactory.EMPTY_STRING);
        com.assaabloy.mobilekeys.api.internal.statistics.z.b bVar = com.assaabloy.mobilekeys.api.internal.statistics.z.b.t;
        Object[] objArr = new Object[1];
        k("뭿즖\ue90a壛\u0b78㾥猫樉", 7 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), objArr);
        String strIntern = ((String) objArr[0]).intern();
        StringBuilder sb = new StringBuilder();
        Object[] objArr2 = new Object[1];
        k("뭿즖\ue90a壛\u0b78㾥✐㙾", (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 7, objArr2);
        sb.append(((String) objArr2[0]).intern());
        sb.append(str);
        Pair pair = TuplesKt.to(strIntern, sb.toString());
        Object[] objArr3 = new Object[1];
        k("⫤螖龓맿ﱃ¹䏹崛", View.getDefaultSize(0, 0) + 7, objArr3);
        Pair pair2 = TuplesKt.to(((String) objArr3[0]).intern(), str2);
        Object[] objArr4 = new Object[1];
        k("⫤螖龓맿ﱃ¹ׁ\ue4edꄹ\ue01b蛟ﾦ転騤켝턞㿼吮뗕쒑", 20 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), objArr4);
        super(bVar, pair, pair2, TuplesKt.to(((String) objArr4[0]).intern(), Long.valueOf(j2)));
        this.a = str;
        this.e = str2;
        this.c = j2;
    }

    static void c() {
        b = (char) 35084;
        d = (char) 30893;
        f = (char) 13344;
        j = (char) 52216;
    }

    static void init$0() {
        $$a = new byte[]{69, 0, -57, -62};
        $$b = 71;
    }

    private static void k(String str, int i2, Object[] objArr) throws Throwable {
        int i3 = $11 + 53;
        $10 = i3 % 128;
        int i4 = 2;
        if (i3 % 2 != 0) {
            throw null;
        }
        char[] charArray = str != null ? str.toCharArray() : str;
        com.e.b.k kVar = new com.e.b.k();
        char[] cArr = new char[charArray.length];
        int i5 = 0;
        kVar.c = 0;
        char[] cArr2 = new char[2];
        while (true) {
            int i10 = kVar.c;
            if (i10 >= charArray.length) {
                objArr[0] = new String(cArr, 0, i2);
                return;
            }
            cArr2[i5] = charArray[i10];
            char c = 1;
            cArr2[1] = charArray[i10 + 1];
            int i11 = 58224;
            int i12 = i5;
            while (i12 < 16) {
                char c2 = cArr2[c];
                char c3 = cArr2[i5];
                char c4 = c;
                int i13 = i4;
                int i14 = (c3 + i11) ^ ((c3 << 4) + ((char) (((long) f) ^ (-6802317001536085062L))));
                int i15 = c3 >>> 5;
                try {
                    Object[] objArr2 = new Object[4];
                    objArr2[3] = Integer.valueOf(j);
                    objArr2[i13] = Integer.valueOf(i15);
                    objArr2[c4] = Integer.valueOf(i14);
                    objArr2[i5] = Integer.valueOf(c2);
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                    Class cls = Integer.TYPE;
                    if (objE == null) {
                        int windowTouchSlop = 2001 - (ViewConfiguration.getWindowTouchSlop() >> 8);
                        int i16 = 19 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                        char capsMode = (char) (TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, i5, i5) + 36921);
                        byte b2 = $$a[c4];
                        byte b3 = b2;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(windowTouchSlop, i16, capsMode, -1173732311, false, $$c(b2, b3, b3), new Class[]{cls, cls, cls, cls});
                    }
                    char cCharValue = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    cArr2[c4] = cCharValue;
                    char c5 = cArr2[i5];
                    int i17 = (cCharValue + i11) ^ ((cCharValue << 4) + ((char) (((long) b) ^ (-6802317001536085062L))));
                    int i18 = cCharValue >>> 5;
                    Object[] objArr3 = new Object[4];
                    objArr3[3] = Integer.valueOf(d);
                    objArr3[i13] = Integer.valueOf(i18);
                    objArr3[c4] = Integer.valueOf(i17);
                    objArr3[i5] = Integer.valueOf(c5);
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                    if (objE2 == null) {
                        int i19 = i5;
                        int capsMode2 = 2001 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, i19, i19);
                        int scrollBarSize = (ViewConfiguration.getScrollBarSize() >> 8) + 19;
                        char cIndexOf = (char) (36920 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i19));
                        byte b4 = $$a[c4];
                        byte b5 = b4;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(capsMode2, scrollBarSize, cIndexOf, -1173732311, false, $$c(b4, b5, b5), new Class[]{cls, cls, cls, cls});
                    }
                    cArr2[0] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                    i11 -= 40503;
                    i12++;
                    $10 = ($11 + 79) % 128;
                    c = c4;
                    i4 = i13;
                    i5 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            int i20 = i4;
            char c10 = c;
            int i21 = kVar.c;
            cArr[i21] = cArr2[0];
            cArr[i21 + 1] = cArr2[c10];
            i4 = i20;
            Object[] objArr4 = new Object[i4];
            objArr4[c10] = kVar;
            objArr4[0] = kVar;
            Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-295223994);
            if (objE3 == null) {
                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(873 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), 16 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), (char) (52121 - (ViewConfiguration.getLongPressTimeout() >> 16)), 1208157279, false, "t", new Class[]{Object.class, Object.class});
            }
            ((Method) objE3).invoke(null, objArr4);
            i5 = 0;
        }
    }

    @NotNull
    public final String toString() throws Throwable {
        StringBuilder sb = new StringBuilder();
        Object[] objArr = new Object[1];
        k("뭿즖\ue90a壛\u0b78㾥✐㙾쀬硸", ((Process.getThreadPriority(0) + 20) >> 6) + 10, objArr);
        sb.append(((String) objArr[0]).intern());
        sb.append(this.a);
        Object[] objArr2 = new Object[1];
        k("⢼矄⫤螖龓맿ﱃ¹펮ѱ쀬硸", 12 - View.MeasureSpec.makeMeasureSpec(0, 0), objArr2);
        sb.append(((String) objArr2[0]).intern());
        sb.append(this.e);
        Object[] objArr3 = new Object[1];
        k("⢼矄⫤螖龓맿ﱃ¹ׁ\ue4edꄹ\ue01b蛟ﾦ転騤켝턞㿼吮뗕쒑耭൵䐏툞", 25 - (ViewConfiguration.getDoubleTapTimeout() >> 16), objArr3);
        sb.append(((String) objArr3[0]).intern());
        sb.append(this.c);
        String string = sb.toString();
        g = (h + 101) % 128;
        return string;
    }
}
