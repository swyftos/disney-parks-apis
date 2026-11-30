package com.assaabloy.mobilekeys.api.ble.b.a.d.c;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.mobilekeys.api.internal.e.h;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.f;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public class d implements com.assaabloy.mobilekeys.api.internal.e.b<a<c>> {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static final Log4KeysLogger c;
    private static char f;
    private static char[] g;
    private static int h;
    private static int i;
    private static int l;
    private static int o;
    private com.assaabloy.mobilekeys.api.internal.e.d<a<c>> a;
    private com.assaabloy.mobilekeys.api.internal.e.d<a<c>> b;
    private com.assaabloy.mobilekeys.api.internal.e.d<a<c>> d;
    private com.assaabloy.mobilekeys.api.internal.e.d<a<c>> e;
    private b<c> j;

    public interface b<T> {
        void c(T t, long j);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0021  */
    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0021 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0021
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(short r6, int r7, int r8) {
        /*
            int r6 = 70 - r6
            int r7 = r7 * 4
            int r0 = r7 + 1
            int r8 = r8 + 4
            byte[] r1 = com.assaabloy.mobilekeys.api.ble.b.a.d.c.d.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L13
            r3 = r1
            r4 = r2
            r1 = r8
            goto L2a
        L13:
            r3 = r2
        L14:
            byte r4 = (byte) r6
            r0[r3] = r4
            int r8 = r8 + 1
            if (r3 != r7) goto L21
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L21:
            int r3 = r3 + 1
            r4 = r1[r8]
            r5 = r1
            r1 = r8
            r8 = r4
            r4 = r3
            r3 = r5
        L2a:
            int r6 = r6 + r8
            r8 = r1
            r1 = r3
            r3 = r4
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.a.d.c.d.$$c(short, int, int):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        o = 0;
        l = 1;
        i = 0;
        h = 1;
        i();
        Intrinsics.checkNotNullParameter(d.class, ResidentOffersDataFactory.EMPTY_STRING);
        try {
            Object[] objArr = {d.class};
            Object objE = e.e(1650727570);
            if (objE == null) {
                objE = e.a(704 - Gravity.getAbsoluteGravity(0, 0), ((byte) KeyEvent.getModifierMetaStateMask()) + 43, (char) (4769 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING)), -1006623861, false, "b", new Class[]{Class.class});
            }
            c = (Log4KeysLogger) ((Method) objE).invoke(null, objArr);
            l = (o + 103) % 128;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    static void i() {
        g = new char[]{62954, 62945, 62928, 62966, 62948, 62964, 62973, 62967, 62950, 62960, 62911, 62958, 62949, 62975, 62952, 62944, 62951, 62971, 62962, 62899, 62972, 62970, 62974, 62947, 62912};
        f = (char) 49164;
    }

    static void init$0() {
        $$a = new byte[]{99, 85, 114, 58};
        $$b = SignalFilter.MAX_RSSI;
    }

    private static void k(byte b2, int i2, String str, Object[] objArr) throws Throwable {
        int i3;
        int i4 = $11 + 77;
        $10 = i4 % 128;
        char c2 = 2;
        if (i4 % 2 != 0) {
            throw null;
        }
        char[] charArray = str != null ? str.toCharArray() : str;
        f fVar = new f();
        char[] cArr = g;
        Class cls = Integer.TYPE;
        int i5 = -725354824;
        int i10 = 0;
        if (cArr != null) {
            int length = cArr.length;
            char[] cArr2 = new char[length];
            int i11 = 0;
            while (i11 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr[i11])};
                    Object objE = e.e(i5);
                    if (objE == null) {
                        byte b3 = (byte) i10;
                        byte b4 = b3;
                        objE = e.a((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 2117, 20 - KeyEvent.normalizeMetaState(i10), (char) (15338 - (ViewConfiguration.getPressedStateDuration() >> 16)), 1923600289, false, $$c(b3, b4, (byte) (b4 - 1)), new Class[]{cls});
                    }
                    cArr2[i11] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i11++;
                    i5 = i5;
                    c2 = c2;
                    i10 = i10;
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
        char c3 = c2;
        int i12 = i5;
        int i13 = i10;
        Object[] objArr3 = {Integer.valueOf(f)};
        Object objE2 = e.e(i12);
        boolean z = false;
        if (objE2 == null) {
            byte b5 = (byte) i13;
            byte b10 = b5;
            objE2 = e.a(ImageFormat.getBitsPerPixel(i13) + 2119, Color.rgb(i13, i13, i13) + 16777236, (char) ((TypedValue.complexToFloat(i13) > 0.0f ? 1 : (TypedValue.complexToFloat(i13) == 0.0f ? 0 : -1)) + 15338), 1923600289, false, $$c(b5, b10, (byte) (b10 - 1)), new Class[]{cls});
        }
        char cCharValue = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
        char[] cArr3 = new char[i2];
        if (i2 % 2 != 0) {
            i3 = i2 - 1;
            cArr3[i3] = (char) (charArray[i3] - b2);
            $11 = ($10 + 103) % 128;
        } else {
            i3 = i2;
        }
        char c4 = 1;
        if (i3 > 1) {
            int i14 = $11 + 3;
            $10 = i14 % 128;
            if (i14 % 2 != 0) {
                fVar.a = 1;
            } else {
                fVar.a = 0;
            }
            while (true) {
                int i15 = fVar.a;
                if (i15 >= i3) {
                    break;
                }
                int i16 = ($11 + 41) % 128;
                $10 = i16;
                char c5 = charArray[i15];
                fVar.c = c5;
                char c10 = charArray[i15 + 1];
                fVar.d = c10;
                if (c5 == c10) {
                    int i17 = i16 + 71;
                    $11 = i17 % 128;
                    if (i17 % 2 == 0) {
                        cArr3[i15] = (char) (c5 - b2);
                        cArr3[i15 % 0] = (char) (c10 >>> b2);
                    } else {
                        cArr3[i15] = (char) (c5 - b2);
                        cArr3[i15 + 1] = (char) (c10 - b2);
                    }
                    z = z;
                    c4 = c4;
                } else {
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
                    objArr4[c3] = Integer.valueOf(cCharValue);
                    objArr4[c4] = fVar;
                    objArr4[0] = fVar;
                    Object objE3 = e.e(1841057700);
                    if (objE3 == null) {
                        int fadingEdgeLength = 2386 - (ViewConfiguration.getFadingEdgeLength() >> 16);
                        int fadingEdgeLength2 = (ViewConfiguration.getFadingEdgeLength() >> 16) + 17;
                        char scrollBarFadeDuration = (char) (4679 - (ViewConfiguration.getScrollBarFadeDuration() >> 16));
                        Class cls2 = Integer.TYPE;
                        objE3 = e.a(fadingEdgeLength, fadingEdgeLength2, scrollBarFadeDuration, -875006275, false, "H", new Class[]{Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                    int i18 = fVar.j;
                    if (iIntValue == i18) {
                        Object[] objArr5 = new Object[11];
                        objArr5[10] = fVar;
                        objArr5[9] = Integer.valueOf(cCharValue);
                        objArr5[8] = fVar;
                        objArr5[7] = Integer.valueOf(cCharValue);
                        objArr5[6] = Integer.valueOf(cCharValue);
                        objArr5[5] = fVar;
                        objArr5[4] = fVar;
                        objArr5[3] = Integer.valueOf(cCharValue);
                        objArr5[c3] = Integer.valueOf(cCharValue);
                        objArr5[c4] = fVar;
                        objArr5[0] = fVar;
                        Object objE4 = e.e(484423241);
                        if (objE4 == null) {
                            int i19 = (AudioTrack.getMinVolume() > z ? 1 : (AudioTrack.getMinVolume() == z ? 0 : -1)) + 1199;
                            int iLastIndexOf = 17 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0');
                            char cCombineMeasuredStates = (char) View.combineMeasuredStates(0, 0);
                            byte b11 = (byte) ($$b & 1);
                            byte b12 = (byte) (b11 - 1);
                            String str$$c = $$c(b11, b12, (byte) (b12 - 1));
                            Class cls3 = Integer.TYPE;
                            objE4 = e.a(i19, iLastIndexOf, cCombineMeasuredStates, -1162113200, false, str$$c, new Class[]{Object.class, Object.class, cls3, cls3, Object.class, Object.class, cls3, cls3, Object.class, cls3, Object.class});
                        }
                        int iIntValue2 = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                        int i20 = (fVar.e * cCharValue) + fVar.j;
                        int i21 = fVar.a;
                        cArr3[i21] = cArr[iIntValue2];
                        cArr3[i21 + 1] = cArr[i20];
                    } else {
                        int i22 = fVar.b;
                        int i23 = fVar.e;
                        if (i22 == i23) {
                            int i24 = ((fVar.h + cCharValue) - 1) % cCharValue;
                            fVar.h = i24;
                            int i25 = ((i18 + cCharValue) - 1) % cCharValue;
                            fVar.j = i25;
                            int i26 = (i23 * cCharValue) + i25;
                            int i27 = fVar.a;
                            cArr3[i27] = cArr[(i22 * cCharValue) + i24];
                            cArr3[i27 + 1] = cArr[i26];
                        } else {
                            int i28 = (i22 * cCharValue) + i18;
                            int i29 = (i23 * cCharValue) + fVar.h;
                            int i30 = fVar.a;
                            cArr3[i30] = cArr[i28];
                            cArr3[i30 + 1] = cArr[i29];
                        }
                    }
                }
                fVar.a += 2;
                $10 = ($11 + 61) % 128;
                z = z;
                c4 = c4;
            }
        }
        for (int i31 = 0; i31 < i2; i31++) {
            cArr3[i31] = (char) (cArr3[i31] ^ 13722);
        }
        objArr[0] = new String(cArr3);
    }

    public final synchronized void a() {
        i = (h + 13) % 128;
        b(this.a, c.b);
        int i2 = i + 25;
        h = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    public final synchronized void b() {
        i = (h + 105) % 128;
        e(this.b, c.a);
        int i2 = h + 3;
        i = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 9 / 0;
        }
    }

    @Override // com.assaabloy.mobilekeys.api.internal.e.b
    public final /* synthetic */ void c(a<c> aVar) {
        h = (i + 21) % 128;
        d(aVar);
        i = (h + 57) % 128;
    }

    public final void d(h hVar, b<c> bVar, long j, long j2, long j3, long j4) {
        this.j = bVar;
        this.e = new com.assaabloy.mobilekeys.api.internal.e.d<>(hVar, this, j, true);
        this.a = new com.assaabloy.mobilekeys.api.internal.e.d<>(hVar, this, j2, true);
        this.b = new com.assaabloy.mobilekeys.api.internal.e.d<>(hVar, this, j3, true);
        this.d = new com.assaabloy.mobilekeys.api.internal.e.d<>(hVar, this, j4, true);
        h = (i + 33) % 128;
    }

    public final synchronized void e() {
        i = (h + 35) % 128;
        b(this.b, c.a);
        h = (i + 59) % 128;
    }

    public final synchronized void f() {
        i = (h + 81) % 128;
        e(this.a, c.b);
        int i2 = h + 39;
        i = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    public final void g() throws Throwable {
        h = (i + 23) % 128;
        Log4KeysLogger log4KeysLogger = c;
        Object[] objArr = new Object[1];
        k((byte) (((byte) KeyEvent.getModifierMetaStateMask()) + 104), (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 50, "\u0003\f\u0000\u0014\u0001\u000b\t\u000f\u0015\u0001\u0017\u0016\u0007\u0006\u0011\u0018\u0015\u0005\u0001\u0015\u0015\u0000\u000e\u000f\u0017\u0012\u000e\u0012\u0003\b\u0007\b\u0001\u000b\t\u000f\u0015\u0001\u0017\u0002\u0000\u0010\u0018\u000e\u0010\b\b\u0004\u0012\b㙥", objArr);
        log4KeysLogger.trace(((String) objArr[0]).intern());
        b();
        j();
        h();
        f();
        h = (i + 125) % 128;
    }

    public final synchronized void h() {
        i = (h + 105) % 128;
        e(this.e, c.d);
        h = (i + 65) % 128;
    }

    public final synchronized void j() {
        h = (i + 35) % 128;
        e(this.d, c.e);
        int i2 = h + 95;
        i = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 28 / 0;
        }
    }

    public final synchronized void c() {
        h = (i + 27) % 128;
        b(this.d, c.e);
        i = (h + 15) % 128;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x006e, code lost:
    
        if ((r8 % 2) != 0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0070, code lost:
    
        r8 = 47 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0073, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0074, code lost:
    
        r0 = new java.lang.StringBuilder();
        r0.append(r9.c);
        r4 = new java.lang.Object[1];
        k((byte) (android.text.TextUtils.getCapsMode(com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 59), android.view.MotionEvent.axisFromString(com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory.EMPTY_STRING) + 23, "\u000f\u0011\u0016\u0017\u0004\u0002\u000f\u0013\u000b\u0003\b\u0017\u0005\u0002\u0010\u0004\t\u0007\u000b\u0001\u0007\u0006", r4);
        r0.append(((java.lang.String) r4[0]).intern());
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x00a8, code lost:
    
        throw new com.assaabloy.mobilekeys.api.ble.b.a.c(r0.toString(), true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r8.d == false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        if (r8.d == false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001a, code lost:
    
        r0 = new com.assaabloy.mobilekeys.api.ble.b.a.d.c.a(r9, r8.a);
        r3 = com.assaabloy.mobilekeys.api.ble.b.a.d.c.d.c;
        r6 = new java.lang.Object[1];
        k((byte) ((android.graphics.PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (android.graphics.PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 87), android.graphics.Color.green(0) + 42, "\u0004\u000e\u0012\u0002\b\t\u000b\u0017\u0007\u0006\u0018\u0013\u000e\u0010\u0015\u0001\u0017\u0002\u0004\u0010\n\f\u0018\t\u0001\u0015\u0012\u000f\u0001\u000b\u0012\u0001\u0002\u000b\u0017\u0012\u0018\u0013\u000e\u0010\u0014\u0011", r6);
        r3.trace(((java.lang.String) r6[0]).intern(), r9.c, java.lang.Integer.valueOf(r0.hashCode()), java.lang.Long.valueOf(r8.a));
        r3 = r8.a;
        r8.b = r0;
        r8.d = true;
        r8.c.c(r8, r3);
        r8 = com.assaabloy.mobilekeys.api.ble.b.a.d.c.d.i + 41;
        com.assaabloy.mobilekeys.api.ble.b.a.d.c.d.h = r8 % 128;
     */
    /* JADX WARN: Type inference failed for: r0v4, types: [TCallbackObject, com.assaabloy.mobilekeys.api.ble.b.a.d.c.a, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void b(com.assaabloy.mobilekeys.api.internal.e.d<com.assaabloy.mobilekeys.api.ble.b.a.d.c.a<com.assaabloy.mobilekeys.api.ble.b.a.d.c.c>> r8, com.assaabloy.mobilekeys.api.ble.b.a.d.c.c r9) throws java.lang.Throwable {
        /*
            int r0 = com.assaabloy.mobilekeys.api.ble.b.a.d.c.d.i
            int r0 = r0 + 45
            int r1 = r0 % 128
            com.assaabloy.mobilekeys.api.ble.b.a.d.c.d.h = r1
            int r0 = r0 % 2
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L16
            boolean r0 = r8.d
            r3 = 8
            int r3 = r3 / r2
            if (r0 != 0) goto L74
            goto L1a
        L16:
            boolean r0 = r8.d
            if (r0 != 0) goto L74
        L1a:
            com.assaabloy.mobilekeys.api.ble.b.a.d.c.a r0 = new com.assaabloy.mobilekeys.api.ble.b.a.d.c.a
            long r3 = r8.a
            r0.<init>(r9, r3)
            com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger r3 = com.assaabloy.mobilekeys.api.ble.b.a.d.c.d.c
            r4 = 0
            float r5 = android.graphics.PointF.length(r4, r4)
            int r4 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
            int r4 = r4 + 87
            byte r4 = (byte) r4
            int r5 = android.graphics.Color.green(r2)
            int r5 = r5 + 42
            java.lang.Object[] r6 = new java.lang.Object[r1]
            java.lang.String r7 = "\u0004\u000e\u0012\u0002\b\t\u000b\u0017\u0007\u0006\u0018\u0013\u000e\u0010\u0015\u0001\u0017\u0002\u0004\u0010\n\f\u0018\t\u0001\u0015\u0012\u000f\u0001\u000b\u0012\u0001\u0002\u000b\u0017\u0012\u0018\u0013\u000e\u0010\u0014\u0011"
            k(r4, r5, r7, r6)
            r4 = r6[r2]
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r4 = r4.intern()
            java.lang.String r9 = r9.c
            int r5 = r0.hashCode()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            long r6 = r8.a
            java.lang.Long r6 = java.lang.Long.valueOf(r6)
            java.lang.Object[] r9 = new java.lang.Object[]{r9, r5, r6}
            r3.trace(r4, r9)
            long r3 = r8.a
            r8.b = r0
            r8.d = r1
            com.assaabloy.mobilekeys.api.internal.e.h r9 = r8.c
            r9.c(r8, r3)
            int r8 = com.assaabloy.mobilekeys.api.ble.b.a.d.c.d.i
            int r8 = r8 + 41
            int r9 = r8 % 128
            com.assaabloy.mobilekeys.api.ble.b.a.d.c.d.h = r9
            int r8 = r8 % 2
            if (r8 != 0) goto L73
            r8 = 47
            int r8 = r8 / r2
        L73:
            return
        L74:
            com.assaabloy.mobilekeys.api.ble.b.a.c r8 = new com.assaabloy.mobilekeys.api.ble.b.a.c
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r9 = r9.c
            r0.append(r9)
            java.lang.String r9 = ""
            int r3 = android.text.TextUtils.getCapsMode(r9, r2, r2)
            int r3 = r3 + 59
            byte r3 = (byte) r3
            int r9 = android.view.MotionEvent.axisFromString(r9)
            int r9 = r9 + 23
            java.lang.Object[] r4 = new java.lang.Object[r1]
            java.lang.String r5 = "\u000f\u0011\u0016\u0017\u0004\u0002\u000f\u0013\u000b\u0003\b\u0017\u0005\u0002\u0010\u0004\t\u0007\u000b\u0001\u0007\u0006"
            k(r3, r9, r5, r4)
            r9 = r4[r2]
            java.lang.String r9 = (java.lang.String) r9
            java.lang.String r9 = r9.intern()
            r0.append(r9)
            java.lang.String r9 = r0.toString()
            r8.<init>(r9, r1)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.a.d.c.d.b(com.assaabloy.mobilekeys.api.internal.e.d, com.assaabloy.mobilekeys.api.ble.b.a.d.c.c):void");
    }

    private static void e(com.assaabloy.mobilekeys.api.internal.e.d<a<c>> dVar, c cVar) throws Throwable {
        int i2 = i;
        h = (i2 + 101) % 128;
        if (dVar.d) {
            h = (i2 + 51) % 128;
            Log4KeysLogger log4KeysLogger = c;
            Object[] objArr = new Object[1];
            k((byte) (64 - View.MeasureSpec.makeMeasureSpec(0, 0)), View.resolveSize(0, 0) + 20, "\u0003\u0011\u0007\u0005\b\u0012\u000b\u0017\u0007\u0006㗺㗺\n\f\u000f\u0011\u0016\u0017\u0004\u0002", objArr);
            log4KeysLogger.trace(((String) objArr[0]).intern(), cVar.c);
            dVar.d = false;
            dVar.c.d(dVar);
        }
    }

    public final synchronized void d() {
        try {
            int i2 = i + 79;
            h = i2 % 128;
            if (i2 % 2 == 0) {
                b(this.e, c.d);
                int i3 = 69 / 0;
            } else {
                b(this.e, c.d);
            }
            int i4 = h + 41;
            i = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private void d(a<c> aVar) {
        h = (i + 3) % 128;
        this.j.c(aVar.b, aVar.e);
        int i2 = i + 115;
        h = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 59 / 0;
        }
    }
}
