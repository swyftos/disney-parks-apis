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
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.seos.access.internal.util.DataValidator;
import com.assaabloy.seos.access.internal.util.HexUtils;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.f;
import com.e.b.h;
import com.e.b.m;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.Random;

/* JADX INFO: loaded from: classes13.dex */
public final class Diversifier extends WritableSeosObjectBase {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10 = 0;
    private static int $11 = 0;
    public static final SeosTag DIVERSIFIER_TAG;
    private static final int MAX_DIVERSIFIER_DATA_SIZE = 14;
    private static int a;
    private static int b;
    private static int c;
    private static char d;
    private static long e;
    private static int g;
    private static int h;

    public static class Parser implements Parsable<Diversifier> {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static int a;
        private static char[] b;
        private static int c;
        private static int d;
        private static char e;

        /* JADX WARN: Code duplicated, block: B:10:0x0021  */
        /* JADX WARN: Code duplicated, block: B:8:0x001b  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0021 -> B:11:0x0028). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0021
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(int r7, int r8, int r9) {
            /*
                int r7 = r7 * 2
                int r7 = r7 + 1
                int r9 = 104 - r9
                byte[] r0 = com.assaabloy.seos.access.domain.Diversifier.Parser.$$a
                int r8 = r8 + 4
                byte[] r1 = new byte[r7]
                r2 = 0
                if (r0 != 0) goto L13
                r3 = r7
                r9 = r8
                r4 = r2
                goto L28
            L13:
                r3 = r2
            L14:
                int r4 = r3 + 1
                byte r5 = (byte) r9
                r1[r3] = r5
                if (r4 != r7) goto L21
                java.lang.String r7 = new java.lang.String
                r7.<init>(r1, r2)
                return r7
            L21:
                int r8 = r8 + 1
                r3 = r0[r8]
                r6 = r9
                r9 = r8
                r8 = r6
            L28:
                int r3 = -r3
                int r8 = r8 + r3
                r3 = r9
                r9 = r8
                r8 = r3
                r3 = r4
                goto L14
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.domain.Diversifier.Parser.$$c(int, int, int):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            c = 0;
            d = 1;
            a = -2108220263;
            b = new char[]{62966, 62930, 62950, 62894, 62960, 62923, 62899, 62938, 62951, 62928, 62915, 62962, 62989, 62973, 62991, 62935, 62941, 62985, 62912, 62984, 62972, 62964, 62968, 62986, 62977, 62933, 62942, 62961, 62969, 62945, 62929, 62990, 62949, 62947, 62970, 62988, 62940, 62890, 62886, 62974, 62944, 62911, 62965, 62909, 62954, 62918, 62987, 62883, 62967};
            e = (char) 49166;
        }

        Parser() {
        }

        public static Object[] b(Context context, int i, int i2) {
            char c2;
            int i3 = i;
            if (context == null) {
                Object[] objArr = {new int[]{i3}, new int[]{i3}, null, new int[1]};
                int iMyTid = Process.myTid();
                int i4 = i2 + (((~((-18018313) | iMyTid)) * 521) - 1927257670) + (((~((~iMyTid) | (-18018313))) | (-1035141102)) * 521);
                int i5 = i4 << 13;
                int i10 = (i4 | i5) & (~(i4 & i5));
                int i11 = i10 ^ (i10 >>> 17);
                int i12 = i11 << 5;
                ((int[]) objArr[3])[0] = (i11 | i12) & (~(i11 & i12));
                return objArr;
            }
            try {
                int i13 = -(ViewConfiguration.getEdgeSlop() >> 16);
                int i14 = ((i13 & 38) << 1) + (i13 ^ 38);
                int i15 = -(-KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING));
                int i16 = (i15 ^ 34) + ((i15 & 34) << 1);
                int iIndexOf = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                int i17 = iIndexOf * (-518);
                int i18 = (i17 & (-72520)) + (i17 | (-72520));
                int i19 = ~iIndexOf;
                c2 = 3;
                int i20 = ~i3;
                int i21 = 4;
                int i22 = ((~((i19 ^ i20) | (i19 & i20))) | 140) * 519;
                int i23 = (i18 ^ i22) + ((i18 & i22) << 1);
                int i24 = (i19 ^ i20) | (i19 & i20);
                int i25 = ~((i24 & 140) | (i24 ^ 140));
                int i26 = ~((iIndexOf & 140) | (iIndexOf ^ 140) | i3);
                int i27 = ((i25 & i26) | (i25 ^ i26)) * (-519);
                int i28 = ((i23 | i27) << 1) - (i23 ^ i27);
                int i29 = ~((i3 ^ 140) | (i3 & 140));
                int i30 = (i28 - (~(-(-(((i29 & iIndexOf) | (iIndexOf ^ i29)) * 519))))) - 1;
                try {
                    Object[] objArr2 = new Object[1];
                    f("\b\u0013\u000e\u0017\ufff5ￕￕￚ�ￓￕￕￚ\u001dￓ\r\u0019\u001a\u0006ￓ\u001e\u0019\u000e\u0017\u001a\b\n\u0018ￓ\u001d\u0006\u001b\u0006\u000f\u0011\u0006\u0015\u000e", i14, true, i16, i30, objArr2);
                    Object[] objArr3 = (Object[]) Array.newInstance(Class.forName((String) objArr2[0]), 2);
                    byte b2 = (byte) (-TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'));
                    int i31 = -TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING);
                    int i32 = (i31 ^ 31) + ((i31 & 31) << 1);
                    Object[] objArr4 = new Object[1];
                    g("\u0010\u0017\u0004\u0002\u0014\u0006\"\u000f)\u0006\u0001\u0014\u0006\u0015\u0000\u0017#%\u0004\u0002\u0014\u0006\"\u000f)\u0006%\r\n\u0003㗊", b2, i32, objArr4);
                    try {
                        Object[] objArr5 = {(String) objArr4[0]};
                        int i33 = -((Process.getThreadPriority(0) + 20) >> 6);
                        int iUptimeMillis = (int) SystemClock.uptimeMillis();
                        int i34 = i33 * 615;
                        int i35 = ((i34 | (-23294)) << 1) - (i34 ^ (-23294));
                        int i36 = ~i33;
                        int i37 = (~((i36 ^ 38) | (i36 & 38))) | iUptimeMillis;
                        int i38 = ~(((-39) ^ i33) | ((-39) & i33));
                        int i39 = i35 + (((i37 ^ i38) | (i37 & i38)) * 614);
                        int i40 = ~i33;
                        int i41 = ~iUptimeMillis;
                        int i42 = (~((i40 & i41) | (i40 ^ i41))) | (~(i36 | 38));
                        int i43 = ~((i41 ^ 38) | (i41 & 38));
                        int i44 = (i39 - (~(((i42 ^ i43) | (i42 & i43)) * (-1228)))) - 1;
                        int i45 = ~(i36 | (-39) | i41);
                        int i46 = (i41 & i33) | (i41 ^ i33);
                        int i47 = ~((i46 & 38) | (i46 ^ 38));
                        int i48 = ((i45 & i47) | (i45 ^ i47)) * 614;
                        int i49 = ((i44 | i48) << 1) - (i48 ^ i44);
                        int i50 = -(-View.getDefaultSize(0, 0));
                        int i51 = (i50 ^ 34) + ((i50 & 34) << 1);
                        int iIndexOf2 = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0);
                        int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
                        int i52 = iIndexOf2 * (-495);
                        int i53 = (i52 & (-69795)) + (i52 | (-69795));
                        int i54 = ~iIndexOf2;
                        int i55 = ~((i54 & (-142)) | (i54 ^ (-142)));
                        int i56 = ~iIndexOf2;
                        int i57 = ~((i56 & iFreeMemory) | (i56 ^ iFreeMemory));
                        int i58 = (i55 & i57) | (i55 ^ i57);
                        int i59 = i58 * 992;
                        int i60 = (i53 & i59) + (i59 | i53);
                        int i61 = ~iFreeMemory;
                        int i62 = ~((iIndexOf2 & i61) | (i61 ^ iIndexOf2) | 141);
                        int i63 = ((i62 & i58) | (i58 ^ i62)) * (-496);
                        int i64 = (i60 & i63) + (i63 | i60) + (((iFreeMemory ^ 141) | (iFreeMemory & 141)) * 496);
                        Object[] objArr6 = new Object[1];
                        f("\b\u0013\u000e\u0017\ufff5ￕￕￚ�ￓￕￕￚ\u001dￓ\r\u0019\u001a\u0006ￓ\u001e\u0019\u000e\u0017\u001a\b\n\u0018ￓ\u001d\u0006\u001b\u0006\u000f\u0011\u0006\u0015\u000e", i49, true, i51, i64, objArr6);
                        objArr3[0] = Class.forName((String) objArr6[0]).getDeclaredConstructor(String.class).newInstance(objArr5);
                        int longPressTimeout = (ViewConfiguration.getLongPressTimeout() >> 16) + 31;
                        int i65 = 12 - (~(-(ViewConfiguration.getTapTimeout() >> 16)));
                        int i66 = -View.MeasureSpec.getSize(0);
                        int priority = Thread.currentThread().getPriority();
                        int i67 = i66 * 615;
                        int i68 = (i67 ^ (-82142)) + ((i67 & (-82142)) << 1);
                        int i69 = ~i66;
                        int i70 = (~((i69 & 134) | (i69 ^ 134))) | priority;
                        int i71 = ~(((-135) & i66) | ((-135) ^ i66));
                        int i72 = ((i70 & i71) | (i70 ^ i71)) * 614;
                        int i73 = (i68 ^ i72) + ((i72 & i68) << 1);
                        int i74 = ~i66;
                        int i75 = ~priority;
                        int i76 = ~((i74 ^ i75) | (i74 & i75));
                        int i77 = ~((i74 & 134) | (i74 ^ 134));
                        int i78 = (i77 & i76) | (i76 ^ i77);
                        int i79 = ~((i75 & 134) | (i75 ^ 134));
                        int i80 = (i73 - (~(((i78 & i79) | (i78 ^ i79)) * (-1228)))) - 1;
                        int i81 = (i74 & (-135)) | (i74 ^ (-135));
                        int i82 = ~priority;
                        int i83 = ~((i81 & i82) | (i81 ^ i82));
                        int i84 = (i66 & i82) | (i82 ^ i66);
                        int i85 = ~((i84 & 134) | (i84 ^ 134));
                        Object[] objArr7 = new Object[1];
                        f("￬\u0019\u000f\u001d\u001a\u0014\u000fￋ\uffef\u0010\r \u0012￮￨\u0000\ufffeￗ\ufffa￨￬\u0019\u000f\u001d\u001a\u0014\u000fￗ￮\ufff9￨", longPressTimeout, false, i65, (i80 - (~(((i85 & i83) | (i83 ^ i85)) * 614))) - 1, objArr7);
                        try {
                            Object[] objArr8 = {(String) objArr7[0]};
                            int i86 = (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1));
                            int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
                            int i87 = i86 * 905;
                            int i88 = ((i87 | (-33411)) << 1) - (i87 ^ (-33411));
                            int i89 = ~i86;
                            int i90 = ~((i89 ^ iMaxMemory) | (i89 & iMaxMemory));
                            int i91 = ~iMaxMemory;
                            int i92 = ~((i91 ^ 37) | (i91 & 37));
                            int i93 = i88 + (((i90 ^ i92) | (i92 & i90)) * (-1808));
                            int i94 = (i89 ^ (-38)) | (i89 & (-38));
                            int i95 = ~((i94 & iMaxMemory) | (i94 ^ iMaxMemory));
                            int i96 = ~iMaxMemory;
                            int i97 = (i96 ^ i86) | (i96 & i86);
                            int i98 = ~((i97 ^ 37) | (i97 & 37));
                            int i99 = (i93 - (~(((i95 ^ i98) | (i95 & i98)) * 904))) - 1;
                            int i100 = (~((i89 ^ 37) | (i89 & 37))) | (~((iMaxMemory & (-38)) | ((-38) ^ iMaxMemory)));
                            int i101 = ~((i86 & i91) | (i91 ^ i86));
                            int i102 = -(-(((i101 & i100) | (i100 ^ i101)) * 904));
                            int i103 = (i99 ^ i102) + ((i102 & i99) << 1);
                            int i104 = -(ViewConfiguration.getWindowTouchSlop() >> 8);
                            int i105 = ((i104 | 34) << 1) - (i104 ^ 34);
                            int i106 = -TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
                            Object[] objArr9 = new Object[1];
                            f("\b\u0013\u000e\u0017\ufff5ￕￕￚ�ￓￕￕￚ\u001dￓ\r\u0019\u001a\u0006ￓ\u001e\u0019\u000e\u0017\u001a\b\n\u0018ￓ\u001d\u0006\u001b\u0006\u000f\u0011\u0006\u0015\u000e", i103, true, i105, (i106 & 140) + (i106 | 140), objArr9);
                            objArr3[1] = Class.forName((String) objArr9[0]).getDeclaredConstructor(String.class).newInstance(objArr8);
                            try {
                                int keyRepeatDelay = (ViewConfiguration.getKeyRepeatDelay() >> 16) + 23;
                                int i107 = 22 - (~Color.red(0));
                                int iMyPid = Process.myPid() >> 22;
                                Object[] objArr10 = new Object[1];
                                f("￼\t\uffff\r\n\u0004\uffff\uffc9\ufffe\n\t\u000f\u0000\t\u000f\uffc9\uffde\n\t\u000f\u0000\u0013\u000f", keyRepeatDelay, false, i107, ((iMyPid | 150) << 1) - (iMyPid ^ 150), objArr10);
                                Class<?> cls = Class.forName((String) objArr10[0]);
                                int i108 = -(ViewConfiguration.getLongPressTimeout() >> 16);
                                int i109 = -(AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                                int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
                                int i110 = i109 * (-949);
                                int i111 = (i110 & (-3796)) + (i110 | (-3796));
                                int i112 = ~iElapsedRealtime;
                                int i113 = ~(((-5) ^ i112) | ((-5) & i112));
                                int i114 = ~((~i109) | iElapsedRealtime);
                                int i115 = i111 + (((i113 ^ i114) | (i114 & i113)) * 1900);
                                int i116 = ~(i112 | i109);
                                int i117 = ~(iElapsedRealtime | 4);
                                int i118 = -(-(((i116 & i117) | (i116 ^ i117)) * (-950)));
                                int i119 = (i115 & i118) + (i118 | i115) + (((~((i109 & iElapsedRealtime) | (i109 ^ iElapsedRealtime))) | (~((~iElapsedRealtime) | 4))) * 950);
                                int keyRepeatTimeout = ViewConfiguration.getKeyRepeatTimeout() >> 16;
                                Object[] objArr11 = new Object[1];
                                f("�\u0003\u0001\u000e\u0003\u0001\u0010￬�\uffff\u0007�\u0003\u0001￩�\n", ((i108 | 17) << 1) - (i108 ^ 17), false, i119, (keyRepeatTimeout ^ 149) + ((keyRepeatTimeout & 149) << 1), objArr11);
                                Object objInvoke = cls.getMethod((String) objArr11[0], null).invoke(context, null);
                                try {
                                    int iBlue = 23 - Color.blue(0);
                                    int i120 = -(ViewConfiguration.getKeyRepeatDelay() >> 16);
                                    int i121 = i120 * 141;
                                    int i122 = ((i121 | (-3197)) << 1) - (i121 ^ (-3197));
                                    int i123 = ~i120;
                                    int i124 = ~((i123 ^ 23) | (i123 & 23));
                                    int i125 = ~(i123 | i3);
                                    int i126 = -(-(((i124 & i125) | (i124 ^ i125)) * (-280)));
                                    int i127 = (i122 & i126) + (i122 | i126);
                                    int i128 = ~((i123 & i3) | (i123 ^ i3));
                                    int i129 = ~(((-24) ^ i3) | ((-24) & i3));
                                    int i130 = ((i128 & i129) | (i128 ^ i129)) * 140;
                                    int i131 = ((i127 | i130) << 1) - (i130 ^ i127);
                                    int i132 = ~i120;
                                    int i133 = (i132 ^ (-24)) | (i132 & (-24));
                                    int i134 = ~((i133 & i3) | (i133 ^ i3));
                                    int i135 = ~i3;
                                    int i136 = i132 | i135;
                                    int i137 = (~((i136 ^ 23) | (i136 & 23))) | i134;
                                    int i138 = ~(i120 | (-24) | i20);
                                    int i139 = -(-(((i138 & i137) | (i137 ^ i138)) * 140));
                                    int i140 = (i131 ^ i139) + ((i139 & i131) << 1);
                                    int i141 = -(CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1));
                                    Object[] objArr12 = new Object[1];
                                    f("￼\t\uffff\r\n\u0004\uffff\uffc9\ufffe\n\t\u000f\u0000\t\u000f\uffc9\uffde\n\t\u000f\u0000\u0013\u000f", iBlue, false, i140, (i141 ^ 150) + ((i141 & 150) << 1), objArr12);
                                    Class<?> cls2 = Class.forName((String) objArr12[0]);
                                    byte b3 = (byte) (11 - (~(-(-Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING)))));
                                    int i142 = -Color.rgb(0, 0, 0);
                                    Object[] objArr13 = new Object[1];
                                    g("\u001c\u0007\t\u000b\u0012\u000b\u0019\b\u001c\u0007\u0012\t#\u0004", b3, (i142 & (-16777202)) + (i142 | (-16777202)), objArr13);
                                    try {
                                        Object[] objArr14 = {cls2.getMethod((String) objArr13[0], null).invoke(context, null), 64};
                                        int i143 = -(ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1));
                                        int i144 = -(-TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0));
                                        int i145 = (i144 & 33) + (i144 | 33);
                                        Object[] objArr15 = new Object[1];
                                        g("\f\u0007+\"\u001b)*,\u0006\u0012\u0007\t\u0006\u0007\u000f\u0001 (-\b\u0012\u000b\u0019\b\u001c\u0007\u0019\f\u0007\f\u001c\u0007㙃", (byte) (((i143 | 92) << 1) - (i143 ^ 92)), i145, objArr15);
                                        Class<?> cls3 = Class.forName((String) objArr15[0]);
                                        int i146 = -(ViewConfiguration.getDoubleTapTimeout() >> 16);
                                        int i147 = (i146 ^ 14) + ((i146 & 14) << 1);
                                        int i148 = -TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0);
                                        Object[] objArr16 = new Object[1];
                                        f("\u0002\n￥\u0001\u0003�\u0007\uffff�￬\u0010\u0001\u0003\u000b", i147, true, (i148 ^ 13) + ((i148 & 13) << 1), 148 - (~(-ExpandableListView.getPackedPositionGroup(0L))), objArr16);
                                        Object objInvoke2 = cls3.getMethod((String) objArr16[0], String.class, Integer.TYPE).invoke(objInvoke, objArr14);
                                        int iGreen = Color.green(0);
                                        int i149 = ~(((-31) ^ i3) | ((-31) & i3));
                                        int i150 = ~((iGreen ^ 30) | (iGreen & 30));
                                        int i151 = (iGreen * (-501)) + 15090 + (((i149 & i150) | (i149 ^ i150)) * (-502));
                                        int i152 = ((-31) ^ i135) | ((-31) & i135);
                                        int i153 = i151 + ((~((i152 & iGreen) | (i152 ^ iGreen))) * (-502));
                                        int i154 = ~iGreen;
                                        int i155 = i153 + (((~((i154 & i3) | (i154 ^ i3))) | (-31)) * 502);
                                        int i156 = 27 - (~(-TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0)));
                                        int mode = View.MeasureSpec.getMode(0);
                                        int iNextInt = new Random().nextInt();
                                        int i157 = (mode ^ iNextInt) | (mode & iNextInt);
                                        int i158 = ((mode * 677) - 98550) + (((i157 & (-147)) | (i157 ^ (-147))) * (-676));
                                        int i159 = ~(((-147) ^ mode) | ((-147) & mode));
                                        int i160 = ~iNextInt;
                                        int i161 = ~((i160 ^ mode) | (i160 & mode));
                                        int i162 = i158 + (((i159 ^ i161) | (i161 & i159)) * 676);
                                        int i163 = ~((~mode) | (-147));
                                        int i164 = ~iNextInt;
                                        int i165 = ~(((-147) ^ i164) | ((-147) & i164));
                                        int i166 = (i163 ^ i165) | (i163 & i165);
                                        int i167 = ~((mode & 146) | (mode ^ 146) | iNextInt);
                                        int i168 = -(-(((i167 & i166) | (i166 ^ i167)) * 676));
                                        Object[] objArr17 = new Object[1];
                                        f("\r￨\u0004\u0006\u0000\n\u0002\u0000\uffefￍ\f\u000fￍ\u0013\r\u0004\u0013\r\u000e\u0002ￍ\u0003\b\u000e\u0011\u0003\r\u0000\u000e\u0005", i155, true, i156, (i162 & i168) + (i168 | i162), objArr17);
                                        Class<?> cls4 = Class.forName((String) objArr17[0]);
                                        int iBlue2 = Color.blue(0);
                                        int iActiveCount = Thread.activeCount();
                                        int i169 = iBlue2 * 85;
                                        int i170 = (i169 & 10200) + (i169 | 10200);
                                        int i171 = ~iBlue2;
                                        int i172 = ~((i171 & (-121)) | (i171 ^ (-121)));
                                        int i173 = ~iBlue2;
                                        int i174 = ~iActiveCount;
                                        int i175 = ~(i173 | i174);
                                        int i176 = (i172 ^ i175) | (i172 & i175);
                                        int i177 = ~((-121) | i174);
                                        int i178 = (i176 & i177) | (i176 ^ i177);
                                        int i179 = ~((iBlue2 ^ 120) | (iBlue2 & 120) | iActiveCount);
                                        int i180 = -(-(((i178 & i179) | (i178 ^ i179)) * (-84)));
                                        int i181 = (i170 & i180) + (i180 | i170);
                                        int i182 = (~((-121) | iActiveCount)) | iBlue2;
                                        int i183 = ~iActiveCount;
                                        int i184 = ~((i183 ^ 120) | (i183 & 120));
                                        int i185 = ((i182 & i184) | (i182 ^ i184)) * (-84);
                                        byte b4 = (byte) ((((i181 ^ i185) + ((i185 & i181) << 1)) - (~(((~(iBlue2 | 120)) | (~(i183 | 120))) * 84))) - 1);
                                        int i186 = -(-(ViewConfiguration.getKeyRepeatTimeout() >> 16));
                                        int i187 = (i186 & 10) + (i186 | 10);
                                        Object[] objArr18 = new Object[1];
                                        g(")!\u001b\u0007\f\t\u0001\u001e\u0005#", b4, i187, objArr18);
                                        Object[] objArr19 = (Object[]) cls4.getField((String) objArr18[0]).get(objInvoke2);
                                        int length = objArr19.length;
                                        int i188 = 0;
                                        while (i188 < length) {
                                            Object obj = objArr19[i188];
                                            int i189 = -TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0);
                                            int i190 = i189 * (-300);
                                            int i191 = (i190 ^ 13288) + ((i190 & 13288) << 1);
                                            int i192 = (i189 ^ 44) | (i189 & 44);
                                            int i193 = (~((i192 & i3) | (i192 ^ i3))) * (-301);
                                            int i194 = (i191 ^ i193) + ((i193 & i191) << 1);
                                            int i195 = ~(((-45) ^ i3) | ((-45) & i3));
                                            int i196 = ~((i20 ^ i189) | (i20 & i189));
                                            int i197 = ~((~i189) | i3);
                                            byte b5 = (byte) (((i194 + (((i195 ^ i196) | (i196 & i195)) * (-301))) - (~(-(-((((-45) & i197) | ((-45) ^ i197)) * 301))))) - 1);
                                            int i198 = -(-TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0));
                                            Object[] objArr20 = new Object[1];
                                            g("\u0001/(-㗐", b5, ((i198 | 6) << 1) - (i198 ^ 6), objArr20);
                                            try {
                                                Object[] objArr21 = {(String) objArr20[0]};
                                                int i199 = -TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0);
                                                int i200 = ~i199;
                                                Object[] objArr22 = objArr19;
                                                int i201 = (((i199 * 868) + 29512) - (~(((~(i200 | i20)) | (~(((-35) ^ i135) | ((-35) & i135)))) * (-867)))) - 1;
                                                int i202 = ~((i200 ^ (-35)) | (i200 & (-35)));
                                                int i203 = ~((i200 ^ i3) | (i200 & i3));
                                                int i204 = (i202 ^ i203) | (i202 & i203);
                                                int i205 = ~(((-35) ^ i3) | ((-35) & i3));
                                                int i206 = -(-(((i204 ^ i205) | (i204 & i205)) * (-1734)));
                                                int i207 = (i201 & i206) + (i206 | i201);
                                                int i208 = ~i199;
                                                int i209 = ~((i208 & (-35)) | (i208 ^ (-35)) | i20);
                                                int i210 = (i200 ^ 34) | (i200 & 34);
                                                int i211 = ~((i210 & i3) | (i210 ^ i3));
                                                int i212 = (i209 & i211) | (i209 ^ i211);
                                                int i213 = ((-35) & i199) | ((-35) ^ i199);
                                                int i214 = ~((i213 & i3) | (i213 ^ i3));
                                                byte b10 = (byte) ((i207 - (~(-(-(((i212 & i214) | (i212 ^ i214)) * 867))))) - 1);
                                                int i215 = -View.MeasureSpec.getMode(0);
                                                int i216 = (i215 & 37) + (i215 | 37);
                                                Object[] objArr23 = new Object[1];
                                                g(" \u0007'\u0012/$\u0001\u0005\u0001\u001e\u001d\r-,\u0005\u0001$\u000f,\b\u0001\u001c\r\u001d0\u001c\u000b\u0012\u0007\u0001 \u0012\u0001\u000b\u000f\"㘅", b10, i216, objArr23);
                                                Class<?> cls5 = Class.forName((String) objArr23[0]);
                                                byte keyRepeatDelay2 = (byte) ((ViewConfiguration.getKeyRepeatDelay() >> 16) + 42);
                                                int i217 = -TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING);
                                                Object[] objArr24 = objArr3;
                                                int i218 = length;
                                                int iFreeMemory2 = (int) Runtime.getRuntime().freeMemory();
                                                int i219 = i217 * 829;
                                                int i220 = (i219 & 9119) + (i219 | 9119);
                                                int i221 = ~i217;
                                                int i222 = ~((i221 ^ (-12)) | (i221 & (-12)));
                                                int i223 = ~iFreeMemory2;
                                                int i224 = ~((i223 ^ i217) | (i223 & i217) | 11);
                                                int i225 = ((i222 ^ i224) | (i224 & i222)) * (-828);
                                                int i226 = ((i220 | i225) << 1) - (i225 ^ i220);
                                                int i227 = (i217 ^ 11) | (i217 & 11);
                                                int i228 = ~iFreeMemory2;
                                                int i229 = ((i226 - (~(((i228 & i227) | (i227 ^ i228)) * (-828)))) - 1) + ((~i227) * 828);
                                                Object[] objArr25 = new Object[1];
                                                g("\u001c\u0007\t\b\f)\t\f\u000b\u0006㘩", keyRepeatDelay2, i229, objArr25);
                                                Object objInvoke3 = cls5.getMethod((String) objArr25[0], String.class).invoke(null, objArr21);
                                                try {
                                                    int iIndexOf3 = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
                                                    int i230 = iIndexOf3 * (-947);
                                                    int i231 = ((i230 | 27521) << 1) - (i230 ^ 27521);
                                                    int i232 = ~iIndexOf3;
                                                    int i233 = ~((-30) | i);
                                                    int i234 = -(-(((i233 & i232) | (i232 ^ i233)) * (-948)));
                                                    int i235 = ((i231 | i234) << 1) - (i231 ^ i234);
                                                    int i236 = i232 | (-30);
                                                    int i237 = -(-((~((i236 & i135) | (i236 ^ i135))) * (-948)));
                                                    int i238 = (i235 ^ i237) + ((i237 & i235) << 1);
                                                    int i239 = ((iIndexOf3 & (-30)) | (iIndexOf3 ^ (-30))) * 948;
                                                    int i240 = ((i238 | i239) << 1) - (i239 ^ i238);
                                                    int i241 = -(-Color.rgb(0, 0, 0));
                                                    int i242 = (i241 ^ 16777227) + ((i241 & 16777227) << 1);
                                                    int i243 = -Color.argb(0, 0, 0, 0);
                                                    int i244 = (i243 & 149) + (i243 | 149);
                                                    Object[] objArr26 = new Object[1];
                                                    f("\n\u000b\uffffￊ\u0000\u0005\u000b\u000e\u0000\n�\u0001\u000e\u0011\u0010�\n\u0003\u0005\uffefￊ\t\fￊ\u0010\n\u0001\u0010", i240, true, i242, i244, objArr26);
                                                    Class<?> cls6 = Class.forName((String) objArr26[0]);
                                                    int i245 = -(-KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING));
                                                    Object[] objArr27 = new Object[1];
                                                    g("\r\u000f%\u0002\u0007\u0001\b$ \b㗿", (byte) ((i245 & 28) + (i245 | 28)), 10 - (~(-(-(ViewConfiguration.getPressedStateDuration() >> 16)))), objArr27);
                                                    try {
                                                        Object[] objArr28 = {new ByteArrayInputStream((byte[]) cls6.getMethod((String) objArr27[0], null).invoke(obj, null))};
                                                        byte b11 = (byte) (33 - (~(-View.MeasureSpec.getMode(0))));
                                                        int i246 = -Color.argb(0, 0, 0, 0);
                                                        int i247 = i246 * (-501);
                                                        int i248 = ~(((-38) ^ i) | ((-38) & i));
                                                        int i249 = ~((i246 ^ 37) | (i246 & 37));
                                                        int i250 = (((i247 ^ 18611) + ((i247 & 18611) << 1)) - (~(-(-(((i248 ^ i249) | (i248 & i249)) * (-502)))))) - 1;
                                                        int i251 = -(-((~(((-38) ^ i135) | ((-38) & i135) | i246)) * (-502)));
                                                        int i252 = ~i246;
                                                        int i253 = ~((i252 & i) | (i252 ^ i));
                                                        int i254 = (((i250 ^ i251) + ((i250 & i251) << 1)) - (~(-(-(((i253 & (-38)) | ((-38) ^ i253)) * 502))))) - 1;
                                                        Object[] objArr29 = new Object[1];
                                                        g(" \u0007'\u0012/$\u0001\u0005\u0001\u001e\u001d\r-,\u0005\u0001$\u000f,\b\u0001\u001c\r\u001d0\u001c\u000b\u0012\u0007\u0001 \u0012\u0001\u000b\u000f\"㘅", b11, i254, objArr29);
                                                        Class<?> cls7 = Class.forName((String) objArr29[0]);
                                                        int i255 = -Color.rgb(0, 0, 0);
                                                        int i256 = (i255 & (-16777197)) + (i255 | (-16777197));
                                                        int i257 = -(ViewConfiguration.getMaximumFlingVelocity() >> 16);
                                                        int iMaxMemory2 = (int) Runtime.getRuntime().maxMemory();
                                                        int i258 = i257 * 165;
                                                        int i259 = (i258 & (-1956)) + (i258 | (-1956));
                                                        int i260 = ~iMaxMemory2;
                                                        int i261 = ~((i260 & 12) | (i260 ^ 12));
                                                        int i262 = i259 + (((i261 & i257) | (i257 ^ i261)) * (-328)) + (((i257 ^ iMaxMemory2) | (i257 & iMaxMemory2)) * 164);
                                                        int i263 = ~i257;
                                                        int i264 = ~((i263 & (-13)) | (i263 ^ (-13)));
                                                        int i265 = ~(((-13) & iMaxMemory2) | ((-13) ^ iMaxMemory2));
                                                        int i266 = ~iMaxMemory2;
                                                        int i267 = (i257 & i266) | (i266 ^ i257);
                                                        Object[] objArr30 = new Object[1];
                                                        f("\ufffeￜ\ufffe\u000b\r\u0002\uffff\u0002￼\ufffa\r\ufffe\u0000\ufffe\u0007\ufffe\u000b\ufffa\r", i256, false, (i262 - (~(((~((i267 & 12) | (i267 ^ 12))) | ((i264 & i265) | (i264 ^ i265))) * 164))) - 1, 152 - (ViewConfiguration.getScrollDefaultDelay() >> 16), objArr30);
                                                        Object objInvoke4 = cls7.getMethod((String) objArr30[0], InputStream.class).invoke(objInvoke3, objArr28);
                                                        int i268 = 0;
                                                        while (i268 < 2) {
                                                            Object obj2 = objArr24[i268];
                                                            try {
                                                                int i269 = (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
                                                                Object[] objArr31 = new Object[1];
                                                                f("ￏ\u0014\u0006\u0004\u0016\u0013\n\u0015\u001aￏ\u0004\u0006\u0013\u0015ￏ\ufff9ￖ\uffd1ￚ￤\u0006\u0013\u0015\n\u0007\n\u0004\u0002\u0015\u0006\u000b\u0002\u0017\u0002", ((i269 | 34) << 1) - (i269 ^ 34), false, (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 30, 143 - (~(-Color.argb(0, 0, 0, 0))), objArr31);
                                                                Class<?> cls8 = Class.forName((String) objArr31[0]);
                                                                int i270 = -(-(ViewConfiguration.getJumpTapTimeout() >> 16));
                                                                int i271 = (i270 ^ 23) + ((i270 & 23) << 1);
                                                                int i272 = -(PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                                                                int i273 = ((i272 | 4) << 1) - (i272 ^ 4);
                                                                int i274 = -(ViewConfiguration.getWindowTouchSlop() >> 8);
                                                                int iActiveCount2 = Thread.activeCount();
                                                                int i275 = (i274 * 465) - 66672;
                                                                int i276 = ~iActiveCount2;
                                                                int i277 = (~(((-145) ^ i276) | ((-145) & i276))) | (~(((-145) ^ i274) | ((-145) & i274)));
                                                                int i278 = ~((i276 ^ i274) | (i276 & i274));
                                                                int i279 = ((i277 & i278) | (i277 ^ i278)) * 464;
                                                                int i280 = (i275 & i279) + (i279 | i275);
                                                                int i281 = ~i274;
                                                                int i282 = -(-(((i281 & iActiveCount2) | (iActiveCount2 ^ i281) | (-145)) * (-464)));
                                                                int i283 = ((((i280 | i282) << 1) - (i282 ^ i280)) - (~(-(-(((~(((-145) & i274) | ((-145) ^ i274))) | (~((i274 & iActiveCount2) | (i274 ^ iActiveCount2)))) * 464))))) - 1;
                                                                Object[] objArr32 = new Object[1];
                                                                f("\ufff4\u0015\u0006\b\r\u0002\u0011\n\u0004\u000f\n\u0013\ufff1\uffd1\uffd1ￖ\ufff9\u0015\u0004\u0006\u000b\u0003\u0016", i271, true, i273, i283, objArr32);
                                                                if (obj2.equals(cls8.getMethod((String) objArr32[0], null).invoke(objInvoke4, null))) {
                                                                    Object[] objArr33 = new Object[i21];
                                                                    objArr33[0] = new int[]{i};
                                                                    objArr33[1] = new int[]{(i & (-2)) | (i20 & 1)};
                                                                    objArr33[3] = new int[1];
                                                                    objArr33[2] = null;
                                                                    int i284 = (-1051949852) + (((~((-680108944) | i)) | 8397573) * 1504) + ((~((-671711371) | i)) * (-1504)) + 2034615392;
                                                                    int i285 = i284 * 1435;
                                                                    int i286 = (((-11456) | i285) << 1) - (i285 ^ (-11456));
                                                                    int i287 = (i284 | (-17)) * (-1434);
                                                                    int i288 = (i286 ^ i287) + ((i287 & i286) << 1);
                                                                    int i289 = ~((i135 ^ i284) | (i135 & i284));
                                                                    int i290 = ~((i284 ^ 16) | (i284 & 16));
                                                                    int i291 = (i289 & i290) | (i289 ^ i290);
                                                                    int i292 = ~i284;
                                                                    int i293 = (i292 & (-17)) | ((-17) ^ i292);
                                                                    int i294 = ~((i293 & i) | (i293 ^ i));
                                                                    int i295 = -(-(((i291 & i294) | (i291 ^ i294)) * 717));
                                                                    int i296 = (i288 & i295) + (i295 | i288);
                                                                    int i297 = ~i284;
                                                                    int i298 = ~((i297 & (-17)) | ((-17) ^ i297) | i20);
                                                                    int i299 = ~(i284 | 16);
                                                                    int i300 = (i298 & i299) | (i298 ^ i299);
                                                                    int i301 = ~(i284 | i);
                                                                    int i302 = i296 + (((i300 & i301) | (i300 ^ i301)) * 717);
                                                                    int iMyUid = Process.myUid();
                                                                    int i303 = i302 * (-947);
                                                                    int i304 = i2 * 949;
                                                                    int i305 = ((i303 | i304) << 1) - (i303 ^ i304);
                                                                    int i306 = ~i302;
                                                                    int i307 = ~i2;
                                                                    int i308 = ~((i307 ^ iMyUid) | (i307 & iMyUid));
                                                                    int i309 = (i305 - (~(-(-(((i308 & i306) | (i306 ^ i308)) * (-948)))))) - 1;
                                                                    int i310 = ~i2;
                                                                    int i311 = (i306 & i310) | (i306 ^ i310);
                                                                    int i312 = ~iMyUid;
                                                                    int i313 = (~((i312 & i311) | (i311 ^ i312))) * (-948);
                                                                    int i314 = (i309 ^ i313) + ((i313 & i309) << 1);
                                                                    int i315 = -(-(((i302 ^ i307) | (i307 & i302)) * 948));
                                                                    int i316 = (i314 ^ i315) + ((i315 & i314) << 1);
                                                                    int i317 = i316 << 13;
                                                                    int i318 = (i317 & (~i316)) | ((~i317) & i316);
                                                                    int i319 = i318 >>> 17;
                                                                    int i320 = (i318 | i319) & (~(i318 & i319));
                                                                    int i321 = i320 << 5;
                                                                    ((int[]) objArr33[3])[0] = ((~i320) & i321) | ((~i321) & i320);
                                                                    return objArr33;
                                                                }
                                                                i268++;
                                                                i21 = 4;
                                                            } catch (Throwable th2) {
                                                                Throwable cause = th2.getCause();
                                                                if (cause != null) {
                                                                    throw cause;
                                                                }
                                                                throw th2;
                                                            }
                                                        }
                                                        i188++;
                                                        objArr19 = objArr22;
                                                        i3 = i;
                                                        objArr3 = objArr24;
                                                        length = i218;
                                                        i21 = 4;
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
            Object[] objArr34 = new Object[4];
            objArr34[0] = new int[]{i};
            objArr34[1] = new int[]{i};
            objArr34[c2] = new int[1];
            objArr34[2] = null;
            int iMaxMemory3 = (int) Runtime.getRuntime().maxMemory();
            int i322 = (~((-403205379) | iMaxMemory3)) | 268437762;
            int i323 = ~((~iMaxMemory3) | 459275682);
            int i324 = (-1955557296) + ((i322 | i323) * (-470)) + (((~(iMaxMemory3 | (-134767617))) | i323) * 470);
            int i325 = ((i324 << 1) - i324) + i2;
            int i326 = i325 ^ (i325 << 13);
            int i327 = i326 >>> 17;
            int i328 = (i326 | i327) & (~(i326 & i327));
            int i329 = i328 << 5;
            ((int[]) objArr34[c2])[0] = (i328 | i329) & (~(i328 & i329));
            return objArr34;
        }

        /* JADX WARN: Code duplicated, block: B:45:0x01ac  */
        /* JADX WARN: Code duplicated, block: B:46:0x01ad  */
        private static void f(String str, int i, boolean z, int i2, int i3, Object[] objArr) throws Throwable {
            char[] charArray;
            Throwable cause;
            int i4;
            if (str != null) {
                $10 = ($11 + 107) % 128;
                charArray = str.toCharArray();
            } else {
                charArray = str;
            }
            char[] cArr = charArray;
            m mVar = new m();
            char[] cArr2 = new char[i];
            mVar.d = 0;
            while (true) {
                int i5 = mVar.d;
                if (i5 >= i) {
                    break;
                }
                char c2 = cArr[i5];
                mVar.e = c2;
                char c3 = (char) (i3 + c2);
                cArr2[i5] = c3;
                try {
                    Object[] objArr2 = {Integer.valueOf(c3), Integer.valueOf(a)};
                    Object objE = e.e(-1799938123);
                    if (objE == null) {
                        int iMakeMeasureSpec = 1274 - View.MeasureSpec.makeMeasureSpec(0, 0);
                        int size = 19 - View.MeasureSpec.getSize(0);
                        char cMyTid = (char) (Process.myTid() >> 22);
                        byte b2 = (byte) 0;
                        i4 = 224540892;
                        byte b3 = (byte) (b2 - 1);
                        String str$$c = $$c(b2, b3, (byte) (b3 + 3));
                        Class cls = Integer.TYPE;
                        objE = e.a(iMakeMeasureSpec, size, cMyTid, 852698796, false, str$$c, new Class[]{cls, cls});
                    } else {
                        i4 = 224540892;
                    }
                    cArr2[i5] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    Object[] objArr3 = {mVar, mVar};
                    Object objE2 = e.e(i4);
                    if (objE2 == null) {
                        byte b4 = (byte) 0;
                        byte b5 = (byte) (b4 - 1);
                        objE2 = e.a(1161 - (KeyEvent.getMaxKeyCode() >> 16), TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 19, (char) (4787 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))), -1425669691, false, $$c(b4, b5, (byte) (b5 + 1)), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE2).invoke(null, objArr3);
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
                $11 = ($10 + 99) % 128;
                mVar.c = i2;
                char[] cArr3 = new char[i];
                System.arraycopy(cArr2, 0, cArr3, 0, i);
                int i10 = mVar.c;
                System.arraycopy(cArr3, 0, cArr2, i - i10, i10);
                int i11 = mVar.c;
                System.arraycopy(cArr3, i11, cArr2, 0, i - i11);
            }
            if (z) {
                $11 = ($10 + 33) % 128;
                char[] cArr4 = new char[i];
                mVar.d = 0;
                while (true) {
                    int i12 = mVar.d;
                    if (i12 >= i) {
                        break;
                    }
                    int i13 = $10 + 115;
                    $11 = i13 % 128;
                    if (i13 % 2 == 0) {
                        cArr4[i12] = cArr2[i >> i12];
                        Object[] objArr4 = {mVar, mVar};
                        Object objE3 = e.e(224540892);
                        if (objE3 == null) {
                            byte b10 = (byte) 0;
                            byte b11 = (byte) (b10 - 1);
                            objE3 = e.a(Color.green(0) + 1161, 19 - (ViewConfiguration.getTapTimeout() >> 16), (char) (4785 - ImageFormat.getBitsPerPixel(0)), -1425669691, false, $$c(b10, b11, (byte) (b11 + 1)), new Class[]{Object.class, Object.class});
                        }
                        ((Method) objE3).invoke(null, objArr4);
                    } else {
                        cArr4[i12] = cArr2[(i - i12) - 1];
                        Object[] objArr5 = {mVar, mVar};
                        Object objE4 = e.e(224540892);
                        if (objE4 == null) {
                            byte b12 = (byte) 0;
                            byte b13 = (byte) (b12 - 1);
                            objE4 = e.a(View.resolveSize(0, 0) + 1161, 19 - (ViewConfiguration.getTapTimeout() >> 16), (char) (View.resolveSizeAndState(0, 0, 0) + 4786), -1425669691, false, $$c(b12, b13, (byte) (b13 + 1)), new Class[]{Object.class, Object.class});
                        }
                        ((Method) objE4).invoke(null, objArr5);
                    }
                }
                cArr2 = cArr4;
            }
            objArr[0] = new String(cArr2);
        }

