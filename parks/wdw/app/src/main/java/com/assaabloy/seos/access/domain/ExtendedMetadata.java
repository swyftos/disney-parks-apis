package com.assaabloy.seos.access.domain;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.internal.util.HexUtils;
import com.assaabloy.seos.access.internal.util.StreamUtils;
import com.assaabloy.seos.access.util.SeosException;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.k;
import com.e.b.l;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1InputStream;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1OutputStream;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DEROctetString;
import org.bouncycastle.asn1.DERTaggedObject;
import org.bouncycastle.asn1.DERVisibleString;
import org.bouncycastle.asn1.DLSequence;
import org.bouncycastle.util.Strings;

/* JADX INFO: loaded from: classes13.dex */
public class ExtendedMetadata {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10 = 0;
    private static int $11 = 0;
    private static final int LOCK_SERVICE_CODE_MAX_VALUE = 16777215;
    private static final int LOCK_SERVICE_CODE_TAG = 1;
    private static final int REFERENCE_ID_TAG = 0;
    private static int a;
    private static short[] b;
    private static byte[] c;
    private static int d;
    private static int e;
    private static char f;
    private static char g;
    private static char h;
    private static char i;
    private static int j;
    private static int k;
    private final List<Integer> lockServiceCodes;
    private final String referenceId;

