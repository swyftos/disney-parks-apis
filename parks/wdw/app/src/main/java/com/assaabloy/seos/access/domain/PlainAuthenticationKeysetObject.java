package com.assaabloy.seos.access.domain;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.crypto.EncryptionAlgorithm;
import com.assaabloy.seos.access.crypto.SymmetricKey;
import com.assaabloy.seos.access.crypto.SymmetricKeyBc;
import com.assaabloy.seos.access.internal.util.ArrayUtils;
import com.assaabloy.seos.access.internal.util.DataValidator;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.l;
import com.e.b.s;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
public final class PlainAuthenticationKeysetObject extends SymmetricKeysetObject<AuthenticationKeysetFlags> {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int a;
    private static int b;
    private static int c;
    private static char[] d;
    private static byte[] e;
    private static int f;
    private static int h;
    private static short[] i;
    private final byte[] encryptionKey;
    private final byte[] kekEncKey;
    private final byte[] kekMacKey;
    private final byte[] macKey;

    static class Parser implements Parsable<PlainAuthenticationKeysetObject> {
        Parser() {
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public boolean canParse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
            return KeyNumber.isKeysetTag(seosTag) && KeysetFlags.getKeyType(bArr) == KeysetFlags.KeyType.AUTHENTICATION_KEY;
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public PlainAuthenticationKeysetObject parse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
            KeyNumber keyNumberFromSeosTag = KeyNumber.fromSeosTag(seosTag);
            AuthenticationKeysetFlags authenticationKeysetFlagsFromKeysetData = AuthenticationKeysetFlags.fromKeysetData(bArr);
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, authenticationKeysetFlagsFromKeysetData.getFlagSize(), bArr.length);
            int iKeySize = EncryptionAlgorithm.fromKeyData(bArrCopyOfRange).keySize();
            byte[][] bArr2 = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, 4, iKeySize);
            bArr2[0] = null;
            bArr2[1] = null;
            int i = 4 - (authenticationKeysetFlagsFromKeysetData.isStaticKekRequired() ? 4 : 2);
            int i2 = 0;
            while (i < 4) {
                int i3 = i2 + iKeySize;
                bArr2[i] = Arrays.copyOfRange(bArrCopyOfRange, i2, i3);
                i++;
                i2 = i3;
            }
            return new PlainAuthenticationKeysetObject(keyNumberFromSeosTag, authenticationKeysetFlagsFromKeysetData, bArr2[2], bArr2[3], bArr2[0], bArr2[1]);
        }
    }

    private static String $$c(byte b2, byte b3, byte b4) {
        int i2 = 3 - (b2 * 3);
        byte[] bArr = $$a;
        int i3 = 120 - b4;
        int i4 = b3 * 3;
        byte[] bArr2 = new byte[i4 + 1];
        int i5 = -1;
        if (bArr == null) {
            i3 += i4;
        }
        while (true) {
            i5++;
            bArr2[i5] = (byte) i3;
            if (i5 == i4) {
                return new String(bArr2, 0);
            }
            i2++;
            i3 += bArr[i2];
        }
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        f = 0;
        h = 1;
        d = new char[]{31601, 31534, 31531, 31495, 31519, 31495, 31502, 31496, 31497, 31473, 31534, 31522, 31494, 31503, 31497, 31526, 31534, 31505, 31565, 31563, 31562, 31550, 31521, 31565, 31563, 31547, 31516, 31496, 31494, 31491, 31489, 31495, 31491, 31489, 31494, 31488, 31494, 31494, 31673, 31594, 31591, 31615, 31600, 31662, 31646, 31586, 31592, 31596, 31591, 31589, 31603, 31643, 31617, 31620, 31635, 31620, 31586, 31592, 31596, 31591, 31589, 31603, 31643, 31618, 31641, 31643, 31600, 31621, 31644, 31683, 31638, 31644, 31634, 31656, 31634, 31639, 31638, 31636, 31638, 31657, 31655, 31639, 31641, 31608, 31481, 31476, 31474, 31477, 31477, 31493, 31495, 31476, 31474, 31476, 31477, 31472, 31494, 31533, 31515, 31484, 31517, 31519, 31487, 31479, 31482, 31487, 31484, 31479, 31510, 31511, 31476, 31482, 31486, 31481, 31479, 31477, 31689, 31644, 31643, 31619, 31620, 31642, 31639, 31642, 31640, 31646, 31640, 31548, 31522, 31522, 31582, 31559, 31523, 31547, 31523, 31530, 31524, 31525, 31533, 31562, 31583, 31547, 31522, 31530, 31560, 31599, 31563, 31522, 31530, 31525, 31550, 31550, 31549, 31545, 31521, 31523, 31564, 31562, 31545, 31522, 31528, 31527, 31532, 31555, 31504, 31509, 31514, 31522, 31507, 31507, 31554, 31526, 31509, 31514, 31587, 31445, 31448, 31448, 31450, 31448, 31449, 31451, 31459, 31459, 31450, 31426, 31453, 31446, 31446, 31445, 31441, 31449, 31451};
        c = 437243862;
        b = 1280141413;
        a = -1843851505;
        e = new byte[]{127, SeosApduFactory.INS_AMR, 99, 64, 49, 124, 99, 126, 79, 103, -82, 117, 111, 84, 54, 107, 68, 126, 90, 85, 61, 124, 99, 126, 79, 103, -82, 117, 104, 76, 1, 104, 14, 27, 28, 113, 106, -57, 27, 22, 14, 27, 28, 17, 74, -41, 0, 7, 2, 19, 11, 18, -80, -95, -71, -82, -80, -113, 91, -95, -71, -87, -69, -67, -116, SeosApduFactory.INS_GEN_ASYMMETRIC_KEY_PAIR, -78, -95, 25, 8, 125, 60, 6, 30, 14, 24, 2, 17, 36, 23, 6, -87, 88, -115, 76, 86, -82, 94, -88, 82, -95, -78, 17, 85, -110, 26, -82, -87, SeosApduFactory.INS_AMR, -82, 87, SeosApduFactory.INS_SELECT_AID, -99, 106, 91, 90, 85, -90, 94, SeosApduFactory.INS_SELECT_ADF, -65, -87, -67, 76, 40, SeosApduFactory.INS_PUT_DATA, 35, -61, 47, 43, 11, -5, 61, 44, -98, -112, -20, -2, -98, -22, -111, -7, -56, -84, -112, 45, 85, -23, -28, -100, -23, -110, -25, -40, SeosApduFactory.INS_SELECT_ADF, -106, -107, -112, -31, -103, -32, 102, 64, 123, 127, 112, 122, 98, 119, 74, 87, 79, 78, 120, 26, -81, 63, 119, 74, 119, -94, 34, 114, 72, 124, 122, SeosApduFactory.INS_GEN_ASYMMETRIC_KEY_PAIR, 123, 103, -78, 10, 104, 66, 124, 66, 120, 70, 69, 116, 68, 118, -87, -81, 79, 114, 108, 107, 88, 77, 114, SeosApduFactory.INS_GEN_ASYMMETRIC_KEY_PAIR, 124, -87, 110, 94, 77, 44, 44, 44, 44, 44, 44, 44, 44, 44, 44};
    }

    public PlainAuthenticationKeysetObject(KeyNumber keyNumber, AuthenticationKeysetFlags authenticationKeysetFlags, byte[] bArr, byte[] bArr2) {
        this(keyNumber, authenticationKeysetFlags, bArr, bArr2, null, null);
    }

    public static Object[] c(Context context, int i2, int i3) {
        Class<String> cls = String.class;
        if (context == null) {
            Object[] objArr = {new int[]{i2}, new int[]{i2}, null, new int[1]};
            int iMyUid = Process.myUid();
            int i4 = (((~((-220176615) | iMyUid)) | 18841664) * (-283)) + 1764937060 + ((~(iMyUid | (-201334951))) * 283);
            int i5 = (i4 << 1) - i4;
            int i10 = i5 * (-716);
            int i11 = -(-(i3 * 1435));
            int i12 = (i10 ^ i11) + ((i10 & i11) << 1);
            int i13 = ~i5;
            int i14 = (i12 - (~(-(-(((i3 ^ i13) | (i3 & i13)) * (-1434)))))) - 1;
            int i15 = ~i2;
            int i16 = ~((i15 ^ i3) | (i15 & i3));
            int i17 = ~((i5 ^ i3) | (i5 & i3));
            int i18 = (i16 & i17) | (i16 ^ i17);
            int i19 = ~i3;
            int i20 = (i13 & i19) | (i13 ^ i19);
            int i21 = ~((i20 & i2) | (i20 ^ i2));
            int i22 = -(-(((i21 & i18) | (i18 ^ i21)) * 717));
            int i23 = (i14 & i22) + (i22 | i14);
            int i24 = ~i5;
            int i25 = (~(i5 | i3)) | (~((i24 & i19) | (i24 ^ i19) | i15));
            int i26 = ~((i2 & i3) | (i3 ^ i2));
            int i27 = -(-(((i26 & i25) | (i25 ^ i26)) * 717));
            int i28 = ((i23 | i27) << 1) - (i27 ^ i23);
            int i29 = (i28 << 13) ^ i28;
            int i30 = i29 >>> 17;
            int i31 = ((~i29) & i30) | ((~i30) & i29);
            int i32 = i31 << 5;
            ((int[]) objArr[3])[0] = (i31 | i32) & (~(i31 & i32));
            return objArr;
        }
        try {
            Object[] objArr2 = new Object[1];
            j(new int[]{0, 38, 139, 34}, false, "\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001", objArr2);
            Object[] objArr3 = (Object[]) Array.newInstance(Class.forName((String) objArr2[0]), 2);
            int i33 = -TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0');
            int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
            int i34 = i33 * (-949);
            int i35 = (i34 & (-988236425)) + (i34 | (-988236425));
            int i36 = ~startElapsedRealtime;
            int i37 = ~((1447208954 ^ i36) | (1447208954 & i36));
            int i38 = ~i33;
            int i39 = ~((i38 ^ startElapsedRealtime) | (i38 & startElapsedRealtime));
            int i40 = ((i37 ^ i39) | (i37 & i39)) * 1900;
            int i41 = (i35 ^ i40) + ((i35 & i40) << 1);
            int i42 = ~((i36 ^ i33) | (i36 & i33));
            int i43 = ~((startElapsedRealtime ^ (-1447208955)) | (startElapsedRealtime & (-1447208955)));
            int i44 = ((i42 ^ i43) | (i42 & i43)) * (-950);
            int i45 = ~((i36 & (-1447208955)) | (i36 ^ (-1447208955)));
            int i46 = ~((startElapsedRealtime & i33) | (i33 ^ startElapsedRealtime));
            int i47 = (((i41 & i44) + (i44 | i41)) - (~(-(-(((i46 & i45) | (i45 ^ i46)) * 950))))) - 1;
            int i48 = (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
            int i49 = (i48 * 1773) - (-75225);
            int i50 = ~((~i48) | 84);
            int i51 = ~(84 | i2);
            int i52 = (i50 & i51) | (i50 ^ i51);
            int i53 = ~i2;
            int i54 = (i53 ^ i48) | (i53 & i48);
            int i55 = ~((i54 ^ (-85)) | (i54 & (-85)));
            int i56 = -(-(((i52 ^ i55) | (i52 & i55)) * 886));
            int i57 = (i49 ^ i56) + ((i49 & i56) << 1);
            int i58 = ~(i53 | (-85));
            int i59 = i57 + (((i58 & i48) | (i48 ^ i58)) * (-1772));
            int i60 = ~i2;
            short s = (short) (i59 + ((~((i48 & i60) | (i60 ^ i48))) * 886));
            int i61 = 564893983 - (~(-(Process.myPid() >> 22)));
            byte bArgb = (byte) Color.argb(0, 0, 0, 0);
            int i62 = -(-TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING));
            int i63 = ((i62 | (-42)) << 1) - (i62 ^ (-42));
            Object[] objArr4 = new Object[1];
            k(i47, s, i61, bArgb, i63, objArr4);
            try {
                Object[] objArr5 = {(String) objArr4[0]};
                Object[] objArr6 = new Object[1];
                j(new int[]{0, 38, 139, 34}, false, "\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001", objArr6);
                objArr3[0] = Class.forName((String) objArr6[0]).getDeclaredConstructor(cls).newInstance(objArr5);
                Object[] objArr7 = new Object[1];
                j(new int[]{38, 31, 44, 0}, true, "\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0000", objArr7);
                try {
                    Object[] objArr8 = {(String) objArr7[0]};
                    Object[] objArr9 = new Object[1];
                    j(new int[]{0, 38, 139, 34}, false, "\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001", objArr9);
                    objArr3[1] = Class.forName((String) objArr9[0]).getDeclaredConstructor(cls).newInstance(objArr8);
                    try {
                        int jumpTapTimeout = ViewConfiguration.getJumpTapTimeout() >> 16;
                        int i64 = ((jumpTapTimeout | (-1447208924)) << 1) - (jumpTapTimeout ^ (-1447208924));
                        int iIndexOf = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
                        int i65 = (iIndexOf * (-317)) - 15312;
                        int i66 = ~iIndexOf;
                        int i67 = ~((i66 ^ 47) | (i66 & 47) | i2);
                        int i68 = i53 | iIndexOf;
                        int i69 = ~((i68 ^ (-48)) | (i68 & (-48)));
                        int i70 = ((i67 ^ i69) | (i67 & i69)) * (-318);
                        int i71 = (i65 ^ i70) + ((i65 & i70) << 1);
                        int i72 = ((~((47 & iIndexOf) | (47 ^ iIndexOf))) | (~((iIndexOf & i2) | (iIndexOf ^ i2)))) * (-318);
                        int i73 = ((i71 | i72) << 1) - (i72 ^ i71);
                        int i74 = ~((i66 ^ i2) | (i66 & i2));
                        int i75 = ((i74 & 47) | (47 ^ i74)) * 318;
                        short s2 = (short) ((i73 & i75) + (i75 | i73));
                        int i76 = -TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
                        int i77 = (i76 & 564894013) + (i76 | 564894013);
                        byte bBlue = (byte) Color.blue(0);
                        int i78 = -(ViewConfiguration.getWindowTouchSlop() >> 8);
                        int i79 = (i78 & (-50)) + (i78 | (-50));
                        Object[] objArr10 = new Object[1];
                        k(i64, s2, i77, bBlue, i79, objArr10);
                        Class<?> cls2 = Class.forName((String) objArr10[0]);
                        int i80 = -(ViewConfiguration.getLongPressTimeout() >> 16);
                        int i81 = (i80 ^ i2) | (i80 & i2);
                        int i82 = ~i81;
                        int i83 = (((i80 * (-1335)) - 1079303966) - (~(((1447208901 ^ i82) | (1447208901 & i82)) * (-668)))) - 1;
                        int i84 = ~((1447208901 ^ i2) | (1447208901 & i2));
                        int i85 = i83 + (((i80 ^ i84) | (i80 & i84)) * 1336) + (((1447208901 & i81) | (i81 ^ 1447208901)) * 668);
                        int i86 = -Color.rgb(0, 0, 0);
                        int i87 = (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1));
                        int iMyPid = Process.myPid();
                        int i88 = i87 * 784;
                        int i89 = (i88 & 634508630) + (i88 | 634508630);
                        int i90 = (i89 & (-69613828)) + (i89 | (-69613828));
                        int i91 = ~i87;
                        int i92 = -(-((~((~iMyPid) | i91 | 564894019)) * (-783)));
                        int i93 = ~((~iMyPid) | 564894019);
                        int i94 = (i90 ^ i92) + ((i90 & i92) << 1) + (((i91 & i93) | (i91 ^ i93)) * 783);
                        int iLastIndexOf = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0');
                        int i95 = (iLastIndexOf * (-716)) + 1435;
                        int i96 = ~iLastIndexOf;
                        int i97 = -(-(((i96 ^ 1) | (i96 & 1)) * (-1434)));
                        int i98 = (i95 & i97) + (i95 | i97);
                        int i99 = i60 & 1;
                        int i100 = ~((i60 ^ 1) | i99);
                        int i101 = ~(iLastIndexOf | 1);
                        int i102 = (i100 ^ i101) | (i101 & i100);
                        int i103 = (i96 ^ (-2)) | (i96 & (-2));
                        int i104 = (i102 | (~((i103 ^ i2) | (i103 & i2)))) * 717;
                        int i105 = (i98 & i104) + (i98 | i104);
                        int i106 = (i96 ^ (-2)) | (i96 & (-2));
                        int i107 = ~((i106 & i60) | (i106 ^ i60));
                        int i108 = ~((iLastIndexOf & 1) | (iLastIndexOf ^ 1));
                        int i109 = (i107 & i108) | (i107 ^ i108);
                        int i110 = ~((i2 ^ 1) | (i2 & 1));
                        int i111 = ((i109 & i110) | (i109 ^ i110)) * 717;
                        byte b2 = (byte) ((i105 & i111) + (i111 | i105));
                        int i112 = -(ViewConfiguration.getScrollBarFadeDuration() >> 16);
                        int i113 = i112 * (-445);
                        int i114 = (i113 & 24920) + (i113 | 24920);
                        int i115 = ~((~i112) | 55);
                        int i116 = ~((55 ^ i53) | (55 & i53));
                        int i117 = i114 + (((i115 ^ i116) | (i116 & i115)) * 446);
                        int i118 = ~i112;
                        int i119 = ~((i118 ^ (-56)) | (i118 & (-56)));
                        int i120 = (55 ^ i112) | (55 & i112);
                        int i121 = ~((i120 ^ i2) | (i120 & i2));
                        int i122 = i117 + (((i119 ^ i121) | (i121 & i119)) * 446) + ((~((i118 & 55) | (i118 ^ 55))) * 446);
                        Object[] objArr11 = new Object[1];
                        k(i85, (short) (((i86 | (-16777103)) << 1) - (i86 ^ (-16777103))), i94, b2, i122, objArr11);
                        Object objInvoke = cls2.getMethod((String) objArr11[0], null).invoke(context, null);
                        try {
                            int i123 = (-1447208925) - (~(-ExpandableListView.getPackedPositionType(0L)));
                            int windowTouchSlop = ViewConfiguration.getWindowTouchSlop() >> 8;
                            Object[] objArr12 = new Object[1];
                            k(i123, (short) ((windowTouchSlop ^ (-49)) + ((windowTouchSlop & (-49)) << 1)), (ViewConfiguration.getKeyRepeatDelay() >> 16) + 564894014, (byte) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) - 50, objArr12);
                            Class<?> cls3 = Class.forName((String) objArr12[0]);
                            Object[] objArr13 = new Object[1];
                            j(new int[]{69, 14, 0, 0}, false, "\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0000\u0001\u0001\u0000\u0000", objArr13);
                            try {
                                Object[] objArr14 = {cls3.getMethod((String) objArr13[0], null).invoke(context, null), 64};
                                Object[] objArr15 = new Object[1];
                                j(new int[]{83, 33, 158, 0}, true, "\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001", objArr15);
                                Class<?> cls4 = Class.forName((String) objArr15[0]);
                                int i124 = -(-TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0));
                                int i125 = ((i124 | (-1447208886)) << 1) - (i124 ^ (-1447208886));
                                int iAlpha = Color.alpha(0);
                                int startElapsedRealtime2 = (int) Process.getStartElapsedRealtime();
                                int i126 = iAlpha * 483;
                                int i127 = (i126 ^ (-10648)) + ((i126 & (-10648)) << 1);
                                int i128 = ~iAlpha;
                                int i129 = ~((i128 ^ 43) | (i128 & 43));
                                int i130 = ~iAlpha;
                                int i131 = ~startElapsedRealtime2;
                                int i132 = ~((i130 ^ i131) | (i130 & i131));
                                int i133 = -(-(((i129 ^ i132) | (i132 & i129)) * (-241)));
                                int i134 = i131 | i128;
                                Object[] objArr16 = new Object[1];
                                k(i125, (short) (((((i127 ^ i133) + ((i133 & i127) << 1)) + ((iAlpha | (-44)) * (-482))) - (~(((~(43 | iAlpha)) | (~((i134 & (-44)) | (i134 ^ (-44))))) * 241))) - 1), 564894019 - (~(-(-(ViewConfiguration.getKeyRepeatTimeout() >> 16)))), (byte) TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0), (-60) - (~(-(-(ViewConfiguration.getFadingEdgeLength() >> 16)))), objArr16);
                                Object objInvoke2 = cls4.getMethod((String) objArr16[0], cls, Integer.TYPE).invoke(objInvoke, objArr14);
                                int i135 = -(ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
                                int i136 = (i135 ^ (-1447208873)) + ((i135 & (-1447208873)) << 1);
                                int scrollBarSize = ViewConfiguration.getScrollBarSize() >> 8;
                                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                                int startElapsedRealtime3 = (int) Process.getStartElapsedRealtime();
                                int i137 = iMakeMeasureSpec * 829;
                                int i138 = (i137 ^ 145702342) + ((i137 & 145702342) << 1);
                                int i139 = ~iMakeMeasureSpec;
                                int i140 = ~((i139 & (-564894015)) | (i139 ^ (-564894015)));
                                int i141 = ~startElapsedRealtime3;
                                int i142 = (i141 ^ iMakeMeasureSpec) | (i141 & iMakeMeasureSpec);
                                int i143 = ~((i142 & 564894014) | (i142 ^ 564894014));
                                int i144 = (i138 - (~(-(-(((i140 & i143) | (i140 ^ i143)) * (-828)))))) - 1;
                                int i145 = (iMakeMeasureSpec & 564894014) | (iMakeMeasureSpec ^ 564894014);
                                int i146 = -(-((i141 | i145) * (-828)));
                                int i147 = (i144 & i146) + (i146 | i144);
                                int i148 = -(-((~i145) * 828));
                                int i149 = (i147 ^ i148) + ((i148 & i147) << 1);
                                int i150 = (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1));
                                int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
                                int i151 = i150 * 71;
                                int i152 = ((i151 | 69) << 1) - (i151 ^ 69);
                                int i153 = ~i150;
                                int i154 = i153 | i150;
                                int i155 = (~((i154 & iMaxMemory) | (i154 ^ iMaxMemory))) * 70;
                                int i156 = ((i152 | i155) << 1) - (i152 ^ i155);
                                int i157 = ~(i153 | (~i153));
                                int i158 = ~i150;
                                int i159 = (i157 & i158) | (i157 ^ i158);
                                int i160 = ~((i150 & iMaxMemory) | (i150 ^ iMaxMemory));
                                Object[] objArr17 = new Object[1];
                                k(i136, (short) (((scrollBarSize | (-124)) << 1) - (scrollBarSize ^ (-124))), i149, (byte) (i156 + (((i160 & i159) | (i159 ^ i160)) * 70)), (-44) - (~(TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))), objArr17);
                                Class<?> cls5 = Class.forName((String) objArr17[0]);
                                Object[] objArr18 = new Object[1];
                                j(new int[]{116, 10, 0, 0}, true, "\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000", objArr18);
                                Object[] objArr19 = (Object[]) cls5.getField((String) objArr18[0]).get(objInvoke2);
                                int length = objArr19.length;
                                int i161 = 0;
                                while (i161 < length) {
                                    Object obj = objArr19[i161];
                                    int i162 = -(ViewConfiguration.getScrollBarSize() >> 8);
                                    int i163 = ((i162 | (-1447208844)) << 1) - (i162 ^ (-1447208844));
                                    short s3 = (short) (117 - (~(-(-View.getDefaultSize(0, 0)))));
                                    int fadingEdgeLength = (ViewConfiguration.getFadingEdgeLength() >> 16) + 564894005;
                                    byte bBlue2 = (byte) Color.blue(0);
                                    int i164 = -(TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
                                    int i165 = ((i164 | (-68)) << 1) - (i164 ^ (-68));
                                    Object[] objArr20 = new Object[1];
                                    k(i163, s3, fadingEdgeLength, bBlue2, i165, objArr20);
                                    try {
                                        Object[] objArr21 = {(String) objArr20[0]};
                                        Object[] objArr22 = objArr19;
                                        Object[] objArr23 = new Object[1];
                                        j(new int[]{126, 37, 103, 0}, false, "\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001", objArr23);
                                        Class<?> cls6 = Class.forName((String) objArr23[0]);
                                        int bitsPerPixel = (-1447208841) - ImageFormat.getBitsPerPixel(0);
                                        short maxKeyCode = (short) ((KeyEvent.getMaxKeyCode() >> 16) - 2);
                                        int packedPositionGroup = ExpandableListView.getPackedPositionGroup(0L);
                                        int i166 = (packedPositionGroup & 564894020) + (packedPositionGroup | 564894020);
                                        byte scrollBarSize2 = (byte) (ViewConfiguration.getScrollBarSize() >> 8);
                                        int i167 = (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1));
                                        int i168 = length;
                                        int i169 = i161;
                                        int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
                                        int i170 = (i167 * (-495)) + 31185;
                                        int i171 = ~i167;
                                        int i172 = ~((i171 ^ 62) | (i171 & 62));
                                        Class<String> cls7 = cls;
                                        int i173 = ~i167;
                                        int i174 = ((~((i173 ^ iFreeMemory) | (i173 & iFreeMemory))) | i172) * 992;
                                        int i175 = ((i170 | i174) << 1) - (i174 ^ i170);
                                        int i176 = ~((i173 ^ 62) | (i173 & 62));
                                        int i177 = ~((i173 ^ iFreeMemory) | (i173 & iFreeMemory));
                                        int i178 = (i176 ^ i177) | (i176 & i177);
                                        int i179 = ~iFreeMemory;
                                        int i180 = (i179 ^ i167) | (i179 & i167);
                                        int i181 = ~((i180 & (-63)) | (i180 ^ (-63)));
                                        int i182 = (((i175 - (~(((i178 & i181) | (i178 ^ i181)) * (-496)))) - 1) - (~(-(-(((iFreeMemory ^ (-63)) | (iFreeMemory & (-63))) * 496))))) - 1;
                                        Object[] objArr24 = new Object[1];
                                        k(bitsPerPixel, maxKeyCode, i166, scrollBarSize2, i182, objArr24);
                                        Object objInvoke3 = cls6.getMethod((String) objArr24[0], cls7).invoke(null, objArr21);
                                        try {
                                            char mirror = AndroidCharacter.getMirror('0');
                                            int i183 = mirror * 65017;
                                            int i184 = (i183 ^ 1918418658) + ((i183 & 1918418658) << 1);
                                            int i185 = ~mirror;
                                            int i186 = ~((i185 & 1447208877) | (i185 ^ 1447208877) | i53);
                                            int i187 = ~((-1447208878) | i2);
                                            int i188 = (i184 - (~(((i186 & i187) | (i186 ^ i187)) * 520))) - 1;
                                            int i189 = ~((1447208877 ^ i60) | (1447208877 & i60));
                                            int i190 = ~((mirror ^ i2) | (mirror & i2));
                                            int i191 = (i188 - (~(-(-(((i189 & i190) | (i189 ^ i190)) * (-1040)))))) - 1;
                                            int i192 = ~mirror;
                                            int i193 = ~((i192 & i53) | (i192 ^ i53));
                                            int i194 = ~((42925 & mirror) | (42925 ^ mirror));
                                            int i195 = (i193 & i194) | (i193 ^ i194);
                                            int i196 = ~(mirror | i2);
                                            int i197 = ((i196 & i195) | (i195 ^ i196)) * 520;
                                            int i198 = (i191 & i197) + (i197 | i191);
                                            int i199 = -KeyEvent.getDeadChar(0, 0);
                                            int i200 = (int) Runtime.getRuntime().totalMemory();
                                            int i201 = ~i200;
                                            int i202 = ((i199 * 980) - 63570) + ((~(((-66) & i201) | ((-66) ^ i201))) * 979);
                                            int i203 = -(-(((i199 ^ i200) | (i199 & i200)) * (-979)));
                                            int i204 = (i202 & i203) + (i202 | i203);
                                            int i205 = ~(i200 | (-66));
                                            int i206 = ~((i199 & i201) | (i201 ^ i199));
                                            int i207 = ((i206 & i205) | (i205 ^ i206)) * 979;
                                            int iArgb = Color.argb(0, 0, 0, 0);
                                            Object[] objArr25 = new Object[1];
                                            k(i198, (short) (((i204 | i207) << 1) - (i207 ^ i204)), (iArgb ^ 564894014) + ((iArgb & 564894014) << 1), (byte) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), (-45) - (~(-(-TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0)))), objArr25);
                                            Class<?> cls8 = Class.forName((String) objArr25[0]);
                                            Object[] objArr26 = new Object[1];
                                            j(new int[]{163, 11, 113, 3}, true, null, objArr26);
                                            try {
                                                Object[] objArr27 = {new ByteArrayInputStream((byte[]) cls8.getMethod((String) objArr26[0], null).invoke(obj, null))};
                                                Object[] objArr28 = new Object[1];
                                                j(new int[]{126, 37, 103, 0}, false, "\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001", objArr28);
                                                Class<?> cls9 = Class.forName((String) objArr28[0]);
                                                Object[] objArr29 = new Object[1];
                                                j(new int[]{174, 19, 191, 0}, false, "\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0001", objArr29);
                                                Object objInvoke4 = cls9.getMethod((String) objArr29[0], InputStream.class).invoke(objInvoke3, objArr27);
                                                int i208 = 0;
                                                while (i208 < 2) {
                                                    Object obj2 = objArr3[i208];
                                                    try {
                                                        int i209 = -(ViewConfiguration.getPressedStateDuration() >> 16);
                                                        int i210 = (i209 & (-1447208803)) + (i209 | (-1447208803));
                                                        short s4 = (short) ((-90) - (~(-TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING))));
                                                        int i211 = -(-(SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)));
                                                        int i212 = (i211 & 564894022) + (i211 | 564894022);
                                                        byte size = (byte) View.MeasureSpec.getSize(0);
                                                        int iResolveSizeAndState = View.resolveSizeAndState(0, 0, 0);
                                                        int i213 = iResolveSizeAndState * (-112);
                                                        int i214 = (i213 & 4368) + (i213 | 4368);
                                                        int i215 = ~((38 ^ i60) | (38 & i60));
                                                        int i216 = -(-(((i215 & iResolveSizeAndState) | (iResolveSizeAndState ^ i215)) * 226));
                                                        int i217 = (i214 & i216) + (i216 | i214);
                                                        int i218 = ~iResolveSizeAndState;
                                                        int i219 = (38 ^ i60) | (38 & i60);
                                                        int i220 = i217 + (((~((i218 ^ i2) | (i218 & i2))) | (~((i218 ^ (-39)) | (i218 & (-39)))) | (~((i219 ^ iResolveSizeAndState) | (iResolveSizeAndState & i219)))) * (-113));
                                                        int i221 = -(-((~((38 ^ i2) | (38 & i2))) * 113));
                                                        int i222 = (i220 ^ i221) + ((i221 & i220) << 1);
                                                        Object[] objArr30 = new Object[1];
                                                        k(i210, s4, i212, size, i222, objArr30);
                                                        Class<?> cls10 = Class.forName((String) objArr30[0]);
                                                        int i223 = -Color.red(0);
                                                        int i224 = (i223 & (-1447208770)) + (i223 | (-1447208770));
                                                        short s10 = (short) ((-101) - (~(ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))));
                                                        int i225 = (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                                                        int startUptimeMillis = (int) Process.getStartUptimeMillis();
                                                        int i226 = ~i225;
                                                        int i227 = (i226 ^ (-564894021)) | (i226 & (-564894021));
                                                        int i228 = ~((i227 ^ startUptimeMillis) | (i227 & startUptimeMillis));
                                                        int i229 = ~startUptimeMillis;
                                                        int i230 = (i229 ^ i225) | (i229 & i225);
                                                        int i231 = ~((i230 ^ 564894020) | (i230 & 564894020));
                                                        int i232 = ((i225 * (-317)) - 187434052) + (((i228 ^ i231) | (i231 & i228)) * (-318));
                                                        int i233 = ~((-564894021) | i225);
                                                        int i234 = ~(i225 | startUptimeMillis);
                                                        int i235 = ((i233 ^ i234) | (i234 & i233)) * (-318);
                                                        int i236 = ((i232 | i235) << 1) - (i235 ^ i232);
                                                        int i237 = ~i225;
                                                        int i238 = ~((i237 & startUptimeMillis) | (i237 ^ startUptimeMillis));
                                                        int i239 = (((-564894021) & i238) | ((-564894021) ^ i238)) * 318;
                                                        int i240 = (i236 ^ i239) + ((i239 & i236) << 1);
                                                        byte trimmedLength = (byte) TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING);
                                                        int deadChar = KeyEvent.getDeadChar(0, 0);
                                                        int priority = Thread.currentThread().getPriority();
                                                        int i241 = (deadChar * (-661)) + 33050;
                                                        int i242 = ~priority;
                                                        int i243 = i208;
                                                        int i244 = ~deadChar;
                                                        int i245 = ~((i244 ^ 49) | (i244 & 49));
                                                        int i246 = -(-(((i242 ^ i245) | (i245 & i242)) * 1324));
                                                        int i247 = ((i241 | i246) << 1) - (i246 ^ i241);
                                                        int i248 = ~((deadChar ^ priority) | (deadChar & priority));
                                                        int i249 = ~((priority & (-50)) | (priority ^ (-50)));
                                                        int i250 = -(-(((i248 & i249) | (i248 ^ i249)) * (-1324)));
                                                        int i251 = ((i247 | i250) << 1) - (i250 ^ i247);
                                                        int i252 = ~deadChar;
                                                        int i253 = ~((i252 & (-50)) | (i252 ^ (-50)));
                                                        int i254 = ~(deadChar | 49);
                                                        int i255 = -(-(((i253 & i254) | (i253 ^ i254)) * 662));
                                                        int i256 = ((i251 | i255) << 1) - (i255 ^ i251);
                                                        Object[] objArr31 = new Object[1];
                                                        k(i224, s10, i240, trimmedLength, i256, objArr31);
                                                        if (obj2.equals(cls10.getMethod((String) objArr31[0], null).invoke(objInvoke4, null))) {
                                                            Object[] objArr32 = {new int[]{i2}, new int[]{(i2 & (-2)) | i99}, null, new int[]{(i | i) & (~(i & i))}};
                                                            int i257 = (-1423821186) + ((209246571 | i60) * (-757)) + ((~((-310846481) | i2)) * 1514) + (((~((-518466874) | i60)) | 207620393 | (~(520093051 | i2))) * 757);
                                                            int i258 = (i257 ^ 16) + ((i257 & 16) << 1);
                                                            int i259 = (i3 ^ i258) + ((i258 & i3) << 1);
                                                            int i260 = i259 << 13;
                                                            int i261 = (i260 & (~i259)) | ((~i260) & i259);
                                                            int i262 = i261 ^ (i261 >>> 17);
                                                            int i263 = i262 << 5;
                                                            return objArr32;
                                                        }
                                                        int i264 = (i243 & (-62)) + (i243 | (-62));
                                                        i208 = ((i264 | 63) << 1) - (i264 ^ 63);
                                                    } catch (Throwable th2) {
                                                        Throwable cause = th2.getCause();
                                                        if (cause != null) {
                                                            throw cause;
                                                        }
                                                        throw th2;
                                                    }
                                                }
                                                int i265 = i169 + 36;
                                                i161 = (i265 & (-35)) + (i265 | (-35));
                                                objArr19 = objArr22;
                                                length = i168;
                                                cls = cls7;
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
        Object[] objArr33 = {new int[]{i2}, new int[]{i2}, null, new int[1]};
        int i266 = ~i2;
        int i267 = (-1898635912) + ((~((-628423845) | i266)) * 979) + ((i2 | 99289600) * (-979)) + (((~((-628423845) | i2)) | (~(99289600 | i266))) * 979);
        int i268 = (-1) - (~(i267 * 434));
        int i269 = i266 | ((-1) ^ i266);
        int i270 = -(-((~((i269 & i267) | (i269 ^ i267))) * 433));
        int i271 = ((i268 | i270) << 1) - (i270 ^ i268);
        int i272 = ~((~i267) | i2);
        int i273 = (i271 - (~(-(-((i272 | ((-1) ^ i272)) * (-433)))))) - 1;
        int i274 = ~(i2 | ((-1) ^ i2));
        int i275 = ~i267;
        int i276 = -(-(((i274 & i275) | (i274 ^ i275)) * 433));
        int i277 = ((i273 | i276) << 1) - (i276 ^ i273);
        int id = (int) Thread.currentThread().getId();
        int i278 = i277 * (-947);
        int i279 = i3 * 949;
        int i280 = (i278 ^ i279) + ((i278 & i279) << 1);
        int i281 = ~i277;
        int i282 = ~i3;
        int i283 = ~((i282 ^ id) | (i282 & id));
        int i284 = i280 + (((i281 & i283) | (i281 ^ i283)) * (-948));
        int i285 = ~i277;
        int i286 = (i285 & i282) | (i285 ^ i282);
        int i287 = ~id;
        int i288 = ((i284 - (~((~((i287 & i286) | (i286 ^ i287))) * (-948)))) - 1) + (((i277 ^ i282) | (i282 & i277)) * 948);
        int i289 = i288 << 13;
        int i290 = (i289 | i288) & (~(i288 & i289));
        int i291 = i290 >>> 17;
        int i292 = (i290 | i291) & (~(i290 & i291));
        ((int[]) objArr33[3])[0] = i292 ^ (i292 << 5);
        return objArr33;
    }

    static void init$0() {
        $$a = new byte[]{39, 58, 106, -76};
        $$b = 142;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0019  */
    private static void j(int[] iArr, boolean z, String str, Object[] objArr) throws Throwable {
        long j;
        int i2;
        String str2 = str;
        int i3 = $11 + 69;
        $10 = i3 % 128;
        int i4 = 0;
        Object bytes = str2;
        if (i3 % 2 != 0) {
            int i5 = 41 / 0;
            if (str2 != null) {
                bytes = str2;
                bytes = str2.getBytes("ISO-8859-1");
            }
        } else if (str2 != null) {
            bytes = str2;
            bytes = str2.getBytes("ISO-8859-1");
        }
        bytes = str2;
        byte[] bArr = (byte[]) bytes;
        s sVar = new s();
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        char[] cArr = d;
        Class cls = Integer.TYPE;
        if (cArr != null) {
            int length = cArr.length;
            j = 0;
            char[] cArr2 = new char[length];
            int i14 = 0;
            while (i14 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr[i14])};
                    Object objE = e.e(150973853);
                    if (objE == null) {
                        byte b2 = (byte) i4;
                        byte b3 = b2;
                        objE = e.a(1934 - View.getDefaultSize(i4, i4), 20 - (ViewConfiguration.getPressedStateDuration() >> 16), (char) ExpandableListView.getPackedPositionType(0L), -1365535612, false, $$c(b2, b3, b3), new Class[]{cls});
                    }
                    cArr2[i14] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i14++;
                    bArr = bArr;
                    i4 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            cArr = cArr2;
        } else {
            j = 0;
        }
        byte[] bArr2 = bArr;
        char[] cArr3 = new char[i11];
        System.arraycopy(cArr, i10, cArr3, 0, i11);
        if (bArr2 != null) {
            char[] cArr4 = new char[i11];
            sVar.e = 0;
            char c2 = 0;
            while (true) {
                int i15 = sVar.e;
                if (i15 >= i11) {
                    break;
                }
                if (bArr2[i15] == 1) {
                    Object[] objArr3 = {Integer.valueOf(cArr3[i15]), Integer.valueOf(c2)};
                    Object objE2 = e.e(-755456832);
                    if (objE2 == null) {
                        byte b4 = (byte) 0;
                        byte b5 = b4;
                        objE2 = e.a(KeyEvent.getDeadChar(0, 0) + 1659, 20 - (SystemClock.elapsedRealtimeNanos() > j ? 1 : (SystemClock.elapsedRealtimeNanos() == j ? 0 : -1)), (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), 1956421081, false, $$c(b4, b5, (byte) (b5 + 2)), new Class[]{cls, cls});
                    }
                    cArr4[i15] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                } else {
                    Object[] objArr4 = {Integer.valueOf(cArr3[i15]), Integer.valueOf(c2)};
                    Object objE3 = e.e(511204739);
                    if (objE3 == null) {
                        byte b10 = (byte) 0;
                        byte b11 = b10;
                        objE3 = e.a(1621 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), 18 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), (char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) - 1), -1206098790, false, $$c(b10, b11, (byte) (b11 + 3)), new Class[]{cls, cls});
                    }
                    cArr4[i15] = ((Character) ((Method) objE3).invoke(null, objArr4)).charValue();
                }
                c2 = cArr4[sVar.e];
                Object[] objArr5 = {sVar, sVar};
                Object objE4 = e.e(-258857249);
                if (objE4 == null) {
                    objE4 = e.a(420 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0), 55 - (ViewConfiguration.getTapTimeout() >> 16), (char) (Process.myPid() >> 22), 1458970566, false, "w", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
            }
            cArr3 = cArr4;
        }
        if (i13 > 0) {
            char[] cArr5 = new char[i11];
            i2 = 0;
            System.arraycopy(cArr3, 0, cArr5, 0, i11);
            int i16 = i11 - i13;
            System.arraycopy(cArr5, 0, cArr3, i16, i13);
            System.arraycopy(cArr5, i13, cArr3, 0, i16);
        } else {
            i2 = 0;
        }
        if (z) {
            char[] cArr6 = new char[i11];
            sVar.e = i2;
            while (true) {
                int i17 = sVar.e;
                if (i17 >= i11) {
                    break;
                }
                $10 = ($11 + 23) % 128;
                cArr6[i17] = cArr3[(i11 - i17) - 1];
                sVar.e = i17 + 1;
            }
            cArr3 = cArr6;
        }
        if (i12 > 0) {
            sVar.e = 0;
            while (true) {
                int i18 = sVar.e;
                if (i18 >= i11) {
                    break;
                }
                $11 = ($10 + 117) % 128;
                cArr3[i18] = (char) (cArr3[i18] - iArr[2]);
                sVar.e = i18 + 1;
            }
        }
        objArr[0] = new String(cArr3);
    }

    /* JADX WARN: Code duplicated, block: B:72:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:73:0x02ce  */
    private static void k(int i2, short s, int i3, byte b2, int i4, Object[] objArr) throws Throwable {
        boolean z;
        int i5;
        long j;
        int i10;
        int i11;
        int i12;
        l lVar = new l();
        StringBuilder sb = new StringBuilder();
        int i13 = 2;
        try {
            int i14 = 1;
            Object[] objArr2 = {Integer.valueOf(i4), Integer.valueOf(b)};
            int i15 = 0;
            Object objE = e.e(1036609180);
            int i16 = 16777235;
            Class cls = Integer.TYPE;
            if (objE == null) {
                byte b3 = (byte) 0;
                byte b4 = b3;
                objE = e.a((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 1142, Color.rgb(0, 0, 0) + 16777235, (char) View.resolveSizeAndState(0, 0, 0), -1683136635, false, $$c(b3, b4, (byte) (b4 | 20)), new Class[]{cls, cls});
            }
            int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
            if (iIntValue == -1) {
                $10 = ($11 + 37) % 128;
                z = true;
            } else {
                z = false;
            }
            if (z) {
                byte[] bArr = e;
                if (bArr != null) {
                    int length = bArr.length;
                    byte[] bArr2 = new byte[length];
                    int i17 = 0;
                    while (i17 < length) {
                        int i18 = i16;
                        int i19 = $11 + 91;
                        $10 = i19 % 128;
                        if (i19 % i13 != 0) {
                            Object[] objArr3 = {Integer.valueOf(bArr[i17])};
                            Object objE2 = e.e(-1408393621);
                            if (objE2 == null) {
                                byte b5 = (byte) i15;
                                byte b10 = b5;
                                objE2 = e.a(1347 - ((byte) KeyEvent.getModifierMetaStateMask()), 19 - Color.alpha(i15), (char) (40573 - (ExpandableListView.getPackedPositionForChild(i15, i15) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(i15, i15) == 0L ? 0 : -1))), 174696306, false, $$c(b5, b10, (byte) (b10 | 19)), new Class[]{cls});
                            }
                            bArr2[i17] = ((Byte) ((Method) objE2).invoke(null, objArr3)).byteValue();
                        } else {
                            i14 = i14;
                            Object[] objArr4 = {Integer.valueOf(bArr[i17])};
                            Object objE3 = e.e(-1408393621);
                            if (objE3 == null) {
                                byte b11 = (byte) 0;
                                byte b12 = b11;
                                objE3 = e.a((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 1347, Color.rgb(0, 0, 0) + i18, (char) (40574 - KeyEvent.normalizeMetaState(0)), 174696306, false, $$c(b11, b12, (byte) (b12 | 19)), new Class[]{cls});
                            }
                            bArr2[i17] = ((Byte) ((Method) objE3).invoke(null, objArr4)).byteValue();
                            i17++;
                        }
                        i14 = i14;
                        i16 = i18;
                        i13 = 2;
                        i15 = 0;
                    }
                    bArr = bArr2;
                }
                i5 = i14;
                j = -4629929882874451924L;
                if (bArr != null) {
                    byte[] bArr3 = e;
                    Object[] objArr5 = new Object[2];
                    objArr5[i5] = Integer.valueOf(c);
                    objArr5[0] = Integer.valueOf(i2);
                    Object objE4 = e.e(1036609180);
                    if (objE4 == null) {
                        byte b13 = (byte) 0;
                        byte b14 = b13;
                        objE4 = e.a(1142 - ((Process.getThreadPriority(0) + 20) >> 6), 19 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), (char) KeyEvent.normalizeMetaState(0), -1683136635, false, $$c(b13, b14, (byte) (b14 | 20)), new Class[]{cls, cls});
                    }
                    iIntValue = (byte) (((byte) (((long) bArr3[((Integer) ((Method) objE4).invoke(null, objArr5)).intValue()]) ^ (-4629929882874451924L))) + ((int) (((long) b) ^ (-4629929882874451924L))));
                } else {
                    iIntValue = (short) (((short) (((long) i[i2 + ((int) (((long) c) ^ (-4629929882874451924L)))]) ^ (-4629929882874451924L))) + ((int) (((long) b) ^ (-4629929882874451924L))));
                }
            } else {
                i5 = 1;
                j = -4629929882874451924L;
            }
            if (iIntValue > 0) {
                int i20 = ((i2 + iIntValue) - 2) + ((int) (((long) c) ^ j));
                if (z) {
                    $10 = ($11 + 3) % 128;
                    i10 = i5;
                } else {
                    i10 = 0;
                }
                lVar.c = i20 + i10;
                int i21 = a;
                Object[] objArr6 = new Object[4];
                objArr6[3] = sb;
                objArr6[2] = Integer.valueOf(i21);
                objArr6[i5] = Integer.valueOf(i3);
                objArr6[0] = lVar;
                Object objE5 = e.e(-1850415226);
                if (objE5 == null) {
                    byte b15 = (byte) 0;
                    byte b16 = b15;
                    objE5 = e.a(2158 - View.MeasureSpec.getMode(0), 20 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), (char) ((ViewConfiguration.getJumpTapTimeout() >> 16) + 9700), 936435359, false, $$c(b15, b16, (byte) (b16 | 22)), new Class[]{Object.class, cls, cls, Object.class});
                }
                ((StringBuilder) ((Method) objE5).invoke(null, objArr6)).append(lVar.b);
                lVar.a = lVar.b;
                byte[] bArr4 = e;
                if (bArr4 != null) {
                    $11 = ($10 + 123) % 128;
                    int length2 = bArr4.length;
                    byte[] bArr5 = new byte[length2];
                    for (int i22 = 0; i22 < length2; i22++) {
                        $10 = ($11 + 35) % 128;
                        bArr5[i22] = (byte) (((long) bArr4[i22]) ^ j);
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
                    int i23 = $11 + 67;
                    $10 = i23 % 128;
                    if (i23 % 2 != 0) {
                        int i24 = 88 / 0;
                        if (i12 != 0) {
                            byte[] bArr6 = e;
                            int i25 = lVar.c;
                            lVar.c = i25 - 1;
                            lVar.b = (char) (lVar.a + (((byte) (((byte) (((long) bArr6[i25]) ^ j)) + s)) ^ b2));
                        } else {
                            short[] sArr = i;
                            int i26 = lVar.c;
                            lVar.c = i26 - 1;
                            lVar.b = (char) (lVar.a + (((short) (((short) (((long) sArr[i26]) ^ j)) + s)) ^ b2));
                        }
                    } else if (i12 != 0) {
                        byte[] bArr7 = e;
                        int i27 = lVar.c;
                        lVar.c = i27 - 1;
                        lVar.b = (char) (lVar.a + (((byte) (((byte) (((long) bArr7[i27]) ^ j)) + s)) ^ b2));
                    } else {
                        short[] sArr2 = i;
                        int i28 = lVar.c;
                        lVar.c = i28 - 1;
                        lVar.b = (char) (lVar.a + (((short) (((short) (((long) sArr2[i28]) ^ j)) + s)) ^ b2));
                    }
                    sb.append(lVar.b);
                    lVar.a = lVar.b;
                    i11 = lVar.e + 1;
                }
            }
            String string = sb.toString();
            $10 = ($11 + 91) % 128;
            objArr[0] = string;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    @Override // com.assaabloy.seos.access.domain.SymmetricKeysetObject
    protected final List<SymmetricKey> keys(EncryptionAlgorithm encryptionAlgorithm) {
        ArrayList arrayList = new ArrayList();
        if (this.kekEncKey != null) {
            int i2 = f + 61;
            h = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
            if (this.kekMacKey != null) {
                arrayList.add(new SymmetricKeyBc(encryptionAlgorithm, this.kekEncKey));
                arrayList.add(new SymmetricKeyBc(encryptionAlgorithm, this.kekMacKey));
                f = (h + 89) % 128;
            }
        }
        arrayList.add(new SymmetricKeyBc(encryptionAlgorithm, this.encryptionKey));
        arrayList.add(new SymmetricKeyBc(encryptionAlgorithm, this.macKey));
        int i3 = h + 33;
        f = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 8 / 0;
        }
        return arrayList;
    }

    public PlainAuthenticationKeysetObject(KeyNumber keyNumber, AuthenticationKeysetFlags authenticationKeysetFlags, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        super(keyNumber, authenticationKeysetFlags);
        DataValidator.length(bArr, 16, "encryptionKey");
        this.encryptionKey = ArrayUtils.copy(bArr);
        DataValidator.length(bArr2, 16, "macKey");
        this.macKey = ArrayUtils.copy(bArr2);
        if (authenticationKeysetFlags.isStaticKekRequired() && (bArr3 == null || bArr4 == null)) {
            throw new IllegalArgumentException("Static KEK required for key but KEK keys not provided");
        }
        this.kekEncKey = ArrayUtils.copy(bArr3);
        this.kekMacKey = ArrayUtils.copy(bArr4);
    }
}
