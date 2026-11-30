package com.assaabloy.seos.access.grapefruit;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.domain.AdfDtoEntry;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.o;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Set;

/* JADX INFO: loaded from: classes13.dex */
public class NullSafeSeosDataFilter implements SeosDataFilter {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10;
    private static int $11;
    private static int a;
    private static long c;
    private static int d;
    private static char[] e;

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0024). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0022
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$e(byte r6, int r7, byte r8) {
        /*
            byte[] r0 = com.assaabloy.seos.access.grapefruit.NullSafeSeosDataFilter.$$c
            int r7 = r7 * 2
            int r7 = r7 + 1
            int r8 = r8 * 2
            int r8 = r8 + 4
            int r6 = 111 - r6
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L14
            r3 = r8
            r4 = r2
            goto L24
        L14:
            r3 = r2
        L15:
            int r4 = r3 + 1
            byte r5 = (byte) r6
            r1[r3] = r5
            if (r4 != r7) goto L22
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L22:
            r3 = r0[r8]
        L24:
            int r8 = r8 + 1
            int r6 = r6 + r3
            r3 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.grapefruit.NullSafeSeosDataFilter.$$e(byte, int, byte):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        a = 0;
        d = 1;
        e = new char[]{62626, 47080, 29229, 15742, 63928, 42227, 26425, 8718, 61064, 43457, 21535, 5952, 54170, 40492, 22897, 1510, 49360, 33593, 20087, 2728, 46530, 28690, 13145, 56165, 38946, 24060, 4748, 54886, 35627, 18672, 3464, 49481, 34318, 31684, 14492, 64593, 45549, 30349, 10855, 61236, 44280, 62626, 47080, 29229, 15742, 63928, 42227, 26425, 8718, 61064, 43457, 21535, 5952, 54170, 40492, 22897, 1510, 49379, 33595, 20023, 2717, 46551, 28698, 13121, 65433, 47832, 25887, 8629, 60653, 44832, 27260, 5788, 53750, 39941, 24393, 62629, 47082, 29224, 15723, 63908, 58333, 41170, 25868, 10846, 61129, 46018, 28674, 13688, 63918, 48816, 17196, 'i', 50341, 35095, 19993, 4765, 55239, 37893, 22877, 7562, 41713, 26426, 9342, 59565, 44527, 29281, 13954, 64470, 62641, 47081, 29287, 15720, 63922, 42232, 26408, 8775, 61068, 43471, 21523, 5976, 54170, 53935};
        c = -676348761301665914L;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0526  */
    /* JADX WARN: Code duplicated, block: B:41:0x052c  */
    public static Object[] a(Context context, int i, int i2, int i3) throws Throwable {
        int i4;
        Object[] objArr;
        char c2;
        int i5;
        boolean zEquals;
        if (context == null) {
            int i10 = (a + 121) % 128;
            d = i10;
            int[] iArr = new int[1];
            Object[] objArr2 = {new int[]{i}, new int[]{i}, null, iArr};
            int i11 = ~i;
            int i12 = (((~(247778992 | i11)) | (~(i | 975492437))) * 959) + 1318943965 + (((~(247778992 | i)) | (~(975492437 | i11))) * 959);
            int i13 = ((i12 * (-167)) - (~(i3 * (-167)))) - 1;
            int i14 = ~i12;
            int i15 = ~i3;
            int i16 = ~((i14 & i15) | (i14 ^ i15));
            int i17 = ~i3;
            int i18 = ~(i17 | i);
            int i19 = -(-(((i16 & i18) | (i16 ^ i18)) * 336));
            int i20 = (i13 ^ i19) + ((i13 & i19) << 1);
            int i21 = ~((i3 & i12) | (i12 ^ i3));
            int i22 = ~(i | i12);
            int i23 = -(-(((i22 & i21) | (i21 ^ i22)) * (-168)));
            int i24 = (i20 & i23) + (i23 | i20);
            int i25 = ~((i11 ^ i12) | (i11 & i12));
            int i26 = ((i25 & i17) | (i17 ^ i25)) * 168;
            int i27 = (i24 ^ i26) + ((i26 & i24) << 1);
            int i28 = i27 << 13;
            int i29 = (i28 & (~i27)) | ((~i28) & i27);
            int i30 = i29 >>> 17;
            int i31 = (i29 | i30) & (~(i29 & i30));
            int i32 = i31 << 5;
            iArr[0] = (i31 | i32) & (~(i31 & i32));
            int i33 = ((i10 | 13) << 1) - (i10 ^ 13);
            a = i33 % 128;
            if (i33 % 2 == 0) {
                return objArr2;
            }
            throw null;
        }
        d = (a + 95) % 128;
        try {
            int i34 = (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
            int i35 = -(ViewConfiguration.getLongPressTimeout() >> 16);
            int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
            int i36 = (i35 * (-496)) - 11408;
            int i37 = ~i35;
            int i38 = (~((i37 ^ (-24)) | (i37 & (-24)))) * 497;
            int i39 = ((i36 | i38) << 1) - (i38 ^ i36);
            int i40 = (i37 ^ (-24)) | (i37 & (-24));
            int i41 = ~((i40 & iMaxMemory) | (i40 ^ iMaxMemory));
            int i42 = ~iMaxMemory;
            int i43 = ~(((-24) ^ i42) | ((-24) & i42) | i35);
            int i44 = ((i41 ^ i43) | (i41 & i43)) * 497;
            int i45 = (i39 ^ i44) + ((i39 & i44) << 1);
            int i46 = ~iMaxMemory;
            int i47 = ~((i37 ^ i46) | (i46 & i37));
            int i48 = ~i35;
            int i49 = ~((i48 ^ 23) | (i48 & 23));
            int i50 = ((-24) & i35) | ((-24) ^ i35);
            int i51 = -(-(((i47 ^ i49) | (i47 & i49) | (~((i50 & iMaxMemory) | (i50 ^ iMaxMemory)))) * 497));
            Object[] objArr3 = new Object[1];
            b(i34, (i45 & i51) + (i51 | i45), (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), objArr3);
            Class<?> cls = Class.forName((String) objArr3[0]);
            int i52 = 24 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1));
            int i53 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
            int i54 = i53 * (-55);
            int i55 = ((i54 | (-990)) << 1) - (i54 ^ (-990));
            int i56 = ~((i53 ^ i) | (i53 & i));
            int i57 = ((i56 ^ 18) | (i56 & 18)) * 56;
            int i58 = (i55 ^ i57) + ((i55 & i57) << 1);
            int i59 = -(-((~(i53 | 18)) * (-56)));
            int i60 = (i58 & i59) + (i58 | i59);
            int i61 = ~i;
            int i62 = -(-((i53 | (~((i61 ^ 18) | (i61 & 18)))) * 56));
            int i63 = (i60 & i62) + (i62 | i60);
            int i64 = -TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING);
            Object[] objArr4 = new Object[1];
            b(i52, i63, (char) ((i64 ^ 12225) + ((i64 & 12225) << 1)), objArr4);
            Object objInvoke = cls.getMethod((String) objArr4[0], null).invoke(context, null);
            int i65 = -(SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1));
            int i66 = ((i65 | 42) << 1) - (i65 ^ 42);
            int i67 = -ExpandableListView.getPackedPositionType(0L);
            Object[] objArr5 = new Object[1];
            b(i66, (i67 & 34) + (i67 | 34), (char) View.combineMeasuredStates(0, 0), objArr5);
            Class<?> cls2 = Class.forName((String) objArr5[0]);
            int size = View.MeasureSpec.getSize(0);
            int i68 = (size ^ 75) + ((size & 75) << 1);
            int i69 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1));
            int elapsedCpuTime = (int) Process.getElapsedCpuTime();
            int i70 = (i69 * 450) - 2240;
            int i71 = ~i69;
            int i72 = ~(i71 | 5);
            int i73 = ((-6) ^ i69) | ((-6) & i69);
            int i74 = ~((i73 ^ elapsedCpuTime) | (i73 & elapsedCpuTime));
            int i75 = -(-(((i72 ^ i74) | (i74 & i72)) * 449));
            int i76 = (((i70 | i75) << 1) - (i75 ^ i70)) + ((~((~i69) | 5)) * (-1347));
            int i77 = ~((i71 ^ 5) | (i71 & 5));
            int i78 = ~elapsedCpuTime;
            int i79 = (i78 & (-6)) | ((-6) ^ i78);
            int i80 = ~((i69 & i79) | (i79 ^ i69));
            int i81 = ((i77 & i80) | (i77 ^ i80)) * 449;
            int i82 = ((i76 | i81) << 1) - (i81 ^ i76);
            int i83 = (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
            Object[] objArr6 = new Object[1];
            b(i68, i82, (char) ((i83 ^ (-1)) + (i83 << 1)), objArr6);
            int i84 = -1;
            if ((cls2.getField((String) objArr6[0]).getInt(objInvoke) & 2) != 0) {
                int i85 = a;
                d = ((i85 & 67) + (i85 | 67)) % 128;
                int[] iArr2 = new int[1];
                objArr = new Object[]{new int[]{i}, new int[]{(~(i & 1)) & (i | 1)}, null, iArr2};
                int i86 = ~i;
                int i87 = 1980932033 + (((~((-352550808) | i86)) | 375162637) * (-602)) + (((~((-352550808) | i)) | 335546117 | (~(392167327 | i86))) * (-301)) + ((~(i86 | 375162637)) * 301);
                int i88 = i87 * (-613);
                int i89 = ((9840 | i88) << 1) - (i88 ^ 9840);
                int i90 = ~(((-17) ^ i87) | ((-17) & i87));
                int i91 = (i90 & i) | (i ^ i90);
                int i92 = ~i87;
                i4 = -17;
                int i93 = ~(i92 | 16);
                int i94 = ((i91 ^ i93) | (i93 & i91)) * 614;
                int i95 = (i89 ^ i94) + ((i94 & i89) << 1);
                int i96 = -(-(((~((-17) | i86)) | (~((-17) | i87)) | (~((i86 ^ i87) | (i86 & i87)))) * (-1228)));
                int i97 = ((i95 | i96) << 1) - (i96 ^ i95);
                int i98 = ((-17) ^ i92) | ((-17) & i92);
                int i99 = ~((i98 & i86) | (i98 ^ i86));
                int i100 = (i61 ^ 16) | (i61 & 16);
                int i101 = ~((i100 & i87) | (i100 ^ i87));
                int i102 = -(-(((i99 & i101) | (i99 ^ i101)) * 614));
                int i103 = (i97 & i102) + (i102 | i97);
                int i104 = i103 * (-755);
                int i105 = -(-(i3 * (-755)));
                int i106 = (i104 ^ i105) + ((i104 & i105) << 1);
                int i107 = ~i103;
                int i108 = ~i3;
                int i109 = -(-((~((i107 & i108) | (i107 ^ i108))) * 1512));
                int i110 = (i106 ^ i109) + ((i109 & i106) << 1);
                int i111 = ~i103;
                int i112 = (i103 & i3) | (i103 ^ i3);
                int i113 = i110 + (((~((i111 & i108) | (i111 ^ i108))) | (~(i112 | i))) * (-756));
                int i114 = -(-(((i86 & i112) | (i112 ^ i86)) * 756));
                int i115 = (i113 & i114) + (i114 | i113);
                int i116 = i115 << 13;
                int i117 = (i116 & (~i115)) | ((~i116) & i115);
                int i118 = i117 ^ (i117 >>> 17);
                int i119 = i118 << 5;
                iArr2[0] = ((~i118) & i119) | ((~i119) & i118);
            } else {
                i4 = -17;
                a = (d + 79) % 128;
                objArr = new Object[]{new int[]{i}, new int[]{i}, null, new int[1]};
                int i120 = (~(280977704 | i)) | 738199237;
                int i121 = ~((~i) | (-10485793));
                int i122 = (-210996142) + ((i120 | i121) * (-470)) + (((~(1019176941 | i)) | i121) * 470);
                int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
                int i123 = i122 * 382;
                int i124 = (i123 ^ 381) + ((i123 & 381) << 1);
                int i125 = ~i122;
                int i126 = ~(i125 | ((-1) ^ i125));
                int i127 = ~iElapsedRealtime;
                int i128 = ~((i127 & i122) | (i127 ^ i122));
                int i129 = ((i128 & i126) | (i126 ^ i128) | (~i122)) * 381;
                int i130 = -(-((i124 ^ i129) + ((i129 & i124) << 1) + ((~(((-1) ^ i122) | i122)) * 381)));
                int i131 = (i3 ^ i130) + ((i130 & i3) << 1);
                int i132 = i131 << 13;
                int i133 = (i132 | i131) & (~(i131 & i132));
                int i134 = i133 ^ (i133 >>> 17);
                int i135 = i134 << 5;
                ((int[]) objArr[3])[0] = (i134 | i135) & (~(i134 & i135));
            }
            if (((int[]) objArr[1])[0] != i) {
                return objArr;
            }
            try {
                Object objE = e.e(1423865670);
                if (objE == null) {
                    int i136 = 1796 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
                    int absoluteGravity = 20 - Gravity.getAbsoluteGravity(0, 0);
                    char cAlpha = (char) Color.alpha(0);
                    byte b = (byte) 0;
                    byte b2 = (byte) (b + 1);
                    Object[] objArr7 = new Object[1];
                    f(b, b2, (byte) (-b2), objArr7);
                    objE = e.a(i136, absoluteGravity, cAlpha, -222671265, false, (String) objArr7[0], new Class[0]);
                }
                Set set = (Set) ((Method) objE).invoke(null, null);
                Object objE2 = e.e(-1759989526);
                if (objE2 == null) {
                    int keyRepeatDelay = (ViewConfiguration.getKeyRepeatDelay() >> 16) + 1796;
                    int i137 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 20;
                    char c3 = (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                    byte b3 = (byte) 0;
                    byte b4 = b3;
                    Object[] objArr8 = new Object[1];
                    f(b3, b4, (byte) (b4 - 1), objArr8);
                    objE2 = e.a(keyRepeatDelay, i137, c3, 830245363, false, (String) objArr8[0], null);
                }
                if (!set.contains(((Field) objE2).get(null))) {
                    int i138 = d;
                    int i139 = (i138 & 15) + (i138 | 15);
                    a = i139 % 128;
                    if (i139 % 2 != 0) {
                        Object objE3 = e.e(-1758142484);
                        if (objE3 == null) {
                            int i140 = (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 1795;
                            int modifierMetaStateMask = 19 - ((byte) KeyEvent.getModifierMetaStateMask());
                            char cIndexOf = (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING);
                            byte b5 = (byte) 0;
                            byte b10 = (byte) (b5 + 2);
                            Object[] objArr9 = new Object[1];
                            f(b5, b10, (byte) (b10 - 3), objArr9);
                            objE3 = e.a(i140, modifierMetaStateMask, cIndexOf, 827385589, false, (String) objArr9[0], null);
                        }
                        set.contains(((Field) objE3).get(null));
                        throw null;
                    }
                    Object objE4 = e.e(-1758142484);
                    if (objE4 == null) {
                        int iNormalizeMetaState = 1796 - KeyEvent.normalizeMetaState(0);
                        int iLastIndexOf = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 21;
                        char offsetAfter = (char) TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0);
                        byte b11 = (byte) 0;
                        byte b12 = (byte) (b11 + 2);
                        Object[] objArr10 = new Object[1];
                        f(b11, b12, (byte) (b12 - 3), objArr10);
                        objE4 = e.a(iNormalizeMetaState, iLastIndexOf, offsetAfter, 827385589, false, (String) objArr10[0], null);
                    }
                    if (set.contains(((Field) objE4).get(null))) {
                        if (Build.VERSION.SDK_INT == 30) {
                            int i141 = d;
                            a = ((i141 ^ 69) + ((i141 & 69) << 1)) % 128;
                            Object[] objArr11 = {new int[]{i}, new int[]{i}, null, new int[1]};
                            int i142 = ~(Thread.activeCount() | 685961978);
                            int i143 = (i3 - (~(-(-((((-1423574268) + (((-41751467) | i142) * (-220))) + ((i142 | (-721417211)) * 220)) + 1353896032))))) - 1;
                            int i144 = i143 << 13;
                            int i145 = (i143 | i144) & (~(i143 & i144));
                            int i146 = i145 >>> 17;
                            int i147 = (i145 | i146) & (~(i145 & i146));
                            int i148 = i147 << 5;
                            ((int[]) objArr11[3])[0] = (i147 | i148) & (~(i147 & i148));
                            return objArr11;
                        }
                    }
                } else if (Build.VERSION.SDK_INT == 30) {
                    int i149 = d;
                    a = ((i149 ^ 69) + ((i149 & 69) << 1)) % 128;
                    Object[] objArr12 = {new int[]{i}, new int[]{i}, null, new int[1]};
                    int i1410 = ~(Thread.activeCount() | 685961978);
                    int i1411 = (i3 - (~(-(-((((-1423574268) + (((-41751467) | i1410) * (-220))) + ((i1410 | (-721417211)) * 220)) + 1353896032))))) - 1;
                    int i1412 = i1411 << 13;
                    int i1413 = (i1411 | i1412) & (~(i1411 & i1412));
                    int i1414 = i1413 >>> 17;
                    int i1415 = (i1413 | i1414) & (~(i1413 & i1414));
                    int i1416 = i1415 << 5;
                    ((int[]) objArr12[3])[0] = (i1415 | i1416) & (~(i1415 & i1416));
                    return objArr12;
                }
                if ((i2 & 32) == 0) {
                    int i150 = a;
                    d = ((i150 & 65) + (i150 | 65)) % 128;
                    try {
                        try {
                            if (Build.VERSION.SDK_INT > 33) {
                                a = (d + 71) % 128;
                                int i151 = -(ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1));
                                int i152 = (i151 ^ 81) + ((i151 & 81) << 1);
                                int keyRepeatDelay2 = ViewConfiguration.getKeyRepeatDelay() >> 16;
                                int i153 = (keyRepeatDelay2 * 755) - 21084;
                                int i154 = ~keyRepeatDelay2;
                                int i155 = ~(i154 | 28);
                                int i156 = ~((i154 & i) | (i154 ^ i));
                                int i157 = (i156 & i155) | (i155 ^ i156);
                                int i158 = ~((i ^ 28) | (i & 28));
                                int i159 = ((i157 & i158) | (i157 ^ i158)) * (-754);
                                int i160 = ((i153 | i159) << 1) - (i153 ^ i159);
                                int i161 = ~keyRepeatDelay2;
                                int i162 = (i161 ^ 28) | (i161 & 28);
                                int i163 = ~((i162 & i) | (i162 ^ i));
                                int i164 = (keyRepeatDelay2 & i61) | (i61 ^ keyRepeatDelay2);
                                int i165 = ~((i164 & 28) | (i164 ^ 28));
                                int i166 = -(-(((i165 & i163) | (i163 ^ i165)) * (-754)));
                                int i167 = (i160 & i166) + (i166 | i160);
                                int i168 = -(-((i161 | i61) * 754));
                                int i169 = (i167 ^ i168) + ((i168 & i167) << 1);
                                int defaultSize = View.getDefaultSize(0, 0);
                                int startUptimeMillis = (int) Process.getStartUptimeMillis();
                                int i170 = defaultSize * 522;
                                int i171 = ((i170 | (-3087240)) << 1) - (i170 ^ (-3087240));
                                int i172 = ~startUptimeMillis;
                                int i173 = ~((i172 & 5937) | (i172 ^ 5937));
                                int i174 = -(-(((i173 & defaultSize) | (defaultSize ^ i173)) * (-1042)));
                                int i175 = (i171 ^ i174) + ((i174 & i171) << 1);
                                int i176 = -(-(((startUptimeMillis ^ 5937) | (startUptimeMillis & 5937)) * 521));
                                int i177 = ((i175 | i176) << 1) - (i176 ^ i175);
                                int i178 = ~defaultSize;
                                int i179 = ~((i178 & (-5938)) | (i178 ^ (-5938)));
                                int i180 = ~defaultSize;
                                int i181 = ~((i180 & startUptimeMillis) | (i180 ^ startUptimeMillis));
                                int i182 = (i179 & i181) | (i179 ^ i181);
                                int i183 = ~startUptimeMillis;
                                int i184 = ~((defaultSize & i183) | (i183 ^ defaultSize) | 5937);
                                int i185 = ((i184 & i182) | (i182 ^ i184)) * 521;
                                Object[] objArr13 = new Object[1];
                                b(i152, i169, (char) ((i177 ^ i185) + ((i185 & i177) << 1)), objArr13);
                                try {
                                    Object[] objArr14 = {(String) objArr13[0]};
                                    Object objE5 = e.e(773850162);
                                    if (objE5 == null) {
                                        int doubleTapTimeout = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 2099;
                                        int fadingEdgeLength = 19 - (ViewConfiguration.getFadingEdgeLength() >> 16);
                                        char absoluteGravity2 = (char) (Gravity.getAbsoluteGravity(0, 0) + 60986);
                                        byte b13 = (byte) 0;
                                        byte b14 = (byte) (b13 + 1);
                                        Object[] objArr15 = new Object[1];
                                        f(b13, b14, (byte) (-b14), objArr15);
                                        objE5 = e.a(doubleTapTimeout, fadingEdgeLength, absoluteGravity2, -2008793813, false, (String) objArr15[0], new Class[]{String.class});
                                    }
                                    long jLongValue = ((Long) ((Method) objE5).invoke(null, objArr14)).longValue();
                                    long j = 325064005;
                                    long j2 = -1;
                                    long j3 = jLongValue ^ j2;
                                    i84 = i61;
                                    long startElapsedRealtime = (int) Process.getStartElapsedRealtime();
                                    long j4 = startElapsedRealtime ^ j2;
                                    long j5 = (((long) (-830)) * j) + (((long) 832) * jLongValue) + (((long) (-831)) * (((j3 | j4) ^ j2) | (((j | jLongValue) | startElapsedRealtime) ^ j2))) + (((long) (-1662)) * (((j3 | j) | startElapsedRealtime) ^ j2)) + (((long) 831) * (((startElapsedRealtime | jLongValue) ^ j2) | (((j ^ j2) | j4) ^ j2) | ((j | startElapsedRealtime) ^ j2))) + ((long) 583470443);
                                    int i186 = 860264738 + (((~((~i) | 141557726)) | (-1585446880)) * (-245));
                                    int i187 = ~(141557726 | i);
                                    int i188 = ((int) (j5 >> 32)) & (i186 + (i187 * (-245)) + ((i187 | 1578784137) * 245));
                                    int i189 = (int) j5;
                                    int iUptimeMillis = (int) SystemClock.uptimeMillis();
                                    zEquals = (i188 | (i189 & (((((~(213232009 | iUptimeMillis)) | 1077937184) * (-283)) + (-1323681355)) + ((~(iUptimeMillis | 1291169193)) * 283)))) == 1;
                                } catch (Throwable th2) {
                                    Throwable cause = th2.getCause();
                                    if (cause != null) {
                                        throw cause;
                                    }
                                    throw th2;
                                }
                            } else {
                                i84 = i61;
                                int i190 = (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1));
                                int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
                                int i191 = i190 * (-559);
                                int i192 = (i191 ^ 61149) + ((i191 & 61149) << 1);
                                int i193 = ~iFreeMemory;
                                int i194 = i192 + ((~((i193 ^ i190) | (i193 & i190))) * (-560));
                                int i195 = (-110) | i190;
                                int i196 = (~((iFreeMemory & i195) | (i195 ^ iFreeMemory))) * (-560);
                                int i197 = ((i194 | i196) << 1) - (i196 ^ i194);
                                int i198 = ~i190;
                                int i199 = ~((i198 & 109) | (i198 ^ 109));
                                int i200 = ~(i193 | 109);
                                int i201 = -(-(((i199 & i200) | (i199 ^ i200)) * 560));
                                int i202 = (i197 ^ i201) + ((i201 & i197) << 1);
                                int i203 = (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 12;
                                int i204 = -(AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
                                int i205 = (int) Runtime.getRuntime().totalMemory();
                                int i206 = i204 * (-300);
                                int i207 = (i206 ^ 302) + ((i206 & 302) << 1);
                                int i208 = (i204 ^ 1) | (i204 & 1);
                                int i209 = (~((i208 & i205) | (i208 ^ i205))) * (-301);
                                int i210 = ((i207 | i209) << 1) - (i209 ^ i207);
                                int i211 = ~(((-2) & i205) | ((-2) ^ i205));
                                int i212 = ~i205;
                                int i213 = (i210 - (~(-(-((i211 | (~((i212 & i204) | (i212 ^ i204)))) * (-301)))))) - 1;
                                int i214 = ~i204;
                                int i215 = ~((i214 & i205) | (i214 ^ i205));
                                int i216 = -(-(((i215 & (-2)) | ((-2) ^ i215)) * 301));
                                Object[] objArr16 = new Object[1];
                                b(i202, i203, (char) (((i213 | i216) << 1) - (i216 ^ i213)), objArr16);
                                try {
                                    Object[] objArr17 = {(String) objArr16[0]};
                                    Object objE6 = e.e(-1308941490);
                                    if (objE6 == null) {
                                        int i217 = (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 975;
                                        int i218 = 20 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1));
                                        char scrollBarFadeDuration = (char) (8784 - (ViewConfiguration.getScrollBarFadeDuration() >> 16));
                                        byte b15 = (byte) 0;
                                        byte b16 = b15;
                                        Object[] objArr18 = new Object[1];
                                        f(b15, b16, (byte) (b16 - 1), objArr18);
                                        objE6 = e.a(i217, i218, scrollBarFadeDuration, 396302935, false, (String) objArr18[0], new Class[]{String.class});
                                    }
                                    Object objInvoke2 = ((Method) objE6).invoke(null, objArr17);
                                    int jumpTapTimeout = ViewConfiguration.getJumpTapTimeout() >> 16;
                                    int startElapsedRealtime2 = (int) Process.getStartElapsedRealtime();
                                    int i219 = jumpTapTimeout * 303;
                                    int i220 = (i219 ^ (-36421)) + ((i219 & (-36421)) << 1);
                                    int i221 = ~jumpTapTimeout;
                                    int i222 = (~startElapsedRealtime2) | i221;
                                    int i223 = ~((i222 & 121) | (i222 ^ 121));
                                    int i224 = (jumpTapTimeout ^ 121) | (jumpTapTimeout & 121);
                                    int i225 = ~((i224 & startElapsedRealtime2) | (i224 ^ startElapsedRealtime2));
                                    int i226 = i220 + (((i223 & i225) | (i223 ^ i225)) * (-302));
                                    int i227 = (i221 & 121) | (i221 ^ 121);
                                    int i228 = (~((i227 & startElapsedRealtime2) | (i227 ^ startElapsedRealtime2))) * (-604);
                                    int i229 = (i226 ^ i228) + ((i228 & i226) << 1);
                                    int i230 = ~((jumpTapTimeout & (-122)) | ((-122) ^ jumpTapTimeout));
                                    int i231 = ~((startElapsedRealtime2 & 121) | (startElapsedRealtime2 ^ 121));
                                    int i232 = ((i230 & i231) | (i230 ^ i231)) * 302;
                                    int i233 = ((i229 | i232) << 1) - (i232 ^ i229);
                                    int i234 = -ImageFormat.getBitsPerPixel(0);
                                    int i235 = -(SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1));
                                    Object[] objArr19 = new Object[1];
                                    b(i233, i234, (char) (((i235 | 9822) << 1) - (i235 ^ 9822)), objArr19);
                                    zEquals = objInvoke2.equals((String) objArr19[0]);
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
                        i84 = i61;
                    }
                    if (zEquals) {
                        Object[] objArr20 = {new int[]{i}, new int[]{(~(i & 10)) & (i | 10)}, null, new int[1]};
                        int i236 = ~((int) Process.getElapsedCpuTime());
                        int i237 = (-27574076) + (((~(i236 | (-2098177))) | (~((-306184795) | i236))) * (-184)) + ((209715237 | (~((-515900032) | i236)) | (~((-211813414) | i236))) * 184) + 822389576;
                        int i238 = ~i237;
                        int i239 = 5104 + (i237 * (-317)) + (((~(i4 | i)) | i238) * (-318));
                        int i240 = ~((~i237) | i);
                        int i241 = ~((i84 ^ 16) | (i84 & 16) | i237);
                        int i242 = (i239 - (~(((i240 & i241) | (i240 ^ i241)) * 318))) - 1;
                        int i243 = ~((i238 & i84) | (i238 ^ i84) | 16);
                        int i244 = (i237 & 16) | (i237 ^ 16);
                        int i245 = ~((i & i244) | (i244 ^ i));
                        int i246 = -(-((i242 - (~(((i243 & i245) | (i243 ^ i245)) * 318))) - 1));
                        int i247 = (i3 ^ i246) + ((i246 & i3) << 1);
                        int i248 = i247 << 13;
                        int i249 = (i248 & (~i247)) | ((~i248) & i247);
                        int i250 = i249 >>> 17;
                        int i251 = ((~i249) & i250) | ((~i250) & i249);
                        int i252 = i251 << 5;
                        ((int[]) objArr20[3])[0] = (i251 | i252) & (~(i251 & i252));
                        return objArr20;
                    }
                    c2 = 0;
                    i5 = 4;
                } else {
                    c2 = 0;
                    i5 = 4;
                }
                Object[] objArr21 = new Object[i5];
                int[] iArr3 = new int[1];
                objArr21[c2] = iArr3;
                int[] iArr4 = new int[1];
                objArr21[1] = iArr4;
                objArr21[3] = new int[1];
                iArr3[c2] = i;
                iArr4[c2] = i;
                objArr21[2] = null;
                int iFreeMemory2 = (int) Runtime.getRuntime().freeMemory();
                int i253 = (-809168904) + (((~((~iFreeMemory2) | (-574636033))) | (~(727711071 | iFreeMemory2))) * (-302)) + ((~((-574636033) | iFreeMemory2)) * (-604)) + (((~(iFreeMemory2 | 153075039)) | 153072666) * 302);
                int i254 = (i253 << 1) - i253;
                int i255 = -(-(i254 * 530));
                int i256 = (i255 & 1058) + (i255 | 1058);
                int i257 = -(-(i3 * 530));
                int i258 = (i256 & i257) + (i257 | i256);
                int i259 = ~((~i) | i254);
                int i260 = ~((i254 ^ i3) | (i254 & i3));
                int i261 = ((i259 & i260) | (i259 ^ i260)) * 529;
                int i262 = ~i3;
                int i263 = ~(i | i254);
                int i264 = (((i258 ^ i261) + ((i261 & i258) << 1)) - (~(-(-(((i263 & i262) | (i262 ^ i263)) * 529))))) - 1;
                int i265 = (i264 << 13) ^ i264;
                int i266 = i265 ^ (i265 >>> 17);
                ((int[]) objArr21[3])[0] = i266 ^ (i266 << 5);
                int i267 = a;
                int i268 = (i267 & 27) + (i267 | 27);
                d = i268 % 128;
                if (i268 % 2 != 0) {
                    return objArr21;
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

    /* JADX WARN: Code duplicated, block: B:53:0x0292  */
    /* JADX WARN: Code duplicated, block: B:54:0x0293  */
    private static void b(int i, int i2, char c2, Object[] objArr) throws Throwable {
        Throwable cause;
        long j;
        o oVar = new o();
        long[] jArr = new long[i2];
        int i3 = 0;
        oVar.a = 0;
        $10 = ($11 + 11) % 128;
        while (true) {
            int i4 = oVar.a;
            if (i4 >= i2) {
                break;
            }
            int i5 = $11 + 93;
            $10 = i5 % 128;
            int i10 = i5 % 2;
            Class cls = Integer.TYPE;
            if (i10 != 0) {
                try {
                    Object[] objArr2 = {Integer.valueOf(e[i >>> i4])};
                    Object objE = e.e(-862709795);
                    if (objE == null) {
                        j = -1;
                        int i11 = (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 1216;
                        int iGreen = Color.green(i3) + 19;
                        char touchSlop = (char) (ViewConfiguration.getTouchSlop() >> 8);
                        byte b = (byte) ($$d & 1);
                        byte b2 = (byte) (b - 1);
                        objE = e.a(i11, iGreen, touchSlop, 1794125508, false, $$e(b, b2, b2), new Class[]{cls});
                    } else {
                        j = -1;
                    }
                    Long l = (Long) ((Method) objE).invoke(null, objArr2);
                    l.longValue();
                    long j2 = i4;
                    long j3 = c;
                    Object[] objArr3 = new Object[4];
                    objArr3[3] = Integer.valueOf(c2);
                    objArr3[r10] = Long.valueOf(j3);
                    objArr3[1] = Long.valueOf(j2);
                    objArr3[i3] = l;
                    Object objE2 = e.e(1318219869);
                    if (objE2 == null) {
                        int i12 = 2099 - (ExpandableListView.getPackedPositionForGroup(i3) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(i3) == 0L ? 0 : -1));
                        int i13 = i3;
                        int iLastIndexOf = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', i13) + 20;
                        char c3 = (char) (60987 - (SystemClock.currentThreadTimeMillis() > j ? 1 : (SystemClock.currentThreadTimeMillis() == j ? 0 : -1)));
                        byte b3 = (byte) i13;
                        byte b4 = b3;
                        String str$$e = $$e(b3, b4, b4);
                        Class cls2 = Long.TYPE;
                        objE2 = e.a(i12, iLastIndexOf, c3, -386512572, false, str$$e, new Class[]{cls2, cls2, cls2, cls});
                    }
                    jArr[i4] = ((Long) ((Method) objE2).invoke(null, objArr3)).longValue();
                    Object[] objArr4 = {oVar, oVar};
                    Object objE3 = e.e(-171558535);
                    if (objE3 == null) {
                        objE3 = e.a(Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 2387, KeyEvent.getDeadChar(0, 0) + 17, (char) (4679 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))), 1403125856, false, "m", new Class[]{Object.class, Object.class});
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
                Object[] objArr5 = {Integer.valueOf(e[i + i4])};
                Object objE4 = e.e(-862709795);
                if (objE4 == null) {
                    int i14 = 1218 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                    int size = View.MeasureSpec.getSize(0) + 19;
                    char scrollDefaultDelay = (char) (ViewConfiguration.getScrollDefaultDelay() >> 16);
                    byte b5 = (byte) ($$d & 1);
                    byte b10 = (byte) (b5 - 1);
                    objE4 = e.a(i14, size, scrollDefaultDelay, 1794125508, false, $$e(b5, b10, b10), new Class[]{cls});
                }
                Long l2 = (Long) ((Method) objE4).invoke(null, objArr5);
                l2.longValue();
                Object[] objArr6 = {l2, Long.valueOf(i4), Long.valueOf(c), Integer.valueOf(c2)};
                Object objE5 = e.e(1318219869);
                if (objE5 == null) {
                    int jumpTapTimeout = (ViewConfiguration.getJumpTapTimeout() >> 16) + 2099;
                    int offsetAfter = 19 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0);
                    char c4 = (char) (60987 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)));
                    byte b11 = (byte) 0;
                    byte b12 = b11;
                    String str$$e2 = $$e(b11, b12, b12);
                    Class cls3 = Long.TYPE;
                    objE5 = e.a(jumpTapTimeout, offsetAfter, c4, -386512572, false, str$$e2, new Class[]{cls3, cls3, cls3, cls});
                }
                jArr[i4] = ((Long) ((Method) objE5).invoke(null, objArr6)).longValue();
                Object[] objArr7 = {oVar, oVar};
                Object objE6 = e.e(-171558535);
                if (objE6 == null) {
                    objE6 = e.a(2386 - KeyEvent.normalizeMetaState(0), 18 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), (char) ((ViewConfiguration.getScrollDefaultDelay() >> 16) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                }
                ((Method) objE6).invoke(null, objArr7);
            }
            i3 = 0;
            cause = th2.getCause();
            if (cause != null) {
                throw th2;
            }
            throw cause;
        }
        char[] cArr = new char[i2];
        oVar.a = 0;
        while (true) {
            int i15 = oVar.a;
            if (i15 >= i2) {
                objArr[0] = new String(cArr);
                return;
            }
            $10 = ($11 + 1) % 128;
            cArr[i15] = (char) jArr[i15];
            Object[] objArr8 = {oVar, oVar};
            Object objE7 = e.e(-171558535);
            if (objE7 == null) {
                objE7 = e.a(2386 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), 16 - ImageFormat.getBitsPerPixel(0), (char) (4678 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0)), 1403125856, false, "m", new Class[]{Object.class, Object.class});
            }
            ((Method) objE7).invoke(null, objArr8);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x0029). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void f(byte r5, int r6, int r7, java.lang.Object[] r8) {
        /*
            byte[] r0 = com.assaabloy.seos.access.grapefruit.NullSafeSeosDataFilter.$$a
            int r5 = r5 * 2
            int r1 = r5 + 1
            int r7 = r7 + 4
            int r6 = r6 + 98
            byte[] r1 = new byte[r1]
            r2 = -1
            if (r0 != 0) goto L12
            r3 = r5
            r6 = r7
            goto L29
        L12:
            r4 = r7
            r7 = r6
            r6 = r4
        L15:
            int r2 = r2 + 1
            byte r3 = (byte) r7
            r1[r2] = r3
            if (r2 != r5) goto L25
            java.lang.String r5 = new java.lang.String
            r6 = 0
            r5.<init>(r1, r6)
            r8[r6] = r5
            return
        L25:
            int r6 = r6 + 1
            r3 = r0[r6]
        L29:
            int r7 = r7 + r3
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.grapefruit.NullSafeSeosDataFilter.f(byte, int, int, java.lang.Object[]):void");
    }

    static void init$0() {
        $$a = new byte[]{26, 41, 81, SeosApduFactory.INS_RESPONSE};
        $$b = 149;
    }

    static void init$1() {
        $$c = new byte[]{120, 68, 45, -61};
        $$d = 159;
    }

    @Override // com.assaabloy.seos.access.grapefruit.SeosDataFilter
    public byte[] filter(AdfDtoEntry adfDtoEntry) {
        if (adfDtoEntry.getValue() == null) {
            byte[] bArr = new byte[0];
            a = (d + 55) % 128;
            return bArr;
        }
        int i = d + 55;
        a = i % 128;
        if (i % 2 == 0) {
            return adfDtoEntry.getValue();
        }
        adfDtoEntry.getValue();
        throw null;
    }
}
