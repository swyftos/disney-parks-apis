package com.assaabloy.seos.access.crypto;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PointF;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.seos.access.internal.util.FluentOutputStream;
import com.assaabloy.seos.access.internal.util.HexUtils;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.j;
import com.e.b.k;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.Random;
import org.bouncycastle.asn1.sec.SECNamedCurves;
import org.bouncycastle.asn1.x9.X9ECParameters;
import org.bouncycastle.crypto.digests.SHA256Digest;
import org.bouncycastle.crypto.params.ECDomainParameters;
import org.bouncycastle.crypto.params.ECPublicKeyParameters;
import org.bouncycastle.crypto.signers.DSADigestSigner;
import org.bouncycastle.crypto.signers.ECDSASigner;
import org.bouncycastle.util.BigIntegers;

/* JADX INFO: loaded from: classes13.dex */
public class EccPublicKeyBc implements EccPublicKey {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static char a;
    private static char b;
    private static char c;
    private static char d;
    private static long e;
    private static int g;
    private static int i;
    private final ECPublicKeyParameters publicKey;

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(byte r6, int r7, int r8) {
        /*
            int r8 = r8 * 4
            int r8 = r8 + 4
            byte[] r0 = com.assaabloy.seos.access.crypto.EccPublicKeyBc.$$a
            int r7 = r7 + 65
            int r6 = r6 * 2
            int r1 = r6 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L16
            r7 = r6
            r3 = r0
            r4 = r2
            r0 = r8
            goto L2a
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r7
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r6) goto L24
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L24:
            r3 = r0[r8]
            r5 = r0
            r0 = r8
            r8 = r3
            r3 = r5
        L2a:
            int r8 = -r8
            int r7 = r7 + r8
            int r8 = r0 + 1
            r0 = r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.crypto.EccPublicKeyBc.$$c(byte, int, int):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        g = 0;
        i = 1;
        a = (char) 29934;
        d = (char) 20614;
        b = (char) 42299;
        c = (char) 64123;
        e = -7322421856422584130L;
    }

    public EccPublicKeyBc(byte[] bArr) {
        this.publicKey = composeEccPublicKey(bArr);
    }

    private static ECPublicKeyParameters composeEccPublicKey(byte[] bArr) {
        X9ECParameters byName = SECNamedCurves.getByName(EccKeyPair.CURVE);
        ECDomainParameters eCDomainParameters = new ECDomainParameters(byName.getCurve(), byName.getG(), byName.getN());
        ECPublicKeyParameters eCPublicKeyParameters = new ECPublicKeyParameters(eCDomainParameters.getCurve().decodePoint(bArr), new ECDomainParameters(eCDomainParameters.getCurve(), eCDomainParameters.getG(), eCDomainParameters.getN()));
        int i2 = i + 45;
        g = i2 % 128;
        if (i2 % 2 == 0) {
            return eCPublicKeyParameters;
        }
        throw null;
    }

    public static Object[] d(Context context, int i2, int i3) {
        int i4;
        char c2;
        if (context == null) {
            Object[] objArr = {new int[]{i2}, new int[]{i2}, null, new int[1]};
            int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
            int i5 = 1701428376 + (((~(312852998 | startElapsedRealtime)) | (-1040566444)) * (-964)) + (((~((~startElapsedRealtime) | 312852998)) | (-1051052720)) * (-964));
            int i10 = i5 * (-574);
            int i11 = (i10 << 1) - i10;
            int i12 = ~i2;
            int i13 = ~i5;
            int i14 = i11 + ((~((i13 & i2) | (i13 ^ i2))) * 1150);
            int i15 = ~i5;
            int i16 = ~((i15 & i2) | (i15 ^ i2));
            int i17 = ~((i5 & i12) | (i12 ^ i5));
            int i18 = i14 + (((i16 & i17) | (i16 ^ i17)) * (-575));
            int i19 = ~(i2 | ((-1) ^ i2));
            int i20 = ~i12;
            int i21 = -(-(((i19 & i20) | (i19 ^ i20)) * 575));
            int i22 = (i18 & i21) + (i21 | i18);
            int startUptimeMillis = (int) Process.getStartUptimeMillis();
            int i23 = i22 * (-381);
            int i24 = i3 * 192;
            int i25 = (i23 & i24) + (i23 | i24);
            int i26 = (~i22) * (-191);
            int i27 = (i25 ^ i26) + ((i26 & i25) << 1);
            int i28 = ~((i3 ^ startUptimeMillis) | (i3 & startUptimeMillis));
            int i29 = i27 + (((i28 & i22) | (i22 ^ i28)) * 191);
            int i30 = ~((~i22) | i3);
            int i31 = ~((~startUptimeMillis) | i3);
            int i32 = i29 + (((i31 & i30) | (i30 ^ i31)) * 191);
            int i33 = i32 << 13;
            int i34 = (i33 & (~i32)) | ((~i33) & i32);
            int i35 = i34 >>> 17;
            int i36 = (i34 | i35) & (~(i34 & i35));
            int i37 = i36 << 5;
            ((int[]) objArr[3])[0] = ((~i36) & i37) | ((~i37) & i36);
            return objArr;
        }
        try {
            int iIndexOf = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0);
            int i38 = (iIndexOf * (-743)) - 28977;
            int i39 = ~((iIndexOf ^ 39) | (iIndexOf & 39));
            i4 = -1;
            int i40 = ~((iIndexOf ^ i2) | (iIndexOf & i2));
            int i41 = -(-(((i39 ^ i40) | (i40 & i39) | (~((i2 ^ 39) | (i2 & 39)))) * (-744)));
            int i42 = (i38 ^ i41) + ((i41 & i38) << 1);
            int i43 = ~i2;
            int i44 = ~iIndexOf;
            int i45 = ~((i44 ^ (-40)) | (i44 & (-40)));
            int i46 = -(-(((i43 ^ i45) | (i45 & i43)) * 744));
            int i47 = ((i42 | i46) << 1) - (i46 ^ i42);
            int i48 = iIndexOf | 39;
            int i49 = -(-(((i48 & i2) | (i48 ^ i2)) * 744));
            int i50 = (i47 ^ i49) + ((i47 & i49) << 1);
            try {
                Object[] objArr2 = new Object[1];
                f("眀렁✭宺ᏻ轱ん갠ᇄ續弆\ue20f藀\uef80ዌ匴稊쫘闬猽舙种吾\ude8e䍬\uf010⛖䩏救옖弆\ue20f壀髐䉩袩劺䠢", i50, objArr2);
                Object[] objArr3 = (Object[]) Array.newInstance(Class.forName((String) objArr2[0]), 2);
                c2 = 3;
                try {
                    Object[] objArr4 = new Object[1];
                    h("在愆㬐\uf543辉妠Ꮛⷱ\ue61a뀴䨕Ү\udeaa\ue8ceꋴ笁㕷콷餠厳涹⟐\uf01b訡䑊Ṥ⣉\ue299벂盉༢", 13859 - Color.alpha(0), objArr4);
                    try {
                        Object[] objArr5 = {(String) objArr4[0]};
                        int i51 = -(SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1));
                        int i52 = ((i51 | 39) << 1) - (i51 ^ 39);
                        Object[] objArr6 = new Object[1];
                        f("眀렁✭宺ᏻ轱ん갠ᇄ續弆\ue20f藀\uef80ዌ匴稊쫘闬猽舙种吾\ude8e䍬\uf010⛖䩏救옖弆\ue20f壀髐䉩袩劺䠢", i52, objArr6);
                        objArr3[0] = Class.forName((String) objArr6[0]).getDeclaredConstructor(String.class).newInstance(objArr5);
                        int i53 = -ExpandableListView.getPackedPositionType(0L);
                        int iNextInt = new Random().nextInt();
                        int i54 = ~((~i53) | (-32));
                        int i55 = ~((-32) | (~iNextInt));
                        int i56 = (i54 ^ i55) | (i55 & i54);
                        int i57 = (i53 ^ 31) | (i53 & 31);
                        int i58 = ~((i57 ^ iNextInt) | (i57 & iNextInt));
                        int i59 = (((((i53 * 253) + 7843) - (~(((i56 ^ i58) | (i56 & i58)) * (-252)))) - 1) - (~(i57 * (-252)))) - 1;
                        int i60 = ~iNextInt;
                        int i61 = ((-32) & i60) | ((-32) ^ i60);
                        int i62 = ~((i61 & i53) | (i61 ^ i53));
                        int i63 = ((i62 & i58) | (i62 ^ i58)) * 252;
                        int i64 = (i59 & i63) + (i59 | i63);
                        Object[] objArr7 = new Object[1];
                        f("㧫\ufdd0⻋\ue1d1诞볨\uf037署ꀉ峕聿헜罰ꓕ⫇獴橈냅䌫쮜㊙ꗸ\ue402쳓ː圤祇㨥갲⟳苤儴", i64, objArr7);
                        try {
                            Object[] objArr8 = {(String) objArr7[0]};
                            int i65 = -(ViewConfiguration.getScrollBarFadeDuration() >> 16);
                            int priority = Thread.currentThread().getPriority();
                            int i66 = i65 * 868;
                            int i67 = ((i66 | 32984) << 1) - (i66 ^ 32984);
                            int i68 = ~i65;
                            int i69 = ~priority;
                            int i70 = ~((i68 ^ i69) | (i68 & i69));
                            int i71 = ~(((-39) ^ i69) | ((-39) & i69));
                            int i72 = -(-(((i70 ^ i71) | (i71 & i70)) * (-867)));
                            int i73 = (i67 & i72) + (i72 | i67);
                            int i74 = ~i65;
                            int i75 = ~((i74 ^ (-39)) | (i74 & (-39)));
                            int i76 = ~((i68 ^ priority) | (i68 & priority));
                            int i77 = i73 + (((i75 ^ i76) | (i76 & i75) | (~(((-39) ^ priority) | ((-39) & priority)))) * (-1734));
                            int i78 = (i68 ^ (-39)) | (i68 & (-39));
                            int i79 = ((-39) & i65) | ((-39) ^ i65);
                            int i80 = -(-(((~((i78 & i69) | (i78 ^ i69))) | (~(i74 | 38 | priority)) | (~((i79 & priority) | (i79 ^ priority)))) * 867));
                            Object[] objArr9 = new Object[1];
                            f("眀렁✭宺ᏻ轱ん갠ᇄ續弆\ue20f藀\uef80ዌ匴稊쫘闬猽舙种吾\ude8e䍬\uf010⛖䩏救옖弆\ue20f壀髐䉩袩劺䠢", (i77 ^ i80) + ((i80 & i77) << 1), objArr9);
                            objArr3[1] = Class.forName((String) objArr9[0]).getDeclaredConstructor(String.class).newInstance(objArr8);
                            try {
                                int i81 = -(-(ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)));
                                int i82 = ((i81 | 22) << 1) - (i81 ^ 22);
                                Object[] objArr10 = new Object[1];
                                f("陎튝㊙ꗸ\ue402쳓\uf8da珙묘\udcdeᵽႽꓸ\udd9d鮎錼㈺歭ᵽႽ滪쟘ᚓ쏡", i82, objArr10);
                                Class<?> cls = Class.forName((String) objArr10[0]);
                                Object[] objArr11 = new Object[1];
                                f("픖\u1cfbꉔ咈齲ﻳ竽蚅픖\u1cfb\uf776䔐\ud9e4ퟌ픖\u1cfb焇푋", 17 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), objArr11);
                                Object objInvoke = cls.getMethod((String) objArr11[0], null).invoke(context, null);
                                try {
                                    int i83 = (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1));
                                    int i84 = i83 * (-244);
                                    int i85 = (i84 ^ 5412) + ((i84 & 5412) << 1);
                                    int i86 = ~(((-23) ^ i43) | ((-23) & i43));
                                    int i87 = ~(((-23) ^ i83) | ((-23) & i83));
                                    int i88 = ((i86 & i87) | (i86 ^ i87)) * (-245);
                                    int i89 = (i85 & i88) + (i85 | i88);
                                    int i90 = -(-((~(((-23) & i2) | ((-23) ^ i2))) * (-245)));
                                    int i91 = ((i89 | i90) << 1) - (i90 ^ i89);
                                    int i92 = -(-((i83 | (~(((-23) & i2) | ((-23) ^ i2)))) * 245));
                                    int i93 = (i91 & i92) + (i92 | i91);
                                    Object[] objArr12 = new Object[1];
                                    f("陎튝㊙ꗸ\ue402쳓\uf8da珙묘\udcdeᵽႽꓸ\udd9d鮎錼㈺歭ᵽႽ滪쟘ᚓ쏡", i93, objArr12);
                                    Class<?> cls2 = Class.forName((String) objArr12[0]);
                                    Object[] objArr13 = new Object[1];
                                    h("圌揿㻽짨蓎徽檦▝\uf084護䙏ᅑⱊ\ue733", 13553 - View.MeasureSpec.getSize(0), objArr13);
                                    try {
                                        Object[] objArr14 = {cls2.getMethod((String) objArr13[0], null).invoke(context, null), 64};
                                        int i94 = -(-(PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)));
                                        int i95 = (i94 ^ 34369) + ((i94 & 34369) << 1);
                                        Object[] objArr15 = new Object[1];
                                        h("圊텄宍엚一졇犉ﲂ攀\uef4d榏鏔ᰂ虈\u0091誊㌋뵗⟗ꇨ⨞呝\ude96壝섔䭗\uf5bc翑\uf819扗\uec92ᛑ鼹", i95, objArr15);
                                        Class<?> cls3 = Class.forName((String) objArr15[0]);
                                        Object[] objArr16 = new Object[1];
                                        f("픖\u1cfbꉔ咈齲ﻳ竽蚅픖\u1cfb骅轌\ue213\ue299", 14 - KeyEvent.getDeadChar(0, 0), objArr16);
                                        Object objInvoke2 = cls3.getMethod((String) objArr16[0], String.class, Integer.TYPE).invoke(objInvoke, objArr14);
                                        int i96 = -View.combineMeasuredStates(0, 0);
                                        int i97 = (i96 ^ 30) + ((i96 & 30) << 1);
                                        Object[] objArr17 = new Object[1];
                                        f("陎튝㊙ꗸ\ue402쳓\uf8da珙묘\udcdeᵽႽꓸ\udd9d鮎錼所茊茢쉨齲ﻳ竽蚅픖\u1cfb骅轌\ue213\ue299", i97, objArr17);
                                        Class<?> cls4 = Class.forName((String) objArr17[0]);
                                        int i98 = -(ViewConfiguration.getEdgeSlop() >> 16);
                                        int iActiveCount = Thread.activeCount();
                                        int i99 = (i98 * (-419)) + 11151869;
                                        int i100 = (~((iActiveCount ^ 26489) | (iActiveCount & 26489))) * 420;
                                        int i101 = (i99 & i100) + (i99 | i100);
                                        int i102 = ~i98;
                                        int i103 = -(-(((i102 & 26489) | (i102 ^ 26489)) * (-420)));
                                        int i104 = (i101 & i103) + (i103 | i101);
                                        int i105 = ~i98;
                                        int i106 = ~((i105 & (-26490)) | (i105 ^ (-26490)));
                                        int i107 = ~iActiveCount;
                                        int i108 = ~((i107 & 26489) | (i107 ^ 26489));
                                        int i109 = -(-(((i106 & i108) | (i106 ^ i108)) * 420));
                                        int i110 = (i104 ^ i109) + ((i109 & i104) << 1);
                                        Object[] objArr18 = new Object[1];
                                        h("團ほ駾慮쫮剂㯈荖泆\uf459", i110, objArr18);
                                        Object[] objArr19 = (Object[]) cls4.getField((String) objArr18[0]).get(objInvoke2);
                                        int length = objArr19.length;
                                        int i111 = 0;
                                        while (i111 < length) {
                                            Object obj = objArr19[i111];
                                            int deadChar = KeyEvent.getDeadChar(0, 0);
                                            int i112 = deadChar * (-574);
                                            int i113 = ((i112 | (-14925722)) << 1) - (i112 ^ (-14925722));
                                            int i114 = ~deadChar;
                                            int i115 = ((~((i114 ^ i43) | (i114 & i43))) | (~(((-26004) ^ i2) | ((-26004) & i2)))) * 1150;
                                            int i116 = (i113 & i115) + (i115 | i113);
                                            int i117 = ~((-26004) | i2);
                                            int i118 = ~i2;
                                            int i119 = ~(i118 | 26003);
                                            int i120 = -(-(((i117 ^ i119) | (i119 & i117)) * (-575)));
                                            int i121 = ((((i116 | i120) << 1) - (i120 ^ i116)) - (~(((~((i114 ^ i2) | (i114 & i2))) | (~(i118 | deadChar))) * 575))) - 1;
                                            Object[] objArr20 = new Object[1];
                                            h("圳㋖鱸柢섞", i121, objArr20);
                                            try {
                                                Object[] objArr21 = {(String) objArr20[0]};
                                                int i122 = -(SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1));
                                                int elapsedCpuTime = (int) Process.getElapsedCpuTime();
                                                int i123 = i122 * (-433);
                                                int i124 = (i123 ^ (-8208)) + ((i123 & (-8208)) << 1);
                                                Object[] objArr22 = objArr19;
                                                int i125 = ~((~elapsedCpuTime) | (~i122));
                                                int i126 = ~((-39) | elapsedCpuTime);
                                                int i127 = ((i125 ^ i126) | (i125 & i126)) * 217;
                                                int i128 = ((i124 | i127) << 1) - (i127 ^ i124);
                                                int i129 = ~i122;
                                                int i130 = ((~((i129 ^ elapsedCpuTime) | (i129 & elapsedCpuTime))) | (~((i129 ^ (-39)) | (i129 & (-39))))) * 217;
                                                int i131 = ((i128 | i130) << 1) - (i130 ^ i128);
                                                int i132 = ~elapsedCpuTime;
                                                int i133 = (i131 - (~(-(-(((~(((-39) & i132) | ((-39) ^ i132))) | i122) * 217))))) - 1;
                                                Object[] objArr23 = new Object[1];
                                                f("眀렁✭宺ꘃ霸羇藛௱\uece3\uf7a2빷ⵋ⚧蝻읫↑휢Σ䭜굦䣜㲕嗬긆┞爦⻬兴\u0de2蠃聻瓧Ἐ춓䫵윺쟶", i133, objArr23);
                                                Class<?> cls5 = Class.forName((String) objArr23[0]);
                                                int i134 = -KeyEvent.getDeadChar(0, 0);
                                                int i135 = (int) Runtime.getRuntime().totalMemory();
                                                int i136 = i134 * (-947);
                                                int i137 = (i136 & 28497521) + (i136 | 28497521);
                                                int i138 = ~i134;
                                                int i139 = ~(((-30030) ^ i135) | ((-30030) & i135));
                                                int i140 = ((i138 ^ i139) | (i139 & i138)) * (-948);
                                                int i141 = ((((i137 | i140) << 1) - (i137 ^ i140)) - (~(-(-((~((~i135) | (i138 | (-30030)))) * (-948)))))) - 1;
                                                int i142 = (i134 | (-30030)) * 948;
                                                int i143 = (i141 & i142) + (i141 | i142);
                                                Object[] objArr24 = new Object[1];
                                                h("圌≃붅ࣅ舱ᶙ\ue8d1我ﵭ䢽숌", i143, objArr24);
                                                Object objInvoke3 = cls5.getMethod((String) objArr24[0], String.class).invoke(null, objArr21);
                                                try {
                                                    int keyRepeatDelay = ViewConfiguration.getKeyRepeatDelay() >> 16;
                                                    int iMyTid = Process.myTid();
                                                    int i144 = keyRepeatDelay * (-518);
                                                    int i145 = (i144 ^ (-14504)) + ((i144 & (-14504)) << 1);
                                                    int i146 = ~keyRepeatDelay;
                                                    int i147 = length;
                                                    int i148 = ~iMyTid;
                                                    int i149 = ~((i146 ^ i148) | (i148 & i146));
                                                    int i150 = ((i149 ^ 28) | (i149 & 28)) * 519;
                                                    int i151 = (i145 & i150) + (i150 | i145);
                                                    int i152 = ~((~iMyTid) | i146 | 28);
                                                    int i153 = ~((keyRepeatDelay ^ 28) | (keyRepeatDelay & 28) | iMyTid);
                                                    int i154 = ((i151 - (~(-(-(((i152 & i153) | (i152 ^ i153)) * (-519)))))) - 1) + ((keyRepeatDelay | (~(iMyTid | 28))) * 519);
                                                    Object[] objArr25 = new Object[1];
                                                    f("陎튝㊙ꗸ\ue402쳓\uf8da珙묘\udcdeᵽႽꓸ\udd9d鮎錼所茊맄㈼菵\uf33d\ud9e4ퟌ묩剖麫ఀ", i154, objArr25);
                                                    Class<?> cls6 = Class.forName((String) objArr25[0]);
                                                    Object[] objArr26 = new Object[1];
                                                    h("土\ue3c3㺧䥇萃탭殀Ꙩ\uf121\u0df5壔", 46278 - (~(-(TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)))), objArr26);
                                                    try {
                                                        Object[] objArr27 = {new ByteArrayInputStream((byte[]) cls6.getMethod((String) objArr26[0], null).invoke(obj, null))};
                                                        Object[] objArr28 = new Object[1];
                                                        f("眀렁✭宺ꘃ霸羇藛௱\uece3\uf7a2빷ⵋ⚧蝻읫↑휢Σ䭜굦䣜㲕嗬긆┞爦⻬兴\u0de2蠃聻瓧Ἐ춓䫵윺쟶", 35 - (~(-Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING))), objArr28);
                                                        Class<?> cls7 = Class.forName((String) objArr28[0]);
                                                        int i155 = -(TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                                                        int i156 = i155 * 483;
                                                        int i157 = (i156 & 4598) + (i156 | 4598);
                                                        int i158 = ~i155;
                                                        int i159 = ~((i158 ^ (-20)) | (i158 & (-20)));
                                                        int i160 = ~((i158 ^ i118) | (i158 & i118));
                                                        int i161 = -(-(((i159 ^ i160) | (i160 & i159)) * (-241)));
                                                        int i162 = (((i157 ^ i161) + ((i161 & i157) << 1)) - (~((i155 | 19) * (-482)))) - 1;
                                                        int i163 = ~(((-20) & i155) | ((-20) ^ i155));
                                                        int i164 = (~i155) | i118;
                                                        int i165 = -(-(((~((i164 & 19) | (i164 ^ 19))) | i163) * 241));
                                                        int i166 = ((i162 | i165) << 1) - (i165 ^ i162);
                                                        Object[] objArr29 = new Object[1];
                                                        f("픖\u1cfb梀ꪜ툧♟兴\u0de2◭\ude07↑휢\uf2f3\uef05瘺䰻람酼Ꙑ셀", i166, objArr29);
                                                        Object objInvoke4 = cls7.getMethod((String) objArr29[0], InputStream.class).invoke(objInvoke3, objArr27);
                                                        for (int i167 = 0; i167 < 2; i167 = ((i167 | 1) << 1) - (i167 ^ 1)) {
                                                            Object obj2 = objArr3[i167];
                                                            try {
                                                                int iArgb = Color.argb(0, 0, 0, 0);
                                                                int i168 = (iArgb ^ 32603) + ((iArgb & 32603) << 1);
                                                                Object[] objArr30 = new Object[1];
                                                                h("圁⡑ꦫ⤛ꨩ⯟ꬬⱵ귆\u2d2a꺌⿶꽖⃚ꇲ⅛ꊩ∔ꌣ⓲ꑂ┬Ꚁ★Ꞇ㣺렡㦛뫹㩍뮢㬏뱿㶵", i168, objArr30);
                                                                Class<?> cls8 = Class.forName((String) objArr30[0]);
                                                                int i169 = -TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
                                                                int i170 = (i169 ^ 22) + ((i169 & 22) << 1);
                                                                Object[] objArr31 = new Object[1];
                                                                f("픖\u1cfbᜩ䫭莫儨\ued9f䯃瓧Ἐ턠ኴ吾\ude8e뭺퍎ᅓ鲓蜛㛃⽦︔哱싌", i170, objArr31);
                                                                if (obj2.equals(cls8.getMethod((String) objArr31[0], null).invoke(objInvoke4, null))) {
                                                                    Object[] objArr32 = {new int[]{i2}, new int[]{(~(i2 & 1)) & (i2 | 1)}, null, new int[1]};
                                                                    int elapsedCpuTime2 = (int) Process.getElapsedCpuTime();
                                                                    int i171 = (((~((~elapsedCpuTime2) | 883629567)) * 130) - 458962848) + (((~(elapsedCpuTime2 | 883629567)) | 726178) * 130);
                                                                    int i172 = (((i171 | 16) << 1) - (i171 ^ 16)) + i3;
                                                                    int i173 = i172 << 13;
                                                                    int i174 = (i172 | i173) & (~(i172 & i173));
                                                                    int i175 = i174 >>> 17;
                                                                    int i176 = (i174 | i175) & (~(i174 & i175));
                                                                    int i177 = i176 << 5;
                                                                    ((int[]) objArr32[3])[0] = (i176 | i177) & (~(i176 & i177));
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
                                                        i111++;
                                                        objArr19 = objArr22;
                                                        length = i147;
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
        } catch (Throwable unused3) {
            i4 = -1;
        }
        Object[] objArr33 = new Object[4];
        objArr33[0] = new int[]{i2};
        objArr33[1] = new int[]{i2};
        objArr33[c2] = new int[1];
        objArr33[2] = null;
        int i178 = ~i2;
        int i179 = 1448680340 + (((~(719322788 | i178)) | 8390656) * 220) + (((~(i178 | 176753664)) | 550959780) * (-440)) + ((i2 | 719322788) * 220);
        int startElapsedRealtime2 = (int) Process.getStartElapsedRealtime();
        int i180 = -(-(i179 * (-163)));
        int i181 = ~startElapsedRealtime2;
        int i182 = -(-((~((i181 ^ i179) | (i181 & i179))) * (-328)));
        int i183 = ((((i180 | i182) << 1) - (i180 ^ i182)) - (~(-(-(startElapsedRealtime2 * 164))))) - 1;
        int i184 = ~i179;
        int i185 = ~(i184 | (i4 ^ i184));
        int i186 = ~i179;
        int i187 = -(-(((~((startElapsedRealtime2 & i186) | (i186 ^ startElapsedRealtime2))) | i185 | (~((i181 ^ i179) | (i181 & i179)))) * 164));
        int i188 = (i183 & i187) + (i187 | i183);
        int iMyTid2 = Process.myTid();
        int i189 = i188 * 624;
        int i190 = i3 * (-622);
        int i191 = (i189 & i190) + (i189 | i190);
        int i192 = ~i3;
        int i193 = i192 | i188;
        int i194 = (i191 - (~(-(-((~((i193 & iMyTid2) | (i193 ^ iMyTid2))) * 623))))) - 1;
        int i195 = ~iMyTid2;
        int i196 = ~i188;
        int i197 = -(-(((~((i3 & i196) | (i196 ^ i3))) | i195) * (-623)));
        int i198 = (i194 ^ i197) + ((i197 & i194) << 1);
        int i199 = (~((i192 ^ i188) | (i192 & i188))) | (~((i192 & iMyTid2) | (i192 ^ iMyTid2)));
        int i200 = ~((iMyTid2 & i188) | (i188 ^ iMyTid2));
        int i201 = -(-(((i200 & i199) | (i199 ^ i200)) * 623));
        int i202 = (i198 & i201) + (i201 | i198);
        int i203 = i202 << 13;
        int i204 = (i203 & (~i202)) | ((~i203) & i202);
        int i205 = i204 ^ (i204 >>> 17);
        int i206 = i205 << 5;
        ((int[]) objArr33[c2])[0] = (i205 | i206) & (~(i205 & i206));
        return objArr33;
    }

    private static void f(String str, int i2, Object[] objArr) throws Throwable {
        char[] charArray;
        int i3 = $11;
        $10 = (i3 + 105) % 128;
        if (str != null) {
            $10 = (i3 + 93) % 128;
            charArray = str.toCharArray();
            $10 = ($11 + 11) % 128;
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        k kVar = new k();
        char[] cArr2 = new char[cArr.length];
        int i4 = 0;
        kVar.c = 0;
        int i5 = 2;
        char[] cArr3 = new char[2];
        while (true) {
            int i10 = kVar.c;
            if (i10 >= cArr.length) {
                break;
            }
            cArr3[i4] = cArr[i10];
            char c2 = 1;
            cArr3[1] = cArr[i10 + 1];
            int i11 = 58224;
            int i12 = i4;
            while (i12 < 16) {
                $11 = ($10 + 49) % 128;
                char c3 = cArr3[c2];
                char c4 = cArr3[i4];
                char c5 = c2;
                int i13 = (c4 + i11) ^ ((c4 << 4) + ((char) (((long) b) ^ (-6802317001536085062L))));
                int i14 = c4 >>> 5;
                try {
                    Object[] objArr2 = new Object[4];
                    objArr2[3] = Integer.valueOf(c);
                    objArr2[i5] = Integer.valueOf(i14);
                    objArr2[c5] = Integer.valueOf(i13);
                    objArr2[i4] = Integer.valueOf(c3);
                    Object objE = e.e(477003056);
                    Class cls = Integer.TYPE;
                    if (objE == null) {
                        int fadingEdgeLength = (ViewConfiguration.getFadingEdgeLength() >> 16) + 2001;
                        int gidForName = Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 20;
                        char longPressTimeout = (char) ((ViewConfiguration.getLongPressTimeout() >> 16) + 36921);
                        byte b2 = $$a[i5];
                        byte b3 = b2;
                        objE = e.a(fadingEdgeLength, gidForName, longPressTimeout, -1173732311, false, $$c(b3, (byte) (b3 | 49), b2), new Class[]{cls, cls, cls, cls});
                    }
                    char cCharValue = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    cArr3[c5] = cCharValue;
                    char c10 = cArr3[i4];
                    int i15 = (cCharValue + i11) ^ ((cCharValue << 4) + ((char) (((long) a) ^ (-6802317001536085062L))));
                    int i16 = cCharValue >>> 5;
                    Object[] objArr3 = new Object[4];
                    objArr3[3] = Integer.valueOf(d);
                    objArr3[i5] = Integer.valueOf(i16);
                    objArr3[c5] = Integer.valueOf(i15);
                    objArr3[i4] = Integer.valueOf(c10);
                    Object objE2 = e.e(477003056);
                    if (objE2 == null) {
                        int i17 = i4;
                        int absoluteGravity = 2001 - Gravity.getAbsoluteGravity(i17, i17);
                        int iCombineMeasuredStates = 19 - View.combineMeasuredStates(i17, i17);
                        char packedPositionGroup = (char) (36921 - ExpandableListView.getPackedPositionGroup(0L));
                        byte b4 = $$a[i5];
                        byte b5 = b4;
                        objE2 = e.a(absoluteGravity, iCombineMeasuredStates, packedPositionGroup, -1173732311, false, $$c(b5, (byte) (b5 | 49), b4), new Class[]{cls, cls, cls, cls});
                    }
                    cArr3[0] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                    i11 -= 40503;
                    i12++;
                    c2 = c5;
                    i5 = i5;
                    i4 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            int i18 = i5;
            char c11 = c2;
            int i19 = kVar.c;
            cArr2[i19] = cArr3[0];
            cArr2[i19 + 1] = cArr3[c11];
            Object[] objArr4 = new Object[i18];
            objArr4[c11] = kVar;
            objArr4[0] = kVar;
            Object objE3 = e.e(-295223994);
            if (objE3 == null) {
                objE3 = e.a(873 - View.MeasureSpec.getSize(0), 16 - View.getDefaultSize(0, 0), (char) (ExpandableListView.getPackedPositionChild(0L) + 52122), 1208157279, false, "t", new Class[]{Object.class, Object.class});
            }
            ((Method) objE3).invoke(null, objArr4);
            i4 = 0;
            i5 = 2;
        }
        String str2 = new String(cArr2, 0, i2);
        int i20 = $11 + 73;
        $10 = i20 % 128;
        if (i20 % 2 != 0) {
            throw null;
        }
        objArr[0] = str2;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0257  */
    /* JADX WARN: Code duplicated, block: B:55:0x0258  */
    private static void h(String str, int i2, Object[] objArr) throws Throwable {
        Throwable cause;
        int i3;
        long j;
        char[] charArray = str != null ? str.toCharArray() : str;
        j jVar = new j();
        jVar.c = i2;
        int length = charArray.length;
        long[] jArr = new long[length];
        int i4 = 0;
        jVar.d = 0;
        while (true) {
            int i5 = jVar.d;
            if (i5 >= charArray.length) {
                break;
            }
            int i10 = $10 + 113;
            $11 = i10 % 128;
            int i11 = i10 % 2;
            Class cls = Integer.TYPE;
            if (i11 == 0) {
                char c2 = charArray[i5];
                try {
                    Object[] objArr2 = new Object[3];
                    objArr2[2] = jVar;
                    objArr2[1] = jVar;
                    objArr2[i4] = Integer.valueOf(c2);
                    Object objE = e.e(-1881854752);
                    if (objE == null) {
                        int iResolveSizeAndState = View.resolveSizeAndState(i4, i4, i4) + 1236;
                        int maxKeyCode = (KeyEvent.getMaxKeyCode() >> 16) + 19;
                        i3 = -1500649909;
                        char edgeSlop = (char) (ViewConfiguration.getEdgeSlop() >> 16);
                        byte b2 = $$a[2];
                        j = -7096014240360990763L;
                        byte b3 = b2;
                        objE = e.a(iResolveSizeAndState, maxKeyCode, edgeSlop, 699471353, false, $$c(b3, (byte) (b3 | 57), b2), new Class[]{cls, Object.class, Object.class});
                    } else {
                        i3 = -1500649909;
                        j = -7096014240360990763L;
                    }
                    jArr[i5] = ((Long) ((Method) objE).invoke(null, objArr2)).longValue() + (e & j);
                    Object[] objArr3 = new Object[2];
                    objArr3[1] = jVar;
                    objArr3[i4] = jVar;
                    Object objE2 = e.e(i3);
                    if (objE2 == null) {
                        int keyRepeatTimeout = 976 - (ViewConfiguration.getKeyRepeatTimeout() >> 16);
                        int i12 = (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 18;
                        char defaultSize = (char) (View.getDefaultSize(i4, i4) + 8784);
                        byte b4 = $$a[2];
                        byte b5 = b4;
                        objE2 = e.a(keyRepeatTimeout, i12, defaultSize, 15327058, false, $$c(b4, b5, b5), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE2).invoke(null, objArr3);
                } catch (Throwable th2) {
                    cause = th2.getCause();
                    if (cause != null) {
                        throw th2;
                    }
                    throw cause;
                }
            } else {
                char c3 = charArray[i5];
                Object[] objArr4 = new Object[3];
                objArr4[2] = jVar;
                objArr4[1] = jVar;
                objArr4[i4] = Integer.valueOf(c3);
                Object objE3 = e.e(-1881854752);
                if (objE3 == null) {
                    int i13 = 1237 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1));
                    int mode = 19 - View.MeasureSpec.getMode(i4);
                    char c4 = (char) (TypedValue.complexToFraction(i4, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(i4, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                    byte b10 = $$a[2];
                    byte b11 = b10;
                    objE3 = e.a(i13, mode, c4, 699471353, false, $$c(b11, (byte) (b11 | 57), b10), new Class[]{cls, Object.class, Object.class});
                }
                jArr[i5] = ((Long) ((Method) objE3).invoke(null, objArr4)).longValue() ^ (e ^ (-7096014240360990763L));
                Object[] objArr5 = new Object[2];
                objArr5[1] = jVar;
                objArr5[i4] = jVar;
                Object objE4 = e.e(-1500649909);
                if (objE4 == null) {
                    int i14 = i4;
                    int deadChar = 976 - KeyEvent.getDeadChar(i14, i14);
                    int maximumDrawingCacheSize = 19 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                    char fadingEdgeLength = (char) (8784 - (ViewConfiguration.getFadingEdgeLength() >> 16));
                    byte b12 = $$a[2];
                    byte b13 = b12;
                    objE4 = e.a(deadChar, maximumDrawingCacheSize, fadingEdgeLength, 15327058, false, $$c(b12, b13, b13), new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
                i4 = 0;
            }
            cause = th2.getCause();
            if (cause != null) {
                throw th2;
            }
            throw cause;
        }
        char[] cArr = new char[length];
        jVar.d = 0;
        while (true) {
            int i15 = jVar.d;
            if (i15 >= charArray.length) {
                objArr[0] = new String(cArr);
                return;
            }
            int i16 = $11 + 35;
            $10 = i16 % 128;
            if (i16 % 2 != 0) {
                cArr[i15] = (char) jArr[i15];
                Object[] objArr6 = {jVar, jVar};
                Object objE5 = e.e(-1500649909);
                if (objE5 == null) {
                    int scrollBarSize = 976 - (ViewConfiguration.getScrollBarSize() >> 8);
                    int capsMode = TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 19;
                    char absoluteGravity = (char) (Gravity.getAbsoluteGravity(0, 0) + 8784);
                    byte b14 = $$a[2];
                    byte b15 = b14;
                    objE5 = e.a(scrollBarSize, capsMode, absoluteGravity, 15327058, false, $$c(b14, b15, b15), new Class[]{Object.class, Object.class});
                }
                ((Method) objE5).invoke(null, objArr6);
                int i17 = 86 / 0;
            } else {
                cArr[i15] = (char) jArr[i15];
                Object[] objArr7 = {jVar, jVar};
                Object objE6 = e.e(-1500649909);
                if (objE6 == null) {
                    int i18 = 977 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1));
                    int size = View.MeasureSpec.getSize(0) + 19;
                    char defaultSize2 = (char) (8784 - View.getDefaultSize(0, 0));
                    byte b16 = $$a[2];
                    byte b17 = b16;
                    objE6 = e.a(i18, size, defaultSize2, 15327058, false, $$c(b16, b17, b17), new Class[]{Object.class, Object.class});
                }
                ((Method) objE6).invoke(null, objArr7);
            }
        }
    }

    static void init$0() {
        $$a = new byte[]{59, 78, 0, -43};
        $$b = 182;
    }

    @Override // com.assaabloy.seos.access.crypto.EccPublicKey
    public byte[] getQ() {
        i = (g + 71) % 128;
        byte[] encoded = this.publicKey.getQ().getEncoded(false);
        g = (i + 81) % 128;
        return encoded;
    }

    @Override // com.assaabloy.seos.access.crypto.EccPublicKey
    public byte[] getX() {
        int i2 = i + 115;
        g = i2 % 128;
        int i3 = i2 % 2;
        return BigIntegers.asUnsignedByteArray(i3 != 0 ? 39 : 32, this.publicKey.getQ().getAffineXCoord().toBigInteger());
    }

    @Override // com.assaabloy.seos.access.crypto.EccPublicKey
    public byte[] getY() {
        i = (g + 63) % 128;
        byte[] bArrAsUnsignedByteArray = BigIntegers.asUnsignedByteArray(32, this.publicKey.getQ().getAffineYCoord().toBigInteger());
        i = (g + 71) % 128;
        return bArrAsUnsignedByteArray;
    }

    @Override // com.assaabloy.seos.access.crypto.EccPublicKey
    public byte[] uncompressedPoint() {
        byte[] byteArray = new FluentOutputStream().write(HexUtils.toBytes("04")).write(getX()).write(getY()).toByteArray();
        int i2 = g + 109;
        i = i2 % 128;
        if (i2 % 2 != 0) {
            return byteArray;
        }
        throw null;
    }

    @Override // com.assaabloy.seos.access.crypto.EccPublicKey
    public void verify(byte[] bArr, EcdsaSignature ecdsaSignature) throws InvalidSignatureException {
        DSADigestSigner dSADigestSigner = new DSADigestSigner(new ECDSASigner(), new SHA256Digest());
        dSADigestSigner.init(false, this.publicKey);
        dSADigestSigner.update(bArr, 0, bArr.length);
        if (!dSADigestSigner.verifySignature(ecdsaSignature.encodeAsn1())) {
            throw new InvalidSignatureException("Failed to verify ECDSA signature");
        }
        int i2 = i + 65;
        g = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    public EccPublicKeyBc(ECPublicKeyParameters eCPublicKeyParameters) {
        this.publicKey = eCPublicKeyParameters;
    }
}
