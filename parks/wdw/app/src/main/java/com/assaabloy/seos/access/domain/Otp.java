package com.assaabloy.seos.access.domain;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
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
import com.assaabloy.seos.access.internal.util.ArrayUtils;
import com.assaabloy.seos.access.internal.util.DataValidator;
import com.assaabloy.seos.access.internal.util.HexUtils;
import com.assaabloy.seos.access.util.SeosException;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.k;
import com.e.b.m;
import com.e.b.o;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Random;
import java.util.Set;
import org.bouncycastle.asn1.ASN1OutputStream;
import org.bouncycastle.asn1.DEROctetString;
import org.bouncycastle.asn1.DERTaggedObject;

/* JADX INFO: loaded from: classes13.dex */
public class Otp extends WritableSeosObjectBase implements WritableSeosObject {
    public static final SeosTag OTP_TAG = new SeosTag(65351);
    public static final byte[] NEXT_OTP_VALUE_SELECTOR = HexUtils.toBytes("8F80");
    public static final byte[] COUNTER_VALUE_SELECTOR = HexUtils.toBytes("8080");

    /* JADX INFO: renamed from: com.assaabloy.seos.access.domain.Otp$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static char a;
        private static int b;
        private static char c;
        private static char d;
        private static char e;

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
                int r6 = r6 * 3
                int r6 = 4 - r6
                byte[] r0 = com.assaabloy.seos.access.domain.Otp.AnonymousClass1.$$a
                int r7 = r7 * 4
                int r1 = 1 - r7
                int r5 = r5 * 2
                int r5 = r5 + 102
                byte[] r1 = new byte[r1]
                r2 = 0
                int r7 = 0 - r7
                if (r0 != 0) goto L18
                r4 = r6
                r3 = r2
                goto L28
            L18:
                r3 = r2
            L19:
                byte r4 = (byte) r5
                r1[r3] = r4
                if (r3 != r7) goto L24
                java.lang.String r5 = new java.lang.String
                r5.<init>(r1, r2)
                return r5
            L24:
                int r3 = r3 + 1
                r4 = r0[r6]
            L28:
                int r6 = r6 + 1
                int r5 = r5 + r4
                goto L19
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.domain.Otp.AnonymousClass1.$$c(byte, short, short):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            a = (char) 60931;
            d = (char) 63161;
            c = (char) 7238;
            e = (char) 24511;
            b = -2108220307;
        }

        public static Object[] c(Context context, int i, int i2) {
            char c2;
            int i3;
            Class<String> cls = String.class;
            int i4 = 1;
            if (context == null) {
                Object[] objArr = {new int[]{i}, new int[]{i}, null, new int[]{i ^ (i << 5)}};
                int i5 = ~i;
                int i10 = 295076880 + (((~((-137377020) | i5)) | (~((-590336426) | i5))) * (-867)) + (((~((-137377020) | i)) | 2101417 | (~((-590336426) | i))) * (-1734)) + (((~((-2101418) | i5)) | (~((-135275603) | i)) | (~((-588235009) | i))) * 867);
                int i11 = (i10 << 1) - i10;
                int i12 = ((i11 * (-559)) - (~(-(-(i2 * 561))))) - 1;
                int i13 = ~i;
                int i14 = -(-((~((i13 & i11) | (i13 ^ i11))) * (-560)));
                int i15 = (i12 & i14) + (i12 | i14);
                int i16 = ~i2;
                int i17 = (i16 & i11) | (i16 ^ i11);
                int i18 = i15 + ((~((i & i17) | (i17 ^ i))) * (-560));
                int i19 = ~i11;
                int i20 = ~((i19 & i2) | (i19 ^ i2));
                int i21 = ~((i2 & i5) | (i5 ^ i2));
                int i22 = ((i20 & i21) | (i20 ^ i21)) * 560;
                int i23 = (i18 ^ i22) + ((i22 & i18) << 1);
                int i24 = (i23 << 13) ^ i23;
                int i25 = i24 ^ (i24 >>> 17);
                return objArr;
            }
            try {
                int i26 = -(ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1));
                int priority = Thread.currentThread().getPriority();
                c2 = 3;
                int i27 = i26 * (-103);
                int i28 = ((i27 | (-3811)) << 1) - (i27 ^ (-3811));
                int i29 = ~i26;
                int i30 = -(-(((~((i29 & (-38)) | (i29 ^ (-38)))) | (~(((-38) ^ priority) | ((-38) & priority)))) * 104));
                int i31 = (i28 & i30) + (i30 | i28);
                int i32 = ~priority;
                int i33 = (i32 & i26) | (i32 ^ i26);
                int i34 = ((i31 + ((~((i33 & 37) | (i33 ^ 37))) * (-104))) - (~(((i26 ^ priority) | (i26 & priority)) * 104))) - 1;
                try {
                    Object[] objArr2 = new Object[1];
                    f("ꛤ䪙ᗿ\ud8da醷ⶭᣯ횋睄\ue20c洞⚌⌘\udbf6ᚈ꽼\ueeb2Ⲧ\ue085苝㟩繕딳②㼗鮿覱쌎熕팓洞⚌甆릖ꋉ戋龋蹷", i34, objArr2);
                    Object[] objArr3 = (Object[]) Array.newInstance(Class.forName((String) objArr2[0]), 2);
                    int i35 = -(Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1));
                    int i36 = ((i35 | 32) << 1) - (i35 ^ 32);
                    int i37 = (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                    int i38 = ((i37 | 7) << 1) - (i37 ^ 7);
                    int i39 = -Color.blue(0);
                    int i40 = ((i39 | 282) << 1) - (i39 ^ 282);
                    Object[] objArr4 = new Object[1];
                    g("\u0014\u000fￗ￮￨\u0000\ufffe￮\ufff9￨￬\u0019\u000f\u001d\u001a\u0014\u000fￋ\uffef\u0010\r \u0012ￗ\ufffa￨￬\u0019\u000f\u001d\u001a", i36, false, i38, i40, objArr4);
                    try {
                        Object[] objArr5 = {(String) objArr4[0]};
                        int i41 = (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1));
                        int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
                        int i42 = i41 * 399;
                        int i43 = 4;
                        int i44 = (i42 & 15561) + (i42 | 15561);
                        int i45 = ~i41;
                        int i46 = ~((i45 ^ 39) | (i45 & 39));
                        int i47 = ~(((-40) ^ i41) | ((-40) & i41));
                        int i48 = (i46 ^ i47) | (i46 & i47);
                        int i49 = ~(((-40) ^ startElapsedRealtime) | ((-40) & startElapsedRealtime));
                        int i50 = ((i48 ^ i49) | (i48 & i49)) * 398;
                        int i51 = (i44 ^ i50) + ((i50 & i44) << 1);
                        int i52 = -(-((i41 | 39) * (-1194)));
                        int i53 = ((i51 | i52) << 1) - (i52 ^ i51);
                        int i54 = ~startElapsedRealtime;
                        int i55 = ~(((-40) & i54) | ((-40) ^ i54));
                        int i56 = ~i41;
                        int i57 = i55 | (~((i56 & 39) | (i56 ^ 39)));
                        int i58 = ~(((-40) ^ i41) | ((-40) & i41));
                        int i59 = (i53 - (~(((i57 & i58) | (i57 ^ i58)) * 398))) - 1;
                        Object[] objArr6 = new Object[1];
                        f("ꛤ䪙ᗿ\ud8da醷ⶭᣯ횋睄\ue20c洞⚌⌘\udbf6ᚈ꽼\ueeb2Ⲧ\ue085苝㟩繕딳②㼗鮿覱쌎熕팓洞⚌甆릖ꋉ戋龋蹷", i59, objArr6);
                        objArr3[0] = Class.forName((String) objArr6[0]).getDeclaredConstructor(cls).newInstance(objArr5);
                        int i60 = -(-(Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)));
                        int i61 = (i60 ^ 30) + ((i60 & 30) << 1);
                        int iLastIndexOf = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0');
                        int i62 = (iLastIndexOf * 319) - 1902;
                        int i63 = ~iLastIndexOf;
                        int i64 = ~((i63 & i) | (i63 ^ i));
                        int i65 = -(-(((i64 & (-7)) | ((-7) ^ i64)) * (-318)));
                        int i66 = ((i62 | i65) << 1) - (i62 ^ i65);
                        int i67 = ~(((-7) ^ i) | ((-7) & i));
                        int i68 = ~i;
                        int i69 = (i68 ^ iLastIndexOf) | (i68 & iLastIndexOf);
                        int i70 = ~((i69 ^ 6) | (i69 & 6));
                        int i71 = (-7) | i68;
                        int i72 = ~((i71 & iLastIndexOf) | (i71 ^ iLastIndexOf));
                        int i73 = iLastIndexOf | 6;
                        int i74 = ~((i73 & i) | (i73 ^ i));
                        int i75 = i66 + (((i67 ^ i70) | (i67 & i70)) * 318) + (((i74 & i72) | (i72 ^ i74)) * 318);
                        int i76 = -(-(AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)));
                        int i77 = (i76 & 282) + (i76 | 282);
                        Object[] objArr7 = new Object[1];
                        g("ￗ\ufffe\u0000￨￮\u0012 \r\u0010\uffefￋ\u000f\u0014\u001a\u001d\u000f\u0019￬￨\ufff9￮ￗ\u000f\u0014\u001a\u001d\u000f\u0019￬￨\ufffa", i61, true, i75, i77, objArr7);
                        try {
                            Object[] objArr8 = {(String) objArr7[0]};
                            Object[] objArr9 = new Object[1];
                            f("ꛤ䪙ᗿ\ud8da醷ⶭᣯ횋睄\ue20c洞⚌⌘\udbf6ᚈ꽼\ueeb2Ⲧ\ue085苝㟩繕딳②㼗鮿覱쌎熕팓洞⚌甆릖ꋉ戋龋蹷", 37 - (~Gravity.getAbsoluteGravity(0, 0)), objArr9);
                            objArr3[1] = Class.forName((String) objArr9[0]).getDeclaredConstructor(cls).newInstance(objArr8);
                            try {
                                int i78 = -Gravity.getAbsoluteGravity(0, 0);
                                int i79 = (i78 ^ 23) + ((i78 & 23) << 1);
                                int trimmedLength = 4 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING);
                                int i80 = -(-(ViewConfiguration.getTouchSlop() >> 8));
                                int i81 = (i80 & 298) + (i80 | 298);
                                Object[] objArr10 = new Object[1];
                                g("\u000f\u0000\u0013\u000f￼\t\uffff\r\n\u0004\uffff\uffc9\ufffe\n\t\u000f\u0000\t\u000f\uffc9\uffde\n\t", i79, false, trimmedLength, i81, objArr10);
                                Class<?> cls2 = Class.forName((String) objArr10[0]);
                                int i82 = -Color.red(0);
                                int iUptimeMillis = (int) SystemClock.uptimeMillis();
                                int i83 = i82 * 236;
                                int i84 = (i83 ^ 8007) + ((i83 & 8007) << 1);
                                int i85 = ~i82;
                                int i86 = ~iUptimeMillis;
                                int i87 = ~((i85 ^ i86) | (i86 & i85));
                                int i88 = i84 + (((i87 ^ 17) | (i87 & 17)) * (-235));
                                int i89 = ~(i85 | iUptimeMillis);
                                int i90 = ((i89 & 17) | (i89 ^ 17)) * (-470);
                                int i91 = (i88 & i90) + (i90 | i88);
                                int i92 = ~(((-18) & i82) | ((-18) ^ i82));
                                int i93 = ~i82;
                                int i94 = (i93 & 17) | (i93 ^ 17);
                                int i95 = ~((i94 & iUptimeMillis) | (i94 ^ iUptimeMillis));
                                int i96 = ((i95 & i92) | (i92 ^ i95)) * 235;
                                int i97 = (i91 ^ i96) + ((i96 & i91) << 1);
                                int i98 = (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 13;
                                int i99 = -TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0);
                                int i100 = ((i99 | 297) << 1) - (i99 ^ 297);
                                Object[] objArr11 = new Object[1];
                                g("�￩\u0001\u0003�\u0007\uffff�￬\u0010\u0001\u0003\u000e\u0001\u0003�\n", i97, true, i98, i100, objArr11);
                                Object objInvoke = cls2.getMethod((String) objArr11[0], null).invoke(context, null);
                                try {
                                    int iResolveOpacity = Drawable.resolveOpacity(0, 0);
                                    int i101 = iResolveOpacity * 989;
                                    int i102 = ((i101 | (-22701)) << 1) - (i101 ^ (-22701));
                                    int i103 = ~(((-24) ^ i68) | ((-24) & i68) | iResolveOpacity);
                                    int i104 = (iResolveOpacity ^ 23) | (iResolveOpacity & 23);
                                    int i105 = ~((i104 ^ i) | (i104 & i));
                                    int i106 = -(-(((i103 ^ i105) | (i103 & i105)) * 988));
                                    int i107 = ((i102 | i106) << 1) - (i102 ^ i106);
                                    int i108 = -(-(((iResolveOpacity ^ (-24)) | (iResolveOpacity & (-24))) * (-988)));
                                    int i109 = (i107 ^ i108) + ((i108 & i107) << 1);
                                    int i110 = ~((~iResolveOpacity) | (-24));
                                    int i111 = ~(((-24) & i) | ((-24) ^ i));
                                    int i112 = (i111 & i110) | (i110 ^ i111);
                                    int i113 = iResolveOpacity | i68;
                                    int i114 = ~((i113 & 23) | (i113 ^ 23));
                                    int i115 = i109 + (((i114 & i112) | (i112 ^ i114)) * 988);
                                    int keyRepeatTimeout = ViewConfiguration.getKeyRepeatTimeout() >> 16;
                                    int startElapsedRealtime2 = (int) Process.getStartElapsedRealtime();
                                    int i116 = keyRepeatTimeout * (-721);
                                    int i117 = (i116 & (-2884)) + (i116 | (-2884));
                                    int i118 = ~startElapsedRealtime2;
                                    int i119 = ~((~keyRepeatTimeout) | (-5));
                                    int i120 = (i118 ^ i119) | (i118 & i119);
                                    int i121 = ~((keyRepeatTimeout ^ 4) | (keyRepeatTimeout & 4));
                                    int i122 = (i117 - (~(-(-(((i120 ^ i121) | (i120 & i121)) * 1444))))) - 1;
                                    int i123 = ~(keyRepeatTimeout | 4);
                                    int i124 = ~((keyRepeatTimeout ^ startElapsedRealtime2) | (keyRepeatTimeout & startElapsedRealtime2));
                                    int i125 = (i123 ^ i124) | (i123 & i124);
                                    int i126 = ~((startElapsedRealtime2 & 4) | (startElapsedRealtime2 ^ 4));
                                    int i127 = (i122 - (~(-(-(((i126 & i125) | (i125 ^ i126)) * (-1444)))))) - 1;
                                    int i128 = ~keyRepeatTimeout;
                                    int i129 = ~((i128 & 4) | (i128 ^ 4));
                                    int i130 = ~((keyRepeatTimeout & (-5)) | ((-5) ^ keyRepeatTimeout));
                                    int i131 = -(-(((i130 & i129) | (i129 ^ i130)) * 722));
                                    int i132 = ((i127 | i131) << 1) - (i131 ^ i127);
                                    int keyRepeatTimeout2 = ViewConfiguration.getKeyRepeatTimeout() >> 16;
                                    int i133 = keyRepeatTimeout2 * 236;
                                    int i134 = ((i133 | 140358) << 1) - (i133 ^ 140358);
                                    int i135 = ~keyRepeatTimeout2;
                                    int i136 = ~i;
                                    int i137 = ~(i135 | i136);
                                    int i138 = ((i137 ^ 298) | (i137 & 298)) * (-235);
                                    int i139 = (i134 & i138) + (i138 | i134);
                                    int i140 = ~keyRepeatTimeout2;
                                    int i141 = ~((i140 & i) | (i140 ^ i));
                                    int i142 = i139 + (((i141 & 298) | (i141 ^ 298)) * (-470));
                                    int i143 = ~(keyRepeatTimeout2 | (-299));
                                    int i144 = (i135 & 298) | (i135 ^ 298);
                                    int i145 = ~((i144 & i) | (i144 ^ i));
                                    int i146 = ((i143 & i145) | (i143 ^ i145)) * 235;
                                    int i147 = ((i142 | i146) << 1) - (i146 ^ i142);
                                    Object[] objArr12 = new Object[1];
                                    g("\u000f\u0000\u0013\u000f￼\t\uffff\r\n\u0004\uffff\uffc9\ufffe\n\t\u000f\u0000\t\u000f\uffc9\uffde\n\t", i115, false, i132, i147, objArr12);
                                    Class<?> cls3 = Class.forName((String) objArr12[0]);
                                    int i148 = -(ViewConfiguration.getWindowTouchSlop() >> 8);
                                    int iMyTid = Process.myTid();
                                    int i149 = (i148 * (-1939)) + 13594;
                                    int i150 = ~(((-15) ^ i148) | ((-15) & i148));
                                    int i151 = ~iMyTid;
                                    int i152 = ~((i151 ^ 14) | (i151 & 14));
                                    int i153 = ((i150 ^ i152) | (i152 & i150)) * (-970);
                                    int i154 = (i149 & i153) + (i153 | i149);
                                    int i155 = ~i148;
                                    int i156 = -(-((~((i155 ^ 14) | (i155 & 14))) * 1940));
                                    int i157 = (i154 & i156) + (i156 | i154) + (((~((i155 & (-15)) | (i155 ^ (-15)))) | (~(i151 | 14))) * 970);
                                    int i158 = -(-(ViewConfiguration.getPressedStateDuration() >> 16));
                                    Object[] objArr13 = new Object[1];
                                    g("\ufffe\b\u0000\ufffe￭\u0011\u0002\u0004\u0002\n\ufffe￫\u0002\u0004", i157, true, ((i158 | 8) << 1) - (i158 ^ 8), (ViewConfiguration.getDoubleTapTimeout() >> 16) + 296, objArr13);
                                    try {
                                        Object[] objArr14 = {cls3.getMethod((String) objArr13[0], null).invoke(context, null), 64};
                                        int windowTouchSlop = ViewConfiguration.getWindowTouchSlop() >> 8;
                                        int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
                                        int i159 = (windowTouchSlop * (-391)) - 6435;
                                        int i160 = ~(((-34) ^ windowTouchSlop) | ((-34) & windowTouchSlop));
                                        int i161 = (iFreeMemory ^ 33) | (iFreeMemory & 33);
                                        int i162 = ~i161;
                                        int i163 = ((i160 ^ i162) | (i162 & i160)) * (-196);
                                        int i164 = ((i159 | i163) << 1) - (i159 ^ i163);
                                        int i165 = -(-(((windowTouchSlop ^ 33) | (windowTouchSlop & 33)) * 392));
                                        int i166 = ~((~windowTouchSlop) | (-34));
                                        int i167 = ~i161;
                                        int i168 = (i164 & i165) + (i165 | i164) + (((i166 & i167) | (i166 ^ i167)) * 196);
                                        Object[] objArr15 = new Object[1];
                                        f("뵦지\uef3e\ue415\ue321퐰穛൚嶉瑰✘욋㎫ᒕ\u0cd2㌪躜▞迱㆗\ue31d蕶軟周┄뿾窷％샏㦢┄뿾汳锄", i168, objArr15);
                                        Class<?> cls4 = Class.forName((String) objArr15[0]);
                                        int i169 = -TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0);
                                        int i170 = ((i169 | 14) << 1) - (i169 ^ 14);
                                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                                        int i171 = iMakeMeasureSpec * (-337);
                                        int i172 = (i171 & 3051) + (i171 | 3051);
                                        int i173 = ~iMakeMeasureSpec;
                                        int i174 = ~((i173 ^ i136) | (i173 & i136));
                                        int i175 = ~((-10) | iMakeMeasureSpec);
                                        int i176 = (i174 ^ i175) | (i174 & i175);
                                        int i177 = ~((iMakeMeasureSpec ^ i) | (iMakeMeasureSpec & i));
                                        int i178 = -(-(((i176 ^ i177) | (i176 & i177)) * (-338)));
                                        int i179 = ((i172 | i178) << 1) - (i172 ^ i178);
                                        int i180 = -(-((~(i173 | 9)) * 338));
                                        int i181 = ~((i173 & i136) | (i173 ^ i136));
                                        int i182 = (iMakeMeasureSpec & 9) | (iMakeMeasureSpec ^ 9);
                                        int i183 = ~((i182 & i) | (i182 ^ i));
                                        int i184 = (i179 & i180) + (i180 | i179) + (((i181 & i183) | (i181 ^ i183)) * 338);
                                        int i185 = -(ViewConfiguration.getEdgeSlop() >> 16);
                                        int i186 = ((i185 | 297) << 1) - (i185 ^ 297);
                                        Object[] objArr16 = new Object[1];
                                        g("\uffff\u0007�\u0003\u0001￥\n\u0002\u000b\u0003\u0001\u0010￬�", i170, false, i184, i186, objArr16);
                                        Object objInvoke2 = cls4.getMethod((String) objArr16[0], cls, Integer.TYPE).invoke(objInvoke, objArr14);
                                        int edgeSlop = (ViewConfiguration.getEdgeSlop() >> 16) + 30;
                                        int scrollBarSize = ViewConfiguration.getScrollBarSize() >> 8;
                                        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
                                        int i187 = ~scrollBarSize;
                                        int i188 = ~((i187 & 9) | (i187 ^ 9));
                                        int i189 = ((-10) & scrollBarSize) | ((-10) ^ scrollBarSize);
                                        int i190 = ~((i189 & elapsedCpuTime) | (i189 ^ elapsedCpuTime));
                                        int i191 = (((scrollBarSize * 477) - 4275) - (~(-(-(((i188 & i190) | (i188 ^ i190)) * (-476)))))) - 1;
                                        int i192 = (-10) | scrollBarSize;
                                        int i193 = (~((i192 & elapsedCpuTime) | (i192 ^ elapsedCpuTime))) * 952;
                                        int i194 = (i191 ^ i193) + ((i191 & i193) << 1);
                                        int i195 = ~elapsedCpuTime;
                                        int i196 = (i195 & (-10)) | ((-10) ^ i195);
                                        int i197 = -(-((~((scrollBarSize & i196) | (i196 ^ scrollBarSize))) * 476));
                                        int i198 = (i194 ^ i197) + ((i197 & i194) << 1);
                                        int i199 = -(-View.MeasureSpec.getMode(0));
                                        int i200 = (i199 ^ 294) + ((i199 & 294) << 1);
                                        Object[] objArr17 = new Object[1];
                                        g("\u0002\n\u0000\u0006\u0004￨\r\u0005\u000e\u0000\r\u0003\u0011\u000e\b\u0003ￍ\u0002\u000e\r\u0013\u0004\r\u0013ￍ\u000f\fￍ\uffef\u0000", edgeSlop, false, i198, i200, objArr17);
                                        Class<?> cls5 = Class.forName((String) objArr17[0]);
                                        Object[] objArr18 = new Object[1];
                                        g("\u0006\ufff8\u0005\b\u0007\ufff4\u0001\ufffa￼\u0006", 9 - (~(-(Process.myTid() >> 22))), true, 9 - (~(-(-(PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))))), 305 - (~(-View.MeasureSpec.getMode(0))), objArr18);
                                        Object[] objArr19 = (Object[]) cls5.getField((String) objArr18[0]).get(objInvoke2);
                                        int length = objArr19.length;
                                        int i201 = 0;
                                        while (i201 < length) {
                                            Object obj = objArr19[i201];
                                            Object[] objArr20 = new Object[i4];
                                            g("\ufff6\ufffb\ufff4\u001e\uffff", 3 - (~(-ImageFormat.getBitsPerPixel(0))), true, 3 - (~(-(-(KeyEvent.getMaxKeyCode() >> 16)))), KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + ApduCommand.APDU_DATA_MAX_LENGTH, objArr20);
                                            try {
                                                Object[] objArr21 = {(String) objArr20[0]};
                                                int gidForName = Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING);
                                                int i202 = (gidForName & 38) + (gidForName | 38);
                                                Object[] objArr22 = new Object[i4];
                                                f("ꛤ䪙ᗿ\ud8daꡬ䤕飘\udcc8秈즉ы\u2e64䗛䕓ယ㶼推袆ӆ\uf8eb\udc48㴊㛴弿\udb04锌\u196f\udbb3ꥪ䑹膙㣓ⱱꑤﱇ\uea35쌳卅", i202, objArr22);
                                                Class<?> cls6 = Class.forName((String) objArr22[0]);
                                                int scrollDefaultDelay = ViewConfiguration.getScrollDefaultDelay() >> 16;
                                                int i203 = i4;
                                                int iMyUid = Process.myUid();
                                                Object[] objArr23 = objArr19;
                                                int i204 = scrollDefaultDelay * 46;
                                                int i205 = length;
                                                int i206 = ((i204 | 506) << 1) - (i204 ^ 506);
                                                int i207 = ~iMyUid;
                                                int i208 = ~(((-12) ^ i207) | ((-12) & i207));
                                                int i209 = -(-(((scrollDefaultDelay ^ i208) | (i208 & scrollDefaultDelay)) * (-90)));
                                                int i210 = (i206 ^ i209) + ((i209 & i206) << 1);
                                                int i211 = ~((-12) | iMyUid);
                                                int i212 = ~((scrollDefaultDelay ^ 11) | (scrollDefaultDelay & 11));
                                                int i213 = i210 + (((i211 ^ i212) | (i212 & i211)) * (-45));
                                                int i214 = ~scrollDefaultDelay;
                                                int i215 = ~((i214 & iMyUid) | (i214 ^ iMyUid));
                                                int i216 = ((-12) & i215) | ((-12) ^ i215);
                                                int i217 = ~iMyUid;
                                                int i218 = ~((i217 & scrollDefaultDelay) | (i217 ^ scrollDefaultDelay));
                                                int i219 = ((i216 & i218) | (i216 ^ i218)) * 45;
                                                int i220 = (i213 ^ i219) + ((i213 & i219) << 1);
                                                Object[] objArr24 = new Object[i203];
                                                f("┄뿾\uf1bc㋑ᱳ蜼틛鳅甆릖笀恃", i220, objArr24);
                                                Object objInvoke3 = cls6.getMethod((String) objArr24[0], cls).invoke(null, objArr21);
                                                try {
                                                    Object[] objArr25 = new Object[1];
                                                    f("뵦지\uef3e\ue415\ue321퐰穛൚嶉瑰✘욋㎫ᒕ\u0cd2㌪躜▞灪‘ᓮ㻘샏㦢\udd73沷螘ⷊ", 28 - Color.red(0), objArr25);
                                                    Class<?> cls7 = Class.forName((String) objArr25[0]);
                                                    int iKeyCodeFromString = KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING);
                                                    int i221 = i136;
                                                    int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
                                                    int i222 = ~iMaxMemory;
                                                    Class<String> cls8 = cls;
                                                    int i223 = ((-12) ^ iKeyCodeFromString) | ((-12) & iKeyCodeFromString);
                                                    int i224 = (iKeyCodeFromString * (-559)) + 6171 + ((~((i222 ^ iKeyCodeFromString) | (i222 & iKeyCodeFromString))) * (-560)) + ((~((i223 ^ iMaxMemory) | (i223 & iMaxMemory))) * (-560));
                                                    int i225 = ~iKeyCodeFromString;
                                                    int i226 = ~((i225 & 11) | (i225 ^ 11));
                                                    int i227 = ~(i222 | 11);
                                                    int i228 = ((i226 & i227) | (i226 ^ i227)) * 560;
                                                    int i229 = ((i224 | i228) << 1) - (i228 ^ i224);
                                                    Object[] objArr26 = new Object[1];
                                                    f("䣹龜\uf20bﳱꥪ䑹潫嵤ﭻ⿺쌳卅", i229, objArr26);
                                                    try {
                                                        Object[] objArr27 = {new ByteArrayInputStream((byte[]) cls7.getMethod((String) objArr26[0], null).invoke(obj, null))};
                                                        int i230 = -(PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                                                        int iMyTid2 = Process.myTid();
                                                        int i231 = i230 * 69;
                                                        int i232 = (i231 ^ (-2479)) + ((i231 & (-2479)) << 1);
                                                        int i233 = ~i230;
                                                        int i234 = (i233 ^ (-38)) | (i233 & (-38));
                                                        int i235 = ~iMyTid2;
                                                        int i236 = (~((i230 & 37) | (i230 ^ 37))) | (~((i234 & i235) | (i234 ^ i235)));
                                                        int i237 = ~((iMyTid2 & 37) | (iMyTid2 ^ 37));
                                                        int i238 = i232 + (((i236 & i237) | (i236 ^ i237)) * (-68));
                                                        int i239 = (i233 ^ i235) | (i233 & i235);
                                                        int i240 = -(-((~((i239 & 37) | (i239 ^ 37))) * (-68)));
                                                        int i241 = (i238 & i240) + (i240 | i238);
                                                        int i242 = ~((-38) | i235);
                                                        int i243 = ((i242 & i233) | (i233 ^ i242)) * 68;
                                                        int i244 = ((i241 | i243) << 1) - (i243 ^ i241);
                                                        Object[] objArr28 = new Object[1];
                                                        f("ꛤ䪙ᗿ\ud8daꡬ䤕飘\udcc8秈즉ы\u2e64䗛䕓ယ㶼推袆ӆ\uf8eb\udc48㴊㛴弿\udb04锌\u196f\udbb3ꥪ䑹膙㣓ⱱꑤﱇ\uea35쌳卅", i244, objArr28);
                                                        Class<?> cls9 = Class.forName((String) objArr28[0]);
                                                        int i245 = -(TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
                                                        int i246 = (-965) - (~(-(-(i245 * (-963)))));
                                                        int i247 = (i246 ^ 18335) + ((i246 & 18335) << 1);
                                                        int i248 = ~i245;
                                                        int i249 = ~(((-20) & i) | ((-20) ^ i));
                                                        int i250 = ((i248 & i249) | (i248 ^ i249)) * (-964);
                                                        int i251 = ((i247 | i250) << 1) - (i250 ^ i247);
                                                        int i252 = ((~((i245 & (-20)) | ((-20) ^ i245))) | (~((-20) | i221))) * (-964);
                                                        int i253 = (i251 ^ i252) + ((i252 & i251) << 1);
                                                        Object[] objArr29 = new Object[1];
                                                        f("┄뿾괧㝉ﭻ⿺ꥪ䑹\ue1a1鸛推袆뻡撜㳽법ᇆ綥笀恃", i253, objArr29);
                                                        Object objInvoke4 = cls9.getMethod((String) objArr29[0], InputStream.class).invoke(objInvoke3, objArr27);
                                                        int i254 = 0;
                                                        while (i254 < 2) {
                                                            Object obj2 = objArr3[i254];
                                                            try {
                                                                Object[] objArr30 = new Object[1];
                                                                f("ꛤ䪙ᗿ\ud8daꡬ䤕飘\udcc8秈즉ы\u2e64䗛䕓ယ㶼推袆㼗鮿覱쌎\ueb33絶\udc48㴊㛴弿\udb04锌\u196f\udbb3ꥪ䑹", 33 - (~(-(-KeyEvent.getDeadChar(0, 0)))), objArr30);
                                                                Class<?> cls10 = Class.forName((String) objArr30[0]);
                                                                int i255 = -TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0');
                                                                int i256 = (i255 & 22) + (i255 | 22);
                                                                Object[] objArr31 = new Object[1];
                                                                f("┄뿾祩\uf4b6⍭䩗\uf289ⵇⱱꑤठ곃딳②ヲꨭ텒⛂\u2cf8\uf0ea氺ﳎफ़큫", i256, objArr31);
                                                                if (obj2.equals(cls10.getMethod((String) objArr31[0], null).invoke(objInvoke4, null))) {
                                                                    Object[] objArr32 = new Object[i43];
                                                                    objArr32[0] = new int[]{i};
                                                                    objArr32[1] = new int[]{(i & (-2)) | (i221 & 1)};
                                                                    objArr32[3] = new int[1];
                                                                    objArr32[2] = null;
                                                                    int i257 = 1447509538 + (((~((-180557426) | i221)) | (-547156020)) * (-865)) + ((~(i | 180557425)) * 865) + (((~(i221 | 180557425)) | (~((-547156020) | i221))) * 865);
                                                                    int i258 = ((-11457) - (~(-(-(i257 * 1435))))) + ((i257 | (-17)) * (-1434));
                                                                    int i259 = (i257 ^ 16) | (i257 & 16);
                                                                    int i260 = (~(i221 | i257)) | (~i259);
                                                                    int i261 = ~i257;
                                                                    int i262 = (i261 & (-17)) | ((-17) ^ i261);
                                                                    int i263 = ~((i262 & i) | (i262 ^ i));
                                                                    int i264 = (i258 - (~(((i260 & i263) | (i260 ^ i263)) * 717))) - 1;
                                                                    int i265 = ~i257;
                                                                    int i266 = (~((i265 & (-17)) | ((-17) ^ i265) | i68)) | (~i259);
                                                                    int i267 = ~((i257 & i) | (i257 ^ i));
                                                                    int i268 = (i264 - (~(((i266 & i267) | (i266 ^ i267)) * 717))) - 1;
                                                                    int iMaxMemory2 = (int) Runtime.getRuntime().maxMemory();
                                                                    int i269 = i268 * 624;
                                                                    int i270 = -(-(i2 * (-622)));
                                                                    int i271 = ((i269 | i270) << 1) - (i269 ^ i270);
                                                                    int i272 = ~i2;
                                                                    int i273 = (i272 ^ i268) | (i272 & i268);
                                                                    int i274 = (i271 - (~((~((i273 & iMaxMemory2) | (i273 ^ iMaxMemory2))) * 623))) - 1;
                                                                    int i275 = ~iMaxMemory2;
                                                                    int i276 = ~i268;
                                                                    int i277 = ~((i276 & i2) | (i276 ^ i2));
                                                                    int i278 = -(-(((i275 & i277) | (i275 ^ i277)) * (-623)));
                                                                    int i279 = ((i274 | i278) << 1) - (i278 ^ i274);
                                                                    int i280 = (~((i272 & iMaxMemory2) | (i272 ^ iMaxMemory2))) | (~((i272 ^ i268) | (i272 & i268)));
                                                                    int i281 = ~((i268 & iMaxMemory2) | (i268 ^ iMaxMemory2));
                                                                    int i282 = -(-(((i281 & i280) | (i280 ^ i281)) * 623));
                                                                    int i283 = ((i279 | i282) << 1) - (i282 ^ i279);
                                                                    int i284 = i283 << 13;
                                                                    int i285 = (i284 & (~i283)) | ((~i284) & i283);
                                                                    int i286 = i285 ^ (i285 >>> 17);
                                                                    int i287 = i286 << 5;
                                                                    ((int[]) objArr32[3])[0] = (i286 | i287) & (~(i286 & i287));
                                                                    return objArr32;
                                                                }
                                                                i254 = ((i254 | 1) << 1) - (i254 ^ 1);
                                                                i43 = 4;
                                                            } catch (Throwable th2) {
                                                                Throwable cause = th2.getCause();
                                                                if (cause != null) {
                                                                    throw cause;
                                                                }
                                                                throw th2;
                                                            }
                                                        }
                                                        i201++;
                                                        objArr19 = objArr23;
                                                        length = i205;
                                                        i136 = i221;
                                                        cls = cls8;
                                                        i4 = 1;
                                                        i43 = 4;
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
                                        i3 = i43;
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
                    i3 = 4;
                    Object[] objArr33 = new Object[i3];
                    objArr33[0] = new int[]{i};
                    objArr33[1] = new int[]{i};
                    objArr33[c2] = new int[1];
                    objArr33[2] = null;
                    int elapsedCpuTime2 = (int) Process.getElapsedCpuTime();
                    int i288 = 2037728308 + (((~((-732168487) | elapsedCpuTime2)) | (~((~elapsedCpuTime2) | (-4455042)))) * (-318)) + (((~(733217078 | elapsedCpuTime2)) | (-737672120)) * (-318)) + (((~(elapsedCpuTime2 | (-733217079))) | 5503633) * 318);
                    int i289 = i288 * 302;
                    int i290 = (~((i288 ^ i) | (i288 & i))) * (-301);
                    int i291 = ((i289 | i290) << 1) - (i289 ^ i290);
                    int i292 = ~i288;
                    int i293 = ~((i292 ^ i) | (i292 & i));
                    int i294 = ~(~i);
                    int i295 = ((i294 & i293) | (i293 ^ i294)) * (-301);
                    int i296 = ((i291 | i295) << 1) - (i295 ^ i291);
                    int i297 = -(-(i292 * 301));
                    int i298 = ((i296 | i297) << 1) - (i297 ^ i296);
                    int i299 = (i2 & i298) + (i2 | i298);
                    int i300 = i299 ^ (i299 << 13);
                    int i301 = i300 >>> 17;
                    int i302 = (i300 | i301) & (~(i300 & i301));
                    int i303 = i302 << 5;
                    ((int[]) objArr33[c2])[0] = (i302 | i303) & (~(i302 & i303));
                    return objArr33;
                }
            } catch (Throwable unused2) {
                c2 = 3;
            }
            Object[] objArr34 = new Object[i3];
            objArr34[0] = new int[]{i};
            objArr34[1] = new int[]{i};
            objArr34[c2] = new int[1];
            objArr34[2] = null;
            int elapsedCpuTime3 = (int) Process.getElapsedCpuTime();
            int i2810 = 2037728308 + (((~((-732168487) | elapsedCpuTime3)) | (~((~elapsedCpuTime3) | (-4455042)))) * (-318)) + (((~(733217078 | elapsedCpuTime3)) | (-737672120)) * (-318)) + (((~(elapsedCpuTime3 | (-733217079))) | 5503633) * 318);
            int i2811 = i2810 * 302;
            int i2910 = (~((i2810 ^ i) | (i2810 & i))) * (-301);
            int i2911 = ((i2811 | i2910) << 1) - (i2811 ^ i2910);
            int i2912 = ~i2810;
            int i2913 = ~((i2912 ^ i) | (i2912 & i));
            int i2914 = ~(~i);
            int i2915 = ((i2914 & i2913) | (i2913 ^ i2914)) * (-301);
            int i2916 = ((i2911 | i2915) << 1) - (i2915 ^ i2911);
            int i2917 = -(-(i2912 * 301));
            int i2918 = ((i2916 | i2917) << 1) - (i2917 ^ i2916);
            int i2919 = (i2 & i2918) + (i2 | i2918);
            int i304 = i2919 ^ (i2919 << 13);
            int i305 = i304 >>> 17;
            int i306 = (i304 | i305) & (~(i304 & i305));
            int i307 = i306 << 5;
            ((int[]) objArr34[c2])[0] = (i306 | i307) & (~(i306 & i307));
            return objArr34;
        }

        private static void f(String str, int i, Object[] objArr) throws Throwable {
            $11 = ($10 + 41) % 128;
            char[] charArray = str != null ? str.toCharArray() : str;
            k kVar = new k();
            char[] cArr = new char[charArray.length];
            int i2 = 0;
            kVar.c = 0;
            int i3 = 2;
            char[] cArr2 = new char[2];
            while (true) {
                int i4 = kVar.c;
                if (i4 >= charArray.length) {
                    objArr[0] = new String(cArr, 0, i);
                    return;
                }
                cArr2[i2] = charArray[i4];
                char c2 = 1;
                cArr2[1] = charArray[i4 + 1];
                int i5 = 58224;
                int i10 = i2;
                while (i10 < 16) {
                    char c3 = cArr2[c2];
                    char c4 = cArr2[i2];
                    char c5 = c2;
                    int i11 = (c4 + i5) ^ ((c4 << 4) + ((char) (((long) c) ^ (-6802317001536085062L))));
                    int i12 = c4 >>> 5;
                    try {
                        Object[] objArr2 = new Object[4];
                        objArr2[3] = Integer.valueOf(e);
                        objArr2[i3] = Integer.valueOf(i12);
                        objArr2[c5] = Integer.valueOf(i11);
                        objArr2[i2] = Integer.valueOf(c3);
                        Object objE = e.e(477003056);
                        Class cls = Integer.TYPE;
                        int i13 = i3;
                        if (objE == null) {
                            byte b2 = (byte) i2;
                            objE = e.a(2001 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', i2) + 20, (char) ((ViewConfiguration.getDoubleTapTimeout() >> 16) + 36921), -1173732311, false, $$c((byte) 6, b2, b2), new Class[]{cls, cls, cls, cls});
                        }
                        char cCharValue = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                        cArr2[c5] = cCharValue;
                        char c10 = cArr2[i2];
                        int i14 = (cCharValue + i5) ^ ((cCharValue << 4) + ((char) (((long) a) ^ (-6802317001536085062L))));
                        int i15 = cCharValue >>> 5;
                        Object[] objArr3 = new Object[4];
                        objArr3[3] = Integer.valueOf(d);
                        objArr3[i13] = Integer.valueOf(i15);
                        objArr3[c5] = Integer.valueOf(i14);
                        objArr3[i2] = Integer.valueOf(c10);
                        Object objE2 = e.e(477003056);
                        if (objE2 == null) {
                            int i16 = i2;
                            byte b3 = (byte) i16;
                            objE2 = e.a(TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, i16) + 2001, TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i16, i16) + 20, (char) ((ViewConfiguration.getPressedStateDuration() >> 16) + 36921), -1173732311, false, $$c((byte) 6, b3, b3), new Class[]{cls, cls, cls, cls});
                        }
                        cArr2[0] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                        i5 -= 40503;
                        i10++;
                        $10 = ($11 + 77) % 128;
                        c2 = c5;
                        i3 = i13;
                        i2 = 0;
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                }
                int i17 = i3;
                char c11 = c2;
                int i18 = kVar.c;
                cArr[i18] = cArr2[0];
                cArr[i18 + 1] = cArr2[c11];
                Object[] objArr4 = new Object[i17];
                objArr4[c11] = kVar;
                objArr4[0] = kVar;
                Object objE3 = e.e(-295223994);
                if (objE3 == null) {
                    objE3 = e.a(921 - AndroidCharacter.getMirror('0'), (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 16, (char) (52122 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))), 1208157279, false, "t", new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
                i3 = i17;
                i2 = 0;
            }
        }

        /* JADX WARN: Code duplicated, block: B:41:0x0180  */
        /* JADX WARN: Code duplicated, block: B:42:0x0181  */
        private static void g(String str, int i, boolean z, int i2, int i3, Object[] objArr) throws Throwable {
            char[] charArray;
            int i4;
            Throwable cause;
            int i5;
            int i10 = 0;
            if (str != null) {
                int i11 = $10 + 11;
                $11 = i11 % 128;
                if (i11 % 2 == 0) {
                    charArray = str.toCharArray();
                    int i12 = 15 / 0;
                } else {
                    charArray = str.toCharArray();
                }
            } else {
                charArray = str;
            }
            char[] cArr = charArray;
            m mVar = new m();
            char[] cArr2 = new char[i];
            mVar.d = 0;
            while (true) {
                int i13 = mVar.d;
                if (i13 >= i) {
                    break;
                }
                char c2 = cArr[i13];
                mVar.e = c2;
                char c3 = (char) (i3 + c2);
                cArr2[i13] = c3;
                try {
                    Object[] objArr2 = new Object[2];
                    objArr2[1] = Integer.valueOf(b);
                    objArr2[i10] = Integer.valueOf(c3);
                    Object objE = e.e(-1799938123);
                    if (objE == null) {
                        int windowTouchSlop = (ViewConfiguration.getWindowTouchSlop() >> 8) + 1274;
                        int modifierMetaStateMask = 18 - ((byte) KeyEvent.getModifierMetaStateMask());
                        char c4 = (char) ((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) - 1);
                        i5 = 224540892;
                        byte b2 = (byte) i10;
                        byte b3 = b2;
                        String str$$c = $$c(b2, b3, b3);
                        Class cls = Integer.TYPE;
                        objE = e.a(windowTouchSlop, modifierMetaStateMask, c4, 852698796, false, str$$c, new Class[]{cls, cls});
                    } else {
                        i5 = 224540892;
                    }
                    cArr2[i13] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    Object[] objArr3 = new Object[2];
                    objArr3[1] = mVar;
                    objArr3[i10] = mVar;
                    Object objE2 = e.e(i5);
                    if (objE2 == null) {
                        int iRed = 1161 - Color.red(i10);
                        int minimumFlingVelocity = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 19;
                        char tapTimeout = (char) (4786 - (ViewConfiguration.getTapTimeout() >> 16));
                        byte b4 = (byte) ($$b & 3);
                        byte b5 = (byte) (b4 - 1);
                        objE2 = e.a(iRed, minimumFlingVelocity, tapTimeout, -1425669691, false, $$c(b4, b5, b5), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE2).invoke(null, objArr3);
                    i10 = i10;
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
            int i14 = i10;
            if (i2 > 0) {
                mVar.c = i2;
                char[] cArr3 = new char[i];
                i4 = i14;
                System.arraycopy(cArr2, i4, cArr3, i4, i);
                int i15 = mVar.c;
                System.arraycopy(cArr3, i4, cArr2, i - i15, i15);
                int i16 = mVar.c;
                System.arraycopy(cArr3, i16, cArr2, i4, i - i16);
                $10 = ($11 + 105) % 128;
            } else {
                i4 = i14;
            }
            if (z) {
                char[] cArr4 = new char[i];
                mVar.d = i4;
                while (true) {
                    int i17 = mVar.d;
                    if (i17 >= i) {
                        break;
                    }
                    cArr4[i17] = cArr2[(i - i17) - 1];
                    Object[] objArr4 = {mVar, mVar};
                    Object objE3 = e.e(224540892);
                    if (objE3 == null) {
                        int iKeyCodeFromString = KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 1161;
                        int scrollBarSize = 19 - (ViewConfiguration.getScrollBarSize() >> 8);
                        char cIndexOf = (char) (4786 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0));
                        byte b10 = (byte) ($$b & 3);
                        byte b11 = (byte) (b10 - 1);
                        objE3 = e.a(iKeyCodeFromString, scrollBarSize, cIndexOf, -1425669691, false, $$c(b10, b11, b11), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                    $10 = ($11 + 69) % 128;
                }
                cArr2 = cArr4;
            }
            objArr[0] = new String(cArr2);
        }

        static void init$0() {
            $$a = new byte[]{104, -108, 33, 122};
            $$b = 37;
        }
    }

    public static class OtpParser implements Parsable<Otp> {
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

        /* JADX WARN: Code duplicated, block: B:10:0x0028  */
        /* JADX WARN: Code duplicated, block: B:8:0x0022  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:11:0x0031). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0028
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$e(byte r6, byte r7, short r8) {
            /*
                byte[] r0 = com.assaabloy.seos.access.domain.Otp.OtpParser.$$c
                int r7 = r7 * 2
                int r1 = 1 - r7
                int r6 = r6 * 2
                int r6 = 3 - r6
                int r8 = 111 - r8
                byte[] r1 = new byte[r1]
                r2 = 0
                int r7 = 0 - r7
                if (r0 != 0) goto L17
                r3 = r0
                r4 = r2
                r0 = r6
                goto L31
            L17:
                r3 = r8
                r8 = r6
                r6 = r3
                r3 = r2
            L1b:
                byte r4 = (byte) r6
                int r8 = r8 + 1
                r1[r3] = r4
                if (r3 != r7) goto L28
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L28:
                int r3 = r3 + 1
                r4 = r0[r8]
                r5 = r0
                r0 = r8
                r8 = r4
                r4 = r3
                r3 = r5
            L31:
                int r8 = -r8
                int r6 = r6 + r8
                r8 = r0
                r0 = r3
                r3 = r4
                goto L1b
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.domain.Otp.OtpParser.$$e(byte, byte, short):java.lang.String");
        }

        static {
            init$1();
            $10 = 0;
            $11 = 1;
            init$0();
            d = 0;
            a = 1;
            e = new char[]{51593, 3097, 17074, 39239, 57339, 5530, 26678, 44703, 58739, 15120, 29104, 46153, 35577, 49301, 1838, 23959, 36955, 54792, 11432, 25425, 47585, 65435, 12854, 7408, 55661, 38877, 19467, 2715, 49404, 48449, 31655, 12300, 61025, 42197, 24875, 24460, 5610, 53868, 34984, 17665, 887, 1428, 49156, 36527, 21850, 5094, 55687, 42027, 25218, 10606, 63245, 48557, 30804, 18148, 3208, 52019, 37258, 23669, 6679, 57589, 44921, 30185, 13198, 65075, 50389, 33662, 18707, 6055, 53849, 39166, 26264, 11550, 60378, 46707, 31973, 62629, 12592, 32668, 42105, 58060, 62700, 12601, 32649, 42109, 58000, 10417, 21783, 37875, 55375, 1659, 19609, 35194, 47068, 64948, 14940, 24822, 44374, 60206, 4504, 24169, 33992, 49833, 3851, 13798, 29262, 47210, 59031, 9061, 62641, 12595, 32723, 42106, 58074, 10426, 21772, 37885, 55388, 1589, 19607, 35194, 47058, 50980};
            c = -5873539996686405284L;
        }

        OtpParser() {
        }

        /* JADX WARN: Code duplicated, block: B:38:0x06f7  */
        /* JADX WARN: Code duplicated, block: B:40:0x06fd  */
        /* JADX WARN: Code duplicated, block: B:60:0x0995  */
        public static Object[] d(Context context, int i, int i2, int i3) throws Throwable {
            Object[] objArr;
            boolean zEquals;
            int i4 = (d + 95) % 128;
            a = i4;
            if (context == null) {
                d = (((i4 | 21) << 1) - (i4 ^ 21)) % 128;
                Object[] objArr2 = {new int[]{i}, new int[]{i}, null, new int[1]};
                int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
                int i5 = ~iMaxMemory;
                int i10 = (-2135432694) + (((~((-525005515) | i5)) | 323674112) * 98) + (((~(i5 | (-202707931))) | (-525005515) | (~(202707930 | iMaxMemory))) * (-49)) + (((~(iMaxMemory | (-525005515))) | (-526382043)) * 49);
                int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
                int i11 = ~i10;
                int i12 = ~iElapsedRealtime;
                int i13 = ~((i12 & i11) | (i11 ^ i12));
                int i14 = ~(i10 | iElapsedRealtime);
                int i15 = (((i10 * 832) - (~(-(-(((i13 & i14) | (i13 ^ i14)) * (-831)))))) - 1) + ((~(i11 | iElapsedRealtime)) * (-1662));
                int i16 = ~iElapsedRealtime;
                int i17 = ~(i16 | ((-1) ^ i16));
                int i18 = ~iElapsedRealtime;
                int i19 = (i17 & i18) | (i17 ^ i18);
                int i20 = ~((iElapsedRealtime & i10) | (i10 ^ iElapsedRealtime));
                int i21 = (i3 - (~(-(-(i15 + (((i20 & i19) | (i19 ^ i20)) * 831)))))) - 1;
                int i22 = i21 << 13;
                int i23 = ((~i21) & i22) | ((~i22) & i21);
                int i24 = i23 >>> 17;
                int i25 = (i23 | i24) & (~(i23 & i24));
                ((int[]) objArr2[3])[0] = i25 ^ (i25 << 5);
                return objArr2;
            }
            try {
                int i26 = 0 - (~(-(-((byte) KeyEvent.getModifierMetaStateMask()))));
                int i27 = -(ViewConfiguration.getKeyRepeatTimeout() >> 16);
                int i28 = i27 * 989;
                int i29 = (i28 & (-22701)) + (i28 | (-22701));
                int i30 = ~i;
                int i31 = ~((-24) | i30 | i27);
                int i32 = ~((i27 ^ 23) | (i27 & 23) | i);
                int i33 = -(-(((i31 ^ i32) | (i31 & i32)) * 988));
                int i34 = (i29 & i33) + (i33 | i29);
                int i35 = -(-(((i27 ^ (-24)) | (i27 & (-24))) * (-988)));
                int i36 = ((i34 | i35) << 1) - (i35 ^ i34);
                int i37 = ~i27;
                int i38 = ~((i37 & (-24)) | (i37 ^ (-24)));
                int i39 = ~(((-24) ^ i) | ((-24) & i));
                int i40 = (i38 ^ i39) | (i38 & i39);
                int i41 = ~((i30 ^ i27) | (i27 & i30) | 23);
                int i42 = ((i40 & i41) | (i40 ^ i41)) * 988;
                int i43 = ((i36 | i42) << 1) - (i42 ^ i36);
                char mirror = AndroidCharacter.getMirror('0');
                int i44 = (mirror * 65117) + 6572231;
                int i45 = -(-((~((i ^ 15611) | (i & 15611))) * 420));
                int i46 = (i44 ^ i45) + ((i45 & i44) << 1);
                int i47 = ((~mirror) | 15611) * (-420);
                int i48 = (i46 ^ i47) + ((i47 & i46) << 1);
                int i49 = ~mirror;
                int i50 = ~((i49 & (-15612)) | (i49 ^ (-15612)));
                int i51 = ~((i30 ^ 15611) | (i30 & 15611));
                int i52 = ((i50 & i51) | (i50 ^ i51)) * 420;
                Object[] objArr3 = new Object[1];
                f(i26, i43, (char) ((i48 & i52) + (i52 | i48)), objArr3);
                Class<?> cls = Class.forName((String) objArr3[0]);
                int i53 = -(ViewConfiguration.getKeyRepeatDelay() >> 16);
                int iActiveCount = Thread.activeCount();
                int i54 = ~iActiveCount;
                int i55 = ~(((-24) ^ i54) | ((-24) & i54));
                int i56 = ~(((-24) ^ i53) | ((-24) & i53));
                int i57 = ((i53 * 465) - 10649) + (((i55 ^ i56) | (i56 & i55) | (~((i54 & i53) | (i54 ^ i53)))) * 464);
                int i58 = ~i53;
                int i59 = (i58 & iActiveCount) | (iActiveCount ^ i58);
                int i60 = ((i59 & (-24)) | (i59 ^ (-24))) * (-464);
                int i61 = (i57 & i60) + (i60 | i57);
                int i62 = ~(((-24) ^ i53) | ((-24) & i53));
                int i63 = ~((i53 & iActiveCount) | (i53 ^ iActiveCount));
                int i64 = ((i62 & i63) | (i62 ^ i63)) * 464;
                int i65 = (i61 & i64) + (i64 | i61);
                int i66 = -Color.rgb(0, 0, 0);
                int i67 = i66 * 165;
                int i68 = ~(i30 | (-16777198));
                int i69 = (((i67 | (-1560284022)) << 1) - (i67 ^ (-1560284022))) + (((i68 & i66) | (i66 ^ i68)) * (-328));
                int i70 = -(-(((i66 ^ i) | (i66 & i)) * 164));
                int i71 = ((i69 | i70) << 1) - (i70 ^ i69);
                int i72 = ~i66;
                int i73 = ~((i72 ^ 16777197) | (i72 & 16777197));
                int i74 = ~((16777197 ^ i) | (16777197 & i));
                int i75 = (i73 ^ i74) | (i73 & i74);
                int i76 = i66 | i30;
                int i77 = ~((i76 & (-16777198)) | (i76 ^ (-16777198)));
                int i78 = -(-(((i77 & i75) | (i75 ^ i77)) * 164));
                int i79 = (i71 & i78) + (i78 | i71);
                int i80 = -(ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                int i81 = ~i80;
                int i82 = (((i80 * 236) + 28013196) - (~(-(-(((~((i81 ^ i30) | (i81 & i30))) | 59476) * (-235)))))) - 1;
                int i83 = ~i80;
                int i84 = ~((i83 ^ i) | (i83 & i));
                int i85 = -(-(((i84 ^ 59476) | (i84 & 59476)) * (-470)));
                int i86 = (i81 ^ 59476) | (i81 & 59476);
                char c2 = (char) (((((i82 | i85) << 1) - (i82 ^ i85)) - (~(((~((i80 & (-59477)) | ((-59477) ^ i80))) | (~((i86 & i) | (i86 ^ i)))) * 235))) - 1);
                Object[] objArr4 = new Object[1];
                f(i65, i79, c2, objArr4);
                Object objInvoke = cls.getMethod((String) objArr4[0], null).invoke(context, null);
                int i87 = -(Process.myPid() >> 22);
                int i88 = (i87 ^ 41) + ((i87 & 41) << 1);
                int scrollBarSize = ViewConfiguration.getScrollBarSize() >> 8;
                int i89 = scrollBarSize * (-519);
                int i90 = (i89 & 17714) + (i89 | 17714);
                int i91 = ~scrollBarSize;
                int i92 = (i91 ^ (-35)) | (i91 & (-35));
                int i93 = ~i;
                int i94 = ~((i92 & i93) | (i92 ^ i93));
                int i95 = ~((i ^ 34) | (i & 34));
                int i96 = ((i94 ^ i95) | (i94 & i95)) * 520;
                int i97 = (i90 & i96) + (i90 | i96) + (((~((scrollBarSize ^ i) | (scrollBarSize & i))) | (~(((-35) ^ i30) | ((-35) & i30)))) * (-1040));
                int i98 = ~((i91 & i30) | (i91 ^ i30));
                int i99 = ~(((-35) ^ scrollBarSize) | ((-35) & scrollBarSize));
                int i100 = (i98 & i99) | (i98 ^ i99);
                int i101 = ~(scrollBarSize | i);
                int i102 = -(-(((i101 & i100) | (i100 ^ i101)) * 520));
                Object[] objArr5 = new Object[1];
                f(i88, (i97 & i102) + (i102 | i97), (char) (61749 - (~(-(-(ViewConfiguration.getFadingEdgeLength() >> 16))))), objArr5);
                Class<?> cls2 = Class.forName((String) objArr5[0]);
                int i103 = (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 75;
                int threadPriority = Process.getThreadPriority(0);
                int id = (int) Thread.currentThread().getId();
                int i104 = -(-(threadPriority * (-565)));
                int i105 = (11340 & i104) + (i104 | 11340);
                int i106 = ~(((-21) & threadPriority) | ((-21) ^ threadPriority));
                int i107 = ~(((-21) ^ id) | ((-21) & id));
                int i108 = -(-(((i106 ^ i107) | (i106 & i107)) * (-566)));
                int i109 = ~threadPriority;
                int i110 = (((i105 ^ i108) + ((i105 & i108) << 1)) - (~(-(-((~(i109 | 20)) * 566))))) - 1;
                int i111 = i109 | (-21);
                int i112 = (~((i111 & id) | (i111 ^ id))) * 566;
                int i113 = -(((i110 & i112) + (i112 | i110)) >> 6);
                int i114 = ((i113 | 5) << 1) - (i113 ^ 5);
                int i115 = -AndroidCharacter.getMirror('0');
                int iUptimeMillis = (int) SystemClock.uptimeMillis();
                int i116 = i115 * 471;
                int i117 = (i116 & 22608) + (i116 | 22608) + (((i115 ^ 48) | (i115 & 48)) * (-470));
                int i118 = ~i115;
                int i119 = ~((i118 ^ (-49)) | (i118 & (-49)));
                int i120 = ~((-49) | iUptimeMillis);
                int i121 = (i119 ^ i120) | (i119 & i120);
                int i122 = ~iUptimeMillis;
                int i123 = (i122 ^ i115) | (i122 & i115);
                int i124 = ~((i123 ^ 48) | (i123 & 48));
                int i125 = ((i121 ^ i124) | (i121 & i124)) * (-470);
                int i126 = (i117 ^ i125) + ((i125 & i117) << 1);
                int i127 = ~((-49) | i115 | iUptimeMillis);
                int i128 = ~iUptimeMillis;
                int i129 = (i128 & i115) | (i128 ^ i115);
                int i130 = ~((i129 & 48) | (i129 ^ 48));
                int i131 = ((i130 & i127) | (i127 ^ i130)) * 470;
                Object[] objArr6 = new Object[1];
                f(i103, i114, (char) ((i126 & i131) + (i131 | i126)), objArr6);
                if ((cls2.getField((String) objArr6[0]).getInt(objInvoke) & 2) != 0) {
                    objArr = new Object[]{new int[]{i}, new int[]{(i & (-2)) | (i30 & 1)}, null, new int[1]};
                    int i132 = (((((~((-1048337475) | i30)) | 303846400) | (~((-320624030) | i30))) * (-397)) - 1623352572) + (((-761268704) | i) * 397);
                    int priority = Thread.currentThread().getPriority();
                    int i133 = i132 * 561;
                    int i134 = ((-8944) & i133) + (i133 | (-8944));
                    int i135 = (~((~priority) | 16)) * (-560);
                    int i136 = (i134 & i135) + (i135 | i134);
                    int i137 = ~i132;
                    int i138 = (i137 & 16) | (i137 ^ 16);
                    int i139 = i136 + ((~((i138 & priority) | (i138 ^ priority))) * (-560));
                    int i140 = ~(((-17) & i132) | ((-17) ^ i132));
                    int i141 = ~priority;
                    int i142 = ~((i132 & i141) | (i141 ^ i132));
                    int i143 = -(-(((i142 & i140) | (i140 ^ i142)) * 560));
                    int i144 = (i139 & i143) + (i143 | i139);
                    int i145 = ((i144 * (-496)) - (~(-(-(i3 * (-496)))))) - 1;
                    int i146 = ~i144;
                    int i147 = ~i3;
                    int i148 = (i145 - (~(-(-((~((i146 ^ i147) | (i146 & i147))) * 497))))) - 1;
                    int i149 = i146 | i147;
                    int i150 = (i148 - (~(-(-(((~((i149 & i) | (i149 ^ i))) | (~(((i147 & i30) | (i147 ^ i30)) | i144))) * 497))))) - 1;
                    int i151 = ~i144;
                    int i152 = ~(i151 | i30);
                    int i153 = ~((i151 & i3) | (i151 ^ i3));
                    int i154 = (i153 & i152) | (i152 ^ i153);
                    int i155 = ~i3;
                    int i156 = (i144 & i155) | (i155 ^ i144);
                    int i157 = ~((i156 & i) | (i156 ^ i));
                    int i158 = (i150 - (~(((i157 & i154) | (i154 ^ i157)) * 497))) - 1;
                    int i159 = i158 << 13;
                    int i160 = (i158 | i159) & (~(i158 & i159));
                    int i161 = i160 >>> 17;
                    int i162 = ((~i160) & i161) | ((~i161) & i160);
                    int i163 = i162 << 5;
                    ((int[]) objArr[3])[0] = (i162 | i163) & (~(i162 & i163));
                } else {
                    objArr = new Object[]{new int[]{i}, new int[]{i}, null, new int[1]};
                    int i164 = (-677377976) + (((~((-479506159) | i30)) | (~((-248207287) | i))) * 210) + (((~((-38490385) | i30)) | (~((-269789257) | i))) * 210);
                    int iMyUid = Process.myUid();
                    int i165 = ~iMyUid;
                    int i166 = ~(((-1) ^ i165) | i165);
                    int i167 = ~(((-1) ^ i164) | i164);
                    int i168 = (i164 * (-396)) + (((~((i165 & i164) | (i165 ^ i164))) | i166 | i167) * (-397)) + ((~(((-1) ^ i164) | i164)) * (-397));
                    int i169 = iMyUid | i167;
                    int i170 = ~(~i164);
                    int i171 = -(-(((i169 & i170) | (i169 ^ i170)) * 397));
                    int i172 = ((i168 | i171) << 1) - (i171 ^ i168);
                    int iNextInt = new Random().nextInt();
                    int i173 = i172 * 71;
                    int i174 = -(-(i3 * (-69)));
                    int i175 = (i173 & i174) + (i173 | i174);
                    int i176 = ~i172;
                    int i177 = (i176 & i3) | (i176 ^ i3);
                    int i178 = ~i177;
                    int i179 = ~((i3 ^ iNextInt) | (i3 & iNextInt));
                    int i180 = ((i178 & i179) | (i178 ^ i179)) * (-140);
                    int i181 = (i175 & i180) + (i180 | i175);
                    int i182 = i172 | i3;
                    int i183 = (i181 - (~(-(-((~((i182 & iNextInt) | (i182 ^ iNextInt))) * 70))))) - 1;
                    int i184 = ~i177;
                    int i185 = ~((~i3) | i172);
                    int i186 = (i184 & i185) | (i184 ^ i185);
                    int i187 = ~((iNextInt & i172) | (i172 ^ iNextInt));
                    int i188 = ((i187 & i186) | (i186 ^ i187)) * 70;
                    int i189 = ((i183 | i188) << 1) - (i188 ^ i183);
                    int i190 = i189 << 13;
                    int i191 = (i190 | i189) & (~(i189 & i190));
                    int i192 = i191 ^ (i191 >>> 17);
                    int i193 = i192 << 5;
                    ((int[]) objArr[3])[0] = ((~i192) & i193) | ((~i193) & i192);
                    d = (a + 65) % 128;
                }
                if (((int[]) objArr[1])[0] != i) {
                    return objArr;
                }
                try {
                    Object objE = e.e(1423865670);
                    if (objE == null) {
                        int fadingEdgeLength = 1796 - (ViewConfiguration.getFadingEdgeLength() >> 16);
                        int iAlpha = Color.alpha(0) + 20;
                        char cIndexOf = (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 1);
                        byte b = (byte) (-$$a[3]);
                        byte b2 = (byte) (b - 1);
                        Object[] objArr7 = new Object[1];
                        g(b, b2, b2, objArr7);
                        objE = e.a(fadingEdgeLength, iAlpha, cIndexOf, -222671265, false, (String) objArr7[0], new Class[0]);
                    }
                    Set set = (Set) ((Method) objE).invoke(null, null);
                    Object objE2 = e.e(-1759989526);
                    if (objE2 == null) {
                        int minimumFlingVelocity = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 1796;
                        int gidForName = Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 21;
                        char pressedStateDuration = (char) (ViewConfiguration.getPressedStateDuration() >> 16);
                        byte b3 = (byte) ($$a[3] + 1);
                        byte b4 = b3;
                        Object[] objArr8 = new Object[1];
                        g(b3, b4, b4, objArr8);
                        objE2 = e.a(minimumFlingVelocity, gidForName, pressedStateDuration, 830245363, false, (String) objArr8[0], null);
                    }
                    if (!set.contains(((Field) objE2).get(null))) {
                        int i194 = a;
                        int i195 = ((i194 | 63) << 1) - (i194 ^ 63);
                        d = i195 % 128;
                        if (i195 % 2 != 0) {
                            Object objE3 = e.e(-1758142484);
                            if (objE3 == null) {
                                int iMyTid = 1796 - (Process.myTid() >> 22);
                                int defaultSize = View.getDefaultSize(0, 0) + 20;
                                char c3 = (char) (1 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)));
                                byte b5 = (byte) ($$b & 15);
                                byte b10 = (byte) (b5 - 2);
                                Object[] objArr9 = new Object[1];
                                g(b5, b10, b10, objArr9);
                                objE3 = e.a(iMyTid, defaultSize, c3, 827385589, false, (String) objArr9[0], null);
                            }
                            boolean zContains = set.contains(((Field) objE3).get(null));
                            int i196 = 91 / 0;
                            if (zContains) {
                                if (Build.VERSION.SDK_INT == 30) {
                                    int i197 = d;
                                    int i198 = ((i197 ^ 95) + ((i197 & 95) << 1)) % 128;
                                    a = i198;
                                    Object[] objArr10 = {new int[]{i}, new int[]{i}, null, new int[]{i ^ (i << 5)}};
                                    int i199 = (-582973260) + (((~((-192946347) | i)) | (~(534767098 | i))) * 69) + (((~((-260990139) | i)) | 68043792 | (~(466723306 | i))) * (-69)) + 1710741056;
                                    int i200 = i199 * 522;
                                    int i201 = (i200 << 1) - i200;
                                    int i202 = ((-1) ^ i199) | i199;
                                    int i203 = -(-((~((i & i202) | (i202 ^ i))) * 521));
                                    int i204 = (i201 ^ i203) + ((i203 & i201) << 1);
                                    int i205 = (~(~i199)) * (-1042);
                                    int i206 = (i204 ^ i205) + ((i205 & i204) << 1);
                                    int i207 = ~(~i199);
                                    int i208 = ((-1) ^ i93) | i93;
                                    int i209 = ~((i208 & i199) | (i208 ^ i199));
                                    int i210 = ((i207 & i209) | (i207 ^ i209)) * 521;
                                    int i211 = (i3 - (~((i206 ^ i210) + ((i210 & i206) << 1)))) - 1;
                                    int i212 = i211 << 13;
                                    int i213 = ((~i211) & i212) | ((~i212) & i211);
                                    int i214 = i213 >>> 17;
                                    int i215 = (i213 | i214) & (~(i213 & i214));
                                    d = (i198 + 9) % 128;
                                    return objArr10;
                                }
                            }
                        } else {
                            Object objE4 = e.e(-1758142484);
                            if (objE4 == null) {
                                int packedPositionType = ExpandableListView.getPackedPositionType(0L) + 1796;
                                int iCombineMeasuredStates = View.combineMeasuredStates(0, 0) + 20;
                                char cResolveOpacity = (char) Drawable.resolveOpacity(0, 0);
                                byte b11 = (byte) ($$b & 15);
                                byte b12 = (byte) (b11 - 2);
                                Object[] objArr11 = new Object[1];
                                g(b11, b12, b12, objArr11);
                                objE4 = e.a(packedPositionType, iCombineMeasuredStates, cResolveOpacity, 827385589, false, (String) objArr11[0], null);
                            }
                            if (set.contains(((Field) objE4).get(null))) {
                                if (Build.VERSION.SDK_INT == 30) {
                                    int i1910 = d;
                                    int i1911 = ((i1910 ^ 95) + ((i1910 & 95) << 1)) % 128;
                                    a = i1911;
                                    Object[] objArr12 = {new int[]{i}, new int[]{i}, null, new int[]{i215 ^ (i215 << 5)}};
                                    int i1912 = (-582973260) + (((~((-192946347) | i)) | (~(534767098 | i))) * 69) + (((~((-260990139) | i)) | 68043792 | (~(466723306 | i))) * (-69)) + 1710741056;
                                    int i2010 = i1912 * 522;
                                    int i2011 = (i2010 << 1) - i2010;
                                    int i2012 = ((-1) ^ i1912) | i1912;
                                    int i2013 = -(-((~((i & i2012) | (i2012 ^ i))) * 521));
                                    int i2014 = (i2011 ^ i2013) + ((i2013 & i2011) << 1);
                                    int i2015 = (~(~i1912)) * (-1042);
                                    int i2016 = (i2014 ^ i2015) + ((i2015 & i2014) << 1);
                                    int i2017 = ~(~i1912);
                                    int i2018 = ((-1) ^ i93) | i93;
                                    int i2019 = ~((i2018 & i1912) | (i2018 ^ i1912));
                                    int i216 = ((i2017 & i2019) | (i2017 ^ i2019)) * 521;
                                    int i217 = (i3 - (~((i2016 ^ i216) + ((i216 & i2016) << 1)))) - 1;
                                    int i218 = i217 << 13;
                                    int i219 = ((~i217) & i218) | ((~i218) & i217);
                                    int i2110 = i219 >>> 17;
                                    int i2111 = (i219 | i2110) & (~(i219 & i2110));
                                    d = (i1911 + 9) % 128;
                                    return objArr12;
                                }
                            }
                        }
                    } else if (Build.VERSION.SDK_INT == 30) {
                        int i1913 = d;
                        int i1914 = ((i1913 ^ 95) + ((i1913 & 95) << 1)) % 128;
                        a = i1914;
                        Object[] objArr13 = {new int[]{i}, new int[]{i}, null, new int[]{i2111 ^ (i2111 << 5)}};
                        int i1915 = (-582973260) + (((~((-192946347) | i)) | (~(534767098 | i))) * 69) + (((~((-260990139) | i)) | 68043792 | (~(466723306 | i))) * (-69)) + 1710741056;
                        int i20110 = i1915 * 522;
                        int i20111 = (i20110 << 1) - i20110;
                        int i20112 = ((-1) ^ i1915) | i1915;
                        int i20113 = -(-((~((i & i20112) | (i20112 ^ i))) * 521));
                        int i20114 = (i20111 ^ i20113) + ((i20113 & i20111) << 1);
                        int i20115 = (~(~i1915)) * (-1042);
                        int i20116 = (i20114 ^ i20115) + ((i20115 & i20114) << 1);
                        int i20117 = ~(~i1915);
                        int i20118 = ((-1) ^ i93) | i93;
                        int i20119 = ~((i20118 & i1915) | (i20118 ^ i1915));
                        int i2112 = ((i20117 & i20119) | (i20117 ^ i20119)) * 521;
                        int i2113 = (i3 - (~((i20116 ^ i2112) + ((i2112 & i20116) << 1)))) - 1;
                        int i2114 = i2113 << 13;
                        int i2115 = ((~i2113) & i2114) | ((~i2114) & i2113);
                        int i2116 = i2115 >>> 17;
                        int i2117 = (i2115 | i2116) & (~(i2115 & i2116));
                        d = (i1914 + 9) % 128;
                        return objArr13;
                    }
                    if ((i2 & 32) == 0) {
                        try {
                            if (Build.VERSION.SDK_INT > 33) {
                                a = (d + 35) % 128;
                                int i220 = -(-Color.rgb(0, 0, 0));
                                Object[] objArr14 = new Object[1];
                                f(((i220 | 16777296) << 1) - (i220 ^ 16777296), Color.argb(0, 0, 0, 0) + 28, (char) View.MeasureSpec.getSize(0), objArr14);
                                try {
                                    Object[] objArr15 = {(String) objArr14[0]};
                                    Object objE5 = e.e(773850162);
                                    if (objE5 == null) {
                                        int iKeyCodeFromString = KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 2099;
                                        int jumpTapTimeout = (ViewConfiguration.getJumpTapTimeout() >> 16) + 19;
                                        char c4 = (char) ((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 60986);
                                        byte b13 = (byte) (-$$a[3]);
                                        byte b14 = (byte) (b13 - 1);
                                        Object[] objArr16 = new Object[1];
                                        g(b13, b14, b14, objArr16);
                                        objE5 = e.a(iKeyCodeFromString, jumpTapTimeout, c4, -2008793813, false, (String) objArr16[0], new Class[]{String.class});
                                    }
                                    long jLongValue = ((Long) ((Method) objE5).invoke(null, objArr15)).longValue();
                                    long j = -1141680892;
                                    long j2 = 370;
                                    long j3 = (j2 * j) + (j2 * jLongValue);
                                    long j4 = -369;
                                    long jMyPid = Process.myPid();
                                    long j5 = -1;
                                    long j10 = jMyPid ^ j5;
                                    long j11 = j3 + ((j | jLongValue | j10) * j4);
                                    long j12 = (j ^ j5) | j10;
                                    long j13 = j11 + (j4 * (jLongValue | (j12 ^ j5))) + (((long) 369) * (((jLongValue | j12) ^ j5) | (((jLongValue ^ j5) | j) ^ j5) | ((j | jMyPid) ^ j5))) + ((long) 2050215340);
                                    int iUptimeMillis2 = (int) SystemClock.uptimeMillis();
                                    int i221 = ~iUptimeMillis2;
                                    int i222 = ((int) (j13 >> 32)) & ((-802173004) + ((805163007 | i221) * (-369)) + (((~((-670877616) | i221)) | 766348795) * (-369)) + (((~(iUptimeMillis2 | 670877615)) | 134285392 | (~(i221 | (-38814213)))) * 369));
                                    int i223 = ((int) j13) & ((-140153737) + (((~(1421792262 | i30)) | 16777801) * (-108)) + (((~((-1435948624) | i)) | 2621440 | (~(1435948623 | i30))) * 54) + ((i | 2621440) * 54));
                                    if (((i222 & i223) | (i222 ^ i223)) == 1) {
                                        int i224 = ~(((-1083495206) & i) | ((-1083495206) ^ i));
                                        int i225 = ~((-597527967) | i93);
                                        int i226 = (i224 & i225) | (i224 ^ i225);
                                        int i227 = ~((i93 ^ 1083495205) | (i93 & 1083495205));
                                        int i228 = ((i226 & i227) | (i226 ^ i227)) * (-516);
                                        int i229 = (310530198 ^ i228) + ((i228 & 310530198) << 1);
                                        int i230 = ~(((-1073762850) & i) | ((-1073762850) ^ i));
                                        int i231 = 597527966 | i93;
                                        int i232 = ~((i231 & 1083495205) | (i231 ^ 1083495205));
                                        int i233 = -(-(((i230 & i232) | (i230 ^ i232)) * 516));
                                        int i234 = (i229 & i233) + (i233 | i229);
                                        int i235 = ~((i30 ^ 1083495205) | (1083495205 & i30));
                                        int i236 = -(-(((i235 & (-1671290816)) | ((-1671290816) ^ i235)) * 516));
                                        int i237 = (i234 & i236) + (i236 | i234);
                                        int i238 = ~((682807832 & i) | (682807832 ^ i));
                                        int i239 = -(-(((i238 & 1941689126) | (1941689126 ^ i238)) * (-318)));
                                        int i240 = ((-1732203996) ^ i239) + ((i239 & (-1732203996)) << 1);
                                        int i241 = ~((1941689126 ^ i) | (1941689126 & i));
                                        int i242 = (i30 ^ (-682807833)) | (i30 & (-682807833));
                                        int i243 = ~((i242 & (-1941689127)) | (i242 ^ (-1941689127)));
                                        int i244 = -(-(((i241 & i243) | (i241 ^ i243)) * 318));
                                        int i245 = (i240 ^ i244) + ((i244 & i240) << 1);
                                        int i246 = ~((1941689126 ^ i93) | (1941689126 & i93) | (-682807833));
                                        int i247 = ~(((-548590081) & i) | ((-548590081) ^ i));
                                        if (i237 > i245 + (((i246 & i247) | (i246 ^ i247)) * 318)) {
                                            zEquals = false;
                                        } else {
                                            zEquals = true;
                                        }
                                    } else {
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
                                int i248 = -(ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                                int i249 = ((i248 | 109) << 1) - (i248 ^ 109);
                                int pressedStateDuration2 = ViewConfiguration.getPressedStateDuration() >> 16;
                                Object[] objArr17 = new Object[1];
                                f(i249, ((pressedStateDuration2 | 13) << 1) - (pressedStateDuration2 ^ 13), (char) TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), objArr17);
                                try {
                                    Object[] objArr18 = {(String) objArr17[0]};
                                    Object objE6 = e.e(-1308941490);
                                    if (objE6 == null) {
                                        int iResolveSize = View.resolveSize(0, 0) + 976;
                                        int bitsPerPixel = 18 - ImageFormat.getBitsPerPixel(0);
                                        char cIndexOf2 = (char) (8784 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING));
                                        byte b15 = (byte) ($$a[3] + 1);
                                        byte b16 = b15;
                                        Object[] objArr19 = new Object[1];
                                        g(b15, b16, b16, objArr19);
                                        objE6 = e.a(iResolveSize, bitsPerPixel, cIndexOf2, 396302935, false, (String) objArr19[0], new Class[]{String.class});
                                    }
                                    Object objInvoke2 = ((Method) objE6).invoke(null, objArr18);
                                    int i250 = -TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
                                    int priority2 = Thread.currentThread().getPriority();
                                    int i251 = (i250 * (-344)) - 41280;
                                    int i252 = ~i250;
                                    int i253 = ~((i252 ^ (-121)) | (i252 & (-121)));
                                    int i254 = ~((i252 ^ priority2) | (i252 & priority2));
                                    int i255 = ((i253 & i254) | (i253 ^ i254)) * 345;
                                    int i256 = ((i251 | i255) << 1) - (i251 ^ i255);
                                    int i257 = ~((~i250) | (~priority2));
                                    int i258 = ~(i250 | (-121));
                                    int i259 = ((i258 & i257) | (i257 ^ i258)) * 345;
                                    int i260 = (i256 & i259) + (i259 | i256);
                                    int i261 = i252 | (-121);
                                    int i262 = (i260 - (~(-(-((~((i261 & priority2) | (i261 ^ priority2))) * 345))))) - 1;
                                    int i263 = -(ViewConfiguration.getLongPressTimeout() >> 16);
                                    int i264 = (i263 & 1) + (i263 | 1);
                                    int scrollBarFadeDuration = ViewConfiguration.getScrollBarFadeDuration() >> 16;
                                    int i265 = scrollBarFadeDuration * (-183);
                                    int i266 = ((i265 | (-2428410)) << 1) - (i265 ^ (-2428410));
                                    int i267 = ~scrollBarFadeDuration;
                                    int i268 = (i267 & i30) | (i267 ^ i30);
                                    int i269 = ~((i268 ^ 13270) | (i268 & 13270));
                                    int i270 = ((-13271) & i93) | ((-13271) ^ i93);
                                    int i271 = ~((i270 & scrollBarFadeDuration) | (i270 ^ scrollBarFadeDuration));
                                    int i272 = i266 + (((i269 & i271) | (i269 ^ i271)) * (-184));
                                    int i273 = ~scrollBarFadeDuration;
                                    char c5 = (char) ((((i272 - (~((((~i268) | (~((i273 & (-13271)) | (i273 ^ (-13271))))) | (~(((-13271) ^ i93) | ((-13271) & i93)))) * 184))) - 1) - (~((scrollBarFadeDuration | 13270) * 184))) - 1);
                                    Object[] objArr20 = new Object[1];
                                    f(i262, i264, c5, objArr20);
                                    zEquals = objInvoke2.equals((String) objArr20[0]);
                                } catch (Throwable th3) {
                                    Throwable cause2 = th3.getCause();
                                    if (cause2 != null) {
                                        throw cause2;
                                    }
                                    throw th3;
                                }
                            }
                        } catch (Exception unused) {
                            zEquals = false;
                        }
                        if (zEquals) {
                            Object[] objArr21 = {new int[]{i}, new int[]{(i & (-11)) | (i30 & 10)}, null, new int[]{(i | i) & (~(i & i))}};
                            int i274 = i3 + (-547523094) + ((~(192653214 | i30)) * 979) + ((i | 920366659) * (-979)) + (((~(192653214 | i)) | (~(i30 | 920366659))) * 979) + 16;
                            int i275 = i274 << 13;
                            int i276 = ((~i274) & i275) | ((~i275) & i274);
                            int i277 = i276 >>> 17;
                            int i278 = (i276 | i277) & (~(i276 & i277));
                            int i279 = i278 << 5;
                            return objArr21;
                        }
                    }
                    Object[] objArr22 = {new int[]{i}, new int[]{i}, null, new int[1]};
                    int iMyTid2 = Process.myTid();
                    int i280 = (-1066286192) + (((~((-597394232) | iMyTid2)) | (-130319214)) * (-318));
                    int i281 = ~((-130319214) | iMyTid2);
                    int i282 = ~iMyTid2;
                    int i283 = (i3 - (~((i280 + ((i281 | (~(668959615 | i282))) * 318)) + (((~(iMyTid2 | 668959615)) | (~((-71565385) | i282))) * 318)))) - 1;
                    int i284 = i283 ^ (i283 << 13);
                    int i285 = i284 >>> 17;
                    int i286 = ((~i284) & i285) | ((~i285) & i284);
                    int i287 = i286 << 5;
                    ((int[]) objArr22[3])[0] = ((~i286) & i287) | ((~i287) & i286);
                    return objArr22;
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

        /* JADX WARN: Code duplicated, block: B:53:0x028f  */
        /* JADX WARN: Code duplicated, block: B:54:0x0290  */
        private static void f(int i, int i2, char c2, Object[] objArr) throws Throwable {
            Throwable cause;
            int i3;
            char c3;
            o oVar = new o();
            long[] jArr = new long[i2];
            int i4 = 0;
            oVar.a = 0;
            while (true) {
                int i5 = oVar.a;
                if (i5 >= i2) {
                    break;
                }
                int i10 = $11 + 49;
                $10 = i10 % 128;
                int i11 = i10 % 2;
                Class cls = Long.TYPE;
                Class cls2 = Integer.TYPE;
                if (i11 != 0) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(e[i + i5])};
                        Object objE = e.e(-862709795);
                        if (objE == null) {
                            c3 = 1;
                            i3 = 60986;
                            byte b = (byte) i4;
                            byte b2 = b;
                            objE = e.a(1218 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), 19 - (TypedValue.complexToFraction(i4, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(i4, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i4), 1794125508, false, $$e(b, b2, (byte) (b2 + 1)), new Class[]{cls2});
                        } else {
                            i3 = 60986;
                            c3 = 1;
                        }
                        Long l = (Long) ((Method) objE).invoke(null, objArr2);
                        l.longValue();
                        long j = i5;
                        long j2 = c;
                        Object[] objArr3 = new Object[4];
                        objArr3[3] = Integer.valueOf(c2);
                        objArr3[r10] = Long.valueOf(j2);
                        objArr3[c3] = Long.valueOf(j);
                        objArr3[i4] = l;
                        Object objE2 = e.e(1318219869);
                        if (objE2 == null) {
                            int i12 = i4;
                            int offsetBefore = TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, i12) + 2099;
                            int size = 19 - View.MeasureSpec.getSize(i12);
                            char deadChar = (char) (i3 - KeyEvent.getDeadChar(i12, i12));
                            byte b3 = (byte) i12;
                            byte b4 = b3;
                            objE2 = e.a(offsetBefore, size, deadChar, -386512572, false, $$e(b3, b4, b4), new Class[]{cls, cls, cls, cls2});
                        }
                        jArr[i5] = ((Long) ((Method) objE2).invoke(null, objArr3)).longValue();
                        Object[] objArr4 = new Object[2];
                        objArr4[c3] = oVar;
                        objArr4[0] = oVar;
                        Object objE3 = e.e(-171558535);
                        if (objE3 == null) {
                            objE3 = e.a(2386 - View.MeasureSpec.makeMeasureSpec(0, 0), 17 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), (char) ((ViewConfiguration.getWindowTouchSlop() >> 8) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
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
                    Object[] objArr5 = {Integer.valueOf(e[i + i5])};
                    Object objE4 = e.e(-862709795);
                    if (objE4 == null) {
                        byte b5 = (byte) 0;
                        byte b10 = b5;
                        objE4 = e.a((Process.myTid() >> 22) + 1217, 19 - ((Process.getThreadPriority(0) + 20) >> 6), (char) View.MeasureSpec.getSize(0), 1794125508, false, $$e(b5, b10, (byte) (b10 + 1)), new Class[]{cls2});
                    }
                    Long l2 = (Long) ((Method) objE4).invoke(null, objArr5);
                    l2.longValue();
                    Object[] objArr6 = {l2, Long.valueOf(i5), Long.valueOf(c), Integer.valueOf(c2)};
                    Object objE5 = e.e(1318219869);
                    if (objE5 == null) {
                        byte b11 = (byte) 0;
                        byte b12 = b11;
                        objE5 = e.a(2100 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), 19 - View.getDefaultSize(0, 0), (char) (60986 - (ViewConfiguration.getScrollBarFadeDuration() >> 16)), -386512572, false, $$e(b11, b12, b12), new Class[]{cls, cls, cls, cls2});
                    }
                    jArr[i5] = ((Long) ((Method) objE5).invoke(null, objArr6)).longValue();
                    Object[] objArr7 = {oVar, oVar};
                    Object objE6 = e.e(-171558535);
                    if (objE6 == null) {
                        objE6 = e.a((ViewConfiguration.getJumpTapTimeout() >> 16) + 2386, 17 - (AudioTrack.getMinVolume() > 0 ? 1 : (AudioTrack.getMinVolume() == 0 ? 0 : -1)), (char) (4678 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0)), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE6).invoke(null, objArr7);
                }
                i4 = 0;
                cause = th2.getCause();
                if (cause != null) {
                    throw th2;
                }
                throw cause;
            }
            char[] cArr = new char[i2];
            oVar.a = 0;
            $10 = ($11 + 121) % 128;
            while (true) {
                int i13 = oVar.a;
                if (i13 >= i2) {
                    String str = new String(cArr);
                    $10 = ($11 + 87) % 128;
                    objArr[0] = str;
                    return;
                } else {
                    cArr[i13] = (char) jArr[i13];
                    Object[] objArr8 = {oVar, oVar};
                    Object objE7 = e.e(-171558535);
                    if (objE7 == null) {
                        objE7 = e.a(2386 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 16, (char) (4679 - (ViewConfiguration.getScrollBarSize() >> 8)), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE7).invoke(null, objArr8);
                }
            }
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0028  */
        /* JADX WARN: Code duplicated, block: B:8:0x0020  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:11:0x002e). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0028
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static void g(short r7, short r8, short r9, java.lang.Object[] r10) {
            /*
                int r7 = r7 + 98
                int r9 = r9 * 3
                int r9 = 1 - r9
                int r8 = r8 * 4
                int r8 = 3 - r8
                byte[] r0 = com.assaabloy.seos.access.domain.Otp.OtpParser.$$a
                byte[] r1 = new byte[r9]
                r2 = 0
                if (r0 != 0) goto L16
                r7 = r9
                r3 = r0
                r4 = r2
                r0 = r8
                goto L2e
            L16:
                r3 = r2
            L17:
                int r4 = r3 + 1
                byte r5 = (byte) r7
                int r8 = r8 + 1
                r1[r3] = r5
                if (r4 != r9) goto L28
                java.lang.String r7 = new java.lang.String
                r7.<init>(r1, r2)
                r10[r2] = r7
                return
            L28:
                r3 = r0[r8]
                r6 = r0
                r0 = r8
                r8 = r3
                r3 = r6
            L2e:
                int r7 = r7 + r8
                r8 = r0
                r0 = r3
                r3 = r4
                goto L17
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.domain.Otp.OtpParser.g(short, short, short, java.lang.Object[]):void");
        }

        static void init$0() {
            $$a = new byte[]{15, 7, -128, -1};
            $$b = 146;
        }

        static void init$1() {
            $$c = new byte[]{29, -127, -46, 6};
            $$d = 50;
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public boolean canParse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
            d = (a + 93) % 128;
            boolean zEquals = seosTag.equals(Otp.OTP_TAG);
            int i = a + 61;
            d = i % 128;
            if (i % 2 == 0) {
                return zEquals;
            }
            throw null;
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public /* bridge */ /* synthetic */ SeosObject parse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
            int i = a + 79;
            d = i % 128;
            if (i % 2 == 0) {
                return parse(seosTag, seosTag2, bArr);
            }
            parse(seosTag, seosTag2, bArr);
            throw null;
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public Otp parse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
            SeosInputStream seosInputStream = new SeosInputStream(bArr);
            try {
                OtpItem otpItem = new OtpItem(seosInputStream.readObject());
                OtpItem otpItem2 = new OtpItem(seosInputStream.readObject());
                SeosObject object = seosInputStream.readObject();
                AnonymousClass1 anonymousClass1 = null;
                if (object != null) {
                    Otp otp = new Otp(new OtpItem[]{otpItem, otpItem2, new OtpItem(object)}, anonymousClass1);
                    int i = d + 37;
                    a = i % 128;
                    if (i % 2 == 0) {
                        int i2 = 47 / 0;
                    }
                    return otp;
                }
                Otp otp2 = new Otp(new OtpItem[]{otpItem, otpItem2}, anonymousClass1);
                int i3 = a + 83;
                d = i3 % 128;
                if (i3 % 2 == 0) {
                    return otp2;
                }
                throw null;
            } catch (IOException e2) {
                throw new SeosException("Failed to parse OTP", e2);
            }
        }
    }

    /* synthetic */ Otp(OtpItem[] otpItemArr, AnonymousClass1 anonymousClass1) {
        this(otpItemArr);
    }

    private static byte[] formatHotp(OtpItem... otpItemArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ASN1OutputStream aSN1OutputStreamCreate = ASN1OutputStream.create(byteArrayOutputStream);
        try {
            for (OtpItem otpItem : otpItemArr) {
                if (otpItem != null) {
                    aSN1OutputStreamCreate.writeObject(new DERTaggedObject(false, otpItem.tagNumber(), new DEROctetString(otpItem.data())));
                }
            }
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            throw new SeosException(e);
        }
    }

    @Override // com.assaabloy.seos.access.domain.WritableSeosObjectBase, com.assaabloy.seos.access.domain.WritableSeosObject
    public /* bridge */ /* synthetic */ AmrObjectPriority amrObjectPriority() {
        return super.amrObjectPriority();
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase, com.assaabloy.seos.access.domain.SeosObject
    public /* bridge */ /* synthetic */ byte[] seosData() {
        return super.seosData();
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase, com.assaabloy.seos.access.domain.SeosObject
    public /* bridge */ /* synthetic */ SeosTag seosTag() {
        return super.seosTag();
    }

    @Override // com.assaabloy.seos.access.domain.WritableSeosObjectBase, com.assaabloy.seos.access.domain.WritableSeosObject
    public /* bridge */ /* synthetic */ byte[] tlvEncode() {
        return super.tlvEncode();
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // com.assaabloy.seos.access.domain.WritableSeosObjectBase, com.assaabloy.seos.access.domain.WritableSeosObject
    public /* bridge */ /* synthetic */ boolean writeEmpty() {
        return super.writeEmpty();
    }

    private Otp(OtpItem... otpItemArr) {
        super(OTP_TAG, formatHotp(otpItemArr), false, AmrObjectPriority.RESERVED_TAGS_PRIORITY);
    }

    public static class Builder {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$d = 0;
        private static int $10 = 0;
        private static int $11 = 0;
        private static final int COUNTER_TAG_NO = 0;
        private static final int FORMAT_TAG_NO = 2;
        private static final int SECRET_TAG_NO = 1;
        private static char a;
        private static int b;
        private static char c;
        private static char d;
        private static char e;
        private static int j;
        private OtpItem counterItem;
        private OtpItem formatItem;
        private OtpItem secretItem;

        /* JADX WARN: Code duplicated, block: B:10:0x0025  */
        /* JADX WARN: Code duplicated, block: B:8:0x001f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002e). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$e(int r6, int r7, int r8) {
            /*
                int r7 = r7 * 4
                int r7 = 3 - r7
                byte[] r0 = com.assaabloy.seos.access.domain.Otp.Builder.$$c
                int r6 = r6 * 3
                int r6 = 1 - r6
                int r8 = r8 * 3
                int r8 = 114 - r8
                byte[] r1 = new byte[r6]
                r2 = 0
                if (r0 != 0) goto L17
                r3 = r0
                r4 = r2
                r0 = r6
                goto L2e
            L17:
                r3 = r2
            L18:
                byte r4 = (byte) r8
                r1[r3] = r4
                int r3 = r3 + 1
                if (r3 != r6) goto L25
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L25:
                int r7 = r7 + 1
                r4 = r0[r7]
                r5 = r0
                r0 = r8
                r8 = r4
                r4 = r3
                r3 = r5
            L2e:
                int r8 = -r8
                int r8 = r8 + r0
                r0 = r3
                r3 = r4
                goto L18
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.domain.Otp.Builder.$$e(int, int, int):java.lang.String");
        }

        static {
            init$1();
            $10 = 0;
            $11 = 1;
            init$0();
            b = 0;
            j = 1;
            a = (char) 17705;
            d = (char) 33500;
            e = (char) 37302;
            c = (char) 53882;
        }

        /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
            java.util.NoSuchElementException
            	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
            	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
            	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
            	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
            	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
            */
        public static java.lang.Object[] e(android.content.Context r30, int r31, int r32, int r33) {
            /*
                Method dump skipped, instruction units count: 2021
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.domain.Otp.Builder.e(android.content.Context, int, int, int):java.lang.Object[]");
        }

        private static void f(String str, int i, Object[] objArr) throws Throwable {
            char[] charArray = str != null ? str.toCharArray() : str;
            k kVar = new k();
            char[] cArr = new char[charArray.length];
            int i2 = 0;
            kVar.c = 0;
            int i3 = 2;
            char[] cArr2 = new char[2];
            while (true) {
                int i4 = kVar.c;
                if (i4 >= charArray.length) {
                    objArr[0] = new String(cArr, 0, i);
                    return;
                }
                $10 = ($11 + 59) % 128;
                cArr2[i2] = charArray[i4];
                char c2 = 1;
                cArr2[1] = charArray[i4 + 1];
                int i5 = 58224;
                int i10 = i2;
                while (i10 < 16) {
                    $10 = ($11 + 7) % 128;
                    char c3 = cArr2[c2];
                    char c4 = cArr2[i2];
                    char c5 = c2;
                    int i11 = (c4 + i5) ^ ((c4 << 4) + ((char) (((long) e) ^ (-6802317001536085062L))));
                    int i12 = c4 >>> 5;
                    try {
                        Object[] objArr2 = new Object[4];
                        objArr2[3] = Integer.valueOf(c);
                        objArr2[i3] = Integer.valueOf(i12);
                        objArr2[c5] = Integer.valueOf(i11);
                        objArr2[i2] = Integer.valueOf(c3);
                        Object objE = e.e(477003056);
                        Class cls = Integer.TYPE;
                        if (objE == null) {
                            byte b2 = (byte) i2;
                            byte b3 = b2;
                            objE = e.a(2002 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), 18 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'), (char) (Color.rgb(i2, i2, i2) + 16814137), -1173732311, false, $$e(b2, b3, b3), new Class[]{cls, cls, cls, cls});
                        }
                        char cCharValue = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                        cArr2[c5] = cCharValue;
                        char c10 = cArr2[i2];
                        int i13 = (cCharValue + i5) ^ ((cCharValue << 4) + ((char) (((long) a) ^ (-6802317001536085062L))));
                        int i14 = cCharValue >>> 5;
                        Object[] objArr3 = new Object[4];
                        objArr3[3] = Integer.valueOf(d);
                        objArr3[i3] = Integer.valueOf(i14);
                        objArr3[c5] = Integer.valueOf(i13);
                        objArr3[i2] = Integer.valueOf(c10);
                        Object objE2 = e.e(477003056);
                        if (objE2 == null) {
                            byte b4 = (byte) i2;
                            byte b5 = b4;
                            objE2 = e.a((KeyEvent.getMaxKeyCode() >> 16) + 2001, 19 - Color.alpha(i2), (char) ((ViewConfiguration.getScrollDefaultDelay() >> 16) + 36921), -1173732311, false, $$e(b4, b5, b5), new Class[]{cls, cls, cls, cls});
                        }
                        cArr2[0] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                        i5 -= 40503;
                        i10++;
                        c2 = c5;
                        i3 = i3;
                        i2 = 0;
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                }
                int i15 = i3;
                char c11 = c2;
                int i16 = kVar.c;
                cArr[i16] = cArr2[0];
                cArr[i16 + 1] = cArr2[c11];
                Object[] objArr4 = new Object[i15];
                objArr4[c11] = kVar;
                objArr4[0] = kVar;
                Object objE3 = e.e(-295223994);
                if (objE3 == null) {
                    objE3 = e.a(TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 873, 16 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (char) (52121 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING)), 1208157279, false, "t", new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
                i3 = i15;
                i2 = 0;
            }
        }

        private static void g(int i, int i2, int i3, Object[] objArr) {
            int i4 = 100 - i2;
            int i5 = i + 4;
            byte[] bArr = $$a;
            int i10 = i3 * 2;
            byte[] bArr2 = new byte[1 - i10];
            int i11 = 0 - i10;
            int i12 = -1;
            if (bArr == null) {
                i4 = i5 + (-i11);
                i5 = i5;
            }
            while (true) {
                i12++;
                bArr2[i12] = (byte) i4;
                if (i12 == i11) {
                    objArr[0] = new String(bArr2, 0);
                    return;
                }
                int i13 = i5 + 1;
                i4 += -bArr[i13];
                i5 = i13;
            }
        }

        static void init$0() {
            $$a = new byte[]{73, -52, -54, SeosApduFactory.INS_SELECT_ADF};
            $$b = 213;
        }

        static void init$1() {
            $$c = new byte[]{3, -86, -122, -41};
            $$d = 51;
        }

        private void verifyNotSet(OtpItem otpItem, String str) {
            int i = j;
            int i2 = i + 93;
            b = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
            if (otpItem != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append(" has already been specified.");
                throw new IllegalArgumentException(sb.toString());
            }
            int i3 = i + 3;
            b = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 26 / 0;
            }
        }

        public Otp build() {
            DataValidator.notNull(this.counterItem, "Counter");
            DataValidator.notNull(this.secretItem, "Secret");
            Otp otp = new Otp(new OtpItem[]{this.counterItem, this.secretItem, this.formatItem}, null);
            int i = j + 103;
            b = i % 128;
            if (i % 2 == 0) {
                return otp;
            }
            throw null;
        }

        public Builder withCounter(long j2) {
            verifyNotSet(this.counterItem, "Counter");
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
            byteBufferAllocate.putLong(j2);
            this.counterItem = new OtpItem(0, false, byteBufferAllocate.array());
            j = (b + 23) % 128;
            return this;
        }

        public Builder withFormat(OtpFormat otpFormat) {
            verifyNotSet(this.formatItem, "Format");
            this.formatItem = new OtpItem(2, false, otpFormat.encoded());
            b = (j + 79) % 128;
            return this;
        }

        public Builder withSecret(byte[] bArr) {
            verifyNotSet(this.secretItem, "Secret");
            this.secretItem = new OtpItem(1, false, bArr);
            j = (b + 37) % 128;
            return this;
        }

        public Builder withFormat(SeosTag seosTag) {
            verifyNotSet(this.formatItem, "Format");
            this.formatItem = new OtpItem(2, true, seosTag.toBytes());
            j = (b + 97) % 128;
            return this;
        }

        public Builder withSecret(KeyNumber keyNumber) {
            verifyNotSet(this.secretItem, "Secret");
            this.secretItem = new OtpItem(1, true, keyNumber.seosTag().toBytes());
            int i = j + 121;
            b = i % 128;
            if (i % 2 == 0) {
                return this;
            }
            throw null;
        }

        public Builder withCounter(SeosTag seosTag) {
            verifyNotSet(this.counterItem, "Counter");
            this.counterItem = new OtpItem(0, true, seosTag.toBytes());
            j = (b + 49) % 128;
            return this;
        }
    }

    static class OtpItem {
        private static final int OTP_TAG_NUMBER_FILTER = 15;
        private static final int REFERENCE_OFFSET = 16;
        private final byte[] data;
        private final boolean reference;
        private final int tagNumber;

        OtpItem(SeosObject seosObject) {
            this.tagNumber = seosObject.seosTag().tagNumber() & 15;
            this.reference = (seosObject.seosTag().tagNumber() & 16) != 0;
            this.data = seosObject.seosData();
        }

        byte[] data() {
            return ArrayUtils.copy(this.data);
        }

        int tagNumber() {
            return this.tagNumber + (this.reference ? 16 : 0);
        }

        OtpItem(int i, boolean z, byte[] bArr) {
            this.tagNumber = i;
            this.reference = z;
            this.data = ArrayUtils.copy(bArr);
        }
    }
}
