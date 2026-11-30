package com.assaabloy.mobilekeys.api.analytics.c.h;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.o;
import com.e.b.s;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
@SuppressLint({"ApplySharedPref"})
@Instrumented
public final class c implements a {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static char[] f;
    private static long i;
    private static char[] j;
    private static int n;
    private static int o;

    @NotNull
    private final Context a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;

    @NotNull
    private final String d;

    @NotNull
    private final String e;

    @NotNull
    private final Lazy g;

    @NotNull
    private final String h;

    /* JADX INFO: renamed from: com.assaabloy.mobilekeys.api.analytics.c.h.c$c, reason: collision with other inner class name */
    static final class C0084c extends Lambda implements Function0<SharedPreferences> {
        C0084c() {
            super(0);
        }

        public final /* synthetic */ Object invoke() {
            c cVar = c.this;
            int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
            return c.c(cVar, (Context) c.b(-1800531049, Thread.currentThread().getPriority(), new Object[]{cVar}, 1800531050, iElapsedRealtime, (int) SystemClock.uptimeMillis(), Thread.activeCount()));
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(byte r6, int r7, short r8) {
        /*
            byte[] r0 = com.assaabloy.mobilekeys.api.analytics.c.h.c.$$a
            int r8 = r8 + 4
            int r7 = r7 + 110
            int r6 = r6 * 3
            int r1 = r6 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L13
            r3 = r0
            r4 = r2
            r0 = r8
            goto L2a
        L13:
            r3 = r2
        L14:
            int r8 = r8 + 1
            byte r4 = (byte) r7
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r6) goto L23
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L23:
            r3 = r0[r8]
            r5 = r8
            r8 = r7
            r7 = r3
            r3 = r0
            r0 = r5
        L2a:
            int r7 = -r7
            int r7 = r7 + r8
            r8 = r0
            r0 = r3
            r3 = r4
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.analytics.c.h.c.$$c(byte, int, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        n = 0;
        o = 1;
        f = new char[]{31651, 31575, 31582, 31563, 31556, 31583, 31583, 31579, 31555, 31563, 31561, 31555, 31684, 31636, 31641, 31643, 31640, 31643, 31646, 31619, 31646, 31638, 31636};
        j = new char[]{62640, 59435, 52617, 41329, 34501, 31629, 24349, 15610, 4164, 62774, 60036, 52750, 41963, 34643, 25648, 22915, 63853, 58861, 49230, 44203, 35593, 30295, 21202, 12580, 7572, 63730, 59215, 50133, 44570, 62648, 59427};
        i = 5495757188713801822L;
    }

    public c(@NotNull Context context, @NotNull String str) throws Throwable {
        Intrinsics.checkNotNullParameter(context, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
        this.a = context;
        this.b = str;
        StringBuilder sb = new StringBuilder();
        Object[] objArr = new Object[1];
        k(false, "\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000", new int[]{0, 12, 98, 4}, objArr);
        sb.append(((String) objArr[0]).intern());
        sb.append(str);
        this.d = sb.toString();
        Object[] objArr2 = new Object[1];
        l((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 16, (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) - 1, objArr2);
        this.c = ((String) objArr2[0]).intern();
        Object[] objArr3 = new Object[1];
        l((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 12, (char) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 3546), 16 - (ViewConfiguration.getPressedStateDuration() >> 16), objArr3);
        this.e = ((String) objArr3[0]).intern();
        Object[] objArr4 = new Object[1];
        k(true, "\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000", new int[]{12, 11, 0, 10}, objArr4);
        this.h = ((String) objArr4[0]).intern();
        this.g = LazyKt.lazy(new C0084c());
    }

    private static /* synthetic */ Object a(Object[] objArr) {
        c cVar = (c) objArr[0];
        String str = (String) objArr[1];
        long jLongValue = ((Number) objArr[2]).longValue();
        Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
        SharedPreferences.Editor editorEdit = cVar.b().edit();
        StringBuilder sb = new StringBuilder();
        sb.append(cVar.e);
        sb.append(str);
        editorEdit.putLong(sb.toString(), jLongValue).commit();
        int i2 = o + 35;
        n = i2 % 128;
        if (i2 % 2 == 0) {
            return null;
        }
        throw null;
    }

    public static /* synthetic */ Object b(int i2, int i3, Object[] objArr, int i4, int i5, int i10, int i11) {
        int i12 = ~i4;
        int i13 = ~i5;
        int i14 = ~(i12 | i13);
        int i15 = i2 | i14;
        int i16 = ~i2;
        int i17 = i14 | (~(i16 | i4));
        int i18 = (~(i5 | i12 | i2)) | (~(i13 | i16 | i12));
        int i19 = i4 + i2 + i3 + ((-619979367) * i11) + (68302741 * i10);
        int i20 = i19 * i19;
        int i21 = (i4 * 561304900) + 382271488 + (561304900 * i2) + ((-1585293958) * i15) + (792646979 * i17) + ((-792646979) * i18) + ((-231342080) * i3) + (1615200256 * i11) + ((-1821507584) * i10) + (428933120 * i20);
        int i22 = ((i4 * (-96142684)) - 56799437) + (i2 * (-96142684)) + (i15 * 1642) + (i17 * (-821)) + (i18 * 821) + (i3 * (-96141863)) + (i11 * (-1380774991)) + (i10 * (-1175232947)) + (i20 * (-118947840));
        if (i21 + (i22 * i22 * (-1369505792)) != 1) {
            return a(objArr);
        }
        c cVar = (c) objArr[0];
        int i23 = o;
        n = (i23 + 115) % 128;
        Context context = cVar.a;
        n = (i23 + 89) % 128;
        return context;
    }

    public static final /* synthetic */ SharedPreferences c(c cVar, Context context) {
        o = (n + 77) % 128;
        SharedPreferences sharedPreferencesB = cVar.b(context);
        int i2 = o + 71;
        n = i2 % 128;
        if (i2 % 2 == 0) {
            return sharedPreferencesB;
        }
        throw null;
    }

    static void init$0() {
        $$a = new byte[]{15, -17, 118, -113};
        $$b = 48;
    }

    private static void k(boolean z, String str, int[] iArr, Object[] objArr) throws Throwable {
        int i2;
        int i3;
        int i4;
        char[] cArr;
        char c;
        int length;
        char[] cArr2;
        int i5;
        String str2 = str;
        Object bytes = str2;
        if (str2 != null) {
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        s sVar = new s();
        int i10 = 0;
        int i11 = iArr[0];
        int i12 = iArr[1];
        int i13 = 2;
        int i14 = iArr[2];
        int i15 = iArr[3];
        char[] cArr3 = f;
        Class cls = Integer.TYPE;
        if (cArr3 != null) {
            int i16 = $11 + 89;
            $10 = i16 % 128;
            if (i16 % 2 != 0) {
                length = cArr3.length;
                cArr2 = new char[length];
                i5 = 1;
            } else {
                length = cArr3.length;
                cArr2 = new char[length];
                i5 = 0;
            }
            while (i5 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr3[i5])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(150973853);
                    if (objE == null) {
                        byte b = (byte) i10;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(Color.argb(i10, i10, i10, i10) + 1934, View.MeasureSpec.getSize(i10) + 20, (char) (ViewConfiguration.getLongPressTimeout() >> 16), -1365535612, false, $$c(b, (byte) (b | 10), (byte) (-1)), new Class[]{cls});
                    }
                    cArr2[i5] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i5++;
                    bArr = bArr;
                    i14 = i14;
                    i10 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            cArr3 = cArr2;
        } else {
            i13 = 2;
        }
        byte[] bArr2 = bArr;
        int i17 = i14;
        char[] cArr4 = new char[i12];
        System.arraycopy(cArr3, i11, cArr4, 0, i12);
        if (bArr2 != null) {
            int i18 = $11 + 121;
            $10 = i18 % 128;
            if (i18 % 2 != 0) {
                cArr = new char[i12];
                sVar.e = 0;
                c = 1;
            } else {
                cArr = new char[i12];
                sVar.e = 0;
                c = 0;
            }
            while (true) {
                int i19 = sVar.e;
                if (i19 >= i12) {
                    break;
                }
                long j2 = 0;
                if (bArr2[i19] == 1) {
                    char c2 = cArr4[i19];
                    Object[] objArr3 = new Object[i13];
                    objArr3[1] = Integer.valueOf(c);
                    objArr3[0] = Integer.valueOf(c2);
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-755456832);
                    if (objE2 == null) {
                        byte b2 = (byte) 0;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 1659, 18 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0), (char) ExpandableListView.getPackedPositionGroup(0L), 1956421081, false, $$c(b2, (byte) (b2 | 8), (byte) (-1)), new Class[]{cls, cls});
                    }
                    cArr[i19] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                } else {
                    j2 = 0;
                    Object[] objArr4 = {Integer.valueOf(cArr4[i19]), Integer.valueOf(c)};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(511204739);
                    if (objE3 == null) {
                        byte b3 = (byte) 0;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getScrollDefaultDelay() >> 16) + 1621, 18 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), (char) (Process.myTid() >> 22), -1206098790, false, $$c(b3, (byte) (b3 | 7), (byte) (-1)), new Class[]{cls, cls});
                    }
                    cArr[i19] = ((Character) ((Method) objE3).invoke(null, objArr4)).charValue();
                }
                c = cArr[sVar.e];
                Object[] objArr5 = {sVar, sVar};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-258857249);
                if (objE4 == null) {
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(421 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), 55 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), (char) (1 - (SystemClock.uptimeMillis() > j2 ? 1 : (SystemClock.uptimeMillis() == j2 ? 0 : -1))), 1458970566, false, "w", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
                i13 = 2;
            }
            cArr4 = cArr;
        }
        if (i15 > 0) {
            char[] cArr5 = new char[i12];
            i2 = 0;
            System.arraycopy(cArr4, 0, cArr5, 0, i12);
            int i20 = i12 - i15;
            System.arraycopy(cArr5, 0, cArr4, i20, i15);
            System.arraycopy(cArr5, i15, cArr4, 0, i20);
        } else {
            i2 = 0;
        }
        if (z) {
            char[] cArr6 = new char[i12];
            sVar.e = i2;
            while (true) {
                int i21 = sVar.e;
                if (i21 >= i12) {
                    break;
                }
                int i22 = $11 + 55;
                $10 = i22 % 128;
                if (i22 % 2 != 0) {
                    cArr6[i21] = cArr4[i12 >>> i21];
                    i4 = i21 >>> 1;
                } else {
                    cArr6[i21] = cArr4[(i12 - i21) - 1];
                    i4 = i21 + 1;
                }
                sVar.e = i4;
            }
            cArr4 = cArr6;
        }
        if (i17 > 0) {
            sVar.e = 0;
            while (true) {
                int i23 = sVar.e;
                if (i23 >= i12) {
                    break;
                }
                int i24 = $10 + 15;
                $11 = i24 % 128;
                if (i24 % 2 == 0) {
                    cArr4[i23] = (char) (cArr4[i23] >>> iArr[3]);
                    i3 = i23 << 1;
                } else {
                    cArr4[i23] = (char) (cArr4[i23] - iArr[2]);
                    i3 = i23 + 1;
                }
                sVar.e = i3;
            }
        }
        objArr[0] = new String(cArr4);
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0287  */
    /* JADX WARN: Code duplicated, block: B:53:0x0288  */
    private static void l(int i2, char c, int i3, Object[] objArr) throws Throwable {
        Throwable cause;
        int i4;
        char c2;
        o oVar = new o();
        long[] jArr = new long[i2];
        int i5 = 0;
        oVar.a = 0;
        while (true) {
            int i10 = oVar.a;
            if (i10 >= i2) {
                break;
            }
            int i11 = $10 + 7;
            $11 = i11 % 128;
            int i12 = i11 % 2;
            Class cls = Long.TYPE;
            Class cls2 = Integer.TYPE;
            if (i12 == 0) {
                try {
                    Object[] objArr2 = {Integer.valueOf(j[i3 * i10])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-862709795);
                    if (objE == null) {
                        i4 = 1318219869;
                        c2 = 3;
                        byte b = (byte) i5;
                        byte b2 = b;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(1216 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING), (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 18, (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), 1794125508, false, $$c(b, b2, (byte) (b2 - 1)), new Class[]{cls2});
                    } else {
                        i4 = 1318219869;
                        c2 = 3;
                    }
                    Long l = (Long) ((Method) objE).invoke(null, objArr2);
                    l.longValue();
                    long j2 = i10;
                    long j3 = i;
                    Object[] objArr3 = new Object[4];
                    objArr3[c2] = Integer.valueOf(c);
                    objArr3[r7] = Long.valueOf(j3);
                    objArr3[1] = Long.valueOf(j2);
                    objArr3[i5] = l;
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i4);
                    if (objE2 == null) {
                        byte b3 = (byte) i5;
                        byte b4 = (byte) (b3 + 1);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(2099 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), 19 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), (char) ((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 60985), -386512572, false, $$c(b3, b4, (byte) (-b4)), new Class[]{cls, cls, cls, cls2});
                    }
                    jArr[i10] = ((Long) ((Method) objE2).invoke(null, objArr3)).longValue();
                    Object[] objArr4 = {oVar, oVar};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
                    if (objE3 == null) {
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(2386 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0), 17 - View.getDefaultSize(0, 0), (char) (4679 - Color.green(0)), 1403125856, false, "m", new Class[]{Object.class, Object.class});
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
                Object[] objArr5 = {Integer.valueOf(j[i3 + i10])};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-862709795);
                if (objE4 == null) {
                    byte b5 = (byte) 0;
                    byte b10 = b5;
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(1217 - View.MeasureSpec.getMode(0), (KeyEvent.getMaxKeyCode() >> 16) + 19, (char) (KeyEvent.getMaxKeyCode() >> 16), 1794125508, false, $$c(b5, b10, (byte) (b10 - 1)), new Class[]{cls2});
                }
                Long l2 = (Long) ((Method) objE4).invoke(null, objArr5);
                l2.longValue();
                Object[] objArr6 = {l2, Long.valueOf(i10), Long.valueOf(i), Integer.valueOf(c)};
                Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1318219869);
                if (objE5 == null) {
                    byte b11 = (byte) 0;
                    byte b12 = (byte) (b11 + 1);
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 2099, (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 19, (char) (60987 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))), -386512572, false, $$c(b11, b12, (byte) (-b12)), new Class[]{cls, cls, cls, cls2});
                }
                jArr[i10] = ((Long) ((Method) objE5).invoke(null, objArr6)).longValue();
                Object[] objArr7 = {oVar, oVar};
                Object objE6 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
                if (objE6 == null) {
                    objE6 = com.assaabloy.mobilekeys.api.internal.e.a(2386 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), Color.green(0) + 17, (char) (TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                }
                ((Method) objE6).invoke(null, objArr7);
            }
            i5 = 0;
            cause = th2.getCause();
            if (cause != null) {
                throw th2;
            }
            throw cause;
        }
        char[] cArr = new char[i2];
        oVar.a = 0;
        while (true) {
            int i13 = oVar.a;
            if (i13 >= i2) {
                objArr[0] = new String(cArr);
                return;
            }
            $11 = ($10 + 111) % 128;
            cArr[i13] = (char) jArr[i13];
            Object[] objArr8 = {oVar, oVar};
            Object objE7 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
            if (objE7 == null) {
                objE7 = com.assaabloy.mobilekeys.api.internal.e.a(2386 - Gravity.getAbsoluteGravity(0, 0), View.resolveSizeAndState(0, 0, 0) + 17, (char) (4679 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING)), 1403125856, false, "m", new Class[]{Object.class, Object.class});
            }
            ((Method) objE7).invoke(null, objArr8);
        }
    }

    @Override // com.assaabloy.mobilekeys.api.analytics.c.h.a
    @NotNull
    public final Map<String, Long> d() {
        Map.Entry<String, ?> next;
        String key;
        HashMap map = new HashMap();
        Map<String, ?> all = b().getAll();
        Intrinsics.checkNotNullExpressionValue(all, ResidentOffersDataFactory.EMPTY_STRING);
        Iterator<Map.Entry<String, ?>> it = all.entrySet().iterator();
        while (it.hasNext()) {
            int i2 = o + 55;
            n = i2 % 128;
            if (i2 % 2 != 0) {
                next = it.next();
                key = next.getKey();
                Intrinsics.checkNotNullExpressionValue(key, ResidentOffersDataFactory.EMPTY_STRING);
                if (StringsKt.startsWith$default(key, this.e, false, 3, (Object) null)) {
                    map.put(StringsKt.replaceFirst$default(key, this.e, ResidentOffersDataFactory.EMPTY_STRING, false, 4, (Object) null), Long.valueOf(Long.parseLong(String.valueOf(next.getValue()))));
                }
            } else {
                next = it.next();
                String key2 = next.getKey();
                Intrinsics.checkNotNullExpressionValue(key2, ResidentOffersDataFactory.EMPTY_STRING);
                if (StringsKt.startsWith$default(key2, this.e, false, 2, (Object) null)) {
                    key = key2;
                    map.put(StringsKt.replaceFirst$default(key, this.e, ResidentOffersDataFactory.EMPTY_STRING, false, 4, (Object) null), Long.valueOf(Long.parseLong(String.valueOf(next.getValue()))));
                }
            }
        }
        o = (n + 71) % 128;
        return map;
    }

    @Override // com.assaabloy.mobilekeys.api.analytics.c.h.a
    @NotNull
    public final JSONObject e() throws Throwable {
        SharedPreferences sharedPreferencesB = b();
        String str = this.c;
        Object[] objArr = new Object[1];
        l(2 - ExpandableListView.getPackedPositionType(0L), (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16), ExpandableListView.getPackedPositionChild(0L) + 30, objArr);
        String string = sharedPreferencesB.getString(str, ((String) objArr[0]).intern());
        Intrinsics.checkNotNull(string);
        JSONObject jSONObject = new JSONObject(string);
        int i2 = o + 25;
        n = i2 % 128;
        if (i2 % 2 == 0) {
            return jSONObject;
        }
        throw null;
    }

    @Override // com.assaabloy.mobilekeys.api.analytics.c.h.a
    public final void c(@NotNull String str) throws Throwable {
        int i2 = n + 25;
        o = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
            JSONObject jSONObjectE = e();
            jSONObjectE.remove(str);
            b().edit().putString(this.c, JSONObjectInstrumentation.toString(jSONObjectE)).commit();
            return;
        }
        Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
        JSONObject jSONObjectE2 = e();
        jSONObjectE2.remove(str);
        b().edit().putString(this.c, JSONObjectInstrumentation.toString(jSONObjectE2)).commit();
        throw null;
    }

    private final SharedPreferences b() {
        o = (n + 119) % 128;
        SharedPreferences sharedPreferences = (SharedPreferences) this.g.getValue();
        n = (o + 73) % 128;
        return sharedPreferences;
    }

    @Override // com.assaabloy.mobilekeys.api.analytics.c.h.a
    public final void a(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
        SharedPreferences.Editor editorEdit = b().edit();
        StringBuilder sb = new StringBuilder();
        sb.append(this.e);
        sb.append(str);
        editorEdit.remove(sb.toString()).commit();
        int i2 = o + 33;
        n = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 65 / 0;
        }
    }

    private final SharedPreferences b(Context context) {
        o = (n + 65) % 128;
        SharedPreferences sharedPreferences = context.getSharedPreferences(this.d, 0);
        if (sharedPreferences.getString(this.h, null) == null) {
            n = (o + 57) % 128;
            sharedPreferences.edit().putString(this.h, UUID.randomUUID().toString()).commit();
        }
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, ResidentOffersDataFactory.EMPTY_STRING);
        return sharedPreferences;
    }

    @Override // com.assaabloy.mobilekeys.api.analytics.c.h.a
    public final void a(@NotNull String str, long j2) {
        Object[] objArr = {this, str, Long.valueOf(j2)};
        int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
        b(484462966, (int) Process.getStartElapsedRealtime(), objArr, -484462966, iFreeMemory, (int) Runtime.getRuntime().totalMemory(), new Random().nextInt());
    }

    @Override // com.assaabloy.mobilekeys.api.analytics.c.h.a
    public final void d(@NotNull JSONObject jSONObject) {
        o = (n + 49) % 128;
        Intrinsics.checkNotNullParameter(jSONObject, ResidentOffersDataFactory.EMPTY_STRING);
        b().edit().putString(this.c, jSONObject == null ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject)).commit();
        o = (n + 45) % 128;
    }

    @Override // com.assaabloy.mobilekeys.api.analytics.c.h.a
    @NotNull
    public final String c() {
        o = (n + 41) % 128;
        String string = b().getString(this.h, null);
        Intrinsics.checkNotNull(string);
        int i2 = n + 51;
        o = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public static final /* synthetic */ Context d(c cVar) {
        Object[] objArr = {cVar};
        int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
        return (Context) b(-1800531049, Thread.currentThread().getPriority(), objArr, 1800531050, iElapsedRealtime, (int) SystemClock.uptimeMillis(), Thread.activeCount());
    }
}
