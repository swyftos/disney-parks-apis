package com.assaabloy.mobilekeys.api.internal.d;

import android.graphics.Color;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public class n implements d {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static char[] c;
    private static final Log4KeysLogger d;
    private static int f;
    private static int g;
    private static int h;
    private static char i;
    private static int j;
    private final ScheduledExecutorService a = Executors.newSingleThreadScheduledExecutor(new ThreadFactory() { // from class: com.assaabloy.mobilekeys.api.internal.d.k
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return n.c(runnable);
        }
    });
    private c b;
    private final Executor e;

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0022
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(byte r6, int r7, byte r8) {
        /*
            int r8 = r8 + 69
            int r6 = r6 + 4
            int r7 = r7 * 2
            int r0 = r7 + 1
            byte[] r1 = com.assaabloy.mobilekeys.api.internal.d.n.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L14
            r8 = r6
            r3 = r1
            r4 = r2
            r1 = r7
            goto L2c
        L14:
            r3 = r2
        L15:
            byte r4 = (byte) r8
            r0[r3] = r4
            int r6 = r6 + 1
            if (r3 != r7) goto L22
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L22:
            int r3 = r3 + 1
            r4 = r1[r6]
            r5 = r8
            r8 = r6
            r6 = r4
            r4 = r3
            r3 = r1
            r1 = r5
        L2c:
            int r6 = -r6
            int r6 = r6 + r1
            r1 = r8
            r8 = r6
            r6 = r1
            r1 = r3
            r3 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.d.n.$$c(byte, int, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        h = 0;
        j = 1;
        f = 0;
        g = 1;
        c();
        Intrinsics.checkNotNullParameter(n.class, ResidentOffersDataFactory.EMPTY_STRING);
        try {
            Object[] objArr = {n.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            if (objE == null) {
                objE = com.assaabloy.mobilekeys.api.internal.e.a(704 - Color.argb(0, 0, 0, 0), 42 - View.MeasureSpec.getMode(0), (char) (4770 - View.getDefaultSize(0, 0)), -1006623861, false, "b", new Class[]{Class.class});
            }
            d = (Log4KeysLogger) ((Method) objE).invoke(null, objArr);
            int i2 = j + 73;
            h = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 9 / 0;
            }
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    public n(Executor executor) {
        this.e = executor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Thread c(Runnable runnable) throws Throwable {
        Object[] objArr = new Object[1];
        k((byte) (TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 26), ExpandableListView.getPackedPositionChild(0L) + 11, "\u0007\u0010\t\u000e\u0015\u0003\u0017\u0002\f\u0001", objArr);
        Thread thread = new Thread(runnable, ((String) objArr[0]).intern());
        f = (g + 107) % 128;
        return thread;
    }

    static void init$0() {
        $$a = new byte[]{99, 85, 114, 58};
        $$b = 16;
    }

    private static void k(byte b, int i2, String str, Object[] objArr) throws Throwable {
        int i3;
        long j2;
        int i4 = $11 + 89;
        $10 = i4 % 128;
        char c2 = 2;
        if (i4 % 2 != 0) {
            throw null;
        }
        char[] charArray = str != null ? str.toCharArray() : str;
        com.e.b.f fVar = new com.e.b.f();
        char[] cArr = c;
        Class cls = Integer.TYPE;
        int i5 = -725354824;
        int i10 = -1;
        int i11 = 0;
        if (cArr != null) {
            int length = cArr.length;
            char[] cArr2 = new char[length];
            $10 = ($11 + 125) % 128;
            int i12 = 0;
            while (i12 < length) {
                $10 = ($11 + 47) % 128;
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr[i12])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(i5);
                    if (objE == null) {
                        byte b2 = (byte) i10;
                        byte b3 = (byte) (b2 + 1);
                        objE = com.assaabloy.mobilekeys.api.internal.e.a((TypedValue.complexToFloat(i11) > 0.0f ? 1 : (TypedValue.complexToFloat(i11) == 0.0f ? 0 : -1)) + 2118, 20 - Color.blue(i11), (char) (TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i11) + 15338), 1923600289, false, $$c(b2, b3, (byte) (b3 + 1)), new Class[]{cls});
                    }
                    cArr2[i12] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i12++;
                    i5 = i5;
                    c2 = c2;
                    i10 = -1;
                    i11 = 0;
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
        int i13 = i5;
        Object[] objArr3 = {Integer.valueOf(i)};
        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i13);
        long j3 = 0;
        if (objE2 == null) {
            byte b4 = (byte) (-1);
            byte b5 = (byte) (b4 + 1);
            objE2 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 2118, 20 - View.combineMeasuredStates(0, 0), (char) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 15337), 1923600289, false, $$c(b4, b5, (byte) (b5 + 1)), new Class[]{cls});
        }
        char cCharValue = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
        char[] cArr3 = new char[i2];
        if (i2 % 2 != 0) {
            i3 = i2 - 1;
            cArr3[i3] = (char) (charArray[i3] - b);
        } else {
            i3 = i2;
        }
        char c4 = 1;
        if (i3 > 1) {
            $10 = ($11 + 31) % 128;
            fVar.a = 0;
            while (true) {
                int i14 = fVar.a;
                if (i14 >= i3) {
                    break;
                }
                int i15 = ($10 + 55) % 128;
                $11 = i15;
                char c5 = charArray[i14];
                fVar.c = c5;
                char c10 = charArray[i14 + 1];
                fVar.d = c10;
                if (c5 == c10) {
                    int i16 = i15 + 123;
                    j2 = j3;
                    $10 = i16 % 128;
                    if (i16 % 2 != 0) {
                        cArr3[i14] = (char) (c5 + b);
                        cArr3[i14] = (char) (c10 << b);
                    } else {
                        cArr3[i14] = (char) (c5 - b);
                        cArr3[i14 + 1] = (char) (c10 - b);
                    }
                    c4 = c4;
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
                    objArr4[c3] = Integer.valueOf(cCharValue);
                    objArr4[c4] = fVar;
                    objArr4[0] = fVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1841057700);
                    if (objE3 == null) {
                        int maximumDrawingCacheSize = (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 2386;
                        int gidForName = Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 18;
                        char maximumDrawingCacheSize2 = (char) (4679 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24));
                        Class cls2 = Integer.TYPE;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(maximumDrawingCacheSize, gidForName, maximumDrawingCacheSize2, -875006275, false, "H", new Class[]{Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                    int i17 = fVar.j;
                    if (iIntValue == i17) {
                        $11 = ($10 + 1) % 128;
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
                        Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(484423241);
                        if (objE4 == null) {
                            int iAlpha = Color.alpha(0) + 1199;
                            int i18 = 19 - (ViewConfiguration.getZoomControlsTimeout() > j2 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == j2 ? 0 : -1));
                            char c11 = (char) ((SystemClock.uptimeMillis() > j2 ? 1 : (SystemClock.uptimeMillis() == j2 ? 0 : -1)) - 1);
                            byte b10 = (byte) (-1);
                            byte b11 = (byte) (b10 + 1);
                            String str$$c = $$c(b10, b11, b11);
                            Class cls3 = Integer.TYPE;
                            objE4 = com.assaabloy.mobilekeys.api.internal.e.a(iAlpha, i18, c11, -1162113200, false, str$$c, new Class[]{Object.class, Object.class, cls3, cls3, Object.class, Object.class, cls3, cls3, Object.class, cls3, Object.class});
                        }
                        int iIntValue2 = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                        int i19 = (fVar.e * cCharValue) + fVar.j;
                        int i20 = fVar.a;
                        cArr3[i20] = cArr[iIntValue2];
                        cArr3[i20 + 1] = cArr[i19];
                    } else {
                        int i21 = fVar.b;
                        int i22 = fVar.e;
                        if (i21 == i22) {
                            int i23 = ((fVar.h + cCharValue) - 1) % cCharValue;
                            fVar.h = i23;
                            int i24 = ((i17 + cCharValue) - 1) % cCharValue;
                            fVar.j = i24;
                            int i25 = (i22 * cCharValue) + i24;
                            int i26 = fVar.a;
                            cArr3[i26] = cArr[(i21 * cCharValue) + i23];
                            cArr3[i26 + 1] = cArr[i25];
                        } else {
                            int i27 = (i21 * cCharValue) + i17;
                            int i28 = (i22 * cCharValue) + fVar.h;
                            int i29 = fVar.a;
                            cArr3[i29] = cArr[i27];
                            cArr3[i29 + 1] = cArr[i28];
                        }
                    }
                }
                fVar.a += 2;
                j3 = j2;
                c4 = c4;
            }
        }
        for (int i30 = 0; i30 < i2; i30++) {
            cArr3[i30] = (char) (cArr3[i30] ^ 13722);
        }
        objArr[0] = new String(cArr3);
    }

    @Override // com.assaabloy.mobilekeys.api.internal.d.d
    public final synchronized boolean b() {
        int i2 = g + 61;
        f = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        return false;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.d.d
    public final synchronized void d(b bVar) {
        Log4KeysLogger log4KeysLogger = d;
        Object[] objArr = new Object[1];
        k((byte) ((ViewConfiguration.getDoubleTapTimeout() >> 16) + 84), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 18, "\u000b\u0012\u0018\t\u0000\b\u000b\f\u0014\u0003\u0007\u000f\t\u0005\n\u0004\u0014\u0010", objArr);
        log4KeysLogger.debug(((String) objArr[0]).intern(), bVar.getClass().getSimpleName());
        this.a.execute(new c(bVar, this.e));
        f = (g + 101) % 128;
    }

    static void c() {
        c = new char[]{62899, 62945, 62967, 62950, 62960, 62951, 62929, 62961, 62944, 62968, 62970, 62973, 62975, 62934, 62889, 62958, 62955, 62962, 62965, 62966, 62971, 62952, 62972, 62964, 62912};
        i = (char) 49164;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.d.d
    public final void b(b bVar) throws Throwable {
        Log4KeysLogger log4KeysLogger = d;
        Object[] objArr = new Object[1];
        k((byte) (ExpandableListView.getPackedPositionGroup(0L) + 33), 27 - (Process.myPid() >> 22), "\u0004\t\u0018\u000f\u0003\u0004\r\u000b\r\u0015\u0002\u0005\u0013\u0002\u0007\u0018㘝㘝\u0005\n\u0012\u0007\u000e\u0013\u0001\u0014㘈", objArr);
        log4KeysLogger.debug(((String) objArr[0]).intern(), bVar.getClass().getSimpleName());
        this.a.execute(new f(this.a, new g(this, bVar), h.c()));
        f = (g + 47) % 128;
    }
}
