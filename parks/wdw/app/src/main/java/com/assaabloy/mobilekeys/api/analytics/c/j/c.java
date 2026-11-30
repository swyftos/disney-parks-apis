package com.assaabloy.mobilekeys.api.analytics.c.j;

import android.graphics.Color;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.ble.ReaderScanningParams;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.f;
import com.e.b.m;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import java.lang.reflect.Method;
import java.net.URL;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.ConnectionSpec;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Instrumented
public final class c implements d {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int a;
    private static char b;
    private static char[] d;
    private static int f;
    private static int j;

    @NotNull
    private final Log4KeysLogger c;

    @NotNull
    private final OkHttpClient e;

    /* JADX WARN: Code duplicated, block: B:10:0x0021  */
    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0021 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0021
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(int r6, short r7, int r8) {
        /*
            int r6 = r6 + 69
            int r7 = r7 * 2
            int r0 = r7 + 1
            int r8 = r8 + 4
            byte[] r1 = com.assaabloy.mobilekeys.api.analytics.c.j.c.$$a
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
            int r8 = r8 + 1
            r0[r3] = r4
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
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.analytics.c.j.c.$$c(int, short, int):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        f = 0;
        j = 1;
        d = new char[]{62970, 62913, 62960, 62974, 62962, 62889, 62973, 62911, 62899, 62985, 62930, 62945, 62893, 62895, 62918, 62943, 62965, 62949, 62961, 62919, 62951, 62958, 62952, 62967, 62963, 62966, 62939, 62947, 62910, 62944, 62972, 62915, 62950, 62984, 62964, 62975};
        b = (char) 49167;
        a = -2108220238;
    }

    private c(byte b2) throws Throwable {
        try {
            Object[] objArr = {c.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            this.c = (Log4KeysLogger) ((Method) (objE == null ? com.assaabloy.mobilekeys.api.internal.e.a((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 703, (Process.myTid() >> 22) + 42, (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 4771), -1006623861, false, "b", new Class[]{Class.class}) : objE)).invoke(null, objArr);
            ConnectionSpec connectionSpecBuild = new ConnectionSpec.Builder(ConnectionSpec.MODERN_TLS).build();
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            OkHttpClient.Builder builderRetryOnConnectionFailure = builder.connectTimeout(ReaderScanningParams.DEFAULT_READER_SCAN_TIMEOUT, timeUnit).readTimeout(20000L, timeUnit).writeTimeout(ReaderScanningParams.DEFAULT_READER_SCAN_TIMEOUT, timeUnit).followRedirects(true).followSslRedirects(true).retryOnConnectionFailure(true);
            builderRetryOnConnectionFailure.connectionSpecs(CollectionsKt.listOf(connectionSpecBuild));
            this.e = builderRetryOnConnectionFailure.build();
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    private final a b(Response response, URL url) throws Throwable {
        String strString;
        f = (j + 107) % 128;
        int iCode = response.code();
        ResponseBody responseBodyBody = response.body();
        if (responseBodyBody != null) {
            strString = responseBodyBody.string();
            j = (f + 17) % 128;
        } else {
            strString = null;
        }
        a(url, iCode, strString);
        return new a(iCode, strString);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x00e5  */
    @NotNull
    private Call d(@NotNull d.a aVar, @NotNull URL url, @Nullable String str, @NotNull Map<String, String> map) throws Throwable {
        Intrinsics.checkNotNullParameter(aVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(url, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(map, ResidentOffersDataFactory.EMPTY_STRING);
        Request.Builder builderUrl = new Request.Builder().url(url);
        Object[] objArr = new Object[1];
        h((ViewConfiguration.getScrollDefaultDelay() >> 16) + 1, true, "￠\u0002\r\u0016\ufff1ￊ\u0011\u000b\u0002\u0011\u000b\f", 11 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), 124 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), objArr);
        String strIntern = ((String) objArr[0]).intern();
        Object[] objArr2 = new Object[1];
        h(-ExpandableListView.getPackedPositionChild(0L), false, "\u0007\ufffa\t\t\u0005\u0002￼\ufffa\r\u0002\b\u0007\uffc8\u0003\f\b", 15 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING), (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 129, objArr2);
        Request.Builder builderAddHeader = builderUrl.addHeader(strIntern, ((String) objArr2[0]).intern());
        Object[] objArr3 = new Object[1];
        g((byte) (View.MeasureSpec.makeMeasureSpec(0, 0) + 44), 6 - KeyEvent.normalizeMetaState(0), "\b\u0004\u0001\u001a\u001a\u0015", objArr3);
        String strIntern2 = ((String) objArr3[0]).intern();
        Object[] objArr4 = new Object[1];
        h(Gravity.getAbsoluteGravity(0, 0) + 1, false, "\u0007\ufffa\t\t\u0005\u0002￼\ufffa\r\u0002\b\u0007\uffc8\u0003\f\b", 16 - (ViewConfiguration.getDoubleTapTimeout() >> 16), TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 129, objArr4);
        Request.Builder builderAddHeader2 = builderAddHeader.addHeader(strIntern2, ((String) objArr4[0]).intern());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            builderAddHeader2.addHeader(entry.getKey(), entry.getValue());
        }
        RequestBody requestBodyCreate$default = null;
        if (aVar != d.a.d) {
            if (str != null) {
                f = (j + 65) % 128;
                if (str.length() == 0) {
                    requestBodyCreate$default = RequestBody.Companion.create$default(RequestBody.Companion, new byte[0], (MediaType) null, 0, 0, 7, (Object) null);
                    f = (j + 83) % 128;
                } else {
                    int i = j + 113;
                    f = i % 128;
                    requestBodyCreate$default = i % 2 != 0 ? RequestBody.Companion.create$default(RequestBody.Companion, str, (MediaType) null, 0, (Object) null) : RequestBody.Companion.create$default(RequestBody.Companion, str, (MediaType) null, 1, (Object) null);
                }
            } else {
                requestBodyCreate$default = RequestBody.Companion.create$default(RequestBody.Companion, new byte[0], (MediaType) null, 0, 0, 7, (Object) null);
                f = (j + 83) % 128;
            }
        }
        builderAddHeader2.method(aVar.name(), requestBodyCreate$default);
        Request requestBuild = OkHttp3Instrumentation.build(builderAddHeader2);
        OkHttpClient okHttpClient = this.e;
        return okHttpClient == null ? okHttpClient.newCall(requestBuild) : OkHttp3Instrumentation.newCall(okHttpClient, requestBuild);
    }

