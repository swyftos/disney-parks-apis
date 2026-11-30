package com.assaabloy.mobilekeys.api.ble.b.a.d.a;

import android.graphics.Color;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Process;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.n;
import com.e.b.s;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class d {

    @NotNull
    final Lazy d;

    @NotNull
    public static final b e = new b(0);

    @NotNull
    private static final d c = new d(com.assaabloy.mobilekeys.common.c.e.d.c);

    public static final class b {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static char[] b;
        private static int c;
        private static int d;
        private static int[] e;

        /* JADX WARN: Code duplicated, block: B:10:0x0023  */
        /* JADX WARN: Code duplicated, block: B:8:0x001d  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x002c). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(byte r6, byte r7, short r8) {
            /*
                int r6 = r6 + 66
                byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.a.d.a.d.b.$$a
                int r7 = r7 * 3
                int r7 = 4 - r7
                int r8 = r8 * 3
                int r1 = 1 - r8
                byte[] r1 = new byte[r1]
                r2 = 0
                int r8 = 0 - r8
                if (r0 != 0) goto L17
                r3 = r0
                r4 = r2
                r0 = r7
                goto L2c
            L17:
                r3 = r2
            L18:
                byte r4 = (byte) r6
                r1[r3] = r4
                if (r3 != r8) goto L23
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L23:
                int r3 = r3 + 1
                r4 = r0[r7]
                r5 = r0
                r0 = r6
                r6 = r4
                r4 = r3
                r3 = r5
            L2c:
                int r7 = r7 + 1
                int r6 = r6 + r0
                r0 = r3
                r3 = r4
                goto L18
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.a.d.a.d.b.$$c(byte, byte, short):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            d = 0;
            c = 1;
            e = new int[]{-39302974, -900960172, 1501433634, -2130400961, -1250606595, 555565969, 2071307481, 202465690, 834877458, -449261891, -1823593355, 1643682071, -1444120253, 622479325, -580319129, 1738456500, -949909336, 258758768};
            b = new char[]{31670, 31614, 31603, 31626, 31617, 31602, 31568, 31574, 31578, 31573, 31571, 31585, 31625, 31600, 31623, 31603, 31576, 31573, 31597, 31614, 31644, 31628, 31568, 31574, 31578, 31573, 31571, 31585, 31625, 31631, 31602, 31606, 31484, 31458, 31480, 31502, 31480, 31485, 31484, 31482, 31484, 31503, 31501, 31485, 31485, 31482, 31484, 31457, 31684, 31646, 31619, 31622, 31617, 31646, 31622, 31654, 31652, 31619, 31650, 31668, 31661, 31639, 31644, 31643, 31641, 31643, 31662, 31660, 31644, 31644, 31641, 31643, 31616, 31646, 31644, 31646, 31616, 31621, 31617, 31643, 31678, 31684, 31638, 31673, 31672, 31641, 31646, 31617, 31644, 31641, 31617, 31649, 31679, 31646, 31677, 31695, 31656, 31634, 31639, 31638, 31636, 31638, 31655, 31659, 31642, 31642, 31640, 31639, 31641, 31643, 31616, 31685, 31637, 31643, 31643, 31671, 31648, 31644, 31636, 31644, 31619, 31645, 31646, 31622, 31651, 31672, 31636, 31643, 31619, 31649, 31688, 31652, 31643, 31619, 31646, 31639, 31639, 31638, 31634, 31642, 31644, 31653, 31651, 31634, 31643, 31617, 31616, 31621, 31687, 31617, 31622, 31645, 31641, 31618, 31657, 31651, 31644, 31622, 31661, 31608, 31464, 31462, 31486, 31458, 31459, 31459, 31466, 31471, 31463, 31472, 31514, 31504, 31534, 31490, 31519, 31501, 31471, 31463, 31456, 31492, 31503, 31442, 31466, 31465, 31471, 31464, 31456, 31464, 31500, 31491, 31463, 31463, 31457};
        }

        private b() {
        }

        @NotNull
        public static d a() {
            int i = d + 69;
            c = i % 128;
            if (i % 2 == 0) {
                d unused = d.c;
                throw null;
            }
            d dVar = d.c;
            int i2 = d + 109;
            c = i2 % 128;
            if (i2 % 2 != 0) {
                return dVar;
            }
            throw null;
        }

        /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
            java.util.NoSuchElementException
            	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
            	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
            	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
            	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
            	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
            */
        public static java.lang.Object[] c(android.content.Context r21, int r22, int r23) {
            /*
                Method dump skipped, instruction units count: 1528
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.a.d.a.d.b.c(android.content.Context, int, int):java.lang.Object[]");
        }

        @JvmStatic
        @NotNull
        public static d e(@NotNull ByteBuffer byteBuffer) {
            Intrinsics.checkNotNullParameter(byteBuffer, ResidentOffersDataFactory.EMPTY_STRING);
            d dVar = new d(com.assaabloy.mobilekeys.common.c.e.e.a(byteBuffer, byteBuffer.remaining()), (byte) 0);
            int i = c + 17;
            d = i % 128;
            if (i % 2 == 0) {
                return dVar;
            }
            throw null;
        }

        private static void f(int[] iArr, int i, Object[] objArr) throws Throwable {
            int i2;
            float f;
            n nVar = new n();
            char[] cArr = new char[4];
            int i3 = 2;
            char[] cArr2 = new char[iArr.length * 2];
            int[] iArr2 = e;
            float f2 = 0.0f;
            Class cls = Integer.TYPE;
            char c2 = '0';
            int i4 = 0;
            if (iArr2 != null) {
                int length = iArr2.length;
                int[] iArr3 = new int[length];
                int i5 = 0;
                i2 = 451735595;
                while (i5 < length) {
                    int i10 = i3;
                    $10 = ($11 + 53) % 128;
                    try {
                        Object[] objArr2 = {Integer.valueOf(iArr2[i5])};
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(451735595);
                        if (objE == null) {
                            int iIndexOf = 2216 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, c2, i4);
                            int iResolveSize = View.resolveSize(i4, i4) + 20;
                            f = f2;
                            char c3 = (char) (TypedValue.complexToFraction(i4, f2, f2) > f ? 1 : (TypedValue.complexToFraction(i4, f2, f2) == f ? 0 : -1));
                            byte b2 = (byte) ($$b & 14);
                            byte b3 = (byte) (b2 - 2);
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf, iResolveSize, c3, -1131886286, false, $$c(b2, b3, b3), new Class[]{cls});
                        } else {
                            f = f2;
                        }
                        iArr3[i5] = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                        i5++;
                        $10 = ($11 + 81) % 128;
                        i3 = i10;
                        f2 = f;
                        c2 = '0';
                        i4 = 0;
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                }
                iArr2 = iArr3;
            } else {
                i2 = 451735595;
            }
            int i11 = i3;
            float f3 = f2;
            int length2 = iArr2.length;
            int[] iArr4 = new int[length2];
            int[] iArr5 = e;
            if (iArr5 != null) {
                int length3 = iArr5.length;
                int[] iArr6 = new int[length3];
                int i12 = 0;
                while (i12 < length3) {
                    int i13 = $10 + 121;
                    $11 = i13 % 128;
                    if (i13 % 2 == 0) {
                        Object[] objArr3 = {Integer.valueOf(iArr5[i12])};
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i2);
                        if (objE2 == null) {
                            int i14 = (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 2216;
                            int iLastIndexOf = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 21;
                            char cIndexOf = (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0);
                            byte b4 = (byte) ($$b & 14);
                            byte b5 = (byte) (b4 - 2);
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(i14, iLastIndexOf, cIndexOf, -1131886286, false, $$c(b4, b5, b5), new Class[]{cls});
                        }
                        iArr6[i12] = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                        i12 /= 0;
                    } else {
                        cArr = cArr;
                        iArr5 = iArr5;
                        Object[] objArr4 = {Integer.valueOf(iArr5[i12])};
                        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(i2);
                        if (objE3 == null) {
                            int absoluteGravity = Gravity.getAbsoluteGravity(0, 0) + 2217;
                            int minimumFlingVelocity = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 20;
                            char cIndexOf2 = (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 1);
                            byte b10 = (byte) ($$b & 14);
                            byte b11 = (byte) (b10 - 2);
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(absoluteGravity, minimumFlingVelocity, cIndexOf2, -1131886286, false, $$c(b10, b11, b11), new Class[]{cls});
                        }
                        iArr6[i12] = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                        i12++;
                    }
                    $10 = ($11 + 57) % 128;
                    cArr = cArr;
                    iArr5 = iArr5;
                }
                iArr5 = iArr6;
            }
            char[] cArr3 = cArr;
            int i15 = 16;
            System.arraycopy(iArr5, 0, iArr4, 0, length2);
            nVar.d = 0;
            while (true) {
                int i16 = nVar.d;
                if (i16 >= iArr.length) {
                    String str = new String(cArr2, 0, i);
                    $10 = ($11 + 23) % 128;
                    objArr[0] = str;
                    return;
                }
                $10 = ($11 + 81) % 128;
                int i17 = iArr[i16];
                char c4 = (char) (i17 >> 16);
                cArr3[0] = c4;
                char c5 = (char) i17;
                cArr3[1] = c5;
                char c10 = (char) (iArr[i16 + 1] >> 16);
                cArr3[i11] = c10;
                char c11 = (char) iArr[i16 + 1];
                cArr3[3] = c11;
                nVar.e = (c4 << 16) + c5;
                nVar.b = (c10 << 16) + c11;
                n.a(iArr4);
                int i18 = 0;
                while (i18 < i15) {
                    int i19 = nVar.e ^ iArr4[i18];
                    nVar.e = i19;
                    int iD = n.d(i19);
                    Object[] objArr5 = new Object[4];
                    objArr5[3] = nVar;
                    objArr5[i11] = nVar;
                    objArr5[1] = Integer.valueOf(iD);
                    objArr5[0] = nVar;
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(92779548);
                    if (objE4 == null) {
                        byte b12 = (byte) 0;
                        byte b13 = b12;
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(((byte) KeyEvent.getModifierMetaStateMask()) + 1200, 18 - (AudioTrack.getMinVolume() > f3 ? 1 : (AudioTrack.getMinVolume() == f3 ? 0 : -1)), (char) ((-1) - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0)), -1545368315, false, $$c(b12, b13, b13), new Class[]{Object.class, cls, Object.class, Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                    nVar.e = nVar.b;
                    nVar.b = iIntValue;
                    i18++;
                    i15 = 16;
                }
                int i20 = nVar.e;
                int i21 = nVar.b;
                nVar.e = i21;
                nVar.b = i20;
                int i22 = i20 ^ iArr4[16];
                nVar.b = i22;
                int i23 = i21 ^ iArr4[17];
                nVar.e = i23;
                cArr3[0] = (char) (i23 >>> 16);
                cArr3[1] = (char) i23;
                cArr3[i11] = (char) (i22 >>> 16);
                cArr3[3] = (char) i22;
                n.a(iArr4);
                int i24 = nVar.d;
                cArr2[i24 * 2] = cArr3[0];
                cArr2[(i24 * 2) + 1] = cArr3[1];
                cArr2[(i24 * 2) + 2] = cArr3[i11];
                cArr2[(i24 * 2) + 3] = cArr3[3];
                int i25 = i11;
                Object[] objArr6 = new Object[i25];
                objArr6[1] = nVar;
                objArr6[0] = nVar;
                Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1813404730);
                if (objE5 == null) {
                    int packedPositionGroup = 1199 - ExpandableListView.getPackedPositionGroup(0L);
                    i15 = 16;
                    int tapTimeout = 18 - (ViewConfiguration.getTapTimeout() >> 16);
                    char cResolveSize = (char) View.resolveSize(0, 0);
                    byte b14 = (byte) ($$b & 5);
                    byte b15 = (byte) (b14 - 1);
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionGroup, tapTimeout, cResolveSize, -898472669, false, $$c(b14, b15, b15), new Class[]{Object.class, Object.class});
                } else {
                    i15 = 16;
                }
                ((Method) objE5).invoke(null, objArr6);
                i11 = i25;
            }
        }

        /* JADX WARN: Code duplicated, block: B:8:0x0019  */
        private static void g(boolean z, String str, int[] iArr, Object[] objArr) throws Throwable {
            int i;
            char[] cArr;
            String str2 = str;
            int i2 = $10 + 123;
            $11 = i2 % 128;
            int i3 = 0;
            Object bytes = str2;
            if (i2 % 2 == 0) {
                int i4 = 53 / 0;
                if (str2 != null) {
                    bytes = str2;
                    bytes = str2.getBytes("ISO-8859-1");
                }
            } else if (str2 != null) {
                bytes = str2;
                bytes = str2.getBytes("ISO-8859-1");
            }
            bytes = str2;
            byte[] bArr = (byte[]) bytes;
            s sVar = new s();
            int i5 = iArr[0];
            int i10 = iArr[1];
            int i11 = iArr[2];
            int i12 = iArr[3];
            char[] cArr2 = b;
            Class cls = Integer.TYPE;
            if (cArr2 != null) {
                int length = cArr2.length;
                char[] cArr3 = new char[length];
                int i13 = 0;
                while (i13 < length) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(cArr2[i13])};
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(150973853);
                        if (objE == null) {
                            byte b2 = (byte) 0;
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(1934 - Color.argb(i3, i3, i3, i3), 20 - Color.argb(i3, i3, i3, i3), (char) KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), -1365535612, false, $$c((byte) ($$b + 3), b2, b2), new Class[]{cls});
                        }
                        cArr3[i13] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                        i13++;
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
                cArr2 = cArr3;
            }
            byte[] bArr2 = bArr;
            char[] cArr4 = new char[i10];
            System.arraycopy(cArr2, i5, cArr4, 0, i10);
            if (bArr2 != null) {
                char[] cArr5 = new char[i10];
                sVar.e = 0;
                char c2 = 0;
                while (true) {
                    int i14 = sVar.e;
                    if (i14 >= i10) {
                        break;
                    }
                    $10 = ($11 + 83) % 128;
                    if (bArr2[i14] == 1) {
                        Object[] objArr3 = {Integer.valueOf(cArr4[i14]), Integer.valueOf(c2)};
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-755456832);
                        if (objE2 == null) {
                            byte b3 = (byte) 0;
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1659 - ((Process.getThreadPriority(0) + 20) >> 6), (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 19, (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), 1956421081, false, $$c((byte) ($$b + 1), b3, b3), new Class[]{cls, cls});
                        }
                        cArr5[i14] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                    } else {
                        Object[] objArr4 = {Integer.valueOf(cArr4[i14]), Integer.valueOf(c2)};
                        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(511204739);
                        if (objE3 == null) {
                            byte b4 = (byte) 0;
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1621 - View.MeasureSpec.getMode(0), View.getDefaultSize(0, 0) + 18, (char) (1 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))), -1206098790, false, $$c((byte) $$b, b4, b4), new Class[]{cls, cls});
                        }
                        cArr5[i14] = ((Character) ((Method) objE3).invoke(null, objArr4)).charValue();
                    }
                    c2 = cArr5[sVar.e];
                    Object[] objArr5 = {sVar, sVar};
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-258857249);
                    if (objE4 == null) {
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(420 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0), 55 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), (char) Color.green(0), 1458970566, false, "w", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE4).invoke(null, objArr5);
                }
                cArr4 = cArr5;
            }
            if (i12 > 0) {
                char[] cArr6 = new char[i10];
                System.arraycopy(cArr4, 0, cArr6, 0, i10);
                int i15 = i10 - i12;
                System.arraycopy(cArr6, 0, cArr4, i15, i12);
                System.arraycopy(cArr6, i12, cArr4, 0, i15);
            }
            if (z) {
                int i16 = $11 + 3;
                $10 = i16 % 128;
                if (i16 % 2 != 0) {
                    cArr = new char[i10];
                    i = 0;
                } else {
                    i = 0;
                    cArr = new char[i10];
                }
                sVar.e = i;
                while (true) {
                    int i17 = sVar.e;
                    if (i17 >= i10) {
                        break;
                    }
                    cArr[i17] = cArr4[(i10 - i17) - 1];
                    sVar.e = i17 + 1;
                    $11 = ($10 + 73) % 128;
                }
                cArr4 = cArr;
            }
            if (i11 > 0) {
                $10 = ($11 + 13) % 128;
                sVar.e = 0;
                while (true) {
                    int i18 = sVar.e;
                    if (i18 >= i10) {
                        break;
                    }
                    cArr4[i18] = (char) (cArr4[i18] - iArr[2]);
                    sVar.e = i18 + 1;
                }
            }
            objArr[0] = new String(cArr4);
        }

        static void init$0() {
            $$a = new byte[]{41, 93, 5, -111};
            $$b = 51;
        }

        public /* synthetic */ b(byte b2) {
            this();
        }
    }

    static final class c extends Lambda implements Function0<byte[]> {
        private /* synthetic */ com.assaabloy.mobilekeys.common.c.e.d c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(com.assaabloy.mobilekeys.common.c.e.d dVar) {
            super(0);
            this.c = dVar;
        }

        public final /* synthetic */ Object invoke() {
            com.assaabloy.mobilekeys.common.c.e.d dVar = this.c;
            return ArraysKt.copyOfRange(dVar.a, dVar.e, dVar.b);
        }
    }

    private d(com.assaabloy.mobilekeys.common.c.e.d dVar) {
        this.d = LazyKt.lazy(new c(dVar));
    }

    @NotNull
    public static final d b() {
        return b.a();
    }

    public /* synthetic */ d(com.assaabloy.mobilekeys.common.c.e.d dVar, byte b2) {
        this(dVar);
    }
}
