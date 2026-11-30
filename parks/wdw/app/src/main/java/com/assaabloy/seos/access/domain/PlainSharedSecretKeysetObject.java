package com.assaabloy.seos.access.domain;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.os.Process;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.seos.access.crypto.EncryptionAlgorithm;
import com.assaabloy.seos.access.crypto.SymmetricKey;
import com.assaabloy.seos.access.crypto.SymmetricKeyBc;
import com.assaabloy.seos.access.internal.util.ArrayUtils;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.i;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: classes13.dex */
public class PlainSharedSecretKeysetObject extends SymmetricKeysetObject<SharedSecretKeysetFlags> {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$f = 0;
    private static int $10;
    private static int $11;
    private static char[] a;
    private static boolean b;
    private static int c;
    private static boolean d;
    private static int e;
    private static int h;
    private final byte[] sharedSecret;

    /* JADX WARN: Code duplicated, block: B:10:0x002a  */
    /* JADX WARN: Code duplicated, block: B:8:0x0024  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002a -> B:11:0x0031). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x002a
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$g(byte r6, int r7, short r8) {
        /*
            int r6 = r6 + 4
            int r8 = r8 * 3
            int r8 = r8 + 103
            int r7 = r7 * 2
            int r0 = 1 - r7
            byte[] r1 = com.assaabloy.seos.access.domain.PlainSharedSecretKeysetObject.$$c
            byte[] r0 = new byte[r0]
            r2 = 0
            int r7 = 0 - r7
            r3 = -1
            if (r1 != 0) goto L18
            r4 = r3
            r3 = r1
            r1 = r6
            goto L31
        L18:
            r5 = r8
            r8 = r6
            r6 = r5
        L1b:
            int r3 = r3 + 1
            byte r4 = (byte) r6
            r0[r3] = r4
            int r8 = r8 + 1
            if (r3 != r7) goto L2a
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L2a:
            r4 = r1[r8]
            r5 = r1
            r1 = r8
            r8 = r4
            r4 = r3
            r3 = r5
        L31:
            int r6 = r6 + r8
            r8 = r1
            r1 = r3
            r3 = r4
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.domain.PlainSharedSecretKeysetObject.$$g(byte, int, short):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        c = 0;
        h = 1;
        a = new char[]{10284, 10266, 10441, 10280, 10283, 10264, 10286, 10267, 10442, 10262, 10263, 10282, 10265, 10281, 10270, 10276, 10447, 10455, 10454, 10268, 10258, 10257, 10278, 10261, 10287, 10452};
        e = 359803013;
        b = true;
        d = true;
    }

    public PlainSharedSecretKeysetObject(KeyNumber keyNumber, byte[] bArr) {
        super(keyNumber, SharedSecretKeysetFlags.build());
        this.sharedSecret = ArrayUtils.copy(bArr);
    }

    public static Object[] e(int i, int i2) throws Throwable {
        int i3;
        Object[] objArr;
        Object[] objArr2;
        String str;
        boolean zEquals;
        boolean zEquals2;
        int i4 = c;
        h = (((i4 | 105) << 1) - (i4 ^ 105)) % 128;
        try {
            Object[] objArr3 = new Object[1];
            i(null, 125 - (~(-ImageFormat.getBitsPerPixel(0))), null, "\u008e\u0084\u008d\u008c\u0084\u008b\u008b\u008a\u0089\u0088\u0084\u0087\u0087\u0086\u0085\u0084\u0083\u0082\u0081", objArr3);
            String str2 = (String) objArr3[0];
            int iRgb = Color.rgb(0, 0, 0);
            int i5 = (iRgb * 471) - 687806039;
            int i10 = (iRgb | 16777343) * (-470);
            int i11 = (i5 & i10) + (i5 | i10);
            int i12 = ~iRgb;
            int i13 = ~((i12 ^ (-16777344)) | (i12 & (-16777344)));
            i3 = -17;
            int i14 = ~(((-16777344) ^ i) | ((-16777344) & i));
            int i15 = (i13 ^ i14) | (i14 & i13);
            int i16 = ~i;
            int i17 = (i16 ^ iRgb) | (i16 & iRgb);
            int i18 = ~((i17 ^ 16777343) | (i17 & 16777343));
            int i19 = (i11 - (~(-(-(((i15 ^ i18) | (i15 & i18)) * (-470)))))) - 1;
            int i20 = ~(((-16777344) ^ iRgb) | (iRgb & (-16777344)) | i);
            int i21 = ((i20 & i18) | (i20 ^ i18)) * 470;
            try {
                Object[] objArr4 = new Object[1];
                i(null, (i19 & i21) + (i21 | i19), null, "\u0088\u0084\u0087\u0087\u0086\u0085\u0084\u0083\u0088\u008a\u0091\u0087\u008b\u0081\u008d\u0081\u0090\u008f", objArr4);
                String[] strArr = {str2, (String) objArr4[0]};
                int i22 = 0;
                while (true) {
                    if (i22 >= 2) {
                        objArr = new Object[]{new int[]{i}, new int[]{i}, null, new int[1]};
                        int i23 = (((~(748765165 | i)) | 78912) * 449) + 1844960914 + ((78912 | (~(748765165 | i16))) * 449);
                        int i24 = i23 * 263;
                        int i25 = ~i23;
                        int i26 = ((~i25) | (~(i25 | i))) * 262;
                        int i27 = (i24 ^ i26) + ((i24 & i26) << 1) + ((~i25) * (-786));
                        int i28 = ~i23;
                        int i29 = (~(i23 | ((-1) ^ i23))) | (~((i28 & i16) | (i28 ^ i16)));
                        int i30 = ~i25;
                        int i31 = -(-(((i29 & i30) | (i29 ^ i30)) * 262));
                        int i32 = ((i27 | i31) << 1) - (i31 ^ i27);
                        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
                        int i33 = ~i32;
                        int i34 = ~i2;
                        int i35 = ~((i33 & i34) | (i33 ^ i34));
                        int i36 = ~(i34 | elapsedCpuTime);
                        int i37 = ((((i32 * (-167)) + (i2 * (-167))) - (~(-(-(((i35 & i36) | (i35 ^ i36)) * 336))))) - 1) + (((~((i32 ^ i2) | (i32 & i2))) | (~((i32 ^ elapsedCpuTime) | (i32 & elapsedCpuTime)))) * (-168));
                        int i38 = ~i2;
                        int i39 = ~elapsedCpuTime;
                        int i40 = ~((i39 & i32) | (i39 ^ i32));
                        int i41 = i37 + (((i40 & i38) | (i38 ^ i40)) * 168);
                        int i42 = (i41 << 13) ^ i41;
                        int i43 = i42 >>> 17;
                        int i44 = ((~i42) & i43) | ((~i43) & i42);
                        int i45 = i44 << 5;
                        ((int[]) objArr[3])[0] = (i44 | i45) & (~(i44 & i45));
                        break;
                    }
                    String str3 = strArr[i22];
                    int windowTouchSlop = ViewConfiguration.getWindowTouchSlop() >> 8;
                    Object[] objArr5 = new Object[1];
                    i(null, ((windowTouchSlop | SignalFilter.MAX_RSSI) << 1) - (windowTouchSlop ^ SignalFilter.MAX_RSSI), null, "\u0087\u0086\u0085\u0084\u0083\u0092\u0082\u008a\u0092\u008e\u0081\u008a\u0088\u008e\u008b\u0090", objArr5);
                    Class<?> cls = Class.forName((String) objArr5[0]);
                    if (((Boolean) cls.getMethod(str3, null).invoke(cls, null)).booleanValue()) {
                        objArr = new Object[]{new int[]{i}, new int[]{i ^ 1}, null, new int[1]};
                        int i46 = 1737509456 + (((-68796673) | i) * (-627)) + (((~(203017517 | i)) | 930730962) * (-627)) + (((~((-203017518) | i16)) | (~(i | 930730962))) * 627);
                        int iNextInt = new Random().nextInt();
                        int i47 = (i46 * 334) - 4979;
                        int i48 = ~iNextInt;
                        int i49 = ~(((-17) ^ i48) | ((-17) & i48));
                        int i50 = ~(i46 | iNextInt);
                        int i51 = -(-(((i49 ^ i50) | (i49 & i50)) * 333));
                        int i52 = (i47 & i51) + (i47 | i51);
                        int i53 = ~(((-17) & iNextInt) | ((-17) ^ iNextInt));
                        int i54 = ~((i46 & i48) | (i48 ^ i46));
                        int i55 = -(-(((i53 & i54) | (i53 ^ i54)) * 333));
                        int i56 = i2 + (i52 ^ i55) + ((i55 & i52) << 1);
                        int i57 = i56 << 13;
                        int i58 = ((~i56) & i57) | ((~i57) & i56);
                        int i59 = i58 ^ (i58 >>> 17);
                        int i60 = i59 << 5;
                        ((int[]) objArr[3])[0] = ((~i59) & i60) | ((~i60) & i59);
                        Thread.currentThread().getPriority();
                        break;
                    }
                    i22 = ((i22 & 1) << 1) + (i22 ^ 1);
                }
            } catch (Exception unused) {
                objArr = new Object[]{new int[]{i}, new int[]{(~(i & 2)) & (i | 2)}, null, new int[]{(i | i) & (~(i & i))}};
                int i61 = ~i;
                int i62 = 295076880 + (((~((-5778318) | i61)) | (~((-721935128) | i61))) * (-867)) + (((~((-5778318) | i)) | 2821 | (~((-721935128) | i))) * (-1734)) + (((~((-2822) | i61)) | (~((-5775497) | i)) | (~((-721932307) | i))) * 867);
                int i63 = -(-(i62 * (-183)));
                int i64 = ((-2928) ^ i63) + ((i63 & (-2928)) << 1);
                int i65 = (i3 ^ i61) | (i3 & i61);
                int i66 = ~((i65 & i62) | (i65 ^ i62));
                int i67 = ~i62;
                int i68 = ~i;
                int i69 = i67 | i68;
                int i70 = ~((i69 ^ 16) | (i69 & 16));
                int i71 = ((i66 ^ i70) | (i70 & i66)) * (-184);
                int i72 = (i64 & i71) + (i71 | i64);
                int i73 = ~((i3 ^ i67) | (i3 & i67));
                int i74 = ~((i3 & i61) | (i3 ^ i61));
                int i75 = (i74 & i73) | (i73 ^ i74);
                int i76 = ~i62;
                int i77 = (((i72 - (~(-(-((i75 | (~((i68 & i76) | (i76 ^ i68)))) * 184))))) - 1) - (~(((i62 ^ 16) | (i62 & 16)) * 184))) - 1;
                int i78 = (i2 ^ i77) + ((i2 & i77) << 1);
                int i79 = i78 ^ (i78 << 13);
                int i80 = i79 ^ (i79 >>> 17);
                int i81 = i80 << 5;
            }
        } catch (Exception unused2) {
            i3 = -17;
        }
        if (i != ((int[]) objArr[1])[0]) {
            c = (h + 121) % 128;
            return objArr;
        }
        try {
            Object objE = e.e(1828678542);
            if (objE == null) {
                int packedPositionType = 1915 - ExpandableListView.getPackedPositionType(0L);
                int iAlpha = 19 - Color.alpha(0);
                char touchSlop = (char) (51163 - (ViewConfiguration.getTouchSlop() >> 8));
                byte b2 = (byte) 0;
                byte b3 = b2;
                Object[] objArr6 = new Object[1];
                j(b2, b3, b3, objArr6);
                objE = e.a(packedPositionType, iAlpha, touchSlop, -895790441, false, (String) objArr6[0], new Class[0]);
            }
            long jLongValue = ((Long) ((Method) objE).invoke(null, null)).longValue();
            long j = -1448522291;
            long j2 = 988;
            long j3 = -1;
            long j4 = jLongValue ^ j3;
            long j5 = (int) Runtime.getRuntime().totalMemory();
            long j10 = j5 ^ j3;
            long j11 = (((long) 989) * j) + (((long) (-987)) * jLongValue) + (((((j4 | j10) | j) ^ j3) | (((j | jLongValue) | j5) ^ j3)) * j2) + (((long) (-988)) * (j | j4)) + (j2 * ((((j ^ j3) | j4) ^ j3) | ((j4 | j5) ^ j3) | ((jLongValue | (j10 | j)) ^ j3))) + ((long) 1797721114);
            int i82 = ~((-312432012) | i);
            int i83 = ~i;
            int i84 = ((int) (j11 >> 32)) & ((-1964388622) + ((i82 | (~(1402951071 | i83))) * (-406)) + ((~((-278156673) | i83)) * (-406)) + (((~((-1124794400) | i)) | (~(312432011 | i83))) * 406));
            int i85 = ((int) j11) & ((-1520785380) + (((~(i83 | (-199779052))) | 163603114) * 529) + (((~((-199779052) | i)) | 1237447358) * 529));
            if (((i84 & i85) | (i84 ^ i85)) == 1) {
                int i86 = h;
                c = ((i86 ^ 69) + ((i86 & 69) << 1)) % 128;
                objArr2 = new Object[]{new int[]{i}, new int[]{(i & (-11)) | (i83 & 10)}, null, new int[1]};
                int i87 = (int) Runtime.getRuntime().totalMemory();
                int i88 = ~((-1018562831) | (~i87));
                int i89 = -(-((((-1039534960) | i88 | (~(1018562830 | i87))) * (-338)) + 1552215236 + (((~(i87 | (-20972130))) | i88) * 338) + 16));
                int i90 = (i2 & i89) + (i89 | i2);
                int i91 = i90 << 13;
                int i92 = (i91 | i90) & (~(i90 & i91));
                int i93 = i92 ^ (i92 >>> 17);
                int i94 = i93 << 5;
                ((int[]) objArr2[3])[0] = ((~i93) & i94) | ((~i94) & i93);
                int i95 = h;
                c = ((i95 & 117) + (i95 | 117)) % 128;
            } else {
                objArr2 = new Object[]{new int[]{i}, new int[]{i}, null, new int[1]};
                int i96 = 2011071164 + (((~((-77597057) | i83)) | 805310501) * 220) + (((~((-78318019) | i83)) | 806031463) * (-440)) + (((-77597057) | i) * 220);
                int i97 = (i96 << 1) - i96;
                int priority = Thread.currentThread().getPriority();
                int i98 = i97 * 471;
                int i99 = -(-(i2 * 471));
                int i100 = (((i98 | i99) << 1) - (i98 ^ i99)) + (((i97 ^ i2) | (i97 & i2)) * (-470));
                int i101 = ~i97;
                int i102 = ~i2;
                int i103 = (~((i101 & i102) | (i101 ^ i102))) | (~((i102 ^ priority) | (i102 & priority)));
                int i104 = ~priority;
                int i105 = (i104 ^ i97) | (i104 & i97);
                int i106 = -(-((i103 | (~((i105 & i2) | (i105 ^ i2)))) * (-470)));
                int i107 = ((i100 | i106) << 1) - (i106 ^ i100);
                int i108 = i102 | i97;
                int i109 = ~((priority & i108) | (i108 ^ priority));
                int i110 = (i97 & i104) | (i104 ^ i97);
                int i111 = ~((i110 & i2) | (i110 ^ i2));
                int i112 = ((i111 & i109) | (i109 ^ i111)) * 470;
                int i113 = ((i107 | i112) << 1) - (i112 ^ i107);
                int i114 = i113 << 13;
                int i115 = (i114 & (~i113)) | ((~i114) & i113);
                int i116 = i115 >>> 17;
                int i117 = (i115 | i116) & (~(i115 & i116));
                int i118 = i117 << 5;
                ((int[]) objArr2[r6])[0] = ((~i117) & i118) | ((~i118) & i117);
            }
            if (i != ((int[]) objArr2[1])[0]) {
                int i119 = h;
                int i120 = (i119 & 21) + (i119 | 21);
                c = i120 % 128;
                if (i120 % 2 != 0) {
                    int i121 = 53 / 0;
                }
                return objArr2;
            }
            try {
                int i122 = -ImageFormat.getBitsPerPixel(0);
                int i123 = i122 * 273;
                int i124 = ((i123 | (-34146)) << 1) - (i123 ^ (-34146));
                int i125 = ~i122;
                int i126 = (i125 ^ SignalFilter.MIN_RSSI) | (i125 & SignalFilter.MIN_RSSI);
                int i127 = ~i;
                int i128 = ~((i126 & i127) | (i126 ^ i127));
                int i129 = (i122 ^ 126) | (i122 & 126);
                int i130 = ~((i129 & i) | (i129 ^ i));
                int i131 = i124 + (((i128 & i130) | (i128 ^ i130)) * (-272));
                int i132 = ~i122;
                int i133 = ~((i132 & 126) | (i132 ^ 126));
                int i134 = ~((i125 & i) | (i125 ^ i));
                int i135 = (i131 - (~(((i134 & i133) | (i133 ^ i134)) * (-272)))) - 1;
                int i136 = ~((i122 & i) | (i122 ^ i));
                int i137 = -(-(((i136 & 126) | (i136 ^ 126)) * 272));
                int i138 = (i135 & i137) + (i137 | i135);
                Object[] objArr7 = new Object[1];
                i(null, i138, null, "\u0088\u0084\u008c\u0090\u0088\u008d\u0097\u008d\u008b\u0084\u0088\u0088\u0086\u008c\u0093\u0087\u008b\u0081\u008c\u0090\u0088\u008d\u0093\u0087\u0086\u0085\u0084\u008e\u0093\u0096\u0084\u008b\u0088\u0084\u0095\u0093\u0082\u0094\u0082\u0093", objArr7);
                File file = new File((String) objArr7[0]);
                if (file.canRead()) {
                    FileReader fileReader = new FileReader(file);
                    BufferedReader bufferedReader = new BufferedReader(fileReader);
                    try {
                        String line = bufferedReader.readLine();
                        int i139 = -View.MeasureSpec.makeMeasureSpec(0, 0);
                        Object[] objArr8 = new Object[1];
                        i(null, (i139 ^ SignalFilter.MAX_RSSI) + ((i139 & SignalFilter.MAX_RSSI) << 1), null, "\u0098\u008a\u008b", objArr8);
                        if (line.equals((String) objArr8[0])) {
                            fileReader.close();
                            bufferedReader.close();
                            h = (c + 111) % 128;
                            int i140 = c;
                            h = (((i140 | 53) << 1) - (i140 ^ 53)) % 128;
                            str = null;
                        } else {
                            h = (c + 7) % 128;
                            fileReader.close();
                            bufferedReader.close();
                            str = line;
                        }
                    } catch (Throwable th2) {
                        fileReader.close();
                        bufferedReader.close();
                        throw th2;
                    }
                } else {
                    h = (c + 9) % 128;
                    str = null;
                }
            } catch (Exception unused3) {
            }
            try {
                int mode = View.MeasureSpec.getMode(0);
                int i141 = (mode * (-963)) + 121591;
                int i142 = -(-(((~mode) | (~(((-128) & i) | ((-128) ^ i)))) * (-964)));
                int i143 = (i141 & i142) + (i141 | i142);
                int i144 = -(-(((~((mode & (-128)) | ((-128) ^ mode))) | (~((-128) | i83))) * (-964)));
                Object[] objArr9 = new Object[1];
                i(null, (i143 ^ i144) + ((i144 & i143) << 1), null, "\u008e\u0084\u0096\u0085\u0090\u008b\u0084\u0097\u0084\u008c\u0090\u0088\u008d\u0099\u0093\u0096\u0084\u008b\u0088\u0084\u0095\u0093\u0082\u0094\u0082\u0093\u008c\u008a\u0088\u0098\u0093", objArr9);
                File file2 = new File((String) objArr9[0]);
                if (file2.canRead()) {
                    FileReader fileReader2 = new FileReader(file2);
                    BufferedReader bufferedReader2 = new BufferedReader(fileReader2);
                    try {
                        String line2 = bufferedReader2.readLine();
                        int iIndexOf = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0);
                        Object[] objArr10 = new Object[1];
                        i(null, (iIndexOf ^ 128) + ((iIndexOf & 128) << 1), null, "\u009a", objArr10);
                        zEquals = line2.equals((String) objArr10[0]);
                        fileReader2.close();
                        bufferedReader2.close();
                        c = (h + 57) % 128;
                    } catch (Throwable th3) {
                        fileReader2.close();
                        bufferedReader2.close();
                        throw th3;
                    }
                } else {
                    zEquals = false;
                }
            } catch (Exception unused4) {
            }
            if (zEquals) {
                try {
                    int i145 = -(ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
                    Object[] objArr11 = new Object[1];
                    i(null, ((i145 | SignalFilter.MAX_RSSI) << 1) - (i145 ^ SignalFilter.MAX_RSSI), null, "\u008b\u008a\u0097\u0087\u008b\u0081\u008c\u0090\u0088\u008d\u0093\u0087\u008b\u0081\u008c\u0090\u0088\u008d\u0093\u0087\u0086\u0085\u0084\u008e\u0093\u0096\u0084\u008b\u0088\u0084\u0095\u0093\u0082\u0094\u0082\u0093", objArr11);
                    File file3 = new File((String) objArr11[0]);
                    if (file3.canRead()) {
                        FileReader fileReader3 = new FileReader(file3);
                        BufferedReader bufferedReader3 = new BufferedReader(fileReader3);
                        try {
                            String line3 = bufferedReader3.readLine();
                            int i146 = -TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                            Object[] objArr12 = new Object[1];
                            i(null, (i146 ^ SignalFilter.MAX_RSSI) + ((i146 & SignalFilter.MAX_RSSI) << 1), null, "\u009a", objArr12);
                            zEquals2 = line3.equals((String) objArr12[0]);
                            fileReader3.close();
                            bufferedReader3.close();
                            c = (h + 25) % 128;
                        } catch (Throwable th4) {
                            fileReader3.close();
                            bufferedReader3.close();
                            throw th4;
                        }
                    } else {
                        h = (c + 103) % 128;
                        zEquals2 = false;
                    }
                } catch (Exception unused5) {
                }
                if (zEquals2) {
                    int i147 = h;
                    int i148 = (i147 ^ 57) + ((i147 & 57) << 1);
                    c = i148 % 128;
                    if (i148 % 2 != 0) {
                        throw null;
                    }
                    if (str != null) {
                        c = ((i147 ^ 67) + ((i147 & 67) << 1)) % 128;
                        Object[] objArr13 = {new int[]{i}, new int[]{i ^ 20}, str, new int[1]};
                        int iMyTid = Process.myTid();
                        int i149 = ~iMyTid;
                        int i150 = 820512924 + ((iMyTid | 571409158) * (-859)) + (((~(iMyTid | (-66311))) | (~(571409158 | i149))) * 859) + (((~((-156304287) | i149)) | 156237976) * 859);
                        int iMyTid2 = Process.myTid();
                        int i151 = (-2544) + (i150 * (-159));
                        int i152 = ((i150 ^ (-17)) | (i150 & (-17))) * 160;
                        int i153 = (i151 ^ i152) + ((i152 & i151) << 1);
                        int i154 = ~iMyTid2;
                        int i155 = ~((i154 & 16) | (i154 ^ 16));
                        int i156 = ~((i150 ^ 16) | (i150 & 16));
                        int i157 = i153 + (((i155 & i156) | (i155 ^ i156)) * (-160));
                        int i158 = ~((~iMyTid2) | (~i150));
                        int i159 = ((i158 & 16) | (i158 ^ 16)) * 160;
                        int i160 = (i157 ^ i159) + ((i159 & i157) << 1);
                        int i161 = (int) Runtime.getRuntime().totalMemory();
                        int i162 = (i160 * 399) + (i2 * 399);
                        int i163 = ~i160;
                        int i164 = (i163 & i2) | (i163 ^ i2);
                        int i165 = ~i164;
                        int i166 = ~i2;
                        int i167 = ~((i166 ^ i160) | (i166 & i160));
                        int i168 = (i165 & i167) | (i165 ^ i167);
                        int i169 = ~i2;
                        int i170 = ~(i169 | i161);
                        int i171 = ((i168 & i170) | (i168 ^ i170)) * 398;
                        int i172 = (i162 & i171) + (i162 | i171) + (((i2 & i160) | (i160 ^ i2)) * (-1194));
                        int i173 = ~i161;
                        int i174 = ~((i173 & i166) | (i166 ^ i173));
                        int i175 = ~i164;
                        int i176 = (i174 & i175) | (i174 ^ i175);
                        int i177 = ~((i160 & i169) | (i169 ^ i160));
                        int i178 = i172 + (((i176 & i177) | (i176 ^ i177)) * 398);
                        int i179 = i178 << 13;
                        int i180 = (i179 & (~i178)) | ((~i179) & i178);
                        int i181 = i180 ^ (i180 >>> 17);
                        ((int[]) objArr13[r6])[0] = i181 ^ (i181 << 5);
                        return objArr13;
                    }
                }
            }
            Object[] objArr14 = {new int[]{i}, new int[]{i}, null, new int[]{(i | i) & (~(i & i))}};
            int i182 = 629423960 + (((~(130739246 | i)) | (-858452692)) * (-964)) + (((~(130739246 | i83)) | (-938147584)) * (-964));
            int i183 = (i182 ^ i) | (i182 & i);
            int i184 = ~i2;
            int i185 = (i182 * 677) + (i2 * (-675)) + (((i183 & i184) | (i183 ^ i184)) * (-676));
            int i186 = ~((i184 ^ i182) | (i184 & i182));
            int i187 = ~i;
            int i188 = ~(i187 | i182);
            int i189 = -(-(((i186 & i188) | (i186 ^ i188)) * 676));
            int i190 = (i185 & i189) + (i185 | i189);
            int i191 = ~i182;
            int i192 = ~i2;
            int i193 = ~((i191 & i192) | (i191 ^ i192));
            int i194 = ~((i192 & i187) | (i192 ^ i187));
            int i195 = (i193 & i194) | (i193 ^ i194);
            int i196 = ~(i | (i2 & i182) | (i182 ^ i2));
            int i197 = ((i196 & i195) | (i195 ^ i196)) * 676;
            int i198 = (i190 & i197) + (i197 | i190);
            int i199 = i198 << 13;
            int i200 = (i199 & (~i198)) | ((~i199) & i198);
            int i201 = i200 >>> 17;
            int i202 = (i200 | i201) & (~(i200 & i201));
            int i203 = i202 << 5;
            return objArr14;
        } catch (Throwable th5) {
            Throwable cause = th5.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th5;
        }
    }

    private static void i(int[] iArr, int i, String str, String str2, Object[] objArr) throws Throwable {
        String str3 = str2;
        int i2 = $11 + 119;
        $10 = i2 % 128;
        Object obj = str3;
        if (i2 % 2 != 0) {
            throw null;
        }
        if (str3 != null) {
            byte[] bytes = str3.getBytes("ISO-8859-1");
            $11 = ($10 + 97) % 128;
            obj = bytes;
        }
        byte[] bArr = (byte[]) obj;
        char[] charArray = str != null ? str.toCharArray() : str;
        i iVar = new i();
        char[] cArr = a;
        Class cls = Integer.TYPE;
        if (cArr != null) {
            int length = cArr.length;
            char[] cArr2 = new char[length];
            for (int i3 = 0; i3 < length; i3++) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr[i3])};
                    Object objE = e.e(-1324525669);
                    if (objE == null) {
                        objE = e.a((Process.myTid() >> 22) + 282, ((byte) KeyEvent.getModifierMetaStateMask()) + 47, (char) View.combineMeasuredStates(0, 0), 392785538, false, "i", new Class[]{cls});
                    }
                    cArr2[i3] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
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
        Object[] objArr3 = {Integer.valueOf(e)};
        Object objE2 = e.e(-1931699853);
        if (objE2 == null) {
            byte b2 = (byte) (-1);
            byte b3 = (byte) (b2 + 1);
            objE2 = e.a(1679 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), (ViewConfiguration.getScrollBarSize() >> 8) + 20, (char) ((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 8384), 716742762, false, $$g(b2, b3, b3), new Class[]{cls});
        }
        int iIntValue = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
        if (d) {
            int length2 = bArr.length;
            iVar.d = length2;
            char[] cArr3 = new char[length2];
            iVar.a = 0;
            while (true) {
                int i4 = iVar.a;
                int i5 = iVar.d;
                if (i4 >= i5) {
                    objArr[0] = new String(cArr3);
                    return;
                }
                int i10 = $10 + 71;
                $11 = i10 % 128;
                if (i10 % 2 == 0) {
                    cArr3[i4] = (char) (cArr[bArr[(i5 + 1) >>> i4] >>> i] % iIntValue);
                    Object[] objArr4 = {iVar, iVar};
                    Object objE3 = e.e(451187971);
                    if (objE3 == null) {
                        objE3 = e.a((ViewConfiguration.getPressedStateDuration() >> 16) + 236, Gravity.getAbsoluteGravity(0, 0) + 46, (char) (41137 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0)), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                } else {
                    cArr3[i4] = (char) (cArr[bArr[(i5 - 1) - i4] + i] - iIntValue);
                    Object[] objArr5 = {iVar, iVar};
                    Object objE4 = e.e(451187971);
                    if (objE4 == null) {
                        objE4 = e.a(236 - Color.red(0), ExpandableListView.getPackedPositionChild(0L) + 47, (char) (41137 - View.MeasureSpec.makeMeasureSpec(0, 0)), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE4).invoke(null, objArr5);
                }
            }
        } else if (b) {
            int length3 = charArray.length;
            iVar.d = length3;
            char[] cArr4 = new char[length3];
            iVar.a = 0;
            while (true) {
                int i11 = iVar.a;
                int i12 = iVar.d;
                if (i11 >= i12) {
                    objArr[0] = new String(cArr4);
                    return;
                }
                int i13 = $10 + 15;
                $11 = i13 % 128;
                if (i13 % 2 == 0) {
                    cArr4[i11] = (char) (cArr[charArray[(i12 / 0) >> i11] >> i] / iIntValue);
                    Object[] objArr6 = {iVar, iVar};
                    Object objE5 = e.e(451187971);
                    if (objE5 == null) {
                        objE5 = e.a(View.getDefaultSize(0, 0) + 236, 16777262 + Color.rgb(0, 0, 0), (char) (ImageFormat.getBitsPerPixel(0) + 41138), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE5).invoke(null, objArr6);
                } else {
                    cArr4[i11] = (char) (cArr[charArray[(i12 - 1) - i11] - i] - iIntValue);
                    Object[] objArr7 = {iVar, iVar};
                    Object objE6 = e.e(451187971);
                    if (objE6 == null) {
                        objE6 = e.a(TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 237, ImageFormat.getBitsPerPixel(0) + 47, (char) (41136 - ((byte) KeyEvent.getModifierMetaStateMask())), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE6).invoke(null, objArr7);
                }
            }
        } else {
            int length4 = iArr.length;
            iVar.d = length4;
            char[] cArr5 = new char[length4];
            iVar.a = 0;
            while (true) {
                int i14 = iVar.a;
                int i15 = iVar.d;
                if (i14 >= i15) {
                    objArr[0] = new String(cArr5);
                    return;
                } else {
                    cArr5[i14] = (char) (cArr[iArr[(i15 - 1) - i14] - i] - iIntValue);
                    iVar.a = i14 + 1;
                }
            }
        }
    }

    static void init$0() {
        $$a = new byte[]{97, 67, 11, -59};
        $$b = 230;
    }

    static void init$1() {
        $$c = new byte[]{91, 89, 91, -81};
        $$f = 38;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0027  */
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x0029). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0027
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void j(int r5, byte r6, short r7, java.lang.Object[] r8) {
        /*
            int r7 = r7 * 2
            int r7 = 99 - r7
            int r5 = r5 * 3
            int r5 = r5 + 1
            int r6 = r6 * 4
            int r6 = r6 + 4
            byte[] r0 = com.assaabloy.seos.access.domain.PlainSharedSecretKeysetObject.$$a
            byte[] r1 = new byte[r5]
            r2 = 0
            if (r0 != 0) goto L17
            r4 = r7
            r3 = r2
            r7 = r6
            goto L29
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r7
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r5) goto L27
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            r8[r2] = r5
            return
        L27:
            r4 = r0[r6]
        L29:
            int r6 = r6 + 1
            int r7 = r7 + r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.domain.PlainSharedSecretKeysetObject.j(int, byte, short, java.lang.Object[]):void");
    }

    @Override // com.assaabloy.seos.access.domain.SymmetricKeysetObject
    protected List<SymmetricKey> keys(EncryptionAlgorithm encryptionAlgorithm) {
        List<SymmetricKey> listSingletonList = Collections.singletonList(new SymmetricKeyBc(encryptionAlgorithm, this.sharedSecret));
        int i = h + 107;
        c = i % 128;
        if (i % 2 != 0) {
            int i2 = 72 / 0;
        }
        return listSingletonList;
    }
}
