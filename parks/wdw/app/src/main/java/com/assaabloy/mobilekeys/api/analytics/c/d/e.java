package com.assaabloy.mobilekeys.api.analytics.c.d;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import com.assaabloy.mobilekeys.api.analytics.c.h.h;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.l;
import com.e.b.s;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public final class e {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10;
    private static int $11;
    private static char[] h;
    private static int j;
    private static int k;
    private static int l;
    private static short[] m;
    private static byte[] n;
    private static int o;
    private static int s;

    @NotNull
    private final com.assaabloy.mobilekeys.api.analytics.c a;

    @NotNull
    private final com.assaabloy.mobilekeys.api.analytics.c.h.a b;

    @NotNull
    private final b c;

    @NotNull
    private final h d;

    @NotNull
    private final Map<String, Long> e;

    @NotNull
    private final a f;

    @NotNull
    private final JSONObject g;

    @NotNull
    private final String i;

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$e(short r5, byte r6, byte r7) {
        /*
            int r6 = r6 + 4
            byte[] r0 = com.assaabloy.mobilekeys.api.analytics.c.d.e.$$c
            int r7 = 120 - r7
            int r5 = r5 * 4
            int r1 = 1 - r5
            byte[] r1 = new byte[r1]
            r2 = 0
            int r5 = 0 - r5
            if (r0 != 0) goto L15
            r3 = r5
            r7 = r6
            r4 = r2
            goto L2a
        L15:
            r3 = r7
            r7 = r6
            r6 = r3
            r3 = r2
        L19:
            byte r4 = (byte) r6
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r5) goto L26
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L26:
            int r7 = r7 + 1
            r3 = r0[r7]
        L2a:
            int r6 = r6 + r3
            r3 = r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.analytics.c.d.e.$$e(short, byte, byte):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        l = 0;
        s = 1;
        h = new char[]{31684, 31628, 31586, 31614, 31612, 31611, 31612, 31614, 31584, 31589, 31585, 31611, 31646, 31619, 31590, 31621, 31637, 31611, 31595, 31592, 31585, 31614, 31682, 31641, 31643, 31646, 31616, 31638, 31635, 31659, 31659, 31636, 31644, 31617, 31640, 31638, 31640, 31603, 31505, 31532, 31476, 31483, 31473, 31474, 31478, 31476, 31688, 31642, 31644, 31622, 31684, 31638, 31682, 31642, 31620, 31622, 31620, 31617, 31641, 31644, 31617, 31646, 31641, 31634, 31642, 31642, 31634};
        j = -72011389;
        o = 1280141435;
        k = -561945282;
        n = new byte[]{-41, 38, -57, 61, -39, 41, -39, 45, 38, 41, 108, -45, -48, 37, 23, SeosApduFactory.INS_REMOVE, -45, 42, -39, 63, -46, -42, -47, -48, 44, 35, -45, 42, -38, 45, 33, -61, 63, -46, -39, -47, 46, -35, -47, 42, -48, -45, 42, -39, 63, -33, 41, -39, 45, 34, 45, 60, -42, -39, -41, 33, 39, -33, 33, -44, 40, -39, -63, 63, -47, 44, 44, 44, 44, 44, 44, 44, 44};
    }

    /* JADX WARN: Code duplicated, block: B:15:0x015a A[Catch: all -> 0x0403, TryCatch #1 {all -> 0x0403, blocks: (B:13:0x0143, B:15:0x015a, B:17:0x0198), top: B:47:0x0143 }] */
    /* JADX WARN: Code duplicated, block: B:16:0x0196  */
    /* JADX WARN: Code duplicated, block: B:20:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:25:0x0228  */
    /* JADX WARN: Code duplicated, block: B:47:0x0143 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public e(@NotNull Context context, @NotNull com.assaabloy.mobilekeys.api.analytics.c cVar) throws Throwable {
        Object objE;
        Object[] objArr;
        Object objE2;
        Object objE3;
        com.assaabloy.mobilekeys.api.analytics.a aVar;
        Object[] objArr2;
        Intrinsics.checkNotNullParameter(context, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(cVar, ResidentOffersDataFactory.EMPTY_STRING);
        Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
        if (objE4 == null) {
            int i = 1294 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1));
            int maximumDrawingCacheSize = 19 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
            char packedPositionChild = (char) ((-1) - ExpandableListView.getPackedPositionChild(0L));
            byte b = (byte) 0;
            byte b2 = b;
            Object[] objArr3 = new Object[1];
            p(b, b2, (byte) (b2 - 1), objArr3);
            objE4 = com.assaabloy.mobilekeys.api.internal.e.a(i, maximumDrawingCacheSize, packedPositionChild, 844058451, false, (String) objArr3[0], null);
        }
        long j2 = ((Field) objE4).getLong(null);
        char c = 2;
        if (j2 != -1) {
            long j3 = j2 + 1883;
            Object[] objArr4 = new Object[1];
            q(false, "\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000", new int[]{0, 22, 37, 5}, objArr4);
            Class<?> cls = Class.forName(((String) objArr4[0]).intern());
            Object[] objArr5 = new Object[1];
            q(true, "\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001", new int[]{22, 15, 0, 0}, objArr5);
            if (j3 >= ((Long) cls.getDeclaredMethod(((String) objArr5[0]).intern(), null).invoke(null, null)).longValue()) {
                Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
                if (objE5 == null) {
                    int iMakeMeasureSpec = 1293 - View.MeasureSpec.makeMeasureSpec(0, 0);
                    int offsetAfter = TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 19;
                    char cMyTid = (char) (Process.myTid() >> 22);
                    byte length = (byte) $$a.length;
                    byte b3 = (byte) (length - 4);
                    Object[] objArr6 = new Object[1];
                    p(length, b3, (byte) (b3 - 1), objArr6);
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(iMakeMeasureSpec, offsetAfter, cMyTid, 899096927, false, (String) objArr6[0], null);
                }
                Object[] objArr7 = (Object[]) ((Field) objE5).get(null);
                objArr = new Object[]{new int[]{i}, new int[]{i}, new int[1]};
                int i2 = ((int[]) objArr7[0])[0];
                int i3 = ((int[]) objArr7[1])[0];
                int i4 = ~Process.myPid();
                int i5 = (((-1544586548) + (((-131091) | i4) * 184)) + (((~(i4 | 530938925)) | (-478620691)) * 184)) - 248166457;
                int i10 = (i5 << 13) ^ i5;
                int i11 = i10 ^ (i10 >>> 17);
                ((int[]) objArr[2])[0] = i11 ^ (i11 << 5);
                c = 2;
            } else {
                try {
                    Object[] objArr8 = {0, -248166457};
                    objE = com.assaabloy.mobilekeys.api.internal.e.e(1971195958);
                    if (objE == null) {
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0) + 1293;
                        int i12 = (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 18;
                        char deadChar = (char) KeyEvent.getDeadChar(0, 0);
                        byte b4 = (byte) 3;
                        byte b5 = (byte) (b4 - 3);
                        Object[] objArr9 = new Object[1];
                        p(b4, b5, (byte) (b5 - 1), objArr9);
                        String str = (String) objArr9[0];
                        Class cls2 = Integer.TYPE;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(iMakeMeasureSpec2, i12, deadChar, -753260241, false, str, new Class[]{cls2, cls2});
                    }
                    objArr = (Object[]) ((Method) objE).invoke(null, objArr8);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
                    if (objE2 == null) {
                        int iResolveSizeAndState = View.resolveSizeAndState(0, 0, 0) + 1293;
                        int packedPositionType = ExpandableListView.getPackedPositionType(0L) + 19;
                        char scrollBarSize = (char) (ViewConfiguration.getScrollBarSize() >> 8);
                        byte length2 = (byte) $$a.length;
                        byte b10 = (byte) (length2 - 4);
                        Object[] objArr10 = new Object[1];
                        p(length2, b10, (byte) (b10 - 1), objArr10);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iResolveSizeAndState, packedPositionType, scrollBarSize, 899096927, false, (String) objArr10[0], null);
                    }
                    ((Field) objE2).set(null, objArr);
                    try {
                        Object[] objArr11 = new Object[1];
                        q(false, "\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000", new int[]{0, 22, 37, 5}, objArr11);
                        Class<?> cls3 = Class.forName(((String) objArr11[0]).intern());
                        Object[] objArr12 = new Object[1];
                        q(true, "\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001", new int[]{22, 15, 0, 0}, objArr12);
                        Long lValueOf = Long.valueOf(((Long) cls3.getDeclaredMethod(((String) objArr12[0]).intern(), null).invoke(null, null)).longValue());
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
                        if (objE3 == null) {
                            int absoluteGravity = Gravity.getAbsoluteGravity(0, 0) + 1293;
                            int size = 19 - View.MeasureSpec.getSize(0);
                            char doubleTapTimeout = (char) (ViewConfiguration.getDoubleTapTimeout() >> 16);
                            byte b11 = (byte) 0;
                            byte b12 = b11;
                            Object[] objArr13 = new Object[1];
                            p(b11, b12, (byte) (b12 - 1), objArr13);
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(absoluteGravity, size, doubleTapTimeout, 844058451, false, (String) objArr13[0], null);
                        }
                        ((Field) objE3).set(null, lValueOf);
                    } catch (Exception unused) {
                        throw new RuntimeException();
                    }
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
        } else {
            Object[] objArr14 = {0, -248166457};
            objE = com.assaabloy.mobilekeys.api.internal.e.e(1971195958);
            if (objE == null) {
                int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(0, 0) + 1293;
                int i13 = (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 18;
                char deadChar2 = (char) KeyEvent.getDeadChar(0, 0);
                byte b13 = (byte) 3;
                byte b14 = (byte) (b13 - 3);
                Object[] objArr15 = new Object[1];
                p(b13, b14, (byte) (b14 - 1), objArr15);
                String str2 = (String) objArr15[0];
                Class cls4 = Integer.TYPE;
                objE = com.assaabloy.mobilekeys.api.internal.e.a(iMakeMeasureSpec3, i13, deadChar2, -753260241, false, str2, new Class[]{cls4, cls4});
            }
            objArr = (Object[]) ((Method) objE).invoke(null, objArr14);
            objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
            if (objE2 == null) {
                int iResolveSizeAndState2 = View.resolveSizeAndState(0, 0, 0) + 1293;
                int packedPositionType2 = ExpandableListView.getPackedPositionType(0L) + 19;
                char scrollBarSize2 = (char) (ViewConfiguration.getScrollBarSize() >> 8);
                byte length3 = (byte) $$a.length;
                byte b15 = (byte) (length3 - 4);
                Object[] objArr16 = new Object[1];
                p(length3, b15, (byte) (b15 - 1), objArr16);
                objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iResolveSizeAndState2, packedPositionType2, scrollBarSize2, 899096927, false, (String) objArr16[0], null);
            }
            ((Field) objE2).set(null, objArr);
            Object[] objArr17 = new Object[1];
            q(false, "\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000", new int[]{0, 22, 37, 5}, objArr17);
            Class<?> cls5 = Class.forName(((String) objArr17[0]).intern());
            Object[] objArr18 = new Object[1];
            q(true, "\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001", new int[]{22, 15, 0, 0}, objArr18);
            Long lValueOf2 = Long.valueOf(((Long) cls5.getDeclaredMethod(((String) objArr18[0]).intern(), null).invoke(null, null)).longValue());
            objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
            if (objE3 == null) {
                int absoluteGravity2 = Gravity.getAbsoluteGravity(0, 0) + 1293;
                int size2 = 19 - View.MeasureSpec.getSize(0);
                char doubleTapTimeout2 = (char) (ViewConfiguration.getDoubleTapTimeout() >> 16);
                byte b16 = (byte) 0;
                byte b17 = b16;
                Object[] objArr19 = new Object[1];
                p(b16, b17, (byte) (b17 - 1), objArr19);
                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(absoluteGravity2, size2, doubleTapTimeout2, 844058451, false, (String) objArr19[0], null);
            }
            ((Field) objE3).set(null, lValueOf2);
        }
        int i14 = ((int[]) objArr[1])[0];
        int i15 = ((int[]) objArr[0])[0];
        if (i15 == i14) {
            objArr2 = new Object[3];
            objArr2[0] = new int[]{i};
            objArr2[1] = new int[]{i};
            objArr2[c] = new int[1];
            int i16 = ((int[]) objArr[c])[0];
            int i17 = ((int[]) objArr[0])[0];
            int i18 = ((int[]) objArr[1])[0];
            int iNextInt = new Random().nextInt(1164654575);
            int i19 = ~iNextInt;
            int i20 = i16 + (-1835028612) + ((iNextInt | 2228736) * 988) + (((~(619892400 | i19)) | (-654036724)) * (-1976)) + (((~(iNextInt | 36373059)) | 2228736 | (~((-36373060) | i19))) * 988);
            int i21 = (i20 << 13) ^ i20;
            int i22 = i21 ^ (i21 >>> 17);
            ((int[]) objArr2[c])[0] = i22 ^ (i22 << 5);
            aVar = null;
        } else {
            int[] iArr = new int[i15];
            int i23 = i15 - 1;
            iArr[i23] = 1;
            aVar = null;
            Toast.makeText((Context) null, iArr[((i15 * i23) % 2) - 1], 1).show();
            objArr2 = new Object[3];
            objArr2[0] = new int[]{i};
            objArr2[1] = new int[]{i};
            objArr2[c] = new int[1];
            int i24 = ((int[]) objArr[c])[0];
            int i25 = ((int[]) objArr[0])[0];
            int i26 = ((int[]) objArr[1])[0];
            int i27 = ~(((int) Process.getStartUptimeMillis()) | 421774327);
            int i28 = i24 + ((277334914 | i27) * (-658)) + 1282691216 + ((i27 | 8652800) * 658);
            int i29 = (i28 << 13) ^ i28;
            int i30 = i29 ^ (i29 >>> 17);
            ((int[]) objArr2[c])[0] = i30 ^ (i30 << 5);
        }
        this.a = cVar;
        h hVar = new h(context, cVar);
        this.d = hVar;
        com.assaabloy.mobilekeys.api.analytics.c.a.e eVarB = com.assaabloy.mobilekeys.api.analytics.c.a.e.b.b(context);
        com.assaabloy.mobilekeys.api.analytics.c.h.e eVar = new com.assaabloy.mobilekeys.api.analytics.c.h.e(hVar.a, com.assaabloy.mobilekeys.api.analytics.c.n.d.d(hVar.b));
        com.assaabloy.mobilekeys.api.analytics.c.j.e eVar2 = new com.assaabloy.mobilekeys.api.analytics.c.j.e(context);
        com.assaabloy.mobilekeys.api.analytics.a aVar2 = cVar.d;
        int i31 = ((int[]) objArr2[c])[0];
        int i32 = i31 * i31;
        int i33 = -(654996121 * i31);
        int i34 = (((i32 & i33) + (i32 | i33)) - (~(-(i31 * 818504587)))) - 1;
        int i35 = (i34 ^ (-895611580)) + (((-895611580) & i34) << 1);
        int i36 = i35 >> 22;
        int i37 = (((i36 | (-2047)) << 1) - (i36 ^ (-2047))) / 1024;
        int i38 = (i37 ^ 1) + ((i37 & 1) << 1);
        int i39 = (i35 & i38) + (i38 | i35);
        int i40 = i35 >> 25;
        int i41 = ((i40 ^ (-255)) + ((i40 & (-255)) << 1)) / 128;
        int i42 = (-(((i41 & 1) + (i41 | 1)) ^ i39)) + 2;
        int i43 = i42 >> 18;
        int i44 = ((i43 & (-32767)) + (i43 | (-32767))) / 16384;
        int i45 = ((i44 | 1) << 1) - (i44 ^ 1);
        int i46 = 0 / ((i42 & (-(((i45 | 1) << 1) - (1 ^ i45)))) * 1388);
        aVar = aVar2 != null ? aVar2 : aVar;
        this.c = new b(cVar, eVarB, eVar, eVar2, aVar == null ? new com.assaabloy.mobilekeys.api.analytics.c.e.c() : aVar);
        com.assaabloy.mobilekeys.api.analytics.c.h.c cVar2 = new com.assaabloy.mobilekeys.api.analytics.c.h.c(hVar.a, com.assaabloy.mobilekeys.api.analytics.c.n.d.d(hVar.b));
        this.b = cVar2;
        this.e = cVar2.d();
        this.g = cVar2.e();
        this.f = new a(context);
        this.i = cVar2.c();
    }

    static void init$0() {
        $$a = new byte[]{49, 8, 92, -15};
        $$b = 109;
    }

    static void init$1() {
        $$c = new byte[]{76, 106, -98, 40};
        $$d = 245;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void p(byte r6, short r7, byte r8, java.lang.Object[] r9) {
        /*
            int r6 = 101 - r6
            int r7 = r7 * 4
            int r0 = r7 + 1
            int r8 = r8 + 4
            byte[] r1 = com.assaabloy.mobilekeys.api.analytics.c.d.e.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L13
            r3 = r7
            r6 = r8
            r4 = r2
            goto L2a
        L13:
            r3 = r2
        L14:
            byte r4 = (byte) r6
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r7) goto L23
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            r9[r2] = r6
            return
        L23:
            int r8 = r8 + 1
            r3 = r1[r8]
            r5 = r8
            r8 = r6
            r6 = r5
        L2a:
            int r8 = r8 + r3
            r3 = r8
            r8 = r6
            r6 = r3
            r3 = r4
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.analytics.c.d.e.p(byte, short, byte, java.lang.Object[]):void");
    }

    private static void q(boolean z, String str, int[] iArr, Object[] objArr) throws Throwable {
        int i;
        String str2 = str;
        Object bytes = str2;
        if (str2 != null) {
            $10 = ($11 + 113) % 128;
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        s sVar = new s();
        int i2 = 0;
        int i3 = iArr[0];
        int i4 = iArr[1];
        int i5 = iArr[2];
        int i10 = iArr[3];
        char[] cArr = h;
        Class cls = Integer.TYPE;
        if (cArr != null) {
            int length = cArr.length;
            char[] cArr2 = new char[length];
            int i11 = 0;
            while (i11 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr[i11])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(150973853);
                    if (objE == null) {
                        byte b = (byte) i2;
                        byte b2 = (byte) (b - 1);
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(((Process.getThreadPriority(i2) + 20) >> 6) + 1934, 20 - View.resolveSize(i2, i2), (char) ((-1) - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING)), -1365535612, false, $$e(b, b2, (byte) (b2 + 1)), new Class[]{cls});
                    }
                    cArr2[i11] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i11++;
                    bArr = bArr;
                    i2 = 0;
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
        byte[] bArr2 = bArr;
        char[] cArr3 = new char[i4];
        System.arraycopy(cArr, i3, cArr3, 0, i4);
        if (bArr2 != null) {
            $11 = ($10 + 53) % 128;
            char[] cArr4 = new char[i4];
            sVar.e = 0;
            char c = 0;
            while (true) {
                int i12 = sVar.e;
                if (i12 >= i4) {
                    break;
                }
                if (bArr2[i12] == 1) {
                    Object[] objArr3 = {Integer.valueOf(cArr3[i12]), Integer.valueOf(c)};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-755456832);
                    if (objE2 == null) {
                        byte b3 = (byte) 0;
                        byte b4 = (byte) (b3 - 1);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 1659, KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 19, (char) (ViewConfiguration.getLongPressTimeout() >> 16), 1956421081, false, $$e(b3, b4, (byte) (b4 + 3)), new Class[]{cls, cls});
                    }
                    cArr4[i12] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                    $10 = ($11 + 59) % 128;
                } else {
                    Object[] objArr4 = {Integer.valueOf(cArr3[i12]), Integer.valueOf(c)};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(511204739);
                    if (objE3 == null) {
                        byte b5 = (byte) 0;
                        byte b10 = (byte) (b5 - 1);
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(ExpandableListView.getPackedPositionType(0L) + 1621, MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 19, (char) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) - 1), -1206098790, false, $$e(b5, b10, (byte) (b10 + 4)), new Class[]{cls, cls});
                    }
                    cArr4[i12] = ((Character) ((Method) objE3).invoke(null, objArr4)).charValue();
                }
                c = cArr4[sVar.e];
                Object[] objArr5 = {sVar, sVar};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-258857249);
                if (objE4 == null) {
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(421 - (ViewConfiguration.getPressedStateDuration() >> 16), 55 - Color.red(0), (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16), 1458970566, false, "w", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
            }
            cArr3 = cArr4;
        }
        if (i10 > 0) {
            char[] cArr5 = new char[i4];
            i = 0;
            System.arraycopy(cArr3, 0, cArr5, 0, i4);
            int i13 = i4 - i10;
            System.arraycopy(cArr5, 0, cArr3, i13, i10);
            System.arraycopy(cArr5, i10, cArr3, 0, i13);
        } else {
            i = 0;
        }
        if (z) {
            $11 = ($10 + 19) % 128;
            char[] cArr6 = new char[i4];
            sVar.e = i;
            while (true) {
                int i14 = sVar.e;
                if (i14 >= i4) {
                    break;
                }
                cArr6[i14] = cArr3[(i4 - i14) - 1];
                sVar.e = i14 + 1;
            }
            cArr3 = cArr6;
        }
        if (i5 > 0) {
            sVar.e = 0;
            while (true) {
                int i15 = sVar.e;
                if (i15 >= i4) {
                    break;
                }
                cArr3[i15] = (char) (cArr3[i15] - iArr[2]);
                sVar.e = i15 + 1;
            }
        }
        objArr[0] = new String(cArr3);
    }

    private static void r(byte b, int i, int i2, short s2, int i3, Object[] objArr) throws Throwable {
        int i4;
        long j2;
        int i5;
        int i10;
        int i11;
        char c;
        int length;
        byte[] bArr;
        int i12;
        l lVar = new l();
        StringBuilder sb = new StringBuilder();
        try {
            int i13 = 1;
            Object[] objArr2 = {Integer.valueOf(i3), Integer.valueOf(o)};
            int i14 = 0;
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
            Class cls = Integer.TYPE;
            if (objE == null) {
                byte b2 = (byte) 0;
                byte b3 = (byte) (b2 - 1);
                objE = com.assaabloy.mobilekeys.api.internal.e.a(1142 - View.getDefaultSize(0, 0), (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 19, (char) (1 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))), -1683136635, false, $$e(b2, b3, (byte) (b3 & 20)), new Class[]{cls, cls});
            }
            int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
            boolean z = iIntValue == -1;
            if (z) {
                int i15 = ($11 + 101) % 128;
                $10 = i15;
                byte[] bArr2 = n;
                if (bArr2 != null) {
                    int i16 = i15 + 69;
                    $11 = i16 % 128;
                    if (i16 % 2 == 0) {
                        length = bArr2.length;
                        bArr = new byte[length];
                        i12 = 1;
                    } else {
                        length = bArr2.length;
                        bArr = new byte[length];
                        i12 = 0;
                    }
                    j2 = -4629929882874451924L;
                    while (i12 < length) {
                        $10 = ($11 + 63) % 128;
                        Object[] objArr3 = {Integer.valueOf(bArr2[i12])};
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1408393621);
                        if (objE2 == null) {
                            int modifierMetaStateMask = ((byte) KeyEvent.getModifierMetaStateMask()) + 1349;
                            int iIndexOf = 19 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i14, i14);
                            char cIndexOf = (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i14) + 40575);
                            byte b4 = (byte) i14;
                            byte b5 = (byte) (b4 - 1);
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(modifierMetaStateMask, iIndexOf, cIndexOf, 174696306, false, $$e(b4, b5, (byte) (b5 & 19)), new Class[]{cls});
                        }
                        bArr[i12] = ((Byte) ((Method) objE2).invoke(null, objArr3)).byteValue();
                        i12++;
                        i13 = i13;
                        i14 = i14;
                    }
                    bArr2 = bArr;
                } else {
                    j2 = -4629929882874451924L;
                }
                i4 = i13;
                int i17 = i14;
                if (bArr2 != null) {
                    $11 = ($10 + 61) % 128;
                    byte[] bArr3 = n;
                    Object[] objArr4 = new Object[2];
                    objArr4[i4] = Integer.valueOf(j);
                    objArr4[i17] = Integer.valueOf(i2);
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
                    if (objE3 == null) {
                        byte b10 = (byte) i17;
                        byte b11 = (byte) (b10 - 1);
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1142 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), 19 - (ViewConfiguration.getDoubleTapTimeout() >> 16), (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), -1683136635, false, $$e(b10, b11, (byte) (b11 & 20)), new Class[]{cls, cls});
                    }
                    iIntValue = (byte) (((byte) (((long) bArr3[((Integer) ((Method) objE3).invoke(null, objArr4)).intValue()]) ^ j2)) + ((int) (((long) o) ^ j2)));
                } else {
                    iIntValue = (short) (((short) (((long) m[i2 + ((int) (((long) j) ^ j2))]) ^ j2)) + ((int) (((long) o) ^ j2)));
                }
            } else {
                i4 = 1;
                j2 = -4629929882874451924L;
            }
            if (iIntValue > 0) {
                int i18 = ((i2 + iIntValue) - 2) + ((int) (((long) j) ^ j2));
                if (z) {
                    $11 = ($10 + 13) % 128;
                    i5 = i4;
                } else {
                    i5 = 0;
                }
                lVar.c = i18 + i5;
                int i19 = k;
                Object[] objArr5 = new Object[4];
                objArr5[3] = sb;
                objArr5[2] = Integer.valueOf(i19);
                objArr5[i4] = Integer.valueOf(i);
                objArr5[0] = lVar;
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-1850415226);
                if (objE4 == null) {
                    byte b12 = (byte) 0;
                    byte b13 = (byte) (b12 - 1);
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(2158 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 20, (char) ((ViewConfiguration.getLongPressTimeout() >> 16) + 9700), 936435359, false, $$e(b12, b13, (byte) (b13 & 22)), new Class[]{Object.class, cls, cls, Object.class});
                }
                ((StringBuilder) ((Method) objE4).invoke(null, objArr5)).append(lVar.b);
                lVar.a = lVar.b;
                byte[] bArr4 = n;
                if (bArr4 != null) {
                    int length2 = bArr4.length;
                    byte[] bArr5 = new byte[length2];
                    for (int i20 = 0; i20 < length2; i20++) {
                        bArr5[i20] = (byte) (((long) bArr4[i20]) ^ j2);
                    }
                    bArr4 = bArr5;
                }
                if (bArr4 != null) {
                    $10 = ($11 + 99) % 128;
                    i10 = i4;
                    i11 = i10;
                } else {
                    i10 = i4;
                    i11 = 0;
                }
                while (true) {
                    lVar.e = i10;
                    if (lVar.e >= iIntValue) {
                        break;
                    }
                    if (i11 != 0) {
                        int i21 = $10 + 77;
                        $11 = i21 % 128;
                        if (i21 % 2 == 0) {
                            byte[] bArr6 = n;
                            int i22 = lVar.c;
                            lVar.c = i22;
                            c = (char) (lVar.a >>> (((byte) (((byte) (((long) bArr6[i22]) + j2)) >> s2)) ^ b));
                        } else {
                            byte[] bArr7 = n;
                            int i23 = lVar.c;
                            lVar.c = i23 - 1;
                            c = (char) (lVar.a + (((byte) (((byte) (((long) bArr7[i23]) ^ j2)) + s2)) ^ b));
                        }
                        lVar.b = c;
                    } else {
                        short[] sArr = m;
                        int i24 = lVar.c;
                        lVar.c = i24 - 1;
                        lVar.b = (char) (lVar.a + (((short) (((short) (((long) sArr[i24]) ^ j2)) + s2)) ^ b));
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

    public final void a(@NotNull String str) {
        int i = s + 23;
        l = i % 128;
        if (i % 2 != 0) {
            Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.e.put(str, Long.valueOf(jCurrentTimeMillis));
            this.b.a(str, jCurrentTimeMillis);
            int i2 = 19 / 0;
        } else {
            Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            this.e.put(str, Long.valueOf(jCurrentTimeMillis2));
            this.b.a(str, jCurrentTimeMillis2);
        }
        int i3 = s + 47;
        l = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    public final void b(@NotNull Function0<Unit> function0) {
        int i = s + 75;
        l = i % 128;
        if (i % 2 != 0) {
            Intrinsics.checkNotNullParameter(function0, ResidentOffersDataFactory.EMPTY_STRING);
            this.c.e(function0);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function0, ResidentOffersDataFactory.EMPTY_STRING);
        this.c.e(function0);
        int i2 = s + 81;
        l = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 49 / 0;
        }
    }

    public final void c(@NotNull Map<String, ? extends Object> map) throws JSONException {
        Intrinsics.checkNotNullParameter(map, ResidentOffersDataFactory.EMPTY_STRING);
        this.b.d(new JSONObject(map));
        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
            this.g.put(entry.getKey(), entry.getValue());
            l = (s + 3) % 128;
        }
        int i = l + 43;
        s = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public final void d(@NotNull String str) {
        l = (s + 39) % 128;
        Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
        this.b.c(str);
        this.g.remove(str);
        int i = s + 83;
        l = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public final void d() {
        s = (l + 31) % 128;
        this.c.d();
        int i = s + 117;
        l = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public final void a(@NotNull String str, @Nullable Map<String, ? extends Object> map) throws Throwable {
        s = (l + 7) % 128;
        Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
        JSONObject jSONObject = map != null ? new JSONObject(map) : new JSONObject();
        Object[] objArr = new Object[1];
        r((byte) ((-1) - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING)), TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 1832121107, View.MeasureSpec.getSize(0) + 1208460881, (short) TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), (-75) - Color.blue(0), objArr);
        jSONObject.put(((String) objArr[0]).intern(), this.i);
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator<String> itKeys = this.g.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, ResidentOffersDataFactory.EMPTY_STRING);
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Intrinsics.checkNotNull(next, ResidentOffersDataFactory.EMPTY_STRING);
            String str2 = next;
            jSONObject.put(str2, this.g.get(str2));
        }
        this.f.b(jSONObject);
        Long l2 = this.e.get(str);
        if (l2 != null) {
            long jLongValue = l2.longValue();
            Object[] objArr2 = new Object[1];
            q(false, "\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0000", new int[]{37, 9, 152, 1}, objArr2);
            jSONObject.put(((String) objArr2[0]).intern(), (jCurrentTimeMillis / 1000.0d) - (jLongValue / 1000.0d));
            this.e.remove(str);
            this.b.a(str);
            l = (s + 37) % 128;
        }
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, ResidentOffersDataFactory.EMPTY_STRING);
        JSONObject jSONObject2 = new JSONObject();
        Object[] objArr3 = new Object[1];
        q(false, "\u0000\u0001\u0001\u0001", new int[]{46, 4, 0, 2}, objArr3);
        jSONObject2.put(((String) objArr3[0]).intern(), str);
        Object[] objArr4 = new Object[1];
        q(false, "\u0001\u0001", new int[]{50, 2, 0, 0}, objArr4);
        jSONObject2.put(((String) objArr4[0]).intern(), string);
        Object[] objArr5 = new Object[1];
        q(true, "\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0001", new int[]{52, 15, 0, 15}, objArr5);
        String strIntern = ((String) objArr5[0]).intern();
        Object[] objArr6 = new Object[1];
        r((byte) ((-1) - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING)), (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 1832121167, 1208460891 + (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), (short) (MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 1), TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) - 71, objArr6);
        jSONObject2.put(strIntern, ((String) objArr6[0]).intern());
        Object[] objArr7 = new Object[1];
        r((byte) View.MeasureSpec.makeMeasureSpec(0, 0), (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 1832121185, 1208460907 - (ViewConfiguration.getTouchSlop() >> 8), (short) (ViewConfiguration.getLongPressTimeout() >> 16), (ViewConfiguration.getTapTimeout() >> 16) - 76, objArr7);
        jSONObject2.put(((String) objArr7[0]).intern(), this.a.e);
        Object[] objArr8 = new Object[1];
        r((byte) (ViewConfiguration.getMinimumFlingVelocity() >> 16), TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 1832121186, 1208460918 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), (short) View.resolveSize(0, 0), TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) - 81, objArr8);
        jSONObject2.put(((String) objArr8[0]).intern(), this.a.a);
        Object[] objArr9 = new Object[1];
        r((byte) KeyEvent.getDeadChar(0, 0), (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 1832121169, 1208460922 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), (short) ExpandableListView.getPackedPositionType(0L), KeyEvent.normalizeMetaState(0) - 76, objArr9);
        String strIntern2 = ((String) objArr9[0]).intern();
        Object[] objArr10 = new Object[1];
        r((byte) (MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 1), Gravity.getAbsoluteGravity(0, 0) + 1832121167, Color.alpha(0) + 1208460932, (short) ((Process.getThreadPriority(0) + 20) >> 6), View.combineMeasuredStates(0, 0) - 78, objArr10);
        jSONObject2.put(strIntern2, ((String) objArr10[0]).intern());
        Object[] objArr11 = new Object[1];
        r((byte) TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0), 1832121186 - Color.argb(0, 0, 0, 0), Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 1208460941, (short) ExpandableListView.getPackedPositionType(0L), (Process.myPid() >> 22) - 83, objArr11);
        jSONObject2.put(((String) objArr11[0]).intern(), com.assaabloy.mobilekeys.api.analytics.c.n.d.e(jCurrentTimeMillis));
        Object[] objArr12 = new Object[1];
        r((byte) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) - 1), (Process.myPid() >> 22) + 1832121170, 1208460943 - Color.green(0), (short) View.combineMeasuredStates(0, 0), ((Process.getThreadPriority(0) + 20) >> 6) - 83, objArr12);
        jSONObject2.put(((String) objArr12[0]).intern(), jSONObject);
        this.c.c(string, jSONObject2);
    }

    public final void a(@NotNull Function0<Unit> function0) {
        s = (l + 97) % 128;
        Intrinsics.checkNotNullParameter(function0, ResidentOffersDataFactory.EMPTY_STRING);
        this.c.d(function0);
        s = (l + 107) % 128;
    }
}
