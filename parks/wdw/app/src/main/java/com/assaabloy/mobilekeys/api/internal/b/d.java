package com.assaabloy.mobilekeys.api.internal.b;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.nfc.NfcAdapter;
import android.nfc.NfcManager;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import com.assaabloy.mobilekeys.api.MobileKeysApi;
import com.assaabloy.mobilekeys.api.Region;
import com.assaabloy.mobilekeys.api.ble.BleSupportHelper;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.mobilekeys.api.hce.HceService;
import com.assaabloy.mobilekeys.api.util.AndroidComponentUtil;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.m;
import com.e.b.n;
import com.e.b.s;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Random;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
@SuppressLint({"ApplySharedPref"})
public class d implements a {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final byte[] $$d = null;
    private static final int $$e = 0;
    private static final int $$f = 0;
    private static int $10;
    private static int $11;
    private static int[] b;
    private static final Log4KeysLogger c;
    private static char[] f;
    private static int g;
    private static int h;
    private static int i;
    private static int j;
    private static int k;
    private final Context a;
    private SharedPreferences d;
    private long e;

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$g(byte r5, byte r6, short r7) {
        /*
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.b.d.$$c
            int r6 = r6 * 2
            int r1 = 1 - r6
            int r5 = r5 + 66
            int r7 = r7 * 2
            int r7 = 3 - r7
            byte[] r1 = new byte[r1]
            r2 = 0
            int r6 = 0 - r6
            if (r0 != 0) goto L16
            r4 = r6
            r3 = r2
            goto L28
        L16:
            r3 = r2
        L17:
            int r7 = r7 + 1
            byte r4 = (byte) r5
            r1[r3] = r4
            if (r3 != r6) goto L24
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L24:
            int r3 = r3 + 1
            r4 = r0[r7]
        L28:
            int r5 = r5 + r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.b.d.$$g(byte, byte, short):java.lang.String");
    }

    static {
        init$2();
        $10 = 0;
        $11 = 1;
        init$1();
        init$0();
        h = 0;
        k = 1;
        g = 0;
        i = 1;
        D();
        B();
        PointF.length(0.0f, 0.0f);
        View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewConfiguration.getGlobalActionKeyTimeout();
        ViewConfiguration.getLongPressTimeout();
        View.resolveSizeAndState(0, 0, 0);
        Color.rgb(0, 0, 0);
        TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0);
        KeyEvent.getModifierMetaStateMask();
        Drawable.resolveOpacity(0, 0);
        TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
        ViewConfiguration.getZoomControlsTimeout();
        Intrinsics.checkNotNullParameter(d.class, ResidentOffersDataFactory.EMPTY_STRING);
        try {
            Object[] objArr = {d.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            if (objE == null) {
                objE = com.assaabloy.mobilekeys.api.internal.e.a(704 - (KeyEvent.getMaxKeyCode() >> 16), ImageFormat.getBitsPerPixel(0) + 43, (char) (4770 - KeyEvent.normalizeMetaState(0)), -1006623861, false, "b", new Class[]{Class.class});
            }
            c = (Log4KeysLogger) ((Method) objE).invoke(null, objArr);
            int i2 = h + 101;
            k = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:31:0x0342  */
    public d(Context context) throws Throwable {
        int i2;
        int i3;
        Object[] objArr;
        int i4;
        int i5;
        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
        if (objE == null) {
            int i10 = (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 1216;
            int i11 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 19;
            char tapTimeout = (char) (ViewConfiguration.getTapTimeout() >> 16);
            byte b2 = (byte) 0;
            byte b3 = b2;
            Object[] objArr2 = new Object[1];
            G(b2, b3, (byte) (b3 | 8), objArr2);
            objE = com.assaabloy.mobilekeys.api.internal.e.a(i10, i11, tapTimeout, 1663354293, false, (String) objArr2[0], null);
        }
        long j2 = ((Field) objE).getLong(null);
        char c2 = 3;
        try {
            try {
                if (j2 != -1) {
                    long j3 = j2 + 1990;
                    i3 = 80492107;
                    i2 = -981902672;
                    Object[] objArr3 = new Object[1];
                    H(new int[]{1472095281, -92182931, -244737053, -979808001, 1851751003, 212432257, 18778866, 1219741453, 664769425, 1965052730, 1864275476, 1640002668}, (ViewConfiguration.getWindowTouchSlop() >> 8) + 22, objArr3);
                    Class<?> cls = Class.forName(((String) objArr3[0]).intern());
                    Object[] objArr4 = new Object[1];
                    I(false, "\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0000", new int[]{0, 15, 0, 0}, objArr4);
                    if (j3 >= ((Long) cls.getDeclaredMethod(((String) objArr4[0]).intern(), null).invoke(null, null)).longValue()) {
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
                        if (objE2 == null) {
                            int iKeyCodeFromString = KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 1217;
                            int scrollBarFadeDuration = (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 19;
                            char mirror = (char) (AndroidCharacter.getMirror('0') - '0');
                            byte b4 = (byte) 0;
                            Object[] objArr5 = new Object[1];
                            G(b4, b4, (byte) $$a.length, objArr5);
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iKeyCodeFromString, scrollBarFadeDuration, mirror, 1662870441, false, (String) objArr5[0], null);
                        }
                        Object[] objArr6 = (Object[]) ((Field) objE2).get(null);
                        objArr = new Object[]{str, str, str, str, new int[]{i}, str, str, str, new int[]{i}, new int[1]};
                        int i12 = ((int[]) objArr6[4])[0];
                        int i13 = ((int[]) objArr6[8])[0];
                        String str = (String) objArr6[5];
                        String str2 = (String) objArr6[3];
                        String str3 = (String) objArr6[7];
                        String str4 = (String) objArr6[1];
                        String str5 = (String) objArr6[0];
                        String str6 = (String) objArr6[6];
                        String str7 = (String) objArr6[2];
                        int iActiveCount = Thread.activeCount();
                        int i14 = (-1125249182) + (((~((-434123804) | iActiveCount)) | 16782339 | (~((-554245224) | iActiveCount))) * (-880));
                        int i15 = (~((-434123804) | (~iActiveCount))) | 554245223;
                        int i16 = ~(iActiveCount | 434123803);
                        int i17 = i14 + ((i15 | i16) * (-880)) + (i16 * 880) + 80492107;
                        int i18 = (i17 << 13) ^ i17;
                        int i19 = i18 ^ (i18 >>> 17);
                        ((int[]) objArr[9])[0] = i19 ^ (i19 << 5);
                        c2 = 3;
                    }
                    i4 = ((int[]) objArr[8])[0];
                    i5 = ((int[]) objArr[4])[0];
                    if (i5 == i4) {
                        Object[] objArr7 = new Object[10];
                        objArr7[4] = new int[]{i};
                        objArr7[8] = new int[]{i};
                        objArr7[9] = new int[1];
                        int i20 = ((int[]) objArr[9])[0];
                        int i21 = ((int[]) objArr[4])[0];
                        int i22 = ((int[]) objArr[8])[0];
                        String str8 = (String) objArr[5];
                        String str9 = (String) objArr[c2];
                        String str10 = (String) objArr[7];
                        String str11 = (String) objArr[1];
                        String str12 = (String) objArr[0];
                        String str13 = (String) objArr[6];
                        String str14 = (String) objArr[2];
                        objArr7[5] = str8;
                        objArr7[c2] = str9;
                        objArr7[7] = str10;
                        objArr7[1] = str11;
                        objArr7[0] = str12;
                        objArr7[6] = str13;
                        objArr7[2] = str14;
                        int i23 = ~new Random().nextInt(1445772555);
                        int i24 = i20 + (-1520008182) + ((~(921120638 | i23)) * 52) + (((~(105325900 | i23)) | (~((-883043127) | i23)) | 815794738) * (-52)) + (((~(i23 | (-105325901))) | 38077512) * 52);
                        int i25 = (i24 << 13) ^ i24;
                        int i26 = i25 ^ (i25 >>> 17);
                        ((int[]) objArr7[9])[0] = i26 ^ (i26 << 5);
                    } else {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add((String) objArr[5]);
                        arrayList.add((String) objArr[c2]);
                        arrayList.add((String) objArr[7]);
                        arrayList.add((String) objArr[1]);
                        arrayList.add((String) objArr[0]);
                        arrayList.add((String) objArr[6]);
                        arrayList.add((String) objArr[2]);
                        int[] iArr = new int[i5];
                        int i27 = i5 - 1;
                        iArr[i27] = 1;
                        Toast.makeText((Context) null, iArr[((i5 * i27) % 2) - 1], 1).show();
                        Object[] objArr8 = new Object[10];
                        objArr8[4] = new int[]{i};
                        objArr8[8] = new int[]{i};
                        objArr8[9] = new int[1];
                        int i28 = ((int[]) objArr[9])[0];
                        int i29 = ((int[]) objArr[4])[0];
                        int i30 = ((int[]) objArr[8])[0];
                        String str15 = (String) objArr[5];
                        String str16 = (String) objArr[c2];
                        String str17 = (String) objArr[7];
                        String str18 = (String) objArr[1];
                        String str19 = (String) objArr[0];
                        String str20 = (String) objArr[6];
                        String str21 = (String) objArr[2];
                        objArr8[5] = str15;
                        objArr8[c2] = str16;
                        objArr8[7] = str17;
                        objArr8[1] = str18;
                        objArr8[0] = str19;
                        objArr8[6] = str20;
                        objArr8[2] = str21;
                        int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
                        int i31 = ~iFreeMemory;
                        int i32 = i28 + (((((~((-798461330) | i31)) | (~((-189907698) | iFreeMemory))) | (~(i31 | 189907697))) * 959) - 1000819438) + (((~(iFreeMemory | 189907697)) | (~(i31 | (-189907698))) | (~((-798461330) | iFreeMemory))) * 959);
                        int i33 = (i32 << 13) ^ i32;
                        int i34 = i33 ^ (i33 >>> 17);
                        ((int[]) objArr8[9])[0] = i34 ^ (i34 << 5);
                    }
                    this.e = SystemClock.elapsedRealtime();
                    this.a = context;
                    F();
                    l();
                    m();
                    return;
                }
                i2 = -981902672;
                i3 = 80492107;
                Object[] objArr9 = new Object[1];
                H(new int[]{1472095281, -92182931, -244737053, -979808001, 1851751003, 212432257, 18778866, 1219741453, 664769425, 1965052730, 1864275476, 1640002668}, 23 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), objArr9);
                Class<?> cls2 = Class.forName(((String) objArr9[0]).intern());
                Object[] objArr10 = new Object[1];
                I(false, "\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0000", new int[]{0, 15, 0, 0}, objArr10);
                Long lValueOf = Long.valueOf(((Long) cls2.getDeclaredMethod(((String) objArr10[0]).intern(), null).invoke(null, null)).longValue());
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
                if (objE3 == null) {
                    int gidForName = Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 1218;
                    int fadingEdgeLength = 19 - (ViewConfiguration.getFadingEdgeLength() >> 16);
                    char doubleTapTimeout = (char) (ViewConfiguration.getDoubleTapTimeout() >> 16);
                    byte b5 = (byte) 0;
                    byte b10 = b5;
                    Object[] objArr11 = new Object[1];
                    G(b5, b10, (byte) (b10 | 8), objArr11);
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(gidForName, fadingEdgeLength, doubleTapTimeout, 1663354293, false, (String) objArr11[0], null);
                }
                ((Field) objE3).set(null, lValueOf);
                i4 = ((int[]) objArr[8])[0];
                i5 = ((int[]) objArr[4])[0];
                if (i5 == i4) {
                    Object[] objArr12 = new Object[10];
                    objArr12[4] = new int[]{i21};
                    objArr12[8] = new int[]{i22};
                    objArr12[9] = new int[1];
                    int i210 = ((int[]) objArr[9])[0];
                    int i211 = ((int[]) objArr[4])[0];
                    int i212 = ((int[]) objArr[8])[0];
                    String str22 = (String) objArr[5];
                    String str23 = (String) objArr[c2];
                    String str110 = (String) objArr[7];
                    String str111 = (String) objArr[1];
                    String str112 = (String) objArr[0];
                    String str113 = (String) objArr[6];
                    String str114 = (String) objArr[2];
                    objArr12[5] = str22;
                    objArr12[c2] = str23;
                    objArr12[7] = str110;
                    objArr12[1] = str111;
                    objArr12[0] = str112;
                    objArr12[6] = str113;
                    objArr12[2] = str114;
                    int i213 = ~new Random().nextInt(1445772555);
                    int i214 = i210 + (-1520008182) + ((~(921120638 | i213)) * 52) + (((~(105325900 | i213)) | (~((-883043127) | i213)) | 815794738) * (-52)) + (((~(i213 | (-105325901))) | 38077512) * 52);
                    int i215 = (i214 << 13) ^ i214;
                    int i216 = i215 ^ (i215 >>> 17);
                    ((int[]) objArr12[9])[0] = i216 ^ (i216 << 5);
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add((String) objArr[5]);
                    arrayList2.add((String) objArr[c2]);
                    arrayList2.add((String) objArr[7]);
                    arrayList2.add((String) objArr[1]);
                    arrayList2.add((String) objArr[0]);
                    arrayList2.add((String) objArr[6]);
                    arrayList2.add((String) objArr[2]);
                    int[] iArr2 = new int[i5];
                    int i217 = i5 - 1;
                    iArr2[i217] = 1;
                    Toast.makeText((Context) null, iArr2[((i5 * i217) % 2) - 1], 1).show();
                    Object[] objArr13 = new Object[10];
                    objArr13[4] = new int[]{i29};
                    objArr13[8] = new int[]{i30};
                    objArr13[9] = new int[1];
                    int i218 = ((int[]) objArr[9])[0];
                    int i219 = ((int[]) objArr[4])[0];
                    int i35 = ((int[]) objArr[8])[0];
                    String str115 = (String) objArr[5];
                    String str116 = (String) objArr[c2];
                    String str117 = (String) objArr[7];
                    String str118 = (String) objArr[1];
                    String str119 = (String) objArr[0];
                    String str24 = (String) objArr[6];
                    String str25 = (String) objArr[2];
                    objArr13[5] = str115;
                    objArr13[c2] = str116;
                    objArr13[7] = str117;
                    objArr13[1] = str118;
                    objArr13[0] = str119;
                    objArr13[6] = str24;
                    objArr13[2] = str25;
                    int iFreeMemory2 = (int) Runtime.getRuntime().freeMemory();
                    int i36 = ~iFreeMemory2;
                    int i37 = i218 + (((((~((-798461330) | i36)) | (~((-189907698) | iFreeMemory2))) | (~(i36 | 189907697))) * 959) - 1000819438) + (((~(iFreeMemory2 | 189907697)) | (~(i36 | (-189907698))) | (~((-798461330) | iFreeMemory2))) * 959);
                    int i38 = (i37 << 13) ^ i37;
                    int i39 = i38 ^ (i38 >>> 17);
                    ((int[]) objArr13[9])[0] = i39 ^ (i39 << 5);
                }
                this.e = SystemClock.elapsedRealtime();
                this.a = context;
                F();
                l();
                m();
                return;
            } catch (Exception unused) {
                throw new RuntimeException();
            }
            Object[] objArr14 = {0, 0, Integer.valueOf(i3)};
            Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(249143945);
            if (objE4 == null) {
                int bitsPerPixel = 1216 - ImageFormat.getBitsPerPixel(0);
                int capsMode = 19 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                char absoluteGravity = (char) Gravity.getAbsoluteGravity(0, 0);
                byte b11 = (byte) 0;
                Object[] objArr15 = new Object[1];
                G(b11, b11, (byte) $$b, objArr15);
                String str26 = (String) objArr15[0];
                Class cls3 = Integer.TYPE;
                objE4 = com.assaabloy.mobilekeys.api.internal.e.a(bitsPerPixel, capsMode, absoluteGravity, -1463968880, false, str26, new Class[]{cls3, cls3, cls3});
            }
            objArr = (Object[]) ((Method) objE4).invoke(null, objArr14);
            Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(i2);
            if (objE5 == null) {
                int capsMode2 = 1217 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                int fadingEdgeLength2 = 19 - (ViewConfiguration.getFadingEdgeLength() >> 16);
                char cMyTid = (char) (Process.myTid() >> 22);
                byte b12 = (byte) 0;
                Object[] objArr16 = new Object[1];
                G(b12, b12, (byte) $$a.length, objArr16);
                objE5 = com.assaabloy.mobilekeys.api.internal.e.a(capsMode2, fadingEdgeLength2, cMyTid, 1662870441, false, (String) objArr16[0], null);
            }
            ((Field) objE5).set(null, objArr);
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    private SharedPreferences A() throws Throwable {
        i = (g + 57) % 128;
        Context context = this.a;
        Object[] objArr = new Object[1];
        I(false, "\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000", new int[]{152, 19, 74, 18}, objArr);
        String strIntern = ((String) objArr[0]).intern();
        Object[] objArr2 = new Object[1];
        H(new int[]{825563646, -303024264, 1359828069, 1238134158, 1006705947, -2069231537, 918833982, -1573032069, -1954113918, 1301568034, -664080264, -1876609275}, Drawable.resolveOpacity(0, 0) + 23, objArr2);
        SharedPreferences sharedPreferencesA = a(context, strIntern, ((String) objArr2[0]).intern());
        int i2 = i + 89;
        g = i2 % 128;
        if (i2 % 2 == 0) {
            return sharedPreferencesA;
        }
        throw null;
    }

    static void B() {
        b = new int[]{-466890937, 832018865, -555866540, 1232935255, -637395728, 130453784, 806181802, 131534249, 1188030093, 1783119777, 250810015, 1931212981, 784176921, 2071607944, 1376450951, -798722324, -1146579187, -269527920};
        f = new char[]{31682, 31640, 31638, 31640, 31617, 31644, 31636, 31659, 31659, 31635, 31638, 31616, 31646, 31643, 31641, 31686, 31603, 31589, 31591, 31596, 31592, 31586, 31646, 31680, 31635, 31636, 31637, 31675, 31672, 31636, 31642, 31678, 31673, 31643, 31641, 31644, 31645, 31643, 31641, 31636, 31675, 31673, 31638, 31644, 31616, 31643, 31641, 31687, 31616, 31644, 31674, 31648, 31646, 31643, 31639, 31638, 31644, 31642, 31637, 31639, 31640, 31636, 31673, 31678, 31647, 31642, 31641, 31645, 31646, 31640, 31637, 31642, 31640, 31635, 31640, 31644, 31675, 31648, 31644, 31643, 31620, 31647, 31638, 31636, 31688, 31644, 31643, 31646, 31641, 31479, 31500, 31479, 31473, 31496, 31495, 31500, 31496, 31495, 31474, 31526, 31499, 31478, 31492, 31531, 31484, 31663, 31564, 31536, 31680, 31642, 31619, 31660, 31657, 31618, 31647, 31645, 31616, 31646, 31645, 31641, 31641, 31617, 31616, 31689, 31642, 31638, 31645, 31646, 31644, 31640, 31638, 31659, 31635, 31696, 31648, 31657, 31675, 31670, 31678, 31654, 31650, 31670, 31671, 31671, 31665, 31674, 31674, 31666, 31649, 31651, 31678, 31652, 31676, 31586, 31595, 31569, 31595, 31589, 31615, 31596, 31594, 31584, 31588, 31615, 31588, 31571, 31571, 31590, 31588, 31595, 31590, 31669, 31604, 31631, 31606, 31611, 31603, 31602, 31607, 31608, 31625, 31625, 31614, 31607, 31616, 31616, 31600, 31602, 31629, 31600, 31606, 31686, 31638, 31642, 31619, 31635, 31638, 31619, 31640, 31659, 31662, 31643, 31641, 31686, 31646, 31616, 31656, 31658, 31617, 31641, 31643, 31618, 31619, 31644, 31640, 31646, 31644, 31646, 31642, 31634, 31638, 31661, 31556, 31557, 31557, 31554, 31552, 31554, 31554, 31569, 31579, 31562, 31556, 31557, 31560, 31555, 31554, 31570, 31602, 31591, 31556, 31582, 31552, 31559, 31554, 31586, 31593, 31564, 31557, 31581, 31580, 31579, 31584, 31593, 31562, 31555, 31557, 31593, 31596, 31565, 31558, 31552, 31578, 31578, 31555, 31564, 31555, 31584, 31590, 31559, 31554, 31555, 31556, 31557, 31563, 31554, 31569, 31603, 31588, 31682, 31643, 31617, 31672, 31666, 31644, 31644, 31640, 31640, 31636, 31666, 31671, 31617, 31674, 31666, 31636, 31640, 31642, 31637, 31651, 31633, 31628, 31677, 31709, 31679, 31640, 31642, 31639, 31667, 31666, 31636, 31640, 31641, 31643, 31643, 31637};
    }

    private static com.assaabloy.mobilekeys.api.internal.statistics.h C() {
        int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
        return (com.assaabloy.mobilekeys.api.internal.statistics.h) e(new Object[0], (int) SystemClock.uptimeMillis(), (int) Thread.currentThread().getId(), Process.myUid(), iElapsedRealtime, 1563369085, -1563369082);
    }

    static void D() {
        j = -2108220187;
    }

    private SharedPreferences E() {
        Object[] objArr = {this};
        int iNextInt = new Random().nextInt(561197611);
        return (SharedPreferences) e(objArr, (int) Process.getStartUptimeMillis(), (int) Runtime.getRuntime().maxMemory(), Process.myPid(), iNextInt, 1107515049, -1107515045);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0d22  */
    /* JADX WARN: Code duplicated, block: B:130:0x1005  */
    /* JADX WARN: Code duplicated, block: B:73:0x0a92  */
    /* JADX WARN: Code duplicated, block: B:82:0x0bbb  */
    /* JADX WARN: Code duplicated, block: B:84:0x0bbf  */
    /* JADX WARN: Code duplicated, block: B:87:0x0bd1  */
    /* JADX WARN: Code duplicated, block: B:89:0x0bd5  */
    /* JADX WARN: Code duplicated, block: B:93:0x0cbb  */
    /* JADX WARN: Code duplicated, block: B:95:0x0cc4  */
    private void F() throws Throwable {
        Object[] objArr;
        Object[] objArr2;
        Object[] objArr3;
        int i2;
        Context applicationContext;
        Object[] objArr4;
        Object objE;
        Object objE2;
        int i3;
        Object[] objArr5;
        char c2;
        char c3;
        Object[] objArr6 = new Object[1];
        H(new int[]{1472095281, -92182931, -244737053, -979808001, 1851751003, 212432257, 18778866, 1219741453, 664769425, 1965052730, 1864275476, 1640002668}, (ViewConfiguration.getDoubleTapTimeout() >> 16) + 22, objArr6);
        String strIntern = ((String) objArr6[0]).intern();
        Object[] objArr7 = new Object[1];
        I(false, "\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0000", new int[]{0, 15, 0, 0}, objArr7);
        String strIntern2 = ((String) objArr7[0]).intern();
        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
        if (objE3 == null) {
            int iLastIndexOf = 1104 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0);
            int iResolveSizeAndState = 18 - View.resolveSizeAndState(0, 0, 0);
            char cIndexOf = (char) (3186 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0));
            byte b2 = (byte) 0;
            byte b3 = b2;
            Object[] objArr8 = new Object[1];
            G(b2, b3, (byte) (b3 | 6), objArr8);
            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(iLastIndexOf, iResolveSizeAndState, cIndexOf, -320442717, false, (String) objArr8[0], null);
        }
        long j2 = ((Field) objE3).getLong(null);
        Class cls = Integer.TYPE;
        if (j2 == -1 || j2 + 2040 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            Object[] objArr9 = new Object[1];
            H(new int[]{-1702340065, -292783811, -214053608, 1118615850, -648993760, -996537073, -1482070740, 1787788431}, 16 - (ViewConfiguration.getTouchSlop() >> 8), objArr9);
            Class<?> cls2 = Class.forName(((String) objArr9[0]).intern());
            Object[] objArr10 = new Object[1];
            I(true, null, new int[]{89, 16, 147, 7}, objArr10);
            int iIntValue = ((Integer) cls2.getMethod(((String) objArr10[0]).intern(), Object.class).invoke(null, this)).intValue();
            i = (g + 105) % 128;
            try {
                Object[] objArr11 = {Integer.valueOf(iIntValue), 1002840086};
                byte[] bArr = $$d;
                byte b4 = bArr[107];
                Object[] objArr12 = new Object[1];
                J(b4, (short) (b4 | 132), (byte) (-bArr[59]), objArr12);
                Class<?> cls3 = Class.forName((String) objArr12[0]);
                Object[] objArr13 = new Object[1];
                J(bArr[47], (short) 134, bArr[54], objArr13);
                objArr = (Object[]) cls3.getMethod((String) objArr13[0], cls, cls).invoke(null, objArr11);
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                if (objE4 == null) {
                    int i4 = 1105 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                    int iMyTid = (Process.myTid() >> 22) + 18;
                    char cMakeMeasureSpec = (char) (3186 - View.MeasureSpec.makeMeasureSpec(0, 0));
                    byte b5 = (byte) 0;
                    byte b10 = b5;
                    Object[] objArr14 = new Object[1];
                    G(b5, b10, b10, objArr14);
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(i4, iMyTid, cMakeMeasureSpec, -323822119, false, (String) objArr14[0], null);
                }
                ((Field) objE4).set(null, objArr);
                try {
                    Long lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                    if (objE5 == null) {
                        int packedPositionChild = ExpandableListView.getPackedPositionChild(0L) + 1106;
                        int maximumFlingVelocity = 18 - (ViewConfiguration.getMaximumFlingVelocity() >> 16);
                        char cCombineMeasuredStates = (char) (3186 - View.combineMeasuredStates(0, 0));
                        byte b11 = (byte) 0;
                        byte b12 = b11;
                        Object[] objArr15 = new Object[1];
                        G(b11, b12, (byte) (b12 | 6), objArr15);
                        objE5 = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionChild, maximumFlingVelocity, cCombineMeasuredStates, -320442717, false, (String) objArr15[0], null);
                    }
                    ((Field) objE5).set(null, lValueOf);
                } catch (Exception unused) {
                    throw new RuntimeException();
                }
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        } else {
            Object objE6 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
            if (objE6 == null) {
                int edgeSlop = (ViewConfiguration.getEdgeSlop() >> 16) + 1105;
                int i5 = 18 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
                char c4 = (char) (3187 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)));
                byte b13 = (byte) 0;
                c2 = 0;
                byte b14 = b13;
                c3 = 2;
                Object[] objArr16 = new Object[1];
                G(b13, b14, b14, objArr16);
                objE6 = com.assaabloy.mobilekeys.api.internal.e.a(edgeSlop, i5, c4, -323822119, false, (String) objArr16[0], null);
            } else {
                c2 = 0;
                c3 = 2;
            }
            Object[] objArr17 = (Object[]) ((Field) objE6).get(null);
            objArr = new Object[4];
            int[] iArr = new int[1];
            objArr[c2] = iArr;
            int[] iArr2 = new int[1];
            objArr[1] = iArr2;
            objArr[3] = new int[1];
            int i10 = ((int[]) objArr17[c2])[c2];
            int i11 = ((int[]) objArr17[1])[c2];
            String str = (String) objArr17[c3];
            iArr[c2] = i10;
            iArr2[c2] = i11;
            objArr[c3] = str;
            int iIdentityHashCode = System.identityHashCode(this);
            int i12 = (((~((-116864275) | iIdentityHashCode)) | 43459584) * (-283)) + 141873828 + ((~(iIdentityHashCode | (-73404691))) * 283) + 1002840086;
            int i13 = (i12 << 13) ^ i12;
            int i14 = i13 ^ (i13 >>> 17);
            ((int[]) objArr[3])[c2] = i14 ^ (i14 << 5);
        }
        int i15 = ((int[]) objArr[1])[0];
        int i16 = ((int[]) objArr[0])[0];
        if (i16 == i15) {
            objArr2 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
            int i17 = ((int[]) objArr[3])[0];
            int i18 = ((int[]) objArr[0])[0];
            int i19 = ((int[]) objArr[1])[0];
            String str2 = (String) objArr[2];
            int iIdentityHashCode2 = System.identityHashCode(this);
            int i20 = ~iIdentityHashCode2;
            int i21 = (~((-130144109) | i20)) | 58722088;
            int i22 = ~(iIdentityHashCode2 | 668991356);
            int i23 = i17 + 141430548 + ((i21 | i22) * (-502)) + ((i22 | (~(i20 | (-71422021)))) * 502);
            int i24 = (i23 << 13) ^ i23;
            int i25 = i24 ^ (i24 >>> 17);
            ((int[]) objArr2[3])[0] = i25 ^ (i25 << 5);
        } else {
            new ArrayList().add((String) objArr[2]);
            Toast.makeText((Context) null, i16 / (((i16 - 1) * i16) % 2), 0).show();
            objArr2 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
            int i26 = ((int[]) objArr[3])[0];
            int i27 = ((int[]) objArr[0])[0];
            int i28 = ((int[]) objArr[1])[0];
            String str3 = (String) objArr[2];
            int iIdentityHashCode3 = System.identityHashCode(this);
            int i29 = i26 + (-163601996) + (((~((-592179709) | iIdentityHashCode3)) | (-135533737)) * (-948)) + ((~((~iIdentityHashCode3) | (-4265))) * (-948)) + 1258393916;
            int i30 = (i29 << 13) ^ i29;
            int i31 = i30 ^ (i30 >>> 17);
            ((int[]) objArr2[3])[0] = i31 ^ (i31 << 5);
        }
        Object objE7 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
        if (objE7 == null) {
            int i32 = 1294 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
            int packedPositionGroup = ExpandableListView.getPackedPositionGroup(0L) + 19;
            char maximumFlingVelocity2 = (char) (ViewConfiguration.getMaximumFlingVelocity() >> 16);
            byte b15 = (byte) 0;
            Object[] objArr18 = new Object[1];
            G(b15, b15, (byte) $$a.length, objArr18);
            objE7 = com.assaabloy.mobilekeys.api.internal.e.a(i32, packedPositionGroup, maximumFlingVelocity2, 844058451, false, (String) objArr18[0], null);
        }
        long j3 = ((Field) objE7).getLong(null);
        if (j3 == -1 || j3 + 1876 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            Object[] objArr19 = new Object[1];
            H(new int[]{-1702340065, -292783811, -214053608, 1118615850, -648993760, -996537073, -1482070740, 1787788431}, 17 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), objArr19);
            Class<?> cls4 = Class.forName(((String) objArr19[0]).intern());
            Object[] objArr20 = new Object[1];
            I(true, null, new int[]{89, 16, 147, 7}, objArr20);
            try {
                Object[] objArr21 = {Integer.valueOf(((Integer) cls4.getMethod(((String) objArr20[0]).intern(), Object.class).invoke(null, this)).intValue()), 2105411794};
                Object objE8 = com.assaabloy.mobilekeys.api.internal.e.e(1971195958);
                if (objE8 == null) {
                    int size = View.MeasureSpec.getSize(0) + 1293;
                    int iIndexOf = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 19;
                    char c5 = (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                    byte b16 = (byte) 0;
                    Object[] objArr22 = new Object[1];
                    G(b16, b16, (byte) $$b, objArr22);
                    objE8 = com.assaabloy.mobilekeys.api.internal.e.a(size, iIndexOf, c5, -753260241, false, (String) objArr22[0], new Class[]{cls, cls});
                }
                objArr3 = (Object[]) ((Method) objE8).invoke(null, objArr21);
                Object objE9 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
                if (objE9 == null) {
                    int iIndexOf2 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 1293;
                    int keyRepeatDelay = 19 - (ViewConfiguration.getKeyRepeatDelay() >> 16);
                    char cResolveSize = (char) View.resolveSize(0, 0);
                    byte b17 = (byte) 0;
                    byte b18 = b17;
                    Object[] objArr23 = new Object[1];
                    G(b17, b18, (byte) (b18 | 8), objArr23);
                    objE9 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf2, keyRepeatDelay, cResolveSize, 899096927, false, (String) objArr23[0], null);
                }
                ((Field) objE9).set(null, objArr3);
                try {
                    Long lValueOf2 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    Object objE10 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
                    if (objE10 == null) {
                        int i33 = 1294 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1));
                        int deadChar = 19 - KeyEvent.getDeadChar(0, 0);
                        char maxKeyCode = (char) (KeyEvent.getMaxKeyCode() >> 16);
                        byte b19 = (byte) 0;
                        Object[] objArr24 = new Object[1];
                        G(b19, b19, (byte) $$a.length, objArr24);
                        objE10 = com.assaabloy.mobilekeys.api.internal.e.a(i33, deadChar, maxKeyCode, 844058451, false, (String) objArr24[0], null);
                    }
                    ((Field) objE10).set(null, lValueOf2);
                } catch (Exception unused2) {
                    throw new RuntimeException();
                }
            } catch (Throwable th3) {
                Throwable cause2 = th3.getCause();
                if (cause2 == null) {
                    throw th3;
                }
                throw cause2;
            }
        } else {
            g = (i + 77) % 128;
            Object objE11 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
            if (objE11 == null) {
                int doubleTapTimeout = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 1293;
                int defaultSize = View.getDefaultSize(0, 0) + 19;
                char cIndexOf2 = (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                byte b20 = (byte) 0;
                byte b21 = b20;
                Object[] objArr25 = new Object[1];
                G(b20, b21, (byte) (b21 | 8), objArr25);
                objE11 = com.assaabloy.mobilekeys.api.internal.e.a(doubleTapTimeout, defaultSize, cIndexOf2, 899096927, false, (String) objArr25[0], null);
            }
            Object[] objArr26 = (Object[]) ((Field) objE11).get(null);
            objArr3 = new Object[]{new int[]{i}, new int[]{i}, new int[1]};
            int i34 = ((int[]) objArr26[0])[0];
            int i35 = ((int[]) objArr26[1])[0];
            int i36 = ~System.identityHashCode(this);
            int i37 = ((807483016 + (((~((-128459181) | i36)) | (-455060161)) * (-933))) + (((~(i36 | (-455060161))) | 404195904) * 933)) - 940543471;
            int i38 = (i37 << 13) ^ i37;
            int i39 = i38 ^ (i38 >>> 17);
            ((int[]) objArr3[2])[0] = i39 ^ (i39 << 5);
        }
        Object obj = objArr3[1];
        int i40 = ((int[]) obj)[0];
        Object obj2 = objArr3[0];
        int i41 = ((int[]) obj2)[0];
        if (i41 != i40) {
            throw new RuntimeException(String.valueOf(i41));
        }
        g = (i + 101) % 128;
        Object[] objArr27 = {new int[1], new int[1], new int[1]};
        int i42 = ((int[]) objArr3[2])[0];
        int i43 = ((int[]) obj2)[0];
        int i44 = ((int[]) obj)[0];
        ((int[]) objArr27[0])[0] = i43;
        ((int[]) objArr27[1])[0] = i44;
        int iIdentityHashCode4 = System.identityHashCode(this);
        int i45 = ~iIdentityHashCode4;
        int i46 = i42 + (-1571867740) + (((~((-159973465) | i45)) | 743492805) * (-328)) + ((iIdentityHashCode4 | 743492805) * 164) + (((~(iIdentityHashCode4 | 159973464)) | 609275013 | (~(i45 | (-25755673)))) * 164);
        int i47 = (i46 << 13) ^ i46;
        int i48 = i47 ^ (i47 >>> 17);
        ((int[]) objArr27[2])[0] = i48 ^ (i48 << 5);
        Context context = this.a;
        Object[] objArr28 = new Object[1];
        H(new int[]{92879788, -353302829, -498785556, -1314180257, 625531802, -1988170640, 74609225, 1070761414, 844230368, 1845784314}, 17 - ExpandableListView.getPackedPositionGroup(0L), objArr28);
        SharedPreferences sharedPreferences = context.getSharedPreferences(((String) objArr28[0]).intern(), 0);
        Object[] objArr29 = new Object[1];
        H(new int[]{959104492, 823781911, 848292330, 1744850541}, 7 - Color.green(0), objArr29);
        if (sharedPreferences.contains(((String) objArr29[0]).intern())) {
            SharedPreferences.Editor editorEdit = ((SharedPreferences) e(new Object[]{this}, (int) Process.getStartUptimeMillis(), (int) Runtime.getRuntime().maxMemory(), Process.myPid(), new Random().nextInt(561197611), 1107515049, -1107515045)).edit();
            Object[] objArr30 = new Object[1];
            H(new int[]{959104492, 823781911, 848292330, 1744850541}, (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 6, objArr30);
            String strIntern3 = ((String) objArr30[0]).intern();
            Context context2 = this.a;
            Object[] objArr31 = new Object[1];
            H(new int[]{92879788, -353302829, -498785556, -1314180257, 625531802, -1988170640, 74609225, 1070761414, 844230368, 1845784314}, 17 - ExpandableListView.getPackedPositionType(0L), objArr31);
            SharedPreferences sharedPreferences2 = context2.getSharedPreferences(((String) objArr31[0]).intern(), 0);
            Object[] objArr32 = new Object[1];
            H(new int[]{959104492, 823781911, 848292330, 1744850541}, 7 - (Process.myTid() >> 22), objArr32);
            editorEdit.putBoolean(strIntern3, sharedPreferences2.getBoolean(((String) objArr32[0]).intern(), false)).commit();
            Context context3 = this.a;
            Object[] objArr33 = new Object[1];
            H(new int[]{92879788, -353302829, -498785556, -1314180257, 625531802, -1988170640, 74609225, 1070761414, 844230368, 1845784314}, KeyEvent.getDeadChar(0, 0) + 17, objArr33);
            context3.getSharedPreferences(((String) objArr33[0]).intern(), 0).edit().clear().commit();
            Context context4 = this.a;
            Object[] objArr34 = new Object[1];
            H(new int[]{92879788, -353302829, -498785556, -1314180257, 625531802, -1988170640, 74609225, 1070761414, 844230368, 1845784314}, (ViewConfiguration.getKeyRepeatDelay() >> 16) + 17, objArr34);
            d(context4, ((String) objArr34[0]).intern(), c);
        }
        Context context5 = this.a;
        Object[] objArr35 = new Object[1];
        H(new int[]{92879788, -353302829, -498785556, -1314180257, -146772285, 634139290, -2007913985, -682225853, 521845304, 679233402}, 18 - (Process.myPid() >> 22), objArr35);
        SharedPreferences sharedPreferences3 = context5.getSharedPreferences(((String) objArr35[0]).intern(), 0);
        Object[] objArr36 = new Object[1];
        H(new int[]{-1352711717, -812855683, 1228068976, -925610889}, 7 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING), objArr36);
        String strIntern4 = ((String) objArr36[0]).intern();
        Object[] objArr37 = new Object[1];
        H(new int[]{1859736635, 1967380013, 2024480013, -1147468001}, 7 - ((byte) KeyEvent.getModifierMetaStateMask()), objArr37);
        String strConcat = strIntern4.concat(((String) objArr37[0]).intern());
        int i49 = ((int[]) objArr2[3])[0];
        int i50 = i49 * i49;
        int i51 = -(890238047 * i49);
        int i52 = ((((i50 | i51) << 1) - (i50 ^ i51)) - (~(-(i49 * 1455518383)))) - 1;
        int i53 = ((i52 | (-1466560207)) << 1) - ((-1466560207) ^ i52);
        int i54 = i53 >> 27;
        int i55 = (((i54 | (-63)) << 1) - (i54 ^ (-63))) / 32;
        int i56 = (i53 - (~(((i55 | 1) << 1) - (i55 ^ 1)))) - 1;
        int i57 = i53 >> 17;
        int i58 = (((-65535) ^ i57) + ((i57 & (-65535)) << 1)) / 32768;
        int i59 = (-(i56 ^ (((i58 | 1) << 1) - (i58 ^ 1)))) + 5;
        int i60 = i59 >> 19;
        int i61 = (((i60 | (-16383)) << 1) - (i60 ^ (-16383))) / 8192;
        int i62 = (i61 ^ 1) + ((i61 & 1) << 1);
        int i63 = 2569305 / ((i59 & (-((i62 & 1) + (i62 | 1)))) * 1091);
        int i64 = ((int[]) objArr27[2])[0];
        int i65 = i64 * i64;
        int i66 = -(800633116 * i64);
        int i67 = (i65 ^ i66) + ((i65 & i66) << 1);
        int i68 = -(i64 * 536751104);
        int i69 = (i67 & i68) + (i68 | i67);
        int i70 = (i69 & (-1699588412)) + ((-1699588412) | i69);
        int i71 = ((i70 >> 19) - 16383) / 8192;
        int i72 = (i71 & 1) + (i71 | 1);
        int i73 = (i70 ^ i72) + ((i72 & i70) << 1);
        int i74 = ((i70 >> 17) - 65535) / 32768;
        int i75 = -(i73 ^ (((i74 | 1) << 1) - (i74 ^ 1)));
        int i76 = ((i75 | 6) << 1) - (i75 ^ 6);
        int i77 = ((i76 >> 27) - 63) / 32;
        int i78 = (i77 ^ 1) + ((i77 & 1) << 1);
        if (sharedPreferences3.contains(strConcat.substring(i63 + ((-4450356) / (((-(((i78 | 1) << 1) - (i78 ^ 1))) & i76) * 1602))))) {
            SharedPreferences.Editor editorEdit2 = ((SharedPreferences) e(new Object[]{this}, (int) Process.getStartUptimeMillis(), (int) Runtime.getRuntime().maxMemory(), Process.myPid(), new Random().nextInt(561197611), 1107515049, -1107515045)).edit();
            Object[] objArr38 = new Object[1];
            H(new int[]{1859736635, 1967380013, 2024480013, -1147468001}, TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 9, objArr38);
            String strIntern5 = ((String) objArr38[0]).intern();
            Context context6 = this.a;
            Object[] objArr39 = new Object[1];
            H(new int[]{92879788, -353302829, -498785556, -1314180257, -146772285, 634139290, -2007913985, -682225853, 521845304, 679233402}, (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 17, objArr39);
            SharedPreferences sharedPreferences4 = context6.getSharedPreferences(((String) objArr39[0]).intern(), 0);
            Object[] objArr40 = new Object[1];
            H(new int[]{1859736635, 1967380013, 2024480013, -1147468001}, TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 8, objArr40);
            editorEdit2.putLong(strIntern5, sharedPreferences4.getLong(((String) objArr40[0]).intern(), -1L)).commit();
            Context context7 = this.a;
            Object[] objArr41 = new Object[1];
            H(new int[]{92879788, -353302829, -498785556, -1314180257, -146772285, 634139290, -2007913985, -682225853, 521845304, 679233402}, 'B' - AndroidCharacter.getMirror('0'), objArr41);
            context7.getSharedPreferences(((String) objArr41[0]).intern(), 0).edit().clear().commit();
            Context context8 = this.a;
            Object[] objArr42 = new Object[1];
            H(new int[]{92879788, -353302829, -498785556, -1314180257, -146772285, 634139290, -2007913985, -682225853, 521845304, 679233402}, 18 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), objArr42);
            i2 = 0;
            d(context8, ((String) objArr42[0]).intern(), c);
        } else {
            i2 = 0;
        }
        Object objE12 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
        if (objE12 == null) {
            int i79 = (CdmaCellLocation.convertQuartSecToDecDegrees(i2) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(i2) == 0.0d ? 0 : -1)) + 1105;
            int jumpTapTimeout = 18 - (ViewConfiguration.getJumpTapTimeout() >> 16);
            char cIndexOf3 = (char) (3185 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'));
            byte b22 = (byte) i2;
            byte b23 = b22;
            Object[] objArr43 = new Object[1];
            G(b22, b23, (byte) (b23 | 8), objArr43);
            objE12 = com.assaabloy.mobilekeys.api.internal.e.a(i79, jumpTapTimeout, cIndexOf3, -335408735, false, (String) objArr43[i2], null);
        }
        long j4 = ((Field) objE12).getLong(null);
        if (j4 != -1) {
            int i80 = i + 37;
            g = i80 % 128;
            if (i80 % 2 == 0 ? j4 + 1992 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue() : j4 % 1992 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, new Class[1]).invoke(null, new Object[1])).longValue()) {
                Object[] objArr44 = new Object[1];
                H(new int[]{1472095281, -92182931, -244737053, -979808001, -1164314160, -1787853182, 124346642, 1928744737, -1511623427, -1345959716, 1270971595, -209638456, -229211595, 1224760591}, 25 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), objArr44);
                Class<?> cls5 = Class.forName(((String) objArr44[0]).intern());
                Object[] objArr45 = new Object[1];
                I(true, "\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0000", new int[]{203, 18, 0, 11}, objArr45);
                applicationContext = (Context) cls5.getMethod(((String) objArr45[0]).intern(), null).invoke(null, null);
                if (applicationContext != null) {
                    if (applicationContext instanceof ContextWrapper) {
                        g = (i + 45) % 128;
                        if (((ContextWrapper) applicationContext).getBaseContext() != null) {
                            applicationContext = applicationContext.getApplicationContext();
                        } else {
                            applicationContext = null;
                        }
                    } else {
                        applicationContext = applicationContext.getApplicationContext();
                    }
                }
                Object[] objArr46 = new Object[1];
                H(new int[]{-1702340065, -292783811, -214053608, 1118615850, -648993760, -996537073, -1482070740, 1787788431}, 16 - Color.green(0), objArr46);
                Class<?> cls6 = Class.forName(((String) objArr46[0]).intern());
                Object[] objArr47 = new Object[1];
                I(true, null, new int[]{89, 16, 147, 7}, objArr47);
                Object[] objArr48 = {applicationContext, Integer.valueOf(((Integer) cls6.getMethod(((String) objArr47[0]).intern(), Object.class).invoke(null, this)).intValue()), 0, -1392459025};
                byte[] bArr2 = $$d;
                byte b24 = bArr2[107];
                Object[] objArr49 = new Object[1];
                J(b24, (short) (b24 | 92), bArr2[115], objArr49);
                Class<?> cls7 = Class.forName((String) objArr49[0]);
                Object[] objArr50 = new Object[1];
                J(bArr2[60], (short) 38, bArr2[54], objArr50);
                String str4 = (String) objArr50[0];
                Object[] objArr51 = new Object[1];
                K("\u000f\u0013\u0000\u000f\t\n\uffde\uffc9\u000f\t\u0000\u000f\t\n\ufffe\uffc9\uffff\u0004\n\r\uffff\t￼", Drawable.resolveOpacity(0, 0) + 23, true, 23 - View.resolveSizeAndState(0, 0, 0), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 177, objArr51);
                objArr4 = (Object[]) cls7.getMethod(str4, Class.forName((String) objArr51[0]), cls, cls, cls).invoke(null, objArr48);
                if (applicationContext != null) {
                    objE = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                    if (objE == null) {
                        int keyRepeatTimeout = 1105 - (ViewConfiguration.getKeyRepeatTimeout() >> 16);
                        int iIndexOf3 = 17 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0');
                        char bitsPerPixel = (char) (ImageFormat.getBitsPerPixel(0) + 3187);
                        byte b25 = (byte) 0;
                        byte b26 = b25;
                        Object[] objArr52 = new Object[1];
                        G(b25, b26, (byte) (b26 + 5), objArr52);
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(keyRepeatTimeout, iIndexOf3, bitsPerPixel, -319531486, false, (String) objArr52[0], null);
                    }
                    ((Field) objE).set(null, objArr4);
                    try {
                        Long lValueOf3 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                        if (objE2 == null) {
                            int deadChar2 = KeyEvent.getDeadChar(0, 0) + 1105;
                            int edgeSlop2 = (ViewConfiguration.getEdgeSlop() >> 16) + 18;
                            char c10 = (char) (3187 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)));
                            byte b27 = (byte) 0;
                            byte b28 = b27;
                            Object[] objArr53 = new Object[1];
                            G(b27, b28, (byte) (b28 | 8), objArr53);
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(deadChar2, edgeSlop2, c10, -335408735, false, (String) objArr53[0], null);
                        }
                        ((Field) objE2).set(null, lValueOf3);
                    } catch (Exception unused3) {
                        throw new RuntimeException();
                    }
                }
            } else {
                Object objE13 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                if (objE13 == null) {
                    int iIndexOf4 = 1105 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0);
                    int offsetAfter = 18 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0);
                    char minimumFlingVelocity = (char) ((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 3186);
                    byte b29 = (byte) 0;
                    byte b30 = b29;
                    Object[] objArr54 = new Object[1];
                    G(b29, b30, (byte) (b30 + 5), objArr54);
                    objE13 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf4, offsetAfter, minimumFlingVelocity, -319531486, false, (String) objArr54[0], null);
                }
                Object[] objArr55 = (Object[]) ((Field) objE13).get(null);
                objArr4 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                int i81 = ((int[]) objArr55[0])[0];
                int i82 = ((int[]) objArr55[1])[0];
                String str5 = (String) objArr55[2];
                int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
                int i83 = ~iMaxMemory;
                int i84 = (-40423244) + (((~((-327157938) | i83)) | (~(396156339 | iMaxMemory))) * 520);
                int i85 = ~((-396156340) | i83);
                int i86 = ~(iMaxMemory | 331557105);
                int i87 = ((i84 + ((i85 | i86) * (-1040))) + ((i86 | ((~(i83 | (-331557106))) | 68998402)) * 520)) - 1392459025;
                int i88 = (i87 << 13) ^ i87;
                int i89 = i88 ^ (i88 >>> 17);
                ((int[]) objArr4[3])[0] = i89 ^ (i89 << 5);
            }
        } else {
            Object[] objArr410 = new Object[1];
            H(new int[]{1472095281, -92182931, -244737053, -979808001, -1164314160, -1787853182, 124346642, 1928744737, -1511623427, -1345959716, 1270971595, -209638456, -229211595, 1224760591}, 25 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), objArr410);
            Class<?> cls8 = Class.forName(((String) objArr410[0]).intern());
            Object[] objArr411 = new Object[1];
            I(true, "\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0000", new int[]{203, 18, 0, 11}, objArr411);
            applicationContext = (Context) cls8.getMethod(((String) objArr411[0]).intern(), null).invoke(null, null);
            if (applicationContext != null) {
                if (applicationContext instanceof ContextWrapper) {
                    g = (i + 45) % 128;
                    if (((ContextWrapper) applicationContext).getBaseContext() != null) {
                        applicationContext = applicationContext.getApplicationContext();
                    } else {
                        applicationContext = null;
                    }
                } else {
                    applicationContext = applicationContext.getApplicationContext();
                }
            }
            Object[] objArr412 = new Object[1];
            H(new int[]{-1702340065, -292783811, -214053608, 1118615850, -648993760, -996537073, -1482070740, 1787788431}, 16 - Color.green(0), objArr412);
            Class<?> cls9 = Class.forName(((String) objArr412[0]).intern());
            Object[] objArr413 = new Object[1];
            I(true, null, new int[]{89, 16, 147, 7}, objArr413);
            Object[] objArr414 = {applicationContext, Integer.valueOf(((Integer) cls9.getMethod(((String) objArr413[0]).intern(), Object.class).invoke(null, this)).intValue()), 0, -1392459025};
            byte[] bArr3 = $$d;
            byte b210 = bArr3[107];
            Object[] objArr415 = new Object[1];
            J(b210, (short) (b210 | 92), bArr3[115], objArr415);
            Class<?> cls10 = Class.forName((String) objArr415[0]);
            Object[] objArr56 = new Object[1];
            J(bArr3[60], (short) 38, bArr3[54], objArr56);
            String str6 = (String) objArr56[0];
            Object[] objArr57 = new Object[1];
            K("\u000f\u0013\u0000\u000f\t\n\uffde\uffc9\u000f\t\u0000\u000f\t\n\ufffe\uffc9\uffff\u0004\n\r\uffff\t￼", Drawable.resolveOpacity(0, 0) + 23, true, 23 - View.resolveSizeAndState(0, 0, 0), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 177, objArr57);
            objArr4 = (Object[]) cls10.getMethod(str6, Class.forName((String) objArr57[0]), cls, cls, cls).invoke(null, objArr414);
            if (applicationContext != null) {
                objE = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                if (objE == null) {
                    int keyRepeatTimeout2 = 1105 - (ViewConfiguration.getKeyRepeatTimeout() >> 16);
                    int iIndexOf5 = 17 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0');
                    char bitsPerPixel2 = (char) (ImageFormat.getBitsPerPixel(0) + 3187);
                    byte b211 = (byte) 0;
                    byte b212 = b211;
                    Object[] objArr58 = new Object[1];
                    G(b211, b212, (byte) (b212 + 5), objArr58);
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(keyRepeatTimeout2, iIndexOf5, bitsPerPixel2, -319531486, false, (String) objArr58[0], null);
                }
                ((Field) objE).set(null, objArr4);
                Long lValueOf4 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                if (objE2 == null) {
                    int deadChar3 = KeyEvent.getDeadChar(0, 0) + 1105;
                    int edgeSlop3 = (ViewConfiguration.getEdgeSlop() >> 16) + 18;
                    char c11 = (char) (3187 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)));
                    byte b213 = (byte) 0;
                    byte b214 = b213;
                    Object[] objArr59 = new Object[1];
                    G(b213, b214, (byte) (b214 | 8), objArr59);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(deadChar3, edgeSlop3, c11, -335408735, false, (String) objArr59[0], null);
                }
                ((Field) objE2).set(null, lValueOf4);
            }
        }
        int i90 = ((int[]) objArr4[1])[0];
        int i91 = ((int[]) objArr4[0])[0];
        if (i91 == i90) {
            Object[] objArr60 = {new int[]{i}, new int[]{i}, str, new int[1]};
            int i92 = ((int[]) objArr4[3])[0];
            int i93 = ((int[]) objArr4[0])[0];
            int i94 = ((int[]) objArr4[1])[0];
            String str7 = (String) objArr4[2];
            int iMyTid2 = Process.myTid();
            int i95 = i92 + (-638524504) + (((~(281580551 | iMyTid2)) | 169304728) * (-140)) + ((~(450885279 | iMyTid2)) * 70) + (((~(iMyTid2 | 446132893)) | 174057114) * 70);
            int i96 = (i95 << 13) ^ i95;
            int i97 = i96 ^ (i96 >>> 17);
            ((int[]) objArr60[3])[0] = i97 ^ (i97 << 5);
            i3 = 0;
        } else {
            int[] iArr3 = new int[i91];
            int i98 = i91 - 1;
            iArr3[i98] = 1;
            Toast.makeText((Context) null, iArr3[((i91 * i98) % 2) - 1], 1).show();
            Object[] objArr61 = {new int[]{i}, new int[]{i}, str, new int[1]};
            int i99 = ((int[]) objArr4[3])[0];
            int i100 = ((int[]) objArr4[0])[0];
            int i101 = ((int[]) objArr4[1])[0];
            String str8 = (String) objArr4[2];
            int iIdentityHashCode5 = System.identityHashCode(this);
            int i102 = ~iIdentityHashCode5;
            int i103 = 1726100596 + (((~((-336133123) | i102)) | 335546370 | (~((-391580323) | i102)) | (~(392167074 | iIdentityHashCode5))) * (-84));
            int i104 = (~(iIdentityHashCode5 | (-391580323))) | 336133122;
            int i105 = ~(i102 | 391580322);
            int i106 = i99 + i103 + ((i104 | i105) * (-84)) + (((-392167075) | i105) * 84);
            int i107 = (i106 << 13) ^ i106;
            int i108 = i107 ^ (i107 >>> 17);
            i3 = 0;
            ((int[]) objArr61[3])[0] = i108 ^ (i108 << 5);
        }
        Object objE14 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
        if (objE14 == null) {
            int iBlue = 1105 - Color.blue(i3);
            int i109 = (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 17;
            char touchSlop = (char) ((ViewConfiguration.getTouchSlop() >> 8) + 3186);
            byte b31 = (byte) i3;
            Object[] objArr62 = new Object[1];
            G(b31, b31, (byte) $$b, objArr62);
            objE14 = com.assaabloy.mobilekeys.api.internal.e.a(iBlue, i109, touchSlop, -334464736, false, (String) objArr62[i3], null);
        }
        long j5 = ((Field) objE14).getLong(null);
        if (j5 == -1 || j5 + 1969 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            Object[] objArr63 = new Object[1];
            H(new int[]{1472095281, -92182931, -244737053, -979808001, -1164314160, -1787853182, 124346642, 1928744737, -1511623427, -1345959716, 1270971595, -209638456, -229211595, 1224760591}, (ViewConfiguration.getJumpTapTimeout() >> 16) + 26, objArr63);
            Class<?> cls11 = Class.forName(((String) objArr63[0]).intern());
            Object[] objArr64 = new Object[1];
            I(true, "\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0000", new int[]{203, 18, 0, 11}, objArr64);
            Context applicationContext2 = (Context) cls11.getMethod(((String) objArr64[0]).intern(), null).invoke(null, null);
            if (applicationContext2 != null) {
                int i110 = g;
                int i111 = i110 + 109;
                i = i111 % 128;
                if (i111 % 2 == 0) {
                    throw null;
                }
                if (applicationContext2 instanceof ContextWrapper) {
                    i = (i110 + 21) % 128;
                    if (((ContextWrapper) applicationContext2).getBaseContext() != null) {
                        applicationContext2 = applicationContext2.getApplicationContext();
                    } else {
                        applicationContext2 = null;
                    }
                } else {
                    applicationContext2 = applicationContext2.getApplicationContext();
                }
            }
            Object[] objArr65 = new Object[1];
            H(new int[]{-1702340065, -292783811, -214053608, 1118615850, -648993760, -996537073, -1482070740, 1787788431}, TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 16, objArr65);
            Class<?> cls12 = Class.forName(((String) objArr65[0]).intern());
            Object[] objArr66 = new Object[1];
            I(true, null, new int[]{89, 16, 147, 7}, objArr66);
            Object[] objArr67 = {applicationContext2, Integer.valueOf(((Integer) cls12.getMethod(((String) objArr66[0]).intern(), Object.class).invoke(null, this)).intValue()), 132984080};
            Object[] objArr68 = new Object[1];
            I(true, "\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001", new int[]{221, 58, 73, 50}, objArr68);
            Class<?> cls13 = Class.forName(((String) objArr68[0]).intern());
            byte[] bArr4 = $$d;
            Object[] objArr69 = new Object[1];
            J(bArr4[47], (short) 134, bArr4[54], objArr69);
            String str9 = (String) objArr69[0];
            Object[] objArr70 = new Object[1];
            K("\u000f\u0013\u0000\u000f\t\n\uffde\uffc9\u000f\t\u0000\u000f\t\n\ufffe\uffc9\uffff\u0004\n\r\uffff\t￼", 23 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), true, (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 23, 177 - ((byte) KeyEvent.getModifierMetaStateMask()), objArr70);
            Object[] objArr71 = (Object[]) cls13.getMethod(str9, Class.forName((String) objArr70[0]), cls, cls).invoke(null, objArr67);
            if (applicationContext2 != null) {
                g = (i + 113) % 128;
                Object objE15 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                if (objE15 == null) {
                    int iRed = 1105 - Color.red(0);
                    int iMyPid = 18 - (Process.myPid() >> 22);
                    char cLastIndexOf = (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 3187);
                    byte b32 = (byte) 0;
                    Object[] objArr72 = new Object[1];
                    G(b32, b32, (byte) $$a.length, objArr72);
                    objE15 = com.assaabloy.mobilekeys.api.internal.e.a(iRed, iMyPid, cLastIndexOf, -319111259, false, (String) objArr72[0], null);
                }
                ((Field) objE15).set(null, objArr71);
                try {
                    Long lValueOf5 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    Object objE16 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                    if (objE16 == null) {
                        int keyRepeatDelay2 = (ViewConfiguration.getKeyRepeatDelay() >> 16) + 1105;
                        int iIndexOf6 = 18 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING);
                        char c12 = (char) (3187 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)));
                        byte b33 = (byte) 0;
                        Object[] objArr73 = new Object[1];
                        G(b33, b33, (byte) $$b, objArr73);
                        objE16 = com.assaabloy.mobilekeys.api.internal.e.a(keyRepeatDelay2, iIndexOf6, c12, -334464736, false, (String) objArr73[0], null);
                    }
                    ((Field) objE16).set(null, lValueOf5);
                } catch (Exception unused4) {
                    throw new RuntimeException();
                }
            }
            objArr5 = objArr71;
        } else {
            i = (g + 45) % 128;
            Object objE17 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
            if (objE17 == null) {
                int packedPositionGroup2 = ExpandableListView.getPackedPositionGroup(0L) + 1105;
                int i112 = (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 17;
                char c13 = (char) (3187 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)));
                byte b34 = (byte) 0;
                Object[] objArr74 = new Object[1];
                G(b34, b34, (byte) $$a.length, objArr74);
                objE17 = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionGroup2, i112, c13, -319111259, false, (String) objArr74[0], null);
            }
            Object[] objArr75 = (Object[]) ((Field) objE17).get(null);
            objArr5 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
            int i113 = ((int[]) objArr75[0])[0];
            int i114 = ((int[]) objArr75[1])[0];
            String str10 = (String) objArr75[2];
            int iIdentityHashCode6 = System.identityHashCode(this);
            int i115 = (-423334612) + (((~((-236394056) | iIdentityHashCode6)) | (-491319390)) * (-948)) + ((~((~iIdentityHashCode6) | (-201330758))) * (-948)) + 1252714996;
            int i116 = (i115 << 13) ^ i115;
            int i117 = i116 ^ (i116 >>> 17);
            ((int[]) objArr5[3])[0] = i117 ^ (i117 << 5);
        }
        int i118 = ((int[]) objArr5[1])[0];
        int i119 = ((int[]) objArr5[0])[0];
        if (i119 != i118) {
            throw new RuntimeException(String.valueOf(i119));
        }
        Object[] objArr76 = {new int[]{i}, new int[]{i}, str, new int[1]};
        int i120 = ((int[]) objArr5[3])[0];
        int i121 = ((int[]) objArr5[0])[0];
        int i122 = ((int[]) objArr5[1])[0];
        String str11 = (String) objArr5[2];
        int iIdentityHashCode7 = System.identityHashCode(this);
        int i123 = i120 + (-1225321568) + (((~((-929219241) | iIdentityHashCode7)) | 861946536) * 345) + (((~((-929219241) | (~iIdentityHashCode7))) | (-1063452332)) * 345) + ((~(iIdentityHashCode7 | (-861946537))) * 345);
        int i124 = (i123 << 13) ^ i123;
        int i125 = i124 ^ (i124 >>> 17);
        ((int[]) objArr76[3])[0] = i125 ^ (i125 << 5);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0026). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0022
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void G(int r5, short r6, short r7, java.lang.Object[] r8) {
        /*
            int r6 = r6 * 3
            int r6 = 4 - r6
            int r7 = 105 - r7
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.b.d.$$a
            int r5 = r5 * 2
            int r1 = r5 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L14
            r4 = r5
            r3 = r2
            goto L26
        L14:
            r3 = r2
        L15:
            byte r4 = (byte) r7
            r1[r3] = r4
            if (r3 != r5) goto L22
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            r8[r2] = r5
            return
        L22:
            int r3 = r3 + 1
            r4 = r0[r6]
        L26:
            int r7 = r7 + r4
            int r6 = r6 + 1
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.b.d.G(int, short, short, java.lang.Object[]):void");
    }

    private static void H(int[] iArr, int i2, Object[] objArr) throws Throwable {
        n nVar = new n();
        char[] cArr = new char[4];
        int i3 = 2;
        char[] cArr2 = new char[iArr.length * 2];
        int[] iArr2 = b;
        int i4 = 451735595;
        Class cls = Integer.TYPE;
        int i5 = 16;
        int i10 = 0;
        if (iArr2 != null) {
            int length = iArr2.length;
            int[] iArr3 = new int[length];
            int i11 = 0;
            while (i11 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(iArr2[i11])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(i4);
                    if (objE == null) {
                        int minimumFlingVelocity = 2217 - (ViewConfiguration.getMinimumFlingVelocity() >> 16);
                        int absoluteGravity = Gravity.getAbsoluteGravity(i10, i10) + 20;
                        char scrollBarSize = (char) (ViewConfiguration.getScrollBarSize() >> 8);
                        byte b2 = (byte) ($$f & 6);
                        byte b3 = (byte) (b2 - 2);
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(minimumFlingVelocity, absoluteGravity, scrollBarSize, -1131886286, false, $$g(b2, b3, b3), new Class[]{cls});
                    }
                    iArr3[i11] = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                    i11++;
                    $10 = ($11 + 109) % 128;
                    i4 = i4;
                    i3 = i3;
                    i5 = i5;
                    i10 = i10;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            iArr2 = iArr3;
        }
        int i12 = i3;
        int i13 = i4;
        int i14 = i5;
        int i15 = i10;
        int length2 = iArr2.length;
        int[] iArr4 = new int[length2];
        int[] iArr5 = b;
        long j2 = 0;
        if (iArr5 != null) {
            int length3 = iArr5.length;
            int[] iArr6 = new int[length3];
            int i16 = i15;
            while (i16 < length3) {
                $11 = ($10 + 21) % 128;
                Object[] objArr3 = {Integer.valueOf(iArr5[i16])};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i13);
                if (objE2 == null) {
                    int iBlue = Color.blue(i15) + 2217;
                    int packedPositionChild = ExpandableListView.getPackedPositionChild(j2) + 21;
                    int i17 = i15;
                    char cResolveOpacity = (char) Drawable.resolveOpacity(i17, i17);
                    byte b4 = (byte) ($$f & 6);
                    byte b5 = (byte) (b4 - 2);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iBlue, packedPositionChild, cResolveOpacity, -1131886286, false, $$g(b4, b5, b5), new Class[]{cls});
                }
                iArr6[i16] = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                i16++;
                j2 = j2;
                cArr = cArr;
                i15 = 0;
            }
            iArr5 = iArr6;
        }
        char[] cArr3 = cArr;
        long j3 = j2;
        System.arraycopy(iArr5, 0, iArr4, 0, length2);
        nVar.d = 0;
        $10 = ($11 + 61) % 128;
        while (true) {
            int i18 = nVar.d;
            if (i18 >= iArr.length) {
                objArr[0] = new String(cArr2, 0, i2);
                return;
            }
            $11 = ($10 + 81) % 128;
            int i19 = iArr[i18];
            char c2 = (char) (i19 >> 16);
            cArr3[0] = c2;
            char c3 = (char) i19;
            cArr3[1] = c3;
            char c4 = (char) (iArr[i18 + 1] >> 16);
            cArr3[i12] = c4;
            char c5 = (char) iArr[i18 + 1];
            cArr3[3] = c5;
            nVar.e = (c2 << 16) + c3;
            nVar.b = (c4 << 16) + c5;
            n.a(iArr4);
            int i20 = 0;
            while (i20 < i14) {
                $11 = ($10 + 29) % 128;
                int i21 = nVar.e ^ iArr4[i20];
                nVar.e = i21;
                int iD = n.d(i21);
                Object[] objArr4 = new Object[4];
                objArr4[3] = nVar;
                objArr4[i12] = nVar;
                objArr4[1] = Integer.valueOf(iD);
                objArr4[0] = nVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(92779548);
                if (objE3 == null) {
                    byte b10 = (byte) 0;
                    byte b11 = b10;
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1199 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (SystemClock.elapsedRealtimeNanos() > j3 ? 1 : (SystemClock.elapsedRealtimeNanos() == j3 ? 0 : -1)) + 17, (char) (1 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))), -1545368315, false, $$g(b10, b11, b11), new Class[]{Object.class, cls, Object.class, Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                nVar.e = nVar.b;
                nVar.b = iIntValue;
                i20++;
                i14 = 16;
            }
            int i22 = nVar.e;
            int i23 = nVar.b;
            nVar.e = i23;
            nVar.b = i22;
            i14 = 16;
            int i24 = i22 ^ iArr4[16];
            nVar.b = i24;
            int i25 = iArr4[17] ^ i23;
            nVar.e = i25;
            cArr3[0] = (char) (i25 >>> 16);
            cArr3[1] = (char) i25;
            cArr3[i12] = (char) (i24 >>> 16);
            cArr3[3] = (char) i24;
            n.a(iArr4);
            int i26 = nVar.d;
            cArr2[i26 * 2] = cArr3[0];
            cArr2[(i26 * 2) + 1] = cArr3[1];
            cArr2[(i26 * 2) + 2] = cArr3[i12];
            cArr2[(i26 * 2) + 3] = cArr3[3];
            int i27 = i12;
            Object[] objArr5 = new Object[i27];
            objArr5[1] = nVar;
            objArr5[0] = nVar;
            Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1813404730);
            if (objE4 == null) {
                int i28 = (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 1198;
                int i29 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 18;
                char cArgb = (char) Color.argb(0, 0, 0, 0);
                byte b12 = (byte) ($$f & 5);
                byte b13 = (byte) (b12 - 1);
                objE4 = com.assaabloy.mobilekeys.api.internal.e.a(i28, i29, cArgb, -898472669, false, $$g(b12, b13, b13), new Class[]{Object.class, Object.class});
            }
            ((Method) objE4).invoke(null, objArr5);
            i12 = i27;
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00df A[PHI: r7
  0x00df: PHI (r7v3 boolean) = (r7v2 boolean), (r7v12 boolean) binds: [B:31:0x00dd, B:28:0x00d7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:35:0x00fd A[Catch: all -> 0x01ea, TryCatch #0 {all -> 0x01ea, blocks: (B:11:0x004a, B:13:0x005b, B:15:0x0096, B:39:0x0141, B:41:0x015a, B:42:0x018f, B:45:0x01a3, B:47:0x01b5, B:48:0x01e0, B:33:0x00e5, B:35:0x00fd, B:36:0x012e), top: B:74:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:38:0x013e  */
    /* JADX WARN: Code duplicated, block: B:41:0x015a A[Catch: all -> 0x01ea, TryCatch #0 {all -> 0x01ea, blocks: (B:11:0x004a, B:13:0x005b, B:15:0x0096, B:39:0x0141, B:41:0x015a, B:42:0x018f, B:45:0x01a3, B:47:0x01b5, B:48:0x01e0, B:33:0x00e5, B:35:0x00fd, B:36:0x012e), top: B:74:0x004a }] */
    private static void I(boolean z, String str, int[] iArr, Object[] objArr) throws Throwable {
        int i2;
        boolean z2;
        Object objE;
        Object objE2;
        String str2 = str;
        int i3 = $10;
        int i4 = i3 + 85;
        $11 = i4 % 128;
        int i5 = 2;
        Object bytes = str2;
        if (i4 % 2 == 0) {
            throw null;
        }
        if (str2 != null) {
            $11 = (i3 + 27) % 128;
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        s sVar = new s();
        int i10 = 0;
        int i11 = iArr[0];
        int i12 = iArr[1];
        int i13 = iArr[2];
        int i14 = iArr[3];
        char[] cArr = f;
        Class cls = Integer.TYPE;
        if (cArr != null) {
            int length = cArr.length;
            char[] cArr2 = new char[length];
            int i15 = 0;
            while (i15 < length) {
                $11 = ($10 + 103) % 128;
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr[i15])};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(150973853);
                    if (objE3 == null) {
                        byte b2 = (byte) 0;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 1934, 20 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i10, i10), (char) ((Process.getThreadPriority(i10) + 20) >> 6), -1365535612, false, $$g((byte) 54, b2, b2), new Class[]{cls});
                    }
                    cArr2[i15] = ((Character) ((Method) objE3).invoke(null, objArr2)).charValue();
                    i15++;
                    bArr = bArr;
                    i10 = 0;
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
        byte[] bArr2 = bArr;
        char[] cArr3 = new char[i12];
        System.arraycopy(cArr, i11, cArr3, 0, i12);
        if (bArr2 != null) {
            char[] cArr4 = new char[i12];
            sVar.e = 0;
            char c2 = 0;
            while (true) {
                int i16 = sVar.e;
                if (i16 >= i12) {
                    break;
                }
                int i17 = $10 + 121;
                $11 = i17 % 128;
                if (i17 % 2 == 0) {
                    z2 = true;
                    if (bArr2[i16] == 1) {
                        char c3 = cArr3[i16];
                        boolean z3 = z2;
                        Object[] objArr3 = new Object[i5];
                        objArr3[z3 ? 1 : 0] = Integer.valueOf(c2);
                        objArr3[0] = Integer.valueOf(c3);
                        objE = com.assaabloy.mobilekeys.api.internal.e.e(-755456832);
                        if (objE == null) {
                            byte b3 = (byte) 0;
                            objE = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 1658, 19 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0), (char) View.MeasureSpec.getSize(0), 1956421081, false, $$g((byte) ($$c[0] + 1), b3, b3), new Class[]{cls, cls});
                        }
                        cArr4[i16] = ((Character) ((Method) objE).invoke(null, objArr3)).charValue();
                    } else {
                        Object[] objArr4 = {Integer.valueOf(cArr3[i16]), Integer.valueOf(c2)};
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.e(511204739);
                        if (objE2 == null) {
                            byte b4 = (byte) 0;
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1622 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), 18 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 1), -1206098790, false, $$g($$c[0], b4, b4), new Class[]{cls, cls});
                        }
                        cArr4[i16] = ((Character) ((Method) objE2).invoke(null, objArr4)).charValue();
                    }
                } else {
                    z2 = true;
                    if (bArr2[i16] == 1) {
                        char c4 = cArr3[i16];
                        boolean z4 = z2;
                        Object[] objArr5 = new Object[i5];
                        objArr5[z4 ? 1 : 0] = Integer.valueOf(c2);
                        objArr5[0] = Integer.valueOf(c4);
                        objE = com.assaabloy.mobilekeys.api.internal.e.e(-755456832);
                        if (objE == null) {
                            byte b5 = (byte) 0;
                            objE = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 1658, 19 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0), (char) View.MeasureSpec.getSize(0), 1956421081, false, $$g((byte) ($$c[0] + 1), b5, b5), new Class[]{cls, cls});
                        }
                        cArr4[i16] = ((Character) ((Method) objE).invoke(null, objArr5)).charValue();
                    } else {
                        Object[] objArr6 = {Integer.valueOf(cArr3[i16]), Integer.valueOf(c2)};
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.e(511204739);
                        if (objE2 == null) {
                            byte b10 = (byte) 0;
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1622 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), 18 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 1), -1206098790, false, $$g($$c[0], b10, b10), new Class[]{cls, cls});
                        }
                        cArr4[i16] = ((Character) ((Method) objE2).invoke(null, objArr6)).charValue();
                    }
                }
                c2 = cArr4[sVar.e];
                Object[] objArr7 = {sVar, sVar};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-258857249);
                if (objE4 == null) {
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(421 - (ViewConfiguration.getKeyRepeatDelay() >> 16), 55 - (ViewConfiguration.getWindowTouchSlop() >> 8), (char) (ViewConfiguration.getTapTimeout() >> 16), 1458970566, false, "w", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr7);
                i5 = 2;
            }
            cArr3 = cArr4;
        }
        if (i14 > 0) {
            $10 = ($11 + 119) % 128;
            char[] cArr5 = new char[i12];
            i2 = 0;
            System.arraycopy(cArr3, 0, cArr5, 0, i12);
            int i18 = i12 - i14;
            System.arraycopy(cArr5, 0, cArr3, i18, i14);
            System.arraycopy(cArr5, i14, cArr3, 0, i18);
        } else {
            i2 = 0;
        }
        if (z) {
            char[] cArr6 = new char[i12];
            sVar.e = i2;
            $11 = ($10 + 113) % 128;
            while (true) {
                int i19 = sVar.e;
                if (i19 >= i12) {
                    break;
                }
                $11 = ($10 + 55) % 128;
                cArr6[i19] = cArr3[(i12 - i19) - 1];
                sVar.e = i19 + 1;
            }
            cArr3 = cArr6;
        }
        if (i13 > 0) {
            sVar.e = 0;
            while (true) {
                int i20 = sVar.e;
                if (i20 >= i12) {
                    break;
                }
                $11 = ($10 + 5) % 128;
                cArr3[i20] = (char) (cArr3[i20] - iArr[2]);
                sVar.e = i20 + 1;
            }
        }
        objArr[0] = new String(cArr3);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x002b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0022
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void J(byte r6, short r7, int r8, java.lang.Object[] r9) {
        /*
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.b.d.$$d
            int r6 = r6 + 97
            int r7 = 161 - r7
            int r1 = 57 - r8
            byte[] r1 = new byte[r1]
            int r8 = 56 - r8
            r2 = 0
            if (r0 != 0) goto L14
            r6 = r8
            r3 = r0
            r4 = r2
            r0 = r7
            goto L2b
        L14:
            r3 = r2
        L15:
            byte r4 = (byte) r6
            r1[r3] = r4
            if (r3 != r8) goto L22
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L22:
            r4 = r0[r7]
            int r3 = r3 + 1
            r5 = r0
            r0 = r7
            r7 = r4
            r4 = r3
            r3 = r5
        L2b:
            int r7 = -r7
            int r6 = r6 + r7
            int r6 = r6 + (-3)
            int r7 = r0 + 1
            r0 = r3
            r3 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.b.d.J(byte, short, int, java.lang.Object[]):void");
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0149  */
    /* JADX WARN: Code duplicated, block: B:39:0x014a  */
    private static void K(String str, int i2, boolean z, int i3, int i4, Object[] objArr) throws Throwable {
        int i5;
        Throwable cause;
        char[] charArray = str != null ? str.toCharArray() : str;
        m mVar = new m();
        char[] cArr = new char[i2];
        int i10 = 0;
        mVar.d = 0;
        while (true) {
            int i11 = mVar.d;
            if (i11 >= i2) {
                break;
            }
            char c2 = charArray[i11];
            mVar.e = c2;
            char c3 = (char) (i4 + c2);
            cArr[i11] = c3;
            try {
                Object[] objArr2 = new Object[2];
                objArr2[1] = Integer.valueOf(j);
                objArr2[i10] = Integer.valueOf(c3);
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1799938123);
                if (objE == null) {
                    int gidForName = 1273 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING);
                    int iIndexOf = 19 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i10);
                    char c4 = (char) (TypedValue.complexToFloat(i10) > 0.0f ? 1 : (TypedValue.complexToFloat(i10) == 0.0f ? 0 : -1));
                    byte b2 = (byte) i10;
                    String str$$g = $$g((byte) 36, b2, b2);
                    Class cls = Integer.TYPE;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(gidForName, iIndexOf, c4, 852698796, false, str$$g, new Class[]{cls, cls});
                }
                cArr[i11] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = new Object[2];
                objArr3[1] = mVar;
                objArr3[i10] = mVar;
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                if (objE2 == null) {
                    byte b3 = (byte) i10;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1160 - ImageFormat.getBitsPerPixel(i10), 19 - (ViewConfiguration.getEdgeSlop() >> 16), (char) ((ViewConfiguration.getScrollBarSize() >> 8) + 4786), -1425669691, false, $$g((byte) 38, b3, b3), new Class[]{Object.class, Object.class});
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
        if (i3 > 0) {
            mVar.c = i3;
            char[] cArr2 = new char[i2];
            i5 = 0;
            System.arraycopy(cArr, 0, cArr2, 0, i2);
            int i12 = mVar.c;
            System.arraycopy(cArr2, 0, cArr, i2 - i12, i12);
            int i13 = mVar.c;
            System.arraycopy(cArr2, i13, cArr, 0, i2 - i13);
        } else {
            i5 = 0;
        }
        if (z) {
            char[] cArr3 = new char[i2];
            mVar.d = i5;
            while (true) {
                int i14 = mVar.d;
                if (i14 >= i2) {
                    break;
                }
                cArr3[i14] = cArr[(i2 - i14) - 1];
                Object[] objArr4 = {mVar, mVar};
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                if (objE3 == null) {
                    byte b4 = (byte) 0;
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1161 - (ViewConfiguration.getTapTimeout() >> 16), TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 19, (char) (((Process.getThreadPriority(0) + 20) >> 6) + 4786), -1425669691, false, $$g((byte) 38, b4, b4), new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
            }
            cArr = cArr3;
        }
        objArr[0] = new String(cArr);
    }

    public static /* synthetic */ Object e(Object[] objArr, int i2, int i3, int i4, int i5, int i10, int i11) throws Throwable {
        long j2;
        Object obj;
        int i12 = ~(i11 | i10 | i5);
        int i13 = ~i10;
        int i14 = (~(i13 | i5)) | (~((~i5) | i11));
        int i15 = (~(i5 | (~i11))) | i13;
        int i16 = i11 + i10 + i3 + ((-2044576983) * i2) + (1743660113 * i4);
        int i17 = i16 * i16;
        int i18 = ((i11 * 2048727874) - 782056376) + (i10 * 2048728756) + (i12 * (-441)) + (i14 * (-441)) + (i15 * 441) + (2048728315 * i3) + (2142076211 * i2) + ((-1448904853) * i4) + (i17 * 1885470720);
        switch (((1047202342 * i11) - 713031680) + (164951516 * i10) + (i12 * 441125413) + (441125413 * i14) + ((-441125413) * i15) + (606076928 * i3) + (689963008 * i2) + ((-299892736) * i4) + ((-1081737216) * i17) + (i18 * i18 * (-1618345984))) {
            case 1:
                return d(objArr);
            case 2:
                d dVar = (d) objArr[0];
                g = (i + 47) % 128;
                boolean zIsComponentEnabled = AndroidComponentUtil.isComponentEnabled(dVar.a, HceService.class);
                i = (g + 81) % 128;
                return Boolean.valueOf(zIsComponentEnabled);
            case 3:
                i = (g + 47) % 128;
                com.assaabloy.mobilekeys.api.internal.statistics.h hVarC = ((com.assaabloy.mobilekeys.api.internal.j) MobileKeysApi.getInstance().getMobileKeys()).c();
                i = (g + 43) % 128;
                return hVarC;
            case 4:
                return a(objArr);
            case 5:
                return c(objArr);
            case 6:
                d dVar2 = (d) objArr[0];
                int i19 = i + 91;
                g = i19 % 128;
                if (i19 % 2 != 0) {
                    SharedPreferences sharedPreferences = (SharedPreferences) e(new Object[]{dVar2}, (int) Process.getStartUptimeMillis(), (int) Runtime.getRuntime().maxMemory(), Process.myPid(), new Random().nextInt(561197611), 1107515049, -1107515045);
                    Object[] objArr2 = new Object[1];
                    H(new int[]{1859736635, 1967380013, 2024480013, -1147468001}, 7 % View.MeasureSpec.makeMeasureSpec(0, 0), objArr2);
                    j2 = sharedPreferences.getLong(((String) objArr2[0]).intern(), -1L);
                } else {
                    SharedPreferences sharedPreferences2 = (SharedPreferences) e(new Object[]{dVar2}, (int) Process.getStartUptimeMillis(), (int) Runtime.getRuntime().maxMemory(), Process.myPid(), new Random().nextInt(561197611), 1107515049, -1107515045);
                    Object[] objArr3 = new Object[1];
                    H(new int[]{1859736635, 1967380013, 2024480013, -1147468001}, 8 - View.MeasureSpec.makeMeasureSpec(0, 0), objArr3);
                    j2 = sharedPreferences2.getLong(((String) objArr3[0]).intern(), -1L);
                }
                return Long.valueOf(j2);
            case 7:
                d dVar3 = (d) objArr[0];
                int i20 = g + 117;
                i = i20 % 128;
                int i21 = i20 % 2;
                SharedPreferences sharedPreferencesZ = dVar3.z();
                if (i21 == 0) {
                    Object[] objArr4 = new Object[1];
                    H(new int[]{65306737, 1507096683, 1978304089, 427455774, 1943767612, 40923469}, 66 >> TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '3'), objArr4);
                    obj = objArr4[0];
                } else {
                    Object[] objArr5 = new Object[1];
                    H(new int[]{65306737, 1507096683, 1978304089, 427455774, 1943767612, 40923469}, 11 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'), objArr5);
                    obj = objArr5[0];
                }
                String string = sharedPreferencesZ.getString(((String) obj).intern(), null);
                i = (g + 35) % 128;
                return string;
            default:
                d dVar4 = (d) objArr[0];
                i = (g + 115) % 128;
                SharedPreferences sharedPreferences3 = (SharedPreferences) e(new Object[]{dVar4}, (int) Process.getStartUptimeMillis(), (int) Runtime.getRuntime().maxMemory(), Process.myPid(), new Random().nextInt(561197611), 1107515049, -1107515045);
                Object[] objArr6 = new Object[1];
                H(new int[]{928511280, 613445940, 2022665303, 804602809, -593073579, 519095835, -1883070912, -551173518}, 15 - View.combineMeasuredStates(0, 0), objArr6);
                boolean z = sharedPreferences3.getBoolean(((String) objArr6[0]).intern(), false);
                i = (g + 5) % 128;
                return Boolean.valueOf(z);
        }
    }

    static void init$0() {
        $$a = new byte[]{70, 124, 70, 66};
        $$b = 7;
    }

    static void init$1() {
        $$d = new byte[]{111, -13, -89, -32, -15, -1, 60, -54, -21, -3, 15, -3, -4, -13, -6, -13, 72, -72, 11, -13, -7, 66, -56, 50, -63, 57, -69, -15, -1, 60, -54, -21, -3, 15, -3, -4, -13, -6, -13, 72, -66, -5, 10, -10, -6, 4, -9, 3, -23, 3, 66, -54, -18, 4, 56, -62, -8, -9, 12, -16, 1, 10, -14, 59, -57, 51, -63, -15, -1, 60, -54, -21, -3, 15, -3, -4, -13, -6, -13, 72, -66, -5, 10, -10, -6, 4, -9, 3, -23, 3, 66, -54, -18, 4, 56, SeosApduFactory.INS_FS_OPS, -44, 7, -15, -2, 3, -8, -9, 30, -21, -18, -4, 2, 42, -47, -2, 5, -6, -1, -17, 0, 14, -22, 8, -9, -2, SeosApduFactory.INS_GEN_ASYMMETRIC_KEY_PAIR, -17, -15, -1, 60, -54, -21, -3, 15, -3, -4, -13, -6, -13, 72, -66, -5, 10, -10, -6, 4, -9, 3, -23, 3, 66, -54, -18, 4, 56, -62, -8, -9, 12, -16, 1, 10, -14, 59, -67};
        $$e = 220;
    }

    static void init$2() {
        $$c = new byte[]{51, -105, -29, -17};
        $$f = 235;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private SharedPreferences z() throws Throwable {
        if (this.d == null) {
            int i2 = i + 23;
            g = i2 % 128;
            try {
                if (i2 % 2 != 0) {
                    this.d = A();
                    throw null;
                }
                this.d = A();
            } catch (IOException | GeneralSecurityException e) {
                int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
                com.assaabloy.mobilekeys.api.internal.statistics.h hVar = (com.assaabloy.mobilekeys.api.internal.statistics.h) e(new Object[0], (int) SystemClock.uptimeMillis(), (int) Thread.currentThread().getId(), Process.myUid(), iElapsedRealtime, 1563369085, -1563369082);
                Log4KeysLogger log4KeysLogger = c;
                Object[] objArr = new Object[1];
                H(new int[]{-299682732, 1237616558, 1194314237, -1385643962, -715304574, -1872880296, -1496195149, -193051711, 1376898063, 297799731, 1907404587, -979195025, 2089077710, 1188110558, -934044654, -815169148, -1004632287, -1884510335, -548513612, 727875465, 1701761931, -194108089, 2072785365, -1037459409, 2090874674, 365780502, -1080905344, 1839930950, 1672857272, -1515775326, -593136177, 1713133144}, 64 - Color.green(0), objArr);
                log4KeysLogger.error(((String) objArr[0]).intern(), (Throwable) e);
                if (hVar != null) {
                    hVar.c(new com.assaabloy.mobilekeys.api.internal.statistics.e(e, com.assaabloy.mobilekeys.api.internal.statistics.e.d.b, null));
                }
                int iNextInt = new Random().nextInt(561197611);
                this.d = (SharedPreferences) e(new Object[]{this}, (int) Process.getStartUptimeMillis(), (int) Runtime.getRuntime().maxMemory(), Process.myPid(), iNextInt, 1107515049, -1107515045);
            }
        }
        SharedPreferences sharedPreferences = this.d;
        int i3 = i + 43;
        g = i3 % 128;
        if (i3 % 2 == 0) {
            return sharedPreferences;
        }
        throw null;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.b.a
    public final String a() throws Throwable {
        PackageInfo packageInfo;
        int i2 = g + 43;
        i = i2 % 128;
        try {
            if (i2 % 2 == 0) {
                PackageManager packageManager = this.a.getPackageManager();
                Object[] objArr = new Object[1];
                I(false, "\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000", new int[]{47, 37, 0, 0}, objArr);
                packageInfo = packageManager.getPackageInfo(((String) objArr[0]).intern(), 1);
            } else {
                PackageManager packageManager2 = this.a.getPackageManager();
                Object[] objArr2 = new Object[1];
                I(false, "\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000", new int[]{47, 37, 0, 0}, objArr2);
                packageInfo = packageManager2.getPackageInfo(((String) objArr2[0]).intern(), 0);
            }
            return packageInfo.versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            Object[] objArr3 = new Object[1];
            H(new int[]{-611151143, -1008572022, 1297186196, -963102954}, 6 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0), objArr3);
            return ((String) objArr3[0]).intern();
        }
    }

    @Override // com.assaabloy.mobilekeys.api.internal.b.a
    public final String b() throws Throwable {
        Object obj;
        int i2 = i + 33;
        g = i2 % 128;
        if (i2 % 2 != 0) {
            Object[] objArr = new Object[1];
            H(new int[]{-882908595, -478838128, -19516276, -240654506}, Gravity.getAbsoluteGravity(0, 0) * 64, objArr);
            obj = objArr[0];
        } else {
            Object[] objArr2 = new Object[1];
            H(new int[]{-882908595, -478838128, -19516276, -240654506}, 8 - Gravity.getAbsoluteGravity(0, 0), objArr2);
            obj = objArr2[0];
        }
        String strIntern = ((String) obj).intern();
        i = (g + 43) % 128;
        return strIntern;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.b.a
    public final boolean c() throws Throwable {
        Object obj;
        int i2 = i + 3;
        g = i2 % 128;
        int i3 = i2 % 2;
        PackageManager packageManager = this.a.getPackageManager();
        if (i3 != 0) {
            Object[] objArr = new Object[1];
            I(false, "\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000", new int[]{23, 24, 0, 1}, objArr);
            obj = objArr[0];
        } else {
            Object[] objArr2 = new Object[1];
            I(true, "\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000", new int[]{23, 24, 0, 1}, objArr2);
            obj = objArr2[0];
        }
        return packageManager.hasSystemFeature(((String) obj).intern());
    }

    @Override // com.assaabloy.mobilekeys.api.internal.b.a
    public final boolean d() {
        int i2 = i + 79;
        g = i2 % 128;
        int i3 = i2 % 2;
        Context context = this.a;
        if (i3 != 0) {
            BleSupportHelper.supportsBle(context);
            throw null;
        }
        boolean zSupportsBle = BleSupportHelper.supportsBle(context);
        int i4 = g + 113;
        i = i4 % 128;
        if (i4 % 2 != 0) {
            return zSupportsBle;
        }
        throw null;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.b.a
    public final String f() {
        String str = Build.MANUFACTURER;
        int i2 = g + 75;
        int i3 = i2 % 128;
        i = i3;
        if (i2 % 2 == 0) {
            int i4 = 5 / 0;
        }
        int i5 = i3 + 11;
        g = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0054  */
    /* JADX WARN: Code duplicated, block: B:9:0x004a A[PHI: r6
  0x004a: PHI (r6v4 android.telephony.TelephonyManager) = (r6v3 android.telephony.TelephonyManager), (r6v13 android.telephony.TelephonyManager) binds: [B:8:0x0048, B:5:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.assaabloy.mobilekeys.api.internal.b.a
    public final String g() throws Throwable {
        TelephonyManager telephonyManager;
        int i2 = g + 49;
        i = i2 % 128;
        if (i2 % 2 == 0) {
            Context context = this.a;
            Object[] objArr = new Object[1];
            I(false, "\u0000\u0000\u0001\u0001\u0001", new int[]{84, 5, 0, 0}, objArr);
            telephonyManager = (TelephonyManager) context.getSystemService(((String) objArr[0]).intern());
            if (telephonyManager != null) {
                if (!telephonyManager.getSimOperatorName().isEmpty()) {
                    return telephonyManager.getSimOperatorName();
                }
            }
        } else {
            Context context2 = this.a;
            Object[] objArr2 = new Object[1];
            I(false, "\u0000\u0000\u0001\u0001\u0001", new int[]{84, 5, 0, 0}, objArr2);
            telephonyManager = (TelephonyManager) context2.getSystemService(((String) objArr2[0]).intern());
            if (telephonyManager != null) {
                if (!telephonyManager.getSimOperatorName().isEmpty()) {
                    return telephonyManager.getSimOperatorName();
                }
            }
        }
        Object[] objArr3 = new Object[1];
        H(new int[]{-611151143, -1008572022, 1297186196, -963102954}, 7 - (ViewConfiguration.getFadingEdgeLength() >> 16), objArr3);
        String strIntern = ((String) objArr3[0]).intern();
        g = (i + 75) % 128;
        return strIntern;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.b.a
    public final String h() {
        int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
        return (String) e(new Object[]{this}, (int) Runtime.getRuntime().maxMemory(), Process.myTid(), Thread.currentThread().getPriority(), startElapsedRealtime, 1420846663, -1420846658);
    }

    @Override // com.assaabloy.mobilekeys.api.internal.b.a
    public final long i() {
        int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
        return ((Long) e(new Object[]{this}, (int) Runtime.getRuntime().freeMemory(), Process.myUid(), new Random().nextInt(), startElapsedRealtime, -695577071, 695577077)).longValue();
    }

    @Override // com.assaabloy.mobilekeys.api.internal.b.a
    public final String j() throws Throwable {
        g = (i + 113) % 128;
        int iNextInt = new Random().nextInt(561197611);
        SharedPreferences sharedPreferences = (SharedPreferences) e(new Object[]{this}, (int) Process.getStartUptimeMillis(), (int) Runtime.getRuntime().maxMemory(), Process.myPid(), iNextInt, 1107515049, -1107515045);
        Object[] objArr = new Object[1];
        H(new int[]{1859736635, 1967380013, 2024480013, -1147468001, -2122484235, 609298987, 919403624, 1672559808}, ImageFormat.getBitsPerPixel(0) + 16, objArr);
        String string = sharedPreferences.getString(((String) objArr[0]).intern(), null);
        i = (g + 55) % 128;
        return string;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.b.a
    public final boolean k() {
        i = (g + 37) % 128;
        boolean z = j.b;
        int i2 = i + 25;
        g = i2 % 128;
        if (i2 % 2 == 0) {
            return z;
        }
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:32:0x0340  */
    /* JADX WARN: Code duplicated, block: B:37:0x0413  */
    /* JADX WARN: Code duplicated, block: B:40:0x041f A[Catch: all -> 0x04ab, TryCatch #1 {all -> 0x04ab, blocks: (B:38:0x0416, B:40:0x041f, B:41:0x0448, B:43:0x0457, B:44:0x048e, B:15:0x01c4, B:17:0x01d5, B:18:0x0200), top: B:61:0x01c4 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x0457 A[Catch: all -> 0x04ab, TryCatch #1 {all -> 0x04ab, blocks: (B:38:0x0416, B:40:0x041f, B:41:0x0448, B:43:0x0457, B:44:0x048e, B:15:0x01c4, B:17:0x01d5, B:18:0x0200), top: B:61:0x01c4 }] */
    /* JADX WARN: Code duplicated, block: B:65:? A[RETURN, SYNTHETIC] */
    @Override // com.assaabloy.mobilekeys.api.internal.b.a
    public final void l() throws Throwable {
        int i2;
        int iIntValue;
        Object[] objArrE$25af4475;
        Object[] objArr;
        int i3;
        int i4;
        Object objE;
        Object objE2;
        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1893549489);
        if (objE3 == null) {
            int i5 = 1425 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1));
            int i10 = (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 18;
            char threadPriority = (char) (50044 - ((Process.getThreadPriority(0) + 20) >> 6));
            byte b2 = (byte) 0;
            Object[] objArr2 = new Object[1];
            G(b2, b2, (byte) $$a.length, objArr2);
            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(i5, i10, threadPriority, -692487000, false, (String) objArr2[0], null);
        }
        long j2 = ((Field) objE3).getLong(null);
        int i11 = 2;
        try {
            try {
                if (j2 != -1) {
                    g = (i + 73) % 128;
                    long j3 = j2 + 2048;
                    i2 = 1890778926;
                    Object[] objArr3 = new Object[1];
                    H(new int[]{1472095281, -92182931, -244737053, -979808001, 1851751003, 212432257, 18778866, 1219741453, 664769425, 1965052730, 1864275476, 1640002668}, 21 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING), objArr3);
                    Class<?> cls = Class.forName(((String) objArr3[0]).intern());
                    Object[] objArr4 = new Object[1];
                    I(false, "\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0000", new int[]{0, 15, 0, 0}, objArr4);
                    if (j3 >= ((Long) cls.getDeclaredMethod(((String) objArr4[0]).intern(), null).invoke(null, null)).longValue()) {
                        i = (g + 43) % 128;
                        Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1890778926);
                        if (objE4 == null) {
                            int longPressTimeout = (ViewConfiguration.getLongPressTimeout() >> 16) + 1424;
                            int iMyPid = (Process.myPid() >> 22) + 19;
                            char cAlpha = (char) (Color.alpha(0) + 50044);
                            byte b3 = (byte) 0;
                            Object[] objArr5 = new Object[1];
                            G(b3, b3, (byte) $$b, objArr5);
                            objE4 = com.assaabloy.mobilekeys.api.internal.e.a(longPressTimeout, iMyPid, cAlpha, -690567625, false, (String) objArr5[0], null);
                        }
                        Object[] objArr6 = (Object[]) ((Field) objE4).get(null);
                        int i12 = ((int[]) objArr6[2])[0];
                        objArr = new Object[]{new int[1], new int[]{((int[]) objArr6[1])[0]}, new int[]{i12}, (String) objArr6[3]};
                        int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
                        int i13 = ~iFreeMemory;
                        int i14 = (-317547988) + (((~((-644837281) | i13)) | 2580768) * 98) + (((~(i13 | (-643337943))) | (-644837281) | (~(643337942 | iFreeMemory))) * (-49)) + (((~(iFreeMemory | (-644837281))) | (-645918711)) * 49) + 595686141;
                        int i15 = (i14 << 13) ^ i14;
                        int i16 = i15 ^ (i15 >>> 17);
                        ((int[]) objArr[0])[0] = i16 ^ (i16 << 5);
                        i11 = 2;
                    }
                    i3 = ((int[]) objArr[1])[0];
                    i4 = ((int[]) objArr[i11])[0];
                    if (i4 == i3) {
                        Object[] objArr7 = new Object[4];
                        objArr7[0] = new int[1];
                        objArr7[1] = new int[]{i};
                        objArr7[i11] = new int[]{i};
                        int i17 = ((int[]) objArr[0])[0];
                        int i18 = ((int[]) objArr[i11])[0];
                        int i19 = ((int[]) objArr[1])[0];
                        objArr7[3] = (String) objArr[3];
                        int iIdentityHashCode = System.identityHashCode(this);
                        int i20 = ~iIdentityHashCode;
                        int i21 = i17 + 1605258277 + (((~((-346962119) | i20)) | (~(iIdentityHashCode | 941213104))) * 333) + (((~(iIdentityHashCode | (-346962119))) | (~(i20 | 941213104))) * 333);
                        int i22 = (i21 << 13) ^ i21;
                        int i23 = i22 ^ (i22 >>> 17);
                        ((int[]) objArr7[0])[0] = i23 ^ (i23 << 5);
                    } else {
                        new ArrayList().add((String) objArr[3]);
                        long j4 = ((long) (i3 ^ i4)) ^ (-4015072141404798976L);
                        try {
                            Object[] objArr8 = new Object[i11];
                            objArr8[1] = -934831829L;
                            objArr8[0] = Long.valueOf(j4);
                            byte[] bArr = $$d;
                            Object[] objArr9 = new Object[1];
                            J(bArr[107], (short) 157, (byte) 33, objArr9);
                            Class<?> cls2 = Class.forName((String) objArr9[0]);
                            Object[] objArr10 = new Object[1];
                            J(bArr[47], (short) 134, bArr[54], objArr10);
                            String str = (String) objArr10[0];
                            Class cls3 = Long.TYPE;
                            cls2.getMethod(str, cls3, cls3).invoke(null, objArr8);
                            int i24 = ((int[]) objArr[0])[0];
                            int i25 = ((int[]) objArr[2])[0];
                            Object[] objArr11 = {new int[1], new int[]{((int[]) objArr[1])[0]}, new int[]{i25}, (String) objArr[3]};
                            int iActiveCount = Thread.activeCount();
                            int i26 = i24 + (-1061399126) + (((~iActiveCount) | (-137885799)) * 1444) + (((~(iActiveCount | 577733452)) | (~(710441770 | iActiveCount)) | (-713030511)) * (-1444)) + 769298348;
                            int i27 = (i26 << 13) ^ i26;
                            int i28 = i27 ^ (i27 >>> 17);
                            ((int[]) objArr11[0])[0] = i28 ^ (i28 << 5);
                            i = (g + 29) % 128;
                        } catch (Throwable th2) {
                            Throwable cause = th2.getCause();
                            if (cause == null) {
                                throw th2;
                            }
                            throw cause;
                        }
                    }
                    if (j.b) {
                        return;
                    }
                    objE = com.assaabloy.mobilekeys.api.internal.e.e(65169897);
                    if (objE == null) {
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(Color.rgb(0, 0, 0) + 16777352, (-16777170) - Color.rgb(0, 0, 0), (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 57293), -1517924112, false, null, new Class[0]);
                    }
                    Object objNewInstance = ((Constructor) objE).newInstance(null);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.e(43351502);
                    if (objE2 == null) {
                        int i29 = 137 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1));
                        int defaultSize = View.getDefaultSize(0, 0) + 46;
                        char c2 = (char) (57293 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)));
                        byte[] bArr2 = $$d;
                        byte b4 = bArr2[115];
                        Object[] objArr12 = new Object[1];
                        J(b4, (short) (b4 | 134), bArr2[54], objArr12);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(i29, defaultSize, c2, -1527692073, false, (String) objArr12[0], new Class[0]);
                    }
                    ((Method) objE2).invoke(objNewInstance, null);
                    g = (i + 95) % 128;
                    return;
                }
                i2 = 1890778926;
                Object[] objArr13 = new Object[1];
                H(new int[]{1472095281, -92182931, -244737053, -979808001, 1851751003, 212432257, 18778866, 1219741453, 664769425, 1965052730, 1864275476, 1640002668}, 22 - View.resolveSizeAndState(0, 0, 0), objArr13);
                Class<?> cls4 = Class.forName(((String) objArr13[0]).intern());
                Object[] objArr14 = new Object[1];
                I(false, "\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0000", new int[]{0, 15, 0, 0}, objArr14);
                Long lValueOf = Long.valueOf(((Long) cls4.getDeclaredMethod(((String) objArr14[0]).intern(), null).invoke(null, null)).longValue());
                Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1893549489);
                if (objE5 == null) {
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0) + 1424;
                    int iLastIndexOf = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 20;
                    char c3 = (char) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 50043);
                    byte b5 = (byte) 0;
                    Object[] objArr15 = new Object[1];
                    G(b5, b5, (byte) $$a.length, objArr15);
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(iMakeMeasureSpec, iLastIndexOf, c3, -692487000, false, (String) objArr15[0], null);
                }
                ((Field) objE5).set(null, lValueOf);
                objArr = objArrE$25af4475;
                i3 = ((int[]) objArr[1])[0];
                i4 = ((int[]) objArr[i11])[0];
                if (i4 == i3) {
                    Object[] objArr16 = new Object[4];
                    objArr16[0] = new int[1];
                    objArr16[1] = new int[]{i19};
                    objArr16[i11] = new int[]{i18};
                    int i110 = ((int[]) objArr[0])[0];
                    int i111 = ((int[]) objArr[i11])[0];
                    int i112 = ((int[]) objArr[1])[0];
                    objArr16[3] = (String) objArr[3];
                    int iIdentityHashCode2 = System.identityHashCode(this);
                    int i210 = ~iIdentityHashCode2;
                    int i211 = i110 + 1605258277 + (((~((-346962119) | i210)) | (~(iIdentityHashCode2 | 941213104))) * 333) + (((~(iIdentityHashCode2 | (-346962119))) | (~(i210 | 941213104))) * 333);
                    int i212 = (i211 << 13) ^ i211;
                    int i213 = i212 ^ (i212 >>> 17);
                    ((int[]) objArr16[0])[0] = i213 ^ (i213 << 5);
                } else {
                    new ArrayList().add((String) objArr[3]);
                    long j5 = ((long) (i3 ^ i4)) ^ (-4015072141404798976L);
                    Object[] objArr17 = new Object[i11];
                    objArr17[1] = -934831829L;
                    objArr17[0] = Long.valueOf(j5);
                    byte[] bArr3 = $$d;
                    Object[] objArr18 = new Object[1];
                    J(bArr3[107], (short) 157, (byte) 33, objArr18);
                    Class<?> cls5 = Class.forName((String) objArr18[0]);
                    Object[] objArr19 = new Object[1];
                    J(bArr3[47], (short) 134, bArr3[54], objArr19);
                    String str2 = (String) objArr19[0];
                    Class cls6 = Long.TYPE;
                    cls5.getMethod(str2, cls6, cls6).invoke(null, objArr17);
                    int i214 = ((int[]) objArr[0])[0];
                    int i215 = ((int[]) objArr[2])[0];
                    Object[] objArr110 = {new int[1], new int[]{((int[]) objArr[1])[0]}, new int[]{i215}, (String) objArr[3]};
                    int iActiveCount2 = Thread.activeCount();
                    int i216 = i214 + (-1061399126) + (((~iActiveCount2) | (-137885799)) * 1444) + (((~(iActiveCount2 | 577733452)) | (~(710441770 | iActiveCount2)) | (-713030511)) * (-1444)) + 769298348;
                    int i217 = (i216 << 13) ^ i216;
                    int i218 = i217 ^ (i217 >>> 17);
                    ((int[]) objArr110[0])[0] = i218 ^ (i218 << 5);
                    i = (g + 29) % 128;
                }
                if (j.b) {
                    objE = com.assaabloy.mobilekeys.api.internal.e.e(65169897);
                    if (objE == null) {
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(Color.rgb(0, 0, 0) + 16777352, (-16777170) - Color.rgb(0, 0, 0), (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 57293), -1517924112, false, null, new Class[0]);
                    }
                    Object objNewInstance2 = ((Constructor) objE).newInstance(null);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.e(43351502);
                    if (objE2 == null) {
                        int i219 = 137 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1));
                        int defaultSize2 = View.getDefaultSize(0, 0) + 46;
                        char c4 = (char) (57293 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)));
                        byte[] bArr4 = $$d;
                        byte b10 = bArr4[115];
                        Object[] objArr111 = new Object[1];
                        J(b10, (short) (b10 | 134), bArr4[54], objArr111);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(i219, defaultSize2, c4, -1527692073, false, (String) objArr111[0], new Class[0]);
                    }
                    ((Method) objE2).invoke(objNewInstance2, null);
                    g = (i + 95) % 128;
                    return;
                }
                return;
            } catch (Exception unused) {
                throw new RuntimeException();
            }
            Object[] objArr20 = {90105753};
            Object objE6 = com.assaabloy.mobilekeys.api.internal.e.e(-1270010532);
            if (objE6 == null) {
                objE6 = com.assaabloy.mobilekeys.api.internal.e.a(KeyEvent.getDeadChar(0, 0) + 1405, 20 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), (char) (30784 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)), 304682053, false, null, new Class[]{Integer.TYPE});
            }
            objArrE$25af4475 = com.assaabloy.mobilekeys.api.analytics.c.d.b.e.e$25af4475(iIntValue, ((Constructor) objE6).newInstance(objArr20));
            Object objE7 = com.assaabloy.mobilekeys.api.internal.e.e(i2);
            if (objE7 == null) {
                int iLastIndexOf2 = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 1425;
                int edgeSlop = (ViewConfiguration.getEdgeSlop() >> 16) + 19;
                char cMakeMeasureSpec = (char) (50044 - View.MeasureSpec.makeMeasureSpec(0, 0));
                byte b11 = (byte) 0;
                Object[] objArr21 = new Object[1];
                G(b11, b11, (byte) $$b, objArr21);
                objE7 = com.assaabloy.mobilekeys.api.internal.e.a(iLastIndexOf2, edgeSlop, cMakeMeasureSpec, -690567625, false, (String) objArr21[0], null);
            }
            ((Field) objE7).set(null, objArrE$25af4475);
        } catch (Throwable th3) {
            Throwable cause2 = th3.getCause();
            if (cause2 == null) {
                throw th3;
            }
            throw cause2;
        }
        Object[] objArr22 = new Object[1];
        H(new int[]{-1702340065, -292783811, -214053608, 1118615850, -648993760, -996537073, -1482070740, 1787788431}, (ViewConfiguration.getPressedStateDuration() >> 16) + 16, objArr22);
        Class<?> cls7 = Class.forName(((String) objArr22[0]).intern());
        Object[] objArr23 = new Object[1];
        I(true, null, new int[]{89, 16, 147, 7}, objArr23);
        iIntValue = ((Integer) cls7.getMethod(((String) objArr23[0]).intern(), Object.class).invoke(null, this)).intValue();
    }

    @Override // com.assaabloy.mobilekeys.api.internal.b.a
    public final void m() throws Throwable {
        int i2 = g + 85;
        i = i2 % 128;
        if (i2 % 2 == 0) {
            boolean z = j.b;
            throw null;
        }
        if (j.b) {
            return;
        }
        int i3 = i + 33;
        g = i3 % 128;
        if (i3 % 2 != 0) {
            com.assaabloy.mobilekeys.api.internal.util.e.e(this.a);
            throw null;
        }
        if (com.assaabloy.mobilekeys.api.internal.util.e.e(this.a)) {
            j.b();
        }
    }

    @Override // com.assaabloy.mobilekeys.api.internal.b.a
    public final String n() throws Throwable {
        Object obj;
        int i2 = g + 47;
        i = i2 % 128;
        if (i2 % 2 == 0) {
            Object[] objArr = new Object[1];
            H(new int[]{-1285012561, 1925974551}, Color.alpha(0) + 5, objArr);
            obj = objArr[0];
        } else {
            Object[] objArr2 = new Object[1];
            H(new int[]{-1285012561, 1925974551}, 3 - Color.alpha(0), objArr2);
            obj = objArr2[0];
        }
        String strIntern = ((String) obj).intern();
        int i3 = g + 101;
        i = i3 % 128;
        if (i3 % 2 != 0) {
            return strIntern;
        }
        throw null;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.b.a
    public final boolean o() throws Throwable {
        Context context = this.a;
        Object[] objArr = new Object[1];
        I(false, "\u0000\u0001\u0001", new int[]{105, 3, 88, 2}, objArr);
        NfcManager nfcManager = (NfcManager) context.getSystemService(((String) objArr[0]).intern());
        if (nfcManager != null) {
            g = (i + 81) % 128;
            NfcAdapter defaultAdapter = nfcManager.getDefaultAdapter();
            if (defaultAdapter != null) {
                int i2 = i + 93;
                g = i2 % 128;
                if (i2 % 2 != 0) {
                    defaultAdapter.isEnabled();
                    throw null;
                }
                if (defaultAdapter.isEnabled()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.b.a
    public final boolean p() {
        int iMyTid = Process.myTid();
        return ((Boolean) e(new Object[]{this}, (int) Runtime.getRuntime().maxMemory(), (int) Process.getElapsedCpuTime(), (int) Runtime.getRuntime().totalMemory(), iMyTid, 504053707, -504053705)).booleanValue();
    }

    @Override // com.assaabloy.mobilekeys.api.internal.b.a
    public final String q() throws Throwable {
        Object obj;
        int i2 = i + 5;
        g = i2 % 128;
        int i3 = i2 % 2;
        SharedPreferences sharedPreferencesZ = z();
        if (i3 != 0) {
            Object[] objArr = new Object[1];
            I(true, "\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000", new int[]{108, 15, 0, 14}, objArr);
            obj = objArr[0];
        } else {
            Object[] objArr2 = new Object[1];
            I(false, "\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000", new int[]{108, 15, 0, 14}, objArr2);
            obj = objArr2[0];
        }
        String string = sharedPreferencesZ.getString(((String) obj).intern(), null);
        int i4 = g + 9;
        i = i4 % 128;
        if (i4 % 2 != 0) {
            return string;
        }
        throw null;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.b.a
    public final String r() {
        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
        return (String) e(new Object[]{this}, Thread.activeCount(), Thread.activeCount(), Process.myPid(), elapsedCpuTime, -793632546, 793632553);
    }

    @Override // com.assaabloy.mobilekeys.api.internal.b.a
    public final Region s() throws Throwable {
        g = (i + 45) % 128;
        SharedPreferences sharedPreferencesZ = z();
        Object[] objArr = new Object[1];
        I(true, "\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0000", new int[]{123, 10, 0, 3}, objArr);
        String string = sharedPreferencesZ.getString(((String) objArr[0]).intern(), null);
        if (string != null) {
            return Region.valueOf(string);
        }
        i = (g + 15) % 128;
        return null;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.b.a
    public final String t() throws Throwable {
        Object obj;
        int i2 = i + 47;
        g = i2 % 128;
        int i3 = i2 % 2;
        SharedPreferences sharedPreferencesZ = z();
        if (i3 != 0) {
            Object[] objArr = new Object[1];
            H(new int[]{-601072003, 1467823116, -158602923, -1905867464, 1552370028, 2086597488, -526389255, -2033646788, 834932738, -458178659}, 9 % KeyEvent.normalizeMetaState(0), objArr);
            obj = objArr[0];
        } else {
            Object[] objArr2 = new Object[1];
            H(new int[]{-601072003, 1467823116, -158602923, -1905867464, 1552370028, 2086597488, -526389255, -2033646788, 834932738, -458178659}, 18 - KeyEvent.normalizeMetaState(0), objArr2);
            obj = objArr2[0];
        }
        return sharedPreferencesZ.getString(((String) obj).intern(), null);
    }

    @Override // com.assaabloy.mobilekeys.api.internal.b.a
    public final long u() {
        int i2 = g + 13;
        i = i2 % 128;
        long jElapsedRealtime = i2 % 2 == 0 ? SystemClock.elapsedRealtime() & this.e : SystemClock.elapsedRealtime() - this.e;
        int i3 = i + 23;
        g = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 88 / 0;
        }
        return jElapsedRealtime;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.b.a
    public final boolean v() {
        Object[] objArr = {this};
        int id = (int) Thread.currentThread().getId();
        return ((Boolean) e(objArr, (int) Process.getStartElapsedRealtime(), (int) SystemClock.uptimeMillis(), Process.myUid(), id, 335032932, -335032932)).booleanValue();
    }

    @Override // com.assaabloy.mobilekeys.api.internal.b.a
    public final String w() throws Throwable {
        i = (g + 121) % 128;
        String string = UUID.randomUUID().toString();
        SharedPreferences.Editor editorEdit = z().edit();
        Object[] objArr = new Object[1];
        H(new int[]{65306737, 1507096683, 1978304089, 427455774, 1943767612, 40923469}, 12 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), objArr);
        editorEdit.putString(((String) objArr[0]).intern(), string).commit();
        i = (g + 3) % 128;
        return string;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.b.a
    public final String x() throws Throwable {
        i = (g + 107) % 128;
        SharedPreferences sharedPreferencesZ = z();
        Object[] objArr = new Object[1];
        I(true, "\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001", new int[]{133, 19, 0, 11}, objArr);
        String string = sharedPreferencesZ.getString(((String) objArr[0]).intern(), null);
        int i2 = i + 73;
        g = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.b.a
    public final void y() throws Throwable {
        g = (i + 23) % 128;
        SharedPreferences.Editor editorEdit = z().edit();
        Object[] objArr = new Object[1];
        H(new int[]{65306737, 1507096683, 1978304089, 427455774, 1943767612, 40923469}, 12 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), objArr);
        editorEdit.remove(((String) objArr[0]).intern()).commit();
        g = (i + 119) % 128;
    }

    private static /* synthetic */ Object c(Object[] objArr) {
        String str = Build.MODEL;
        int i2 = i + 123;
        int i3 = i2 % 128;
        g = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        int i4 = i3 + 25;
        i = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    private static String j(String str) throws Throwable {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        Object[] objArr = new Object[1];
        H(new int[]{1603412237, -2010639735}, 1 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), objArr);
        sb.append(((String) objArr[0]).intern());
        Object[] objArr2 = new Object[1];
        I(false, "\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000", new int[]{191, 12, 0, 0}, objArr2);
        sb.append(((String) objArr2[0]).intern());
        String string = sb.toString();
        int i2 = i + 55;
        g = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.b.a
    public final void b(String str, long j2) {
        i = (g + 113) % 128;
        int iNextInt = new Random().nextInt(561197611);
        ((SharedPreferences) e(new Object[]{this}, (int) Process.getStartUptimeMillis(), (int) Runtime.getRuntime().maxMemory(), Process.myPid(), iNextInt, 1107515049, -1107515045)).edit().putLong(j(str), j2).commit();
        i = (g + 123) % 128;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.b.a
    public final void d(String str) throws Throwable {
        SharedPreferences.Editor editorEdit;
        Object obj;
        int i2 = g + 71;
        i = i2 % 128;
        if (i2 % 2 == 0) {
            editorEdit = ((SharedPreferences) e(new Object[]{this}, (int) Process.getStartUptimeMillis(), (int) Runtime.getRuntime().maxMemory(), Process.myPid(), new Random().nextInt(561197611), 1107515049, -1107515045)).edit();
            Object[] objArr = new Object[1];
            H(new int[]{1859736635, 1967380013, 2024480013, -1147468001, -2122484235, 609298987, 919403624, 1672559808}, '~' / AndroidCharacter.getMirror(')'), objArr);
            obj = objArr[0];
        } else {
            editorEdit = ((SharedPreferences) e(new Object[]{this}, (int) Process.getStartUptimeMillis(), (int) Runtime.getRuntime().maxMemory(), Process.myPid(), new Random().nextInt(561197611), 1107515049, -1107515045)).edit();
            Object[] objArr2 = new Object[1];
            H(new int[]{1859736635, 1967380013, 2024480013, -1147468001, -2122484235, 609298987, 919403624, 1672559808}, AndroidCharacter.getMirror('0') - '!', objArr2);
            obj = objArr2[0];
        }
        editorEdit.putString(((String) obj).intern(), str).commit();
    }

    @Override // com.assaabloy.mobilekeys.api.internal.b.a
    public final void c(String str) throws Throwable {
        g = (i + 9) % 128;
        SharedPreferences.Editor editorEdit = z().edit();
        Object[] objArr = new Object[1];
        I(false, "\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000", new int[]{108, 15, 0, 14}, objArr);
        editorEdit.putString(((String) objArr[0]).intern(), str).commit();
        int i2 = g + 91;
        i = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 7 / 0;
        }
    }

    private static /* synthetic */ Object d(Object[] objArr) {
        d dVar = (d) objArr[0];
        SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener = (SharedPreferences.OnSharedPreferenceChangeListener) objArr[1];
        g = (i + 17) % 128;
        int iNextInt = new Random().nextInt(561197611);
        ((SharedPreferences) e(new Object[]{dVar}, (int) Process.getStartUptimeMillis(), (int) Runtime.getRuntime().maxMemory(), Process.myPid(), iNextInt, 1107515049, -1107515045)).registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
        int i2 = g + 59;
        i = i2 % 128;
        if (i2 % 2 != 0) {
            return null;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x004c, code lost:
    
        r5 = z().edit();
        r2 = new java.lang.Object[1];
        H(new int[]{-601072003, 1467823116, -158602923, -1905867464, 1552370028, 2086597488, -526389255, -2033646788, 834932738, -458178659}, android.text.TextUtils.indexOf(com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory.EMPTY_STRING, com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 18, r2);
        r5.putString(((java.lang.String) r2[0]).intern(), r6).commit();
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0073, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0015, code lost:
    
        if (r6 == null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0018, code lost:
    
        if (r6 == null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001a, code lost:
    
        r5 = z().edit();
        r1 = new java.lang.Object[1];
        H(new int[]{-601072003, 1467823116, -158602923, -1905867464, 1552370028, 2086597488, -526389255, -2033646788, 834932738, -458178659}, android.text.TextUtils.lastIndexOf(com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 19, r1);
        r5.remove(((java.lang.String) r1[0]).intern()).commit();
        com.assaabloy.mobilekeys.api.internal.b.d.i = (com.assaabloy.mobilekeys.api.internal.b.d.g + 119) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x004b, code lost:
    
        return;
     */
    @Override // com.assaabloy.mobilekeys.api.internal.b.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(java.lang.String r6) throws java.lang.Throwable {
        /*
            r5 = this;
            int r0 = com.assaabloy.mobilekeys.api.internal.b.d.i
            int r0 = r0 + 51
            int r1 = r0 % 128
            com.assaabloy.mobilekeys.api.internal.b.d.g = r1
            int r0 = r0 % 2
            r1 = 10
            r2 = 1
            java.lang.String r3 = ""
            r4 = 0
            if (r0 == 0) goto L18
            r0 = 27
            int r0 = r0 / r4
            if (r6 != 0) goto L4c
            goto L1a
        L18:
            if (r6 != 0) goto L4c
        L1a:
            android.content.SharedPreferences r5 = r5.z()
            android.content.SharedPreferences$Editor r5 = r5.edit()
            int[] r6 = new int[r1]
            r6 = {x0074: FILL_ARRAY_DATA , data: [-601072003, 1467823116, -158602923, -1905867464, 1552370028, 2086597488, -526389255, -2033646788, 834932738, -458178659} // fill-array
            r0 = 48
            int r0 = android.text.TextUtils.lastIndexOf(r3, r0, r4)
            int r0 = r0 + 19
            java.lang.Object[] r1 = new java.lang.Object[r2]
            H(r6, r0, r1)
            r6 = r1[r4]
            java.lang.String r6 = (java.lang.String) r6
            java.lang.String r6 = r6.intern()
            android.content.SharedPreferences$Editor r5 = r5.remove(r6)
            r5.commit()
            int r5 = com.assaabloy.mobilekeys.api.internal.b.d.g
            int r5 = r5 + 119
            int r5 = r5 % 128
            com.assaabloy.mobilekeys.api.internal.b.d.i = r5
            return
        L4c:
            android.content.SharedPreferences r5 = r5.z()
            android.content.SharedPreferences$Editor r5 = r5.edit()
            int[] r0 = new int[r1]
            r0 = {x008c: FILL_ARRAY_DATA , data: [-601072003, 1467823116, -158602923, -1905867464, 1552370028, 2086597488, -526389255, -2033646788, 834932738, -458178659} // fill-array
            int r1 = android.text.TextUtils.indexOf(r3, r3, r4, r4)
            int r1 = r1 + 18
            java.lang.Object[] r2 = new java.lang.Object[r2]
            H(r0, r1, r2)
            r0 = r2[r4]
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r0 = r0.intern()
            android.content.SharedPreferences$Editor r5 = r5.putString(r0, r6)
            r5.commit()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.b.d.a(java.lang.String):void");
    }

    @Override // com.assaabloy.mobilekeys.api.internal.b.a
    public final void b(String str) throws Throwable {
        i = (g + 41) % 128;
        SharedPreferences.Editor editorEdit = z().edit();
        Object[] objArr = new Object[1];
        I(true, "\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001", new int[]{133, 19, 0, 11}, objArr);
        editorEdit.putString(((String) objArr[0]).intern(), str).commit();
        i = (g + 79) % 128;
    }

    public static void d(Context context, String str, Log4KeysLogger log4KeysLogger) throws Throwable {
        StringBuilder sb = new StringBuilder();
        sb.append(context.getFilesDir().getParent());
        sb.append(File.separator);
        Object[] objArr = new Object[1];
        H(new int[]{594995654, -929626597, -1047891507, 227723209, 373682194, 49793772}, '<' - AndroidCharacter.getMirror('0'), objArr);
        sb.append(((String) objArr[0]).intern());
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        Object[] objArr2 = new Object[1];
        H(new int[]{-444826368, 2052917933}, MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 5, objArr2);
        sb2.append(((String) objArr2[0]).intern());
        File file = new File(string, sb2.toString());
        if (file.exists()) {
            int i2 = g + 47;
            i = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 73 / 0;
                if (file.delete()) {
                    return;
                }
            } else if (file.delete()) {
                return;
            }
            i = (g + 79) % 128;
            Object[] objArr3 = new Object[1];
            I(true, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001", new int[]{279, 36, 0, 20}, objArr3);
            log4KeysLogger.info(((String) objArr3[0]).intern(), file.getAbsolutePath());
            i = (g + 69) % 128;
        }
    }

    @Override // com.assaabloy.mobilekeys.api.internal.b.a
    public final void a(Region region) throws Throwable {
        int i2 = g;
        i = (i2 + 83) % 128;
        if (region == null) {
            int i3 = i2 + 119;
            i = i3 % 128;
            if (i3 % 2 != 0) {
                SharedPreferences.Editor editorEdit = z().edit();
                Object[] objArr = new Object[1];
                I(true, "\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0000", new int[]{123, 10, 0, 3}, objArr);
                editorEdit.remove(((String) objArr[0]).intern()).commit();
                return;
            }
            SharedPreferences.Editor editorEdit2 = z().edit();
            Object[] objArr2 = new Object[1];
            I(false, "\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0000", new int[]{123, 10, 0, 3}, objArr2);
            editorEdit2.remove(((String) objArr2[0]).intern()).commit();
            return;
        }
        SharedPreferences.Editor editorEdit3 = z().edit();
        Object[] objArr3 = new Object[1];
        I(true, "\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0000", new int[]{123, 10, 0, 3}, objArr3);
        editorEdit3.putString(((String) objArr3[0]).intern(), region.name()).commit();
    }

    @Override // com.assaabloy.mobilekeys.api.internal.b.a
    public final String e() throws Throwable {
        StringBuilder sb = new StringBuilder();
        Object[] objArr = new Object[1];
        I(false, "\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000", new int[]{15, 8, 44, 0}, objArr);
        sb.append(((String) objArr[0]).intern());
        sb.append(Build.VERSION.RELEASE);
        String string = sb.toString();
        g = (i + 85) % 128;
        return string;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.b.a
    public final long e(String str) {
        int i2 = g + 91;
        i = i2 % 128;
        if (i2 % 2 == 0) {
            int iNextInt = new Random().nextInt(561197611);
            ((SharedPreferences) e(new Object[]{this}, (int) Process.getStartUptimeMillis(), (int) Runtime.getRuntime().maxMemory(), Process.myPid(), iNextInt, 1107515049, -1107515045)).getLong(j(str), -1L);
            throw null;
        }
        int iNextInt2 = new Random().nextInt(561197611);
        long j2 = ((SharedPreferences) e(new Object[]{this}, (int) Process.getStartUptimeMillis(), (int) Runtime.getRuntime().maxMemory(), Process.myPid(), iNextInt2, 1107515049, -1107515045)).getLong(j(str), -1L);
        g = (i + 25) % 128;
        return j2;
    }

    private static /* synthetic */ Object a(Object[] objArr) throws Throwable {
        d dVar = (d) objArr[0];
        i = (g + 81) % 128;
        Context context = dVar.a;
        Object[] objArr2 = new Object[1];
        I(true, "\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0000", new int[]{171, 20, 24, 0}, objArr2);
        SharedPreferences sharedPreferences = context.getSharedPreferences(((String) objArr2[0]).intern(), 0);
        int i2 = i + 33;
        g = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 96 / 0;
        }
        return sharedPreferences;
    }

    public static SharedPreferences e(Context context) throws Throwable {
        g = (i + 87) % 128;
        Object[] objArr = new Object[1];
        I(true, "\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0000", new int[]{171, 20, 24, 0}, objArr);
        SharedPreferences sharedPreferences = context.getSharedPreferences(((String) objArr[0]).intern(), 0);
        int i2 = g + 47;
        i = i2 % 128;
        if (i2 % 2 != 0) {
            return sharedPreferences;
        }
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x085c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:104:0x085e  */
    /* JADX WARN: Code duplicated, block: B:110:0x086e  */
    /* JADX WARN: Code duplicated, block: B:111:0x0873  */
    /* JADX WARN: Code duplicated, block: B:113:0x0876  */
    /* JADX WARN: Code duplicated, block: B:115:0x087d  */
    /* JADX WARN: Code duplicated, block: B:118:0x0916  */
    /* JADX WARN: Code duplicated, block: B:120:0x091f  */
    /* JADX WARN: Code duplicated, block: B:125:0x097a  */
    /* JADX WARN: Code duplicated, block: B:147:0x0b92 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:148:0x0b94  */
    /* JADX WARN: Code duplicated, block: B:150:0x0ba0  */
    /* JADX WARN: Code duplicated, block: B:151:0x0ba5  */
    /* JADX WARN: Code duplicated, block: B:153:0x0ba8  */
    /* JADX WARN: Code duplicated, block: B:156:0x0bc5 A[Catch: all -> 0x1085, TryCatch #4 {all -> 0x1085, blocks: (B:185:0x0e72, B:187:0x0e91, B:189:0x0ecd, B:154:0x0baa, B:156:0x0bc5, B:158:0x0c00, B:69:0x050a, B:71:0x0525, B:72:0x0567), top: B:233:0x050a }] */
    /* JADX WARN: Code duplicated, block: B:157:0x0bfe  */
    /* JADX WARN: Code duplicated, block: B:161:0x0c13  */
    /* JADX WARN: Code duplicated, block: B:166:0x0c71  */
    /* JADX WARN: Code duplicated, block: B:24:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:26:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:29:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:30:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:65:0x04ff A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x0501  */
    /* JADX WARN: Code duplicated, block: B:68:0x0508  */
    /* JADX WARN: Code duplicated, block: B:71:0x0525 A[Catch: all -> 0x1085, TryCatch #4 {all -> 0x1085, blocks: (B:185:0x0e72, B:187:0x0e91, B:189:0x0ecd, B:154:0x0baa, B:156:0x0bc5, B:158:0x0c00, B:69:0x050a, B:71:0x0525, B:72:0x0567), top: B:233:0x050a }] */
    /* JADX WARN: Code duplicated, block: B:75:0x057a  */
    /* JADX WARN: Code duplicated, block: B:76:0x05b0  */
    /* JADX WARN: Code duplicated, block: B:81:0x05d4  */
    public static SharedPreferences a(Context context, String str, String str2) throws Throwable {
        int i2;
        Context applicationContext;
        Object[] objArr;
        int i3;
        int i4;
        int length;
        Object objE;
        Object[] objArr2;
        Object objE2;
        Object objE3;
        int i5;
        Context applicationContext2;
        int length2;
        Object[] objArr3;
        Object objE4;
        Object objE5;
        int i10;
        int length3;
        Object objE6;
        char c2;
        Object[] objArr4;
        Object objE7;
        Object objE8;
        int i11;
        Object[] objArr5;
        char c3;
        i = (g + 89) % 128;
        Object[] objArr6 = new Object[1];
        H(new int[]{1472095281, -92182931, -244737053, -979808001, 1851751003, 212432257, 18778866, 1219741453, 664769425, 1965052730, 1864275476, 1640002668}, (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 21, objArr6);
        String strIntern = ((String) objArr6[0]).intern();
        Object[] objArr7 = new Object[1];
        I(false, "\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0000", new int[]{0, 15, 0, 0}, objArr7);
        String strIntern2 = ((String) objArr7[0]).intern();
        Object objE9 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
        if (objE9 == null) {
            int defaultSize = View.getDefaultSize(0, 0) + 1105;
            int iNormalizeMetaState = KeyEvent.normalizeMetaState(0) + 18;
            char c4 = (char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 3185);
            byte b2 = (byte) 0;
            byte b3 = b2;
            Object[] objArr8 = new Object[1];
            G(b2, b3, (byte) (b3 | 8), objArr8);
            objE9 = com.assaabloy.mobilekeys.api.internal.e.a(defaultSize, iNormalizeMetaState, c4, -335408735, false, (String) objArr8[0], null);
        }
        long j2 = ((Field) objE9).getLong(null);
        Class cls = Integer.TYPE;
        if (j2 != -1 && j2 + 1894 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            i = (g + 51) % 128;
            Object objE10 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
            if (objE10 == null) {
                int iIndexOf = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 1106;
                int i12 = 18 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                char capsMode = (char) (3186 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0));
                byte b4 = (byte) 0;
                i2 = 2;
                byte b5 = b4;
                c3 = 0;
                Object[] objArr9 = new Object[1];
                G(b4, b5, (byte) (b5 + 5), objArr9);
                objE10 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf, i12, capsMode, -319531486, false, (String) objArr9[0], null);
            } else {
                c3 = 0;
                i2 = 2;
            }
            Object[] objArr10 = (Object[]) ((Field) objE10).get(null);
            objArr = new Object[4];
            int[] iArr = new int[1];
            objArr[c3] = iArr;
            int[] iArr2 = new int[1];
            objArr[1] = iArr2;
            objArr[3] = new int[1];
            int i13 = ((int[]) objArr10[c3])[c3];
            int i14 = ((int[]) objArr10[1])[c3];
            String str3 = (String) objArr10[i2];
            iArr[c3] = i13;
            iArr2[c3] = i14;
            objArr[i2] = str3;
            int id = (int) Thread.currentThread().getId();
            int i15 = ~((-122251217) | id);
            int i16 = ~id;
            int i17 = 2112538188 + ((i15 | (~(660602836 | i16))) * (-406)) + ((~((-55140609) | i16)) * (-406)) + (((~(id | (-605462229))) | (~(122251216 | i16))) * 406) + 121574060;
            int i18 = (i17 << 13) ^ i17;
            int i19 = i18 ^ (i18 >>> 17);
            ((int[]) objArr[3])[c3] = i19 ^ (i19 << 5);
        } else {
            i2 = 2;
            if (context != null) {
                int i20 = g;
                int i21 = i20 + 23;
                i = i21 % 128;
                if (i21 % 2 == 0) {
                    int i22 = 12 / 0;
                    if (context instanceof ContextWrapper) {
                        i3 = i20 + 101;
                        i = i3 % 128;
                        if (i3 % 2 != 0) {
                            if (((ContextWrapper) context).getBaseContext() != null) {
                                applicationContext = null;
                            }
                        } else {
                            ((ContextWrapper) context).getBaseContext();
                            throw null;
                        }
                    }
                } else if (context instanceof ContextWrapper) {
                    i3 = i20 + 101;
                    i = i3 % 128;
                    if (i3 % 2 != 0) {
                        if (((ContextWrapper) context).getBaseContext() != null) {
                            applicationContext = null;
                        }
                    } else {
                        ((ContextWrapper) context).getBaseContext();
                        throw null;
                    }
                }
                applicationContext = context.getApplicationContext();
            } else {
                applicationContext = context;
            }
            try {
                Object[] objArr11 = {applicationContext, Integer.valueOf(str != null ? str.length() : 0), 0, 121574060};
                byte[] bArr = $$d;
                byte b10 = bArr[107];
                Object[] objArr12 = new Object[1];
                J(b10, (short) (b10 | 36), (byte) (-bArr[52]), objArr12);
                Class<?> cls2 = Class.forName((String) objArr12[0]);
                Object[] objArr13 = new Object[1];
                J(bArr[45], bArr[115], bArr[54], objArr13);
                String str4 = (String) objArr13[0];
                Object[] objArr14 = new Object[1];
                K("\u000f\u0013\u0000\u000f\t\n\uffde\uffc9\u000f\t\u0000\u000f\t\n\ufffe\uffc9\uffff\u0004\n\r\uffff\t￼", 23 - (Process.myTid() >> 22), true, 23 - (ViewConfiguration.getLongPressTimeout() >> 16), 178 - ExpandableListView.getPackedPositionType(r5), objArr14);
                objArr = (Object[]) cls2.getMethod(str4, Class.forName((String) objArr14[0]), cls, cls, cls).invoke(null, objArr11);
                if (applicationContext != null) {
                    Object objE11 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                    if (objE11 == null) {
                        int iIndexOf2 = 1104 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0);
                        int mode = 18 - View.MeasureSpec.getMode(0);
                        char cLastIndexOf = (char) (3185 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'));
                        byte b11 = (byte) 0;
                        byte b12 = b11;
                        Object[] objArr15 = new Object[1];
                        G(b11, b12, (byte) (b12 + 5), objArr15);
                        objE11 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf2, mode, cLastIndexOf, -319531486, false, (String) objArr15[0], null);
                    }
                    ((Field) objE11).set(null, objArr);
                    try {
                        Long lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        Object objE12 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                        if (objE12 == null) {
                            int threadPriority = 1105 - ((Process.getThreadPriority(0) + 20) >> 6);
                            int iBlue = Color.blue(0) + 18;
                            char deadChar = (char) (3186 - KeyEvent.getDeadChar(0, 0));
                            byte b13 = (byte) 0;
                            byte b14 = b13;
                            Object[] objArr16 = new Object[1];
                            G(b13, b14, (byte) (b14 | 8), objArr16);
                            objE12 = com.assaabloy.mobilekeys.api.internal.e.a(threadPriority, iBlue, deadChar, -335408735, false, (String) objArr16[0], null);
                        }
                        ((Field) objE12).set(null, lValueOf);
                    } catch (Exception unused) {
                        throw new RuntimeException();
                    }
                }
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th2;
            }
        }
        int i23 = ((int[]) objArr[1])[0];
        int i24 = ((int[]) objArr[0])[0];
        if (i24 == i23) {
            Object[] objArr17 = new Object[4];
            objArr17[0] = new int[]{i};
            objArr17[1] = new int[]{i};
            objArr17[3] = new int[1];
            int i25 = ((int[]) objArr[3])[0];
            int i26 = ((int[]) objArr[0])[0];
            int i27 = ((int[]) objArr[1])[0];
            objArr17[i2] = (String) objArr[i2];
            int iMyPid = Process.myPid();
            int i28 = i25 + 150682846 + (((~((~iMyPid) | (-4134))) | (-727709312)) * (-591)) + ((iMyPid | (-4134)) * 591);
            int i29 = (i28 << 13) ^ i28;
            int i30 = i29 ^ (i29 >>> 17);
            ((int[]) objArr17[3])[0] = i30 ^ (i30 << 5);
            i4 = 0;
        } else {
            int[] iArr3 = new int[i24];
            int i31 = i24 - 1;
            iArr3[i31] = 1;
            Toast.makeText((Context) null, iArr3[((i24 * i31) % 2) - 1], 1).show();
            Object[] objArr18 = new Object[4];
            objArr18[0] = new int[]{i};
            objArr18[1] = new int[]{i};
            objArr18[3] = new int[1];
            int i32 = ((int[]) objArr[3])[0];
            int i33 = ((int[]) objArr[0])[0];
            int i34 = ((int[]) objArr[1])[0];
            objArr18[i2] = (String) objArr[i2];
            int priority = Thread.currentThread().getPriority();
            int i35 = 947368432 + (((~((-843671712) | priority)) | 115958266) * (-318));
            int i36 = ~(115958266 | priority);
            int i37 = ~priority;
            int i38 = i32 + i35 + ((i36 | (~(i37 | (-77594977)))) * 318) + (((~(priority | (-77594977))) | (~(921266687 | i37))) * 318);
            int i39 = (i38 << 13) ^ i38;
            int i40 = i39 ^ (i39 >>> 17);
            i4 = 0;
            ((int[]) objArr18[3])[0] = i40 ^ (i40 << 5);
        }
        Object objE13 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
        if (objE13 == null) {
            int i41 = (SystemClock.elapsedRealtimeNanos() > 0 ? 1 : (SystemClock.elapsedRealtimeNanos() == 0 ? 0 : -1)) + 1104;
            int bitsPerPixel = 17 - ImageFormat.getBitsPerPixel(i4);
            char c5 = (char) ((CdmaCellLocation.convertQuartSecToDecDegrees(i4) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(i4) == 0.0d ? 0 : -1)) + 3186);
            byte b15 = (byte) i4;
            byte b16 = b15;
            Object[] objArr19 = new Object[1];
            G(b15, b16, (byte) (b16 | 6), objArr19);
            objE13 = com.assaabloy.mobilekeys.api.internal.e.a(i41, bitsPerPixel, c5, -320442717, false, (String) objArr19[i4], null);
        }
        long j3 = ((Field) objE13).getLong(null);
        if (j3 != -1) {
            g = (i + 27) % 128;
            if (j3 + 1937 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                Object objE14 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                if (objE14 == null) {
                    int maxKeyCode = 1105 - (KeyEvent.getMaxKeyCode() >> 16);
                    int deadChar2 = 18 - KeyEvent.getDeadChar(0, 0);
                    char fadingEdgeLength = (char) (3186 - (ViewConfiguration.getFadingEdgeLength() >> 16));
                    byte b17 = (byte) 0;
                    byte b18 = b17;
                    Object[] objArr20 = new Object[1];
                    G(b17, b18, b18, objArr20);
                    objE14 = com.assaabloy.mobilekeys.api.internal.e.a(maxKeyCode, deadChar2, fadingEdgeLength, -323822119, false, (String) objArr20[0], null);
                }
                Object[] objArr21 = (Object[]) ((Field) objE14).get(null);
                objArr2 = new Object[4];
                objArr2[0] = new int[]{i};
                objArr2[1] = new int[]{i};
                objArr2[3] = new int[1];
                int i42 = ((int[]) objArr21[0])[0];
                int i43 = ((int[]) objArr21[1])[0];
                objArr2[i2] = (String) objArr21[i2];
                int iNextInt = new Random().nextInt();
                int i44 = ~iNextInt;
                int i45 = (((-1085927681) + (((~((-547149104) | i44)) | (~(iNextInt | 180564341))) * 333)) + (((~(iNextInt | (-547149104))) | (~(i44 | 180564341))) * 333)) - 485010639;
                int i46 = (i45 << 13) ^ i45;
                int i47 = i46 ^ (i46 >>> 17);
                ((int[]) objArr2[3])[0] = i47 ^ (i47 << 5);
            } else {
                if (str != null) {
                    length = str.length();
                } else {
                    length = 0;
                }
                try {
                    Object[] objArr22 = new Object[i2];
                    objArr22[1] = -485010639;
                    objArr22[0] = Integer.valueOf(length);
                    objE = com.assaabloy.mobilekeys.api.internal.e.e(1766238645);
                    if (objE == null) {
                        int iIndexOf3 = 531 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING);
                        int iIndexOf4 = 54 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
                        char cMyPid = (char) ((Process.myPid() >> 22) + 32927);
                        byte[] bArr2 = $$d;
                        byte b19 = bArr2[115];
                        Object[] objArr23 = new Object[1];
                        J(b19, (short) (b19 | 134), bArr2[54], objArr23);
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf3, iIndexOf4, cMyPid, -819818324, false, (String) objArr23[0], new Class[]{cls, cls});
                    }
                    objArr2 = (Object[]) ((Method) objE).invoke(null, objArr22);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                    if (objE2 == null) {
                        int maxKeyCode2 = (KeyEvent.getMaxKeyCode() >> 16) + 1105;
                        int iResolveSizeAndState = View.resolveSizeAndState(0, 0, 0) + 18;
                        char cRed = (char) (Color.red(0) + 3186);
                        byte b20 = (byte) 0;
                        byte b21 = b20;
                        Object[] objArr24 = new Object[1];
                        G(b20, b21, b21, objArr24);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(maxKeyCode2, iResolveSizeAndState, cRed, -323822119, false, (String) objArr24[0], null);
                    }
                    ((Field) objE2).set(null, objArr2);
                    try {
                        Long lValueOf2 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                        if (objE3 == null) {
                            int iArgb = 1105 - Color.argb(0, 0, 0, 0);
                            int i48 = (ViewConfiguration.getZoomControlsTimeout() > r5 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == r5 ? 0 : -1)) + 17;
                            char cMyTid = (char) (3186 - (Process.myTid() >> 22));
                            byte b22 = (byte) 0;
                            byte b23 = b22;
                            Object[] objArr25 = new Object[1];
                            G(b22, b23, (byte) (b23 | 6), objArr25);
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(iArgb, i48, cMyTid, -320442717, false, (String) objArr25[0], null);
                        }
                        ((Field) objE3).set(null, lValueOf2);
                    } catch (Exception unused2) {
                        throw new RuntimeException();
                    }
                } catch (Throwable th3) {
                    Throwable cause2 = th3.getCause();
                    if (cause2 != null) {
                        throw cause2;
                    }
                    throw th3;
                }
            }
        } else {
            if (str != null) {
                length = str.length();
            } else {
                length = 0;
            }
            Object[] objArr26 = new Object[i2];
            objArr26[1] = -485010639;
            objArr26[0] = Integer.valueOf(length);
            objE = com.assaabloy.mobilekeys.api.internal.e.e(1766238645);
            if (objE == null) {
                int iIndexOf5 = 531 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING);
                int iIndexOf6 = 54 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
                char cMyPid2 = (char) ((Process.myPid() >> 22) + 32927);
                byte[] bArr3 = $$d;
                byte b110 = bArr3[115];
                Object[] objArr27 = new Object[1];
                J(b110, (short) (b110 | 134), bArr3[54], objArr27);
                objE = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf5, iIndexOf6, cMyPid2, -819818324, false, (String) objArr27[0], new Class[]{cls, cls});
            }
            objArr2 = (Object[]) ((Method) objE).invoke(null, objArr26);
            objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
            if (objE2 == null) {
                int maxKeyCode3 = (KeyEvent.getMaxKeyCode() >> 16) + 1105;
                int iResolveSizeAndState2 = View.resolveSizeAndState(0, 0, 0) + 18;
                char cRed2 = (char) (Color.red(0) + 3186);
                byte b24 = (byte) 0;
                byte b25 = b24;
                Object[] objArr28 = new Object[1];
                G(b24, b25, b25, objArr28);
                objE2 = com.assaabloy.mobilekeys.api.internal.e.a(maxKeyCode3, iResolveSizeAndState2, cRed2, -323822119, false, (String) objArr28[0], null);
            }
            ((Field) objE2).set(null, objArr2);
            Long lValueOf3 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
            objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
            if (objE3 == null) {
                int iArgb2 = 1105 - Color.argb(0, 0, 0, 0);
                int i49 = (ViewConfiguration.getZoomControlsTimeout() > r5 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == r5 ? 0 : -1)) + 17;
                char cMyTid2 = (char) (3186 - (Process.myTid() >> 22));
                byte b26 = (byte) 0;
                byte b27 = b26;
                Object[] objArr29 = new Object[1];
                G(b26, b27, (byte) (b27 | 6), objArr29);
                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(iArgb2, i49, cMyTid2, -320442717, false, (String) objArr29[0], null);
            }
            ((Field) objE3).set(null, lValueOf3);
        }
        int i50 = ((int[]) objArr2[1])[0];
        int i51 = ((int[]) objArr2[0])[0];
        if (i51 == i50) {
            g = (i + 97) % 128;
            Object[] objArr30 = {new int[]{i}, new int[]{i}, str, new int[1]};
            int i52 = ((int[]) objArr2[3])[0];
            int i53 = ((int[]) objArr2[0])[0];
            int i54 = ((int[]) objArr2[1])[0];
            String str5 = (String) objArr2[2];
            int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
            int i55 = i52 + ((((~(startElapsedRealtime | 757039430)) | (-29325986)) * 56) - 1958494324) + (((~((~startElapsedRealtime) | (-29325986))) | 757039430) * 56);
            int i56 = (i55 << 13) ^ i55;
            int i57 = i56 ^ (i56 >>> 17);
            ((int[]) objArr30[3])[0] = i57 ^ (i57 << 5);
            i5 = 0;
        } else {
            new ArrayList().add((String) objArr2[2]);
            Toast.makeText((Context) null, i51 / (((i51 - 1) * i51) % 2), 0).show();
            Object[] objArr31 = {new int[]{i}, new int[]{i}, str, new int[1]};
            int i58 = ((int[]) objArr2[3])[0];
            int i59 = ((int[]) objArr2[0])[0];
            int i60 = ((int[]) objArr2[1])[0];
            String str6 = (String) objArr2[2];
            int iMyPid2 = Process.myPid();
            int i61 = ~iMyPid2;
            int i62 = (-508075996) + (((~((-10490539) | i61)) | (~(11637482 | iMyPid2))) * 520);
            int i63 = ~((-11637483) | i61);
            int i64 = ~(iMyPid2 | 716075962);
            int i65 = i58 + i62 + ((i63 | i64) * (-1040)) + ((i64 | (~(i61 | (-716075963))) | 1146944) * 520);
            int i66 = (i65 << 13) ^ i65;
            int i67 = i66 ^ (i66 >>> 17);
            i5 = 0;
            ((int[]) objArr31[3])[0] = i67 ^ (i67 << 5);
        }
        Object objE15 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
        if (objE15 == null) {
            int iBlue2 = Color.blue(i5) + 1105;
            int iLastIndexOf = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 19;
            char c10 = (char) (3187 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)));
            byte b28 = (byte) i5;
            Object[] objArr32 = new Object[1];
            G(b28, b28, (byte) $$b, objArr32);
            objE15 = com.assaabloy.mobilekeys.api.internal.e.a(iBlue2, iLastIndexOf, c10, -334464736, false, (String) objArr32[i5], null);
        }
        long j4 = ((Field) objE15).getLong(null);
        if (j4 != -1) {
            int i68 = i + 123;
            g = i68 % 128;
            if (i68 % 2 == 0 ? j4 + 2016 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue() : (2016 | j4) >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, new Class[1]).invoke(null, null)).longValue()) {
                Object objE16 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                if (objE16 == null) {
                    int size = View.MeasureSpec.getSize(0) + 1105;
                    int iAxisFromString = 17 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING);
                    char c11 = (char) (3186 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)));
                    byte b29 = (byte) 0;
                    Object[] objArr33 = new Object[1];
                    G(b29, b29, (byte) $$a.length, objArr33);
                    objE16 = com.assaabloy.mobilekeys.api.internal.e.a(size, iAxisFromString, c11, -319111259, false, (String) objArr33[0], null);
                }
                Object[] objArr34 = (Object[]) ((Field) objE16).get(null);
                objArr3 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                int i69 = ((int[]) objArr34[0])[0];
                int i70 = ((int[]) objArr34[1])[0];
                String str7 = (String) objArr34[2];
                int iNextInt2 = new Random().nextInt(1397509433);
                int i71 = ((2010902876 + (((~((-20211238) | iNextInt2)) | (-707502208)) * (-948))) + ((~((~iNextInt2) | (-2105382))) * (-948))) - 1332267173;
                int i72 = (i71 << 13) ^ i71;
                int i73 = i72 ^ (i72 >>> 17);
                ((int[]) objArr3[3])[0] = i73 ^ (i73 << 5);
            } else {
                if (context != null) {
                    applicationContext2 = context;
                } else if ((context instanceof ContextWrapper) || ((ContextWrapper) context).getBaseContext() != null) {
                    applicationContext2 = context.getApplicationContext();
                } else {
                    applicationContext2 = null;
                }
                if (str != null) {
                    length2 = str.length();
                } else {
                    g = (i + 53) % 128;
                    length2 = 0;
                }
                Object[] objArr35 = {applicationContext2, Integer.valueOf(length2), -1347783921};
                Object[] objArr36 = new Object[1];
                H(new int[]{50176743, 1081983258, 208496565, -2085582338, -99924766, 1175243350, 1692829161, -1451976535, -322956644, 1958095289, -885472469, 1770511301, 1946151031, 1838088149, -1567102323, 1641488105, -140117543, 698956645, -640931405, 2094130119, -893280055, 1771131849}, 42 - (ViewConfiguration.getPressedStateDuration() >> 16), objArr36);
                Class<?> cls3 = Class.forName(((String) objArr36[0]).intern());
                byte[] bArr4 = $$d;
                Object[] objArr37 = new Object[1];
                J(bArr4[107], bArr4[115], bArr4[54], objArr37);
                String str8 = (String) objArr37[0];
                Object[] objArr38 = new Object[1];
                K("\u000f\u0013\u0000\u000f\t\n\uffde\uffc9\u000f\t\u0000\u000f\t\n\ufffe\uffc9\uffff\u0004\n\r\uffff\t￼", TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 23, true, TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 24, 178 - (Process.myPid() >> 22), objArr38);
                objArr3 = (Object[]) cls3.getMethod(str8, Class.forName((String) objArr38[0]), cls, cls).invoke(null, objArr35);
                if (applicationContext2 != null) {
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                    if (objE4 == null) {
                        int offsetBefore = 1105 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
                        int keyRepeatTimeout = 18 - (ViewConfiguration.getKeyRepeatTimeout() >> 16);
                        char packedPositionType = (char) (ExpandableListView.getPackedPositionType(r5) + 3186);
                        byte b30 = (byte) 0;
                        Object[] objArr39 = new Object[1];
                        G(b30, b30, (byte) $$a.length, objArr39);
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(offsetBefore, keyRepeatTimeout, packedPositionType, -319111259, false, (String) objArr39[0], null);
                    }
                    ((Field) objE4).set(null, objArr3);
                    try {
                        Long lValueOf4 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                        if (objE5 == null) {
                            int jumpTapTimeout = (ViewConfiguration.getJumpTapTimeout() >> 16) + 1105;
                            int i74 = 19 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1));
                            char c12 = (char) (3187 - (ViewConfiguration.getZoomControlsTimeout() > r5 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == r5 ? 0 : -1)));
                            byte b31 = (byte) 0;
                            Object[] objArr40 = new Object[1];
                            G(b31, b31, (byte) $$b, objArr40);
                            objE5 = com.assaabloy.mobilekeys.api.internal.e.a(jumpTapTimeout, i74, c12, -334464736, false, (String) objArr40[0], null);
                        }
                        ((Field) objE5).set(null, lValueOf4);
                    } catch (Exception unused3) {
                        throw new RuntimeException();
                    }
                }
            }
        } else {
            if (context != null) {
                applicationContext2 = context;
            } else if (context instanceof ContextWrapper) {
                applicationContext2 = context.getApplicationContext();
            } else {
                applicationContext2 = context.getApplicationContext();
            }
            if (str != null) {
                length2 = str.length();
            } else {
                g = (i + 53) % 128;
                length2 = 0;
            }
            Object[] objArr310 = {applicationContext2, Integer.valueOf(length2), -1347783921};
            Object[] objArr311 = new Object[1];
            H(new int[]{50176743, 1081983258, 208496565, -2085582338, -99924766, 1175243350, 1692829161, -1451976535, -322956644, 1958095289, -885472469, 1770511301, 1946151031, 1838088149, -1567102323, 1641488105, -140117543, 698956645, -640931405, 2094130119, -893280055, 1771131849}, 42 - (ViewConfiguration.getPressedStateDuration() >> 16), objArr311);
            Class<?> cls4 = Class.forName(((String) objArr311[0]).intern());
            byte[] bArr5 = $$d;
            Object[] objArr312 = new Object[1];
            J(bArr5[107], bArr5[115], bArr5[54], objArr312);
            String str9 = (String) objArr312[0];
            Object[] objArr313 = new Object[1];
            K("\u000f\u0013\u0000\u000f\t\n\uffde\uffc9\u000f\t\u0000\u000f\t\n\ufffe\uffc9\uffff\u0004\n\r\uffff\t￼", TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 23, true, TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 24, 178 - (Process.myPid() >> 22), objArr313);
            objArr3 = (Object[]) cls4.getMethod(str9, Class.forName((String) objArr313[0]), cls, cls).invoke(null, objArr310);
            if (applicationContext2 != null) {
                objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                if (objE4 == null) {
                    int offsetBefore2 = 1105 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
                    int keyRepeatTimeout2 = 18 - (ViewConfiguration.getKeyRepeatTimeout() >> 16);
                    char packedPositionType2 = (char) (ExpandableListView.getPackedPositionType(r5) + 3186);
                    byte b32 = (byte) 0;
                    Object[] objArr314 = new Object[1];
                    G(b32, b32, (byte) $$a.length, objArr314);
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(offsetBefore2, keyRepeatTimeout2, packedPositionType2, -319111259, false, (String) objArr314[0], null);
                }
                ((Field) objE4).set(null, objArr3);
                Long lValueOf5 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                if (objE5 == null) {
                    int jumpTapTimeout2 = (ViewConfiguration.getJumpTapTimeout() >> 16) + 1105;
                    int i75 = 19 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1));
                    char c13 = (char) (3187 - (ViewConfiguration.getZoomControlsTimeout() > r5 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == r5 ? 0 : -1)));
                    byte b33 = (byte) 0;
                    Object[] objArr41 = new Object[1];
                    G(b33, b33, (byte) $$b, objArr41);
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(jumpTapTimeout2, i75, c13, -334464736, false, (String) objArr41[0], null);
                }
                ((Field) objE5).set(null, lValueOf5);
            }
        }
        int i76 = ((int[]) objArr3[1])[0];
        int i77 = ((int[]) objArr3[0])[0];
        if (i77 == i76) {
            Object[] objArr42 = {new int[]{i}, new int[]{i}, str, new int[1]};
            int i78 = ((int[]) objArr3[3])[0];
            int i79 = ((int[]) objArr3[0])[0];
            int i80 = ((int[]) objArr3[1])[0];
            String str10 = (String) objArr3[2];
            int priority2 = Thread.currentThread().getPriority();
            int i81 = ~priority2;
            int i82 = i78 + (-1328965368) + (((-10486146) | i81) * (-369)) + (((~((-1008314991) | i81)) | (-280601546)) * (-369)) + (((~(priority2 | 1008314990)) | (-1018801136) | (~(i81 | (-270115401)))) * 369);
            int i83 = (i82 << 13) ^ i82;
            int i84 = i83 ^ (i83 >>> 17);
            ((int[]) objArr42[3])[0] = i84 ^ (i84 << 5);
            Object objE17 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
            if (objE17 == null) {
                int i85 = (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 1292;
                int i86 = (ExpandableListView.getPackedPositionForChild(0, 0) > r5 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == r5 ? 0 : -1)) + 20;
                char longPressTimeout = (char) (ViewConfiguration.getLongPressTimeout() >> 16);
                byte b34 = (byte) 0;
                Object[] objArr43 = new Object[1];
                G(b34, b34, (byte) $$a.length, objArr43);
                objE17 = com.assaabloy.mobilekeys.api.internal.e.a(i85, i86, longPressTimeout, 844058451, false, (String) objArr43[0], null);
            }
            long j5 = ((Field) objE17).getLong(null);
            if (j5 != -1) {
                int i87 = i + 35;
                g = i87 % 128;
                if (i87 % 2 == 0 ? j5 + 1853 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue() : (j5 ^ 1853) >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, new Class[1]).invoke(null, new Object[1])).longValue()) {
                    Object objE18 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
                    if (objE18 == null) {
                        int i88 = (Process.getElapsedCpuTime() > r5 ? 1 : (Process.getElapsedCpuTime() == r5 ? 0 : -1)) + 1292;
                        int iIndexOf7 = 19 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0);
                        char cMyTid3 = (char) (Process.myTid() >> 22);
                        byte b35 = (byte) 0;
                        byte b36 = b35;
                        Object[] objArr44 = new Object[1];
                        G(b35, b36, (byte) (b36 | 8), objArr44);
                        objE18 = com.assaabloy.mobilekeys.api.internal.e.a(i88, iIndexOf7, cMyTid3, 899096927, false, (String) objArr44[0], null);
                    }
                    Object[] objArr45 = (Object[]) ((Field) objE18).get(null);
                    objArr4 = new Object[]{new int[]{i}, new int[]{i}, new int[1]};
                    int i89 = ((int[]) objArr45[0])[0];
                    int i90 = ((int[]) objArr45[1])[0];
                    int id2 = (int) Thread.currentThread().getId();
                    int i91 = (((936552793 + (((~((~id2) | (-123778386))) | 459740955) * (-235))) + (((~((-123778386) | id2)) | 459740955) * (-470))) + (((~(id2 | (-67149889))) | 403112458) * 235)) - 1487337056;
                    int i92 = (i91 << 13) ^ i91;
                    int i93 = i92 ^ (i92 >>> 17);
                    ((int[]) objArr4[2])[0] = i93 ^ (i93 << 5);
                    c2 = '\b';
                } else {
                    if (str != null) {
                        i11 = i + 99;
                        g = i11 % 128;
                        i10 = 2;
                        if (i11 % 2 == 0) {
                            throw null;
                        }
                        length3 = str.length();
                    } else {
                        i10 = 2;
                        length3 = 0;
                    }
                    Object[] objArr46 = new Object[i10];
                    objArr46[1] = -1487337056;
                    objArr46[0] = Integer.valueOf(length3);
                    objE6 = com.assaabloy.mobilekeys.api.internal.e.e(1971195958);
                    if (objE6 == null) {
                        int iLastIndexOf2 = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 1294;
                        int i94 = 20 - (SystemClock.elapsedRealtimeNanos() > r5 ? 1 : (SystemClock.elapsedRealtimeNanos() == r5 ? 0 : -1));
                        char cResolveSizeAndState = (char) View.resolveSizeAndState(0, 0, 0);
                        byte b37 = (byte) 0;
                        c2 = '\b';
                        Object[] objArr47 = new Object[1];
                        G(b37, b37, (byte) $$b, objArr47);
                        objE6 = com.assaabloy.mobilekeys.api.internal.e.a(iLastIndexOf2, i94, cResolveSizeAndState, -753260241, false, (String) objArr47[0], new Class[]{cls, cls});
                    } else {
                        c2 = '\b';
                    }
                    objArr4 = (Object[]) ((Method) objE6).invoke(null, objArr46);
                    objE7 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
                    if (objE7 == null) {
                        int i95 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1293;
                        int iNormalizeMetaState2 = KeyEvent.normalizeMetaState(0) + 19;
                        char threadPriority2 = (char) ((Process.getThreadPriority(0) + 20) >> 6);
                        byte b38 = (byte) 0;
                        byte b39 = b38;
                        Object[] objArr48 = new Object[1];
                        G(b38, b39, (byte) (b39 | 8), objArr48);
                        objE7 = com.assaabloy.mobilekeys.api.internal.e.a(i95, iNormalizeMetaState2, threadPriority2, 899096927, false, (String) objArr48[0], null);
                    }
                    ((Field) objE7).set(null, objArr4);
                    try {
                        Long lValueOf6 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        objE8 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
                        if (objE8 == null) {
                            int capsMode2 = 1293 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                            int windowTouchSlop = 19 - (ViewConfiguration.getWindowTouchSlop() >> 8);
                            char c14 = (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                            byte b40 = (byte) 0;
                            Object[] objArr49 = new Object[1];
                            G(b40, b40, (byte) $$a.length, objArr49);
                            objE8 = com.assaabloy.mobilekeys.api.internal.e.a(capsMode2, windowTouchSlop, c14, 844058451, false, (String) objArr49[0], null);
                        }
                        ((Field) objE8).set(null, lValueOf6);
                    } catch (Exception unused4) {
                        throw new RuntimeException();
                    }
                }
            } else {
                if (str != null) {
                    i11 = i + 99;
                    g = i11 % 128;
                    i10 = 2;
                    if (i11 % 2 == 0) {
                        throw null;
                    }
                    length3 = str.length();
                } else {
                    i10 = 2;
                    length3 = 0;
                }
                Object[] objArr410 = new Object[i10];
                objArr410[1] = -1487337056;
                objArr410[0] = Integer.valueOf(length3);
                objE6 = com.assaabloy.mobilekeys.api.internal.e.e(1971195958);
                if (objE6 == null) {
                    int iLastIndexOf3 = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 1294;
                    int i96 = 20 - (SystemClock.elapsedRealtimeNanos() > r5 ? 1 : (SystemClock.elapsedRealtimeNanos() == r5 ? 0 : -1));
                    char cResolveSizeAndState2 = (char) View.resolveSizeAndState(0, 0, 0);
                    byte b310 = (byte) 0;
                    c2 = '\b';
                    Object[] objArr411 = new Object[1];
                    G(b310, b310, (byte) $$b, objArr411);
                    objE6 = com.assaabloy.mobilekeys.api.internal.e.a(iLastIndexOf3, i96, cResolveSizeAndState2, -753260241, false, (String) objArr411[0], new Class[]{cls, cls});
                } else {
                    c2 = '\b';
                }
                objArr4 = (Object[]) ((Method) objE6).invoke(null, objArr410);
                objE7 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
                if (objE7 == null) {
                    int i97 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1293;
                    int iNormalizeMetaState3 = KeyEvent.normalizeMetaState(0) + 19;
                    char threadPriority3 = (char) ((Process.getThreadPriority(0) + 20) >> 6);
                    byte b311 = (byte) 0;
                    byte b312 = b311;
                    Object[] objArr412 = new Object[1];
                    G(b311, b312, (byte) (b312 | 8), objArr412);
                    objE7 = com.assaabloy.mobilekeys.api.internal.e.a(i97, iNormalizeMetaState3, threadPriority3, 899096927, false, (String) objArr412[0], null);
                }
                ((Field) objE7).set(null, objArr4);
                Long lValueOf7 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                objE8 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
                if (objE8 == null) {
                    int capsMode3 = 1293 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                    int windowTouchSlop2 = 19 - (ViewConfiguration.getWindowTouchSlop() >> 8);
                    char c15 = (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                    byte b41 = (byte) 0;
                    Object[] objArr413 = new Object[1];
                    G(b41, b41, (byte) $$a.length, objArr413);
                    objE8 = com.assaabloy.mobilekeys.api.internal.e.a(capsMode3, windowTouchSlop2, c15, 844058451, false, (String) objArr413[0], null);
                }
                ((Field) objE8).set(null, lValueOf7);
            }
            Object obj = objArr4[1];
            int i98 = ((int[]) obj)[0];
            Object obj2 = objArr4[0];
            if (((int[]) obj2)[0] == i98) {
                Object[] objArr50 = {new int[1], new int[1], new int[1]};
                int i99 = ((int[]) objArr4[2])[0];
                int i100 = ((int[]) obj2)[0];
                int i101 = ((int[]) obj)[0];
                ((int[]) objArr50[0])[0] = i100;
                ((int[]) objArr50[1])[0] = i101;
                int i102 = ~((int) Process.getElapsedCpuTime());
                int i103 = i99 + (-958259508) + (((-201654419) | i102) * 184) + (((~(i102 | 331008877)) | (-481807251)) * 184);
                int i104 = (i103 << 13) ^ i103;
                int i105 = i104 ^ (i104 >>> 17);
                ((int[]) objArr50[2])[0] = i105 ^ (i105 << 5);
                Object objE19 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
                if (objE19 == null) {
                    int i106 = 1217 - (ExpandableListView.getPackedPositionForGroup(0) > r5 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == r5 ? 0 : -1));
                    int maxKeyCode4 = 19 - (KeyEvent.getMaxKeyCode() >> 16);
                    char maximumDrawingCacheSize = (char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                    byte b42 = (byte) 0;
                    byte b43 = b42;
                    Object[] objArr51 = new Object[1];
                    G(b42, b43, (byte) (b43 | 8), objArr51);
                    objE19 = com.assaabloy.mobilekeys.api.internal.e.a(i106, maxKeyCode4, maximumDrawingCacheSize, 1663354293, false, (String) objArr51[0], null);
                }
                long j10 = ((Field) objE19).getLong(null);
                char c16 = 7;
                if (j10 != -1 && j10 + 1955 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                    Object objE20 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
                    if (objE20 == null) {
                        int i107 = (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 1217;
                        int iAlpha = Color.alpha(0) + 19;
                        char c17 = (char) (1 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)));
                        byte b44 = (byte) 0;
                        Object[] objArr52 = new Object[1];
                        G(b44, b44, (byte) $$a.length, objArr52);
                        objE20 = com.assaabloy.mobilekeys.api.internal.e.a(i107, iAlpha, c17, 1662870441, false, (String) objArr52[0], null);
                    }
                    Object[] objArr53 = (Object[]) ((Field) objE20).get(null);
                    objArr5 = new Object[10];
                    objArr5[4] = new int[]{i};
                    objArr5[c2] = new int[]{i};
                    objArr5[9] = new int[1];
                    int i108 = ((int[]) objArr53[4])[0];
                    int i109 = ((int[]) objArr53[c2])[0];
                    String str11 = (String) objArr53[5];
                    String str12 = (String) objArr53[3];
                    String str13 = (String) objArr53[7];
                    String str14 = (String) objArr53[1];
                    String str15 = (String) objArr53[0];
                    String str16 = (String) objArr53[6];
                    String str17 = (String) objArr53[2];
                    objArr5[5] = str11;
                    objArr5[3] = str12;
                    objArr5[7] = str13;
                    objArr5[1] = str14;
                    objArr5[0] = str15;
                    objArr5[6] = str16;
                    objArr5[2] = str17;
                    int startElapsedRealtime2 = (int) Process.getStartElapsedRealtime();
                    int i110 = ~startElapsedRealtime2;
                    int i111 = ((((~((-706806377) | i110)) | (~(988098559 | startElapsedRealtime2))) * 988) - 535048818) + (((~(startElapsedRealtime2 | (-707076844))) | 270467 | (~(i110 | 988098559))) * 988) + 1337468817;
                    int i112 = (i111 << 13) ^ i111;
                    int i113 = i112 ^ (i112 >>> 17);
                    ((int[]) objArr5[9])[0] = i113 ^ (i113 << 5);
                    c16 = 7;
                } else {
                    Object[] objArr54 = {Integer.valueOf(str != null ? str.length() : 0), 0, 1337468817};
                    Object objE21 = com.assaabloy.mobilekeys.api.internal.e.e(249143945);
                    if (objE21 == null) {
                        int iRgb = Color.rgb(0, 0, 0) + 16778433;
                        int iArgb3 = 19 - Color.argb(0, 0, 0, 0);
                        char c18 = (char) (1 - (ViewConfiguration.getZoomControlsTimeout() > r5 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == r5 ? 0 : -1)));
                        byte b45 = (byte) 0;
                        Object[] objArr55 = new Object[1];
                        G(b45, b45, (byte) $$b, objArr55);
                        objE21 = com.assaabloy.mobilekeys.api.internal.e.a(iRgb, iArgb3, c18, -1463968880, false, (String) objArr55[0], new Class[]{cls, cls, cls});
                    }
                    objArr5 = (Object[]) ((Method) objE21).invoke(null, objArr54);
                    Object objE22 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
                    if (objE22 == null) {
                        int fadingEdgeLength2 = 1217 - (ViewConfiguration.getFadingEdgeLength() >> 16);
                        int mirror = AndroidCharacter.getMirror('0') - 29;
                        char edgeSlop = (char) (ViewConfiguration.getEdgeSlop() >> 16);
                        byte b46 = (byte) 0;
                        Object[] objArr56 = new Object[1];
                        G(b46, b46, (byte) $$a.length, objArr56);
                        objE22 = com.assaabloy.mobilekeys.api.internal.e.a(fadingEdgeLength2, mirror, edgeSlop, 1662870441, false, (String) objArr56[0], null);
                    }
                    ((Field) objE22).set(null, objArr5);
                    try {
                        Long lValueOf8 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        Object objE23 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
                        if (objE23 == null) {
                            int i114 = (ExpandableListView.getPackedPositionForGroup(0) > r5 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == r5 ? 0 : -1)) + 1217;
                            int iIndexOf8 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 19;
                            char modifierMetaStateMask = (char) ((-1) - ((byte) KeyEvent.getModifierMetaStateMask()));
                            byte b47 = (byte) 0;
                            byte b48 = b47;
                            Object[] objArr57 = new Object[1];
                            G(b47, b48, (byte) (b48 | 8), objArr57);
                            objE23 = com.assaabloy.mobilekeys.api.internal.e.a(i114, iIndexOf8, modifierMetaStateMask, 1663354293, false, (String) objArr57[0], null);
                        }
                        ((Field) objE23).set(null, lValueOf8);
                    } catch (Exception unused5) {
                        throw new RuntimeException();
                    }
                }
                if (((int[]) objArr5[4])[0] == ((int[]) objArr5[c2])[0]) {
                    Object[] objArr58 = new Object[10];
                    objArr58[4] = new int[]{i};
                    objArr58[c2] = new int[]{i};
                    objArr58[9] = new int[1];
                    int i115 = ((int[]) objArr5[9])[0];
                    int i116 = ((int[]) objArr5[4])[0];
                    int i117 = ((int[]) objArr5[c2])[0];
                    String str18 = (String) objArr5[5];
                    String str19 = (String) objArr5[3];
                    String str20 = (String) objArr5[c16];
                    String str21 = (String) objArr5[1];
                    String str22 = (String) objArr5[0];
                    String str23 = (String) objArr5[6];
                    String str24 = (String) objArr5[2];
                    objArr58[5] = str18;
                    objArr58[3] = str19;
                    objArr58[c16] = str20;
                    objArr58[1] = str21;
                    objArr58[0] = str22;
                    objArr58[6] = str23;
                    objArr58[2] = str24;
                    int startUptimeMillis = (int) Process.getStartUptimeMillis();
                    int i118 = ~((-714959723) | (~startUptimeMillis));
                    int i119 = i115 + ((((272794640 | i118) | (~(714959722 | startUptimeMillis))) * (-338)) - 1296323166) + (((~(startUptimeMillis | 987754362)) | i118) * 338);
                    int i120 = (i119 << 13) ^ i119;
                    int i121 = i120 ^ (i120 >>> 17);
                    ((int[]) objArr58[9])[0] = i121 ^ (i121 << 5);
                    return new com.assaabloy.mobilekeys.api.internal.q.n(context, str, str2);
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add((String) objArr5[5]);
                arrayList.add((String) objArr5[3]);
                arrayList.add((String) objArr5[c16]);
                arrayList.add((String) objArr5[1]);
                arrayList.add((String) objArr5[0]);
                arrayList.add((String) objArr5[6]);
                arrayList.add((String) objArr5[2]);
                throw null;
            }
            throw null;
        }
        throw new RuntimeException(String.valueOf(i77));
    }

    public final void a(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) throws Throwable {
        int iMyPid = Process.myPid();
        e(new Object[]{this, onSharedPreferenceChangeListener}, (int) Process.getStartUptimeMillis(), Process.myPid(), (int) Process.getStartElapsedRealtime(), iMyPid, 2064571017, -2064571016);
    }
}
