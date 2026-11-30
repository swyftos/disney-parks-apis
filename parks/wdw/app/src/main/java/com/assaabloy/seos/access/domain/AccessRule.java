package com.assaabloy.seos.access.domain;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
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
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.seos.access.internal.util.DataValidator;
import com.assaabloy.seos.access.internal.util.FluentOutputStream;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.h;
import com.e.b.k;
import com.e.b.m;
import com.e.b.q;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: classes13.dex */
public final class AccessRule {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int a;
    private static long b;
    private static int c;
    private static char d;
    private static long e;
    private static int h;
    private final List<? extends Permission> permissions;
    private final SeosTag tag;

    /* JADX INFO: renamed from: com.assaabloy.seos.access.domain.AccessRule$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static char a;
        private static char b;
        private static char c;
        private static int d;
        private static char e;

        /* JADX WARN: Code duplicated, block: B:10:0x0028  */
        /* JADX WARN: Code duplicated, block: B:8:0x0022  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:11:0x002d). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0028
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(int r7, short r8, short r9) {
            /*
                int r9 = r9 * 2
                int r9 = r9 + 4
                int r8 = r8 * 3
                int r8 = r8 + 1
                byte[] r0 = com.assaabloy.seos.access.domain.AccessRule.AnonymousClass1.$$a
                int r7 = r7 * 2
                int r7 = r7 + 102
                byte[] r1 = new byte[r8]
                r2 = 0
                if (r0 != 0) goto L17
                r3 = r8
                r7 = r9
                r5 = r2
                goto L2d
            L17:
                r3 = r9
                r9 = r7
                r7 = r3
                r3 = r2
            L1b:
                byte r4 = (byte) r9
                int r5 = r3 + 1
                r1[r3] = r4
                if (r5 != r8) goto L28
                java.lang.String r7 = new java.lang.String
                r7.<init>(r1, r2)
                return r7
            L28:
                r3 = r0[r7]
                r6 = r9
                r9 = r7
                r7 = r6
            L2d:
                int r9 = r9 + 1
                int r7 = r7 + r3
                r3 = r9
                r9 = r7
                r7 = r3
                r3 = r5
                goto L1b
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.domain.AccessRule.AnonymousClass1.$$c(int, short, short):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            d = -2108220381;
            a = (char) 61922;
            e = (char) 38276;
            b = (char) 37002;
            c = (char) 55618;
        }

        public static Object[] d(Context context, int i, int i2) {
            char c2;
            int i3 = i;
            if (context == null) {
                Object[] objArr = {new int[]{i3}, new int[]{i3}, null, new int[1]};
                int iNextInt = new Random().nextInt();
                int i4 = ~iNextInt;
                int i5 = 1524941746 + (((~((-213056459) | i4)) | 135397962) * (-108)) + (((~(i4 | 940769903)) | (~((-940769904) | iNextInt)) | (-1018428400)) * 54) + ((iNextInt | (-1018428400)) * 54);
                int i10 = ~i5;
                int i11 = ~i10;
                int i12 = ~i3;
                int i13 = ~((i12 & i5) | (i12 ^ i5));
                int i14 = (i5 * 971) + (((i11 & i13) | (i11 ^ i13)) * (-970));
                int i15 = ~(i10 | ((-1) ^ i10));
                int i16 = ~i3;
                int i17 = -(-(((~((i16 & i5) | (i16 ^ i5))) | i15) * 970));
                int i18 = -(-(((i14 | i17) << 1) - (i17 ^ i14)));
                int i19 = (i2 ^ i18) + ((i2 & i18) << 1);
                int i20 = (i19 << 13) ^ i19;
                int i21 = i20 >>> 17;
                int i22 = (i20 | i21) & (~(i20 & i21));
                int i23 = i22 << 5;
                ((int[]) objArr[3])[0] = ((~i22) & i23) | ((~i23) & i22);
                return objArr;
            }
            try {
                int i24 = 37 - (~(-View.MeasureSpec.getSize(0)));
                int i25 = -(TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                int capsMode = TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                Object[] objArr2 = new Object[1];
                f("\u001eￓ\u0006\u001a\u0019\rￓ\u001dￚￕￕￓ�ￚￕￕ\ufff5\u0017\u000e\u0013\b\u000e\u0015\u0006\u0011\u000f\u0006\u001b\u0006\u001dￓ\u0018\n\b\u001a\u0017\u000e\u0019", i24, false, ((i25 | 25) << 1) - (i25 ^ 25), ((capsMode & 230) << 1) + (capsMode ^ 230), objArr2);
                Object[] objArr3 = (Object[]) Array.newInstance(Class.forName((String) objArr2[0]), 2);
                int iResolveOpacity = Drawable.resolveOpacity(0, 0);
                int i26 = (iResolveOpacity * (-574)) - 17794;
                int i27 = ~iResolveOpacity;
                int i28 = ~i3;
                int i29 = ~((i27 ^ i28) | (i27 & i28));
                c2 = 3;
                int i30 = ~((-32) | i3);
                int i31 = ((i29 ^ i30) | (i30 & i29)) * 1150;
                int i32 = (i26 & i31) + (i31 | i26);
                int i33 = ~(((-32) ^ i3) | ((-32) & i3));
                int i34 = ~((i28 ^ 31) | (i28 & 31));
                int i35 = ((i33 ^ i34) | (i33 & i34)) * (-575);
                int i36 = ((i32 | i35) << 1) - (i35 ^ i32);
                int i37 = ((~((i27 ^ i3) | (i27 & i3))) | (~((iResolveOpacity & i28) | (i28 ^ iResolveOpacity)))) * 575;
                int i38 = (i36 & i37) + (i37 | i36);
                try {
                    int i39 = (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1));
                    int i40 = -TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0);
                    int i41 = (i40 & 223) + (i40 | 223);
                    Object[] objArr4 = new Object[1];
                    f("\u0014\u000fￗ￮￨\u0000\ufffe￮\ufff9￨￬\u0019\u000f\u001d\u001a\u0014\u000fￋ\uffef\u0010\r \u0012ￗ\ufffa￨￬\u0019\u000f\u001d\u001a", i38, false, ((i39 | 6) << 1) - (i39 ^ 6), i41, objArr4);
                    try {
                        Object[] objArr5 = {(String) objArr4[0]};
                        int iResolveOpacity2 = Drawable.resolveOpacity(0, 0);
                        int i42 = iResolveOpacity2 * 141;
                        int i43 = (((i42 | (-10602)) << 1) - (i42 ^ (-10602))) + (((i3 ^ 38) | (i3 & 38)) * 140);
                        int i44 = ~iResolveOpacity2;
                        int i45 = ~((i44 ^ 38) | (i44 & 38));
                        int i46 = ~((i28 ^ 38) | (i28 & 38));
                        int i47 = -(-(((i45 ^ i46) | (i46 & i45)) * (-280)));
                        int i48 = (i43 ^ i47) + ((i47 & i43) << 1);
                        int i49 = ~(((-39) & iResolveOpacity2) | ((-39) ^ iResolveOpacity2));
                        int i50 = ~((i28 ^ iResolveOpacity2) | (i28 & iResolveOpacity2));
                        int i51 = (i49 ^ i50) | (i49 & i50);
                        int i52 = (~iResolveOpacity2) | 38;
                        int i53 = ~((i52 & i3) | (i52 ^ i3));
                        int i54 = i48 + (((i51 & i53) | (i51 ^ i53)) * 140);
                        int i55 = 25 - (~(-(-(ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)))));
                        int iIndexOf = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0);
                        int iMyTid = Process.myTid();
                        int i56 = iIndexOf * 569;
                        int i57 = (i56 ^ 131439) + ((i56 & 131439) << 1);
                        int i58 = ~iIndexOf;
                        int i59 = ~((i58 & (-232)) | (i58 ^ (-232)));
                        int i60 = ~iIndexOf;
                        int i61 = ~iMyTid;
                        int i62 = ~((i60 ^ i61) | (i60 & i61));
                        int i63 = (i59 ^ i62) | (i59 & i62);
                        int i64 = ~iMyTid;
                        int i65 = ~((-232) | i64);
                        int i66 = -(-(((i63 ^ i65) | (i63 & i65)) * (-1136)));
                        int i67 = (i57 ^ i66) + ((i57 & i66) << 1);
                        int i68 = ~((i58 ^ iMyTid) | (i58 & iMyTid));
                        int i69 = ~(((-232) ^ iMyTid) | ((-232) & iMyTid));
                        int i70 = (i67 - (~(-(-((((i68 ^ i69) | (i68 & i69)) | (~((i64 | iIndexOf) | 231))) * (-568)))))) - 1;
                        int i71 = (~((iIndexOf & i61) | (i61 ^ iIndexOf))) | (~((i61 ^ 231) | (i61 & 231)));
                        int i72 = (i58 ^ (-232)) | (i58 & (-232));
                        int i73 = ~((i72 & iMyTid) | (i72 ^ iMyTid));
                        int i74 = -(-(((i71 & i73) | (i71 ^ i73)) * 568));
                        Object[] objArr6 = new Object[1];
                        f("\u001eￓ\u0006\u001a\u0019\rￓ\u001dￚￕￕￓ�ￚￕￕ\ufff5\u0017\u000e\u0013\b\u000e\u0015\u0006\u0011\u000f\u0006\u001b\u0006\u001dￓ\u0018\n\b\u001a\u0017\u000e\u0019", i54, false, i55, (i70 & i74) + (i74 | i70), objArr6);
                        objArr3[0] = Class.forName((String) objArr6[0]).getDeclaredConstructor(String.class).newInstance(objArr5);
                        int iResolveSizeAndState = View.resolveSizeAndState(0, 0, 0);
                        int i75 = iResolveSizeAndState * (-661);
                        int i76 = (i75 ^ (-20491)) + ((i75 & (-20491)) << 1);
                        int i77 = ~iResolveSizeAndState;
                        int i78 = ~((i77 ^ (-32)) | (i77 & (-32)));
                        int i79 = ((i78 & i28) | (i28 ^ i78)) * 1324;
                        int i80 = (i76 ^ i79) + ((i76 & i79) << 1);
                        int i81 = ~((iResolveSizeAndState ^ i3) | (iResolveSizeAndState & i3));
                        int i82 = ~(i3 | 31);
                        int i83 = ~(i77 | 31);
                        int i84 = ~(((-32) & iResolveSizeAndState) | ((-32) ^ iResolveSizeAndState));
                        int i85 = ((i80 + (((i81 & i82) | (i81 ^ i82)) * (-1324))) - (~(((i83 & i84) | (i83 ^ i84)) * 662))) - 1;
                        Object[] objArr7 = new Object[1];
                        g("䇓濩嶼ꘪᙜ䮬娺蔖丨ᡈ쁫쇵漒㑀䛯쪶鷳㼎뭠찻䲻몠둴쯣苔⡂こᓆ褖\uf685뭐䩴", i85, objArr7);
                        try {
                            Object[] objArr8 = {(String) objArr7[0]};
                            int iMyTid2 = 38 - (Process.myTid() >> 22);
                            int i86 = 24 - (~(-View.combineMeasuredStates(0, 0)));
                            int maximumFlingVelocity = ViewConfiguration.getMaximumFlingVelocity() >> 16;
                            int i87 = (maximumFlingVelocity * 714) - 163760;
                            int i88 = ~maximumFlingVelocity;
                            int i89 = (~((i88 & i28) | (i88 ^ i28))) | (~((~maximumFlingVelocity) | 230));
                            int i90 = ~((-231) | maximumFlingVelocity | i3);
                            int i91 = -(-(((i89 & i90) | (i89 ^ i90)) * (-713)));
                            int i92 = (i87 & i91) + (i87 | i91);
                            int i93 = -(-((~((maximumFlingVelocity & (-231)) | ((-231) ^ maximumFlingVelocity) | i3)) * 1426));
                            int i94 = (i92 & i93) + (i93 | i92);
                            int i95 = ~i3;
                            int i96 = -(-((~(((-231) & i95) | ((-231) ^ i95))) * 713));
                            int i97 = (i94 ^ i96) + ((i96 & i94) << 1);
                            Object[] objArr9 = new Object[1];
                            f("\u001eￓ\u0006\u001a\u0019\rￓ\u001dￚￕￕￓ�ￚￕￕ\ufff5\u0017\u000e\u0013\b\u000e\u0015\u0006\u0011\u000f\u0006\u001b\u0006\u001dￓ\u0018\n\b\u001a\u0017\u000e\u0019", iMyTid2, false, i86, i97, objArr9);
                            objArr3[1] = Class.forName((String) objArr9[0]).getDeclaredConstructor(String.class).newInstance(objArr8);
                            try {
                                int maximumFlingVelocity2 = 23 - (ViewConfiguration.getMaximumFlingVelocity() >> 16);
                                int iKeyCodeFromString = KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING);
                                int i98 = iKeyCodeFromString * (-661);
                                int i99 = (i98 & (-3305)) + (i98 | (-3305));
                                int i100 = ~iKeyCodeFromString;
                                int i101 = ~((i100 ^ (-6)) | (i100 & (-6)));
                                int i102 = i99 + (((i101 & i28) | (i28 ^ i101)) * 1324);
                                int i103 = ~((iKeyCodeFromString ^ i3) | (iKeyCodeFromString & i3));
                                int i104 = ~((i3 ^ 5) | (i3 & 5));
                                int i105 = (i102 - (~(-(-(((i103 & i104) | (i103 ^ i104)) * (-1324)))))) - 1;
                                int i106 = ((~((iKeyCodeFromString & (-6)) | ((-6) ^ iKeyCodeFromString))) | (~((i100 & 5) | (i100 ^ 5)))) * 662;
                                int i107 = (i105 ^ i106) + ((i106 & i105) << 1);
                                int i108 = -(Process.myTid() >> 22);
                                int i109 = ((i108 | 240) << 1) - (i108 ^ 240);
                                Object[] objArr10 = new Object[1];
                                f("\t\u000f\u0000\u0013\u000f￼\t\uffff\r\n\u0004\uffff\uffc9\ufffe\n\t\u000f\u0000\t\u000f\uffc9\uffde\n", maximumFlingVelocity2, false, i107, i109, objArr10);
                                Class<?> cls = Class.forName((String) objArr10[0]);
                                Object[] objArr11 = new Object[1];
                                g("ↈ儽䖟\ue05e\uf036槟醓螏ↈ儽ꁳ∙\uee47ኩↈ儽ᓶ㋴", 16 - (~(-TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0))), objArr11);
                                Object objInvoke = cls.getMethod((String) objArr11[0], null).invoke(context, null);
                                try {
                                    int i110 = -AndroidCharacter.getMirror('0');
                                    int i111 = (i110 ^ 71) + ((i110 & 71) << 1);
                                    int i112 = -(SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1));
                                    int startUptimeMillis = (int) Process.getStartUptimeMillis();
                                    int i113 = i112 * (-183);
                                    int i114 = (i113 & 1110) + (i113 | 1110);
                                    int i115 = ~i112;
                                    int i116 = ~((i115 ^ 6) | (i115 & 6));
                                    int i117 = ~startUptimeMillis;
                                    int i118 = ~((i117 ^ 6) | (i117 & 6));
                                    int i119 = i114 + (((i116 & i118) | (i116 ^ i118)) * 184);
                                    int i120 = ~((i112 & (-7)) | ((-7) ^ i112));
                                    int i121 = -(-(((i120 & startUptimeMillis) | (startUptimeMillis ^ i120)) * (-184)));
                                    int i122 = (((i119 | i121) << 1) - (i121 ^ i119)) + ((~((i115 ^ i117) | (i115 & i117))) * 184);
                                    int i123 = -(ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1));
                                    int i124 = ((i123 | 241) << 1) - (i123 ^ 241);
                                    Object[] objArr12 = new Object[1];
                                    f("\t\u000f\u0000\u0013\u000f￼\t\uffff\r\n\u0004\uffff\uffc9\ufffe\n\t\u000f\u0000\t\u000f\uffc9\uffde\n", i111, false, i122, i124, objArr12);
                                    Class<?> cls2 = Class.forName((String) objArr12[0]);
                                    int i125 = -(-(CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)));
                                    int i126 = ((i125 | 14) << 1) - (i125 ^ 14);
                                    Object[] objArr13 = new Object[1];
                                    g("ↈ儽䖟\ue05e\uf036槟醓螏ↈ儽䖗치螿\udc8e", i126, objArr13);
                                    try {
                                        Object[] objArr14 = {cls2.getMethod((String) objArr13[0], null).invoke(context, null), 64};
                                        int threadPriority = Process.getThreadPriority(0);
                                        int iMyTid3 = Process.myTid();
                                        int i127 = ~threadPriority;
                                        int i128 = ((-21) ^ i127) | ((-21) & i127);
                                        int i129 = ~i128;
                                        int i130 = ~threadPriority;
                                        int i131 = ~iMyTid3;
                                        int i132 = ~(i130 | i131);
                                        int i133 = (((-3340) + (threadPriority * (-167))) - (~(((i129 ^ i132) | (i129 & i132)) * 168))) - 1;
                                        int i134 = -(-((~((i128 & iMyTid3) | (i128 ^ iMyTid3))) * 168));
                                        int i135 = (i133 ^ i134) + ((i133 & i134) << 1);
                                        int i136 = ~(((-21) & i131) | ((-21) ^ i131));
                                        int i137 = ~((-21) | threadPriority);
                                        int i138 = -(((i135 - (~((((i137 & i136) | (i136 ^ i137)) | (~(iMyTid3 | ((i127 & 20) | (i127 ^ 20))))) * 168))) - 1) >> 6);
                                        int i139 = (i138 & 33) + (i138 | 33);
                                        int iLastIndexOf = 27 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
                                        int i140 = (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1));
                                        int i141 = i140 * (-1939);
                                        int i142 = ((i141 | 229156) << 1) - (i141 ^ 229156);
                                        int i143 = ~((-237) | i140);
                                        int i144 = ~((i28 ^ 236) | (i28 & 236));
                                        int i145 = -(-(((i143 & i144) | (i143 ^ i144)) * (-970)));
                                        int i146 = (i142 ^ i145) + ((i145 & i142) << 1);
                                        int i147 = ~i140;
                                        int i148 = i146 + ((~((i147 & 236) | (i147 ^ 236))) * 1940);
                                        int i149 = ~i140;
                                        int i150 = ((~((i149 & (-237)) | (i149 ^ (-237)))) | (~(i28 | 236))) * 970;
                                        int i151 = (i148 ^ i150) + ((i150 & i148) << 1);
                                        Object[] objArr15 = new Object[1];
                                        f("\u0007\u0002ￌ\u0001\r\f\u0012\u0003\f\u0012ￌ\u000e\u000bￌ￮\uffff\u0001\t\uffff\u0005\u0003￫\uffff\f\uffff\u0005\u0003\u0010\uffff\f\u0002\u0010\r", i139, false, iLastIndexOf, i151, objArr15);
                                        Class<?> cls3 = Class.forName((String) objArr15[0]);
                                        int i152 = -(AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
                                        int i153 = i152 * 860;
                                        int i154 = ((i153 | (-12870)) << 1) - (i153 ^ (-12870));
                                        int i155 = -(-(((i152 ^ i3) | (i152 & i3)) * (-859)));
                                        int i156 = ((i154 | i155) << 1) - (i155 ^ i154);
                                        int i157 = ~((i95 ^ i152) | (i95 & i152));
                                        int i158 = ~i152;
                                        int i159 = (i158 & (-16)) | (i158 ^ (-16));
                                        int i160 = ~((i159 & i3) | (i159 ^ i3));
                                        int i161 = -(-(((i157 & i160) | (i157 ^ i160)) * 859));
                                        int i162 = (i156 ^ i161) + ((i161 & i156) << 1);
                                        int i163 = ~(((-16) ^ i28) | ((-16) & i28));
                                        int i164 = ~(i152 | (-16));
                                        int i165 = (i162 - (~(-(-(((i164 & i163) | (i163 ^ i164)) * 859))))) - 1;
                                        Object[] objArr16 = new Object[1];
                                        g("ↈ儽䖟\ue05e\uf036槟醓螏ↈ儽끪貍즤잃", i165, objArr16);
                                        Object objInvoke2 = cls3.getMethod((String) objArr16[0], String.class, Integer.TYPE).invoke(objInvoke, objArr14);
                                        int i166 = 29 - (~(-(ViewConfiguration.getPressedStateDuration() >> 16)));
                                        int i167 = -(ViewConfiguration.getTapTimeout() >> 16);
                                        int i168 = (i167 & 26) + (i167 | 26);
                                        int i169 = -(ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1));
                                        int i170 = (i169 & 237) + (i169 | 237);
                                        Object[] objArr17 = new Object[1];
                                        f("\u000e\b\u0003ￍ\u0002\u000e\r\u0013\u0004\r\u0013ￍ\u000f\fￍ\uffef\u0000\u0002\n\u0000\u0006\u0004￨\r\u0005\u000e\u0000\r\u0003\u0011", i166, false, i168, i170, objArr17);
                                        Class<?> cls4 = Class.forName((String) objArr17[0]);
                                        int i171 = -TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                                        int i172 = i171 * 765;
                                        int i173 = ((i172 | (-15270)) << 1) - (i172 ^ (-15270));
                                        int i174 = ~((i28 ^ i171) | (i28 & i171));
                                        int i175 = ((i174 ^ 10) | (i174 & 10)) * 764;
                                        int i176 = (i173 ^ i175) + ((i173 & i175) << 1);
                                        int i177 = ~i171;
                                        int i178 = ~((i177 & 10) | (i177 ^ 10));
                                        int i179 = ~((i28 ^ 10) | (i28 & 10));
                                        int i180 = -(-(((i178 & i179) | (i178 ^ i179)) * (-1528)));
                                        int i181 = (i176 & i180) + (i180 | i176);
                                        int i182 = ~i171;
                                        int i183 = ~((i182 & 10) | (i182 ^ 10));
                                        int i184 = ~(i171 | (-11));
                                        int i185 = (i181 - (~(-(-((((i184 & i183) | (i183 ^ i184)) | i174) * 764))))) - 1;
                                        int i186 = -View.MeasureSpec.getMode(0);
                                        int iMyPid = Process.myPid();
                                        int i187 = (i186 * (-949)) - 6643;
                                        int i188 = ~iMyPid;
                                        int i189 = ~(((-8) & i188) | ((-8) ^ i188));
                                        int i190 = ~i186;
                                        int i191 = ~((i190 & iMyPid) | (i190 ^ iMyPid));
                                        int i192 = ((i189 & i191) | (i189 ^ i191)) * 1900;
                                        int i193 = ((i187 | i192) << 1) - (i187 ^ i192);
                                        int i194 = ~((i188 ^ i186) | (i188 & i186));
                                        int i195 = ~(iMyPid | 7);
                                        int i196 = i193 + (((i194 & i195) | (i194 ^ i195)) * (-950));
                                        int i197 = ~((i188 ^ 7) | (i188 & 7));
                                        int i198 = ~((i186 & iMyPid) | (i186 ^ iMyPid));
                                        int i199 = i196 + (((i198 & i197) | (i197 ^ i198)) * 950);
                                        int i200 = -(ViewConfiguration.getScrollBarSize() >> 8);
                                        int i201 = (i200 ^ 248) + ((i200 & 248) << 1);
                                        Object[] objArr18 = new Object[1];
                                        f("\b\u0007\ufff4\u0001\ufffa￼\u0006\u0006\ufff8\u0005", i185, true, i199, i201, objArr18);
                                        Object[] objArr19 = (Object[]) cls4.getField((String) objArr18[0]).get(objInvoke2);
                                        int length = objArr19.length;
                                        int i202 = 0;
                                        while (i202 < length) {
                                            Object obj = objArr19[i202];
                                            int i203 = -(AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
                                            int i204 = ~i203;
                                            int i205 = ((i203 * (-661)) - 3966) + (((~(i204 | (-7))) | i28) * 1324);
                                            int i206 = ~(i203 | i3);
                                            int i207 = ~((i3 ^ 6) | (i3 & 6));
                                            int i208 = ((i206 ^ i207) | (i206 & i207)) * (-1324);
                                            int i209 = (i205 & i208) + (i205 | i208);
                                            int i210 = ~((i204 ^ 6) | (i204 & 6));
                                            int i211 = ~((i203 & (-7)) | ((-7) ^ i203));
                                            int i212 = (i209 - (~(-(-(((i211 & i210) | (i210 ^ i211)) * 662))))) - 1;
                                            Object[] objArr20 = new Object[1];
                                            g("㙘ს獯浙杉礴", i212, objArr20);
                                            try {
                                                Object[] objArr21 = {(String) objArr20[0]};
                                                int i213 = -TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
                                                int i214 = ((i213 | 36) << 1) - (i213 ^ 36);
                                                Object[] objArr22 = new Object[1];
                                                g("⦑ꀎ肨\ue509ᡏ숆\uf05b▌⁗\uda05襐厡蟕㑁\ud981\uee76\u0ff7ℰ燉ḯո葴迣㠶\udd12砞欘\ue28b⥌舺䐵戮យ氏문耷о峬", i214, objArr22);
                                                Class<?> cls5 = Class.forName((String) objArr22[0]);
                                                int i215 = 10 - (~(ViewConfiguration.getFadingEdgeLength() >> 16));
                                                int i216 = -TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                                                int i217 = i216 * 273;
                                                int i218 = (i217 & (-542)) + (i217 | (-542));
                                                int i219 = ~i216;
                                                int i220 = (i219 ^ (-3)) | (i219 & (-3));
                                                int i221 = ~((i220 ^ i95) | (i220 & i95));
                                                int i222 = i216 | 2;
                                                Object[] objArr23 = objArr19;
                                                int i223 = ~((i222 ^ i3) | (i222 & i3));
                                                int i224 = ((i221 ^ i223) | (i223 & i221)) * (-272);
                                                int i225 = ((i218 | i224) << 1) - (i224 ^ i218);
                                                int i226 = ((~(i219 | 2)) | (~((i219 & i3) | (i219 ^ i3)))) * (-272);
                                                int i227 = (i225 ^ i226) + ((i226 & i225) << 1);
                                                int i228 = ~((i216 ^ i3) | (i216 & i3));
                                                int i229 = -(-(((i228 & 2) | (i228 ^ 2)) * 272));
                                                int i230 = ((i227 | i229) << 1) - (i229 ^ i227);
                                                int i231 = -(-(ViewConfiguration.getMinimumFlingVelocity() >> 16));
                                                int i232 = ((i231 | 242) << 1) - (i231 ^ 242);
                                                Object[] objArr24 = new Object[1];
                                                f("\ufffe\u0000\ufffe￼\u0007\ufffa\r\f\u0007￢\r", i215, true, i230, i232, objArr24);
                                                Object objInvoke3 = cls5.getMethod((String) objArr24[0], String.class).invoke(null, objArr21);
                                                try {
                                                    int i233 = -(ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                                                    int iUptimeMillis = (int) SystemClock.uptimeMillis();
                                                    int i234 = (i233 * (-337)) + 9831;
                                                    int i235 = ~i233;
                                                    int i236 = ~iUptimeMillis;
                                                    int i237 = ~((i235 ^ i236) | (i235 & i236));
                                                    int i238 = ~(((-30) ^ i233) | ((-30) & i233));
                                                    int i239 = -(-(((i237 ^ i238) | (i237 & i238) | (~((i233 ^ iUptimeMillis) | (i233 & iUptimeMillis)))) * (-338)));
                                                    int i240 = (i234 & i239) + (i239 | i234);
                                                    int i241 = -(-((~(i235 | 29)) * 338));
                                                    int i242 = (i240 ^ i241) + ((i240 & i241) << 1);
                                                    int i243 = ~i233;
                                                    int i244 = ~((i243 & i236) | (i243 ^ i236));
                                                    int i245 = (i233 & 29) | (i233 ^ 29);
                                                    int i246 = ~((i245 & iUptimeMillis) | (i245 ^ iUptimeMillis));
                                                    int i247 = -(-(((i244 & i246) | (i244 ^ i246)) * 338));
                                                    int i248 = ((i242 | i247) << 1) - (i247 ^ i242);
                                                    int scrollBarSize = ViewConfiguration.getScrollBarSize() >> 8;
                                                    int id = (int) Thread.currentThread().getId();
                                                    int i249 = scrollBarSize * (-665);
                                                    int i250 = (i249 ^ 5344) + ((i249 & 5344) << 1);
                                                    int i251 = ~scrollBarSize;
                                                    int i252 = i250 + (i251 * (-333));
                                                    int i253 = ~id;
                                                    int i254 = ~((i251 & i253) | (i251 ^ i253));
                                                    int i255 = ~(id | 16);
                                                    int i256 = ((i254 & i255) | (i254 ^ i255)) * 333;
                                                    int i257 = (i252 ^ i256) + ((i256 & i252) << 1);
                                                    int i258 = ~scrollBarSize;
                                                    int i259 = ~((i258 & id) | (i258 ^ id));
                                                    int i260 = ~id;
                                                    int i261 = ~((i260 & 16) | (i260 ^ 16));
                                                    Object[] objArr25 = new Object[1];
                                                    f("ￊ\u0010\n\u0001\u0010\n\u000b\uffffￊ\u0000\u0005\u000b\u000e\u0000\n�\u0001\u000e\u0011\u0010�\n\u0003\u0005\uffefￊ\t\f", i248, true, (i257 - (~(-(-(((i259 & i261) | (i259 ^ i261)) * 333))))) - 1, Color.alpha(0) + 239, objArr25);
                                                    Class<?> cls6 = Class.forName((String) objArr25[0]);
                                                    int i262 = -ImageFormat.getBitsPerPixel(0);
                                                    int i263 = (i262 ^ 10) + ((i262 & 10) << 1);
                                                    int i264 = (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1));
                                                    int i265 = i264 * 866;
                                                    int i266 = (i265 ^ (-864)) + ((i265 & (-864)) << 1);
                                                    int i267 = ~((~i264) | i28);
                                                    int i268 = (i266 - (~(-(-(((i267 & (-2)) | ((-2) ^ i267)) * (-865)))))) - 1;
                                                    int i269 = (~((i264 ^ i) | (i264 & i))) * 865;
                                                    int i270 = (i268 ^ i269) + ((i269 & i268) << 1);
                                                    int i271 = ~((-2) | i28);
                                                    int i272 = ~((i264 & i28) | (i28 ^ i264));
                                                    int i273 = ((i272 & i271) | (i271 ^ i272)) * 865;
                                                    int i274 = (i270 ^ i273) + ((i273 & i270) << 1);
                                                    int i275 = -(-View.combineMeasuredStates(0, 0));
                                                    int i276 = ((i275 | 242) << 1) - (i275 ^ 242);
                                                    Object[] objArr26 = new Object[1];
                                                    f("\b\r\u0012\ufffa\u000b\u000bￚ\ufffe\r\u0012ￛ", i263, true, i274, i276, objArr26);
                                                    try {
                                                        Object[] objArr27 = {new ByteArrayInputStream((byte[]) cls6.getMethod((String) objArr26[0], null).invoke(obj, null))};
                                                        int i277 = -(ViewConfiguration.getMinimumFlingVelocity() >> 16);
                                                        int i278 = ((i277 | 37) << 1) - (i277 ^ 37);
                                                        Object[] objArr28 = new Object[1];
                                                        g("⦑ꀎ肨\ue509ᡏ숆\uf05b▌⁗\uda05襐厡蟕㑁\ud981\uee76\u0ff7ℰ燉ḯո葴迣㠶\udd12砞欘\ue28b⥌舺䐵戮យ氏문耷о峬", i278, objArr28);
                                                        Class<?> cls7 = Class.forName((String) objArr28[0]);
                                                        int i279 = -(-Color.argb(0, 0, 0, 0));
                                                        Object[] objArr29 = new Object[1];
                                                        g("ↈ儽\uda37鶭䣙䕃⥌舺켐멢\u0ff7ℰ悗Ϲ⸭᮲籔뚫\u2d6bᦛ", (i279 & 19) + (i279 | 19), objArr29);
                                                        Object objInvoke4 = cls7.getMethod((String) objArr29[0], InputStream.class).invoke(objInvoke3, objArr27);
                                                        int i280 = 0;
                                                        while (i280 < 2) {
                                                            Object obj2 = objArr3[i280];
                                                            try {
                                                                int i281 = 33 - (~(-Color.green(0)));
                                                                int keyRepeatTimeout = ViewConfiguration.getKeyRepeatTimeout() >> 16;
                                                                Object[] objArr30 = new Object[1];
                                                                f("\u0015\u0002\u0004\n\u0007\n\u0015\u0013\u0006￤ￚ\uffd1ￖ\ufff9ￏ\u0015\u0013\u0006\u0004ￏ\u001a\u0015\n\u0013\u0016\u0004\u0006\u0014ￏ\u0002\u0017\u0002\u000b\u0006", i281, true, (keyRepeatTimeout ^ 33) + ((keyRepeatTimeout & 33) << 1), 234 - View.MeasureSpec.getMode(0), objArr30);
                                                                Class<?> cls8 = Class.forName((String) objArr30[0]);
                                                                int iLastIndexOf2 = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
                                                                int i282 = iLastIndexOf2 * 714;
                                                                int i283 = ((i282 | (-17088)) << 1) - (i282 ^ (-17088));
                                                                int i284 = ~iLastIndexOf2;
                                                                int i285 = ~((i284 ^ i28) | (i284 & i28));
                                                                int i286 = ~((i284 ^ 24) | (i284 & 24));
                                                                int i287 = (i285 ^ i286) | (i286 & i285);
                                                                int i288 = ((-25) ^ iLastIndexOf2) | ((-25) & iLastIndexOf2);
                                                                int i289 = ~((i288 ^ i) | (i288 & i));
                                                                int i290 = ((i287 ^ i289) | (i287 & i289)) * (-713);
                                                                int i291 = ((i283 | i290) << 1) - (i290 ^ i283);
                                                                int i292 = (~(((-25) & iLastIndexOf2) | ((-25) ^ iLastIndexOf2) | i)) * 1426;
                                                                int i293 = ((i291 | i292) << 1) - (i292 ^ i291);
                                                                int i294 = -(-((~(((-25) ^ i95) | ((-25) & i95))) * 713));
                                                                int i295 = (i293 ^ i294) + ((i294 & i293) << 1);
                                                                Object[] objArr31 = new Object[1];
                                                                g("ↈ儽䜲你譙⇵\uf0b2\ueadbយ氏㇖幫ヾ橑᭗튖旊ཤ㪼ҹ⠈ꨓ\uf0b6䋃", i295, objArr31);
                                                                if (obj2.equals(cls8.getMethod((String) objArr31[0], null).invoke(objInvoke4, null))) {
                                                                    Object[] objArr32 = {new int[]{i}, new int[]{(~(i & 1)) & (i | 1)}, null, new int[1]};
                                                                    int i296 = ~Process.myPid();
                                                                    int i297 = i2 + ((((-27574076) + (((~(i296 | (-272802307))) | (~((-52249633) | i296))) * (-184))) + (((201330753 | (~((-253580386) | i296))) | (~((-474133060) | i296))) * 184)) - 1929832648);
                                                                    int i298 = i297 << 13;
                                                                    int i299 = (i298 | i297) & (~(i297 & i298));
                                                                    int i300 = i299 >>> 17;
                                                                    int i301 = ((~i299) & i300) | ((~i300) & i299);
                                                                    int i302 = i301 << 5;
                                                                    ((int[]) objArr32[3])[0] = ((~i301) & i302) | ((~i302) & i301);
                                                                    return objArr32;
                                                                }
                                                                int i303 = i280 + 31;
                                                                i280 = ((i303 | (-30)) << 1) - (i303 ^ (-30));
                                                            } catch (Throwable th2) {
                                                                Throwable cause = th2.getCause();
                                                                if (cause != null) {
                                                                    throw cause;
                                                                }
                                                                throw th2;
                                                            }
                                                        }
                                                        i202++;
                                                        objArr19 = objArr23;
                                                        i3 = i;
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
            int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
            int i304 = (-1940040700) + (((~((-218720881) | startElapsedRealtime)) | 201328688) * 104) + ((~((~startElapsedRealtime) | 526384756)) * (-104)) + ((startElapsedRealtime | 508992564) * 104);
            int i305 = i2 + ((i304 << 1) - i304);
            int i306 = i305 << 13;
            int i307 = (i305 | i306) & (~(i305 & i306));
            int i308 = i307 >>> 17;
            int i309 = ((~i307) & i308) | ((~i308) & i307);
            int i310 = i309 << 5;
            ((int[]) objArr33[c2])[0] = ((~i309) & i310) | ((~i310) & i309);
            return objArr33;
        }

        /* JADX WARN: Code duplicated, block: B:38:0x016f  */
        /* JADX WARN: Code duplicated, block: B:39:0x0170  */
        private static void f(String str, int i, boolean z, int i2, int i3, Object[] objArr) throws Throwable {
            char[] charArray;
            int i4;
            Throwable cause;
            int i5;
            if (str != null) {
                $11 = ($10 + 73) % 128;
                charArray = str.toCharArray();
            } else {
                charArray = str;
            }
            char[] cArr = charArray;
            m mVar = new m();
            char[] cArr2 = new char[i];
            int i10 = 0;
            mVar.d = 0;
            while (true) {
                int i11 = mVar.d;
                if (i11 >= i) {
                    break;
                }
                $10 = ($11 + 87) % 128;
                char c2 = cArr[i11];
                mVar.e = c2;
                char c3 = (char) (i3 + c2);
                cArr2[i11] = c3;
                try {
                    Object[] objArr2 = new Object[2];
                    objArr2[1] = Integer.valueOf(d);
                    objArr2[i10] = Integer.valueOf(c3);
                    Object objE = e.e(-1799938123);
                    if (objE == null) {
                        int threadPriority = ((Process.getThreadPriority(i10) + 20) >> 6) + 1274;
                        int iCombineMeasuredStates = View.combineMeasuredStates(i10, i10) + 19;
                        char defaultSize = (char) View.getDefaultSize(i10, i10);
                        i5 = 224540892;
                        byte b2 = (byte) i10;
                        byte b3 = b2;
                        String str$$c = $$c(b2, b3, b3);
                        Class cls = Integer.TYPE;
                        objE = e.a(threadPriority, iCombineMeasuredStates, defaultSize, 852698796, false, str$$c, new Class[]{cls, cls});
                    } else {
                        i5 = 224540892;
                    }
                    cArr2[i11] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    Object[] objArr3 = new Object[2];
                    objArr3[1] = mVar;
                    objArr3[i10] = mVar;
                    Object objE2 = e.e(i5);
                    if (objE2 == null) {
                        int iBlue = Color.blue(i10) + 1161;
                        int threadPriority2 = 19 - ((Process.getThreadPriority(i10) + 20) >> 6);
                        char offsetAfter = (char) (TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, i10) + 4786);
                        byte b4 = (byte) ($$b & 7);
                        byte b5 = (byte) (b4 - 1);
                        objE2 = e.a(iBlue, threadPriority2, offsetAfter, -1425669691, false, $$c(b4, b5, b5), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE2).invoke(null, objArr3);
                    i10 = 0;
                } catch (Throwable th2) {
                    cause = th2.getCause();
                    if (cause != null) {
                        throw th2;
                    }
                    throw cause;
                }
                cause = th2.getCause();
                if (cause != null) {
                    throw th2;
                }
                throw cause;
            }
            if (i2 > 0) {
                mVar.c = i2;
                char[] cArr3 = new char[i];
                i4 = 0;
                System.arraycopy(cArr2, 0, cArr3, 0, i);
                int i12 = mVar.c;
                System.arraycopy(cArr3, 0, cArr2, i - i12, i12);
                int i13 = mVar.c;
                System.arraycopy(cArr3, i13, cArr2, 0, i - i13);
            } else {
                i4 = 0;
            }
            if (z) {
                char[] cArr4 = new char[i];
                mVar.d = i4;
                $11 = ($10 + 65) % 128;
                while (true) {
                    int i14 = mVar.d;
                    if (i14 >= i) {
                        break;
                    }
                    cArr4[i14] = cArr2[(i - i14) - 1];
                    Object[] objArr4 = {mVar, mVar};
                    Object objE3 = e.e(224540892);
                    if (objE3 == null) {
                        int gidForName = Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 1162;
                        int i15 = (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 18;
                        char offsetBefore = (char) (4786 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0));
                        byte b10 = (byte) ($$b & 7);
                        byte b11 = (byte) (b10 - 1);
                        objE3 = e.a(gidForName, i15, offsetBefore, -1425669691, false, $$c(b10, b11, b11), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                }
                cArr2 = cArr4;
            }
            objArr[0] = new String(cArr2);
        }

        private static void g(String str, int i, Object[] objArr) throws Throwable {
            char[] charArray;
            int i2 = ($11 + 75) % 128;
            $10 = i2;
            if (str != null) {
                $11 = (i2 + 43) % 128;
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
                    objArr[0] = new String(cArr2, 0, i);
                    return;
                }
                int i10 = $10 + 115;
                $11 = i10 % 128;
                int i11 = 58224;
                char c2 = 1;
                if (i10 % i4 == 0) {
                    cArr3[i3] = cArr[i5];
                    cArr3[i3] = cArr[i5 >>> 1];
                } else {
                    cArr3[i3] = cArr[i5];
                    cArr3[1] = cArr[i5 + 1];
                }
                int i12 = i3;
                while (i12 < 16) {
                    $10 = ($11 + 23) % 128;
                    char c3 = cArr3[c2];
                    char c4 = cArr3[i3];
                    char c5 = c2;
                    int i13 = (c4 + i11) ^ ((c4 << 4) + ((char) (((long) b) ^ (-6802317001536085062L))));
                    int i14 = c4 >>> 5;
                    try {
                        Object[] objArr2 = new Object[4];
                        objArr2[3] = Integer.valueOf(c);
                        objArr2[i4] = Integer.valueOf(i14);
                        objArr2[c5] = Integer.valueOf(i13);
                        objArr2[i3] = Integer.valueOf(c3);
                        Object objE = e.e(477003056);
                        Class cls = Integer.TYPE;
                        if (objE == null) {
                            byte b2 = (byte) i3;
                            objE = e.a(2001 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, i3, i3), (Process.myTid() >> 22) + 19, (char) (36921 - (ViewConfiguration.getMaximumFlingVelocity() >> 16)), -1173732311, false, $$c((byte) 6, b2, b2), new Class[]{cls, cls, cls, cls});
                        }
                        char cCharValue = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                        cArr3[c5] = cCharValue;
                        char c10 = cArr3[i3];
                        int i15 = (cCharValue + i11) ^ ((cCharValue << 4) + ((char) (((long) a) ^ (-6802317001536085062L))));
                        int i16 = cCharValue >>> 5;
                        Object[] objArr3 = new Object[4];
                        objArr3[3] = Integer.valueOf(e);
                        objArr3[i4] = Integer.valueOf(i16);
                        objArr3[c5] = Integer.valueOf(i15);
                        objArr3[i3] = Integer.valueOf(c10);
                        Object objE2 = e.e(477003056);
                        if (objE2 == null) {
                            int i17 = i3;
                            byte b3 = (byte) i17;
                            objE2 = e.a(TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', i17) + 2002, Color.green(i17) + 19, (char) (Color.rgb(i17, i17, i17) + 16814137), -1173732311, false, $$c((byte) 6, b3, b3), new Class[]{cls, cls, cls, cls});
                        }
                        cArr3[0] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                        i11 -= 40503;
                        i12++;
                        c2 = c5;
                        i4 = i4;
                        i3 = 0;
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                }
                int i18 = i4;
                char c11 = c2;
                int i19 = kVar.c;
                cArr2[i19] = cArr3[0];
                cArr2[i19 + 1] = cArr3[c11];
                Object[] objArr4 = new Object[i18];
                objArr4[c11] = kVar;
                objArr4[0] = kVar;
                Object objE3 = e.e(-295223994);
                if (objE3 == null) {
                    objE3 = e.a(View.getDefaultSize(0, 0) + 873, (ViewConfiguration.getWindowTouchSlop() >> 8) + 16, (char) ((ViewConfiguration.getLongPressTimeout() >> 16) + 52121), 1208157279, false, "t", new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
                i4 = i18;
                i3 = 0;
            }
        }

        static void init$0() {
            $$a = new byte[]{24, -63, -23, 94};
            $$b = 193;
        }
    }

    static class PermissionComparator implements Comparator<Permission> {
        private PermissionComparator() {
        }

        /* synthetic */ PermissionComparator(AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // java.util.Comparator
        public int compare(Permission permission, Permission permission2) {
            return Integer.valueOf(permission.dataReferenceQualifier() & 255).compareTo(Integer.valueOf(permission2.dataReferenceQualifier() & 255));
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0027). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(short r5, int r6, short r7) {
        /*
            int r7 = r7 + 107
            int r6 = r6 * 4
            int r0 = 1 - r6
            int r5 = r5 + 4
            byte[] r1 = com.assaabloy.seos.access.domain.AccessRule.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            int r6 = 0 - r6
            if (r1 != 0) goto L15
            r4 = r7
            r3 = r2
            r7 = r6
            goto L27
        L15:
            r3 = r2
        L16:
            int r5 = r5 + 1
            byte r4 = (byte) r7
            r0[r3] = r4
            if (r3 != r6) goto L23
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            return r5
        L23:
            int r3 = r3 + 1
            r4 = r1[r5]
        L27:
            int r7 = r7 + r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.domain.AccessRule.$$c(short, int, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        a = 0;
        h = 1;
        e = -5063132714524906105L;
        c = 739601799;
        d = (char) 2655;
        b = -2278062243857847165L;
    }

    AccessRule(SeosTag seosTag, List<? extends Permission> list) {
        DataValidator.notNull(seosTag, "seosTag");
        DataValidator.notNull(list, "permissions");
        this.tag = seosTag;
        ArrayList arrayList = new ArrayList(list);
        this.permissions = arrayList;
        Collections.sort(arrayList, new PermissionComparator(null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v10 */
    /* JADX WARN: Type inference failed for: r16v11 */
    /* JADX WARN: Type inference failed for: r16v12 */
    /* JADX WARN: Type inference failed for: r16v13 */
    /* JADX WARN: Type inference failed for: r16v14 */
    /* JADX WARN: Type inference failed for: r16v15 */
    /* JADX WARN: Type inference failed for: r16v16 */
    /* JADX WARN: Type inference failed for: r16v17 */
    /* JADX WARN: Type inference failed for: r16v18 */
    /* JADX WARN: Type inference failed for: r16v19 */
    /* JADX WARN: Type inference failed for: r16v20 */
    /* JADX WARN: Type inference failed for: r16v21 */
    /* JADX WARN: Type inference failed for: r16v22 */
    /* JADX WARN: Type inference failed for: r16v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r16v9 */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v3 */
    public static Object[] c(Context context, int i, int i2) {
        ?? r18;
        Class<String> cls = String.class;
        int i3 = 1;
        if (context == null) {
            Object[] objArr = {new int[]{i}, new int[]{i}, null, new int[1]};
            int iNextInt = new Random().nextInt(1118269862);
            int i4 = ~iNextInt;
            int i5 = ((((~((-681419859) | i4)) | (~(721417851 | iNextInt))) * 988) - 334052736) + (((~(iNextInt | (-687715452))) | 6295593 | (~(i4 | 721417851))) * 988);
            int iNextInt2 = new Random().nextInt(421403647);
            int i10 = i5 * (-49);
            int i11 = ((i10 << 1) - i10) + (iNextInt2 * (-50));
            int i12 = ~i5;
            int i13 = ~iNextInt2;
            int i14 = i11 + ((~((i12 ^ i13) | (i12 & i13))) * 50);
            int i15 = ~iNextInt2;
            int i16 = ~((i15 & i12) | (i12 ^ i15));
            int i17 = ~i12;
            int i18 = (i16 & i17) | (i16 ^ i17);
            int i19 = ~i13;
            int i20 = i14 + (((i18 & i19) | (i18 ^ i19)) * 50);
            int i21 = ((i20 * 50) - (~(-(-(i2 * (-97)))))) - 1;
            int i22 = ~i2;
            int i23 = ~i;
            int i24 = ~(i22 | i23);
            int i25 = ~(i22 | i20);
            int i26 = (i21 - (~(((i24 & i25) | (i24 ^ i25)) * 98))) - 1;
            int i27 = ~i20;
            int i28 = ~((i23 & i27) | (i27 ^ i23));
            int i29 = (i22 & i28) | (i22 ^ i28);
            int i30 = ~((i20 ^ i) | (i20 & i));
            int i31 = -(-(((i29 & i30) | (i29 ^ i30)) * (-49)));
            int i32 = ((i26 | i31) << 1) - (i26 ^ i31);
            int i33 = ~i2;
            int i34 = ~((i & i33) | (i33 ^ i));
            int i35 = ~(i2 | i20);
            int i36 = -(-(((i34 & i35) | (i34 ^ i35)) * 49));
            int i37 = (i32 & i36) + (i36 | i32);
            int i38 = i37 << 13;
            int i39 = (i38 & (~i37)) | ((~i38) & i37);
            int i40 = i39 >>> 17;
            int i41 = (i39 | i40) & (~(i39 & i40));
            ((int[]) objArr[3])[0] = i41 ^ (i41 << 5);
            return objArr;
        }
        try {
            ?? r16 = "⁴춃\uebfe\udd05";
            r18 = 3;
            try {
                try {
                    Object[] objArr2 = new Object[1];
                    f("\ude39团ে憬ഏ\ue4c9స熉䗺迭釙熭䔤踍䩳ꨎ뮷ꑐ䨮\ue07e\ue6f3ﰡ䬚\uf2c8䑯\ue83cဖ펻ᢕ㤭踸犓\ueaba爅纘䤇뇲轃", (char) Color.alpha(0), "\u0000\u0000\u0000\u0000", (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), "⁴춃\uebfe\udd05", objArr2);
                    Object[] objArr3 = (Object[]) Array.newInstance(Class.forName((String) objArr2[0]), 2);
                    int i42 = -(-MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING));
                    int i43 = ((i42 | 1) << 1) - (i42 ^ 1);
                    Object[] objArr4 = new Object[1];
                    g("୍ౘ\u0b0e葪늞ᖮ⫓ꉛ貛Ꙑ郁㞐䣄쁠\uf6a3冋滸\ue276퓦玸財ᰫ㫞귮ꊓ㸐ᢁ쿐삄堠绯\ue9cc\ue6e0稁岀", i43, objArr4);
                    try {
                        Object[] objArr5 = {(String) objArr4[0]};
                        char mirror = AndroidCharacter.getMirror('0');
                        int iMyUid = Process.myUid();
                        r16 = -1;
                        r16 = -1;
                        r16 = -1;
                        r16 = -1;
                        r16 = -1;
                        r16 = -1;
                        r16 = -1;
                        r16 = -1;
                        r16 = -1;
                        r16 = -1;
                        r16 = -1;
                        r16 = -1;
                        r16 = -1;
                        r16 = -1;
                        r16 = -1;
                        r16 = -1;
                        r16 = -1;
                        int i44 = mirror * 63597;
                        int i45 = (i44 ^ (-46608)) + ((i44 & (-46608)) << 1);
                        int i46 = ~('/' | mirror);
                        int i47 = ~iMyUid;
                        int i48 = ~((i47 ^ (-48)) | (i47 & (-48)));
                        int i49 = i45 + (((i46 ^ i48) | (i48 & i46)) * (-970));
                        int i50 = ~mirror;
                        int i51 = (i49 - (~(-(-((~((i50 ^ (-48)) | (i50 & (-48)))) * 1940))))) - 1;
                        int i52 = ~((i50 & 47) | (i50 ^ 47));
                        int i53 = ~iMyUid;
                        int i54 = ~((i53 & (-48)) | (i53 ^ (-48)));
                        int i55 = ((i52 & i54) | (i52 ^ i54)) * 970;
                        char c2 = (char) ((i51 ^ i55) + ((i51 & i55) << 1));
                        try {
                            int iAxisFromString = MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING);
                            int i56 = ~iAxisFromString;
                            int i57 = ~((i56 ^ 1) | (i56 & 1));
                            int i58 = ~i;
                            int i59 = ~((i58 ^ 1) | (i58 & 1));
                            int i60 = ((iAxisFromString * 55) - 107) + (((i57 ^ i59) | (i57 & i59)) * (-108));
                            int i61 = ~((i56 ^ i) | (i56 & i));
                            int i62 = ~(((-2) & iAxisFromString) | ((-2) ^ iAxisFromString));
                            int i63 = (i61 & i62) | (i61 ^ i62);
                            int i64 = ~((i58 ^ iAxisFromString) | (i58 & iAxisFromString));
                            int i65 = -(-(((i63 & i64) | (i63 ^ i64)) * 54));
                            int i66 = ((i60 | i65) << 1) - (i65 ^ i60);
                            int i67 = ~(((-2) & iAxisFromString) | ((-2) ^ iAxisFromString));
                            int i68 = i66 + (((i67 & i) | (i ^ i67)) * 54);
                            Object[] objArr6 = new Object[1];
                            f("\ude39团ে憬ഏ\ue4c9స熉䗺迭釙熭䔤踍䩳ꨎ뮷ꑐ䨮\ue07e\ue6f3ﰡ䬚\uf2c8䑯\ue83cဖ펻ᢕ㤭踸犓\ueaba爅纘䤇뇲轃", c2, "\u0000\u0000\u0000\u0000", i68, "⁴춃\uebfe\udd05", objArr6);
                            objArr3[0] = Class.forName((String) objArr6[0]).getDeclaredConstructor(cls).newInstance(objArr5);
                            int iIndexOf = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
                            int bitsPerPixel = ImageFormat.getBitsPerPixel(0);
                            int i69 = bitsPerPixel * 141;
                            int i70 = (((i69 ^ (-463367989)) + ((i69 & (-463367989)) << 1)) - (~((i | 1972111763) * 140))) - 1;
                            int i71 = ~bitsPerPixel;
                            int i72 = (i71 & 1972111763) | (i71 ^ 1972111763);
                            int i73 = ~i72;
                            int i74 = ~i;
                            int i75 = i70 + (((~((i74 ^ 1972111763) | (1972111763 & i74))) | i73) * (-280));
                            int i76 = ~(((-1972111764) & bitsPerPixel) | ((-1972111764) ^ bitsPerPixel));
                            int i77 = ~((bitsPerPixel & i74) | (i74 ^ bitsPerPixel));
                            int i78 = i75 + (((i76 & i77) | (i76 ^ i77) | (~((i72 ^ i) | (i72 & i)))) * 140);
                            Object[] objArr7 = new Object[1];
                            f("홲\ue069硧㢲䲝䪚㷱䲀黋촀⚵ࢫ疸ʿ뻉䑙䣆\ue06e\u2ffd⇅㯣羐䏖ꀂᑌ슬襈삗౮氘页", (char) (((iIndexOf | 57795) << 1) - (iIndexOf ^ 57795)), "\u0000\u0000\u0000\u0000", i78, "鉎谉쉵㛡", objArr7);
                            try {
                                Object[] objArr8 = {(String) objArr7[0]};
                                Object[] objArr9 = new Object[1];
                                f("\ude39团ে憬ഏ\ue4c9స熉䗺迭釙熭䔤踍䩳ꨎ뮷ꑐ䨮\ue07e\ue6f3ﰡ䬚\uf2c8䑯\ue83cဖ펻ᢕ㤭踸犓\ueaba爅纘䤇뇲轃", (char) (ViewConfiguration.getDoubleTapTimeout() >> 16), "\u0000\u0000\u0000\u0000", (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), "⁴춃\uebfe\udd05", objArr9);
                                objArr3[1] = Class.forName((String) objArr9[0]).getDeclaredConstructor(cls).newInstance(objArr8);
                                try {
                                    Object[] objArr10 = new Object[1];
                                    f("냹π蕯\udecc戺棏㽶릎㨔뀓擫\ue946\udb0c濿껡抦䪡阞骟숓꿷압论", (char) (ViewConfiguration.getEdgeSlop() >> 16), "\u0000\u0000\u0000\u0000", 984687978 - (~(-TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING))), "殙넥\ue53a䪞", objArr10);
                                    Class<?> cls2 = Class.forName((String) objArr10[0]);
                                    int i79 = -(Process.myTid() >> 22);
                                    int startUptimeMillis = (int) Process.getStartUptimeMillis();
                                    int i80 = i79 * (-432);
                                    int i81 = (i80 ^ 14180516) + ((i80 & 14180516) << 1);
                                    int i82 = ~i79;
                                    int i83 = (~startUptimeMillis) | i82;
                                    int i84 = (i81 - (~(-(-((~((i83 & 32674) | (i83 ^ 32674))) * 433))))) - 1;
                                    int i85 = ~(((-32675) & startUptimeMillis) | ((-32675) ^ startUptimeMillis));
                                    int i86 = -(-(((i85 & i82) | (i82 ^ i85)) * (-433)));
                                    int i87 = (i84 ^ i86) + ((i86 & i84) << 1);
                                    int i88 = ~((startUptimeMillis & i82) | (i82 ^ startUptimeMillis));
                                    int i89 = ~(i79 | 32674);
                                    int i90 = ((i89 & i88) | (i88 ^ i89)) * 433;
                                    Object[] objArr11 = new Object[1];
                                    f("踚鹯\udd06ᰏ攔㬙綴㼄㏹Ὃ\ue237ꛝ꼒㒜냘ᅧꭾ", (char) ((i87 ^ i90) + ((i90 & i87) << 1)), "\u0000\u0000\u0000\u0000", 810703184 - (~(-(ViewConfiguration.getDoubleTapTimeout() >> 16))), "冕剙ꈰ챿", objArr11);
                                    Object objInvoke = cls2.getMethod((String) objArr11[0], null).invoke(context, null);
                                    try {
                                        int threadPriority = Process.getThreadPriority(0);
                                        int i91 = -Drawable.resolveOpacity(0, 0);
                                        int id = (int) Thread.currentThread().getId();
                                        int i92 = (i91 * (-209)) + 358642597;
                                        int i93 = ~i91;
                                        int i94 = (~(i93 | (-984687980))) * 210;
                                        int i95 = (i92 & i94) + (i92 | i94);
                                        int i96 = ~id;
                                        int i97 = ~(((-984687980) ^ i96) | ((-984687980) & i96));
                                        int i98 = ~((i93 ^ id) | (i93 & id));
                                        int i99 = -(-(((i97 ^ i98) | (i98 & i97)) * 210));
                                        int i100 = (i95 & i99) + (i95 | i99);
                                        int i101 = ~i91;
                                        int i102 = ~((i101 ^ i96) | (i96 & i101) | 984687979);
                                        int i103 = ~(((-984687980) & i91) | ((-984687980) ^ i91) | id);
                                        int i104 = ((i103 & i102) | (i102 ^ i103)) * 210;
                                        int i105 = (i100 ^ i104) + ((i104 & i100) << 1);
                                        Object[] objArr12 = new Object[1];
                                        f("냹π蕯\udecc戺棏㽶릎㨔뀓擫\ue946\udb0c濿껡抦䪡阞骟숓꿷압论", (char) (((threadPriority ^ 20) + ((threadPriority & 20) << 1)) >> 6), "\u0000\u0000\u0000\u0000", i105, "殙넥\ue53a䪞", objArr12);
                                        Class<?> cls3 = Class.forName((String) objArr12[0]);
                                        Object[] objArr13 = new Object[1];
                                        f("⥉冘\ue04a鵅ⷻ蟬箇辿ﮇ흂\uf53c뺘\uddd0閿", (char) (47748 - (~(-(KeyEvent.getMaxKeyCode() >> 16)))), "\u0000\u0000\u0000\u0000", (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 1, "わ缍蔜躺", objArr13);
                                        try {
                                            Object[] objArr14 = {cls3.getMethod((String) objArr13[0], null).invoke(context, null), 64};
                                            Object[] objArr15 = new Object[1];
                                            g("쯦씸쮇䴪㗝밑\uea79╁┗漽៍鹝补ऋ燷\uf837깓⬚叽\uda7d䱖합뷗ѳ户\uf777龂晒!酁璉䁢☘덕\udbaeꉶ쐔", Color.red(0), objArr15);
                                            Class<?> cls4 = Class.forName((String) objArr15[0]);
                                            int scrollDefaultDelay = ViewConfiguration.getScrollDefaultDelay() >> 16;
                                            int iMyPid = Process.myPid();
                                            int i106 = (scrollDefaultDelay * (-381)) + 3784128;
                                            int i107 = -(-((~scrollDefaultDelay) * (-191)));
                                            int i108 = ((i106 | i107) << 1) - (i106 ^ i107);
                                            int i109 = ~((iMyPid ^ 19709) | (iMyPid & 19709));
                                            int i110 = (i108 - (~(-(-(((i109 & scrollDefaultDelay) | (scrollDefaultDelay ^ i109)) * 191))))) - 1;
                                            int i111 = ~scrollDefaultDelay;
                                            int i112 = ~((i111 & 19709) | (i111 ^ 19709));
                                            int i113 = ~iMyPid;
                                            int i114 = ~((i113 & 19709) | (i113 ^ 19709));
                                            Object[] objArr16 = new Object[1];
                                            f("惾裼\ue560䏮\udcc8\udea8ਁ\ue576꽤䀩\uf6d7蟲ﶖ⪖", (char) ((i110 - (~(-(-(((i112 & i114) | (i112 ^ i114)) * 191))))) - 1), "\u0000\u0000\u0000\u0000", ViewConfiguration.getJumpTapTimeout() >> 16, "旇\u16fcﷅ쉌", objArr16);
                                            Object objInvoke2 = cls4.getMethod((String) objArr16[0], cls, Integer.TYPE).invoke(objInvoke, objArr14);
                                            Object[] objArr17 = new Object[1];
                                            g("硗ߕ砶过쎾\ue72a姈팢縬귐\ue1ae앦㯔쯦螔ꌌᷢ\ue9f7ꖞ腆\uffe7ង䮴彈톆㖚槡㵩뎐厬\u0ff3᭖閡熶", ViewConfiguration.getWindowTouchSlop() >> 8, objArr17);
                                            Class<?> cls5 = Class.forName((String) objArr17[0]);
                                            Object[] objArr18 = new Object[1];
                                            f("\uf77e\udd87쥈鈅圈铅㴆ઽ踐瞆", (char) (Process.myTid() >> 22), "\u0000\u0000\u0000\u0000", Process.myTid() >> 22, "俒\uee5b撴ꈹ", objArr18);
                                            Object[] objArr19 = (Object[]) cls5.getField((String) objArr18[0]).get(objInvoke2);
                                            int length = objArr19.length;
                                            int i115 = 0;
                                            while (i115 < length) {
                                                Object obj = objArr19[i115];
                                                char mirror2 = AndroidCharacter.getMirror('0');
                                                int i116 = (mirror2 & 65488) + (mirror2 | 65488);
                                                Object[] objArr20 = new Object[i3];
                                                g("莨ᱵ菰鐧辉㠒ꉡ齄ꅖ", i116, objArr20);
                                                try {
                                                    Object[] objArr21 = {(String) objArr20[0]};
                                                    Object[] objArr22 = new Object[i3];
                                                    g("䏩ꍤ䎃⭹撱闆户琿\u0cd3ॻ䚲럔|潊₎퇳♀䴆ʔ\uf3f2쑛댬\ueca9ⶤ\uea3c鄺컣侞蠯\uf711꣄榦긍픍諱讶䰊㓬吨ꑕ狠", TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), objArr22);
                                                    Class<?> cls6 = Class.forName((String) objArr22[0]);
                                                    int i117 = -Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING);
                                                    int i118 = i3;
                                                    int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
                                                    int i119 = ~(~i117);
                                                    Object[] objArr23 = objArr19;
                                                    int i120 = ~i117;
                                                    int i121 = ~((i120 ^ iElapsedRealtime) | (i120 & iElapsedRealtime));
                                                    int i122 = (((i117 * (-495)) + 495) - (~(-(-(((i119 ^ i121) | (i121 & i119)) * 992))))) - 1;
                                                    int i123 = ~i120;
                                                    int i124 = ~((i120 & iElapsedRealtime) | (i120 ^ iElapsedRealtime));
                                                    int i125 = (i124 & i123) | (i123 ^ i124);
                                                    int i126 = ~iElapsedRealtime;
                                                    int i127 = (i126 & i117) | (i126 ^ i117);
                                                    int i128 = ~(i127 | (~i127));
                                                    Object[] objArr24 = new Object[i118];
                                                    f("쟁鋴僱減ᛝ簱엨쫤지뿢澗", (char) (((i122 + (((i125 & i128) | (i125 ^ i128)) * (-496))) - (~(((iElapsedRealtime ^ (-1)) | iElapsedRealtime) * 496))) - 1), "\u0000\u0000\u0000\u0000", (-1172038862) - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), "ㄆ␛뺺\ue169", objArr24);
                                                    Object objInvoke3 = cls6.getMethod((String) objArr24[0], cls).invoke(null, objArr21);
                                                    try {
                                                        char c3 = (char) (1767 - (~(-(Process.myPid() >> 22))));
                                                        char mirror3 = AndroidCharacter.getMirror('0');
                                                        int iElapsedRealtime2 = (int) SystemClock.elapsedRealtime();
                                                        int i129 = (mirror3 * 868) - 41664;
                                                        int i130 = ~mirror3;
                                                        Class<String> cls7 = cls;
                                                        int i131 = ~iElapsedRealtime2;
                                                        int i132 = ~((i130 ^ i131) | (i131 & i130));
                                                        int i133 = ~iElapsedRealtime2;
                                                        int i134 = ~((47 ^ i133) | (47 & i133));
                                                        int i135 = ((i132 ^ i134) | (i132 & i134)) * (-867);
                                                        int i136 = ((i129 | i135) << 1) - (i135 ^ i129);
                                                        int i137 = ~mirror3;
                                                        int i138 = ~(i137 | 47);
                                                        int i139 = ~((i137 ^ iElapsedRealtime2) | (i137 & iElapsedRealtime2));
                                                        int i140 = ((i138 ^ i139) | (i139 & i138) | (~(47 | iElapsedRealtime2))) * (-1734);
                                                        int i141 = ((i136 | i140) << 1) - (i136 ^ i140);
                                                        int i142 = (i130 ^ 47) | (i130 & 47);
                                                        int i143 = i137 | (-48);
                                                        int i144 = ((~((i142 & i133) | (i142 ^ i133))) | (~((i143 ^ iElapsedRealtime2) | (i143 & iElapsedRealtime2))) | (~('/' | mirror3 | iElapsedRealtime2))) * 867;
                                                        int i145 = ((i141 | i144) << 1) - (i144 ^ i141);
                                                        Object[] objArr25 = new Object[1];
                                                        f("૦\udde3姿\uf502謹쬨曒ڄ\u0e3b䣣᤻\ufdce湢对娼녻䑩稼䙘퍨劫\ue911\uf300ꮇꐡ㺘꺼鷩", c3, "\u0000\u0000\u0000\u0000", i145, "瓏煥\ue89e伆", objArr25);
                                                        Class<?> cls8 = Class.forName((String) objArr25[0]);
                                                        char c4 = (char) ((-2) - ((-(-(SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)))) ^ (-1)));
                                                        int i146 = (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1));
                                                        int i147 = (i146 * 784) - 1824779788;
                                                        int i148 = (i147 & 1030732645) + (i147 | 1030732645);
                                                        int i149 = ~i146;
                                                        int i150 = (i149 ^ i74) | (i149 & i74);
                                                        int i151 = -(-((~((i150 ^ (-794047926)) | (i150 & (-794047926)))) * (-783)));
                                                        int i152 = ((i148 | i151) << 1) - (i148 ^ i151);
                                                        int i153 = (i149 | (~((i58 ^ (-794047926)) | ((-794047926) & i58)))) * 783;
                                                        int i154 = ((i152 | i153) << 1) - (i152 ^ i153);
                                                        Object[] objArr26 = new Object[1];
                                                        f("䎖嗚㦙㌤鴟ϒ⛽劈夂뿿讧", c4, "\u0000\u0000\u0000\u0000", i154, "䯂ꯊ痐풋", objArr26);
                                                        try {
                                                            Object[] objArr27 = {new ByteArrayInputStream((byte[]) cls8.getMethod((String) objArr26[0], null).invoke(obj, null))};
                                                            Object[] objArr28 = new Object[1];
                                                            g("䏩ꍤ䎃⭹撱闆户琿\u0cd3ॻ䚲럔|潊₎퇳♀䴆ʔ\uf3f2쑛댬\ueca9ⶤ\uea3c鄺컣侞蠯\uf711꣄榦긍픍諱讶䰊㓬吨ꑕ狠", (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), objArr28);
                                                            Class<?> cls9 = Class.forName((String) objArr28[0]);
                                                            Object[] objArr29 = new Object[1];
                                                            g("镎욬锩亵喠ꀱ듌䔶㤠没瞪舡훭કᆜ\ue400\uf0f7⢆㎗옇ዯ훤\uddeb", 16777215 - (~(-(-Color.rgb(0, 0, 0)))), objArr29);
                                                            Object objInvoke4 = cls9.getMethod((String) objArr29[0], InputStream.class).invoke(objInvoke3, objArr27);
                                                            for (int i155 = 0; i155 < 2; i155++) {
                                                                Object obj2 = objArr3[i155];
                                                                try {
                                                                    Object[] objArr30 = new Object[1];
                                                                    g("\uf6f6䖞\uf69c춃㙸涰휨⛶\uf4a5\uef81ᑻ侢땣覰片⦅鍟\uabfc偝\u0b84煄嗖빠헉彳瞂鱧럂㴳ᇰ祥釘ᬀ㏻\ud81d珀車툇", ViewConfiguration.getPressedStateDuration() >> 16, objArr30);
                                                                    Class<?> cls10 = Class.forName((String) objArr30[0]);
                                                                    char cRed = (char) Color.red(0);
                                                                    int i156 = -((byte) KeyEvent.getModifierMetaStateMask());
                                                                    int i157 = ((i156 | (-1445467395)) << 1) - (i156 ^ (-1445467395));
                                                                    Object[] objArr31 = new Object[1];
                                                                    f("폸\u2e70⌘桥퓙皜矢ࢆ킬喰愒䛣\ue0fc燄퍀荤ꅈ⤖ꪴ݄妔孱聺", cRed, "\u0000\u0000\u0000\u0000", i157, "ﺄퟪ\uf1a9፲", objArr31);
                                                                    if (obj2.equals(cls10.getMethod((String) objArr31[0], null).invoke(objInvoke4, null))) {
                                                                        int[] iArr = new int[1];
                                                                        Object[] objArr32 = {new int[]{i}, new int[]{(~(i & 1)) & (i | 1)}, null, iArr};
                                                                        int i158 = 1985365444 + ((i | 882902751) * 376) + (((~(807167970 | i58)) | 77594653) * (-376)) + (((~((-807167971) | i)) | (-79454526)) * 376);
                                                                        int i159 = -(-(i158 * (-590)));
                                                                        int i160 = (((9472 | i159) << 1) - (i159 ^ 9472)) + ((~(((-17) & i158) | ((-17) ^ i158))) * (-1182));
                                                                        int i161 = (-17) | (~i158);
                                                                        int i162 = -(-(((~((i161 & i58) | (i161 ^ i58))) | (~((i158 ^ 16) | (i158 & 16)))) * (-591)));
                                                                        int i163 = ((i160 | i162) << 1) - (i162 ^ i160);
                                                                        int i164 = (i ^ (-17)) | (i & (-17));
                                                                        int i165 = ~i158;
                                                                        int i166 = -(-(((i164 & i165) | (i164 ^ i165)) * 591));
                                                                        int i167 = (i2 - (~(((i163 | i166) << 1) - (i166 ^ i163)))) - 1;
                                                                        int i168 = i167 ^ (i167 << 13);
                                                                        int i169 = i168 >>> 17;
                                                                        int i170 = (i168 | i169) & (~(i168 & i169));
                                                                        int i171 = i170 << 5;
                                                                        iArr[0] = ((~i170) & i171) | ((~i171) & i170);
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
                                                            i115++;
                                                            objArr19 = objArr23;
                                                            cls = cls7;
                                                            i3 = 1;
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
                                            Object[] objArr33 = new Object[4];
                                            objArr33[0] = new int[]{i};
                                            objArr33[1] = new int[]{i};
                                            objArr33[r18] = new int[1];
                                            objArr33[2] = null;
                                            int priority = Thread.currentThread().getPriority();
                                            int i172 = 1974403972 + ((priority | 676971338) * (-50));
                                            int i173 = ~((-17227) | priority);
                                            int i174 = ~priority;
                                            int i175 = i172 + ((i173 | (~((-50724881) | i174))) * 50) + (((~(i174 | 676971338)) | (~((-50742107) | i174)) | 50724880) * 50);
                                            int priority2 = Thread.currentThread().getPriority();
                                            int i176 = i175 * 434;
                                            int i177 = ~priority2;
                                            int i178 = -(-((~(i177 | (r16 ^ i177) | i175)) * 433));
                                            int i179 = (i176 ^ i178) + ((i176 & i178) << 1);
                                            int i180 = ~((~i175) | priority2);
                                            int i181 = -(-((i180 | (r16 ^ i180)) * (-433)));
                                            int i182 = (i179 ^ i181) + ((i181 & i179) << 1);
                                            int i183 = ~(priority2 | (r16 ^ priority2));
                                            int i184 = ~i175;
                                            int i185 = ((i183 & i184) | (i183 ^ i184)) * 433;
                                            int i186 = (i182 ^ i185) + ((i185 & i182) << 1);
                                            int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
                                            int i187 = i186 * 989;
                                            int i188 = i2 * (-987);
                                            int i189 = ((i187 | i188) << 1) - (i187 ^ i188);
                                            int i190 = ~i2;
                                            int i191 = ~iMaxMemory;
                                            int i192 = ~(i190 | i191 | i186);
                                            int i193 = ~((i186 ^ i2) | (i186 & i2) | iMaxMemory);
                                            int i194 = i189 + (((i192 & i193) | (i192 ^ i193)) * 988);
                                            int i195 = ~i2;
                                            int i196 = ((i186 ^ i195) | (i186 & i195)) * (-988);
                                            int i197 = (i194 ^ i196) + ((i194 & i196) << 1);
                                            int i198 = ~((~i186) | i195);
                                            int i199 = ~((iMaxMemory & i190) | (i190 ^ iMaxMemory));
                                            int i200 = (i199 & i198) | (i198 ^ i199);
                                            int i201 = i186 | i191;
                                            int i202 = ~((i2 & i201) | (i201 ^ i2));
                                            int i203 = -(-(((i200 & i202) | (i200 ^ i202)) * 988));
                                            int i204 = ((i197 | i203) << 1) - (i203 ^ i197);
                                            int i205 = (i204 << 13) ^ i204;
                                            int i206 = i205 >>> 17;
                                            int i207 = ((~i205) & i206) | ((~i206) & i205);
                                            ((int[]) objArr33[r18])[0] = i207 ^ (i207 << 5);
                                            return objArr33;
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
                            th = th10;
                            Throwable cause9 = th.getCause();
                            if (cause9 != null) {
                                throw cause9;
                            }
                            throw th;
                        }
                    } catch (Throwable th11) {
                        th = th11;
                    }
                } catch (Throwable unused) {
                    r16 = -1;
                }
            } catch (Throwable unused2) {
            }
        } catch (Throwable unused3) {
            r18 = 3;
        }
    }

    private static void f(String str, char c2, String str2, int i, String str3, Object[] objArr) throws Throwable {
        char[] charArray;
        char[] charArray2;
        int i2 = $10 + 23;
        $11 = i2 % 128;
        int i3 = 2;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        char[] charArray3 = str3 != null ? str3.toCharArray() : str3;
        if (str2 != null) {
            int i4 = $10 + 29;
            $11 = i4 % 128;
            if (i4 % 2 == 0) {
                str2.toCharArray();
                throw null;
            }
            charArray = str2.toCharArray();
        } else {
            charArray = str2;
        }
        char[] cArr = charArray;
        if (str != null) {
            int i5 = $11 + 19;
            $10 = i5 % 128;
            if (i5 % 2 != 0) {
                str.toCharArray();
                throw null;
            }
            charArray2 = str.toCharArray();
        } else {
            charArray2 = str;
        }
        char[] cArr2 = charArray2;
        h hVar = new h();
        int length = charArray3.length;
        char[] cArr3 = new char[length];
        int length2 = cArr.length;
        char[] cArr4 = new char[length2];
        int i10 = 0;
        System.arraycopy(charArray3, 0, cArr3, 0, length);
        System.arraycopy(cArr, 0, cArr4, 0, length2);
        cArr3[0] = (char) (cArr3[0] ^ c2);
        cArr4[2] = (char) (cArr4[2] + ((char) i));
        int length3 = cArr2.length;
        char[] cArr5 = new char[length3];
        hVar.d = 0;
        while (hVar.d < length3) {
            try {
                Object[] objArr2 = {hVar};
                Object objE = e.e(362015621);
                if (objE == null) {
                    objE = e.a((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 840, TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', i10, i10) + 17, (char) ((ViewConfiguration.getScrollDefaultDelay() >> 16) + 59308), -1275604324, false, "s", new Class[]{Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE).invoke(obj, objArr2)).intValue();
                Object[] objArr3 = {hVar};
                Object objE2 = e.e(-700690952);
                if (objE2 == null) {
                    byte b2 = (byte) (-1);
                    byte b3 = (byte) (b2 + 1);
                    objE2 = e.a(TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i10) + 1200, 18 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, i10, i10), (char) (ViewConfiguration.getFadingEdgeLength() >> 16), 1884845281, false, $$c(b2, b3, (byte) (b3 | 6)), new Class[]{Object.class});
                }
                int iIntValue2 = ((Integer) ((Method) objE2).invoke(obj, objArr3)).intValue();
                int i11 = cArr3[hVar.d % 4] * 32718;
                Object[] objArr4 = new Object[3];
                objArr4[i3] = Integer.valueOf(cArr4[iIntValue]);
                objArr4[1] = Integer.valueOf(i11);
                objArr4[i10] = hVar;
                Object objE3 = e.e(2118440965);
                Class cls = Integer.TYPE;
                if (objE3 == null) {
                    byte b4 = (byte) (-1);
                    byte b5 = (byte) (b4 + 1);
                    objE3 = e.a(2138 - ExpandableListView.getPackedPositionType(0L), ExpandableListView.getPackedPositionChild(0L) + 21, (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', i10) + 1), -668933860, false, $$c(b4, b5, (byte) (b5 + 5)), new Class[]{Object.class, cls, cls});
                }
                ((Method) objE3).invoke(null, objArr4);
                int i12 = cArr3[iIntValue2] * 32718;
                int i13 = i3;
                Object[] objArr5 = new Object[i13];
                objArr5[1] = Integer.valueOf(cArr4[iIntValue]);
                objArr5[0] = Integer.valueOf(i12);
                Object objE4 = e.e(-378725242);
                if (objE4 == null) {
                    byte b10 = (byte) (-1);
                    byte b11 = (byte) (b10 + 1);
                    objE4 = e.a(2039 - ImageFormat.getBitsPerPixel(0), ExpandableListView.getPackedPositionChild(r15) + 21, (char) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)) + 1), 1325999519, false, $$c(b10, b11, (byte) (b11 | 14)), new Class[]{cls, cls});
                }
                cArr4[iIntValue2] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                char c3 = hVar.e;
                cArr3[iIntValue2] = c3;
                int i14 = hVar.d;
                cArr5[i14] = (char) (((((long) (c3 ^ cArr2[i14])) ^ (e ^ (-5063132714524906105L))) ^ ((long) ((int) (((long) c) ^ (-5063132714524906105L))))) ^ ((long) ((char) (((long) d) ^ (-5063132714524906105L)))));
                hVar.d = i14 + 1;
                i3 = i13;
                obj = null;
                i10 = 0;
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        }
        objArr[0] = new String(cArr5);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    /* JADX WARN: Code duplicated, block: B:9:0x001c  */
    private static void g(String str, int i, Object[] objArr) throws Throwable {
        Object charArray;
        int i2 = $11 + 119;
        $10 = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 26 / 0;
            if (str != null) {
                charArray = str.toCharArray();
            } else {
                charArray = str;
            }
        } else if (str != null) {
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        q qVar = new q();
        char[] cArrA = q.a(b ^ (-8505602535158831873L), (char[]) charArray, i);
        qVar.b = 4;
        $10 = ($11 + 107) % 128;
        while (true) {
            int i4 = qVar.b;
            if (i4 >= cArrA.length) {
                objArr[0] = new String(cArrA, 4, cArrA.length - 4);
                return;
            }
            int i5 = i4 - 4;
            qVar.e = i5;
            try {
                Object[] objArr2 = {Long.valueOf(cArrA[i4] ^ cArrA[i4 % 4]), Long.valueOf(i5), Long.valueOf(b)};
                Object objE = e.e(-783806121);
                if (objE == null) {
                    int iIndexOf = 1982 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0);
                    int i10 = 20 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1));
                    char cLastIndexOf = (char) ((-1) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0));
                    byte b2 = (byte) (-1);
                    byte b3 = (byte) (b2 + 1);
                    String str$$c = $$c(b2, b3, (byte) (b3 + 1));
                    Class cls = Long.TYPE;
                    objE = e.a(iIndexOf, i10, cLastIndexOf, 1999382606, false, str$$c, new Class[]{cls, cls, cls});
                }
                cArrA[i4] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {qVar, qVar};
                Object objE2 = e.e(-113631497);
                if (objE2 == null) {
                    byte b4 = (byte) (-1);
                    byte b5 = (byte) (b4 + 1);
                    objE2 = e.a(2080 - (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)), 19 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'), (char) ((-16720338) - Color.rgb(0, 0, 0)), 1600006126, false, $$c(b4, b5, b5), new Class[]{Object.class, Object.class});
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
        $$a = new byte[]{53, 95, -118, -67};
        $$b = 91;
    }

    final byte[] encode() throws IOException {
        if (this.permissions.isEmpty()) {
            int i = h;
            int i2 = i + 123;
            a = i2 % 128;
            int i3 = i2 % 2;
            byte[] bArr = new byte[0];
            int i4 = i + 33;
            a = i4 % 128;
            if (i4 % 2 == 0) {
                return bArr;
            }
            throw null;
        }
        FluentOutputStream fluentOutputStreamWriteLength = new FluentOutputStream().write(this.tag.tagDataClearedConstructed()).writeLength((byte) this.permissions.size());
        Iterator<? extends Permission> it = this.permissions.iterator();
        while (it.hasNext()) {
            int i5 = h + 25;
            a = i5 % 128;
            if (i5 % 2 != 0) {
                fluentOutputStreamWriteLength.write(it.next().dataReferenceQualifier());
                throw null;
            }
            fluentOutputStreamWriteLength.write(it.next().dataReferenceQualifier());
            h = (a + 67) % 128;
        }
        return fluentOutputStreamWriteLength.toByteArray();
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            i = h + 45;
        } else {
            if (obj == null || AccessRule.class != obj.getClass() || this.tag.tagClearConstructed() != ((AccessRule) obj).tag.tagClearConstructed()) {
                return false;
            }
            i = h + 95;
        }
        a = i % 128;
        return true;
    }

    final List<? extends Permission> getPermissions() {
        int i = a;
        List<? extends Permission> list = this.permissions;
        int i2 = i + 57;
        h = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 43 / 0;
        }
        return list;
    }

    final SeosTag getTag() {
        int i = h;
        SeosTag seosTag = this.tag;
        int i2 = i + 1;
        a = i2 % 128;
        if (i2 % 2 == 0) {
            return seosTag;
        }
        throw null;
    }

    public final int hashCode() {
        h = (a + 13) % 128;
        int iHashCode = this.tag.hashCode();
        int i = h + 125;
        a = i % 128;
        if (i % 2 == 0) {
            return iHashCode;
        }
        throw null;
    }
}
