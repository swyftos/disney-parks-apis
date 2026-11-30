package com.assaabloy.mobilekeys.api.internal.q;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.MobileKeysApiAdditionalErrorCode;
import com.assaabloy.mobilekeys.api.internal.InternalErrorCode;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.SecureRandom;
import java.util.Random;
import java.util.Set;
import org.bouncycastle.crypto.engines.AESEngine;
import org.bouncycastle.crypto.io.CipherInputStream;
import org.bouncycastle.crypto.io.CipherOutputStream;
import org.bouncycastle.crypto.modes.EAXBlockCipher;
import org.bouncycastle.crypto.params.AEADParameters;
import org.bouncycastle.crypto.params.KeyParameter;

/* JADX INFO: loaded from: classes13.dex */
public final class c {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10;
    private static int $11;
    private static int a;
    private static char c;
    private static char[] d;
    private static int e;

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$e(int r7, short r8, short r9) {
        /*
            int r8 = r8 + 69
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.q.c.$$c
            int r7 = r7 * 4
            int r7 = 3 - r7
            int r9 = r9 * 3
            int r9 = r9 + 1
            byte[] r1 = new byte[r9]
            r2 = 0
            if (r0 != 0) goto L15
            r8 = r7
            r3 = r9
            r4 = r2
            goto L2a
        L15:
            r3 = r2
        L16:
            int r7 = r7 + 1
            int r4 = r3 + 1
            byte r5 = (byte) r8
            r1[r3] = r5
            if (r4 != r9) goto L25
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L25:
            r3 = r0[r7]
            r6 = r8
            r8 = r7
            r7 = r6
        L2a:
            int r3 = -r3
            int r7 = r7 + r3
            r3 = r8
            r8 = r7
            r7 = r3
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.q.c.$$e(int, short, short):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        e = 0;
        a = 1;
        d = new char[]{62962, 62991, 62970, 62908, 62960, 62985, 62910, 62944, 62966, 62961, 62987, 62972, 62984, 62988, 62954, 62973, 62947, 62965, 62930, 62882, 62968, 62975, 62964, 62899, 62955, 62989, 62933, 62986, 62950, 62928, 62938, 62945, 62967, 62909, 62951, 62974};
        c = (char) 49167;
    }

    static byte[] a() {
        byte[] bArr = new byte[16];
        new SecureRandom().nextBytes(bArr);
        a = (e + 113) % 128;
        return bArr;
    }

    static byte[] b(byte[] bArr, byte[] bArr2, byte[] bArr3) throws Throwable {
        EAXBlockCipher eAXBlockCipher = new EAXBlockCipher(new AESEngine());
        eAXBlockCipher.init(true, new AEADParameters(new KeyParameter(bArr2), 128, bArr3));
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        CipherOutputStream cipherOutputStream = new CipherOutputStream(byteArrayOutputStream, eAXBlockCipher);
        try {
            cipherOutputStream.write(bArr);
            cipherOutputStream.close();
            byteArrayOutputStream.close();
            int i = (a + 103) % 128;
            e = i;
            int i2 = i + 5;
            a = i2 % 128;
            if (i2 % 2 != 0) {
                return byteArrayOutputStream.toByteArray();
            }
            int i3 = 65 / 0;
            return byteArrayOutputStream.toByteArray();
        } catch (IOException unused) {
            InternalErrorCode internalErrorCode = InternalErrorCode.DATA_STORAGE_ENCRYPTION_FAILED;
            Object[] objArr = new Object[1];
            f((byte) ((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 4), TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 23, "\u0018\u0002\u0003\u0014\u000e\u0002\u0016#\u0011\u001d\t\u000e\u0001\"\u000f\u0011#\u0016\u001e\u0002\u001e\u0004", objArr);
            throw new ApiException(internalErrorCode, ((String) objArr[0]).intern(), MobileKeysApiAdditionalErrorCode.ENCRYPT_DATA_FAILED);
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:34:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:48:0x0353 A[Catch: all -> 0x0395, TryCatch #1 {all -> 0x0395, blocks: (B:46:0x0346, B:48:0x0353, B:51:0x0398), top: B:94:0x0346, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x044c  */
    /* JADX WARN: Code duplicated, block: B:57:0x0457  */
    /* JADX WARN: Code duplicated, block: B:62:0x0462 A[Catch: Exception -> 0x0457, TRY_LEAVE, TryCatch #3 {Exception -> 0x0457, blocks: (B:40:0x031d, B:45:0x032a, B:53:0x041b, B:58:0x045a, B:60:0x0460, B:61:0x0461, B:62:0x0462, B:69:0x04cd, B:70:0x04f3, B:72:0x04f9, B:73:0x04fa, B:43:0x0324, B:63:0x047e, B:65:0x048b, B:68:0x04c7, B:46:0x0346, B:48:0x0353, B:51:0x0398), top: B:98:0x031b, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x048b A[Catch: all -> 0x04c5, TryCatch #0 {all -> 0x04c5, blocks: (B:63:0x047e, B:65:0x048b, B:68:0x04c7), top: B:92:0x047e, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x04fd  */
    /* JADX WARN: Code duplicated, block: B:77:0x0542  */
    public static Object[] c(Context context, int i, int i2, int i3) throws Throwable {
        Object[] objArr;
        int i4;
        boolean zEquals;
        Object objE;
        Object objE2;
        int i5;
        int i10;
        int priority;
        int i11;
        if (context == null) {
            Object[] objArr2 = {new int[]{i}, new int[]{i}, null, new int[1]};
            int iNextInt = new Random().nextInt(1719548990);
            int i12 = ~iNextInt;
            int i13 = i3 + (-1469017860) + (((~(i12 | (-100663841))) | 828377285) * 220) + (((~(i12 | (-109453883))) | 837167327) * (-440)) + ((iNextInt | (-100663841)) * 220);
            int i14 = i13 ^ (i13 << 13);
            int i15 = i14 ^ (i14 >>> 17);
            ((int[]) objArr2[3])[0] = i15 ^ (i15 << 5);
            return objArr2;
        }
        try {
            Object[] objArr3 = new Object[1];
            f((byte) (94 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0')), (Process.myTid() >> 22) + 23, "\u0003\f! \b\u0005!\"\u0005\n\u0010!\t\u000e#\"#\u0011\u0010!\u0006\u001a㙍", objArr3);
            Class<?> cls = Class.forName(((String) objArr3[0]).intern());
            Object[] objArr4 = new Object[1];
            f((byte) (Color.rgb(0, 0, 0) + 16777266), (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 18, "\u0014\n\u001e\u0016㘜㘜\u0014\u0003\u0005\u0001 \u0004\t\u0011!\f\u0017\u0011", objArr4);
            Object objInvoke = cls.getMethod(((String) objArr4[0]).intern(), null).invoke(context, null);
            Object[] objArr5 = new Object[1];
            f((byte) ((Process.myTid() >> 22) + 65), 34 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), "\u0003\f! \b\u0005!\"\u0005\n\u0010!\t\u000e#\"\u0011\"\u001e\u0015㘫㘫\u0014\u0003\u0005\u0001 \u0004\t\u0011!\f\u0017\u0011", objArr5);
            Class<?> cls2 = Class.forName(((String) objArr5[0]).intern());
            Object[] objArr6 = new Object[1];
            f((byte) (24 - (ViewConfiguration.getFadingEdgeLength() >> 16)), ExpandableListView.getPackedPositionChild(0L) + 6, "\u000f\u0017\u0004\u0012㘁", objArr6);
            if ((cls2.getField(((String) objArr6[0]).intern()).getInt(objInvoke) & 2) != 0) {
                a = (e + 39) % 128;
                objArr = new Object[]{new int[]{i}, new int[]{i ^ 1}, null, new int[]{i ^ (i << 5)}};
                int i16 = 588042272 + (((~((-546043882) | i)) | 537653568 | (~(181669563 | i))) * (-754));
                int i17 = ~((-537653569) | i);
                int i18 = ~i;
                int i19 = i3 + i16 + (((~(i18 | 719323131)) | i17) * (-754)) + (((-546043882) | i18) * 754) + 16;
                int i20 = (i19 << 13) ^ i19;
                int i21 = i20 ^ (i20 >>> 17);
            } else {
                objArr = new Object[]{new int[]{i}, new int[]{i}, null, new int[]{i ^ (i << 5)}};
                int i22 = ~i;
                int i23 = i3 + ((((-1575437846) + (((~((-374130938) | i22)) | (-353582508)) * (-933))) + (((~(i22 | (-353582508))) | 18035970) * 933)) - 819505004);
                int i24 = (i23 << 13) ^ i23;
                int i25 = i24 ^ (i24 >>> 17);
                a = (e + 111) % 128;
            }
            if (((int[]) objArr[1])[0] != i) {
                e = (a + 67) % 128;
                return objArr;
            }
            try {
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1423865670);
                if (objE3 == null) {
                    int iAlpha = Color.alpha(0) + 1796;
                    int i26 = (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 19;
                    char threadPriority = (char) ((Process.getThreadPriority(0) + 20) >> 6);
                    byte b = (byte) 0;
                    byte b2 = (byte) (b + 1);
                    Object[] objArr7 = new Object[1];
                    g(b, b2, (byte) (b2 - 1), objArr7);
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(iAlpha, i26, threadPriority, -222671265, false, (String) objArr7[0], new Class[0]);
                }
                Set set = (Set) ((Method) objE3).invoke(null, null);
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-1759989526);
                if (objE4 == null) {
                    int i27 = (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 1796;
                    int modifierMetaStateMask = ((byte) KeyEvent.getModifierMetaStateMask()) + SeosApduFactory.INS_CORE_ADMINISTRATION;
                    char c2 = (char) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) - 1);
                    byte b3 = (byte) 0;
                    byte b4 = (byte) (b3 + 2);
                    Object[] objArr8 = new Object[1];
                    g(b3, b4, (byte) (b4 - 2), objArr8);
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(i27, modifierMetaStateMask, c2, 830245363, false, (String) objArr8[0], null);
                }
                if (!set.contains(((Field) objE4).get(null))) {
                    Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-1758142484);
                    if (objE5 == null) {
                        int i28 = 1797 - (ViewConfiguration.getGlobalActionKeyTimeout() > r12 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r12 ? 0 : -1));
                        int packedPositionChild = 19 - ExpandableListView.getPackedPositionChild(0L);
                        char bitsPerPixel = (char) ((-1) - ImageFormat.getBitsPerPixel(0));
                        byte b5 = (byte) 0;
                        byte b10 = b5;
                        Object[] objArr9 = new Object[1];
                        g(b5, b10, b10, objArr9);
                        objE5 = com.assaabloy.mobilekeys.api.internal.e.a(i28, packedPositionChild, bitsPerPixel, 827385589, false, (String) objArr9[0], null);
                    }
                    if (set.contains(((Field) objE5).get(null))) {
                        if (Build.VERSION.SDK_INT == 30) {
                            Object[] objArr10 = {new int[]{i}, new int[]{i}, null, new int[]{i ^ (i << 5)}};
                            int i29 = ~i;
                            int i30 = i3 + 295076880 + (((~((-678584053) | i29)) | (~((-49129393) | i29))) * (-867)) + (((~((-678584053) | i)) | 6293168 | (~((-49129393) | i))) * (-1734)) + (((~(i | (-42836225))) | (~(i29 | (-6293169))) | (~((-672290885) | i))) * 867);
                            int i31 = i30 ^ (i30 << 13);
                            int i32 = i31 ^ (i31 >>> 17);
                            return objArr10;
                        }
                    }
                } else if (Build.VERSION.SDK_INT == 30) {
                    Object[] objArr11 = {new int[]{i}, new int[]{i}, null, new int[]{i32 ^ (i32 << 5)}};
                    int i210 = ~i;
                    int i33 = i3 + 295076880 + (((~((-678584053) | i210)) | (~((-49129393) | i210))) * (-867)) + (((~((-678584053) | i)) | 6293168 | (~((-49129393) | i))) * (-1734)) + (((~(i | (-42836225))) | (~(i210 | (-6293169))) | (~((-672290885) | i))) * 867);
                    int i34 = i33 ^ (i33 << 13);
                    int i35 = i34 ^ (i34 >>> 17);
                    return objArr11;
                }
                if ((i2 & 32) == 0) {
                    int i36 = a + 89;
                    e = i36 % 128;
                    try {
                        if (i36 % 2 != 0) {
                            if (Build.VERSION.SDK_INT > 46) {
                                Object[] objArr12 = new Object[1];
                                f((byte) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 38), 28 - Drawable.resolveOpacity(0, 0), "\u0002\t\u0004\n\u0004\u0003\u000e\u0003!\u0004㘛㘛\u001a\u0002\b\u001e\t\n\"\u001c\u0012\u0004\u000f\u001b\t \"\u0001", objArr12);
                                try {
                                    Object[] objArr13 = {((String) objArr12[0]).intern()};
                                    objE2 = com.assaabloy.mobilekeys.api.internal.e.e(773850162);
                                    if (objE2 == null) {
                                        int touchSlop = (ViewConfiguration.getTouchSlop() >> 8) + 2099;
                                        int i37 = 20 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                                        char c3 = (char) ((SystemClock.uptimeMillis() > r12 ? 1 : (SystemClock.uptimeMillis() == r12 ? 0 : -1)) + 60985);
                                        byte b11 = (byte) 0;
                                        byte b12 = (byte) (b11 + 1);
                                        Object[] objArr14 = new Object[1];
                                        g(b11, b12, (byte) (b12 - 1), objArr14);
                                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(touchSlop, i37, c3, -2008793813, false, (String) objArr14[0], new Class[]{String.class});
                                    }
                                    long jLongValue = ((Long) ((Method) objE2).invoke(null, objArr13)).longValue();
                                    long j = -618197185;
                                    long j2 = 46;
                                    long j3 = -1;
                                    long j4 = jLongValue ^ j3;
                                    long j5 = i;
                                    long j10 = j5 ^ j3;
                                    long j11 = (j2 * j) + (j2 * jLongValue) + (((long) (-90)) * (j | ((j4 | j10) ^ j3))) + (((long) (-45)) * (((j4 | j5) ^ j3) | ((j | jLongValue) ^ j3))) + (((long) 45) * (j4 | (((j ^ j3) | j5) ^ j3) | ((j10 | j) ^ j3))) + ((long) 1526731633);
                                    int i38 = ~i;
                                    i5 = ((int) (j11 >> 32)) & ((((~(384316869 | i38)) | (~((-1821543281) | i)) | (~(i38 | 1821543280))) * 959) + 2016849817 + (((~(i38 | (-1821543281))) | (~(384316869 | i)) | (~(1821543280 | i))) * 959));
                                    i10 = (int) j11;
                                    priority = Thread.currentThread().getPriority();
                                    i11 = ~priority;
                                    if ((i5 | (i10 & ((-2137292978) + ((1981590757 | i11) * (-757)) + ((~((-2117905) | priority)) * 1514) + (((~(priority | 1983708661)) | (~(i11 | (-876150129))) | 874032224) * 757)))) == 1) {
                                        a = (e + 77) % 128;
                                        zEquals = true;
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
                                Object[] objArr15 = new Object[1];
                                f((byte) (125 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0)), 12 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING), "#\u0007\"!\t\n\"\u001c\u0012\u0004\u000f\u001b㙼", objArr15);
                                try {
                                    Object[] objArr16 = {((String) objArr15[0]).intern()};
                                    objE = com.assaabloy.mobilekeys.api.internal.e.e(-1308941490);
                                    if (objE == null) {
                                        int iBlue = 976 - Color.blue(0);
                                        int iKeyCodeFromString = 19 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING);
                                        char modifierMetaStateMask2 = (char) (8783 - ((byte) KeyEvent.getModifierMetaStateMask()));
                                        byte b13 = (byte) 0;
                                        byte b14 = (byte) (b13 + 2);
                                        Object[] objArr17 = new Object[1];
                                        g(b13, b14, (byte) (b14 - 2), objArr17);
                                        objE = com.assaabloy.mobilekeys.api.internal.e.a(iBlue, iKeyCodeFromString, modifierMetaStateMask2, 396302935, false, (String) objArr17[0], new Class[]{String.class});
                                    }
                                    Object objInvoke2 = ((Method) objE).invoke(null, objArr16);
                                    Object[] objArr18 = new Object[1];
                                    f((byte) ((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 82), 1 - (KeyEvent.getMaxKeyCode() >> 16), "㗽", objArr18);
                                    zEquals = objInvoke2.equals(((String) objArr18[0]).intern());
                                } catch (Throwable th3) {
                                    Throwable cause2 = th3.getCause();
                                    if (cause2 != null) {
                                        throw cause2;
                                    }
                                    throw th3;
                                }
                            }
                            if (zEquals) {
                                Object[] objArr19 = {new int[]{i}, new int[]{i ^ 10}, null, new int[]{i ^ (i << 5)}};
                                int i39 = i3 + (((~((~i) | (-177408165))) * 130) - 970734756) + (((~(i | (-177408165))) | 847872) * 130) + 16;
                                int i40 = i39 ^ (i39 << 13);
                                int i41 = i40 ^ (i40 >>> 17);
                                return objArr19;
                            }
                            i4 = 4;
                        } else {
                            if (Build.VERSION.SDK_INT > 33) {
                                Object[] objArr110 = new Object[1];
                                f((byte) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 38), 28 - Drawable.resolveOpacity(0, 0), "\u0002\t\u0004\n\u0004\u0003\u000e\u0003!\u0004㘛㘛\u001a\u0002\b\u001e\t\n\"\u001c\u0012\u0004\u000f\u001b\t \"\u0001", objArr110);
                                Object[] objArr111 = {((String) objArr110[0]).intern()};
                                objE2 = com.assaabloy.mobilekeys.api.internal.e.e(773850162);
                                if (objE2 == null) {
                                    int touchSlop2 = (ViewConfiguration.getTouchSlop() >> 8) + 2099;
                                    int i310 = 20 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                                    char c4 = (char) ((SystemClock.uptimeMillis() > r12 ? 1 : (SystemClock.uptimeMillis() == r12 ? 0 : -1)) + 60985);
                                    byte b15 = (byte) 0;
                                    byte b16 = (byte) (b15 + 1);
                                    Object[] objArr112 = new Object[1];
                                    g(b15, b16, (byte) (b16 - 1), objArr112);
                                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(touchSlop2, i310, c4, -2008793813, false, (String) objArr112[0], new Class[]{String.class});
                                }
                                long jLongValue2 = ((Long) ((Method) objE2).invoke(null, objArr111)).longValue();
                                long j12 = -618197185;
                                long j13 = 46;
                                long j14 = -1;
                                long j15 = jLongValue2 ^ j14;
                                long j16 = i;
                                long j17 = j16 ^ j14;
                                long j18 = (j13 * j12) + (j13 * jLongValue2) + (((long) (-90)) * (j12 | ((j15 | j17) ^ j14))) + (((long) (-45)) * (((j15 | j16) ^ j14) | ((j12 | jLongValue2) ^ j14))) + (((long) 45) * (j15 | (((j12 ^ j14) | j16) ^ j14) | ((j17 | j12) ^ j14))) + ((long) 1526731633);
                                int i311 = ~i;
                                i5 = ((int) (j18 >> 32)) & ((((~(384316869 | i311)) | (~((-1821543281) | i)) | (~(i311 | 1821543280))) * 959) + 2016849817 + (((~(i311 | (-1821543281))) | (~(384316869 | i)) | (~(1821543280 | i))) * 959));
                                i10 = (int) j18;
                                priority = Thread.currentThread().getPriority();
                                i11 = ~priority;
                                if ((i5 | (i10 & ((-2137292978) + ((1981590757 | i11) * (-757)) + ((~((-2117905) | priority)) * 1514) + (((~(priority | 1983708661)) | (~(i11 | (-876150129))) | 874032224) * 757)))) == 1) {
                                    a = (e + 77) % 128;
                                    zEquals = true;
                                } else {
                                    zEquals = false;
                                }
                            } else {
                                Object[] objArr113 = new Object[1];
                                f((byte) (125 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0)), 12 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING), "#\u0007\"!\t\n\"\u001c\u0012\u0004\u000f\u001b㙼", objArr113);
                                Object[] objArr114 = {((String) objArr113[0]).intern()};
                                objE = com.assaabloy.mobilekeys.api.internal.e.e(-1308941490);
                                if (objE == null) {
                                    int iBlue2 = 976 - Color.blue(0);
                                    int iKeyCodeFromString2 = 19 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING);
                                    char modifierMetaStateMask3 = (char) (8783 - ((byte) KeyEvent.getModifierMetaStateMask()));
                                    byte b17 = (byte) 0;
                                    byte b18 = (byte) (b17 + 2);
                                    Object[] objArr115 = new Object[1];
                                    g(b17, b18, (byte) (b18 - 2), objArr115);
                                    objE = com.assaabloy.mobilekeys.api.internal.e.a(iBlue2, iKeyCodeFromString2, modifierMetaStateMask3, 396302935, false, (String) objArr115[0], new Class[]{String.class});
                                }
                                Object objInvoke3 = ((Method) objE).invoke(null, objArr114);
                                Object[] objArr116 = new Object[1];
                                f((byte) ((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 82), 1 - (KeyEvent.getMaxKeyCode() >> 16), "㗽", objArr116);
                                zEquals = objInvoke3.equals(((String) objArr116[0]).intern());
                            }
                            if (zEquals) {
                                Object[] objArr117 = {new int[]{i}, new int[]{i ^ 10}, null, new int[]{i41 ^ (i41 << 5)}};
                                int i312 = i3 + (((~((~i) | (-177408165))) * 130) - 970734756) + (((~(i | (-177408165))) | 847872) * 130) + 16;
                                int i42 = i312 ^ (i312 << 13);
                                int i43 = i42 ^ (i42 >>> 17);
                                return objArr117;
                            }
                            i4 = 4;
                        }
                    } catch (Exception unused) {
                        zEquals = false;
                    }
                } else {
                    i4 = 4;
                }
                Object[] objArr20 = new Object[i4];
                objArr20[0] = new int[]{i};
                objArr20[1] = new int[]{i};
                objArr20[3] = new int[1];
                objArr20[r5] = null;
                int elapsedCpuTime = (int) Process.getElapsedCpuTime();
                int i44 = ~elapsedCpuTime;
                int i45 = (-1012804412) + (((~(455645020 | i44)) | 1533952) * (-1188));
                int i46 = (~(elapsedCpuTime | (-455645021))) | 1533952;
                int i47 = ~(272068424 | i44);
                int i48 = i3 + i45 + ((i46 | i47) * 594) + (((~((-455645021) | i44)) | 185110548 | i47) * 594);
                int i49 = i48 ^ (i48 << 13);
                int i50 = i49 ^ (i49 >>> 17);
                ((int[]) objArr20[3])[0] = i50 ^ (i50 << 5);
                return objArr20;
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

    static byte[] e(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        EAXBlockCipher eAXBlockCipher = new EAXBlockCipher(new AESEngine());
        eAXBlockCipher.init(false, new AEADParameters(new KeyParameter(bArr2), 128, bArr3));
        try {
            byte[] bArrB = b(new CipherInputStream(new ByteArrayInputStream(bArr), eAXBlockCipher));
            int i = e + 53;
            a = i % 128;
            if (i % 2 != 0) {
                return bArrB;
            }
            throw null;
        } catch (IOException e2) {
            throw new ApiException(InternalErrorCode.DATA_STORAGE_DECRYPTION_FAILED, e2, (MobileKeysApiAdditionalErrorCode) null);
        }
    }

    private static void f(byte b, int i, String str, Object[] objArr) throws Throwable {
        char[] charArray;
        int i2;
        if (str != null) {
            $10 = ($11 + 19) % 128;
            charArray = str.toCharArray();
            $10 = ($11 + 123) % 128;
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        com.e.b.f fVar = new com.e.b.f();
        char[] cArr2 = d;
        Class cls = Integer.TYPE;
        int i3 = -725354824;
        long j = 0;
        int i4 = 0;
        if (cArr2 != null) {
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            int i5 = 0;
            while (i5 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr2[i5])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(i3);
                    if (objE == null) {
                        int offsetAfter = TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, i4) + 2118;
                        int iResolveSizeAndState = 20 - View.resolveSizeAndState(i4, i4, i4);
                        char c2 = (char) ((SystemClock.elapsedRealtimeNanos() > j ? 1 : (SystemClock.elapsedRealtimeNanos() == j ? 0 : -1)) + 15337);
                        byte b2 = (byte) i4;
                        byte b3 = (byte) (b2 + 1);
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(offsetAfter, iResolveSizeAndState, c2, 1923600289, false, $$e(b2, b3, (byte) (b3 - 1)), new Class[]{cls});
                    }
                    cArr3[i5] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i5++;
                    i3 = i3;
                    j = j;
                    i4 = i4;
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
        int i10 = i3;
        long j2 = j;
        int i11 = i4;
        Object[] objArr3 = {Integer.valueOf(c)};
        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i10);
        if (objE2 == null) {
            byte b4 = (byte) i11;
            byte b5 = (byte) (b4 + 1);
            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(2118 - KeyEvent.normalizeMetaState(i11), View.getDefaultSize(i11, i11) + 20, (char) (ExpandableListView.getPackedPositionChild(j2) + 15339), 1923600289, false, $$e(b4, b5, (byte) (b5 - 1)), new Class[]{cls});
        }
        char cCharValue = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
        char[] cArr4 = new char[i];
        if (i % 2 != 0) {
            i2 = i - 1;
            cArr4[i2] = (char) (cArr[i2] - b);
        } else {
            i2 = i;
        }
        char c3 = 2;
        int i12 = 1;
        if (i2 > 1) {
            fVar.a = 0;
            while (true) {
                int i13 = fVar.a;
                if (i13 >= i2) {
                    break;
                }
                int i14 = ($10 + i12) % 128;
                $11 = i14;
                char c4 = cArr[i13];
                fVar.c = c4;
                char c5 = cArr[i13 + 1];
                fVar.d = c5;
                if (c4 == c5) {
                    $10 = (i14 + 13) % 128;
                    cArr4[i13] = (char) (c4 - b);
                    cArr4[i13 + 1] = (char) (c5 - b);
                    c3 = c3;
                    i12 = i12;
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
                    objArr4[i12] = fVar;
                    objArr4[0] = fVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1841057700);
                    if (objE3 == null) {
                        int i15 = 2387 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1));
                        int iArgb = Color.argb(0, 0, 0, 0) + 17;
                        char cIndexOf = (char) (4679 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0));
                        Class cls2 = Integer.TYPE;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(i15, iArgb, cIndexOf, -875006275, false, "H", new Class[]{Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                    int i16 = fVar.j;
                    if (iIntValue == i16) {
                        $10 = ($11 + 85) % 128;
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
                        objArr5[i12] = fVar;
                        objArr5[0] = fVar;
                        Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(484423241);
                        if (objE4 == null) {
                            int i17 = 1198 - (ExpandableListView.getPackedPositionForChild(0, 0) > j2 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == j2 ? 0 : -1));
                            int iRgb = (-16777198) - Color.rgb(0, 0, 0);
                            char threadPriority = (char) ((Process.getThreadPriority(0) + 20) >> 6);
                            byte b10 = (byte) 0;
                            byte b11 = b10;
                            String str$$e = $$e(b10, b11, b11);
                            Class cls3 = Integer.TYPE;
                            objE4 = com.assaabloy.mobilekeys.api.internal.e.a(i17, iRgb, threadPriority, -1162113200, false, str$$e, new Class[]{Object.class, Object.class, cls3, cls3, Object.class, Object.class, cls3, cls3, Object.class, cls3, Object.class});
                        }
                        int iIntValue2 = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                        int i18 = (fVar.e * cCharValue) + fVar.j;
                        int i19 = fVar.a;
                        cArr4[i19] = cArr2[iIntValue2];
                        cArr4[i19 + 1] = cArr2[i18];
                    } else {
                        int i20 = fVar.b;
                        int i21 = fVar.e;
                        if (i20 == i21) {
                            $10 = ($11 + 21) % 128;
                            int i22 = ((fVar.h + cCharValue) - 1) % cCharValue;
                            fVar.h = i22;
                            int i23 = ((i16 + cCharValue) - 1) % cCharValue;
                            fVar.j = i23;
                            int i24 = (i21 * cCharValue) + i23;
                            int i25 = fVar.a;
                            cArr4[i25] = cArr2[(i20 * cCharValue) + i22];
                            cArr4[i25 + 1] = cArr2[i24];
                        } else {
                            int i26 = (i20 * cCharValue) + i16;
                            int i27 = (i21 * cCharValue) + fVar.h;
                            int i28 = fVar.a;
                            cArr4[i28] = cArr2[i26];
                            cArr4[i28 + 1] = cArr2[i27];
                        }
                    }
                }
                fVar.a += 2;
                c3 = c3;
                i12 = i12;
            }
        }
        int i29 = 0;
        while (i29 < i) {
            int i30 = $11 + 113;
            $10 = i30 % 128;
            if (i30 % 2 != 0) {
                cArr4[i29] = (char) (cArr4[i29] ^ 2674);
                i29 += 58;
            } else {
                cArr4[i29] = (char) (cArr4[i29] ^ 13722);
                i29++;
            }
        }
        objArr[0] = new String(cArr4);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void g(byte r5, short r6, byte r7, java.lang.Object[] r8) {
        /*
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.q.c.$$a
            int r6 = 100 - r6
            int r7 = r7 * 3
            int r7 = r7 + 4
            int r5 = r5 * 2
            int r1 = 1 - r5
            byte[] r1 = new byte[r1]
            r2 = 0
            int r5 = 0 - r5
            if (r0 != 0) goto L16
            r3 = r7
            r4 = r2
            goto L28
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r6
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r5) goto L26
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            r8[r2] = r5
            return
        L26:
            r3 = r0[r7]
        L28:
            int r7 = r7 + 1
            int r6 = r6 + r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.q.c.g(byte, short, byte, java.lang.Object[]):void");
    }

    static void init$0() {
        $$a = new byte[]{87, 87, 8, -84};
        $$b = 75;
    }

    static void init$1() {
        $$c = new byte[]{110, -46, -31, -15};
        $$d = 62;
    }

    private static byte[] b(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[16];
        a = (e + 79) % 128;
        while (true) {
            int i = inputStream.read(bArr);
            if (-1 == i) {
                break;
            }
            byteArrayOutputStream.write(bArr, 0, i);
        }
        inputStream.close();
        byteArrayOutputStream.close();
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        int i2 = e + 69;
        a = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 91 / 0;
        }
        return byteArray;
    }
}
