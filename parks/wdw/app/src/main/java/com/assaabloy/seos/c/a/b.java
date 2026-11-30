package com.assaabloy.seos.c.a;

import android.content.Context;
import android.content.ContextWrapper;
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
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import androidx.recyclerview.widget.RecyclerView;
import androidx.security.crypto.MasterKey;
import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.crypto.EccPrivateKey;
import com.assaabloy.seos.access.crypto.EcdsaSignature;
import com.assaabloy.seos.access.crypto.EncryptionAlgorithm;
import com.assaabloy.seos.access.crypto.SymmetricKey;
import com.assaabloy.seos.access.crypto.SymmetricKeyBc;
import com.assaabloy.seos.access.internal.util.FluentOutputStream;
import com.assaabloy.seos.access.internal.util.HexUtils;
import com.assaabloy.seos.c.j.l;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.k;
import com.e.b.n;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import org.bouncycastle.asn1.x9.X9ECParameters;
import org.bouncycastle.crypto.agreement.ECDHBasicAgreement;
import org.bouncycastle.crypto.digests.SHA256Digest;
import org.bouncycastle.crypto.ec.CustomNamedCurves;
import org.bouncycastle.crypto.params.ECDomainParameters;
import org.bouncycastle.crypto.params.ECPrivateKeyParameters;
import org.bouncycastle.crypto.params.ECPublicKeyParameters;
import org.bouncycastle.crypto.params.ParametersWithRandom;
import org.bouncycastle.crypto.signers.DSADigestSigner;
import org.bouncycastle.crypto.signers.ECDSASigner;
import org.bouncycastle.util.BigIntegers;

/* JADX INFO: loaded from: classes13.dex */
public class b implements EccPrivateKey {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final byte[] $$d = null;
    private static final int $$e = 0;
    private static final int $$f = 0;
    private static int $10;
    private static int $11;
    private static final X9ECParameters a;
    private static final byte[] b;
    public static final ECDomainParameters c;
    private static final byte[] d;
    private static final byte[] e;
    private static char f;
    private static char g;
    private static long h;
    private static char j;
    private static char k;
    private static int[] l;
    private static int m;
    private static int n;
    private static int o;
    private static int t;
    private final ECPrivateKeyParameters i;

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0025). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$g(short r5, byte r6, int r7) {
        /*
            byte[] r0 = com.assaabloy.seos.c.a.b.$$c
            int r7 = r7 * 4
            int r7 = r7 + 1
            int r6 = 122 - r6
            int r5 = r5 * 4
            int r5 = r5 + 4
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L15
            r4 = r6
            r6 = r7
            r3 = r2
            goto L25
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r6
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r7) goto L23
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L23:
            r4 = r0[r5]
        L25:
            int r6 = r6 + r4
            int r5 = r5 + 1
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.a.b.$$g(short, byte, int):java.lang.String");
    }

    /* JADX WARN: Code duplicated, block: B:12:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:22:0x01a1 A[Catch: all -> 0x1200, TryCatch #0 {all -> 0x1200, blocks: (B:145:0x0d25, B:147:0x0d40, B:149:0x0d7a, B:20:0x018b, B:22:0x01a1, B:23:0x01d4), top: B:189:0x018b }] */
    /* JADX WARN: Code duplicated, block: B:26:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:31:0x023b  */
    /* JADX WARN: Code duplicated, block: B:32:0x0279  */
    static {
        Object objE;
        Object[] objArr;
        Object objE2;
        Object objE3;
        Object[] objArr2;
        char c2;
        Object[] objArr3;
        Object[] objArr4;
        Object[] objArr5;
        char c3;
        init$2();
        $10 = 0;
        $11 = 1;
        init$1();
        init$0();
        n = 0;
        t = 1;
        m = 0;
        o = 1;
        c();
        d();
        Object[] objArr6 = new Object[1];
        p("戈维寫㓂ᇊ\uf2bf쾿꣢薞暑䌹屋㥴ᩍ\uf757퀱괴踉欓䐏\u20f6㷭", (ViewConfiguration.getTouchSlop() >> 8) + 7411, objArr6);
        String strIntern = ((String) objArr6[0]).intern();
        Object[] objArr7 = new Object[1];
        q("油紶鮩嚗诬鞙ꃽꜜ摶ؒ抄뗺熈쀯曇埿", View.MeasureSpec.getSize(0) + 15, objArr7);
        String strIntern2 = ((String) objArr7[0]).intern();
        Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
        if (objE4 == null) {
            int bitsPerPixel = 1292 - ImageFormat.getBitsPerPixel(0);
            int offsetBefore = 19 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
            char cAlpha = (char) Color.alpha(0);
            byte length = (byte) $$a.length;
            Object[] objArr8 = new Object[1];
            r((byte) 0, length, (byte) (length - 4), objArr8);
            objE4 = com.assaabloy.mobilekeys.api.internal.e.a(bitsPerPixel, offsetBefore, cAlpha, 844058451, false, (String) objArr8[0], null);
        }
        long j2 = ((Field) objE4).getLong(null);
        long j3 = 1893;
        Class cls = Integer.TYPE;
        char c4 = 3;
        int i = 2;
        if (j2 != -1) {
            int i2 = t + 79;
            n = i2 % 128;
            if (i2 % 2 == 0 ? j2 + 1893 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue() : j2 % 1893 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                j3 = 1893;
                try {
                    Object[] objArr9 = {0, -557087253};
                    objE = com.assaabloy.mobilekeys.api.internal.e.e(1971195958);
                    if (objE == null) {
                        int offsetAfter = 1293 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0);
                        int iBlue = 19 - Color.blue(0);
                        char cMyTid = (char) (Process.myTid() >> 22);
                        byte b2 = (byte) 0;
                        Object[] objArr10 = new Object[1];
                        r(b2, (byte) (b2 | 7), b2, objArr10);
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(offsetAfter, iBlue, cMyTid, -753260241, false, (String) objArr10[0], new Class[]{cls, cls});
                    }
                    objArr = (Object[]) ((Method) objE).invoke(null, objArr9);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
                    if (objE2 == null) {
                        int iKeyCodeFromString = 1293 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING);
                        int iRgb = Color.rgb(0, 0, 0) + 16777235;
                        char pressedStateDuration = (char) (ViewConfiguration.getPressedStateDuration() >> 16);
                        byte b3 = (byte) 0;
                        Object[] objArr11 = new Object[1];
                        r(b3, (byte) (b3 | 8), b3, objArr11);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iKeyCodeFromString, iRgb, pressedStateDuration, 899096927, false, (String) objArr11[0], null);
                    }
                    ((Field) objE2).set(null, objArr);
                    try {
                        Long lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
                        if (objE3 == null) {
                            int mode = View.MeasureSpec.getMode(0) + 1293;
                            int iMyTid = (Process.myTid() >> 22) + 19;
                            char threadPriority = (char) ((Process.getThreadPriority(0) + 20) >> 6);
                            byte length2 = (byte) $$a.length;
                            Object[] objArr12 = new Object[1];
                            r((byte) 0, length2, (byte) (length2 - 4), objArr12);
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(mode, iMyTid, threadPriority, 844058451, false, (String) objArr12[0], null);
                        }
                        ((Field) objE3).set(null, lValueOf);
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
                Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
                if (objE5 == null) {
                    int fadingEdgeLength = (ViewConfiguration.getFadingEdgeLength() >> 16) + 1293;
                    int maximumDrawingCacheSize = 19 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                    char longPressTimeout = (char) (ViewConfiguration.getLongPressTimeout() >> 16);
                    byte b4 = (byte) 0;
                    Object[] objArr13 = new Object[1];
                    r(b4, (byte) (b4 | 8), b4, objArr13);
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(fadingEdgeLength, maximumDrawingCacheSize, longPressTimeout, 899096927, false, (String) objArr13[0], null);
                }
                Object[] objArr14 = (Object[]) ((Field) objE5).get(null);
                objArr = new Object[]{new int[]{i}, new int[]{i}, new int[1]};
                int i3 = ((int[]) objArr14[0])[0];
                int i4 = ((int[]) objArr14[1])[0];
                int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
                int i5 = (((-1997052312) + (((~(275409553 | iFreeMemory)) | (-858928895)) * (-964))) + (((~((~iFreeMemory) | 275409553)) | (-863665920)) * (-964))) - 557087253;
                int i10 = (i5 << 13) ^ i5;
                int i11 = i10 ^ (i10 >>> 17);
                ((int[]) objArr[2])[0] = i11 ^ (i11 << 5);
                c4 = 3;
                i = 2;
            }
        } else {
            j3 = 1893;
            Object[] objArr15 = {0, -557087253};
            objE = com.assaabloy.mobilekeys.api.internal.e.e(1971195958);
            if (objE == null) {
                int offsetAfter2 = 1293 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0);
                int iBlue2 = 19 - Color.blue(0);
                char cMyTid2 = (char) (Process.myTid() >> 22);
                byte b5 = (byte) 0;
                Object[] objArr16 = new Object[1];
                r(b5, (byte) (b5 | 7), b5, objArr16);
                objE = com.assaabloy.mobilekeys.api.internal.e.a(offsetAfter2, iBlue2, cMyTid2, -753260241, false, (String) objArr16[0], new Class[]{cls, cls});
            }
            objArr = (Object[]) ((Method) objE).invoke(null, objArr15);
            objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
            if (objE2 == null) {
                int iKeyCodeFromString2 = 1293 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING);
                int iRgb2 = Color.rgb(0, 0, 0) + 16777235;
                char pressedStateDuration2 = (char) (ViewConfiguration.getPressedStateDuration() >> 16);
                byte b10 = (byte) 0;
                Object[] objArr17 = new Object[1];
                r(b10, (byte) (b10 | 8), b10, objArr17);
                objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iKeyCodeFromString2, iRgb2, pressedStateDuration2, 899096927, false, (String) objArr17[0], null);
            }
            ((Field) objE2).set(null, objArr);
            Long lValueOf2 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
            objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
            if (objE3 == null) {
                int mode2 = View.MeasureSpec.getMode(0) + 1293;
                int iMyTid2 = (Process.myTid() >> 22) + 19;
                char threadPriority2 = (char) ((Process.getThreadPriority(0) + 20) >> 6);
                byte length3 = (byte) $$a.length;
                Object[] objArr18 = new Object[1];
                r((byte) 0, length3, (byte) (length3 - 4), objArr18);
                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(mode2, iMyTid2, threadPriority2, 844058451, false, (String) objArr18[0], null);
            }
            ((Field) objE3).set(null, lValueOf2);
        }
        Object obj = objArr[1];
        int i12 = ((int[]) obj)[0];
        Object obj2 = objArr[0];
        int i13 = ((int[]) obj2)[0];
        if (i13 != i12) {
            throw new RuntimeException(String.valueOf(i13));
        }
        n = (t + 93) % 128;
        Object[] objArr19 = {new int[1], new int[1], new int[1]};
        int i14 = ((int[]) objArr[i])[0];
        int i15 = ((int[]) obj2)[0];
        int i16 = ((int[]) obj)[0];
        ((int[]) objArr19[0])[0] = i15;
        ((int[]) objArr19[1])[0] = i16;
        int i17 = ~((~((int) SystemClock.elapsedRealtime())) | 123754059);
        int i18 = i14 + ((67108938 | i17) * (-374)) + 202019602 + ((i17 | 56645121) * 374);
        int i19 = (i18 << 13) ^ i18;
        int i20 = i19 ^ (i19 >>> 17);
        ((int[]) objArr19[i])[0] = i20 ^ (i20 << 5);
        Object objE6 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
        if (objE6 == null) {
            int iArgb = 1105 - Color.argb(0, 0, 0, 0);
            int touchSlop = 18 - (ViewConfiguration.getTouchSlop() >> 8);
            char touchSlop2 = (char) ((ViewConfiguration.getTouchSlop() >> 8) + 3186);
            byte b11 = (byte) 0;
            Object[] objArr20 = new Object[1];
            r(b11, (byte) (b11 | 8), b11, objArr20);
            objE6 = com.assaabloy.mobilekeys.api.internal.e.a(iArgb, touchSlop, touchSlop2, -335408735, false, (String) objArr20[0], null);
        }
        long j4 = ((Field) objE6).getLong(null);
        long j5 = 0;
        if (j4 == -1 || j4 + j3 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            j5 = 0;
            Object[] objArr21 = new Object[1];
            q("楨\ued70業\uddbaꧤ\uaad1逫儬鮩嚗쥾㪋\u009eૢᡒ텄ꭃ쌬地䩧䏌\ue2b0\uf625ꔆꎞꀙ", 26 - View.MeasureSpec.getSize(0), objArr21);
            Class<?> cls2 = Class.forName(((String) objArr21[0]).intern());
            Object[] objArr22 = new Object[1];
            p("戊ᮏ鄽ຢ葀㷘뭯ㄭ꺁\u2432\uddbb孑탮乿쐗綝זּ烄", (ViewConfiguration.getKeyRepeatDelay() >> 16) + 31123, objArr22);
            Context applicationContext = (Context) cls2.getMethod(((String) objArr22[0]).intern(), null).invoke(null, null);
            if (applicationContext != null) {
                applicationContext = ((applicationContext instanceof ContextWrapper) && ((ContextWrapper) applicationContext).getBaseContext() == null) ? null : applicationContext.getApplicationContext();
            }
            try {
                Object[] objArr23 = new Object[4];
                objArr23[c4] = -1845229651;
                objArr23[i] = 0;
                objArr23[1] = 0;
                objArr23[0] = applicationContext;
                Object[] objArr24 = new Object[1];
                p("戊⽇\uf886薄圌\ue05f궜经ࠀ핂暏㏍ﴜ踊宔\ue4c3똖䍋ೕ\ud9db欞㑟솚鋍専\ue91e몐䟝ᄘꉙ澖㣘쨭靻⃥\uedcb뼦䡩ᖆꛠ瀕㵥캱鯯┬\uf66a莦䳪Ḕꭷ璿ǿ팞鱹⦭\ufaea萸其\ue2ba꿱礴\u0a60ힲ惓㉑ﾋ裃娋\ue743낋緊༺\ud84e斣㛂쀐赁", 19777 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), objArr24);
                Class<?> cls3 = Class.forName(((String) objArr24[0]).intern());
                byte b12 = $$d[190];
                Object[] objArr25 = new Object[1];
                s(b12, (byte) (b12 + 4), (short) 322, objArr25);
                String str = (String) objArr25[0];
                Object[] objArr26 = new Object[1];
                u(new int[]{-267673131, -538330984, 239225690, -26555534, -1389135000, 1075266068, 318386255, -686992442, 1782354910, -572224026, 2059518915, 566294249}, 22 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0), objArr26);
                objArr2 = (Object[]) cls3.getMethod(str, Class.forName((String) objArr26[0]), cls, cls, cls).invoke(null, objArr23);
                if (applicationContext != null) {
                    Object objE7 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                    if (objE7 == null) {
                        int maximumDrawingCacheSize2 = 1105 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                        int mode3 = 18 - View.MeasureSpec.getMode(0);
                        char bitsPerPixel2 = (char) (3185 - ImageFormat.getBitsPerPixel(0));
                        byte b13 = (byte) 0;
                        byte b14 = (byte) (b13 + 5);
                        Object[] objArr27 = new Object[1];
                        r(b13, b14, (byte) (b14 - 5), objArr27);
                        objE7 = com.assaabloy.mobilekeys.api.internal.e.a(maximumDrawingCacheSize2, mode3, bitsPerPixel2, -319531486, false, (String) objArr27[0], null);
                    }
                    ((Field) objE7).set(null, objArr2);
                    try {
                        Long lValueOf3 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        Object objE8 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                        if (objE8 == null) {
                            int gidForName = Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 1106;
                            int iRed = 18 - Color.red(0);
                            char cNormalizeMetaState = (char) (3186 - KeyEvent.normalizeMetaState(0));
                            byte b15 = (byte) 0;
                            Object[] objArr28 = new Object[1];
                            r(b15, (byte) (b15 | 8), b15, objArr28);
                            objE8 = com.assaabloy.mobilekeys.api.internal.e.a(gidForName, iRed, cNormalizeMetaState, -335408735, false, (String) objArr28[0], null);
                        }
                        ((Field) objE8).set(null, lValueOf3);
                    } catch (Exception unused2) {
                        throw new RuntimeException();
                    }
                }
            } catch (Throwable th3) {
                Throwable cause2 = th3.getCause();
                if (cause2 == null) {
                    throw th3;
                }
                throw cause2;
            }
        } else {
            Object objE9 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
            if (objE9 == null) {
                int packedPositionGroup = ExpandableListView.getPackedPositionGroup(0L) + 1105;
                int i21 = 17 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1));
                char threadPriority3 = (char) (((Process.getThreadPriority(0) + 20) >> 6) + 3186);
                byte b16 = (byte) 0;
                byte b17 = (byte) (b16 + 5);
                c3 = 0;
                Object[] objArr29 = new Object[1];
                r(b16, b17, (byte) (b17 - 5), objArr29);
                objE9 = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionGroup, i21, threadPriority3, -319531486, false, (String) objArr29[0], null);
            } else {
                c3 = 0;
            }
            Object[] objArr30 = (Object[]) ((Field) objE9).get(null);
            objArr2 = new Object[4];
            int[] iArr = new int[1];
            objArr2[c3] = iArr;
            int[] iArr2 = new int[1];
            objArr2[1] = iArr2;
            objArr2[c4] = new int[1];
            int i22 = ((int[]) objArr30[c3])[c3];
            int i23 = ((int[]) objArr30[1])[c3];
            String str2 = (String) objArr30[i];
            iArr[c3] = i22;
            iArr2[c3] = i23;
            objArr2[i] = str2;
            int iNextInt = new Random().nextInt(1140995237);
            int i24 = ~iNextInt;
            int i25 = (((913374328 + ((iNextInt | 589816927) * 140)) + (((~(589816927 | i24)) | 135791104) * (-280))) + (((~(iNextInt | (-135791105))) | ((~(137896517 | i24)) | 587711514)) * 140)) - 1845229651;
            int i26 = (i25 << 13) ^ i25;
            int i27 = i26 ^ (i26 >>> 17);
            ((int[]) objArr2[c4])[c3] = i27 ^ (i27 << 5);
        }
        int i28 = ((int[]) objArr2[1])[0];
        int i29 = ((int[]) objArr2[0])[0];
        if (i29 != i28) {
            throw new RuntimeException(String.valueOf(i29));
        }
        Object[] objArr31 = new Object[4];
        objArr31[0] = new int[]{i};
        objArr31[1] = new int[]{i};
        objArr31[c4] = new int[1];
        int i30 = ((int[]) objArr2[c4])[0];
        int i31 = ((int[]) objArr2[0])[0];
        int i32 = ((int[]) objArr2[1])[0];
        objArr31[i] = (String) objArr2[i];
        int iNextInt2 = new Random().nextInt();
        int i33 = ~iNextInt2;
        int i34 = i30 + 1752089220 + (((~(116321599 | i33)) | (~((-844035045) | i33)) | 805311168) * (-1136)) + (((~(i33 | (-77597724))) | (~((-844035045) | iNextInt2)) | (~(116321599 | iNextInt2))) * (-568)) + (((~(iNextInt2 | (-805311169))) | (~(i33 | (-116321600))) | (~(844035044 | i33))) * 568);
        int i35 = (i34 << 13) ^ i34;
        int i36 = i35 ^ (i35 >>> 17);
        ((int[]) objArr31[c4])[0] = i36 ^ (i36 << 5);
        Object objE10 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
        if (objE10 == null) {
            int iIndexOf = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 1106;
            int iAlpha = Color.alpha(0) + 18;
            char fadingEdgeLength2 = (char) (3186 - (ViewConfiguration.getFadingEdgeLength() >> 16));
            byte b18 = (byte) 0;
            Object[] objArr32 = new Object[1];
            r(b18, (byte) (b18 | 6), b18, objArr32);
            objE10 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf, iAlpha, fadingEdgeLength2, -320442717, false, (String) objArr32[0], null);
        }
        long j10 = ((Field) objE10).getLong(null);
        if (j10 == -1 || j10 + 1861 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            c2 = 5;
            Object[] objArr33 = new Object[i];
            objArr33[1] = -837863203;
            objArr33[0] = 0;
            byte[] bArr = $$d;
            Object[] objArr34 = new Object[1];
            s(bArr[8], (byte) (-bArr[22]), bArr[190], objArr34);
            Class<?> cls4 = Class.forName((String) objArr34[0]);
            Object[] objArr35 = new Object[1];
            s(bArr[190], bArr[5], (short) 226, objArr35);
            objArr3 = (Object[]) cls4.getMethod((String) objArr35[0], cls, cls).invoke(null, objArr33);
            Object objE11 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
            if (objE11 == null) {
                int iMyPid = 1105 - (Process.myPid() >> 22);
                int defaultSize = View.getDefaultSize(0, 0) + 18;
                char mode4 = (char) (View.MeasureSpec.getMode(0) + 3186);
                byte b19 = (byte) 0;
                byte b20 = b19;
                Object[] objArr36 = new Object[1];
                r(b19, b20, b20, objArr36);
                objE11 = com.assaabloy.mobilekeys.api.internal.e.a(iMyPid, defaultSize, mode4, -323822119, false, (String) objArr36[0], null);
            }
            ((Field) objE11).set(null, objArr3);
            try {
                Long lValueOf4 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                Object objE12 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                if (objE12 == null) {
                    int modifierMetaStateMask = ((byte) KeyEvent.getModifierMetaStateMask()) + 1106;
                    int iAlpha2 = Color.alpha(0) + 18;
                    char scrollBarFadeDuration = (char) (3186 - (ViewConfiguration.getScrollBarFadeDuration() >> 16));
                    byte b21 = (byte) 0;
                    Object[] objArr37 = new Object[1];
                    r(b21, (byte) (b21 | 6), b21, objArr37);
                    objE12 = com.assaabloy.mobilekeys.api.internal.e.a(modifierMetaStateMask, iAlpha2, scrollBarFadeDuration, -320442717, false, (String) objArr37[0], null);
                }
                ((Field) objE12).set(null, lValueOf4);
            } catch (Exception unused3) {
                throw new RuntimeException();
            }
        } else {
            n = (t + 93) % 128;
            Object objE13 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
            if (objE13 == null) {
                int absoluteGravity = Gravity.getAbsoluteGravity(0, 0) + 1105;
                int iLastIndexOf = 17 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0);
                char cIndexOf = (char) (3186 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0));
                byte b22 = (byte) 0;
                byte b23 = b22;
                c2 = 5;
                Object[] objArr38 = new Object[1];
                r(b22, b23, b23, objArr38);
                objE13 = com.assaabloy.mobilekeys.api.internal.e.a(absoluteGravity, iLastIndexOf, cIndexOf, -323822119, false, (String) objArr38[0], null);
            } else {
                c2 = 5;
            }
            Object[] objArr39 = (Object[]) ((Field) objE13).get(null);
            objArr3 = new Object[4];
            objArr3[0] = new int[]{i};
            objArr3[1] = new int[]{i};
            objArr3[c4] = new int[1];
            int i37 = ((int[]) objArr39[0])[0];
            int i38 = ((int[]) objArr39[1])[0];
            objArr3[i] = (String) objArr39[i];
            int i39 = ~((int) Thread.currentThread().getId());
            int i40 = (((-27574076) + (((~(i39 | (-555356241))) | (~((-168157185) | i39))) * (-184))) + (((2100010 | (~((-170257195) | i39))) | (~((-557456251) | i39))) * 184)) - 468977523;
            int i41 = (i40 << 13) ^ i40;
            int i42 = i41 ^ (i41 >>> 17);
            ((int[]) objArr3[c4])[0] = i42 ^ (i42 << 5);
        }
        if (((int[]) objArr3[0])[0] != ((int[]) objArr3[1])[0]) {
            new ArrayList().add((String) objArr3[2]);
            throw null;
        }
        Object[] objArr40 = new Object[4];
        objArr40[0] = new int[]{i};
        objArr40[1] = new int[]{i};
        objArr40[c4] = new int[1];
        int i43 = ((int[]) objArr3[c4])[0];
        int i44 = ((int[]) objArr3[0])[0];
        int i45 = ((int[]) objArr3[1])[0];
        objArr40[2] = (String) objArr3[2];
        int i46 = (int) Runtime.getRuntime().totalMemory();
        int i47 = i43 + 1862069710 + ((~((-673030163) | i46)) * 623) + (((~i46) | 33708168) * (-623)) + (((~(i46 | 44195725)) | (~((-683517720) | i46)) | 673030162) * 623);
        int i48 = (i47 << 13) ^ i47;
        int i49 = i48 ^ (i48 >>> 17);
        ((int[]) objArr40[c4])[0] = i49 ^ (i49 << 5);
        t = (n + 77) % 128;
        Object objE14 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
        if (objE14 == null) {
            int bitsPerPixel3 = 1104 - ImageFormat.getBitsPerPixel(0);
            int jumpTapTimeout = 18 - (ViewConfiguration.getJumpTapTimeout() >> 16);
            char capsMode = (char) (TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 3186);
            byte b24 = (byte) 0;
            Object[] objArr41 = new Object[1];
            r(b24, (byte) (b24 | 7), b24, objArr41);
            objE14 = com.assaabloy.mobilekeys.api.internal.e.a(bitsPerPixel3, jumpTapTimeout, capsMode, -334464736, false, (String) objArr41[0], null);
        }
        long j11 = ((Field) objE14).getLong(null);
        if (j11 == -1 || j11 + 1877 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            Object[] objArr42 = new Object[1];
            q("楨\ued70業\uddbaꧤ\uaad1逫儬鮩嚗쥾㪋\u009eૢᡒ텄ꭃ쌬地䩧䏌\ue2b0\uf625ꔆꎞꀙ", 26 - (ViewConfiguration.getTapTimeout() >> 16), objArr42);
            Class<?> cls5 = Class.forName(((String) objArr42[0]).intern());
            Object[] objArr43 = new Object[1];
            p("戊ᮏ鄽ຢ葀㷘뭯ㄭ꺁\u2432\uddbb孑탮乿쐗綝זּ烄", (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 31123, objArr43);
            Context applicationContext2 = (Context) cls5.getMethod(((String) objArr43[0]).intern(), null).invoke(null, null);
            if (applicationContext2 != null) {
                if ((applicationContext2 instanceof ContextWrapper) && ((ContextWrapper) applicationContext2).getBaseContext() == null) {
                    applicationContext2 = null;
                } else {
                    applicationContext2 = applicationContext2.getApplicationContext();
                }
            }
            Object[] objArr44 = new Object[c4];
            objArr44[2] = -1613345337;
            objArr44[1] = 0;
            objArr44[0] = applicationContext2;
            Object[] objArr45 = new Object[1];
            p("戊㽣\ud8ce穨វ냣剄\uefcb褠⪆쟷慑ʬ\udc66禜\u1ae7둖冯\uf35d豷⧮쭃撢؉ꍢ粚Ṉ뮡唈\uf675鏞ⴼ캭栟ԭ꛶䀨ᶄ뻓填\uf5d5霥", 23908 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING), objArr45);
            Class<?> cls6 = Class.forName(((String) objArr45[0]).intern());
            byte[] bArr2 = $$d;
            Object[] objArr46 = new Object[1];
            s(bArr2[190], (byte) (-bArr2[22]), (short) 85, objArr46);
            String str3 = (String) objArr46[0];
            Object[] objArr47 = new Object[1];
            u(new int[]{-267673131, -538330984, 239225690, -26555534, -1389135000, 1075266068, 318386255, -686992442, 1782354910, -572224026, 2059518915, 566294249}, 23 - Color.green(0), objArr47);
            objArr4 = (Object[]) cls6.getMethod(str3, Class.forName((String) objArr47[0]), cls, cls).invoke(null, objArr44);
            if (applicationContext2 != null) {
                Object objE15 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                if (objE15 == null) {
                    int capsMode2 = TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 1105;
                    int tapTimeout = 18 - (ViewConfiguration.getTapTimeout() >> 16);
                    char offsetAfter3 = (char) (3186 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0));
                    byte length4 = (byte) $$a.length;
                    Object[] objArr48 = new Object[1];
                    r((byte) 0, length4, (byte) (length4 - 4), objArr48);
                    objE15 = com.assaabloy.mobilekeys.api.internal.e.a(capsMode2, tapTimeout, offsetAfter3, -319111259, false, (String) objArr48[0], null);
                }
                ((Field) objE15).set(null, objArr4);
                try {
                    Long lValueOf5 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    Object objE16 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                    if (objE16 == null) {
                        int offsetBefore2 = 1105 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
                        int maxKeyCode = (KeyEvent.getMaxKeyCode() >> 16) + 18;
                        char cRed = (char) (Color.red(0) + 3186);
                        byte b25 = (byte) 0;
                        Object[] objArr49 = new Object[1];
                        r(b25, (byte) (b25 | 7), b25, objArr49);
                        objE16 = com.assaabloy.mobilekeys.api.internal.e.a(offsetBefore2, maxKeyCode, cRed, -334464736, false, (String) objArr49[0], null);
                    }
                    ((Field) objE16).set(null, lValueOf5);
                } catch (Exception unused4) {
                    throw new RuntimeException();
                }
            }
        } else {
            Object objE17 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
            if (objE17 == null) {
                int i50 = 1106 - (ViewConfiguration.getZoomControlsTimeout() > j5 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == j5 ? 0 : -1));
                int iLastIndexOf2 = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 19;
                char scrollBarSize = (char) (3186 - (ViewConfiguration.getScrollBarSize() >> 8));
                byte length5 = (byte) $$a.length;
                Object[] objArr50 = new Object[1];
                r((byte) 0, length5, (byte) (length5 - 4), objArr50);
                objE17 = com.assaabloy.mobilekeys.api.internal.e.a(i50, iLastIndexOf2, scrollBarSize, -319111259, false, (String) objArr50[0], null);
            }
            Object[] objArr51 = (Object[]) ((Field) objE17).get(null);
            objArr4 = new Object[4];
            objArr4[0] = new int[]{i};
            objArr4[1] = new int[]{i};
            objArr4[c4] = new int[1];
            int i51 = ((int[]) objArr51[0])[0];
            int i52 = ((int[]) objArr51[1])[0];
            objArr4[2] = (String) objArr51[2];
            int iNextInt3 = new Random().nextInt(728073622);
            int i53 = (((((~(iNextInt3 | 1034599417)) | (-306885973)) * 56) + 811446756) + (((~((~iNextInt3) | (-306885973))) | 1034599417) * 56)) - 1613345337;
            int i54 = (i53 << 13) ^ i53;
            int i55 = i54 ^ (i54 >>> 17);
            ((int[]) objArr4[c4])[0] = i55 ^ (i55 << 5);
        }
        if (((int[]) objArr4[0])[0] != ((int[]) objArr4[1])[0]) {
            throw null;
        }
        t = (n + 29) % 128;
        Object[] objArr52 = {new int[]{i}, new int[]{i}, str, new int[1]};
        int i56 = ((int[]) objArr4[3])[0];
        int i57 = ((int[]) objArr4[0])[0];
        int i58 = ((int[]) objArr4[1])[0];
        String str4 = (String) objArr4[2];
        int iNextInt4 = new Random().nextInt();
        int i59 = ~((-970318067) | iNextInt4);
        int i60 = ~iNextInt4;
        int i61 = i56 + 1993162916 + ((i59 | (~((-242604622) | i60))) * (-1808)) + (((~((-830480563) | iNextInt4)) | (~(i60 | (-102767118)))) * 904) + (((~(iNextInt4 | 242604621)) | 139837504 | (~(970318066 | i60))) * 904);
        int i62 = (i61 << 13) ^ i61;
        int i63 = i62 ^ (i62 >>> 17);
        ((int[]) objArr52[3])[0] = i63 ^ (i63 << 5);
        n = (t + 65) % 128;
        Object objE18 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
        if (objE18 == null) {
            int tapTimeout2 = (ViewConfiguration.getTapTimeout() >> 16) + 1217;
            int offsetAfter4 = 19 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0);
            char tapTimeout3 = (char) (ViewConfiguration.getTapTimeout() >> 16);
            byte b26 = (byte) 0;
            Object[] objArr53 = new Object[1];
            r(b26, (byte) (b26 | 8), b26, objArr53);
            objE18 = com.assaabloy.mobilekeys.api.internal.e.a(tapTimeout2, offsetAfter4, tapTimeout3, 1663354293, false, (String) objArr53[0], null);
        }
        long j12 = ((Field) objE18).getLong(null);
        char c5 = '\t';
        if (j12 == -1 || j12 + 1983 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            Object[] objArr54 = {0, 0, -827854993};
            Object objE19 = com.assaabloy.mobilekeys.api.internal.e.e(249143945);
            if (objE19 == null) {
                int deadChar = KeyEvent.getDeadChar(0, 0) + 1217;
                int iIndexOf2 = 19 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0);
                char c10 = (char) (ExpandableListView.getPackedPositionForGroup(0) > j5 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == j5 ? 0 : -1));
                byte b27 = (byte) 0;
                Object[] objArr55 = new Object[1];
                r(b27, (byte) (b27 | 7), b27, objArr55);
                objE19 = com.assaabloy.mobilekeys.api.internal.e.a(deadChar, iIndexOf2, c10, -1463968880, false, (String) objArr55[0], new Class[]{cls, cls, cls});
            }
            objArr5 = (Object[]) ((Method) objE19).invoke(null, objArr54);
            Object objE20 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
            if (objE20 == null) {
                int i64 = 1218 - (Process.getElapsedCpuTime() > j5 ? 1 : (Process.getElapsedCpuTime() == j5 ? 0 : -1));
                int iResolveSize = View.resolveSize(0, 0) + 19;
                char gidForName2 = (char) ((-1) - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING));
                byte length6 = (byte) $$a.length;
                Object[] objArr56 = new Object[1];
                r((byte) 0, length6, (byte) (length6 - 4), objArr56);
                objE20 = com.assaabloy.mobilekeys.api.internal.e.a(i64, iResolveSize, gidForName2, 1662870441, false, (String) objArr56[0], null);
            }
            ((Field) objE20).set(null, objArr5);
            try {
                Long lValueOf6 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                Object objE21 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
                if (objE21 == null) {
                    int iGreen = Color.green(0) + 1217;
                    int iIndexOf3 = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 20;
                    char packedPositionType = (char) ExpandableListView.getPackedPositionType(j5);
                    byte b28 = (byte) 0;
                    Object[] objArr57 = new Object[1];
                    r(b28, (byte) (b28 | 8), b28, objArr57);
                    objE21 = com.assaabloy.mobilekeys.api.internal.e.a(iGreen, iIndexOf3, packedPositionType, 1663354293, false, (String) objArr57[0], null);
                }
                ((Field) objE21).set(null, lValueOf6);
            } catch (Exception unused5) {
                throw new RuntimeException();
            }
        } else {
            Object objE22 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
            if (objE22 == null) {
                int bitsPerPixel4 = 1216 - ImageFormat.getBitsPerPixel(0);
                int i65 = (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 18;
                char doubleTapTimeout = (char) (ViewConfiguration.getDoubleTapTimeout() >> 16);
                byte length7 = (byte) $$a.length;
                Object[] objArr58 = new Object[1];
                r((byte) 0, length7, (byte) (length7 - 4), objArr58);
                objE22 = com.assaabloy.mobilekeys.api.internal.e.a(bitsPerPixel4, i65, doubleTapTimeout, 1662870441, false, (String) objArr58[0], null);
            }
            Object[] objArr59 = (Object[]) ((Field) objE22).get(null);
            objArr5 = new Object[10];
            objArr5[4] = new int[]{i};
            objArr5[8] = new int[]{i};
            objArr5[9] = new int[1];
            int i66 = ((int[]) objArr59[4])[0];
            int i67 = ((int[]) objArr59[8])[0];
            String str5 = (String) objArr59[c2];
            String str6 = (String) objArr59[3];
            String str7 = (String) objArr59[7];
            String str8 = (String) objArr59[1];
            String str9 = (String) objArr59[0];
            String str10 = (String) objArr59[6];
            String str11 = (String) objArr59[2];
            objArr5[c2] = str5;
            objArr5[3] = str6;
            objArr5[7] = str7;
            objArr5[1] = str8;
            objArr5[0] = str9;
            objArr5[6] = str10;
            objArr5[2] = str11;
            int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
            int i68 = ((1793211846 + (((~(iMaxMemory | 13458156)) | (-987758591)) * 305)) + (((~((~iMaxMemory) | 13458156)) | (-974910871)) * 305)) - 827854993;
            int i69 = (i68 << 13) ^ i68;
            int i70 = i69 ^ (i69 >>> 17);
            ((int[]) objArr5[9])[0] = i70 ^ (i70 << 5);
            c5 = '\t';
        }
        if (((int[]) objArr5[4])[0] != ((int[]) objArr5[8])[0]) {
            ArrayList arrayList = new ArrayList();
            arrayList.add((String) objArr5[c2]);
            arrayList.add((String) objArr5[3]);
            arrayList.add((String) objArr5[7]);
            arrayList.add((String) objArr5[1]);
            arrayList.add((String) objArr5[0]);
            arrayList.add((String) objArr5[6]);
            arrayList.add((String) objArr5[2]);
            throw null;
        }
        Object[] objArr60 = new Object[10];
        objArr60[4] = new int[]{i};
        objArr60[8] = new int[]{i};
        objArr60[c5] = new int[1];
        int i71 = ((int[]) objArr5[c5])[0];
        int i72 = ((int[]) objArr5[4])[0];
        int i73 = ((int[]) objArr5[8])[0];
        String str12 = (String) objArr5[c2];
        String str13 = (String) objArr5[3];
        String str14 = (String) objArr5[7];
        String str15 = (String) objArr5[1];
        String str16 = (String) objArr5[0];
        String str17 = (String) objArr5[6];
        String str18 = (String) objArr5[2];
        objArr60[c2] = str12;
        objArr60[3] = str13;
        objArr60[7] = str14;
        objArr60[1] = str15;
        objArr60[0] = str16;
        objArr60[6] = str17;
        objArr60[2] = str18;
        int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
        int i74 = ~iElapsedRealtime;
        int i75 = ~(1017255187 | i74);
        int i76 = i71 + (-834928542) + (((-1035654548) | i75) * (-712)) + (((~(iElapsedRealtime | (-18399361))) | (~(i74 | 1035654547))) * (-712)) + ((28886160 | i75) * 712);
        int i77 = (i76 << 13) ^ i76;
        int i78 = i77 ^ (i77 >>> 17);
        ((int[]) objArr60[c5])[0] = i78 ^ (i78 << 5);
        d = new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        b = new byte[]{0, -128};
        Object[] objArr61 = new Object[1];
        q("\ue04f弧\uf0b3\ue23dǘힹⓜ눡섩\ue69d㲙铐鷎᳠", (ViewConfiguration.getScrollBarSize() >> 8) + 14, objArr61);
        String strIntern3 = ((String) objArr61[0]).intern();
        Object[] objArr62 = new Object[1];
        q("ꚯ㯁ꚯ㯁ꚯ㯁篰혴", 8 - (ViewConfiguration.getJumpTapTimeout() >> 16), objArr62);
        String strConcat = strIntern3.concat(((String) objArr62[0]).intern());
        int i79 = ((int[]) objArr19[2])[0];
        int i80 = i79 * i79;
        int i81 = -(120391908 * i79);
        int i82 = (i80 & i81) + (i80 | i81);
        int i83 = -(i79 * 655979378);
        int i84 = ((i82 | i83) << 1) - (i83 ^ i82);
        int i85 = ((i84 | (-925181127)) << 1) - ((-925181127) ^ i84);
        int i86 = i85 >> 21;
        int i87 = (((i86 | (-4095)) << 1) - (i86 ^ (-4095))) / RecyclerView.n.FLAG_MOVED;
        int i88 = (i87 ^ 1) + ((i87 & 1) << 1);
        int i89 = (i85 ^ i88) + ((i88 & i85) << 1);
        int i90 = i85 >> 17;
        int i91 = -(i89 ^ ((((((-65535) | i90) << 1) - (i90 ^ (-65535))) / 32768) + 1));
        int i92 = (i91 ^ 6) + ((i91 & 6) << 1);
        int i93 = i92 >> 29;
        int i94 = ((i93 ^ (-15)) + ((i93 & (-15)) << 1)) / 8;
        int i95 = (i94 ^ 1) + ((i94 & 1) << 1);
        int i96 = 8766000 / (((-((i95 & 1) + (i95 | 1))) & i92) * 1948);
        int i97 = ((int[]) objArr60[c5])[0];
        int i98 = i97 * i97;
        int i99 = -(685662438 * i97);
        int i100 = (i98 ^ i99) + ((i98 & i99) << 1);
        int i101 = -(i97 * 1416363216);
        int i102 = ((i100 & i101) + (i101 | i100)) - 2099155111;
        int i103 = i102 >> 29;
        int i104 = ((i103 ^ (-15)) + ((i103 & (-15)) << 1)) / 8;
        int i105 = (i104 ^ 1) + ((i104 & 1) << 1);
        int i106 = -(((((i102 >> 25) - 255) / 128) + 1) ^ ((i102 ^ i105) + ((i105 & i102) << 1)));
        int i107 = (i106 ^ 1) + ((i106 & 1) << 1);
        int i108 = i107 >> 16;
        int i109 = (((-131071) & i108) + (i108 | (-131071))) / 65536;
        int i110 = (i109 & 1) + (i109 | 1);
        e = HexUtils.toBytes(strConcat.substring(i96 + ((-579968) / (((-((i110 & 1) + (i110 | 1))) & i107) * 788))));
        Object[] objArr63 = new Object[1];
        p("扟脄ꑹ쭮\uee51", (ExpandableListView.getPackedPositionForChild(0, 0) > j5 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == j5 ? 0 : -1)) + 58130, objArr63);
        String strIntern4 = ((String) objArr63[0]).intern();
        Object[] objArr64 = new Object[1];
        q("诬鞙렐ꄡ킍펼ܻ雒소ꤟ", 9 - Gravity.getAbsoluteGravity(0, 0), objArr64);
        String strConcat2 = strIntern4.concat(((String) objArr64[0]).intern());
        int i111 = ((int[]) objArr31[3])[0];
        int i112 = ((i111 * i111) - (~(-(1811655424 * i111)))) - 1;
        int i113 = -(i111 * (-1055787024));
        int i114 = (i112 ^ i113) + ((i113 & i112) << 1);
        int i115 = ((i114 | (-1794824128)) << 1) - ((-1794824128) ^ i114);
        int i116 = i115 >> 23;
        int i117 = (i115 - (~((((i116 ^ (-1023)) + ((i116 & (-1023)) << 1)) / 512) + 1))) - 1;
        int i118 = i115 >> 25;
        int i119 = (((i118 | (-255)) << 1) - (i118 ^ (-255))) / 128;
        int i120 = -(i117 ^ ((i119 ^ 1) + ((i119 & 1) << 1)));
        int i121 = ((i120 | 2) << 1) - (i120 ^ 2);
        int i122 = i121 >> 21;
        int i123 = ((i122 ^ (-4095)) + ((i122 & (-4095)) << 1)) / RecyclerView.n.FLAG_MOVED;
        int i124 = (i123 & 1) + (i123 | 1);
        int i125 = 230472 / (((-((i124 & 1) + (i124 | 1))) & i121) * 1164);
        int i126 = ((int[]) objArr40[3])[0];
        int i127 = i126 * i126;
        int i128 = -(2096312300 * i126);
        int i129 = ((i127 | i128) << 1) - (i127 ^ i128);
        int i130 = -(i126 * 2073747362);
        int i131 = ((i129 & i130) + (i130 | i129)) - (-413039793);
        int i132 = i131 >> 25;
        int i133 = (((i132 & (-255)) + (i132 | (-255))) / 128) + 1;
        int i134 = (i131 & i133) + (i133 | i131);
        int i135 = i131 >> 24;
        int i136 = ((i135 ^ (-511)) + ((i135 & (-511)) << 1)) / MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
        int i137 = -(i134 ^ ((i136 & 1) + (i136 | 1)));
        int i138 = (i137 ^ 4) + ((i137 & 4) << 1);
        int i139 = ((i138 >> 21) - 4095) / RecyclerView.n.FLAG_MOVED;
        int i140 = (i139 & 1) + (i139 | 1);
        int i141 = i125 + (801900 / (((-((i140 & 1) + (i140 | 1))) & i138) * 275));
        int i142 = ((int[]) objArr52[3])[0];
        int i143 = i142 * i142;
        int i144 = -(142739489 * i142);
        int i145 = ((i143 | i144) << 1) - (i143 ^ i144);
        int i146 = -(i142 * 1629198409);
        int i147 = (i145 & i146) + (i146 | i145);
        int i148 = (i147 & 1185032953) + (1185032953 | i147);
        int i149 = i148 >> 15;
        int i150 = ((((-262143) & i149) + (i149 | (-262143))) / 131072) + 1;
        int i151 = (i148 & i150) + (i150 | i148);
        int i152 = i148 >> 20;
        int i153 = (((i152 | (-8191)) << 1) - (i152 ^ (-8191))) / RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT;
        int i154 = -(i151 ^ (((i153 | 1) << 1) - (i153 ^ 1)));
        int i155 = (i154 ^ 2) + ((i154 & 2) << 1);
        int i156 = i155 >> 29;
        int i157 = ((i156 ^ (-15)) + ((i156 & (-15)) << 1)) / 8;
        int i158 = ((i157 | 1) << 1) - (i157 ^ 1);
        X9ECParameters byName = CustomNamedCurves.getByName(strConcat2.substring(i141 + ((-2134862) / (((-((i158 ^ 1) + ((i158 & 1) << 1))) & i155) * 1297))));
        a = byName;
        c = new ECDomainParameters(byName.getCurve(), byName.getG(), byName.getN());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b(byte[] bArr) throws Throwable {
        double d2;
        Object[] objArr;
        int i;
        Object[] objArr2;
        char c2;
        int i2;
        Object[] objArr3;
        Object[] objArr4;
        Object[] objArr5;
        Object[] objArr6;
        int i3;
        Object[] objArr7 = new Object[1];
        p("戈维寫㓂ᇊ\uf2bf쾿꣢薞暑䌹屋㥴ᩍ\uf757퀱괴踉欓䐏\u20f6㷭", (ViewConfiguration.getKeyRepeatDelay() >> 16) + 7411, objArr7);
        String strIntern = ((String) objArr7[0]).intern();
        Object[] objArr8 = new Object[1];
        q("油紶鮩嚗诬鞙ꃽꜜ摶ؒ抄뗺熈쀯曇埿", 16 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), objArr8);
        String strIntern2 = ((String) objArr8[0]).intern();
        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
        if (objE == null) {
            int packedPositionType = ExpandableListView.getPackedPositionType(0L) + 1293;
            int i4 = (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 18;
            char scrollBarFadeDuration = (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16);
            byte length = (byte) $$a.length;
            Object[] objArr9 = new Object[1];
            r((byte) 0, length, (byte) (length - 4), objArr9);
            objE = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionType, i4, scrollBarFadeDuration, 844058451, false, (String) objArr9[0], null);
        }
        long j2 = ((Field) objE).getLong(null);
        Class cls = Integer.TYPE;
        int i5 = 2;
        if (j2 == -1 || j2 + 1875 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            d2 = 0.0d;
            try {
                Object[] objArr10 = {0, -935259949};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1971195958);
                if (objE2 == null) {
                    int i10 = (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 1293;
                    int iMyTid = (Process.myTid() >> 22) + 19;
                    char c3 = (char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1));
                    byte b2 = (byte) 0;
                    Object[] objArr11 = new Object[1];
                    r(b2, (byte) (b2 | 7), b2, objArr11);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(i10, iMyTid, c3, -753260241, false, (String) objArr11[0], new Class[]{cls, cls});
                }
                objArr = (Object[]) ((Method) objE2).invoke(null, objArr10);
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
                if (objE3 == null) {
                    int iAlpha = 1293 - Color.alpha(0);
                    int i11 = (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 19;
                    char touchSlop = (char) (ViewConfiguration.getTouchSlop() >> 8);
                    byte b3 = (byte) 0;
                    Object[] objArr12 = new Object[1];
                    r(b3, (byte) (b3 | 8), b3, objArr12);
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(iAlpha, i11, touchSlop, 899096927, false, (String) objArr12[0], null);
                }
                ((Field) objE3).set(null, objArr);
                try {
                    Long lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
                    if (objE4 == null) {
                        int i12 = 1294 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1));
                        int i13 = (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 18;
                        char c4 = (char) ((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) - 1);
                        byte length2 = (byte) $$a.length;
                        i = 0;
                        Object[] objArr13 = new Object[1];
                        r((byte) 0, length2, (byte) (length2 - 4), objArr13);
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(i12, i13, c4, 844058451, false, (String) objArr13[0], null);
                    } else {
                        i = 0;
                    }
                    ((Field) objE4).set(null, lValueOf);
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
            Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
            if (objE5 == null) {
                int offsetBefore = 1293 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
                int iResolveSizeAndState = View.resolveSizeAndState(0, 0, 0) + 19;
                char c5 = (char) (1 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)));
                byte b4 = (byte) 0;
                d2 = 0.0d;
                Object[] objArr14 = new Object[1];
                r(b4, (byte) (b4 | 8), b4, objArr14);
                objE5 = com.assaabloy.mobilekeys.api.internal.e.a(offsetBefore, iResolveSizeAndState, c5, 899096927, false, (String) objArr14[0], null);
            } else {
                d2 = 0.0d;
            }
            Object[] objArr15 = (Object[]) ((Field) objE5).get(null);
            objArr = new Object[]{new int[]{i}, new int[]{i}, new int[1]};
            int i14 = ((int[]) objArr15[0])[0];
            int i15 = ((int[]) objArr15[1])[0];
            int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
            int i16 = (((((~(64219270 | iElapsedRealtime)) | (-625499254)) * 262) - 1834999218) + (((~((~iElapsedRealtime) | 64219270)) | (-625499254)) * 262)) - 935259949;
            int i17 = (i16 << 13) ^ i16;
            int i18 = i17 ^ (i17 >>> 17);
            ((int[]) objArr[2])[0] = i18 ^ (i18 << 5);
            i = 0;
            i5 = 2;
        }
        int i19 = ((int[]) objArr[1])[i];
        int i20 = ((int[]) objArr[i])[i];
        if (i20 == i19) {
            objArr2 = new Object[3];
            int[] iArr = new int[1];
            objArr2[i] = iArr;
            int[] iArr2 = new int[1];
            objArr2[1] = iArr2;
            objArr2[i5] = new int[1];
            int i21 = ((int[]) objArr[i5])[i];
            int i22 = ((int[]) objArr[i])[i];
            int i23 = ((int[]) objArr[1])[i];
            iArr[i] = i22;
            iArr2[i] = i23;
            int iUptimeMillis = (int) SystemClock.uptimeMillis();
            int i24 = i21 + (-172714512) + ((~((~iUptimeMillis) | (-276898373))) * 433) + (((~((-171857305) | iUptimeMillis)) | (-411662037)) * (-433)) + (((~(iUptimeMillis | (-411662037))) | (-448755677)) * 433);
            int i25 = (i24 << 13) ^ i24;
            int i26 = i25 ^ (i25 >>> 17);
            ((int[]) objArr2[i5])[i] = i26 ^ (i26 << 5);
        } else {
            int i27 = i;
            Toast.makeText((Context) null, i20 / (((i20 - 1) * i20) % 2), i27).show();
            Object[] objArr16 = new Object[3];
            int[] iArr3 = new int[1];
            objArr16[i27] = iArr3;
            int[] iArr4 = new int[1];
            objArr16[1] = iArr4;
            objArr16[i5] = new int[1];
            int i28 = ((int[]) objArr[i5])[i27];
            int i29 = ((int[]) objArr[i27])[i27];
            int i30 = ((int[]) objArr[1])[i27];
            iArr3[i27] = i29;
            iArr4[i27] = i30;
            int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
            int i31 = ~iMaxMemory;
            int i32 = i28 + 1952397836 + ((iMaxMemory | 402915404) * 988) + (((~(995366108 | i31)) | (-1004297472)) * (-1976)) + (((~(iMaxMemory | 411846767)) | 402915404 | (~((-411846768) | i31))) * 988);
            int i33 = (i32 << 13) ^ i32;
            int i34 = i33 ^ (i33 >>> 17);
            ((int[]) objArr16[i5])[0] = i34 ^ (i34 << 5);
            objArr2 = objArr16;
        }
        Object objE6 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
        if (objE6 == null) {
            int i35 = (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 1104;
            int i36 = (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 17;
            char longPressTimeout = (char) (3186 - (ViewConfiguration.getLongPressTimeout() >> 16));
            byte b5 = (byte) 0;
            Object[] objArr17 = new Object[1];
            r(b5, (byte) (b5 | 8), b5, objArr17);
            objE6 = com.assaabloy.mobilekeys.api.internal.e.a(i35, i36, longPressTimeout, -335408735, false, (String) objArr17[0], null);
        }
        long j3 = ((Field) objE6).getLong(null);
        if (j3 == -1 || j3 + 1887 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            c2 = 190;
            Object[] objArr18 = new Object[1];
            q("楨\ued70業\uddbaꧤ\uaad1逫儬鮩嚗쥾㪋\u009eૢᡒ텄ꭃ쌬地䩧䏌\ue2b0\uf625ꔆꎞꀙ", 26 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), objArr18);
            Class<?> cls2 = Class.forName(((String) objArr18[0]).intern());
            Object[] objArr19 = new Object[1];
            p("戊ᮏ鄽ຢ葀㷘뭯ㄭ꺁\u2432\uddbb孑탮乿쐗綝זּ烄", 31123 - Gravity.getAbsoluteGravity(0, 0), objArr19);
            Context applicationContext = (Context) cls2.getMethod(((String) objArr19[0]).intern(), null).invoke(null, null);
            applicationContext = applicationContext != null ? ((applicationContext instanceof ContextWrapper) && ((ContextWrapper) applicationContext).getBaseContext() == null) ? null : applicationContext.getApplicationContext() : applicationContext;
            try {
                Object[] objArr20 = new Object[4];
                objArr20[3] = -1189521728;
                objArr20[i5] = 0;
                objArr20[1] = 0;
                objArr20[0] = applicationContext;
                byte[] bArr2 = $$d;
                byte b10 = (byte) (-bArr2[22]);
                i2 = 3;
                Object[] objArr21 = new Object[1];
                s((byte) 35, b10, (short) (b10 | 473), objArr21);
                Class<?> cls3 = Class.forName((String) objArr21[0]);
                Object[] objArr22 = new Object[1];
                s(bArr2[190], bArr2[72], (short) 440, objArr22);
                String str = (String) objArr22[0];
                Object[] objArr23 = new Object[1];
                u(new int[]{-267673131, -538330984, 239225690, -26555534, -1389135000, 1075266068, 318386255, -686992442, 1782354910, -572224026, 2059518915, 566294249}, 24 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), objArr23);
                objArr3 = (Object[]) cls3.getMethod(str, Class.forName((String) objArr23[0]), cls, cls, cls).invoke(null, objArr20);
                if (applicationContext != null) {
                    Object objE7 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                    if (objE7 == null) {
                        int size = View.MeasureSpec.getSize(0) + 1105;
                        int scrollBarSize = (ViewConfiguration.getScrollBarSize() >> 8) + 18;
                        char c10 = (char) ((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 3186);
                        byte b11 = (byte) 0;
                        byte b12 = (byte) (b11 + 5);
                        Object[] objArr24 = new Object[1];
                        r(b11, b12, (byte) (b12 - 5), objArr24);
                        objE7 = com.assaabloy.mobilekeys.api.internal.e.a(size, scrollBarSize, c10, -319531486, false, (String) objArr24[0], null);
                    }
                    ((Field) objE7).set(null, objArr3);
                    try {
                        Long lValueOf2 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        Object objE8 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                        if (objE8 == null) {
                            int iRgb = Color.rgb(0, 0, 0) + 16778321;
                            int iBlue = Color.blue(0) + 18;
                            char c11 = (char) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 3187);
                            byte b13 = (byte) 0;
                            Object[] objArr25 = new Object[1];
                            r(b13, (byte) (b13 | 8), b13, objArr25);
                            objE8 = com.assaabloy.mobilekeys.api.internal.e.a(iRgb, iBlue, c11, -335408735, false, (String) objArr25[0], null);
                        }
                        ((Field) objE8).set(null, lValueOf2);
                    } catch (Exception unused2) {
                        throw new RuntimeException();
                    }
                }
            } catch (Throwable th3) {
                Throwable cause2 = th3.getCause();
                if (cause2 == null) {
                    throw th3;
                }
                throw cause2;
            }
        } else {
            Object objE9 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
            if (objE9 == null) {
                int iIndexOf = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 1105;
                int i37 = 19 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1));
                char fadingEdgeLength = (char) (3186 - (ViewConfiguration.getFadingEdgeLength() >> 16));
                byte b14 = (byte) 0;
                byte b15 = (byte) (b14 + 5);
                i3 = -1189521728;
                c2 = 190;
                Object[] objArr26 = new Object[1];
                r(b14, b15, (byte) (b15 - 5), objArr26);
                objE9 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf, i37, fadingEdgeLength, -319531486, false, (String) objArr26[0], null);
            } else {
                i3 = -1189521728;
                c2 = 190;
            }
            Object[] objArr27 = (Object[]) ((Field) objE9).get(null);
            objArr3 = new Object[4];
            objArr3[0] = new int[]{i};
            objArr3[1] = new int[]{i};
            objArr3[3] = new int[1];
            int i38 = ((int[]) objArr27[0])[0];
            int i39 = ((int[]) objArr27[1])[0];
            objArr3[i5] = (String) objArr27[i5];
            int iMyPid = Process.myPid();
            int i40 = 1206324383 + (((~(iMyPid | (-45242543))) | (-772955988)) * (-465)) + (((-45242543) | (~((-772955988) | iMyPid))) * 930) + ((iMyPid | (-34756611)) * 465) + i3;
            int i41 = (i40 << 13) ^ i40;
            int i42 = i41 ^ (i41 >>> 17);
            ((int[]) objArr3[3])[0] = i42 ^ (i42 << 5);
            i2 = 3;
        }
        if (((int[]) objArr3[0])[0] != ((int[]) objArr3[1])[0]) {
            throw null;
        }
        Object[] objArr28 = new Object[4];
        objArr28[0] = new int[]{i};
        objArr28[1] = new int[]{i};
        objArr28[i2] = new int[1];
        int i43 = ((int[]) objArr3[i2])[0];
        int i44 = ((int[]) objArr3[0])[0];
        int i45 = ((int[]) objArr3[1])[0];
        objArr28[i5] = (String) objArr3[i5];
        int iMyTid2 = Process.myTid();
        int i46 = ~((-841367490) | iMyTid2);
        int i47 = 1286742028 + ((33962240 | i46) * (-280)) + ((i46 | (~(113654044 | iMyTid2))) * 140);
        int i48 = ~((-807405250) | iMyTid2);
        int i49 = ~iMyTid2;
        int i50 = i43 + i47 + (((~(i49 | 921059293)) | i48 | (~((-33962241) | i49))) * 140);
        int i51 = (i50 << 13) ^ i50;
        int i52 = i51 ^ (i51 >>> 17);
        ((int[]) objArr28[i2])[0] = i52 ^ (i52 << 5);
        Object objE10 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
        if (objE10 == null) {
            int bitsPerPixel = ImageFormat.getBitsPerPixel(0) + 1106;
            int iArgb = Color.argb(0, 0, 0, 0) + 18;
            char c12 = (char) ((CdmaCellLocation.convertQuartSecToDecDegrees(0) > d2 ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == d2 ? 0 : -1)) + 3186);
            byte b16 = (byte) 0;
            Object[] objArr29 = new Object[1];
            r(b16, (byte) (b16 | 6), b16, objArr29);
            objE10 = com.assaabloy.mobilekeys.api.internal.e.a(bitsPerPixel, iArgb, c12, -320442717, false, (String) objArr29[0], null);
        }
        long j4 = ((Field) objE10).getLong(null);
        if (j4 == -1 || j4 + 1911 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            Object[] objArr30 = new Object[i5];
            objArr30[1] = 422799353;
            objArr30[0] = 0;
            byte[] bArr3 = $$d;
            short s = (short) 440;
            Object[] objArr31 = new Object[1];
            s((byte) 52, (byte) (-bArr3[22]), s, objArr31);
            Class<?> cls4 = Class.forName((String) objArr31[0]);
            Object[] objArr32 = new Object[1];
            s(bArr3[c2], bArr3[72], s, objArr32);
            objArr4 = (Object[]) cls4.getMethod((String) objArr32[0], cls, cls).invoke(null, objArr30);
            Object objE11 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
            if (objE11 == null) {
                int minimumFlingVelocity = 1105 - (ViewConfiguration.getMinimumFlingVelocity() >> 16);
                int iAlpha2 = 18 - Color.alpha(0);
                char c13 = (char) (3187 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)));
                byte b17 = (byte) 0;
                byte b18 = b17;
                Object[] objArr33 = new Object[1];
                r(b17, b18, b18, objArr33);
                objE11 = com.assaabloy.mobilekeys.api.internal.e.a(minimumFlingVelocity, iAlpha2, c13, -323822119, false, (String) objArr33[0], null);
            }
            ((Field) objE11).set(null, objArr4);
            try {
                Long lValueOf3 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                Object objE12 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                if (objE12 == null) {
                    int i53 = (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 1104;
                    int iLastIndexOf = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 19;
                    char c14 = (char) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 3185);
                    byte b19 = (byte) 0;
                    Object[] objArr34 = new Object[1];
                    r(b19, (byte) (b19 | 6), b19, objArr34);
                    objE12 = com.assaabloy.mobilekeys.api.internal.e.a(i53, iLastIndexOf, c14, -320442717, false, (String) objArr34[0], null);
                }
                ((Field) objE12).set(null, lValueOf3);
            } catch (Exception unused3) {
                throw new RuntimeException();
            }
        } else {
            Object objE13 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
            if (objE13 == null) {
                int packedPositionType2 = ExpandableListView.getPackedPositionType(0L) + 1105;
                int iIndexOf2 = 18 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0);
                char c15 = (char) (3185 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)));
                byte b20 = (byte) 0;
                byte b21 = b20;
                Object[] objArr35 = new Object[1];
                r(b20, b21, b21, objArr35);
                objE13 = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionType2, iIndexOf2, c15, -323822119, false, (String) objArr35[0], null);
            }
            Object[] objArr36 = (Object[]) ((Field) objE13).get(null);
            objArr4 = new Object[4];
            objArr4[0] = new int[]{i};
            objArr4[1] = new int[]{i};
            objArr4[i2] = new int[1];
            int i54 = ((int[]) objArr36[0])[0];
            int i55 = ((int[]) objArr36[1])[0];
            objArr4[i5] = (String) objArr36[i5];
            int i56 = (int) Runtime.getRuntime().totalMemory();
            int i57 = 15646980 + (((~((-805308070) | (~i56))) | (~((-77594625) | i56))) * (-272)) + (((~((-978370294) | i56)) | 173062224) * (-272)) + (((~(i56 | 978370293)) | (-250656849)) * 272) + 422799353;
            int i58 = (i57 << 13) ^ i57;
            int i59 = i58 ^ (i58 >>> 17);
            ((int[]) objArr4[i2])[0] = i59 ^ (i59 << 5);
        }
        int i60 = ((int[]) objArr4[1])[0];
        int i61 = ((int[]) objArr4[0])[0];
        if (i61 != i60) {
            new ArrayList().add((String) objArr4[2]);
            throw new RuntimeException(String.valueOf(i61));
        }
        Object[] objArr37 = new Object[4];
        objArr37[0] = new int[]{i};
        objArr37[1] = new int[]{i};
        objArr37[i2] = new int[1];
        int i62 = ((int[]) objArr4[i2])[0];
        int i63 = ((int[]) objArr4[0])[0];
        int i64 = ((int[]) objArr4[1])[0];
        objArr37[2] = (String) objArr4[2];
        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
        int i65 = i62 + (-1289021036) + (((~(436205212 | elapsedCpuTime)) | 291508232) * (-756)) + (((~elapsedCpuTime) | 436205212) * 756);
        int i66 = (i65 << 13) ^ i65;
        int i67 = i66 ^ (i66 >>> 17);
        ((int[]) objArr37[i2])[0] = i67 ^ (i67 << 5);
        Object objE14 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
        if (objE14 == null) {
            int offsetAfter = TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 1105;
            int i68 = (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 18;
            char cResolveSize = (char) (3186 - View.resolveSize(0, 0));
            byte b22 = (byte) 0;
            Object[] objArr38 = new Object[1];
            r(b22, (byte) (b22 | 7), b22, objArr38);
            objE14 = com.assaabloy.mobilekeys.api.internal.e.a(offsetAfter, i68, cResolveSize, -334464736, false, (String) objArr38[0], null);
        }
        long j5 = ((Field) objE14).getLong(null);
        if (j5 == -1 || j5 + 2041 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            Object[] objArr39 = new Object[1];
            q("楨\ued70業\uddbaꧤ\uaad1逫儬鮩嚗쥾㪋\u009eૢᡒ텄ꭃ쌬地䩧䏌\ue2b0\uf625ꔆꎞꀙ", View.MeasureSpec.makeMeasureSpec(0, 0) + 26, objArr39);
            Class<?> cls5 = Class.forName(((String) objArr39[0]).intern());
            Object[] objArr40 = new Object[1];
            p("戊ᮏ鄽ຢ葀㷘뭯ㄭ꺁\u2432\uddbb孑탮乿쐗綝זּ烄", ExpandableListView.getPackedPositionType(0L) + 31123, objArr40);
            Context applicationContext2 = (Context) cls5.getMethod(((String) objArr40[0]).intern(), null).invoke(null, null);
            applicationContext2 = applicationContext2 != null ? ((applicationContext2 instanceof ContextWrapper) && ((ContextWrapper) applicationContext2).getBaseContext() == null) ? null : applicationContext2.getApplicationContext() : applicationContext2;
            Object[] objArr41 = new Object[i2];
            objArr41[2] = -1201376971;
            objArr41[1] = 0;
            objArr41[0] = applicationContext2;
            byte[] bArr4 = $$d;
            Object[] objArr42 = new Object[1];
            s((byte) 41, (byte) (-bArr4[22]), (short) 388, objArr42);
            Class<?> cls6 = Class.forName((String) objArr42[0]);
            byte b23 = bArr4[c2];
            byte b24 = b23;
            Object[] objArr43 = new Object[1];
            s(b23, b24, (short) (b24 | 347), objArr43);
            String str2 = (String) objArr43[0];
            Object[] objArr44 = new Object[1];
            u(new int[]{-267673131, -538330984, 239225690, -26555534, -1389135000, 1075266068, 318386255, -686992442, 1782354910, -572224026, 2059518915, 566294249}, 23 - Color.blue(0), objArr44);
            objArr5 = (Object[]) cls6.getMethod(str2, Class.forName((String) objArr44[0]), cls, cls).invoke(null, objArr41);
            if (applicationContext2 != null) {
                Object objE15 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                if (objE15 == null) {
                    int iAlpha3 = 1105 - Color.alpha(0);
                    int iMyTid3 = 18 - (Process.myTid() >> 22);
                    char keyRepeatTimeout = (char) (3186 - (ViewConfiguration.getKeyRepeatTimeout() >> 16));
                    byte length3 = (byte) $$a.length;
                    Object[] objArr45 = new Object[1];
                    r((byte) 0, length3, (byte) (length3 - 4), objArr45);
                    objE15 = com.assaabloy.mobilekeys.api.internal.e.a(iAlpha3, iMyTid3, keyRepeatTimeout, -319111259, false, (String) objArr45[0], null);
                }
                ((Field) objE15).set(null, objArr5);
                try {
                    Long lValueOf4 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    Object objE16 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                    if (objE16 == null) {
                        int mirror = AndroidCharacter.getMirror('0') + 1057;
                        int i69 = 19 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1));
                        char scrollBarFadeDuration2 = (char) ((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 3186);
                        byte b25 = (byte) 0;
                        Object[] objArr46 = new Object[1];
                        r(b25, (byte) (b25 | 7), b25, objArr46);
                        objE16 = com.assaabloy.mobilekeys.api.internal.e.a(mirror, i69, scrollBarFadeDuration2, -334464736, false, (String) objArr46[0], null);
                    }
                    ((Field) objE16).set(null, lValueOf4);
                } catch (Exception unused4) {
                    throw new RuntimeException();
                }
            }
        } else {
            Object objE17 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
            if (objE17 == null) {
                int i70 = (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 1104;
                int minimumFlingVelocity2 = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 18;
                char mode = (char) (View.MeasureSpec.getMode(0) + 3186);
                byte length4 = (byte) $$a.length;
                Object[] objArr47 = new Object[1];
                r((byte) 0, length4, (byte) (length4 - 4), objArr47);
                objE17 = com.assaabloy.mobilekeys.api.internal.e.a(i70, minimumFlingVelocity2, mode, -319111259, false, (String) objArr47[0], null);
            }
            Object[] objArr48 = (Object[]) ((Field) objE17).get(null);
            objArr5 = new Object[4];
            objArr5[0] = new int[]{i};
            objArr5[1] = new int[]{i};
            objArr5[i2] = new int[1];
            int i71 = ((int[]) objArr48[0])[0];
            int i72 = ((int[]) objArr48[1])[0];
            objArr5[2] = (String) objArr48[2];
            int iNextInt = new Random().nextInt();
            int i73 = (-1709935380) + (((~((~iNextInt) | 11380476)) | 738199809) * 446) + (((~(iNextInt | 749580285)) | 894112) * 446) + 1618223347;
            int i74 = (i73 << 13) ^ i73;
            int i75 = i74 ^ (i74 >>> 17);
            ((int[]) objArr5[i2])[0] = i75 ^ (i75 << 5);
        }
        if (((int[]) objArr5[0])[0] != ((int[]) objArr5[1])[0]) {
            throw null;
        }
        Object[] objArr49 = {new int[]{i}, new int[]{i}, str, new int[1]};
        int i76 = ((int[]) objArr5[3])[0];
        int i77 = ((int[]) objArr5[0])[0];
        int i78 = ((int[]) objArr5[1])[0];
        String str3 = (String) objArr5[2];
        int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
        int i79 = i76 + ((((~(171248211 | iFreeMemory)) | (-1067457196)) * 262) - 1509584188) + (((~((~iFreeMemory) | 171248211)) | (-1067457196)) * 262);
        int i80 = (i79 << 13) ^ i79;
        int i81 = i80 ^ (i80 >>> 17);
        ((int[]) objArr49[3])[0] = i81 ^ (i81 << 5);
        Object objE18 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
        if (objE18 == null) {
            int i82 = 1218 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
            int iAxisFromString = MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 20;
            char pressedStateDuration = (char) (ViewConfiguration.getPressedStateDuration() >> 16);
            byte b26 = (byte) 0;
            Object[] objArr50 = new Object[1];
            r(b26, (byte) (b26 | 8), b26, objArr50);
            objE18 = com.assaabloy.mobilekeys.api.internal.e.a(i82, iAxisFromString, pressedStateDuration, 1663354293, false, (String) objArr50[0], null);
        }
        long j10 = ((Field) objE18).getLong(null);
        char c16 = '\t';
        if (j10 == -1 || j10 + 1960 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            Object[] objArr51 = {0, 0, -995667639};
            Object objE19 = com.assaabloy.mobilekeys.api.internal.e.e(249143945);
            if (objE19 == null) {
                int iIndexOf3 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 1217;
                int iGreen = 19 - Color.green(0);
                char defaultSize = (char) View.getDefaultSize(0, 0);
                byte b27 = (byte) 0;
                Object[] objArr52 = new Object[1];
                r(b27, (byte) (b27 | 7), b27, objArr52);
                objE19 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf3, iGreen, defaultSize, -1463968880, false, (String) objArr52[0], new Class[]{cls, cls, cls});
            }
            objArr6 = (Object[]) ((Method) objE19).invoke(null, objArr51);
            Object objE20 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
            if (objE20 == null) {
                int offsetAfter2 = 1217 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0);
                int iAxisFromString2 = MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 20;
                char cArgb = (char) Color.argb(0, 0, 0, 0);
                byte length5 = (byte) $$a.length;
                Object[] objArr53 = new Object[1];
                r((byte) 0, length5, (byte) (length5 - 4), objArr53);
                objE20 = com.assaabloy.mobilekeys.api.internal.e.a(offsetAfter2, iAxisFromString2, cArgb, 1662870441, false, (String) objArr53[0], null);
            }
            ((Field) objE20).set(null, objArr6);
            try {
                Long lValueOf5 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                Object objE21 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
                if (objE21 == null) {
                    int windowTouchSlop = (ViewConfiguration.getWindowTouchSlop() >> 8) + 1217;
                    int i83 = 20 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1));
                    char c17 = (char) (1 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)));
                    byte b28 = (byte) 0;
                    Object[] objArr54 = new Object[1];
                    r(b28, (byte) (b28 | 8), b28, objArr54);
                    objE21 = com.assaabloy.mobilekeys.api.internal.e.a(windowTouchSlop, i83, c17, 1663354293, false, (String) objArr54[0], null);
                }
                ((Field) objE21).set(null, lValueOf5);
            } catch (Exception unused5) {
                throw new RuntimeException();
            }
        } else {
            Object objE22 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
            if (objE22 == null) {
                int minimumFlingVelocity3 = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 1217;
                int windowTouchSlop2 = (ViewConfiguration.getWindowTouchSlop() >> 8) + 19;
                char cRgb = (char) ((-16777216) - Color.rgb(0, 0, 0));
                byte length6 = (byte) $$a.length;
                Object[] objArr55 = new Object[1];
                r((byte) 0, length6, (byte) (length6 - 4), objArr55);
                objE22 = com.assaabloy.mobilekeys.api.internal.e.a(minimumFlingVelocity3, windowTouchSlop2, cRgb, 1662870441, false, (String) objArr55[0], null);
            }
            Object[] objArr56 = (Object[]) ((Field) objE22).get(null);
            objArr6 = new Object[]{str, str, str, str, new int[]{i}, str, str, str, new int[]{i}, new int[1]};
            int i84 = ((int[]) objArr56[4])[0];
            int i85 = ((int[]) objArr56[8])[0];
            String str4 = (String) objArr56[5];
            String str5 = (String) objArr56[3];
            String str6 = (String) objArr56[7];
            String str7 = (String) objArr56[1];
            String str8 = (String) objArr56[0];
            String str9 = (String) objArr56[6];
            String str10 = (String) objArr56[2];
            int iFreeMemory2 = (int) Runtime.getRuntime().freeMemory();
            int i86 = (-1717366398) + (((~(299656612 | iFreeMemory2)) | 688712414) * 672);
            int i87 = ~iFreeMemory2;
            int i88 = ((i86 + (((~(iFreeMemory2 | 688712414)) | (~((-299656613) | i87))) * (-672))) + (((~((-688712415) | i87)) | 671124058) * 672)) - 995667639;
            int i89 = (i88 << 13) ^ i88;
            int i90 = i89 ^ (i89 >>> 17);
            ((int[]) objArr6[9])[0] = i90 ^ (i90 << 5);
            c16 = '\t';
        }
        if (((int[]) objArr6[4])[0] != ((int[]) objArr6[8])[0]) {
            ArrayList arrayList = new ArrayList();
            arrayList.add((String) objArr6[5]);
            arrayList.add((String) objArr6[3]);
            arrayList.add((String) objArr6[7]);
            arrayList.add((String) objArr6[1]);
            arrayList.add((String) objArr6[0]);
            arrayList.add((String) objArr6[6]);
            arrayList.add((String) objArr6[2]);
            throw null;
        }
        Object[] objArr57 = new Object[10];
        objArr57[4] = new int[]{i};
        objArr57[8] = new int[]{i};
        objArr57[c16] = new int[1];
        int i91 = ((int[]) objArr6[c16])[0];
        int i92 = ((int[]) objArr6[4])[0];
        int i93 = ((int[]) objArr6[8])[0];
        String str11 = (String) objArr6[5];
        String str12 = (String) objArr6[3];
        String str13 = (String) objArr6[7];
        String str14 = (String) objArr6[1];
        String str15 = (String) objArr6[0];
        String str16 = (String) objArr6[6];
        String str17 = (String) objArr6[2];
        objArr57[5] = str11;
        objArr57[3] = str12;
        objArr57[7] = str13;
        objArr57[1] = str14;
        objArr57[0] = str15;
        objArr57[6] = str16;
        objArr57[2] = str17;
        int id = (int) Thread.currentThread().getId();
        int i94 = ~((-585357042) | (~id));
        int i95 = i91 + ((((402925824 | i94) | (~(585357041 | id))) * (-338)) - 261655934) + (((~(id | 988282865)) | i94) * 338);
        int i96 = (i95 << 13) ^ i95;
        int i97 = i96 ^ (i96 >>> 17);
        ((int[]) objArr57[c16])[0] = i97 ^ (i97 << 5);
        int i98 = ((int[]) objArr2[2])[0];
        int i99 = i98 * i98;
        int i100 = -(1008917394 * i98);
        int i101 = (((i99 ^ i100) + ((i99 & i100) << 1)) - (~(-(i98 * 475370794)))) - 931577213;
        int i102 = i101 >> 17;
        int i103 = ((((-65535) | i102) << 1) - (i102 ^ (-65535))) / 32768;
        int i104 = (i103 & 1) + (i103 | 1);
        int i105 = ((i101 | i104) << 1) - (i104 ^ i101);
        int i106 = i101 >> 20;
        int i107 = (((i106 | (-8191)) << 1) - (i106 ^ (-8191))) / RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT;
        int i108 = -(((i107 & 1) + (i107 | 1)) ^ i105);
        int i109 = ((i108 | 7) << 1) - (i108 ^ 7);
        int i110 = i109 >> 28;
        int i111 = ((i110 ^ (-31)) + ((i110 & (-31)) << 1)) / 16;
        int i112 = (i111 & 1) + (i111 | 1);
        int i113 = 44156 / (((-((i112 & 1) + (i112 | 1))) & i109) * 1577);
        int i114 = ((int[]) objArr28[3])[0];
        int i115 = i114 * i114;
        int i116 = -(1599971115 * i114);
        int i117 = ((i115 | i116) << 1) - (i115 ^ i116);
        int i118 = -(i114 * 1668636397);
        int i119 = (i117 ^ i118) + ((i118 & i117) << 1);
        int i120 = ((i119 | (-1897600880)) << 1) - ((-1897600880) ^ i119);
        int i121 = i120 >> 21;
        int i122 = ((i121 & (-4095)) + (i121 | (-4095))) / RecyclerView.n.FLAG_MOVED;
        int i123 = (i120 - (~((i122 ^ 1) + ((i122 & 1) << 1)))) - 1;
        int i124 = i120 >> 29;
        int i125 = ((i124 & (-15)) + (i124 | (-15))) / 8;
        int i126 = -(i123 ^ ((i125 ^ 1) + ((i125 & 1) << 1)));
        int i127 = (i126 & 7) + (i126 | 7);
        int i128 = i127 >> 22;
        int i129 = (((i128 | (-2047)) << 1) - (i128 ^ (-2047))) / 1024;
        int i130 = (i129 ^ 1) + ((i129 & 1) << 1);
        int i131 = i113 + (396480 / (((-((i130 ^ 1) + ((i130 & 1) << 1))) & i127) * 236));
        int i132 = ((int[]) objArr37[3])[0];
        int i133 = ((i132 * i132) - (~(-(1746085289 * i132)))) - 1;
        int i134 = -(i132 * 1417289991);
        int i135 = ((i133 | i134) << 1) - (i134 ^ i133);
        int i136 = (i135 ^ 1549348416) + ((1549348416 & i135) << 1);
        int i137 = i136 >> 23;
        int i138 = ((i137 & (-1023)) + (i137 | (-1023))) / 512;
        int i139 = (i136 - (~(((i138 | 1) << 1) - (i138 ^ 1)))) - 1;
        int i140 = i136 >> 16;
        int i141 = (((-131071) & i140) + (i140 | (-131071))) / 65536;
        int i142 = -(i139 ^ ((i141 & 1) + (i141 | 1)));
        int i143 = (i142 & 2) + (i142 | 2);
        int i144 = i143 >> 21;
        int i145 = ((i144 ^ (-4095)) + ((i144 & (-4095)) << 1)) / RecyclerView.n.FLAG_MOVED;
        int i146 = (i145 & 1) + (i145 | 1);
        int i147 = i131 + (685992 / (((-((i146 & 1) + (i146 | 1))) & i143) * 1698));
        int i148 = ((int[]) objArr49[3])[0];
        int i149 = i148 * i148;
        int i150 = -(250262050 * i148);
        int i151 = (i149 & i150) + (i149 | i150);
        int i152 = -(i148 * 655392256);
        int i153 = (i151 & i152) + (i152 | i151);
        int i154 = (i153 ^ 1609445665) + ((1609445665 & i153) << 1);
        int i155 = ((i154 >> 15) - 262143) / 131072;
        int i156 = (i155 & 1) + (i155 | 1);
        int i157 = ((i154 | i156) << 1) - (i156 ^ i154);
        int i158 = i154 >> 29;
        int i159 = -(i157 ^ (((((i158 | (-15)) << 1) - (i158 ^ (-15))) / 8) + 1));
        int i160 = ((i159 | 1) << 1) - (i159 ^ 1);
        int i161 = i160 >> 15;
        int i162 = (((-262143) ^ i161) + ((i161 & (-262143)) << 1)) / 131072;
        int i163 = (i162 ^ 1) + ((i162 & 1) << 1);
        int i164 = i147 + (304444 / (((-((i163 ^ 1) + ((i163 & 1) << 1))) & i160) * 917));
        int i165 = ((int[]) objArr57[c16])[0];
        int i166 = i165 * i165;
        int i167 = -(220212873 * i165);
        int i168 = (((i166 ^ i167) + ((i166 & i167) << 1)) - (~(-(i165 * (-1444774831))))) - 1302622104;
        int i169 = ((i168 >> 24) - 511) / MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
        int i170 = ((i169 | 1) << 1) - (i169 ^ 1);
        int i171 = (i168 & i170) + (i170 | i168);
        int i172 = ((i168 >> 16) - 131071) / 65536;
        int i173 = -(i171 ^ ((i172 & 1) + (i172 | 1)));
        int i174 = ((i173 | 3) << 1) - (i173 ^ 3);
        int i175 = i174 >> 20;
        int i176 = (((i175 | (-8191)) << 1) - (i175 ^ (-8191))) / RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT;
        int i177 = (i176 ^ 1) + ((i176 & 1) << 1);
        this(new ECPrivateKeyParameters(new BigInteger(i164 + ((-2139858) / (((-((i177 ^ 1) + ((i177 & 1) << 1))) & i174) * 918)), bArr), c));
    }

    static void c() {
        l = new int[]{-36358126, -1192730441, 1727245831, -133110246, 1855317602, 2127213497, 1718009866, -88228037, 464667675, -740814356, 2045394113, -60029667, 367077625, -185524836, 1893779375, 2130677239, 853199448, 1984693826};
    }

    static void d() {
        h = 450422569301382588L;
        g = (char) 60394;
        j = (char) 47650;
        f = (char) 54210;
        k = (char) 14025;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x097d  */
    /* JADX WARN: Code duplicated, block: B:104:0x0989  */
    /* JADX WARN: Code duplicated, block: B:108:0x0a21  */
    /* JADX WARN: Code duplicated, block: B:110:0x0a2a  */
    /* JADX WARN: Code duplicated, block: B:111:0x0a66  */
    /* JADX WARN: Code duplicated, block: B:116:0x0a8d  */
    /* JADX WARN: Code duplicated, block: B:122:0x0ae4  */
    /* JADX WARN: Code duplicated, block: B:123:0x0b69  */
    /* JADX WARN: Code duplicated, block: B:126:0x0be8  */
    /* JADX WARN: Code duplicated, block: B:129:0x0c26  */
    /* JADX WARN: Code duplicated, block: B:135:0x0ced  */
    /* JADX WARN: Code duplicated, block: B:139:0x0d66  */
    /* JADX WARN: Code duplicated, block: B:144:0x0dc2  */
    /* JADX WARN: Code duplicated, block: B:148:0x0e0e  */
    /* JADX WARN: Code duplicated, block: B:150:0x0e8d  */
    /* JADX WARN: Code duplicated, block: B:153:0x0ed0  */
    /* JADX WARN: Code duplicated, block: B:159:0x0f97  */
    /* JADX WARN: Code duplicated, block: B:161:0x0fda  */
    /* JADX WARN: Code duplicated, block: B:163:0x0fde  */
    /* JADX WARN: Code duplicated, block: B:165:0x0fec  */
    /* JADX WARN: Code duplicated, block: B:168:0x0ff7  */
    /* JADX WARN: Code duplicated, block: B:169:0x1000 A[PHI: r1
  0x1000: PHI (r1v127 android.content.Context) = (r1v126 android.content.Context), (r1v171 android.content.Context) binds: [B:160:0x0fd8, B:168:0x0ff7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:170:0x1002  */
    /* JADX WARN: Code duplicated, block: B:176:0x10a2  */
    /* JADX WARN: Code duplicated, block: B:178:0x10b0  */
    /* JADX WARN: Code duplicated, block: B:180:0x10b6  */
    /* JADX WARN: Code duplicated, block: B:185:0x1110  */
    /* JADX WARN: Code duplicated, block: B:187:0x114e  */
    /* JADX WARN: Code duplicated, block: B:189:0x1154  */
    /* JADX WARN: Code duplicated, block: B:194:0x11ab  */
    /* JADX WARN: Code duplicated, block: B:200:0x11f4  */
    /* JADX WARN: Code duplicated, block: B:202:0x1292  */
    /* JADX WARN: Code duplicated, block: B:204:0x129c  */
    /* JADX WARN: Code duplicated, block: B:40:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:41:0x034f  */
    /* JADX WARN: Code duplicated, block: B:44:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:47:0x0413  */
    /* JADX WARN: Code duplicated, block: B:49:0x0423  */
    /* JADX WARN: Code duplicated, block: B:53:0x0449  */
    /* JADX WARN: Code duplicated, block: B:55:0x0465 A[PHI: r31
  0x0465: PHI (r31v5 float) = (r31v4 float), (r31v6 float) binds: [B:54:0x0463, B:50:0x0442] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:57:0x046e  */
    /* JADX WARN: Code duplicated, block: B:58:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:60:0x053b  */
    /* JADX WARN: Code duplicated, block: B:64:0x057d A[Catch: all -> 0x12cf, TryCatch #6 {all -> 0x12cf, blocks: (B:23:0x01e1, B:25:0x01f8, B:27:0x0234, B:62:0x055e, B:64:0x057d, B:65:0x05b6), top: B:234:0x01e1 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x05c9  */
    /* JADX WARN: Code duplicated, block: B:73:0x0623  */
    /* JADX WARN: Code duplicated, block: B:77:0x066d  */
    /* JADX WARN: Code duplicated, block: B:78:0x06ff  */
    /* JADX WARN: Code duplicated, block: B:81:0x07e2  */
    /* JADX WARN: Code duplicated, block: B:84:0x0825  */
    /* JADX WARN: Code duplicated, block: B:86:0x0833  */
    /* JADX WARN: Code duplicated, block: B:89:0x084e  */
    /* JADX WARN: Code duplicated, block: B:95:0x0935 A[PHI: r4
  0x0935: PHI (r4v97 java.lang.Object[]) = (r4v9 java.lang.Object[]), (r4v98 java.lang.Object[]) binds: [B:107:0x0a1f, B:94:0x08ac] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:96:0x0939  */
    /* JADX WARN: Code duplicated, block: B:98:0x0979  */
    private byte[] e(byte[] bArr) throws Throwable {
        int i;
        Object[] objArr;
        Object obj;
        int i2;
        Object obj2;
        int i3;
        int i4;
        Object objE;
        long j2;
        char c2;
        float f2;
        int i5;
        Object[] objArr2;
        int i10;
        int i11;
        Object objE2;
        long j3;
        char c3;
        Context applicationContext;
        Object[] objArr3;
        Object objE3;
        Object objE4;
        int i12;
        int i13;
        int i14;
        Object objE5;
        long j4;
        Object[] objArr4;
        Object objE6;
        Object objE7;
        int i15;
        int i16;
        Object objE8;
        long j5;
        Context applicationContext2;
        Object obj3;
        Object[] objArr5;
        Object[] objArr6;
        int i17;
        Object objE9;
        Long lValueOf;
        Object objE10;
        Object objE11;
        int i18;
        int i19;
        int i20;
        int i21;
        Object objE12;
        Object objE13;
        Object objE14;
        int i22;
        Object objE15;
        int iIntValue;
        Object[] objArr7;
        char c4;
        Object[] objArr8 = new Object[1];
        p("戈维寫㓂ᇊ\uf2bf쾿꣢薞暑䌹屋㥴ᩍ\uf757퀱괴踉欓䐏\u20f6㷭", 7459 - AndroidCharacter.getMirror('0'), objArr8);
        String strIntern = ((String) objArr8[0]).intern();
        Object[] objArr9 = new Object[1];
        q("油紶鮩嚗诬鞙ꃽꜜ摶ؒ抄뗺熈쀯曇埿", 15 - View.combineMeasuredStates(0, 0), objArr9);
        String strIntern2 = ((String) objArr9[0]).intern();
        Object[] objArr10 = new Object[1];
        q("唣崙\ue4d7잯䠛拄楨\ued70䣇냨\uf7e1⺵낛ﻒ\uf39f짓", 15 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING), objArr10);
        String strIntern3 = ((String) objArr10[0]).intern();
        Object[] objArr11 = new Object[1];
        q("㈂ꅥꤦ\ue70aᡒ텄地䩧\udee0\u0a4a幺㎆뚍ԙ췞\ua638", 16 - View.MeasureSpec.getMode(0), objArr11);
        String strIntern4 = ((String) objArr11[0]).intern();
        Object objE16 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
        if (objE16 == null) {
            int i23 = 1294 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1));
            int packedPositionGroup = 19 - ExpandableListView.getPackedPositionGroup(0L);
            char c5 = (char) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) - 1);
            byte length = (byte) $$a.length;
            Object[] objArr12 = new Object[1];
            r((byte) 0, length, (byte) (length - 4), objArr12);
            objE16 = com.assaabloy.mobilekeys.api.internal.e.a(i23, packedPositionGroup, c5, 844058451, false, (String) objArr12[0], null);
        }
        long j10 = ((Field) objE16).getLong(null);
        Class cls = Integer.TYPE;
        int i24 = 3;
        try {
            try {
                try {
                    if (j10 != -1) {
                        int i25 = m + 3;
                        i = 2;
                        o = i25 % 128;
                        if (i25 % 2 != 0 ? j10 + 2039 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue() : j10 - 2039 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                            Object objE17 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
                            if (objE17 == null) {
                                int fadingEdgeLength = 1293 - (ViewConfiguration.getFadingEdgeLength() >> 16);
                                int mirror = AndroidCharacter.getMirror('0') - 29;
                                char maxKeyCode = (char) (KeyEvent.getMaxKeyCode() >> 16);
                                byte b2 = (byte) 0;
                                c4 = 0;
                                Object[] objArr13 = new Object[1];
                                r(b2, (byte) (b2 | 8), b2, objArr13);
                                objE17 = com.assaabloy.mobilekeys.api.internal.e.a(fadingEdgeLength, mirror, maxKeyCode, 899096927, false, (String) objArr13[0], null);
                            } else {
                                c4 = 0;
                            }
                            Object[] objArr14 = (Object[]) ((Field) objE17).get(null);
                            objArr = new Object[3];
                            int[] iArr = new int[1];
                            objArr[c4] = iArr;
                            int[] iArr2 = new int[1];
                            objArr[1] = iArr2;
                            objArr[2] = new int[1];
                            int i26 = ((int[]) objArr14[c4])[c4];
                            int i27 = ((int[]) objArr14[1])[c4];
                            iArr[c4] = i26;
                            iArr2[c4] = i27;
                            int iNextInt = new Random().nextInt(1640832023);
                            int i28 = ~iNextInt;
                            int i29 = (~(397645080 | i28)) | (-1073477022) | (~(981164421 | i28));
                            int i30 = (-1165267896) + (((~(iNextInt | (-305332481))) | i29) * 590) + (i29 * (-1180)) + (((~((-981164422) | i28)) | (~(i28 | (-397645081)))) * 590) + 1167018179;
                            int i31 = (i30 << 13) ^ i30;
                            int i32 = i31 ^ (i31 >>> 17);
                            ((int[]) objArr[2])[c4] = i32 ^ (i32 << 5);
                            i24 = 3;
                        }
                        obj = objArr[1];
                        i2 = ((int[]) obj)[0];
                        obj2 = objArr[0];
                        i3 = ((int[]) obj2)[0];
                        if (i3 == i2) {
                            Object[] objArr15 = {new int[1], new int[1], new int[1]};
                            int i33 = ((int[]) objArr[2])[0];
                            int i34 = ((int[]) obj2)[0];
                            int i35 = ((int[]) obj)[0];
                            ((int[]) objArr15[0])[0] = i34;
                            ((int[]) objArr15[1])[0] = i35;
                            int elapsedCpuTime = (int) Process.getElapsedCpuTime();
                            int i36 = ~elapsedCpuTime;
                            int i37 = (~((-205593622) | i36)) | 67112981;
                            int i38 = ~(elapsedCpuTime | 516406359);
                            int i39 = i33 + (-85502566) + ((i37 | i38) * (-502)) + ((i38 | (~(i36 | (-138480641)))) * 502);
                            int i40 = (i39 << 13) ^ i39;
                            int i41 = i40 ^ (i40 >>> 17);
                            i4 = 0;
                            ((int[]) objArr15[2])[0] = i41 ^ (i41 << 5);
                        } else {
                            Toast.makeText((Context) null, i3 / (((i3 - 1) * i3) % 2), 0).show();
                            Object[] objArr16 = {new int[1], new int[1], new int[1]};
                            int i42 = ((int[]) objArr[2])[0];
                            int i43 = ((int[]) objArr[0])[0];
                            int i44 = ((int[]) objArr[1])[0];
                            ((int[]) objArr16[0])[0] = i43;
                            ((int[]) objArr16[1])[0] = i44;
                            int iUptimeMillis = (int) SystemClock.uptimeMillis();
                            int i45 = i42 + (((840772900 + (((~iUptimeMillis) | 828399729) * 1324)) + (((~(iUptimeMillis | (-245011973))) | (~(828531313 | iUptimeMillis))) * (-1324))) - 1841834276);
                            int i46 = (i45 << 13) ^ i45;
                            int i47 = i46 ^ (i46 >>> 17);
                            i4 = 0;
                            ((int[]) objArr16[2])[0] = i47 ^ (i47 << 5);
                        }
                        objE = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
                        if (objE == null) {
                            int minimumFlingVelocity = 1217 - (ViewConfiguration.getMinimumFlingVelocity() >> 16);
                            int iIndexOf = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i4, i4) + 20;
                            char cArgb = (char) Color.argb(i4, i4, i4, i4);
                            byte b3 = (byte) i4;
                            Object[] objArr17 = new Object[1];
                            r(b3, (byte) (b3 | 8), b3, objArr17);
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(minimumFlingVelocity, iIndexOf, cArgb, 1663354293, false, (String) objArr17[i4], null);
                        }
                        j2 = ((Field) objE).getLong(null);
                        if (j2 != -1) {
                            i22 = o + 31;
                            c2 = '\t';
                            m = i22 % 128;
                            if (i22 % 2 != 0) {
                                f2 = 0.0f;
                                if (j2 - 1903 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, new Class[1]).invoke(null, new Object[1])).longValue()) {
                                    objE15 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
                                    if (objE15 == null) {
                                        int touchSlop = (ViewConfiguration.getTouchSlop() >> 8) + 1217;
                                        int modifierMetaStateMask = ((byte) KeyEvent.getModifierMetaStateMask()) + 20;
                                        char cMyTid = (char) (Process.myTid() >> 22);
                                        byte length2 = (byte) $$a.length;
                                        i5 = 4;
                                        Object[] objArr18 = new Object[1];
                                        r((byte) 0, length2, (byte) (length2 - 4), objArr18);
                                        objE15 = com.assaabloy.mobilekeys.api.internal.e.a(touchSlop, modifierMetaStateMask, cMyTid, 1662870441, false, (String) objArr18[0], null);
                                    } else {
                                        i5 = 4;
                                    }
                                    Object[] objArr19 = (Object[]) ((Field) objE15).get(null);
                                    objArr2 = new Object[10];
                                    objArr2[i5] = new int[]{i};
                                    objArr2[8] = new int[]{i};
                                    objArr2[9] = new int[1];
                                    int i48 = ((int[]) objArr19[i5])[0];
                                    int i49 = ((int[]) objArr19[8])[0];
                                    String str = (String) objArr19[5];
                                    String str2 = (String) objArr19[i24];
                                    String str3 = (String) objArr19[7];
                                    String str4 = (String) objArr19[1];
                                    String str5 = (String) objArr19[0];
                                    String str6 = (String) objArr19[6];
                                    String str7 = (String) objArr19[2];
                                    objArr2[5] = str;
                                    objArr2[i24] = str2;
                                    objArr2[7] = str3;
                                    objArr2[1] = str4;
                                    objArr2[0] = str5;
                                    objArr2[6] = str6;
                                    objArr2[2] = str7;
                                    int i50 = ~(((int) Process.getElapsedCpuTime()) | 685634095);
                                    int i51 = ((987147388 | i50) * (-658)) + 762118554 + ((i50 | 302124112) * 658) + 1514732980;
                                    int i52 = (i51 << 13) ^ i51;
                                    int i53 = i52 ^ (i52 >>> 17);
                                    ((int[]) objArr2[9])[0] = i53 ^ (i53 << 5);
                                }
                            } else {
                                f2 = 0.0f;
                                if (j2 + 1903 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                                    objE15 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
                                    if (objE15 == null) {
                                        int touchSlop2 = (ViewConfiguration.getTouchSlop() >> 8) + 1217;
                                        int modifierMetaStateMask2 = ((byte) KeyEvent.getModifierMetaStateMask()) + 20;
                                        char cMyTid2 = (char) (Process.myTid() >> 22);
                                        byte length3 = (byte) $$a.length;
                                        i5 = 4;
                                        Object[] objArr110 = new Object[1];
                                        r((byte) 0, length3, (byte) (length3 - 4), objArr110);
                                        objE15 = com.assaabloy.mobilekeys.api.internal.e.a(touchSlop2, modifierMetaStateMask2, cMyTid2, 1662870441, false, (String) objArr110[0], null);
                                    } else {
                                        i5 = 4;
                                    }
                                    Object[] objArr111 = (Object[]) ((Field) objE15).get(null);
                                    objArr2 = new Object[10];
                                    objArr2[i5] = new int[]{i48};
                                    objArr2[8] = new int[]{i49};
                                    objArr2[9] = new int[1];
                                    int i410 = ((int[]) objArr111[i5])[0];
                                    int i411 = ((int[]) objArr111[8])[0];
                                    String str8 = (String) objArr111[5];
                                    String str9 = (String) objArr111[i24];
                                    String str10 = (String) objArr111[7];
                                    String str11 = (String) objArr111[1];
                                    String str12 = (String) objArr111[0];
                                    String str13 = (String) objArr111[6];
                                    String str14 = (String) objArr111[2];
                                    objArr2[5] = str8;
                                    objArr2[i24] = str9;
                                    objArr2[7] = str10;
                                    objArr2[1] = str11;
                                    objArr2[0] = str12;
                                    objArr2[6] = str13;
                                    objArr2[2] = str14;
                                    int i54 = ~(((int) Process.getElapsedCpuTime()) | 685634095);
                                    int i55 = ((987147388 | i54) * (-658)) + 762118554 + ((i54 | 302124112) * 658) + 1514732980;
                                    int i56 = (i55 << 13) ^ i55;
                                    int i57 = i56 ^ (i56 >>> 17);
                                    ((int[]) objArr2[9])[0] = i57 ^ (i57 << 5);
                                }
                            }
                            i10 = ((int[]) objArr2[8])[0];
                            i11 = ((int[]) objArr2[i5])[0];
                            if (i11 == i10) {
                                Object[] objArr20 = new Object[10];
                                objArr20[i5] = new int[]{i};
                                objArr20[8] = new int[]{i};
                                objArr20[c2] = new int[1];
                                int i58 = ((int[]) objArr2[c2])[0];
                                int i59 = ((int[]) objArr2[i5])[0];
                                int i60 = ((int[]) objArr2[8])[0];
                                String str15 = (String) objArr2[5];
                                String str16 = (String) objArr2[3];
                                String str17 = (String) objArr2[7];
                                String str18 = (String) objArr2[1];
                                String str19 = (String) objArr2[0];
                                String str20 = (String) objArr2[6];
                                String str21 = (String) objArr2[2];
                                objArr20[5] = str15;
                                objArr20[3] = str16;
                                objArr20[7] = str17;
                                objArr20[1] = str18;
                                objArr20[0] = str19;
                                objArr20[6] = str20;
                                objArr20[2] = str21;
                                int priority = Thread.currentThread().getPriority();
                                int i61 = i58 + ((((~((-120929535) | priority)) | 880881530) * 398) - 28834830) + (((~((~priority) | (-120929535))) | 880881530) * 398);
                                int i62 = (i61 << 13) ^ i61;
                                int i63 = i62 ^ (i62 >>> 17);
                                ((int[]) objArr20[c2])[0] = i63 ^ (i63 << 5);
                            } else {
                                ArrayList arrayList = new ArrayList();
                                arrayList.add((String) objArr2[5]);
                                arrayList.add((String) objArr2[3]);
                                arrayList.add((String) objArr2[7]);
                                arrayList.add((String) objArr2[1]);
                                arrayList.add((String) objArr2[0]);
                                arrayList.add((String) objArr2[6]);
                                arrayList.add((String) objArr2[2]);
                                int[] iArr3 = new int[i11];
                                int i64 = i11 - 1;
                                iArr3[i64] = 1;
                                Toast.makeText((Context) null, iArr3[((i11 * i64) % 2) - 1], 1).show();
                                Object[] objArr21 = new Object[10];
                                objArr21[i5] = new int[]{i};
                                objArr21[8] = new int[]{i};
                                objArr21[c2] = new int[1];
                                int i65 = ((int[]) objArr2[c2])[0];
                                int i66 = ((int[]) objArr2[i5])[0];
                                int i67 = ((int[]) objArr2[8])[0];
                                String str22 = (String) objArr2[5];
                                String str23 = (String) objArr2[3];
                                String str24 = (String) objArr2[7];
                                String str25 = (String) objArr2[1];
                                String str26 = (String) objArr2[0];
                                String str27 = (String) objArr2[6];
                                String str28 = (String) objArr2[2];
                                objArr21[5] = str22;
                                objArr21[3] = str23;
                                objArr21[7] = str24;
                                objArr21[1] = str25;
                                objArr21[0] = str26;
                                objArr21[6] = str27;
                                objArr21[2] = str28;
                                int i68 = ~(System.identityHashCode(this) | 126107365);
                                int i69 = i65 + (((887172984 | i68) * (-658)) - 866090174) + ((i68 | 811663640) * 658);
                                int i70 = (i69 << 13) ^ i69;
                                int i71 = i70 ^ (i70 >>> 17);
                                ((int[]) objArr21[c2])[0] = i71 ^ (i71 << 5);
                            }
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                            if (objE2 == null) {
                                int i72 = (SystemClock.elapsedRealtime() > r11 ? 1 : (SystemClock.elapsedRealtime() == r11 ? 0 : -1)) + 1104;
                                int maximumFlingVelocity = (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 18;
                                char cResolveSize = (char) (3186 - View.resolveSize(0, 0));
                                byte b4 = (byte) 0;
                                Object[] objArr22 = new Object[1];
                                r(b4, (byte) (b4 | 8), b4, objArr22);
                                objE2 = com.assaabloy.mobilekeys.api.internal.e.a(i72, maximumFlingVelocity, cResolveSize, -335408735, false, (String) objArr22[0], null);
                            }
                            j3 = ((Field) objE2).getLong(null);
                            c3 = 190;
                            if (j3 != -1) {
                                i21 = m + 63;
                                o = i21 % 128;
                                if (i21 % 2 == 0 ? j3 + 1988 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue() : j3 / 1988 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                                    Object[] objArr23 = new Object[1];
                                    q("楨\ued70業\uddbaꧤ\uaad1逫儬鮩嚗쥾㪋\u009eૢᡒ텄ꭃ쌬地䩧䏌\ue2b0\uf625ꔆꎞꀙ", (ViewConfiguration.getTapTimeout() >> 16) + 26, objArr23);
                                    Class<?> cls2 = Class.forName(((String) objArr23[0]).intern());
                                    Object[] objArr24 = new Object[1];
                                    p("戊ᮏ鄽ຢ葀㷘뭯ㄭ꺁\u2432\uddbb孑탮乿쐗綝זּ烄", Color.argb(0, 0, 0, 0) + 31123, objArr24);
                                    applicationContext = (Context) cls2.getMethod(((String) objArr24[0]).intern(), null).invoke(null, null);
                                    if (applicationContext != null) {
                                        if ((applicationContext instanceof ContextWrapper) || ((ContextWrapper) applicationContext).getBaseContext() != null) {
                                            applicationContext = applicationContext.getApplicationContext();
                                        } else {
                                            applicationContext = null;
                                        }
                                    }
                                    try {
                                        Object[] objArr25 = {applicationContext, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 0, -963968724};
                                        byte[] bArr2 = $$d;
                                        short s = (short) 85;
                                        Object[] objArr26 = new Object[1];
                                        s((byte) 45, (byte) (-bArr2[22]), s, objArr26);
                                        Class<?> cls3 = Class.forName((String) objArr26[0]);
                                        Object[] objArr27 = new Object[1];
                                        s(bArr2[190], (byte) (-bArr2[22]), s, objArr27);
                                        String str29 = (String) objArr27[0];
                                        Object[] objArr28 = new Object[1];
                                        u(new int[]{-267673131, -538330984, 239225690, -26555534, -1389135000, 1075266068, 318386255, -686992442, 1782354910, -572224026, 2059518915, 566294249}, 23 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), objArr28);
                                        objArr3 = (Object[]) cls3.getMethod(str29, Class.forName((String) objArr28[0]), cls, cls, cls).invoke(null, objArr25);
                                        if (applicationContext != null) {
                                            objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                                            if (objE3 == null) {
                                                int jumpTapTimeout = (ViewConfiguration.getJumpTapTimeout() >> 16) + 1105;
                                                int i73 = 19 - (SystemClock.elapsedRealtimeNanos() > r11 ? 1 : (SystemClock.elapsedRealtimeNanos() == r11 ? 0 : -1));
                                                char size = (char) (View.MeasureSpec.getSize(0) + 3186);
                                                byte b5 = (byte) 0;
                                                byte b10 = (byte) (b5 + 5);
                                                Object[] objArr29 = new Object[1];
                                                r(b5, b10, (byte) (b10 - 5), objArr29);
                                                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(jumpTapTimeout, i73, size, -319531486, false, (String) objArr29[0], null);
                                            }
                                            ((Field) objE3).set(null, objArr3);
                                            try {
                                                Long lValueOf2 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                                                objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                                                if (objE4 == null) {
                                                    float f3 = f2;
                                                    int i74 = 1105 - (PointF.length(f3, f3) > f3 ? 1 : (PointF.length(f3, f3) == f3 ? 0 : -1));
                                                    int pressedStateDuration = (ViewConfiguration.getPressedStateDuration() >> 16) + 18;
                                                    char scrollDefaultDelay = (char) (3186 - (ViewConfiguration.getScrollDefaultDelay() >> 16));
                                                    byte b11 = (byte) 0;
                                                    Object[] objArr30 = new Object[1];
                                                    r(b11, (byte) (b11 | 8), b11, objArr30);
                                                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(i74, pressedStateDuration, scrollDefaultDelay, -335408735, false, (String) objArr30[0], null);
                                                }
                                                ((Field) objE4).set(null, lValueOf2);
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
                                } else {
                                    Object objE18 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                                    if (objE18 == null) {
                                        int iMyTid = 1105 - (Process.myTid() >> 22);
                                        int i75 = (SystemClock.uptimeMillis() > r11 ? 1 : (SystemClock.uptimeMillis() == r11 ? 0 : -1)) + 17;
                                        char minimumFlingVelocity2 = (char) (3186 - (ViewConfiguration.getMinimumFlingVelocity() >> 16));
                                        byte b12 = (byte) 0;
                                        byte b13 = (byte) (b12 + 5);
                                        Object[] objArr31 = new Object[1];
                                        r(b12, b13, (byte) (b13 - 5), objArr31);
                                        objE18 = com.assaabloy.mobilekeys.api.internal.e.a(iMyTid, i75, minimumFlingVelocity2, -319531486, false, (String) objArr31[0], null);
                                    }
                                    Object[] objArr32 = (Object[]) ((Field) objE18).get(null);
                                    objArr3 = new Object[i5];
                                    objArr3[0] = new int[]{i};
                                    objArr3[1] = new int[]{i};
                                    objArr3[3] = new int[1];
                                    int i76 = ((int[]) objArr32[0])[0];
                                    int i77 = ((int[]) objArr32[1])[0];
                                    objArr3[2] = (String) objArr32[2];
                                    int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
                                    int i78 = ~iFreeMemory;
                                    int i79 = (((2115642708 + (((-677324357) | iFreeMemory) * (-676))) + (((~(50384952 | i78)) | 677324356) * 676)) + (((~(iFreeMemory | 727709308)) | ((~(i78 | (-677328493))) | 4136)) * 676)) - 963968724;
                                    int i80 = (i79 << 13) ^ i79;
                                    int i81 = i80 ^ (i80 >>> 17);
                                    ((int[]) objArr3[3])[0] = i81 ^ (i81 << 5);
                                    o = (m + 77) % 128;
                                }
                                c3 = 190;
                            } else {
                                Object[] objArr210 = new Object[1];
                                q("楨\ued70業\uddbaꧤ\uaad1逫儬鮩嚗쥾㪋\u009eૢᡒ텄ꭃ쌬地䩧䏌\ue2b0\uf625ꔆꎞꀙ", (ViewConfiguration.getTapTimeout() >> 16) + 26, objArr210);
                                Class<?> cls4 = Class.forName(((String) objArr210[0]).intern());
                                Object[] objArr211 = new Object[1];
                                p("戊ᮏ鄽ຢ葀㷘뭯ㄭ꺁\u2432\uddbb孑탮乿쐗綝זּ烄", Color.argb(0, 0, 0, 0) + 31123, objArr211);
                                applicationContext = (Context) cls4.getMethod(((String) objArr211[0]).intern(), null).invoke(null, null);
                                if (applicationContext != null) {
                                    if (applicationContext instanceof ContextWrapper) {
                                        applicationContext = applicationContext.getApplicationContext();
                                    } else {
                                        applicationContext = applicationContext.getApplicationContext();
                                    }
                                }
                                Object[] objArr212 = {applicationContext, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 0, -963968724};
                                byte[] bArr3 = $$d;
                                short s2 = (short) 85;
                                Object[] objArr213 = new Object[1];
                                s((byte) 45, (byte) (-bArr3[22]), s2, objArr213);
                                Class<?> cls5 = Class.forName((String) objArr213[0]);
                                Object[] objArr214 = new Object[1];
                                s(bArr3[190], (byte) (-bArr3[22]), s2, objArr214);
                                String str210 = (String) objArr214[0];
                                Object[] objArr215 = new Object[1];
                                u(new int[]{-267673131, -538330984, 239225690, -26555534, -1389135000, 1075266068, 318386255, -686992442, 1782354910, -572224026, 2059518915, 566294249}, 23 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), objArr215);
                                objArr3 = (Object[]) cls5.getMethod(str210, Class.forName((String) objArr215[0]), cls, cls, cls).invoke(null, objArr212);
                                if (applicationContext != null) {
                                    objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                                    if (objE3 == null) {
                                        int jumpTapTimeout2 = (ViewConfiguration.getJumpTapTimeout() >> 16) + 1105;
                                        int i710 = 19 - (SystemClock.elapsedRealtimeNanos() > r11 ? 1 : (SystemClock.elapsedRealtimeNanos() == r11 ? 0 : -1));
                                        char size2 = (char) (View.MeasureSpec.getSize(0) + 3186);
                                        byte b14 = (byte) 0;
                                        byte b15 = (byte) (b14 + 5);
                                        Object[] objArr216 = new Object[1];
                                        r(b14, b15, (byte) (b15 - 5), objArr216);
                                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(jumpTapTimeout2, i710, size2, -319531486, false, (String) objArr216[0], null);
                                    }
                                    ((Field) objE3).set(null, objArr3);
                                    Long lValueOf3 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                                    objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                                    if (objE4 == null) {
                                        float f4 = f2;
                                        int i711 = 1105 - (PointF.length(f4, f4) > f4 ? 1 : (PointF.length(f4, f4) == f4 ? 0 : -1));
                                        int pressedStateDuration2 = (ViewConfiguration.getPressedStateDuration() >> 16) + 18;
                                        char scrollDefaultDelay2 = (char) (3186 - (ViewConfiguration.getScrollDefaultDelay() >> 16));
                                        byte b16 = (byte) 0;
                                        Object[] objArr33 = new Object[1];
                                        r(b16, (byte) (b16 | 8), b16, objArr33);
                                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(i711, pressedStateDuration2, scrollDefaultDelay2, -335408735, false, (String) objArr33[0], null);
                                    }
                                    ((Field) objE4).set(null, lValueOf3);
                                } else {
                                    c3 = 190;
                                }
                            }
                            i12 = ((int[]) objArr3[1])[0];
                            i13 = ((int[]) objArr3[0])[0];
                            if (i13 == i12) {
                                Object[] objArr34 = {new int[]{i}, new int[]{i}, str, new int[1]};
                                int i82 = ((int[]) objArr3[3])[0];
                                int i83 = ((int[]) objArr3[0])[0];
                                int i84 = ((int[]) objArr3[1])[0];
                                String str30 = (String) objArr3[2];
                                int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
                                int i85 = ~iMaxMemory;
                                int i86 = i82 + 295076880 + (((~((-896279767) | i85)) | (~(168566321 | i85))) * (-867)) + (((~((-896279767) | iMaxMemory)) | 895492294 | (~(168566321 | iMaxMemory))) * (-1734)) + (((~(iMaxMemory | 1064058615)) | (~(i85 | (-895492295))) | (~((-787473) | iMaxMemory))) * 867);
                                int i87 = (i86 << 13) ^ i86;
                                int i88 = i87 ^ (i87 >>> 17);
                                i14 = 0;
                                ((int[]) objArr34[3])[0] = i88 ^ (i88 << 5);
                            } else {
                                Toast.makeText((Context) null, i13 / (((i13 - 1) * i13) % 2), 0).show();
                                Object[] objArr35 = {new int[]{i}, new int[]{i}, str, new int[1]};
                                int i89 = ((int[]) objArr3[3])[0];
                                int i90 = ((int[]) objArr3[0])[0];
                                int i91 = ((int[]) objArr3[1])[0];
                                String str31 = (String) objArr3[2];
                                int iIdentityHashCode = System.identityHashCode(this);
                                int i92 = i89 + 137562880 + (((~((-668742807) | iIdentityHashCode)) | (-58970639)) * (-964)) + (((~((~iIdentityHashCode) | (-668742807))) | 610018448) * (-964));
                                int i93 = (i92 << 13) ^ i92;
                                int i94 = i93 ^ (i93 >>> 17);
                                i14 = 0;
                                ((int[]) objArr35[3])[0] = i94 ^ (i94 << 5);
                            }
                            objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                            if (objE5 == null) {
                                int capsMode = TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, i14, i14) + 1105;
                                int iIndexOf2 = 18 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i14);
                                char cIndexOf = (char) (3185 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i14));
                                byte b17 = (byte) i14;
                                Object[] objArr36 = new Object[1];
                                r(b17, (byte) (b17 | 6), b17, objArr36);
                                objE5 = com.assaabloy.mobilekeys.api.internal.e.a(capsMode, iIndexOf2, cIndexOf, -320442717, false, (String) objArr36[i14], null);
                            }
                            j4 = ((Field) objE5).getLong(null);
                            if (j4 != -1 || j4 + 1966 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                                Object[] objArr37 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), -695876247};
                                int i95 = $$e;
                                byte[] bArr4 = $$d;
                                Object[] objArr38 = new Object[1];
                                s((byte) (i95 & 120), (byte) (-bArr4[22]), (short) (i95 & 120), objArr38);
                                Class<?> cls6 = Class.forName((String) objArr38[0]);
                                Object[] objArr39 = new Object[1];
                                s(bArr4[c3], bArr4[5], (short) 226, objArr39);
                                objArr4 = (Object[]) cls6.getMethod((String) objArr39[0], cls, cls).invoke(null, objArr37);
                                objE6 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                                if (objE6 == null) {
                                    int i96 = (SystemClock.elapsedRealtime() > r11 ? 1 : (SystemClock.elapsedRealtime() == r11 ? 0 : -1)) + 1104;
                                    int iIndexOf3 = 17 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0');
                                    char c10 = (char) (3187 - (ViewConfiguration.getGlobalActionKeyTimeout() > r11 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r11 ? 0 : -1)));
                                    byte b18 = (byte) 0;
                                    byte b19 = b18;
                                    Object[] objArr40 = new Object[1];
                                    r(b18, b19, b19, objArr40);
                                    objE6 = com.assaabloy.mobilekeys.api.internal.e.a(i96, iIndexOf3, c10, -323822119, false, (String) objArr40[0], null);
                                }
                                ((Field) objE6).set(null, objArr4);
                                try {
                                    Long lValueOf4 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                                    objE7 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                                    if (objE7 == null) {
                                        int i97 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 1105;
                                        int offsetBefore = 18 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
                                        char cCombineMeasuredStates = (char) (3186 - View.combineMeasuredStates(0, 0));
                                        byte b20 = (byte) 0;
                                        Object[] objArr41 = new Object[1];
                                        r(b20, (byte) (b20 | 6), b20, objArr41);
                                        objE7 = com.assaabloy.mobilekeys.api.internal.e.a(i97, offsetBefore, cCombineMeasuredStates, -320442717, false, (String) objArr41[0], null);
                                    }
                                    ((Field) objE7).set(null, lValueOf4);
                                } catch (Exception unused2) {
                                    throw new RuntimeException();
                                }
                            } else {
                                Object objE19 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                                if (objE19 == null) {
                                    int absoluteGravity = 1105 - Gravity.getAbsoluteGravity(0, 0);
                                    int scrollBarFadeDuration = 18 - (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                                    char packedPositionGroup2 = (char) (ExpandableListView.getPackedPositionGroup(r11) + 3186);
                                    byte b21 = (byte) 0;
                                    byte b22 = b21;
                                    Object[] objArr42 = new Object[1];
                                    r(b21, b22, b22, objArr42);
                                    objE19 = com.assaabloy.mobilekeys.api.internal.e.a(absoluteGravity, scrollBarFadeDuration, packedPositionGroup2, -323822119, false, (String) objArr42[0], null);
                                }
                                Object[] objArr43 = (Object[]) ((Field) objE19).get(null);
                                objArr4 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                                int i98 = ((int[]) objArr43[0])[0];
                                int i99 = ((int[]) objArr43[1])[0];
                                String str32 = (String) objArr43[2];
                                int iIdentityHashCode2 = System.identityHashCode(this);
                                int i100 = ~iIdentityHashCode2;
                                int i101 = (((276990826 + ((~((-138151458) | i100)) * 979)) + ((iIdentityHashCode2 | 589561987) * (-979))) + (((~(iIdentityHashCode2 | (-138151458))) | (~(i100 | 589561987))) * 979)) - 695876247;
                                int i102 = (i101 << 13) ^ i101;
                                int i103 = i102 ^ (i102 >>> 17);
                                ((int[]) objArr4[3])[0] = i103 ^ (i103 << 5);
                            }
                            i15 = ((int[]) objArr4[1])[0];
                            i16 = ((int[]) objArr4[0])[0];
                            if (i16 == i15) {
                                new ArrayList().add((String) objArr4[2]);
                                throw new RuntimeException(String.valueOf(i16));
                            }
                            m = (o + 47) % 128;
                            Object[] objArr44 = {new int[]{i}, new int[]{i}, str, new int[1]};
                            int i104 = ((int[]) objArr4[3])[0];
                            int i105 = ((int[]) objArr4[0])[0];
                            int i106 = ((int[]) objArr4[1])[0];
                            String str33 = (String) objArr4[2];
                            int iIdentityHashCode3 = System.identityHashCode(this);
                            int i107 = i104 + 474790404 + (((~(401064767 | iIdentityHashCode3)) | (-402637696) | (~(326648677 | iIdentityHashCode3))) * (-744)) + (((~iIdentityHashCode3) | 325075749) * 744) + ((iIdentityHashCode3 | 402637695) * 744);
                            int i108 = (i107 << 13) ^ i107;
                            int i109 = i108 ^ (i108 >>> 17);
                            ((int[]) objArr44[3])[0] = i109 ^ (i109 << 5);
                            objE8 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                            if (objE8 == null) {
                                int iIndexOf4 = 1104 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0);
                                int offsetBefore2 = 18 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
                                char c11 = (char) ((ExpandableListView.getPackedPositionForChild(0, 0) > r11 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == r11 ? 0 : -1)) + 3187);
                                byte b23 = (byte) 0;
                                Object[] objArr45 = new Object[1];
                                r(b23, (byte) (b23 | 7), b23, objArr45);
                                objE8 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf4, offsetBefore2, c11, -334464736, false, (String) objArr45[0], null);
                            }
                            j5 = ((Field) objE8).getLong(null);
                            if (j5 != -1 || j5 + 2010 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                                Object[] objArr46 = new Object[1];
                                q("楨\ued70業\uddbaꧤ\uaad1逫儬鮩嚗쥾㪋\u009eૢᡒ텄ꭃ쌬地䩧䏌\ue2b0\uf625ꔆꎞꀙ", ((Process.getThreadPriority(0) + 20) >> 6) + 26, objArr46);
                                Class<?> cls7 = Class.forName(((String) objArr46[0]).intern());
                                Object[] objArr47 = new Object[1];
                                p("戊ᮏ鄽ຢ葀㷘뭯ㄭ꺁\u2432\uddbb孑탮乿쐗綝זּ烄", KeyEvent.normalizeMetaState(0) + 31123, objArr47);
                                applicationContext2 = (Context) cls7.getMethod(((String) objArr47[0]).intern(), null).invoke(null, null);
                                if (applicationContext2 == null) {
                                    obj3 = null;
                                } else {
                                    if (applicationContext2 instanceof ContextWrapper) {
                                        i18 = o + 55;
                                        m = i18 % 128;
                                        if (i18 % 2 != 0) {
                                            ((ContextWrapper) applicationContext2).getBaseContext();
                                            throw null;
                                        }
                                        if (((ContextWrapper) applicationContext2).getBaseContext() == null) {
                                            o = (m + 79) % 128;
                                            applicationContext2 = null;
                                            obj3 = null;
                                        }
                                    }
                                    obj3 = null;
                                    applicationContext2 = applicationContext2.getApplicationContext();
                                }
                                Object[] objArr48 = {applicationContext2, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(obj3, this)).intValue()), 1029043466};
                                byte[] bArr5 = $$d;
                                Object[] objArr49 = new Object[1];
                                s((byte) 51, (byte) (-bArr5[22]), (short) ($$e & 984), objArr49);
                                Class<?> cls8 = Class.forName((String) objArr49[0]);
                                Object[] objArr50 = new Object[1];
                                s(bArr5[c3], (byte) (-bArr5[22]), (short) 85, objArr50);
                                String str34 = (String) objArr50[0];
                                Object[] objArr51 = new Object[1];
                                u(new int[]{-267673131, -538330984, 239225690, -26555534, -1389135000, 1075266068, 318386255, -686992442, 1782354910, -572224026, 2059518915, 566294249}, (Process.myTid() >> 22) + 23, objArr51);
                                objArr5 = (Object[]) cls8.getMethod(str34, Class.forName((String) objArr51[0]), cls, cls).invoke(null, objArr48);
                                if (applicationContext2 != null) {
                                    i17 = m + 17;
                                    o = i17 % 128;
                                    try {
                                        if (i17 % 2 == 0) {
                                            objE11 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                                            if (objE11 == null) {
                                                int i110 = (SystemClock.elapsedRealtimeNanos() > r11 ? 1 : (SystemClock.elapsedRealtimeNanos() == r11 ? 0 : -1)) + 1104;
                                                int iResolveOpacity = 18 - Drawable.resolveOpacity(0, 0);
                                                char maximumFlingVelocity2 = (char) (3186 - (ViewConfiguration.getMaximumFlingVelocity() >> 16));
                                                byte length4 = (byte) $$a.length;
                                                Object[] objArr52 = new Object[1];
                                                r((byte) 0, length4, (byte) (length4 - 4), objArr52);
                                                objE11 = com.assaabloy.mobilekeys.api.internal.e.a(i110, iResolveOpacity, maximumFlingVelocity2, -319111259, false, (String) objArr52[0], null);
                                            }
                                            ((Field) objE11).set(null, objArr5);
                                            lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, new Class[1]).invoke(null, new Object[1])).longValue());
                                            objE10 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                                            if (objE10 == null) {
                                                int defaultSize = View.getDefaultSize(0, 0) + 1105;
                                                int trimmedLength = TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 18;
                                                char threadPriority = (char) (((Process.getThreadPriority(0) + 20) >> 6) + 3186);
                                                byte b24 = (byte) 0;
                                                Object[] objArr53 = new Object[1];
                                                r(b24, (byte) (b24 | 7), b24, objArr53);
                                                objE10 = com.assaabloy.mobilekeys.api.internal.e.a(defaultSize, trimmedLength, threadPriority, -334464736, false, (String) objArr53[0], null);
                                            }
                                        } else {
                                            objE9 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                                            if (objE9 == null) {
                                                int i111 = 1106 - (ViewConfiguration.getGlobalActionKeyTimeout() > r11 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r11 ? 0 : -1));
                                                int tapTimeout = 18 - (ViewConfiguration.getTapTimeout() >> 16);
                                                char pressedStateDuration3 = (char) ((ViewConfiguration.getPressedStateDuration() >> 16) + 3186);
                                                byte length5 = (byte) $$a.length;
                                                Object[] objArr54 = new Object[1];
                                                r((byte) 0, length5, (byte) (length5 - 4), objArr54);
                                                objE9 = com.assaabloy.mobilekeys.api.internal.e.a(i111, tapTimeout, pressedStateDuration3, -319111259, false, (String) objArr54[0], null);
                                            }
                                            ((Field) objE9).set(null, objArr5);
                                            lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                                            objE10 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                                            if (objE10 == null) {
                                                int packedPositionType = ExpandableListView.getPackedPositionType(r11) + 1105;
                                                int i112 = 18 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                                                char deadChar = (char) (KeyEvent.getDeadChar(0, 0) + 3186);
                                                byte b25 = (byte) 0;
                                                Object[] objArr55 = new Object[1];
                                                r(b25, (byte) (b25 | 7), b25, objArr55);
                                                objE10 = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionType, i112, deadChar, -334464736, false, (String) objArr55[0], null);
                                            }
                                        }
                                        ((Field) objE10).set(null, lValueOf);
                                    } catch (Exception unused3) {
                                        throw new RuntimeException();
                                    }
                                }
                                objArr6 = objArr5;
                            } else {
                                Object objE20 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                                if (objE20 == null) {
                                    int i113 = 1106 - (SystemClock.elapsedRealtime() > r11 ? 1 : (SystemClock.elapsedRealtime() == r11 ? 0 : -1));
                                    int iBlue = 18 - Color.blue(0);
                                    char defaultSize2 = (char) (View.getDefaultSize(0, 0) + 3186);
                                    byte length6 = (byte) $$a.length;
                                    Object[] objArr56 = new Object[1];
                                    r((byte) 0, length6, (byte) (length6 - 4), objArr56);
                                    objE20 = com.assaabloy.mobilekeys.api.internal.e.a(i113, iBlue, defaultSize2, -319111259, false, (String) objArr56[0], null);
                                }
                                Object[] objArr57 = (Object[]) ((Field) objE20).get(null);
                                objArr6 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                                int i114 = ((int[]) objArr57[0])[0];
                                int i115 = ((int[]) objArr57[1])[0];
                                String str35 = (String) objArr57[2];
                                int iIdentityHashCode4 = System.identityHashCode(this);
                                int i116 = 1737509456 + (((-302915909) | iIdentityHashCode4) * (-627)) + (((~((-223469241) | iIdentityHashCode4)) | 504244204) * (-627)) + (((~(iIdentityHashCode4 | 504244204)) | (~((~iIdentityHashCode4) | 223469240))) * 627) + 1029043466;
                                int i117 = (i116 << 13) ^ i116;
                                int i118 = i117 ^ (i117 >>> 17);
                                ((int[]) objArr6[3])[0] = i118 ^ (i118 << 5);
                            }
                            i19 = ((int[]) objArr6[1])[0];
                            i20 = ((int[]) objArr6[0])[0];
                            if (i20 == i19) {
                                throw new RuntimeException(String.valueOf(i20));
                            }
                            Object[] objArr58 = {new int[]{i}, new int[]{i}, str, new int[1]};
                            int i119 = ((int[]) objArr6[3])[0];
                            int i120 = ((int[]) objArr6[0])[0];
                            int i121 = ((int[]) objArr6[1])[0];
                            String str36 = (String) objArr6[2];
                            int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
                            int i122 = i119 + 1156881284 + (((~((-67112970) | (~iElapsedRealtime))) | (~(660600475 | iElapsedRealtime))) * (-272)) + (((~((-625185930) | iElapsedRealtime)) | 558072960) * (-272)) + (((~(iElapsedRealtime | 625185929)) | 102527515) * 272);
                            int i123 = (i122 << 13) ^ i122;
                            int i124 = i123 ^ (i123 >>> 17);
                            ((int[]) objArr58[3])[0] = i124 ^ (i124 << 5);
                            ECDomainParameters eCDomainParameters = c;
                            ECPublicKeyParameters eCPublicKeyParameters = new ECPublicKeyParameters(eCDomainParameters.getCurve().decodePoint(bArr), eCDomainParameters);
                            ECDHBasicAgreement eCDHBasicAgreement = new ECDHBasicAgreement();
                            eCDHBasicAgreement.init(this.i);
                            return BigIntegers.asUnsignedByteArray(32, eCDHBasicAgreement.calculateAgreement(eCPublicKeyParameters));
                        }
                        c2 = '\t';
                        f2 = 0.0f;
                        i5 = 4;
                        int iIntValue2 = ((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue();
                        Object[] objArr59 = new Object[i24];
                        objArr59[2] = 1514732980;
                        objArr59[1] = 0;
                        objArr59[0] = Integer.valueOf(iIntValue2);
                        objE12 = com.assaabloy.mobilekeys.api.internal.e.e(249143945);
                        if (objE12 == null) {
                            int maximumFlingVelocity3 = 1217 - (ViewConfiguration.getMaximumFlingVelocity() >> 16);
                            int deadChar2 = KeyEvent.getDeadChar(0, 0) + 19;
                            char cLastIndexOf = (char) ((-1) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'));
                            byte b26 = (byte) 0;
                            Object[] objArr60 = new Object[1];
                            r(b26, (byte) (b26 | 7), b26, objArr60);
                            objE12 = com.assaabloy.mobilekeys.api.internal.e.a(maximumFlingVelocity3, deadChar2, cLastIndexOf, -1463968880, false, (String) objArr60[0], new Class[]{cls, cls, cls});
                        }
                        objArr2 = (Object[]) ((Method) objE12).invoke(null, objArr59);
                        objE13 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
                        if (objE13 == null) {
                            int iMakeMeasureSpec = 1217 - View.MeasureSpec.makeMeasureSpec(0, 0);
                            int packedPositionChild = ExpandableListView.getPackedPositionChild(r11) + 20;
                            char c12 = (char) (TypedValue.complexToFloat(0) > f2 ? 1 : (TypedValue.complexToFloat(0) == f2 ? 0 : -1));
                            byte length7 = (byte) $$a.length;
                            Object[] objArr61 = new Object[1];
                            r((byte) 0, length7, (byte) (length7 - 4), objArr61);
                            objE13 = com.assaabloy.mobilekeys.api.internal.e.a(iMakeMeasureSpec, packedPositionChild, c12, 1662870441, false, (String) objArr61[0], null);
                        }
                        ((Field) objE13).set(null, objArr2);
                        Long lValueOf5 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        objE14 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
                        if (objE14 == null) {
                            int iNormalizeMetaState = KeyEvent.normalizeMetaState(0) + 1217;
                            int iRed = 19 - Color.red(0);
                            char gidForName = (char) ((-1) - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING));
                            byte b27 = (byte) 0;
                            Object[] objArr62 = new Object[1];
                            r(b27, (byte) (b27 | 8), b27, objArr62);
                            objE14 = com.assaabloy.mobilekeys.api.internal.e.a(iNormalizeMetaState, iRed, gidForName, 1663354293, false, (String) objArr62[0], null);
                        }
                        ((Field) objE14).set(null, lValueOf5);
                        i10 = ((int[]) objArr2[8])[0];
                        i11 = ((int[]) objArr2[i5])[0];
                        if (i11 == i10) {
                            Object[] objArr217 = new Object[10];
                            objArr217[i5] = new int[]{i59};
                            objArr217[8] = new int[]{i60};
                            objArr217[c2] = new int[1];
                            int i510 = ((int[]) objArr2[c2])[0];
                            int i511 = ((int[]) objArr2[i5])[0];
                            int i610 = ((int[]) objArr2[8])[0];
                            String str110 = (String) objArr2[5];
                            String str111 = (String) objArr2[3];
                            String str112 = (String) objArr2[7];
                            String str113 = (String) objArr2[1];
                            String str114 = (String) objArr2[0];
                            String str211 = (String) objArr2[6];
                            String str212 = (String) objArr2[2];
                            objArr217[5] = str110;
                            objArr217[3] = str111;
                            objArr217[7] = str112;
                            objArr217[1] = str113;
                            objArr217[0] = str114;
                            objArr217[6] = str211;
                            objArr217[2] = str212;
                            int priority2 = Thread.currentThread().getPriority();
                            int i611 = i510 + ((((~((-120929535) | priority2)) | 880881530) * 398) - 28834830) + (((~((~priority2) | (-120929535))) | 880881530) * 398);
                            int i612 = (i611 << 13) ^ i611;
                            int i613 = i612 ^ (i612 >>> 17);
                            ((int[]) objArr217[c2])[0] = i613 ^ (i613 << 5);
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add((String) objArr2[5]);
                            arrayList2.add((String) objArr2[3]);
                            arrayList2.add((String) objArr2[7]);
                            arrayList2.add((String) objArr2[1]);
                            arrayList2.add((String) objArr2[0]);
                            arrayList2.add((String) objArr2[6]);
                            arrayList2.add((String) objArr2[2]);
                            int[] iArr4 = new int[i11];
                            int i614 = i11 - 1;
                            iArr4[i614] = 1;
                            Toast.makeText((Context) null, iArr4[((i11 * i614) % 2) - 1], 1).show();
                            Object[] objArr218 = new Object[10];
                            objArr218[i5] = new int[]{i66};
                            objArr218[8] = new int[]{i67};
                            objArr218[c2] = new int[1];
                            int i615 = ((int[]) objArr2[c2])[0];
                            int i616 = ((int[]) objArr2[i5])[0];
                            int i617 = ((int[]) objArr2[8])[0];
                            String str213 = (String) objArr2[5];
                            String str214 = (String) objArr2[3];
                            String str215 = (String) objArr2[7];
                            String str216 = (String) objArr2[1];
                            String str217 = (String) objArr2[0];
                            String str218 = (String) objArr2[6];
                            String str219 = (String) objArr2[2];
                            objArr218[5] = str213;
                            objArr218[3] = str214;
                            objArr218[7] = str215;
                            objArr218[1] = str216;
                            objArr218[0] = str217;
                            objArr218[6] = str218;
                            objArr218[2] = str219;
                            int i618 = ~(System.identityHashCode(this) | 126107365);
                            int i619 = i615 + (((887172984 | i618) * (-658)) - 866090174) + ((i618 | 811663640) * 658);
                            int i712 = (i619 << 13) ^ i619;
                            int i713 = i712 ^ (i712 >>> 17);
                            ((int[]) objArr218[c2])[0] = i713 ^ (i713 << 5);
                        }
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                        if (objE2 == null) {
                            int i714 = (SystemClock.elapsedRealtime() > r11 ? 1 : (SystemClock.elapsedRealtime() == r11 ? 0 : -1)) + 1104;
                            int maximumFlingVelocity4 = (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 18;
                            char cResolveSize2 = (char) (3186 - View.resolveSize(0, 0));
                            byte b28 = (byte) 0;
                            Object[] objArr219 = new Object[1];
                            r(b28, (byte) (b28 | 8), b28, objArr219);
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(i714, maximumFlingVelocity4, cResolveSize2, -335408735, false, (String) objArr219[0], null);
                        }
                        j3 = ((Field) objE2).getLong(null);
                        c3 = 190;
                        if (j3 != -1) {
                            i21 = m + 63;
                            o = i21 % 128;
                            if (i21 % 2 == 0) {
                                Object[] objArr2110 = new Object[1];
                                q("楨\ued70業\uddbaꧤ\uaad1逫儬鮩嚗쥾㪋\u009eૢᡒ텄ꭃ쌬地䩧䏌\ue2b0\uf625ꔆꎞꀙ", (ViewConfiguration.getTapTimeout() >> 16) + 26, objArr2110);
                                Class<?> cls9 = Class.forName(((String) objArr2110[0]).intern());
                                Object[] objArr2111 = new Object[1];
                                p("戊ᮏ鄽ຢ葀㷘뭯ㄭ꺁\u2432\uddbb孑탮乿쐗綝זּ烄", Color.argb(0, 0, 0, 0) + 31123, objArr2111);
                                applicationContext = (Context) cls9.getMethod(((String) objArr2111[0]).intern(), null).invoke(null, null);
                                if (applicationContext != null) {
                                    if (applicationContext instanceof ContextWrapper) {
                                        applicationContext = applicationContext.getApplicationContext();
                                    } else {
                                        applicationContext = applicationContext.getApplicationContext();
                                    }
                                }
                                Object[] objArr2112 = {applicationContext, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 0, -963968724};
                                byte[] bArr6 = $$d;
                                short s3 = (short) 85;
                                Object[] objArr2113 = new Object[1];
                                s((byte) 45, (byte) (-bArr6[22]), s3, objArr2113);
                                Class<?> cls10 = Class.forName((String) objArr2113[0]);
                                Object[] objArr2114 = new Object[1];
                                s(bArr6[190], (byte) (-bArr6[22]), s3, objArr2114);
                                String str2110 = (String) objArr2114[0];
                                Object[] objArr2115 = new Object[1];
                                u(new int[]{-267673131, -538330984, 239225690, -26555534, -1389135000, 1075266068, 318386255, -686992442, 1782354910, -572224026, 2059518915, 566294249}, 23 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), objArr2115);
                                objArr3 = (Object[]) cls10.getMethod(str2110, Class.forName((String) objArr2115[0]), cls, cls, cls).invoke(null, objArr2112);
                                if (applicationContext != null) {
                                    objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                                    if (objE3 == null) {
                                        int jumpTapTimeout3 = (ViewConfiguration.getJumpTapTimeout() >> 16) + 1105;
                                        int i715 = 19 - (SystemClock.elapsedRealtimeNanos() > r11 ? 1 : (SystemClock.elapsedRealtimeNanos() == r11 ? 0 : -1));
                                        char size3 = (char) (View.MeasureSpec.getSize(0) + 3186);
                                        byte b110 = (byte) 0;
                                        byte b111 = (byte) (b110 + 5);
                                        Object[] objArr2116 = new Object[1];
                                        r(b110, b111, (byte) (b111 - 5), objArr2116);
                                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(jumpTapTimeout3, i715, size3, -319531486, false, (String) objArr2116[0], null);
                                    }
                                    ((Field) objE3).set(null, objArr3);
                                    Long lValueOf6 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                                    objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                                    if (objE4 == null) {
                                        float f5 = f2;
                                        int i716 = 1105 - (PointF.length(f5, f5) > f5 ? 1 : (PointF.length(f5, f5) == f5 ? 0 : -1));
                                        int pressedStateDuration4 = (ViewConfiguration.getPressedStateDuration() >> 16) + 18;
                                        char scrollDefaultDelay3 = (char) (3186 - (ViewConfiguration.getScrollDefaultDelay() >> 16));
                                        byte b112 = (byte) 0;
                                        Object[] objArr310 = new Object[1];
                                        r(b112, (byte) (b112 | 8), b112, objArr310);
                                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(i716, pressedStateDuration4, scrollDefaultDelay3, -335408735, false, (String) objArr310[0], null);
                                    }
                                    ((Field) objE4).set(null, lValueOf6);
                                } else {
                                    c3 = 190;
                                }
                            } else {
                                Object[] objArr2117 = new Object[1];
                                q("楨\ued70業\uddbaꧤ\uaad1逫儬鮩嚗쥾㪋\u009eૢᡒ텄ꭃ쌬地䩧䏌\ue2b0\uf625ꔆꎞꀙ", (ViewConfiguration.getTapTimeout() >> 16) + 26, objArr2117);
                                Class<?> cls11 = Class.forName(((String) objArr2117[0]).intern());
                                Object[] objArr2118 = new Object[1];
                                p("戊ᮏ鄽ຢ葀㷘뭯ㄭ꺁\u2432\uddbb孑탮乿쐗綝זּ烄", Color.argb(0, 0, 0, 0) + 31123, objArr2118);
                                applicationContext = (Context) cls11.getMethod(((String) objArr2118[0]).intern(), null).invoke(null, null);
                                if (applicationContext != null) {
                                    if (applicationContext instanceof ContextWrapper) {
                                        applicationContext = applicationContext.getApplicationContext();
                                    } else {
                                        applicationContext = applicationContext.getApplicationContext();
                                    }
                                }
                                Object[] objArr2119 = {applicationContext, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 0, -963968724};
                                byte[] bArr7 = $$d;
                                short s4 = (short) 85;
                                Object[] objArr21110 = new Object[1];
                                s((byte) 45, (byte) (-bArr7[22]), s4, objArr21110);
                                Class<?> cls12 = Class.forName((String) objArr21110[0]);
                                Object[] objArr21111 = new Object[1];
                                s(bArr7[190], (byte) (-bArr7[22]), s4, objArr21111);
                                String str2111 = (String) objArr21111[0];
                                Object[] objArr21112 = new Object[1];
                                u(new int[]{-267673131, -538330984, 239225690, -26555534, -1389135000, 1075266068, 318386255, -686992442, 1782354910, -572224026, 2059518915, 566294249}, 23 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), objArr21112);
                                objArr3 = (Object[]) cls12.getMethod(str2111, Class.forName((String) objArr21112[0]), cls, cls, cls).invoke(null, objArr2119);
                                if (applicationContext != null) {
                                    objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                                    if (objE3 == null) {
                                        int jumpTapTimeout4 = (ViewConfiguration.getJumpTapTimeout() >> 16) + 1105;
                                        int i717 = 19 - (SystemClock.elapsedRealtimeNanos() > r11 ? 1 : (SystemClock.elapsedRealtimeNanos() == r11 ? 0 : -1));
                                        char size4 = (char) (View.MeasureSpec.getSize(0) + 3186);
                                        byte b113 = (byte) 0;
                                        byte b114 = (byte) (b113 + 5);
                                        Object[] objArr21113 = new Object[1];
                                        r(b113, b114, (byte) (b114 - 5), objArr21113);
                                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(jumpTapTimeout4, i717, size4, -319531486, false, (String) objArr21113[0], null);
                                    }
                                    ((Field) objE3).set(null, objArr3);
                                    Long lValueOf7 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                                    objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                                    if (objE4 == null) {
                                        float f10 = f2;
                                        int i718 = 1105 - (PointF.length(f10, f10) > f10 ? 1 : (PointF.length(f10, f10) == f10 ? 0 : -1));
                                        int pressedStateDuration5 = (ViewConfiguration.getPressedStateDuration() >> 16) + 18;
                                        char scrollDefaultDelay4 = (char) (3186 - (ViewConfiguration.getScrollDefaultDelay() >> 16));
                                        byte b115 = (byte) 0;
                                        Object[] objArr311 = new Object[1];
                                        r(b115, (byte) (b115 | 8), b115, objArr311);
                                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(i718, pressedStateDuration5, scrollDefaultDelay4, -335408735, false, (String) objArr311[0], null);
                                    }
                                    ((Field) objE4).set(null, lValueOf7);
                                } else {
                                    c3 = 190;
                                }
                            }
                        } else {
                            Object[] objArr21114 = new Object[1];
                            q("楨\ued70業\uddbaꧤ\uaad1逫儬鮩嚗쥾㪋\u009eૢᡒ텄ꭃ쌬地䩧䏌\ue2b0\uf625ꔆꎞꀙ", (ViewConfiguration.getTapTimeout() >> 16) + 26, objArr21114);
                            Class<?> cls13 = Class.forName(((String) objArr21114[0]).intern());
                            Object[] objArr21115 = new Object[1];
                            p("戊ᮏ鄽ຢ葀㷘뭯ㄭ꺁\u2432\uddbb孑탮乿쐗綝זּ烄", Color.argb(0, 0, 0, 0) + 31123, objArr21115);
                            applicationContext = (Context) cls13.getMethod(((String) objArr21115[0]).intern(), null).invoke(null, null);
                            if (applicationContext != null) {
                                if (applicationContext instanceof ContextWrapper) {
                                    applicationContext = applicationContext.getApplicationContext();
                                } else {
                                    applicationContext = applicationContext.getApplicationContext();
                                }
                            }
                            Object[] objArr21116 = {applicationContext, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 0, -963968724};
                            byte[] bArr8 = $$d;
                            short s10 = (short) 85;
                            Object[] objArr21117 = new Object[1];
                            s((byte) 45, (byte) (-bArr8[22]), s10, objArr21117);
                            Class<?> cls14 = Class.forName((String) objArr21117[0]);
                            Object[] objArr21118 = new Object[1];
                            s(bArr8[190], (byte) (-bArr8[22]), s10, objArr21118);
                            String str2112 = (String) objArr21118[0];
                            Object[] objArr21119 = new Object[1];
                            u(new int[]{-267673131, -538330984, 239225690, -26555534, -1389135000, 1075266068, 318386255, -686992442, 1782354910, -572224026, 2059518915, 566294249}, 23 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), objArr21119);
                            objArr3 = (Object[]) cls14.getMethod(str2112, Class.forName((String) objArr21119[0]), cls, cls, cls).invoke(null, objArr21116);
                            if (applicationContext != null) {
                                objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                                if (objE3 == null) {
                                    int jumpTapTimeout5 = (ViewConfiguration.getJumpTapTimeout() >> 16) + 1105;
                                    int i719 = 19 - (SystemClock.elapsedRealtimeNanos() > r11 ? 1 : (SystemClock.elapsedRealtimeNanos() == r11 ? 0 : -1));
                                    char size5 = (char) (View.MeasureSpec.getSize(0) + 3186);
                                    byte b116 = (byte) 0;
                                    byte b117 = (byte) (b116 + 5);
                                    Object[] objArr211110 = new Object[1];
                                    r(b116, b117, (byte) (b117 - 5), objArr211110);
                                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(jumpTapTimeout5, i719, size5, -319531486, false, (String) objArr211110[0], null);
                                }
                                ((Field) objE3).set(null, objArr3);
                                Long lValueOf8 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                                objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                                if (objE4 == null) {
                                    float f11 = f2;
                                    int i7110 = 1105 - (PointF.length(f11, f11) > f11 ? 1 : (PointF.length(f11, f11) == f11 ? 0 : -1));
                                    int pressedStateDuration6 = (ViewConfiguration.getPressedStateDuration() >> 16) + 18;
                                    char scrollDefaultDelay5 = (char) (3186 - (ViewConfiguration.getScrollDefaultDelay() >> 16));
                                    byte b118 = (byte) 0;
                                    Object[] objArr312 = new Object[1];
                                    r(b118, (byte) (b118 | 8), b118, objArr312);
                                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(i7110, pressedStateDuration6, scrollDefaultDelay5, -335408735, false, (String) objArr312[0], null);
                                }
                                ((Field) objE4).set(null, lValueOf8);
                            } else {
                                c3 = 190;
                            }
                        }
                        i12 = ((int[]) objArr3[1])[0];
                        i13 = ((int[]) objArr3[0])[0];
                        if (i13 == i12) {
                            Object[] objArr313 = {new int[]{i83}, new int[]{i84}, str30, new int[1]};
                            int i810 = ((int[]) objArr3[3])[0];
                            int i811 = ((int[]) objArr3[0])[0];
                            int i812 = ((int[]) objArr3[1])[0];
                            String str37 = (String) objArr3[2];
                            int iMaxMemory2 = (int) Runtime.getRuntime().maxMemory();
                            int i813 = ~iMaxMemory2;
                            int i814 = i810 + 295076880 + (((~((-896279767) | i813)) | (~(168566321 | i813))) * (-867)) + (((~((-896279767) | iMaxMemory2)) | 895492294 | (~(168566321 | iMaxMemory2))) * (-1734)) + (((~(iMaxMemory2 | 1064058615)) | (~(i813 | (-895492295))) | (~((-787473) | iMaxMemory2))) * 867);
                            int i815 = (i814 << 13) ^ i814;
                            int i816 = i815 ^ (i815 >>> 17);
                            i14 = 0;
                            ((int[]) objArr313[3])[0] = i816 ^ (i816 << 5);
                        } else {
                            Toast.makeText((Context) null, i13 / (((i13 - 1) * i13) % 2), 0).show();
                            Object[] objArr314 = {new int[]{i90}, new int[]{i91}, str31, new int[1]};
                            int i817 = ((int[]) objArr3[3])[0];
                            int i910 = ((int[]) objArr3[0])[0];
                            int i911 = ((int[]) objArr3[1])[0];
                            String str38 = (String) objArr3[2];
                            int iIdentityHashCode5 = System.identityHashCode(this);
                            int i912 = i817 + 137562880 + (((~((-668742807) | iIdentityHashCode5)) | (-58970639)) * (-964)) + (((~((~iIdentityHashCode5) | (-668742807))) | 610018448) * (-964));
                            int i913 = (i912 << 13) ^ i912;
                            int i914 = i913 ^ (i913 >>> 17);
                            i14 = 0;
                            ((int[]) objArr314[3])[0] = i914 ^ (i914 << 5);
                        }
                        objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                        if (objE5 == null) {
                            int capsMode2 = TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, i14, i14) + 1105;
                            int iIndexOf5 = 18 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i14);
                            char cIndexOf2 = (char) (3185 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i14));
                            byte b119 = (byte) i14;
                            Object[] objArr315 = new Object[1];
                            r(b119, (byte) (b119 | 6), b119, objArr315);
                            objE5 = com.assaabloy.mobilekeys.api.internal.e.a(capsMode2, iIndexOf5, cIndexOf2, -320442717, false, (String) objArr315[i14], null);
                        }
                        j4 = ((Field) objE5).getLong(null);
                        if (j4 != -1) {
                            Object[] objArr316 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), -695876247};
                            int i915 = $$e;
                            byte[] bArr9 = $$d;
                            Object[] objArr317 = new Object[1];
                            s((byte) (i915 & 120), (byte) (-bArr9[22]), (short) (i915 & 120), objArr317);
                            Class<?> cls15 = Class.forName((String) objArr317[0]);
                            Object[] objArr318 = new Object[1];
                            s(bArr9[c3], bArr9[5], (short) 226, objArr318);
                            objArr4 = (Object[]) cls15.getMethod((String) objArr318[0], cls, cls).invoke(null, objArr316);
                            objE6 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                            if (objE6 == null) {
                                int i916 = (SystemClock.elapsedRealtime() > r11 ? 1 : (SystemClock.elapsedRealtime() == r11 ? 0 : -1)) + 1104;
                                int iIndexOf6 = 17 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0');
                                char c13 = (char) (3187 - (ViewConfiguration.getGlobalActionKeyTimeout() > r11 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r11 ? 0 : -1)));
                                byte b120 = (byte) 0;
                                byte b121 = b120;
                                Object[] objArr410 = new Object[1];
                                r(b120, b121, b121, objArr410);
                                objE6 = com.assaabloy.mobilekeys.api.internal.e.a(i916, iIndexOf6, c13, -323822119, false, (String) objArr410[0], null);
                            }
                            ((Field) objE6).set(null, objArr4);
                            Long lValueOf9 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                            objE7 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                            if (objE7 == null) {
                                int i917 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 1105;
                                int offsetBefore3 = 18 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
                                char cCombineMeasuredStates2 = (char) (3186 - View.combineMeasuredStates(0, 0));
                                byte b29 = (byte) 0;
                                Object[] objArr411 = new Object[1];
                                r(b29, (byte) (b29 | 6), b29, objArr411);
                                objE7 = com.assaabloy.mobilekeys.api.internal.e.a(i917, offsetBefore3, cCombineMeasuredStates2, -320442717, false, (String) objArr411[0], null);
                            }
                            ((Field) objE7).set(null, lValueOf9);
                        } else {
                            Object[] objArr319 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), -695876247};
                            int i918 = $$e;
                            byte[] bArr10 = $$d;
                            Object[] objArr3110 = new Object[1];
                            s((byte) (i918 & 120), (byte) (-bArr10[22]), (short) (i918 & 120), objArr3110);
                            Class<?> cls16 = Class.forName((String) objArr3110[0]);
                            Object[] objArr3111 = new Object[1];
                            s(bArr10[c3], bArr10[5], (short) 226, objArr3111);
                            objArr4 = (Object[]) cls16.getMethod((String) objArr3111[0], cls, cls).invoke(null, objArr319);
                            objE6 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                            if (objE6 == null) {
                                int i919 = (SystemClock.elapsedRealtime() > r11 ? 1 : (SystemClock.elapsedRealtime() == r11 ? 0 : -1)) + 1104;
                                int iIndexOf7 = 17 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0');
                                char c14 = (char) (3187 - (ViewConfiguration.getGlobalActionKeyTimeout() > r11 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r11 ? 0 : -1)));
                                byte b122 = (byte) 0;
                                byte b123 = b122;
                                Object[] objArr412 = new Object[1];
                                r(b122, b123, b123, objArr412);
                                objE6 = com.assaabloy.mobilekeys.api.internal.e.a(i919, iIndexOf7, c14, -323822119, false, (String) objArr412[0], null);
                            }
                            ((Field) objE6).set(null, objArr4);
                            Long lValueOf10 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                            objE7 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                            if (objE7 == null) {
                                int i9110 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 1105;
                                int offsetBefore4 = 18 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
                                char cCombineMeasuredStates3 = (char) (3186 - View.combineMeasuredStates(0, 0));
                                byte b210 = (byte) 0;
                                Object[] objArr413 = new Object[1];
                                r(b210, (byte) (b210 | 6), b210, objArr413);
                                objE7 = com.assaabloy.mobilekeys.api.internal.e.a(i9110, offsetBefore4, cCombineMeasuredStates3, -320442717, false, (String) objArr413[0], null);
                            }
                            ((Field) objE7).set(null, lValueOf10);
                        }
                        i15 = ((int[]) objArr4[1])[0];
                        i16 = ((int[]) objArr4[0])[0];
                        if (i16 == i15) {
                            new ArrayList().add((String) objArr4[2]);
                            throw new RuntimeException(String.valueOf(i16));
                        }
                        m = (o + 47) % 128;
                        Object[] objArr414 = {new int[]{i105}, new int[]{i106}, str33, new int[1]};
                        int i1010 = ((int[]) objArr4[3])[0];
                        int i1011 = ((int[]) objArr4[0])[0];
                        int i1012 = ((int[]) objArr4[1])[0];
                        String str39 = (String) objArr4[2];
                        int iIdentityHashCode6 = System.identityHashCode(this);
                        int i1013 = i1010 + 474790404 + (((~(401064767 | iIdentityHashCode6)) | (-402637696) | (~(326648677 | iIdentityHashCode6))) * (-744)) + (((~iIdentityHashCode6) | 325075749) * 744) + ((iIdentityHashCode6 | 402637695) * 744);
                        int i1014 = (i1013 << 13) ^ i1013;
                        int i1015 = i1014 ^ (i1014 >>> 17);
                        ((int[]) objArr414[3])[0] = i1015 ^ (i1015 << 5);
                        objE8 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                        if (objE8 == null) {
                            int iIndexOf8 = 1104 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0);
                            int offsetBefore5 = 18 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
                            char c15 = (char) ((ExpandableListView.getPackedPositionForChild(0, 0) > r11 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == r11 ? 0 : -1)) + 3187);
                            byte b211 = (byte) 0;
                            Object[] objArr415 = new Object[1];
                            r(b211, (byte) (b211 | 7), b211, objArr415);
                            objE8 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf8, offsetBefore5, c15, -334464736, false, (String) objArr415[0], null);
                        }
                        j5 = ((Field) objE8).getLong(null);
                        if (j5 != -1) {
                            Object[] objArr416 = new Object[1];
                            q("楨\ued70業\uddbaꧤ\uaad1逫儬鮩嚗쥾㪋\u009eૢᡒ텄ꭃ쌬地䩧䏌\ue2b0\uf625ꔆꎞꀙ", ((Process.getThreadPriority(0) + 20) >> 6) + 26, objArr416);
                            Class<?> cls17 = Class.forName(((String) objArr416[0]).intern());
                            Object[] objArr417 = new Object[1];
                            p("戊ᮏ鄽ຢ葀㷘뭯ㄭ꺁\u2432\uddbb孑탮乿쐗綝זּ烄", KeyEvent.normalizeMetaState(0) + 31123, objArr417);
                            applicationContext2 = (Context) cls17.getMethod(((String) objArr417[0]).intern(), null).invoke(null, null);
                            if (applicationContext2 == null) {
                                obj3 = null;
                            } else {
                                if (applicationContext2 instanceof ContextWrapper) {
                                    i18 = o + 55;
                                    m = i18 % 128;
                                    if (i18 % 2 != 0) {
                                        ((ContextWrapper) applicationContext2).getBaseContext();
                                        throw null;
                                    }
                                    if (((ContextWrapper) applicationContext2).getBaseContext() == null) {
                                        o = (m + 79) % 128;
                                        applicationContext2 = null;
                                        obj3 = null;
                                    }
                                }
                                obj3 = null;
                                applicationContext2 = applicationContext2.getApplicationContext();
                            }
                            Object[] objArr418 = {applicationContext2, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(obj3, this)).intValue()), 1029043466};
                            byte[] bArr11 = $$d;
                            Object[] objArr419 = new Object[1];
                            s((byte) 51, (byte) (-bArr11[22]), (short) ($$e & 984), objArr419);
                            Class<?> cls18 = Class.forName((String) objArr419[0]);
                            Object[] objArr510 = new Object[1];
                            s(bArr11[c3], (byte) (-bArr11[22]), (short) 85, objArr510);
                            String str310 = (String) objArr510[0];
                            Object[] objArr511 = new Object[1];
                            u(new int[]{-267673131, -538330984, 239225690, -26555534, -1389135000, 1075266068, 318386255, -686992442, 1782354910, -572224026, 2059518915, 566294249}, (Process.myTid() >> 22) + 23, objArr511);
                            objArr5 = (Object[]) cls18.getMethod(str310, Class.forName((String) objArr511[0]), cls, cls).invoke(null, objArr418);
                            if (applicationContext2 != null) {
                                i17 = m + 17;
                                o = i17 % 128;
                                if (i17 % 2 == 0) {
                                    objE11 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                                    if (objE11 == null) {
                                        int i1110 = (SystemClock.elapsedRealtimeNanos() > r11 ? 1 : (SystemClock.elapsedRealtimeNanos() == r11 ? 0 : -1)) + 1104;
                                        int iResolveOpacity2 = 18 - Drawable.resolveOpacity(0, 0);
                                        char maximumFlingVelocity5 = (char) (3186 - (ViewConfiguration.getMaximumFlingVelocity() >> 16));
                                        byte length8 = (byte) $$a.length;
                                        Object[] objArr512 = new Object[1];
                                        r((byte) 0, length8, (byte) (length8 - 4), objArr512);
                                        objE11 = com.assaabloy.mobilekeys.api.internal.e.a(i1110, iResolveOpacity2, maximumFlingVelocity5, -319111259, false, (String) objArr512[0], null);
                                    }
                                    ((Field) objE11).set(null, objArr5);
                                    lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, new Class[1]).invoke(null, new Object[1])).longValue());
                                    objE10 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                                    if (objE10 == null) {
                                        int defaultSize3 = View.getDefaultSize(0, 0) + 1105;
                                        int trimmedLength2 = TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 18;
                                        char threadPriority2 = (char) (((Process.getThreadPriority(0) + 20) >> 6) + 3186);
                                        byte b212 = (byte) 0;
                                        Object[] objArr513 = new Object[1];
                                        r(b212, (byte) (b212 | 7), b212, objArr513);
                                        objE10 = com.assaabloy.mobilekeys.api.internal.e.a(defaultSize3, trimmedLength2, threadPriority2, -334464736, false, (String) objArr513[0], null);
                                    }
                                } else {
                                    objE9 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                                    if (objE9 == null) {
                                        int i1111 = 1106 - (ViewConfiguration.getGlobalActionKeyTimeout() > r11 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r11 ? 0 : -1));
                                        int tapTimeout2 = 18 - (ViewConfiguration.getTapTimeout() >> 16);
                                        char pressedStateDuration7 = (char) ((ViewConfiguration.getPressedStateDuration() >> 16) + 3186);
                                        byte length9 = (byte) $$a.length;
                                        Object[] objArr514 = new Object[1];
                                        r((byte) 0, length9, (byte) (length9 - 4), objArr514);
                                        objE9 = com.assaabloy.mobilekeys.api.internal.e.a(i1111, tapTimeout2, pressedStateDuration7, -319111259, false, (String) objArr514[0], null);
                                    }
                                    ((Field) objE9).set(null, objArr5);
                                    lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                                    objE10 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                                    if (objE10 == null) {
                                        int packedPositionType2 = ExpandableListView.getPackedPositionType(r11) + 1105;
                                        int i1112 = 18 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                                        char deadChar3 = (char) (KeyEvent.getDeadChar(0, 0) + 3186);
                                        byte b213 = (byte) 0;
                                        Object[] objArr515 = new Object[1];
                                        r(b213, (byte) (b213 | 7), b213, objArr515);
                                        objE10 = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionType2, i1112, deadChar3, -334464736, false, (String) objArr515[0], null);
                                    }
                                }
                                ((Field) objE10).set(null, lValueOf);
                            }
                            objArr6 = objArr5;
                        } else {
                            Object[] objArr4110 = new Object[1];
                            q("楨\ued70業\uddbaꧤ\uaad1逫儬鮩嚗쥾㪋\u009eૢᡒ텄ꭃ쌬地䩧䏌\ue2b0\uf625ꔆꎞꀙ", ((Process.getThreadPriority(0) + 20) >> 6) + 26, objArr4110);
                            Class<?> cls19 = Class.forName(((String) objArr4110[0]).intern());
                            Object[] objArr4111 = new Object[1];
                            p("戊ᮏ鄽ຢ葀㷘뭯ㄭ꺁\u2432\uddbb孑탮乿쐗綝זּ烄", KeyEvent.normalizeMetaState(0) + 31123, objArr4111);
                            applicationContext2 = (Context) cls19.getMethod(((String) objArr4111[0]).intern(), null).invoke(null, null);
                            if (applicationContext2 == null) {
                                obj3 = null;
                            } else {
                                if (applicationContext2 instanceof ContextWrapper) {
                                    i18 = o + 55;
                                    m = i18 % 128;
                                    if (i18 % 2 != 0) {
                                        ((ContextWrapper) applicationContext2).getBaseContext();
                                        throw null;
                                    }
                                    if (((ContextWrapper) applicationContext2).getBaseContext() == null) {
                                        o = (m + 79) % 128;
                                        applicationContext2 = null;
                                        obj3 = null;
                                    }
                                }
                                obj3 = null;
                                applicationContext2 = applicationContext2.getApplicationContext();
                            }
                            Object[] objArr4112 = {applicationContext2, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(obj3, this)).intValue()), 1029043466};
                            byte[] bArr12 = $$d;
                            Object[] objArr4113 = new Object[1];
                            s((byte) 51, (byte) (-bArr12[22]), (short) ($$e & 984), objArr4113);
                            Class<?> cls110 = Class.forName((String) objArr4113[0]);
                            Object[] objArr516 = new Object[1];
                            s(bArr12[c3], (byte) (-bArr12[22]), (short) 85, objArr516);
                            String str311 = (String) objArr516[0];
                            Object[] objArr517 = new Object[1];
                            u(new int[]{-267673131, -538330984, 239225690, -26555534, -1389135000, 1075266068, 318386255, -686992442, 1782354910, -572224026, 2059518915, 566294249}, (Process.myTid() >> 22) + 23, objArr517);
                            objArr5 = (Object[]) cls110.getMethod(str311, Class.forName((String) objArr517[0]), cls, cls).invoke(null, objArr4112);
                            if (applicationContext2 != null) {
                                i17 = m + 17;
                                o = i17 % 128;
                                if (i17 % 2 == 0) {
                                    objE11 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                                    if (objE11 == null) {
                                        int i1113 = (SystemClock.elapsedRealtimeNanos() > r11 ? 1 : (SystemClock.elapsedRealtimeNanos() == r11 ? 0 : -1)) + 1104;
                                        int iResolveOpacity3 = 18 - Drawable.resolveOpacity(0, 0);
                                        char maximumFlingVelocity6 = (char) (3186 - (ViewConfiguration.getMaximumFlingVelocity() >> 16));
                                        byte length10 = (byte) $$a.length;
                                        Object[] objArr518 = new Object[1];
                                        r((byte) 0, length10, (byte) (length10 - 4), objArr518);
                                        objE11 = com.assaabloy.mobilekeys.api.internal.e.a(i1113, iResolveOpacity3, maximumFlingVelocity6, -319111259, false, (String) objArr518[0], null);
                                    }
                                    ((Field) objE11).set(null, objArr5);
                                    lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, new Class[1]).invoke(null, new Object[1])).longValue());
                                    objE10 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                                    if (objE10 == null) {
                                        int defaultSize4 = View.getDefaultSize(0, 0) + 1105;
                                        int trimmedLength3 = TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 18;
                                        char threadPriority3 = (char) (((Process.getThreadPriority(0) + 20) >> 6) + 3186);
                                        byte b214 = (byte) 0;
                                        Object[] objArr519 = new Object[1];
                                        r(b214, (byte) (b214 | 7), b214, objArr519);
                                        objE10 = com.assaabloy.mobilekeys.api.internal.e.a(defaultSize4, trimmedLength3, threadPriority3, -334464736, false, (String) objArr519[0], null);
                                    }
                                } else {
                                    objE9 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                                    if (objE9 == null) {
                                        int i1114 = 1106 - (ViewConfiguration.getGlobalActionKeyTimeout() > r11 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r11 ? 0 : -1));
                                        int tapTimeout3 = 18 - (ViewConfiguration.getTapTimeout() >> 16);
                                        char pressedStateDuration8 = (char) ((ViewConfiguration.getPressedStateDuration() >> 16) + 3186);
                                        byte length11 = (byte) $$a.length;
                                        Object[] objArr5110 = new Object[1];
                                        r((byte) 0, length11, (byte) (length11 - 4), objArr5110);
                                        objE9 = com.assaabloy.mobilekeys.api.internal.e.a(i1114, tapTimeout3, pressedStateDuration8, -319111259, false, (String) objArr5110[0], null);
                                    }
                                    ((Field) objE9).set(null, objArr5);
                                    lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                                    objE10 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                                    if (objE10 == null) {
                                        int packedPositionType3 = ExpandableListView.getPackedPositionType(r11) + 1105;
                                        int i1115 = 18 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                                        char deadChar4 = (char) (KeyEvent.getDeadChar(0, 0) + 3186);
                                        byte b215 = (byte) 0;
                                        Object[] objArr5111 = new Object[1];
                                        r(b215, (byte) (b215 | 7), b215, objArr5111);
                                        objE10 = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionType3, i1115, deadChar4, -334464736, false, (String) objArr5111[0], null);
                                    }
                                }
                                ((Field) objE10).set(null, lValueOf);
                            }
                            objArr6 = objArr5;
                        }
                        i19 = ((int[]) objArr6[1])[0];
                        i20 = ((int[]) objArr6[0])[0];
                        if (i20 == i19) {
                            throw new RuntimeException(String.valueOf(i20));
                        }
                        Object[] objArr520 = {new int[]{i120}, new int[]{i121}, str36, new int[1]};
                        int i1116 = ((int[]) objArr6[3])[0];
                        int i125 = ((int[]) objArr6[0])[0];
                        int i126 = ((int[]) objArr6[1])[0];
                        String str312 = (String) objArr6[2];
                        int iElapsedRealtime2 = (int) SystemClock.elapsedRealtime();
                        int i127 = i1116 + 1156881284 + (((~((-67112970) | (~iElapsedRealtime2))) | (~(660600475 | iElapsedRealtime2))) * (-272)) + (((~((-625185930) | iElapsedRealtime2)) | 558072960) * (-272)) + (((~(iElapsedRealtime2 | 625185929)) | 102527515) * 272);
                        int i128 = (i127 << 13) ^ i127;
                        int i129 = i128 ^ (i128 >>> 17);
                        ((int[]) objArr520[3])[0] = i129 ^ (i129 << 5);
                        ECDomainParameters eCDomainParameters2 = c;
                        ECPublicKeyParameters eCPublicKeyParameters2 = new ECPublicKeyParameters(eCDomainParameters2.getCurve().decodePoint(bArr), eCDomainParameters2);
                        ECDHBasicAgreement eCDHBasicAgreement2 = new ECDHBasicAgreement();
                        eCDHBasicAgreement2.init(this.i);
                        return BigIntegers.asUnsignedByteArray(32, eCDHBasicAgreement2.calculateAgreement(eCPublicKeyParameters2));
                    }
                    i = 2;
                    if (j2 != -1) {
                        i22 = o + 31;
                        c2 = '\t';
                        m = i22 % 128;
                        if (i22 % 2 != 0) {
                            f2 = 0.0f;
                            if (j2 - 1903 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, new Class[1]).invoke(null, new Object[1])).longValue()) {
                                objE15 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
                                if (objE15 == null) {
                                    int touchSlop3 = (ViewConfiguration.getTouchSlop() >> 8) + 1217;
                                    int modifierMetaStateMask3 = ((byte) KeyEvent.getModifierMetaStateMask()) + 20;
                                    char cMyTid3 = (char) (Process.myTid() >> 22);
                                    byte length12 = (byte) $$a.length;
                                    i5 = 4;
                                    Object[] objArr112 = new Object[1];
                                    r((byte) 0, length12, (byte) (length12 - 4), objArr112);
                                    objE15 = com.assaabloy.mobilekeys.api.internal.e.a(touchSlop3, modifierMetaStateMask3, cMyTid3, 1662870441, false, (String) objArr112[0], null);
                                } else {
                                    i5 = 4;
                                }
                                Object[] objArr113 = (Object[]) ((Field) objE15).get(null);
                                objArr2 = new Object[10];
                                objArr2[i5] = new int[]{i410};
                                objArr2[8] = new int[]{i411};
                                objArr2[9] = new int[1];
                                int i412 = ((int[]) objArr113[i5])[0];
                                int i413 = ((int[]) objArr113[8])[0];
                                String str40 = (String) objArr113[5];
                                String str41 = (String) objArr113[i24];
                                String str115 = (String) objArr113[7];
                                String str116 = (String) objArr113[1];
                                String str117 = (String) objArr113[0];
                                String str118 = (String) objArr113[6];
                                String str119 = (String) objArr113[2];
                                objArr2[5] = str40;
                                objArr2[i24] = str41;
                                objArr2[7] = str115;
                                objArr2[1] = str116;
                                objArr2[0] = str117;
                                objArr2[6] = str118;
                                objArr2[2] = str119;
                                int i512 = ~(((int) Process.getElapsedCpuTime()) | 685634095);
                                int i513 = ((987147388 | i512) * (-658)) + 762118554 + ((i512 | 302124112) * 658) + 1514732980;
                                int i514 = (i513 << 13) ^ i513;
                                int i515 = i514 ^ (i514 >>> 17);
                                ((int[]) objArr2[9])[0] = i515 ^ (i515 << 5);
                            }
                        } else {
                            f2 = 0.0f;
                            if (j2 + 1903 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                                objE15 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
                                if (objE15 == null) {
                                    int touchSlop4 = (ViewConfiguration.getTouchSlop() >> 8) + 1217;
                                    int modifierMetaStateMask4 = ((byte) KeyEvent.getModifierMetaStateMask()) + 20;
                                    char cMyTid4 = (char) (Process.myTid() >> 22);
                                    byte length13 = (byte) $$a.length;
                                    i5 = 4;
                                    Object[] objArr114 = new Object[1];
                                    r((byte) 0, length13, (byte) (length13 - 4), objArr114);
                                    objE15 = com.assaabloy.mobilekeys.api.internal.e.a(touchSlop4, modifierMetaStateMask4, cMyTid4, 1662870441, false, (String) objArr114[0], null);
                                } else {
                                    i5 = 4;
                                }
                                Object[] objArr115 = (Object[]) ((Field) objE15).get(null);
                                objArr2 = new Object[10];
                                objArr2[i5] = new int[]{i412};
                                objArr2[8] = new int[]{i413};
                                objArr2[9] = new int[1];
                                int i414 = ((int[]) objArr115[i5])[0];
                                int i415 = ((int[]) objArr115[8])[0];
                                String str42 = (String) objArr115[5];
                                String str43 = (String) objArr115[i24];
                                String str1110 = (String) objArr115[7];
                                String str1111 = (String) objArr115[1];
                                String str1112 = (String) objArr115[0];
                                String str1113 = (String) objArr115[6];
                                String str1114 = (String) objArr115[2];
                                objArr2[5] = str42;
                                objArr2[i24] = str43;
                                objArr2[7] = str1110;
                                objArr2[1] = str1111;
                                objArr2[0] = str1112;
                                objArr2[6] = str1113;
                                objArr2[2] = str1114;
                                int i516 = ~(((int) Process.getElapsedCpuTime()) | 685634095);
                                int i517 = ((987147388 | i516) * (-658)) + 762118554 + ((i516 | 302124112) * 658) + 1514732980;
                                int i518 = (i517 << 13) ^ i517;
                                int i519 = i518 ^ (i518 >>> 17);
                                ((int[]) objArr2[9])[0] = i519 ^ (i519 << 5);
                            }
                        }
                        i10 = ((int[]) objArr2[8])[0];
                        i11 = ((int[]) objArr2[i5])[0];
                        if (i11 == i10) {
                            Object[] objArr2120 = new Object[10];
                            objArr2120[i5] = new int[]{i511};
                            objArr2120[8] = new int[]{i610};
                            objArr2120[c2] = new int[1];
                            int i5110 = ((int[]) objArr2[c2])[0];
                            int i5111 = ((int[]) objArr2[i5])[0];
                            int i6110 = ((int[]) objArr2[8])[0];
                            String str1115 = (String) objArr2[5];
                            String str1116 = (String) objArr2[3];
                            String str1117 = (String) objArr2[7];
                            String str1118 = (String) objArr2[1];
                            String str1119 = (String) objArr2[0];
                            String str2113 = (String) objArr2[6];
                            String str2114 = (String) objArr2[2];
                            objArr2120[5] = str1115;
                            objArr2120[3] = str1116;
                            objArr2120[7] = str1117;
                            objArr2120[1] = str1118;
                            objArr2120[0] = str1119;
                            objArr2120[6] = str2113;
                            objArr2120[2] = str2114;
                            int priority3 = Thread.currentThread().getPriority();
                            int i6111 = i5110 + ((((~((-120929535) | priority3)) | 880881530) * 398) - 28834830) + (((~((~priority3) | (-120929535))) | 880881530) * 398);
                            int i6112 = (i6111 << 13) ^ i6111;
                            int i6113 = i6112 ^ (i6112 >>> 17);
                            ((int[]) objArr2120[c2])[0] = i6113 ^ (i6113 << 5);
                        } else {
                            ArrayList arrayList3 = new ArrayList();
                            arrayList3.add((String) objArr2[5]);
                            arrayList3.add((String) objArr2[3]);
                            arrayList3.add((String) objArr2[7]);
                            arrayList3.add((String) objArr2[1]);
                            arrayList3.add((String) objArr2[0]);
                            arrayList3.add((String) objArr2[6]);
                            arrayList3.add((String) objArr2[2]);
                            int[] iArr5 = new int[i11];
                            int i6114 = i11 - 1;
                            iArr5[i6114] = 1;
                            Toast.makeText((Context) null, iArr5[((i11 * i6114) % 2) - 1], 1).show();
                            Object[] objArr2121 = new Object[10];
                            objArr2121[i5] = new int[]{i616};
                            objArr2121[8] = new int[]{i617};
                            objArr2121[c2] = new int[1];
                            int i6115 = ((int[]) objArr2[c2])[0];
                            int i6116 = ((int[]) objArr2[i5])[0];
                            int i6117 = ((int[]) objArr2[8])[0];
                            String str2115 = (String) objArr2[5];
                            String str2116 = (String) objArr2[3];
                            String str2117 = (String) objArr2[7];
                            String str2118 = (String) objArr2[1];
                            String str2119 = (String) objArr2[0];
                            String str2120 = (String) objArr2[6];
                            String str2121 = (String) objArr2[2];
                            objArr2121[5] = str2115;
                            objArr2121[3] = str2116;
                            objArr2121[7] = str2117;
                            objArr2121[1] = str2118;
                            objArr2121[0] = str2119;
                            objArr2121[6] = str2120;
                            objArr2121[2] = str2121;
                            int i6118 = ~(System.identityHashCode(this) | 126107365);
                            int i6119 = i6115 + (((887172984 | i6118) * (-658)) - 866090174) + ((i6118 | 811663640) * 658);
                            int i7111 = (i6119 << 13) ^ i6119;
                            int i7112 = i7111 ^ (i7111 >>> 17);
                            ((int[]) objArr2121[c2])[0] = i7112 ^ (i7112 << 5);
                        }
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                        if (objE2 == null) {
                            int i7113 = (SystemClock.elapsedRealtime() > r11 ? 1 : (SystemClock.elapsedRealtime() == r11 ? 0 : -1)) + 1104;
                            int maximumFlingVelocity7 = (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 18;
                            char cResolveSize3 = (char) (3186 - View.resolveSize(0, 0));
                            byte b216 = (byte) 0;
                            Object[] objArr2122 = new Object[1];
                            r(b216, (byte) (b216 | 8), b216, objArr2122);
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(i7113, maximumFlingVelocity7, cResolveSize3, -335408735, false, (String) objArr2122[0], null);
                        }
                        j3 = ((Field) objE2).getLong(null);
                        c3 = 190;
                        if (j3 != -1) {
                            i21 = m + 63;
                            o = i21 % 128;
                            if (i21 % 2 == 0) {
                                Object[] objArr211111 = new Object[1];
                                q("楨\ued70業\uddbaꧤ\uaad1逫儬鮩嚗쥾㪋\u009eૢᡒ텄ꭃ쌬地䩧䏌\ue2b0\uf625ꔆꎞꀙ", (ViewConfiguration.getTapTimeout() >> 16) + 26, objArr211111);
                                Class<?> cls111 = Class.forName(((String) objArr211111[0]).intern());
                                Object[] objArr211112 = new Object[1];
                                p("戊ᮏ鄽ຢ葀㷘뭯ㄭ꺁\u2432\uddbb孑탮乿쐗綝זּ烄", Color.argb(0, 0, 0, 0) + 31123, objArr211112);
                                applicationContext = (Context) cls111.getMethod(((String) objArr211112[0]).intern(), null).invoke(null, null);
                                if (applicationContext != null) {
                                    if (applicationContext instanceof ContextWrapper) {
                                        applicationContext = applicationContext.getApplicationContext();
                                    } else {
                                        applicationContext = applicationContext.getApplicationContext();
                                    }
                                }
                                Object[] objArr211113 = {applicationContext, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 0, -963968724};
                                byte[] bArr13 = $$d;
                                short s11 = (short) 85;
                                Object[] objArr211114 = new Object[1];
                                s((byte) 45, (byte) (-bArr13[22]), s11, objArr211114);
                                Class<?> cls112 = Class.forName((String) objArr211114[0]);
                                Object[] objArr211115 = new Object[1];
                                s(bArr13[190], (byte) (-bArr13[22]), s11, objArr211115);
                                String str21110 = (String) objArr211115[0];
                                Object[] objArr211116 = new Object[1];
                                u(new int[]{-267673131, -538330984, 239225690, -26555534, -1389135000, 1075266068, 318386255, -686992442, 1782354910, -572224026, 2059518915, 566294249}, 23 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), objArr211116);
                                objArr3 = (Object[]) cls112.getMethod(str21110, Class.forName((String) objArr211116[0]), cls, cls, cls).invoke(null, objArr211113);
                                if (applicationContext != null) {
                                    objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                                    if (objE3 == null) {
                                        int jumpTapTimeout6 = (ViewConfiguration.getJumpTapTimeout() >> 16) + 1105;
                                        int i7114 = 19 - (SystemClock.elapsedRealtimeNanos() > r11 ? 1 : (SystemClock.elapsedRealtimeNanos() == r11 ? 0 : -1));
                                        char size6 = (char) (View.MeasureSpec.getSize(0) + 3186);
                                        byte b1110 = (byte) 0;
                                        byte b1111 = (byte) (b1110 + 5);
                                        Object[] objArr211117 = new Object[1];
                                        r(b1110, b1111, (byte) (b1111 - 5), objArr211117);
                                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(jumpTapTimeout6, i7114, size6, -319531486, false, (String) objArr211117[0], null);
                                    }
                                    ((Field) objE3).set(null, objArr3);
                                    Long lValueOf11 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                                    objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                                    if (objE4 == null) {
                                        float f12 = f2;
                                        int i7115 = 1105 - (PointF.length(f12, f12) > f12 ? 1 : (PointF.length(f12, f12) == f12 ? 0 : -1));
                                        int pressedStateDuration9 = (ViewConfiguration.getPressedStateDuration() >> 16) + 18;
                                        char scrollDefaultDelay6 = (char) (3186 - (ViewConfiguration.getScrollDefaultDelay() >> 16));
                                        byte b1112 = (byte) 0;
                                        Object[] objArr3112 = new Object[1];
                                        r(b1112, (byte) (b1112 | 8), b1112, objArr3112);
                                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(i7115, pressedStateDuration9, scrollDefaultDelay6, -335408735, false, (String) objArr3112[0], null);
                                    }
                                    ((Field) objE4).set(null, lValueOf11);
                                } else {
                                    c3 = 190;
                                }
                            } else {
                                Object[] objArr211118 = new Object[1];
                                q("楨\ued70業\uddbaꧤ\uaad1逫儬鮩嚗쥾㪋\u009eૢᡒ텄ꭃ쌬地䩧䏌\ue2b0\uf625ꔆꎞꀙ", (ViewConfiguration.getTapTimeout() >> 16) + 26, objArr211118);
                                Class<?> cls113 = Class.forName(((String) objArr211118[0]).intern());
                                Object[] objArr211119 = new Object[1];
                                p("戊ᮏ鄽ຢ葀㷘뭯ㄭ꺁\u2432\uddbb孑탮乿쐗綝זּ烄", Color.argb(0, 0, 0, 0) + 31123, objArr211119);
                                applicationContext = (Context) cls113.getMethod(((String) objArr211119[0]).intern(), null).invoke(null, null);
                                if (applicationContext != null) {
                                    if (applicationContext instanceof ContextWrapper) {
                                        applicationContext = applicationContext.getApplicationContext();
                                    } else {
                                        applicationContext = applicationContext.getApplicationContext();
                                    }
                                }
                                Object[] objArr2111110 = {applicationContext, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 0, -963968724};
                                byte[] bArr14 = $$d;
                                short s12 = (short) 85;
                                Object[] objArr2111111 = new Object[1];
                                s((byte) 45, (byte) (-bArr14[22]), s12, objArr2111111);
                                Class<?> cls114 = Class.forName((String) objArr2111111[0]);
                                Object[] objArr2111112 = new Object[1];
                                s(bArr14[190], (byte) (-bArr14[22]), s12, objArr2111112);
                                String str21111 = (String) objArr2111112[0];
                                Object[] objArr2111113 = new Object[1];
                                u(new int[]{-267673131, -538330984, 239225690, -26555534, -1389135000, 1075266068, 318386255, -686992442, 1782354910, -572224026, 2059518915, 566294249}, 23 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), objArr2111113);
                                objArr3 = (Object[]) cls114.getMethod(str21111, Class.forName((String) objArr2111113[0]), cls, cls, cls).invoke(null, objArr2111110);
                                if (applicationContext != null) {
                                    objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                                    if (objE3 == null) {
                                        int jumpTapTimeout7 = (ViewConfiguration.getJumpTapTimeout() >> 16) + 1105;
                                        int i7116 = 19 - (SystemClock.elapsedRealtimeNanos() > r11 ? 1 : (SystemClock.elapsedRealtimeNanos() == r11 ? 0 : -1));
                                        char size7 = (char) (View.MeasureSpec.getSize(0) + 3186);
                                        byte b1113 = (byte) 0;
                                        byte b1114 = (byte) (b1113 + 5);
                                        Object[] objArr2111114 = new Object[1];
                                        r(b1113, b1114, (byte) (b1114 - 5), objArr2111114);
                                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(jumpTapTimeout7, i7116, size7, -319531486, false, (String) objArr2111114[0], null);
                                    }
                                    ((Field) objE3).set(null, objArr3);
                                    Long lValueOf12 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                                    objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                                    if (objE4 == null) {
                                        float f13 = f2;
                                        int i7117 = 1105 - (PointF.length(f13, f13) > f13 ? 1 : (PointF.length(f13, f13) == f13 ? 0 : -1));
                                        int pressedStateDuration10 = (ViewConfiguration.getPressedStateDuration() >> 16) + 18;
                                        char scrollDefaultDelay7 = (char) (3186 - (ViewConfiguration.getScrollDefaultDelay() >> 16));
                                        byte b1115 = (byte) 0;
                                        Object[] objArr3113 = new Object[1];
                                        r(b1115, (byte) (b1115 | 8), b1115, objArr3113);
                                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(i7117, pressedStateDuration10, scrollDefaultDelay7, -335408735, false, (String) objArr3113[0], null);
                                    }
                                    ((Field) objE4).set(null, lValueOf12);
                                } else {
                                    c3 = 190;
                                }
                            }
                        } else {
                            Object[] objArr2111115 = new Object[1];
                            q("楨\ued70業\uddbaꧤ\uaad1逫儬鮩嚗쥾㪋\u009eૢᡒ텄ꭃ쌬地䩧䏌\ue2b0\uf625ꔆꎞꀙ", (ViewConfiguration.getTapTimeout() >> 16) + 26, objArr2111115);
                            Class<?> cls115 = Class.forName(((String) objArr2111115[0]).intern());
                            Object[] objArr2111116 = new Object[1];
                            p("戊ᮏ鄽ຢ葀㷘뭯ㄭ꺁\u2432\uddbb孑탮乿쐗綝זּ烄", Color.argb(0, 0, 0, 0) + 31123, objArr2111116);
                            applicationContext = (Context) cls115.getMethod(((String) objArr2111116[0]).intern(), null).invoke(null, null);
                            if (applicationContext != null) {
                                if (applicationContext instanceof ContextWrapper) {
                                    applicationContext = applicationContext.getApplicationContext();
                                } else {
                                    applicationContext = applicationContext.getApplicationContext();
                                }
                            }
                            Object[] objArr2111117 = {applicationContext, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 0, -963968724};
                            byte[] bArr15 = $$d;
                            short s13 = (short) 85;
                            Object[] objArr2111118 = new Object[1];
                            s((byte) 45, (byte) (-bArr15[22]), s13, objArr2111118);
                            Class<?> cls116 = Class.forName((String) objArr2111118[0]);
                            Object[] objArr2111119 = new Object[1];
                            s(bArr15[190], (byte) (-bArr15[22]), s13, objArr2111119);
                            String str21112 = (String) objArr2111119[0];
                            Object[] objArr21111110 = new Object[1];
                            u(new int[]{-267673131, -538330984, 239225690, -26555534, -1389135000, 1075266068, 318386255, -686992442, 1782354910, -572224026, 2059518915, 566294249}, 23 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), objArr21111110);
                            objArr3 = (Object[]) cls116.getMethod(str21112, Class.forName((String) objArr21111110[0]), cls, cls, cls).invoke(null, objArr2111117);
                            if (applicationContext != null) {
                                objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                                if (objE3 == null) {
                                    int jumpTapTimeout8 = (ViewConfiguration.getJumpTapTimeout() >> 16) + 1105;
                                    int i7118 = 19 - (SystemClock.elapsedRealtimeNanos() > r11 ? 1 : (SystemClock.elapsedRealtimeNanos() == r11 ? 0 : -1));
                                    char size8 = (char) (View.MeasureSpec.getSize(0) + 3186);
                                    byte b1116 = (byte) 0;
                                    byte b1117 = (byte) (b1116 + 5);
                                    Object[] objArr21111111 = new Object[1];
                                    r(b1116, b1117, (byte) (b1117 - 5), objArr21111111);
                                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(jumpTapTimeout8, i7118, size8, -319531486, false, (String) objArr21111111[0], null);
                                }
                                ((Field) objE3).set(null, objArr3);
                                Long lValueOf13 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                                objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                                if (objE4 == null) {
                                    float f14 = f2;
                                    int i7119 = 1105 - (PointF.length(f14, f14) > f14 ? 1 : (PointF.length(f14, f14) == f14 ? 0 : -1));
                                    int pressedStateDuration11 = (ViewConfiguration.getPressedStateDuration() >> 16) + 18;
                                    char scrollDefaultDelay8 = (char) (3186 - (ViewConfiguration.getScrollDefaultDelay() >> 16));
                                    byte b1118 = (byte) 0;
                                    Object[] objArr3114 = new Object[1];
                                    r(b1118, (byte) (b1118 | 8), b1118, objArr3114);
                                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(i7119, pressedStateDuration11, scrollDefaultDelay8, -335408735, false, (String) objArr3114[0], null);
                                }
                                ((Field) objE4).set(null, lValueOf13);
                            } else {
                                c3 = 190;
                            }
                        }
                        i12 = ((int[]) objArr3[1])[0];
                        i13 = ((int[]) objArr3[0])[0];
                        if (i13 == i12) {
                            Object[] objArr3115 = {new int[]{i811}, new int[]{i812}, str37, new int[1]};
                            int i818 = ((int[]) objArr3[3])[0];
                            int i819 = ((int[]) objArr3[0])[0];
                            int i8110 = ((int[]) objArr3[1])[0];
                            String str313 = (String) objArr3[2];
                            int iMaxMemory3 = (int) Runtime.getRuntime().maxMemory();
                            int i8111 = ~iMaxMemory3;
                            int i8112 = i818 + 295076880 + (((~((-896279767) | i8111)) | (~(168566321 | i8111))) * (-867)) + (((~((-896279767) | iMaxMemory3)) | 895492294 | (~(168566321 | iMaxMemory3))) * (-1734)) + (((~(iMaxMemory3 | 1064058615)) | (~(i8111 | (-895492295))) | (~((-787473) | iMaxMemory3))) * 867);
                            int i8113 = (i8112 << 13) ^ i8112;
                            int i8114 = i8113 ^ (i8113 >>> 17);
                            i14 = 0;
                            ((int[]) objArr3115[3])[0] = i8114 ^ (i8114 << 5);
                        } else {
                            Toast.makeText((Context) null, i13 / (((i13 - 1) * i13) % 2), 0).show();
                            Object[] objArr3116 = {new int[]{i910}, new int[]{i911}, str38, new int[1]};
                            int i8115 = ((int[]) objArr3[3])[0];
                            int i9111 = ((int[]) objArr3[0])[0];
                            int i9112 = ((int[]) objArr3[1])[0];
                            String str314 = (String) objArr3[2];
                            int iIdentityHashCode7 = System.identityHashCode(this);
                            int i9113 = i8115 + 137562880 + (((~((-668742807) | iIdentityHashCode7)) | (-58970639)) * (-964)) + (((~((~iIdentityHashCode7) | (-668742807))) | 610018448) * (-964));
                            int i9114 = (i9113 << 13) ^ i9113;
                            int i9115 = i9114 ^ (i9114 >>> 17);
                            i14 = 0;
                            ((int[]) objArr3116[3])[0] = i9115 ^ (i9115 << 5);
                        }
                        objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                        if (objE5 == null) {
                            int capsMode3 = TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, i14, i14) + 1105;
                            int iIndexOf9 = 18 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i14);
                            char cIndexOf3 = (char) (3185 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i14));
                            byte b1119 = (byte) i14;
                            Object[] objArr3117 = new Object[1];
                            r(b1119, (byte) (b1119 | 6), b1119, objArr3117);
                            objE5 = com.assaabloy.mobilekeys.api.internal.e.a(capsMode3, iIndexOf9, cIndexOf3, -320442717, false, (String) objArr3117[i14], null);
                        }
                        j4 = ((Field) objE5).getLong(null);
                        if (j4 != -1) {
                            Object[] objArr3118 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), -695876247};
                            int i9116 = $$e;
                            byte[] bArr16 = $$d;
                            Object[] objArr3119 = new Object[1];
                            s((byte) (i9116 & 120), (byte) (-bArr16[22]), (short) (i9116 & 120), objArr3119);
                            Class<?> cls117 = Class.forName((String) objArr3119[0]);
                            Object[] objArr31110 = new Object[1];
                            s(bArr16[c3], bArr16[5], (short) 226, objArr31110);
                            objArr4 = (Object[]) cls117.getMethod((String) objArr31110[0], cls, cls).invoke(null, objArr3118);
                            objE6 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                            if (objE6 == null) {
                                int i9117 = (SystemClock.elapsedRealtime() > r11 ? 1 : (SystemClock.elapsedRealtime() == r11 ? 0 : -1)) + 1104;
                                int iIndexOf10 = 17 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0');
                                char c16 = (char) (3187 - (ViewConfiguration.getGlobalActionKeyTimeout() > r11 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r11 ? 0 : -1)));
                                byte b124 = (byte) 0;
                                byte b125 = b124;
                                Object[] objArr4114 = new Object[1];
                                r(b124, b125, b125, objArr4114);
                                objE6 = com.assaabloy.mobilekeys.api.internal.e.a(i9117, iIndexOf10, c16, -323822119, false, (String) objArr4114[0], null);
                            }
                            ((Field) objE6).set(null, objArr4);
                            Long lValueOf14 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                            objE7 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                            if (objE7 == null) {
                                int i9118 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 1105;
                                int offsetBefore6 = 18 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
                                char cCombineMeasuredStates4 = (char) (3186 - View.combineMeasuredStates(0, 0));
                                byte b217 = (byte) 0;
                                Object[] objArr4115 = new Object[1];
                                r(b217, (byte) (b217 | 6), b217, objArr4115);
                                objE7 = com.assaabloy.mobilekeys.api.internal.e.a(i9118, offsetBefore6, cCombineMeasuredStates4, -320442717, false, (String) objArr4115[0], null);
                            }
                            ((Field) objE7).set(null, lValueOf14);
                        } else {
                            Object[] objArr31111 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), -695876247};
                            int i9119 = $$e;
                            byte[] bArr17 = $$d;
                            Object[] objArr31112 = new Object[1];
                            s((byte) (i9119 & 120), (byte) (-bArr17[22]), (short) (i9119 & 120), objArr31112);
                            Class<?> cls118 = Class.forName((String) objArr31112[0]);
                            Object[] objArr31113 = new Object[1];
                            s(bArr17[c3], bArr17[5], (short) 226, objArr31113);
                            objArr4 = (Object[]) cls118.getMethod((String) objArr31113[0], cls, cls).invoke(null, objArr31111);
                            objE6 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                            if (objE6 == null) {
                                int i91110 = (SystemClock.elapsedRealtime() > r11 ? 1 : (SystemClock.elapsedRealtime() == r11 ? 0 : -1)) + 1104;
                                int iIndexOf11 = 17 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0');
                                char c17 = (char) (3187 - (ViewConfiguration.getGlobalActionKeyTimeout() > r11 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r11 ? 0 : -1)));
                                byte b126 = (byte) 0;
                                byte b127 = b126;
                                Object[] objArr4116 = new Object[1];
                                r(b126, b127, b127, objArr4116);
                                objE6 = com.assaabloy.mobilekeys.api.internal.e.a(i91110, iIndexOf11, c17, -323822119, false, (String) objArr4116[0], null);
                            }
                            ((Field) objE6).set(null, objArr4);
                            Long lValueOf15 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                            objE7 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                            if (objE7 == null) {
                                int i91111 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 1105;
                                int offsetBefore7 = 18 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
                                char cCombineMeasuredStates5 = (char) (3186 - View.combineMeasuredStates(0, 0));
                                byte b218 = (byte) 0;
                                Object[] objArr4117 = new Object[1];
                                r(b218, (byte) (b218 | 6), b218, objArr4117);
                                objE7 = com.assaabloy.mobilekeys.api.internal.e.a(i91111, offsetBefore7, cCombineMeasuredStates5, -320442717, false, (String) objArr4117[0], null);
                            }
                            ((Field) objE7).set(null, lValueOf15);
                        }
                        i15 = ((int[]) objArr4[1])[0];
                        i16 = ((int[]) objArr4[0])[0];
                        if (i16 == i15) {
                            new ArrayList().add((String) objArr4[2]);
                            throw new RuntimeException(String.valueOf(i16));
                        }
                        m = (o + 47) % 128;
                        Object[] objArr4118 = {new int[]{i1011}, new int[]{i1012}, str39, new int[1]};
                        int i1016 = ((int[]) objArr4[3])[0];
                        int i1017 = ((int[]) objArr4[0])[0];
                        int i1018 = ((int[]) objArr4[1])[0];
                        String str315 = (String) objArr4[2];
                        int iIdentityHashCode8 = System.identityHashCode(this);
                        int i1019 = i1016 + 474790404 + (((~(401064767 | iIdentityHashCode8)) | (-402637696) | (~(326648677 | iIdentityHashCode8))) * (-744)) + (((~iIdentityHashCode8) | 325075749) * 744) + ((iIdentityHashCode8 | 402637695) * 744);
                        int i10110 = (i1019 << 13) ^ i1019;
                        int i10111 = i10110 ^ (i10110 >>> 17);
                        ((int[]) objArr4118[3])[0] = i10111 ^ (i10111 << 5);
                        objE8 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                        if (objE8 == null) {
                            int iIndexOf12 = 1104 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0);
                            int offsetBefore8 = 18 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
                            char c18 = (char) ((ExpandableListView.getPackedPositionForChild(0, 0) > r11 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == r11 ? 0 : -1)) + 3187);
                            byte b219 = (byte) 0;
                            Object[] objArr4119 = new Object[1];
                            r(b219, (byte) (b219 | 7), b219, objArr4119);
                            objE8 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf12, offsetBefore8, c18, -334464736, false, (String) objArr4119[0], null);
                        }
                        j5 = ((Field) objE8).getLong(null);
                        if (j5 != -1) {
                            Object[] objArr41110 = new Object[1];
                            q("楨\ued70業\uddbaꧤ\uaad1逫儬鮩嚗쥾㪋\u009eૢᡒ텄ꭃ쌬地䩧䏌\ue2b0\uf625ꔆꎞꀙ", ((Process.getThreadPriority(0) + 20) >> 6) + 26, objArr41110);
                            Class<?> cls119 = Class.forName(((String) objArr41110[0]).intern());
                            Object[] objArr41111 = new Object[1];
                            p("戊ᮏ鄽ຢ葀㷘뭯ㄭ꺁\u2432\uddbb孑탮乿쐗綝זּ烄", KeyEvent.normalizeMetaState(0) + 31123, objArr41111);
                            applicationContext2 = (Context) cls119.getMethod(((String) objArr41111[0]).intern(), null).invoke(null, null);
                            if (applicationContext2 == null) {
                                obj3 = null;
                            } else {
                                if (applicationContext2 instanceof ContextWrapper) {
                                    i18 = o + 55;
                                    m = i18 % 128;
                                    if (i18 % 2 != 0) {
                                        ((ContextWrapper) applicationContext2).getBaseContext();
                                        throw null;
                                    }
                                    if (((ContextWrapper) applicationContext2).getBaseContext() == null) {
                                        o = (m + 79) % 128;
                                        applicationContext2 = null;
                                        obj3 = null;
                                    }
                                }
                                obj3 = null;
                                applicationContext2 = applicationContext2.getApplicationContext();
                            }
                            Object[] objArr41112 = {applicationContext2, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(obj3, this)).intValue()), 1029043466};
                            byte[] bArr18 = $$d;
                            Object[] objArr41113 = new Object[1];
                            s((byte) 51, (byte) (-bArr18[22]), (short) ($$e & 984), objArr41113);
                            Class<?> cls1110 = Class.forName((String) objArr41113[0]);
                            Object[] objArr5112 = new Object[1];
                            s(bArr18[c3], (byte) (-bArr18[22]), (short) 85, objArr5112);
                            String str316 = (String) objArr5112[0];
                            Object[] objArr5113 = new Object[1];
                            u(new int[]{-267673131, -538330984, 239225690, -26555534, -1389135000, 1075266068, 318386255, -686992442, 1782354910, -572224026, 2059518915, 566294249}, (Process.myTid() >> 22) + 23, objArr5113);
                            objArr5 = (Object[]) cls1110.getMethod(str316, Class.forName((String) objArr5113[0]), cls, cls).invoke(null, objArr41112);
                            if (applicationContext2 != null) {
                                i17 = m + 17;
                                o = i17 % 128;
                                if (i17 % 2 == 0) {
                                    objE11 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                                    if (objE11 == null) {
                                        int i1117 = (SystemClock.elapsedRealtimeNanos() > r11 ? 1 : (SystemClock.elapsedRealtimeNanos() == r11 ? 0 : -1)) + 1104;
                                        int iResolveOpacity4 = 18 - Drawable.resolveOpacity(0, 0);
                                        char maximumFlingVelocity8 = (char) (3186 - (ViewConfiguration.getMaximumFlingVelocity() >> 16));
                                        byte length14 = (byte) $$a.length;
                                        Object[] objArr5114 = new Object[1];
                                        r((byte) 0, length14, (byte) (length14 - 4), objArr5114);
                                        objE11 = com.assaabloy.mobilekeys.api.internal.e.a(i1117, iResolveOpacity4, maximumFlingVelocity8, -319111259, false, (String) objArr5114[0], null);
                                    }
                                    ((Field) objE11).set(null, objArr5);
                                    lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, new Class[1]).invoke(null, new Object[1])).longValue());
                                    objE10 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                                    if (objE10 == null) {
                                        int defaultSize5 = View.getDefaultSize(0, 0) + 1105;
                                        int trimmedLength4 = TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 18;
                                        char threadPriority4 = (char) (((Process.getThreadPriority(0) + 20) >> 6) + 3186);
                                        byte b2110 = (byte) 0;
                                        Object[] objArr5115 = new Object[1];
                                        r(b2110, (byte) (b2110 | 7), b2110, objArr5115);
                                        objE10 = com.assaabloy.mobilekeys.api.internal.e.a(defaultSize5, trimmedLength4, threadPriority4, -334464736, false, (String) objArr5115[0], null);
                                    }
                                } else {
                                    objE9 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                                    if (objE9 == null) {
                                        int i1118 = 1106 - (ViewConfiguration.getGlobalActionKeyTimeout() > r11 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r11 ? 0 : -1));
                                        int tapTimeout4 = 18 - (ViewConfiguration.getTapTimeout() >> 16);
                                        char pressedStateDuration12 = (char) ((ViewConfiguration.getPressedStateDuration() >> 16) + 3186);
                                        byte length15 = (byte) $$a.length;
                                        Object[] objArr5116 = new Object[1];
                                        r((byte) 0, length15, (byte) (length15 - 4), objArr5116);
                                        objE9 = com.assaabloy.mobilekeys.api.internal.e.a(i1118, tapTimeout4, pressedStateDuration12, -319111259, false, (String) objArr5116[0], null);
                                    }
                                    ((Field) objE9).set(null, objArr5);
                                    lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                                    objE10 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                                    if (objE10 == null) {
                                        int packedPositionType4 = ExpandableListView.getPackedPositionType(r11) + 1105;
                                        int i1119 = 18 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                                        char deadChar5 = (char) (KeyEvent.getDeadChar(0, 0) + 3186);
                                        byte b2111 = (byte) 0;
                                        Object[] objArr5117 = new Object[1];
                                        r(b2111, (byte) (b2111 | 7), b2111, objArr5117);
                                        objE10 = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionType4, i1119, deadChar5, -334464736, false, (String) objArr5117[0], null);
                                    }
                                }
                                ((Field) objE10).set(null, lValueOf);
                            }
                            objArr6 = objArr5;
                        } else {
                            Object[] objArr41114 = new Object[1];
                            q("楨\ued70業\uddbaꧤ\uaad1逫儬鮩嚗쥾㪋\u009eૢᡒ텄ꭃ쌬地䩧䏌\ue2b0\uf625ꔆꎞꀙ", ((Process.getThreadPriority(0) + 20) >> 6) + 26, objArr41114);
                            Class<?> cls1111 = Class.forName(((String) objArr41114[0]).intern());
                            Object[] objArr41115 = new Object[1];
                            p("戊ᮏ鄽ຢ葀㷘뭯ㄭ꺁\u2432\uddbb孑탮乿쐗綝זּ烄", KeyEvent.normalizeMetaState(0) + 31123, objArr41115);
                            applicationContext2 = (Context) cls1111.getMethod(((String) objArr41115[0]).intern(), null).invoke(null, null);
                            if (applicationContext2 == null) {
                                obj3 = null;
                            } else {
                                if (applicationContext2 instanceof ContextWrapper) {
                                    i18 = o + 55;
                                    m = i18 % 128;
                                    if (i18 % 2 != 0) {
                                        ((ContextWrapper) applicationContext2).getBaseContext();
                                        throw null;
                                    }
                                    if (((ContextWrapper) applicationContext2).getBaseContext() == null) {
                                        o = (m + 79) % 128;
                                        applicationContext2 = null;
                                        obj3 = null;
                                    }
                                }
                                obj3 = null;
                                applicationContext2 = applicationContext2.getApplicationContext();
                            }
                            Object[] objArr41116 = {applicationContext2, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(obj3, this)).intValue()), 1029043466};
                            byte[] bArr19 = $$d;
                            Object[] objArr41117 = new Object[1];
                            s((byte) 51, (byte) (-bArr19[22]), (short) ($$e & 984), objArr41117);
                            Class<?> cls1112 = Class.forName((String) objArr41117[0]);
                            Object[] objArr5118 = new Object[1];
                            s(bArr19[c3], (byte) (-bArr19[22]), (short) 85, objArr5118);
                            String str317 = (String) objArr5118[0];
                            Object[] objArr5119 = new Object[1];
                            u(new int[]{-267673131, -538330984, 239225690, -26555534, -1389135000, 1075266068, 318386255, -686992442, 1782354910, -572224026, 2059518915, 566294249}, (Process.myTid() >> 22) + 23, objArr5119);
                            objArr5 = (Object[]) cls1112.getMethod(str317, Class.forName((String) objArr5119[0]), cls, cls).invoke(null, objArr41116);
                            if (applicationContext2 != null) {
                                i17 = m + 17;
                                o = i17 % 128;
                                if (i17 % 2 == 0) {
                                    objE11 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                                    if (objE11 == null) {
                                        int i11110 = (SystemClock.elapsedRealtimeNanos() > r11 ? 1 : (SystemClock.elapsedRealtimeNanos() == r11 ? 0 : -1)) + 1104;
                                        int iResolveOpacity5 = 18 - Drawable.resolveOpacity(0, 0);
                                        char maximumFlingVelocity9 = (char) (3186 - (ViewConfiguration.getMaximumFlingVelocity() >> 16));
                                        byte length16 = (byte) $$a.length;
                                        Object[] objArr51110 = new Object[1];
                                        r((byte) 0, length16, (byte) (length16 - 4), objArr51110);
                                        objE11 = com.assaabloy.mobilekeys.api.internal.e.a(i11110, iResolveOpacity5, maximumFlingVelocity9, -319111259, false, (String) objArr51110[0], null);
                                    }
                                    ((Field) objE11).set(null, objArr5);
                                    lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, new Class[1]).invoke(null, new Object[1])).longValue());
                                    objE10 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                                    if (objE10 == null) {
                                        int defaultSize6 = View.getDefaultSize(0, 0) + 1105;
                                        int trimmedLength5 = TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 18;
                                        char threadPriority5 = (char) (((Process.getThreadPriority(0) + 20) >> 6) + 3186);
                                        byte b2112 = (byte) 0;
                                        Object[] objArr51111 = new Object[1];
                                        r(b2112, (byte) (b2112 | 7), b2112, objArr51111);
                                        objE10 = com.assaabloy.mobilekeys.api.internal.e.a(defaultSize6, trimmedLength5, threadPriority5, -334464736, false, (String) objArr51111[0], null);
                                    }
                                } else {
                                    objE9 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                                    if (objE9 == null) {
                                        int i11111 = 1106 - (ViewConfiguration.getGlobalActionKeyTimeout() > r11 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r11 ? 0 : -1));
                                        int tapTimeout5 = 18 - (ViewConfiguration.getTapTimeout() >> 16);
                                        char pressedStateDuration13 = (char) ((ViewConfiguration.getPressedStateDuration() >> 16) + 3186);
                                        byte length17 = (byte) $$a.length;
                                        Object[] objArr51112 = new Object[1];
                                        r((byte) 0, length17, (byte) (length17 - 4), objArr51112);
                                        objE9 = com.assaabloy.mobilekeys.api.internal.e.a(i11111, tapTimeout5, pressedStateDuration13, -319111259, false, (String) objArr51112[0], null);
                                    }
                                    ((Field) objE9).set(null, objArr5);
                                    lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                                    objE10 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                                    if (objE10 == null) {
                                        int packedPositionType5 = ExpandableListView.getPackedPositionType(r11) + 1105;
                                        int i11112 = 18 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                                        char deadChar6 = (char) (KeyEvent.getDeadChar(0, 0) + 3186);
                                        byte b2113 = (byte) 0;
                                        Object[] objArr51113 = new Object[1];
                                        r(b2113, (byte) (b2113 | 7), b2113, objArr51113);
                                        objE10 = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionType5, i11112, deadChar6, -334464736, false, (String) objArr51113[0], null);
                                    }
                                }
                                ((Field) objE10).set(null, lValueOf);
                            }
                            objArr6 = objArr5;
                        }
                        i19 = ((int[]) objArr6[1])[0];
                        i20 = ((int[]) objArr6[0])[0];
                        if (i20 == i19) {
                            throw new RuntimeException(String.valueOf(i20));
                        }
                        Object[] objArr521 = {new int[]{i125}, new int[]{i126}, str312, new int[1]};
                        int i11113 = ((int[]) objArr6[3])[0];
                        int i1210 = ((int[]) objArr6[0])[0];
                        int i1211 = ((int[]) objArr6[1])[0];
                        String str318 = (String) objArr6[2];
                        int iElapsedRealtime3 = (int) SystemClock.elapsedRealtime();
                        int i1212 = i11113 + 1156881284 + (((~((-67112970) | (~iElapsedRealtime3))) | (~(660600475 | iElapsedRealtime3))) * (-272)) + (((~((-625185930) | iElapsedRealtime3)) | 558072960) * (-272)) + (((~(iElapsedRealtime3 | 625185929)) | 102527515) * 272);
                        int i1213 = (i1212 << 13) ^ i1212;
                        int i1214 = i1213 ^ (i1213 >>> 17);
                        ((int[]) objArr521[3])[0] = i1214 ^ (i1214 << 5);
                        ECDomainParameters eCDomainParameters3 = c;
                        ECPublicKeyParameters eCPublicKeyParameters3 = new ECPublicKeyParameters(eCDomainParameters3.getCurve().decodePoint(bArr), eCDomainParameters3);
                        ECDHBasicAgreement eCDHBasicAgreement3 = new ECDHBasicAgreement();
                        eCDHBasicAgreement3.init(this.i);
                        return BigIntegers.asUnsignedByteArray(32, eCDHBasicAgreement3.calculateAgreement(eCPublicKeyParameters3));
                    }
                    c2 = '\t';
                    f2 = 0.0f;
                    Long lValueOf16 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    objE14 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
                    if (objE14 == null) {
                        int iNormalizeMetaState2 = KeyEvent.normalizeMetaState(0) + 1217;
                        int iRed2 = 19 - Color.red(0);
                        char gidForName2 = (char) ((-1) - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING));
                        byte b220 = (byte) 0;
                        Object[] objArr63 = new Object[1];
                        r(b220, (byte) (b220 | 8), b220, objArr63);
                        objE14 = com.assaabloy.mobilekeys.api.internal.e.a(iNormalizeMetaState2, iRed2, gidForName2, 1663354293, false, (String) objArr63[0], null);
                    }
                    ((Field) objE14).set(null, lValueOf16);
                    i10 = ((int[]) objArr2[8])[0];
                    i11 = ((int[]) objArr2[i5])[0];
                    if (i11 == i10) {
                        Object[] objArr2123 = new Object[10];
                        objArr2123[i5] = new int[]{i5111};
                        objArr2123[8] = new int[]{i6110};
                        objArr2123[c2] = new int[1];
                        int i5112 = ((int[]) objArr2[c2])[0];
                        int i5113 = ((int[]) objArr2[i5])[0];
                        int i61110 = ((int[]) objArr2[8])[0];
                        String str11110 = (String) objArr2[5];
                        String str11111 = (String) objArr2[3];
                        String str11112 = (String) objArr2[7];
                        String str11113 = (String) objArr2[1];
                        String str11114 = (String) objArr2[0];
                        String str21113 = (String) objArr2[6];
                        String str21114 = (String) objArr2[2];
                        objArr2123[5] = str11110;
                        objArr2123[3] = str11111;
                        objArr2123[7] = str11112;
                        objArr2123[1] = str11113;
                        objArr2123[0] = str11114;
                        objArr2123[6] = str21113;
                        objArr2123[2] = str21114;
                        int priority4 = Thread.currentThread().getPriority();
                        int i61111 = i5112 + ((((~((-120929535) | priority4)) | 880881530) * 398) - 28834830) + (((~((~priority4) | (-120929535))) | 880881530) * 398);
                        int i61112 = (i61111 << 13) ^ i61111;
                        int i61113 = i61112 ^ (i61112 >>> 17);
                        ((int[]) objArr2123[c2])[0] = i61113 ^ (i61113 << 5);
                    } else {
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add((String) objArr2[5]);
                        arrayList4.add((String) objArr2[3]);
                        arrayList4.add((String) objArr2[7]);
                        arrayList4.add((String) objArr2[1]);
                        arrayList4.add((String) objArr2[0]);
                        arrayList4.add((String) objArr2[6]);
                        arrayList4.add((String) objArr2[2]);
                        int[] iArr6 = new int[i11];
                        int i61114 = i11 - 1;
                        iArr6[i61114] = 1;
                        Toast.makeText((Context) null, iArr6[((i11 * i61114) % 2) - 1], 1).show();
                        Object[] objArr2124 = new Object[10];
                        objArr2124[i5] = new int[]{i6116};
                        objArr2124[8] = new int[]{i6117};
                        objArr2124[c2] = new int[1];
                        int i61115 = ((int[]) objArr2[c2])[0];
                        int i61116 = ((int[]) objArr2[i5])[0];
                        int i61117 = ((int[]) objArr2[8])[0];
                        String str21115 = (String) objArr2[5];
                        String str21116 = (String) objArr2[3];
                        String str21117 = (String) objArr2[7];
                        String str21118 = (String) objArr2[1];
                        String str21119 = (String) objArr2[0];
                        String str2122 = (String) objArr2[6];
                        String str2123 = (String) objArr2[2];
                        objArr2124[5] = str21115;
                        objArr2124[3] = str21116;
                        objArr2124[7] = str21117;
                        objArr2124[1] = str21118;
                        objArr2124[0] = str21119;
                        objArr2124[6] = str2122;
                        objArr2124[2] = str2123;
                        int i61118 = ~(System.identityHashCode(this) | 126107365);
                        int i61119 = i61115 + (((887172984 | i61118) * (-658)) - 866090174) + ((i61118 | 811663640) * 658);
                        int i71110 = (i61119 << 13) ^ i61119;
                        int i71111 = i71110 ^ (i71110 >>> 17);
                        ((int[]) objArr2124[c2])[0] = i71111 ^ (i71111 << 5);
                    }
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                    if (objE2 == null) {
                        int i71112 = (SystemClock.elapsedRealtime() > r11 ? 1 : (SystemClock.elapsedRealtime() == r11 ? 0 : -1)) + 1104;
                        int maximumFlingVelocity10 = (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 18;
                        char cResolveSize4 = (char) (3186 - View.resolveSize(0, 0));
                        byte b2114 = (byte) 0;
                        Object[] objArr2125 = new Object[1];
                        r(b2114, (byte) (b2114 | 8), b2114, objArr2125);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(i71112, maximumFlingVelocity10, cResolveSize4, -335408735, false, (String) objArr2125[0], null);
                    }
                    j3 = ((Field) objE2).getLong(null);
                    c3 = 190;
                    if (j3 != -1) {
                        i21 = m + 63;
                        o = i21 % 128;
                        if (i21 % 2 == 0) {
                            Object[] objArr21111112 = new Object[1];
                            q("楨\ued70業\uddbaꧤ\uaad1逫儬鮩嚗쥾㪋\u009eૢᡒ텄ꭃ쌬地䩧䏌\ue2b0\uf625ꔆꎞꀙ", (ViewConfiguration.getTapTimeout() >> 16) + 26, objArr21111112);
                            Class<?> cls1113 = Class.forName(((String) objArr21111112[0]).intern());
                            Object[] objArr21111113 = new Object[1];
                            p("戊ᮏ鄽ຢ葀㷘뭯ㄭ꺁\u2432\uddbb孑탮乿쐗綝זּ烄", Color.argb(0, 0, 0, 0) + 31123, objArr21111113);
                            applicationContext = (Context) cls1113.getMethod(((String) objArr21111113[0]).intern(), null).invoke(null, null);
                            if (applicationContext != null) {
                                if (applicationContext instanceof ContextWrapper) {
                                    applicationContext = applicationContext.getApplicationContext();
                                } else {
                                    applicationContext = applicationContext.getApplicationContext();
                                }
                            }
                            Object[] objArr21111114 = {applicationContext, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 0, -963968724};
                            byte[] bArr110 = $$d;
                            short s14 = (short) 85;
                            Object[] objArr21111115 = new Object[1];
                            s((byte) 45, (byte) (-bArr110[22]), s14, objArr21111115);
                            Class<?> cls1114 = Class.forName((String) objArr21111115[0]);
                            Object[] objArr21111116 = new Object[1];
                            s(bArr110[190], (byte) (-bArr110[22]), s14, objArr21111116);
                            String str211110 = (String) objArr21111116[0];
                            Object[] objArr21111117 = new Object[1];
                            u(new int[]{-267673131, -538330984, 239225690, -26555534, -1389135000, 1075266068, 318386255, -686992442, 1782354910, -572224026, 2059518915, 566294249}, 23 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), objArr21111117);
                            objArr3 = (Object[]) cls1114.getMethod(str211110, Class.forName((String) objArr21111117[0]), cls, cls, cls).invoke(null, objArr21111114);
                            if (applicationContext != null) {
                                objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                                if (objE3 == null) {
                                    int jumpTapTimeout9 = (ViewConfiguration.getJumpTapTimeout() >> 16) + 1105;
                                    int i71113 = 19 - (SystemClock.elapsedRealtimeNanos() > r11 ? 1 : (SystemClock.elapsedRealtimeNanos() == r11 ? 0 : -1));
                                    char size9 = (char) (View.MeasureSpec.getSize(0) + 3186);
                                    byte b11110 = (byte) 0;
                                    byte b11111 = (byte) (b11110 + 5);
                                    Object[] objArr21111118 = new Object[1];
                                    r(b11110, b11111, (byte) (b11111 - 5), objArr21111118);
                                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(jumpTapTimeout9, i71113, size9, -319531486, false, (String) objArr21111118[0], null);
                                }
                                ((Field) objE3).set(null, objArr3);
                                Long lValueOf17 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                                objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                                if (objE4 == null) {
                                    float f15 = f2;
                                    int i71114 = 1105 - (PointF.length(f15, f15) > f15 ? 1 : (PointF.length(f15, f15) == f15 ? 0 : -1));
                                    int pressedStateDuration14 = (ViewConfiguration.getPressedStateDuration() >> 16) + 18;
                                    char scrollDefaultDelay9 = (char) (3186 - (ViewConfiguration.getScrollDefaultDelay() >> 16));
                                    byte b11112 = (byte) 0;
                                    Object[] objArr31114 = new Object[1];
                                    r(b11112, (byte) (b11112 | 8), b11112, objArr31114);
                                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(i71114, pressedStateDuration14, scrollDefaultDelay9, -335408735, false, (String) objArr31114[0], null);
                                }
                                ((Field) objE4).set(null, lValueOf17);
                            } else {
                                c3 = 190;
                            }
                        } else {
                            Object[] objArr21111119 = new Object[1];
                            q("楨\ued70業\uddbaꧤ\uaad1逫儬鮩嚗쥾㪋\u009eૢᡒ텄ꭃ쌬地䩧䏌\ue2b0\uf625ꔆꎞꀙ", (ViewConfiguration.getTapTimeout() >> 16) + 26, objArr21111119);
                            Class<?> cls1115 = Class.forName(((String) objArr21111119[0]).intern());
                            Object[] objArr211111110 = new Object[1];
                            p("戊ᮏ鄽ຢ葀㷘뭯ㄭ꺁\u2432\uddbb孑탮乿쐗綝זּ烄", Color.argb(0, 0, 0, 0) + 31123, objArr211111110);
                            applicationContext = (Context) cls1115.getMethod(((String) objArr211111110[0]).intern(), null).invoke(null, null);
                            if (applicationContext != null) {
                                if (applicationContext instanceof ContextWrapper) {
                                    applicationContext = applicationContext.getApplicationContext();
                                } else {
                                    applicationContext = applicationContext.getApplicationContext();
                                }
                            }
                            Object[] objArr211111111 = {applicationContext, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 0, -963968724};
                            byte[] bArr111 = $$d;
                            short s15 = (short) 85;
                            Object[] objArr211111112 = new Object[1];
                            s((byte) 45, (byte) (-bArr111[22]), s15, objArr211111112);
                            Class<?> cls1116 = Class.forName((String) objArr211111112[0]);
                            Object[] objArr211111113 = new Object[1];
                            s(bArr111[190], (byte) (-bArr111[22]), s15, objArr211111113);
                            String str211111 = (String) objArr211111113[0];
                            Object[] objArr211111114 = new Object[1];
                            u(new int[]{-267673131, -538330984, 239225690, -26555534, -1389135000, 1075266068, 318386255, -686992442, 1782354910, -572224026, 2059518915, 566294249}, 23 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), objArr211111114);
                            objArr3 = (Object[]) cls1116.getMethod(str211111, Class.forName((String) objArr211111114[0]), cls, cls, cls).invoke(null, objArr211111111);
                            if (applicationContext != null) {
                                objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                                if (objE3 == null) {
                                    int jumpTapTimeout10 = (ViewConfiguration.getJumpTapTimeout() >> 16) + 1105;
                                    int i71115 = 19 - (SystemClock.elapsedRealtimeNanos() > r11 ? 1 : (SystemClock.elapsedRealtimeNanos() == r11 ? 0 : -1));
                                    char size10 = (char) (View.MeasureSpec.getSize(0) + 3186);
                                    byte b11113 = (byte) 0;
                                    byte b11114 = (byte) (b11113 + 5);
                                    Object[] objArr211111115 = new Object[1];
                                    r(b11113, b11114, (byte) (b11114 - 5), objArr211111115);
                                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(jumpTapTimeout10, i71115, size10, -319531486, false, (String) objArr211111115[0], null);
                                }
                                ((Field) objE3).set(null, objArr3);
                                Long lValueOf18 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                                objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                                if (objE4 == null) {
                                    float f16 = f2;
                                    int i71116 = 1105 - (PointF.length(f16, f16) > f16 ? 1 : (PointF.length(f16, f16) == f16 ? 0 : -1));
                                    int pressedStateDuration15 = (ViewConfiguration.getPressedStateDuration() >> 16) + 18;
                                    char scrollDefaultDelay10 = (char) (3186 - (ViewConfiguration.getScrollDefaultDelay() >> 16));
                                    byte b11115 = (byte) 0;
                                    Object[] objArr31115 = new Object[1];
                                    r(b11115, (byte) (b11115 | 8), b11115, objArr31115);
                                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(i71116, pressedStateDuration15, scrollDefaultDelay10, -335408735, false, (String) objArr31115[0], null);
                                }
                                ((Field) objE4).set(null, lValueOf18);
                            } else {
                                c3 = 190;
                            }
                        }
                    } else {
                        Object[] objArr211111116 = new Object[1];
                        q("楨\ued70業\uddbaꧤ\uaad1逫儬鮩嚗쥾㪋\u009eૢᡒ텄ꭃ쌬地䩧䏌\ue2b0\uf625ꔆꎞꀙ", (ViewConfiguration.getTapTimeout() >> 16) + 26, objArr211111116);
                        Class<?> cls1117 = Class.forName(((String) objArr211111116[0]).intern());
                        Object[] objArr211111117 = new Object[1];
                        p("戊ᮏ鄽ຢ葀㷘뭯ㄭ꺁\u2432\uddbb孑탮乿쐗綝זּ烄", Color.argb(0, 0, 0, 0) + 31123, objArr211111117);
                        applicationContext = (Context) cls1117.getMethod(((String) objArr211111117[0]).intern(), null).invoke(null, null);
                        if (applicationContext != null) {
                            if (applicationContext instanceof ContextWrapper) {
                                applicationContext = applicationContext.getApplicationContext();
                            } else {
                                applicationContext = applicationContext.getApplicationContext();
                            }
                        }
                        Object[] objArr211111118 = {applicationContext, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 0, -963968724};
                        byte[] bArr112 = $$d;
                        short s16 = (short) 85;
                        Object[] objArr211111119 = new Object[1];
                        s((byte) 45, (byte) (-bArr112[22]), s16, objArr211111119);
                        Class<?> cls1118 = Class.forName((String) objArr211111119[0]);
                        Object[] objArr2111111110 = new Object[1];
                        s(bArr112[190], (byte) (-bArr112[22]), s16, objArr2111111110);
                        String str211112 = (String) objArr2111111110[0];
                        Object[] objArr2111111111 = new Object[1];
                        u(new int[]{-267673131, -538330984, 239225690, -26555534, -1389135000, 1075266068, 318386255, -686992442, 1782354910, -572224026, 2059518915, 566294249}, 23 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), objArr2111111111);
                        objArr3 = (Object[]) cls1118.getMethod(str211112, Class.forName((String) objArr2111111111[0]), cls, cls, cls).invoke(null, objArr211111118);
                        if (applicationContext != null) {
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                            if (objE3 == null) {
                                int jumpTapTimeout11 = (ViewConfiguration.getJumpTapTimeout() >> 16) + 1105;
                                int i71117 = 19 - (SystemClock.elapsedRealtimeNanos() > r11 ? 1 : (SystemClock.elapsedRealtimeNanos() == r11 ? 0 : -1));
                                char size11 = (char) (View.MeasureSpec.getSize(0) + 3186);
                                byte b11116 = (byte) 0;
                                byte b11117 = (byte) (b11116 + 5);
                                Object[] objArr2111111112 = new Object[1];
                                r(b11116, b11117, (byte) (b11117 - 5), objArr2111111112);
                                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(jumpTapTimeout11, i71117, size11, -319531486, false, (String) objArr2111111112[0], null);
                            }
                            ((Field) objE3).set(null, objArr3);
                            Long lValueOf19 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                            objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                            if (objE4 == null) {
                                float f17 = f2;
                                int i71118 = 1105 - (PointF.length(f17, f17) > f17 ? 1 : (PointF.length(f17, f17) == f17 ? 0 : -1));
                                int pressedStateDuration16 = (ViewConfiguration.getPressedStateDuration() >> 16) + 18;
                                char scrollDefaultDelay11 = (char) (3186 - (ViewConfiguration.getScrollDefaultDelay() >> 16));
                                byte b11118 = (byte) 0;
                                Object[] objArr31116 = new Object[1];
                                r(b11118, (byte) (b11118 | 8), b11118, objArr31116);
                                objE4 = com.assaabloy.mobilekeys.api.internal.e.a(i71118, pressedStateDuration16, scrollDefaultDelay11, -335408735, false, (String) objArr31116[0], null);
                            }
                            ((Field) objE4).set(null, lValueOf19);
                        } else {
                            c3 = 190;
                        }
                    }
                    i12 = ((int[]) objArr3[1])[0];
                    i13 = ((int[]) objArr3[0])[0];
                    if (i13 == i12) {
                        Object[] objArr31117 = {new int[]{i819}, new int[]{i8110}, str313, new int[1]};
                        int i8116 = ((int[]) objArr3[3])[0];
                        int i8117 = ((int[]) objArr3[0])[0];
                        int i8118 = ((int[]) objArr3[1])[0];
                        String str319 = (String) objArr3[2];
                        int iMaxMemory4 = (int) Runtime.getRuntime().maxMemory();
                        int i8119 = ~iMaxMemory4;
                        int i81110 = i8116 + 295076880 + (((~((-896279767) | i8119)) | (~(168566321 | i8119))) * (-867)) + (((~((-896279767) | iMaxMemory4)) | 895492294 | (~(168566321 | iMaxMemory4))) * (-1734)) + (((~(iMaxMemory4 | 1064058615)) | (~(i8119 | (-895492295))) | (~((-787473) | iMaxMemory4))) * 867);
                        int i81111 = (i81110 << 13) ^ i81110;
                        int i81112 = i81111 ^ (i81111 >>> 17);
                        i14 = 0;
                        ((int[]) objArr31117[3])[0] = i81112 ^ (i81112 << 5);
                    } else {
                        Toast.makeText((Context) null, i13 / (((i13 - 1) * i13) % 2), 0).show();
                        Object[] objArr31118 = {new int[]{i9111}, new int[]{i9112}, str314, new int[1]};
                        int i81113 = ((int[]) objArr3[3])[0];
                        int i91112 = ((int[]) objArr3[0])[0];
                        int i91113 = ((int[]) objArr3[1])[0];
                        String str3110 = (String) objArr3[2];
                        int iIdentityHashCode9 = System.identityHashCode(this);
                        int i91114 = i81113 + 137562880 + (((~((-668742807) | iIdentityHashCode9)) | (-58970639)) * (-964)) + (((~((~iIdentityHashCode9) | (-668742807))) | 610018448) * (-964));
                        int i91115 = (i91114 << 13) ^ i91114;
                        int i91116 = i91115 ^ (i91115 >>> 17);
                        i14 = 0;
                        ((int[]) objArr31118[3])[0] = i91116 ^ (i91116 << 5);
                    }
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                    if (objE5 == null) {
                        int capsMode4 = TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, i14, i14) + 1105;
                        int iIndexOf13 = 18 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i14);
                        char cIndexOf4 = (char) (3185 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i14));
                        byte b11119 = (byte) i14;
                        Object[] objArr31119 = new Object[1];
                        r(b11119, (byte) (b11119 | 6), b11119, objArr31119);
                        objE5 = com.assaabloy.mobilekeys.api.internal.e.a(capsMode4, iIndexOf13, cIndexOf4, -320442717, false, (String) objArr31119[i14], null);
                    }
                    j4 = ((Field) objE5).getLong(null);
                    if (j4 != -1) {
                        Object[] objArr311110 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), -695876247};
                        int i91117 = $$e;
                        byte[] bArr113 = $$d;
                        Object[] objArr311111 = new Object[1];
                        s((byte) (i91117 & 120), (byte) (-bArr113[22]), (short) (i91117 & 120), objArr311111);
                        Class<?> cls1119 = Class.forName((String) objArr311111[0]);
                        Object[] objArr311112 = new Object[1];
                        s(bArr113[c3], bArr113[5], (short) 226, objArr311112);
                        objArr4 = (Object[]) cls1119.getMethod((String) objArr311112[0], cls, cls).invoke(null, objArr311110);
                        objE6 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                        if (objE6 == null) {
                            int i91118 = (SystemClock.elapsedRealtime() > r11 ? 1 : (SystemClock.elapsedRealtime() == r11 ? 0 : -1)) + 1104;
                            int iIndexOf14 = 17 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0');
                            char c19 = (char) (3187 - (ViewConfiguration.getGlobalActionKeyTimeout() > r11 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r11 ? 0 : -1)));
                            byte b128 = (byte) 0;
                            byte b129 = b128;
                            Object[] objArr41118 = new Object[1];
                            r(b128, b129, b129, objArr41118);
                            objE6 = com.assaabloy.mobilekeys.api.internal.e.a(i91118, iIndexOf14, c19, -323822119, false, (String) objArr41118[0], null);
                        }
                        ((Field) objE6).set(null, objArr4);
                        Long lValueOf110 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        objE7 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                        if (objE7 == null) {
                            int i91119 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 1105;
                            int offsetBefore9 = 18 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
                            char cCombineMeasuredStates6 = (char) (3186 - View.combineMeasuredStates(0, 0));
                            byte b2115 = (byte) 0;
                            Object[] objArr41119 = new Object[1];
                            r(b2115, (byte) (b2115 | 6), b2115, objArr41119);
                            objE7 = com.assaabloy.mobilekeys.api.internal.e.a(i91119, offsetBefore9, cCombineMeasuredStates6, -320442717, false, (String) objArr41119[0], null);
                        }
                        ((Field) objE7).set(null, lValueOf110);
                    } else {
                        Object[] objArr311113 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), -695876247};
                        int i911110 = $$e;
                        byte[] bArr114 = $$d;
                        Object[] objArr311114 = new Object[1];
                        s((byte) (i911110 & 120), (byte) (-bArr114[22]), (short) (i911110 & 120), objArr311114);
                        Class<?> cls11110 = Class.forName((String) objArr311114[0]);
                        Object[] objArr311115 = new Object[1];
                        s(bArr114[c3], bArr114[5], (short) 226, objArr311115);
                        objArr4 = (Object[]) cls11110.getMethod((String) objArr311115[0], cls, cls).invoke(null, objArr311113);
                        objE6 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                        if (objE6 == null) {
                            int i911111 = (SystemClock.elapsedRealtime() > r11 ? 1 : (SystemClock.elapsedRealtime() == r11 ? 0 : -1)) + 1104;
                            int iIndexOf15 = 17 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0');
                            char c110 = (char) (3187 - (ViewConfiguration.getGlobalActionKeyTimeout() > r11 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r11 ? 0 : -1)));
                            byte b1210 = (byte) 0;
                            byte b1211 = b1210;
                            Object[] objArr411110 = new Object[1];
                            r(b1210, b1211, b1211, objArr411110);
                            objE6 = com.assaabloy.mobilekeys.api.internal.e.a(i911111, iIndexOf15, c110, -323822119, false, (String) objArr411110[0], null);
                        }
                        ((Field) objE6).set(null, objArr4);
                        Long lValueOf111 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        objE7 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                        if (objE7 == null) {
                            int i911112 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 1105;
                            int offsetBefore10 = 18 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
                            char cCombineMeasuredStates7 = (char) (3186 - View.combineMeasuredStates(0, 0));
                            byte b2116 = (byte) 0;
                            Object[] objArr411111 = new Object[1];
                            r(b2116, (byte) (b2116 | 6), b2116, objArr411111);
                            objE7 = com.assaabloy.mobilekeys.api.internal.e.a(i911112, offsetBefore10, cCombineMeasuredStates7, -320442717, false, (String) objArr411111[0], null);
                        }
                        ((Field) objE7).set(null, lValueOf111);
                    }
                    i15 = ((int[]) objArr4[1])[0];
                    i16 = ((int[]) objArr4[0])[0];
                    if (i16 == i15) {
                        new ArrayList().add((String) objArr4[2]);
                        throw new RuntimeException(String.valueOf(i16));
                    }
                    m = (o + 47) % 128;
                    Object[] objArr41120 = {new int[]{i1017}, new int[]{i1018}, str315, new int[1]};
                    int i10112 = ((int[]) objArr4[3])[0];
                    int i10113 = ((int[]) objArr4[0])[0];
                    int i10114 = ((int[]) objArr4[1])[0];
                    String str3111 = (String) objArr4[2];
                    int iIdentityHashCode10 = System.identityHashCode(this);
                    int i10115 = i10112 + 474790404 + (((~(401064767 | iIdentityHashCode10)) | (-402637696) | (~(326648677 | iIdentityHashCode10))) * (-744)) + (((~iIdentityHashCode10) | 325075749) * 744) + ((iIdentityHashCode10 | 402637695) * 744);
                    int i10116 = (i10115 << 13) ^ i10115;
                    int i10117 = i10116 ^ (i10116 >>> 17);
                    ((int[]) objArr41120[3])[0] = i10117 ^ (i10117 << 5);
                    objE8 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                    if (objE8 == null) {
                        int iIndexOf16 = 1104 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0);
                        int offsetBefore11 = 18 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
                        char c111 = (char) ((ExpandableListView.getPackedPositionForChild(0, 0) > r11 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == r11 ? 0 : -1)) + 3187);
                        byte b2117 = (byte) 0;
                        Object[] objArr41121 = new Object[1];
                        r(b2117, (byte) (b2117 | 7), b2117, objArr41121);
                        objE8 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf16, offsetBefore11, c111, -334464736, false, (String) objArr41121[0], null);
                    }
                    j5 = ((Field) objE8).getLong(null);
                    if (j5 != -1) {
                        Object[] objArr411112 = new Object[1];
                        q("楨\ued70業\uddbaꧤ\uaad1逫儬鮩嚗쥾㪋\u009eૢᡒ텄ꭃ쌬地䩧䏌\ue2b0\uf625ꔆꎞꀙ", ((Process.getThreadPriority(0) + 20) >> 6) + 26, objArr411112);
                        Class<?> cls11111 = Class.forName(((String) objArr411112[0]).intern());
                        Object[] objArr411113 = new Object[1];
                        p("戊ᮏ鄽ຢ葀㷘뭯ㄭ꺁\u2432\uddbb孑탮乿쐗綝זּ烄", KeyEvent.normalizeMetaState(0) + 31123, objArr411113);
                        applicationContext2 = (Context) cls11111.getMethod(((String) objArr411113[0]).intern(), null).invoke(null, null);
                        if (applicationContext2 == null) {
                            obj3 = null;
                        } else {
                            if (applicationContext2 instanceof ContextWrapper) {
                                i18 = o + 55;
                                m = i18 % 128;
                                if (i18 % 2 != 0) {
                                    ((ContextWrapper) applicationContext2).getBaseContext();
                                    throw null;
                                }
                                if (((ContextWrapper) applicationContext2).getBaseContext() == null) {
                                    o = (m + 79) % 128;
                                    applicationContext2 = null;
                                    obj3 = null;
                                }
                            }
                            obj3 = null;
                            applicationContext2 = applicationContext2.getApplicationContext();
                        }
                        Object[] objArr411114 = {applicationContext2, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(obj3, this)).intValue()), 1029043466};
                        byte[] bArr115 = $$d;
                        Object[] objArr411115 = new Object[1];
                        s((byte) 51, (byte) (-bArr115[22]), (short) ($$e & 984), objArr411115);
                        Class<?> cls11112 = Class.forName((String) objArr411115[0]);
                        Object[] objArr51114 = new Object[1];
                        s(bArr115[c3], (byte) (-bArr115[22]), (short) 85, objArr51114);
                        String str3112 = (String) objArr51114[0];
                        Object[] objArr51115 = new Object[1];
                        u(new int[]{-267673131, -538330984, 239225690, -26555534, -1389135000, 1075266068, 318386255, -686992442, 1782354910, -572224026, 2059518915, 566294249}, (Process.myTid() >> 22) + 23, objArr51115);
                        objArr5 = (Object[]) cls11112.getMethod(str3112, Class.forName((String) objArr51115[0]), cls, cls).invoke(null, objArr411114);
                        if (applicationContext2 != null) {
                            i17 = m + 17;
                            o = i17 % 128;
                            if (i17 % 2 == 0) {
                                objE11 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                                if (objE11 == null) {
                                    int i11114 = (SystemClock.elapsedRealtimeNanos() > r11 ? 1 : (SystemClock.elapsedRealtimeNanos() == r11 ? 0 : -1)) + 1104;
                                    int iResolveOpacity6 = 18 - Drawable.resolveOpacity(0, 0);
                                    char maximumFlingVelocity11 = (char) (3186 - (ViewConfiguration.getMaximumFlingVelocity() >> 16));
                                    byte length18 = (byte) $$a.length;
                                    Object[] objArr51116 = new Object[1];
                                    r((byte) 0, length18, (byte) (length18 - 4), objArr51116);
                                    objE11 = com.assaabloy.mobilekeys.api.internal.e.a(i11114, iResolveOpacity6, maximumFlingVelocity11, -319111259, false, (String) objArr51116[0], null);
                                }
                                ((Field) objE11).set(null, objArr5);
                                lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, new Class[1]).invoke(null, new Object[1])).longValue());
                                objE10 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                                if (objE10 == null) {
                                    int defaultSize7 = View.getDefaultSize(0, 0) + 1105;
                                    int trimmedLength6 = TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 18;
                                    char threadPriority6 = (char) (((Process.getThreadPriority(0) + 20) >> 6) + 3186);
                                    byte b2118 = (byte) 0;
                                    Object[] objArr51117 = new Object[1];
                                    r(b2118, (byte) (b2118 | 7), b2118, objArr51117);
                                    objE10 = com.assaabloy.mobilekeys.api.internal.e.a(defaultSize7, trimmedLength6, threadPriority6, -334464736, false, (String) objArr51117[0], null);
                                }
                            } else {
                                objE9 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                                if (objE9 == null) {
                                    int i11115 = 1106 - (ViewConfiguration.getGlobalActionKeyTimeout() > r11 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r11 ? 0 : -1));
                                    int tapTimeout6 = 18 - (ViewConfiguration.getTapTimeout() >> 16);
                                    char pressedStateDuration17 = (char) ((ViewConfiguration.getPressedStateDuration() >> 16) + 3186);
                                    byte length19 = (byte) $$a.length;
                                    Object[] objArr51118 = new Object[1];
                                    r((byte) 0, length19, (byte) (length19 - 4), objArr51118);
                                    objE9 = com.assaabloy.mobilekeys.api.internal.e.a(i11115, tapTimeout6, pressedStateDuration17, -319111259, false, (String) objArr51118[0], null);
                                }
                                ((Field) objE9).set(null, objArr5);
                                lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                                objE10 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                                if (objE10 == null) {
                                    int packedPositionType6 = ExpandableListView.getPackedPositionType(r11) + 1105;
                                    int i11116 = 18 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                                    char deadChar7 = (char) (KeyEvent.getDeadChar(0, 0) + 3186);
                                    byte b2119 = (byte) 0;
                                    Object[] objArr51119 = new Object[1];
                                    r(b2119, (byte) (b2119 | 7), b2119, objArr51119);
                                    objE10 = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionType6, i11116, deadChar7, -334464736, false, (String) objArr51119[0], null);
                                }
                            }
                            ((Field) objE10).set(null, lValueOf);
                        }
                        objArr6 = objArr5;
                    } else {
                        Object[] objArr411116 = new Object[1];
                        q("楨\ued70業\uddbaꧤ\uaad1逫儬鮩嚗쥾㪋\u009eૢᡒ텄ꭃ쌬地䩧䏌\ue2b0\uf625ꔆꎞꀙ", ((Process.getThreadPriority(0) + 20) >> 6) + 26, objArr411116);
                        Class<?> cls11113 = Class.forName(((String) objArr411116[0]).intern());
                        Object[] objArr411117 = new Object[1];
                        p("戊ᮏ鄽ຢ葀㷘뭯ㄭ꺁\u2432\uddbb孑탮乿쐗綝זּ烄", KeyEvent.normalizeMetaState(0) + 31123, objArr411117);
                        applicationContext2 = (Context) cls11113.getMethod(((String) objArr411117[0]).intern(), null).invoke(null, null);
                        if (applicationContext2 == null) {
                            obj3 = null;
                        } else {
                            if (applicationContext2 instanceof ContextWrapper) {
                                i18 = o + 55;
                                m = i18 % 128;
                                if (i18 % 2 != 0) {
                                    ((ContextWrapper) applicationContext2).getBaseContext();
                                    throw null;
                                }
                                if (((ContextWrapper) applicationContext2).getBaseContext() == null) {
                                    o = (m + 79) % 128;
                                    applicationContext2 = null;
                                    obj3 = null;
                                }
                            }
                            obj3 = null;
                            applicationContext2 = applicationContext2.getApplicationContext();
                        }
                        Object[] objArr411118 = {applicationContext2, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(obj3, this)).intValue()), 1029043466};
                        byte[] bArr116 = $$d;
                        Object[] objArr411119 = new Object[1];
                        s((byte) 51, (byte) (-bArr116[22]), (short) ($$e & 984), objArr411119);
                        Class<?> cls11114 = Class.forName((String) objArr411119[0]);
                        Object[] objArr511110 = new Object[1];
                        s(bArr116[c3], (byte) (-bArr116[22]), (short) 85, objArr511110);
                        String str3113 = (String) objArr511110[0];
                        Object[] objArr511111 = new Object[1];
                        u(new int[]{-267673131, -538330984, 239225690, -26555534, -1389135000, 1075266068, 318386255, -686992442, 1782354910, -572224026, 2059518915, 566294249}, (Process.myTid() >> 22) + 23, objArr511111);
                        objArr5 = (Object[]) cls11114.getMethod(str3113, Class.forName((String) objArr511111[0]), cls, cls).invoke(null, objArr411118);
                        if (applicationContext2 != null) {
                            i17 = m + 17;
                            o = i17 % 128;
                            if (i17 % 2 == 0) {
                                objE11 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                                if (objE11 == null) {
                                    int i11117 = (SystemClock.elapsedRealtimeNanos() > r11 ? 1 : (SystemClock.elapsedRealtimeNanos() == r11 ? 0 : -1)) + 1104;
                                    int iResolveOpacity7 = 18 - Drawable.resolveOpacity(0, 0);
                                    char maximumFlingVelocity12 = (char) (3186 - (ViewConfiguration.getMaximumFlingVelocity() >> 16));
                                    byte length110 = (byte) $$a.length;
                                    Object[] objArr511112 = new Object[1];
                                    r((byte) 0, length110, (byte) (length110 - 4), objArr511112);
                                    objE11 = com.assaabloy.mobilekeys.api.internal.e.a(i11117, iResolveOpacity7, maximumFlingVelocity12, -319111259, false, (String) objArr511112[0], null);
                                }
                                ((Field) objE11).set(null, objArr5);
                                lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, new Class[1]).invoke(null, new Object[1])).longValue());
                                objE10 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                                if (objE10 == null) {
                                    int defaultSize8 = View.getDefaultSize(0, 0) + 1105;
                                    int trimmedLength7 = TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 18;
                                    char threadPriority7 = (char) (((Process.getThreadPriority(0) + 20) >> 6) + 3186);
                                    byte b21110 = (byte) 0;
                                    Object[] objArr511113 = new Object[1];
                                    r(b21110, (byte) (b21110 | 7), b21110, objArr511113);
                                    objE10 = com.assaabloy.mobilekeys.api.internal.e.a(defaultSize8, trimmedLength7, threadPriority7, -334464736, false, (String) objArr511113[0], null);
                                }
                            } else {
                                objE9 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                                if (objE9 == null) {
                                    int i11118 = 1106 - (ViewConfiguration.getGlobalActionKeyTimeout() > r11 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r11 ? 0 : -1));
                                    int tapTimeout7 = 18 - (ViewConfiguration.getTapTimeout() >> 16);
                                    char pressedStateDuration18 = (char) ((ViewConfiguration.getPressedStateDuration() >> 16) + 3186);
                                    byte length111 = (byte) $$a.length;
                                    Object[] objArr511114 = new Object[1];
                                    r((byte) 0, length111, (byte) (length111 - 4), objArr511114);
                                    objE9 = com.assaabloy.mobilekeys.api.internal.e.a(i11118, tapTimeout7, pressedStateDuration18, -319111259, false, (String) objArr511114[0], null);
                                }
                                ((Field) objE9).set(null, objArr5);
                                lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                                objE10 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                                if (objE10 == null) {
                                    int packedPositionType7 = ExpandableListView.getPackedPositionType(r11) + 1105;
                                    int i11119 = 18 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                                    char deadChar8 = (char) (KeyEvent.getDeadChar(0, 0) + 3186);
                                    byte b21111 = (byte) 0;
                                    Object[] objArr511115 = new Object[1];
                                    r(b21111, (byte) (b21111 | 7), b21111, objArr511115);
                                    objE10 = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionType7, i11119, deadChar8, -334464736, false, (String) objArr511115[0], null);
                                }
                            }
                            ((Field) objE10).set(null, lValueOf);
                        }
                        objArr6 = objArr5;
                    }
                    i19 = ((int[]) objArr6[1])[0];
                    i20 = ((int[]) objArr6[0])[0];
                    if (i20 == i19) {
                        throw new RuntimeException(String.valueOf(i20));
                    }
                    Object[] objArr522 = {new int[]{i1210}, new int[]{i1211}, str318, new int[1]};
                    int i111110 = ((int[]) objArr6[3])[0];
                    int i1215 = ((int[]) objArr6[0])[0];
                    int i1216 = ((int[]) objArr6[1])[0];
                    String str3114 = (String) objArr6[2];
                    int iElapsedRealtime4 = (int) SystemClock.elapsedRealtime();
                    int i1217 = i111110 + 1156881284 + (((~((-67112970) | (~iElapsedRealtime4))) | (~(660600475 | iElapsedRealtime4))) * (-272)) + (((~((-625185930) | iElapsedRealtime4)) | 558072960) * (-272)) + (((~(iElapsedRealtime4 | 625185929)) | 102527515) * 272);
                    int i1218 = (i1217 << 13) ^ i1217;
                    int i1219 = i1218 ^ (i1218 >>> 17);
                    ((int[]) objArr522[3])[0] = i1219 ^ (i1219 << 5);
                    ECDomainParameters eCDomainParameters4 = c;
                    ECPublicKeyParameters eCPublicKeyParameters4 = new ECPublicKeyParameters(eCDomainParameters4.getCurve().decodePoint(bArr), eCDomainParameters4);
                    ECDHBasicAgreement eCDHBasicAgreement4 = new ECDHBasicAgreement();
                    eCDHBasicAgreement4.init(this.i);
                    return BigIntegers.asUnsignedByteArray(32, eCDHBasicAgreement4.calculateAgreement(eCPublicKeyParameters4));
                } catch (Exception unused4) {
                    throw new RuntimeException();
                }
                Long lValueOf20 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                Object objE21 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
                if (objE21 == null) {
                    int iIndexOf17 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 1293;
                    int mirror2 = AndroidCharacter.getMirror('0') - 29;
                    char c20 = (char) (1 - (SystemClock.elapsedRealtimeNanos() > 0 ? 1 : (SystemClock.elapsedRealtimeNanos() == 0 ? 0 : -1)));
                    byte length20 = (byte) $$a.length;
                    Object[] objArr64 = new Object[1];
                    r((byte) 0, length20, (byte) (length20 - 4), objArr64);
                    objE21 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf17, mirror2, c20, 844058451, false, (String) objArr64[0], null);
                }
                ((Field) objE21).set(null, lValueOf20);
                objArr = objArr7;
                obj = objArr[1];
                i2 = ((int[]) obj)[0];
                obj2 = objArr[0];
                i3 = ((int[]) obj2)[0];
                if (i3 == i2) {
                    Object[] objArr116 = {new int[1], new int[1], new int[1]};
                    int i310 = ((int[]) objArr[2])[0];
                    int i311 = ((int[]) obj2)[0];
                    int i312 = ((int[]) obj)[0];
                    ((int[]) objArr116[0])[0] = i311;
                    ((int[]) objArr116[1])[0] = i312;
                    int elapsedCpuTime2 = (int) Process.getElapsedCpuTime();
                    int i313 = ~elapsedCpuTime2;
                    int i314 = (~((-205593622) | i313)) | 67112981;
                    int i315 = ~(elapsedCpuTime2 | 516406359);
                    int i316 = i310 + (-85502566) + ((i314 | i315) * (-502)) + ((i315 | (~(i313 | (-138480641)))) * 502);
                    int i416 = (i316 << 13) ^ i316;
                    int i417 = i416 ^ (i416 >>> 17);
                    i4 = 0;
                    ((int[]) objArr116[2])[0] = i417 ^ (i417 << 5);
                } else {
                    Toast.makeText((Context) null, i3 / (((i3 - 1) * i3) % 2), 0).show();
                    Object[] objArr117 = {new int[1], new int[1], new int[1]};
                    int i418 = ((int[]) objArr[2])[0];
                    int i419 = ((int[]) objArr[0])[0];
                    int i420 = ((int[]) objArr[1])[0];
                    ((int[]) objArr117[0])[0] = i419;
                    ((int[]) objArr117[1])[0] = i420;
                    int iUptimeMillis2 = (int) SystemClock.uptimeMillis();
                    int i421 = i418 + (((840772900 + (((~iUptimeMillis2) | 828399729) * 1324)) + (((~(iUptimeMillis2 | (-245011973))) | (~(828531313 | iUptimeMillis2))) * (-1324))) - 1841834276);
                    int i422 = (i421 << 13) ^ i421;
                    int i423 = i422 ^ (i422 >>> 17);
                    i4 = 0;
                    ((int[]) objArr117[2])[0] = i423 ^ (i423 << 5);
                }
                objE = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
                if (objE == null) {
                    int minimumFlingVelocity3 = 1217 - (ViewConfiguration.getMinimumFlingVelocity() >> 16);
                    int iIndexOf18 = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i4, i4) + 20;
                    char cArgb2 = (char) Color.argb(i4, i4, i4, i4);
                    byte b30 = (byte) i4;
                    Object[] objArr118 = new Object[1];
                    r(b30, (byte) (b30 | 8), b30, objArr118);
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(minimumFlingVelocity3, iIndexOf18, cArgb2, 1663354293, false, (String) objArr118[i4], null);
                }
                j2 = ((Field) objE).getLong(null);
                i5 = 4;
                int iIntValue3 = ((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue();
                Object[] objArr523 = new Object[i24];
                objArr523[2] = 1514732980;
                objArr523[1] = 0;
                objArr523[0] = Integer.valueOf(iIntValue3);
                objE12 = com.assaabloy.mobilekeys.api.internal.e.e(249143945);
                if (objE12 == null) {
                    int maximumFlingVelocity13 = 1217 - (ViewConfiguration.getMaximumFlingVelocity() >> 16);
                    int deadChar9 = KeyEvent.getDeadChar(0, 0) + 19;
                    char cLastIndexOf2 = (char) ((-1) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'));
                    byte b221 = (byte) 0;
                    Object[] objArr65 = new Object[1];
                    r(b221, (byte) (b221 | 7), b221, objArr65);
                    objE12 = com.assaabloy.mobilekeys.api.internal.e.a(maximumFlingVelocity13, deadChar9, cLastIndexOf2, -1463968880, false, (String) objArr65[0], new Class[]{cls, cls, cls});
                }
                objArr2 = (Object[]) ((Method) objE12).invoke(null, objArr523);
                objE13 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
                if (objE13 == null) {
                    int iMakeMeasureSpec2 = 1217 - View.MeasureSpec.makeMeasureSpec(0, 0);
                    int packedPositionChild2 = ExpandableListView.getPackedPositionChild(r11) + 20;
                    char c112 = (char) (TypedValue.complexToFloat(0) > f2 ? 1 : (TypedValue.complexToFloat(0) == f2 ? 0 : -1));
                    byte length21 = (byte) $$a.length;
                    Object[] objArr66 = new Object[1];
                    r((byte) 0, length21, (byte) (length21 - 4), objArr66);
                    objE13 = com.assaabloy.mobilekeys.api.internal.e.a(iMakeMeasureSpec2, packedPositionChild2, c112, 1662870441, false, (String) objArr66[0], null);
                }
                ((Field) objE13).set(null, objArr2);
            } catch (Exception unused5) {
                throw new RuntimeException();
            }
            Object[] objArr67 = new Object[i];
            objArr67[1] = 1167018179;
            objArr67[r1] = Integer.valueOf(iIntValue);
            Object objE22 = com.assaabloy.mobilekeys.api.internal.e.e(1971195958);
            if (objE22 == null) {
                int iIndexOf19 = 1293 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0);
                int iIndexOf20 = 18 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0');
                char cNormalizeMetaState = (char) KeyEvent.normalizeMetaState(0);
                byte b31 = (byte) 0;
                Object[] objArr68 = new Object[1];
                r(b31, (byte) (b31 | 7), b31, objArr68);
                objE22 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf19, iIndexOf20, cNormalizeMetaState, -753260241, false, (String) objArr68[0], new Class[]{cls, cls});
            }
            objArr7 = (Object[]) ((Method) objE22).invoke(null, objArr67);
            Object objE23 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
            if (objE23 == null) {
                int iKeyCodeFromString = KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 1293;
                int iCombineMeasuredStates = View.combineMeasuredStates(0, 0) + 19;
                char cGreen = (char) Color.green(0);
                byte b32 = (byte) 0;
                Object[] objArr69 = new Object[1];
                r(b32, (byte) (b32 | 8), b32, objArr69);
                objE23 = com.assaabloy.mobilekeys.api.internal.e.a(iKeyCodeFromString, iCombineMeasuredStates, cGreen, 899096927, false, (String) objArr69[0], null);
            }
            ((Field) objE23).set(null, objArr7);
        } catch (Throwable th3) {
            Throwable cause2 = th3.getCause();
            if (cause2 != null) {
                throw cause2;
            }
            throw th3;
        }
        iIntValue = ((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue();
    }

    static void init$0() {
        $$a = new byte[]{17, -25, 102, 56};
        $$b = 144;
    }

    static void init$1() {
        $$d = new byte[]{110, 110, 92, -83, 17, 3, -58, 56, 23, 5, -13, 5, 6, 15, 8, 15, -70, 68, 7, -8, 12, 8, -2, 11, -1, 25, -1, SeosApduFactory.INS_RESPONSE, 56, 20, -2, -54, 57, 15, -2, -50, 57, -47, 72, 17, 3, -58, 56, 23, 5, -13, 5, 6, 15, 8, 15, -70, 68, 7, -8, 12, 8, -2, 11, -1, 25, -1, SeosApduFactory.INS_RESPONSE, 56, 20, -2, -54, 64, 10, 11, -10, 18, 1, -8, 16, -57, 74, 6, -14, 24, -6, 15, 6, -6, -1, SeosApduFactory.INS_CORE_ADMINISTRATION, SeosApduFactory.INS_RESPONSE, 56, 12, -63, 68, 17, 3, -58, 56, 23, 5, -13, 5, 6, 15, 8, 15, -70, 68, 7, -8, 12, 8, -2, 11, -1, 25, -1, SeosApduFactory.INS_RESPONSE, 56, 20, -2, -54, 57, 15, -2, -50, 57, -47, 56, -46, 59, -49, 59, -49, 59, 17, 3, -58, 56, 23, 5, -13, 5, 6, 15, 8, 15, -70, 74, -9, 15, 9, SeosApduFactory.INS_RESPONSE, 58, -48, 57, -47, 79, -79, 67, 17, 3, -58, 56, 23, 5, -13, 5, 6, 15, 8, 15, -70, 68, 7, -8, 12, 8, -2, 11, -1, 25, -1, SeosApduFactory.INS_RESPONSE, 56, 20, -2, -54, 56, 18, -8, 16, 18, 0, -6, -1, SeosApduFactory.INS_CORE_ADMINISTRATION, SeosApduFactory.INS_RESPONSE, 58, -48, 58, -48, 57, -57, 66, 17, 3, -58, 56, 23, 5, -13, 5, 6, 15, 8, 15, -70, 68, 7, -8, 12, 8, -2, 11, -1, 25, -1, SeosApduFactory.INS_RESPONSE, 56, 20, -2, -54, 64, 10, 11, -10, 18, 1, -8, 16, -57, 74, 6, -14, 24, -6, 15, 6, -6, -1, SeosApduFactory.INS_CORE_ADMINISTRATION, SeosApduFactory.INS_RESPONSE, 64, SeosApduFactory.INS_RESPONSE, 74, 17, 3, -58, 56, 23, 5, -13, 5, 6, 15, 8, 15, -70, 68, 7, -8, 12, 8, -2, 11, -1, 25, -1, SeosApduFactory.INS_RESPONSE, 56, 20, -2, -54, 56, 18, -8, 16, 18, 0, -6, -1, SeosApduFactory.INS_CORE_ADMINISTRATION, SeosApduFactory.INS_RESPONSE, 58, -48, 59, -49, 57, -57, 67, 17, 3, -58, 56, 23, 5, -13, 5, 6, 15, 8, 15, -70, 68, 7, -8, 12, 8, -2, 11, -1, 25, -1, SeosApduFactory.INS_RESPONSE, 56, 20, -2, -54, 56, 18, -8, 16, 18, 0, -6, -1, SeosApduFactory.INS_CORE_ADMINISTRATION, SeosApduFactory.INS_RESPONSE, 58, -48, 58, -48, 57, -57, 67, 17, 3, -58, 56, 23, 5, -13, 5, 6, 15, 8, 15, -70, 68, 7, -8, 12, 8, -2, 11, -1, 25, -1, SeosApduFactory.INS_RESPONSE, 56, 20, -2, -54, 64, 10, 11, -10, 18, 1, -8, 16, -57, 74, 6, -14, 24, -6, 15, 6, -6, -1, SeosApduFactory.INS_CORE_ADMINISTRATION, SeosApduFactory.INS_RESPONSE, 64, SeosApduFactory.INS_RESPONSE, 69, 17, 3, -58, 56, 23, 5, -13, 5, 6, 15, 8, 15, -70, 68, 7, -8, 12, 8, -2, 11, -1, 25, -1, SeosApduFactory.INS_RESPONSE, 56, 20, -2, -54, 56, 18, -8, 16, 18, 0, -6, -1, SeosApduFactory.INS_CORE_ADMINISTRATION, SeosApduFactory.INS_RESPONSE, 58, -48, 59, -49, 57, -57, 68, 17, 3, -58, 56, 23, 5, -13, 5, 6, 15, 8, 15, -70, 68, 7, -8, 12, 8, -2, 11, -1, 25, -1, SeosApduFactory.INS_RESPONSE, 56, 20, -2, -54, 64, 10, 11, -10, 18, 1, -8, 16, -57, 73, -63, 60, 17, 3, -58, 56, 23, 5, -13, 5, 6, 15, 8, 15, -70, 74, -9, 15, 9, SeosApduFactory.INS_RESPONSE, 58, -48, SeosApduFactory.INS_AMR, -55, 79};
        $$e = 174;
    }

    static void init$2() {
        $$c = new byte[]{54, -75, 23, 102};
        $$f = 225;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0180  */
    /* JADX WARN: Code duplicated, block: B:41:0x0181  */
    private static void p(String str, int i, Object[] objArr) throws Throwable {
        Throwable cause;
        int i2;
        char[] charArray = str != null ? str.toCharArray() : str;
        com.e.b.j jVar = new com.e.b.j();
        jVar.c = i;
        int length = charArray.length;
        long[] jArr = new long[length];
        jVar.d = 0;
        while (true) {
            int i3 = jVar.d;
            if (i3 >= charArray.length) {
                break;
            }
            $10 = ($11 + 11) % 128;
            try {
                Object[] objArr2 = {Integer.valueOf(charArray[i3]), jVar, jVar};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1881854752);
                if (objE == null) {
                    byte b2 = (byte) 0;
                    i2 = -1500649909;
                    byte b3 = b2;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 1236, TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 19, (char) (Process.myTid() >> 22), 699471353, false, $$g(b2, b3, b3), new Class[]{Integer.TYPE, Object.class, Object.class});
                } else {
                    i2 = -1500649909;
                }
                jArr[i3] = ((Long) ((Method) objE).invoke(null, objArr2)).longValue() ^ (h ^ (-7096014240360990763L));
                Object[] objArr3 = {jVar, jVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i2);
                if (objE2 == null) {
                    byte b4 = (byte) 0;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(976 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), 20 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), (char) (8784 - (ViewConfiguration.getScrollDefaultDelay() >> 16)), 15327058, false, $$g(b4, (byte) (b4 | 57), b4), new Class[]{Object.class, Object.class});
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
        char[] cArr = new char[length];
        jVar.d = 0;
        while (true) {
            int i4 = jVar.d;
            if (i4 >= charArray.length) {
                objArr[0] = new String(cArr);
                return;
            }
            int i5 = $11 + 3;
            $10 = i5 % 128;
            if (i5 % 2 != 0) {
                cArr[i4] = (char) jArr[i4];
                Object[] objArr4 = {jVar, jVar};
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1500649909);
                if (objE3 == null) {
                    byte b5 = (byte) 0;
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(KeyEvent.getDeadChar(0, 0) + 976, AndroidCharacter.getMirror('0') - 29, (char) (View.resolveSize(0, 0) + 8784), 15327058, false, $$g(b5, (byte) (b5 | 57), b5), new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
                throw null;
            }
            cArr[i4] = (char) jArr[i4];
            Object[] objArr5 = {jVar, jVar};
            Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-1500649909);
            if (objE4 == null) {
                byte b10 = (byte) 0;
                objE4 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 976, 19 - (ViewConfiguration.getJumpTapTimeout() >> 16), (char) (8784 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0)), 15327058, false, $$g(b10, (byte) (b10 | 57), b10), new Class[]{Object.class, Object.class});
            }
            ((Method) objE4).invoke(null, objArr5);
        }
    }

    private static void q(String str, int i, Object[] objArr) throws Throwable {
        char[] charArray;
        Object obj = null;
        int i2 = 2;
        if (str != null) {
            int i3 = $11 + 33;
            $10 = i3 % 128;
            if (i3 % 2 != 0) {
                str.toCharArray();
                throw null;
            }
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        k kVar = new k();
        char[] cArr2 = new char[cArr.length];
        kVar.c = 0;
        char[] cArr3 = new char[2];
        $11 = ($10 + 43) % 128;
        while (true) {
            int i4 = kVar.c;
            if (i4 >= cArr.length) {
                objArr[0] = new String(cArr2, 0, i);
                return;
            }
            cArr3[0] = cArr[i4];
            char c2 = 1;
            cArr3[1] = cArr[i4 + 1];
            int i5 = 58224;
            int i10 = 0;
            while (i10 < 16) {
                $10 = ($11 + 73) % 128;
                char c3 = cArr3[c2];
                char c4 = cArr3[0];
                char c5 = c2;
                int i11 = (c4 + i5) ^ ((c4 << 4) + ((char) (((long) f) ^ (-6802317001536085062L))));
                int i12 = c4 >>> 5;
                try {
                    Object[] objArr2 = new Object[4];
                    objArr2[3] = Integer.valueOf(k);
                    objArr2[i2] = Integer.valueOf(i12);
                    objArr2[c5] = Integer.valueOf(i11);
                    objArr2[0] = Integer.valueOf(c3);
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                    Class cls = Integer.TYPE;
                    if (objE == null) {
                        byte b2 = (byte) 0;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 2002, (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 18, (char) (36922 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))), -1173732311, false, $$g(b2, (byte) (b2 | 8), b2), new Class[]{cls, cls, cls, cls});
                    }
                    char cCharValue = ((Character) ((Method) objE).invoke(obj, objArr2)).charValue();
                    cArr3[c5] = cCharValue;
                    char c10 = cArr3[0];
                    int i13 = (cCharValue + i5) ^ ((cCharValue << 4) + ((char) (((long) g) ^ (-6802317001536085062L))));
                    int i14 = cCharValue >>> 5;
                    Object[] objArr3 = new Object[4];
                    objArr3[3] = Integer.valueOf(j);
                    objArr3[i2] = Integer.valueOf(i14);
                    objArr3[c5] = Integer.valueOf(i13);
                    objArr3[0] = Integer.valueOf(c10);
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                    if (objE2 == null) {
                        byte b3 = (byte) 0;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(2000 - ImageFormat.getBitsPerPixel(0), 20 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), (char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 36920), -1173732311, false, $$g(b3, (byte) (b3 | 8), b3), new Class[]{cls, cls, cls, cls});
                    }
                    cArr3[0] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                    i5 -= 40503;
                    i10++;
                    c2 = c5;
                    i2 = i2;
                    obj = null;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            int i15 = i2;
            char c11 = c2;
            int i16 = kVar.c;
            cArr2[i16] = cArr3[0];
            cArr2[i16 + 1] = cArr3[c11];
            Object[] objArr4 = new Object[i15];
            objArr4[c11] = kVar;
            objArr4[0] = kVar;
            Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-295223994);
            if (objE3 == null) {
                objE3 = com.assaabloy.mobilekeys.api.internal.e.a((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 873, 15 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0), (char) (52169 - AndroidCharacter.getMirror('0')), 1208157279, false, "t", new Class[]{Object.class, Object.class});
            }
            ((Method) objE3).invoke(null, objArr4);
            i2 = i15;
            obj = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void r(short r6, short r7, int r8, java.lang.Object[] r9) {
        /*
            int r6 = r6 * 3
            int r6 = 4 - r6
            int r8 = r8 * 4
            int r0 = r8 + 1
            int r7 = 105 - r7
            byte[] r1 = com.assaabloy.seos.c.a.b.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L15
            r4 = r7
            r3 = r2
            r7 = r6
            goto L2d
        L15:
            r3 = r7
            r7 = r6
            r6 = r3
            r3 = r2
        L19:
            byte r4 = (byte) r6
            r0[r3] = r4
            if (r3 != r8) goto L26
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            r9[r2] = r6
            return
        L26:
            int r3 = r3 + 1
            r4 = r1[r7]
            r5 = r7
            r7 = r6
            r6 = r5
        L2d:
            int r4 = -r4
            int r6 = r6 + 1
            int r7 = r7 + r4
            r5 = r7
            r7 = r6
            r6 = r5
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.a.b.r(short, short, int, java.lang.Object[]):void");
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001f  */
    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x001f -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x001f
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void s(int r6, byte r7, int r8, java.lang.Object[] r9) {
        /*
            int r7 = 101 - r7
            int r8 = 479 - r8
            byte[] r0 = com.assaabloy.seos.c.a.b.$$d
            int r1 = r6 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L11
            r3 = r0
            r4 = r2
            r0 = r8
            goto L28
        L11:
            r3 = r2
        L12:
            byte r4 = (byte) r7
            r1[r3] = r4
            if (r3 != r6) goto L1f
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L1f:
            int r3 = r3 + 1
            r4 = r0[r8]
            r5 = r0
            r0 = r8
            r8 = r4
            r4 = r3
            r3 = r5
        L28:
            int r7 = r7 + r8
            int r7 = r7 + (-5)
            int r8 = r0 + 1
            r0 = r3
            r3 = r4
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.a.b.s(int, byte, int, java.lang.Object[]):void");
    }

    private static void u(int[] iArr, int i, Object[] objArr) throws Throwable {
        int i2;
        n nVar = new n();
        char[] cArr = new char[4];
        int i3 = 2;
        char[] cArr2 = new char[iArr.length * 2];
        int[] iArr2 = l;
        int i4 = 451735595;
        Class cls = Integer.TYPE;
        int i5 = 0;
        if (iArr2 != null) {
            int length = iArr2.length;
            int[] iArr3 = new int[length];
            int i10 = 0;
            while (i10 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(iArr2[i10])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(i4);
                    if (objE == null) {
                        byte b2 = (byte) i5;
                        i2 = i5;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a((TypedValue.complexToFraction(i5, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(i5, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 2217, Color.alpha(i5) + 20, (char) ((-1) - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0')), -1131886286, false, $$g(b2, $$c[i2], b2), new Class[]{cls});
                    } else {
                        i2 = i5;
                    }
                    iArr3[i10] = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                    i10++;
                    i4 = i4;
                    i3 = i3;
                    i5 = i2;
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
        int i11 = i3;
        int i12 = i4;
        int i13 = i5;
        int length2 = iArr2.length;
        int[] iArr4 = new int[length2];
        int[] iArr5 = l;
        if (iArr5 != null) {
            int length3 = iArr5.length;
            int[] iArr6 = new int[length3];
            int i14 = i13;
            while (i14 < length3) {
                Object[] objArr3 = {Integer.valueOf(iArr5[i14])};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i12);
                if (objE2 == null) {
                    byte b3 = (byte) i13;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(2217 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), 20 - Color.red(i13), (char) (ViewConfiguration.getTouchSlop() >> 8), -1131886286, false, $$g(b3, $$c[i13], b3), new Class[]{cls});
                }
                iArr6[i14] = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                i14++;
                cArr = cArr;
                i13 = 0;
            }
            iArr5 = iArr6;
        }
        char[] cArr3 = cArr;
        char c2 = 0;
        System.arraycopy(iArr5, 0, iArr4, 0, length2);
        nVar.d = 0;
        while (true) {
            int i15 = nVar.d;
            if (i15 >= iArr.length) {
                objArr[0] = new String(cArr2, 0, i);
                return;
            }
            int i16 = iArr[i15];
            char c3 = (char) (i16 >> 16);
            cArr3[c2] = c3;
            char c4 = (char) i16;
            int i17 = 1;
            cArr3[1] = c4;
            char c5 = (char) (iArr[i15 + 1] >> 16);
            cArr3[i11] = c5;
            char c10 = (char) iArr[i15 + 1];
            cArr3[3] = c10;
            nVar.e = (c3 << 16) + c4;
            nVar.b = (c5 << 16) + c10;
            n.a(iArr4);
            int i18 = 0;
            while (i18 < 16) {
                int i19 = nVar.e ^ iArr4[i18];
                nVar.e = i19;
                int iD = n.d(i19);
                Object[] objArr4 = new Object[4];
                objArr4[3] = nVar;
                objArr4[i11] = nVar;
                objArr4[i17] = Integer.valueOf(iD);
                objArr4[0] = nVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(92779548);
                if (objE3 == null) {
                    int i20 = (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 1198;
                    int windowTouchSlop = (ViewConfiguration.getWindowTouchSlop() >> 8) + 18;
                    char gidForName = (char) (Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + i17);
                    byte b4 = (byte) 0;
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(i20, windowTouchSlop, gidForName, -1545368315, false, $$g(b4, (byte) (b4 | 56), b4), new Class[]{Object.class, cls, Object.class, Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                nVar.e = nVar.b;
                nVar.b = iIntValue;
                i18++;
                i17 = i17;
            }
            int i21 = i17;
            int i22 = nVar.e;
            int i23 = nVar.b;
            nVar.e = i23;
            nVar.b = i22;
            int i24 = i22 ^ iArr4[16];
            nVar.b = i24;
            int i25 = i23 ^ iArr4[17];
            nVar.e = i25;
            cArr3[0] = (char) (i25 >>> 16);
            cArr3[i21] = (char) i25;
            cArr3[i11] = (char) (i24 >>> 16);
            cArr3[3] = (char) i24;
            n.a(iArr4);
            int i26 = nVar.d;
            cArr2[i26 * 2] = cArr3[0];
            cArr2[(i26 * 2) + 1] = cArr3[i21];
            cArr2[(i26 * 2) + 2] = cArr3[i11];
            cArr2[(i26 * 2) + 3] = cArr3[3];
            int i27 = i11;
            Object[] objArr5 = new Object[i27];
            objArr5[i21] = nVar;
            objArr5[0] = nVar;
            Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1813404730);
            if (objE4 == null) {
                byte b5 = (byte) 0;
                objE4 = com.assaabloy.mobilekeys.api.internal.e.a(1199 - KeyEvent.normalizeMetaState(0), Color.rgb(0, 0, 0) + 16777234, (char) ((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) - 1), -898472669, false, $$g(b5, (byte) (b5 | 55), b5), new Class[]{Object.class, Object.class});
            }
            ((Method) objE4).invoke(null, objArr5);
            i11 = i27;
            c2 = 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0200  */
    /* JADX WARN: Code duplicated, block: B:27:0x020a  */
    /* JADX WARN: Code duplicated, block: B:91:0x089b  */
    @Override // com.assaabloy.seos.access.crypto.EccPrivateKey
    public Map<Byte, SymmetricKey> deriveKeys(byte[] bArr, byte[] bArr2, byte... bArr3) throws Throwable {
        int i;
        Object[] objArr;
        char c2;
        Object[] objArr2;
        int i2;
        Object[] objArr3;
        Object[] objArr4;
        Object[] objArr5;
        Object[] objArr6;
        char c3;
        Object[] objArr7;
        Object[] objArr8;
        Object[] objArr9;
        char c4;
        m = (o + 57) % 128;
        Object[] objArr10 = new Object[1];
        p("戈维寫㓂ᇊ\uf2bf쾿꣢薞暑䌹屋㥴ᩍ\uf757퀱괴踉欓䐏\u20f6㷭", 7412 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), objArr10);
        String strIntern = ((String) objArr10[0]).intern();
        Object[] objArr11 = new Object[1];
        q("油紶鮩嚗诬鞙ꃽꜜ摶ؒ抄뗺熈쀯曇埿", KeyEvent.normalizeMetaState(0) + 15, objArr11);
        String strIntern2 = ((String) objArr11[0]).intern();
        float f2 = 0.0f;
        Object[] objArr12 = new Object[1];
        q("唣崙\ue4d7잯䠛拄楨\ued70䣇냨\uf7e1⺵낛ﻒ\uf39f짓", (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 16, objArr12);
        String strIntern3 = ((String) objArr12[0]).intern();
        Object[] objArr13 = new Object[1];
        q("㈂ꅥꤦ\ue70aᡒ텄地䩧\udee0\u0a4a幺㎆뚍ԙ췞\ua638", 16 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), objArr13);
        String strIntern4 = ((String) objArr13[0]).intern();
        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
        if (objE == null) {
            int packedPositionGroup = ExpandableListView.getPackedPositionGroup(0L) + 1105;
            int tapTimeout = 18 - (ViewConfiguration.getTapTimeout() >> 16);
            char absoluteGravity = (char) (3186 - Gravity.getAbsoluteGravity(0, 0));
            byte b2 = (byte) 0;
            Object[] objArr14 = new Object[1];
            r(b2, (byte) (b2 | 8), b2, objArr14);
            objE = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionGroup, tapTimeout, absoluteGravity, -335408735, false, (String) objArr14[0], null);
        }
        long j2 = ((Field) objE).getLong(null);
        Class cls = Integer.TYPE;
        if (j2 == -1 || j2 + 1885 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            f2 = 0.0f;
            i = 2;
            Object[] objArr15 = new Object[1];
            q("楨\ued70業\uddbaꧤ\uaad1逫儬鮩嚗쥾㪋\u009eૢᡒ텄ꭃ쌬地䩧䏌\ue2b0\uf625ꔆꎞꀙ", 27 - (ViewConfiguration.getGlobalActionKeyTimeout() > r3 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r3 ? 0 : -1)), objArr15);
            Class<?> cls2 = Class.forName(((String) objArr15[0]).intern());
            Object[] objArr16 = new Object[1];
            p("戊ᮏ鄽ຢ葀㷘뭯ㄭ꺁\u2432\uddbb孑탮乿쐗綝זּ烄", Gravity.getAbsoluteGravity(0, 0) + 31123, objArr16);
            Context applicationContext = (Context) cls2.getMethod(((String) objArr16[0]).intern(), null).invoke(null, null);
            if (applicationContext != null) {
                int i3 = m + 67;
                o = i3 % 128;
                if (i3 % 2 == 0) {
                    int i4 = 38 / 0;
                    if (applicationContext instanceof ContextWrapper) {
                        if (((ContextWrapper) applicationContext).getBaseContext() != null) {
                            applicationContext = null;
                        }
                    }
                } else if (applicationContext instanceof ContextWrapper) {
                    if (((ContextWrapper) applicationContext).getBaseContext() != null) {
                        applicationContext = null;
                    }
                }
                applicationContext = applicationContext.getApplicationContext();
            }
            int iIntValue = ((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue();
            m = (o + 77) % 128;
            try {
                Object[] objArr17 = {applicationContext, Integer.valueOf(iIntValue), 0, -48731650};
                Object[] objArr18 = new Object[1];
                p("戊맱헪\uf1a2ු⧉䗐應붰\ud9a4\uf5a3ᆛⶄ䧌斘腵\udd76諒ᔙㅝ䵆楉蔶ꄫﴲᥘ㔛儋洀裳ꓲ샮Ყ㣩哕烅財ꢻ쒡\ue0a4㲔墵璊遻걮졍\ue469Z屜硍鐣뀞찤\ue839Ж", 56311 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), objArr18);
                Class<?> cls3 = Class.forName(((String) objArr18[0]).intern());
                byte b3 = $$d[190];
                byte b4 = b3;
                Object[] objArr19 = new Object[1];
                s(b3, b4, (short) (b4 | 347), objArr19);
                String str = (String) objArr19[0];
                Object[] objArr20 = new Object[1];
                u(new int[]{-267673131, -538330984, 239225690, -26555534, -1389135000, 1075266068, 318386255, -686992442, 1782354910, -572224026, 2059518915, 566294249}, 23 - (ViewConfiguration.getTouchSlop() >> 8), objArr20);
                objArr = (Object[]) cls3.getMethod(str, Class.forName((String) objArr20[0]), cls, cls, cls).invoke(null, objArr17);
                if (applicationContext != null) {
                    o = (m + 7) % 128;
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                    if (objE2 == null) {
                        int keyRepeatDelay = (ViewConfiguration.getKeyRepeatDelay() >> 16) + 1105;
                        int iCombineMeasuredStates = 18 - View.combineMeasuredStates(0, 0);
                        char cBlue = (char) (Color.blue(0) + 3186);
                        byte b5 = (byte) 0;
                        byte b10 = (byte) (b5 + 5);
                        Object[] objArr21 = new Object[1];
                        r(b5, b10, (byte) (b10 - 5), objArr21);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(keyRepeatDelay, iCombineMeasuredStates, cBlue, -319531486, false, (String) objArr21[0], null);
                    }
                    ((Field) objE2).set(null, objArr);
                    try {
                        Long lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                        if (objE3 == null) {
                            int iNormalizeMetaState = KeyEvent.normalizeMetaState(0) + 1105;
                            int scrollBarSize = 18 - (ViewConfiguration.getScrollBarSize() >> 8);
                            char packedPositionChild = (char) (ExpandableListView.getPackedPositionChild(r3) + 3187);
                            byte b11 = (byte) 0;
                            Object[] objArr22 = new Object[1];
                            r(b11, (byte) (b11 | 8), b11, objArr22);
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(iNormalizeMetaState, scrollBarSize, packedPositionChild, -335408735, false, (String) objArr22[0], null);
                        }
                        ((Field) objE3).set(null, lValueOf);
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
        } else {
            Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
            if (objE4 == null) {
                int windowTouchSlop = 1105 - (ViewConfiguration.getWindowTouchSlop() >> 8);
                int iMyTid = 18 - (Process.myTid() >> 22);
                char packedPositionGroup2 = (char) (ExpandableListView.getPackedPositionGroup(0L) + 3186);
                byte b12 = (byte) 0;
                byte b13 = (byte) (b12 + 5);
                i = 2;
                c4 = 0;
                Object[] objArr23 = new Object[1];
                r(b12, b13, (byte) (b13 - 5), objArr23);
                objE4 = com.assaabloy.mobilekeys.api.internal.e.a(windowTouchSlop, iMyTid, packedPositionGroup2, -319531486, false, (String) objArr23[0], null);
            } else {
                c4 = 0;
                i = 2;
            }
            Object[] objArr24 = (Object[]) ((Field) objE4).get(null);
            objArr = new Object[4];
            int[] iArr = new int[1];
            objArr[c4] = iArr;
            int[] iArr2 = new int[1];
            objArr[1] = iArr2;
            objArr[3] = new int[1];
            int i5 = ((int[]) objArr24[c4])[c4];
            int i10 = ((int[]) objArr24[1])[c4];
            String str2 = (String) objArr24[i];
            iArr[c4] = i5;
            iArr2[c4] = i10;
            objArr[i] = str2;
            int iIdentityHashCode = System.identityHashCode(this);
            int i11 = ~iIdentityHashCode;
            int i12 = ((((-512069420) + (((~((-293094233) | i11)) | 274219352) * 184)) + ((iIdentityHashCode | (-1039682558)) * (-184))) + ((~((-1020807678) | i11)) * 184)) - 48731650;
            int i13 = (i12 << 13) ^ i12;
            int i14 = i13 ^ (i13 >>> 17);
            ((int[]) objArr[3])[c4] = i14 ^ (i14 << 5);
        }
        if (((int[]) objArr[0])[0] != ((int[]) objArr[1])[0]) {
            throw null;
        }
        Object[] objArr25 = new Object[4];
        objArr25[0] = new int[]{i};
        objArr25[1] = new int[]{i};
        objArr25[3] = new int[1];
        int i15 = ((int[]) objArr[3])[0];
        int i16 = ((int[]) objArr[0])[0];
        int i17 = ((int[]) objArr[1])[0];
        objArr25[i] = (String) objArr[i];
        int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
        int i18 = ~startElapsedRealtime;
        int i19 = 1156459844 + (((~((-729811753) | i18)) | (~((-275846340) | startElapsedRealtime))) * 520);
        int i20 = ~(275846339 | i18);
        int i21 = ~(startElapsedRealtime | 1003559784);
        int i22 = i15 + i19 + ((i20 | i21) * (-1040)) + ((i21 | (~(i18 | (-1003559785))) | (-1005658092)) * 520);
        int i23 = (i22 << 13) ^ i22;
        int i24 = i23 ^ (i23 >>> 17);
        ((int[]) objArr25[3])[0] = i24 ^ (i24 << 5);
        Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
        if (objE5 == null) {
            int iIndexOf = 1105 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING);
            int iMyTid2 = 18 - (Process.myTid() >> 22);
            char c5 = (char) (3187 - (ViewConfiguration.getGlobalActionKeyTimeout() > r3 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r3 ? 0 : -1)));
            byte b14 = (byte) 0;
            Object[] objArr26 = new Object[1];
            r(b14, (byte) (b14 | 6), b14, objArr26);
            objE5 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf, iMyTid2, c5, -320442717, false, (String) objArr26[0], null);
        }
        long j3 = ((Field) objE5).getLong(null);
        if (j3 == -1 || j3 + 1983 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            c2 = 5;
            int iIntValue2 = ((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue();
            Object[] objArr27 = new Object[i];
            objArr27[1] = -865111363;
            objArr27[0] = Integer.valueOf(iIntValue2);
            Object[] objArr28 = new Object[1];
            p("戊뗽췲\ue5b6㷤嗽淸藕\uddd0\uf5d8\u0dcb●緔闸궠얹ᶶ㖱䷡斩붖햝\ued9e֗嶒痄赢ꕤﵴᕪⴭ䕄鵦땆쵏\ue575㵄啍", 55291 - View.resolveSizeAndState(0, 0, 0), objArr28);
            Class<?> cls4 = Class.forName(((String) objArr28[0]).intern());
            byte[] bArr4 = $$d;
            Object[] objArr29 = new Object[1];
            s(bArr4[190], bArr4[5], (short) 226, objArr29);
            objArr2 = (Object[]) cls4.getMethod((String) objArr29[0], cls, cls).invoke(null, objArr27);
            Object objE6 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
            if (objE6 == null) {
                int iIndexOf2 = 1105 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0);
                int i25 = (ViewConfiguration.getZoomControlsTimeout() > r3 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == r3 ? 0 : -1)) + 17;
                char c10 = (char) ((SystemClock.elapsedRealtime() > r3 ? 1 : (SystemClock.elapsedRealtime() == r3 ? 0 : -1)) + 3185);
                byte b15 = (byte) 0;
                byte b16 = b15;
                Object[] objArr30 = new Object[1];
                r(b15, b16, b16, objArr30);
                objE6 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf2, i25, c10, -323822119, false, (String) objArr30[0], null);
            }
            ((Field) objE6).set(null, objArr2);
            try {
                Long lValueOf2 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                Object objE7 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                if (objE7 == null) {
                    int i26 = (AudioTrack.getMinVolume() > f2 ? 1 : (AudioTrack.getMinVolume() == f2 ? 0 : -1)) + 1105;
                    int edgeSlop = 18 - (ViewConfiguration.getEdgeSlop() >> 16);
                    char cMakeMeasureSpec = (char) (3186 - View.MeasureSpec.makeMeasureSpec(0, 0));
                    byte b17 = (byte) 0;
                    Object[] objArr31 = new Object[1];
                    r(b17, (byte) (b17 | 6), b17, objArr31);
                    objE7 = com.assaabloy.mobilekeys.api.internal.e.a(i26, edgeSlop, cMakeMeasureSpec, -320442717, false, (String) objArr31[0], null);
                }
                ((Field) objE7).set(null, lValueOf2);
            } catch (Exception unused2) {
                throw new RuntimeException();
            }
        } else {
            Object objE8 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
            if (objE8 == null) {
                int i27 = (SystemClock.uptimeMillis() > r3 ? 1 : (SystemClock.uptimeMillis() == r3 ? 0 : -1)) + 1104;
                int iResolveSize = 18 - View.resolveSize(0, 0);
                char cMyPid = (char) (3186 - (Process.myPid() >> 22));
                byte b18 = (byte) 0;
                byte b19 = b18;
                c2 = 5;
                Object[] objArr32 = new Object[1];
                r(b18, b19, b19, objArr32);
                objE8 = com.assaabloy.mobilekeys.api.internal.e.a(i27, iResolveSize, cMyPid, -323822119, false, (String) objArr32[0], null);
            } else {
                c2 = 5;
            }
            Object[] objArr33 = (Object[]) ((Field) objE8).get(null);
            objArr2 = new Object[4];
            objArr2[0] = new int[]{i};
            objArr2[1] = new int[]{i};
            objArr2[3] = new int[1];
            int i28 = ((int[]) objArr33[0])[0];
            int i29 = ((int[]) objArr33[1])[0];
            objArr2[i] = (String) objArr33[i];
            int iActiveCount = Thread.activeCount();
            int i30 = ~(123765197 | iActiveCount);
            int i31 = ((((-239108449) + ((547292178 | i30) * (-814))) + ((i30 | ((~((~iActiveCount) | (-603948248))) | 67109128)) * 407)) + (((~(iActiveCount | 603948247)) | ((~((-123765198) | iActiveCount)) | 67109128)) * 407)) - 865111363;
            int i32 = (i31 << 13) ^ i31;
            int i33 = i32 ^ (i32 >>> 17);
            ((int[]) objArr2[3])[0] = i33 ^ (i33 << 5);
        }
        int i34 = ((int[]) objArr2[1])[0];
        int i35 = ((int[]) objArr2[0])[0];
        if (i35 == i34) {
            objArr3 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
            int i36 = ((int[]) objArr2[3])[0];
            int i37 = ((int[]) objArr2[0])[0];
            int i38 = ((int[]) objArr2[1])[0];
            String str3 = (String) objArr2[2];
            int iUptimeMillis = (int) SystemClock.uptimeMillis();
            int i39 = ~iUptimeMillis;
            int i40 = i36 + 100472896 + (((~(54932252 | i39)) | 782645697) * 226) + (((~(i39 | 803617757)) | 33960192 | (~((-782645698) | iUptimeMillis))) * (-113)) + ((~(iUptimeMillis | 54932252)) * 113);
            int i41 = (i40 << 13) ^ i40;
            int i42 = i41 ^ (i41 >>> 17);
            ((int[]) objArr3[3])[0] = i42 ^ (i42 << 5);
            i2 = 0;
        } else {
            new ArrayList().add((String) objArr2[2]);
            Toast.makeText((Context) null, i35 / (((i35 - 1) * i35) % 2), 0).show();
            Object[] objArr34 = {new int[]{i}, new int[]{i}, str, new int[1]};
            int i43 = ((int[]) objArr2[3])[0];
            int i44 = ((int[]) objArr2[0])[0];
            int i45 = ((int[]) objArr2[1])[0];
            String str4 = (String) objArr2[2];
            int iIdentityHashCode2 = System.identityHashCode(this);
            int i46 = 1165417060 + (((~((-963425769) | iIdentityHashCode2)) | 828379304 | (~(235712323 | iIdentityHashCode2))) * (-880));
            int i47 = (~((-963425769) | (~iIdentityHashCode2))) | (-235712324);
            int i48 = ~(iIdentityHashCode2 | 963425768);
            int i49 = i43 + i46 + ((i47 | i48) * (-880)) + (i48 * 880);
            int i50 = (i49 << 13) ^ i49;
            int i51 = i50 ^ (i50 >>> 17);
            i2 = 0;
            ((int[]) objArr34[3])[0] = i51 ^ (i51 << 5);
            objArr3 = objArr34;
        }
        Object objE9 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
        if (objE9 == null) {
            int iIndexOf3 = 1105 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING);
            float f3 = f2;
            int i52 = (TypedValue.complexToFraction(i2, f3, f3) > f3 ? 1 : (TypedValue.complexToFraction(i2, f3, f3) == f3 ? 0 : -1)) + 18;
            char cNormalizeMetaState = (char) (3186 - KeyEvent.normalizeMetaState(i2));
            byte b20 = (byte) i2;
            int i53 = i2;
            Object[] objArr35 = new Object[1];
            r(b20, (byte) (b20 | 7), b20, objArr35);
            objE9 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf3, i52, cNormalizeMetaState, -334464736, false, (String) objArr35[i53], null);
        }
        long j4 = ((Field) objE9).getLong(null);
        if (j4 == -1 || j4 + 1880 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            Object[] objArr36 = new Object[1];
            q("楨\ued70業\uddbaꧤ\uaad1逫儬鮩嚗쥾㪋\u009eૢᡒ텄ꭃ쌬地䩧䏌\ue2b0\uf625ꔆꎞꀙ", ((Process.getThreadPriority(0) + 20) >> 6) + 26, objArr36);
            Class<?> cls5 = Class.forName(((String) objArr36[0]).intern());
            Object[] objArr37 = new Object[1];
            p("戊ᮏ鄽ຢ葀㷘뭯ㄭ꺁\u2432\uddbb孑탮乿쐗綝זּ烄", View.resolveSizeAndState(0, 0, 0) + 31123, objArr37);
            Context applicationContext2 = (Context) cls5.getMethod(((String) objArr37[0]).intern(), null).invoke(null, null);
            if (applicationContext2 != null) {
                if (applicationContext2 instanceof ContextWrapper) {
                    m = (o + 69) % 128;
                    if (((ContextWrapper) applicationContext2).getBaseContext() != null) {
                        applicationContext2 = applicationContext2.getApplicationContext();
                    } else {
                        applicationContext2 = null;
                    }
                } else {
                    applicationContext2 = applicationContext2.getApplicationContext();
                }
            }
            Object[] objArr38 = {applicationContext2, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), -573462189};
            byte[] bArr5 = $$d;
            byte b21 = (byte) (-bArr5[22]);
            Context context = applicationContext2;
            objArr4 = objArr3;
            Object[] objArr39 = new Object[1];
            s((byte) 45, b21, (short) (b21 | 224), objArr39);
            Class<?> cls6 = Class.forName((String) objArr39[0]);
            Object[] objArr40 = new Object[1];
            s(bArr5[190], bArr5[72], (short) 440, objArr40);
            String str5 = (String) objArr40[0];
            Object[] objArr41 = new Object[1];
            u(new int[]{-267673131, -538330984, 239225690, -26555534, -1389135000, 1075266068, 318386255, -686992442, 1782354910, -572224026, 2059518915, 566294249}, 23 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), objArr41);
            objArr5 = (Object[]) cls6.getMethod(str5, Class.forName((String) objArr41[0]), cls, cls).invoke(null, objArr38);
            if (context != null) {
                Object objE10 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                if (objE10 == null) {
                    int i54 = 1106 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1));
                    int offsetAfter = 18 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0);
                    char cIndexOf = (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 3187);
                    byte length = (byte) $$a.length;
                    Object[] objArr42 = new Object[1];
                    r((byte) 0, length, (byte) (length - 4), objArr42);
                    objE10 = com.assaabloy.mobilekeys.api.internal.e.a(i54, offsetAfter, cIndexOf, -319111259, false, (String) objArr42[0], null);
                }
                ((Field) objE10).set(null, objArr5);
                try {
                    Long lValueOf3 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    Object objE11 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                    if (objE11 == null) {
                        int i55 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 1105;
                        int iRed = 18 - Color.red(0);
                        char size = (char) (View.MeasureSpec.getSize(0) + 3186);
                        byte b22 = (byte) 0;
                        Object[] objArr43 = new Object[1];
                        r(b22, (byte) (b22 | 7), b22, objArr43);
                        objE11 = com.assaabloy.mobilekeys.api.internal.e.a(i55, iRed, size, -334464736, false, (String) objArr43[0], null);
                    }
                    ((Field) objE11).set(null, lValueOf3);
                } catch (Exception unused3) {
                    throw new RuntimeException();
                }
            }
        } else {
            Object objE12 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
            if (objE12 == null) {
                int keyRepeatTimeout = 1105 - (ViewConfiguration.getKeyRepeatTimeout() >> 16);
                int keyRepeatDelay2 = 18 - (ViewConfiguration.getKeyRepeatDelay() >> 16);
                char threadPriority = (char) (3186 - ((Process.getThreadPriority(0) + 20) >> 6));
                byte length2 = (byte) $$a.length;
                Object[] objArr44 = new Object[1];
                r((byte) 0, length2, (byte) (length2 - 4), objArr44);
                objE12 = com.assaabloy.mobilekeys.api.internal.e.a(keyRepeatTimeout, keyRepeatDelay2, threadPriority, -319111259, false, (String) objArr44[0], null);
            }
            Object[] objArr45 = (Object[]) ((Field) objE12).get(null);
            objArr5 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
            int i56 = ((int[]) objArr45[0])[0];
            int i57 = ((int[]) objArr45[1])[0];
            String str6 = (String) objArr45[2];
            int i58 = ~(System.identityHashCode(this) | 679565137);
            int i59 = ((((671174656 | i58) * (-196)) + 1784392864) + ((i58 | 8390481) * 196)) - 573462189;
            int i60 = (i59 << 13) ^ i59;
            int i61 = i60 ^ (i60 >>> 17);
            ((int[]) objArr5[3])[0] = i61 ^ (i61 << 5);
            objArr4 = objArr3;
        }
        int i62 = ((int[]) objArr5[1])[0];
        int i63 = ((int[]) objArr5[0])[0];
        if (i63 == i62) {
            o = (m + 111) % 128;
            objArr6 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
            int i64 = ((int[]) objArr5[3])[0];
            int i65 = ((int[]) objArr5[0])[0];
            int i66 = ((int[]) objArr5[1])[0];
            String str7 = (String) objArr5[2];
            int iIdentityHashCode3 = System.identityHashCode(this);
            int i67 = ~((-754120341) | iIdentityHashCode3);
            int i68 = ~iIdentityHashCode3;
            int i69 = i64 + 1949698244 + ((i67 | (~((-26406896) | i68))) * (-1808)) + (((~((-744493073) | iIdentityHashCode3)) | (~(i68 | (-16779628)))) * 904) + (((~(iIdentityHashCode3 | 26406895)) | 9627268 | (~(i68 | 754120340))) * 904);
            int i70 = (i69 << 13) ^ i69;
            int i71 = i70 ^ (i70 >>> 17);
            ((int[]) objArr6[3])[0] = i71 ^ (i71 << 5);
        } else {
            int[] iArr3 = new int[i63];
            int i72 = i63 - 1;
            iArr3[i72] = 1;
            Toast.makeText((Context) null, iArr3[((i63 * i72) % 2) - 1], 1).show();
            objArr6 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
            int i73 = ((int[]) objArr5[3])[0];
            int i74 = ((int[]) objArr5[0])[0];
            int i75 = ((int[]) objArr5[1])[0];
            String str8 = (String) objArr5[2];
            int iNextInt = new Random().nextInt();
            int i76 = i73 + (-870336220) + (((~((-813697703) | (~iNextInt))) | (~((-85984258) | iNextInt))) * (-272)) + (((~((-953056167) | iNextInt)) | 139358464) * (-272)) + (((~(iNextInt | 953056166)) | (-225342722)) * 272);
            int i77 = (i76 << 13) ^ i76;
            int i78 = i77 ^ (i77 >>> 17);
            ((int[]) objArr6[3])[0] = i78 ^ (i78 << 5);
        }
        Object objE13 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
        if (objE13 == null) {
            int iIndexOf4 = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 1218;
            int i79 = 20 - (Process.getElapsedCpuTime() > r3 ? 1 : (Process.getElapsedCpuTime() == r3 ? 0 : -1));
            char scrollBarSize2 = (char) (ViewConfiguration.getScrollBarSize() >> 8);
            byte b23 = (byte) 0;
            Object[] objArr46 = new Object[1];
            r(b23, (byte) (b23 | 8), b23, objArr46);
            objE13 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf4, i79, scrollBarSize2, 1663354293, false, (String) objArr46[0], null);
        }
        long j5 = ((Field) objE13).getLong(null);
        if (j5 == -1 || j5 + 1942 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            c3 = '\t';
            try {
                Object[] objArr47 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 0, 2042040501};
                Object objE14 = com.assaabloy.mobilekeys.api.internal.e.e(249143945);
                if (objE14 == null) {
                    int i80 = 1217 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                    int maximumDrawingCacheSize = 19 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                    char c11 = (char) ((SystemClock.elapsedRealtime() > r3 ? 1 : (SystemClock.elapsedRealtime() == r3 ? 0 : -1)) - 1);
                    byte b24 = (byte) 0;
                    Object[] objArr48 = new Object[1];
                    r(b24, (byte) (b24 | 7), b24, objArr48);
                    objE14 = com.assaabloy.mobilekeys.api.internal.e.a(i80, maximumDrawingCacheSize, c11, -1463968880, false, (String) objArr48[0], new Class[]{cls, cls, cls});
                }
                objArr7 = (Object[]) ((Method) objE14).invoke(null, objArr47);
                Object objE15 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
                if (objE15 == null) {
                    int iLastIndexOf = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 1218;
                    int windowTouchSlop2 = 19 - (ViewConfiguration.getWindowTouchSlop() >> 8);
                    char keyRepeatDelay3 = (char) (ViewConfiguration.getKeyRepeatDelay() >> 16);
                    byte length3 = (byte) $$a.length;
                    Object[] objArr49 = new Object[1];
                    r((byte) 0, length3, (byte) (length3 - 4), objArr49);
                    objE15 = com.assaabloy.mobilekeys.api.internal.e.a(iLastIndexOf, windowTouchSlop2, keyRepeatDelay3, 1662870441, false, (String) objArr49[0], null);
                }
                ((Field) objE15).set(null, objArr7);
                try {
                    Long lValueOf4 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    Object objE16 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
                    if (objE16 == null) {
                        int touchSlop = (ViewConfiguration.getTouchSlop() >> 8) + 1217;
                        int i81 = (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 19;
                        char keyRepeatTimeout2 = (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16);
                        byte b25 = (byte) 0;
                        Object[] objArr50 = new Object[1];
                        r(b25, (byte) (b25 | 8), b25, objArr50);
                        objE16 = com.assaabloy.mobilekeys.api.internal.e.a(touchSlop, i81, keyRepeatTimeout2, 1663354293, false, (String) objArr50[0], null);
                    }
                    ((Field) objE16).set(null, lValueOf4);
                } catch (Exception unused4) {
                    throw new RuntimeException();
                }
            } catch (Throwable th3) {
                Throwable cause2 = th3.getCause();
                if (cause2 != null) {
                    throw cause2;
                }
                throw th3;
            }
        } else {
            Object objE17 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
            if (objE17 == null) {
                int gidForName = 1216 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING);
                int iBlue = Color.blue(0) + 19;
                char bitsPerPixel = (char) (ImageFormat.getBitsPerPixel(0) + 1);
                byte length4 = (byte) $$a.length;
                c3 = '\t';
                Object[] objArr51 = new Object[1];
                r((byte) 0, length4, (byte) (length4 - 4), objArr51);
                objE17 = com.assaabloy.mobilekeys.api.internal.e.a(gidForName, iBlue, bitsPerPixel, 1662870441, false, (String) objArr51[0], null);
            } else {
                c3 = '\t';
            }
            Object[] objArr52 = (Object[]) ((Field) objE17).get(null);
            objArr7 = new Object[10];
            objArr7[4] = new int[]{i};
            objArr7[8] = new int[]{i};
            objArr7[c3] = new int[1];
            int i82 = ((int[]) objArr52[4])[0];
            int i83 = ((int[]) objArr52[8])[0];
            String str9 = (String) objArr52[c2];
            String str10 = (String) objArr52[3];
            String str11 = (String) objArr52[7];
            String str12 = (String) objArr52[1];
            String str13 = (String) objArr52[0];
            String str14 = (String) objArr52[6];
            String str15 = (String) objArr52[2];
            objArr7[c2] = str9;
            objArr7[3] = str10;
            objArr7[7] = str11;
            objArr7[1] = str12;
            objArr7[0] = str13;
            objArr7[6] = str14;
            objArr7[2] = str15;
            int startUptimeMillis = (int) Process.getStartUptimeMillis();
            int i84 = ~startUptimeMillis;
            int i85 = 1429196086 + (((~((-197148075) | i84)) | (~((-791220953) | startUptimeMillis))) * 217) + (((~(startUptimeMillis | (-197148075))) | 184553608) * 217) + (((~((-791220953) | i84)) | 197148074) * 217) + 2042040501;
            int i86 = (i85 << 13) ^ i85;
            int i87 = i86 ^ (i86 >>> 17);
            ((int[]) objArr7[c3])[0] = i87 ^ (i87 << 5);
        }
        int i88 = ((int[]) objArr7[8])[0];
        int i89 = ((int[]) objArr7[4])[0];
        if (i89 == i88) {
            m = (o + 3) % 128;
            objArr8 = new Object[10];
            objArr8[4] = new int[]{i};
            objArr8[8] = new int[]{i};
            objArr8[c3] = new int[1];
            int i90 = ((int[]) objArr7[c3])[0];
            int i91 = ((int[]) objArr7[4])[0];
            int i92 = ((int[]) objArr7[8])[0];
            String str16 = (String) objArr7[c2];
            String str17 = (String) objArr7[3];
            String str18 = (String) objArr7[7];
            String str19 = (String) objArr7[1];
            String str20 = (String) objArr7[0];
            String str21 = (String) objArr7[6];
            String str22 = (String) objArr7[2];
            objArr8[c2] = str16;
            objArr8[3] = str17;
            objArr8[7] = str18;
            objArr8[1] = str19;
            objArr8[0] = str20;
            objArr8[6] = str21;
            objArr8[2] = str22;
            int iIdentityHashCode4 = System.identityHashCode(this);
            int i93 = i90 + (((~(iIdentityHashCode4 | 537356157)) | 451012869) * 56) + 983308194 + (((~((~iIdentityHashCode4) | 451012869)) | 537356157) * 56);
            int i94 = (i93 << 13) ^ i93;
            int i95 = i94 ^ (i94 >>> 17);
            ((int[]) objArr8[c3])[0] = i95 ^ (i95 << 5);
        } else {
            ArrayList arrayList = new ArrayList();
            arrayList.add((String) objArr7[c2]);
            arrayList.add((String) objArr7[3]);
            arrayList.add((String) objArr7[7]);
            arrayList.add((String) objArr7[1]);
            arrayList.add((String) objArr7[0]);
            arrayList.add((String) objArr7[6]);
            arrayList.add((String) objArr7[2]);
            Toast.makeText((Context) null, i89 / (((i89 - 1) * i89) % 2), 0).show();
            objArr8 = new Object[10];
            objArr8[4] = new int[]{i};
            objArr8[8] = new int[]{i};
            objArr8[c3] = new int[1];
            int i96 = ((int[]) objArr7[c3])[0];
            int i97 = ((int[]) objArr7[4])[0];
            int i98 = ((int[]) objArr7[8])[0];
            String str23 = (String) objArr7[c2];
            String str24 = (String) objArr7[3];
            String str25 = (String) objArr7[7];
            String str26 = (String) objArr7[1];
            String str27 = (String) objArr7[0];
            String str28 = (String) objArr7[6];
            String str29 = (String) objArr7[2];
            objArr8[c2] = str23;
            objArr8[3] = str24;
            objArr8[7] = str25;
            objArr8[1] = str26;
            objArr8[0] = str27;
            objArr8[6] = str28;
            objArr8[2] = str29;
            int iIdentityHashCode5 = System.identityHashCode(this);
            int i99 = i96 + ((((-476897194) + (((~iIdentityHashCode5) | 990904451) * 1324)) + (((~(iIdentityHashCode5 | (-15645973))) | (~(1004014999 | iIdentityHashCode5))) * (-1324))) - 527201624);
            int i100 = (i99 << 13) ^ i99;
            int i101 = i100 ^ (i100 >>> 17);
            ((int[]) objArr8[c3])[0] = i101 ^ (i101 << 5);
        }
        Object objE18 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
        if (objE18 == null) {
            int tapTimeout2 = 1293 - (ViewConfiguration.getTapTimeout() >> 16);
            int scrollBarFadeDuration = 19 - (ViewConfiguration.getScrollBarFadeDuration() >> 16);
            char c12 = (char) ((ViewConfiguration.getZoomControlsTimeout() > r3 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == r3 ? 0 : -1)) - 1);
            byte length5 = (byte) $$a.length;
            Object[] objArr53 = new Object[1];
            r((byte) 0, length5, (byte) (length5 - 4), objArr53);
            objE18 = com.assaabloy.mobilekeys.api.internal.e.a(tapTimeout2, scrollBarFadeDuration, c12, 844058451, false, (String) objArr53[0], null);
        }
        long j10 = ((Field) objE18).getLong(null);
        if (j10 == -1 || j10 + 1908 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            Object[] objArr54 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 1960135416};
            Object objE19 = com.assaabloy.mobilekeys.api.internal.e.e(1971195958);
            if (objE19 == null) {
                int iResolveSize2 = 1293 - View.resolveSize(0, 0);
                int edgeSlop2 = (ViewConfiguration.getEdgeSlop() >> 16) + 19;
                char doubleTapTimeout = (char) (ViewConfiguration.getDoubleTapTimeout() >> 16);
                byte b26 = (byte) 0;
                Object[] objArr55 = new Object[1];
                r(b26, (byte) (b26 | 7), b26, objArr55);
                objE19 = com.assaabloy.mobilekeys.api.internal.e.a(iResolveSize2, edgeSlop2, doubleTapTimeout, -753260241, false, (String) objArr55[0], new Class[]{cls, cls});
            }
            objArr9 = (Object[]) ((Method) objE19).invoke(null, objArr54);
            Object objE20 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
            if (objE20 == null) {
                int windowTouchSlop3 = 1293 - (ViewConfiguration.getWindowTouchSlop() >> 8);
                int i102 = (SystemClock.elapsedRealtime() > r3 ? 1 : (SystemClock.elapsedRealtime() == r3 ? 0 : -1)) + 18;
                char keyRepeatDelay4 = (char) (ViewConfiguration.getKeyRepeatDelay() >> 16);
                byte b27 = (byte) 0;
                Object[] objArr56 = new Object[1];
                r(b27, (byte) (b27 | 8), b27, objArr56);
                objE20 = com.assaabloy.mobilekeys.api.internal.e.a(windowTouchSlop3, i102, keyRepeatDelay4, 899096927, false, (String) objArr56[0], null);
            }
            ((Field) objE20).set(null, objArr9);
            try {
                Long lValueOf5 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                Object objE21 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
                if (objE21 == null) {
                    int i103 = (ExpandableListView.getPackedPositionForGroup(0) > r3 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == r3 ? 0 : -1)) + 1293;
                    int iIndexOf5 = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 20;
                    char gidForName2 = (char) (Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 1);
                    byte length6 = (byte) $$a.length;
                    Object[] objArr57 = new Object[1];
                    r((byte) 0, length6, (byte) (length6 - 4), objArr57);
                    objE21 = com.assaabloy.mobilekeys.api.internal.e.a(i103, iIndexOf5, gidForName2, 844058451, false, (String) objArr57[0], null);
                }
                ((Field) objE21).set(null, lValueOf5);
            } catch (Exception unused5) {
                throw new RuntimeException();
            }
        } else {
            o = (m + 7) % 128;
            Object objE22 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
            if (objE22 == null) {
                int i104 = (ExpandableListView.getPackedPositionForChild(0, 0) > r3 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == r3 ? 0 : -1)) + 1294;
                int jumpTapTimeout = 19 - (ViewConfiguration.getJumpTapTimeout() >> 16);
                char cResolveSizeAndState = (char) View.resolveSizeAndState(0, 0, 0);
                byte b28 = (byte) 0;
                Object[] objArr58 = new Object[1];
                r(b28, (byte) (b28 | 8), b28, objArr58);
                objE22 = com.assaabloy.mobilekeys.api.internal.e.a(i104, jumpTapTimeout, cResolveSizeAndState, 899096927, false, (String) objArr58[0], null);
            }
            Object[] objArr59 = (Object[]) ((Field) objE22).get(null);
            objArr9 = new Object[]{new int[]{i}, new int[]{i}, new int[1]};
            int i105 = ((int[]) objArr59[0])[0];
            int i106 = ((int[]) objArr59[1])[0];
            int iIdentityHashCode6 = System.identityHashCode(this);
            int i107 = ~iIdentityHashCode6;
            int i108 = ((((~(139520111 | i107)) | (~(iIdentityHashCode6 | 723039452))) * 959) - 1150545953) + (((~(iIdentityHashCode6 | 139520111)) | (~(i107 | 723039452))) * 959) + 1960135416;
            int i109 = (i108 << 13) ^ i108;
            int i110 = i109 ^ (i109 >>> 17);
            ((int[]) objArr9[2])[0] = i110 ^ (i110 << 5);
        }
        Object obj = objArr9[1];
        int i111 = ((int[]) obj)[0];
        Object obj2 = objArr9[0];
        int i112 = ((int[]) obj2)[0];
        if (i112 != i111) {
            throw new RuntimeException(String.valueOf(i112));
        }
        Object[] objArr60 = {new int[1], new int[1], new int[1]};
        int i113 = ((int[]) objArr9[2])[0];
        int i114 = ((int[]) obj2)[0];
        int i115 = ((int[]) obj)[0];
        ((int[]) objArr60[0])[0] = i114;
        ((int[]) objArr60[1])[0] = i115;
        int iNextInt2 = new Random().nextInt(625874199);
        int i116 = ~iNextInt2;
        int i117 = i113 + (-311353808) + (((~((-403030010) | i116)) | (~((-180489332) | i116))) * (-867)) + (((~((-403030010) | iNextInt2)) | 134220913 | (~((-180489332) | iNextInt2))) * (-1734)) + (((~(iNextInt2 | (-46268419))) | (~(i116 | (-134220914))) | (~((-268809097) | iNextInt2))) * 867);
        int i118 = (i117 << 13) ^ i117;
        int i119 = i118 ^ (i118 >>> 17);
        ((int[]) objArr60[2])[0] = i119 ^ (i119 << 5);
        byte[] bArrE = e(bArr);
        SHA256Digest sHA256Digest = new SHA256Digest();
        int i120 = ((int[]) objArr25[3])[0];
        int i121 = i120 * i120;
        int i122 = -(644856611 * i120);
        int i123 = ((i121 | i122) << 1) - (i121 ^ i122);
        int i124 = -(i120 * 775499755);
        int i125 = (((i123 | i124) << 1) - (i124 ^ i123)) - 1567838927;
        int i126 = ((i125 >> 18) - 32767) / 16384;
        int i127 = (i126 ^ 1) + ((i126 & 1) << 1);
        int i128 = (i125 & i127) + (i127 | i125);
        int i129 = i125 >> 25;
        int i130 = (((i129 | (-255)) << 1) - (i129 ^ (-255))) / 128;
        int i131 = (-(i128 ^ ((i130 & 1) + (i130 | 1)))) + 4;
        int i132 = i131 >> 18;
        int i133 = ((i132 & (-32767)) + (i132 | (-32767))) / 16384;
        int i134 = (i133 & 1) + (i133 | 1);
        int i135 = 6222240 / ((i131 & (-((i134 ^ 1) + ((i134 & 1) << 1)))) * 1740);
        int i136 = ((int[]) objArr4[3])[0];
        int i137 = i136 * i136;
        int i138 = -(1385727330 * i136);
        int i139 = (i137 & i138) + (i137 | i138);
        int i140 = -(i136 * (-456456044));
        int i141 = ((i139 | i140) << 1) - (i140 ^ i139);
        int i142 = (i141 & (-1279313383)) + ((-1279313383) | i141);
        int i143 = (((i142 >> 27) - 63) / 32) + 1;
        int i144 = ((i142 | i143) << 1) - (i143 ^ i142);
        int i145 = i142 >> 28;
        int i146 = (((i145 | (-31)) << 1) - (i145 ^ (-31))) / 16;
        int i147 = -(((i146 ^ 1) + ((i146 & 1) << 1)) ^ i144);
        int i148 = (i147 & 9) + (i147 | 9);
        int i149 = i148 >> 25;
        int i150 = i135 + (859365 / (((-((((i149 ^ (-255)) + ((i149 & (-255)) << 1)) / 128) + 2)) & i148) * 169));
        int i151 = ((int[]) objArr8[c3])[0];
        int i152 = ((i151 * i151) - (~(-(1455137250 * i151)))) - 1;
        int i153 = -(i151 * 786085314);
        int i154 = (i152 & i153) + (i153 | i152);
        int i155 = (i154 ^ (-829671356)) + (((-829671356) & i154) << 1);
        int i156 = ((i155 >> 27) - 63) / 32;
        int i157 = ((i156 | 1) << 1) - (i156 ^ 1);
        int i158 = ((i155 | i157) << 1) - (i157 ^ i155);
        int i159 = ((i155 >> 22) - 2047) / 1024;
        int i160 = -(i158 ^ (((i159 | 1) << 1) - (i159 ^ 1)));
        int i161 = (i160 ^ 6) + ((i160 & 6) << 1);
        int i162 = i161 >> 18;
        int i163 = (((i162 | (-32767)) << 1) - (i162 ^ (-32767))) / 16384;
        int i164 = ((i163 | 1) << 1) - (i163 ^ 1);
        sHA256Digest.update(bArrE, i150 + ((-8613936) / (((-((i164 ^ 1) + ((i164 & 1) << 1))) & i161) * 984)), bArrE.length);
        byte[] bArr6 = e;
        int i165 = ((int[]) objArr60[2])[0];
        int i166 = i165 * i165;
        int i167 = -(710469733 * i165);
        int i168 = ((i166 | i167) << 1) - (i166 ^ i167);
        int i169 = -(i165 * (-1097016485));
        int i170 = (i168 & i169) + (i169 | i168);
        int i171 = ((i170 | 281773056) << 1) - (281773056 ^ i170);
        int i172 = (((i171 >> 26) + SignalFilter.MIN_RSSI) / 64) + 1;
        int i173 = (i171 ^ i172) + ((i172 & i171) << 1);
        int i174 = ((i171 >> 28) - 31) / 16;
        int i175 = (-(i173 ^ ((i174 ^ 1) + ((i174 & 1) << 1)))) + 6;
        int i176 = i175 >> 24;
        int i177 = ((i176 & (-511)) + (i176 | (-511))) / MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
        int i178 = ((i177 | 1) << 1) - (i177 ^ 1);
        sHA256Digest.update(bArr6, 0 / ((i175 & (-((i178 ^ 1) + ((i178 & 1) << 1)))) * 632), bArr6.length);
        byte[] bArr7 = new byte[sHA256Digest.getDigestSize()];
        sHA256Digest.doFinal(bArr7, 0);
        EncryptionAlgorithm encryptionAlgorithm = EncryptionAlgorithm.AES_128;
        SymmetricKeyBc symmetricKeyBc = new SymmetricKeyBc(encryptionAlgorithm, Arrays.copyOf(bArr7, encryptionAlgorithm.keySize()));
        HashMap map = new HashMap();
        int length7 = bArr3.length;
        int i179 = ((int[]) objArr6[3])[0];
        int i180 = i179 * i179;
        int i181 = -(904257686 * i179);
        int i182 = (i180 & i181) + (i180 | i181);
        int i183 = -(i179 * 1435286612);
        int i184 = (i182 & i183) + (i183 | i182);
        int i185 = (i184 & (-1893367431)) + ((-1893367431) | i184);
        int i186 = i185 >> 21;
        int i187 = (((i186 ^ (-4095)) + ((i186 & (-4095)) << 1)) / RecyclerView.n.FLAG_MOVED) + 1;
        int i188 = (i185 & i187) + (i187 | i185);
        int i189 = ((i185 >> 23) - 1023) / 512;
        int i190 = (-(i188 ^ (((i189 | 1) << 1) - (i189 ^ 1)))) + 6;
        int i191 = i190 >> 22;
        int i192 = ((i191 ^ (-2047)) + ((i191 & (-2047)) << 1)) / 1024;
        for (int i193 = 0 / ((i190 & (-(((i192 & 1) + (i192 | 1)) + 1))) * 188); i193 < length7; i193++) {
            byte b29 = bArr3[i193];
            map.put(Byte.valueOf(b29), symmetricKeyBc.deriveNIST_800_108(new FluentOutputStream().write(d).write(b29).write((byte) 0).write(b).toByteArray(), 1, bArr2));
        }
        return map;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x090c  */
    /* JADX WARN: Code duplicated, block: B:108:0x095c  */
    /* JADX WARN: Code duplicated, block: B:110:0x09d1  */
    /* JADX WARN: Code duplicated, block: B:119:0x0ade  */
    /* JADX WARN: Code duplicated, block: B:121:0x0b1c  */
    /* JADX WARN: Code duplicated, block: B:123:0x0b20  */
    /* JADX WARN: Code duplicated, block: B:126:0x0b32  */
    /* JADX WARN: Code duplicated, block: B:127:0x0b34  */
    /* JADX WARN: Code duplicated, block: B:131:0x0bcd  */
    /* JADX WARN: Code duplicated, block: B:133:0x0bde  */
    /* JADX WARN: Code duplicated, block: B:138:0x0c3f  */
    /* JADX WARN: Code duplicated, block: B:144:0x0c92  */
    /* JADX WARN: Code duplicated, block: B:145:0x0d00  */
    /* JADX WARN: Code duplicated, block: B:148:0x0d86  */
    /* JADX WARN: Code duplicated, block: B:157:0x0eb8  */
    /* JADX WARN: Code duplicated, block: B:160:0x0ef4 A[Catch: all -> 0x1110, TryCatch #0 {all -> 0x1110, blocks: (B:158:0x0ed4, B:160:0x0ef4, B:161:0x0f2e, B:16:0x01c4, B:18:0x01db, B:20:0x0216), top: B:197:0x01c4 }] */
    /* JADX WARN: Code duplicated, block: B:164:0x0f40  */
    /* JADX WARN: Code duplicated, block: B:169:0x0fa1  */
    /* JADX WARN: Code duplicated, block: B:173:0x0ff6  */
    /* JADX WARN: Code duplicated, block: B:175:0x1094  */
    /* JADX WARN: Code duplicated, block: B:179:0x10e0  */
    /* JADX WARN: Code duplicated, block: B:183:0x10fe  */
    /* JADX WARN: Code duplicated, block: B:61:0x054e  */
    /* JADX WARN: Code duplicated, block: B:62:0x0550  */
    /* JADX WARN: Code duplicated, block: B:79:0x06a4  */
    /* JADX WARN: Code duplicated, block: B:81:0x070e  */
    /* JADX WARN: Code duplicated, block: B:84:0x074e  */
    /* JADX WARN: Code duplicated, block: B:95:0x083a  */
    /* JADX WARN: Code duplicated, block: B:99:0x08b2  */
    @Override // com.assaabloy.seos.access.crypto.EccPrivateKey
    public byte[] getBytes() throws Throwable {
        Object[] objArr;
        int i;
        int i2;
        char c2;
        Context applicationContext;
        int iIntValue;
        char c3;
        Object[] objArr2;
        Object objE;
        long j2;
        Object[] objArr3;
        Object objE2;
        Object objE3;
        int i3;
        int i4;
        Object objE4;
        long j3;
        Context applicationContext2;
        Object[] objArr4;
        Object objE5;
        Object objE6;
        int i5;
        int i10;
        int i11;
        Object objE7;
        long j4;
        Object objE8;
        Object objE9;
        Object objE10;
        Object[] objArr5;
        int i12;
        int i13;
        int i14;
        char c4;
        o = (m + 23) % 128;
        Object[] objArr6 = new Object[1];
        p("戈维寫㓂ᇊ\uf2bf쾿꣢薞暑䌹屋㥴ᩍ\uf757퀱괴踉欓䐏\u20f6㷭", (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 7411, objArr6);
        String strIntern = ((String) objArr6[0]).intern();
        Object[] objArr7 = new Object[1];
        q("油紶鮩嚗诬鞙ꃽꜜ摶ؒ抄뗺熈쀯曇埿", 15 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), objArr7);
        String strIntern2 = ((String) objArr7[0]).intern();
        Object[] objArr8 = new Object[1];
        q("唣崙\ue4d7잯䠛拄楨\ued70䣇냨\uf7e1⺵낛ﻒ\uf39f짓", (ViewConfiguration.getTouchSlop() >> 8) + 16, objArr8);
        String strIntern3 = ((String) objArr8[0]).intern();
        Object[] objArr9 = new Object[1];
        q("㈂ꅥꤦ\ue70aᡒ텄地䩧\udee0\u0a4a幺㎆뚍ԙ췞\ua638", 16 - (ViewConfiguration.getTapTimeout() >> 16), objArr9);
        String strIntern4 = ((String) objArr9[0]).intern();
        Object objE11 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
        if (objE11 == null) {
            int iArgb = Color.argb(0, 0, 0, 0) + 1293;
            int offsetBefore = TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 19;
            char cIndexOf = (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0);
            byte length = (byte) $$a.length;
            Object[] objArr10 = new Object[1];
            r((byte) 0, length, (byte) (length - 4), objArr10);
            objE11 = com.assaabloy.mobilekeys.api.internal.e.a(iArgb, offsetBefore, cIndexOf, 844058451, false, (String) objArr10[0], null);
        }
        long j5 = ((Field) objE11).getLong(null);
        Class cls = Integer.TYPE;
        int i15 = 3;
        int i16 = 2;
        if (j5 == -1 || j5 + 1933 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            try {
                Object[] objArr11 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 1554342684};
                Object objE12 = com.assaabloy.mobilekeys.api.internal.e.e(1971195958);
                if (objE12 == null) {
                    int trimmedLength = 1293 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING);
                    int size = 19 - View.MeasureSpec.getSize(0);
                    char c5 = (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                    byte b2 = (byte) 0;
                    Object[] objArr12 = new Object[1];
                    r(b2, (byte) (b2 | 7), b2, objArr12);
                    objE12 = com.assaabloy.mobilekeys.api.internal.e.a(trimmedLength, size, c5, -753260241, false, (String) objArr12[0], new Class[]{cls, cls});
                }
                objArr = (Object[]) ((Method) objE12).invoke(null, objArr11);
                Object objE13 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
                if (objE13 == null) {
                    int i17 = 1293 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0 ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0 ? 0 : -1));
                    int i18 = 20 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1));
                    char gidForName = (char) (Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 1);
                    byte b3 = (byte) 0;
                    Object[] objArr13 = new Object[1];
                    r(b3, (byte) (b3 | 8), b3, objArr13);
                    objE13 = com.assaabloy.mobilekeys.api.internal.e.a(i17, i18, gidForName, 899096927, false, (String) objArr13[0], null);
                }
                ((Field) objE13).set(null, objArr);
                try {
                    Long lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    Object objE14 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
                    if (objE14 == null) {
                        int jumpTapTimeout = 1293 - (ViewConfiguration.getJumpTapTimeout() >> 16);
                        int pressedStateDuration = (ViewConfiguration.getPressedStateDuration() >> 16) + 19;
                        char cCombineMeasuredStates = (char) View.combineMeasuredStates(0, 0);
                        byte length2 = (byte) $$a.length;
                        Object[] objArr14 = new Object[1];
                        r((byte) 0, length2, (byte) (length2 - 4), objArr14);
                        objE14 = com.assaabloy.mobilekeys.api.internal.e.a(jumpTapTimeout, pressedStateDuration, cCombineMeasuredStates, 844058451, false, (String) objArr14[0], null);
                    }
                    ((Field) objE14).set(null, lValueOf);
                } catch (Exception unused) {
                    throw new RuntimeException();
                }
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th2;
            }
        } else {
            Object objE15 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
            if (objE15 == null) {
                int iMyTid = 1293 - (Process.myTid() >> 22);
                int iNormalizeMetaState = KeyEvent.normalizeMetaState(0) + 19;
                char mirror = (char) ('0' - AndroidCharacter.getMirror('0'));
                byte b4 = (byte) 0;
                c4 = 0;
                Object[] objArr15 = new Object[1];
                r(b4, (byte) (b4 | 8), b4, objArr15);
                objE15 = com.assaabloy.mobilekeys.api.internal.e.a(iMyTid, iNormalizeMetaState, mirror, 899096927, false, (String) objArr15[0], null);
            } else {
                c4 = 0;
            }
            Object[] objArr16 = (Object[]) ((Field) objE15).get(null);
            objArr = new Object[3];
            int[] iArr = new int[1];
            objArr[c4] = iArr;
            int[] iArr2 = new int[1];
            objArr[1] = iArr2;
            objArr[2] = new int[1];
            int i19 = ((int[]) objArr16[c4])[c4];
            int i20 = ((int[]) objArr16[1])[c4];
            iArr[c4] = i19;
            iArr2[c4] = i20;
            int iIdentityHashCode = System.identityHashCode(this);
            int i21 = ~iIdentityHashCode;
            int i22 = ~((-1045710942) | i21);
            int i23 = ~(462191600 | iIdentityHashCode);
            int i24 = 67347928 + ((i22 | i23) * 1150) + ((i23 | (~((-462191601) | i21))) * (-575)) + (((~((-1045710942) | iIdentityHashCode)) | (~(i21 | 1045710941))) * 575) + 1554342684;
            int i25 = i24 ^ (i24 << 13);
            int i26 = i25 ^ (i25 >>> 17);
            ((int[]) objArr[2])[c4] = i26 ^ (i26 << 5);
            i16 = 2;
            i15 = 3;
        }
        Object obj = objArr[1];
        int i27 = ((int[]) obj)[0];
        Object obj2 = objArr[0];
        int i28 = ((int[]) obj2)[0];
        if (i28 == i27) {
            Object[] objArr17 = {new int[1], new int[1], new int[1]};
            int i29 = ((int[]) objArr[i16])[0];
            int i30 = ((int[]) obj2)[0];
            int i31 = ((int[]) obj)[0];
            ((int[]) objArr17[0])[0] = i30;
            ((int[]) objArr17[1])[0] = i31;
            int id = (int) Thread.currentThread().getId();
            int i32 = ~id;
            int i33 = (-238830948) + (((~((-83890194) | i32)) | (~(365304921 | id))) * 520);
            int i34 = ~((-365304922) | i32);
            int i35 = ~(id | 218214419);
            int i36 = i29 + i33 + ((i34 | i35) * (-1040)) + ((i35 | (~(i32 | (-218214420))) | 281414728) * 520);
            int i37 = (i36 << 13) ^ i36;
            int i38 = i37 ^ (i37 >>> 17);
            ((int[]) objArr17[i16])[0] = i38 ^ (i38 << 5);
            i = 0;
        } else {
            int[] iArr3 = new int[i28];
            int i39 = i28 - 1;
            iArr3[i39] = 1;
            Toast.makeText((Context) null, iArr3[((i28 * i39) % 2) - 1], 1).show();
            Object[] objArr18 = {new int[1], new int[1], new int[1]};
            int i40 = ((int[]) objArr[i16])[0];
            int i41 = ((int[]) objArr[0])[0];
            int i42 = ((int[]) objArr[1])[0];
            ((int[]) objArr18[0])[0] = i41;
            ((int[]) objArr18[1])[0] = i42;
            int iIdentityHashCode2 = System.identityHashCode(this);
            int i43 = ~iIdentityHashCode2;
            int i44 = ~(585667090 | i43);
            int i45 = i40 + (-1328819028) + (((-585684920) | i44) * (-712)) + (((~(iIdentityHashCode2 | (-17830))) | (~(i43 | 585684919))) * (-712)) + ((2147749 | i44) * 712);
            int i46 = i45 ^ (i45 << 13);
            int i47 = i46 ^ (i46 >>> 17);
            i = 0;
            ((int[]) objArr18[i16])[0] = i47 ^ (i47 << 5);
        }
        Object objE16 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
        if (objE16 == null) {
            int iIndexOf = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i) + 1105;
            int iNormalizeMetaState2 = 18 - KeyEvent.normalizeMetaState(i);
            char c10 = (char) (3187 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)));
            byte b5 = (byte) i;
            Object[] objArr19 = new Object[1];
            r(b5, (byte) (b5 | 8), b5, objArr19);
            objE16 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf, iNormalizeMetaState2, c10, -335408735, false, (String) objArr19[i], null);
        }
        long j10 = ((Field) objE16).getLong(null);
        try {
            if (j10 != -1) {
                m = (o + 17) % 128;
                i2 = -1145273192;
                if (j10 + 1960 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                    Object objE17 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                    if (objE17 == null) {
                        int threadPriority = ((Process.getThreadPriority(0) + 20) >> 6) + 1105;
                        int iBlue = 18 - Color.blue(0);
                        char cLastIndexOf = (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 3187);
                        byte b10 = (byte) 0;
                        byte b11 = (byte) (b10 + 5);
                        c2 = 190;
                        Object[] objArr20 = new Object[1];
                        r(b10, b11, (byte) (b11 - 5), objArr20);
                        objE17 = com.assaabloy.mobilekeys.api.internal.e.a(threadPriority, iBlue, cLastIndexOf, -319531486, false, (String) objArr20[0], null);
                    } else {
                        c2 = 190;
                    }
                    Object[] objArr21 = (Object[]) ((Field) objE17).get(null);
                    objArr2 = new Object[4];
                    objArr2[0] = new int[]{i};
                    objArr2[1] = new int[]{i};
                    objArr2[i15] = new int[1];
                    int i48 = ((int[]) objArr21[0])[0];
                    int i49 = ((int[]) objArr21[1])[0];
                    objArr2[i16] = (String) objArr21[i16];
                    int i50 = (int) Runtime.getRuntime().totalMemory();
                    int i51 = (((((~((-273209753) | i50)) | 190837908) * 262) - 2098321020) + (((~((~i50) | (-273209753))) | 190837908) * 262)) - 1145273192;
                    int i52 = (i51 << 13) ^ i51;
                    int i53 = i52 ^ (i52 >>> 17);
                    ((int[]) objArr2[i15])[0] = i53 ^ (i53 << 5);
                    c3 = 6;
                }
                if (((int[]) objArr2[0])[0] == ((int[]) objArr2[1])[0]) {
                    throw null;
                }
                m = (o + 3) % 128;
                Object[] objArr22 = new Object[4];
                objArr22[0] = new int[]{i};
                objArr22[1] = new int[]{i};
                objArr22[i15] = new int[1];
                int i54 = ((int[]) objArr2[i15])[0];
                int i55 = ((int[]) objArr2[0])[0];
                int i56 = ((int[]) objArr2[1])[0];
                objArr22[i16] = (String) objArr2[i16];
                int i57 = ~(System.identityHashCode(this) | 235575550);
                int i58 = i54 + (((34246744 | i57) * (-196)) - 1955599636) + ((i57 | 201328806) * 196);
                int i59 = (i58 << 13) ^ i58;
                int i60 = i59 ^ (i59 >>> 17);
                ((int[]) objArr22[i15])[0] = i60 ^ (i60 << 5);
                objE = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                if (objE == null) {
                    int tapTimeout = (ViewConfiguration.getTapTimeout() >> 16) + 1105;
                    int iNormalizeMetaState3 = KeyEvent.normalizeMetaState(0) + 18;
                    char touchSlop = (char) (3186 - (ViewConfiguration.getTouchSlop() >> 8));
                    byte b12 = (byte) 0;
                    Object[] objArr23 = new Object[1];
                    r(b12, (byte) (b12 | 6), b12, objArr23);
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(tapTimeout, iNormalizeMetaState3, touchSlop, -320442717, false, (String) objArr23[0], null);
                }
                j2 = ((Field) objE).getLong(null);
                if (j2 != -1) {
                    i14 = o + 11;
                    m = i14 % 128;
                    if (i14 % 2 != 0 ? j2 + 2041 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue() : j2 + 2041 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, new Class[1]).invoke(null, null)).longValue()) {
                        int iIntValue2 = ((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue();
                        Object[] objArr24 = new Object[i16];
                        objArr24[1] = 529995786;
                        objArr24[0] = Integer.valueOf(iIntValue2);
                        byte[] bArr = $$d;
                        Object[] objArr25 = new Object[1];
                        s((byte) 45, (byte) (-bArr[22]), (short) 181, objArr25);
                        Class<?> cls2 = Class.forName((String) objArr25[0]);
                        byte b13 = bArr[c2];
                        Object[] objArr26 = new Object[1];
                        s(b13, (byte) (b13 + 4), (short) 322, objArr26);
                        objArr3 = (Object[]) cls2.getMethod((String) objArr26[0], cls, cls).invoke(null, objArr24);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                        if (objE2 == null) {
                            int iIndexOf2 = 1105 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING);
                            int iResolveOpacity = 18 - Drawable.resolveOpacity(0, 0);
                            char keyRepeatDelay = (char) ((ViewConfiguration.getKeyRepeatDelay() >> 16) + 3186);
                            byte b14 = (byte) 0;
                            byte b15 = b14;
                            Object[] objArr27 = new Object[1];
                            r(b14, b15, b15, objArr27);
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf2, iResolveOpacity, keyRepeatDelay, -323822119, false, (String) objArr27[0], null);
                        }
                        ((Field) objE2).set(null, objArr3);
                        try {
                            Long lValueOf2 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                            if (objE3 == null) {
                                int i61 = 1106 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                                int defaultSize = View.getDefaultSize(0, 0) + 18;
                                char jumpTapTimeout2 = (char) (3186 - (ViewConfiguration.getJumpTapTimeout() >> 16));
                                byte b16 = (byte) 0;
                                Object[] objArr28 = new Object[1];
                                r(b16, (byte) (b16 | 6), b16, objArr28);
                                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(i61, defaultSize, jumpTapTimeout2, -320442717, false, (String) objArr28[0], null);
                            }
                            ((Field) objE3).set(null, lValueOf2);
                        } catch (Exception unused2) {
                            throw new RuntimeException();
                        }
                    } else {
                        Object objE18 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                        if (objE18 == null) {
                            int i62 = 1105 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                            int mode = View.MeasureSpec.getMode(0) + 18;
                            char cIndexOf2 = (char) (TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 3186);
                            byte b17 = (byte) 0;
                            byte b18 = b17;
                            Object[] objArr29 = new Object[1];
                            r(b17, b18, b18, objArr29);
                            objE18 = com.assaabloy.mobilekeys.api.internal.e.a(i62, mode, cIndexOf2, -323822119, false, (String) objArr29[0], null);
                        }
                        Object[] objArr30 = (Object[]) ((Field) objE18).get(null);
                        objArr3 = new Object[4];
                        objArr3[0] = new int[]{i};
                        objArr3[1] = new int[]{i};
                        objArr3[i15] = new int[1];
                        int i63 = ((int[]) objArr30[0])[0];
                        int i64 = ((int[]) objArr30[1])[0];
                        objArr3[i16] = (String) objArr30[i16];
                        int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
                        int i65 = (((-519726100) + (((~((-678072448) | iFreeMemory)) | (-49640998)) * (-948))) + ((~((~iFreeMemory) | (-6295590))) * (-948))) - 659306738;
                        int i66 = (i65 << 13) ^ i65;
                        int i67 = i66 ^ (i66 >>> 17);
                        ((int[]) objArr3[i15])[0] = i67 ^ (i67 << 5);
                    }
                } else {
                    int iIntValue3 = ((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue();
                    Object[] objArr210 = new Object[i16];
                    objArr210[1] = 529995786;
                    objArr210[0] = Integer.valueOf(iIntValue3);
                    byte[] bArr2 = $$d;
                    Object[] objArr211 = new Object[1];
                    s((byte) 45, (byte) (-bArr2[22]), (short) 181, objArr211);
                    Class<?> cls3 = Class.forName((String) objArr211[0]);
                    byte b19 = bArr2[c2];
                    Object[] objArr212 = new Object[1];
                    s(b19, (byte) (b19 + 4), (short) 322, objArr212);
                    objArr3 = (Object[]) cls3.getMethod((String) objArr212[0], cls, cls).invoke(null, objArr210);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                    if (objE2 == null) {
                        int iIndexOf3 = 1105 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING);
                        int iResolveOpacity2 = 18 - Drawable.resolveOpacity(0, 0);
                        char keyRepeatDelay2 = (char) ((ViewConfiguration.getKeyRepeatDelay() >> 16) + 3186);
                        byte b110 = (byte) 0;
                        byte b111 = b110;
                        Object[] objArr213 = new Object[1];
                        r(b110, b111, b111, objArr213);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf3, iResolveOpacity2, keyRepeatDelay2, -323822119, false, (String) objArr213[0], null);
                    }
                    ((Field) objE2).set(null, objArr3);
                    Long lValueOf3 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                    if (objE3 == null) {
                        int i68 = 1106 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                        int defaultSize2 = View.getDefaultSize(0, 0) + 18;
                        char jumpTapTimeout3 = (char) (3186 - (ViewConfiguration.getJumpTapTimeout() >> 16));
                        byte b112 = (byte) 0;
                        Object[] objArr214 = new Object[1];
                        r(b112, (byte) (b112 | 6), b112, objArr214);
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(i68, defaultSize2, jumpTapTimeout3, -320442717, false, (String) objArr214[0], null);
                    }
                    ((Field) objE3).set(null, lValueOf3);
                }
                i3 = ((int[]) objArr3[1])[0];
                i4 = ((int[]) objArr3[0])[0];
                if (i4 == i3) {
                    new ArrayList().add((String) objArr3[2]);
                    throw new RuntimeException(String.valueOf(i4));
                }
                Object[] objArr31 = new Object[4];
                objArr31[0] = new int[]{i};
                objArr31[1] = new int[]{i};
                objArr31[i15] = new int[1];
                int i69 = ((int[]) objArr3[i15])[0];
                int i70 = ((int[]) objArr3[0])[0];
                int i71 = ((int[]) objArr3[1])[0];
                objArr31[2] = (String) objArr3[2];
                int iIdentityHashCode3 = System.identityHashCode(this);
                int i72 = ~iIdentityHashCode3;
                int i73 = i69 + 686839584 + ((iIdentityHashCode3 | 549451845) * 140) + (((~(549451845 | i72)) | 167773722) * (-280)) + (((~(iIdentityHashCode3 | (-167773723))) | (~(178261599 | i72)) | 538963968) * 140);
                int i74 = (i73 << 13) ^ i73;
                int i75 = i74 ^ (i74 >>> 17);
                ((int[]) objArr31[i15])[0] = i75 ^ (i75 << 5);
                objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                if (objE4 == null) {
                    int i76 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1105;
                    int i77 = 19 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1));
                    char cRed = (char) (Color.red(0) + 3186);
                    byte b20 = (byte) 0;
                    Object[] objArr32 = new Object[1];
                    r(b20, (byte) (b20 | 7), b20, objArr32);
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(i76, i77, cRed, -334464736, false, (String) objArr32[0], null);
                }
                j3 = ((Field) objE4).getLong(null);
                if (j3 != -1 || j3 + 1911 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                    Object[] objArr33 = new Object[1];
                    q("楨\ued70業\uddbaꧤ\uaad1逫儬鮩嚗쥾㪋\u009eૢᡒ텄ꭃ쌬地䩧䏌\ue2b0\uf625ꔆꎞꀙ", View.resolveSize(0, 0) + 26, objArr33);
                    Class<?> cls4 = Class.forName(((String) objArr33[0]).intern());
                    Object[] objArr34 = new Object[1];
                    p("戊ᮏ鄽ຢ葀㷘뭯ㄭ꺁\u2432\uddbb孑탮乿쐗綝זּ烄", 31123 - Color.alpha(0), objArr34);
                    applicationContext2 = (Context) cls4.getMethod(((String) objArr34[0]).intern(), null).invoke(null, null);
                    if (applicationContext2 != null) {
                        if (applicationContext2 instanceof ContextWrapper) {
                            m = (o + 115) % 128;
                            if (((ContextWrapper) applicationContext2).getBaseContext() != null) {
                                applicationContext2 = applicationContext2.getApplicationContext();
                            } else {
                                applicationContext2 = null;
                            }
                        } else {
                            applicationContext2 = applicationContext2.getApplicationContext();
                        }
                    }
                    int iIntValue4 = ((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue();
                    Object[] objArr35 = new Object[i15];
                    objArr35[2] = 1850214753;
                    objArr35[1] = Integer.valueOf(iIntValue4);
                    objArr35[0] = applicationContext2;
                    byte[] bArr3 = $$d;
                    Object[] objArr36 = new Object[1];
                    s((byte) 51, (byte) (-bArr3[22]), (short) ($$e & 984), objArr36);
                    Class<?> cls5 = Class.forName((String) objArr36[0]);
                    Object[] objArr37 = new Object[1];
                    s(bArr3[c2], (byte) (-bArr3[22]), (short) 85, objArr37);
                    String str = (String) objArr37[0];
                    Object[] objArr38 = new Object[1];
                    u(new int[]{-267673131, -538330984, 239225690, -26555534, -1389135000, 1075266068, 318386255, -686992442, 1782354910, -572224026, 2059518915, 566294249}, (ViewConfiguration.getDoubleTapTimeout() >> 16) + 23, objArr38);
                    objArr4 = (Object[]) cls5.getMethod(str, Class.forName((String) objArr38[0]), cls, cls).invoke(null, objArr35);
                    if (applicationContext2 != null) {
                        o = (m + 119) % 128;
                        objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                        if (objE5 == null) {
                            int modifierMetaStateMask = 1104 - ((byte) KeyEvent.getModifierMetaStateMask());
                            int i78 = 18 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                            char packedPositionGroup = (char) (3186 - ExpandableListView.getPackedPositionGroup(0L));
                            byte length3 = (byte) $$a.length;
                            Object[] objArr39 = new Object[1];
                            r((byte) 0, length3, (byte) (length3 - 4), objArr39);
                            objE5 = com.assaabloy.mobilekeys.api.internal.e.a(modifierMetaStateMask, i78, packedPositionGroup, -319111259, false, (String) objArr39[0], null);
                        }
                        ((Field) objE5).set(null, objArr4);
                        try {
                            Long lValueOf4 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                            objE6 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                            if (objE6 == null) {
                                int offsetAfter = 1105 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0);
                                int packedPositionChild = 17 - ExpandableListView.getPackedPositionChild(0L);
                                char keyRepeatDelay3 = (char) ((ViewConfiguration.getKeyRepeatDelay() >> 16) + 3186);
                                byte b21 = (byte) 0;
                                Object[] objArr40 = new Object[1];
                                r(b21, (byte) (b21 | 7), b21, objArr40);
                                objE6 = com.assaabloy.mobilekeys.api.internal.e.a(offsetAfter, packedPositionChild, keyRepeatDelay3, -334464736, false, (String) objArr40[0], null);
                            }
                            ((Field) objE6).set(null, lValueOf4);
                        } catch (Exception unused3) {
                            throw new RuntimeException();
                        }
                    }
                } else {
                    m = (o + 11) % 128;
                    Object objE19 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                    if (objE19 == null) {
                        int jumpTapTimeout4 = 1105 - (ViewConfiguration.getJumpTapTimeout() >> 16);
                        int i79 = (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 17;
                        char mirror2 = (char) (AndroidCharacter.getMirror('0') + 3138);
                        byte length4 = (byte) $$a.length;
                        Object[] objArr41 = new Object[1];
                        r((byte) 0, length4, (byte) (length4 - 4), objArr41);
                        objE19 = com.assaabloy.mobilekeys.api.internal.e.a(jumpTapTimeout4, i79, mirror2, -319111259, false, (String) objArr41[0], null);
                    }
                    Object[] objArr42 = (Object[]) ((Field) objE19).get(null);
                    objArr4 = new Object[4];
                    objArr4[0] = new int[]{i};
                    objArr4[1] = new int[]{i};
                    objArr4[i15] = new int[1];
                    int i80 = ((int[]) objArr42[0])[0];
                    int i81 = ((int[]) objArr42[1])[0];
                    objArr4[2] = (String) objArr42[2];
                    int iIdentityHashCode4 = System.identityHashCode(this);
                    int i82 = (((-1051949852) + (((~((-254615009) | iIdentityHashCode4)) | 203425984) * 1504)) + ((~(iIdentityHashCode4 | (-51189025))) * (-1504))) - 1675091167;
                    int i83 = (i82 << 13) ^ i82;
                    int i84 = i83 ^ (i83 >>> 17);
                    ((int[]) objArr4[i15])[0] = i84 ^ (i84 << 5);
                }
                i5 = ((int[]) objArr4[1])[0];
                i10 = ((int[]) objArr4[0])[0];
                if (i10 == i5) {
                    Object[] objArr43 = {new int[]{i}, new int[]{i}, str, new int[1]};
                    int i85 = ((int[]) objArr4[3])[0];
                    int i86 = ((int[]) objArr4[0])[0];
                    int i87 = ((int[]) objArr4[1])[0];
                    String str2 = (String) objArr4[2];
                    int iIdentityHashCode5 = System.identityHashCode(this);
                    int i88 = ~iIdentityHashCode5;
                    int i89 = i85 + (-2090819804) + ((iIdentityHashCode5 | 377216018) * (-859)) + (((~(iIdentityHashCode5 | (-341837843))) | (~(377216018 | i88))) * 859) + (((~((-350497427) | i88)) | 8659584) * 859);
                    int i90 = (i89 << 13) ^ i89;
                    int i91 = i90 ^ (i90 >>> 17);
                    i11 = 0;
                    ((int[]) objArr43[3])[0] = i91 ^ (i91 << 5);
                } else {
                    Toast.makeText((Context) null, i10 / (((i10 - 1) * i10) % 2), 0).show();
                    Object[] objArr44 = {new int[]{i}, new int[]{i}, str, new int[1]};
                    int i92 = ((int[]) objArr4[3])[0];
                    int i93 = ((int[]) objArr4[0])[0];
                    int i94 = ((int[]) objArr4[1])[0];
                    String str3 = (String) objArr4[2];
                    int startUptimeMillis = (int) Process.getStartUptimeMillis();
                    int i95 = ~startUptimeMillis;
                    int i96 = i92 + (-2075095404) + (((~((-394510923) | i95)) | (-333202523)) * (-865)) + ((~(startUptimeMillis | 394510922)) * 865) + (((~((-333202523) | i95)) | (~(i95 | 394510922))) * 865);
                    int i97 = (i96 << 13) ^ i96;
                    int i98 = i97 ^ (i97 >>> 17);
                    i11 = 0;
                    ((int[]) objArr44[3])[0] = i98 ^ (i98 << 5);
                }
                objE7 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
                if (objE7 == null) {
                    int iResolveSizeAndState = View.resolveSizeAndState(i11, i11, i11) + 1217;
                    int iMyPid = (Process.myPid() >> 22) + 19;
                    char offsetAfter2 = (char) TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, i11);
                    byte b22 = (byte) i11;
                    Object[] objArr45 = new Object[1];
                    r(b22, (byte) (b22 | 8), b22, objArr45);
                    objE7 = com.assaabloy.mobilekeys.api.internal.e.a(iResolveSizeAndState, iMyPid, offsetAfter2, 1663354293, false, (String) objArr45[i11], null);
                }
                j4 = ((Field) objE7).getLong(null);
                if (j4 != -1 || j4 + 1889 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                    Object[] objArr46 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 0, 2076525243};
                    objE8 = com.assaabloy.mobilekeys.api.internal.e.e(249143945);
                    if (objE8 == null) {
                        int maximumFlingVelocity = (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 1217;
                        int scrollBarSize = (ViewConfiguration.getScrollBarSize() >> 8) + 19;
                        char cLastIndexOf2 = (char) ((-1) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0));
                        byte b23 = (byte) 0;
                        Object[] objArr47 = new Object[1];
                        r(b23, (byte) (b23 | 7), b23, objArr47);
                        objE8 = com.assaabloy.mobilekeys.api.internal.e.a(maximumFlingVelocity, scrollBarSize, cLastIndexOf2, -1463968880, false, (String) objArr47[0], new Class[]{cls, cls, cls});
                    }
                    Object[] objArr48 = (Object[]) ((Method) objE8).invoke(null, objArr46);
                    objE9 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
                    if (objE9 == null) {
                        int bitsPerPixel = ImageFormat.getBitsPerPixel(0) + 1218;
                        int i99 = 19 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                        char c11 = (char) (1 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)));
                        byte length5 = (byte) $$a.length;
                        Object[] objArr49 = new Object[1];
                        r((byte) 0, length5, (byte) (length5 - 4), objArr49);
                        objE9 = com.assaabloy.mobilekeys.api.internal.e.a(bitsPerPixel, i99, c11, 1662870441, false, (String) objArr49[0], null);
                    }
                    ((Field) objE9).set(null, objArr48);
                    try {
                        Long lValueOf5 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        objE10 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
                        if (objE10 == null) {
                            int i100 = (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 1216;
                            int iIndexOf4 = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 20;
                            char offsetBefore2 = (char) TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
                            byte b24 = (byte) 0;
                            Object[] objArr50 = new Object[1];
                            r(b24, (byte) (b24 | 8), b24, objArr50);
                            objE10 = com.assaabloy.mobilekeys.api.internal.e.a(i100, iIndexOf4, offsetBefore2, 1663354293, false, (String) objArr50[0], null);
                        }
                        ((Field) objE10).set(null, lValueOf5);
                        o = (m + 45) % 128;
                        objArr5 = objArr48;
                    } catch (Exception unused4) {
                        throw new RuntimeException();
                    }
                } else {
                    Object objE20 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
                    if (objE20 == null) {
                        int packedPositionType = 1217 - ExpandableListView.getPackedPositionType(0L);
                        int windowTouchSlop = (ViewConfiguration.getWindowTouchSlop() >> 8) + 19;
                        char c12 = (char) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
                        byte length6 = (byte) $$a.length;
                        Object[] objArr51 = new Object[1];
                        r((byte) 0, length6, (byte) (length6 - 4), objArr51);
                        objE20 = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionType, windowTouchSlop, c12, 1662870441, false, (String) objArr51[0], null);
                    }
                    Object[] objArr52 = (Object[]) ((Field) objE20).get(null);
                    objArr5 = new Object[10];
                    objArr5[4] = new int[]{i};
                    objArr5[r9] = new int[]{i};
                    objArr5[9] = new int[1];
                    int i101 = ((int[]) objArr52[4])[0];
                    int i102 = ((int[]) objArr52[8])[0];
                    String str4 = (String) objArr52[5];
                    String str5 = (String) objArr52[3];
                    String str6 = (String) objArr52[7];
                    String str7 = (String) objArr52[1];
                    String str8 = (String) objArr52[0];
                    String str9 = (String) objArr52[c3];
                    String str10 = (String) objArr52[2];
                    objArr5[5] = str4;
                    objArr5[3] = str5;
                    objArr5[7] = str6;
                    objArr5[1] = str7;
                    objArr5[0] = str8;
                    objArr5[c3] = str9;
                    objArr5[2] = str10;
                    int iIdentityHashCode6 = System.identityHashCode(this);
                    int i103 = (-1271197294) + (((-987844475) | iIdentityHashCode6) * 376) + (((~((~iIdentityHashCode6) | 409226420)) | (-988106751)) * (-376)) + (((~(iIdentityHashCode6 | (-409226421))) | 579142606) * 376) + 2076525243;
                    int i104 = (i103 << 13) ^ i103;
                    int i105 = i104 ^ (i104 >>> 17);
                    ((int[]) objArr5[9])[0] = i105 ^ (i105 << 5);
                }
                i12 = ((int[]) objArr5[r9])[0];
                i13 = ((int[]) objArr5[4])[0];
                if (i13 == i12) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add((String) objArr5[5]);
                    arrayList.add((String) objArr5[3]);
                    arrayList.add((String) objArr5[7]);
                    arrayList.add((String) objArr5[1]);
                    arrayList.add((String) objArr5[0]);
                    arrayList.add((String) objArr5[c3]);
                    arrayList.add((String) objArr5[2]);
                    throw new RuntimeException(String.valueOf(i13));
                }
                Object[] objArr53 = new Object[10];
                objArr53[4] = new int[]{i};
                objArr53[r9] = new int[]{i};
                objArr53[9] = new int[1];
                int i106 = ((int[]) objArr5[9])[0];
                int i107 = ((int[]) objArr5[4])[0];
                int i108 = ((int[]) objArr5[r9])[0];
                String str11 = (String) objArr5[5];
                String str12 = (String) objArr5[3];
                String str13 = (String) objArr5[7];
                String str14 = (String) objArr5[1];
                String str15 = (String) objArr5[0];
                String str16 = (String) objArr5[c3];
                String str17 = (String) objArr5[2];
                objArr53[5] = str11;
                objArr53[3] = str12;
                objArr53[7] = str13;
                objArr53[1] = str14;
                objArr53[0] = str15;
                objArr53[c3] = str16;
                objArr53[2] = str17;
                int startUptimeMillis2 = (int) Process.getStartUptimeMillis();
                int i109 = i106 + (((~((-738698884) | startUptimeMillis2)) | 585502588) * 398) + 218734408 + (((~((~startUptimeMillis2) | (-738698884))) | 585502588) * 398);
                int i110 = (i109 << 13) ^ i109;
                int i111 = i110 ^ (i110 >>> 17);
                ((int[]) objArr53[9])[0] = i111 ^ (i111 << 5);
                return BigIntegers.asUnsignedByteArray(32, this.i.getD());
            }
            i2 = -1145273192;
            Object[] objArr54 = new Object[4];
            objArr54[i15] = Integer.valueOf(i2);
            objArr54[i16] = 0;
            objArr54[1] = Integer.valueOf(iIntValue);
            objArr54[0] = applicationContext;
            Object[] objArr55 = new Object[1];
            p("戊䨅㈂ᩎ숄ꨕ鈈稝∐ਐ\uf21b\uda27舴橠到㨡\ue236쨩뉱騱䈶⨵\u124e著ꉒ訌牃婗ɐ\uea5f퉚멚戧䩋㉬ᩣ쉠ꩵ鉨穐≸\u0a61\uf263\udaa7芏檄劆㪇\ue28d", Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 10244, objArr55);
            Class<?> cls6 = Class.forName(((String) objArr55[0]).intern());
            byte[] bArr4 = $$d;
            c3 = 6;
            Object[] objArr56 = new Object[1];
            s(bArr4[190], bArr4[5], (short) 226, objArr56);
            String str18 = (String) objArr56[0];
            Object[] objArr57 = new Object[1];
            u(new int[]{-267673131, -538330984, 239225690, -26555534, -1389135000, 1075266068, 318386255, -686992442, 1782354910, -572224026, 2059518915, 566294249}, 23 - (ViewConfiguration.getScrollDefaultDelay() >> 16), objArr57);
            objArr2 = (Object[]) cls6.getMethod(str18, Class.forName((String) objArr57[0]), cls, cls, cls).invoke(null, objArr54);
            if (applicationContext != null) {
                Object objE21 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                if (objE21 == null) {
                    int iIndexOf5 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 1105;
                    int iResolveSize = View.resolveSize(0, 0) + 18;
                    char cResolveSizeAndState = (char) (3186 - View.resolveSizeAndState(0, 0, 0));
                    byte b25 = (byte) 0;
                    byte b26 = (byte) (b25 + 5);
                    Object[] objArr58 = new Object[1];
                    r(b25, b26, (byte) (b26 - 5), objArr58);
                    objE21 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf5, iResolveSize, cResolveSizeAndState, -319531486, false, (String) objArr58[0], null);
                }
                ((Field) objE21).set(null, objArr2);
                try {
                    Long lValueOf6 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    Object objE22 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                    if (objE22 == null) {
                        int scrollBarSize2 = (ViewConfiguration.getScrollBarSize() >> 8) + 1105;
                        int scrollBarFadeDuration = 18 - (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                        char cKeyCodeFromString = (char) (3186 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING));
                        byte b27 = (byte) 0;
                        Object[] objArr59 = new Object[1];
                        r(b27, (byte) (b27 | 8), b27, objArr59);
                        objE22 = com.assaabloy.mobilekeys.api.internal.e.a(scrollBarSize2, scrollBarFadeDuration, cKeyCodeFromString, -335408735, false, (String) objArr59[0], null);
                    }
                    ((Field) objE22).set(null, lValueOf6);
                } catch (Exception unused5) {
                    throw new RuntimeException();
                }
            }
            if (((int[]) objArr2[0])[0] == ((int[]) objArr2[1])[0]) {
                throw null;
            }
            m = (o + 3) % 128;
            Object[] objArr215 = new Object[4];
            objArr215[0] = new int[]{i55};
            objArr215[1] = new int[]{i56};
            objArr215[i15] = new int[1];
            int i510 = ((int[]) objArr2[i15])[0];
            int i511 = ((int[]) objArr2[0])[0];
            int i512 = ((int[]) objArr2[1])[0];
            objArr215[i16] = (String) objArr2[i16];
            int i513 = ~(System.identityHashCode(this) | 235575550);
            int i514 = i510 + (((34246744 | i513) * (-196)) - 1955599636) + ((i513 | 201328806) * 196);
            int i515 = (i514 << 13) ^ i514;
            int i610 = i515 ^ (i515 >>> 17);
            ((int[]) objArr215[i15])[0] = i610 ^ (i610 << 5);
            objE = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
            if (objE == null) {
                int tapTimeout2 = (ViewConfiguration.getTapTimeout() >> 16) + 1105;
                int iNormalizeMetaState4 = KeyEvent.normalizeMetaState(0) + 18;
                char touchSlop2 = (char) (3186 - (ViewConfiguration.getTouchSlop() >> 8));
                byte b113 = (byte) 0;
                Object[] objArr216 = new Object[1];
                r(b113, (byte) (b113 | 6), b113, objArr216);
                objE = com.assaabloy.mobilekeys.api.internal.e.a(tapTimeout2, iNormalizeMetaState4, touchSlop2, -320442717, false, (String) objArr216[0], null);
            }
            j2 = ((Field) objE).getLong(null);
            if (j2 != -1) {
                i14 = o + 11;
                m = i14 % 128;
                if (i14 % 2 != 0) {
                    int iIntValue5 = ((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue();
                    Object[] objArr217 = new Object[i16];
                    objArr217[1] = 529995786;
                    objArr217[0] = Integer.valueOf(iIntValue5);
                    byte[] bArr5 = $$d;
                    Object[] objArr218 = new Object[1];
                    s((byte) 45, (byte) (-bArr5[22]), (short) 181, objArr218);
                    Class<?> cls7 = Class.forName((String) objArr218[0]);
                    byte b114 = bArr5[c2];
                    Object[] objArr219 = new Object[1];
                    s(b114, (byte) (b114 + 4), (short) 322, objArr219);
                    objArr3 = (Object[]) cls7.getMethod((String) objArr219[0], cls, cls).invoke(null, objArr217);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                    if (objE2 == null) {
                        int iIndexOf6 = 1105 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING);
                        int iResolveOpacity3 = 18 - Drawable.resolveOpacity(0, 0);
                        char keyRepeatDelay4 = (char) ((ViewConfiguration.getKeyRepeatDelay() >> 16) + 3186);
                        byte b115 = (byte) 0;
                        byte b116 = b115;
                        Object[] objArr2110 = new Object[1];
                        r(b115, b116, b116, objArr2110);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf6, iResolveOpacity3, keyRepeatDelay4, -323822119, false, (String) objArr2110[0], null);
                    }
                    ((Field) objE2).set(null, objArr3);
                    Long lValueOf7 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                    if (objE3 == null) {
                        int i611 = 1106 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                        int defaultSize3 = View.getDefaultSize(0, 0) + 18;
                        char jumpTapTimeout5 = (char) (3186 - (ViewConfiguration.getJumpTapTimeout() >> 16));
                        byte b117 = (byte) 0;
                        Object[] objArr2111 = new Object[1];
                        r(b117, (byte) (b117 | 6), b117, objArr2111);
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(i611, defaultSize3, jumpTapTimeout5, -320442717, false, (String) objArr2111[0], null);
                    }
                    ((Field) objE3).set(null, lValueOf7);
                } else {
                    int iIntValue6 = ((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue();
                    Object[] objArr2112 = new Object[i16];
                    objArr2112[1] = 529995786;
                    objArr2112[0] = Integer.valueOf(iIntValue6);
                    byte[] bArr6 = $$d;
                    Object[] objArr2113 = new Object[1];
                    s((byte) 45, (byte) (-bArr6[22]), (short) 181, objArr2113);
                    Class<?> cls8 = Class.forName((String) objArr2113[0]);
                    byte b118 = bArr6[c2];
                    Object[] objArr2114 = new Object[1];
                    s(b118, (byte) (b118 + 4), (short) 322, objArr2114);
                    objArr3 = (Object[]) cls8.getMethod((String) objArr2114[0], cls, cls).invoke(null, objArr2112);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                    if (objE2 == null) {
                        int iIndexOf7 = 1105 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING);
                        int iResolveOpacity4 = 18 - Drawable.resolveOpacity(0, 0);
                        char keyRepeatDelay5 = (char) ((ViewConfiguration.getKeyRepeatDelay() >> 16) + 3186);
                        byte b119 = (byte) 0;
                        byte b1110 = b119;
                        Object[] objArr2115 = new Object[1];
                        r(b119, b1110, b1110, objArr2115);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf7, iResolveOpacity4, keyRepeatDelay5, -323822119, false, (String) objArr2115[0], null);
                    }
                    ((Field) objE2).set(null, objArr3);
                    Long lValueOf8 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                    if (objE3 == null) {
                        int i612 = 1106 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                        int defaultSize4 = View.getDefaultSize(0, 0) + 18;
                        char jumpTapTimeout6 = (char) (3186 - (ViewConfiguration.getJumpTapTimeout() >> 16));
                        byte b1111 = (byte) 0;
                        Object[] objArr2116 = new Object[1];
                        r(b1111, (byte) (b1111 | 6), b1111, objArr2116);
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(i612, defaultSize4, jumpTapTimeout6, -320442717, false, (String) objArr2116[0], null);
                    }
                    ((Field) objE3).set(null, lValueOf8);
                }
            } else {
                int iIntValue7 = ((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue();
                Object[] objArr2117 = new Object[i16];
                objArr2117[1] = 529995786;
                objArr2117[0] = Integer.valueOf(iIntValue7);
                byte[] bArr7 = $$d;
                Object[] objArr2118 = new Object[1];
                s((byte) 45, (byte) (-bArr7[22]), (short) 181, objArr2118);
                Class<?> cls9 = Class.forName((String) objArr2118[0]);
                byte b1112 = bArr7[c2];
                Object[] objArr2119 = new Object[1];
                s(b1112, (byte) (b1112 + 4), (short) 322, objArr2119);
                objArr3 = (Object[]) cls9.getMethod((String) objArr2119[0], cls, cls).invoke(null, objArr2117);
                objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                if (objE2 == null) {
                    int iIndexOf8 = 1105 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING);
                    int iResolveOpacity5 = 18 - Drawable.resolveOpacity(0, 0);
                    char keyRepeatDelay6 = (char) ((ViewConfiguration.getKeyRepeatDelay() >> 16) + 3186);
                    byte b1113 = (byte) 0;
                    byte b1114 = b1113;
                    Object[] objArr21110 = new Object[1];
                    r(b1113, b1114, b1114, objArr21110);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf8, iResolveOpacity5, keyRepeatDelay6, -323822119, false, (String) objArr21110[0], null);
                }
                ((Field) objE2).set(null, objArr3);
                Long lValueOf9 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                if (objE3 == null) {
                    int i613 = 1106 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                    int defaultSize5 = View.getDefaultSize(0, 0) + 18;
                    char jumpTapTimeout7 = (char) (3186 - (ViewConfiguration.getJumpTapTimeout() >> 16));
                    byte b1115 = (byte) 0;
                    Object[] objArr21111 = new Object[1];
                    r(b1115, (byte) (b1115 | 6), b1115, objArr21111);
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(i613, defaultSize5, jumpTapTimeout7, -320442717, false, (String) objArr21111[0], null);
                }
                ((Field) objE3).set(null, lValueOf9);
            }
            i3 = ((int[]) objArr3[1])[0];
            i4 = ((int[]) objArr3[0])[0];
            if (i4 == i3) {
                new ArrayList().add((String) objArr3[2]);
                throw new RuntimeException(String.valueOf(i4));
            }
            Object[] objArr310 = new Object[4];
            objArr310[0] = new int[]{i70};
            objArr310[1] = new int[]{i71};
            objArr310[i15] = new int[1];
            int i614 = ((int[]) objArr3[i15])[0];
            int i710 = ((int[]) objArr3[0])[0];
            int i711 = ((int[]) objArr3[1])[0];
            objArr310[2] = (String) objArr3[2];
            int iIdentityHashCode7 = System.identityHashCode(this);
            int i712 = ~iIdentityHashCode7;
            int i713 = i614 + 686839584 + ((iIdentityHashCode7 | 549451845) * 140) + (((~(549451845 | i712)) | 167773722) * (-280)) + (((~(iIdentityHashCode7 | (-167773723))) | (~(178261599 | i712)) | 538963968) * 140);
            int i714 = (i713 << 13) ^ i713;
            int i715 = i714 ^ (i714 >>> 17);
            ((int[]) objArr310[i15])[0] = i715 ^ (i715 << 5);
            objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
            if (objE4 == null) {
                int i716 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1105;
                int i717 = 19 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1));
                char cRed2 = (char) (Color.red(0) + 3186);
                byte b28 = (byte) 0;
                Object[] objArr311 = new Object[1];
                r(b28, (byte) (b28 | 7), b28, objArr311);
                objE4 = com.assaabloy.mobilekeys.api.internal.e.a(i716, i717, cRed2, -334464736, false, (String) objArr311[0], null);
            }
            j3 = ((Field) objE4).getLong(null);
            if (j3 != -1) {
                Object[] objArr312 = new Object[1];
                q("楨\ued70業\uddbaꧤ\uaad1逫儬鮩嚗쥾㪋\u009eૢᡒ텄ꭃ쌬地䩧䏌\ue2b0\uf625ꔆꎞꀙ", View.resolveSize(0, 0) + 26, objArr312);
                Class<?> cls10 = Class.forName(((String) objArr312[0]).intern());
                Object[] objArr313 = new Object[1];
                p("戊ᮏ鄽ຢ葀㷘뭯ㄭ꺁\u2432\uddbb孑탮乿쐗綝זּ烄", 31123 - Color.alpha(0), objArr313);
                applicationContext2 = (Context) cls10.getMethod(((String) objArr313[0]).intern(), null).invoke(null, null);
                if (applicationContext2 != null) {
                    if (applicationContext2 instanceof ContextWrapper) {
                        m = (o + 115) % 128;
                        if (((ContextWrapper) applicationContext2).getBaseContext() != null) {
                            applicationContext2 = applicationContext2.getApplicationContext();
                        } else {
                            applicationContext2 = null;
                        }
                    } else {
                        applicationContext2 = applicationContext2.getApplicationContext();
                    }
                }
                int iIntValue8 = ((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue();
                Object[] objArr314 = new Object[i15];
                objArr314[2] = 1850214753;
                objArr314[1] = Integer.valueOf(iIntValue8);
                objArr314[0] = applicationContext2;
                byte[] bArr8 = $$d;
                Object[] objArr315 = new Object[1];
                s((byte) 51, (byte) (-bArr8[22]), (short) ($$e & 984), objArr315);
                Class<?> cls11 = Class.forName((String) objArr315[0]);
                Object[] objArr316 = new Object[1];
                s(bArr8[c2], (byte) (-bArr8[22]), (short) 85, objArr316);
                String str19 = (String) objArr316[0];
                Object[] objArr317 = new Object[1];
                u(new int[]{-267673131, -538330984, 239225690, -26555534, -1389135000, 1075266068, 318386255, -686992442, 1782354910, -572224026, 2059518915, 566294249}, (ViewConfiguration.getDoubleTapTimeout() >> 16) + 23, objArr317);
                objArr4 = (Object[]) cls11.getMethod(str19, Class.forName((String) objArr317[0]), cls, cls).invoke(null, objArr314);
                if (applicationContext2 != null) {
                    o = (m + 119) % 128;
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                    if (objE5 == null) {
                        int modifierMetaStateMask2 = 1104 - ((byte) KeyEvent.getModifierMetaStateMask());
                        int i718 = 18 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                        char packedPositionGroup2 = (char) (3186 - ExpandableListView.getPackedPositionGroup(0L));
                        byte length7 = (byte) $$a.length;
                        Object[] objArr318 = new Object[1];
                        r((byte) 0, length7, (byte) (length7 - 4), objArr318);
                        objE5 = com.assaabloy.mobilekeys.api.internal.e.a(modifierMetaStateMask2, i718, packedPositionGroup2, -319111259, false, (String) objArr318[0], null);
                    }
                    ((Field) objE5).set(null, objArr4);
                    Long lValueOf10 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    objE6 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                    if (objE6 == null) {
                        int offsetAfter3 = 1105 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0);
                        int packedPositionChild2 = 17 - ExpandableListView.getPackedPositionChild(0L);
                        char keyRepeatDelay7 = (char) ((ViewConfiguration.getKeyRepeatDelay() >> 16) + 3186);
                        byte b29 = (byte) 0;
                        Object[] objArr410 = new Object[1];
                        r(b29, (byte) (b29 | 7), b29, objArr410);
                        objE6 = com.assaabloy.mobilekeys.api.internal.e.a(offsetAfter3, packedPositionChild2, keyRepeatDelay7, -334464736, false, (String) objArr410[0], null);
                    }
                    ((Field) objE6).set(null, lValueOf10);
                }
            } else {
                Object[] objArr319 = new Object[1];
                q("楨\ued70業\uddbaꧤ\uaad1逫儬鮩嚗쥾㪋\u009eૢᡒ텄ꭃ쌬地䩧䏌\ue2b0\uf625ꔆꎞꀙ", View.resolveSize(0, 0) + 26, objArr319);
                Class<?> cls12 = Class.forName(((String) objArr319[0]).intern());
                Object[] objArr3110 = new Object[1];
                p("戊ᮏ鄽ຢ葀㷘뭯ㄭ꺁\u2432\uddbb孑탮乿쐗綝זּ烄", 31123 - Color.alpha(0), objArr3110);
                applicationContext2 = (Context) cls12.getMethod(((String) objArr3110[0]).intern(), null).invoke(null, null);
                if (applicationContext2 != null) {
                    if (applicationContext2 instanceof ContextWrapper) {
                        m = (o + 115) % 128;
                        if (((ContextWrapper) applicationContext2).getBaseContext() != null) {
                            applicationContext2 = applicationContext2.getApplicationContext();
                        } else {
                            applicationContext2 = null;
                        }
                    } else {
                        applicationContext2 = applicationContext2.getApplicationContext();
                    }
                }
                int iIntValue9 = ((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue();
                Object[] objArr3111 = new Object[i15];
                objArr3111[2] = 1850214753;
                objArr3111[1] = Integer.valueOf(iIntValue9);
                objArr3111[0] = applicationContext2;
                byte[] bArr9 = $$d;
                Object[] objArr3112 = new Object[1];
                s((byte) 51, (byte) (-bArr9[22]), (short) ($$e & 984), objArr3112);
                Class<?> cls13 = Class.forName((String) objArr3112[0]);
                Object[] objArr3113 = new Object[1];
                s(bArr9[c2], (byte) (-bArr9[22]), (short) 85, objArr3113);
                String str110 = (String) objArr3113[0];
                Object[] objArr3114 = new Object[1];
                u(new int[]{-267673131, -538330984, 239225690, -26555534, -1389135000, 1075266068, 318386255, -686992442, 1782354910, -572224026, 2059518915, 566294249}, (ViewConfiguration.getDoubleTapTimeout() >> 16) + 23, objArr3114);
                objArr4 = (Object[]) cls13.getMethod(str110, Class.forName((String) objArr3114[0]), cls, cls).invoke(null, objArr3111);
                if (applicationContext2 != null) {
                    o = (m + 119) % 128;
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                    if (objE5 == null) {
                        int modifierMetaStateMask3 = 1104 - ((byte) KeyEvent.getModifierMetaStateMask());
                        int i719 = 18 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                        char packedPositionGroup3 = (char) (3186 - ExpandableListView.getPackedPositionGroup(0L));
                        byte length8 = (byte) $$a.length;
                        Object[] objArr3115 = new Object[1];
                        r((byte) 0, length8, (byte) (length8 - 4), objArr3115);
                        objE5 = com.assaabloy.mobilekeys.api.internal.e.a(modifierMetaStateMask3, i719, packedPositionGroup3, -319111259, false, (String) objArr3115[0], null);
                    }
                    ((Field) objE5).set(null, objArr4);
                    Long lValueOf11 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    objE6 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                    if (objE6 == null) {
                        int offsetAfter4 = 1105 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0);
                        int packedPositionChild3 = 17 - ExpandableListView.getPackedPositionChild(0L);
                        char keyRepeatDelay8 = (char) ((ViewConfiguration.getKeyRepeatDelay() >> 16) + 3186);
                        byte b210 = (byte) 0;
                        Object[] objArr411 = new Object[1];
                        r(b210, (byte) (b210 | 7), b210, objArr411);
                        objE6 = com.assaabloy.mobilekeys.api.internal.e.a(offsetAfter4, packedPositionChild3, keyRepeatDelay8, -334464736, false, (String) objArr411[0], null);
                    }
                    ((Field) objE6).set(null, lValueOf11);
                }
            }
            i5 = ((int[]) objArr4[1])[0];
            i10 = ((int[]) objArr4[0])[0];
            if (i10 == i5) {
                Object[] objArr412 = {new int[]{i86}, new int[]{i87}, str2, new int[1]};
                int i810 = ((int[]) objArr4[3])[0];
                int i811 = ((int[]) objArr4[0])[0];
                int i812 = ((int[]) objArr4[1])[0];
                String str20 = (String) objArr4[2];
                int iIdentityHashCode8 = System.identityHashCode(this);
                int i813 = ~iIdentityHashCode8;
                int i814 = i810 + (-2090819804) + ((iIdentityHashCode8 | 377216018) * (-859)) + (((~(iIdentityHashCode8 | (-341837843))) | (~(377216018 | i813))) * 859) + (((~((-350497427) | i813)) | 8659584) * 859);
                int i910 = (i814 << 13) ^ i814;
                int i911 = i910 ^ (i910 >>> 17);
                i11 = 0;
                ((int[]) objArr412[3])[0] = i911 ^ (i911 << 5);
            } else {
                Toast.makeText((Context) null, i10 / (((i10 - 1) * i10) % 2), 0).show();
                Object[] objArr413 = {new int[]{i93}, new int[]{i94}, str3, new int[1]};
                int i912 = ((int[]) objArr4[3])[0];
                int i913 = ((int[]) objArr4[0])[0];
                int i914 = ((int[]) objArr4[1])[0];
                String str21 = (String) objArr4[2];
                int startUptimeMillis3 = (int) Process.getStartUptimeMillis();
                int i915 = ~startUptimeMillis3;
                int i916 = i912 + (-2075095404) + (((~((-394510923) | i915)) | (-333202523)) * (-865)) + ((~(startUptimeMillis3 | 394510922)) * 865) + (((~((-333202523) | i915)) | (~(i915 | 394510922))) * 865);
                int i917 = (i916 << 13) ^ i916;
                int i918 = i917 ^ (i917 >>> 17);
                i11 = 0;
                ((int[]) objArr413[3])[0] = i918 ^ (i918 << 5);
            }
            objE7 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
            if (objE7 == null) {
                int iResolveSizeAndState2 = View.resolveSizeAndState(i11, i11, i11) + 1217;
                int iMyPid2 = (Process.myPid() >> 22) + 19;
                char offsetAfter5 = (char) TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, i11);
                byte b211 = (byte) i11;
                Object[] objArr414 = new Object[1];
                r(b211, (byte) (b211 | 8), b211, objArr414);
                objE7 = com.assaabloy.mobilekeys.api.internal.e.a(iResolveSizeAndState2, iMyPid2, offsetAfter5, 1663354293, false, (String) objArr414[i11], null);
            }
            j4 = ((Field) objE7).getLong(null);
            if (j4 != -1) {
                Object[] objArr415 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 0, 2076525243};
                objE8 = com.assaabloy.mobilekeys.api.internal.e.e(249143945);
                if (objE8 == null) {
                    int maximumFlingVelocity2 = (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 1217;
                    int scrollBarSize3 = (ViewConfiguration.getScrollBarSize() >> 8) + 19;
                    char cLastIndexOf3 = (char) ((-1) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0));
                    byte b212 = (byte) 0;
                    Object[] objArr416 = new Object[1];
                    r(b212, (byte) (b212 | 7), b212, objArr416);
                    objE8 = com.assaabloy.mobilekeys.api.internal.e.a(maximumFlingVelocity2, scrollBarSize3, cLastIndexOf3, -1463968880, false, (String) objArr416[0], new Class[]{cls, cls, cls});
                }
                Object[] objArr417 = (Object[]) ((Method) objE8).invoke(null, objArr415);
                objE9 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
                if (objE9 == null) {
                    int bitsPerPixel2 = ImageFormat.getBitsPerPixel(0) + 1218;
                    int i919 = 19 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                    char c13 = (char) (1 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)));
                    byte length9 = (byte) $$a.length;
                    Object[] objArr418 = new Object[1];
                    r((byte) 0, length9, (byte) (length9 - 4), objArr418);
                    objE9 = com.assaabloy.mobilekeys.api.internal.e.a(bitsPerPixel2, i919, c13, 1662870441, false, (String) objArr418[0], null);
                }
                ((Field) objE9).set(null, objArr417);
                Long lValueOf12 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                objE10 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
                if (objE10 == null) {
                    int i1010 = (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 1216;
                    int iIndexOf9 = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 20;
                    char offsetBefore3 = (char) TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
                    byte b213 = (byte) 0;
                    Object[] objArr510 = new Object[1];
                    r(b213, (byte) (b213 | 8), b213, objArr510);
                    objE10 = com.assaabloy.mobilekeys.api.internal.e.a(i1010, iIndexOf9, offsetBefore3, 1663354293, false, (String) objArr510[0], null);
                }
                ((Field) objE10).set(null, lValueOf12);
                o = (m + 45) % 128;
                objArr5 = objArr417;
            } else {
                Object[] objArr419 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 0, 2076525243};
                objE8 = com.assaabloy.mobilekeys.api.internal.e.e(249143945);
                if (objE8 == null) {
                    int maximumFlingVelocity3 = (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 1217;
                    int scrollBarSize4 = (ViewConfiguration.getScrollBarSize() >> 8) + 19;
                    char cLastIndexOf4 = (char) ((-1) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0));
                    byte b214 = (byte) 0;
                    Object[] objArr4110 = new Object[1];
                    r(b214, (byte) (b214 | 7), b214, objArr4110);
                    objE8 = com.assaabloy.mobilekeys.api.internal.e.a(maximumFlingVelocity3, scrollBarSize4, cLastIndexOf4, -1463968880, false, (String) objArr4110[0], new Class[]{cls, cls, cls});
                }
                Object[] objArr4111 = (Object[]) ((Method) objE8).invoke(null, objArr419);
                objE9 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
                if (objE9 == null) {
                    int bitsPerPixel3 = ImageFormat.getBitsPerPixel(0) + 1218;
                    int i9110 = 19 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                    char c14 = (char) (1 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)));
                    byte length10 = (byte) $$a.length;
                    Object[] objArr4112 = new Object[1];
                    r((byte) 0, length10, (byte) (length10 - 4), objArr4112);
                    objE9 = com.assaabloy.mobilekeys.api.internal.e.a(bitsPerPixel3, i9110, c14, 1662870441, false, (String) objArr4112[0], null);
                }
                ((Field) objE9).set(null, objArr4111);
                Long lValueOf13 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                objE10 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
                if (objE10 == null) {
                    int i1011 = (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 1216;
                    int iIndexOf10 = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 20;
                    char offsetBefore4 = (char) TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
                    byte b215 = (byte) 0;
                    Object[] objArr511 = new Object[1];
                    r(b215, (byte) (b215 | 8), b215, objArr511);
                    objE10 = com.assaabloy.mobilekeys.api.internal.e.a(i1011, iIndexOf10, offsetBefore4, 1663354293, false, (String) objArr511[0], null);
                }
                ((Field) objE10).set(null, lValueOf13);
                o = (m + 45) % 128;
                objArr5 = objArr4111;
            }
            i12 = ((int[]) objArr5[r9])[0];
            i13 = ((int[]) objArr5[4])[0];
            if (i13 == i12) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add((String) objArr5[5]);
                arrayList2.add((String) objArr5[3]);
                arrayList2.add((String) objArr5[7]);
                arrayList2.add((String) objArr5[1]);
                arrayList2.add((String) objArr5[0]);
                arrayList2.add((String) objArr5[c3]);
                arrayList2.add((String) objArr5[2]);
                throw new RuntimeException(String.valueOf(i13));
            }
            Object[] objArr512 = new Object[10];
            objArr512[4] = new int[]{i107};
            objArr512[r9] = new int[]{i108};
            objArr512[9] = new int[1];
            int i1012 = ((int[]) objArr5[9])[0];
            int i1013 = ((int[]) objArr5[4])[0];
            int i1014 = ((int[]) objArr5[r9])[0];
            String str111 = (String) objArr5[5];
            String str112 = (String) objArr5[3];
            String str113 = (String) objArr5[7];
            String str114 = (String) objArr5[1];
            String str115 = (String) objArr5[0];
            String str116 = (String) objArr5[c3];
            String str117 = (String) objArr5[2];
            objArr512[5] = str111;
            objArr512[3] = str112;
            objArr512[7] = str113;
            objArr512[1] = str114;
            objArr512[0] = str115;
            objArr512[c3] = str116;
            objArr512[2] = str117;
            int startUptimeMillis4 = (int) Process.getStartUptimeMillis();
            int i1015 = i1012 + (((~((-738698884) | startUptimeMillis4)) | 585502588) * 398) + 218734408 + (((~((~startUptimeMillis4) | (-738698884))) | 585502588) * 398);
            int i112 = (i1015 << 13) ^ i1015;
            int i113 = i112 ^ (i112 >>> 17);
            ((int[]) objArr512[9])[0] = i113 ^ (i113 << 5);
            return BigIntegers.asUnsignedByteArray(32, this.i.getD());
        } catch (Throwable th3) {
            Throwable cause2 = th3.getCause();
            if (cause2 != null) {
                throw cause2;
            }
            throw th3;
        }
        c2 = 190;
        Object[] objArr60 = new Object[1];
        q("楨\ued70業\uddbaꧤ\uaad1逫儬鮩嚗쥾㪋\u009eૢᡒ텄ꭃ쌬地䩧䏌\ue2b0\uf625ꔆꎞꀙ", Drawable.resolveOpacity(0, 0) + 26, objArr60);
        Class<?> cls14 = Class.forName(((String) objArr60[0]).intern());
        Object[] objArr61 = new Object[1];
        p("戊ᮏ鄽ຢ葀㷘뭯ㄭ꺁\u2432\uddbb孑탮乿쐗綝זּ烄", MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 31124, objArr61);
        applicationContext = (Context) cls14.getMethod(((String) objArr61[0]).intern(), null).invoke(null, null);
        if (applicationContext != null) {
            if (applicationContext instanceof ContextWrapper) {
                int i114 = m + 5;
                o = i114 % 128;
                if (i114 % 2 == 0) {
                    int i115 = 57 / 0;
                    if (((ContextWrapper) applicationContext).getBaseContext() != null) {
                        applicationContext = applicationContext.getApplicationContext();
                    } else {
                        applicationContext = null;
                    }
                } else if (((ContextWrapper) applicationContext).getBaseContext() != null) {
                    applicationContext = applicationContext.getApplicationContext();
                } else {
                    applicationContext = null;
                }
            } else {
                applicationContext = applicationContext.getApplicationContext();
            }
        }
        iIntValue = ((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue();
        o = (m + 21) % 128;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0a74  */
    /* JADX WARN: Code duplicated, block: B:119:0x0cbb  */
    /* JADX WARN: Code duplicated, block: B:123:0x0d36  */
    /* JADX WARN: Code duplicated, block: B:124:0x0d71  */
    /* JADX WARN: Code duplicated, block: B:129:0x0d98  */
    /* JADX WARN: Code duplicated, block: B:146:0x1001  */
    /* JADX WARN: Code duplicated, block: B:148:0x103f  */
    /* JADX WARN: Code duplicated, block: B:154:0x1057  */
    /* JADX WARN: Code duplicated, block: B:158:0x10e9  */
    /* JADX WARN: Code duplicated, block: B:160:0x10f2  */
    /* JADX WARN: Code duplicated, block: B:165:0x114c  */
    /* JADX WARN: Code duplicated, block: B:73:0x0814  */
    /* JADX WARN: Code duplicated, block: B:83:0x093b  */
    /* JADX WARN: Code duplicated, block: B:85:0x093f  */
    /* JADX WARN: Code duplicated, block: B:88:0x0951  */
    /* JADX WARN: Code duplicated, block: B:89:0x095b  */
    /* JADX WARN: Code duplicated, block: B:93:0x0a03  */
    /* JADX WARN: Code duplicated, block: B:95:0x0a14  */
    /* JADX WARN: Type inference failed for: r6v36, types: [boolean, int] */
    @Override // com.assaabloy.seos.access.crypto.EccPrivateKey
    public EcdsaSignature sign(byte[] bArr) throws Throwable {
        int i;
        Object[] objArr;
        Object[] objArr2;
        int i2;
        Object[] objArr3;
        Object[] objArr4;
        int i3;
        char c2;
        char c3;
        Context applicationContext;
        Object[] objArr5;
        Object objE;
        Object objE2;
        Object[] objArr6;
        int i4;
        Object[] objArr7;
        Object objE3;
        Object objE4;
        Object[] objArr8;
        int i5;
        Context applicationContext2;
        Object[] objArr9;
        Object[] objArr10;
        Object objE5;
        Object objE6;
        char c4;
        Integer num = 0;
        Object[] objArr11 = new Object[1];
        p("戈维寫㓂ᇊ\uf2bf쾿꣢薞暑䌹屋㥴ᩍ\uf757퀱괴踉欓䐏\u20f6㷭", 7411 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), objArr11);
        String strIntern = ((String) objArr11[0]).intern();
        Object[] objArr12 = new Object[1];
        q("油紶鮩嚗诬鞙ꃽꜜ摶ؒ抄뗺熈쀯曇埿", ((Process.getThreadPriority(0) + 20) >> 6) + 15, objArr12);
        String strIntern2 = ((String) objArr12[0]).intern();
        Object[] objArr13 = new Object[1];
        q("唣崙\ue4d7잯䠛拄楨\ued70䣇냨\uf7e1⺵낛ﻒ\uf39f짓", 15 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING), objArr13);
        String strIntern3 = ((String) objArr13[0]).intern();
        Object[] objArr14 = new Object[1];
        q("㈂ꅥꤦ\ue70aᡒ텄地䩧\udee0\u0a4a幺㎆뚍ԙ췞\ua638", 16 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), objArr14);
        String strIntern4 = ((String) objArr14[0]).intern();
        Object objE7 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
        if (objE7 == null) {
            int i10 = (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 1217;
            int iIndexOf = 18 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0);
            char mirror = (char) ('0' - AndroidCharacter.getMirror('0'));
            byte b2 = (byte) 0;
            Object[] objArr15 = new Object[1];
            r(b2, (byte) (b2 | 8), b2, objArr15);
            objE7 = com.assaabloy.mobilekeys.api.internal.e.a(i10, iIndexOf, mirror, 1663354293, false, (String) objArr15[0], null);
        }
        long j2 = ((Field) objE7).getLong(null);
        Class cls = Integer.TYPE;
        if (j2 == -1 || j2 + 1877 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            i = 2;
            try {
                Object[] objArr16 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), num, -182109234};
                Object objE8 = com.assaabloy.mobilekeys.api.internal.e.e(249143945);
                if (objE8 == null) {
                    int iKeyCodeFromString = 1217 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING);
                    int iRed = 19 - Color.red(0);
                    char touchSlop = (char) (ViewConfiguration.getTouchSlop() >> 8);
                    byte b3 = (byte) 0;
                    Object[] objArr17 = new Object[1];
                    r(b3, (byte) (b3 | 7), b3, objArr17);
                    objE8 = com.assaabloy.mobilekeys.api.internal.e.a(iKeyCodeFromString, iRed, touchSlop, -1463968880, false, (String) objArr17[0], new Class[]{cls, cls, cls});
                }
                objArr = (Object[]) ((Method) objE8).invoke(null, objArr16);
                Object objE9 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
                if (objE9 == null) {
                    int i11 = (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 1216;
                    int windowTouchSlop = (ViewConfiguration.getWindowTouchSlop() >> 8) + 19;
                    char gidForName = (char) (Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 1);
                    byte length = (byte) $$a.length;
                    Object[] objArr18 = new Object[1];
                    r((byte) 0, length, (byte) (length - 4), objArr18);
                    objE9 = com.assaabloy.mobilekeys.api.internal.e.a(i11, windowTouchSlop, gidForName, 1662870441, false, (String) objArr18[0], null);
                }
                ((Field) objE9).set(null, objArr);
                try {
                    Long lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    Object objE10 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
                    if (objE10 == null) {
                        int iNormalizeMetaState = 1217 - KeyEvent.normalizeMetaState(0);
                        int iRgb = Color.rgb(0, 0, 0) + 16777235;
                        char c5 = (char) ((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) - 1);
                        byte b4 = (byte) 0;
                        Object[] objArr19 = new Object[1];
                        r(b4, (byte) (b4 | 8), b4, objArr19);
                        objE10 = com.assaabloy.mobilekeys.api.internal.e.a(iNormalizeMetaState, iRgb, c5, 1663354293, false, (String) objArr19[0], null);
                    }
                    ((Field) objE10).set(null, lValueOf);
                } catch (Exception unused) {
                    throw new RuntimeException();
                }
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th2;
            }
        } else {
            Object objE11 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
            if (objE11 == null) {
                int i12 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1217;
                int iAlpha = Color.alpha(0) + 19;
                char cIndexOf = (char) ((-1) - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'));
                byte length2 = (byte) $$a.length;
                i = 2;
                c4 = 0;
                Object[] objArr20 = new Object[1];
                r((byte) 0, length2, (byte) (length2 - 4), objArr20);
                objE11 = com.assaabloy.mobilekeys.api.internal.e.a(i12, iAlpha, cIndexOf, 1662870441, false, (String) objArr20[0], null);
            } else {
                c4 = 0;
                i = 2;
            }
            Object[] objArr21 = (Object[]) ((Field) objE11).get(null);
            objArr = new Object[10];
            int[] iArr = new int[1];
            objArr[4] = iArr;
            int[] iArr2 = new int[1];
            objArr[8] = iArr2;
            objArr[9] = new int[1];
            int i13 = ((int[]) objArr21[4])[c4];
            int i14 = ((int[]) objArr21[8])[c4];
            String str = (String) objArr21[5];
            String str2 = (String) objArr21[3];
            String str3 = (String) objArr21[7];
            String str4 = (String) objArr21[1];
            String str5 = (String) objArr21[c4];
            String str6 = (String) objArr21[r7];
            String str7 = (String) objArr21[i];
            iArr[c4] = i13;
            iArr2[c4] = i14;
            objArr[5] = str;
            objArr[3] = str2;
            objArr[7] = str3;
            objArr[1] = str4;
            objArr[c4] = str5;
            objArr[6] = str6;
            objArr[i] = str7;
            int iIdentityHashCode = System.identityHashCode(this);
            int i15 = ~iIdentityHashCode;
            int i16 = ((((-1779665060) + (((~((-287334659) | i15)) | 701034368) * (-90))) + (((~((-287334659) | iIdentityHashCode)) | (-971566979)) * (-45))) + ((((~(iIdentityHashCode | (-701034369))) | (-287334659)) | (~(i15 | 701034368))) * 45)) - 182109234;
            int i17 = i16 ^ (i16 << 13);
            int i18 = i17 ^ (i17 >>> 17);
            ((int[]) objArr[9])[c4] = i18 ^ (i18 << 5);
        }
        int i19 = ((int[]) objArr[8])[0];
        int i20 = ((int[]) objArr[4])[0];
        if (i20 == i19) {
            objArr2 = new Object[10];
            objArr2[4] = new int[]{i};
            objArr2[8] = new int[]{i};
            objArr2[9] = new int[1];
            int i21 = ((int[]) objArr[9])[0];
            int i22 = ((int[]) objArr[4])[0];
            int i23 = ((int[]) objArr[8])[0];
            String str8 = (String) objArr[5];
            String str9 = (String) objArr[3];
            String str10 = (String) objArr[7];
            String str11 = (String) objArr[1];
            String str12 = (String) objArr[0];
            String str13 = (String) objArr[r7];
            String str14 = (String) objArr[i];
            objArr2[5] = str8;
            objArr2[3] = str9;
            objArr2[7] = str10;
            objArr2[1] = str11;
            objArr2[0] = str12;
            objArr2[r7] = str13;
            objArr2[i] = str14;
            int iIdentityHashCode2 = System.identityHashCode(this);
            int i24 = ~iIdentityHashCode2;
            int i25 = (~(33199917 | i24)) | 1006723216;
            int i26 = ~(iIdentityHashCode2 | (-18354190));
            int i27 = i21 + ((i25 | i26) * (-252)) + 1279548994 + ((i26 | (~(i24 | 1039923133))) * 252);
            int i28 = (i27 << 13) ^ i27;
            int i29 = i28 ^ (i28 >>> 17);
            ((int[]) objArr2[9])[0] = i29 ^ (i29 << 5);
            i2 = 0;
        } else {
            ArrayList arrayList = new ArrayList();
            arrayList.add((String) objArr[5]);
            arrayList.add((String) objArr[3]);
            arrayList.add((String) objArr[7]);
            arrayList.add((String) objArr[1]);
            arrayList.add((String) objArr[0]);
            arrayList.add((String) objArr[r7]);
            arrayList.add((String) objArr[i]);
            int[] iArr3 = new int[i20];
            int i30 = i20 - 1;
            iArr3[i30] = 1;
            Toast.makeText((Context) null, iArr3[((i20 * i30) % 2) - 1], 1).show();
            objArr2 = new Object[10];
            objArr2[4] = new int[]{i};
            objArr2[8] = new int[]{i};
            objArr2[9] = new int[1];
            int i31 = ((int[]) objArr[9])[0];
            int i32 = ((int[]) objArr[4])[0];
            int i33 = ((int[]) objArr[8])[0];
            String str15 = (String) objArr[5];
            String str16 = (String) objArr[3];
            String str17 = (String) objArr[7];
            String str18 = (String) objArr[1];
            String str19 = (String) objArr[0];
            String str20 = (String) objArr[r7];
            String str21 = (String) objArr[i];
            objArr2[5] = str15;
            objArr2[3] = str16;
            objArr2[7] = str17;
            objArr2[1] = str18;
            objArr2[0] = str19;
            objArr2[r7] = str20;
            objArr2[i] = str21;
            int iIdentityHashCode3 = System.identityHashCode(this);
            int i34 = i31 + (-1308715966) + (((~((-16802308) | (~iIdentityHashCode3))) | (~(971566719 | iIdentityHashCode3))) * (-272)) + (((~((-568913536) | iIdentityHashCode3)) | 552111228) * (-272)) + (((~(iIdentityHashCode3 | 568913535)) | 419455491) * 272);
            int i35 = (i34 << 13) ^ i34;
            int i36 = i35 ^ (i35 >>> 17);
            i2 = 0;
            ((int[]) objArr2[9])[0] = i36 ^ (i36 << 5);
        }
        Object objE12 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
        if (objE12 == null) {
            int pressedStateDuration = (ViewConfiguration.getPressedStateDuration() >> 16) + 1293;
            int capsMode = TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, i2, i2) + 19;
            char bitsPerPixel = (char) (ImageFormat.getBitsPerPixel(i2) + 1);
            byte length3 = (byte) $$a.length;
            int i37 = i2;
            Object[] objArr22 = new Object[1];
            r((byte) i2, length3, (byte) (length3 - 4), objArr22);
            objE12 = com.assaabloy.mobilekeys.api.internal.e.a(pressedStateDuration, capsMode, bitsPerPixel, 844058451, false, (String) objArr22[i37], null);
        }
        long j3 = ((Field) objE12).getLong(null);
        if (j3 == -1 || j3 + 2039 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            int iIntValue = ((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue();
            Object[] objArr23 = new Object[i];
            objArr23[1] = -1299960582;
            objArr23[0] = Integer.valueOf(iIntValue);
            Object objE13 = com.assaabloy.mobilekeys.api.internal.e.e(1971195958);
            if (objE13 == null) {
                int capsMode2 = 1293 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                int iIndexOf2 = 18 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
                char jumpTapTimeout = (char) (ViewConfiguration.getJumpTapTimeout() >> 16);
                byte b5 = (byte) 0;
                Object[] objArr24 = new Object[1];
                r(b5, (byte) (b5 | 7), b5, objArr24);
                objE13 = com.assaabloy.mobilekeys.api.internal.e.a(capsMode2, iIndexOf2, jumpTapTimeout, -753260241, false, (String) objArr24[0], new Class[]{cls, cls});
            }
            objArr3 = (Object[]) ((Method) objE13).invoke(null, objArr23);
            Object objE14 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
            if (objE14 == null) {
                int i38 = (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1293;
                int i39 = (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 18;
                char c10 = (char) (1 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)));
                byte b10 = (byte) 0;
                Object[] objArr25 = new Object[1];
                r(b10, (byte) (b10 | 8), b10, objArr25);
                objE14 = com.assaabloy.mobilekeys.api.internal.e.a(i38, i39, c10, 899096927, false, (String) objArr25[0], null);
            }
            ((Field) objE14).set(null, objArr3);
            try {
                Long lValueOf2 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                Object objE15 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
                if (objE15 == null) {
                    int iResolveSizeAndState = 1293 - View.resolveSizeAndState(0, 0, 0);
                    int pressedStateDuration2 = 19 - (ViewConfiguration.getPressedStateDuration() >> 16);
                    char jumpTapTimeout2 = (char) (ViewConfiguration.getJumpTapTimeout() >> 16);
                    byte length4 = (byte) $$a.length;
                    Object[] objArr26 = new Object[1];
                    r((byte) 0, length4, (byte) (length4 - 4), objArr26);
                    objE15 = com.assaabloy.mobilekeys.api.internal.e.a(iResolveSizeAndState, pressedStateDuration2, jumpTapTimeout2, 844058451, false, (String) objArr26[0], null);
                }
                ((Field) objE15).set(null, lValueOf2);
            } catch (Exception unused2) {
                throw new RuntimeException();
            }
        } else {
            Object objE16 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
            if (objE16 == null) {
                int iResolveSize = 1293 - View.resolveSize(0, 0);
                int iKeyCodeFromString2 = KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 19;
                char c11 = (char) (1 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)));
                byte b11 = (byte) 0;
                Object[] objArr27 = new Object[1];
                r(b11, (byte) (b11 | 8), b11, objArr27);
                objE16 = com.assaabloy.mobilekeys.api.internal.e.a(iResolveSize, iKeyCodeFromString2, c11, 899096927, false, (String) objArr27[0], null);
            }
            Object[] objArr28 = (Object[]) ((Field) objE16).get(null);
            objArr3 = new Object[3];
            objArr3[0] = new int[]{i};
            objArr3[1] = new int[]{i};
            objArr3[i] = new int[1];
            int i40 = ((int[]) objArr28[0])[0];
            int i41 = ((int[]) objArr28[1])[0];
            int iMyUid = Process.myUid();
            int i42 = ~iMyUid;
            int i43 = (~(486484247 | i42)) | 587256960;
            int i44 = ~(iMyUid | (-3737620));
            int i45 = ((((i43 | i44) * (-252)) - 1751582100) + ((i44 | (~(i42 | 1073741207))) * 252)) - 1299960582;
            int i46 = (i45 << 13) ^ i45;
            int i47 = i46 ^ (i46 >>> 17);
            ((int[]) objArr3[i])[0] = i47 ^ (i47 << 5);
            objArr2 = objArr2;
            num = num;
        }
        int i48 = ((int[]) objArr3[1])[0];
        int i49 = ((int[]) objArr3[0])[0];
        if (i49 == i48) {
            objArr4 = new Object[]{new int[]{i}, new int[]{i}, new int[1]};
            int i50 = ((int[]) objArr3[2])[0];
            int i51 = ((int[]) objArr3[0])[0];
            int i52 = ((int[]) objArr3[1])[0];
            int iMyUid2 = Process.myUid();
            int i53 = (-1315536980) + (((~((-221059820) | iMyUid2)) | 84414593 | (~((-362459522) | iMyUid2))) * (-880));
            int i54 = (~((-221059820) | (~iMyUid2))) | 362459521;
            int i55 = ~(iMyUid2 | 221059819);
            int i56 = i50 + i53 + ((i54 | i55) * (-880)) + (i55 * 880);
            int i57 = (i56 << 13) ^ i56;
            int i58 = i57 ^ (i57 >>> 17);
            ((int[]) objArr4[2])[0] = i58 ^ (i58 << 5);
            i3 = 0;
        } else {
            int[] iArr4 = new int[i49];
            int i59 = i49 - 1;
            iArr4[i59] = 1;
            Toast.makeText((Context) null, iArr4[((i49 * i59) % 2) - 1], 1).show();
            objArr4 = new Object[]{new int[]{i}, new int[]{i}, new int[1]};
            int i60 = ((int[]) objArr3[2])[0];
            int i61 = ((int[]) objArr3[0])[0];
            int i62 = ((int[]) objArr3[1])[0];
            int iIdentityHashCode4 = System.identityHashCode(this);
            int i63 = ~iIdentityHashCode4;
            int i64 = i60 + 566132672 + (((~((-832965153) | i63)) | 249445811) * (-865)) + ((~(iIdentityHashCode4 | 832965152)) * 865) + (((~(249445811 | i63)) | (~(i63 | 832965152))) * 865);
            int i65 = (i64 << 13) ^ i64;
            int i66 = i65 ^ (i65 >>> 17);
            i3 = 0;
            ((int[]) objArr4[2])[0] = i66 ^ (i66 << 5);
        }
        Object objE17 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
        if (objE17 == null) {
            int iRed2 = Color.red(i3) + 1105;
            int pressedStateDuration3 = 18 - (ViewConfiguration.getPressedStateDuration() >> 16);
            char c12 = (char) (3187 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)));
            byte b12 = (byte) i3;
            Object[] objArr29 = new Object[1];
            r(b12, (byte) (b12 | 8), b12, objArr29);
            objE17 = com.assaabloy.mobilekeys.api.internal.e.a(iRed2, pressedStateDuration3, c12, -335408735, false, (String) objArr29[i3], null);
        }
        long j4 = ((Field) objE17).getLong(null);
        if (j4 != -1) {
            int i67 = o + 111;
            m = i67 % 128;
            if (i67 % 2 == 0 ? j4 + 1971 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue() : j4 / 1971 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                c2 = 190;
                c3 = 22;
                Object[] objArr30 = new Object[1];
                q("楨\ued70業\uddbaꧤ\uaad1逫儬鮩嚗쥾㪋\u009eૢᡒ텄ꭃ쌬地䩧䏌\ue2b0\uf625ꔆꎞꀙ", 26 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), objArr30);
                Class<?> cls2 = Class.forName(((String) objArr30[0]).intern());
                Object[] objArr31 = new Object[1];
                p("戊ᮏ鄽ຢ葀㷘뭯ㄭ꺁\u2432\uddbb孑탮乿쐗綝זּ烄", (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 31124, objArr31);
                applicationContext = (Context) cls2.getMethod(((String) objArr31[0]).intern(), null).invoke(null, null);
                if (applicationContext != null) {
                    if (applicationContext instanceof ContextWrapper) {
                        o = (m + 11) % 128;
                        if (((ContextWrapper) applicationContext).getBaseContext() != null) {
                            applicationContext = applicationContext.getApplicationContext();
                        } else {
                            m = (o + 69) % 128;
                            applicationContext = null;
                        }
                    } else {
                        applicationContext = applicationContext.getApplicationContext();
                    }
                }
                int iIntValue2 = ((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue();
                int i68 = (o + 99) % 128;
                m = i68;
                o = (i68 + 75) % 128;
                try {
                    Object[] objArr32 = {applicationContext, Integer.valueOf(iIntValue2), num, 180399624};
                    byte[] bArr2 = $$d;
                    byte b13 = (byte) (-bArr2[22]);
                    Object[] objArr33 = new Object[1];
                    s((byte) 45, b13, (short) (b13 | 320), objArr33);
                    Class<?> cls3 = Class.forName((String) objArr33[0]);
                    byte b14 = bArr2[190];
                    Object[] objArr34 = new Object[1];
                    s(b14, (byte) (b14 + 4), (short) 322, objArr34);
                    String str22 = (String) objArr34[0];
                    Object[] objArr35 = new Object[1];
                    u(new int[]{-267673131, -538330984, 239225690, -26555534, -1389135000, 1075266068, 318386255, -686992442, 1782354910, -572224026, 2059518915, 566294249}, (ViewConfiguration.getEdgeSlop() >> 16) + 23, objArr35);
                    objArr5 = (Object[]) cls3.getMethod(str22, Class.forName((String) objArr35[0]), cls, cls, cls).invoke(null, objArr32);
                    if (applicationContext != null) {
                        m = (o + 47) % 128;
                        objE = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                        if (objE == null) {
                            int scrollBarFadeDuration = 1105 - (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                            int iCombineMeasuredStates = View.combineMeasuredStates(0, 0) + 18;
                            char keyRepeatTimeout = (char) (3186 - (ViewConfiguration.getKeyRepeatTimeout() >> 16));
                            byte b15 = (byte) 0;
                            byte b16 = (byte) (b15 + 5);
                            Object[] objArr36 = new Object[1];
                            r(b15, b16, (byte) (b16 - 5), objArr36);
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(scrollBarFadeDuration, iCombineMeasuredStates, keyRepeatTimeout, -319531486, false, (String) objArr36[0], null);
                        }
                        ((Field) objE).set(null, objArr5);
                        try {
                            Long lValueOf3 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                            if (objE2 == null) {
                                int iAxisFromString = MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 1106;
                                int pressedStateDuration4 = (ViewConfiguration.getPressedStateDuration() >> 16) + 18;
                                char cBlue = (char) (Color.blue(0) + 3186);
                                byte b17 = (byte) 0;
                                Object[] objArr37 = new Object[1];
                                r(b17, (byte) (b17 | 8), b17, objArr37);
                                objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iAxisFromString, pressedStateDuration4, cBlue, -335408735, false, (String) objArr37[0], null);
                            }
                            ((Field) objE2).set(null, lValueOf3);
                        } catch (Exception unused3) {
                            throw new RuntimeException();
                        }
                    }
                } catch (Throwable th3) {
                    Throwable cause2 = th3.getCause();
                    if (cause2 != null) {
                        throw cause2;
                    }
                    throw th3;
                }
            } else {
                Object objE18 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                if (objE18 == null) {
                    int i69 = 1104 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1));
                    int iIndexOf3 = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 19;
                    char packedPositionGroup = (char) (3186 - ExpandableListView.getPackedPositionGroup(0L));
                    byte b18 = (byte) 0;
                    byte b19 = (byte) (b18 + 5);
                    c2 = 190;
                    c3 = 22;
                    Object[] objArr38 = new Object[1];
                    r(b18, b19, (byte) (b19 - 5), objArr38);
                    objE18 = com.assaabloy.mobilekeys.api.internal.e.a(i69, iIndexOf3, packedPositionGroup, -319531486, false, (String) objArr38[0], null);
                } else {
                    c2 = 190;
                    c3 = 22;
                }
                Object[] objArr39 = (Object[]) ((Field) objE18).get(null);
                objArr5 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                int i70 = ((int[]) objArr39[0])[0];
                int i71 = ((int[]) objArr39[1])[0];
                String str23 = (String) objArr39[2];
                int iIdentityHashCode5 = System.identityHashCode(this);
                int i72 = ~((-201331402) | iIdentityHashCode5);
                int i73 = ~iIdentityHashCode5;
                int i74 = 1108843129 + ((i72 | (~((-51437571) | i73))) * 497) + (((~(iIdentityHashCode5 | (-51437571))) | (~((-474944474) | i73)) | 273613072) * 497) + 180399624;
                int i75 = (i74 << 13) ^ i74;
                int i76 = i75 ^ (i75 >>> 17);
                ((int[]) objArr5[3])[0] = i76 ^ (i76 << 5);
            }
        } else {
            c2 = 190;
            c3 = 22;
            Object[] objArr310 = new Object[1];
            q("楨\ued70業\uddbaꧤ\uaad1逫儬鮩嚗쥾㪋\u009eૢᡒ텄ꭃ쌬地䩧䏌\ue2b0\uf625ꔆꎞꀙ", 26 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), objArr310);
            Class<?> cls4 = Class.forName(((String) objArr310[0]).intern());
            Object[] objArr311 = new Object[1];
            p("戊ᮏ鄽ຢ葀㷘뭯ㄭ꺁\u2432\uddbb孑탮乿쐗綝זּ烄", (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 31124, objArr311);
            applicationContext = (Context) cls4.getMethod(((String) objArr311[0]).intern(), null).invoke(null, null);
            if (applicationContext != null) {
                if (applicationContext instanceof ContextWrapper) {
                    o = (m + 11) % 128;
                    if (((ContextWrapper) applicationContext).getBaseContext() != null) {
                        applicationContext = applicationContext.getApplicationContext();
                    } else {
                        m = (o + 69) % 128;
                        applicationContext = null;
                    }
                } else {
                    applicationContext = applicationContext.getApplicationContext();
                }
            }
            int iIntValue3 = ((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue();
            int i610 = (o + 99) % 128;
            m = i610;
            o = (i610 + 75) % 128;
            Object[] objArr312 = {applicationContext, Integer.valueOf(iIntValue3), num, 180399624};
            byte[] bArr3 = $$d;
            byte b110 = (byte) (-bArr3[22]);
            Object[] objArr313 = new Object[1];
            s((byte) 45, b110, (short) (b110 | 320), objArr313);
            Class<?> cls5 = Class.forName((String) objArr313[0]);
            byte b111 = bArr3[190];
            Object[] objArr314 = new Object[1];
            s(b111, (byte) (b111 + 4), (short) 322, objArr314);
            String str24 = (String) objArr314[0];
            Object[] objArr315 = new Object[1];
            u(new int[]{-267673131, -538330984, 239225690, -26555534, -1389135000, 1075266068, 318386255, -686992442, 1782354910, -572224026, 2059518915, 566294249}, (ViewConfiguration.getEdgeSlop() >> 16) + 23, objArr315);
            objArr5 = (Object[]) cls5.getMethod(str24, Class.forName((String) objArr315[0]), cls, cls, cls).invoke(null, objArr312);
            if (applicationContext != null) {
                m = (o + 47) % 128;
                objE = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                if (objE == null) {
                    int scrollBarFadeDuration2 = 1105 - (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                    int iCombineMeasuredStates2 = View.combineMeasuredStates(0, 0) + 18;
                    char keyRepeatTimeout2 = (char) (3186 - (ViewConfiguration.getKeyRepeatTimeout() >> 16));
                    byte b112 = (byte) 0;
                    byte b113 = (byte) (b112 + 5);
                    Object[] objArr316 = new Object[1];
                    r(b112, b113, (byte) (b113 - 5), objArr316);
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(scrollBarFadeDuration2, iCombineMeasuredStates2, keyRepeatTimeout2, -319531486, false, (String) objArr316[0], null);
                }
                ((Field) objE).set(null, objArr5);
                Long lValueOf4 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                if (objE2 == null) {
                    int iAxisFromString2 = MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 1106;
                    int pressedStateDuration5 = (ViewConfiguration.getPressedStateDuration() >> 16) + 18;
                    char cBlue2 = (char) (Color.blue(0) + 3186);
                    byte b114 = (byte) 0;
                    Object[] objArr317 = new Object[1];
                    r(b114, (byte) (b114 | 8), b114, objArr317);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iAxisFromString2, pressedStateDuration5, cBlue2, -335408735, false, (String) objArr317[0], null);
                }
                ((Field) objE2).set(null, lValueOf4);
            }
        }
        int i77 = ((int[]) objArr5[1])[0];
        int i78 = ((int[]) objArr5[0])[0];
        if (i78 == i77) {
            objArr6 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
            int i79 = ((int[]) objArr5[3])[0];
            int i80 = ((int[]) objArr5[0])[0];
            int i81 = ((int[]) objArr5[1])[0];
            String str25 = (String) objArr5[2];
            int iIdentityHashCode6 = System.identityHashCode(this);
            int i82 = i79 + ((((~((-51169569) | iIdentityHashCode6)) | (-799854592)) * 501) - 2138211580) + ((~((~iIdentityHashCode6) | (-51169569))) * 501);
            int i83 = (i82 << 13) ^ i82;
            int i84 = i83 ^ (i83 >>> 17);
            i4 = 0;
            ((int[]) objArr6[3])[0] = i84 ^ (i84 << 5);
        } else {
            Toast.makeText((Context) null, i78 / (((i78 - 1) * i78) % 2), 0).show();
            objArr6 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
            int i85 = ((int[]) objArr5[3])[0];
            int i86 = ((int[]) objArr5[0])[0];
            int i87 = ((int[]) objArr5[1])[0];
            String str26 = (String) objArr5[2];
            int i88 = ~((~Process.myUid()) | (-321730010));
            int i89 = i85 + (((-1068318208) | i88) * (-970)) + 1205090984 + ((i88 | 746588198) * 970);
            int i90 = (i89 << 13) ^ i89;
            int i91 = i90 ^ (i90 >>> 17);
            i4 = 0;
            ((int[]) objArr6[3])[0] = i91 ^ (i91 << 5);
        }
        Object objE19 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
        if (objE19 == null) {
            int iIndexOf4 = 1104 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i4, i4);
            int longPressTimeout = 18 - (ViewConfiguration.getLongPressTimeout() >> 16);
            char cRed = (char) (Color.red(i4) + 3186);
            byte b20 = (byte) i4;
            Object[] objArr40 = new Object[1];
            r(b20, (byte) (b20 | 6), b20, objArr40);
            objE19 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf4, longPressTimeout, cRed, -320442717, false, (String) objArr40[i4], null);
        }
        long j5 = ((Field) objE19).getLong(null);
        if (j5 != -1) {
            o = (m + 73) % 128;
            if (j5 + 1931 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                Object objE20 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                if (objE20 == null) {
                    int maximumFlingVelocity = (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 1105;
                    int iIndexOf5 = 17 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0');
                    char keyRepeatDelay = (char) (3186 - (ViewConfiguration.getKeyRepeatDelay() >> 16));
                    byte b21 = (byte) 0;
                    byte b22 = b21;
                    Object[] objArr41 = new Object[1];
                    r(b21, b22, b22, objArr41);
                    objE20 = com.assaabloy.mobilekeys.api.internal.e.a(maximumFlingVelocity, iIndexOf5, keyRepeatDelay, -323822119, false, (String) objArr41[0], null);
                }
                Object[] objArr42 = (Object[]) ((Field) objE20).get(null);
                objArr7 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                int i92 = ((int[]) objArr42[0])[0];
                int i93 = ((int[]) objArr42[1])[0];
                String str27 = (String) objArr42[2];
                int i94 = ~((int) Process.getStartUptimeMillis());
                int i95 = (((-1525911202) + (((~(109256564 | i94)) | (-836970010)) * (-983))) + (((~(i94 | (-836970010))) | 8586768) * 983)) - 1996838779;
                int i96 = (i95 << 13) ^ i95;
                int i97 = i96 ^ (i96 >>> 17);
                ((int[]) objArr7[3])[0] = i97 ^ (i97 << 5);
                objArr4 = objArr4;
            } else {
                Object[] objArr43 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), -1996838779};
                Object[] objArr44 = new Object[1];
                q("랁浟⛰\ue041ତ鶆҃支\ue008甝\u17feළ\ue41f큓诬鞙\ufb0c\ue0cc\ueeb0\uf262ຽ붰ᆒ篵䏌\ue9b3䪋䋰柕⣢裞濮䤼\uda9f鴏䲺ⷚ縝\uf17b맰ᩲ➦뙽ꏈ﹉ꉞ", TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 47, objArr44);
                Class<?> cls6 = Class.forName(((String) objArr44[0]).intern());
                byte[] bArr4 = $$d;
                Object[] objArr45 = new Object[1];
                s(bArr4[c2], bArr4[72], (short) 440, objArr45);
                objArr7 = (Object[]) cls6.getMethod((String) objArr45[0], cls, cls).invoke(null, objArr43);
                objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                if (objE3 == null) {
                    int capsMode3 = TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 1105;
                    int i98 = 18 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                    char scrollBarSize = (char) ((ViewConfiguration.getScrollBarSize() >> 8) + 3186);
                    byte b23 = (byte) 0;
                    byte b24 = b23;
                    Object[] objArr46 = new Object[1];
                    r(b23, b24, b24, objArr46);
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(capsMode3, i98, scrollBarSize, -323822119, false, (String) objArr46[0], null);
                }
                ((Field) objE3).set(null, objArr7);
                try {
                    Long lValueOf5 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                    if (objE4 == null) {
                        int jumpTapTimeout3 = (ViewConfiguration.getJumpTapTimeout() >> 16) + 1105;
                        int iIndexOf6 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 18;
                        char c13 = (char) ((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 3186);
                        byte b25 = (byte) 0;
                        Object[] objArr47 = new Object[1];
                        r(b25, (byte) (b25 | 6), b25, objArr47);
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(jumpTapTimeout3, iIndexOf6, c13, -320442717, false, (String) objArr47[0], null);
                    }
                    ((Field) objE4).set(null, lValueOf5);
                } catch (Exception unused4) {
                    throw new RuntimeException();
                }
            }
        } else {
            Object[] objArr48 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), -1996838779};
            Object[] objArr49 = new Object[1];
            q("랁浟⛰\ue041ତ鶆҃支\ue008甝\u17feළ\ue41f큓诬鞙\ufb0c\ue0cc\ueeb0\uf262ຽ붰ᆒ篵䏌\ue9b3䪋䋰柕⣢裞濮䤼\uda9f鴏䲺ⷚ縝\uf17b맰ᩲ➦뙽ꏈ﹉ꉞ", TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 47, objArr49);
            Class<?> cls7 = Class.forName(((String) objArr49[0]).intern());
            byte[] bArr5 = $$d;
            Object[] objArr410 = new Object[1];
            s(bArr5[c2], bArr5[72], (short) 440, objArr410);
            objArr7 = (Object[]) cls7.getMethod((String) objArr410[0], cls, cls).invoke(null, objArr48);
            objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
            if (objE3 == null) {
                int capsMode4 = TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 1105;
                int i99 = 18 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                char scrollBarSize2 = (char) ((ViewConfiguration.getScrollBarSize() >> 8) + 3186);
                byte b26 = (byte) 0;
                byte b27 = b26;
                Object[] objArr411 = new Object[1];
                r(b26, b27, b27, objArr411);
                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(capsMode4, i99, scrollBarSize2, -323822119, false, (String) objArr411[0], null);
            }
            ((Field) objE3).set(null, objArr7);
            Long lValueOf6 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
            objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
            if (objE4 == null) {
                int jumpTapTimeout4 = (ViewConfiguration.getJumpTapTimeout() >> 16) + 1105;
                int iIndexOf7 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 18;
                char c14 = (char) ((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 3186);
                byte b28 = (byte) 0;
                Object[] objArr412 = new Object[1];
                r(b28, (byte) (b28 | 6), b28, objArr412);
                objE4 = com.assaabloy.mobilekeys.api.internal.e.a(jumpTapTimeout4, iIndexOf7, c14, -320442717, false, (String) objArr412[0], null);
            }
            ((Field) objE4).set(null, lValueOf6);
        }
        int i100 = ((int[]) objArr7[1])[0];
        int i101 = ((int[]) objArr7[0])[0];
        if (i101 == i100) {
            objArr8 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
            int i102 = ((int[]) objArr7[3])[0];
            int i103 = ((int[]) objArr7[0])[0];
            int i104 = ((int[]) objArr7[1])[0];
            String str28 = (String) objArr7[2];
            int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
            int i105 = ~iElapsedRealtime;
            int i106 = i102 + (((~(iElapsedRealtime | 641886703)) | (~((-85826742) | i105))) * 959) + 1413273257 + (((~((-85826742) | iElapsedRealtime)) | (~(i105 | 641886703))) * 959);
            int i107 = (i106 << 13) ^ i106;
            int i108 = i107 ^ (i107 >>> 17);
            ((int[]) objArr8[3])[0] = i108 ^ (i108 << 5);
            i5 = 0;
        } else {
            new ArrayList().add((String) objArr7[2]);
            Toast.makeText((Context) null, i101 / (((i101 - 1) * i101) % 2), 0).show();
            objArr8 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
            int i109 = ((int[]) objArr7[3])[0];
            int i110 = ((int[]) objArr7[0])[0];
            int i111 = ((int[]) objArr7[1])[0];
            String str29 = (String) objArr7[2];
            int iIdentityHashCode7 = System.identityHashCode(this);
            int i112 = i109 + ((((-1051949852) + (((~((-461844811) | iIdentityHashCode7)) | 192942410) * 1504)) + ((~(iIdentityHashCode7 | (-268902401))) * (-1504))) - 642912512);
            int i113 = (i112 << 13) ^ i112;
            int i114 = i113 ^ (i113 >>> 17);
            i5 = 0;
            ((int[]) objArr8[3])[0] = i114 ^ (i114 << 5);
        }
        Object objE21 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
        if (objE21 == null) {
            int iResolveSizeAndState2 = View.resolveSizeAndState(i5, i5, i5) + 1105;
            int scrollBarFadeDuration3 = (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 18;
            char bitsPerPixel2 = (char) (ImageFormat.getBitsPerPixel(i5) + 3187);
            byte b29 = (byte) i5;
            Object[] objArr50 = new Object[1];
            r(b29, (byte) (b29 | 7), b29, objArr50);
            objE21 = com.assaabloy.mobilekeys.api.internal.e.a(iResolveSizeAndState2, scrollBarFadeDuration3, bitsPerPixel2, -334464736, false, (String) objArr50[i5], null);
        }
        long j10 = ((Field) objE21).getLong(null);
        if (j10 != -1) {
            o = (m + 29) % 128;
            if (j10 + 1982 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                Object objE22 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                if (objE22 == null) {
                    int scrollDefaultDelay = (ViewConfiguration.getScrollDefaultDelay() >> 16) + 1105;
                    int threadPriority = ((Process.getThreadPriority(0) + 20) >> 6) + 18;
                    char offsetAfter = (char) (TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 3186);
                    byte length5 = (byte) $$a.length;
                    Object[] objArr51 = new Object[1];
                    r((byte) 0, length5, (byte) (length5 - 4), objArr51);
                    objE22 = com.assaabloy.mobilekeys.api.internal.e.a(scrollDefaultDelay, threadPriority, offsetAfter, -319111259, false, (String) objArr51[0], null);
                }
                Object[] objArr52 = (Object[]) ((Field) objE22).get(null);
                objArr10 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                int i115 = ((int[]) objArr52[0])[0];
                int i116 = ((int[]) objArr52[1])[0];
                String str30 = (String) objArr52[2];
                int iNextInt = new Random().nextInt(1796785054);
                int i117 = ~iNextInt;
                int i118 = (((245145540 + (((~((-105794365) | i117)) | (~((-621919081) | iNextInt))) * 217)) + (((~(iNextInt | (-105794365))) | 67111720) * 217)) + (((~((-621919081) | i117)) | 105794364) * 217)) - 1558708074;
                int i119 = (i118 << 13) ^ i118;
                int i120 = i119 ^ (i119 >>> 17);
                ((int[]) objArr10[3])[0] = i120 ^ (i120 << 5);
            } else {
                Object[] objArr53 = new Object[1];
                q("楨\ued70業\uddbaꧤ\uaad1逫儬鮩嚗쥾㪋\u009eૢᡒ텄ꭃ쌬地䩧䏌\ue2b0\uf625ꔆꎞꀙ", 26 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0), objArr53);
                Class<?> cls8 = Class.forName(((String) objArr53[0]).intern());
                Object[] objArr54 = new Object[1];
                p("戊ᮏ鄽ຢ葀㷘뭯ㄭ꺁\u2432\uddbb孑탮乿쐗綝זּ烄", KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 31123, objArr54);
                applicationContext2 = (Context) cls8.getMethod(((String) objArr54[0]).intern(), null).invoke(null, null);
                if (applicationContext2 != null) {
                    o = (m + 75) % 128;
                    if ((applicationContext2 instanceof ContextWrapper) || ((ContextWrapper) applicationContext2).getBaseContext() != null) {
                        applicationContext2 = applicationContext2.getApplicationContext();
                    } else {
                        applicationContext2 = null;
                    }
                }
                Object[] objArr55 = {applicationContext2, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), -1558708074};
                byte[] bArr6 = $$d;
                Object[] objArr56 = new Object[1];
                s((byte) 51, (byte) (-bArr6[c3]), (short) 277, objArr56);
                Class<?> cls9 = Class.forName((String) objArr56[0]);
                Object[] objArr57 = new Object[1];
                s(bArr6[c2], bArr6[72], (short) 440, objArr57);
                String str31 = (String) objArr57[0];
                Object[] objArr58 = new Object[1];
                u(new int[]{-267673131, -538330984, 239225690, -26555534, -1389135000, 1075266068, 318386255, -686992442, 1782354910, -572224026, 2059518915, 566294249}, TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 23, objArr58);
                objArr9 = (Object[]) cls9.getMethod(str31, Class.forName((String) objArr58[0]), cls, cls).invoke(null, objArr55);
                if (applicationContext2 != null) {
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                    if (objE5 == null) {
                        int edgeSlop = 1105 - (ViewConfiguration.getEdgeSlop() >> 16);
                        int i121 = 18 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
                        char cLastIndexOf = (char) (3185 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0));
                        byte length6 = (byte) $$a.length;
                        Object[] objArr59 = new Object[1];
                        r((byte) 0, length6, (byte) (length6 - 4), objArr59);
                        objE5 = com.assaabloy.mobilekeys.api.internal.e.a(edgeSlop, i121, cLastIndexOf, -319111259, false, (String) objArr59[0], null);
                    }
                    ((Field) objE5).set(null, objArr9);
                    try {
                        Long lValueOf7 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        objE6 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                        if (objE6 == null) {
                            int scrollDefaultDelay2 = (ViewConfiguration.getScrollDefaultDelay() >> 16) + 1105;
                            int iMyPid = (Process.myPid() >> 22) + 18;
                            char c15 = (char) (3187 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)));
                            byte b30 = (byte) 0;
                            Object[] objArr60 = new Object[1];
                            r(b30, (byte) (b30 | 7), b30, objArr60);
                            objE6 = com.assaabloy.mobilekeys.api.internal.e.a(scrollDefaultDelay2, iMyPid, c15, -334464736, false, (String) objArr60[0], null);
                        }
                        ((Field) objE6).set(null, lValueOf7);
                    } catch (Exception unused5) {
                        throw new RuntimeException();
                    }
                }
                objArr10 = objArr9;
            }
        } else {
            Object[] objArr510 = new Object[1];
            q("楨\ued70業\uddbaꧤ\uaad1逫儬鮩嚗쥾㪋\u009eૢᡒ텄ꭃ쌬地䩧䏌\ue2b0\uf625ꔆꎞꀙ", 26 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0), objArr510);
            Class<?> cls10 = Class.forName(((String) objArr510[0]).intern());
            Object[] objArr511 = new Object[1];
            p("戊ᮏ鄽ຢ葀㷘뭯ㄭ꺁\u2432\uddbb孑탮乿쐗綝זּ烄", KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 31123, objArr511);
            applicationContext2 = (Context) cls10.getMethod(((String) objArr511[0]).intern(), null).invoke(null, null);
            if (applicationContext2 != null) {
                o = (m + 75) % 128;
                if (applicationContext2 instanceof ContextWrapper) {
                    applicationContext2 = applicationContext2.getApplicationContext();
                } else {
                    applicationContext2 = applicationContext2.getApplicationContext();
                }
            }
            Object[] objArr512 = {applicationContext2, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), -1558708074};
            byte[] bArr7 = $$d;
            Object[] objArr513 = new Object[1];
            s((byte) 51, (byte) (-bArr7[c3]), (short) 277, objArr513);
            Class<?> cls11 = Class.forName((String) objArr513[0]);
            Object[] objArr514 = new Object[1];
            s(bArr7[c2], bArr7[72], (short) 440, objArr514);
            String str32 = (String) objArr514[0];
            Object[] objArr515 = new Object[1];
            u(new int[]{-267673131, -538330984, 239225690, -26555534, -1389135000, 1075266068, 318386255, -686992442, 1782354910, -572224026, 2059518915, 566294249}, TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 23, objArr515);
            objArr9 = (Object[]) cls11.getMethod(str32, Class.forName((String) objArr515[0]), cls, cls).invoke(null, objArr512);
            if (applicationContext2 != null) {
                objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                if (objE5 == null) {
                    int edgeSlop2 = 1105 - (ViewConfiguration.getEdgeSlop() >> 16);
                    int i122 = 18 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
                    char cLastIndexOf2 = (char) (3185 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0));
                    byte length7 = (byte) $$a.length;
                    Object[] objArr516 = new Object[1];
                    r((byte) 0, length7, (byte) (length7 - 4), objArr516);
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(edgeSlop2, i122, cLastIndexOf2, -319111259, false, (String) objArr516[0], null);
                }
                ((Field) objE5).set(null, objArr9);
                Long lValueOf8 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                objE6 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                if (objE6 == null) {
                    int scrollDefaultDelay3 = (ViewConfiguration.getScrollDefaultDelay() >> 16) + 1105;
                    int iMyPid2 = (Process.myPid() >> 22) + 18;
                    char c16 = (char) (3187 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)));
                    byte b31 = (byte) 0;
                    Object[] objArr61 = new Object[1];
                    r(b31, (byte) (b31 | 7), b31, objArr61);
                    objE6 = com.assaabloy.mobilekeys.api.internal.e.a(scrollDefaultDelay3, iMyPid2, c16, -334464736, false, (String) objArr61[0], null);
                }
                ((Field) objE6).set(null, lValueOf8);
            }
            objArr10 = objArr9;
        }
        if (((int[]) objArr10[0])[0] != ((int[]) objArr10[1])[0]) {
            throw null;
        }
        o = (m + 7) % 128;
        Object[] objArr62 = {new int[]{i}, new int[]{i}, str, new int[1]};
        int i123 = ((int[]) objArr10[3])[0];
        int i124 = ((int[]) objArr10[0])[0];
        int i125 = ((int[]) objArr10[1])[0];
        String str33 = (String) objArr10[2];
        int iIdentityHashCode8 = System.identityHashCode(this);
        int i126 = ~iIdentityHashCode8;
        int i127 = i123 + 683415790 + (((~(78519617 | i126)) | (-883834856)) * 98) + (((~(i126 | (-806233063))) | 78519617 | (~(806233062 | iIdentityHashCode8))) * (-49)) + (((~(iIdentityHashCode8 | 78519617)) | 77601793) * 49);
        int i128 = (i127 << 13) ^ i127;
        int i129 = i128 ^ (i128 >>> 17);
        ((int[]) objArr62[3])[0] = i129 ^ (i129 << 5);
        DSADigestSigner dSADigestSigner = new DSADigestSigner(new ECDSASigner(), new SHA256Digest());
        int i130 = ((int[]) objArr2[9])[0];
        int i131 = i130 * i130;
        int i132 = -(878324269 * i130);
        int i133 = (i131 ^ i132) + ((i131 & i132) << 1);
        int i134 = -(i130 * (-1746525351));
        int i135 = ((i133 | i134) << 1) - (i134 ^ i133);
        int i136 = (i135 ^ 446593161) + ((446593161 & i135) << 1);
        int i137 = ((i136 >> 16) - 131071) / 65536;
        int i138 = (i137 ^ 1) + ((i137 & 1) << 1);
        int i139 = ((i136 | i138) << 1) - (i138 ^ i136);
        int i140 = i136 >> 28;
        int i141 = ((i140 & (-31)) + (i140 | (-31))) / 16;
        int i142 = -(i139 ^ ((i141 ^ 1) + ((i141 & 1) << 1)));
        int i143 = (i142 & 5) + (i142 | 5);
        int i144 = i143 >> 15;
        int i145 = ((i144 & (-262143)) + (i144 | (-262143))) / 131072;
        int i146 = ((i145 | 1) << 1) - (i145 ^ 1);
        int i147 = 8284255 / (((-(((i146 | 1) << 1) - (i146 ^ 1))) & i143) * 1757);
        int i148 = ((int[]) objArr4[2])[0];
        int i149 = ((i148 * i148) - (~(-(856756616 * i148)))) - 1;
        int i150 = -(i148 * 1052849396);
        int i151 = (i149 & i150) + (i150 | i149);
        int i152 = (i151 & 1270219524) + (1270219524 | i151);
        int i153 = ((i152 >> 25) - 255) / 128;
        int i154 = (i152 - (~((i153 ^ 1) + ((i153 & 1) << 1)))) - 1;
        int i155 = i152 >> 29;
        int i156 = (((i155 | (-15)) << 1) - (i155 ^ (-15))) / 8;
        int i157 = -(i154 ^ ((i156 ^ 1) + ((i156 & 1) << 1)));
        int i158 = ((i157 | 4) << 1) - (i157 ^ 4);
        int i159 = i158 >> 28;
        int i160 = (((i159 ^ (-31)) + ((i159 & (-31)) << 1)) / 16) + 1;
        int i161 = i147 + (6194592 / (((-((i160 ^ 1) + ((i160 & 1) << 1))) & i158) * 1884));
        int i162 = ((int[]) objArr6[3])[0];
        int i163 = i162 * i162;
        int i164 = -(1769304492 * i162);
        int i165 = (i163 & i164) + (i163 | i164);
        int i166 = -(i162 * 2131284338);
        int i167 = (i165 & i166) + (i166 | i165);
        int i168 = ((i167 | 549989857) << 1) - (549989857 ^ i167);
        int i169 = i168 >> 20;
        int i170 = ((i169 & (-8191)) + (i169 | (-8191))) / RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT;
        int i171 = (i168 - (~(((i170 | 1) << 1) - (i170 ^ 1)))) - 1;
        int i172 = ((i168 >> 21) - 4095) / RecyclerView.n.FLAG_MOVED;
        int i173 = -(i171 ^ ((i172 ^ 1) + ((i172 & 1) << 1)));
        int i174 = (i173 & 9) + (i173 | 9);
        int i175 = i174 >> 23;
        int i176 = ((i175 & (-1023)) + (i175 | (-1023))) / 512;
        int i177 = i161 + (8432631 / (((-(((i176 & 1) + (i176 | 1)) + 1)) & i174) * 1559));
        int i178 = ((int[]) objArr8[3])[0];
        int i179 = i178 * i178;
        int i180 = -(1676276219 * i178);
        int i181 = ((i179 | i180) << 1) - (i179 ^ i180);
        int i182 = -(i178 * (-260218573));
        int i183 = ((i181 ^ i182) + ((i182 & i181) << 1)) - 1904036079;
        int i184 = i183 >> 24;
        int i185 = ((((i184 | (-511)) << 1) - (i184 ^ (-511))) / MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) + 1;
        int i186 = (i183 & i185) + (i185 | i183);
        int i187 = ((i183 >> 22) - 2047) / 1024;
        int i188 = (-(i186 ^ ((i187 ^ 1) + ((i187 & 1) << 1)))) + 7;
        int i189 = (((i188 >> 16) - 131071) / 65536) + 1;
        int i190 = i177 + (1540770 / ((i188 & (-(((i189 | 1) << 1) - (i189 ^ 1)))) * 690));
        int i191 = ((int[]) objArr62[3])[0];
        int i192 = i191 * i191;
        int i193 = -(770129380 * i191);
        int i194 = (((i192 ^ i193) + ((i192 & i193) << 1)) - (~(-(i191 * (-1811851678))))) - 1;
        int i195 = (i194 ^ (-1473232695)) + (((-1473232695) & i194) << 1);
        int i196 = i195 >> 28;
        int i197 = (((i196 | (-31)) << 1) - (i196 ^ (-31))) / 16;
        int i198 = (i197 & 1) + (i197 | 1);
        int i199 = (i195 ^ i198) + ((i198 & i195) << 1);
        int i200 = i195 >> 27;
        int i201 = ((i200 ^ (-63)) + ((i200 & (-63)) << 1)) / 32;
        int i202 = (-(((i201 ^ 1) + ((i201 & 1) << 1)) ^ i199)) + 3;
        int i203 = i202 >> 15;
        int i204 = (((i203 | (-262143)) << 1) - (i203 ^ (-262143))) / 131072;
        int i205 = (i204 & 1) + (i204 | 1);
        dSADigestSigner.init((boolean) (i190 + ((-14952564) / ((i202 & (-((i205 ^ 1) + ((i205 & 1) << 1)))) * 1857))), new ParametersWithRandom(this.i, l.b));
        dSADigestSigner.update(bArr, 0, bArr.length);
        return EcdsaSignature.decodeAsn1(dSADigestSigner.generateSignature());
    }

    public b(ECPrivateKeyParameters eCPrivateKeyParameters) throws Throwable {
        int i;
        int i2;
        Object[] objArr;
        Object[] objArr2;
        int i3;
        Object[] objArr3;
        int i4;
        Object[] objArr4;
        Object[] objArr5;
        int i5;
        char c2;
        Object[] objArr6 = new Object[1];
        p("戈维寫㓂ᇊ\uf2bf쾿꣢薞暑䌹屋㥴ᩍ\uf757퀱괴踉欓䐏\u20f6㷭", (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 7410, objArr6);
        String strIntern = ((String) objArr6[0]).intern();
        Object[] objArr7 = new Object[1];
        q("油紶鮩嚗诬鞙ꃽꜜ摶ؒ抄뗺熈쀯曇埿", (ViewConfiguration.getScrollDefaultDelay() >> 16) + 15, objArr7);
        String strIntern2 = ((String) objArr7[0]).intern();
        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
        if (objE == null) {
            int maximumFlingVelocity = (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 1217;
            int iAxisFromString = MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 20;
            char scrollBarSize = (char) (ViewConfiguration.getScrollBarSize() >> 8);
            byte b2 = (byte) 0;
            Object[] objArr8 = new Object[1];
            r(b2, (byte) (b2 | 8), b2, objArr8);
            objE = com.assaabloy.mobilekeys.api.internal.e.a(maximumFlingVelocity, iAxisFromString, scrollBarSize, 1663354293, false, (String) objArr8[0], null);
        }
        long j2 = ((Field) objE).getLong(null);
        Class cls = Integer.TYPE;
        char c3 = 3;
        if (j2 != -1 && j2 + 1963 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
            if (objE2 == null) {
                int edgeSlop = (ViewConfiguration.getEdgeSlop() >> 16) + 1217;
                int i10 = 20 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1));
                char edgeSlop2 = (char) (ViewConfiguration.getEdgeSlop() >> 16);
                i = 2;
                byte length = (byte) $$a.length;
                i2 = 4;
                c2 = 0;
                Object[] objArr9 = new Object[1];
                r((byte) 0, length, (byte) (length - 4), objArr9);
                objE2 = com.assaabloy.mobilekeys.api.internal.e.a(edgeSlop, i10, edgeSlop2, 1662870441, false, (String) objArr9[0], null);
            } else {
                c2 = 0;
                i = 2;
                i2 = 4;
            }
            Object[] objArr10 = (Object[]) ((Field) objE2).get(null);
            objArr = new Object[10];
            int[] iArr = new int[1];
            objArr[i2] = iArr;
            int[] iArr2 = new int[1];
            objArr[8] = iArr2;
            objArr[9] = new int[1];
            int i11 = ((int[]) objArr10[i2])[c2];
            int i12 = ((int[]) objArr10[8])[c2];
            String str = (String) objArr10[5];
            String str2 = (String) objArr10[3];
            String str3 = (String) objArr10[7];
            String str4 = (String) objArr10[1];
            String str5 = (String) objArr10[c2];
            String str6 = (String) objArr10[6];
            String str7 = (String) objArr10[i];
            iArr[c2] = i11;
            iArr2[c2] = i12;
            objArr[5] = str;
            objArr[3] = str2;
            objArr[7] = str3;
            objArr[1] = str4;
            objArr[c2] = str5;
            objArr[6] = str6;
            objArr[i] = str7;
            int iActiveCount = Thread.activeCount();
            int i13 = (-1271197294) + (((-584404093) | iActiveCount) * 376) + (((~((~iActiveCount) | 215696927)) | (-786386560)) * (-376)) + (((~(iActiveCount | (-215696928))) | 772672099) * 376) + 1971365449;
            int i14 = (i13 << 13) ^ i13;
            int i15 = i14 ^ (i14 >>> 17);
            ((int[]) objArr[9])[c2] = i15 ^ (i15 << 5);
            c3 = 3;
        } else {
            i = 2;
            i2 = 4;
            try {
                Object[] objArr11 = {0, 0, 1971365449};
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(249143945);
                if (objE3 == null) {
                    int iLastIndexOf = 1216 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
                    int mode = View.MeasureSpec.getMode(0) + 19;
                    char deadChar = (char) KeyEvent.getDeadChar(0, 0);
                    byte b3 = (byte) 0;
                    Object[] objArr12 = new Object[1];
                    r(b3, (byte) (b3 | 7), b3, objArr12);
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(iLastIndexOf, mode, deadChar, -1463968880, false, (String) objArr12[0], new Class[]{cls, cls, cls});
                }
                objArr = (Object[]) ((Method) objE3).invoke(null, objArr11);
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
                if (objE4 == null) {
                    int modifierMetaStateMask = 1216 - ((byte) KeyEvent.getModifierMetaStateMask());
                    int packedPositionGroup = ExpandableListView.getPackedPositionGroup(0L) + 19;
                    char cMyTid = (char) (Process.myTid() >> 22);
                    byte length2 = (byte) $$a.length;
                    Object[] objArr13 = new Object[1];
                    r((byte) 0, length2, (byte) (length2 - 4), objArr13);
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(modifierMetaStateMask, packedPositionGroup, cMyTid, 1662870441, false, (String) objArr13[0], null);
                }
                ((Field) objE4).set(null, objArr);
                try {
                    Long lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
                    if (objE5 == null) {
                        int iGreen = Color.green(0) + 1217;
                        int iResolveOpacity = 19 - Drawable.resolveOpacity(0, 0);
                        char edgeSlop3 = (char) (ViewConfiguration.getEdgeSlop() >> 16);
                        byte b4 = (byte) 0;
                        Object[] objArr14 = new Object[1];
                        r(b4, (byte) (b4 | 8), b4, objArr14);
                        objE5 = com.assaabloy.mobilekeys.api.internal.e.a(iGreen, iResolveOpacity, edgeSlop3, 1663354293, false, (String) objArr14[0], null);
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
        }
        if (((int[]) objArr[i2])[0] == ((int[]) objArr[8])[0]) {
            Object[] objArr15 = new Object[10];
            objArr15[i2] = new int[]{i};
            objArr15[8] = new int[]{i};
            objArr15[9] = new int[1];
            int i16 = ((int[]) objArr[9])[0];
            int i17 = ((int[]) objArr[i2])[0];
            int i18 = ((int[]) objArr[8])[0];
            String str8 = (String) objArr[5];
            String str9 = (String) objArr[c3];
            String str10 = (String) objArr[7];
            String str11 = (String) objArr[1];
            String str12 = (String) objArr[0];
            String str13 = (String) objArr[6];
            String str14 = (String) objArr[i];
            objArr15[5] = str8;
            objArr15[c3] = str9;
            objArr15[7] = str10;
            objArr15[1] = str11;
            objArr15[0] = str12;
            objArr15[6] = str13;
            objArr15[i] = str14;
            int iUptimeMillis = (int) SystemClock.uptimeMillis();
            int i19 = i16 + (-1306363998) + (((~((-24150153) | (~iUptimeMillis))) | (~(964218874 | iUptimeMillis))) * (-272)) + (((~((-426804971) | iUptimeMillis)) | 402654818) * (-272)) + (((~(iUptimeMillis | 426804970)) | 561564056) * 272);
            int i20 = (i19 << 13) ^ i19;
            int i21 = i20 ^ (i20 >>> 17);
            ((int[]) objArr15[9])[0] = i21 ^ (i21 << 5);
            Object objE6 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
            if (objE6 == null) {
                int keyRepeatDelay = 1105 - (ViewConfiguration.getKeyRepeatDelay() >> 16);
                int minimumFlingVelocity = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 18;
                char packedPositionGroup2 = (char) (3186 - ExpandableListView.getPackedPositionGroup(0L));
                byte b5 = (byte) 0;
                Object[] objArr16 = new Object[1];
                r(b5, (byte) (b5 | 8), b5, objArr16);
                objE6 = com.assaabloy.mobilekeys.api.internal.e.a(keyRepeatDelay, minimumFlingVelocity, packedPositionGroup2, -335408735, false, (String) objArr16[0], null);
            }
            long j3 = ((Field) objE6).getLong(null);
            if (j3 != -1 && j3 + 2018 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                Object objE7 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                if (objE7 == null) {
                    int longPressTimeout = 1105 - (ViewConfiguration.getLongPressTimeout() >> 16);
                    int iLastIndexOf2 = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 19;
                    char capsMode = (char) (TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 3186);
                    byte b10 = (byte) 0;
                    byte b11 = (byte) (b10 + 5);
                    i5 = -987096483;
                    Object[] objArr17 = new Object[1];
                    r(b10, b11, (byte) (b11 - 5), objArr17);
                    objE7 = com.assaabloy.mobilekeys.api.internal.e.a(longPressTimeout, iLastIndexOf2, capsMode, -319531486, false, (String) objArr17[0], null);
                } else {
                    i5 = -987096483;
                }
                Object[] objArr18 = (Object[]) ((Field) objE7).get(null);
                objArr2 = new Object[i2];
                objArr2[0] = new int[]{i};
                objArr2[1] = new int[]{i};
                objArr2[c3] = new int[1];
                int i22 = ((int[]) objArr18[0])[0];
                int i23 = ((int[]) objArr18[1])[0];
                objArr2[i] = (String) objArr18[i];
                int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
                int i24 = ~iMaxMemory;
                int i25 = (-1269060860) + (((~((-168260064) | i24)) | 4293) * 168) + ((~((-4294) | iMaxMemory)) * 168) + (((~(iMaxMemory | (-168255771))) | (~(i24 | (-559453382))) | 559449088) * 168) + i5;
                int i26 = (i25 << 13) ^ i25;
                int i27 = i26 ^ (i26 >>> 17);
                ((int[]) objArr2[c3])[0] = i27 ^ (i27 << 5);
            } else {
                Object[] objArr19 = new Object[1];
                q("楨\ued70業\uddbaꧤ\uaad1逫儬鮩嚗쥾㪋\u009eૢᡒ텄ꭃ쌬地䩧䏌\ue2b0\uf625ꔆꎞꀙ", ((Process.getThreadPriority(0) + 20) >> 6) + 26, objArr19);
                Class<?> cls2 = Class.forName(((String) objArr19[0]).intern());
                Object[] objArr20 = new Object[1];
                p("戊ᮏ鄽ຢ葀㷘뭯ㄭ꺁\u2432\uddbb孑탮乿쐗綝זּ烄", (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 31124, objArr20);
                Context applicationContext = (Context) cls2.getMethod(((String) objArr20[0]).intern(), null).invoke(null, null);
                applicationContext = applicationContext != null ? ((applicationContext instanceof ContextWrapper) && ((ContextWrapper) applicationContext).getBaseContext() == null) ? null : applicationContext.getApplicationContext() : applicationContext;
                try {
                    Object[] objArr21 = new Object[4];
                    objArr21[c3] = -987096483;
                    objArr21[i] = 0;
                    objArr21[1] = 0;
                    objArr21[0] = applicationContext;
                    Object[] objArr22 = new Object[1];
                    q("랁浟⛰\ue041ତ鶆҃支\ue008甝\u17feළ\ue41f큓诬鞙\ufb0c\ue0cc\ueeb0\uf262ຽ붰ᆒ篵䏌\ue9b3\uf7b8\ue8e8ꌂ웃ₙ裢㿚\ue591ᦝḔ㈂ꅥ뚍ԙ뽱\uf362ᠣ쳋㆞㧤㐥켩스\uda40ᡒ텄吝욈", Color.alpha(0) + 54, objArr22);
                    Class<?> cls3 = Class.forName(((String) objArr22[0]).intern());
                    byte[] bArr = $$d;
                    Object[] objArr23 = new Object[1];
                    s(bArr[190], bArr[72], (short) 440, objArr23);
                    String str15 = (String) objArr23[0];
                    Object[] objArr24 = new Object[1];
                    u(new int[]{-267673131, -538330984, 239225690, -26555534, -1389135000, 1075266068, 318386255, -686992442, 1782354910, -572224026, 2059518915, 566294249}, TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 24, objArr24);
                    objArr2 = (Object[]) cls3.getMethod(str15, Class.forName((String) objArr24[0]), cls, cls, cls).invoke(null, objArr21);
                    if (applicationContext != null) {
                        Object objE8 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                        if (objE8 == null) {
                            int longPressTimeout2 = 1105 - (ViewConfiguration.getLongPressTimeout() >> 16);
                            int i28 = (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 18;
                            char fadingEdgeLength = (char) ((ViewConfiguration.getFadingEdgeLength() >> 16) + 3186);
                            byte b12 = (byte) 0;
                            byte b13 = (byte) (b12 + 5);
                            Object[] objArr25 = new Object[1];
                            r(b12, b13, (byte) (b13 - 5), objArr25);
                            objE8 = com.assaabloy.mobilekeys.api.internal.e.a(longPressTimeout2, i28, fadingEdgeLength, -319531486, false, (String) objArr25[0], null);
                        }
                        ((Field) objE8).set(null, objArr2);
                        try {
                            Long lValueOf2 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                            Object objE9 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                            if (objE9 == null) {
                                int i29 = (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 1104;
                                int iBlue = 18 - Color.blue(0);
                                char cResolveSizeAndState = (char) (View.resolveSizeAndState(0, 0, 0) + 3186);
                                byte b14 = (byte) 0;
                                Object[] objArr26 = new Object[1];
                                r(b14, (byte) (b14 | 8), b14, objArr26);
                                objE9 = com.assaabloy.mobilekeys.api.internal.e.a(i29, iBlue, cResolveSizeAndState, -335408735, false, (String) objArr26[0], null);
                            }
                            ((Field) objE9).set(null, lValueOf2);
                        } catch (Exception unused2) {
                            throw new RuntimeException();
                        }
                    }
                } catch (Throwable th3) {
                    Throwable cause2 = th3.getCause();
                    if (cause2 == null) {
                        throw th3;
                    }
                    throw cause2;
                }
            }
            int i30 = ((int[]) objArr2[1])[0];
            int i31 = ((int[]) objArr2[0])[0];
            if (i31 == i30) {
                Object[] objArr27 = new Object[4];
                objArr27[0] = new int[]{i};
                objArr27[1] = new int[]{i};
                objArr27[c3] = new int[1];
                int i32 = ((int[]) objArr2[c3])[0];
                int i33 = ((int[]) objArr2[0])[0];
                int i34 = ((int[]) objArr2[1])[0];
                objArr27[i] = (String) objArr2[i];
                int iUptimeMillis2 = (int) SystemClock.uptimeMillis();
                int i35 = 1314239940 + ((~(iUptimeMillis2 | 931911496)) * 216);
                int i36 = ~iUptimeMillis2;
                int i37 = i32 + i35 + ((1068226539 | i36) * (-216)) + (((~(i36 | 931911496)) | (-204198052)) * 216);
                int i38 = (i37 << 13) ^ i37;
                int i39 = i38 ^ (i38 >>> 17);
                ((int[]) objArr27[c3])[0] = i39 ^ (i39 << 5);
                i3 = 0;
            } else {
                Toast.makeText((Context) null, i31 / (((i31 - 1) * i31) % 2), 0).show();
                Object[] objArr28 = new Object[4];
                objArr28[0] = new int[]{i};
                objArr28[1] = new int[]{i};
                objArr28[c3] = new int[1];
                int i40 = ((int[]) objArr2[c3])[0];
                int i41 = ((int[]) objArr2[0])[0];
                int i42 = ((int[]) objArr2[1])[0];
                objArr28[i] = (String) objArr2[i];
                int id = (int) Thread.currentThread().getId();
                int i43 = i40 + ((((-1369042668) + (((~(214895079 | id)) | (-942608525)) * (-948))) + ((~((~id) | (-807407625))) * (-948))) - 1519646452);
                int i44 = (i43 << 13) ^ i43;
                int i45 = i44 ^ (i44 >>> 17);
                i3 = 0;
                ((int[]) objArr28[c3])[0] = i45 ^ (i45 << 5);
            }
            Object objE10 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
            if (objE10 == null) {
                int iLastIndexOf3 = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', i3) + 1106;
                int i46 = (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 17;
                char mode2 = (char) (3186 - View.MeasureSpec.getMode(i3));
                byte b15 = (byte) i3;
                Object[] objArr29 = new Object[1];
                r(b15, (byte) (b15 | 6), b15, objArr29);
                objE10 = com.assaabloy.mobilekeys.api.internal.e.a(iLastIndexOf3, i46, mode2, -320442717, false, (String) objArr29[i3], null);
            }
            long j4 = ((Field) objE10).getLong(null);
            if (j4 != -1 && j4 + 1873 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                Object objE11 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                if (objE11 == null) {
                    int i47 = 1105 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
                    int iMyTid = 18 - (Process.myTid() >> 22);
                    char cArgb = (char) (Color.argb(0, 0, 0, 0) + 3186);
                    byte b16 = (byte) 0;
                    byte b17 = b16;
                    Object[] objArr30 = new Object[1];
                    r(b16, b17, b17, objArr30);
                    objE11 = com.assaabloy.mobilekeys.api.internal.e.a(i47, iMyTid, cArgb, -323822119, false, (String) objArr30[0], null);
                }
                Object[] objArr31 = (Object[]) ((Field) objE11).get(null);
                objArr3 = new Object[4];
                objArr3[0] = new int[]{i};
                objArr3[1] = new int[]{i};
                objArr3[c3] = new int[1];
                int i48 = ((int[]) objArr31[0])[0];
                int i49 = ((int[]) objArr31[1])[0];
                objArr3[i] = (String) objArr31[i];
                int iMyTid2 = Process.myTid();
                int i50 = 912695632 + (((~(iMyTid2 | 924414719)) | 196701274) * (-668)) + ((924414719 | (~(196701274 | iMyTid2))) * 1336) + ((iMyTid2 | 1069121279) * 668) + 198304020;
                int i51 = (i50 << 13) ^ i50;
                int i52 = i51 ^ (i51 >>> 17);
                ((int[]) objArr3[c3])[0] = i52 ^ (i52 << 5);
            } else {
                Object[] objArr32 = new Object[i];
                objArr32[1] = 198304020;
                objArr32[0] = 0;
                byte[] bArr2 = $$d;
                byte b18 = bArr2[25];
                byte b19 = (byte) (-bArr2[22]);
                Object[] objArr33 = new Object[1];
                s(b18, b19, (short) (b19 | 345), objArr33);
                Class<?> cls4 = Class.forName((String) objArr33[0]);
                byte b20 = bArr2[190];
                byte b21 = b20;
                Object[] objArr34 = new Object[1];
                s(b20, b21, (short) (b21 | 347), objArr34);
                objArr3 = (Object[]) cls4.getMethod((String) objArr34[0], cls, cls).invoke(null, objArr32);
                Object objE12 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                if (objE12 == null) {
                    int scrollDefaultDelay = (ViewConfiguration.getScrollDefaultDelay() >> 16) + 1105;
                    int i53 = (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 17;
                    char cIndexOf = (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 3187);
                    byte b22 = (byte) 0;
                    byte b23 = b22;
                    Object[] objArr35 = new Object[1];
                    r(b22, b23, b23, objArr35);
                    objE12 = com.assaabloy.mobilekeys.api.internal.e.a(scrollDefaultDelay, i53, cIndexOf, -323822119, false, (String) objArr35[0], null);
                }
                ((Field) objE12).set(null, objArr3);
                try {
                    Long lValueOf3 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    Object objE13 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                    if (objE13 == null) {
                        int mode3 = 1105 - View.MeasureSpec.getMode(0);
                        int iRgb = (-16777198) - Color.rgb(0, 0, 0);
                        char cArgb2 = (char) (Color.argb(0, 0, 0, 0) + 3186);
                        byte b24 = (byte) 0;
                        Object[] objArr36 = new Object[1];
                        r(b24, (byte) (b24 | 6), b24, objArr36);
                        objE13 = com.assaabloy.mobilekeys.api.internal.e.a(mode3, iRgb, cArgb2, -320442717, false, (String) objArr36[0], null);
                    }
                    ((Field) objE13).set(null, lValueOf3);
                } catch (Exception unused3) {
                    throw new RuntimeException();
                }
            }
            int i54 = ((int[]) objArr3[1])[0];
            int i55 = ((int[]) objArr3[0])[0];
            if (i55 == i54) {
                Object[] objArr37 = new Object[4];
                objArr37[0] = new int[]{i};
                objArr37[1] = new int[]{i};
                objArr37[c3] = new int[1];
                int i56 = ((int[]) objArr3[c3])[0];
                int i57 = ((int[]) objArr3[0])[0];
                int i58 = ((int[]) objArr3[1])[0];
                objArr37[2] = (String) objArr3[2];
                int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
                int i59 = ~startElapsedRealtime;
                int i60 = i56 + (-654798954) + ((~((-103530576) | i59)) * 979) + ((startElapsedRealtime | 624182869) * (-979)) + (((~((-103530576) | startElapsedRealtime)) | (~(i59 | 624182869))) * 979);
                int i61 = (i60 << 13) ^ i60;
                int i62 = i61 ^ (i61 >>> 17);
                ((int[]) objArr37[c3])[0] = i62 ^ (i62 << 5);
                i4 = 0;
            } else {
                new ArrayList().add((String) objArr3[2]);
                int[] iArr3 = new int[i55];
                int i63 = i55 - 1;
                iArr3[i63] = 1;
                Toast.makeText((Context) null, iArr3[((i55 * i63) % 2) - 1], 1).show();
                Object[] objArr38 = new Object[4];
                objArr38[0] = new int[]{i};
                objArr38[1] = new int[]{i};
                objArr38[c3] = new int[1];
                int i64 = ((int[]) objArr3[c3])[0];
                int i65 = ((int[]) objArr3[0])[0];
                int i66 = ((int[]) objArr3[1])[0];
                objArr38[2] = (String) objArr3[2];
                int iNextInt = new Random().nextInt(1896642761);
                int i67 = i64 + ((((~(iNextInt | 287561116)) | 440152328) * 56) - 1537454820) + (((~((~iNextInt) | 440152328)) | 287561116) * 56);
                int i68 = (i67 << 13) ^ i67;
                int i69 = i68 ^ (i68 >>> 17);
                i4 = 0;
                ((int[]) objArr38[c3])[0] = i69 ^ (i69 << 5);
            }
            Object objE14 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
            if (objE14 == null) {
                int windowTouchSlop = (ViewConfiguration.getWindowTouchSlop() >> 8) + 1105;
                int defaultSize = View.getDefaultSize(i4, i4) + 18;
                char cLastIndexOf = (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', i4, i4) + 3187);
                byte b25 = (byte) i4;
                Object[] objArr39 = new Object[1];
                r(b25, (byte) (b25 | 7), b25, objArr39);
                objE14 = com.assaabloy.mobilekeys.api.internal.e.a(windowTouchSlop, defaultSize, cLastIndexOf, -334464736, false, (String) objArr39[i4], null);
            }
            long j5 = ((Field) objE14).getLong(null);
            if (j5 != -1 && j5 + 2021 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                Object objE15 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                if (objE15 == null) {
                    int iMyPid = (Process.myPid() >> 22) + 1105;
                    int keyRepeatDelay2 = (ViewConfiguration.getKeyRepeatDelay() >> 16) + 18;
                    char cIndexOf2 = (char) (TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 3186);
                    byte length3 = (byte) $$a.length;
                    Object[] objArr40 = new Object[1];
                    r((byte) 0, length3, (byte) (length3 - 4), objArr40);
                    objE15 = com.assaabloy.mobilekeys.api.internal.e.a(iMyPid, keyRepeatDelay2, cIndexOf2, -319111259, false, (String) objArr40[0], null);
                }
                Object[] objArr41 = (Object[]) ((Field) objE15).get(null);
                objArr4 = new Object[4];
                objArr4[0] = new int[]{i};
                objArr4[1] = new int[]{i};
                objArr4[c3] = new int[1];
                int i70 = ((int[]) objArr41[0])[0];
                int i71 = ((int[]) objArr41[1])[0];
                objArr4[2] = (String) objArr41[2];
                int iUptimeMillis3 = (int) SystemClock.uptimeMillis();
                int i72 = 1850885168 + (((~(iUptimeMillis3 | 832995959)) | 105282514) * (-668)) + ((832995959 | (~(105282514 | iUptimeMillis3))) * 1336) + ((iUptimeMillis3 | 937884663) * 668) + 508255121;
                int i73 = (i72 << 13) ^ i72;
                int i74 = i73 ^ (i73 >>> 17);
                ((int[]) objArr4[c3])[0] = i74 ^ (i74 << 5);
            } else {
                Object[] objArr42 = new Object[1];
                q("楨\ued70業\uddbaꧤ\uaad1逫儬鮩嚗쥾㪋\u009eૢᡒ텄ꭃ쌬地䩧䏌\ue2b0\uf625ꔆꎞꀙ", (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 26, objArr42);
                Class<?> cls5 = Class.forName(((String) objArr42[0]).intern());
                Object[] objArr43 = new Object[1];
                p("戊ᮏ鄽ຢ葀㷘뭯ㄭ꺁\u2432\uddbb孑탮乿쐗綝זּ烄", 31124 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), objArr43);
                Context applicationContext2 = (Context) cls5.getMethod(((String) objArr43[0]).intern(), null).invoke(null, null);
                if (applicationContext2 != null) {
                    if ((applicationContext2 instanceof ContextWrapper) && ((ContextWrapper) applicationContext2).getBaseContext() == null) {
                        applicationContext2 = null;
                    } else {
                        applicationContext2 = applicationContext2.getApplicationContext();
                    }
                }
                Object[] objArr44 = new Object[c3];
                objArr44[2] = 508255121;
                objArr44[1] = 0;
                objArr44[0] = applicationContext2;
                Object[] objArr45 = new Object[1];
                q("랁浟⛰\ue041ତ鶆҃支\ue008甝\u17feළ\ue41f큓诬鞙\ufb0c\ue0cc\ueeb0\uf262ຽ붰ᆒ篵䏌\ue9b3䪋䋰柕⣢裞濮洒巗\uf02d蠤ꎞꀙ鴏䲺Ԝ\u206d틖덵称潚玘컎", KeyEvent.normalizeMetaState(0) + 48, objArr45);
                Class<?> cls6 = Class.forName(((String) objArr45[0]).intern());
                byte b26 = $$d[190];
                Object[] objArr46 = new Object[1];
                s(b26, (byte) (b26 + 4), (short) 322, objArr46);
                String str16 = (String) objArr46[0];
                Object[] objArr47 = new Object[1];
                u(new int[]{-267673131, -538330984, 239225690, -26555534, -1389135000, 1075266068, 318386255, -686992442, 1782354910, -572224026, 2059518915, 566294249}, 23 - ExpandableListView.getPackedPositionType(0L), objArr47);
                objArr4 = (Object[]) cls6.getMethod(str16, Class.forName((String) objArr47[0]), cls, cls).invoke(null, objArr44);
                if (applicationContext2 != null) {
                    Object objE16 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                    if (objE16 == null) {
                        int keyRepeatDelay3 = (ViewConfiguration.getKeyRepeatDelay() >> 16) + 1105;
                        int iIndexOf = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 18;
                        char windowTouchSlop2 = (char) (3186 - (ViewConfiguration.getWindowTouchSlop() >> 8));
                        byte length4 = (byte) $$a.length;
                        Object[] objArr48 = new Object[1];
                        r((byte) 0, length4, (byte) (length4 - 4), objArr48);
                        objE16 = com.assaabloy.mobilekeys.api.internal.e.a(keyRepeatDelay3, iIndexOf, windowTouchSlop2, -319111259, false, (String) objArr48[0], null);
                    }
                    ((Field) objE16).set(null, objArr4);
                    try {
                        Long lValueOf4 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        Object objE17 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                        if (objE17 == null) {
                            int threadPriority = ((Process.getThreadPriority(0) + 20) >> 6) + 1105;
                            int iResolveSizeAndState = View.resolveSizeAndState(0, 0, 0) + 18;
                            char scrollBarFadeDuration = (char) (3186 - (ViewConfiguration.getScrollBarFadeDuration() >> 16));
                            byte b27 = (byte) 0;
                            Object[] objArr49 = new Object[1];
                            r(b27, (byte) (b27 | 7), b27, objArr49);
                            objE17 = com.assaabloy.mobilekeys.api.internal.e.a(threadPriority, iResolveSizeAndState, scrollBarFadeDuration, -334464736, false, (String) objArr49[0], null);
                        }
                        ((Field) objE17).set(null, lValueOf4);
                    } catch (Exception unused4) {
                        throw new RuntimeException();
                    }
                }
            }
            int i75 = ((int[]) objArr4[1])[0];
            int i76 = ((int[]) objArr4[0])[0];
            if (i76 == i75) {
                Object[] objArr50 = {new int[]{i}, new int[]{i}, str, new int[1]};
                int i77 = ((int[]) objArr4[3])[0];
                int i78 = ((int[]) objArr4[0])[0];
                int i79 = ((int[]) objArr4[1])[0];
                String str17 = (String) objArr4[2];
                int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
                int i80 = ~iElapsedRealtime;
                int i81 = ~(141186547 | i80);
                int i82 = i77 + (-17537260) + ((580231168 | i81) * (-712)) + (((~(iElapsedRealtime | 721417715)) | (~(i80 | (-580231169)))) * (-712)) + (((-586526898) | i81) * 712);
                int i83 = (i82 << 13) ^ i82;
                int i84 = i83 ^ (i83 >>> 17);
                ((int[]) objArr50[3])[0] = i84 ^ (i84 << 5);
                Object objE18 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
                if (objE18 == null) {
                    int i85 = 1294 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1));
                    int scrollDefaultDelay2 = 19 - (ViewConfiguration.getScrollDefaultDelay() >> 16);
                    char offsetBefore = (char) TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
                    byte length5 = (byte) $$a.length;
                    Object[] objArr51 = new Object[1];
                    r((byte) 0, length5, (byte) (length5 - 4), objArr51);
                    objE18 = com.assaabloy.mobilekeys.api.internal.e.a(i85, scrollDefaultDelay2, offsetBefore, 844058451, false, (String) objArr51[0], null);
                }
                long j10 = ((Field) objE18).getLong(null);
                if (j10 != -1 && j10 + 2030 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                    Object objE19 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
                    if (objE19 == null) {
                        int iResolveOpacity2 = 1293 - Drawable.resolveOpacity(0, 0);
                        int size = View.MeasureSpec.getSize(0) + 19;
                        char c4 = (char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1));
                        byte b28 = (byte) 0;
                        Object[] objArr52 = new Object[1];
                        r(b28, (byte) (b28 | 8), b28, objArr52);
                        objE19 = com.assaabloy.mobilekeys.api.internal.e.a(iResolveOpacity2, size, c4, 899096927, false, (String) objArr52[0], null);
                    }
                    Object[] objArr53 = (Object[]) ((Field) objE19).get(null);
                    objArr5 = new Object[]{new int[]{i}, new int[]{i}, new int[1]};
                    int i86 = ((int[]) objArr53[0])[0];
                    int i87 = ((int[]) objArr53[1])[0];
                    int i88 = (int) Runtime.getRuntime().totalMemory();
                    int i89 = 27050124 + (((~((-159661296) | i88)) | 150998125) * 104) + ((~((~i88) | 432521215)) * (-104)) + ((i88 | 423858045) * 104) + 1694509510;
                    int i90 = (i89 << 13) ^ i89;
                    int i91 = i90 ^ (i90 >>> 17);
                    ((int[]) objArr5[2])[0] = i91 ^ (i91 << 5);
                } else {
                    Object[] objArr54 = {0, 1694509510};
                    Object objE20 = com.assaabloy.mobilekeys.api.internal.e.e(1971195958);
                    if (objE20 == null) {
                        int fadingEdgeLength2 = (ViewConfiguration.getFadingEdgeLength() >> 16) + 1293;
                        int i92 = (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 18;
                        char cBlue = (char) Color.blue(0);
                        byte b29 = (byte) 0;
                        Object[] objArr55 = new Object[1];
                        r(b29, (byte) (b29 | 7), b29, objArr55);
                        objE20 = com.assaabloy.mobilekeys.api.internal.e.a(fadingEdgeLength2, i92, cBlue, -753260241, false, (String) objArr55[0], new Class[]{cls, cls});
                    }
                    objArr5 = (Object[]) ((Method) objE20).invoke(null, objArr54);
                    Object objE21 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
                    if (objE21 == null) {
                        int i93 = (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 1294;
                        int i94 = (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 18;
                        char c5 = (char) (1 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)));
                        byte b30 = (byte) 0;
                        Object[] objArr56 = new Object[1];
                        r(b30, (byte) (b30 | 8), b30, objArr56);
                        objE21 = com.assaabloy.mobilekeys.api.internal.e.a(i93, i94, c5, 899096927, false, (String) objArr56[0], null);
                    }
                    ((Field) objE21).set(null, objArr5);
                    try {
                        Long lValueOf5 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        Object objE22 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
                        if (objE22 == null) {
                            int bitsPerPixel = 1292 - ImageFormat.getBitsPerPixel(0);
                            int i95 = 20 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1));
                            char c10 = (char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 1);
                            byte length6 = (byte) $$a.length;
                            Object[] objArr57 = new Object[1];
                            r((byte) 0, length6, (byte) (length6 - 4), objArr57);
                            objE22 = com.assaabloy.mobilekeys.api.internal.e.a(bitsPerPixel, i95, c10, 844058451, false, (String) objArr57[0], null);
                        }
                        ((Field) objE22).set(null, lValueOf5);
                    } catch (Exception unused5) {
                        throw new RuntimeException();
                    }
                }
                Object obj = objArr5[1];
                int i96 = ((int[]) obj)[0];
                Object obj2 = objArr5[0];
                int i97 = ((int[]) obj2)[0];
                if (i97 == i96) {
                    Object[] objArr58 = {new int[1], new int[1], new int[1]};
                    int i98 = ((int[]) objArr5[2])[0];
                    int i99 = ((int[]) obj2)[0];
                    int i100 = ((int[]) obj)[0];
                    ((int[]) objArr58[0])[0] = i99;
                    ((int[]) objArr58[1])[0] = i100;
                    int iMyUid = Process.myUid();
                    int i101 = i98 + ((((-1314161794) + (((~((-818941058) | iMyUid)) | (~((-235421717) | iMyUid))) * 69)) + (((~(iMyUid | (-254702143))) | ((~((-838221484) | iMyUid)) | 19280426)) * (-69))) - 1066936768);
                    int i102 = (i101 << 13) ^ i101;
                    int i103 = i102 ^ (i102 >>> 17);
                    ((int[]) objArr58[2])[0] = i103 ^ (i103 << 5);
                } else {
                    Toast.makeText((Context) null, i97 / (((i97 - 1) * i97) % 2), 0).show();
                    Object[] objArr59 = {new int[1], new int[1], new int[1]};
                    int i104 = ((int[]) objArr5[2])[0];
                    int i105 = ((int[]) objArr5[0])[0];
                    int i106 = ((int[]) objArr5[1])[0];
                    ((int[]) objArr59[0])[0] = i105;
                    ((int[]) objArr59[1])[0] = i106;
                    int elapsedCpuTime = (int) Process.getElapsedCpuTime();
                    int i107 = (-2041643940) + ((~(elapsedCpuTime | 37131555)) * 216);
                    int i108 = ~elapsedCpuTime;
                    int i109 = i104 + i107 + (((-545333833) | i108) * (-216)) + (((~(i108 | 37131555)) | 546387785) * 216);
                    int i110 = (i109 << 13) ^ i109;
                    int i111 = i110 ^ (i110 >>> 17);
                    ((int[]) objArr59[2])[0] = i111 ^ (i111 << 5);
                }
                this.i = eCPrivateKeyParameters;
                return;
            }
            throw new RuntimeException(String.valueOf(i76));
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add((String) objArr[5]);
        arrayList.add((String) objArr[3]);
        arrayList.add((String) objArr[7]);
        arrayList.add((String) objArr[1]);
        arrayList.add((String) objArr[0]);
        arrayList.add((String) objArr[6]);
        arrayList.add((String) objArr[2]);
        throw null;
    }
}
