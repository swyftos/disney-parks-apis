package com.assaabloy.seos.c.j;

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
import com.assaabloy.seos.access.domain.AccessListObject;
import com.assaabloy.seos.access.domain.SeosTag;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes13.dex */
public final class g {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int a;
    private static long b;
    private static int d;
    private static char[] e;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class c {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static final /* synthetic */ c[] a;
        public static final c b;
        private static int d;
        public static final c e;
        private static int f;
        private static int g;
        private static int h;
        private static int j;
        public final int c;

        /* JADX WARN: Code duplicated, block: B:10:0x0025  */
        /* JADX WARN: Code duplicated, block: B:8:0x001f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002d). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(short r6, int r7, byte r8) {
            /*
                int r6 = r6 * 2
                int r6 = 3 - r6
                int r8 = r8 * 2
                int r8 = r8 + 102
                byte[] r0 = com.assaabloy.seos.c.j.g.c.$$a
                int r7 = r7 * 4
                int r1 = r7 + 1
                byte[] r1 = new byte[r1]
                r2 = 0
                if (r0 != 0) goto L17
                r3 = r0
                r4 = r2
                r0 = r7
                goto L2d
            L17:
                r3 = r2
            L18:
                byte r4 = (byte) r8
                r1[r3] = r4
                int r4 = r3 + 1
                if (r3 != r7) goto L25
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L25:
                int r6 = r6 + 1
                r3 = r0[r6]
                r5 = r0
                r0 = r8
                r8 = r3
                r3 = r5
            L2d:
                int r8 = -r8
                int r8 = r8 + r0
                r0 = r3
                r3 = r4
                goto L18
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.j.g.c.$$c(short, int, byte):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            f = 0;
            g = 1;
            j = 0;
            h = 1;
            b();
            Object[] objArr = new Object[1];
            i(TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 4, true, "\u0002￼\u000f\ufff1￫\u001a", 7 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), (ViewConfiguration.getEdgeSlop() >> 16) + 224, objArr);
            b = new c(((String) objArr[0]).intern(), 0, 6);
            Object[] objArr2 = new Object[1];
            i(TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 3, false, "\ufff1￬\u000f￼\u0002\u001a", TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 6, KeyEvent.getDeadChar(0, 0) + 224, objArr2);
            e = new c(((String) objArr2[0]).intern(), 1, 97);
            a = a();
            int i = g + 109;
            f = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }

        private c(String str, int i, int i2) {
            super(str, i);
            this.c = i2;
        }

        private static /* synthetic */ c[] a() {
            int i = j;
            c[] cVarArr = {b, e};
            int i2 = i + 63;
            h = i2 % 128;
            if (i2 % 2 != 0) {
                return cVarArr;
            }
            throw null;
        }

        static void b() {
            d = -2108220365;
        }

        /* JADX WARN: Code duplicated, block: B:40:0x0169  */
        /* JADX WARN: Code duplicated, block: B:41:0x016a  */
        private static void i(int i, boolean z, String str, int i2, int i3, Object[] objArr) throws Throwable {
            char[] charArray;
            int i4;
            char[] cArr;
            Throwable cause;
            int i5;
            int i10 = $10;
            $11 = (i10 + 123) % 128;
            if (str != null) {
                $11 = (i10 + 29) % 128;
                charArray = str.toCharArray();
            } else {
                charArray = str;
            }
            char[] cArr2 = charArray;
            com.e.b.m mVar = new com.e.b.m();
            char[] cArr3 = new char[i2];
            mVar.d = 0;
            while (true) {
                int i11 = mVar.d;
                if (i11 >= i2) {
                    break;
                }
                char c = cArr2[i11];
                mVar.e = c;
                char c2 = (char) (i3 + c);
                cArr3[i11] = c2;
                try {
                    Object[] objArr2 = {Integer.valueOf(c2), Integer.valueOf(d)};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1799938123);
                    if (objE == null) {
                        int fadingEdgeLength = 1274 - (ViewConfiguration.getFadingEdgeLength() >> 16);
                        int iArgb = 19 - Color.argb(0, 0, 0, 0);
                        char c3 = (char) ((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) - 1);
                        i5 = 224540892;
                        byte b2 = (byte) 0;
                        byte b3 = b2;
                        String str$$c = $$c(b2, b3, b3);
                        Class cls = Integer.TYPE;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(fadingEdgeLength, iArgb, c3, 852698796, false, str$$c, new Class[]{cls, cls});
                    } else {
                        i5 = 224540892;
                    }
                    cArr3[i11] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    Object[] objArr3 = {mVar, mVar};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i5);
                    if (objE2 == null) {
                        byte b4 = (byte) 0;
                        byte b5 = b4;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1161 - Color.green(0), TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 20, (char) (ExpandableListView.getPackedPositionChild(0L) + 4787), -1425669691, false, $$c(b4, b5, (byte) (b5 + 1)), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE2).invoke(null, objArr3);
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
            if (i > 0) {
                mVar.c = i;
                char[] cArr4 = new char[i2];
                System.arraycopy(cArr3, 0, cArr4, 0, i2);
                int i12 = mVar.c;
                System.arraycopy(cArr4, 0, cArr3, i2 - i12, i12);
                int i13 = mVar.c;
                System.arraycopy(cArr4, i13, cArr3, 0, i2 - i13);
            }
            if (z) {
                int i14 = $11 + 59;
                $10 = i14 % 128;
                if (i14 % 2 != 0) {
                    cArr = new char[i2];
                    i4 = 1;
                    mVar.d = 1;
                } else {
                    i4 = 1;
                    cArr = new char[i2];
                    mVar.d = 0;
                }
                while (true) {
                    int i15 = mVar.d;
                    if (i15 >= i2) {
                        break;
                    }
                    cArr[i15] = cArr3[(i2 - i15) - i4];
                    Object[] objArr4 = new Object[2];
                    objArr4[i4] = mVar;
                    objArr4[0] = mVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                    if (objE3 == null) {
                        byte b10 = (byte) 0;
                        byte b11 = b10;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(((Process.getThreadPriority(0) + 20) >> 6) + 1161, 19 - Color.blue(0), (char) (4786 - (ViewConfiguration.getScrollBarSize() >> 8)), -1425669691, false, $$c(b10, b11, (byte) (b11 + 1)), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                }
                cArr3 = cArr;
            }
            objArr[0] = new String(cArr3);
        }

        static void init$0() {
            $$a = new byte[]{123, 37, 23, 109};
            $$b = 131;
        }

        public static c valueOf(String str) {
            int i = j + 95;
            h = i % 128;
            if (i % 2 != 0) {
                return (c) Enum.valueOf(c.class, str);
            }
            Enum.valueOf(c.class, str);
            throw null;
        }

        public static c[] values() {
            int i = j + 93;
            h = i % 128;
            if (i % 2 != 0) {
                return (c[]) a.clone();
            }
            int i2 = 58 / 0;
            return (c[]) a.clone();
        }
    }

    private static String $$c(short s, short s2, short s3) {
        int i = 4 - (s * 3);
        byte[] bArr = $$a;
        int i2 = s2 * 2;
        int i3 = s3 + 110;
        byte[] bArr2 = new byte[1 - i2];
        int i4 = 0 - i2;
        int i5 = -1;
        if (bArr == null) {
            i3 += i4;
            i++;
        }
        while (true) {
            i5++;
            bArr2[i5] = (byte) i3;
            if (i5 == i4) {
                return new String(bArr2, 0);
            }
            i3 += bArr[i];
            i++;
        }
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        a = 0;
        d = 1;
        e = new char[]{62592, 30609, 62155, 32017, 63511, 25747, 59337, 25093, 60738, 27016, 54472, 22319, 53867, 24232, 55796, 17444, 51066, 17313, 52967, 18788, 46180, 12461, 45968, 16085, 47386, 9304, 41109, 9100, 44573, 10575, 38292, 4309, 37642, 7788, 39612, 1511, 32887, 883, 36792, 2812, 29987, 61539, 31919, 65416, 31446, 58649, 24660, 60548, 28634, 59905, 21831, 53700, 23760, 57099, 23145, 50864, 16827, 52273, 20349, 52131, 14061, 45355, 15465, 47328, 15336, 42715, 8448, 44052, 10394, 43987, 5657, 37195, 7555, 39119, 6927, 34427, 767, 36334, 2100, 35703, 63475, 62691, 30606, 62172, 32006, 63578, 25755, 59358, 25115, 60738, 27017, 54479};
        b = 912211439515695102L;
    }

    public static void b(com.assaabloy.seos.c.g gVar, c cVar) throws Throwable {
        a = (d + 61) % 128;
        if (d(gVar, cVar)) {
            int i = d + 125;
            a = i % 128;
            if (i % 2 != 0) {
                int i2 = 94 / 0;
                return;
            }
            return;
        }
        StringBuilder sb = new StringBuilder();
        Object[] objArr = new Object[1];
        c(81 - (ViewConfiguration.getScrollDefaultDelay() >> 16), (char) (ViewConfiguration.getScrollBarSize() >> 8), KeyEvent.getDeadChar(0, 0), objArr);
        sb.append(((String) objArr[0]).intern());
        sb.append(Integer.toHexString(cVar.c));
        Object[] objArr2 = new Object[1];
        c((ViewConfiguration.getScrollDefaultDelay() >> 16) + 11, (char) TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), (ViewConfiguration.getPressedStateDuration() >> 16) + 81, objArr2);
        sb.append(((String) objArr2[0]).intern());
        throw x.d(sb.toString());
    }

    /* JADX WARN: Code duplicated, block: B:35:0x016f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0170  */
    private static void c(int i, char c2, int i2, Object[] objArr) throws Throwable {
        Throwable cause;
        int i3;
        char c3;
        com.e.b.o oVar = new com.e.b.o();
        long[] jArr = new long[i];
        oVar.a = 0;
        $10 = ($11 + 51) % 128;
        while (true) {
            int i4 = oVar.a;
            if (i4 >= i) {
                break;
            }
            $10 = ($11 + 119) % 128;
            try {
                Object[] objArr2 = {Integer.valueOf(e[i2 + i4])};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-862709795);
                Class cls = Integer.TYPE;
                if (objE == null) {
                    byte b2 = (byte) 0;
                    i3 = -171558535;
                    byte b3 = b2;
                    c3 = 1;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(1217 - View.combineMeasuredStates(0, 0), View.MeasureSpec.getMode(0) + 19, (char) Drawable.resolveOpacity(0, 0), 1794125508, false, $$c(b2, b3, b3), new Class[]{cls});
                } else {
                    i3 = -171558535;
                    c3 = 1;
                }
                Long l = (Long) ((Method) objE).invoke(null, objArr2);
                l.longValue();
                long j = i4;
                long j2 = b;
                Object[] objArr3 = new Object[4];
                objArr3[3] = Integer.valueOf(c2);
                objArr3[2] = Long.valueOf(j2);
                objArr3[c3] = Long.valueOf(j);
                objArr3[0] = l;
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1318219869);
                if (objE2 == null) {
                    int edgeSlop = 2099 - (ViewConfiguration.getEdgeSlop() >> 16);
                    int scrollBarSize = 19 - (ViewConfiguration.getScrollBarSize() >> 8);
                    char defaultSize = (char) (View.getDefaultSize(0, 0) + 60986);
                    byte b4 = (byte) 0;
                    byte b5 = b4;
                    String str$$c = $$c(b4, b5, (byte) (b5 + 1));
                    Class cls2 = Long.TYPE;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(edgeSlop, scrollBarSize, defaultSize, -386512572, false, str$$c, new Class[]{cls2, cls2, cls2, cls});
                }
                jArr[i4] = ((Long) ((Method) objE2).invoke(null, objArr3)).longValue();
                Object[] objArr4 = new Object[2];
                objArr4[c3] = oVar;
                objArr4[0] = oVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(i3);
                if (objE3 == null) {
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(Gravity.getAbsoluteGravity(0, 0) + 2386, Gravity.getAbsoluteGravity(0, 0) + 17, (char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 4678), 1403125856, false, "m", new Class[]{Object.class, Object.class});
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
        char[] cArr = new char[i];
        oVar.a = 0;
        while (true) {
            int i5 = oVar.a;
            if (i5 >= i) {
                objArr[0] = new String(cArr);
                return;
            }
            $10 = ($11 + 69) % 128;
            cArr[i5] = (char) jArr[i5];
            Object[] objArr5 = {oVar, oVar};
            Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
            if (objE4 == null) {
                objE4 = com.assaabloy.mobilekeys.api.internal.e.a(Color.green(0) + 2386, (ViewConfiguration.getDoubleTapTimeout() >> 16) + 17, (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 4680), 1403125856, false, "m", new Class[]{Object.class, Object.class});
            }
            ((Method) objE4).invoke(null, objArr5);
        }
    }

    private static boolean d(com.assaabloy.seos.c.g gVar, c cVar) {
        if (!gVar.g().b()) {
            d = (a + 67) % 128;
            if (!gVar.q()) {
                return false;
            }
        }
        if (!com.assaabloy.seos.c.b.d.b(gVar, gVar.p(), new SeosTag(cVar.c), AccessListObject.AccessType.PUT)) {
            return false;
        }
        d = (a + 83) % 128;
        return true;
    }

    static void init$0() {
        $$a = new byte[]{102, -23, -93, -18};
        $$b = 119;
    }
}
