package com.assaabloy.seos.access;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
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
import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.domain.KeyNumber;
import com.assaabloy.seos.access.internal.util.DataValidator;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.i;
import com.e.b.k;
import com.e.b.l;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.Random;

/* JADX INFO: loaded from: classes13.dex */
public class TerminalAkeParameters {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int a;
    private static short[] b;
    private static int c;
    private static int d;
    private static byte[] e;
    private static boolean f;
    private static char[] g;
    private static boolean h;
    private static int i;
    private static int j;
    private static int o;
    private final Boolean cardGlobalKey;
    private final KeyNumber cardKeyNumber;
    private final SeosConnection cardSeosConnection;
    private final SessionParameters cardSessionParameters;
    private final Boolean terminalGlobalKey;
    private final KeyNumber terminalKeyNumber;
    private Session terminalSession;

    public static class Builder {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static char a;
        private static char b;
        private static char c;
        private static char d;
        private static int e;
        private static byte[] f;
        private static int g;
        private static short[] h;
        private static int i;
        private static int j;
        private static int m;
        private SeosConnection cardApduConnection;
        private boolean cardGlobalKey;
        private KeyNumber cardKeyNumber;
        private SessionParameters cardSessionParameters;
        private boolean terminalGlobalKey;
        private KeyNumber terminalKeyNumber;

