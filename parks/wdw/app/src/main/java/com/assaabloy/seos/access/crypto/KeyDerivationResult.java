package com.assaabloy.seos.access.crypto;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.seos.access.internal.util.DataValidator;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.o;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Random;
import java.util.Set;

/* JADX INFO: loaded from: classes13.dex */
public class KeyDerivationResult {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10;
    private static int $11;
    private static long b;
    private static int c;
    private static char[] d;
    private static int e;
    private final SymmetricKey encryptionKey;
    private final SymmetricKey kekEncryptionKey;
    private final SymmetricKey kekMacKey;
    private final SymmetricKey macKey;

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0026). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0022
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$e(byte r5, int r6, int r7) {
        /*
            byte[] r0 = com.assaabloy.seos.access.crypto.KeyDerivationResult.$$c
            int r5 = r5 * 3
            int r1 = 1 - r5
            int r6 = r6 + 110
            int r7 = r7 * 3
            int r7 = 4 - r7
            byte[] r1 = new byte[r1]
            r2 = 0
            int r5 = 0 - r5
            if (r0 != 0) goto L16
            r4 = r5
            r3 = r2
            goto L26
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r6
            r1[r3] = r4
            if (r3 != r5) goto L22
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L22:
            r4 = r0[r7]
            int r3 = r3 + 1
        L26:
            int r4 = -r4
            int r7 = r7 + 1
            int r6 = r6 + r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.crypto.KeyDerivationResult.$$e(byte, int, int):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        c = 0;
        e = 1;
        d = new char[]{17570, 21310, 27521, 520, 6880, 12661, 51669, 57832, 63544, 36999, 44819, 18406, 24130, 30426, 3773, 9584, 15792, 54383, 60667, 64350, 37850, 43956, 16917, 44889, 47304, 32876, 59846, 61698, 55953, 8736, 2642, 5061, 31604, 17652, 44038, 46517, 40231, 58749, 52941, 54888, 16274, 39851, 35895, 46216, 56577, 50665, 61052, 5852, 16097, 10033, 20366, 28698, 39151, 33099, 43475, 53684, 64121, 57994, 2916, 13234, 9314, 19654, 29877, 40196, 34198, 44641, 55024, 65360, 59170, 4017, 12291, 22713, 16745, 27084, 37462, 62629, 58172, 56196, 45597, 43772, 62700, 58165, 56209, 45593, 43680, 33141, 31199, 20911, 18479, 8391, 7953, 63486, 61004, 50896, 48868, 38202, 36246, 25698, 23776, 19277, 9176, 7085, 61955, 60058, 49518, 47542, 36959, 34849, 62641, 58175, 56267, 45598, 43754, 33150, 31172, 20897, 18492, 8329, 7967, 63486, 60994, 56718};
        b = 3182894454589219664L;
    }

    public KeyDerivationResult(SymmetricKey symmetricKey, SymmetricKey symmetricKey2) {
        this(symmetricKey, symmetricKey2, null, null);
    }

    /* JADX WARN: Code duplicated, block: B:108:0x05ca A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x05d0 A[Catch: Exception -> 0x0832, TRY_LEAVE, TryCatch #4 {Exception -> 0x0832, blocks: (B:48:0x05ca, B:50:0x05d0, B:58:0x0696, B:63:0x0745, B:65:0x074b, B:66:0x074c, B:67:0x074d, B:74:0x07f5, B:75:0x082a, B:77:0x0830, B:78:0x0831, B:51:0x0633, B:53:0x0640, B:56:0x0686, B:68:0x07a5, B:70:0x07b2, B:73:0x07ee), top: B:108:0x05ca, inners: #0, #3 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0640 A[Catch: all -> 0x0681, TryCatch #0 {all -> 0x0681, blocks: (B:51:0x0633, B:53:0x0640, B:56:0x0686), top: B:100:0x0633, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0720  */
    /* JADX WARN: Code duplicated, block: B:62:0x0739  */
    /* JADX WARN: Code duplicated, block: B:67:0x074d A[Catch: Exception -> 0x0832, TRY_LEAVE, TryCatch #4 {Exception -> 0x0832, blocks: (B:48:0x05ca, B:50:0x05d0, B:58:0x0696, B:63:0x0745, B:65:0x074b, B:66:0x074c, B:67:0x074d, B:74:0x07f5, B:75:0x082a, B:77:0x0830, B:78:0x0831, B:51:0x0633, B:53:0x0640, B:56:0x0686, B:68:0x07a5, B:70:0x07b2, B:73:0x07ee), top: B:108:0x05ca, inners: #0, #3 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x07b2 A[Catch: all -> 0x07ec, TryCatch #3 {all -> 0x07ec, blocks: (B:68:0x07a5, B:70:0x07b2, B:73:0x07ee), top: B:106:0x07a5, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0835  */
    /* JADX WARN: Code duplicated, block: B:83:0x0945  */
    /* JADX WARN: Code duplicated, block: B:85:0x0948  */
    public static Object[] a(Context context, int i, int i2, int i3) throws Throwable {
        Object[] objArr;
        boolean zEquals;
        int i4;
        Object objE;
        Object objE2;
        int i5;
        int i10;
        int i11 = e;
        int i12 = ((i11 | 69) << 1) - (i11 ^ 69);
        c = i12 % 128;
        if (i12 % 2 != 0) {
            throw null;
        }
        if (context == null) {
            Object[] objArr2 = {new int[]{i}, new int[]{i}, null, new int[]{((~i) & i) | ((~i) & i)}};
            int i13 = ~i;
            int i14 = (-388433318) + (((~((-97712864) | i13)) | (-630000582)) * (-983)) + (((~((-630000582) | i13)) | 537723136) * 983);
            int i15 = i14 * 217;
            int i16 = i3 * (-215);
            int i17 = (((i15 | i16) << 1) - (i15 ^ i16)) + ((~((i14 ^ i) | (i14 & i))) * 216);
            int i18 = ~i3;
            int i19 = (i18 & i14) | (i14 ^ i18);
            int i20 = -(-(((i13 & i19) | (i19 ^ i13)) * (-216)));
            int i21 = ~i;
            int i22 = ~((i21 & i14) | (i21 ^ i14));
            int i23 = (((i17 | i20) << 1) - (i20 ^ i17)) + (((i22 & i3) | (i3 ^ i22)) * 216);
            int i24 = i23 << 13;
            int i25 = (i24 | i23) & (~(i23 & i24));
            int i26 = i25 >>> 17;
            int i27 = ((~i25) & i26) | ((~i26) & i25);
            int i28 = i27 << 5;
            return objArr2;
        }
        try {
            int i29 = (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
            int i30 = -AndroidCharacter.getMirror('0');
            int iNextInt = new Random().nextInt(343965912);
            int i31 = i30 * 193;
            int i32 = (i31 ^ 13703) + ((i31 & 13703) << 1);
            int i33 = ~iNextInt;
            int i34 = ~i30;
            int i35 = ((~((i34 ^ 71) | (i34 & 71))) | i33) * (-192);
            int i36 = ((i32 | i35) << 1) - (i35 ^ i32);
            int i37 = ~i30;
            int i38 = i36 + (((~((i37 & (-72)) | (i37 ^ (-72)))) | (~(((-72) ^ i33) | ((-72) & i33)))) * (-384));
            int i39 = (i34 & (-72)) | (i34 ^ (-72));
            int i40 = ~((i39 & iNextInt) | (i39 ^ iNextInt));
            int i41 = ((-72) ^ i33) | (i33 & (-72));
            int i42 = ~((i41 & i30) | (i41 ^ i30));
            int i43 = (i40 & i42) | (i40 ^ i42);
            int i44 = i30 | 71;
            int i45 = ~((i44 & iNextInt) | (i44 ^ iNextInt));
            int i46 = ((i43 & i45) | (i43 ^ i45)) * 192;
            Object[] objArr3 = new Object[1];
            f(i29, (i38 ^ i46) + ((i38 & i46) << 1), (char) (45056 - (~(-(AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))))), objArr3);
            Class<?> cls = Class.forName((String) objArr3[0]);
            int iAlpha = Color.alpha(0) + 23;
            int i47 = -(Process.myTid() >> 22);
            int startUptimeMillis = (int) Process.getStartUptimeMillis();
            int i48 = i47 * 491;
            int i49 = (i48 ^ (-8802)) + ((i48 & (-8802)) << 1);
            int i50 = ~i47;
            int i51 = (i50 ^ (-19)) | (i50 & (-19));
            int i52 = ~startUptimeMillis;
            int i53 = i49 + (((i51 ^ i52) | (i52 & i51)) * (-490));
            int i54 = ~(i47 | (-19));
            int i55 = ~(((-19) & startUptimeMillis) | ((-19) ^ startUptimeMillis));
            int i56 = -(-(((i54 & i55) | (i54 ^ i55)) * 490));
            int i57 = (i53 & i56) + (i56 | i53) + (i50 * 490);
            int absoluteGravity = Gravity.getAbsoluteGravity(0, 0);
            int i58 = absoluteGravity * (-209);
            int i59 = (i58 & (-4921741)) + (i58 | (-4921741));
            int i60 = ~absoluteGravity;
            int i61 = (~(i60 | (-23550))) * 210;
            int i62 = (i59 ^ i61) + ((i61 & i59) << 1);
            int i63 = ~i;
            int i64 = ~(((-23550) ^ i63) | ((-23550) & i63));
            int i65 = ~(i60 | i);
            int i66 = ((i64 ^ i65) | (i65 & i64)) * 210;
            int i67 = (i62 ^ i66) + ((i66 & i62) << 1);
            int i68 = ~i;
            int i69 = (i60 & i68) | (i60 ^ i68);
            int i70 = ~((i69 & 23549) | (i69 ^ 23549));
            int i71 = (-23550) | absoluteGravity;
            int i72 = ~((i71 & i) | (i71 ^ i));
            int i73 = ((i72 & i70) | (i70 ^ i72)) * 210;
            Object[] objArr4 = new Object[1];
            f(iAlpha, i57, (char) ((i67 & i73) + (i73 | i67)), objArr4);
            Object objInvoke = cls.getMethod((String) objArr4[0], null).invoke(context, null);
            char mirror = AndroidCharacter.getMirror('0');
            int i74 = mirror * 934;
            int i75 = (i74 ^ 6524) + ((i74 & 6524) << 1);
            int i76 = ~mirror;
            int i77 = ~((i76 & i68) | (i76 ^ i68));
            int i78 = -(-(((i77 & 6) | (6 ^ i77)) * (-933)));
            int i79 = (i75 ^ i78) + ((i78 & i75) << 1);
            int i80 = ~(6 | i68);
            int i81 = ~(6 | mirror);
            int i82 = -(-(((i80 & i81) | (i80 ^ i81)) * 933));
            int i83 = (i79 & i82) + (i82 | i79);
            int i84 = -(-((~((mirror & 65529) | (mirror ^ 65529))) * 933));
            int i85 = ((i83 | i84) << 1) - (i84 ^ i83);
            int iRed = Color.red(0) + 34;
            int i86 = -(Process.myTid() >> 22);
            int elapsedCpuTime = (int) Process.getElapsedCpuTime();
            int i87 = i86 * (-1965);
            int i88 = (i87 ^ 27970200) + ((i87 & 27970200) << 1);
            int i89 = ((i86 ^ (-28426)) | (i86 & (-28426))) * 983;
            int i90 = (i88 & i89) + (i89 | i88);
            int i91 = ~i86;
            int i92 = ~elapsedCpuTime;
            int i93 = ~(((-28426) ^ i92) | ((-28426) & i92));
            int i94 = (i90 - (~(-(-(((i91 ^ i93) | (i93 & i91)) * (-983)))))) - 1;
            int i95 = ~((~i86) | i92);
            int i96 = ~((i91 ^ 28425) | (i91 & 28425));
            int i97 = ((i95 & i96) | (i95 ^ i96)) * 983;
            Object[] objArr5 = new Object[1];
            f(i85, iRed, (char) (((i94 | i97) << 1) - (i97 ^ i94)), objArr5);
            Class<?> cls2 = Class.forName((String) objArr5[0]);
            int i98 = -Color.blue(0);
            int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
            int i99 = i98 * (-830);
            int i100 = (i99 & 62400) + (i99 | 62400);
            int i101 = ~iElapsedRealtime;
            int i102 = ~(((-76) & i101) | ((-76) ^ i101));
            int i103 = ~((i98 ^ 75) | (i98 & 75) | iElapsedRealtime);
            int i104 = -(-(((i102 ^ i103) | (i102 & i103)) * (-831)));
            int i105 = (i100 & i104) + (i104 | i100);
            int i106 = ((-76) & i98) | ((-76) ^ i98);
            int i107 = -(-((~((i106 & iElapsedRealtime) | (i106 ^ iElapsedRealtime))) * (-1662)));
            int i108 = ((i105 | i107) << 1) - (i107 ^ i105);
            int i109 = ~i98;
            int i110 = ~((i101 & i109) | (i109 ^ i101));
            int i111 = ~((i98 & iElapsedRealtime) | (i98 ^ iElapsedRealtime));
            int i112 = (i108 - (~((((i111 & i110) | (i110 ^ i111)) | (~(iElapsedRealtime | 75))) * 831))) - 1;
            int iGreen = Color.green(0);
            int i113 = (iGreen * 284) - 1410;
            int i114 = ~iGreen;
            int i115 = ((~((i114 ^ 5) | (i114 & 5))) | (~((i114 ^ i) | (i114 & i)))) * (-283);
            int i116 = (i113 ^ i115) + ((i113 & i115) << 1) + ((~((iGreen & (-6)) | ((-6) ^ iGreen))) * 283);
            int i117 = i114 | (-6);
            Object[] objArr6 = new Object[1];
            f(i112, i116 + ((~((i117 & i) | (i117 ^ i))) * 283), (char) Drawable.resolveOpacity(0, 0), objArr6);
            if ((cls2.getField((String) objArr6[0]).getInt(objInvoke) & 2) != 0) {
                e = (c + 91) % 128;
                objArr = new Object[]{new int[]{i}, new int[]{i ^ 1}, null, new int[1]};
                int iMyUid = Process.myUid();
                int i118 = (-1225321568) + (((~((-746556184) | iMyUid)) | 744491781) * 345) + (((~((-746556184) | (~iMyUid))) | (-763334520)) * 345) + ((~(iMyUid | (-744491782))) * 345);
                int i119 = (i118 ^ 16) + ((i118 & 16) << 1) + i3;
                int i120 = i119 << 13;
                int i121 = (i119 | i120) & (~(i119 & i120));
                int i122 = i121 ^ (i121 >>> 17);
                ((int[]) objArr[3])[0] = i122 ^ (i122 << 5);
                c = (e + 105) % 128;
            } else {
                objArr = new Object[]{new int[]{i}, new int[]{i}, null, new int[1]};
                int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
                int i123 = (-1225321568) + (((~((-230649152) | iFreeMemory)) | 228591909) * 345) + (((~((-230649152) | (~iFreeMemory))) | 268472384) * 345) + ((~(iFreeMemory | (-228591910))) * 345);
                int i124 = (i3 ^ i123) + ((i3 & i123) << 1);
                int i125 = i124 << 13;
                int i126 = ((~i124) & i125) | ((~i125) & i124);
                int i127 = i126 >>> 17;
                int i128 = ((~i126) & i127) | ((~i127) & i126);
                int i129 = i128 << 5;
                ((int[]) objArr[3])[0] = ((~i128) & i129) | ((~i129) & i128);
            }
            if (((int[]) objArr[1])[0] != i) {
                c = (e + 39) % 128;
                return objArr;
            }
            try {
                Object objE3 = e.e(1423865670);
                if (objE3 == null) {
                    int minimumFlingVelocity = 1796 - (ViewConfiguration.getMinimumFlingVelocity() >> 16);
                    int iBlue = Color.blue(0) + 20;
                    char keyRepeatDelay = (char) (ViewConfiguration.getKeyRepeatDelay() >> 16);
                    byte b2 = (byte) 0;
                    byte b3 = (byte) (b2 + 1);
                    Object[] objArr7 = new Object[1];
                    g(b2, b3, (byte) (b3 - 1), objArr7);
                    objE3 = e.a(minimumFlingVelocity, iBlue, keyRepeatDelay, -222671265, false, (String) objArr7[0], new Class[0]);
                }
                Set set = (Set) ((Method) objE3).invoke(null, null);
                Object objE4 = e.e(-1759989526);
                if (objE4 == null) {
                    int mirror2 = 1844 - AndroidCharacter.getMirror('0');
                    int size = View.MeasureSpec.getSize(0) + 20;
                    char bitsPerPixel = (char) (ImageFormat.getBitsPerPixel(0) + 1);
                    byte b4 = (byte) 0;
                    byte b5 = b4;
                    Object[] objArr8 = new Object[1];
                    g(b4, b5, b5, objArr8);
                    objE4 = e.a(mirror2, size, bitsPerPixel, 830245363, false, (String) objArr8[0], null);
                }
                long j = 0;
                if (!set.contains(((Field) objE4).get(null))) {
                    int i130 = c;
                    int i131 = (i130 & 67) + (i130 | 67);
                    e = i131 % 128;
                    if (i131 % 2 == 0) {
                        Object objE5 = e.e(-1758142484);
                        if (objE5 == null) {
                            int pressedStateDuration = 1796 - (ViewConfiguration.getPressedStateDuration() >> 16);
                            int offsetBefore = 20 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
                            char c2 = (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                            byte b10 = (byte) 0;
                            byte b11 = (byte) (b10 + 2);
                            Object[] objArr9 = new Object[1];
                            g(b10, b11, (byte) (b11 - 2), objArr9);
                            objE5 = e.a(pressedStateDuration, offsetBefore, c2, 827385589, false, (String) objArr9[0], null);
                        }
                        set.contains(((Field) objE5).get(null));
                        throw null;
                    }
                    Object objE6 = e.e(-1758142484);
                    if (objE6 == null) {
                        int i132 = 1797 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1));
                        int iIndexOf = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 20;
                        char scrollDefaultDelay = (char) (ViewConfiguration.getScrollDefaultDelay() >> 16);
                        byte b12 = (byte) 0;
                        byte b13 = (byte) (b12 + 2);
                        Object[] objArr10 = new Object[1];
                        g(b12, b13, (byte) (b13 - 2), objArr10);
                        objE6 = e.a(i132, iIndexOf, scrollDefaultDelay, 827385589, false, (String) objArr10[0], null);
                    }
                    if (set.contains(((Field) objE6).get(null))) {
                    }
                    if ((i2 & 32) == 0) {
                        try {
                            if (Build.VERSION.SDK_INT > 33) {
                                int i133 = -(SystemClock.elapsedRealtime() > j ? 1 : (SystemClock.elapsedRealtime() == j ? 0 : -1));
                                int startUptimeMillis2 = (int) Process.getStartUptimeMillis();
                                int i134 = (i133 * 46) + 3726;
                                int i135 = ~((-82) | (~startUptimeMillis2));
                                int i136 = -(-(((i135 & i133) | (i133 ^ i135)) * (-90)));
                                int i137 = (i134 ^ i136) + ((i134 & i136) << 1);
                                int i138 = ~(((-82) ^ startUptimeMillis2) | ((-82) & startUptimeMillis2));
                                int i139 = ~((i133 ^ 81) | (i133 & 81));
                                int i140 = (i137 - (~(-(-(((i138 & i139) | (i138 ^ i139)) * (-45)))))) - 1;
                                int i141 = ~i133;
                                int i142 = ~((i141 & startUptimeMillis2) | (i141 ^ startUptimeMillis2));
                                int i143 = ~startUptimeMillis2;
                                Object[] objArr11 = new Object[1];
                                f(i140 + (((~((i133 & i143) | (i143 ^ i133))) | ((-82) & i142) | ((-82) ^ i142)) * 45), 28 - Gravity.getAbsoluteGravity(0, 0), (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), objArr11);
                                try {
                                    Object[] objArr12 = {(String) objArr11[0]};
                                    objE2 = e.e(773850162);
                                    if (objE2 == null) {
                                        int iIndexOf2 = 2099 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                                        int doubleTapTimeout = 19 - (ViewConfiguration.getDoubleTapTimeout() >> 16);
                                        char c3 = (char) (60987 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)));
                                        byte b14 = (byte) 0;
                                        byte b15 = (byte) (b14 + 1);
                                        Object[] objArr13 = new Object[1];
                                        g(b14, b15, (byte) (b15 - 1), objArr13);
                                        objE2 = e.a(iIndexOf2, doubleTapTimeout, c3, -2008793813, false, (String) objArr13[0], new Class[]{String.class});
                                    }
                                    long jLongValue = ((Long) ((Method) objE2).invoke(null, objArr12)).longValue();
                                    long j2 = -476861709;
                                    long j3 = 623;
                                    long j4 = -1;
                                    long j5 = jLongValue ^ j4;
                                    long j10 = j5 | j2;
                                    long jUptimeMillis = (int) SystemClock.uptimeMillis();
                                    long j11 = (((long) 624) * j2) + (((long) (-622)) * jLongValue) + (((j10 | jUptimeMillis) ^ j4) * j3) + (((long) (-623)) * ((jUptimeMillis ^ j4) | (((j2 ^ j4) | jLongValue) ^ j4))) + (j3 * ((j10 ^ j4) | ((j5 | jUptimeMillis) ^ j4) | ((jUptimeMillis | j2) ^ j4))) + ((long) 1385396157);
                                    int i144 = (int) (j11 >> 32);
                                    int iMyTid = Process.myTid();
                                    int i145 = ~iMyTid;
                                    i5 = i144 & ((-1510753233) + (((~(418415670 | i145)) | (~(1855642081 | iMyTid))) * 333) + (((~(iMyTid | 418415670)) | (~(i145 | 1855642081))) * 333));
                                    i10 = ((int) j11) & ((-1964154563) + (((-1082633) | i68) * 184) + (((~((-1713171785) | i68)) | 1986951894) * 184));
                                    if (((i10 & i5) | (i5 ^ i10)) == 1) {
                                        int i146 = e;
                                        int i147 = (((i146 | 17) << 1) - (i146 ^ 17)) % 128;
                                        c = i147;
                                        e = ((i147 ^ 45) + ((i147 & 45) << 1)) % 128;
                                        zEquals = true;
                                    } else {
                                        c = (e + 17) % 128;
                                        zEquals = false;
                                    }
                                } catch (Throwable th2) {
                                    Throwable cause = th2.getCause();
                                    if (cause != null) {
                                        throw cause;
                                    }
                                    throw th2;
                                }
                            } else {
                                int i148 = (ViewConfiguration.getGlobalActionKeyTimeout() > j ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == j ? 0 : -1));
                                int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
                                int i149 = (((i148 * (-1335)) - 71369) - (~(((~((i148 ^ iMaxMemory) | (i148 & iMaxMemory))) | (-108)) * (-668)))) - 1;
                                int i150 = ~(((-108) ^ iMaxMemory) | ((-108) & iMaxMemory));
                                int i151 = i149 + (((i150 & i148) | (i148 ^ i150)) * 1336);
                                int i152 = i148 | iMaxMemory;
                                int i153 = i151 + (((i152 & (-108)) | (i152 ^ (-108))) * 668);
                                int maxKeyCode = KeyEvent.getMaxKeyCode() >> 16;
                                Object[] objArr14 = new Object[1];
                                f(i153, (maxKeyCode ^ 13) + ((maxKeyCode & 13) << 1), (char) KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), objArr14);
                                try {
                                    Object[] objArr15 = {(String) objArr14[0]};
                                    objE = e.e(-1308941490);
                                    if (objE == null) {
                                        int iIndexOf3 = 975 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
                                        int size2 = View.MeasureSpec.getSize(0) + 19;
                                        char cAlpha = (char) (8784 - Color.alpha(0));
                                        byte b16 = (byte) 0;
                                        byte b17 = b16;
                                        Object[] objArr16 = new Object[1];
                                        g(b16, b17, b17, objArr16);
                                        objE = e.a(iIndexOf3, size2, cAlpha, 396302935, false, (String) objArr16[0], new Class[]{String.class});
                                    }
                                    Object objInvoke2 = ((Method) objE).invoke(null, objArr15);
                                    int i154 = -(-(ViewConfiguration.getScrollDefaultDelay() >> 16));
                                    Object[] objArr17 = new Object[1];
                                    f((i154 ^ 121) + ((i154 & 121) << 1), 0 - (~(-(ViewConfiguration.getFadingEdgeLength() >> 16))), (char) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 10620), objArr17);
                                    zEquals = objInvoke2.equals((String) objArr17[0]);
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
                        if (zEquals) {
                            c = (e + 39) % 128;
                            Object[] objArr18 = {new int[]{i}, new int[]{i ^ 10}, null, new int[1]};
                            int i155 = (-1118284616) + (((~(67043010 | i)) | (-794756456)) * (-964)) + (((~(67043010 | i68)) | (-805306344)) * (-964));
                            int i156 = i155 * 367;
                            int i157 = ((5872 | i156) << 1) - (i156 ^ 5872);
                            int i158 = -(-(((i155 ^ 16) | (i155 & 16)) * (-366)));
                            int i159 = (i157 & i158) + (i158 | i157);
                            int i160 = ~((~i155) | i);
                            int i161 = -(-(((i160 & 16) | (i160 ^ 16)) * (-366)));
                            int i162 = ((i159 | i161) << 1) - (i161 ^ i159);
                            int i163 = ~(((-17) & i155) | ((-17) ^ i155));
                            int i164 = ~i155;
                            int i165 = (i164 & 16) | (i164 ^ 16);
                            int i166 = ~((i165 & i) | (i165 ^ i));
                            int i167 = -(-(((i163 & i166) | (i163 ^ i166)) * 366));
                            int i168 = (i162 & i167) + (i167 | i162);
                            int i169 = (int) Runtime.getRuntime().totalMemory();
                            int i170 = i168 * 303;
                            int i171 = i3 * (-301);
                            int i172 = ((i170 | i171) << 1) - (i170 ^ i171);
                            int i173 = ~i168;
                            int i174 = ~i169;
                            int i175 = (i173 & i174) | (i173 ^ i174);
                            int i176 = ~((i175 & i3) | (i175 ^ i3));
                            int i177 = (i168 ^ i3) | (i168 & i3);
                            int i178 = ~((i177 & i169) | (i177 ^ i169));
                            int i179 = i172 + (((i176 & i178) | (i176 ^ i178)) * (-302));
                            int i180 = ~i168;
                            int i181 = (i180 & i3) | (i180 ^ i3);
                            int i182 = (i179 - (~((~((i181 & i169) | (i181 ^ i169))) * (-604)))) - 1;
                            int i183 = ~i3;
                            int i184 = ~((i168 & i183) | (i183 ^ i168));
                            int i185 = ~((i169 & i3) | (i3 ^ i169));
                            int i186 = ((i185 & i184) | (i184 ^ i185)) * 302;
                            int i187 = ((i182 | i186) << 1) - (i186 ^ i182);
                            int i188 = (i187 << 13) ^ i187;
                            int i189 = i188 >>> 17;
                            int i190 = ((~i188) & i189) | ((~i189) & i188);
                            int i191 = i190 << 5;
                            ((int[]) objArr18[3])[0] = (i190 | i191) & (~(i190 & i191));
                            int i192 = e;
                            c = (((i192 | 41) << 1) - (i192 ^ 41)) % 128;
                            return objArr18;
                        }
                        i4 = 1;
                    } else {
                        i4 = 1;
                    }
                    Object[] objArr19 = new Object[4];
                    int[] iArr = new int[i4];
                    objArr19[0] = iArr;
                    int[] iArr2 = new int[i4];
                    objArr19[i4] = iArr2;
                    objArr19[3] = new int[i4];
                    iArr[0] = i;
                    iArr2[0] = i;
                    objArr19[2] = null;
                    int id = (int) Thread.currentThread().getId();
                    int i193 = ~id;
                    int i194 = (-1020504360) + (((~((-91834377) | i193)) | (~((-635879069) | id))) * 217) + (((~(id | (-91834377))) | 90179592) * 217) + (((~((-635879069) | i193)) | 91834376) * 217);
                    int i195 = ((i194 * (-711)) - (~(-(-(i3 * 713))))) - 1;
                    int i196 = ~i3;
                    int i197 = (i195 - (~(-(-(((~((i196 ^ i194) | (i196 & i194))) | (~((i68 ^ i194) | (i68 & i194)))) * (-712)))))) - 1;
                    int i198 = (i196 ^ i68) | (i196 & i68);
                    int i199 = ((~((i3 & i194) | (i194 ^ i3) | i)) | (~((i198 & i194) | (i198 ^ i194)))) * (-712);
                    int i200 = (i197 ^ i199) + ((i197 & i199) << 1);
                    int i201 = ~(i63 | i194);
                    int i202 = -(-(((i201 & i196) | (i196 ^ i201)) * 712));
                    int i203 = (i200 & i202) + (i202 | i200);
                    int i204 = i203 << 13;
                    int i205 = (i204 & (~i203)) | ((~i204) & i203);
                    int i206 = i205 >>> 17;
                    int i207 = ((~i205) & i206) | ((~i206) & i205);
                    int i208 = i207 << 5;
                    ((int[]) objArr19[3])[0] = (i207 | i208) & (~(i207 & i208));
                    return objArr19;
                }
                j = 0;
                if (Build.VERSION.SDK_INT == 30) {
                    Object[] objArr20 = {new int[]{i}, new int[]{i}, null, new int[1]};
                    int iMyUid2 = Process.myUid();
                    int i209 = (-425230256) + (((~((-132394326) | iMyUid2)) | 75768848 | (~(595319119 | iMyUid2))) * (-754));
                    int i210 = ~((-75768849) | iMyUid2);
                    int i211 = ~iMyUid2;
                    int i212 = i209 + ((i210 | (~(671087967 | i211))) * (-754)) + ((i211 | (-132394326)) * 754);
                    int i213 = ((i212 * (-947)) - (~(-(-(i3 * 949))))) - 1;
                    int i214 = ~i212;
                    int i215 = ~i3;
                    int i216 = ~((i & i215) | (i215 ^ i));
                    int i217 = i213 + (((i216 & i214) | (i214 ^ i216)) * (-948));
                    int i218 = (i214 ^ i215) | (i214 & i215);
                    int i219 = i217 + ((~((i218 & i68) | (i218 ^ i68))) * (-948));
                    int i220 = -(-(((i212 ^ i215) | (i215 & i212)) * 948));
                    int i221 = ((i219 | i220) << 1) - (i220 ^ i219);
                    int i222 = i221 << 13;
                    int i223 = (i222 | i221) & (~(i221 & i222));
                    int i224 = i223 >>> 17;
                    int i225 = ((~i223) & i224) | ((~i224) & i223);
                    int i226 = i225 << 5;
                    ((int[]) objArr20[3])[0] = (i225 | i226) & (~(i225 & i226));
                    return objArr20;
                }
                if ((i2 & 32) == 0) {
                    if (Build.VERSION.SDK_INT > 33) {
                        int i1310 = -(SystemClock.elapsedRealtime() > j ? 1 : (SystemClock.elapsedRealtime() == j ? 0 : -1));
                        int startUptimeMillis3 = (int) Process.getStartUptimeMillis();
                        int i1311 = (i1310 * 46) + 3726;
                        int i1312 = ~((-82) | (~startUptimeMillis3));
                        int i1313 = -(-(((i1312 & i1310) | (i1310 ^ i1312)) * (-90)));
                        int i1314 = (i1311 ^ i1313) + ((i1311 & i1313) << 1);
                        int i1315 = ~(((-82) ^ startUptimeMillis3) | ((-82) & startUptimeMillis3));
                        int i1316 = ~((i1310 ^ 81) | (i1310 & 81));
                        int i1410 = (i1314 - (~(-(-(((i1315 & i1316) | (i1315 ^ i1316)) * (-45)))))) - 1;
                        int i1411 = ~i1310;
                        int i1412 = ~((i1411 & startUptimeMillis3) | (i1411 ^ startUptimeMillis3));
                        int i1413 = ~startUptimeMillis3;
                        Object[] objArr110 = new Object[1];
                        f(i1410 + (((~((i1310 & i1413) | (i1413 ^ i1310))) | ((-82) & i1412) | ((-82) ^ i1412)) * 45), 28 - Gravity.getAbsoluteGravity(0, 0), (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), objArr110);
                        Object[] objArr111 = {(String) objArr110[0]};
                        objE2 = e.e(773850162);
                        if (objE2 == null) {
                            int iIndexOf4 = 2099 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                            int doubleTapTimeout2 = 19 - (ViewConfiguration.getDoubleTapTimeout() >> 16);
                            char c4 = (char) (60987 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)));
                            byte b18 = (byte) 0;
                            byte b19 = (byte) (b18 + 1);
                            Object[] objArr112 = new Object[1];
                            g(b18, b19, (byte) (b19 - 1), objArr112);
                            objE2 = e.a(iIndexOf4, doubleTapTimeout2, c4, -2008793813, false, (String) objArr112[0], new Class[]{String.class});
                        }
                        long jLongValue2 = ((Long) ((Method) objE2).invoke(null, objArr111)).longValue();
                        long j12 = -476861709;
                        long j13 = 623;
                        long j14 = -1;
                        long j15 = jLongValue2 ^ j14;
                        long j16 = j15 | j12;
                        long jUptimeMillis2 = (int) SystemClock.uptimeMillis();
                        long j17 = (((long) 624) * j12) + (((long) (-622)) * jLongValue2) + (((j16 | jUptimeMillis2) ^ j14) * j13) + (((long) (-623)) * ((jUptimeMillis2 ^ j14) | (((j12 ^ j14) | jLongValue2) ^ j14))) + (j13 * ((j16 ^ j14) | ((j15 | jUptimeMillis2) ^ j14) | ((jUptimeMillis2 | j12) ^ j14))) + ((long) 1385396157);
                        int i1414 = (int) (j17 >> 32);
                        int iMyTid2 = Process.myTid();
                        int i1415 = ~iMyTid2;
                        i5 = i1414 & ((-1510753233) + (((~(418415670 | i1415)) | (~(1855642081 | iMyTid2))) * 333) + (((~(iMyTid2 | 418415670)) | (~(i1415 | 1855642081))) * 333));
                        i10 = ((int) j17) & ((-1964154563) + (((-1082633) | i68) * 184) + (((~((-1713171785) | i68)) | 1986951894) * 184));
                        if (((i10 & i5) | (i5 ^ i10)) == 1) {
                            int i1416 = e;
                            int i1417 = (((i1416 | 17) << 1) - (i1416 ^ 17)) % 128;
                            c = i1417;
                            e = ((i1417 ^ 45) + ((i1417 & 45) << 1)) % 128;
                            zEquals = true;
                        } else {
                            c = (e + 17) % 128;
                            zEquals = false;
                        }
                    } else {
                        int i1418 = (ViewConfiguration.getGlobalActionKeyTimeout() > j ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == j ? 0 : -1));
                        int iMaxMemory2 = (int) Runtime.getRuntime().maxMemory();
                        int i1419 = (((i1418 * (-1335)) - 71369) - (~(((~((i1418 ^ iMaxMemory2) | (i1418 & iMaxMemory2))) | (-108)) * (-668)))) - 1;
                        int i1510 = ~(((-108) ^ iMaxMemory2) | ((-108) & iMaxMemory2));
                        int i1511 = i1419 + (((i1510 & i1418) | (i1418 ^ i1510)) * 1336);
                        int i1512 = i1418 | iMaxMemory2;
                        int i1513 = i1511 + (((i1512 & (-108)) | (i1512 ^ (-108))) * 668);
                        int maxKeyCode2 = KeyEvent.getMaxKeyCode() >> 16;
                        Object[] objArr113 = new Object[1];
                        f(i1513, (maxKeyCode2 ^ 13) + ((maxKeyCode2 & 13) << 1), (char) KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), objArr113);
                        Object[] objArr114 = {(String) objArr113[0]};
                        objE = e.e(-1308941490);
                        if (objE == null) {
                            int iIndexOf5 = 975 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
                            int size3 = View.MeasureSpec.getSize(0) + 19;
                            char cAlpha2 = (char) (8784 - Color.alpha(0));
                            byte b110 = (byte) 0;
                            byte b111 = b110;
                            Object[] objArr115 = new Object[1];
                            g(b110, b111, b111, objArr115);
                            objE = e.a(iIndexOf5, size3, cAlpha2, 396302935, false, (String) objArr115[0], new Class[]{String.class});
                        }
                        Object objInvoke3 = ((Method) objE).invoke(null, objArr114);
                        int i1514 = -(-(ViewConfiguration.getScrollDefaultDelay() >> 16));
                        Object[] objArr116 = new Object[1];
                        f((i1514 ^ 121) + ((i1514 & 121) << 1), 0 - (~(-(ViewConfiguration.getFadingEdgeLength() >> 16))), (char) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 10620), objArr116);
                        zEquals = objInvoke3.equals((String) objArr116[0]);
                    }
                    if (zEquals) {
                        c = (e + 39) % 128;
                        Object[] objArr117 = {new int[]{i}, new int[]{i ^ 10}, null, new int[1]};
                        int i1515 = (-1118284616) + (((~(67043010 | i)) | (-794756456)) * (-964)) + (((~(67043010 | i68)) | (-805306344)) * (-964));
                        int i1516 = i1515 * 367;
                        int i1517 = ((5872 | i1516) << 1) - (i1516 ^ 5872);
                        int i1518 = -(-(((i1515 ^ 16) | (i1515 & 16)) * (-366)));
                        int i1519 = (i1517 & i1518) + (i1518 | i1517);
                        int i1610 = ~((~i1515) | i);
                        int i1611 = -(-(((i1610 & 16) | (i1610 ^ 16)) * (-366)));
                        int i1612 = ((i1519 | i1611) << 1) - (i1611 ^ i1519);
                        int i1613 = ~(((-17) & i1515) | ((-17) ^ i1515));
                        int i1614 = ~i1515;
                        int i1615 = (i1614 & 16) | (i1614 ^ 16);
                        int i1616 = ~((i1615 & i) | (i1615 ^ i));
                        int i1617 = -(-(((i1613 & i1616) | (i1613 ^ i1616)) * 366));
                        int i1618 = (i1612 & i1617) + (i1617 | i1612);
                        int i1619 = (int) Runtime.getRuntime().totalMemory();
                        int i1710 = i1618 * 303;
                        int i1711 = i3 * (-301);
                        int i1712 = ((i1710 | i1711) << 1) - (i1710 ^ i1711);
                        int i1713 = ~i1618;
                        int i1714 = ~i1619;
                        int i1715 = (i1713 & i1714) | (i1713 ^ i1714);
                        int i1716 = ~((i1715 & i3) | (i1715 ^ i3));
                        int i1717 = (i1618 ^ i3) | (i1618 & i3);
                        int i1718 = ~((i1717 & i1619) | (i1717 ^ i1619));
                        int i1719 = i1712 + (((i1716 & i1718) | (i1716 ^ i1718)) * (-302));
                        int i1810 = ~i1618;
                        int i1811 = (i1810 & i3) | (i1810 ^ i3);
                        int i1812 = (i1719 - (~((~((i1811 & i1619) | (i1811 ^ i1619))) * (-604)))) - 1;
                        int i1813 = ~i3;
                        int i1814 = ~((i1618 & i1813) | (i1813 ^ i1618));
                        int i1815 = ~((i1619 & i3) | (i3 ^ i1619));
                        int i1816 = ((i1815 & i1814) | (i1814 ^ i1815)) * 302;
                        int i1817 = ((i1812 | i1816) << 1) - (i1816 ^ i1812);
                        int i1818 = (i1817 << 13) ^ i1817;
                        int i1819 = i1818 >>> 17;
                        int i1910 = ((~i1818) & i1819) | ((~i1819) & i1818);
                        int i1911 = i1910 << 5;
                        ((int[]) objArr117[3])[0] = (i1910 | i1911) & (~(i1910 & i1911));
                        int i1912 = e;
                        c = (((i1912 | 41) << 1) - (i1912 ^ 41)) % 128;
                        return objArr117;
                    }
                    i4 = 1;
                } else {
                    i4 = 1;
                }
                Object[] objArr118 = new Object[4];
                int[] iArr3 = new int[i4];
                objArr118[0] = iArr3;
                int[] iArr4 = new int[i4];
                objArr118[i4] = iArr4;
                objArr118[3] = new int[i4];
                iArr3[0] = i;
                iArr4[0] = i;
                objArr118[2] = null;
                int id2 = (int) Thread.currentThread().getId();
                int i1913 = ~id2;
                int i1914 = (-1020504360) + (((~((-91834377) | i1913)) | (~((-635879069) | id2))) * 217) + (((~(id2 | (-91834377))) | 90179592) * 217) + (((~((-635879069) | i1913)) | 91834376) * 217);
                int i1915 = ((i1914 * (-711)) - (~(-(-(i3 * 713))))) - 1;
                int i1916 = ~i3;
                int i1917 = (i1915 - (~(-(-(((~((i1916 ^ i1914) | (i1916 & i1914))) | (~((i68 ^ i1914) | (i68 & i1914)))) * (-712)))))) - 1;
                int i1918 = (i1916 ^ i68) | (i1916 & i68);
                int i1919 = ((~((i3 & i1914) | (i1914 ^ i3) | i)) | (~((i1918 & i1914) | (i1918 ^ i1914)))) * (-712);
                int i2010 = (i1917 ^ i1919) + ((i1917 & i1919) << 1);
                int i2011 = ~(i63 | i1914);
                int i2012 = -(-(((i2011 & i1916) | (i1916 ^ i2011)) * 712));
                int i2013 = (i2010 & i2012) + (i2012 | i2010);
                int i2014 = i2013 << 13;
                int i2015 = (i2014 & (~i2013)) | ((~i2014) & i2013);
                int i2016 = i2015 >>> 17;
                int i2017 = ((~i2015) & i2016) | ((~i2016) & i2015);
                int i2018 = i2017 << 5;
                ((int[]) objArr118[3])[0] = (i2017 | i2018) & (~(i2017 & i2018));
                return objArr118;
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

    /* JADX WARN: Code duplicated, block: B:43:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:44:0x01bd  */
    private static void f(int i, int i2, char c2, Object[] objArr) throws Throwable {
        Throwable cause;
        int i3;
        char c3;
        o oVar = new o();
        long[] jArr = new long[i2];
        oVar.a = 0;
        while (true) {
            int i4 = oVar.a;
            if (i4 >= i2) {
                break;
            }
            try {
                Object[] objArr2 = {Integer.valueOf(d[i + i4])};
                Object objE = e.e(-862709795);
                Class cls = Integer.TYPE;
                if (objE == null) {
                    byte b2 = (byte) 0;
                    i3 = -171558535;
                    byte b3 = b2;
                    c3 = 1;
                    objE = e.a(1217 - View.MeasureSpec.getSize(0), ImageFormat.getBitsPerPixel(0) + 20, (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), 1794125508, false, $$e(b2, b3, b3), new Class[]{cls});
                } else {
                    i3 = -171558535;
                    c3 = 1;
                }
                Long l = (Long) ((Method) objE).invoke(null, objArr2);
                l.longValue();
                long j = i4;
                long j2 = b;
                Object[] objArr3 = new Object[4];
                objArr3[3] = Integer.valueOf(c2);
                objArr3[2] = Long.valueOf(j2);
                objArr3[c3] = Long.valueOf(j);
                objArr3[0] = l;
                Object objE2 = e.e(1318219869);
                if (objE2 == null) {
                    int pressedStateDuration = (ViewConfiguration.getPressedStateDuration() >> 16) + 2099;
                    int iKeyCodeFromString = 19 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING);
                    char c4 = (char) (60986 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)));
                    byte b4 = (byte) 0;
                    byte b5 = (byte) (b4 + 1);
                    String str$$e = $$e(b4, b5, (byte) (b5 - 1));
                    Class cls2 = Long.TYPE;
                    objE2 = e.a(pressedStateDuration, iKeyCodeFromString, c4, -386512572, false, str$$e, new Class[]{cls2, cls2, cls2, cls});
                }
                jArr[i4] = ((Long) ((Method) objE2).invoke(null, objArr3)).longValue();
                Object[] objArr4 = new Object[2];
                objArr4[c3] = oVar;
                objArr4[0] = oVar;
                Object objE3 = e.e(i3);
                if (objE3 == null) {
                    objE3 = e.a(2386 - (Process.myPid() >> 22), KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 17, (char) (4679 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
                $11 = ($10 + 111) % 128;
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
        $10 = ($11 + 47) % 128;
        while (true) {
            int i5 = oVar.a;
            if (i5 >= i2) {
                objArr[0] = new String(cArr);
                return;
            }
            int i10 = $10 + 95;
            $11 = i10 % 128;
            if (i10 % 2 == 0) {
                cArr[i5] = (char) jArr[i5];
                Object[] objArr5 = {oVar, oVar};
                Object objE4 = e.e(-171558535);
                if (objE4 == null) {
                    objE4 = e.a(Color.red(0) + 2386, TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 18, (char) (View.MeasureSpec.getSize(0) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
                throw null;
            }
            cArr[i5] = (char) jArr[i5];
            Object[] objArr6 = {oVar, oVar};
            Object objE5 = e.e(-171558535);
            if (objE5 == null) {
                objE5 = e.a(2386 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), 17 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), (char) ((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
            }
            ((Method) objE5).invoke(null, objArr6);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void g(byte r5, short r6, short r7, java.lang.Object[] r8) {
        /*
            byte[] r0 = com.assaabloy.seos.access.crypto.KeyDerivationResult.$$a
            int r7 = r7 * 4
            int r1 = r7 + 1
            int r5 = r5 * 2
            int r5 = r5 + 4
            int r6 = r6 + 98
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L15
            r6 = r5
            r4 = r7
            r3 = r2
            goto L2a
        L15:
            r3 = r6
            r6 = r5
            r5 = r3
            r3 = r2
        L19:
            byte r4 = (byte) r5
            r1[r3] = r4
            if (r3 != r7) goto L26
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            r8[r2] = r5
            return
        L26:
            r4 = r0[r6]
            int r3 = r3 + 1
        L2a:
            int r5 = r5 + r4
            int r6 = r6 + 1
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.crypto.KeyDerivationResult.g(byte, short, short, java.lang.Object[]):void");
    }

    static void init$0() {
        $$a = new byte[]{120, 68, 45, -61};
        $$b = 63;
    }

    static void init$1() {
        $$c = new byte[]{70, 124, 70, 66};
        $$d = 75;
    }

    public SymmetricKey encryptionKey() {
        int i = (e + 43) % 128;
        c = i;
        SymmetricKey symmetricKey = this.encryptionKey;
        e = (i + 23) % 128;
        return symmetricKey;
    }

    public SymmetricKey kekEncryptionKey() {
        int i = e;
        SymmetricKey symmetricKey = this.kekEncryptionKey;
        int i2 = i + 125;
        c = i2 % 128;
        if (i2 % 2 == 0) {
            return symmetricKey;
        }
        throw null;
    }

    public SymmetricKey kekMacKey() {
        int i = e;
        SymmetricKey symmetricKey = this.kekMacKey;
        int i2 = i + 91;
        c = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 79 / 0;
        }
        return symmetricKey;
    }

    public SymmetricKey macKey() {
        int i = e + 125;
        c = i % 128;
        if (i % 2 == 0) {
            return this.macKey;
        }
        throw null;
    }

    public KeyDerivationResult(SymmetricKey symmetricKey, SymmetricKey symmetricKey2, SymmetricKey symmetricKey3, SymmetricKey symmetricKey4) {
        DataValidator.notNull(symmetricKey, "encryptionKey");
        DataValidator.notNull(symmetricKey2, "macKey");
        if ((symmetricKey3 == null) != (symmetricKey4 == null)) {
            throw new IllegalArgumentException("Both KEK keys (enc and mac) must be set if KEK is enabled");
        }
        this.encryptionKey = symmetricKey;
        this.macKey = symmetricKey2;
        this.kekEncryptionKey = symmetricKey3;
        this.kekMacKey = symmetricKey4;
    }
}
