package com.assaabloy.seos.access.commands;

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
import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.domain.KeyNumber;
import com.assaabloy.seos.access.domain.SelectionResult;
import com.assaabloy.seos.access.internal.b.a;
import com.assaabloy.seos.access.util.SeosException;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.l;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Random;
import java.util.Set;

/* JADX INFO: loaded from: classes13.dex */
public class AkeInTerminalModeCertificateExchangeToTerminal implements Command<byte[]> {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10;
    private static int $11;
    private static byte[] a;
    private static int b;
    private static int c;
    private static int d;
    private static short[] e;
    private static int g;
    private static int j;
    private final byte[] ephemeralResponseFromCard;
    private final boolean isTerminalGlobalKey;
    private final KeyNumber keyNumber;

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0027). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$e(int r5, byte r6, byte r7) {
        /*
            int r7 = r7 + 4
            int r5 = r5 * 4
            int r0 = r5 + 1
            byte[] r1 = com.assaabloy.seos.access.commands.AkeInTerminalModeCertificateExchangeToTerminal.$$c
            int r6 = 101 - r6
            byte[] r0 = new byte[r0]
            r2 = -1
            if (r1 != 0) goto L12
            r3 = r5
            r6 = r7
            goto L27
        L12:
            r4 = r7
            r7 = r6
            r6 = r4
        L15:
            int r2 = r2 + 1
            byte r3 = (byte) r7
            r0[r2] = r3
            if (r2 != r5) goto L23
            java.lang.String r5 = new java.lang.String
            r6 = 0
            r5.<init>(r0, r6)
            return r5
        L23:
            int r6 = r6 + 1
            r3 = r1[r6]
        L27:
            int r7 = r7 + r3
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.commands.AkeInTerminalModeCertificateExchangeToTerminal.$$e(int, byte, byte):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        g = 0;
        j = 1;
        d = -1622774020;
        c = 1280141320;
        b = -905272640;
        a = new byte[]{-33, -61, 44, -50, 57, SeosApduFactory.INS_RESPONSE, 19, 42, -123, 57, 54, -50, 57, SeosApduFactory.INS_RESPONSE, 51, 10, -11, -60, -59, -62, 49, -55, 50, -62, 125, -116, 81, -81, -117, 114, -127, 103, -118, -114, -119, -120, 116, 91, -71, 123, -118, -46, -57, 54, -21, SeosApduFactory.INS_CORE_ADMINISTRATION, 49, -56, 59, -35, 48, 52, 51, 50, -50, -31, -35, 15, 51, -116, 116, -56, -57, 63, -56, 49, -62, -5, 4, 53, 52, 51, SeosApduFactory.INS_RESPONSE, 56, -61, -51, 34, 40, SeosApduFactory.INS_PUT_DATA, 40, -44, 114, -57, 74, 122, -119, -126, 121, -125, 113, -112, 126, -126, -76, 74, 122, 124, -125, -66, 56, -120, 120, -122, -71, 79, 108, -116, -75, -59, -42, 37, 46, -43, 47, -35, 60, -46, 46, 25, -112, -46, -15};
    }

    AkeInTerminalModeCertificateExchangeToTerminal(byte[] bArr, KeyNumber keyNumber, boolean z) {
        this.ephemeralResponseFromCard = bArr;
        this.keyNumber = keyNumber;
        this.isTerminalGlobalKey = z;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0404  */
    /* JADX WARN: Code duplicated, block: B:37:0x0606  */
    /* JADX WARN: Code duplicated, block: B:39:0x060c  */
    public static Object[] b(Context context, int i, int i2, int i3) throws Throwable {
        boolean z;
        Object[] objArr;
        char c2;
        boolean zEquals;
        if (context == null) {
            Object[] objArr2 = {new int[]{i}, new int[]{i}, null, new int[]{(i | i) & (~(i & i))}};
            int i4 = 639558544 + (((~((-474993172) | i)) | (-526382740)) * (-502)) + ((~((~i) | (-273662467))) * (-502)) + (((~(i | (-252720274))) | (-474993172)) * 502);
            int i5 = (-1) - (~(i4 * 984));
            int i10 = -(-((~i4) * 983));
            int i11 = (i5 & i10) + (i5 | i10);
            int i12 = (i11 & 983) + (i11 | 983);
            int i13 = -(-((~(((-1) ^ i4) | i4)) * 983));
            int i14 = -(-((i12 & i13) + (i12 | i13)));
            int i15 = (i3 ^ i14) + ((i14 & i3) << 1);
            int i16 = i15 << 13;
            int i17 = (i16 & (~i15)) | ((~i16) & i15);
            int i18 = i17 >>> 17;
            int i19 = ((~i17) & i18) | ((~i18) & i17);
            int i20 = i19 << 5;
            j = (g + 25) % 128;
            return objArr2;
        }
        try {
            int i21 = -(SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1));
            int i22 = i21 * 755;
            int i23 = (i22 & (-1016133921)) + (i22 | (-1016133921));
            int i24 = ~i21;
            int i25 = (~((i24 ^ 754252081) | (i24 & 754252081))) | (~(i24 | i));
            int i26 = ~((i ^ 754252081) | (i & 754252081));
            int i27 = i23 + (((i25 ^ i26) | (i25 & i26)) * (-754));
            int i28 = (~i21) | 754252081;
            int i29 = ~((i28 & i) | (i28 ^ i));
            int i30 = ~i;
            int i31 = (i30 ^ i21) | (i21 & i30);
            int i32 = ~((i31 ^ 754252081) | (i31 & 754252081));
            int i33 = (i27 - (~(((i29 & i32) | (i29 ^ i32)) * (-754)))) - 1;
            int i34 = ~i;
            int i35 = -(-((i24 | i34) * 754));
            int i36 = ((i33 | i35) << 1) - (i33 ^ i35);
            short sMakeMeasureSpec = (short) View.MeasureSpec.makeMeasureSpec(0, 0);
            int i37 = -TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0);
            int priority = Thread.currentThread().getPriority();
            int i38 = (i37 * 141) - 386205319;
            int i39 = ~i37;
            int i40 = ~((i39 ^ 2042115445) | (i39 & 2042115445));
            int i41 = ~((i39 ^ priority) | (i39 & priority));
            int i42 = ((i40 ^ i41) | (i40 & i41)) * (-280);
            int i43 = (i38 & i42) + (i42 | i38);
            int i44 = ~i37;
            int i45 = ((~(((-2042115446) ^ priority) | ((-2042115446) & priority))) | (~(i44 | priority))) * 140;
            int i46 = (i43 ^ i45) + ((i43 & i45) << 1);
            int i47 = (i44 & (-2042115446)) | (i44 ^ (-2042115446));
            int i48 = ~((i47 & priority) | (i47 ^ priority));
            int i49 = ~priority;
            int i50 = i39 | i49;
            int i51 = ~((i50 & 2042115445) | (i50 ^ 2042115445));
            int i52 = (i48 & i51) | (i48 ^ i51);
            int i53 = ~(((-2042115446) & i49) | ((-2042115446) ^ i49) | i37);
            int i54 = i46 + (((i52 & i53) | (i52 ^ i53)) * 140);
            int i55 = -(ViewConfiguration.getMinimumFlingVelocity() >> 16);
            Object[] objArr3 = new Object[1];
            f(i36, sMakeMeasureSpec, i54, (byte) ((i55 & 19) + (i55 | 19)), (-38) - (~(-(ViewConfiguration.getMaximumDrawingCacheSize() >> 24))), objArr3);
            Class<?> cls = Class.forName((String) objArr3[0]);
            int i56 = 754252102 - (~(-TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING)));
            int iIndexOf = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0);
            int i57 = iIndexOf * 989;
            int i58 = ((i57 | (-987)) << 1) - (i57 ^ (-987));
            int i59 = (-2) | i30;
            int i60 = -(-(((~((i59 & iIndexOf) | (i59 ^ iIndexOf))) | (~((iIndexOf ^ 1) | (iIndexOf & 1) | i))) * 988));
            int i61 = (i58 & i60) + (i58 | i60);
            int i62 = -(-(((iIndexOf ^ (-2)) | (iIndexOf & (-2))) * (-988)));
            int i63 = ((i61 | i62) << 1) - (i62 ^ i61);
            int i64 = ~iIndexOf;
            int i65 = (iIndexOf & i30) | (i30 ^ iIndexOf);
            int i66 = -(-(((~((i65 & 1) | (i65 ^ 1))) | (~((-2) | i)) | (~((i64 & (-2)) | (i64 ^ (-2))))) * 988));
            short s = (short) ((i63 & i66) + (i66 | i63));
            int iMyTid = Process.myTid() >> 22;
            int i67 = iMyTid * 860;
            int i68 = (((i67 ^ 211599810) + ((i67 & 211599810) << 1)) - (~(((iMyTid ^ i) | (iMyTid & i)) * (-859)))) - 1;
            int i69 = ~((i34 ^ iMyTid) | (i34 & iMyTid));
            int i70 = ~iMyTid;
            int i71 = (i70 ^ (-2042115452)) | (i70 & (-2042115452));
            int i72 = -(-((i69 | (~((i71 ^ i) | (i71 & i)))) * 859));
            int i73 = (i68 ^ i72) + ((i72 & i68) << 1);
            int i74 = ~((-2042115452) | i30);
            int i75 = ~((-2042115452) | iMyTid);
            int i76 = -(-(((i75 & i74) | (i74 ^ i75)) * 859));
            int i77 = (i73 ^ i76) + ((i76 & i73) << 1);
            int i78 = -(SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1));
            int iNextInt = new Random().nextInt();
            int i79 = (i78 ^ 89) | (i78 & 89);
            int i80 = (i78 * (-300)) + 26878 + ((~((i79 ^ iNextInt) | (i79 & iNextInt))) * (-301));
            int i81 = ~(((-90) ^ iNextInt) | ((-90) & iNextInt));
            int i82 = ~iNextInt;
            int i83 = ~((i82 ^ i78) | (i82 & i78));
            int i84 = (i80 - (~(-(-(((i81 ^ i83) | (i81 & i83)) * (-301)))))) - 1;
            int i85 = ~((~i78) | iNextInt);
            int i86 = -(-((((-90) & i85) | ((-90) ^ i85)) * 301));
            Object[] objArr4 = new Object[1];
            f(i56, s, i77, (byte) (((i84 | i86) << 1) - (i86 ^ i84)), (-38) - (~(-(-(ViewConfiguration.getTouchSlop() >> 8)))), objArr4);
            Object objInvoke = cls.getMethod((String) objArr4[0], null).invoke(context, null);
            int i87 = -(SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1));
            int i88 = (i87 & 754252122) + (i87 | 754252122);
            short trimmedLength = (short) TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING);
            int i89 = -(-(ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)));
            int i90 = ((i89 | 2042115444) << 1) - (i89 ^ 2042115444);
            int i91 = -View.combineMeasuredStates(0, 0);
            byte b2 = (byte) ((i91 ^ (-30)) + ((i91 & (-30)) << 1));
            int i92 = -(Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1));
            int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
            int i93 = i92 * (-574);
            int i94 = ((i93 | 20664) << 1) - (i93 ^ 20664);
            int i95 = ~i92;
            int i96 = ~iMaxMemory;
            int i97 = ~(i95 | i96);
            int i98 = ~(35 | iMaxMemory);
            int i99 = ((i97 ^ i98) | (i98 & i97)) * 1150;
            int i100 = ((i94 | i99) << 1) - (i99 ^ i94);
            int i101 = ~((35 ^ iMaxMemory) | (35 & iMaxMemory));
            int i102 = ~((i96 ^ (-36)) | (i96 & (-36)));
            int i103 = -(-(((i101 & i102) | (i101 ^ i102)) * (-575)));
            int i104 = (i100 & i103) + (i103 | i100);
            int i105 = ~((i95 ^ iMaxMemory) | (i95 & iMaxMemory));
            int i106 = ~iMaxMemory;
            int i107 = ~((i106 & i92) | (i106 ^ i92));
            int i108 = -(-(((i105 & i107) | (i105 ^ i107)) * 575));
            Object[] objArr5 = new Object[1];
            f(i88, trimmedLength, i90, b2, ((i104 | i108) << 1) - (i108 ^ i104), objArr5);
            Class<?> cls2 = Class.forName((String) objArr5[0]);
            int i109 = 754252154 - (~(-TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0)));
            short scrollBarFadeDuration = (short) (ViewConfiguration.getScrollBarFadeDuration() >> 16);
            int i110 = -(ViewConfiguration.getKeyRepeatTimeout() >> 16);
            int priority2 = Thread.currentThread().getPriority();
            int i111 = (i110 ^ 2042115450) | (i110 & 2042115450);
            int i112 = ~i111;
            int i113 = ~((i110 ^ priority2) | (i110 & priority2));
            int i114 = ((i110 * (-743)) - 1168323862) + (((~(2042115450 | priority2)) | (i112 ^ i113) | (i112 & i113)) * (-744));
            int i115 = ~priority2;
            int i116 = ~i110;
            int i117 = ~((i116 & (-2042115451)) | (i116 ^ (-2042115451)));
            int i118 = -(-(((i117 & i115) | (i115 ^ i117)) * 744));
            int i119 = (i114 ^ i118) + ((i118 & i114) << 1) + ((i111 | priority2) * 744);
            int i120 = -(ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
            Object[] objArr6 = new Object[1];
            f(i109, scrollBarFadeDuration, i119, (byte) ((i120 ^ 2) + ((i120 & 2) << 1)), (-37) - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), objArr6);
            if ((cls2.getField((String) objArr6[0]).getInt(objInvoke) & 2) != 0) {
                int i121 = j + 55;
                g = i121 % 128;
                if (i121 % 2 != 0) {
                    z = false;
                } else {
                    z = true;
                }
            } else {
                z = false;
            }
            if (z) {
                objArr = new Object[]{new int[]{i}, new int[]{(i & (-2)) | (i30 & 1)}, null, new int[1]};
                int id = (int) Thread.currentThread().getId();
                int i122 = (-1088984892) + (((~((-456640027) | id)) | 186091024 | (~(271073418 | id))) * (-754));
                int i123 = ~((-186091025) | id);
                int i124 = ~id;
                int i125 = i122 + ((i123 | (~(457164442 | i124))) * (-754)) + ((i124 | (-456640027)) * 754);
                int i126 = (-13009) - (~(-(-(i125 * 408))));
                int i127 = ~i125;
                int i128 = ~((i127 & 16) | (i127 ^ 16));
                int i129 = ~((i ^ 16) | (i & 16));
                int i130 = i126 + (((i128 & i129) | (i128 ^ i129)) * (-814));
                int i131 = ~i125;
                int i132 = ~((i131 & i34) | (i131 ^ i34));
                int i133 = ~(((-17) & i125) | ((-17) ^ i125));
                int i134 = i130 + (((i132 & i133) | (i132 ^ i133) | (~(i | 16))) * 407);
                int i135 = (~((-17) | i)) | (~(((-17) ^ i125) | ((-17) & i125)));
                int i136 = ~((i125 ^ i) | (i125 & i));
                int i137 = i134 + (((i135 & i136) | (i135 ^ i136)) * 407) + i3;
                int i138 = i137 ^ (i137 << 13);
                int i139 = i138 ^ (i138 >>> 17);
                c2 = 0;
                ((int[]) objArr[3])[0] = i139 ^ (i139 << 5);
            } else {
                objArr = new Object[]{new int[]{i}, new int[]{i}, null, new int[1]};
                int elapsedCpuTime = (int) Process.getElapsedCpuTime();
                int i140 = -(-((((-1709935380) + (((~((~elapsedCpuTime) | (-13906912))) | 8393413) * 446)) + (((~(elapsedCpuTime | (-5513499))) | 705413120) * 446)) - 551505098));
                int i141 = (i3 ^ i140) + ((i140 & i3) << 1);
                int i142 = i141 << 13;
                int i143 = (i142 | i141) & (~(i141 & i142));
                int i144 = i143 >>> 17;
                int i145 = (i143 | i144) & (~(i143 & i144));
                int i146 = i145 << 5;
                c2 = 0;
                ((int[]) objArr[3])[0] = ((~i145) & i146) | ((~i146) & i145);
            }
            if (((int[]) objArr[1])[c2] != i) {
                g = (j + 119) % 128;
                return objArr;
            }
            try {
                Object objE = e.e(1423865670);
                if (objE == null) {
                    int iKeyCodeFromString = 1796 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING);
                    int edgeSlop = (ViewConfiguration.getEdgeSlop() >> 16) + 20;
                    char cLastIndexOf = (char) ((-1) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0));
                    byte b3 = (byte) 1;
                    byte b4 = (byte) (b3 - 1);
                    Object[] objArr7 = new Object[1];
                    h(b3, b4, b4, objArr7);
                    objE = e.a(iKeyCodeFromString, edgeSlop, cLastIndexOf, -222671265, false, (String) objArr7[0], new Class[0]);
                }
                Set set = (Set) ((Method) objE).invoke(null, null);
                Object objE2 = e.e(-1759989526);
                if (objE2 == null) {
                    int scrollDefaultDelay = (ViewConfiguration.getScrollDefaultDelay() >> 16) + 1796;
                    int iIndexOf2 = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 21;
                    char cCombineMeasuredStates = (char) View.combineMeasuredStates(0, 0);
                    byte b5 = (byte) ($$b & 3);
                    byte b10 = (byte) (b5 - 2);
                    Object[] objArr8 = new Object[1];
                    h(b5, b10, b10, objArr8);
                    objE2 = e.a(scrollDefaultDelay, iIndexOf2, cCombineMeasuredStates, 830245363, false, (String) objArr8[0], null);
                }
                if (!set.contains(((Field) objE2).get(null))) {
                    Object objE3 = e.e(-1758142484);
                    if (objE3 == null) {
                        int gidForName = Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 1797;
                        int gidForName2 = 19 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING);
                        char scrollBarSize = (char) (ViewConfiguration.getScrollBarSize() >> 8);
                        byte b11 = (byte) 0;
                        byte b12 = b11;
                        Object[] objArr9 = new Object[1];
                        h(b11, b12, b12, objArr9);
                        objE3 = e.a(gidForName, gidForName2, scrollBarSize, 827385589, false, (String) objArr9[0], null);
                    }
                    if (set.contains(((Field) objE3).get(null))) {
                        if (Build.VERSION.SDK_INT == 30) {
                            int i147 = (j + 5) % 128;
                            g = i147;
                            Object[] objArr10 = {new int[]{i}, new int[]{i}, null, new int[]{((~i) & i) | ((~i) & i)}};
                            int i148 = (~((-268908485) | i)) | (~(458804960 | i30));
                            int i149 = ~(268908484 | i30);
                            int i150 = (i3 - (~(-(-(((1525379636 + ((i148 | i149) * (-516))) + (((~(i | (-268437185))) | (~((-190367777) | i30))) * 516)) + ((190367776 | i149) * 516)))))) - 1;
                            int i151 = i150 << 13;
                            int i152 = ((~i150) & i151) | ((~i151) & i150);
                            int i153 = i152 >>> 17;
                            int i154 = ((~i152) & i153) | ((~i153) & i152);
                            int i155 = i154 << 5;
                            j = ((i147 ^ 55) + ((i147 & 55) << 1)) % 128;
                            return objArr10;
                        }
                    }
                } else if (Build.VERSION.SDK_INT == 30) {
                    int i1410 = (j + 5) % 128;
                    g = i1410;
                    Object[] objArr11 = {new int[]{i}, new int[]{i}, null, new int[]{((~i154) & i155) | ((~i155) & i154)}};
                    int i1411 = (~((-268908485) | i)) | (~(458804960 | i30));
                    int i1412 = ~(268908484 | i30);
                    int i156 = (i3 - (~(-(-(((1525379636 + ((i1411 | i1412) * (-516))) + (((~(i | (-268437185))) | (~((-190367777) | i30))) * 516)) + ((190367776 | i1412) * 516)))))) - 1;
                    int i157 = i156 << 13;
                    int i158 = ((~i156) & i157) | ((~i157) & i156);
                    int i159 = i158 >>> 17;
                    int i1510 = ((~i158) & i159) | ((~i159) & i158);
                    int i1511 = i1510 << 5;
                    j = ((i1410 ^ 55) + ((i1410 & 55) << 1)) % 128;
                    return objArr11;
                }
                if ((i2 & 32) == 0) {
                    g = (j + 63) % 128;
                    try {
                        if (Build.VERSION.SDK_INT > 33) {
                            j = (g + 31) % 128;
                            int i160 = -TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0');
                            int i161 = (i160 & 754252159) + (i160 | 754252159);
                            short doubleTapTimeout = (short) (ViewConfiguration.getDoubleTapTimeout() >> 16);
                            int i162 = -ExpandableListView.getPackedPositionChild(0L);
                            int i163 = (i162 ^ 2042115394) + ((i162 & 2042115394) << 1);
                            int iLastIndexOf = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
                            int i164 = iLastIndexOf * 784;
                            int i165 = (((i164 | 62560) << 1) - (i164 ^ 62560)) - 61857;
                            int i166 = ~iLastIndexOf;
                            int i167 = (i166 ^ i30) | (i166 & i30);
                            int i168 = -(-((~((i167 & (-80)) | (i167 ^ (-80)))) * (-783)));
                            int i169 = ((i165 | i168) << 1) - (i168 ^ i165);
                            int i170 = ~((i30 ^ (-80)) | (i30 & (-80)));
                            int i171 = ((i166 & i170) | (i166 ^ i170)) * 783;
                            byte b13 = (byte) ((i169 ^ i171) + ((i171 & i169) << 1));
                            int i172 = -(-KeyEvent.normalizeMetaState(0));
                            Object[] objArr12 = new Object[1];
                            f(i161, doubleTapTimeout, i163, b13, (i172 ^ (-37)) + ((i172 & (-37)) << 1), objArr12);
                            try {
                                Object[] objArr13 = {(String) objArr12[0]};
                                Object objE4 = e.e(773850162);
                                if (objE4 == null) {
                                    int iMyTid2 = (Process.myTid() >> 22) + 2099;
                                    int iIndexOf3 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 19;
                                    char size = (char) (View.MeasureSpec.getSize(0) + 60986);
                                    byte b14 = (byte) 1;
                                    byte b15 = (byte) (b14 - 1);
                                    Object[] objArr14 = new Object[1];
                                    h(b14, b15, b15, objArr14);
                                    objE4 = e.a(iMyTid2, iIndexOf3, size, -2008793813, false, (String) objArr14[0], new Class[]{String.class});
                                }
                                long jLongValue = ((Long) ((Method) objE4).invoke(null, objArr13)).longValue();
                                long j2 = -774248527;
                                long j3 = 471;
                                long j4 = (j3 * j2) + (j3 * jLongValue);
                                long j5 = -470;
                                long j10 = j4 + ((j2 | jLongValue) * j5);
                                long j11 = -1;
                                long j12 = jLongValue ^ j11;
                                long j13 = i;
                                long j14 = (((j13 ^ j11) | j2) | jLongValue) ^ j11;
                                long j15 = j10 + (j5 * ((((j2 ^ j11) | j12) ^ j11) | ((j12 | j13) ^ j11) | j14)) + (((long) 470) * (((j13 | (j12 | j2)) ^ j11) | j14)) + ((long) 1682782975);
                                int i173 = (int) (j15 >> 32);
                                int i174 = ~((~((int) Process.getStartElapsedRealtime())) | (-1432503798));
                                int i175 = i173 & (((9510922 | i174) * (-970)) + 667826062 + ((i174 | (-1442014720)) * 970));
                                int i176 = (int) j15;
                                int iMaxMemory2 = (int) Runtime.getRuntime().maxMemory();
                                int i177 = ~iMaxMemory2;
                                int i178 = i176 & ((-1210571503) + ((iMaxMemory2 | 1413484612) * 988) + (((~((-12559676) | i177)) | 1377553) * (-1976)) + (((~(iMaxMemory2 | 1424666734)) | 1413484612 | (~((-1424666735) | i177))) * 988));
                                if (((i175 & i178) | (i175 ^ i178)) == 1) {
                                    int i179 = (g + 3) % 128;
                                    j = i179;
                                    g = (((i179 | 49) << 1) - (i179 ^ 49)) % 128;
                                    zEquals = true;
                                } else {
                                    g = (j + 83) % 128;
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
                            int iIndexOf4 = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0);
                            int elapsedCpuTime2 = (int) Process.getElapsedCpuTime();
                            int i180 = ~(((-754252190) ^ iIndexOf4) | ((-754252190) & iIndexOf4));
                            int i181 = ~elapsedCpuTime2;
                            int i182 = ~((i181 & iIndexOf4) | (i181 ^ iIndexOf4));
                            int i183 = (iIndexOf4 * (-711)) + 910898757 + (((i180 & i182) | (i180 ^ i182)) * (-712));
                            int i184 = ~elapsedCpuTime2;
                            int i185 = ((-754252190) ^ i184) | ((-754252190) & i184);
                            int i186 = ~((i185 & iIndexOf4) | (i185 ^ iIndexOf4));
                            int i187 = (754252189 & iIndexOf4) | (iIndexOf4 ^ 754252189);
                            int i188 = ~((elapsedCpuTime2 & i187) | (i187 ^ elapsedCpuTime2));
                            int i189 = i183 + (((i188 & i186) | (i186 ^ i188)) * (-712)) + (((~(i184 | iIndexOf4)) | (-754252190)) * 712);
                            short deadChar = (short) KeyEvent.getDeadChar(0, 0);
                            int iArgb = 2042115462 - Color.argb(0, 0, 0, 0);
                            int i190 = -(ViewConfiguration.getTapTimeout() >> 16);
                            int i191 = ~i190;
                            int i192 = ~((i191 & 3) | (i191 ^ 3));
                            int i193 = (-4) | i190;
                            int i194 = ~((i193 & i) | (i193 ^ i));
                            int i195 = (((i190 * 450) - 1344) - (~(((i194 & i192) | (i192 ^ i194)) * 449))) - 1;
                            int i196 = -(-(i192 * (-1347)));
                            int i197 = ((i195 | i196) << 1) - (i195 ^ i196);
                            int i198 = ~i190;
                            int i199 = ~((i198 & 3) | (i198 ^ 3));
                            int i200 = ((-4) ^ i34) | ((-4) & i34);
                            int i201 = ~((i190 & i200) | (i200 ^ i190));
                            int i202 = ((i201 & i199) | (i199 ^ i201)) * 449;
                            byte b16 = (byte) (((i197 | i202) << 1) - (i202 ^ i197));
                            int i203 = -Color.blue(0);
                            int i204 = i203 * 221;
                            int i205 = (i30 ^ i203) | (i30 & i203);
                            int i206 = (((((i204 ^ 8103) + ((i204 & 8103) << 1)) - (~(((~((~i203) | 36)) | (~((i205 & (-37)) | (i205 ^ (-37))))) * 220))) - 1) - (~(-(-(((~((i30 ^ (-37)) | (i30 & (-37)))) | i203) * (-440)))))) - 1;
                            int i207 = (i203 & (-37)) | (i203 ^ (-37));
                            int i208 = ((i207 & i) | (i207 ^ i)) * 220;
                            int i209 = (i206 & i208) + (i208 | i206);
                            Object[] objArr15 = new Object[1];
                            f(i189, deadChar, iArgb, b16, i209, objArr15);
                            try {
                                Object[] objArr16 = {(String) objArr15[0]};
                                Object objE5 = e.e(-1308941490);
                                if (objE5 == null) {
                                    int i210 = 976 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1));
                                    int i211 = 20 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1));
                                    char cArgb = (char) (8784 - Color.argb(0, 0, 0, 0));
                                    byte b17 = (byte) ($$b & 3);
                                    byte b18 = (byte) (b17 - 2);
                                    Object[] objArr17 = new Object[1];
                                    h(b17, b18, b18, objArr17);
                                    objE5 = e.a(i210, i211, cArgb, 396302935, false, (String) objArr17[0], new Class[]{String.class});
                                }
                                Object objInvoke2 = ((Method) objE5).invoke(null, objArr16);
                                int i212 = -(ViewConfiguration.getWindowTouchSlop() >> 8);
                                int i213 = (i212 * 784) - 1414701630;
                                int i214 = (i213 ^ (-2126012682)) + ((i213 & (-2126012682)) << 1);
                                int i215 = ~i212;
                                int i216 = (i215 ^ i34) | (i215 & i34);
                                int i217 = i214 + ((~((i216 & 754252201) | (i216 ^ 754252201))) * (-783)) + ((i215 | (~((i30 ^ 754252201) | (754252201 & i30)))) * 783);
                                short deadChar2 = (short) KeyEvent.getDeadChar(0, 0);
                                int iLastIndexOf2 = 2042115396 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
                                int longPressTimeout = ViewConfiguration.getLongPressTimeout() >> 16;
                                int i218 = longPressTimeout * 784;
                                int i219 = (i218 & (-16422)) + (i218 | (-16422)) + 17226;
                                int i220 = ~longPressTimeout;
                                int i221 = (i220 ^ i30) | (i220 & i30);
                                int i222 = (i219 - (~((~((i221 & 21) | (i221 ^ 21))) * (-783)))) - 1;
                                int i223 = ~((i34 ^ 21) | (i34 & 21));
                                byte b19 = (byte) ((i222 - (~(((i220 & i223) | (i220 ^ i223)) * 783))) - 1);
                                int iIndexOf5 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0);
                                int startUptimeMillis = (int) Process.getStartUptimeMillis();
                                int i224 = (iIndexOf5 * (-344)) + 12728;
                                int i225 = ~iIndexOf5;
                                int i226 = ~((i225 ^ 36) | (i225 & 36));
                                int i227 = ~iIndexOf5;
                                int i228 = ~((i227 ^ startUptimeMillis) | (i227 & startUptimeMillis));
                                int i229 = -(-(((i226 & i228) | (i226 ^ i228)) * 345));
                                int i230 = ((i224 | i229) << 1) - (i224 ^ i229);
                                int i231 = ~startUptimeMillis;
                                int i232 = ~((i231 & i225) | (i225 ^ i231));
                                int i233 = ~((iIndexOf5 & 36) | (36 ^ iIndexOf5));
                                int i234 = ((i233 & i232) | (i232 ^ i233)) * 345;
                                int i235 = (i230 & i234) + (i234 | i230);
                                int i236 = (i227 ^ 36) | (36 & i227);
                                Object[] objArr18 = new Object[1];
                                f(i217, deadChar2, iLastIndexOf2, b19, (i235 - (~((~((i236 & startUptimeMillis) | (i236 ^ startUptimeMillis))) * 345))) - 1, objArr18);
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
                    if (zEquals) {
                        Object[] objArr19 = {new int[]{i}, new int[]{i ^ 10}, null, new int[1]};
                        int i237 = ~((-329565543) | i);
                        int i238 = (((-1501329496) + (((-1057278988) | i237) * (-220))) + ((i237 | 10486116) * 220)) - 751045956;
                        int priority3 = Thread.currentThread().getPriority();
                        int i239 = (-3905) - (~(-(-(i238 * 246))));
                        int i240 = ~i238;
                        int i241 = ~priority3;
                        int i242 = ~((i241 & i240) | (i240 ^ i241));
                        int i243 = ~((i240 ^ 16) | (i240 & 16));
                        int i244 = -(-(((i242 & i243) | (i242 ^ i243)) * (-245)));
                        int i245 = (priority3 & i240) | (i240 ^ priority3);
                        int i246 = (((i239 | i244) << 1) - (i239 ^ i244)) + ((~i245) * (-245));
                        int i247 = ~i245;
                        int i248 = i246 + (((i247 & 16) | (i247 ^ 16)) * 245);
                        int i249 = i248 * 399;
                        int i250 = i3 * 399;
                        int i251 = (i249 ^ i250) + ((i249 & i250) << 1);
                        int i252 = ~i248;
                        int i253 = ~(i252 | i3);
                        int i254 = ~i3;
                        int i255 = ~((i254 & i248) | (i254 ^ i248));
                        int i256 = (i253 & i255) | (i253 ^ i255);
                        int i257 = ~i3;
                        int i258 = ~((i & i257) | (i257 ^ i));
                        int i259 = -(-(((i258 & i256) | (i256 ^ i258)) * 398));
                        int i260 = (i251 & i259) + (i259 | i251);
                        int i261 = ((i248 ^ i3) | (i248 & i3)) * (-1194);
                        int i262 = ((i260 | i261) << 1) - (i261 ^ i260);
                        int i263 = ~((i257 ^ i30) | (i257 & i30));
                        int i264 = ~((i252 & i3) | (i252 ^ i3));
                        int i265 = (i264 & i263) | (i263 ^ i264);
                        int i266 = ~((i257 ^ i248) | (i257 & i248));
                        int i267 = ((i265 & i266) | (i265 ^ i266)) * 398;
                        int i268 = (i262 & i267) + (i267 | i262);
                        int i269 = i268 << 13;
                        int i270 = (i269 | i268) & (~(i268 & i269));
                        int i271 = i270 >>> 17;
                        int i272 = ((~i270) & i271) | ((~i271) & i270);
                        int i273 = i272 << 5;
                        ((int[]) objArr19[3])[0] = (i272 | i273) & (~(i272 & i273));
                        return objArr19;
                    }
                }
                Object[] objArr20 = {new int[]{i}, new int[]{i}, null, new int[1]};
                int id2 = (int) Thread.currentThread().getId();
                int i274 = ~((-67110918) | id2);
                int i275 = ~id2;
                int i276 = (-1174227979) + ((i274 | (~((-34256401) | i275))) * 497) + (((~(id2 | (-34256401))) | (~((-626346128) | i275)) | 559235210) * 497);
                int iMyPid = Process.myPid();
                int i277 = ~i276;
                int i278 = ~((i277 & i3) | (i277 ^ i3));
                int i279 = ~i3;
                int i280 = ~((i279 & i276) | (i279 ^ i276));
                int i281 = i278 | i280;
                int i282 = ~i3;
                int i283 = ~((i282 ^ iMyPid) | (i282 & iMyPid));
                int i284 = (((i276 * (-523)) + (i3 * 263)) - (~(((i281 & i283) | (i281 ^ i283)) * 262))) - 1;
                int i285 = i280 * (-786);
                int i286 = (i284 & i285) + (i284 | i285);
                int i287 = (~((~iMyPid) | i282)) | (~(i3 | (~i276)));
                int i288 = ~(i282 | i276);
                int i289 = -(-(((i287 & i288) | (i287 ^ i288)) * 262));
                int i290 = (i286 ^ i289) + ((i289 & i286) << 1);
                int i291 = (i290 << 13) ^ i290;
                int i292 = i291 >>> 17;
                int i293 = ((~i291) & i292) | ((~i292) & i291);
                ((int[]) objArr20[3])[0] = i293 ^ (i293 << 5);
                int i294 = j;
                int i295 = (i294 & 91) + (i294 | 91);
                g = i295 % 128;
                if (i295 % 2 != 0) {
                    int i296 = 65 / 0;
                }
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

    /* JADX WARN: Code duplicated, block: B:68:0x027a  */
    /* JADX WARN: Code duplicated, block: B:69:0x029b  */
    private static void f(int i, short s, int i2, byte b2, int i3, Object[] objArr) throws Throwable {
        int i4;
        int i5;
        long j2;
        int i10;
        int i11;
        l lVar = new l();
        StringBuilder sb = new StringBuilder();
        try {
            int i12 = 1;
            Object[] objArr2 = {Integer.valueOf(i3), Integer.valueOf(c)};
            int i13 = 0;
            Object objE = e.e(1036609180);
            char c2 = '0';
            Class cls = Integer.TYPE;
            if (objE == null) {
                byte b3 = (byte) 0;
                byte b4 = (byte) (b3 + 1);
                objE = e.a(TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 1143, 19 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), (char) ExpandableListView.getPackedPositionGroup(0L), -1683136635, false, $$e(b3, b4, (byte) (-b4)), new Class[]{cls, cls});
            }
            int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
            if (iIntValue == -1) {
                $10 = ($11 + 27) % 128;
                i4 = 1;
            } else {
                i4 = 0;
            }
            if (i4 != 0) {
                int i14 = $10 + 63;
                $11 = i14 % 128;
                if (i14 % 2 == 0) {
                    throw null;
                }
                byte[] bArr = a;
                if (bArr != null) {
                    int length = bArr.length;
                    j2 = -4629929882874451924L;
                    byte[] bArr2 = new byte[length];
                    int i15 = 0;
                    while (i15 < length) {
                        int i16 = i12;
                        $11 = ($10 + 87) % 128;
                        Object[] objArr3 = {Integer.valueOf(bArr[i15])};
                        Object objE2 = e.e(-1408393621);
                        if (objE2 == null) {
                            int iIndexOf = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, c2, i13) + 1349;
                            int i17 = 20 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                            char cCombineMeasuredStates = (char) (View.combineMeasuredStates(i13, i13) + 40574);
                            byte b5 = (byte) i13;
                            byte b10 = b5;
                            objE2 = e.a(iIndexOf, i17, cCombineMeasuredStates, 174696306, false, $$e(b5, b10, (byte) (b10 - 1)), new Class[]{cls});
                        }
                        bArr2[i15] = ((Byte) ((Method) objE2).invoke(null, objArr3)).byteValue();
                        i15++;
                        i12 = i16;
                        i13 = i13;
                        c2 = '0';
                    }
                    bArr = bArr2;
                } else {
                    j2 = -4629929882874451924L;
                }
                i5 = i12;
                int i18 = i13;
                if (bArr != null) {
                    byte[] bArr3 = a;
                    Object[] objArr4 = new Object[2];
                    objArr4[i5] = Integer.valueOf(d);
                    objArr4[i18] = Integer.valueOf(i);
                    Object objE3 = e.e(1036609180);
                    if (objE3 == null) {
                        byte b11 = (byte) i18;
                        byte b12 = (byte) (b11 + 1);
                        objE3 = e.a(Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 1143, (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 19, (char) (TypedValue.complexToFraction(i18, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(i18, 0.0f, 0.0f) == 0.0f ? 0 : -1)), -1683136635, false, $$e(b11, b12, (byte) (-b12)), new Class[]{cls, cls});
                    }
                    iIntValue = (byte) (((byte) (((long) bArr3[((Integer) ((Method) objE3).invoke(null, objArr4)).intValue()]) ^ j2)) + ((int) (((long) c) ^ j2)));
                } else {
                    iIntValue = (short) (((short) (((long) e[i + ((int) (((long) d) ^ j2))]) ^ j2)) + ((int) (((long) c) ^ j2)));
                }
            } else {
                i5 = 1;
                j2 = -4629929882874451924L;
            }
            if (iIntValue > 0) {
                lVar.c = ((i + iIntValue) - 2) + ((int) (((long) d) ^ j2)) + i4;
                int i19 = b;
                Object[] objArr5 = new Object[4];
                objArr5[3] = sb;
                objArr5[2] = Integer.valueOf(i19);
                objArr5[i5] = Integer.valueOf(i2);
                objArr5[0] = lVar;
                Object objE4 = e.e(-1850415226);
                if (objE4 == null) {
                    byte b13 = (byte) 0;
                    byte b14 = (byte) (b13 + 3);
                    objE4 = e.a(((Process.getThreadPriority(0) + 20) >> 6) + 2158, 20 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), (char) (TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 9700), 936435359, false, $$e(b13, b14, (byte) (b14 - 4)), new Class[]{Object.class, cls, cls, Object.class});
                }
                ((StringBuilder) ((Method) objE4).invoke(null, objArr5)).append(lVar.b);
                lVar.a = lVar.b;
                byte[] bArr4 = a;
                if (bArr4 != null) {
                    int length2 = bArr4.length;
                    byte[] bArr5 = new byte[length2];
                    int i20 = 0;
                    while (i20 < length2) {
                        int i21 = $10 + 71;
                        $11 = i21 % 128;
                        if (i21 % 2 == 0) {
                            bArr5[i20] = (byte) (((long) bArr4[i20]) & j2);
                        } else {
                            bArr5[i20] = (byte) (((long) bArr4[i20]) ^ j2);
                            i20++;
                        }
                    }
                    bArr4 = bArr5;
                }
                if (bArr4 != null) {
                    i10 = i5;
                    i11 = i10;
                } else {
                    i10 = i5;
                    i11 = 0;
                }
                lVar.e = i10;
                while (lVar.e < iIntValue) {
                    int i22 = $11;
                    int i23 = i22 + 111;
                    $10 = i23 % 128;
                    if (i23 % 2 != 0) {
                        int i24 = 20 / 0;
                        if (i11 != 0) {
                            byte[] bArr6 = a;
                            int i25 = lVar.c;
                            lVar.c = i25 - 1;
                            lVar.b = (char) (lVar.a + (((byte) (((byte) (((long) bArr6[i25]) ^ j2)) + s)) ^ b2));
                            $10 = (i22 + 99) % 128;
                        } else {
                            short[] sArr = e;
                            int i26 = lVar.c;
                            lVar.c = i26 - 1;
                            lVar.b = (char) (lVar.a + (((short) (((short) (((long) sArr[i26]) ^ j2)) + s)) ^ b2));
                        }
                    } else if (i11 != 0) {
                        byte[] bArr7 = a;
                        int i27 = lVar.c;
                        lVar.c = i27 - 1;
                        lVar.b = (char) (lVar.a + (((byte) (((byte) (((long) bArr7[i27]) ^ j2)) + s)) ^ b2));
                        $10 = (i22 + 99) % 128;
                    } else {
                        short[] sArr2 = e;
                        int i28 = lVar.c;
                        lVar.c = i28 - 1;
                        lVar.b = (char) (lVar.a + (((short) (((short) (((long) sArr2[i28]) ^ j2)) + s)) ^ b2));
                    }
                    sb.append(lVar.b);
                    lVar.a = lVar.b;
                    lVar.e++;
                    $10 = ($11 + 23) % 128;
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
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:11:0x0031). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0028
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void h(short r6, short r7, byte r8, java.lang.Object[] r9) {
        /*
            int r7 = r7 * 3
            int r7 = 4 - r7
            int r8 = r8 * 3
            int r0 = 1 - r8
            int r6 = 100 - r6
            byte[] r1 = com.assaabloy.seos.access.commands.AkeInTerminalModeCertificateExchangeToTerminal.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            int r8 = 0 - r8
            if (r1 != 0) goto L17
            r3 = r1
            r4 = r2
            r1 = r7
            goto L31
        L17:
            r3 = r7
            r7 = r6
            r6 = r3
            r3 = r2
        L1b:
            byte r4 = (byte) r7
            r0[r3] = r4
            if (r3 != r8) goto L28
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            r9[r2] = r6
            return
        L28:
            int r3 = r3 + 1
            r4 = r1[r6]
            r5 = r1
            r1 = r6
            r6 = r4
            r4 = r3
            r3 = r5
        L31:
            int r6 = -r6
            int r7 = r7 + r6
            int r6 = r1 + 1
            r1 = r3
            r3 = r4
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.commands.AkeInTerminalModeCertificateExchangeToTerminal.h(short, short, byte, java.lang.Object[]):void");
    }

    static void init$0() {
        $$a = new byte[]{24, -39, -118, 27};
        $$b = 238;
    }

    static void init$1() {
        $$c = new byte[]{94, 48, -70, SeosApduFactory.INS_SELECT_ADF};
        $$d = 26;
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public ApduCommand createCommand(SelectionResult selectionResult) {
        int i = j + 27;
        g = i % 128;
        if (i % 2 != 0) {
            SeosApduFactory.generalAuthenticateEccTerminalMode(this.keyNumber.keyReference(this.isTerminalGlobalKey)).setData(this.ephemeralResponseFromCard);
            throw null;
        }
        ApduCommand apduCommandGeneralAuthenticateEccTerminalMode = SeosApduFactory.generalAuthenticateEccTerminalMode(this.keyNumber.keyReference(this.isTerminalGlobalKey));
        apduCommandGeneralAuthenticateEccTerminalMode.setData(this.ephemeralResponseFromCard);
        return apduCommandGeneralAuthenticateEccTerminalMode;
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public /* bridge */ /* synthetic */ byte[] parseResponse(byte[] bArr) {
        int i = g + 123;
        j = i % 128;
        int i2 = i % 2;
        byte[] response2 = parseResponse2(bArr);
        if (i2 == 0) {
            int i3 = 84 / 0;
        }
        return response2;
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public boolean supportsSecureMessaging() {
        int i = g;
        int i2 = i + 49;
        j = i2 % 128;
        boolean z = i2 % 2 == 0;
        j = (i + 31) % 128;
        return z;
    }

    @Override // com.assaabloy.seos.access.commands.Command
    /* JADX INFO: renamed from: parseResponse, reason: avoid collision after fix types in other method */
    public byte[] parseResponse2(byte[] bArr) {
        int i = g + 23;
        j = i % 128;
        if (i % 2 == 0) {
            a.c(bArr).c(a.e);
            throw null;
        }
        if (!a.c(bArr).c(a.e)) {
            throw new SeosException("Invalid response, expected encrypted certificate tag in the authentication template");
        }
        j = (g + 29) % 128;
        return bArr;
    }
}
