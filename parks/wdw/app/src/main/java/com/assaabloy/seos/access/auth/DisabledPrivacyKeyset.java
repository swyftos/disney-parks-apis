package com.assaabloy.seos.access.auth;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.seos.access.crypto.EncryptionAlgorithm;
import com.assaabloy.seos.access.crypto.SymmetricKeyPair;
import com.assaabloy.seos.access.domain.KeyNumber;
import com.assaabloy.seos.access.util.SeosException;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.o;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Random;
import java.util.Set;

/* JADX INFO: loaded from: classes13.dex */
public final class DisabledPrivacyKeyset implements PrivacyKeyset {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10;
    private static int $11;
    private static int a;
    private static int c;
    private static char[] d;
    private static long e;
    private final byte keyRef;

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$e(short r6, byte r7, short r8) {
        /*
            int r6 = r6 + 4
            int r8 = r8 * 2
            int r0 = r8 + 1
            byte[] r1 = com.assaabloy.seos.access.auth.DisabledPrivacyKeyset.$$c
            int r7 = r7 + 110
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L14
            r3 = r1
            r4 = r2
            r1 = r7
            r7 = r6
            goto L2b
        L14:
            r3 = r2
        L15:
            int r6 = r6 + 1
            byte r4 = (byte) r7
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r8) goto L24
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L24:
            r3 = r1[r6]
            r5 = r7
            r7 = r6
            r6 = r3
            r3 = r1
            r1 = r5
        L2b:
            int r6 = -r6
            int r6 = r6 + r1
            r1 = r7
            r7 = r6
            r6 = r1
            r1 = r3
            r3 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.auth.DisabledPrivacyKeyset.$$e(short, byte, short):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        a = 0;
        c = 1;
        d = new char[]{62626, 34800, 4637, 44710, 14808, 46203, 16521, 54118, 28232, 64233, 29967, 'H', 40186, 12052, 48033, 13982, 49488, 23937, 59431, 31568, 63458, 33306, 7497, 62628, 34811, 4621, 44693, 14791, 46178, 16513, 54049, 28232, 64231, 29973, 'U', 40176, 12052, 48028, 14046, 49525, 23937, 62626, 34800, 4637, 44710, 14808, 46203, 16521, 54118, 28232, 64233, 29967, 'H', 40186, 12052, 48033, 13982, 49507, 23939, 59495, 31589, 63479, 33298, 7505, 43505, 9240, 45239, 17349, 56933, 27264, 58660, 28780, 3310, 40709, 10833, 53221, 48306, 10584, 38387, 644, 62700, 34811, 4621, 44727, 14744, 46203, 16515, 54049, 28255, 64169, 29965, 'P', 40180, 12062, 48120, 14036, 49526, 23948, 59452, 31555, 63456, 33283, 7519, 43508, 9246, 45304, 17347, 56943, 27747, 7971, 35461, 13922, 41216, 11426, 55370, 19453, 63134, 25141, 60881, 39042, 1064, 39379};
        e = 2849424297164179358L;
    }

    public DisabledPrivacyKeyset(KeyNumber keyNumber) {
        this.keyRef = keyNumber.keyReference(false);
    }

    /* JADX WARN: Code duplicated, block: B:62:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:63:0x02f1  */
    private static void b(int i, int i2, char c2, Object[] objArr) throws Throwable {
        Throwable cause;
        int i3;
        char c3;
        o oVar = new o();
        long[] jArr = new long[i2];
        int i4 = 0;
        oVar.a = 0;
        while (true) {
            int i5 = oVar.a;
            if (i5 >= i2) {
                break;
            }
            int i10 = $10 + 37;
            $11 = i10 % 128;
            int i11 = i10 % 2;
            Class cls = Integer.TYPE;
            if (i11 == 0) {
                try {
                    Object[] objArr2 = {Integer.valueOf(d[i - i5])};
                    Object objE = e.e(-862709795);
                    if (objE == null) {
                        i3 = 1318219869;
                        c3 = 3;
                        byte b = (byte) (-1);
                        byte b2 = (byte) (b + 1);
                        objE = e.a(TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i4) + 1218, 18 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'), (char) (ViewConfiguration.getDoubleTapTimeout() >> 16), 1794125508, false, $$e(b, b2, b2), new Class[]{cls});
                    } else {
                        i3 = 1318219869;
                        c3 = 3;
                    }
                    Long l = (Long) ((Method) objE).invoke(null, objArr2);
                    l.longValue();
                    long j = i5;
                    long j2 = e;
                    Object[] objArr3 = new Object[4];
                    objArr3[c3] = Integer.valueOf(c2);
                    objArr3[r9] = Long.valueOf(j2);
                    objArr3[1] = Long.valueOf(j);
                    objArr3[i4] = l;
                    Object objE2 = e.e(i3);
                    if (objE2 == null) {
                        int scrollBarFadeDuration = 2099 - (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                        int iAlpha = 19 - Color.alpha(i4);
                        char cMyPid = (char) ((Process.myPid() >> 22) + 60986);
                        byte b3 = (byte) (-1);
                        byte b4 = (byte) (-b3);
                        String str$$e = $$e(b3, b4, (byte) (b4 - 1));
                        Class cls2 = Long.TYPE;
                        objE2 = e.a(scrollBarFadeDuration, iAlpha, cMyPid, -386512572, false, str$$e, new Class[]{cls2, cls2, cls2, cls});
                    }
                    jArr[i5] = ((Long) ((Method) objE2).invoke(null, objArr3)).longValue();
                    Object[] objArr4 = new Object[2];
                    objArr4[1] = oVar;
                    objArr4[i4] = oVar;
                    Object objE3 = e.e(-171558535);
                    if (objE3 == null) {
                        int i12 = i4;
                        objE3 = e.a((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 2385, TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i12, i12) + 18, (char) (Color.rgb(i12, i12, i12) + 16781895), 1403125856, false, "m", new Class[]{Object.class, Object.class});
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
                Object[] objArr5 = {Integer.valueOf(d[i + i5])};
                Object objE4 = e.e(-862709795);
                if (objE4 == null) {
                    byte b5 = (byte) (-1);
                    byte b10 = (byte) (b5 + 1);
                    objE4 = e.a(1217 - (ViewConfiguration.getKeyRepeatDelay() >> 16), 19 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), (char) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), 1794125508, false, $$e(b5, b10, b10), new Class[]{cls});
                }
                Long l2 = (Long) ((Method) objE4).invoke(null, objArr5);
                l2.longValue();
                Object[] objArr6 = {l2, Long.valueOf(i5), Long.valueOf(e), Integer.valueOf(c2)};
                Object objE5 = e.e(1318219869);
                if (objE5 == null) {
                    int i13 = 2099 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1));
                    int defaultSize = View.getDefaultSize(0, 0) + 19;
                    char cResolveSize = (char) (60986 - View.resolveSize(0, 0));
                    byte b11 = (byte) (-1);
                    byte b12 = (byte) (-b11);
                    String str$$e2 = $$e(b11, b12, (byte) (b12 - 1));
                    Class cls3 = Long.TYPE;
                    objE5 = e.a(i13, defaultSize, cResolveSize, -386512572, false, str$$e2, new Class[]{cls3, cls3, cls3, cls});
                }
                jArr[i5] = ((Long) ((Method) objE5).invoke(null, objArr6)).longValue();
                Object[] objArr7 = {oVar, oVar};
                Object objE6 = e.e(-171558535);
                if (objE6 == null) {
                    objE6 = e.a((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 2385, 18 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), (char) (View.combineMeasuredStates(0, 0) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                }
                ((Method) objE6).invoke(null, objArr7);
            }
            $11 = ($10 + 93) % 128;
            i4 = 0;
            cause = th2.getCause();
            if (cause != null) {
                throw th2;
            }
            throw cause;
        }
        char[] cArr = new char[i2];
        oVar.a = 0;
        while (true) {
            int i14 = oVar.a;
            if (i14 >= i2) {
                objArr[0] = new String(cArr);
                return;
            }
            int i15 = $11 + 93;
            $10 = i15 % 128;
            if (i15 % 2 != 0) {
                cArr[i14] = (char) jArr[i14];
                Object[] objArr8 = {oVar, oVar};
                Object objE7 = e.e(-171558535);
                if (objE7 == null) {
                    objE7 = e.a((Process.myPid() >> 22) + 2386, 18 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), (char) ((CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                }
                ((Method) objE7).invoke(null, objArr8);
                throw null;
            }
            cArr[i14] = (char) jArr[i14];
            Object[] objArr9 = {oVar, oVar};
            Object objE8 = e.e(-171558535);
            if (objE8 == null) {
                objE8 = e.a(2386 - Color.green(0), 17 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), (char) ((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
            }
            ((Method) objE8).invoke(null, objArr9);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0525  */
    /* JADX WARN: Code duplicated, block: B:32:0x052b  */
    /* JADX WARN: Code duplicated, block: B:34:0x0592 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x0593  */
    public static Object[] e(Context context, int i, int i2, int i3) throws Throwable {
        Object[] objArr;
        int i4;
        Object[] objArr2;
        int i5;
        boolean zEquals;
        char c2;
        int i10 = 4;
        if (context == null) {
            Object[] objArr3 = {new int[]{i}, new int[]{i}, null, new int[1]};
            int startUptimeMillis = (int) Process.getStartUptimeMillis();
            int i11 = (-1320474332) + (((~(520343812 | startUptimeMillis)) | 207369632) * 672);
            int i12 = ~startUptimeMillis;
            int i13 = i11 + (((~(startUptimeMillis | 207369632)) | (~((-520343813) | i12))) * (-672)) + (((~((-207369633) | i12)) | 6038688) * 672);
            int i14 = i13 * (-494);
            int i15 = (i14 << 1) - i14;
            int i16 = -(-((~i13) * (-495)));
            int i17 = (i15 ^ i16) + ((i16 & i15) << 1);
            int i18 = ~i;
            int i19 = -(-(i18 * 495));
            int i20 = ((i17 | i19) << 1) - (i19 ^ i17);
            int i21 = ~i13;
            int i22 = ~(((-1) ^ i21) | i21);
            int i23 = ~i;
            int i24 = ~i23;
            int i25 = -(-(((i22 & i24) | (i22 ^ i24)) * 495));
            int i26 = (i20 ^ i25) + ((i25 & i20) << 1);
            int i27 = i26 * (-515);
            int i28 = -(-(i3 * 517));
            int i29 = (i27 ^ i28) + ((i27 & i28) << 1);
            int i30 = ~i3;
            int i31 = ~((i30 ^ i) | (i30 & i));
            int i32 = ~((i18 ^ i26) | (i18 & i26));
            int i33 = (i31 & i32) | (i31 ^ i32);
            int i34 = ~(i23 | i3);
            int i35 = -(-(((i33 & i34) | (i33 ^ i34)) * (-516)));
            int i36 = (i29 ^ i35) + ((i35 & i29) << 1);
            int i37 = ~i26;
            int i38 = ~(i | (i30 & i37) | (i37 ^ i30));
            int i39 = (i37 ^ i23) | (i23 & i37);
            int i40 = -(-((i38 | (~((i39 & i3) | (i39 ^ i3)))) * 516));
            int i41 = (i36 ^ i40) + ((i40 & i36) << 1);
            int i42 = ~((~i26) | i3);
            int i43 = ~((i3 & i18) | (i18 ^ i3));
            int i44 = -(-(((i42 & i43) | (i42 ^ i43)) * 516));
            int i45 = (i41 ^ i44) + ((i44 & i41) << 1);
            int i46 = i45 << 13;
            int i47 = (i46 | i45) & (~(i45 & i46));
            int i48 = i47 >>> 17;
            int i49 = (i47 | i48) & (~(i47 & i48));
            int i50 = i49 << 5;
            ((int[]) objArr3[3])[0] = (i49 | i50) & (~(i49 & i50));
            return objArr3;
        }
        int i51 = c;
        a = ((i51 ^ 5) + ((i51 & 5) << 1)) % 128;
        try {
            int iRgb = Color.rgb(0, 0, 0);
            int i52 = (iRgb ^ 16777216) + ((iRgb & 16777216) << 1);
            int i53 = -View.resolveSize(0, 0);
            int i54 = (int) Runtime.getRuntime().totalMemory();
            int i55 = (i53 * 522) - 11960;
            int i56 = ~i54;
            int i57 = ((~((i56 & 23) | (i56 ^ 23))) | i53) * (-1042);
            int i58 = (((i55 | i57) << 1) - (i55 ^ i57)) + (((i54 ^ 23) | (i54 & 23)) * 521);
            int i59 = ~i53;
            int i60 = (~((i59 & (-24)) | (i59 ^ (-24)))) | (~((~i53) | i54));
            int i61 = ~i54;
            int i62 = (i53 & i61) | (i61 ^ i53);
            int i63 = ~((i62 & 23) | (i62 ^ 23));
            int i64 = ((i63 & i60) | (i60 ^ i63)) * 521;
            Object[] objArr4 = new Object[1];
            b(i52, (i58 ^ i64) + ((i64 & i58) << 1), (char) Color.blue(0), objArr4);
            Class<?> cls = Class.forName((String) objArr4[0]);
            int i65 = 21 - (~(SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)));
            int i66 = -Color.blue(0);
            int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
            int i67 = i66 * (-433);
            int i68 = (i67 ^ (-3888)) + ((i67 & (-3888)) << 1);
            int i69 = ~i66;
            int i70 = ~iElapsedRealtime;
            int i71 = ~((i69 ^ i70) | (i69 & i70));
            int i72 = ~(((-19) ^ iElapsedRealtime) | ((-19) & iElapsedRealtime));
            int i73 = ((i71 ^ i72) | (i72 & i71)) * 217;
            int i74 = (i68 ^ i73) + ((i73 & i68) << 1);
            int i75 = ~i66;
            int i76 = ~((i75 & (-19)) | (i75 ^ (-19)));
            int i77 = ~((iElapsedRealtime & i69) | (i69 ^ iElapsedRealtime));
            int i78 = -(-(((i76 & i77) | (i76 ^ i77)) * 217));
            int i79 = ((i74 | i78) << 1) - (i78 ^ i74);
            int i80 = ~(((-19) ^ i70) | ((-19) & i70));
            Object[] objArr5 = new Object[1];
            b(i65, (i79 - (~(-(-(((i80 & i66) | (i66 ^ i80)) * 217))))) - 1, (char) KeyEvent.getDeadChar(0, 0), objArr5);
            Object objInvoke = cls.getMethod((String) objArr5[0], null).invoke(context, null);
            int i81 = -(ViewConfiguration.getKeyRepeatTimeout() >> 16);
            int i82 = i81 * (-55);
            int i83 = (i82 & (-2255)) + (i82 | (-2255));
            int i84 = ~((i81 ^ i) | (i81 & i));
            int i85 = i83 + (((i84 & 41) | (i84 ^ 41)) * 56);
            int i86 = (~(i81 | 41)) * (-56);
            int i87 = (i85 ^ i86) + ((i86 & i85) << 1);
            int i88 = ~i;
            int i89 = ~((i88 ^ 41) | (i88 & 41));
            int i90 = ((i81 & i89) | (i81 ^ i89)) * 56;
            int i91 = (i87 & i90) + (i90 | i87);
            int pressedStateDuration = ViewConfiguration.getPressedStateDuration() >> 16;
            int i92 = pressedStateDuration * (-1335);
            int i93 = (i92 ^ (-22678)) + ((i92 & (-22678)) << 1);
            int i94 = ((~((pressedStateDuration ^ i) | (pressedStateDuration & i))) | (-35)) * (-668);
            int i95 = (i93 & i94) + (i94 | i93);
            int i96 = -(-(((~(((-35) ^ i) | ((-35) & i))) | pressedStateDuration) * 1336));
            int i97 = (i95 & i96) + (i96 | i95);
            int i98 = pressedStateDuration | i;
            int i99 = -(-(((i98 & (-35)) | (i98 ^ (-35))) * 668));
            Object[] objArr6 = new Object[1];
            b(i91, (i97 & i99) + (i99 | i97), (char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), objArr6);
            Class<?> cls2 = Class.forName((String) objArr6[0]);
            int i100 = 74 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1));
            int i101 = -TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING);
            int iNextInt = new Random().nextInt(1834102382);
            int i102 = (i101 * (-947)) + 4745;
            int i103 = ~i101;
            int i104 = ~(((-6) ^ iNextInt) | ((-6) & iNextInt));
            int i105 = ((i103 ^ i104) | (i103 & i104)) * (-948);
            int i106 = ((i102 | i105) << 1) - (i102 ^ i105);
            int i107 = ~i101;
            int i108 = -(-((~((~iNextInt) | (i107 & (-6)) | (i107 ^ (-6)))) * (-948)));
            int i109 = (i106 ^ i108) + ((i108 & i106) << 1) + (((i101 & (-6)) | (i101 ^ (-6))) * 948);
            int i110 = -Color.red(0);
            Object[] objArr7 = new Object[1];
            b(i100, i109, (char) ((i110 ^ 15168) + ((i110 & 15168) << 1)), objArr7);
            if ((cls2.getField((String) objArr7[0]).getInt(objInvoke) & 2) != 0) {
                int i111 = a;
                c = (i111 + 63) % 128;
                c = ((i111 & 91) + (i111 | 91)) % 128;
                objArr = new Object[]{new int[]{i}, new int[]{(i & (-2)) | (i88 & 1)}, null, new int[1]};
                int iElapsedRealtime2 = (int) SystemClock.elapsedRealtime();
                int i112 = ~iElapsedRealtime2;
                int i113 = (-1920553532) + (((~(iElapsedRealtime2 | 193845422)) | (~((-192940199) | i112)) | (-534773247)) * (-68)) + ((~((-340927825) | i112)) * (-68)) + (((~((-193845423) | i112)) | (-533868023)) * 68) + 16;
                int priority = Thread.currentThread().getPriority();
                int i114 = i113 * 46;
                int i115 = -(-(i3 * 46));
                int i116 = (i114 ^ i115) + ((i114 & i115) << 1);
                int i117 = ~i3;
                int i118 = ~priority;
                int i119 = ~((i117 ^ i118) | (i117 & i118));
                int i120 = i116 + (((i119 & i113) | (i113 ^ i119)) * (-90));
                int i121 = ~((~i3) | priority);
                int i122 = ~(i113 | i3);
                i4 = i121 ^ i122;
                int i123 = -(-((i4 | (i121 & i122)) * (-45)));
                int i124 = (i120 & i123) + (i120 | i123);
                int i125 = ~(priority | (~i113));
                int i126 = ((i125 & i117) | (i117 ^ i125) | (~(i118 | i113))) * 45;
                int i127 = ((i124 | i126) << 1) - (i126 ^ i124);
                int i128 = i127 << 13;
                int i129 = (i128 | i127) & (~(i127 & i128));
                int i130 = i129 >>> 17;
                int i131 = ((~i129) & i130) | ((~i130) & i129);
                int i132 = i131 << 5;
                ((int[]) objArr[3])[0] = (i131 | i132) & (~(i131 & i132));
            } else {
                objArr = new Object[]{new int[]{i}, new int[]{i}, null, new int[1]};
                int i133 = ((~((-802819) | i)) * 521) + 1216380866 + (((~((-802819) | i88)) | 303276112) * 521);
                int iElapsedRealtime3 = (int) SystemClock.elapsedRealtime();
                int i134 = ~i133;
                int i135 = ~((i134 ^ iElapsedRealtime3) | (i134 & iElapsedRealtime3));
                int i136 = ~iElapsedRealtime3;
                i4 = i136 & i133;
                int i137 = ((i133 * 407) - (~(-(-((i135 | (~((i136 ^ i133) | i4))) * (-406)))))) - 1;
                int i138 = -(-((~((i134 & i136) | (i134 ^ i136))) * (-406)));
                int i139 = (i137 ^ i138) + ((i137 & i138) << 1);
                int i140 = ~(((-1) ^ iElapsedRealtime3) | iElapsedRealtime3);
                int i141 = ~iElapsedRealtime3;
                int i142 = ~((i133 & i141) | (i141 ^ i133));
                int i143 = -(-(((i142 & i140) | (i140 ^ i142)) * 406));
                int i144 = -(-((i139 & i143) + (i143 | i139)));
                int i145 = (i3 ^ i144) + ((i144 & i3) << 1);
                int i146 = i145 << 13;
                int i147 = (i146 & (~i145)) | ((~i146) & i145);
                int i148 = i147 >>> 17;
                int i149 = ((~i147) & i148) | ((~i148) & i147);
                int i150 = i149 << 5;
                ((int[]) objArr[3])[0] = ((~i149) & i150) | ((~i150) & i149);
                int i151 = a;
                c = ((i151 & 73) + (i151 | 73)) % 128;
            }
            if (((int[]) objArr[1])[0] != i) {
                return objArr;
            }
            try {
                Object objE = e.e(1423865670);
                if (objE == null) {
                    int iRgb2 = (-16775420) - Color.rgb(0, 0, 0);
                    int keyRepeatDelay = (ViewConfiguration.getKeyRepeatDelay() >> 16) + 20;
                    char keyRepeatDelay2 = (char) (ViewConfiguration.getKeyRepeatDelay() >> 16);
                    byte b = (byte) ($$b & 1);
                    byte b2 = (byte) (b - 1);
                    Object[] objArr8 = new Object[1];
                    f(b, b2, b2, objArr8);
                    objE = e.a(iRgb2, keyRepeatDelay, keyRepeatDelay2, -222671265, false, (String) objArr8[0], new Class[0]);
                }
                Set set = (Set) ((Method) objE).invoke(null, null);
                Object objE2 = e.e(-1759989526);
                if (objE2 == null) {
                    int iMakeMeasureSpec = 1796 - View.MeasureSpec.makeMeasureSpec(0, 0);
                    int iResolveSizeAndState = 20 - View.resolveSizeAndState(0, 0, 0);
                    char tapTimeout = (char) (ViewConfiguration.getTapTimeout() >> 16);
                    byte b3 = (byte) ($$b & 2);
                    byte b4 = (byte) (b3 - 2);
                    Object[] objArr9 = new Object[1];
                    f(b3, b4, b4, objArr9);
                    objE2 = e.a(iMakeMeasureSpec, iResolveSizeAndState, tapTimeout, 830245363, false, (String) objArr9[0], null);
                }
                if (!set.contains(((Field) objE2).get(null))) {
                    Object objE3 = e.e(-1758142484);
                    if (objE3 == null) {
                        int iNormalizeMetaState = KeyEvent.normalizeMetaState(0) + 1796;
                        int iResolveOpacity = Drawable.resolveOpacity(0, 0) + 20;
                        char cGreen = (char) Color.green(0);
                        byte b5 = (byte) 0;
                        byte b10 = b5;
                        Object[] objArr10 = new Object[1];
                        f(b5, b10, b10, objArr10);
                        objE3 = e.a(iNormalizeMetaState, iResolveOpacity, cGreen, 827385589, false, (String) objArr10[0], null);
                    }
                    if (set.contains(((Field) objE3).get(null))) {
                        if (Build.VERSION.SDK_INT == 30) {
                            int i152 = a;
                            c = (i152 + 123) % 128;
                            int[] iArr = new int[1];
                            objArr2 = new Object[]{new int[]{i}, new int[]{i}, null, iArr};
                            int i153 = (i3 - (~(-(-((((-639097312) + (((~(i | 264489811)) | (-463223634)) * (-668))) + ((264489811 | (~((-463223634) | i))) * 1336)) + ((i | (-270282753)) * 668)))))) - 1;
                            int i154 = i153 << 13;
                            int i155 = ((~i153) & i154) | ((~i154) & i153);
                            int i156 = i155 >>> 17;
                            int i157 = ((~i155) & i156) | ((~i156) & i155);
                            int i158 = i157 << 5;
                            iArr[0] = ((~i157) & i158) | ((~i158) & i157);
                            i5 = i152 + 21;
                            c = i5 % 128;
                            if (i5 % 2 != 0) {
                                return objArr2;
                            }
                            throw null;
                        }
                    }
                } else if (Build.VERSION.SDK_INT == 30) {
                    int i159 = a;
                    c = (i159 + 123) % 128;
                    int[] iArr2 = new int[1];
                    objArr2 = new Object[]{new int[]{i}, new int[]{i}, null, iArr2};
                    int i1510 = (i3 - (~(-(-((((-639097312) + (((~(i | 264489811)) | (-463223634)) * (-668))) + ((264489811 | (~((-463223634) | i))) * 1336)) + ((i | (-270282753)) * 668)))))) - 1;
                    int i1511 = i1510 << 13;
                    int i1512 = ((~i1510) & i1511) | ((~i1511) & i1510);
                    int i1513 = i1512 >>> 17;
                    int i1514 = ((~i1512) & i1513) | ((~i1513) & i1512);
                    int i1515 = i1514 << 5;
                    iArr2[0] = ((~i1514) & i1515) | ((~i1515) & i1514);
                    i5 = i159 + 21;
                    c = i5 % 128;
                    if (i5 % 2 != 0) {
                        return objArr2;
                    }
                    throw null;
                }
                if ((i2 & 32) == 0) {
                    try {
                        try {
                            if (Build.VERSION.SDK_INT > 33) {
                                int i160 = c;
                                a = ((i160 & 103) + (i160 | 103)) % 128;
                                int i161 = -(ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1));
                                int i162 = (i161 & 81) + (i161 | 81);
                                int capsMode = TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                                Object[] objArr11 = new Object[1];
                                b(i162, (capsMode & 28) + (capsMode | 28), (char) ((-2) - ((-(-(AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)))) ^ (-1))), objArr11);
                                try {
                                    Object[] objArr12 = {(String) objArr11[0]};
                                    Object objE4 = e.e(773850162);
                                    if (objE4 == null) {
                                        int iMyTid = (Process.myTid() >> 22) + 2099;
                                        int jumpTapTimeout = (ViewConfiguration.getJumpTapTimeout() >> 16) + 19;
                                        char c3 = (char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 60985);
                                        byte b11 = (byte) ($$b & 1);
                                        byte b12 = (byte) (b11 - 1);
                                        Object[] objArr13 = new Object[1];
                                        f(b11, b12, b12, objArr13);
                                        objE4 = e.a(iMyTid, jumpTapTimeout, c3, -2008793813, false, (String) objArr13[0], new Class[]{String.class});
                                    }
                                    long jLongValue = ((Long) ((Method) objE4).invoke(null, objArr12)).longValue();
                                    long j = -569037140;
                                    long j2 = 471;
                                    long j3 = (j2 * j) + (j2 * jLongValue);
                                    long j4 = -470;
                                    i4 = i88;
                                    long j5 = -1;
                                    long j10 = jLongValue ^ j5;
                                    long j11 = i;
                                    long j12 = (((j11 ^ j5) | j) | jLongValue) ^ j5;
                                    long j13 = j3 + ((j | jLongValue) * j4) + (j4 * ((((j ^ j5) | j10) ^ j5) | ((j10 | j11) ^ j5) | j12)) + (((long) 470) * ((j5 ^ ((j10 | j) | j11)) | j12)) + ((long) 1477571588);
                                    int i163 = ((int) (j13 >> 32)) & ((-595971737) + (((~(i4 | (-1304954085))) | 1283982432 | (~(1573758452 | i))) * 717) + (((~((-1304954085) | i)) | (~(1573758452 | i4)) | 1283982432) * 717));
                                    int i164 = (int) j13;
                                    int iElapsedRealtime4 = (int) SystemClock.elapsedRealtime();
                                    int i165 = ~iElapsedRealtime4;
                                    zEquals = (i163 | (i164 & (((2055568080 + (((~(1442712054 | i165)) | 5485644) * 226)) + (((~(i165 | 1442823678)) | ((~((-5485645) | iElapsedRealtime4)) | 5374020)) * (-113))) + ((~(iElapsedRealtime4 | 1442712054)) * 113)))) == 1;
                                } catch (Throwable th2) {
                                    Throwable cause = th2.getCause();
                                    if (cause != null) {
                                        throw cause;
                                    }
                                    throw th2;
                                }
                            } else {
                                i4 = i88;
                                int i166 = -Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING);
                                int i167 = ((i166 | 107) << 1) - (i166 ^ 107);
                                int i168 = -(ViewConfiguration.getScrollDefaultDelay() >> 16);
                                int i169 = (i168 ^ 13) + ((i168 & 13) << 1);
                                int i170 = -Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING);
                                int i171 = (i170 * (-495)) - 19364895;
                                int i172 = ~((~i170) | (-39122));
                                int i173 = ~i170;
                                int i174 = ~((i173 ^ i) | (i173 & i));
                                int i175 = ((i172 & i174) | (i172 ^ i174)) * 992;
                                int i176 = (i171 ^ i175) + ((i171 & i175) << 1);
                                int i177 = ~(((-39122) & i173) | (i173 ^ (-39122)));
                                int i178 = ~(i173 | i);
                                int i179 = (i177 & i178) | (i177 ^ i178);
                                int i180 = (i4 & i170) | (i4 ^ i170);
                                int i181 = ~((i180 & 39121) | (i180 ^ 39121));
                                int i182 = -(-(((i181 & i179) | (i179 ^ i181)) * (-496)));
                                Object[] objArr14 = new Object[1];
                                b(i167, i169, (char) ((((i176 & i182) + (i182 | i176)) - (~(-(-((i | 39121) * 496))))) - 1), objArr14);
                                try {
                                    Object[] objArr15 = {(String) objArr14[0]};
                                    Object objE5 = e.e(-1308941490);
                                    if (objE5 == null) {
                                        int modifierMetaStateMask = ((byte) KeyEvent.getModifierMetaStateMask()) + 977;
                                        int packedPositionType = ExpandableListView.getPackedPositionType(0L) + 19;
                                        char c4 = (char) (8784 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)));
                                        byte b13 = (byte) ($$b & 2);
                                        byte b14 = (byte) (b13 - 2);
                                        Object[] objArr16 = new Object[1];
                                        f(b13, b14, b14, objArr16);
                                        objE5 = e.a(modifierMetaStateMask, packedPositionType, c4, 396302935, false, (String) objArr16[0], new Class[]{String.class});
                                    }
                                    Object objInvoke2 = ((Method) objE5).invoke(null, objArr15);
                                    int iKeyCodeFromString = KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING);
                                    int i183 = (iKeyCodeFromString & 121) + (iKeyCodeFromString | 121);
                                    int capsMode2 = TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                                    int iMyTid2 = Process.myTid();
                                    int i184 = capsMode2 * (-520);
                                    int i185 = (i184 & 522) + (i184 | 522);
                                    int i186 = ~capsMode2;
                                    int i187 = i186 | 1;
                                    int i188 = i185 + ((~((i187 & iMyTid2) | (i187 ^ iMyTid2))) * 521);
                                    int i189 = (~(((-2) ^ capsMode2) | ((-2) & capsMode2))) * (-1042);
                                    int i190 = ((i188 | i189) << 1) - (i188 ^ i189);
                                    int i191 = ~((-2) | capsMode2);
                                    int i192 = ~iMyTid2;
                                    int i193 = (i192 & i186) | (i186 ^ i192);
                                    int i194 = ~((i193 & 1) | (i193 ^ 1));
                                    int i195 = ((i194 & i191) | (i191 ^ i194)) * 521;
                                    int i196 = ((i190 | i195) << 1) - (i195 ^ i190);
                                    int i197 = -(ViewConfiguration.getKeyRepeatTimeout() >> 16);
                                    int i198 = (i197 * 71) - 1927653;
                                    int i199 = ~i197;
                                    int i200 = (i199 & 27937) | (i199 ^ 27937);
                                    int i201 = -(-(((~i200) | (~((i ^ 27937) | (i & 27937)))) * (-140)));
                                    int i202 = (i198 ^ i201) + ((i198 & i201) << 1);
                                    int i203 = (i197 ^ 27937) | (i197 & 27937);
                                    int i204 = (~((i203 & i) | (i203 ^ i))) * 70;
                                    int i205 = ((i202 | i204) << 1) - (i204 ^ i202);
                                    int i206 = ~i200;
                                    int i207 = ~(((-27938) & i197) | ((-27938) ^ i197));
                                    int i208 = (i206 & i207) | (i206 ^ i207);
                                    int i209 = ~((i197 & i) | (i197 ^ i));
                                    char c5 = (char) (i205 + (((i209 & i208) | (i208 ^ i209)) * 70));
                                    Object[] objArr17 = new Object[1];
                                    b(i183, i196, c5, objArr17);
                                    zEquals = objInvoke2.equals((String) objArr17[0]);
                                    int i210 = c;
                                    a = ((i210 & 1) + (i210 | 1)) % 128;
                                } catch (Throwable th3) {
                                    Throwable cause2 = th3.getCause();
                                    if (cause2 != null) {
                                        throw cause2;
                                    }
                                    throw th3;
                                }
                            }
                        } catch (Exception unused) {
                            zEquals = false;
                        }
                    } catch (Exception unused2) {
                        i4 = i88;
                    }
                    if (zEquals) {
                        c = (a + 113) % 128;
                        Object[] objArr18 = {new int[]{i}, new int[]{(i & (-11)) | (i4 & 10)}, null, new int[1]};
                        int iMyUid = Process.myUid();
                        int i211 = ((((~((-1013671552) | iMyUid)) | 269174362) * (-283)) - 405353438) + ((~(iMyUid | (-744497190))) * 283);
                        int i212 = ~i211;
                        int i213 = ((-17) ^ i212) | ((-17) & i212);
                        int i214 = ~((i213 & i) | (i213 ^ i));
                        int i215 = (i4 ^ 16) | (i4 & 16);
                        int i216 = ~((i215 & i211) | (i215 ^ i211));
                        int i217 = (-5072) + (i211 * 319) + (((i214 & i216) | (i214 ^ i216)) * (-318));
                        int i218 = ~i211;
                        int i219 = ~((i218 & 16) | (i218 ^ 16));
                        int i220 = ~(i | 16);
                        int i221 = -(-(((i219 & i220) | (i219 ^ i220)) * (-318)));
                        int i222 = -(-((((i217 | i221) << 1) - (i221 ^ i217)) + ((i212 | (~((i & (-17)) | ((-17) ^ i)))) * 318)));
                        int i223 = ((i3 | i222) << 1) - (i222 ^ i3);
                        int i224 = i223 << 13;
                        int i225 = (i224 & (~i223)) | ((~i224) & i223);
                        int i226 = i225 >>> 17;
                        int i227 = ((~i225) & i226) | ((~i226) & i225);
                        int i228 = i227 << 5;
                        ((int[]) objArr18[3])[0] = ((~i227) & i228) | ((~i228) & i227);
                        return objArr18;
                    }
                    c2 = 0;
                    i10 = 4;
                } else {
                    i4 = i88;
                    c2 = 0;
                }
                Object[] objArr19 = new Object[i10];
                int[] iArr3 = new int[1];
                objArr19[c2] = iArr3;
                int[] iArr4 = new int[1];
                objArr19[1] = iArr4;
                objArr19[3] = new int[1];
                iArr3[c2] = i;
                iArr4[c2] = i;
                objArr19[2] = null;
                int priority2 = Thread.currentThread().getPriority();
                int i229 = ~priority2;
                int i230 = (~((-528778693) | i229)) | 335807748 | (~(198934752 | i229));
                int i231 = 2062109724 + (((~(priority2 | (-5963809))) | i230) * 590) + (i230 * (-1180)) + (((~((-198934753) | i229)) | (~(i229 | 528778692))) * 590);
                int iElapsedRealtime5 = (int) SystemClock.elapsedRealtime();
                int i232 = i231 * 407;
                int i233 = (i232 << 1) - i232;
                int i234 = ~i231;
                int i235 = ~((i234 & iElapsedRealtime5) | (i234 ^ iElapsedRealtime5));
                int i236 = ~iElapsedRealtime5;
                int i237 = ~(i236 | i231);
                int i238 = (i233 - (~(((i235 & i237) | (i235 ^ i237)) * (-406)))) - 1;
                int i239 = ~i231;
                int i240 = (~((i239 & i236) | (i239 ^ i236))) * (-406);
                int i241 = (i238 & i240) + (i240 | i238);
                int i242 = ~(iElapsedRealtime5 | ((-1) ^ iElapsedRealtime5));
                int i243 = ~((i236 ^ i231) | (i236 & i231));
                int i244 = ((i242 & i243) | (i242 ^ i243)) * 406;
                int i245 = ((i241 | i244) << 1) - (i244 ^ i241);
                int i246 = i245 * (-209);
                int i247 = -(-(i3 * (-209)));
                int i248 = (i246 & i247) + (i246 | i247);
                int i249 = ~i245;
                int i250 = ~i3;
                int i251 = -(-((~((i249 ^ i250) | (i249 & i250))) * 210));
                int i252 = (i248 ^ i251) + ((i248 & i251) << 1);
                int i253 = ~((i250 ^ i4) | (i250 & i4));
                int i254 = ~((i249 & i) | (i249 ^ i));
                int i255 = -(-(((i254 & i253) | (i253 ^ i254)) * 210));
                int i256 = (i252 ^ i255) + ((i255 & i252) << 1);
                int i257 = (~i245) | i4;
                int i258 = ~((i3 & i257) | (i257 ^ i3));
                int i259 = (i250 ^ i245) | (i245 & i250);
                int i260 = ~((i & i259) | (i259 ^ i));
                int i261 = i256 + (((i260 & i258) | (i258 ^ i260)) * 210);
                int i262 = i261 << 13;
                int i263 = (i262 | i261) & (~(i261 & i262));
                int i264 = i263 ^ (i263 >>> 17);
                int i265 = i264 << 5;
                ((int[]) objArr19[3])[0] = (i264 | i265) & (~(i264 & i265));
                int i266 = a;
                int i267 = ((i266 | 123) << 1) - (i266 ^ 123);
                c = i267 % 128;
                if (i267 % 2 != 0) {
                    return objArr19;
                }
                throw null;
            } catch (Throwable th4) {
                Throwable cause3 = th4.getCause();
                if (cause3 != null) {
                    throw cause3;
                }
                throw th4;
            }
        } catch (Throwable th5) {
            Throwable cause4 = th5.getCause();
            if (cause4 != null) {
                throw cause4;
            }
            throw th5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void f(short r6, byte r7, int r8, java.lang.Object[] r9) {
        /*
            byte[] r0 = com.assaabloy.seos.access.auth.DisabledPrivacyKeyset.$$a
            int r8 = r8 * 2
            int r8 = 1 - r8
            int r7 = r7 * 4
            int r7 = 3 - r7
            int r6 = 100 - r6
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L14
            r3 = r8
            r4 = r2
            goto L28
        L14:
            r3 = r2
        L15:
            int r4 = r3 + 1
            byte r5 = (byte) r6
            int r7 = r7 + 1
            r1[r3] = r5
            if (r4 != r8) goto L26
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L26:
            r3 = r0[r7]
        L28:
            int r6 = r6 + r3
            r3 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.auth.DisabledPrivacyKeyset.f(short, byte, int, java.lang.Object[]):void");
    }

    static void init$0() {
        $$a = new byte[]{116, 29, -65, -81};
        $$b = 191;
    }

    static void init$1() {
        $$c = new byte[]{27, -48, 39, -59};
        $$d = 38;
    }

    @Override // com.assaabloy.seos.access.auth.PrivacyKeyset
    public final byte keyReference() {
        int i = a;
        int i2 = i + 49;
        c = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        byte b = this.keyRef;
        c = (i + 21) % 128;
        return b;
    }

    @Override // com.assaabloy.seos.access.auth.PrivacyKeyset
    public final SymmetricKeyPair privacyKeys(EncryptionAlgorithm encryptionAlgorithm) {
        throw new SeosException("Disabled privacy key does not support privacy cryptography");
    }
}
