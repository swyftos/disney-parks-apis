package com.assaabloy.mobilekeys.api.internal.statistics;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import com.assaabloy.mobilekeys.api.Region;
import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.AsyncTaskInstrumentation;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Instrumented
public final class g implements aa {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final byte[] $$d = null;
    private static final int $$e = 0;
    private static final int $$f = 0;
    private static int $10;
    private static int $11;

    @NotNull
    private static final Log4KeysLogger g;
    private static long j;
    private static char k;
    private static char l;
    private static char m;
    private static char n;
    private static int o;
    private static int p;
    private static boolean q;
    private static char[] r;
    private static boolean s;
    private static char t;
    private static int u;
    private static int v;
    private static int x;
    private static int y;

    @NotNull
    private final com.assaabloy.mobilekeys.api.internal.f.c a;

    @NotNull
    private final Context b;

    @NotNull
    private final SharedPreferences c;

    @NotNull
    private final String d;

    @NotNull
    private final com.assaabloy.mobilekeys.api.internal.b.a e;

    @NotNull
    private final com.assaabloy.mobilekeys.api.internal.c.d f;

    @NotNull
    private final Executor h;

    @NotNull
    private ValidEventFilter i;

    static final class a extends Lambda implements Function1<Throwable, Unit> {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static int a;
        public static final a b;
        private static int c;
        private static int d;
        private static long e;
        private static int i;

        /* JADX WARN: Code duplicated, block: B:10:0x0025  */
        /* JADX WARN: Code duplicated, block: B:8:0x001f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x0027). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(byte r6, int r7, short r8) {
            /*
                byte[] r0 = com.assaabloy.mobilekeys.api.internal.statistics.g.a.$$a
                int r7 = 108 - r7
                int r8 = r8 * 4
                int r8 = r8 + 1
                int r6 = r6 * 4
                int r6 = 3 - r6
                byte[] r1 = new byte[r8]
                r2 = 0
                if (r0 != 0) goto L15
                r3 = r7
                r7 = r8
                r4 = r2
                goto L27
            L15:
                r3 = r2
            L16:
                int r4 = r3 + 1
                byte r5 = (byte) r7
                int r6 = r6 + 1
                r1[r3] = r5
                if (r4 != r8) goto L25
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L25:
                r3 = r0[r6]
            L27:
                int r7 = r7 + r3
                r3 = r4
                goto L16
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.statistics.g.a.$$c(byte, int, short):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            d = 0;
            i = 1;
            a = 0;
            c = 1;
            d();
            b = new a();
            i = (d + 49) % 128;
        }

        a() {
            super(1);
        }

        private static void a(@NotNull Throwable th2) throws Throwable {
            a = (c + 95) % 128;
            Intrinsics.checkNotNullParameter(th2, ResidentOffersDataFactory.EMPTY_STRING);
            Log4KeysLogger log4KeysLoggerD = g.d();
            Object[] objArr = new Object[1];
            f("棭梮\udfa6髏䡧\ue997숞⛩粑쏱혭\u0ad2䂩\uf7d9屮Ằ哑ᮡ蹥\ue2ac㣡࿀鉯\uf6a0ೣ㏔ꚍ\uda69ျ✰䪗깁\ue420䬓廳뉋졟罦拆虥\udc46捴盱樋ꁸ靋᪷熵떃뢠⼟䗡馤겇㌬⦅涷킐은㶶熝쓭\ueb54Ǖ䗵\ue8d3ｶᖛ⤄ᰦ莞略㵕>鞭쵘", ViewConfiguration.getFadingEdgeLength() >> 16, objArr);
            log4KeysLoggerD.warn(((String) objArr[0]).intern(), th2);
            c = (a + 29) % 128;
        }

        static void d() {
            e = 3548405872169214457L;
        }

        private static void f(String str, int i2, Object[] objArr) throws Throwable {
            char[] charArray;
            int i3 = $10;
            $11 = (i3 + 95) % 128;
            if (str != null) {
                $11 = (i3 + 101) % 128;
                charArray = str.toCharArray();
            } else {
                charArray = str;
            }
            com.e.b.q qVar = new com.e.b.q();
            char[] cArrA = com.e.b.q.a(e ^ (-8505602535158831873L), charArray, i2);
            qVar.b = 4;
            $11 = ($10 + 53) % 128;
            while (true) {
                int i4 = qVar.b;
                if (i4 >= cArrA.length) {
                    objArr[0] = new String(cArrA, 4, cArrA.length - 4);
                    return;
                }
                int i5 = i4 - 4;
                qVar.e = i5;
                try {
                    Object[] objArr2 = {Long.valueOf(cArrA[i4] ^ cArrA[i4 % 4]), Long.valueOf(i5), Long.valueOf(e)};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-783806121);
                    if (objE == null) {
                        int maximumDrawingCacheSize = 1982 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                        int offsetAfter = 19 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0);
                        char c2 = (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                        byte b2 = (byte) 0;
                        byte b3 = b2;
                        String str$$c = $$c(b2, b3, b3);
                        Class cls = Long.TYPE;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(maximumDrawingCacheSize, offsetAfter, c2, 1999382606, false, str$$c, new Class[]{cls, cls, cls});
                    }
                    cArrA[i4] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    Object[] objArr3 = {qVar, qVar};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-113631497);
                    if (objE2 == null) {
                        byte b4 = (byte) 0;
                        byte b5 = (byte) (b4 + 1);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 2079, 20 - (KeyEvent.getMaxKeyCode() >> 16), (char) ((Process.myTid() >> 22) + 56878), 1600006126, false, $$c(b4, b5, (byte) (b5 - 1)), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE2).invoke(null, objArr3);
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
        }

        static void init$0() {
            $$a = new byte[]{16, -5, SeosApduFactory.INS_FS_OPS, -44};
            $$b = 122;
        }

        public final /* synthetic */ Object invoke(Object obj) throws Throwable {
            int i2 = c + 39;
            a = i2 % 128;
            int i3 = i2 % 2;
            a((Throwable) obj);
            if (i3 == 0) {
                return Unit.INSTANCE;
            }
            int i4 = 55 / 0;
            return Unit.INSTANCE;
        }
    }

    public static final class e {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static int a;
        private static long b;
        private static char[] c;
        private static int d;

        /* JADX WARN: Code duplicated, block: B:10:0x0021  */
        /* JADX WARN: Code duplicated, block: B:8:0x001b  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0021 -> B:11:0x0025). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0021
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(int r5, byte r6, byte r7) {
            /*
                int r6 = 111 - r6
                int r5 = r5 * 2
                int r5 = r5 + 4
                int r7 = r7 * 4
                int r0 = r7 + 1
                byte[] r1 = com.assaabloy.mobilekeys.api.internal.statistics.g.e.$$a
                byte[] r0 = new byte[r0]
                r2 = 0
                if (r1 != 0) goto L15
                r4 = r5
                r6 = r7
                r3 = r2
                goto L25
            L15:
                r3 = r2
            L16:
                byte r4 = (byte) r6
                r0[r3] = r4
                if (r3 != r7) goto L21
                java.lang.String r5 = new java.lang.String
                r5.<init>(r0, r2)
                return r5
            L21:
                int r3 = r3 + 1
                r4 = r1[r5]
            L25:
                int r5 = r5 + 1
                int r6 = r6 + r4
                goto L16
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.statistics.g.e.$$c(int, byte, byte):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            a = 0;
            d = 1;
            c = new char[]{62630, 39682, 11208, 48008, 19051, 55933, 27367, 64163, 35094, 6601, 43414, 14385, 62700, 39757, 11139, 48086, 18993, 55906, 27303, 64245, 35147, 6531, 54386, 48102, 2861, 39792, 27340, 64214, 18952, 55901, 43432, 14646, 35173, 6349, 59597, 30741, 51268, 24552, 12076, 49022, 3722, 40607, 28252, 65096, 19959, 62612, 39701, 11230, 48070, 19057, 55871, 27389, 64226, 35098, 6606, 43401, 14459, 51319, 22780, 59566, 32602, 4054, 40855, 11902, 48695, 20223, 56997, 27993, 65014, 36238, 7274, 44092, 15597, 52386, 21288, 58320, 29598, 587, 37486, 8877, 45757, 16642};
            b = 2226463690792409972L;
        }

        private e() {
        }

        private static String b(String str, String str2) throws Throwable {
            String strE = e(str2);
            String externalForm = null;
            try {
                URL url = new URL(str);
                String protocol = url.getProtocol();
                String host = url.getHost();
                int port = url.getPort();
                StringBuilder sb = new StringBuilder();
                sb.append(url.getPath());
                sb.append(strE);
                externalForm = new URI(protocol, null, host, port, sb.toString(), null, null).toURL().toExternalForm();
            } catch (MalformedURLException e) {
                Log4KeysLogger log4KeysLoggerD = g.d();
                Object[] objArr = new Object[1];
                f(24 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), (char) (8435 - (ViewConfiguration.getScrollBarFadeDuration() >> 16)), 21 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), objArr);
                log4KeysLoggerD.error(((String) objArr[0]).intern(), str, e);
            } catch (URISyntaxException e2) {
                Log4KeysLogger log4KeysLoggerD2 = g.d();
                Object[] objArr2 = new Object[1];
                f(TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 37, (char) (ExpandableListView.getPackedPositionChild(0L) + 1), 46 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), objArr2);
                log4KeysLoggerD2.error(((String) objArr2[0]).intern(), strE, e2);
            }
            int i = a + 27;
            d = i % 128;
            if (i % 2 == 0) {
                int i2 = 99 / 0;
            }
            return externalForm;
        }

        public static final /* synthetic */ String c(String str, String str2) throws Throwable {
            int i = d + 95;
            a = i % 128;
            if (i % 2 != 0) {
                b(str, str2);
                throw null;
            }
            String strB = b(str, str2);
            int i2 = a + 11;
            d = i2 % 128;
            if (i2 % 2 != 0) {
                return strB;
            }
            throw null;
        }

