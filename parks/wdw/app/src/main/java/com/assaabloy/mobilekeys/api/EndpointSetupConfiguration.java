package com.assaabloy.mobilekeys.api;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.mobilekeys.api.tsm.SetupAkeKey;
import com.assaabloy.mobilekeys.common.annotation.Experimental;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.l;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Random;
import java.util.Set;

/* JADX INFO: loaded from: classes13.dex */
public final class EndpointSetupConfiguration {
    public static final Region DEFAULT_REGION = Region.US;
    private final ApplicationProperty[] applicationProperties;
    private final Region region;
    private final SetupAkeKey setupAkeKey;

    /* JADX INFO: renamed from: com.assaabloy.mobilekeys.api.EndpointSetupConfiguration$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$d = 0;
        private static int $10;
        private static int $11;
        private static short[] a;
        private static int b;
        private static byte[] c;
        private static int d;
        private static int e;
        private static int f;
        private static int g;

        /* JADX WARN: Code duplicated, block: B:10:0x0022  */
        /* JADX WARN: Code duplicated, block: B:8:0x001c  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x002c). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0022
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$e(int r6, int r7, int r8) {
            /*
                byte[] r0 = com.assaabloy.mobilekeys.api.EndpointSetupConfiguration.AnonymousClass2.$$c
                int r8 = r8 + 98
                int r6 = r6 * 3
                int r6 = 1 - r6
                int r7 = r7 + 4
                byte[] r1 = new byte[r6]
                r2 = 0
                if (r0 != 0) goto L14
                r8 = r7
                r3 = r0
                r4 = r2
                r0 = r6
                goto L2c
            L14:
                r3 = r2
            L15:
                byte r4 = (byte) r8
                r1[r3] = r4
                int r3 = r3 + 1
                if (r3 != r6) goto L22
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L22:
                int r7 = r7 + 1
                r4 = r0[r7]
                r5 = r8
                r8 = r7
                r7 = r4
                r4 = r3
                r3 = r0
                r0 = r5
            L2c:
                int r7 = -r7
                int r7 = r7 + r0
                r0 = r8
                r8 = r7
                r7 = r0
                r0 = r3
                r3 = r4
                goto L15
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.EndpointSetupConfiguration.AnonymousClass2.$$e(int, int, int):java.lang.String");
        }

        static {
            init$1();
            $10 = 0;
            $11 = 1;
            init$0();
            g = 0;
            f = 1;
            d = 465310677;
            e = 1280141331;
            b = -1844993634;
            c = new byte[]{-12, -42, 57, SeosApduFactory.INS_PUT_DATA, 12, -43, 102, 63, -112, 12, 3, SeosApduFactory.INS_PUT_DATA, 12, -43, 6, 31, SeosApduFactory.INS_RESPONSE, -47, -48, -41, 4, -36, 7, -1, 64, -9, SeosApduFactory.INS_SELECT_AID, -110, -50, 69, -12, 90, -51, -15, -52, -13, 79, -66, -100, 94, -51, -49, -66, -51, -118, -20, -16, -81, -6, 84, -9, -13, -14, -15, SeosApduFactory.INS_SELECT_ADF, -128, 84, SeosApduFactory.INS_FS_OPS, -14, 107, 51, -81, -66, -10, -81, -16, -95, -70, -29, -52, -13, -14, -89, -1, -94, -22, 109, 27, 68, 27, -15, 117, -56, 77, 125, 50, 5, 98, 4, 122, 27, 97, 5, 63, 77, 125, 103, 4, 33, -93, 51, 99, 9, 34, 112, 23, 55, 62, -30, 69, -108, -99, 68, -98, 76, -109, SeosApduFactory.INS_AMR, -99, -120, 7, SeosApduFactory.INS_AMR, -18};
        }

        /* JADX WARN: Code duplicated, block: B:34:0x06bb  */
        /* JADX WARN: Code duplicated, block: B:36:0x06c1  */
        public static Object[] b(Context context, int i, int i2, int i3) throws Throwable {
            Object[] objArr;
            boolean zEquals;
            int i4 = g;
            int i5 = (((i4 | 39) << 1) - (i4 ^ 39)) % 128;
            f = i5;
            if (context == null) {
                Object[] objArr2 = {new int[]{i}, new int[]{i}, null, new int[]{(i | i) & (~(i & i))}};
                int i10 = (i3 - (~(-(-((((-2082667436) + ((~((~i) | 727711739)) * (-116))) + ((35458745 | i) * 116)) + (((~(i | (-692254700))) | 1705) * 116)))))) - 1;
                int i11 = i10 << 13;
                int i12 = (i10 | i11) & (~(i10 & i11));
                int i13 = i12 >>> 17;
                int i14 = (i12 | i13) & (~(i12 & i13));
                int i15 = i14 << 5;
                return objArr2;
            }
            g = (((i5 | 17) << 1) - (i5 ^ 17)) % 128;
            try {
                int iRgb = Color.rgb(0, 0, 0);
                int i16 = (iRgb & (-1458666489)) + (iRgb | (-1458666489));
                int i17 = -(-(AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)));
                int i18 = 565524141 - (~(-ImageFormat.getBitsPerPixel(0)));
                int i19 = -TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0);
                int startUptimeMillis = (int) Process.getStartUptimeMillis();
                int i20 = i19 * 55;
                int i21 = ((i20 | (-2247)) << 1) - (i20 ^ (-2247));
                int i22 = ~((~i19) | 21);
                int i23 = ~startUptimeMillis;
                int i24 = (i21 - (~((i22 | (~((i23 ^ 21) | (i23 & 21)))) * (-108)))) - 1;
                int i25 = ~i19;
                int i26 = ~((i25 & startUptimeMillis) | (i25 ^ startUptimeMillis));
                int i27 = ~(((-22) ^ i19) | ((-22) & i19));
                int i28 = (i26 ^ i27) | (i26 & i27);
                int i29 = ~((i23 ^ i19) | (i23 & i19));
                int i30 = -(-(((i28 & i29) | (i28 ^ i29)) * 54));
                int i31 = (i24 ^ i30) + ((i24 & i30) << 1);
                int i32 = ((~(((-22) & i19) | ((-22) ^ i19))) | startUptimeMillis) * 54;
                byte b2 = (byte) (((i31 | i32) << 1) - (i32 ^ i31));
                int threadPriority = Process.getThreadPriority(0);
                int iNextInt = new Random().nextInt(54583919);
                int i33 = 5460 + (threadPriority * (-271));
                int i34 = ~threadPriority;
                int i35 = ((-21) ^ i34) | (i34 & (-21));
                int i36 = ~iNextInt;
                int i37 = ~((i35 ^ i36) | (i35 & i36));
                int i38 = (threadPriority ^ 20) | (threadPriority & 20);
                int i39 = ~((i38 ^ iNextInt) | (i38 & iNextInt));
                int i40 = -(-(((i37 ^ i39) | (i37 & i39)) * (-272)));
                int i41 = (i33 ^ i40) + ((i40 & i33) << 1);
                int i42 = ~((-21) | threadPriority);
                int i43 = ~((-21) | iNextInt);
                int i44 = (i41 - (~(-(-(((i42 ^ i43) | (i43 & i42)) * (-272)))))) - 1;
                int i45 = ~((iNextInt & 20) | (iNextInt ^ 20));
                int i46 = -(-(((threadPriority & i45) | (threadPriority ^ i45)) * 272));
                int i47 = -(((i44 & i46) + (i46 | i44)) >> 6);
                int i48 = (~i47) | (-64);
                int i49 = ((((i47 * (-520)) - 33408) + ((~((i48 & i) | (i48 ^ i))) * 521)) - (~(-(-((~((63 ^ i47) | (63 & i47))) * (-1042)))))) - 1;
                int i50 = ~(63 | i47);
                int i51 = ~i47;
                int i52 = ~i;
                int i53 = (i51 ^ i52) | (i51 & i52);
                int i54 = i49 + (((~((i53 ^ (-64)) | (i53 & (-64)))) | i50) * 521);
                Object[] objArr3 = new Object[1];
                h(i16, (short) (((i17 | (-17)) << 1) - (i17 ^ (-17))), i18, b2, i54, objArr3);
                Class<?> cls = Class.forName((String) objArr3[0]);
                int i55 = -(ViewConfiguration.getEdgeSlop() >> 16);
                int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
                int i56 = i55 * (-721);
                int i57 = (i56 & (-1356994686)) + (i56 | (-1356994686));
                int i58 = ~iMaxMemory;
                int i59 = ~i55;
                int i60 = ~((i59 ^ 1475443681) | (i59 & 1475443681));
                int i61 = (i58 ^ i60) | (i58 & i60);
                int i62 = (i55 ^ (-1475443682)) | (i55 & (-1475443682));
                int i63 = ~i62;
                int i64 = i57 + (((i61 ^ i63) | (i61 & i63)) * 1444);
                int i65 = ~i62;
                int i66 = ~((i55 ^ iMaxMemory) | (i55 & iMaxMemory));
                int i67 = (i65 & i66) | (i65 ^ i66);
                int i68 = ~((iMaxMemory & (-1475443682)) | (iMaxMemory ^ (-1475443682)));
                int i69 = -(-(((i68 & i67) | (i67 ^ i68)) * (-1444)));
                int i70 = ((i64 | i69) << 1) - (i69 ^ i64);
                int i71 = ~i55;
                int i72 = ~((i71 & (-1475443682)) | (i71 ^ (-1475443682)));
                int i73 = ~(i55 | 1475443681);
                int i74 = i70 + (((i73 & i72) | (i72 ^ i73)) * 722);
                int i75 = -Drawable.resolveOpacity(0, 0);
                int i76 = ~((34 & i75) | (34 ^ i75));
                int i77 = ~i75;
                int i78 = (i75 * (-500)) + 17500 + ((i76 | (~(i77 | (-35) | i))) * 501);
                int i79 = ~i75;
                int i80 = (~((i79 & 34) | (i79 ^ 34))) * 1002;
                int i81 = ((i78 | i80) << 1) - (i80 ^ i78);
                int i82 = ~i;
                int i83 = (i77 ^ i82) | (i77 & i82);
                short s = (short) (i81 + ((~((i83 & (-35)) | (i83 ^ (-35)))) * 501));
                int i84 = -TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0);
                int i85 = i84 * (-183);
                int i86 = (i85 & 1542752276) + (i85 | 1542752276);
                int i87 = ~i84;
                int i88 = (i86 - (~(-(-(((i87 ^ 565524148) | (i87 & 565524148)) * (-368)))))) - 1;
                int i89 = (i84 ^ (-565524149)) | (i84 & (-565524149));
                int i90 = ((i89 ^ i52) | (i89 & i52)) * 184;
                int i91 = (i88 & i90) + (i90 | i88);
                int i92 = ~((i87 & (-565524149)) | (i87 ^ (-565524149)));
                int i93 = ~((i82 ^ i84) | (i82 & i84));
                int i94 = -(-(((~((i84 & 565524148) | (i84 ^ 565524148))) | (i92 & i93) | (i92 ^ i93)) * 184));
                int i95 = (i91 & i94) + (i91 | i94);
                byte trimmedLength = (byte) (64 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING));
                int i96 = -ExpandableListView.getPackedPositionGroup(0L);
                int i97 = ((i96 | (-64)) << 1) - (i96 ^ (-64));
                Object[] objArr4 = new Object[1];
                h(i74, s, i95, trimmedLength, i97, objArr4);
                Object objInvoke = cls.getMethod((String) objArr4[0], null).invoke(context, null);
                int i98 = (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) - 1475443664;
                short s2 = (short) ((-52) - (~(CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1))));
                int iRgb2 = 548746927 - Color.rgb(0, 0, 0);
                int keyRepeatTimeout = ViewConfiguration.getKeyRepeatTimeout() >> 16;
                int i99 = keyRepeatTimeout * (-515);
                int i100 = ((i99 | 44462) << 1) - (i99 ^ 44462);
                int i101 = ~(((-87) & i) | ((-87) ^ i));
                int i102 = ~((i52 ^ keyRepeatTimeout) | (i52 & keyRepeatTimeout));
                int i103 = -(-(((i101 ^ i102) | (i101 & i102) | (~((i82 ^ 86) | (i82 & 86)))) * (-516)));
                int i104 = (i100 & i103) + (i100 | i103);
                int i105 = ~keyRepeatTimeout;
                int i106 = (i105 ^ (-87)) | (i105 & (-87));
                int i107 = ~((i106 ^ i) | (i106 & i));
                int i108 = (i105 ^ i52) | (i105 & i52);
                int i109 = ~((i108 ^ 86) | (i108 & 86));
                int i110 = i104 + (((i107 & i109) | (i107 ^ i109)) * 516);
                int i111 = ~((i105 & 86) | (i105 ^ 86));
                int i112 = ~((i52 ^ 86) | (i52 & 86));
                int i113 = ((i111 & i112) | (i111 ^ i112)) * 516;
                byte b3 = (byte) ((i110 ^ i113) + ((i113 & i110) << 1));
                int iResolveOpacity = Drawable.resolveOpacity(0, 0);
                int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
                int i114 = iResolveOpacity * (-947);
                int i115 = ((i114 | (-60736)) << 1) - (i114 ^ (-60736));
                int i116 = ~iResolveOpacity;
                int i117 = ~((63 ^ iFreeMemory) | (63 & iFreeMemory));
                int i118 = i115 + (((i116 ^ i117) | (i116 & i117)) * (-948));
                int i119 = ~iResolveOpacity;
                int i120 = (i119 & 63) | (i119 ^ 63);
                int i121 = ~iFreeMemory;
                int i122 = -(-((~((i121 & i120) | (i120 ^ i121))) * (-948)));
                int i123 = (((i118 & i122) + (i118 | i122)) - (~((iResolveOpacity | 63) * 948))) - 1;
                Object[] objArr5 = new Object[1];
                h(i98, s2, iRgb2, b3, i123, objArr5);
                Class<?> cls2 = Class.forName((String) objArr5[0]);
                int bitsPerPixel = ImageFormat.getBitsPerPixel(0);
                int i124 = (bitsPerPixel ^ (-1475443629)) + ((bitsPerPixel & (-1475443629)) << 1);
                short edgeSlop = (short) ((ViewConfiguration.getEdgeSlop() >> 16) - 82);
                int iKeyCodeFromString = KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING);
                int iMyPid = Process.myPid();
                int i125 = iKeyCodeFromString * 284;
                int i126 = ((i125 | (-564019784)) << 1) - (i125 ^ (-564019784));
                int i127 = ~iKeyCodeFromString;
                int i128 = i126 + (((~((i127 ^ iMyPid) | (i127 & iMyPid))) | (~((i127 ^ 565524148) | (565524148 & i127)))) * (-283)) + ((~(((-565524149) ^ iKeyCodeFromString) | ((-565524149) & iKeyCodeFromString))) * 283);
                int i129 = (~iKeyCodeFromString) | (-565524149);
                int i130 = (~((i129 & iMyPid) | (i129 ^ iMyPid))) * 283;
                int i131 = (i128 ^ i130) + ((i128 & i130) << 1);
                int i132 = -TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
                int i133 = i132 * 85;
                int i134 = (i133 & (-2550)) + (i133 | (-2550));
                int i135 = ~((~i132) | 29);
                int i136 = ~i132;
                int i137 = ~((i136 & i52) | (i136 ^ i52));
                int i138 = (i135 & i137) | (i135 ^ i137);
                int i139 = ~((29 ^ i52) | (29 & i52));
                int i140 = (i138 ^ i139) | (i138 & i139);
                int i141 = (i132 ^ (-30)) | (i132 & (-30));
                int i142 = 29;
                int i143 = ~((i141 ^ i) | (i141 & i));
                int i144 = i140 ^ i143;
                int i145 = (i144 | (i140 & i143)) * (-84);
                int i146 = ((i134 | i145) << 1) - (i145 ^ i134);
                int i147 = ~((29 ^ i) | (29 & i));
                int i148 = (i146 - (~(-(-((((i132 & i147) | (i132 ^ i147)) | (~((i82 ^ (-30)) | (i82 & (-30))))) * (-84)))))) - 1;
                int i149 = ~((i52 ^ (-30)) | (i52 & (-30)));
                int i150 = ~i141;
                Object[] objArr6 = new Object[1];
                h(i124, edgeSlop, i131, (byte) ((i148 - (~(-(-(((i149 & i150) | (i149 ^ i150)) * 84))))) - 1), (ViewConfiguration.getTouchSlop() >> 8) - 64, objArr6);
                if ((cls2.getField((String) objArr6[0]).getInt(objInvoke) & 2) != 0) {
                    int i151 = f;
                    g = (((i151 | 43) << 1) - (i151 ^ 43)) % 128;
                    objArr = new Object[]{new int[]{i}, new int[]{i ^ 1}, null, new int[]{((~i) & i) | ((~i) & i)}};
                    int i152 = (-1940040700) + (((~((-210211283) | i)) | 209719506) * 104) + ((~(517993938 | i52)) * (-104)) + ((517502162 | i) * 104) + 16;
                    int i153 = (i3 ^ i152) + ((i152 & i3) << 1);
                    int i154 = i153 << 13;
                    int i155 = (i153 | i154) & (~(i153 & i154));
                    int i156 = i155 >>> 17;
                    int i157 = (i155 | i156) & (~(i155 & i156));
                    int i158 = i157 << 5;
                    g = ((i151 ^ 43) + ((i151 & 43) << 1)) % 128;
                } else {
                    objArr = new Object[]{new int[]{i}, new int[]{i}, null, new int[]{(i | i) & (~(i & i))}};
                    int i159 = ~(178110993 | i);
                    int i160 = (((169705984 | i159) * (-196)) - 2017033824) + ((i159 | 8405009) * 196);
                    int i161 = i160 * (-721);
                    int i162 = i3 * (-721);
                    int i163 = ((i161 | i162) << 1) - (i161 ^ i162);
                    int i164 = ~i160;
                    int i165 = ~i3;
                    int i166 = ~((i164 & i165) | (i164 ^ i165));
                    int i167 = (i160 ^ i3) | (i160 & i3);
                    int i168 = -(-(((i166 & i52) | (i52 ^ i166) | (~i167)) * 1444));
                    int i169 = (i163 ^ i168) + ((i168 & i163) << 1);
                    int i170 = ~i167;
                    int i171 = ~((i160 ^ i) | (i160 & i));
                    int i172 = (i170 & i171) | (i170 ^ i171);
                    int i173 = ~((i3 ^ i) | (i3 & i));
                    int i174 = ((i172 & i173) | (i172 ^ i173)) * (-1444);
                    int i175 = ((i169 | i174) << 1) - (i174 ^ i169);
                    int i176 = ~i160;
                    int i177 = ~((i176 & i3) | (i176 ^ i3));
                    int i178 = ~i3;
                    int i179 = ~((i160 & i178) | (i178 ^ i160));
                    int i180 = (i175 - (~(((i177 & i179) | (i177 ^ i179)) * 722))) - 1;
                    int i181 = i180 << 13;
                    int i182 = (i181 & (~i180)) | ((~i181) & i180);
                    int i183 = i182 >>> 17;
                    int i184 = (i182 | i183) & (~(i182 & i183));
                    int i185 = i184 << 5;
                }
                if (((int[]) objArr[1])[0] != i) {
                    int i186 = f;
                    int i187 = (i186 ^ 87) + ((i186 & 87) << 1);
                    g = i187 % 128;
                    if (i187 % 2 == 0) {
                        return objArr;
                    }
                    throw null;
                }
                try {
                    Object objE = e.e(1423865670);
                    if (objE == null) {
                        int maxKeyCode = (KeyEvent.getMaxKeyCode() >> 16) + 1796;
                        int iKeyCodeFromString2 = KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 20;
                        char c2 = (char) ((-1) - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)));
                        byte b4 = (byte) 0;
                        byte b5 = b4;
                        Object[] objArr7 = new Object[1];
                        i(b4, b5, (byte) (b5 + 1), objArr7);
                        objE = e.a(maxKeyCode, iKeyCodeFromString2, c2, -222671265, false, (String) objArr7[0], new Class[0]);
                    }
                    Set set = (Set) ((Method) objE).invoke(null, null);
                    Object objE2 = e.e(-1759989526);
                    if (objE2 == null) {
                        int iResolveSizeAndState = 1796 - View.resolveSizeAndState(0, 0, 0);
                        int fadingEdgeLength = 20 - (ViewConfiguration.getFadingEdgeLength() >> 16);
                        char mirror = (char) ('0' - AndroidCharacter.getMirror('0'));
                        byte b10 = (byte) 0;
                        byte b11 = b10;
                        Object[] objArr8 = new Object[1];
                        i(b10, b11, b11, objArr8);
                        objE2 = e.a(iResolveSizeAndState, fadingEdgeLength, mirror, 830245363, false, (String) objArr8[0], null);
                    }
                    if (!set.contains(((Field) objE2).get(null))) {
                        Object objE3 = e.e(-1758142484);
                        if (objE3 == null) {
                            int pressedStateDuration = 1796 - (ViewConfiguration.getPressedStateDuration() >> 16);
                            int iRgb3 = (-16777196) - Color.rgb(0, 0, 0);
                            char cResolveOpacity = (char) Drawable.resolveOpacity(0, 0);
                            byte b12 = (byte) 0;
                            byte b13 = b12;
                            Object[] objArr9 = new Object[1];
                            i(b12, b13, (byte) (b13 + 2), objArr9);
                            objE3 = e.a(pressedStateDuration, iRgb3, cResolveOpacity, 827385589, false, (String) objArr9[0], null);
                        }
                        if (set.contains(((Field) objE3).get(null))) {
                            if (Build.VERSION.SDK_INT == 30) {
                                int i188 = f;
                                g = (((i188 | 81) << 1) - (i188 ^ 81)) % 128;
                                Object[] objArr10 = {new int[]{i}, new int[]{i}, null, new int[1]};
                                int iMyUid = Process.myUid();
                                int i189 = ~iMyUid;
                                int i190 = (~((-370685641) | i189)) | 35139584;
                                int i191 = ~(iMyUid | (-21481749));
                                int i192 = 1875815920 + ((i190 | i191) * (-713)) + (i191 * 1426) + ((~((-357027805) | i189)) * 713);
                                int i193 = (i192 * (-244)) + (i3 * 246);
                                int i194 = ~i3;
                                int i195 = -(-(((~((~i3) | i192)) | (~((i194 ^ i82) | (i82 & i194)))) * (-245)));
                                int i196 = (i193 & i195) + (i195 | i193);
                                int i197 = ~((i & i194) | (i194 ^ i));
                                int i198 = i197 * (-245);
                                int i199 = (((i196 ^ i198) + ((i198 & i196) << 1)) - (~(((i197 & i192) | (i192 ^ i197)) * 245))) - 1;
                                int i200 = i199 << 13;
                                int i201 = (i200 | i199) & (~(i199 & i200));
                                int i202 = i201 >>> 17;
                                int i203 = ((~i201) & i202) | ((~i202) & i201);
                                int i204 = i203 << 5;
                                ((int[]) objArr10[3])[0] = (i203 | i204) & (~(i203 & i204));
                                return objArr10;
                            }
                        }
                    } else if (Build.VERSION.SDK_INT == 30) {
                        int i1810 = f;
                        g = (((i1810 | 81) << 1) - (i1810 ^ 81)) % 128;
                        Object[] objArr11 = {new int[]{i}, new int[]{i}, null, new int[1]};
                        int iMyUid2 = Process.myUid();
                        int i1811 = ~iMyUid2;
                        int i1910 = (~((-370685641) | i1811)) | 35139584;
                        int i1911 = ~(iMyUid2 | (-21481749));
                        int i1912 = 1875815920 + ((i1910 | i1911) * (-713)) + (i1911 * 1426) + ((~((-357027805) | i1811)) * 713);
                        int i1913 = (i1912 * (-244)) + (i3 * 246);
                        int i1914 = ~i3;
                        int i1915 = -(-(((~((~i3) | i1912)) | (~((i1914 ^ i82) | (i82 & i1914)))) * (-245)));
                        int i1916 = (i1913 & i1915) + (i1915 | i1913);
                        int i1917 = ~((i & i1914) | (i1914 ^ i));
                        int i1918 = i1917 * (-245);
                        int i1919 = (((i1916 ^ i1918) + ((i1918 & i1916) << 1)) - (~(((i1917 & i1912) | (i1912 ^ i1917)) * 245))) - 1;
                        int i205 = i1919 << 13;
                        int i206 = (i205 | i1919) & (~(i1919 & i205));
                        int i207 = i206 >>> 17;
                        int i208 = ((~i206) & i207) | ((~i207) & i206);
                        int i209 = i208 << 5;
                        ((int[]) objArr11[3])[0] = (i208 | i209) & (~(i208 & i209));
                        return objArr11;
                    }
                    if ((i2 & 32) == 0) {
                        int i210 = f;
                        g = (((i210 | 9) << 1) - (i210 ^ 9)) % 128;
                        try {
                            try {
                                if (Build.VERSION.SDK_INT > 33) {
                                    int i211 = -(ViewConfiguration.getMaximumFlingVelocity() >> 16);
                                    int iFreeMemory2 = (int) Runtime.getRuntime().freeMemory();
                                    int i212 = i211 * 615;
                                    int i213 = (i212 & (-1791157331)) + (i212 | (-1791157331));
                                    int i214 = ~i211;
                                    int i215 = ~((i214 ^ (-1475443625)) | (i214 & (-1475443625)));
                                    int i216 = (iFreeMemory2 ^ i215) | (iFreeMemory2 & i215);
                                    int i217 = ~((1475443624 ^ i211) | (1475443624 & i211));
                                    i144 = i216 ^ i217;
                                    int i218 = -(-((i144 | (i216 & i217)) * 614));
                                    int i219 = (i213 ^ i218) + ((i213 & i218) << 1);
                                    int i220 = ~i211;
                                    int i221 = ~iFreeMemory2;
                                    int i222 = ~((i220 & i221) | (i220 ^ i221));
                                    int i223 = (i222 & i215) | (i222 ^ i215);
                                    int i224 = ~((i221 ^ (-1475443625)) | (i221 & (-1475443625)));
                                    int i225 = -(-(((i223 & i224) | (i223 ^ i224)) * (-1228)));
                                    int i226 = (i214 & 1475443624) | (i214 ^ 1475443624);
                                    int i227 = ~((i226 & i221) | (i226 ^ i221));
                                    int i228 = i211 | i221;
                                    int i229 = ~((i228 & (-1475443625)) | (i228 ^ (-1475443625)));
                                    int i230 = (((i219 | i225) << 1) - (i225 ^ i219)) + (((i229 & i227) | (i227 ^ i229)) * 614);
                                    int i231 = -(SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1));
                                    int i232 = ~i231;
                                    int i233 = ((i231 * (-496)) - 35216) + ((~((i232 ^ (-72)) | (i232 & (-72)))) * 497);
                                    int i234 = i232 | (-72);
                                    int i235 = ~((i234 & i) | (i234 ^ i));
                                    int i236 = ((-72) ^ i52) | ((-72) & i52);
                                    int i237 = ~((i236 & i231) | (i236 ^ i231));
                                    int i238 = ((i235 & i237) | (i235 ^ i237)) * 497;
                                    int i239 = (i233 & i238) + (i233 | i238);
                                    int i240 = ~(i232 | i52);
                                    int i241 = ~((i232 & 71) | (i232 ^ 71));
                                    int i242 = (i240 & i241) | (i240 ^ i241);
                                    int i243 = ~((i231 & (-72)) | ((-72) ^ i231) | i);
                                    short s3 = (short) (i239 + (((i243 & i242) | (i242 ^ i243)) * 497));
                                    int i244 = 565524092 - (~(-View.resolveSizeAndState(0, 0, 0)));
                                    int i245 = (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                                    Object[] objArr12 = new Object[1];
                                    h(i230, s3, i244, (byte) ((i245 ^ 109) + ((i245 & 109) << 1)), (-65) - (~(-(TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)))), objArr12);
                                    try {
                                        Object[] objArr13 = {(String) objArr12[0]};
                                        Object objE4 = e.e(773850162);
                                        if (objE4 == null) {
                                            int iIndexOf = 2099 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING);
                                            int trimmedLength2 = TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 19;
                                            char cIndexOf = (char) (60986 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING));
                                            byte b14 = (byte) 0;
                                            byte b15 = b14;
                                            Object[] objArr14 = new Object[1];
                                            i(b14, b15, (byte) (b15 + 1), objArr14);
                                            objE4 = e.a(iIndexOf, trimmedLength2, cIndexOf, -2008793813, false, (String) objArr14[0], new Class[]{String.class});
                                        }
                                        long jLongValue = ((Long) ((Method) objE4).invoke(null, objArr13)).longValue();
                                        long j = -732927053;
                                        i144 = i82;
                                        long j2 = 433;
                                        long j3 = -1;
                                        long j4 = j ^ j3;
                                        i142 = -1;
                                        long j5 = i;
                                        long j10 = (((long) (-432)) * j) + (((long) 434) * jLongValue) + ((((j4 | (j5 ^ j3)) | jLongValue) ^ j3) * j2) + (((long) (-433)) * (j4 | (((jLongValue ^ j3) | j5) ^ j3))) + (j2 * (((j4 | j5) ^ j3) | ((j | jLongValue) ^ j3))) + ((long) 1641461501);
                                        int i246 = ((int) (j10 >> 32)) & (451980314 + (((~(370963794 | i)) | (-1066262617)) * (-668)) + ((370963794 | (~((-1066262617) | i))) * 1336) + (((-696352777) | i) * 668));
                                        int i247 = ((int) j10) & (1453938690 + (((~((-1461961722) | i52)) | 1395779164) * 519) + (((~((-67240354) | i52)) | (~(1463019517 | i))) * (-519)) + (((~(1395779164 | i)) | 1461961721) * 519));
                                        if (((i246 & i247) | (i246 ^ i247)) == 1) {
                                            int i248 = f + 19;
                                            g = i248 % 128;
                                            if (i248 % 2 == 0) {
                                                zEquals = true;
                                            }
                                        } else {
                                            f = (g + 73) % 128;
                                        }
                                        zEquals = false;
                                    } catch (Throwable th2) {
                                        Throwable cause = th2.getCause();
                                        if (cause != null) {
                                            throw cause;
                                        }
                                        throw th2;
                                    }
                                } else {
                                    i142 = -1;
                                    i144 = i82;
                                    int i249 = (-1475443598) - (~(-View.getDefaultSize(0, 0)));
                                    int i250 = -TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0);
                                    short s4 = (short) ((i250 & (-15)) + (i250 | (-15)));
                                    int offsetBefore = TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
                                    int i251 = offsetBefore * (-112);
                                    int i252 = (((i251 | 1085803520) << 1) - (i251 ^ 1085803520)) + (((~((-565524161) | i52)) | offsetBefore) * 226);
                                    int i253 = ~offsetBefore;
                                    int i254 = (~(i253 | i)) | (~((565524160 & i253) | (i253 ^ 565524160)));
                                    int i255 = ((-565524161) ^ i52) | ((-565524161) & i52);
                                    int i256 = ~((offsetBefore & i255) | (i255 ^ offsetBefore));
                                    int i257 = (((i252 - (~(-(-(((i256 & i254) | (i254 ^ i256)) * (-113)))))) - 1) - (~(-(-((~((-565524161) | i)) * 113))))) - 1;
                                    int i258 = -(ViewConfiguration.getPressedStateDuration() >> 16);
                                    int iMyUid3 = Process.myUid();
                                    int i259 = i258 * (-496);
                                    int i260 = ((i259 | 46128) << 1) - (i259 ^ 46128);
                                    int i261 = ~i258;
                                    int i262 = -(-((~((i261 ^ 92) | (i261 & 92))) * 497));
                                    int i263 = ((i260 | i262) << 1) - (i262 ^ i260);
                                    int i264 = (i261 & 92) | (i261 ^ 92);
                                    int i265 = ~((i264 & iMyUid3) | (i264 ^ iMyUid3));
                                    int i266 = ~iMyUid3;
                                    int i267 = 92 | i266;
                                    int i268 = ~((i267 & i258) | (i267 ^ i258));
                                    int i269 = -(-(((i265 & i268) | (i265 ^ i268)) * 497));
                                    int i270 = (i263 & i269) + (i269 | i263);
                                    int i271 = ~i258;
                                    int i272 = ~((i266 & i271) | (i271 ^ i266));
                                    int i273 = ~((i271 & (-93)) | (i271 ^ (-93)));
                                    int i274 = (i273 & i272) | (i272 ^ i273);
                                    int i275 = i258 | 92;
                                    int i276 = ~((i275 & iMyUid3) | (i275 ^ iMyUid3));
                                    Object[] objArr15 = new Object[1];
                                    h(i249, s4, i257, (byte) (i270 + (((i276 & i274) | (i274 ^ i276)) * 497)), (-64) - Color.red(0), objArr15);
                                    try {
                                        Object[] objArr16 = {(String) objArr15[0]};
                                        Object objE5 = e.e(-1308941490);
                                        if (objE5 == null) {
                                            int iLastIndexOf = 975 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0');
                                            int scrollBarFadeDuration = (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 19;
                                            char edgeSlop2 = (char) (8784 - (ViewConfiguration.getEdgeSlop() >> 16));
                                            byte b16 = (byte) 0;
                                            byte b17 = b16;
                                            Object[] objArr17 = new Object[1];
                                            i(b16, b17, b17, objArr17);
                                            objE5 = e.a(iLastIndexOf, scrollBarFadeDuration, edgeSlop2, 396302935, false, (String) objArr17[0], new Class[]{String.class});
                                        }
                                        Object objInvoke2 = ((Method) objE5).invoke(null, objArr16);
                                        int i277 = -(AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
                                        int i278 = ~((1475443582 & i144) | (1475443582 ^ i144));
                                        int i279 = ~((1475443582 & i277) | (1475443582 ^ i277));
                                        int i280 = (i277 * 465) + 230578865 + (((i278 & i279) | (i278 ^ i279) | (~((i52 ^ i277) | (i52 & i277)))) * 464);
                                        int i281 = (~i277) | i;
                                        int i282 = i280 + (((i281 & 1475443582) | (i281 ^ 1475443582)) * (-464));
                                        int i283 = ~((i277 & i) | (i277 ^ i));
                                        int i284 = ((i283 & i279) | (i279 ^ i283)) * 464;
                                        int i285 = ((i282 | i284) << 1) - (i284 ^ i282);
                                        short tapTimeout = (short) ((ViewConfiguration.getTapTimeout() >> 16) - 49);
                                        int i286 = 565524095 - (~(-(-TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0))));
                                        int i287 = -(Process.myPid() >> 22);
                                        Object[] objArr18 = new Object[1];
                                        h(i285, tapTimeout, i286, (byte) ((i287 ^ (-83)) + ((i287 & (-83)) << 1)), (-65) - (~(-(-View.resolveSizeAndState(0, 0, 0)))), objArr18);
                                        zEquals = objInvoke2.equals((String) objArr18[0]);
                                    } catch (Throwable th3) {
                                        Throwable cause2 = th3.getCause();
                                        if (cause2 != null) {
                                            throw cause2;
                                        }
                                        throw th3;
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        } catch (Exception unused2) {
                            i142 = -1;
                            i144 = i82;
                        }
                        if (zEquals) {
                            Object[] objArr19 = {new int[]{i}, new int[]{(i & (-11)) | (i52 & 10)}, null, new int[]{(i | i) & (~(i & i))}};
                            int i288 = (-1890331336) + (((~(i | (-589722190))) | (-137991256)) * (-964)) + (((~((-589722190) | i52)) | 587620872) * (-964));
                            int i289 = -(-((i288 ^ 16) + ((i288 & 16) << 1)));
                            int i290 = ((i3 | i289) << 1) - (i289 ^ i3);
                            int i291 = i290 << 13;
                            int i292 = (i291 & (~i290)) | ((~i291) & i290);
                            int i293 = i292 ^ (i292 >>> 17);
                            int i294 = i293 << 5;
                            int i295 = f + 49;
                            g = i295 % 128;
                            if (i295 % 2 == 0) {
                                return objArr19;
                            }
                            throw null;
                        }
                    } else {
                        i142 = -1;
                        i144 = i82;
                    }
                    Object[] objArr20 = {new int[]{i}, new int[]{i}, null, new int[1]};
                    int i296 = (int) Runtime.getRuntime().totalMemory();
                    int i297 = ~i296;
                    int i298 = 1739870340 + (((~((-821247555) | i297)) | 93534109) * (-865)) + ((~(i296 | 821247554)) * 865) + (((~(93534109 | i297)) | (~(i297 | 821247554))) * 865);
                    int i299 = (i298 * (-1343)) + (((~i) | i298) * 672);
                    int i300 = ~((i142 ^ i52) | i52);
                    int i301 = ~((i298 ^ i) | (i298 & i));
                    int i302 = (i299 - (~(-(-(((i300 & i301) | (i300 ^ i301)) * (-672)))))) - 1;
                    int i303 = ~((~i298) | i52);
                    int i304 = ~(~i298);
                    int i305 = ((i303 & i304) | (i303 ^ i304)) * 672;
                    int i306 = (i302 & i305) + (i302 | i305);
                    int i307 = ((i306 * (-1529)) - (~(i3 * (-764)))) - 1;
                    int i308 = ~i306;
                    int i309 = ~i3;
                    int i310 = (i308 ^ i309) | (i308 & i309);
                    int i311 = ~((i310 & i144) | (i310 ^ i144));
                    int i312 = ~i306;
                    int i313 = i312 | i3;
                    int i314 = i311 | (~((i313 & i) | (i313 ^ i)));
                    int i315 = ~i3;
                    int i316 = (i315 ^ i306) | (i315 & i306);
                    int i317 = ~((i316 & i) | (i316 ^ i));
                    int i318 = ((i314 & i317) | (i314 ^ i317)) * 765;
                    int i319 = (((i307 | i318) << 1) - (i307 ^ i318)) + (((~(i315 | i312)) | (~((i308 ^ i144) | (i308 & i144)))) * 1530);
                    int i320 = ~((i & i308) | (i308 ^ i));
                    int i321 = (i309 ^ i144) | (i309 & i144);
                    int i322 = ~((i321 & i306) | (i321 ^ i306));
                    int i323 = -(-(((i320 & i322) | (i320 ^ i322)) * 765));
                    int i324 = (i319 ^ i323) + ((i323 & i319) << 1);
                    int i325 = i324 << 13;
                    int i326 = (i325 | i324) & (~(i324 & i325));
                    int i327 = i326 >>> 17;
                    int i328 = ((~i326) & i327) | ((~i327) & i326);
                    int i329 = i328 << 5;
                    ((int[]) objArr20[3])[0] = (i328 | i329) & (~(i328 & i329));
                    return objArr20;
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

        /* JADX WARN: Code duplicated, block: B:61:0x0267  */
        private static void h(int i, short s, int i2, byte b2, int i3, Object[] objArr) throws Throwable {
            boolean z;
            int i4;
            char c2;
            long j;
            int i5;
            int i10;
            int length;
            byte[] bArr;
            int i11;
            l lVar = new l();
            StringBuilder sb = new StringBuilder();
            try {
                int i12 = 1;
                Object[] objArr2 = {Integer.valueOf(i3), Integer.valueOf(e)};
                int i13 = 0;
                Object objE = e.e(1036609180);
                Class cls = Integer.TYPE;
                if (objE == null) {
                    byte b3 = (byte) 0;
                    byte b4 = (byte) (b3 - 1);
                    objE = e.a((KeyEvent.getMaxKeyCode() >> 16) + 1142, KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 19, (char) ((-1) - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))), -1683136635, false, $$e(b3, b4, (byte) (b4 + 3)), new Class[]{cls, cls});
                }
                int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                if (iIntValue == -1) {
                    $10 = ($11 + 37) % 128;
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    byte[] bArr2 = c;
                    if (bArr2 != null) {
                        int length2 = bArr2.length;
                        byte[] bArr3 = new byte[length2];
                        int i14 = 0;
                        c2 = 3;
                        while (i14 < length2) {
                            Object[] objArr3 = {Integer.valueOf(bArr2[i14])};
                            Object objE2 = e.e(-1408393621);
                            if (objE2 == null) {
                                byte b5 = (byte) i13;
                                objE2 = e.a(1348 - View.resolveSizeAndState(i13, i13, i13), 19 - (ViewConfiguration.getFadingEdgeLength() >> 16), (char) (40622 - AndroidCharacter.getMirror('0')), 174696306, false, $$e(b5, (byte) (b5 - 1), (byte) (-$$c[3])), new Class[]{cls});
                            }
                            bArr3[i14] = ((Byte) ((Method) objE2).invoke(null, objArr3)).byteValue();
                            i14++;
                            i12 = i12;
                            i13 = i13;
                        }
                        bArr2 = bArr3;
                    } else {
                        c2 = 3;
                    }
                    i4 = i12;
                    int i15 = i13;
                    j = -4629929882874451924L;
                    if (bArr2 != null) {
                        $11 = ($10 + 107) % 128;
                        byte[] bArr4 = c;
                        Object[] objArr4 = new Object[2];
                        objArr4[i4] = Integer.valueOf(d);
                        objArr4[i15] = Integer.valueOf(i);
                        Object objE3 = e.e(1036609180);
                        if (objE3 == null) {
                            byte b10 = (byte) i15;
                            byte b11 = (byte) (b10 - 1);
                            objE3 = e.a(1142 - (ViewConfiguration.getPressedStateDuration() >> 16), (-16777197) - Color.rgb(i15, i15, i15), (char) Drawable.resolveOpacity(i15, i15), -1683136635, false, $$e(b10, b11, (byte) (b11 + 3)), new Class[]{cls, cls});
                        }
                        iIntValue = (byte) (((byte) (((long) bArr4[((Integer) ((Method) objE3).invoke(null, objArr4)).intValue()]) ^ (-4629929882874451924L))) + ((int) (((long) e) ^ (-4629929882874451924L))));
                    } else {
                        iIntValue = (short) (((short) (((long) a[i + ((int) (((long) d) ^ (-4629929882874451924L)))]) ^ (-4629929882874451924L))) + ((int) (((long) e) ^ (-4629929882874451924L))));
                    }
                } else {
                    i4 = 1;
                    c2 = 3;
                    j = -4629929882874451924L;
                }
                if (iIntValue > 0) {
                    int i16 = ((i + iIntValue) - 2) + ((int) (((long) d) ^ j));
                    if (z) {
                        $10 = ($11 + 51) % 128;
                        i5 = i4;
                    } else {
                        i5 = 0;
                    }
                    lVar.c = i16 + i5;
                    int i17 = b;
                    Object[] objArr5 = new Object[4];
                    objArr5[c2] = sb;
                    objArr5[2] = Integer.valueOf(i17);
                    objArr5[i4] = Integer.valueOf(i2);
                    objArr5[0] = lVar;
                    Object objE4 = e.e(-1850415226);
                    if (objE4 == null) {
                        byte b12 = (byte) 0;
                        byte b13 = (byte) (b12 - 1);
                        objE4 = e.a(2158 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 20, (char) (9700 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING)), 936435359, false, $$e(b12, b13, (byte) (b13 + 1)), new Class[]{Object.class, cls, cls, Object.class});
                    }
                    ((StringBuilder) ((Method) objE4).invoke(null, objArr5)).append(lVar.b);
                    lVar.a = lVar.b;
                    byte[] bArr5 = c;
                    if (bArr5 != null) {
                        int i18 = $10 + 73;
                        $11 = i18 % 128;
                        if (i18 % 2 == 0) {
                            length = bArr5.length;
                            bArr = new byte[length];
                            i11 = i4;
                        } else {
                            length = bArr5.length;
                            bArr = new byte[length];
                            i11 = 0;
                        }
                        while (i11 < length) {
                            bArr[i11] = (byte) (((long) bArr5[i11]) ^ j);
                            i11++;
                        }
                        bArr5 = bArr;
                    }
                    if (bArr5 != null) {
                        int i19 = $10 + 33;
                        $11 = i19 % 128;
                        if (i19 % 2 == 0) {
                            i10 = 0;
                        } else {
                            i10 = i4;
                        }
                    } else {
                        i10 = 0;
                    }
                    int i20 = i4;
                    while (true) {
                        lVar.e = i20;
                        if (lVar.e >= iIntValue) {
                            break;
                        }
                        int i21 = ($10 + 11) % 128;
                        $11 = i21;
                        if (i10 != 0) {
                            $10 = (i21 + 31) % 128;
                            byte[] bArr6 = c;
                            int i22 = lVar.c;
                            lVar.c = i22 - 1;
                            lVar.b = (char) (lVar.a + (((byte) (((byte) (((long) bArr6[i22]) ^ j)) + s)) ^ b2));
                        } else {
                            short[] sArr = a;
                            int i23 = lVar.c;
                            lVar.c = i23 - 1;
                            lVar.b = (char) (lVar.a + (((short) (((short) (((long) sArr[i23]) ^ j)) + s)) ^ b2));
                        }
                        sb.append(lVar.b);
                        lVar.a = lVar.b;
                        i20 = lVar.e + 1;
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

        /* JADX WARN: Code duplicated, block: B:10:0x0026  */
        /* JADX WARN: Code duplicated, block: B:8:0x001e  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x0030). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static void i(byte r6, byte r7, int r8, java.lang.Object[] r9) {
            /*
                int r6 = r6 * 2
                int r6 = 4 - r6
                int r7 = r7 * 4
                int r0 = 1 - r7
                int r8 = r8 + 98
                byte[] r1 = com.assaabloy.mobilekeys.api.EndpointSetupConfiguration.AnonymousClass2.$$a
                byte[] r0 = new byte[r0]
                r2 = 0
                int r7 = 0 - r7
                if (r1 != 0) goto L18
                r8 = r6
                r3 = r1
                r4 = r2
                r1 = r7
                goto L30
            L18:
                r3 = r2
            L19:
                byte r4 = (byte) r8
                r0[r3] = r4
                if (r3 != r7) goto L26
                java.lang.String r6 = new java.lang.String
                r6.<init>(r0, r2)
                r9[r2] = r6
                return
            L26:
                int r3 = r3 + 1
                r4 = r1[r6]
                r5 = r8
                r8 = r6
                r6 = r4
                r4 = r3
                r3 = r1
                r1 = r5
            L30:
                int r6 = r6 + r1
                int r8 = r8 + 1
                r1 = r8
                r8 = r6
                r6 = r1
                r1 = r3
                r3 = r4
                goto L19
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.EndpointSetupConfiguration.AnonymousClass2.i(byte, byte, int, java.lang.Object[]):void");
        }

        static void init$0() {
            $$a = new byte[]{110, 110, 92, -83};
            $$b = 237;
        }

        static void init$1() {
            $$c = new byte[]{120, 33, -85, -3};
            $$d = 21;
        }
    }

    public static class Builder {
        private ApplicationProperty[] applicationProperties;
        private Region region = EndpointSetupConfiguration.DEFAULT_REGION;
        private SetupAkeKey setupAkeKey;

        public EndpointSetupConfiguration build() {
            return new EndpointSetupConfiguration(this.applicationProperties, this.setupAkeKey, this.region, null);
        }

        public Builder setApplicationProperties(ApplicationProperty... applicationPropertyArr) {
            this.applicationProperties = applicationPropertyArr;
            return this;
        }

        public Builder setRegion(Region region) {
            this.region = region;
            return this;
        }

        @Experimental
        public Builder setSetupAkeKey(SetupAkeKey setupAkeKey) {
            this.setupAkeKey = setupAkeKey;
            return this;
        }
    }

    /* synthetic */ EndpointSetupConfiguration(ApplicationProperty[] applicationPropertyArr, SetupAkeKey setupAkeKey, Region region, AnonymousClass2 anonymousClass2) {
        this(applicationPropertyArr, setupAkeKey, region);
    }

    public final ApplicationProperty[] applicationProperties() {
        return this.applicationProperties;
    }

    public final Region region() {
        return this.region;
    }

    @Experimental
    public final SetupAkeKey setupAkeKey() {
        return this.setupAkeKey;
    }

    private EndpointSetupConfiguration(ApplicationProperty[] applicationPropertyArr, SetupAkeKey setupAkeKey, Region region) {
        this.applicationProperties = applicationPropertyArr == null ? new ApplicationProperty[0] : applicationPropertyArr;
        this.setupAkeKey = setupAkeKey;
        this.region = region;
    }
}
