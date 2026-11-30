package com.assaabloy.seos.access.commands;

import android.content.Context;
import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.domain.KeyNumber;
import com.assaabloy.seos.access.domain.SelectionResult;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.h;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Random;
import java.util.Set;

/* JADX INFO: loaded from: classes13.dex */
public class AkeInTerminalModeEphemeralExchangeToCard implements Command<byte[]> {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10;
    private static int $11;
    private static int a;
    private static long b;
    private static int c;
    private static char d;
    private static int e;
    private final KeyNumber cardKeyNumber;
    private final byte[] ephemeralExchangeTerminalResponse;
    private final boolean isCardGlobalKey;

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$e(short r7, int r8, byte r9) {
        /*
            byte[] r0 = com.assaabloy.seos.access.commands.AkeInTerminalModeEphemeralExchangeToCard.$$c
            int r8 = r8 * 2
            int r8 = 1 - r8
            int r9 = r9 + 112
            int r7 = r7 * 4
            int r7 = 4 - r7
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L16
            r3 = r0
            r4 = r2
            r0 = r9
            r9 = r7
            goto L2b
        L16:
            r3 = r2
        L17:
            int r4 = r3 + 1
            byte r5 = (byte) r9
            r1[r3] = r5
            if (r4 != r8) goto L24
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L24:
            r3 = r0[r7]
            r6 = r9
            r9 = r7
            r7 = r3
            r3 = r0
            r0 = r6
        L2b:
            int r7 = -r7
            int r9 = r9 + 1
            int r7 = r7 + r0
            r0 = r9
            r9 = r7
            r7 = r0
            r0 = r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.commands.AkeInTerminalModeEphemeralExchangeToCard.$$e(short, int, byte):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        a = 0;
        c = 1;
        b = -5063132714524906105L;
        e = 739601799;
        d = (char) 26141;
    }

    AkeInTerminalModeEphemeralExchangeToCard(byte[] bArr, KeyNumber keyNumber, boolean z) {
        this.ephemeralExchangeTerminalResponse = bArr;
        this.cardKeyNumber = keyNumber;
        this.isCardGlobalKey = z;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:42:0x0516  */
    /* JADX WARN: Code duplicated, block: B:44:0x051c  */
    public static Object[] d(Context context, int i, int i2, int i3) throws Throwable {
        int i4;
        Object[] objArr;
        int i5;
        int i10;
        boolean zEquals;
        int i11 = (a + 61) % 128;
        c = i11;
        if (context == null) {
            a = (i11 + 11) % 128;
            Object[] objArr2 = {new int[]{i}, new int[]{i}, null, new int[1]};
            int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
            int i12 = ~iElapsedRealtime;
            int i13 = (~((-545627859) | i12)) | 537237504 | (~(182085586 | i12));
            int i14 = 469289124 + (((~(iElapsedRealtime | (-173695233))) | i13) * 590) + (i13 * (-1180)) + (((~((-182085587) | i12)) | (~(i12 | 545627858))) * 590);
            int i15 = (i3 ^ i14) + ((i3 & i14) << 1);
            int i16 = i15 << 13;
            int i17 = ((~i15) & i16) | ((~i16) & i15);
            int i18 = i17 ^ (i17 >>> 17);
            int i19 = i18 << 5;
            ((int[]) objArr2[3])[0] = ((~i18) & i19) | ((~i19) & i18);
            return objArr2;
        }
        a = (((i11 | 43) << 1) - (i11 ^ 43)) % 128;
        try {
            char tapTimeout = (char) (ViewConfiguration.getTapTimeout() >> 16);
            int i20 = -(ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1));
            int i21 = (i20 ^ 1927539757) + ((i20 & 1927539757) << 1);
            Object[] objArr3 = new Object[1];
            f("\uf492䡱㠄蔣講祑ວ\u2061\u1719뱒㑷暻ᤋ䵽뱅縷ᣓื\ue1beꛑᙘ럦࣡", tapTimeout, "\u0000\u0000\u0000\u0000", i21, "⸨\ue3ecṲꯧ", objArr3);
            Class<?> cls = Class.forName((String) objArr3[0]);
            Object[] objArr4 = new Object[1];
            f("頋ヸ\ue393潒蝻\ude6f✑츟挩ᲁ⺿\ud9ed퍆盗愑ꀮ뵵챭", (char) (65518 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))), "\u0000\u0000\u0000\u0000", TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), "橾ů\ued4bϿ", objArr4);
            Object objInvoke = cls.getMethod((String) objArr4[0], null).invoke(context, null);
            Object[] objArr5 = new Object[1];
            f("蠁ሔ㰛쩲偉\uf8e3隀問欙눥遊飐䩰\u18f6\uefc4⬺靱ই떵ꈊ鱲ᬳꃚԩ餶㥷⋑禢䪻쑠疯码Ḱꁲ", (char) (Process.myPid() >> 22), "\u0000\u0000\u0000\u0000", ViewConfiguration.getTapTimeout() >> 16, "␟赎륪\ud975", objArr5);
            Class<?> cls2 = Class.forName((String) objArr5[0]);
            char c2 = (char) (4977 - (~(-(ViewConfiguration.getWindowTouchSlop() >> 8))));
            int iBlue = Color.blue(0);
            int i22 = (iBlue * (-1529)) - 165821520;
            int i23 = ~iBlue;
            int i24 = (i23 ^ (-1647370733)) | (i23 & (-1647370733));
            int i25 = ~i;
            int i26 = ~((i24 ^ i25) | (i24 & i25));
            int i27 = ~iBlue;
            int i28 = (~((i27 ^ 1647370732) | (i27 & 1647370732) | i)) | i26;
            int i29 = (-1647370733) | iBlue;
            int i30 = ~((i29 ^ i) | (i29 & i));
            int i31 = -(-(((i28 ^ i30) | (i28 & i30)) * 765));
            int i32 = ((i22 | i31) << 1) - (i31 ^ i22);
            int i33 = ~i24;
            int i34 = ~i;
            int i35 = i32 + ((i33 | (~((i23 & i34) | (i23 ^ i34)))) * 1530);
            int i36 = ~((i27 & i) | (i27 ^ i));
            int i37 = ~(iBlue | (-1647370733) | i34);
            int i38 = (i35 - (~(-(-(((i37 & i36) | (i36 ^ i37)) * 765))))) - 1;
            Object[] objArr6 = new Object[1];
            f("怵⮁橐쬉秸", c2, "\u0000\u0000\u0000\u0000", i38, "\uecbeメ牢⠓", objArr6);
            if ((cls2.getField((String) objArr6[0]).getInt(objInvoke) & 2) != 0) {
                int i39 = c;
                int i40 = (i39 & 119) + (i39 | 119);
                int i41 = i40 % 128;
                a = i41;
                if (i40 % 2 != 0) {
                    i4 = -1;
                    objArr = new Object[]{new int[]{i}, new int[]{i}, null, new int[1]};
                    int i42 = (~((-863295747) | i)) | 861931778;
                    int i43 = 559098084 + (i42 * 992) + ((i42 | (~((-134218334) | i34))) * (-496)) + (((-135582302) | i) * 496);
                    int iNextInt = new Random().nextInt();
                    int i44 = (-1) - (~(i43 * 370));
                    int i45 = ~iNextInt;
                    int i46 = ((i44 + (((i43 ^ i45) | (i43 & i45)) * (-369))) - (~(-(-(i43 * (-369)))))) - 1;
                    int i47 = ~(~i43);
                    int i48 = ~iNextInt;
                    int i49 = (i48 & i47) | (i47 ^ i48);
                    int i50 = i45 | ((-1) ^ i45);
                    int i51 = ~((i43 & i50) | (i50 ^ i43));
                    int i52 = (i46 - (~(-(-(((i49 & i51) | (i49 ^ i51)) * 369))))) - 1;
                    int i53 = i52 * (-1975);
                    int i54 = -(-(i3 * 989));
                    int i55 = ((i53 | i54) << 1) - (i53 ^ i54);
                    int i56 = ~((~i52) | i3);
                    int i57 = ((i56 & i) | (i ^ i56)) * 988;
                    int i58 = (i55 ^ i57) + ((i57 & i55) << 1);
                    int i59 = ~i3;
                    int i60 = ~((i59 ^ i52) | (i59 & i52));
                    int i61 = ~((i34 ^ i52) | (i34 & i52));
                    int i62 = ~i52;
                    int i63 = (~((i59 & i) | (i59 ^ i))) | (~((i62 & i3) | (i62 ^ i3)));
                    int i64 = ~((i34 ^ i3) | (i34 & i3));
                    int i65 = ((i58 + (((i60 & i61) | (i60 ^ i61)) * (-1976))) - (~(-(-(((i63 & i64) | (i63 ^ i64)) * 988))))) - 1;
                    int i66 = i65 << 13;
                    int i67 = (i66 & (~i65)) | ((~i66) & i65);
                    int i68 = i67 ^ (i67 >>> 17);
                    int i69 = i68 << 5;
                    ((int[]) objArr[3])[0] = ((~i68) & i69) | ((~i69) & i68);
                    i5 = c + 111;
                } else {
                    c = (i41 + 99) % 128;
                    objArr = new Object[]{new int[]{i}, new int[]{(~(i & 1)) & (i | 1)}, null, new int[1]};
                    int i70 = 538029348 + (((~((-838858811) | i)) | (~((-111145366) | i34))) * (-1808)) + (((~((-828377131) | i)) | (~((-100663686) | i34))) * 904) + (((~(111145365 | i)) | 10481680 | (~(838858810 | i34))) * 904);
                    int i71 = i70 * (-756);
                    int i72 = (12128 ^ i71) + ((i71 & 12128) << 1);
                    int i73 = (i25 | 16) * (-757);
                    int i74 = (i72 & i73) + (i73 | i72);
                    int i75 = ~i70;
                    int i76 = (i75 ^ 16) | (i75 & 16);
                    int i77 = (~((i76 & i) | (i76 ^ i))) * 1514;
                    int i78 = (i74 & i77) + (i74 | i77);
                    int i79 = ~((-17) | i75);
                    int i80 = ~((i75 & i34) | (i75 ^ i34));
                    int i81 = (i80 & i79) | (i79 ^ i80);
                    int i82 = i70 | 16;
                    int i83 = ~((i82 & i) | (i82 ^ i));
                    int i84 = ((i81 & i83) | (i81 ^ i83)) * 757;
                    int i85 = (i78 & i84) + (i84 | i78);
                    int id = (int) Thread.currentThread().getId();
                    int i86 = i85 * 868;
                    int i87 = -(-(i3 * 868));
                    int i88 = (i86 ^ i87) + ((i86 & i87) << 1);
                    int i89 = ~i85;
                    int i90 = ~id;
                    int i91 = ~((i89 ^ i90) | (i89 & i90));
                    int i92 = ~i3;
                    int i93 = ~((i92 ^ i90) | (i90 & i92));
                    int i94 = ((i91 ^ i93) | (i93 & i91)) * (-867);
                    int i95 = (i88 ^ i94) + ((i94 & i88) << 1);
                    int i96 = ~i85;
                    int i97 = ~i3;
                    i4 = -1;
                    int i98 = ~(i96 | i97);
                    int i99 = ~((i89 ^ id) | (i89 & id));
                    int i100 = (i98 ^ i99) | (i98 & i99);
                    int i101 = ~((i97 ^ id) | (i97 & id));
                    int i102 = -(-(((i100 ^ i101) | (i100 & i101)) * (-1734)));
                    int i103 = (i95 & i102) + (i102 | i95);
                    int i104 = (i96 ^ i92) | (i96 & i92);
                    int i105 = ~id;
                    int i106 = ~((i104 & i105) | (i104 ^ i105));
                    int i107 = i96 | i3;
                    int i108 = ~((i107 & id) | (i107 ^ id));
                    int i109 = (i106 & i108) | (i106 ^ i108);
                    int i110 = ~(id | (i85 & i97) | (i97 ^ i85));
                    int i111 = -(-(((i110 & i109) | (i109 ^ i110)) * 867));
                    int i112 = (i103 ^ i111) + ((i111 & i103) << 1);
                    int i113 = i112 << 13;
                    int i114 = (i113 & (~i112)) | ((~i113) & i112);
                    int i115 = i114 >>> 17;
                    int i116 = ((~i114) & i115) | ((~i115) & i114);
                    int i117 = i116 << 5;
                    ((int[]) objArr[3])[0] = ((~i116) & i117) | ((~i117) & i116);
                    i5 = c + 103;
                }
            } else {
                i4 = -1;
                objArr = new Object[]{new int[]{i}, new int[]{i}, null, new int[1]};
                int i410 = (~((-863295747) | i)) | 861931778;
                int i411 = 559098084 + (i410 * 992) + ((i410 | (~((-134218334) | i34))) * (-496)) + (((-135582302) | i) * 496);
                int iNextInt2 = new Random().nextInt();
                int i412 = (-1) - (~(i411 * 370));
                int i413 = ~iNextInt2;
                int i414 = ((i412 + (((i411 ^ i413) | (i411 & i413)) * (-369))) - (~(-(-(i411 * (-369)))))) - 1;
                int i415 = ~(~i411);
                int i416 = ~iNextInt2;
                int i417 = (i416 & i415) | (i415 ^ i416);
                int i510 = i413 | ((-1) ^ i413);
                int i511 = ~((i411 & i510) | (i510 ^ i411));
                int i512 = (i414 - (~(-(-(((i417 & i511) | (i417 ^ i511)) * 369))))) - 1;
                int i513 = i512 * (-1975);
                int i514 = -(-(i3 * 989));
                int i515 = ((i513 | i514) << 1) - (i513 ^ i514);
                int i516 = ~((~i512) | i3);
                int i517 = ((i516 & i) | (i ^ i516)) * 988;
                int i518 = (i515 ^ i517) + ((i517 & i515) << 1);
                int i519 = ~i3;
                int i610 = ~((i519 ^ i512) | (i519 & i512));
                int i611 = ~((i34 ^ i512) | (i34 & i512));
                int i612 = ~i512;
                int i613 = (~((i519 & i) | (i519 ^ i))) | (~((i612 & i3) | (i612 ^ i3)));
                int i614 = ~((i34 ^ i3) | (i34 & i3));
                int i615 = ((i518 + (((i610 & i611) | (i610 ^ i611)) * (-1976))) - (~(-(-(((i613 & i614) | (i613 ^ i614)) * 988))))) - 1;
                int i616 = i615 << 13;
                int i617 = (i616 & (~i615)) | ((~i616) & i615);
                int i618 = i617 ^ (i617 >>> 17);
                int i619 = i618 << 5;
                ((int[]) objArr[3])[0] = ((~i618) & i619) | ((~i619) & i618);
                i5 = c + 111;
            }
            a = i5 % 128;
            if (((int[]) objArr[1])[0] != i) {
                int i118 = c;
                a = ((i118 ^ 63) + ((i118 & 63) << 1)) % 128;
                return objArr;
            }
            try {
                Object objE = e.e(1423865670);
                if (objE == null) {
                    int longPressTimeout = 1796 - (ViewConfiguration.getLongPressTimeout() >> 16);
                    int minimumFlingVelocity = 20 - (ViewConfiguration.getMinimumFlingVelocity() >> 16);
                    char packedPositionChild = (char) ((-1) - ExpandableListView.getPackedPositionChild(0L));
                    byte b2 = (byte) 1;
                    byte b3 = (byte) (b2 - 1);
                    Object[] objArr7 = new Object[1];
                    g(b2, b3, b3, objArr7);
                    objE = e.a(longPressTimeout, minimumFlingVelocity, packedPositionChild, -222671265, false, (String) objArr7[0], new Class[0]);
                }
                Set set = (Set) ((Method) objE).invoke(null, null);
                Object objE2 = e.e(-1759989526);
                if (objE2 == null) {
                    int pressedStateDuration = (ViewConfiguration.getPressedStateDuration() >> 16) + 1796;
                    int iGreen = 20 - Color.green(0);
                    char maxKeyCode = (char) (KeyEvent.getMaxKeyCode() >> 16);
                    byte b4 = (byte) 0;
                    byte b5 = b4;
                    Object[] objArr8 = new Object[1];
                    g(b4, b5, b5, objArr8);
                    objE2 = e.a(pressedStateDuration, iGreen, maxKeyCode, 830245363, false, (String) objArr8[0], null);
                }
                if (!set.contains(((Field) objE2).get(null))) {
                    int i119 = c;
                    int i120 = ((i119 | 119) << 1) - (i119 ^ 119);
                    a = i120 % 128;
                    if (i120 % 2 != 0) {
                        Object objE3 = e.e(-1758142484);
                        if (objE3 == null) {
                            int i121 = (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 1795;
                            int longPressTimeout2 = 20 - (ViewConfiguration.getLongPressTimeout() >> 16);
                            char longPressTimeout3 = (char) (ViewConfiguration.getLongPressTimeout() >> 16);
                            byte b10 = (byte) ($$b & 11);
                            byte b11 = (byte) (b10 - 2);
                            Object[] objArr9 = new Object[1];
                            g(b10, b11, b11, objArr9);
                            objE3 = e.a(i121, longPressTimeout2, longPressTimeout3, 827385589, false, (String) objArr9[0], null);
                        }
                        set.contains(((Field) objE3).get(null));
                        throw null;
                    }
                    Object objE4 = e.e(-1758142484);
                    if (objE4 == null) {
                        int iIndexOf = 1796 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING);
                        int keyRepeatDelay = 20 - (ViewConfiguration.getKeyRepeatDelay() >> 16);
                        char cGreen = (char) Color.green(0);
                        byte b12 = (byte) ($$b & 11);
                        byte b13 = (byte) (b12 - 2);
                        Object[] objArr10 = new Object[1];
                        g(b12, b13, b13, objArr10);
                        objE4 = e.a(iIndexOf, keyRepeatDelay, cGreen, 827385589, false, (String) objArr10[0], null);
                    }
                    if (set.contains(((Field) objE4).get(null))) {
                        if (Build.VERSION.SDK_INT == 30) {
                            int i122 = c;
                            a = ((i122 ^ 7) + ((i122 & 7) << 1)) % 128;
                            int[] iArr = new int[1];
                            Object[] objArr11 = {new int[]{i}, new int[]{i}, null, iArr};
                            int i123 = (-1269060860) + (((~(40173133 | i)) | 763429042) * 336) + (((~(i | 767886578)) | 35715597) * (-168)) + (((~(i34 | 767886578)) | 40173133) * 168);
                            int i124 = (i3 & i123) + (i3 | i123);
                            int i125 = i124 ^ (i124 << 13);
                            int i126 = i125 ^ (i125 >>> 17);
                            int i127 = i126 << 5;
                            iArr[0] = ((~i126) & i127) | ((~i127) & i126);
                            a = ((i122 & 11) + (i122 | 11)) % 128;
                            return objArr11;
                        }
                    }
                } else if (Build.VERSION.SDK_INT == 30) {
                    int i128 = c;
                    a = ((i128 ^ 7) + ((i128 & 7) << 1)) % 128;
                    int[] iArr2 = new int[1];
                    Object[] objArr12 = {new int[]{i}, new int[]{i}, null, iArr2};
                    int i129 = (-1269060860) + (((~(40173133 | i)) | 763429042) * 336) + (((~(i | 767886578)) | 35715597) * (-168)) + (((~(i34 | 767886578)) | 40173133) * 168);
                    int i1210 = (i3 & i129) + (i3 | i129);
                    int i1211 = i1210 ^ (i1210 << 13);
                    int i1212 = i1211 ^ (i1211 >>> 17);
                    int i1213 = i1212 << 5;
                    iArr2[0] = ((~i1212) & i1213) | ((~i1213) & i1212);
                    a = ((i128 & 11) + (i128 | 11)) % 128;
                    return objArr12;
                }
                if ((i2 & 32) == 0) {
                    c = (a + 33) % 128;
                    try {
                        if (Build.VERSION.SDK_INT > 33) {
                            int i130 = (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1));
                            int i131 = ~i130;
                            int i132 = (i131 ^ (-25967)) | (i131 & (-25967));
                            int i133 = ~((i132 & i34) | (i132 ^ i34));
                            int i134 = (i130 ^ 25966) | (i130 & 25966);
                            int i135 = ~((i134 & i) | (i134 ^ i));
                            int i136 = ((i130 * 273) - 7036786) + (((i133 & i135) | (i133 ^ i135)) * (-272));
                            int i137 = ~((i131 & 25966) | (i131 ^ 25966));
                            int i138 = ~i130;
                            int i139 = ~((i138 & i) | (i138 ^ i));
                            int i140 = -(-(((i137 & i139) | (i137 ^ i139)) * (-272)));
                            int i141 = (i136 ^ i140) + ((i136 & i140) << 1);
                            int i142 = ~(i130 | i);
                            int i143 = ((i142 & 25966) | (i142 ^ 25966)) * 272;
                            char c3 = (char) ((i141 ^ i143) + ((i143 & i141) << 1));
                            int i144 = -(ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1));
                            int iMyUid = Process.myUid();
                            int i145 = i144 * (-755);
                            int i146 = (i145 ^ (-755)) + ((i145 & (-755)) << 1);
                            int i147 = ~i144;
                            int i148 = i146 + ((~((i147 ^ (-2)) | (i147 & (-2)))) * 1512);
                            int i149 = ~(i147 | (-2));
                            int i150 = (i144 & 1) | (i144 ^ 1);
                            int i151 = ~((i150 ^ iMyUid) | (i150 & iMyUid));
                            int i152 = ~iMyUid;
                            int i153 = ((i148 + (((i149 & i151) | (i149 ^ i151)) * (-756))) - (~(-(-(((i150 & i152) | (i150 ^ i152)) * 756))))) - 1;
                            Object[] objArr13 = new Object[1];
                            f("駑\udacc殒⽖俴\uaafb\udb67癿\ue4ca䛋Ɍ↋䤳鸕擋឵鏗餼妽쀳ꛠ櫰\ueb30\u242a⧳퐡\ue4b7턦", c3, "\u0000\u0000\u0000\u0000", i153, "逧\ue69c澷텥", objArr13);
                            try {
                                Object[] objArr14 = {(String) objArr13[0]};
                                Object objE5 = e.e(773850162);
                                if (objE5 == null) {
                                    int size = 2099 - View.MeasureSpec.getSize(0);
                                    int iBlue2 = Color.blue(0) + 19;
                                    char c4 = (char) (60986 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)));
                                    byte b14 = (byte) 1;
                                    byte b15 = (byte) (b14 - 1);
                                    Object[] objArr15 = new Object[1];
                                    g(b14, b15, b15, objArr15);
                                    objE5 = e.a(size, iBlue2, c4, -2008793813, false, (String) objArr15[0], new Class[]{String.class});
                                }
                                long jLongValue = ((Long) ((Method) objE5).invoke(null, objArr14)).longValue();
                                long j = -1134993405;
                                long j2 = (((long) (-129)) * j) + (((long) 131) * jLongValue);
                                long j3 = 130;
                                long j4 = i4;
                                long j5 = jLongValue ^ j4;
                                long j10 = i;
                                long j11 = j2 + ((((j5 | (j10 ^ j4)) | j) ^ j4) * j3);
                                long j12 = j5 | j;
                                long j13 = j11 + (((long) (-260)) * (j12 ^ j4)) + (j3 * ((((j ^ j4) | jLongValue) ^ j4) | (j4 ^ (j12 | j10)))) + ((long) 2043527853);
                                int i154 = (int) (j13 >> 32);
                                int iMyPid = Process.myPid();
                                if (((i154 & ((((~(273369022 | iMyPid)) | (-1979703296)) * (-566)) + 1911625130 + ((~(iMyPid | (-1706334274))) * 566))) | (((int) j13) & (959247387 + (((~((-947859656) | i)) | (-2046786000)) * (-502)) + ((~((-136904770) | i34)) * (-502)) + (((-947859656) | (~((-1909881231) | i))) * 502)))) == 1) {
                                    int i155 = c;
                                    a = ((i155 & 63) + (i155 | 63)) % 128;
                                    zEquals = true;
                                } else {
                                    a = (c + 71) % 128;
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
                            int i156 = -(ViewConfiguration.getScrollBarFadeDuration() >> 16);
                            char c5 = (char) ((i156 ^ 2328) + ((i156 & 2328) << 1));
                            int i157 = -(-(ViewConfiguration.getWindowTouchSlop() >> 8));
                            Object[] objArr16 = new Object[1];
                            f("憓\ueef2憐ኳ䢏ꓥ\u0600ℵ뮞\ue40aᩀ恘㯬", c5, "\u0000\u0000\u0000\u0000", (i157 ^ (-127895179)) + ((i157 & (-127895179)) << 1), "畴恹\u18f8ᤉ", objArr16);
                            try {
                                Object[] objArr17 = {(String) objArr16[0]};
                                Object objE6 = e.e(-1308941490);
                                if (objE6 == null) {
                                    int iAxisFromString = 975 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING);
                                    int i158 = 20 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                                    char c10 = (char) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 8783);
                                    byte b16 = (byte) 0;
                                    byte b17 = b16;
                                    Object[] objArr18 = new Object[1];
                                    g(b16, b17, b17, objArr18);
                                    objE6 = e.a(iAxisFromString, i158, c10, 396302935, false, (String) objArr18[0], new Class[]{String.class});
                                }
                                Object objInvoke2 = ((Method) objE6).invoke(null, objArr17);
                                int i159 = -View.MeasureSpec.makeMeasureSpec(0, 0);
                                int i160 = i159 * (-518);
                                int i161 = ((i160 | (-6355342)) << 1) - (i160 ^ (-6355342));
                                int i162 = ~i159;
                                int i163 = ((~((i162 ^ i34) | (i162 & i34))) | 12269) * 519;
                                int i164 = (i161 & i163) + (i163 | i161);
                                int i165 = ~((i162 & i34) | (i162 ^ i34) | 12269);
                                int i166 = ~((i159 ^ 12269) | (i159 & 12269) | i);
                                int i167 = i164 + (((i165 & i166) | (i165 ^ i166)) * (-519));
                                int i168 = ~((i ^ 12269) | (i & 12269));
                                int i169 = -(-(((i159 & i168) | (i159 ^ i168)) * 519));
                                char c11 = (char) ((i167 ^ i169) + ((i169 & i167) << 1));
                                int i170 = -(ViewConfiguration.getMinimumFlingVelocity() >> 16);
                                int i171 = (i170 * 51) + 1402860573;
                                int i172 = ((i170 ^ i) | (i170 & i)) * (-50);
                                int i173 = (i171 ^ i172) + ((i171 & i172) << 1);
                                int i174 = ~i170;
                                int i175 = (i174 & 291586988) | (i174 ^ 291586988);
                                int i176 = ~((i175 & i) | (i175 ^ i));
                                int i177 = (291586988 & i25) | (291586988 ^ i25);
                                int i178 = ~((i177 & i170) | (i177 ^ i170));
                                int i179 = (i173 - (~(-(-(((i176 & i178) | (i176 ^ i178)) * 50))))) - 1;
                                int i180 = ~(291586988 | i25);
                                int i181 = ~((291586988 & i170) | (291586988 ^ i170));
                                int i182 = (i181 & i180) | (i180 ^ i181);
                                int i183 = ~((i170 & i34) | (i34 ^ i170));
                                int i184 = -(-(((i183 & i182) | (i182 ^ i183)) * 50));
                                Object[] objArr19 = new Object[1];
                                f("隰", c11, "\u0000\u0000\u0000\u0000", ((i179 | i184) << 1) - (i184 ^ i179), "匭麼\uedee伯", objArr19);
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
                        int i185 = c;
                        a = (((i185 | 91) << 1) - (i185 ^ 91)) % 128;
                        int[] iArr3 = new int[1];
                        Object[] objArr20 = {new int[]{i}, new int[]{(i & (-11)) | (i34 & 10)}, null, iArr3};
                        int i186 = (-1983179840) + ((i | 302489600) * 988) + (((~(510109905 | i34)) | 9983234) * (-1976)) + ((302489600 | (~((-217603540) | i)) | (~(217603539 | i34))) * 988);
                        int i187 = ~(((-17) ^ i25) | ((-17) & i25));
                        int i188 = ~i186;
                        int i189 = ~(i188 | i);
                        int i190 = (-6928) + (i186 * (-216)) + (((i187 & i189) | (i187 ^ i189)) * 217);
                        int i191 = ~i186;
                        int i192 = ((~(((-17) & i) | ((-17) ^ i))) | (~((i191 & (-17)) | ((-17) ^ i191)))) * 217;
                        int i193 = (i190 & i192) + (i192 | i190);
                        int i194 = ~((i188 ^ i25) | (i188 & i25));
                        int i195 = (i193 - (~(-(-(((i194 & 16) | (i194 ^ 16)) * 217))))) - 1;
                        int i196 = (i3 & i195) + (i195 | i3);
                        int i197 = i196 << 13;
                        int i198 = ((~i196) & i197) | ((~i197) & i196);
                        int i199 = i198 >>> 17;
                        int i200 = (i198 | i199) & (~(i198 & i199));
                        int i201 = i200 << 5;
                        iArr3[0] = (i200 | i201) & (~(i200 & i201));
                        return objArr20;
                    }
                    i10 = 4;
                } else {
                    i10 = 4;
                }
                Object[] objArr21 = new Object[i10];
                objArr21[0] = new int[]{i};
                objArr21[1] = new int[]{i};
                objArr21[3] = new int[1];
                objArr21[2] = null;
                int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
                int i202 = (((-695383012) + (((~startElapsedRealtime) | (-706737443)) * 1444)) + (((~(startElapsedRealtime | 11163843)) | ((~(716549601 | startElapsedRealtime)) | (-717225444))) * (-1444))) - 836675100;
                int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
                int i203 = (((i202 * 141) + (i3 * (-279))) - (~((i3 | iFreeMemory) * 140))) - 1;
                int i204 = ~i202;
                int i205 = (i204 & i3) | (i204 ^ i3);
                int i206 = ~i205;
                int i207 = ~iFreeMemory;
                int i208 = ~((i207 ^ i3) | (i207 & i3));
                int i209 = -(-(((i206 & i208) | (i206 ^ i208)) * (-280)));
                int i210 = (i203 & i209) + (i203 | i209);
                int i211 = ~((~i3) | i202);
                int i212 = ~((i207 ^ i202) | (i202 & i207));
                int i213 = (i210 - (~(-(-(((~((iFreeMemory & i205) | (i205 ^ iFreeMemory))) | ((i211 & i212) | (i211 ^ i212))) * 140))))) - 1;
                int i214 = i213 << 13;
                int i215 = (i214 & (~i213)) | ((~i214) & i213);
                int i216 = i215 >>> 17;
                int i217 = (i215 | i216) & (~(i215 & i216));
                int i218 = i217 << 5;
                ((int[]) objArr21[3])[0] = ((~i217) & i218) | ((~i218) & i217);
                int i219 = a + 91;
                c = i219 % 128;
                if (i219 % 2 != 0) {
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

    private static void f(String str, char c2, String str2, int i, String str3, Object[] objArr) throws Throwable {
        char[] charArray;
        char[] charArray2;
        char[] charArray3;
        if (str3 != null) {
            $10 = ($11 + 31) % 128;
            charArray = str3.toCharArray();
        } else {
            charArray = str3;
        }
        char[] cArr = charArray;
        if (str2 != null) {
            $11 = ($10 + 109) % 128;
            charArray2 = str2.toCharArray();
        } else {
            charArray2 = str2;
        }
        char[] cArr2 = charArray2;
        if (str != null) {
            $11 = ($10 + 75) % 128;
            charArray3 = str.toCharArray();
        } else {
            charArray3 = str;
        }
        char[] cArr3 = charArray3;
        h hVar = new h();
        int length = cArr.length;
        char[] cArr4 = new char[length];
        int length2 = cArr2.length;
        char[] cArr5 = new char[length2];
        int i2 = 0;
        System.arraycopy(cArr, 0, cArr4, 0, length);
        System.arraycopy(cArr2, 0, cArr5, 0, length2);
        cArr4[0] = (char) (cArr4[0] ^ c2);
        int i3 = 2;
        cArr5[2] = (char) (cArr5[2] + ((char) i));
        int length3 = cArr3.length;
        char[] cArr6 = new char[length3];
        hVar.d = 0;
        while (hVar.d < length3) {
            $11 = ($10 + 37) % 128;
            try {
                Object[] objArr2 = {hVar};
                Object objE = e.e(362015621);
                if (objE == null) {
                    objE = e.a(840 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), 17 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), (char) (59308 - (CdmaCellLocation.convertQuartSecToDecDegrees(i2) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(i2) == 0.0d ? 0 : -1))), -1275604324, false, "s", new Class[]{Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                Object[] objArr3 = {hVar};
                Object objE2 = e.e(-700690952);
                if (objE2 == null) {
                    byte b2 = (byte) i2;
                    byte b3 = b2;
                    objE2 = e.a((Process.myPid() >> 22) + 1199, TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, i2) + 18, (char) (CdmaCellLocation.convertQuartSecToDecDegrees(i2) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(i2) == 0.0d ? 0 : -1)), 1884845281, false, $$e(b2, b3, (byte) (b3 + 1)), new Class[]{Object.class});
                }
                int iIntValue2 = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                int i4 = cArr4[hVar.d % 4] * 32718;
                Object[] objArr4 = new Object[3];
                objArr4[i3] = Integer.valueOf(cArr5[iIntValue]);
                objArr4[1] = Integer.valueOf(i4);
                objArr4[i2] = hVar;
                Object objE3 = e.e(2118440965);
                Class cls = Integer.TYPE;
                if (objE3 == null) {
                    int i5 = i2;
                    byte b4 = (byte) i5;
                    byte b5 = b4;
                    objE3 = e.a(2138 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), 19 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i5, i5), (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16), -668933860, false, $$e(b4, b5, b5), new Class[]{Object.class, cls, cls});
                }
                ((Method) objE3).invoke(null, objArr4);
                int i10 = cArr4[iIntValue2] * 32718;
                int i11 = i3;
                Object[] objArr5 = new Object[i11];
                objArr5[1] = Integer.valueOf(cArr5[iIntValue]);
                objArr5[0] = Integer.valueOf(i10);
                Object objE4 = e.e(-378725242);
                if (objE4 == null) {
                    byte b10 = (byte) 0;
                    byte b11 = b10;
                    objE4 = e.a(KeyEvent.getDeadChar(0, 0) + 2040, Gravity.getAbsoluteGravity(0, 0) + 20, (char) View.MeasureSpec.makeMeasureSpec(0, 0), 1325999519, false, $$e(b10, b11, (byte) (b11 | 9)), new Class[]{cls, cls});
                }
                cArr5[iIntValue2] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                char c3 = hVar.e;
                cArr4[iIntValue2] = c3;
                int i12 = hVar.d;
                cArr6[i12] = (char) (((((long) (c3 ^ cArr3[i12])) ^ (b ^ (-5063132714524906105L))) ^ ((long) ((int) (((long) e) ^ (-5063132714524906105L))))) ^ ((long) ((char) (((long) d) ^ (-5063132714524906105L)))));
                hVar.d = i12 + 1;
                i3 = i11;
                i2 = 0;
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        }
        objArr[0] = new String(cArr6);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002a  */
    /* JADX WARN: Code duplicated, block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002a -> B:11:0x0033). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x002a
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void g(byte r6, byte r7, int r8, java.lang.Object[] r9) {
        /*
            int r7 = r7 * 2
            int r7 = 3 - r7
            byte[] r0 = com.assaabloy.seos.access.commands.AkeInTerminalModeEphemeralExchangeToCard.$$a
            int r8 = r8 * 4
            int r1 = 1 - r8
            int r6 = r6 + 98
            byte[] r1 = new byte[r1]
            r2 = 0
            int r8 = 0 - r8
            if (r0 != 0) goto L17
            r3 = r0
            r4 = r2
            r0 = r7
            goto L33
        L17:
            r3 = r7
            r7 = r6
            r6 = r3
            r3 = r2
        L1b:
            byte r4 = (byte) r7
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r8) goto L2a
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L2a:
            int r6 = r6 + 1
            r3 = r0[r6]
            r5 = r7
            r7 = r6
            r6 = r3
            r3 = r0
            r0 = r5
        L33:
            int r6 = r6 + r0
            r0 = r7
            r7 = r6
            r6 = r0
            r0 = r3
            r3 = r4
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.commands.AkeInTerminalModeEphemeralExchangeToCard.g(byte, byte, int, java.lang.Object[]):void");
    }

    static void init$0() {
        $$a = new byte[]{127, 82, -5, 64};
        $$b = 38;
    }

    static void init$1() {
        $$c = new byte[]{104, -108, 33, 122};
        $$d = 30;
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public ApduCommand createCommand(SelectionResult selectionResult) {
        int i = a + 95;
        c = i % 128;
        if (i % 2 == 0) {
            SeosApduFactory.generalAuthenticateEcc(this.cardKeyNumber.keyReference(this.isCardGlobalKey)).setData(this.ephemeralExchangeTerminalResponse);
            throw null;
        }
        ApduCommand apduCommandGeneralAuthenticateEcc = SeosApduFactory.generalAuthenticateEcc(this.cardKeyNumber.keyReference(this.isCardGlobalKey));
        apduCommandGeneralAuthenticateEcc.setData(this.ephemeralExchangeTerminalResponse);
        int i2 = a + 71;
        c = i2 % 128;
        if (i2 % 2 != 0) {
            return apduCommandGeneralAuthenticateEcc;
        }
        throw null;
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public /* bridge */ /* synthetic */ byte[] parseResponse(byte[] bArr) {
        a = (c + 29) % 128;
        byte[] response2 = parseResponse2(bArr);
        a = (c + 1) % 128;
        return response2;
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public boolean supportsSecureMessaging() {
        int i = c + 117;
        a = i % 128;
        if (i % 2 == 0) {
            return false;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0031, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0039, code lost:
    
        throw new com.assaabloy.seos.access.util.SeosException("Invalid response, expected challenge tag in the authentication template");
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x001a, code lost:
    
        if (com.assaabloy.seos.access.internal.b.a.c(r2).c(com.assaabloy.seos.access.internal.b.a.a) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0027, code lost:
    
        if (com.assaabloy.seos.access.internal.b.a.c(r2).c(com.assaabloy.seos.access.internal.b.a.a) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0029, code lost:
    
        com.assaabloy.seos.access.commands.AkeInTerminalModeEphemeralExchangeToCard.c = (com.assaabloy.seos.access.commands.AkeInTerminalModeEphemeralExchangeToCard.a + 51) % 128;
     */
    @Override // com.assaabloy.seos.access.commands.Command
    /* JADX INFO: renamed from: parseResponse, reason: avoid collision after fix types in other method */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public byte[] parseResponse2(byte[] r2) {
        /*
            r1 = this;
            int r1 = com.assaabloy.seos.access.commands.AkeInTerminalModeEphemeralExchangeToCard.a
            int r1 = r1 + 53
            int r0 = r1 % 128
            com.assaabloy.seos.access.commands.AkeInTerminalModeEphemeralExchangeToCard.c = r0
            int r1 = r1 % 2
            if (r1 != 0) goto L1d
            com.assaabloy.seos.access.internal.b.a r1 = com.assaabloy.seos.access.internal.b.a.c(r2)
            com.assaabloy.seos.access.domain.SeosTag r0 = com.assaabloy.seos.access.internal.b.a.a
            boolean r1 = r1.c(r0)
            r0 = 78
            int r0 = r0 / 0
            if (r1 == 0) goto L32
            goto L29
        L1d:
            com.assaabloy.seos.access.internal.b.a r1 = com.assaabloy.seos.access.internal.b.a.c(r2)
            com.assaabloy.seos.access.domain.SeosTag r0 = com.assaabloy.seos.access.internal.b.a.a
            boolean r1 = r1.c(r0)
            if (r1 == 0) goto L32
        L29:
            int r1 = com.assaabloy.seos.access.commands.AkeInTerminalModeEphemeralExchangeToCard.a
            int r1 = r1 + 51
            int r1 = r1 % 128
            com.assaabloy.seos.access.commands.AkeInTerminalModeEphemeralExchangeToCard.c = r1
            return r2
        L32:
            com.assaabloy.seos.access.util.SeosException r1 = new com.assaabloy.seos.access.util.SeosException
            java.lang.String r2 = "Invalid response, expected challenge tag in the authentication template"
            r1.<init>(r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.commands.AkeInTerminalModeEphemeralExchangeToCard.parseResponse2(byte[]):byte[]");
    }
}
