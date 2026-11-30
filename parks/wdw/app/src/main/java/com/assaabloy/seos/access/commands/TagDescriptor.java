package com.assaabloy.seos.access.commands;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.recyclerview.widget.l;
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.domain.SeosTag;
import com.assaabloy.seos.access.internal.util.ArrayUtils;
import com.assaabloy.seos.access.internal.util.FluentOutputStream;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.k;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.Random;

/* JADX INFO: loaded from: classes13.dex */
public final class TagDescriptor {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10 = 0;
    private static int $11 = 0;
    private static final byte EXTENDED_HEADER_LIST_OBJECT = 77;
    private static final byte TAGLIST_OBJECT = 92;
    private static int a;
    private static byte[] b;
    private static int c;
    private static int d;
    private static short[] e;
    private static int f;
    private static char g;
    private static char h;
    private static char i;
    private static char j;
    private static int k;
    private final byte[] getCommandData;
    private final SeosTag tag;

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0026). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0022
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(short r5, byte r6, int r7) {
        /*
            int r5 = r5 * 3
            int r0 = 1 - r5
            int r7 = 114 - r7
            byte[] r1 = com.assaabloy.seos.access.commands.TagDescriptor.$$a
            int r6 = r6 * 2
            int r6 = 4 - r6
            byte[] r0 = new byte[r0]
            r2 = 0
            int r5 = 0 - r5
            if (r1 != 0) goto L16
            r4 = r6
            r3 = r2
            goto L26
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r7
            r0[r3] = r4
            if (r3 != r5) goto L22
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            return r5
        L22:
            r4 = r1[r6]
            int r3 = r3 + 1
        L26:
            int r6 = r6 + 1
            int r4 = -r4
            int r7 = r7 + r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.commands.TagDescriptor.$$c(short, byte, int):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        f = 0;
        k = 1;
        d = 2146936618;
        c = 1280141391;
        a = -143553533;
        b = new byte[]{-17, 34, -40, 38, 37, -44, 36, -42, 9, 15, 47, -46, -52, 1, 45, 47, -46, -20, 97, -27, SeosApduFactory.INS_PUT_DATA, 46, 59, 26, -108, 36, 34, -42, 44, 57, 45, -39, 100, -107, 54, -62, 52, -42, -126, 36, -43, 45, -62, 36, 35, -49, -43, 45, -35, 47, -47, 32, -5, 38, -43, SeosApduFactory.INS_AUTHENTICATE, -73, -125, -102, -96, -115, -123, -75, SeosApduFactory.INS_AUTHENTICATE, -119, -104, 83, -98, -115, -110, -50, -1, -9, -28, -50, -59, -111, -1, -9, -25, -15, -5, -54, SeosApduFactory.INS_PUT_DATA, -70, -2, 59, -93, -9, -14, -22, -9, -8, -51, 38, -77, -4, -29, -2, -49, -25, -50, SeosApduFactory.INS_AUTHENTICATE, 97, 16, 69, 4, 110, 102, 22, 96, 106, 121, 12, 127, 110, -105, SeosApduFactory.INS_PUT_DATA, -54, 63, -2, SeosApduFactory.INS_RESPONSE, -40, -56, -38, -36, -45, 60, -125, -57, 28, -124, -40, SeosApduFactory.INS_PUT_DATA, -13, -40, -63, -42, 15, -108, -59, -60, -57, -48, -56, -41, -117, -43, -14, -60, SeosApduFactory.INS_RESPONSE, -46, -14, -34, -59, -51, -114, 0, 50, 6, -43, -107, -49, -63, -35, 47, -49, SeosApduFactory.INS_PUT_DATA, -62, 42, 57, -99, -63, 30, -122, -38, -43, -51, -38, -61, -48, 9, -106, -57, -58, -63, -46, -54, -47, -104, 79, 101, 115, 114, 97, 113, 99, 86, 84, 116, 127, 25, 16, 69, 122, 127, 76, 105, 86, 27, 75, 122};
        i = (char) 21163;
        j = (char) 42660;
        g = (char) 7237;
        h = (char) 10514;
    }

    private TagDescriptor(SeosTag seosTag, byte[] bArr) {
        this.tag = seosTag;
        this.getCommandData = ArrayUtils.copy(bArr);
    }

    public static Object[] d(Context context, int i2, int i3) {
        char c2;
        if (context == null) {
            Object[] objArr = {new int[]{i2}, new int[]{i2}, null, new int[1]};
            int i4 = ~i2;
            int i5 = (((-601251924) + (((~((-398164720) | i4)) | (~((-329548726) | i2))) * (-370))) + ((((~(i2 | (-398164720))) | (~(i4 | (-329548726)))) | (-398427136)) * (-370))) - 1389152256;
            int iMyUid = Process.myUid();
            int i10 = -(-(i5 * (-949)));
            int i11 = ~((~i5) | (~iMyUid));
            int i12 = ~(((-1) ^ iMyUid) | iMyUid);
            int i13 = ((i11 & i12) | (i11 ^ i12)) * 1900;
            int i14 = ((i10 | i13) << 1) - (i10 ^ i13);
            int i15 = ~iMyUid;
            int i16 = ((~i15) | (~((i5 ^ iMyUid) | (i5 & iMyUid)))) * (-950);
            int i17 = (i3 - (~(-(-(((i14 ^ i16) + ((i16 & i14) << 1)) + (((~iMyUid) | (~((i15 & i5) | (i15 ^ i5)))) * 950)))))) - 1;
            int i18 = i17 << 13;
            int i19 = ((~i17) & i18) | ((~i18) & i17);
            int i20 = i19 >>> 17;
            int i21 = ((~i19) & i20) | ((~i20) & i19);
            int i22 = i21 << 5;
            ((int[]) objArr[3])[0] = (i21 | i22) & (~(i21 & i22));
            return objArr;
        }
        try {
            int maximumDrawingCacheSize = (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) - 867880710;
            int i23 = -(-(ViewConfiguration.getEdgeSlop() >> 16));
            short s = (short) (((i23 | (-3)) << 1) - (i23 ^ (-3)));
            int longPressTimeout = ViewConfiguration.getLongPressTimeout() >> 16;
            Object[] objArr2 = new Object[1];
            l(maximumDrawingCacheSize, s, (longPressTimeout & 1153637435) + (longPressTimeout | 1153637435), (byte) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), (ViewConfiguration.getScrollBarFadeDuration() >> 16) - 100, objArr2);
            Object[] objArr3 = (Object[]) Array.newInstance(Class.forName((String) objArr2[0]), 2);
            int defaultSize = View.getDefaultSize(0, 0);
            int iMyTid = Process.myTid();
            int i24 = (defaultSize * 989) - 30597;
            c2 = 3;
            int i25 = ~iMyTid;
            int i26 = ((-32) ^ i25) | ((-32) & i25);
            int i27 = ~((i26 ^ defaultSize) | (i26 & defaultSize));
            int i28 = (defaultSize ^ 31) | (defaultSize & 31);
            int i29 = ~((i28 ^ iMyTid) | (i28 & iMyTid));
            int i30 = ((i27 ^ i29) | (i29 & i27)) * 988;
            int i31 = (((i24 | i30) << 1) - (i24 ^ i30)) + ((defaultSize | (-32)) * (-988));
            int i32 = ~defaultSize;
            int i33 = (~((i32 & (-32)) | (i32 ^ (-32)))) | (~(((-32) ^ iMyTid) | ((-32) & iMyTid)));
            int i34 = ~iMyTid;
            int i35 = (i34 & defaultSize) | (i34 ^ defaultSize);
            int i36 = ~((i35 & 31) | (i35 ^ 31));
            int i37 = -(-(((i33 & i36) | (i33 ^ i36)) * 988));
            int i38 = (i31 ^ i37) + ((i37 & i31) << 1);
            try {
                Object[] objArr4 = new Object[1];
                m("諯㈵篣\uee2b訦뀾\ue4ec뗱㈕잾屛맒\uded1節ꄓ耯\uf6e6寮篣\uee2b訦뀾\ue4ec뗱㈕잾䰔\ue265\ue119⌯锚꺯", i38, objArr4);
                try {
                    Object[] objArr5 = {(String) objArr4[0]};
                    int iRgb = Color.rgb(0, 0, 0) - 851103494;
                    int i39 = (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
                    int i40 = (i39 * 659) + 1971;
                    int i41 = ~i39;
                    int i42 = (2 ^ i39) | (2 & i39);
                    int i43 = (~((i41 & (-3)) | (i41 ^ (-3)))) | (~i42);
                    int i44 = (i39 ^ i2) | (i39 & i2);
                    int i45 = ~i44;
                    int i46 = ((i43 ^ i45) | (i45 & i43)) * (-658);
                    int i47 = (i40 & i46) + (i40 | i46);
                    int i48 = (~i42) * 658;
                    int i49 = (i47 & i48) + (i48 | i47);
                    int i50 = ~(2 | i39);
                    int i51 = ~i44;
                    int i52 = -(-(((i50 & i51) | (i50 ^ i51)) * 658));
                    short s2 = (short) (((i49 | i52) << 1) - (i52 ^ i49));
                    int i53 = (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 1153637434;
                    byte bIndexOf = (byte) ((-1) - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0));
                    int i54 = -(ViewConfiguration.getJumpTapTimeout() >> 16);
                    int i55 = ((i54 | (-100)) << 1) - (i54 ^ (-100));
                    Object[] objArr6 = new Object[1];
                    l(iRgb, s2, i53, bIndexOf, i55, objArr6);
                    objArr3[0] = Class.forName((String) objArr6[0]).getDeclaredConstructor(String.class).newInstance(objArr5);
                    int i56 = -TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0);
                    int i57 = i56 * (-380);
                    int i58 = (i57 ^ 11460) + ((i57 & 11460) << 1);
                    int i59 = (i2 ^ 30) | (i2 & 30);
                    int i60 = ~i56;
                    int i61 = -(-(((i59 & i60) | (i59 ^ i60)) * (-381)));
                    int i62 = (i58 & i61) + (i61 | i58);
                    int i63 = ~i56;
                    int i64 = ~((i63 & (-31)) | (i63 ^ (-31)));
                    int i65 = ~i2;
                    int i66 = ~(i65 | 30);
                    int i67 = (i64 ^ i66) | (i66 & i64);
                    int i68 = ~(i56 | 30);
                    int i69 = -(-(((i68 & i67) | (i67 ^ i68)) * 381));
                    int i70 = (i62 & i69) + (i69 | i62);
                    int i71 = -(-((~((i60 ^ 30) | (i60 & 30))) * 381));
                    int i72 = ((i70 | i71) << 1) - (i71 ^ i70);
                    Object[] objArr7 = new Object[1];
                    m("穠⧌\u2d2f\ud947\uf6e6寮篣\uee2b訦뀾\ue4ec뗱㈕잾䰔\ue265\ud916宋ࣺ蕤빺暯ㄔ殢വ걄电斧貒쫳₠譐", i72, objArr7);
                    try {
                        Object[] objArr8 = {(String) objArr7[0]};
                        int i73 = (-867880711) - (~KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING));
                        short s3 = (short) ((-4) - (~(-(-(Process.myPid() >> 22)))));
                        int i74 = -(-Color.rgb(0, 0, 0));
                        byte b2 = (byte) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                        int i75 = -(-(PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)));
                        int i76 = (i75 ^ (-100)) + ((i75 & (-100)) << 1);
                        Object[] objArr9 = new Object[1];
                        l(i73, s3, (i74 & 1170414651) + (i74 | 1170414651), b2, i76, objArr9);
                        objArr3[1] = Class.forName((String) objArr9[0]).getDeclaredConstructor(String.class).newInstance(objArr8);
                        try {
                            int scrollDefaultDelay = ViewConfiguration.getScrollDefaultDelay() >> 16;
                            int iNextInt = new Random().nextInt(287988376);
                            int i77 = (((scrollDefaultDelay * 217) - 4945) - (~((~((scrollDefaultDelay ^ iNextInt) | (scrollDefaultDelay & iNextInt))) * 216))) - 1;
                            int i78 = scrollDefaultDelay | (-24);
                            int i79 = ~iNextInt;
                            int i80 = -(-(((i78 ^ i79) | (i78 & i79)) * (-216)));
                            int i81 = (i77 & i80) + (i77 | i80);
                            int i82 = ~((scrollDefaultDelay & i79) | (i79 ^ scrollDefaultDelay));
                            int i83 = ((i82 & 23) | (i82 ^ 23)) * 216;
                            int i84 = (i81 & i83) + (i81 | i83);
                            Object[] objArr10 = new Object[1];
                            m("Ж飤빺暯ㄔ殢轸ᖀⓌ眳밥퐛\udb49ᩖꥡⴟ泹䗈밥퐛잿ꝱ븘\ued88", i84, objArr10);
                            Class<?> cls = Class.forName((String) objArr10[0]);
                            int i85 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1));
                            int i86 = (i85 ^ (-867880672)) + ((i85 & (-867880672)) << 1);
                            int i87 = -View.combineMeasuredStates(0, 0);
                            int threadPriority = Process.getThreadPriority(0);
                            int i88 = -(((threadPriority & 20) + (threadPriority | 20)) >> 6);
                            int i89 = (i88 & 1153637432) + (i88 | 1153637432);
                            byte bRed = (byte) Color.red(0);
                            int i90 = -(ViewConfiguration.getWindowTouchSlop() >> 8);
                            float f2 = 0.0f;
                            int iNextInt2 = new Random().nextInt(516670622);
                            int i91 = i90 * (-947);
                            int i92 = (i91 & (-94900)) + (i91 | (-94900));
                            int i93 = ~i90;
                            int i94 = ~((99 ^ iNextInt2) | (99 & iNextInt2));
                            int i95 = ((i93 ^ i94) | (i94 & i93)) * (-948);
                            int i96 = (i92 & i95) + (i92 | i95);
                            int i97 = ~i90;
                            int i98 = (i97 ^ 99) | (i97 & 99);
                            int i99 = ~iNextInt2;
                            int i100 = (~((i98 ^ i99) | (i99 & i98))) * (-948);
                            int i101 = ((i96 | i100) << 1) - (i100 ^ i96);
                            int i102 = (i90 | 99) * 948;
                            int i103 = (i101 & i102) + (i102 | i101);
                            Object[] objArr11 = new Object[1];
                            l(i86, (short) ((i87 & 5) + (i87 | 5)), i89, bRed, i103, objArr11);
                            Object objInvoke = cls.getMethod((String) objArr11[0], null).invoke(context, null);
                            try {
                                int i104 = -(-(KeyEvent.getMaxKeyCode() >> 16));
                                int i105 = ((i104 | 23) << 1) - (i104 ^ 23);
                                Object[] objArr12 = new Object[1];
                                m("Ж飤빺暯ㄔ殢轸ᖀⓌ眳밥퐛\udb49ᩖꥡⴟ泹䗈밥퐛잿ꝱ븘\ued88", i105, objArr12);
                                Class<?> cls2 = Class.forName((String) objArr12[0]);
                                int minimumFlingVelocity = ViewConfiguration.getMinimumFlingVelocity() >> 16;
                                int i106 = (minimumFlingVelocity & (-867880655)) + (minimumFlingVelocity | (-867880655));
                                short s4 = (short) (92 - (~(-(-(TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))))));
                                int i107 = 1153637431 - (~(-(Process.myPid() >> 22)));
                                byte offsetBefore = (byte) TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
                                int i108 = -(SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1));
                                int i109 = (i108 ^ (-99)) + ((i108 & (-99)) << 1);
                                Object[] objArr13 = new Object[1];
                                l(i106, s4, i107, offsetBefore, i109, objArr13);
                                try {
                                    Object[] objArr14 = {cls2.getMethod((String) objArr13[0], null).invoke(context, null), 64};
                                    int i110 = (-867880642) - (~(-(ViewConfiguration.getKeyRepeatTimeout() >> 16)));
                                    int iIndexOf = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                                    int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
                                    int i111 = iIndexOf * 595;
                                    int i112 = (i111 & (-51041)) + (i111 | (-51041));
                                    int i113 = ~iIndexOf;
                                    int i114 = ~((i113 ^ 43) | (i113 & 43));
                                    int i115 = ~iElapsedRealtime;
                                    int i116 = ~((i115 ^ 43) | (i115 & 43));
                                    int i117 = i112 + (((i114 ^ i116) | (i116 & i114)) * (-1188));
                                    int i118 = ~(i113 | 43);
                                    int i119 = ~(((-44) ^ iElapsedRealtime) | ((-44) & iElapsedRealtime));
                                    int i120 = (i118 ^ i119) | (i118 & i119);
                                    int i121 = ~iElapsedRealtime;
                                    int i122 = ~((i121 & iIndexOf) | (i121 ^ iIndexOf));
                                    int i123 = (i117 - (~(-(-(((i122 & i120) | (i120 ^ i122)) * 594))))) - 1;
                                    int i124 = ~(((-44) ^ i115) | ((-44) & i115));
                                    int i125 = ~(((-44) ^ iIndexOf) | ((-44) & iIndexOf));
                                    int i126 = (i124 & i125) | (i124 ^ i125);
                                    int i127 = ~((iIndexOf & i115) | (i115 ^ iIndexOf));
                                    int i128 = -(-(((i127 & i126) | (i126 ^ i127)) * 594));
                                    short s10 = (short) (((i123 | i128) << 1) - (i128 ^ i123));
                                    int iAxisFromString = MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING);
                                    int i129 = iAxisFromString * (-464);
                                    int i130 = (i129 & 2012654317) + (i129 | 2012654317);
                                    int i131 = ~iAxisFromString;
                                    int i132 = ~((i2 ^ 1153637427) | (i2 & 1153637427));
                                    int i133 = (i130 - (~(((i132 & i131) | (i131 ^ i132)) * (-465)))) - 1;
                                    int i134 = ((~((i131 & i2) | (i131 ^ i2))) | 1153637427) * 930;
                                    int i135 = (i133 & i134) + (i134 | i133);
                                    int i136 = i2 | 1153637427;
                                    int i137 = ~iAxisFromString;
                                    int i138 = -(-(((i137 & i136) | (i136 ^ i137)) * 465));
                                    Object[] objArr15 = new Object[1];
                                    l(i110, s10, (i135 ^ i138) + ((i138 & i135) << 1), (byte) ((-2) - ((-TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0)) ^ (-1))), KeyEvent.normalizeMetaState(0) - 100, objArr15);
                                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                                    int i139 = -KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING);
                                    int iNextInt3 = new Random().nextInt(575466888);
                                    int i140 = i139 * 905;
                                    int i141 = (i140 & 2012141152) + (i140 | 2012141152);
                                    int i142 = ~i139;
                                    int i143 = ~((i142 ^ iNextInt3) | (i142 & iNextInt3));
                                    int i144 = ~iNextInt3;
                                    int i145 = (i143 | (~((i144 ^ (-867880608)) | (i144 & (-867880608))))) * (-1808);
                                    int i146 = (i141 & i145) + (i145 | i141);
                                    int i147 = (867880607 & i142) | (i142 ^ 867880607);
                                    int i148 = ~((i147 & iNextInt3) | (i147 ^ iNextInt3));
                                    int i149 = ~((i144 ^ i139) | (i144 & i139) | (-867880608));
                                    int i150 = -(-(((i148 & i149) | (i148 ^ i149)) * 904));
                                    int i151 = (i146 & i150) + (i150 | i146);
                                    int i152 = ~((i142 & (-867880608)) | (i142 ^ (-867880608)));
                                    int i153 = ~((867880607 & iNextInt3) | (867880607 ^ iNextInt3));
                                    int i154 = (i152 & i153) | (i152 ^ i153);
                                    int i155 = ~iNextInt3;
                                    int i156 = ~((i139 & i155) | (i155 ^ i139));
                                    int i157 = -(-(((i156 & i154) | (i154 ^ i156)) * 904));
                                    int i158 = (i151 ^ i157) + ((i157 & i151) << 1);
                                    int i159 = -(-Drawable.resolveOpacity(0, 0));
                                    int i160 = -(SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1));
                                    int i161 = (i160 & 1153637433) + (i160 | 1153637433);
                                    byte packedPositionGroup = (byte) ExpandableListView.getPackedPositionGroup(0L);
                                    int touchSlop = ViewConfiguration.getTouchSlop() >> 8;
                                    int i162 = (touchSlop * (-183)) - 18500;
                                    int i163 = ~touchSlop;
                                    int i164 = ~(i163 | (-100));
                                    int i165 = ~i2;
                                    int i166 = ~((i165 ^ (-100)) | (i165 & (-100)));
                                    int i167 = ((i164 ^ i166) | (i166 & i164)) * 184;
                                    int i168 = (i162 & i167) + (i167 | i162);
                                    int i169 = ~((99 ^ touchSlop) | (99 & touchSlop));
                                    int i170 = -(-(((i2 & i169) | (i2 ^ i169)) * (-184)));
                                    int i171 = (i168 & i170) + (i170 | i168);
                                    int i172 = (~((i163 ^ i65) | (i163 & i65))) * 184;
                                    int i173 = ((i171 | i172) << 1) - (i172 ^ i171);
                                    Object[] objArr16 = new Object[1];
                                    l(i158, (short) ((i159 & (-68)) + (i159 | (-68))), i161, packedPositionGroup, i173, objArr16);
                                    Object objInvoke2 = cls3.getMethod((String) objArr16[0], String.class, Integer.TYPE).invoke(objInvoke, objArr14);
                                    int offsetBefore2 = TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) - 867880594;
                                    byte modifierMetaStateMask = (byte) KeyEvent.getModifierMetaStateMask();
                                    int i174 = modifierMetaStateMask * (-813);
                                    int i175 = ((i174 | 7752) << 1) - (i174 ^ 7752);
                                    int i176 = -20;
                                    int i177 = ~((-20) | modifierMetaStateMask);
                                    int i178 = ~((modifierMetaStateMask ^ i2) | (modifierMetaStateMask & i2));
                                    int i179 = -(-(((i177 & i178) | (i177 ^ i178)) * (-814)));
                                    int i180 = ((i175 | i179) << 1) - (i175 ^ i179);
                                    int i181 = ~(((-20) ^ i65) | ((-20) & i65));
                                    int i182 = ~modifierMetaStateMask;
                                    int i183 = ~(i182 | 19);
                                    int i184 = i180 + (((i181 & i183) | (i181 ^ i183) | i178) * 407);
                                    int i185 = ~((i182 ^ 19) | (i182 & 19));
                                    int i186 = ~modifierMetaStateMask;
                                    int i187 = ~((i186 & i2) | (i186 ^ i2));
                                    int i188 = -(-(((i187 & i185) | (i185 ^ i187) | (~((i2 ^ 19) | (i2 & 19)))) * 407));
                                    short s11 = (short) ((i184 & i188) + (i188 | i184));
                                    int i189 = 1153637426 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                                    byte fadingEdgeLength = (byte) (ViewConfiguration.getFadingEdgeLength() >> 16);
                                    int i190 = -KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING);
                                    Object[] objArr17 = new Object[1];
                                    l(offsetBefore2, s11, i189, fadingEdgeLength, ((i190 | (-100)) << 1) - (i190 ^ (-100)), objArr17);
                                    Class<?> cls4 = Class.forName((String) objArr17[0]);
                                    int iIndexOf2 = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0);
                                    int iMyTid2 = Process.myTid();
                                    int i191 = iIndexOf2 * (-109);
                                    int i192 = (i191 & (-1845461981)) + (i191 | (-1845461981));
                                    int i193 = ~iIndexOf2;
                                    int i194 = -(-(((~(iMyTid2 | (-867880563))) | i193) * (-220)));
                                    int i195 = (i192 ^ i194) + ((i192 & i194) << 1);
                                    int i196 = ~((iIndexOf2 ^ (-867880563)) | (iIndexOf2 & (-867880563)));
                                    int i197 = ~((iMyTid2 & (-867880563)) | (iMyTid2 ^ (-867880563)));
                                    int i198 = -(-(((i197 & i196) | (i196 ^ i197)) * 220));
                                    int i199 = (i195 ^ i198) + ((i198 & i195) << 1) + (((~((i193 ^ (-867880563)) | (i193 & (-867880563)))) | (~((iIndexOf2 & 867880562) | (867880562 ^ iIndexOf2)))) * 110);
                                    short s12 = (short) (20 - (~(-(-TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0)))));
                                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                                    int iUptimeMillis = (int) SystemClock.uptimeMillis();
                                    int i200 = iMakeMeasureSpec * (-574);
                                    int i201 = ((i200 | (-762929272)) << 1) - (i200 ^ (-762929272));
                                    int i202 = ~iMakeMeasureSpec;
                                    int i203 = ~iUptimeMillis;
                                    int i204 = ((~((i202 & i203) | (i202 ^ i203))) | (~(((-1153637445) ^ iUptimeMillis) | ((-1153637445) & iUptimeMillis)))) * 1150;
                                    int i205 = ((i201 | i204) << 1) - (i204 ^ i201);
                                    int i206 = ~(((-1153637445) & iUptimeMillis) | ((-1153637445) ^ iUptimeMillis));
                                    int i207 = ~((i203 ^ 1153637444) | (i203 & 1153637444));
                                    int i208 = -(-(((i206 & i207) | (i206 ^ i207)) * (-575)));
                                    int i209 = ((i205 | i208) << 1) - (i208 ^ i205);
                                    int i210 = ~((~iMakeMeasureSpec) | iUptimeMillis);
                                    int i211 = ~iUptimeMillis;
                                    Object[] objArr18 = new Object[1];
                                    l(i199, s12, i209 + (((~((iMakeMeasureSpec & i211) | (i211 ^ iMakeMeasureSpec))) | i210) * 575), (byte) (ViewConfiguration.getJumpTapTimeout() >> 16), (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) - 100, objArr18);
                                    Object[] objArr19 = (Object[]) cls4.getField((String) objArr18[0]).get(objInvoke2);
                                    int length = objArr19.length;
                                    int i212 = 0;
                                    while (i212 < length) {
                                        Object obj = objArr19[i212];
                                        int edgeSlop = ViewConfiguration.getEdgeSlop() >> 16;
                                        int i213 = edgeSlop * 273;
                                        int i214 = (i213 & (-1027571146)) + (i213 | (-1027571146));
                                        int i215 = ~edgeSlop;
                                        int i216 = ~((867880553 & i215) | (i215 ^ 867880553) | i165);
                                        int i217 = i176;
                                        int i218 = ~((edgeSlop ^ (-867880554)) | (edgeSlop & (-867880554)) | i2);
                                        int i219 = -(-(((i216 ^ i218) | (i218 & i216)) * (-272)));
                                        int i220 = (i214 ^ i219) + ((i219 & i214) << 1);
                                        int i221 = ~((i215 ^ (-867880554)) | (i215 & (-867880554)));
                                        int i222 = ~edgeSlop;
                                        int i223 = i220 + ((i221 | (~((i222 & i2) | (i222 ^ i2)))) * (-272));
                                        int i224 = ~((edgeSlop ^ i2) | (edgeSlop & i2));
                                        int i225 = -(-(((i224 & (-867880554)) | (i224 ^ (-867880554))) * 272));
                                        int i226 = (i223 & i225) + (i225 | i223);
                                        int i227 = -KeyEvent.normalizeMetaState(0);
                                        int i228 = -ExpandableListView.getPackedPositionType(0L);
                                        int i229 = (i228 ^ 1153637417) + ((i228 & 1153637417) << 1);
                                        byte b3 = (byte) ((-2) - (~(Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))));
                                        int iNormalizeMetaState = KeyEvent.normalizeMetaState(0);
                                        int i230 = ((iNormalizeMetaState | (-100)) << 1) - (iNormalizeMetaState ^ (-100));
                                        Object[] objArr20 = new Object[1];
                                        l(i226, (short) ((i227 & (-35)) + (i227 | (-35))), i229, b3, i230, objArr20);
                                        try {
                                            Object[] objArr21 = {(String) objArr20[0]};
                                            Object[] objArr22 = new Object[1];
                                            m("洐ځ\uef95扭퓗㳠\ue8b9聘\uf83b䞒龷䮍\uf1ee蔉魭\ue4ef┖\uea8c뒞灕돤衍첌쎾㌊枑䧱\uf539섆亦꾀㤩㑗\uddde膶窇㜟\u0dfd", (KeyEvent.getMaxKeyCode() >> 16) + 37, objArr22);
                                            Class<?> cls5 = Class.forName((String) objArr22[0]);
                                            Object[] objArr23 = new Object[1];
                                            m("尼죳㘛㭧\ud7c9䯈ᴫ怍궥\uf464\udf77迎", ExpandableListView.getPackedPositionChild(0L) + 12, objArr23);
                                            Object objInvoke3 = cls5.getMethod((String) objArr23[0], String.class).invoke(null, objArr21);
                                            try {
                                                int i231 = -TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0');
                                                int i232 = (i231 & (-867880550)) + (i231 | (-867880550));
                                                int i233 = -(ViewConfiguration.getScrollBarFadeDuration() >> 16);
                                                int iIndexOf3 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                                                int iMyTid3 = Process.myTid();
                                                int i234 = iIndexOf3 * (-1975);
                                                int i235 = ((i234 | (-1513886422)) << 1) - (i234 ^ (-1513886422));
                                                int i236 = ~iIndexOf3;
                                                int i237 = ~((i236 ^ 1153637426) | (i236 & 1153637426));
                                                int i238 = -(-(((iMyTid3 ^ i237) | (i237 & iMyTid3)) * 988));
                                                int i239 = (i235 & i238) + (i235 | i238);
                                                int i240 = ~(((-1153637427) ^ iIndexOf3) | ((-1153637427) & iIndexOf3));
                                                Object[] objArr24 = objArr19;
                                                int i241 = ~iMyTid3;
                                                int i242 = ~(i241 | iIndexOf3);
                                                int i243 = i239 + (((i240 ^ i242) | (i242 & i240)) * (-1976));
                                                int i244 = ~((~iIndexOf3) | 1153637426);
                                                int i245 = ~((-1153637427) | iMyTid3);
                                                int i246 = -(-(((i244 & i245) | (i244 ^ i245) | (~((i241 ^ 1153637426) | (i241 & 1153637426)))) * 988));
                                                float f3 = f2;
                                                Object[] objArr25 = new Object[1];
                                                l(i232, (short) ((i233 & 16) + (i233 | 16)), (i243 & i246) + (i243 | i246), (byte) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), (PointF.length(f3, f3) > f3 ? 1 : (PointF.length(f3, f3) == f3 ? 0 : -1)) - 100, objArr25);
                                                Class<?> cls6 = Class.forName((String) objArr25[0]);
                                                Object[] objArr26 = new Object[1];
                                                m("ޛ둚ଢ଼\udd31섆亦ἂྀ됶뇸㜟\u0dfd", 11 - (~((byte) KeyEvent.getModifierMetaStateMask())), objArr26);
                                                try {
                                                    Object[] objArr27 = {new ByteArrayInputStream((byte[]) cls6.getMethod((String) objArr26[0], null).invoke(obj, null))};
                                                    int i247 = -View.resolveSizeAndState(0, 0, 0);
                                                    int i248 = (i247 & 37) + (i247 | 37);
                                                    Object[] objArr28 = new Object[1];
                                                    m("洐ځ\uef95扭퓗㳠\ue8b9聘\uf83b䞒龷䮍\uf1ee蔉魭\ue4ef┖\uea8c뒞灕돤衍첌쎾㌊枑䧱\uf539섆亦꾀㤩㑗\uddde膶窇㜟\u0dfd", i248, objArr28);
                                                    Class<?> cls7 = Class.forName((String) objArr28[0]);
                                                    int i249 = -(ViewConfiguration.getDoubleTapTimeout() >> 16);
                                                    int i250 = i249 * 85;
                                                    int i251 = ((i250 | 1615) << 1) - (i250 ^ 1615);
                                                    int i252 = ~i249;
                                                    int i253 = ~(i252 | (-20));
                                                    int i254 = ~((i252 ^ i165) | (i252 & i165));
                                                    int i255 = (i253 ^ i254) | (i254 & i253);
                                                    int i256 = ~((i217 ^ i65) | (i217 & i65));
                                                    int i257 = (i255 ^ i256) | (i255 & i256);
                                                    int i258 = i249 | 19;
                                                    int i259 = length;
                                                    int i260 = ~((i258 ^ i2) | (i258 & i2));
                                                    int i261 = i251 + (((i257 ^ i260) | (i260 & i257)) * (-84));
                                                    int i262 = ~((i217 ^ i2) | (i217 & i2));
                                                    int i263 = (i262 & i249) | (i249 ^ i262);
                                                    int i264 = ~((i165 ^ 19) | (i165 & 19));
                                                    int i265 = (i263 | i264) * (-84);
                                                    int i266 = (i261 & i265) + (i265 | i261);
                                                    int i267 = ~i258;
                                                    int i268 = -(-(((i267 & i264) | (i264 ^ i267)) * 84));
                                                    int i269 = (i266 ^ i268) + ((i268 & i266) << 1);
                                                    Object[] objArr29 = new Object[1];
                                                    m("尼죳⊻ᗏ됶뇸섆亦ᐼ幒┖\uea8c\ue693켯\u0b7eᤀᓙ芼\udf77迎", i269, objArr29);
                                                    Object objInvoke4 = cls7.getMethod((String) objArr29[0], InputStream.class).invoke(objInvoke3, objArr27);
                                                    int i270 = 0;
                                                    while (i270 < 2) {
                                                        Object obj2 = objArr3[i270];
                                                        try {
                                                            int maxKeyCode = KeyEvent.getMaxKeyCode() >> 16;
                                                            int i271 = (maxKeyCode & 34) + (maxKeyCode | 34);
                                                            Object[] objArr30 = new Object[1];
                                                            m("洐ځ\uef95扭퓗㳠\ue8b9聘\uf83b䞒龷䮍\uf1ee蔉魭\ue4ef┖\uea8c\uea6a\uf765홗ꙡ紟ꔫ돤衍첌쎾㌊枑䧱\uf539섆亦", i271, objArr30);
                                                            Class<?> cls8 = Class.forName((String) objArr30[0]);
                                                            int size = View.MeasureSpec.getSize(0) - 867880521;
                                                            char mirror = AndroidCharacter.getMirror('0');
                                                            int i272 = mirror * 63571;
                                                            int i273 = (i272 & (-133824)) + (i272 | (-133824));
                                                            int i274 = ((mirror ^ 135) | (mirror & 135)) * 983;
                                                            int i275 = (i273 & i274) + (i274 | i273);
                                                            int i276 = ~mirror;
                                                            int i277 = ~((135 & i165) | (135 ^ i165));
                                                            int i278 = (i275 - (~(-(-(((i277 & i276) | (i276 ^ i277)) * (-983)))))) - 1;
                                                            int i279 = ~mirror;
                                                            int i280 = ~((i279 & i165) | (i279 ^ i165));
                                                            int i281 = ~((i276 & (-136)) | (i276 ^ (-136)));
                                                            short s13 = (short) ((i278 - (~(((i280 & i281) | (i280 ^ i281)) * 983))) - 1);
                                                            byte modifierMetaStateMask2 = (byte) KeyEvent.getModifierMetaStateMask();
                                                            Object[] objArr31 = new Object[1];
                                                            l(size, s13, ((modifierMetaStateMask2 | 1153637433) << 1) - (modifierMetaStateMask2 ^ 1153637433), (byte) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), (ViewConfiguration.getPressedStateDuration() >> 16) - 100, objArr31);
                                                            if (obj2.equals(cls8.getMethod((String) objArr31[0], null).invoke(objInvoke4, null))) {
                                                                Object[] objArr32 = {new int[]{i2}, new int[]{i2 ^ 1}, null, new int[1]};
                                                                int priority = Thread.currentThread().getPriority();
                                                                int i282 = (-1051949852) + (((~((-991745709) | priority)) | 805308072) * 1504) + ((~(priority | (-186437637))) * (-1504)) + 1777100496;
                                                                int i283 = ((i282 * (-523)) - (~(-(-(i3 * 263))))) - 1;
                                                                int i284 = ~((~i282) | i3);
                                                                int i285 = ~i3;
                                                                int i286 = ~(i285 | i282);
                                                                int i287 = (i284 & i286) | (i284 ^ i286);
                                                                int i288 = ~((i285 ^ i2) | (i285 & i2));
                                                                int i289 = ((i287 & i288) | (i287 ^ i288)) * 262;
                                                                int i290 = (i283 & i289) + (i283 | i289);
                                                                int i291 = -(-((~((i285 ^ i282) | (i285 & i282))) * (-786)));
                                                                int i292 = ((i290 | i291) << 1) - (i291 ^ i290);
                                                                int i293 = ~(i285 | i165);
                                                                int i294 = ~((~i282) | i3);
                                                                int i295 = (i293 & i294) | (i293 ^ i294);
                                                                int i296 = ~i3;
                                                                int i297 = ~((i282 & i296) | (i296 ^ i282));
                                                                int i298 = ((i295 & i297) | (i295 ^ i297)) * 262;
                                                                int i299 = (i292 & i298) + (i298 | i292);
                                                                int i300 = i299 << 13;
                                                                int i301 = (i300 & (~i299)) | ((~i300) & i299);
                                                                int i302 = i301 ^ (i301 >>> 17);
                                                                int i303 = i302 << 5;
                                                                ((int[]) objArr32[3])[0] = ((~i302) & i303) | ((~i303) & i302);
                                                                return objArr32;
                                                            }
                                                            int i304 = i270 + 28;
                                                            i270 = (i304 | (-27)) + (i304 & (-27));
                                                        } catch (Throwable th2) {
                                                            Throwable cause = th2.getCause();
                                                            if (cause != null) {
                                                                throw cause;
                                                            }
                                                            throw th2;
                                                        }
                                                    }
                                                    i212 = (i212 & 1) + (i212 | 1);
                                                    f2 = 0.0f;
                                                    i176 = i217;
                                                    objArr19 = objArr24;
                                                    length = i259;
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
            c2 = 3;
        }
        Object[] objArr33 = new Object[4];
        objArr33[0] = new int[]{i2};
        objArr33[1] = new int[]{i2};
        objArr33[c2] = new int[1];
        objArr33[2] = null;
        int iUptimeMillis2 = (int) SystemClock.uptimeMillis();
        int i305 = ~iUptimeMillis2;
        int i306 = (((~((-301298763) | i305)) | (~(iUptimeMillis2 | 426414682))) * 959) + 454797395 + (((~(iUptimeMillis2 | (-301298763))) | (~(i305 | 426414682))) * 959);
        int i307 = (i306 << 1) - i306;
        int iNextInt4 = new Random().nextInt(1732247787);
        int i308 = ((i307 * 221) - (~(-(-(i3 * (-219)))))) - 1;
        int i309 = ~((~i307) | (~i3));
        int i310 = ~iNextInt4;
        int i311 = i310 | i307;
        int i312 = ~((i311 & i3) | (i311 ^ i3));
        int i313 = i308 + (((i309 & i312) | (i309 ^ i312)) * 220) + (((~((i310 ^ i3) | (i310 & i3))) | i307) * (-440));
        int i314 = (i307 & i3) | (i307 ^ i3);
        int i315 = -(-(((i314 & iNextInt4) | (i314 ^ iNextInt4)) * 220));
        int i316 = (i313 & i315) + (i315 | i313);
        int i317 = (i316 << 13) ^ i316;
        int i318 = i317 >>> 17;
        int i319 = ((~i317) & i318) | ((~i318) & i317);
        int i320 = i319 << 5;
        ((int[]) objArr33[c2])[0] = (i319 | i320) & (~(i319 & i320));
        return objArr33;
    }

    static TagDescriptor extendedHeaderList(SeosTag seosTag, byte[] bArr) {
        byte[] byteArray = new FluentOutputStream().write(seosTag.toBytes()).writeLength(bArr.length).write(bArr).toByteArray();
        TagDescriptor tagDescriptor = new TagDescriptor(seosTag, new FluentOutputStream().write(EXTENDED_HEADER_LIST_OBJECT).writeLength(byteArray.length).write(byteArray).toByteArray());
        int i2 = f + 51;
        k = i2 % 128;
        if (i2 % 2 != 0) {
            return tagDescriptor;
        }
        throw null;
    }

    static void init$0() {
        $$a = new byte[]{24, -43, -50, 102};
        $$b = l.e.DEFAULT_DRAG_ANIMATION_DURATION;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x026a  */
    /* JADX WARN: Code duplicated, block: B:65:0x0285  */
    private static void l(int i2, short s, int i3, byte b2, int i4, Object[] objArr) throws Throwable {
        int i5;
        int i10;
        long j2;
        int i11;
        int i12;
        com.e.b.l lVar = new com.e.b.l();
        StringBuilder sb = new StringBuilder();
        try {
            int i13 = 1;
            Object[] objArr2 = {Integer.valueOf(i4), Integer.valueOf(c)};
            int i14 = 0;
            Object objE = e.e(1036609180);
            Class cls = Integer.TYPE;
            if (objE == null) {
                byte b3 = (byte) 0;
                byte b4 = b3;
                objE = e.a(1141 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING), View.resolveSize(0, 0) + 19, (char) (1 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))), -1683136635, false, $$c(b3, b4, (byte) (b4 | 14)), new Class[]{cls, cls});
            }
            int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
            if (iIntValue == -1) {
                $10 = ($11 + 77) % 128;
                i5 = 1;
            } else {
                i5 = 0;
            }
            if (i5 != 0) {
                int i15 = $10;
                int i16 = i15 + 39;
                $11 = i16 % 128;
                if (i16 % 2 == 0) {
                    throw null;
                }
                byte[] bArr = b;
                if (bArr != null) {
                    $11 = (i15 + 53) % 128;
                    int length = bArr.length;
                    byte[] bArr2 = new byte[length];
                    int i17 = 0;
                    j2 = -4629929882874451924L;
                    while (i17 < length) {
                        Object[] objArr3 = {Integer.valueOf(bArr[i17])};
                        Object objE2 = e.e(-1408393621);
                        if (objE2 == null) {
                            byte b5 = (byte) i14;
                            byte b10 = b5;
                            objE2 = e.a(TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 1348, ExpandableListView.getPackedPositionChild(0L) + 20, (char) ((ViewConfiguration.getJumpTapTimeout() >> 16) + 40574), 174696306, false, $$c(b5, b10, (byte) (b10 | 13)), new Class[]{cls});
                        }
                        bArr2[i17] = ((Byte) ((Method) objE2).invoke(null, objArr3)).byteValue();
                        i17++;
                        i13 = i13;
                        i14 = i14;
                    }
                    bArr = bArr2;
                } else {
                    j2 = -4629929882874451924L;
                }
                i10 = i13;
                int i18 = i14;
                if (bArr != null) {
                    byte[] bArr3 = b;
                    Object[] objArr4 = new Object[2];
                    objArr4[i10] = Integer.valueOf(d);
                    objArr4[i18] = Integer.valueOf(i2);
                    Object objE3 = e.e(1036609180);
                    if (objE3 == null) {
                        byte b11 = (byte) i18;
                        byte b12 = b11;
                        objE3 = e.a(TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', i18) + 1143, 19 - Color.blue(i18), (char) (AndroidCharacter.getMirror('0') - '0'), -1683136635, false, $$c(b11, b12, (byte) (b12 | 14)), new Class[]{cls, cls});
                    }
                    iIntValue = (byte) (((byte) (((long) bArr3[((Integer) ((Method) objE3).invoke(null, objArr4)).intValue()]) ^ j2)) + ((int) (((long) c) ^ j2)));
                } else {
                    iIntValue = (short) (((short) (((long) e[i2 + ((int) (((long) d) ^ j2))]) ^ j2)) + ((int) (((long) c) ^ j2)));
                }
            } else {
                i10 = 1;
                j2 = -4629929882874451924L;
            }
            if (iIntValue > 0) {
                lVar.c = ((i2 + iIntValue) - 2) + ((int) (((long) d) ^ j2)) + i5;
                int i19 = a;
                Object[] objArr5 = new Object[4];
                objArr5[3] = sb;
                objArr5[2] = Integer.valueOf(i19);
                objArr5[i10] = Integer.valueOf(i3);
                objArr5[0] = lVar;
                Object objE4 = e.e(-1850415226);
                if (objE4 == null) {
                    byte b13 = (byte) 0;
                    byte b14 = b13;
                    objE4 = e.a(TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 2159, 20 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0), (char) (9700 - Color.blue(0)), 936435359, false, $$c(b13, b14, (byte) (b14 | 16)), new Class[]{Object.class, cls, cls, Object.class});
                }
                ((StringBuilder) ((Method) objE4).invoke(null, objArr5)).append(lVar.b);
                lVar.a = lVar.b;
                byte[] bArr4 = b;
                if (bArr4 != null) {
                    int length2 = bArr4.length;
                    byte[] bArr5 = new byte[length2];
                    for (int i20 = 0; i20 < length2; i20++) {
                        $11 = ($10 + 73) % 128;
                        bArr5[i20] = (byte) (((long) bArr4[i20]) ^ j2);
                    }
                    bArr4 = bArr5;
                }
                if (bArr4 != null) {
                    int i21 = ($10 + 97) % 128;
                    $11 = i21;
                    $10 = (i21 + 11) % 128;
                    i11 = i10;
                    i12 = i11;
                } else {
                    i11 = i10;
                    i12 = 0;
                }
                while (true) {
                    lVar.e = i11;
                    if (lVar.e >= iIntValue) {
                        break;
                    }
                    int i22 = $11 + 15;
                    $10 = i22 % 128;
                    if (i22 % 2 != 0) {
                        int i23 = 88 / 0;
                        if (i12 != 0) {
                            byte[] bArr6 = b;
                            int i24 = lVar.c;
                            lVar.c = i24 - 1;
                            lVar.b = (char) (lVar.a + (((byte) (((byte) (((long) bArr6[i24]) ^ j2)) + s)) ^ b2));
                        } else {
                            short[] sArr = e;
                            int i25 = lVar.c;
                            lVar.c = i25 - 1;
                            lVar.b = (char) (lVar.a + (((short) (((short) (((long) sArr[i25]) ^ j2)) + s)) ^ b2));
                        }
                    } else if (i12 != 0) {
                        byte[] bArr7 = b;
                        int i26 = lVar.c;
                        lVar.c = i26 - 1;
                        lVar.b = (char) (lVar.a + (((byte) (((byte) (((long) bArr7[i26]) ^ j2)) + s)) ^ b2));
                    } else {
                        short[] sArr2 = e;
                        int i27 = lVar.c;
                        lVar.c = i27 - 1;
                        lVar.b = (char) (lVar.a + (((short) (((short) (((long) sArr2[i27]) ^ j2)) + s)) ^ b2));
                    }
                    sb.append(lVar.b);
                    lVar.a = lVar.b;
                    i11 = lVar.e + 1;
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

    private static void m(String str, int i2, Object[] objArr) throws Throwable {
        char[] charArray;
        int i3;
        int i4 = $10;
        $11 = (i4 + 13) % 128;
        if (str != null) {
            $11 = (i4 + 33) % 128;
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        k kVar = new k();
        char[] cArr2 = new char[cArr.length];
        int i5 = 0;
        kVar.c = 0;
        int i10 = 2;
        char[] cArr3 = new char[2];
        while (true) {
            int i11 = kVar.c;
            if (i11 >= cArr.length) {
                String str2 = new String(cArr2, 0, i2);
                $10 = ($11 + 117) % 128;
                objArr[0] = str2;
                return;
            }
            int i12 = $10 + 45;
            int i13 = i12 % 128;
            $11 = i13;
            char c2 = 1;
            if (i12 % i10 == 0) {
                cArr3[i5] = cArr[i11];
                cArr3[i5] = cArr[i11 + 1];
                i3 = 1;
            } else {
                cArr3[i5] = cArr[i11];
                cArr3[1] = cArr[i11 + 1];
                i3 = i5;
            }
            $10 = (i13 + 41) % 128;
            int i14 = 58224;
            while (i3 < 16) {
                char c3 = cArr3[c2];
                char c4 = cArr3[i5];
                char c5 = c2;
                int i15 = (c4 + i14) ^ ((c4 << 4) + ((char) (((long) g) ^ (-6802317001536085062L))));
                int i16 = c4 >>> 5;
                try {
                    Object[] objArr2 = new Object[4];
                    objArr2[3] = Integer.valueOf(h);
                    objArr2[i10] = Integer.valueOf(i16);
                    objArr2[c5] = Integer.valueOf(i15);
                    objArr2[i5] = Integer.valueOf(c3);
                    Object objE = e.e(477003056);
                    Class cls = Integer.TYPE;
                    if (objE == null) {
                        byte b2 = (byte) i5;
                        byte b3 = b2;
                        objE = e.a(KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 2001, 20 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), (char) (MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 36922), -1173732311, false, $$c(b2, b3, b3), new Class[]{cls, cls, cls, cls});
                    }
                    char cCharValue = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    cArr3[c5] = cCharValue;
                    char c10 = cArr3[i5];
                    int i17 = (cCharValue + i14) ^ ((cCharValue << 4) + ((char) (((long) i) ^ (-6802317001536085062L))));
                    int i18 = cCharValue >>> 5;
                    Object[] objArr3 = new Object[4];
                    objArr3[3] = Integer.valueOf(j);
                    objArr3[i10] = Integer.valueOf(i18);
                    objArr3[c5] = Integer.valueOf(i17);
                    objArr3[i5] = Integer.valueOf(c10);
                    Object objE2 = e.e(477003056);
                    if (objE2 == null) {
                        int i19 = i5;
                        byte b4 = (byte) 0;
                        byte b5 = b4;
                        objE2 = e.a(View.resolveSize(i19, i19) + 2001, (ViewConfiguration.getPressedStateDuration() >> 16) + 19, (char) ((ViewConfiguration.getLongPressTimeout() >> 16) + 36921), -1173732311, false, $$c(b4, b5, b5), new Class[]{cls, cls, cls, cls});
                    }
                    cArr3[0] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                    i14 -= 40503;
                    i3++;
                    c2 = c5;
                    i10 = i10;
                    i5 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            int i20 = i10;
            char c11 = c2;
            int i21 = kVar.c;
            cArr2[i21] = cArr3[0];
            cArr2[i21 + 1] = cArr3[c11];
            Object[] objArr4 = new Object[i20];
            objArr4[c11] = kVar;
            objArr4[0] = kVar;
            Object objE3 = e.e(-295223994);
            if (objE3 == null) {
                objE3 = e.a((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 873, (ViewConfiguration.getFadingEdgeLength() >> 16) + 16, (char) (((Process.getThreadPriority(0) + 20) >> 6) + 52121), 1208157279, false, "t", new Class[]{Object.class, Object.class});
            }
            ((Method) objE3).invoke(null, objArr4);
            i10 = i20;
            i5 = 0;
        }
    }

    static TagDescriptor taglistObject(SeosTag seosTag) {
        TagDescriptor tagDescriptor = new TagDescriptor(seosTag, new FluentOutputStream().write(TAGLIST_OBJECT).writeLength(seosTag.toBytes().length).write(seosTag.toBytes()).toByteArray());
        f = (k + 105) % 128;
        return tagDescriptor;
    }

    final byte[] asBytes() {
        k = (f + 35) % 128;
        byte[] bArrCopy = ArrayUtils.copy(this.getCommandData);
        f = (k + 17) % 128;
        return bArrCopy;
    }

    final SeosTag tag() {
        int i2 = f + 27;
        int i3 = i2 % 128;
        k = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        SeosTag seosTag = this.tag;
        f = (i3 + 51) % 128;
        return seosTag;
    }
}
