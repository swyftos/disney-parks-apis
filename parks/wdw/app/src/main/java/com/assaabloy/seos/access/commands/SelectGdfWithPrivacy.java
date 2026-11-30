package com.assaabloy.seos.access.commands;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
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
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.auth.PrivacyKeyset;
import com.assaabloy.seos.access.domain.SelectionResult;
import com.assaabloy.seos.access.internal.util.HexUtils;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.n;
import com.e.b.o;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.Random;

/* JADX INFO: loaded from: classes13.dex */
public class SelectGdfWithPrivacy implements Command<SelectionResult> {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static long a;
    private static char[] b;
    private static int[] c;
    private static int d;
    private static int e;
    private final PrivacyKeyset privacyKeyset;

    /* JADX WARN: Code duplicated, block: B:10:0x0021  */
    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0021 -> B:11:0x0025). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0021
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(int r5, byte r6, int r7) {
        /*
            int r6 = r6 * 4
            int r0 = r6 + 1
            int r7 = r7 + 4
            byte[] r1 = com.assaabloy.seos.access.commands.SelectGdfWithPrivacy.$$a
            int r5 = r5 + 66
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L13
            r4 = r5
            r5 = r6
            r3 = r2
            goto L25
        L13:
            r3 = r2
        L14:
            byte r4 = (byte) r5
            r0[r3] = r4
            int r7 = r7 + 1
            if (r3 != r6) goto L21
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            return r5
        L21:
            r4 = r1[r7]
            int r3 = r3 + 1
        L25:
            int r5 = r5 + r4
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.commands.SelectGdfWithPrivacy.$$c(int, byte, int):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        d = 0;
        e = 1;
        b = new char[]{54152, 37596, 20778, 6046, 55014, 38167, 23467, 6686, 55673, 40896, 24102, 7326, 50146, 33352, 16638, 1810, 50791, 34009, 19236, 2497, 51446, 36636, 19960, 3163, 62244, 45565, 28785, 14039, 62902, 46193, 31410, 14602, 63596, 48830, 32021, 15471, 58079, 41269, 33074, 49248, 1010, 17709, 33891, 51150, 2361, 18567, 35808, 52546, 3303, 20000, 37216, 53440, 4662, 21895, 38061, 54897, 6626, 23357, 39539, 56798, 7977, 24215, 41456, 58194, 8955, 25655, 42792, 59111, 10240, 49077, 65172, 15645, 31672, 47782, 63842, 14321, 30254, 46432, 62405, 12850, 28812, 45035, 60993, 11496, 27428, 43592, 59524, 10009, 26005, 42238, 58191, 8627, 24598, 40826, 56721, 7188, 23190, 39408, 55360, 5811, 62626, 46578, 30233, 12460, 61904, 45681, 31901, 15732, 65112, 47355, 31003, 15266, 58578, 42366, 26501, 8316, 57712, 41955, 27651, 11962, 61386, 43120, 27293, 51837, 35616, 18640, 3671, 52999, 36002, 16971, 994, 49285, 34344, 18402, 1390, 55811, 39852, 62626, 46578, 30233, 12460, 61904, 45681, 31901, 15732, 65112, 47355, 31003, 15266, 58578, 42366, 26501, 8316, 57667, 41953, 27715, 11934, 61390, 43115, 27266, 11051, 54348, 38625, 22312, 4519, 53961, 37729, 23942, 7719, 57169, 21070, 4883, 53475, 38500, 22324, 5265, 55928, 39889, 22710, 7707, 57302, 40274, 16955, 917, 39259, 55307, 7136, 23893, 39977, 57224, 4452, 20621, 37793, 54530, 5346, 22107, 35115, 51335, 2684, 19845, 36026, 52760, 442, 17252, 33343, 50582, 1918, 18130, 47526, 64264, 15086, 31834, 62647, 46579, 30271, 12455, 61899, 45693, 31928, 15656, 65097, 47349, 30988, 62618, 46535, 30253, 12421, 61939, 45639, 31923, 15617, 65094, 47311, 31033, 15260, 58592, 42312, 26534, 8207, 57708, 41926, 27702, 31116, 14545, 64289, 48549, 31970, 16210, 61883, 45079, 29552, 13768, 62469, 46795, 27055, 10248, 60041, 44296, 27762, 11978, 57638, 41871, 25335, 9537, 59309};
        a = 771999190952031644L;
        c = new int[]{-566702032, 1866149780, -1586728570, -982375490, -826557926, -2028943531, -1044626900, 734980946, -719889321, -13201690, -172125392, 1293325022, -1497184578, 1117654728, 1749245143, -1370944382, -1824376225, 1349403142};
    }

    SelectGdfWithPrivacy(PrivacyKeyset privacyKeyset) {
        this.privacyKeyset = privacyKeyset;
    }

    public static Object[] b(Context context, int i, int i2) {
        char c2;
        int i3;
        Class<String> cls = String.class;
        if (context == null) {
            Object[] objArr = {new int[]{i}, new int[]{i}, null, new int[1]};
            int elapsedCpuTime = (int) Process.getElapsedCpuTime();
            int i4 = ~(243206592 | elapsedCpuTime);
            int i5 = (-48163680) + ((276886564 | i4) * (-814)) + ((i4 | (~((~elapsedCpuTime) | (-484506853))) | 35586304) * 407) + (((~(elapsedCpuTime | 484506852)) | (~((-243206593) | elapsedCpuTime)) | 35586304) * 407);
            int i10 = ((i2 | i5) << 1) - (i2 ^ i5);
            int i11 = i10 << 13;
            int i12 = (i10 | i11) & (~(i10 & i11));
            int i13 = i12 >>> 17;
            int i14 = (i12 | i13) & (~(i12 & i13));
            int i15 = i14 << 5;
            ((int[]) objArr[3])[0] = ((~i14) & i15) | ((~i15) & i14);
            return objArr;
        }
        try {
            c2 = 3;
            try {
                i3 = -1;
                try {
                    Object[] objArr2 = new Object[1];
                    f((-(-(ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)))) - 1, 38 - (~(-(SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)))), (char) (TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 10017), objArr2);
                    Object[] objArr3 = (Object[]) Array.newInstance(Class.forName((String) objArr2[0]), 2);
                    int iResolveSize = View.resolveSize(0, 0);
                    int i16 = (iResolveSize ^ 38) + ((iResolveSize & 38) << 1);
                    int i17 = -TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING);
                    int iActiveCount = Thread.activeCount();
                    int i18 = ~i17;
                    int i19 = ~iActiveCount;
                    int i20 = ~((i18 ^ i19) | (i19 & i18));
                    int i21 = ~i17;
                    int i22 = ~(i21 | 31);
                    int i23 = (i20 ^ i22) | (i20 & i22);
                    int i24 = ~iActiveCount;
                    int i25 = ~((i24 ^ 31) | (i24 & 31));
                    int i26 = (((i17 * 398) - 12276) - (~(-(-(((i23 ^ i25) | (i23 & i25)) * (-397)))))) - 1;
                    int i27 = (~((i21 ^ 31) | (i21 & 31))) * (-397);
                    int i28 = (i26 ^ i27) + ((i27 & i26) << 1);
                    int i29 = ~(i21 | 31);
                    int i30 = (i29 & iActiveCount) | (iActiveCount ^ i29);
                    int i31 = ~((i17 & (-32)) | ((-32) ^ i17));
                    int i32 = (i28 - (~(-(-(((i30 & i31) | (i30 ^ i31)) * 397))))) - 1;
                    int iAlpha = Color.alpha(0);
                    Object[] objArr4 = new Object[1];
                    f(i16, i32, (char) (((iAlpha | 30130) << 1) - (iAlpha ^ 30130)), objArr4);
                    try {
                        Object[] objArr5 = {(String) objArr4[0]};
                        int iGreen = Color.green(0);
                        int i33 = -TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0);
                        int iActiveCount2 = Thread.activeCount();
                        int i34 = (i33 * (-559)) + 21318;
                        int i35 = ~iActiveCount2;
                        int i36 = (~(i35 | i33)) * (-560);
                        int i37 = (((i34 & i36) + (i34 | i36)) - (~((~(iActiveCount2 | ((-39) | i33))) * (-560)))) - 1;
                        int i38 = ~((~i33) | 38);
                        int i39 = ~((i35 ^ 38) | (i35 & 38));
                        Object[] objArr6 = new Object[1];
                        f(iGreen, i37 + (((i38 & i39) | (i38 ^ i39)) * 560), (char) (10016 - (~(-(ViewConfiguration.getKeyRepeatDelay() >> 16)))), objArr6);
                        objArr3[0] = Class.forName((String) objArr6[0]).getDeclaredConstructor(cls).newInstance(objArr5);
                        int i40 = -ExpandableListView.getPackedPositionChild(0L);
                        int priority = Thread.currentThread().getPriority();
                        int i41 = i40 * (-716);
                        int i42 = ((i41 | 97580) << 1) - (i41 ^ 97580);
                        int i43 = ~i40;
                        int i44 = ((i43 & 68) | (i43 ^ 68)) * (-1434);
                        int i45 = (i42 & i44) + (i44 | i42);
                        int i46 = ~priority;
                        int i47 = ~((i46 ^ 68) | (i46 & 68));
                        int i48 = ~(i40 | 68);
                        int i49 = (i47 ^ i48) | (i47 & i48);
                        int i50 = ~i40;
                        int i51 = (i50 ^ (-69)) | (i50 & (-69));
                        int i52 = ~((i51 ^ priority) | (i51 & priority));
                        int i53 = (i45 - (~(((i49 ^ i52) | (i52 & i49)) * 717))) - 1;
                        int i54 = ~(i46 | (i50 ^ (-69)) | (i50 & (-69)));
                        int i55 = ~((i40 & 68) | (i40 ^ 68));
                        int i56 = (i55 & i54) | (i54 ^ i55);
                        int i57 = ~((priority & 68) | (priority ^ 68));
                        int i58 = i53 + (((i56 & i57) | (i56 ^ i57)) * 717);
                        int iArgb = Color.argb(0, 0, 0, 0);
                        int i59 = (iArgb & 31) + (iArgb | 31);
                        int i60 = -TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0');
                        int i61 = (i60 * (-563)) + 10877380;
                        int i62 = ~i60;
                        int i63 = ~i;
                        int i64 = ~(((-19253) ^ i63) | ((-19253) & i63));
                        int i65 = -(-(((i62 ^ i64) | (i64 & i62) | (~((i & 19252) | (i ^ 19252)))) * (-564)));
                        int i66 = ((i61 | i65) << 1) - (i65 ^ i61);
                        int i67 = (i62 ^ 19252) | (i62 & 19252);
                        int i68 = -(-((~((i67 & i) | (i67 ^ i))) * 1128));
                        int i69 = (i66 ^ i68) + ((i68 & i66) << 1);
                        int i70 = ~i60;
                        int i71 = ~((i70 & i63) | (i70 ^ i63));
                        int i72 = ~((i60 ^ 19252) | (i60 & 19252));
                        int i73 = -(-(((i71 & i72) | (i71 ^ i72)) * 564));
                        Object[] objArr7 = new Object[1];
                        f(i58, i59, (char) (((i69 | i73) << 1) - (i73 ^ i69)), objArr7);
                        try {
                            Object[] objArr8 = {(String) objArr7[0]};
                            int tapTimeout = ViewConfiguration.getTapTimeout() >> 16;
                            int i74 = -(SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1));
                            Object[] objArr9 = new Object[1];
                            f(tapTimeout, (i74 ^ 39) + ((i74 & 39) << 1), (char) (10018 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1))), objArr9);
                            objArr3[1] = Class.forName((String) objArr9[0]).getDeclaredConstructor(cls).newInstance(objArr8);
                            try {
                                int i75 = -(-(ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)));
                                int i76 = (i75 & 99) + (i75 | 99);
                                int packedPositionGroup = ExpandableListView.getPackedPositionGroup(0L);
                                int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
                                int i77 = (packedPositionGroup * 677) - 15525;
                                int i78 = (packedPositionGroup ^ iMaxMemory) | (packedPositionGroup & iMaxMemory);
                                int i79 = ((i78 & (-24)) | (i78 ^ (-24))) * (-676);
                                int i80 = ((i77 | i79) << 1) - (i77 ^ i79);
                                int i81 = ~(((-24) ^ packedPositionGroup) | ((-24) & packedPositionGroup));
                                int i82 = ~iMaxMemory;
                                int i83 = (i81 | (~((i82 ^ packedPositionGroup) | (i82 & packedPositionGroup)))) * 676;
                                int i84 = (i80 ^ i83) + ((i83 & i80) << 1);
                                int i85 = ~packedPositionGroup;
                                int i86 = ~((i85 & (-24)) | (i85 ^ (-24)));
                                int i87 = ~(i82 | (-24));
                                int i88 = (i86 & i87) | (i86 ^ i87);
                                int i89 = (packedPositionGroup & 23) | (packedPositionGroup ^ 23);
                                int i90 = ~((i89 & iMaxMemory) | (i89 ^ iMaxMemory));
                                int i91 = ((i90 & i88) | (i88 ^ i90)) * 676;
                                Object[] objArr10 = new Object[1];
                                f(i76, (i84 ^ i91) + ((i91 & i84) << 1), (char) (ViewConfiguration.getWindowTouchSlop() >> 8), objArr10);
                                Class<?> cls2 = Class.forName((String) objArr10[0]);
                                int i92 = -(-ImageFormat.getBitsPerPixel(0));
                                int i93 = ((i92 | 18) << 1) - (i92 ^ 18);
                                Object[] objArr11 = new Object[1];
                                g(new int[]{2056646799, 2002386579, -2019543291, 1574119845, 916850918, -154040573, 472334055, 500755340, -1424582421, -626175551}, i93, objArr11);
                                Object objInvoke = cls2.getMethod((String) objArr11[0], null).invoke(context, null);
                                try {
                                    int packedPositionGroup2 = ExpandableListView.getPackedPositionGroup(0L) + 100;
                                    int minimumFlingVelocity = ViewConfiguration.getMinimumFlingVelocity() >> 16;
                                    int iMaxMemory2 = (int) Runtime.getRuntime().maxMemory();
                                    int i94 = (minimumFlingVelocity * (-947)) + 21827;
                                    int i95 = ~minimumFlingVelocity;
                                    int i96 = ~(((-24) ^ iMaxMemory2) | ((-24) & iMaxMemory2));
                                    int i97 = ((i95 ^ i96) | (i95 & i96)) * (-948);
                                    int i98 = ((i94 | i97) << 1) - (i94 ^ i97);
                                    int i99 = ~minimumFlingVelocity;
                                    int i100 = (i99 & (-24)) | (i99 ^ (-24));
                                    int i101 = ~iMaxMemory2;
                                    int i102 = -(-((~((i101 & i100) | (i100 ^ i101))) * (-948)));
                                    int i103 = (i98 ^ i102) + ((i102 & i98) << 1);
                                    int i104 = -(-(((minimumFlingVelocity & (-24)) | (minimumFlingVelocity ^ (-24))) * 948));
                                    Object[] objArr12 = new Object[1];
                                    f(packedPositionGroup2, ((i103 | i104) << 1) - (i104 ^ i103), (char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), objArr12);
                                    Class<?> cls3 = Class.forName((String) objArr12[0]);
                                    int i105 = -(ViewConfiguration.getPressedStateDuration() >> 16);
                                    int i106 = (i105 & 123) + (i105 | 123);
                                    int i107 = -TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING);
                                    int i108 = i107 * (-518);
                                    int i109 = (i108 & (-7252)) + (i108 | (-7252));
                                    int i110 = ~i107;
                                    int i111 = ~((i110 ^ i63) | (i110 & i63));
                                    int i112 = -(-(((i111 & 14) | (i111 ^ 14)) * 519));
                                    int i113 = (i109 & i112) + (i109 | i112);
                                    int i114 = ~i;
                                    int i115 = (i110 & i114) | (i110 ^ i114);
                                    int i116 = ~((i115 & 14) | (i115 ^ 14));
                                    int i117 = ~(i107 | 14 | i);
                                    int i118 = -(-(((i116 ^ i117) | (i116 & i117)) * (-519)));
                                    int i119 = (i113 ^ i118) + ((i118 & i113) << 1);
                                    int i120 = (i107 | (~((i ^ 14) | (i & 14)))) * 519;
                                    Object[] objArr13 = new Object[1];
                                    f(i106, (i119 ^ i120) + ((i120 & i119) << 1), (char) ((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 16089), objArr13);
                                    try {
                                        Object[] objArr14 = {cls3.getMethod((String) objArr13[0], null).invoke(context, null), 64};
                                        int iArgb2 = Color.argb(0, 0, 0, 0);
                                        int iNextInt = new Random().nextInt(190390376);
                                        int i121 = iArgb2 * 70;
                                        int i122 = (i121 ^ (-9316)) + ((i121 & (-9316)) << 1);
                                        int i123 = ~iArgb2;
                                        int i124 = (i123 ^ (-138)) | (i123 & (-138));
                                        int i125 = ~((i124 & iNextInt) | (i124 ^ iNextInt));
                                        int i126 = iArgb2 | 137;
                                        int i127 = ~((i126 ^ iNextInt) | (i126 & iNextInt));
                                        int i128 = i122 + (((i125 ^ i127) | (i125 & i127)) * 69);
                                        int i129 = ~((~iArgb2) | 137);
                                        int i130 = ~((i123 & iNextInt) | (i123 ^ iNextInt));
                                        int i131 = -(-(((~((iNextInt & 137) | (iNextInt ^ 137))) | (i130 & i129) | (i129 ^ i130)) * (-69)));
                                        int i132 = ((i128 | i131) << 1) - (i131 ^ i128);
                                        int i133 = -(-((~((iArgb2 & (-138)) | ((-138) ^ iArgb2))) * 69));
                                        Object[] objArr15 = new Object[1];
                                        f((i132 ^ i133) + ((i133 & i132) << 1), 32 - (~(-(-View.resolveSize(0, 0)))), (char) ((-2) - ((-TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0')) ^ (-1))), objArr15);
                                        Class<?> cls4 = Class.forName((String) objArr15[0]);
                                        int iCombineMeasuredStates = View.combineMeasuredStates(0, 0);
                                        int i134 = iCombineMeasuredStates * 398;
                                        int i135 = (i134 & (-67320)) + (i134 | (-67320));
                                        int i136 = ~iCombineMeasuredStates;
                                        int i137 = (~((i136 & 170) | (i136 ^ 170))) | (~((i136 ^ i114) | (i136 & i114)));
                                        int i138 = ~((i63 ^ 170) | (i63 & 170));
                                        int i139 = ((i137 & i138) | (i137 ^ i138)) * (-397);
                                        int i140 = (i135 & i139) + (i139 | i135) + ((~(i136 | 170)) * (-397));
                                        int i141 = ~iCombineMeasuredStates;
                                        int i142 = i140 + (((~((i141 & 170) | (i141 ^ 170))) | i | (~(iCombineMeasuredStates | (-171)))) * 397);
                                        int i143 = (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1));
                                        int i144 = (i143 ^ 13) + ((i143 & 13) << 1);
                                        int i145 = -Gravity.getAbsoluteGravity(0, 0);
                                        Object[] objArr16 = new Object[1];
                                        f(i142, i144, (char) ((i145 ^ 42730) + ((i145 & 42730) << 1)), objArr16);
                                        Object objInvoke2 = cls4.getMethod((String) objArr16[0], cls, Integer.TYPE).invoke(objInvoke, objArr14);
                                        int i146 = -TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0');
                                        int i147 = ((i146 | 29) << 1) - (i146 ^ 29);
                                        Object[] objArr17 = new Object[1];
                                        g(new int[]{-1807476702, 575382256, -102901553, -1590519125, -800356809, 1872193832, 649796979, 626315874, 1559160514, -978344770, -2019543291, 1574119845, 1815969808, -1619191059, 1315355615, -1204449190}, i147, objArr17);
                                        Class<?> cls5 = Class.forName((String) objArr17[0]);
                                        int i148 = 6;
                                        Object[] objArr18 = new Object[1];
                                        g(new int[]{1408694958, -1062923077, -1611533780, 1095109800, -606450741, -237706553}, 9 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), objArr18);
                                        Object[] objArr19 = (Object[]) cls5.getField((String) objArr18[0]).get(objInvoke2);
                                        int length = objArr19.length;
                                        int i149 = 0;
                                        while (i149 < length) {
                                            Object obj = objArr19[i149];
                                            int i150 = -(Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1));
                                            Object[] objArr20 = new Object[1];
                                            g(new int[]{1528136043, -390539291, -2086355367, -1964908986}, (i150 & 6) + (i150 | i148), objArr20);
                                            try {
                                                Object[] objArr21 = {(String) objArr20[0]};
                                                int size = View.MeasureSpec.getSize(0);
                                                Object[] objArr22 = new Object[1];
                                                g(new int[]{-3279519, -1954453493, 1879274468, 631771357, -776080469, 980462109, -1750301281, -668407304, -150769553, -604562656, -368067218, 183672265, 1327065933, -495820479, -530015497, 2050642269, 1329054626, 1188827799, 1634655925, -413094312}, (size & 37) + (size | 37), objArr22);
                                                Class<?> cls6 = Class.forName((String) objArr22[0]);
                                                int i151 = -Color.green(0);
                                                int i152 = i114;
                                                int iMaxMemory3 = (int) Runtime.getRuntime().maxMemory();
                                                int i153 = i151 * (-419);
                                                Object[] objArr23 = objArr19;
                                                int i154 = (i153 & 4631) + (i153 | 4631);
                                                int i155 = (~((iMaxMemory3 ^ 11) | (iMaxMemory3 & 11))) * 420;
                                                int i156 = (i154 ^ i155) + ((i154 & i155) << 1);
                                                int i157 = ~i151;
                                                int i158 = -(-(((i157 ^ 11) | (i157 & 11)) * (-420)));
                                                int i159 = (i156 & i158) + (i156 | i158);
                                                int i160 = ~((i157 & (-12)) | (i157 ^ (-12)));
                                                int i161 = ~iMaxMemory3;
                                                int i162 = (i160 | (~((i161 & 11) | (i161 ^ 11)))) * 420;
                                                int i163 = (i159 ^ i162) + ((i162 & i159) << 1);
                                                Object[] objArr24 = new Object[1];
                                                g(new int[]{-707975132, -1110842035, -733934894, 1810585745, -1605467989, -2076892643}, i163, objArr24);
                                                Object objInvoke3 = cls6.getMethod((String) objArr24[0], cls).invoke(null, objArr21);
                                                try {
                                                    int deadChar = 184 - KeyEvent.getDeadChar(0, 0);
                                                    int i164 = -(ViewConfiguration.getScrollBarSize() >> 8);
                                                    int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
                                                    int i165 = (i164 * 989) - 27636;
                                                    int i166 = ~startElapsedRealtime;
                                                    int i167 = ((-29) ^ i166) | ((-29) & i166);
                                                    Class<String> cls7 = cls;
                                                    int i168 = ~((i167 ^ i164) | (i167 & i164));
                                                    int i169 = (i164 ^ 28) | (i164 & 28);
                                                    int i170 = ~((i169 ^ startElapsedRealtime) | (i169 & startElapsedRealtime));
                                                    int i171 = -(-(((i168 ^ i170) | (i168 & i170)) * 988));
                                                    int i172 = (i165 ^ i171) + ((i171 & i165) << 1);
                                                    int i173 = -(-(((i164 ^ (-29)) | (i164 & (-29))) * (-988)));
                                                    int i174 = (i172 & i173) + (i172 | i173);
                                                    int i175 = ~i164;
                                                    int i176 = ~((i175 ^ (-29)) | (i175 & (-29)));
                                                    int i177 = ~(((-29) ^ startElapsedRealtime) | ((-29) & startElapsedRealtime));
                                                    int i178 = (i164 & i166) | (i166 ^ i164);
                                                    int i179 = ((i176 ^ i177) | (i176 & i177) | (~((i178 & 28) | (i178 ^ 28)))) * 988;
                                                    int i180 = (i174 ^ i179) + ((i179 & i174) << 1);
                                                    int i181 = -TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                                                    Object[] objArr25 = new Object[1];
                                                    f(deadChar, i180, (char) ((i181 ^ 28153) + ((i181 & 28153) << 1)), objArr25);
                                                    Class<?> cls8 = Class.forName((String) objArr25[0]);
                                                    int tapTimeout2 = ViewConfiguration.getTapTimeout() >> 16;
                                                    int i182 = tapTimeout2 * (-445);
                                                    int i183 = (i182 ^ (-94340)) + ((i182 & (-94340)) << 1);
                                                    int i184 = ~tapTimeout2;
                                                    int i185 = ~((i184 ^ (-213)) | (i184 & (-213)));
                                                    int i186 = ~(((-213) ^ i63) | ((-213) & i63));
                                                    int i187 = -(-(((i185 ^ i186) | (i185 & i186)) * 446));
                                                    int i188 = (i183 ^ i187) + ((i187 & i183) << 1);
                                                    int i189 = ~tapTimeout2;
                                                    int i190 = ~((i189 & 212) | (i189 ^ 212));
                                                    int i191 = ~(((-213) & tapTimeout2) | ((-213) ^ tapTimeout2) | i);
                                                    int i192 = (((i188 - (~(-(-(((i191 & i190) | (i190 ^ i191)) * 446))))) - 1) - (~((~((i184 ^ (-213)) | (i184 & (-213)))) * 446))) - 1;
                                                    int i193 = -(-(Process.myTid() >> 22));
                                                    Object[] objArr26 = new Object[1];
                                                    f(i192, (i193 & 11) + (i193 | 11), (char) (0 - (~((byte) KeyEvent.getModifierMetaStateMask()))), objArr26);
                                                    try {
                                                        Object[] objArr27 = {new ByteArrayInputStream((byte[]) cls8.getMethod((String) objArr26[0], null).invoke(obj, null))};
                                                        int i194 = -(ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
                                                        int startUptimeMillis = (int) Process.getStartUptimeMillis();
                                                        int i195 = ~i194;
                                                        int i196 = (((i194 * (-209)) - 7733) - (~((~(i195 | (-38))) * 210))) - 1;
                                                        int i197 = ~startUptimeMillis;
                                                        int i198 = ~(((-38) ^ i197) | (i197 & (-38)));
                                                        int i199 = ~i194;
                                                        int i200 = ~((i199 ^ startUptimeMillis) | (i199 & startUptimeMillis));
                                                        int i201 = -(-(((i198 ^ i200) | (i198 & i200)) * 210));
                                                        int i202 = (i196 & i201) + (i196 | i201);
                                                        int i203 = ~startUptimeMillis;
                                                        int i204 = (i203 & i195) | (i195 ^ i203);
                                                        int i205 = ~((i204 & 37) | (i204 ^ 37));
                                                        int i206 = (i194 & (-38)) | ((-38) ^ i194);
                                                        int i207 = ~((i206 & startUptimeMillis) | (i206 ^ startUptimeMillis));
                                                        int i208 = ((i207 & i205) | (i205 ^ i207)) * 210;
                                                        int i209 = ((i202 | i208) << 1) - (i208 ^ i202);
                                                        Object[] objArr28 = new Object[1];
                                                        g(new int[]{-3279519, -1954453493, 1879274468, 631771357, -776080469, 980462109, -1750301281, -668407304, -150769553, -604562656, -368067218, 183672265, 1327065933, -495820479, -530015497, 2050642269, 1329054626, 1188827799, 1634655925, -413094312}, i209, objArr28);
                                                        Class<?> cls9 = Class.forName((String) objArr28[0]);
                                                        int edgeSlop = ViewConfiguration.getEdgeSlop() >> 16;
                                                        int i210 = (edgeSlop ^ 223) + ((edgeSlop & 223) << 1);
                                                        int iIndexOf = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
                                                        int i211 = ~iIndexOf;
                                                        int i212 = ~((i211 & (-21)) | (i211 ^ (-21)));
                                                        int i213 = ~((-21) | i63);
                                                        int i214 = (i212 ^ i213) | (i213 & i212);
                                                        int i215 = (iIndexOf ^ 20) | (iIndexOf & 20);
                                                        int i216 = ~((i215 ^ i) | (i215 & i));
                                                        int i217 = (((iIndexOf * 253) + 5060) - (~(((i214 ^ i216) | (i214 & i216)) * (-252)))) - 1;
                                                        int i218 = i215 * (-252);
                                                        int i219 = ((i217 | i218) << 1) - (i217 ^ i218);
                                                        int i220 = ((-21) ^ i152) | ((-21) & i152);
                                                        int i221 = ~((i220 & iIndexOf) | (i220 ^ iIndexOf));
                                                        int i222 = (i219 - (~(((i221 & i216) | (i221 ^ i216)) * 252))) - 1;
                                                        int i223 = -(SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1));
                                                        Object[] objArr29 = new Object[1];
                                                        f(i210, i222, (char) (((i223 | 63) << 1) - (i223 ^ 63)), objArr29);
                                                        Object objInvoke4 = cls9.getMethod((String) objArr29[0], InputStream.class).invoke(objInvoke3, objArr27);
                                                        int i224 = 0;
                                                        while (i224 < 2) {
                                                            Object obj2 = objArr3[i224];
                                                            try {
                                                                Object[] objArr30 = new Object[1];
                                                                g(new int[]{-3279519, -1954453493, 1879274468, 631771357, -776080469, 980462109, -1750301281, -668407304, -1781798412, -1424872718, -1468185665, -619526147, -368067218, 183672265, 1327065933, -495820479, -799837734, 1982278187}, 33 - (~(-(KeyEvent.getMaxKeyCode() >> 16))), objArr30);
                                                                Class<?> cls10 = Class.forName((String) objArr30[0]);
                                                                int i225 = (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
                                                                int iMyPid = Process.myPid();
                                                                int i226 = (i225 * 673) - 323663;
                                                                int i227 = ~((i225 ^ iMyPid) | (i225 & iMyPid));
                                                                int i228 = -(-(((i227 & 241) | (i227 ^ 241)) * 672));
                                                                int i229 = ((i226 | i228) << 1) - (i226 ^ i228);
                                                                int i230 = ~i225;
                                                                int i231 = ~iMyPid;
                                                                int i232 = i224;
                                                                int i233 = -(-(((~((iMyPid ^ 241) | (iMyPid & 241))) | (~(i230 | i231))) * (-672)));
                                                                int i234 = ((((i229 | i233) << 1) - (i233 ^ i229)) - (~(-(-(((~(((-242) & i231) | ((-242) ^ i231))) | (~((i225 & (-242)) | ((-242) ^ i225)))) * 672))))) - 1;
                                                                int scrollDefaultDelay = ViewConfiguration.getScrollDefaultDelay() >> 16;
                                                                int i235 = scrollDefaultDelay * 784;
                                                                int i236 = (i235 ^ (-17986)) + ((i235 & (-17986)) << 1);
                                                                int i237 = ((i236 | 18792) << 1) - (i236 ^ 18792);
                                                                int i238 = ~scrollDefaultDelay;
                                                                int i239 = (i238 ^ i152) | (i238 & i152);
                                                                int i240 = -(-((~((i239 & 23) | (i239 ^ 23))) * (-783)));
                                                                int i241 = ((i237 | i240) << 1) - (i237 ^ i240);
                                                                int i242 = -(-((i238 | (~((i63 ^ 23) | (i63 & 23)))) * 783));
                                                                int i243 = (i241 & i242) + (i242 | i241);
                                                                int i244 = (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
                                                                int i245 = (int) Runtime.getRuntime().totalMemory();
                                                                int i246 = i244 * (-501);
                                                                int i247 = (i246 ^ 18176408) + ((i246 & 18176408) << 1);
                                                                int i248 = ~((-36137) | i245);
                                                                int i249 = ~((i244 ^ 36136) | (i244 & 36136));
                                                                int i250 = i247 + (((i248 ^ i249) | (i249 & i248)) * (-502));
                                                                int i251 = ~i245;
                                                                int i252 = ((-36137) & i251) | ((-36137) ^ i251);
                                                                int i253 = -(-((~((i252 & i244) | (i252 ^ i244))) * (-502)));
                                                                int i254 = ~((~i244) | i245);
                                                                char c3 = (char) ((((i250 & i253) + (i250 | i253)) - (~(((i254 & (-36137)) | ((-36137) ^ i254)) * 502))) - 1);
                                                                Object[] objArr31 = new Object[1];
                                                                f(i234, i243, c3, objArr31);
                                                                if (obj2.equals(cls10.getMethod((String) objArr31[0], null).invoke(objInvoke4, null))) {
                                                                    Object[] objArr32 = {new int[]{i}, new int[]{(i & (-2)) | (i63 & 1)}, null, new int[1]};
                                                                    int priority2 = Thread.currentThread().getPriority();
                                                                    int i255 = ~priority2;
                                                                    int i256 = 1181526244 + (((~(i255 | 924357644)) | (~(196644199 | i255)) | (-1069063536)) * 464) + (((-872419337) | priority2) * (-464)) + (((~(priority2 | 924357644)) | (-1069063536)) * 464) + 16;
                                                                    int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
                                                                    int i257 = i256 * (-344);
                                                                    int i258 = -(-(i2 * (-344)));
                                                                    int i259 = (i257 & i258) + (i257 | i258);
                                                                    int i260 = ~i256;
                                                                    int i261 = ~i2;
                                                                    int i262 = ~((i260 ^ i261) | (i260 & i261));
                                                                    int i263 = ~((i260 ^ iFreeMemory) | (i260 & iFreeMemory));
                                                                    int i264 = i259 + (((i262 & i263) | (i262 ^ i263)) * 345) + (((~(i260 | (~iFreeMemory))) | (~((i261 & i256) | (i261 ^ i256)))) * 345);
                                                                    int i265 = ~i256;
                                                                    int i266 = ~i2;
                                                                    int i267 = (i265 & i266) | (i265 ^ i266);
                                                                    int i268 = (~((iFreeMemory & i267) | (i267 ^ iFreeMemory))) * 345;
                                                                    int i269 = (i264 & i268) + (i268 | i264);
                                                                    int i270 = i269 << 13;
                                                                    int i271 = (i270 & (~i269)) | ((~i270) & i269);
                                                                    int i272 = i271 ^ (i271 >>> 17);
                                                                    ((int[]) objArr32[3])[0] = i272 ^ (i272 << 5);
                                                                    return objArr32;
                                                                }
                                                                i224 = (i232 ^ 1) + ((i232 & 1) << 1);
                                                            } catch (Throwable th2) {
                                                                Throwable cause = th2.getCause();
                                                                if (cause != null) {
                                                                    throw cause;
                                                                }
                                                                throw th2;
                                                            }
                                                        }
                                                        int i273 = ((i149 | (-56)) << 1) - (i149 ^ (-56));
                                                        i149 = (i273 & 57) + (i273 | 57);
                                                        objArr19 = objArr23;
                                                        i114 = i152;
                                                        cls = cls7;
                                                        i148 = 6;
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
                i3 = -1;
            }
        } catch (Throwable unused3) {
            c2 = 3;
        }
        Object[] objArr33 = new Object[4];
        objArr33[0] = new int[]{i};
        objArr33[1] = new int[]{i};
        objArr33[c2] = new int[1];
        objArr33[2] = null;
        int i274 = (~((-188916319) | i)) | 8262;
        int i275 = 559098084 + (i274 * 992) + ((i274 | (~((~i) | 727705182))) * (-496)) + ((i | 538797126) * 496);
        int startElapsedRealtime2 = (int) Process.getStartElapsedRealtime();
        int i276 = -(-(i275 * 868));
        int i277 = ~i275;
        int i278 = ~startElapsedRealtime2;
        int i279 = (~((i277 & i278) | (i277 ^ i278))) * (-867);
        int i280 = ((i276 | i279) << 1) - (i276 ^ i279);
        int i281 = ~i275;
        int i282 = ~((i3 ^ i281) | i281);
        int i283 = ~((i281 ^ startElapsedRealtime2) | (i281 & startElapsedRealtime2));
        int i284 = i280 + (((i282 & i283) | (i282 ^ i283)) * (-1734));
        int i285 = (i3 ^ i281) | i281;
        int i286 = ~((i285 & i278) | (i285 ^ i278));
        int i287 = ~((i3 ^ startElapsedRealtime2) | startElapsedRealtime2);
        int i288 = (i286 & i287) | (i286 ^ i287);
        int i289 = ~((startElapsedRealtime2 & i281) | (i281 ^ startElapsedRealtime2));
        int i290 = ((i289 & i288) | (i288 ^ i289)) * 867;
        int i291 = ((i284 | i290) << 1) - (i290 ^ i284);
        int i292 = ((i2 | i291) << 1) - (i2 ^ i291);
        int i293 = i292 ^ (i292 << 13);
        int i294 = i293 >>> 17;
        int i295 = ((~i293) & i294) | ((~i294) & i293);
        int i296 = i295 << 5;
        ((int[]) objArr33[c2])[0] = (i295 | i296) & (~(i295 & i296));
        return objArr33;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0180  */
    /* JADX WARN: Code duplicated, block: B:38:0x0181  */
    private static void f(int i, int i2, char c2, Object[] objArr) throws Throwable {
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
            try {
                Object[] objArr2 = {Integer.valueOf(b[i + i5])};
                Object objE = e.e(-862709795);
                Class cls = Integer.TYPE;
                if (objE == null) {
                    i3 = -171558535;
                    c3 = 1;
                    byte b2 = (byte) i4;
                    objE = e.a(1218 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), View.resolveSizeAndState(i4, i4, i4) + 19, (char) Color.argb(i4, i4, i4, i4), 1794125508, false, $$c((byte) 44, b2, (byte) (b2 - 1)), new Class[]{cls});
                } else {
                    i3 = -171558535;
                    c3 = 1;
                }
                Long l = (Long) ((Method) objE).invoke(null, objArr2);
                l.longValue();
                long j = i5;
                long j2 = a;
                Object[] objArr3 = new Object[4];
                objArr3[3] = Integer.valueOf(c2);
                objArr3[2] = Long.valueOf(j2);
                objArr3[c3] = Long.valueOf(j);
                objArr3[i4] = l;
                Object objE2 = e.e(1318219869);
                if (objE2 == null) {
                    int capsMode = TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, i4, i4) + 2099;
                    int iAxisFromString = 18 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING);
                    char threadPriority = (char) (((Process.getThreadPriority(i4) + 20) >> 6) + 60986);
                    byte b3 = (byte) i4;
                    String str$$c = $$c((byte) 45, b3, (byte) (b3 - 1));
                    Class cls2 = Long.TYPE;
                    objE2 = e.a(capsMode, iAxisFromString, threadPriority, -386512572, false, str$$c, new Class[]{cls2, cls2, cls2, cls});
                }
                jArr[i5] = ((Long) ((Method) objE2).invoke(null, objArr3)).longValue();
                Object[] objArr4 = new Object[2];
                objArr4[c3] = oVar;
                objArr4[i4] = oVar;
                Object objE3 = e.e(i3);
                if (objE3 == null) {
                    int i10 = i4;
                    objE3 = e.a(2385 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING), (SystemClock.elapsedRealtimeNanos() > 0 ? 1 : (SystemClock.elapsedRealtimeNanos() == 0 ? 0 : -1)) + 16, (char) (TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, i10, i10) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
                i4 = 0;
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
            $10 = ($11 + 121) % 128;
            cArr[i11] = (char) jArr[i11];
            Object[] objArr5 = {oVar, oVar};
            Object objE4 = e.e(-171558535);
            if (objE4 == null) {
                objE4 = e.a((KeyEvent.getMaxKeyCode() >> 16) + 2386, ImageFormat.getBitsPerPixel(0) + 18, (char) ((ViewConfiguration.getEdgeSlop() >> 16) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
            }
            ((Method) objE4).invoke(null, objArr5);
            $11 = ($10 + 35) % 128;
        }
    }

    private static void g(int[] iArr, int i, Object[] objArr) throws Throwable {
        int i2;
        int length;
        int[] iArr2;
        int i3;
        n nVar = new n();
        char[] cArr = new char[4];
        int i4 = 2;
        char[] cArr2 = new char[iArr.length * 2];
        int[] iArr3 = c;
        int i5 = 451735595;
        Class cls = Integer.TYPE;
        int i10 = 0;
        if (iArr3 != null) {
            $10 = ($11 + 15) % 128;
            int length2 = iArr3.length;
            int[] iArr4 = new int[length2];
            int i11 = 0;
            while (i11 < length2) {
                try {
                    Object[] objArr2 = {Integer.valueOf(iArr3[i11])};
                    Object objE = e.e(i5);
                    if (objE == null) {
                        int scrollBarSize = (ViewConfiguration.getScrollBarSize() >> 8) + 2217;
                        int bitsPerPixel = ImageFormat.getBitsPerPixel(i10) + 21;
                        char size = (char) View.MeasureSpec.getSize(i10);
                        byte b2 = (byte) i4;
                        byte b3 = (byte) (b2 - 2);
                        objE = e.a(scrollBarSize, bitsPerPixel, size, -1131886286, false, $$c(b2, b3, (byte) (b3 - 1)), new Class[]{cls});
                    }
                    iArr4[i11] = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                    i11++;
                    i5 = i5;
                    i10 = i10;
                    i4 = i4;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            iArr3 = iArr4;
        }
        int i12 = i4;
        int i13 = i5;
        int i14 = i10;
        int length3 = iArr3.length;
        int[] iArr5 = new int[length3];
        int[] iArr6 = c;
        if (iArr6 != null) {
            int i15 = $10 + 105;
            $11 = i15 % 128;
            if (i15 % 2 == 0) {
                length = iArr6.length;
                iArr2 = new int[length];
                i3 = 1;
            } else {
                length = iArr6.length;
                iArr2 = new int[length];
                i3 = i14;
            }
            while (i3 < length) {
                Object[] objArr3 = {Integer.valueOf(iArr6[i3])};
                Object objE2 = e.e(i13);
                if (objE2 == null) {
                    byte b4 = (byte) i12;
                    byte b5 = (byte) (b4 - 2);
                    objE2 = e.a(2217 - ExpandableListView.getPackedPositionGroup(0L), (ExpandableListView.getPackedPositionForGroup(i14) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(i14) == 0L ? 0 : -1)) + 20, (char) ((-1) - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING)), -1131886286, false, $$c(b4, b5, (byte) (b5 - 1)), new Class[]{cls});
                }
                iArr2[i3] = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                i3++;
                cArr = cArr;
                iArr6 = iArr6;
                i12 = 2;
            }
            iArr6 = iArr2;
        }
        char[] cArr3 = cArr;
        int i16 = 1;
        System.arraycopy(iArr6, i14, iArr5, i14, length3);
        nVar.d = i14;
        while (true) {
            int i17 = nVar.d;
            if (i17 >= iArr.length) {
                objArr[0] = new String(cArr2, 0, i);
                return;
            }
            $10 = ($11 + 23) % 128;
            int i18 = iArr[i17];
            char c2 = (char) (i18 >> 16);
            cArr3[0] = c2;
            char c3 = (char) i18;
            cArr3[i16] = c3;
            int i19 = 16;
            char c4 = (char) (iArr[i17 + 1] >> 16);
            cArr3[2] = c4;
            char c5 = (char) iArr[i17 + 1];
            cArr3[3] = c5;
            nVar.e = (c2 << 16) + c3;
            nVar.b = (c4 << 16) + c5;
            n.a(iArr5);
            int i20 = 0;
            while (i20 < i19) {
                int i21 = $10 + 39;
                $11 = i21 % 128;
                if (i21 % 2 == 0) {
                    int i22 = nVar.e ^ iArr5[i20];
                    nVar.e = i22;
                    int iD = n.d(i22);
                    Object[] objArr4 = new Object[4];
                    objArr4[3] = nVar;
                    objArr4[2] = nVar;
                    objArr4[i16] = Integer.valueOf(iD);
                    objArr4[0] = nVar;
                    Object objE3 = e.e(92779548);
                    if (objE3 == null) {
                        byte b10 = (byte) 0;
                        byte b11 = b10;
                        objE3 = e.a((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 1198, 17 - ExpandableListView.getPackedPositionChild(0L), (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 1), -1545368315, false, $$c(b10, b11, (byte) (b11 - 1)), new Class[]{Object.class, cls, Object.class, Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                    nVar.e = nVar.b;
                    nVar.b = iIntValue;
                    i20 += 72;
                } else {
                    int i23 = nVar.e ^ iArr5[i20];
                    nVar.e = i23;
                    int iD2 = n.d(i23);
                    Object[] objArr5 = new Object[4];
                    objArr5[3] = nVar;
                    objArr5[2] = nVar;
                    objArr5[i16] = Integer.valueOf(iD2);
                    objArr5[0] = nVar;
                    Object objE4 = e.e(92779548);
                    if (objE4 == null) {
                        byte b12 = (byte) 0;
                        byte b13 = b12;
                        objE4 = e.a(1199 - View.MeasureSpec.makeMeasureSpec(0, 0), 18 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), (char) (Process.myTid() >> 22), -1545368315, false, $$c(b12, b13, (byte) (b13 - 1)), new Class[]{Object.class, cls, Object.class, Object.class});
                    }
                    int iIntValue2 = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                    nVar.e = nVar.b;
                    nVar.b = iIntValue2;
                    i20++;
                    i19 = i19;
                }
            }
            int i24 = nVar.e;
            int i25 = nVar.b;
            nVar.e = i25;
            nVar.b = i24;
            int i26 = i24 ^ iArr5[i19];
            nVar.b = i26;
            int i27 = iArr5[17] ^ i25;
            nVar.e = i27;
            cArr3[0] = (char) (i27 >>> 16);
            cArr3[i16] = (char) i27;
            cArr3[2] = (char) (i26 >>> 16);
            cArr3[3] = (char) i26;
            n.a(iArr5);
            int i28 = nVar.d;
            cArr2[i28 * 2] = cArr3[0];
            cArr2[(i28 * 2) + 1] = cArr3[i16];
            cArr2[(i28 * 2) + 2] = cArr3[2];
            cArr2[(i28 * 2) + 3] = cArr3[3];
            Object[] objArr6 = new Object[2];
            objArr6[i16] = nVar;
            objArr6[0] = nVar;
            Object objE5 = e.e(1813404730);
            if (objE5 == null) {
                i2 = i16;
                byte b14 = (byte) i2;
                byte b15 = (byte) (b14 - 1);
                objE5 = e.a((KeyEvent.getMaxKeyCode() >> 16) + 1199, ExpandableListView.getPackedPositionGroup(0L) + 18, (char) View.combineMeasuredStates(0, 0), -898472669, false, $$c(b14, b15, (byte) (b15 - 1)), new Class[]{Object.class, Object.class});
            } else {
                i2 = i16;
            }
            ((Method) objE5).invoke(null, objArr6);
            i16 = i2;
        }
    }

    static void init$0() {
        $$a = new byte[]{19, -18, 51, 48};
        $$b = 132;
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public ApduCommand createCommand(SelectionResult selectionResult) {
        int i = e + 107;
        d = i % 128;
        int i2 = i % 2;
        ApduCommand apduCommandSelectGlobalAdfWithResponseCommand = SeosApduFactory.selectGlobalAdfWithResponseCommand(this.privacyKeyset.keyReference());
        if (i2 != 0) {
            int i3 = 22 / 0;
        }
        return apduCommandSelectGlobalAdfWithResponseCommand;
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public /* bridge */ /* synthetic */ SelectionResult parseResponse(byte[] bArr) {
        int i = d + 47;
        e = i % 128;
        int i2 = i % 2;
        SelectionResult response = parseResponse(bArr);
        if (i2 == 0) {
            int i3 = 58 / 0;
        }
        return response;
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public boolean supportsSecureMessaging() {
        e = (d + 115) % 128;
        return false;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Select GDF with Privacy {privacyKeyset=");
        sb.append(HexUtils.toHex(this.privacyKeyset.keyReference()));
        sb.append('}');
        String string = sb.toString();
        e = (d + 53) % 128;
        return string;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.assaabloy.seos.access.commands.Command
    public SelectionResult parseResponse(byte[] bArr) {
        int i = d + 123;
        e = i % 128;
        int i2 = i % 2;
        PrivacyKeyset privacyKeyset = this.privacyKeyset;
        if (i2 != 0) {
            return PrivacyUtils.parseSelectResponse(privacyKeyset, bArr);
        }
        PrivacyUtils.parseSelectResponse(privacyKeyset, bArr);
        throw null;
    }
}