    /* JADX WARN: Code duplicated, block: B:10:0x001e  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x001e -> B:11:0x0024). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x001e
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(byte r5, int r6, int r7) {
        /*
            int r5 = r5 + 98
            byte[] r0 = com.assaabloy.seos.access.domain.ExtendedMetadata.$$a
            int r7 = r7 * 2
            int r1 = r7 + 1
            int r6 = r6 + 4
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L12
            r4 = r7
            r3 = r2
            goto L24
        L12:
            r3 = r2
        L13:
            byte r4 = (byte) r5
            r1[r3] = r4
            if (r3 != r7) goto L1e
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L1e:
            int r6 = r6 + 1
            int r3 = r3 + 1
            r4 = r0[r6]
        L24:
            int r4 = -r4
            int r5 = r5 + r4
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.domain.ExtendedMetadata.$$c(byte, int, int):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        j = 0;
        k = 1;
        a = -766028136;
        e = 1280141426;
        d = 844813247;
        c = new byte[]{113, -117, 125, 124, -113, 127, -115, 88, 90, 122, -127, -89, 80, -124, 122, -127, -57, 48, -68, -114, -123, 110, 73, -49, 127, 113, -115, SeosApduFactory.INS_AUTHENTICATE, 104, -124, -120, 63, -52, 109, -111, 111, -115, 6, -25, 9, -43, -48, 72, 15, 14, 9, -6, 2, -39, -16, 27, -1, -29, 60, 15, 14, 9, -6, 2, -39, -16, 26, -41, 45, 10, -20, 14, 47, SeosApduFactory.INS_RESPONSE, 34, -43, 44, -1, -58, 105, -43, -38, 34, -43, 44, -33, SeosApduFactory.INS_FS_OPS, 25, 40, 41, 46, -35, 37, -34, 108, -97, 103, -110, 108, 117, -119, -97, 103, -105, 105, 99, 112, -67, 110, -97, -97, 107, 116, -114, -103, 97, -111, 111, 101, 118, -69, 104, -103, -110, 99, -66, 127, 101, -99, 109, -109, -103, -118, -71, 90, 102, -39, 33, -99, -110, 106, -99, 100, -105, -82, 81, 96, 97, 102, -107, 109, -106, -35, 32, 46, -46, SeosApduFactory.INS_RESPONSE, 32, -44, 45, 37, 12, -2, 2, -45, -78, 69, -67, 93, -79, -75, -107, 101, -65, 78, 111, -115, 96, 100, -99, 99, 107, -100, -109, -68, 64, 111, -115, 113, -109, 105, -105, 96, 5, -1, 9, 8, -5, 11, -7, 44, 46, 14, -11, -45, -22, 31, -16, -11, 6, -29, 44, -47, 1, -16, 44, 44, 44, 44, 44, 44, 44, 44, 44, 44, 44};
        f = (char) 33897;
        i = (char) 28116;
        g = (char) 4284;
        h = (char) 25462;
    }

    public static Object[] b(Context context, int i2, int i3) {
        char c2;
        Class<String> cls = String.class;
        String str = ResidentOffersDataFactory.EMPTY_STRING;
        if (context == null) {
            Object[] objArr = {new int[]{i2}, new int[]{i2}, null, new int[1]};
            int i4 = (((~(i2 | 375929103)) * 420) - 2133927760) + (((~((~i2) | 375929103)) | 341838085) * 420);
            int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
            int i5 = ((-1) - (~(-(-(i4 * (-858)))))) + (iElapsedRealtime * (-859));
            int i10 = ~iElapsedRealtime;
            int i11 = ~i10;
            int i12 = ~i4;
            int i13 = ~(iElapsedRealtime | ((-1) ^ i12) | i12);
            int i14 = (i5 - (~(-(-(((i13 & i11) | (i11 ^ i13)) * 859))))) - 1;
            int i15 = ~i4;
            int i16 = ~((i15 & i10) | (i15 ^ i10));
            int i17 = ~i12;
            int i18 = ((i16 & i17) | (i16 ^ i17)) * 859;
            int i19 = (i14 ^ i18) + ((i18 & i14) << 1);
            int i20 = (i3 & i19) + (i3 | i19);
            int i21 = i20 << 13;
            int i22 = ((~i20) & i21) | ((~i21) & i20);
            int i23 = i22 >>> 17;
            int i24 = ((~i22) & i23) | ((~i23) & i22);
            int i25 = i24 << 5;
            ((int[]) objArr[3])[0] = ((~i24) & i25) | ((~i25) & i24);
            return objArr;
        }
        try {
            int i26 = 1642447179 - (~(-(CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1))));
            short sIndexOf = (short) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0);
            c2 = 3;
            int i27 = -(AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
            int i28 = ((i27 | (-2115484456)) << 1) - (i27 ^ (-2115484456));
            try {
                int i29 = (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
                int i30 = (i29 * 829) + 70465;
                int i31 = ~i29;
                int i32 = ~((i31 & (-86)) | (i31 ^ (-86)));
                int i33 = ~i2;
                int i34 = i33 | i29;
                int i35 = ~((i34 ^ 85) | (i34 & 85));
                int i36 = ((i32 ^ i35) | (i35 & i32)) * (-828);
                int i37 = (i30 & i36) + (i36 | i30);
                int i38 = (i29 ^ 85) | (i29 & 85);
                int i39 = ((i38 ^ i33) | (i38 & i33)) * (-828);
                byte b2 = (byte) (((((i37 | i39) << 1) - (i39 ^ i37)) - (~(-(-((~i38) * 828))))) - 1);
                int i40 = -(SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1));
                int i41 = (i40 ^ (-55)) + ((i40 & (-55)) << 1);
                Object[] objArr2 = new Object[1];
                l(i26, sIndexOf, i28, b2, i41, objArr2);
                Object[] objArr3 = (Object[]) Array.newInstance(Class.forName((String) objArr2[0]), 2);
                Object[] objArr4 = new Object[1];
                m("䍚ᚉ茍揢諰㨧욜螗ⶕ슀ӽ욄ᮆ絯횉\ud828⚥쳭茍揢諰㨧욜螗ⶕ슀㏼臂\u1259岷ක嶁", 31 - View.resolveSize(0, 0), objArr4);
                try {
                    Object[] objArr5 = {(String) objArr4[0]};
                    int tapTimeout = ViewConfiguration.getTapTimeout() >> 16;
                    int i42 = (tapTimeout * 934) - 1752414384;
                    int i43 = ~tapTimeout;
                    int i44 = ~((i43 ^ i33) | (i43 & i33));
                    int i45 = -(-((((-1642447181) ^ i44) | ((-1642447181) & i44)) * (-933)));
                    int i46 = (i42 ^ i45) + ((i42 & i45) << 1);
                    int i47 = ~i2;
                    int i48 = ~((-1642447181) | i47);
                    int i49 = ~((-1642447181) | tapTimeout);
                    int i50 = (i46 - (~(((i48 ^ i49) | (i49 & i48)) * 933))) - 1;
                    int i51 = (~((1642447180 & tapTimeout) | (tapTimeout ^ 1642447180))) * 933;
                    int i52 = ((i50 | i51) << 1) - (i50 ^ i51);
                    short pressedStateDuration = (short) (ViewConfiguration.getPressedStateDuration() >> 16);
                    int iResolveSizeAndState = View.resolveSizeAndState(0, 0, 0);
                    int i53 = ((iResolveSizeAndState * (-112)) - (-711057904)) + (((~((2115484456 ^ i47) | (2115484456 & i47))) | iResolveSizeAndState) * 226);
                    int i54 = ~iResolveSizeAndState;
                    int i55 = ~((i54 ^ (-2115484457)) | (i54 & (-2115484457)));
                    int i56 = ~((~iResolveSizeAndState) | i2);
                    int i57 = (i55 ^ i56) | (i56 & i55);
                    int i58 = 2115484456 | i47;
                    int i59 = ~((i58 ^ iResolveSizeAndState) | (i58 & iResolveSizeAndState));
                    int i60 = ((i57 & i59) | (i57 ^ i59)) * (-113);
                    int i61 = (i53 & i60) + (i60 | i53) + ((~((2115484456 ^ i2) | (2115484456 & i2))) * 113);
                    int touchSlop = ViewConfiguration.getTouchSlop() >> 8;
                    int i62 = (touchSlop * (-574)) - 49364;
                    int i63 = ~touchSlop;
                    int i64 = ((~(((-87) ^ i2) | ((-87) & i2))) | (~((i63 ^ i47) | (i63 & i47)))) * 1150;
                    int i65 = (((i62 | i64) << 1) - (i62 ^ i64)) + (((~(((-87) & i2) | ((-87) ^ i2))) | (~((i47 ^ 86) | (i47 & 86)))) * (-575));
                    int i66 = ~((i63 ^ i2) | (i63 & i2));
                    int i67 = ~((touchSlop & i47) | (i47 ^ touchSlop));
                    int i68 = -(-(((i67 & i66) | (i66 ^ i67)) * 575));
                    byte b3 = (byte) ((i65 & i68) + (i68 | i65));
                    int i69 = -(Process.myTid() >> 22);
                    int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
                    int i70 = i69 * 284;
                    int i71 = (i70 & 15792) + (i70 | 15792);
                    int i72 = ~i69;
                    int i73 = ~((i72 ^ (-56)) | (i72 & (-56)));
                    int i74 = ~i69;
                    int i75 = (i71 - (~(((~((i74 ^ iFreeMemory) | (i74 & iFreeMemory))) | i73) * (-283)))) - 1;
                    int i76 = -(-((~((i69 & 55) | (55 ^ i69))) * 283));
                    int i77 = (i75 & i76) + (i76 | i75);
                    int i78 = (55 & i72) | (i72 ^ 55);
                    int i79 = -(-((~((i78 & iFreeMemory) | (i78 ^ iFreeMemory))) * 283));
                    int i80 = (i77 ^ i79) + ((i79 & i77) << 1);
                    Object[] objArr6 = new Object[1];
                    l(i52, pressedStateDuration, i61, b3, i80, objArr6);
                    objArr3[0] = Class.forName((String) objArr6[0]).getDeclaredConstructor(cls).newInstance(objArr5);
                    char c3 = '0';
                    int i81 = -TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
                    Object[] objArr7 = new Object[1];
                    l((i81 & 1642447216) + (i81 | 1642447216), (short) (ViewConfiguration.getDoubleTapTimeout() >> 16), (-2115484497) - (~(-KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING))), (byte) ((-41) - (~(KeyEvent.getMaxKeyCode() >> 16))), (-63) - (~(-(SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)))), objArr7);
                    try {
                        Object[] objArr8 = {(String) objArr7[0]};
                        int i82 = -(-(PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)));
                        int i83 = (i82 ^ 1642447180) + ((i82 & 1642447180) << 1);
                        short s = (short) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 1);
                        int scrollDefaultDelay = (-2115484457) - (ViewConfiguration.getScrollDefaultDelay() >> 16);
                        int i84 = -(-(KeyEvent.getMaxKeyCode() >> 16));
                        int i85 = -(Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1));
                        int i86 = (i85 & (-55)) + (i85 | (-55));
                        Object[] objArr9 = new Object[1];
                        l(i83, s, scrollDefaultDelay, (byte) (((i84 | 86) << 1) - (i84 ^ 86)), i86, objArr9);
                        objArr3[1] = Class.forName((String) objArr9[0]).getDeclaredConstructor(cls).newInstance(objArr8);
                        try {
                            int i87 = -(ViewConfiguration.getJumpTapTimeout() >> 16);
                            int i88 = (i87 ^ 1642447247) + ((i87 & 1642447247) << 1);
                            int i89 = (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                            int i90 = ~(~i89);
                            int i91 = ~i33;
                            int i92 = (((i89 * (-445)) + 445) - (~(((i90 & i91) | (i90 ^ i91)) * 446))) - 1;
                            int i93 = ~i89;
                            int i94 = ~((~i93) | i93);
                            int i95 = ~((i89 & i2) | (i89 ^ i2));
                            int i96 = -(-(((i95 & i94) | (i94 ^ i95)) * 446));
                            short s2 = (short) ((i92 & i96) + (i96 | i92) + ((~i93) * 446));
                            int i97 = -(-(ViewConfiguration.getKeyRepeatDelay() >> 16));
                            int i98 = ((i97 | (-2115484466)) << 1) - (i97 ^ (-2115484466));
                            byte bLastIndexOf = (byte) TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
                            int iCombineMeasuredStates = View.combineMeasuredStates(0, 0);
                            int i99 = iCombineMeasuredStates * 141;
                            int i100 = (i99 ^ 9869) + ((i99 & 9869) << 1);
                            int i101 = ~iCombineMeasuredStates;
                            int i102 = ~((i101 ^ (-71)) | (i101 & (-71)));
                            int i103 = ~iCombineMeasuredStates;
                            int i104 = ~(i103 | i2);
                            int i105 = ((i102 ^ i104) | (i102 & i104)) * (-280);
                            int i106 = ((i100 | i105) << 1) - (i100 ^ i105);
                            int i107 = ~((i101 & i2) | (i101 ^ i2));
                            int i108 = ~((70 & i2) | (70 ^ i2));
                            int i109 = -(-(((i107 & i108) | (i107 ^ i108)) * 140));
                            int i110 = (i106 & i109) + (i106 | i109);
                            int i111 = i103 | 70;
                            int i112 = ~((i111 & i2) | (i111 ^ i2));
                            int i113 = (i103 ^ i47) | (i103 & i47);
                            int i114 = ~((i113 & (-71)) | (i113 ^ (-71)));
                            int i115 = (i112 & i114) | (i112 ^ i114);
                            int i116 = 70 | i33;
                            int i117 = -(-((i115 | (~((iCombineMeasuredStates & i116) | (i116 ^ iCombineMeasuredStates)))) * 140));
                            int i118 = ((i110 | i117) << 1) - (i117 ^ i110);
                            Object[] objArr10 = new Object[1];
                            l(i88, s2, i98, bLastIndexOf, i118, objArr10);
                            Class<?> cls2 = Class.forName((String) objArr10[0]);
                            int i119 = 1642447268 - (~(Process.myTid() >> 22));
                            short s3 = (short) ((-2) - ((-TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0)) ^ (-1)));
                            int i120 = (-2115484461) - (~(ViewConfiguration.getTouchSlop() >> 8));
                            byte packedPositionGroup = (byte) (77 - ExpandableListView.getPackedPositionGroup(0L));
                            int iLastIndexOf = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
                            Object[] objArr11 = new Object[1];
                            l(i119, s3, i120, packedPositionGroup, ((iLastIndexOf | (-76)) << 1) - (iLastIndexOf ^ (-76)), objArr11);
                            Object objInvoke = cls2.getMethod((String) objArr11[0], null).invoke(context, null);
                            try {
                                int i121 = 1642447246 - (~(-View.getDefaultSize(0, 0)));
                                short windowTouchSlop = (short) (ViewConfiguration.getWindowTouchSlop() >> 8);
                                int i122 = -AndroidCharacter.getMirror('0');
                                Object[] objArr12 = new Object[1];
                                l(i121, windowTouchSlop, ((i122 | (-2115484418)) << 1) - (i122 ^ (-2115484418)), (byte) ((-2) - ((-Color.red(0)) ^ (-1))), TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') - 70, objArr12);
                                Class<?> cls3 = Class.forName((String) objArr12[0]);
                                int i123 = -(-(ViewConfiguration.getWindowTouchSlop() >> 8));
                                int i124 = (i123 & 1642447285) + (i123 | 1642447285);
                                short maximumFlingVelocity = (short) (ViewConfiguration.getMaximumFlingVelocity() >> 16);
                                int i125 = -(ViewConfiguration.getScrollDefaultDelay() >> 16);
                                int i126 = (i125 * 375) - 281073308;
                                int i127 = ~i125;
                                int i128 = ~((i127 ^ (-2115484460)) | ((-2115484460) & i127));
                                int i129 = ~((i47 ^ i125) | (i47 & i125));
                                int i130 = ((i128 ^ i129) | (i128 & i129)) * (-374);
                                int i131 = (i126 ^ i130) + ((i126 & i130) << 1);
                                int i132 = -(-((~((2115484459 & i125) | (2115484459 ^ i125))) * 748));
                                int i133 = (i131 & i132) + (i131 | i132);
                                int i134 = ~((i127 ^ 2115484459) | (2115484459 & i127));
                                int i135 = ~((i125 & i33) | (i33 ^ i125));
                                int i136 = ((i135 & i134) | (i134 ^ i135)) * 374;
                                int i137 = (i133 & i136) + (i136 | i133);
                                byte bIndexOf = (byte) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 76);
                                int iIndexOf = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0');
                                int i138 = ((iIndexOf | (-79)) << 1) - (iIndexOf ^ (-79));
                                Object[] objArr13 = new Object[1];
                                l(i124, maximumFlingVelocity, i137, bIndexOf, i138, objArr13);
                                try {
                                    Object[] objArr14 = {cls3.getMethod((String) objArr13[0], null).invoke(context, null), 64};
                                    int i139 = -(SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1));
                                    int i140 = (i139 & 34) + (i139 | 34);
                                    Object[] objArr15 = new Object[1];
                                    m("뢙䕌\uef03碦ン闭瀪\ue9b0箊吿飇뙙\uf41d\uef23⠂ڌ\uf3e6汰ứ됏᧨货㬀\ude11惀悟\ue506ࡺഁ얠惀悟퓪㩻", i140, objArr15);
                                    Class<?> cls4 = Class.forName((String) objArr15[0]);
                                    int trimmedLength = TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING);
                                    int iFreeMemory2 = (int) Runtime.getRuntime().freeMemory();
                                    int i141 = (trimmedLength * 592) - 8260;
                                    int i142 = ~trimmedLength;
                                    int i143 = (~((i142 ^ 14) | (i142 & 14))) * (-1182);
                                    int i144 = ((i141 | i143) << 1) - (i141 ^ i143);
                                    int i145 = ~trimmedLength;
                                    int i146 = (i145 ^ (-15)) | (i145 & (-15));
                                    int i147 = ~iFreeMemory2;
                                    int i148 = ~((i146 ^ i147) | (i146 & i147));
                                    int i149 = ~((trimmedLength & 14) | (trimmedLength ^ 14));
                                    int i150 = i144 + (((i149 & i148) | (i148 ^ i149)) * (-591));
                                    int i151 = (iFreeMemory2 ^ i145) | (iFreeMemory2 & i145);
                                    int i152 = -(-(((i151 & (-15)) | (i151 ^ (-15))) * 591));
                                    int i153 = ((i150 | i152) << 1) - (i150 ^ i152);
                                    Object[] objArr16 = new Object[1];
                                    m("惀悟\uf649㨨᧨货㬀\ude11惀悟䒅㇀\ue144Ⴑ", i153, objArr16);
                                    Object objInvoke2 = cls4.getMethod((String) objArr16[0], cls, Integer.TYPE).invoke(objInvoke, objArr14);
                                    int i154 = -((byte) KeyEvent.getModifierMetaStateMask());
                                    int i155 = ((i154 | 1642447297) << 1) - (i154 ^ 1642447297);
                                    short s4 = (short) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) - 1);
                                    int i156 = -(-(ViewConfiguration.getMaximumDrawingCacheSize() >> 24));
                                    int i157 = ((i156 | (-2115484466)) << 1) - (i156 ^ (-2115484466));
                                    int iRgb = Color.rgb(0, 0, 0);
                                    int iActiveCount = Thread.activeCount();
                                    int i158 = (iRgb * (-919)) + 1761674767;
                                    int i159 = ~iRgb;
                                    int i160 = ((-16777144) & i159) | (i159 ^ (-16777144));
                                    int i161 = ~((i160 & iActiveCount) | (i160 ^ iActiveCount));
                                    int i162 = ~iActiveCount;
                                    int i163 = ((-16777144) ^ i162) | ((-16777144) & i162);
                                    int i164 = ~((i163 ^ iRgb) | (i163 & iRgb));
                                    int i165 = ((i161 ^ i164) | (i161 & i164)) * 920;
                                    int i166 = ((i158 | i165) << 1) - (i158 ^ i165);
                                    int i167 = -(-(((~((i159 ^ (-16777144)) | (i159 & (-16777144)))) | (~((i159 & i162) | (i159 ^ i162)))) * 920));
                                    int i168 = ((i166 | i167) << 1) - (i166 ^ i167);
                                    int i169 = ~iRgb;
                                    int i170 = i169 | (-16777144);
                                    int i171 = ~((i170 ^ i162) | (i170 & i162));
                                    int i172 = i169 | 16777143;
                                    int i173 = ~((i172 & iActiveCount) | (i172 ^ iActiveCount));
                                    int i174 = (-16777144) | iRgb;
                                    byte b4 = (byte) (i168 + (((~((iActiveCount & i174) | (i174 ^ iActiveCount))) | (i173 & i171) | (i171 ^ i173)) * 920));
                                    int i175 = -(PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                                    int i176 = (i175 & (-64)) + (i175 | (-64));
                                    Object[] objArr17 = new Object[1];
                                    l(i155, s4, i157, b4, i176, objArr17);
                                    Class<?> cls5 = Class.forName((String) objArr17[0]);
                                    int bitsPerPixel = ImageFormat.getBitsPerPixel(0) + 1642447328;
                                    short sIndexOf2 = (short) ((-1) - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0));
                                    int threadPriority = Process.getThreadPriority(0);
                                    int i177 = -(((threadPriority ^ 20) + ((threadPriority & 20) << 1)) >> 6);
                                    Object[] objArr18 = new Object[1];
                                    l(bitsPerPixel, sIndexOf2, (i177 & (-2115484448)) + (i177 | (-2115484448)), (byte) TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'), (-85) - (~(-TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0))), objArr18);
                                    Object[] objArr19 = (Object[]) cls5.getField((String) objArr18[0]).get(objInvoke2);
                                    int length = objArr19.length;
                                    int i178 = 0;
                                    while (i178 < length) {
                                        Object obj = objArr19[i178];
                                        int packedPositionType = ExpandableListView.getPackedPositionType(0L) + 1642447336;
                                        int iAxisFromString = MotionEvent.axisFromString(str);
                                        int i179 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) - 2115484475;
                                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                                        int iActiveCount2 = Thread.activeCount();
                                        int i180 = iMakeMeasureSpec * (-711);
                                        int i181 = (i180 & 29233) + (i180 | 29233);
                                        int i182 = ~(((-42) ^ iMakeMeasureSpec) | ((-42) & iMakeMeasureSpec));
                                        char c4 = c3;
                                        int i183 = ~((~iActiveCount2) | iMakeMeasureSpec);
                                        int i184 = -(-(((i182 ^ i183) | (i183 & i182)) * (-712)));
                                        int i185 = (i181 & i184) + (i184 | i181);
                                        int i186 = ~iActiveCount2;
                                        int i187 = ~((-42) | i186 | iMakeMeasureSpec);
                                        int i188 = ~((iMakeMeasureSpec ^ 41) | (iMakeMeasureSpec & 41) | iActiveCount2);
                                        int i189 = ((i187 ^ i188) | (i188 & i187)) * (-712);
                                        int i190 = (i185 ^ i189) + ((i189 & i185) << 1);
                                        int i191 = -(-(((~((i186 & iMakeMeasureSpec) | (i186 ^ iMakeMeasureSpec))) | (-42)) * 712));
                                        int i192 = -(CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1));
                                        int i193 = ((i192 | (-89)) << 1) - (i192 ^ (-89));
                                        Object[] objArr20 = new Object[1];
                                        l(packedPositionType, (short) ((iAxisFromString & 1) + (iAxisFromString | 1)), i179, (byte) (((i190 | i191) << 1) - (i190 ^ i191)), i193, objArr20);
                                        try {
                                            Object[] objArr21 = {(String) objArr20[0]};
                                            int i194 = -(ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
                                            int priority = Thread.currentThread().getPriority();
                                            int i195 = ~((~i194) | (-38));
                                            int i196 = (priority ^ i195) | (i195 & priority);
                                            Object[] objArr22 = objArr19;
                                            int i197 = ~((i194 ^ 37) | (i194 & 37));
                                            int i198 = (((i194 * (-375)) - 13875) - (~(-(-(((i196 ^ i197) | (i196 & i197)) * 376))))) - 1;
                                            int i199 = ~priority;
                                            int i200 = ~((i199 ^ i194) | (i199 & i194));
                                            int i201 = (i198 - (~(-(-(((i200 ^ i197) | (i197 & i200)) * (-376)))))) - 1;
                                            int i202 = ~i194;
                                            int i203 = i201 + (((~((i202 & priority) | (i202 ^ priority))) | 37) * 376);
                                            Object[] objArr23 = new Object[1];
                                            m("㼛㲔倧㓥䓊퓬牡\udecfຯ䠡穉鍦媖◓턅ꢣ筱뇹㷀탮㦘᪺⍆\uaad1䳕╄踆’瘙䱃ꯩꕨ蝶磨렔샗\ue66e뗃", i203, objArr23);
                                            Class<?> cls6 = Class.forName((String) objArr23[0]);
                                            int i204 = -KeyEvent.normalizeMetaState(0);
                                            int i205 = (i204 ^ 1642447340) + ((i204 & 1642447340) << 1);
                                            short sCombineMeasuredStates = (short) View.combineMeasuredStates(0, 0);
                                            char mirror = AndroidCharacter.getMirror(c4);
                                            int i206 = (mirror ^ (-2115484508)) + ((mirror & (-2115484508)) << 1);
                                            int i207 = -TextUtils.getTrimmedLength(str);
                                            Object[] objArr24 = new Object[1];
                                            l(i205, sCombineMeasuredStates, i206, (byte) (((i207 | (-100)) << 1) - (i207 ^ (-100))), (-84) - (~(-(-(ViewConfiguration.getKeyRepeatDelay() >> 16)))), objArr24);
                                            Object objInvoke3 = cls6.getMethod((String) objArr24[0], cls).invoke(null, objArr21);
                                            try {
                                                Object[] objArr25 = new Object[1];
                                                m("뢙䕌\uef03碦ン闭瀪\ue9b0箊吿飇뙙\uf41d\uef23⠂ڌ\uf3e6汰\udbc1䄯뛅졢ഁ얠陱䰘嬇埄", 26 - (~(ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))), objArr25);
                                                Class<?> cls7 = Class.forName((String) objArr25[0]);
                                                Object[] objArr26 = new Object[1];
                                                m("螘㡓ຎ䏕瘙䱃羓㧭➬ᇕ\ue66e뗃", Color.alpha(0) + 11, objArr26);
                                                try {
                                                    Object[] objArr27 = {new ByteArrayInputStream((byte[]) cls7.getMethod((String) objArr26[0], null).invoke(obj, null))};
                                                    Object[] objArr28 = new Object[1];
                                                    m("㼛㲔倧㓥䓊퓬牡\udecfຯ䠡穉鍦媖◓턅ꢣ筱뇹㷀탮㦘᪺⍆\uaad1䳕╄踆’瘙䱃ꯩꕨ蝶磨렔샗\ue66e뗃", (-16777180) - (~(-Color.rgb(0, 0, 0))), objArr28);
                                                    Class<?> cls8 = Class.forName((String) objArr28[0]);
                                                    int i208 = -(ViewConfiguration.getScrollBarFadeDuration() >> 16);
                                                    int i209 = ((i208 | 1642447350) << 1) - (i208 ^ 1642447350);
                                                    int iLastIndexOf2 = TextUtils.lastIndexOf(str, c4, 0, 0);
                                                    int i210 = (iLastIndexOf2 * 628) + 628;
                                                    int i211 = i2 & 1;
                                                    int i212 = (i2 ^ 1) | i211;
                                                    int i213 = ~iLastIndexOf2;
                                                    int i214 = ((i212 ^ i213) | (i212 & i213)) * (-627);
                                                    int i215 = (i210 ^ i214) + ((i210 & i214) << 1);
                                                    int i216 = ~(((-2) & i2) | ((-2) ^ i2));
                                                    int i217 = (i215 - (~(-(-(((i216 & iLastIndexOf2) | (iLastIndexOf2 ^ i216)) * (-627)))))) - 1;
                                                    int i218 = ~((i33 ^ 1) | (i33 & 1));
                                                    int i219 = ~(iLastIndexOf2 | i2);
                                                    short s10 = (short) (i217 + (((i218 & i219) | (i218 ^ i219)) * 627));
                                                    int i220 = -(Process.myTid() >> 22);
                                                    int i221 = (i220 ^ (-2115484460)) + ((i220 & (-2115484460)) << 1);
                                                    int touchSlop2 = ViewConfiguration.getTouchSlop() >> 8;
                                                    int i222 = i33;
                                                    int iUptimeMillis = (int) SystemClock.uptimeMillis();
                                                    int i223 = touchSlop2 * 85;
                                                    Class<String> cls9 = cls;
                                                    int i224 = (i223 & (-6630)) + (i223 | (-6630));
                                                    int i225 = ~touchSlop2;
                                                    int i226 = ~(i225 | 77);
                                                    int i227 = ~iUptimeMillis;
                                                    int i228 = ~((i225 ^ i227) | (i225 & i227));
                                                    int i229 = (~((77 ^ i227) | (77 & i227))) | (i226 ^ i228) | (i226 & i228);
                                                    int i230 = (touchSlop2 ^ (-78)) | (touchSlop2 & (-78));
                                                    int i231 = ~(i230 | iUptimeMillis);
                                                    int i232 = ((i229 ^ i231) | (i229 & i231)) * (-84);
                                                    int i233 = (i224 ^ i232) + ((i224 & i232) << 1);
                                                    int i234 = ~((77 ^ iUptimeMillis) | (77 & iUptimeMillis));
                                                    int i235 = (i234 & touchSlop2) | (touchSlop2 ^ i234);
                                                    int i236 = ~((i227 ^ (-78)) | (i227 & (-78)));
                                                    byte b5 = (byte) (i233 + (((i235 & i236) | (i235 ^ i236)) * (-84)) + (((~((i227 ^ (-78)) | (i227 & (-78)))) | (~i230)) * 84));
                                                    int iResolveSize = View.resolveSize(0, 0);
                                                    String str2 = str;
                                                    int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
                                                    int i237 = iResolveSize * (-518);
                                                    int i238 = ((i237 | 38850) << 1) - (i237 ^ 38850);
                                                    int i239 = ~iResolveSize;
                                                    int i240 = ~startElapsedRealtime;
                                                    int i241 = ~((i239 ^ i240) | (i239 & i240));
                                                    int i242 = -(-(((i241 ^ (-75)) | (i241 & (-75))) * 519));
                                                    int i243 = (i238 & i242) + (i238 | i242);
                                                    int i244 = ~(i239 | i240 | (-75));
                                                    int i245 = (iResolveSize ^ (-75)) | (iResolveSize & (-75));
                                                    int i246 = ~((i245 & startElapsedRealtime) | (i245 ^ startElapsedRealtime));
                                                    int i247 = ((i244 & i246) | (i244 ^ i246)) * (-519);
                                                    int i248 = ((i243 | i247) << 1) - (i243 ^ i247);
                                                    int i249 = ~((startElapsedRealtime ^ (-75)) | (startElapsedRealtime & (-75)));
                                                    int i250 = -(-(((iResolveSize ^ i249) | (i249 & iResolveSize)) * 519));
                                                    int i251 = ((i248 | i250) << 1) - (i250 ^ i248);
                                                    Object[] objArr29 = new Object[1];
                                                    l(i209, s10, i221, b5, i251, objArr29);
                                                    Object objInvoke4 = cls8.getMethod((String) objArr29[0], InputStream.class).invoke(objInvoke3, objArr27);
                                                    int i252 = 0;
                                                    while (i252 < 2) {
                                                        Object obj2 = objArr3[i252];
                                                        try {
                                                            Object[] objArr30 = new Object[1];
                                                            m("㼛㲔倧㓥䓊퓬牡\udecfຯ䠡穉鍦媖◓턅ꢣ筱뇹ї丕൲\uf1adꭻ⍆㦘᪺⍆\uaad1䳕╄踆’瘙䱃", (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 33, objArr30);
                                                            Class<?> cls10 = Class.forName((String) objArr30[0]);
                                                            int threadPriority2 = Process.getThreadPriority(0);
                                                            int startUptimeMillis = (int) Process.getStartUptimeMillis();
                                                            int i253 = (-14220) + (threadPriority2 * 713);
                                                            int i254 = ~threadPriority2;
                                                            int i255 = i252;
                                                            int i256 = ~(i254 | 20);
                                                            int i257 = ~startUptimeMillis;
                                                            int i258 = ~((i257 ^ 20) | (i257 & 20));
                                                            int i259 = ((i256 ^ i258) | (i256 & i258)) * (-712);
                                                            int i260 = ((i253 | i259) << 1) - (i259 ^ i253);
                                                            int i261 = ~startUptimeMillis;
                                                            int i262 = ~(i254 | i261 | 20);
                                                            int i263 = ~((threadPriority2 ^ 20) | (threadPriority2 & 20) | startUptimeMillis);
                                                            int i264 = ~((i261 & 20) | (i261 ^ 20));
                                                            int i265 = -(((i260 + (((i263 & i262) | (i262 ^ i263)) * (-712))) + (((i254 & i264) | (i254 ^ i264)) * 712)) >> 6);
                                                            int priority2 = Thread.currentThread().getPriority();
                                                            int i266 = i265 * 934;
                                                            int i267 = (i266 & (-1752589600)) + (i266 | (-1752589600));
                                                            int i268 = ~i265;
                                                            int i269 = ~priority2;
                                                            int i270 = ~((i268 & i269) | (i268 ^ i269));
                                                            int i271 = -(-((((-1642447369) ^ i270) | (i270 & (-1642447369))) * (-933)));
                                                            int i272 = (i267 ^ i271) + ((i267 & i271) << 1);
                                                            int i273 = ~(((-1642447369) ^ i269) | (i269 & (-1642447369)));
                                                            int i274 = ~(((-1642447369) ^ i265) | ((-1642447369) & i265));
                                                            int i275 = -(-(((i273 ^ i274) | (i273 & i274)) * 933));
                                                            int i276 = (i272 ^ i275) + ((i275 & i272) << 1);
                                                            int i277 = (~(i265 | 1642447368)) * 933;
                                                            int i278 = ((i276 | i277) << 1) - (i277 ^ i276);
                                                            short mode = (short) View.MeasureSpec.getMode(0);
                                                            int packedPositionGroup2 = ExpandableListView.getPackedPositionGroup(0L);
                                                            int i279 = ((packedPositionGroup2 | (-2115484460)) << 1) - (packedPositionGroup2 ^ (-2115484460));
                                                            byte deadChar = (byte) (34 - KeyEvent.getDeadChar(0, 0));
                                                            int i280 = -(ViewConfiguration.getScrollDefaultDelay() >> 16);
                                                            int i281 = ((i280 | (-71)) << 1) - (i280 ^ (-71));
                                                            Object[] objArr31 = new Object[1];
                                                            l(i278, mode, i279, deadChar, i281, objArr31);
                                                            if (obj2.equals(cls10.getMethod((String) objArr31[0], null).invoke(objInvoke4, null))) {
                                                                int[] iArr = new int[1];
                                                                Object[] objArr32 = {new int[]{i2}, new int[]{(~i211) & (i2 | 1)}, null, iArr};
                                                                int i282 = 157157703 | i47;
                                                                int i283 = 726539304 + (i282 * 495) + (((~i282) | 2373) * 495);
                                                                int i284 = -(-((i283 & 16) + (i283 | 16)));
                                                                int i285 = ((i3 | i284) << 1) - (i284 ^ i3);
                                                                int i286 = i285 << 13;
                                                                int i287 = (i286 & (~i285)) | ((~i286) & i285);
                                                                int i288 = i287 >>> 17;
                                                                int i289 = (i287 | i288) & (~(i287 & i288));
                                                                int i290 = i289 << 5;
                                                                iArr[0] = (i289 | i290) & (~(i289 & i290));
                                                                return objArr32;
                                                            }
                                                            int i291 = ((i255 | (-80)) << 1) - (i255 ^ (-80));
                                                            i252 = ((i291 & 81) << 1) + (i291 ^ 81);
                                                        } catch (Throwable th2) {
                                                            Throwable cause = th2.getCause();
                                                            if (cause != null) {
                                                                throw cause;
                                                            }
                                                            throw th2;
                                                        }
                                                    }
                                                    int i292 = ((i178 | 52) << 1) - (i178 ^ 52);
                                                    i178 = ((i292 | (-51)) << 1) - (i292 ^ (-51));
                                                    objArr19 = objArr22;
                                                    str = str2;
                                                    i33 = i222;
                                                    cls = cls9;
                                                    c3 = '0';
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
        int i293 = (-50594682) + ((~(727711743 | i2)) * (-301)) + (((~((-726423208) | i2)) | (~((~i2) | 1290237))) * (-301)) + (((~(i2 | (-1290238))) | (-726423208)) * 301);
        int i294 = (i293 << 1) - i293;
        int iMyPid = Process.myPid();
        int i295 = i294 * (-391);
        int i296 = -(-(i3 * (-195)));
        int i297 = ((i295 | i296) << 1) - (i295 ^ i296);
        int i298 = ~i3;
        int i299 = ~(i298 | i294);
        int i300 = ~((iMyPid & i3) | (i3 ^ iMyPid));
        int i301 = -(-(((i299 & i300) | (i299 ^ i300)) * (-196)));
        int i302 = (i297 & i301) + (i301 | i297);
        int i303 = ((i3 & i294) | (i294 ^ i3)) * 392;
        int i304 = (i302 ^ i303) + ((i303 & i302) << 1);
        int i305 = -(-(((~((~i294) | i298)) | i300) * 196));
        int i306 = ((i304 | i305) << 1) - (i305 ^ i304);
        int i307 = (i306 << 13) ^ i306;
        int i308 = i307 ^ (i307 >>> 17);
        int i309 = i308 << 5;
        ((int[]) objArr33[c2])[0] = ((~i308) & i309) | ((~i309) & i308);
        return objArr33;
    }

    static void init$0() {
        $$a = new byte[]{87, 1, 126, SeosApduFactory.INS_SELECT_ADF};
        $$b = 249;
    }

    private static void l(int i2, short s, int i3, byte b2, int i4, Object[] objArr) throws Throwable {
        int i5;
        int i10;
        int i11;
        long j2;
        int i12;
        int i13;
        int i14;
        l lVar = new l();
        StringBuilder sb = new StringBuilder();
        try {
            int i15 = 1;
            Object[] objArr2 = {Integer.valueOf(i4), Integer.valueOf(e)};
            int i16 = 0;
            Object objE = e.e(1036609180);
            Class cls = Integer.TYPE;
            if (objE == null) {
                int scrollDefaultDelay = 1142 - (ViewConfiguration.getScrollDefaultDelay() >> 16);
                int i17 = (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 18;
                char minimumFlingVelocity = (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16);
                byte b3 = $$a[1];
                byte b4 = (byte) (b3 + 1);
                byte b5 = (byte) (-b3);
                objE = e.a(scrollDefaultDelay, i17, minimumFlingVelocity, -1683136635, false, $$c(b4, b5, (byte) (b5 + 1)), new Class[]{cls, cls});
            }
            int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
            int i18 = iIntValue == -1 ? 1 : 0;
            int i19 = 3;
            if (i18 != 0) {
                byte[] bArr = c;
                if (bArr != null) {
                    int length = bArr.length;
                    byte[] bArr2 = new byte[length];
                    int i20 = 0;
                    j2 = -4629929882874451924L;
                    while (i20 < length) {
                        Object[] objArr3 = {Integer.valueOf(bArr[i20])};
                        Object objE2 = e.e(-1408393621);
                        if (objE2 == null) {
                            i14 = i15;
                            int packedPositionChild = ExpandableListView.getPackedPositionChild(0L) + 1349;
                            int i21 = 20 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1));
                            char c2 = (char) (40575 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)));
                            byte b10 = (byte) i19;
                            byte b11 = (byte) (-$$a[i14]);
                            objE2 = e.a(packedPositionChild, i21, c2, 174696306, false, $$c(b10, b11, (byte) (b11 + 1)), new Class[]{cls});
                        } else {
                            i14 = i15;
                        }
                        bArr2[i20] = ((Byte) ((Method) objE2).invoke(null, objArr3)).byteValue();
                        i20++;
                        i15 = i14;
                        i16 = i16;
                        i19 = i19;
                    }
                    bArr = bArr2;
                } else {
                    j2 = -4629929882874451924L;
                }
                i5 = i15;
                i10 = i16;
                i11 = i19;
                if (bArr != null) {
                    byte[] bArr3 = c;
                    Object[] objArr4 = new Object[2];
                    objArr4[i5] = Integer.valueOf(a);
                    objArr4[i10] = Integer.valueOf(i2);
                    Object objE3 = e.e(1036609180);
                    if (objE3 == null) {
                        int iIndexOf = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 1143;
                        int jumpTapTimeout = 19 - (ViewConfiguration.getJumpTapTimeout() >> 16);
                        char scrollBarFadeDuration = (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                        byte b12 = $$a[i5];
                        byte b13 = (byte) (b12 + 1);
                        byte b14 = (byte) (-b12);
                        objE3 = e.a(iIndexOf, jumpTapTimeout, scrollBarFadeDuration, -1683136635, false, $$c(b13, b14, (byte) (b14 + 1)), new Class[]{cls, cls});
                    }
                    iIntValue = (byte) (((byte) (((long) bArr3[((Integer) ((Method) objE3).invoke(null, objArr4)).intValue()]) ^ j2)) + ((int) (((long) e) ^ j2)));
                } else {
                    iIntValue = (short) (((short) (((long) b[i2 + ((int) (((long) a) ^ j2))]) ^ j2)) + ((int) (((long) e) ^ j2)));
                }
            } else {
                i5 = 1;
                i10 = 0;
                i11 = 3;
                j2 = -4629929882874451924L;
            }
            if (iIntValue > 0) {
                $10 = ($11 + 125) % 128;
                lVar.c = ((i2 + iIntValue) - 2) + ((int) (((long) a) ^ j2)) + i18;
                int i22 = d;
                Object[] objArr5 = new Object[4];
                objArr5[i11] = sb;
                objArr5[2] = Integer.valueOf(i22);
                objArr5[i5] = Integer.valueOf(i3);
                objArr5[i10] = lVar;
                Object objE4 = e.e(-1850415226);
                if (objE4 == null) {
                    int bitsPerPixel = 2157 - ImageFormat.getBitsPerPixel(i10);
                    int i23 = i10;
                    int offsetBefore = TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, i23) + 20;
                    char threadPriority = (char) (((Process.getThreadPriority(i23) + 20) >> 6) + 9700);
                    byte b15 = $$a[i5];
                    byte b16 = (byte) (b15 - 1);
                    byte b17 = (byte) (-b15);
                    objE4 = e.a(bitsPerPixel, offsetBefore, threadPriority, 936435359, false, $$c(b16, b17, (byte) (b17 + 1)), new Class[]{Object.class, cls, cls, Object.class});
                }
                ((StringBuilder) ((Method) objE4).invoke(null, objArr5)).append(lVar.b);
                lVar.a = lVar.b;
                byte[] bArr4 = c;
                if (bArr4 != null) {
                    $10 = ($11 + 123) % 128;
                    int length2 = bArr4.length;
                    byte[] bArr5 = new byte[length2];
                    int i24 = 0;
                    while (i24 < length2) {
                        int i25 = $11 + 105;
                        $10 = i25 % 128;
                        if (i25 % 2 != 0) {
                            bArr5[i24] = (byte) (((long) bArr4[i24]) ^ j2);
                            i24 >>= 1;
                        } else {
                            bArr5[i24] = (byte) (((long) bArr4[i24]) ^ j2);
                            i24++;
                        }
                    }
                    bArr4 = bArr5;
                }
                if (bArr4 != null) {
                    i12 = i5;
                    i13 = i12;
                } else {
                    i12 = i5;
                    i13 = 0;
                }
                while (true) {
                    lVar.e = i12;
                    if (lVar.e >= iIntValue) {
                        break;
                    }
                    $11 = ($10 + 101) % 128;
                    if (i13 != 0) {
                        byte[] bArr6 = c;
                        int i26 = lVar.c;
                        lVar.c = i26 - 1;
                        lVar.b = (char) (lVar.a + (((byte) (((byte) (((long) bArr6[i26]) ^ j2)) + s)) ^ b2));
                    } else {
                        short[] sArr = b;
                        int i27 = lVar.c;
                        lVar.c = i27 - 1;
                        lVar.b = (char) (lVar.a + (((short) (((short) (((long) sArr[i27]) ^ j2)) + s)) ^ b2));
                    }
                    sb.append(lVar.b);
                    lVar.a = lVar.b;
                    i12 = lVar.e + 1;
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
        if (str != null) {
            $10 = ($11 + 35) % 128;
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        k kVar = new k();
        char[] cArr2 = new char[cArr.length];
        int i3 = 0;
        kVar.c = 0;
        int i4 = 2;
        char[] cArr3 = new char[2];
        while (true) {
            int i5 = kVar.c;
            if (i5 >= cArr.length) {
                objArr[0] = new String(cArr2, 0, i2);
                return;
            }
            int i10 = $10 + 17;
            $11 = i10 % 128;
            int i11 = 58224;
            char c2 = 1;
            if (i10 % i4 == 0) {
                cArr3[1] = cArr[i5];
                cArr3[1] = cArr[i5];
            } else {
                cArr3[i3] = cArr[i5];
                cArr3[1] = cArr[i5 + 1];
            }
            int i12 = i3;
            while (i12 < 16) {
                char c3 = cArr3[c2];
                char c4 = cArr3[i3];
                char c5 = c2;
                int i13 = i4;
                char[] cArr4 = cArr3;
                int i14 = (c4 + i11) ^ ((c4 << 4) + ((char) (((long) g) ^ (-6802317001536085062L))));
                int i15 = c4 >>> 5;
                try {
                    Object[] objArr2 = new Object[4];
                    objArr2[3] = Integer.valueOf(h);
                    objArr2[i13] = Integer.valueOf(i15);
                    objArr2[c5] = Integer.valueOf(i14);
                    objArr2[i3] = Integer.valueOf(c3);
                    Object objE = e.e(477003056);
                    Class cls = Integer.TYPE;
                    if (objE == null) {
                        int iIndexOf = 2000 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i3);
                        int i16 = 20 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
                        char size = (char) (View.MeasureSpec.getSize(i3) + 36921);
                        byte b2 = (byte) ($$b & 20);
                        byte b3 = (byte) (-$$a[c5]);
                        objE = e.a(iIndexOf, i16, size, -1173732311, false, $$c(b2, b3, (byte) (b3 + 1)), new Class[]{cls, cls, cls, cls});
                    }
                    char cCharValue = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    cArr4[c5] = cCharValue;
                    char c10 = cArr4[i3];
                    int i17 = i11;
                    int i18 = (cCharValue + i11) ^ ((cCharValue << 4) + ((char) (((long) f) ^ (-6802317001536085062L))));
                    int i19 = cCharValue >>> 5;
                    Object[] objArr3 = new Object[4];
                    objArr3[3] = Integer.valueOf(i);
                    objArr3[i13] = Integer.valueOf(i19);
                    objArr3[c5] = Integer.valueOf(i18);
                    objArr3[i3] = Integer.valueOf(c10);
                    Object objE2 = e.e(477003056);
                    if (objE2 == null) {
                        int i20 = 2002 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1));
                        int scrollDefaultDelay = (ViewConfiguration.getScrollDefaultDelay() >> 16) + 19;
                        char cIndexOf = (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 36922);
                        byte b4 = (byte) ($$b & 20);
                        byte b5 = (byte) (-$$a[c5]);
                        objE2 = e.a(i20, scrollDefaultDelay, cIndexOf, -1173732311, false, $$c(b4, b5, (byte) (b5 + 1)), new Class[]{cls, cls, cls, cls});
                    }
                    cArr4[i3] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                    i11 = i17 - 40503;
                    i12++;
                    c2 = c5;
                    i4 = i13;
                    cArr3 = cArr4;
                    i3 = i3;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            int i21 = i3;
            int i22 = i4;
            char[] cArr5 = cArr3;
            char c11 = c2;
            int i23 = kVar.c;
            cArr2[i23] = cArr5[i21];
            cArr2[i23 + 1] = cArr5[c11];
            Object[] objArr4 = new Object[i22];
            objArr4[c11] = kVar;
            objArr4[i21] = kVar;
            Object objE3 = e.e(-295223994);
            if (objE3 == null) {
                objE3 = e.a(TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i21, i21) + 874, 16 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), (char) (52120 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0')), 1208157279, false, "t", new Class[]{Object.class, Object.class});
            }
            ((Method) objE3).invoke(null, objArr4);
            i4 = i22;
            cArr3 = cArr5;
            i3 = 0;
        }
    }

    static ExtendedMetadata parseContent(byte[] bArr) throws Throwable {
        Builder builder = new Builder();
        Closeable closeable = null;
        try {
            try {
                Closeable aSN1InputStream = new ASN1InputStream(bArr);
                while (true) {
                    try {
                        try {
                            ASN1TaggedObject object = aSN1InputStream.readObject();
                            if (object == null) {
                                StreamUtils.close(aSN1InputStream);
                                int i2 = j + 97;
                                k = i2 % 128;
                                if (i2 % 2 != 0) {
                                    return builder.build();
                                }
                                builder.build();
                                throw null;
                            }
                            int i3 = k + 73;
                            j = i3 % 128;
                            if (i3 % 2 != 0) {
                                readExtendedMetadataField(builder, object, object.getBaseObject());
                                throw null;
                            }
                            readExtendedMetadataField(builder, object, object.getBaseObject());
                        } catch (Throwable th2) {
                            th = th2;
                            closeable = aSN1InputStream;
                            StreamUtils.close(closeable);
                            throw th;
                        }
                    } catch (IOException e2) {
                        e = e2;
                        StringBuilder sb = new StringBuilder("Failed to read extended metadata from stream, data: ");
                        sb.append(HexUtils.toHex(bArr));
                        throw new SeosException(sb.toString(), e);
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException e3) {
            e = e3;
        }
    }

    private static void readExtendedMetadataField(Builder builder, ASN1TaggedObject aSN1TaggedObject, ASN1OctetString aSN1OctetString) throws Throwable {
        if (aSN1TaggedObject.getTagNo() == 0) {
            k = (j + 121) % 128;
            builder.withReferenceId(Strings.fromByteArray(aSN1OctetString.getOctets()));
            return;
        }
        if (aSN1TaggedObject.getTagNo() != 1) {
            return;
        }
        Closeable closeable = null;
        try {
            try {
                Closeable aSN1InputStream = new ASN1InputStream(aSN1OctetString.getOctets());
                try {
                    try {
                        DLSequence object = aSN1InputStream.readObject();
                        if (object instanceof DLSequence) {
                            ArrayList arrayList = new ArrayList();
                            Iterator it = object.iterator();
                            while (it.hasNext()) {
                                int i2 = k + 47;
                                j = i2 % 128;
                                if (i2 % 2 != 0) {
                                    throw null;
                                }
                                ASN1Integer aSN1Integer = (ASN1Encodable) it.next();
                                if (aSN1Integer instanceof ASN1Integer) {
                                    arrayList.add(Integer.valueOf(aSN1Integer.getValue().intValue()));
                                }
                            }
                            builder.withLockServiceCodes(arrayList, false);
                            k = (j + 73) % 128;
                        }
                        StreamUtils.close(aSN1InputStream);
                    } catch (IOException e2) {
                        e = e2;
                        throw new SeosException("Failed to read lock service code from data: ".concat(String.valueOf(aSN1OctetString)), e);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    closeable = aSN1InputStream;
                    StreamUtils.close(closeable);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException e3) {
            e = e3;
        }
    }

    byte[] encode() throws Throwable {
        ASN1OutputStream byteArrayOutputStream;
        ASN1OutputStream aSN1OutputStreamCreate;
        ASN1OutputStream aSN1OutputStream = null;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                aSN1OutputStreamCreate = ASN1OutputStream.create(byteArrayOutputStream, "DER");
                try {
                    try {
                        String str = this.referenceId;
                        if (str != null) {
                            int i2 = k + 101;
                            j = i2 % 128;
                            if (i2 % 2 != 0) {
                                int i3 = 82 / 0;
                                if (str.trim().length() != 0) {
                                    aSN1OutputStreamCreate.writeObject(new DERTaggedObject(false, 0, new DERVisibleString(referenceId())));
                                }
                            } else if (str.trim().length() != 0) {
                                aSN1OutputStreamCreate.writeObject(new DERTaggedObject(false, 0, new DERVisibleString(referenceId())));
                            }
                        }
                        List<Integer> list = this.lockServiceCodes;
                        if (list != null) {
                            int i4 = j + 53;
                            k = i4 % 128;
                            if (i4 % 2 == 0) {
                                list.size();
                                throw null;
                            }
                            if (list.size() > 0) {
                                ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector();
                                Iterator<Integer> it = this.lockServiceCodes.iterator();
                                while (it.hasNext()) {
                                    aSN1EncodableVector.add(new ASN1Integer(it.next().intValue()));
                                }
                                aSN1OutputStreamCreate.writeObject(new DERTaggedObject(false, 1, new DEROctetString(new DLSequence(aSN1EncodableVector).getEncoded())));
                            }
                        }
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        StreamUtils.close(aSN1OutputStreamCreate);
                        StreamUtils.close((Closeable) byteArrayOutputStream);
                        return byteArray;
                    } catch (IOException e2) {
                        e = e2;
                        aSN1OutputStream = byteArrayOutputStream;
                        try {
                            throw new IllegalStateException("Failed to DER encode extended metadata", e);
                        } catch (Throwable th2) {
                            th = th2;
                            byteArrayOutputStream = aSN1OutputStream;
                            aSN1OutputStream = aSN1OutputStreamCreate;
                            StreamUtils.close(aSN1OutputStream);
                            StreamUtils.close((Closeable) byteArrayOutputStream);
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    aSN1OutputStream = aSN1OutputStreamCreate;
                    StreamUtils.close(aSN1OutputStream);
                    StreamUtils.close((Closeable) byteArrayOutputStream);
                    throw th;
                }
            } catch (IOException e3) {
                e = e3;
                aSN1OutputStreamCreate = null;
            } catch (Throwable th4) {
                th = th4;
                StreamUtils.close(aSN1OutputStream);
                StreamUtils.close((Closeable) byteArrayOutputStream);
                throw th;
            }
        } catch (IOException e4) {
            e = e4;
            aSN1OutputStreamCreate = null;
        } catch (Throwable th5) {
            th = th5;
            byteArrayOutputStream = null;
        }
    }

    public List<Integer> lockServiceCodes() {
        int i2 = k + 7;
        j = i2 % 128;
        if (i2 % 2 == 0) {
            return this.lockServiceCodes;
        }
        throw null;
    }

    public String referenceId() {
        int i2 = k;
        int i3 = i2 + 123;
        j = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.referenceId;
        j = (i2 + 91) % 128;
        return str;
    }

    private ExtendedMetadata(String str, List<Integer> list) {
        this.referenceId = str;
        this.lockServiceCodes = list;
    }

    public static class Builder {
        private List<Integer> lockServiceCodes;
        private String referenceId;

        /* JADX INFO: Access modifiers changed from: private */
        public Builder withLockServiceCodes(List<Integer> list, boolean z) {
            if (list == null) {
                this.lockServiceCodes = null;
                return this;
            }
            this.lockServiceCodes = new ArrayList();
            for (Integer num : list) {
                if (num.intValue() > 0 && num.intValue() <= ExtendedMetadata.LOCK_SERVICE_CODE_MAX_VALUE) {
                    this.lockServiceCodes.add(num);
                } else if (z) {
                    throw new SeosException("Invalid lock service code: ".concat(String.valueOf(num)));
                }
            }
            return this;
        }

        public ExtendedMetadata build() {
            return new ExtendedMetadata(this.referenceId, this.lockServiceCodes);
        }

        public Builder withReferenceId(String str) {
            this.referenceId = str;
            return this;
        }

        public Builder withLockServiceCodes(List<Integer> list) {
            return withLockServiceCodes(list, true);
        }
    }
}
