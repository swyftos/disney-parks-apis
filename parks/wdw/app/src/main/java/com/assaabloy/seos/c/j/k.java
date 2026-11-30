package com.assaabloy.seos.c.j;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.seos.access.crypto.EncryptionAlgorithm;
import com.assaabloy.seos.access.crypto.SymmetricKey;
import com.assaabloy.seos.access.domain.KeyNumber;
import com.assaabloy.seos.access.domain.KeysetFlags;
import com.assaabloy.seos.access.domain.SeosTag;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Random;

/* JADX INFO: loaded from: classes13.dex */
public final class k {
    private static int a = 0;
    private static int b = 1;

    public static class e<F extends KeysetFlags> {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static char f;
        private static char g;
        private static char[] h;
        private static int k;
        private static char l;
        private static int m;
        private static char n;
        private static char o;
        public final F a;
        public final EncryptionAlgorithm b;
        public final KeyNumber c;
        public final byte[] d;
        public final byte[] e;
        private byte[] i;
        private final byte[] j;

        /* JADX WARN: Code duplicated, block: B:10:0x0025  */
        /* JADX WARN: Code duplicated, block: B:8:0x001f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002b). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(short r6, int r7, byte r8) {
            /*
                int r6 = r6 + 69
                int r8 = r8 * 4
                int r0 = 1 - r8
                byte[] r1 = com.assaabloy.seos.c.j.k.e.$$a
                int r7 = r7 + 4
                byte[] r0 = new byte[r0]
                r2 = 0
                int r8 = 0 - r8
                if (r1 != 0) goto L15
                r3 = r1
                r4 = r2
                r1 = r7
                goto L2b
            L15:
                r3 = r2
            L16:
                int r7 = r7 + 1
                byte r4 = (byte) r6
                r0[r3] = r4
                int r4 = r3 + 1
                if (r3 != r8) goto L25
                java.lang.String r6 = new java.lang.String
                r6.<init>(r0, r2)
                return r6
            L25:
                r3 = r1[r7]
                r5 = r1
                r1 = r7
                r7 = r3
                r3 = r5
            L2b:
                int r7 = -r7
                int r6 = r6 + r7
                r7 = r1
                r1 = r3
                r3 = r4
                goto L16
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.j.k.e.$$c(short, int, byte):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            m = 0;
            k = 1;
            h = new char[]{62933, 62968, 62949, 62969, 62934, 62974, 62951, 62886, 62923, 62967, 62966, 62971, 62945, 62928, 62909, 62935, 62938, 62970, 62932, 62947, 62965, 62950, 62960, 62944, 62954, 62912, 62915, 62975, 62883, 62890, 62972, 62964, 62942, 62973, 62955, 62962};
            g = (char) 49167;
            f = (char) 12761;
            o = (char) 7396;
            l = (char) 23989;
            n = (char) 41385;
        }

        public e(KeyNumber keyNumber, F f2, EncryptionAlgorithm encryptionAlgorithm, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
            this.c = keyNumber;
            this.a = f2;
            this.b = encryptionAlgorithm;
            this.d = bArr;
            this.e = bArr2;
            this.i = bArr3;
            this.j = bArr4;
        }

        public static Object[] c(Context context, int i, int i2) {
            char c;
            int i3 = 0;
            if (context == null) {
                Object[] objArr = {new int[]{i}, new int[]{i}, null, new int[]{i ^ (i << 5)}};
                int i4 = ~i;
                int i5 = i2 + ((((~((-902415392) | i4)) | 897597445) * (-241)) - 1268518695) + (((~(i4 | (-4817947))) | (-1072299392)) * 241);
                int i10 = i5 ^ (i5 << 13);
                int i11 = i10 ^ (i10 >>> 17);
                return objArr;
            }
            try {
                Object[] objArr2 = new Object[1];
                p((byte) (View.MeasureSpec.makeMeasureSpec(0, 0) + 77), (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 38, "\u0005!\u0005  \u0010\u0016\u000b\u0017\u0016\r\f\f\u001e\u0011 \u0012\t\b\u0011\u001f\n㗷㗷\u0014\u000e\n\u0019\u001d\u001b\r\f\"\u0015\r\u0017!\u001d", objArr2);
                Object[] objArr3 = (Object[]) Array.newInstance(Class.forName(((String) objArr2[0]).intern()), 2);
                c = 3;
                try {
                    Object[] objArr4 = new Object[1];
                    q("鄏魫ࢫ䉀胖\udca1훲뽯딣⃑ꠑ绐\uf0df\ue8f9\uf405甸\udaec॔ࢫ䉀胖\udca1훲뽯딣⃑㋸崍슷歪䃯\ue88a", (ViewConfiguration.getScrollDefaultDelay() >> 16) + 31, objArr4);
                    try {
                        Object[] objArr5 = {((String) objArr4[0]).intern()};
                        Object[] objArr6 = new Object[1];
                        p((byte) (77 - (ViewConfiguration.getDoubleTapTimeout() >> 16)), (ViewConfiguration.getTapTimeout() >> 16) + 38, "\u0005!\u0005  \u0010\u0016\u000b\u0017\u0016\r\f\f\u001e\u0011 \u0012\t\b\u0011\u001f\n㗷㗷\u0014\u000e\n\u0019\u001d\u001b\r\f\"\u0015\r\u0017!\u001d", objArr6);
                        objArr3[0] = Class.forName(((String) objArr6[0]).intern()).getDeclaredConstructor(String.class).newInstance(objArr5);
                        Object[] objArr7 = new Object[1];
                        q("鏥ᗛӗ심\udaec॔ࢫ䉀胖\udca1훲뽯딣⃑㋸崍ݦ\u10ca킢䰖ꎬ\u0ba0ഒ㵤骓⠷䤐䍎\uf5b9滅⌚詈", 31 - (ViewConfiguration.getDoubleTapTimeout() >> 16), objArr7);
                        try {
                            Object[] objArr8 = {((String) objArr7[0]).intern()};
                            float f2 = 0.0f;
                            Object[] objArr9 = new Object[1];
                            p((byte) (77 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))), 'V' - AndroidCharacter.getMirror('0'), "\u0005!\u0005  \u0010\u0016\u000b\u0017\u0016\r\f\f\u001e\u0011 \u0012\t\b\u0011\u001f\n㗷㗷\u0014\u000e\n\u0019\u001d\u001b\r\f\"\u0015\r\u0017!\u001d", objArr9);
                            objArr3[1] = Class.forName(((String) objArr9[0]).intern()).getDeclaredConstructor(String.class).newInstance(objArr8);
                            try {
                                Object[] objArr10 = new Object[1];
                                q("珡惹ꎬ\u0ba0ഒ㵤駢뿤ꊿ〺吝廙麖\uedd6葪탠\udc19韩吝廙盿빚懃㯀", 23 - View.getDefaultSize(0, 0), objArr10);
                                Class<?> cls = Class.forName(((String) objArr10[0]).intern());
                                Object[] objArr11 = new Object[1];
                                p((byte) (8 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))), ((byte) KeyEvent.getModifierMetaStateMask()) + 18, "\"\u0007\b\u0018\"\u0017\u0005\u001f\"\u0007!\u001e\"\u001e\"\u0007㗯", objArr11);
                                Object objInvoke = cls.getMethod(((String) objArr11[0]).intern(), null).invoke(context, null);
                                try {
                                    Object[] objArr12 = new Object[1];
                                    q("珡惹ꎬ\u0ba0ഒ㵤駢뿤ꊿ〺吝廙麖\uedd6葪탠\udc19韩吝廙盿빚懃㯀", 23 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), objArr12);
                                    Class<?> cls2 = Class.forName(((String) objArr12[0]).intern());
                                    Object[] objArr13 = new Object[1];
                                    q("鞱ዞ⾙泜祅撣틺\ue80f鞱ዞ痆\uab6f㔔ݘ", 14 - (ViewConfiguration.getPressedStateDuration() >> 16), objArr13);
                                    try {
                                        Object[] objArr14 = {cls2.getMethod(((String) objArr13[0]).intern(), null).invoke(context, null), 64};
                                        Object[] objArr15 = new Object[1];
                                        p((byte) (85 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 33, "\u001e\"\u0006\u000f#\f\b\u000f\u0012\"\u001e\t\t\"\b\f\u0017\u0001\u0014 \"\u0017\u0005\u001f\"\u0007!\u001e\"\u001e\"\u0007㘽", objArr15);
                                        Class<?> cls3 = Class.forName(((String) objArr15[0]).intern());
                                        Object[] objArr16 = new Object[1];
                                        q("鞱ዞ⾙泜祅撣틺\ue80f鞱ዞϪ깝높䳝", TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 14, objArr16);
                                        Object objInvoke2 = cls3.getMethod(((String) objArr16[0]).intern(), String.class, Integer.TYPE).invoke(objInvoke, objArr14);
                                        Object[] objArr17 = new Object[1];
                                        q("珡惹ꎬ\u0ba0ഒ㵤駢뿤ꊿ〺吝廙麖\uedd6葪탠కڨ攡ᶫ祅撣틺\ue80f鞱ዞϪ깝높䳝", 30 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), objArr17);
                                        Class<?> cls4 = Class.forName(((String) objArr17[0]).intern());
                                        Object[] objArr18 = new Object[1];
                                        p((byte) (KeyEvent.getDeadChar(0, 0) + 41), 10 - (ViewConfiguration.getLongPressTimeout() >> 16), "\u001d\u0017 \"\u001e\u000b\u0012\u000f\u000b\u0016", objArr18);
                                        Object[] objArr19 = (Object[]) cls4.getField(((String) objArr18[0]).intern()).get(objInvoke2);
                                        int length = objArr19.length;
                                        int i12 = 0;
                                        while (i12 < length) {
                                            Object obj = objArr19[i12];
                                            Object[] objArr20 = new Object[1];
                                            q("襗௸䇼Ặ烢▍", View.MeasureSpec.makeMeasureSpec(i3, i3) + 5, objArr20);
                                            try {
                                                Object[] objArr21 = {((String) objArr20[i3]).intern()};
                                                float f3 = f2;
                                                Object[] objArr22 = new Object[1];
                                                p((byte) (84 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1))), 37 - ExpandableListView.getPackedPositionGroup(0L), "\u0005!\u0005 \u0011\u0014\u0010\u001c\u0012\u000f\f\u000b\u001a\f\u001c\u0010\u0012\f\u000f\u000e\u0006\u0010\u000b\f\u0017\u000e\u0017\"\u0007\u000b\u0005\u001e\u0012\n\u0000\u0012㘶", objArr22);
                                                Class<?> cls5 = Class.forName(((String) objArr22[i3]).intern());
                                                byte offsetAfter = (byte) (102 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, i3));
                                                int i13 = (ExpandableListView.getPackedPositionForChild(i3, i3) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(i3, i3) == 0L ? 0 : -1)) + 12;
                                                int i14 = i3;
                                                Object[] objArr23 = new Object[1];
                                                p(offsetAfter, i13, "\"\u0007\n\f#\u0015\u000b\u001e\"\u0015㙥", objArr23);
                                                Object objInvoke3 = cls5.getMethod(((String) objArr23[i14]).intern(), String.class).invoke(null, objArr21);
                                                try {
                                                    Object[] objArr24 = new Object[1];
                                                    p((byte) ((ViewConfiguration.getScrollFriction() > f3 ? 1 : (ViewConfiguration.getScrollFriction() == f3 ? 0 : -1)) + 99), 29 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), "\u001e\"\u0006\u000f#\f\b\u000f\u0012\"\u001e\t\t\"\b\f\u0017\u0001\r\u001a\r#\"\u001e\t\u0012\u0010\u0006", objArr24);
                                                    Class<?> cls6 = Class.forName(((String) objArr24[i14]).intern());
                                                    Object[] objArr25 = new Object[1];
                                                    q("풞㼲衼딚臖ፆ햗⧉⭯勅싡녎", 10 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'), objArr25);
                                                    try {
                                                        Object[] objArr26 = {new ByteArrayInputStream((byte[]) cls6.getMethod(((String) objArr25[i14]).intern(), null).invoke(obj, null))};
                                                        Object[] objArr27 = new Object[1];
                                                        p((byte) ((PointF.length(f3, f3) > f3 ? 1 : (PointF.length(f3, f3) == f3 ? 0 : -1)) + 83), 37 - (ViewConfiguration.getWindowTouchSlop() >> 8), "\u0005!\u0005 \u0011\u0014\u0010\u001c\u0012\u000f\f\u000b\u001a\f\u001c\u0010\u0012\f\u000f\u000e\u0006\u0010\u000b\f\u0017\u000e\u0017\"\u0007\u000b\u0005\u001e\u0012\n\u0000\u0012㘶", objArr27);
                                                        Class<?> cls7 = Class.forName(((String) objArr27[i14]).intern());
                                                        Object[] objArr28 = new Object[1];
                                                        p((byte) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 91), (TypedValue.complexToFloat(i14) > 0.0f ? 1 : (TypedValue.complexToFloat(i14) == 0.0f ? 0 : -1)) + 19, "\"\u0007\"\t\u0011\u001e\u0007\u000b\u0010\u0007\u0012\f\u000e\u0017\u0010\u0017\u001e\u000b㙛", objArr28);
                                                        Object objInvoke4 = cls7.getMethod(((String) objArr28[i14]).intern(), InputStream.class).invoke(objInvoke3, objArr26);
                                                        int i15 = i14;
                                                        while (i15 < 2) {
                                                            Object obj2 = objArr3[i15];
                                                            try {
                                                                byte b = (byte) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 115);
                                                                int i16 = i14;
                                                                int iResolveOpacity = Drawable.resolveOpacity(i16, i16) + 34;
                                                                Object[] objArr29 = new Object[1];
                                                                p(b, iResolveOpacity, "\u0005!\u0005 \u0011\u0014\u0010\u001c\u0012\u000f\f\u000b\u001a\f\u001c\u0010\u0012\f\u0014\u000e\n\u0019\u0019\u0011\u0006\u0010\u000b\f\u0017\u000e\u0017\"\u0007\u000b", objArr29);
                                                                Class<?> cls8 = Class.forName(((String) objArr29[i16]).intern());
                                                                Object[] objArr30 = new Object[1];
                                                                q("鞱ዞ饊녔㷺๒憖|뚙\ud89d넏擩┪ꡫ乣络뺳䱙㎠䖭棌縒ŵ糔", (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 22, objArr30);
                                                                if (obj2.equals(cls8.getMethod(((String) objArr30[0]).intern(), null).invoke(objInvoke4, null))) {
                                                                    Object[] objArr31 = {new int[]{i}, new int[]{i ^ 1}, null, new int[]{i ^ (i << 5)}};
                                                                    int i17 = ~i;
                                                                    int i18 = i2 + (-15166204) + (((~(i17 | 93984236)) | (-635434493)) * (-160)) + (((~(i17 | (-633729209))) | 93984236) * 160) + 16;
                                                                    int i19 = (i18 << 13) ^ i18;
                                                                    int i20 = i19 ^ (i19 >>> 17);
                                                                    return objArr31;
                                                                }
                                                                i15++;
                                                                i14 = 0;
                                                            } catch (Throwable th2) {
                                                                Throwable cause = th2.getCause();
                                                                if (cause != null) {
                                                                    throw cause;
                                                                }
                                                                throw th2;
                                                            }
                                                        }
                                                        i12++;
                                                        f2 = 0.0f;
                                                        i3 = 0;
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
                c = 3;
            }
            Object[] objArr32 = new Object[4];
            objArr32[0] = new int[]{i};
            objArr32[1] = new int[]{i};
            objArr32[c] = new int[1];
            objArr32[2] = null;
            int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
            int i21 = ~startElapsedRealtime;
            int i22 = i2 + 1655231744 + ((103480584 | i21) * (-757)) + ((~((-555024533) | startElapsedRealtime)) * 1514) + (((~(startElapsedRealtime | 658505116)) | (~(i21 | (-624232861))) | 69208328) * 757);
            int i23 = i22 ^ (i22 << 13);
            int i24 = i23 ^ (i23 >>> 17);
            ((int[]) objArr32[c])[0] = i24 ^ (i24 << 5);
            return objArr32;
        }

        static void init$0() {
            $$a = new byte[]{11, -103, 88, 68};
            $$b = 180;
        }

        private static void p(byte b, int i, String str, Object[] objArr) throws Throwable {
            int i2;
            char[] charArray = str != null ? str.toCharArray() : str;
            com.e.b.f fVar = new com.e.b.f();
            char[] cArr = h;
            Class cls = Integer.TYPE;
            int i3 = -725354824;
            char c = '\b';
            int i4 = 1;
            int i5 = 0;
            if (cArr != null) {
                int length = cArr.length;
                char[] cArr2 = new char[length];
                int i10 = 0;
                while (i10 < length) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(cArr[i10])};
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(i3);
                        if (objE == null) {
                            byte b2 = (byte) i4;
                            byte b3 = (byte) (-b2);
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i5, i5) + 2118, (ViewConfiguration.getScrollDefaultDelay() >> 16) + 20, (char) ((ViewConfiguration.getTouchSlop() >> 8) + 15338), 1923600289, false, $$c(b2, b3, (byte) (b3 + 1)), new Class[]{cls});
                        }
                        cArr2[i10] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                        i10++;
                        i3 = i3;
                        c = c;
                        i4 = 1;
                        i5 = 0;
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
            int i11 = i3;
            char c2 = c;
            Object[] objArr3 = {Integer.valueOf(g)};
            Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i11);
            if (objE2 == null) {
                byte b4 = (byte) 1;
                byte b5 = (byte) (-b4);
                objE2 = com.assaabloy.mobilekeys.api.internal.e.a(2118 - Gravity.getAbsoluteGravity(0, 0), 20 - Color.red(0), (char) (15338 - (ViewConfiguration.getJumpTapTimeout() >> 16)), 1923600289, false, $$c(b4, b5, (byte) (b5 + 1)), new Class[]{cls});
            }
            char cCharValue = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
            char[] cArr3 = new char[i];
            if (i % 2 != 0) {
                i2 = i - 1;
                cArr3[i2] = (char) (charArray[i2] - b);
            } else {
                i2 = i;
            }
            if (i2 > 1) {
                int i12 = $10 + 37;
                $11 = i12 % 128;
                char c3 = 2;
                fVar.a = i12 % 2 != 0 ? 0 : 1;
                while (true) {
                    int i13 = fVar.a;
                    if (i13 >= i2) {
                        break;
                    }
                    int i14 = ($11 + 77) % 128;
                    $10 = i14;
                    char c4 = charArray[i13];
                    fVar.c = c4;
                    char c5 = charArray[i13 + 1];
                    fVar.d = c5;
                    if (c4 == c5) {
                        $11 = (i14 + 27) % 128;
                        cArr3[i13] = (char) (c4 - b);
                        cArr3[i13 + 1] = (char) (c5 - b);
                        c3 = c3;
                    } else {
                        Object[] objArr4 = new Object[13];
                        objArr4[12] = fVar;
                        objArr4[11] = Integer.valueOf(cCharValue);
                        objArr4[10] = fVar;
                        objArr4[9] = fVar;
                        objArr4[c2] = Integer.valueOf(cCharValue);
                        objArr4[7] = fVar;
                        objArr4[6] = fVar;
                        objArr4[5] = Integer.valueOf(cCharValue);
                        objArr4[4] = fVar;
                        objArr4[3] = fVar;
                        objArr4[c3] = Integer.valueOf(cCharValue);
                        objArr4[1] = fVar;
                        objArr4[0] = fVar;
                        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1841057700);
                        if (objE3 == null) {
                            int iResolveSize = 2386 - View.resolveSize(0, 0);
                            int bitsPerPixel = ImageFormat.getBitsPerPixel(0) + 18;
                            char c10 = (char) (4680 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)));
                            Class cls2 = Integer.TYPE;
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(iResolveSize, bitsPerPixel, c10, -875006275, false, "H", new Class[]{Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class});
                        }
                        int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                        int i15 = fVar.j;
                        if (iIntValue == i15) {
                            Object[] objArr5 = new Object[11];
                            objArr5[10] = fVar;
                            objArr5[9] = Integer.valueOf(cCharValue);
                            objArr5[c2] = fVar;
                            objArr5[7] = Integer.valueOf(cCharValue);
                            objArr5[6] = Integer.valueOf(cCharValue);
                            objArr5[5] = fVar;
                            objArr5[4] = fVar;
                            objArr5[3] = Integer.valueOf(cCharValue);
                            objArr5[c3] = Integer.valueOf(cCharValue);
                            objArr5[1] = fVar;
                            objArr5[0] = fVar;
                            Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(484423241);
                            if (objE4 == null) {
                                int iRgb = (-16776017) - Color.rgb(0, 0, 0);
                                int iMyTid = 18 - (Process.myTid() >> 22);
                                char cGreen = (char) Color.green(0);
                                byte b10 = (byte) 0;
                                byte b11 = (byte) (b10 - 1);
                                String str$$c = $$c(b10, b11, (byte) (b11 + 1));
                                Class cls3 = Integer.TYPE;
                                objE4 = com.assaabloy.mobilekeys.api.internal.e.a(iRgb, iMyTid, cGreen, -1162113200, false, str$$c, new Class[]{Object.class, Object.class, cls3, cls3, Object.class, Object.class, cls3, cls3, Object.class, cls3, Object.class});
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
                                int i21 = ((i15 + cCharValue) - 1) % cCharValue;
                                fVar.j = i21;
                                int i22 = (i19 * cCharValue) + i21;
                                int i23 = fVar.a;
                                cArr3[i23] = cArr[(i18 * cCharValue) + i20];
                                cArr3[i23 + 1] = cArr[i22];
                            } else {
                                int i24 = (i18 * cCharValue) + i15;
                                int i25 = (i19 * cCharValue) + fVar.h;
                                int i26 = fVar.a;
                                cArr3[i26] = cArr[i24];
                                cArr3[i26 + 1] = cArr[i25];
                            }
                            fVar.a += 2;
                            c3 = c3;
                        }
                    }
                    fVar.a += 2;
                    c3 = c3;
                }
            }
            int i27 = 0;
            while (i27 < i) {
                cArr3[i27] = (char) (cArr3[i27] ^ 13722);
                i27++;
                $10 = ($11 + 91) % 128;
            }
            objArr[0] = new String(cArr3);
        }

        private static void q(String str, int i, Object[] objArr) throws Throwable {
            char[] charArray;
            int i2 = $10 + 9;
            $11 = i2 % 128;
            int i3 = 2;
            if (i2 % 2 == 0) {
                throw null;
            }
            if (str != null) {
                charArray = str.toCharArray();
                $11 = ($10 + 49) % 128;
            } else {
                charArray = str;
            }
            char[] cArr = charArray;
            com.e.b.k kVar = new com.e.b.k();
            char[] cArr2 = new char[cArr.length];
            int i4 = 0;
            kVar.c = 0;
            char[] cArr3 = new char[2];
            while (true) {
                int i5 = kVar.c;
                if (i5 >= cArr.length) {
                    String str2 = new String(cArr2, 0, i);
                    $11 = ($10 + 79) % 128;
                    objArr[0] = str2;
                    return;
                }
                cArr3[i4] = cArr[i5];
                char c = 1;
                cArr3[1] = cArr[i5 + 1];
                int i10 = 58224;
                int i11 = i4;
                while (i11 < 16) {
                    $10 = ($11 + 67) % 128;
                    char c2 = cArr3[c];
                    char c3 = cArr3[i4];
                    char c4 = c;
                    int i12 = (c3 + i10) ^ ((c3 << 4) + ((char) (((long) l) ^ (-6802317001536085062L))));
                    int i13 = c3 >>> 5;
                    try {
                        Object[] objArr2 = new Object[4];
                        objArr2[3] = Integer.valueOf(n);
                        objArr2[i3] = Integer.valueOf(i13);
                        objArr2[c4] = Integer.valueOf(i12);
                        objArr2[i4] = Integer.valueOf(c2);
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                        Class cls = Integer.TYPE;
                        if (objE == null) {
                            byte b = (byte) (-1);
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(Color.alpha(i4) + 2001, 19 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i4), (char) (36922 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))), -1173732311, false, $$c((byte) ($$b >>> 2), b, (byte) (b + 1)), new Class[]{cls, cls, cls, cls});
                        }
                        char cCharValue = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                        cArr3[c4] = cCharValue;
                        char c5 = cArr3[i4];
                        int i14 = (cCharValue + i10) ^ ((cCharValue << 4) + ((char) (((long) f) ^ (-6802317001536085062L))));
                        int i15 = cCharValue >>> 5;
                        Object[] objArr3 = new Object[4];
                        objArr3[3] = Integer.valueOf(o);
                        objArr3[i3] = Integer.valueOf(i15);
                        objArr3[c4] = Integer.valueOf(i14);
                        objArr3[i4] = Integer.valueOf(c5);
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                        if (objE2 == null) {
                            byte b2 = (byte) (-1);
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(2001 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, i4), ExpandableListView.getPackedPositionGroup(0L) + 19, (char) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 36920), -1173732311, false, $$c((byte) ($$b >>> 2), b2, (byte) (b2 + 1)), new Class[]{cls, cls, cls, cls});
                        }
                        cArr3[0] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                        i10 -= 40503;
                        i11++;
                        c = c4;
                        i3 = i3;
                        i4 = 0;
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                }
                int i16 = i3;
                char c10 = c;
                int i17 = kVar.c;
                cArr2[i17] = cArr3[0];
                cArr2[i17 + 1] = cArr3[c10];
                i3 = i16;
                Object[] objArr4 = new Object[i3];
                objArr4[c10] = kVar;
                objArr4[0] = kVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-295223994);
                if (objE3 == null) {
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 873, 16 - (ViewConfiguration.getJumpTapTimeout() >> 16), (char) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 52120), 1208157279, false, "t", new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
                i4 = 0;
            }
        }

        public final boolean e(SymmetricKey symmetricKey) {
            m = (k + 57) % 128;
            boolean zB = com.assaabloy.seos.c.b.b(this.i, this.j, symmetricKey);
            k = (m + 65) % 128;
            return zB;
        }
    }

    private static EncryptionAlgorithm a(byte[] bArr) {
        return (EncryptionAlgorithm) b(387450830, new Object[]{bArr}, Process.myPid(), (int) SystemClock.elapsedRealtime(), new Random().nextInt(), -387450829, Process.myTid());
    }

    public static /* synthetic */ Object b(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i10) {
        int i11 = ~i;
        int i12 = ~i5;
        int i13 = ~(i11 | i12);
        int i14 = ~i3;
        int i15 = i13 | (~(i12 | i14));
        int i16 = ~(i3 | i | i5);
        int i17 = i15 | i16;
        int i18 = i14 | i;
        int i19 = i + i5 + i2 + (112060874 * i4) + ((-1891258303) * i10);
        int i20 = i19 * i19;
        int i21 = ((i * (-1669307009)) - 1771304782) + (i5 * (-1669307009)) + (i17 * 564) + (i16 * (-1128)) + (i18 * 564) + ((-1669306445) * i2) + ((-1582645698) * i4) + ((-198941581) * i10) + (i20 * (-203030528));
        if ((i * 1286644997) + 1783103488 + (1286644997 * i5) + (i17 * (-1821943044)) + ((-651081208) * i16) + ((-1821943044) * i18) + ((-535298048) * i2) + ((-1427111936) * i4) + (1712848896 * i10) + (159514624 * i20) + (i21 * i21 * (-2008154112)) == 1) {
            return d(objArr);
        }
        SeosTag seosTag = (SeosTag) objArr[0];
        byte[] bArr = (byte[]) objArr[1];
        n nVar = (n) objArr[2];
        KeyNumber keyNumberFromSeosTag = KeyNumber.fromSeosTag(seosTag);
        KeysetFlags keysetFlags = (KeysetFlags) nVar.apply(bArr);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, keysetFlags.getFlagSize(), bArr.length);
        EncryptionAlgorithm encryptionAlgorithm = (EncryptionAlgorithm) b(387450830, new Object[]{bArrCopyOfRange}, Process.myPid(), (int) SystemClock.elapsedRealtime(), new Random().nextInt(), -387450829, Process.myTid());
        int length = bArrCopyOfRange.length;
        int i22 = -encryptionAlgorithm.blockSize();
        int priority = Thread.currentThread().getPriority();
        int i23 = -(-(i22 * (-963)));
        int i24 = i23 & (-964);
        int i25 = (((i23 ^ (-964)) | i24) << 1) - ((i23 | (-964)) & (~i24));
        int i26 = length * 965;
        int i27 = (i25 & i26) + (i26 | i25);
        int i28 = ~i22;
        int i29 = ~length;
        int i30 = ~length;
        int i31 = (length | i30) & i29;
        int i32 = (i31 ^ priority) | (i31 & priority);
        int i33 = (i32 | (~i32)) & (~i32);
        int i34 = ((i28 & i33) | (i28 ^ i33)) * (-964);
        int i35 = (((~i34) & i27) | ((~i27) & i34)) + ((i34 & i27) << 1);
        int i36 = ~priority;
        int i37 = i30 & i36;
        int i38 = (i36 | i30) & (~i37);
        int i39 = (i38 & i37) | (i38 ^ i37);
        int i40 = (i39 | (~i39)) & (~i39);
        int i41 = ~((i31 & i22) | (i31 ^ i22));
        int i42 = i40 & i41;
        int i43 = (i41 | i40) & (~i42);
        int i44 = -(-(((i43 & i42) | (i43 ^ i42)) * (-964)));
        int i45 = i35 & i44;
        int i46 = -(-((i44 ^ i35) | i45));
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArrCopyOfRange, (i45 & i46) + (i46 | i45), bArrCopyOfRange.length);
        int length2 = bArrCopyOfRange.length;
        int i47 = -encryptionAlgorithm.blockSize();
        int i48 = length2 & i47;
        byte[] bArrCopyOfRange3 = Arrays.copyOfRange(bArrCopyOfRange, 0, (((length2 | i47) & (~i48)) - (~(i48 << 1))) - 1);
        int length3 = bArr.length;
        int i49 = -encryptionAlgorithm.blockSize();
        int startUptimeMillis = (int) Process.getStartUptimeMillis();
        int i50 = i49 * 141;
        int i51 = -(-(length3 * (-139)));
        int i52 = i50 & i51;
        int i53 = (i50 | i51) & (~i52);
        int i54 = -(-(i52 << 1));
        int i55 = (i53 & i54) + (i53 | i54);
        int i56 = ~i49;
        int i57 = ~i49;
        int i58 = (i57 | i49) & i56;
        int i59 = (i58 & length3) | (i58 ^ length3);
        int i60 = ((~i59) | i59) & (~i59);
        int i61 = i56 & startUptimeMillis;
        int i62 = (~i61) & (i56 | startUptimeMillis);
        int i63 = ~startUptimeMillis;
        int i64 = (i62 ^ i61) | (i61 & i62);
        int i65 = ((~i64) | i64) & (~i64);
        int i66 = ((~i65) & i60) | ((~i60) & i65);
        int i67 = i60 & i65;
        int i68 = (i55 - (~(-(-(((i67 & i66) | (i66 ^ i67)) * (-280)))))) - 1;
        int i69 = i56 & startUptimeMillis;
        int i70 = ~(i69 | ((~i69) & (i56 | startUptimeMillis)));
        int i71 = ~length3;
        int i72 = ~((i71 ^ startUptimeMillis) | (i71 & startUptimeMillis));
        int i73 = i70 ^ i72;
        int i74 = i70 & i72;
        int i75 = -(-(((i74 & i73) | (i73 ^ i74)) * 140));
        int i76 = i68 & i75;
        int i77 = (i75 ^ i68) | i76;
        int i78 = ((i76 | i77) << 1) - (i77 ^ i76);
        int i79 = i57 & i71;
        int i80 = (~i79) & (i57 | i71);
        int i81 = (i79 & i80) | (i80 ^ i79);
        int i82 = i81 & startUptimeMillis;
        int i83 = ((i81 | startUptimeMillis) & (~i82)) | i82;
        int i84 = (i83 | (~i83)) & (~i83);
        int i85 = i57 & i63;
        int i86 = (i57 | i63) & (~i85);
        int i87 = (i85 & i86) | (i86 ^ i85);
        int i88 = ~length3;
        int i89 = ~((i87 & length3) | (i87 & i88) | ((~i87) & length3));
        int i90 = ((~i89) & i84) | ((~i84) & i89);
        int i91 = i84 & i89;
        int i92 = (i91 & i90) | (i90 ^ i91);
        int i93 = i71 & (length3 | i88);
        int i94 = (~startUptimeMillis) & (i63 | startUptimeMillis);
        int i95 = (i93 & i94) | ((~i94) & i93) | ((~i93) & i94);
        int i96 = ~((i95 & i49) | (i95 ^ i49));
        int i97 = ((~i96) & i92) | ((~i92) & i96);
        int i98 = i92 & i96;
        int i99 = ((i98 & i97) | (i97 ^ i98)) * 140;
        int i100 = i78 & i99;
        int i101 = -(-((i99 ^ i78) | i100));
        byte[] bArrCopyOfRange4 = Arrays.copyOfRange(bArr, 0, (i100 & i101) + (i101 | i100));
        int length4 = bArr.length;
        int i102 = -encryptionAlgorithm.blockSize();
        int i103 = length4 & i102;
        int i104 = (length4 ^ i102) | i103;
        e eVar = new e(keyNumberFromSeosTag, keysetFlags, encryptionAlgorithm, bArrCopyOfRange3, bArrCopyOfRange2, bArrCopyOfRange4, Arrays.copyOfRange(bArr, ((i103 | i104) << 1) - (i104 ^ i103), bArr.length));
        b = (a + 123) % 128;
        return eVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0042, code lost:
    
