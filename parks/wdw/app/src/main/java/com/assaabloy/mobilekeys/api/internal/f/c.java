package com.assaabloy.mobilekeys.api.internal.f;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.os.Process;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.o;
import java.lang.reflect.Method;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public interface c {

    public static final class b {
        private static int a = 0;
        private static int e = 1;

        public static /* synthetic */ a a(c cVar, String str, String str2, String str3, e eVar, String str4) throws f {
            a = (e + 95) % 128;
            a aVarD = cVar.d(str, str2, str3, eVar, str4, MapsKt.emptyMap());
            int i = a + 63;
            e = i % 128;
            if (i % 2 != 0) {
                return aVarD;
            }
            throw null;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class e {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static final /* synthetic */ e[] a;
        public static final e b;
        public static final e c;
        public static final e d;
        public static final e e;
        private static int f;
        private static char[] g;
        private static int h;
        private static long i;
        private static int j;
        private static int o;

        private static String $$c(int i2, short s, byte b2) {
            int i3 = s + 110;
            int i4 = i2 * 4;
            byte[] bArr = $$a;
            int i5 = 4 - (b2 * 4);
            byte[] bArr2 = new byte[i4 + 1];
            int i10 = -1;
            if (bArr == null) {
                i5++;
                i3 += i4;
            }
            while (true) {
                i10++;
                bArr2[i10] = (byte) i3;
                if (i10 == i4) {
                    return new String(bArr2, 0);
                }
                byte b3 = bArr[i5];
                i5++;
                i3 += b3;
            }
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            j = 0;
            o = 1;
            h = 0;
            f = 1;
            a();
            Object[] objArr = new Object[1];
            k((ViewConfiguration.getPressedStateDuration() >> 16) + 3, (char) (35264 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING)), TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), objArr);
            e = new e(((String) objArr[0]).intern(), 0);
            Object[] objArr2 = new Object[1];
            k(4 - (ViewConfiguration.getWindowTouchSlop() >> 8), (char) (18030 - (ViewConfiguration.getTapTimeout() >> 16)), 2 - ImageFormat.getBitsPerPixel(0), objArr2);
            d = new e(((String) objArr2[0]).intern(), 1);
            Object[] objArr3 = new Object[1];
            k(4 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), (char) (ViewConfiguration.getWindowTouchSlop() >> 8), ExpandableListView.getPackedPositionChild(0L) + 8, objArr3);
            c = new e(((String) objArr3[0]).intern(), 2);
            Object[] objArr4 = new Object[1];
            k(View.resolveSizeAndState(0, 0, 0) + 6, (char) (ViewConfiguration.getTapTimeout() >> 16), 10 - (ViewConfiguration.getWindowTouchSlop() >> 8), objArr4);
            b = new e(((String) objArr4[0]).intern(), 3);
            a = e();
            int i2 = j + 89;
            o = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
        }

        private e(String str, int i2) {
            super(str, i2);
        }

        static void a() {
            g = new char[]{32069, 2669, 37634, 45821, 50632, 23722, 55175, 62611, 33724, 6851, 62599, 33708, 6875, 37368, 10303, 42836};
            i = -6635614160287071255L;
        }

        private static final /* synthetic */ e[] e() {
            int i2 = h;
            e[] eVarArr = {e, d, c, b};
            int i3 = i2 + 11;
            f = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 58 / 0;
            }
            return eVarArr;
        }

        static void init$0() {
            $$a = new byte[]{0, -12, -24, SeosApduFactory.INS_PUT_DATA};
            $$b = 201;
        }

        /* JADX WARN: Code duplicated, block: B:36:0x0176  */
        /* JADX WARN: Code duplicated, block: B:37:0x0177  */
        private static void k(int i2, char c2, int i3, Object[] objArr) throws Throwable {
            Throwable cause;
            int i4;
            char c3;
            o oVar = new o();
            long[] jArr = new long[i2];
            oVar.a = 0;
            while (true) {
                int i5 = oVar.a;
                if (i5 >= i2) {
                    break;
                }
                $10 = ($11 + 107) % 128;
                try {
                    Object[] objArr2 = {Integer.valueOf(g[i3 + i5])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-862709795);
                    Class cls = Integer.TYPE;
                    if (objE == null) {
                        int fadingEdgeLength = 1217 - (ViewConfiguration.getFadingEdgeLength() >> 16);
                        int threadPriority = 19 - ((Process.getThreadPriority(0) + 20) >> 6);
                        char maximumFlingVelocity = (char) (ViewConfiguration.getMaximumFlingVelocity() >> 16);
                        i4 = -171558535;
                        byte b2 = $$a[0];
                        c3 = 1;
                        byte b3 = b2;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(fadingEdgeLength, threadPriority, maximumFlingVelocity, 1794125508, false, $$c(b2, b3, b3), new Class[]{cls});
                    } else {
                        i4 = -171558535;
                        c3 = 1;
                    }
                    Long l = (Long) ((Method) objE).invoke(null, objArr2);
                    l.longValue();
                    long j2 = i5;
                    long j3 = i;
                    Object[] objArr3 = new Object[4];
                    objArr3[3] = Integer.valueOf(c2);
                    objArr3[2] = Long.valueOf(j3);
                    objArr3[c3] = Long.valueOf(j2);
                    objArr3[0] = l;
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1318219869);
                    if (objE2 == null) {
                        int iAxisFromString = 2098 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING);
                        int iResolveSizeAndState = View.resolveSizeAndState(0, 0, 0) + 19;
                        char cGreen = (char) (Color.green(0) + 60986);
                        byte b4 = $$a[0];
                        byte b5 = b4;
                        String str$$c = $$c(b5, (byte) (b5 + 1), b4);
                        Class cls2 = Long.TYPE;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iAxisFromString, iResolveSizeAndState, cGreen, -386512572, false, str$$c, new Class[]{cls2, cls2, cls2, cls});
                    }
                    jArr[i5] = ((Long) ((Method) objE2).invoke(null, objArr3)).longValue();
                    Object[] objArr4 = new Object[2];
                    objArr4[c3] = oVar;
                    objArr4[0] = oVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(i4);
                    if (objE3 == null) {
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 2385, TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 18, (char) (4679 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                } catch (Throwable th2) {
                    cause = th2.getCause();
                    if (cause != null) {
                        throw th2;
                    }
                    throw cause;
                }
                cause = th2.getCause();
                if (cause != null) {
                    throw th2;
                }
                throw cause;
            }
            char[] cArr = new char[i2];
            oVar.a = 0;
            while (true) {
                int i10 = oVar.a;
                if (i10 >= i2) {
                    String str = new String(cArr);
                    $11 = ($10 + 73) % 128;
                    objArr[0] = str;
                    return;
                } else {
                    cArr[i10] = (char) jArr[i10];
                    Object[] objArr5 = {oVar, oVar};
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
                    if (objE4 == null) {
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 2387, MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 18, (char) (TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE4).invoke(null, objArr5);
                }
            }
        }

        public static e valueOf(String str) {
            int i2 = h + 73;
            f = i2 % 128;
            int i3 = i2 % 2;
            e eVar = (e) Enum.valueOf(e.class, str);
            if (i3 == 0) {
                int i4 = 31 / 0;
            }
            return eVar;
        }

        public static e[] values() {
            f = (h + 83) % 128;
            e[] eVarArr = (e[]) a.clone();
            f = (h + 15) % 128;
            return eVarArr;
        }
    }

    @NotNull
    a c(@NotNull String str, @NotNull e eVar, @Nullable String str2, @NotNull Map<String, String> map) throws f;

    @NotNull
    a d(@NotNull String str, @NotNull String str2, @Nullable String str3, @NotNull e eVar, @Nullable String str4, @NotNull Map<String, String> map) throws f;

    @NotNull
    a e(@NotNull String str, @Nullable String str2, @NotNull e eVar, @Nullable String str3) throws f;

    @NotNull
    Function0<a> e(@NotNull String str, @NotNull e eVar) throws f;
}
