package com.assaabloy.mobilekeys.api.ble.b.e;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.ble.b.a.d;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.o;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class b {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;

    @NotNull
    private static final String a;

    @NotNull
    private static final String c;

    @NotNull
    private static final String e;
    private static int f;
    private static char[] g;
    private static int h;

    @NotNull
    private static final String i;
    private static long j;
    private static int l;
    private static int o;

    @NotNull
    private final Log4KeysLogger b;

    @NotNull
    private final Set<Function3<String, String, String, Boolean>> d;

    public static final class e {
        private e() {
        }

        public /* synthetic */ e(byte b) {
            this();
        }
    }

    private static String $$c(int i2, short s, byte b) {
        int i3 = b * 2;
        byte[] bArr = $$a;
        int i4 = 111 - s;
        int i5 = 4 - (i2 * 3);
        byte[] bArr2 = new byte[i3 + 1];
        int i10 = -1;
        if (bArr == null) {
            i4 = (-i5) + i4;
            i5++;
            bArr = bArr;
            i10 = -1;
        }
        while (true) {
            int i11 = i10 + 1;
            bArr2[i11] = (byte) i4;
            if (i11 == i3) {
                return new String(bArr2, 0);
            }
            int i12 = i4;
            byte[] bArr3 = bArr;
            i4 = (-bArr[i5]) + i12;
            i5++;
            bArr = bArr3;
            i10 = i11;
        }
    }

    static {
        String lowerCase;
        String lowerCase2;
        init$0();
        $10 = 0;
        $11 = 1;
        l = 0;
        o = 1;
        h = 0;
        f = 1;
        d();
        new e((byte) 0);
        Object[] objArr = new Object[1];
        k(TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 8, (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 1), 144 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), objArr);
        String strIntern = ((String) objArr[0]).intern();
        c = strIntern;
        String str = Build.MANUFACTURER;
        if (str != null) {
            Intrinsics.checkNotNullExpressionValue(str, ResidentOffersDataFactory.EMPTY_STRING);
            lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, ResidentOffersDataFactory.EMPTY_STRING);
        } else {
            lowerCase = strIntern;
        }
        a = lowerCase;
        String str2 = Build.PRODUCT;
        if (str2 != null) {
            int i2 = o + 49;
            l = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullExpressionValue(str2, ResidentOffersDataFactory.EMPTY_STRING);
                lowerCase2 = str2.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, ResidentOffersDataFactory.EMPTY_STRING);
                int i3 = 5 / 0;
            } else {
                Intrinsics.checkNotNullExpressionValue(str2, ResidentOffersDataFactory.EMPTY_STRING);
                lowerCase2 = str2.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, ResidentOffersDataFactory.EMPTY_STRING);
            }
        } else {
            lowerCase2 = strIntern;
        }
        e = lowerCase2;
        String str3 = Build.MODEL;
        if (str3 != null) {
            l = (o + 125) % 128;
            Intrinsics.checkNotNullExpressionValue(str3, ResidentOffersDataFactory.EMPTY_STRING);
            strIntern = str3.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(strIntern, ResidentOffersDataFactory.EMPTY_STRING);
        }
        i = strIntern;
        int i4 = o + 103;
        l = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @JvmOverloads
    private b(@NotNull Set<? extends Function3<? super String, ? super String, ? super String, Boolean>> set) throws Throwable {
        Intrinsics.checkNotNullParameter(set, ResidentOffersDataFactory.EMPTY_STRING);
        this.d = set;
        try {
            Object[] objArr = {b.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            Log4KeysLogger log4KeysLogger = (Log4KeysLogger) ((Method) (objE == null ? com.assaabloy.mobilekeys.api.internal.e.a(ExpandableListView.getPackedPositionChild(0L) + 705, View.resolveSize(0, 0) + 42, (char) (ExpandableListView.getPackedPositionChild(0L) + 4771), -1006623861, false, "b", new Class[]{Class.class}) : objE)).invoke(null, objArr);
            this.b = log4KeysLogger;
            Object[] objArr2 = new Object[1];
            k(16 - (ViewConfiguration.getFadingEdgeLength() >> 16), (char) (Color.blue(0) + 40626), TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0), objArr2);
            log4KeysLogger.debug(((String) objArr2[0]).intern(), a, e);
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    static void d() {
        g = new char[]{27171, 49858, 15251, 36941, 51456, 8641, 40626, 63291, 11310, 34025, 65005, 10888, 33604, 63583, 20702, 35222, 62592, 23658, 42273, 3839, 22462, 49022, 19, 27072, 45724, 6747, 25439, 46129, 7673, 26276, 52856, 5931, 30922, 49553, 10582, 29265, 56264, 11401, 30133, 56680, 9767, 36848, 53432, 14424, 33099, 60107, 13208, 39755, 60451, 13630, 40690, 59377, 20320, 36896, 63879, 17042, 43598, 62287, 17567, 44512, 63149, 24185, 42802, 2283, 20931, 47430, 512, 27615, 48277, 1112, 28004, 46653, 8182, 24753, 60652, 17414, 48461, 5779, 20434, 42770, 6271, 29100, 43760, 567, 31539, 44125, 1429, 32456, 54804, 3911, 24742, 55805, 12602, 27197, 50084, 13541, 28121, 50436, 15947, 38812, 51412, 8244, 39207, 62119, 11252, 33575, 62543, 11602, 34462, 65437, 22284, 34892, 57835, 23294, 45602, 60195, 23795, 46479, 61122, 17927, 48980, 4231, 18922, 41321, 6752, 29618, 42233, 7231, 29966, 44614, 1931, 30940, 53271, 2349, 25327, 56293, 13118, 25715, 56654, 13980, 28623, 50953, 14366, 62637, 23658, 42299, 3761, 22440, 49016, 19};
        j = -7683069203112764411L;
    }

    static void init$0() {
        $$a = new byte[]{73, -52, -54, SeosApduFactory.INS_SELECT_ADF};
        $$b = 94;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x016e  */
    /* JADX WARN: Code duplicated, block: B:37:0x016f  */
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
            try {
                Object[] objArr2 = {Integer.valueOf(g[i3 + i5])};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-862709795);
                Class cls = Integer.TYPE;
                if (objE == null) {
                    byte b = (byte) 0;
                    i4 = -171558535;
                    byte b2 = (byte) (b + 1);
                    c3 = 1;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(1217 - Drawable.resolveOpacity(0, 0), 19 - (Process.myPid() >> 22), (char) View.getDefaultSize(0, 0), 1794125508, false, $$c(b, b2, (byte) (b2 - 1)), new Class[]{cls});
                } else {
                    i4 = -171558535;
                    c3 = 1;
                }
                Long l2 = (Long) ((Method) objE).invoke(null, objArr2);
                l2.longValue();
                long j2 = i5;
                long j3 = j;
                Object[] objArr3 = new Object[4];
                objArr3[3] = Integer.valueOf(c2);
                objArr3[2] = Long.valueOf(j3);
                objArr3[c3] = Long.valueOf(j2);
                objArr3[0] = l2;
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1318219869);
                if (objE2 == null) {
                    int i10 = (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 2098;
                    int iBlue = 19 - Color.blue(0);
                    char c4 = (char) (60985 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)));
                    byte b3 = (byte) 0;
                    byte b4 = b3;
                    String str$$c = $$c(b3, b4, b4);
                    Class cls2 = Long.TYPE;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(i10, iBlue, c4, -386512572, false, str$$c, new Class[]{cls2, cls2, cls2, cls});
                }
                jArr[i5] = ((Long) ((Method) objE2).invoke(null, objArr3)).longValue();
                Object[] objArr4 = new Object[2];
                objArr4[c3] = oVar;
                objArr4[0] = oVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(i4);
                if (objE3 == null) {
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(2387 - (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)), 17 - View.resolveSize(0, 0), (char) (4679 - Color.red(0)), 1403125856, false, "m", new Class[]{Object.class, Object.class});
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
        while (true) {
            int i11 = oVar.a;
            if (i11 >= i2) {
                objArr[0] = new String(cArr);
                return;
            }
            $11 = ($10 + 113) % 128;
            cArr[i11] = (char) jArr[i11];
            Object[] objArr5 = {oVar, oVar};
            Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
            if (objE4 == null) {
                objE4 = com.assaabloy.mobilekeys.api.internal.e.a(2386 - (ViewConfiguration.getDoubleTapTimeout() >> 16), 17 - (ViewConfiguration.getScrollDefaultDelay() >> 16), (char) (4679 - KeyEvent.getDeadChar(0, 0)), 1403125856, false, "m", new Class[]{Object.class, Object.class});
            }
            ((Method) objE4).invoke(null, objArr5);
            $11 = ($10 + 103) % 128;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:17:? A[LOOP:0: B:7:0x0027->B:17:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:6:0x001b  */
    /* JADX WARN: Code duplicated, block: B:9:0x002d  */
    @NotNull
    public final d.a c() throws Throwable {
        Iterator<T> it;
        Function3 function3;
        String str;
        String str2;
        String str3;
        Set<Function3<String, String, String, Boolean>> set = this.d;
        if (set instanceof Collection) {
            f = (h + 53) % 128;
            if (!set.isEmpty()) {
                it = set.iterator();
                h = (f + 79) % 128;
                while (it.hasNext()) {
                    f = (h + 31) % 128;
                    function3 = (Function3) it.next();
                    str = a;
                    str2 = i;
                    str3 = e;
                    if (((Boolean) function3.invoke(str, str2, str3)).booleanValue()) {
                        Log4KeysLogger log4KeysLogger = this.b;
                        Object[] objArr = new Object[1];
                        k(Color.argb(0, 0, 0, 0) + 58, (char) Color.blue(0), (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 16, objArr);
                        log4KeysLogger.debug(((String) objArr[0]).intern(), str, str2, str3);
                        return d.a.c;
                    }
                }
            }
        } else {
            it = set.iterator();
            h = (f + 79) % 128;
            while (it.hasNext()) {
                f = (h + 31) % 128;
                function3 = (Function3) it.next();
                str = a;
                str2 = i;
                str3 = e;
                if (((Boolean) function3.invoke(str, str2, str3)).booleanValue()) {
                    Log4KeysLogger log4KeysLogger2 = this.b;
                    Object[] objArr2 = new Object[1];
                    k(Color.argb(0, 0, 0, 0) + 58, (char) Color.blue(0), (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 16, objArr2);
                    log4KeysLogger2.debug(((String) objArr2[0]).intern(), str, str2, str3);
                    return d.a.c;
                }
            }
        }
        Log4KeysLogger log4KeysLogger3 = this.b;
        Object[] objArr3 = new Object[1];
        k(Color.green(0) + 69, (char) (6252 - (ViewConfiguration.getScrollDefaultDelay() >> 16)), 74 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), objArr3);
        log4KeysLogger3.debug(((String) objArr3[0]).intern(), a, i, e);
        return d.a.b;
    }

    public /* synthetic */ b(byte b) {
        this((Set<? extends Function3<? super String, ? super String, ? super String, Boolean>>) SetsKt.setOf(AnonymousClass4.d));
    }

    @JvmOverloads
    public b() {
        this((byte) 0);
    }
}