        private static void g(String str, byte b2, int i, Object[] objArr) throws Throwable {
            int i2;
            char c2;
            char[] charArray = str != null ? str.toCharArray() : str;
            f fVar = new f();
            char[] cArr = b;
            Class cls = Integer.TYPE;
            int i3 = -725354824;
            float f = 0.0f;
            int i4 = 0;
            if (cArr != null) {
                int length = cArr.length;
                char[] cArr2 = new char[length];
                int i5 = 0;
                while (i5 < length) {
                    $10 = ($11 + 99) % 128;
                    try {
                        Object[] objArr2 = {Integer.valueOf(cArr[i5])};
                        Object objE = e.e(i3);
                        if (objE == null) {
                            byte b3 = (byte) i4;
                            byte b4 = (byte) (b3 - 1);
                            objE = e.a(2118 - (ViewConfiguration.getEdgeSlop() >> 16), (TypedValue.complexToFloat(i4) > f ? 1 : (TypedValue.complexToFloat(i4) == f ? 0 : -1)) + 20, (char) (15338 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i4, i4)), 1923600289, false, $$c(b3, b4, (byte) (b4 & 34)), new Class[]{cls});
                        }
                        cArr2[i5] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                        i5++;
                        i3 = i3;
                        f = f;
                        i4 = 0;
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
            int i10 = i3;
            float f2 = f;
            Object[] objArr3 = {Integer.valueOf(e)};
            Object objE2 = e.e(i10);
            if (objE2 == null) {
                byte b5 = (byte) 0;
                byte b10 = (byte) (b5 - 1);
                objE2 = e.a(2117 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING), 20 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), (char) (TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 15338), 1923600289, false, $$c(b5, b10, (byte) (b10 & 34)), new Class[]{cls});
            }
            char cCharValue = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
            char[] cArr3 = new char[i];
            char c3 = 2;
            if (i % 2 != 0) {
                int i11 = $11 + 59;
                $10 = i11 % 128;
                if (i11 % 2 != 0) {
                    i2 = i + 107;
                    cArr3[i2] = (char) (charArray[i2] * b2);
                } else {
                    i2 = i - 1;
                    cArr3[i2] = (char) (charArray[i2] - b2);
                }
            } else {
                i2 = i;
            }
            char c4 = 1;
            if (i2 > 1) {
                fVar.a = 0;
                while (true) {
                    int i12 = fVar.a;
                    if (i12 >= i2) {
                        break;
                    }
                    $11 = ($10 + 57) % 128;
                    char c5 = charArray[i12];
                    fVar.c = c5;
                    char c10 = charArray[i12 + 1];
                    fVar.d = c10;
                    if (c5 == c10) {
                        cArr3[i12] = (char) (c5 - b2);
                        cArr3[i12 + 1] = (char) (c10 - b2);
                        c2 = c3;
                        c4 = c4;
                    } else {
                        Object[] objArr4 = new Object[13];
                        objArr4[12] = fVar;
                        objArr4[11] = Integer.valueOf(cCharValue);
                        objArr4[10] = fVar;
                        objArr4[9] = fVar;
                        objArr4[8] = Integer.valueOf(cCharValue);
                        objArr4[7] = fVar;
                        objArr4[6] = fVar;
                        objArr4[5] = Integer.valueOf(cCharValue);
                        objArr4[4] = fVar;
                        objArr4[3] = fVar;
                        objArr4[c3] = Integer.valueOf(cCharValue);
                        objArr4[c4] = fVar;
                        c2 = c3;
                        objArr4[0] = fVar;
                        Object objE3 = e.e(1841057700);
                        if (objE3 == null) {
                            int i13 = 2387 - (ViewConfiguration.getScrollFriction() > f2 ? 1 : (ViewConfiguration.getScrollFriction() == f2 ? 0 : -1));
                            int iIndexOf = 17 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                            char cRgb = (char) (Color.rgb(0, 0, 0) + 16781895);
                            Class cls2 = Integer.TYPE;
                            objE3 = e.a(i13, iIndexOf, cRgb, -875006275, false, "H", new Class[]{Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class});
                        }
                        int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                        int i14 = fVar.j;
                        if (iIntValue == i14) {
                            $11 = ($10 + 89) % 128;
                            Object[] objArr5 = new Object[11];
                            objArr5[10] = fVar;
                            objArr5[9] = Integer.valueOf(cCharValue);
                            objArr5[8] = fVar;
                            objArr5[7] = Integer.valueOf(cCharValue);
                            objArr5[6] = Integer.valueOf(cCharValue);
                            objArr5[5] = fVar;
                            objArr5[4] = fVar;
                            objArr5[3] = Integer.valueOf(cCharValue);
                            objArr5[c2] = Integer.valueOf(cCharValue);
                            objArr5[c4] = fVar;
                            objArr5[0] = fVar;
                            Object objE4 = e.e(484423241);
                            if (objE4 == null) {
                                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0) + 1199;
                                int i15 = 19 - (ViewConfiguration.getScrollFriction() > f2 ? 1 : (ViewConfiguration.getScrollFriction() == f2 ? 0 : -1));
                                char c11 = (char) ((AudioTrack.getMaxVolume() > f2 ? 1 : (AudioTrack.getMaxVolume() == f2 ? 0 : -1)) - 1);
                                byte b11 = (byte) 0;
                                byte b12 = (byte) (b11 - 1);
                                String str$$c = $$c(b11, b12, (byte) (b12 & 35));
                                Class cls3 = Integer.TYPE;
                                objE4 = e.a(iMakeMeasureSpec, i15, c11, -1162113200, false, str$$c, new Class[]{Object.class, Object.class, cls3, cls3, Object.class, Object.class, cls3, cls3, Object.class, cls3, Object.class});
                            }
                            int iIntValue2 = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                            int i16 = (fVar.e * cCharValue) + fVar.j;
                            int i17 = fVar.a;
                            cArr3[i17] = cArr[iIntValue2];
                            cArr3[i17 + 1] = cArr[i16];
                        } else {
                            int i18 = fVar.b;
                            int i19 = fVar.e;
                            if (i18 == i19) {
                                int i20 = ((fVar.h + cCharValue) - 1) % cCharValue;
                                fVar.h = i20;
                                int i21 = ((i14 + cCharValue) - 1) % cCharValue;
                                fVar.j = i21;
                                int i22 = (i19 * cCharValue) + i21;
                                int i23 = fVar.a;
                                cArr3[i23] = cArr[(i18 * cCharValue) + i20];
                                cArr3[i23 + 1] = cArr[i22];
                            } else {
                                int i24 = (i18 * cCharValue) + i14;
                                int i25 = (i19 * cCharValue) + fVar.h;
                                int i26 = fVar.a;
                                cArr3[i26] = cArr[i24];
                                cArr3[i26 + 1] = cArr[i25];
                            }
                        }
                    }
                    fVar.a += 2;
                    c3 = c2;
                    c4 = c4;
                }
            }
            $11 = ($10 + 37) % 128;
            for (int i27 = 0; i27 < i; i27++) {
                cArr3[i27] = (char) (cArr3[i27] ^ 13722);
            }
            String str2 = new String(cArr3);
            $11 = ($10 + 21) % 128;
            objArr[0] = str2;
        }

