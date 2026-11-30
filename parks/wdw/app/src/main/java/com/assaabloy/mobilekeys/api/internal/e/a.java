package com.assaabloy.mobilekeys.api.internal.e;

import android.graphics.Color;
import android.os.Handler;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.o;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes13.dex */
public abstract class a implements h {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static long a;
    private static final Log4KeysLogger c;
    private static char[] e;
    private static int f;
    private static int g;
    private static int h;
    private static int j;
    Handler b;
    private boolean d = false;

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x0027). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(short r5, byte r6, byte r7) {
        /*
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.e.a.$$a
            int r7 = r7 * 2
            int r7 = r7 + 4
            int r6 = 111 - r6
            int r5 = r5 * 4
            int r1 = r5 + 1
            byte[] r1 = new byte[r1]
            r2 = -1
            if (r0 != 0) goto L14
            r3 = r5
            r6 = r7
            goto L27
        L14:
            r4 = r7
            r7 = r6
            r6 = r4
        L17:
            int r2 = r2 + 1
            byte r3 = (byte) r7
            r1[r2] = r3
            if (r2 != r5) goto L25
            java.lang.String r5 = new java.lang.String
            r6 = 0
            r5.<init>(r1, r6)
            return r5
        L25:
            r3 = r0[r6]
        L27:
            int r3 = -r3
            int r7 = r7 + r3
            int r6 = r6 + 1
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.e.a.$$c(short, byte, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        h = 0;
        g = 1;
        f = 0;
        j = 1;
        b();
        TypedValue.complexToFraction(0, 0.0f, 0.0f);
        TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0);
        TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0);
        Intrinsics.checkNotNullParameter(c.class, ResidentOffersDataFactory.EMPTY_STRING);
        try {
            Object[] objArr = {c.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            if (objE == null) {
                objE = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 704, View.combineMeasuredStates(0, 0) + 42, (char) (4771 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))), -1006623861, false, "b", new Class[]{Class.class});
            }
            c = (Log4KeysLogger) ((Method) objE).invoke(null, objArr);
            int i = h + 9;
            g = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    a() {
    }

    static void init$0() {
        $$a = new byte[]{1, 35, 42, 11};
        $$b = 117;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x019c  */
    /* JADX WARN: Code duplicated, block: B:36:0x019d  */
    private static void k(int i, char c2, int i2, Object[] objArr) throws Throwable {
        Throwable cause;
        int i3;
        char c3;
        int i4;
        o oVar = new o();
        long[] jArr = new long[i];
        oVar.a = 0;
        while (true) {
            int i5 = oVar.a;
            if (i5 >= i) {
                break;
            }
            try {
                Object[] objArr2 = {Integer.valueOf(e[i2 + i5])};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-862709795);
                Class cls = Integer.TYPE;
                if (objE == null) {
                    int iResolveSizeAndState = 1217 - View.resolveSizeAndState(0, 0, 0);
                    int iIndexOf = 18 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0');
                    char cLastIndexOf = (char) ((-1) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0));
                    i3 = -171558535;
                    byte b = $$a[0];
                    c3 = 1;
                    byte b2 = (byte) (b - 1);
                    byte b3 = b;
                    i4 = 2;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(iResolveSizeAndState, iIndexOf, cLastIndexOf, 1794125508, false, $$c(b2, b3, (byte) (b3 - 1)), new Class[]{cls});
                } else {
                    i3 = -171558535;
                    c3 = 1;
                    i4 = 2;
                }
                Long l = (Long) ((Method) objE).invoke(null, objArr2);
                l.longValue();
                long j2 = i5;
                long j3 = a;
                Object[] objArr3 = new Object[4];
                objArr3[3] = Integer.valueOf(c2);
                objArr3[i4] = Long.valueOf(j3);
                objArr3[c3] = Long.valueOf(j2);
                objArr3[0] = l;
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1318219869);
                if (objE2 == null) {
                    int i10 = 2099 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                    int iLastIndexOf = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 20;
                    char cIndexOf = (char) (60985 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0));
                    byte b4 = (byte) ($$a[0] - 1);
                    byte b5 = b4;
                    String str$$c = $$c(b4, b5, b5);
                    Class cls2 = Long.TYPE;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(i10, iLastIndexOf, cIndexOf, -386512572, false, str$$c, new Class[]{cls2, cls2, cls2, cls});
                }
                jArr[i5] = ((Long) ((Method) objE2).invoke(null, objArr3)).longValue();
                Object[] objArr4 = new Object[i4];
                objArr4[c3] = oVar;
                objArr4[0] = oVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(i3);
                if (objE3 == null) {
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 2386, 18 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), (char) (4679 - (ViewConfiguration.getScrollDefaultDelay() >> 16)), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
                $11 = ($10 + 119) % 128;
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
            int i11 = oVar.a;
            if (i11 >= i) {
                objArr[0] = new String(cArr);
                return;
            }
            $11 = ($10 + 89) % 128;
            cArr[i11] = (char) jArr[i11];
            Object[] objArr5 = {oVar, oVar};
            Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
            if (objE4 == null) {
                objE4 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getWindowTouchSlop() >> 8) + 2386, 17 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), (char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 4678), 1403125856, false, "m", new Class[]{Object.class, Object.class});
            }
            ((Method) objE4).invoke(null, objArr5);
            $10 = ($11 + 31) % 128;
        }
    }

    @Override // com.assaabloy.mobilekeys.api.internal.e.h
    public boolean a(Runnable runnable) throws Throwable {
        f = (j + 83) % 128;
        boolean zE = e(runnable) & d(runnable);
        int i = f + 49;
        j = i % 128;
        if (i % 2 != 0) {
            return zE;
        }
        throw null;
    }

    public boolean b(Runnable runnable) throws Throwable {
        boolean z = true;
        try {
            if (this.d) {
                z = false;
            } else {
                j = (f + 97) % 128;
                this.d = true;
                this.b.removeCallbacks(null);
                if (runnable != null) {
                    f = (j + 123) % 128;
                    this.b.post(runnable);
                }
                d();
            }
            f = (j + 23) % 128;
            return z;
        } catch (Exception e2) {
            Log4KeysLogger log4KeysLogger = c;
            Object[] objArr = new Object[1];
            k(KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 14, (char) TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), 152 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), objArr);
            log4KeysLogger.warn(((String) objArr[0]).intern(), (Throwable) e2);
            return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0017, code lost:
    
        if (r6.d == false) goto L11;
     */
    @Override // com.assaabloy.mobilekeys.api.internal.e.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean c(java.lang.Runnable r7) throws java.lang.Throwable {
        /*
            r6 = this;
            int r0 = com.assaabloy.mobilekeys.api.internal.e.a.f
            int r0 = r0 + 15
            int r1 = r0 % 128
            com.assaabloy.mobilekeys.api.internal.e.a.j = r1
            int r0 = r0 % 2
            r2 = 1
            r3 = 0
            if (r0 != 0) goto L15
            boolean r0 = r6.d     // Catch: java.lang.Exception -> L13
            if (r0 != 0) goto L2f
            goto L19
        L13:
            r6 = move-exception
            goto L5d
        L15:
            boolean r0 = r6.d     // Catch: java.lang.Exception -> L13
            if (r0 != 0) goto L2f
        L19:
            int r1 = r1 + 97
            int r0 = r1 % 128
            com.assaabloy.mobilekeys.api.internal.e.a.f = r0
            int r1 = r1 % 2
            if (r1 == 0) goto L29
            android.os.Handler r6 = r6.b     // Catch: java.lang.Exception -> L13
            r6.post(r7)     // Catch: java.lang.Exception -> L13
            return r3
        L29:
            android.os.Handler r6 = r6.b     // Catch: java.lang.Exception -> L13
            r6.post(r7)     // Catch: java.lang.Exception -> L13
            return r2
        L2f:
            com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger r6 = com.assaabloy.mobilekeys.api.internal.e.a.c     // Catch: java.lang.Exception -> L13
            long r0 = android.os.Process.getElapsedCpuTime()     // Catch: java.lang.Exception -> L13
            r4 = 0
            int r7 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            int r7 = r7 + 53
            long r0 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Exception -> L13
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            r1 = 34884(0x8844, float:4.8883E-41)
            int r1 = r1 - r0
            char r0 = (char) r1     // Catch: java.lang.Exception -> L13
            int r1 = android.os.Process.myPid()     // Catch: java.lang.Exception -> L13
            int r1 = r1 >> 22
            java.lang.Object[] r4 = new java.lang.Object[r2]     // Catch: java.lang.Exception -> L13
            k(r7, r0, r1, r4)     // Catch: java.lang.Exception -> L13
            r7 = r4[r3]     // Catch: java.lang.Exception -> L13
            java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.Exception -> L13
            java.lang.String r7 = r7.intern()     // Catch: java.lang.Exception -> L13
            r6.warn(r7)     // Catch: java.lang.Exception -> L13
            return r3
        L5d:
            com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger r7 = com.assaabloy.mobilekeys.api.internal.e.a.c
            java.lang.String r0 = ""
            r1 = 48
            int r0 = android.text.TextUtils.lastIndexOf(r0, r1)
            int r0 = 22 - r0
            r1 = 0
            float r4 = android.util.TypedValue.complexToFraction(r3, r1, r1)
            int r1 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            int r1 = r1 + 4663
            char r1 = (char) r1
            int r4 = android.view.ViewConfiguration.getMinimumFlingVelocity()
            int r4 = r4 >> 16
            int r4 = r4 + 54
            java.lang.Object[] r2 = new java.lang.Object[r2]
            k(r0, r1, r4, r2)
            r0 = r2[r3]
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r0 = r0.intern()
            r7.warn(r0, r6)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.e.a.c(java.lang.Runnable):boolean");
    }

    public boolean d(Runnable runnable, long j2) throws Throwable {
        int i = f;
        j = (i + 103) % 128;
        boolean z = true;
        try {
            if (this.d) {
                Log4KeysLogger log4KeysLogger = c;
                Object[] objArr = new Object[1];
                k(53 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0), (char) (34883 - Color.red(0)), TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), objArr);
                log4KeysLogger.warn(((String) objArr[0]).intern());
                z = false;
            } else {
                int i2 = i + 97;
                j = i2 % 128;
                int i3 = i2 % 2;
                this.b.postDelayed(runnable, j2);
            }
        } catch (Exception e2) {
            Log4KeysLogger log4KeysLogger2 = c;
            Object[] objArr2 = new Object[1];
            k(TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 23, (char) (4663 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1))), 54 - (ViewConfiguration.getScrollBarSize() >> 8), objArr2);
            log4KeysLogger2.warn(((String) objArr2[0]).intern(), (Throwable) e2);
        }
        f = (j + 121) % 128;
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0017, code lost:
    
        if (r7.d == false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean e(java.lang.Runnable r8) throws java.lang.Throwable {
        /*
            r7 = this;
            int r0 = com.assaabloy.mobilekeys.api.internal.e.a.f
            int r0 = r0 + 57
            int r1 = r0 % 128
            com.assaabloy.mobilekeys.api.internal.e.a.j = r1
            int r0 = r0 % 2
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L15
            boolean r0 = r7.d     // Catch: java.lang.Exception -> L13
            if (r0 != 0) goto L31
            goto L19
        L13:
            r7 = move-exception
            goto L5f
        L15:
            boolean r0 = r7.d     // Catch: java.lang.Exception -> L13
            if (r0 != 0) goto L31
        L19:
            boolean r0 = r7.c()     // Catch: java.lang.Exception -> L13
            if (r0 == 0) goto L2b
            int r7 = com.assaabloy.mobilekeys.api.internal.e.a.j
            int r7 = r7 + 17
            int r7 = r7 % 128
            com.assaabloy.mobilekeys.api.internal.e.a.f = r7
            r8.run()     // Catch: java.lang.Exception -> L13
            goto L30
        L2b:
            android.os.Handler r7 = r7.b     // Catch: java.lang.Exception -> L13
            r7.postAtFrontOfQueue(r8)     // Catch: java.lang.Exception -> L13
        L30:
            return r1
        L31:
            com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger r7 = com.assaabloy.mobilekeys.api.internal.e.a.c     // Catch: java.lang.Exception -> L13
            double r3 = android.telephony.cdma.CdmaCellLocation.convertQuartSecToDecDegrees(r2)     // Catch: java.lang.Exception -> L13
            r5 = 0
            int r8 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            int r8 = 49 - r8
            long r3 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Exception -> L13
            r5 = 0
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            int r0 = 1 - r0
            char r0 = (char) r0     // Catch: java.lang.Exception -> L13
            int r3 = android.view.KeyEvent.getDeadChar(r2, r2)     // Catch: java.lang.Exception -> L13
            int r3 = 77 - r3
            java.lang.Object[] r4 = new java.lang.Object[r1]     // Catch: java.lang.Exception -> L13
            k(r8, r0, r3, r4)     // Catch: java.lang.Exception -> L13
            r8 = r4[r2]     // Catch: java.lang.Exception -> L13
            java.lang.String r8 = (java.lang.String) r8     // Catch: java.lang.Exception -> L13
            java.lang.String r8 = r8.intern()     // Catch: java.lang.Exception -> L13
            r7.warn(r8)     // Catch: java.lang.Exception -> L13
            return r2
        L5f:
            com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger r8 = com.assaabloy.mobilekeys.api.internal.e.a.c
            java.lang.String r0 = ""
            int r0 = android.view.MotionEvent.axisFromString(r0)
            int r0 = r0 + 24
            int r3 = android.view.ViewConfiguration.getScrollBarSize()
            int r3 = r3 >> 8
            int r3 = 4663 - r3
            char r3 = (char) r3
            int r4 = android.view.KeyEvent.getDeadChar(r2, r2)
            int r4 = 54 - r4
            java.lang.Object[] r1 = new java.lang.Object[r1]
            k(r0, r3, r4, r1)
            r0 = r1[r2]
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r0 = r0.intern()
            r8.warn(r0, r7)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.e.a.e(java.lang.Runnable):boolean");
    }

    public boolean a() throws Throwable {
        j = (f + 67) % 128;
        boolean zB = b(null);
        int i = f + 9;
        j = i % 128;
        if (i % 2 != 0) {
            return zB;
        }
        throw null;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.e.h
    public boolean c(Runnable runnable, long j2) throws Throwable {
        f = (j + 23) % 128;
        boolean zD = d(runnable, j2) & d(runnable);
        int i = f + 115;
        j = i % 128;
        if (i % 2 != 0) {
            return zD;
        }
        throw null;
    }

    public boolean c() {
        int i = j + 101;
        f = i % 128;
        if (i % 2 == 0) {
            return Thread.currentThread().equals(this.b.getLooper().getThread());
        }
        int i2 = 60 / 0;
        return Thread.currentThread().equals(this.b.getLooper().getThread());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.assaabloy.mobilekeys.api.internal.e.h
    public boolean d(Runnable runnable) throws Throwable {
        int i = j + 19;
        f = i % 128;
        boolean z = true;
        boolean z2 = false;
        try {
            if (i % 2 != 0) {
                if (this.d) {
                    z = false;
                } else {
                    this.b.removeCallbacks(runnable);
                }
            } else if (this.d) {
                z = false;
            } else {
                this.b.removeCallbacks(runnable);
            }
            z2 = z;
        } catch (Exception e2) {
            Log4KeysLogger log4KeysLogger = c;
            Object[] objArr = new Object[1];
            k(View.resolveSizeAndState(0, 0, 0) + 25, (char) (1 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1))), 126 - Color.blue(0), objArr);
            log4KeysLogger.warn(((String) objArr[0]).intern(), (Throwable) e2);
        }
        f = (j + 63) % 128;
        return z2;
    }

    public boolean e() {
        int i = f + 113;
        j = i % 128;
        int i2 = i % 2;
        boolean z = this.d;
        if (i2 == 0) {
            int i3 = 93 / 0;
        }
        return z;
    }

    static void b() {
        e = new char[]{31941, 38898, 43762, 48623, 53490, 60320, 65268, 4584, 9458, 16357, 21217, 26084, 30880, 37864, 42721, 47603, 52384, 59362, 64229, 3557, 8430, 15264, 20203, 25065, 29932, 36844, 41701, 46564, 51360, 58357, 63214, 2529, 7394, 14316, 19173, 23968, 28916, 35823, 40608, 45552, 50415, 57331, 62196, 1440, 6382, 13285, 18167, 22944, 27877, 34806, 39653, 44526, 49396, 56307, 59041, 3482, 12437, 10134, 19096, 29073, 25812, 35712, 48795, 42452, 51332, 65435, 57991, 2432, 15572, 9094, 22145, 32154, 24730, 38805, 47766, 41368, 54417, 62598, 8113, 8881, 13740, 22705, 25571, 30391, 39339, 44209, 47014, 55970, 60839, 61667, 7083, 11938, 12720, 17635, 28584, 29354, 34223, 43183, 45990, 50855, 59875, 64694, 1965, 10914, 15777, 16559, 27558, 32483, 33207, 38060, 49123, 49843, 54700, 63664, 951, 5859, 14765, 19622, 22452, 31459, 36262, 37045, 48038, 52909, 53687, 58544, 62614, 8109, 8866, 13729, 22703, 25510, 30435, 39351, 44204, 47075, 55985, 60838, 61614, 7084, 11957, 12710, 17536, 28578, 29359, 34223, 43169, 45986, 50848, 59816, 64688, 62597, 8098, 8874, 13743, 22694, 25511, 30435, 39351, 44204, 47075, 55986, 60854, 61610, 7095};
        a = -3948784450510250045L;
    }

    protected void d() {
        int i = f + 67;
        j = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
