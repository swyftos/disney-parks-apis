package com.assaabloy.seos.access.auth;

import android.content.Context;
import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.crypto.EncryptionAlgorithm;
import com.assaabloy.seos.access.crypto.SymmetricKeyBc;
import com.assaabloy.seos.access.crypto.SymmetricKeyPair;
import com.assaabloy.seos.access.domain.KeyNumber;
import com.assaabloy.seos.access.internal.util.ArrayUtils;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.l;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Random;
import java.util.Set;

/* JADX INFO: loaded from: classes13.dex */
public final class PlainPrivacyKeyset implements PrivacyKeyset {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10;
    private static int $11;
    private static short[] a;
    private static int b;
    private static int c;
    private static byte[] d;
    private static int e;
    private static int g;
    private static int h;
    private final byte[] encryptionKey;
    private final byte keyRef;
    private final byte[] macKey;

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x002d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$e(int r6, short r7, int r8) {
        /*
            byte[] r0 = com.assaabloy.seos.access.auth.PlainPrivacyKeyset.$$c
            int r7 = r7 * 3
            int r1 = r7 + 1
            int r6 = 101 - r6
            int r8 = r8 * 3
            int r8 = 3 - r8
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r0
            r4 = r2
            r0 = r8
            goto L2d
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r6
            r1[r3] = r4
            int r8 = r8 + 1
            if (r3 != r7) goto L23
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L23:
            int r3 = r3 + 1
            r4 = r0[r8]
            r5 = r8
            r8 = r6
            r6 = r4
            r4 = r3
            r3 = r0
            r0 = r5
        L2d:
            int r6 = r6 + r8
            r8 = r0
            r0 = r3
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.auth.PlainPrivacyKeyset.$$e(int, short, int):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        g = 0;
        h = 1;
        e = -965239270;
        b = 1280141329;
        c = -428954659;
        d = new byte[]{-48, 63, -35, 42, -45, 0, 57, -106, 42, 37, -35, 42, -45, 32, 25, SeosApduFactory.INS_FS_OPS, -41, -42, -47, 34, -38, 33, 37, -44, 9, -9, -45, 42, -39, 63, -46, -42, -47, -48, 44, 3, -31, 35, -46, 37, -44, 9, -9, -45, 42, -39, 63, -46, -42, -47, -48, 44, 3, 63, SeosApduFactory.INS_REMOVE, -47, 110, -106, 42, 37, -35, 42, -45, 32, 25, SeosApduFactory.INS_FS_OPS, -41, -42, -47, 34, -38, 33, 32, 42, -39, 42, -35, 104, -27, -43, 38, 45, -42, 44, -34, 63, -47, 45, 27, -27, -43, -45, 44, 17, -105, 39, -41, 41, 22, -32, -61, 35, 26, -43, 38, 45, -42, 44, -34, 63, -47, 45, 26, -109, -47, 44, 44, 44, 44, 44, 44, 44};
    }

    public PlainPrivacyKeyset(KeyNumber keyNumber, byte[] bArr, byte[] bArr2) {
        this.keyRef = keyNumber.keyReference(false);
        this.encryptionKey = ArrayUtils.copy(bArr);
        this.macKey = ArrayUtils.copy(bArr2);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:38:0x0635  */
    /* JADX WARN: Code duplicated, block: B:40:0x063b  */
    /* JADX WARN: Code duplicated, block: B:42:0x06bf A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x06c0  */
    public static Object[] d(Context context, int i, int i2, int i3) throws Throwable {
        Object[] objArr;
        Object[] objArr2;
        int i4;
        boolean zEquals;
        if (context == null) {
            int i5 = g;
            h = (((i5 | 23) << 1) - (i5 ^ 23)) % 128;
            Object[] objArr3 = {new int[]{i}, new int[]{i}, null, new int[1]};
            int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
            int i10 = 1438232516 + (((~((-563575943) | iMaxMemory)) | (-164137503)) * (-948)) + ((~((~iMaxMemory) | (-25167879))) * (-948)) + 690262604;
            int i11 = (i10 << 1) - i10;
            int i12 = i11 * (-129);
            int i13 = -(-(i3 * 131));
            int i14 = (i12 ^ i13) + ((i12 & i13) << 1);
            int i15 = ~i3;
            int i16 = (~i) | i15;
            int i17 = (~((i16 & i11) | (i16 ^ i11))) * 130;
            int i18 = (((i14 & i17) + (i17 | i14)) - (~((~((i15 & i11) | (i15 ^ i11))) * (-260)))) - 1;
            int i19 = ~i11;
            int i20 = ~((i19 & i3) | (i19 ^ i3));
            int i21 = (~i3) | i11;
            int i22 = ~((i & i21) | (i21 ^ i));
            int i23 = (i18 - (~(-(-(((i22 & i20) | (i20 ^ i22)) * 130))))) - 1;
            int i24 = i23 << 13;
            int i25 = (i24 & (~i23)) | ((~i24) & i23);
            int i26 = i25 >>> 17;
            int i27 = (i25 | i26) & (~(i25 & i26));
            int i28 = i27 << 5;
            ((int[]) objArr3[3])[0] = (i27 | i28) & (~(i27 & i28));
            return objArr3;
        }
        g = (h + 57) % 128;
        try {
            int scrollBarFadeDuration = 1975847370 - (ViewConfiguration.getScrollBarFadeDuration() >> 16);
            short maximumDrawingCacheSize = (short) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
            int iIndexOf = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING);
            int i29 = (iIndexOf * 659) - 1513560944;
            int i30 = ~((~iIndexOf) | 1440496752);
            int i31 = ((-1440496753) ^ iIndexOf) | ((-1440496753) & iIndexOf);
            int i32 = ~i31;
            int i33 = (i30 ^ i32) | (i32 & i30);
            int i34 = ~((iIndexOf ^ i) | (iIndexOf & i));
            int i35 = ((i33 ^ i34) | (i33 & i34)) * (-658);
            int i36 = ((i29 | i35) << 1) - (i35 ^ i29);
            int i37 = (~(((-1440496753) ^ iIndexOf) | ((-1440496753) & iIndexOf))) * 658;
            int i38 = ((i36 | i37) << 1) - (i36 ^ i37);
            int i39 = -(-(((~i31) | i34) * 658));
            int i40 = ((i38 | i39) << 1) - (i39 ^ i38);
            byte b2 = (byte) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
            int i41 = -(ViewConfiguration.getDoubleTapTimeout() >> 16);
            int i42 = i41 * (-380);
            int i43 = ((i42 | (-14516)) << 1) - (i42 ^ (-14516));
            int i44 = (i ^ (-38)) | (i & (-38));
            int i45 = ~i41;
            int i46 = i43 + (((i44 ^ i45) | (i44 & i45)) * (-381));
            int i47 = ~((i45 ^ 37) | (i45 & 37));
            int i48 = ~i;
            int i49 = ~(i48 | (-38));
            int i50 = (i47 ^ i49) | (i49 & i47);
            int i51 = ~((i41 & (-38)) | (i41 ^ (-38)));
            int i52 = i46 + (((i51 & i50) | (i50 ^ i51)) * 381);
            int i53 = (~((i45 & (-38)) | (i45 ^ (-38)))) * 381;
            int i54 = (i52 & i53) + (i53 | i52);
            Object[] objArr4 = new Object[1];
            f(scrollBarFadeDuration, maximumDrawingCacheSize, i40, b2, i54, objArr4);
            Class<?> cls = Class.forName((String) objArr4[0]);
            int i55 = (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1));
            int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
            int i56 = (i55 * (-159)) - 627122561;
            int i57 = ~i55;
            int i58 = ((i57 & 1975847391) | (i57 ^ 1975847391)) * 160;
            int i59 = ((i56 | i58) << 1) - (i56 ^ i58);
            int i60 = ~startElapsedRealtime;
            int i61 = ~((i60 & i55) | (i60 ^ i55));
            int i62 = ~((i55 ^ 1975847391) | (1975847391 & i55));
            int i63 = -(-(((i61 & i62) | (i61 ^ i62)) * (-160)));
            int i64 = ((i59 | i63) << 1) - (i63 ^ i59);
            int i65 = ~startElapsedRealtime;
            int i66 = ~((i65 & (-1975847392)) | ((-1975847392) ^ i65));
            int i67 = ((i55 & i66) | (i55 ^ i66)) * 160;
            int i68 = (i64 ^ i67) + ((i67 & i64) << 1);
            short s = (short) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1));
            int trimmedLength = TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING);
            int iActiveCount = Thread.activeCount();
            int i69 = trimmedLength * 495;
            int i70 = ((i69 | (-1495297854)) << 1) - (i69 ^ (-1495297854));
            int i71 = ((trimmedLength ^ (-1440496759)) | (trimmedLength & (-1440496759))) * (-988);
            int i72 = (i70 & i71) + (i71 | i70);
            int i73 = ~trimmedLength;
            int i74 = (i73 ^ 1440496758) | (i73 & 1440496758);
            int i75 = ~iActiveCount;
            int i76 = -(-(((i74 ^ i75) | (i74 & i75)) * 494));
            int i77 = ((i72 | i76) << 1) - (i76 ^ i72);
            int i78 = ~((i73 ^ (-1440496759)) | (i73 & (-1440496759)));
            int i79 = ~((i75 & 1440496758) | (i75 ^ 1440496758));
            int i80 = (i79 & i78) | (i78 ^ i79);
            int i81 = ~((trimmedLength & 1440496758) | (trimmedLength ^ 1440496758));
            int i82 = i77 + (((i81 & i80) | (i80 ^ i81)) * 494);
            byte doubleTapTimeout = (byte) (ViewConfiguration.getDoubleTapTimeout() >> 16);
            int i83 = -View.MeasureSpec.makeMeasureSpec(0, 0);
            int i84 = (i83 ^ (-43)) + ((i83 & (-43)) << 1);
            Object[] objArr5 = new Object[1];
            f(i68, s, i82, doubleTapTimeout, i84, objArr5);
            Object objInvoke = cls.getMethod((String) objArr5[0], null).invoke(context, null);
            int iMyTid = 1975847409 - (Process.myTid() >> 22);
            short offsetBefore = (short) TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
            int i85 = -TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
            int i86 = ~i85;
            int i87 = ~((1440496752 & i86) | (i86 ^ 1440496752));
            int i88 = ~((i86 & i) | (i86 ^ i));
            int i89 = (((i85 * 567) - 2131845936) - (~(-(-(((i88 & i87) | (i87 ^ i88)) * (-566)))))) - 1;
            int i90 = -(-((~(((-1440496753) ^ i85) | ((-1440496753) & i85))) * 566));
            int i91 = ~i85;
            int i92 = (i91 & (-1440496753)) | (i91 ^ (-1440496753));
            int i93 = (((i89 ^ i90) + ((i89 & i90) << 1)) - (~(-(-((~((i92 & i) | (i92 ^ i))) * 566))))) - 1;
            byte trimmedLength2 = (byte) TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING);
            int i94 = -TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
            int iNextInt = new Random().nextInt();
            int i95 = i94 * (-159);
            int i96 = (i95 ^ 4293) + ((i95 & 4293) << 1);
            int i97 = ~i94;
            int i98 = -(-(((i97 & (-27)) | (i97 ^ (-27))) * 160));
            int i99 = (i96 ^ i98) + ((i98 & i96) << 1);
            int i100 = ~iNextInt;
            int i101 = -(-(((~((i100 ^ i94) | (i100 & i94))) | (~((i94 ^ (-27)) | (i94 & (-27))))) * (-160)));
            int i102 = ((i99 | i101) << 1) - (i101 ^ i99);
            int i103 = ~((i100 & 26) | (26 ^ i100));
            int i104 = ((i94 & i103) | (i94 ^ i103)) * 160;
            int i105 = ((i102 | i104) << 1) - (i104 ^ i102);
            Object[] objArr6 = new Object[1];
            f(iMyTid, offsetBefore, i93, trimmedLength2, i105, objArr6);
            Class<?> cls2 = Class.forName((String) objArr6[0]);
            int i106 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
            short s2 = (short) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1));
            int i107 = -(-KeyEvent.getDeadChar(0, 0));
            byte bGreen = (byte) Color.green(0);
            int i108 = -TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0);
            int startUptimeMillis = (int) Process.getStartUptimeMillis();
            int i109 = i108 * 714;
            int i110 = (i109 ^ 40584) + ((i109 & 40584) << 1);
            int i111 = ~((~i108) | (~startUptimeMillis));
            int i112 = ~i108;
            int i113 = ~((i112 ^ (-57)) | (i112 & (-57)));
            int i114 = (i111 ^ i113) | (i111 & i113);
            int i115 = ~((56 ^ i108) | (56 & i108) | startUptimeMillis);
            int i116 = -(-(((i114 ^ i115) | (i114 & i115)) * (-713)));
            int i117 = 56 | i108;
            int i118 = (i110 & i116) + (i110 | i116) + ((~((i117 & startUptimeMillis) | (i117 ^ startUptimeMillis))) * 1426);
            int i119 = ~startUptimeMillis;
            int i120 = -(-((~((56 & i119) | (56 ^ i119))) * 713));
            Object[] objArr7 = new Object[1];
            f(((i106 | 1975847442) << 1) - (1975847442 ^ i106), s2, (i107 ^ 1440496757) + ((i107 & 1440496757) << 1), bGreen, ((i118 | i120) << 1) - (i120 ^ i118), objArr7);
            if ((cls2.getField((String) objArr7[0]).getInt(objInvoke) & 2) != 0) {
                int i121 = h;
                int i122 = (i121 & 49) + (i121 | 49);
                g = i122 % 128;
                if (i122 % 2 != 0) {
                    objArr = new Object[]{new int[]{i}, new int[]{i}, null, new int[1]};
                    int i123 = 1489665463 + (((~((-739445770) | i48)) | (-11732325)) * (-602)) + (((~((-739445770) | i)) | 738199561 | (~((-10486117) | i48))) * (-301)) + ((~(i48 | (-11732325))) * 301);
                    int iMaxMemory2 = (int) Runtime.getRuntime().maxMemory();
                    int i124 = ~iMaxMemory2;
                    int i125 = (i123 * 53) + ((~((i124 ^ i123) | (i124 & i123))) * 52);
                    int i126 = ~i123;
                    int i127 = ~((i126 & i124) | (i126 ^ i124));
                    int i128 = ~(~i123);
                    int i129 = (i127 & i128) | (i127 ^ i128);
                    int i130 = ~(~iMaxMemory2);
                    int i131 = -(-(((i130 & i129) | (i129 ^ i130)) * (-52)));
                    int i132 = ((i125 | i131) << 1) - (i131 ^ i125);
                    int i133 = ~(((-1) ^ i124) | i124);
                    int i134 = ~(((-1) ^ i123) | i123);
                    int i135 = (i3 - (~(i132 + (((i134 & i133) | (i133 ^ i134)) * 52)))) - 1;
                    int i136 = i135 << 13;
                    int i137 = (i135 | i136) & (~(i135 & i136));
                    int i138 = i137 ^ (i137 >>> 17);
                    int i139 = i138 << 5;
                    ((int[]) objArr[3])[0] = (i138 | i139) & (~(i138 & i139));
                    g = (h + 9) % 128;
                } else {
                    objArr = new Object[]{new int[]{i}, new int[]{i ^ 1}, null, new int[1]};
                    int startElapsedRealtime2 = (int) Process.getStartElapsedRealtime();
                    int i140 = ~startElapsedRealtime2;
                    int i141 = 1411047844 + (((~((-337657929) | i140)) | (~((-459285) | startElapsedRealtime2)) | (~((-51938305) | startElapsedRealtime2))) * 765) + (((~((-338117213) | i140)) | 337657928) * 1530) + (((~(startElapsedRealtime2 | (-338117213))) | (~(i140 | (-51938305)))) * 765) + 16;
                    int i142 = ((i141 * (-721)) - (~(-(-(i3 * (-721)))))) - 1;
                    int i143 = ~i141;
                    int i144 = ~i3;
                    int i145 = ~((i144 & i143) | (i143 ^ i144));
                    int i146 = (i145 & i48) | (i48 ^ i145);
                    int i147 = ~((i141 ^ i3) | (i141 & i3));
                    int i148 = -(-(((i146 & i147) | (i146 ^ i147)) * 1444));
                    int i149 = (i142 & i148) + (i142 | i148);
                    int i150 = ~((i141 ^ i) | (i141 & i));
                    int i151 = (i150 & i147) | (i147 ^ i150);
                    int i152 = ~((i3 ^ i) | (i3 & i));
                    int i153 = -(-(((i151 & i152) | (i151 ^ i152)) * (-1444)));
                    int i154 = (i149 & i153) + (i153 | i149);
                    int i155 = ~((i143 ^ i3) | (i143 & i3));
                    int i156 = ~((~i3) | i141);
                    int i157 = ((i155 & i156) | (i155 ^ i156)) * 722;
                    int i158 = (i154 ^ i157) + ((i157 & i154) << 1);
                    int i159 = i158 << 13;
                    int i160 = (i159 & (~i158)) | ((~i159) & i158);
                    int i161 = i160 ^ (i160 >>> 17);
                    ((int[]) objArr[3])[0] = i161 ^ (i161 << 5);
                }
            } else {
                objArr = new Object[]{new int[]{i}, new int[]{i}, null, new int[1]};
                int i1210 = 1489665463 + (((~((-739445770) | i48)) | (-11732325)) * (-602)) + (((~((-739445770) | i)) | 738199561 | (~((-10486117) | i48))) * (-301)) + ((~(i48 | (-11732325))) * 301);
                int iMaxMemory3 = (int) Runtime.getRuntime().maxMemory();
                int i1211 = ~iMaxMemory3;
                int i1212 = (i1210 * 53) + ((~((i1211 ^ i1210) | (i1211 & i1210))) * 52);
                int i1213 = ~i1210;
                int i1214 = ~((i1213 & i1211) | (i1213 ^ i1211));
                int i1215 = ~(~i1210);
                int i1216 = (i1214 & i1215) | (i1214 ^ i1215);
                int i1310 = ~(~iMaxMemory3);
                int i1311 = -(-(((i1310 & i1216) | (i1216 ^ i1310)) * (-52)));
                int i1312 = ((i1212 | i1311) << 1) - (i1311 ^ i1212);
                int i1313 = ~(((-1) ^ i1211) | i1211);
                int i1314 = ~(((-1) ^ i1210) | i1210);
                int i1315 = (i3 - (~(i1312 + (((i1314 & i1313) | (i1313 ^ i1314)) * 52)))) - 1;
                int i1316 = i1315 << 13;
                int i1317 = (i1315 | i1316) & (~(i1315 & i1316));
                int i1318 = i1317 ^ (i1317 >>> 17);
                int i1319 = i1318 << 5;
                ((int[]) objArr[3])[0] = (i1318 | i1319) & (~(i1318 & i1319));
                g = (h + 9) % 128;
            }
            if (((int[]) objArr[1])[0] != i) {
                int i162 = h + 63;
                g = i162 % 128;
                if (i162 % 2 == 0) {
                    return objArr;
                }
                throw null;
            }
            try {
                Object objE = e.e(1423865670);
                if (objE == null) {
                    int iIndexOf2 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 1796;
                    int touchSlop = (ViewConfiguration.getTouchSlop() >> 8) + 20;
                    char minimumFlingVelocity = (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16);
                    byte b3 = (byte) ($$b & 7);
                    byte b4 = (byte) (b3 - 1);
                    Object[] objArr8 = new Object[1];
                    i(b3, b4, b4, objArr8);
                    objE = e.a(iIndexOf2, touchSlop, minimumFlingVelocity, -222671265, false, (String) objArr8[0], new Class[0]);
                }
                Set set = (Set) ((Method) objE).invoke(null, null);
                Object objE2 = e.e(-1759989526);
                if (objE2 == null) {
                    int iLastIndexOf = 1795 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0);
                    int iIndexOf3 = 19 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0);
                    char capsMode = (char) TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                    byte b5 = (byte) 0;
                    byte b10 = b5;
                    Object[] objArr9 = new Object[1];
                    i(b5, b10, b10, objArr9);
                    objE2 = e.a(iLastIndexOf, iIndexOf3, capsMode, 830245363, false, (String) objArr9[0], null);
                }
                if (!set.contains(((Field) objE2).get(null))) {
                    Object objE3 = e.e(-1758142484);
                    if (objE3 == null) {
                        int i163 = (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 1797;
                        int iBlue = Color.blue(0) + 20;
                        char doubleTapTimeout2 = (char) (ViewConfiguration.getDoubleTapTimeout() >> 16);
                        byte b11 = (byte) 2;
                        byte b12 = (byte) (b11 - 2);
                        Object[] objArr10 = new Object[1];
                        i(b11, b12, b12, objArr10);
                        objE3 = e.a(i163, iBlue, doubleTapTimeout2, 827385589, false, (String) objArr10[0], null);
                    }
                    if (set.contains(((Field) objE3).get(null))) {
                        if (Build.VERSION.SDK_INT == 30) {
                            h = (g + 85) % 128;
                            objArr2 = new Object[]{new int[]{i}, new int[]{i}, null, new int[1]};
                            int iMyUid = Process.myUid();
                            int i164 = ~iMyUid;
                            int i165 = 715161406 + ((735473739 | i164) * (-757)) + ((~(737573359 | iMyUid)) * 1514) + (((~(iMyUid | (-2099621))) | (~(i164 | 7760294)) | 729813065) * 757);
                            int i166 = (i165 << 1) - i165;
                            int i167 = (i3 & i166) + (i166 | i3);
                            int i168 = i167 << 13;
                            int i169 = (i168 & (~i167)) | ((~i168) & i167);
                            int i170 = i169 >>> 17;
                            int i171 = ((~i169) & i170) | ((~i170) & i169);
                            ((int[]) objArr2[3])[0] = i171 ^ (i171 << 5);
                            int i172 = h;
                            i4 = (i172 ^ 53) + ((i172 & 53) << 1);
                            g = i4 % 128;
                            if (i4 % 2 == 0) {
                                return objArr2;
                            }
                            throw null;
                        }
                    }
                } else if (Build.VERSION.SDK_INT == 30) {
                    h = (g + 85) % 128;
                    objArr2 = new Object[]{new int[]{i}, new int[]{i}, null, new int[1]};
                    int iMyUid2 = Process.myUid();
                    int i1610 = ~iMyUid2;
                    int i1611 = 715161406 + ((735473739 | i1610) * (-757)) + ((~(737573359 | iMyUid2)) * 1514) + (((~(iMyUid2 | (-2099621))) | (~(i1610 | 7760294)) | 729813065) * 757);
                    int i1612 = (i1611 << 1) - i1611;
                    int i1613 = (i3 & i1612) + (i1612 | i3);
                    int i1614 = i1613 << 13;
                    int i1615 = (i1614 & (~i1613)) | ((~i1614) & i1613);
                    int i173 = i1615 >>> 17;
                    int i174 = ((~i1615) & i173) | ((~i173) & i1615);
                    ((int[]) objArr2[3])[0] = i174 ^ (i174 << 5);
                    int i175 = h;
                    i4 = (i175 ^ 53) + ((i175 & 53) << 1);
                    g = i4 % 128;
                    if (i4 % 2 == 0) {
                        return objArr2;
                    }
                    throw null;
                }
                if ((i2 & 32) == 0) {
                    try {
                        if (Build.VERSION.SDK_INT > 33) {
                            g = (h + 111) % 128;
                            int i176 = -(-Color.argb(0, 0, 0, 0));
                            int i177 = (i176 & 1975847446) + (i176 | 1975847446);
                            int i178 = -(ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                            int i179 = i178 * (-167);
                            int i180 = (i179 & (-167)) + (i179 | (-167));
                            int i181 = ~i178;
                            int i182 = ~((i181 & (-2)) | (i181 ^ (-2)));
                            int i183 = ~(((-2) & i) | ((-2) ^ i));
                            int i184 = -(-(((i182 & i183) | (i182 ^ i183)) * 336));
                            int i185 = (i180 & i184) + (i184 | i180);
                            int i186 = ~((i178 ^ 1) | (i178 & 1));
                            int i187 = ~((i178 ^ i) | (i178 & i));
                            int i188 = -(-(((i186 & i187) | (i186 ^ i187)) * (-168)));
                            int i189 = (i185 & i188) + (i188 | i185);
                            int i190 = ~(i178 | i48);
                            int i191 = -(-(((i190 & (-2)) | ((-2) ^ i190)) * 168));
                            short s3 = (short) ((i189 ^ i191) + ((i191 & i189) << 1));
                            int i192 = -View.MeasureSpec.makeMeasureSpec(0, 0);
                            int i193 = ~((-1440496703) | i192);
                            int i194 = ~((~i) | 1440496702);
                            int i195 = (((i192 * (-1939)) - 1437040854) - (~(((i193 & i194) | (i193 ^ i194)) * (-970)))) - 1;
                            int i196 = ~i192;
                            int i197 = (~((i196 ^ 1440496702) | (i196 & 1440496702))) * 1940;
                            int i198 = (i195 ^ i197) + ((i195 & i197) << 1);
                            int i199 = ~((i196 & (-1440496703)) | (i196 ^ (-1440496703)));
                            int i200 = ~((i48 ^ 1440496702) | (i48 & 1440496702));
                            int i201 = -(-(((i199 & i200) | (i199 ^ i200)) * 970));
                            int i202 = (i198 & i201) + (i201 | i198);
                            byte deadChar = (byte) KeyEvent.getDeadChar(0, 0);
                            int i203 = (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1));
                            int i204 = (i203 ^ (-34)) + ((i203 & (-34)) << 1);
                            Object[] objArr11 = new Object[1];
                            f(i177, s3, i202, deadChar, i204, objArr11);
                            try {
                                Object[] objArr12 = {(String) objArr11[0]};
                                Object objE4 = e.e(773850162);
                                if (objE4 == null) {
                                    int iIndexOf4 = 2099 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING);
                                    int i205 = 20 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1));
                                    char cRed = (char) (Color.red(0) + 60986);
                                    byte b13 = (byte) ($$b & 7);
                                    byte b14 = (byte) (b13 - 1);
                                    Object[] objArr13 = new Object[1];
                                    i(b13, b14, b14, objArr13);
                                    objE4 = e.a(iIndexOf4, i205, cRed, -2008793813, false, (String) objArr13[0], new Class[]{String.class});
                                }
                                long jLongValue = ((Long) ((Method) objE4).invoke(null, objArr12)).longValue();
                                long j = 725363169;
                                long j2 = (((long) (-1335)) * j) + (((long) (-667)) * jLongValue);
                                long j3 = -1;
                                long j4 = jLongValue ^ j3;
                                long jNextInt = new Random().nextInt();
                                long j5 = j | jNextInt;
                                long j10 = (((long) (-668)) * (j4 | (j5 ^ j3))) + j2 + (((long) 1336) * (j | ((jNextInt | j4) ^ j3))) + (((long) 668) * (j5 | j4)) + ((long) 183171279);
                                int iMaxMemory4 = (int) Runtime.getRuntime().maxMemory();
                                int i206 = ((int) (j10 >> 32)) & (525899906 + (((~((-178409506) | iMaxMemory4)) | 1615635916) * (-756)) + (((~iMaxMemory4) | (-178409506)) * 756));
                                int i207 = (int) j10;
                                int iUptimeMillis = (int) SystemClock.uptimeMillis();
                                int i208 = i207 & (((((~((-1593864371) | iUptimeMillis)) | 156637960) * 56) - 1753005875) + (((~((~iUptimeMillis) | 156637960)) | (-1593864371)) * 56));
                                if (((i206 & i208) | (i206 ^ i208)) == 1) {
                                    int i209 = g;
                                    h = ((i209 & 9) + (i209 | 9)) % 128;
                                    zEquals = true;
                                } else {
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
                            int i210 = 1975847474 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                            short minimumFlingVelocity2 = (short) (ViewConfiguration.getMinimumFlingVelocity() >> 16);
                            int i211 = -(ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1));
                            int i212 = (i211 * 677) - 1672710854;
                            int i213 = ((i211 ^ i) | (i211 & i) | (-1440496771)) * (-676);
                            int i214 = (i212 ^ i213) + ((i212 & i213) << 1);
                            int i215 = ~(((-1440496771) ^ i211) | ((-1440496771) & i211));
                            int i216 = ~((~i) | i211);
                            int i217 = i214 + (((i215 & i216) | (i215 ^ i216)) * 676);
                            int i218 = ~i211;
                            int i219 = (~((-1440496771) | i48)) | (~((i218 & (-1440496771)) | (i218 ^ (-1440496771))));
                            int i220 = (i211 & 1440496770) | (i211 ^ 1440496770);
                            int i221 = ~((i220 & i) | (i220 ^ i));
                            int i222 = -(-(((i221 & i219) | (i219 ^ i221)) * 676));
                            int i223 = ((i217 | i222) << 1) - (i222 ^ i217);
                            byte bIndexOf = (byte) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING);
                            int threadPriority = Process.getThreadPriority(0);
                            int i224 = ((threadPriority ^ 20) + ((threadPriority & 20) << 1)) >> 6;
                            int iMyTid2 = Process.myTid();
                            int i225 = (i224 * (-464)) + 44592;
                            int i226 = ~i224;
                            int i227 = ~((iMyTid2 ^ (-48)) | (iMyTid2 & (-48)));
                            int i228 = i225 + (((i227 & i226) | (i226 ^ i227)) * (-465));
                            int i229 = ~((i226 ^ iMyTid2) | (i226 & iMyTid2));
                            int i230 = (i228 - (~(((i229 & (-48)) | (i229 ^ (-48))) * 930))) - 1;
                            int i231 = iMyTid2 | (-48);
                            int i232 = ((i226 & i231) | (i231 ^ i226)) * 465;
                            int i233 = (i230 & i232) + (i232 | i230);
                            Object[] objArr14 = new Object[1];
                            f(i210, minimumFlingVelocity2, i223, bIndexOf, i233, objArr14);
                            try {
                                Object[] objArr15 = {(String) objArr14[0]};
                                Object objE5 = e.e(-1308941490);
                                if (objE5 == null) {
                                    int jumpTapTimeout = 976 - (ViewConfiguration.getJumpTapTimeout() >> 16);
                                    int i234 = 19 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1));
                                    char maximumDrawingCacheSize2 = (char) (8784 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24));
                                    byte b15 = (byte) 0;
                                    byte b16 = b15;
                                    Object[] objArr16 = new Object[1];
                                    i(b15, b16, b16, objArr16);
                                    objE5 = e.a(jumpTapTimeout, i234, maximumDrawingCacheSize2, 396302935, false, (String) objArr16[0], new Class[]{String.class});
                                }
                                Object objInvoke2 = ((Method) objE5).invoke(null, objArr15);
                                int scrollBarSize = ViewConfiguration.getScrollBarSize() >> 8;
                                int startUptimeMillis2 = (int) Process.getStartUptimeMillis();
                                int i235 = (scrollBarSize * 784) - (-1975848268);
                                int i236 = ~scrollBarSize;
                                int i237 = ~startUptimeMillis2;
                                int i238 = -(-((~((i236 & i237) | (i236 ^ i237) | 1975847485)) * (-783)));
                                int i239 = ~scrollBarSize;
                                int i240 = ~((i237 & 1975847485) | (i237 ^ 1975847485));
                                int i241 = (((i235 ^ i238) + ((i235 & i238) << 1)) - (~(((i239 & i240) | (i239 ^ i240)) * 783))) - 1;
                                short s4 = (short) (1 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)));
                                int offsetAfter = TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0);
                                int i242 = (offsetAfter & 1440496704) + (offsetAfter | 1440496704);
                                byte bNormalizeMetaState = (byte) KeyEvent.normalizeMetaState(0);
                                int i243 = -(SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1));
                                int iActiveCount2 = Thread.activeCount();
                                int i244 = ~i243;
                                int i245 = ~iActiveCount2;
                                int i246 = ~((i244 & i245) | (i244 ^ i245));
                                int i247 = ~(58 | iActiveCount2);
                                int i248 = (i243 * (-574)) + 33866 + (((i246 & i247) | (i246 ^ i247)) * 1150);
                                int i249 = ~((58 & iActiveCount2) | (58 ^ iActiveCount2));
                                int i250 = ~((i245 ^ (-59)) | (i245 & (-59)));
                                int i251 = ((i249 & i250) | (i249 ^ i250)) * (-575);
                                int i252 = ((i248 | i251) << 1) - (i248 ^ i251);
                                int i253 = ~i243;
                                int i254 = ((~((i243 & i245) | (i245 ^ i243))) | (~((iActiveCount2 & i253) | (i253 ^ iActiveCount2)))) * 575;
                                int i255 = ((i252 | i254) << 1) - (i254 ^ i252);
                                Object[] objArr17 = new Object[1];
                                f(i241, s4, i242, bNormalizeMetaState, i255, objArr17);
                                zEquals = objInvoke2.equals((String) objArr17[0]);
                                int i256 = g;
                                h = ((i256 & 35) + (i256 | 35)) % 128;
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
                    if (zEquals) {
                        Object[] objArr18 = {new int[]{i}, new int[]{i ^ 10}, null, new int[1]};
                        int i257 = (-1736612596) + (((~(i48 | (-343773522))) | 2097153 | (~((-729810599) | i))) * 717) + (((~((-343773522) | i)) | (~((-729810599) | i48)) | 2097153) * 717);
                        int id = (int) Thread.currentThread().getId();
                        int i258 = i257 * (-448);
                        int i259 = ~(((-17) ^ i257) | ((-17) & i257));
                        int i260 = ~i257;
                        int i261 = (i260 ^ 16) | (i260 & 16);
                        int i262 = ~((i261 & id) | (i261 ^ id));
                        int i263 = ((((7200 | i258) << 1) - (i258 ^ 7200)) - (~(-(-(((i259 & i262) | (i259 ^ i262)) * 449))))) - 1;
                        int i264 = -(-((~((-17) | i257)) * (-1347)));
                        int i265 = ~((-17) | i257);
                        int i266 = ~id;
                        int i267 = (i266 & i260) | (i260 ^ i266);
                        int i268 = ~((i267 & 16) | (i267 ^ 16));
                        int i269 = -(-((((i263 & i264) + (i264 | i263)) - (~(-(-(((i268 & i265) | (i265 ^ i268)) * 449))))) - 1));
                        int i270 = (i3 ^ i269) + ((i3 & i269) << 1);
                        int i271 = i270 << 13;
                        int i272 = (i271 & (~i270)) | ((~i271) & i270);
                        int i273 = i272 ^ (i272 >>> 17);
                        ((int[]) objArr18[3])[0] = i273 ^ (i273 << 5);
                        return objArr18;
                    }
                }
                Object[] objArr19 = {new int[]{i}, new int[]{i}, null, new int[1]};
                int i274 = (-589742204) + (((~(i48 | 969989062)) | 102761505) * (-160)) + ((969989062 | (~(242275617 | i48))) * 160);
                int iMyPid = Process.myPid();
                int i275 = i274 * (-475);
                int i276 = (~((~i274) | iMyPid)) * (-476);
                int i277 = (i275 & i276) + (i275 | i276);
                int i278 = ~i274;
                int i279 = -(-((~(i278 | iMyPid)) * 952));
                int i280 = ~iMyPid;
                int i281 = (i3 - (~(-(-((((i277 | i279) << 1) - (i279 ^ i277)) + ((~((i280 & i278) | (i278 ^ i280))) * 476)))))) - 1;
                int i282 = i281 << 13;
                int i283 = (i281 | i282) & (~(i281 & i282));
                int i284 = i283 >>> 17;
                int i285 = (i283 | i284) & (~(i283 & i284));
                int i286 = i285 << 5;
                ((int[]) objArr19[3])[0] = (i285 | i286) & (~(i285 & i286));
                return objArr19;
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

    /* JADX WARN: Code duplicated, block: B:19:0x008d A[PHI: r5
  0x008d: PHI (r5v22 byte[]) = (r5v8 byte[]), (r5v23 byte[]) binds: [B:21:0x009a, B:17:0x008a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:22:0x009c A[PHI: r5
  0x009c: PHI (r5v9 byte[] A[IMMUTABLE_TYPE]) = (r5v8 byte[]), (r5v23 byte[]) binds: [B:21:0x009a, B:17:0x008a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:24:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:27:0x00ba A[Catch: all -> 0x02be, TryCatch #0 {all -> 0x02be, blocks: (B:3:0x000f, B:6:0x002d, B:8:0x005d, B:34:0x011e, B:36:0x0132, B:37:0x0168, B:43:0x01c1, B:45:0x01e3, B:46:0x0213, B:25:0x00a9, B:27:0x00ba, B:29:0x00f7), top: B:76:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:28:0x00f3  */
    private static void f(int i, short s, int i2, byte b2, int i3, Object[] objArr) throws Throwable {
        int i4;
        long j;
        int length;
        byte[] bArr;
        byte[] bArr2;
        int length2;
        byte[] bArr3;
        int i5;
        int i10;
        int i11;
        Object objE;
        l lVar = new l();
        StringBuilder sb = new StringBuilder();
        try {
            int i12 = 1;
            Object[] objArr2 = {Integer.valueOf(i3), Integer.valueOf(b)};
            int i13 = 0;
            Object objE2 = e.e(1036609180);
            Class cls = Integer.TYPE;
            if (objE2 == null) {
                byte b3 = (byte) 1;
                byte b4 = (byte) (b3 - 1);
                objE2 = e.a((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 1142, TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 19, (char) (ViewConfiguration.getWindowTouchSlop() >> 8), -1683136635, false, $$e(b3, b4, b4), new Class[]{cls, cls});
            }
            int iIntValue = ((Integer) ((Method) objE2).invoke(null, objArr2)).intValue();
            if (iIntValue == -1) {
                $10 = ($11 + 37) % 128;
                i4 = 1;
            } else {
                i4 = 0;
            }
            if (i4 != 0) {
                int i14 = $10 + 87;
                $11 = i14 % 128;
                if (i14 % 2 == 0) {
                    bArr2 = d;
                    int i15 = 65 / 0;
                    if (bArr2 != null) {
                        length2 = bArr2.length;
                        bArr3 = new byte[length2];
                        i5 = 0;
                        j = -4629929882874451924L;
                        while (i5 < length2) {
                            Object[] objArr3 = {Integer.valueOf(bArr2[i5])};
                            objE = e.e(-1408393621);
                            if (objE == null) {
                                byte b5 = (byte) i13;
                                byte b10 = b5;
                                objE = e.a((ExpandableListView.getPackedPositionForChild(i13, i13) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(i13, i13) == 0L ? 0 : -1)) + 1349, 19 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), (char) (40574 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING)), 174696306, false, $$e(b5, b10, b10), new Class[]{cls});
                            }
                            bArr3[i5] = ((Byte) ((Method) objE).invoke(null, objArr3)).byteValue();
                            i5++;
                            i13 = i13;
                            i12 = i12;
                        }
                        i10 = i12;
                        i11 = i13;
                        bArr2 = bArr3;
                    } else {
                        i10 = 1;
                        i11 = 0;
                        j = -4629929882874451924L;
                    }
                } else {
                    bArr2 = d;
                    if (bArr2 != null) {
                        length2 = bArr2.length;
                        bArr3 = new byte[length2];
                        i5 = 0;
                        j = -4629929882874451924L;
                        while (i5 < length2) {
                            Object[] objArr4 = {Integer.valueOf(bArr2[i5])};
                            objE = e.e(-1408393621);
                            if (objE == null) {
                                byte b11 = (byte) i13;
                                byte b12 = b11;
                                objE = e.a((ExpandableListView.getPackedPositionForChild(i13, i13) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(i13, i13) == 0L ? 0 : -1)) + 1349, 19 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), (char) (40574 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING)), 174696306, false, $$e(b11, b12, b12), new Class[]{cls});
                            }
                            bArr3[i5] = ((Byte) ((Method) objE).invoke(null, objArr4)).byteValue();
                            i5++;
                            i13 = i13;
                            i12 = i12;
                        }
                        i10 = i12;
                        i11 = i13;
                        bArr2 = bArr3;
                    } else {
                        i10 = 1;
                        i11 = 0;
                        j = -4629929882874451924L;
                    }
                }
                if (bArr2 != null) {
                    byte[] bArr4 = d;
                    Object[] objArr5 = new Object[2];
                    objArr5[i10] = Integer.valueOf(e);
                    objArr5[i11] = Integer.valueOf(i);
                    Object objE3 = e.e(1036609180);
                    if (objE3 == null) {
                        int i16 = i11;
                        byte b13 = (byte) i10;
                        byte b14 = (byte) (b13 - 1);
                        objE3 = e.a(1142 - KeyEvent.getDeadChar(i16, i16), 19 - (TypedValue.complexToFraction(i16, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(i16, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 1), -1683136635, false, $$e(b13, b14, b14), new Class[]{cls, cls});
                    }
                    iIntValue = (byte) (((byte) (((long) bArr4[((Integer) ((Method) objE3).invoke(null, objArr5)).intValue()]) ^ j)) + ((int) (((long) b) ^ j)));
                } else {
                    iIntValue = (short) (((short) (((long) a[i + ((int) (((long) e) ^ j))]) ^ j)) + ((int) (((long) b) ^ j)));
                }
            } else {
                j = -4629929882874451924L;
            }
            if (iIntValue > 0) {
                $11 = ($10 + 43) % 128;
                lVar.c = ((i + iIntValue) - 2) + ((int) (((long) e) ^ j)) + i4;
                Object[] objArr6 = {lVar, Integer.valueOf(i2), Integer.valueOf(c), sb};
                Object objE4 = e.e(-1850415226);
                if (objE4 == null) {
                    byte b15 = (byte) 3;
                    byte b16 = (byte) (b15 - 3);
                    objE4 = e.a(TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 2158, (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 20, (char) (9700 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0)), 936435359, false, $$e(b15, b16, b16), new Class[]{Object.class, cls, cls, Object.class});
                }
                ((StringBuilder) ((Method) objE4).invoke(null, objArr6)).append(lVar.b);
                lVar.a = lVar.b;
                byte[] bArr5 = d;
                if (bArr5 != null) {
                    int i17 = $10 + 81;
                    $11 = i17 % 128;
                    if (i17 % 2 == 0) {
                        length = bArr5.length;
                        bArr = new byte[length];
                    } else {
                        length = bArr5.length;
                        bArr = new byte[length];
                    }
                    for (int i18 = 0; i18 < length; i18++) {
                        $10 = ($11 + 75) % 128;
                        bArr[i18] = (byte) (((long) bArr5[i18]) ^ j);
                    }
                    bArr5 = bArr;
                }
                boolean z = bArr5 != null;
                lVar.e = 1;
                while (lVar.e < iIntValue) {
                    $11 = ($10 + 71) % 128;
                    if (z) {
                        byte[] bArr6 = d;
                        int i19 = lVar.c;
                        lVar.c = i19 - 1;
                        lVar.b = (char) (lVar.a + (((byte) (((byte) (((long) bArr6[i19]) ^ j)) + s)) ^ b2));
                    } else {
                        short[] sArr = a;
                        int i20 = lVar.c;
                        lVar.c = i20 - 1;
                        lVar.b = (char) (lVar.a + (((short) (((short) (((long) sArr[i20]) ^ j)) + s)) ^ b2));
                    }
                    sb.append(lVar.b);
                    lVar.a = lVar.b;
                    lVar.e++;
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

    /* JADX WARN: Code duplicated, block: B:10:0x0028  */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:11:0x002e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0028
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void i(short r7, int r8, int r9, java.lang.Object[] r10) {
        /*
            byte[] r0 = com.assaabloy.seos.access.auth.PlainPrivacyKeyset.$$a
            int r8 = r8 * 3
            int r8 = 1 - r8
            int r9 = r9 * 3
            int r9 = 3 - r9
            int r7 = r7 + 98
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L16
            r7 = r8
            r3 = r0
            r5 = r2
            r0 = r9
            goto L2e
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r7
            int r5 = r3 + 1
            r1[r3] = r4
            int r9 = r9 + 1
            if (r5 != r8) goto L28
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            r10[r2] = r7
            return
        L28:
            r3 = r0[r9]
            r6 = r0
            r0 = r9
            r9 = r3
            r3 = r6
        L2e:
            int r7 = r7 + r9
            r9 = r0
            r0 = r3
            r3 = r5
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.auth.PlainPrivacyKeyset.i(short, int, int, java.lang.Object[]):void");
    }

    static void init$0() {
        $$a = new byte[]{9, 36, 11, -12};
        $$b = 241;
    }

    static void init$1() {
        $$c = new byte[]{15, 18, 78, -115};
        $$d = 160;
    }

    @Override // com.assaabloy.seos.access.auth.PrivacyKeyset
    public final byte keyReference() {
        int i = g;
        byte b2 = this.keyRef;
        h = (i + 65) % 128;
        return b2;
    }

    @Override // com.assaabloy.seos.access.auth.PrivacyKeyset
    public final SymmetricKeyPair privacyKeys(EncryptionAlgorithm encryptionAlgorithm) {
        SymmetricKeyPair symmetricKeyPair = new SymmetricKeyPair(new SymmetricKeyBc(encryptionAlgorithm, this.encryptionKey), new SymmetricKeyBc(encryptionAlgorithm, this.macKey));
        int i = h + 45;
        g = i % 128;
        if (i % 2 != 0) {
            int i2 = 40 / 0;
        }
        return symmetricKeyPair;
    }
}
