package com.assaabloy.mobilekeys.api.ble.b.a.d.d;

import android.graphics.Color;
import android.graphics.ImageFormat;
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
import com.assaabloy.mobilekeys.common.tools.ArrayUtils;
import com.assaabloy.mobilekeys.common.tools.ByteUtils;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.j;
import com.e.b.m;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes13.dex */
public final class c {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int c;
    private static int f;
    private static int g;
    private int d = 0;
    private b b = b.c;
    private e.b a = null;
    private byte[] e = new byte[0];

    /* JADX INFO: renamed from: com.assaabloy.mobilekeys.api.ble.b.a.d.d.c$4, reason: invalid class name */
    static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] d;

        static {
            int[] iArr = new int[e.b.values().length];
            d = iArr;
            try {
                iArr[e.b.a.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                d[e.b.e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                d[e.b.c.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                d[e.b.d.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    static final class b {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static final /* synthetic */ b[] a;
        private static int b;
        public static final b c;
        public static final b d;
        private static long e;
        private static int f;
        private static int i;
        private static int j;

        /* JADX WARN: Code duplicated, block: B:10:0x0025  */
        /* JADX WARN: Code duplicated, block: B:8:0x001f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002f). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(int r6, byte r7, int r8) {
            /*
                int r6 = r6 * 3
                int r0 = 1 - r6
                int r7 = r7 * 57
                int r7 = 122 - r7
                int r8 = r8 * 2
                int r8 = r8 + 4
                byte[] r1 = com.assaabloy.mobilekeys.api.ble.b.a.d.d.c.b.$$a
                byte[] r0 = new byte[r0]
                r2 = 0
                int r6 = 0 - r6
                if (r1 != 0) goto L19
                r3 = r1
                r4 = r2
                r1 = r8
                goto L2f
            L19:
                r3 = r2
            L1a:
                byte r4 = (byte) r7
                r0[r3] = r4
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
                int r7 = r7 + r8
                int r8 = r1 + 1
                r1 = r3
                r3 = r4
                goto L1a
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.a.d.d.c.b.$$c(int, byte, int):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            j = 0;
            f = 1;
            b = 0;
            i = 1;
            c();
            Object[] objArr = new Object[1];
            g("䰍\ueec0\u0992ꑓ윅", 41670 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), objArr);
            c = new b(((String) objArr[0]).intern(), 0);
            Object[] objArr2 = new Object[1];
            g("䰘膡흱┺竡䢼鹹\uec1c⇞瞜", 52668 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), objArr2);
            d = new b(((String) objArr2[0]).intern(), 1);
            a = e();
            j = (f + 73) % 128;
        }

        private b(String str, int i2) {
            super(str, i2);
        }

        static void c() {
            e = 3774019465457712029L;
        }

        private static /* synthetic */ b[] e() {
            int i2 = i + 3;
            b = i2 % 128;
            return i2 % 2 != 0 ? new b[]{c, d} : new b[]{c, d};
        }

        /* JADX WARN: Code duplicated, block: B:46:0x0205  */
        /* JADX WARN: Code duplicated, block: B:47:0x0206  */
        private static void g(String str, int i2, Object[] objArr) throws Throwable {
            char[] charArray;
            Throwable cause;
            long j2;
            $10 = ($11 + 89) % 128;
            if (str != null) {
                charArray = str.toCharArray();
                $11 = ($10 + 13) % 128;
            } else {
                charArray = str;
            }
            char[] cArr = charArray;
            j jVar = new j();
            jVar.c = i2;
            int length = cArr.length;
            long[] jArr = new long[length];
            int i3 = 0;
            jVar.d = 0;
            $10 = ($11 + 97) % 128;
            while (true) {
                int i4 = jVar.d;
                if (i4 >= cArr.length) {
                    break;
                }
                int i5 = $11 + 41;
                $10 = i5 % 128;
                int i10 = i5 % 2;
                Class cls = Integer.TYPE;
                if (i10 != 0) {
                    char c2 = cArr[i4];
                    try {
                        Object[] objArr2 = new Object[3];
                        objArr2[2] = jVar;
                        objArr2[1] = jVar;
                        objArr2[i3] = Integer.valueOf(c2);
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1881854752);
                        if (objE == null) {
                            int tapTimeout = (ViewConfiguration.getTapTimeout() >> 16) + 1236;
                            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i3, i3) + 19;
                            char edgeSlop = (char) (ViewConfiguration.getEdgeSlop() >> 16);
                            j2 = -7096014240360990763L;
                            byte b2 = $$a[i3];
                            byte b3 = b2;
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(tapTimeout, iMakeMeasureSpec, edgeSlop, 699471353, false, $$c(b2, b3, b3), new Class[]{cls, Object.class, Object.class});
                        } else {
                            j2 = -7096014240360990763L;
                        }
                        jArr[i4] = ((Long) ((Method) objE).invoke(null, objArr2)).longValue() + (e * j2);
                        Object[] objArr3 = new Object[2];
                        objArr3[1] = jVar;
                        objArr3[i3] = jVar;
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1500649909);
                        if (objE2 == null) {
                            int iIndexOf = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 976;
                            int i11 = i3;
                            int absoluteGravity = 19 - Gravity.getAbsoluteGravity(i11, i11);
                            char pressedStateDuration = (char) ((ViewConfiguration.getPressedStateDuration() >> 16) + 8784);
                            byte b4 = $$a[i11];
                            byte b5 = b4;
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf, absoluteGravity, pressedStateDuration, 15327058, false, $$c(b5, (byte) (b5 + 1), b4), new Class[]{Object.class, Object.class});
                        }
                        ((Method) objE2).invoke(null, objArr3);
                    } catch (Throwable th2) {
                        cause = th2.getCause();
                        if (cause != null) {
                            throw th2;
                        }
                        throw cause;
                    }
                } else {
                    Object[] objArr4 = {Integer.valueOf(cArr[i4]), jVar, jVar};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1881854752);
                    if (objE3 == null) {
                        int scrollBarSize = (ViewConfiguration.getScrollBarSize() >> 8) + 1236;
                        int iArgb = Color.argb(0, 0, 0, 0) + 19;
                        char cIndexOf = (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING);
                        byte b10 = $$a[0];
                        byte b11 = b10;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(scrollBarSize, iArgb, cIndexOf, 699471353, false, $$c(b10, b11, b11), new Class[]{cls, Object.class, Object.class});
                    }
                    jArr[i4] = ((Long) ((Method) objE3).invoke(null, objArr4)).longValue() ^ (e ^ (-7096014240360990763L));
                    Object[] objArr5 = {jVar, jVar};
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-1500649909);
                    if (objE4 == null) {
                        int edgeSlop2 = 976 - (ViewConfiguration.getEdgeSlop() >> 16);
                        int tapTimeout2 = 19 - (ViewConfiguration.getTapTimeout() >> 16);
                        char absoluteGravity2 = (char) (8784 - Gravity.getAbsoluteGravity(0, 0));
                        byte b12 = $$a[0];
                        byte b13 = b12;
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(edgeSlop2, tapTimeout2, absoluteGravity2, 15327058, false, $$c(b13, (byte) (b13 + 1), b12), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE4).invoke(null, objArr5);
                }
                i3 = 0;
                cause = th2.getCause();
                if (cause != null) {
                    throw th2;
                }
                throw cause;
            }
            char[] cArr2 = new char[length];
            jVar.d = 0;
            while (true) {
                int i12 = jVar.d;
                if (i12 >= cArr.length) {
                    objArr[0] = new String(cArr2);
                    return;
                }
                cArr2[i12] = (char) jArr[i12];
                Object[] objArr6 = {jVar, jVar};
                Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-1500649909);
                if (objE5 == null) {
                    int i13 = (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 975;
                    int scrollBarSize2 = (ViewConfiguration.getScrollBarSize() >> 8) + 19;
                    char packedPositionType = (char) (ExpandableListView.getPackedPositionType(0L) + 8784);
                    byte b14 = $$a[0];
                    byte b15 = b14;
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(i13, scrollBarSize2, packedPositionType, 15327058, false, $$c(b15, (byte) (b15 + 1), b14), new Class[]{Object.class, Object.class});
                }
                ((Method) objE5).invoke(null, objArr6);
            }
        }

        static void init$0() {
            $$a = new byte[]{0, -12, -24, SeosApduFactory.INS_PUT_DATA};
            $$b = 41;
        }

        public static b valueOf(String str) {
            b = (i + 53) % 128;
            b bVar = (b) Enum.valueOf(b.class, str);
            b = (i + 55) % 128;
            return bVar;
        }

        public static b[] values() {
            b = (i + 49) % 128;
            b[] bVarArr = (b[]) a.clone();
            i = (b + 85) % 128;
            return bVarArr;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x0027). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(short r5, short r6, byte r7) {
        /*
            int r5 = r5 * 2
            int r5 = 104 - r5
            int r7 = r7 * 3
            int r7 = 4 - r7
            int r6 = r6 * 2
            int r0 = r6 + 1
            byte[] r1 = com.assaabloy.mobilekeys.api.ble.b.a.d.d.c.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L17
            r3 = r6
            r5 = r7
            r4 = r2
            goto L27
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r5
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r6) goto L25
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            return r5
        L25:
            r3 = r1[r7]
        L27:
            int r7 = r7 + 1
            int r3 = -r3
            int r5 = r5 + r3
            r3 = r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.a.d.d.c.$$c(short, short, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        g = 0;
        f = 1;
        c = -2108220415;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0038, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0039, code lost:
    
        r7 = new java.lang.Object[1];
        h((android.view.ViewConfiguration.getKeyRepeatDelay() >> 16) + 34, true, "\u0006\u0015\u0002\uffc0\u000e\u0005\b\u0017\uffc0\u0014\u000e\u0005\r\u0007\u0001\u0012\u0006\uffc0\f\u0001\t\u0014\t\u000e\t\uffc0\u0004\u0005\u0016\t\u0005\u0003\u0005\ufff2\u0019\u0014\u0010\r\u0005\uffc0\u0014\u000f\u000e\uffc0\u0013\u0001\u0017\uffc0\u0012\u0005\u0006", 51 - (android.os.Process.myPid() >> 22), 265 - android.widget.ExpandableListView.getPackedPositionType(0), r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0067, code lost:
    
        throw new com.assaabloy.mobilekeys.api.ble.b.a.c(((java.lang.String) r7[0]).intern());
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0014, code lost:
    
        if (r8.b == com.assaabloy.mobilekeys.api.ble.b.a.d.d.c.b.c) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001b, code lost:
    
        if (r8.b == com.assaabloy.mobilekeys.api.ble.b.a.d.d.c.b.c) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001d, code lost:
    
        r8.d = r9.c();
        r8.e = r9.a();
        r8.b = com.assaabloy.mobilekeys.api.ble.b.a.d.d.c.b.d;
        c();
        com.assaabloy.mobilekeys.api.ble.b.a.d.d.c.g = (com.assaabloy.mobilekeys.api.ble.b.a.d.d.c.f + 111) % 128;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void b(com.assaabloy.mobilekeys.api.ble.b.a.d.d.e r9) throws java.lang.Throwable {
        /*
            r8 = this;
            int r0 = com.assaabloy.mobilekeys.api.ble.b.a.d.d.c.f
            int r0 = r0 + 107
            int r1 = r0 % 128
            com.assaabloy.mobilekeys.api.ble.b.a.d.d.c.g = r1
            int r0 = r0 % 2
            r1 = 0
            if (r0 == 0) goto L17
            com.assaabloy.mobilekeys.api.ble.b.a.d.d.c$b r0 = r8.b
            com.assaabloy.mobilekeys.api.ble.b.a.d.d.c$b r2 = com.assaabloy.mobilekeys.api.ble.b.a.d.d.c.b.c
            r3 = 25
            int r3 = r3 / r1
            if (r0 != r2) goto L39
            goto L1d
        L17:
            com.assaabloy.mobilekeys.api.ble.b.a.d.d.c$b r0 = r8.b
            com.assaabloy.mobilekeys.api.ble.b.a.d.d.c$b r2 = com.assaabloy.mobilekeys.api.ble.b.a.d.d.c.b.c
            if (r0 != r2) goto L39
        L1d:
            int r0 = r9.c()
            r8.d = r0
            byte[] r9 = r9.a()
            r8.e = r9
            com.assaabloy.mobilekeys.api.ble.b.a.d.d.c$b r9 = com.assaabloy.mobilekeys.api.ble.b.a.d.d.c.b.d
            r8.b = r9
            r8.c()
            int r8 = com.assaabloy.mobilekeys.api.ble.b.a.d.d.c.f
            int r8 = r8 + 111
            int r8 = r8 % 128
            com.assaabloy.mobilekeys.api.ble.b.a.d.d.c.g = r8
            return
        L39:
            com.assaabloy.mobilekeys.api.ble.b.a.c r8 = new com.assaabloy.mobilekeys.api.ble.b.a.c
            int r9 = android.view.ViewConfiguration.getKeyRepeatDelay()
            int r9 = r9 >> 16
            int r2 = r9 + 34
            int r9 = android.os.Process.myPid()
            int r9 = r9 >> 22
            int r5 = 51 - r9
            r3 = 0
            int r9 = android.widget.ExpandableListView.getPackedPositionType(r3)
            int r6 = 265 - r9
            r9 = 1
            java.lang.Object[] r7 = new java.lang.Object[r9]
            r3 = 1
            java.lang.String r4 = "\u0006\u0015\u0002\uffc0\u000e\u0005\b\u0017\uffc0\u0014\u000e\u0005\r\u0007\u0001\u0012\u0006\uffc0\f\u0001\t\u0014\t\u000e\t\uffc0\u0004\u0005\u0016\t\u0005\u0003\u0005\ufff2\u0019\u0014\u0010\r\u0005\uffc0\u0014\u000f\u000e\uffc0\u0013\u0001\u0017\uffc0\u0012\u0005\u0006"
            h(r2, r3, r4, r5, r6, r7)
            r9 = r7[r1]
            java.lang.String r9 = (java.lang.String) r9
            java.lang.String r9 = r9.intern()
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.a.d.d.c.b(com.assaabloy.mobilekeys.api.ble.b.a.d.d.e):void");
    }

    private void c() {
        int i = (f + 35) % 128;
        g = i;
        this.d = (this.d - 1) & 31;
        int i2 = i + 121;
        f = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x017a  */
    /* JADX WARN: Code duplicated, block: B:44:0x017b  */
    private static void h(int i, boolean z, String str, int i2, int i3, Object[] objArr) throws Throwable {
        int i4;
        char[] cArr;
        Throwable cause;
        int i5;
        int i10 = $11 + 117;
        $10 = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
        char[] charArray = str != null ? str.toCharArray() : str;
        m mVar = new m();
        char[] cArr2 = new char[i2];
        int i11 = 0;
        mVar.d = 0;
        while (true) {
            int i12 = mVar.d;
            if (i12 >= i2) {
                break;
            }
            $11 = ($10 + 37) % 128;
            char c2 = charArray[i12];
            mVar.e = c2;
            char c3 = (char) (i3 + c2);
            cArr2[i12] = c3;
            try {
                Object[] objArr2 = new Object[2];
                objArr2[1] = Integer.valueOf(c);
                objArr2[i11] = Integer.valueOf(c3);
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1799938123);
                if (objE == null) {
                    int i13 = 1275 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1));
                    int bitsPerPixel = ImageFormat.getBitsPerPixel(i11) + 20;
                    char windowTouchSlop = (char) (ViewConfiguration.getWindowTouchSlop() >> 8);
                    i5 = 224540892;
                    byte b2 = (byte) ($$b & 5);
                    byte b3 = (byte) (b2 - 1);
                    String str$$c = $$c(b2, b3, b3);
                    Class cls = Integer.TYPE;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(i13, bitsPerPixel, windowTouchSlop, 852698796, false, str$$c, new Class[]{cls, cls});
                } else {
                    i5 = 224540892;
                }
                cArr2[i12] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = new Object[2];
                objArr3[1] = mVar;
                objArr3[i11] = mVar;
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i5);
                if (objE2 == null) {
                    int i14 = i11;
                    byte b4 = (byte) i14;
                    byte b5 = b4;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 1161, (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 18, (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', i14, i14) + 4787), -1425669691, false, $$c(b4, b5, b5), new Class[]{Object.class, Object.class});
                }
                ((Method) objE2).invoke(null, objArr3);
                i11 = 0;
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
            char[] cArr3 = new char[i2];
            System.arraycopy(cArr2, 0, cArr3, 0, i2);
            int i15 = mVar.c;
            System.arraycopy(cArr3, 0, cArr2, i2 - i15, i15);
            int i16 = mVar.c;
            System.arraycopy(cArr3, i16, cArr2, 0, i2 - i16);
        }
        if (z) {
            int i17 = $10 + 3;
            int i18 = i17 % 128;
            $11 = i18;
            if (i17 % 2 == 0) {
                cArr = new char[i2];
                i4 = 0;
            } else {
                i4 = 0;
                cArr = new char[i2];
            }
            mVar.d = i4;
            $10 = (i18 + 23) % 128;
            while (true) {
                int i19 = mVar.d;
                if (i19 >= i2) {
                    break;
                }
                cArr[i19] = cArr2[(i2 - i19) - 1];
                Object[] objArr4 = {mVar, mVar};
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                if (objE3 == null) {
                    byte b10 = (byte) 0;
                    byte b11 = b10;
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1161 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), Color.alpha(0) + 19, (char) ((ViewConfiguration.getPressedStateDuration() >> 16) + 4786), -1425669691, false, $$c(b10, b11, b11), new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
            }
            cArr2 = cArr;
        }
        objArr[0] = new String(cArr2);
    }

    static void init$0() {
        $$a = new byte[]{44, -120, 57, -35};
        $$b = 91;
    }

    public final void a(e eVar) throws Throwable {
        int i = AnonymousClass4.d[eVar.d().ordinal()];
        if (i == 1) {
            b(eVar);
            g = (f + 101) % 128;
        } else if (i == 2 || i == 3) {
            d(eVar);
        } else {
            if (i != 4) {
                StringBuilder sb = new StringBuilder();
                Object[] objArr = new Object[1];
                h((ViewConfiguration.getEdgeSlop() >> 16) + 15, false, "\bￃ\u0011\u0012\u0017ￃ\u000b\u0004\u0011\u0007\u000f\b\u0007\uffddￃ￩\u0015\u0004\n\u0010\b\u0011\u0017ￃ\u0017\u001c\u0013", 28 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), 262 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), objArr);
                sb.append(((String) objArr[0]).intern());
                sb.append(eVar.d());
                throw new com.assaabloy.mobilekeys.api.ble.b.a.c(sb.toString(), true);
            }
            e(eVar);
        }
        this.a = eVar.d();
        int i2 = f + 101;
        g = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    public final byte[] d() {
        f = (g + 13) % 128;
        byte[] bArrCopy = ArrayUtils.copy(this.e);
        a();
        g = (f + 37) % 128;
        return bArrCopy;
    }

    public final boolean e() {
        e.b bVar;
        int i = g + 21;
        f = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
        if (this.d == 0 && ((bVar = this.a) == e.b.e || bVar == e.b.c)) {
            return true;
        }
        int i2 = g + 87;
        f = i2 % 128;
        if (i2 % 2 != 0) {
            return false;
        }
        throw null;
    }

    private void e(e eVar) throws Throwable {
        int i = g + 69;
        f = i % 128;
        if (i % 2 == 0) {
            b bVar = b.c;
            throw null;
        }
        if (this.b == b.c) {
            Object[] objArr = new Object[1];
            h(5 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), true, "\u0018\u0017\u0013\ufff0\u0018\u0012\t\u0011\u000b\u0005\u0016\nￄ\ufff9￨\ufff4￥ￄ\u0010\u0005\r\u0018\r\u0012\rￄ", (KeyEvent.getMaxKeyCode() >> 16) + 26, 261 - (ViewConfiguration.getDoubleTapTimeout() >> 16), objArr);
            throw new com.assaabloy.mobilekeys.api.ble.b.a.c(((String) objArr[0]).intern(), true);
        }
        if (this.d == eVar.c()) {
            c();
            this.e = ByteUtils.join(this.e, eVar.a());
            g = (f + 43) % 128;
        } else {
            StringBuilder sb = new StringBuilder();
            Object[] objArr2 = new Object[1];
            h((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 10, true, "\u0004\u0015\tￃ\n\u0011\f\u0016\u0016\f\ufff0ￃ\uffdd\u001b\b\u0007\u0011\fￃￏ\u0007\b\u0017\u0006\b\u0017\b\u0007ￃ\u0017\u0011\b\u0010\n", 34 - ExpandableListView.getPackedPositionType(0L), TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 262, objArr2);
            sb.append(((String) objArr2[0]).intern());
            sb.append(this.d - 1);
            throw new com.assaabloy.mobilekeys.api.ble.b.a.c(sb.toString(), true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0026, code lost:
    
        if (r11.d() == com.assaabloy.mobilekeys.api.ble.b.a.d.d.e.b.c) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0029, code lost:
    
        r9 = new java.lang.Object[1];
        h(4 - android.view.View.MeasureSpec.makeMeasureSpec(0, 0), true, "\u0018\u0017\u0013\ufff0\u0018\u0012\t\u0011\u000b\u0005\u0016\nￄ\ufff9￨\ufff4￥ￄ\u0010\u0005\r\u0018\r\u0012\rￄ", 26 - (android.os.Process.myTid() >> 22), android.view.View.MeasureSpec.getSize(0) + 261, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0052, code lost:
    
        throw new com.assaabloy.mobilekeys.api.ble.b.a.c(((java.lang.String) r9[0]).intern(), true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x001d, code lost:
    
        if (r11.d() == com.assaabloy.mobilekeys.api.ble.b.a.d.d.e.b.c) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void d(com.assaabloy.mobilekeys.api.ble.b.a.d.d.e r11) throws java.lang.Throwable {
        /*
            r10 = this;
            com.assaabloy.mobilekeys.api.ble.b.a.d.d.c$b r0 = r10.b
            com.assaabloy.mobilekeys.api.ble.b.a.d.d.c$b r1 = com.assaabloy.mobilekeys.api.ble.b.a.d.d.c.b.c
            r2 = 1
            r3 = 0
            if (r0 != r1) goto L53
            int r0 = com.assaabloy.mobilekeys.api.ble.b.a.d.d.c.g
            int r0 = r0 + 101
            int r1 = r0 % 128
            com.assaabloy.mobilekeys.api.ble.b.a.d.d.c.f = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L20
            com.assaabloy.mobilekeys.api.ble.b.a.d.d.e$b r0 = r11.d()
            com.assaabloy.mobilekeys.api.ble.b.a.d.d.e$b r1 = com.assaabloy.mobilekeys.api.ble.b.a.d.d.e.b.c
            r4 = 97
            int r4 = r4 / r3
            if (r0 != r1) goto L29
            goto L53
        L20:
            com.assaabloy.mobilekeys.api.ble.b.a.d.d.e$b r0 = r11.d()
            com.assaabloy.mobilekeys.api.ble.b.a.d.d.e$b r1 = com.assaabloy.mobilekeys.api.ble.b.a.d.d.e.b.c
            if (r0 != r1) goto L29
            goto L53
        L29:
            com.assaabloy.mobilekeys.api.ble.b.a.c r10 = new com.assaabloy.mobilekeys.api.ble.b.a.c
            int r11 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r3)
            int r4 = 4 - r11
            int r11 = android.os.Process.myTid()
            int r11 = r11 >> 22
            int r7 = 26 - r11
            int r11 = android.view.View.MeasureSpec.getSize(r3)
            int r8 = r11 + 261
            java.lang.Object[] r9 = new java.lang.Object[r2]
            r5 = 1
            java.lang.String r6 = "\u0018\u0017\u0013\ufff0\u0018\u0012\t\u0011\u000b\u0005\u0016\nￄ\ufff9￨\ufff4￥ￄ\u0010\u0005\r\u0018\r\u0012\rￄ"
            h(r4, r5, r6, r7, r8, r9)
            r11 = r9[r3]
            java.lang.String r11 = (java.lang.String) r11
            java.lang.String r11 = r11.intern()
            r10.<init>(r11, r2)
            throw r10
        L53:
            int r0 = r10.d
            if (r0 != 0) goto L6c
            byte[] r0 = r10.e
            byte[] r11 = r11.a()
            byte[] r11 = com.assaabloy.mobilekeys.common.tools.ByteUtils.join(r0, r11)
            r10.e = r11
            int r10 = com.assaabloy.mobilekeys.api.ble.b.a.d.d.c.g
            int r10 = r10 + 81
            int r10 = r10 % 128
            com.assaabloy.mobilekeys.api.ble.b.a.d.d.c.f = r10
            return
        L6c:
            com.assaabloy.mobilekeys.api.ble.b.a.c r11 = new com.assaabloy.mobilekeys.api.ble.b.a.c
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            int r1 = android.view.Gravity.getAbsoluteGravity(r3, r3)
            int r4 = 11 - r1
            java.lang.String r1 = ""
            int r1 = android.text.TextUtils.indexOf(r1, r1, r3, r3)
            int r7 = r1 + 34
            r1 = 0
            float r5 = android.graphics.PointF.length(r1, r1)
            int r1 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            int r8 = 262 - r1
            java.lang.Object[] r9 = new java.lang.Object[r2]
            r5 = 1
            java.lang.String r6 = "\u0004\u0015\tￃ\n\u0011\f\u0016\u0016\f\ufff0ￃ\uffdd\u001b\b\u0007\u0011\fￃￏ\u0007\b\u0017\u0006\b\u0017\b\u0007ￃ\u0017\u0011\b\u0010\n"
            h(r4, r5, r6, r7, r8, r9)
            r1 = r9[r3]
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r1 = r1.intern()
            r0.append(r1)
            int r10 = r10.d
            r0.append(r10)
            java.lang.String r10 = r0.toString()
            r11.<init>(r10, r2)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.a.d.d.c.d(com.assaabloy.mobilekeys.api.ble.b.a.d.d.e):void");
    }

    public final void a() {
        int i = f + 65;
        g = i % 128;
        if (i % 2 != 0) {
            this.a = null;
            this.b = b.c;
            this.d = 0;
            this.e = new byte[0];
        } else {
            this.a = null;
            this.b = b.c;
            this.d = 0;
            this.e = new byte[0];
        }
        int i2 = g + 11;
        f = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 98 / 0;
        }
    }
}
