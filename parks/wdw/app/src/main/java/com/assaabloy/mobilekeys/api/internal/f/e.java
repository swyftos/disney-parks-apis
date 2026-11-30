package com.assaabloy.mobilekeys.api.internal.f;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.ble.ReaderConnectionParams;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.mobilekeys.api.tsm.Environment;
import com.assaabloy.mobilekeys.endpointApi.dto.EndpointApiProperty;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.m;
import com.e.b.o;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import java.lang.reflect.Method;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import okhttp3.Call;
import okhttp3.CertificatePinner;
import okhttp3.ConnectionSpec;
import okhttp3.Cookie;
import okhttp3.CookieJar;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.bouncycastle.util.encoders.Base64;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Instrumented
public class e implements com.assaabloy.mobilekeys.api.internal.f.c {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static final Charset a;

    @Nullable
    private static final MediaType d;
    private static char[] f;
    private static int g;
    private static int h;
    private static long i;
    private static int j;
    private static int m;
    private static int o;

    @NotNull
    private final OkHttpClient b;

    @NotNull
    private final Log4KeysLogger c;

    @NotNull
    private final c e;

    static final class a extends Lambda implements Function0<com.assaabloy.mobilekeys.api.internal.f.a> {
        private /* synthetic */ String c;
        private /* synthetic */ String d = null;
        private /* synthetic */ com.assaabloy.mobilekeys.api.internal.f.c.e e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, com.assaabloy.mobilekeys.api.internal.f.c.e eVar) {
            super(0);
            this.c = str;
            this.e = eVar;
        }

        public final /* synthetic */ Object invoke() {
            return e.this.b(this.c, this.e, this.d);
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(byte b) {
            this();
        }
    }

    public static final class c implements CookieJar {

        @NotNull
        private final HashMap<String, List<Cookie>> d = new HashMap<>();

        c() {
        }

        @NotNull
        public final List<Cookie> loadForRequest(@NotNull HttpUrl httpUrl) {
            Intrinsics.checkNotNullParameter(httpUrl, ResidentOffersDataFactory.EMPTY_STRING);
            List<Cookie> list = this.d.get(httpUrl.host());
            return list == null ? new ArrayList() : list;
        }

