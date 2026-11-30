package com.assaabloy.mobilekeys.api.analytics;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.h;
import com.e.b.i;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.lang.reflect.Method;
import java.util.Random;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class AuthorizationResponse {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10;
    private static int $11;
    private static long a;
    private static char[] b;
    private static int c;
    private static int d;
    private static char e;
    private static int f;
    private static int g;
    private static boolean h;
    private static boolean i;

    @NotNull
    private final String authToken;
    private long bufferTime;
    private long capturedTime;

    @Nullable
    private String displayName;
    private final long expiresIn;

    @NotNull
    private String tokenType;

    @Nullable
    private String url;

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$e(short r6, short r7, short r8) {
        /*
            int r8 = r8 * 2
            int r0 = 1 - r8
            int r6 = r6 * 3
            int r6 = 3 - r6
            int r7 = r7 + 103
            byte[] r1 = com.assaabloy.mobilekeys.api.analytics.AuthorizationResponse.$$c
            byte[] r0 = new byte[r0]
            r2 = 0
            int r8 = 0 - r8
            if (r1 != 0) goto L17
            r4 = r7
            r3 = r2
            r7 = r6
            goto L2c
        L17:
            r3 = r2
        L18:
            int r6 = r6 + 1
            byte r4 = (byte) r7
            r0[r3] = r4
            if (r3 != r8) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L25:
            int r3 = r3 + 1
            r4 = r1[r6]
            r5 = r7
            r7 = r6
            r6 = r5
        L2c:
            int r4 = -r4
            int r6 = r6 + r4
            r5 = r7
            r7 = r6
            r6 = r5
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.analytics.AuthorizationResponse.$$e(short, short, short):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        f = 0;
        g = 1;
        a = -5491770278838556812L;
        d = 739601799;
        e = (char) 28039;
        b = new char[]{10340, 10354, 10362, 10343, 10365, 10356, 10261, 10364, 10337, 10263, 10358, 10353, 10342, 10359, 10301, 10336, 10300, 10346, 10360, 10367, 10352, 10252, 10339, 10357};
        c = 359803091;
        h = true;
        i = true;
    }

    public AuthorizationResponse(@NotNull String str, long j, @NotNull String str2, @Nullable String str3, long j2, long j3, @Nullable String str4) {
        Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(str2, ResidentOffersDataFactory.EMPTY_STRING);
        this.authToken = str;
        this.expiresIn = j;
        this.tokenType = str2;
        this.url = str3;
        this.capturedTime = j2;
        this.bufferTime = j3;
        this.displayName = str4;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x03be  */
    /* JADX WARN: Code duplicated, block: B:50:0x03c1 A[Catch: Exception -> 0x03be, TRY_LEAVE, TryCatch #2 {Exception -> 0x03be, blocks: (B:47:0x0399, B:50:0x03c1, B:52:0x03fe, B:54:0x0406, B:55:0x040c, B:51:0x03cb), top: B:88:0x0399, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0432  */
    /* JADX WARN: Code duplicated, block: B:61:0x043e  */
    /* JADX WARN: Code duplicated, block: B:62:0x0440  */
    /* JADX WARN: Code duplicated, block: B:63:0x0443 A[Catch: Exception -> 0x0491, TRY_ENTER, TRY_LEAVE, TryCatch #8 {Exception -> 0x0491, blocks: (B:57:0x040f, B:63:0x0443, B:65:0x0482, B:67:0x048a, B:68:0x0490, B:64:0x044d), top: B:97:0x040f, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x040f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static Object[] d(int i2, int i3) throws Throwable {
        Object[] objArr;
        Object[] objArr2;
        String str;
        boolean zEquals;
        boolean zEquals2;
        File file;
        FileReader fileReader;
        BufferedReader bufferedReader;
        int i4;
        File file2;
        FileReader fileReader2;
        BufferedReader bufferedReader2;
        try {
            Object[] objArr3 = new Object[1];
            j((KeyEvent.getMaxKeyCode() >> 16) + 1977792471, "쫳ǒ玘ੵ", "嚞쥃葖賝퓲䟕\u20c6ජ藦ણெ퉘\uf621疯岗梿\ude8a垕䦩", (char) ((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 59825), "ퟮ\ue2b7녵듩", objArr3);
            String strIntern = ((String) objArr3[0]).intern();
            Object[] objArr4 = new Object[1];
            k(null, (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 126, null, "\u0089\u008b\u0086\u0086\u008d\u008c\u008b\u008a\u0089\u0088\u0087\u0086\u0085\u0083\u0084\u0083\u0082\u0081", objArr4);
            String[] strArr = {strIntern, ((String) objArr4[0]).intern()};
            int i5 = 0;
            while (true) {
                if (i5 >= 2) {
                    objArr = new Object[]{new int[]{i2}, new int[]{i2}, null, new int[]{i ^ (i << 5)}};
                    int i10 = i3 + (((~((-1601563) | i2)) | 176652608) * 501) + 1616687490 + ((~((-1601563) | (~i2))) * 501);
                    int i11 = (i10 << 13) ^ i10;
                    int i12 = i11 ^ (i11 >>> 17);
                    break;
                }
                String str2 = strArr[i5];
                Object[] objArr5 = new Object[1];
                k(null, 126 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING), null, "\u0086\u008d\u008c\u008b\u008a\u008f\u0090\u0088\u008f\u008e\u0083\u0088\u0089\u008e\u0085\u0082", objArr5);
                Class<?> cls = Class.forName(((String) objArr5[0]).intern());
                if (((Boolean) cls.getMethod(str2, null).invoke(cls, null)).booleanValue()) {
                    g = (f + 87) % 128;
                    objArr = new Object[]{new int[]{i2}, new int[]{i2 ^ 1}, null, new int[]{i ^ (i << 5)}};
                    int i13 = (-1250095740) + (((~((-510647499) | i2)) | 303027200 | (~(217065946 | i2))) * (-754));
                    int i14 = ~((-303027201) | i2);
                    int i15 = ~i2;
                    int i16 = i3 + i13 + ((i14 | (~(520093146 | i15))) * (-754)) + (((-510647499) | i15) * 754) + 16;
                    int i17 = (i16 << 13) ^ i16;
                    int i18 = i17 ^ (i17 >>> 17);
                    break;
                }
                i5++;
            }
        } catch (Exception unused) {
            objArr = new Object[]{new int[]{i2}, new int[]{i2 ^ 2}, null, new int[]{i ^ (i << 5)}};
            int i19 = i3 + (((1341669206 + (((-152372737) | i2) * (-381))) + (((~((~i2) | 573210719)) | (-723453467)) * 381)) - 2075529712);
            int i20 = (i19 << 13) ^ i19;
            int i21 = i20 ^ (i20 >>> 17);
        }
        if (i2 != ((int[]) objArr[1])[0]) {
            return objArr;
        }
        try {
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1828678542);
            if (objE == null) {
                int iMyTid = 1915 - (Process.myTid() >> 22);
                int iMyTid2 = 19 - (Process.myTid() >> 22);
                char tapTimeout = (char) (51163 - (ViewConfiguration.getTapTimeout() >> 16));
                byte b2 = (byte) 0;
                byte b3 = b2;
                Object[] objArr6 = new Object[1];
                l(b2, b3, b3, objArr6);
                objE = com.assaabloy.mobilekeys.api.internal.e.a(iMyTid, iMyTid2, tapTimeout, -895790441, false, (String) objArr6[0], new Class[0]);
            }
            long jLongValue = ((Long) ((Method) objE).invoke(null, null)).longValue();
            long j = -1501848750;
            long j2 = (((long) 491) * j) + (((long) (-489)) * jLongValue);
            char c2 = 0;
            long j3 = -1;
            long j4 = j ^ j3;
            long j5 = jLongValue ^ j3;
            long jMyTid = Process.myTid();
            long j10 = 490;
            long j11 = j2 + ((j4 | j5 | (jMyTid ^ j3)) * ((long) (-490))) + ((((jMyTid | j5) ^ j3) | ((j | j5) ^ j3)) * j10) + (j10 * j4) + ((long) 1851047573);
            int i22 = ~i2;
            int i23 = ((int) (j11 >> 32)) & (1083443136 + (((~(1518449983 | i22)) | 1339290901) * (-865)) + ((~((-1518449984) | i2)) * 865) + (((~(i22 | (-1518449984))) | (~(1339290901 | i22))) * 865));
            int iMyUid = Process.myUid();
            if ((i23 | (((int) j11) & ((((~(2078277626 | iMyUid)) | 285286416) * 449) + 1212361072 + (((~((~iMyUid) | 2078277626)) | 285286416) * 449)))) == 1) {
                g = (f + 71) % 128;
                objArr2 = new Object[]{new int[]{i2}, new int[]{i2 ^ 10}, null, new int[1]};
                int i24 = ~Process.myUid();
                int i25 = i3 + (-1343720484) + ((~((-100663329) | i24)) * 52) + (((~(838049743 | i24)) | (~(110336298 | i24)) | (-938713072)) * (-52)) + (((~(i24 | (-838049744))) | 9672970) * 52) + 16;
                int i26 = (i25 << 13) ^ i25;
                int i27 = i26 ^ (i26 >>> 17);
                ((int[]) objArr2[3])[0] = i27 ^ (i27 << 5);
            } else {
                objArr2 = new Object[]{new int[]{i2}, new int[]{i2}, null, new int[1]};
                int elapsedCpuTime = (int) Process.getElapsedCpuTime();
                int i28 = i3 + (-1484259712) + (((~(elapsedCpuTime | 653280320)) | (-74433125)) * (-465)) + ((653280320 | (~((-74433125) | elapsedCpuTime))) * 930) + ((elapsedCpuTime | (-1016357)) * 465);
                int i29 = (i28 << 13) ^ i28;
                int i30 = i29 ^ (i29 >>> 17);
                ((int[]) objArr2[3])[0] = i30 ^ (i30 << 5);
            }
            if (i2 != ((int[]) objArr2[1])[0]) {
                return objArr2;
            }
            try {
                try {
                    Object[] objArr7 = new Object[1];
                    k(null, (KeyEvent.getMaxKeyCode() >> 16) + SignalFilter.MAX_RSSI, null, "\u0089\u008b\u0095\u0082\u0089\u0084\u0096\u0084\u0085\u008b\u0089\u0089\u008d\u0095\u0091\u0086\u0085\u0083\u0095\u0082\u0089\u0084\u0091\u0086\u008d\u008c\u008b\u008e\u0091\u0094\u008b\u0085\u0089\u008b\u0093\u0091\u0090\u0092\u0090\u0091", objArr7);
                    File file3 = new File(((String) objArr7[0]).intern());
                    if (file3.canRead()) {
                        FileReader fileReader3 = new FileReader(file3);
                        BufferedReader bufferedReader3 = new BufferedReader(fileReader3);
                        try {
                            String line = bufferedReader3.readLine();
                            Object[] objArr8 = new Object[1];
                            j(932613842 - (ViewConfiguration.getTouchSlop() >> 8), "쫳ǒ玘ੵ", "겭꣡牌", (char) ((ViewConfiguration.getPressedStateDuration() >> 16) + 33220), "튕階쐷ﺁ", objArr8);
                            if (line.equals(((String) objArr8[0]).intern())) {
                                fileReader3.close();
                                bufferedReader3.close();
                            } else {
                                g = (f + 73) % 128;
                                fileReader3.close();
                                bufferedReader3.close();
                                str = line;
                            }
                            Object[] objArr9 = new Object[1];
                            k(null, (ViewConfiguration.getFadingEdgeLength() >> 16) + SignalFilter.MAX_RSSI, null, "\u008e\u008b\u0094\u008c\u0082\u0085\u008b\u0096\u008b\u0095\u0082\u0089\u0084\u0098\u0091\u0094\u008b\u0085\u0089\u008b\u0093\u0091\u0090\u0092\u0090\u0091\u0095\u0088\u0089\u0097\u0091", objArr9);
                            file2 = new File(((String) objArr9[0]).intern());
                            if (file2.canRead()) {
                                fileReader2 = new FileReader(file2);
                                bufferedReader2 = new BufferedReader(fileReader2);
                                try {
                                    String line2 = bufferedReader2.readLine();
                                    Object[] objArr10 = new Object[1];
                                    j(623960741 - (ViewConfiguration.getTapTimeout() >> 16), "쫳ǒ玘ੵ", "ꍵ", (char) (ImageFormat.getBitsPerPixel(0) + 45926), "ꖄモ攥꒳", objArr10);
                                    zEquals = line2.equals(((String) objArr10[0]).intern());
                                    fileReader2.close();
                                    bufferedReader2.close();
                                } catch (Throwable th2) {
                                    fileReader2.close();
                                    bufferedReader2.close();
                                    throw th2;
                                }
                            } else {
                                zEquals = false;
                            }
                            if (zEquals) {
                                try {
                                    Object[] objArr11 = new Object[1];
                                    k(null, 127 - KeyEvent.normalizeMetaState(0), null, "\u0085\u0088\u0096\u0086\u0085\u0083\u0095\u0082\u0089\u0084\u0091\u0086\u0085\u0083\u0095\u0082\u0089\u0084\u0091\u0086\u008d\u008c\u008b\u008e\u0091\u0094\u008b\u0085\u0089\u008b\u0093\u0091\u0090\u0092\u0090\u0091", objArr11);
                                    file = new File(((String) objArr11[0]).intern());
                                    if (file.canRead()) {
                                        fileReader = new FileReader(file);
                                        bufferedReader = new BufferedReader(fileReader);
                                        try {
                                            String line3 = bufferedReader.readLine();
                                            Object[] objArr12 = new Object[1];
                                            j(623960741 - View.MeasureSpec.getMode(0), "쫳ǒ玘ੵ", "ꍵ", (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 45926), "ꖄモ攥꒳", objArr12);
                                            zEquals2 = line3.equals(((String) objArr12[0]).intern());
                                            fileReader.close();
                                            bufferedReader.close();
                                        } catch (Throwable th3) {
                                            fileReader.close();
                                            bufferedReader.close();
                                            throw th3;
                                        }
                                    } else {
                                        i4 = f + 27;
                                        g = i4 % 128;
                                        if (i4 % 2 == 0) {
                                            zEquals2 = true;
                                        } else {
                                            zEquals2 = false;
                                        }
                                    }
                                } catch (Exception unused2) {
                                    zEquals2 = false;
                                }
                                if (!zEquals2 && str != null) {
                                    f = (g + 5) % 128;
                                    Object[] objArr13 = {new int[]{i2}, new int[]{i2 ^ 20}, str, new int[1]};
                                    int iNextInt = new Random().nextInt();
                                    int i31 = ~iNextInt;
                                    int i32 = 1726100596 + (((~((-764806462) | i31)) | 763494693 | (~(37093016 | i31)) | (~((-35781249) | iNextInt))) * (-84));
                                    int i33 = (~(iNextInt | 37093016)) | 764806461;
                                    int i34 = ~(i31 | (-37093017));
                                    int i35 = i3 + i32 + ((i33 | i34) * (-84)) + ((35781248 | i34) * 84) + 16;
                                    int i36 = i35 ^ (i35 << 13);
                                    int i37 = i36 ^ (i36 >>> 17);
                                    ((int[]) objArr13[3])[0] = i37 ^ (i37 << 5);
                                    return objArr13;
                                }
                                c2 = 0;
                            }
                            Object[] objArr14 = new Object[4];
                            int[] iArr = new int[1];
                            objArr14[c2] = iArr;
                            int[] iArr2 = new int[1];
                            objArr14[1] = iArr2;
                            objArr14[3] = new int[1];
                            iArr[c2] = i2;
                            iArr2[c2] = i2;
                            objArr14[2] = null;
                            int iNextInt2 = new Random().nextInt();
                            int i38 = ~iNextInt2;
                            int i39 = i3 + 56461002 + (((~((-106663879) | i38)) | (~((-621049567) | iNextInt2))) * 217) + (((~(iNextInt2 | (-106663879))) | 67110598) * 217) + (((~((-621049567) | i38)) | 106663878) * 217);
                            int i40 = i39 ^ (i39 << 13);
                            int i41 = i40 ^ (i40 >>> 17);
                            ((int[]) objArr14[3])[0] = i41 ^ (i41 << 5);
                            return objArr14;
                        } catch (Throwable th4) {
                            fileReader3.close();
                            bufferedReader3.close();
                            throw th4;
                        }
                    }
                    int i42 = g + 51;
                    f = i42 % 128;
                    if (i42 % 2 != 0) {
                        throw null;
                    }
                } catch (Exception unused3) {
                }
                Object[] objArr15 = new Object[1];
                k(null, (ViewConfiguration.getFadingEdgeLength() >> 16) + SignalFilter.MAX_RSSI, null, "\u008e\u008b\u0094\u008c\u0082\u0085\u008b\u0096\u008b\u0095\u0082\u0089\u0084\u0098\u0091\u0094\u008b\u0085\u0089\u008b\u0093\u0091\u0090\u0092\u0090\u0091\u0095\u0088\u0089\u0097\u0091", objArr15);
                file2 = new File(((String) objArr15[0]).intern());
                if (file2.canRead()) {
                    zEquals = false;
                } else {
                    fileReader2 = new FileReader(file2);
                    bufferedReader2 = new BufferedReader(fileReader2);
                    String line4 = bufferedReader2.readLine();
                    Object[] objArr16 = new Object[1];
                    j(623960741 - (ViewConfiguration.getTapTimeout() >> 16), "쫳ǒ玘ੵ", "ꍵ", (char) (ImageFormat.getBitsPerPixel(0) + 45926), "ꖄモ攥꒳", objArr16);
                    zEquals = line4.equals(((String) objArr16[0]).intern());
                    fileReader2.close();
                    bufferedReader2.close();
                }
            } catch (Exception unused4) {
            }
            str = null;
            if (zEquals) {
                Object[] objArr17 = new Object[1];
                k(null, 127 - KeyEvent.normalizeMetaState(0), null, "\u0085\u0088\u0096\u0086\u0085\u0083\u0095\u0082\u0089\u0084\u0091\u0086\u0085\u0083\u0095\u0082\u0089\u0084\u0091\u0086\u008d\u008c\u008b\u008e\u0091\u0094\u008b\u0085\u0089\u008b\u0093\u0091\u0090\u0092\u0090\u0091", objArr17);
                file = new File(((String) objArr17[0]).intern());
                if (file.canRead()) {
                    i4 = f + 27;
                    g = i4 % 128;
                    if (i4 % 2 == 0) {
                        zEquals2 = true;
                    } else {
                        zEquals2 = false;
                    }
                } else {
                    fileReader = new FileReader(file);
                    bufferedReader = new BufferedReader(fileReader);
                    String line5 = bufferedReader.readLine();
                    Object[] objArr18 = new Object[1];
                    j(623960741 - View.MeasureSpec.getMode(0), "쫳ǒ玘ੵ", "ꍵ", (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 45926), "ꖄモ攥꒳", objArr18);
                    zEquals2 = line5.equals(((String) objArr18[0]).intern());
                    fileReader.close();
                    bufferedReader.close();
                }
                if (!zEquals2) {
                }
                c2 = 0;
            }
            Object[] objArr19 = new Object[4];
            int[] iArr3 = new int[1];
            objArr19[c2] = iArr3;
            int[] iArr4 = new int[1];
            objArr19[1] = iArr4;
            objArr19[3] = new int[1];
            iArr3[c2] = i2;
            iArr4[c2] = i2;
            objArr19[2] = null;
            int iNextInt3 = new Random().nextInt();
            int i310 = ~iNextInt3;
            int i311 = i3 + 56461002 + (((~((-106663879) | i310)) | (~((-621049567) | iNextInt3))) * 217) + (((~(iNextInt3 | (-106663879))) | 67110598) * 217) + (((~((-621049567) | i310)) | 106663878) * 217);
            int i43 = i311 ^ (i311 << 13);
            int i44 = i43 ^ (i43 >>> 17);
            ((int[]) objArr19[3])[0] = i44 ^ (i44 << 5);
            return objArr19;
        } catch (Throwable th5) {
            Throwable cause = th5.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th5;
        }
    }

    static void init$0() {
        $$a = new byte[]{11, -103, 88, 68};
        $$b = 128;
    }

    static void init$1() {
        $$c = new byte[]{88, 110, 96, -36};
        $$d = 84;
    }

    private static void j(int i2, String str, String str2, char c2, String str3, Object[] objArr) throws Throwable {
        char[] charArray;
        char[] charArray2;
        char[] charArray3 = str3 != null ? str3.toCharArray() : str3;
        if (str2 != null) {
            charArray = str2.toCharArray();
            $10 = ($11 + 33) % 128;
        } else {
            charArray = str2;
        }
        char[] cArr = charArray;
        if (str != null) {
            $11 = ($10 + 115) % 128;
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
        int i3 = 0;
        System.arraycopy(charArray3, 0, cArr3, 0, length);
        System.arraycopy(cArr2, 0, cArr4, 0, length2);
        cArr3[0] = (char) (cArr3[0] ^ c2);
        char c3 = 2;
        cArr4[2] = (char) (cArr4[2] + ((char) i2));
        int length3 = cArr.length;
        char[] cArr5 = new char[length3];
        hVar.d = 0;
        while (hVar.d < length3) {
            try {
                Object[] objArr2 = {hVar};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(362015621);
                if (objE == null) {
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(840 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), 16 - Gravity.getAbsoluteGravity(i3, i3), (char) (59309 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))), -1275604324, false, "s", new Class[]{Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                Object[] objArr3 = {hVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-700690952);
                if (objE2 == null) {
                    byte b2 = (byte) i3;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(View.resolveSizeAndState(i3, i3, i3) + 1199, ExpandableListView.getPackedPositionType(0L) + 18, (char) (1 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))), 1884845281, false, $$e(b2, (byte) (b2 | 10), b2), new Class[]{Object.class});
                }
                int iIntValue2 = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                int i4 = cArr3[hVar.d % 4] * 32718;
                Object[] objArr4 = new Object[3];
                objArr4[c3] = Integer.valueOf(cArr4[iIntValue]);
                objArr4[1] = Integer.valueOf(i4);
                objArr4[i3] = hVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(2118440965);
                Class cls = Integer.TYPE;
                if (objE3 == null) {
                    byte b3 = (byte) i3;
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(2138 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 21, (char) (ExpandableListView.getPackedPositionForGroup(i3) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(i3) == 0 ? 0 : -1)), -668933860, false, $$e(b3, (byte) (b3 | 9), b3), new Class[]{Object.class, cls, cls});
                }
                ((Method) objE3).invoke(null, objArr4);
                int i5 = cArr3[iIntValue2] * 32718;
                Object[] objArr5 = new Object[2];
                objArr5[1] = Integer.valueOf(cArr4[iIntValue]);
                objArr5[i3] = Integer.valueOf(i5);
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-378725242);
                if (objE4 == null) {
                    int i10 = i3;
                    byte b4 = (byte) 0;
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(2040 - Drawable.resolveOpacity(i10, i10), (ViewConfiguration.getLongPressTimeout() >> 16) + 20, (char) (AudioTrack.getMinVolume() > 0 ? 1 : (AudioTrack.getMinVolume() == 0 ? 0 : -1)), 1325999519, false, $$e(b4, (byte) (b4 | 18), b4), new Class[]{cls, cls});
                }
                cArr4[iIntValue2] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                char c4 = hVar.e;
                cArr3[iIntValue2] = c4;
                int i11 = hVar.d;
                cArr5[i11] = (char) (((((long) (c4 ^ cArr[i11])) ^ (a ^ (-5063132714524906105L))) ^ ((long) ((int) (((long) d) ^ (-5063132714524906105L))))) ^ ((long) ((char) (((long) e) ^ (-5063132714524906105L)))));
                hVar.d = i11 + 1;
                c3 = 2;
                i3 = 0;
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

    private static void k(int[] iArr, int i2, String str, String str2, Object[] objArr) throws Throwable {
        float f2;
        char c2;
        int length;
        char[] cArr;
        int i3;
        float f3;
        String str3 = str2;
        Object bytes = str3;
        if (str3 != null) {
            bytes = str3.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        char[] charArray = str != null ? str.toCharArray() : str;
        i iVar = new i();
        char[] cArr2 = b;
        Class cls = Integer.TYPE;
        float f4 = 0.0f;
        if (cArr2 != null) {
            int i4 = $11 + 43;
            $10 = i4 % 128;
            if (i4 % 2 != 0) {
                length = cArr2.length;
                cArr = new char[length];
                i3 = 1;
            } else {
                length = cArr2.length;
                cArr = new char[length];
                i3 = 0;
            }
            while (i3 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr2[i3])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1324525669);
                    if (objE == null) {
                        f3 = f4;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(282 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), 46 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), (char) (TypedValue.complexToFraction(0, f4, f4) > f3 ? 1 : (TypedValue.complexToFraction(0, f4, f4) == f3 ? 0 : -1)), 392785538, false, "i", new Class[]{cls});
                    } else {
                        f3 = f4;
                    }
                    cArr[i3] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i3++;
                    f4 = f3;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            f2 = f4;
            c2 = 1;
            $11 = ($10 + 117) % 128;
            cArr2 = cArr;
        } else {
            f2 = 0.0f;
            c2 = 1;
        }
        Object[] objArr3 = {Integer.valueOf(c)};
        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1931699853);
        if (objE2 == null) {
            byte b2 = (byte) 0;
            byte b3 = b2;
            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1678 - View.combineMeasuredStates(0, 0), 19 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), (char) ((ViewConfiguration.getScrollBarSize() >> 8) + 8384), 716742762, false, $$e(b2, b3, b3), new Class[]{cls});
        }
        int iIntValue = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
        if (i) {
            int length2 = bArr.length;
            iVar.d = length2;
            char[] cArr3 = new char[length2];
            iVar.a = 0;
            while (true) {
                int i5 = iVar.a;
                int i10 = iVar.d;
                if (i5 >= i10) {
                    objArr[0] = new String(cArr3);
                    return;
                }
                $11 = ($10 + 85) % 128;
                cArr3[i5] = (char) (cArr2[bArr[(i10 - 1) - i5] + i2] - iIntValue);
                Object[] objArr4 = new Object[2];
                objArr4[c2] = iVar;
                objArr4[0] = iVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                if (objE3 == null) {
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(View.MeasureSpec.getMode(0) + 236, 47 - (AudioTrack.getMaxVolume() > f2 ? 1 : (AudioTrack.getMaxVolume() == f2 ? 0 : -1)), (char) ((ViewConfiguration.getTapTimeout() >> 16) + 41137), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
            }
        } else if (h) {
            $10 = ($11 + 1) % 128;
            int length3 = charArray.length;
            iVar.d = length3;
            char[] cArr4 = new char[length3];
            iVar.a = 0;
            while (true) {
                int i11 = iVar.a;
                int i12 = iVar.d;
                if (i11 >= i12) {
                    objArr[0] = new String(cArr4);
                    return;
                }
                cArr4[i11] = (char) (cArr2[charArray[(i12 - 1) - i11] - i2] - iIntValue);
                Object[] objArr5 = new Object[2];
                objArr5[c2] = iVar;
                objArr5[0] = iVar;
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                if (objE4 == null) {
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 236, 46 - Color.green(0), (char) (41137 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING)), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
            }
        } else {
            int length4 = iArr.length;
            iVar.d = length4;
            char[] cArr5 = new char[length4];
            iVar.a = 0;
            while (true) {
                int i13 = iVar.a;
                int i14 = iVar.d;
                if (i13 >= i14) {
                    objArr[0] = new String(cArr5);
                    return;
                } else {
                    $11 = ($10 + 113) % 128;
                    cArr5[i13] = (char) (cArr2[iArr[(i14 - 1) - i13] - i2] - iIntValue);
                    iVar.a = i13 + 1;
                }
            }
        }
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
    private static void l(byte r6, short r7, byte r8, java.lang.Object[] r9) {
        /*
            int r8 = r8 * 4
            int r8 = 3 - r8
            int r7 = r7 * 3
            int r7 = 99 - r7
            int r6 = r6 * 4
            int r0 = 1 - r6
            byte[] r1 = com.assaabloy.mobilekeys.api.analytics.AuthorizationResponse.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            int r6 = 0 - r6
            if (r1 != 0) goto L1a
            r7 = r6
            r3 = r1
            r4 = r2
            r1 = r8
            goto L33
        L1a:
            r3 = r2
        L1b:
            int r8 = r8 + 1
            byte r4 = (byte) r7
            r0[r3] = r4
            if (r3 != r6) goto L2a
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            r9[r2] = r6
            return
        L2a:
            int r3 = r3 + 1
            r4 = r1[r8]
            r5 = r1
            r1 = r8
            r8 = r4
            r4 = r3
            r3 = r5
        L33:
            int r7 = r7 + r8
            r8 = r1
            r1 = r3
            r3 = r4
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.analytics.AuthorizationResponse.l(byte, short, byte, java.lang.Object[]):void");
    }

    @NotNull
    public final String getAuthToken() {
        int i2 = g;
        String str = this.authToken;
        f = (i2 + 45) % 128;
        return str;
    }

    public final long getBufferTime() {
        int i2 = g;
        long j = this.bufferTime;
        int i3 = i2 + 15;
        f = i3 % 128;
        if (i3 % 2 == 0) {
            return j;
        }
        throw null;
    }

    public final long getCapturedTime() {
        int i2 = g;
        long j = this.capturedTime;
        f = (i2 + 53) % 128;
        return j;
    }

    @Nullable
    public final String getDisplayName() {
        int i2 = g + 123;
        f = i2 % 128;
        if (i2 % 2 == 0) {
            return this.displayName;
        }
        throw null;
    }

    public final long getExpiresIn() {
        int i2 = f + 7;
        g = i2 % 128;
        if (i2 % 2 != 0) {
            return this.expiresIn;
        }
        throw null;
    }

    @NotNull
    public final String getTokenType() {
        int i2 = f;
        String str = this.tokenType;
        g = (i2 + 43) % 128;
        return str;
    }

    @Nullable
    public final String getUrl() {
        int i2 = (g + 83) % 128;
        f = i2;
        String str = this.url;
        int i3 = i2 + 75;
        g = i3 % 128;
        if (i3 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final void setBufferTime(long j) {
        int i2 = g;
        int i3 = i2 + 39;
        f = i3 % 128;
        int i4 = i3 % 2;
        this.bufferTime = j;
        if (i4 != 0) {
            throw null;
        }
        int i5 = i2 + 17;
        f = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final void setCapturedTime(long j) {
        int i2 = f + 79;
        g = i2 % 128;
        int i3 = i2 % 2;
        this.capturedTime = j;
        if (i3 == 0) {
            int i4 = 68 / 0;
        }
    }

    public final void setDisplayName(@Nullable String str) {
        int i2 = f + 61;
        g = i2 % 128;
        int i3 = i2 % 2;
        this.displayName = str;
        if (i3 == 0) {
            int i4 = 42 / 0;
        }
    }

    public final void setTokenType(@NotNull String str) {
        int i2 = f + 57;
        g = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
            this.tokenType = str;
            int i3 = 19 / 0;
        } else {
            Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
            this.tokenType = str;
        }
        g = (f + 113) % 128;
    }

    public final void setUrl(@Nullable String str) {
        int i2 = f;
        int i3 = i2 + 15;
        g = i3 % 128;
        int i4 = i3 % 2;
        this.url = str;
        if (i4 == 0) {
            int i5 = 86 / 0;
        }
        g = (i2 + 109) % 128;
    }

    public /* synthetic */ AuthorizationResponse(String str, long j, String str2, String str3, long j2, long j3, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j, str2, (i2 & 8) != 0 ? null : str3, j2, j3, (i2 & 64) != 0 ? null : str4);
    }
}