        /* JADX WARN: Code duplicated, block: B:10:0x0023  */
        /* JADX WARN: Code duplicated, block: B:8:0x001d  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0028). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(byte r6, short r7, short r8) {
            /*
                byte[] r0 = com.assaabloy.seos.access.TerminalAkeParameters.Builder.$$a
                int r8 = r8 + 98
                int r6 = r6 + 4
                int r7 = r7 * 2
                int r1 = r7 + 1
                byte[] r1 = new byte[r1]
                r2 = 0
                if (r0 != 0) goto L13
                r3 = r8
                r4 = r2
                r8 = r6
                goto L28
            L13:
                r3 = r2
            L14:
                int r6 = r6 + 1
                byte r4 = (byte) r8
                r1[r3] = r4
                int r4 = r3 + 1
                if (r3 != r7) goto L23
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L23:
                r3 = r0[r6]
                r5 = r8
                r8 = r6
                r6 = r5
            L28:
                int r6 = r6 + r3
                r3 = r8
                r8 = r6
                r6 = r3
                r3 = r4
                goto L14
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.TerminalAkeParameters.Builder.$$c(byte, short, short):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            j = 0;
            m = 1;
            b = (char) 29456;
            a = (char) 26459;
            c = (char) 27904;
            d = (char) 20627;
            e = -547260167;
            g = 1280141337;
            i = 2104075615;
            f = new byte[]{31, -16, 18, -27, 28, -49, -10, 89, -27, -22, 18, -27, 28, -17, -42, 41, 24, 25, 30, SeosApduFactory.INS_REMOVE, SeosApduFactory.INS_CORE_ADMINISTRATION, -18, -2, 13, -11, 0, -2, -25, 27, 13, -11, 5, -5, -15, -30, 47, -4, 13, -96, 83, -85, 94, -96, -71, 69, 83, -85, 91, SeosApduFactory.INS_SELECT_ADF, -81, -68, -113, 108, 80, -17, 23, -85, SeosApduFactory.INS_SELECT_AID, 92, -85, 82, -95, -104, 103, 86, 87, 80, -93, 91, -96, -8, 10, -10, 39, 73, SeosApduFactory.INS_GEN_ASYMMETRIC_KEY_PAIR, -69, -87, 73, -67, 68, -84, -97, 123, SeosApduFactory.INS_GEN_ASYMMETRIC_KEY_PAIR, -8, 0, -68, -77, 75, -68, 69, -74, -113, 112, SeosApduFactory.INS_AMR, 64, SeosApduFactory.INS_GEN_ASYMMETRIC_KEY_PAIR, -76, 76, -73, 87, -96, 79, 126, -109, -66, -76, 120, -100, -76, 44, 44, 44, 44, 44, 44};
        }

        public static Object[] d(Context context, int i2, int i3) {
            char c2;
            int i4 = i2;
            Class<String> cls = String.class;
            int i5 = 0;
            if (context == null) {
                int[] iArr = new int[1];
                Object[] objArr = {new int[]{i4}, new int[]{i4}, null, iArr};
                int i10 = ~i4;
                int i11 = (-722836020) + ((~((-35545177) | i10)) * 433) + (((~(54420185 | i4)) | (-782133631)) * (-433)) + (((~((-782133631) | i4)) | 18875009) * 433);
                int i12 = ~i11;
                int i13 = (i11 * (-665)) + (i3 * 334) + (i12 * (-333));
                int i14 = ~(i10 | (~i11));
                int i15 = ~(i3 | i4);
                int i16 = ((i14 & i15) | (i14 ^ i15)) * 333;
                int i17 = ((i13 | i16) << 1) - (i16 ^ i13);
                int i18 = ~((i12 ^ i4) | (i12 & i4));
                int i19 = ~i4;
                int i20 = ~((i19 & i3) | (i19 ^ i3));
                int i21 = -(-(((i20 & i18) | (i18 ^ i20)) * 333));
                int i22 = (i17 ^ i21) + ((i21 & i17) << 1);
                int i23 = i22 << 13;
                int i24 = (i23 | i22) & (~(i22 & i23));
                int i25 = i24 >>> 17;
                int i26 = ((~i24) & i25) | ((~i25) & i24);
                int i27 = i26 << 5;
                iArr[0] = ((~i26) & i27) | ((~i27) & i26);
                return objArr;
            }
            try {
                Object[] objArr2 = new Object[1];
                k("ꢂ䴥Ꙉ軹䔿몪쭕唝仩柊䙀\uecd8♙趯\ue20a펢䝓쑑컇䖏셺\uec7c鑬ᔚޱߝ䪺狳锅탕䙀\uecd8洨䆊\u0c5c\uead6꧷〵", (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 38, objArr2);
                Object[] objArr3 = (Object[]) Array.newInstance(Class.forName((String) objArr2[0]), 2);
                c2 = 3;
                try {
                    Object[] objArr4 = new Object[1];
                    k("䝐牒昞ᬽ\ue976\uda6a\ue0ca쥨ᯰ좼玾旁財雵Ｆ\udaa6⚵Ⲻ昞ᬽ\ue976\uda6a\ue0ca쥨ᯰ좼力\ue98e僑坥鹦ߴ", 31 - (Process.myTid() >> 22), objArr4);
                    try {
                        Object[] objArr5 = {(String) objArr4[0]};
                        int fadingEdgeLength = ViewConfiguration.getFadingEdgeLength() >> 16;
                        int i28 = ((fadingEdgeLength | 38) << 1) - (fadingEdgeLength ^ 38);
                        Object[] objArr6 = new Object[1];
                        k("ꢂ䴥Ꙉ軹䔿몪쭕唝仩柊䙀\uecd8♙趯\ue20a펢䝓쑑컇䖏셺\uec7c鑬ᔚޱߝ䪺狳锅탕䙀\uecd8洨䆊\u0c5c\uead6꧷〵", i28, objArr6);
                        objArr3[0] = Class.forName((String) objArr6[0]).getDeclaredConstructor(cls).newInstance(objArr5);
                        int i29 = -(ViewConfiguration.getDoubleTapTimeout() >> 16);
                        int i30 = ((i29 | 31) << 1) - (i29 ^ 31);
                        Object[] objArr7 = new Object[1];
                        k("╗ꛖआ㗤⚵Ⲻ昞ᬽ\ue976\uda6a\ue0ca쥨ᯰ좼力\ue98eᏇ\udac8諠ⱇ\udb47뽺ᖆ㗏맷ᛅ᳦呧伖◕ਸ嶚", i30, objArr7);
                        try {
                            Object[] objArr8 = {(String) objArr7[0]};
                            Object[] objArr9 = new Object[1];
                            k("ꢂ䴥Ꙉ軹䔿몪쭕唝仩柊䙀\uecd8♙趯\ue20a펢䝓쑑컇䖏셺\uec7c鑬ᔚޱߝ䪺狳锅탕䙀\uecd8洨䆊\u0c5c\uead6꧷〵", 37 - (~(-Gravity.getAbsoluteGravity(0, 0))), objArr9);
                            objArr3[1] = Class.forName((String) objArr9[0]).getDeclaredConstructor(cls).newInstance(objArr8);
                            try {
                                int windowTouchSlop = ViewConfiguration.getWindowTouchSlop() >> 8;
                                int i31 = windowTouchSlop * (-445);
                                int i32 = ((i31 | (-744930751)) << 1) - (i31 ^ (-744930751));
                                int i33 = ~((~windowTouchSlop) | (-1825828652));
                                int i34 = ~i4;
                                int i35 = ~(((-1825828652) ^ i34) | ((-1825828652) & i34));
                                int i36 = (i32 - (~(((i33 ^ i35) | (i33 & i35)) * 446))) - 1;
                                int i37 = ~windowTouchSlop;
                                int i38 = ~((i37 ^ 1825828651) | (1825828651 & i37));
                                int i39 = ~(((-1825828652) ^ windowTouchSlop) | ((-1825828652) & windowTouchSlop) | i4);
                                int i40 = -(-(((i38 ^ i39) | (i39 & i38)) * 446));
                                int i41 = ((((i36 | i40) << 1) - (i40 ^ i36)) - (~(-(-((~((i37 ^ (-1825828652)) | (i37 & (-1825828652)))) * 446))))) - 1;
                                int threadPriority = Process.getThreadPriority(0);
                                int jumpTapTimeout = ViewConfiguration.getJumpTapTimeout() >> 16;
                                int iMyUid = Process.myUid();
                                int i42 = jumpTapTimeout * 70;
                                int i43 = (i42 & 231110856) + (i42 | 231110856);
                                int i44 = ~jumpTapTimeout;
                                int i45 = i43 + (((~((jumpTapTimeout ^ (-824495378)) | (jumpTapTimeout & (-824495378)) | iMyUid)) | (~((i44 ^ 824495377) | (i44 & 824495377) | iMyUid))) * 69);
                                int i46 = ~jumpTapTimeout;
                                int i47 = ~(i46 | (-824495378));
                                int i48 = ~((i46 ^ iMyUid) | (i46 & iMyUid));
                                int i49 = (i47 ^ i48) | (i48 & i47);
                                int i50 = ~(iMyUid | (-824495378));
                                int i51 = -(-(((i49 & i50) | (i49 ^ i50)) * (-69)));
                                int i52 = (((i45 & i51) + (i45 | i51)) - (~((~(824495377 | jumpTapTimeout)) * 69))) - 1;
                                int iKeyCodeFromString = KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING);
                                int i53 = iKeyCodeFromString * 253;
                                int i54 = (i53 ^ (-12397)) + ((i53 & (-12397)) << 1);
                                int i55 = ~iKeyCodeFromString;
                                int i56 = ~((i55 & 48) | (i55 ^ 48));
                                int i57 = ~i4;
                                int i58 = ~((48 ^ i57) | (48 & i57));
                                int i59 = (i56 ^ i58) | (i56 & i58);
                                int i60 = (iKeyCodeFromString ^ (-49)) | (iKeyCodeFromString & (-49));
                                int i61 = (i60 ^ i4) | (i60 & i4);
                                int i62 = ~i61;
                                int i63 = ((i59 ^ i62) | (i59 & i62)) * (-252);
                                int i64 = (i54 & i63) + (i63 | i54);
                                int i65 = -(-((iKeyCodeFromString | (-49)) * (-252)));
                                int i66 = ((i64 | i65) << 1) - (i65 ^ i64);
                                int i67 = (48 ^ i34) | (48 & i34);
                                int i68 = -(-(((~((iKeyCodeFromString & i67) | (i67 ^ iKeyCodeFromString))) | (~i61)) * 252));
                                Object[] objArr10 = new Object[1];
                                l(i41, (short) ((((threadPriority | 20) << 1) - (threadPriority ^ 20)) >> 6), i52, (byte) ((i66 & i68) + (i68 | i66)), ImageFormat.getBitsPerPixel(0) - 29, objArr10);
                                Class<?> cls2 = Class.forName((String) objArr10[0]);
                                int gidForName = 1825828672 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING);
                                int threadPriority2 = Process.getThreadPriority(0);
                                int absoluteGravity = Gravity.getAbsoluteGravity(0, 0) - 824495372;
                                int i69 = -(-ExpandableListView.getPackedPositionType(0L));
                                int i70 = -Gravity.getAbsoluteGravity(0, 0);
                                int i71 = ((i70 | (-36)) << 1) - (i70 ^ (-36));
                                Object[] objArr11 = new Object[1];
                                l(gidForName, (short) (((threadPriority2 ^ 20) + ((threadPriority2 & 20) << 1)) >> 6), absoluteGravity, (byte) (((i69 | (-33)) << 1) - (i69 ^ (-33))), i71, objArr11);
                                Object objInvoke = cls2.getMethod((String) objArr11[0], null).invoke(context, null);
                                try {
                                    int i72 = -(ViewConfiguration.getPressedStateDuration() >> 16);
                                    int i73 = i72 * (-711);
                                    int i74 = ~(((-1825828652) ^ i72) | ((-1825828652) & i72));
                                    int i75 = ~((i57 ^ i72) | (i57 & i72));
                                    int i76 = (i73 ^ 440737475) + ((i73 & 440737475) << 1) + (((i74 ^ i75) | (i74 & i75)) * (-712));
                                    int i77 = ~(((-1825828652) & i57) | ((-1825828652) ^ i57) | i72);
                                    int i78 = 1825828651 | i72;
                                    int i79 = ~((i78 & i4) | (i78 ^ i4));
                                    int i80 = ((i76 + (((i77 & i79) | (i77 ^ i79)) * (-712))) - (~(-(-(((-1825828652) | (~(i72 | i34))) * 712))))) - 1;
                                    short sIndexOf = (short) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING);
                                    int i81 = -(-(PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)));
                                    int i82 = (i81 ^ (-824495378)) + ((i81 & (-824495378)) << 1);
                                    int minimumFlingVelocity = ViewConfiguration.getMinimumFlingVelocity() >> 16;
                                    int iMyUid2 = Process.myUid();
                                    int i83 = minimumFlingVelocity * (-375);
                                    int i84 = (i83 & 18375) + (i83 | 18375);
                                    int i85 = ~minimumFlingVelocity;
                                    int i86 = ~((i85 ^ 48) | (i85 & 48));
                                    int i87 = (iMyUid2 ^ i86) | (i86 & iMyUid2);
                                    int i88 = ~((minimumFlingVelocity ^ (-49)) | (minimumFlingVelocity & (-49)));
                                    int i89 = (i84 - (~(((i87 ^ i88) | (i87 & i88)) * 376))) - 1;
                                    int i90 = ~iMyUid2;
                                    int i91 = ~((i90 ^ minimumFlingVelocity) | (i90 & minimumFlingVelocity));
                                    int i92 = -(-(((i91 ^ i88) | (i88 & i91)) * (-376)));
                                    int i93 = ((i89 | i92) << 1) - (i89 ^ i92);
                                    int i94 = ~minimumFlingVelocity;
                                    int i95 = ~((i94 & iMyUid2) | (i94 ^ iMyUid2));
                                    int i96 = ((i95 & (-49)) | (i95 ^ (-49))) * 376;
                                    int iIndexOf = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
                                    int i97 = (iIndexOf ^ (-29)) + ((iIndexOf & (-29)) << 1);
                                    Object[] objArr12 = new Object[1];
                                    l(i80, sIndexOf, i82, (byte) (((i93 | i96) << 1) - (i96 ^ i93)), i97, objArr12);
                                    Class<?> cls3 = Class.forName((String) objArr12[0]);
                                    int i98 = -TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0);
                                    int i99 = ((i98 | 14) << 1) - (i98 ^ 14);
                                    Object[] objArr13 = new Object[1];
                                    k("侮➬喍詺㞚좀줚胹侮➬嘚꾠\u2ef9\uf522", i99, objArr13);
                                    try {
                                        Object[] objArr14 = {cls3.getMethod((String) objArr13[0], null).invoke(context, null), 64};
                                        int i100 = -TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0);
                                        int iUptimeMillis = (int) SystemClock.uptimeMillis();
                                        int i101 = (i100 * 477) - (-314766992);
                                        int i102 = ~i100;
                                        int i103 = ~((i102 & 1825828688) | (i102 ^ 1825828688));
                                        int i104 = ((-1825828689) & i100) | ((-1825828689) ^ i100);
                                        int i105 = ~(i104 | iUptimeMillis);
                                        int i106 = ((i103 ^ i105) | (i103 & i105)) * (-476);
                                        int i107 = (i101 & i106) + (i101 | i106);
                                        int i108 = -(-((~((i104 ^ iUptimeMillis) | (i104 & iUptimeMillis))) * 952));
                                        int i109 = (i107 ^ i108) + ((i108 & i107) << 1);
                                        int i110 = ~iUptimeMillis;
                                        int i111 = (i110 & (-1825828689)) | ((-1825828689) ^ i110);
                                        int i112 = -(-((~((i100 & i111) | (i111 ^ i100))) * 476));
                                        int i113 = (i109 ^ i112) + ((i112 & i109) << 1);
                                        short s = (short) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
                                        int i114 = -TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0);
                                        int i115 = ((i114 | (-824495379)) << 1) - (i114 ^ (-824495379));
                                        int i116 = -KeyEvent.getDeadChar(0, 0);
                                        int i117 = i116 * (-494);
                                        int i118 = (i117 & 62738) + (i117 | 62738);
                                        int i119 = (~(i116 | SignalFilter.MIN_RSSI)) * (-495);
                                        int i120 = (((i118 ^ i119) + ((i119 & i118) << 1)) - (~(-(-((i116 | i34) * 495))))) - 1;
                                        int i121 = ~i116;
                                        int i122 = ~((i121 & 126) | (i121 ^ 126));
                                        int i123 = ~((i116 & i34) | (i34 ^ i116));
                                        byte b2 = (byte) (i120 + (((i123 & i122) | (i122 ^ i123)) * 495));
                                        int i124 = -(ViewConfiguration.getTouchSlop() >> 8);
                                        Object[] objArr15 = new Object[1];
                                        l(i113, s, i115, b2, (i124 & (-20)) + (i124 | (-20)), objArr15);
                                        Class<?> cls4 = Class.forName((String) objArr15[0]);
                                        int i125 = -(AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
                                        Object[] objArr16 = new Object[1];
                                        k("侮➬喍詺㞚좀줚胹侮➬뚚㳔◈穥", (i125 & 15) + (i125 | 15), objArr16);
                                        Object objInvoke2 = cls4.getMethod((String) objArr16[0], cls, Integer.TYPE).invoke(objInvoke, objArr14);
                                        Object[] objArr17 = new Object[1];
                                        k("稘돔\udb47뽺ᖆ㗏꠆潃狟ᣴ\uf709樓赬㣡㷃⡨\ue6d7ת釂緖㞚좀줚胹侮➬뚚㳔◈穥", 30 - (ViewConfiguration.getKeyRepeatDelay() >> 16), objArr17);
                                        Class<?> cls5 = Class.forName((String) objArr17[0]);
                                        int i126 = -ExpandableListView.getPackedPositionType(0L);
                                        int i127 = (i126 & 10) + (i126 | 10);
                                        Object[] objArr18 = new Object[1];
                                        k("먒윣딯ϸ췱䳿\ue071풏롮䪣", i127, objArr18);
                                        Object[] objArr19 = (Object[]) cls5.getField((String) objArr18[0]).get(objInvoke2);
                                        int length = objArr19.length;
                                        int i128 = 0;
                                        while (i128 < length) {
                                            Object obj = objArr19[i128];
                                            int i129 = -View.combineMeasuredStates(i5, i5);
                                            int elapsedCpuTime = (int) Process.getElapsedCpuTime();
                                            int i130 = i129 * 85;
                                            int i131 = ((i130 | 576618629) << 1) - (i130 ^ 576618629);
                                            int i132 = ~((~i129) | (-1825828722));
                                            int i133 = ~i129;
                                            int i134 = ~elapsedCpuTime;
                                            int i135 = ~((i133 ^ i134) | (i133 & i134));
                                            int i136 = (i135 & i132) | (i132 ^ i135);
                                            int i137 = ~elapsedCpuTime;
                                            int i138 = ~(((-1825828722) ^ i137) | ((-1825828722) & i137));
                                            int i139 = (i136 ^ i138) | (i136 & i138);
                                            int i140 = (i129 ^ 1825828721) | (i129 & 1825828721);
                                            Object[] objArr20 = objArr19;
                                            int i141 = ~((i140 ^ elapsedCpuTime) | (i140 & elapsedCpuTime));
                                            int i142 = i131 + (((i139 ^ i141) | (i141 & i139)) * (-84));
                                            int i143 = ~(((-1825828722) & elapsedCpuTime) | ((-1825828722) ^ elapsedCpuTime));
                                            int i144 = (i143 & i129) | (i129 ^ i143);
                                            int i145 = ~((i137 ^ 1825828721) | (i137 & 1825828721));
                                            int i146 = -(-(((i144 & i145) | (i144 ^ i145)) * (-84)));
                                            int i147 = (i142 & i146) + (i142 | i146);
                                            int i148 = ~((i137 ^ 1825828721) | (i137 & 1825828721));
                                            int i149 = ~i140;
                                            int i150 = ((i148 & i149) | (i148 ^ i149)) * 84;
                                            int i151 = (i147 & i150) + (i150 | i147);
                                            short sKeyCodeFromString = (short) KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING);
                                            int iIndexOf2 = (-824495387) - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                                            int i152 = -(ViewConfiguration.getTouchSlop() >> 8);
                                            int i153 = (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
                                            int i154 = i153 * 46;
                                            int i155 = (i154 & (-2208)) + (i154 | (-2208));
                                            int i156 = ~((47 ^ i34) | (47 & i34));
                                            int i157 = ((i153 ^ i156) | (i156 & i153)) * (-90);
                                            int i158 = (i155 & i157) + (i157 | i155);
                                            int i159 = ~(47 | i4);
                                            int i160 = ~((i153 ^ (-48)) | (i153 & (-48)));
                                            int i161 = ((i159 & i160) | (i159 ^ i160)) * (-45);
                                            int i162 = ((i158 | i161) << 1) - (i158 ^ i161);
                                            int i163 = ~i153;
                                            int i164 = ~((i163 & i4) | (i163 ^ i4));
                                            int i165 = (i162 - (~((((47 ^ i164) | (i164 & 47)) | (~(i153 | i57))) * 45))) - 1;
                                            Object[] objArr21 = new Object[1];
                                            l(i151, sKeyCodeFromString, iIndexOf2, (byte) ((i152 ^ (-35)) + ((i152 & (-35)) << 1)), i165, objArr21);
                                            try {
                                                Object[] objArr22 = {(String) objArr21[0]};
                                                int i166 = -TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
                                                Object[] objArr23 = new Object[1];
                                                k("ꢂ䴥Ꙉ軹陻\uf6fd㨧꽫\ue071풏⛈筵盀简겆\uee8aᡦ䂥\uf0ef፷丧邞뀕犜ﲡϖ\uf3ea\ue4a0빃쌵廪库㛬亍䓭哭ﻑ壿", (i166 & 36) + (i166 | 36), objArr23);
                                                Class<?> cls6 = Class.forName((String) objArr23[0]);
                                                int i167 = -(-(SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)));
                                                Object[] objArr24 = new Object[1];
                                                k("侮➬\udbe3庐ᾗ뇼쀖됾洨䆊\u0b7b쯰", (i167 & 10) + (i167 | 10), objArr24);
                                                Object objInvoke3 = cls6.getMethod((String) objArr24[0], cls).invoke(null, objArr22);
                                                try {
                                                    int i168 = -(-(ViewConfiguration.getPressedStateDuration() >> 16));
                                                    int i169 = (i168 ^ 1825828725) + ((i168 & 1825828725) << 1);
                                                    int i170 = -TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0');
                                                    int iNextInt = new Random().nextInt(1374664362);
                                                    int i171 = i170 * (-109);
                                                    int i172 = (i171 ^ (-111)) + ((i171 & (-111)) << 1);
                                                    int i173 = ~i170;
                                                    int i174 = ~((iNextInt ^ (-1)) | iNextInt);
                                                    int i175 = i172 + ((i173 | i174) * (-220));
                                                    int i176 = i174 * 220;
                                                    short s2 = (short) ((((i175 | i176) << 1) - (i175 ^ i176)) + ((~i170) * 110));
                                                    int i177 = (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) - 824495379;
                                                    int i178 = -View.getDefaultSize(0, 0);
                                                    int id = (int) Thread.currentThread().getId();
                                                    int i179 = (i178 * (-575)) + 60950;
                                                    int i180 = ~i178;
                                                    int i181 = ~(i180 | 105);
                                                    int i182 = ~((105 ^ id) | (105 & id));
                                                    int i183 = -(-(((i181 ^ i182) | (i181 & i182)) * 576));
                                                    int i184 = (i179 & i183) + (i183 | i179);
                                                    int i185 = ~(i180 | (-106));
                                                    int i186 = 105 | (~id);
                                                    int i187 = ~((i186 & i178) | (i186 ^ i178));
                                                    int i188 = -(-(((i185 & i187) | (i185 ^ i187)) * 576));
                                                    int i189 = ((i184 | i188) << 1) - (i184 ^ i188);
                                                    int i190 = ~i178;
                                                    int i191 = (~((i190 & 105) | (i190 ^ 105))) * 576;
                                                    byte b3 = (byte) ((i189 & i191) + (i191 | i189));
                                                    int i192 = -(-TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING));
                                                    Object[] objArr25 = new Object[1];
                                                    l(i169, s2, i177, b3, (i192 & (-25)) + (i192 | (-25)), objArr25);
                                                    Class<?> cls7 = Class.forName((String) objArr25[0]);
                                                    int i193 = -KeyEvent.normalizeMetaState(0);
                                                    int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
                                                    int i194 = (i193 * (-830)) - 1328901120;
                                                    int i195 = ~((-1825828753) | (~startElapsedRealtime));
                                                    int i196 = i193 | 1825828752;
                                                    int i197 = ~((i196 ^ startElapsedRealtime) | (i196 & startElapsedRealtime));
                                                    int i198 = ((i195 ^ i197) | (i197 & i195)) * (-831);
                                                    int i199 = (i194 & i198) + (i198 | i194);
                                                    int i200 = ((-1825828753) ^ i193) | ((-1825828753) & i193);
                                                    int i201 = (~((i200 & startElapsedRealtime) | (i200 ^ startElapsedRealtime))) * (-1662);
                                                    int i202 = (i199 ^ i201) + ((i201 & i199) << 1);
                                                    int i203 = ~((~i193) | (~startElapsedRealtime));
                                                    int i204 = ~((i193 & startElapsedRealtime) | (i193 ^ startElapsedRealtime));
                                                    int i205 = (i202 - (~((((i203 & i204) | (i203 ^ i204)) | (~((startElapsedRealtime & 1825828752) | (startElapsedRealtime ^ 1825828752)))) * 831))) - 1;
                                                    int threadPriority3 = Process.getThreadPriority(0);
                                                    short s3 = (short) (((threadPriority3 ^ 20) + ((threadPriority3 & 20) << 1)) >> 6);
                                                    int i206 = -View.MeasureSpec.getMode(0);
                                                    int i207 = i206 * (-518);
                                                    int i208 = (i207 & 1886833658) + (i207 | 1886833658);
                                                    int i209 = ~i206;
                                                    int i210 = i208 + (((~((i209 & i34) | (i209 ^ i34))) | (-824495359)) * 519);
                                                    int i211 = ~i206;
                                                    int i212 = (i211 ^ i57) | (i211 & i57);
                                                    int i213 = ~((i212 ^ (-824495359)) | (i212 & (-824495359)));
                                                    int i214 = ~((i206 ^ (-824495359)) | (i206 & (-824495359)) | i2);
                                                    int i215 = -(-(((i213 ^ i214) | (i214 & i213)) * (-519)));
                                                    int i216 = ((i210 | i215) << 1) - (i210 ^ i215);
                                                    int i217 = ~(i2 | (-824495359));
                                                    int i218 = i216 + (((i217 & i206) | (i206 ^ i217)) * 519);
                                                    int i219 = -(ViewConfiguration.getTapTimeout() >> 16);
                                                    int i220 = ((-100) ^ i219) | ((-100) & i219);
                                                    int i221 = ((((i219 * 758) - 74844) + (((i219 ^ i34) | (i219 & i34)) * (-757))) - (~((~((i220 ^ i2) | (i220 & i2))) * 1514))) - 1;
                                                    int i222 = ~i219;
                                                    int i223 = ~((i222 ^ (-100)) | ((-100) & i222));
                                                    int i224 = ~(((-100) ^ i34) | ((-100) & i34));
                                                    int i225 = (i223 ^ i224) | (i223 & i224);
                                                    int i226 = i219 | 99;
                                                    int i227 = ~((i226 & i2) | (i226 ^ i2));
                                                    byte b4 = (byte) ((i221 - (~(((i227 & i225) | (i225 ^ i227)) * 757))) - 1);
                                                    int tapTimeout = ViewConfiguration.getTapTimeout() >> 16;
                                                    int i228 = length;
                                                    int elapsedCpuTime2 = (int) Process.getElapsedCpuTime();
                                                    int i229 = tapTimeout * 450;
                                                    int i230 = (i229 ^ 18816) + ((i229 & 18816) << 1);
                                                    int i231 = ~tapTimeout;
                                                    int i232 = ~((i231 ^ (-42)) | (i231 & (-42)));
                                                    int i233 = 41 | tapTimeout;
                                                    Class<String> cls8 = cls;
                                                    int i234 = ~((i233 ^ elapsedCpuTime2) | (i233 & elapsedCpuTime2));
                                                    int i235 = i230 + (((i232 ^ i234) | (i234 & i232)) * 449);
                                                    int i236 = -(-(i232 * (-1347)));
                                                    int i237 = (i235 & i236) + (i236 | i235);
                                                    int i238 = ~((i231 ^ (-42)) | (i231 & (-42)));
                                                    int i239 = ~elapsedCpuTime2;
                                                    int i240 = (41 & i239) | (41 ^ i239);
                                                    int i241 = ~((i240 & tapTimeout) | (i240 ^ tapTimeout));
                                                    int i242 = (i237 - (~(-(-(((i241 & i238) | (i238 ^ i241)) * 449))))) - 1;
                                                    Object[] objArr26 = new Object[1];
                                                    l(i205, s3, i218, b4, i242, objArr26);
                                                    try {
                                                        Object[] objArr27 = {new ByteArrayInputStream((byte[]) cls7.getMethod((String) objArr26[0], null).invoke(obj, null))};
                                                        int i243 = (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
                                                        int i244 = ~i243;
                                                        int i245 = (i244 & 36) | (i244 ^ 36);
                                                        int i246 = ~i245;
                                                        int i247 = (i243 * (-1975)) + 35604 + (((i2 & i246) | (i2 ^ i246)) * 988) + (((~((i243 & i34) | (i34 ^ i243))) | (~(((-37) & i243) | ((-37) ^ i243)))) * (-1976));
                                                        int i248 = ~i245;
                                                        int i249 = ~(((-37) & i2) | ((-37) ^ i2));
                                                        int i250 = (i248 & i249) | (i248 ^ i249);
                                                        int i251 = ~(i34 | 36);
                                                        int i252 = (i247 - (~(-(-(((i250 & i251) | (i250 ^ i251)) * 988))))) - 1;
                                                        Object[] objArr28 = new Object[1];
                                                        k("ꢂ䴥Ꙉ軹陻\uf6fd㨧꽫\ue071풏⛈筵盀简겆\uee8aᡦ䂥\uf0ef፷丧邞뀕犜ﲡϖ\uf3ea\ue4a0빃쌵廪库㛬亍䓭哭ﻑ壿", i252, objArr28);
                                                        Class<?> cls9 = Class.forName((String) objArr28[0]);
                                                        Object[] objArr29 = new Object[1];
                                                        k("侮➬ॊ娚澕ᒧ빃쌵⠾굕ᡦ䂥탉\ue0ba줚䠻췱䳿\u0b7b쯰", 19 - Color.alpha(0), objArr29);
                                                        Object objInvoke4 = cls9.getMethod((String) objArr29[0], InputStream.class).invoke(objInvoke3, objArr27);
                                                        for (int i253 = 0; i253 < 2; i253 = ((i253 | 1) << 1) - (i253 ^ 1)) {
                                                            Object obj2 = objArr3[i253];
                                                            try {
                                                                int i254 = -View.MeasureSpec.getMode(0);
                                                                int i255 = (i254 & 34) + (i254 | 34);
                                                                Object[] objArr30 = new Object[1];
                                                                k("ꢂ䴥Ꙉ軹陻\uf6fd㨧꽫\ue071풏⛈筵盀简겆\uee8aᡦ䂥ޱߝ䪺狳鳁鵳丧邞뀕犜ﲡϖ\uf3ea\ue4a0빃쌵", i255, objArr30);
                                                                Class<?> cls10 = Class.forName((String) objArr30[0]);
                                                                int i256 = -(ViewConfiguration.getJumpTapTimeout() >> 16);
                                                                int i257 = (i256 & 23) + (i256 | 23);
                                                                Object[] objArr31 = new Object[1];
                                                                k("侮➬ᖊ専⋅\uf5cc첓⬕㛬亍䜢꩓鑬ᔚ\udf2f\uf466Ӏ\u1af5㰡쎇\uef14ᘂꈢ米", i257, objArr31);
                                                                if (obj2.equals(cls10.getMethod((String) objArr31[0], null).invoke(objInvoke4, null))) {
                                                                    Object[] objArr32 = {new int[]{i2}, new int[]{(~(i2 & 1)) & (i2 | 1)}, null, new int[1]};
                                                                    int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
                                                                    int i258 = ~(198554071 | iFreeMemory);
                                                                    int i259 = (-1362010387) + ((336217096 | i258) * (-814)) + ((i258 | (~((~iFreeMemory) | (-529159374))) | 5611794) * 407) + (((~(iFreeMemory | 529159373)) | (~((-198554072) | iFreeMemory)) | 5611794) * 407);
                                                                    int iMyPid = Process.myPid();
                                                                    int i260 = i259 * 319;
                                                                    int i261 = (((-5072) | i260) << 1) - (i260 ^ (-5072));
                                                                    int i262 = ~i259;
                                                                    int i263 = ((-17) & i262) | ((-17) ^ i262);
                                                                    int i264 = ~((i263 & iMyPid) | (i263 ^ iMyPid));
                                                                    int i265 = ~iMyPid;
                                                                    int i266 = (i265 & 16) | (i265 ^ 16);
                                                                    int i267 = ~((i266 & i259) | (i266 ^ i259));
                                                                    int i268 = ((i264 & i267) | (i264 ^ i267)) * (-318);
                                                                    int i269 = ((i261 | i268) << 1) - (i268 ^ i261);
                                                                    int i270 = ~i259;
                                                                    int i271 = ((~((i270 & 16) | (i270 ^ 16))) | (~((iMyPid ^ 16) | (iMyPid & 16)))) * (-318);
                                                                    int i272 = (i269 & i271) + (i271 | i269);
                                                                    int i273 = ~((iMyPid & (-17)) | ((-17) ^ iMyPid));
                                                                    int i274 = -(-(((i273 & i262) | (i262 ^ i273)) * 318));
                                                                    int i275 = ((i272 | i274) << 1) - (i274 ^ i272);
                                                                    int i276 = ((i3 | i275) << 1) - (i3 ^ i275);
                                                                    int i277 = i276 << 13;
                                                                    int i278 = ((~i276) & i277) | ((~i277) & i276);
                                                                    int i279 = i278 >>> 17;
                                                                    int i280 = ((~i278) & i279) | ((~i279) & i278);
                                                                    int i281 = i280 << 5;
                                                                    ((int[]) objArr32[3])[0] = ((~i280) & i281) | ((~i281) & i280);
                                                                    return objArr32;
                                                                }
                                                            } catch (Throwable th2) {
                                                                Throwable cause = th2.getCause();
                                                                if (cause != null) {
                                                                    throw cause;
                                                                }
                                                                throw th2;
                                                            }
                                                        }
                                                        i128 = ((i128 ^ 101) + ((i128 & 101) << 1)) - 100;
                                                        i4 = i2;
                                                        length = i228;
                                                        objArr19 = objArr20;
                                                        cls = cls8;
                                                        i5 = 0;
                                                    } catch (Throwable th3) {
                                                        Throwable cause2 = th3.getCause();
                                                        if (cause2 != null) {
                                                            throw cause2;
                                                        }
                                                        throw th3;
                                                    }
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
                                    } catch (Throwable th6) {
                                        Throwable cause5 = th6.getCause();
                                        if (cause5 != null) {
                                            throw cause5;
                                        }
                                        throw th6;
                                    }
                                } catch (Throwable th7) {
                                    Throwable cause6 = th7.getCause();
                                    if (cause6 != null) {
                                        throw cause6;
                                    }
                                    throw th7;
                                }
                            } catch (Throwable th8) {
                                Throwable cause7 = th8.getCause();
                                if (cause7 != null) {
                                    throw cause7;
                                }
                                throw th8;
                            }
                        } catch (Throwable th9) {
                            Throwable cause8 = th9.getCause();
                            if (cause8 != null) {
                                throw cause8;
                            }
                            throw th9;
                        }
                    } catch (Throwable th10) {
                        Throwable cause9 = th10.getCause();
                        if (cause9 != null) {
                            throw cause9;
                        }
                        throw th10;
                    }
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                c2 = 3;
            }
            Object[] objArr33 = new Object[4];
            objArr33[0] = new int[]{i2};
            objArr33[1] = new int[]{i2};
            objArr33[c2] = new int[1];
            objArr33[2] = null;
            int iNextInt2 = new Random().nextInt();
            int i282 = ~iNextInt2;
            int i283 = (-1285226076) + ((542179408 | i282) * (-192)) + (((~((-110031659) | i282)) | 75502378) * (-384)) + (((~(iNextInt2 | 652211066)) | (~(i282 | (-34529281))) | (~((-75502379) | iNextInt2))) * 192);
            int iMyUid3 = Process.myUid();
            int i284 = -(-(i283 * (-575)));
            int i285 = (i284 << 1) - i284;
            int i286 = ~i283;
            int i287 = ~(((-1) ^ i286) | i286);
            int i288 = ~(i286 | iMyUid3);
            int i289 = -(-(((i288 & i287) | (i287 ^ i288)) * 576));
            int i290 = ((i285 | i289) << 1) - (i289 ^ i285);
            int i291 = ~(((-1) ^ i283) | i283);
            int i292 = ~i283;
            int i293 = ~iMyUid3;
            int i294 = ~((i293 & i292) | (i292 ^ i293));
            int i295 = -(-(((i294 & i291) | (i291 ^ i294)) * 576));
            int i296 = (i290 ^ i295) + ((i295 & i290) << 1);
            int i297 = -(-(i287 * 576));
            int i298 = (i296 ^ i297) + ((i297 & i296) << 1);
            int i299 = (i3 & i298) + (i3 | i298);
            int i300 = i299 ^ (i299 << 13);
            int i301 = i300 >>> 17;
            int i302 = (i300 | i301) & (~(i300 & i301));
            int i303 = i302 << 5;
            ((int[]) objArr33[c2])[0] = ((~i302) & i303) | ((~i303) & i302);
            return objArr33;
        }

        static void init$0() {
            $$a = new byte[]{27, 75, -10, 26};
            $$b = 90;
        }

        private static void k(String str, int i2, Object[] objArr) throws Throwable {
            int i3;
            int i4 = 1;
            int i5 = $11 + 1;
            $10 = i5 % 128;
            int i10 = 2;
            if (i5 % 2 != 0) {
                throw null;
            }
            char[] charArray = str != null ? str.toCharArray() : str;
            k kVar = new k();
            char[] cArr = new char[charArray.length];
            int i11 = 0;
            kVar.c = 0;
            char[] cArr2 = new char[2];
            while (true) {
                int i12 = kVar.c;
                if (i12 >= charArray.length) {
                    objArr[0] = new String(cArr, 0, i2);
                    return;
                }
                int i13 = $10;
                int i14 = i13 + 37;
                $11 = i14 % 128;
                if (i14 % i10 == 0) {
                    cArr2[i11] = charArray[i12];
                    cArr2[i11] = charArray[i12 + 1];
                    i3 = i4;
                } else {
                    cArr2[i11] = charArray[i12];
                    cArr2[i4] = charArray[i12 + 1];
                    i3 = i11;
                }
                $11 = (i13 + 25) % 128;
                int i15 = 58224;
                while (i3 < 16) {
                    $11 = ($10 + 53) % 128;
                    char c2 = cArr2[i4];
                    char c3 = cArr2[i11];
                    int i16 = i4;
                    int i17 = (c3 + i15) ^ ((c3 << 4) + ((char) (((long) c) ^ (-6802317001536085062L))));
                    int i18 = c3 >>> 5;
                    try {
                        Object[] objArr2 = new Object[4];
                        objArr2[3] = Integer.valueOf(d);
                        objArr2[i10] = Integer.valueOf(i18);
                        objArr2[i16] = Integer.valueOf(i17);
                        objArr2[i11] = Integer.valueOf(c2);
                        Object objE = e.e(477003056);
                        Class cls = Integer.TYPE;
                        if (objE == null) {
                            byte b2 = (byte) (-1);
                            byte b3 = (byte) (b2 + 1);
                            objE = e.a(Color.argb(i11, i11, i11, i11) + 2001, View.resolveSizeAndState(i11, i11, i11) + 19, (char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 36920), -1173732311, false, $$c(b2, b3, (byte) (b3 | 16)), new Class[]{cls, cls, cls, cls});
                        }
                        char cCharValue = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                        cArr2[i16] = cCharValue;
                        char c4 = cArr2[i11];
                        int i19 = (cCharValue + i15) ^ ((cCharValue << 4) + ((char) (((long) b) ^ (-6802317001536085062L))));
                        int i20 = cCharValue >>> 5;
                        Object[] objArr3 = new Object[4];
                        objArr3[3] = Integer.valueOf(a);
                        objArr3[i10] = Integer.valueOf(i20);
                        objArr3[i16] = Integer.valueOf(i19);
                        objArr3[i11] = Integer.valueOf(c4);
                        Object objE2 = e.e(477003056);
                        if (objE2 == null) {
                            int i21 = i11;
                            byte b4 = (byte) (-1);
                            byte b5 = (byte) (b4 + 1);
                            objE2 = e.a((ViewConfiguration.getLongPressTimeout() >> 16) + 2001, 19 - View.resolveSizeAndState(i21, i21, i21), (char) (36922 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))), -1173732311, false, $$c(b4, b5, (byte) (b5 | 16)), new Class[]{cls, cls, cls, cls});
                        }
                        cArr2[0] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                        i15 -= 40503;
                        i3++;
                        i4 = i16;
                        i10 = i10;
                        i11 = 0;
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                }
                int i22 = i4;
                int i23 = i10;
                int i24 = kVar.c;
                cArr[i24] = cArr2[0];
                cArr[i24 + 1] = cArr2[i22];
                Object[] objArr4 = new Object[i23];
                objArr4[i22] = kVar;
                objArr4[0] = kVar;
                Object objE3 = e.e(-295223994);
                if (objE3 == null) {
                    objE3 = e.a(873 - (ViewConfiguration.getDoubleTapTimeout() >> 16), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 16, (char) (52121 - Drawable.resolveOpacity(0, 0)), 1208157279, false, "t", new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
                i10 = i23;
                i4 = i22;
                i11 = 0;
            }
        }

        private static void l(int i2, short s, int i3, byte b2, int i4, Object[] objArr) throws Throwable {
            int i5;
            int i10;
            long j2;
            float f2;
            int i11;
            int i12;
            int i13;
            l lVar = new l();
            StringBuilder sb = new StringBuilder();
            try {
                int i14 = 1;
                Object[] objArr2 = {Integer.valueOf(i4), Integer.valueOf(g)};
                int i15 = 0;
                Object objE = e.e(1036609180);
                Class cls = Integer.TYPE;
                int i16 = -1;
                if (objE == null) {
                    byte b3 = (byte) (-1);
                    byte b4 = (byte) (b3 + 1);
                    objE = e.a(1142 - Color.green(0), Color.alpha(0) + 19, (char) ((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) - 1), -1683136635, false, $$c(b3, b4, (byte) (b4 + 2)), new Class[]{cls, cls});
                }
                int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                int i17 = iIntValue == -1 ? 1 : 0;
                if (i17 != 0) {
                    byte[] bArr = f;
                    if (bArr != null) {
                        int length = bArr.length;
                        j2 = -4629929882874451924L;
                        byte[] bArr2 = new byte[length];
                        int i18 = 0;
                        while (i18 < length) {
                            int i19 = i14;
                            Object[] objArr3 = {Integer.valueOf(bArr[i18])};
                            Object objE2 = e.e(-1408393621);
                            if (objE2 == null) {
                                byte b5 = (byte) i16;
                                byte b10 = (byte) (b5 + 1);
                                objE2 = e.a(TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 1348, 19 - KeyEvent.getDeadChar(i15, i15), (char) ((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 40574), 174696306, false, $$c(b5, b10, (byte) (b10 + 3)), new Class[]{cls});
                            }
                            bArr2[i18] = ((Byte) ((Method) objE2).invoke(null, objArr3)).byteValue();
                            i18++;
                            i14 = i19;
                            i15 = i15;
                            i16 = -1;
                        }
                        bArr = bArr2;
                    } else {
                        j2 = -4629929882874451924L;
                    }
                    i5 = i14;
                    i10 = i15;
                    f2 = 0.0f;
                    if (bArr != null) {
                        byte[] bArr3 = f;
                        Object[] objArr4 = new Object[2];
                        objArr4[i5] = Integer.valueOf(e);
                        objArr4[i10] = Integer.valueOf(i2);
                        Object objE3 = e.e(1036609180);
                        if (objE3 == null) {
                            byte b11 = (byte) (-1);
                            byte b12 = (byte) (b11 + 1);
                            objE3 = e.a(1141 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING), (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 18, (char) Color.green(i10), -1683136635, false, $$c(b11, b12, (byte) (b12 + 2)), new Class[]{cls, cls});
                        }
                        iIntValue = (byte) (((byte) (((long) bArr3[((Integer) ((Method) objE3).invoke(null, objArr4)).intValue()]) ^ j2)) + ((int) (((long) g) ^ j2)));
                        i13 = $11 + 113;
                    } else {
                        iIntValue = (short) (((short) (((long) h[i2 + ((int) (((long) e) ^ j2))]) ^ j2)) + ((int) (((long) g) ^ j2)));
                        i13 = $11 + 81;
                    }
                    $10 = i13 % 128;
                } else {
                    i5 = 1;
                    i10 = 0;
                    j2 = -4629929882874451924L;
                    f2 = 0.0f;
                }
                if (iIntValue > 0) {
                    lVar.c = ((i2 + iIntValue) - 2) + ((int) (((long) e) ^ j2)) + i17;
                    int i20 = i;
                    Object[] objArr5 = new Object[4];
                    objArr5[3] = sb;
                    objArr5[2] = Integer.valueOf(i20);
                    objArr5[i5] = Integer.valueOf(i3);
                    objArr5[i10] = lVar;
                    Object objE4 = e.e(-1850415226);
                    if (objE4 == null) {
                        int i21 = i10;
                        int iIndexOf = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i21, i21) + 2159;
                        float f3 = f2;
                        byte b13 = (byte) (-1);
                        byte b14 = (byte) (b13 + 1);
                        objE4 = e.a(iIndexOf, 20 - (PointF.length(f3, f3) > f3 ? 1 : (PointF.length(f3, f3) == f3 ? 0 : -1)), (char) ((ViewConfiguration.getEdgeSlop() >> 16) + 9700), 936435359, false, $$c(b13, b14, b14), new Class[]{Object.class, cls, cls, Object.class});
                    }
                    ((StringBuilder) ((Method) objE4).invoke(null, objArr5)).append(lVar.b);
                    lVar.a = lVar.b;
                    byte[] bArr4 = f;
                    if (bArr4 != null) {
                        int length2 = bArr4.length;
                        byte[] bArr5 = new byte[length2];
                        int i22 = 0;
                        while (i22 < length2) {
                            int i23 = $11 + 71;
                            $10 = i23 % 128;
                            if (i23 % 2 != 0) {
                                bArr5[i22] = (byte) (((long) bArr4[i22]) / j2);
                            } else {
                                bArr5[i22] = (byte) (((long) bArr4[i22]) ^ j2);
                                i22++;
                            }
                        }
                        bArr4 = bArr5;
                    }
                    if (bArr4 != null) {
                        i11 = i5;
                        i12 = i11;
                    } else {
                        i11 = i5;
                        i12 = 0;
                    }
                    while (true) {
                        lVar.e = i11;
                        if (lVar.e >= iIntValue) {
                            break;
                        }
                        if (i12 != 0) {
                            byte[] bArr6 = f;
                            int i24 = lVar.c;
                            lVar.c = i24 - 1;
                            lVar.b = (char) (lVar.a + (((byte) (((byte) (((long) bArr6[i24]) ^ j2)) + s)) ^ b2));
                        } else {
                            short[] sArr = h;
                            int i25 = lVar.c;
                            lVar.c = i25 - 1;
                            lVar.b = (char) (lVar.a + (((short) (((short) (((long) sArr[i25]) ^ j2)) + s)) ^ b2));
                        }
                        sb.append(lVar.b);
                        lVar.a = lVar.b;
                        i11 = lVar.e + 1;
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

        public TerminalAkeParameters build() {
            TerminalAkeParameters terminalAkeParameters = new TerminalAkeParameters(this.cardApduConnection, this.cardSessionParameters, this.terminalKeyNumber, this.terminalGlobalKey, this.cardKeyNumber, this.cardGlobalKey);
            int i2 = m + 17;
            j = i2 % 128;
            if (i2 % 2 == 0) {
                return terminalAkeParameters;
            }
            throw null;
        }

        public Builder setCardGlobalKey(boolean z) {
            int i2 = (m + 69) % 128;
            j = i2;
            this.cardGlobalKey = z;
            m = (i2 + 125) % 128;
            return this;
        }

        public Builder setCardKeyNumber(KeyNumber keyNumber) {
            int i2 = m;
            this.cardKeyNumber = keyNumber;
            j = (i2 + 95) % 128;
            return this;
        }

        public Builder setCardSeosConnection(SeosConnection seosConnection) {
            int i2 = m + 119;
            int i3 = i2 % 128;
            j = i3;
            if (i2 % 2 != 0) {
                this.cardApduConnection = seosConnection;
                throw null;
            }
            this.cardApduConnection = seosConnection;
            m = (i3 + 39) % 128;
            return this;
        }

        public Builder setCardSessionParameters(SessionParameters sessionParameters) {
            int i2 = m;
            int i3 = i2 + 13;
            j = i3 % 128;
            if (i3 % 2 != 0) {
                this.cardSessionParameters = sessionParameters;
                throw null;
            }
            this.cardSessionParameters = sessionParameters;
            j = (i2 + 119) % 128;
            return this;
        }

        public Builder setTerminalGlobalKey(boolean z) {
            int i2 = j;
            this.terminalGlobalKey = z;
            m = (i2 + 107) % 128;
            return this;
        }

        public Builder setTerminalKeyNumber(KeyNumber keyNumber) {
            int i2 = (j + 1) % 128;
            m = i2;
            this.terminalKeyNumber = keyNumber;
            int i3 = i2 + 43;
            j = i3 % 128;
            if (i3 % 2 == 0) {
                return this;
            }
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(int r7, byte r8, byte r9) {
        /*
            byte[] r0 = com.assaabloy.seos.access.TerminalAkeParameters.$$a
            int r9 = r9 + 98
            int r7 = r7 * 3
            int r7 = 4 - r7
            int r8 = r8 * 4
            int r8 = 1 - r8
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r9
            r4 = r2
            r9 = r7
            goto L28
        L15:
            r3 = r2
        L16:
            int r4 = r3 + 1
            byte r5 = (byte) r9
            r1[r3] = r5
            if (r4 != r8) goto L23
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L23:
            r3 = r0[r7]
            r6 = r9
            r9 = r7
            r7 = r6
        L28:
            int r7 = r7 + r3
            int r9 = r9 + 1
            r3 = r9
            r9 = r7
            r7 = r3
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.TerminalAkeParameters.$$c(int, byte, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        j = 0;
        o = 1;
        d = 1853314059;
        c = 1280141361;
        a = -376232047;
        e = new byte[]{37, -125, 121, -113, -114, 125, -115, 127, -86, -88, -120, 115, 85, -94, 118, -120, 115, 53, -62, 78, 124, 119, -100, -69, 61, -115, -125, 127, 117, -102, 118, 122, -51, 62, -97, 99, -99, 127, 46, 82, -76, 86, -69, 100, 87, 86, 81, -94, 90, -127, -88, 66, -113, 105, 94, -65, 81, -115, -120, 16, 87, 86, 81, -94, 90, -127, -88, 67, -89, 46, -79, 80, -66, 98, 103, -1, -72, -71, -66, 77, -75, 110, SeosApduFactory.INS_GEN_ASYMMETRIC_KEY_PAIR, -84, 72, 84, -117, -72, -71, -66, 77, -75, 110, SeosApduFactory.INS_GEN_ASYMMETRIC_KEY_PAIR, -83, 96, -102, -67, 91, -71, -42, -106, 121, -101, 108, -107, 70, 127, -48, 108, 99, -101, 108, -107, 102, 95, -96, -111, -112, -105, 100, -100, 103, 40, -104, 107, -109, 102, -104, -127, 125, 107, -109, 99, -99, -105, -124, -73, 84, 104, -41, 47, -109, -100, 100, -109, 106, -103, -96, 95, 110, 111, 104, -101, 99, -104, 36, -35, -39, 33, SeosApduFactory.INS_GET_DATA, -40, -63, 59, 43, -55, 36, 32, -39, 39, 47, -40, -41, -8, -49, 96, -40, -41, -40, -17, 111, -33, -47, 45, 39, -56, 36, 40, -97, 23, 49, -49, 45, -62, 24, -17, 23, -9, 27, 31, 63, -49, SeosApduFactory.INS_CORE_ADMINISTRATION, -28, -45, -126, -116, 112, 98, -126, 118, -113, 103, 84, -80, -116, 51, SeosApduFactory.INS_GET_DATA, 119, 120, -128, 119, -114, 125, 68, -69, -118, -117, -116, 127, SeosApduFactory.INS_AUTHENTICATE, 124, 41, 68, -90, 75, 79, -74, 72, 64, -73, -72, -105, -65, -68, 78, 104, -97, 15, -73, -72, -73, -128, 0, -80, -66, 66, 72, -89, 75, SeosApduFactory.INS_GEN_ASYMMETRIC_KEY_PAIR, -16, 120, 94, -96, 66, -42, 25, -29, SeosApduFactory.INS_CORE_ADMINISTRATION, 20, -25, 23, -27, 48, 50, 18, -23, -49, -10, 3, -20, -23, 26, -1, 48, -51, 29, -20};
        g = new char[]{10662, 10656, 10641, 10317, 10684, 10658, 10666, 10312, 10671, 10643, 10319, 10664, 10308, 10663, 10670, 10657, 10660, 10351, 10669, 10642, 10640, 10677, 10320, 10349, 10324, 10307, 10644, 10332, 10306};
        i = 359802909;
        h = true;
        f = true;
    }

    public static Object[] d(Context context, int i2, int i3) {
        char c2;
        int i4 = i2;
        if (context == null) {
            int[] iArr = new int[1];
            Object[] objArr = {new int[]{i4}, new int[]{i4}, null, iArr};
            int i5 = ~i4;
            int i10 = 845180708 + ((~(590004582 | i5)) * (-560)) + ((~((-135595033) | i4)) * (-560)) + (((~(i5 | 137708862)) | 587890752) * 560);
            int i11 = (i10 * (-496)) + (i3 * (-496));
            int i12 = ~i10;
            int i13 = ~i3;
            int i14 = (~((i12 ^ i13) | (i12 & i13))) * 497;
            int i15 = (i11 & i14) + (i11 | i14);
            int i16 = i12 | i13;
            int i17 = ~((i16 & i4) | (i16 ^ i4));
            int i18 = ~i4;
            int i19 = (i13 ^ i18) | (i13 & i18);
            int i20 = ~((i19 & i10) | (i19 ^ i10));
            int i21 = ((i17 & i20) | (i17 ^ i20)) * 497;
            int i22 = (i15 ^ i21) + ((i21 & i15) << 1);
            int i23 = ~((i12 ^ i18) | (i12 & i18));
            int i24 = ~i10;
            int i25 = (~((i3 & i24) | (i24 ^ i3))) | i23;
            int i26 = (i13 ^ i10) | (i13 & i10);
            int i27 = -(-(((~((i4 & i26) | (i26 ^ i4))) | i25) * 497));
            int i28 = (i22 ^ i27) + ((i27 & i22) << 1);
            int i29 = (i28 << 13) ^ i28;
            int i30 = i29 >>> 17;
            int i31 = (i29 | i30) & (~(i29 & i30));
            int i32 = i31 << 5;
            iArr[0] = (i31 | i32) & (~(i31 & i32));
            return objArr;
        }
        try {
            int i33 = -(SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1));
            int i34 = (i33 ^ (-574241830)) + ((i33 & (-574241830)) << 1);
            short s = (short) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
            int i35 = -(-(ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)));
            int i36 = (i35 & 1512157358) + (i35 | 1512157358);
            byte b2 = (byte) ((-93) - (~(-(ViewConfiguration.getKeyRepeatTimeout() >> 16))));
            c2 = 3;
            try {
                int iLastIndexOf = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0');
                Object[] objArr2 = new Object[1];
                k(i34, s, i36, b2, (iLastIndexOf & (-29)) + (iLastIndexOf | (-29)), objArr2);
                Object[] objArr3 = (Object[]) Array.newInstance(Class.forName((String) objArr2[0]), 2);
                int keyRepeatTimeout = ViewConfiguration.getKeyRepeatTimeout() >> 16;
                int i37 = keyRepeatTimeout * 673;
                int i38 = ((i37 | (-1887385281)) << 1) - (i37 ^ (-1887385281));
                int i39 = ~((keyRepeatTimeout ^ i4) | (keyRepeatTimeout & i4));
                int i40 = i38 + (((i39 ^ (-574241793)) | (i39 & (-574241793))) * 672);
                int i41 = ~keyRepeatTimeout;
                int i42 = ~i4;
                int i43 = ~((i41 ^ i42) | (i41 & i42));
                int i44 = ~((i4 ^ (-574241793)) | (i4 & (-574241793)));
                int i45 = ((i43 ^ i44) | (i44 & i43)) * (-672);
                int i46 = (i40 & i45) + (i40 | i45);
                int i47 = ~i4;
                int i48 = ~((574241792 ^ i47) | (574241792 & i47));
                int i49 = ~((574241792 ^ keyRepeatTimeout) | (574241792 & keyRepeatTimeout));
                int i50 = (i46 - (~(-(-(((i48 ^ i49) | (i48 & i49)) * 672))))) - 1;
                short fadingEdgeLength = (short) (ViewConfiguration.getFadingEdgeLength() >> 16);
                int i51 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                int elapsedCpuTime = (int) Process.getElapsedCpuTime();
                int i52 = i51 * (-433);
                int i53 = ((i52 | (-208466192)) << 1) - (i52 ^ (-208466192));
                int i54 = ~i51;
                int i55 = ~((~elapsedCpuTime) | i54);
                int i56 = ~(((-1512157319) ^ elapsedCpuTime) | ((-1512157319) & elapsedCpuTime));
                int i57 = -(-(((i55 ^ i56) | (i55 & i56)) * 217));
                int i58 = (i53 & i57) + (i53 | i57);
                int i59 = ~((i54 ^ (-1512157319)) | (i54 & (-1512157319)));
                int i60 = ~((i54 ^ elapsedCpuTime) | (i54 & elapsedCpuTime));
                int i61 = ~elapsedCpuTime;
                int i62 = ~((i61 & (-1512157319)) | ((-1512157319) ^ i61));
                int i63 = i58 + (((i59 ^ i60) | (i60 & i59)) * 217) + (((i62 & i51) | (i51 ^ i62)) * 217);
                int i64 = -(ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                int iMyPid = Process.myPid();
                int i65 = i64 * 284;
                int i66 = ((i65 | 35814) << 1) - (i65 ^ 35814);
                int i67 = ~i64;
                int i68 = ~((i67 ^ SignalFilter.MIN_RSSI) | (i67 & SignalFilter.MIN_RSSI));
                int i69 = ~(i67 | iMyPid);
                int i70 = -(-(((i68 ^ i69) | (i69 & i68)) * (-283)));
                int i71 = ((((i66 | i70) << 1) - (i70 ^ i66)) - (~(-(-((~((126 ^ i64) | (126 & i64))) * 283))))) - 1;
                int i72 = ~i64;
                int i73 = (i72 & 126) | (i72 ^ 126);
                int i74 = -(-((~((i73 & iMyPid) | (i73 ^ iMyPid))) * 283));
                byte b3 = (byte) (((i71 | i74) << 1) - (i74 ^ i71));
                int iRed = Color.red(0);
                int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
                int i75 = ~iFreeMemory;
                int i76 = ~((29 ^ i75) | (29 & i75));
                int i77 = ~iRed;
                int i78 = ~((i77 ^ iFreeMemory) | (i77 & iFreeMemory));
                int i79 = (i76 ^ i78) | (i76 & i78);
                int i80 = ~(i75 | iRed);
                int i81 = (iRed * (-958)) + 28740 + (((i79 ^ i80) | (i79 & i80)) * 959);
                int i82 = -(-((~((iRed ^ (-30)) | (iRed & (-30)))) * (-959)));
                int i83 = (i81 ^ i82) + ((i82 & i81) << 1);
                int i84 = ~iRed;
                int i85 = ~((i84 & i75) | (i84 ^ i75));
                int i86 = ~(29 | iFreeMemory);
                int i87 = -(-(((~(iRed | iFreeMemory)) | (i85 & i86) | (i85 ^ i86)) * 959));
                int i88 = ((i83 | i87) << 1) - (i87 ^ i83);
                Object[] objArr4 = new Object[1];
                k(i50, fadingEdgeLength, i63, b3, i88, objArr4);
                try {
                    Object[] objArr5 = {(String) objArr4[0]};
                    int i89 = -(SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1));
                    int i90 = ((i89 | (-574241830)) << 1) - (i89 ^ (-574241830));
                    int i91 = (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1));
                    int i92 = i91 * 866;
                    int i93 = (i92 ^ 864) + ((i92 & 864) << 1);
                    int i94 = ~i91;
                    int i95 = i93 + ((~((i94 & i42) | (i94 ^ i42))) * (-865));
                    int i96 = -(-((~(i91 | i4)) * 865));
                    int i97 = (i95 ^ i96) + ((i96 & i95) << 1);
                    int i98 = ~i47;
                    int i99 = ~((i91 & i42) | (i42 ^ i91));
                    short s2 = (short) ((i97 - (~(((i99 & i98) | (i98 ^ i99)) * 865))) - 1);
                    int i100 = -TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0);
                    int i101 = (i100 & 1512157357) + (i100 | 1512157357);
                    int i102 = -ExpandableListView.getPackedPositionType(0L);
                    int i103 = -View.MeasureSpec.makeMeasureSpec(0, 0);
                    int iUptimeMillis = (int) SystemClock.uptimeMillis();
                    int i104 = i103 * 624;
                    int i105 = (i104 & 18660) + (i104 | 18660);
                    int i106 = (29 ^ i103) | (29 & i103);
                    int i107 = (~((i106 ^ iUptimeMillis) | (i106 & iUptimeMillis))) * 623;
                    int i108 = ((i105 | i107) << 1) - (i107 ^ i105);
                    int i109 = ~iUptimeMillis;
                    int i110 = ~((~i103) | (-30));
                    int i111 = ((i109 ^ i110) | (i109 & i110)) * (-623);
                    int i112 = (i108 & i111) + (i108 | i111);
                    int i113 = ~((29 ^ i103) | (29 & i103));
                    int i114 = ~((29 ^ iUptimeMillis) | (29 & iUptimeMillis));
                    int i115 = (i113 ^ i114) | (i114 & i113);
                    int i116 = ~((i103 & iUptimeMillis) | (i103 ^ iUptimeMillis));
                    int i117 = -(-(((i116 & i115) | (i115 ^ i116)) * 623));
                    Object[] objArr6 = new Object[1];
                    k(i90, s2, i101, (byte) ((i102 & (-92)) + (i102 | (-92))), ((i112 | i117) << 1) - (i117 ^ i112), objArr6);
                    objArr3[0] = Class.forName((String) objArr6[0]).getDeclaredConstructor(String.class).newInstance(objArr5);
                    int i118 = -Drawable.resolveOpacity(0, 0);
                    int iFreeMemory2 = (int) Runtime.getRuntime().freeMemory();
                    int i119 = (i118 * (-183)) - (-1139456430);
                    int i120 = ~i118;
                    int i121 = ~((i120 ^ (-574241762)) | (i120 & (-574241762)));
                    int i122 = ~iFreeMemory2;
                    int i123 = ~((-574241762) | i122);
                    int i124 = -(-(((i123 & i121) | (i121 ^ i123)) * 184));
                    int i125 = ((i119 | i124) << 1) - (i119 ^ i124);
                    int i126 = ~((i118 & 574241761) | (574241761 ^ i118));
                    int i127 = -(-(((i126 & iFreeMemory2) | (iFreeMemory2 ^ i126)) * (-184)));
                    int i128 = ((i125 | i127) << 1) - (i127 ^ i125);
                    int i129 = (~((i120 ^ i122) | (i120 & i122))) * 184;
                    int i130 = (i128 ^ i129) + ((i129 & i128) << 1);
                    short s3 = (short) (1 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)));
                    int i131 = -Color.green(0);
                    int i132 = ((i131 | 1512157318) << 1) - (i131 ^ 1512157318);
                    int iMyTid = Process.myTid() >> 22;
                    int elapsedCpuTime2 = (int) Process.getElapsedCpuTime();
                    int i133 = (iMyTid * 69) - 7437;
                    int i134 = ~iMyTid;
                    int i135 = (i134 ^ (-112)) | (i134 & (-112));
                    int i136 = ~elapsedCpuTime2;
                    int i137 = -(-(((~((i135 & i136) | (i135 ^ i136))) | (~((iMyTid ^ 111) | (iMyTid & 111))) | (~(elapsedCpuTime2 | 111))) * (-68)));
                    int i138 = (i133 & i137) + (i133 | i137);
                    int i139 = ~elapsedCpuTime2;
                    int i140 = i134 | i139;
                    int i141 = (~((i140 & 111) | (i140 ^ 111))) * (-68);
                    int i142 = ~iMyTid;
                    int i143 = ~((i139 & (-112)) | ((-112) ^ i139));
                    byte b4 = (byte) (((((i138 | i141) << 1) - (i141 ^ i138)) - (~(((i142 & i143) | (i142 ^ i143)) * 68))) - 1);
                    int i144 = -(-(ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)));
                    int i145 = (i144 ^ (-30)) + ((i144 & (-30)) << 1);
                    Object[] objArr7 = new Object[1];
                    k(i130, s3, i132, b4, i145, objArr7);
                    try {
                        Object[] objArr8 = {(String) objArr7[0]};
                        int i146 = (-574241832) - (~(-TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0)));
                        short absoluteGravity = (short) Gravity.getAbsoluteGravity(0, 0);
                        int i147 = -ExpandableListView.getPackedPositionGroup(0L);
                        int i148 = (i147 ^ 1512157357) + ((i147 & 1512157357) << 1);
                        int i149 = -(-(KeyEvent.getMaxKeyCode() >> 16));
                        int i150 = (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1));
                        int i151 = (i150 ^ (-29)) + ((i150 & (-29)) << 1);
                        Object[] objArr9 = new Object[1];
                        k(i146, absoluteGravity, i148, (byte) ((i149 ^ (-92)) + ((i149 & (-92)) << 1)), i151, objArr9);
                        objArr3[1] = Class.forName((String) objArr9[0]).getDeclaredConstructor(String.class).newInstance(objArr8);
                        try {
                            int iKeyCodeFromString = KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING);
                            int i152 = (iKeyCodeFromString & (-574241731)) + (iKeyCodeFromString | (-574241731));
                            short windowTouchSlop = (short) (ViewConfiguration.getWindowTouchSlop() >> 8);
                            int pressedStateDuration = 1512157348 - (ViewConfiguration.getPressedStateDuration() >> 16);
                            int i153 = -View.getDefaultSize(0, 0);
                            int i154 = -View.resolveSizeAndState(0, 0, 0);
                            int i155 = (i154 ^ (-30)) + ((i154 & (-30)) << 1);
                            Object[] objArr10 = new Object[1];
                            k(i152, windowTouchSlop, pressedStateDuration, (byte) ((i153 ^ 70) + ((i153 & 70) << 1)), i155, objArr10);
                            Class<?> cls = Class.forName((String) objArr10[0]);
                            Object[] objArr11 = new Object[1];
                            l(null, 126 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'), null, "\u008a\u0082\u0081\u0085\u0089\u0085\u0088\u0082\u0081\u0085\u0087\u0086\u0085\u0084\u0083\u0082\u0081", objArr11);
                            Object objInvoke = cls.getMethod((String) objArr11[0], null).invoke(context, null);
                            try {
                                int mode = View.MeasureSpec.getMode(0);
                                int i156 = (mode ^ (-574241731)) + ((mode & (-574241731)) << 1);
                                short threadPriority = (short) ((Process.getThreadPriority(0) + 20) >> 6);
                                int i157 = 1512157349 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1));
                                int bitsPerPixel = ImageFormat.getBitsPerPixel(0);
                                int i158 = -(-((byte) KeyEvent.getModifierMetaStateMask()));
                                int i159 = (i158 ^ (-29)) + ((i158 & (-29)) << 1);
                                Object[] objArr12 = new Object[1];
                                k(i156, threadPriority, i157, (byte) ((bitsPerPixel ^ 71) + ((bitsPerPixel & 71) << 1)), i159, objArr12);
                                Class<?> cls2 = Class.forName((String) objArr12[0]);
                                int iIndexOf = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0);
                                Object[] objArr13 = new Object[1];
                                l(null, ((iIndexOf | SignalFilter.MAX_RSSI) << 1) - (iIndexOf ^ SignalFilter.MAX_RSSI), null, "\u0082\u008c\u0085\u008b\u0082\u0081\u0085\u0087\u0086\u0085\u0084\u0083\u0082\u0081", objArr13);
                                try {
                                    Object[] objArr14 = {cls2.getMethod((String) objArr13[0], null).invoke(context, null), 64};
                                    int i160 = -(-Color.argb(0, 0, 0, 0));
                                    int i161 = (i160 ^ (-574241708)) + ((i160 & (-574241708)) << 1);
                                    short defaultSize = (short) View.getDefaultSize(0, 0);
                                    int iLastIndexOf2 = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 1512157349;
                                    int i162 = -(ViewConfiguration.getScrollDefaultDelay() >> 16);
                                    int i163 = (i162 * 784) + 712;
                                    int i164 = ~i162;
                                    int i165 = (i164 ^ i47) | (i164 & i47);
                                    int i166 = (~((i165 & (-71)) | (i165 ^ (-71)))) * (-783);
                                    int i167 = (i163 ^ i166) + ((i163 & i166) << 1);
                                    int i168 = ~((i47 ^ (-71)) | (i47 & (-71)));
                                    byte b5 = (byte) (i167 + (((i164 & i168) | (i164 ^ i168)) * 783));
                                    int i169 = -(SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1));
                                    int iNextInt = new Random().nextInt(2032548501);
                                    int i170 = ~i169;
                                    int i171 = ~((i170 ^ 28) | (i170 & 28));
                                    int i172 = ~iNextInt;
                                    int i173 = (i172 ^ i169) | (i172 & i169);
                                    int i174 = ~((i173 ^ (-29)) | (i173 & (-29)));
                                    int i175 = ((i169 * 829) - 24041) + (((i171 ^ i174) | (i171 & i174)) * (-828));
                                    int i176 = (i169 & (-29)) | (i169 ^ (-29));
                                    int i177 = i175 + ((i172 | i176) * (-828));
                                    int i178 = -(-((~i176) * 828));
                                    Object[] objArr15 = new Object[1];
                                    k(i161, defaultSize, iLastIndexOf2, b5, (i177 & i178) + (i178 | i177), objArr15);
                                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                                    int i179 = -(TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
                                    Object[] objArr16 = new Object[1];
                                    l(null, (i179 & SignalFilter.MAX_RSSI) + (i179 | SignalFilter.MAX_RSSI), null, "\u008f\u008e\u0089\u008d\u0082\u0081\u0085\u0087\u0086\u0085\u0084\u0083\u0082\u0081", objArr16);
                                    Object objInvoke2 = cls3.getMethod((String) objArr16[0], String.class, Integer.TYPE).invoke(objInvoke, objArr14);
                                    int edgeSlop = ViewConfiguration.getEdgeSlop() >> 16;
                                    int i180 = (edgeSlop * 714) - 90424;
                                    int i181 = ~edgeSlop;
                                    int i182 = ~((i181 & i47) | (i181 ^ i47));
                                    int i183 = ~edgeSlop;
                                    int i184 = ~((i183 & SignalFilter.MAX_RSSI) | (i183 ^ SignalFilter.MAX_RSSI));
                                    int i185 = (i182 & i184) | (i182 ^ i184);
                                    int i186 = -128;
                                    int i187 = (edgeSlop & (-128)) | ((-128) ^ edgeSlop);
                                    int i188 = ~((i187 & i4) | (i187 ^ i4));
                                    int i189 = -(-((i185 | i188) * (-713)));
                                    int i190 = (i180 & i189) + (i180 | i189);
                                    int i191 = i188 * 1426;
                                    int i192 = ((i190 | i191) << 1) - (i191 ^ i190);
                                    int i193 = -(-((~((-128) | i47)) * 713));
                                    int i194 = (i192 & i193) + (i193 | i192);
                                    Object[] objArr17 = new Object[1];
                                    l(null, i194, null, "\u008f\u008e\u0089\u008d\u0082\u0081\u0085\u0087\u0086\u0085\u0084\u0092\u008c\u0093\u0092\u0083\u0089\u0082\u0083\u0089\u008f\u0086\u0092\u0090\u0091\u008f\u008a\u0090\u0089\u0085", objArr17);
                                    Class<?> cls4 = Class.forName((String) objArr17[0]);
                                    int i195 = -ExpandableListView.getPackedPositionType(0L);
                                    Object[] objArr18 = new Object[1];
                                    l(null, (i195 & SignalFilter.MAX_RSSI) + (i195 | SignalFilter.MAX_RSSI), null, "\u0094\u0082\u008a\u0095\u0083\u0085\u0089\u0081\u0091\u0094", objArr18);
                                    Object[] objArr19 = (Object[]) cls4.getField((String) objArr18[0]).get(objInvoke2);
                                    int length = objArr19.length;
                                    int i196 = 0;
                                    while (i196 < length) {
                                        Object obj = objArr19[i196];
                                        int i197 = -(-(ViewConfiguration.getScrollBarFadeDuration() >> 16));
                                        Object[] objArr20 = new Object[1];
                                        l(null, (i197 & SignalFilter.MAX_RSSI) + (i197 | SignalFilter.MAX_RSSI), null, "\u0099\u0098\u0097\u0092\u0096", objArr20);
                                        try {
                                            Object[] objArr21 = {(String) objArr20[0]};
                                            int i198 = (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) - 574241675;
                                            short trimmedLength = (short) TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING);
                                            int i199 = -Color.rgb(0, 0, 0);
                                            int i200 = i199 * 370;
                                            int i201 = ((i200 | (-760129014)) << 1) - (i200 ^ (-760129014));
                                            int i202 = (i199 ^ 1495380141) | (i199 & 1495380141);
                                            int i203 = i186;
                                            int i204 = -(-(((i202 ^ i47) | (i202 & i47)) * (-369)));
                                            int i205 = (i201 & i204) + (i201 | i204);
                                            int i206 = ~i199;
                                            int i207 = ~((i206 ^ i42) | (i206 & i42));
                                            int i208 = -(-(((i207 ^ 1495380141) | (i207 & 1495380141)) * (-369)));
                                            int i209 = (i205 & i208) + (i205 | i208);
                                            int i210 = ~(((-1495380142) ^ i199) | ((-1495380142) & i199));
                                            int i211 = ~(i199 | i4);
                                            int i212 = (~i199) | i47;
                                            int i213 = i209 + (((i210 ^ i211) | (i210 & i211) | (~((i212 & 1495380141) | (i212 ^ 1495380141)))) * 369);
                                            int i214 = -(ViewConfiguration.getScrollDefaultDelay() >> 16);
                                            int keyRepeatTimeout2 = ViewConfiguration.getKeyRepeatTimeout() >> 16;
                                            int i215 = ((keyRepeatTimeout2 | (-30)) << 1) - (keyRepeatTimeout2 ^ (-30));
                                            Object[] objArr22 = new Object[1];
                                            k(i198, trimmedLength, i213, (byte) ((i214 & (-10)) + (i214 | (-10))), i215, objArr22);
                                            Class<?> cls5 = Class.forName((String) objArr22[0]);
                                            int deadChar = KeyEvent.getDeadChar(0, 0) - 574241638;
                                            int i216 = -AndroidCharacter.getMirror('0');
                                            int i217 = 1512157352 - (~(SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)));
                                            int i218 = -Color.red(0);
                                            Object[] objArr23 = objArr19;
                                            int iIndexOf2 = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
                                            int i219 = iIndexOf2 * (-167);
                                            int i220 = ((i219 | 4843) << 1) - (i219 ^ 4843);
                                            int i221 = ~((~iIndexOf2) | 28);
                                            int i222 = ~(28 | i2);
                                            int i223 = (i220 - (~(((i221 ^ i222) | (i222 & i221)) * 336))) - 1;
                                            int i224 = ~(iIndexOf2 | (-29));
                                            int i225 = ~((iIndexOf2 ^ i2) | (iIndexOf2 & i2));
                                            int i226 = -(-(((i224 ^ i225) | (i224 & i225)) * (-168)));
                                            int i227 = ((((i223 | i226) << 1) - (i226 ^ i223)) - (~(((~(i47 | iIndexOf2)) | 28) * 168))) - 1;
                                            Object[] objArr24 = new Object[1];
                                            k(deadChar, (short) ((i216 ^ 48) + ((i216 & 48) << 1)), i217, (byte) ((i218 ^ 54) + ((i218 & 54) << 1)), i227, objArr24);
                                            Object objInvoke3 = cls5.getMethod((String) objArr24[0], String.class).invoke(null, objArr21);
                                            try {
                                                int i228 = -Color.red(0);
                                                int i229 = (i228 * 860) - 1221923074;
                                                int i230 = -(-((i228 | i2) * (-859)));
                                                int i231 = (i229 & i230) + (i229 | i230);
                                                int i232 = ~(i47 | i228);
                                                int i233 = ~i228;
                                                int i234 = i231 + ((i232 | (~((i233 & 574241626) | (i233 ^ 574241626) | i2))) * 859);
                                                int i235 = ~((574241626 & i42) | (574241626 ^ i42));
                                                int i236 = ~((i228 & 574241626) | (574241626 ^ i228));
                                                int i237 = (i234 - (~(((i236 & i235) | (i235 ^ i236)) * 859))) - 1;
                                                short s4 = (short) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) - 1);
                                                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                                                int i238 = ((iMakeMeasureSpec | 1512157348) << 1) - (1512157348 ^ iMakeMeasureSpec);
                                                byte bAxisFromString = (byte) (92 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING));
                                                int i239 = -(-TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'));
                                                int i240 = ((i239 | (-29)) << 1) - (i239 ^ (-29));
                                                Object[] objArr25 = new Object[1];
                                                k(i237, s4, i238, bAxisFromString, i240, objArr25);
                                                Class<?> cls6 = Class.forName((String) objArr25[0]);
                                                int i241 = -Color.alpha(0);
                                                int i242 = (i241 * (-559)) + 71247;
                                                int i243 = (~((i42 ^ i241) | (i42 & i241))) * (-560);
                                                int i244 = ((i242 | i243) << 1) - (i242 ^ i243);
                                                int i245 = (i203 ^ i241) | (i203 & i241);
                                                int i246 = (~((i245 & i2) | (i245 ^ i2))) * (-560);
                                                int i247 = (i244 & i246) + (i246 | i244);
                                                int i248 = ~i241;
                                                int i249 = ~((i248 & SignalFilter.MAX_RSSI) | (i248 ^ SignalFilter.MAX_RSSI));
                                                int i250 = ~((i47 ^ SignalFilter.MAX_RSSI) | (i47 & SignalFilter.MAX_RSSI));
                                                int i251 = -(-(((i249 & i250) | (i249 ^ i250)) * 560));
                                                int i252 = (i247 ^ i251) + ((i251 & i247) << 1);
                                                Object[] objArr26 = new Object[1];
                                                l(null, i252, null, "\u009b\u0085\u008a\u008a\u009c\u0082\u0083\u009b\u009a\u008f\u0083", objArr26);
                                                try {
                                                    Object[] objArr27 = {new ByteArrayInputStream((byte[]) cls6.getMethod((String) objArr26[0], null).invoke(obj, null))};
                                                    int size = (-574241675) - View.MeasureSpec.getSize(0);
                                                    int i253 = -(-TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'));
                                                    int i254 = -(ViewConfiguration.getTapTimeout() >> 16);
                                                    int i255 = ((i254 | 1512157357) << 1) - (i254 ^ 1512157357);
                                                    int i256 = -(-Color.blue(0));
                                                    int iIndexOf3 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING);
                                                    int i257 = iIndexOf3 * (-1939);
                                                    int i258 = (i257 ^ (-29130)) + ((i257 & (-29130)) << 1) + (((~((29 ^ iIndexOf3) | (29 & iIndexOf3))) | (~((i47 ^ (-30)) | (i47 & (-30))))) * (-970));
                                                    int i259 = ~iIndexOf3;
                                                    int i260 = i258 + ((~((i259 ^ (-30)) | (i259 & (-30)))) * 1940);
                                                    int i261 = ~((i259 & 29) | (i259 ^ 29));
                                                    int i262 = ~((i42 ^ (-30)) | (i42 & (-30)));
                                                    int i263 = -(-(((i261 & i262) | (i261 ^ i262)) * 970));
                                                    int i264 = ((i260 | i263) << 1) - (i263 ^ i260);
                                                    Object[] objArr28 = new Object[1];
                                                    k(size, (short) ((i253 ^ 1) + ((i253 & 1) << 1)), i255, (byte) ((i256 & (-10)) + (i256 | (-10))), i264, objArr28);
                                                    Class<?> cls7 = Class.forName((String) objArr28[0]);
                                                    Object[] objArr29 = new Object[1];
                                                    l(null, 126 - (~(-(AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)))), null, "\u0082\u0083\u0085\u0086\u0091\u008e\u0091\u0083\u008a\u0082\u009d\u0082\u0083\u0085\u008a\u0082\u0089\u0082\u0081", objArr29);
                                                    Object objInvoke4 = cls7.getMethod((String) objArr29[0], InputStream.class).invoke(objInvoke3, objArr27);
                                                    int i265 = 0;
                                                    while (i265 < 2) {
                                                        Object obj2 = objArr3[i265];
                                                        try {
                                                            Object[] objArr30 = new Object[1];
                                                            k((-574241599) - (ViewConfiguration.getPressedStateDuration() >> 16), (short) Color.red(0), 1512157358 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), (byte) ((-105) - (~(-TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0)))), (-30) - (Process.myTid() >> 22), objArr30);
                                                            Class<?> cls8 = Class.forName((String) objArr30[0]);
                                                            int i266 = (-574241566) - (~Color.red(0));
                                                            short sGreen = (short) Color.green(0);
                                                            int i267 = -(TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
                                                            int i268 = (i267 & 1512157354) + (i267 | 1512157354);
                                                            int iKeyCodeFromString2 = KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING);
                                                            int iMyTid2 = Process.myTid();
                                                            int i269 = iKeyCodeFromString2 * 567;
                                                            int i270 = ((i269 | (-35030)) << 1) - (i269 ^ (-35030));
                                                            int i271 = ~iKeyCodeFromString2;
                                                            int i272 = ~((i271 ^ 62) | (i271 & 62));
                                                            int i273 = i265;
                                                            int i274 = ~((i271 ^ iMyTid2) | (i271 & iMyTid2));
                                                            int i275 = -(-(((i272 ^ i274) | (i274 & i272)) * (-566)));
                                                            int i276 = (i270 & i275) + (i270 | i275);
                                                            int i277 = (~(iKeyCodeFromString2 | (-63))) * 566;
                                                            int i278 = ((-63) & i271) | (i271 ^ (-63));
                                                            byte b10 = (byte) ((i276 ^ i277) + ((i277 & i276) << 1) + ((~((i278 & iMyTid2) | (i278 ^ iMyTid2))) * 566));
                                                            int i279 = -KeyEvent.normalizeMetaState(0);
                                                            int i280 = ((i279 | (-30)) << 1) - (i279 ^ (-30));
                                                            Object[] objArr31 = new Object[1];
                                                            k(i266, sGreen, i268, b10, i280, objArr31);
                                                            if (obj2.equals(cls8.getMethod((String) objArr31[0], null).invoke(objInvoke4, null))) {
                                                                Object[] objArr32 = {new int[]{i2}, new int[]{(~(i2 & 1)) & (i2 | 1)}, null, new int[1]};
                                                                int id = (int) Thread.currentThread().getId();
                                                                int i281 = ~((-591492753) | (~id));
                                                                int i282 = ((((136216580 | i281) | (~(591492752 | id))) * (-338)) - 475722772) + (((~(id | 727709332)) | i281) * 338);
                                                                int iNextInt2 = new Random().nextInt();
                                                                int i283 = -(-(i282 * 185));
                                                                int i284 = ((-2928) ^ i283) + ((i283 & (-2928)) << 1);
                                                                int i285 = -(-(((i282 ^ (-17)) | (i282 & (-17))) * (-368)));
                                                                int i286 = (i284 & i285) + (i285 | i284);
                                                                int i287 = ~i282;
                                                                int i288 = (i287 ^ 16) | (i287 & 16);
                                                                int i289 = ~iNextInt2;
                                                                int i290 = i286 + (((i288 & i289) | (i288 ^ i289)) * 184);
                                                                int i291 = ~(i287 | (-17));
                                                                int i292 = ~iNextInt2;
                                                                int i293 = ~((i292 & 16) | (i292 ^ 16));
                                                                int i294 = (i293 & i291) | (i291 ^ i293);
                                                                int i295 = ~((i282 ^ 16) | (i282 & 16));
                                                                int i296 = -(-(((i294 & i295) | (i294 ^ i295)) * 184));
                                                                int i297 = -(-((i290 & i296) + (i296 | i290)));
                                                                int i298 = (i3 & i297) + (i3 | i297);
                                                                int i299 = (i298 << 13) ^ i298;
                                                                int i300 = i299 ^ (i299 >>> 17);
                                                                ((int[]) objArr32[3])[0] = i300 ^ (i300 << 5);
                                                                return objArr32;
                                                            }
                                                            i265 = (((i273 | (-93)) << 1) - (i273 ^ (-93))) + 94;
                                                        } catch (Throwable th2) {
                                                            Throwable cause = th2.getCause();
                                                            if (cause != null) {
                                                                throw cause;
                                                            }
                                                            throw th2;
                                                        }
                                                    }
                                                    int i301 = ((i196 | (-48)) << 1) - (i196 ^ (-48));
                                                    i196 = (i301 ^ 49) + ((i301 & 49) << 1);
                                                    i186 = i203;
                                                    i4 = i2;
                                                    objArr19 = objArr23;
                                                } catch (Throwable th3) {
                                                    Throwable cause2 = th3.getCause();
                                                    if (cause2 != null) {
                                                        throw cause2;
                                                    }
                                                    throw th3;
                                                }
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
                                } catch (Throwable th6) {
                                    Throwable cause5 = th6.getCause();
                                    if (cause5 != null) {
                                        throw cause5;
                                    }
                                    throw th6;
                                }
                            } catch (Throwable th7) {
                                Throwable cause6 = th7.getCause();
                                if (cause6 != null) {
                                    throw cause6;
                                }
                                throw th7;
                            }
                        } catch (Throwable th8) {
                            Throwable cause7 = th8.getCause();
                            if (cause7 != null) {
                                throw cause7;
                            }
                            throw th8;
                        }
                    } catch (Throwable th9) {
                        Throwable cause8 = th9.getCause();
                        if (cause8 != null) {
                            throw cause8;
                        }
                        throw th9;
                    }
                } catch (Throwable th10) {
                    Throwable cause9 = th10.getCause();
                    if (cause9 != null) {
                        throw cause9;
                    }
                    throw th10;
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            c2 = 3;
        }
        Object[] objArr33 = new Object[4];
        objArr33[0] = new int[]{i2};
        objArr33[1] = new int[]{i2};
        objArr33[c2] = new int[1];
        objArr33[2] = null;
        int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
        int i302 = ~startElapsedRealtime;
        int i303 = ~((-1011310961) | i302);
        int i304 = ~(283597515 | startElapsedRealtime);
        int i305 = (-1095689144) + ((i303 | i304) * 1150) + (((~((-283597516) | i302)) | i304) * (-575)) + (((~(startElapsedRealtime | (-1011310961))) | (~(i302 | 1011310960))) * 575);
        int i306 = (i3 - (~((i305 << 1) - i305))) - 1;
        int i307 = i306 ^ (i306 << 13);
        int i308 = i307 >>> 17;
        int i309 = ((~i307) & i308) | ((~i308) & i307);
        int i310 = i309 << 5;
        ((int[]) objArr33[c2])[0] = ((~i309) & i310) | ((~i310) & i309);
        return objArr33;
    }

    static void init$0() {
        $$a = new byte[]{87, 33, 40, SeosApduFactory.INS_CORE_ADMINISTRATION};
        $$b = 107;
    }

    private static void k(int i2, short s, int i3, byte b2, int i4, Object[] objArr) throws Throwable {
        int i5;
        long j2;
        int i10;
        int i11;
        int i12;
        l lVar = new l();
        StringBuilder sb = new StringBuilder();
        try {
            int i13 = 1;
            Object[] objArr2 = {Integer.valueOf(i4), Integer.valueOf(c)};
            int i14 = 0;
            Object objE = e.e(1036609180);
            Class cls = Integer.TYPE;
            if (objE == null) {
                byte b3 = (byte) 0;
                byte b4 = b3;
                objE = e.a(1142 - KeyEvent.getDeadChar(0, 0), 20 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), (char) ExpandableListView.getPackedPositionType(0L), -1683136635, false, $$c(b3, b4, (byte) (b4 + 2)), new Class[]{cls, cls});
            }
            int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
            boolean z = iIntValue == -1;
            if (z) {
                byte[] bArr = e;
                if (bArr != null) {
                    int length = bArr.length;
                    byte[] bArr2 = new byte[length];
                    int i15 = 0;
                    while (i15 < length) {
                        Object[] objArr3 = {Integer.valueOf(bArr[i15])};
                        Object objE2 = e.e(-1408393621);
                        if (objE2 == null) {
                            int defaultSize = 1348 - View.getDefaultSize(i14, i14);
                            int trimmedLength = 19 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING);
                            char offsetAfter = (char) (TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, i14) + 40574);
                            byte b5 = (byte) i14;
                            byte b10 = b5;
                            objE2 = e.a(defaultSize, trimmedLength, offsetAfter, 174696306, false, $$c(b5, b10, (byte) (b10 + 3)), new Class[]{cls});
                        }
                        bArr2[i15] = ((Byte) ((Method) objE2).invoke(null, objArr3)).byteValue();
                        i15++;
                        i13 = i13;
                        i14 = i14;
                    }
                    bArr = bArr2;
                }
                i5 = i13;
                int i16 = i14;
                j2 = -4629929882874451924L;
                if (bArr != null) {
                    byte[] bArr3 = e;
                    Object[] objArr4 = new Object[2];
                    objArr4[i5] = Integer.valueOf(d);
                    objArr4[i16] = Integer.valueOf(i2);
                    Object objE3 = e.e(1036609180);
                    if (objE3 == null) {
                        byte b11 = (byte) i16;
                        byte b12 = b11;
                        objE3 = e.a(1142 - Color.alpha(i16), 19 - (ViewConfiguration.getFadingEdgeLength() >> 16), (char) Color.blue(i16), -1683136635, false, $$c(b11, b12, (byte) (b12 + 2)), new Class[]{cls, cls});
                    }
                    iIntValue = (byte) (((byte) (((long) bArr3[((Integer) ((Method) objE3).invoke(null, objArr4)).intValue()]) ^ (-4629929882874451924L))) + ((int) (((long) c) ^ (-4629929882874451924L))));
                } else {
                    iIntValue = (short) (((short) (((long) b[i2 + ((int) (((long) d) ^ (-4629929882874451924L)))]) ^ (-4629929882874451924L))) + ((int) (((long) c) ^ (-4629929882874451924L))));
                }
            } else {
                i5 = 1;
                j2 = -4629929882874451924L;
            }
            if (iIntValue > 0) {
                int i17 = ((i2 + iIntValue) - 2) + ((int) (((long) d) ^ j2));
                if (z) {
                    $11 = ($10 + 115) % 128;
                    i10 = i5;
                } else {
                    i10 = 0;
                }
                lVar.c = i17 + i10;
                int i18 = a;
                Object[] objArr5 = new Object[4];
                objArr5[3] = sb;
                objArr5[2] = Integer.valueOf(i18);
                objArr5[i5] = Integer.valueOf(i3);
                objArr5[0] = lVar;
                Object objE4 = e.e(-1850415226);
                if (objE4 == null) {
                    byte b13 = (byte) 0;
                    byte b14 = b13;
                    objE4 = e.a(2158 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), 20 - (ViewConfiguration.getDoubleTapTimeout() >> 16), (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 9701), 936435359, false, $$c(b13, b14, b14), new Class[]{Object.class, cls, cls, Object.class});
                }
                ((StringBuilder) ((Method) objE4).invoke(null, objArr5)).append(lVar.b);
                lVar.a = lVar.b;
                byte[] bArr4 = e;
                if (bArr4 != null) {
                    int length2 = bArr4.length;
                    byte[] bArr5 = new byte[length2];
                    for (int i19 = 0; i19 < length2; i19++) {
                        bArr5[i19] = (byte) (((long) bArr4[i19]) ^ j2);
                    }
                    bArr4 = bArr5;
                }
                if (bArr4 != null) {
                    i11 = i5;
                    i12 = i11;
                } else {
                    i11 = i5;
                    i12 = 0;
                }
                while (true) {
                    lVar.e = i11;
                    if (lVar.e >= iIntValue) {
                        break;
                    }
                    if (i12 != 0) {
                        byte[] bArr6 = e;
                        int i20 = lVar.c;
                        lVar.c = i20 - 1;
                        lVar.b = (char) (lVar.a + (((byte) (((byte) (((long) bArr6[i20]) ^ j2)) + s)) ^ b2));
                        $11 = ($10 + 63) % 128;
                    } else {
                        short[] sArr = b;
                        int i21 = lVar.c;
                        lVar.c = i21 - 1;
                        lVar.b = (char) (lVar.a + (((short) (((short) (((long) sArr[i21]) ^ j2)) + s)) ^ b2));
                    }
                    sb.append(lVar.b);
                    lVar.a = lVar.b;
                    i11 = lVar.e + 1;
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

    private static void l(int[] iArr, int i2, String str, String str2, Object[] objArr) throws Throwable {
        char[] charArray;
        String str3 = str2;
        int i3 = $10 + 65;
        $11 = i3 % 128;
        Object bytes = str3;
        if (i3 % 2 == 0) {
            throw null;
        }
        if (str3 != null) {
            bytes = str3.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        if (str != null) {
            int i4 = $10 + 85;
            $11 = i4 % 128;
            if (i4 % 2 == 0) {
                str.toCharArray();
                throw null;
            }
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        i iVar = new i();
        char[] cArr2 = g;
        Class cls = Integer.TYPE;
        if (cArr2 != null) {
            $10 = ($11 + 85) % 128;
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            for (int i5 = 0; i5 < length; i5++) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr2[i5])};
                    Object objE = e.e(-1324525669);
                    if (objE == null) {
                        objE = e.a(KeyEvent.normalizeMetaState(0) + 282, (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 46, (char) (1 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1))), 392785538, false, "i", new Class[]{cls});
                    }
                    cArr3[i5] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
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
        Object[] objArr3 = {Integer.valueOf(i)};
        Object objE2 = e.e(-1931699853);
        if (objE2 == null) {
            byte b2 = (byte) 0;
            byte b3 = b2;
            objE2 = e.a(1678 - (ViewConfiguration.getLongPressTimeout() >> 16), 20 - (ViewConfiguration.getScrollBarSize() >> 8), (char) (8385 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))), 716742762, false, $$c(b2, b3, (byte) (b3 + 5)), new Class[]{cls});
        }
        int iIntValue = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
        if (f) {
            int length2 = bArr.length;
            iVar.d = length2;
            char[] cArr4 = new char[length2];
            iVar.a = 0;
            $10 = ($11 + 93) % 128;
            while (true) {
                int i10 = iVar.a;
                int i11 = iVar.d;
                if (i10 >= i11) {
                    objArr[0] = new String(cArr4);
                    return;
                }
                int i12 = $11 + 79;
                $10 = i12 % 128;
                if (i12 % 2 != 0) {
                    cArr4[i10] = (char) (cArr2[bArr[i11 >>> i10] - i2] >>> iIntValue);
                    Object[] objArr4 = {iVar, iVar};
                    Object objE3 = e.e(451187971);
                    if (objE3 == null) {
                        objE3 = e.a((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 236, KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 46, (char) (Color.red(0) + 41137), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                } else {
                    cArr4[i10] = (char) (cArr2[bArr[(i11 - 1) - i10] + i2] - iIntValue);
                    Object[] objArr5 = {iVar, iVar};
                    Object objE4 = e.e(451187971);
                    if (objE4 == null) {
                        objE4 = e.a(236 - Gravity.getAbsoluteGravity(0, 0), 47 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), (char) (41138 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE4).invoke(null, objArr5);
                }
            }
        } else if (h) {
            int length3 = cArr.length;
            iVar.d = length3;
            char[] cArr5 = new char[length3];
            iVar.a = 0;
            while (true) {
                int i13 = iVar.a;
                int i14 = iVar.d;
                if (i13 >= i14) {
                    objArr[0] = new String(cArr5);
                    return;
                }
                int i15 = $11 + 31;
                $10 = i15 % 128;
                if (i15 % 2 != 0) {
                    cArr5[i13] = (char) (cArr2[cArr[i14 << i13] << i2] + iIntValue);
                    Object[] objArr6 = {iVar, iVar};
                    Object objE5 = e.e(451187971);
                    if (objE5 == null) {
                        objE5 = e.a(TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 237, 46 - Color.blue(0), (char) (KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 41137), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE5).invoke(null, objArr6);
                } else {
                    cArr5[i13] = (char) (cArr2[cArr[(i14 - 1) - i13] - i2] - iIntValue);
                    Object[] objArr7 = {iVar, iVar};
                    Object objE6 = e.e(451187971);
                    if (objE6 == null) {
                        objE6 = e.a(((byte) KeyEvent.getModifierMetaStateMask()) + SeosApduFactory.INS_REMOVE, 46 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), (char) ((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 41137), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE6).invoke(null, objArr7);
                }
            }
        } else {
            int length4 = iArr.length;
            iVar.d = length4;
            char[] cArr6 = new char[length4];
            iVar.a = 0;
            while (true) {
                int i16 = iVar.a;
                int i17 = iVar.d;
                if (i16 >= i17) {
                    objArr[0] = new String(cArr6);
                    return;
                } else {
                    $10 = ($11 + 37) % 128;
                    cArr6[i16] = (char) (cArr2[iArr[(i17 - 1) - i16] - i2] - iIntValue);
                    iVar.a = i16 + 1;
                }
            }
        }
    }

    public Boolean getCardGlobalKey() {
        int i2 = j + 113;
        o = i2 % 128;
        if (i2 % 2 != 0) {
            return this.cardGlobalKey;
        }
        throw null;
    }

    public KeyNumber getCardKeyNumber() {
        int i2 = o + 3;
        j = i2 % 128;
        if (i2 % 2 == 0) {
            return this.cardKeyNumber;
        }
        throw null;
    }

    SeosConnection getCardSeosConnection() {
        int i2 = j + 73;
        o = i2 % 128;
        if (i2 % 2 != 0) {
            return this.cardSeosConnection;
        }
        throw null;
    }

    SessionParameters getCardSessionParameters() {
        int i2 = o;
        int i3 = i2 + 9;
        j = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        SessionParameters sessionParameters = this.cardSessionParameters;
        int i4 = i2 + 103;
        j = i4 % 128;
        if (i4 % 2 == 0) {
            return sessionParameters;
        }
        throw null;
    }

    public Boolean getTerminalGlobalKey() {
        int i2 = (o + 25) % 128;
        j = i2;
        Boolean bool = this.terminalGlobalKey;
        o = (i2 + 3) % 128;
        return bool;
    }

    public KeyNumber getTerminalKeyNumber() {
        int i2 = j;
        KeyNumber keyNumber = this.terminalKeyNumber;
        o = (i2 + 59) % 128;
        return keyNumber;
    }

    Session getTerminalSession() {
        int i2 = j;
        int i3 = i2 + 37;
        o = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        Session session = this.terminalSession;
        o = (i2 + 11) % 128;
        return session;
    }

    void setTerminalSession(Session session) {
        int i2 = o + 77;
        j = i2 % 128;
        if (i2 % 2 == 0) {
            this.terminalSession = session;
        } else {
            this.terminalSession = session;
            throw null;
        }
    }

    private TerminalAkeParameters(SeosConnection seosConnection, SessionParameters sessionParameters, KeyNumber keyNumber, boolean z, KeyNumber keyNumber2, boolean z2) {
        DataValidator.notNull(seosConnection, "cardSeosConnection");
        DataValidator.notNull(sessionParameters, "cardSessionParameters");
        DataValidator.notNull(keyNumber, "terminalKeyNumber");
        DataValidator.notNull(keyNumber2, "cardKeyNumber");
        DataValidator.isNull(sessionParameters.getAuthenticationKeyset(), "authenticationKeySet");
        this.cardSeosConnection = seosConnection;
        this.cardSessionParameters = sessionParameters;
        this.terminalKeyNumber = keyNumber;
        this.terminalGlobalKey = Boolean.valueOf(z);
        this.cardKeyNumber = keyNumber2;
        this.cardGlobalKey = Boolean.valueOf(z2);
    }
}