    private static void g(byte b2, int i, String str, Object[] objArr) throws Throwable {
        char[] charArray;
        int i2;
        Object obj;
        if (str != null) {
            $10 = ($11 + 95) % 128;
            charArray = str.toCharArray();
            $10 = ($11 + 49) % 128;
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        f fVar = new f();
        char[] cArr2 = d;
        Class cls = Integer.TYPE;
        int i3 = -725354824;
        long j2 = 0;
        char c = 5;
        if (cArr2 != null) {
            $10 = ($11 + 119) % 128;
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            int i4 = 0;
            while (i4 < length) {
                $10 = ($11 + 97) % 128;
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr2[i4])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(i3);
                    if (objE == null) {
                        int i5 = (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 2118;
                        int i10 = (Process.getElapsedCpuTime() > j2 ? 1 : (Process.getElapsedCpuTime() == j2 ? 0 : -1)) + 19;
                        char packedPositionType = (char) (15338 - ExpandableListView.getPackedPositionType(j2));
                        byte b3 = (byte) ($$b & 5);
                        byte b4 = (byte) (b3 - 1);
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(i5, i10, packedPositionType, 1923600289, false, $$c(b3, b4, (byte) (b4 - 1)), new Class[]{cls});
                    }
                    cArr3[i4] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i4++;
                    i3 = i3;
                    j2 = j2;
                    c = c;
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
        int i11 = i3;
        long j3 = j2;
        char c2 = c;
        Object[] objArr3 = {Integer.valueOf(b)};
        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i11);
        if (objE2 == null) {
            int longPressTimeout = (ViewConfiguration.getLongPressTimeout() >> 16) + 2118;
            int maximumDrawingCacheSize = 20 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
            char cIndexOf = (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 15339);
            byte b5 = (byte) ($$b & 5);
            byte b10 = (byte) (b5 - 1);
            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(longPressTimeout, maximumDrawingCacheSize, cIndexOf, 1923600289, false, $$c(b5, b10, (byte) (b10 - 1)), new Class[]{cls});
        }
        char cCharValue = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
        char[] cArr4 = new char[i];
        if (i % 2 != 0) {
            i2 = i - 1;
            cArr4[i2] = (char) (cArr[i2] - b2);
        } else {
            i2 = i;
        }
        int i12 = 13;
        char c3 = 1;
        if (i2 > 1) {
            int i13 = $10 + 97;
            $11 = i13 % 128;
            char c4 = 2;
            int i14 = i13 % 2;
            fVar.a = 0;
            while (true) {
                int i15 = fVar.a;
                if (i15 >= i2) {
                    break;
                }
                int i16 = ($10 + 7) % 128;
                $11 = i16;
                char c5 = c3;
                char c10 = cArr[i15];
                fVar.c = c10;
                char c11 = c4;
                char c12 = cArr[i15 + 1];
                fVar.d = c12;
                if (c10 == c12) {
                    int i17 = i16 + 91;
                    $10 = i17 % 128;
                    if (i17 % 2 != 0) {
                        cArr4[i15] = (char) (c10 / b2);
                        cArr4[0] = (char) (c12 << b2);
                    } else {
                        cArr4[i15] = (char) (c10 - b2);
                        cArr4[i15 + 1] = (char) (c12 - b2);
                    }
                    i12 = i12;
                    obj = null;
                } else {
                    Object[] objArr4 = new Object[i12];
                    objArr4[12] = fVar;
                    objArr4[11] = Integer.valueOf(cCharValue);
                    objArr4[10] = fVar;
                    objArr4[9] = fVar;
                    objArr4[8] = Integer.valueOf(cCharValue);
                    objArr4[7] = fVar;
                    objArr4[6] = fVar;
                    objArr4[c2] = Integer.valueOf(cCharValue);
                    objArr4[4] = fVar;
                    objArr4[3] = fVar;
                    objArr4[c11] = Integer.valueOf(cCharValue);
                    objArr4[c5] = fVar;
                    objArr4[0] = fVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1841057700);
                    if (objE3 == null) {
                        int i18 = 2387 - (Process.getElapsedCpuTime() > j3 ? 1 : (Process.getElapsedCpuTime() == j3 ? 0 : -1));
                        int maximumFlingVelocity = 17 - (ViewConfiguration.getMaximumFlingVelocity() >> 16);
                        char cLastIndexOf = (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 4680);
                        Class cls2 = Integer.TYPE;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(i18, maximumFlingVelocity, cLastIndexOf, -875006275, false, "H", new Class[]{Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                    int i19 = fVar.j;
                    if (iIntValue == i19) {
                        $10 = ($11 + 49) % 128;
                        Object[] objArr5 = new Object[11];
                        objArr5[10] = fVar;
                        objArr5[9] = Integer.valueOf(cCharValue);
                        objArr5[8] = fVar;
                        objArr5[7] = Integer.valueOf(cCharValue);
                        objArr5[6] = Integer.valueOf(cCharValue);
                        objArr5[c2] = fVar;
                        objArr5[4] = fVar;
                        objArr5[3] = Integer.valueOf(cCharValue);
                        objArr5[c11] = Integer.valueOf(cCharValue);
                        objArr5[c5] = fVar;
                        objArr5[0] = fVar;
                        Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(484423241);
                        if (objE4 == null) {
                            int maxKeyCode = (KeyEvent.getMaxKeyCode() >> 16) + 1199;
                            int iRgb = Color.rgb(0, 0, 0) + 16777234;
                            char tapTimeout = (char) (ViewConfiguration.getTapTimeout() >> 16);
                            byte b11 = (byte) 0;
                            byte b12 = b11;
                            String str$$c = $$c(b11, b12, (byte) (b12 - 1));
                            Class cls3 = Integer.TYPE;
                            objE4 = com.assaabloy.mobilekeys.api.internal.e.a(maxKeyCode, iRgb, tapTimeout, -1162113200, false, str$$c, new Class[]{Object.class, Object.class, cls3, cls3, Object.class, Object.class, cls3, cls3, Object.class, cls3, Object.class});
                        }
                        obj = null;
                        int iIntValue2 = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                        int i20 = (fVar.e * cCharValue) + fVar.j;
                        int i21 = fVar.a;
                        cArr4[i21] = cArr2[iIntValue2];
                        cArr4[i21 + 1] = cArr2[i20];
                    } else {
                        obj = null;
                        int i22 = fVar.b;
                        int i23 = fVar.e;
                        if (i22 == i23) {
                            int i24 = ((fVar.h + cCharValue) - 1) % cCharValue;
                            fVar.h = i24;
                            int i25 = ((i19 + cCharValue) - 1) % cCharValue;
                            fVar.j = i25;
                            int i26 = (i23 * cCharValue) + i25;
                            int i27 = fVar.a;
                            cArr4[i27] = cArr2[(i22 * cCharValue) + i24];
                            cArr4[i27 + 1] = cArr2[i26];
                        } else {
                            int i28 = (i22 * cCharValue) + i19;
                            int i29 = (i23 * cCharValue) + fVar.h;
                            int i30 = fVar.a;
                            cArr4[i30] = cArr2[i28];
                            cArr4[i30 + 1] = cArr2[i29];
                        }
                    }
                }
                fVar.a += 2;
                c4 = c11;
                i12 = i12;
                c3 = c5;
            }
        }
        $11 = ($10 + 15) % 128;
        for (int i31 = 0; i31 < i; i31++) {
            $10 = ($11 + 13) % 128;
            cArr4[i31] = (char) (cArr4[i31] ^ 13722);
        }
        objArr[0] = new String(cArr4);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0165  */
    /* JADX WARN: Code duplicated, block: B:44:0x0166  */
    private static void h(int i, boolean z, String str, int i2, int i3, Object[] objArr) throws Throwable {
        int i4;
        char[] cArr;
        Throwable cause;
        int i5 = $11 + 51;
        $10 = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
        char[] charArray = str != null ? str.toCharArray() : str;
        m mVar = new m();
        char[] cArr2 = new char[i2];
        int i10 = 0;
        mVar.d = 0;
        while (true) {
            int i11 = mVar.d;
            if (i11 >= i2) {
                break;
            }
            char c = charArray[i11];
            mVar.e = c;
            char c2 = (char) (i3 + c);
            cArr2[i11] = c2;
            try {
                Object[] objArr2 = new Object[2];
                objArr2[1] = Integer.valueOf(a);
                objArr2[i10] = Integer.valueOf(c2);
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1799938123);
                if (objE == null) {
                    int gidForName = Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 1275;
                    int iMyTid = (Process.myTid() >> 22) + 19;
                    char cResolveSizeAndState = (char) View.resolveSizeAndState(i10, i10, i10);
                    byte b2 = (byte) i10;
                    String str$$c = $$c((byte) 33, b2, (byte) (b2 - 1));
                    Class cls = Integer.TYPE;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(gidForName, iMyTid, cResolveSizeAndState, 852698796, false, str$$c, new Class[]{cls, cls});
                }
                cArr2[i11] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = new Object[2];
                objArr3[1] = mVar;
                objArr3[i10] = mVar;
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                if (objE2 == null) {
                    int i12 = i10;
                    byte b3 = (byte) i12;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 1162, Gravity.getAbsoluteGravity(i12, i12) + 19, (char) (4786 - View.resolveSizeAndState(i12, i12, i12)), -1425669691, false, $$c((byte) 35, b3, (byte) (b3 - 1)), new Class[]{Object.class, Object.class});
                }
                ((Method) objE2).invoke(null, objArr3);
                i10 = 0;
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
            int i13 = mVar.c;
            System.arraycopy(cArr3, 0, cArr2, i2 - i13, i13);
            int i14 = mVar.c;
            System.arraycopy(cArr3, i14, cArr2, 0, i2 - i14);
        }
        if (z) {
            int i15 = $11 + 1;
            $10 = i15 % 128;
            if (i15 % 2 != 0) {
                cArr = new char[i2];
                i4 = 0;
            } else {
                i4 = 0;
                cArr = new char[i2];
            }
            mVar.d = i4;
            while (true) {
                int i16 = mVar.d;
                if (i16 >= i2) {
                    break;
                }
                cArr[i16] = cArr2[(i2 - i16) - 1];
                Object[] objArr4 = {mVar, mVar};
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                if (objE3 == null) {
                    byte b4 = (byte) 0;
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1161 - View.getDefaultSize(0, 0), 18 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0), (char) (4786 - View.resolveSize(0, 0)), -1425669691, false, $$c((byte) 35, b4, (byte) (b4 - 1)), new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
            }
            cArr2 = cArr;
        }
        objArr[0] = new String(cArr2);
    }

    static void init$0() {
        $$a = new byte[]{75, SeosApduFactory.INS_REMOVE, 82, -20};
        $$b = 131;
    }

    @NotNull
    public final a a(@NotNull String str, @Nullable String str2, @NotNull d.a aVar, @NotNull Map<String, String> map) throws Throwable {
        Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(aVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(map, ResidentOffersDataFactory.EMPTY_STRING);
        Log4KeysLogger log4KeysLogger = this.c;
        Object[] objArr = new Object[1];
        g((byte) (39 - ExpandableListView.getPackedPositionChild(0L)), View.combineMeasuredStates(0, 0) + 18, "㗟㗟\u0018\u0010\n\u0014\u0014\t\u0012 \u000e\u0002\u0011\u0005\u0002\u000b\u0017\u0016", objArr);
        log4KeysLogger.debug(((String) objArr[0]).intern(), aVar.name(), str);
        try {
            URL url = new URL(str);
            a aVarB = b(d(aVar, url, str2, map).execute(), url);
            f = (j + 119) % 128;
            return aVarB;
        } catch (Exception e) {
            throw new com.assaabloy.mobilekeys.api.analytics.c.i.b(e.getMessage(), e);
        }
    }

    private final void a(URL url, int i, String str) throws Throwable {
        f = (j + 5) % 128;
        a.d dVar = a.d;
        if (a.d.e(i)) {
            j = (f + 17) % 128;
            Log4KeysLogger log4KeysLogger = this.c;
            Object[] objArr = new Object[1];
            h(Color.blue(0) + 31, true, "\u0017\u0018\f\uffc9ￕ&$\uffc9￣\u0015\u001b\u001e\uffc9\u0016\u0018\u001b\u000f\uffc9&$\uffc9\"\u0015\u0019\u000e\u001b\uffc9ￖￖￖ￥&$\uffc9￣\u001d\u0017\u000e\u001d", (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 39, 113 - ExpandableListView.getPackedPositionGroup(0L), objArr);
            log4KeysLogger.debug(((String) objArr[0]).intern(), Integer.valueOf(i), url.toString(), str);
            int i2 = j + 77;
            f = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
            return;
        }
        Log4KeysLogger log4KeysLogger2 = this.c;
        Object[] objArr2 = new Object[1];
        g((byte) (View.MeasureSpec.makeMeasureSpec(0, 0) + 2), 78 - Color.green(0), "\u0010\u0019㖹㖹\u0007\u0002\u001a\u0001\u0018\u0001\r\u001d\u0014\u000b\u0002\n\f\u0000\n\u0018\u001a#㗻㗻\u001a\u0018\u001c\u0011!\u001e\u000e 㗐㗐 \u0007\u0007\u001d\u0018\u001c\u0000\f\u0018\u001a\n\u000e#\u0006\u000e\u0014\u0003\r\n\u0014\u0013\t\u000e\b#\u0012\u001d\u0001\n\u0014\u0013\t\t\u0002\u001a\u0018\u001c\u0005\u001f\u001c\u0002\u000b\u0017\u0016", objArr2);
        log4KeysLogger2.warn(((String) objArr2[0]).intern(), url.toString(), Integer.valueOf(i), str);
    }

    public /* synthetic */ c(char c) {
        this((byte) 0);
    }

    public c() {
        this((char) 0);
    }
}
