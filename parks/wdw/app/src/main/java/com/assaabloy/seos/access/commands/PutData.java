package com.assaabloy.seos.access.commands;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PointF;
import android.media.AudioTrack;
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
import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.crypto.SymmetricKeyPair;
import com.assaabloy.seos.access.domain.AdfAware;
import com.assaabloy.seos.access.domain.KeysetObject;
import com.assaabloy.seos.access.domain.SelectionResult;
import com.assaabloy.seos.access.domain.WritableSeosObject;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.l;
import com.e.b.q;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.Random;

/* JADX INFO: loaded from: classes13.dex */
public class PutData extends VoidResultCommand implements KekProtected {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static byte[] a;
    private static int b;
    private static int c;
    private static long d;
    private static int e;
    private static int f;
    private static short[] h;
    private static int j;
    private final WritableSeosObject seosObject;

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(byte r5, short r6, short r7) {
        /*
            int r7 = r7 * 3
            int r0 = r7 + 1
            byte[] r1 = com.assaabloy.seos.access.commands.PutData.$$a
            int r6 = r6 * 4
            int r6 = 4 - r6
            int r5 = r5 + 98
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L15
            r5 = r6
            r4 = r7
            r3 = r2
            goto L28
        L15:
            r3 = r6
            r6 = r5
            r5 = r3
            r3 = r2
        L19:
            byte r4 = (byte) r6
            r0[r3] = r4
            if (r3 != r7) goto L24
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            return r5
        L24:
            int r3 = r3 + 1
            r4 = r1[r5]
        L28:
            int r6 = r6 + r4
            int r5 = r5 + 1
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.commands.PutData.$$c(byte, short, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        f = 0;
        j = 1;
        d = -643937670146287078L;
        b = 296395295;
        c = 1280141347;
        e = -209722075;
        a = new byte[]{112, -106, 116, -103, 70, 117, 116, 115, -128, 120, -93, -118, 96, -83, 75, 124, -99, 115, -81, -86, 50, 117, 116, 115, -128, 120, -93, -118, 97, -123, 102, SeosApduFactory.INS_AUTHENTICATE, 105, -75, -80, 40, 111, 110, 105, -102, 98, -71, -112, 123, -97, -125, 92, 111, 110, 105, -102, 98, -71, -112, 122, -73, 77, 106, -116, 110, -126, 118, 105, -109, -124, 124, -116, 114, 120, 107, -90, 117, -124, SeosApduFactory.INS_GET_DATA, 58, -25, 38, 60, -60, 52, -54, SeosApduFactory.INS_RESPONSE, -45, 30, -51, 60, -99, 108, -79, 112, 106, -110, 98, -100, -106, -123, -74, 85, 105, -42, 46, -110, -99, 101, -110, 107, -104, -95, 94, 111, 110, 105, -102, 98, -103, 28, 18, -18, -4, 28, -24, 17, -7, -54, 46, 18, -83, 85, -23, SeosApduFactory.INS_FS_OPS, 30, -23, 16, -29, -38, 37, 20, SeosApduFactory.INS_CORE_ADMINISTRATION, 18, -31, 25, -30, 95, -88, SeosApduFactory.INS_GEN_ASYMMETRIC_KEY_PAIR, 118, -101, -74, -68, 112, -108, -68, 44, 44, 44, 44, 44, 44, 44};
    }

    PutData(WritableSeosObject writableSeosObject) {
        this.seosObject = writableSeosObject;
    }

    public static Object[] c(Context context, int i, int i2) {
        char c2;
        int i3 = i;
        if (context == null) {
            Object[] objArr = {new int[]{i3}, new int[]{i3}, null, new int[1]};
            int iUptimeMillis = (int) SystemClock.uptimeMillis();
            int i4 = (-1225321568) + (((~((-593386787) | iUptimeMillis)) | 2306) * 345) + (((~((-593386787) | (~iUptimeMillis))) | 134324352) * 345) + ((~(iUptimeMillis | (-2307))) * 345);
            int i5 = ((i4 * (-1939)) - (~(i2 * 971))) - 1;
            int i10 = ~i2;
            int i11 = ~((i10 ^ i4) | (i10 & i4));
            int i12 = ~i3;
            int i13 = ~((i12 ^ i2) | (i12 & i2));
            int i14 = ((i11 & i13) | (i11 ^ i13)) * (-970);
            int i15 = (i5 ^ i14) + ((i5 & i14) << 1);
            int i16 = ~i4;
            int i17 = (~(i16 | i2)) * 1940;
            int i18 = ~(i16 | i10);
            int i19 = ~(i12 | i2);
            int i20 = (i15 & i17) + (i17 | i15) + (((i19 & i18) | (i18 ^ i19)) * 970);
            int i21 = i20 << 13;
            int i22 = (i21 | i20) & (~(i20 & i21));
            int i23 = i22 ^ (i22 >>> 17);
            int i24 = i23 << 5;
            ((int[]) objArr[3])[0] = ((~i23) & i24) | ((~i24) & i23);
            return objArr;
        }
        try {
            Object[] objArr2 = new Object[1];
            i("ČŦ靭ꧩ寶♊闆⤈\ufae0괺彧ⷠ\uf647ꄕ勊♸\uf3c4ꚵ团㫌\uef29먬䨸㼗\ue890뾑䇔㍥\ue45a덨䔽㟑\ue030裌磮ࠔ\uddc2貋籉\u0cf9\ud959耘", 0 - (~(ViewConfiguration.getEdgeSlop() >> 16)), objArr2);
            Object[] objArr3 = (Object[]) Array.newInstance(Class.forName((String) objArr2[0]), 2);
            int iArgb = (-1575471667) - Color.argb(0, 0, 0, 0);
            short s = (short) ((-2) - (~(-TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0))));
            int i25 = -(ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
            int i26 = (i25 & 1087206202) + (i25 | 1087206202);
            int i27 = -(ViewConfiguration.getMaximumFlingVelocity() >> 16);
            c2 = 3;
            int i28 = ~i27;
            int i29 = ~((i28 ^ (-94)) | (i28 & (-94)));
            int i30 = ~((i3 ^ (-94)) | (i3 & (-94)));
            int i31 = (((i27 * 71) + 6486) - (~(((i29 ^ i30) | (i29 & i30)) * (-140)))) - 1;
            int i32 = (i27 ^ (-94)) | (i27 & (-94));
            int i33 = i31 + ((~((i32 & i3) | (i32 ^ i3))) * 70);
            int i34 = ~((i28 & (-94)) | (i28 ^ (-94)));
            int i35 = ~(93 | i27);
            int i36 = (i34 & i35) | (i34 ^ i35);
            int i37 = ~((i27 ^ i3) | (i27 & i3));
            int i38 = -(-(((i36 & i37) | (i36 ^ i37)) * 70));
            byte b2 = (byte) ((i33 ^ i38) + ((i38 & i33) << 1));
            try {
                int i39 = -TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
                int iNextInt = new Random().nextInt();
                int i40 = ((i39 * (-159)) - 2385) + (((~i39) | 15) * 160);
                int i41 = ~((~iNextInt) | i39);
                int i42 = ~(i39 | 15);
                int i43 = -(-(((i41 ^ i42) | (i42 & i41)) * (-160)));
                int i44 = (i40 & i43) + (i40 | i43);
                int i45 = ~iNextInt;
                int i46 = ~((i45 & (-16)) | ((-16) ^ i45));
                int i47 = ((i39 & i46) | (i39 ^ i46)) * 160;
                int i48 = (i44 ^ i47) + ((i47 & i44) << 1);
                Object[] objArr4 = new Object[1];
                k(iArgb, s, i26, b2, i48, objArr4);
                try {
                    Object[] objArr5 = {(String) objArr4[0]};
                    Object[] objArr6 = new Object[1];
                    i("ČŦ靭ꧩ寶♊闆⤈\ufae0괺彧ⷠ\uf647ꄕ勊♸\uf3c4ꚵ团㫌\uef29먬䨸㼗\ue890뾑䇔㍥\ue45a덨䔽㟑\ue030裌磮ࠔ\uddc2貋籉\u0cf9\ud959耘", (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), objArr6);
                    objArr3[0] = Class.forName((String) objArr6[0]).getDeclaredConstructor(String.class).newInstance(objArr5);
                    int i49 = -(-AndroidCharacter.getMirror('0'));
                    int i50 = (i49 & (-1575471685)) + (i49 | (-1575471685));
                    int threadPriority = Process.getThreadPriority(0);
                    short s2 = (short) ((((threadPriority | 20) << 1) - (threadPriority ^ 20)) >> 6);
                    int i51 = -(ViewConfiguration.getScrollBarSize() >> 8);
                    int iUptimeMillis2 = (int) SystemClock.uptimeMillis();
                    int i52 = (i51 * 503) - (-1403873014);
                    int i53 = (i51 ^ 1087206202) | (i51 & 1087206202);
                    int i54 = -(-(i53 * (-502)));
                    int i55 = (i52 & i54) + (i52 | i54);
                    int i56 = ~i51;
                    int i57 = ~((i56 ^ (-1087206203)) | (i56 & (-1087206203)));
                    int i58 = ~i51;
                    int i59 = ~iUptimeMillis2;
                    int i60 = i57 | (~((i58 ^ i59) | (i58 & i59)));
                    int i61 = i51 | 1087206202;
                    int i62 = ~((i61 & iUptimeMillis2) | (i61 ^ iUptimeMillis2));
                    int i63 = -(-(((i62 & i60) | (i60 ^ i62)) * (-502)));
                    int i64 = (i55 ^ i63) + ((i55 & i63) << 1);
                    int i65 = (i58 ^ i59) | (i59 & i58);
                    int i66 = -(-(((~((i65 & 1087206202) | (i65 ^ 1087206202))) | (~((iUptimeMillis2 & i53) | (i53 ^ iUptimeMillis2)))) * 502));
                    Object[] objArr7 = new Object[1];
                    k(i50, s2, ((i64 | i66) << 1) - (i66 ^ i64), (byte) ((-72) - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0)), 16 - (~TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0')), objArr7);
                    try {
                        Object[] objArr8 = {(String) objArr7[0]};
                        int i67 = -Color.rgb(0, 0, 0);
                        int i68 = (i67 ^ (-16777215)) + ((i67 & (-16777215)) << 1);
                        Object[] objArr9 = new Object[1];
                        i("ČŦ靭ꧩ寶♊闆⤈\ufae0괺彧ⷠ\uf647ꄕ勊♸\uf3c4ꚵ团㫌\uef29먬䨸㼗\ue890뾑䇔㍥\ue45a덨䔽㟑\ue030裌磮ࠔ\uddc2貋籉\u0cf9\ud959耘", i68, objArr9);
                        objArr3[1] = Class.forName((String) objArr9[0]).getDeclaredConstructor(String.class).newInstance(objArr8);
                        try {
                            int iIndexOf = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                            int i69 = (iIndexOf * 960) - 1917;
                            int i70 = ~i3;
                            int i71 = -(-(((~(((-2) ^ i70) | ((-2) & i70))) | (~((iIndexOf ^ i3) | (iIndexOf & i3)))) * 959));
                            int i72 = (i69 ^ i71) + ((i69 & i71) << 1) + 1918;
                            int i73 = ~(((-2) ^ i3) | ((-2) & i3));
                            int i74 = ~((iIndexOf & i70) | (i70 ^ iIndexOf));
                            int i75 = (i72 - (~(((i74 & i73) | (i73 ^ i74)) * 959))) - 1;
                            Object[] objArr10 = new Object[1];
                            i("\uf3f6\uf397⡓ᛘㇱ䱟ཀ뎝ࠍቃ㕥뜭ҽḱ㣃볣įᦜ㲭ꀅᷥԉ\u202bꗋ᩷â⮅", i75, objArr10);
                            Class<?> cls = Class.forName((String) objArr10[0]);
                            int absoluteGravity = Gravity.getAbsoluteGravity(0, 0);
                            int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
                            int i76 = absoluteGravity * (-419);
                            int i77 = ((i76 | 421) << 1) - (i76 ^ 421);
                            int i78 = -(-((~(iFreeMemory | 1)) * 420));
                            int i79 = ~absoluteGravity;
                            int i80 = (i77 ^ i78) + ((i78 & i77) << 1) + (((i79 ^ 1) | (i79 & 1)) * (-420));
                            int i81 = ~((i79 & (-2)) | (i79 ^ (-2)));
                            int i82 = ~iFreeMemory;
                            int i83 = ~((i82 & 1) | (i82 ^ 1));
                            int i84 = -(-(((i81 & i83) | (i81 ^ i83)) * 420));
                            int i85 = (i80 ^ i84) + ((i84 & i80) << 1);
                            Object[] objArr11 = new Object[1];
                            i("\uf506\uf561晜壜릺쐄Ւ릭\u0ef3屆봱뵰ɉ倴낻뛤ߔ垜듥꩜ᬤ", i85, objArr11);
                            Object objInvoke = cls.getMethod((String) objArr11[0], null).invoke(context, null);
                            try {
                                Object[] objArr12 = new Object[1];
                                i("\uf3f6\uf397⡓ᛘㇱ䱟ཀ뎝ࠍቃ㕥뜭ҽḱ㣃볣įᦜ㲭ꀅᷥԉ\u202bꗋ᩷â⮅", 0 - (~(Process.myPid() >> 22)), objArr12);
                                Class<?> cls2 = Class.forName((String) objArr12[0]);
                                int i86 = -(ViewConfiguration.getScrollBarFadeDuration() >> 16);
                                int i87 = ((i86 | (-1575471607)) << 1) - (i86 ^ (-1575471607));
                                short sResolveSizeAndState = (short) View.resolveSizeAndState(0, 0, 0);
                                int edgeSlop = ViewConfiguration.getEdgeSlop() >> 16;
                                int i88 = ~edgeSlop;
                                int i89 = ~(i88 | 1087206238);
                                int i90 = ~((i70 ^ 1087206238) | (i70 & 1087206238));
                                int i91 = (((edgeSlop * 55) - 366950474) - (~(-(-(((i89 ^ i90) | (i90 & i89)) * (-108)))))) - 1;
                                int i92 = ~((i88 ^ i3) | (i88 & i3));
                                int i93 = ((-1087206239) & edgeSlop) | ((-1087206239) ^ edgeSlop);
                                int i94 = -(-(((~(edgeSlop | i70)) | i92 | (~i93)) * 54));
                                int i95 = (i91 & i94) + (i94 | i91) + (((~i93) | i3) * 54);
                                int i96 = -(Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1));
                                int i97 = (i96 * 71) - 6003;
                                int i98 = ((~((~i96) | 87)) | (~((i3 ^ 87) | (i3 & 87)))) * (-140);
                                int i99 = (i97 ^ i98) + ((i97 & i98) << 1);
                                int i100 = (i96 ^ 87) | (i96 & 87);
                                int i101 = (~((i100 & i3) | (i100 ^ i3))) * 70;
                                int i102 = ((i99 | i101) << 1) - (i101 ^ i99);
                                int i103 = ~((~i96) | 87);
                                int i104 = ~((-88) | i96);
                                int i105 = (i103 ^ i104) | (i103 & i104);
                                int i106 = ~((i96 & i3) | (i96 ^ i3));
                                Object[] objArr13 = new Object[1];
                                k(i87, sResolveSizeAndState, i95, (byte) (i102 + (((i106 & i105) | (i105 ^ i106)) * 70)), (-2) - ((-(-Color.blue(0))) ^ (-1)), objArr13);
                                try {
                                    Object[] objArr14 = {cls2.getMethod((String) objArr13[0], null).invoke(context, null), 64};
                                    Object[] objArr15 = new Object[1];
                                    i("曝暼Ⳋቁ韷\uea59脍㷐鴦ᛚ鍣㥠醖᪨黅㊮鐄ᴅ骫⹈製ƒ虭⮢轘Ѡ趜⟿菂ࣲ襖⍋螿㍚듨᳓먏", 0 - (~(-(TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)))), objArr15);
                                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                                    int jumpTapTimeout = (ViewConfiguration.getJumpTapTimeout() >> 16) - 1575471594;
                                    short maximumDrawingCacheSize = (short) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                                    int offsetBefore = 1087206238 + TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
                                    int iBlue = Color.blue(0);
                                    byte b3 = (byte) (((iBlue | (-18)) << 1) - (iBlue ^ (-18)));
                                    int i107 = -(ViewConfiguration.getTouchSlop() >> 8);
                                    int iMyPid = Process.myPid();
                                    int i108 = (i107 * (-496)) + 496;
                                    int i109 = ~i107;
                                    int i110 = (~i109) * 497;
                                    int i111 = ((i108 | i110) << 1) - (i108 ^ i110);
                                    int i112 = ~(i109 | iMyPid);
                                    int i113 = ~iMyPid;
                                    int i114 = ~((i113 ^ i107) | (i113 & i107));
                                    int i115 = ((i112 ^ i114) | (i112 & i114)) * 497;
                                    int i116 = (i111 ^ i115) + ((i111 & i115) << 1);
                                    int i117 = ~((~i107) | i113);
                                    int i118 = ~((i107 ^ iMyPid) | (i107 & iMyPid));
                                    int i119 = -(-(((i117 & i118) | (i117 ^ i118)) * 497));
                                    Object[] objArr16 = new Object[1];
                                    k(jumpTapTimeout, maximumDrawingCacheSize, offsetBefore, b3, (i116 & i119) + (i116 | i119), objArr16);
                                    Object objInvoke2 = cls3.getMethod((String) objArr16[0], String.class, Integer.TYPE).invoke(objInvoke, objArr14);
                                    int scrollBarFadeDuration = (-1575471581) - (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                                    short minimumFlingVelocity = (short) (ViewConfiguration.getMinimumFlingVelocity() >> 16);
                                    int i120 = -(ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
                                    int i121 = i120 * (-300);
                                    int i122 = (i121 & 1918767568) + (i121 | 1918767568);
                                    int i123 = (1087206232 & i120) | (i120 ^ 1087206232);
                                    int i124 = -(-((~((i123 & i3) | (i123 ^ i3))) * (-301)));
                                    int i125 = (i122 & i124) + (i124 | i122);
                                    int i126 = ~(((-1087206233) ^ i3) | ((-1087206233) & i3));
                                    int i127 = ~((i70 ^ i120) | (i70 & i120));
                                    int i128 = ((i126 & i127) | (i126 ^ i127)) * (-301);
                                    int i129 = (i125 ^ i128) + ((i125 & i128) << 1);
                                    int i130 = ~i120;
                                    int i131 = ~((i130 & i3) | (i130 ^ i3));
                                    int i132 = ((i131 & (-1087206233)) | ((-1087206233) ^ i131)) * 301;
                                    int i133 = (i129 & i132) + (i132 | i129);
                                    int i134 = -TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING);
                                    int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
                                    int i135 = i134 * 370;
                                    int i136 = ~iMaxMemory;
                                    int i137 = (i135 & (-26640)) + (i135 | (-26640)) + (((i134 ^ (-72)) | (i134 & (-72)) | i136) * (-369));
                                    int i138 = ~i134;
                                    int i139 = (i137 - (~(((~((i138 & i136) | (i138 ^ i136))) | (-72)) * (-369)))) - 1;
                                    int i140 = (~((iMaxMemory & i134) | (i134 ^ iMaxMemory))) | (~((71 & i134) | (71 ^ i134)));
                                    int i141 = ~i134;
                                    int i142 = (i141 & i136) | (i141 ^ i136);
                                    int i143 = ~((i142 & (-72)) | (i142 ^ (-72)));
                                    Object[] objArr17 = new Object[1];
                                    k(scrollBarFadeDuration, minimumFlingVelocity, i133, (byte) (i139 + (((i143 & i140) | (i140 ^ i143)) * 369)), 14 - (~(-(ViewConfiguration.getScrollBarFadeDuration() >> 16))), objArr17);
                                    Class<?> cls4 = Class.forName((String) objArr17[0]);
                                    Object[] objArr18 = new Object[1];
                                    i("懅憶챫\uf2e7㈄侩ଶ럷騰\uf666㚂댇隈凞", 1 - View.MeasureSpec.getSize(0), objArr18);
                                    Object[] objArr19 = (Object[]) cls4.getField((String) objArr18[0]).get(objInvoke2);
                                    int length = objArr19.length;
                                    int i144 = 0;
                                    while (i144 < length) {
                                        Object obj = objArr19[i144];
                                        int i145 = -(PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                                        int i146 = ((i145 | 1) << 1) - (i145 ^ 1);
                                        Object[] objArr20 = new Object[1];
                                        i("靷霯뢴虿篣\u061c\udfdf捀泚", i146, objArr20);
                                        try {
                                            Object[] objArr21 = {(String) objArr20[0]};
                                            int tapTimeout = ViewConfiguration.getTapTimeout() >> 16;
                                            int i147 = (tapTimeout ^ 1) + ((tapTimeout & 1) << 1);
                                            Object[] objArr22 = new Object[1];
                                            i("\ud80d\ud867꽎释鷵\ue049֧륩⎷镄饲붇⽐餱铒똄⫈黁邬ꪩ㘯舏豽꼛ㆌ蟵螓ꍝ㴓譺荨\ua7e1㥵냚뻙顽ӎ뒿멌鲚@", i147, objArr22);
                                            Class<?> cls5 = Class.forName((String) objArr22[0]);
                                            int packedPositionType = ExpandableListView.getPackedPositionType(0L);
                                            int i148 = ((packedPositionType | 1) << 1) - (packedPositionType ^ 1);
                                            Object[] objArr23 = new Object[1];
                                            i("ఐ౷˪㱪ノ䵰\ue609嫯\uf7ea㣠㑚師ﭖ㒄㧧", i148, objArr23);
                                            Object objInvoke3 = cls5.getMethod((String) objArr23[0], String.class).invoke(null, objArr21);
                                            try {
                                                int mirror = 13936 - AndroidCharacter.getMirror('0');
                                                short offsetAfter = (short) TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0);
                                                int i149 = (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1));
                                                int iUptimeMillis3 = (int) SystemClock.uptimeMillis();
                                                int i150 = (i149 ^ 1087206231) | (i149 & 1087206231);
                                                Object[] objArr24 = objArr19;
                                                int i151 = ~i150;
                                                int i152 = ~((i149 ^ iUptimeMillis3) | (i149 & iUptimeMillis3));
                                                int i153 = (i151 ^ i152) | (i151 & i152);
                                                int i154 = ~((iUptimeMillis3 ^ 1087206231) | (iUptimeMillis3 & 1087206231));
                                                int i155 = (((i149 * (-743)) - 340377985) - (~(((i153 ^ i154) | (i153 & i154)) * (-744)))) - 1;
                                                int i156 = ~iUptimeMillis3;
                                                int i157 = ~((~i149) | (-1087206232));
                                                int i158 = i155 + (((i156 ^ i157) | (i156 & i157)) * 744) + ((i150 | iUptimeMillis3) * 744);
                                                int i159 = -(-(ViewConfiguration.getLongPressTimeout() >> 16));
                                                byte b4 = (byte) ((i159 ^ (-61)) + ((i159 & (-61)) << 1));
                                                int i160 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1));
                                                int i161 = (i160 * (-523)) + 3419;
                                                int i162 = ~i160;
                                                int i163 = ~((i162 & 13) | (i162 ^ 13));
                                                int i164 = ~(((-14) ^ i160) | ((-14) & i160));
                                                int i165 = (i163 ^ i164) | (i163 & i164);
                                                int i166 = ~(((-14) ^ i3) | ((-14) & i3));
                                                int i167 = -(-(((i165 ^ i166) | (i166 & i165)) * 262));
                                                int i168 = (i161 & i167) + (i167 | i161);
                                                int i169 = i164 * (-786);
                                                int i170 = (i168 ^ i169) + ((i168 & i169) << 1);
                                                int i171 = ~((-14) | i70);
                                                int i172 = ~i160;
                                                int i173 = ~((i172 & 13) | (i172 ^ 13));
                                                int i174 = (i171 & i173) | (i171 ^ i173);
                                                int i175 = ~((i160 & (-14)) | ((-14) ^ i160));
                                                int i176 = (i170 - (~(-(-(((i175 & i174) | (i174 ^ i175)) * 262))))) - 1;
                                                Object[] objArr25 = new Object[1];
                                                k(mirror, offsetAfter, i158, b4, i176, objArr25);
                                                Class<?> cls6 = Class.forName((String) objArr25[0]);
                                                int scrollDefaultDelay = ViewConfiguration.getScrollDefaultDelay() >> 16;
                                                int i177 = scrollDefaultDelay * (-344);
                                                int i178 = (i177 ^ 796325304) + ((i177 & 796325304) << 1);
                                                int i179 = ~scrollDefaultDelay;
                                                int i180 = ~((i179 & 1575471524) | (i179 ^ 1575471524));
                                                int i181 = ~scrollDefaultDelay;
                                                int i182 = ~(i181 | i3);
                                                int i183 = i178 + (((i180 ^ i182) | (i180 & i182)) * 345);
                                                int i184 = ~((i181 ^ i70) | (i181 & i70));
                                                int i185 = ~((1575471524 ^ scrollDefaultDelay) | (scrollDefaultDelay & 1575471524));
                                                int i186 = i183 + (((i185 & i184) | (i184 ^ i185)) * 345);
                                                int i187 = (1575471524 & i181) | (i181 ^ 1575471524);
                                                int i188 = (~((i187 & i3) | (i187 ^ i3))) * 345;
                                                int i189 = (i186 ^ i188) + ((i188 & i186) << 1);
                                                short sIndexOf = (short) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING);
                                                int iIndexOf2 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0);
                                                int i190 = iIndexOf2 * 471;
                                                int i191 = (i190 ^ 973035997) + ((i190 & 973035997) << 1);
                                                int i192 = ((iIndexOf2 ^ 1087206251) | (iIndexOf2 & 1087206251)) * (-470);
                                                int i193 = (i191 ^ i192) + ((i192 & i191) << 1);
                                                int i194 = ~iIndexOf2;
                                                int i195 = ~((i194 ^ (-1087206252)) | (i194 & (-1087206252)));
                                                int i196 = ~(((-1087206252) ^ i3) | ((-1087206252) & i3));
                                                int i197 = (i195 ^ i196) | (i196 & i195);
                                                int i198 = (i70 ^ iIndexOf2) | (i70 & iIndexOf2);
                                                int i199 = (i198 ^ 1087206251) | (i198 & 1087206251);
                                                int i200 = (i193 - (~(-(-((i197 | (~i199)) * (-470)))))) - 1;
                                                int i201 = ((-1087206252) ^ iIndexOf2) | ((-1087206252) & iIndexOf2);
                                                int i202 = ~((i201 & i3) | (i201 ^ i3));
                                                int i203 = ~i199;
                                                int i204 = ((i202 & i203) | (i202 ^ i203)) * 470;
                                                int i205 = ((i200 | i204) << 1) - (i200 ^ i204);
                                                byte bMakeMeasureSpec = (byte) (107 - View.MeasureSpec.makeMeasureSpec(0, 0));
                                                int i206 = -Color.argb(0, 0, 0, 0);
                                                int i207 = i206 * (-51);
                                                int i208 = ((i207 | (-212)) << 1) - (i207 ^ (-212));
                                                int i209 = ~i3;
                                                int i210 = (i209 ^ i206) | (i209 & i206);
                                                int i211 = i208 + ((~(i210 | (-4))) * 52);
                                                int i212 = ~((3 ^ i70) | (3 & i70));
                                                int i213 = ~((3 ^ i206) | (3 & i206));
                                                int i214 = (i212 ^ i213) | (i212 & i213);
                                                int i215 = ~i210;
                                                int i216 = -(-(((i214 ^ i215) | (i214 & i215)) * (-52)));
                                                int i217 = ((i211 | i216) << 1) - (i216 ^ i211);
                                                int i218 = ~i206;
                                                int i219 = i217 + (((~((i218 & (-4)) | (i218 ^ (-4)))) | (~((i218 ^ i70) | (i218 & i70)))) * 52);
                                                Object[] objArr26 = new Object[1];
                                                k(i189, sIndexOf, i205, bMakeMeasureSpec, i219, objArr26);
                                                try {
                                                    Object[] objArr27 = {new ByteArrayInputStream((byte[]) cls6.getMethod((String) objArr26[0], null).invoke(obj, null))};
                                                    int i220 = -(ViewConfiguration.getTouchSlop() >> 8);
                                                    int i221 = (i220 ^ 1) + ((i220 & 1) << 1);
                                                    Object[] objArr28 = new Object[1];
                                                    i("\ud80d\ud867꽎释鷵\ue049֧륩⎷镄饲붇⽐餱铒똄⫈黁邬ꪩ㘯舏豽꼛ㆌ蟵螓ꍝ㴓譺荨\ua7e1㥵냚뻙顽ӎ뒿멌鲚@", i221, objArr28);
                                                    Class<?> cls7 = Class.forName((String) objArr28[0]);
                                                    int scrollBarFadeDuration2 = ViewConfiguration.getScrollBarFadeDuration() >> 16;
                                                    int iFreeMemory2 = (int) Runtime.getRuntime().freeMemory();
                                                    int i222 = (scrollBarFadeDuration2 * 71) - 69;
                                                    int i223 = ~scrollBarFadeDuration2;
                                                    int i224 = ~((i223 & 1) | (i223 ^ 1));
                                                    int i225 = ~((iFreeMemory2 ^ 1) | (iFreeMemory2 & 1));
                                                    int i226 = -(-(((i224 & i225) | (i224 ^ i225)) * (-140)));
                                                    int i227 = (((i222 & i226) + (i222 | i226)) - (~((~((scrollBarFadeDuration2 | 1) | iFreeMemory2)) * 70))) - 1;
                                                    int i228 = ~scrollBarFadeDuration2;
                                                    int i229 = ~((i228 & 1) | (i228 ^ 1));
                                                    int i230 = ~((-2) | scrollBarFadeDuration2);
                                                    int i231 = (i229 & i230) | (i229 ^ i230);
                                                    int i232 = ~(scrollBarFadeDuration2 | iFreeMemory2);
                                                    int i233 = i227 + (((i232 & i231) | (i231 ^ i232)) * 70);
                                                    Object[] objArr29 = new Object[1];
                                                    i("撄擣윇驪姽\u2459ךּ䟰齢ﴟ嵳䌜鏯\uf16f僙䢙陑\uf6c0咶吲誵\uea46䠦", i233, objArr29);
                                                    Object objInvoke4 = cls7.getMethod((String) objArr29[0], InputStream.class).invoke(objInvoke3, objArr27);
                                                    for (int i234 = 0; i234 < 2; i234++) {
                                                        Object obj2 = objArr3[i234];
                                                        try {
                                                            int i235 = -(ViewConfiguration.getKeyRepeatDelay() >> 16);
                                                            int i236 = (int) Runtime.getRuntime().totalMemory();
                                                            int i237 = i235 * (-496);
                                                            int i238 = (i237 ^ (-496)) + ((i237 & (-496)) << 1);
                                                            int i239 = ~i235;
                                                            int i240 = i238 + ((~((i239 ^ (-2)) | (i239 & (-2)))) * 497);
                                                            int i241 = (i239 ^ (-2)) | (i239 & (-2));
                                                            int i242 = ~((i241 & i236) | (i241 ^ i236));
                                                            int i243 = ~i236;
                                                            int i244 = ((-2) ^ i243) | ((-2) & i243);
                                                            int i245 = ~((i244 ^ i235) | (i244 & i235));
                                                            int i246 = ((i242 ^ i245) | (i242 & i245)) * 497;
                                                            int i247 = ((i240 | i246) << 1) - (i240 ^ i246);
                                                            int i248 = ~i236;
                                                            int i249 = ~((i239 & i248) | (i239 ^ i248));
                                                            int i250 = ~i235;
                                                            int i251 = ~((i250 & 1) | (i250 ^ 1));
                                                            int i252 = (i249 & i251) | (i249 ^ i251);
                                                            int i253 = ~(((-2) & i235) | ((-2) ^ i235) | i236);
                                                            int i254 = ((i253 & i252) | (i252 ^ i253)) * 497;
                                                            int i255 = (i247 & i254) + (i254 | i247);
                                                            Object[] objArr30 = new Object[1];
                                                            i("ꀃꁩﰾ슺絝áỸꈶ容옴秚ꛘ坞쩁瑺굛勆춱瀄뇶両텿法둟䧒퓇杶련䔞\ud811揗벶䅩\ue3a6幔茢糗\ue7de", i255, objArr30);
                                                            Class<?> cls8 = Class.forName((String) objArr30[0]);
                                                            Object[] objArr31 = new Object[1];
                                                            i("ᜂᝥ\ufbd2앒囡⭟\ue7b5孉\uece3쇉剫従\ue049춫念呗\ue58e쩃安䢬碌횉䜦䴣ﺖ퍺䲝", 0 - (~(-(ViewConfiguration.getTouchSlop() >> 8))), objArr31);
                                                            if (obj2.equals(cls8.getMethod((String) objArr31[0], null).invoke(objInvoke4, null))) {
                                                                int[] iArr = new int[1];
                                                                Object[] objArr32 = {new int[]{i}, new int[]{(~(i & 1)) & (i | 1)}, null, iArr};
                                                                int i256 = 1780372756 + (((~(i70 | (-263522557))) | 185927840) * 184) + ((i | (-1068830718)) * (-184)) + ((~((-991236002) | i70)) * 184);
                                                                int i257 = ((i256 | 16) << 1) - (i256 ^ 16);
                                                                int i258 = i257 * (-300);
                                                                int i259 = i2 * 302;
                                                                int i260 = (i258 ^ i259) + ((i258 & i259) << 1);
                                                                int i261 = (i257 ^ i2) | (i257 & i2);
                                                                int i262 = -(-((~((i261 & i) | (i261 ^ i))) * (-301)));
                                                                int i263 = (i260 & i262) + (i262 | i260);
                                                                int i264 = ~i2;
                                                                int i265 = -(-(((~((i264 & i) | (i264 ^ i))) | (~(i70 | i257))) * (-301)));
                                                                int i266 = (i263 ^ i265) + ((i265 & i263) << 1);
                                                                int i267 = ~i2;
                                                                int i268 = ~i257;
                                                                int i269 = -(-(((~((i268 & i) | (i268 ^ i))) | i267) * 301));
                                                                int i270 = (i266 & i269) + (i269 | i266);
                                                                int i271 = i270 << 13;
                                                                int i272 = (i271 | i270) & (~(i270 & i271));
                                                                int i273 = i272 >>> 17;
                                                                int i274 = (i272 | i273) & (~(i272 & i273));
                                                                int i275 = i274 << 5;
                                                                iArr[0] = (i274 | i275) & (~(i274 & i275));
                                                                return objArr32;
                                                            }
                                                        } catch (Throwable th2) {
                                                            Throwable cause = th2.getCause();
                                                            if (cause != null) {
                                                                throw cause;
                                                            }
                                                            throw th2;
                                                        }
                                                    }
                                                    i144++;
                                                    i3 = i;
                                                    objArr19 = objArr24;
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
        objArr33[0] = new int[]{i};
        objArr33[1] = new int[]{i};
        objArr33[c2] = new int[1];
        objArr33[2] = null;
        int iActiveCount = Thread.activeCount();
        int i276 = (-1704303214) + (((~((-647896900) | iActiveCount)) | 79816545) * (-366)) + (((~(iActiveCount | (-572397571))) | 4317216) * 366);
        int priority = Thread.currentThread().getPriority();
        int i277 = (i276 * 677) + (i2 * (-675));
        int i278 = (i276 ^ priority) | (i276 & priority);
        int i279 = ~i2;
        int i280 = ((i278 & i279) | (i278 ^ i279)) * (-676);
        int i281 = (i277 & i280) + (i277 | i280);
        int i282 = ~((i279 ^ i276) | (i279 & i276));
        int i283 = ~priority;
        int i284 = ~((i283 ^ i276) | (i283 & i276));
        int i285 = ((i282 & i284) | (i282 ^ i284)) * 676;
        int i286 = (i281 & i285) + (i285 | i281);
        int i287 = ~i276;
        int i288 = ~i2;
        int i289 = ~((i287 & i288) | (i287 ^ i288));
        int i290 = ~((i283 & i279) | (i279 ^ i283));
        int i291 = (i289 & i290) | (i289 ^ i290);
        int i292 = (i2 & i276) | (i276 ^ i2);
        int i293 = ~((priority & i292) | (i292 ^ priority));
        int i294 = (i286 - (~(-(-(((i293 & i291) | (i291 ^ i293)) * 676))))) - 1;
        int i295 = i294 << 13;
        int i296 = (i295 | i294) & (~(i294 & i295));
        int i297 = i296 >>> 17;
        int i298 = (i296 | i297) & (~(i296 & i297));
        int i299 = i298 << 5;
        ((int[]) objArr33[c2])[0] = ((~i298) & i299) | ((~i299) & i298);
        return objArr33;
    }

    private static void i(String str, int i, Object[] objArr) throws Throwable {
        char[] charArray;
        int i2 = $11;
        $10 = (i2 + 63) % 128;
        if (str != null) {
            $10 = (i2 + 91) % 128;
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        q qVar = new q();
        char[] cArrA = q.a(d ^ (-8505602535158831873L), charArray, i);
        qVar.b = 4;
        while (true) {
            int i3 = qVar.b;
            if (i3 >= cArrA.length) {
                objArr[0] = new String(cArrA, 4, cArrA.length - 4);
                return;
            }
            $11 = ($10 + 121) % 128;
            int i4 = i3 - 4;
            qVar.e = i4;
            try {
                Object[] objArr2 = {Long.valueOf(cArrA[i3] ^ cArrA[i3 % 4]), Long.valueOf(i4), Long.valueOf(d)};
                Object objE = e.e(-783806121);
                if (objE == null) {
                    int i5 = (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 1981;
                    int iIndexOf = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 19;
                    char cLastIndexOf = (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 1);
                    byte b2 = (byte) 0;
                    String str$$c = $$c((byte) ($$b & 15), b2, b2);
                    Class cls = Long.TYPE;
                    objE = e.a(i5, iIndexOf, cLastIndexOf, 1999382606, false, str$$c, new Class[]{cls, cls, cls});
                }
                cArrA[i3] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {qVar, qVar};
                Object objE2 = e.e(-113631497);
                if (objE2 == null) {
                    byte b3 = (byte) 0;
                    objE2 = e.a(View.MeasureSpec.makeMeasureSpec(0, 0) + 2079, (Process.myTid() >> 22) + 20, (char) (56877 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0')), 1600006126, false, $$c((byte) 9, b3, b3), new Class[]{Object.class, Object.class});
                }
                ((Method) objE2).invoke(null, objArr3);
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        }
    }

    static void init$0() {
        $$a = new byte[]{16, -5, SeosApduFactory.INS_FS_OPS, -44};
        $$b = 58;
    }

    private static void k(int i, short s, int i2, byte b2, int i3, Object[] objArr) throws Throwable {
        int i4;
        int i5;
        int i10;
        long j2;
        int i11;
        int i12;
        int length;
        byte[] bArr;
        int i13;
        l lVar = new l();
        StringBuilder sb = new StringBuilder();
        try {
            int i14 = 1;
            Object[] objArr2 = {Integer.valueOf(i3), Integer.valueOf(c)};
            int i15 = 0;
            Object objE = e.e(1036609180);
            Class cls = Integer.TYPE;
            if (objE == null) {
                int iIndexOf = 1142 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING);
                int iIndexOf2 = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 20;
                char cIndexOf = (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING);
                byte b3 = (byte) ($$b & 7);
                byte b4 = (byte) (b3 - 2);
                objE = e.a(iIndexOf, iIndexOf2, cIndexOf, -1683136635, false, $$c(b3, b4, b4), new Class[]{cls, cls});
            }
            int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
            if (iIntValue == -1) {
                i4 = 1;
            } else {
                $10 = ($11 + 115) % 128;
                i4 = 0;
            }
            int i16 = 3;
            if (i4 != 0) {
                byte[] bArr2 = a;
                if (bArr2 != null) {
                    int i17 = $11 + 25;
                    $10 = i17 % 128;
                    if (i17 % 2 != 0) {
                        length = bArr2.length;
                        bArr = new byte[length];
                        i13 = 1;
                    } else {
                        length = bArr2.length;
                        bArr = new byte[length];
                        i13 = 0;
                    }
                    j2 = -4629929882874451924L;
                    while (i13 < length) {
                        $11 = ($10 + 115) % 128;
                        Object[] objArr3 = {Integer.valueOf(bArr2[i13])};
                        Object objE2 = e.e(-1408393621);
                        if (objE2 == null) {
                            byte b5 = (byte) i16;
                            byte b10 = (byte) (b5 - 3);
                            objE2 = e.a(1348 - (KeyEvent.getMaxKeyCode() >> 16), 19 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i15), (char) (40574 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i15)), 174696306, false, $$c(b5, b10, b10), new Class[]{cls});
                        }
                        bArr[i13] = ((Byte) ((Method) objE2).invoke(null, objArr3)).byteValue();
                        i13++;
                        i14 = i14;
                        i15 = i15;
                        i16 = i16;
                    }
                    bArr2 = bArr;
                } else {
                    j2 = -4629929882874451924L;
                }
                i5 = i14;
                int i18 = i15;
                i10 = i16;
                if (bArr2 != null) {
                    byte[] bArr3 = a;
                    Object[] objArr4 = new Object[2];
                    objArr4[i5] = Integer.valueOf(b);
                    objArr4[i18] = Integer.valueOf(i);
                    Object objE3 = e.e(1036609180);
                    if (objE3 == null) {
                        int iResolveSize = 1142 - View.resolveSize(i18, i18);
                        int doubleTapTimeout = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 19;
                        char cMakeMeasureSpec = (char) View.MeasureSpec.makeMeasureSpec(i18, i18);
                        byte b11 = (byte) ($$b & 7);
                        byte b12 = (byte) (b11 - 2);
                        objE3 = e.a(iResolveSize, doubleTapTimeout, cMakeMeasureSpec, -1683136635, false, $$c(b11, b12, b12), new Class[]{cls, cls});
                    }
                    iIntValue = (byte) (((byte) (((long) bArr3[((Integer) ((Method) objE3).invoke(null, objArr4)).intValue()]) ^ j2)) + ((int) (((long) c) ^ j2)));
                } else {
                    iIntValue = (short) (((short) (((long) h[i + ((int) (((long) b) ^ j2))]) ^ j2)) + ((int) (((long) c) ^ j2)));
                }
            } else {
                i5 = 1;
                i10 = 3;
                j2 = -4629929882874451924L;
            }
            if (iIntValue > 0) {
                $10 = ($11 + 33) % 128;
                lVar.c = ((i + iIntValue) - 2) + ((int) (((long) b) ^ j2)) + i4;
                int i19 = e;
                Object[] objArr5 = new Object[4];
                objArr5[i10] = sb;
                objArr5[2] = Integer.valueOf(i19);
                objArr5[i5] = Integer.valueOf(i2);
                objArr5[0] = lVar;
                Object objE4 = e.e(-1850415226);
                if (objE4 == null) {
                    byte b13 = (byte) 0;
                    byte b14 = b13;
                    objE4 = e.a((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 2158, Color.alpha(0) + 20, (char) (((Process.getThreadPriority(0) + 20) >> 6) + 9700), 936435359, false, $$c(b13, b14, b14), new Class[]{Object.class, cls, cls, Object.class});
                }
                ((StringBuilder) ((Method) objE4).invoke(null, objArr5)).append(lVar.b);
                lVar.a = lVar.b;
                byte[] bArr4 = a;
                if (bArr4 != null) {
                    $11 = ($10 + 63) % 128;
                    int length2 = bArr4.length;
                    byte[] bArr5 = new byte[length2];
                    for (int i20 = 0; i20 < length2; i20++) {
                        bArr5[i20] = (byte) (((long) bArr4[i20]) ^ j2);
                    }
                    bArr4 = bArr5;
                }
                if (bArr4 != null) {
                    i12 = i5;
                    i11 = i12;
                } else {
                    i11 = i5;
                    i12 = 0;
                }
                while (true) {
                    lVar.e = i11;
                    if (lVar.e >= iIntValue) {
                        break;
                    }
                    if (i12 != 0) {
                        $11 = ($10 + 41) % 128;
                        byte[] bArr6 = a;
                        int i21 = lVar.c;
                        lVar.c = i21 - 1;
                        lVar.b = (char) (lVar.a + (((byte) (((byte) (((long) bArr6[i21]) ^ j2)) + s)) ^ b2));
                    } else {
                        short[] sArr = h;
                        int i22 = lVar.c;
                        lVar.c = i22 - 1;
                        lVar.b = (char) (lVar.a + (((short) (((short) (((long) sArr[i22]) ^ j2)) + s)) ^ b2));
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

    @Override // com.assaabloy.seos.access.commands.Command
    public ApduCommand createCommand(SelectionResult selectionResult) {
        WritableSeosObject writableSeosObject = this.seosObject;
        if (writableSeosObject instanceof AdfAware) {
            ((AdfAware) writableSeosObject).writtenTo(selectionResult.selectedAdf(), selectionResult.diversifier(), selectionResult.encryptionAlgorithm(), selectionResult.hashAlgorithm(), 5);
            f = (j + 57) % 128;
        }
        ApduCommand apduCommandPutDataCommand = SeosApduFactory.putDataCommand();
        apduCommandPutDataCommand.setData(this.seosObject.tlvEncode());
        int i = j + 115;
        f = i % 128;
        if (i % 2 == 0) {
            return apduCommandPutDataCommand;
        }
        throw null;
    }

    @Override // com.assaabloy.seos.access.commands.KekProtected
    public void protect(SymmetricKeyPair symmetricKeyPair) {
        int i = j + 85;
        f = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
        WritableSeosObject writableSeosObject = this.seosObject;
        if (writableSeosObject instanceof KeysetObject) {
            ((KeysetObject) writableSeosObject).protectWithKek(symmetricKeyPair);
        }
        int i2 = j + 25;
        f = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 54 / 0;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Put Data {tag=");
        sb.append(this.seosObject.seosTag().toHexString());
        sb.append('}');
        String string = sb.toString();
        f = (j + 23) % 128;
        return string;
    }
}