        public final void saveFromResponse(@NotNull HttpUrl httpUrl, @NotNull List<Cookie> list) {
            Intrinsics.checkNotNullParameter(httpUrl, ResidentOffersDataFactory.EMPTY_STRING);
            Intrinsics.checkNotNullParameter(list, ResidentOffersDataFactory.EMPTY_STRING);
            this.d.put(httpUrl.host(), list);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0029). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(byte r7, short r8, int r9) {
        /*
            int r9 = r9 * 2
            int r9 = r9 + 4
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.f.e.$$a
            int r8 = 111 - r8
            int r7 = r7 * 4
            int r7 = 1 - r7
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r0
            r5 = r2
            r0 = r9
            goto L29
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r8
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r7) goto L23
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L23:
            r3 = r0[r9]
            r6 = r0
            r0 = r9
            r9 = r3
            r3 = r6
        L29:
            int r8 = r8 + r9
            int r9 = r0 + 1
            r0 = r3
            r3 = r5
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.f.e.$$c(byte, short, int):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        o = 0;
        m = 1;
        j = 0;
        h = 1;
        a();
        TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING);
        ViewConfiguration.getScrollBarSize();
        Color.rgb(0, 0, 0);
        new b((byte) 0);
        Object[] objArr = new Object[1];
        l(2 - (ViewConfiguration.getWindowTouchSlop() >> 8), true, "\u0010\u0011\ufff4￩\u0002", TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 5, 240 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING), objArr);
        a = Charset.forName(((String) objArr[0]).intern());
        MediaType.Companion companion = MediaType.Companion;
        Object[] objArr2 = new Object[1];
        k(31 - View.resolveSize(0, 0), (char) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) - 1), (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 277, objArr2);
        d = companion.parse(((String) objArr2[0]).intern());
        int i2 = m + 87;
        o = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    @JvmOverloads
    public e(@Nullable List<? extends Environment> list, int i2, int i3, int i4) throws Throwable {
        try {
            Object[] objArr = {e.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            this.c = (Log4KeysLogger) ((Method) (objE == null ? com.assaabloy.mobilekeys.api.internal.e.a(((Process.getThreadPriority(0) + 20) >> 6) + 704, 42 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), (char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 4769), -1006623861, false, "b", new Class[]{Class.class}) : objE)).invoke(null, objArr);
            c cVar = new c();
            this.e = cVar;
            ConnectionSpec connectionSpecBuild = new ConnectionSpec.Builder(ConnectionSpec.MODERN_TLS).build();
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            long j2 = i2;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            OkHttpClient.Builder builderCookieJar = builder.connectTimeout(j2, timeUnit).readTimeout(i3, timeUnit).writeTimeout(i4, timeUnit).followRedirects(true).followSslRedirects(true).retryOnConnectionFailure(true).cookieJar(cVar);
            builderCookieJar.connectionSpecs(CollectionsKt.listOf(connectionSpecBuild));
            if (list != null) {
                CertificatePinner.Builder builder2 = new CertificatePinner.Builder();
                for (Environment environment : list) {
                    String strHost = environment.host();
                    Intrinsics.checkNotNullExpressionValue(strHost, ResidentOffersDataFactory.EMPTY_STRING);
                    String strPublicKey = environment.publicKey();
                    Intrinsics.checkNotNullExpressionValue(strPublicKey, ResidentOffersDataFactory.EMPTY_STRING);
                    builder2.add(strHost, new String[]{strPublicKey});
                }
                builderCookieJar.certificatePinner(builder2.build());
            }
            this.b = builderCookieJar.build();
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    private final void a(URL url, int i2, String str) throws Throwable {
        String str2 = null;
        if (str != null) {
            Object[] objArr = new Object[1];
            k(9 - (ViewConfiguration.getScrollDefaultDelay() >> 16), (char) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 64140), MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 192, objArr);
            if (!StringsKt.contains$default(str, ((String) objArr[0]).intern(), false, 2, (Object) null)) {
                j = (h + 69) % 128;
                str2 = str;
            }
        }
        if (i2 != 200 && i2 != 201) {
            int i3 = j + 73;
            int i4 = i3 % 128;
            h = i4;
            if (i3 % 2 != 0 ? i2 != 202 : i2 != 24933) {
                j = (i4 + 71) % 128;
                if (i2 != 204) {
                    Log4KeysLogger log4KeysLogger = this.c;
                    Object[] objArr2 = new Object[1];
                    k(78 - (ViewConfiguration.getDoubleTapTimeout() >> 16), (char) ((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 23116), TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 201, objArr2);
                    log4KeysLogger.warn(((String) objArr2[0]).intern(), url.toString(), Integer.valueOf(i2), str2);
                    return;
                }
            }
        }
        Log4KeysLogger log4KeysLogger2 = this.c;
        Object[] objArr3 = new Object[1];
        l(4 - ((byte) KeyEvent.getModifierMetaStateMask()), false, "\u001d￣\uffc9$&￥ￖￖￖ\uffc9\u001b\u000e\u0019\u0015\"\uffc9$&\uffc9\u000f\u001b\u0018\u0016\uffc9\u001e\u001b\u0015￣\uffc9$&ￕ\uffc9\f\u0018\u0017\u001d\u000e\u0017", (ViewConfiguration.getWindowTouchSlop() >> 8) + 39, 261 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), objArr3);
        log4KeysLogger2.debug(((String) objArr3[0]).intern(), Integer.valueOf(i2), url.toString(), str2);
    }

    public static /* synthetic */ Object e(int i2, int i3, Object[] objArr, int i4, int i5, int i10, int i11) {
        int i12 = ~i2;
        int i13 = ~(i12 | i4);
        int i14 = ~i10;
        int i15 = (~(i14 | i2)) | i13;
        int i16 = ~i4;
        int i17 = i16 | i2;
        int i18 = i15 | (~i17);
        int i19 = i12 | i10;
        int i20 = i13 | (~i19);
        int i21 = (~(i4 | i19)) | (~(i12 | i14 | i16)) | (~(i17 | i10));
        int i22 = i2 + i10 + i11 + ((-1254723898) * i5) + ((-1667789834) * i3);
        int i23 = i22 * i22;
        int i24 = ((-534547663) * i2) + 1379663872 + ((-481802647) * i10) + ((-17581672) * i18) + (35163344 * i20) + (17581672 * i21) + ((-499384320) * i11) + ((-1033371648) * i5) + ((-106430464) * i3) + (1552875520 * i23);
        int i25 = ((i2 * (-402395399)) - 1316031342) + (i10 * (-402392591)) + (i18 * (-936)) + (i20 * 1872) + (i21 * 936) + (i11 * (-402393527)) + (i5 * (-1219896714)) + (i3 * (-610841306)) + (i23 * (-825819136));
        if (i24 + (i25 * i25 * (-1063190528)) != 1) {
            return c(objArr);
        }
        e eVar = (e) objArr[0];
        String str = (String) objArr[1];
        com.assaabloy.mobilekeys.api.internal.f.c.e eVar2 = (com.assaabloy.mobilekeys.api.internal.f.c.e) objArr[2];
        Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(eVar2, ResidentOffersDataFactory.EMPTY_STRING);
        a aVar = eVar.new a(str, eVar2);
        j = (h + 109) % 128;
        return aVar;
    }

    static void init$0() {
        $$a = new byte[]{75, 92, 28, -102};
        $$b = 122;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:44:0x01c1  */
    private static void k(int i2, char c2, int i3, Object[] objArr) throws Throwable {
        Throwable cause;
        int i4;
        char c3;
        o oVar = new o();
        long[] jArr = new long[i2];
        oVar.a = 0;
        while (true) {
            int i5 = oVar.a;
            if (i5 >= i2) {
                break;
            }
            $11 = ($10 + 87) % 128;
            try {
                Object[] objArr2 = {Integer.valueOf(f[i3 + i5])};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-862709795);
                Class cls = Integer.TYPE;
                if (objE == null) {
                    byte b2 = (byte) 0;
                    i4 = -171558535;
                    byte b3 = (byte) (b2 + 1);
                    c3 = 1;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 1216, KeyEvent.normalizeMetaState(0) + 19, (char) (ViewConfiguration.getKeyRepeatDelay() >> 16), 1794125508, false, $$c(b2, b3, (byte) (b3 - 1)), new Class[]{cls});
                } else {
                    i4 = -171558535;
                    c3 = 1;
                }
                Long l = (Long) ((Method) objE).invoke(null, objArr2);
                l.longValue();
                long j2 = i5;
                long j3 = i;
                Object[] objArr3 = new Object[4];
                objArr3[3] = Integer.valueOf(c2);
                objArr3[2] = Long.valueOf(j3);
                objArr3[c3] = Long.valueOf(j2);
                objArr3[0] = l;
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1318219869);
                if (objE2 == null) {
                    int iBlue = 2099 - Color.blue(0);
                    int iIndexOf = 19 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0);
                    char bitsPerPixel = (char) (60985 - ImageFormat.getBitsPerPixel(0));
                    byte b4 = (byte) 0;
                    byte b5 = b4;
                    String str$$c = $$c(b4, b5, b5);
                    Class cls2 = Long.TYPE;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iBlue, iIndexOf, bitsPerPixel, -386512572, false, str$$c, new Class[]{cls2, cls2, cls2, cls});
                }
                jArr[i5] = ((Long) ((Method) objE2).invoke(null, objArr3)).longValue();
                Object[] objArr4 = new Object[2];
                objArr4[c3] = oVar;
                objArr4[0] = oVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(i4);
                if (objE3 == null) {
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 2386, 17 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), (char) (4679 - Color.argb(0, 0, 0, 0)), 1403125856, false, "m", new Class[]{Object.class, Object.class});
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
        char[] cArr = new char[i2];
        oVar.a = 0;
        $10 = ($11 + 27) % 128;
        while (true) {
            int i10 = oVar.a;
            if (i10 >= i2) {
                objArr[0] = new String(cArr);
                return;
            }
            int i11 = $10 + 111;
            $11 = i11 % 128;
            if (i11 % 2 == 0) {
                cArr[i10] = (char) jArr[i10];
                Object[] objArr5 = {oVar, oVar};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
                if (objE4 == null) {
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getKeyRepeatDelay() >> 16) + 2386, ExpandableListView.getPackedPositionType(0L) + 17, (char) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 4680), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
                int i12 = 6 / 0;
            } else {
                cArr[i10] = (char) jArr[i10];
                Object[] objArr6 = {oVar, oVar};
                Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
                if (objE5 == null) {
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(ImageFormat.getBitsPerPixel(0) + 2387, AndroidCharacter.getMirror('0') - 31, (char) (TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                }
                ((Method) objE5).invoke(null, objArr6);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0164  */
    /* JADX WARN: Code duplicated, block: B:42:0x0165  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code duplicated, block: B:9:0x0025  */
    private static void l(int i2, boolean z, String str, int i3, int i4, Object[] objArr) throws Throwable {
        Object charArray;
        Throwable cause;
        int i5;
        int i10 = $11 + 57;
        int i11 = i10 % 128;
        $10 = i11;
        if (i10 % 2 != 0) {
            int i12 = 2 / 0;
            if (str != null) {
                $11 = (i11 + 93) % 128;
                charArray = str.toCharArray();
            } else {
                charArray = str;
            }
        } else if (str != null) {
            $11 = (i11 + 93) % 128;
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = (char[]) charArray;
        m mVar = new m();
        char[] cArr2 = new char[i3];
        mVar.d = 0;
        while (true) {
            int i13 = mVar.d;
            if (i13 >= i3) {
                break;
            }
            char c2 = cArr[i13];
            mVar.e = c2;
            char c3 = (char) (i4 + c2);
            cArr2[i13] = c3;
            try {
                Object[] objArr2 = {Integer.valueOf(c3), Integer.valueOf(g)};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1799938123);
                if (objE == null) {
                    int keyRepeatDelay = 1274 - (ViewConfiguration.getKeyRepeatDelay() >> 16);
                    int scrollBarSize = 19 - (ViewConfiguration.getScrollBarSize() >> 8);
                    char cArgb = (char) Color.argb(0, 0, 0, 0);
                    i5 = 224540892;
                    byte b2 = (byte) 0;
                    String str$$c = $$c(b2, (byte) (b2 | 9), b2);
                    Class cls = Integer.TYPE;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(keyRepeatDelay, scrollBarSize, cArgb, 852698796, false, str$$c, new Class[]{cls, cls});
                } else {
                    i5 = 224540892;
                }
                cArr2[i13] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {mVar, mVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i5);
                if (objE2 == null) {
                    byte b3 = (byte) 0;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 1161, TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 20, (char) (Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 4787), -1425669691, false, $$c(b3, (byte) (b3 | 7), b3), new Class[]{Object.class, Object.class});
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
        if (i2 > 0) {
            $10 = ($11 + 109) % 128;
            mVar.c = i2;
            char[] cArr3 = new char[i3];
            System.arraycopy(cArr2, 0, cArr3, 0, i3);
            int i14 = mVar.c;
            System.arraycopy(cArr3, 0, cArr2, i3 - i14, i14);
            int i15 = mVar.c;
            System.arraycopy(cArr3, i15, cArr2, 0, i3 - i15);
        }
        if (z) {
            char[] cArr4 = new char[i3];
            mVar.d = 0;
            while (true) {
                int i16 = mVar.d;
                if (i16 >= i3) {
                    break;
                }
                $11 = ($10 + 117) % 128;
                cArr4[i16] = cArr2[(i3 - i16) - 1];
                Object[] objArr4 = {mVar, mVar};
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                if (objE3 == null) {
                    byte b4 = (byte) 0;
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(Color.green(0) + 1161, (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 19, (char) (View.MeasureSpec.getSize(0) + 4786), -1425669691, false, $$c(b4, (byte) (b4 | 7), b4), new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
            }
            $11 = ($10 + 47) % 128;
            cArr2 = cArr4;
        }
        objArr[0] = new String(cArr2);
    }

    @NotNull
    public final com.assaabloy.mobilekeys.api.internal.f.a b(@NotNull String str, @NotNull com.assaabloy.mobilekeys.api.internal.f.c.e eVar, @Nullable String str2) throws Throwable {
        h = (j + 73) % 128;
        Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(eVar, ResidentOffersDataFactory.EMPTY_STRING);
        Object[] objArr = new Object[1];
        k(16 - (ViewConfiguration.getLongPressTimeout() >> 16), (char) (View.getDefaultSize(0, 0) + 11451), 39 - (ViewConfiguration.getKeyRepeatDelay() >> 16), objArr);
        com.assaabloy.mobilekeys.api.internal.f.a aVarA = com.assaabloy.mobilekeys.api.internal.f.c.b.a(this, str, ((String) objArr[0]).intern(), null, eVar, str2);
        int i2 = j + 71;
        h = i2 % 128;
        if (i2 % 2 != 0) {
            return aVarA;
        }
        throw null;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.f.c
    @NotNull
    public final com.assaabloy.mobilekeys.api.internal.f.a c(@NotNull String str, @NotNull com.assaabloy.mobilekeys.api.internal.f.c.e eVar, @Nullable String str2, @NotNull Map<String, String> map) throws Throwable {
        h = (j + 3) % 128;
        Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(eVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(map, ResidentOffersDataFactory.EMPTY_STRING);
        Object[] objArr = new Object[1];
        k(TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 17, (char) ((KeyEvent.getMaxKeyCode() >> 16) + 11451), ((Process.getThreadPriority(0) + 20) >> 6) + 39, objArr);
        com.assaabloy.mobilekeys.api.internal.f.a aVarD = d(str, ((String) objArr[0]).intern(), null, eVar, str2, map);
        int i2 = h + 105;
        j = i2 % 128;
        if (i2 % 2 == 0) {
            return aVarD;
        }
        throw null;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.f.c
    @NotNull
    public final com.assaabloy.mobilekeys.api.internal.f.a d(@NotNull String str, @NotNull String str2, @Nullable String str3, @NotNull com.assaabloy.mobilekeys.api.internal.f.c.e eVar, @Nullable String str4, @NotNull Map<String, String> map) throws Throwable {
        Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(str2, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(eVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(map, ResidentOffersDataFactory.EMPTY_STRING);
        b(str, str3, eVar);
        try {
            URL url = new URL(str);
            com.assaabloy.mobilekeys.api.internal.f.a aVarB = b(c(eVar, url, str2, str3, str4, map).execute(), url);
            int i2 = j + 15;
            h = i2 % 128;
            if (i2 % 2 != 0) {
                return aVarB;
            }
            throw null;
        } catch (Exception e) {
            Log4KeysLogger log4KeysLogger = this.c;
            Object[] objArr = new Object[1];
            k(39 - ((Process.getThreadPriority(0) + 20) >> 6), (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), ViewConfiguration.getFadingEdgeLength() >> 16, objArr);
            log4KeysLogger.warn(((String) objArr[0]).intern(), (Throwable) e);
            throw new f(e.getMessage(), e);
        }
    }

    @Override // com.assaabloy.mobilekeys.api.internal.f.c
    @NotNull
    public final com.assaabloy.mobilekeys.api.internal.f.a e(@NotNull String str, @Nullable String str2, @NotNull com.assaabloy.mobilekeys.api.internal.f.c.e eVar, @Nullable String str3) throws Throwable {
        j = (h + 113) % 128;
        Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(eVar, ResidentOffersDataFactory.EMPTY_STRING);
        Object[] objArr = new Object[1];
        k(View.getDefaultSize(0, 0) + 16, (char) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 11450), MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 40, objArr);
        com.assaabloy.mobilekeys.api.internal.f.a aVarA = com.assaabloy.mobilekeys.api.internal.f.c.b.a(this, str, ((String) objArr[0]).intern(), str2, eVar, str3);
        int i2 = h + 123;
        j = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 91 / 0;
        }
        return aVarA;
    }

    private final com.assaabloy.mobilekeys.api.internal.f.a b(Response response, URL url) throws Throwable {
        String strString;
        int iCode = response.code();
        ResponseBody responseBodyBody = response.body();
        if (responseBodyBody != null) {
            strString = responseBodyBody.string();
            h = (j + 79) % 128;
        } else {
            strString = null;
        }
        a(url, iCode, strString);
        if (iCode != 503) {
            j = (h + 125) % 128;
            return new com.assaabloy.mobilekeys.api.internal.f.a(iCode, strString);
        }
        Object[] objArr = new Object[1];
        k(21 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), (char) (1 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1))), 187 - AndroidCharacter.getMirror('0'), objArr);
        throw new f(((String) objArr[0]).intern());
    }

    /* JADX WARN: Code duplicated, block: B:24:0x011a  */
    /* JADX WARN: Code duplicated, block: B:25:0x0127  */
    private final Call c(com.assaabloy.mobilekeys.api.internal.f.c.e eVar, URL url, String str, String str2, String str3, Map<String, String> map) throws Throwable {
        RequestBody requestBodyCreate;
        Request.Builder builderUrl = new Request.Builder().url(url);
        Object[] objArr = new Object[1];
        k(12 - (ViewConfiguration.getScrollBarSize() >> 8), (char) (21862 - KeyEvent.normalizeMetaState(0)), (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 55, objArr);
        Request.Builder builderAddHeader = builderUrl.addHeader(((String) objArr[0]).intern(), str);
        Object[] objArr2 = new Object[1];
        l(5 - Color.alpha(0), true, "\u000e\u0003\u0001\u0001\uffdf\u0012", (ViewConfiguration.getEdgeSlop() >> 16) + 6, 272 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), objArr2);
        Request.Builder builderAddHeader2 = builderAddHeader.addHeader(((String) objArr2[0]).intern(), str);
        if (!map.isEmpty()) {
            int i2 = h + 105;
            j = i2 % 128;
            if (i2 % 2 == 0) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    builderAddHeader2.addHeader(entry.getKey(), entry.getValue());
                }
            } else {
                map.entrySet().iterator();
                throw null;
            }
        }
        if (eVar != com.assaabloy.mobilekeys.api.internal.f.c.e.e) {
            h = (j + 35) % 128;
            if (str2 == null) {
                requestBodyCreate = null;
            } else if (str2.length() > 0) {
                int i3 = (h + 105) % 128;
                j = i3;
                h = (i3 + 95) % 128;
                Object[] objArr3 = new Object[1];
                k(((Process.getThreadPriority(0) + 20) >> 6) + 16, (char) (11451 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))), 39 - KeyEvent.getDeadChar(0, 0), objArr3);
                if (Intrinsics.areEqual(str, ((String) objArr3[0]).intern())) {
                    int i4 = j + 123;
                    h = i4 % 128;
                    if (i4 % 2 == 0) {
                        requestBodyCreate = RequestBody.Companion.create(str2, d);
                        int i5 = 95 / 0;
                    } else {
                        requestBodyCreate = RequestBody.Companion.create(str2, d);
                    }
                } else {
                    requestBodyCreate = RequestBody.Companion.create(str2, MediaType.Companion.parse(str));
                }
            } else {
                requestBodyCreate = RequestBody.Companion.create(str2, MediaType.Companion.parse(str));
            }
        } else {
            requestBodyCreate = null;
        }
        builderAddHeader2.method(eVar.name(), requestBodyCreate);
        if (str3 != null) {
            h = (j + 73) % 128;
            Log4KeysLogger log4KeysLogger = this.c;
            Object[] objArr4 = new Object[1];
            k(30 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), (char) ExpandableListView.getPackedPositionType(0L), Drawable.resolveOpacity(0, 0) + 67, objArr4);
            log4KeysLogger.debug(((String) objArr4[0]).intern());
            Object[] objArr5 = new Object[1];
            k(TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 14, (char) ((-1) - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))), 96 - Gravity.getAbsoluteGravity(0, 0), objArr5);
            builderAddHeader2.addHeader(((String) objArr5[0]).intern(), str3);
        } else if (url.getUserInfo() != null) {
            int i10 = j + 35;
            h = i10 % 128;
            if (i10 % 2 != 0) {
                if (map.isEmpty()) {
                    Log4KeysLogger log4KeysLogger2 = this.c;
                    Object[] objArr6 = new Object[1];
                    k(TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 30, (char) (37630 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING)), 109 - (Process.myPid() >> 22), objArr6);
                    log4KeysLogger2.debug(((String) objArr6[0]).intern());
                    String userInfo = url.getUserInfo();
                    Intrinsics.checkNotNullExpressionValue(userInfo, ResidentOffersDataFactory.EMPTY_STRING);
                    Charset charset = a;
                    Intrinsics.checkNotNullExpressionValue(charset, ResidentOffersDataFactory.EMPTY_STRING);
                    byte[] bytes = userInfo.getBytes(charset);
                    Intrinsics.checkNotNullExpressionValue(bytes, ResidentOffersDataFactory.EMPTY_STRING);
                    byte[] bArrEncode = Base64.encode(bytes);
                    Object[] objArr7 = new Object[1];
                    k(13 - Color.argb(0, 0, 0, 0), (char) (ViewConfiguration.getTouchSlop() >> 8), View.resolveSizeAndState(0, 0, 0) + 96, objArr7);
                    String strIntern = ((String) objArr7[0]).intern();
                    StringBuilder sb = new StringBuilder();
                    Object[] objArr8 = new Object[1];
                    l(3 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), true, "\f￭ￋ\u000e\u0014\u001e", 7 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), 259 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), objArr8);
                    sb.append(((String) objArr8[0]).intern());
                    Intrinsics.checkNotNullExpressionValue(bArrEncode, ResidentOffersDataFactory.EMPTY_STRING);
                    Intrinsics.checkNotNullExpressionValue(charset, ResidentOffersDataFactory.EMPTY_STRING);
                    sb.append(new String(bArrEncode, charset));
                    builderAddHeader2.addHeader(strIntern, sb.toString());
                }
            } else {
                map.isEmpty();
                throw null;
            }
        }
        Request requestBuild = OkHttp3Instrumentation.build(builderAddHeader2);
        OkHttpClient okHttpClient = this.b;
        return okHttpClient == null ? okHttpClient.newCall(requestBuild) : OkHttp3Instrumentation.newCall(okHttpClient, requestBuild);
    }

    static void a() {
        f = new char[]{62598, 31365, 59609, 24112, 52321, 13287, 41356, 6087, 34058, 2939, 31406, 59615, 24278, 52244, 12911, 41390, 6113, 34267, 2818, 31084, 59579, 24302, 52437, 12808, 40963, 6068, 34276, 3025, 31005, 61250, 24248, 52475, 12842, 40984, 5701, 34277, 2995, 31036, 61190, 55321, 22076, 50272, 29320, 57537, 7967, 36129, 15200, 43441, 10179, 22046, 50283, 29282, 57519, 7887, 36122, 41446, 12286, 48547, 2893, 39184, 26319, 62697, 17124, 53329, 24072, 12253, 48636, 62614, 31364, 59586, 24113, 52340, 13287, 41395, 6139, 34103, 2887, 31384, 59615, 24295, 52276, 12886, 41455, 6114, 34242, 2847, 31095, 59580, 24309, 52434, 12821, 41026, 6051, 34274, 3024, 31005, 62594, 31362, 59615, 24119, 52348, 13237, 41362, 6101, 34050, 2915, 31394, 59536, 24285, 26216, 59514, 31292, 52431, 24202, 41241, 13133, 34053, 6089, 39353, 59413, 31331, 52268, 24298, 41100, 13138, 34141, 5928, 39392, 60309, 31301, 52246, 24119, 41208, 12967, 34120, 5889, 39208, 60386, 32183, 62608, 31378, 59588, 24108, 52275, 13203, 41384, 6114, 34115, 2917, 31406, 59531, 24262, 52245, 12917, 41386, 6119, 34199, 2910, 31023, 59616, 62702, 31450, 59526, 24161, 52275, 13244, 41350, 6031, 34071, 2936, 31467, 59530, 24257, 52235, 12833, 41455, 6136, 34250, 2887, 31039, 59568, 24296, 52437, 12827, 41030, 6073, 34303, 2949, 31059, 61276, 24230, 3631, 32783, 4690, 42170, 14026, 51493, 23325, 60743, 32640, 44723, 8342, 45770, 1086, 38527, 27097, 64466, 19840, 57162, 20786, 8433, 45782, 1179, 38411, 26678, 64419, 19873, 57236, 20809, 9086, 45804, 1214, 38548, 26688, 64010, 19944, 57268, 20885, 9034, 46343, 1207, 38539, 26715, 64111, 19511, 57267, 20909, 9070, 46404, 1811, 38592, 26805, 64116, 19542, 56927, 20941, 9144, 46449, 1903, 39214, 26869, 64159, 19519, 56880, 20490, 9103, 46543, 1912, 39208, 27415, 64218, 19665, 56887, 20536, 9202, 46487, 1991, 39294, 27450, 64248, 19652, 56962, 20552, 8766, 46525, 1939, 39300, 27478, 62626, 31367, 59611, 24115, 52346, 13220, 41370, 6107, 34058, 2936, 31397, 59600, 24281, 52244, 12916, 41377, 6072, 34199, 2824, 31095, 59570, 24309, 52424, 12810, 41047, 6122, 34302, 3019, 30997, 61194, 24291};
        i = 5570589283020667639L;
        g = -2108220411;
    }

    private static String e(String str) {
        int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
        int iUptimeMillis = (int) SystemClock.uptimeMillis();
        int startUptimeMillis = (int) Process.getStartUptimeMillis();
        return (String) e(2007186738, Process.myTid(), new Object[]{str}, startElapsedRealtime, startUptimeMillis, -2007186738, iUptimeMillis);
    }

    @Override // com.assaabloy.mobilekeys.api.internal.f.c
    @NotNull
    public final Function0<com.assaabloy.mobilekeys.api.internal.f.a> e(@NotNull String str, @NotNull com.assaabloy.mobilekeys.api.internal.f.c.e eVar) throws f {
        Object[] objArr = {this, str, eVar};
        int iActiveCount = Thread.activeCount();
        int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
        return (Function0) e(1001513192, (int) Process.getElapsedCpuTime(), objArr, iActiveCount, (int) Runtime.getRuntime().maxMemory(), -1001513191, iElapsedRealtime);
    }

    private final void b(String str, String str2, com.assaabloy.mobilekeys.api.internal.f.c.e eVar) throws Throwable {
        j = (h + 119) % 128;
        Log4KeysLogger log4KeysLogger = this.c;
        Object[] objArr = new Object[1];
        k(30 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'), (char) (ViewConfiguration.getTouchSlop() >> 8), 160 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), objArr);
        String strIntern = ((String) objArr[0]).intern();
        String strName = eVar.name();
        int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
        int iUptimeMillis = (int) SystemClock.uptimeMillis();
        int startUptimeMillis = (int) Process.getStartUptimeMillis();
        log4KeysLogger.debug(strIntern, strName, str, (String) e(2007186738, Process.myTid(), new Object[]{str2}, startElapsedRealtime, startUptimeMillis, -2007186738, iUptimeMillis));
        int i2 = j + 111;
        h = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static void b(JsonObject jsonObject) {
        int i2 = (j + 113) % 128;
        h = i2;
        if (jsonObject != null) {
            jsonObject.remove(EndpointApiProperty.ACCESS_TOKEN.toString());
            jsonObject.remove(EndpointApiProperty.PUSH_ID.toString());
        } else {
            j = (i2 + 67) % 128;
        }
    }

    public /* synthetic */ e(List list, int i2, int i3, int i4, int i5) {
        this((i5 & 1) != 0 ? null : list, (i5 & 2) != 0 ? 6000 : i2, (i5 & 4) != 0 ? 15000 : i3, (i5 & 8) != 0 ? ReaderConnectionParams.DEFAULT_CONNECTION_TIMEOUT : i4);
    }

    @JvmOverloads
    public e() {
        this(null, 0, 0, 0, 31);
    }

    private static /* synthetic */ Object c(Object[] objArr) throws Throwable {
        String str = (String) objArr[0];
        int i2 = h + 95;
        j = i2 % 128;
        if (i2 % 2 == 0) {
            if (str != null) {
            }
            return str;
        }
        int i3 = 18 / 0;
        if (str == null) {
            return str;
        }
        boolean zContains = StringsKt.contains(str, EndpointApiProperty.ACCESS_TOKEN.toString(), true);
        if (StringsKt.contains(str, EndpointApiProperty.PUSH_ID.toString(), true) || zContains) {
            try {
                JsonObject asJsonObject = ((JsonElement) GsonInstrumentation.fromJson(new Gson(), str, JsonElement.class)).getAsJsonObject();
                Object[] objArr2 = new Object[1];
                l((ViewConfiguration.getScrollBarSize() >> 8) + 3, false, "\ufffb\ufff7\u0005\u0002\u0004\u0001\u0002\ufff7\u0004\u0006", ((byte) KeyEvent.getModifierMetaStateMask()) + 11, (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 282, objArr2);
                JsonElement jsonElement = asJsonObject.get(((String) objArr2[0]).intern());
                b(jsonElement != null ? jsonElement.getAsJsonObject() : null);
                String string = asJsonObject.toString();
                h = (j + 65) % 128;
                return string;
            } catch (Exception unused) {
                return null;
            }
        }
        return str;
    }
}
