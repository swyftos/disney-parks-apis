package com.assaabloy.seos.c.g;

import android.graphics.Color;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.seos.access.apdu.ApduResult;
import com.assaabloy.seos.access.apdu.StatusWord;
import com.assaabloy.seos.c.j.f;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.o;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Random;

/* JADX INFO: loaded from: classes13.dex */
public class e {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10;
    private static int $11;
    private static int a;
    private static long c;
    private static char[] d;
    private static int g;
    private final com.assaabloy.seos.c.g b;
    private final C0114e e;

    /* JADX INFO: renamed from: com.assaabloy.seos.c.g.e$e, reason: collision with other inner class name */
    public static class C0114e {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$d = 0;
        private static int $10;
        private static int $11;
        private static long c;
        private static char[] e;
        private static int h;
        private static int i;
        private ByteArrayInputStream a;
        private final int b;
        private StatusWord d;

        /* JADX WARN: Code duplicated, block: B:10:0x0024  */
        /* JADX WARN: Code duplicated, block: B:8:0x001e  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002b). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$e(short r7, int r8, short r9) {
            /*
                int r7 = r7 * 2
                int r7 = 1 - r7
                int r8 = r8 + 4
                byte[] r0 = com.assaabloy.seos.c.g.e.C0114e.$$c
                int r9 = 111 - r9
                byte[] r1 = new byte[r7]
                r2 = 0
                if (r0 != 0) goto L14
                r3 = r0
                r4 = r2
                r0 = r9
                r9 = r8
                goto L2b
            L14:
                r3 = r2
            L15:
                int r8 = r8 + 1
                int r4 = r3 + 1
                byte r5 = (byte) r9
                r1[r3] = r5
                if (r4 != r7) goto L24
                java.lang.String r7 = new java.lang.String
                r7.<init>(r1, r2)
                return r7
            L24:
                r3 = r0[r8]
                r6 = r9
                r9 = r8
                r8 = r3
                r3 = r0
                r0 = r6
            L2b:
                int r8 = r8 + r0
                r0 = r9
                r9 = r8
                r8 = r0
                r0 = r3
                r3 = r4
                goto L15
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.g.e.C0114e.$$e(short, int, short):java.lang.String");
        }

        static {
            init$1();
            $10 = 0;
            $11 = 1;
            init$0();
            h = 0;
            i = 1;
            e = new char[]{25087, 41418, 57740, 8574, 24904, 41224, 57579, 8376, 24715, 41027, 57347, 9212, 25548, 41883, 58209, 9012, 25362, 41708, 58044, 62644, 13453, 29940, 46138, 62486, 13382, 30142, 46540, 62932, 13590, 30033, 46755, 63125, 14037, 30262, 46693, 63062, 14254, 62626, 13442, 29945, 46140, 62480, 13377, 30141, 46500, 62932, 13591, 30011, 46722, 63122, 14018, 30244, 46693, 62700, 13471, 29924, 46141, 62544, 13379, 30140, 46584, 62933, 13569, 30073, 46825, 63123, 14021, 30259, 46711, 63060, 14323, 30713, 47052, 63246, 14203, 28832, 45204, 61644, 12411, 28774, 45123, 61845, 12770, 28964, 45340, 61783, 12947, 29321, 45788, 62014, 12907, 29276, 45976, 34448, 18110, 1744, 17984, 34352, 50755, 1677, 18096, 34475, 50950, 1887, 18276, 34791, 51154, 1039, 17449, 33890, 50328, 1218, 17584, 34070, 50517, 1376, 17826, 34263, 49664, 521, 16994, 33430, 49864, 760, 17191, 33625, 50057, 62706, 33660, 17167, 884, 50093, 33728, 17363, 556, 49768, 33349, 17041, 745, 49529, 33027, 16725, 419, 49639, 33220, 16483, 'i', 49244, 32926, 16619, 1840, 50948, 34652, 18411, 2017, 51156, 34326, 18019, 1720, 50828, 34516, 17667, 1282, 50512};
            c = 3059119475089159404L;
        }

        public C0114e(int i2) {
            this.b = i2;
        }

        /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
            java.util.NoSuchElementException
            	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
            	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
            	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
            	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
            	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
            */
        public static java.lang.Object[] a(int r28, int r29) {
            /*
                Method dump skipped, instruction units count: 1437
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.g.e.C0114e.a(int, int):java.lang.Object[]");
        }

        /* JADX WARN: Code duplicated, block: B:53:0x0290  */
        /* JADX WARN: Code duplicated, block: B:54:0x0291  */
        private static void f(int i2, char c2, int i3, Object[] objArr) throws Throwable {
            Throwable cause;
            char c3;
            int i4;
            char c4;
            o oVar = new o();
            long[] jArr = new long[i2];
            int i5 = 0;
            oVar.a = 0;
            $10 = ($11 + 31) % 128;
            while (true) {
                int i10 = oVar.a;
                if (i10 >= i2) {
                    break;
                }
                int i11 = $11 + 93;
                $10 = i11 % 128;
                int i12 = i11 % 2;
                Class cls = Long.TYPE;
                Class cls2 = Integer.TYPE;
                if (i12 != 0) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(e[i3 * i10])};
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-862709795);
                        if (objE == null) {
                            c3 = 1;
                            i4 = 1318219869;
                            byte b = (byte) i5;
                            c4 = 3;
                            byte b2 = (byte) (b - 1);
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(1217 - View.resolveSizeAndState(i5, i5, i5), 18 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING), (char) (1 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))), 1794125508, false, $$e(b, b2, (byte) (-b2)), new Class[]{cls2});
                        } else {
                            c3 = 1;
                            i4 = 1318219869;
                            c4 = 3;
                        }
                        Long l = (Long) ((Method) objE).invoke(null, objArr2);
                        l.longValue();
                        long j = i10;
                        long j2 = c;
                        Object[] objArr3 = new Object[4];
                        objArr3[c4] = Integer.valueOf(c2);
                        objArr3[r8] = Long.valueOf(j2);
                        objArr3[c3] = Long.valueOf(j);
                        objArr3[i5] = l;
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i4);
                        if (objE2 == null) {
                            byte b3 = (byte) i5;
                            byte b4 = (byte) (b3 - 1);
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a((Process.myPid() >> 22) + 2099, 19 - ExpandableListView.getPackedPositionType(0L), (char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 60985), -386512572, false, $$e(b3, b4, (byte) (b4 + 1)), new Class[]{cls, cls, cls, cls2});
                        }
                        jArr[i10] = ((Long) ((Method) objE2).invoke(null, objArr3)).longValue();
                        Object[] objArr4 = new Object[2];
                        objArr4[c3] = oVar;
                        objArr4[i5] = oVar;
                        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
                        if (objE3 == null) {
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(2386 - ExpandableListView.getPackedPositionGroup(0L), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 17, (char) (ExpandableListView.getPackedPositionType(0L) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                        }
                        ((Method) objE3).invoke(null, objArr4);
                    } catch (Throwable th2) {
                        cause = th2.getCause();
                        if (cause != null) {
                            throw th2;
                        }
                        throw cause;
                    }
                } else {
                    Object[] objArr5 = {Integer.valueOf(e[i3 + i10])};
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-862709795);
                    if (objE4 == null) {
                        byte b5 = (byte) i5;
                        byte b10 = (byte) (b5 - 1);
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 1216, (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 19, (char) (ViewConfiguration.getFadingEdgeLength() >> 16), 1794125508, false, $$e(b5, b10, (byte) (-b10)), new Class[]{cls2});
                    }
                    Long l2 = (Long) ((Method) objE4).invoke(null, objArr5);
                    l2.longValue();
                    long j3 = i10;
                    long j4 = c;
                    Object[] objArr6 = new Object[4];
                    objArr6[3] = Integer.valueOf(c2);
                    objArr6[2] = Long.valueOf(j4);
                    objArr6[1] = Long.valueOf(j3);
                    objArr6[i5] = l2;
                    Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1318219869);
                    if (objE5 == null) {
                        byte b11 = (byte) i5;
                        byte b12 = (byte) (b11 - 1);
                        objE5 = com.assaabloy.mobilekeys.api.internal.e.a(2099 - Color.green(i5), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 19, (char) (60986 - (Process.myTid() >> 22)), -386512572, false, $$e(b11, b12, (byte) (b12 + 1)), new Class[]{cls, cls, cls, cls2});
                    }
                    jArr[i10] = ((Long) ((Method) objE5).invoke(null, objArr6)).longValue();
                    Object[] objArr7 = {oVar, oVar};
                    Object objE6 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
                    if (objE6 == null) {
                        objE6 = com.assaabloy.mobilekeys.api.internal.e.a(2386 - View.resolveSize(0, 0), 17 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (char) (View.MeasureSpec.getMode(0) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE6).invoke(null, objArr7);
                }
                i5 = 0;
                cause = th2.getCause();
                if (cause != null) {
                    throw th2;
                }
                throw cause;
            }
            char[] cArr = new char[i2];
            oVar.a = 0;
            while (true) {
                int i13 = oVar.a;
                if (i13 >= i2) {
                    break;
                }
                cArr[i13] = (char) jArr[i13];
                Object[] objArr8 = {oVar, oVar};
                Object objE7 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
                if (objE7 == null) {
                    objE7 = com.assaabloy.mobilekeys.api.internal.e.a(View.MeasureSpec.getMode(0) + 2386, (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 16, (char) (4679 - (ViewConfiguration.getScrollBarSize() >> 8)), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                }
                ((Method) objE7).invoke(null, objArr8);
            }
            String str = new String(cArr);
            int i14 = $11 + 45;
            $10 = i14 % 128;
            if (i14 % 2 != 0) {
                throw null;
            }
            objArr[0] = str;
        }

        /* JADX WARN: Code duplicated, block: B:10:0x002c  */
        /* JADX WARN: Code duplicated, block: B:8:0x0024  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002c -> B:11:0x0030). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x002c
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static void g(int r5, short r6, short r7, java.lang.Object[] r8) {
            /*
                int r6 = r6 * 3
                int r6 = 3 - r6
                int r5 = r5 * 3
                int r5 = r5 + 99
                int r7 = r7 * 4
                int r0 = 1 - r7
                byte[] r1 = com.assaabloy.seos.c.g.e.C0114e.$$a
                byte[] r0 = new byte[r0]
                r2 = 0
                int r7 = 0 - r7
                if (r1 != 0) goto L19
                r5 = r6
                r3 = r7
                r4 = r2
                goto L30
            L19:
                r3 = r6
                r6 = r5
                r5 = r3
                r3 = r2
            L1d:
                byte r4 = (byte) r6
                r0[r3] = r4
                int r4 = r3 + 1
                if (r3 != r7) goto L2c
                java.lang.String r5 = new java.lang.String
                r5.<init>(r0, r2)
                r8[r2] = r5
                return
            L2c:
                int r5 = r5 + 1
                r3 = r1[r5]
            L30:
                int r6 = r6 + r3
                r3 = r4
                goto L1d
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.g.e.C0114e.g(int, short, short, java.lang.Object[]):void");
        }

        static void init$0() {
            $$a = new byte[]{88, -35, 81, 42};
            $$b = 169;
        }

        static void init$1() {
            $$c = new byte[]{68, -28, -128, 79};
            $$d = 36;
        }

        final ApduResult d(int i2) throws IOException {
            StatusWord statusWordBytesRemaining;
            if (i2 == 0) {
                int i3 = h + 101;
                i = i3 % 128;
                if (i3 % 2 == 0) {
                    this.a.available();
                    throw null;
                }
                if (this.a.available() > 0) {
                    this.a.reset();
                    return new ApduResult(this.d, f.c);
                }
            }
            int iMin = Math.min(this.a.available(), Math.min(this.b, i2));
            byte[] bArr = new byte[iMin];
            this.a.read(bArr, 0, iMin);
            if (this.a.available() > 0) {
                statusWordBytesRemaining = StatusWord.bytesRemaining((byte) Math.min(this.a.available(), this.b));
                h = (i + 93) % 128;
            } else {
                statusWordBytesRemaining = this.d;
            }
            return new ApduResult(statusWordBytesRemaining, bArr);
        }

        final void e(StatusWord statusWord, byte[] bArr) {
            this.d = statusWord;
            this.a = new ByteArrayInputStream(bArr);
            int i2 = h + 101;
            i = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
        }
    }

    private static String $$e(int i, int i2, short s) {
        int i3 = 111 - s;
        int i4 = 4 - (i2 * 3);
        byte[] bArr = $$c;
        int i5 = i * 4;
        byte[] bArr2 = new byte[i5 + 1];
        int i10 = -1;
        if (bArr == null) {
            i3 = (-i4) + i5;
            i4++;
            bArr = bArr;
            i10 = -1;
        }
        while (true) {
            int i11 = i10 + 1;
            bArr2[i11] = (byte) i3;
            if (i11 == i5) {
                return new String(bArr2, 0);
            }
            int i12 = i3;
            byte[] bArr3 = bArr;
            i3 = (-bArr[i4]) + i12;
            i4++;
            bArr = bArr3;
            i10 = i11;
        }
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        a = 0;
        g = 1;
        d = new char[]{62634, 23374, 43899, 64348, 19289, 39744, 60240, 15190, 35670, 56159, 11116, 31558, 52037, 6987, 27458, 47938, 2903, 23416, 43899, 62644, 23388, 43862, 64333, 19282, 39771, 60240, 15223, 35676, 56159, 11115, 31564, 52041, 6992, 27456, 47942, 2886, 23407, 62626, 23379, 43867, 64331, 19284, 39772, 60243, 15135, 35676, 56158, 11009, 31597, 52046, 6983, 27474, 47942, 56431, 29645, 33733, 54217, 25495, 46045, 50129, 5056, 41950, 62411, 960, 21381, 58316, 13251, 17350, 37847, 9159, 29617, 33768, 54248, 25593, 46069, 50173, 5116, 41975, 62369, 1007, 21503, 58362, 13300, 17377, 37868, 9204, 29601, 33672, 54152, 25497, 45973, 50065, 4992, 62637, 23378, 43855, 62700, 23373, 43853, 64342, 19288, 39706, 60228, 15176, 35648, 56066, 11076, 31564, 52057, 6987, 27458, 47949, 2828, 23419, 43883, 64363, 19322, 39798, 60274, 15182, 35702, 56163, 11118, 31595, 52071, 7008, 27491, 36888, 62700, 23374, 43846, 64330, 19220, 39774, 60242, 15171, 35677, 56136, 11075, 31494, 52047, 6976, 27461, 47956, 2884, 23346, 43883, 64363, 19322, 39798, 60286, 15231, 35700, 56098, 11131, 31611, 52074, 7014, 27502, 47983, 2916, 23330, 43792, 64279};
        c = -4114991020954461379L;
    }

    public e(com.assaabloy.seos.c.g gVar, int i) {
        this.b = gVar;
        this.e = new C0114e(i);
    }

    /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
        java.util.NoSuchElementException
        	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
        	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
        	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
        	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
        	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
        */
    public static java.lang.Object[] d(int r37, int r38) {
        /*
            Method dump skipped, instruction units count: 1407
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.g.e.d(int, int):java.lang.Object[]");
    }

    /* JADX WARN: Code duplicated, block: B:53:0x028a  */
    /* JADX WARN: Code duplicated, block: B:54:0x028b  */
    private static void f(int i, char c2, int i2, Object[] objArr) throws Throwable {
        Throwable cause;
        int i3;
        int i4;
        char c3;
        o oVar = new o();
        long[] jArr = new long[i];
        int i5 = 0;
        oVar.a = 0;
        $10 = ($11 + 117) % 128;
        while (true) {
            int i10 = oVar.a;
            if (i10 >= i) {
                break;
            }
            int i11 = $10 + 63;
            $11 = i11 % 128;
            int i12 = i11 % 2;
            Class cls = Long.TYPE;
            Class cls2 = Integer.TYPE;
            if (i12 == 0) {
                try {
                    Object[] objArr2 = {Integer.valueOf(d[i2 << i10])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-862709795);
                    if (objE == null) {
                        i3 = 60986;
                        i4 = 1318219869;
                        byte b = (byte) i5;
                        c3 = 3;
                        byte b2 = b;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(Color.alpha(i5) + 1217, (ViewConfiguration.getKeyRepeatDelay() >> 16) + 19, (char) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) - 1), 1794125508, false, $$e(b, b2, (byte) (b2 + 1)), new Class[]{cls2});
                    } else {
                        i3 = 60986;
                        i4 = 1318219869;
                        c3 = 3;
                    }
                    Long l = (Long) ((Method) objE).invoke(null, objArr2);
                    l.longValue();
                    long j = i10;
                    long j2 = c;
                    Object[] objArr3 = new Object[4];
                    objArr3[c3] = Integer.valueOf(c2);
                    objArr3[r8] = Long.valueOf(j2);
                    objArr3[1] = Long.valueOf(j);
                    objArr3[i5] = l;
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i4);
                    if (objE2 == null) {
                        byte b3 = (byte) i5;
                        byte b4 = b3;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(2100 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), 19 - (ViewConfiguration.getJumpTapTimeout() >> 16), (char) (i3 - View.MeasureSpec.getSize(i5)), -386512572, false, $$e(b3, b4, b4), new Class[]{cls, cls, cls, cls2});
                    }
                    jArr[i10] = ((Long) ((Method) objE2).invoke(null, objArr3)).longValue();
                    Object[] objArr4 = new Object[2];
                    objArr4[1] = oVar;
                    objArr4[i5] = oVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
                    if (objE3 == null) {
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(View.getDefaultSize(i5, i5) + 2386, (ViewConfiguration.getFadingEdgeLength() >> 16) + 17, (char) ((ViewConfiguration.getJumpTapTimeout() >> 16) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                } catch (Throwable th2) {
                    cause = th2.getCause();
                    if (cause != null) {
                        throw th2;
                    }
                    throw cause;
                }
            } else {
                Object[] objArr5 = {Integer.valueOf(d[i2 + i10])};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-862709795);
                if (objE4 == null) {
                    byte b5 = (byte) i5;
                    byte b10 = b5;
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(1217 - (CdmaCellLocation.convertQuartSecToDecDegrees(i5) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(i5) == 0.0d ? 0 : -1)), Gravity.getAbsoluteGravity(i5, i5) + 19, (char) (1 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), 1794125508, false, $$e(b5, b10, (byte) (b10 + 1)), new Class[]{cls2});
                }
                Long l2 = (Long) ((Method) objE4).invoke(null, objArr5);
                l2.longValue();
                long j3 = i10;
                long j4 = c;
                Object[] objArr6 = new Object[4];
                objArr6[3] = Integer.valueOf(c2);
                objArr6[2] = Long.valueOf(j4);
                objArr6[1] = Long.valueOf(j3);
                objArr6[i5] = l2;
                Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1318219869);
                if (objE5 == null) {
                    byte b11 = (byte) i5;
                    byte b12 = b11;
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 2100, 19 - KeyEvent.normalizeMetaState(i5), (char) (60986 - (ViewConfiguration.getLongPressTimeout() >> 16)), -386512572, false, $$e(b11, b12, b12), new Class[]{cls, cls, cls, cls2});
                }
                jArr[i10] = ((Long) ((Method) objE5).invoke(null, objArr6)).longValue();
                Object[] objArr7 = {oVar, oVar};
                Object objE6 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
                if (objE6 == null) {
                    objE6 = com.assaabloy.mobilekeys.api.internal.e.a((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 2385, 16 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0), (char) ((ViewConfiguration.getTapTimeout() >> 16) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                }
                ((Method) objE6).invoke(null, objArr7);
            }
            i5 = 0;
            cause = th2.getCause();
            if (cause != null) {
                throw th2;
            }
            throw cause;
        }
        char[] cArr = new char[i];
        oVar.a = 0;
        while (true) {
            int i13 = oVar.a;
            if (i13 >= i) {
                objArr[0] = new String(cArr);
                return;
            }
            cArr[i13] = (char) jArr[i13];
            Object[] objArr8 = {oVar, oVar};
            Object objE7 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
            if (objE7 == null) {
                objE7 = com.assaabloy.mobilekeys.api.internal.e.a(2386 - (KeyEvent.getMaxKeyCode() >> 16), Color.alpha(0) + 17, (char) (4679 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0)), 1403125856, false, "m", new Class[]{Object.class, Object.class});
            }
            ((Method) objE7).invoke(null, objArr8);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0027  */
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0027
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void h(short r6, int r7, byte r8, java.lang.Object[] r9) {
        /*
            int r6 = r6 * 3
            int r0 = r6 + 1
            int r7 = r7 * 2
            int r7 = 99 - r7
            byte[] r1 = com.assaabloy.seos.c.g.e.$$a
            int r8 = r8 + 4
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L15
            r3 = r6
            r7 = r8
            r4 = r2
            goto L2c
        L15:
            r3 = r2
        L16:
            int r8 = r8 + 1
            byte r4 = (byte) r7
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r6) goto L27
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            r9[r2] = r6
            return
        L27:
            r3 = r1[r8]
            r5 = r8
            r8 = r7
            r7 = r5
        L2c:
            int r8 = r8 + r3
            r3 = r8
            r8 = r7
            r7 = r3
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.g.e.h(short, int, byte, java.lang.Object[]):void");
    }

    static void init$0() {
        $$a = new byte[]{17, -77, 27, -122};
        $$b = 153;
    }

    static void init$1() {
        $$c = new byte[]{19, -56, 36, 117};
        $$d = 105;
    }

    public final ApduResult b(a aVar, boolean z, int i) {
        int i2 = a;
        g = (i2 + 25) % 128;
        if (!(aVar instanceof b)) {
            int i3 = i2 + 99;
            g = i3 % 128;
            if (i3 % 2 == 0) {
                d dVarB = aVar.b(this.b, z);
                C0114e c0114e = this.e;
                int id = (int) Thread.currentThread().getId();
                int iMyUid = Process.myUid();
                int i4 = (int) Runtime.getRuntime().totalMemory();
                int elapsedCpuTime = (int) Process.getElapsedCpuTime();
                int startUptimeMillis = (int) Process.getStartUptimeMillis();
                int i5 = (int) Runtime.getRuntime().totalMemory();
                c0114e.e((StatusWord) d.b(Process.myUid(), id, i4, -159042524, iMyUid, 159042524, new Object[]{dVarB}), (byte[]) d.b(new Random().nextInt(), elapsedCpuTime, i5, 760096914, startUptimeMillis, -760096913, new Object[]{dVarB}));
                int i10 = 49 / 0;
            } else {
                d dVarB2 = aVar.b(this.b, z);
                C0114e c0114e2 = this.e;
                int id2 = (int) Thread.currentThread().getId();
                int iMyUid2 = Process.myUid();
                int i11 = (int) Runtime.getRuntime().totalMemory();
                int elapsedCpuTime2 = (int) Process.getElapsedCpuTime();
                int startUptimeMillis2 = (int) Process.getStartUptimeMillis();
                int i12 = (int) Runtime.getRuntime().totalMemory();
                c0114e2.e((StatusWord) d.b(Process.myUid(), id2, i11, -159042524, iMyUid2, 159042524, new Object[]{dVarB2}), (byte[]) d.b(new Random().nextInt(), elapsedCpuTime2, i12, 760096914, startUptimeMillis2, -760096913, new Object[]{dVarB2}));
            }
        }
        return this.e.d(i);
    }
}
