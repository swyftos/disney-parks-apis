package com.assaabloy.mobilekeys.api.analytics.c.n;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.preference.Preference;
import com.assaabloy.mobilekeys.api.analytics.c;
import com.assaabloy.mobilekeys.api.internal.e;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.f;
import com.e.b.k;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class d {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static char a;
    private static char[] b;
    private static char c;
    private static char d;
    private static char e;
    private static int f;
    private static char g;
    private static int i;

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(byte r6, int r7, byte r8) {
        /*
            int r8 = r8 * 4
            int r8 = r8 + 1
            int r7 = 114 - r7
            byte[] r0 = com.assaabloy.mobilekeys.api.analytics.c.n.d.$$a
            int r6 = r6 * 4
            int r6 = 4 - r6
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L16
            r7 = r6
            r3 = r0
            r4 = r2
            r0 = r8
            goto L2c
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r7
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r8) goto L24
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L24:
            r4 = r0[r6]
            r5 = r7
            r7 = r6
            r6 = r4
            r4 = r3
            r3 = r0
            r0 = r5
        L2c:
            int r6 = -r6
            int r6 = r6 + r0
            int r7 = r7 + 1
            r0 = r7
            r7 = r6
            r6 = r0
            r0 = r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.analytics.c.n.d.$$c(byte, int, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        f = 0;
        i = 1;
        e = (char) 34576;
        c = (char) 3988;
        a = (char) 52746;
        d = (char) 45405;
        b = new char[]{62947, 62954, 62946, 62939, 62948, 62974, 62969, 62985, 62929, 62984, 62940, 62987, 62965, 62966, 62934, 62951, 62919, 62909, 62963, 62962, 62972, 62960, 62950, 62961, 62964, 62943, 62975, 62970, 62944, 62945, 62973, 62971, 62967, 62918, 62968, 62949};
        g = (char) 49167;
    }

    public static final boolean a(@NotNull Context context) throws Throwable {
        boolean zA;
        Intrinsics.checkNotNullParameter(context, ResidentOffersDataFactory.EMPTY_STRING);
        try {
            if (Build.VERSION.SDK_INT >= 31) {
                i = (f + 73) % 128;
                Object[] objArr = new Object[1];
                h("⛷\uddd3כत鮙Ⓥ\ud845✡ሲﾑ篳ϓ⌸\udab8\uec09\u0991ﴷ⍐ޒ뗛칅\ueb2f껁\ue643됮즒泓ꓔ耎\uf627❞⟓覩袃幟能", 36 - View.MeasureSpec.getMode(0), objArr);
                zA = a(context, ((String) objArr[0]).intern());
            } else {
                Object[] objArr2 = new Object[1];
                j((byte) (80 - ((Process.getThreadPriority(0) + 20) >> 6)), 27 - ImageFormat.getBitsPerPixel(0), "\u0012\u001f#\u001a\u0015\u001a#\u000e\u0001\f#\u000b\u001c\u001d\u001d\u001c\u0012 \u000e\u000b\u001b\u001f\u000f\u0011㘥㘥\u000f\u0004", objArr2);
                zA = a(context, ((String) objArr2[0]).intern());
                f = (i + 3) % 128;
            }
            if (zA) {
                Object[] objArr3 = new Object[1];
                j((byte) (Color.rgb(0, 0, 0) + 16777291), (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 8, "\u0014\u001d\u0013\u0010\u000e\u0015\u0015\u000e㘽", objArr3);
                Object systemService = context.getSystemService(((String) objArr3[0]).intern());
                Intrinsics.checkNotNull(systemService, ResidentOffersDataFactory.EMPTY_STRING);
                BluetoothAdapter adapter = ((BluetoothManager) systemService).getAdapter();
                if (adapter != null) {
                    return adapter.isEnabled();
                }
            }
        } catch (SecurityException unused) {
        }
        return false;
    }

    public static final long b(@NotNull PackageInfo packageInfo) {
        int i2 = i + 69;
        f = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(packageInfo, ResidentOffersDataFactory.EMPTY_STRING);
            packageInfo.getLongVersionCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(packageInfo, ResidentOffersDataFactory.EMPTY_STRING);
        long longVersionCode = packageInfo.getLongVersionCode();
        int i3 = i + 69;
        f = i3 % 128;
        if (i3 % 2 == 0) {
            return longVersionCode;
        }
        throw null;
    }

    public static final boolean c(@NotNull Context context) throws Throwable {
        NetworkCapabilities networkCapabilities;
        Intrinsics.checkNotNullParameter(context, ResidentOffersDataFactory.EMPTY_STRING);
        Object[] objArr = new Object[1];
        j((byte) (1 - ExpandableListView.getPackedPositionChild(0L)), Gravity.getAbsoluteGravity(0, 0) + 12, "\u0016\u0015㗶㗶\u000f\u0013\u0015!!\u001d\r\u0003", objArr);
        Object systemService = context.getSystemService(((String) objArr[0]).intern());
        Intrinsics.checkNotNull(systemService, ResidentOffersDataFactory.EMPTY_STRING);
        ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
        Network activeNetwork = connectivityManager.getActiveNetwork();
        if (activeNetwork == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
            return false;
        }
        if (networkCapabilities.hasTransport(1)) {
            i = (f + 35) % 128;
            return true;
        }
        if (networkCapabilities.hasTransport(0)) {
            f = (i + 39) % 128;
            return true;
        }
        if (networkCapabilities.hasTransport(3)) {
            int i2 = i + 63;
            f = i2 % 128;
            return i2 % 2 == 0;
        }
        if (!networkCapabilities.hasTransport(2)) {
            return false;
        }
        f = (i + 111) % 128;
        return true;
    }

    @NotNull
    public static final String d(@NotNull c cVar) {
        String strValueOf;
        int i2 = i + 29;
        f = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(cVar, ResidentOffersDataFactory.EMPTY_STRING);
            strValueOf = String.valueOf(String.valueOf(cVar.a).hashCode() & Preference.DEFAULT_ORDER);
            int i3 = 57 / 0;
        } else {
            Intrinsics.checkNotNullParameter(cVar, ResidentOffersDataFactory.EMPTY_STRING);
            strValueOf = String.valueOf(String.valueOf(cVar.a).hashCode() & Preference.DEFAULT_ORDER);
        }
        i = (f + 59) % 128;
        return strValueOf;
    }

    @NotNull
    public static final String e(long j) throws Throwable {
        Object[] objArr = new Object[1];
        h("䏔跢䏔跢\uf129鞇慇쪧톦쿴識텍ꬅ嚓㋕\udcceർ㌹宍놤柭ᢌ\uf128ᦃ덎\u2e65ᴴ䏅", Color.rgb(0, 0, 0) + 16777244, objArr);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(((String) objArr[0]).intern(), Locale.getDefault());
        Object[] objArr2 = new Object[1];
        h("\udafa￢ᓠ鯘", 3 - View.combineMeasuredStates(0, 0), objArr2);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone(((String) objArr2[0]).intern()));
        String str = simpleDateFormat.format(new Date(j));
        Intrinsics.checkNotNullExpressionValue(str, ResidentOffersDataFactory.EMPTY_STRING);
        i = (f + 95) % 128;
        return str;
    }

    private static void h(String str, int i2, Object[] objArr) throws Throwable {
        char[] charArray;
        if (str != null) {
            $10 = ($11 + 117) % 128;
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        k kVar = new k();
        char[] cArr2 = new char[cArr.length];
        int i3 = 0;
        kVar.c = 0;
        int i4 = 2;
        char[] cArr3 = new char[2];
        while (true) {
            int i5 = kVar.c;
            if (i5 >= cArr.length) {
                objArr[0] = new String(cArr2, 0, i2);
                return;
            }
            cArr3[i3] = cArr[i5];
            char c2 = 1;
            cArr3[1] = cArr[i5 + 1];
            int i10 = 58224;
            int i11 = i3;
            while (i11 < 16) {
                $10 = ($11 + 59) % 128;
                char c3 = cArr3[c2];
                char c4 = cArr3[i3];
                char c5 = c2;
                int i12 = (c4 + i10) ^ ((c4 << 4) + ((char) (((long) a) ^ (-6802317001536085062L))));
                int i13 = c4 >>> 5;
                try {
                    Object[] objArr2 = new Object[4];
                    objArr2[3] = Integer.valueOf(d);
                    objArr2[i4] = Integer.valueOf(i13);
                    objArr2[c5] = Integer.valueOf(i12);
                    objArr2[i3] = Integer.valueOf(c3);
                    Object objE = e.e(477003056);
                    Class cls = Integer.TYPE;
                    if (objE == null) {
                        byte b2 = (byte) i3;
                        byte b3 = b2;
                        objE = e.a((ViewConfiguration.getDoubleTapTimeout() >> 16) + 2001, View.combineMeasuredStates(i3, i3) + 19, (char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 36920), -1173732311, false, $$c(b2, b3, b3), new Class[]{cls, cls, cls, cls});
                    }
                    char cCharValue = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    cArr3[c5] = cCharValue;
                    char c10 = cArr3[i3];
                    int i14 = (cCharValue + i10) ^ ((cCharValue << 4) + ((char) (((long) e) ^ (-6802317001536085062L))));
                    int i15 = cCharValue >>> 5;
                    Object[] objArr3 = new Object[4];
                    objArr3[3] = Integer.valueOf(c);
                    objArr3[i4] = Integer.valueOf(i15);
                    objArr3[c5] = Integer.valueOf(i14);
                    objArr3[i3] = Integer.valueOf(c10);
                    Object objE2 = e.e(477003056);
                    if (objE2 == null) {
                        int i16 = i3;
                        int absoluteGravity = 2001 - Gravity.getAbsoluteGravity(i16, i16);
                        int edgeSlop = 19 - (ViewConfiguration.getEdgeSlop() >> 16);
                        char size = (char) (36921 - View.MeasureSpec.getSize(i16));
                        byte b4 = (byte) i16;
                        byte b5 = b4;
                        objE2 = e.a(absoluteGravity, edgeSlop, size, -1173732311, false, $$c(b4, b5, b5), new Class[]{cls, cls, cls, cls});
                    }
                    cArr3[0] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                    i10 -= 40503;
                    i11++;
                    $11 = ($10 + 17) % 128;
                    c2 = c5;
                    i4 = i4;
                    i3 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            int i17 = i4;
            char c11 = c2;
            int i18 = kVar.c;
            cArr2[i18] = cArr3[0];
            cArr2[i18 + 1] = cArr3[c11];
            Object[] objArr4 = new Object[i17];
            objArr4[c11] = kVar;
            objArr4[0] = kVar;
            Object objE3 = e.e(-295223994);
            if (objE3 == null) {
                objE3 = e.a(874 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), 17 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), (char) (52121 - View.MeasureSpec.getSize(0)), 1208157279, false, "t", new Class[]{Object.class, Object.class});
            }
            ((Method) objE3).invoke(null, objArr4);
            i4 = i17;
            i3 = 0;
        }
    }

    static void init$0() {
        $$a = new byte[]{101, -123, 127, -3};
        $$b = 65;
    }

    private static void j(byte b2, int i2, String str, Object[] objArr) throws Throwable {
        int i3;
        $11 = ($10 + 123) % 128;
        char[] charArray = str != null ? str.toCharArray() : str;
        f fVar = new f();
        char[] cArr = b;
        Class cls = Integer.TYPE;
        int i4 = -725354824;
        long j = 0;
        if (cArr != null) {
            $10 = ($11 + 67) % 128;
            int length = cArr.length;
            char[] cArr2 = new char[length];
            int i5 = 0;
            while (i5 < length) {
                $10 = ($11 + 85) % 128;
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr[i5])};
                    Object objE = e.e(i4);
                    if (objE == null) {
                        byte b3 = (byte) 0;
                        objE = e.a(2118 - (ViewConfiguration.getJumpTapTimeout() >> 16), ExpandableListView.getPackedPositionChild(j) + 21, (char) (15338 - (ExpandableListView.getPackedPositionForGroup(0) > j ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == j ? 0 : -1))), 1923600289, false, $$c(b3, (byte) (b3 | 44), b3), new Class[]{cls});
                    }
                    cArr2[i5] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i5++;
                    i4 = i4;
                    j = j;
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
        int i10 = i4;
        long j2 = j;
        Object[] objArr3 = {Integer.valueOf(g)};
        Object objE2 = e.e(i10);
        char c2 = '\b';
        if (objE2 == null) {
            byte b4 = (byte) 0;
            objE2 = e.a(KeyEvent.getDeadChar(0, 0) + 2118, 20 - (ViewConfiguration.getTouchSlop() >> 8), (char) (15338 - (ViewConfiguration.getWindowTouchSlop() >> 8)), 1923600289, false, $$c(b4, (byte) (b4 | 44), b4), new Class[]{cls});
        }
        char cCharValue = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
        char[] cArr3 = new char[i2];
        if (i2 % 2 != 0) {
            i3 = i2 - 1;
            cArr3[i3] = (char) (charArray[i3] - b2);
        } else {
            i3 = i2;
        }
        char c3 = 1;
        if (i3 > 1) {
            fVar.a = 0;
            while (true) {
                int i11 = fVar.a;
                if (i11 >= i3) {
                    break;
                }
                char c4 = charArray[i11];
                fVar.c = c4;
                char c5 = charArray[i11 + 1];
                fVar.d = c5;
                if (c4 == c5) {
                    $11 = ($10 + 51) % 128;
                    cArr3[i11] = (char) (c4 - b2);
                    cArr3[i11 + 1] = (char) (c5 - b2);
                    c2 = c2;
                    c3 = c3;
                } else {
                    Object[] objArr4 = new Object[13];
                    objArr4[12] = fVar;
                    objArr4[11] = Integer.valueOf(cCharValue);
                    objArr4[10] = fVar;
                    objArr4[9] = fVar;
                    objArr4[c2] = Integer.valueOf(cCharValue);
                    objArr4[7] = fVar;
                    objArr4[6] = fVar;
                    objArr4[5] = Integer.valueOf(cCharValue);
                    objArr4[4] = fVar;
                    objArr4[3] = fVar;
                    objArr4[2] = Integer.valueOf(cCharValue);
                    objArr4[c3] = fVar;
                    objArr4[0] = fVar;
                    Object objE3 = e.e(1841057700);
                    if (objE3 == null) {
                        int scrollBarFadeDuration = 2386 - (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                        int windowTouchSlop = 17 - (ViewConfiguration.getWindowTouchSlop() >> 8);
                        char c10 = (char) (4680 - (Process.getElapsedCpuTime() > j2 ? 1 : (Process.getElapsedCpuTime() == j2 ? 0 : -1)));
                        Class cls2 = Integer.TYPE;
                        objE3 = e.a(scrollBarFadeDuration, windowTouchSlop, c10, -875006275, false, "H", new Class[]{Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                    int i12 = fVar.j;
                    if (iIntValue == i12) {
                        $11 = ($10 + 1) % 128;
                        Object[] objArr5 = new Object[11];
                        objArr5[10] = fVar;
                        objArr5[9] = Integer.valueOf(cCharValue);
                        objArr5[c2] = fVar;
                        objArr5[7] = Integer.valueOf(cCharValue);
                        objArr5[6] = Integer.valueOf(cCharValue);
                        objArr5[5] = fVar;
                        objArr5[4] = fVar;
                        objArr5[3] = Integer.valueOf(cCharValue);
                        objArr5[2] = Integer.valueOf(cCharValue);
                        objArr5[c3] = fVar;
                        objArr5[0] = fVar;
                        Object objE4 = e.e(484423241);
                        if (objE4 == null) {
                            int iGreen = 1199 - Color.green(0);
                            int i13 = 19 - (SystemClock.elapsedRealtime() > j2 ? 1 : (SystemClock.elapsedRealtime() == j2 ? 0 : -1));
                            char keyRepeatDelay = (char) (ViewConfiguration.getKeyRepeatDelay() >> 16);
                            byte b5 = (byte) 0;
                            String str$$c = $$c(b5, (byte) (b5 | 45), b5);
                            Class cls3 = Integer.TYPE;
                            objE4 = e.a(iGreen, i13, keyRepeatDelay, -1162113200, false, str$$c, new Class[]{Object.class, Object.class, cls3, cls3, Object.class, Object.class, cls3, cls3, Object.class, cls3, Object.class});
                        }
                        int iIntValue2 = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                        int i14 = (fVar.e * cCharValue) + fVar.j;
                        int i15 = fVar.a;
                        cArr3[i15] = cArr[iIntValue2];
                        cArr3[i15 + 1] = cArr[i14];
                    } else {
                        int i16 = fVar.b;
                        int i17 = fVar.e;
                        if (i16 == i17) {
                            $11 = ($10 + 51) % 128;
                            int i18 = ((fVar.h + cCharValue) - 1) % cCharValue;
                            fVar.h = i18;
                            int i19 = ((i12 + cCharValue) - 1) % cCharValue;
                            fVar.j = i19;
                            int i20 = (i17 * cCharValue) + i19;
                            int i21 = fVar.a;
                            cArr3[i21] = cArr[(i16 * cCharValue) + i18];
                            cArr3[i21 + 1] = cArr[i20];
                        } else {
                            int i22 = (i16 * cCharValue) + i12;
                            int i23 = (i17 * cCharValue) + fVar.h;
                            int i24 = fVar.a;
                            cArr3[i24] = cArr[i22];
                            cArr3[i24 + 1] = cArr[i23];
                        }
                    }
                }
                fVar.a += 2;
                c2 = c2;
                c3 = c3;
            }
        }
        for (int i25 = 0; i25 < i2; i25++) {
            cArr3[i25] = (char) (cArr3[i25] ^ 13722);
        }
        objArr[0] = new String(cArr3);
    }

    public static final boolean b(@NotNull Context context) throws Throwable {
        f = (i + 5) % 128;
        Intrinsics.checkNotNullParameter(context, ResidentOffersDataFactory.EMPTY_STRING);
        Object[] objArr = new Object[1];
        j((byte) (2 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))), TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 12, "\u0016\u0015㗶㗶\u000f\u0013\u0015!!\u001d\r\u0003", objArr);
        Object systemService = context.getSystemService(((String) objArr[0]).intern());
        Intrinsics.checkNotNull(systemService, ResidentOffersDataFactory.EMPTY_STRING);
        ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
        Network activeNetwork = connectivityManager.getActiveNetwork();
        if (activeNetwork == null) {
            return false;
        }
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
        if (networkCapabilities != null) {
            return networkCapabilities.hasTransport(1);
        }
        f = (i + 103) % 128;
        return false;
    }

    public static final int e(int i2, int i3) {
        int i4 = (i2 * i3) / 160;
        i = (f + 125) % 128;
        return i4;
    }

    @Nullable
    public static final PackageInfo a(@NotNull PackageManager packageManager, @NotNull String str) {
        PackageInfo packageInfo;
        i = (f + 23) % 128;
        Intrinsics.checkNotNullParameter(packageManager, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                int i2 = f + 13;
                i = i2 % 128;
                packageInfo = packageManager.getPackageInfo(str, i2 % 2 == 0 ? PackageManager.PackageInfoFlags.of(1L) : PackageManager.PackageInfoFlags.of(0L));
            } else {
                packageInfo = packageManager.getPackageInfo(str, 0);
            }
            f = (i + 17) % 128;
        } catch (PackageManager.NameNotFoundException unused) {
            packageInfo = null;
        }
        int i3 = f + 13;
        i = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 79 / 0;
        }
        return packageInfo;
    }

    public static final boolean a(@NotNull Context context, @NotNull String str) {
        f = (i + 97) % 128;
        Intrinsics.checkNotNullParameter(context, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
        if (context.checkSelfPermission(str) != 0) {
            return false;
        }
        i = (f + 21) % 128;
        return true;
    }
}
