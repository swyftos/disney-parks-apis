package com.assaabloy.mobilekeys.api.internal.c;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.mobilekeys.api.internal.e;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.f;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public class d extends BroadcastReceiver implements c {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static final Log4KeysLogger a;
    private static char c;
    private static char[] d;
    private static int f;
    private static int h;
    private static int i;
    private static int j;
    private a b;
    private final Context e;

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0026). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(byte r5, int r6, byte r7) {
        /*
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.c.d.$$a
            int r5 = r5 * 4
            int r5 = 4 - r5
            int r6 = r6 * 4
            int r1 = 1 - r6
            int r7 = r7 + 69
            byte[] r1 = new byte[r1]
            r2 = 0
            int r6 = 0 - r6
            if (r0 != 0) goto L16
            r3 = r6
            r4 = r2
            goto L26
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r7
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r6) goto L24
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L24:
            r3 = r0[r5]
        L26:
            int r3 = -r3
            int r7 = r7 + r3
            int r5 = r5 + 1
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.c.d.$$c(byte, int, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        f = 0;
        i = 1;
        j = 0;
        h = 1;
        e();
        Intrinsics.checkNotNullParameter(d.class, ResidentOffersDataFactory.EMPTY_STRING);
        try {
            Object[] objArr = {d.class};
            Object objE = e.e(1650727570);
            if (objE == null) {
                objE = e.a(Color.rgb(0, 0, 0) + 16777920, 41 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), (char) (4771 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))), -1006623861, false, "b", new Class[]{Class.class});
            }
            a = (Log4KeysLogger) ((Method) objE).invoke(null, objArr);
            f = (i + 27) % 128;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    public d(Context context) {
        this.e = context;
    }

    static void e() {
        d = new char[]{62964, 62889, 62944, 62939, 62972, 62952, 62938, 62924, 62951, 62922, 62966, 62973, 62950, 62919, 62941, 62917, 62975, 62974, 62960, 62932, 62940, 62909, 62949, 62958, 62945, 62970, 62899, 62930, 62928, 62968, 62934, 62954, 62967, 62948, 62962, 62961};
        c = (char) 49167;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x011f A[PHI: r47
  0x011f: PHI (r47v3 float) = (r47v2 float), (r47v6 float) binds: [B:38:0x011d, B:35:0x010e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:40:0x013a A[PHI: r47
  0x013a: PHI (r47v5 float) = (r47v2 float), (r47v6 float) binds: [B:38:0x011d, B:35:0x010e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:43:0x0187 A[Catch: all -> 0x02d1, TryCatch #0 {all -> 0x02d1, blocks: (B:11:0x0036, B:13:0x0044, B:15:0x0076, B:19:0x0090, B:21:0x00a1, B:22:0x00ce, B:41:0x013c, B:43:0x0187, B:45:0x01d0, B:48:0x01e3, B:50:0x021a, B:51:0x025c), top: B:68:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:48:0x01e3 A[Catch: all -> 0x02d1, TRY_ENTER, TryCatch #0 {all -> 0x02d1, blocks: (B:11:0x0036, B:13:0x0044, B:15:0x0076, B:19:0x0090, B:21:0x00a1, B:22:0x00ce, B:41:0x013c, B:43:0x0187, B:45:0x01d0, B:48:0x01e3, B:50:0x021a, B:51:0x025c), top: B:68:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x021a A[Catch: all -> 0x02d1, TryCatch #0 {all -> 0x02d1, blocks: (B:11:0x0036, B:13:0x0044, B:15:0x0076, B:19:0x0090, B:21:0x00a1, B:22:0x00ce, B:41:0x013c, B:43:0x0187, B:45:0x01d0, B:48:0x01e3, B:50:0x021a, B:51:0x025c), top: B:68:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x027b  */
    /* JADX WARN: Code duplicated, block: B:55:0x0282  */
    /* JADX WARN: Code duplicated, block: B:56:0x029e  */
    private static void g(byte b, int i2, String str, Object[] objArr) throws Throwable {
        char[] charArray;
        int i3;
        float f2;
        long j2;
        Object objE;
        int iIntValue;
        int i4;
        int i5;
        int i10;
        Object objE2;
        if (str != null) {
            $10 = ($11 + 93) % 128;
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        f fVar = new f();
        char[] cArr2 = d;
        Class cls = Integer.TYPE;
        int i11 = -725354824;
        int i12 = 0;
        if (cArr2 != null) {
            $11 = ($10 + 111) % 128;
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            int i13 = 0;
            while (i13 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr2[i13])};
                    Object objE3 = e.e(i11);
                    if (objE3 == null) {
                        byte b2 = (byte) i12;
                        byte b3 = b2;
                        objE3 = e.a(KeyEvent.getDeadChar(i12, i12) + 2118, 19 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'), (char) (15337 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0')), 1923600289, false, $$c(b2, b3, (byte) (b3 + 1)), new Class[]{cls});
                    }
                    cArr3[i13] = ((Character) ((Method) objE3).invoke(null, objArr2)).charValue();
                    i13++;
                    i11 = i11;
                    i12 = 0;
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
        int i14 = i11;
        Object[] objArr3 = {Integer.valueOf(c)};
        Object objE4 = e.e(i14);
        float f3 = 0.0f;
        long j3 = 0;
        if (objE4 == null) {
            byte b4 = (byte) 0;
            byte b5 = b4;
            objE4 = e.a(2119 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), View.getDefaultSize(0, 0) + 20, (char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 15337), 1923600289, false, $$c(b4, b5, (byte) (b5 + 1)), new Class[]{cls});
        }
        char cCharValue = ((Character) ((Method) objE4).invoke(null, objArr3)).charValue();
        char[] cArr4 = new char[i2];
        if (i2 % 2 != 0) {
            i3 = i2 - 1;
            cArr4[i3] = (char) (cArr[i3] - b);
        } else {
            i3 = i2;
        }
        if (i3 > 1) {
            fVar.a = 0;
            while (true) {
                int i15 = fVar.a;
                if (i15 >= i3) {
                    break;
                }
                int i16 = $10;
                int i17 = i16 + 47;
                $11 = i17 % 128;
                if (i17 % 2 == 0) {
                    char c2 = cArr[i15];
                    fVar.c = c2;
                    f2 = f3;
                    char c3 = cArr[i15 - 1];
                    fVar.d = c3;
                    if (c2 == c3) {
                        $11 = (i16 + 95) % 128;
                        cArr4[i15] = (char) (fVar.c - b);
                        cArr4[i15 + 1] = (char) (fVar.d - b);
                        j2 = j3;
                    } else {
                        Object[] objArr4 = {fVar, fVar, Integer.valueOf(cCharValue), fVar, fVar, Integer.valueOf(cCharValue), fVar, fVar, Integer.valueOf(cCharValue), fVar, fVar, Integer.valueOf(cCharValue), fVar};
                        objE = e.e(1841057700);
                        if (objE == null) {
                            j2 = j3;
                            int packedPositionChild = 2385 - ExpandableListView.getPackedPositionChild(j2);
                            int maximumDrawingCacheSize = 17 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                            char c4 = (char) (4680 - (ViewConfiguration.getScrollFriction() > f2 ? 1 : (ViewConfiguration.getScrollFriction() == f2 ? 0 : -1)));
                            Class cls2 = Integer.TYPE;
                            objE = e.a(packedPositionChild, maximumDrawingCacheSize, c4, -875006275, false, "H", new Class[]{Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class});
                        } else {
                            j2 = j3;
                        }
                        iIntValue = ((Integer) ((Method) objE).invoke(null, objArr4)).intValue();
                        i4 = fVar.j;
                        if (iIntValue == i4) {
                            Object[] objArr5 = {fVar, fVar, Integer.valueOf(cCharValue), Integer.valueOf(cCharValue), fVar, fVar, Integer.valueOf(cCharValue), Integer.valueOf(cCharValue), fVar, Integer.valueOf(cCharValue), fVar};
                            objE2 = e.e(484423241);
                            if (objE2 == null) {
                                int bitsPerPixel = 1198 - ImageFormat.getBitsPerPixel(0);
                                int iIndexOf = 18 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING);
                                char scrollBarSize = (char) (ViewConfiguration.getScrollBarSize() >> 8);
                                byte b10 = (byte) 0;
                                byte b11 = b10;
                                String str$$c = $$c(b10, b11, b11);
                                Class cls3 = Integer.TYPE;
                                objE2 = e.a(bitsPerPixel, iIndexOf, scrollBarSize, -1162113200, false, str$$c, new Class[]{Object.class, Object.class, cls3, cls3, Object.class, Object.class, cls3, cls3, Object.class, cls3, Object.class});
                            }
                            int iIntValue2 = ((Integer) ((Method) objE2).invoke(null, objArr5)).intValue();
                            int i18 = (fVar.e * cCharValue) + fVar.j;
                            int i19 = fVar.a;
                            cArr4[i19] = cArr2[iIntValue2];
                            cArr4[i19 + 1] = cArr2[i18];
                        } else {
                            i5 = fVar.b;
                            i10 = fVar.e;
                            if (i5 == i10) {
                                int i20 = ((fVar.h + cCharValue) - 1) % cCharValue;
                                fVar.h = i20;
                                int i21 = ((i4 + cCharValue) - 1) % cCharValue;
                                fVar.j = i21;
                                int i22 = (i10 * cCharValue) + i21;
                                int i23 = fVar.a;
                                cArr4[i23] = cArr2[(i5 * cCharValue) + i20];
                                cArr4[i23 + 1] = cArr2[i22];
                            } else {
                                int i24 = (i5 * cCharValue) + i4;
                                int i25 = (i10 * cCharValue) + fVar.h;
                                int i26 = fVar.a;
                                cArr4[i26] = cArr2[i24];
                                cArr4[i26 + 1] = cArr2[i25];
                            }
                        }
                    }
                } else {
                    f2 = f3;
                    char c5 = cArr[i15];
                    fVar.c = c5;
                    char c10 = cArr[i15 + 1];
                    fVar.d = c10;
                    if (c5 == c10) {
                        $11 = (i16 + 95) % 128;
                        cArr4[i15] = (char) (fVar.c - b);
                        cArr4[i15 + 1] = (char) (fVar.d - b);
                        j2 = j3;
                    } else {
                        Object[] objArr6 = {fVar, fVar, Integer.valueOf(cCharValue), fVar, fVar, Integer.valueOf(cCharValue), fVar, fVar, Integer.valueOf(cCharValue), fVar, fVar, Integer.valueOf(cCharValue), fVar};
                        objE = e.e(1841057700);
                        if (objE == null) {
                            j2 = j3;
                            int packedPositionChild2 = 2385 - ExpandableListView.getPackedPositionChild(j2);
                            int maximumDrawingCacheSize2 = 17 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                            char c11 = (char) (4680 - (ViewConfiguration.getScrollFriction() > f2 ? 1 : (ViewConfiguration.getScrollFriction() == f2 ? 0 : -1)));
                            Class cls4 = Integer.TYPE;
                            objE = e.a(packedPositionChild2, maximumDrawingCacheSize2, c11, -875006275, false, "H", new Class[]{Object.class, Object.class, cls4, Object.class, Object.class, cls4, Object.class, Object.class, cls4, Object.class, Object.class, cls4, Object.class});
                        } else {
                            j2 = j3;
                        }
                        iIntValue = ((Integer) ((Method) objE).invoke(null, objArr6)).intValue();
                        i4 = fVar.j;
                        if (iIntValue == i4) {
                            Object[] objArr7 = {fVar, fVar, Integer.valueOf(cCharValue), Integer.valueOf(cCharValue), fVar, fVar, Integer.valueOf(cCharValue), Integer.valueOf(cCharValue), fVar, Integer.valueOf(cCharValue), fVar};
                            objE2 = e.e(484423241);
                            if (objE2 == null) {
                                int bitsPerPixel2 = 1198 - ImageFormat.getBitsPerPixel(0);
                                int iIndexOf2 = 18 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING);
                                char scrollBarSize2 = (char) (ViewConfiguration.getScrollBarSize() >> 8);
                                byte b12 = (byte) 0;
                                byte b13 = b12;
                                String str$$c2 = $$c(b12, b13, b13);
                                Class cls5 = Integer.TYPE;
                                objE2 = e.a(bitsPerPixel2, iIndexOf2, scrollBarSize2, -1162113200, false, str$$c2, new Class[]{Object.class, Object.class, cls5, cls5, Object.class, Object.class, cls5, cls5, Object.class, cls5, Object.class});
                            }
                            int iIntValue3 = ((Integer) ((Method) objE2).invoke(null, objArr7)).intValue();
                            int i110 = (fVar.e * cCharValue) + fVar.j;
                            int i111 = fVar.a;
                            cArr4[i111] = cArr2[iIntValue3];
                            cArr4[i111 + 1] = cArr2[i110];
                        } else {
                            i5 = fVar.b;
                            i10 = fVar.e;
                            if (i5 == i10) {
                                int i27 = ((fVar.h + cCharValue) - 1) % cCharValue;
                                fVar.h = i27;
                                int i28 = ((i4 + cCharValue) - 1) % cCharValue;
                                fVar.j = i28;
                                int i29 = (i10 * cCharValue) + i28;
                                int i210 = fVar.a;
                                cArr4[i210] = cArr2[(i5 * cCharValue) + i27];
                                cArr4[i210 + 1] = cArr2[i29];
                            } else {
                                int i211 = (i5 * cCharValue) + i4;
                                int i212 = (i10 * cCharValue) + fVar.h;
                                int i213 = fVar.a;
                                cArr4[i213] = cArr2[i211];
                                cArr4[i213 + 1] = cArr2[i212];
                            }
                        }
                    }
                }
                fVar.a += 2;
                f3 = f2;
                j3 = j2;
            }
        }
        for (int i30 = 0; i30 < i2; i30++) {
            cArr4[i30] = (char) (cArr4[i30] ^ 13722);
        }
        objArr[0] = new String(cArr4);
    }

    static void init$0() {
        $$a = new byte[]{91, 89, 91, -81};
        $$b = 112;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.c.c
    public final void a() throws Throwable {
        Log4KeysLogger log4KeysLogger;
        Object obj;
        int i2 = h + 95;
        j = i2 % 128;
        if (i2 % 2 != 0) {
            log4KeysLogger = a;
            Object[] objArr = new Object[1];
            g((byte) (107 >> (ViewConfiguration.getScrollBarSize() / 27)), 48 >>> Gravity.getAbsoluteGravity(1, 1), "\u0011\u0006\u001c\u0006\u0001\u0018\b\u000e\u0006\u001c", objArr);
            obj = objArr[0];
        } else {
            log4KeysLogger = a;
            Object[] objArr2 = new Object[1];
            g((byte) (28 - (ViewConfiguration.getScrollBarSize() >> 8)), 10 - Gravity.getAbsoluteGravity(0, 0), "\u0011\u0006\u001c\u0006\u0001\u0018\b\u000e\u0006\u001c", objArr2);
            obj = objArr2[0];
        }
        log4KeysLogger.debug(((String) obj).intern());
        this.e.unregisterReceiver(this);
        this.b = null;
        h = (j + 87) % 128;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.c.c
    public final boolean d() throws Throwable {
        Context context = this.e;
        Object[] objArr = new Object[1];
        g((byte) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 22), 12 - (Process.myTid() >> 22), "\u0016\u0000㘉㘉\u0006\u0016\u0007\u001a\u0013\u001c\u0007 ", objArr);
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService(((String) objArr[0]).intern());
        if (connectivityManager == null) {
            j = (h + 105) % 128;
            return false;
        }
        Network activeNetwork = connectivityManager.getActiveNetwork();
        if (activeNetwork == null) {
            h = (j + 77) % 128;
            return false;
        }
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
        if (networkCapabilities != null) {
            if (!networkCapabilities.hasTransport(1) && !networkCapabilities.hasTransport(0) && !networkCapabilities.hasTransport(3)) {
                int i2 = h + 61;
                j = i2 % 128;
                if (i2 % 2 == 0) {
                }
            }
            return true;
        }
        int i3 = h + 93;
        j = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 95 / 0;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001f  */
    /* JADX WARN: Code duplicated, block: B:9:0x0019  */
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) throws Throwable {
        int i2 = j + 109;
        h = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 75 / 0;
            if (this.b != null) {
                if (d()) {
                    Log4KeysLogger log4KeysLogger = a;
                    Object[] objArr = new Object[1];
                    g((byte) (70 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)), 24 - (ViewConfiguration.getWindowTouchSlop() >> 8), "\u0010\b\t \u0000\u001c\u0018\u001b\"\u000b\u0016\u001e\u0010\u000b\u001c \u001c\u0004\u001c\r#\u001e\u0016\u0010", objArr);
                    log4KeysLogger.debug(((String) objArr[0]).intern());
                    this.b.e();
                }
            }
        } else if (this.b != null) {
            if (d()) {
                Log4KeysLogger log4KeysLogger2 = a;
                Object[] objArr2 = new Object[1];
                g((byte) (70 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)), 24 - (ViewConfiguration.getWindowTouchSlop() >> 8), "\u0010\b\t \u0000\u001c\u0018\u001b\"\u000b\u0016\u001e\u0010\u000b\u001c \u001c\u0004\u001c\r#\u001e\u0016\u0010", objArr2);
                log4KeysLogger2.debug(((String) objArr2[0]).intern());
                this.b.e();
            }
        }
        h = (j + 107) % 128;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.c.c
    public final void d(a aVar) throws Throwable {
        Log4KeysLogger log4KeysLogger = a;
        Object[] objArr = new Object[1];
        g((byte) (48 - ImageFormat.getBitsPerPixel(0)), (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 11, "\u001c\u0006\u0001\u0018\b\u000e\u0006\u001c\u0002\u0019\u000b\u001d", objArr);
        log4KeysLogger.debug(((String) objArr[0]).intern(), aVar.getClass().getSimpleName());
        IntentFilter intentFilter = new IntentFilter();
        Object[] objArr2 = new Object[1];
        g((byte) (107 - View.MeasureSpec.getMode(0)), (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 36, "#\n\u001e\u001a\u0001\u001c!\u0014\u0006\u000b\t\u0014\u0016\u0000㙟㙟\u0016\u001b\u001a\u0014\f \u0019\u0010\t\f\u0007\f\n\b\u001b\u0004\u001a\u000f\u0012\u001f", objArr2);
        intentFilter.addAction(((String) objArr2[0]).intern());
        this.e.registerReceiver(this, intentFilter);
        this.b = aVar;
        h = (j + 55) % 128;
    }
}
