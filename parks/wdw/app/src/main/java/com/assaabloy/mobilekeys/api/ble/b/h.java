package com.assaabloy.mobilekeys.api.ble.b;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.MobileKeys;
import com.assaabloy.mobilekeys.api.MobileKeysApi;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Random;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class h implements i {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10;
    private static int $11;
    private static char[] f;
    private static long g;
    private static int h;
    private static int i;
    private static char j;

    @NotNull
    private final String a;

    @NotNull
    private final Log4KeysLogger b;
    private long c;

    @NotNull
    private final String d;

    @NotNull
    private String e;

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x002d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$e(byte r6, short r7, byte r8) {
        /*
            int r8 = r8 * 4
            int r0 = 1 - r8
            byte[] r1 = com.assaabloy.mobilekeys.api.ble.b.h.$$c
            int r7 = r7 + 4
            int r6 = 122 - r6
            byte[] r0 = new byte[r0]
            r2 = 0
            int r8 = 0 - r8
            if (r1 != 0) goto L15
            r3 = r1
            r4 = r2
            r1 = r7
            goto L2d
        L15:
            r3 = r2
        L16:
            int r7 = r7 + 1
            byte r4 = (byte) r6
            r0[r3] = r4
            if (r3 != r8) goto L23
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L23:
            int r3 = r3 + 1
            r4 = r1[r7]
            r5 = r7
            r7 = r6
            r6 = r4
            r4 = r3
            r3 = r1
            r1 = r5
        L2d:
            int r6 = -r6
            int r6 = r6 + r7
            r7 = r1
            r1 = r3
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.h.$$e(byte, short, byte):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        i = 0;
        h = 1;
        f = new char[]{62899, 62912, 62975, 62961, 62973, 62944, 62913, 62970, 62964, 62954, 62909, 62945, 62939, 62947, 62971, 62949, 62882, 62960, 62930, 62928, 62932, 62950, 62935, 62908, 62942, 62924, 62968, 62967, 62972, 62898, 62933, 62951, 62962, 62965, 62966, 62974};
        j = (char) 49167;
        g = -1748496536780015828L;
    }

    public h() throws Throwable {
        try {
            Object[] objArr = {h.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            this.b = (Log4KeysLogger) ((Method) (objE == null ? com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 705, 42 - (Process.myPid() >> 22), (char) (4770 - (ViewConfiguration.getMinimumFlingVelocity() >> 16)), -1006623861, false, "b", new Class[]{Class.class}) : objE)).invoke(null, objArr);
            Object[] objArr2 = new Object[1];
            k((byte) (ExpandableListView.getPackedPositionType(0L) + 120), 10 - (ViewConfiguration.getFadingEdgeLength() >> 16), "\u0001##\b\u0001\u001f\u0001\r\u001e#", objArr2);
            this.a = ((String) objArr2[0]).intern();
            Object[] objArr3 = new Object[1];
            l("肊仍ᰨ\uea79맔蜃啱⒑\uf218쁄", 52817 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), objArr3);
            this.d = ((String) objArr3[0]).intern();
            this.e = ResidentOffersDataFactory.EMPTY_STRING;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    public static Object[] a(int i2, int i3) throws Throwable {
        Object[] objArr;
        Object[] objArr2;
        String str;
        boolean zEquals;
        boolean zEquals2;
        try {
            Object[] objArr3 = new Object[1];
            k((byte) (98 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))), 20 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), "\u000b\u0001\u001c\u0004\t\u001b㙞㙞#\n\u0016\u0019㙕㙕#\u0010 #㙟", objArr3);
            String strIntern = ((String) objArr3[0]).intern();
            Object[] objArr4 = new Object[1];
            l("肎櫥呪㿺⥤ᓦﹰ\ue9d4퍾뻮ꡟ鏃絇棕剈㷍❌\u12c6", 60029 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), objArr4);
            String[] strArr = {strIntern, ((String) objArr4[0]).intern()};
            int i4 = 0;
            while (true) {
                if (i4 >= 2) {
                    objArr = new Object[]{new int[]{i2}, new int[]{i2}, null, new int[]{i ^ (i << 5)}};
                    int i5 = (-1405241632) + (((~((-184922596) | i2)) | (-542790850)) * (-318));
                    int i10 = ~((-542790850) | i2);
                    int i11 = ~i2;
                    int i12 = i3 + i5 + ((i10 | (~(i11 | 727709155))) * 318) + (((~((-542786561) | i11)) | (~(727709155 | i2))) * 318);
                    int i13 = (i12 << 13) ^ i12;
                    int i14 = i13 ^ (i13 >>> 17);
                    break;
                }
                String str2 = strArr[i4];
                Object[] objArr5 = new Object[1];
                l("肘豬饫ꙺ덺쁷쵿\uda0a\ue74e\uf459ę\u0e74᭘⠤㔶䈫", (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 3322, objArr5);
                Class<?> cls = Class.forName(((String) objArr5[0]).intern());
                if (((Boolean) cls.getMethod(str2, null).invoke(cls, null)).booleanValue()) {
                    h = (i + 91) % 128;
                    objArr = new Object[]{new int[]{i2}, new int[]{i2 ^ 1}, null, new int[]{i ^ (i << 5)}};
                    int i15 = ~((~i2) | 687342064);
                    int i16 = i3 + (((680526144 | i15) * (-374)) - 707733244) + ((i15 | 6815920) * 374) + 16;
                    int i17 = (i16 << 13) ^ i16;
                    int i18 = i17 ^ (i17 >>> 17);
                    break;
                }
                i4++;
            }
        } catch (Exception unused) {
            objArr = new Object[]{new int[]{i2}, new int[]{i2 ^ 2}, null, new int[1]};
            int startUptimeMillis = (int) Process.getStartUptimeMillis();
            int i19 = ~(908049189 | startUptimeMillis);
            int i20 = i3 + (-72155673) + (((-1052753830) | i19) * (-814)) + ((i19 | (~((~startUptimeMillis) | 180335744)) | 35631104) * 407) + (((~(startUptimeMillis | (-180335745))) | (~((-908049190) | startUptimeMillis)) | 35631104) * 407) + 16;
            int i21 = (i20 << 13) ^ i20;
            int i22 = i21 ^ (i21 >>> 17);
            ((int[]) objArr[3])[0] = i22 ^ (i22 << 5);
        }
        if (i2 != ((int[]) objArr[1])[0]) {
            return objArr;
        }
        try {
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1828678542);
            if (objE == null) {
                int iResolveSizeAndState = 1915 - View.resolveSizeAndState(0, 0, 0);
                int i23 = 20 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1));
                char cKeyCodeFromString = (char) (KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 51163);
                byte b = (byte) 0;
                byte b2 = b;
                Object[] objArr6 = new Object[1];
                m(b, b2, b2, objArr6);
                objE = com.assaabloy.mobilekeys.api.internal.e.a(iResolveSizeAndState, i23, cKeyCodeFromString, -895790441, false, (String) objArr6[0], new Class[0]);
            }
            long jLongValue = ((Long) ((Method) objE).invoke(null, null)).longValue();
            long j2 = 201409729;
            long j3 = -1;
            long j4 = j2 ^ j3;
            long j5 = jLongValue ^ j3;
            long j10 = j4 | (((long) i2) ^ j3);
            long j11 = (((long) 483) * j2) + (((long) 242) * jLongValue) + (((long) (-241)) * (((j4 | j5) ^ j3) | (j10 ^ j3))) + (((long) (-482)) * (j2 | jLongValue)) + (((long) 241) * ((j3 ^ (j10 | jLongValue)) | ((j5 | j2) ^ j3))) + ((long) 147789094);
            int i24 = ((int) (j11 >> 32)) & ((-1007231499) + (((~(147470075 | i2)) | (-1289756336)) * (-465)) + ((147470075 | (~((-1289756336) | i2))) * 930) + (((-1142949893) | i2) * 465));
            int i25 = (((~((-217203182) | i2)) | (-1852757627)) * 262) + 145146793;
            int i26 = ~i2;
            if ((i24 | (((int) j11) & (i25 + (((~((-217203182) | i26)) | (-1852757627)) * 262)))) == 1) {
                i = (h + 77) % 128;
                objArr2 = new Object[]{new int[]{i2}, new int[]{i2 ^ 10}, null, new int[1]};
                int iMyPid = Process.myPid();
                int i27 = ~iMyPid;
                int i28 = i3 + (-1921573844) + (((~(160898087 | i27)) | (~((-888611533) | iMyPid))) * 210) + (((~(iMyPid | 1039613679)) | (~(i27 | (-9895941)))) * 210) + 16;
                int i29 = (i28 << 13) ^ i28;
                int i30 = i29 ^ (i29 >>> 17);
                ((int[]) objArr2[3])[0] = i30 ^ (i30 << 5);
            } else {
                objArr2 = new Object[]{new int[]{i2}, new int[]{i2}, null, new int[]{i ^ (i << 5)}};
                int i31 = i3 + (((~(279819538 | i2)) | (-748687014)) * 262) + 2062753166 + (((~(279819538 | i26)) | (-748687014)) * 262);
                int i32 = (i31 << 13) ^ i31;
                int i33 = i32 ^ (i32 >>> 17);
                i = (h + 57) % 128;
            }
            if (i2 != ((int[]) objArr2[1])[0]) {
                return objArr2;
            }
            try {
                Object[] objArr7 = new Object[1];
                k((byte) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 60), 39 - ((byte) KeyEvent.getModifierMetaStateMask()), "\u001d\u000b\u000b\u0003\u0014\u001d#\n\n\u0004\u0005\u0014\u001c!\t\u001b\u000b\u0014#\u0007#\u000e\n\u0001\u000b\u0014\u000f\u0017㘣㘣\u0004\n\u0001\u001f#\u0007#\u000e#\n", objArr7);
                File file = new File(((String) objArr7[0]).intern());
                if (file.canRead()) {
                    FileReader fileReader = new FileReader(file);
                    BufferedReader bufferedReader = new BufferedReader(fileReader);
                    try {
                        String line = bufferedReader.readLine();
                        Object[] objArr8 = new Object[1];
                        k((byte) (126 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))), (Process.myTid() >> 22) + 3, "\n\"㙧", objArr8);
                        if (line.equals(((String) objArr8[0]).intern())) {
                            fileReader.close();
                            bufferedReader.close();
                            i = (h + 29) % 128;
                            str = null;
                        } else {
                            fileReader.close();
                            bufferedReader.close();
                            i = (h + 65) % 128;
                            str = line;
                        }
                    } catch (Throwable th2) {
                        fileReader.close();
                        bufferedReader.close();
                        throw th2;
                    }
                } else {
                    str = null;
                }
            } catch (Exception unused2) {
            }
            try {
                Object[] objArr9 = new Object[1];
                k((byte) (KeyEvent.getDeadChar(0, 0) + 106), Color.rgb(0, 0, 0) + 16777247, "\u0013\u0011\n\u001d\u0017\u001d\u0003\u000b\u000b\u001d\u001c \n\u0005 \u0004\u0015##\u0007#\u000e\u001f\u001c\u0004\n!\u0002\u0004 㙨", objArr9);
                File file2 = new File(((String) objArr9[0]).intern());
                if (file2.canRead()) {
                    FileReader fileReader2 = new FileReader(file2);
                    BufferedReader bufferedReader2 = new BufferedReader(fileReader2);
                    try {
                        String line2 = bufferedReader2.readLine();
                        Object[] objArr10 = new Object[1];
                        k((byte) (105 - (ViewConfiguration.getScrollDefaultDelay() >> 16)), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1, "㘔", objArr10);
                        zEquals = line2.equals(((String) objArr10[0]).intern());
                        fileReader2.close();
                        bufferedReader2.close();
                    } catch (Throwable th3) {
                        fileReader2.close();
                        bufferedReader2.close();
                        throw th3;
                    }
                } else {
                    zEquals = false;
                }
            } catch (Exception unused3) {
            }
            if (zEquals) {
                try {
                    Object[] objArr11 = new Object[1];
                    l("胖䝋༂\ud7c9鿒晗⸚\uf6cc뺟蕕䴟ᖝ\udd91ꑑ氕㓃ﲎ쌇謟变ᮌ\ue24fꨆ狀㪆ď줗釐妄⁇\ue80e냈碾㽇ܴ쿴", 51137 - View.MeasureSpec.makeMeasureSpec(0, 0), objArr11);
                    File file3 = new File(((String) objArr11[0]).intern());
                    if (file3.canRead()) {
                        FileReader fileReader3 = new FileReader(file3);
                        BufferedReader bufferedReader3 = new BufferedReader(fileReader3);
                        try {
                            String line3 = bufferedReader3.readLine();
                            Object[] objArr12 = new Object[1];
                            k((byte) (106 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))), (ViewConfiguration.getLongPressTimeout() >> 16) + 1, "㘔", objArr12);
                            zEquals2 = line3.equals(((String) objArr12[0]).intern());
                            fileReader3.close();
                            bufferedReader3.close();
                        } catch (Throwable th4) {
                            fileReader3.close();
                            bufferedReader3.close();
                            throw th4;
                        }
                    } else {
                        i = (h + 55) % 128;
                        zEquals2 = false;
                    }
                } catch (Exception unused4) {
                }
                if (zEquals2) {
                    i = (h + 13) % 128;
                    if (str != null) {
                        Object[] objArr13 = {new int[]{i2}, new int[]{i2 ^ 20}, str, new int[1]};
                        int iNextInt = new Random().nextInt(1613635408);
                        int i34 = (~(200343500 | iNextInt)) | 872480817;
                        int i35 = ~((~iNextInt) | (-144767373));
                        int i36 = i3 + (-1523162982) + ((i34 | i35) * (-470)) + (((~(iNextInt | 1072824317)) | i35) * 470) + 16;
                        int i37 = i36 ^ (i36 << 13);
                        int i38 = i37 ^ (i37 >>> 17);
                        ((int[]) objArr13[r5])[0] = i38 ^ (i38 << 5);
                        return objArr13;
                    }
                }
            }
            Object[] objArr14 = {new int[]{i2}, new int[]{i2}, null, new int[1]};
            int iNextInt2 = new Random().nextInt(544947100);
            int i39 = ~iNextInt2;
            int i40 = i3 + 1833541189 + (((~((-581344388) | i39)) | 146369057) * (-602)) + (((~(iNextInt2 | (-581344388))) | 10487809 | (~(717225635 | i39))) * (-301)) + ((~(i39 | 146369057)) * 301);
            int i41 = i40 ^ (i40 << 13);
            int i42 = i41 ^ (i41 >>> 17);
            ((int[]) objArr14[r5])[0] = i42 ^ (i42 << 5);
            return objArr14;
        } catch (Throwable th5) {
            Throwable cause = th5.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th5;
        }
    }

    private final void b(long j2, String str, String str2) throws Throwable {
        com.assaabloy.mobilekeys.api.internal.j jVar;
        com.assaabloy.mobilekeys.api.internal.statistics.h hVarC;
        a aVar = new a(str2, str, System.currentTimeMillis() - j2);
        Log4KeysLogger log4KeysLogger = this.b;
        StringBuilder sb = new StringBuilder();
        Object[] objArr = new Object[1];
        k((byte) (120 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))), 47 - (ViewConfiguration.getScrollBarSize() >> 8), " \u0012\u0004\u001f\t\u0011\u000b\r\u001f\u0016\b#\u0002\u0011\n\u001e\u0010\u0019\u0007##\n\u0001\u0000\u0004\n\u0018\u0003!\u0010\u0004\n\u001e\u0001\"\u0019\u0006\u0018\u0002\"\u0003\b\u0001\r\u0017\u000b㘳", objArr);
        sb.append(((String) objArr[0]).intern());
        sb.append(aVar);
        log4KeysLogger.info(sb.toString());
        MobileKeysApi mobileKeysApi = MobileKeysApi.getInstance();
        if (mobileKeysApi.isInitialized()) {
            MobileKeys mobileKeys = mobileKeysApi.getMobileKeys();
            if (mobileKeys instanceof com.assaabloy.mobilekeys.api.internal.j) {
                int i2 = h;
                int i3 = i2 + 103;
                i = i3 % 128;
                if (i3 % 2 != 0) {
                    throw null;
                }
                jVar = (com.assaabloy.mobilekeys.api.internal.j) mobileKeys;
                i = (i2 + 69) % 128;
            } else {
                jVar = null;
            }
            if (jVar != null && (hVarC = jVar.c()) != null) {
                int i4 = i + 47;
                h = i4 % 128;
                if (i4 % 2 != 0) {
                    hVarC.c(aVar);
                    return;
                } else {
                    hVarC.c(aVar);
                    throw null;
                }
            }
        }
        h = (i + 121) % 128;
    }

    static void init$0() {
        $$a = new byte[]{78, -25, 50, -74};
        $$b = 80;
    }

    static void init$1() {
        $$c = new byte[]{15, 18, 78, -115};
        $$d = 95;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0019  */
    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    private static void k(byte b, int i2, String str, Object[] objArr) throws Throwable {
        Object charArray;
        int i3;
        char c;
        int i4 = $11 + 21;
        $10 = i4 % 128;
        char c2 = 2;
        int i5 = 0;
        if (i4 % 2 != 0) {
            int i10 = 30 / 0;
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
        char[] cArr = (char[]) charArray;
        com.e.b.f fVar = new com.e.b.f();
        char[] cArr2 = f;
        Class cls = Integer.TYPE;
        int i11 = 52;
        int i12 = -725354824;
        int i13 = -1;
        if (cArr2 != null) {
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            int i14 = 0;
            while (i14 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr2[i14])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(i12);
                    if (objE == null) {
                        int pressedStateDuration = 2118 - (ViewConfiguration.getPressedStateDuration() >> 16);
                        int modifierMetaStateMask = ((byte) KeyEvent.getModifierMetaStateMask()) + SeosApduFactory.INS_CORE_ADMINISTRATION;
                        char mode = (char) (View.MeasureSpec.getMode(i5) + 15338);
                        byte b2 = (byte) i11;
                        byte b3 = (byte) i13;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(pressedStateDuration, modifierMetaStateMask, mode, 1923600289, false, $$e(b2, b3, (byte) (b3 + 1)), new Class[]{cls});
                    }
                    cArr3[i14] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i14++;
                    i12 = i12;
                    c2 = c2;
                    i5 = 0;
                    i11 = 52;
                    i13 = -1;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            cArr2 = cArr3;
        }
        char c3 = c2;
        int i15 = i12;
        Object[] objArr3 = {Integer.valueOf(j)};
        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i15);
        if (objE2 == null) {
            byte b4 = (byte) (-1);
            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(2117 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING), KeyEvent.getDeadChar(0, 0) + 20, (char) (KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 15338), 1923600289, false, $$e((byte) 52, b4, (byte) (b4 + 1)), new Class[]{cls});
        }
        char cCharValue = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
        char[] cArr4 = new char[i2];
        if (i2 % 2 != 0) {
            i3 = i2 - 1;
            cArr4[i3] = (char) (cArr[i3] - b);
        } else {
            i3 = i2;
        }
        char c4 = 1;
        if (i3 > 1) {
            fVar.a = 0;
            while (true) {
                int i16 = fVar.a;
                if (i16 >= i3) {
                    break;
                }
                char c5 = cArr[i16];
                fVar.c = c5;
                char c10 = cArr[i16 + 1];
                fVar.d = c10;
                if (c5 == c10) {
                    cArr4[i16] = (char) (c5 - b);
                    cArr4[i16 + 1] = (char) (c10 - b);
                    c = c4;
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
                    c = c4;
                    objArr4[0] = fVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1841057700);
                    if (objE3 == null) {
                        int keyRepeatDelay = (ViewConfiguration.getKeyRepeatDelay() >> 16) + 2386;
                        int mode2 = 17 - View.MeasureSpec.getMode(0);
                        char cResolveSize = (char) (4679 - View.resolveSize(0, 0));
                        Class cls2 = Integer.TYPE;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(keyRepeatDelay, mode2, cResolveSize, -875006275, false, "H", new Class[]{Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                    int i17 = fVar.j;
                    if (iIntValue == i17) {
                        Object[] objArr5 = new Object[11];
                        objArr5[10] = fVar;
                        objArr5[9] = Integer.valueOf(cCharValue);
                        objArr5[8] = fVar;
                        objArr5[7] = Integer.valueOf(cCharValue);
                        objArr5[6] = Integer.valueOf(cCharValue);
                        objArr5[5] = fVar;
                        objArr5[4] = fVar;
                        objArr5[3] = Integer.valueOf(cCharValue);
                        objArr5[c3] = Integer.valueOf(cCharValue);
                        objArr5[c] = fVar;
                        objArr5[0] = fVar;
                        Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(484423241);
                        if (objE4 == null) {
                            int i18 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 1199;
                            int i19 = (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 17;
                            char longPressTimeout = (char) (ViewConfiguration.getLongPressTimeout() >> 16);
                            byte b5 = (byte) (-1);
                            String str$$e = $$e((byte) 53, b5, (byte) (b5 + 1));
                            Class cls3 = Integer.TYPE;
                            objE4 = com.assaabloy.mobilekeys.api.internal.e.a(i18, i19, longPressTimeout, -1162113200, false, str$$e, new Class[]{Object.class, Object.class, cls3, cls3, Object.class, Object.class, cls3, cls3, Object.class, cls3, Object.class});
                        }
                        int iIntValue2 = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                        int i20 = (fVar.e * cCharValue) + fVar.j;
                        int i21 = fVar.a;
                        cArr4[i21] = cArr2[iIntValue2];
                        cArr4[i21 + 1] = cArr2[i20];
                    } else {
                        int i22 = fVar.b;
                        int i23 = fVar.e;
                        if (i22 == i23) {
                            int i24 = ((fVar.h + cCharValue) - 1) % cCharValue;
                            fVar.h = i24;
                            int i25 = ((i17 + cCharValue) - 1) % cCharValue;
                            fVar.j = i25;
                            int i26 = (i23 * cCharValue) + i25;
                            int i27 = fVar.a;
                            cArr4[i27] = cArr2[(i22 * cCharValue) + i24];
                            cArr4[i27 + 1] = cArr2[i26];
                        } else {
                            int i28 = (i22 * cCharValue) + i17;
                            int i29 = (i23 * cCharValue) + fVar.h;
                            int i30 = fVar.a;
                            cArr4[i30] = cArr2[i28];
                            cArr4[i30 + 1] = cArr2[i29];
                        }
                    }
                }
                fVar.a += 2;
                c4 = c;
            }
        }
        int i31 = 0;
        while (i31 < i2) {
            int i32 = $11 + 121;
            $10 = i32 % 128;
            if (i32 % 2 != 0) {
                cArr4[i31] = (char) (cArr4[i31] ^ 16388);
                i31 += 87;
            } else {
                cArr4[i31] = (char) (cArr4[i31] ^ 13722);
                i31++;
            }
        }
        objArr[0] = new String(cArr4);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0163  */
    /* JADX WARN: Code duplicated, block: B:34:0x0164  */
    private static void l(String str, int i2, Object[] objArr) throws Throwable {
        char[] charArray;
        Throwable cause;
        if (str != null) {
            $10 = ($11 + 125) % 128;
            charArray = str.toCharArray();
            $10 = ($11 + 123) % 128;
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        com.e.b.j jVar = new com.e.b.j();
        jVar.c = i2;
        int length = cArr.length;
        long[] jArr = new long[length];
        int i3 = 0;
        jVar.d = 0;
        while (true) {
            int i4 = jVar.d;
            if (i4 >= cArr.length) {
                break;
            }
            $11 = ($10 + 117) % 128;
            char c = cArr[i4];
            try {
                Object[] objArr2 = new Object[3];
                objArr2[2] = jVar;
                objArr2[1] = jVar;
                objArr2[i3] = Integer.valueOf(c);
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1881854752);
                if (objE == null) {
                    byte b = (byte) i3;
                    byte b2 = (byte) (b - 1);
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(1236 - (ViewConfiguration.getPressedStateDuration() >> 16), 18 - ((byte) KeyEvent.getModifierMetaStateMask()), (char) ExpandableListView.getPackedPositionGroup(0L), 699471353, false, $$e(b, b2, (byte) (b2 + 1)), new Class[]{Integer.TYPE, Object.class, Object.class});
                }
                jArr[i4] = ((Long) ((Method) objE).invoke(null, objArr2)).longValue() ^ (g ^ (-7096014240360990763L));
                Object[] objArr3 = new Object[2];
                objArr3[1] = jVar;
                objArr3[i3] = jVar;
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1500649909);
                if (objE2 == null) {
                    byte b3 = (byte) (-1);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 976, 19 - (ViewConfiguration.getLongPressTimeout() >> 16), (char) ((ViewConfiguration.getScrollDefaultDelay() >> 16) + 8784), 15327058, false, $$e((byte) 57, b3, (byte) (b3 + 1)), new Class[]{Object.class, Object.class});
                }
                ((Method) objE2).invoke(null, objArr3);
                i3 = i3;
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
        char[] cArr2 = new char[length];
        jVar.d = i3;
        while (true) {
            int i5 = jVar.d;
            if (i5 >= cArr.length) {
                objArr[0] = new String(cArr2);
                return;
            }
            cArr2[i5] = (char) jArr[i5];
            Object[] objArr4 = {jVar, jVar};
            Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1500649909);
            if (objE3 == null) {
                byte b4 = (byte) (-1);
                objE3 = com.assaabloy.mobilekeys.api.internal.e.a((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 976, (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 18, (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 8785), 15327058, false, $$e((byte) 57, b4, (byte) (b4 + 1)), new Class[]{Object.class, Object.class});
            }
            ((Method) objE3).invoke(null, objArr4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void m(byte r5, byte r6, byte r7, java.lang.Object[] r8) {
        /*
            int r7 = r7 * 2
            int r7 = 99 - r7
            byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.h.$$a
            int r5 = r5 * 3
            int r1 = 1 - r5
            int r6 = r6 * 2
            int r6 = 4 - r6
            byte[] r1 = new byte[r1]
            r2 = 0
            int r5 = 0 - r5
            if (r0 != 0) goto L18
            r4 = r5
            r3 = r2
            goto L2a
        L18:
            r3 = r2
        L19:
            byte r4 = (byte) r7
            r1[r3] = r4
            if (r3 != r5) goto L26
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            r8[r2] = r5
            return
        L26:
            r4 = r0[r6]
            int r3 = r3 + 1
        L2a:
            int r7 = r7 + r4
            int r6 = r6 + 1
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.h.m(byte, byte, byte, java.lang.Object[]):void");
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.i
    public final void d(@NotNull String str, @NotNull Intent intent) throws Throwable {
        Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(intent, ResidentOffersDataFactory.EMPTY_STRING);
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.c = jCurrentTimeMillis;
        intent.putExtra(this.a, jCurrentTimeMillis);
        Object[] objArr = new Object[1];
        k((byte) (48 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)), 26 - (ViewConfiguration.getFadingEdgeLength() >> 16), "㘓㘓㘓㘓\u0006\u001c\u001c\u0006㘮㘮\u0006\u0010\u0010\u0006㘧㘧\u000b\u0004\u0004\u000b㗹㗹㗹㗹㗹㗹", objArr);
        String str2 = new SimpleDateFormat(((String) objArr[0]).intern()).format(new Date());
        Intrinsics.checkNotNullExpressionValue(str2, ResidentOffersDataFactory.EMPTY_STRING);
        this.e = str2;
        intent.putExtra(this.d, str2);
        b(this.c, str, this.e);
        h = (i + 95) % 128;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002b A[PHI: r2
  0x002b: PHI (r2v5 java.lang.String) = (r2v4 java.lang.String), (r2v7 java.lang.String) binds: [B:10:0x0029, B:7:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.assaabloy.mobilekeys.api.ble.b.i
    public final void e(@NotNull String str, @Nullable Intent intent) throws Throwable {
        String stringExtra;
        Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
        Unit unit = null;
        if (intent != null) {
            int i2 = h + 15;
            i = i2 % 128;
            if (i2 % 2 != 0) {
                stringExtra = intent.getStringExtra(this.d);
                int i3 = 21 / 0;
                if (stringExtra != null) {
                    long longExtra = intent.getLongExtra(this.a, 0L);
                    Intrinsics.checkNotNullExpressionValue(stringExtra, ResidentOffersDataFactory.EMPTY_STRING);
                    b(longExtra, str, stringExtra);
                    unit = Unit.INSTANCE;
                }
            } else {
                stringExtra = intent.getStringExtra(this.d);
                if (stringExtra != null) {
                    long longExtra2 = intent.getLongExtra(this.a, 0L);
                    Intrinsics.checkNotNullExpressionValue(stringExtra, ResidentOffersDataFactory.EMPTY_STRING);
                    b(longExtra2, str, stringExtra);
                    unit = Unit.INSTANCE;
                }
            }
            if (unit == null) {
                b(intent.getLongExtra(this.a, 0L), str, this.e);
            }
            unit = Unit.INSTANCE;
        } else {
            h = (i + 95) % 128;
        }
        if (unit == null) {
            b(this.c, str, this.e);
            i = (h + 87) % 128;
        }
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.i
    public final void e(@NotNull String str) throws Throwable {
        h = (i + 91) % 128;
        Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
        b(this.c, str, this.e);
        int i2 = i + 113;
        h = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }
}