        static void init$0() {
            $$a = new byte[]{19, -56, 36, 117};
            $$b = 228;
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public boolean canParse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
            int i = c + 69;
            d = i % 128;
            if (i % 2 != 0) {
                return seosTag.equals(Diversifier.DIVERSIFIER_TAG);
            }
            seosTag.equals(Diversifier.DIVERSIFIER_TAG);
            throw null;
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public /* bridge */ /* synthetic */ SeosObject parse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
            int i = c + 27;
            d = i % 128;
            int i2 = i % 2;
            Diversifier diversifier = parse(seosTag, seosTag2, bArr);
            if (i2 == 0) {
                int i3 = 41 / 0;
            }
            int i4 = d + 61;
            c = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 55 / 0;
            }
            return diversifier;
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public Diversifier parse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
            Diversifier diversifier = new Diversifier(bArr);
            int i = c + 35;
            d = i % 128;
            if (i % 2 != 0) {
                return diversifier;
            }
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0025). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(byte r6, byte r7, byte r8) {
        /*
            int r8 = r8 * 2
            int r8 = 1 - r8
            byte[] r0 = com.assaabloy.seos.access.domain.Diversifier.$$a
            int r7 = r7 * 4
            int r7 = 4 - r7
            int r6 = 121 - r6
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r6
            r6 = r8
            r4 = r2
            goto L25
        L15:
            r3 = r2
        L16:
            int r4 = r3 + 1
            byte r5 = (byte) r6
            r1[r3] = r5
            if (r4 != r8) goto L23
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L23:
            r3 = r0[r7]
        L25:
            int r6 = r6 + r3
            int r7 = r7 + 1
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.domain.Diversifier.$$c(byte, byte, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        h = 0;
        g = 1;
        a = 0;
        c = 1;
        e();
        DIVERSIFIER_TAG = new SeosTag(207);
        int i = h + 93;
        g = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public Diversifier(byte[] bArr) throws Throwable {
        super(DIVERSIFIER_TAG, bArr, true, AmrObjectPriority.DIVERSIFIER_PRIORITY);
        Object[] objArr = new Object[1];
        i(TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0), "\u0000\u0000\u0000\u0000", "㥳㡳꿻巀", (char) ((ViewConfiguration.getEdgeSlop() >> 16) + 25097), "\ue930䋥छॢ", objArr);
        DataValidator.length(bArr, 0, 14, ((String) objArr[0]).intern());
    }

    static void e() {
        e = -5063132714524906105L;
        b = 739601799;
        d = (char) 49359;
    }

    private static void i(int i, String str, String str2, char c2, String str3, Object[] objArr) throws Throwable {
        char[] charArray;
        char[] charArray2;
        char[] charArray3 = str3 != null ? str3.toCharArray() : str3;
        if (str2 != null) {
            $11 = ($10 + 111) % 128;
            charArray = str2.toCharArray();
        } else {
            charArray = str2;
        }
        char[] cArr = charArray;
        int i2 = 2;
        Object obj = null;
        if (str != null) {
            int i3 = $10 + 125;
            $11 = i3 % 128;
            if (i3 % 2 == 0) {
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
        int length2 = cArr2.length;
        char[] cArr4 = new char[length2];
        int i4 = 0;
        System.arraycopy(charArray3, 0, cArr3, 0, length);
        System.arraycopy(cArr2, 0, cArr4, 0, length2);
        cArr3[0] = (char) (cArr3[0] ^ c2);
        cArr4[2] = (char) (cArr4[2] + ((char) i));
        int length3 = cArr.length;
        char[] cArr5 = new char[length3];
        hVar.d = 0;
        $10 = ($11 + 119) % 128;
        while (hVar.d < length3) {
            try {
                Object[] objArr2 = {hVar};
                Object objE = e.e(362015621);
                if (objE == null) {
                    objE = e.a((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 840, 16 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), (char) (59308 - (ViewConfiguration.getEdgeSlop() >> 16)), -1275604324, false, "s", new Class[]{Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE).invoke(obj, objArr2)).intValue();
                Object[] objArr3 = {hVar};
                Object objE2 = e.e(-700690952);
                if (objE2 == null) {
                    byte b2 = (byte) i4;
                    objE2 = e.a(1199 - (ExpandableListView.getPackedPositionForGroup(i4) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(i4) == 0L ? 0 : -1)), 18 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), (char) (1 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1))), 1884845281, false, $$c((byte) 8, b2, b2), new Class[]{Object.class});
                }
                int iIntValue2 = ((Integer) ((Method) objE2).invoke(obj, objArr3)).intValue();
                int i5 = cArr3[hVar.d % 4] * 32718;
                Object[] objArr4 = new Object[3];
                objArr4[i2] = Integer.valueOf(cArr4[iIntValue]);
                objArr4[1] = Integer.valueOf(i5);
                objArr4[i4] = hVar;
                Object objE3 = e.e(2118440965);
                Class cls = Integer.TYPE;
                if (objE3 == null) {
                    int i10 = i4;
                    byte b3 = (byte) i10;
                    objE3 = e.a(AndroidCharacter.getMirror('0') + 2090, 19 - ExpandableListView.getPackedPositionChild(0L), (char) TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, i10, i10), -668933860, false, $$c((byte) 9, b3, b3), new Class[]{Object.class, cls, cls});
                }
                ((Method) objE3).invoke(null, objArr4);
                int i11 = cArr3[iIntValue2] * 32718;
                Object[] objArr5 = new Object[i2];
                objArr5[1] = Integer.valueOf(cArr4[iIntValue]);
                objArr5[0] = Integer.valueOf(i11);
                Object objE4 = e.e(-378725242);
                if (objE4 == null) {
                    byte b4 = (byte) 0;
                    byte b5 = b4;
                    objE4 = e.a(2040 - ((Process.getThreadPriority(0) + 20) >> 6), 20 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) Color.blue(0), 1325999519, false, $$c(b4, b5, b5), new Class[]{cls, cls});
                }
                cArr4[iIntValue2] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                char c3 = hVar.e;
                cArr3[iIntValue2] = c3;
                int i12 = hVar.d;
                cArr5[i12] = (char) (((((long) (c3 ^ cArr[i12])) ^ (e ^ (-5063132714524906105L))) ^ ((long) ((int) (((long) b) ^ (-5063132714524906105L))))) ^ ((long) ((char) (((long) d) ^ (-5063132714524906105L)))));
                hVar.d = i12 + 1;
                i2 = 2;
                obj = null;
                i4 = 0;
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        }
        String str4 = new String(cArr5);
        int i13 = $10 + 63;
        $11 = i13 % 128;
        if (i13 % 2 == 0) {
            throw null;
        }
        objArr[0] = str4;
    }

    static void init$0() {
        $$a = new byte[]{39, 58, 106, -76};
        $$b = 99;
    }

    @Override // com.assaabloy.seos.access.domain.WritableSeosObjectBase, com.assaabloy.seos.access.domain.WritableSeosObject
    public final /* synthetic */ AmrObjectPriority amrObjectPriority() {
        int i = c + 79;
        a = i % 128;
        if (i % 2 == 0) {
            return super.amrObjectPriority();
        }
        super.amrObjectPriority();
        throw null;
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase
    public final /* synthetic */ boolean equals(Object obj) {
        a = (c + 73) % 128;
        boolean zEquals = super.equals(obj);
        int i = a + 99;
        c = i % 128;
        if (i % 2 != 0) {
            return zEquals;
        }
        throw null;
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase
    public final /* bridge */ /* synthetic */ int hashCode() {
        c = (a + 83) % 128;
        int iHashCode = super.hashCode();
        a = (c + 83) % 128;
        return iHashCode;
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase, com.assaabloy.seos.access.domain.SeosObject
    public final /* bridge */ /* synthetic */ byte[] seosData() {
        int i = c + 99;
        a = i % 128;
        int i2 = i % 2;
        byte[] bArrSeosData = super.seosData();
        if (i2 != 0) {
            int i3 = 54 / 0;
        }
        return bArrSeosData;
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase, com.assaabloy.seos.access.domain.SeosObject
    public final /* bridge */ /* synthetic */ SeosTag seosTag() {
        a = (c + 39) % 128;
        SeosTag seosTag = super.seosTag();
        c = (a + 107) % 128;
        return seosTag;
    }

    @Override // com.assaabloy.seos.access.domain.WritableSeosObjectBase, com.assaabloy.seos.access.domain.WritableSeosObject
    public final /* synthetic */ byte[] tlvEncode() {
        int i = a + 1;
        c = i % 128;
        int i2 = i % 2;
        byte[] bArrTlvEncode = super.tlvEncode();
        if (i2 == 0) {
            int i3 = 14 / 0;
        }
        int i4 = a + 23;
        c = i4 % 128;
        if (i4 % 2 != 0) {
            return bArrTlvEncode;
        }
        throw null;
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase
    public final String toString() {
        StringBuilder sb = new StringBuilder("Diversifier{data=");
        sb.append(HexUtils.toHex(seosData()));
        sb.append("}");
        String string = sb.toString();
        int i = a + 101;
        c = i % 128;
        if (i % 2 != 0) {
            return string;
        }
        throw null;
    }

    @Override // com.assaabloy.seos.access.domain.WritableSeosObjectBase, com.assaabloy.seos.access.domain.WritableSeosObject
    public final /* bridge */ /* synthetic */ boolean writeEmpty() {
        a = (c + 123) % 128;
        boolean zWriteEmpty = super.writeEmpty();
        a = (c + 91) % 128;
        return zWriteEmpty;
    }
}
