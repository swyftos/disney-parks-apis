package com.assaabloy.seos.access.domain;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.internal.util.DataValidator;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.l;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Random;
import java.util.Set;

/* JADX INFO: loaded from: classes13.dex */
public class WritableSeosObjectBase extends SeosObjectBase implements WritableSeosObject {
    private static final byte[] $$d = null;
    private static final int $$e = 0;
    private static final byte[] $$l = null;
    private static final int $$m = 0;
    private static int $10;
    private static int $11;
    private static int a;
    private static byte[] b;
    private static short[] c;
    private static int d;
    private static int e;
    private static int f;
    private static int g;
    private final AmrObjectPriority amrObjectPriority;
    private final boolean writeEmpty;

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0026). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$n(int r6, byte r7, int r8) {
        /*
            byte[] r0 = com.assaabloy.seos.access.domain.WritableSeosObjectBase.$$l
            int r6 = r6 * 3
            int r6 = r6 + 1
            int r7 = 101 - r7
            int r8 = r8 * 3
            int r8 = 3 - r8
            byte[] r1 = new byte[r6]
            r2 = 0
            if (r0 != 0) goto L14
            r3 = r6
            r4 = r2
            goto L26
        L14:
            r3 = r2
        L15:
            int r4 = r3 + 1
            byte r5 = (byte) r7
            int r8 = r8 + 1
            r1[r3] = r5
            if (r4 != r6) goto L24
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L24:
            r3 = r0[r8]
        L26:
            int r3 = -r3
            int r7 = r7 + r3
            r3 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.domain.WritableSeosObjectBase.$$n(int, byte, int):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        g = 0;
        f = 1;
        e = 1463482881;
        a = 1280141368;
        d = -1660940469;
        b = new byte[]{47, -67, 90, -72, -89, -66, 77, 84, -29, -89, 80, -72, -89, -66, -83, 116, -109, -94, -93, -68, -81, -73, -84, -46, 68, -11, -88, -102, -10, 79, -8, 66, -9, -5, -16, -15, 77, -90, -128, 70, -9, 34, 57, 72, 5, 111, 115, 42, 117, -41, 114, 78, 77, 76, 32, 3, -41, 97, 77, SeosApduFactory.INS_FS_OPS, -114, 42, 57, 113, 42, 115, 60, 53, 126, 79, 78, 77, 34, 122, 61, -35, 72, 66, -9, 66, 36, 40, -67, 48, 32, 115, 120, 35, 121, 43, 74, 36, 120, 110, 48, 32, 38, 121, 100, -30, 114, 34, 124, 99, 53, -42, 118, 111, -43, 89, 78, 113, 94, 112, 70, 103, 93, 113, 10, -125, 93, -63};
    }

    WritableSeosObjectBase(SeosTag seosTag, byte[] bArr, boolean z, AmrObjectPriority amrObjectPriority) {
        super(seosTag, bArr);
        DataValidator.notNull(amrObjectPriority, "amrObjectPriority");
        this.writeEmpty = z;
        this.amrObjectPriority = amrObjectPriority;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0634  */
    /* JADX WARN: Code duplicated, block: B:42:0x063a  */
    public static Object[] e(Context context, int i, int i2, int i3) throws Throwable {
        Object[] objArr;
        boolean zEquals;
        if (context == null) {
            f = (g + 35) % 128;
            Object[] objArr2 = {new int[]{i}, new int[]{i}, null, new int[1]};
            int iMyUid = Process.myUid();
            int i4 = i3 + (((~((~iMyUid) | (-278175825))) * 130) - 1238561552) + (((~(iMyUid | (-278175825))) | 34293258) * 130);
            int i5 = i4 << 13;
            int i10 = ((~i4) & i5) | ((~i5) & i4);
            int i11 = i10 >>> 17;
            int i12 = (i10 | i11) & (~(i10 & i11));
            int i13 = i12 << 5;
            ((int[]) objArr2[3])[0] = ((~i12) & i13) | ((~i13) & i12);
            return objArr2;
        }
        g = (f + 57) % 128;
        try {
            int i14 = -TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0);
            int iUptimeMillis = (int) SystemClock.uptimeMillis();
            int i15 = (i14 * (-405)) + 1424398558;
            int i16 = ~((460821037 & iUptimeMillis) | (460821037 ^ iUptimeMillis));
            int i17 = ~iUptimeMillis;
            int i18 = i17 | i14;
            int i19 = ~((i18 ^ (-460821038)) | (i18 & (-460821038)));
            int i20 = -(-(((i16 ^ i19) | (i19 & i16)) * (-406)));
            int i21 = ((i15 | i20) << 1) - (i20 ^ i15);
            int i22 = -(-((~((460821037 & i17) | (460821037 ^ i17) | i14)) * (-406)));
            int i23 = (i21 ^ i22) + ((i22 & i21) << 1);
            int i24 = ~i14;
            int i25 = ~((i24 & iUptimeMillis) | (i24 ^ iUptimeMillis));
            int i26 = ~((~iUptimeMillis) | (-460821038));
            int i27 = (i23 - (~(-(-(((i25 & i26) | (i25 ^ i26)) * 406))))) - 1;
            short s = (short) ((-13) - (~(-KeyEvent.normalizeMetaState(0))));
            int scrollBarFadeDuration = ViewConfiguration.getScrollBarFadeDuration() >> 16;
            int i28 = (scrollBarFadeDuration ^ 783456506) + ((scrollBarFadeDuration & 783456506) << 1);
            byte b2 = (byte) (121 - (~(-(SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)))));
            int i29 = -Color.blue(0);
            int i30 = i29 * (-755);
            int i31 = (i30 & 15855) + (i30 | 15855);
            int i32 = ~i29;
            int i33 = -(-((~((i32 ^ 20) | (i32 & 20))) * 1512));
            int i34 = (i31 & i33) + (i31 | i33);
            int i35 = ~((i32 ^ 20) | (i32 & 20));
            int i36 = (i29 ^ (-21)) | (i29 & (-21));
            int i37 = ~((i36 ^ i) | (i36 & i));
            int i38 = ((i35 ^ i37) | (i35 & i37)) * (-756);
            int i39 = (i34 & i38) + (i38 | i34);
            int i40 = i29 | (-21);
            int i41 = ~i;
            int i42 = i39 + (((i40 & i41) | (i40 ^ i41)) * 756);
            Object[] objArr3 = new Object[1];
            q(i27, s, i28, b2, i42, objArr3);
            Class<?> cls = Class.forName((String) objArr3[0]);
            int i43 = -TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING);
            int i44 = (i43 ^ (-460821014)) + ((i43 & (-460821014)) << 1);
            int i45 = -(-KeyEvent.getDeadChar(0, 0));
            int i46 = -(ViewConfiguration.getScrollBarSize() >> 8);
            int i47 = ((i46 | 783456512) << 1) - (i46 ^ 783456512);
            byte b3 = (byte) ((-62) - (~ExpandableListView.getPackedPositionGroup(0L)));
            int i48 = -Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING);
            int i49 = (i48 ^ (-22)) + ((i48 & (-22)) << 1);
            Object[] objArr4 = new Object[1];
            q(i44, (short) ((i45 & 98) + (i45 | 98)), i47, b3, i49, objArr4);
            Object objInvoke = cls.getMethod((String) objArr4[0], null).invoke(context, null);
            int tapTimeout = ViewConfiguration.getTapTimeout() >> 16;
            int i50 = (tapTimeout & (-460820996)) + (tapTimeout | (-460820996));
            int i51 = -TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING);
            int iGreen = Color.green(0);
            int i52 = iGreen * (-51);
            int i53 = (i52 ^ (-1426478142)) + ((i52 & (-1426478142)) << 1);
            int i54 = ~i;
            int i55 = (i54 ^ iGreen) | (i54 & iGreen);
            int i56 = -(-((~((i55 ^ 783456506) | (i55 & 783456506))) * 52));
            int i57 = (i53 ^ i56) + ((i56 & i53) << 1);
            int i58 = ~(((-783456507) & i54) | ((-783456507) ^ i54));
            int i59 = ~(((-783456507) ^ iGreen) | ((-783456507) & iGreen));
            int i60 = (i58 ^ i59) | (i58 & i59);
            int i61 = ~i55;
            int i62 = ((i60 & i61) | (i60 ^ i61)) * (-52);
            int i63 = ((i57 | i62) << 1) - (i57 ^ i62);
            int i64 = ~iGreen;
            int i65 = ~((i64 ^ i41) | (i64 & i41));
            int i66 = ~((i64 & 783456506) | (i64 ^ 783456506));
            int i67 = ((i66 & i65) | (i65 ^ i66)) * 52;
            int i68 = (i63 & i67) + (i67 | i63);
            int i69 = -(ViewConfiguration.getLongPressTimeout() >> 16);
            int threadPriority = Process.getThreadPriority(0);
            int i70 = -(((threadPriority & 20) + (threadPriority | 20)) >> 6);
            int iActiveCount = Thread.activeCount();
            int i71 = i70 * (-751);
            int i72 = (i71 & 15771) + (i71 | 15771);
            int i73 = ~i70;
            int i74 = ~((i73 ^ 20) | (i73 & 20));
            int i75 = ~i70;
            int i76 = ~((i75 ^ iActiveCount) | (i75 & iActiveCount));
            int i77 = (i72 - (~(-(-(((i74 ^ i76) | (i76 & i74)) * 1504))))) - 1;
            int i78 = i75 | (-21);
            int i79 = i77 + ((~((i78 & iActiveCount) | (i78 ^ iActiveCount))) * (-1504));
            int i80 = ~((i73 ^ (-21)) | (i73 & (-21)));
            int i81 = ~((20 ^ i70) | (20 & i70));
            int i82 = -(-(((i80 & i81) | (i80 ^ i81)) * 752));
            int i83 = (i79 ^ i82) + ((i82 & i79) << 1);
            Object[] objArr5 = new Object[1];
            q(i50, (short) ((i51 & (-54)) + (i51 | (-54))), i68, (byte) (((i69 | (-42)) << 1) - (i69 ^ (-42))), i83, objArr5);
            Class<?> cls2 = Class.forName((String) objArr5[0]);
            int i84 = -(-AndroidCharacter.getMirror('0'));
            int i85 = (i84 & (-460821010)) + (i84 | (-460821010));
            int i86 = -(ViewConfiguration.getTouchSlop() >> 8);
            int i87 = i86 * (-375);
            int i88 = (i87 & (-36375)) + (i87 | (-36375));
            int i89 = ~i86;
            int i90 = ~((i89 & (-98)) | (i89 ^ (-98)));
            int i91 = i88 + (((i90 & i) | (i ^ i90) | (~(i86 | 97))) * 376);
            int i92 = ~((i41 ^ i86) | (i41 & i86));
            int i93 = ~((i86 ^ 97) | (i86 & 97));
            short s2 = (short) (((i91 + (((i92 & i93) | (i92 ^ i93)) * (-376))) - (~(((~((~i86) | i)) | 97) * 376))) - 1);
            int maximumDrawingCacheSize = (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 783456511;
            int i94 = -(ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
            int i95 = i94 * (-51);
            int i96 = (i95 ^ (-2915)) + ((i95 & (-2915)) << 1);
            int i97 = i41 | i94;
            int i98 = -(-((~((i97 & (-55)) | (i97 ^ (-55)))) * 52));
            int i99 = (i96 & i98) + (i98 | i96);
            int i100 = ~((54 & i54) | (54 ^ i54));
            int i101 = ~((54 & i94) | (54 ^ i94));
            int i102 = (i100 & i101) | (i100 ^ i101);
            int i103 = ~(i41 | i94);
            int i104 = -(-(((i102 & i103) | (i102 ^ i103)) * (-52)));
            int i105 = (i99 ^ i104) + ((i104 & i99) << 1);
            int i106 = ~i94;
            int i107 = -(-(((~((~i94) | (-55))) | (~((i106 & i54) | (i106 ^ i54)))) * 52));
            byte b4 = (byte) (((i105 | i107) << 1) - (i107 ^ i105));
            byte modifierMetaStateMask = (byte) KeyEvent.getModifierMetaStateMask();
            int elapsedCpuTime = (int) Process.getElapsedCpuTime();
            int i108 = modifierMetaStateMask * 51;
            int i109 = (i108 & 980) + (i108 | 980);
            int i110 = -(-(((modifierMetaStateMask ^ elapsedCpuTime) | (modifierMetaStateMask & elapsedCpuTime)) * (-50)));
            int i111 = (i109 & i110) + (i110 | i109);
            int i112 = ~modifierMetaStateMask;
            int i113 = (i112 & 19) | (i112 ^ 19);
            int i114 = ~((i113 & elapsedCpuTime) | (i113 ^ elapsedCpuTime));
            int i115 = ~elapsedCpuTime;
            int i116 = (19 ^ i115) | (i115 & 19);
            int i117 = (i111 - (~((i114 | (~((i116 ^ modifierMetaStateMask) | (i116 & modifierMetaStateMask)))) * 50))) - 1;
            int i118 = ~elapsedCpuTime;
            int i119 = ~(19 | i118);
            int i120 = ~((19 ^ modifierMetaStateMask) | (19 & modifierMetaStateMask));
            int i121 = (i119 ^ i120) | (i119 & i120);
            int i122 = ~((modifierMetaStateMask & i118) | (i118 ^ modifierMetaStateMask));
            int i123 = (i117 - (~(-(-(((i122 & i121) | (i121 ^ i122)) * 50))))) - 1;
            Object[] objArr6 = new Object[1];
            q(i85, s2, maximumDrawingCacheSize, b4, i123, objArr6);
            if ((cls2.getField((String) objArr6[0]).getInt(objInvoke) & 2) != 0) {
                int i124 = g;
                f = ((i124 ^ 23) + ((i124 & 23) << 1)) % 128;
                f = (((i124 | 87) << 1) - (i124 ^ 87)) % 128;
                objArr = new Object[]{new int[]{i}, new int[]{i ^ 1}, null, new int[]{((~i) & i) | ((~i) & i)}};
                int i125 = (-812477592) + (((~(60201356 | i)) | (-787914802)) * (-964)) + (((~(60201356 | i41)) | (-804698558)) * (-964));
                int i126 = -(-(i125 * 263));
                int i127 = (((-8368) | i126) << 1) - (i126 ^ (-8368));
                int i128 = ~(((-17) & i125) | ((-17) ^ i125));
                int i129 = ~i125;
                int i130 = ~(i129 | 16);
                int i131 = (i128 & i130) | (i128 ^ i130);
                int i132 = ~((i129 ^ i) | (i129 & i));
                int i133 = ((i131 & i132) | (i131 ^ i132)) * 262;
                int i134 = (i127 ^ i133) + ((i133 & i127) << 1);
                int i135 = ~i125;
                int i136 = -(-((~(i135 | 16)) * (-786)));
                int i137 = ~(i135 | i41);
                int i138 = ~((i125 & (-17)) | ((-17) ^ i125));
                int i139 = (i137 & i138) | (i137 ^ i138);
                int i140 = ~((i129 & 16) | (i129 ^ 16));
                int i141 = (i134 & i136) + (i136 | i134) + (((i139 & i140) | (i139 ^ i140)) * 262);
                int i142 = ((i3 | i141) << 1) - (i3 ^ i141);
                int i143 = i142 << 13;
                int i144 = ((~i142) & i143) | ((~i143) & i142);
                int i145 = i144 >>> 17;
                int i146 = ((~i144) & i145) | ((~i145) & i144);
                int i147 = i146 << 5;
            } else {
                objArr = new Object[]{new int[]{i}, new int[]{i}, null, new int[1]};
                int i148 = ~(((int) Runtime.getRuntime().maxMemory()) | (-38609685));
                int i149 = ((((-804072382) | i148) * (-196)) - 1958484024) + ((i148 | 765462697) * 196);
                int i150 = (i3 - (~((i149 << 1) - i149))) - 1;
                int i151 = i150 << 13;
                int i152 = ((~i150) & i151) | ((~i151) & i150);
                int i153 = i152 ^ (i152 >>> 17);
                int i154 = i153 << 5;
                ((int[]) objArr[3])[0] = (i153 | i154) & (~(i153 & i154));
                int i155 = f;
                g = ((i155 ^ 51) + ((i155 & 51) << 1)) % 128;
            }
            if (((int[]) objArr[1])[0] != i) {
                int i156 = f + 13;
                g = i156 % 128;
                if (i156 % 2 == 0) {
                    return objArr;
                }
                throw null;
            }
            try {
                Object objE = e.e(1423865670);
                if (objE == null) {
                    int absoluteGravity = Gravity.getAbsoluteGravity(0, 0) + 1796;
                    int i157 = 21 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1));
                    char c2 = (char) (1 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)));
                    byte b5 = (byte) 0;
                    byte b10 = (byte) (b5 + 1);
                    Object[] objArr7 = new Object[1];
                    r(b5, b10, (byte) (b10 - 1), objArr7);
                    objE = e.a(absoluteGravity, i157, c2, -222671265, false, (String) objArr7[0], new Class[0]);
                }
                Set set = (Set) ((Method) objE).invoke(null, null);
                Object objE2 = e.e(-1759989526);
                if (objE2 == null) {
                    int defaultSize = 1796 - View.getDefaultSize(0, 0);
                    int iRgb = Color.rgb(0, 0, 0) + 16777236;
                    char scrollBarSize = (char) (ViewConfiguration.getScrollBarSize() >> 8);
                    byte b11 = (byte) 0;
                    byte b12 = (byte) (b11 + 2);
                    Object[] objArr8 = new Object[1];
                    r(b11, b12, (byte) (b12 - 2), objArr8);
                    objE2 = e.a(defaultSize, iRgb, scrollBarSize, 830245363, false, (String) objArr8[0], null);
                }
                if (!set.contains(((Field) objE2).get(null))) {
                    int i158 = g + 83;
                    f = i158 % 128;
                    if (i158 % 2 == 0) {
                        Object objE3 = e.e(-1758142484);
                        if (objE3 == null) {
                            int i159 = 1796 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
                            int iIndexOf = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 21;
                            char cIndexOf = (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 1);
                            byte b13 = (byte) 0;
                            byte b14 = b13;
                            Object[] objArr9 = new Object[1];
                            r(b13, b14, b14, objArr9);
                            objE3 = e.a(i159, iIndexOf, cIndexOf, 827385589, false, (String) objArr9[0], null);
                        }
                        set.contains(((Field) objE3).get(null));
                        throw null;
                    }
                    Object objE4 = e.e(-1758142484);
                    if (objE4 == null) {
                        int iNormalizeMetaState = KeyEvent.normalizeMetaState(0) + 1796;
                        int size = 20 - View.MeasureSpec.getSize(0);
                        char fadingEdgeLength = (char) (ViewConfiguration.getFadingEdgeLength() >> 16);
                        byte b15 = (byte) 0;
                        byte b16 = b15;
                        Object[] objArr10 = new Object[1];
                        r(b15, b16, b16, objArr10);
                        objE4 = e.a(iNormalizeMetaState, size, fadingEdgeLength, 827385589, false, (String) objArr10[0], null);
                    }
                    if (set.contains(((Field) objE4).get(null))) {
                        if (Build.VERSION.SDK_INT == 30) {
                            g = (f + 71) % 128;
                            Object[] objArr11 = {new int[]{i}, new int[]{i}, null, new int[]{i ^ (i << 5)}};
                            int i160 = -(-(1985365444 + (((-346028117) | i) * 376) + (((~(201158460 | i41)) | (-536870781)) * (-376)) + (((~(i | (-201158461))) | 526554984) * 376)));
                            int i161 = ((i3 | i160) << 1) - (i160 ^ i3);
                            int i162 = (i161 << 13) ^ i161;
                            int i163 = i162 >>> 17;
                            int i164 = (i162 | i163) & (~(i162 & i163));
                            return objArr11;
                        }
                    }
                } else if (Build.VERSION.SDK_INT == 30) {
                    g = (f + 71) % 128;
                    Object[] objArr12 = {new int[]{i}, new int[]{i}, null, new int[]{i164 ^ (i164 << 5)}};
                    int i165 = -(-(1985365444 + (((-346028117) | i) * 376) + (((~(201158460 | i41)) | (-536870781)) * (-376)) + (((~(i | (-201158461))) | 526554984) * 376)));
                    int i166 = ((i3 | i165) << 1) - (i165 ^ i3);
                    int i167 = (i166 << 13) ^ i166;
                    int i168 = i167 >>> 17;
                    int i169 = (i167 | i168) & (~(i167 & i168));
                    return objArr12;
                }
                if ((i2 & 32) == 0) {
                    try {
                        if (Build.VERSION.SDK_INT > 33) {
                            Process.getStartUptimeMillis();
                            int iIndexOf2 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING);
                            int iMyPid = Process.myPid();
                            int i170 = iIndexOf2 * (-1975);
                            int i171 = (i170 & (-485393097)) + (i170 | (-485393097));
                            int i172 = ~iIndexOf2;
                            int i173 = ~((i172 & (-460820957)) | (i172 ^ (-460820957)));
                            int i174 = (i171 - (~(-(-(((i173 & iMyPid) | (iMyPid ^ i173)) * 988))))) - 1;
                            int i175 = ~(460820956 | iIndexOf2);
                            int i176 = ~iMyPid;
                            int i177 = (i175 | (~((i176 ^ iIndexOf2) | (i176 & iIndexOf2)))) * (-1976);
                            int i178 = (i174 ^ i177) + ((i177 & i174) << 1);
                            int i179 = ~((~iIndexOf2) | (-460820957));
                            int i180 = ~((iMyPid & 460820956) | (460820956 ^ iMyPid));
                            int i181 = ((i179 & i180) | (i179 ^ i180) | (~((i176 ^ (-460820957)) | (i176 & (-460820957))))) * 988;
                            int i182 = ((i178 | i181) << 1) - (i181 ^ i178);
                            short s3 = (short) ((-47) - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)));
                            int i183 = -(-TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING));
                            int i184 = (i183 & 783456456) + (i183 | 783456456);
                            int tapTimeout2 = ViewConfiguration.getTapTimeout() >> 16;
                            int elapsedCpuTime2 = (int) Process.getElapsedCpuTime();
                            int i185 = ~elapsedCpuTime2;
                            int i186 = ~(((-38) ^ i185) | ((-38) & i185));
                            int i187 = ~tapTimeout2;
                            int i188 = ~((i187 ^ elapsedCpuTime2) | (i187 & elapsedCpuTime2));
                            int i189 = (i186 & i188) | (i186 ^ i188);
                            int i190 = ~(i185 | tapTimeout2);
                            int i191 = ((tapTimeout2 * (-958)) - 35446) + (((i189 & i190) | (i189 ^ i190)) * 959);
                            int i192 = -(-((~((tapTimeout2 ^ 37) | (tapTimeout2 & 37))) * (-959)));
                            int i193 = (i191 ^ i192) + ((i191 & i192) << 1);
                            int i194 = ~(i187 | i185);
                            int i195 = ~((-38) | elapsedCpuTime2);
                            int i196 = (i194 & i195) | (i194 ^ i195);
                            int i197 = ~((tapTimeout2 & elapsedCpuTime2) | (tapTimeout2 ^ elapsedCpuTime2));
                            int i198 = ((i197 & i196) | (i196 ^ i197)) * 959;
                            int i199 = -(ViewConfiguration.getEdgeSlop() >> 16);
                            int i200 = (i199 & (-21)) + (i199 | (-21));
                            Object[] objArr13 = new Object[1];
                            q(i182, s3, i184, (byte) (((i193 | i198) << 1) - (i198 ^ i193)), i200, objArr13);
                            try {
                                Object[] objArr14 = {(String) objArr13[0]};
                                Object objE5 = e.e(773850162);
                                if (objE5 == null) {
                                    int defaultSize2 = View.getDefaultSize(0, 0) + 2099;
                                    int iLastIndexOf = 18 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
                                    char capsMode = (char) (60986 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0));
                                    byte b17 = (byte) 0;
                                    byte b18 = (byte) (b17 + 1);
                                    Object[] objArr15 = new Object[1];
                                    r(b17, b18, (byte) (b18 - 1), objArr15);
                                    objE5 = e.a(defaultSize2, iLastIndexOf, capsMode, -2008793813, false, (String) objArr15[0], new Class[]{String.class});
                                }
                                long jLongValue = ((Long) ((Method) objE5).invoke(null, objArr14)).longValue();
                                long j = -151156579;
                                long j2 = (((long) (-433)) * j) + (((long) (-216)) * jLongValue);
                                long j3 = 217;
                                long j4 = -1;
                                long j5 = j ^ j4;
                                long j10 = i;
                                long j11 = j10 ^ j4;
                                long j12 = jLongValue ^ j4;
                                long j13 = j2 + ((((j5 | j11) ^ j4) | ((j12 | j10) ^ j4)) * j3) + (j3 * (((j5 | j12) ^ j4) | ((j5 | j10) ^ j4))) + (j3 * (((j12 | j11) ^ j4) | j)) + ((long) 1059691027);
                                int i201 = ((int) (j13 >> 32)) & (1113024810 + (((~(1730986314 | i)) | 10240 | (~((-1126754571) | i))) * (-754)) + (((~((-10241) | i)) | (~((-1126744331) | i41))) * (-754)) + ((1730986314 | i41) * 754));
                                int i202 = (int) j13;
                                int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
                                int i203 = i202 & ((-1704616964) + (((~(710593191 | iFreeMemory)) | (-2147147696)) * 305) + (((~((~iFreeMemory) | 710593191)) | (-2147147695)) * 305));
                                if (((i201 & i203) | (i201 ^ i203)) == 1) {
                                    f = (g + 71) % 128;
                                    zEquals = true;
                                } else {
                                    g = (f + 125) % 128;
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
                            int iLastIndexOf2 = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
                            int i204 = iLastIndexOf2 * 399;
                            int i205 = ((i204 | 816043456) << 1) - (i204 ^ 816043456);
                            int i206 = ~iLastIndexOf2;
                            int i207 = ~((i206 & (-460820928)) | (i206 ^ (-460820928)));
                            int i208 = ~(460820927 | iLastIndexOf2);
                            int i209 = (i207 & i208) | (i207 ^ i208);
                            int i210 = ~((460820927 ^ i) | (460820927 & i));
                            int i211 = -(-(((i209 & i210) | (i209 ^ i210)) * 398));
                            int i212 = (i205 & i211) + (i211 | i205) + (((iLastIndexOf2 ^ (-460820928)) | (iLastIndexOf2 & (-460820928))) * (-1194));
                            int i213 = ~((460820927 ^ i54) | (460820927 & i54));
                            int i214 = ~iLastIndexOf2;
                            int i215 = ~(((-460820928) & i214) | (i214 ^ (-460820928)));
                            int i216 = (i213 & i215) | (i213 ^ i215);
                            int i217 = ~((iLastIndexOf2 & 460820927) | (460820927 ^ iLastIndexOf2));
                            int i218 = -(-(((i217 & i216) | (i216 ^ i217)) * 398));
                            int i219 = ((i212 | i218) << 1) - (i218 ^ i212);
                            short s4 = (short) (25 - (~View.MeasureSpec.getSize(0)));
                            int iRgb2 = Color.rgb(0, 0, 0);
                            int priority = Thread.currentThread().getPriority();
                            int i220 = iRgb2 * (-112);
                            int i221 = (i220 & 568134448) + (i220 | 568134448);
                            int i222 = ~priority;
                            int i223 = ~(((-800233740) & i222) | ((-800233740) ^ i222));
                            int i224 = -(-(((i223 & iRgb2) | (iRgb2 ^ i223)) * 226));
                            int i225 = (i221 & i224) + (i224 | i221);
                            int i226 = ~iRgb2;
                            int i227 = ~((800233739 & i226) | (i226 ^ 800233739));
                            int i228 = ~((i226 & priority) | (i226 ^ priority));
                            int i229 = (i228 & i227) | (i227 ^ i228);
                            int i230 = (i222 & (-800233740)) | ((-800233740) ^ i222);
                            int i231 = ~((iRgb2 & i230) | (i230 ^ iRgb2));
                            int i232 = ((i231 & i229) | (i229 ^ i231)) * (-113);
                            int i233 = (i225 & i232) + (i232 | i225);
                            int i234 = -(-((~(((-800233740) ^ priority) | (priority & (-800233740)))) * 113));
                            int i235 = (i233 ^ i234) + ((i234 & i233) << 1);
                            int i236 = (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
                            int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
                            int i237 = i236 * (-501);
                            int i238 = (i237 & 58851) + (i237 | 58851);
                            int i239 = ~(((-118) ^ startElapsedRealtime) | ((-118) & startElapsedRealtime));
                            int i240 = ~((i236 ^ 117) | (i236 & 117));
                            int i241 = ((i239 & i240) | (i239 ^ i240)) * (-502);
                            int i242 = (i238 & i241) + (i241 | i238);
                            int i243 = (-118) | (~startElapsedRealtime);
                            int i244 = (~((i243 & i236) | (i243 ^ i236))) * (-502);
                            int i245 = (i242 ^ i244) + ((i244 & i242) << 1);
                            int i246 = ~i236;
                            int i247 = ~((i246 & startElapsedRealtime) | (i246 ^ startElapsedRealtime));
                            int i248 = -(-(((i247 & (-118)) | ((-118) ^ i247)) * 502));
                            byte b19 = (byte) (((i245 | i248) << 1) - (i248 ^ i245));
                            int iAlpha = Color.alpha(0);
                            int i249 = iAlpha * (-515);
                            int i250 = ((i249 | (-10857)) << 1) - (i249 ^ (-10857));
                            int i251 = ~((20 ^ i) | (20 & i));
                            int i252 = ~((i41 ^ iAlpha) | (i41 & iAlpha));
                            int i253 = (i251 & i252) | (i251 ^ i252);
                            int i254 = ~(i54 | (-21));
                            int i255 = ((i253 & i254) | (i253 ^ i254)) * (-516);
                            int i256 = (i250 ^ i255) + ((i255 & i250) << 1);
                            int i257 = ~iAlpha;
                            int i258 = (i257 ^ 20) | (i257 & 20);
                            int i259 = -(-(((~((i258 & i) | (i258 ^ i))) | (~((i257 ^ i41) | (i257 & i41) | (-21)))) * 516));
                            int i260 = (i256 ^ i259) + ((i259 & i256) << 1) + (((~((i257 & (-21)) | (i257 ^ (-21)))) | i254) * 516);
                            Object[] objArr16 = new Object[1];
                            q(i219, s4, i235, b19, i260, objArr16);
                            try {
                                Object[] objArr17 = {(String) objArr16[0]};
                                Object objE6 = e.e(-1308941490);
                                if (objE6 == null) {
                                    int i261 = 977 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1));
                                    int scrollDefaultDelay = (ViewConfiguration.getScrollDefaultDelay() >> 16) + 19;
                                    char c3 = (char) ((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 8784);
                                    byte b20 = (byte) 0;
                                    byte b21 = (byte) (b20 + 2);
                                    Object[] objArr18 = new Object[1];
                                    r(b20, b21, (byte) (b21 - 2), objArr18);
                                    objE6 = e.a(i261, scrollDefaultDelay, c3, 396302935, false, (String) objArr18[0], new Class[]{String.class});
                                }
                                Object objInvoke2 = ((Method) objE6).invoke(null, objArr17);
                                int i262 = -Color.alpha(0);
                                int iMyPid2 = Process.myPid();
                                int i263 = i262 * 522;
                                int i264 = (i263 & (-891292256)) + (i263 | (-891292256));
                                int i265 = ~iMyPid2;
                                int i266 = ~(i265 | (-460820916));
                                int i267 = i264 + (((i266 & i262) | (i262 ^ i266)) * (-1042));
                                int i268 = -(-((iMyPid2 | (-460820916)) * 521));
                                int i269 = ((i267 | i268) << 1) - (i267 ^ i268);
                                int i270 = ~i262;
                                int i271 = ~((i270 & 460820915) | (i270 ^ 460820915));
                                int i272 = ~i262;
                                int i273 = ~((iMyPid2 & i272) | (i272 ^ iMyPid2));
                                int i274 = (i273 & i271) | (i271 ^ i273);
                                int i275 = ~((i262 & i265) | (i265 ^ i262) | (-460820916));
                                int i276 = ((i275 & i274) | (i274 ^ i275)) * 521;
                                int i277 = (i269 & i276) + (i276 | i269);
                                int i278 = (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1));
                                int i279 = i278 * (-518);
                                int i280 = (i279 & (-19166)) + (i279 | (-19166));
                                int i281 = ~i278;
                                int i282 = -(-(((~((i281 & i54) | (i281 ^ i54))) | 37) * 519));
                                int i283 = ((i280 | i282) << 1) - (i282 ^ i280);
                                int i284 = ~i278;
                                int i285 = ~((i284 & i41) | (i284 ^ i41) | 37);
                                int i286 = ~(i278 | 37 | i);
                                int i287 = ((i285 & i286) | (i285 ^ i286)) * (-519);
                                int i288 = (i283 & i287) + (i287 | i283);
                                int i289 = ~((i ^ 37) | (i & 37));
                                int i290 = ((i278 & i289) | (i278 ^ i289)) * 519;
                                short s10 = (short) ((i288 ^ i290) + ((i290 & i288) << 1));
                                int i291 = -(ViewConfiguration.getTouchSlop() >> 8);
                                int i292 = (i291 ^ 783456458) + ((i291 & 783456458) << 1);
                                int i293 = -((byte) KeyEvent.getModifierMetaStateMask());
                                int i294 = (int) Runtime.getRuntime().totalMemory();
                                int i295 = (i293 * (-300)) - 22952;
                                int i296 = (i293 ^ (-76)) | (i293 & (-76));
                                int i297 = -(-((~((i296 & i294) | (i296 ^ i294))) * (-301)));
                                int i298 = ((i295 | i297) << 1) - (i295 ^ i297);
                                int i299 = ~((75 & i294) | (75 ^ i294));
                                int i300 = ~i294;
                                int i301 = ~((i300 & i293) | (i300 ^ i293));
                                int i302 = -(-(((i299 & i301) | (i299 ^ i301)) * (-301)));
                                int i303 = (i298 ^ i302) + ((i302 & i298) << 1);
                                int i304 = ~i293;
                                int i305 = ~((i304 & i294) | (i304 ^ i294));
                                int i306 = -(-(((i305 & 75) | (75 ^ i305)) * 301));
                                byte b22 = (byte) (((i303 | i306) << 1) - (i306 ^ i303));
                                int i307 = -KeyEvent.getDeadChar(0, 0);
                                int i308 = i307 * (-183);
                                int i309 = (i308 ^ (-3885)) + ((i308 & (-3885)) << 1);
                                int i310 = ~i307;
                                int i311 = i309 + (((~((i310 ^ (-21)) | (i310 & (-21)))) | (~(i41 | (-21)))) * 184);
                                int i312 = ~((20 & i307) | (20 ^ i307));
                                int i313 = ((i312 & i) | (i ^ i312)) * (-184);
                                Object[] objArr19 = new Object[1];
                                q(i277, s10, i292, b22, (((i311 ^ i313) + ((i313 & i311) << 1)) - (~(-(-((~((i310 ^ i41) | (i310 & i41))) * 184))))) - 1, objArr19);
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
                    if (zEquals) {
                        Object[] objArr20 = {new int[]{i}, new int[]{(~(i & 10)) & (i | 10)}, null, new int[1]};
                        int i314 = 1752089220 + (((~((-992673091) | i41)) | 807405890 | (~(264959645 | i41))) * (-1136)) + (((~((-992673091) | i)) | (~(264959645 | i)) | (~((-79692446) | i41))) * (-568)) + (((~(992673090 | i41)) | (~((-264959646) | i41)) | (~(i | (-807405891)))) * 568) + 16;
                        int iNextInt = new Random().nextInt(1845085041);
                        int i315 = i314 * 491;
                        int i316 = -(-(i3 * (-489)));
                        int i317 = ((i315 | i316) << 1) - (i315 ^ i316);
                        int i318 = ~i314;
                        int i319 = ~i3;
                        int i320 = (i318 ^ i319) | (i318 & i319);
                        int i321 = ~iNextInt;
                        int i322 = i317 + (((i320 & i321) | (i320 ^ i321)) * (-490));
                        int i323 = ~((i319 ^ i314) | (i314 & i319));
                        int i324 = ~((iNextInt & i319) | (i319 ^ iNextInt));
                        int i325 = ((i324 & i323) | (i323 ^ i324)) * 490;
                        int i326 = ((i322 | i325) << 1) - (i325 ^ i322);
                        int i327 = -(-(i318 * 490));
                        int i328 = (i326 & i327) + (i327 | i326);
                        int i329 = i328 << 13;
                        int i330 = (i329 | i328) & (~(i328 & i329));
                        int i331 = i330 >>> 17;
                        int i332 = ((~i330) & i331) | ((~i331) & i330);
                        ((int[]) objArr20[3])[0] = i332 ^ (i332 << 5);
                        int i333 = g;
                        int i334 = ((i333 | 69) << 1) - (i333 ^ 69);
                        f = i334 % 128;
                        if (i334 % 2 != 0) {
                            return objArr20;
                        }
                        throw null;
                    }
                }
                Object[] objArr21 = {new int[]{i}, new int[]{i}, null, new int[]{i ^ (i << 5)}};
                int i335 = (-263429277) + (((~((-702463022) | i41)) | 25250423) * (-602)) + (((~(i | (-702463022))) | 25167909 | (~(702545535 | i41))) * (-301)) + ((~(i41 | 25250423)) * 301);
                int i336 = -(-((i335 << 1) - i335));
                int i337 = (i3 & i336) + (i336 | i3);
                int i338 = i337 << 13;
                int i339 = (i338 | i337) & (~(i337 & i338));
                int i340 = i339 ^ (i339 >>> 17);
                int i341 = f;
                g = (((i341 | 11) << 1) - (i341 ^ 11)) % 128;
                return objArr21;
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

    static void init$0() {
        $$d = new byte[]{53, 95, -118, -67};
        $$e = 210;
    }

    static void init$1() {
        $$l = new byte[]{52, 17, -59, 1};
        $$m = 4;
    }

    private static void q(int i, short s, int i2, byte b2, int i3, Object[] objArr) throws Throwable {
        int i4;
        int i5;
        long j;
        int i10;
        int i11;
        int length;
        byte[] bArr;
        int i12;
        l lVar = new l();
        StringBuilder sb = new StringBuilder();
        int i13 = 2;
        try {
            int i14 = 1;
            Object[] objArr2 = {Integer.valueOf(i3), Integer.valueOf(a)};
            int i15 = 0;
            Object objE = e.e(1036609180);
            Class cls = Integer.TYPE;
            int i16 = 4;
            if (objE == null) {
                int keyRepeatTimeout = (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 1142;
                int maximumFlingVelocity = (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 19;
                char c2 = (char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 1);
                byte b3 = (byte) ($$m - 4);
                byte b4 = $$l[3];
                objE = e.a(keyRepeatTimeout, maximumFlingVelocity, c2, -1683136635, false, $$n(b3, b4, (byte) (b4 - 1)), new Class[]{cls, cls});
            }
            int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
            int i17 = iIntValue == -1 ? 1 : 0;
            if (i17 != 0) {
                $11 = ($10 + 51) % 128;
                byte[] bArr2 = b;
                if (bArr2 != null) {
                    int length2 = bArr2.length;
                    j = -4629929882874451924L;
                    byte[] bArr3 = new byte[length2];
                    int i18 = 0;
                    while (i18 < length2) {
                        int i19 = $10 + 119;
                        $11 = i19 % 128;
                        if (i19 % i13 == 0) {
                            Object[] objArr3 = {Integer.valueOf(bArr2[i18])};
                            Object objE2 = e.e(-1408393621);
                            if (objE2 == null) {
                                int longPressTimeout = (ViewConfiguration.getLongPressTimeout() >> 16) + 1348;
                                int packedPositionGroup = 19 - ExpandableListView.getPackedPositionGroup(0L);
                                char longPressTimeout2 = (char) (40574 - (ViewConfiguration.getLongPressTimeout() >> 16));
                                byte b5 = (byte) ($$m - 4);
                                byte b10 = b5;
                                objE2 = e.a(longPressTimeout, packedPositionGroup, longPressTimeout2, 174696306, false, $$n(b5, b10, b10), new Class[]{cls});
                            }
                            bArr3[i18] = ((Byte) ((Method) objE2).invoke(null, objArr3)).byteValue();
                        } else {
                            i14 = i14;
                            i15 = i15;
                            i16 = i16;
                            Object[] objArr4 = {Integer.valueOf(bArr2[i18])};
                            Object objE3 = e.e(-1408393621);
                            if (objE3 == null) {
                                int bitsPerPixel = 1347 - ImageFormat.getBitsPerPixel(i15);
                                int i20 = 19 - (AudioTrack.getMinVolume() > 0 ? 1 : (AudioTrack.getMinVolume() == 0 ? 0 : -1));
                                char c3 = (char) (40574 - (CdmaCellLocation.convertQuartSecToDecDegrees(i15) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(i15) == 0.0d ? 0 : -1)));
                                byte b11 = (byte) ($$m - 4);
                                byte b12 = b11;
                                objE3 = e.a(bitsPerPixel, i20, c3, 174696306, false, $$n(b11, b12, b12), new Class[]{cls});
                            }
                            bArr3[i18] = ((Byte) ((Method) objE3).invoke(null, objArr4)).byteValue();
                            i18++;
                        }
                        i14 = i14;
                        i16 = i16;
                        i15 = i15;
                        i13 = 2;
                    }
                    bArr2 = bArr3;
                } else {
                    j = -4629929882874451924L;
                }
                i4 = i14;
                int i21 = i15;
                i5 = i16;
                if (bArr2 != null) {
                    byte[] bArr4 = b;
                    Object[] objArr5 = new Object[2];
                    objArr5[i4] = Integer.valueOf(e);
                    objArr5[i21] = Integer.valueOf(i);
                    Object objE4 = e.e(1036609180);
                    if (objE4 == null) {
                        int deadChar = 1142 - KeyEvent.getDeadChar(i21, i21);
                        int packedPositionChild = ExpandableListView.getPackedPositionChild(0L) + 20;
                        char cResolveSize = (char) View.resolveSize(i21, i21);
                        byte b13 = (byte) ($$m - 4);
                        byte b14 = $$l[3];
                        objE4 = e.a(deadChar, packedPositionChild, cResolveSize, -1683136635, false, $$n(b13, b14, (byte) (b14 - 1)), new Class[]{cls, cls});
                    }
                    iIntValue = (byte) (((byte) (((long) bArr4[((Integer) ((Method) objE4).invoke(null, objArr5)).intValue()]) ^ j)) + ((int) (((long) a) ^ j)));
                } else {
                    iIntValue = (short) (((short) (((long) c[i + ((int) (((long) e) ^ j))]) ^ j)) + ((int) (((long) a) ^ j)));
                }
            } else {
                i4 = 1;
                i5 = 4;
                j = -4629929882874451924L;
            }
            if (iIntValue > 0) {
                lVar.c = ((i + iIntValue) - 2) + ((int) (((long) e) ^ j)) + i17;
                int i22 = d;
                Object[] objArr6 = new Object[i5];
                objArr6[r12] = sb;
                objArr6[2] = Integer.valueOf(i22);
                objArr6[i4] = Integer.valueOf(i2);
                objArr6[0] = lVar;
                Object objE5 = e.e(-1850415226);
                if (objE5 == null) {
                    int touchSlop = 2158 - (ViewConfiguration.getTouchSlop() >> 8);
                    int size = 20 - View.MeasureSpec.getSize(0);
                    char cIndexOf = (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 9701);
                    byte b15 = (byte) ($$m - 4);
                    byte b16 = (byte) (b15 + 3);
                    objE5 = e.a(touchSlop, size, cIndexOf, 936435359, false, $$n(b15, b16, (byte) (b16 - 3)), new Class[]{Object.class, cls, cls, Object.class});
                }
                ((StringBuilder) ((Method) objE5).invoke(null, objArr6)).append(lVar.b);
                lVar.a = lVar.b;
                byte[] bArr5 = b;
                if (bArr5 != null) {
                    int i23 = $11 + 71;
                    $10 = i23 % 128;
                    if (i23 % 2 != 0) {
                        length = bArr5.length;
                        bArr = new byte[length];
                        i12 = i4;
                    } else {
                        length = bArr5.length;
                        bArr = new byte[length];
                        i12 = 0;
                    }
                    while (i12 < length) {
                        bArr[i12] = (byte) (((long) bArr5[i12]) ^ j);
                        i12++;
                    }
                    bArr5 = bArr;
                }
                if (bArr5 != null) {
                    $10 = ($11 + 35) % 128;
                    i10 = i4;
                    i11 = i10;
                } else {
                    i10 = i4;
                    i11 = 0;
                }
                lVar.e = i10;
                $10 = ($11 + 39) % 128;
                while (lVar.e < iIntValue) {
                    int i24 = $11 + 89;
                    $10 = i24 % 128;
                    if (i24 % 2 != 0) {
                        throw null;
                    }
                    if (i11 != 0) {
                        byte[] bArr6 = b;
                        int i25 = lVar.c;
                        lVar.c = i25 - 1;
                        lVar.b = (char) (lVar.a + (((byte) (((byte) (((long) bArr6[i25]) ^ j)) + s)) ^ b2));
                    } else {
                        short[] sArr = c;
                        int i26 = lVar.c;
                        lVar.c = i26 - 1;
                        lVar.b = (char) (lVar.a + (((short) (((short) (((long) sArr[i26]) ^ j)) + s)) ^ b2));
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

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void r(int r5, byte r6, short r7, java.lang.Object[] r8) {
        /*
            byte[] r0 = com.assaabloy.seos.access.domain.WritableSeosObjectBase.$$d
            int r5 = r5 * 4
            int r1 = r5 + 1
            int r7 = r7 * 4
            int r7 = 3 - r7
            int r6 = 100 - r6
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L14
            r3 = r5
            r4 = r2
            goto L28
        L14:
            r3 = r2
        L15:
            int r7 = r7 + 1
            byte r4 = (byte) r6
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r5) goto L26
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            r8[r2] = r5
            return
        L26:
            r3 = r0[r7]
        L28:
            int r3 = -r3
            int r6 = r6 + r3
            r3 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.domain.WritableSeosObjectBase.r(int, byte, short, java.lang.Object[]):void");
    }

    public AmrObjectPriority amrObjectPriority() {
        int i = g + 73;
        f = i % 128;
        if (i % 2 != 0) {
            return this.amrObjectPriority;
        }
        throw null;
    }

    public byte[] tlvEncode() {
        SeosOutputStream seosOutputStream = new SeosOutputStream();
        seosOutputStream.writeSeosObject(this);
        byte[] byteArray = seosOutputStream.toByteArray();
        int i = f;
        int i2 = i | 113;
        g = ((i2 << 1) - ((~(i & 113)) & i2)) % 128;
        return byteArray;
    }

    public boolean writeEmpty() {
        int i = f;
        int i2 = i & 121;
        int i3 = (i ^ 121) | i2;
        int i4 = (((i2 | i3) << 1) - (i3 ^ i2)) % 128;
        g = i4;
        boolean z = this.writeEmpty;
        int i5 = i4 + 71;
        f = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        throw null;
    }
}
