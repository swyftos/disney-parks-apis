package com.assaabloy.seos.c.a.e;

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
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.crypto.EccKeyPairImpl;
import com.assaabloy.seos.access.crypto.EccPrivateKey;
import com.assaabloy.seos.access.crypto.EccPublicKey;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.l;
import com.e.b.m;
import com.e.b.n;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.ECParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import java.util.ArrayList;
import java.util.Random;

/* JADX INFO: loaded from: classes13.dex */
public class b extends EccKeyPairImpl {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final byte[] $$d = null;
    private static final int $$e = 0;
    private static final int $$f = 0;
    private static int $10;
    private static int $11;
    public static final ECParameterSpec a;
    static final KeyFactory d;
    private static KeyPairGenerator e;
    private static int f;
    private static int g;
    private static int[] h;
    private static int i;
    private static int j;
    private static int k;
    private static byte[] l;
    private static short[] m;
    private static int n;
    private static int o;
    private static int r;
    private final d b;
    private final a c;

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$g(short r6, byte r7, short r8) {
        /*
            int r8 = r8 * 3
            int r8 = 4 - r8
            byte[] r0 = com.assaabloy.seos.c.a.e.b.$$c
            int r6 = r6 + 66
            int r7 = r7 * 2
            int r7 = r7 + 1
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r7
            r6 = r8
            r4 = r2
            goto L28
        L15:
            r3 = r8
            r8 = r6
            r6 = r3
            r3 = r2
        L19:
            int r4 = r3 + 1
            byte r5 = (byte) r8
            r1[r3] = r5
            if (r4 != r7) goto L26
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L26:
            r3 = r0[r6]
        L28:
            int r3 = -r3
            int r8 = r8 + r3
            int r6 = r6 + 1
            r3 = r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.a.e.b.$$g(short, byte, short):java.lang.String");
    }

    /* JADX WARN: Code duplicated, block: B:150:0x0e8e  */
    /* JADX WARN: Code duplicated, block: B:159:0x0f7b A[Catch: all -> 0x14e2, TryCatch #2 {all -> 0x14e2, blocks: (B:157:0x0f65, B:159:0x0f7b, B:160:0x0fb5, B:122:0x0b68, B:124:0x0b83, B:125:0x0bc7), top: B:213:0x0b68 }] */
    /* JADX WARN: Code duplicated, block: B:15:0x018b  */
    /* JADX WARN: Code duplicated, block: B:163:0x0fc7  */
    /* JADX WARN: Code duplicated, block: B:168:0x1021  */
    /* JADX WARN: Code duplicated, block: B:17:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:19:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:21:0x0205  */
    /* JADX WARN: Code duplicated, block: B:24:0x020f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0211  */
    /* JADX WARN: Code duplicated, block: B:27:0x0217  */
    /* JADX WARN: Code duplicated, block: B:30:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:32:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:37:0x0311  */
    /* JADX WARN: Code duplicated, block: B:38:0x0346  */
    static {
        int i2;
        Context applicationContext;
        Object[] objArr;
        Object objE;
        Object objE2;
        int i3;
        int i4;
        Object[] objArr2;
        Object[] objArr3;
        char c;
        char c2;
        Object[] objArr4;
        Object[] objArr5;
        int i5;
        Object objE3;
        Object[] objArr6;
        Object objE4;
        Object objE5;
        Object[] objArr7;
        int i10;
        init$2();
        Integer num = 0;
        $10 = 0;
        $11 = 1;
        init$1();
        init$0();
        k = 0;
        r = 1;
        o = 0;
        n = 1;
        b();
        a();
        Object[] objArr8 = new Object[1];
        p(new int[]{710709029, -1421608069, 2130849234, 1532778550, -1823656714, 286748470, -1702130857, -220101601, 2010632844, 481010840, -1833226075, 446113865}, 22 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), objArr8);
        String strIntern = ((String) objArr8[0]).intern();
        Object[] objArr9 = new Object[1];
        p(new int[]{1337643494, 1414732277, -408686202, 1469695423, -141348822, 1796197963, -1782382702, -1558953654}, 15 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), objArr9);
        String strIntern2 = ((String) objArr9[0]).intern();
        Object objE6 = e.e(1248209080);
        if (objE6 == null) {
            int fadingEdgeLength = (ViewConfiguration.getFadingEdgeLength() >> 16) + 1105;
            int touchSlop = 18 - (ViewConfiguration.getTouchSlop() >> 8);
            char offsetBefore = (char) (3186 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0));
            byte b = (byte) 0;
            byte b2 = b;
            Object[] objArr10 = new Object[1];
            q(b, b2, b2, objArr10);
            objE6 = e.a(fadingEdgeLength, touchSlop, offsetBefore, -335408735, false, (String) objArr10[0], null);
        }
        long j2 = ((Field) objE6).getLong(null);
        Class cls = Integer.TYPE;
        char c3 = '0';
        if (j2 != -1) {
            r = (k + 65) % 128;
            if (j2 + 2045 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                Object objE7 = e.e(1250979643);
                if (objE7 == null) {
                    int i11 = (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 1104;
                    int iIndexOf = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 19;
                    char c4 = (char) ((CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 3186);
                    byte b3 = (byte) 3;
                    byte b4 = (byte) (b3 - 3);
                    i2 = 2;
                    Object[] objArr11 = new Object[1];
                    q(b3, b4, b4, objArr11);
                    objE7 = e.a(i11, iIndexOf, c4, -319531486, false, (String) objArr11[0], null);
                } else {
                    i2 = 2;
                }
                Object[] objArr12 = (Object[]) ((Field) objE7).get(null);
                objArr = new Object[4];
                objArr[0] = new int[]{i};
                objArr[1] = new int[]{i};
                objArr[r4] = new int[1];
                int i12 = ((int[]) objArr12[0])[0];
                int i13 = ((int[]) objArr12[1])[0];
                objArr[i2] = (String) objArr12[i2];
                int iActiveCount = Thread.activeCount();
                int i14 = ~iActiveCount;
                int i15 = (-2136265183) + (((~(iActiveCount | (-330475830))) | (~((-1058189275) | i14))) * 333) + (((~((-1058189275) | iActiveCount)) | (~(i14 | (-330475830)))) * 333) + 788898110;
                int i16 = (i15 << 13) ^ i15;
                int i17 = i16 ^ (i16 >>> 17);
                ((int[]) objArr[3])[0] = i17 ^ (i17 << 5);
            } else {
                c3 = '0';
                i2 = 2;
                Object[] objArr13 = new Object[1];
                s(25 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), true, "\ufffe\u0002\u000f\u0005\ufff1\u0016\u0011\u0006\u0013\u0006\u0011\u0000\uffdeￋ\r\r\ufffeￋ\u0001\u0006\f\u000f\u0001\u000b\ufffe\u0001", 26 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), Drawable.resolveOpacity(0, 0) + 157, objArr13);
                Class<?> cls2 = Class.forName(((String) objArr13[0]).intern());
                Object[] objArr14 = new Object[1];
                s(14 - ExpandableListView.getPackedPositionGroup(0L), false, "\ufffb\u0004\nￗ\u0006\u0006\u0002\uffff\ufff9\ufff7\n\uffff\u0005\u0004\ufff9\u000b\b\b", 18 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 164, objArr14);
                applicationContext = (Context) cls2.getMethod(((String) objArr14[0]).intern(), null).invoke(null, null);
                if (applicationContext != null) {
                    if (applicationContext instanceof ContextWrapper) {
                        i4 = k + 77;
                        r = i4 % 128;
                        if (i4 % 2 != 0) {
                            ((ContextWrapper) applicationContext).getBaseContext();
                            throw null;
                        }
                        if (((ContextWrapper) applicationContext).getBaseContext() != null) {
                            applicationContext = applicationContext.getApplicationContext();
                        } else {
                            applicationContext = null;
                        }
                    } else {
                        applicationContext = applicationContext.getApplicationContext();
                    }
                }
                try {
                    byte[] bArr = $$d;
                    Object[] objArr15 = new Object[1];
                    t((byte) (bArr[9] - 1), (short) 232, bArr[58], objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    t((byte) (bArr[9] - 1), (short) 117, (byte) (-bArr[112]), objArr16);
                    String str = (String) objArr16[0];
                    Object[] objArr17 = new Object[1];
                    u((-2103857483) - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), (short) (1 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))), (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) - 2138892582, (byte) Color.red(0), (ViewConfiguration.getFadingEdgeLength() >> 16) - 26, objArr17);
                    objArr = (Object[]) cls3.getMethod(str, Class.forName((String) objArr17[0]), cls, cls, cls).invoke(null, applicationContext, num, num, 788898110);
                    if (applicationContext != null) {
                        r = (k + 125) % 128;
                        objE = e.e(1250979643);
                        if (objE == null) {
                            int offsetAfter = 1105 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0);
                            int iIndexOf2 = 18 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING);
                            char c5 = (char) (3187 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)));
                            byte b5 = (byte) 3;
                            byte b10 = (byte) (b5 - 3);
                            Object[] objArr18 = new Object[1];
                            q(b5, b10, b10, objArr18);
                            objE = e.a(offsetAfter, iIndexOf2, c5, -319531486, false, (String) objArr18[0], null);
                        }
                        ((Field) objE).set(null, objArr);
                        try {
                            Long lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                            objE2 = e.e(1248209080);
                            if (objE2 == null) {
                                int i18 = 1106 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1));
                                int packedPositionGroup = 18 - ExpandableListView.getPackedPositionGroup(0L);
                                char mirror = (char) (AndroidCharacter.getMirror('0') + 3138);
                                byte b11 = (byte) 0;
                                byte b12 = b11;
                                i3 = 0;
                                Object[] objArr19 = new Object[1];
                                q(b11, b12, b12, objArr19);
                                objE2 = e.a(i18, packedPositionGroup, mirror, -335408735, false, (String) objArr19[0], null);
                            } else {
                                i3 = 0;
                            }
                            ((Field) objE2).set(null, lValueOf);
                        } catch (Exception unused) {
                            throw new RuntimeException();
                        }
                    }
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            i3 = 0;
        } else {
            c3 = '0';
            i2 = 2;
            Object[] objArr110 = new Object[1];
            s(25 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), true, "\ufffe\u0002\u000f\u0005\ufff1\u0016\u0011\u0006\u0013\u0006\u0011\u0000\uffdeￋ\r\r\ufffeￋ\u0001\u0006\f\u000f\u0001\u000b\ufffe\u0001", 26 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), Drawable.resolveOpacity(0, 0) + 157, objArr110);
            Class<?> cls4 = Class.forName(((String) objArr110[0]).intern());
            Object[] objArr111 = new Object[1];
            s(14 - ExpandableListView.getPackedPositionGroup(0L), false, "\ufffb\u0004\nￗ\u0006\u0006\u0002\uffff\ufff9\ufff7\n\uffff\u0005\u0004\ufff9\u000b\b\b", 18 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 164, objArr111);
            applicationContext = (Context) cls4.getMethod(((String) objArr111[0]).intern(), null).invoke(null, null);
            if (applicationContext != null) {
                if (applicationContext instanceof ContextWrapper) {
                    i4 = k + 77;
                    r = i4 % 128;
                    if (i4 % 2 != 0) {
                        ((ContextWrapper) applicationContext).getBaseContext();
                        throw null;
                    }
                    if (((ContextWrapper) applicationContext).getBaseContext() != null) {
                        applicationContext = applicationContext.getApplicationContext();
                    } else {
                        applicationContext = null;
                    }
                } else {
                    applicationContext = applicationContext.getApplicationContext();
                }
            }
            byte[] bArr2 = $$d;
            Object[] objArr112 = new Object[1];
            t((byte) (bArr2[9] - 1), (short) 232, bArr2[58], objArr112);
            Class<?> cls5 = Class.forName((String) objArr112[0]);
            Object[] objArr113 = new Object[1];
            t((byte) (bArr2[9] - 1), (short) 117, (byte) (-bArr2[112]), objArr113);
            String str2 = (String) objArr113[0];
            Object[] objArr114 = new Object[1];
            u((-2103857483) - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), (short) (1 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))), (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) - 2138892582, (byte) Color.red(0), (ViewConfiguration.getFadingEdgeLength() >> 16) - 26, objArr114);
            objArr = (Object[]) cls5.getMethod(str2, Class.forName((String) objArr114[0]), cls, cls, cls).invoke(null, applicationContext, num, num, 788898110);
            if (applicationContext != null) {
                r = (k + 125) % 128;
                objE = e.e(1250979643);
                if (objE == null) {
                    int offsetAfter2 = 1105 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0);
                    int iIndexOf3 = 18 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING);
                    char c10 = (char) (3187 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)));
                    byte b13 = (byte) 3;
                    byte b14 = (byte) (b13 - 3);
                    Object[] objArr115 = new Object[1];
                    q(b13, b14, b14, objArr115);
                    objE = e.a(offsetAfter2, iIndexOf3, c10, -319531486, false, (String) objArr115[0], null);
                }
                ((Field) objE).set(null, objArr);
                Long lValueOf2 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                objE2 = e.e(1248209080);
                if (objE2 == null) {
                    int i19 = 1106 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1));
                    int packedPositionGroup2 = 18 - ExpandableListView.getPackedPositionGroup(0L);
                    char mirror2 = (char) (AndroidCharacter.getMirror('0') + 3138);
                    byte b15 = (byte) 0;
                    byte b16 = b15;
                    i3 = 0;
                    Object[] objArr116 = new Object[1];
                    q(b15, b16, b16, objArr116);
                    objE2 = e.a(i19, packedPositionGroup2, mirror2, -335408735, false, (String) objArr116[0], null);
                } else {
                    i3 = 0;
                }
                ((Field) objE2).set(null, lValueOf2);
            } else {
                i3 = 0;
            }
        }
        if (((int[]) objArr[i3])[i3] != ((int[]) objArr[1])[i3]) {
            throw null;
        }
        char c11 = 5;
        r = (k + 5) % 128;
        Object[] objArr20 = new Object[4];
        int[] iArr = new int[1];
        objArr20[i3] = iArr;
        int[] iArr2 = new int[1];
        objArr20[1] = iArr2;
        objArr20[3] = new int[1];
        int i20 = ((int[]) objArr[3])[i3];
        int i21 = ((int[]) objArr[i3])[i3];
        int i22 = ((int[]) objArr[1])[i3];
        String str3 = (String) objArr[i2];
        iArr[i3] = i21;
        iArr2[i3] = i22;
        objArr20[i2] = str3;
        int i23 = (int) Runtime.getRuntime().totalMemory();
        int i24 = i20 + 1615878428 + (((~(i23 | 369518692)) | (-358194753)) * (-465)) + ((369518692 | (~((-358194753) | i23))) * 930) + ((i23 | (-22648321)) * 465);
        int i25 = (i24 << 13) ^ i24;
        int i26 = i25 ^ (i25 >>> 17);
        ((int[]) objArr20[3])[i3] = i26 ^ (i26 << 5);
        Object objE8 = e.e(1250056122);
        if (objE8 == null) {
            int scrollBarFadeDuration = (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 1105;
            int keyRepeatDelay = 18 - (ViewConfiguration.getKeyRepeatDelay() >> 16);
            char maximumFlingVelocity = (char) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 3186);
            byte b17 = (byte) i2;
            byte b18 = (byte) (b17 - 2);
            Object[] objArr21 = new Object[1];
            q(b17, b18, b18, objArr21);
            objE8 = e.a(scrollBarFadeDuration, keyRepeatDelay, maximumFlingVelocity, -320442717, false, (String) objArr21[i3], null);
        }
        long j3 = ((Field) objE8).getLong(null);
        if (j3 == -1 || j3 + 2043 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            c11 = 5;
            Object[] objArr22 = new Object[2];
            objArr22[1] = 1725353525;
            objArr22[i3] = num;
            Object[] objArr23 = new Object[1];
            s((ViewConfiguration.getScrollDefaultDelay() >> 16) + 36, false, "\u000b\u000e\u0018ￍ\u0012\u0004\u000e\u0012ￍ\u0000\u0002\u0002\u0004\u0012\u0012ￍ\u0003\u000e\f\u0000\b\rￍ￣\u0000\u0013\u0000￮\u0001\t\u0004\u0002\u0013\ufff1\u0000\u0016\u0002\u000e\fￍ\u0000\u0012\u0012\u0000\u0000\u0001", (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 45, TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 155, objArr23);
            Class<?> cls6 = Class.forName(((String) objArr23[0]).intern());
            byte[] bArr3 = $$d;
            Object[] objArr24 = new Object[1];
            t(bArr3[5], (short) 232, (byte) (-bArr3[112]), objArr24);
            objArr2 = (Object[]) cls6.getMethod((String) objArr24[0], cls, cls).invoke(null, objArr22);
            Object objE9 = e.e(1255597248);
            if (objE9 == null) {
                int scrollDefaultDelay = 1105 - (ViewConfiguration.getScrollDefaultDelay() >> 16);
                int i27 = 19 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1));
                char bitsPerPixel = (char) (ImageFormat.getBitsPerPixel(0) + 3187);
                byte b19 = (byte) 0;
                Object[] objArr25 = new Object[1];
                q((byte) 8, b19, b19, objArr25);
                objE9 = e.a(scrollDefaultDelay, i27, bitsPerPixel, -323822119, false, (String) objArr25[0], null);
            }
            ((Field) objE9).set(null, objArr2);
            try {
                Long lValueOf3 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                Object objE10 = e.e(1250056122);
                if (objE10 == null) {
                    int fadingEdgeLength2 = (ViewConfiguration.getFadingEdgeLength() >> 16) + 1105;
                    int scrollDefaultDelay2 = (ViewConfiguration.getScrollDefaultDelay() >> 16) + 18;
                    char cIndexOf = (char) (3185 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, c3));
                    byte b20 = (byte) 2;
                    byte b21 = (byte) (b20 - 2);
                    Object[] objArr26 = new Object[1];
                    q(b20, b21, b21, objArr26);
                    objE10 = e.a(fadingEdgeLength2, scrollDefaultDelay2, cIndexOf, -320442717, false, (String) objArr26[0], null);
                }
                ((Field) objE10).set(null, lValueOf3);
            } catch (Exception unused2) {
                throw new RuntimeException();
            }
        } else {
            Object objE11 = e.e(1255597248);
            if (objE11 == null) {
                int edgeSlop = 1105 - (ViewConfiguration.getEdgeSlop() >> 16);
                int i28 = 19 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1));
                char c12 = (char) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 3185);
                int i29 = i3;
                byte b22 = (byte) i29;
                Object[] objArr27 = new Object[1];
                q((byte) 8, b22, b22, objArr27);
                objE11 = e.a(edgeSlop, i28, c12, -323822119, false, (String) objArr27[i29], null);
            }
            Object[] objArr28 = (Object[]) ((Field) objE11).get(null);
            objArr2 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
            int i30 = ((int[]) objArr28[0])[0];
            int i31 = ((int[]) objArr28[1])[0];
            String str4 = (String) objArr28[2];
            int elapsedCpuTime = (int) Process.getElapsedCpuTime();
            int i32 = (-1823402588) + (((~(45918010 | elapsedCpuTime)) | 738199749) * 576) + (((~((~elapsedCpuTime) | 784117759)) | 35431706) * 576) + 1726646645;
            int i33 = (i32 << 13) ^ i32;
            int i34 = i33 ^ (i33 >>> 17);
            ((int[]) objArr2[3])[0] = i34 ^ (i34 << 5);
        }
        if (((int[]) objArr2[0])[0] != ((int[]) objArr2[1])[0]) {
            new ArrayList().add((String) objArr2[2]);
            throw null;
        }
        Object[] objArr29 = {new int[]{i}, new int[]{i}, str, new int[1]};
        int i35 = ((int[]) objArr2[3])[0];
        int i36 = ((int[]) objArr2[0])[0];
        int i37 = ((int[]) objArr2[1])[0];
        String str5 = (String) objArr2[2];
        int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
        int i38 = ~iFreeMemory;
        int i39 = i35 + (-1285226076) + ((335651906 | i38) * (-192)) + (((~((-199121210) | i38)) | 192940329) * (-384)) + (((~(iFreeMemory | 534773115)) | (~(i38 | (-6180881))) | (~((-192940330) | iFreeMemory))) * 192);
        int i40 = (i39 << 13) ^ i39;
        int i41 = i40 ^ (i40 >>> 17);
        ((int[]) objArr29[3])[0] = i41 ^ (i41 << 5);
        Object objE12 = e.e(1249132601);
        if (objE12 == null) {
            int i42 = (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 1104;
            int i43 = 18 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
            char cMyTid = (char) (3186 - (Process.myTid() >> 22));
            byte b23 = (byte) ($$b & 3);
            byte b24 = (byte) (b23 - 1);
            Object[] objArr30 = new Object[1];
            q(b23, b24, b24, objArr30);
            objE12 = e.a(i42, i43, cMyTid, -334464736, false, (String) objArr30[0], null);
        }
        long j4 = ((Field) objE12).getLong(null);
        if (j4 == -1 || j4 + 1925 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            Object[] objArr31 = new Object[1];
            s(24 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'), true, "\ufffe\u0002\u000f\u0005\ufff1\u0016\u0011\u0006\u0013\u0006\u0011\u0000\uffdeￋ\r\r\ufffeￋ\u0001\u0006\f\u000f\u0001\u000b\ufffe\u0001", 27 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), View.getDefaultSize(0, 0) + 157, objArr31);
            Class<?> cls7 = Class.forName(((String) objArr31[0]).intern());
            Object[] objArr32 = new Object[1];
            s((ViewConfiguration.getScrollBarSize() >> 8) + 14, false, "\ufffb\u0004\nￗ\u0006\u0006\u0002\uffff\ufff9\ufff7\n\uffff\u0005\u0004\ufff9\u000b\b\b", 18 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), 165 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), objArr32);
            Context applicationContext2 = (Context) cls7.getMethod(((String) objArr32[0]).intern(), null).invoke(null, null);
            if (applicationContext2 != null) {
                int i44 = k + 65;
                r = i44 % 128;
                if (i44 % 2 == 0) {
                    throw null;
                }
                applicationContext2 = ((applicationContext2 instanceof ContextWrapper) && ((ContextWrapper) applicationContext2).getBaseContext() == null) ? null : applicationContext2.getApplicationContext();
            }
            Object[] objArr33 = new Object[1];
            p(new int[]{-159816126, 1340917203, 1109740815, 1045028423, 830879656, -1611092510, 732114150, -961198095, 213040853, -858767744, -695443770, -1755145795, 1848783169, 145455228, -1098969132, 1344259933, 509694234, 164898248, -740672737, 1040604311, -1688756359, 1023045181, -1080018780, -1575706728, 1089146376, 657232622, -175945671, 310405811, -765864442, 593889897}, TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 60, objArr33);
            Class<?> cls8 = Class.forName(((String) objArr33[0]).intern());
            byte[] bArr4 = $$d;
            Object[] objArr34 = new Object[1];
            t(bArr4[c11], (short) 232, (byte) (-bArr4[112]), objArr34);
            String str6 = (String) objArr34[0];
            Object[] objArr35 = new Object[1];
            u((-2103857483) - (ViewConfiguration.getEdgeSlop() >> 16), (short) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (ViewConfiguration.getScrollBarFadeDuration() >> 16) - 2138892581, (byte) Color.argb(0, 0, 0, 0), (-26) - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), objArr35);
            objArr3 = (Object[]) cls8.getMethod(str6, Class.forName((String) objArr35[0]), cls, cls).invoke(null, applicationContext2, num, 1544865343);
            if (applicationContext2 != null) {
                Object objE13 = e.e(1251903164);
                if (objE13 == null) {
                    int windowTouchSlop = 1105 - (ViewConfiguration.getWindowTouchSlop() >> 8);
                    int iResolveSize = View.resolveSize(0, 0) + 18;
                    char mode = (char) (3186 - View.MeasureSpec.getMode(0));
                    byte length = (byte) $$a.length;
                    byte b25 = (byte) (length - 4);
                    Object[] objArr36 = new Object[1];
                    q(length, b25, b25, objArr36);
                    objE13 = e.a(windowTouchSlop, iResolveSize, mode, -319111259, false, (String) objArr36[0], null);
                }
                ((Field) objE13).set(null, objArr3);
                try {
                    Long lValueOf4 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    Object objE14 = e.e(1249132601);
                    if (objE14 == null) {
                        int i45 = (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 1104;
                        int minimumFlingVelocity = 18 - (ViewConfiguration.getMinimumFlingVelocity() >> 16);
                        char maxKeyCode = (char) (3186 - (KeyEvent.getMaxKeyCode() >> 16));
                        byte b26 = (byte) ($$b & 3);
                        byte b27 = (byte) (b26 - 1);
                        Object[] objArr37 = new Object[1];
                        q(b26, b27, b27, objArr37);
                        objE14 = e.a(i45, minimumFlingVelocity, maxKeyCode, -334464736, false, (String) objArr37[0], null);
                    }
                    ((Field) objE14).set(null, lValueOf4);
                } catch (Exception unused3) {
                    throw new RuntimeException();
                }
            }
        } else {
            r = (k + 63) % 128;
            Object objE15 = e.e(1251903164);
            if (objE15 == null) {
                int iResolveOpacity = Drawable.resolveOpacity(0, 0) + 1105;
                int tapTimeout = (ViewConfiguration.getTapTimeout() >> 16) + 18;
                char mirror3 = (char) (AndroidCharacter.getMirror('0') + 3138);
                byte length2 = (byte) $$a.length;
                byte b28 = (byte) (length2 - 4);
                Object[] objArr38 = new Object[1];
                q(length2, b28, b28, objArr38);
                objE15 = e.a(iResolveOpacity, tapTimeout, mirror3, -319111259, false, (String) objArr38[0], null);
            }
            Object[] objArr39 = (Object[]) ((Field) objE15).get(null);
            objArr3 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
            int i46 = ((int[]) objArr39[0])[0];
            int i47 = ((int[]) objArr39[1])[0];
            String str7 = (String) objArr39[2];
            int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
            int i48 = (-858930262) + (((~((~iMaxMemory) | 931107583)) | 134220800) * 529) + (((~(iMaxMemory | 931107583)) | 203394138) * 529) + 1544865343;
            int i49 = (i48 << 13) ^ i48;
            int i50 = i49 ^ (i49 >>> 17);
            ((int[]) objArr3[3])[0] = i50 ^ (i50 << 5);
            r = (k + 35) % 128;
        }
        if (((int[]) objArr3[0])[0] != ((int[]) objArr3[1])[0]) {
            throw null;
        }
        r = (k + 21) % 128;
        Object[] objArr40 = {new int[]{i}, new int[]{i}, str, new int[1]};
        int i51 = ((int[]) objArr3[3])[0];
        int i52 = ((int[]) objArr3[0])[0];
        int i53 = ((int[]) objArr3[1])[0];
        String str8 = (String) objArr3[2];
        int iNextInt = new Random().nextInt();
        int i54 = i51 + ((((~((-102957145) | iNextInt)) | 589170196) * 398) - 1900629884) + (((~((~iNextInt) | (-102957145))) | 589170196) * 398);
        int i55 = (i54 << 13) ^ i54;
        int i56 = i55 ^ (i55 >>> 17);
        ((int[]) objArr40[3])[0] = i56 ^ (i56 << 5);
        Object objE16 = e.e(-985596756);
        if (objE16 == null) {
            int i57 = (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 1218;
            int absoluteGravity = 19 - Gravity.getAbsoluteGravity(0, 0);
            char cBlue = (char) Color.blue(0);
            byte b29 = (byte) 0;
            byte b30 = b29;
            Object[] objArr41 = new Object[1];
            q(b29, b30, b30, objArr41);
            objE16 = e.a(i57, absoluteGravity, cBlue, 1663354293, false, (String) objArr41[0], null);
        }
        long j5 = ((Field) objE16).getLong(null);
        if (j5 == -1 || j5 + 2005 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            c = 6;
            c2 = 7;
            try {
                Object[] objArr42 = {num, num, -1761163550};
                Object objE17 = e.e(249143945);
                if (objE17 == null) {
                    int scrollBarSize = (ViewConfiguration.getScrollBarSize() >> 8) + 1217;
                    int iLastIndexOf = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 20;
                    char c13 = (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                    byte b31 = (byte) ($$b & 3);
                    byte b32 = (byte) (b31 - 1);
                    Object[] objArr43 = new Object[1];
                    q(b31, b32, b32, objArr43);
                    objE17 = e.a(scrollBarSize, iLastIndexOf, c13, -1463968880, false, (String) objArr43[0], new Class[]{cls, cls, cls});
                }
                objArr4 = (Object[]) ((Method) objE17).invoke(null, objArr42);
                Object objE18 = e.e(-981902672);
                if (objE18 == null) {
                    int i58 = 1218 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1));
                    int i59 = (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 20;
                    char maximumDrawingCacheSize = (char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                    byte length3 = (byte) $$a.length;
                    byte b33 = (byte) (length3 - 4);
                    Object[] objArr44 = new Object[1];
                    q(length3, b33, b33, objArr44);
                    objE18 = e.a(i58, i59, maximumDrawingCacheSize, 1662870441, false, (String) objArr44[0], null);
                }
                ((Field) objE18).set(null, objArr4);
                try {
                    Long lValueOf5 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    Object objE19 = e.e(-985596756);
                    if (objE19 == null) {
                        int pressedStateDuration = (ViewConfiguration.getPressedStateDuration() >> 16) + 1217;
                        int touchSlop2 = 19 - (ViewConfiguration.getTouchSlop() >> 8);
                        char cIndexOf2 = (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                        byte b34 = (byte) 0;
                        byte b35 = b34;
                        Object[] objArr45 = new Object[1];
                        q(b34, b35, b35, objArr45);
                        objE19 = e.a(pressedStateDuration, touchSlop2, cIndexOf2, 1663354293, false, (String) objArr45[0], null);
                    }
                    ((Field) objE19).set(null, lValueOf5);
                } catch (Exception unused4) {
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
            Object objE20 = e.e(-981902672);
            if (objE20 == null) {
                int iIndexOf4 = 1216 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0');
                int i60 = 20 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1));
                char cLastIndexOf = (char) ((-1) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'));
                byte length4 = (byte) $$a.length;
                byte b36 = (byte) (length4 - 4);
                c = 6;
                c2 = 7;
                Object[] objArr46 = new Object[1];
                q(length4, b36, b36, objArr46);
                objE20 = e.a(iIndexOf4, i60, cLastIndexOf, 1662870441, false, (String) objArr46[0], null);
            } else {
                c = 6;
                c2 = 7;
            }
            Object[] objArr47 = (Object[]) ((Field) objE20).get(null);
            objArr4 = new Object[10];
            objArr4[4] = new int[]{i};
            objArr4[8] = new int[]{i};
            objArr4[9] = new int[1];
            int i61 = ((int[]) objArr47[4])[0];
            int i62 = ((int[]) objArr47[8])[0];
            String str9 = (String) objArr47[c11];
            String str10 = (String) objArr47[3];
            String str11 = (String) objArr47[c2];
            String str12 = (String) objArr47[1];
            String str13 = (String) objArr47[0];
            String str14 = (String) objArr47[c];
            String str15 = (String) objArr47[2];
            objArr4[c11] = str9;
            objArr4[3] = str10;
            objArr4[c2] = str11;
            objArr4[1] = str12;
            objArr4[0] = str13;
            objArr4[c] = str14;
            objArr4[2] = str15;
            int i63 = ~(((int) Process.getStartElapsedRealtime()) | (-30457761));
            int i64 = (((((-1039843236) | i63) * (-196)) - 1228499802) + ((i63 | 1009385475) * 196)) - 1761163550;
            int i65 = (i64 << 13) ^ i64;
            int i66 = i65 ^ (i65 >>> 17);
            ((int[]) objArr4[9])[0] = i66 ^ (i66 << 5);
            num = num;
        }
        int i67 = ((int[]) objArr4[8])[0];
        int i68 = ((int[]) objArr4[4])[0];
        if (i68 == i67) {
            objArr5 = new Object[10];
            objArr5[4] = new int[]{i};
            objArr5[8] = new int[]{i};
            objArr5[9] = new int[1];
            int i69 = ((int[]) objArr4[9])[0];
            int i70 = ((int[]) objArr4[4])[0];
            int i71 = ((int[]) objArr4[8])[0];
            String str16 = (String) objArr4[c11];
            String str17 = (String) objArr4[3];
            String str18 = (String) objArr4[c2];
            String str19 = (String) objArr4[1];
            String str20 = (String) objArr4[0];
            String str21 = (String) objArr4[c];
            String str22 = (String) objArr4[2];
            objArr5[c11] = str16;
            objArr5[3] = str17;
            objArr5[c2] = str18;
            objArr5[1] = str19;
            objArr5[0] = str20;
            objArr5[c] = str21;
            objArr5[2] = str22;
            int id = (int) Thread.currentThread().getId();
            int i72 = i69 + 841649534 + (((~((~id) | (-545565523))) | (~(968884218 | id))) * (-302)) + ((~((-545565523) | id)) * (-604)) + (((~(id | 423318696)) | 403833888) * 302);
            int i73 = (i72 << 13) ^ i72;
            int i74 = i73 ^ (i73 >>> 17);
            ((int[]) objArr5[9])[0] = i74 ^ (i74 << 5);
            i5 = 0;
        } else {
            ArrayList arrayList = new ArrayList();
            arrayList.add((String) objArr4[c11]);
            arrayList.add((String) objArr4[3]);
            arrayList.add((String) objArr4[c2]);
            arrayList.add((String) objArr4[1]);
            arrayList.add((String) objArr4[0]);
            arrayList.add((String) objArr4[c]);
            arrayList.add((String) objArr4[2]);
            int[] iArr3 = new int[i68];
            int i75 = i68 - 1;
            iArr3[i75] = 1;
            Toast.makeText((Context) null, iArr3[((i68 * i75) % 2) - 1], 1).show();
            objArr5 = new Object[10];
            objArr5[4] = new int[]{i};
            objArr5[8] = new int[]{i};
            objArr5[9] = new int[1];
            int i76 = ((int[]) objArr4[9])[0];
            int i77 = ((int[]) objArr4[4])[0];
            int i78 = ((int[]) objArr4[8])[0];
            String str23 = (String) objArr4[c11];
            String str24 = (String) objArr4[3];
            String str25 = (String) objArr4[c2];
            String str26 = (String) objArr4[1];
            String str27 = (String) objArr4[0];
            String str28 = (String) objArr4[c];
            String str29 = (String) objArr4[2];
            objArr5[c11] = str23;
            objArr5[3] = str24;
            objArr5[c2] = str25;
            objArr5[1] = str26;
            objArr5[0] = str27;
            objArr5[c] = str28;
            objArr5[2] = str29;
            int iActiveCount2 = Thread.activeCount();
            int i79 = ~iActiveCount2;
            int i80 = i76 + 1459616976 + (((~((-649145298) | i79)) | (~((-339223730) | iActiveCount2))) * 210) + (((~(iActiveCount2 | (-578882369))) | (~(i79 | (-268960801)))) * 210);
            int i81 = (i80 << 13) ^ i80;
            int i82 = i81 ^ (i81 >>> 17);
            i5 = 0;
            ((int[]) objArr5[9])[0] = i82 ^ (i82 << 5);
        }
        Object objE21 = e.e(-1809090998);
        if (objE21 == null) {
            int jumpTapTimeout = (ViewConfiguration.getJumpTapTimeout() >> 16) + 1293;
            int iResolveSize2 = View.resolveSize(i5, i5) + 19;
            char maxKeyCode2 = (char) (KeyEvent.getMaxKeyCode() >> 16);
            byte length5 = (byte) $$a.length;
            byte b37 = (byte) (length5 - 4);
            Object[] objArr48 = new Object[1];
            q(length5, b37, b37, objArr48);
            objE21 = e.a(jumpTapTimeout, iResolveSize2, maxKeyCode2, 844058451, false, (String) objArr48[0], null);
        }
        long j10 = ((Field) objE21).getLong(null);
        if (j10 != -1) {
            int i83 = k + 13;
            r = i83 % 128;
            if (i83 % 2 != 0 ? j10 + 1862 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue() : (j10 ^ 1862) < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                Object[] objArr49 = {num, 498201068};
                objE3 = e.e(1971195958);
                if (objE3 == null) {
                    int iCombineMeasuredStates = 1293 - View.combineMeasuredStates(0, 0);
                    int mode2 = View.MeasureSpec.getMode(0) + 19;
                    char cResolveOpacity = (char) Drawable.resolveOpacity(0, 0);
                    byte b38 = (byte) ($$b & 3);
                    byte b39 = (byte) (b38 - 1);
                    Object[] objArr50 = new Object[1];
                    q(b38, b39, b39, objArr50);
                    objE3 = e.a(iCombineMeasuredStates, mode2, cResolveOpacity, -753260241, false, (String) objArr50[0], new Class[]{cls, cls});
                }
                objArr6 = (Object[]) ((Method) objE3).invoke(null, objArr49);
                objE4 = e.e(-1812785082);
                if (objE4 == null) {
                    int edgeSlop2 = 1293 - (ViewConfiguration.getEdgeSlop() >> 16);
                    int scrollBarSize2 = 19 - (ViewConfiguration.getScrollBarSize() >> 8);
                    char defaultSize = (char) View.getDefaultSize(0, 0);
                    byte b40 = (byte) 0;
                    byte b41 = b40;
                    Object[] objArr51 = new Object[1];
                    q(b40, b41, b41, objArr51);
                    objE4 = e.a(edgeSlop2, scrollBarSize2, defaultSize, 899096927, false, (String) objArr51[0], null);
                }
                ((Field) objE4).set(null, objArr6);
                try {
                    Long lValueOf6 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    objE5 = e.e(-1809090998);
                    if (objE5 == null) {
                        int maximumDrawingCacheSize2 = (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 1293;
                        int i84 = 19 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1));
                        char pressedStateDuration2 = (char) (ViewConfiguration.getPressedStateDuration() >> 16);
                        byte length6 = (byte) $$a.length;
                        byte b42 = (byte) (length6 - 4);
                        Object[] objArr52 = new Object[1];
                        q(length6, b42, b42, objArr52);
                        objE5 = e.a(maximumDrawingCacheSize2, i84, pressedStateDuration2, 844058451, false, (String) objArr52[0], null);
                    }
                    ((Field) objE5).set(null, lValueOf6);
                } catch (Exception unused5) {
                    throw new RuntimeException();
                }
            } else {
                Object objE22 = e.e(-1812785082);
                if (objE22 == null) {
                    int iMyTid = 1293 - (Process.myTid() >> 22);
                    int scrollBarFadeDuration2 = (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 19;
                    char cIndexOf3 = (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING);
                    byte b43 = (byte) 0;
                    byte b44 = b43;
                    Object[] objArr53 = new Object[1];
                    q(b43, b44, b44, objArr53);
                    objE22 = e.a(iMyTid, scrollBarFadeDuration2, cIndexOf3, 899096927, false, (String) objArr53[0], null);
                }
                Object[] objArr54 = (Object[]) ((Field) objE22).get(null);
                objArr6 = new Object[]{new int[]{i}, new int[]{i}, new int[1]};
                int i85 = ((int[]) objArr54[0])[0];
                int i86 = ((int[]) objArr54[1])[0];
                int i87 = (int) Runtime.getRuntime().totalMemory();
                int i88 = ~((-176542353) | i87);
                int i89 = ~i87;
                int i90 = i88 | (~(406976988 | i89));
                int i91 = ~(176542352 | i89);
                int i92 = 1938331452 + ((i90 | i91) * (-516)) + (((~(i87 | (-134336657))) | (~((-272640333) | i89))) * 516) + ((272640332 | i91) * 516) + 498201068;
                int i93 = (i92 << 13) ^ i92;
                int i94 = i93 ^ (i93 >>> 17);
                ((int[]) objArr6[2])[0] = i94 ^ (i94 << 5);
            }
        } else {
            Object[] objArr410 = {num, 498201068};
            objE3 = e.e(1971195958);
            if (objE3 == null) {
                int iCombineMeasuredStates2 = 1293 - View.combineMeasuredStates(0, 0);
                int mode3 = View.MeasureSpec.getMode(0) + 19;
                char cResolveOpacity2 = (char) Drawable.resolveOpacity(0, 0);
                byte b310 = (byte) ($$b & 3);
                byte b311 = (byte) (b310 - 1);
                Object[] objArr55 = new Object[1];
                q(b310, b311, b311, objArr55);
                objE3 = e.a(iCombineMeasuredStates2, mode3, cResolveOpacity2, -753260241, false, (String) objArr55[0], new Class[]{cls, cls});
            }
            objArr6 = (Object[]) ((Method) objE3).invoke(null, objArr410);
            objE4 = e.e(-1812785082);
            if (objE4 == null) {
                int edgeSlop3 = 1293 - (ViewConfiguration.getEdgeSlop() >> 16);
                int scrollBarSize3 = 19 - (ViewConfiguration.getScrollBarSize() >> 8);
                char defaultSize2 = (char) View.getDefaultSize(0, 0);
                byte b45 = (byte) 0;
                byte b46 = b45;
                Object[] objArr56 = new Object[1];
                q(b45, b46, b46, objArr56);
                objE4 = e.a(edgeSlop3, scrollBarSize3, defaultSize2, 899096927, false, (String) objArr56[0], null);
            }
            ((Field) objE4).set(null, objArr6);
            Long lValueOf7 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
            objE5 = e.e(-1809090998);
            if (objE5 == null) {
                int maximumDrawingCacheSize3 = (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 1293;
                int i810 = 19 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1));
                char pressedStateDuration3 = (char) (ViewConfiguration.getPressedStateDuration() >> 16);
                byte length7 = (byte) $$a.length;
                byte b47 = (byte) (length7 - 4);
                Object[] objArr57 = new Object[1];
                q(length7, b47, b47, objArr57);
                objE5 = e.a(maximumDrawingCacheSize3, i810, pressedStateDuration3, 844058451, false, (String) objArr57[0], null);
            }
            ((Field) objE5).set(null, lValueOf7);
        }
        int i95 = ((int[]) objArr6[1])[0];
        int i96 = ((int[]) objArr6[0])[0];
        if (i96 == i95) {
            objArr7 = new Object[]{new int[]{i}, new int[]{i}, new int[1]};
            int i97 = ((int[]) objArr6[2])[0];
            int i98 = ((int[]) objArr6[0])[0];
            int i99 = ((int[]) objArr6[1])[0];
            int iMyTid2 = Process.myTid();
            int i100 = i97 + (((651160556 + (((~(115954713 | iMyTid2)) | (-699474055)) * (-948))) + ((~((~iMyTid2) | (-688922759))) * (-948))) - 1480336180);
            int i101 = (i100 << 13) ^ i100;
            int i102 = i101 ^ (i101 >>> 17);
            ((int[]) objArr7[2])[0] = i102 ^ (i102 << 5);
            i10 = 0;
        } else {
            int[] iArr4 = new int[i96];
            int i103 = i96 - 1;
            iArr4[i103] = 1;
            Toast.makeText((Context) null, iArr4[((i96 * i103) % 2) - 1], 1).show();
            objArr7 = new Object[]{new int[]{i}, new int[]{i}, new int[1]};
            int i104 = ((int[]) objArr6[2])[0];
            int i105 = ((int[]) objArr6[0])[0];
            int i106 = ((int[]) objArr6[1])[0];
            int iMyUid = Process.myUid();
            int i107 = i104 + ((((~((-310916582) | iMyUid)) | 41951584) * (-566)) - 1441687892) + ((~(iMyUid | (-268964998))) * 566);
            int i108 = (i107 << 13) ^ i107;
            int i109 = i108 ^ (i108 >>> 17);
            i10 = 0;
            ((int[]) objArr7[2])[0] = i109 ^ (i109 << 5);
        }
        try {
            Object[] objArr58 = new Object[1];
            s(TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i10) + 6, false, "\ufff1\u001a\ufff0￮\u001a\uffef\ufff5\u001a", 8 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), (ViewConfiguration.getJumpTapTimeout() >> 16) + 124, objArr58);
            String strIntern3 = ((String) objArr58[0]).intern();
            Object[] objArr59 = new Object[1];
            s(1 - (ViewConfiguration.getFadingEdgeLength() >> 16), true, "\u0001\uffff", 2 - (KeyEvent.getMaxKeyCode() >> 16), TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 126, objArr59);
            String strConcat = strIntern3.concat(((String) objArr59[0]).intern());
            int i110 = ((int[]) objArr20[3])[0];
            int i111 = ((i110 * i110) - (~(-(763318297 * i110)))) - 1;
            int i112 = -(i110 * (-438024941));
            int i113 = ((i111 ^ i112) + ((i112 & i111) << 1)) - (-1337790436);
            int i114 = i113 >> 25;
            int i115 = (((i114 | (-255)) << 1) - (i114 ^ (-255))) / 128;
            int i116 = (i113 - (~((i115 ^ 1) + ((i115 & 1) << 1)))) - 1;
            int i117 = i113 >> 15;
            int i118 = ((((-262143) | i117) << 1) - (i117 ^ (-262143))) / 131072;
            int i119 = -(i116 ^ (((i118 | 1) << 1) - (i118 ^ 1)));
            int i120 = (i119 ^ 1) + ((i119 & 1) << 1);
            int i121 = i120 >> 26;
            int i122 = (((i121 | SignalFilter.MIN_RSSI) << 1) - (i121 ^ SignalFilter.MIN_RSSI)) / 64;
            int i123 = 1840349 / (((-(((i122 ^ 1) + ((i122 & 1) << 1)) + 1)) & i120) * 1981);
            int i124 = ((int[]) objArr29[3])[0];
            int i125 = ((i124 * i124) - (~(-(135349334 * i124)))) - 1;
            int i126 = -(i124 * (-1216493892));
            int i127 = (i125 ^ i126) + ((i126 & i125) << 1);
            int i128 = (i127 & (-1901747375)) + ((-1901747375) | i127);
            int i129 = i128 >> 22;
            int i130 = (((i129 | (-2047)) << 1) - (i129 ^ (-2047))) / 1024;
            int i131 = (i130 ^ 1) + ((i130 & 1) << 1);
            int i132 = ((i128 | i131) << 1) - (i131 ^ i128);
            int i133 = i128 >> 25;
            int i134 = -(i132 ^ ((((i133 ^ (-255)) + ((i133 & (-255)) << 1)) / 128) + 1));
            int i135 = ((i134 | 7) << 1) - (i134 ^ 7);
            int i136 = i135 >> 19;
            int i137 = ((i136 ^ (-16383)) + ((i136 & (-16383)) << 1)) / 8192;
            int i138 = ((i137 | 1) << 1) - (i137 ^ 1);
            int i139 = i123 + (5000646 / (((-((i138 ^ 1) + ((i138 & 1) << 1))) & i135) * 1022));
            int i140 = ((int[]) objArr40[3])[0];
            int i141 = ((i140 * i140) - (~(-(866308319 * i140)))) - 1;
            int i142 = -(i140 * (-876824439));
            int i143 = ((i141 ^ i142) + ((i142 & i141) << 1)) - (-490479248);
            int i144 = ((i143 >> 24) - 511) / MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
            int i145 = ((i144 | 1) << 1) - (i144 ^ 1);
            int i146 = (i143 ^ i145) + ((i145 & i143) << 1);
            int i147 = i143 >> 21;
            int i148 = (-(i146 ^ ((((i147 ^ (-4095)) + ((i147 & (-4095)) << 1)) / RecyclerView.n.FLAG_MOVED) + 1))) + 9;
            int i149 = ((i148 >> 27) - 63) / 32;
            int i150 = ((i149 | 1) << 1) - (i149 ^ 1);
            int i151 = i139 + (1753974 / ((i148 & (-((i150 & 1) + (i150 | 1)))) * 401));
            int i152 = ((int[]) objArr5[9])[0];
            int i153 = i152 * i152;
            int i154 = -(1526440140 * i152);
            int i155 = (i153 ^ i154) + ((i153 & i154) << 1);
            int i156 = -(i152 * 1453759204);
            int i157 = (i155 & i156) + (i156 | i155);
            int i158 = (i157 ^ 1042982464) + ((1042982464 & i157) << 1);
            int i159 = i158 >> 25;
            int i160 = ((i159 & (-255)) + (i159 | (-255))) / 128;
            int i161 = ((i160 | 1) << 1) - (i160 ^ 1);
            int i162 = (i158 & i161) + (i161 | i158);
            int i163 = i158 >> 27;
            int i164 = ((i163 & (-63)) + (i163 | (-63))) / 32;
            int i165 = (-((((i164 | 1) << 1) - (i164 ^ 1)) ^ i162)) + 3;
            int i166 = ((i165 >> 23) - 1023) / 512;
            int i167 = ((i166 | 1) << 1) - (i166 ^ 1);
            int i168 = i151 + (220176 / ((i165 & (-((i167 ^ 1) + ((i167 & 1) << 1)))) * 278));
            int i169 = ((int[]) objArr7[2])[0];
            int i170 = i169 * i169;
            int i171 = -(603153127 * i169);
            int i172 = (i170 ^ i171) + ((i170 & i171) << 1);
            int i173 = -(i169 * (-818914295));
            int i174 = ((i172 | i173) << 1) - (i173 ^ i172);
            int i175 = ((i174 | 1493321792) << 1) - (1493321792 ^ i174);
            int i176 = i175 >> 18;
            int i177 = ((i176 ^ (-32767)) + ((i176 & (-32767)) << 1)) / 16384;
            int i178 = (i177 ^ 1) + ((i177 & 1) << 1);
            int i179 = (i175 ^ i178) + ((i178 & i175) << 1);
            int i180 = i175 >> 25;
            int i181 = (((i180 | (-255)) << 1) - (i180 ^ (-255))) / 128;
            int i182 = -(((i181 ^ 1) + ((i181 & 1) << 1)) ^ i179);
            int i183 = ((i182 | 1) << 1) - (i182 ^ 1);
            int i184 = i183 >> 17;
            int i185 = (((-65535) & i184) + (i184 | (-65535))) / 32768;
            int i186 = (i185 & 1) + (i185 | 1);
            d = KeyFactory.getInstance(strConcat.substring(i168 + ((-751290) / (((-((i186 & 1) + (i186 | 1))) & i183) * 317))));
            r = (k + 123) % 128;
            try {
                Object[] objArr60 = new Object[1];
                s(TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 1, true, "\u0001\uffff", 1 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), 126 - (ViewConfiguration.getScrollBarSize() >> 8), objArr60);
                e = KeyPairGenerator.getInstance(((String) objArr60[0]).intern());
                try {
                    Object[] objArr61 = new Object[1];
                    s((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), true, "\u0001\uffff", ImageFormat.getBitsPerPixel(0) + 3, 126 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0), objArr61);
                    AlgorithmParameters algorithmParameters = AlgorithmParameters.getInstance(((String) objArr61[0]).intern());
                    Object[] objArr62 = new Object[1];
                    s(9 - Gravity.getAbsoluteGravity(0, 0), false, " \u0012\u0010\u001d\uffdf￢￣\u001f\uffde", (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 9, 141 - Gravity.getAbsoluteGravity(0, 0), objArr62);
                    algorithmParameters.init(new ECGenParameterSpec(((String) objArr62[0]).intern()));
                    a = (ECParameterSpec) algorithmParameters.getParameterSpec(ECParameterSpec.class);
                } catch (NoSuchAlgorithmException | InvalidParameterSpecException e2) {
                    StringBuilder sb = new StringBuilder();
                    Object[] objArr63 = new Object[1];
                    p(new int[]{1737074964, -2025102453, 29013442, -665146097, -1646146091, 1711999891, -282412328, 413856140, -1013413338, -606387537, -1778181600, 1947525827, 2110736895, 1983995494}, ExpandableListView.getPackedPositionChild(0L) + 26, objArr63);
                    sb.append(((String) objArr63[0]).intern());
                    sb.append(e2.getMessage());
                    throw new UnsupportedOperationException(sb.toString());
                }
            } catch (NoSuchAlgorithmException unused6) {
                Object[] objArr64 = new Object[1];
                s(4 - Gravity.getAbsoluteGravity(0, 0), true, "ￄ\u001d\t\uffef\uffe7￩ￄ\uffde\b\t\u0018\u0016\u0013\u0014\u0014\u0019\u0017ￄ\u0018\u0013\u0012ￄ\t\u0014\u001d\u0018", 26 - View.resolveSize(0, 0), View.resolveSize(0, 0) + 150, objArr64);
                throw new UnsupportedOperationException(((String) objArr64[0]).intern());
            }
        } catch (NoSuchAlgorithmException unused7) {
            Object[] objArr65 = new Object[1];
            s(5 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), true, "ￄ\u001d\t\uffef\uffe7￩ￄ\uffde\b\t\u0018\u0016\u0013\u0014\u0014\u0019\u0017ￄ\u0018\u0013\u0012ￄ\t\u0014\u001d\u0018", 26 - Color.green(0), 150 - KeyEvent.normalizeMetaState(0), objArr65);
            throw new UnsupportedOperationException(((String) objArr65[0]).intern());
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0955  */
    /* JADX WARN: Code duplicated, block: B:102:0x09c0  */
    /* JADX WARN: Code duplicated, block: B:105:0x0a4c  */
    /* JADX WARN: Code duplicated, block: B:116:0x0b95  */
    /* JADX WARN: Code duplicated, block: B:119:0x0bb6 A[Catch: all -> 0x13de, TryCatch #7 {all -> 0x13de, blocks: (B:147:0x0f66, B:149:0x0f7c, B:150:0x0fbe, B:117:0x0b9a, B:119:0x0bb6, B:120:0x0bf6), top: B:204:0x0b9a }] */
    /* JADX WARN: Code duplicated, block: B:123:0x0c09  */
    /* JADX WARN: Code duplicated, block: B:128:0x0c6a  */
    /* JADX WARN: Code duplicated, block: B:129:0x0ca0  */
    /* JADX WARN: Code duplicated, block: B:133:0x0cbc  */
    /* JADX WARN: Code duplicated, block: B:134:0x0d54  */
    /* JADX WARN: Code duplicated, block: B:137:0x0e48  */
    /* JADX WARN: Code duplicated, block: B:146:0x0f63  */
    /* JADX WARN: Code duplicated, block: B:149:0x0f7c A[Catch: all -> 0x13de, TryCatch #7 {all -> 0x13de, blocks: (B:147:0x0f66, B:149:0x0f7c, B:150:0x0fbe, B:117:0x0b9a, B:119:0x0bb6, B:120:0x0bf6), top: B:204:0x0b9a }] */
    /* JADX WARN: Code duplicated, block: B:153:0x0fd0  */
    /* JADX WARN: Code duplicated, block: B:158:0x1025  */
    /* JADX WARN: Code duplicated, block: B:162:0x1072  */
    /* JADX WARN: Code duplicated, block: B:168:0x13c8  */
    public b() throws Throwable {
        Object[] objArr;
        Object[] objArr2;
        Object[] objArr3;
        int i2;
        int i3;
        Object[] objArr4;
        Object objE;
        long j2;
        char c;
        char c2;
        Object objE2;
        Object[] objArr5;
        Object objE3;
        Object objE4;
        int i4;
        int i5;
        Object[] objArr6;
        Object objE5;
        long j3;
        Object objE6;
        Object objE7;
        Object objE8;
        Object[] objArr7;
        Object obj;
        int i10;
        Object obj2;
        int i11;
        char c3;
        Object[] objArr8 = new Object[1];
        p(new int[]{710709029, -1421608069, 2130849234, 1532778550, -1823656714, 286748470, -1702130857, -220101601, 2010632844, 481010840, -1833226075, 446113865}, (ViewConfiguration.getEdgeSlop() >> 16) + 22, objArr8);
        Integer num = 0;
        String strIntern = ((String) objArr8[0]).intern();
        Object[] objArr9 = new Object[1];
        p(new int[]{1337643494, 1414732277, -408686202, 1469695423, -141348822, 1796197963, -1782382702, -1558953654}, TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 16, objArr9);
        String strIntern2 = ((String) objArr9[0]).intern();
        Object objE9 = e.e(1248209080);
        if (objE9 == null) {
            int tapTimeout = 1105 - (ViewConfiguration.getTapTimeout() >> 16);
            int i12 = (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 17;
            char cBlue = (char) (Color.blue(0) + 3186);
            byte b = (byte) 0;
            byte b2 = b;
            Object[] objArr10 = new Object[1];
            q(b, b2, b2, objArr10);
            objE9 = e.a(tapTimeout, i12, cBlue, -335408735, false, (String) objArr10[0], null);
        }
        long j4 = ((Field) objE9).getLong(null);
        Class cls = Integer.TYPE;
        if (j4 == -1 || j4 + 2012 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            Object[] objArr11 = new Object[1];
            s((ViewConfiguration.getScrollDefaultDelay() >> 16) + 25, true, "\ufffe\u0002\u000f\u0005\ufff1\u0016\u0011\u0006\u0013\u0006\u0011\u0000\uffdeￋ\r\r\ufffeￋ\u0001\u0006\f\u000f\u0001\u000b\ufffe\u0001", ImageFormat.getBitsPerPixel(0) + 27, 156 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'), objArr11);
            Class<?> cls2 = Class.forName(((String) objArr11[0]).intern());
            Object[] objArr12 = new Object[1];
            s(14 - Color.red(0), false, "\ufffb\u0004\nￗ\u0006\u0006\u0002\uffff\ufff9\ufff7\n\uffff\u0005\u0004\ufff9\u000b\b\b", (ViewConfiguration.getTapTimeout() >> 16) + 18, 164 - (ViewConfiguration.getTouchSlop() >> 8), objArr12);
            Context applicationContext = (Context) cls2.getMethod(((String) objArr12[0]).intern(), null).invoke(null, null);
            applicationContext = applicationContext != null ? ((applicationContext instanceof ContextWrapper) && ((ContextWrapper) applicationContext).getBaseContext() == null) ? null : applicationContext.getApplicationContext() : applicationContext;
            try {
                byte[] bArr = $$d;
                byte b3 = (byte) (bArr[9] - 1);
                short s = bArr[62];
                Object[] objArr13 = new Object[1];
                t(b3, s, (byte) (s & 27), objArr13);
                Class<?> cls3 = Class.forName((String) objArr13[0]);
                byte b4 = (byte) (bArr[5] - 1);
                Object[] objArr14 = new Object[1];
                t(b4, (short) (b4 | 24), (byte) (-bArr[112]), objArr14);
                String str = (String) objArr14[0];
                Object[] objArr15 = new Object[1];
                u(ImageFormat.getBitsPerPixel(0) - 2103857482, (short) Drawable.resolveOpacity(0, 0), (-2138892581) - Color.argb(0, 0, 0, 0), (byte) (Process.myPid() >> 22), TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) - 26, objArr15);
                objArr = (Object[]) cls3.getMethod(str, Class.forName((String) objArr15[0]), cls, cls, cls).invoke(null, applicationContext, num, num, -1280505357);
                if (applicationContext != null) {
                    Object objE10 = e.e(1250979643);
                    if (objE10 == null) {
                        int maximumDrawingCacheSize = (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 1105;
                        int absoluteGravity = 18 - Gravity.getAbsoluteGravity(0, 0);
                        char trimmedLength = (char) (3186 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING));
                        byte b5 = (byte) 3;
                        byte b10 = (byte) (b5 - 3);
                        Object[] objArr16 = new Object[1];
                        q(b5, b10, b10, objArr16);
                        objE10 = e.a(maximumDrawingCacheSize, absoluteGravity, trimmedLength, -319531486, false, (String) objArr16[0], null);
                    }
                    ((Field) objE10).set(null, objArr);
                    try {
                        Long lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        Object objE11 = e.e(1248209080);
                        if (objE11 == null) {
                            int i13 = 1106 - (ViewConfiguration.getGlobalActionKeyTimeout() > r11 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r11 ? 0 : -1));
                            int iMyPid = 18 - (Process.myPid() >> 22);
                            char scrollBarFadeDuration = (char) (3186 - (ViewConfiguration.getScrollBarFadeDuration() >> 16));
                            byte b11 = (byte) 0;
                            byte b12 = b11;
                            Object[] objArr17 = new Object[1];
                            q(b11, b12, b12, objArr17);
                            objE11 = e.a(i13, iMyPid, scrollBarFadeDuration, -335408735, false, (String) objArr17[0], null);
                        }
                        ((Field) objE11).set(null, lValueOf);
                    } catch (Exception unused) {
                        throw new RuntimeException();
                    }
                }
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        } else {
            Object objE12 = e.e(1250979643);
            if (objE12 == null) {
                int i14 = 1106 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
                int iAlpha = Color.alpha(0) + 18;
                char c4 = (char) (3186 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)));
                byte b13 = (byte) 3;
                byte b14 = (byte) (b13 - 3);
                c3 = 0;
                Object[] objArr18 = new Object[1];
                q(b13, b14, b14, objArr18);
                objE12 = e.a(i14, iAlpha, c4, -319531486, false, (String) objArr18[0], null);
            } else {
                c3 = 0;
            }
            Object[] objArr19 = (Object[]) ((Field) objE12).get(null);
            objArr = new Object[4];
            int[] iArr = new int[1];
            objArr[c3] = iArr;
            int[] iArr2 = new int[1];
            objArr[1] = iArr2;
            objArr[r5] = new int[1];
            int i15 = ((int[]) objArr19[c3])[c3];
            int i16 = ((int[]) objArr19[1])[c3];
            String str2 = (String) objArr19[2];
            iArr[c3] = i15;
            iArr2[c3] = i16;
            objArr[2] = str2;
            int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
            int i17 = (((138826248 + (((~(iMaxMemory | 49418040)) | (-678295405)) * (-465))) + ((49418040 | (~((-678295405) | iMaxMemory))) * 930)) + ((iMaxMemory | (-672002117)) * 465)) - 1280505357;
            int i18 = (i17 << 13) ^ i17;
            int i19 = i18 ^ (i18 >>> 17);
            ((int[]) objArr[3])[c3] = i19 ^ (i19 << 5);
        }
        int i20 = ((int[]) objArr[1])[0];
        int i21 = ((int[]) objArr[0])[0];
        if (i21 != i20) {
            throw new RuntimeException(String.valueOf(i21));
        }
        Object[] objArr20 = {new int[]{i}, new int[]{i}, str, new int[1]};
        int i22 = ((int[]) objArr[3])[0];
        int i23 = ((int[]) objArr[0])[0];
        int i24 = ((int[]) objArr[1])[0];
        String str3 = (String) objArr[2];
        int iNextInt = new Random().nextInt();
        int i25 = ~iNextInt;
        int i26 = i22 + 295076880 + (((~((-210709224) | i25)) | (~((-517004222) | i25))) * (-867)) + (((~((-210709224) | iNextInt)) | 209717925 | (~((-517004222) | iNextInt))) * (-1734)) + (((~(iNextInt | (-307286297))) | (~(i25 | (-209717926))) | (~((-991299) | iNextInt))) * 867);
        int i27 = (i26 << 13) ^ i26;
        int i28 = i27 ^ (i27 >>> 17);
        ((int[]) objArr20[3])[0] = i28 ^ (i28 << 5);
        Object objE13 = e.e(1250056122);
        if (objE13 == null) {
            int packedPositionType = ExpandableListView.getPackedPositionType(r11) + 1105;
            int i29 = (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)) + 17;
            char windowTouchSlop = (char) ((ViewConfiguration.getWindowTouchSlop() >> 8) + 3186);
            byte b15 = (byte) 2;
            byte b16 = (byte) (b15 - 2);
            Object[] objArr21 = new Object[1];
            q(b15, b16, b16, objArr21);
            objE13 = e.a(packedPositionType, i29, windowTouchSlop, -320442717, false, (String) objArr21[0], null);
        }
        long j5 = ((Field) objE13).getLong(null);
        if (j5 == -1 || j5 + 2016 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            byte[] bArr2 = $$d;
            Object[] objArr22 = new Object[1];
            t((byte) (bArr2[9] - 1), (short) (bArr2[50] + 1), (byte) (bArr2[5] - 1), objArr22);
            Class<?> cls4 = Class.forName((String) objArr22[0]);
            byte b17 = (byte) (bArr2[5] - 1);
            Object[] objArr23 = new Object[1];
            t(b17, (short) (b17 | 24), (byte) (-bArr2[112]), objArr23);
            objArr2 = (Object[]) cls4.getMethod((String) objArr23[0], cls, cls).invoke(null, num, 218423660);
            Object objE14 = e.e(1255597248);
            if (objE14 == null) {
                int iLastIndexOf = 1104 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0');
                int iCombineMeasuredStates = View.combineMeasuredStates(0, 0) + 18;
                char cIndexOf = (char) (3185 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0));
                byte b18 = (byte) 0;
                Object[] objArr24 = new Object[1];
                q((byte) 8, b18, b18, objArr24);
                objE14 = e.a(iLastIndexOf, iCombineMeasuredStates, cIndexOf, -323822119, false, (String) objArr24[0], null);
            }
            ((Field) objE14).set(null, objArr2);
            try {
                Long lValueOf2 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                Object objE15 = e.e(1250056122);
                if (objE15 == null) {
                    int iIndexOf = 1105 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING);
                    int touchSlop = 18 - (ViewConfiguration.getTouchSlop() >> 8);
                    char keyRepeatDelay = (char) (3186 - (ViewConfiguration.getKeyRepeatDelay() >> 16));
                    byte b19 = (byte) 2;
                    byte b20 = (byte) (b19 - 2);
                    Object[] objArr25 = new Object[1];
                    q(b19, b20, b20, objArr25);
                    objE15 = e.a(iIndexOf, touchSlop, keyRepeatDelay, -320442717, false, (String) objArr25[0], null);
                }
                ((Field) objE15).set(null, lValueOf2);
            } catch (Exception unused2) {
                throw new RuntimeException();
            }
        } else {
            Object objE16 = e.e(1255597248);
            if (objE16 == null) {
                int minimumFlingVelocity = 1105 - (ViewConfiguration.getMinimumFlingVelocity() >> 16);
                int iRed = 18 - Color.red(0);
                char gidForName = (char) (Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 3187);
                byte b21 = (byte) 0;
                Object[] objArr26 = new Object[1];
                q((byte) 8, b21, b21, objArr26);
                objE16 = e.a(minimumFlingVelocity, iRed, gidForName, -323822119, false, (String) objArr26[0], null);
            }
            Object[] objArr27 = (Object[]) ((Field) objE16).get(null);
            objArr2 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
            int i30 = ((int[]) objArr27[0])[0];
            int i31 = ((int[]) objArr27[1])[0];
            String str4 = (String) objArr27[2];
            int elapsedCpuTime = (int) Process.getElapsedCpuTime();
            int i32 = (-745083100) + (((~((-67110983) | (~elapsedCpuTime))) | (~(660602462 | elapsedCpuTime))) * (-272)) + (((~((-69028439) | elapsedCpuTime)) | 1917456) * (-272)) + (((~(elapsedCpuTime | 69028438)) | 658685006) * 272) + 218423660;
            int i33 = (i32 << 13) ^ i32;
            int i34 = i33 ^ (i33 >>> 17);
            ((int[]) objArr2[3])[0] = i34 ^ (i34 << 5);
        }
        if (((int[]) objArr2[0])[0] != ((int[]) objArr2[1])[0]) {
            new ArrayList().add((String) objArr2[2]);
            throw null;
        }
        Object[] objArr28 = {new int[]{i}, new int[]{i}, str, new int[1]};
        int i35 = ((int[]) objArr2[3])[0];
        int i36 = ((int[]) objArr2[0])[0];
        int i37 = ((int[]) objArr2[1])[0];
        String str5 = (String) objArr2[2];
        int iUptimeMillis = (int) SystemClock.uptimeMillis();
        int i38 = ~(560718987 | iUptimeMillis);
        int i39 = i35 + (-1183741335) + ((143917584 | i38) * (-814)) + ((i38 | (~((~iUptimeMillis) | (-166994458))) | 537642114) * 407) + (((~(iUptimeMillis | 166994457)) | (~((-560718988) | iUptimeMillis)) | 537642114) * 407);
        int i40 = (i39 << 13) ^ i39;
        int i41 = i40 ^ (i40 >>> 17);
        ((int[]) objArr28[3])[0] = i41 ^ (i41 << 5);
        Object objE17 = e.e(1249132601);
        if (objE17 == null) {
            int i42 = (ExpandableListView.getPackedPositionForChild(0, 0) > r11 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == r11 ? 0 : -1)) + 1106;
            int capsMode = 18 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
            char cIndexOf2 = (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 3187);
            byte b22 = (byte) ($$b & 3);
            byte b23 = (byte) (b22 - 1);
            Object[] objArr29 = new Object[1];
            q(b22, b23, b23, objArr29);
            objE17 = e.a(i42, capsMode, cIndexOf2, -334464736, false, (String) objArr29[0], null);
        }
        long j10 = ((Field) objE17).getLong(null);
        if (j10 == -1 || j10 + 1872 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            Object[] objArr30 = new Object[1];
            s((SystemClock.uptimeMillis() > r11 ? 1 : (SystemClock.uptimeMillis() == r11 ? 0 : -1)) + 24, true, "\ufffe\u0002\u000f\u0005\ufff1\u0016\u0011\u0006\u0013\u0006\u0011\u0000\uffdeￋ\r\r\ufffeￋ\u0001\u0006\f\u000f\u0001\u000b\ufffe\u0001", (Process.getElapsedCpuTime() > r11 ? 1 : (Process.getElapsedCpuTime() == r11 ? 0 : -1)) + 25, View.resolveSize(0, 0) + 157, objArr30);
            Class<?> cls5 = Class.forName(((String) objArr30[0]).intern());
            Object[] objArr31 = new Object[1];
            s(TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 14, false, "\ufffb\u0004\nￗ\u0006\u0006\u0002\uffff\ufff9\ufff7\n\uffff\u0005\u0004\ufff9\u000b\b\b", (ExpandableListView.getPackedPositionForChild(0, 0) > r11 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == r11 ? 0 : -1)) + 19, 164 - (ViewConfiguration.getTouchSlop() >> 8), objArr31);
            Context applicationContext2 = (Context) cls5.getMethod(((String) objArr31[0]).intern(), null).invoke(null, null);
            applicationContext2 = applicationContext2 != null ? ((applicationContext2 instanceof ContextWrapper) && ((ContextWrapper) applicationContext2).getBaseContext() == null) ? null : applicationContext2.getApplicationContext() : applicationContext2;
            byte[] bArr3 = $$d;
            Object[] objArr32 = new Object[1];
            t((byte) (bArr3[9] - 1), (short) 76, (byte) (-bArr3[18]), objArr32);
            Class<?> cls6 = Class.forName((String) objArr32[0]);
            Object[] objArr33 = new Object[1];
            t((byte) (bArr3[9] - 1), (short) 117, (byte) (-bArr3[112]), objArr33);
            String str6 = (String) objArr33[0];
            Object[] objArr34 = new Object[1];
            u(View.MeasureSpec.makeMeasureSpec(0, 0) - 2103857483, (short) (ViewConfiguration.getTouchSlop() >> 8), (ViewConfiguration.getMinimumFlingVelocity() >> 16) - 2138892581, (byte) KeyEvent.normalizeMetaState(0), (-25) - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), objArr34);
            objArr3 = (Object[]) cls6.getMethod(str6, Class.forName((String) objArr34[0]), cls, cls).invoke(null, applicationContext2, num, 1876101335);
            if (applicationContext2 != null) {
                Object objE18 = e.e(1251903164);
                if (objE18 == null) {
                    int packedPositionType2 = 1105 - ExpandableListView.getPackedPositionType(r11);
                    int iArgb = Color.argb(0, 0, 0, 0) + 18;
                    char deadChar = (char) (3186 - KeyEvent.getDeadChar(0, 0));
                    byte length = (byte) $$a.length;
                    byte b24 = (byte) (length - 4);
                    Object[] objArr35 = new Object[1];
                    q(length, b24, b24, objArr35);
                    objE18 = e.a(packedPositionType2, iArgb, deadChar, -319111259, false, (String) objArr35[0], null);
                }
                ((Field) objE18).set(null, objArr3);
                try {
                    Long lValueOf3 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    Object objE19 = e.e(1249132601);
                    if (objE19 == null) {
                        int iIndexOf2 = 1104 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
                        int iResolveSize = 18 - View.resolveSize(0, 0);
                        char edgeSlop = (char) (3186 - (ViewConfiguration.getEdgeSlop() >> 16));
                        byte b25 = (byte) ($$b & 3);
                        byte b26 = (byte) (b25 - 1);
                        Object[] objArr36 = new Object[1];
                        q(b25, b26, b26, objArr36);
                        objE19 = e.a(iIndexOf2, iResolveSize, edgeSlop, -334464736, false, (String) objArr36[0], null);
                    }
                    ((Field) objE19).set(null, lValueOf3);
                } catch (Exception unused3) {
                    throw new RuntimeException();
                }
            }
            i2 = ((int[]) objArr3[1])[0];
            i3 = ((int[]) objArr3[0])[0];
            if (i3 == i2) {
                objArr4 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                int i43 = ((int[]) objArr3[3])[0];
                int i44 = ((int[]) objArr3[0])[0];
                int i45 = ((int[]) objArr3[1])[0];
                String str7 = (String) objArr3[2];
                int iActiveCount = Thread.activeCount();
                int i46 = i43 + 1447191473 + (((~(iActiveCount | (-322855201))) | (-1050568646)) * (-465)) + (((-322855201) | (~((-1050568646) | iActiveCount))) * 930) + ((iActiveCount | (-303980801)) * 465);
                int i47 = (i46 << 13) ^ i46;
                int i48 = i47 ^ (i47 >>> 17);
                ((int[]) objArr4[3])[0] = i48 ^ (i48 << 5);
            } else {
                int[] iArr3 = new int[i3];
                int i49 = i3 - 1;
                iArr3[i49] = 1;
                Toast.makeText((Context) null, iArr3[((i3 * i49) % 2) - 1], 1).show();
                objArr4 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                int i50 = ((int[]) objArr3[3])[0];
                int i51 = ((int[]) objArr3[0])[0];
                int i52 = ((int[]) objArr3[1])[0];
                String str8 = (String) objArr3[2];
                int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
                int i53 = i50 + 1495893642 + (((~((-674588398) | iFreeMemory)) | 53125047) * (-366)) + (((~(iFreeMemory | (-672489545))) | 51026194) * 366);
                int i54 = (i53 << 13) ^ i53;
                int i55 = i54 ^ (i54 >>> 17);
                ((int[]) objArr4[3])[0] = i55 ^ (i55 << 5);
            }
            objE = e.e(-985596756);
            if (objE == null) {
                int maxKeyCode = 1217 - (KeyEvent.getMaxKeyCode() >> 16);
                int iMyPid2 = 19 - (Process.myPid() >> 22);
                char defaultSize = (char) View.getDefaultSize(0, 0);
                byte b27 = (byte) 0;
                byte b28 = b27;
                Object[] objArr37 = new Object[1];
                q(b27, b28, b28, objArr37);
                objE = e.a(maxKeyCode, iMyPid2, defaultSize, 1663354293, false, (String) objArr37[0], null);
            }
            j2 = ((Field) objE).getLong(null);
            if (j2 != -1 || j2 + 1958 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                c = 6;
                c2 = 7;
                try {
                    Object[] objArr38 = {num, num, -1061830581};
                    objE2 = e.e(249143945);
                    if (objE2 == null) {
                        int windowTouchSlop2 = (ViewConfiguration.getWindowTouchSlop() >> 8) + 1217;
                        int packedPositionType3 = 19 - ExpandableListView.getPackedPositionType(r11);
                        char tapTimeout2 = (char) (ViewConfiguration.getTapTimeout() >> 16);
                        byte b29 = (byte) ($$b & 3);
                        byte b30 = (byte) (b29 - 1);
                        Object[] objArr39 = new Object[1];
                        q(b29, b30, b30, objArr39);
                        objE2 = e.a(windowTouchSlop2, packedPositionType3, tapTimeout2, -1463968880, false, (String) objArr39[0], new Class[]{cls, cls, cls});
                    }
                    objArr5 = (Object[]) ((Method) objE2).invoke(null, objArr38);
                    objE3 = e.e(-981902672);
                    if (objE3 == null) {
                        int i56 = 1217 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                        int size = 19 - View.MeasureSpec.getSize(0);
                        char gidForName2 = (char) ((-1) - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING));
                        byte length2 = (byte) $$a.length;
                        byte b31 = (byte) (length2 - 4);
                        Object[] objArr40 = new Object[1];
                        q(length2, b31, b31, objArr40);
                        objE3 = e.a(i56, size, gidForName2, 1662870441, false, (String) objArr40[0], null);
                    }
                    ((Field) objE3).set(null, objArr5);
                    try {
                        Long lValueOf4 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        objE4 = e.e(-985596756);
                        if (objE4 == null) {
                            int mirror = AndroidCharacter.getMirror('0') + 1169;
                            int offsetBefore = 19 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
                            char mode = (char) View.MeasureSpec.getMode(0);
                            byte b32 = (byte) 0;
                            byte b33 = b32;
                            Object[] objArr41 = new Object[1];
                            q(b32, b33, b33, objArr41);
                            objE4 = e.a(mirror, offsetBefore, mode, 1663354293, false, (String) objArr41[0], null);
                        }
                        ((Field) objE4).set(null, lValueOf4);
                    } catch (Exception unused4) {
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
                Object objE20 = e.e(-981902672);
                if (objE20 == null) {
                    int iGreen = Color.green(0) + 1217;
                    int packedPositionGroup = 19 - ExpandableListView.getPackedPositionGroup(r11);
                    char c5 = (char) (1 - (ViewConfiguration.getGlobalActionKeyTimeout() > r11 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r11 ? 0 : -1)));
                    byte length3 = (byte) $$a.length;
                    byte b34 = (byte) (length3 - 4);
                    c = 6;
                    c2 = 7;
                    Object[] objArr42 = new Object[1];
                    q(length3, b34, b34, objArr42);
                    objE20 = e.a(iGreen, packedPositionGroup, c5, 1662870441, false, (String) objArr42[0], null);
                } else {
                    c = 6;
                    c2 = 7;
                }
                Object[] objArr43 = (Object[]) ((Field) objE20).get(null);
                objArr5 = new Object[10];
                objArr5[4] = new int[]{i};
                objArr5[8] = new int[]{i};
                objArr5[9] = new int[1];
                int i57 = ((int[]) objArr43[4])[0];
                int i58 = ((int[]) objArr43[8])[0];
                String str9 = (String) objArr43[5];
                String str10 = (String) objArr43[3];
                String str11 = (String) objArr43[c2];
                String str12 = (String) objArr43[1];
                String str13 = (String) objArr43[0];
                String str14 = (String) objArr43[c];
                String str15 = (String) objArr43[2];
                objArr5[5] = str9;
                objArr5[3] = str10;
                objArr5[c2] = str11;
                objArr5[1] = str12;
                objArr5[0] = str13;
                objArr5[c] = str14;
                objArr5[2] = str15;
                int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
                int i59 = ~((-557379020) | (~iElapsedRealtime));
                int i60 = (((((411042356 | i59) | (~(557379019 | iElapsedRealtime))) * (-338)) - 1813235414) + (((~(iElapsedRealtime | 968421375)) | i59) * 338)) - 1061830581;
                int i61 = (i60 << 13) ^ i60;
                int i62 = i61 ^ (i61 >>> 17);
                ((int[]) objArr5[9])[0] = i62 ^ (i62 << 5);
                objArr4 = objArr4;
            }
            i4 = ((int[]) objArr5[8])[0];
            i5 = ((int[]) objArr5[4])[0];
            if (i5 == i4) {
                objArr6 = new Object[10];
                objArr6[4] = new int[]{i};
                objArr6[8] = new int[]{i};
                objArr6[9] = new int[1];
                int i63 = ((int[]) objArr5[9])[0];
                int i64 = ((int[]) objArr5[4])[0];
                int i65 = ((int[]) objArr5[8])[0];
                String str16 = (String) objArr5[5];
                String str17 = (String) objArr5[3];
                String str18 = (String) objArr5[c2];
                String str19 = (String) objArr5[1];
                String str20 = (String) objArr5[0];
                String str21 = (String) objArr5[c];
                String str22 = (String) objArr5[2];
                objArr6[5] = str16;
                objArr6[3] = str17;
                objArr6[c2] = str18;
                objArr6[1] = str19;
                objArr6[0] = str20;
                objArr6[c] = str21;
                objArr6[2] = str22;
                int startUptimeMillis = (int) Process.getStartUptimeMillis();
                int i66 = i63 + 453668509 + (((~((~startUptimeMillis) | (-388961652))) | 599407375) * (-235)) + (((~((-388961652) | startUptimeMillis)) | 599407375) * (-470)) + (((~(startUptimeMillis | (-335873137))) | 546318860) * 235);
                int i67 = (i66 << 13) ^ i66;
                int i68 = i67 ^ (i67 >>> 17);
                ((int[]) objArr6[9])[0] = i68 ^ (i68 << 5);
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add((String) objArr5[5]);
                arrayList.add((String) objArr5[3]);
                arrayList.add((String) objArr5[c2]);
                arrayList.add((String) objArr5[1]);
                arrayList.add((String) objArr5[0]);
                arrayList.add((String) objArr5[c]);
                arrayList.add((String) objArr5[2]);
                Toast.makeText((Context) null, i5 / (((i5 - 1) * i5) % 2), 0).show();
                objArr6 = new Object[10];
                objArr6[4] = new int[]{i};
                objArr6[8] = new int[]{i};
                objArr6[9] = new int[1];
                int i69 = ((int[]) objArr5[9])[0];
                int i70 = ((int[]) objArr5[4])[0];
                int i71 = ((int[]) objArr5[8])[0];
                String str23 = (String) objArr5[5];
                String str24 = (String) objArr5[3];
                String str25 = (String) objArr5[c2];
                String str26 = (String) objArr5[1];
                String str27 = (String) objArr5[0];
                String str28 = (String) objArr5[c];
                String str29 = (String) objArr5[2];
                objArr6[5] = str23;
                objArr6[3] = str24;
                objArr6[c2] = str25;
                objArr6[1] = str26;
                objArr6[0] = str27;
                objArr6[c] = str28;
                objArr6[2] = str29;
                int iMyTid = Process.myTid();
                int i72 = i69 + (-1146254758) + (((~((-184637444) | iMyTid)) | (~((~iMyTid) | 803731583))) * (-318)) + (((~(186898551 | iMyTid)) | 616833032) * (-318)) + (((~(iMyTid | (-186898552))) | (-801470476)) * 318);
                int i73 = (i72 << 13) ^ i72;
                int i74 = i73 ^ (i73 >>> 17);
                ((int[]) objArr6[9])[0] = i74 ^ (i74 << 5);
            }
            objE5 = e.e(-1809090998);
            if (objE5 == null) {
                int iLastIndexOf2 = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 1294;
                int i75 = (SystemClock.elapsedRealtime() > r11 ? 1 : (SystemClock.elapsedRealtime() == r11 ? 0 : -1)) + 18;
                char packedPositionChild = (char) ((-1) - ExpandableListView.getPackedPositionChild(r11));
                byte length4 = (byte) $$a.length;
                byte b35 = (byte) (length4 - 4);
                Object[] objArr44 = new Object[1];
                q(length4, b35, b35, objArr44);
                objE5 = e.a(iLastIndexOf2, i75, packedPositionChild, 844058451, false, (String) objArr44[0], null);
            }
            j3 = ((Field) objE5).getLong(null);
            if (j3 != -1 || j3 + 2015 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                Object[] objArr45 = {num, 1689847603};
                objE6 = e.e(1971195958);
                if (objE6 == null) {
                    int i76 = 1294 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                    int iMyTid2 = (Process.myTid() >> 22) + 19;
                    char jumpTapTimeout = (char) (ViewConfiguration.getJumpTapTimeout() >> 16);
                    byte b36 = (byte) ($$b & 3);
                    byte b37 = (byte) (b36 - 1);
                    Object[] objArr46 = new Object[1];
                    q(b36, b37, b37, objArr46);
                    objE6 = e.a(i76, iMyTid2, jumpTapTimeout, -753260241, false, (String) objArr46[0], new Class[]{cls, cls});
                }
                Object[] objArr47 = (Object[]) ((Method) objE6).invoke(null, objArr45);
                objE7 = e.e(-1812785082);
                if (objE7 == null) {
                    int iMakeMeasureSpec = 1293 - View.MeasureSpec.makeMeasureSpec(0, 0);
                    int iGreen2 = Color.green(0) + 19;
                    char cLastIndexOf = (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 1);
                    byte b38 = (byte) 0;
                    byte b39 = b38;
                    Object[] objArr48 = new Object[1];
                    q(b38, b39, b39, objArr48);
                    objE7 = e.a(iMakeMeasureSpec, iGreen2, cLastIndexOf, 899096927, false, (String) objArr48[0], null);
                }
                ((Field) objE7).set(null, objArr47);
                try {
                    Long lValueOf5 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    objE8 = e.e(-1809090998);
                    if (objE8 == null) {
                        int iAlpha2 = 1293 - Color.alpha(0);
                        int offsetBefore2 = TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 19;
                        char keyRepeatTimeout = (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16);
                        byte length5 = (byte) $$a.length;
                        byte b40 = (byte) (length5 - 4);
                        Object[] objArr49 = new Object[1];
                        q(length5, b40, b40, objArr49);
                        objE8 = e.a(iAlpha2, offsetBefore2, keyRepeatTimeout, 844058451, false, (String) objArr49[0], null);
                    }
                    ((Field) objE8).set(null, lValueOf5);
                    objArr7 = objArr47;
                } catch (Exception unused5) {
                    throw new RuntimeException();
                }
            } else {
                Object objE21 = e.e(-1812785082);
                if (objE21 == null) {
                    int i77 = 1293 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1));
                    int iBlue = Color.blue(0) + 19;
                    char c10 = (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                    byte b41 = (byte) 0;
                    byte b42 = b41;
                    Object[] objArr50 = new Object[1];
                    q(b41, b42, b42, objArr50);
                    objE21 = e.a(i77, iBlue, c10, 899096927, false, (String) objArr50[0], null);
                }
                Object[] objArr51 = (Object[]) ((Field) objE21).get(null);
                objArr7 = new Object[]{new int[]{i}, new int[]{i}, new int[1]};
                int i78 = ((int[]) objArr51[0])[0];
                int i79 = ((int[]) objArr51[1])[0];
                int iNextInt2 = new Random().nextInt(530769169);
                int i80 = ~((-343889909) | iNextInt2);
                int i81 = ~iNextInt2;
                int i82 = i80 | (~(239629432 | i81));
                int i83 = ~(343889908 | i81);
                int i84 = (-1452649892) + ((i82 | i83) * (-516)) + (((~(iNextInt2 | (-71849073))) | (~((-167780361) | i81))) * 516) + ((167780360 | i83) * 516) + 1689847603;
                int i85 = (i84 << 13) ^ i84;
                int i86 = i85 ^ (i85 >>> 17);
                ((int[]) objArr7[2])[0] = i86 ^ (i86 << 5);
            }
            obj = objArr7[1];
            i10 = ((int[]) obj)[0];
            obj2 = objArr7[0];
            i11 = ((int[]) obj2)[0];
            if (i11 == i10) {
                throw new RuntimeException(String.valueOf(i11));
            }
            Object[] objArr52 = {new int[1], new int[1], new int[1]};
            int i87 = ((int[]) objArr7[2])[0];
            int i88 = ((int[]) obj2)[0];
            int i89 = ((int[]) obj)[0];
            ((int[]) objArr52[0])[0] = i88;
            ((int[]) objArr52[1])[0] = i89;
            int elapsedCpuTime2 = (int) Process.getElapsedCpuTime();
            int i90 = i87 + 1314509068 + (((~((-55050498) | (~elapsedCpuTime2))) | (~(528468843 | elapsedCpuTime2))) * (-272)) + (((~((-56248588) | elapsedCpuTime2)) | 1198090) * (-272)) + (((~(elapsedCpuTime2 | 56248587)) | 527270753) * 272);
            int i91 = (i90 << 13) ^ i90;
            int i92 = i91 ^ (i91 >>> 17);
            ((int[]) objArr52[2])[0] = i92 ^ (i92 << 5);
            try {
                KeyPairGenerator keyPairGenerator = e;
                Object[] objArr53 = new Object[1];
                p(new int[]{-211158888, -18382014}, (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 2, objArr53);
                String strIntern3 = ((String) objArr53[0]).intern();
                Object[] objArr54 = new Object[1];
                s((ExpandableListView.getPackedPositionForChild(0, 0) > r11 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == r11 ? 0 : -1)) + 10, false, " \u0012\u0010\u001d\uffdf￢￣\u001f\uffde", 9 - (ViewConfiguration.getTouchSlop() >> 8), 140 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'), objArr54);
                String strConcat = strIntern3.concat(((String) objArr54[0]).intern());
                int i93 = ((int[]) objArr20[3])[0];
                int i94 = i93 * i93;
                int i95 = -(517875470 * i93);
                int i96 = ((i94 | i95) << 1) - (i94 ^ i95);
                int i97 = -(i93 * 2101337914);
                int i98 = (i96 & i97) + (i97 | i96);
                int i99 = (i98 ^ 1312939280) + ((1312939280 & i98) << 1);
                int i100 = i99 >> 27;
                int i101 = (i99 - (~((((i100 ^ (-63)) + ((i100 & (-63)) << 1)) / 32) + 1))) - 1;
                int i102 = i99 >> 19;
                int i103 = ((i102 & (-16383)) + (i102 | (-16383))) / 8192;
                int i104 = -(i101 ^ (((i103 | 1) << 1) - (i103 ^ 1)));
                int i105 = (i104 & 1) + (i104 | 1);
                int i106 = i105 >> 19;
                int i107 = (((i106 | (-16383)) << 1) - (i106 ^ (-16383))) / 8192;
                keyPairGenerator.initialize(new ECGenParameterSpec(strConcat.substring(2688 / (((-(((i107 ^ 1) + ((i107 & 1) << 1)) + 1)) & i105) * 1344))));
                KeyPair keyPairGenKeyPair = e.genKeyPair();
                this.b = new d(keyPairGenKeyPair.getPrivate());
                this.c = new a((ECPublicKey) keyPairGenKeyPair.getPublic());
            } catch (InvalidAlgorithmParameterException e2) {
                StringBuilder sb = new StringBuilder();
                Object[] objArr55 = new Object[1];
                s(Color.red(0) + 6, true, "\u0001\ufffe\u0007\u0000\ufffe\u0006\ufffe\uffff", 8 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), (SystemClock.uptimeMillis() > r11 ? 1 : (SystemClock.uptimeMillis() == r11 ? 0 : -1)) + 106, objArr55);
                String strIntern4 = ((String) objArr55[0]).intern();
                Object[] objArr56 = new Object[1];
                p(new int[]{1737074964, -2025102453, 29013442, -665146097, -1646146091, 1711999891, -282412328, 413856140, -1013413338, -606387537, -1778181600, 1947525827, 2110736895, 1983995494}, (ViewConfiguration.getKeyRepeatDelay() >> 16) + 25, objArr56);
                String strConcat2 = strIntern4.concat(((String) objArr56[0]).intern());
                int i108 = ((int[]) objArr28[3])[0];
                int i109 = i108 * i108;
                int i110 = -(502622538 * i108);
                int i111 = (i109 & i110) + (i109 | i110);
                int i112 = -(i108 * (-632773144));
                int i113 = ((i111 ^ i112) + ((i112 & i111) << 1)) - (-256358769);
                int i114 = (((i113 >> 20) - 8191) / RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT) + 1;
                int i115 = (i113 ^ i114) + ((i114 & i113) << 1);
                int i116 = i113 >> 17;
                int i117 = (((-65535) ^ i116) + ((i116 & (-65535)) << 1)) / 32768;
                int i118 = -(((i117 & 1) + (i117 | 1)) ^ i115);
                int i119 = (i118 & 9) + (i118 | 9);
                int i120 = i119 >> 21;
                int i121 = (((i120 | (-4095)) << 1) - (i120 ^ (-4095))) / RecyclerView.n.FLAG_MOVED;
                int i122 = ((i121 | 1) << 1) - (i121 ^ 1);
                int i123 = 2477412 / (((-(((i122 | 1) << 1) - (i122 ^ 1))) & i119) * 791);
                int i124 = ((int[]) objArr4[3])[0];
                int i125 = i124 * i124;
                int i126 = -(145802898 * i124);
                int i127 = (i125 ^ i126) + ((i125 & i126) << 1);
                int i128 = -(i124 * (-1857606252));
                int i129 = ((i127 | i128) << 1) - (i128 ^ i127);
                int i130 = (i129 & (-1651827351)) + ((-1651827351) | i129);
                int i131 = i130 >> 25;
                int i132 = (((i131 | (-255)) << 1) - (i131 ^ (-255))) / 128;
                int i133 = -(((i132 ^ 1) + ((i132 & 1) << 1)) ^ ((i130 - (~(((i131 - 255) / 128) + 1))) - 1));
                int i134 = (i133 & 7) + (i133 | 7);
                int i135 = (((i134 >> 28) - 31) / 16) + 1;
                int i136 = i123 + (4583411 / (((-(((i135 | 1) << 1) - (i135 ^ 1))) & i134) * 1051));
                int i137 = ((int[]) objArr6[9])[0];
                int i138 = ((i137 * i137) - (~(-(483209188 * i137)))) - 1;
                int i139 = -(i137 * (-84487316));
                int i140 = (i138 & i139) + (i139 | i138);
                int i141 = (i140 & 1554169408) + (1554169408 | i140);
                int i142 = i141 >> 20;
                int i143 = ((i142 ^ (-8191)) + ((i142 & (-8191)) << 1)) / RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT;
                int i144 = (i143 ^ 1) + ((i143 & 1) << 1);
                int i145 = (i141 ^ i144) + ((i144 & i141) << 1);
                int i146 = i141 >> 29;
                int i147 = ((i146 & (-15)) + (i146 | (-15))) / 8;
                int i148 = -(((i147 & 1) + (i147 | 1)) ^ i145);
                int i149 = (i148 ^ 3) + ((i148 & 3) << 1);
                int i150 = i149 >> 24;
                int i151 = ((i150 ^ (-511)) + ((i150 & (-511)) << 1)) / MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
                int i152 = (i151 & 1) + (i151 | 1);
                int i153 = i136 + (648900 / (((-(((i152 | 1) << 1) - (i152 ^ 1))) & i149) * 721));
                int i154 = ((int[]) objArr52[2])[0];
                int i155 = i154 * i154;
                int i156 = -(1034648417 * i154);
                int i157 = ((i155 | i156) << 1) - (i155 ^ i156);
                int i158 = -(i154 * (-2060132767));
                int i159 = (i157 ^ i158) + ((i158 & i157) << 1);
                int i160 = ((i159 | (-826401343)) << 1) - ((-826401343) ^ i159);
                int i161 = i160 >> 19;
                int i162 = (((i161 | (-16383)) << 1) - (i161 ^ (-16383))) / 8192;
                int i163 = (i162 ^ 1) + ((i162 & 1) << 1);
                int i164 = ((i160 | i163) << 1) - (i163 ^ i160);
                int i165 = i160 >> 16;
                int i166 = (((-131071) ^ i165) + ((i165 & (-131071)) << 1)) / 65536;
                int i167 = -(((i166 ^ 1) + ((i166 & 1) << 1)) ^ i164);
                int i168 = (i167 & 1) + (i167 | 1);
                int i169 = i168 >> 21;
                int i170 = ((((i169 | (-4095)) << 1) - (i169 ^ (-4095))) / RecyclerView.n.FLAG_MOVED) + 1;
                sb.append(strConcat2.substring(i153 + ((-532986) / (((-((i170 ^ 1) + ((i170 & 1) << 1))) & i168) * 422))));
                sb.append(e2.getMessage());
                throw new UnsupportedOperationException(sb.toString());
            }
        }
        Object objE22 = e.e(1251903164);
        if (objE22 == null) {
            int trimmedLength2 = TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 1105;
            int i171 = 17 - (ExpandableListView.getPackedPositionForChild(0, 0) > r11 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == r11 ? 0 : -1));
            char scrollDefaultDelay = (char) (3186 - (ViewConfiguration.getScrollDefaultDelay() >> 16));
            byte length6 = (byte) $$a.length;
            byte b43 = (byte) (length6 - 4);
            Object[] objArr57 = new Object[1];
            q(length6, b43, b43, objArr57);
            objE22 = e.a(trimmedLength2, i171, scrollDefaultDelay, -319111259, false, (String) objArr57[0], null);
        }
        Object[] objArr58 = (Object[]) ((Field) objE22).get(null);
        objArr3 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
        int i172 = ((int[]) objArr58[0])[0];
        int i173 = ((int[]) objArr58[1])[0];
        String str30 = (String) objArr58[2];
        int i174 = ~(((int) Process.getStartElapsedRealtime()) | 215779864);
        int i175 = ((308278932 | i174) * (-658)) + 421942212 + ((i174 | 302216324) * 658) + 1876101335;
        int i176 = (i175 << 13) ^ i175;
        int i177 = i176 ^ (i176 >>> 17);
        ((int[]) objArr3[3])[0] = i177 ^ (i177 << 5);
        num = num;
        i2 = ((int[]) objArr3[1])[0];
        i3 = ((int[]) objArr3[0])[0];
        if (i3 == i2) {
            objArr4 = new Object[]{new int[]{i44}, new int[]{i45}, str7, new int[1]};
            int i410 = ((int[]) objArr3[3])[0];
            int i411 = ((int[]) objArr3[0])[0];
            int i412 = ((int[]) objArr3[1])[0];
            String str31 = (String) objArr3[2];
            int iActiveCount2 = Thread.activeCount();
            int i413 = i410 + 1447191473 + (((~(iActiveCount2 | (-322855201))) | (-1050568646)) * (-465)) + (((-322855201) | (~((-1050568646) | iActiveCount2))) * 930) + ((iActiveCount2 | (-303980801)) * 465);
            int i414 = (i413 << 13) ^ i413;
            int i415 = i414 ^ (i414 >>> 17);
            ((int[]) objArr4[3])[0] = i415 ^ (i415 << 5);
        } else {
            int[] iArr4 = new int[i3];
            int i416 = i3 - 1;
            iArr4[i416] = 1;
            Toast.makeText((Context) null, iArr4[((i3 * i416) % 2) - 1], 1).show();
            objArr4 = new Object[]{new int[]{i51}, new int[]{i52}, str8, new int[1]};
            int i510 = ((int[]) objArr3[3])[0];
            int i511 = ((int[]) objArr3[0])[0];
            int i512 = ((int[]) objArr3[1])[0];
            String str32 = (String) objArr3[2];
            int iFreeMemory2 = (int) Runtime.getRuntime().freeMemory();
            int i513 = i510 + 1495893642 + (((~((-674588398) | iFreeMemory2)) | 53125047) * (-366)) + (((~(iFreeMemory2 | (-672489545))) | 51026194) * 366);
            int i514 = (i513 << 13) ^ i513;
            int i515 = i514 ^ (i514 >>> 17);
            ((int[]) objArr4[3])[0] = i515 ^ (i515 << 5);
        }
        objE = e.e(-985596756);
        if (objE == null) {
            int maxKeyCode2 = 1217 - (KeyEvent.getMaxKeyCode() >> 16);
            int iMyPid3 = 19 - (Process.myPid() >> 22);
            char defaultSize2 = (char) View.getDefaultSize(0, 0);
            byte b210 = (byte) 0;
            byte b211 = b210;
            Object[] objArr310 = new Object[1];
            q(b210, b211, b211, objArr310);
            objE = e.a(maxKeyCode2, iMyPid3, defaultSize2, 1663354293, false, (String) objArr310[0], null);
        }
        j2 = ((Field) objE).getLong(null);
        if (j2 != -1) {
            c = 6;
            c2 = 7;
            Object[] objArr311 = {num, num, -1061830581};
            objE2 = e.e(249143945);
            if (objE2 == null) {
                int windowTouchSlop3 = (ViewConfiguration.getWindowTouchSlop() >> 8) + 1217;
                int packedPositionType4 = 19 - ExpandableListView.getPackedPositionType(r11);
                char tapTimeout3 = (char) (ViewConfiguration.getTapTimeout() >> 16);
                byte b212 = (byte) ($$b & 3);
                byte b310 = (byte) (b212 - 1);
                Object[] objArr312 = new Object[1];
                q(b212, b310, b310, objArr312);
                objE2 = e.a(windowTouchSlop3, packedPositionType4, tapTimeout3, -1463968880, false, (String) objArr312[0], new Class[]{cls, cls, cls});
            }
            objArr5 = (Object[]) ((Method) objE2).invoke(null, objArr311);
            objE3 = e.e(-981902672);
            if (objE3 == null) {
                int i516 = 1217 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                int size2 = 19 - View.MeasureSpec.getSize(0);
                char gidForName3 = (char) ((-1) - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING));
                byte length7 = (byte) $$a.length;
                byte b311 = (byte) (length7 - 4);
                Object[] objArr410 = new Object[1];
                q(length7, b311, b311, objArr410);
                objE3 = e.a(i516, size2, gidForName3, 1662870441, false, (String) objArr410[0], null);
            }
            ((Field) objE3).set(null, objArr5);
            Long lValueOf6 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
            objE4 = e.e(-985596756);
            if (objE4 == null) {
                int mirror2 = AndroidCharacter.getMirror('0') + 1169;
                int offsetBefore3 = 19 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
                char mode2 = (char) View.MeasureSpec.getMode(0);
                byte b312 = (byte) 0;
                byte b313 = b312;
                Object[] objArr411 = new Object[1];
                q(b312, b313, b313, objArr411);
                objE4 = e.a(mirror2, offsetBefore3, mode2, 1663354293, false, (String) objArr411[0], null);
            }
            ((Field) objE4).set(null, lValueOf6);
        } else {
            c = 6;
            c2 = 7;
            Object[] objArr313 = {num, num, -1061830581};
            objE2 = e.e(249143945);
            if (objE2 == null) {
                int windowTouchSlop4 = (ViewConfiguration.getWindowTouchSlop() >> 8) + 1217;
                int packedPositionType5 = 19 - ExpandableListView.getPackedPositionType(r11);
                char tapTimeout4 = (char) (ViewConfiguration.getTapTimeout() >> 16);
                byte b213 = (byte) ($$b & 3);
                byte b314 = (byte) (b213 - 1);
                Object[] objArr314 = new Object[1];
                q(b213, b314, b314, objArr314);
                objE2 = e.a(windowTouchSlop4, packedPositionType5, tapTimeout4, -1463968880, false, (String) objArr314[0], new Class[]{cls, cls, cls});
            }
            objArr5 = (Object[]) ((Method) objE2).invoke(null, objArr313);
            objE3 = e.e(-981902672);
            if (objE3 == null) {
                int i517 = 1217 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                int size3 = 19 - View.MeasureSpec.getSize(0);
                char gidForName4 = (char) ((-1) - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING));
                byte length8 = (byte) $$a.length;
                byte b315 = (byte) (length8 - 4);
                Object[] objArr412 = new Object[1];
                q(length8, b315, b315, objArr412);
                objE3 = e.a(i517, size3, gidForName4, 1662870441, false, (String) objArr412[0], null);
            }
            ((Field) objE3).set(null, objArr5);
            Long lValueOf7 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
            objE4 = e.e(-985596756);
            if (objE4 == null) {
                int mirror3 = AndroidCharacter.getMirror('0') + 1169;
                int offsetBefore4 = 19 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
                char mode3 = (char) View.MeasureSpec.getMode(0);
                byte b316 = (byte) 0;
                byte b317 = b316;
                Object[] objArr413 = new Object[1];
                q(b316, b317, b317, objArr413);
                objE4 = e.a(mirror3, offsetBefore4, mode3, 1663354293, false, (String) objArr413[0], null);
            }
            ((Field) objE4).set(null, lValueOf7);
        }
        i4 = ((int[]) objArr5[8])[0];
        i5 = ((int[]) objArr5[4])[0];
        if (i5 == i4) {
            objArr6 = new Object[10];
            objArr6[4] = new int[]{i64};
            objArr6[8] = new int[]{i65};
            objArr6[9] = new int[1];
            int i610 = ((int[]) objArr5[9])[0];
            int i611 = ((int[]) objArr5[4])[0];
            int i612 = ((int[]) objArr5[8])[0];
            String str110 = (String) objArr5[5];
            String str111 = (String) objArr5[3];
            String str112 = (String) objArr5[c2];
            String str113 = (String) objArr5[1];
            String str210 = (String) objArr5[0];
            String str211 = (String) objArr5[c];
            String str212 = (String) objArr5[2];
            objArr6[5] = str110;
            objArr6[3] = str111;
            objArr6[c2] = str112;
            objArr6[1] = str113;
            objArr6[0] = str210;
            objArr6[c] = str211;
            objArr6[2] = str212;
            int startUptimeMillis2 = (int) Process.getStartUptimeMillis();
            int i613 = i610 + 453668509 + (((~((~startUptimeMillis2) | (-388961652))) | 599407375) * (-235)) + (((~((-388961652) | startUptimeMillis2)) | 599407375) * (-470)) + (((~(startUptimeMillis2 | (-335873137))) | 546318860) * 235);
            int i614 = (i613 << 13) ^ i613;
            int i615 = i614 ^ (i614 >>> 17);
            ((int[]) objArr6[9])[0] = i615 ^ (i615 << 5);
        } else {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add((String) objArr5[5]);
            arrayList2.add((String) objArr5[3]);
            arrayList2.add((String) objArr5[c2]);
            arrayList2.add((String) objArr5[1]);
            arrayList2.add((String) objArr5[0]);
            arrayList2.add((String) objArr5[c]);
            arrayList2.add((String) objArr5[2]);
            Toast.makeText((Context) null, i5 / (((i5 - 1) * i5) % 2), 0).show();
            objArr6 = new Object[10];
            objArr6[4] = new int[]{i70};
            objArr6[8] = new int[]{i71};
            objArr6[9] = new int[1];
            int i616 = ((int[]) objArr5[9])[0];
            int i710 = ((int[]) objArr5[4])[0];
            int i711 = ((int[]) objArr5[8])[0];
            String str213 = (String) objArr5[5];
            String str214 = (String) objArr5[3];
            String str215 = (String) objArr5[c2];
            String str216 = (String) objArr5[1];
            String str217 = (String) objArr5[0];
            String str218 = (String) objArr5[c];
            String str219 = (String) objArr5[2];
            objArr6[5] = str213;
            objArr6[3] = str214;
            objArr6[c2] = str215;
            objArr6[1] = str216;
            objArr6[0] = str217;
            objArr6[c] = str218;
            objArr6[2] = str219;
            int iMyTid3 = Process.myTid();
            int i712 = i616 + (-1146254758) + (((~((-184637444) | iMyTid3)) | (~((~iMyTid3) | 803731583))) * (-318)) + (((~(186898551 | iMyTid3)) | 616833032) * (-318)) + (((~(iMyTid3 | (-186898552))) | (-801470476)) * 318);
            int i713 = (i712 << 13) ^ i712;
            int i714 = i713 ^ (i713 >>> 17);
            ((int[]) objArr6[9])[0] = i714 ^ (i714 << 5);
        }
        objE5 = e.e(-1809090998);
        if (objE5 == null) {
            int iLastIndexOf3 = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 1294;
            int i715 = (SystemClock.elapsedRealtime() > r11 ? 1 : (SystemClock.elapsedRealtime() == r11 ? 0 : -1)) + 18;
            char packedPositionChild2 = (char) ((-1) - ExpandableListView.getPackedPositionChild(r11));
            byte length9 = (byte) $$a.length;
            byte b318 = (byte) (length9 - 4);
            Object[] objArr414 = new Object[1];
            q(length9, b318, b318, objArr414);
            objE5 = e.a(iLastIndexOf3, i715, packedPositionChild2, 844058451, false, (String) objArr414[0], null);
        }
        j3 = ((Field) objE5).getLong(null);
        if (j3 != -1) {
            Object[] objArr415 = {num, 1689847603};
            objE6 = e.e(1971195958);
            if (objE6 == null) {
                int i716 = 1294 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                int iMyTid4 = (Process.myTid() >> 22) + 19;
                char jumpTapTimeout2 = (char) (ViewConfiguration.getJumpTapTimeout() >> 16);
                byte b319 = (byte) ($$b & 3);
                byte b320 = (byte) (b319 - 1);
                Object[] objArr416 = new Object[1];
                q(b319, b320, b320, objArr416);
                objE6 = e.a(i716, iMyTid4, jumpTapTimeout2, -753260241, false, (String) objArr416[0], new Class[]{cls, cls});
            }
            Object[] objArr417 = (Object[]) ((Method) objE6).invoke(null, objArr415);
            objE7 = e.e(-1812785082);
            if (objE7 == null) {
                int iMakeMeasureSpec2 = 1293 - View.MeasureSpec.makeMeasureSpec(0, 0);
                int iGreen3 = Color.green(0) + 19;
                char cLastIndexOf2 = (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 1);
                byte b321 = (byte) 0;
                byte b322 = b321;
                Object[] objArr418 = new Object[1];
                q(b321, b322, b322, objArr418);
                objE7 = e.a(iMakeMeasureSpec2, iGreen3, cLastIndexOf2, 899096927, false, (String) objArr418[0], null);
            }
            ((Field) objE7).set(null, objArr417);
            Long lValueOf8 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
            objE8 = e.e(-1809090998);
            if (objE8 == null) {
                int iAlpha3 = 1293 - Color.alpha(0);
                int offsetBefore5 = TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 19;
                char keyRepeatTimeout2 = (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16);
                byte length10 = (byte) $$a.length;
                byte b44 = (byte) (length10 - 4);
                Object[] objArr419 = new Object[1];
                q(length10, b44, b44, objArr419);
                objE8 = e.a(iAlpha3, offsetBefore5, keyRepeatTimeout2, 844058451, false, (String) objArr419[0], null);
            }
            ((Field) objE8).set(null, lValueOf8);
            objArr7 = objArr417;
        } else {
            Object[] objArr4110 = {num, 1689847603};
            objE6 = e.e(1971195958);
            if (objE6 == null) {
                int i717 = 1294 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                int iMyTid5 = (Process.myTid() >> 22) + 19;
                char jumpTapTimeout3 = (char) (ViewConfiguration.getJumpTapTimeout() >> 16);
                byte b3110 = (byte) ($$b & 3);
                byte b323 = (byte) (b3110 - 1);
                Object[] objArr4111 = new Object[1];
                q(b3110, b323, b323, objArr4111);
                objE6 = e.a(i717, iMyTid5, jumpTapTimeout3, -753260241, false, (String) objArr4111[0], new Class[]{cls, cls});
            }
            Object[] objArr4112 = (Object[]) ((Method) objE6).invoke(null, objArr4110);
            objE7 = e.e(-1812785082);
            if (objE7 == null) {
                int iMakeMeasureSpec3 = 1293 - View.MeasureSpec.makeMeasureSpec(0, 0);
                int iGreen4 = Color.green(0) + 19;
                char cLastIndexOf3 = (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 1);
                byte b324 = (byte) 0;
                byte b325 = b324;
                Object[] objArr4113 = new Object[1];
                q(b324, b325, b325, objArr4113);
                objE7 = e.a(iMakeMeasureSpec3, iGreen4, cLastIndexOf3, 899096927, false, (String) objArr4113[0], null);
            }
            ((Field) objE7).set(null, objArr4112);
            Long lValueOf9 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
            objE8 = e.e(-1809090998);
            if (objE8 == null) {
                int iAlpha4 = 1293 - Color.alpha(0);
                int offsetBefore6 = TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 19;
                char keyRepeatTimeout3 = (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16);
                byte length11 = (byte) $$a.length;
                byte b45 = (byte) (length11 - 4);
                Object[] objArr4114 = new Object[1];
                q(length11, b45, b45, objArr4114);
                objE8 = e.a(iAlpha4, offsetBefore6, keyRepeatTimeout3, 844058451, false, (String) objArr4114[0], null);
            }
            ((Field) objE8).set(null, lValueOf9);
            objArr7 = objArr4112;
        }
        obj = objArr7[1];
        i10 = ((int[]) obj)[0];
        obj2 = objArr7[0];
        i11 = ((int[]) obj2)[0];
        if (i11 == i10) {
            throw new RuntimeException(String.valueOf(i11));
        }
        Object[] objArr59 = {new int[1], new int[1], new int[1]};
        int i810 = ((int[]) objArr7[2])[0];
        int i811 = ((int[]) obj2)[0];
        int i812 = ((int[]) obj)[0];
        ((int[]) objArr59[0])[0] = i811;
        ((int[]) objArr59[1])[0] = i812;
        int elapsedCpuTime3 = (int) Process.getElapsedCpuTime();
        int i910 = i810 + 1314509068 + (((~((-55050498) | (~elapsedCpuTime3))) | (~(528468843 | elapsedCpuTime3))) * (-272)) + (((~((-56248588) | elapsedCpuTime3)) | 1198090) * (-272)) + (((~(elapsedCpuTime3 | 56248587)) | 527270753) * 272);
        int i911 = (i910 << 13) ^ i910;
        int i912 = i911 ^ (i911 >>> 17);
        ((int[]) objArr59[2])[0] = i912 ^ (i912 << 5);
        KeyPairGenerator keyPairGenerator2 = e;
        Object[] objArr510 = new Object[1];
        p(new int[]{-211158888, -18382014}, (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 2, objArr510);
        String strIntern5 = ((String) objArr510[0]).intern();
        Object[] objArr511 = new Object[1];
        s((ExpandableListView.getPackedPositionForChild(0, 0) > r11 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == r11 ? 0 : -1)) + 10, false, " \u0012\u0010\u001d\uffdf￢￣\u001f\uffde", 9 - (ViewConfiguration.getTouchSlop() >> 8), 140 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'), objArr511);
        String strConcat3 = strIntern5.concat(((String) objArr511[0]).intern());
        int i913 = ((int[]) objArr20[3])[0];
        int i914 = i913 * i913;
        int i915 = -(517875470 * i913);
        int i916 = ((i914 | i915) << 1) - (i914 ^ i915);
        int i917 = -(i913 * 2101337914);
        int i918 = (i916 & i917) + (i917 | i916);
        int i919 = (i918 ^ 1312939280) + ((1312939280 & i918) << 1);
        int i1010 = i919 >> 27;
        int i1011 = (i919 - (~((((i1010 ^ (-63)) + ((i1010 & (-63)) << 1)) / 32) + 1))) - 1;
        int i1012 = i919 >> 19;
        int i1013 = ((i1012 & (-16383)) + (i1012 | (-16383))) / 8192;
        int i1014 = -(i1011 ^ (((i1013 | 1) << 1) - (i1013 ^ 1)));
        int i1015 = (i1014 & 1) + (i1014 | 1);
        int i1016 = i1015 >> 19;
        int i1017 = (((i1016 | (-16383)) << 1) - (i1016 ^ (-16383))) / 8192;
        keyPairGenerator2.initialize(new ECGenParameterSpec(strConcat3.substring(2688 / (((-(((i1017 ^ 1) + ((i1017 & 1) << 1)) + 1)) & i1015) * 1344))));
        KeyPair keyPairGenKeyPair2 = e.genKeyPair();
        this.b = new d(keyPairGenKeyPair2.getPrivate());
        this.c = new a((ECPublicKey) keyPairGenKeyPair2.getPublic());
    }

    static void a() {
        h = new int[]{-1251087446, -1131347351, 1702360710, 1348022182, -1169388677, -1034836442, -636452781, -335111017, 1191911704, -1562668756, -1957995418, -583501684, -1388212677, 2098026924, -595655417, -274927572, -566066477, -1038174711};
        f = -2108220270;
    }

    static void b() {
        i = 824916327;
        j = 1280141365;
        g = 858882474;
        l = new byte[]{-46, -48, 63, -35, 42, -45, 0, 57, -106, 42, 37, -35, 42, -45, 32, 25, SeosApduFactory.INS_FS_OPS, -41, -42, -47, 34, -38, 33};
    }

    static void init$0() {
        $$a = new byte[]{83, 27, 107, -117};
        $$b = 133;
    }

    static void init$1() {
        $$d = new byte[]{123, 88, -28, 122, 15, 1, -60, 54, SeosApduFactory.INS_CORE_ADMINISTRATION, 3, -15, 3, 4, 13, 6, 13, -72, 72, -11, 13, 7, -66, 56, -50, 56, -50, 56, -60, 66, 15, 1, -60, 54, SeosApduFactory.INS_CORE_ADMINISTRATION, 3, -15, 3, 4, 13, 6, 13, -72, 66, 5, -10, 10, 6, -4, 9, -3, 23, -3, -66, 54, 18, -4, -56, 62, 8, 9, -12, 16, -1, -10, 14, -59, 72, 4, -16, 22, -8, 13, 4, -8, -3, 19, -66, 54, 5, -60, 66, 15, 1, -60, 54, SeosApduFactory.INS_CORE_ADMINISTRATION, 3, -15, 3, 4, 13, 6, 13, -72, 66, 5, -10, 10, 6, -4, 9, -3, 23, -3, -66, 54, 18, -4, -56, 55, 13, -4, -52, 55, -49, 57, -51, 57, -51, 57, -61, 66, 15, 1, -60, 54, SeosApduFactory.INS_CORE_ADMINISTRATION, 3, -15, 3, 4, 13, 6, 13, -72, 66, 5, -10, 10, 6, -4, 9, -3, 23, -3, -66, 54, 18, -4, -56, 62, 8, 9, -12, 16, -1, -10, 14, -59, SeosApduFactory.INS_GEN_ASYMMETRIC_KEY_PAIR, -65, 58, 15, 1, -60, 54, SeosApduFactory.INS_CORE_ADMINISTRATION, 3, -15, 3, 4, 13, 6, 13, -72, 66, 5, -10, 10, 6, -4, 9, -3, 23, -3, -66, 54, 18, -4, -56, 55, 13, -4, -52, 55, -49, 67, -71, 68, 15, 1, -60, 54, SeosApduFactory.INS_CORE_ADMINISTRATION, 3, -15, 3, 4, 13, 6, 13, -72, 66, 5, -10, 10, 6, -4, 9, -3, 23, -3, -66, 54, 18, -4, -56, 62, 8, 9, -12, 16, -1, -10, 14, -59, 67, 15, 1, -60, 54, SeosApduFactory.INS_CORE_ADMINISTRATION, 3, -15, 3, 4, 13, 6, 13, -72, 66, 5, -10, 10, 6, -4, 9, -3, 23, -3, -66, 54, 18, -4, -56, 62, 8, 9, -12, 16, -1, -10, 14, -59, SeosApduFactory.INS_AMR, -59, 58, -52, 54, -58, 68};
        $$e = 105;
    }

    static void init$2() {
        $$c = new byte[]{16, -5, SeosApduFactory.INS_FS_OPS, -44};
        $$f = 157;
    }

    private static void p(int[] iArr, int i2, Object[] objArr) throws Throwable {
        int i3;
        long j2;
        int length;
        int[] iArr2;
        n nVar = new n();
        char[] cArr = new char[4];
        int i4 = 2;
        char[] cArr2 = new char[iArr.length * 2];
        int[] iArr3 = h;
        char c = '0';
        Class cls = Integer.TYPE;
        int i5 = 0;
        if (iArr3 != null) {
            i3 = 451735595;
            int i10 = $11 + 23;
            j2 = 0;
            $10 = i10 % 128;
            if (i10 % 2 != 0) {
                length = iArr3.length;
                iArr2 = new int[length];
            } else {
                length = iArr3.length;
                iArr2 = new int[length];
            }
            int i11 = 0;
            while (i11 < length) {
                int i12 = $11 + 113;
                $10 = i12 % 128;
                if (i12 % i4 != 0) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(iArr3[i11])};
                        Object objE = e.e(451735595);
                        if (objE == null) {
                            byte b = (byte) i4;
                            byte b2 = (byte) (b - 2);
                            objE = e.a(Color.red(i5) + 2217, (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 20, (char) ((-1) - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, c)), -1131886286, false, $$g(b, b2, b2), new Class[]{cls});
                        }
                        iArr2[i11] = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                        i4 = 2;
                        c = '0';
                        i11 = 0;
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                } else {
                    Object[] objArr3 = {Integer.valueOf(iArr3[i11])};
                    Object objE2 = e.e(451735595);
                    if (objE2 == null) {
                        byte b3 = (byte) 2;
                        byte b4 = (byte) (b3 - 2);
                        objE2 = e.a(2216 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 21, (char) ExpandableListView.getPackedPositionGroup(0L), -1131886286, false, $$g(b3, b4, b4), new Class[]{cls});
                    }
                    iArr2[i11] = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                    i11++;
                    i4 = 2;
                    c = '0';
                }
                i5 = 0;
            }
            iArr3 = iArr2;
        } else {
            i3 = 451735595;
            j2 = 0;
        }
        int i13 = 16;
        int length2 = iArr3.length;
        int[] iArr4 = new int[length2];
        int[] iArr5 = h;
        if (iArr5 != null) {
            int length3 = iArr5.length;
            int[] iArr6 = new int[length3];
            int i14 = 0;
            while (i14 < length3) {
                Object[] objArr4 = {Integer.valueOf(iArr5[i14])};
                Object objE3 = e.e(i3);
                if (objE3 == null) {
                    byte b5 = (byte) 2;
                    byte b10 = (byte) (b5 - 2);
                    objE3 = e.a(2217 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (ViewConfiguration.getZoomControlsTimeout() > j2 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == j2 ? 0 : -1)) + 19, (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), -1131886286, false, $$g(b5, b10, b10), new Class[]{cls});
                }
                iArr6[i14] = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                i14++;
                cArr = cArr;
                iArr5 = iArr5;
            }
            iArr5 = iArr6;
        }
        char[] cArr3 = cArr;
        System.arraycopy(iArr5, 0, iArr4, 0, length2);
        nVar.d = 0;
        while (true) {
            int i15 = nVar.d;
            if (i15 >= iArr.length) {
                break;
            }
            $11 = ($10 + 79) % 128;
            int i16 = iArr[i15];
            char c2 = (char) (i16 >> 16);
            cArr3[0] = c2;
            char c3 = (char) i16;
            char c4 = 1;
            cArr3[1] = c3;
            char c5 = (char) (iArr[i15 + 1] >> 16);
            cArr3[2] = c5;
            char c10 = (char) iArr[i15 + 1];
            char c11 = 3;
            cArr3[3] = c10;
            nVar.e = (c2 << 16) + c3;
            nVar.b = (c5 << 16) + c10;
            n.a(iArr4);
            int i17 = 0;
            while (i17 < i13) {
                int i18 = nVar.e ^ iArr4[i17];
                nVar.e = i18;
                int iD = n.d(i18);
                Object[] objArr5 = new Object[4];
                objArr5[c11] = nVar;
                objArr5[2] = nVar;
                objArr5[c4] = Integer.valueOf(iD);
                objArr5[0] = nVar;
                Object objE4 = e.e(92779548);
                if (objE4 == null) {
                    byte b11 = (byte) 0;
                    byte b12 = b11;
                    objE4 = e.a(1200 - (ViewConfiguration.getGlobalActionKeyTimeout() > j2 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == j2 ? 0 : -1)), 17 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'), (char) ((ViewConfiguration.getZoomControlsTimeout() > j2 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == j2 ? 0 : -1)) - 1), -1545368315, false, $$g(b11, b12, b12), new Class[]{Object.class, cls, Object.class, Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                nVar.e = nVar.b;
                nVar.b = iIntValue;
                i17++;
                c4 = c4;
                c11 = c11;
                i13 = 16;
            }
            char c12 = c4;
            char c13 = c11;
            int i19 = nVar.e;
            int i20 = nVar.b;
            nVar.e = i20;
            nVar.b = i19;
            i13 = 16;
            int i21 = i19 ^ iArr4[16];
            nVar.b = i21;
            int i22 = iArr4[17] ^ i20;
            nVar.e = i22;
            cArr3[0] = (char) (i22 >>> 16);
            cArr3[c12] = (char) i22;
            cArr3[2] = (char) (i21 >>> 16);
            cArr3[c13] = (char) i21;
            n.a(iArr4);
            int i23 = nVar.d;
            cArr2[i23 * 2] = cArr3[0];
            cArr2[(i23 * 2) + 1] = cArr3[c12];
            cArr2[(i23 * 2) + 2] = cArr3[2];
            cArr2[(i23 * 2) + 3] = cArr3[c13];
            Object[] objArr6 = new Object[2];
            objArr6[c12] = nVar;
            objArr6[0] = nVar;
            Object objE5 = e.e(1813404730);
            if (objE5 == null) {
                int deadChar = 1199 - KeyEvent.getDeadChar(0, 0);
                int i24 = (ExpandableListView.getPackedPositionForGroup(0) > j2 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == j2 ? 0 : -1)) + 18;
                char cIndexOf = (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING);
                byte b13 = (byte) ($$f & 3);
                byte b14 = (byte) (b13 - 1);
                objE5 = e.a(deadChar, i24, cIndexOf, -898472669, false, $$g(b13, b14, b14), new Class[]{Object.class, Object.class});
            }
            ((Method) objE5).invoke(null, objArr6);
        }
        String str = new String(cArr2, 0, i2);
        int i25 = $11 + 117;
        $10 = i25 % 128;
        if (i25 % 2 == 0) {
            objArr[0] = str;
        } else {
            int i26 = 51 / 0;
            objArr[0] = str;
        }
    }

    private static void q(byte b, int i2, byte b2, Object[] objArr) {
        int i3 = b2 * 3;
        byte[] bArr = $$a;
        int i4 = b + 97;
        int i5 = (i2 * 2) + 4;
        byte[] bArr2 = new byte[i3 + 1];
        int i10 = -1;
        if (bArr == null) {
            i4 += i5;
            i5++;
            bArr = bArr;
            i10 = -1;
        }
        while (true) {
            int i11 = i10 + 1;
            bArr2[i11] = (byte) i4;
            if (i11 == i3) {
                objArr[0] = new String(bArr2, 0);
                return;
            }
            i4 += bArr[i5];
            i5++;
            bArr = bArr;
            i10 = i11;
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:48:0x01c2  */
    private static void s(int i2, boolean z, String str, int i3, int i4, Object[] objArr) throws Throwable {
        char[] charArray;
        int i5;
        Throwable cause;
        int i10 = $11;
        $10 = (i10 + 31) % 128;
        if (str != null) {
            $10 = (i10 + 15) % 128;
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        m mVar = new m();
        char[] cArr2 = new char[i3];
        int i11 = 0;
        mVar.d = 0;
        while (true) {
            int i12 = mVar.d;
            if (i12 >= i3) {
                break;
            }
            char c = cArr[i12];
            mVar.e = c;
            char c2 = (char) (i4 + c);
            cArr2[i12] = c2;
            try {
                Object[] objArr2 = new Object[2];
                objArr2[1] = Integer.valueOf(f);
                objArr2[i11] = Integer.valueOf(c2);
                Object objE = e.e(-1799938123);
                if (objE == null) {
                    int keyRepeatDelay = 1274 - (ViewConfiguration.getKeyRepeatDelay() >> 16);
                    int capsMode = TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, i11, i11) + 19;
                    char c3 = (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                    byte b = (byte) i11;
                    String str$$g = $$g((byte) 36, b, b);
                    Class cls = Integer.TYPE;
                    objE = e.a(keyRepeatDelay, capsMode, c3, 852698796, false, str$$g, new Class[]{cls, cls});
                }
                cArr2[i12] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = new Object[2];
                objArr3[1] = mVar;
                objArr3[i11] = mVar;
                Object objE2 = e.e(224540892);
                if (objE2 == null) {
                    int i13 = i11;
                    byte b2 = (byte) 0;
                    objE2 = e.a(TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', i13, i13) + 1162, 20 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), (char) (Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 4787), -1425669691, false, $$g((byte) 38, b2, b2), new Class[]{Object.class, Object.class});
                }
                ((Method) objE2).invoke(null, objArr3);
                i11 = 0;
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
            char[] cArr3 = new char[i3];
            i5 = 0;
            System.arraycopy(cArr2, 0, cArr3, 0, i3);
            int i14 = mVar.c;
            System.arraycopy(cArr3, 0, cArr2, i3 - i14, i14);
            int i15 = mVar.c;
            System.arraycopy(cArr3, i15, cArr2, 0, i3 - i15);
        } else {
            i5 = 0;
        }
        if (z) {
            char[] cArr4 = new char[i3];
            mVar.d = i5;
            while (true) {
                int i16 = mVar.d;
                if (i16 >= i3) {
                    break;
                }
                int i17 = $10 + 87;
                $11 = i17 % 128;
                if (i17 % 2 == 0) {
                    cArr4[i16] = cArr2[i3 >> i16];
                    Object[] objArr4 = {mVar, mVar};
                    Object objE3 = e.e(224540892);
                    if (objE3 == null) {
                        byte b3 = (byte) 0;
                        objE3 = e.a(1162 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), 18 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), (char) (4786 - (ViewConfiguration.getFadingEdgeLength() >> 16)), -1425669691, false, $$g((byte) 38, b3, b3), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                } else {
                    cArr4[i16] = cArr2[(i3 - i16) - 1];
                    Object[] objArr5 = {mVar, mVar};
                    Object objE4 = e.e(224540892);
                    if (objE4 == null) {
                        byte b4 = (byte) 0;
                        objE4 = e.a((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 1160, 19 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), (char) (Color.alpha(0) + 4786), -1425669691, false, $$g((byte) 38, b4, b4), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE4).invoke(null, objArr5);
                }
            }
            cArr2 = cArr4;
        }
        objArr[0] = new String(cArr2);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void t(int r6, short r7, short r8, java.lang.Object[] r9) {
        /*
            int r6 = 101 - r6
            byte[] r0 = com.assaabloy.seos.c.a.e.b.$$d
            int r1 = 53 - r8
            int r7 = r7 + 4
            byte[] r1 = new byte[r1]
            int r8 = 52 - r8
            r2 = 0
            if (r0 != 0) goto L13
            r3 = r0
            r4 = r2
            r0 = r7
            goto L2c
        L13:
            r3 = r2
        L14:
            int r7 = r7 + 1
            byte r4 = (byte) r6
            r1[r3] = r4
            if (r3 != r8) goto L23
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L23:
            int r3 = r3 + 1
            r4 = r0[r7]
            r5 = r0
            r0 = r7
            r7 = r4
            r4 = r3
            r3 = r5
        L2c:
            int r6 = r6 + r7
            int r6 = r6 + (-3)
            r7 = r0
            r0 = r3
            r3 = r4
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.a.e.b.t(int, short, short, java.lang.Object[]):void");
    }

    private static void u(int i2, short s, int i3, byte b, int i4, Object[] objArr) throws Throwable {
        int i5;
        long j2;
        int i10;
        int i11;
        l lVar = new l();
        StringBuilder sb = new StringBuilder();
        try {
            int i12 = 1;
            Object[] objArr2 = {Integer.valueOf(i4), Integer.valueOf(j)};
            int i13 = 0;
            Object objE = e.e(1036609180);
            Class cls = Integer.TYPE;
            if (objE == null) {
                byte b2 = (byte) 0;
                objE = e.a(1142 - Color.red(0), (ViewConfiguration.getKeyRepeatDelay() >> 16) + 19, (char) (Process.myPid() >> 22), -1683136635, false, $$g((byte) 34, b2, b2), new Class[]{cls, cls});
            }
            int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
            int i14 = iIntValue == -1 ? 1 : 0;
            if (i14 != 0) {
                byte[] bArr = l;
                float f2 = 0.0f;
                if (bArr != null) {
                    int length = bArr.length;
                    byte[] bArr2 = new byte[length];
                    int i15 = 0;
                    j2 = -4629929882874451924L;
                    while (i15 < length) {
                        Object[] objArr3 = {Integer.valueOf(bArr[i15])};
                        Object objE2 = e.e(-1408393621);
                        if (objE2 == null) {
                            byte b3 = (byte) i13;
                            objE2 = e.a((-16775868) - Color.rgb(i13, i13, i13), 19 - View.MeasureSpec.getMode(i13), (char) (40575 - (ViewConfiguration.getScrollFriction() > f2 ? 1 : (ViewConfiguration.getScrollFriction() == f2 ? 0 : -1))), 174696306, false, $$g((byte) 35, b3, b3), new Class[]{cls});
                        }
                        bArr2[i15] = ((Byte) ((Method) objE2).invoke(null, objArr3)).byteValue();
                        i15++;
                        i12 = i12;
                        f2 = f2;
                        i13 = i13;
                    }
                    bArr = bArr2;
                } else {
                    j2 = -4629929882874451924L;
                }
                i5 = i12;
                int i16 = i13;
                float f3 = f2;
                if (bArr != null) {
                    byte[] bArr3 = l;
                    Object[] objArr4 = new Object[2];
                    objArr4[i5] = Integer.valueOf(i);
                    objArr4[i16] = Integer.valueOf(i2);
                    Object objE3 = e.e(1036609180);
                    if (objE3 == null) {
                        byte b4 = (byte) i16;
                        objE3 = e.a(1141 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', i16), 19 - View.combineMeasuredStates(i16, i16), (char) (1 - (ViewConfiguration.getScrollFriction() > f3 ? 1 : (ViewConfiguration.getScrollFriction() == f3 ? 0 : -1))), -1683136635, false, $$g((byte) 34, b4, b4), new Class[]{cls, cls});
                    }
                    iIntValue = (byte) (((byte) (((long) bArr3[((Integer) ((Method) objE3).invoke(null, objArr4)).intValue()]) ^ j2)) + ((int) (((long) j) ^ j2)));
                } else {
                    iIntValue = (short) (((short) (((long) m[i2 + ((int) (((long) i) ^ j2))]) ^ j2)) + ((int) (((long) j) ^ j2)));
                }
            } else {
                i5 = 1;
                j2 = -4629929882874451924L;
            }
            if (iIntValue > 0) {
                lVar.c = ((i2 + iIntValue) - 2) + ((int) (((long) i) ^ j2)) + i14;
                int i17 = g;
                Object[] objArr5 = new Object[4];
                objArr5[3] = sb;
                objArr5[2] = Integer.valueOf(i17);
                objArr5[i5] = Integer.valueOf(i3);
                objArr5[0] = lVar;
                Object objE4 = e.e(-1850415226);
                if (objE4 == null) {
                    byte b5 = (byte) 0;
                    objE4 = e.a(2158 - (ViewConfiguration.getScrollBarSize() >> 8), 20 - KeyEvent.normalizeMetaState(0), (char) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 9699), 936435359, false, $$g((byte) 32, b5, b5), new Class[]{Object.class, cls, cls, Object.class});
                }
                ((StringBuilder) ((Method) objE4).invoke(null, objArr5)).append(lVar.b);
                lVar.a = lVar.b;
                byte[] bArr4 = l;
                if (bArr4 != null) {
                    int length2 = bArr4.length;
                    byte[] bArr5 = new byte[length2];
                    for (int i18 = 0; i18 < length2; i18++) {
                        bArr5[i18] = (byte) (((long) bArr4[i18]) ^ j2);
                    }
                    bArr4 = bArr5;
                }
                if (bArr4 != null) {
                    i10 = i5;
                    i11 = i10;
                } else {
                    i10 = i5;
                    i11 = 0;
                }
                while (true) {
                    lVar.e = i10;
                    if (lVar.e >= iIntValue) {
                        break;
                    }
                    if (i11 != 0) {
                        byte[] bArr6 = l;
                        int i19 = lVar.c;
                        lVar.c = i19 - 1;
                        lVar.b = (char) (lVar.a + (((byte) (((byte) (((long) bArr6[i19]) ^ j2)) + s)) ^ b));
                    } else {
                        short[] sArr = m;
                        int i20 = lVar.c;
                        lVar.c = i20 - 1;
                        lVar.b = (char) (lVar.a + (((short) (((short) (((long) sArr[i20]) ^ j2)) + s)) ^ b));
                    }
                    sb.append(lVar.b);
                    lVar.a = lVar.b;
                    i10 = lVar.e + 1;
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

    /* JADX WARN: Code duplicated, block: B:114:0x0b47  */
    /* JADX WARN: Code duplicated, block: B:118:0x0bd6  */
    /* JADX WARN: Code duplicated, block: B:123:0x0c31  */
    /* JADX WARN: Code duplicated, block: B:139:0x0df6  */
    /* JADX WARN: Code duplicated, block: B:148:0x0f29  */
    /* JADX WARN: Code duplicated, block: B:154:0x0f39  */
    /* JADX WARN: Code duplicated, block: B:158:0x1003  */
    /* JADX WARN: Code duplicated, block: B:160:0x1014  */
    /* JADX WARN: Code duplicated, block: B:165:0x106a  */
    /* JADX WARN: Code duplicated, block: B:69:0x06c2  */
    /* JADX WARN: Code duplicated, block: B:79:0x0810  */
    /* JADX WARN: Code duplicated, block: B:85:0x0820  */
    /* JADX WARN: Code duplicated, block: B:89:0x08dc  */
    /* JADX WARN: Code duplicated, block: B:91:0x08e5  */
    /* JADX WARN: Code duplicated, block: B:96:0x0947  */
    /* JADX WARN: Code duplicated, block: B:97:0x0981  */
    @Override // com.assaabloy.seos.access.crypto.EccKeyPair
    public EccPrivateKey getPrivateKey() throws Throwable {
        int i2;
        Object[] objArr;
        Object[] objArr2;
        Context applicationContext;
        Object[] objArr3;
        Object objE;
        Object objE2;
        Object[] objArr4;
        Object objE3;
        Object objE4;
        int i3;
        Context applicationContext2;
        Object[] objArr5;
        Object[] objArr6;
        Object objE5;
        Object objE6;
        char c;
        Object[] objArr7 = new Object[1];
        p(new int[]{710709029, -1421608069, 2130849234, 1532778550, -1823656714, 286748470, -1702130857, -220101601, 2010632844, 481010840, -1833226075, 446113865}, 21 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0), objArr7);
        String strIntern = ((String) objArr7[0]).intern();
        Object[] objArr8 = new Object[1];
        p(new int[]{1337643494, 1414732277, -408686202, 1469695423, -141348822, 1796197963, -1782382702, -1558953654}, 15 - View.resolveSize(0, 0), objArr8);
        String strIntern2 = ((String) objArr8[0]).intern();
        Object[] objArr9 = new Object[1];
        p(new int[]{605118783, -1480721119, -308088086, 212340142, -1135004437, -306380308, 1969682826, -2113573566}, 16 - ExpandableListView.getPackedPositionGroup(0L), objArr9);
        String strIntern3 = ((String) objArr9[0]).intern();
        Object[] objArr10 = new Object[1];
        s(4 - (ViewConfiguration.getLongPressTimeout() >> 16), false, "\uffdd\t\ufffe\uffff\u0003\ufffe\uffff\b\u000e\u0003\u000e\u0013￢\ufffb\r\u0002", (ViewConfiguration.getPressedStateDuration() >> 16) + 16, 160 - (ViewConfiguration.getEdgeSlop() >> 16), objArr10);
        String strIntern4 = ((String) objArr10[0]).intern();
        Object objE7 = e.e(-985596756);
        if (objE7 == null) {
            int packedPositionGroup = ExpandableListView.getPackedPositionGroup(0L) + 1217;
            int longPressTimeout = 19 - (ViewConfiguration.getLongPressTimeout() >> 16);
            char offsetBefore = (char) TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
            byte b = (byte) 0;
            byte b2 = b;
            Object[] objArr11 = new Object[1];
            q(b, b2, b2, objArr11);
            objE7 = e.a(packedPositionGroup, longPressTimeout, offsetBefore, 1663354293, false, (String) objArr11[0], null);
        }
        long j2 = ((Field) objE7).getLong(null);
        Class cls = Integer.TYPE;
        if (j2 == -1 || j2 + 1997 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            i2 = 2;
            try {
                Object[] objArr12 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 0, -1821966933};
                Object objE8 = e.e(249143945);
                if (objE8 == null) {
                    int i4 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1217;
                    int i5 = 19 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1));
                    char absoluteGravity = (char) Gravity.getAbsoluteGravity(0, 0);
                    byte b3 = (byte) ($$b & 3);
                    byte b4 = (byte) (b3 - 1);
                    Object[] objArr13 = new Object[1];
                    q(b3, b4, b4, objArr13);
                    objE8 = e.a(i4, i5, absoluteGravity, -1463968880, false, (String) objArr13[0], new Class[]{cls, cls, cls});
                }
                objArr = (Object[]) ((Method) objE8).invoke(null, objArr12);
                Object objE9 = e.e(-981902672);
                if (objE9 == null) {
                    int doubleTapTimeout = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 1217;
                    int threadPriority = ((Process.getThreadPriority(0) + 20) >> 6) + 19;
                    char cRgb = (char) (Color.rgb(0, 0, 0) + 16777216);
                    byte length = (byte) $$a.length;
                    byte b5 = (byte) (length - 4);
                    Object[] objArr14 = new Object[1];
                    q(length, b5, b5, objArr14);
                    objE9 = e.a(doubleTapTimeout, threadPriority, cRgb, 1662870441, false, (String) objArr14[0], null);
                }
                ((Field) objE9).set(null, objArr);
                try {
                    Long lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    Object objE10 = e.e(-985596756);
                    if (objE10 == null) {
                        int modifierMetaStateMask = 1216 - ((byte) KeyEvent.getModifierMetaStateMask());
                        int fadingEdgeLength = 19 - (ViewConfiguration.getFadingEdgeLength() >> 16);
                        char cLastIndexOf = (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 1);
                        byte b10 = (byte) 0;
                        byte b11 = b10;
                        Object[] objArr15 = new Object[1];
                        q(b10, b11, b11, objArr15);
                        objE10 = e.a(modifierMetaStateMask, fadingEdgeLength, cLastIndexOf, 1663354293, false, (String) objArr15[0], null);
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
            Object objE11 = e.e(-981902672);
            if (objE11 == null) {
                int capsMode = TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 1217;
                int iIndexOf = 18 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0');
                char trimmedLength = (char) TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING);
                byte length2 = (byte) $$a.length;
                i2 = 2;
                byte b12 = (byte) (length2 - 4);
                c = 0;
                Object[] objArr16 = new Object[1];
                q(length2, b12, b12, objArr16);
                objE11 = e.a(capsMode, iIndexOf, trimmedLength, 1662870441, false, (String) objArr16[0], null);
            } else {
                c = 0;
                i2 = 2;
            }
            Object[] objArr17 = (Object[]) ((Field) objE11).get(null);
            objArr = new Object[10];
            int[] iArr = new int[1];
            objArr[4] = iArr;
            int[] iArr2 = new int[1];
            objArr[r5] = iArr2;
            objArr[9] = new int[1];
            int i10 = ((int[]) objArr17[4])[c];
            int i11 = ((int[]) objArr17[r5])[c];
            String str = (String) objArr17[5];
            String str2 = (String) objArr17[3];
            String str3 = (String) objArr17[7];
            String str4 = (String) objArr17[1];
            String str5 = (String) objArr17[c];
            String str6 = (String) objArr17[6];
            String str7 = (String) objArr17[i2];
            iArr[c] = i10;
            iArr2[c] = i11;
            objArr[5] = str;
            objArr[3] = str2;
            objArr[7] = str3;
            objArr[1] = str4;
            objArr[c] = str5;
            objArr[6] = str6;
            objArr[i2] = str7;
            int iMyPid = Process.myPid();
            int i12 = ((40761402 + (((~(903855742 | iMyPid)) | 84513284) * (-756))) + (((~iMyPid) | 903855742) * 756)) - 1821966933;
            int i13 = (i12 << 13) ^ i12;
            int i14 = i13 ^ (i13 >>> 17);
            ((int[]) objArr[9])[c] = i14 ^ (i14 << 5);
        }
        int i15 = ((int[]) objArr[r5])[0];
        int i16 = ((int[]) objArr[4])[0];
        if (i16 != i15) {
            ArrayList arrayList = new ArrayList();
            arrayList.add((String) objArr[5]);
            arrayList.add((String) objArr[3]);
            arrayList.add((String) objArr[7]);
            arrayList.add((String) objArr[1]);
            arrayList.add((String) objArr[0]);
            arrayList.add((String) objArr[6]);
            arrayList.add((String) objArr[2]);
            throw new RuntimeException(String.valueOf(i16));
        }
        Object[] objArr18 = new Object[10];
        objArr18[4] = new int[]{i};
        objArr18[r5] = new int[]{i};
        objArr18[9] = new int[1];
        int i17 = ((int[]) objArr[9])[0];
        int i18 = ((int[]) objArr[4])[0];
        int i19 = ((int[]) objArr[r5])[0];
        String str8 = (String) objArr[5];
        String str9 = (String) objArr[3];
        String str10 = (String) objArr[7];
        String str11 = (String) objArr[1];
        String str12 = (String) objArr[0];
        String str13 = (String) objArr[6];
        String str14 = (String) objArr[i2];
        objArr18[5] = str8;
        objArr18[3] = str9;
        objArr18[7] = str10;
        objArr18[1] = str11;
        objArr18[0] = str12;
        objArr18[6] = str13;
        objArr18[i2] = str14;
        int iMyTid = Process.myTid();
        int i20 = (-1358427698) + (((~((-605297167) | iMyTid)) | (-383071861)) * (-318));
        int i21 = ~((-383071861) | iMyTid);
        int i22 = ~iMyTid;
        int i23 = i17 + i20 + ((i21 | (~(i22 | 919944830))) * 318) + (((~(iMyTid | 919944830)) | (~((-314647665) | i22))) * 318);
        int i24 = (i23 << 13) ^ i23;
        int i25 = i24 ^ (i24 >>> 17);
        ((int[]) objArr18[9])[0] = i25 ^ (i25 << 5);
        Object objE12 = e.e(-1809090998);
        if (objE12 == null) {
            int i26 = 1293 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1));
            int iAlpha = Color.alpha(0) + 19;
            char c2 = (char) (1 - (ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)));
            byte length3 = (byte) $$a.length;
            byte b13 = (byte) (length3 - 4);
            Object[] objArr19 = new Object[1];
            q(length3, b13, b13, objArr19);
            objE12 = e.a(i26, iAlpha, c2, 844058451, false, (String) objArr19[0], null);
        }
        long j3 = ((Field) objE12).getLong(null);
        if (j3 == -1 || j3 + 1939 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            int iIntValue = ((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue();
            Object[] objArr20 = new Object[i2];
            objArr20[1] = 698569834;
            objArr20[0] = Integer.valueOf(iIntValue);
            Object objE13 = e.e(1971195958);
            if (objE13 == null) {
                int iResolveSize = 1293 - View.resolveSize(0, 0);
                int i27 = 18 - (ExpandableListView.getPackedPositionForChild(0, 0) > r9 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == r9 ? 0 : -1));
                char c3 = (char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                byte b14 = (byte) ($$b & 3);
                byte b15 = (byte) (b14 - 1);
                Object[] objArr21 = new Object[1];
                q(b14, b15, b15, objArr21);
                objE13 = e.a(iResolveSize, i27, c3, -753260241, false, (String) objArr21[0], new Class[]{cls, cls});
            }
            objArr2 = (Object[]) ((Method) objE13).invoke(null, objArr20);
            Object objE14 = e.e(-1812785082);
            if (objE14 == null) {
                int packedPositionType = 1293 - ExpandableListView.getPackedPositionType(r9);
                int keyRepeatDelay = 19 - (ViewConfiguration.getKeyRepeatDelay() >> 16);
                char maxKeyCode = (char) (KeyEvent.getMaxKeyCode() >> 16);
                byte b16 = (byte) 0;
                byte b17 = b16;
                Object[] objArr22 = new Object[1];
                q(b16, b17, b17, objArr22);
                objE14 = e.a(packedPositionType, keyRepeatDelay, maxKeyCode, 899096927, false, (String) objArr22[0], null);
            }
            ((Field) objE14).set(null, objArr2);
            try {
                Long lValueOf2 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                Object objE15 = e.e(-1809090998);
                if (objE15 == null) {
                    int fadingEdgeLength2 = (ViewConfiguration.getFadingEdgeLength() >> 16) + 1293;
                    int jumpTapTimeout = (ViewConfiguration.getJumpTapTimeout() >> 16) + 19;
                    char c4 = (char) ((ViewConfiguration.getGlobalActionKeyTimeout() > r9 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r9 ? 0 : -1)) - 1);
                    byte length4 = (byte) $$a.length;
                    byte b18 = (byte) (length4 - 4);
                    Object[] objArr23 = new Object[1];
                    q(length4, b18, b18, objArr23);
                    objE15 = e.a(fadingEdgeLength2, jumpTapTimeout, c4, 844058451, false, (String) objArr23[0], null);
                }
                ((Field) objE15).set(null, lValueOf2);
            } catch (Exception unused2) {
                throw new RuntimeException();
            }
        } else {
            Object objE16 = e.e(-1812785082);
            if (objE16 == null) {
                int touchSlop = 1293 - (ViewConfiguration.getTouchSlop() >> 8);
                int iCombineMeasuredStates = View.combineMeasuredStates(0, 0) + 19;
                char packedPositionChild = (char) (ExpandableListView.getPackedPositionChild(r9) + 1);
                byte b19 = (byte) 0;
                byte b20 = b19;
                Object[] objArr24 = new Object[1];
                q(b19, b20, b20, objArr24);
                objE16 = e.a(touchSlop, iCombineMeasuredStates, packedPositionChild, 899096927, false, (String) objArr24[0], null);
            }
            Object[] objArr25 = (Object[]) ((Field) objE16).get(null);
            objArr2 = new Object[3];
            objArr2[0] = new int[]{i};
            objArr2[1] = new int[]{i};
            objArr2[i2] = new int[1];
            int i28 = ((int[]) objArr25[0])[0];
            int i29 = ((int[]) objArr25[1])[0];
            int elapsedCpuTime = (int) Process.getElapsedCpuTime();
            int i30 = ~elapsedCpuTime;
            int i31 = (-929656640) + (((~(464255623 | i30)) | 1047774964) * 226) + (((~(i30 | 1073479415)) | (~((-1047774965) | elapsedCpuTime)) | 438551172) * (-113)) + ((~(elapsedCpuTime | 464255623)) * 113) + 698569834;
            int i32 = (i31 << 13) ^ i31;
            int i33 = i32 ^ (i32 >>> 17);
            ((int[]) objArr2[i2])[0] = i33 ^ (i33 << 5);
        }
        Object obj = objArr2[1];
        int i34 = ((int[]) obj)[0];
        Object obj2 = objArr2[0];
        if (((int[]) obj2)[0] != i34) {
            throw null;
        }
        n = (o + 7) % 128;
        Object[] objArr26 = {new int[1], new int[1], new int[1]};
        int i35 = ((int[]) objArr2[2])[0];
        int i36 = ((int[]) obj2)[0];
        int i37 = ((int[]) obj)[0];
        ((int[]) objArr26[0])[0] = i36;
        ((int[]) objArr26[1])[0] = i37;
        int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
        int i38 = i35 + ((~((~iElapsedRealtime) | 937422743)) * 130) + 442609816 + (((~(iElapsedRealtime | 937422743)) | 310780674) * 130);
        int i39 = (i38 << 13) ^ i38;
        int i40 = i39 ^ (i39 >>> 17);
        ((int[]) objArr26[2])[0] = i40 ^ (i40 << 5);
        Object objE17 = e.e(1248209080);
        if (objE17 == null) {
            int maximumDrawingCacheSize = (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 1105;
            int fadingEdgeLength3 = (ViewConfiguration.getFadingEdgeLength() >> 16) + 18;
            char c5 = (char) (3187 - (Process.getElapsedCpuTime() > r9 ? 1 : (Process.getElapsedCpuTime() == r9 ? 0 : -1)));
            byte b21 = (byte) 0;
            byte b22 = b21;
            Object[] objArr27 = new Object[1];
            q(b21, b22, b22, objArr27);
            objE17 = e.a(maximumDrawingCacheSize, fadingEdgeLength3, c5, -335408735, false, (String) objArr27[0], null);
        }
        long j4 = ((Field) objE17).getLong(null);
        char c10 = 'p';
        if (j4 != -1) {
            int i41 = n + 19;
            o = i41 % 128;
            if (i41 % 2 == 0 ? j4 + 1899 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue() : (j4 & 1899) < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, new Object[1])).longValue()) {
                Object[] objArr28 = new Object[1];
                s((ViewConfiguration.getGlobalActionKeyTimeout() > r9 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r9 ? 0 : -1)) + 24, true, "\ufffe\u0002\u000f\u0005\ufff1\u0016\u0011\u0006\u0013\u0006\u0011\u0000\uffdeￋ\r\r\ufffeￋ\u0001\u0006\f\u000f\u0001\u000b\ufffe\u0001", View.MeasureSpec.getSize(0) + 26, 157 - View.getDefaultSize(0, 0), objArr28);
                Class<?> cls2 = Class.forName(((String) objArr28[0]).intern());
                Object[] objArr29 = new Object[1];
                s(TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 15, false, "\ufffb\u0004\nￗ\u0006\u0006\u0002\uffff\ufff9\ufff7\n\uffff\u0005\u0004\ufff9\u000b\b\b", (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 18, (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 164, objArr29);
                applicationContext = (Context) cls2.getMethod(((String) objArr29[0]).intern(), null).invoke(null, null);
                if (applicationContext != null) {
                    if ((applicationContext instanceof ContextWrapper) || ((ContextWrapper) applicationContext).getBaseContext() != null) {
                        applicationContext = applicationContext.getApplicationContext();
                    } else {
                        applicationContext = null;
                    }
                }
                try {
                    Object[] objArr30 = {applicationContext, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 0, -464151168};
                    byte[] bArr = $$d;
                    byte b23 = (byte) (bArr[9] - 1);
                    Object[] objArr31 = new Object[1];
                    t(b23, (short) (b23 | SeosApduFactory.INS_RESPONSE), bArr[64], objArr31);
                    Class<?> cls3 = Class.forName((String) objArr31[0]);
                    byte b24 = (byte) (bArr[5] - 1);
                    Object[] objArr32 = new Object[1];
                    t(b24, (short) (b24 | 24), (byte) (-bArr[112]), objArr32);
                    String str15 = (String) objArr32[0];
                    Object[] objArr33 = new Object[1];
                    u((-2103857482) - (SystemClock.uptimeMillis() > r9 ? 1 : (SystemClock.uptimeMillis() == r9 ? 0 : -1)), (short) View.MeasureSpec.makeMeasureSpec(0, 0), (-2138892581) - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0), (byte) (ViewConfiguration.getMinimumFlingVelocity() >> 16), (-25) - (ViewConfiguration.getGlobalActionKeyTimeout() > r9 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r9 ? 0 : -1)), objArr33);
                    objArr3 = (Object[]) cls3.getMethod(str15, Class.forName((String) objArr33[0]), cls, cls, cls).invoke(null, objArr30);
                    if (applicationContext != null) {
                        objE = e.e(1250979643);
                        if (objE == null) {
                            int doubleTapTimeout2 = 1105 - (ViewConfiguration.getDoubleTapTimeout() >> 16);
                            int i42 = (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 18;
                            char c11 = (char) ((SystemClock.elapsedRealtime() > r9 ? 1 : (SystemClock.elapsedRealtime() == r9 ? 0 : -1)) + 3185);
                            byte b25 = (byte) 3;
                            byte b26 = (byte) (b25 - 3);
                            Object[] objArr34 = new Object[1];
                            q(b25, b26, b26, objArr34);
                            objE = e.a(doubleTapTimeout2, i42, c11, -319531486, false, (String) objArr34[0], null);
                        }
                        ((Field) objE).set(null, objArr3);
                        try {
                            Long lValueOf3 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                            objE2 = e.e(1248209080);
                            if (objE2 == null) {
                                int iNormalizeMetaState = KeyEvent.normalizeMetaState(0) + 1105;
                                int tapTimeout = (ViewConfiguration.getTapTimeout() >> 16) + 18;
                                char c12 = (char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 3185);
                                byte b27 = (byte) 0;
                                byte b28 = b27;
                                Object[] objArr35 = new Object[1];
                                q(b27, b28, b28, objArr35);
                                objE2 = e.a(iNormalizeMetaState, tapTimeout, c12, -335408735, false, (String) objArr35[0], null);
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
                o = (n + 73) % 128;
                Object objE18 = e.e(1250979643);
                if (objE18 == null) {
                    int iCombineMeasuredStates2 = View.combineMeasuredStates(0, 0) + 1105;
                    int defaultSize = 18 - View.getDefaultSize(0, 0);
                    char defaultSize2 = (char) (3186 - View.getDefaultSize(0, 0));
                    byte b29 = (byte) 3;
                    byte b30 = (byte) (b29 - 3);
                    Object[] objArr36 = new Object[1];
                    q(b29, b30, b30, objArr36);
                    objE18 = e.a(iCombineMeasuredStates2, defaultSize, defaultSize2, -319531486, false, (String) objArr36[0], null);
                }
                Object[] objArr37 = (Object[]) ((Field) objE18).get(null);
                objArr3 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                int i43 = ((int[]) objArr37[0])[0];
                int i44 = ((int[]) objArr37[1])[0];
                String str16 = (String) objArr37[2];
                int iIdentityHashCode = System.identityHashCode(this);
                int i45 = (-1919007508) + ((547353684 | iIdentityHashCode) * 614);
                int i46 = ~iIdentityHashCode;
                int i47 = ((i45 + ((((~((-627513721) | i46)) | 537333840) | (~(100199724 | i46))) * (-1228))) + (((~(i46 | 637533564)) | (~((-90179881) | i46))) * 614)) - 464151168;
                int i48 = (i47 << 13) ^ i47;
                int i49 = i48 ^ (i48 >>> 17);
                ((int[]) objArr3[3])[0] = i49 ^ (i49 << 5);
            }
            c10 = 'p';
        } else {
            Object[] objArr210 = new Object[1];
            s((ViewConfiguration.getGlobalActionKeyTimeout() > r9 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r9 ? 0 : -1)) + 24, true, "\ufffe\u0002\u000f\u0005\ufff1\u0016\u0011\u0006\u0013\u0006\u0011\u0000\uffdeￋ\r\r\ufffeￋ\u0001\u0006\f\u000f\u0001\u000b\ufffe\u0001", View.MeasureSpec.getSize(0) + 26, 157 - View.getDefaultSize(0, 0), objArr210);
            Class<?> cls4 = Class.forName(((String) objArr210[0]).intern());
            Object[] objArr211 = new Object[1];
            s(TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 15, false, "\ufffb\u0004\nￗ\u0006\u0006\u0002\uffff\ufff9\ufff7\n\uffff\u0005\u0004\ufff9\u000b\b\b", (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 18, (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 164, objArr211);
            applicationContext = (Context) cls4.getMethod(((String) objArr211[0]).intern(), null).invoke(null, null);
            if (applicationContext != null) {
                if (applicationContext instanceof ContextWrapper) {
                    applicationContext = applicationContext.getApplicationContext();
                } else {
                    applicationContext = applicationContext.getApplicationContext();
                }
            }
            Object[] objArr38 = {applicationContext, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 0, -464151168};
            byte[] bArr2 = $$d;
            byte b210 = (byte) (bArr2[9] - 1);
            Object[] objArr39 = new Object[1];
            t(b210, (short) (b210 | SeosApduFactory.INS_RESPONSE), bArr2[64], objArr39);
            Class<?> cls5 = Class.forName((String) objArr39[0]);
            byte b211 = (byte) (bArr2[5] - 1);
            Object[] objArr310 = new Object[1];
            t(b211, (short) (b211 | 24), (byte) (-bArr2[112]), objArr310);
            String str17 = (String) objArr310[0];
            Object[] objArr311 = new Object[1];
            u((-2103857482) - (SystemClock.uptimeMillis() > r9 ? 1 : (SystemClock.uptimeMillis() == r9 ? 0 : -1)), (short) View.MeasureSpec.makeMeasureSpec(0, 0), (-2138892581) - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0), (byte) (ViewConfiguration.getMinimumFlingVelocity() >> 16), (-25) - (ViewConfiguration.getGlobalActionKeyTimeout() > r9 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r9 ? 0 : -1)), objArr311);
            objArr3 = (Object[]) cls5.getMethod(str17, Class.forName((String) objArr311[0]), cls, cls, cls).invoke(null, objArr38);
            if (applicationContext != null) {
                objE = e.e(1250979643);
                if (objE == null) {
                    int doubleTapTimeout3 = 1105 - (ViewConfiguration.getDoubleTapTimeout() >> 16);
                    int i410 = (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 18;
                    char c13 = (char) ((SystemClock.elapsedRealtime() > r9 ? 1 : (SystemClock.elapsedRealtime() == r9 ? 0 : -1)) + 3185);
                    byte b212 = (byte) 3;
                    byte b213 = (byte) (b212 - 3);
                    Object[] objArr312 = new Object[1];
                    q(b212, b213, b213, objArr312);
                    objE = e.a(doubleTapTimeout3, i410, c13, -319531486, false, (String) objArr312[0], null);
                }
                ((Field) objE).set(null, objArr3);
                Long lValueOf4 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                objE2 = e.e(1248209080);
                if (objE2 == null) {
                    int iNormalizeMetaState2 = KeyEvent.normalizeMetaState(0) + 1105;
                    int tapTimeout2 = (ViewConfiguration.getTapTimeout() >> 16) + 18;
                    char c14 = (char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 3185);
                    byte b214 = (byte) 0;
                    byte b215 = b214;
                    Object[] objArr313 = new Object[1];
                    q(b214, b215, b215, objArr313);
                    objE2 = e.a(iNormalizeMetaState2, tapTimeout2, c14, -335408735, false, (String) objArr313[0], null);
                }
                ((Field) objE2).set(null, lValueOf4);
            } else {
                c10 = 'p';
            }
        }
        if (((int[]) objArr3[0])[0] != ((int[]) objArr3[1])[0]) {
            throw null;
        }
        n = (o + 23) % 128;
        Object[] objArr40 = {new int[]{i}, new int[]{i}, str, new int[1]};
        int i50 = ((int[]) objArr3[3])[0];
        int i51 = ((int[]) objArr3[0])[0];
        int i52 = ((int[]) objArr3[1])[0];
        String str18 = (String) objArr3[2];
        int iMyPid2 = Process.myPid();
        int i53 = (-889150460) + (((~(28426093 | iMyPid2)) | 699287351) * 672);
        int i54 = ~iMyPid2;
        int i55 = i50 + i53 + (((~(iMyPid2 | 699287351)) | (~((-28426094) | i54))) * (-672)) + (((~((-699287352) | i54)) | 672022546) * 672);
        int i56 = (i55 << 13) ^ i55;
        int i57 = i56 ^ (i56 >>> 17);
        ((int[]) objArr40[3])[0] = i57 ^ (i57 << 5);
        Object objE19 = e.e(1250056122);
        if (objE19 == null) {
            int i58 = (ViewConfiguration.getGlobalActionKeyTimeout() > r9 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r9 ? 0 : -1)) + 1104;
            int threadPriority2 = 18 - ((Process.getThreadPriority(0) + 20) >> 6);
            char c15 = (char) (3187 - (ViewConfiguration.getGlobalActionKeyTimeout() > r9 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r9 ? 0 : -1)));
            byte b31 = (byte) 2;
            byte b32 = (byte) (b31 - 2);
            Object[] objArr41 = new Object[1];
            q(b31, b32, b32, objArr41);
            objE19 = e.a(i58, threadPriority2, c15, -320442717, false, (String) objArr41[0], null);
        }
        long j5 = ((Field) objE19).getLong(null);
        if (j5 != -1) {
            o = (n + 23) % 128;
            if (j5 + 1950 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                Object objE20 = e.e(1255597248);
                if (objE20 == null) {
                    int i59 = 1105 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                    int mirror = AndroidCharacter.getMirror('0') - 30;
                    char bitsPerPixel = (char) (ImageFormat.getBitsPerPixel(0) + 3187);
                    byte b33 = (byte) 0;
                    Object[] objArr42 = new Object[1];
                    q((byte) 8, b33, b33, objArr42);
                    objE20 = e.a(i59, mirror, bitsPerPixel, -323822119, false, (String) objArr42[0], null);
                }
                Object[] objArr43 = (Object[]) ((Field) objE20).get(null);
                objArr4 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                int i60 = ((int[]) objArr43[0])[0];
                int i61 = ((int[]) objArr43[1])[0];
                String str19 = (String) objArr43[2];
                int iMyTid2 = Process.myTid();
                int i62 = ~iMyTid2;
                int i63 = (((147985930 + ((iMyTid2 | 1038514139) * (-859))) + (((~(iMyTid2 | (-761267914))) | (~(1038514139 | i62))) * 859)) + (((~(310800694 | i62)) | (-1072068608)) * 859)) - 916292289;
                int i64 = (i63 << 13) ^ i63;
                int i65 = i64 ^ (i64 >>> 17);
                ((int[]) objArr4[3])[0] = i65 ^ (i65 << 5);
            } else {
                Object[] objArr44 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), -916292289};
                Object[] objArr45 = new Object[1];
                s(15 - (ViewConfiguration.getWindowTouchSlop() >> 8), true, "\u0011ￌ\u0017\r\n\u0000\uffff\uffff\u0011\u0011\uffffￌ\u000b\r\u0001\u0002\f\uffff\u000b\u000b\r￡\u0010\u000b\uffdfￌ\u0011\u0002\f\uffff\u000b\u000b\r\u0001ￌ\u0011\u0011\u0003\u0001\u0001\uffffￌ\u0011\r\u0003", 45 - View.resolveSizeAndState(0, 0, 0), ExpandableListView.getPackedPositionChild(r9) + 157, objArr45);
                Class<?> cls6 = Class.forName(((String) objArr45[0]).intern());
                byte[] bArr3 = $$d;
                Object[] objArr46 = new Object[1];
                t(bArr3[5], (short) 232, (byte) (-bArr3[c10]), objArr46);
                objArr4 = (Object[]) cls6.getMethod((String) objArr46[0], cls, cls).invoke(null, objArr44);
                objE3 = e.e(1255597248);
                if (objE3 == null) {
                    int i66 = (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1105;
                    int absoluteGravity2 = 18 - Gravity.getAbsoluteGravity(0, 0);
                    char packedPositionType2 = (char) (3186 - ExpandableListView.getPackedPositionType(r9));
                    byte b34 = (byte) 0;
                    Object[] objArr47 = new Object[1];
                    q((byte) 8, b34, b34, objArr47);
                    objE3 = e.a(i66, absoluteGravity2, packedPositionType2, -323822119, false, (String) objArr47[0], null);
                }
                ((Field) objE3).set(null, objArr4);
                try {
                    Long lValueOf5 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    objE4 = e.e(1250056122);
                    if (objE4 == null) {
                        int iIndexOf2 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 1105;
                        int iIndexOf3 = 17 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0');
                        char maxKeyCode2 = (char) ((KeyEvent.getMaxKeyCode() >> 16) + 3186);
                        byte b35 = (byte) 2;
                        byte b36 = (byte) (b35 - 2);
                        Object[] objArr48 = new Object[1];
                        q(b35, b36, b36, objArr48);
                        objE4 = e.a(iIndexOf2, iIndexOf3, maxKeyCode2, -320442717, false, (String) objArr48[0], null);
                    }
                    ((Field) objE4).set(null, lValueOf5);
                } catch (Exception unused4) {
                    throw new RuntimeException();
                }
            }
        } else {
            Object[] objArr49 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), -916292289};
            Object[] objArr410 = new Object[1];
            s(15 - (ViewConfiguration.getWindowTouchSlop() >> 8), true, "\u0011ￌ\u0017\r\n\u0000\uffff\uffff\u0011\u0011\uffffￌ\u000b\r\u0001\u0002\f\uffff\u000b\u000b\r￡\u0010\u000b\uffdfￌ\u0011\u0002\f\uffff\u000b\u000b\r\u0001ￌ\u0011\u0011\u0003\u0001\u0001\uffffￌ\u0011\r\u0003", 45 - View.resolveSizeAndState(0, 0, 0), ExpandableListView.getPackedPositionChild(r9) + 157, objArr410);
            Class<?> cls7 = Class.forName(((String) objArr410[0]).intern());
            byte[] bArr4 = $$d;
            Object[] objArr411 = new Object[1];
            t(bArr4[5], (short) 232, (byte) (-bArr4[c10]), objArr411);
            objArr4 = (Object[]) cls7.getMethod((String) objArr411[0], cls, cls).invoke(null, objArr49);
            objE3 = e.e(1255597248);
            if (objE3 == null) {
                int i67 = (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1105;
                int absoluteGravity3 = 18 - Gravity.getAbsoluteGravity(0, 0);
                char packedPositionType3 = (char) (3186 - ExpandableListView.getPackedPositionType(r9));
                byte b37 = (byte) 0;
                Object[] objArr412 = new Object[1];
                q((byte) 8, b37, b37, objArr412);
                objE3 = e.a(i67, absoluteGravity3, packedPositionType3, -323822119, false, (String) objArr412[0], null);
            }
            ((Field) objE3).set(null, objArr4);
            Long lValueOf6 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
            objE4 = e.e(1250056122);
            if (objE4 == null) {
                int iIndexOf4 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 1105;
                int iIndexOf5 = 17 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0');
                char maxKeyCode3 = (char) ((KeyEvent.getMaxKeyCode() >> 16) + 3186);
                byte b38 = (byte) 2;
                byte b39 = (byte) (b38 - 2);
                Object[] objArr413 = new Object[1];
                q(b38, b39, b39, objArr413);
                objE4 = e.a(iIndexOf4, iIndexOf5, maxKeyCode3, -320442717, false, (String) objArr413[0], null);
            }
            ((Field) objE4).set(null, lValueOf6);
        }
        int i68 = ((int[]) objArr4[1])[0];
        int i69 = ((int[]) objArr4[0])[0];
        if (i69 == i68) {
            Object[] objArr50 = {new int[]{i}, new int[]{i}, str, new int[1]};
            int i70 = ((int[]) objArr4[3])[0];
            int i71 = ((int[]) objArr4[0])[0];
            int i72 = ((int[]) objArr4[1])[0];
            String str20 = (String) objArr4[2];
            int iIdentityHashCode2 = System.identityHashCode(this);
            int i73 = i70 + ((((-1051949852) + (((~((-887541916) | iIdentityHashCode2)) | 878710793) * 1504)) + ((~(iIdentityHashCode2 | (-8831123))) * (-1504))) - 1246409504);
            int i74 = (i73 << 13) ^ i73;
            int i75 = i74 ^ (i74 >>> 17);
            ((int[]) objArr50[3])[0] = i75 ^ (i75 << 5);
            i3 = 0;
        } else {
            new ArrayList().add((String) objArr4[2]);
            int[] iArr3 = new int[i69];
            int i76 = i69 - 1;
            iArr3[i76] = 1;
            Toast.makeText((Context) null, iArr3[((i69 * i76) % 2) - 1], 1).show();
            Object[] objArr51 = {new int[]{i}, new int[]{i}, str, new int[1]};
            int i77 = ((int[]) objArr4[3])[0];
            int i78 = ((int[]) objArr4[0])[0];
            int i79 = ((int[]) objArr4[1])[0];
            String str21 = (String) objArr4[2];
            int iMyPid3 = Process.myPid();
            int i80 = i77 + (-1869606589) + (((~((~iMyPid3) | (-497827116))) | 229886329) * (-235)) + (((~((-497827116) | iMyPid3)) | 229886329) * (-470)) + (((~(iMyPid3 | (-269235203))) | 1294416) * 235);
            int i81 = (i80 << 13) ^ i80;
            int i82 = i81 ^ (i81 >>> 17);
            i3 = 0;
            ((int[]) objArr51[3])[0] = i82 ^ (i82 << 5);
        }
        Object objE21 = e.e(1249132601);
        if (objE21 == null) {
            int maximumDrawingCacheSize2 = 1105 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
            int iIndexOf6 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i3, i3) + 18;
            char cResolveSize = (char) (View.resolveSize(i3, i3) + 3186);
            byte b40 = (byte) ($$b & 3);
            byte b41 = (byte) (b40 - 1);
            Object[] objArr52 = new Object[1];
            q(b40, b41, b41, objArr52);
            objE21 = e.a(maximumDrawingCacheSize2, iIndexOf6, cResolveSize, -334464736, false, (String) objArr52[0], null);
        }
        long j10 = ((Field) objE21).getLong(null);
        if (j10 != -1) {
            int i83 = n + 121;
            o = i83 % 128;
            if (i83 % 2 == 0 ? j10 + 1917 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue() : j10 % 1917 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, new Object[1])).longValue()) {
                Object[] objArr53 = new Object[1];
                s(25 - View.getDefaultSize(0, 0), true, "\ufffe\u0002\u000f\u0005\ufff1\u0016\u0011\u0006\u0013\u0006\u0011\u0000\uffdeￋ\r\r\ufffeￋ\u0001\u0006\f\u000f\u0001\u000b\ufffe\u0001", 26 - ((Process.getThreadPriority(0) + 20) >> 6), 157 - View.combineMeasuredStates(0, 0), objArr53);
                Class<?> cls8 = Class.forName(((String) objArr53[0]).intern());
                Object[] objArr54 = new Object[1];
                s(14 - (ViewConfiguration.getJumpTapTimeout() >> 16), false, "\ufffb\u0004\nￗ\u0006\u0006\u0002\uffff\ufff9\ufff7\n\uffff\u0005\u0004\ufff9\u000b\b\b", ImageFormat.getBitsPerPixel(0) + 19, 164 - Color.red(0), objArr54);
                applicationContext2 = (Context) cls8.getMethod(((String) objArr54[0]).intern(), null).invoke(null, null);
                if (applicationContext2 != null) {
                    if ((applicationContext2 instanceof ContextWrapper) || ((ContextWrapper) applicationContext2).getBaseContext() != null) {
                        applicationContext2 = applicationContext2.getApplicationContext();
                    } else {
                        applicationContext2 = null;
                    }
                }
                Object[] objArr55 = {applicationContext2, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), -434765924};
                Object[] objArr56 = new Object[1];
                s(KeyEvent.normalizeMetaState(0) + 15, false, "\r\u000b\u000b\uffff\f\u0002\u0011ￌ￮\u0013\u0012￢\uffff\u0012\uffff\u0001\r\u000bￌ\uffff\u0011\u0011\uffff\uffff\u0000\n\r\u0017ￌ\u0011\u0003\r\u0011ￌ\uffff\u0001\u0001\u0003\u0011\u0011ￌ\u0001", TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 43, (ViewConfiguration.getTapTimeout() >> 16) + 156, objArr56);
                Class<?> cls9 = Class.forName(((String) objArr56[0]).intern());
                byte[] bArr5 = $$d;
                Object[] objArr57 = new Object[1];
                t((byte) (bArr5[9] - 1), (short) 117, (byte) (-bArr5[c10]), objArr57);
                String str22 = (String) objArr57[0];
                Object[] objArr58 = new Object[1];
                u(Color.rgb(0, 0, 0) - 2087080267, (short) ((SystemClock.elapsedRealtimeNanos() > r9 ? 1 : (SystemClock.elapsedRealtimeNanos() == r9 ? 0 : -1)) - 1), Color.alpha(0) - 2138892581, (byte) View.MeasureSpec.getMode(0), AndroidCharacter.getMirror('0') - 'J', objArr58);
                objArr5 = (Object[]) cls9.getMethod(str22, Class.forName((String) objArr58[0]), cls, cls).invoke(null, objArr55);
                if (applicationContext2 != null) {
                    n = (o + 95) % 128;
                    objE5 = e.e(1251903164);
                    if (objE5 == null) {
                        int iKeyCodeFromString = 1105 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING);
                        int packedPositionChild2 = ExpandableListView.getPackedPositionChild(r9) + 19;
                        char modifierMetaStateMask2 = (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 3187);
                        byte length5 = (byte) $$a.length;
                        byte b42 = (byte) (length5 - 4);
                        Object[] objArr59 = new Object[1];
                        q(length5, b42, b42, objArr59);
                        objE5 = e.a(iKeyCodeFromString, packedPositionChild2, modifierMetaStateMask2, -319111259, false, (String) objArr59[0], null);
                    }
                    ((Field) objE5).set(null, objArr5);
                    try {
                        Long lValueOf7 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        objE6 = e.e(1249132601);
                        if (objE6 == null) {
                            int doubleTapTimeout4 = 1105 - (ViewConfiguration.getDoubleTapTimeout() >> 16);
                            int deadChar = 18 - KeyEvent.getDeadChar(0, 0);
                            char c16 = (char) (3187 - (SystemClock.elapsedRealtimeNanos() > r9 ? 1 : (SystemClock.elapsedRealtimeNanos() == r9 ? 0 : -1)));
                            byte b43 = (byte) ($$b & 3);
                            byte b44 = (byte) (b43 - 1);
                            Object[] objArr60 = new Object[1];
                            q(b43, b44, b44, objArr60);
                            objE6 = e.a(doubleTapTimeout4, deadChar, c16, -334464736, false, (String) objArr60[0], null);
                        }
                        ((Field) objE6).set(null, lValueOf7);
                    } catch (Exception unused5) {
                        throw new RuntimeException();
                    }
                }
                objArr6 = objArr5;
            } else {
                Object objE22 = e.e(1251903164);
                if (objE22 == null) {
                    int trimmedLength2 = 1105 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING);
                    int packedPositionChild3 = 17 - ExpandableListView.getPackedPositionChild(r9);
                    char cAxisFromString = (char) (3185 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING));
                    byte length6 = (byte) $$a.length;
                    byte b45 = (byte) (length6 - 4);
                    Object[] objArr61 = new Object[1];
                    q(length6, b45, b45, objArr61);
                    objE22 = e.a(trimmedLength2, packedPositionChild3, cAxisFromString, -319111259, false, (String) objArr61[0], null);
                }
                Object[] objArr62 = (Object[]) ((Field) objE22).get(null);
                objArr6 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                int i84 = ((int[]) objArr62[0])[0];
                int i85 = ((int[]) objArr62[1])[0];
                String str23 = (String) objArr62[2];
                int iNextInt = new Random().nextInt();
                int i86 = ~iNextInt;
                int i87 = (((((~(i86 | (-196742132))) | ((~((-924455577) | i86)) | 52036240)) * (-397)) - 16946064) + ((iNextInt | (-1017125228)) * 397)) - 434765924;
                int i88 = (i87 << 13) ^ i87;
                int i89 = i88 ^ (i88 >>> 17);
                ((int[]) objArr6[3])[0] = i89 ^ (i89 << 5);
            }
        } else {
            Object[] objArr510 = new Object[1];
            s(25 - View.getDefaultSize(0, 0), true, "\ufffe\u0002\u000f\u0005\ufff1\u0016\u0011\u0006\u0013\u0006\u0011\u0000\uffdeￋ\r\r\ufffeￋ\u0001\u0006\f\u000f\u0001\u000b\ufffe\u0001", 26 - ((Process.getThreadPriority(0) + 20) >> 6), 157 - View.combineMeasuredStates(0, 0), objArr510);
            Class<?> cls10 = Class.forName(((String) objArr510[0]).intern());
            Object[] objArr511 = new Object[1];
            s(14 - (ViewConfiguration.getJumpTapTimeout() >> 16), false, "\ufffb\u0004\nￗ\u0006\u0006\u0002\uffff\ufff9\ufff7\n\uffff\u0005\u0004\ufff9\u000b\b\b", ImageFormat.getBitsPerPixel(0) + 19, 164 - Color.red(0), objArr511);
            applicationContext2 = (Context) cls10.getMethod(((String) objArr511[0]).intern(), null).invoke(null, null);
            if (applicationContext2 != null) {
                if (applicationContext2 instanceof ContextWrapper) {
                    applicationContext2 = applicationContext2.getApplicationContext();
                } else {
                    applicationContext2 = applicationContext2.getApplicationContext();
                }
            }
            Object[] objArr512 = {applicationContext2, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), -434765924};
            Object[] objArr513 = new Object[1];
            s(KeyEvent.normalizeMetaState(0) + 15, false, "\r\u000b\u000b\uffff\f\u0002\u0011ￌ￮\u0013\u0012￢\uffff\u0012\uffff\u0001\r\u000bￌ\uffff\u0011\u0011\uffff\uffff\u0000\n\r\u0017ￌ\u0011\u0003\r\u0011ￌ\uffff\u0001\u0001\u0003\u0011\u0011ￌ\u0001", TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 43, (ViewConfiguration.getTapTimeout() >> 16) + 156, objArr513);
            Class<?> cls11 = Class.forName(((String) objArr513[0]).intern());
            byte[] bArr6 = $$d;
            Object[] objArr514 = new Object[1];
            t((byte) (bArr6[9] - 1), (short) 117, (byte) (-bArr6[c10]), objArr514);
            String str24 = (String) objArr514[0];
            Object[] objArr515 = new Object[1];
            u(Color.rgb(0, 0, 0) - 2087080267, (short) ((SystemClock.elapsedRealtimeNanos() > r9 ? 1 : (SystemClock.elapsedRealtimeNanos() == r9 ? 0 : -1)) - 1), Color.alpha(0) - 2138892581, (byte) View.MeasureSpec.getMode(0), AndroidCharacter.getMirror('0') - 'J', objArr515);
            objArr5 = (Object[]) cls11.getMethod(str24, Class.forName((String) objArr515[0]), cls, cls).invoke(null, objArr512);
            if (applicationContext2 != null) {
                n = (o + 95) % 128;
                objE5 = e.e(1251903164);
                if (objE5 == null) {
                    int iKeyCodeFromString2 = 1105 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING);
                    int packedPositionChild4 = ExpandableListView.getPackedPositionChild(r9) + 19;
                    char modifierMetaStateMask3 = (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 3187);
                    byte length7 = (byte) $$a.length;
                    byte b46 = (byte) (length7 - 4);
                    Object[] objArr516 = new Object[1];
                    q(length7, b46, b46, objArr516);
                    objE5 = e.a(iKeyCodeFromString2, packedPositionChild4, modifierMetaStateMask3, -319111259, false, (String) objArr516[0], null);
                }
                ((Field) objE5).set(null, objArr5);
                Long lValueOf8 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                objE6 = e.e(1249132601);
                if (objE6 == null) {
                    int doubleTapTimeout5 = 1105 - (ViewConfiguration.getDoubleTapTimeout() >> 16);
                    int deadChar2 = 18 - KeyEvent.getDeadChar(0, 0);
                    char c17 = (char) (3187 - (SystemClock.elapsedRealtimeNanos() > r9 ? 1 : (SystemClock.elapsedRealtimeNanos() == r9 ? 0 : -1)));
                    byte b47 = (byte) ($$b & 3);
                    byte b48 = (byte) (b47 - 1);
                    Object[] objArr63 = new Object[1];
                    q(b47, b48, b48, objArr63);
                    objE6 = e.a(doubleTapTimeout5, deadChar2, c17, -334464736, false, (String) objArr63[0], null);
                }
                ((Field) objE6).set(null, lValueOf8);
            }
            objArr6 = objArr5;
        }
        int i90 = ((int[]) objArr6[1])[0];
        int i91 = ((int[]) objArr6[0])[0];
        if (i91 != i90) {
            throw new RuntimeException(String.valueOf(i91));
        }
        Object[] objArr64 = {new int[]{i}, new int[]{i}, str, new int[1]};
        int i92 = ((int[]) objArr6[3])[0];
        int i93 = ((int[]) objArr6[0])[0];
        int i94 = ((int[]) objArr6[1])[0];
        String str25 = (String) objArr6[2];
        int iIdentityHashCode3 = System.identityHashCode(this);
        int i95 = i92 + (-342287066) + (((~((-10488002) | (~iIdentityHashCode3))) | (-717225444)) * (-591)) + ((iIdentityHashCode3 | (-10488002)) * 591);
        int i96 = (i95 << 13) ^ i95;
        int i97 = i96 ^ (i96 >>> 17);
        ((int[]) objArr64[3])[0] = i97 ^ (i97 << 5);
        o = (n + 47) % 128;
        return this.b;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0a36  */
    /* JADX WARN: Code duplicated, block: B:110:0x0a93  */
    /* JADX WARN: Code duplicated, block: B:112:0x0b17  */
    /* JADX WARN: Code duplicated, block: B:114:0x0b1d  */
    /* JADX WARN: Code duplicated, block: B:117:0x0b55  */
    /* JADX WARN: Code duplicated, block: B:119:0x0b5b  */
    /* JADX WARN: Code duplicated, block: B:122:0x0b9e  */
    /* JADX WARN: Code duplicated, block: B:128:0x0c65  */
    /* JADX WARN: Code duplicated, block: B:131:0x0c9d A[Catch: all -> 0x1278, TryCatch #5 {all -> 0x1278, blocks: (B:160:0x0fd4, B:162:0x0ff3, B:163:0x1030, B:129:0x0c81, B:131:0x0c9d, B:132:0x0ce0), top: B:212:0x0c81 }] */
    /* JADX WARN: Code duplicated, block: B:135:0x0cf2  */
    /* JADX WARN: Code duplicated, block: B:136:0x0d24  */
    /* JADX WARN: Code duplicated, block: B:141:0x0d48  */
    /* JADX WARN: Code duplicated, block: B:145:0x0d97  */
    /* JADX WARN: Code duplicated, block: B:146:0x0df7  */
    /* JADX WARN: Code duplicated, block: B:149:0x0e75  */
    /* JADX WARN: Code duplicated, block: B:152:0x0eba  */
    /* JADX WARN: Code duplicated, block: B:159:0x0fb8  */
    /* JADX WARN: Code duplicated, block: B:162:0x0ff3 A[Catch: all -> 0x1278, TryCatch #5 {all -> 0x1278, blocks: (B:160:0x0fd4, B:162:0x0ff3, B:163:0x1030, B:129:0x0c81, B:131:0x0c9d, B:132:0x0ce0), top: B:212:0x0c81 }] */
    /* JADX WARN: Code duplicated, block: B:166:0x1042  */
    /* JADX WARN: Code duplicated, block: B:171:0x109d  */
    /* JADX WARN: Code duplicated, block: B:175:0x10ed  */
    /* JADX WARN: Code duplicated, block: B:177:0x117e  */
    /* JADX WARN: Code duplicated, block: B:189:0x1281  */
    /* JADX WARN: Code duplicated, block: B:191:0x1284  */
    /* JADX WARN: Code duplicated, block: B:57:0x050a  */
    /* JADX WARN: Code duplicated, block: B:59:0x051b  */
    /* JADX WARN: Code duplicated, block: B:74:0x06f8  */
    /* JADX WARN: Code duplicated, block: B:76:0x0776  */
    /* JADX WARN: Code duplicated, block: B:79:0x07bd  */
    /* JADX WARN: Code duplicated, block: B:85:0x089a  */
    /* JADX WARN: Code duplicated, block: B:87:0x0904  */
    /* JADX WARN: Code duplicated, block: B:89:0x0908  */
    /* JADX WARN: Code duplicated, block: B:93:0x0914  */
    /* JADX WARN: Code duplicated, block: B:97:0x09ce  */
    /* JADX WARN: Code duplicated, block: B:99:0x09d7  */
    @Override // com.assaabloy.seos.access.crypto.EccKeyPair
    public EccPublicKey getPublicKey() throws Throwable {
        int i2;
        Object[] objArr;
        char c;
        Class<?>[] clsArr;
        long j2;
        Object[] objArr2;
        int i3;
        int i4;
        Object objE;
        long j3;
        Context applicationContext;
        Object[] objArr3;
        Object objE2;
        Object objE3;
        int i5;
        Object objE4;
        long j4;
        Object objE5;
        Object objE6;
        Object objE7;
        Object[] objArr4;
        Object obj;
        int i10;
        Object obj2;
        int i11;
        Object objE8;
        long j5;
        Object objE9;
        Object objE10;
        Object objE11;
        Object[] objArr5;
        int i12;
        int i13;
        Object objE12;
        Object objE13;
        char c2;
        Object[] objArr6 = new Object[1];
        p(new int[]{710709029, -1421608069, 2130849234, 1532778550, -1823656714, 286748470, -1702130857, -220101601, 2010632844, 481010840, -1833226075, 446113865}, 22 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), objArr6);
        String strIntern = ((String) objArr6[0]).intern();
        Object[] objArr7 = new Object[1];
        p(new int[]{1337643494, 1414732277, -408686202, 1469695423, -141348822, 1796197963, -1782382702, -1558953654}, 14 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), objArr7);
        String strIntern2 = ((String) objArr7[0]).intern();
        Object[] objArr8 = new Object[1];
        p(new int[]{605118783, -1480721119, -308088086, 212340142, -1135004437, -306380308, 1969682826, -2113573566}, Color.green(0) + 16, objArr8);
        String strIntern3 = ((String) objArr8[0]).intern();
        Object[] objArr9 = new Object[1];
        s(Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 5, false, "\uffdd\t\ufffe\uffff\u0003\ufffe\uffff\b\u000e\u0003\u000e\u0013￢\ufffb\r\u0002", 15 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'), 160 - Drawable.resolveOpacity(0, 0), objArr9);
        String strIntern4 = ((String) objArr9[0]).intern();
        Object objE14 = e.e(1248209080);
        if (objE14 == null) {
            int gidForName = Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 1106;
            int jumpTapTimeout = (ViewConfiguration.getJumpTapTimeout() >> 16) + 18;
            char c3 = (char) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 3187);
            byte b = (byte) 0;
            byte b2 = b;
            Object[] objArr10 = new Object[1];
            q(b, b2, b2, objArr10);
            objE14 = e.a(gidForName, jumpTapTimeout, c3, -335408735, false, (String) objArr10[0], null);
        }
        long j10 = ((Field) objE14).getLong(null);
        Class cls = Integer.TYPE;
        if (j10 == -1 || j10 + 1931 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            i2 = 2;
            Object[] objArr11 = new Object[1];
            s(Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 26, true, "\ufffe\u0002\u000f\u0005\ufff1\u0016\u0011\u0006\u0013\u0006\u0011\u0000\uffdeￋ\r\r\ufffeￋ\u0001\u0006\f\u000f\u0001\u000b\ufffe\u0001", TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 27, 157 - (ViewConfiguration.getScrollBarSize() >> 8), objArr11);
            Class<?> cls2 = Class.forName(((String) objArr11[0]).intern());
            Object[] objArr12 = new Object[1];
            s(14 - ExpandableListView.getPackedPositionType(r10), false, "\ufffb\u0004\nￗ\u0006\u0006\u0002\uffff\ufff9\ufff7\n\uffff\u0005\u0004\ufff9\u000b\b\b", 18 - (ExpandableListView.getPackedPositionForGroup(0) > r10 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == r10 ? 0 : -1)), (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 164, objArr12);
            Context applicationContext2 = (Context) cls2.getMethod(((String) objArr12[0]).intern(), null).invoke(null, null);
            if (applicationContext2 != null) {
                applicationContext2 = ((applicationContext2 instanceof ContextWrapper) && ((ContextWrapper) applicationContext2).getBaseContext() == null) ? null : applicationContext2.getApplicationContext();
            }
            try {
                Object[] objArr13 = {applicationContext2, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 0, -1025019392};
                Object[] objArr14 = new Object[1];
                p(new int[]{-159816126, 1340917203, 1109740815, 1045028423, 830879656, -1611092510, 732114150, -961198095, 213040853, -858767744, -695443770, -1755145795, 1704419781, -1640889435, -1786087856, -1032160945, -332897504, 1510042862, -1799206943, -1251878010, -1965696791, 1576878154, -327865282, 526172877, -2055930647, 624394920, -1909170611, 1727102901, 1834331192, -2058107392, -342598451, -1498048727, -1947649733, -1017275848, -1415253105, 1516898304, -889701852, -1716023320, -331534612, 1288793531}, 78 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), objArr14);
                Class<?> cls3 = Class.forName(((String) objArr14[0]).intern());
                byte[] bArr = $$d;
                byte b3 = bArr[12];
                Object[] objArr15 = new Object[1];
                t(b3, (short) (b3 | 113), (byte) (-bArr[112]), objArr15);
                String str = (String) objArr15[0];
                Object[] objArr16 = new Object[1];
                u((-2103857483) - (ViewConfiguration.getScrollBarSize() >> 8), (short) ((Process.getThreadPriority(0) + 20) >> 6), (Process.myPid() >> 22) - 2138892581, (byte) (1 - (SystemClock.elapsedRealtime() > r10 ? 1 : (SystemClock.elapsedRealtime() == r10 ? 0 : -1))), (ViewConfiguration.getGlobalActionKeyTimeout() > r10 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r10 ? 0 : -1)) - 27, objArr16);
                objArr = (Object[]) cls3.getMethod(str, Class.forName((String) objArr16[0]), cls, cls, cls).invoke(null, objArr13);
                if (applicationContext2 != null) {
                    Object objE15 = e.e(1250979643);
                    if (objE15 == null) {
                        int offsetBefore = 1105 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
                        int i14 = (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 17;
                        char c4 = (char) (3186 - (ExpandableListView.getPackedPositionForGroup(0) > r10 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == r10 ? 0 : -1)));
                        byte b4 = (byte) 3;
                        byte b5 = (byte) (b4 - 3);
                        Object[] objArr17 = new Object[1];
                        q(b4, b5, b5, objArr17);
                        objE15 = e.a(offsetBefore, i14, c4, -319531486, false, (String) objArr17[0], null);
                    }
                    ((Field) objE15).set(null, objArr);
                    try {
                        Long lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        Object objE16 = e.e(1248209080);
                        if (objE16 == null) {
                            int maximumFlingVelocity = 1105 - (ViewConfiguration.getMaximumFlingVelocity() >> 16);
                            int doubleTapTimeout = 18 - (ViewConfiguration.getDoubleTapTimeout() >> 16);
                            char cResolveSizeAndState = (char) (3186 - View.resolveSizeAndState(0, 0, 0));
                            byte b10 = (byte) 0;
                            byte b11 = b10;
                            Object[] objArr18 = new Object[1];
                            q(b10, b11, b11, objArr18);
                            objE16 = e.a(maximumFlingVelocity, doubleTapTimeout, cResolveSizeAndState, -335408735, false, (String) objArr18[0], null);
                        }
                        ((Field) objE16).set(null, lValueOf);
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
            o = (n + 97) % 128;
            Object objE17 = e.e(1250979643);
            if (objE17 == null) {
                int i15 = (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 1104;
                int defaultSize = 18 - View.getDefaultSize(0, 0);
                char cNormalizeMetaState = (char) (KeyEvent.normalizeMetaState(0) + 3186);
                byte b12 = (byte) 3;
                i2 = 2;
                byte b13 = (byte) (b12 - 3);
                c2 = 0;
                Object[] objArr19 = new Object[1];
                q(b12, b13, b13, objArr19);
                objE17 = e.a(i15, defaultSize, cNormalizeMetaState, -319531486, false, (String) objArr19[0], null);
            } else {
                c2 = 0;
                i2 = 2;
            }
            Object[] objArr20 = (Object[]) ((Field) objE17).get(null);
            objArr = new Object[4];
            int[] iArr = new int[1];
            objArr[c2] = iArr;
            int[] iArr2 = new int[1];
            objArr[1] = iArr2;
            objArr[r14] = new int[1];
            int i16 = ((int[]) objArr20[c2])[c2];
            int i17 = ((int[]) objArr20[1])[c2];
            String str2 = (String) objArr20[i2];
            iArr[c2] = i16;
            iArr2[c2] = i17;
            objArr[i2] = str2;
            int id = (int) Thread.currentThread().getId();
            int i18 = ~((-424305387) | id);
            int i19 = ~id;
            int i20 = ((((-1727578940) + ((i18 | (~(459269114 | i19))) * (-406))) + ((~((-155861057) | i19)) * (-406))) + (((~(id | (-303408059))) | (~(424305386 | i19))) * 406)) - 1025019392;
            int i21 = (i20 << 13) ^ i20;
            int i22 = i21 ^ (i21 >>> 17);
            ((int[]) objArr[3])[c2] = i22 ^ (i22 << 5);
        }
        if (((int[]) objArr[0])[0] != ((int[]) objArr[1])[0]) {
            throw null;
        }
        Object[] objArr21 = new Object[4];
        objArr21[0] = new int[]{i};
        objArr21[1] = new int[]{i};
        objArr21[3] = new int[1];
        int i23 = ((int[]) objArr[3])[0];
        int i24 = ((int[]) objArr[0])[0];
        int i25 = ((int[]) objArr[1])[0];
        objArr21[i2] = (String) objArr[i2];
        int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
        int i26 = i23 + (((~((-35119369) | iElapsedRealtime)) * 521) - 1120484166) + (((~((~iElapsedRealtime) | (-35119369))) | 289932306) * 521);
        int i27 = (i26 << 13) ^ i26;
        int i28 = i27 ^ (i27 >>> 17);
        ((int[]) objArr21[3])[0] = i28 ^ (i28 << 5);
        int i29 = o + 25;
        n = i29 % 128;
        int i30 = 1250056122;
        try {
            if (i29 % 2 == 0) {
                Object objE18 = e.e(1250056122);
                if (objE18 == null) {
                    int edgeSlop = (ViewConfiguration.getEdgeSlop() >> 16) + 1105;
                    int i31 = (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)) + 17;
                    char cIndexOf = (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 3187);
                    byte b14 = (byte) i2;
                    byte b15 = (byte) (b14 - 2);
                    c = '\t';
                    Object[] objArr22 = new Object[1];
                    q(b14, b15, b15, objArr22);
                    objE18 = e.a(edgeSlop, i31, cIndexOf, -320442717, false, (String) objArr22[0], null);
                } else {
                    c = '\t';
                }
                j2 = ((Field) objE18).getLong(null);
                int i32 = 94 / 0;
                if (j2 != -1) {
                    clsArr = null;
                    if (j2 + 1923 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, clsArr).invoke(clsArr, clsArr)).longValue()) {
                        o = (n + 49) % 128;
                        objE13 = e.e(1255597248);
                        if (objE13 == null) {
                            int modifierMetaStateMask = 1104 - ((byte) KeyEvent.getModifierMetaStateMask());
                            int i33 = 19 - (ViewConfiguration.getGlobalActionKeyTimeout() > r10 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r10 ? 0 : -1));
                            char c5 = (char) (3186 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)));
                            byte b16 = (byte) 0;
                            Object[] objArr23 = new Object[1];
                            q((byte) 8, b16, b16, objArr23);
                            objE13 = e.a(modifierMetaStateMask, i33, c5, -323822119, false, (String) objArr23[0], null);
                        }
                        Object[] objArr24 = (Object[]) ((Field) objE13).get(null);
                        objArr2 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                        int i34 = ((int[]) objArr24[0])[0];
                        int i35 = ((int[]) objArr24[1])[0];
                        String str3 = (String) objArr24[2];
                        int iIdentityHashCode = System.identityHashCode(this);
                        int i36 = ~iIdentityHashCode;
                        int i37 = (((482517359 + (((~((-246955916) | iIdentityHashCode)) | (~((-480757530) | i36))) * 217)) + (((~(iIdentityHashCode | (-480757530))) | 211814153) * 217)) + (((~((-246955916) | i36)) | 480757529) * 217)) - 736592871;
                        int i38 = (i37 << 13) ^ i37;
                        int i39 = i38 ^ (i38 >>> 17);
                        ((int[]) objArr2[3])[0] = i39 ^ (i39 << 5);
                    }
                }
                i3 = ((int[]) objArr2[1])[0];
                i4 = ((int[]) objArr2[0])[0];
                if (i4 != i3) {
                    new ArrayList().add((String) objArr2[2]);
                    throw new RuntimeException(String.valueOf(i4));
                }
                Object[] objArr25 = {new int[]{i}, new int[]{i}, str, new int[1]};
                int i40 = ((int[]) objArr2[3])[0];
                int i41 = ((int[]) objArr2[0])[0];
                int i42 = ((int[]) objArr2[1])[0];
                String str4 = (String) objArr2[2];
                int iIdentityHashCode2 = System.identityHashCode(this);
                int i43 = i40 + 1985365444 + (((-77586579) | iIdentityHashCode2) * 376) + (((~((~iIdentityHashCode2) | 402289417)) | (-402650012)) * (-376)) + (((~(iIdentityHashCode2 | (-402289418))) | 325424027) * 376);
                int i44 = (i43 << 13) ^ i43;
                int i45 = i44 ^ (i44 >>> 17);
                ((int[]) objArr25[3])[0] = i45 ^ (i45 << 5);
                n = (o + 95) % 128;
                objE = e.e(1249132601);
                if (objE == null) {
                    int iNormalizeMetaState = KeyEvent.normalizeMetaState(0) + 1105;
                    int iCombineMeasuredStates = View.combineMeasuredStates(0, 0) + 18;
                    char c10 = (char) ((SystemClock.uptimeMillis() > r10 ? 1 : (SystemClock.uptimeMillis() == r10 ? 0 : -1)) + 3185);
                    byte b17 = (byte) ($$b & 3);
                    byte b18 = (byte) (b17 - 1);
                    Object[] objArr26 = new Object[1];
                    q(b17, b18, b18, objArr26);
                    objE = e.a(iNormalizeMetaState, iCombineMeasuredStates, c10, -334464736, false, (String) objArr26[0], null);
                }
                j3 = ((Field) objE).getLong(null);
                if (j3 != -1 || j3 + 1865 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                    Object[] objArr27 = new Object[1];
                    s(25 - (ViewConfiguration.getLongPressTimeout() >> 16), true, "\ufffe\u0002\u000f\u0005\ufff1\u0016\u0011\u0006\u0013\u0006\u0011\u0000\uffdeￋ\r\r\ufffeￋ\u0001\u0006\f\u000f\u0001\u000b\ufffe\u0001", 27 - (SystemClock.uptimeMillis() > r10 ? 1 : (SystemClock.uptimeMillis() == r10 ? 0 : -1)), 157 - (ViewConfiguration.getEdgeSlop() >> 16), objArr27);
                    Class<?> cls4 = Class.forName(((String) objArr27[0]).intern());
                    Object[] objArr28 = new Object[1];
                    s(14 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0), false, "\ufffb\u0004\nￗ\u0006\u0006\u0002\uffff\ufff9\ufff7\n\uffff\u0005\u0004\ufff9\u000b\b\b", ExpandableListView.getPackedPositionGroup(r10) + 18, TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 164, objArr28);
                    applicationContext = (Context) cls4.getMethod(((String) objArr28[0]).intern(), null).invoke(null, null);
                    if (applicationContext != null) {
                        if ((applicationContext instanceof ContextWrapper) || ((ContextWrapper) applicationContext).getBaseContext() != null) {
                            applicationContext = applicationContext.getApplicationContext();
                        } else {
                            applicationContext = null;
                        }
                    }
                    Object[] objArr29 = {applicationContext, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), -1844026262};
                    byte[] bArr2 = $$d;
                    Object[] objArr30 = new Object[1];
                    t((byte) (bArr2[c] - 1), (short) 157, bArr2[4], objArr30);
                    Class<?> cls5 = Class.forName((String) objArr30[0]);
                    byte b19 = (byte) (bArr2[r12] - 1);
                    Object[] objArr31 = new Object[1];
                    t(b19, (short) (b19 | 24), (byte) (-bArr2[112]), objArr31);
                    String str5 = (String) objArr31[0];
                    Object[] objArr32 = new Object[1];
                    u((Process.myPid() >> 22) - 2103857483, (short) TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) - 2138892581, (byte) (1 - (SystemClock.elapsedRealtime() > r10 ? 1 : (SystemClock.elapsedRealtime() == r10 ? 0 : -1))), (-26) - KeyEvent.getDeadChar(0, 0), objArr32);
                    objArr3 = (Object[]) cls5.getMethod(str5, Class.forName((String) objArr32[0]), cls, cls).invoke(null, objArr29);
                    if (applicationContext != null) {
                        objE2 = e.e(1251903164);
                        if (objE2 == null) {
                            int offsetBefore2 = TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 1105;
                            int offsetBefore3 = 18 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
                            char c11 = (char) (3187 - (ViewConfiguration.getZoomControlsTimeout() > r10 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == r10 ? 0 : -1)));
                            byte length = (byte) $$a.length;
                            byte b20 = (byte) (length - 4);
                            Object[] objArr33 = new Object[1];
                            q(length, b20, b20, objArr33);
                            objE2 = e.a(offsetBefore2, offsetBefore3, c11, -319111259, false, (String) objArr33[0], null);
                        }
                        ((Field) objE2).set(null, objArr3);
                        try {
                            Long lValueOf2 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                            objE3 = e.e(1249132601);
                            if (objE3 == null) {
                                int iAlpha = Color.alpha(0) + 1105;
                                int mirror = AndroidCharacter.getMirror('0') - 30;
                                char scrollDefaultDelay = (char) (3186 - (ViewConfiguration.getScrollDefaultDelay() >> 16));
                                byte b21 = (byte) ($$b & 3);
                                byte b22 = (byte) (b21 - 1);
                                Object[] objArr34 = new Object[1];
                                q(b21, b22, b22, objArr34);
                                objE3 = e.a(iAlpha, mirror, scrollDefaultDelay, -334464736, false, (String) objArr34[0], null);
                            }
                            ((Field) objE3).set(null, lValueOf2);
                        } catch (Exception unused2) {
                            throw new RuntimeException();
                        }
                    }
                } else {
                    Object objE19 = e.e(1251903164);
                    if (objE19 == null) {
                        int i46 = 1106 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                        int keyRepeatDelay = (ViewConfiguration.getKeyRepeatDelay() >> 16) + 18;
                        char doubleTapTimeout2 = (char) ((ViewConfiguration.getDoubleTapTimeout() >> 16) + 3186);
                        byte length2 = (byte) $$a.length;
                        byte b23 = (byte) (length2 - 4);
                        Object[] objArr35 = new Object[1];
                        q(length2, b23, b23, objArr35);
                        objE19 = e.a(i46, keyRepeatDelay, doubleTapTimeout2, -319111259, false, (String) objArr35[0], null);
                    }
                    Object[] objArr36 = (Object[]) ((Field) objE19).get(null);
                    objArr3 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                    int i47 = ((int[]) objArr36[0])[0];
                    int i48 = ((int[]) objArr36[1])[0];
                    String str6 = (String) objArr36[2];
                    int iIdentityHashCode3 = System.identityHashCode(this);
                    int i49 = (-359689632) + (((~((-599529722) | iIdentityHashCode3)) | 538710096 | (~(128183723 | iIdentityHashCode3))) * (-754));
                    int i50 = ~((-538710097) | iIdentityHashCode3);
                    int i51 = ~iIdentityHashCode3;
                    int i52 = ((i49 + ((i50 | (~(666893819 | i51))) * (-754))) + ((i51 | (-599529722)) * 754)) - 1844026262;
                    int i53 = (i52 << 13) ^ i52;
                    int i54 = i53 ^ (i53 >>> 17);
                    ((int[]) objArr3[3])[0] = i54 ^ (i54 << 5);
                }
                if (((int[]) objArr3[0])[0] != ((int[]) objArr3[1])[0]) {
                    throw null;
                }
                Object[] objArr37 = {new int[]{i}, new int[]{i}, str, new int[1]};
                int i55 = ((int[]) objArr3[3])[0];
                int i56 = ((int[]) objArr3[0])[0];
                int i57 = ((int[]) objArr3[1])[0];
                String str7 = (String) objArr3[2];
                int iNextInt = new Random().nextInt(540617773);
                int i58 = ~iNextInt;
                int i59 = i55 + (-1656574236) + ((~(596073084 | i58)) * (-560)) + ((~(iNextInt | (-72918017))) * (-560)) + (((~(131640360 | i58)) | 537350740) * 560);
                int i60 = (i59 << 13) ^ i59;
                int i61 = i60 ^ (i60 >>> 17);
                ((int[]) objArr37[3])[0] = i61 ^ (i61 << 5);
                i5 = n + 17;
                o = i5 % 128;
                if (i5 % 2 != 0) {
                    objE12 = e.e(-1809090998);
                    if (objE12 == null) {
                        int i62 = (SystemClock.elapsedRealtime() > r10 ? 1 : (SystemClock.elapsedRealtime() == r10 ? 0 : -1)) + 1292;
                        int i63 = 20 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1));
                        char cCombineMeasuredStates = (char) View.combineMeasuredStates(0, 0);
                        byte length3 = (byte) $$a.length;
                        byte b24 = (byte) (length3 - 4);
                        Object[] objArr38 = new Object[1];
                        q(length3, b24, b24, objArr38);
                        objE12 = e.a(i62, i63, cCombineMeasuredStates, 844058451, false, (String) objArr38[0], null);
                    }
                    ((Field) objE12).getLong(null);
                    throw null;
                }
                objE4 = e.e(-1809090998);
                if (objE4 == null) {
                    int doubleTapTimeout3 = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 1293;
                    int i64 = 20 - (Process.getElapsedCpuTime() > r10 ? 1 : (Process.getElapsedCpuTime() == r10 ? 0 : -1));
                    char cResolveSizeAndState2 = (char) View.resolveSizeAndState(0, 0, 0);
                    byte length4 = (byte) $$a.length;
                    byte b25 = (byte) (length4 - 4);
                    Object[] objArr39 = new Object[1];
                    q(length4, b25, b25, objArr39);
                    objE4 = e.a(doubleTapTimeout3, i64, cResolveSizeAndState2, 844058451, false, (String) objArr39[0], null);
                }
                j4 = ((Field) objE4).getLong(null);
                if (j4 != -1 || j4 + 1895 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                    try {
                        Object[] objArr40 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), -1898305823};
                        objE5 = e.e(1971195958);
                        if (objE5 == null) {
                            int i65 = (ViewConfiguration.getGlobalActionKeyTimeout() > r10 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r10 ? 0 : -1)) + 1292;
                            int maximumDrawingCacheSize = (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 19;
                            char cLastIndexOf = (char) ((-1) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0));
                            byte b26 = (byte) ($$b & 3);
                            byte b27 = (byte) (b26 - 1);
                            Object[] objArr41 = new Object[1];
                            q(b26, b27, b27, objArr41);
                            objE5 = e.a(i65, maximumDrawingCacheSize, cLastIndexOf, -753260241, false, (String) objArr41[0], new Class[]{cls, cls});
                        }
                        Object[] objArr42 = (Object[]) ((Method) objE5).invoke(null, objArr40);
                        objE6 = e.e(-1812785082);
                        if (objE6 == null) {
                            int iResolveSizeAndState = 1293 - View.resolveSizeAndState(0, 0, 0);
                            int iBlue = 19 - Color.blue(0);
                            char cCombineMeasuredStates2 = (char) View.combineMeasuredStates(0, 0);
                            byte b28 = (byte) 0;
                            byte b29 = b28;
                            Object[] objArr43 = new Object[1];
                            q(b28, b29, b29, objArr43);
                            objE6 = e.a(iResolveSizeAndState, iBlue, cCombineMeasuredStates2, 899096927, false, (String) objArr43[0], null);
                        }
                        ((Field) objE6).set(null, objArr42);
                        try {
                            Long lValueOf3 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                            objE7 = e.e(-1809090998);
                            if (objE7 == null) {
                                int absoluteGravity = Gravity.getAbsoluteGravity(0, 0) + 1293;
                                int iCombineMeasuredStates2 = View.combineMeasuredStates(0, 0) + 19;
                                char cCombineMeasuredStates3 = (char) View.combineMeasuredStates(0, 0);
                                byte length5 = (byte) $$a.length;
                                byte b30 = (byte) (length5 - 4);
                                Object[] objArr44 = new Object[1];
                                q(length5, b30, b30, objArr44);
                                objE7 = e.a(absoluteGravity, iCombineMeasuredStates2, cCombineMeasuredStates3, 844058451, false, (String) objArr44[0], null);
                            }
                            ((Field) objE7).set(null, lValueOf3);
                            objArr4 = objArr42;
                        } catch (Exception unused3) {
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
                    o = (n + 25) % 128;
                    Object objE20 = e.e(-1812785082);
                    if (objE20 == null) {
                        int edgeSlop2 = 1293 - (ViewConfiguration.getEdgeSlop() >> 16);
                        int minimumFlingVelocity = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 19;
                        char c12 = (char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 1);
                        byte b31 = (byte) 0;
                        byte b32 = b31;
                        Object[] objArr45 = new Object[1];
                        q(b31, b32, b32, objArr45);
                        objE20 = e.a(edgeSlop2, minimumFlingVelocity, c12, 899096927, false, (String) objArr45[0], null);
                    }
                    Object[] objArr46 = (Object[]) ((Field) objE20).get(null);
                    objArr4 = new Object[]{new int[]{i}, new int[]{i}, new int[1]};
                    int i66 = ((int[]) objArr46[0])[0];
                    int i67 = ((int[]) objArr46[1])[0];
                    int i68 = ~((~((int) Process.getElapsedCpuTime())) | 355697134);
                    int i69 = ((((270762368 | i68) * (-374)) + 1363565752) + ((i68 | 84934766) * 374)) - 1898305823;
                    int i70 = (i69 << 13) ^ i69;
                    int i71 = i70 ^ (i70 >>> 17);
                    ((int[]) objArr4[2])[0] = i71 ^ (i71 << 5);
                }
                obj = objArr4[1];
                i10 = ((int[]) obj)[0];
                obj2 = objArr4[0];
                i11 = ((int[]) obj2)[0];
                if (i11 == i10) {
                    Object[] objArr47 = {new int[1], new int[1], new int[1]};
                    int i72 = ((int[]) objArr4[2])[0];
                    int i73 = ((int[]) obj2)[0];
                    int i74 = ((int[]) obj)[0];
                    ((int[]) objArr47[0])[0] = i73;
                    ((int[]) objArr47[1])[0] = i74;
                    int iMyTid = Process.myTid();
                    int i75 = i72 + 1377925360 + (((-538183681) | iMyTid) * (-627)) + (((~((-40608827) | iMyTid)) | 542910514) * (-627)) + (((~(iMyTid | 542910514)) | (~((~iMyTid) | 40608826))) * 627);
                    int i76 = (i75 << 13) ^ i75;
                    int i77 = i76 ^ (i76 >>> 17);
                    ((int[]) objArr47[2])[0] = i77 ^ (i77 << 5);
                } else {
                    Toast.makeText((Context) null, i11 / (((i11 - 1) * i11) % 2), 0).show();
                    Object[] objArr48 = {new int[1], new int[1], new int[1]};
                    int i78 = ((int[]) objArr4[2])[0];
                    int i79 = ((int[]) objArr4[0])[0];
                    int i80 = ((int[]) objArr4[1])[0];
                    ((int[]) objArr48[0])[0] = i79;
                    ((int[]) objArr48[1])[0] = i80;
                    int i81 = (int) Runtime.getRuntime().totalMemory();
                    int i82 = i78 + (-1135646916) + (((~(i81 | 229182824)) | (-354336517)) * (-668)) + ((229182824 | (~((-354336517) | i81))) * 1336) + ((i81 | (-269922821)) * 668);
                    int i83 = (i82 << 13) ^ i82;
                    int i84 = i83 ^ (i83 >>> 17);
                    ((int[]) objArr48[2])[0] = i84 ^ (i84 << 5);
                }
                objE8 = e.e(-985596756);
                if (objE8 == null) {
                    int windowTouchSlop = (ViewConfiguration.getWindowTouchSlop() >> 8) + 1217;
                    int fadingEdgeLength = 19 - (ViewConfiguration.getFadingEdgeLength() >> 16);
                    char scrollBarSize = (char) (ViewConfiguration.getScrollBarSize() >> 8);
                    byte b33 = (byte) 0;
                    byte b34 = b33;
                    Object[] objArr49 = new Object[1];
                    q(b33, b34, b34, objArr49);
                    objE8 = e.a(windowTouchSlop, fadingEdgeLength, scrollBarSize, 1663354293, false, (String) objArr49[0], null);
                }
                j5 = ((Field) objE8).getLong(null);
                if (j5 != -1 || j5 + 1898 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                    Object[] objArr50 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 0, 1839082870};
                    objE9 = e.e(249143945);
                    if (objE9 == null) {
                        int trimmedLength = 1217 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING);
                        int iResolveOpacity = Drawable.resolveOpacity(0, 0) + 19;
                        char cIndexOf2 = (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 1);
                        byte b35 = (byte) ($$b & 3);
                        byte b36 = (byte) (b35 - 1);
                        Object[] objArr51 = new Object[1];
                        q(b35, b36, b36, objArr51);
                        objE9 = e.a(trimmedLength, iResolveOpacity, cIndexOf2, -1463968880, false, (String) objArr51[0], new Class[]{cls, cls, cls});
                    }
                    Object[] objArr52 = (Object[]) ((Method) objE9).invoke(null, objArr50);
                    objE10 = e.e(-981902672);
                    if (objE10 == null) {
                        int i85 = 1218 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
                        int iIndexOf = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 19;
                        char c13 = (char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0 ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0 ? 0 : -1));
                        byte length6 = (byte) $$a.length;
                        byte b37 = (byte) (length6 - 4);
                        Object[] objArr53 = new Object[1];
                        q(length6, b37, b37, objArr53);
                        objE10 = e.a(i85, iIndexOf, c13, 1662870441, false, (String) objArr53[0], null);
                    }
                    ((Field) objE10).set(null, objArr52);
                    try {
                        Long lValueOf4 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        objE11 = e.e(-985596756);
                        if (objE11 == null) {
                            int i86 = 1218 - (ViewConfiguration.getGlobalActionKeyTimeout() > r10 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r10 ? 0 : -1));
                            int threadPriority = ((Process.getThreadPriority(0) + 20) >> 6) + 19;
                            char c14 = (char) (1 - (ViewConfiguration.getGlobalActionKeyTimeout() > r10 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r10 ? 0 : -1)));
                            byte b38 = (byte) 0;
                            byte b39 = b38;
                            Object[] objArr54 = new Object[1];
                            q(b38, b39, b39, objArr54);
                            objE11 = e.a(i86, threadPriority, c14, 1663354293, false, (String) objArr54[0], null);
                        }
                        ((Field) objE11).set(null, lValueOf4);
                        objArr5 = objArr52;
                    } catch (Exception unused4) {
                        throw new RuntimeException();
                    }
                } else {
                    n = (o + 69) % 128;
                    Object objE21 = e.e(-981902672);
                    if (objE21 == null) {
                        int iAxisFromString = MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 1218;
                        int iKeyCodeFromString = KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 19;
                        char windowTouchSlop2 = (char) (ViewConfiguration.getWindowTouchSlop() >> 8);
                        byte length7 = (byte) $$a.length;
                        byte b40 = (byte) (length7 - 4);
                        Object[] objArr55 = new Object[1];
                        q(length7, b40, b40, objArr55);
                        objE21 = e.a(iAxisFromString, iKeyCodeFromString, windowTouchSlop2, 1662870441, false, (String) objArr55[0], null);
                    }
                    Object[] objArr56 = (Object[]) ((Field) objE21).get(null);
                    objArr5 = new Object[10];
                    objArr5[4] = new int[]{i};
                    objArr5[8] = new int[]{i};
                    objArr5[c] = new int[1];
                    int i87 = ((int[]) objArr56[4])[0];
                    int i88 = ((int[]) objArr56[8])[0];
                    String str8 = (String) objArr56[r12];
                    String str9 = (String) objArr56[3];
                    String str10 = (String) objArr56[7];
                    String str11 = (String) objArr56[1];
                    String str12 = (String) objArr56[0];
                    String str13 = (String) objArr56[6];
                    String str14 = (String) objArr56[2];
                    objArr5[5] = str8;
                    objArr5[3] = str9;
                    objArr5[7] = str10;
                    objArr5[1] = str11;
                    objArr5[0] = str12;
                    objArr5[6] = str13;
                    objArr5[2] = str14;
                    int iActiveCount = Thread.activeCount();
                    int i89 = ((~(iActiveCount | (-2306062))) * 420) + 548114158 + (((~((~iActiveCount) | (-2306062))) | 990675088) * 420) + 1839082870;
                    int i90 = (i89 << 13) ^ i89;
                    int i91 = i90 ^ (i90 >>> 17);
                    ((int[]) objArr5[c])[0] = i91 ^ (i91 << 5);
                    o = (n + 113) % 128;
                }
                i12 = ((int[]) objArr5[8])[0];
                i13 = ((int[]) objArr5[4])[0];
                if (i13 == i12) {
                    Object[] objArr57 = new Object[10];
                    objArr57[4] = new int[]{i};
                    objArr57[8] = new int[]{i};
                    objArr57[c] = new int[1];
                    int i92 = ((int[]) objArr5[c])[0];
                    int i93 = ((int[]) objArr5[4])[0];
                    int i94 = ((int[]) objArr5[8])[0];
                    String str15 = (String) objArr5[r12];
                    String str16 = (String) objArr5[3];
                    String str17 = (String) objArr5[7];
                    String str18 = (String) objArr5[1];
                    String str19 = (String) objArr5[0];
                    String str20 = (String) objArr5[6];
                    String str21 = (String) objArr5[2];
                    objArr57[r12] = str15;
                    objArr57[3] = str16;
                    objArr57[7] = str17;
                    objArr57[1] = str18;
                    objArr57[0] = str19;
                    objArr57[6] = str20;
                    objArr57[2] = str21;
                    int iIdentityHashCode4 = System.identityHashCode(this);
                    int i95 = 241466290 + ((~(iIdentityHashCode4 | 959732106)) * 216);
                    int i96 = ~iIdentityHashCode4;
                    int i97 = i92 + i95 + (((-8431217) | i96) * (-216)) + (((~(i96 | 959732106)) | 28636920) * 216);
                    int i98 = (i97 << 13) ^ i97;
                    int i99 = i98 ^ (i98 >>> 17);
                    ((int[]) objArr57[c])[0] = i99 ^ (i99 << 5);
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add((String) objArr5[r12]);
                    arrayList.add((String) objArr5[3]);
                    arrayList.add((String) objArr5[7]);
                    arrayList.add((String) objArr5[1]);
                    arrayList.add((String) objArr5[0]);
                    arrayList.add((String) objArr5[6]);
                    arrayList.add((String) objArr5[2]);
                    int[] iArr3 = new int[i13];
                    int i100 = i13 - 1;
                    iArr3[i100] = 1;
                    Toast.makeText((Context) null, iArr3[((i13 * i100) % 2) - 1], 1).show();
                    Object[] objArr58 = new Object[10];
                    objArr58[4] = new int[]{i};
                    objArr58[8] = new int[]{i};
                    objArr58[c] = new int[1];
                    int i101 = ((int[]) objArr5[c])[0];
                    int i102 = ((int[]) objArr5[4])[0];
                    int i103 = ((int[]) objArr5[8])[0];
                    String str22 = (String) objArr5[r12];
                    String str23 = (String) objArr5[3];
                    String str24 = (String) objArr5[7];
                    String str25 = (String) objArr5[1];
                    String str26 = (String) objArr5[0];
                    String str27 = (String) objArr5[6];
                    String str28 = (String) objArr5[2];
                    objArr58[r12] = str22;
                    objArr58[3] = str23;
                    objArr58[7] = str24;
                    objArr58[1] = str25;
                    objArr58[0] = str26;
                    objArr58[6] = str27;
                    objArr58[2] = str28;
                    int iMyUid = Process.myUid();
                    int i104 = ~iMyUid;
                    int i105 = i101 + (-2102347574) + (((~(934891394 | i104)) | 53477632) * 220) + (((~(i104 | 61950850)) | 926418176) * (-440)) + ((iMyUid | 934891394) * 220);
                    int i106 = (i105 << 13) ^ i105;
                    int i107 = i106 ^ (i106 >>> 17);
                    ((int[]) objArr58[c])[0] = i107 ^ (i107 << 5);
                }
                return this.c;
            }
            i30 = 1250056122;
            c = '\t';
            Object objE22 = e.e(1250056122);
            if (objE22 == null) {
                int i108 = (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 1104;
                int iCombineMeasuredStates3 = View.combineMeasuredStates(0, 0) + 18;
                char c15 = (char) ((CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 3186);
                byte b41 = (byte) 2;
                byte b42 = (byte) (b41 - 2);
                Object[] objArr59 = new Object[1];
                q(b41, b42, b42, objArr59);
                objE22 = e.a(i108, iCombineMeasuredStates3, c15, -320442717, false, (String) objArr59[0], null);
            }
            clsArr = null;
            j2 = ((Field) objE22).getLong(null);
            if (j2 != -1) {
                if (j2 + 1923 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, clsArr).invoke(clsArr, clsArr)).longValue()) {
                    o = (n + 49) % 128;
                    objE13 = e.e(1255597248);
                    if (objE13 == null) {
                        int modifierMetaStateMask2 = 1104 - ((byte) KeyEvent.getModifierMetaStateMask());
                        int i310 = 19 - (ViewConfiguration.getGlobalActionKeyTimeout() > r10 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r10 ? 0 : -1));
                        char c16 = (char) (3186 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)));
                        byte b110 = (byte) 0;
                        Object[] objArr210 = new Object[1];
                        q((byte) 8, b110, b110, objArr210);
                        objE13 = e.a(modifierMetaStateMask2, i310, c16, -323822119, false, (String) objArr210[0], null);
                    }
                    Object[] objArr211 = (Object[]) ((Field) objE13).get(null);
                    objArr2 = new Object[]{new int[]{i34}, new int[]{i35}, str3, new int[1]};
                    int i311 = ((int[]) objArr211[0])[0];
                    int i312 = ((int[]) objArr211[1])[0];
                    String str29 = (String) objArr211[2];
                    int iIdentityHashCode5 = System.identityHashCode(this);
                    int i313 = ~iIdentityHashCode5;
                    int i314 = (((482517359 + (((~((-246955916) | iIdentityHashCode5)) | (~((-480757530) | i313))) * 217)) + (((~(iIdentityHashCode5 | (-480757530))) | 211814153) * 217)) + (((~((-246955916) | i313)) | 480757529) * 217)) - 736592871;
                    int i315 = (i314 << 13) ^ i314;
                    int i316 = i315 ^ (i315 >>> 17);
                    ((int[]) objArr2[3])[0] = i316 ^ (i316 << 5);
                }
            }
            i3 = ((int[]) objArr2[1])[0];
            i4 = ((int[]) objArr2[0])[0];
            if (i4 != i3) {
                new ArrayList().add((String) objArr2[2]);
                throw new RuntimeException(String.valueOf(i4));
            }
            Object[] objArr212 = {new int[]{i41}, new int[]{i42}, str4, new int[1]};
            int i410 = ((int[]) objArr2[3])[0];
            int i411 = ((int[]) objArr2[0])[0];
            int i412 = ((int[]) objArr2[1])[0];
            String str30 = (String) objArr2[2];
            int iIdentityHashCode6 = System.identityHashCode(this);
            int i413 = i410 + 1985365444 + (((-77586579) | iIdentityHashCode6) * 376) + (((~((~iIdentityHashCode6) | 402289417)) | (-402650012)) * (-376)) + (((~(iIdentityHashCode6 | (-402289418))) | 325424027) * 376);
            int i414 = (i413 << 13) ^ i413;
            int i415 = i414 ^ (i414 >>> 17);
            ((int[]) objArr212[3])[0] = i415 ^ (i415 << 5);
            n = (o + 95) % 128;
            objE = e.e(1249132601);
            if (objE == null) {
                int iNormalizeMetaState2 = KeyEvent.normalizeMetaState(0) + 1105;
                int iCombineMeasuredStates4 = View.combineMeasuredStates(0, 0) + 18;
                char c17 = (char) ((SystemClock.uptimeMillis() > r10 ? 1 : (SystemClock.uptimeMillis() == r10 ? 0 : -1)) + 3185);
                byte b111 = (byte) ($$b & 3);
                byte b112 = (byte) (b111 - 1);
                Object[] objArr213 = new Object[1];
                q(b111, b112, b112, objArr213);
                objE = e.a(iNormalizeMetaState2, iCombineMeasuredStates4, c17, -334464736, false, (String) objArr213[0], null);
            }
            j3 = ((Field) objE).getLong(null);
            if (j3 != -1) {
                Object[] objArr214 = new Object[1];
                s(25 - (ViewConfiguration.getLongPressTimeout() >> 16), true, "\ufffe\u0002\u000f\u0005\ufff1\u0016\u0011\u0006\u0013\u0006\u0011\u0000\uffdeￋ\r\r\ufffeￋ\u0001\u0006\f\u000f\u0001\u000b\ufffe\u0001", 27 - (SystemClock.uptimeMillis() > r10 ? 1 : (SystemClock.uptimeMillis() == r10 ? 0 : -1)), 157 - (ViewConfiguration.getEdgeSlop() >> 16), objArr214);
                Class<?> cls6 = Class.forName(((String) objArr214[0]).intern());
                Object[] objArr215 = new Object[1];
                s(14 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0), false, "\ufffb\u0004\nￗ\u0006\u0006\u0002\uffff\ufff9\ufff7\n\uffff\u0005\u0004\ufff9\u000b\b\b", ExpandableListView.getPackedPositionGroup(r10) + 18, TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 164, objArr215);
                applicationContext = (Context) cls6.getMethod(((String) objArr215[0]).intern(), null).invoke(null, null);
                if (applicationContext != null) {
                    if (applicationContext instanceof ContextWrapper) {
                        applicationContext = applicationContext.getApplicationContext();
                    } else {
                        applicationContext = applicationContext.getApplicationContext();
                    }
                }
                Object[] objArr216 = {applicationContext, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), -1844026262};
                byte[] bArr3 = $$d;
                Object[] objArr310 = new Object[1];
                t((byte) (bArr3[c] - 1), (short) 157, bArr3[4], objArr310);
                Class<?> cls7 = Class.forName((String) objArr310[0]);
                byte b113 = (byte) (bArr3[r12] - 1);
                Object[] objArr311 = new Object[1];
                t(b113, (short) (b113 | 24), (byte) (-bArr3[112]), objArr311);
                String str31 = (String) objArr311[0];
                Object[] objArr312 = new Object[1];
                u((Process.myPid() >> 22) - 2103857483, (short) TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) - 2138892581, (byte) (1 - (SystemClock.elapsedRealtime() > r10 ? 1 : (SystemClock.elapsedRealtime() == r10 ? 0 : -1))), (-26) - KeyEvent.getDeadChar(0, 0), objArr312);
                objArr3 = (Object[]) cls7.getMethod(str31, Class.forName((String) objArr312[0]), cls, cls).invoke(null, objArr216);
                if (applicationContext != null) {
                    objE2 = e.e(1251903164);
                    if (objE2 == null) {
                        int offsetBefore4 = TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 1105;
                        int offsetBefore5 = 18 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
                        char c18 = (char) (3187 - (ViewConfiguration.getZoomControlsTimeout() > r10 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == r10 ? 0 : -1)));
                        byte length8 = (byte) $$a.length;
                        byte b210 = (byte) (length8 - 4);
                        Object[] objArr313 = new Object[1];
                        q(length8, b210, b210, objArr313);
                        objE2 = e.a(offsetBefore4, offsetBefore5, c18, -319111259, false, (String) objArr313[0], null);
                    }
                    ((Field) objE2).set(null, objArr3);
                    Long lValueOf5 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    objE3 = e.e(1249132601);
                    if (objE3 == null) {
                        int iAlpha2 = Color.alpha(0) + 1105;
                        int mirror2 = AndroidCharacter.getMirror('0') - 30;
                        char scrollDefaultDelay2 = (char) (3186 - (ViewConfiguration.getScrollDefaultDelay() >> 16));
                        byte b211 = (byte) ($$b & 3);
                        byte b212 = (byte) (b211 - 1);
                        Object[] objArr314 = new Object[1];
                        q(b211, b212, b212, objArr314);
                        objE3 = e.a(iAlpha2, mirror2, scrollDefaultDelay2, -334464736, false, (String) objArr314[0], null);
                    }
                    ((Field) objE3).set(null, lValueOf5);
                }
            } else {
                Object[] objArr217 = new Object[1];
                s(25 - (ViewConfiguration.getLongPressTimeout() >> 16), true, "\ufffe\u0002\u000f\u0005\ufff1\u0016\u0011\u0006\u0013\u0006\u0011\u0000\uffdeￋ\r\r\ufffeￋ\u0001\u0006\f\u000f\u0001\u000b\ufffe\u0001", 27 - (SystemClock.uptimeMillis() > r10 ? 1 : (SystemClock.uptimeMillis() == r10 ? 0 : -1)), 157 - (ViewConfiguration.getEdgeSlop() >> 16), objArr217);
                Class<?> cls8 = Class.forName(((String) objArr217[0]).intern());
                Object[] objArr218 = new Object[1];
                s(14 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0), false, "\ufffb\u0004\nￗ\u0006\u0006\u0002\uffff\ufff9\ufff7\n\uffff\u0005\u0004\ufff9\u000b\b\b", ExpandableListView.getPackedPositionGroup(r10) + 18, TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 164, objArr218);
                applicationContext = (Context) cls8.getMethod(((String) objArr218[0]).intern(), null).invoke(null, null);
                if (applicationContext != null) {
                    if (applicationContext instanceof ContextWrapper) {
                        applicationContext = applicationContext.getApplicationContext();
                    } else {
                        applicationContext = applicationContext.getApplicationContext();
                    }
                }
                Object[] objArr219 = {applicationContext, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), -1844026262};
                byte[] bArr4 = $$d;
                Object[] objArr315 = new Object[1];
                t((byte) (bArr4[c] - 1), (short) 157, bArr4[4], objArr315);
                Class<?> cls9 = Class.forName((String) objArr315[0]);
                byte b114 = (byte) (bArr4[r12] - 1);
                Object[] objArr316 = new Object[1];
                t(b114, (short) (b114 | 24), (byte) (-bArr4[112]), objArr316);
                String str32 = (String) objArr316[0];
                Object[] objArr317 = new Object[1];
                u((Process.myPid() >> 22) - 2103857483, (short) TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) - 2138892581, (byte) (1 - (SystemClock.elapsedRealtime() > r10 ? 1 : (SystemClock.elapsedRealtime() == r10 ? 0 : -1))), (-26) - KeyEvent.getDeadChar(0, 0), objArr317);
                objArr3 = (Object[]) cls9.getMethod(str32, Class.forName((String) objArr317[0]), cls, cls).invoke(null, objArr219);
                if (applicationContext != null) {
                    objE2 = e.e(1251903164);
                    if (objE2 == null) {
                        int offsetBefore6 = TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 1105;
                        int offsetBefore7 = 18 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
                        char c19 = (char) (3187 - (ViewConfiguration.getZoomControlsTimeout() > r10 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == r10 ? 0 : -1)));
                        byte length9 = (byte) $$a.length;
                        byte b213 = (byte) (length9 - 4);
                        Object[] objArr318 = new Object[1];
                        q(length9, b213, b213, objArr318);
                        objE2 = e.a(offsetBefore6, offsetBefore7, c19, -319111259, false, (String) objArr318[0], null);
                    }
                    ((Field) objE2).set(null, objArr3);
                    Long lValueOf6 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    objE3 = e.e(1249132601);
                    if (objE3 == null) {
                        int iAlpha3 = Color.alpha(0) + 1105;
                        int mirror3 = AndroidCharacter.getMirror('0') - 30;
                        char scrollDefaultDelay3 = (char) (3186 - (ViewConfiguration.getScrollDefaultDelay() >> 16));
                        byte b214 = (byte) ($$b & 3);
                        byte b215 = (byte) (b214 - 1);
                        Object[] objArr319 = new Object[1];
                        q(b214, b215, b215, objArr319);
                        objE3 = e.a(iAlpha3, mirror3, scrollDefaultDelay3, -334464736, false, (String) objArr319[0], null);
                    }
                    ((Field) objE3).set(null, lValueOf6);
                }
            }
            if (((int[]) objArr3[0])[0] != ((int[]) objArr3[1])[0]) {
                throw null;
            }
            Object[] objArr320 = {new int[]{i56}, new int[]{i57}, str7, new int[1]};
            int i510 = ((int[]) objArr3[3])[0];
            int i511 = ((int[]) objArr3[0])[0];
            int i512 = ((int[]) objArr3[1])[0];
            String str33 = (String) objArr3[2];
            int iNextInt2 = new Random().nextInt(540617773);
            int i513 = ~iNextInt2;
            int i514 = i510 + (-1656574236) + ((~(596073084 | i513)) * (-560)) + ((~(iNextInt2 | (-72918017))) * (-560)) + (((~(131640360 | i513)) | 537350740) * 560);
            int i610 = (i514 << 13) ^ i514;
            int i611 = i610 ^ (i610 >>> 17);
            ((int[]) objArr320[3])[0] = i611 ^ (i611 << 5);
            i5 = n + 17;
            o = i5 % 128;
            if (i5 % 2 != 0) {
                objE12 = e.e(-1809090998);
                if (objE12 == null) {
                    int i612 = (SystemClock.elapsedRealtime() > r10 ? 1 : (SystemClock.elapsedRealtime() == r10 ? 0 : -1)) + 1292;
                    int i613 = 20 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1));
                    char cCombineMeasuredStates4 = (char) View.combineMeasuredStates(0, 0);
                    byte length10 = (byte) $$a.length;
                    byte b216 = (byte) (length10 - 4);
                    Object[] objArr321 = new Object[1];
                    q(length10, b216, b216, objArr321);
                    objE12 = e.a(i612, i613, cCombineMeasuredStates4, 844058451, false, (String) objArr321[0], null);
                }
                ((Field) objE12).getLong(null);
                throw null;
            }
            objE4 = e.e(-1809090998);
            if (objE4 == null) {
                int doubleTapTimeout4 = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 1293;
                int i614 = 20 - (Process.getElapsedCpuTime() > r10 ? 1 : (Process.getElapsedCpuTime() == r10 ? 0 : -1));
                char cResolveSizeAndState3 = (char) View.resolveSizeAndState(0, 0, 0);
                byte length11 = (byte) $$a.length;
                byte b217 = (byte) (length11 - 4);
                Object[] objArr322 = new Object[1];
                q(length11, b217, b217, objArr322);
                objE4 = e.a(doubleTapTimeout4, i614, cResolveSizeAndState3, 844058451, false, (String) objArr322[0], null);
            }
            j4 = ((Field) objE4).getLong(null);
            if (j4 != -1) {
                Object[] objArr410 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), -1898305823};
                objE5 = e.e(1971195958);
                if (objE5 == null) {
                    int i615 = (ViewConfiguration.getGlobalActionKeyTimeout() > r10 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r10 ? 0 : -1)) + 1292;
                    int maximumDrawingCacheSize2 = (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 19;
                    char cLastIndexOf2 = (char) ((-1) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0));
                    byte b218 = (byte) ($$b & 3);
                    byte b219 = (byte) (b218 - 1);
                    Object[] objArr411 = new Object[1];
                    q(b218, b219, b219, objArr411);
                    objE5 = e.a(i615, maximumDrawingCacheSize2, cLastIndexOf2, -753260241, false, (String) objArr411[0], new Class[]{cls, cls});
                }
                Object[] objArr412 = (Object[]) ((Method) objE5).invoke(null, objArr410);
                objE6 = e.e(-1812785082);
                if (objE6 == null) {
                    int iResolveSizeAndState2 = 1293 - View.resolveSizeAndState(0, 0, 0);
                    int iBlue2 = 19 - Color.blue(0);
                    char cCombineMeasuredStates5 = (char) View.combineMeasuredStates(0, 0);
                    byte b220 = (byte) 0;
                    byte b221 = b220;
                    Object[] objArr413 = new Object[1];
                    q(b220, b221, b221, objArr413);
                    objE6 = e.a(iResolveSizeAndState2, iBlue2, cCombineMeasuredStates5, 899096927, false, (String) objArr413[0], null);
                }
                ((Field) objE6).set(null, objArr412);
                Long lValueOf7 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                objE7 = e.e(-1809090998);
                if (objE7 == null) {
                    int absoluteGravity2 = Gravity.getAbsoluteGravity(0, 0) + 1293;
                    int iCombineMeasuredStates5 = View.combineMeasuredStates(0, 0) + 19;
                    char cCombineMeasuredStates6 = (char) View.combineMeasuredStates(0, 0);
                    byte length12 = (byte) $$a.length;
                    byte b310 = (byte) (length12 - 4);
                    Object[] objArr414 = new Object[1];
                    q(length12, b310, b310, objArr414);
                    objE7 = e.a(absoluteGravity2, iCombineMeasuredStates5, cCombineMeasuredStates6, 844058451, false, (String) objArr414[0], null);
                }
                ((Field) objE7).set(null, lValueOf7);
                objArr4 = objArr412;
            } else {
                Object[] objArr415 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), -1898305823};
                objE5 = e.e(1971195958);
                if (objE5 == null) {
                    int i616 = (ViewConfiguration.getGlobalActionKeyTimeout() > r10 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r10 ? 0 : -1)) + 1292;
                    int maximumDrawingCacheSize3 = (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 19;
                    char cLastIndexOf3 = (char) ((-1) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0));
                    byte b2110 = (byte) ($$b & 3);
                    byte b2111 = (byte) (b2110 - 1);
                    Object[] objArr416 = new Object[1];
                    q(b2110, b2111, b2111, objArr416);
                    objE5 = e.a(i616, maximumDrawingCacheSize3, cLastIndexOf3, -753260241, false, (String) objArr416[0], new Class[]{cls, cls});
                }
                Object[] objArr417 = (Object[]) ((Method) objE5).invoke(null, objArr415);
                objE6 = e.e(-1812785082);
                if (objE6 == null) {
                    int iResolveSizeAndState3 = 1293 - View.resolveSizeAndState(0, 0, 0);
                    int iBlue3 = 19 - Color.blue(0);
                    char cCombineMeasuredStates7 = (char) View.combineMeasuredStates(0, 0);
                    byte b222 = (byte) 0;
                    byte b223 = b222;
                    Object[] objArr418 = new Object[1];
                    q(b222, b223, b223, objArr418);
                    objE6 = e.a(iResolveSizeAndState3, iBlue3, cCombineMeasuredStates7, 899096927, false, (String) objArr418[0], null);
                }
                ((Field) objE6).set(null, objArr417);
                Long lValueOf8 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                objE7 = e.e(-1809090998);
                if (objE7 == null) {
                    int absoluteGravity3 = Gravity.getAbsoluteGravity(0, 0) + 1293;
                    int iCombineMeasuredStates6 = View.combineMeasuredStates(0, 0) + 19;
                    char cCombineMeasuredStates8 = (char) View.combineMeasuredStates(0, 0);
                    byte length13 = (byte) $$a.length;
                    byte b311 = (byte) (length13 - 4);
                    Object[] objArr419 = new Object[1];
                    q(length13, b311, b311, objArr419);
                    objE7 = e.a(absoluteGravity3, iCombineMeasuredStates6, cCombineMeasuredStates8, 844058451, false, (String) objArr419[0], null);
                }
                ((Field) objE7).set(null, lValueOf8);
                objArr4 = objArr417;
            }
            obj = objArr4[1];
            i10 = ((int[]) obj)[0];
            obj2 = objArr4[0];
            i11 = ((int[]) obj2)[0];
            if (i11 == i10) {
                Object[] objArr420 = {new int[1], new int[1], new int[1]};
                int i710 = ((int[]) objArr4[2])[0];
                int i711 = ((int[]) obj2)[0];
                int i712 = ((int[]) obj)[0];
                ((int[]) objArr420[0])[0] = i711;
                ((int[]) objArr420[1])[0] = i712;
                int iMyTid2 = Process.myTid();
                int i713 = i710 + 1377925360 + (((-538183681) | iMyTid2) * (-627)) + (((~((-40608827) | iMyTid2)) | 542910514) * (-627)) + (((~(iMyTid2 | 542910514)) | (~((~iMyTid2) | 40608826))) * 627);
                int i714 = (i713 << 13) ^ i713;
                int i715 = i714 ^ (i714 >>> 17);
                ((int[]) objArr420[2])[0] = i715 ^ (i715 << 5);
            } else {
                Toast.makeText((Context) null, i11 / (((i11 - 1) * i11) % 2), 0).show();
                Object[] objArr421 = {new int[1], new int[1], new int[1]};
                int i716 = ((int[]) objArr4[2])[0];
                int i717 = ((int[]) objArr4[0])[0];
                int i810 = ((int[]) objArr4[1])[0];
                ((int[]) objArr421[0])[0] = i717;
                ((int[]) objArr421[1])[0] = i810;
                int i811 = (int) Runtime.getRuntime().totalMemory();
                int i812 = i716 + (-1135646916) + (((~(i811 | 229182824)) | (-354336517)) * (-668)) + ((229182824 | (~((-354336517) | i811))) * 1336) + ((i811 | (-269922821)) * 668);
                int i813 = (i812 << 13) ^ i812;
                int i814 = i813 ^ (i813 >>> 17);
                ((int[]) objArr421[2])[0] = i814 ^ (i814 << 5);
            }
            objE8 = e.e(-985596756);
            if (objE8 == null) {
                int windowTouchSlop3 = (ViewConfiguration.getWindowTouchSlop() >> 8) + 1217;
                int fadingEdgeLength2 = 19 - (ViewConfiguration.getFadingEdgeLength() >> 16);
                char scrollBarSize2 = (char) (ViewConfiguration.getScrollBarSize() >> 8);
                byte b312 = (byte) 0;
                byte b313 = b312;
                Object[] objArr422 = new Object[1];
                q(b312, b313, b313, objArr422);
                objE8 = e.a(windowTouchSlop3, fadingEdgeLength2, scrollBarSize2, 1663354293, false, (String) objArr422[0], null);
            }
            j5 = ((Field) objE8).getLong(null);
            if (j5 != -1) {
                Object[] objArr510 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 0, 1839082870};
                objE9 = e.e(249143945);
                if (objE9 == null) {
                    int trimmedLength2 = 1217 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING);
                    int iResolveOpacity2 = Drawable.resolveOpacity(0, 0) + 19;
                    char cIndexOf3 = (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 1);
                    byte b314 = (byte) ($$b & 3);
                    byte b315 = (byte) (b314 - 1);
                    Object[] objArr511 = new Object[1];
                    q(b314, b315, b315, objArr511);
                    objE9 = e.a(trimmedLength2, iResolveOpacity2, cIndexOf3, -1463968880, false, (String) objArr511[0], new Class[]{cls, cls, cls});
                }
                Object[] objArr512 = (Object[]) ((Method) objE9).invoke(null, objArr510);
                objE10 = e.e(-981902672);
                if (objE10 == null) {
                    int i815 = 1218 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
                    int iIndexOf2 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 19;
                    char c110 = (char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0 ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0 ? 0 : -1));
                    byte length14 = (byte) $$a.length;
                    byte b316 = (byte) (length14 - 4);
                    Object[] objArr513 = new Object[1];
                    q(length14, b316, b316, objArr513);
                    objE10 = e.a(i815, iIndexOf2, c110, 1662870441, false, (String) objArr513[0], null);
                }
                ((Field) objE10).set(null, objArr512);
                Long lValueOf9 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                objE11 = e.e(-985596756);
                if (objE11 == null) {
                    int i816 = 1218 - (ViewConfiguration.getGlobalActionKeyTimeout() > r10 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r10 ? 0 : -1));
                    int threadPriority2 = ((Process.getThreadPriority(0) + 20) >> 6) + 19;
                    char c111 = (char) (1 - (ViewConfiguration.getGlobalActionKeyTimeout() > r10 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r10 ? 0 : -1)));
                    byte b317 = (byte) 0;
                    byte b318 = b317;
                    Object[] objArr514 = new Object[1];
                    q(b317, b318, b318, objArr514);
                    objE11 = e.a(i816, threadPriority2, c111, 1663354293, false, (String) objArr514[0], null);
                }
                ((Field) objE11).set(null, lValueOf9);
                objArr5 = objArr512;
            } else {
                Object[] objArr515 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 0, 1839082870};
                objE9 = e.e(249143945);
                if (objE9 == null) {
                    int trimmedLength3 = 1217 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING);
                    int iResolveOpacity3 = Drawable.resolveOpacity(0, 0) + 19;
                    char cIndexOf4 = (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 1);
                    byte b319 = (byte) ($$b & 3);
                    byte b3110 = (byte) (b319 - 1);
                    Object[] objArr516 = new Object[1];
                    q(b319, b3110, b3110, objArr516);
                    objE9 = e.a(trimmedLength3, iResolveOpacity3, cIndexOf4, -1463968880, false, (String) objArr516[0], new Class[]{cls, cls, cls});
                }
                Object[] objArr517 = (Object[]) ((Method) objE9).invoke(null, objArr515);
                objE10 = e.e(-981902672);
                if (objE10 == null) {
                    int i817 = 1218 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
                    int iIndexOf3 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 19;
                    char c112 = (char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0 ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0 ? 0 : -1));
                    byte length15 = (byte) $$a.length;
                    byte b3111 = (byte) (length15 - 4);
                    Object[] objArr518 = new Object[1];
                    q(length15, b3111, b3111, objArr518);
                    objE10 = e.a(i817, iIndexOf3, c112, 1662870441, false, (String) objArr518[0], null);
                }
                ((Field) objE10).set(null, objArr517);
                Long lValueOf10 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                objE11 = e.e(-985596756);
                if (objE11 == null) {
                    int i818 = 1218 - (ViewConfiguration.getGlobalActionKeyTimeout() > r10 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r10 ? 0 : -1));
                    int threadPriority3 = ((Process.getThreadPriority(0) + 20) >> 6) + 19;
                    char c113 = (char) (1 - (ViewConfiguration.getGlobalActionKeyTimeout() > r10 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r10 ? 0 : -1)));
                    byte b3112 = (byte) 0;
                    byte b3113 = b3112;
                    Object[] objArr519 = new Object[1];
                    q(b3112, b3113, b3113, objArr519);
                    objE11 = e.a(i818, threadPriority3, c113, 1663354293, false, (String) objArr519[0], null);
                }
                ((Field) objE11).set(null, lValueOf10);
                objArr5 = objArr517;
            }
            i12 = ((int[]) objArr5[8])[0];
            i13 = ((int[]) objArr5[4])[0];
            if (i13 == i12) {
                Object[] objArr520 = new Object[10];
                objArr520[4] = new int[]{i93};
                objArr520[8] = new int[]{i94};
                objArr520[c] = new int[1];
                int i910 = ((int[]) objArr5[c])[0];
                int i911 = ((int[]) objArr5[4])[0];
                int i912 = ((int[]) objArr5[8])[0];
                String str110 = (String) objArr5[r12];
                String str111 = (String) objArr5[3];
                String str112 = (String) objArr5[7];
                String str113 = (String) objArr5[1];
                String str114 = (String) objArr5[0];
                String str210 = (String) objArr5[6];
                String str211 = (String) objArr5[2];
                objArr520[r12] = str110;
                objArr520[3] = str111;
                objArr520[7] = str112;
                objArr520[1] = str113;
                objArr520[0] = str114;
                objArr520[6] = str210;
                objArr520[2] = str211;
                int iIdentityHashCode7 = System.identityHashCode(this);
                int i913 = 241466290 + ((~(iIdentityHashCode7 | 959732106)) * 216);
                int i914 = ~iIdentityHashCode7;
                int i915 = i910 + i913 + (((-8431217) | i914) * (-216)) + (((~(i914 | 959732106)) | 28636920) * 216);
                int i916 = (i915 << 13) ^ i915;
                int i917 = i916 ^ (i916 >>> 17);
                ((int[]) objArr520[c])[0] = i917 ^ (i917 << 5);
            } else {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add((String) objArr5[r12]);
                arrayList2.add((String) objArr5[3]);
                arrayList2.add((String) objArr5[7]);
                arrayList2.add((String) objArr5[1]);
                arrayList2.add((String) objArr5[0]);
                arrayList2.add((String) objArr5[6]);
                arrayList2.add((String) objArr5[2]);
                int[] iArr4 = new int[i13];
                int i109 = i13 - 1;
                iArr4[i109] = 1;
                Toast.makeText((Context) null, iArr4[((i13 * i109) % 2) - 1], 1).show();
                Object[] objArr521 = new Object[10];
                objArr521[4] = new int[]{i102};
                objArr521[8] = new int[]{i103};
                objArr521[c] = new int[1];
                int i1010 = ((int[]) objArr5[c])[0];
                int i1011 = ((int[]) objArr5[4])[0];
                int i1012 = ((int[]) objArr5[8])[0];
                String str212 = (String) objArr5[r12];
                String str213 = (String) objArr5[3];
                String str214 = (String) objArr5[7];
                String str215 = (String) objArr5[1];
                String str216 = (String) objArr5[0];
                String str217 = (String) objArr5[6];
                String str218 = (String) objArr5[2];
                objArr521[r12] = str212;
                objArr521[3] = str213;
                objArr521[7] = str214;
                objArr521[1] = str215;
                objArr521[0] = str216;
                objArr521[6] = str217;
                objArr521[2] = str218;
                int iMyUid2 = Process.myUid();
                int i1013 = ~iMyUid2;
                int i1014 = i1010 + (-2102347574) + (((~(934891394 | i1013)) | 53477632) * 220) + (((~(i1013 | 61950850)) | 926418176) * (-440)) + ((iMyUid2 | 934891394) * 220);
                int i1015 = (i1014 << 13) ^ i1014;
                int i1016 = i1015 ^ (i1015 >>> 17);
                ((int[]) objArr521[c])[0] = i1016 ^ (i1016 << 5);
            }
            return this.c;
            Long lValueOf11 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
            Object objE23 = e.e(i30);
            if (objE23 == null) {
                int doubleTapTimeout5 = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 1105;
                int i110 = 19 - (ViewConfiguration.getGlobalActionKeyTimeout() > r10 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r10 ? 0 : -1));
                char cIndexOf5 = (char) (3186 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING));
                byte b43 = (byte) 2;
                byte b44 = (byte) (b43 - 2);
                Object[] objArr60 = new Object[1];
                q(b43, b44, b44, objArr60);
                objE23 = e.a(doubleTapTimeout5, i110, cIndexOf5, -320442717, false, (String) objArr60[0], null);
            }
            ((Field) objE23).set(null, lValueOf11);
            i3 = ((int[]) objArr2[1])[0];
            i4 = ((int[]) objArr2[0])[0];
            if (i4 != i3) {
                new ArrayList().add((String) objArr2[2]);
                throw new RuntimeException(String.valueOf(i4));
            }
            Object[] objArr2110 = {new int[]{i411}, new int[]{i412}, str30, new int[1]};
            int i416 = ((int[]) objArr2[3])[0];
            int i417 = ((int[]) objArr2[0])[0];
            int i418 = ((int[]) objArr2[1])[0];
            String str34 = (String) objArr2[2];
            int iIdentityHashCode8 = System.identityHashCode(this);
            int i419 = i416 + 1985365444 + (((-77586579) | iIdentityHashCode8) * 376) + (((~((~iIdentityHashCode8) | 402289417)) | (-402650012)) * (-376)) + (((~(iIdentityHashCode8 | (-402289418))) | 325424027) * 376);
            int i4110 = (i419 << 13) ^ i419;
            int i4111 = i4110 ^ (i4110 >>> 17);
            ((int[]) objArr2110[3])[0] = i4111 ^ (i4111 << 5);
            n = (o + 95) % 128;
            objE = e.e(1249132601);
            if (objE == null) {
                int iNormalizeMetaState3 = KeyEvent.normalizeMetaState(0) + 1105;
                int iCombineMeasuredStates7 = View.combineMeasuredStates(0, 0) + 18;
                char c114 = (char) ((SystemClock.uptimeMillis() > r10 ? 1 : (SystemClock.uptimeMillis() == r10 ? 0 : -1)) + 3185);
                byte b115 = (byte) ($$b & 3);
                byte b116 = (byte) (b115 - 1);
                Object[] objArr2111 = new Object[1];
                q(b115, b116, b116, objArr2111);
                objE = e.a(iNormalizeMetaState3, iCombineMeasuredStates7, c114, -334464736, false, (String) objArr2111[0], null);
            }
            j3 = ((Field) objE).getLong(null);
            if (j3 != -1) {
                Object[] objArr2112 = new Object[1];
                s(25 - (ViewConfiguration.getLongPressTimeout() >> 16), true, "\ufffe\u0002\u000f\u0005\ufff1\u0016\u0011\u0006\u0013\u0006\u0011\u0000\uffdeￋ\r\r\ufffeￋ\u0001\u0006\f\u000f\u0001\u000b\ufffe\u0001", 27 - (SystemClock.uptimeMillis() > r10 ? 1 : (SystemClock.uptimeMillis() == r10 ? 0 : -1)), 157 - (ViewConfiguration.getEdgeSlop() >> 16), objArr2112);
                Class<?> cls10 = Class.forName(((String) objArr2112[0]).intern());
                Object[] objArr2113 = new Object[1];
                s(14 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0), false, "\ufffb\u0004\nￗ\u0006\u0006\u0002\uffff\ufff9\ufff7\n\uffff\u0005\u0004\ufff9\u000b\b\b", ExpandableListView.getPackedPositionGroup(r10) + 18, TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 164, objArr2113);
                applicationContext = (Context) cls10.getMethod(((String) objArr2113[0]).intern(), null).invoke(null, null);
                if (applicationContext != null) {
                    if (applicationContext instanceof ContextWrapper) {
                        applicationContext = applicationContext.getApplicationContext();
                    } else {
                        applicationContext = applicationContext.getApplicationContext();
                    }
                }
                Object[] objArr2114 = {applicationContext, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), -1844026262};
                byte[] bArr5 = $$d;
                Object[] objArr3110 = new Object[1];
                t((byte) (bArr5[c] - 1), (short) 157, bArr5[4], objArr3110);
                Class<?> cls11 = Class.forName((String) objArr3110[0]);
                byte b117 = (byte) (bArr5[r12] - 1);
                Object[] objArr3111 = new Object[1];
                t(b117, (short) (b117 | 24), (byte) (-bArr5[112]), objArr3111);
                String str35 = (String) objArr3111[0];
                Object[] objArr3112 = new Object[1];
                u((Process.myPid() >> 22) - 2103857483, (short) TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) - 2138892581, (byte) (1 - (SystemClock.elapsedRealtime() > r10 ? 1 : (SystemClock.elapsedRealtime() == r10 ? 0 : -1))), (-26) - KeyEvent.getDeadChar(0, 0), objArr3112);
                objArr3 = (Object[]) cls11.getMethod(str35, Class.forName((String) objArr3112[0]), cls, cls).invoke(null, objArr2114);
                if (applicationContext != null) {
                    objE2 = e.e(1251903164);
                    if (objE2 == null) {
                        int offsetBefore8 = TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 1105;
                        int offsetBefore9 = 18 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
                        char c115 = (char) (3187 - (ViewConfiguration.getZoomControlsTimeout() > r10 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == r10 ? 0 : -1)));
                        byte length16 = (byte) $$a.length;
                        byte b2112 = (byte) (length16 - 4);
                        Object[] objArr3113 = new Object[1];
                        q(length16, b2112, b2112, objArr3113);
                        objE2 = e.a(offsetBefore8, offsetBefore9, c115, -319111259, false, (String) objArr3113[0], null);
                    }
                    ((Field) objE2).set(null, objArr3);
                    Long lValueOf12 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    objE3 = e.e(1249132601);
                    if (objE3 == null) {
                        int iAlpha4 = Color.alpha(0) + 1105;
                        int mirror4 = AndroidCharacter.getMirror('0') - 30;
                        char scrollDefaultDelay4 = (char) (3186 - (ViewConfiguration.getScrollDefaultDelay() >> 16));
                        byte b2113 = (byte) ($$b & 3);
                        byte b2114 = (byte) (b2113 - 1);
                        Object[] objArr3114 = new Object[1];
                        q(b2113, b2114, b2114, objArr3114);
                        objE3 = e.a(iAlpha4, mirror4, scrollDefaultDelay4, -334464736, false, (String) objArr3114[0], null);
                    }
                    ((Field) objE3).set(null, lValueOf12);
                }
            } else {
                Object[] objArr2115 = new Object[1];
                s(25 - (ViewConfiguration.getLongPressTimeout() >> 16), true, "\ufffe\u0002\u000f\u0005\ufff1\u0016\u0011\u0006\u0013\u0006\u0011\u0000\uffdeￋ\r\r\ufffeￋ\u0001\u0006\f\u000f\u0001\u000b\ufffe\u0001", 27 - (SystemClock.uptimeMillis() > r10 ? 1 : (SystemClock.uptimeMillis() == r10 ? 0 : -1)), 157 - (ViewConfiguration.getEdgeSlop() >> 16), objArr2115);
                Class<?> cls12 = Class.forName(((String) objArr2115[0]).intern());
                Object[] objArr2116 = new Object[1];
                s(14 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0), false, "\ufffb\u0004\nￗ\u0006\u0006\u0002\uffff\ufff9\ufff7\n\uffff\u0005\u0004\ufff9\u000b\b\b", ExpandableListView.getPackedPositionGroup(r10) + 18, TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 164, objArr2116);
                applicationContext = (Context) cls12.getMethod(((String) objArr2116[0]).intern(), null).invoke(null, null);
                if (applicationContext != null) {
                    if (applicationContext instanceof ContextWrapper) {
                        applicationContext = applicationContext.getApplicationContext();
                    } else {
                        applicationContext = applicationContext.getApplicationContext();
                    }
                }
                Object[] objArr2117 = {applicationContext, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), -1844026262};
                byte[] bArr6 = $$d;
                Object[] objArr3115 = new Object[1];
                t((byte) (bArr6[c] - 1), (short) 157, bArr6[4], objArr3115);
                Class<?> cls13 = Class.forName((String) objArr3115[0]);
                byte b118 = (byte) (bArr6[r12] - 1);
                Object[] objArr3116 = new Object[1];
                t(b118, (short) (b118 | 24), (byte) (-bArr6[112]), objArr3116);
                String str36 = (String) objArr3116[0];
                Object[] objArr3117 = new Object[1];
                u((Process.myPid() >> 22) - 2103857483, (short) TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) - 2138892581, (byte) (1 - (SystemClock.elapsedRealtime() > r10 ? 1 : (SystemClock.elapsedRealtime() == r10 ? 0 : -1))), (-26) - KeyEvent.getDeadChar(0, 0), objArr3117);
                objArr3 = (Object[]) cls13.getMethod(str36, Class.forName((String) objArr3117[0]), cls, cls).invoke(null, objArr2117);
                if (applicationContext != null) {
                    objE2 = e.e(1251903164);
                    if (objE2 == null) {
                        int offsetBefore10 = TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 1105;
                        int offsetBefore11 = 18 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
                        char c116 = (char) (3187 - (ViewConfiguration.getZoomControlsTimeout() > r10 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == r10 ? 0 : -1)));
                        byte length17 = (byte) $$a.length;
                        byte b2115 = (byte) (length17 - 4);
                        Object[] objArr3118 = new Object[1];
                        q(length17, b2115, b2115, objArr3118);
                        objE2 = e.a(offsetBefore10, offsetBefore11, c116, -319111259, false, (String) objArr3118[0], null);
                    }
                    ((Field) objE2).set(null, objArr3);
                    Long lValueOf13 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    objE3 = e.e(1249132601);
                    if (objE3 == null) {
                        int iAlpha5 = Color.alpha(0) + 1105;
                        int mirror5 = AndroidCharacter.getMirror('0') - 30;
                        char scrollDefaultDelay5 = (char) (3186 - (ViewConfiguration.getScrollDefaultDelay() >> 16));
                        byte b2116 = (byte) ($$b & 3);
                        byte b2117 = (byte) (b2116 - 1);
                        Object[] objArr3119 = new Object[1];
                        q(b2116, b2117, b2117, objArr3119);
                        objE3 = e.a(iAlpha5, mirror5, scrollDefaultDelay5, -334464736, false, (String) objArr3119[0], null);
                    }
                    ((Field) objE3).set(null, lValueOf13);
                }
            }
            if (((int[]) objArr3[0])[0] != ((int[]) objArr3[1])[0]) {
                throw null;
            }
            Object[] objArr323 = {new int[]{i511}, new int[]{i512}, str33, new int[1]};
            int i515 = ((int[]) objArr3[3])[0];
            int i516 = ((int[]) objArr3[0])[0];
            int i517 = ((int[]) objArr3[1])[0];
            String str37 = (String) objArr3[2];
            int iNextInt3 = new Random().nextInt(540617773);
            int i518 = ~iNextInt3;
            int i519 = i515 + (-1656574236) + ((~(596073084 | i518)) * (-560)) + ((~(iNextInt3 | (-72918017))) * (-560)) + (((~(131640360 | i518)) | 537350740) * 560);
            int i617 = (i519 << 13) ^ i519;
            int i618 = i617 ^ (i617 >>> 17);
            ((int[]) objArr323[3])[0] = i618 ^ (i618 << 5);
            i5 = n + 17;
            o = i5 % 128;
            if (i5 % 2 != 0) {
                objE12 = e.e(-1809090998);
                if (objE12 == null) {
                    int i619 = (SystemClock.elapsedRealtime() > r10 ? 1 : (SystemClock.elapsedRealtime() == r10 ? 0 : -1)) + 1292;
                    int i6110 = 20 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1));
                    char cCombineMeasuredStates9 = (char) View.combineMeasuredStates(0, 0);
                    byte length18 = (byte) $$a.length;
                    byte b2118 = (byte) (length18 - 4);
                    Object[] objArr324 = new Object[1];
                    q(length18, b2118, b2118, objArr324);
                    objE12 = e.a(i619, i6110, cCombineMeasuredStates9, 844058451, false, (String) objArr324[0], null);
                }
                ((Field) objE12).getLong(null);
                throw null;
            }
            objE4 = e.e(-1809090998);
            if (objE4 == null) {
                int doubleTapTimeout6 = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 1293;
                int i6111 = 20 - (Process.getElapsedCpuTime() > r10 ? 1 : (Process.getElapsedCpuTime() == r10 ? 0 : -1));
                char cResolveSizeAndState4 = (char) View.resolveSizeAndState(0, 0, 0);
                byte length19 = (byte) $$a.length;
                byte b2119 = (byte) (length19 - 4);
                Object[] objArr325 = new Object[1];
                q(length19, b2119, b2119, objArr325);
                objE4 = e.a(doubleTapTimeout6, i6111, cResolveSizeAndState4, 844058451, false, (String) objArr325[0], null);
            }
            j4 = ((Field) objE4).getLong(null);
            if (j4 != -1) {
                Object[] objArr4110 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), -1898305823};
                objE5 = e.e(1971195958);
                if (objE5 == null) {
                    int i6112 = (ViewConfiguration.getGlobalActionKeyTimeout() > r10 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r10 ? 0 : -1)) + 1292;
                    int maximumDrawingCacheSize4 = (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 19;
                    char cLastIndexOf4 = (char) ((-1) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0));
                    byte b21110 = (byte) ($$b & 3);
                    byte b21111 = (byte) (b21110 - 1);
                    Object[] objArr4111 = new Object[1];
                    q(b21110, b21111, b21111, objArr4111);
                    objE5 = e.a(i6112, maximumDrawingCacheSize4, cLastIndexOf4, -753260241, false, (String) objArr4111[0], new Class[]{cls, cls});
                }
                Object[] objArr4112 = (Object[]) ((Method) objE5).invoke(null, objArr4110);
                objE6 = e.e(-1812785082);
                if (objE6 == null) {
                    int iResolveSizeAndState4 = 1293 - View.resolveSizeAndState(0, 0, 0);
                    int iBlue4 = 19 - Color.blue(0);
                    char cCombineMeasuredStates10 = (char) View.combineMeasuredStates(0, 0);
                    byte b224 = (byte) 0;
                    byte b225 = b224;
                    Object[] objArr4113 = new Object[1];
                    q(b224, b225, b225, objArr4113);
                    objE6 = e.a(iResolveSizeAndState4, iBlue4, cCombineMeasuredStates10, 899096927, false, (String) objArr4113[0], null);
                }
                ((Field) objE6).set(null, objArr4112);
                Long lValueOf14 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                objE7 = e.e(-1809090998);
                if (objE7 == null) {
                    int absoluteGravity4 = Gravity.getAbsoluteGravity(0, 0) + 1293;
                    int iCombineMeasuredStates8 = View.combineMeasuredStates(0, 0) + 19;
                    char cCombineMeasuredStates11 = (char) View.combineMeasuredStates(0, 0);
                    byte length110 = (byte) $$a.length;
                    byte b3114 = (byte) (length110 - 4);
                    Object[] objArr4114 = new Object[1];
                    q(length110, b3114, b3114, objArr4114);
                    objE7 = e.a(absoluteGravity4, iCombineMeasuredStates8, cCombineMeasuredStates11, 844058451, false, (String) objArr4114[0], null);
                }
                ((Field) objE7).set(null, lValueOf14);
                objArr4 = objArr4112;
            } else {
                Object[] objArr4115 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), -1898305823};
                objE5 = e.e(1971195958);
                if (objE5 == null) {
                    int i6113 = (ViewConfiguration.getGlobalActionKeyTimeout() > r10 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r10 ? 0 : -1)) + 1292;
                    int maximumDrawingCacheSize5 = (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 19;
                    char cLastIndexOf5 = (char) ((-1) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0));
                    byte b21112 = (byte) ($$b & 3);
                    byte b21113 = (byte) (b21112 - 1);
                    Object[] objArr4116 = new Object[1];
                    q(b21112, b21113, b21113, objArr4116);
                    objE5 = e.a(i6113, maximumDrawingCacheSize5, cLastIndexOf5, -753260241, false, (String) objArr4116[0], new Class[]{cls, cls});
                }
                Object[] objArr4117 = (Object[]) ((Method) objE5).invoke(null, objArr4115);
                objE6 = e.e(-1812785082);
                if (objE6 == null) {
                    int iResolveSizeAndState5 = 1293 - View.resolveSizeAndState(0, 0, 0);
                    int iBlue5 = 19 - Color.blue(0);
                    char cCombineMeasuredStates12 = (char) View.combineMeasuredStates(0, 0);
                    byte b226 = (byte) 0;
                    byte b227 = b226;
                    Object[] objArr4118 = new Object[1];
                    q(b226, b227, b227, objArr4118);
                    objE6 = e.a(iResolveSizeAndState5, iBlue5, cCombineMeasuredStates12, 899096927, false, (String) objArr4118[0], null);
                }
                ((Field) objE6).set(null, objArr4117);
                Long lValueOf15 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                objE7 = e.e(-1809090998);
                if (objE7 == null) {
                    int absoluteGravity5 = Gravity.getAbsoluteGravity(0, 0) + 1293;
                    int iCombineMeasuredStates9 = View.combineMeasuredStates(0, 0) + 19;
                    char cCombineMeasuredStates13 = (char) View.combineMeasuredStates(0, 0);
                    byte length111 = (byte) $$a.length;
                    byte b3115 = (byte) (length111 - 4);
                    Object[] objArr4119 = new Object[1];
                    q(length111, b3115, b3115, objArr4119);
                    objE7 = e.a(absoluteGravity5, iCombineMeasuredStates9, cCombineMeasuredStates13, 844058451, false, (String) objArr4119[0], null);
                }
                ((Field) objE7).set(null, lValueOf15);
                objArr4 = objArr4117;
            }
            obj = objArr4[1];
            i10 = ((int[]) obj)[0];
            obj2 = objArr4[0];
            i11 = ((int[]) obj2)[0];
            if (i11 == i10) {
                Object[] objArr423 = {new int[1], new int[1], new int[1]};
                int i718 = ((int[]) objArr4[2])[0];
                int i719 = ((int[]) obj2)[0];
                int i7110 = ((int[]) obj)[0];
                ((int[]) objArr423[0])[0] = i719;
                ((int[]) objArr423[1])[0] = i7110;
                int iMyTid3 = Process.myTid();
                int i7111 = i718 + 1377925360 + (((-538183681) | iMyTid3) * (-627)) + (((~((-40608827) | iMyTid3)) | 542910514) * (-627)) + (((~(iMyTid3 | 542910514)) | (~((~iMyTid3) | 40608826))) * 627);
                int i7112 = (i7111 << 13) ^ i7111;
                int i7113 = i7112 ^ (i7112 >>> 17);
                ((int[]) objArr423[2])[0] = i7113 ^ (i7113 << 5);
            } else {
                Toast.makeText((Context) null, i11 / (((i11 - 1) * i11) % 2), 0).show();
                Object[] objArr424 = {new int[1], new int[1], new int[1]};
                int i7114 = ((int[]) objArr4[2])[0];
                int i7115 = ((int[]) objArr4[0])[0];
                int i819 = ((int[]) objArr4[1])[0];
                ((int[]) objArr424[0])[0] = i7115;
                ((int[]) objArr424[1])[0] = i819;
                int i8110 = (int) Runtime.getRuntime().totalMemory();
                int i8111 = i7114 + (-1135646916) + (((~(i8110 | 229182824)) | (-354336517)) * (-668)) + ((229182824 | (~((-354336517) | i8110))) * 1336) + ((i8110 | (-269922821)) * 668);
                int i8112 = (i8111 << 13) ^ i8111;
                int i8113 = i8112 ^ (i8112 >>> 17);
                ((int[]) objArr424[2])[0] = i8113 ^ (i8113 << 5);
            }
            objE8 = e.e(-985596756);
            if (objE8 == null) {
                int windowTouchSlop4 = (ViewConfiguration.getWindowTouchSlop() >> 8) + 1217;
                int fadingEdgeLength3 = 19 - (ViewConfiguration.getFadingEdgeLength() >> 16);
                char scrollBarSize3 = (char) (ViewConfiguration.getScrollBarSize() >> 8);
                byte b3116 = (byte) 0;
                byte b3117 = b3116;
                Object[] objArr425 = new Object[1];
                q(b3116, b3117, b3117, objArr425);
                objE8 = e.a(windowTouchSlop4, fadingEdgeLength3, scrollBarSize3, 1663354293, false, (String) objArr425[0], null);
            }
            j5 = ((Field) objE8).getLong(null);
            if (j5 != -1) {
                Object[] objArr5110 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 0, 1839082870};
                objE9 = e.e(249143945);
                if (objE9 == null) {
                    int trimmedLength4 = 1217 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING);
                    int iResolveOpacity4 = Drawable.resolveOpacity(0, 0) + 19;
                    char cIndexOf6 = (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 1);
                    byte b3118 = (byte) ($$b & 3);
                    byte b3119 = (byte) (b3118 - 1);
                    Object[] objArr5111 = new Object[1];
                    q(b3118, b3119, b3119, objArr5111);
                    objE9 = e.a(trimmedLength4, iResolveOpacity4, cIndexOf6, -1463968880, false, (String) objArr5111[0], new Class[]{cls, cls, cls});
                }
                Object[] objArr5112 = (Object[]) ((Method) objE9).invoke(null, objArr5110);
                objE10 = e.e(-981902672);
                if (objE10 == null) {
                    int i8114 = 1218 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
                    int iIndexOf4 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 19;
                    char c117 = (char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0 ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0 ? 0 : -1));
                    byte length112 = (byte) $$a.length;
                    byte b31110 = (byte) (length112 - 4);
                    Object[] objArr5113 = new Object[1];
                    q(length112, b31110, b31110, objArr5113);
                    objE10 = e.a(i8114, iIndexOf4, c117, 1662870441, false, (String) objArr5113[0], null);
                }
                ((Field) objE10).set(null, objArr5112);
                Long lValueOf16 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                objE11 = e.e(-985596756);
                if (objE11 == null) {
                    int i8115 = 1218 - (ViewConfiguration.getGlobalActionKeyTimeout() > r10 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r10 ? 0 : -1));
                    int threadPriority4 = ((Process.getThreadPriority(0) + 20) >> 6) + 19;
                    char c118 = (char) (1 - (ViewConfiguration.getGlobalActionKeyTimeout() > r10 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r10 ? 0 : -1)));
                    byte b31111 = (byte) 0;
                    byte b31112 = b31111;
                    Object[] objArr5114 = new Object[1];
                    q(b31111, b31112, b31112, objArr5114);
                    objE11 = e.a(i8115, threadPriority4, c118, 1663354293, false, (String) objArr5114[0], null);
                }
                ((Field) objE11).set(null, lValueOf16);
                objArr5 = objArr5112;
            } else {
                Object[] objArr5115 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 0, 1839082870};
                objE9 = e.e(249143945);
                if (objE9 == null) {
                    int trimmedLength5 = 1217 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING);
                    int iResolveOpacity5 = Drawable.resolveOpacity(0, 0) + 19;
                    char cIndexOf7 = (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 1);
                    byte b31113 = (byte) ($$b & 3);
                    byte b31114 = (byte) (b31113 - 1);
                    Object[] objArr5116 = new Object[1];
                    q(b31113, b31114, b31114, objArr5116);
                    objE9 = e.a(trimmedLength5, iResolveOpacity5, cIndexOf7, -1463968880, false, (String) objArr5116[0], new Class[]{cls, cls, cls});
                }
                Object[] objArr5117 = (Object[]) ((Method) objE9).invoke(null, objArr5115);
                objE10 = e.e(-981902672);
                if (objE10 == null) {
                    int i8116 = 1218 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
                    int iIndexOf5 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 19;
                    char c119 = (char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0 ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0 ? 0 : -1));
                    byte length113 = (byte) $$a.length;
                    byte b31115 = (byte) (length113 - 4);
                    Object[] objArr5118 = new Object[1];
                    q(length113, b31115, b31115, objArr5118);
                    objE10 = e.a(i8116, iIndexOf5, c119, 1662870441, false, (String) objArr5118[0], null);
                }
                ((Field) objE10).set(null, objArr5117);
                Long lValueOf17 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                objE11 = e.e(-985596756);
                if (objE11 == null) {
                    int i8117 = 1218 - (ViewConfiguration.getGlobalActionKeyTimeout() > r10 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r10 ? 0 : -1));
                    int threadPriority5 = ((Process.getThreadPriority(0) + 20) >> 6) + 19;
                    char c1110 = (char) (1 - (ViewConfiguration.getGlobalActionKeyTimeout() > r10 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r10 ? 0 : -1)));
                    byte b31116 = (byte) 0;
                    byte b31117 = b31116;
                    Object[] objArr5119 = new Object[1];
                    q(b31116, b31117, b31117, objArr5119);
                    objE11 = e.a(i8117, threadPriority5, c1110, 1663354293, false, (String) objArr5119[0], null);
                }
                ((Field) objE11).set(null, lValueOf17);
                objArr5 = objArr5117;
            }
            i12 = ((int[]) objArr5[8])[0];
            i13 = ((int[]) objArr5[4])[0];
            if (i13 == i12) {
                Object[] objArr522 = new Object[10];
                objArr522[4] = new int[]{i911};
                objArr522[8] = new int[]{i912};
                objArr522[c] = new int[1];
                int i918 = ((int[]) objArr5[c])[0];
                int i919 = ((int[]) objArr5[4])[0];
                int i9110 = ((int[]) objArr5[8])[0];
                String str115 = (String) objArr5[r12];
                String str116 = (String) objArr5[3];
                String str117 = (String) objArr5[7];
                String str118 = (String) objArr5[1];
                String str119 = (String) objArr5[0];
                String str219 = (String) objArr5[6];
                String str2110 = (String) objArr5[2];
                objArr522[r12] = str115;
                objArr522[3] = str116;
                objArr522[7] = str117;
                objArr522[1] = str118;
                objArr522[0] = str119;
                objArr522[6] = str219;
                objArr522[2] = str2110;
                int iIdentityHashCode9 = System.identityHashCode(this);
                int i9111 = 241466290 + ((~(iIdentityHashCode9 | 959732106)) * 216);
                int i9112 = ~iIdentityHashCode9;
                int i9113 = i918 + i9111 + (((-8431217) | i9112) * (-216)) + (((~(i9112 | 959732106)) | 28636920) * 216);
                int i9114 = (i9113 << 13) ^ i9113;
                int i9115 = i9114 ^ (i9114 >>> 17);
                ((int[]) objArr522[c])[0] = i9115 ^ (i9115 << 5);
            } else {
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add((String) objArr5[r12]);
                arrayList3.add((String) objArr5[3]);
                arrayList3.add((String) objArr5[7]);
                arrayList3.add((String) objArr5[1]);
                arrayList3.add((String) objArr5[0]);
                arrayList3.add((String) objArr5[6]);
                arrayList3.add((String) objArr5[2]);
                int[] iArr5 = new int[i13];
                int i1017 = i13 - 1;
                iArr5[i1017] = 1;
                Toast.makeText((Context) null, iArr5[((i13 * i1017) % 2) - 1], 1).show();
                Object[] objArr523 = new Object[10];
                objArr523[4] = new int[]{i1011};
                objArr523[8] = new int[]{i1012};
                objArr523[c] = new int[1];
                int i1018 = ((int[]) objArr5[c])[0];
                int i1019 = ((int[]) objArr5[4])[0];
                int i10110 = ((int[]) objArr5[8])[0];
                String str2111 = (String) objArr5[r12];
                String str2112 = (String) objArr5[3];
                String str2113 = (String) objArr5[7];
                String str2114 = (String) objArr5[1];
                String str2115 = (String) objArr5[0];
                String str2116 = (String) objArr5[6];
                String str2117 = (String) objArr5[2];
                objArr523[r12] = str2111;
                objArr523[3] = str2112;
                objArr523[7] = str2113;
                objArr523[1] = str2114;
                objArr523[0] = str2115;
                objArr523[6] = str2116;
                objArr523[2] = str2117;
                int iMyUid3 = Process.myUid();
                int i10111 = ~iMyUid3;
                int i10112 = i1018 + (-2102347574) + (((~(934891394 | i10111)) | 53477632) * 220) + (((~(i10111 | 61950850)) | 926418176) * (-440)) + ((iMyUid3 | 934891394) * 220);
                int i10113 = (i10112 << 13) ^ i10112;
                int i10114 = i10113 ^ (i10113 >>> 17);
                ((int[]) objArr523[c])[0] = i10114 ^ (i10114 << 5);
            }
            return this.c;
        } catch (Exception unused5) {
            throw new RuntimeException();
        }
        Object[] objArr61 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), -736592871};
        byte[] bArr7 = $$d;
        Object[] objArr62 = new Object[1];
        t((byte) (bArr7[c] - 1), (short) 117, (byte) (-bArr7[60]), objArr62);
        Class<?> cls14 = Class.forName((String) objArr62[0]);
        Object[] objArr63 = new Object[1];
        t(bArr7[c], (short) 157, (byte) (-bArr7[112]), objArr63);
        objArr2 = (Object[]) cls14.getMethod((String) objArr63[0], cls, cls).invoke(null, objArr61);
        Object objE24 = e.e(1255597248);
        if (objE24 == null) {
            int i111 = (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 1105;
            int i112 = 19 - (SystemClock.uptimeMillis() > r10 ? 1 : (SystemClock.uptimeMillis() == r10 ? 0 : -1));
            char longPressTimeout = (char) ((ViewConfiguration.getLongPressTimeout() >> 16) + 3186);
            byte b45 = (byte) 0;
            Object[] objArr64 = new Object[1];
            q((byte) 8, b45, b45, objArr64);
            objE24 = e.a(i111, i112, longPressTimeout, -323822119, false, (String) objArr64[0], null);
        }
        ((Field) objE24).set(null, objArr2);
    }
}