        if (r6.length == r2.keyObjectSizeWithStaticKek()) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0045, code lost:
    
        r1 = r6.length;
        r3 = com.assaabloy.seos.access.crypto.EncryptionAlgorithm.TRIPLE_DES_2K;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x004c, code lost:
    
        if (r1 == r3.keyObjectSize()) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x004e, code lost:
    
        r1 = com.assaabloy.seos.c.j.k.b;
        r5 = r1 & 47;
        r4 = ((r1 ^ 47) | r5) << 1;
        r1 = -((r1 | 47) & (~r5));
        r5 = ((r4 | r1) << 1) - (r1 ^ r4);
        com.assaabloy.seos.c.j.k.a = r5 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0068, code lost:
    
        if ((r5 % 2) == 0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x006a, code lost:
    
        r4 = 57 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0072, code lost:
    
        if (r6.length != r3.keyObjectSizeWithStaticKek()) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x007a, code lost:
    
        if (r6.length != r3.keyObjectSizeWithStaticKek()) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x007d, code lost:
    
        r6 = com.assaabloy.seos.c.j.k.a;
        r1 = ((r6 | 87) << 1) - (r6 ^ 87);
        com.assaabloy.seos.c.j.k.b = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x008c, code lost:
    
        if ((r1 % 2) != 0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x008e, code lost:
    
        r6 = 28 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0091, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0092, code lost:
    
        r6 = com.assaabloy.seos.c.j.k.a;
        r0 = (r6 & (-98)) | ((~r6) & 97);
        r6 = -(-((r6 & 97) << 1));
        com.assaabloy.seos.c.j.k.b = ((r0 & r6) + (r6 | r0)) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00a8, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x003a, code lost:
    
        if (r6.length == r2.keyObjectSizeWithStaticKek()) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static /* synthetic */ java.lang.Object d(java.lang.Object[] r6) {
        /*
            r0 = 0
            r6 = r6[r0]
            byte[] r6 = (byte[]) r6
            int r1 = com.assaabloy.seos.c.j.k.a
            int r1 = r1 + 17
            int r1 = r1 % 128
            com.assaabloy.seos.c.j.k.b = r1
            int r1 = r6.length
            com.assaabloy.seos.access.crypto.EncryptionAlgorithm r2 = com.assaabloy.seos.access.crypto.EncryptionAlgorithm.AES_128
            int r3 = r2.keyObjectSize()
            if (r1 == r3) goto La9
            int r1 = com.assaabloy.seos.c.j.k.a
            r3 = r1 ^ 21
            r4 = r1 & 21
            r3 = r3 | r4
            int r3 = r3 << 1
            int r4 = ~r4
            r1 = r1 | 21
            r1 = r1 & r4
            int r1 = -r1
            r4 = r3 ^ r1
            r1 = r1 & r3
            int r1 = r1 << 1
            int r4 = r4 + r1
            int r1 = r4 % 128
            com.assaabloy.seos.c.j.k.b = r1
            int r4 = r4 % 2
            if (r4 != 0) goto L3d
            int r1 = r6.length
            int r3 = r2.keyObjectSizeWithStaticKek()
            r4 = 69
            int r4 = r4 / r0
            if (r1 != r3) goto L45
            goto La9
        L3d:
            int r1 = r6.length
            int r3 = r2.keyObjectSizeWithStaticKek()
            if (r1 != r3) goto L45
            goto La9
        L45:
            int r1 = r6.length
            com.assaabloy.seos.access.crypto.EncryptionAlgorithm r3 = com.assaabloy.seos.access.crypto.EncryptionAlgorithm.TRIPLE_DES_2K
            int r4 = r3.keyObjectSize()
            if (r1 == r4) goto L92
            int r1 = com.assaabloy.seos.c.j.k.b
            r4 = r1 ^ 47
            r5 = r1 & 47
            r4 = r4 | r5
            int r4 = r4 << 1
            int r5 = ~r5
            r1 = r1 | 47
            r1 = r1 & r5
            int r1 = -r1
            r5 = r4 | r1
            int r5 = r5 << 1
            r1 = r1 ^ r4
            int r5 = r5 - r1
            int r1 = r5 % 128
            com.assaabloy.seos.c.j.k.a = r1
            int r5 = r5 % 2
            if (r5 == 0) goto L75
            int r6 = r6.length
            int r1 = r3.keyObjectSizeWithStaticKek()
            r4 = 57
            int r4 = r4 / r0
            if (r6 != r1) goto L7d
            goto L92
        L75:
            int r6 = r6.length
            int r1 = r3.keyObjectSizeWithStaticKek()
            if (r6 != r1) goto L7d
            goto L92
        L7d:
            int r6 = com.assaabloy.seos.c.j.k.a
            r1 = r6 | 87
            int r1 = r1 << 1
            r6 = r6 ^ 87
            int r1 = r1 - r6
            int r6 = r1 % 128
            com.assaabloy.seos.c.j.k.b = r6
            int r1 = r1 % 2
            if (r1 != 0) goto L91
            r6 = 28
            int r6 = r6 / r0
        L91:
            return r2
        L92:
            int r6 = com.assaabloy.seos.c.j.k.a
            r0 = r6 & (-98)
            int r1 = ~r6
            r1 = r1 & 97
            r0 = r0 | r1
            r6 = r6 & 97
            int r6 = r6 << 1
            int r6 = -r6
            int r6 = -r6
            r1 = r0 & r6
            r6 = r6 | r0
            int r1 = r1 + r6
            int r1 = r1 % 128
            com.assaabloy.seos.c.j.k.b = r1
            return r3
        La9:
            int r6 = com.assaabloy.seos.c.j.k.b
            int r6 = r6 + 15
            int r0 = r6 % 128
            com.assaabloy.seos.c.j.k.a = r0
            int r6 = r6 % 2
            if (r6 != 0) goto Lb6
            return r2
        Lb6:
            r6 = 0
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.j.k.d(java.lang.Object[]):java.lang.Object");
    }

    public static <F extends KeysetFlags> e<F> a(SeosTag seosTag, byte[] bArr, n<byte[], F> nVar) {
        return (e) b(1734524959, new Object[]{seosTag, bArr, nVar}, (int) Thread.currentThread().getId(), new Random().nextInt(701935838), (int) Thread.currentThread().getId(), -1734524959, new Random().nextInt(1700542202));
    }
}
