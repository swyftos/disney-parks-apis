package com.assaabloy.mobilekeys.api.ble.b.c.d;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.ble.Device;
import com.assaabloy.mobilekeys.api.ble.b.c.d.b;
import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.f;
import com.e.b.n;
import com.e.b.q;
import com.e.b.s;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public abstract class h<T extends com.assaabloy.mobilekeys.api.ble.b.c.d.b> {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static long f;
    private static int k;
    private static int l;
    private static char[] n;

    @NotNull
    private final Log4KeysLogger a;

    @NotNull
    private final com.assaabloy.mobilekeys.api.ble.b.c.d.b.d b;

    @NotNull
    private final d c;
    private final Map<String, T> d;

    @NotNull
    private final com.assaabloy.mobilekeys.api.ble.b.c.d.b.b e;
    private int g;

    @NotNull
    private final com.assaabloy.mobilekeys.api.ble.b.c.d.c<T> h;

    @NotNull
    private final com.assaabloy.mobilekeys.api.ble.b.c.d.a.d i;

    @NotNull
    private final com.assaabloy.mobilekeys.api.internal.e.d<?> j;

    /* synthetic */ class b extends FunctionReferenceImpl implements Function1<Long, Unit> {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static int[] b;
        private static int c;
        private static int e;

        /* JADX WARN: Code duplicated, block: B:10:0x0023  */
        /* JADX WARN: Code duplicated, block: B:8:0x001d  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0025). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(int r5, byte r6, byte r7) {
            /*
                int r7 = 68 - r7
                int r6 = r6 * 2
                int r6 = r6 + 1
                int r5 = r5 * 4
                int r5 = 4 - r5
                byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.c.d.h.b.$$a
                byte[] r1 = new byte[r6]
                r2 = 0
                if (r0 != 0) goto L15
                r4 = r5
                r7 = r6
                r3 = r2
                goto L25
            L15:
                r3 = r2
            L16:
                byte r4 = (byte) r7
                r1[r3] = r4
                int r3 = r3 + 1
                if (r3 != r6) goto L23
                java.lang.String r5 = new java.lang.String
                r5.<init>(r1, r2)
                return r5
            L23:
                r4 = r0[r5]
            L25:
                int r5 = r5 + 1
                int r4 = -r4
                int r7 = r7 + r4
                goto L16
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.c.d.h.b.$$c(int, byte, byte):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            e = 0;
            c = 1;
            b = new int[]{578363359, 1044210191, 1711989775, -1633490409, -1345685837, -1557355364, 1329235858, -705109551, -1497202550, 1051663015, -1274134444, -1707309716, -303285230, -1566901703, 1297226092, 182780972, -1802435555, -1662734674};
        }

        /* JADX WARN: Illegal instructions before constructor call */
        b(Object obj) throws Throwable {
            Object[] objArr = new Object[1];
            d(new int[]{-1380032236, 706943901, 1448798021, 186760839, 304138460, -1846025320, 1302833014, 1348168779, -1226070535, -1818820482, -1911493297, -1736855938}, (ViewConfiguration.getFadingEdgeLength() >> 16) + 24, objArr);
            String strIntern = ((String) objArr[0]).intern();
            Object[] objArr2 = new Object[1];
            d(new int[]{-1380032236, 706943901, 1448798021, 186760839, 304138460, -1846025320, 1302833014, 1348168779, -1226070535, -1818820482, -1911493297, -1736855938, 2028259985, 1955633422, 561169587, -850829569, 704764348, -1106553325, 571698183, -178978456}, 40 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), objArr2);
            super(1, obj, h.class, strIntern, ((String) objArr2[0]).intern(), 0);
        }

        private static void d(int[] iArr, int i, Object[] objArr) throws Throwable {
            n nVar = new n();
            char[] cArr = new char[4];
            int i2 = 2;
            char[] cArr2 = new char[iArr.length * 2];
            int[] iArr2 = b;
            int i3 = 451735595;
            Class cls = Integer.TYPE;
            int i4 = 16;
            int i5 = 0;
            if (iArr2 != null) {
                int length = iArr2.length;
                int[] iArr3 = new int[length];
                int i10 = 0;
                while (i10 < length) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(iArr2[i10])};
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(i3);
                        if (objE == null) {
                            byte b2 = (byte) i5;
                            byte b3 = b2;
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(2217 - Color.blue(i5), (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 20, (char) View.MeasureSpec.getMode(i5), -1131886286, false, $$c(b2, b3, b3), new Class[]{cls});
                        }
                        iArr3[i10] = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                        i10++;
                        i3 = i3;
                        i2 = i2;
                        i4 = i4;
                        i5 = 0;
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                }
                iArr2 = iArr3;
            }
            int i11 = i2;
            int i12 = i3;
            int i13 = i4;
            int length2 = iArr2.length;
            int[] iArr4 = new int[length2];
            int[] iArr5 = b;
            if (iArr5 != null) {
                int length3 = iArr5.length;
                int[] iArr6 = new int[length3];
                int i14 = 0;
                while (i14 < length3) {
                    Object[] objArr3 = {Integer.valueOf(iArr5[i14])};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i12);
                    if (objE2 == null) {
                        byte b4 = (byte) 0;
                        byte b5 = b4;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(2217 - Color.argb(0, 0, 0, 0), (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 19, (char) (Process.myTid() >> 22), -1131886286, false, $$c(b4, b5, b5), new Class[]{cls});
                    }
                    iArr6[i14] = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                    i14++;
                    cArr = cArr;
                }
                iArr5 = iArr6;
            }
            char[] cArr3 = cArr;
            System.arraycopy(iArr5, 0, iArr4, 0, length2);
            nVar.d = 0;
            while (true) {
                int i15 = nVar.d;
                if (i15 >= iArr.length) {
                    objArr[0] = new String(cArr2, 0, i);
                    return;
                }
                $10 = ($11 + 85) % 128;
                int i16 = iArr[i15];
                char c2 = (char) (i16 >> 16);
                cArr3[0] = c2;
                char c3 = (char) i16;
                cArr3[1] = c3;
                char c4 = (char) (iArr[i15 + 1] >> 16);
                cArr3[i11] = c4;
                char c5 = (char) iArr[i15 + 1];
                cArr3[3] = c5;
                nVar.e = (c2 << 16) + c3;
                nVar.b = (c4 << 16) + c5;
                n.a(iArr4);
                int i17 = 0;
                while (i17 < i13) {
                    $10 = ($11 + 5) % 128;
                    int i18 = nVar.e ^ iArr4[i17];
                    nVar.e = i18;
                    int iD = n.d(i18);
                    Object[] objArr4 = new Object[4];
                    objArr4[3] = nVar;
                    objArr4[i11] = nVar;
                    objArr4[1] = Integer.valueOf(iD);
                    objArr4[0] = nVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(92779548);
                    if (objE3 == null) {
                        byte b10 = (byte) 0;
                        byte b11 = b10;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1198 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING), (ViewConfiguration.getEdgeSlop() >> 16) + 18, (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16), -1545368315, false, $$c(b10, b11, (byte) (b11 + 2)), new Class[]{Object.class, cls, Object.class, Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                    nVar.e = nVar.b;
                    nVar.b = iIntValue;
                    i17++;
                    $10 = ($11 + 45) % 128;
                    i13 = 16;
                }
                int i19 = nVar.e;
                int i20 = nVar.b;
                nVar.e = i20;
                nVar.b = i19;
                i13 = 16;
                int i21 = i19 ^ iArr4[16];
                nVar.b = i21;
                int i22 = i20 ^ iArr4[17];
                nVar.e = i22;
                cArr3[0] = (char) (i22 >>> 16);
                cArr3[1] = (char) i22;
                cArr3[i11] = (char) (i21 >>> 16);
                cArr3[3] = (char) i21;
                n.a(iArr4);
                int i23 = nVar.d;
                cArr2[i23 * 2] = cArr3[0];
                cArr2[(i23 * 2) + 1] = cArr3[1];
                cArr2[(i23 * 2) + 2] = cArr3[i11];
                cArr2[(i23 * 2) + 3] = cArr3[3];
                int i24 = i11;
                Object[] objArr5 = new Object[i24];
                objArr5[1] = nVar;
                objArr5[0] = nVar;
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1813404730);
                if (objE4 == null) {
                    byte b12 = (byte) 0;
                    byte b13 = b12;
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(View.getDefaultSize(0, 0) + 1199, 18 - Color.green(0), (char) Color.red(0), -898472669, false, $$c(b12, b13, (byte) (b13 + 1)), new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
                i11 = i24;
            }
        }

        private void e(long j) throws Throwable {
            c = (e + 9) % 128;
            ((h) ((CallableReference) this).receiver).e(j);
            e = (c + 43) % 128;
        }

        static void init$0() {
            $$a = new byte[]{24, -63, -23, 94};
            $$b = SignalFilter.MAX_RSSI;
        }

        public final /* synthetic */ Object invoke(Object obj) throws Throwable {
            c = (e + 85) % 128;
            e(((Number) obj).longValue());
            Unit unit = Unit.INSTANCE;
            e = (c + 85) % 128;
            return unit;
        }
    }

    static final class c extends Lambda implements Function1<Map.Entry<String, T>, Boolean> {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static char b;
        private static int c;
        private static char[] e;
        private static int j;
        private /* synthetic */ h<T> a;
        private /* synthetic */ long d;

        /* JADX WARN: Code duplicated, block: B:10:0x0020  */
        /* JADX WARN: Code duplicated, block: B:8:0x001a  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0020 -> B:11:0x0024). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0020
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(int r5, byte r6, int r7) {
            /*
                int r6 = r6 + 4
                byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.c.d.h.c.$$a
                int r5 = r5 * 3
                int r1 = r5 + 1
                int r7 = r7 + 69
                byte[] r1 = new byte[r1]
                r2 = 0
                if (r0 != 0) goto L12
                r4 = r5
                r3 = r2
                goto L24
            L12:
                r3 = r2
            L13:
                byte r4 = (byte) r7
                r1[r3] = r4
                int r6 = r6 + 1
                if (r3 != r5) goto L20
                java.lang.String r5 = new java.lang.String
                r5.<init>(r1, r2)
                return r5
            L20:
                int r3 = r3 + 1
                r4 = r0[r6]
            L24:
                int r4 = -r4
                int r7 = r7 + r4
                goto L13
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.c.d.h.c.$$c(int, byte, int):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            c = 0;
            j = 1;
            e = new char[]{62899, 62972, 62960, 62958, 62952, 62973, 62950, 62951, 62954, 62967, 62889, 62971, 62970, 62966, 62947, 62974, 62964, 62913, 62944, 62975, 62955, 62962, 62949, 62941, 62945};
            b = (char) 49164;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(long j2, h<T> hVar) {
            super(1);
            this.d = j2;
            this.a = hVar;
        }

        @NotNull
        private Boolean b(@NotNull Map.Entry<String, T> entry) throws Throwable {
            j = (c + 55) % 128;
            Intrinsics.checkNotNullParameter(entry, ResidentOffersDataFactory.EMPTY_STRING);
            T value = entry.getValue();
            boolean z = false;
            if (this.d > value.getScanRssiHolder().c()) {
                Log4KeysLogger log4KeysLoggerD = h.d(this.a);
                Object[] objArr = new Object[1];
                f((byte) (Drawable.resolveOpacity(0, 0) + 121), (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 31, "\u0012\f\u0010\u0000\u0002\u0011\u0006\u000f\u0003\n\u0018\n\u000e\u0016\u000e\b\u0004\n\u000e\u0017\r\n\f\u000e\u0014\u0016\u000f\u000e\u0001\u0000㙠", objArr);
                log4KeysLoggerD.debug(((String) objArr[0]).intern(), value);
                if (value.getAdvertisementPackage().c.d()) {
                    h<T> hVar = this.a;
                    h.e(hVar, h.c(hVar) - 1);
                    if (h.c(this.a) <= 0) {
                        j = (c + 115) % 128;
                        Log4KeysLogger log4KeysLoggerD2 = h.d(this.a);
                        Object[] objArr2 = new Object[1];
                        f((byte) (TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 26), (-16777157) - Color.rgb(0, 0, 0), "\u0015\u0003\u0004\u0014\u000b\u0017\b\u000e\u0017\u0013\u0003\u000f\t\u000b\u000b\u0004\u0016\t\n\u0007\u000f\u0001\n\b\u0010\u0001\u0007\u0000\u000e\b\u0002\u0005\u0018\u000b\u0004\u0005\f\b\f\u0003\b\f\u0005\u0004\n\u0007\u0002\u0005\f\u000e\u0002\u0014\u0011\u0007\n\u0007\u0011\f㗽", objArr2);
                        log4KeysLoggerD2.debug(((String) objArr2[0]).intern());
                        h.b(this.a).k();
                    }
                }
                h<T> hVar2 = this.a;
                Intrinsics.checkNotNullExpressionValue(value, ResidentOffersDataFactory.EMPTY_STRING);
                h.e(this.a).a(hVar2.e(value));
                c = (j + 101) % 128;
                z = true;
            }
            return Boolean.valueOf(z);
        }

        private static void f(byte b2, int i, String str, Object[] objArr) throws Throwable {
            int i2;
            long j2;
            char[] charArray = str != null ? str.toCharArray() : str;
            f fVar = new f();
            char[] cArr = e;
            Class cls = Integer.TYPE;
            float f = 0.0f;
            int i3 = -725354824;
            int i4 = 0;
            if (cArr != null) {
                int length = cArr.length;
                char[] cArr2 = new char[length];
                int i5 = 0;
                while (i5 < length) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(cArr[i5])};
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(i3);
                        if (objE == null) {
                            byte b3 = (byte) i4;
                            byte b4 = (byte) (b3 - 1);
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(2118 - (AudioTrack.getMinVolume() > f ? 1 : (AudioTrack.getMinVolume() == f ? 0 : -1)), 20 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, i4), (char) (15338 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)), 1923600289, false, $$c(b3, b4, (byte) (-b4)), new Class[]{cls});
                        }
                        cArr2[i5] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                        i5++;
                        f = f;
                        i3 = i3;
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
            float f2 = f;
            int i10 = i3;
            Object[] objArr3 = {Integer.valueOf(b)};
            Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i10);
            long j3 = 0;
            if (objE2 == null) {
                byte b5 = (byte) 0;
                byte b10 = (byte) (b5 - 1);
                objE2 = com.assaabloy.mobilekeys.api.internal.e.a(ExpandableListView.getPackedPositionType(0L) + 2118, (ViewConfiguration.getJumpTapTimeout() >> 16) + 20, (char) (15339 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))), 1923600289, false, $$c(b5, b10, (byte) (-b10)), new Class[]{cls});
            }
            char cCharValue = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
            char[] cArr3 = new char[i];
            if (i % 2 != 0) {
                i2 = i - 1;
                cArr3[i2] = (char) (charArray[i2] - b2);
            } else {
                i2 = i;
            }
            char c2 = 1;
            if (i2 > 1) {
                fVar.a = 0;
                $10 = ($11 + 99) % 128;
                while (true) {
                    int i11 = fVar.a;
                    if (i11 >= i2) {
                        break;
                    }
                    char c3 = charArray[i11];
                    fVar.c = c3;
                    char c4 = charArray[i11 + 1];
                    fVar.d = c4;
                    if (c3 == c4) {
                        j2 = j3;
                        int i12 = $11 + 41;
                        $10 = i12 % 128;
                        if (i12 % 2 != 0) {
                            cArr3[i11] = (char) (c3 % b2);
                            cArr3[i11] = (char) (c4 % b2);
                        } else {
                            cArr3[i11] = (char) (c3 - b2);
                            cArr3[i11 + 1] = (char) (c4 - b2);
                        }
                        c2 = c2;
                    } else {
                        j2 = j3;
                        Object[] objArr4 = new Object[13];
                        objArr4[12] = fVar;
                        objArr4[11] = Integer.valueOf(cCharValue);
                        objArr4[10] = fVar;
                        objArr4[9] = fVar;
                        objArr4[8] = Integer.valueOf(cCharValue);
                        objArr4[7] = fVar;
                        objArr4[6] = fVar;
                        objArr4[5] = Integer.valueOf(cCharValue);
                        objArr4[4] = fVar;
                        objArr4[3] = fVar;
                        objArr4[2] = Integer.valueOf(cCharValue);
                        objArr4[c2] = fVar;
                        objArr4[0] = fVar;
                        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1841057700);
                        if (objE3 == null) {
                            int i13 = 2387 - (ViewConfiguration.getZoomControlsTimeout() > j2 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == j2 ? 0 : -1));
                            int i14 = (ViewConfiguration.getScrollFriction() > f2 ? 1 : (ViewConfiguration.getScrollFriction() == f2 ? 0 : -1)) + 16;
                            char c5 = (char) ((ExpandableListView.getPackedPositionForChild(0, 0) > j2 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == j2 ? 0 : -1)) + 4680);
                            Class cls2 = Integer.TYPE;
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(i13, i14, c5, -875006275, false, "H", new Class[]{Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class});
                        }
                        int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                        int i15 = fVar.j;
                        if (iIntValue == i15) {
                            $10 = ($11 + 53) % 128;
                            Object[] objArr5 = new Object[11];
                            objArr5[10] = fVar;
                            objArr5[9] = Integer.valueOf(cCharValue);
                            objArr5[8] = fVar;
                            objArr5[7] = Integer.valueOf(cCharValue);
                            objArr5[6] = Integer.valueOf(cCharValue);
                            objArr5[5] = fVar;
                            objArr5[4] = fVar;
                            objArr5[3] = Integer.valueOf(cCharValue);
                            objArr5[2] = Integer.valueOf(cCharValue);
                            objArr5[c2] = fVar;
                            objArr5[0] = fVar;
                            Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(484423241);
                            if (objE4 == null) {
                                int longPressTimeout = (ViewConfiguration.getLongPressTimeout() >> 16) + 1199;
                                int tapTimeout = (ViewConfiguration.getTapTimeout() >> 16) + 18;
                                char gidForName = (char) ((-1) - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING));
                                byte b11 = (byte) 0;
                                byte b12 = (byte) (b11 - 1);
                                String str$$c = $$c(b11, b12, (byte) (b12 + 1));
                                Class cls3 = Integer.TYPE;
                                objE4 = com.assaabloy.mobilekeys.api.internal.e.a(longPressTimeout, tapTimeout, gidForName, -1162113200, false, str$$c, new Class[]{Object.class, Object.class, cls3, cls3, Object.class, Object.class, cls3, cls3, Object.class, cls3, Object.class});
                            }
                            int iIntValue2 = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                            int i16 = (fVar.e * cCharValue) + fVar.j;
                            int i17 = fVar.a;
                            cArr3[i17] = cArr[iIntValue2];
                            cArr3[i17 + 1] = cArr[i16];
                        } else {
                            int i18 = fVar.b;
                            int i19 = fVar.e;
                            if (i18 == i19) {
                                int i20 = ((fVar.h + cCharValue) - 1) % cCharValue;
                                fVar.h = i20;
                                int i21 = ((i15 + cCharValue) - 1) % cCharValue;
                                fVar.j = i21;
                                int i22 = (i19 * cCharValue) + i21;
                                int i23 = fVar.a;
                                cArr3[i23] = cArr[(i18 * cCharValue) + i20];
                                cArr3[i23 + 1] = cArr[i22];
                            } else {
                                int i24 = (i18 * cCharValue) + i15;
                                int i25 = (i19 * cCharValue) + fVar.h;
                                int i26 = fVar.a;
                                cArr3[i26] = cArr[i24];
                                cArr3[i26 + 1] = cArr[i25];
                            }
                        }
                    }
                    fVar.a += 2;
                    j3 = j2;
                    c2 = c2;
                }
            }
            for (int i27 = 0; i27 < i; i27++) {
                $10 = ($11 + 53) % 128;
                cArr3[i27] = (char) (cArr3[i27] ^ 13722);
            }
            objArr[0] = new String(cArr3);
        }

        static void init$0() {
            $$a = new byte[]{42, 76, SeosApduFactory.INS_SELECT_ADF, -56};
            $$b = 184;
        }

        public final /* synthetic */ Object invoke(Object obj) throws Throwable {
            int i = j + 105;
            c = i % 128;
            Map.Entry<String, T> entry = (Map.Entry) obj;
            if (i % 2 != 0) {
                b(entry);
                throw null;
            }
            Boolean boolB = b(entry);
            int i2 = j + 73;
            c = i2 % 128;
            if (i2 % 2 == 0) {
                return boolB;
            }
            throw null;
        }
    }

    public static final class e<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Integer.valueOf(((com.assaabloy.mobilekeys.api.ble.b.c.d.b) t2).getScanRssiHolder().a()), Integer.valueOf(((com.assaabloy.mobilekeys.api.ble.b.c.d.b) t).getScanRssiHolder().a()));
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0021  */
    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0021 -> B:11:0x0027). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0021
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(short r5, short r6, byte r7) {
        /*
            int r5 = r5 * 2
            int r0 = 1 - r5
            int r7 = 120 - r7
            int r6 = r6 + 4
            byte[] r1 = com.assaabloy.mobilekeys.api.ble.b.c.d.h.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            int r5 = 0 - r5
            if (r1 != 0) goto L15
            r4 = r7
            r3 = r2
            r7 = r5
            goto L27
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r7
            r0[r3] = r4
            if (r3 != r5) goto L21
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            return r5
        L21:
            int r6 = r6 + 1
            int r3 = r3 + 1
            r4 = r1[r6]
        L27:
            int r7 = r7 + r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.c.d.h.$$c(short, short, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        l = 0;
        k = 1;
        f = -7521600419119643821L;
        n = new char[]{31630, 31473, 31481, 31496, 31518, 31494, 31493, 31495, 31502, 31477, 31532, 31532, 31479, 31477, 31475, 31474, 31475, 31478, 31473, 31502, 31501, 31526, 31525, 31500, 31502, 31495, 31498, 31499, 31495, 31495, 31525, 31533, 31501, 31499, 31531, 31525, 31495, 31503, 31503, 31495, 31502, 31503, 31495, 31525, 31527, 31502, 31530, 31533, 31473, 31497, 31525, 31534, 31474, 31497, 31497, 31502};
    }

    public h(@NotNull d dVar, @NotNull com.assaabloy.mobilekeys.api.internal.e.h hVar, @NotNull com.assaabloy.mobilekeys.api.ble.b.c.d.b.b bVar, @NotNull com.assaabloy.mobilekeys.api.ble.b.c.d.b.d dVar2) throws Throwable {
        Intrinsics.checkNotNullParameter(dVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(hVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(bVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(dVar2, ResidentOffersDataFactory.EMPTY_STRING);
        this.c = dVar;
        this.e = bVar;
        this.b = dVar2;
        try {
            Object[] objArr = {h.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            this.a = (Log4KeysLogger) ((Method) (objE == null ? com.assaabloy.mobilekeys.api.internal.e.a((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 703, (KeyEvent.getMaxKeyCode() >> 16) + 42, (char) (View.MeasureSpec.getSize(0) + 4770), -1006623861, false, "b", new Class[]{Class.class}) : objE)).invoke(null, objArr);
            Map<String, T> mapSynchronizedMap = Collections.synchronizedMap(new LinkedHashMap());
            this.d = mapSynchronizedMap;
            Intrinsics.checkNotNullExpressionValue(mapSynchronizedMap, ResidentOffersDataFactory.EMPTY_STRING);
            com.assaabloy.mobilekeys.api.ble.b.c.d.c<T> cVar = new com.assaabloy.mobilekeys.api.ble.b.c.d.c<>(mapSynchronizedMap, new b(this));
            this.h = cVar;
            this.j = new com.assaabloy.mobilekeys.api.internal.e.d<>(hVar, cVar, dVar.scanCleanupInterval());
            this.i = new com.assaabloy.mobilekeys.api.ble.b.c.d.a.d(dVar.defaultAdvertisementVendorData());
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    public static /* synthetic */ Object a(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i10) {
        int i11 = ~(i4 | i3);
        int i12 = i10 | i11;
        int i13 = (~(i3 | (~i10))) | i4;
        int i14 = i4 + i10 + i2 + ((-1932811043) * i) + (1521317780 * i5);
        int i15 = i14 * i14;
        int i16 = ((i4 * (-919556932)) - 154402816) + ((-919556932) * i10) + ((-1121407813) * i11) + (i12 * 1121407813) + (1121407813 * i13) + (201850880 * i2) + ((-2098724864) * i) + ((-1398800384) * i5) + ((-1444151296) * i15);
        int i17 = (i4 * 1794637580) + 2133191799 + (i10 * 1794637580) + (i11 * (-161)) + (i12 * 161) + (i13 * 161) + (i2 * 1794637741) + (i * (-1844343719)) + (i5 * (-1188939004)) + (i15 * (-394526720));
        if (i16 + (i17 * i17 * 821297152) == 1) {
            return a(objArr);
        }
        h hVar = (h) objArr[0];
        l = (k + 75) % 128;
        hVar.d.clear();
        hVar.g = 0;
        k = (l + 111) % 128;
        return null;
    }

    public static final /* synthetic */ com.assaabloy.mobilekeys.api.ble.b.c.d.b.d b(h hVar) {
        int i = k + 85;
        int i2 = i % 128;
        l = i2;
        int i3 = i % 2;
        com.assaabloy.mobilekeys.api.ble.b.c.d.b.d dVar = hVar.b;
        if (i3 != 0) {
            throw null;
        }
        k = (i2 + 15) % 128;
        return dVar;
    }

    public static final /* synthetic */ int c(h hVar) {
        int i = k;
        l = (i + 65) % 128;
        int i2 = hVar.g;
        l = (i + 123) % 128;
        return i2;
    }

    public static final /* synthetic */ Log4KeysLogger d(h hVar) {
        int i = (k + 49) % 128;
        l = i;
        Log4KeysLogger log4KeysLogger = hVar.a;
        k = (i + 15) % 128;
        return log4KeysLogger;
    }

    public static final /* synthetic */ com.assaabloy.mobilekeys.api.ble.b.c.d.b.b e(h hVar) {
        int i = (l + 105) % 128;
        k = i;
        com.assaabloy.mobilekeys.api.ble.b.c.d.b.b bVar = hVar.e;
        int i2 = i + 9;
        l = i2 % 128;
        if (i2 % 2 == 0) {
            return bVar;
        }
        throw null;
    }

    private final List<T> h() {
        List<T> listSortedWith = CollectionsKt.sortedWith(this.d.values(), new e());
        int i = l + 107;
        k = i % 128;
        if (i % 2 != 0) {
            return listSortedWith;
        }
        throw null;
    }

    static void init$0() {
        $$a = new byte[]{9, 36, 11, -12};
        $$b = 79;
    }

    private static void m(String str, int i, Object[] objArr) throws Throwable {
        char[] charArray = str != null ? str.toCharArray() : str;
        q qVar = new q();
        char[] cArrA = q.a(f ^ (-8505602535158831873L), charArray, i);
        qVar.b = 4;
        $10 = ($11 + 39) % 128;
        while (true) {
            int i2 = qVar.b;
            if (i2 >= cArrA.length) {
                objArr[0] = new String(cArrA, 4, cArrA.length - 4);
                return;
            }
            $10 = ($11 + 47) % 128;
            int i3 = i2 - 4;
            qVar.e = i3;
            try {
                Object[] objArr2 = {Long.valueOf(cArrA[i2] ^ cArrA[i2 % 4]), Long.valueOf(i3), Long.valueOf(f)};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-783806121);
                if (objE == null) {
                    int i4 = 1982 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                    int capsMode = 19 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                    char cIndexOf = (char) ((-1) - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0));
                    byte b2 = (byte) 0;
                    String str$$c = $$c(b2, (byte) (b2 - 1), (byte) (-$$a[3]));
                    Class cls = Long.TYPE;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(i4, capsMode, cIndexOf, 1999382606, false, str$$c, new Class[]{cls, cls, cls});
                }
                cArrA[i2] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {qVar, qVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-113631497);
                if (objE2 == null) {
                    byte b3 = (byte) 0;
                    byte b4 = (byte) (b3 - 1);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(2079 - View.MeasureSpec.getMode(0), 19 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'), (char) (56878 - ((Process.getThreadPriority(0) + 20) >> 6)), 1600006126, false, $$c(b3, b4, (byte) (b4 & 13)), new Class[]{Object.class, Object.class});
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

    /* JADX WARN: Code duplicated, block: B:31:0x00c3 A[PHI: r10
  0x00c3: PHI (r10v5 char) = (r10v4 char), (r10v15 char) binds: [B:30:0x00c1, B:27:0x00bb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:34:0x00df A[Catch: all -> 0x01cd, TryCatch #0 {all -> 0x01cd, blocks: (B:10:0x002f, B:12:0x0042, B:14:0x0078, B:38:0x0125, B:40:0x0140, B:41:0x0178, B:44:0x018c, B:46:0x019e, B:47:0x01c3, B:32:0x00c7, B:34:0x00df, B:35:0x0112), top: B:73:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0122  */
    /* JADX WARN: Code duplicated, block: B:40:0x0140 A[Catch: all -> 0x01cd, TryCatch #0 {all -> 0x01cd, blocks: (B:10:0x002f, B:12:0x0042, B:14:0x0078, B:38:0x0125, B:40:0x0140, B:41:0x0178, B:44:0x018c, B:46:0x019e, B:47:0x01c3, B:32:0x00c7, B:34:0x00df, B:35:0x0112), top: B:73:0x002f }] */
    private static void o(boolean z, String str, int[] iArr, Object[] objArr) throws Throwable {
        long j;
        char[] cArr;
        char c2;
        Object objE;
        Object objE2;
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
        int i4 = 2;
        int i5 = iArr[2];
        int i10 = iArr[3];
        char[] cArr2 = n;
        Class cls = Integer.TYPE;
        if (cArr2 != null) {
            int length = cArr2.length;
            j = 0;
            char[] cArr3 = new char[length];
            int i11 = 0;
            while (i11 < length) {
                try {
                    int i12 = i4;
                    Object[] objArr2 = {Integer.valueOf(cArr2[i11])};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(150973853);
                    if (objE3 == null) {
                        byte b2 = (byte) i;
                        byte b3 = (byte) (b2 - 1);
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(Color.blue(i) + 1934, 20 - KeyEvent.getDeadChar(i, i), (char) ((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) - 1), -1365535612, false, $$c(b2, b3, (byte) (b3 + 1)), new Class[]{cls});
                    }
                    cArr3[i11] = ((Character) ((Method) objE3).invoke(null, objArr2)).charValue();
                    i11++;
                    i4 = i12;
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
            cArr2 = cArr3;
        } else {
            j = 0;
        }
        byte[] bArr2 = bArr;
        int i13 = i4;
        char[] cArr4 = new char[i3];
        System.arraycopy(cArr2, i2, cArr4, 0, i3);
        if (bArr2 != null) {
            char[] cArr5 = new char[i3];
            sVar.e = 0;
            char c3 = 0;
            while (true) {
                int i14 = sVar.e;
                if (i14 >= i3) {
                    break;
                }
                int i15 = $11 + 77;
                $10 = i15 % 128;
                if (i15 % 2 != 0) {
                    c2 = 1;
                    if (bArr2[i14] == 1) {
                        char c4 = cArr4[i14];
                        Object[] objArr3 = new Object[i13];
                        objArr3[c2] = Integer.valueOf(c3);
                        objArr3[0] = Integer.valueOf(c4);
                        objE = com.assaabloy.mobilekeys.api.internal.e.e(-755456832);
                        if (objE == null) {
                            byte b4 = (byte) 0;
                            byte b5 = (byte) (b4 - 1);
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(1658 - ImageFormat.getBitsPerPixel(0), (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 19, (char) (KeyEvent.getMaxKeyCode() >> 16), 1956421081, false, $$c(b4, b5, (byte) (b5 + 3)), new Class[]{cls, cls});
                        }
                        cArr5[i14] = ((Character) ((Method) objE).invoke(null, objArr3)).charValue();
                    } else {
                        Object[] objArr4 = {Integer.valueOf(cArr4[i14]), Integer.valueOf(c3)};
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.e(511204739);
                        if (objE2 == null) {
                            byte b10 = (byte) 0;
                            byte b11 = (byte) (b10 - 1);
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1621 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), 19 - (ViewConfiguration.getZoomControlsTimeout() > j ? 1 : (ViewConfiguration.getZoomControlsTimeout() == j ? 0 : -1)), (char) ((-1) - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0')), -1206098790, false, $$c(b10, b11, (byte) (b11 + 4)), new Class[]{cls, cls});
                        }
                        cArr5[i14] = ((Character) ((Method) objE2).invoke(null, objArr4)).charValue();
                    }
                } else {
                    c2 = 1;
                    if (bArr2[i14] == 1) {
                        char c5 = cArr4[i14];
                        Object[] objArr5 = new Object[i13];
                        objArr5[c2] = Integer.valueOf(c3);
                        objArr5[0] = Integer.valueOf(c5);
                        objE = com.assaabloy.mobilekeys.api.internal.e.e(-755456832);
                        if (objE == null) {
                            byte b12 = (byte) 0;
                            byte b13 = (byte) (b12 - 1);
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(1658 - ImageFormat.getBitsPerPixel(0), (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 19, (char) (KeyEvent.getMaxKeyCode() >> 16), 1956421081, false, $$c(b12, b13, (byte) (b13 + 3)), new Class[]{cls, cls});
                        }
                        cArr5[i14] = ((Character) ((Method) objE).invoke(null, objArr5)).charValue();
                    } else {
                        Object[] objArr6 = {Integer.valueOf(cArr4[i14]), Integer.valueOf(c3)};
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.e(511204739);
                        if (objE2 == null) {
                            byte b14 = (byte) 0;
                            byte b15 = (byte) (b14 - 1);
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1621 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), 19 - (ViewConfiguration.getZoomControlsTimeout() > j ? 1 : (ViewConfiguration.getZoomControlsTimeout() == j ? 0 : -1)), (char) ((-1) - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0')), -1206098790, false, $$c(b14, b15, (byte) (b15 + 4)), new Class[]{cls, cls});
                        }
                        cArr5[i14] = ((Character) ((Method) objE2).invoke(null, objArr6)).charValue();
                    }
                }
                c3 = cArr5[sVar.e];
                Object[] objArr7 = {sVar, sVar};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-258857249);
                if (objE4 == null) {
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(ExpandableListView.getPackedPositionType(j) + 421, 55 - Gravity.getAbsoluteGravity(0, 0), (char) Color.argb(0, 0, 0, 0), 1458970566, false, "w", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr7);
                i13 = 2;
            }
            cArr4 = cArr5;
        }
        if (i10 > 0) {
            char[] cArr6 = new char[i3];
            System.arraycopy(cArr4, 0, cArr6, 0, i3);
            int i16 = i3 - i10;
            System.arraycopy(cArr6, 0, cArr4, i16, i10);
            System.arraycopy(cArr6, i10, cArr4, 0, i16);
        }
        if (z) {
            int i17 = $11 + 109;
            $10 = i17 % 128;
            if (i17 % 2 != 0) {
                cArr = new char[i3];
                sVar.e = 1;
            } else {
                cArr = new char[i3];
                sVar.e = 0;
            }
            while (true) {
                int i18 = sVar.e;
                if (i18 >= i3) {
                    break;
                }
                $10 = ($11 + 93) % 128;
                cArr[i18] = cArr4[(i3 - i18) - 1];
                sVar.e = i18 + 1;
            }
            cArr4 = cArr;
        }
        if (i5 > 0) {
            $10 = ($11 + 105) % 128;
            sVar.e = 0;
            while (true) {
                int i19 = sVar.e;
                if (i19 >= i3) {
                    break;
                }
                $10 = ($11 + 83) % 128;
                cArr4[i19] = (char) (cArr4[i19] - iArr[2]);
                sVar.e = i19 + 1;
            }
        }
        objArr[0] = new String(cArr4);
    }

    @NotNull
    public abstract T d(@NotNull String str, @NotNull com.assaabloy.mobilekeys.api.ble.b.c.d.a.e eVar);

    @NotNull
    public abstract T e(@NotNull T t);

    public static final /* synthetic */ void e(h hVar, int i) {
        int i2 = k;
        int i3 = i2 + 67;
        l = i3 % 128;
        int i4 = i3 % 2;
        hVar.g = i;
        if (i4 != 0) {
            throw null;
        }
        int i5 = i2 + 95;
        l = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    @Nullable
    public final T b(@NotNull String str) {
        Object next;
        int i = l + 35;
        k = i % 128;
        Object obj = null;
        if (i % 2 == 0) {
            Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
            this.d.values().iterator();
            throw null;
        }
        Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
        Iterator<T> it = this.d.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                k = (l + 55) % 128;
                break;
            }
            int i2 = k + 89;
            l = i2 % 128;
            if (i2 % 2 != 0) {
                next = it.next();
                if (StringsKt.equals(((Device) next).address(), str, true)) {
                    obj = next;
                    break;
                }
            } else {
                next = it.next();
                if (StringsKt.equals(((Device) next).address(), str, true)) {
                    obj = next;
                    break;
                }
            }
        }
        return (T) obj;
    }

    public final void c() {
        k = (l + 117) % 128;
        com.assaabloy.mobilekeys.api.internal.e.d<?> dVar = this.j;
        dVar.d = false;
        dVar.c.d(dVar);
        e();
        int i = l + 123;
        k = i % 128;
        if (i % 2 == 0) {
            int i2 = 76 / 0;
        }
    }

    @NotNull
    public final List<T> d() {
        int i = k + 7;
        l = i % 128;
        if (i % 2 != 0) {
            h();
            throw null;
        }
        List<T> listH = h();
        int i2 = l + 5;
        k = i2 % 128;
        if (i2 % 2 != 0) {
            return listH;
        }
        throw null;
    }

    private final void e() {
        k = (l + 103) % 128;
        com.assaabloy.mobilekeys.api.internal.e.d<?> dVar = this.j;
        long j = dVar.a;
        dVar.b = null;
        dVar.d = true;
        dVar.c.c(dVar, j);
        l = (k + 105) % 128;
    }

    @NotNull
    public final T d(@NotNull i iVar) {
        Object[] objArr = {this, iVar};
        int priority = Thread.currentThread().getPriority();
        return (T) a((int) Process.getStartUptimeMillis(), objArr, Thread.currentThread().getPriority(), priority, -835270801, (int) SystemClock.uptimeMillis(), 835270802);
    }

    public final void b() {
        int iMyUid = Process.myUid();
        a(Process.myPid(), new Object[]{this}, (int) Thread.currentThread().getId(), iMyUid, 1319133172, Thread.currentThread().getPriority(), -1319133172);
    }

    public final void a() {
        com.assaabloy.mobilekeys.api.internal.e.d<?> dVar;
        boolean z;
        int i = k + 83;
        l = i % 128;
        if (i % 2 != 0) {
            dVar = this.j;
            z = true;
        } else {
            dVar = this.j;
            z = false;
        }
        dVar.d = z;
        dVar.c.d(dVar);
        k = (l + 21) % 128;
    }

    public final void e(long j) throws Throwable {
        boolean zIsEmpty = this.d.isEmpty();
        CollectionsKt.removeAll(this.d.entrySet(), new c(j - this.c.scanTimeout(), this));
        if (this.d.isEmpty() && !zIsEmpty) {
            l = (k + 41) % 128;
            Log4KeysLogger log4KeysLogger = this.a;
            Object[] objArr = new Object[1];
            m("뭟\uf130묑ᛳ욕৭⏬钘▊眞ꣴ瘨虗푙쩟ퟩ朣㋿淝난쇺錨賨ቋꉛ\uf049⸹\uf3b8̖溒䇍䲼\uede7켩\ue09d⹎亶ⱿȤ輆⼆誘ꕤ", Process.myTid() >> 22, objArr);
            log4KeysLogger.debug(((String) objArr[0]).intern());
            this.b.f();
        }
        int i = k + 119;
        l = i % 128;
        if (i % 2 != 0) {
            int i2 = 64 / 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0056  */
    /* JADX WARN: Multi-variable type inference failed */
    private static /* synthetic */ Object a(Object[] objArr) throws Throwable {
        boolean z;
        boolean z2;
        Log4KeysLogger log4KeysLogger;
        Object obj;
        h hVar = (h) objArr[0];
        i iVar = (i) objArr[1];
        Intrinsics.checkNotNullParameter(iVar, ResidentOffersDataFactory.EMPTY_STRING);
        boolean zIsEmpty = hVar.d.isEmpty();
        String str = iVar.a;
        com.assaabloy.mobilekeys.api.ble.b.c.d.a.d dVar = hVar.i;
        byte[] bArr = iVar.b;
        com.assaabloy.mobilekeys.api.ble.b.c.d.a.e eVarD = dVar.d(Arrays.copyOf(bArr, bArr.length));
        Map<String, T> map = hVar.d;
        Intrinsics.checkNotNullExpressionValue(map, ResidentOffersDataFactory.EMPTY_STRING);
        com.assaabloy.mobilekeys.api.ble.b.c.d.b bVarD = map.get(str);
        if (bVarD == null) {
            l = (k + 81) % 128;
            Intrinsics.checkNotNullExpressionValue(str, ResidentOffersDataFactory.EMPTY_STRING);
            Intrinsics.checkNotNullExpressionValue(eVarD, ResidentOffersDataFactory.EMPTY_STRING);
            bVarD = hVar.d(str, eVarD);
            if (bVarD.getAdvertisementPackage().c.d()) {
                int i = hVar.g + 1;
                hVar.g = i;
                if (i == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
            map.put(str, (T) bVarD);
            z = true;
        } else {
            z = false;
            z2 = false;
        }
        com.assaabloy.mobilekeys.api.ble.b.c.d.b bVar = bVarD;
        bVar.update(iVar, eVarD, hVar.c.rssiSensitivity());
        if (zIsEmpty) {
            Log4KeysLogger log4KeysLogger2 = hVar.a;
            Object[] objArr2 = new Object[1];
            m("탳章킡鴩\ue9de⛧ﭡ䰁並ﳎ螥껵\uedf7徉\ue512འಀ뤨䋓树ꨓᣥꎨ쪅짵箕ŵ⭼梽\ue545滒鐼", Color.blue(0), objArr2);
            log4KeysLogger2.debug(((String) objArr2[0]).intern());
            hVar.b.h();
        }
        if (z2) {
            int i2 = l + 17;
            k = i2 % 128;
            if (i2 % 2 == 0) {
                log4KeysLogger = hVar.a;
                Object[] objArr3 = new Object[1];
                o(false, "\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001", new int[]{0, 56, 147, 3}, objArr3);
                obj = objArr3[0];
            } else {
                log4KeysLogger = hVar.a;
                Object[] objArr4 = new Object[1];
                o(false, "\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001", new int[]{0, 56, 147, 3}, objArr4);
                obj = objArr4[0];
            }
            log4KeysLogger.debug(((String) obj).intern());
            hVar.b.j();
        }
        Intrinsics.checkNotNullExpressionValue(bVar, ResidentOffersDataFactory.EMPTY_STRING);
        com.assaabloy.mobilekeys.api.ble.b.c.d.b bVarE = hVar.e(bVar);
        if (!z) {
            hVar.e.c(bVarE);
            k = (l + 125) % 128;
            return bVarE;
        }
        int i3 = k + 47;
        l = i3 % 128;
        if (i3 % 2 == 0) {
            hVar.e.e(bVarE);
            return bVarE;
        }
        hVar.e.e(bVarE);
        throw null;
    }
}