        private static String e(String str) throws Throwable {
            StringBuilder sb = new StringBuilder();
            Object[] objArr = new Object[1];
            f(12 - (ViewConfiguration.getEdgeSlop() >> 16), (char) ExpandableListView.getPackedPositionType(0L), (-1) - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING), objArr);
            sb.append(((String) objArr[0]).intern());
            sb.append(Build.MANUFACTURER);
            sb.append('/');
            sb.append(Build.MODEL);
            sb.append('/');
            sb.append(Build.VERSION.RELEASE);
            Object[] objArr2 = new Object[1];
            f(10 - (ViewConfiguration.getEdgeSlop() >> 16), (char) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 1), TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 12, objArr2);
            sb.append(((String) objArr2[0]).intern());
            sb.append(str);
            sb.append('/');
            String string = sb.toString();
            int i = a + 59;
            d = i % 128;
            if (i % 2 == 0) {
                int i2 = 50 / 0;
            }
            return string;
        }

        /* JADX WARN: Code duplicated, block: B:44:0x01d0  */
        /* JADX WARN: Code duplicated, block: B:45:0x01d1  */
        private static void f(int i, char c2, int i2, Object[] objArr) throws Throwable {
            Throwable cause;
            int i3;
            char c3;
            com.e.b.o oVar = new com.e.b.o();
            long[] jArr = new long[i];
            int i4 = 0;
            oVar.a = 0;
            $11 = ($10 + 11) % 128;
            while (true) {
                int i5 = oVar.a;
                if (i5 >= i) {
                    break;
                }
                try {
                    Object[] objArr2 = {Integer.valueOf(c[i2 + i5])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-862709795);
                    Class cls = Integer.TYPE;
                    if (objE == null) {
                        i3 = -171558535;
                        c3 = 1;
                        byte b2 = (byte) i4;
                        byte b3 = (byte) (b2 + 1);
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(1217 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i4, i4) + 19, (char) ((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) - 1), 1794125508, false, $$c(b2, b3, (byte) (b3 - 1)), new Class[]{cls});
                    } else {
                        i3 = -171558535;
                        c3 = 1;
                    }
                    Long l = (Long) ((Method) objE).invoke(null, objArr2);
                    l.longValue();
                    long j = i5;
                    long j2 = b;
                    Object[] objArr3 = new Object[4];
                    objArr3[3] = Integer.valueOf(c2);
                    objArr3[2] = Long.valueOf(j2);
                    objArr3[c3] = Long.valueOf(j);
                    objArr3[i4] = l;
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1318219869);
                    if (objE2 == null) {
                        int iKeyCodeFromString = KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 2099;
                        int i10 = 20 - (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1));
                        char cBlue = (char) (60986 - Color.blue(i4));
                        byte b4 = (byte) i4;
                        byte b5 = b4;
                        String str$$c = $$c(b4, b5, b5);
                        Class cls2 = Long.TYPE;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iKeyCodeFromString, i10, cBlue, -386512572, false, str$$c, new Class[]{cls2, cls2, cls2, cls});
                    }
                    jArr[i5] = ((Long) ((Method) objE2).invoke(null, objArr3)).longValue();
                    Object[] objArr4 = new Object[2];
                    objArr4[c3] = oVar;
                    objArr4[i4] = oVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(i3);
                    if (objE3 == null) {
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(KeyEvent.normalizeMetaState(i4) + 2386, 17 - ((Process.getThreadPriority(i4) + 20) >> 6), (char) (TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                    i4 = i4;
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
            int i11 = i4;
            char[] cArr = new char[i];
            oVar.a = i11;
            $11 = ($10 + 95) % 128;
            while (true) {
                int i12 = oVar.a;
                if (i12 >= i) {
                    objArr[0] = new String(cArr);
                    return;
                }
                int i13 = $10 + 55;
                $11 = i13 % 128;
                if (i13 % 2 == 0) {
                    cArr[i12] = (char) jArr[i12];
                    Object[] objArr5 = {oVar, oVar};
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
                    if (objE4 == null) {
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a((-16774830) - Color.rgb(0, 0, 0), 17 - (Process.myTid() >> 22), (char) (Color.alpha(0) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE4).invoke(null, objArr5);
                    throw null;
                }
                cArr[i12] = (char) jArr[i12];
                Object[] objArr6 = {oVar, oVar};
                Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
                if (objE5 == null) {
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(2386 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 17, (char) (4679 - View.MeasureSpec.makeMeasureSpec(0, 0)), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                }
                ((Method) objE5).invoke(null, objArr6);
            }
        }

        static void init$0() {
            $$a = new byte[]{100, 45, -127, -123};
            $$b = 32;
        }

        public /* synthetic */ e(byte b2) {
            this();
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0027  */
    /* JADX WARN: Code duplicated, block: B:8:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x0029). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0027
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$g(int r6, byte r7, byte r8) {
        /*
            int r6 = r6 * 3
            int r6 = 4 - r6
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.statistics.g.$$c
            int r8 = r8 * 3
            int r1 = 1 - r8
            int r7 = r7 + 103
            byte[] r1 = new byte[r1]
            r2 = 0
            int r8 = 0 - r8
            r3 = -1
            if (r0 != 0) goto L17
            r4 = r7
            r7 = r6
            goto L29
        L17:
            r5 = r7
            r7 = r6
            r6 = r5
        L1a:
            int r3 = r3 + 1
            byte r4 = (byte) r6
            r1[r3] = r4
            if (r3 != r8) goto L27
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L27:
            r4 = r0[r7]
        L29:
            int r6 = r6 + r4
            int r7 = r7 + 1
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.statistics.g.$$g(int, byte, byte):java.lang.String");
    }

    static {
        init$2();
        $10 = 0;
        $11 = 1;
        init$1();
        init$0();
        x = 0;
        y = 1;
        u = 0;
        v = 1;
        b();
        a();
        ViewConfiguration.getDoubleTapTimeout();
        ViewConfiguration.getEdgeSlop();
        AudioTrack.getMaxVolume();
        new e((byte) 0);
        try {
            Object[] objArr = {e.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            if (objE == null) {
                objE = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getScrollBarSize() >> 8) + 704, 42 - (ViewConfiguration.getTapTimeout() >> 16), (char) ((ViewConfiguration.getKeyRepeatDelay() >> 16) + 4770), -1006623861, false, "b", new Class[]{Class.class});
            }
            g = (Log4KeysLogger) ((Method) objE).invoke(null, objArr);
            int i = y + 71;
            x = i % 128;
            if (i % 2 != 0) {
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

    private g(@NotNull Context context, @NotNull String str, @NotNull com.assaabloy.mobilekeys.api.internal.b.a aVar, @NotNull SharedPreferences sharedPreferences, @NotNull com.assaabloy.mobilekeys.api.internal.f.c cVar, @NotNull Executor executor, @NotNull com.assaabloy.mobilekeys.api.internal.c.d dVar) throws Throwable {
        Intrinsics.checkNotNullParameter(context, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(aVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(sharedPreferences, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(cVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(executor, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(dVar, ResidentOffersDataFactory.EMPTY_STRING);
        this.b = context;
        this.d = str;
        this.e = aVar;
        this.c = sharedPreferences;
        this.a = cVar;
        this.h = executor;
        this.f = dVar;
        Object[] objArr = new Object[1];
        w(240164376 - (KeyEvent.getMaxKeyCode() >> 16), "\u0000\u0000\u0000\u0000", "㙣箾놇☣탍疮锰\udcde茝蜠潘\ue035썱扢䆓黟똫庬ꄦ", (char) (62625 - KeyEvent.getDeadChar(0, 0)), "ᡥ傞ꄎ擴", objArr);
        Set<String> stringSet = sharedPreferences.getStringSet(((String) objArr[0]).intern(), e());
        Intrinsics.checkNotNull(stringSet);
        this.i = new ValidEventFilter(stringSet);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void A(int r6, short r7, int r8, java.lang.Object[] r9) {
        /*
            int r7 = r7 * 3
            int r7 = 3 - r7
            int r6 = 105 - r6
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.statistics.g.$$a
            int r8 = r8 * 2
            int r1 = r8 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L16
            r6 = r8
            r3 = r0
            r4 = r2
            r0 = r7
            goto L2f
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r6
            r1[r3] = r4
            if (r3 != r8) goto L24
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L24:
            int r7 = r7 + 1
            int r3 = r3 + 1
            r4 = r0[r7]
            r5 = r0
            r0 = r7
            r7 = r4
            r4 = r3
            r3 = r5
        L2f:
            int r6 = r6 + r7
            r7 = r0
            r0 = r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.statistics.g.A(int, short, int, java.lang.Object[]):void");
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0020  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0020 -> B:11:0x0022). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0020
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void B(short r6, short r7, int r8, java.lang.Object[] r9) {
        /*
            int r8 = 114 - r8
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.statistics.g.$$d
            int r7 = 44 - r7
            int r6 = 101 - r6
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L10
            r3 = r7
            r5 = r2
            goto L22
        L10:
            r3 = r2
        L11:
            byte r4 = (byte) r6
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r7) goto L20
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L20:
            r3 = r0[r8]
        L22:
            int r8 = r8 + 1
            int r3 = -r3
            int r6 = r6 + r3
            int r6 = r6 + (-3)
            r3 = r5
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.statistics.g.B(short, short, int, java.lang.Object[]):void");
    }

    private static void C(int[] iArr, int i, String str, String str2, Object[] objArr) throws Throwable {
        int i2;
        String str3 = str2;
        Object bytes = str3;
        if (str3 != null) {
            bytes = str3.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        char[] charArray = str != null ? str.toCharArray() : str;
        com.e.b.i iVar = new com.e.b.i();
        char[] cArr = r;
        Class cls = Integer.TYPE;
        if (cArr != null) {
            int length = cArr.length;
            char[] cArr2 = new char[length];
            for (int i3 = 0; i3 < length; i3++) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr[i3])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1324525669);
                    if (objE == null) {
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(KeyEvent.getDeadChar(0, 0) + 282, Gravity.getAbsoluteGravity(0, 0) + 46, (char) (AndroidCharacter.getMirror('0') - '0'), 392785538, false, "i", new Class[]{cls});
                    }
                    cArr2[i3] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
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
        Object[] objArr3 = {Integer.valueOf(p)};
        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1931699853);
        if (objE2 == null) {
            byte b2 = (byte) 0;
            byte b3 = b2;
            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1677 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING), 20 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0), (char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 8383), 716742762, false, $$g(b2, b3, b3), new Class[]{cls});
        }
        int iIntValue = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
        int i4 = 41137;
        if (s) {
            int length2 = bArr.length;
            iVar.d = length2;
            char[] cArr3 = new char[length2];
            iVar.a = 0;
            while (true) {
                int i5 = iVar.a;
                int i10 = iVar.d;
                if (i5 >= i10) {
                    objArr[0] = new String(cArr3);
                    return;
                }
                cArr3[i5] = (char) (cArr[bArr[(i10 - 1) - i5] + i] - iIntValue);
                Object[] objArr4 = {iVar, iVar};
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                if (objE3 == null) {
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(235 - ((byte) KeyEvent.getModifierMetaStateMask()), View.MeasureSpec.makeMeasureSpec(0, 0) + 46, (char) (41137 - View.getDefaultSize(0, 0)), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
            }
        } else if (q) {
            int length3 = charArray.length;
            iVar.d = length3;
            char[] cArr4 = new char[length3];
            iVar.a = 0;
            while (true) {
                int i11 = iVar.a;
                int i12 = iVar.d;
                if (i11 >= i12) {
                    objArr[0] = new String(cArr4);
                    return;
                }
                cArr4[i11] = (char) (cArr[charArray[(i12 - 1) - i11] - i] - iIntValue);
                Object[] objArr5 = {iVar, iVar};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                if (objE4 == null) {
                    i2 = i4;
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(235 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0), (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 45, (char) (i2 - View.resolveSizeAndState(0, 0, 0)), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                } else {
                    i2 = i4;
                }
                ((Method) objE4).invoke(null, objArr5);
                i4 = i2;
            }
        } else {
            int length4 = iArr.length;
            iVar.d = length4;
            char[] cArr5 = new char[length4];
            iVar.a = 0;
            while (true) {
                int i13 = iVar.a;
                int i14 = iVar.d;
                if (i13 >= i14) {
                    objArr[0] = new String(cArr5);
                    return;
                } else {
                    cArr5[i13] = (char) (cArr[iArr[(i14 - 1) - i13] - i] - iIntValue);
                    iVar.a = i13 + 1;
                }
            }
        }
    }

    public static final /* synthetic */ void a(g gVar, ValidEventFilter validEventFilter) {
        int i = v;
        int i2 = i + 109;
        u = i2 % 128;
        int i3 = i2 % 2;
        gVar.i = validEventFilter;
        if (i3 != 0) {
            throw null;
        }
        u = (i + 99) % 128;
    }

    public static final /* synthetic */ ValidEventFilter b(g gVar) {
        int i = (v + 95) % 128;
        u = i;
        ValidEventFilter validEventFilter = gVar.i;
        int i2 = i + 63;
        v = i2 % 128;
        if (i2 % 2 != 0) {
            return validEventFilter;
        }
        throw null;
    }

    public static final /* synthetic */ Log4KeysLogger d() {
        int i = v;
        Log4KeysLogger log4KeysLogger = g;
        u = (i + 27) % 128;
        return log4KeysLogger;
    }

    public static /* synthetic */ Object e(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i10) throws Throwable {
        Region regionS;
        int i11 = (~((~i5) | i10)) | (~(i10 | i2));
        int i12 = (~i10) | (~i2);
        int i13 = i11 | (~(i12 | i5));
        int i14 = (~i12) | i5;
        int i15 = ~(i2 | i5);
        int i16 = i5 + i10 + i + ((-417414852) * i4) + (1247522396 * i3);
        int i17 = i16 * i16;
        int i18 = (i5 * (-1219797419)) + 1526988800 + ((-1219797419) * i10) + (825712212 * i13) + ((-1651424424) * i14) + ((-825712212) * i15) + ((-2045509632) * i) + ((-2135949312) * i4) + ((-953155584) * i3) + ((-430374912) * i17);
        int i19 = ((i5 * 184508743) - 476012450) + (i10 * 184508743) + (i13 * (-996)) + (i14 * 1992) + (i15 * 996) + (i * 184509739) + (i4 * (-953474796)) + (i3 * (-288057996)) + (i17 * (-839712768));
        if (i18 + (i19 * i19 * 1709113344) != 1) {
            return d(objArr);
        }
        g gVar = (g) objArr[0];
        v = (u + 31) % 128;
        if (!gVar.f.d() || (regionS = gVar.e.s()) == null || regionS == Region.CN) {
            return null;
        }
        String strB = com.assaabloy.mobilekeys.api.internal.r.b();
        Intrinsics.checkNotNullExpressionValue(strB, ResidentOffersDataFactory.EMPTY_STRING);
        String strC = e.c(strB, gVar.d);
        if (strC == null) {
            u = (v + 39) % 128;
            return null;
        }
        gVar.d(strC);
        return null;
    }

    static void init$0() {
        $$a = new byte[]{24, -39, -118, 27};
        $$b = 179;
    }

    static void init$1() {
        $$d = new byte[]{59, 78, 0, -43, -15, -1, 60, -54, -21, -3, 15, -3, -4, -13, -6, -13, 72, -66, -5, 10, -10, -6, 4, -9, 3, -23, 3, 66, -54, -18, 4, 56, -62, -8, -9, 12, -16, 1, 10, -14, 59, -70, 64, -66, 70, -69, -15, -1, 60, -54, -21, -3, 15, -3, -4, -13, -6, -13, 72, -66, -5, 10, -10, -6, 4, -9, 3, -23, 3, 66, -54, -18, 4, 56, -55, -13, 4, 52, -55, 49, -54, 48, -57, 51, -54, 48, -58, 62, -68, -15, -1, 60, -54, -21, -3, 15, -3, -4, -13, -6, -13, 72, -72, 11, -13, -7, 66, -56, 50, -55, 49, -65, 69, -20};
        $$e = 99;
    }

    static void init$2() {
        $$c = new byte[]{69, 70, -33, -102};
        $$f = 88;
    }

    private static void w(int i, String str, String str2, char c, String str3, Object[] objArr) throws Throwable {
        char[] charArray;
        char[] charArray2;
        char[] charArray3 = str3 != null ? str3.toCharArray() : str3;
        if (str2 != null) {
            charArray = str2.toCharArray();
            $11 = ($10 + 33) % 128;
        } else {
            charArray = str2;
        }
        char[] cArr = charArray;
        int i2 = 2;
        if (str != null) {
            int i3 = $10 + 19;
            $11 = i3 % 128;
            if (i3 % 2 == 0) {
                str.toCharArray();
                throw null;
            }
            charArray2 = str.toCharArray();
        } else {
            charArray2 = str;
        }
        char[] cArr2 = charArray2;
        com.e.b.h hVar = new com.e.b.h();
        int length = charArray3.length;
        char[] cArr3 = new char[length];
        int length2 = cArr2.length;
        char[] cArr4 = new char[length2];
        int i4 = 0;
        System.arraycopy(charArray3, 0, cArr3, 0, length);
        System.arraycopy(cArr2, 0, cArr4, 0, length2);
        cArr3[0] = (char) (cArr3[0] ^ c);
        cArr4[2] = (char) (cArr4[2] + ((char) i));
        int length3 = cArr.length;
        char[] cArr5 = new char[length3];
        hVar.d = 0;
        $10 = ($11 + 113) % 128;
        while (hVar.d < length3) {
            $11 = ($10 + 75) % 128;
            try {
                Object[] objArr2 = {hVar};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(362015621);
                if (objE == null) {
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(840 - (ViewConfiguration.getDoubleTapTimeout() >> 16), 15 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING), (char) (59309 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))), -1275604324, false, "s", new Class[]{Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                Object[] objArr3 = {hVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-700690952);
                if (objE2 == null) {
                    byte b2 = (byte) i4;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1199 - View.resolveSizeAndState(i4, i4, i4), View.getDefaultSize(i4, i4) + 18, (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16), 1884845281, false, $$g(b2, (byte) (b2 | 10), b2), new Class[]{Object.class});
                }
                int iIntValue2 = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                int i5 = cArr3[hVar.d % 4] * 32718;
                Object[] objArr4 = new Object[3];
                objArr4[i2] = Integer.valueOf(cArr4[iIntValue]);
                objArr4[1] = Integer.valueOf(i5);
                objArr4[i4] = hVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(2118440965);
                Class cls = Integer.TYPE;
                if (objE3 == null) {
                    byte b3 = (byte) i4;
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(2138 - View.getDefaultSize(i4, i4), 20 - (TypedValue.complexToFraction(i4, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(i4, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) View.combineMeasuredStates(i4, i4), -668933860, false, $$g(b3, (byte) (b3 | 9), b3), new Class[]{Object.class, cls, cls});
                }
                ((Method) objE3).invoke(null, objArr4);
                int i10 = cArr3[iIntValue2] * 32718;
                int i11 = i2;
                Object[] objArr5 = new Object[i11];
                objArr5[1] = Integer.valueOf(cArr4[iIntValue]);
                objArr5[i4] = Integer.valueOf(i10);
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-378725242);
                if (objE4 == null) {
                    byte b4 = (byte) i4;
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(2040 - Color.red(i4), (ViewConfiguration.getTapTimeout() >> 16) + 20, (char) (ViewConfiguration.getLongPressTimeout() >> 16), 1325999519, false, $$g(b4, (byte) (b4 | 18), b4), new Class[]{cls, cls});
                }
                cArr4[iIntValue2] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                char c2 = hVar.e;
                cArr3[iIntValue2] = c2;
                int i12 = hVar.d;
                cArr5[i12] = (char) (((((long) (c2 ^ cArr[i12])) ^ (j ^ (-5063132714524906105L))) ^ ((long) ((int) (((long) o) ^ (-5063132714524906105L))))) ^ ((long) ((char) (((long) k) ^ (-5063132714524906105L)))));
                hVar.d = i12 + 1;
                i2 = i11;
                i4 = 0;
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        }
        objArr[0] = new String(cArr5);
    }

    private static void z(String str, int i, Object[] objArr) throws Throwable {
        char[] charArray;
        int i2;
        if (str != null) {
            $11 = ($10 + 103) % 128;
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        com.e.b.k kVar = new com.e.b.k();
        char[] cArr2 = new char[cArr.length];
        int i3 = 0;
        kVar.c = 0;
        int i4 = 2;
        char[] cArr3 = new char[2];
        while (true) {
            int i5 = kVar.c;
            if (i5 >= cArr.length) {
                objArr[0] = new String(cArr2, 0, i);
                return;
            }
            int i10 = $10 + 77;
            $11 = i10 % 128;
            char c = 1;
            if (i10 % i4 == 0) {
                cArr3[1] = cArr[i5];
                cArr3[i3] = cArr[i5];
                i2 = 1;
            } else {
                cArr3[i3] = cArr[i5];
                cArr3[1] = cArr[i5 + 1];
                i2 = i3;
            }
            int i11 = 58224;
            while (i2 < 16) {
                char c2 = cArr3[c];
                char c3 = cArr3[i3];
                char c4 = c;
                int i12 = (c3 + i11) ^ ((c3 << 4) + ((char) (((long) m) ^ (-6802317001536085062L))));
                int i13 = c3 >>> 5;
                try {
                    Object[] objArr2 = new Object[4];
                    objArr2[3] = Integer.valueOf(t);
                    objArr2[i4] = Integer.valueOf(i13);
                    objArr2[c4] = Integer.valueOf(i12);
                    objArr2[i3] = Integer.valueOf(c2);
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                    Class cls = Integer.TYPE;
                    if (objE == null) {
                        byte b2 = (byte) i3;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 2001, 20 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), (char) (36921 - (KeyEvent.getMaxKeyCode() >> 16)), -1173732311, false, $$g(b2, (byte) (b2 | 11), b2), new Class[]{cls, cls, cls, cls});
                    }
                    char cCharValue = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    cArr3[c4] = cCharValue;
                    char c5 = cArr3[i3];
                    int i14 = (cCharValue + i11) ^ ((cCharValue << 4) + ((char) (((long) l) ^ (-6802317001536085062L))));
                    int i15 = cCharValue >>> 5;
                    Object[] objArr3 = new Object[4];
                    objArr3[3] = Integer.valueOf(n);
                    objArr3[i4] = Integer.valueOf(i15);
                    objArr3[c4] = Integer.valueOf(i14);
                    objArr3[i3] = Integer.valueOf(c5);
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                    if (objE2 == null) {
                        int i16 = i3;
                        byte b3 = (byte) i16;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, i16) + 2001, 19 - (KeyEvent.getMaxKeyCode() >> 16), (char) (36921 - Color.green(i16)), -1173732311, false, $$g(b3, (byte) (b3 | 11), b3), new Class[]{cls, cls, cls, cls});
                    }
                    cArr3[0] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                    i11 -= 40503;
                    i2++;
                    c = c4;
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
            char c10 = c;
            int i18 = kVar.c;
            cArr2[i18] = cArr3[0];
            cArr2[i18 + 1] = cArr3[c10];
            Object[] objArr4 = new Object[i17];
            objArr4[c10] = kVar;
            objArr4[0] = kVar;
            Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-295223994);
            if (objE3 == null) {
                objE3 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 873, View.resolveSizeAndState(0, 0, 0) + 16, (char) (TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 52121), 1208157279, false, "t", new Class[]{Object.class, Object.class});
            }
            ((Method) objE3).invoke(null, objArr4);
            $11 = ($10 + 113) % 128;
            i4 = i17;
            i3 = 0;
        }
    }

    @Override // com.assaabloy.mobilekeys.api.internal.statistics.aa
    @Nullable
    public final z c(@NotNull z zVar) {
        v = (u + 55) % 128;
        Intrinsics.checkNotNullParameter(zVar, ResidentOffersDataFactory.EMPTY_STRING);
        String strA = zVar.i().a();
        if (!strA.equals(z.b.w.a())) {
            int i = u + 23;
            v = i % 128;
            if (i % 2 == 0) {
                strA.equals(z.b.v.a());
                throw null;
            }
            if (!strA.equals(z.b.v.a())) {
                if (this.i.getEvents().contains(strA)) {
                    return zVar;
                }
                return null;
            }
        }
        int i2 = u + 57;
        v = i2 % 128;
        if (i2 % 2 != 0) {
            return zVar;
        }
        throw null;
    }

    static void a() {
        j = -5063132714524906105L;
        o = 739601799;
        k = (char) 36229;
        l = (char) 15284;
        n = (char) 21079;
        m = (char) 50723;
        t = (char) 41914;
    }

    @NotNull
    private List<z> b(@NotNull Iterable<? extends z> iterable) {
        int i = u + 35;
        v = i % 128;
        if (i % 2 != 0) {
            return aa.a.c(this, iterable);
        }
        aa.a.c(this, iterable);
        throw null;
    }

    private static /* synthetic */ Object d(Object[] objArr) {
        g gVar = (g) objArr[0];
        Iterable<? extends z> iterable = (Iterable) objArr[1];
        int i = u + 101;
        v = i % 128;
        int i2 = i % 2;
        List<z> listB = gVar.b(iterable);
        if (i2 != 0) {
            return listB;
        }
        throw null;
    }

    private final void b(AsyncTask<Unit, Unit, ?> asyncTask) {
        int i = u + 123;
        v = i % 128;
        if (i % 2 == 0) {
            Executor executor = this.h;
            Unit[] unitArr = new Unit[0];
            if (asyncTask == null) {
                asyncTask.executeOnExecutor(executor, unitArr);
                return;
            } else {
                AsyncTaskInstrumentation.executeOnExecutor(asyncTask, executor, unitArr);
                return;
            }
        }
        Executor executor2 = this.h;
        Unit[] unitArr2 = new Unit[0];
        if (asyncTask == null) {
            asyncTask.executeOnExecutor(executor2, unitArr2);
        } else {
            AsyncTaskInstrumentation.executeOnExecutor(asyncTask, executor2, unitArr2);
        }
    }

    private final void d(String str) throws com.assaabloy.mobilekeys.api.internal.f.f {
        a aVar = a.b;
        Function0<com.assaabloy.mobilekeys.api.internal.f.a> function0E = this.a.e(str, com.assaabloy.mobilekeys.api.internal.f.c.e.e);
        b bVar = new b();
        Intrinsics.checkNotNullParameter(function0E, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(aVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(bVar, ResidentOffersDataFactory.EMPTY_STRING);
        b(new com.assaabloy.mobilekeys.common.c.d.a.d(function0E, bVar, aVar));
        v = (u + 41) % 128;
    }

    static void b() {
        r = new char[]{10241, 10252, 10246, 10352, 10355, 10249, 10444, 10247, 10358, 10245, 10279, 10362};
        p = 359803106;
        q = true;
        s = true;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private /* synthetic */ g(Context context, String str, com.assaabloy.mobilekeys.api.internal.b.a aVar, SharedPreferences sharedPreferences, com.assaabloy.mobilekeys.api.internal.f.c cVar, Executor executor, com.assaabloy.mobilekeys.api.internal.c.d dVar, int i) {
        Executor executor2;
        if ((i & 32) != 0) {
            Executor executor3 = AsyncTask.THREAD_POOL_EXECUTOR;
            Intrinsics.checkNotNullExpressionValue(executor3, ResidentOffersDataFactory.EMPTY_STRING);
            executor2 = executor3;
        } else {
            executor2 = executor;
        }
        this(context, str, aVar, sharedPreferences, cVar, executor2, dVar);
    }

    public static final /* synthetic */ SharedPreferences e(g gVar) {
        int i = (u + 81) % 128;
        v = i;
        SharedPreferences sharedPreferences = gVar.c;
        int i2 = i + 121;
        u = i2 % 128;
        if (i2 % 2 == 0) {
            return sharedPreferences;
        }
        throw null;
    }

    private static Set<String> e() {
        HashSet hashSet = new HashSet();
        for (z.b bVar : z.b.values()) {
            u = (v + 115) % 128;
            hashSet.add(bVar.a());
        }
        u = (v + 89) % 128;
        return hashSet;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.statistics.k
    public final void c() throws Throwable {
        int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
        int startUptimeMillis = (int) Process.getStartUptimeMillis();
        int priority = Thread.currentThread().getPriority();
        e(startUptimeMillis, iMaxMemory, Thread.activeCount(), priority, -749244893, new Object[]{this}, 749244894);
    }

    public g(@NotNull Context context, @NotNull String str, @NotNull com.assaabloy.mobilekeys.api.internal.b.a aVar, @NotNull com.assaabloy.mobilekeys.api.internal.c.d dVar) throws Throwable {
        Context applicationContext;
        Object[] objArr;
        Object[] objArr2;
        Context applicationContext2;
        Object[] objArr3;
        int i;
        Object[] objArr4;
        char c;
        char c2;
        char c3;
        char c4;
        Object[] objArr5 = new Object[1];
        z("\uf5ce늝菾\uf33c婰㨆됔攛誆抌͖ኄ\uef6a\uf8ad뗮锘ゞᬒ䅀䐲꙰柎", 22 - (KeyEvent.getMaxKeyCode() >> 16), objArr5);
        String strIntern = ((String) objArr5[0]).intern();
        Object[] objArr6 = new Object[1];
        z("倸檂ϩ\uecef絍ᷝ迗齃\u0ef9佲쏨䣄棁쫉뿧霤", 15 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), objArr6);
        String strIntern2 = ((String) objArr6[0]).intern();
        Intrinsics.checkNotNullParameter(context, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(aVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(dVar, ResidentOffersDataFactory.EMPTY_STRING);
        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
        if (objE == null) {
            int longPressTimeout = (ViewConfiguration.getLongPressTimeout() >> 16) + 1105;
            int iResolveSize = View.resolveSize(0, 0) + 18;
            char maximumFlingVelocity = (char) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 3186);
            byte b2 = (byte) 0;
            Object[] objArr7 = new Object[1];
            A((byte) 7, b2, b2, objArr7);
            objE = com.assaabloy.mobilekeys.api.internal.e.a(longPressTimeout, iResolveSize, maximumFlingVelocity, -334464736, false, (String) objArr7[0], null);
        }
        long j2 = ((Field) objE).getLong(null);
        if (j2 != -1 && j2 + 1898 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
            if (objE2 == null) {
                int longPressTimeout2 = (ViewConfiguration.getLongPressTimeout() >> 16) + 1105;
                int i2 = (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 18;
                char c5 = (char) (3186 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)));
                byte length = (byte) $$a.length;
                byte b3 = (byte) (length - 4);
                c3 = 0;
                c4 = 3;
                Object[] objArr8 = new Object[1];
                A(length, b3, b3, objArr8);
                objE2 = com.assaabloy.mobilekeys.api.internal.e.a(longPressTimeout2, i2, c5, -319111259, false, (String) objArr8[0], null);
            } else {
                c3 = 0;
                c4 = 3;
            }
            Object[] objArr9 = (Object[]) ((Field) objE2).get(null);
            objArr = new Object[4];
            int[] iArr = new int[1];
            objArr[c3] = iArr;
            int[] iArr2 = new int[1];
            objArr[1] = iArr2;
            objArr[c4] = new int[1];
            int i3 = ((int[]) objArr9[c3])[c3];
            int i4 = ((int[]) objArr9[1])[c3];
            String str2 = (String) objArr9[2];
            iArr[c3] = i3;
            iArr2[c3] = i4;
            objArr[2] = str2;
            int priority = Thread.currentThread().getPriority();
            int i5 = (((~(priority | 72007112)) * 420) - 1510933432) + (((~((~priority) | 72007112)) | 67111112) * 420) + 2139856746;
            int i10 = (i5 << 13) ^ i5;
            int i11 = i10 ^ (i10 >>> 17);
            ((int[]) objArr[c4])[c3] = i11 ^ (i11 << 5);
        } else {
            if (context != null) {
                applicationContext = ((context instanceof ContextWrapper) && ((ContextWrapper) context).getBaseContext() == null) ? null : context.getApplicationContext();
            } else {
                applicationContext = context;
            }
            try {
                Object[] objArr10 = {applicationContext, Integer.valueOf(str != null ? str.length() : 0), 2139856746};
                byte b4 = (byte) ($$e & 14);
                byte[] bArr = $$d;
                Object[] objArr11 = new Object[1];
                B(b4, bArr[37], (byte) 110, objArr11);
                Class<?> cls = Class.forName((String) objArr11[0]);
                Object[] objArr12 = new Object[1];
                B(bArr[2], (byte) (-bArr[3]), (byte) (-bArr[88]), objArr12);
                String str3 = (String) objArr12[0];
                Object[] objArr13 = new Object[1];
                C(null, (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + SignalFilter.MAX_RSSI, null, "\u0089\u008c\u008a\u0089\u0082\u0085\u008b\u0087\u0089\u0082\u008a\u0089\u0082\u0085\u0088\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081", objArr13);
                Class<?> cls2 = Class.forName((String) objArr13[0]);
                Class cls3 = Integer.TYPE;
                objArr = (Object[]) cls.getMethod(str3, cls2, cls3, cls3).invoke(null, objArr10);
                if (applicationContext != null) {
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                    if (objE3 == null) {
                        int i12 = (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 1104;
                        int i13 = (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 18;
                        char cIndexOf = (char) (TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 3186);
                        byte length2 = (byte) $$a.length;
                        byte b5 = (byte) (length2 - 4);
                        Object[] objArr14 = new Object[1];
                        A(length2, b5, b5, objArr14);
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(i12, i13, cIndexOf, -319111259, false, (String) objArr14[0], null);
                    }
                    ((Field) objE3).set(null, objArr);
                    try {
                        Long lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                        if (objE4 == null) {
                            int i14 = 1105 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                            int i15 = (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 17;
                            char trimmedLength = (char) (TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 3186);
                            byte b10 = (byte) 0;
                            Object[] objArr15 = new Object[1];
                            A((byte) 7, b10, b10, objArr15);
                            objE4 = com.assaabloy.mobilekeys.api.internal.e.a(i14, i15, trimmedLength, -334464736, false, (String) objArr15[0], null);
                        }
                        ((Field) objE4).set(null, lValueOf);
                    } catch (Exception unused) {
                        throw new RuntimeException();
                    }
                }
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        }
        int i16 = ((int[]) objArr[1])[0];
        int i17 = ((int[]) objArr[0])[0];
        if (i17 == i16) {
            Object[] objArr16 = {new int[]{i}, new int[]{i}, str, new int[1]};
            int i18 = ((int[]) objArr[3])[0];
            int i19 = ((int[]) objArr[0])[0];
            int i20 = ((int[]) objArr[1])[0];
            String str4 = (String) objArr[2];
            int i21 = ~((int) Process.getElapsedCpuTime());
            int i22 = i18 + 16537950 + (((~((-61215868) | i21)) | (-666497578)) * (-983)) + (((~(i21 | (-666497578))) | 605676032) * 983);
            int i23 = (i22 << 13) ^ i22;
            int i24 = i23 ^ (i23 >>> 17);
            ((int[]) objArr16[3])[0] = i24 ^ (i24 << 5);
            Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
            if (objE5 == null) {
                int deadChar = 1105 - KeyEvent.getDeadChar(0, 0);
                int i25 = 19 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1));
                char c10 = (char) ((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 3186);
                byte b11 = (byte) 0;
                Object[] objArr17 = new Object[1];
                A((byte) 6, b11, b11, objArr17);
                objE5 = com.assaabloy.mobilekeys.api.internal.e.a(deadChar, i25, c10, -320442717, false, (String) objArr17[0], null);
            }
            long j3 = ((Field) objE5).getLong(null);
            if (j3 != -1 && j3 + 1997 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                Object objE6 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                if (objE6 == null) {
                    int scrollDefaultDelay = (ViewConfiguration.getScrollDefaultDelay() >> 16) + 1105;
                    int deadChar2 = KeyEvent.getDeadChar(0, 0) + 18;
                    char c11 = (char) (3186 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)));
                    byte b12 = (byte) 0;
                    byte b13 = b12;
                    Object[] objArr18 = new Object[1];
                    A(b12, b13, b13, objArr18);
                    objE6 = com.assaabloy.mobilekeys.api.internal.e.a(scrollDefaultDelay, deadChar2, c11, -323822119, false, (String) objArr18[0], null);
                }
                Object[] objArr19 = (Object[]) ((Field) objE6).get(null);
                objArr2 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                int i26 = ((int[]) objArr19[0])[0];
                int i27 = ((int[]) objArr19[1])[0];
                String str5 = (String) objArr19[2];
                int i28 = ~((int) Process.getStartUptimeMillis());
                int i29 = 781308700 + (((-55101601) | i28) * 494) + (((~(i28 | (-199805181))) | 1017120605) * 494) + 215691917;
                int i30 = (i29 << 13) ^ i29;
                int i31 = i30 ^ (i30 >>> 17);
                ((int[]) objArr2[3])[0] = i31 ^ (i31 << 5);
            } else {
                Object[] objArr20 = {Integer.valueOf(str != null ? str.length() : 0), 215691917};
                byte b14 = (byte) ($$e & 14);
                byte[] bArr2 = $$d;
                Object[] objArr21 = new Object[1];
                B(b14, bArr2[2], (byte) (-bArr2[88]), objArr21);
                Class<?> cls4 = Class.forName((String) objArr21[0]);
                Object[] objArr22 = new Object[1];
                B(bArr2[22], (byte) (-bArr2[3]), (byte) 25, objArr22);
                String str6 = (String) objArr22[0];
                Class cls5 = Integer.TYPE;
                objArr2 = (Object[]) cls4.getMethod(str6, cls5, cls5).invoke(null, objArr20);
                Object objE7 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                if (objE7 == null) {
                    int i32 = 1105 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                    int i33 = (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 17;
                    char modifierMetaStateMask = (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 3187);
                    byte b15 = (byte) 0;
                    byte b16 = b15;
                    Object[] objArr23 = new Object[1];
                    A(b15, b16, b16, objArr23);
                    objE7 = com.assaabloy.mobilekeys.api.internal.e.a(i32, i33, modifierMetaStateMask, -323822119, false, (String) objArr23[0], null);
                }
                ((Field) objE7).set(null, objArr2);
                try {
                    Long lValueOf2 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    Object objE8 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                    if (objE8 == null) {
                        int i34 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1105;
                        int iIndexOf = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 19;
                        char packedPositionType = (char) (ExpandableListView.getPackedPositionType(0L) + 3186);
                        byte b17 = (byte) 0;
                        Object[] objArr24 = new Object[1];
                        A((byte) 6, b17, b17, objArr24);
                        objE8 = com.assaabloy.mobilekeys.api.internal.e.a(i34, iIndexOf, packedPositionType, -320442717, false, (String) objArr24[0], null);
                    }
                    ((Field) objE8).set(null, lValueOf2);
                } catch (Exception unused2) {
                    throw new RuntimeException();
                }
            }
            if (((int[]) objArr2[0])[0] == ((int[]) objArr2[1])[0]) {
                Object[] objArr25 = {new int[]{i}, new int[]{i}, str, new int[1]};
                int i35 = ((int[]) objArr2[3])[0];
                int i36 = ((int[]) objArr2[0])[0];
                int i37 = ((int[]) objArr2[1])[0];
                String str7 = (String) objArr2[2];
                int iActiveCount = Thread.activeCount();
                int i38 = i35 + (-1225321568) + (((~((-339381994) | iActiveCount)) | 337643177) * 345) + (((~((-339381994) | (~iActiveCount))) | 50688274) * 345) + ((~(iActiveCount | (-337643178))) * 345);
                int i39 = (i38 << 13) ^ i38;
                int i40 = i39 ^ (i39 >>> 17);
                ((int[]) objArr25[3])[0] = i40 ^ (i40 << 5);
                SharedPreferences sharedPreferencesE = com.assaabloy.mobilekeys.api.internal.b.d.e(context);
                Object[] objArr26 = new Object[1];
                w(56383 - AndroidCharacter.getMirror('0'), "\u0000\u0000\u0000\u0000", "辝矿枪Ƣ랤", (char) ((ViewConfiguration.getFadingEdgeLength() >> 16) + 13413), "ཱ\uf0dc敊唴", objArr26);
                String strIntern3 = ((String) objArr26[0]).intern();
                Object[] objArr27 = new Object[1];
                z("ᯣ⒘嘮蟠\ue2bfⷓ躪ﳬ僮ꑥ圖焄ӂ닫⅂褖뗦墯\u17de艗⭾嗳\udbc6琂\ud95f颼씺栲", 28 - View.combineMeasuredStates(0, 0), objArr27);
                String strConcat = strIntern3.concat(((String) objArr27[0]).intern());
                int i41 = ((int[]) objArr16[3])[0];
                int i42 = i41 * i41;
                int i43 = -(344056488 * i41);
                int i44 = (i42 ^ i43) + ((i42 & i43) << 1);
                int i45 = -(i41 * 1734341998);
                int i46 = (i44 & i45) + (i45 | i44);
                int i47 = ((i46 | (-1404811143)) << 1) - ((-1404811143) ^ i46);
                int i48 = i47 >> 15;
                int i49 = ((i48 & (-262143)) + (i48 | (-262143))) / 131072;
                int i50 = (i47 - (~(((i49 | 1) << 1) - (i49 ^ 1)))) - 1;
                int i51 = i47 >> 27;
                int i52 = (((i51 | (-63)) << 1) - (i51 ^ (-63))) / 32;
                int i53 = (-(i50 ^ (((i52 | 1) << 1) - (i52 ^ 1)))) + 5;
                int i54 = i53 >> 16;
                int i55 = (((-131071) & i54) + (i54 | (-131071))) / 65536;
                int i56 = (i55 & 1) + (i55 | 1);
                Intrinsics.checkNotNullExpressionValue(sharedPreferencesE, strConcat.substring(31275 / ((i53 & (-((i56 & 1) + (i56 | 1)))) * 1251)));
                int i57 = ((int[]) objArr25[3])[0];
                int i58 = ((i57 * i57) - (~(-(1971598906 * i57)))) - 1;
                int i59 = -(i57 * (-146608030));
                int i60 = ((i58 | i59) << 1) - (i59 ^ i58);
                int i61 = (i60 & 722906052) + (722906052 | i60);
                int i62 = ((i61 >> 22) - 2047) / 1024;
                int i63 = ((i62 | 1) << 1) - (i62 ^ 1);
                int i64 = ((i61 | i63) << 1) - (i63 ^ i61);
                int i65 = i61 >> 15;
                int i66 = -(i64 ^ (((((i65 | (-262143)) << 1) - (i65 ^ (-262143))) / 131072) + 1));
                int i67 = (i66 & 6) + (i66 | 6);
                int i68 = i67 >> 25;
                int i69 = ((i68 ^ (-255)) + ((i68 & (-255)) << 1)) / 128;
                int i70 = (i69 & 1) + (i69 | 1);
                com.assaabloy.mobilekeys.api.internal.f.e eVar = new com.assaabloy.mobilekeys.api.internal.f.e(null, 0 / (((-((i70 & 1) + (i70 | 1))) & i67) * 1296), 0, 0, 31);
                Object objE9 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                if (objE9 == null) {
                    int threadPriority = ((Process.getThreadPriority(0) + 20) >> 6) + 1105;
                    int scrollBarSize = 18 - (ViewConfiguration.getScrollBarSize() >> 8);
                    char edgeSlop = (char) ((ViewConfiguration.getEdgeSlop() >> 16) + 3186);
                    byte b18 = (byte) 0;
                    Object[] objArr28 = new Object[1];
                    A((byte) 8, b18, b18, objArr28);
                    objE9 = com.assaabloy.mobilekeys.api.internal.e.a(threadPriority, scrollBarSize, edgeSlop, -335408735, false, (String) objArr28[0], null);
                }
                long j4 = ((Field) objE9).getLong(null);
                if (j4 != -1 && j4 + 2022 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                    Object objE10 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                    if (objE10 == null) {
                        int scrollBarFadeDuration = 1105 - (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                        int iLastIndexOf = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 19;
                        char gidForName = (char) (3185 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING));
                        byte b19 = (byte) 5;
                        byte b20 = (byte) (b19 - 5);
                        Object[] objArr29 = new Object[1];
                        A(b19, b20, b20, objArr29);
                        objE10 = com.assaabloy.mobilekeys.api.internal.e.a(scrollBarFadeDuration, iLastIndexOf, gidForName, -319531486, false, (String) objArr29[0], null);
                    }
                    Object[] objArr30 = (Object[]) ((Field) objE10).get(null);
                    objArr3 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                    int i71 = ((int[]) objArr30[0])[0];
                    int i72 = ((int[]) objArr30[1])[0];
                    String str8 = (String) objArr30[2];
                    int iMyTid = Process.myTid();
                    int i73 = 496352744 + ((593479258 | iMyTid) * 614);
                    int i74 = ~iMyTid;
                    int i75 = i73 + (((~((-622485566) | i74)) | 555368472 | (~(105227879 | i74))) * (-1228)) + (((~(i74 | 660596351)) | (~((-67117094) | i74))) * 614) + 874718048;
                    int i76 = (i75 << 13) ^ i75;
                    int i77 = i76 ^ (i76 >>> 17);
                    ((int[]) objArr3[3])[0] = i77 ^ (i77 << 5);
                    i = 1;
                } else {
                    if (context != null) {
                        applicationContext2 = ((context instanceof ContextWrapper) && ((ContextWrapper) context).getBaseContext() == null) ? null : context.getApplicationContext();
                    } else {
                        applicationContext2 = context;
                    }
                    Object[] objArr31 = {applicationContext2, Integer.valueOf(str != null ? str.length() : 0), 0, 874718048};
                    byte b21 = (byte) ($$e & 14);
                    byte[] bArr3 = $$d;
                    Object[] objArr32 = new Object[1];
                    B(b21, (byte) (-bArr3[29]), (byte) 25, objArr32);
                    Class<?> cls6 = Class.forName((String) objArr32[0]);
                    Object[] objArr33 = new Object[1];
                    B(bArr3[37], (byte) (-bArr3[3]), bArr3[2], objArr33);
                    String str9 = (String) objArr33[0];
                    Object[] objArr34 = new Object[1];
                    C(null, TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 128, null, "\u0089\u008c\u008a\u0089\u0082\u0085\u008b\u0087\u0089\u0082\u008a\u0089\u0082\u0085\u0088\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081", objArr34);
                    Class<?> cls7 = Class.forName((String) objArr34[0]);
                    Class cls8 = Integer.TYPE;
                    objArr3 = (Object[]) cls6.getMethod(str9, cls7, cls8, cls8, cls8).invoke(null, objArr31);
                    if (applicationContext2 != null) {
                        Object objE11 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                        if (objE11 == null) {
                            int windowTouchSlop = (ViewConfiguration.getWindowTouchSlop() >> 8) + 1105;
                            int iAxisFromString = MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 19;
                            char packedPositionType2 = (char) (3186 - ExpandableListView.getPackedPositionType(0L));
                            byte b22 = (byte) 5;
                            byte b23 = (byte) (b22 - 5);
                            Object[] objArr35 = new Object[1];
                            A(b22, b23, b23, objArr35);
                            objE11 = com.assaabloy.mobilekeys.api.internal.e.a(windowTouchSlop, iAxisFromString, packedPositionType2, -319531486, false, (String) objArr35[0], null);
                        }
                        ((Field) objE11).set(null, objArr3);
                        try {
                            Long lValueOf3 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                            Object objE12 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                            if (objE12 == null) {
                                int iAlpha = 1105 - Color.alpha(0);
                                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0) + 18;
                                char c12 = (char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 3185);
                                byte b24 = (byte) 0;
                                Object[] objArr36 = new Object[1];
                                A((byte) 8, b24, b24, objArr36);
                                objE12 = com.assaabloy.mobilekeys.api.internal.e.a(iAlpha, iMakeMeasureSpec, c12, -335408735, false, (String) objArr36[0], null);
                            }
                            ((Field) objE12).set(null, lValueOf3);
                        } catch (Exception unused3) {
                            throw new RuntimeException();
                        }
                    }
                    i = 1;
                }
                int i78 = ((int[]) objArr3[i])[0];
                int i79 = ((int[]) objArr3[0])[0];
                if (i79 == i78) {
                    objArr4 = new Object[4];
                    int[] iArr3 = new int[i];
                    objArr4[0] = iArr3;
                    int[] iArr4 = new int[i];
                    objArr4[i] = iArr4;
                    objArr4[3] = new int[i];
                    int i80 = ((int[]) objArr3[3])[0];
                    int i81 = ((int[]) objArr3[0])[0];
                    int i82 = ((int[]) objArr3[i])[0];
                    String str10 = (String) objArr3[2];
                    iArr3[0] = i81;
                    iArr4[0] = i82;
                    objArr4[2] = str10;
                    int iMyUid = Process.myUid();
                    int i83 = ~iMyUid;
                    int i84 = ~(143077570 | i83);
                    int i85 = i80 + 1584613284 + ((576242976 | i84) * (-712)) + (((~(iMyUid | 719320546)) | (~(i83 | (-576242977)))) * (-712)) + (((-584635875) | i84) * 712);
                    int i86 = (i85 << 13) ^ i85;
                    int i87 = i86 ^ (i86 >>> 17);
                    ((int[]) objArr4[3])[0] = i87 ^ (i87 << 5);
                    c2 = 0;
                    c = 3;
                } else {
                    int[] iArr5 = new int[i79];
                    int i88 = i79 - 1;
                    iArr5[i88] = 1;
                    Toast.makeText((Context) null, iArr5[((i79 * i88) % 2) - 1], 1).show();
                    objArr4 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                    int i89 = ((int[]) objArr3[3])[0];
                    int i90 = ((int[]) objArr3[0])[0];
                    int i91 = ((int[]) objArr3[1])[0];
                    String str11 = (String) objArr3[2];
                    int iActiveCount2 = Thread.activeCount();
                    int i92 = i89 + 717071732 + (((~((~iActiveCount2) | (-5181721))) | (~(660601854 | iActiveCount2))) * (-302)) + ((~((-5181721) | iActiveCount2)) * (-604)) + (((~(iActiveCount2 | 655420134)) | 588308544) * 302);
                    int i93 = (i92 << 13) ^ i92;
                    int i94 = i93 ^ (i93 >>> 17);
                    c = 3;
                    c2 = 0;
                    ((int[]) objArr4[3])[0] = i94 ^ (i94 << 5);
                }
                int i95 = ((int[]) objArr4[c])[c2];
                int i96 = i95 * i95;
                int i97 = -(1151198998 * i95);
                int i98 = (i96 ^ i97) + ((i96 & i97) << 1);
                int i99 = -(i95 * (-1912172364));
                int i100 = ((i98 ^ i99) + ((i99 & i98) << 1)) - (-1186421465);
                int i101 = i100 >> 28;
                int i102 = ((i101 & (-31)) + (i101 | (-31))) / 16;
                int i103 = (i100 - (~(((i102 | 1) << 1) - (i102 ^ 1)))) - 1;
                int i104 = i100 >> 22;
                int i105 = ((i104 ^ (-2047)) + ((i104 & (-2047)) << 1)) / 1024;
                int i106 = -(i103 ^ ((i105 ^ 1) + ((i105 & 1) << 1)));
                int i107 = (i106 & 7) + (i106 | 7);
                int i108 = i107 >> 25;
                int i109 = ((i108 ^ (-255)) + ((i108 & (-255)) << 1)) / 128;
                int i110 = ((i109 | 1) << 1) - (i109 ^ 1);
                this(context, str, aVar, sharedPreferencesE, eVar, null, dVar, 273952 / (((-((i110 & 1) + (i110 | 1))) & i107) * 1223));
                return;
            }
            new ArrayList().add((String) objArr2[2]);
            throw null;
        }
        throw new RuntimeException(String.valueOf(i17));
    }

    @Override // com.assaabloy.mobilekeys.api.internal.statistics.k
    public final /* synthetic */ Iterable e(Iterable iterable) {
        Object[] objArr = {this, iterable};
        int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
        return (Iterable) e((int) Process.getStartElapsedRealtime(), iElapsedRealtime, new Random().nextInt(1733080436), (int) Process.getStartElapsedRealtime(), 212902813, objArr, -212902813);
    }

    @Instrumented
    static final class b extends Lambda implements Function1<com.assaabloy.mobilekeys.api.internal.f.a, Unit> {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final byte[] $$d = null;
        private static final int $$e = 0;
        private static final int $$f = 0;
        private static int $10;
        private static int $11;
        private static int a;
        private static char b;
        private static int c;
        private static long d;
        private static int f;
        private static byte[] g;
        private static int h;
        private static long i;
        private static short[] j;
        private static int k;
        private static int m;
        private static char n;
        private static int o;

        /* JADX WARN: Code duplicated, block: B:10:0x0026  */
        /* JADX WARN: Code duplicated, block: B:8:0x0020  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x0028). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$g(short r5, byte r6, int r7) {
            /*
                byte[] r0 = com.assaabloy.mobilekeys.api.internal.statistics.g.b.$$c
                int r5 = r5 * 3
                int r5 = r5 + 4
                int r7 = r7 + 98
                int r6 = r6 * 2
                int r6 = r6 + 1
                byte[] r1 = new byte[r6]
                r2 = 0
                if (r0 != 0) goto L15
                r7 = r5
                r4 = r6
                r3 = r2
                goto L28
            L15:
                r3 = r7
                r7 = r5
                r5 = r3
                r3 = r2
            L19:
                byte r4 = (byte) r5
                r1[r3] = r4
                int r3 = r3 + 1
                if (r3 != r6) goto L26
                java.lang.String r5 = new java.lang.String
                r5.<init>(r1, r2)
                return r5
            L26:
                r4 = r0[r7]
            L28:
                int r4 = -r4
                int r5 = r5 + r4
                int r7 = r7 + 1
                goto L19
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.statistics.g.b.$$g(short, byte, int):java.lang.String");
        }

        static {
            init$2();
            $10 = 0;
            $11 = 1;
            init$1();
            init$0();
            o = 0;
            m = 1;
            d();
            d = -3499008031168141890L;
            c = 739601799;
            b = (char) 28039;
            a = -2060054503;
            h = 1280141331;
            f = 1940117951;
            g = new byte[]{42, 94, -41, 9, 124, 42, SeosApduFactory.INS_AMR, -47, 88, 12, 13, -97, 46, -111, 104, 95, 88, 85, 36, 92, 37, 119, -125, SeosApduFactory.INS_SELECT_AID, -67, -125, 102, 127, -119, 115, 77, -125, 114, 79, 119, -99, 38, 126, 43, 36, 68, -48, 121, -40, 18, -33, -47, 23, 10, 1, -71, 38, 42, 126, 39, 126, 2, 75, 122, 32, -42, 17, 38, 124, 113, 41, -38, -38, 9, -79, 32, 127, 40, 39, 42, 126, 36, 68, 32, 50, -80, 43, 37, 41, 43, 41, 56, -80, 47, 33, 121, -18, -66, 33, 40, 33, 42, 43, 69, 43, -39, 56, 106, 117, 39, 44, 44, 44};
        }

        b() {
            super(1);
        }

        /* JADX WARN: Code duplicated, block: B:44:0x042c  */
        /* JADX WARN: Code duplicated, block: B:46:0x04b7  */
        /* JADX WARN: Code duplicated, block: B:49:0x04fa  */
        /* JADX WARN: Code duplicated, block: B:51:0x0581  */
        /* JADX WARN: Code duplicated, block: B:53:0x0592  */
        /* JADX WARN: Code duplicated, block: B:55:0x062a  */
        /* JADX WARN: Code duplicated, block: B:58:0x06ce A[Catch: all -> 0x08bb, TryCatch #1 {all -> 0x08bb, blocks: (B:56:0x06b4, B:58:0x06ce, B:59:0x0704, B:28:0x02b6, B:30:0x02d6, B:32:0x030d), top: B:88:0x02b6 }] */
        /* JADX WARN: Code duplicated, block: B:62:0x0716  */
        /* JADX WARN: Code duplicated, block: B:67:0x07d2  */
        /* JADX WARN: Code duplicated, block: B:71:0x0817  */
        /* JADX WARN: Code duplicated, block: B:73:0x086a  */
        /* JADX WARN: Code duplicated, block: B:77:0x087a  */
        private void d(@NotNull com.assaabloy.mobilekeys.api.internal.f.a aVar) throws Throwable {
            char c2;
            char c3;
            int i2;
            Class<?> cls;
            Object[] objArr;
            Object[] objArr2;
            Object objE;
            long j2;
            Object objE2;
            Object[] objArr3;
            Object objE3;
            Object objE4;
            Object obj;
            int i3;
            Object obj2;
            int i4;
            long j3;
            Class<?> cls2;
            Object[] objArr4;
            Object objE5;
            Intrinsics.checkNotNullParameter(aVar, ResidentOffersDataFactory.EMPTY_STRING);
            int i5 = aVar.b;
            if (i5 == 200 || i5 == 201 || i5 == 202 || i5 == 204) {
                g gVar = g.this;
                Object objFromJson = GsonInstrumentation.fromJson(new Gson(), aVar.a, ValidEventFilter.class);
                Intrinsics.checkNotNullExpressionValue(objFromJson, ResidentOffersDataFactory.EMPTY_STRING);
                g.a(gVar, (ValidEventFilter) objFromJson);
                SharedPreferences.Editor editorEdit = g.e(g.this).edit();
                Object[] objArr5 = new Object[1];
                l(Color.red(0) - 614056969, "蠹\udfee┤盍", "⟀提鶱뙩쒐ሹ\ue4c8♬쿡\u2ef9\ua82d倓鍘楌\u09d0庉垃覫氆", (char) (24248 - (Process.myPid() >> 22)), "\uf7ac昻룛恞", objArr5);
                editorEdit.putStringSet(((String) objArr5[0]).intern(), g.b(g.this).getEvents()).apply();
            } else {
                m = (o + 85) % 128;
            }
            Object objE6 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
            if (objE6 == null) {
                int iMyPid = (Process.myPid() >> 22) + 1217;
                int iRgb = (-16777197) - Color.rgb(0, 0, 0);
                char c4 = (char) (1 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)));
                byte b2 = (byte) 0;
                Object[] objArr6 = new Object[1];
                p((byte) 8, b2, b2, objArr6);
                objE6 = com.assaabloy.mobilekeys.api.internal.e.a(iMyPid, iRgb, c4, 1663354293, false, (String) objArr6[0], null);
            }
            long j4 = ((Field) objE6).getLong(null);
            int i10 = 7;
            try {
                try {
                    if (j4 != -1) {
                        long j5 = j4 + 1962;
                        c2 = 6;
                        c3 = '\t';
                        Object[] objArr7 = new Object[1];
                        q((byte) ((ViewConfiguration.getWindowTouchSlop() >> 8) + 67), (ViewConfiguration.getTouchSlop() >> 8) - 1072607538, 914655179 - KeyEvent.normalizeMetaState(0), (short) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 68), Color.green(0) - 41, objArr7);
                        Class<?> cls3 = Class.forName(((String) objArr7[0]).intern());
                        Object[] objArr8 = new Object[1];
                        l(Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 1197713683, "蠹\udfee┤盍", "楙鱗ṁꝗ繝戸鐺봦䵞\uf4b4⻂繩窱\u245c\u2e64", (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 64225), "ኸ掩\ue047淺", objArr8);
                        if (j5 >= ((Long) cls3.getDeclaredMethod(((String) objArr8[0]).intern(), null).invoke(null, null)).longValue()) {
                            Object objE7 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
                            if (objE7 == null) {
                                int scrollBarSize = 1217 - (ViewConfiguration.getScrollBarSize() >> 8);
                                int packedPositionChild = 18 - ExpandableListView.getPackedPositionChild(0L);
                                char scrollBarFadeDuration = (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                                byte length = (byte) $$a.length;
                                byte b3 = (byte) (length - 4);
                                i2 = 2;
                                Object[] objArr9 = new Object[1];
                                p(length, b3, b3, objArr9);
                                objE7 = com.assaabloy.mobilekeys.api.internal.e.a(scrollBarSize, packedPositionChild, scrollBarFadeDuration, 1662870441, false, (String) objArr9[0], null);
                            } else {
                                i2 = 2;
                            }
                            Object[] objArr10 = (Object[]) ((Field) objE7).get(null);
                            objArr2 = new Object[10];
                            objArr2[4] = new int[]{i};
                            objArr2[8] = new int[]{i};
                            objArr2[9] = new int[1];
                            int i11 = ((int[]) objArr10[4])[0];
                            int i12 = ((int[]) objArr10[8])[0];
                            String str = (String) objArr10[5];
                            String str2 = (String) objArr10[3];
                            String str3 = (String) objArr10[7];
                            String str4 = (String) objArr10[1];
                            String str5 = (String) objArr10[0];
                            String str6 = (String) objArr10[6];
                            String str7 = (String) objArr10[i2];
                            objArr2[5] = str;
                            objArr2[3] = str2;
                            objArr2[7] = str3;
                            objArr2[1] = str4;
                            objArr2[0] = str5;
                            objArr2[6] = str6;
                            objArr2[i2] = str7;
                            int iActiveCount = Thread.activeCount();
                            int i13 = (((~((-402785305) | iActiveCount)) | 583314018) * 449) + 696415910 + (((~((~iActiveCount) | (-402785305))) | 583314018) * 449) + 1619257905;
                            int i14 = (i13 << 13) ^ i13;
                            int i15 = i14 ^ (i14 >>> 17);
                            ((int[]) objArr2[9])[0] = i15 ^ (i15 << 5);
                            i10 = 7;
                        }
                        if (((int[]) objArr2[4])[0] == ((int[]) objArr2[8])[0]) {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add((String) objArr2[5]);
                            arrayList.add((String) objArr2[3]);
                            arrayList.add((String) objArr2[7]);
                            arrayList.add((String) objArr2[1]);
                            arrayList.add((String) objArr2[0]);
                            arrayList.add((String) objArr2[c2]);
                            arrayList.add((String) objArr2[2]);
                            throw null;
                        }
                        Object[] objArr11 = new Object[10];
                        objArr11[4] = new int[]{i};
                        objArr11[8] = new int[]{i};
                        objArr11[c3] = new int[1];
                        int i16 = ((int[]) objArr2[c3])[0];
                        int i17 = ((int[]) objArr2[4])[0];
                        int i18 = ((int[]) objArr2[8])[0];
                        String str8 = (String) objArr2[5];
                        String str9 = (String) objArr2[3];
                        String str10 = (String) objArr2[i10];
                        String str11 = (String) objArr2[1];
                        String str12 = (String) objArr2[0];
                        String str13 = (String) objArr2[c2];
                        String str14 = (String) objArr2[i2];
                        objArr11[5] = str8;
                        objArr11[3] = str9;
                        objArr11[i10] = str10;
                        objArr11[1] = str11;
                        objArr11[0] = str12;
                        objArr11[c2] = str13;
                        objArr11[i2] = str14;
                        int i19 = ~System.identityHashCode(this);
                        int i20 = i16 + 1666858658 + (((~(i19 | 1008287505)) | 19316878) * (-160)) + (((~(i19 | 19918478)) | 1008287505) * 160);
                        int i21 = (i20 << 13) ^ i20;
                        int i22 = i21 ^ (i21 >>> 17);
                        ((int[]) objArr11[c3])[0] = i22 ^ (i22 << 5);
                        objE = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
                        if (objE == null) {
                            int i23 = (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 1294;
                            int iCombineMeasuredStates = View.combineMeasuredStates(0, 0) + 19;
                            char c5 = (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                            byte length2 = (byte) $$a.length;
                            byte b4 = (byte) (length2 - 4);
                            Object[] objArr12 = new Object[1];
                            p(length2, b4, b4, objArr12);
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(i23, iCombineMeasuredStates, c5, 844058451, false, (String) objArr12[0], null);
                        }
                        j2 = ((Field) objE).getLong(null);
                        if (j2 != -1) {
                            m = (o + 107) % 128;
                            j3 = j2 + 1955;
                            Object[] objArr13 = new Object[1];
                            q((byte) (67 - Color.green(0)), (-1072607539) - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING), 914655179 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), (short) (TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 69), (-41) - View.resolveSize(0, 0), objArr13);
                            cls2 = Class.forName(((String) objArr13[0]).intern());
                            objArr4 = new Object[1];
                            l(1197713682 - (ViewConfiguration.getTouchSlop() >> 8), "蠹\udfee┤盍", "楙鱗ṁꝗ繝戸鐺봦䵞\uf4b4⻂繩窱\u245c\u2e64", (char) (View.resolveSizeAndState(0, 0, 0) + 64224), "ኸ掩\ue047淺", objArr4);
                            if (j3 >= ((Long) cls2.getDeclaredMethod(((String) objArr4[0]).intern(), null).invoke(null, null)).longValue()) {
                                o = (m + 9) % 128;
                                objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
                                if (objE5 == null) {
                                    int modifierMetaStateMask = 1292 - ((byte) KeyEvent.getModifierMetaStateMask());
                                    int i24 = (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 18;
                                    char cRgb = (char) (Color.rgb(0, 0, 0) + 16777216);
                                    byte b5 = (byte) 0;
                                    Object[] objArr14 = new Object[1];
                                    p((byte) 8, b5, b5, objArr14);
                                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(modifierMetaStateMask, i24, cRgb, 899096927, false, (String) objArr14[0], null);
                                }
                                Object[] objArr15 = (Object[]) ((Field) objE5).get(null);
                                objArr3 = new Object[3];
                                objArr3[0] = new int[]{i};
                                objArr3[1] = new int[]{i};
                                objArr3[i2] = new int[1];
                                int i25 = ((int[]) objArr15[0])[0];
                                int i26 = ((int[]) objArr15[1])[0];
                                int priority = Thread.currentThread().getPriority();
                                int i27 = (((236827276 + ((((~(834610752 | priority)) | 239098259) | (~((-251091412) | priority))) * (-744))) + (((~priority) | 822617600) * 744)) + ((priority | (-239098260)) * 744)) - 281676509;
                                int i28 = (i27 << 13) ^ i27;
                                int i29 = i28 ^ (i28 >>> 17);
                                ((int[]) objArr3[i2])[0] = i29 ^ (i29 << 5);
                            } else {
                                Object[] objArr16 = new Object[1];
                                l((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), "蠹\udfee┤盍", "ᜪ䁁䃱굱毻\uf6ec㰩\ud9bd駱藙\ue01f\ue6fb\uf5c7\ude6d闺\ue51e", (char) (View.MeasureSpec.makeMeasureSpec(0, 0) + 57641), "▊\uf6ba⧣\ufae1", objArr16);
                                Class<?> cls4 = Class.forName(((String) objArr16[0]).intern());
                                Object[] objArr17 = new Object[1];
                                q((byte) (84 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))), (ViewConfiguration.getKeyRepeatTimeout() >> 16) - 1072607530, 914655201 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), (short) ((-9) - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) - 47, objArr17);
                                int iIntValue = ((Integer) cls4.getMethod(((String) objArr17[0]).intern(), Object.class).invoke(null, this)).intValue();
                                Object[] objArr18 = new Object[i2];
                                objArr18[1] = -281676509;
                                objArr18[0] = Integer.valueOf(iIntValue);
                                objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1971195958);
                                if (objE2 == null) {
                                    int bitsPerPixel = 1292 - ImageFormat.getBitsPerPixel(0);
                                    int minimumFlingVelocity = 19 - (ViewConfiguration.getMinimumFlingVelocity() >> 16);
                                    char cResolveOpacity = (char) Drawable.resolveOpacity(0, 0);
                                    byte b10 = (byte) 0;
                                    Object[] objArr19 = new Object[1];
                                    p((byte) i10, b10, b10, objArr19);
                                    String str15 = (String) objArr19[0];
                                    Class cls5 = Integer.TYPE;
                                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(bitsPerPixel, minimumFlingVelocity, cResolveOpacity, -753260241, false, str15, new Class[]{cls5, cls5});
                                }
                                objArr3 = (Object[]) ((Method) objE2).invoke(null, objArr18);
                                objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
                                if (objE3 == null) {
                                    int i30 = (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 1292;
                                    int i31 = (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 20;
                                    char cMyPid = (char) (Process.myPid() >> 22);
                                    byte b11 = (byte) 0;
                                    Object[] objArr20 = new Object[1];
                                    p((byte) 8, b11, b11, objArr20);
                                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(i30, i31, cMyPid, 899096927, false, (String) objArr20[0], null);
                                }
                                ((Field) objE3).set(null, objArr3);
                                try {
                                    Object[] objArr21 = new Object[1];
                                    q((byte) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 68), (-1072607538) - View.combineMeasuredStates(0, 0), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 914655179, (short) (69 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1))), (-41) - (ViewConfiguration.getEdgeSlop() >> 16), objArr21);
                                    Class<?> cls6 = Class.forName(((String) objArr21[0]).intern());
                                    Object[] objArr22 = new Object[1];
                                    l(1197713682 - View.MeasureSpec.getSize(0), "蠹\udfee┤盍", "楙鱗ṁꝗ繝戸鐺봦䵞\uf4b4⻂繩窱\u245c\u2e64", (char) (64224 - Color.blue(0)), "ኸ掩\ue047淺", objArr22);
                                    Long lValueOf = Long.valueOf(((Long) cls6.getDeclaredMethod(((String) objArr22[0]).intern(), null).invoke(null, null)).longValue());
                                    objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
                                    if (objE4 == null) {
                                        int pressedStateDuration = 1293 - (ViewConfiguration.getPressedStateDuration() >> 16);
                                        int iIndexOf = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 20;
                                        char cBlue = (char) Color.blue(0);
                                        byte length3 = (byte) $$a.length;
                                        byte b12 = (byte) (length3 - 4);
                                        Object[] objArr23 = new Object[1];
                                        p(length3, b12, b12, objArr23);
                                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(pressedStateDuration, iIndexOf, cBlue, 844058451, false, (String) objArr23[0], null);
                                    }
                                    ((Field) objE4).set(null, lValueOf);
                                } catch (Exception unused) {
                                    throw new RuntimeException();
                                }
                            }
                        } else {
                            Object[] objArr110 = new Object[1];
                            l((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), "蠹\udfee┤盍", "ᜪ䁁䃱굱毻\uf6ec㰩\ud9bd駱藙\ue01f\ue6fb\uf5c7\ude6d闺\ue51e", (char) (View.MeasureSpec.makeMeasureSpec(0, 0) + 57641), "▊\uf6ba⧣\ufae1", objArr110);
                            Class<?> cls7 = Class.forName(((String) objArr110[0]).intern());
                            Object[] objArr111 = new Object[1];
                            q((byte) (84 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))), (ViewConfiguration.getKeyRepeatTimeout() >> 16) - 1072607530, 914655201 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), (short) ((-9) - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) - 47, objArr111);
                            int iIntValue2 = ((Integer) cls7.getMethod(((String) objArr111[0]).intern(), Object.class).invoke(null, this)).intValue();
                            Object[] objArr112 = new Object[i2];
                            objArr112[1] = -281676509;
                            objArr112[0] = Integer.valueOf(iIntValue2);
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1971195958);
                            if (objE2 == null) {
                                int bitsPerPixel2 = 1292 - ImageFormat.getBitsPerPixel(0);
                                int minimumFlingVelocity2 = 19 - (ViewConfiguration.getMinimumFlingVelocity() >> 16);
                                char cResolveOpacity2 = (char) Drawable.resolveOpacity(0, 0);
                                byte b13 = (byte) 0;
                                Object[] objArr113 = new Object[1];
                                p((byte) i10, b13, b13, objArr113);
                                String str16 = (String) objArr113[0];
                                Class cls8 = Integer.TYPE;
                                objE2 = com.assaabloy.mobilekeys.api.internal.e.a(bitsPerPixel2, minimumFlingVelocity2, cResolveOpacity2, -753260241, false, str16, new Class[]{cls8, cls8});
                            }
                            objArr3 = (Object[]) ((Method) objE2).invoke(null, objArr112);
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
                            if (objE3 == null) {
                                int i32 = (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 1292;
                                int i33 = (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 20;
                                char cMyPid2 = (char) (Process.myPid() >> 22);
                                byte b14 = (byte) 0;
                                Object[] objArr24 = new Object[1];
                                p((byte) 8, b14, b14, objArr24);
                                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(i32, i33, cMyPid2, 899096927, false, (String) objArr24[0], null);
                            }
                            ((Field) objE3).set(null, objArr3);
                            Object[] objArr25 = new Object[1];
                            q((byte) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 68), (-1072607538) - View.combineMeasuredStates(0, 0), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 914655179, (short) (69 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1))), (-41) - (ViewConfiguration.getEdgeSlop() >> 16), objArr25);
                            Class<?> cls9 = Class.forName(((String) objArr25[0]).intern());
                            Object[] objArr26 = new Object[1];
                            l(1197713682 - View.MeasureSpec.getSize(0), "蠹\udfee┤盍", "楙鱗ṁꝗ繝戸鐺봦䵞\uf4b4⻂繩窱\u245c\u2e64", (char) (64224 - Color.blue(0)), "ኸ掩\ue047淺", objArr26);
                            Long lValueOf2 = Long.valueOf(((Long) cls9.getDeclaredMethod(((String) objArr26[0]).intern(), null).invoke(null, null)).longValue());
                            objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
                            if (objE4 == null) {
                                int pressedStateDuration2 = 1293 - (ViewConfiguration.getPressedStateDuration() >> 16);
                                int iIndexOf2 = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 20;
                                char cBlue2 = (char) Color.blue(0);
                                byte length4 = (byte) $$a.length;
                                byte b15 = (byte) (length4 - 4);
                                Object[] objArr27 = new Object[1];
                                p(length4, b15, b15, objArr27);
                                objE4 = com.assaabloy.mobilekeys.api.internal.e.a(pressedStateDuration2, iIndexOf2, cBlue2, 844058451, false, (String) objArr27[0], null);
                            }
                            ((Field) objE4).set(null, lValueOf2);
                        }
                        obj = objArr3[1];
                        i3 = ((int[]) obj)[0];
                        obj2 = objArr3[0];
                        i4 = ((int[]) obj2)[0];
                        if (i4 == i3) {
                            throw new RuntimeException(String.valueOf(i4));
                        }
                        Object[] objArr28 = {new int[1], new int[1], new int[1]};
                        int i34 = ((int[]) objArr3[2])[0];
                        int i35 = ((int[]) obj2)[0];
                        int i36 = ((int[]) obj)[0];
                        ((int[]) objArr28[0])[0] = i35;
                        ((int[]) objArr28[1])[0] = i36;
                        int i37 = ~(Process.myUid() | 401875868);
                        int i38 = i34 + ((489130828 | i37) * (-658)) + 2035786052 + ((i37 | 134449216) * 658);
                        int i39 = (i38 << 13) ^ i38;
                        int i40 = i39 ^ (i39 >>> 17);
                        ((int[]) objArr28[2])[0] = i40 ^ (i40 << 5);
                        return;
                    }
                    c2 = 6;
                    c3 = '\t';
                    Object[] objArr29 = new Object[1];
                    q((byte) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 68), (ViewConfiguration.getLongPressTimeout() >> 16) - 1072607538, 914655178 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING), (short) (69 - Color.alpha(0)), (-40) - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), objArr29);
                    Class<?> cls10 = Class.forName(((String) objArr29[0]).intern());
                    Object[] objArr30 = new Object[1];
                    l(1197713683 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), "蠹\udfee┤盍", "楙鱗ṁꝗ繝戸鐺봦䵞\uf4b4⻂繩窱\u245c\u2e64", (char) (64225 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))), "ኸ掩\ue047淺", objArr30);
                    Long lValueOf3 = Long.valueOf(((Long) cls10.getDeclaredMethod(((String) objArr30[0]).intern(), null).invoke(null, null)).longValue());
                    Object objE8 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
                    if (objE8 == null) {
                        int mode = 1217 - View.MeasureSpec.getMode(0);
                        int i41 = 20 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1));
                        char cAxisFromString = (char) (MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 1);
                        byte b16 = (byte) 0;
                        Object[] objArr31 = new Object[1];
                        p((byte) 8, b16, b16, objArr31);
                        objE8 = com.assaabloy.mobilekeys.api.internal.e.a(mode, i41, cAxisFromString, 1663354293, false, (String) objArr31[0], null);
                    }
                    ((Field) objE8).set(null, lValueOf3);
                    if (((int[]) objArr2[4])[0] == ((int[]) objArr2[8])[0]) {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add((String) objArr2[5]);
                        arrayList2.add((String) objArr2[3]);
                        arrayList2.add((String) objArr2[7]);
                        arrayList2.add((String) objArr2[1]);
                        arrayList2.add((String) objArr2[0]);
                        arrayList2.add((String) objArr2[c2]);
                        arrayList2.add((String) objArr2[2]);
                        throw null;
                    }
                    Object[] objArr114 = new Object[10];
                    objArr114[4] = new int[]{i17};
                    objArr114[8] = new int[]{i18};
                    objArr114[c3] = new int[1];
                    int i110 = ((int[]) objArr2[c3])[0];
                    int i111 = ((int[]) objArr2[4])[0];
                    int i112 = ((int[]) objArr2[8])[0];
                    String str17 = (String) objArr2[5];
                    String str18 = (String) objArr2[3];
                    String str19 = (String) objArr2[i10];
                    String str110 = (String) objArr2[1];
                    String str111 = (String) objArr2[0];
                    String str112 = (String) objArr2[c2];
                    String str113 = (String) objArr2[i2];
                    objArr114[5] = str17;
                    objArr114[3] = str18;
                    objArr114[i10] = str19;
                    objArr114[1] = str110;
                    objArr114[0] = str111;
                    objArr114[c2] = str112;
                    objArr114[i2] = str113;
                    int i113 = ~System.identityHashCode(this);
                    int i210 = i110 + 1666858658 + (((~(i113 | 1008287505)) | 19316878) * (-160)) + (((~(i113 | 19918478)) | 1008287505) * 160);
                    int i211 = (i210 << 13) ^ i210;
                    int i212 = i211 ^ (i211 >>> 17);
                    ((int[]) objArr114[c3])[0] = i212 ^ (i212 << 5);
                    objE = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
                    if (objE == null) {
                        int i213 = (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 1294;
                        int iCombineMeasuredStates2 = View.combineMeasuredStates(0, 0) + 19;
                        char c10 = (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                        byte length5 = (byte) $$a.length;
                        byte b17 = (byte) (length5 - 4);
                        Object[] objArr115 = new Object[1];
                        p(length5, b17, b17, objArr115);
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(i213, iCombineMeasuredStates2, c10, 844058451, false, (String) objArr115[0], null);
                    }
                    j2 = ((Field) objE).getLong(null);
                    if (j2 != -1) {
                        m = (o + 107) % 128;
                        j3 = j2 + 1955;
                        Object[] objArr116 = new Object[1];
                        q((byte) (67 - Color.green(0)), (-1072607539) - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING), 914655179 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), (short) (TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 69), (-41) - View.resolveSize(0, 0), objArr116);
                        cls2 = Class.forName(((String) objArr116[0]).intern());
                        objArr4 = new Object[1];
                        l(1197713682 - (ViewConfiguration.getTouchSlop() >> 8), "蠹\udfee┤盍", "楙鱗ṁꝗ繝戸鐺봦䵞\uf4b4⻂繩窱\u245c\u2e64", (char) (View.resolveSizeAndState(0, 0, 0) + 64224), "ኸ掩\ue047淺", objArr4);
                        if (j3 >= ((Long) cls2.getDeclaredMethod(((String) objArr4[0]).intern(), null).invoke(null, null)).longValue()) {
                            o = (m + 9) % 128;
                            objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
                            if (objE5 == null) {
                                int modifierMetaStateMask2 = 1292 - ((byte) KeyEvent.getModifierMetaStateMask());
                                int i214 = (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 18;
                                char cRgb2 = (char) (Color.rgb(0, 0, 0) + 16777216);
                                byte b18 = (byte) 0;
                                Object[] objArr117 = new Object[1];
                                p((byte) 8, b18, b18, objArr117);
                                objE5 = com.assaabloy.mobilekeys.api.internal.e.a(modifierMetaStateMask2, i214, cRgb2, 899096927, false, (String) objArr117[0], null);
                            }
                            Object[] objArr118 = (Object[]) ((Field) objE5).get(null);
                            objArr3 = new Object[3];
                            objArr3[0] = new int[]{i25};
                            objArr3[1] = new int[]{i26};
                            objArr3[i2] = new int[1];
                            int i215 = ((int[]) objArr118[0])[0];
                            int i216 = ((int[]) objArr118[1])[0];
                            int priority2 = Thread.currentThread().getPriority();
                            int i217 = (((236827276 + ((((~(834610752 | priority2)) | 239098259) | (~((-251091412) | priority2))) * (-744))) + (((~priority2) | 822617600) * 744)) + ((priority2 | (-239098260)) * 744)) - 281676509;
                            int i218 = (i217 << 13) ^ i217;
                            int i219 = i218 ^ (i218 >>> 17);
                            ((int[]) objArr3[i2])[0] = i219 ^ (i219 << 5);
                        } else {
                            Object[] objArr119 = new Object[1];
                            l((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), "蠹\udfee┤盍", "ᜪ䁁䃱굱毻\uf6ec㰩\ud9bd駱藙\ue01f\ue6fb\uf5c7\ude6d闺\ue51e", (char) (View.MeasureSpec.makeMeasureSpec(0, 0) + 57641), "▊\uf6ba⧣\ufae1", objArr119);
                            Class<?> cls11 = Class.forName(((String) objArr119[0]).intern());
                            Object[] objArr1110 = new Object[1];
                            q((byte) (84 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))), (ViewConfiguration.getKeyRepeatTimeout() >> 16) - 1072607530, 914655201 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), (short) ((-9) - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) - 47, objArr1110);
                            int iIntValue3 = ((Integer) cls11.getMethod(((String) objArr1110[0]).intern(), Object.class).invoke(null, this)).intValue();
                            Object[] objArr1111 = new Object[i2];
                            objArr1111[1] = -281676509;
                            objArr1111[0] = Integer.valueOf(iIntValue3);
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1971195958);
                            if (objE2 == null) {
                                int bitsPerPixel3 = 1292 - ImageFormat.getBitsPerPixel(0);
                                int minimumFlingVelocity3 = 19 - (ViewConfiguration.getMinimumFlingVelocity() >> 16);
                                char cResolveOpacity3 = (char) Drawable.resolveOpacity(0, 0);
                                byte b19 = (byte) 0;
                                Object[] objArr1112 = new Object[1];
                                p((byte) i10, b19, b19, objArr1112);
                                String str114 = (String) objArr1112[0];
                                Class cls12 = Integer.TYPE;
                                objE2 = com.assaabloy.mobilekeys.api.internal.e.a(bitsPerPixel3, minimumFlingVelocity3, cResolveOpacity3, -753260241, false, str114, new Class[]{cls12, cls12});
                            }
                            objArr3 = (Object[]) ((Method) objE2).invoke(null, objArr1111);
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
                            if (objE3 == null) {
                                int i310 = (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 1292;
                                int i311 = (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 20;
                                char cMyPid3 = (char) (Process.myPid() >> 22);
                                byte b110 = (byte) 0;
                                Object[] objArr210 = new Object[1];
                                p((byte) 8, b110, b110, objArr210);
                                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(i310, i311, cMyPid3, 899096927, false, (String) objArr210[0], null);
                            }
                            ((Field) objE3).set(null, objArr3);
                            Object[] objArr211 = new Object[1];
                            q((byte) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 68), (-1072607538) - View.combineMeasuredStates(0, 0), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 914655179, (short) (69 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1))), (-41) - (ViewConfiguration.getEdgeSlop() >> 16), objArr211);
                            Class<?> cls13 = Class.forName(((String) objArr211[0]).intern());
                            Object[] objArr212 = new Object[1];
                            l(1197713682 - View.MeasureSpec.getSize(0), "蠹\udfee┤盍", "楙鱗ṁꝗ繝戸鐺봦䵞\uf4b4⻂繩窱\u245c\u2e64", (char) (64224 - Color.blue(0)), "ኸ掩\ue047淺", objArr212);
                            Long lValueOf4 = Long.valueOf(((Long) cls13.getDeclaredMethod(((String) objArr212[0]).intern(), null).invoke(null, null)).longValue());
                            objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
                            if (objE4 == null) {
                                int pressedStateDuration3 = 1293 - (ViewConfiguration.getPressedStateDuration() >> 16);
                                int iIndexOf3 = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 20;
                                char cBlue3 = (char) Color.blue(0);
                                byte length6 = (byte) $$a.length;
                                byte b111 = (byte) (length6 - 4);
                                Object[] objArr213 = new Object[1];
                                p(length6, b111, b111, objArr213);
                                objE4 = com.assaabloy.mobilekeys.api.internal.e.a(pressedStateDuration3, iIndexOf3, cBlue3, 844058451, false, (String) objArr213[0], null);
                            }
                            ((Field) objE4).set(null, lValueOf4);
                        }
                    } else {
                        Object[] objArr1113 = new Object[1];
                        l((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), "蠹\udfee┤盍", "ᜪ䁁䃱굱毻\uf6ec㰩\ud9bd駱藙\ue01f\ue6fb\uf5c7\ude6d闺\ue51e", (char) (View.MeasureSpec.makeMeasureSpec(0, 0) + 57641), "▊\uf6ba⧣\ufae1", objArr1113);
                        Class<?> cls14 = Class.forName(((String) objArr1113[0]).intern());
                        Object[] objArr1114 = new Object[1];
                        q((byte) (84 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))), (ViewConfiguration.getKeyRepeatTimeout() >> 16) - 1072607530, 914655201 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), (short) ((-9) - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) - 47, objArr1114);
                        int iIntValue4 = ((Integer) cls14.getMethod(((String) objArr1114[0]).intern(), Object.class).invoke(null, this)).intValue();
                        Object[] objArr1115 = new Object[i2];
                        objArr1115[1] = -281676509;
                        objArr1115[0] = Integer.valueOf(iIntValue4);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1971195958);
                        if (objE2 == null) {
                            int bitsPerPixel4 = 1292 - ImageFormat.getBitsPerPixel(0);
                            int minimumFlingVelocity4 = 19 - (ViewConfiguration.getMinimumFlingVelocity() >> 16);
                            char cResolveOpacity4 = (char) Drawable.resolveOpacity(0, 0);
                            byte b112 = (byte) 0;
                            Object[] objArr1116 = new Object[1];
                            p((byte) i10, b112, b112, objArr1116);
                            String str115 = (String) objArr1116[0];
                            Class cls15 = Integer.TYPE;
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(bitsPerPixel4, minimumFlingVelocity4, cResolveOpacity4, -753260241, false, str115, new Class[]{cls15, cls15});
                        }
                        objArr3 = (Object[]) ((Method) objE2).invoke(null, objArr1115);
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
                        if (objE3 == null) {
                            int i312 = (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 1292;
                            int i313 = (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 20;
                            char cMyPid4 = (char) (Process.myPid() >> 22);
                            byte b113 = (byte) 0;
                            Object[] objArr214 = new Object[1];
                            p((byte) 8, b113, b113, objArr214);
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(i312, i313, cMyPid4, 899096927, false, (String) objArr214[0], null);
                        }
                        ((Field) objE3).set(null, objArr3);
                        Object[] objArr215 = new Object[1];
                        q((byte) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 68), (-1072607538) - View.combineMeasuredStates(0, 0), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 914655179, (short) (69 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1))), (-41) - (ViewConfiguration.getEdgeSlop() >> 16), objArr215);
                        Class<?> cls16 = Class.forName(((String) objArr215[0]).intern());
                        Object[] objArr216 = new Object[1];
                        l(1197713682 - View.MeasureSpec.getSize(0), "蠹\udfee┤盍", "楙鱗ṁꝗ繝戸鐺봦䵞\uf4b4⻂繩窱\u245c\u2e64", (char) (64224 - Color.blue(0)), "ኸ掩\ue047淺", objArr216);
                        Long lValueOf5 = Long.valueOf(((Long) cls16.getDeclaredMethod(((String) objArr216[0]).intern(), null).invoke(null, null)).longValue());
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
                        if (objE4 == null) {
                            int pressedStateDuration4 = 1293 - (ViewConfiguration.getPressedStateDuration() >> 16);
                            int iIndexOf4 = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 20;
                            char cBlue4 = (char) Color.blue(0);
                            byte length7 = (byte) $$a.length;
                            byte b114 = (byte) (length7 - 4);
                            Object[] objArr217 = new Object[1];
                            p(length7, b114, b114, objArr217);
                            objE4 = com.assaabloy.mobilekeys.api.internal.e.a(pressedStateDuration4, iIndexOf4, cBlue4, 844058451, false, (String) objArr217[0], null);
                        }
                        ((Field) objE4).set(null, lValueOf5);
                    }
                    obj = objArr3[1];
                    i3 = ((int[]) obj)[0];
                    obj2 = objArr3[0];
                    i4 = ((int[]) obj2)[0];
                    if (i4 == i3) {
                        throw new RuntimeException(String.valueOf(i4));
                    }
                    Object[] objArr218 = {new int[1], new int[1], new int[1]};
                    int i314 = ((int[]) objArr3[2])[0];
                    int i315 = ((int[]) obj2)[0];
                    int i316 = ((int[]) obj)[0];
                    ((int[]) objArr218[0])[0] = i315;
                    ((int[]) objArr218[1])[0] = i316;
                    int i317 = ~(Process.myUid() | 401875868);
                    int i318 = i314 + ((489130828 | i317) * (-658)) + 2035786052 + ((i317 | 134449216) * 658);
                    int i319 = (i318 << 13) ^ i318;
                    int i42 = i319 ^ (i319 >>> 17);
                    ((int[]) objArr218[2])[0] = i42 ^ (i42 << 5);
                    return;
                } catch (Exception unused2) {
                    throw new RuntimeException();
                }
                Object[] objArr32 = {Integer.valueOf(((Integer) cls.getMethod(((String) objArr[0]).intern(), Object.class).invoke(null, this)).intValue()), 0, 1619257905};
                Object objE9 = com.assaabloy.mobilekeys.api.internal.e.e(249143945);
                if (objE9 == null) {
                    int iIndexOf5 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 1217;
                    int iArgb = 19 - Color.argb(0, 0, 0, 0);
                    char mode2 = (char) View.MeasureSpec.getMode(0);
                    byte b20 = (byte) 0;
                    Object[] objArr33 = new Object[1];
                    p((byte) 7, b20, b20, objArr33);
                    String str20 = (String) objArr33[0];
                    Class cls17 = Integer.TYPE;
                    objE9 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf5, iArgb, mode2, -1463968880, false, str20, new Class[]{cls17, cls17, cls17});
                }
                objArr2 = (Object[]) ((Method) objE9).invoke(null, objArr32);
                Object objE10 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
                if (objE10 == null) {
                    int i43 = (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 1216;
                    int i44 = (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 18;
                    char c11 = (char) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 1);
                    byte length8 = (byte) $$a.length;
                    byte b21 = (byte) (length8 - 4);
                    Object[] objArr34 = new Object[1];
                    p(length8, b21, b21, objArr34);
                    objE10 = com.assaabloy.mobilekeys.api.internal.e.a(i43, i44, c11, 1662870441, false, (String) objArr34[0], null);
                }
                ((Field) objE10).set(null, objArr2);
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
            i2 = 2;
            Object[] objArr35 = new Object[1];
            l(TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 1, "蠹\udfee┤盍", "ᜪ䁁䃱굱毻\uf6ec㰩\ud9bd駱藙\ue01f\ue6fb\uf5c7\ude6d闺\ue51e", (char) (57641 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING)), "▊\uf6ba⧣\ufae1", objArr35);
            cls = Class.forName(((String) objArr35[0]).intern());
            objArr = new Object[1];
            q((byte) (82 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0)), (-1072607530) - (ViewConfiguration.getJumpTapTimeout() >> 16), View.resolveSize(0, 0) + 914655200, (short) ((-9) - View.MeasureSpec.getSize(0)), (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) - 47, objArr);
        }

        static void init$0() {
            $$a = new byte[]{110, 110, 92, -83};
            $$b = 85;
        }

        static void init$1() {
            $$d = new byte[]{118, SeosApduFactory.INS_CORE_ADMINISTRATION, -46, -115, -15, -1, 60, -54, -21, -3, 15, -3, -4, -13, -6, -13, 72, -66, -5, 10, -10, -6, 4, -9, 3, -23, 3, 66, -54, -18, 4, 56, -62, -8, -9, 12, -16, 1, 10, -14, 59, -70, 64, -56, -15, -1, 60, -54, -21, -3, 15, -3, -4, -13, -6, -13, 72, -72, 11, -13, -7, 66, -56, 50, -63, 57, SeosApduFactory.INS_RESPONSE, 68, -68};
            $$e = 125;
        }

        static void init$2() {
            $$c = new byte[]{70, 124, 70, 66};
            $$f = 120;
        }

        private static void l(int i2, String str, String str2, char c2, String str3, Object[] objArr) throws Throwable {
            char[] charArray;
            char[] charArray2;
            int i3 = $10 + 109;
            $11 = i3 % 128;
            int i4 = 2;
            Object obj = null;
            if (i3 % 2 == 0) {
                throw null;
            }
            if (str3 != null) {
                charArray = str3.toCharArray();
                $11 = ($10 + 71) % 128;
            } else {
                charArray = str3;
            }
            char[] cArr = charArray;
            if (str2 != null) {
                int i5 = $10 + 61;
                $11 = i5 % 128;
                if (i5 % 2 == 0) {
                    str2.toCharArray();
                    throw null;
                }
                charArray2 = str2.toCharArray();
            } else {
                charArray2 = str2;
            }
            char[] cArr2 = charArray2;
            char[] charArray3 = str != null ? str.toCharArray() : str;
            com.e.b.h hVar = new com.e.b.h();
            int length = cArr.length;
            char[] cArr3 = new char[length];
            int length2 = charArray3.length;
            char[] cArr4 = new char[length2];
            int i10 = 0;
            System.arraycopy(cArr, 0, cArr3, 0, length);
            System.arraycopy(charArray3, 0, cArr4, 0, length2);
            cArr3[0] = (char) (cArr3[0] ^ c2);
            cArr4[2] = (char) (cArr4[2] + ((char) i2));
            int length3 = cArr2.length;
            char[] cArr5 = new char[length3];
            hVar.d = 0;
            while (hVar.d < length3) {
                try {
                    Object[] objArr2 = {hVar};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(362015621);
                    if (objE == null) {
                        objE = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getJumpTapTimeout() >> 16) + 840, (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 16, (char) (59308 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))), -1275604324, false, "s", new Class[]{Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE).invoke(obj, objArr2)).intValue();
                    Object[] objArr3 = {hVar};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-700690952);
                    if (objE2 == null) {
                        byte b2 = (byte) i10;
                        byte b3 = b2;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1200 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 18, (char) (ViewConfiguration.getWindowTouchSlop() >> 8), 1884845281, false, $$g(b2, b3, (byte) (b3 | 15)), new Class[]{Object.class});
                    }
                    int iIntValue2 = ((Integer) ((Method) objE2).invoke(obj, objArr3)).intValue();
                    int i11 = cArr3[hVar.d % 4] * 32718;
                    Object[] objArr4 = new Object[3];
                    objArr4[i4] = Integer.valueOf(cArr4[iIntValue]);
                    objArr4[1] = Integer.valueOf(i11);
                    objArr4[i10] = hVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(2118440965);
                    Class cls = Integer.TYPE;
                    if (objE3 == null) {
                        byte b4 = (byte) i10;
                        byte b5 = b4;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a((TypedValue.complexToFloat(i10) > r12 ? 1 : (TypedValue.complexToFloat(i10) == r12 ? 0 : -1)) + 2138, 19 - ImageFormat.getBitsPerPixel(i10), (char) (ViewConfiguration.getMaximumFlingVelocity() >> 16), -668933860, false, $$g(b4, b5, (byte) (b5 | 14)), new Class[]{Object.class, cls, cls});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                    int i12 = cArr3[iIntValue2] * 32718;
                    char c3 = cArr4[iIntValue];
                    int i13 = i4;
                    Object[] objArr5 = new Object[i13];
                    objArr5[1] = Integer.valueOf(c3);
                    objArr5[0] = Integer.valueOf(i12);
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-378725242);
                    if (objE4 == null) {
                        byte b10 = (byte) 0;
                        byte b11 = b10;
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 2040, (KeyEvent.getMaxKeyCode() >> 16) + 20, (char) ((-1) - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0')), 1325999519, false, $$g(b10, b11, (byte) (b11 | 23)), new Class[]{cls, cls});
                    }
                    cArr4[iIntValue2] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                    char c4 = hVar.e;
                    cArr3[iIntValue2] = c4;
                    int i14 = hVar.d;
                    cArr5[i14] = (char) (((((long) (c4 ^ cArr2[i14])) ^ (d ^ (-5063132714524906105L))) ^ ((long) ((int) (((long) c) ^ (-5063132714524906105L))))) ^ ((long) ((char) (((long) b) ^ (-5063132714524906105L)))));
                    hVar.d = i14 + 1;
                    length3 = length3;
                    i4 = i13;
                    obj = null;
                    i10 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            objArr[0] = new String(cArr5);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0023  */
        /* JADX WARN: Code duplicated, block: B:8:0x001b  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0027). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static void p(int r5, byte r6, int r7, java.lang.Object[] r8) {
            /*
                byte[] r0 = com.assaabloy.mobilekeys.api.internal.statistics.g.b.$$a
                int r7 = r7 * 3
                int r7 = r7 + 4
                int r6 = r6 * 4
                int r1 = r6 + 1
                int r5 = 105 - r5
                byte[] r1 = new byte[r1]
                r2 = 0
                if (r0 != 0) goto L15
                r4 = r5
                r5 = r6
                r3 = r2
                goto L27
            L15:
                r3 = r2
            L16:
                byte r4 = (byte) r5
                r1[r3] = r4
                if (r3 != r6) goto L23
                java.lang.String r5 = new java.lang.String
                r5.<init>(r1, r2)
                r8[r2] = r5
                return
            L23:
                int r3 = r3 + 1
                r4 = r0[r7]
            L27:
                int r5 = r5 + r4
                int r7 = r7 + 1
                goto L16
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.statistics.g.b.p(int, byte, int, java.lang.Object[]):void");
        }

        private static void q(byte b2, int i2, int i3, short s, int i4, Object[] objArr) throws Throwable {
            int i5;
            long j2;
            int i10;
            int i11;
            int i12;
            com.e.b.l lVar = new com.e.b.l();
            StringBuilder sb = new StringBuilder();
            try {
                int i13 = 1;
                Object[] objArr2 = {Integer.valueOf(i4), Integer.valueOf(h)};
                int i14 = 0;
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
                Class cls = Integer.TYPE;
                float f2 = 0.0f;
                if (objE == null) {
                    byte b3 = (byte) 0;
                    byte b4 = b3;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 1142, 20 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), (char) (ViewConfiguration.getKeyRepeatDelay() >> 16), -1683136635, false, $$g(b3, b4, (byte) (b4 + 2)), new Class[]{cls, cls});
                }
                int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                int i15 = iIntValue == -1 ? 1 : 0;
                if (i15 != 0) {
                    int i16 = $10;
                    $11 = (i16 + 71) % 128;
                    byte[] bArr = g;
                    if (bArr != null) {
                        $11 = (i16 + 83) % 128;
                        int length = bArr.length;
                        byte[] bArr2 = new byte[length];
                        int i17 = 0;
                        while (i17 < length) {
                            float f3 = f2;
                            Object[] objArr3 = {Integer.valueOf(bArr[i17])};
                            Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1408393621);
                            if (objE2 == null) {
                                byte b5 = (byte) i14;
                                byte b10 = b5;
                                objE2 = com.assaabloy.mobilekeys.api.internal.e.a((TypedValue.complexToFloat(i14) > f3 ? 1 : (TypedValue.complexToFloat(i14) == f3 ? 0 : -1)) + 1348, (ViewConfiguration.getJumpTapTimeout() >> 16) + 19, (char) (40574 - (ViewConfiguration.getMinimumFlingVelocity() >> 16)), 174696306, false, $$g(b5, b10, (byte) (b10 + 3)), new Class[]{cls});
                            }
                            bArr2[i17] = ((Byte) ((Method) objE2).invoke(null, objArr3)).byteValue();
                            i17++;
                            f2 = f3;
                            i13 = i13;
                            i14 = i14;
                        }
                        bArr = bArr2;
                    }
                    i5 = i13;
                    int i18 = i14;
                    float f4 = f2;
                    j2 = -4629929882874451924L;
                    if (bArr != null) {
                        byte[] bArr3 = g;
                        Object[] objArr4 = new Object[2];
                        objArr4[i5] = Integer.valueOf(a);
                        objArr4[i18] = Integer.valueOf(i3);
                        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
                        if (objE3 == null) {
                            byte b11 = (byte) i18;
                            byte b12 = b11;
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1142 - Color.green(i18), (TypedValue.complexToFloat(i18) > f4 ? 1 : (TypedValue.complexToFloat(i18) == f4 ? 0 : -1)) + 19, (char) Color.red(i18), -1683136635, false, $$g(b11, b12, (byte) (b12 + 2)), new Class[]{cls, cls});
                        }
                        iIntValue = (byte) (((byte) (((long) bArr3[((Integer) ((Method) objE3).invoke(null, objArr4)).intValue()]) ^ (-4629929882874451924L))) + ((int) (((long) h) ^ (-4629929882874451924L))));
                    } else {
                        iIntValue = (short) (((short) (((long) j[i3 + ((int) (((long) a) ^ (-4629929882874451924L)))]) ^ (-4629929882874451924L))) + ((int) (((long) h) ^ (-4629929882874451924L))));
                    }
                } else {
                    i5 = 1;
                    j2 = -4629929882874451924L;
                }
                if (iIntValue > 0) {
                    lVar.c = ((i3 + iIntValue) - 2) + ((int) (((long) a) ^ j2)) + i15;
                    int i19 = f;
                    Object[] objArr5 = new Object[4];
                    objArr5[3] = sb;
                    objArr5[2] = Integer.valueOf(i19);
                    objArr5[i5] = Integer.valueOf(i2);
                    objArr5[0] = lVar;
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-1850415226);
                    if (objE4 == null) {
                        byte b13 = (byte) 0;
                        byte b14 = b13;
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 2157, 20 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 9701), 936435359, false, $$g(b13, b14, b14), new Class[]{Object.class, cls, cls, Object.class});
                    }
                    ((StringBuilder) ((Method) objE4).invoke(null, objArr5)).append(lVar.b);
                    lVar.a = lVar.b;
                    byte[] bArr4 = g;
                    if (bArr4 != null) {
                        $11 = ($10 + 49) % 128;
                        int length2 = bArr4.length;
                        byte[] bArr5 = new byte[length2];
                        for (int i20 = 0; i20 < length2; i20++) {
                            bArr5[i20] = (byte) (((long) bArr4[i20]) ^ j2);
                        }
                        bArr4 = bArr5;
                    }
                    if (bArr4 != null) {
                        i10 = i5;
                        i11 = i10;
                    } else {
                        i10 = i5;
                        i11 = 0;
                    }
                    while (true) {
                        lVar.e = i10;
                        if (lVar.e >= iIntValue) {
                            break;
                        }
                        if (i11 != 0) {
                            int i21 = $10 + 113;
                            $11 = i21 % 128;
                            if (i21 % 2 == 0) {
                                byte[] bArr6 = g;
                                int i22 = lVar.c;
                                lVar.c = i22 % 1;
                                i12 = lVar.a - (((byte) (((byte) (((long) bArr6[i22]) + j2)) - s)) ^ b2);
                            } else {
                                byte[] bArr7 = g;
                                int i23 = lVar.c;
                                lVar.c = i23 - 1;
                                i12 = lVar.a + (((byte) (((byte) (((long) bArr7[i23]) ^ j2)) + s)) ^ b2);
                            }
                            lVar.b = (char) i12;
                        } else {
                            short[] sArr = j;
                            int i24 = lVar.c;
                            lVar.c = i24 - 1;
                            lVar.b = (char) (lVar.a + (((short) (((short) (((long) sArr[i24]) ^ j2)) + s)) ^ b2));
                        }
                        sb.append(lVar.b);
                        lVar.a = lVar.b;
                        i10 = lVar.e + 1;
                    }
                }
                objArr[0] = sb.toString();
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        }

        private static void r(byte b2, short s, short s2, Object[] objArr) {
            int i2 = s + 99;
            int i3 = b2 * 5;
            byte[] bArr = $$d;
            int i4 = 44 - (s2 * 40);
            byte[] bArr2 = new byte[i3 + 1];
            int i5 = -1;
            if (bArr == null) {
                i2 = (i2 + (-i4)) - 3;
                i4++;
                bArr = bArr;
                i5 = -1;
            }
            while (true) {
                int i10 = i5 + 1;
                bArr2[i10] = (byte) i2;
                if (i10 == i3) {
                    objArr[0] = new String(bArr2, 0);
                    return;
                }
                i2 = (i2 + (-bArr[i4])) - 3;
                i4++;
                bArr = bArr;
                i5 = i10;
            }
        }

        private static void s(String str, char c2, String str2, int i2, String str3, Object[] objArr) throws Throwable {
            char[] charArray = str3 != null ? str3.toCharArray() : str3;
            char[] charArray2 = str2 != null ? str2.toCharArray() : str2;
            char[] charArray3 = str != null ? str.toCharArray() : str;
            com.e.b.h hVar = new com.e.b.h();
            int length = charArray.length;
            char[] cArr = new char[length];
            int length2 = charArray2.length;
            char[] cArr2 = new char[length2];
            int i3 = 0;
            System.arraycopy(charArray, 0, cArr, 0, length);
            System.arraycopy(charArray2, 0, cArr2, 0, length2);
            cArr[0] = (char) (cArr[0] ^ c2);
            int i4 = 2;
            cArr2[2] = (char) (cArr2[2] + ((char) i2));
            int length3 = charArray3.length;
            char[] cArr3 = new char[length3];
            hVar.d = 0;
            while (hVar.d < length3) {
                try {
                    Object[] objArr2 = {hVar};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(362015621);
                    if (objE == null) {
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(AndroidCharacter.getMirror('0') + 792, (ViewConfiguration.getEdgeSlop() >> 16) + 16, (char) (59308 - (ViewConfiguration.getJumpTapTimeout() >> 16)), -1275604324, false, "s", new Class[]{Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                    Object[] objArr3 = {hVar};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-700690952);
                    if (objE2 == null) {
                        int windowTouchSlop = 1199 - (ViewConfiguration.getWindowTouchSlop() >> 8);
                        int iBlue = Color.blue(i3) + 18;
                        char cNormalizeMetaState = (char) KeyEvent.normalizeMetaState(i3);
                        byte b2 = (byte) i3;
                        byte b3 = b2;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(windowTouchSlop, iBlue, cNormalizeMetaState, 1884845281, false, $$g(b2, b3, (byte) (b3 | 15)), new Class[]{Object.class});
                    }
                    int iIntValue2 = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                    int i5 = cArr[hVar.d % 4] * 32718;
                    Object[] objArr4 = new Object[3];
                    objArr4[i4] = Integer.valueOf(cArr2[iIntValue]);
                    objArr4[1] = Integer.valueOf(i5);
                    objArr4[i3] = hVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(2118440965);
                    Class cls = Integer.TYPE;
                    if (objE3 == null) {
                        int i10 = i3;
                        byte b4 = (byte) i10;
                        byte b5 = b4;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(2138 - KeyEvent.normalizeMetaState(i3), TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i10) + 21, (char) (1 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))), -668933860, false, $$g(b4, b5, (byte) (b5 | 14)), new Class[]{Object.class, cls, cls});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                    int i11 = cArr[iIntValue2] * 32718;
                    int i12 = i4;
                    Object[] objArr5 = new Object[i12];
                    objArr5[1] = Integer.valueOf(cArr2[iIntValue]);
                    objArr5[0] = Integer.valueOf(i11);
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-378725242);
                    if (objE4 == null) {
                        byte b10 = (byte) 0;
                        byte b11 = b10;
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(2040 - (ViewConfiguration.getTouchSlop() >> 8), TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 20, (char) (ViewConfiguration.getWindowTouchSlop() >> 8), 1325999519, false, $$g(b10, b11, (byte) (b11 | 23)), new Class[]{cls, cls});
                    }
                    cArr2[iIntValue2] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                    char c3 = hVar.e;
                    cArr[iIntValue2] = c3;
                    int i13 = hVar.d;
                    cArr3[i13] = (char) (((((long) (c3 ^ charArray3[i13])) ^ (i ^ (-5063132714524906105L))) ^ ((long) ((int) (((long) k) ^ (-5063132714524906105L))))) ^ ((long) ((char) (((long) n) ^ (-5063132714524906105L)))));
                    hVar.d = i13 + 1;
                    i4 = i12;
                    i3 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            objArr[0] = new String(cArr3);
        }

        /* JADX WARN: Code duplicated, block: B:110:0x0c8f  */
        /* JADX WARN: Code duplicated, block: B:112:0x0cf1  */
        /* JADX WARN: Code duplicated, block: B:114:0x0cff  */
        /* JADX WARN: Code duplicated, block: B:120:0x0d0f  */
        /* JADX WARN: Code duplicated, block: B:121:0x0d1c  */
        /* JADX WARN: Code duplicated, block: B:125:0x0e19  */
        /* JADX WARN: Code duplicated, block: B:127:0x0e22  */
        /* JADX WARN: Code duplicated, block: B:132:0x0e7b  */
        public final /* synthetic */ Object invoke(Object obj) throws Throwable {
            int i2;
            Object[] objArr;
            Object[] objArr2;
            Object[] objArr3;
            Context applicationContext;
            Object[] objArr4;
            Object[] objArr5;
            Object objE;
            Object objE2;
            int i3;
            char c2;
            Object[] objArr6 = new Object[1];
            q((byte) (Color.rgb(0, 0, 0) + 16777283), (-1072607538) + (ViewConfiguration.getDoubleTapTimeout() >> 16), 914655179 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), (short) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 68), (-41) - Color.red(0), objArr6);
            String strIntern = ((String) objArr6[0]).intern();
            Object[] objArr7 = new Object[1];
            l(1197713683 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), "蠹\udfee┤盍", "楙鱗ṁꝗ繝戸鐺봦䵞\uf4b4⻂繩窱\u245c\u2e64", (char) ((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 64224), "ኸ掩\ue047淺", objArr7);
            String strIntern2 = ((String) objArr7[0]).intern();
            Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
            char c3 = '\b';
            if (objE3 == null) {
                int iLastIndexOf = 1216 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0');
                int iIndexOf = 18 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0);
                char packedPositionGroup = (char) ExpandableListView.getPackedPositionGroup(0L);
                byte b2 = (byte) 0;
                Object[] objArr8 = new Object[1];
                p((byte) 8, b2, b2, objArr8);
                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(iLastIndexOf, iIndexOf, packedPositionGroup, 1663354293, false, (String) objArr8[0], null);
            }
            long j2 = ((Field) objE3).getLong(null);
            int i4 = 3;
            if (j2 == -1 || j2 + 1885 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                i2 = 2;
                Object[] objArr9 = new Object[1];
                l(Color.alpha(0), "蠹\udfee┤盍", "ᜪ䁁䃱굱毻\uf6ec㰩\ud9bd駱藙\ue01f\ue6fb\uf5c7\ude6d闺\ue51e", (char) (57641 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0)), "▊\uf6ba⧣\ufae1", objArr9);
                Class<?> cls = Class.forName(((String) objArr9[0]).intern());
                Object[] objArr10 = new Object[1];
                q((byte) ((SystemClock.elapsedRealtime() > r9 ? 1 : (SystemClock.elapsedRealtime() == r9 ? 0 : -1)) + 82), (-1089384746) - Color.rgb(0, 0, 0), 914655199 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'), (short) ((-10) - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0)), (-48) - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0), objArr10);
                try {
                    Object[] objArr11 = {Integer.valueOf(((Integer) cls.getMethod(((String) objArr10[0]).intern(), Object.class).invoke(null, this)).intValue()), 0, 209102995};
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(249143945);
                    if (objE4 == null) {
                        int iIndexOf2 = 1216 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
                        int mirror = 'C' - AndroidCharacter.getMirror('0');
                        char c4 = (char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                        byte b3 = (byte) 0;
                        Object[] objArr12 = new Object[1];
                        p((byte) 7, b3, b3, objArr12);
                        String str = (String) objArr12[0];
                        Class cls2 = Integer.TYPE;
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf2, mirror, c4, -1463968880, false, str, new Class[]{cls2, cls2, cls2});
                    }
                    objArr = (Object[]) ((Method) objE4).invoke(null, objArr11);
                    Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
                    if (objE5 == null) {
                        int doubleTapTimeout = 1217 - (ViewConfiguration.getDoubleTapTimeout() >> 16);
                        int i5 = (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 18;
                        char longPressTimeout = (char) (ViewConfiguration.getLongPressTimeout() >> 16);
                        byte length = (byte) $$a.length;
                        byte b4 = (byte) (length - 4);
                        Object[] objArr13 = new Object[1];
                        p(length, b4, b4, objArr13);
                        objE5 = com.assaabloy.mobilekeys.api.internal.e.a(doubleTapTimeout, i5, longPressTimeout, 1662870441, false, (String) objArr13[0], null);
                    }
                    ((Field) objE5).set(null, objArr);
                    try {
                        Long lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        Object objE6 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
                        if (objE6 == null) {
                            int mode = 1217 - View.MeasureSpec.getMode(0);
                            int windowTouchSlop = (ViewConfiguration.getWindowTouchSlop() >> 8) + 19;
                            char cIndexOf = (char) ((-1) - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'));
                            byte b5 = (byte) 0;
                            Object[] objArr14 = new Object[1];
                            p((byte) 8, b5, b5, objArr14);
                            objE6 = com.assaabloy.mobilekeys.api.internal.e.a(mode, windowTouchSlop, cIndexOf, 1663354293, false, (String) objArr14[0], null);
                        }
                        ((Field) objE6).set(null, lValueOf);
                        c3 = '\b';
                    } catch (Exception unused) {
                        throw new RuntimeException();
                    }
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause != null) {
                        throw cause;
                    }
                    throw th2;
                }
            } else {
                Object objE7 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
                if (objE7 == null) {
                    int deadChar = 1217 - KeyEvent.getDeadChar(0, 0);
                    int keyRepeatDelay = 19 - (ViewConfiguration.getKeyRepeatDelay() >> 16);
                    char c5 = (char) ((SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)) - 1);
                    byte length2 = (byte) $$a.length;
                    i2 = 2;
                    byte b10 = (byte) (length2 - 4);
                    c2 = 7;
                    Object[] objArr15 = new Object[1];
                    p(length2, b10, b10, objArr15);
                    objE7 = com.assaabloy.mobilekeys.api.internal.e.a(deadChar, keyRepeatDelay, c5, 1662870441, false, (String) objArr15[0], null);
                } else {
                    i2 = 2;
                    c2 = 7;
                }
                Object[] objArr16 = (Object[]) ((Field) objE7).get(null);
                objArr = new Object[10];
                objArr[4] = new int[]{i};
                objArr[c3] = new int[]{i};
                objArr[9] = new int[1];
                int i10 = ((int[]) objArr16[4])[0];
                int i11 = ((int[]) objArr16[c3])[0];
                String str2 = (String) objArr16[5];
                String str3 = (String) objArr16[3];
                String str4 = (String) objArr16[c2];
                String str5 = (String) objArr16[1];
                String str6 = (String) objArr16[0];
                String str7 = (String) objArr16[6];
                String str8 = (String) objArr16[i2];
                objArr[5] = str2;
                objArr[3] = str3;
                objArr[c2] = str4;
                objArr[1] = str5;
                objArr[0] = str6;
                objArr[6] = str7;
                objArr[i2] = str8;
                int i12 = ~System.identityHashCode(this);
                int i13 = (((-980830982) + (((~((-8995007) | i12)) | 997364033) * (-828))) + ((i12 | (-8995007)) * (-828))) - 932966629;
                int i14 = (i13 << 13) ^ i13;
                int i15 = i14 ^ (i14 >>> 17);
                ((int[]) objArr[9])[0] = i15 ^ (i15 << 5);
                i4 = 3;
            }
            int i16 = ((int[]) objArr[c3])[0];
            int i17 = ((int[]) objArr[4])[0];
            if (i17 != i16) {
                ArrayList arrayList = new ArrayList();
                arrayList.add((String) objArr[5]);
                arrayList.add((String) objArr[3]);
                arrayList.add((String) objArr[7]);
                arrayList.add((String) objArr[1]);
                arrayList.add((String) objArr[0]);
                arrayList.add((String) objArr[6]);
                arrayList.add((String) objArr[2]);
                throw new RuntimeException(String.valueOf(i17));
            }
            Object[] objArr17 = new Object[10];
            objArr17[4] = new int[]{i};
            objArr17[8] = new int[]{i};
            objArr17[9] = new int[1];
            int i18 = ((int[]) objArr[9])[0];
            int i19 = ((int[]) objArr[4])[0];
            int i20 = ((int[]) objArr[8])[0];
            String str9 = (String) objArr[5];
            String str10 = (String) objArr[i4];
            String str11 = (String) objArr[7];
            String str12 = (String) objArr[1];
            String str13 = (String) objArr[0];
            String str14 = (String) objArr[6];
            String str15 = (String) objArr[i2];
            objArr17[5] = str9;
            objArr17[i4] = str10;
            objArr17[7] = str11;
            objArr17[1] = str12;
            objArr17[0] = str13;
            objArr17[6] = str14;
            objArr17[i2] = str15;
            int i21 = (int) Runtime.getRuntime().totalMemory();
            int i22 = (-100226834) + ((i21 | 912795284) * (-50));
            int i23 = ~((-67117189) | i21);
            int i24 = ~i21;
            int i25 = i18 + i22 + ((i23 | (~((-8456555) | i24))) * 50) + (((~(i24 | 912795284)) | (~((-75573743) | i24)) | 8456554) * 50);
            int i26 = (i25 << 13) ^ i25;
            int i27 = i26 ^ (i26 >>> 17);
            ((int[]) objArr17[9])[0] = i27 ^ (i27 << 5);
            Object objE8 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
            if (objE8 == null) {
                int iRgb = (-16776111) - Color.rgb(0, 0, 0);
                int scrollBarFadeDuration = 18 - (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                char cRed = (char) (Color.red(0) + 3186);
                byte b11 = (byte) 0;
                Object[] objArr18 = new Object[1];
                p((byte) 8, b11, b11, objArr18);
                objE8 = com.assaabloy.mobilekeys.api.internal.e.a(iRgb, scrollBarFadeDuration, cRed, -335408735, false, (String) objArr18[0], null);
            }
            long j3 = ((Field) objE8).getLong(null);
            if (j3 == -1 || j3 + 1967 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                Object[] objArr19 = new Object[1];
                l(1 - (SystemClock.uptimeMillis() > r9 ? 1 : (SystemClock.uptimeMillis() == r9 ? 0 : -1)), "蠹\udfee┤盍", "螢\uefcf\ueafc镰痹ﶔ蒗⮢셃跜魥\ueb8c㔑\ue723조懏꯰\ufae8Ͷ㻜축ⶄ憼㙜䈂\ued23", (char) (ExpandableListView.getPackedPositionType(r9) + 33035), "\ua63c桓୕➁", objArr19);
                Class<?> cls3 = Class.forName(((String) objArr19[0]).intern());
                Object[] objArr20 = new Object[1];
                l(Drawable.resolveOpacity(0, 0), "蠹\udfee┤盍", "芥韯滛䩑嫃\uf82f࿓녌⧔롉ꃘ௩峟焻韕\uf40d¸외", (char) (45024 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0)), "뵀씤\ue1ab粯", objArr20);
                Context applicationContext2 = (Context) cls3.getMethod(((String) objArr20[0]).intern(), null).invoke(null, null);
                if (applicationContext2 != null) {
                    if ((applicationContext2 instanceof ContextWrapper) && ((ContextWrapper) applicationContext2).getBaseContext() == null) {
                        o = (m + 13) % 128;
                        applicationContext2 = null;
                    } else {
                        applicationContext2 = applicationContext2.getApplicationContext();
                    }
                }
                Object[] objArr21 = new Object[1];
                l((CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), "蠹\udfee┤盍", "ᜪ䁁䃱굱毻\uf6ec㰩\ud9bd駱藙\ue01f\ue6fb\uf5c7\ude6d闺\ue51e", (char) (57642 - (SystemClock.uptimeMillis() > r9 ? 1 : (SystemClock.uptimeMillis() == r9 ? 0 : -1))), "▊\uf6ba⧣\ufae1", objArr21);
                Class<?> cls4 = Class.forName(((String) objArr21[0]).intern());
                Object[] objArr22 = new Object[1];
                q((byte) (ExpandableListView.getPackedPositionGroup(r9) + 83), (-1072607530) - ((Process.getThreadPriority(0) + 20) >> 6), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 914655200, (short) ((-9) - View.getDefaultSize(0, 0)), (-47) - Gravity.getAbsoluteGravity(0, 0), objArr22);
                int iIntValue = ((Integer) cls4.getMethod(((String) objArr22[0]).intern(), Object.class).invoke(null, this)).intValue();
                try {
                    Object[] objArr23 = new Object[4];
                    objArr23[i4] = 2145080873;
                    objArr23[i2] = 0;
                    objArr23[1] = Integer.valueOf(iIntValue);
                    objArr23[0] = applicationContext2;
                    byte[] bArr = $$d;
                    byte b12 = (byte) (-bArr[33]);
                    byte b13 = bArr[37];
                    Object[] objArr24 = new Object[1];
                    r(b12, (byte) (b13 - 1), b13, objArr24);
                    Class<?> cls5 = Class.forName((String) objArr24[0]);
                    byte b14 = (byte) (bArr[37] - 1);
                    byte b15 = b14;
                    Object[] objArr25 = new Object[1];
                    r(b14, b15, b15, objArr25);
                    String str16 = (String) objArr25[0];
                    Object[] objArr26 = new Object[1];
                    s("쬢㓸㤼ⱞ敡厳쒂✆굦呚\uf2e7＠蔫囚⚨㠩뾟뚢棝䡭㉔䬠贛", (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 1), "ܰ﹑\uf6fd啃", Color.blue(0) + 224864508, "ﲃ木븍䰋", objArr26);
                    Class<?> cls6 = Class.forName((String) objArr26[0]);
                    Class cls7 = Integer.TYPE;
                    objArr2 = (Object[]) cls5.getMethod(str16, cls6, cls7, cls7, cls7).invoke(null, objArr23);
                    if (applicationContext2 != null) {
                        Object objE9 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                        if (objE9 == null) {
                            int i28 = 1106 - (SystemClock.elapsedRealtimeNanos() > r9 ? 1 : (SystemClock.elapsedRealtimeNanos() == r9 ? 0 : -1));
                            int iMyPid = 18 - (Process.myPid() >> 22);
                            char cRed2 = (char) (3186 - Color.red(0));
                            byte b16 = (byte) ($$b & 15);
                            byte b17 = (byte) (b16 - 5);
                            Object[] objArr27 = new Object[1];
                            p(b16, b17, b17, objArr27);
                            objE9 = com.assaabloy.mobilekeys.api.internal.e.a(i28, iMyPid, cRed2, -319531486, false, (String) objArr27[0], null);
                        }
                        ((Field) objE9).set(null, objArr2);
                        try {
                            Long lValueOf2 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                            Object objE10 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                            if (objE10 == null) {
                                int i29 = 1105 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1));
                                int i30 = 19 - (ViewConfiguration.getZoomControlsTimeout() > r9 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == r9 ? 0 : -1));
                                char cLastIndexOf = (char) (3185 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0));
                                byte b18 = (byte) 0;
                                Object[] objArr28 = new Object[1];
                                p((byte) 8, b18, b18, objArr28);
                                objE10 = com.assaabloy.mobilekeys.api.internal.e.a(i29, i30, cLastIndexOf, -335408735, false, (String) objArr28[0], null);
                            }
                            ((Field) objE10).set(null, lValueOf2);
                        } catch (Exception unused2) {
                            throw new RuntimeException();
                        }
                    }
                } catch (Throwable th3) {
                    Throwable cause2 = th3.getCause();
                    if (cause2 != null) {
                        throw cause2;
                    }
                    throw th3;
                }
            } else {
                Object objE11 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                if (objE11 == null) {
                    int scrollBarSize = 1105 - (ViewConfiguration.getScrollBarSize() >> 8);
                    int iKeyCodeFromString = 18 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING);
                    char cKeyCodeFromString = (char) (KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 3186);
                    byte b19 = (byte) ($$b & 15);
                    byte b20 = (byte) (b19 - 5);
                    Object[] objArr29 = new Object[1];
                    p(b19, b20, b20, objArr29);
                    objE11 = com.assaabloy.mobilekeys.api.internal.e.a(scrollBarSize, iKeyCodeFromString, cKeyCodeFromString, -319531486, false, (String) objArr29[0], null);
                }
                Object[] objArr30 = (Object[]) ((Field) objE11).get(null);
                objArr2 = new Object[4];
                objArr2[0] = new int[]{i};
                objArr2[1] = new int[]{i};
                objArr2[i4] = new int[1];
                int i31 = ((int[]) objArr30[0])[0];
                int i32 = ((int[]) objArr30[1])[0];
                objArr2[i2] = (String) objArr30[i2];
                int iIdentityHashCode = System.identityHashCode(this);
                int i33 = (((~((-468811220) | iIdentityHashCode)) | 346027266) * 262) + 1336770726 + (((~((~iIdentityHashCode) | (-468811220))) | 346027266) * 262) + 2145080873;
                int i34 = (i33 << 13) ^ i33;
                int i35 = i34 ^ (i34 >>> 17);
                ((int[]) objArr2[i4])[0] = i35 ^ (i35 << 5);
            }
            if (((int[]) objArr2[0])[0] != ((int[]) objArr2[1])[0]) {
                throw null;
            }
            Object[] objArr31 = new Object[4];
            objArr31[0] = new int[]{i};
            objArr31[1] = new int[]{i};
            objArr31[i4] = new int[1];
            int i36 = ((int[]) objArr2[i4])[0];
            int i37 = ((int[]) objArr2[0])[0];
            int i38 = ((int[]) objArr2[1])[0];
            objArr31[i2] = (String) objArr2[i2];
            int iIdentityHashCode2 = System.identityHashCode(this);
            int i39 = ~iIdentityHashCode2;
            int i40 = i36 + 1988239183 + (((~((-948813928) | i39)) | (~(iIdentityHashCode2 | (-221100483)))) * 333) + (((~(iIdentityHashCode2 | (-948813928))) | (~(i39 | (-221100483)))) * 333);
            int i41 = (i40 << 13) ^ i40;
            int i42 = i41 ^ (i41 >>> 17);
            ((int[]) objArr31[i4])[0] = i42 ^ (i42 << 5);
            Object objE12 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
            if (objE12 == null) {
                int iLastIndexOf2 = 1104 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0);
                int modifierMetaStateMask = ((byte) KeyEvent.getModifierMetaStateMask()) + 19;
                char cArgb = (char) (3186 - Color.argb(0, 0, 0, 0));
                byte b21 = (byte) 0;
                Object[] objArr32 = new Object[1];
                p((byte) 6, b21, b21, objArr32);
                objE12 = com.assaabloy.mobilekeys.api.internal.e.a(iLastIndexOf2, modifierMetaStateMask, cArgb, -320442717, false, (String) objArr32[0], null);
            }
            long j4 = ((Field) objE12).getLong(null);
            if (j4 == -1 || j4 + 1983 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                Object[] objArr33 = new Object[1];
                l(ViewConfiguration.getMaximumDrawingCacheSize() >> 24, "蠹\udfee┤盍", "ᜪ䁁䃱굱毻\uf6ec㰩\ud9bd駱藙\ue01f\ue6fb\uf5c7\ude6d闺\ue51e", (char) (57641 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING)), "▊\uf6ba⧣\ufae1", objArr33);
                Class<?> cls8 = Class.forName(((String) objArr33[0]).intern());
                Object[] objArr34 = new Object[1];
                q((byte) (84 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) - 1072607529, ExpandableListView.getPackedPositionGroup(r9) + 914655200, (short) ((ViewConfiguration.getJumpTapTimeout() >> 16) - 9), (ViewConfiguration.getTapTimeout() >> 16) - 47, objArr34);
                int iIntValue2 = ((Integer) cls8.getMethod(((String) objArr34[0]).intern(), Object.class).invoke(null, this)).intValue();
                Object[] objArr35 = new Object[i2];
                objArr35[1] = -129323652;
                objArr35[0] = Integer.valueOf(iIntValue2);
                Object[] objArr36 = new Object[1];
                q((byte) (87 - (ViewConfiguration.getPressedStateDuration() >> 16)), (ViewConfiguration.getDoubleTapTimeout() >> 16) - 1072607536, 914655215 - ((Process.getThreadPriority(0) + 20) >> 6), (short) ((ViewConfiguration.getScrollBarSize() >> 8) + 80), View.MeasureSpec.getMode(0) + 7, objArr36);
                Class<?> cls9 = Class.forName(((String) objArr36[0]).intern());
                byte b22 = $$d[37];
                byte b23 = (byte) (b22 - 1);
                byte b24 = b22;
                Object[] objArr37 = new Object[1];
                r(b23, b24, (byte) (b24 - 1), objArr37);
                String str17 = (String) objArr37[0];
                Class cls10 = Integer.TYPE;
                objArr3 = (Object[]) cls9.getMethod(str17, cls10, cls10).invoke(null, objArr35);
                Object objE13 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                if (objE13 == null) {
                    int packedPositionType = 1105 - ExpandableListView.getPackedPositionType(r9);
                    int gidForName = 17 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING);
                    char cIndexOf2 = (char) (3186 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0));
                    byte b25 = (byte) 0;
                    byte b26 = b25;
                    Object[] objArr38 = new Object[1];
                    p(b25, b26, b26, objArr38);
                    objE13 = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionType, gidForName, cIndexOf2, -323822119, false, (String) objArr38[0], null);
                }
                ((Field) objE13).set(null, objArr3);
                try {
                    Long lValueOf3 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    Object objE14 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                    if (objE14 == null) {
                        int i43 = (SystemClock.elapsedRealtime() > r9 ? 1 : (SystemClock.elapsedRealtime() == r9 ? 0 : -1)) + 1104;
                        int mode2 = View.MeasureSpec.getMode(0) + 18;
                        char cResolveSizeAndState = (char) (View.resolveSizeAndState(0, 0, 0) + 3186);
                        byte b27 = (byte) 0;
                        Object[] objArr39 = new Object[1];
                        p((byte) 6, b27, b27, objArr39);
                        objE14 = com.assaabloy.mobilekeys.api.internal.e.a(i43, mode2, cResolveSizeAndState, -320442717, false, (String) objArr39[0], null);
                    }
                    ((Field) objE14).set(null, lValueOf3);
                } catch (Exception unused3) {
                    throw new RuntimeException();
                }
            } else {
                o = (m + 55) % 128;
                Object objE15 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                if (objE15 == null) {
                    int keyRepeatTimeout = (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 1105;
                    int offsetBefore = TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 18;
                    char cRed3 = (char) (3186 - Color.red(0));
                    byte b28 = (byte) 0;
                    byte b29 = b28;
                    Object[] objArr40 = new Object[1];
                    p(b28, b29, b29, objArr40);
                    objE15 = com.assaabloy.mobilekeys.api.internal.e.a(keyRepeatTimeout, offsetBefore, cRed3, -323822119, false, (String) objArr40[0], null);
                }
                Object[] objArr41 = (Object[]) ((Field) objE15).get(null);
                objArr3 = new Object[4];
                objArr3[0] = new int[]{i};
                objArr3[1] = new int[]{i};
                objArr3[i4] = new int[1];
                int i44 = ((int[]) objArr41[0])[0];
                int i45 = ((int[]) objArr41[1])[0];
                objArr3[i2] = (String) objArr41[i2];
                int iMyPid2 = Process.myPid();
                int i46 = ((2022844658 + (((~((-500736786) | iMyPid2)) | 226976659) * (-366))) + (((~(iMyPid2 | (-274235393))) | 475266) * 366)) - 129323652;
                int i47 = (i46 << 13) ^ i46;
                int i48 = i47 ^ (i47 >>> 17);
                ((int[]) objArr3[i4])[0] = i48 ^ (i48 << 5);
            }
            int i49 = ((int[]) objArr3[1])[0];
            int i50 = ((int[]) objArr3[0])[0];
            if (i50 == i49) {
                Object[] objArr42 = new Object[4];
                objArr42[0] = new int[]{i};
                objArr42[1] = new int[]{i};
                objArr42[i4] = new int[1];
                int i51 = ((int[]) objArr3[i4])[0];
                int i52 = ((int[]) objArr3[0])[0];
                int i53 = ((int[]) objArr3[1])[0];
                objArr42[2] = (String) objArr3[2];
                int iIdentityHashCode3 = System.identityHashCode(this);
                int i54 = ~iIdentityHashCode3;
                int i55 = i51 + (-878640316) + ((~(978857723 | i54)) * (-560)) + ((~(iIdentityHashCode3 | 1056452351)) * (-560)) + (((~((-251144279) | i54)) | 173549650) * 560);
                int i56 = (i55 << 13) ^ i55;
                int i57 = i56 ^ (i56 >>> 17);
                ((int[]) objArr42[i4])[0] = i57 ^ (i57 << 5);
            } else {
                new ArrayList().add((String) objArr3[2]);
                int[] iArr = new int[i50];
                int i58 = i50 - 1;
                iArr[i58] = 1;
                Toast.makeText((Context) null, iArr[((i50 * i58) % 2) - 1], 1).show();
                Object[] objArr43 = new Object[4];
                objArr43[0] = new int[]{i};
                objArr43[1] = new int[]{i};
                objArr43[i4] = new int[1];
                int i59 = ((int[]) objArr3[i4])[0];
                int i60 = ((int[]) objArr3[0])[0];
                int i61 = ((int[]) objArr3[1])[0];
                objArr43[2] = (String) objArr3[2];
                int iMyUid = Process.myUid();
                int i62 = 1165417060 + (((~((-747172524) | iMyUid)) | 746590889 | (~(19459078 | iMyUid))) * (-880));
                int i63 = (~((-747172524) | (~iMyUid))) | (-19459079);
                int i64 = ~(iMyUid | 747172523);
                int i65 = i59 + i62 + ((i63 | i64) * (-880)) + (i64 * 880);
                int i66 = (i65 << 13) ^ i65;
                int i67 = i66 ^ (i66 >>> 17);
                ((int[]) objArr43[i4])[0] = i67 ^ (i67 << 5);
            }
            Object objE16 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
            if (objE16 == null) {
                int modifierMetaStateMask2 = 1104 - ((byte) KeyEvent.getModifierMetaStateMask());
                int size = 18 - View.MeasureSpec.getSize(0);
                char capsMode = (char) (TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 3186);
                byte b30 = (byte) 0;
                Object[] objArr44 = new Object[1];
                p((byte) 7, b30, b30, objArr44);
                objE16 = com.assaabloy.mobilekeys.api.internal.e.a(modifierMetaStateMask2, size, capsMode, -334464736, false, (String) objArr44[0], null);
            }
            long j5 = ((Field) objE16).getLong(null);
            if (j5 != -1) {
                int i68 = m + 1;
                o = i68 % 128;
                if (i68 % 2 == 0 ? j5 + 1925 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue() : j5 % 1925 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, new Object[1])).longValue()) {
                    Object[] objArr45 = new Object[1];
                    l(ViewConfiguration.getScrollDefaultDelay() >> 16, "蠹\udfee┤盍", "螢\uefcf\ueafc镰痹ﶔ蒗⮢셃跜魥\ueb8c㔑\ue723조懏꯰\ufae8Ͷ㻜축ⶄ憼㙜䈂\ued23", (char) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 33035), "\ua63c桓୕➁", objArr45);
                    Class<?> cls11 = Class.forName(((String) objArr45[0]).intern());
                    Object[] objArr46 = new Object[1];
                    l(View.MeasureSpec.getSize(0), "蠹\udfee┤盍", "芥韯滛䩑嫃\uf82f࿓녌⧔롉ꃘ௩峟焻韕\uf40d¸외", (char) ((CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 45025), "뵀씤\ue1ab粯", objArr46);
                    applicationContext = (Context) cls11.getMethod(((String) objArr46[0]).intern(), null).invoke(null, null);
                    if (applicationContext != null) {
                        i3 = m + 59;
                        o = i3 % 128;
                        if (i3 % 2 == 0) {
                            throw null;
                        }
                        if ((applicationContext instanceof ContextWrapper) || ((ContextWrapper) applicationContext).getBaseContext() != null) {
                            applicationContext = applicationContext.getApplicationContext();
                            o = (m + 51) % 128;
                        } else {
                            applicationContext = null;
                        }
                    }
                    Object[] objArr47 = new Object[1];
                    l((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), "蠹\udfee┤盍", "ᜪ䁁䃱굱毻\uf6ec㰩\ud9bd駱藙\ue01f\ue6fb\uf5c7\ude6d闺\ue51e", (char) ((ViewConfiguration.getWindowTouchSlop() >> 8) + 57641), "▊\uf6ba⧣\ufae1", objArr47);
                    Class<?> cls12 = Class.forName(((String) objArr47[0]).intern());
                    Object[] objArr48 = new Object[1];
                    q((byte) ((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 83), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) - 1072607530, View.MeasureSpec.makeMeasureSpec(0, 0) + 914655200, (short) ((-9) - Color.red(0)), (ViewConfiguration.getPressedStateDuration() >> 16) - 47, objArr48);
                    int iIntValue3 = ((Integer) cls12.getMethod(((String) objArr48[0]).intern(), Object.class).invoke(null, this)).intValue();
                    Object[] objArr49 = new Object[i4];
                    objArr49[2] = -1903912329;
                    objArr49[1] = Integer.valueOf(iIntValue3);
                    objArr49[0] = applicationContext;
                    byte[] bArr2 = $$d;
                    byte b31 = (byte) (-bArr2[18]);
                    byte b32 = (byte) (b31 - 5);
                    Object[] objArr50 = new Object[1];
                    r(b31, b32, b32, objArr50);
                    Class<?> cls13 = Class.forName((String) objArr50[0]);
                    byte b33 = (byte) (bArr2[37] - 1);
                    byte b34 = b33;
                    Object[] objArr51 = new Object[1];
                    r(b33, b34, b34, objArr51);
                    String str18 = (String) objArr51[0];
                    char mode3 = (char) View.MeasureSpec.getMode(0);
                    int packedPositionType2 = 224864508 - ExpandableListView.getPackedPositionType(r9);
                    Object[] objArr52 = new Object[1];
                    s("쬢㓸㤼ⱞ敡厳쒂✆굦呚\uf2e7＠蔫囚⚨㠩뾟뚢棝䡭㉔䬠贛", mode3, "ܰ﹑\uf6fd啃", packedPositionType2, "ﲃ木븍䰋", objArr52);
                    Class<?> cls14 = Class.forName((String) objArr52[0]);
                    Class cls15 = Integer.TYPE;
                    objArr4 = (Object[]) cls13.getMethod(str18, cls14, cls15, cls15).invoke(null, objArr49);
                    if (applicationContext != null) {
                        objE = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                        if (objE == null) {
                            int packedPositionChild = 1104 - ExpandableListView.getPackedPositionChild(r9);
                            int iMyPid3 = (Process.myPid() >> 22) + 18;
                            char fadingEdgeLength = (char) (3186 - (ViewConfiguration.getFadingEdgeLength() >> 16));
                            byte length3 = (byte) $$a.length;
                            byte b35 = (byte) (length3 - 4);
                            Object[] objArr53 = new Object[1];
                            p(length3, b35, b35, objArr53);
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionChild, iMyPid3, fadingEdgeLength, -319111259, false, (String) objArr53[0], null);
                        }
                        ((Field) objE).set(null, objArr4);
                        try {
                            Long lValueOf4 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                            if (objE2 == null) {
                                int iIndexOf3 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 1105;
                                int offsetAfter = 18 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0);
                                char cResolveOpacity = (char) (3186 - Drawable.resolveOpacity(0, 0));
                                byte b36 = (byte) 0;
                                Object[] objArr54 = new Object[1];
                                p((byte) 7, b36, b36, objArr54);
                                objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf3, offsetAfter, cResolveOpacity, -334464736, false, (String) objArr54[0], null);
                            }
                            ((Field) objE2).set(null, lValueOf4);
                        } catch (Exception unused4) {
                            throw new RuntimeException();
                        }
                    }
                    objArr5 = objArr4;
                } else {
                    Object objE17 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                    if (objE17 == null) {
                        int iGreen = 1105 - Color.green(0);
                        int iLastIndexOf3 = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 19;
                        char mode4 = (char) (3186 - View.MeasureSpec.getMode(0));
                        byte length4 = (byte) $$a.length;
                        byte b37 = (byte) (length4 - 4);
                        Object[] objArr55 = new Object[1];
                        p(length4, b37, b37, objArr55);
                        objE17 = com.assaabloy.mobilekeys.api.internal.e.a(iGreen, iLastIndexOf3, mode4, -319111259, false, (String) objArr55[0], null);
                    }
                    Object[] objArr56 = (Object[]) ((Field) objE17).get(null);
                    objArr5 = new Object[4];
                    objArr5[0] = new int[]{i};
                    objArr5[1] = new int[]{i};
                    objArr5[i4] = new int[1];
                    int i69 = ((int[]) objArr56[0])[0];
                    int i70 = ((int[]) objArr56[1])[0];
                    objArr5[2] = (String) objArr56[2];
                    int id = (int) Thread.currentThread().getId();
                    int i71 = ~id;
                    int i72 = (((295076880 + (((~((-643499335) | i71)) | (~((-84214111) | i71))) * (-867))) + ((((~((-643499335) | id)) | 67174726) | (~((-84214111) | id))) * (-1734))) + (((~(id | (-17039385))) | ((~(i71 | (-67174727))) | (~((-576324609) | id)))) * 867)) - 1903912329;
                    int i73 = (i72 << 13) ^ i72;
                    int i74 = i73 ^ (i73 >>> 17);
                    ((int[]) objArr5[i4])[0] = i74 ^ (i74 << 5);
                }
            } else {
                Object[] objArr410 = new Object[1];
                l(ViewConfiguration.getScrollDefaultDelay() >> 16, "蠹\udfee┤盍", "螢\uefcf\ueafc镰痹ﶔ蒗⮢셃跜魥\ueb8c㔑\ue723조懏꯰\ufae8Ͷ㻜축ⶄ憼㙜䈂\ued23", (char) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 33035), "\ua63c桓୕➁", objArr410);
                Class<?> cls16 = Class.forName(((String) objArr410[0]).intern());
                Object[] objArr411 = new Object[1];
                l(View.MeasureSpec.getSize(0), "蠹\udfee┤盍", "芥韯滛䩑嫃\uf82f࿓녌⧔롉ꃘ௩峟焻韕\uf40d¸외", (char) ((CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 45025), "뵀씤\ue1ab粯", objArr411);
                applicationContext = (Context) cls16.getMethod(((String) objArr411[0]).intern(), null).invoke(null, null);
                if (applicationContext != null) {
                    i3 = m + 59;
                    o = i3 % 128;
                    if (i3 % 2 == 0) {
                        throw null;
                    }
                    if (applicationContext instanceof ContextWrapper) {
                        applicationContext = applicationContext.getApplicationContext();
                        o = (m + 51) % 128;
                    } else {
                        applicationContext = applicationContext.getApplicationContext();
                        o = (m + 51) % 128;
                    }
                }
                Object[] objArr412 = new Object[1];
                l((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), "蠹\udfee┤盍", "ᜪ䁁䃱굱毻\uf6ec㰩\ud9bd駱藙\ue01f\ue6fb\uf5c7\ude6d闺\ue51e", (char) ((ViewConfiguration.getWindowTouchSlop() >> 8) + 57641), "▊\uf6ba⧣\ufae1", objArr412);
                Class<?> cls17 = Class.forName(((String) objArr412[0]).intern());
                Object[] objArr413 = new Object[1];
                q((byte) ((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 83), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) - 1072607530, View.MeasureSpec.makeMeasureSpec(0, 0) + 914655200, (short) ((-9) - Color.red(0)), (ViewConfiguration.getPressedStateDuration() >> 16) - 47, objArr413);
                int iIntValue4 = ((Integer) cls17.getMethod(((String) objArr413[0]).intern(), Object.class).invoke(null, this)).intValue();
                Object[] objArr414 = new Object[i4];
                objArr414[2] = -1903912329;
                objArr414[1] = Integer.valueOf(iIntValue4);
                objArr414[0] = applicationContext;
                byte[] bArr3 = $$d;
                byte b38 = (byte) (-bArr3[18]);
                byte b39 = (byte) (b38 - 5);
                Object[] objArr57 = new Object[1];
                r(b38, b39, b39, objArr57);
                Class<?> cls18 = Class.forName((String) objArr57[0]);
                byte b310 = (byte) (bArr3[37] - 1);
                byte b311 = b310;
                Object[] objArr58 = new Object[1];
                r(b310, b311, b311, objArr58);
                String str19 = (String) objArr58[0];
                char mode5 = (char) View.MeasureSpec.getMode(0);
                int packedPositionType3 = 224864508 - ExpandableListView.getPackedPositionType(r9);
                Object[] objArr59 = new Object[1];
                s("쬢㓸㤼ⱞ敡厳쒂✆굦呚\uf2e7＠蔫囚⚨㠩뾟뚢棝䡭㉔䬠贛", mode5, "ܰ﹑\uf6fd啃", packedPositionType3, "ﲃ木븍䰋", objArr59);
                Class<?> cls19 = Class.forName((String) objArr59[0]);
                Class cls110 = Integer.TYPE;
                objArr4 = (Object[]) cls18.getMethod(str19, cls19, cls110, cls110).invoke(null, objArr414);
                if (applicationContext != null) {
                    objE = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                    if (objE == null) {
                        int packedPositionChild2 = 1104 - ExpandableListView.getPackedPositionChild(r9);
                        int iMyPid4 = (Process.myPid() >> 22) + 18;
                        char fadingEdgeLength2 = (char) (3186 - (ViewConfiguration.getFadingEdgeLength() >> 16));
                        byte length5 = (byte) $$a.length;
                        byte b312 = (byte) (length5 - 4);
                        Object[] objArr510 = new Object[1];
                        p(length5, b312, b312, objArr510);
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionChild2, iMyPid4, fadingEdgeLength2, -319111259, false, (String) objArr510[0], null);
                    }
                    ((Field) objE).set(null, objArr4);
                    Long lValueOf5 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                    if (objE2 == null) {
                        int iIndexOf4 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 1105;
                        int offsetAfter2 = 18 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0);
                        char cResolveOpacity2 = (char) (3186 - Drawable.resolveOpacity(0, 0));
                        byte b313 = (byte) 0;
                        Object[] objArr511 = new Object[1];
                        p((byte) 7, b313, b313, objArr511);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf4, offsetAfter2, cResolveOpacity2, -334464736, false, (String) objArr511[0], null);
                    }
                    ((Field) objE2).set(null, lValueOf5);
                }
                objArr5 = objArr4;
            }
            int i75 = ((int[]) objArr5[1])[0];
            int i76 = ((int[]) objArr5[0])[0];
            if (i76 == i75) {
                Object[] objArr60 = {new int[]{i}, new int[]{i}, str, new int[1]};
                int i77 = ((int[]) objArr5[3])[0];
                int i78 = ((int[]) objArr5[0])[0];
                int i79 = ((int[]) objArr5[1])[0];
                String str20 = (String) objArr5[2];
                int iIdentityHashCode4 = System.identityHashCode(this);
                int i80 = 1165417060 + (((~((-731830427) | iIdentityHashCode4)) | 729810954 | (~(4116981 | iIdentityHashCode4))) * (-880));
                int i81 = (~((-731830427) | (~iIdentityHashCode4))) | (-4116982);
                int i82 = ~(iIdentityHashCode4 | 731830426);
                int i83 = i77 + i80 + ((i81 | i82) * (-880)) + (i82 * 880);
                int i84 = (i83 << 13) ^ i83;
                int i85 = i84 ^ (i84 >>> 17);
                ((int[]) objArr60[3])[0] = i85 ^ (i85 << 5);
            } else {
                int[] iArr2 = new int[i76];
                int i86 = i76 - 1;
                iArr2[i86] = 1;
                Toast.makeText((Context) null, iArr2[((i76 * i86) % 2) - 1], 1).show();
                Object[] objArr61 = {new int[]{i}, new int[]{i}, str, new int[1]};
                int i87 = ((int[]) objArr5[3])[0];
                int i88 = ((int[]) objArr5[0])[0];
                int i89 = ((int[]) objArr5[1])[0];
                String str21 = (String) objArr5[2];
                int priority = Thread.currentThread().getPriority();
                int i90 = ~priority;
                int i91 = i87 + 2125678492 + ((priority | 678965502) * 140) + (((~(678965502 | i90)) | 42452224) * (-280)) + (((~(priority | (-42452225))) | (~(48747942 | i90)) | 672669784) * 140);
                int i92 = (i91 << 13) ^ i91;
                int i93 = i92 ^ (i92 >>> 17);
                ((int[]) objArr61[3])[0] = i93 ^ (i93 << 5);
            }
            d((com.assaabloy.mobilekeys.api.internal.f.a) obj);
            return Unit.INSTANCE;
        }

        static void d() {
            i = -1369141141286131017L;
            k = 739601799;
            n = (char) 28039;
        }
    }
}
