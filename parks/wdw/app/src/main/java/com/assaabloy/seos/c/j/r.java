package com.assaabloy.seos.c.j;

import android.graphics.Color;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import java.util.NoSuchElementException;
import java.util.Random;

/* JADX INFO: loaded from: classes13.dex */
public final class r<T> {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static final r<?> b;
    private static long c;
    private static char[] d;
    private static int e;
    private static int f;
    private static int g;
    private static int i;
    private final T a;

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(byte r7, short r8, byte r9) {
        /*
            int r9 = r9 * 2
            int r9 = r9 + 1
            byte[] r0 = com.assaabloy.seos.c.j.r.$$a
            int r8 = r8 + 110
            int r7 = r7 + 4
            byte[] r1 = new byte[r9]
            r2 = 0
            if (r0 != 0) goto L14
            r8 = r7
            r3 = r0
            r4 = r2
            r0 = r9
            goto L2b
        L14:
            r3 = r2
        L15:
            int r7 = r7 + 1
            int r4 = r3 + 1
            byte r5 = (byte) r8
            r1[r3] = r5
            if (r4 != r9) goto L24
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L24:
            r3 = r0[r7]
            r6 = r8
            r8 = r7
            r7 = r3
            r3 = r0
            r0 = r6
        L2b:
            int r7 = -r7
            int r7 = r7 + r0
            r0 = r8
            r8 = r7
            r7 = r0
            r0 = r3
            r3 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.j.r.$$c(byte, short, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        g = 0;
        i = 1;
        e = 0;
        f = 1;
        a();
        b = new r<>(null);
        i = (g + 33) % 128;
    }

    private r(T t) {
        this.a = t;
    }

    public static <T> r<T> a(T t) {
        r<T> rVar = new r<>(t);
        int i2 = e + 35;
        f = i2 % 128;
        if (i2 % 2 != 0) {
            return rVar;
        }
        throw null;
    }

    public static /* synthetic */ Object c(int i2, int i3, int i4, Object[] objArr, int i5, int i10, int i11) {
        int i12 = ~i5;
        int i13 = ~i3;
        int i14 = ~i11;
        int i15 = (~(i13 | i14)) | i12;
        int i16 = ~(i11 | i3);
        int i17 = i15 | i16;
        int i18 = (~(i12 | i3)) | (~(i12 | i14)) | (~(i14 | i3));
        int i19 = i3 + i5 + i10 + (669352129 * i2) + (266941808 * i4);
        int i20 = i19 * i19;
        int i21 = (720661947 * i3) + 1572077568 + ((-1243901369) * i5) + (1165201990 * i17) + (i16 * (-1165201990)) + ((-1165201990) * i18) + (1885863936 * i10) + ((-1100480512) * i2) + ((-1249902592) * i4) + ((-491520000) * i20);
        int i22 = (i3 * 1617402437) + 56426783 + (i5 * 1617401273) + (i17 * (-582)) + (i16 * 582) + (i18 * 582) + (i10 * 1617401855) + (i2 * 1244927807) + (i4 * (-404665712)) + (i20 * (-45350912));
        int i23 = i21 + (i22 * i22 * 1565261824);
        if (i23 == 1) {
            return c(objArr);
        }
        if (i23 != 2) {
            return d(objArr);
        }
        r rVar = (r) objArr[0];
        if (rVar.a == objArr[1]) {
            f = (e + 113) % 128;
            return Boolean.TRUE;
        }
        e = (f + 47) % 128;
        return Boolean.FALSE;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0290  */
    /* JADX WARN: Code duplicated, block: B:53:0x0291  */
    private static void h(int i2, char c2, int i3, Object[] objArr) throws Throwable {
        Throwable cause;
        int i4;
        int i5;
        com.e.b.o oVar = new com.e.b.o();
        long[] jArr = new long[i2];
        int i10 = 0;
        oVar.a = 0;
        $11 = ($10 + 121) % 128;
        while (true) {
            int i11 = oVar.a;
            if (i11 >= i2) {
                break;
            }
            int i12 = $11 + 37;
            $10 = i12 % 128;
            int i13 = i12 % 2;
            Class cls = Long.TYPE;
            Class cls2 = Integer.TYPE;
            if (i13 != 0) {
                try {
                    Object[] objArr2 = {Integer.valueOf(d[i3 >>> i11])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-862709795);
                    if (objE == null) {
                        i4 = 60986;
                        int iIndexOf = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 1218;
                        int iIndexOf2 = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 20;
                        char minimumFlingVelocity = (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16);
                        i5 = 1318219869;
                        byte b2 = (byte) (-$$b);
                        byte b3 = (byte) (b2 + 1);
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf, iIndexOf2, minimumFlingVelocity, 1794125508, false, $$c(b2, b3, b3), new Class[]{cls2});
                    } else {
                        i4 = 60986;
                        i5 = 1318219869;
                    }
                    Long l = (Long) ((Method) objE).invoke(null, objArr2);
                    l.longValue();
                    long j = i11;
                    long j2 = c;
                    Object[] objArr3 = new Object[4];
                    objArr3[3] = Integer.valueOf(c2);
                    objArr3[r9] = Long.valueOf(j2);
                    objArr3[1] = Long.valueOf(j);
                    objArr3[i10] = l;
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i5);
                    if (objE2 == null) {
                        int mode = View.MeasureSpec.getMode(i10) + 2099;
                        int iBlue = 19 - Color.blue(i10);
                        char c3 = (char) ((ExpandableListView.getPackedPositionForGroup(i10) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(i10) == 0L ? 0 : -1)) + i4);
                        int i14 = $$b;
                        byte b4 = (byte) (-i14);
                        byte b5 = (byte) i14;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(mode, iBlue, c3, -386512572, false, $$c(b4, b5, (byte) (b5 - 1)), new Class[]{cls, cls, cls, cls2});
                    }
                    jArr[i11] = ((Long) ((Method) objE2).invoke(null, objArr3)).longValue();
                    Object[] objArr4 = new Object[2];
                    objArr4[1] = oVar;
                    objArr4[i10] = oVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
                    if (objE3 == null) {
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(Color.blue(i10) + 2386, 17 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), (char) ((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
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
                int i15 = i10;
                Object[] objArr5 = {Integer.valueOf(d[i3 + i11])};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-862709795);
                if (objE4 == null) {
                    int scrollBarFadeDuration = 1217 - (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                    int mode2 = View.MeasureSpec.getMode(i15) + 19;
                    char cRed = (char) Color.red(i15);
                    byte b10 = (byte) (-$$b);
                    byte b11 = (byte) (b10 + 1);
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(scrollBarFadeDuration, mode2, cRed, 1794125508, false, $$c(b10, b11, b11), new Class[]{cls2});
                }
                Long l2 = (Long) ((Method) objE4).invoke(null, objArr5);
                l2.longValue();
                long j3 = i11;
                long j4 = c;
                Object[] objArr6 = new Object[4];
                objArr6[3] = Integer.valueOf(c2);
                objArr6[2] = Long.valueOf(j4);
                objArr6[1] = Long.valueOf(j3);
                objArr6[i15] = l2;
                Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1318219869);
                if (objE5 == null) {
                    int offsetAfter = 2099 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, i15);
                    int scrollDefaultDelay = (ViewConfiguration.getScrollDefaultDelay() >> 16) + 19;
                    char cMyTid = (char) ((Process.myTid() >> 22) + 60986);
                    int i16 = $$b;
                    byte b12 = (byte) (-i16);
                    byte b13 = (byte) i16;
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(offsetAfter, scrollDefaultDelay, cMyTid, -386512572, false, $$c(b12, b13, (byte) (b13 - 1)), new Class[]{cls, cls, cls, cls2});
                }
                jArr[i11] = ((Long) ((Method) objE5).invoke(null, objArr6)).longValue();
                Object[] objArr7 = {oVar, oVar};
                Object objE6 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
                if (objE6 == null) {
                    objE6 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 2386, 17 - Color.blue(0), (char) (Color.green(0) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                }
                ((Method) objE6).invoke(null, objArr7);
            }
            i10 = 0;
            cause = th2.getCause();
            if (cause != null) {
                throw th2;
            }
            throw cause;
        }
        char[] cArr = new char[i2];
        oVar.a = 0;
        while (true) {
            int i17 = oVar.a;
            if (i17 >= i2) {
                objArr[0] = new String(cArr);
                return;
            }
            $11 = ($10 + 95) % 128;
            cArr[i17] = (char) jArr[i17];
            Object[] objArr8 = {oVar, oVar};
            Object objE7 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
            if (objE7 == null) {
                objE7 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 2387, 17 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), (char) (ExpandableListView.getPackedPositionGroup(0L) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
            }
            ((Method) objE7).invoke(null, objArr8);
        }
    }

    static void init$0() {
        $$a = new byte[]{99, SeosApduFactory.INS_GEN_ASYMMETRIC_KEY_PAIR, -46, -111};
        $$b = 1;
    }

    public final boolean b() {
        int i2 = f + 43;
        int i3 = i2 % 128;
        e = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        if (this.a != null) {
            f = (i3 + 95) % 128;
            return true;
        }
        int i4 = i3 + 25;
        f = i4 % 128;
        if (i4 % 2 != 0) {
            return false;
        }
        throw null;
    }

    public final T d() {
        int i2 = (f + 55) % 128;
        e = i2;
        T t = this.a;
        f = (i2 + 95) % 128;
        return t;
    }

    public final <R> r<R> e(n<? super T, r<R>> nVar) {
        f = (e + 125) % 128;
        if (!b()) {
            return e();
        }
        r<R> rVarApply = nVar.apply(this.a);
        int i2 = f + 103;
        e = i2 % 128;
        if (i2 % 2 == 0) {
            return rVarApply;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x002f, code lost:
    
        if (r5.a == null) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0034, code lost:
    
        if (r5.a == null) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0036, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            int r0 = com.assaabloy.seos.c.j.r.f
            int r0 = r0 + 97
            int r0 = r0 % 128
            com.assaabloy.seos.c.j.r.e = r0
            r0 = 1
            if (r4 != r5) goto Lc
            return r0
        Lc:
            r1 = 0
            if (r5 == 0) goto L49
            java.lang.Class<com.assaabloy.seos.c.j.r> r2 = com.assaabloy.seos.c.j.r.class
            java.lang.Class r3 = r5.getClass()
            if (r2 == r3) goto L18
            goto L49
        L18:
            com.assaabloy.seos.c.j.r r5 = (com.assaabloy.seos.c.j.r) r5
            T r4 = r4.a
            if (r4 != 0) goto L37
            int r2 = com.assaabloy.seos.c.j.r.f
            int r2 = r2 + 37
            int r3 = r2 % 128
            com.assaabloy.seos.c.j.r.e = r3
            int r2 = r2 % 2
            if (r2 == 0) goto L32
            T r2 = r5.a
            r3 = 35
            int r3 = r3 / r1
            if (r2 != 0) goto L37
            goto L36
        L32:
            T r2 = r5.a
            if (r2 != 0) goto L37
        L36:
            return r0
        L37:
            if (r4 != 0) goto L42
            int r4 = com.assaabloy.seos.c.j.r.f
            int r4 = r4 + 27
            int r4 = r4 % 128
            com.assaabloy.seos.c.j.r.e = r4
            return r1
        L42:
            T r5 = r5.a
            boolean r4 = r4.equals(r5)
            return r4
        L49:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.j.r.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        Object[] objArr = {this};
        int id = (int) Thread.currentThread().getId();
        return ((Integer) c((int) Runtime.getRuntime().freeMemory(), -1081661452, (int) Process.getElapsedCpuTime(), objArr, 1081661452, new Random().nextInt(241320954), id)).intValue();
    }

    static void a() {
        d = new char[]{62615, 29111, 65206, 31672, 57525, 28090, 60103, 22429, 56476, 22997, 50840, 17380, 51455, 13741, 45793, 16376, 42191, 8656, 44746, 11153, 37085, 7631, 39464, 1828, 35955, 2352, 30258, 62225, 30751, 58644, 25175, 61238, 21619, 53617, 24166, 56190, 16501, 52604, 19019};
        c = 8536062031345185221L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0027, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0032, code lost:
    
        return java.lang.Integer.valueOf(r4.a.hashCode());
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0016, code lost:
    
        if (r4.a == null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001b, code lost:
    
        if (r4.a == null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001d, code lost:
    
        com.assaabloy.seos.c.j.r.f = (r2 + 11) % 128;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static /* synthetic */ java.lang.Object d(java.lang.Object[] r4) {
        /*
            r0 = 0
            r4 = r4[r0]
            com.assaabloy.seos.c.j.r r4 = (com.assaabloy.seos.c.j.r) r4
            int r1 = com.assaabloy.seos.c.j.r.f
            int r1 = r1 + 73
            int r2 = r1 % 128
            com.assaabloy.seos.c.j.r.e = r2
            int r1 = r1 % 2
            if (r1 == 0) goto L19
            T r1 = r4.a
            r3 = 97
            int r3 = r3 / r0
            if (r1 != 0) goto L28
            goto L1d
        L19:
            T r1 = r4.a
            if (r1 != 0) goto L28
        L1d:
            int r2 = r2 + 11
            int r2 = r2 % 128
            com.assaabloy.seos.c.j.r.f = r2
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            return r4
        L28:
            T r4 = r4.a
            int r4 = r4.hashCode()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.j.r.d(java.lang.Object[]):java.lang.Object");
    }

    public final r<T> e(s<? super T> sVar) {
        e = (f + 75) % 128;
        T t = this.a;
        if (t != null && !sVar.test(t)) {
            return e();
        }
        int i2 = f + 71;
        e = i2 % 128;
        if (i2 % 2 == 0) {
            return this;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0025, code lost:
    
        return a(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x000f, code lost:
    
        if (r2 == null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0012, code lost:
    
        if (r2 == null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0014, code lost:
    
        r2 = e();
        com.assaabloy.seos.c.j.r.f = (com.assaabloy.seos.c.j.r.e + 59) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0020, code lost:
    
        return r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static <T> com.assaabloy.seos.c.j.r<T> e(T r2) {
        /*
            int r0 = com.assaabloy.seos.c.j.r.e
            int r0 = r0 + 119
            int r1 = r0 % 128
            com.assaabloy.seos.c.j.r.f = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L12
            r0 = 3
            int r0 = r0 / 0
            if (r2 != 0) goto L21
            goto L14
        L12:
            if (r2 != 0) goto L21
        L14:
            com.assaabloy.seos.c.j.r r2 = e()
            int r0 = com.assaabloy.seos.c.j.r.e
            int r0 = r0 + 59
            int r0 = r0 % 128
            com.assaabloy.seos.c.j.r.f = r0
            return r2
        L21:
            com.assaabloy.seos.c.j.r r2 = a(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.j.r.e(java.lang.Object):com.assaabloy.seos.c.j.r");
    }

    private static /* synthetic */ Object c(Object[] objArr) {
        r rVar = (r) objArr[0];
        h hVar = (h) objArr[1];
        int i2 = f + 123;
        int i3 = i2 % 128;
        e = i3;
        if (i2 % 2 == 0) {
            T t = rVar.a;
            if (t != null) {
                int i4 = i3 + 5;
                f = i4 % 128;
                if (i4 % 2 != 0) {
                    hVar.accept(t);
                } else {
                    hVar.accept(t);
                    throw null;
                }
            }
            return null;
        }
        T t2 = rVar.a;
        throw null;
    }

    public static <T> r<T> e() {
        int i2 = e + 83;
        f = i2 % 128;
        if (i2 % 2 != 0) {
            return (r<T>) b;
        }
        throw null;
    }

    public final boolean d(T t) {
        Object[] objArr = {this, t};
        int iMyPid = Process.myPid();
        return ((Boolean) c((int) Runtime.getRuntime().totalMemory(), -1193765318, (int) SystemClock.elapsedRealtime(), objArr, 1193765320, (int) SystemClock.uptimeMillis(), iMyPid)).booleanValue();
    }

    public final void d(h<? super T> hVar) {
        int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
        c((int) SystemClock.uptimeMillis(), 1545912277, (int) Process.getElapsedCpuTime(), new Object[]{this, hVar}, -1545912276, (int) Runtime.getRuntime().freeMemory(), iFreeMemory);
    }

    public final <R> r<R> c(n<? super T, ? extends R> nVar) {
        int i2 = f + 1;
        e = i2 % 128;
        if (i2 % 2 != 0) {
            b();
            throw null;
        }
        if (b()) {
            return a(nVar.apply(this.a));
        }
        r<R> rVarE = e();
        f = (e + 73) % 128;
        return rVarE;
    }

    public final T c(T t) {
        T t2 = this.a;
        if (t2 == null) {
            f = (e + 43) % 128;
            return t;
        }
        int i2 = e + 1;
        f = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 64 / 0;
        }
        return t2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X extends java.lang.Throwable */
    public final <X extends Throwable> T c(q<? extends X> qVar) throws Throwable {
        int i2 = e;
        int i3 = (i2 + 33) % 128;
        f = i3;
        T t = this.a;
        if (t == null) {
            int i4 = i3 + 31;
            e = i4 % 128;
            if (i4 % 2 == 0) {
                throw qVar.get();
            }
            qVar.get();
            throw null;
        }
        f = (i2 + 25) % 128;
        return t;
    }

    public final T c() throws Throwable {
        int i2 = e;
        int i3 = i2 + 45;
        f = i3 % 128;
        if (i3 % 2 != 0) {
            T t = this.a;
            if (t != null) {
                int i4 = i2 + 91;
                f = i4 % 128;
                if (i4 % 2 != 0) {
                    return t;
                }
                throw null;
            }
            Object[] objArr = new Object[1];
            h(39 - (ViewConfiguration.getEdgeSlop() >> 16), (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), View.MeasureSpec.getSize(0), objArr);
            throw new NoSuchElementException(((String) objArr[0]).intern());
        }
        throw null;
    }
}
