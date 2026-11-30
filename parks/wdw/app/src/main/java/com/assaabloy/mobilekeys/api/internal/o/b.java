package com.assaabloy.mobilekeys.api.internal.o;

import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.security.keystore.KeyProtection;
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
import com.assaabloy.seos.access.crypto.EncryptionAlgorithm;
import com.assaabloy.seos.access.crypto.SymmetricKey;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.f;
import com.e.b.i;
import com.e.b.s;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.util.ArrayList;
import java.util.Random;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class b {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final byte[] $$d = null;
    private static final int $$e = 0;
    private static final int $$f = 0;
    private static int $10;
    private static int $11;

    @NotNull
    private static final String a;
    private static boolean b;
    private static char[] d;
    private static int e;
    private static int f;
    private static char[] g;
    private static char h;
    private static boolean i;
    private static char[] j;
    private static int m;
    private static int n;
    private static int o;

    @NotNull
    private final KeyStore c;

    public static final class c {
        private c() {
        }

        public /* synthetic */ c(byte b) {
            this();
        }
    }

    private static String $$g(short s, short s2, byte b2) {
        byte[] bArr = $$c;
        int i2 = (s2 * 2) + 4;
        int i3 = s * 2;
        int i4 = 120 - b2;
        byte[] bArr2 = new byte[1 - i3];
        int i5 = 0 - i3;
        int i10 = -1;
        if (bArr == null) {
            i4 += i5;
            i2++;
        }
        while (true) {
            i10++;
            bArr2[i10] = (byte) i4;
            if (i10 == i5) {
                return new String(bArr2, 0);
            }
            i4 += bArr[i2];
            i2++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:114:0x0a65  */
    /* JADX WARN: Code duplicated, block: B:116:0x0ad8  */
    /* JADX WARN: Code duplicated, block: B:119:0x0b18  */
    /* JADX WARN: Code duplicated, block: B:121:0x0b39  */
    /* JADX WARN: Code duplicated, block: B:123:0x0b42  */
    /* JADX WARN: Code duplicated, block: B:125:0x0be7  */
    /* JADX WARN: Code duplicated, block: B:129:0x0c41  */
    /* JADX WARN: Code duplicated, block: B:134:0x0c9d  */
    /* JADX WARN: Code duplicated, block: B:138:0x0ce8  */
    /* JADX WARN: Code duplicated, block: B:140:0x0d57  */
    /* JADX WARN: Code duplicated, block: B:149:0x0e6d  */
    /* JADX WARN: Code duplicated, block: B:14:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:151:0x0eac  */
    /* JADX WARN: Code duplicated, block: B:153:0x0eb0  */
    /* JADX WARN: Code duplicated, block: B:155:0x0ebe  */
    /* JADX WARN: Code duplicated, block: B:158:0x0ece  */
    /* JADX WARN: Code duplicated, block: B:161:0x0ed8  */
    /* JADX WARN: Code duplicated, block: B:163:0x0ee0 A[PHI: r8
  0x0ee0: PHI (r8v164 android.content.Context) = (r8v163 android.content.Context), (r8v175 android.content.Context) binds: [B:150:0x0eaa, B:162:0x0edc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:166:0x0f54  */
    /* JADX WARN: Code duplicated, block: B:168:0x0f5d  */
    /* JADX WARN: Code duplicated, block: B:173:0x0fb8  */
    /* JADX WARN: Code duplicated, block: B:17:0x01d2 A[Catch: all -> 0x12fb, TryCatch #5 {all -> 0x12fb, blocks: (B:47:0x052c, B:49:0x0542, B:50:0x0579, B:15:0x01ba, B:17:0x01d2, B:19:0x0211), top: B:215:0x01ba }] */
    /* JADX WARN: Code duplicated, block: B:180:0x100a  */
    /* JADX WARN: Code duplicated, block: B:182:0x12bb  */
    /* JADX WARN: Code duplicated, block: B:184:0x12be  */
    /* JADX WARN: Code duplicated, block: B:188:0x12dc  */
    /* JADX WARN: Code duplicated, block: B:18:0x020f  */
    /* JADX WARN: Code duplicated, block: B:22:0x0223  */
    /* JADX WARN: Code duplicated, block: B:27:0x027a  */
    /* JADX WARN: Code duplicated, block: B:28:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:46:0x0528  */
    /* JADX WARN: Code duplicated, block: B:49:0x0542 A[Catch: all -> 0x12fb, TryCatch #5 {all -> 0x12fb, blocks: (B:47:0x052c, B:49:0x0542, B:50:0x0579, B:15:0x01ba, B:17:0x01d2, B:19:0x0211), top: B:215:0x01ba }] */
    /* JADX WARN: Code duplicated, block: B:53:0x058b  */
    /* JADX WARN: Code duplicated, block: B:58:0x05e3  */
    /* JADX WARN: Code duplicated, block: B:59:0x061b  */
    static {
        char c2;
        int i2;
        Object objE;
        Object[] objArr;
        Object objE2;
        Object objE3;
        Object[] objArr2;
        long j2;
        Object objE4;
        Object[] objArr3;
        Object objE5;
        Object objE6;
        int i3;
        Object[] objArr4;
        Object[] objArr5;
        char c3;
        Long lValueOf;
        Object objE7;
        int minimumFlingVelocity;
        String str;
        Class[] clsArr;
        int i4;
        boolean z;
        int i5;
        char c4;
        int i10;
        int i11;
        Object[] objArr6;
        Object objE8;
        long j3;
        Object[] objArr7;
        Object objE9;
        Object objE10;
        int i12;
        int i13;
        Object[] objArr8;
        Object objE11;
        long j4;
        Context applicationContext;
        Object[] objArr9;
        Object[] objArr10;
        Object objE12;
        Object objE13;
        int i14;
        Object objE14;
        init$2();
        $10 = 0;
        $11 = 1;
        init$1();
        init$0();
        m = 0;
        o = 1;
        f = 0;
        n = 1;
        e();
        b();
        Object[] objArr11 = new Object[1];
        k(null, 127 - (ViewConfiguration.getLongPressTimeout() >> 16), null, "\u0091\u0090\u0085\u008f\u008e\u008d\u008c\u008b\u0088\u008a\u0089\u0087\u0088\u0085\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081", objArr11);
        String strIntern = ((String) objArr11[0]).intern();
        Object[] objArr12 = new Object[1];
        k(null, 175 - AndroidCharacter.getMirror('0'), null, "\u008c\u008d\u0086\u008b\u008f\u0081\u008c\u0093\u0083\u008c\u0088\u0092\u0081\u008f\u008c", objArr12);
        String strIntern2 = ((String) objArr12[0]).intern();
        Object objE15 = e.e(-985596756);
        int i15 = 8;
        if (objE15 == null) {
            int iAlpha = Color.alpha(0) + 1217;
            int pressedStateDuration = (ViewConfiguration.getPressedStateDuration() >> 16) + 19;
            char scrollBarSize = (char) (ViewConfiguration.getScrollBarSize() >> 8);
            byte b2 = (byte) 0;
            byte b3 = b2;
            Object[] objArr13 = new Object[1];
            l(b2, b3, (byte) (b3 | 8), objArr13);
            objE15 = e.a(iAlpha, pressedStateDuration, scrollBarSize, 1663354293, false, (String) objArr13[0], null);
        }
        long j5 = ((Field) objE15).getLong(null);
        float f2 = 0.0f;
        int i16 = 2;
        if (j5 != -1) {
            m = (o + 89) % 128;
            if (j5 + 2015 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                m = (o + 9) % 128;
                Object objE16 = e.e(-981902672);
                if (objE16 == null) {
                    int fadingEdgeLength = 1217 - (ViewConfiguration.getFadingEdgeLength() >> 16);
                    int minimumFlingVelocity2 = 19 - (ViewConfiguration.getMinimumFlingVelocity() >> 16);
                    char edgeSlop = (char) (ViewConfiguration.getEdgeSlop() >> 16);
                    byte b4 = (byte) 0;
                    c2 = 7;
                    i2 = 4;
                    Object[] objArr14 = new Object[1];
                    l(b4, b4, (byte) $$a.length, objArr14);
                    objE16 = e.a(fadingEdgeLength, minimumFlingVelocity2, edgeSlop, 1662870441, false, (String) objArr14[0], null);
                } else {
                    c2 = 7;
                    i2 = 4;
                }
                Object[] objArr15 = (Object[]) ((Field) objE16).get(null);
                objArr = new Object[10];
                objArr[i2] = new int[]{i};
                objArr[i15] = new int[]{i};
                objArr[9] = new int[1];
                int i17 = ((int[]) objArr15[i2])[0];
                int i18 = ((int[]) objArr15[i15])[0];
                String str2 = (String) objArr15[5];
                String str3 = (String) objArr15[3];
                String str4 = (String) objArr15[c2];
                String str5 = (String) objArr15[1];
                String str6 = (String) objArr15[0];
                String str7 = (String) objArr15[6];
                String str8 = (String) objArr15[2];
                objArr[5] = str2;
                objArr[3] = str3;
                objArr[c2] = str4;
                objArr[1] = str5;
                objArr[0] = str6;
                objArr[6] = str7;
                objArr[2] = str8;
                int iMyUid = Process.myUid();
                int i19 = ~iMyUid;
                int i20 = (((53485550 + (((~((-666126417) | iMyUid)) | (~((-322242611) | i19))) * 217)) + (((~((-322242611) | iMyUid)) | 53741584) * 217)) + (((~((-666126417) | i19)) | 322242610) * 217)) - 1306503917;
                int i21 = (i20 << 13) ^ i20;
                int i22 = i21 ^ (i21 >>> 17);
                ((int[]) objArr[9])[0] = i22 ^ (i22 << 5);
                f2 = 0.0f;
                i16 = 2;
            } else {
                i15 = 8;
                c2 = 7;
                i2 = 4;
                try {
                    Object[] objArr16 = {0, 0, -1306503917};
                    objE = e.e(249143945);
                    if (objE == null) {
                        int pressedStateDuration2 = (ViewConfiguration.getPressedStateDuration() >> 16) + 1217;
                        int maximumDrawingCacheSize = 19 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                        char c5 = (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                        byte b5 = (byte) 0;
                        byte b10 = b5;
                        Object[] objArr17 = new Object[1];
                        l(b5, b10, (byte) (b10 | 7), objArr17);
                        String str9 = (String) objArr17[0];
                        Class cls = Integer.TYPE;
                        objE = e.a(pressedStateDuration2, maximumDrawingCacheSize, c5, -1463968880, false, str9, new Class[]{cls, cls, cls});
                    }
                    objArr = (Object[]) ((Method) objE).invoke(null, objArr16);
                    objE2 = e.e(-981902672);
                    if (objE2 == null) {
                        int touchSlop = 1217 - (ViewConfiguration.getTouchSlop() >> 8);
                        int iIndexOf = 19 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING);
                        char cResolveSize = (char) View.resolveSize(0, 0);
                        byte b11 = (byte) 0;
                        Object[] objArr18 = new Object[1];
                        l(b11, b11, (byte) $$a.length, objArr18);
                        objE2 = e.a(touchSlop, iIndexOf, cResolveSize, 1662870441, false, (String) objArr18[0], null);
                    }
                    ((Field) objE2).set(null, objArr);
                    try {
                        Long lValueOf2 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        objE3 = e.e(-985596756);
                        if (objE3 == null) {
                            int tapTimeout = (ViewConfiguration.getTapTimeout() >> 16) + 1217;
                            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0) + 19;
                            char edgeSlop2 = (char) (ViewConfiguration.getEdgeSlop() >> 16);
                            byte b12 = (byte) 0;
                            byte b13 = b12;
                            Object[] objArr19 = new Object[1];
                            l(b12, b13, (byte) (b13 | 8), objArr19);
                            objE3 = e.a(tapTimeout, iMakeMeasureSpec, edgeSlop2, 1663354293, false, (String) objArr19[0], null);
                        }
                        ((Field) objE3).set(null, lValueOf2);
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
        } else {
            i15 = 8;
            c2 = 7;
            i2 = 4;
            Object[] objArr110 = {0, 0, -1306503917};
            objE = e.e(249143945);
            if (objE == null) {
                int pressedStateDuration3 = (ViewConfiguration.getPressedStateDuration() >> 16) + 1217;
                int maximumDrawingCacheSize2 = 19 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                char c10 = (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                byte b14 = (byte) 0;
                byte b15 = b14;
                Object[] objArr111 = new Object[1];
                l(b14, b15, (byte) (b15 | 7), objArr111);
                String str10 = (String) objArr111[0];
                Class cls2 = Integer.TYPE;
                objE = e.a(pressedStateDuration3, maximumDrawingCacheSize2, c10, -1463968880, false, str10, new Class[]{cls2, cls2, cls2});
            }
            objArr = (Object[]) ((Method) objE).invoke(null, objArr110);
            objE2 = e.e(-981902672);
            if (objE2 == null) {
                int touchSlop2 = 1217 - (ViewConfiguration.getTouchSlop() >> 8);
                int iIndexOf2 = 19 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING);
                char cResolveSize2 = (char) View.resolveSize(0, 0);
                byte b16 = (byte) 0;
                Object[] objArr112 = new Object[1];
                l(b16, b16, (byte) $$a.length, objArr112);
                objE2 = e.a(touchSlop2, iIndexOf2, cResolveSize2, 1662870441, false, (String) objArr112[0], null);
            }
            ((Field) objE2).set(null, objArr);
            Long lValueOf3 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
            objE3 = e.e(-985596756);
            if (objE3 == null) {
                int tapTimeout2 = (ViewConfiguration.getTapTimeout() >> 16) + 1217;
                int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0) + 19;
                char edgeSlop3 = (char) (ViewConfiguration.getEdgeSlop() >> 16);
                byte b17 = (byte) 0;
                byte b18 = b17;
                Object[] objArr113 = new Object[1];
                l(b17, b18, (byte) (b18 | 8), objArr113);
                objE3 = e.a(tapTimeout2, iMakeMeasureSpec2, edgeSlop3, 1663354293, false, (String) objArr113[0], null);
            }
            ((Field) objE3).set(null, lValueOf3);
        }
        int i23 = ((int[]) objArr[i15])[0];
        int i24 = ((int[]) objArr[i2])[0];
        if (i24 == i23) {
            objArr2 = new Object[10];
            objArr2[i2] = new int[]{i};
            objArr2[i15] = new int[]{i};
            objArr2[9] = new int[1];
            int i25 = ((int[]) objArr[9])[0];
            int i26 = ((int[]) objArr[i2])[0];
            int i27 = ((int[]) objArr[i15])[0];
            String str11 = (String) objArr[5];
            String str12 = (String) objArr[3];
            String str13 = (String) objArr[c2];
            String str14 = (String) objArr[1];
            String str15 = (String) objArr[0];
            String str16 = (String) objArr[6];
            String str17 = (String) objArr[i16];
            objArr2[5] = str11;
            objArr2[3] = str12;
            objArr2[c2] = str13;
            objArr2[1] = str14;
            objArr2[0] = str15;
            objArr2[6] = str16;
            objArr2[i16] = str17;
            int iActiveCount = Thread.activeCount();
            int i28 = ~iActiveCount;
            int i29 = i25 + 1516890504 + (((~(962485315 | i28)) | 8429628) * (-108)) + (((~(i28 | 25883711)) | (~((-25883712) | iActiveCount)) | 945031232) * 54) + ((iActiveCount | 945031232) * 54);
            int i30 = (i29 << 13) ^ i29;
            int i31 = i30 ^ (i30 >>> 17);
            ((int[]) objArr2[9])[0] = i31 ^ (i31 << 5);
        } else {
            ArrayList arrayList = new ArrayList();
            arrayList.add((String) objArr[5]);
            arrayList.add((String) objArr[3]);
            arrayList.add((String) objArr[c2]);
            arrayList.add((String) objArr[1]);
            arrayList.add((String) objArr[0]);
            arrayList.add((String) objArr[6]);
            arrayList.add((String) objArr[i16]);
            Toast.makeText((Context) null, i24 / (((i24 - 1) * i24) % 2), 0).show();
            objArr2 = new Object[10];
            objArr2[i2] = new int[]{i};
            objArr2[i15] = new int[]{i};
            objArr2[9] = new int[1];
            int i32 = ((int[]) objArr[9])[0];
            int i33 = ((int[]) objArr[i2])[0];
            int i34 = ((int[]) objArr[i15])[0];
            String str18 = (String) objArr[5];
            String str19 = (String) objArr[3];
            String str20 = (String) objArr[c2];
            String str21 = (String) objArr[1];
            String str22 = (String) objArr[0];
            String str23 = (String) objArr[6];
            String str24 = (String) objArr[i16];
            objArr2[5] = str18;
            objArr2[3] = str19;
            objArr2[c2] = str20;
            objArr2[1] = str21;
            objArr2[0] = str22;
            objArr2[6] = str23;
            objArr2[i16] = str24;
            int i35 = ~((int) Thread.currentThread().getId());
            int i36 = i32 + 1546462840 + (((~((-765998462) | i35)) | (-222370566)) * (-983)) + (((~(i35 | (-222370566))) | 4262400) * 983);
            int i37 = (i36 << 13) ^ i36;
            int i38 = i37 ^ (i37 >>> 17);
            ((int[]) objArr2[9])[0] = i38 ^ (i38 << 5);
        }
        Object objE17 = e.e(-1809090998);
        if (objE17 == null) {
            int iIndexOf3 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 1293;
            int absoluteGravity = 19 - Gravity.getAbsoluteGravity(0, 0);
            char pressedStateDuration4 = (char) (ViewConfiguration.getPressedStateDuration() >> 16);
            byte b19 = (byte) 0;
            Object[] objArr20 = new Object[1];
            l(b19, b19, (byte) $$a.length, objArr20);
            objE17 = e.a(iIndexOf3, absoluteGravity, pressedStateDuration4, 844058451, false, (String) objArr20[0], null);
        }
        long j10 = ((Field) objE17).getLong(null);
        if (j10 != -1) {
            o = (m + 25) % 128;
            if (j10 + 1941 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                Object objE18 = e.e(-1812785082);
                if (objE18 == null) {
                    int doubleTapTimeout = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 1293;
                    int offsetBefore = 19 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
                    char cRgb = (char) ((-16777216) - Color.rgb(0, 0, 0));
                    byte b20 = (byte) 0;
                    byte b21 = b20;
                    j2 = 0;
                    Object[] objArr21 = new Object[1];
                    l(b20, b21, (byte) (b21 | 8), objArr21);
                    objE18 = e.a(doubleTapTimeout, offsetBefore, cRgb, 899096927, false, (String) objArr21[0], null);
                } else {
                    j2 = 0;
                }
                Object[] objArr22 = (Object[]) ((Field) objE18).get(null);
                objArr3 = new Object[3];
                objArr3[0] = new int[]{i};
                objArr3[1] = new int[]{i};
                objArr3[i16] = new int[1];
                int i39 = ((int[]) objArr22[0])[0];
                int i40 = ((int[]) objArr22[1])[0];
                int iActiveCount2 = Thread.activeCount();
                int i41 = (((~((-9708641) | iActiveCount2)) * 521) - 501646068) + (((~((~iActiveCount2) | (-9708641))) | (-1038088192)) * 521) + 366227548;
                int i42 = (i41 << 13) ^ i41;
                int i43 = i42 ^ (i42 >>> 17);
                ((int[]) objArr3[i16])[0] = i43 ^ (i43 << 5);
                i3 = 0;
            } else {
                j2 = 0;
                Object[] objArr23 = new Object[i16];
                objArr23[1] = 366227548;
                objArr23[0] = 0;
                objE4 = e.e(1971195958);
                if (objE4 == null) {
                    int mode = 1293 - View.MeasureSpec.getMode(0);
                    int packedPositionChild = ExpandableListView.getPackedPositionChild(0L) + 20;
                    char cIndexOf = (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 1);
                    byte b22 = (byte) 0;
                    byte b23 = b22;
                    Object[] objArr24 = new Object[1];
                    l(b22, b23, (byte) (b23 | 7), objArr24);
                    String str25 = (String) objArr24[0];
                    Class cls3 = Integer.TYPE;
                    objE4 = e.a(mode, packedPositionChild, cIndexOf, -753260241, false, str25, new Class[]{cls3, cls3});
                }
                objArr3 = (Object[]) ((Method) objE4).invoke(null, objArr23);
                objE5 = e.e(-1812785082);
                if (objE5 == null) {
                    int iNormalizeMetaState = 1293 - KeyEvent.normalizeMetaState(0);
                    int size = 19 - View.MeasureSpec.getSize(0);
                    char c11 = (char) ((ViewConfiguration.getScrollFriction() > f2 ? 1 : (ViewConfiguration.getScrollFriction() == f2 ? 0 : -1)) - 1);
                    byte b24 = (byte) 0;
                    byte b25 = b24;
                    Object[] objArr25 = new Object[1];
                    l(b24, b25, (byte) (b25 | 8), objArr25);
                    objE5 = e.a(iNormalizeMetaState, size, c11, 899096927, false, (String) objArr25[0], null);
                }
                ((Field) objE5).set(null, objArr3);
                try {
                    Long lValueOf4 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    objE6 = e.e(-1809090998);
                    if (objE6 == null) {
                        int i44 = (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 1292;
                        int i45 = 20 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1));
                        char cCombineMeasuredStates = (char) View.combineMeasuredStates(0, 0);
                        byte b26 = (byte) 0;
                        i3 = 0;
                        Object[] objArr26 = new Object[1];
                        l(b26, b26, (byte) $$a.length, objArr26);
                        objE6 = e.a(i44, i45, cCombineMeasuredStates, 844058451, false, (String) objArr26[0], null);
                    } else {
                        i3 = 0;
                    }
                    ((Field) objE6).set(null, lValueOf4);
                } catch (Exception unused2) {
                    throw new RuntimeException();
                }
            }
        } else {
            j2 = 0;
            Object[] objArr27 = new Object[i16];
            objArr27[1] = 366227548;
            objArr27[0] = 0;
            objE4 = e.e(1971195958);
            if (objE4 == null) {
                int mode2 = 1293 - View.MeasureSpec.getMode(0);
                int packedPositionChild2 = ExpandableListView.getPackedPositionChild(0L) + 20;
                char cIndexOf2 = (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 1);
                byte b27 = (byte) 0;
                byte b28 = b27;
                Object[] objArr28 = new Object[1];
                l(b27, b28, (byte) (b28 | 7), objArr28);
                String str26 = (String) objArr28[0];
                Class cls4 = Integer.TYPE;
                objE4 = e.a(mode2, packedPositionChild2, cIndexOf2, -753260241, false, str26, new Class[]{cls4, cls4});
            }
            objArr3 = (Object[]) ((Method) objE4).invoke(null, objArr27);
            objE5 = e.e(-1812785082);
            if (objE5 == null) {
                int iNormalizeMetaState2 = 1293 - KeyEvent.normalizeMetaState(0);
                int size2 = 19 - View.MeasureSpec.getSize(0);
                char c12 = (char) ((ViewConfiguration.getScrollFriction() > f2 ? 1 : (ViewConfiguration.getScrollFriction() == f2 ? 0 : -1)) - 1);
                byte b29 = (byte) 0;
                byte b210 = b29;
                Object[] objArr29 = new Object[1];
                l(b29, b210, (byte) (b210 | 8), objArr29);
                objE5 = e.a(iNormalizeMetaState2, size2, c12, 899096927, false, (String) objArr29[0], null);
            }
            ((Field) objE5).set(null, objArr3);
            Long lValueOf5 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
            objE6 = e.e(-1809090998);
            if (objE6 == null) {
                int i46 = (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 1292;
                int i47 = 20 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1));
                char cCombineMeasuredStates2 = (char) View.combineMeasuredStates(0, 0);
                byte b211 = (byte) 0;
                i3 = 0;
                Object[] objArr210 = new Object[1];
                l(b211, b211, (byte) $$a.length, objArr210);
                objE6 = e.a(i46, i47, cCombineMeasuredStates2, 844058451, false, (String) objArr210[0], null);
            } else {
                i3 = 0;
            }
            ((Field) objE6).set(null, lValueOf5);
        }
        int i48 = ((int[]) objArr3[1])[i3];
        int i49 = ((int[]) objArr3[i3])[i3];
        if (i49 == i48) {
            m = (o + 101) % 128;
            objArr4 = new Object[3];
            int[] iArr = new int[1];
            objArr4[i3] = iArr;
            int[] iArr2 = new int[1];
            objArr4[1] = iArr2;
            objArr4[2] = new int[1];
            int i50 = ((int[]) objArr3[2])[i3];
            int i51 = ((int[]) objArr3[i3])[i3];
            int i52 = ((int[]) objArr3[1])[i3];
            iArr[i3] = i51;
            iArr2[i3] = i52;
            int startUptimeMillis = (int) Process.getStartUptimeMillis();
            int i53 = i50 + ((((-136360148) + (((~((-995369642) | startUptimeMillis)) | 592453761) * 1504)) + ((~(startUptimeMillis | (-402915881))) * (-1504))) - 1272346784);
            int i54 = (i53 << 13) ^ i53;
            int i55 = i54 ^ (i54 >>> 17);
            ((int[]) objArr4[2])[i3] = i55 ^ (i55 << 5);
        } else {
            int[] iArr3 = new int[i49];
            int i56 = i49 - 1;
            iArr3[i56] = 1;
            Toast.makeText((Context) null, iArr3[((i49 * i56) % 2) - 1], 1).show();
            objArr4 = new Object[3];
            int[] iArr4 = new int[1];
            objArr4[i3] = iArr4;
            int[] iArr5 = new int[1];
            objArr4[1] = iArr5;
            objArr4[2] = new int[1];
            int i57 = ((int[]) objArr3[2])[i3];
            int i58 = ((int[]) objArr3[i3])[i3];
            int i59 = ((int[]) objArr3[1])[i3];
            iArr4[i3] = i58;
            iArr5[i3] = i59;
            int iActiveCount3 = Thread.activeCount();
            int i60 = (-754865572) + ((~(iActiveCount3 | 1064141763)) * 216);
            int i61 = ~iActiveCount3;
            int i62 = i57 + i60 + ((1072543703 | i61) * (-216)) + (((~(i61 | 1064141763)) | (-480622423)) * 216);
            int i63 = (i62 << 13) ^ i62;
            int i64 = i63 ^ (i63 >>> 17);
            ((int[]) objArr4[2])[i3] = i64 ^ (i64 << 5);
        }
        Object objE19 = e.e(1248209080);
        if (objE19 == null) {
            int i65 = i3;
            int capsMode = TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, i65, i65) + 1105;
            int mirror = 'B' - AndroidCharacter.getMirror('0');
            float f3 = f2;
            char c13 = (char) ((TypedValue.complexToFraction(i65, f3, f3) > f3 ? 1 : (TypedValue.complexToFraction(i65, f3, f3) == f3 ? 0 : -1)) + 3186);
            byte b30 = (byte) i65;
            byte b31 = b30;
            Object[] objArr30 = new Object[1];
            l(b30, b31, (byte) (b31 | 8), objArr30);
            objE19 = e.a(capsMode, mirror, c13, -335408735, false, (String) objArr30[i65], null);
        }
        long j11 = ((Field) objE19).getLong(null);
        if (j11 == -1 || j11 + 1870 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            Object[] objArr31 = new Object[1];
            k(null, ((Process.getThreadPriority(0) + 20) >> 6) + SignalFilter.MAX_RSSI, null, "\u0083\u0081\u008c\u0084\u0097\u0096\u008a\u008b\u0086\u0095\u0086\u008b\u0090\u0094\u0087\u0092\u0092\u0081\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081", objArr31);
            Class<?> cls5 = Class.forName(((String) objArr31[0]).intern());
            Object[] objArr32 = new Object[1];
            k(null, (ViewConfiguration.getMaximumFlingVelocity() >> 16) + SignalFilter.MAX_RSSI, null, "\u0082\u0085\u0086\u008b\u0081\u0090\u0086\u008f\u0092\u0092\u0094\u008b\u0082\u008c\u0084\u0084\u0098\u0090", objArr32);
            Context applicationContext2 = (Context) cls5.getMethod(((String) objArr32[0]).intern(), null).invoke(null, null);
            if (applicationContext2 != null) {
                if ((applicationContext2 instanceof ContextWrapper) && ((ContextWrapper) applicationContext2).getBaseContext() == null) {
                    applicationContext2 = null;
                } else {
                    applicationContext2 = applicationContext2.getApplicationContext();
                    m = (o + 103) % 128;
                }
            }
            try {
                byte[] bArr = $$d;
                byte b32 = bArr[22];
                Object[] objArr33 = new Object[1];
                p((byte) 44, b32, (short) (b32 | 473), objArr33);
                Class<?> cls6 = Class.forName((String) objArr33[0]);
                Object[] objArr34 = new Object[1];
                p(bArr[556], bArr[22], (short) 77, objArr34);
                String str27 = (String) objArr34[0];
                Object[] objArr35 = new Object[1];
                q(new int[]{0, 23, 0, i15}, true, "\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000", objArr35);
                Class<?> cls7 = Class.forName((String) objArr35[0]);
                Class cls8 = Integer.TYPE;
                objArr5 = (Object[]) cls6.getMethod(str27, cls7, cls8, cls8, cls8).invoke(null, applicationContext2, 0, 0, -1358865179);
                if (applicationContext2 != null) {
                    int i66 = m + 1;
                    o = i66 % 128;
                    try {
                        if (i66 % 2 == 0) {
                            Object objE20 = e.e(1250979643);
                            if (objE20 == null) {
                                int pressedStateDuration5 = 1105 - (ViewConfiguration.getPressedStateDuration() >> 16);
                                int maximumFlingVelocity = 18 - (ViewConfiguration.getMaximumFlingVelocity() >> 16);
                                char cIndexOf3 = (char) (TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 3186);
                                byte b33 = (byte) 0;
                                byte b34 = b33;
                                Object[] objArr36 = new Object[1];
                                l(b33, b34, (byte) (b34 + 5), objArr36);
                                objE20 = e.a(pressedStateDuration5, maximumFlingVelocity, cIndexOf3, -319531486, false, (String) objArr36[0], null);
                            }
                            ((Field) objE20).set(null, objArr5);
                            lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, new Class[1]).invoke(null, null)).longValue());
                            objE7 = e.e(1248209080);
                            if (objE7 == null) {
                                int absoluteGravity2 = 1105 - Gravity.getAbsoluteGravity(0, 0);
                                minimumFlingVelocity = (ViewConfiguration.getEdgeSlop() >> 16) + 18;
                                char mode3 = (char) (3186 - View.MeasureSpec.getMode(0));
                                byte b35 = (byte) 0;
                                byte b36 = b35;
                                c3 = 3;
                                Object[] objArr37 = new Object[1];
                                l(b35, b36, (byte) (b36 | 8), objArr37);
                                str = (String) objArr37[0];
                                clsArr = null;
                                i4 = -335408735;
                                z = false;
                                i5 = absoluteGravity2;
                                c4 = mode3;
                                objE7 = e.a(i5, minimumFlingVelocity, c4, i4, z, str, clsArr);
                            } else {
                                c3 = 3;
                            }
                        } else {
                            c3 = 3;
                            Object objE21 = e.e(1250979643);
                            if (objE21 == null) {
                                int packedPositionGroup = 1105 - ExpandableListView.getPackedPositionGroup(j2);
                                int trimmedLength = 18 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING);
                                char cMakeMeasureSpec = (char) (3186 - View.MeasureSpec.makeMeasureSpec(0, 0));
                                byte b37 = (byte) 0;
                                byte b38 = b37;
                                Object[] objArr38 = new Object[1];
                                l(b37, b38, (byte) (b38 + 5), objArr38);
                                objE21 = e.a(packedPositionGroup, trimmedLength, cMakeMeasureSpec, -319531486, false, (String) objArr38[0], null);
                            }
                            ((Field) objE21).set(null, objArr5);
                            lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                            objE7 = e.e(1248209080);
                            if (objE7 == null) {
                                int packedPositionType = 1105 - ExpandableListView.getPackedPositionType(j2);
                                minimumFlingVelocity = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 18;
                                char cLastIndexOf = (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 3187);
                                byte b39 = (byte) 0;
                                byte b40 = b39;
                                Object[] objArr39 = new Object[1];
                                l(b39, b40, (byte) (b40 | 8), objArr39);
                                str = (String) objArr39[0];
                                clsArr = null;
                                i4 = -335408735;
                                z = false;
                                i5 = packedPositionType;
                                c4 = cLastIndexOf;
                                objE7 = e.a(i5, minimumFlingVelocity, c4, i4, z, str, clsArr);
                            }
                        }
                        ((Field) objE7).set(null, lValueOf);
                    } catch (Exception unused3) {
                        throw new RuntimeException();
                    }
                }
                i10 = ((int[]) objArr5[1])[0];
                i11 = ((int[]) objArr5[0])[0];
                if (i11 == i10) {
                    throw new RuntimeException(String.valueOf(i11));
                }
                o = (m + 51) % 128;
                objArr6 = new Object[4];
                objArr6[0] = new int[]{i};
                objArr6[1] = new int[]{i};
                objArr6[c3] = new int[1];
                int i67 = ((int[]) objArr5[c3])[0];
                int i68 = ((int[]) objArr5[0])[0];
                int i69 = ((int[]) objArr5[1])[0];
                objArr6[2] = (String) objArr5[2];
                int i70 = (int) Runtime.getRuntime().totalMemory();
                int i71 = i67 + (-979853188) + (((~((-60819623) | (~i70))) | (-666893823)) * (-591)) + ((i70 | (-60819623)) * 591);
                int i72 = (i71 << 13) ^ i71;
                int i73 = i72 ^ (i72 >>> 17);
                ((int[]) objArr6[c3])[0] = i73 ^ (i73 << 5);
                objE8 = e.e(1250056122);
                if (objE8 == null) {
                    int iNormalizeMetaState3 = 1105 - KeyEvent.normalizeMetaState(0);
                    int iNormalizeMetaState4 = KeyEvent.normalizeMetaState(0) + 18;
                    char c14 = (char) ((ExpandableListView.getPackedPositionForGroup(0) > j2 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == j2 ? 0 : -1)) + 3186);
                    byte b41 = (byte) 0;
                    byte b42 = b41;
                    Object[] objArr40 = new Object[1];
                    l(b41, b42, (byte) (b42 | 6), objArr40);
                    objE8 = e.a(iNormalizeMetaState3, iNormalizeMetaState4, c14, -320442717, false, (String) objArr40[0], null);
                }
                j3 = ((Field) objE8).getLong(null);
                if (j3 != -1) {
                    o = (m + 31) % 128;
                    if (j3 + 2001 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                        objE14 = e.e(1255597248);
                        if (objE14 == null) {
                            int doubleTapTimeout2 = 1105 - (ViewConfiguration.getDoubleTapTimeout() >> 16);
                            int i74 = 19 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
                            char cArgb = (char) (3186 - Color.argb(0, 0, 0, 0));
                            byte b43 = (byte) 0;
                            byte b44 = b43;
                            Object[] objArr41 = new Object[1];
                            l(b43, b44, b44, objArr41);
                            objE14 = e.a(doubleTapTimeout2, i74, cArgb, -323822119, false, (String) objArr41[0], null);
                        }
                        Object[] objArr42 = (Object[]) ((Field) objE14).get(null);
                        objArr7 = new Object[4];
                        objArr7[0] = new int[]{i};
                        objArr7[1] = new int[]{i};
                        objArr7[c3] = new int[1];
                        int i75 = ((int[]) objArr42[0])[0];
                        int i76 = ((int[]) objArr42[1])[0];
                        objArr7[2] = (String) objArr42[2];
                        int iUptimeMillis = (int) SystemClock.uptimeMillis();
                        int i77 = (-1828787852) + ((~(iUptimeMillis | 347996841)) * 216);
                        int i78 = ~iUptimeMillis;
                        int i79 = i77 + (((-33554771) | i78) * (-216)) + (((~(i78 | 347996841)) | 379716603) * 216) + 2081596999;
                        int i80 = (i79 << 13) ^ i79;
                        int i81 = i80 ^ (i80 >>> 17);
                        ((int[]) objArr7[c3])[0] = i81 ^ (i81 << 5);
                    } else {
                        byte[] bArr2 = $$d;
                        byte b45 = bArr2[22];
                        Object[] objArr43 = new Object[1];
                        p((byte) 45, b45, (short) (b45 | 517), objArr43);
                        Class<?> cls9 = Class.forName((String) objArr43[0]);
                        byte b46 = bArr2[556];
                        byte b47 = b46;
                        Object[] objArr44 = new Object[1];
                        p(b46, b47, (short) (b47 | 220), objArr44);
                        String str28 = (String) objArr44[0];
                        Class cls10 = Integer.TYPE;
                        objArr7 = (Object[]) cls9.getMethod(str28, cls10, cls10).invoke(null, 0, 2081596999);
                        objE9 = e.e(1255597248);
                        if (objE9 == null) {
                            int modifierMetaStateMask = 1104 - ((byte) KeyEvent.getModifierMetaStateMask());
                            int iAlpha2 = 18 - Color.alpha(0);
                            char c15 = (char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 3185);
                            byte b48 = (byte) 0;
                            byte b49 = b48;
                            Object[] objArr45 = new Object[1];
                            l(b48, b49, b49, objArr45);
                            objE9 = e.a(modifierMetaStateMask, iAlpha2, c15, -323822119, false, (String) objArr45[0], null);
                        }
                        ((Field) objE9).set(null, objArr7);
                        try {
                            Long lValueOf6 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                            objE10 = e.e(1250056122);
                            if (objE10 == null) {
                                int packedPositionGroup2 = 1105 - ExpandableListView.getPackedPositionGroup(j2);
                                int iIndexOf4 = 18 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                                char cResolveOpacity = (char) (Drawable.resolveOpacity(0, 0) + 3186);
                                byte b50 = (byte) 0;
                                byte b51 = b50;
                                Object[] objArr46 = new Object[1];
                                l(b50, b51, (byte) (b51 | 6), objArr46);
                                objE10 = e.a(packedPositionGroup2, iIndexOf4, cResolveOpacity, -320442717, false, (String) objArr46[0], null);
                            }
                            ((Field) objE10).set(null, lValueOf6);
                        } catch (Exception unused4) {
                            throw new RuntimeException();
                        }
                    }
                } else {
                    byte[] bArr3 = $$d;
                    byte b410 = bArr3[22];
                    Object[] objArr47 = new Object[1];
                    p((byte) 45, b410, (short) (b410 | 517), objArr47);
                    Class<?> cls11 = Class.forName((String) objArr47[0]);
                    byte b411 = bArr3[556];
                    byte b412 = b411;
                    Object[] objArr48 = new Object[1];
                    p(b411, b412, (short) (b412 | 220), objArr48);
                    String str29 = (String) objArr48[0];
                    Class cls12 = Integer.TYPE;
                    objArr7 = (Object[]) cls11.getMethod(str29, cls12, cls12).invoke(null, 0, 2081596999);
                    objE9 = e.e(1255597248);
                    if (objE9 == null) {
                        int modifierMetaStateMask2 = 1104 - ((byte) KeyEvent.getModifierMetaStateMask());
                        int iAlpha3 = 18 - Color.alpha(0);
                        char c16 = (char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 3185);
                        byte b413 = (byte) 0;
                        byte b414 = b413;
                        Object[] objArr49 = new Object[1];
                        l(b413, b414, b414, objArr49);
                        objE9 = e.a(modifierMetaStateMask2, iAlpha3, c16, -323822119, false, (String) objArr49[0], null);
                    }
                    ((Field) objE9).set(null, objArr7);
                    Long lValueOf7 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    objE10 = e.e(1250056122);
                    if (objE10 == null) {
                        int packedPositionGroup3 = 1105 - ExpandableListView.getPackedPositionGroup(j2);
                        int iIndexOf5 = 18 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                        char cResolveOpacity2 = (char) (Drawable.resolveOpacity(0, 0) + 3186);
                        byte b52 = (byte) 0;
                        byte b53 = b52;
                        Object[] objArr410 = new Object[1];
                        l(b52, b53, (byte) (b53 | 6), objArr410);
                        objE10 = e.a(packedPositionGroup3, iIndexOf5, cResolveOpacity2, -320442717, false, (String) objArr410[0], null);
                    }
                    ((Field) objE10).set(null, lValueOf7);
                }
                i12 = ((int[]) objArr7[1])[0];
                i13 = ((int[]) objArr7[0])[0];
                if (i13 == i12) {
                    new ArrayList().add((String) objArr7[2]);
                    throw new RuntimeException(String.valueOf(i13));
                }
                objArr8 = new Object[4];
                objArr8[0] = new int[]{i};
                objArr8[1] = new int[]{i};
                objArr8[c3] = new int[1];
                int i82 = ((int[]) objArr7[c3])[0];
                int i83 = ((int[]) objArr7[0])[0];
                int i84 = ((int[]) objArr7[1])[0];
                objArr8[2] = (String) objArr7[2];
                int iUptimeMillis2 = (int) SystemClock.uptimeMillis();
                int i85 = ~((-706869459) | (~iUptimeMillis2));
                int i86 = i82 + ((((18744576 | i85) | (~(706869458 | iUptimeMillis2))) * (-338)) - 1526554460) + (((~(iUptimeMillis2 | 725614034)) | i85) * 338);
                int i87 = (i86 << 13) ^ i86;
                int i88 = i87 ^ (i87 >>> 17);
                ((int[]) objArr8[c3])[0] = i88 ^ (i88 << 5);
                objE11 = e.e(1249132601);
                if (objE11 == null) {
                    int i89 = (SystemClock.elapsedRealtimeNanos() > j2 ? 1 : (SystemClock.elapsedRealtimeNanos() == j2 ? 0 : -1)) + 1104;
                    int threadPriority = 18 - ((Process.getThreadPriority(0) + 20) >> 6);
                    char pressedStateDuration6 = (char) ((ViewConfiguration.getPressedStateDuration() >> 16) + 3186);
                    byte b54 = (byte) 0;
                    byte b55 = b54;
                    Object[] objArr50 = new Object[1];
                    l(b54, b55, (byte) (b55 | 7), objArr50);
                    objE11 = e.a(i89, threadPriority, pressedStateDuration6, -334464736, false, (String) objArr50[0], null);
                }
                j4 = ((Field) objE11).getLong(null);
                if (j4 != -1 || j4 + 1884 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                    Object[] objArr51 = new Object[1];
                    k(null, 127 - ExpandableListView.getPackedPositionGroup(j2), null, "\u0083\u0081\u008c\u0084\u0097\u0096\u008a\u008b\u0086\u0095\u0086\u008b\u0090\u0094\u0087\u0092\u0092\u0081\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081", objArr51);
                    Class<?> cls13 = Class.forName(((String) objArr51[0]).intern());
                    Object[] objArr52 = new Object[1];
                    k(null, View.MeasureSpec.getSize(0) + SignalFilter.MAX_RSSI, null, "\u0082\u0085\u0086\u008b\u0081\u0090\u0086\u008f\u0092\u0092\u0094\u008b\u0082\u008c\u0084\u0084\u0098\u0090", objArr52);
                    applicationContext = (Context) cls13.getMethod(((String) objArr52[0]).intern(), null).invoke(null, null);
                    if (applicationContext != null) {
                        if (applicationContext instanceof ContextWrapper) {
                            i14 = m + 117;
                            o = i14 % 128;
                            if (i14 % 2 == 0) {
                                int i90 = 51 / 0;
                                if (((ContextWrapper) applicationContext).getBaseContext() == null) {
                                    applicationContext = null;
                                }
                            } else if (((ContextWrapper) applicationContext).getBaseContext() == null) {
                                applicationContext = null;
                            }
                        }
                        applicationContext = applicationContext.getApplicationContext();
                    }
                    Object[] objArr53 = new Object[c3];
                    objArr53[2] = 23863301;
                    objArr53[1] = 0;
                    objArr53[0] = applicationContext;
                    byte b56 = (byte) ($$e & 188);
                    byte[] bArr4 = $$d;
                    Object[] objArr54 = new Object[1];
                    p(b56, bArr4[22], (short) 564, objArr54);
                    Class<?> cls14 = Class.forName((String) objArr54[0]);
                    Object[] objArr55 = new Object[1];
                    p(bArr4[556], bArr4[471], bArr4[1], objArr55);
                    String str30 = (String) objArr55[0];
                    Object[] objArr56 = new Object[1];
                    q(new int[]{0, 23, 0, 8}, true, "\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000", objArr56);
                    Class<?> cls15 = Class.forName((String) objArr56[0]);
                    Class cls16 = Integer.TYPE;
                    objArr9 = (Object[]) cls14.getMethod(str30, cls15, cls16, cls16).invoke(null, objArr53);
                    if (applicationContext != null) {
                        objE12 = e.e(1251903164);
                        if (objE12 == null) {
                            int iIndexOf6 = 1104 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
                            int deadChar = KeyEvent.getDeadChar(0, 0) + 18;
                            char cAlpha = (char) (3186 - Color.alpha(0));
                            byte b57 = (byte) 0;
                            Object[] objArr57 = new Object[1];
                            l(b57, b57, (byte) $$a.length, objArr57);
                            objE12 = e.a(iIndexOf6, deadChar, cAlpha, -319111259, false, (String) objArr57[0], null);
                        }
                        ((Field) objE12).set(null, objArr9);
                        try {
                            Long lValueOf8 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                            objE13 = e.e(1249132601);
                            if (objE13 == null) {
                                int iIndexOf7 = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 1106;
                                int i91 = (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 17;
                                char maxKeyCode = (char) ((KeyEvent.getMaxKeyCode() >> 16) + 3186);
                                byte b58 = (byte) 0;
                                byte b59 = b58;
                                Object[] objArr58 = new Object[1];
                                l(b58, b59, (byte) (b59 | 7), objArr58);
                                objE13 = e.a(iIndexOf7, i91, maxKeyCode, -334464736, false, (String) objArr58[0], null);
                            }
                            ((Field) objE13).set(null, lValueOf8);
                        } catch (Exception unused5) {
                            throw new RuntimeException();
                        }
                    }
                    objArr10 = objArr9;
                } else {
                    Object objE22 = e.e(1251903164);
                    if (objE22 == null) {
                        int i92 = 1106 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                        int edgeSlop4 = (ViewConfiguration.getEdgeSlop() >> 16) + 18;
                        char c17 = (char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 3185);
                        byte b60 = (byte) 0;
                        Object[] objArr59 = new Object[1];
                        l(b60, b60, (byte) $$a.length, objArr59);
                        objE22 = e.a(i92, edgeSlop4, c17, -319111259, false, (String) objArr59[0], null);
                    }
                    Object[] objArr60 = (Object[]) ((Field) objE22).get(null);
                    objArr10 = new Object[4];
                    objArr10[0] = new int[]{i};
                    objArr10[1] = new int[]{i};
                    objArr10[c3] = new int[1];
                    int i93 = ((int[]) objArr60[0])[0];
                    int i94 = ((int[]) objArr60[1])[0];
                    objArr10[2] = (String) objArr60[2];
                    int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
                    int i95 = 1737509456 + (((-538083329) | iFreeMemory) * (-627)) + (((~((-166552931) | iFreeMemory)) | 561160514) * (-627)) + (((~(iFreeMemory | 561160514)) | (~((~iFreeMemory) | 166552930))) * 627) + 23863301;
                    int i96 = (i95 << 13) ^ i95;
                    int i97 = i96 ^ (i96 >>> 17);
                    ((int[]) objArr10[c3])[0] = i97 ^ (i97 << 5);
                }
                if (((int[]) objArr10[0])[0] == ((int[]) objArr10[1])[0]) {
                    throw null;
                }
                Object[] objArr61 = {new int[]{i}, new int[]{i}, str, new int[1]};
                int i98 = ((int[]) objArr10[3])[0];
                int i99 = ((int[]) objArr10[0])[0];
                int i100 = ((int[]) objArr10[1])[0];
                String str31 = (String) objArr10[2];
                int iActiveCount4 = Thread.activeCount();
                int i101 = ~((-803828165) | iActiveCount4);
                int i102 = ~iActiveCount4;
                int i103 = i98 + 1627130820 + ((i101 | (~((-76114720) | i102))) * (-1808)) + (((~((-727716033) | iActiveCount4)) | (~(i102 | (-2588)))) * 904) + (((~(iActiveCount4 | 76114719)) | 76112132 | (~(803828164 | i102))) * 904);
                int i104 = (i103 << 13) ^ i103;
                int i105 = i104 ^ (i104 >>> 17);
                ((int[]) objArr61[3])[0] = i105 ^ (i105 << 5);
                ViewConfiguration.getJumpTapTimeout();
                TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0);
                ViewConfiguration.getZoomControlsTimeout();
                int i106 = ((int[]) objArr6[3])[0];
                int i107 = i106 * i106;
                int i108 = -(1014311134 * i106);
                int i109 = (i107 & i108) + (i107 | i108);
                int i110 = -(i106 * (-1772749386));
                int i111 = (i109 ^ i110) + ((i110 & i109) << 1);
                int i112 = ((i111 | 1092751716) << 1) - (1092751716 ^ i111);
                int i113 = i112 >> 27;
                int i114 = ((i113 & (-63)) + (i113 | (-63))) / 32;
                int i115 = ((i114 | 1) << 1) - (i114 ^ 1);
                int i116 = ((i112 | i115) << 1) - (i115 ^ i112);
                int i117 = i112 >> 23;
                int i118 = ((i117 ^ (-1023)) + ((i117 & (-1023)) << 1)) / 512;
                int i119 = (-((((i118 | 1) << 1) - (i118 ^ 1)) ^ i116)) + 1;
                int i120 = 1339 / ((i119 & (-((((i119 >> 18) - 32767) / 16384) + 2))) * 103);
                new c((byte) 0);
                Object[] objArr62 = new Object[1];
                k(null, AndroidCharacter.getMirror('0') + 'O', null, "®ª\u009d®\u009b\u009d®\u009b", objArr62);
                String strIntern3 = ((String) objArr62[0]).intern();
                Object[] objArr63 = new Object[1];
                k(null, 127 - View.getDefaultSize(0, 0), null, "\u0089\u009f\u0094", objArr63);
                String strConcat = strIntern3.concat(((String) objArr63[0]).intern());
                int i121 = ((int[]) objArr2[9])[0];
                int i122 = i121 * i121;
                int i123 = -(2142023185 * i121);
                int i124 = (i122 ^ i123) + ((i122 & i123) << 1);
                int i125 = -(i121 * (-550138271));
                int i126 = (i124 & i125) + (i125 | i124);
                int i127 = ((i126 | (-1612486479)) << 1) - ((-1612486479) ^ i126);
                int i128 = ((i127 >> 25) - 255) / 128;
                int i129 = ((i128 | 1) << 1) - (i128 ^ 1);
                int i130 = (i127 & i129) + (i129 | i127);
                int i131 = i127 >> 29;
                int i132 = ((i131 & (-15)) + (i131 | (-15))) / 8;
                int i133 = -(i130 ^ ((i132 & 1) + (i132 | 1)));
                int i134 = (i133 & 1) + (i133 | 1);
                int i135 = i134 >> 16;
                int i136 = (((-131071) & i135) + (i135 | (-131071))) / 65536;
                int i137 = (i136 & 1) + (i136 | 1);
                int i138 = 1392840 / (((-(((i137 | 1) << 1) - (i137 ^ 1))) & i134) * 1460);
                int i139 = ((int[]) objArr4[2])[0];
                int i140 = i139 * i139;
                int i141 = -(2061540207 * i139);
                int i142 = (((i140 & i141) + (i140 | i141)) - (~(-(i139 * (-819873183))))) - 1;
                int i143 = ((i142 | 1828778560) << 1) - (1828778560 ^ i142);
                int i144 = i143 >> 19;
                int i145 = ((i144 & (-16383)) + (i144 | (-16383))) / 8192;
                int i146 = (i145 ^ 1) + ((i145 & 1) << 1);
                int i147 = ((i143 | i146) << 1) - (i146 ^ i143);
                int i148 = i143 >> 26;
                int i149 = (((i148 | SignalFilter.MIN_RSSI) << 1) - (i148 ^ SignalFilter.MIN_RSSI)) / 64;
                int i150 = (-((((i149 | 1) << 1) - (i149 ^ 1)) ^ i147)) + 8;
                int i151 = i150 >> 18;
                int i152 = ((i151 ^ (-32767)) + ((i151 & (-32767)) << 1)) / 16384;
                int i153 = (i152 ^ 1) + ((i152 & 1) << 1);
                int i154 = i138 + (3155096 / ((i150 & (-((i153 ^ 1) + ((i153 & 1) << 1)))) * 721));
                int i155 = ((int[]) objArr8[3])[0];
                int i156 = i155 * i155;
                int i157 = -(1085389267 * i155);
                int i158 = (i156 & i157) + (i156 | i157);
                int i159 = -(i155 * (-823331699));
                int i160 = (i158 & i159) + (i159 | i158);
                int i161 = (i160 ^ (-1118721792)) + (((-1118721792) & i160) << 1);
                int i162 = i161 >> 27;
                int i163 = ((i162 & (-63)) + (i162 | (-63))) / 32;
                int i164 = (i161 - (~((i163 & 1) + (i163 | 1)))) - 1;
                int i165 = i161 >> 25;
                int i166 = -(i164 ^ ((((i165 & (-255)) + (i165 | (-255))) / 128) + 1));
                int i167 = (i166 & 1) + (i166 | 1);
                int i168 = (((i167 >> 27) - 63) / 32) + 1;
                int i169 = i154 + (316026 / (((-((i168 & 1) + (i168 | 1))) & i167) * 543));
                int i170 = ((int[]) objArr61[3])[0];
                int i171 = i170 * i170;
                int i172 = -(311261873 * i170);
                int i173 = (i171 & i172) + (i171 | i172);
                int i174 = -(i170 * (-1660704221));
                int i175 = ((i173 ^ i174) + ((i174 & i173) << 1)) - (-626856932);
                int i176 = i175 >> 17;
                int i177 = (((-65535) ^ i176) + ((i176 & (-65535)) << 1)) / 32768;
                int i178 = ((i177 | 1) << 1) - (i177 ^ 1);
                int i179 = (i175 ^ i178) + ((i178 & i175) << 1);
                int i180 = i175 >> 15;
                int i181 = (((-262143) ^ i180) + ((i180 & (-262143)) << 1)) / 131072;
                int i182 = (-((((i181 | 1) << 1) - (i181 ^ 1)) ^ i179)) + 2;
                int i183 = (((i182 >> 26) + SignalFilter.MIN_RSSI) / 64) + 1;
                a = strConcat.substring(i169 + ((-2502450) / ((i182 & (-((i183 ^ 1) + ((i183 & 1) << 1)))) * 603)));
            } catch (Throwable th3) {
                Throwable cause2 = th3.getCause();
                if (cause2 == null) {
                    throw th3;
                }
                throw cause2;
            }
        }
        o = (m + 93) % 128;
        Object objE23 = e.e(1250979643);
        if (objE23 == null) {
            int iIndexOf8 = 1105 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0);
            int scrollBarFadeDuration = 18 - (ViewConfiguration.getScrollBarFadeDuration() >> 16);
            char cNormalizeMetaState = (char) (3186 - KeyEvent.normalizeMetaState(0));
            byte b61 = (byte) 0;
            byte b62 = b61;
            Object[] objArr64 = new Object[1];
            l(b61, b62, (byte) (b62 + 5), objArr64);
            objE23 = e.a(iIndexOf8, scrollBarFadeDuration, cNormalizeMetaState, -319531486, false, (String) objArr64[0], null);
        }
        Object[] objArr65 = (Object[]) ((Field) objE23).get(null);
        objArr5 = new Object[i2];
        objArr5[0] = new int[]{i};
        objArr5[1] = new int[]{i};
        objArr5[3] = new int[1];
        int i184 = ((int[]) objArr65[0])[0];
        int i185 = ((int[]) objArr65[1])[0];
        objArr5[2] = (String) objArr65[2];
        int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
        int i186 = (((2079419992 + ((~((~startElapsedRealtime) | (-1688593))) * 433)) + (((~((-514203981) | startElapsedRealtime)) | (-213509465)) * (-433))) + (((~(startElapsedRealtime | (-213509465))) | (-515892573)) * 433)) - 1358865179;
        int i187 = (i186 << 13) ^ i186;
        int i188 = i187 ^ (i187 >>> 17);
        ((int[]) objArr5[3])[0] = i188 ^ (i188 << 5);
        c3 = 3;
        i10 = ((int[]) objArr5[1])[0];
        i11 = ((int[]) objArr5[0])[0];
        if (i11 == i10) {
            throw new RuntimeException(String.valueOf(i11));
        }
        o = (m + 51) % 128;
        objArr6 = new Object[4];
        objArr6[0] = new int[]{i68};
        objArr6[1] = new int[]{i69};
        objArr6[c3] = new int[1];
        int i610 = ((int[]) objArr5[c3])[0];
        int i611 = ((int[]) objArr5[0])[0];
        int i612 = ((int[]) objArr5[1])[0];
        objArr6[2] = (String) objArr5[2];
        int i710 = (int) Runtime.getRuntime().totalMemory();
        int i711 = i610 + (-979853188) + (((~((-60819623) | (~i710))) | (-666893823)) * (-591)) + ((i710 | (-60819623)) * 591);
        int i712 = (i711 << 13) ^ i711;
        int i713 = i712 ^ (i712 >>> 17);
        ((int[]) objArr6[c3])[0] = i713 ^ (i713 << 5);
        objE8 = e.e(1250056122);
        if (objE8 == null) {
            int iNormalizeMetaState5 = 1105 - KeyEvent.normalizeMetaState(0);
            int iNormalizeMetaState6 = KeyEvent.normalizeMetaState(0) + 18;
            char c18 = (char) ((ExpandableListView.getPackedPositionForGroup(0) > j2 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == j2 ? 0 : -1)) + 3186);
            byte b415 = (byte) 0;
            byte b416 = b415;
            Object[] objArr411 = new Object[1];
            l(b415, b416, (byte) (b416 | 6), objArr411);
            objE8 = e.a(iNormalizeMetaState5, iNormalizeMetaState6, c18, -320442717, false, (String) objArr411[0], null);
        }
        j3 = ((Field) objE8).getLong(null);
        if (j3 != -1) {
            o = (m + 31) % 128;
            if (j3 + 2001 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                objE14 = e.e(1255597248);
                if (objE14 == null) {
                    int doubleTapTimeout3 = 1105 - (ViewConfiguration.getDoubleTapTimeout() >> 16);
                    int i714 = 19 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
                    char cArgb2 = (char) (3186 - Color.argb(0, 0, 0, 0));
                    byte b417 = (byte) 0;
                    byte b418 = b417;
                    Object[] objArr412 = new Object[1];
                    l(b417, b418, b418, objArr412);
                    objE14 = e.a(doubleTapTimeout3, i714, cArgb2, -323822119, false, (String) objArr412[0], null);
                }
                Object[] objArr413 = (Object[]) ((Field) objE14).get(null);
                objArr7 = new Object[4];
                objArr7[0] = new int[]{i75};
                objArr7[1] = new int[]{i76};
                objArr7[c3] = new int[1];
                int i715 = ((int[]) objArr413[0])[0];
                int i716 = ((int[]) objArr413[1])[0];
                objArr7[2] = (String) objArr413[2];
                int iUptimeMillis3 = (int) SystemClock.uptimeMillis();
                int i717 = (-1828787852) + ((~(iUptimeMillis3 | 347996841)) * 216);
                int i718 = ~iUptimeMillis3;
                int i719 = i717 + (((-33554771) | i718) * (-216)) + (((~(i718 | 347996841)) | 379716603) * 216) + 2081596999;
                int i810 = (i719 << 13) ^ i719;
                int i811 = i810 ^ (i810 >>> 17);
                ((int[]) objArr7[c3])[0] = i811 ^ (i811 << 5);
            } else {
                byte[] bArr5 = $$d;
                byte b419 = bArr5[22];
                Object[] objArr414 = new Object[1];
                p((byte) 45, b419, (short) (b419 | 517), objArr414);
                Class<?> cls17 = Class.forName((String) objArr414[0]);
                byte b4110 = bArr5[556];
                byte b4111 = b4110;
                Object[] objArr415 = new Object[1];
                p(b4110, b4111, (short) (b4111 | 220), objArr415);
                String str210 = (String) objArr415[0];
                Class cls18 = Integer.TYPE;
                objArr7 = (Object[]) cls17.getMethod(str210, cls18, cls18).invoke(null, 0, 2081596999);
                objE9 = e.e(1255597248);
                if (objE9 == null) {
                    int modifierMetaStateMask3 = 1104 - ((byte) KeyEvent.getModifierMetaStateMask());
                    int iAlpha4 = 18 - Color.alpha(0);
                    char c19 = (char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 3185);
                    byte b4112 = (byte) 0;
                    byte b4113 = b4112;
                    Object[] objArr416 = new Object[1];
                    l(b4112, b4113, b4113, objArr416);
                    objE9 = e.a(modifierMetaStateMask3, iAlpha4, c19, -323822119, false, (String) objArr416[0], null);
                }
                ((Field) objE9).set(null, objArr7);
                Long lValueOf9 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                objE10 = e.e(1250056122);
                if (objE10 == null) {
                    int packedPositionGroup4 = 1105 - ExpandableListView.getPackedPositionGroup(j2);
                    int iIndexOf9 = 18 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                    char cResolveOpacity3 = (char) (Drawable.resolveOpacity(0, 0) + 3186);
                    byte b510 = (byte) 0;
                    byte b511 = b510;
                    Object[] objArr417 = new Object[1];
                    l(b510, b511, (byte) (b511 | 6), objArr417);
                    objE10 = e.a(packedPositionGroup4, iIndexOf9, cResolveOpacity3, -320442717, false, (String) objArr417[0], null);
                }
                ((Field) objE10).set(null, lValueOf9);
            }
        } else {
            byte[] bArr6 = $$d;
            byte b4114 = bArr6[22];
            Object[] objArr418 = new Object[1];
            p((byte) 45, b4114, (short) (b4114 | 517), objArr418);
            Class<?> cls19 = Class.forName((String) objArr418[0]);
            byte b4115 = bArr6[556];
            byte b4116 = b4115;
            Object[] objArr419 = new Object[1];
            p(b4115, b4116, (short) (b4116 | 220), objArr419);
            String str211 = (String) objArr419[0];
            Class cls110 = Integer.TYPE;
            objArr7 = (Object[]) cls19.getMethod(str211, cls110, cls110).invoke(null, 0, 2081596999);
            objE9 = e.e(1255597248);
            if (objE9 == null) {
                int modifierMetaStateMask4 = 1104 - ((byte) KeyEvent.getModifierMetaStateMask());
                int iAlpha5 = 18 - Color.alpha(0);
                char c110 = (char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 3185);
                byte b4117 = (byte) 0;
                byte b4118 = b4117;
                Object[] objArr4110 = new Object[1];
                l(b4117, b4118, b4118, objArr4110);
                objE9 = e.a(modifierMetaStateMask4, iAlpha5, c110, -323822119, false, (String) objArr4110[0], null);
            }
            ((Field) objE9).set(null, objArr7);
            Long lValueOf10 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
            objE10 = e.e(1250056122);
            if (objE10 == null) {
                int packedPositionGroup5 = 1105 - ExpandableListView.getPackedPositionGroup(j2);
                int iIndexOf10 = 18 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                char cResolveOpacity4 = (char) (Drawable.resolveOpacity(0, 0) + 3186);
                byte b512 = (byte) 0;
                byte b513 = b512;
                Object[] objArr4111 = new Object[1];
                l(b512, b513, (byte) (b513 | 6), objArr4111);
                objE10 = e.a(packedPositionGroup5, iIndexOf10, cResolveOpacity4, -320442717, false, (String) objArr4111[0], null);
            }
            ((Field) objE10).set(null, lValueOf10);
        }
        i12 = ((int[]) objArr7[1])[0];
        i13 = ((int[]) objArr7[0])[0];
        if (i13 == i12) {
            new ArrayList().add((String) objArr7[2]);
            throw new RuntimeException(String.valueOf(i13));
        }
        objArr8 = new Object[4];
        objArr8[0] = new int[]{i83};
        objArr8[1] = new int[]{i84};
        objArr8[c3] = new int[1];
        int i812 = ((int[]) objArr7[c3])[0];
        int i813 = ((int[]) objArr7[0])[0];
        int i814 = ((int[]) objArr7[1])[0];
        objArr8[2] = (String) objArr7[2];
        int iUptimeMillis4 = (int) SystemClock.uptimeMillis();
        int i815 = ~((-706869459) | (~iUptimeMillis4));
        int i816 = i812 + ((((18744576 | i815) | (~(706869458 | iUptimeMillis4))) * (-338)) - 1526554460) + (((~(iUptimeMillis4 | 725614034)) | i815) * 338);
        int i817 = (i816 << 13) ^ i816;
        int i818 = i817 ^ (i817 >>> 17);
        ((int[]) objArr8[c3])[0] = i818 ^ (i818 << 5);
        objE11 = e.e(1249132601);
        if (objE11 == null) {
            int i819 = (SystemClock.elapsedRealtimeNanos() > j2 ? 1 : (SystemClock.elapsedRealtimeNanos() == j2 ? 0 : -1)) + 1104;
            int threadPriority2 = 18 - ((Process.getThreadPriority(0) + 20) >> 6);
            char pressedStateDuration7 = (char) ((ViewConfiguration.getPressedStateDuration() >> 16) + 3186);
            byte b514 = (byte) 0;
            byte b515 = b514;
            Object[] objArr510 = new Object[1];
            l(b514, b515, (byte) (b515 | 7), objArr510);
            objE11 = e.a(i819, threadPriority2, pressedStateDuration7, -334464736, false, (String) objArr510[0], null);
        }
        j4 = ((Field) objE11).getLong(null);
        if (j4 != -1) {
            Object[] objArr511 = new Object[1];
            k(null, 127 - ExpandableListView.getPackedPositionGroup(j2), null, "\u0083\u0081\u008c\u0084\u0097\u0096\u008a\u008b\u0086\u0095\u0086\u008b\u0090\u0094\u0087\u0092\u0092\u0081\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081", objArr511);
            Class<?> cls111 = Class.forName(((String) objArr511[0]).intern());
            Object[] objArr512 = new Object[1];
            k(null, View.MeasureSpec.getSize(0) + SignalFilter.MAX_RSSI, null, "\u0082\u0085\u0086\u008b\u0081\u0090\u0086\u008f\u0092\u0092\u0094\u008b\u0082\u008c\u0084\u0084\u0098\u0090", objArr512);
            applicationContext = (Context) cls111.getMethod(((String) objArr512[0]).intern(), null).invoke(null, null);
            if (applicationContext != null) {
                if (applicationContext instanceof ContextWrapper) {
                    i14 = m + 117;
                    o = i14 % 128;
                    if (i14 % 2 == 0) {
                        int i910 = 51 / 0;
                        if (((ContextWrapper) applicationContext).getBaseContext() == null) {
                            applicationContext = null;
                        }
                    } else if (((ContextWrapper) applicationContext).getBaseContext() == null) {
                        applicationContext = null;
                    }
                }
                applicationContext = applicationContext.getApplicationContext();
            }
            Object[] objArr513 = new Object[c3];
            objArr513[2] = 23863301;
            objArr513[1] = 0;
            objArr513[0] = applicationContext;
            byte b516 = (byte) ($$e & 188);
            byte[] bArr7 = $$d;
            Object[] objArr514 = new Object[1];
            p(b516, bArr7[22], (short) 564, objArr514);
            Class<?> cls112 = Class.forName((String) objArr514[0]);
            Object[] objArr515 = new Object[1];
            p(bArr7[556], bArr7[471], bArr7[1], objArr515);
            String str32 = (String) objArr515[0];
            Object[] objArr516 = new Object[1];
            q(new int[]{0, 23, 0, 8}, true, "\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000", objArr516);
            Class<?> cls113 = Class.forName((String) objArr516[0]);
            Class cls114 = Integer.TYPE;
            objArr9 = (Object[]) cls112.getMethod(str32, cls113, cls114, cls114).invoke(null, objArr513);
            if (applicationContext != null) {
                objE12 = e.e(1251903164);
                if (objE12 == null) {
                    int iIndexOf11 = 1104 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
                    int deadChar2 = KeyEvent.getDeadChar(0, 0) + 18;
                    char cAlpha2 = (char) (3186 - Color.alpha(0));
                    byte b517 = (byte) 0;
                    Object[] objArr517 = new Object[1];
                    l(b517, b517, (byte) $$a.length, objArr517);
                    objE12 = e.a(iIndexOf11, deadChar2, cAlpha2, -319111259, false, (String) objArr517[0], null);
                }
                ((Field) objE12).set(null, objArr9);
                Long lValueOf11 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                objE13 = e.e(1249132601);
                if (objE13 == null) {
                    int iIndexOf12 = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 1106;
                    int i911 = (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 17;
                    char maxKeyCode2 = (char) ((KeyEvent.getMaxKeyCode() >> 16) + 3186);
                    byte b518 = (byte) 0;
                    byte b519 = b518;
                    Object[] objArr518 = new Object[1];
                    l(b518, b519, (byte) (b519 | 7), objArr518);
                    objE13 = e.a(iIndexOf12, i911, maxKeyCode2, -334464736, false, (String) objArr518[0], null);
                }
                ((Field) objE13).set(null, lValueOf11);
            }
            objArr10 = objArr9;
        } else {
            Object[] objArr519 = new Object[1];
            k(null, 127 - ExpandableListView.getPackedPositionGroup(j2), null, "\u0083\u0081\u008c\u0084\u0097\u0096\u008a\u008b\u0086\u0095\u0086\u008b\u0090\u0094\u0087\u0092\u0092\u0081\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081", objArr519);
            Class<?> cls115 = Class.forName(((String) objArr519[0]).intern());
            Object[] objArr5110 = new Object[1];
            k(null, View.MeasureSpec.getSize(0) + SignalFilter.MAX_RSSI, null, "\u0082\u0085\u0086\u008b\u0081\u0090\u0086\u008f\u0092\u0092\u0094\u008b\u0082\u008c\u0084\u0084\u0098\u0090", objArr5110);
            applicationContext = (Context) cls115.getMethod(((String) objArr5110[0]).intern(), null).invoke(null, null);
            if (applicationContext != null) {
                if (applicationContext instanceof ContextWrapper) {
                    i14 = m + 117;
                    o = i14 % 128;
                    if (i14 % 2 == 0) {
                        int i912 = 51 / 0;
                        if (((ContextWrapper) applicationContext).getBaseContext() == null) {
                            applicationContext = null;
                        }
                    } else if (((ContextWrapper) applicationContext).getBaseContext() == null) {
                        applicationContext = null;
                    }
                }
                applicationContext = applicationContext.getApplicationContext();
            }
            Object[] objArr5111 = new Object[c3];
            objArr5111[2] = 23863301;
            objArr5111[1] = 0;
            objArr5111[0] = applicationContext;
            byte b5110 = (byte) ($$e & 188);
            byte[] bArr8 = $$d;
            Object[] objArr5112 = new Object[1];
            p(b5110, bArr8[22], (short) 564, objArr5112);
            Class<?> cls116 = Class.forName((String) objArr5112[0]);
            Object[] objArr5113 = new Object[1];
            p(bArr8[556], bArr8[471], bArr8[1], objArr5113);
            String str33 = (String) objArr5113[0];
            Object[] objArr5114 = new Object[1];
            q(new int[]{0, 23, 0, 8}, true, "\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000", objArr5114);
            Class<?> cls117 = Class.forName((String) objArr5114[0]);
            Class cls118 = Integer.TYPE;
            objArr9 = (Object[]) cls116.getMethod(str33, cls117, cls118, cls118).invoke(null, objArr5111);
            if (applicationContext != null) {
                objE12 = e.e(1251903164);
                if (objE12 == null) {
                    int iIndexOf13 = 1104 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
                    int deadChar3 = KeyEvent.getDeadChar(0, 0) + 18;
                    char cAlpha3 = (char) (3186 - Color.alpha(0));
                    byte b5111 = (byte) 0;
                    Object[] objArr5115 = new Object[1];
                    l(b5111, b5111, (byte) $$a.length, objArr5115);
                    objE12 = e.a(iIndexOf13, deadChar3, cAlpha3, -319111259, false, (String) objArr5115[0], null);
                }
                ((Field) objE12).set(null, objArr9);
                Long lValueOf12 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                objE13 = e.e(1249132601);
                if (objE13 == null) {
                    int iIndexOf14 = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 1106;
                    int i913 = (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 17;
                    char maxKeyCode3 = (char) ((KeyEvent.getMaxKeyCode() >> 16) + 3186);
                    byte b5112 = (byte) 0;
                    byte b5113 = b5112;
                    Object[] objArr5116 = new Object[1];
                    l(b5112, b5113, (byte) (b5113 | 7), objArr5116);
                    objE13 = e.a(iIndexOf14, i913, maxKeyCode3, -334464736, false, (String) objArr5116[0], null);
                }
                ((Field) objE13).set(null, lValueOf12);
            }
            objArr10 = objArr9;
        }
        if (((int[]) objArr10[0])[0] == ((int[]) objArr10[1])[0]) {
            throw null;
        }
        Object[] objArr66 = {new int[]{i99}, new int[]{i100}, str31, new int[1]};
        int i914 = ((int[]) objArr10[3])[0];
        int i915 = ((int[]) objArr10[0])[0];
        int i1010 = ((int[]) objArr10[1])[0];
        String str34 = (String) objArr10[2];
        int iActiveCount5 = Thread.activeCount();
        int i1011 = ~((-803828165) | iActiveCount5);
        int i1012 = ~iActiveCount5;
        int i1013 = i914 + 1627130820 + ((i1011 | (~((-76114720) | i1012))) * (-1808)) + (((~((-727716033) | iActiveCount5)) | (~(i1012 | (-2588)))) * 904) + (((~(iActiveCount5 | 76114719)) | 76112132 | (~(803828164 | i1012))) * 904);
        int i1014 = (i1013 << 13) ^ i1013;
        int i1015 = i1014 ^ (i1014 >>> 17);
        ((int[]) objArr66[3])[0] = i1015 ^ (i1015 << 5);
        ViewConfiguration.getJumpTapTimeout();
        TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0);
        ViewConfiguration.getZoomControlsTimeout();
        int i1016 = ((int[]) objArr6[3])[0];
        int i1017 = i1016 * i1016;
        int i1018 = -(1014311134 * i1016);
        int i1019 = (i1017 & i1018) + (i1017 | i1018);
        int i1110 = -(i1016 * (-1772749386));
        int i1111 = (i1019 ^ i1110) + ((i1110 & i1019) << 1);
        int i1112 = ((i1111 | 1092751716) << 1) - (1092751716 ^ i1111);
        int i1113 = i1112 >> 27;
        int i1114 = ((i1113 & (-63)) + (i1113 | (-63))) / 32;
        int i1115 = ((i1114 | 1) << 1) - (i1114 ^ 1);
        int i1116 = ((i1112 | i1115) << 1) - (i1115 ^ i1112);
        int i1117 = i1112 >> 23;
        int i1118 = ((i1117 ^ (-1023)) + ((i1117 & (-1023)) << 1)) / 512;
        int i1119 = (-((((i1118 | 1) << 1) - (i1118 ^ 1)) ^ i1116)) + 1;
        int i1210 = 1339 / ((i1119 & (-((((i1119 >> 18) - 32767) / 16384) + 2))) * 103);
        new c((byte) 0);
        Object[] objArr67 = new Object[1];
        k(null, AndroidCharacter.getMirror('0') + 'O', null, "®ª\u009d®\u009b\u009d®\u009b", objArr67);
        String strIntern4 = ((String) objArr67[0]).intern();
        Object[] objArr68 = new Object[1];
        k(null, 127 - View.getDefaultSize(0, 0), null, "\u0089\u009f\u0094", objArr68);
        String strConcat2 = strIntern4.concat(((String) objArr68[0]).intern());
        int i1211 = ((int[]) objArr2[9])[0];
        int i1212 = i1211 * i1211;
        int i1213 = -(2142023185 * i1211);
        int i1214 = (i1212 ^ i1213) + ((i1212 & i1213) << 1);
        int i1215 = -(i1211 * (-550138271));
        int i1216 = (i1214 & i1215) + (i1215 | i1214);
        int i1217 = ((i1216 | (-1612486479)) << 1) - ((-1612486479) ^ i1216);
        int i1218 = ((i1217 >> 25) - 255) / 128;
        int i1219 = ((i1218 | 1) << 1) - (i1218 ^ 1);
        int i1310 = (i1217 & i1219) + (i1219 | i1217);
        int i1311 = i1217 >> 29;
        int i1312 = ((i1311 & (-15)) + (i1311 | (-15))) / 8;
        int i1313 = -(i1310 ^ ((i1312 & 1) + (i1312 | 1)));
        int i1314 = (i1313 & 1) + (i1313 | 1);
        int i1315 = i1314 >> 16;
        int i1316 = (((-131071) & i1315) + (i1315 | (-131071))) / 65536;
        int i1317 = (i1316 & 1) + (i1316 | 1);
        int i1318 = 1392840 / (((-(((i1317 | 1) << 1) - (i1317 ^ 1))) & i1314) * 1460);
        int i1319 = ((int[]) objArr4[2])[0];
        int i1410 = i1319 * i1319;
        int i1411 = -(2061540207 * i1319);
        int i1412 = (((i1410 & i1411) + (i1410 | i1411)) - (~(-(i1319 * (-819873183))))) - 1;
        int i1413 = ((i1412 | 1828778560) << 1) - (1828778560 ^ i1412);
        int i1414 = i1413 >> 19;
        int i1415 = ((i1414 & (-16383)) + (i1414 | (-16383))) / 8192;
        int i1416 = (i1415 ^ 1) + ((i1415 & 1) << 1);
        int i1417 = ((i1413 | i1416) << 1) - (i1416 ^ i1413);
        int i1418 = i1413 >> 26;
        int i1419 = (((i1418 | SignalFilter.MIN_RSSI) << 1) - (i1418 ^ SignalFilter.MIN_RSSI)) / 64;
        int i1510 = (-((((i1419 | 1) << 1) - (i1419 ^ 1)) ^ i1417)) + 8;
        int i1511 = i1510 >> 18;
        int i1512 = ((i1511 ^ (-32767)) + ((i1511 & (-32767)) << 1)) / 16384;
        int i1513 = (i1512 ^ 1) + ((i1512 & 1) << 1);
        int i1514 = i1318 + (3155096 / ((i1510 & (-((i1513 ^ 1) + ((i1513 & 1) << 1)))) * 721));
        int i1515 = ((int[]) objArr8[3])[0];
        int i1516 = i1515 * i1515;
        int i1517 = -(1085389267 * i1515);
        int i1518 = (i1516 & i1517) + (i1516 | i1517);
        int i1519 = -(i1515 * (-823331699));
        int i1610 = (i1518 & i1519) + (i1519 | i1518);
        int i1611 = (i1610 ^ (-1118721792)) + (((-1118721792) & i1610) << 1);
        int i1612 = i1611 >> 27;
        int i1613 = ((i1612 & (-63)) + (i1612 | (-63))) / 32;
        int i1614 = (i1611 - (~((i1613 & 1) + (i1613 | 1)))) - 1;
        int i1615 = i1611 >> 25;
        int i1616 = -(i1614 ^ ((((i1615 & (-255)) + (i1615 | (-255))) / 128) + 1));
        int i1617 = (i1616 & 1) + (i1616 | 1);
        int i1618 = (((i1617 >> 27) - 63) / 32) + 1;
        int i1619 = i1514 + (316026 / (((-((i1618 & 1) + (i1618 | 1))) & i1617) * 543));
        int i1710 = ((int[]) objArr66[3])[0];
        int i1711 = i1710 * i1710;
        int i1712 = -(311261873 * i1710);
        int i1713 = (i1711 & i1712) + (i1711 | i1712);
        int i1714 = -(i1710 * (-1660704221));
        int i1715 = ((i1713 ^ i1714) + ((i1714 & i1713) << 1)) - (-626856932);
        int i1716 = i1715 >> 17;
        int i1717 = (((-65535) ^ i1716) + ((i1716 & (-65535)) << 1)) / 32768;
        int i1718 = ((i1717 | 1) << 1) - (i1717 ^ 1);
        int i1719 = (i1715 ^ i1718) + ((i1718 & i1715) << 1);
        int i189 = i1715 >> 15;
        int i1810 = (((-262143) ^ i189) + ((i189 & (-262143)) << 1)) / 131072;
        int i1811 = (-((((i1810 | 1) << 1) - (i1810 ^ 1)) ^ i1719)) + 2;
        int i1812 = (((i1811 >> 26) + SignalFilter.MIN_RSSI) / 64) + 1;
        a = strConcat2.substring(i1619 + ((-2502450) / ((i1811 & (-((i1812 ^ 1) + ((i1812 & 1) << 1)))) * 603)));
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0928  */
    /* JADX WARN: Code duplicated, block: B:109:0x0a2f A[PHI: r8
  0x0a2f: PHI (r8v134 java.lang.Object[]) = (r8v92 java.lang.Object[]), (r8v136 java.lang.Object[]) binds: [B:121:0x0aff, B:108:0x09bc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:110:0x0a33  */
    /* JADX WARN: Code duplicated, block: B:112:0x0a73  */
    /* JADX WARN: Code duplicated, block: B:114:0x0a77  */
    /* JADX WARN: Code duplicated, block: B:119:0x0a85  */
    /* JADX WARN: Code duplicated, block: B:122:0x0b01  */
    /* JADX WARN: Code duplicated, block: B:124:0x0b0a  */
    /* JADX WARN: Code duplicated, block: B:129:0x0b69  */
    /* JADX WARN: Code duplicated, block: B:130:0x0ba4  */
    /* JADX WARN: Code duplicated, block: B:136:0x0bc0  */
    /* JADX WARN: Code duplicated, block: B:138:0x0c3c  */
    /* JADX WARN: Code duplicated, block: B:141:0x0c7c  */
    /* JADX WARN: Code duplicated, block: B:148:0x0d69  */
    /* JADX WARN: Code duplicated, block: B:151:0x0d84 A[Catch: all -> 0x0f85, TryCatch #6 {all -> 0x0f85, blocks: (B:149:0x0d6a, B:151:0x0d84, B:152:0x0dbe, B:16:0x015f, B:18:0x0175, B:20:0x01b2), top: B:199:0x015f }] */
    /* JADX WARN: Code duplicated, block: B:155:0x0dcf  */
    /* JADX WARN: Code duplicated, block: B:160:0x0e2c  */
    /* JADX WARN: Code duplicated, block: B:164:0x0e76  */
    /* JADX WARN: Code duplicated, block: B:166:0x0f1b  */
    /* JADX WARN: Code duplicated, block: B:170:0x0f65  */
    /* JADX WARN: Code duplicated, block: B:70:0x0541  */
    /* JADX WARN: Code duplicated, block: B:71:0x05b6  */
    /* JADX WARN: Code duplicated, block: B:74:0x0630  */
    /* JADX WARN: Code duplicated, block: B:83:0x0738  */
    /* JADX WARN: Code duplicated, block: B:87:0x0793  */
    /* JADX WARN: Code duplicated, block: B:92:0x07eb  */
    /* JADX WARN: Code duplicated, block: B:96:0x0834  */
    /* JADX WARN: Code duplicated, block: B:97:0x08a3  */
    public b() throws Throwable {
        float f2;
        Object[] objArr;
        Object[] objArr2;
        int i2;
        int i3;
        Object objE;
        long j2;
        Object[] objArr3;
        Object objE2;
        Object objE3;
        int i4;
        int i5;
        Object objE4;
        long j3;
        char c2;
        Context applicationContext;
        Object[] objArr4;
        Object objE5;
        Object objE6;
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
        Object[] objArr6 = new Object[1];
        k(null, 127 - (ViewConfiguration.getFadingEdgeLength() >> 16), null, "\u0091\u0090\u0085\u008f\u008e\u008d\u008c\u008b\u0088\u008a\u0089\u0087\u0088\u0085\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081", objArr6);
        String strIntern = ((String) objArr6[0]).intern();
        Object[] objArr7 = new Object[1];
        k(null, 127 - (ViewConfiguration.getTapTimeout() >> 16), null, "\u008c\u008d\u0086\u008b\u008f\u0081\u008c\u0093\u0083\u008c\u0088\u0092\u0081\u008f\u008c", objArr7);
        String strIntern2 = ((String) objArr7[0]).intern();
        Object objE11 = e.e(-1809090998);
        if (objE11 == null) {
            int packedPositionType = ExpandableListView.getPackedPositionType(0L) + 1293;
            int i14 = 19 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1));
            char cLastIndexOf = (char) ((-1) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'));
            byte b2 = (byte) 0;
            Object[] objArr8 = new Object[1];
            l(b2, b2, (byte) $$a.length, objArr8);
            objE11 = e.a(packedPositionType, i14, cLastIndexOf, 844058451, false, (String) objArr8[0], null);
        }
        long j5 = ((Field) objE11).getLong(null);
        long j10 = -1;
        int i15 = 3;
        int i16 = 2;
        if (j5 == -1 || j5 + 2027 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            j10 = -1;
            f2 = 0.0f;
            try {
                Object[] objArr9 = {0, 1071002089};
                Object objE12 = e.e(1971195958);
                if (objE12 == null) {
                    int i17 = 1293 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                    int mode = View.MeasureSpec.getMode(0) + 19;
                    char mirror = (char) ('0' - AndroidCharacter.getMirror('0'));
                    byte b3 = (byte) 0;
                    byte b4 = b3;
                    Object[] objArr10 = new Object[1];
                    l(b3, b4, (byte) (b4 | 7), objArr10);
                    String str = (String) objArr10[0];
                    Class cls = Integer.TYPE;
                    objE12 = e.a(i17, mode, mirror, -753260241, false, str, new Class[]{cls, cls});
                }
                objArr = (Object[]) ((Method) objE12).invoke(null, objArr9);
                Object objE13 = e.e(-1812785082);
                if (objE13 == null) {
                    int maximumDrawingCacheSize = 1293 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                    int iLastIndexOf = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 20;
                    char deadChar = (char) KeyEvent.getDeadChar(0, 0);
                    byte b5 = (byte) 0;
                    byte b10 = b5;
                    Object[] objArr11 = new Object[1];
                    l(b5, b10, (byte) (b10 | 8), objArr11);
                    objE13 = e.a(maximumDrawingCacheSize, iLastIndexOf, deadChar, 899096927, false, (String) objArr11[0], null);
                }
                ((Field) objE13).set(null, objArr);
                try {
                    Long lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    Object objE14 = e.e(-1809090998);
                    if (objE14 == null) {
                        int i18 = (ViewConfiguration.getZoomControlsTimeout() > r8 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == r8 ? 0 : -1)) + 1292;
                        int i19 = 19 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
                        char cIndexOf = (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                        byte b11 = (byte) 0;
                        Object[] objArr12 = new Object[1];
                        l(b11, b11, (byte) $$a.length, objArr12);
                        objE14 = e.a(i18, i19, cIndexOf, 844058451, false, (String) objArr12[0], null);
                    }
                    ((Field) objE14).set(null, lValueOf);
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
            Object objE15 = e.e(-1812785082);
            if (objE15 == null) {
                int mode2 = View.MeasureSpec.getMode(0) + 1293;
                int mirror2 = AndroidCharacter.getMirror('0') - 29;
                char cLastIndexOf2 = (char) ((-1) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0));
                byte b12 = (byte) 0;
                byte b13 = b12;
                f2 = 0.0f;
                Object[] objArr13 = new Object[1];
                l(b12, b13, (byte) (b13 | 8), objArr13);
                objE15 = e.a(mode2, mirror2, cLastIndexOf2, 899096927, false, (String) objArr13[0], null);
            } else {
                f2 = 0.0f;
            }
            Object[] objArr14 = (Object[]) ((Field) objE15).get(null);
            objArr = new Object[]{new int[]{i}, new int[]{i}, new int[1]};
            int i20 = ((int[]) objArr14[0])[0];
            int i21 = ((int[]) objArr14[1])[0];
            int elapsedCpuTime = (int) Process.getElapsedCpuTime();
            int i22 = ~elapsedCpuTime;
            int i23 = 434901072 + (((~((-439291410) | i22)) | 405146128) * (-1188));
            int i24 = (~(elapsedCpuTime | 439291409)) | 405146128;
            int i25 = ~(1022810750 | i22);
            int i26 = i23 + ((i24 | i25) * 594) + (((~(439291409 | i22)) | (-1056956032) | i25) * 594) + 1071002089;
            int i27 = (i26 << 13) ^ i26;
            int i28 = i27 ^ (i27 >>> 17);
            ((int[]) objArr[2])[0] = i28 ^ (i28 << 5);
            i15 = 3;
            i16 = 2;
        }
        Object obj = objArr[1];
        int i29 = ((int[]) obj)[0];
        Object obj2 = objArr[0];
        if (((int[]) obj2)[0] != i29) {
            throw null;
        }
        Object[] objArr15 = {new int[1], new int[1], new int[1]};
        int i30 = ((int[]) objArr[i16])[0];
        int i31 = ((int[]) obj2)[0];
        int i32 = ((int[]) obj)[0];
        ((int[]) objArr15[0])[0] = i31;
        ((int[]) objArr15[1])[0] = i32;
        int iNextInt = new Random().nextInt();
        int i33 = ~iNextInt;
        int i34 = i30 + 2103942151 + (((~((-882775540) | i33)) | (~(iNextInt | (-299256199)))) * 333) + (((~(iNextInt | (-882775540))) | (~(i33 | (-299256199)))) * 333);
        int i35 = (i34 << 13) ^ i34;
        int i36 = i35 ^ (i35 >>> 17);
        ((int[]) objArr15[i16])[0] = i36 ^ (i36 << 5);
        Object objE16 = e.e(1248209080);
        if (objE16 == null) {
            int i37 = 1106 - (SystemClock.currentThreadTimeMillis() > j10 ? 1 : (SystemClock.currentThreadTimeMillis() == j10 ? 0 : -1));
            int iArgb = Color.argb(0, 0, 0, 0) + 18;
            char maximumFlingVelocity = (char) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 3186);
            byte b14 = (byte) 0;
            byte b15 = b14;
            Object[] objArr16 = new Object[1];
            l(b14, b15, (byte) (b15 | 8), objArr16);
            objE16 = e.a(i37, iArgb, maximumFlingVelocity, -335408735, false, (String) objArr16[0], null);
        }
        long j11 = ((Field) objE16).getLong(null);
        int i38 = 8;
        if (j11 == j10 || j11 + 1905 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            Object[] objArr17 = new Object[1];
            k(null, 126 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING), null, "\u0083\u0081\u008c\u0084\u0097\u0096\u008a\u008b\u0086\u0095\u0086\u008b\u0090\u0094\u0087\u0092\u0092\u0081\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081", objArr17);
            Class<?> cls2 = Class.forName(((String) objArr17[0]).intern());
            Object[] objArr18 = new Object[1];
            k(null, TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 128, null, "\u0082\u0085\u0086\u008b\u0081\u0090\u0086\u008f\u0092\u0092\u0094\u008b\u0082\u008c\u0084\u0084\u0098\u0090", objArr18);
            Context applicationContext2 = (Context) cls2.getMethod(((String) objArr18[0]).intern(), null).invoke(null, null);
            applicationContext2 = applicationContext2 != null ? ((applicationContext2 instanceof ContextWrapper) && ((ContextWrapper) applicationContext2).getBaseContext() == null) ? null : applicationContext2.getApplicationContext() : applicationContext2;
            try {
                Object[] objArr19 = new Object[4];
                objArr19[i15] = 405512819;
                objArr19[i16] = 0;
                objArr19[1] = 0;
                objArr19[0] = applicationContext2;
                byte[] bArr = $$d;
                Object[] objArr20 = new Object[1];
                p(bArr[1], bArr[22], bArr[556], objArr20);
                Class<?> cls3 = Class.forName((String) objArr20[0]);
                Object[] objArr21 = new Object[1];
                p(bArr[556], bArr[471], bArr[1], objArr21);
                String str2 = (String) objArr21[0];
                Object[] objArr22 = new Object[1];
                q(new int[]{0, 23, 0, 8}, true, "\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000", objArr22);
                Class<?> cls4 = Class.forName((String) objArr22[0]);
                Class cls5 = Integer.TYPE;
                objArr2 = (Object[]) cls3.getMethod(str2, cls4, cls5, cls5, cls5).invoke(null, objArr19);
                if (applicationContext2 != null) {
                    Object objE17 = e.e(1250979643);
                    if (objE17 == null) {
                        int scrollBarSize = 1105 - (ViewConfiguration.getScrollBarSize() >> 8);
                        int i39 = (ViewConfiguration.getScrollFriction() > f2 ? 1 : (ViewConfiguration.getScrollFriction() == f2 ? 0 : -1)) + 17;
                        char cMyTid = (char) ((Process.myTid() >> 22) + 3186);
                        byte b16 = (byte) 0;
                        byte b17 = b16;
                        Object[] objArr23 = new Object[1];
                        l(b16, b17, (byte) (b17 + 5), objArr23);
                        objE17 = e.a(scrollBarSize, i39, cMyTid, -319531486, false, (String) objArr23[0], null);
                    }
                    ((Field) objE17).set(null, objArr2);
                    try {
                        Long lValueOf2 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        Object objE18 = e.e(1248209080);
                        if (objE18 == null) {
                            int i40 = (Process.getElapsedCpuTime() > r8 ? 1 : (Process.getElapsedCpuTime() == r8 ? 0 : -1)) + 1104;
                            int pressedStateDuration = (ViewConfiguration.getPressedStateDuration() >> 16) + 18;
                            char c3 = (char) ((SystemClock.elapsedRealtimeNanos() > r8 ? 1 : (SystemClock.elapsedRealtimeNanos() == r8 ? 0 : -1)) + 3185);
                            byte b18 = (byte) 0;
                            byte b19 = b18;
                            Object[] objArr24 = new Object[1];
                            l(b18, b19, (byte) (b19 | 8), objArr24);
                            objE18 = e.a(i40, pressedStateDuration, c3, -335408735, false, (String) objArr24[0], null);
                        }
                        ((Field) objE18).set(null, lValueOf2);
                    } catch (Exception unused2) {
                        throw new RuntimeException();
                    }
                }
                i2 = ((int[]) objArr2[1])[0];
                i3 = ((int[]) objArr2[0])[0];
                if (i3 == i2) {
                    Object[] objArr25 = new Object[4];
                    objArr25[0] = new int[]{i};
                    objArr25[1] = new int[]{i};
                    objArr25[i15] = new int[1];
                    int i41 = ((int[]) objArr2[i15])[0];
                    int i42 = ((int[]) objArr2[0])[0];
                    int i43 = ((int[]) objArr2[1])[0];
                    objArr25[i16] = (String) objArr2[i16];
                    int priority = Thread.currentThread().getPriority();
                    int i44 = ~priority;
                    int i45 = i41 + 329308810 + (((~((-8359) | i44)) | (~((-541639001) | priority)) | (~((-186057729) | priority))) * 765) + (((~((-541647359) | i44)) | 8358) * 1530) + (((~(priority | (-541647359))) | (~(i44 | (-186057729)))) * 765);
                    int i46 = (i45 << 13) ^ i45;
                    int i47 = i46 ^ (i46 >>> 17);
                    ((int[]) objArr25[i15])[0] = i47 ^ (i47 << 5);
                } else {
                    Toast.makeText((Context) null, i3 / (((i3 - 1) * i3) % 2), 0).show();
                    Object[] objArr26 = new Object[4];
                    objArr26[0] = new int[]{i};
                    objArr26[1] = new int[]{i};
                    objArr26[i15] = new int[1];
                    int i48 = ((int[]) objArr2[i15])[0];
                    int i49 = ((int[]) objArr2[0])[0];
                    int i50 = ((int[]) objArr2[1])[0];
                    objArr26[i16] = (String) objArr2[i16];
                    int i51 = ~((int) SystemClock.uptimeMillis());
                    int i52 = ~(240647412 | i51);
                    int i53 = i48 + (-1308812204) + ((i52 | 487066032) * 764) + (((~(i51 | 487066032)) | 39318596) * (-1528)) + ((325055812 | i52) * 764);
                    int i54 = (i53 << 13) ^ i53;
                    int i55 = i54 ^ (i54 >>> 17);
                    ((int[]) objArr26[i15])[0] = i55 ^ (i55 << 5);
                }
                objE = e.e(1250056122);
                if (objE == null) {
                    int iCombineMeasuredStates = 1105 - View.combineMeasuredStates(0, 0);
                    int i56 = (TypedValue.complexToFloat(0) > f2 ? 1 : (TypedValue.complexToFloat(0) == f2 ? 0 : -1)) + 18;
                    char cLastIndexOf3 = (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 3187);
                    byte b20 = (byte) 0;
                    byte b21 = b20;
                    Object[] objArr27 = new Object[1];
                    l(b20, b21, (byte) (b21 | 6), objArr27);
                    objE = e.a(iCombineMeasuredStates, i56, cLastIndexOf3, -320442717, false, (String) objArr27[0], null);
                }
                j2 = ((Field) objE).getLong(null);
                if (j2 != j10 || j2 + 2010 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                    Object[] objArr28 = new Object[i16];
                    objArr28[1] = 1614903220;
                    objArr28[0] = 0;
                    byte b22 = (byte) ($$e & 190);
                    byte[] bArr2 = $$d;
                    Object[] objArr29 = new Object[1];
                    p(b22, bArr2[22], bArr2[1], objArr29);
                    Class<?> cls6 = Class.forName((String) objArr29[0]);
                    Object[] objArr30 = new Object[1];
                    p(bArr2[556], bArr2[22], (short) 77, objArr30);
                    String str3 = (String) objArr30[0];
                    Class cls7 = Integer.TYPE;
                    objArr3 = (Object[]) cls6.getMethod(str3, cls7, cls7).invoke(null, objArr28);
                    objE2 = e.e(1255597248);
                    if (objE2 == null) {
                        int jumpTapTimeout = (ViewConfiguration.getJumpTapTimeout() >> 16) + 1105;
                        int i57 = 19 - (SystemClock.elapsedRealtimeNanos() > r8 ? 1 : (SystemClock.elapsedRealtimeNanos() == r8 ? 0 : -1));
                        char cResolveOpacity = (char) (3186 - Drawable.resolveOpacity(0, 0));
                        byte b23 = (byte) 0;
                        byte b24 = b23;
                        Object[] objArr31 = new Object[1];
                        l(b23, b24, b24, objArr31);
                        objE2 = e.a(jumpTapTimeout, i57, cResolveOpacity, -323822119, false, (String) objArr31[0], null);
                    }
                    ((Field) objE2).set(null, objArr3);
                    try {
                        Long lValueOf3 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        objE3 = e.e(1250056122);
                        if (objE3 == null) {
                            int iCombineMeasuredStates2 = 1105 - View.combineMeasuredStates(0, 0);
                            int i58 = (ExpandableListView.getPackedPositionForChild(0, 0) > r8 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == r8 ? 0 : -1)) + 19;
                            char scrollBarSize2 = (char) (3186 - (ViewConfiguration.getScrollBarSize() >> 8));
                            byte b25 = (byte) 0;
                            byte b26 = b25;
                            Object[] objArr32 = new Object[1];
                            l(b25, b26, (byte) (b26 | 6), objArr32);
                            objE3 = e.a(iCombineMeasuredStates2, i58, scrollBarSize2, -320442717, false, (String) objArr32[0], null);
                        }
                        ((Field) objE3).set(null, lValueOf3);
                    } catch (Exception unused3) {
                        throw new RuntimeException();
                    }
                } else {
                    Object objE19 = e.e(1255597248);
                    if (objE19 == null) {
                        float f3 = f2;
                        int i59 = 1105 - (TypedValue.complexToFraction(0, f3, f3) > f3 ? 1 : (TypedValue.complexToFraction(0, f3, f3) == f3 ? 0 : -1));
                        int iIndexOf = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 19;
                        char mode3 = (char) (View.MeasureSpec.getMode(0) + 3186);
                        byte b27 = (byte) 0;
                        byte b28 = b27;
                        Object[] objArr33 = new Object[1];
                        l(b27, b28, b28, objArr33);
                        objE19 = e.a(i59, iIndexOf, mode3, -323822119, false, (String) objArr33[0], null);
                    }
                    Object[] objArr34 = (Object[]) ((Field) objE19).get(null);
                    objArr3 = new Object[4];
                    objArr3[0] = new int[]{i};
                    objArr3[1] = new int[]{i};
                    objArr3[i15] = new int[1];
                    int i60 = ((int[]) objArr34[0])[0];
                    int i61 = ((int[]) objArr34[1])[0];
                    objArr3[i16] = (String) objArr34[i16];
                    int iNextInt2 = new Random().nextInt();
                    int i62 = 1659173592 + (((~(234115350 | iNextInt2)) | 77594628) * (-502)) + ((~((~iNextInt2) | 1039423423)) * (-502)) + (((~(iNextInt2 | (-961828796))) | 234115350) * 502) + 1614903220;
                    int i63 = (i62 << 13) ^ i62;
                    int i64 = i63 ^ (i63 >>> 17);
                    ((int[]) objArr3[i15])[0] = i64 ^ (i64 << 5);
                }
                i4 = ((int[]) objArr3[1])[0];
                i5 = ((int[]) objArr3[0])[0];
                if (i5 == i4) {
                    Object[] objArr35 = new Object[4];
                    objArr35[0] = new int[]{i};
                    objArr35[1] = new int[]{i};
                    objArr35[i15] = new int[1];
                    int i65 = ((int[]) objArr3[i15])[0];
                    int i66 = ((int[]) objArr3[0])[0];
                    int i67 = ((int[]) objArr3[1])[0];
                    objArr35[2] = (String) objArr3[2];
                    int iNextInt3 = new Random().nextInt();
                    int i68 = ~iNextInt3;
                    int i69 = ~(408361156 | i68);
                    int i70 = i65 + 1777908868 + ((50914592 | i69) * (-712)) + (((~(iNextInt3 | 459275748)) | (~(i68 | (-50914593)))) * (-712)) + (((-319352289) | i69) * 712);
                    int i71 = (i70 << 13) ^ i70;
                    int i72 = i71 ^ (i71 >>> 17);
                    ((int[]) objArr35[i15])[0] = i72 ^ (i72 << 5);
                } else {
                    new ArrayList().add((String) objArr3[2]);
                    int[] iArr = new int[i5];
                    int i73 = i5 - 1;
                    iArr[i73] = 1;
                    Toast.makeText((Context) null, iArr[((i5 * i73) % 2) - 1], 1).show();
                    Object[] objArr36 = new Object[4];
                    objArr36[0] = new int[]{i};
                    objArr36[1] = new int[]{i};
                    objArr36[i15] = new int[1];
                    int i74 = ((int[]) objArr3[i15])[0];
                    int i75 = ((int[]) objArr3[0])[0];
                    int i76 = ((int[]) objArr3[1])[0];
                    objArr36[2] = (String) objArr3[2];
                    int i77 = ~Thread.activeCount();
                    int i78 = i74 + (-575538404) + (((-554075267) | i77) * 494) + (((~(i77 | 173621537)) | (-727680163)) * 494);
                    int i79 = (i78 << 13) ^ i78;
                    int i80 = i79 ^ (i79 >>> 17);
                    ((int[]) objArr36[i15])[0] = i80 ^ (i80 << 5);
                }
                objE4 = e.e(1249132601);
                if (objE4 == null) {
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0) + 1105;
                    int absoluteGravity = Gravity.getAbsoluteGravity(0, 0) + 18;
                    char cCombineMeasuredStates = (char) (3186 - View.combineMeasuredStates(0, 0));
                    byte b29 = (byte) 0;
                    byte b30 = b29;
                    Object[] objArr37 = new Object[1];
                    l(b29, b30, (byte) (b30 | 7), objArr37);
                    objE4 = e.a(iMakeMeasureSpec, absoluteGravity, cCombineMeasuredStates, -334464736, false, (String) objArr37[0], null);
                }
                j3 = ((Field) objE4).getLong(null);
                c2 = 5;
                if (j3 != j10 || j3 + 1904 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                    int i81 = 128 - (ViewConfiguration.getGlobalActionKeyTimeout() > r8 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r8 ? 0 : -1));
                    Object[] objArr38 = new Object[1];
                    k(null, i81, null, "\u0083\u0081\u008c\u0084\u0097\u0096\u008a\u008b\u0086\u0095\u0086\u008b\u0090\u0094\u0087\u0092\u0092\u0081\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081", objArr38);
                    Class<?> cls8 = Class.forName(((String) objArr38[0]).intern());
                    Object[] objArr39 = new Object[1];
                    k(null, TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 128, null, "\u0082\u0085\u0086\u008b\u0081\u0090\u0086\u008f\u0092\u0092\u0094\u008b\u0082\u008c\u0084\u0084\u0098\u0090", objArr39);
                    applicationContext = (Context) cls8.getMethod(((String) objArr39[0]).intern(), null).invoke(null, null);
                    if (applicationContext != null) {
                        if ((applicationContext instanceof ContextWrapper) || ((ContextWrapper) applicationContext).getBaseContext() != null) {
                            applicationContext = applicationContext.getApplicationContext();
                        } else {
                            applicationContext = null;
                        }
                    }
                    Object[] objArr40 = new Object[i15];
                    objArr40[2] = 1958291745;
                    objArr40[1] = 0;
                    objArr40[0] = applicationContext;
                    Object[] objArr41 = new Object[1];
                    r((byte) (60 - (ViewConfiguration.getScrollBarFadeDuration() >> 16)), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 58, "\u00110\u0014(,  ,* &\u0003\r(\u001f\u0002,\u001f'0㘵㘵\u0002\u001f\"%\n+\u0012/\u0015\u0019$\"+\u0006&\u0005\u0016\u0003\"\u001b+\u0004\u00180\u0015\n\u0005\n\u001f\u0002\u0002\b\u001d*\u0006\u0011㘪", objArr41);
                    Class<?> cls9 = Class.forName(((String) objArr41[0]).intern());
                    byte[] bArr3 = $$d;
                    Object[] objArr42 = new Object[1];
                    p(bArr3[556], (byte) (-bArr3[5]), (short) 77, objArr42);
                    String str4 = (String) objArr42[0];
                    Object[] objArr43 = new Object[1];
                    q(new int[]{0, 23, 0, i38}, true, "\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000", objArr43);
                    Class<?> cls10 = Class.forName((String) objArr43[0]);
                    Class cls11 = Integer.TYPE;
                    objArr4 = (Object[]) cls9.getMethod(str4, cls10, cls11, cls11).invoke(null, objArr40);
                    if (applicationContext != null) {
                        objE5 = e.e(1251903164);
                        if (objE5 == null) {
                            int i82 = 1106 - (ViewConfiguration.getGlobalActionKeyTimeout() > r8 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r8 ? 0 : -1));
                            int tapTimeout = (ViewConfiguration.getTapTimeout() >> 16) + 18;
                            char c4 = (char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 3185);
                            byte b31 = (byte) 0;
                            Object[] objArr44 = new Object[1];
                            l(b31, b31, (byte) $$a.length, objArr44);
                            objE5 = e.a(i82, tapTimeout, c4, -319111259, false, (String) objArr44[0], null);
                        }
                        ((Field) objE5).set(null, objArr4);
                        try {
                            Long lValueOf4 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                            objE6 = e.e(1249132601);
                            if (objE6 == null) {
                                int i83 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 1105;
                                int fadingEdgeLength = 18 - (ViewConfiguration.getFadingEdgeLength() >> 16);
                                char deadChar2 = (char) (KeyEvent.getDeadChar(0, 0) + 3186);
                                byte b32 = (byte) 0;
                                byte b33 = b32;
                                Object[] objArr45 = new Object[1];
                                l(b32, b33, (byte) (b33 | 7), objArr45);
                                objE6 = e.a(i83, fadingEdgeLength, deadChar2, -334464736, false, (String) objArr45[0], null);
                            }
                            ((Field) objE6).set(null, lValueOf4);
                        } catch (Exception unused4) {
                            throw new RuntimeException();
                        }
                    }
                    i10 = ((int[]) objArr4[1])[0];
                    i11 = ((int[]) objArr4[0])[0];
                    if (i11 != i10) {
                        throw new RuntimeException(String.valueOf(i11));
                    }
                    Object[] objArr46 = {new int[]{i}, new int[]{i}, str, new int[1]};
                    int i84 = ((int[]) objArr4[3])[0];
                    int i85 = ((int[]) objArr4[0])[0];
                    int i86 = ((int[]) objArr4[1])[0];
                    String str5 = (String) objArr4[2];
                    int elapsedCpuTime2 = (int) Process.getElapsedCpuTime();
                    int i87 = ~elapsedCpuTime2;
                    int i88 = i84 + (-1269060860) + (((~((-569665704) | i87)) | 23070885) * 168) + ((~((-23070886) | elapsedCpuTime2)) * 168) + (((~(elapsedCpuTime2 | (-546594819))) | (~(i87 | (-158047742))) | 134976856) * 168);
                    int i89 = (i88 << 13) ^ i88;
                    int i90 = i89 ^ (i89 >>> 17);
                    ((int[]) objArr46[3])[0] = i90 ^ (i90 << 5);
                    objE7 = e.e(-985596756);
                    if (objE7 == null) {
                        int minimumFlingVelocity = 1217 - (ViewConfiguration.getMinimumFlingVelocity() >> 16);
                        int scrollDefaultDelay = 19 - (ViewConfiguration.getScrollDefaultDelay() >> 16);
                        char cNormalizeMetaState = (char) KeyEvent.normalizeMetaState(0);
                        byte b34 = (byte) 0;
                        byte b35 = b34;
                        Object[] objArr47 = new Object[1];
                        l(b34, b35, (byte) (b35 | 8), objArr47);
                        objE7 = e.a(minimumFlingVelocity, scrollDefaultDelay, cNormalizeMetaState, 1663354293, false, (String) objArr47[0], null);
                    }
                    j4 = ((Field) objE7).getLong(null);
                    if (j4 != j10 || j4 + 2037 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                        Object[] objArr48 = {0, 0, -2000887231};
                        objE8 = e.e(249143945);
                        if (objE8 == null) {
                            int i91 = (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 1217;
                            int gidForName = 18 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING);
                            char bitsPerPixel = (char) ((-1) - ImageFormat.getBitsPerPixel(0));
                            byte b36 = (byte) 0;
                            byte b37 = b36;
                            Object[] objArr49 = new Object[1];
                            l(b36, b37, (byte) (b37 | 7), objArr49);
                            String str6 = (String) objArr49[0];
                            Class cls12 = Integer.TYPE;
                            objE8 = e.a(i91, gidForName, bitsPerPixel, -1463968880, false, str6, new Class[]{cls12, cls12, cls12});
                        }
                        Object[] objArr50 = (Object[]) ((Method) objE8).invoke(null, objArr48);
                        objE9 = e.e(-981902672);
                        if (objE9 == null) {
                            int i92 = (ExpandableListView.getPackedPositionForGroup(0) > r8 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == r8 ? 0 : -1)) + 1217;
                            int iIndexOf2 = 18 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
                            char windowTouchSlop = (char) (ViewConfiguration.getWindowTouchSlop() >> 8);
                            byte b38 = (byte) 0;
                            Object[] objArr51 = new Object[1];
                            l(b38, b38, (byte) $$a.length, objArr51);
                            objE9 = e.a(i92, iIndexOf2, windowTouchSlop, 1662870441, false, (String) objArr51[0], null);
                        }
                        ((Field) objE9).set(null, objArr50);
                        try {
                            Long lValueOf5 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                            objE10 = e.e(-985596756);
                            if (objE10 == null) {
                                int i93 = (ExpandableListView.getPackedPositionForGroup(0) > r8 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == r8 ? 0 : -1)) + 1217;
                                int scrollBarFadeDuration = (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 19;
                                char mirror3 = (char) ('0' - AndroidCharacter.getMirror('0'));
                                byte b39 = (byte) 0;
                                byte b40 = b39;
                                Object[] objArr52 = new Object[1];
                                l(b39, b40, (byte) (b40 | 8), objArr52);
                                objE10 = e.a(i93, scrollBarFadeDuration, mirror3, 1663354293, false, (String) objArr52[0], null);
                            }
                            ((Field) objE10).set(null, lValueOf5);
                            objArr5 = objArr50;
                        } catch (Exception unused5) {
                            throw new RuntimeException();
                        }
                    } else {
                        Object objE20 = e.e(-981902672);
                        if (objE20 == null) {
                            int iResolveSize = View.resolveSize(0, 0) + 1217;
                            int mirror4 = AndroidCharacter.getMirror('0') - 29;
                            char packedPositionType2 = (char) ExpandableListView.getPackedPositionType(r8);
                            byte b41 = (byte) 0;
                            Object[] objArr53 = new Object[1];
                            l(b41, b41, (byte) $$a.length, objArr53);
                            objE20 = e.a(iResolveSize, mirror4, packedPositionType2, 1662870441, false, (String) objArr53[0], null);
                        }
                        Object[] objArr54 = (Object[]) ((Field) objE20).get(null);
                        objArr5 = new Object[10];
                        objArr5[4] = new int[]{i};
                        objArr5[8] = new int[]{i};
                        objArr5[9] = new int[1];
                        int i94 = ((int[]) objArr54[4])[0];
                        int i95 = ((int[]) objArr54[8])[0];
                        String str7 = (String) objArr54[c2];
                        String str8 = (String) objArr54[3];
                        String str9 = (String) objArr54[7];
                        String str10 = (String) objArr54[1];
                        String str11 = (String) objArr54[0];
                        String str12 = (String) objArr54[6];
                        String str13 = (String) objArr54[2];
                        objArr5[c2] = str7;
                        objArr5[3] = str8;
                        objArr5[7] = str9;
                        objArr5[1] = str10;
                        objArr5[0] = str11;
                        objArr5[6] = str12;
                        objArr5[2] = str13;
                        int elapsedCpuTime3 = (int) Process.getElapsedCpuTime();
                        int i96 = ((((~((~elapsedCpuTime3) | (-537135701))) * 130) - 1418136182) + (((~(elapsedCpuTime3 | (-537135701))) | 43025448) * 130)) - 2000887231;
                        int i97 = (i96 << 13) ^ i96;
                        int i98 = i97 ^ (i97 >>> 17);
                        ((int[]) objArr5[9])[0] = i98 ^ (i98 << 5);
                    }
                    i12 = ((int[]) objArr5[8])[0];
                    i13 = ((int[]) objArr5[4])[0];
                    if (i13 != i12) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add((String) objArr5[c2]);
                        arrayList.add((String) objArr5[3]);
                        arrayList.add((String) objArr5[7]);
                        arrayList.add((String) objArr5[1]);
                        arrayList.add((String) objArr5[0]);
                        arrayList.add((String) objArr5[6]);
                        arrayList.add((String) objArr5[2]);
                        throw new RuntimeException(String.valueOf(i13));
                    }
                    Object[] objArr55 = new Object[10];
                    objArr55[4] = new int[]{i};
                    objArr55[8] = new int[]{i};
                    objArr55[9] = new int[1];
                    int i99 = ((int[]) objArr5[9])[0];
                    int i100 = ((int[]) objArr5[4])[0];
                    int i101 = ((int[]) objArr5[8])[0];
                    String str14 = (String) objArr5[c2];
                    String str15 = (String) objArr5[3];
                    String str16 = (String) objArr5[7];
                    String str17 = (String) objArr5[1];
                    String str18 = (String) objArr5[0];
                    String str19 = (String) objArr5[6];
                    String str20 = (String) objArr5[2];
                    objArr55[c2] = str14;
                    objArr55[3] = str15;
                    objArr55[7] = str16;
                    objArr55[1] = str17;
                    objArr55[0] = str18;
                    objArr55[6] = str19;
                    objArr55[2] = str20;
                    int iNextInt4 = new Random().nextInt(1430016836);
                    int i102 = i99 + (-435074428) + (((-1082985) | iNextInt4) * (-381)) + (((~((~iNextInt4) | 768502038)) | (-550801019)) * 381) + 412616904;
                    int i103 = (i102 << 13) ^ i102;
                    int i104 = i103 ^ (i103 >>> 17);
                    ((int[]) objArr55[9])[0] = i104 ^ (i104 << 5);
                    this.c = d();
                }
                Object objE21 = e.e(1251903164);
                if (objE21 == null) {
                    int size = View.MeasureSpec.getSize(0) + 1105;
                    int size2 = 18 - View.MeasureSpec.getSize(0);
                    char cRgb = (char) (Color.rgb(0, 0, 0) + 16780402);
                    byte b42 = (byte) 0;
                    Object[] objArr56 = new Object[1];
                    l(b42, b42, (byte) $$a.length, objArr56);
                    objE21 = e.a(size, size2, cRgb, -319111259, false, (String) objArr56[0], null);
                }
                Object[] objArr57 = (Object[]) ((Field) objE21).get(null);
                objArr4 = new Object[4];
                objArr4[0] = new int[]{i};
                objArr4[1] = new int[]{i};
                objArr4[i15] = new int[1];
                int i105 = ((int[]) objArr57[0])[0];
                int i106 = ((int[]) objArr57[1])[0];
                objArr4[2] = (String) objArr57[2];
                int priority2 = Thread.currentThread().getPriority();
                int i107 = ~priority2;
                int i108 = (-2010540779) + (((~((-323004532) | i107)) | 404708913) * (-602)) + (((~(priority2 | (-323004532))) | 268437553 | (~(459275891 | i107))) * (-301)) + ((~(i107 | 404708913)) * 301) + 1958291745;
                int i109 = (i108 << 13) ^ i108;
                int i110 = i109 ^ (i109 >>> 17);
                ((int[]) objArr4[i15])[0] = i110 ^ (i110 << 5);
                c2 = 5;
                i10 = ((int[]) objArr4[1])[0];
                i11 = ((int[]) objArr4[0])[0];
                if (i11 != i10) {
                    throw new RuntimeException(String.valueOf(i11));
                }
                Object[] objArr410 = {new int[]{i85}, new int[]{i86}, str5, new int[1]};
                int i810 = ((int[]) objArr4[3])[0];
                int i811 = ((int[]) objArr4[0])[0];
                int i812 = ((int[]) objArr4[1])[0];
                String str21 = (String) objArr4[2];
                int elapsedCpuTime4 = (int) Process.getElapsedCpuTime();
                int i813 = ~elapsedCpuTime4;
                int i814 = i810 + (-1269060860) + (((~((-569665704) | i813)) | 23070885) * 168) + ((~((-23070886) | elapsedCpuTime4)) * 168) + (((~(elapsedCpuTime4 | (-546594819))) | (~(i813 | (-158047742))) | 134976856) * 168);
                int i815 = (i814 << 13) ^ i814;
                int i910 = i815 ^ (i815 >>> 17);
                ((int[]) objArr410[3])[0] = i910 ^ (i910 << 5);
                objE7 = e.e(-985596756);
                if (objE7 == null) {
                    int minimumFlingVelocity2 = 1217 - (ViewConfiguration.getMinimumFlingVelocity() >> 16);
                    int scrollDefaultDelay2 = 19 - (ViewConfiguration.getScrollDefaultDelay() >> 16);
                    char cNormalizeMetaState2 = (char) KeyEvent.normalizeMetaState(0);
                    byte b310 = (byte) 0;
                    byte b311 = b310;
                    Object[] objArr411 = new Object[1];
                    l(b310, b311, (byte) (b311 | 8), objArr411);
                    objE7 = e.a(minimumFlingVelocity2, scrollDefaultDelay2, cNormalizeMetaState2, 1663354293, false, (String) objArr411[0], null);
                }
                j4 = ((Field) objE7).getLong(null);
                if (j4 != j10) {
                    Object[] objArr412 = {0, 0, -2000887231};
                    objE8 = e.e(249143945);
                    if (objE8 == null) {
                        int i911 = (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 1217;
                        int gidForName2 = 18 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING);
                        char bitsPerPixel2 = (char) ((-1) - ImageFormat.getBitsPerPixel(0));
                        byte b312 = (byte) 0;
                        byte b313 = b312;
                        Object[] objArr413 = new Object[1];
                        l(b312, b313, (byte) (b313 | 7), objArr413);
                        String str22 = (String) objArr413[0];
                        Class cls13 = Integer.TYPE;
                        objE8 = e.a(i911, gidForName2, bitsPerPixel2, -1463968880, false, str22, new Class[]{cls13, cls13, cls13});
                    }
                    Object[] objArr58 = (Object[]) ((Method) objE8).invoke(null, objArr412);
                    objE9 = e.e(-981902672);
                    if (objE9 == null) {
                        int i912 = (ExpandableListView.getPackedPositionForGroup(0) > r8 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == r8 ? 0 : -1)) + 1217;
                        int iIndexOf3 = 18 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
                        char windowTouchSlop2 = (char) (ViewConfiguration.getWindowTouchSlop() >> 8);
                        byte b314 = (byte) 0;
                        Object[] objArr59 = new Object[1];
                        l(b314, b314, (byte) $$a.length, objArr59);
                        objE9 = e.a(i912, iIndexOf3, windowTouchSlop2, 1662870441, false, (String) objArr59[0], null);
                    }
                    ((Field) objE9).set(null, objArr58);
                    Long lValueOf6 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    objE10 = e.e(-985596756);
                    if (objE10 == null) {
                        int i913 = (ExpandableListView.getPackedPositionForGroup(0) > r8 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == r8 ? 0 : -1)) + 1217;
                        int scrollBarFadeDuration2 = (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 19;
                        char mirror5 = (char) ('0' - AndroidCharacter.getMirror('0'));
                        byte b315 = (byte) 0;
                        byte b43 = b315;
                        Object[] objArr510 = new Object[1];
                        l(b315, b43, (byte) (b43 | 8), objArr510);
                        objE10 = e.a(i913, scrollBarFadeDuration2, mirror5, 1663354293, false, (String) objArr510[0], null);
                    }
                    ((Field) objE10).set(null, lValueOf6);
                    objArr5 = objArr58;
                } else {
                    Object[] objArr414 = {0, 0, -2000887231};
                    objE8 = e.e(249143945);
                    if (objE8 == null) {
                        int i914 = (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 1217;
                        int gidForName3 = 18 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING);
                        char bitsPerPixel3 = (char) ((-1) - ImageFormat.getBitsPerPixel(0));
                        byte b316 = (byte) 0;
                        byte b317 = b316;
                        Object[] objArr415 = new Object[1];
                        l(b316, b317, (byte) (b317 | 7), objArr415);
                        String str23 = (String) objArr415[0];
                        Class cls14 = Integer.TYPE;
                        objE8 = e.a(i914, gidForName3, bitsPerPixel3, -1463968880, false, str23, new Class[]{cls14, cls14, cls14});
                    }
                    Object[] objArr511 = (Object[]) ((Method) objE8).invoke(null, objArr414);
                    objE9 = e.e(-981902672);
                    if (objE9 == null) {
                        int i915 = (ExpandableListView.getPackedPositionForGroup(0) > r8 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == r8 ? 0 : -1)) + 1217;
                        int iIndexOf4 = 18 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
                        char windowTouchSlop3 = (char) (ViewConfiguration.getWindowTouchSlop() >> 8);
                        byte b318 = (byte) 0;
                        Object[] objArr512 = new Object[1];
                        l(b318, b318, (byte) $$a.length, objArr512);
                        objE9 = e.a(i915, iIndexOf4, windowTouchSlop3, 1662870441, false, (String) objArr512[0], null);
                    }
                    ((Field) objE9).set(null, objArr511);
                    Long lValueOf7 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    objE10 = e.e(-985596756);
                    if (objE10 == null) {
                        int i916 = (ExpandableListView.getPackedPositionForGroup(0) > r8 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == r8 ? 0 : -1)) + 1217;
                        int scrollBarFadeDuration3 = (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 19;
                        char mirror6 = (char) ('0' - AndroidCharacter.getMirror('0'));
                        byte b319 = (byte) 0;
                        byte b44 = b319;
                        Object[] objArr513 = new Object[1];
                        l(b319, b44, (byte) (b44 | 8), objArr513);
                        objE10 = e.a(i916, scrollBarFadeDuration3, mirror6, 1663354293, false, (String) objArr513[0], null);
                    }
                    ((Field) objE10).set(null, lValueOf7);
                    objArr5 = objArr511;
                }
                i12 = ((int[]) objArr5[8])[0];
                i13 = ((int[]) objArr5[4])[0];
                if (i13 != i12) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add((String) objArr5[c2]);
                    arrayList2.add((String) objArr5[3]);
                    arrayList2.add((String) objArr5[7]);
                    arrayList2.add((String) objArr5[1]);
                    arrayList2.add((String) objArr5[0]);
                    arrayList2.add((String) objArr5[6]);
                    arrayList2.add((String) objArr5[2]);
                    throw new RuntimeException(String.valueOf(i13));
                }
                Object[] objArr514 = new Object[10];
                objArr514[4] = new int[]{i100};
                objArr514[8] = new int[]{i101};
                objArr514[9] = new int[1];
                int i917 = ((int[]) objArr5[9])[0];
                int i1010 = ((int[]) objArr5[4])[0];
                int i1011 = ((int[]) objArr5[8])[0];
                String str110 = (String) objArr5[c2];
                String str111 = (String) objArr5[3];
                String str112 = (String) objArr5[7];
                String str113 = (String) objArr5[1];
                String str114 = (String) objArr5[0];
                String str115 = (String) objArr5[6];
                String str24 = (String) objArr5[2];
                objArr514[c2] = str110;
                objArr514[3] = str111;
                objArr514[7] = str112;
                objArr514[1] = str113;
                objArr514[0] = str114;
                objArr514[6] = str115;
                objArr514[2] = str24;
                int iNextInt5 = new Random().nextInt(1430016836);
                int i1012 = i917 + (-435074428) + (((-1082985) | iNextInt5) * (-381)) + (((~((~iNextInt5) | 768502038)) | (-550801019)) * 381) + 412616904;
                int i1013 = (i1012 << 13) ^ i1012;
                int i1014 = i1013 ^ (i1013 >>> 17);
                ((int[]) objArr514[9])[0] = i1014 ^ (i1014 << 5);
                this.c = d();
            } catch (Throwable th3) {
                Throwable cause2 = th3.getCause();
                if (cause2 == null) {
                    throw th3;
                }
                throw cause2;
            }
        }
        Object objE22 = e.e(1250979643);
        if (objE22 == null) {
            int fadingEdgeLength2 = 1105 - (ViewConfiguration.getFadingEdgeLength() >> 16);
            int i111 = 19 - (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1));
            char cNormalizeMetaState3 = (char) (KeyEvent.normalizeMetaState(0) + 3186);
            byte b45 = (byte) 0;
            byte b46 = b45;
            Object[] objArr60 = new Object[1];
            l(b45, b46, (byte) (b46 + 5), objArr60);
            objE22 = e.a(fadingEdgeLength2, i111, cNormalizeMetaState3, -319531486, false, (String) objArr60[0], null);
        }
        Object[] objArr61 = (Object[]) ((Field) objE22).get(null);
        objArr2 = new Object[4];
        objArr2[0] = new int[]{i};
        objArr2[1] = new int[]{i};
        objArr2[i15] = new int[1];
        int i112 = ((int[]) objArr61[0])[0];
        int i113 = ((int[]) objArr61[1])[0];
        objArr2[i16] = (String) objArr61[i16];
        int i114 = ~((~Thread.currentThread().getPriority()) | 711904142);
        int i115 = ((705609864 | i114) * (-374)) + 278737552 + ((i114 | 6294278) * 374) + 405512819;
        int i116 = (i115 << 13) ^ i115;
        int i117 = i116 ^ (i116 >>> 17);
        ((int[]) objArr2[i15])[0] = i117 ^ (i117 << 5);
        i38 = 8;
        i2 = ((int[]) objArr2[1])[0];
        i3 = ((int[]) objArr2[0])[0];
        if (i3 == i2) {
            Object[] objArr210 = new Object[4];
            objArr210[0] = new int[]{i42};
            objArr210[1] = new int[]{i43};
            objArr210[i15] = new int[1];
            int i410 = ((int[]) objArr2[i15])[0];
            int i411 = ((int[]) objArr2[0])[0];
            int i412 = ((int[]) objArr2[1])[0];
            objArr210[i16] = (String) objArr2[i16];
            int priority3 = Thread.currentThread().getPriority();
            int i413 = ~priority3;
            int i414 = i410 + 329308810 + (((~((-8359) | i413)) | (~((-541639001) | priority3)) | (~((-186057729) | priority3))) * 765) + (((~((-541647359) | i413)) | 8358) * 1530) + (((~(priority3 | (-541647359))) | (~(i413 | (-186057729)))) * 765);
            int i415 = (i414 << 13) ^ i414;
            int i416 = i415 ^ (i415 >>> 17);
            ((int[]) objArr210[i15])[0] = i416 ^ (i416 << 5);
        } else {
            Toast.makeText((Context) null, i3 / (((i3 - 1) * i3) % 2), 0).show();
            Object[] objArr211 = new Object[4];
            objArr211[0] = new int[]{i49};
            objArr211[1] = new int[]{i50};
            objArr211[i15] = new int[1];
            int i417 = ((int[]) objArr2[i15])[0];
            int i418 = ((int[]) objArr2[0])[0];
            int i510 = ((int[]) objArr2[1])[0];
            objArr211[i16] = (String) objArr2[i16];
            int i511 = ~((int) SystemClock.uptimeMillis());
            int i512 = ~(240647412 | i511);
            int i513 = i417 + (-1308812204) + ((i512 | 487066032) * 764) + (((~(i511 | 487066032)) | 39318596) * (-1528)) + ((325055812 | i512) * 764);
            int i514 = (i513 << 13) ^ i513;
            int i515 = i514 ^ (i514 >>> 17);
            ((int[]) objArr211[i15])[0] = i515 ^ (i515 << 5);
        }
        objE = e.e(1250056122);
        if (objE == null) {
            int iCombineMeasuredStates3 = 1105 - View.combineMeasuredStates(0, 0);
            int i516 = (TypedValue.complexToFloat(0) > f2 ? 1 : (TypedValue.complexToFloat(0) == f2 ? 0 : -1)) + 18;
            char cLastIndexOf4 = (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 3187);
            byte b210 = (byte) 0;
            byte b211 = b210;
            Object[] objArr212 = new Object[1];
            l(b210, b211, (byte) (b211 | 6), objArr212);
            objE = e.a(iCombineMeasuredStates3, i516, cLastIndexOf4, -320442717, false, (String) objArr212[0], null);
        }
        j2 = ((Field) objE).getLong(null);
        if (j2 != j10) {
            Object[] objArr213 = new Object[i16];
            objArr213[1] = 1614903220;
            objArr213[0] = 0;
            byte b212 = (byte) ($$e & 190);
            byte[] bArr4 = $$d;
            Object[] objArr214 = new Object[1];
            p(b212, bArr4[22], bArr4[1], objArr214);
            Class<?> cls15 = Class.forName((String) objArr214[0]);
            Object[] objArr310 = new Object[1];
            p(bArr4[556], bArr4[22], (short) 77, objArr310);
            String str25 = (String) objArr310[0];
            Class cls16 = Integer.TYPE;
            objArr3 = (Object[]) cls15.getMethod(str25, cls16, cls16).invoke(null, objArr213);
            objE2 = e.e(1255597248);
            if (objE2 == null) {
                int jumpTapTimeout2 = (ViewConfiguration.getJumpTapTimeout() >> 16) + 1105;
                int i517 = 19 - (SystemClock.elapsedRealtimeNanos() > r8 ? 1 : (SystemClock.elapsedRealtimeNanos() == r8 ? 0 : -1));
                char cResolveOpacity2 = (char) (3186 - Drawable.resolveOpacity(0, 0));
                byte b213 = (byte) 0;
                byte b214 = b213;
                Object[] objArr311 = new Object[1];
                l(b213, b214, b214, objArr311);
                objE2 = e.a(jumpTapTimeout2, i517, cResolveOpacity2, -323822119, false, (String) objArr311[0], null);
            }
            ((Field) objE2).set(null, objArr3);
            Long lValueOf8 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
            objE3 = e.e(1250056122);
            if (objE3 == null) {
                int iCombineMeasuredStates4 = 1105 - View.combineMeasuredStates(0, 0);
                int i518 = (ExpandableListView.getPackedPositionForChild(0, 0) > r8 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == r8 ? 0 : -1)) + 19;
                char scrollBarSize3 = (char) (3186 - (ViewConfiguration.getScrollBarSize() >> 8));
                byte b215 = (byte) 0;
                byte b216 = b215;
                Object[] objArr312 = new Object[1];
                l(b215, b216, (byte) (b216 | 6), objArr312);
                objE3 = e.a(iCombineMeasuredStates4, i518, scrollBarSize3, -320442717, false, (String) objArr312[0], null);
            }
            ((Field) objE3).set(null, lValueOf8);
        } else {
            Object[] objArr215 = new Object[i16];
            objArr215[1] = 1614903220;
            objArr215[0] = 0;
            byte b217 = (byte) ($$e & 190);
            byte[] bArr5 = $$d;
            Object[] objArr216 = new Object[1];
            p(b217, bArr5[22], bArr5[1], objArr216);
            Class<?> cls17 = Class.forName((String) objArr216[0]);
            Object[] objArr313 = new Object[1];
            p(bArr5[556], bArr5[22], (short) 77, objArr313);
            String str26 = (String) objArr313[0];
            Class cls18 = Integer.TYPE;
            objArr3 = (Object[]) cls17.getMethod(str26, cls18, cls18).invoke(null, objArr215);
            objE2 = e.e(1255597248);
            if (objE2 == null) {
                int jumpTapTimeout3 = (ViewConfiguration.getJumpTapTimeout() >> 16) + 1105;
                int i519 = 19 - (SystemClock.elapsedRealtimeNanos() > r8 ? 1 : (SystemClock.elapsedRealtimeNanos() == r8 ? 0 : -1));
                char cResolveOpacity3 = (char) (3186 - Drawable.resolveOpacity(0, 0));
                byte b218 = (byte) 0;
                byte b219 = b218;
                Object[] objArr314 = new Object[1];
                l(b218, b219, b219, objArr314);
                objE2 = e.a(jumpTapTimeout3, i519, cResolveOpacity3, -323822119, false, (String) objArr314[0], null);
            }
            ((Field) objE2).set(null, objArr3);
            Long lValueOf9 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
            objE3 = e.e(1250056122);
            if (objE3 == null) {
                int iCombineMeasuredStates5 = 1105 - View.combineMeasuredStates(0, 0);
                int i5110 = (ExpandableListView.getPackedPositionForChild(0, 0) > r8 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == r8 ? 0 : -1)) + 19;
                char scrollBarSize4 = (char) (3186 - (ViewConfiguration.getScrollBarSize() >> 8));
                byte b2110 = (byte) 0;
                byte b2111 = b2110;
                Object[] objArr315 = new Object[1];
                l(b2110, b2111, (byte) (b2111 | 6), objArr315);
                objE3 = e.a(iCombineMeasuredStates5, i5110, scrollBarSize4, -320442717, false, (String) objArr315[0], null);
            }
            ((Field) objE3).set(null, lValueOf9);
        }
        i4 = ((int[]) objArr3[1])[0];
        i5 = ((int[]) objArr3[0])[0];
        if (i5 == i4) {
            Object[] objArr316 = new Object[4];
            objArr316[0] = new int[]{i66};
            objArr316[1] = new int[]{i67};
            objArr316[i15] = new int[1];
            int i610 = ((int[]) objArr3[i15])[0];
            int i611 = ((int[]) objArr3[0])[0];
            int i612 = ((int[]) objArr3[1])[0];
            objArr316[2] = (String) objArr3[2];
            int iNextInt6 = new Random().nextInt();
            int i613 = ~iNextInt6;
            int i614 = ~(408361156 | i613);
            int i710 = i610 + 1777908868 + ((50914592 | i614) * (-712)) + (((~(iNextInt6 | 459275748)) | (~(i613 | (-50914593)))) * (-712)) + (((-319352289) | i614) * 712);
            int i711 = (i710 << 13) ^ i710;
            int i712 = i711 ^ (i711 >>> 17);
            ((int[]) objArr316[i15])[0] = i712 ^ (i712 << 5);
        } else {
            new ArrayList().add((String) objArr3[2]);
            int[] iArr2 = new int[i5];
            int i713 = i5 - 1;
            iArr2[i713] = 1;
            Toast.makeText((Context) null, iArr2[((i5 * i713) % 2) - 1], 1).show();
            Object[] objArr317 = new Object[4];
            objArr317[0] = new int[]{i75};
            objArr317[1] = new int[]{i76};
            objArr317[i15] = new int[1];
            int i714 = ((int[]) objArr3[i15])[0];
            int i715 = ((int[]) objArr3[0])[0];
            int i716 = ((int[]) objArr3[1])[0];
            objArr317[2] = (String) objArr3[2];
            int i717 = ~Thread.activeCount();
            int i718 = i714 + (-575538404) + (((-554075267) | i717) * 494) + (((~(i717 | 173621537)) | (-727680163)) * 494);
            int i719 = (i718 << 13) ^ i718;
            int i816 = i719 ^ (i719 >>> 17);
            ((int[]) objArr317[i15])[0] = i816 ^ (i816 << 5);
        }
        objE4 = e.e(1249132601);
        if (objE4 == null) {
            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0) + 1105;
            int absoluteGravity2 = Gravity.getAbsoluteGravity(0, 0) + 18;
            char cCombineMeasuredStates2 = (char) (3186 - View.combineMeasuredStates(0, 0));
            byte b220 = (byte) 0;
            byte b320 = b220;
            Object[] objArr318 = new Object[1];
            l(b220, b320, (byte) (b320 | 7), objArr318);
            objE4 = e.a(iMakeMeasureSpec2, absoluteGravity2, cCombineMeasuredStates2, -334464736, false, (String) objArr318[0], null);
        }
        j3 = ((Field) objE4).getLong(null);
        c2 = 5;
        if (j3 != j10) {
            int i817 = 128 - (ViewConfiguration.getGlobalActionKeyTimeout() > r8 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r8 ? 0 : -1));
            Object[] objArr319 = new Object[1];
            k(null, i817, null, "\u0083\u0081\u008c\u0084\u0097\u0096\u008a\u008b\u0086\u0095\u0086\u008b\u0090\u0094\u0087\u0092\u0092\u0081\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081", objArr319);
            Class<?> cls19 = Class.forName(((String) objArr319[0]).intern());
            Object[] objArr320 = new Object[1];
            k(null, TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 128, null, "\u0082\u0085\u0086\u008b\u0081\u0090\u0086\u008f\u0092\u0092\u0094\u008b\u0082\u008c\u0084\u0084\u0098\u0090", objArr320);
            applicationContext = (Context) cls19.getMethod(((String) objArr320[0]).intern(), null).invoke(null, null);
            if (applicationContext != null) {
                if (applicationContext instanceof ContextWrapper) {
                    applicationContext = applicationContext.getApplicationContext();
                } else {
                    applicationContext = applicationContext.getApplicationContext();
                }
            }
            Object[] objArr416 = new Object[i15];
            objArr416[2] = 1958291745;
            objArr416[1] = 0;
            objArr416[0] = applicationContext;
            Object[] objArr417 = new Object[1];
            r((byte) (60 - (ViewConfiguration.getScrollBarFadeDuration() >> 16)), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 58, "\u00110\u0014(,  ,* &\u0003\r(\u001f\u0002,\u001f'0㘵㘵\u0002\u001f\"%\n+\u0012/\u0015\u0019$\"+\u0006&\u0005\u0016\u0003\"\u001b+\u0004\u00180\u0015\n\u0005\n\u001f\u0002\u0002\b\u001d*\u0006\u0011㘪", objArr417);
            Class<?> cls20 = Class.forName(((String) objArr417[0]).intern());
            byte[] bArr6 = $$d;
            Object[] objArr418 = new Object[1];
            p(bArr6[556], (byte) (-bArr6[5]), (short) 77, objArr418);
            String str27 = (String) objArr418[0];
            Object[] objArr419 = new Object[1];
            q(new int[]{0, 23, 0, i38}, true, "\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000", objArr419);
            Class<?> cls110 = Class.forName((String) objArr419[0]);
            Class cls111 = Integer.TYPE;
            objArr4 = (Object[]) cls20.getMethod(str27, cls110, cls111, cls111).invoke(null, objArr416);
            if (applicationContext != null) {
                objE5 = e.e(1251903164);
                if (objE5 == null) {
                    int i818 = 1106 - (ViewConfiguration.getGlobalActionKeyTimeout() > r8 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r8 ? 0 : -1));
                    int tapTimeout2 = (ViewConfiguration.getTapTimeout() >> 16) + 18;
                    char c5 = (char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 3185);
                    byte b321 = (byte) 0;
                    Object[] objArr420 = new Object[1];
                    l(b321, b321, (byte) $$a.length, objArr420);
                    objE5 = e.a(i818, tapTimeout2, c5, -319111259, false, (String) objArr420[0], null);
                }
                ((Field) objE5).set(null, objArr4);
                Long lValueOf10 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                objE6 = e.e(1249132601);
                if (objE6 == null) {
                    int i819 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 1105;
                    int fadingEdgeLength3 = 18 - (ViewConfiguration.getFadingEdgeLength() >> 16);
                    char deadChar3 = (char) (KeyEvent.getDeadChar(0, 0) + 3186);
                    byte b322 = (byte) 0;
                    byte b323 = b322;
                    Object[] objArr421 = new Object[1];
                    l(b322, b323, (byte) (b323 | 7), objArr421);
                    objE6 = e.a(i819, fadingEdgeLength3, deadChar3, -334464736, false, (String) objArr421[0], null);
                }
                ((Field) objE6).set(null, lValueOf10);
            } else {
                c2 = 5;
            }
        } else {
            int i8110 = 128 - (ViewConfiguration.getGlobalActionKeyTimeout() > r8 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r8 ? 0 : -1));
            Object[] objArr3110 = new Object[1];
            k(null, i8110, null, "\u0083\u0081\u008c\u0084\u0097\u0096\u008a\u008b\u0086\u0095\u0086\u008b\u0090\u0094\u0087\u0092\u0092\u0081\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081", objArr3110);
            Class<?> cls112 = Class.forName(((String) objArr3110[0]).intern());
            Object[] objArr321 = new Object[1];
            k(null, TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 128, null, "\u0082\u0085\u0086\u008b\u0081\u0090\u0086\u008f\u0092\u0092\u0094\u008b\u0082\u008c\u0084\u0084\u0098\u0090", objArr321);
            applicationContext = (Context) cls112.getMethod(((String) objArr321[0]).intern(), null).invoke(null, null);
            if (applicationContext != null) {
                if (applicationContext instanceof ContextWrapper) {
                    applicationContext = applicationContext.getApplicationContext();
                } else {
                    applicationContext = applicationContext.getApplicationContext();
                }
            }
            Object[] objArr4110 = new Object[i15];
            objArr4110[2] = 1958291745;
            objArr4110[1] = 0;
            objArr4110[0] = applicationContext;
            Object[] objArr4111 = new Object[1];
            r((byte) (60 - (ViewConfiguration.getScrollBarFadeDuration() >> 16)), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 58, "\u00110\u0014(,  ,* &\u0003\r(\u001f\u0002,\u001f'0㘵㘵\u0002\u001f\"%\n+\u0012/\u0015\u0019$\"+\u0006&\u0005\u0016\u0003\"\u001b+\u0004\u00180\u0015\n\u0005\n\u001f\u0002\u0002\b\u001d*\u0006\u0011㘪", objArr4111);
            Class<?> cls21 = Class.forName(((String) objArr4111[0]).intern());
            byte[] bArr7 = $$d;
            Object[] objArr4112 = new Object[1];
            p(bArr7[556], (byte) (-bArr7[5]), (short) 77, objArr4112);
            String str28 = (String) objArr4112[0];
            Object[] objArr4113 = new Object[1];
            q(new int[]{0, 23, 0, i38}, true, "\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000", objArr4113);
            Class<?> cls113 = Class.forName((String) objArr4113[0]);
            Class cls114 = Integer.TYPE;
            objArr4 = (Object[]) cls21.getMethod(str28, cls113, cls114, cls114).invoke(null, objArr4110);
            if (applicationContext != null) {
                objE5 = e.e(1251903164);
                if (objE5 == null) {
                    int i8111 = 1106 - (ViewConfiguration.getGlobalActionKeyTimeout() > r8 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r8 ? 0 : -1));
                    int tapTimeout3 = (ViewConfiguration.getTapTimeout() >> 16) + 18;
                    char c10 = (char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 3185);
                    byte b324 = (byte) 0;
                    Object[] objArr422 = new Object[1];
                    l(b324, b324, (byte) $$a.length, objArr422);
                    objE5 = e.a(i8111, tapTimeout3, c10, -319111259, false, (String) objArr422[0], null);
                }
                ((Field) objE5).set(null, objArr4);
                Long lValueOf11 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                objE6 = e.e(1249132601);
                if (objE6 == null) {
                    int i8112 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 1105;
                    int fadingEdgeLength4 = 18 - (ViewConfiguration.getFadingEdgeLength() >> 16);
                    char deadChar4 = (char) (KeyEvent.getDeadChar(0, 0) + 3186);
                    byte b325 = (byte) 0;
                    byte b326 = b325;
                    Object[] objArr423 = new Object[1];
                    l(b325, b326, (byte) (b326 | 7), objArr423);
                    objE6 = e.a(i8112, fadingEdgeLength4, deadChar4, -334464736, false, (String) objArr423[0], null);
                }
                ((Field) objE6).set(null, lValueOf11);
            } else {
                c2 = 5;
            }
        }
        i10 = ((int[]) objArr4[1])[0];
        i11 = ((int[]) objArr4[0])[0];
        if (i11 != i10) {
            throw new RuntimeException(String.valueOf(i11));
        }
        Object[] objArr4114 = {new int[]{i811}, new int[]{i812}, str21, new int[1]};
        int i8113 = ((int[]) objArr4[3])[0];
        int i8114 = ((int[]) objArr4[0])[0];
        int i8115 = ((int[]) objArr4[1])[0];
        String str29 = (String) objArr4[2];
        int elapsedCpuTime5 = (int) Process.getElapsedCpuTime();
        int i8116 = ~elapsedCpuTime5;
        int i8117 = i8113 + (-1269060860) + (((~((-569665704) | i8116)) | 23070885) * 168) + ((~((-23070886) | elapsedCpuTime5)) * 168) + (((~(elapsedCpuTime5 | (-546594819))) | (~(i8116 | (-158047742))) | 134976856) * 168);
        int i8118 = (i8117 << 13) ^ i8117;
        int i918 = i8118 ^ (i8118 >>> 17);
        ((int[]) objArr4114[3])[0] = i918 ^ (i918 << 5);
        objE7 = e.e(-985596756);
        if (objE7 == null) {
            int minimumFlingVelocity3 = 1217 - (ViewConfiguration.getMinimumFlingVelocity() >> 16);
            int scrollDefaultDelay3 = 19 - (ViewConfiguration.getScrollDefaultDelay() >> 16);
            char cNormalizeMetaState4 = (char) KeyEvent.normalizeMetaState(0);
            byte b3110 = (byte) 0;
            byte b3111 = b3110;
            Object[] objArr4115 = new Object[1];
            l(b3110, b3111, (byte) (b3111 | 8), objArr4115);
            objE7 = e.a(minimumFlingVelocity3, scrollDefaultDelay3, cNormalizeMetaState4, 1663354293, false, (String) objArr4115[0], null);
        }
        j4 = ((Field) objE7).getLong(null);
        if (j4 != j10) {
            Object[] objArr4116 = {0, 0, -2000887231};
            objE8 = e.e(249143945);
            if (objE8 == null) {
                int i919 = (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 1217;
                int gidForName4 = 18 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING);
                char bitsPerPixel4 = (char) ((-1) - ImageFormat.getBitsPerPixel(0));
                byte b3112 = (byte) 0;
                byte b3113 = b3112;
                Object[] objArr4117 = new Object[1];
                l(b3112, b3113, (byte) (b3113 | 7), objArr4117);
                String str210 = (String) objArr4117[0];
                Class cls115 = Integer.TYPE;
                objE8 = e.a(i919, gidForName4, bitsPerPixel4, -1463968880, false, str210, new Class[]{cls115, cls115, cls115});
            }
            Object[] objArr515 = (Object[]) ((Method) objE8).invoke(null, objArr4116);
            objE9 = e.e(-981902672);
            if (objE9 == null) {
                int i9110 = (ExpandableListView.getPackedPositionForGroup(0) > r8 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == r8 ? 0 : -1)) + 1217;
                int iIndexOf5 = 18 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
                char windowTouchSlop4 = (char) (ViewConfiguration.getWindowTouchSlop() >> 8);
                byte b3114 = (byte) 0;
                Object[] objArr516 = new Object[1];
                l(b3114, b3114, (byte) $$a.length, objArr516);
                objE9 = e.a(i9110, iIndexOf5, windowTouchSlop4, 1662870441, false, (String) objArr516[0], null);
            }
            ((Field) objE9).set(null, objArr515);
            Long lValueOf12 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
            objE10 = e.e(-985596756);
            if (objE10 == null) {
                int i9111 = (ExpandableListView.getPackedPositionForGroup(0) > r8 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == r8 ? 0 : -1)) + 1217;
                int scrollBarFadeDuration4 = (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 19;
                char mirror7 = (char) ('0' - AndroidCharacter.getMirror('0'));
                byte b3115 = (byte) 0;
                byte b47 = b3115;
                Object[] objArr517 = new Object[1];
                l(b3115, b47, (byte) (b47 | 8), objArr517);
                objE10 = e.a(i9111, scrollBarFadeDuration4, mirror7, 1663354293, false, (String) objArr517[0], null);
            }
            ((Field) objE10).set(null, lValueOf12);
            objArr5 = objArr515;
        } else {
            Object[] objArr4118 = {0, 0, -2000887231};
            objE8 = e.e(249143945);
            if (objE8 == null) {
                int i9112 = (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 1217;
                int gidForName5 = 18 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING);
                char bitsPerPixel5 = (char) ((-1) - ImageFormat.getBitsPerPixel(0));
                byte b3116 = (byte) 0;
                byte b3117 = b3116;
                Object[] objArr4119 = new Object[1];
                l(b3116, b3117, (byte) (b3117 | 7), objArr4119);
                String str211 = (String) objArr4119[0];
                Class cls116 = Integer.TYPE;
                objE8 = e.a(i9112, gidForName5, bitsPerPixel5, -1463968880, false, str211, new Class[]{cls116, cls116, cls116});
            }
            Object[] objArr518 = (Object[]) ((Method) objE8).invoke(null, objArr4118);
            objE9 = e.e(-981902672);
            if (objE9 == null) {
                int i9113 = (ExpandableListView.getPackedPositionForGroup(0) > r8 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == r8 ? 0 : -1)) + 1217;
                int iIndexOf6 = 18 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
                char windowTouchSlop5 = (char) (ViewConfiguration.getWindowTouchSlop() >> 8);
                byte b3118 = (byte) 0;
                Object[] objArr519 = new Object[1];
                l(b3118, b3118, (byte) $$a.length, objArr519);
                objE9 = e.a(i9113, iIndexOf6, windowTouchSlop5, 1662870441, false, (String) objArr519[0], null);
            }
            ((Field) objE9).set(null, objArr518);
            Long lValueOf13 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
            objE10 = e.e(-985596756);
            if (objE10 == null) {
                int i9114 = (ExpandableListView.getPackedPositionForGroup(0) > r8 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == r8 ? 0 : -1)) + 1217;
                int scrollBarFadeDuration5 = (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 19;
                char mirror8 = (char) ('0' - AndroidCharacter.getMirror('0'));
                byte b3119 = (byte) 0;
                byte b48 = b3119;
                Object[] objArr5110 = new Object[1];
                l(b3119, b48, (byte) (b48 | 8), objArr5110);
                objE10 = e.a(i9114, scrollBarFadeDuration5, mirror8, 1663354293, false, (String) objArr5110[0], null);
            }
            ((Field) objE10).set(null, lValueOf13);
            objArr5 = objArr518;
        }
        i12 = ((int[]) objArr5[8])[0];
        i13 = ((int[]) objArr5[4])[0];
        if (i13 != i12) {
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add((String) objArr5[c2]);
            arrayList3.add((String) objArr5[3]);
            arrayList3.add((String) objArr5[7]);
            arrayList3.add((String) objArr5[1]);
            arrayList3.add((String) objArr5[0]);
            arrayList3.add((String) objArr5[6]);
            arrayList3.add((String) objArr5[2]);
            throw new RuntimeException(String.valueOf(i13));
        }
        Object[] objArr5111 = new Object[10];
        objArr5111[4] = new int[]{i1010};
        objArr5111[8] = new int[]{i1011};
        objArr5111[9] = new int[1];
        int i9115 = ((int[]) objArr5[9])[0];
        int i1015 = ((int[]) objArr5[4])[0];
        int i1016 = ((int[]) objArr5[8])[0];
        String str116 = (String) objArr5[c2];
        String str117 = (String) objArr5[3];
        String str118 = (String) objArr5[7];
        String str119 = (String) objArr5[1];
        String str1110 = (String) objArr5[0];
        String str1111 = (String) objArr5[6];
        String str212 = (String) objArr5[2];
        objArr5111[c2] = str116;
        objArr5111[3] = str117;
        objArr5111[7] = str118;
        objArr5111[1] = str119;
        objArr5111[0] = str1110;
        objArr5111[6] = str1111;
        objArr5111[2] = str212;
        int iNextInt7 = new Random().nextInt(1430016836);
        int i1017 = i9115 + (-435074428) + (((-1082985) | iNextInt7) * (-381)) + (((~((~iNextInt7) | 768502038)) | (-550801019)) * 381) + 412616904;
        int i1018 = (i1017 << 13) ^ i1017;
        int i1019 = i1018 ^ (i1018 >>> 17);
        ((int[]) objArr5111[9])[0] = i1019 ^ (i1019 << 5);
        this.c = d();
    }

    static void init$0() {
        $$a = new byte[]{78, 74, -83, -43};
        $$b = 185;
    }

    static void init$1() {
        byte[] bArr = new byte[608];
        System.arraycopy("\u001f##ëïý:Èéû\rûúñøñF¼ù\bôø\u0002õ\u0001ç\u0001@Èì\u00026Çñ\u00022Ç/½ïý:Èéû\rûúñøñF¼ù\bôø\u0002õ\u0001ç\u0001@Èì\u00026Àöõ\nîÿ\bð9Ä2Æ:»ïý:Èéû\rûúñøñF¼ù\bôø\u0002õ\u0001ç\u0001@Èì\u00026Çñ\u00022Ç/Æ0Å1Ä<íïý:Èéû\rûúñøñF¶\tñ÷@Æ0¿7±ïý:Èéû\rûúñøñF¼ù\bôø\u0002õ\u0001ç\u0001@Èì\u00026Àöõ\nîÿ\bð9·?Ãïý:Èéû\rûúñøñF¼ù\bôø\u0002õ\u0001ç\u0001@Èì\u00026Çñ\u00022Ç/Æ0Å1Çïý:Èéû\rûúñøñF¶\tñ÷@Æ0Ç/»E½ïý:Èéû\rûúñøñF¼ù\bôø\u0002õ\u0001ç\u0001@Èì\u00026Àöõ\nîÿ\bð9¶ú\u000eè\u0006ñú\u0006\u0001ë@À@»ïý:Èéû\rûúñøñF¼ù\bôø\u0002õ\u0001ç\u0001@Èì\u00026Àöõ\nîÿ\bð9À6Ç9¾ïý:Èéû\rûúñøñF¼ù\bôø\u0002õ\u0001ç\u0001@Èì\u00026Àöõ\nîÿ\bð9¸>Æïý:Èéû\rûúñøñF¼ù\bôø\u0002õ\u0001ç\u0001@Èì\u00026Àöõ\nîÿ\bð9¶ú\u000eè\u0006ñú\u0006\u0001ë@°P»ïý:Èéû\rûúñøñF¼ù\bôø\u0002õ\u0001ç\u0001@Èì\u00026Àöõ\nîÿ\bð9È\u0004\"õÿúþ\b»ïý:Èéû\rûúñøñF¼ù\bôø\u0002õ\u0001ç\u0001@Èì\u00026Àöõ\nîÿ\bð9½9Ä2Â>ºïý:Èéû\rûúñøñF¼ù\bôø\u0002õ\u0001ç\u0001@Èì\u00026Èî\bðî\u0000\u0006\u0001ë@Æ0Æ0Ç9½ïý:Èéû\rûúñøñF¼ù\bôø\u0002õ\u0001ç\u0001@Èì\u00026Àöõ\nîÿ\bð9Á5Ç".getBytes("ISO-8859-1"), 0, bArr, 0, 608);
        $$d = bArr;
        $$e = 107;
    }

    static void init$2() {
        $$c = new byte[]{11, -103, 88, 68};
        $$f = 166;
    }

    private static void k(int[] iArr, int i2, String str, String str2, Object[] objArr) throws Throwable {
        char[] cArr;
        String str3 = str2;
        Object bytes = str3;
        if (str3 != null) {
            bytes = str3.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        char[] charArray = str != null ? str.toCharArray() : str;
        i iVar = new i();
        char[] cArr2 = d;
        Class cls = Integer.TYPE;
        if (cArr2 != null) {
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            for (int i3 = 0; i3 < length; i3++) {
                $11 = ($10 + 27) % 128;
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr2[i3])};
                    Object objE = e.e(-1324525669);
                    if (objE == null) {
                        objE = e.a(282 - View.getDefaultSize(0, 0), (ViewConfiguration.getTouchSlop() >> 8) + 46, (char) Color.green(0), 392785538, false, "i", new Class[]{cls});
                    }
                    cArr3[i3] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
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
        Object[] objArr3 = {Integer.valueOf(e)};
        Object objE2 = e.e(-1931699853);
        if (objE2 == null) {
            byte b2 = (byte) 0;
            byte b3 = b2;
            objE2 = e.a(TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 1678, 16777236 + Color.rgb(0, 0, 0), (char) (ExpandableListView.getPackedPositionGroup(0L) + 8384), 716742762, false, $$g(b2, b3, (byte) (b3 | 17)), new Class[]{cls});
        }
        int iIntValue = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
        if (i) {
            int length2 = bArr.length;
            iVar.d = length2;
            char[] cArr4 = new char[length2];
            iVar.a = 0;
            while (true) {
                int i4 = iVar.a;
                int i5 = iVar.d;
                if (i4 >= i5) {
                    objArr[0] = new String(cArr4);
                    return;
                }
                int i10 = $10 + 57;
                $11 = i10 % 128;
                if (i10 % 2 == 0) {
                    cArr4[i4] = (char) (cArr2[bArr[(i5 + 1) - i4] - i2] >> iIntValue);
                    Object[] objArr4 = {iVar, iVar};
                    Object objE3 = e.e(451187971);
                    if (objE3 == null) {
                        objE3 = e.a(235 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), 46 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), (char) (41136 - ExpandableListView.getPackedPositionChild(r10)), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                } else {
                    cArr4[i4] = (char) (cArr2[bArr[(i5 - 1) - i4] + i2] - iIntValue);
                    Object[] objArr5 = {iVar, iVar};
                    Object objE4 = e.e(451187971);
                    if (objE4 == null) {
                        objE4 = e.a(ExpandableListView.getPackedPositionType(0L) + 236, View.getDefaultSize(0, 0) + 46, (char) (41137 - (ViewConfiguration.getFadingEdgeLength() >> 16)), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE4).invoke(null, objArr5);
                }
            }
        } else {
            if (!b) {
                int length3 = iArr.length;
                iVar.d = length3;
                char[] cArr5 = new char[length3];
                iVar.a = 0;
                while (true) {
                    int i11 = iVar.a;
                    int i12 = iVar.d;
                    if (i11 >= i12) {
                        break;
                    }
                    $10 = ($11 + 67) % 128;
                    cArr5[i11] = (char) (cArr2[iArr[(i12 - 1) - i11] - i2] - iIntValue);
                    iVar.a = i11 + 1;
                }
                String str4 = new String(cArr5);
                int i13 = $11 + 11;
                $10 = i13 % 128;
                if (i13 % 2 != 0) {
                    throw null;
                }
                objArr[0] = str4;
                return;
            }
            int i14 = $10 + 29;
            $11 = i14 % 128;
            if (i14 % 2 == 0) {
                int length4 = charArray.length;
                iVar.d = length4;
                cArr = new char[length4];
                iVar.a = 1;
            } else {
                int length5 = charArray.length;
                iVar.d = length5;
                cArr = new char[length5];
                iVar.a = 0;
            }
            while (true) {
                int i15 = iVar.a;
                int i16 = iVar.d;
                if (i15 >= i16) {
                    objArr[0] = new String(cArr);
                    return;
                }
                cArr[i15] = (char) (cArr2[charArray[(i16 - 1) - i15] - i2] - iIntValue);
                Object[] objArr6 = {iVar, iVar};
                Object objE5 = e.e(451187971);
                if (objE5 == null) {
                    objE5 = e.a((KeyEvent.getMaxKeyCode() >> 16) + 236, 45 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0), (char) (41138 - (ViewConfiguration.getZoomControlsTimeout() > r10 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == r10 ? 0 : -1))), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                }
                ((Method) objE5).invoke(null, objArr6);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void l(byte r5, short r6, byte r7, java.lang.Object[] r8) {
        /*
            int r5 = r5 * 3
            int r0 = r5 + 1
            int r6 = r6 * 2
            int r6 = 3 - r6
            int r7 = 105 - r7
            byte[] r1 = com.assaabloy.mobilekeys.api.internal.o.b.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L14
            r4 = r5
            r3 = r2
            goto L28
        L14:
            r3 = r2
        L15:
            byte r4 = (byte) r7
            r0[r3] = r4
            int r6 = r6 + 1
            if (r3 != r5) goto L24
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            r8[r2] = r5
            return
        L24:
            int r3 = r3 + 1
            r4 = r1[r6]
        L28:
            int r7 = r7 + r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.o.b.l(byte, short, byte, java.lang.Object[]):void");
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0025). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void p(int r5, short r6, short r7, java.lang.Object[] r8) {
        /*
            int r7 = r7 + 4
            int r6 = r6 + 97
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.o.b.$$d
            int r1 = r5 + 1
            byte[] r1 = new byte[r1]
            r2 = -1
            if (r0 != 0) goto L10
            r3 = r5
            r6 = r7
            goto L25
        L10:
            r4 = r7
            r7 = r6
            r6 = r4
        L13:
            int r2 = r2 + 1
            byte r3 = (byte) r7
            r1[r2] = r3
            if (r2 != r5) goto L23
            java.lang.String r5 = new java.lang.String
            r6 = 0
            r5.<init>(r1, r6)
            r8[r6] = r5
            return
        L23:
            r3 = r0[r6]
        L25:
            int r3 = -r3
            int r7 = r7 + r3
            int r7 = r7 + (-5)
            int r6 = r6 + 1
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.o.b.p(int, short, short, java.lang.Object[]):void");
    }

    private static void q(int[] iArr, boolean z, String str, Object[] objArr) throws Throwable {
        int i2;
        String str2 = str;
        Object bytes = str2;
        if (str2 != null) {
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        s sVar = new s();
        int i3 = 0;
        int i4 = iArr[0];
        byte b2 = 1;
        int i5 = iArr[1];
        int i10 = iArr[2];
        int i11 = iArr[3];
        char[] cArr = j;
        Class cls = Integer.TYPE;
        if (cArr != null) {
            int length = cArr.length;
            char[] cArr2 = new char[length];
            int i12 = 0;
            while (i12 < length) {
                try {
                    byte b3 = b2;
                    Object[] objArr2 = {Integer.valueOf(cArr[i12])};
                    Object objE = e.e(150973853);
                    if (objE == null) {
                        byte b4 = (byte) i3;
                        byte b5 = b4;
                        objE = e.a(1934 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), ExpandableListView.getPackedPositionChild(0L) + 21, (char) (1 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))), -1365535612, false, $$g(b4, b5, b5), new Class[]{cls});
                    }
                    cArr2[i12] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i12++;
                    b2 = b3;
                    bArr = bArr;
                    i3 = 0;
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
        byte b10 = b2;
        char[] cArr3 = new char[i5];
        System.arraycopy(cArr, i4, cArr3, 0, i5);
        if (bArr2 != null) {
            char[] cArr4 = new char[i5];
            sVar.e = 0;
            char c2 = 0;
            while (true) {
                int i13 = sVar.e;
                if (i13 >= i5) {
                    break;
                }
                byte b11 = b10;
                if (bArr2[i13] == b11) {
                    char c3 = cArr3[i13];
                    Object[] objArr3 = new Object[2];
                    objArr3[b11] = Integer.valueOf(c2);
                    objArr3[0] = Integer.valueOf(c3);
                    Object objE2 = e.e(-755456832);
                    if (objE2 == null) {
                        byte b12 = (byte) 0;
                        byte b13 = b12;
                        objE2 = e.a(1660 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), 19 - (ViewConfiguration.getScrollBarSize() >> 8), (char) View.resolveSize(0, 0), 1956421081, false, $$g(b12, b13, (byte) (b13 + 2)), new Class[]{cls, cls});
                    }
                    cArr4[i13] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                } else {
                    Object[] objArr4 = {Integer.valueOf(cArr3[i13]), Integer.valueOf(c2)};
                    Object objE3 = e.e(511204739);
                    if (objE3 == null) {
                        byte b14 = (byte) 0;
                        byte b15 = b14;
                        objE3 = e.a(1621 - ((Process.getThreadPriority(0) + 20) >> 6), (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 17, (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), -1206098790, false, $$g(b14, b15, (byte) (b15 + 3)), new Class[]{cls, cls});
                    }
                    cArr4[i13] = ((Character) ((Method) objE3).invoke(null, objArr4)).charValue();
                }
                c2 = cArr4[sVar.e];
                Object[] objArr5 = {sVar, sVar};
                Object objE4 = e.e(-258857249);
                if (objE4 == null) {
                    objE4 = e.a(421 - (ViewConfiguration.getJumpTapTimeout() >> 16), 55 - (ViewConfiguration.getTapTimeout() >> 16), (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0), 1458970566, false, "w", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
                b10 = 1;
            }
            cArr3 = cArr4;
        }
        if (i11 > 0) {
            char[] cArr5 = new char[i5];
            i2 = 0;
            System.arraycopy(cArr3, 0, cArr5, 0, i5);
            int i14 = i5 - i11;
            System.arraycopy(cArr5, 0, cArr3, i14, i11);
            System.arraycopy(cArr5, i11, cArr3, 0, i14);
        } else {
            i2 = 0;
        }
        if (z) {
            char[] cArr6 = new char[i5];
            sVar.e = i2;
            while (true) {
                int i15 = sVar.e;
                if (i15 >= i5) {
                    break;
                }
                cArr6[i15] = cArr3[(i5 - i15) - 1];
                sVar.e = i15 + 1;
            }
            cArr3 = cArr6;
        }
        if (i10 > 0) {
            sVar.e = 0;
            while (true) {
                int i16 = sVar.e;
                if (i16 >= i5) {
                    break;
                }
                cArr3[i16] = (char) (cArr3[i16] - iArr[2]);
                sVar.e = i16 + 1;
            }
        }
        objArr[0] = new String(cArr3);
    }

    /* JADX WARN: Code duplicated, block: B:51:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:52:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:55:0x0207 A[Catch: all -> 0x0363, TryCatch #0 {all -> 0x0363, blocks: (B:17:0x004e, B:19:0x005c, B:21:0x0096, B:24:0x00b7, B:26:0x00c5, B:27:0x00f4, B:31:0x0116, B:33:0x0124, B:34:0x0151, B:53:0x01bd, B:55:0x0207, B:57:0x0256, B:60:0x0269, B:62:0x02a1, B:63:0x02e2), top: B:80:0x004e }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0250  */
    /* JADX WARN: Code duplicated, block: B:60:0x0269 A[Catch: all -> 0x0363, TRY_ENTER, TryCatch #0 {all -> 0x0363, blocks: (B:17:0x004e, B:19:0x005c, B:21:0x0096, B:24:0x00b7, B:26:0x00c5, B:27:0x00f4, B:31:0x0116, B:33:0x0124, B:34:0x0151, B:53:0x01bd, B:55:0x0207, B:57:0x0256, B:60:0x0269, B:62:0x02a1, B:63:0x02e2), top: B:80:0x004e }] */
    /* JADX WARN: Code duplicated, block: B:62:0x02a1 A[Catch: all -> 0x0363, TryCatch #0 {all -> 0x0363, blocks: (B:17:0x004e, B:19:0x005c, B:21:0x0096, B:24:0x00b7, B:26:0x00c5, B:27:0x00f4, B:31:0x0116, B:33:0x0124, B:34:0x0151, B:53:0x01bd, B:55:0x0207, B:57:0x0256, B:60:0x0269, B:62:0x02a1, B:63:0x02e2), top: B:80:0x004e }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0302  */
    /* JADX WARN: Code duplicated, block: B:67:0x0309  */
    /* JADX WARN: Code duplicated, block: B:68:0x0330  */
    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    private static void r(byte b2, int i2, String str, Object[] objArr) throws Throwable {
        Object charArray;
        int i3;
        char c2;
        Object objE;
        int iIntValue;
        int i4;
        int i5;
        int i10;
        Object objE2;
        int i11 = $10 + 95;
        $11 = i11 % 128;
        int i12 = 2;
        int i13 = 0;
        if (i11 % 2 == 0) {
            int i14 = 74 / 0;
            if (str != null) {
                charArray = str.toCharArray();
                $10 = ($11 + 45) % 128;
            } else {
                charArray = str;
            }
        } else if (str != null) {
            charArray = str.toCharArray();
            $10 = ($11 + 45) % 128;
        } else {
            charArray = str;
        }
        char[] cArr = (char[]) charArray;
        f fVar = new f();
        char[] cArr2 = g;
        char c3 = '0';
        Class cls = Integer.TYPE;
        int i15 = -725354824;
        Object obj = null;
        if (cArr2 != null) {
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            int i16 = 0;
            while (i16 < length) {
                int i17 = $11 + 27;
                $10 = i17 % 128;
                if (i17 % i12 != 0) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(cArr2[i16])};
                        Object objE3 = e.e(i15);
                        if (objE3 == null) {
                            int mode = View.MeasureSpec.getMode(i13) + 2118;
                            int deadChar = KeyEvent.getDeadChar(i13, i13) + 20;
                            char cIndexOf = (char) (TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, c3) + 15339);
                            byte b3 = (byte) i13;
                            byte b4 = b3;
                            objE3 = e.a(mode, deadChar, cIndexOf, 1923600289, false, $$g(b3, b4, (byte) (b4 | 50)), new Class[]{cls});
                        }
                        cArr3[i16] = ((Character) ((Method) objE3).invoke(obj, objArr2)).charValue();
                        i16 %= 0;
                        i15 = i15;
                        i12 = i12;
                        i13 = i13;
                        c3 = '0';
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                } else {
                    int i18 = i12;
                    int i19 = i13;
                    int i20 = i15;
                    Object[] objArr3 = {Integer.valueOf(cArr2[i16])};
                    Object objE4 = e.e(i20);
                    if (objE4 == null) {
                        byte b5 = (byte) i19;
                        byte b10 = b5;
                        objE4 = e.a(View.MeasureSpec.getMode(i19) + 2118, 20 - View.resolveSizeAndState(i19, i19, i19), (char) (15338 - (ViewConfiguration.getTapTimeout() >> 16)), 1923600289, false, $$g(b5, b10, (byte) (b10 | 50)), new Class[]{cls});
                    }
                    cArr3[i16] = ((Character) ((Method) objE4).invoke(null, objArr3)).charValue();
                    i16++;
                    i15 = i20;
                    i12 = i18;
                    i13 = 0;
                    c3 = '0';
                    obj = null;
                }
            }
            cArr2 = cArr3;
        }
        int i21 = i12;
        int i22 = i15;
        Object[] objArr4 = {Integer.valueOf(h)};
        Object objE5 = e.e(i22);
        if (objE5 == null) {
            byte b11 = (byte) 0;
            byte b12 = b11;
            objE5 = e.a((ViewConfiguration.getEdgeSlop() >> 16) + 2118, 20 - (ViewConfiguration.getEdgeSlop() >> 16), (char) (TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 15338), 1923600289, false, $$g(b11, b12, (byte) (b12 | 50)), new Class[]{cls});
        }
        char cCharValue = ((Character) ((Method) objE5).invoke(null, objArr4)).charValue();
        char[] cArr4 = new char[i2];
        if (i2 % 2 != 0) {
            i3 = i2 - 1;
            cArr4[i3] = (char) (cArr[i3] - b2);
        } else {
            i3 = i2;
        }
        char c4 = 1;
        if (i3 > 1) {
            $10 = ($11 + 25) % 128;
            fVar.a = 0;
            while (true) {
                int i23 = fVar.a;
                if (i23 >= i3) {
                    break;
                }
                int i24 = $11 + 43;
                $10 = i24 % 128;
                if (i24 % 2 != 0) {
                    char c5 = cArr[i23];
                    fVar.c = c5;
                    char c10 = cArr[i23];
                    fVar.d = c10;
                    if (c5 == c10) {
                        cArr4[i23] = (char) (fVar.c - b2);
                        cArr4[i23 + 1] = (char) (fVar.d - b2);
                        c2 = c4;
                    } else {
                        Object[] objArr5 = new Object[13];
                        objArr5[12] = fVar;
                        objArr5[11] = Integer.valueOf(cCharValue);
                        objArr5[10] = fVar;
                        objArr5[9] = fVar;
                        objArr5[8] = Integer.valueOf(cCharValue);
                        objArr5[7] = fVar;
                        objArr5[6] = fVar;
                        objArr5[5] = Integer.valueOf(cCharValue);
                        objArr5[4] = fVar;
                        objArr5[3] = fVar;
                        objArr5[i21] = Integer.valueOf(cCharValue);
                        objArr5[c4] = fVar;
                        c2 = c4;
                        objArr5[0] = fVar;
                        objE = e.e(1841057700);
                        if (objE == null) {
                            int iLastIndexOf = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 2387;
                            int trimmedLength = 17 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING);
                            char cBlue = (char) (Color.blue(0) + 4679);
                            Class cls2 = Integer.TYPE;
                            objE = e.a(iLastIndexOf, trimmedLength, cBlue, -875006275, false, "H", new Class[]{Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class});
                        }
                        iIntValue = ((Integer) ((Method) objE).invoke(null, objArr5)).intValue();
                        i4 = fVar.j;
                        if (iIntValue == i4) {
                            Object[] objArr6 = new Object[11];
                            objArr6[10] = fVar;
                            objArr6[9] = Integer.valueOf(cCharValue);
                            objArr6[8] = fVar;
                            objArr6[7] = Integer.valueOf(cCharValue);
                            objArr6[6] = Integer.valueOf(cCharValue);
                            objArr6[5] = fVar;
                            objArr6[4] = fVar;
                            objArr6[3] = Integer.valueOf(cCharValue);
                            objArr6[i21] = Integer.valueOf(cCharValue);
                            objArr6[c2] = fVar;
                            objArr6[0] = fVar;
                            objE2 = e.e(484423241);
                            if (objE2 == null) {
                                int doubleTapTimeout = 1199 - (ViewConfiguration.getDoubleTapTimeout() >> 16);
                                int iMyTid = (Process.myTid() >> 22) + 18;
                                char cRed = (char) Color.red(0);
                                byte b13 = (byte) 0;
                                byte b14 = b13;
                                String str$$g = $$g(b13, b14, (byte) (b14 | 51));
                                Class cls3 = Integer.TYPE;
                                objE2 = e.a(doubleTapTimeout, iMyTid, cRed, -1162113200, false, str$$g, new Class[]{Object.class, Object.class, cls3, cls3, Object.class, Object.class, cls3, cls3, Object.class, cls3, Object.class});
                            }
                            int iIntValue2 = ((Integer) ((Method) objE2).invoke(null, objArr6)).intValue();
                            int i25 = (fVar.e * cCharValue) + fVar.j;
                            int i26 = fVar.a;
                            cArr4[i26] = cArr2[iIntValue2];
                            cArr4[i26 + 1] = cArr2[i25];
                        } else {
                            i5 = fVar.b;
                            i10 = fVar.e;
                            if (i5 == i10) {
                                int i27 = ((fVar.h + cCharValue) - 1) % cCharValue;
                                fVar.h = i27;
                                int i28 = ((i4 + cCharValue) - 1) % cCharValue;
                                fVar.j = i28;
                                int i29 = (i10 * cCharValue) + i28;
                                int i30 = fVar.a;
                                cArr4[i30] = cArr2[(i5 * cCharValue) + i27];
                                cArr4[i30 + 1] = cArr2[i29];
                                $10 = ($11 + 75) % 128;
                            } else {
                                int i31 = (i5 * cCharValue) + i4;
                                int i32 = (i10 * cCharValue) + fVar.h;
                                int i33 = fVar.a;
                                cArr4[i33] = cArr2[i31];
                                cArr4[i33 + 1] = cArr2[i32];
                            }
                        }
                    }
                } else {
                    char c11 = cArr[i23];
                    fVar.c = c11;
                    char c12 = cArr[i23 + 1];
                    fVar.d = c12;
                    if (c11 == c12) {
                        cArr4[i23] = (char) (fVar.c - b2);
                        cArr4[i23 + 1] = (char) (fVar.d - b2);
                        c2 = c4;
                    } else {
                        Object[] objArr7 = new Object[13];
                        objArr7[12] = fVar;
                        objArr7[11] = Integer.valueOf(cCharValue);
                        objArr7[10] = fVar;
                        objArr7[9] = fVar;
                        objArr7[8] = Integer.valueOf(cCharValue);
                        objArr7[7] = fVar;
                        objArr7[6] = fVar;
                        objArr7[5] = Integer.valueOf(cCharValue);
                        objArr7[4] = fVar;
                        objArr7[3] = fVar;
                        objArr7[i21] = Integer.valueOf(cCharValue);
                        objArr7[c4] = fVar;
                        c2 = c4;
                        objArr7[0] = fVar;
                        objE = e.e(1841057700);
                        if (objE == null) {
                            int iLastIndexOf2 = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 2387;
                            int trimmedLength2 = 17 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING);
                            char cBlue2 = (char) (Color.blue(0) + 4679);
                            Class cls4 = Integer.TYPE;
                            objE = e.a(iLastIndexOf2, trimmedLength2, cBlue2, -875006275, false, "H", new Class[]{Object.class, Object.class, cls4, Object.class, Object.class, cls4, Object.class, Object.class, cls4, Object.class, Object.class, cls4, Object.class});
                        }
                        iIntValue = ((Integer) ((Method) objE).invoke(null, objArr7)).intValue();
                        i4 = fVar.j;
                        if (iIntValue == i4) {
                            Object[] objArr8 = new Object[11];
                            objArr8[10] = fVar;
                            objArr8[9] = Integer.valueOf(cCharValue);
                            objArr8[8] = fVar;
                            objArr8[7] = Integer.valueOf(cCharValue);
                            objArr8[6] = Integer.valueOf(cCharValue);
                            objArr8[5] = fVar;
                            objArr8[4] = fVar;
                            objArr8[3] = Integer.valueOf(cCharValue);
                            objArr8[i21] = Integer.valueOf(cCharValue);
                            objArr8[c2] = fVar;
                            objArr8[0] = fVar;
                            objE2 = e.e(484423241);
                            if (objE2 == null) {
                                int doubleTapTimeout2 = 1199 - (ViewConfiguration.getDoubleTapTimeout() >> 16);
                                int iMyTid2 = (Process.myTid() >> 22) + 18;
                                char cRed2 = (char) Color.red(0);
                                byte b15 = (byte) 0;
                                byte b16 = b15;
                                String str$$g2 = $$g(b15, b16, (byte) (b16 | 51));
                                Class cls5 = Integer.TYPE;
                                objE2 = e.a(doubleTapTimeout2, iMyTid2, cRed2, -1162113200, false, str$$g2, new Class[]{Object.class, Object.class, cls5, cls5, Object.class, Object.class, cls5, cls5, Object.class, cls5, Object.class});
                            }
                            int iIntValue3 = ((Integer) ((Method) objE2).invoke(null, objArr8)).intValue();
                            int i210 = (fVar.e * cCharValue) + fVar.j;
                            int i211 = fVar.a;
                            cArr4[i211] = cArr2[iIntValue3];
                            cArr4[i211 + 1] = cArr2[i210];
                        } else {
                            i5 = fVar.b;
                            i10 = fVar.e;
                            if (i5 == i10) {
                                int i212 = ((fVar.h + cCharValue) - 1) % cCharValue;
                                fVar.h = i212;
                                int i213 = ((i4 + cCharValue) - 1) % cCharValue;
                                fVar.j = i213;
                                int i214 = (i10 * cCharValue) + i213;
                                int i34 = fVar.a;
                                cArr4[i34] = cArr2[(i5 * cCharValue) + i212];
                                cArr4[i34 + 1] = cArr2[i214];
                                $10 = ($11 + 75) % 128;
                            } else {
                                int i35 = (i5 * cCharValue) + i4;
                                int i36 = (i10 * cCharValue) + fVar.h;
                                int i37 = fVar.a;
                                cArr4[i37] = cArr2[i35];
                                cArr4[i37 + 1] = cArr2[i36];
                            }
                        }
                    }
                }
                fVar.a += 2;
                c4 = c2;
            }
        }
        for (int i38 = 0; i38 < i2; i38++) {
            cArr4[i38] = (char) (cArr4[i38] ^ 13722);
        }
        objArr[0] = new String(cArr4);
    }

    /* JADX WARN: Code duplicated, block: B:169:0x0ea4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:170:0x0ea6  */
    /* JADX WARN: Code duplicated, block: B:172:0x0eac  */
    /* JADX WARN: Code duplicated, block: B:175:0x0ec9 A[Catch: all -> 0x12e8, TryCatch #5 {all -> 0x12e8, blocks: (B:173:0x0eae, B:175:0x0ec9, B:176:0x0f04, B:19:0x01ab, B:21:0x01c7, B:23:0x0202), top: B:229:0x01ab }] */
    /* JADX WARN: Code duplicated, block: B:179:0x0f16  */
    /* JADX WARN: Code duplicated, block: B:184:0x0f70  */
    @Nullable
    public final SymmetricKey a(@NotNull String str) throws Throwable {
        int i2;
        int i3;
        Object[] objArr;
        Object[] objArr2;
        Object[] objArr3;
        Object[] objArr4;
        int i4;
        Object[] objArr5;
        Object[] objArr6;
        int length;
        Object objE;
        Object objE2;
        Object objE3;
        Object[] objArr7;
        n = (f + 13) % 128;
        Object[] objArr8 = new Object[1];
        k(null, (Process.myTid() >> 22) + SignalFilter.MAX_RSSI, null, "\u0091\u0090\u0085\u008f\u008e\u008d\u008c\u008b\u0088\u008a\u0089\u0087\u0088\u0085\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081", objArr8);
        String strIntern = ((String) objArr8[0]).intern();
        Object[] objArr9 = new Object[1];
        k(null, (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + SignalFilter.MAX_RSSI, null, "\u008c\u008d\u0086\u008b\u008f\u0081\u008c\u0093\u0083\u008c\u0088\u0092\u0081\u008f\u008c", objArr9);
        String strIntern2 = ((String) objArr9[0]).intern();
        Object objE4 = e.e(-985596756);
        char c2 = '0';
        if (objE4 == null) {
            int i5 = 1218 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1));
            int modifierMetaStateMask = 18 - ((byte) KeyEvent.getModifierMetaStateMask());
            char cIndexOf = (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 1);
            byte b2 = (byte) 0;
            byte b3 = b2;
            Object[] objArr10 = new Object[1];
            l(b2, b3, (byte) (b3 | 8), objArr10);
            objE4 = e.a(i5, modifierMetaStateMask, cIndexOf, 1663354293, false, (String) objArr10[0], null);
        }
        long j2 = ((Field) objE4).getLong(null);
        int i10 = 4;
        int i11 = 3;
        if (j2 == -1 || j2 + 1907 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            c2 = '0';
            i2 = 2;
            i3 = 8;
            try {
                Object[] objArr11 = {Integer.valueOf(str != null ? str.length() : 0), 0, 1820393686};
                Object objE5 = e.e(249143945);
                if (objE5 == null) {
                    int iArgb = 1217 - Color.argb(0, 0, 0, 0);
                    int fadingEdgeLength = 19 - (ViewConfiguration.getFadingEdgeLength() >> 16);
                    char cCombineMeasuredStates = (char) View.combineMeasuredStates(0, 0);
                    byte b4 = (byte) 0;
                    byte b5 = b4;
                    Object[] objArr12 = new Object[1];
                    l(b4, b5, (byte) (b5 | 7), objArr12);
                    String str2 = (String) objArr12[0];
                    Class cls = Integer.TYPE;
                    objE5 = e.a(iArgb, fadingEdgeLength, cCombineMeasuredStates, -1463968880, false, str2, new Class[]{cls, cls, cls});
                }
                objArr = (Object[]) ((Method) objE5).invoke(null, objArr11);
                Object objE6 = e.e(-981902672);
                if (objE6 == null) {
                    int iIndexOf = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 1217;
                    int longPressTimeout = 19 - (ViewConfiguration.getLongPressTimeout() >> 16);
                    char scrollDefaultDelay = (char) (ViewConfiguration.getScrollDefaultDelay() >> 16);
                    byte b10 = (byte) 0;
                    Object[] objArr13 = new Object[1];
                    l(b10, b10, (byte) $$a.length, objArr13);
                    objE6 = e.a(iIndexOf, longPressTimeout, scrollDefaultDelay, 1662870441, false, (String) objArr13[0], null);
                }
                ((Field) objE6).set(null, objArr);
                try {
                    Long lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    Object objE7 = e.e(-985596756);
                    if (objE7 == null) {
                        int windowTouchSlop = (ViewConfiguration.getWindowTouchSlop() >> 8) + 1217;
                        int modifierMetaStateMask2 = ((byte) KeyEvent.getModifierMetaStateMask()) + 20;
                        char cIndexOf2 = (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0);
                        byte b11 = (byte) 0;
                        byte b12 = b11;
                        Object[] objArr14 = new Object[1];
                        l(b11, b12, (byte) (b12 | 8), objArr14);
                        objE7 = e.a(windowTouchSlop, modifierMetaStateMask2, cIndexOf2, 1663354293, false, (String) objArr14[0], null);
                    }
                    ((Field) objE7).set(null, lValueOf);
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
            Object objE8 = e.e(-981902672);
            if (objE8 == null) {
                int iIndexOf2 = 1216 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
                int iIndexOf3 = 19 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0);
                char cBlue = (char) Color.blue(0);
                byte b13 = (byte) 0;
                i2 = 2;
                i3 = 8;
                Object[] objArr15 = new Object[1];
                l(b13, b13, (byte) $$a.length, objArr15);
                objE8 = e.a(iIndexOf2, iIndexOf3, cBlue, 1662870441, false, (String) objArr15[0], null);
            } else {
                i2 = 2;
                i3 = 8;
            }
            Object[] objArr16 = (Object[]) ((Field) objE8).get(null);
            objArr = new Object[10];
            objArr[4] = new int[]{i};
            objArr[i3] = new int[]{i};
            objArr[9] = new int[1];
            int i12 = ((int[]) objArr16[4])[0];
            int i13 = ((int[]) objArr16[i3])[0];
            String str3 = (String) objArr16[5];
            String str4 = (String) objArr16[3];
            String str5 = (String) objArr16[7];
            String str6 = (String) objArr16[1];
            String str7 = (String) objArr16[0];
            String str8 = (String) objArr16[6];
            String str9 = (String) objArr16[i2];
            objArr[5] = str3;
            objArr[3] = str4;
            objArr[7] = str5;
            objArr[1] = str6;
            objArr[0] = str7;
            objArr[6] = str8;
            objArr[i2] = str9;
            int iUptimeMillis = (int) SystemClock.uptimeMillis();
            int i14 = ~((-316020006) | iUptimeMillis);
            int i15 = (-1653052958) + ((314836000 | i14) * (-280)) + ((i14 | (~((-672349022) | iUptimeMillis))) * 140);
            int i16 = ~((-1184006) | iUptimeMillis);
            int i17 = ~iUptimeMillis;
            int i18 = i15 + (((~(i17 | (-671165017))) | i16 | (~((-314836001) | i17))) * 140) + 1820393686;
            int i19 = (i18 << 13) ^ i18;
            int i20 = i19 ^ (i19 >>> 17);
            ((int[]) objArr[9])[0] = i20 ^ (i20 << 5);
            i11 = 3;
            i10 = 4;
        }
        int i21 = ((int[]) objArr[i3])[0];
        int i22 = ((int[]) objArr[i10])[0];
        if (i22 != i21) {
            ArrayList arrayList = new ArrayList();
            arrayList.add((String) objArr[5]);
            arrayList.add((String) objArr[3]);
            arrayList.add((String) objArr[7]);
            arrayList.add((String) objArr[1]);
            arrayList.add((String) objArr[0]);
            arrayList.add((String) objArr[6]);
            arrayList.add((String) objArr[2]);
            throw new RuntimeException(String.valueOf(i22));
        }
        Object[] objArr17 = new Object[10];
        objArr17[i10] = new int[]{i};
        objArr17[i3] = new int[]{i};
        objArr17[9] = new int[1];
        int i23 = ((int[]) objArr[9])[0];
        int i24 = ((int[]) objArr[i10])[0];
        int i25 = ((int[]) objArr[i3])[0];
        String str10 = (String) objArr[5];
        String str11 = (String) objArr[i11];
        String str12 = (String) objArr[7];
        String str13 = (String) objArr[1];
        String str14 = (String) objArr[0];
        String str15 = (String) objArr[6];
        String str16 = (String) objArr[i2];
        objArr17[5] = str10;
        objArr17[i11] = str11;
        objArr17[7] = str12;
        objArr17[1] = str13;
        objArr17[0] = str14;
        objArr17[6] = str15;
        objArr17[i2] = str16;
        int iNextInt = new Random().nextInt();
        int i26 = ~iNextInt;
        int i27 = i23 + 1925805449 + (((~((-17469956) | i26)) | (~((-806366249) | iNextInt)) | (~((-147062869) | iNextInt))) * 765) + (((~((-823836204) | i26)) | 17469955) * 1530) + (((~(iNextInt | (-823836204))) | (~(i26 | (-147062869)))) * 765);
        int i28 = (i27 << 13) ^ i27;
        int i29 = i28 ^ (i28 >>> 17);
        ((int[]) objArr17[9])[0] = i29 ^ (i29 << 5);
        Object objE9 = e.e(1248209080);
        if (objE9 == null) {
            int iArgb2 = Color.argb(0, 0, 0, 0) + 1105;
            int packedPositionGroup = 18 - ExpandableListView.getPackedPositionGroup(0L);
            char c3 = (char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 3185);
            byte b14 = (byte) 0;
            byte b15 = b14;
            Object[] objArr18 = new Object[1];
            l(b14, b15, (byte) (b15 | 8), objArr18);
            objE9 = e.a(iArgb2, packedPositionGroup, c3, -335408735, false, (String) objArr18[0], null);
        }
        long j3 = ((Field) objE9).getLong(null);
        if (j3 == -1 || j3 + 1873 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            Object[] objArr19 = new Object[1];
            k(null, (ViewConfiguration.getMaximumFlingVelocity() >> 16) + SignalFilter.MAX_RSSI, null, "\u0083\u0081\u008c\u0084\u0097\u0096\u008a\u008b\u0086\u0095\u0086\u008b\u0090\u0094\u0087\u0092\u0092\u0081\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081", objArr19);
            Class<?> cls2 = Class.forName(((String) objArr19[0]).intern());
            Object[] objArr20 = new Object[1];
            k(null, 127 - (ViewConfiguration.getLongPressTimeout() >> 16), null, "\u0082\u0085\u0086\u008b\u0081\u0090\u0086\u008f\u0092\u0092\u0094\u008b\u0082\u008c\u0084\u0084\u0098\u0090", objArr20);
            Context applicationContext = (Context) cls2.getMethod(((String) objArr20[0]).intern(), null).invoke(null, null);
            if (applicationContext != null) {
                applicationContext = ((applicationContext instanceof ContextWrapper) && ((ContextWrapper) applicationContext).getBaseContext() == null) ? null : applicationContext.getApplicationContext();
            }
            int length2 = str != null ? str.length() : 0;
            try {
                Object[] objArr21 = new Object[4];
                objArr21[i11] = 1720718253;
                objArr21[i2] = 0;
                objArr21[1] = Integer.valueOf(length2);
                objArr21[0] = applicationContext;
                byte[] bArr = $$d;
                Object[] objArr22 = new Object[1];
                p((byte) 39, bArr[22], (short) 181, objArr22);
                Class<?> cls3 = Class.forName((String) objArr22[0]);
                byte b16 = bArr[556];
                byte b17 = b16;
                Object[] objArr23 = new Object[1];
                p(b16, b17, (short) (b17 | 220), objArr23);
                String str17 = (String) objArr23[0];
                Object[] objArr24 = new Object[1];
                q(new int[]{0, 23, 0, i3}, true, "\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000", objArr24);
                Class<?> cls4 = Class.forName((String) objArr24[0]);
                Class cls5 = Integer.TYPE;
                objArr2 = (Object[]) cls3.getMethod(str17, cls4, cls5, cls5, cls5).invoke(null, objArr21);
                if (applicationContext != null) {
                    Object objE10 = e.e(1250979643);
                    if (objE10 == null) {
                        int mirror = AndroidCharacter.getMirror(c2) + 1057;
                        int edgeSlop = 18 - (ViewConfiguration.getEdgeSlop() >> 16);
                        char keyRepeatDelay = (char) ((ViewConfiguration.getKeyRepeatDelay() >> 16) + 3186);
                        byte b18 = (byte) 0;
                        byte b19 = b18;
                        Object[] objArr25 = new Object[1];
                        l(b18, b19, (byte) (b19 + 5), objArr25);
                        objE10 = e.a(mirror, edgeSlop, keyRepeatDelay, -319531486, false, (String) objArr25[0], null);
                    }
                    ((Field) objE10).set(null, objArr2);
                    try {
                        Long lValueOf2 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        Object objE11 = e.e(1248209080);
                        if (objE11 == null) {
                            int scrollBarSize = (ViewConfiguration.getScrollBarSize() >> 8) + 1105;
                            int i30 = 18 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                            char cLastIndexOf = (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, c2) + 3187);
                            byte b20 = (byte) 0;
                            byte b21 = b20;
                            Object[] objArr26 = new Object[1];
                            l(b20, b21, (byte) (b21 | 8), objArr26);
                            objE11 = e.a(scrollBarSize, i30, cLastIndexOf, -335408735, false, (String) objArr26[0], null);
                        }
                        ((Field) objE11).set(null, lValueOf2);
                    } catch (Exception unused2) {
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
            Object objE12 = e.e(1250979643);
            if (objE12 == null) {
                int iMakeMeasureSpec = 1105 - View.MeasureSpec.makeMeasureSpec(0, 0);
                int iBlue = Color.blue(0) + 18;
                char gidForName = (char) (3185 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING));
                byte b22 = (byte) 0;
                byte b23 = b22;
                Object[] objArr27 = new Object[1];
                l(b22, b23, (byte) (b23 + 5), objArr27);
                objE12 = e.a(iMakeMeasureSpec, iBlue, gidForName, -319531486, false, (String) objArr27[0], null);
            }
            Object[] objArr28 = (Object[]) ((Field) objE12).get(null);
            objArr2 = new Object[i10];
            objArr2[0] = new int[]{i};
            objArr2[1] = new int[]{i};
            objArr2[i11] = new int[1];
            int i31 = ((int[]) objArr28[0])[0];
            int i32 = ((int[]) objArr28[1])[0];
            objArr2[i2] = (String) objArr28[i2];
            int iIdentityHashCode = System.identityHashCode(this);
            int i33 = ~((-249758509) | iIdentityHashCode);
            int i34 = ~iIdentityHashCode;
            int i35 = 596572740 + ((i33 | (~(477954936 | i34))) * (-1808)) + (((~((-207684393) | iIdentityHashCode)) | (~(i34 | 520029052))) * 904) + (((~(iIdentityHashCode | (-477954937))) | 42074116 | (~(249758508 | i34))) * 904) + 1720718253;
            int i36 = (i35 << 13) ^ i35;
            int i37 = i36 ^ (i36 >>> 17);
            ((int[]) objArr2[i11])[0] = i37 ^ (i37 << 5);
        }
        int i38 = ((int[]) objArr2[1])[0];
        int i39 = ((int[]) objArr2[0])[0];
        if (i39 == i38) {
            objArr3 = new Object[4];
            objArr3[0] = new int[]{i};
            objArr3[1] = new int[]{i};
            objArr3[i11] = new int[1];
            int i40 = ((int[]) objArr2[i11])[0];
            int i41 = ((int[]) objArr2[0])[0];
            int i42 = ((int[]) objArr2[1])[0];
            objArr3[i2] = (String) objArr2[i2];
            int iIdentityHashCode2 = System.identityHashCode(this);
            int i43 = (-1517801756) + (((~(296549718 | iIdentityHashCode2)) | 431163726) * 672);
            int i44 = ~iIdentityHashCode2;
            int i45 = i40 + i43 + (((~(iIdentityHashCode2 | 431163726)) | (~((-296549719) | i44))) * (-672)) + (((~((-431163727) | i44)) | 135462920) * 672);
            int i46 = (i45 << 13) ^ i45;
            int i47 = i46 ^ (i46 >>> 17);
            ((int[]) objArr3[i11])[0] = i47 ^ (i47 << 5);
        } else {
            Toast.makeText((Context) null, i39 / (((i39 - 1) * i39) % 2), 0).show();
            objArr3 = new Object[4];
            objArr3[0] = new int[]{i};
            objArr3[1] = new int[]{i};
            objArr3[i11] = new int[1];
            int i48 = ((int[]) objArr2[i11])[0];
            int i49 = ((int[]) objArr2[0])[0];
            int i50 = ((int[]) objArr2[1])[0];
            objArr3[i2] = (String) objArr2[i2];
            int iIdentityHashCode3 = System.identityHashCode(this);
            int i51 = i48 + (-1823402588) + (((~((-113650205) | iIdentityHashCode3)) | 75499528) * 576) + (((~((~iIdentityHashCode3) | (-38150677))) | 538563712) * 576) + 538055168;
            int i52 = (i51 << 13) ^ i51;
            int i53 = i52 ^ (i52 >>> 17);
            ((int[]) objArr3[i11])[0] = i53 ^ (i53 << 5);
        }
        Object objE13 = e.e(1250056122);
        if (objE13 == null) {
            int iIndexOf4 = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 1106;
            int trimmedLength = 18 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING);
            char mirror2 = (char) (3234 - AndroidCharacter.getMirror('0'));
            byte b24 = (byte) 0;
            byte b25 = b24;
            Object[] objArr29 = new Object[1];
            l(b24, b25, (byte) (b25 | 6), objArr29);
            objE13 = e.a(iIndexOf4, trimmedLength, mirror2, -320442717, false, (String) objArr29[0], null);
        }
        long j4 = ((Field) objE13).getLong(null);
        if (j4 == -1 || j4 + 1882 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            int length3 = str != null ? str.length() : 0;
            Object[] objArr30 = new Object[i2];
            objArr30[1] = -1575851517;
            objArr30[0] = Integer.valueOf(length3);
            byte[] bArr2 = $$d;
            Object[] objArr31 = new Object[1];
            p((byte) (-bArr2[25]), bArr2[22], (short) 220, objArr31);
            Class<?> cls6 = Class.forName((String) objArr31[0]);
            Object[] objArr32 = new Object[1];
            p(bArr2[556], bArr2[24], (short) 118, objArr32);
            String str18 = (String) objArr32[0];
            Class cls7 = Integer.TYPE;
            objArr4 = (Object[]) cls6.getMethod(str18, cls7, cls7).invoke(null, objArr30);
            Object objE14 = e.e(1255597248);
            if (objE14 == null) {
                int i54 = 1105 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
                int threadPriority = ((Process.getThreadPriority(0) + 20) >> 6) + 18;
                char cAxisFromString = (char) (MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 3187);
                byte b26 = (byte) 0;
                byte b27 = b26;
                Object[] objArr33 = new Object[1];
                l(b26, b27, b27, objArr33);
                objE14 = e.a(i54, threadPriority, cAxisFromString, -323822119, false, (String) objArr33[0], null);
            }
            ((Field) objE14).set(null, objArr4);
            try {
                Long lValueOf3 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                Object objE15 = e.e(1250056122);
                if (objE15 == null) {
                    int absoluteGravity = 1105 - Gravity.getAbsoluteGravity(0, 0);
                    int iNormalizeMetaState = 18 - KeyEvent.normalizeMetaState(0);
                    char c4 = (char) ((ExpandableListView.getPackedPositionForChild(0, 0) > r8 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == r8 ? 0 : -1)) + 3187);
                    byte b28 = (byte) 0;
                    byte b29 = b28;
                    i4 = 0;
                    Object[] objArr34 = new Object[1];
                    l(b28, b29, (byte) (b29 | 6), objArr34);
                    objE15 = e.a(absoluteGravity, iNormalizeMetaState, c4, -320442717, false, (String) objArr34[0], null);
                } else {
                    i4 = 0;
                }
                ((Field) objE15).set(null, lValueOf3);
            } catch (Exception unused3) {
                throw new RuntimeException();
            }
        } else {
            n = (f + 79) % 128;
            Object objE16 = e.e(1255597248);
            if (objE16 == null) {
                int i55 = 1105 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                int packedPositionChild = ExpandableListView.getPackedPositionChild(r8) + 19;
                char cBlue2 = (char) (3186 - Color.blue(0));
                byte b30 = (byte) 0;
                byte b31 = b30;
                Object[] objArr35 = new Object[1];
                l(b30, b31, b31, objArr35);
                objE16 = e.a(i55, packedPositionChild, cBlue2, -323822119, false, (String) objArr35[0], null);
            }
            Object[] objArr36 = (Object[]) ((Field) objE16).get(null);
            objArr4 = new Object[4];
            objArr4[0] = new int[]{i};
            objArr4[1] = new int[]{i};
            objArr4[i11] = new int[1];
            int i56 = ((int[]) objArr36[0])[0];
            int i57 = ((int[]) objArr36[1])[0];
            objArr4[i2] = (String) objArr36[i2];
            int iIdentityHashCode4 = System.identityHashCode(this);
            int i58 = (((((~((-322961843) | iIdentityHashCode4)) | 190842176) * 398) - 322003224) + (((~((~iIdentityHashCode4) | (-322961843))) | 190842176) * 398)) - 1575851517;
            int i59 = (i58 << 13) ^ i58;
            int i60 = i59 ^ (i59 >>> 17);
            ((int[]) objArr4[i11])[0] = i60 ^ (i60 << 5);
            i4 = 0;
        }
        int i61 = ((int[]) objArr4[1])[i4];
        int i62 = ((int[]) objArr4[i4])[i4];
        if (i62 != i61) {
            new ArrayList().add((String) objArr4[2]);
            throw new RuntimeException(String.valueOf(i62));
        }
        f = (n + 5) % 128;
        Object[] objArr37 = new Object[4];
        int[] iArr = new int[1];
        objArr37[i4] = iArr;
        int[] iArr2 = new int[1];
        objArr37[1] = iArr2;
        objArr37[i11] = new int[1];
        int i63 = ((int[]) objArr4[i11])[i4];
        int i64 = ((int[]) objArr4[i4])[i4];
        int i65 = ((int[]) objArr4[1])[i4];
        String str19 = (String) objArr4[2];
        iArr[i4] = i64;
        iArr2[i4] = i65;
        objArr37[2] = str19;
        int i66 = ~((int) Process.getStartElapsedRealtime());
        int i67 = i63 + ((((-760393924) + (((~((-593228975) | i66)) | (-134484471)) * (-933))) + (((~(i66 | (-134484471))) | 134480208) * 933)) - 347834971);
        int i68 = (i67 << 13) ^ i67;
        int i69 = i68 ^ (i68 >>> 17);
        ((int[]) objArr37[i11])[i4] = i69 ^ (i69 << 5);
        int i70 = f + 115;
        n = i70 % 128;
        if (i70 % 2 == 0) {
            Object objE17 = e.e(1249132601);
            if (objE17 == null) {
                int i71 = i4;
                int iMakeMeasureSpec2 = 1105 - View.MeasureSpec.makeMeasureSpec(i71, i71);
                int i72 = 17 - (ExpandableListView.getPackedPositionForChild(i71, i71) > r8 ? 1 : (ExpandableListView.getPackedPositionForChild(i71, i71) == r8 ? 0 : -1));
                char pressedStateDuration = (char) (3186 - (ViewConfiguration.getPressedStateDuration() >> 16));
                byte b32 = (byte) i71;
                byte b33 = b32;
                Object[] objArr38 = new Object[1];
                l(b32, b33, (byte) (b33 | 7), objArr38);
                objE17 = e.a(iMakeMeasureSpec2, i72, pressedStateDuration, -334464736, false, (String) objArr38[i71], null);
            }
            ((Field) objE17).getLong(null);
            throw null;
        }
        Object objE18 = e.e(1249132601);
        if (objE18 == null) {
            int iGreen = Color.green(0) + 1105;
            int touchSlop = (ViewConfiguration.getTouchSlop() >> 8) + 18;
            char cCombineMeasuredStates2 = (char) (3186 - View.combineMeasuredStates(0, 0));
            byte b34 = (byte) 0;
            byte b35 = b34;
            Object[] objArr39 = new Object[1];
            l(b34, b35, (byte) (b35 | 7), objArr39);
            objE18 = e.a(iGreen, touchSlop, cCombineMeasuredStates2, -334464736, false, (String) objArr39[0], null);
        }
        long j5 = ((Field) objE18).getLong(null);
        if (j5 == -1 || j5 + 2028 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            Object[] objArr40 = new Object[1];
            k(null, TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 128, null, "\u0083\u0081\u008c\u0084\u0097\u0096\u008a\u008b\u0086\u0095\u0086\u008b\u0090\u0094\u0087\u0092\u0092\u0081\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081", objArr40);
            Class<?> cls8 = Class.forName(((String) objArr40[0]).intern());
            Object[] objArr41 = new Object[1];
            k(null, TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 128, null, "\u0082\u0085\u0086\u008b\u0081\u0090\u0086\u008f\u0092\u0092\u0094\u008b\u0082\u008c\u0084\u0084\u0098\u0090", objArr41);
            Context applicationContext2 = (Context) cls8.getMethod(((String) objArr41[0]).intern(), null).invoke(null, null);
            if (applicationContext2 != null) {
                if ((applicationContext2 instanceof ContextWrapper) && ((ContextWrapper) applicationContext2).getBaseContext() == null) {
                    f = (n + 77) % 128;
                    applicationContext2 = null;
                } else {
                    applicationContext2 = applicationContext2.getApplicationContext();
                }
            }
            int length4 = str != null ? str.length() : 0;
            Object[] objArr42 = new Object[i11];
            objArr42[2] = 389028745;
            objArr42[1] = Integer.valueOf(length4);
            objArr42[0] = applicationContext2;
            byte[] bArr3 = $$d;
            Object[] objArr43 = new Object[1];
            p((byte) (bArr3[35] + 1), bArr3[22], (short) 245, objArr43);
            Class<?> cls9 = Class.forName((String) objArr43[0]);
            Object[] objArr44 = new Object[1];
            p(bArr3[556], bArr3[22], (short) 77, objArr44);
            String str20 = (String) objArr44[0];
            Object[] objArr45 = new Object[1];
            q(new int[]{0, 23, 0, 8}, true, "\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000", objArr45);
            Class<?> cls10 = Class.forName((String) objArr45[0]);
            Class cls11 = Integer.TYPE;
            objArr5 = (Object[]) cls9.getMethod(str20, cls10, cls11, cls11).invoke(null, objArr42);
            if (applicationContext2 != null) {
                Object objE19 = e.e(1251903164);
                if (objE19 == null) {
                    int iMyPid = (Process.myPid() >> 22) + 1105;
                    int offsetAfter = TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 18;
                    char cResolveSize = (char) (3186 - View.resolveSize(0, 0));
                    byte b36 = (byte) 0;
                    Object[] objArr46 = new Object[1];
                    l(b36, b36, (byte) $$a.length, objArr46);
                    objE19 = e.a(iMyPid, offsetAfter, cResolveSize, -319111259, false, (String) objArr46[0], null);
                }
                ((Field) objE19).set(null, objArr5);
                try {
                    Long lValueOf4 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    Object objE20 = e.e(1249132601);
                    if (objE20 == null) {
                        int modifierMetaStateMask3 = 1104 - ((byte) KeyEvent.getModifierMetaStateMask());
                        int i73 = (ViewConfiguration.getZoomControlsTimeout() > r8 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == r8 ? 0 : -1)) + 17;
                        char windowTouchSlop2 = (char) ((ViewConfiguration.getWindowTouchSlop() >> 8) + 3186);
                        byte b37 = (byte) 0;
                        byte b38 = b37;
                        Object[] objArr47 = new Object[1];
                        l(b37, b38, (byte) (b38 | 7), objArr47);
                        objE20 = e.a(modifierMetaStateMask3, i73, windowTouchSlop2, -334464736, false, (String) objArr47[0], null);
                    }
                    ((Field) objE20).set(null, lValueOf4);
                } catch (Exception unused4) {
                    throw new RuntimeException();
                }
            }
        } else {
            Object objE21 = e.e(1251903164);
            if (objE21 == null) {
                int threadPriority2 = ((Process.getThreadPriority(0) + 20) >> 6) + 1105;
                int iLastIndexOf = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 19;
                char jumpTapTimeout = (char) (3186 - (ViewConfiguration.getJumpTapTimeout() >> 16));
                byte b39 = (byte) 0;
                Object[] objArr48 = new Object[1];
                l(b39, b39, (byte) $$a.length, objArr48);
                objE21 = e.a(threadPriority2, iLastIndexOf, jumpTapTimeout, -319111259, false, (String) objArr48[0], null);
            }
            Object[] objArr49 = (Object[]) ((Field) objE21).get(null);
            objArr5 = new Object[4];
            objArr5[0] = new int[]{i};
            objArr5[1] = new int[]{i};
            objArr5[i11] = new int[1];
            int i74 = ((int[]) objArr49[0])[0];
            int i75 = ((int[]) objArr49[1])[0];
            objArr5[2] = (String) objArr49[2];
            int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
            int i76 = ~iFreeMemory;
            int i77 = 1327494302 + (((~((-421070358) | i76)) | (~(459212447 | iFreeMemory))) * (-831)) + ((~((-152569361) | iFreeMemory)) * (-1662)) + (((~(iFreeMemory | 421070357)) | (~(i76 | (-306643088))) | (~(306643087 | iFreeMemory))) * 831) + 389028745;
            int i78 = (i77 << 13) ^ i77;
            int i79 = i78 ^ (i78 >>> 17);
            ((int[]) objArr5[i11])[0] = i79 ^ (i79 << 5);
        }
        int i80 = ((int[]) objArr5[1])[0];
        int i81 = ((int[]) objArr5[0])[0];
        if (i81 == i80) {
            objArr6 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
            int i82 = ((int[]) objArr5[3])[0];
            int i83 = ((int[]) objArr5[0])[0];
            int i84 = ((int[]) objArr5[1])[0];
            String str21 = (String) objArr5[2];
            int iIdentityHashCode5 = System.identityHashCode(this);
            int i85 = ~iIdentityHashCode5;
            int i86 = i82 + 414967900 + (((~((-35651757) | i85)) | 763365201) * 220) + (((~(i85 | (-308961455))) | 1036674899) * (-440)) + ((iIdentityHashCode5 | (-35651757)) * 220);
            int i87 = (i86 << 13) ^ i86;
            int i88 = i87 ^ (i87 >>> 17);
            ((int[]) objArr6[3])[0] = i88 ^ (i88 << 5);
        } else {
            int[] iArr3 = new int[i81];
            int i89 = i81 - 1;
            iArr3[i89] = 1;
            Toast.makeText((Context) null, iArr3[((i81 * i89) % 2) - 1], 1).show();
            objArr6 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
            int i90 = ((int[]) objArr5[3])[0];
            int i91 = ((int[]) objArr5[0])[0];
            int i92 = ((int[]) objArr5[1])[0];
            String str22 = (String) objArr5[2];
            int iIdentityHashCode6 = System.identityHashCode(this);
            int i93 = i90 + (((~(iIdentityHashCode6 | (-73895558))) * 420) - 1822553208) + (((~((~iIdentityHashCode6) | (-73895558))) | 729813290) * 420);
            int i94 = (i93 << 13) ^ i93;
            int i95 = i94 ^ (i94 >>> 17);
            ((int[]) objArr6[3])[0] = i95 ^ (i95 << 5);
            f = (n + 95) % 128;
        }
        Object objE22 = e.e(-1809090998);
        if (objE22 == null) {
            int i96 = (SystemClock.elapsedRealtimeNanos() > r8 ? 1 : (SystemClock.elapsedRealtimeNanos() == r8 ? 0 : -1)) + 1292;
            int capsMode = TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 19;
            char cResolveSizeAndState = (char) View.resolveSizeAndState(0, 0, 0);
            byte b40 = (byte) 0;
            Object[] objArr50 = new Object[1];
            l(b40, b40, (byte) $$a.length, objArr50);
            objE22 = e.a(i96, capsMode, cResolveSizeAndState, 844058451, false, (String) objArr50[0], null);
        }
        long j10 = ((Field) objE22).getLong(null);
        if (j10 != -1) {
            int i97 = f + 89;
            n = i97 % 128;
            if (i97 % 2 != 0 ? j10 + 1882 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue() : (1882 ^ j10) < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, new Class[1]).invoke(null, new Object[1])).longValue()) {
                if (str != null) {
                    length = str.length();
                } else {
                    length = 0;
                }
                Object[] objArr51 = {Integer.valueOf(length), 1384975711};
                objE = e.e(1971195958);
                if (objE == null) {
                    int iCombineMeasuredStates = 1293 - View.combineMeasuredStates(0, 0);
                    int scrollBarFadeDuration = 19 - (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                    char keyRepeatDelay2 = (char) (ViewConfiguration.getKeyRepeatDelay() >> 16);
                    byte b41 = (byte) 0;
                    byte b42 = b41;
                    Object[] objArr52 = new Object[1];
                    l(b41, b42, (byte) (b42 | 7), objArr52);
                    String str23 = (String) objArr52[0];
                    Class cls12 = Integer.TYPE;
                    objE = e.a(iCombineMeasuredStates, scrollBarFadeDuration, keyRepeatDelay2, -753260241, false, str23, new Class[]{cls12, cls12});
                }
                Object[] objArr53 = (Object[]) ((Method) objE).invoke(null, objArr51);
                objE2 = e.e(-1812785082);
                if (objE2 == null) {
                    int iAlpha = 1293 - Color.alpha(0);
                    int i98 = (ViewConfiguration.getZoomControlsTimeout() > r8 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == r8 ? 0 : -1)) + 18;
                    char absoluteGravity2 = (char) Gravity.getAbsoluteGravity(0, 0);
                    byte b43 = (byte) 0;
                    byte b44 = b43;
                    Object[] objArr54 = new Object[1];
                    l(b43, b44, (byte) (b44 | 8), objArr54);
                    objE2 = e.a(iAlpha, i98, absoluteGravity2, 899096927, false, (String) objArr54[0], null);
                }
                ((Field) objE2).set(null, objArr53);
                try {
                    Long lValueOf5 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    objE3 = e.e(-1809090998);
                    if (objE3 == null) {
                        int fadingEdgeLength2 = 1293 - (ViewConfiguration.getFadingEdgeLength() >> 16);
                        int offsetAfter2 = 19 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0);
                        char maxKeyCode = (char) (KeyEvent.getMaxKeyCode() >> 16);
                        byte b45 = (byte) 0;
                        Object[] objArr55 = new Object[1];
                        l(b45, b45, (byte) $$a.length, objArr55);
                        objE3 = e.a(fadingEdgeLength2, offsetAfter2, maxKeyCode, 844058451, false, (String) objArr55[0], null);
                    }
                    ((Field) objE3).set(null, lValueOf5);
                    objArr7 = objArr53;
                } catch (Exception unused5) {
                    throw new RuntimeException();
                }
            } else {
                Object objE23 = e.e(-1812785082);
                if (objE23 == null) {
                    int keyRepeatTimeout = (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 1293;
                    int iLastIndexOf2 = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 20;
                    char cIndexOf3 = (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING);
                    byte b46 = (byte) 0;
                    byte b47 = b46;
                    Object[] objArr56 = new Object[1];
                    l(b46, b47, (byte) (b47 | 8), objArr56);
                    objE23 = e.a(keyRepeatTimeout, iLastIndexOf2, cIndexOf3, 899096927, false, (String) objArr56[0], null);
                }
                Object[] objArr57 = (Object[]) ((Field) objE23).get(null);
                objArr7 = new Object[]{new int[]{i}, new int[]{i}, new int[1]};
                int i99 = ((int[]) objArr57[0])[0];
                int i100 = ((int[]) objArr57[1])[0];
                int elapsedCpuTime = (int) Process.getElapsedCpuTime();
                int i101 = 730178204 + ((~((-151003969) | elapsedCpuTime)) * 623) + (((~elapsedCpuTime) | 268437520) * (-623)) + (((~(elapsedCpuTime | 350476446)) | (~((-233042895) | elapsedCpuTime)) | 151003968) * 623) + 1384975711;
                int i102 = (i101 << 13) ^ i101;
                int i103 = i102 ^ (i102 >>> 17);
                ((int[]) objArr7[2])[0] = i103 ^ (i103 << 5);
                n = (f + 77) % 128;
            }
        } else {
            if (str != null) {
                length = str.length();
            } else {
                length = 0;
            }
            Object[] objArr58 = {Integer.valueOf(length), 1384975711};
            objE = e.e(1971195958);
            if (objE == null) {
                int iCombineMeasuredStates2 = 1293 - View.combineMeasuredStates(0, 0);
                int scrollBarFadeDuration2 = 19 - (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                char keyRepeatDelay3 = (char) (ViewConfiguration.getKeyRepeatDelay() >> 16);
                byte b48 = (byte) 0;
                byte b49 = b48;
                Object[] objArr59 = new Object[1];
                l(b48, b49, (byte) (b49 | 7), objArr59);
                String str24 = (String) objArr59[0];
                Class cls13 = Integer.TYPE;
                objE = e.a(iCombineMeasuredStates2, scrollBarFadeDuration2, keyRepeatDelay3, -753260241, false, str24, new Class[]{cls13, cls13});
            }
            Object[] objArr510 = (Object[]) ((Method) objE).invoke(null, objArr58);
            objE2 = e.e(-1812785082);
            if (objE2 == null) {
                int iAlpha2 = 1293 - Color.alpha(0);
                int i910 = (ViewConfiguration.getZoomControlsTimeout() > r8 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == r8 ? 0 : -1)) + 18;
                char absoluteGravity3 = (char) Gravity.getAbsoluteGravity(0, 0);
                byte b410 = (byte) 0;
                byte b411 = b410;
                Object[] objArr511 = new Object[1];
                l(b410, b411, (byte) (b411 | 8), objArr511);
                objE2 = e.a(iAlpha2, i910, absoluteGravity3, 899096927, false, (String) objArr511[0], null);
            }
            ((Field) objE2).set(null, objArr510);
            Long lValueOf6 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
            objE3 = e.e(-1809090998);
            if (objE3 == null) {
                int fadingEdgeLength3 = 1293 - (ViewConfiguration.getFadingEdgeLength() >> 16);
                int offsetAfter3 = 19 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0);
                char maxKeyCode2 = (char) (KeyEvent.getMaxKeyCode() >> 16);
                byte b412 = (byte) 0;
                Object[] objArr512 = new Object[1];
                l(b412, b412, (byte) $$a.length, objArr512);
                objE3 = e.a(fadingEdgeLength3, offsetAfter3, maxKeyCode2, 844058451, false, (String) objArr512[0], null);
            }
            ((Field) objE3).set(null, lValueOf6);
            objArr7 = objArr510;
        }
        Object obj = objArr7[1];
        int i104 = ((int[]) obj)[0];
        Object obj2 = objArr7[0];
        if (((int[]) obj2)[0] != i104) {
            throw null;
        }
        Object[] objArr60 = {new int[1], new int[1], new int[1]};
        int i105 = ((int[]) objArr7[2])[0];
        int i106 = ((int[]) obj2)[0];
        int i107 = ((int[]) obj)[0];
        ((int[]) objArr60[0])[0] = i106;
        ((int[]) objArr60[1])[0] = i107;
        int iIdentityHashCode7 = System.identityHashCode(this);
        int i108 = (-1359557252) + ((~(iIdentityHashCode7 | 893727097)) * 216);
        int i109 = ~iIdentityHashCode7;
        int i110 = i105 + i108 + ((930968957 | i109) * (-216)) + (((~(i109 | 893727097)) | (-310207757)) * 216);
        int i111 = (i110 << 13) ^ i110;
        int i112 = i111 ^ (i111 >>> 17);
        ((int[]) objArr60[2])[0] = i112 ^ (i112 << 5);
        Object[] objArr61 = new Object[1];
        k(null, (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 126, null, "¦¤", objArr61);
        String strIntern3 = ((String) objArr61[0]).intern();
        Object[] objArr62 = new Object[1];
        k(null, TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 128, null, "\u0088\u0081\u0086\u008f\u0081", objArr62);
        String strConcat = strIntern3.concat(((String) objArr62[0]).intern());
        int i113 = ((int[]) objArr17[9])[0];
        int i114 = i113 * i113;
        int i115 = -(1660207152 * i113);
        int i116 = (i114 ^ i115) + ((i114 & i115) << 1);
        int i117 = -(i113 * 803308772);
        int i118 = (i116 ^ i117) + ((i117 & i116) << 1);
        int i119 = (i118 ^ (-1744506268)) + (((-1744506268) & i118) << 1);
        int i120 = i119 >> 21;
        int i121 = (((i120 | (-4095)) << 1) - (i120 ^ (-4095))) / RecyclerView.n.FLAG_MOVED;
        int i122 = (i121 ^ 1) + ((i121 & 1) << 1);
        int i123 = (i119 & i122) + (i122 | i119);
        int i124 = i119 >> 24;
        int i125 = ((i124 & (-511)) + (i124 | (-511))) / MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
        int i126 = -(((i125 & 1) + (i125 | 1)) ^ i123);
        int i127 = (i126 & 9) + (i126 | 9);
        int i128 = 2809584 / (((-((((i127 >> 21) - 4095) / RecyclerView.n.FLAG_MOVED) + 2)) & i127) * 716);
        int i129 = ((int[]) objArr3[3])[0];
        int i130 = i129 * i129;
        int i131 = -(1713071086 * i129);
        int i132 = (((i130 & i131) + (i130 | i131)) - (~(-(i129 * 307289700)))) - 1;
        int i133 = (i132 & 966236305) + (966236305 | i132);
        int i134 = (((i133 >> 25) - 255) / 128) + 1;
        int i135 = ((i133 | i134) << 1) - (i134 ^ i133);
        int i136 = i133 >> 23;
        int i137 = ((i136 ^ (-1023)) + ((i136 & (-1023)) << 1)) / 512;
        int i138 = -((((i137 | 1) << 1) - (i137 ^ 1)) ^ i135);
        int i139 = ((i138 | 3) << 1) - (i138 ^ 3);
        int i140 = i139 >> 29;
        int i141 = (((i140 | (-15)) << 1) - (i140 ^ (-15))) / 8;
        int i142 = i128 + (1797246 / (((-(((i141 ^ 1) + ((i141 & 1) << 1)) + 1)) & i139) * 939));
        int i143 = ((int[]) objArr37[3])[0];
        int i144 = i143 * i143;
        int i145 = -(1025550273 * i143);
        int i146 = (((i144 & i145) + (i144 | i145)) - (~(-(i143 * (-516371031))))) - 329022472;
        int i147 = i146 >> 23;
        int i148 = (((i147 | (-1023)) << 1) - (i147 ^ (-1023))) / 512;
        int i149 = ((i148 | 1) << 1) - (i148 ^ 1);
        int i150 = ((i146 | i149) << 1) - (i149 ^ i146);
        int i151 = ((i146 >> 22) - 2047) / 1024;
        int i152 = -(i150 ^ (((i151 | 1) << 1) - (i151 ^ 1)));
        int i153 = (i152 & 9) + (i152 | 9);
        int i154 = i153 >> 21;
        int i155 = (((i154 | (-4095)) << 1) - (i154 ^ (-4095))) / RecyclerView.n.FLAG_MOVED;
        int i156 = i142 + (324000 / (((-(((i155 & 1) + (i155 | 1)) + 1)) & i153) * 225));
        int i157 = ((int[]) objArr6[3])[0];
        int i158 = i157 * i157;
        int i159 = -(683584742 * i157);
        int i160 = (((i158 ^ i159) + ((i158 & i159) << 1)) - (~(-(i157 * 1895109048)))) - (-1052293728);
        int i161 = i160 >> 29;
        int i162 = ((i161 & (-15)) + (i161 | (-15))) / 8;
        int i163 = (i162 & 1) + (i162 | 1);
        int i164 = (i160 ^ i163) + ((i163 & i160) << 1);
        int i165 = i160 >> 16;
        int i166 = (((-131071) & i165) + (i165 | (-131071))) / 65536;
        int i167 = -(((i166 ^ 1) + ((i166 & 1) << 1)) ^ i164);
        int i168 = (i167 & 1) + (i167 | 1);
        int i169 = ((i168 >> 28) - 31) / 16;
        int i170 = (i169 & 1) + (i169 | 1);
        int i171 = i156 + (1025730 / (((-(((i170 | 1) << 1) - (i170 ^ 1))) & i168) * 1965));
        int i172 = ((int[]) objArr60[2])[0];
        int i173 = i172 * i172;
        int i174 = -(81095548 * i172);
        int i175 = ((i173 | i174) << 1) - (i173 ^ i174);
        int i176 = -(i172 * 774350132);
        int i177 = (i175 & i176) + (i176 | i175);
        int i178 = ((i177 | (-1354916288)) << 1) - ((-1354916288) ^ i177);
        int i179 = ((i178 >> 15) - 262143) / 131072;
        int i180 = (i178 - (~((i179 ^ 1) + ((i179 & 1) << 1)))) - 1;
        int i181 = i178 >> 26;
        int i182 = ((i181 & SignalFilter.MIN_RSSI) + (i181 | SignalFilter.MIN_RSSI)) / 64;
        int i183 = -(i180 ^ (((i182 | 1) << 1) - (i182 ^ 1)));
        int i184 = (i183 ^ 4) + ((i183 & 4) << 1);
        int i185 = i184 >> 27;
        int i186 = (((i185 | (-63)) << 1) - (i185 ^ (-63))) / 32;
        int i187 = (i186 ^ 1) + ((i186 & 1) << 1);
        Intrinsics.checkNotNullParameter(str, strConcat.substring(i171 + ((-869984) / (((-((i187 & 1) + (i187 | 1))) & i184) * 124))));
        try {
            try {
                KeyStore.Entry entry = this.c.getEntry(str, null);
                Intrinsics.checkNotNull(entry, ResidentOffersDataFactory.EMPTY_STRING);
                return new com.assaabloy.seos.c.a.e.c(EncryptionAlgorithm.AES_128, ((KeyStore.SecretKeyEntry) entry).getSecretKey());
            } catch (Exception unused6) {
                return null;
            }
        } catch (Exception unused7) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x08b4  */
    /* JADX WARN: Code duplicated, block: B:48:0x045c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x045e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0465  */
    /* JADX WARN: Code duplicated, block: B:54:0x0481 A[Catch: all -> 0x1312, TryCatch #2 {all -> 0x1312, blocks: (B:52:0x0467, B:54:0x0481, B:55:0x04bb, B:21:0x019b, B:23:0x01b7, B:25:0x01f3), top: B:209:0x019b }] */
    /* JADX WARN: Code duplicated, block: B:58:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:63:0x0527  */
    /* JADX WARN: Code duplicated, block: B:64:0x0562  */
    /* JADX WARN: Code duplicated, block: B:81:0x0777  */
    /* JADX WARN: Code duplicated, block: B:83:0x07b7  */
    /* JADX WARN: Code duplicated, block: B:89:0x07c7  */
    /* JADX WARN: Code duplicated, block: B:91:0x07cd  */
    /* JADX WARN: Code duplicated, block: B:92:0x07d2  */
    /* JADX WARN: Code duplicated, block: B:96:0x0852  */
    /* JADX WARN: Code duplicated, block: B:98:0x085b  */
    public final boolean b(@NotNull String str) throws Throwable {
        int i2;
        int i3;
        int i4;
        int length;
        Object[] objArr;
        int length2;
        Object objE;
        Object[] objArr2;
        Object objE2;
        Object objE3;
        int i5;
        Object[] objArr3;
        Context applicationContext;
        int length3;
        Object[] objArr4;
        Object objE4;
        Object objE5;
        Object[] objArr5;
        Object[] objArr6;
        int i10;
        Object[] objArr7;
        Object[] objArr8;
        int i11;
        Object[] objArr9 = new Object[1];
        k(null, 128 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), null, "\u0091\u0090\u0085\u008f\u008e\u008d\u008c\u008b\u0088\u008a\u0089\u0087\u0088\u0085\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081", objArr9);
        String strIntern = ((String) objArr9[0]).intern();
        Object[] objArr10 = new Object[1];
        k(null, 127 - Color.argb(0, 0, 0, 0), null, "\u008c\u008d\u0086\u008b\u008f\u0081\u008c\u0093\u0083\u008c\u0088\u0092\u0081\u008f\u008c", objArr10);
        String strIntern2 = ((String) objArr10[0]).intern();
        Object objE6 = e.e(-985596756);
        if (objE6 == null) {
            int doubleTapTimeout = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 1217;
            int scrollBarFadeDuration = (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 19;
            char maxKeyCode = (char) (KeyEvent.getMaxKeyCode() >> 16);
            byte b2 = (byte) 0;
            byte b3 = b2;
            Object[] objArr11 = new Object[1];
            l(b2, b3, (byte) (b3 | 8), objArr11);
            objE6 = e.a(doubleTapTimeout, scrollBarFadeDuration, maxKeyCode, 1663354293, false, (String) objArr11[0], null);
        }
        long j2 = ((Field) objE6).getLong(null);
        int i12 = 3;
        if (j2 == -1 || j2 + 2048 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            i2 = 8;
            i3 = 4;
            i4 = 2;
            if (str != null) {
                int i13 = n + 101;
                f = i13 % 128;
                if (i13 % 2 != 0) {
                    throw null;
                }
                length = str.length();
            } else {
                length = 0;
            }
            try {
                Object[] objArr12 = {Integer.valueOf(length), 0, -488147953};
                Object objE7 = e.e(249143945);
                if (objE7 == null) {
                    int size = View.MeasureSpec.getSize(0) + 1217;
                    int jumpTapTimeout = 19 - (ViewConfiguration.getJumpTapTimeout() >> 16);
                    char cLastIndexOf = (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 1);
                    byte b4 = (byte) 0;
                    byte b5 = b4;
                    Object[] objArr13 = new Object[1];
                    l(b4, b5, (byte) (b5 | 7), objArr13);
                    String str2 = (String) objArr13[0];
                    Class cls = Integer.TYPE;
                    objE7 = e.a(size, jumpTapTimeout, cLastIndexOf, -1463968880, false, str2, new Class[]{cls, cls, cls});
                }
                objArr = (Object[]) ((Method) objE7).invoke(null, objArr12);
                Object objE8 = e.e(-981902672);
                if (objE8 == null) {
                    int i14 = (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 1216;
                    int maximumDrawingCacheSize = (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 19;
                    char cAxisFromString = (char) (MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 1);
                    byte b10 = (byte) 0;
                    Object[] objArr14 = new Object[1];
                    l(b10, b10, (byte) $$a.length, objArr14);
                    objE8 = e.a(i14, maximumDrawingCacheSize, cAxisFromString, 1662870441, false, (String) objArr14[0], null);
                }
                ((Field) objE8).set(null, objArr);
                try {
                    Long lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    Object objE9 = e.e(-985596756);
                    if (objE9 == null) {
                        int iLastIndexOf = 1216 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0');
                        int longPressTimeout = 19 - (ViewConfiguration.getLongPressTimeout() >> 16);
                        char c2 = (char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 1);
                        byte b11 = (byte) 0;
                        byte b12 = b11;
                        Object[] objArr15 = new Object[1];
                        l(b11, b12, (byte) (b12 | 8), objArr15);
                        objE9 = e.a(iLastIndexOf, longPressTimeout, c2, 1663354293, false, (String) objArr15[0], null);
                    }
                    ((Field) objE9).set(null, lValueOf);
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
            Object objE10 = e.e(-981902672);
            if (objE10 == null) {
                int i15 = (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 1216;
                int iIndexOf = 18 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0');
                char minimumFlingVelocity = (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16);
                byte b13 = (byte) 0;
                i2 = 8;
                i3 = 4;
                i4 = 2;
                Object[] objArr16 = new Object[1];
                l(b13, b13, (byte) $$a.length, objArr16);
                objE10 = e.a(i15, iIndexOf, minimumFlingVelocity, 1662870441, false, (String) objArr16[0], null);
            } else {
                i2 = 8;
                i3 = 4;
                i4 = 2;
            }
            Object[] objArr17 = (Object[]) ((Field) objE10).get(null);
            objArr = new Object[10];
            objArr[i3] = new int[]{i};
            objArr[i2] = new int[]{i};
            objArr[9] = new int[1];
            int i16 = ((int[]) objArr17[i3])[0];
            int i17 = ((int[]) objArr17[i2])[0];
            String str3 = (String) objArr17[5];
            String str4 = (String) objArr17[3];
            String str5 = (String) objArr17[7];
            String str6 = (String) objArr17[1];
            String str7 = (String) objArr17[0];
            String str8 = (String) objArr17[6];
            String str9 = (String) objArr17[i4];
            objArr[5] = str3;
            objArr[3] = str4;
            objArr[7] = str5;
            objArr[1] = str6;
            objArr[0] = str7;
            objArr[6] = str8;
            objArr[i4] = str9;
            int elapsedCpuTime = (int) Process.getElapsedCpuTime();
            int i18 = ((1364126790 + (((-50987141) | (~elapsedCpuTime)) * (-490))) + (((~(elapsedCpuTime | (-927680437))) | 876693296) * 490)) - 160786471;
            int i19 = (i18 << 13) ^ i18;
            int i20 = i19 ^ (i19 >>> 17);
            ((int[]) objArr[9])[0] = i20 ^ (i20 << 5);
            i12 = 3;
        }
        int i21 = ((int[]) objArr[i2])[0];
        int i22 = ((int[]) objArr[i3])[0];
        if (i22 != i21) {
            ArrayList arrayList = new ArrayList();
            arrayList.add((String) objArr[5]);
            arrayList.add((String) objArr[3]);
            arrayList.add((String) objArr[7]);
            arrayList.add((String) objArr[1]);
            arrayList.add((String) objArr[0]);
            arrayList.add((String) objArr[6]);
            arrayList.add((String) objArr[2]);
            throw new RuntimeException(String.valueOf(i22));
        }
        Object[] objArr18 = new Object[10];
        objArr18[i3] = new int[]{i};
        objArr18[i2] = new int[]{i};
        objArr18[9] = new int[1];
        int i23 = ((int[]) objArr[9])[0];
        int i24 = ((int[]) objArr[i3])[0];
        int i25 = ((int[]) objArr[i2])[0];
        String str10 = (String) objArr[5];
        String str11 = (String) objArr[i12];
        String str12 = (String) objArr[7];
        String str13 = (String) objArr[1];
        String str14 = (String) objArr[0];
        String str15 = (String) objArr[6];
        String str16 = (String) objArr[i4];
        objArr18[5] = str10;
        objArr18[i12] = str11;
        objArr18[7] = str12;
        objArr18[1] = str13;
        objArr18[0] = str14;
        objArr18[6] = str15;
        objArr18[i4] = str16;
        int i26 = (int) Runtime.getRuntime().totalMemory();
        int i27 = ~i26;
        int i28 = i23 + (-1779665060) + (((~((-791899038) | i27)) | 196469989) * (-90)) + (((~((-791899038) | i26)) | (-800583678)) * (-45)) + (((~(i26 | (-196469990))) | (-791899038) | (~(i27 | 196469989))) * 45);
        int i29 = (i28 << 13) ^ i28;
        int i30 = i29 ^ (i29 >>> 17);
        ((int[]) objArr18[9])[0] = i30 ^ (i30 << 5);
        n = (f + 101) % 128;
        Object objE11 = e.e(-1809090998);
        if (objE11 == null) {
            int touchSlop = (ViewConfiguration.getTouchSlop() >> 8) + 1293;
            int iIndexOf2 = 19 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING);
            char defaultSize = (char) View.getDefaultSize(0, 0);
            byte b14 = (byte) 0;
            Object[] objArr19 = new Object[1];
            l(b14, b14, (byte) $$a.length, objArr19);
            objE11 = e.a(touchSlop, iIndexOf2, defaultSize, 844058451, false, (String) objArr19[0], null);
        }
        long j3 = ((Field) objE11).getLong(null);
        if (j3 != -1) {
            f = (n + 55) % 128;
            if (j3 + 1938 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                n = (f + 51) % 128;
                Object objE12 = e.e(-1812785082);
                if (objE12 == null) {
                    int i31 = (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 1292;
                    int iResolveSize = View.resolveSize(0, 0) + 19;
                    char cLastIndexOf2 = (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 1);
                    byte b15 = (byte) 0;
                    byte b16 = b15;
                    Object[] objArr20 = new Object[1];
                    l(b15, b16, (byte) (b16 | 8), objArr20);
                    objE12 = e.a(i31, iResolveSize, cLastIndexOf2, 899096927, false, (String) objArr20[0], null);
                }
                Object[] objArr21 = (Object[]) ((Field) objE12).get(null);
                objArr2 = new Object[i12];
                objArr2[0] = new int[]{i};
                objArr2[1] = new int[]{i};
                objArr2[i4] = new int[1];
                int i32 = ((int[]) objArr21[0])[0];
                int i33 = ((int[]) objArr21[1])[0];
                int elapsedCpuTime2 = (int) Process.getElapsedCpuTime();
                int i34 = ((373406341 + (((~(elapsedCpuTime2 | (-248472119))) | 831991459) * 191)) + (((~((~elapsedCpuTime2) | (-248472119))) | 8856098) * 191)) - 1257456985;
                int i35 = (i34 << 13) ^ i34;
                int i36 = i35 ^ (i35 >>> 17);
                ((int[]) objArr2[i4])[0] = i36 ^ (i36 << 5);
                i5 = 0;
            } else {
                if (str != null) {
                    length2 = str.length();
                } else {
                    length2 = 0;
                }
                Object[] objArr22 = new Object[i4];
                objArr22[1] = -1257456985;
                objArr22[0] = Integer.valueOf(length2);
                objE = e.e(1971195958);
                if (objE == null) {
                    int scrollBarSize = (ViewConfiguration.getScrollBarSize() >> 8) + 1293;
                    int iIndexOf3 = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 20;
                    char doubleTapTimeout2 = (char) (ViewConfiguration.getDoubleTapTimeout() >> 16);
                    byte b17 = (byte) 0;
                    byte b18 = b17;
                    Object[] objArr23 = new Object[1];
                    l(b17, b18, (byte) (b18 | 7), objArr23);
                    String str17 = (String) objArr23[0];
                    Class cls2 = Integer.TYPE;
                    objE = e.a(scrollBarSize, iIndexOf3, doubleTapTimeout2, -753260241, false, str17, new Class[]{cls2, cls2});
                }
                objArr2 = (Object[]) ((Method) objE).invoke(null, objArr22);
                objE2 = e.e(-1812785082);
                if (objE2 == null) {
                    int iResolveSizeAndState = View.resolveSizeAndState(0, 0, 0) + 1293;
                    int longPressTimeout2 = 19 - (ViewConfiguration.getLongPressTimeout() >> 16);
                    char c3 = (char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                    byte b19 = (byte) 0;
                    byte b20 = b19;
                    Object[] objArr24 = new Object[1];
                    l(b19, b20, (byte) (b20 | 8), objArr24);
                    objE2 = e.a(iResolveSizeAndState, longPressTimeout2, c3, 899096927, false, (String) objArr24[0], null);
                }
                ((Field) objE2).set(null, objArr2);
                try {
                    Long lValueOf2 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    objE3 = e.e(-1809090998);
                    if (objE3 == null) {
                        int i37 = (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 1292;
                        int i38 = (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 18;
                        char c4 = (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
                        byte b21 = (byte) 0;
                        i5 = 0;
                        Object[] objArr25 = new Object[1];
                        l(b21, b21, (byte) $$a.length, objArr25);
                        objE3 = e.a(i37, i38, c4, 844058451, false, (String) objArr25[0], null);
                    } else {
                        i5 = 0;
                    }
                    ((Field) objE3).set(null, lValueOf2);
                } catch (Exception unused2) {
                    throw new RuntimeException();
                }
            }
        } else {
            if (str != null) {
                length2 = str.length();
            } else {
                length2 = 0;
            }
            Object[] objArr26 = new Object[i4];
            objArr26[1] = -1257456985;
            objArr26[0] = Integer.valueOf(length2);
            objE = e.e(1971195958);
            if (objE == null) {
                int scrollBarSize2 = (ViewConfiguration.getScrollBarSize() >> 8) + 1293;
                int iIndexOf4 = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 20;
                char doubleTapTimeout3 = (char) (ViewConfiguration.getDoubleTapTimeout() >> 16);
                byte b110 = (byte) 0;
                byte b111 = b110;
                Object[] objArr27 = new Object[1];
                l(b110, b111, (byte) (b111 | 7), objArr27);
                String str18 = (String) objArr27[0];
                Class cls3 = Integer.TYPE;
                objE = e.a(scrollBarSize2, iIndexOf4, doubleTapTimeout3, -753260241, false, str18, new Class[]{cls3, cls3});
            }
            objArr2 = (Object[]) ((Method) objE).invoke(null, objArr26);
            objE2 = e.e(-1812785082);
            if (objE2 == null) {
                int iResolveSizeAndState2 = View.resolveSizeAndState(0, 0, 0) + 1293;
                int longPressTimeout3 = 19 - (ViewConfiguration.getLongPressTimeout() >> 16);
                char c5 = (char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                byte b112 = (byte) 0;
                byte b22 = b112;
                Object[] objArr28 = new Object[1];
                l(b112, b22, (byte) (b22 | 8), objArr28);
                objE2 = e.a(iResolveSizeAndState2, longPressTimeout3, c5, 899096927, false, (String) objArr28[0], null);
            }
            ((Field) objE2).set(null, objArr2);
            Long lValueOf3 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
            objE3 = e.e(-1809090998);
            if (objE3 == null) {
                int i39 = (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 1292;
                int i310 = (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 18;
                char c10 = (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
                byte b23 = (byte) 0;
                i5 = 0;
                Object[] objArr29 = new Object[1];
                l(b23, b23, (byte) $$a.length, objArr29);
                objE3 = e.a(i39, i310, c10, 844058451, false, (String) objArr29[0], null);
            } else {
                i5 = 0;
            }
            ((Field) objE3).set(null, lValueOf3);
        }
        int i40 = ((int[]) objArr2[1])[i5];
        int i41 = ((int[]) objArr2[i5])[i5];
        if (i41 == i40) {
            objArr3 = new Object[3];
            int[] iArr = new int[1];
            objArr3[i5] = iArr;
            int[] iArr2 = new int[1];
            objArr3[1] = iArr2;
            objArr3[2] = new int[1];
            int i42 = ((int[]) objArr2[2])[i5];
            int i43 = ((int[]) objArr2[i5])[i5];
            int i44 = ((int[]) objArr2[1])[i5];
            iArr[i5] = i43;
            iArr2[i5] = i44;
            int id = (int) Thread.currentThread().getId();
            int i45 = ~id;
            int i46 = i42 + 1737310340 + (((~((-465519506) | i45)) | (~((-117999836) | id))) * (-370)) + (((~(id | (-465519506))) | (~(i45 | (-117999836))) | (-532663260)) * (-370)) + 483089416;
            int i47 = (i46 << 13) ^ i46;
            int i48 = i47 ^ (i47 >>> 17);
            ((int[]) objArr3[2])[i5] = i48 ^ (i48 << 5);
        } else {
            int i49 = i5;
            Toast.makeText((Context) null, i41 / (((i41 - 1) * i41) % 2), i49).show();
            Object[] objArr30 = new Object[3];
            int[] iArr3 = new int[1];
            objArr30[i49] = iArr3;
            int[] iArr4 = new int[1];
            objArr30[1] = iArr4;
            objArr30[2] = new int[1];
            int i50 = ((int[]) objArr2[2])[i49];
            int i51 = ((int[]) objArr2[i49])[i49];
            int i52 = ((int[]) objArr2[1])[i49];
            iArr3[i49] = i51;
            iArr4[i49] = i52;
            int iIdentityHashCode = System.identityHashCode(this);
            int i53 = ~iIdentityHashCode;
            int i54 = i50 + (-1377458020) + (((~((-546417183) | i53)) | (~(582462046 | iIdentityHashCode))) * (-831)) + ((~((-545359889) | iIdentityHashCode)) * (-1662)) + (((~(iIdentityHashCode | 546417182)) | (~(i53 | (-37102159))) | (~(37102158 | iIdentityHashCode))) * 831);
            int i55 = (i54 << 13) ^ i54;
            int i56 = i55 ^ (i55 >>> 17);
            ((int[]) objArr30[2])[0] = i56 ^ (i56 << 5);
            objArr3 = objArr30;
        }
        Object objE13 = e.e(1248209080);
        if (objE13 == null) {
            int gidForName = 1104 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING);
            int pressedStateDuration = (ViewConfiguration.getPressedStateDuration() >> 16) + 18;
            char cResolveOpacity = (char) (3186 - Drawable.resolveOpacity(0, 0));
            byte b24 = (byte) 0;
            byte b25 = b24;
            Object[] objArr31 = new Object[1];
            l(b24, b25, (byte) (b25 | 8), objArr31);
            objE13 = e.a(gidForName, pressedStateDuration, cResolveOpacity, -335408735, false, (String) objArr31[0], null);
        }
        long j4 = ((Field) objE13).getLong(null);
        if (j4 != -1) {
            n = (f + 25) % 128;
            if (j4 + 1910 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                Object objE14 = e.e(1250979643);
                if (objE14 == null) {
                    int iArgb = Color.argb(0, 0, 0, 0) + 1105;
                    int iRed = Color.red(0) + 18;
                    char c11 = (char) (3187 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)));
                    byte b26 = (byte) 0;
                    byte b27 = b26;
                    Object[] objArr32 = new Object[1];
                    l(b26, b27, (byte) (b27 + 5), objArr32);
                    objE14 = e.a(iArgb, iRed, c11, -319531486, false, (String) objArr32[0], null);
                }
                Object[] objArr33 = (Object[]) ((Field) objE14).get(null);
                objArr4 = new Object[i3];
                objArr4[0] = new int[]{i};
                objArr4[1] = new int[]{i};
                objArr4[3] = new int[1];
                int i57 = ((int[]) objArr33[0])[0];
                int i58 = ((int[]) objArr33[1])[0];
                objArr4[2] = (String) objArr33[2];
                int iIdentityHashCode2 = System.identityHashCode(this);
                int i59 = (((((~(iIdentityHashCode2 | 910668950)) | (-182955506)) * 56) - 883128948) + (((~((~iIdentityHashCode2) | (-182955506))) | 910668950) * 56)) - 1806434094;
                int i60 = (i59 << 13) ^ i59;
                int i61 = i60 ^ (i60 >>> 17);
                ((int[]) objArr4[3])[0] = i61 ^ (i61 << 5);
            } else {
                Object[] objArr34 = new Object[1];
                k(null, 127 - (ViewConfiguration.getDoubleTapTimeout() >> 16), null, "\u0083\u0081\u008c\u0084\u0097\u0096\u008a\u008b\u0086\u0095\u0086\u008b\u0090\u0094\u0087\u0092\u0092\u0081\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081", objArr34);
                Class<?> cls4 = Class.forName(((String) objArr34[0]).intern());
                Object[] objArr35 = new Object[1];
                k(null, KeyEvent.normalizeMetaState(0) + SignalFilter.MAX_RSSI, null, "\u0082\u0085\u0086\u008b\u0081\u0090\u0086\u008f\u0092\u0092\u0094\u008b\u0082\u008c\u0084\u0084\u0098\u0090", objArr35);
                applicationContext = (Context) cls4.getMethod(((String) objArr35[0]).intern(), null).invoke(null, null);
                if (applicationContext != null) {
                    if ((applicationContext instanceof ContextWrapper) || ((ContextWrapper) applicationContext).getBaseContext() != null) {
                        applicationContext = applicationContext.getApplicationContext();
                    } else {
                        applicationContext = null;
                    }
                }
                if (str != null) {
                    length3 = str.length();
                } else {
                    length3 = 0;
                }
                n = (f + 69) % 128;
                try {
                    Object[] objArr36 = {applicationContext, Integer.valueOf(length3), 0, -1806434094};
                    Object[] objArr37 = new Object[1];
                    k(null, 127 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), null, "\u008b\u008c\u0088\u008a\u008c§\u008a\u0090\u0081\u0095\u0086\u0084\u009a\u0082\u0086\u0081\u008f\u009a\u0087\u0097\u008b\u0098\u0081\u0087\u0088\u0088\u008c\u0090\u0090\u0081\u0087\u0088\u0085\u008c\u0088\u0087\u008a\u0085\u008f\u0099\u0081\u0081\u0088\u0088\u0081\u0087\u008d\u0085\u0090", objArr37);
                    Class<?> cls5 = Class.forName(((String) objArr37[0]).intern());
                    byte[] bArr = $$d;
                    Object[] objArr38 = new Object[1];
                    p(bArr[556], (byte) (-bArr[5]), (short) 77, objArr38);
                    String str19 = (String) objArr38[0];
                    Object[] objArr39 = new Object[1];
                    q(new int[]{0, 23, 0, i2}, true, "\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000", objArr39);
                    Class<?> cls6 = Class.forName((String) objArr39[0]);
                    Class cls7 = Integer.TYPE;
                    objArr4 = (Object[]) cls5.getMethod(str19, cls6, cls7, cls7, cls7).invoke(null, objArr36);
                    if (applicationContext != null) {
                        objE4 = e.e(1250979643);
                        if (objE4 == null) {
                            int mode = 1105 - View.MeasureSpec.getMode(0);
                            int iKeyCodeFromString = KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 18;
                            char c12 = (char) ((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 3185);
                            byte b28 = (byte) 0;
                            byte b29 = b28;
                            Object[] objArr40 = new Object[1];
                            l(b28, b29, (byte) (b29 + 5), objArr40);
                            objE4 = e.a(mode, iKeyCodeFromString, c12, -319531486, false, (String) objArr40[0], null);
                        }
                        ((Field) objE4).set(null, objArr4);
                        try {
                            Long lValueOf4 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                            objE5 = e.e(1248209080);
                            if (objE5 == null) {
                                int packedPositionType = ExpandableListView.getPackedPositionType(0L) + 1105;
                                int deadChar = 18 - KeyEvent.getDeadChar(0, 0);
                                char cGreen = (char) (3186 - Color.green(0));
                                byte b30 = (byte) 0;
                                byte b31 = b30;
                                Object[] objArr41 = new Object[1];
                                l(b30, b31, (byte) (b31 | 8), objArr41);
                                objE5 = e.a(packedPositionType, deadChar, cGreen, -335408735, false, (String) objArr41[0], null);
                            }
                            ((Field) objE5).set(null, lValueOf4);
                            n = (f + 99) % 128;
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
            }
        } else {
            Object[] objArr310 = new Object[1];
            k(null, 127 - (ViewConfiguration.getDoubleTapTimeout() >> 16), null, "\u0083\u0081\u008c\u0084\u0097\u0096\u008a\u008b\u0086\u0095\u0086\u008b\u0090\u0094\u0087\u0092\u0092\u0081\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081", objArr310);
            Class<?> cls8 = Class.forName(((String) objArr310[0]).intern());
            Object[] objArr311 = new Object[1];
            k(null, KeyEvent.normalizeMetaState(0) + SignalFilter.MAX_RSSI, null, "\u0082\u0085\u0086\u008b\u0081\u0090\u0086\u008f\u0092\u0092\u0094\u008b\u0082\u008c\u0084\u0084\u0098\u0090", objArr311);
            applicationContext = (Context) cls8.getMethod(((String) objArr311[0]).intern(), null).invoke(null, null);
            if (applicationContext != null) {
                if (applicationContext instanceof ContextWrapper) {
                    applicationContext = applicationContext.getApplicationContext();
                } else {
                    applicationContext = applicationContext.getApplicationContext();
                }
            }
            if (str != null) {
                length3 = str.length();
            } else {
                length3 = 0;
            }
            n = (f + 69) % 128;
            Object[] objArr312 = {applicationContext, Integer.valueOf(length3), 0, -1806434094};
            Object[] objArr313 = new Object[1];
            k(null, 127 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), null, "\u008b\u008c\u0088\u008a\u008c§\u008a\u0090\u0081\u0095\u0086\u0084\u009a\u0082\u0086\u0081\u008f\u009a\u0087\u0097\u008b\u0098\u0081\u0087\u0088\u0088\u008c\u0090\u0090\u0081\u0087\u0088\u0085\u008c\u0088\u0087\u008a\u0085\u008f\u0099\u0081\u0081\u0088\u0088\u0081\u0087\u008d\u0085\u0090", objArr313);
            Class<?> cls9 = Class.forName(((String) objArr313[0]).intern());
            byte[] bArr2 = $$d;
            Object[] objArr314 = new Object[1];
            p(bArr2[556], (byte) (-bArr2[5]), (short) 77, objArr314);
            String str110 = (String) objArr314[0];
            Object[] objArr315 = new Object[1];
            q(new int[]{0, 23, 0, i2}, true, "\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000", objArr315);
            Class<?> cls10 = Class.forName((String) objArr315[0]);
            Class cls11 = Integer.TYPE;
            objArr4 = (Object[]) cls9.getMethod(str110, cls10, cls11, cls11, cls11).invoke(null, objArr312);
            if (applicationContext != null) {
                objE4 = e.e(1250979643);
                if (objE4 == null) {
                    int mode2 = 1105 - View.MeasureSpec.getMode(0);
                    int iKeyCodeFromString2 = KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 18;
                    char c13 = (char) ((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 3185);
                    byte b210 = (byte) 0;
                    byte b211 = b210;
                    Object[] objArr42 = new Object[1];
                    l(b210, b211, (byte) (b211 + 5), objArr42);
                    objE4 = e.a(mode2, iKeyCodeFromString2, c13, -319531486, false, (String) objArr42[0], null);
                }
                ((Field) objE4).set(null, objArr4);
                Long lValueOf5 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                objE5 = e.e(1248209080);
                if (objE5 == null) {
                    int packedPositionType2 = ExpandableListView.getPackedPositionType(0L) + 1105;
                    int deadChar2 = 18 - KeyEvent.getDeadChar(0, 0);
                    char cGreen2 = (char) (3186 - Color.green(0));
                    byte b32 = (byte) 0;
                    byte b33 = b32;
                    Object[] objArr43 = new Object[1];
                    l(b32, b33, (byte) (b33 | 8), objArr43);
                    objE5 = e.a(packedPositionType2, deadChar2, cGreen2, -335408735, false, (String) objArr43[0], null);
                }
                ((Field) objE5).set(null, lValueOf5);
                n = (f + 99) % 128;
            }
        }
        int i62 = ((int[]) objArr4[1])[0];
        int i63 = ((int[]) objArr4[0])[0];
        if (i63 != i62) {
            throw new RuntimeException(String.valueOf(i63));
        }
        n = (f + 27) % 128;
        Object[] objArr44 = {new int[]{i}, new int[]{i}, str, new int[1]};
        int i64 = ((int[]) objArr4[3])[0];
        int i65 = ((int[]) objArr4[0])[0];
        int i66 = ((int[]) objArr4[1])[0];
        String str20 = (String) objArr4[2];
        int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
        int i67 = ~startElapsedRealtime;
        int i68 = i64 + (-1244895128) + ((startElapsedRealtime | 877704600) * (-859)) + (((~(startElapsedRealtime | (-872419593))) | (~(877704600 | i67))) * 859) + (((~(149991155 | i67)) | (-1022410748)) * 859);
        int i69 = (i68 << 13) ^ i68;
        int i70 = i69 ^ (i69 >>> 17);
        ((int[]) objArr44[3])[0] = i70 ^ (i70 << 5);
        Object objE15 = e.e(1250056122);
        if (objE15 == null) {
            int iRed2 = Color.red(0) + 1105;
            int iMyPid = 18 - (Process.myPid() >> 22);
            char c14 = (char) (3187 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)));
            byte b34 = (byte) 0;
            byte b35 = b34;
            Object[] objArr45 = new Object[1];
            l(b34, b35, (byte) (b35 | 6), objArr45);
            objE15 = e.a(iRed2, iMyPid, c14, -320442717, false, (String) objArr45[0], null);
        }
        long j5 = ((Field) objE15).getLong(null);
        if (j5 == -1 || j5 + 1968 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            Object[] objArr46 = {Integer.valueOf(str != null ? str.length() : 0), -230171140};
            byte b36 = (byte) ($$e & 190);
            byte[] bArr3 = $$d;
            Object[] objArr47 = new Object[1];
            p(b36, bArr3[22], (short) 296, objArr47);
            Class<?> cls12 = Class.forName((String) objArr47[0]);
            Object[] objArr48 = new Object[1];
            p(bArr3[556], bArr3[22], (short) 77, objArr48);
            String str21 = (String) objArr48[0];
            Class cls13 = Integer.TYPE;
            objArr5 = (Object[]) cls12.getMethod(str21, cls13, cls13).invoke(null, objArr46);
            Object objE16 = e.e(1255597248);
            if (objE16 == null) {
                int tapTimeout = 1105 - (ViewConfiguration.getTapTimeout() >> 16);
                int i71 = 18 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1));
                char scrollBarFadeDuration2 = (char) ((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 3186);
                byte b37 = (byte) 0;
                byte b38 = b37;
                Object[] objArr49 = new Object[1];
                l(b37, b38, b38, objArr49);
                objE16 = e.a(tapTimeout, i71, scrollBarFadeDuration2, -323822119, false, (String) objArr49[0], null);
            }
            ((Field) objE16).set(null, objArr5);
            try {
                Long lValueOf6 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                Object objE17 = e.e(1250056122);
                if (objE17 == null) {
                    int absoluteGravity = 1105 - Gravity.getAbsoluteGravity(0, 0);
                    int edgeSlop = (ViewConfiguration.getEdgeSlop() >> 16) + 18;
                    char c15 = (char) (3186 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)));
                    byte b39 = (byte) 0;
                    byte b40 = b39;
                    Object[] objArr50 = new Object[1];
                    l(b39, b40, (byte) (b40 | 6), objArr50);
                    objE17 = e.a(absoluteGravity, edgeSlop, c15, -320442717, false, (String) objArr50[0], null);
                }
                ((Field) objE17).set(null, lValueOf6);
            } catch (Exception unused4) {
                throw new RuntimeException();
            }
        } else {
            Object objE18 = e.e(1255597248);
            if (objE18 == null) {
                int i72 = (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 1104;
                int i73 = (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 18;
                char cRgb = (char) ((-16774030) - Color.rgb(0, 0, 0));
                byte b41 = (byte) 0;
                byte b42 = b41;
                Object[] objArr51 = new Object[1];
                l(b41, b42, b42, objArr51);
                objE18 = e.a(i72, i73, cRgb, -323822119, false, (String) objArr51[0], null);
            }
            Object[] objArr52 = (Object[]) ((Field) objE18).get(null);
            objArr5 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
            int i74 = ((int[]) objArr52[0])[0];
            int i75 = ((int[]) objArr52[1])[0];
            String str22 = (String) objArr52[2];
            int startUptimeMillis = (int) Process.getStartUptimeMillis();
            int i76 = ~startUptimeMillis;
            int i77 = ((((-1285226076) + ((709079058 | i76) * (-192))) + (((~((-18632334) | i76)) | 2053) * (-384))) + (((~(startUptimeMillis | 727711391)) | ((~(i76 | (-18630281))) | (~((-2054) | startUptimeMillis)))) * 192)) - 230171140;
            int i78 = (i77 << 13) ^ i77;
            int i79 = i78 ^ (i78 >>> 17);
            ((int[]) objArr5[3])[0] = i79 ^ (i79 << 5);
        }
        int i80 = ((int[]) objArr5[1])[0];
        int i81 = ((int[]) objArr5[0])[0];
        if (i81 == i80) {
            objArr6 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
            int i82 = ((int[]) objArr5[3])[0];
            int i83 = ((int[]) objArr5[0])[0];
            int i84 = ((int[]) objArr5[1])[0];
            String str23 = (String) objArr5[2];
            int iIdentityHashCode3 = System.identityHashCode(this);
            int i85 = ~iIdentityHashCode3;
            int i86 = i82 + 1102414664 + ((iIdentityHashCode3 | 444074216) * (-859)) + (((~(iIdentityHashCode3 | (-274729129))) | (~(444074216 | i85))) * 859) + (((~((-283639229) | i85)) | 8910100) * 859);
            int i87 = (i86 << 13) ^ i86;
            int i88 = i87 ^ (i87 >>> 17);
            ((int[]) objArr6[3])[0] = i88 ^ (i88 << 5);
            i10 = 0;
        } else {
            new ArrayList().add((String) objArr5[2]);
            int[] iArr5 = new int[i81];
            int i89 = i81 - 1;
            iArr5[i89] = 1;
            Toast.makeText((Context) null, iArr5[((i81 * i89) % 2) - 1], 1).show();
            objArr6 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
            int i90 = ((int[]) objArr5[3])[0];
            int i91 = ((int[]) objArr5[0])[0];
            int i92 = ((int[]) objArr5[1])[0];
            String str24 = (String) objArr5[2];
            int i93 = ~System.identityHashCode(this);
            int i94 = i90 + 1979023636 + (((~((-10485902) | i93)) | 738199346) * (-828)) + ((i93 | (-10485902)) * (-828)) + 92391436;
            int i95 = (i94 << 13) ^ i94;
            int i96 = i95 ^ (i95 >>> 17);
            i10 = 0;
            ((int[]) objArr6[3])[0] = i96 ^ (i96 << 5);
        }
        Object objE19 = e.e(1249132601);
        if (objE19 == null) {
            int offsetBefore = TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, i10) + 1105;
            int gidForName2 = 17 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING);
            char packedPositionGroup = (char) (ExpandableListView.getPackedPositionGroup(0L) + 3186);
            byte b43 = (byte) i10;
            byte b44 = b43;
            Object[] objArr53 = new Object[1];
            l(b43, b44, (byte) (b44 | 7), objArr53);
            objE19 = e.a(offsetBefore, gidForName2, packedPositionGroup, -334464736, false, (String) objArr53[i10], null);
        }
        long j10 = ((Field) objE19).getLong(null);
        if (j10 == -1 || j10 + 1877 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            Object[] objArr54 = new Object[1];
            k(null, TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + SignalFilter.MAX_RSSI, null, "\u0083\u0081\u008c\u0084\u0097\u0096\u008a\u008b\u0086\u0095\u0086\u008b\u0090\u0094\u0087\u0092\u0092\u0081\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081", objArr54);
            Class<?> cls14 = Class.forName(((String) objArr54[0]).intern());
            Object[] objArr55 = new Object[1];
            k(null, 127 - (ViewConfiguration.getTouchSlop() >> 8), null, "\u0082\u0085\u0086\u008b\u0081\u0090\u0086\u008f\u0092\u0092\u0094\u008b\u0082\u008c\u0084\u0084\u0098\u0090", objArr55);
            Context applicationContext2 = (Context) cls14.getMethod(((String) objArr55[0]).intern(), null).invoke(null, null);
            if (applicationContext2 != null) {
                applicationContext2 = ((applicationContext2 instanceof ContextWrapper) && ((ContextWrapper) applicationContext2).getBaseContext() == null) ? null : applicationContext2.getApplicationContext();
            }
            Object[] objArr56 = {applicationContext2, Integer.valueOf(str != null ? str.length() : 0), -1133489061};
            Object[] objArr57 = new Object[1];
            r((byte) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 39, "\u00110\u0014(,  ,* &\u0003\r(\u001f\u0002,\u001f'0㗹㗹\u0002\u001f\"%\n+\u0012/\u0015\u0019%\r\u0002\u0016\u0010\u0003", objArr57);
            Class<?> cls15 = Class.forName(((String) objArr57[0]).intern());
            byte[] bArr4 = $$d;
            Object[] objArr58 = new Object[1];
            p(bArr4[556], bArr4[22], (short) 77, objArr58);
            String str25 = (String) objArr58[0];
            Object[] objArr59 = new Object[1];
            q(new int[]{0, 23, 0, 8}, true, "\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000", objArr59);
            Class<?> cls16 = Class.forName((String) objArr59[0]);
            Class cls17 = Integer.TYPE;
            Object[] objArr60 = (Object[]) cls15.getMethod(str25, cls16, cls17, cls17).invoke(null, objArr56);
            if (applicationContext2 != null) {
                f = (n + 103) % 128;
                Object objE20 = e.e(1251903164);
                if (objE20 == null) {
                    int i97 = (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 1104;
                    int iLastIndexOf2 = 17 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0);
                    char bitsPerPixel = (char) (ImageFormat.getBitsPerPixel(0) + 3187);
                    byte b45 = (byte) 0;
                    Object[] objArr61 = new Object[1];
                    l(b45, b45, (byte) $$a.length, objArr61);
                    objE20 = e.a(i97, iLastIndexOf2, bitsPerPixel, -319111259, false, (String) objArr61[0], null);
                }
                ((Field) objE20).set(null, objArr60);
                try {
                    Long lValueOf7 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    Object objE21 = e.e(1249132601);
                    if (objE21 == null) {
                        int capsMode = 1105 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                        int i98 = 19 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1));
                        char scrollDefaultDelay = (char) (3186 - (ViewConfiguration.getScrollDefaultDelay() >> 16));
                        byte b46 = (byte) 0;
                        byte b47 = b46;
                        Object[] objArr62 = new Object[1];
                        l(b46, b47, (byte) (b47 | 7), objArr62);
                        objE21 = e.a(capsMode, i98, scrollDefaultDelay, -334464736, false, (String) objArr62[0], null);
                    }
                    ((Field) objE21).set(null, lValueOf7);
                } catch (Exception unused5) {
                    throw new RuntimeException();
                }
            }
            objArr7 = objArr60;
        } else {
            f = (n + 55) % 128;
            Object objE22 = e.e(1251903164);
            if (objE22 == null) {
                int packedPositionChild = 1104 - ExpandableListView.getPackedPositionChild(0L);
                int iRgb = (-16777198) - Color.rgb(0, 0, 0);
                char scrollDefaultDelay2 = (char) ((ViewConfiguration.getScrollDefaultDelay() >> 16) + 3186);
                byte b48 = (byte) 0;
                Object[] objArr63 = new Object[1];
                l(b48, b48, (byte) $$a.length, objArr63);
                objE22 = e.a(packedPositionChild, iRgb, scrollDefaultDelay2, -319111259, false, (String) objArr63[0], null);
            }
            Object[] objArr64 = (Object[]) ((Field) objE22).get(null);
            objArr7 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
            int i99 = ((int[]) objArr64[0])[0];
            int i100 = ((int[]) objArr64[1])[0];
            String str26 = (String) objArr64[2];
            int id2 = (int) Thread.currentThread().getId();
            int i101 = ~id2;
            int i102 = ((1196068680 + ((((~(i101 | 224910834)) | (-503315955)) | (~((-224397491) | id2))) * 717)) + (((~(id2 | 224910834)) | ((~(i101 | (-224397491))) | (-503315955))) * 717)) - 1133489061;
            int i103 = (i102 << 13) ^ i102;
            int i104 = i103 ^ (i103 >>> 17);
            ((int[]) objArr7[3])[0] = i104 ^ (i104 << 5);
        }
        int i105 = ((int[]) objArr7[1])[0];
        int i106 = ((int[]) objArr7[0])[0];
        if (i106 == i105) {
            objArr8 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
            int i107 = ((int[]) objArr7[3])[0];
            int i108 = ((int[]) objArr7[0])[0];
            int i109 = ((int[]) objArr7[1])[0];
            String str27 = (String) objArr7[2];
            int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
            int i110 = ~((-315549938) | (~iElapsedRealtime));
            int i111 = i107 + ((((135337218 | i110) | (~(315549937 | iElapsedRealtime))) * (-338)) - 772947128) + (((~(iElapsedRealtime | 450887155)) | i110) * 338);
            int i112 = (i111 << 13) ^ i111;
            int i113 = i112 ^ (i112 >>> 17);
            ((int[]) objArr8[3])[0] = i113 ^ (i113 << 5);
            i11 = 0;
        } else {
            int[] iArr6 = new int[i106];
            int i114 = i106 - 1;
            iArr6[i114] = 1;
            Toast.makeText((Context) null, iArr6[((i106 * i114) % 2) - 1], 1).show();
            objArr8 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
            int i115 = ((int[]) objArr7[3])[0];
            int i116 = ((int[]) objArr7[0])[0];
            int i117 = ((int[]) objArr7[1])[0];
            String str28 = (String) objArr7[2];
            int i118 = ~System.identityHashCode(this);
            int i119 = i115 + (((1979023636 + (((~(727696868 | i118)) | 16576) * (-828))) + ((i118 | 727696868) * (-828))) - 1237586092);
            int i120 = (i119 << 13) ^ i119;
            int i121 = i120 ^ (i120 >>> 17);
            i11 = 0;
            ((int[]) objArr8[3])[0] = i121 ^ (i121 << 5);
        }
        Object[] objArr65 = new Object[1];
        r((byte) ((-16777121) - Color.rgb(i11, i11, i11)), 12 - Gravity.getAbsoluteGravity(i11, i11), "\t\u0006\t\u0003\u0018\u0007㘇㘇\r\u001f\u0003\t", objArr65);
        String strIntern3 = ((String) objArr65[i11]).intern();
        Object[] objArr66 = new Object[1];
        k(null, Color.alpha(i11) + SignalFilter.MAX_RSSI, null, "\u0088\u0081\u0086\u008f\u0081", objArr66);
        String strConcat = strIntern3.concat(((String) objArr66[i11]).intern());
        int i122 = ((int[]) objArr18[9])[i11];
        int i123 = i122 * i122;
        int i124 = -(770117680 * i122);
        int i125 = (((i123 & i124) + (i123 | i124)) - (~(-(i122 * 1518827972)))) - 2046704605;
        int i126 = i125 >> 24;
        int i127 = (((i126 ^ (-511)) + ((i126 & (-511)) << 1)) / MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) + 1;
        int i128 = (i125 ^ i127) + ((i127 & i125) << 1);
        int i129 = i125 >> 28;
        int i130 = -(i128 ^ (((((i129 | (-31)) << 1) - (i129 ^ (-31))) / 16) + 1));
        int i131 = (i130 ^ 7) + ((i130 & 7) << 1);
        int i132 = (((i131 >> 29) - 15) / 8) + 1;
        int i133 = 3451140 / (((-((i132 & 1) + (i132 | 1))) & i131) * 1485);
        int i134 = ((int[]) objArr3[2])[0];
        int i135 = i134 * i134;
        int i136 = -(1401037712 * i134);
        int i137 = (i135 ^ i136) + ((i135 & i136) << 1);
        int i138 = -(i134 * (-810087472));
        int i139 = ((i137 ^ i138) + ((i138 & i137) << 1)) - 1738467072;
        int i140 = i139 >> 23;
        int i141 = ((i140 ^ (-1023)) + ((i140 & (-1023)) << 1)) / 512;
        int i142 = (i139 - (~(((i141 | 1) << 1) - (i141 ^ 1)))) - 1;
        int i143 = i139 >> 15;
        int i144 = (((-262143) ^ i143) + ((i143 & (-262143)) << 1)) / 131072;
        int i145 = -(i142 ^ (((i144 | 1) << 1) - (i144 ^ 1)));
        int i146 = ((i145 | 9) << 1) - (i145 ^ 9);
        int i147 = i146 >> 23;
        int i148 = (((i147 & (-1023)) + (i147 | (-1023))) / 512) + 1;
        int i149 = i133 + (205668 / (((-(((i148 | 1) << 1) - (i148 ^ 1))) & i146) * 788));
        int i150 = ((int[]) objArr44[3])[0];
        int i151 = i150 * i150;
        int i152 = -(1054453298 * i150);
        int i153 = (i151 ^ i152) + ((i151 & i152) << 1);
        int i154 = -(i150 * (-940764702));
        int i155 = (((i153 | i154) << 1) - (i154 ^ i153)) - 1480359836;
        int i156 = i155 >> 16;
        int i157 = (((((-131071) | i156) << 1) - (i156 ^ (-131071))) / 65536) + 1;
        int i158 = (i155 ^ i157) + ((i157 & i155) << 1);
        int i159 = i155 >> 17;
        int i160 = (((-65535) ^ i159) + ((i159 & (-65535)) << 1)) / 32768;
        int i161 = (-(i158 ^ ((i160 & 1) + (i160 | 1)))) + 8;
        int i162 = i161 >> 21;
        int i163 = (((i162 ^ (-4095)) + ((i162 & (-4095)) << 1)) / RecyclerView.n.FLAG_MOVED) + 1;
        int i164 = i149 + (4856496 / ((i161 & (-((i163 ^ 1) + ((i163 & 1) << 1)))) * 1909));
        int i165 = ((int[]) objArr6[3])[0];
        int i166 = i165 * i165;
        int i167 = -(1760379916 * i165);
        int i168 = ((i166 | i167) << 1) - (i166 ^ i167);
        int i169 = -(i165 * 1571601248);
        int i170 = ((i168 | i169) << 1) - (i169 ^ i168);
        int i171 = (i170 & (-1753475740)) + ((-1753475740) | i170);
        int i172 = i171 >> 20;
        int i173 = (((i172 | (-8191)) << 1) - (i172 ^ (-8191))) / RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT;
        int i174 = (i171 - (~((i173 & 1) + (i173 | 1)))) - 1;
        int i175 = i171 >> 23;
        int i176 = (-(i174 ^ ((((i175 ^ (-1023)) + ((i175 & (-1023)) << 1)) / 512) + 1))) + 5;
        int i177 = i176 >> 17;
        int i178 = (((-65535) ^ i177) + ((i177 & (-65535)) << 1)) / 32768;
        int i179 = i164 + (270470 / ((i176 & (-(((i178 & 1) + (i178 | 1)) + 1))) * 74));
        int i180 = ((int[]) objArr8[3])[0];
        int i181 = i180 * i180;
        int i182 = -(550068477 * i180);
        int i183 = (((i181 & i182) + (i181 | i182)) - (~(-(i180 * (-846838873))))) - 1;
        int i184 = (i183 & (-37313980)) + ((-37313980) | i183);
        int i185 = (((i184 >> 19) - 16383) / 8192) + 1;
        int i186 = ((i184 | i185) << 1) - (i185 ^ i184);
        int i187 = i184 >> 15;
        int i188 = ((((-262143) | i187) << 1) - (i187 ^ (-262143))) / 131072;
        int i189 = (-(((i188 & 1) + (i188 | 1)) ^ i186)) + 3;
        int i190 = ((i189 >> 24) - 511) / MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
        int i191 = (i190 ^ 1) + ((i190 & 1) << 1);
        Intrinsics.checkNotNullParameter(str, strConcat.substring(i179 + ((-3183246) / ((i189 & (-((i191 & 1) + (1 | i191)))) * 759))));
        try {
            return this.c.containsAlias(str);
        } catch (KeyStoreException unused6) {
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0959  */
    /* JADX WARN: Code duplicated, block: B:128:0x0be9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:129:0x0beb  */
    /* JADX WARN: Code duplicated, block: B:131:0x0bf2  */
    /* JADX WARN: Code duplicated, block: B:135:0x0c63  */
    /* JADX WARN: Code duplicated, block: B:140:0x0cbf  */
    /* JADX WARN: Code duplicated, block: B:141:0x0cfb  */
    /* JADX WARN: Code duplicated, block: B:161:0x0ed0  */
    /* JADX WARN: Code duplicated, block: B:163:0x0f12  */
    /* JADX WARN: Code duplicated, block: B:165:0x0f20  */
    /* JADX WARN: Code duplicated, block: B:168:0x0f2b  */
    /* JADX WARN: Code duplicated, block: B:170:0x0f2f  */
    /* JADX WARN: Code duplicated, block: B:173:0x0f39  */
    /* JADX WARN: Code duplicated, block: B:176:0x0f41  */
    /* JADX WARN: Code duplicated, block: B:178:0x0f47  */
    /* JADX WARN: Code duplicated, block: B:181:0x0fc4  */
    /* JADX WARN: Code duplicated, block: B:183:0x0fd2  */
    /* JADX WARN: Code duplicated, block: B:185:0x0fdb  */
    /* JADX WARN: Code duplicated, block: B:190:0x103e  */
    /* JADX WARN: Code duplicated, block: B:193:0x107e  */
    /* JADX WARN: Code duplicated, block: B:195:0x1087  */
    /* JADX WARN: Code duplicated, block: B:200:0x10e4  */
    /* JADX WARN: Code duplicated, block: B:82:0x0820  */
    /* JADX WARN: Code duplicated, block: B:84:0x0861  */
    /* JADX WARN: Code duplicated, block: B:90:0x0871  */
    /* JADX WARN: Code duplicated, block: B:92:0x0877  */
    /* JADX WARN: Code duplicated, block: B:94:0x087d  */
    /* JADX WARN: Code duplicated, block: B:97:0x08f8  */
    /* JADX WARN: Code duplicated, block: B:99:0x0901  */
    public final boolean d(@NotNull String str, @NotNull byte[] bArr) throws Throwable {
        Object[] objArr;
        char c2;
        char c3;
        char c4;
        Object[] objArr2;
        Object[] objArr3;
        int i2;
        Context applicationContext;
        int length;
        Object[] objArr4;
        Object objE;
        Object objE2;
        Object[] objArr5;
        int i3;
        int length2;
        Object[] objArr6;
        Object objE3;
        Object objE4;
        Context applicationContext2;
        int length3;
        Object[] objArr7;
        Object[] objArr8;
        int i4;
        Object objE5;
        Long lValueOf;
        Object objE6;
        int doubleTapTimeout;
        int iIndexOf;
        char doubleTapTimeout2;
        Object obj;
        Object objE7;
        int i5;
        char c5;
        Object[] objArr9;
        char c10;
        Object[] objArr10 = new Object[1];
        k(null, (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 126, null, "\u0091\u0090\u0085\u008f\u008e\u008d\u008c\u008b\u0088\u008a\u0089\u0087\u0088\u0085\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081", objArr10);
        String strIntern = ((String) objArr10[0]).intern();
        Object[] objArr11 = new Object[1];
        k(null, 127 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), null, "\u008c\u008d\u0086\u008b\u008f\u0081\u008c\u0093\u0083\u008c\u0088\u0092\u0081\u008f\u008c", objArr11);
        String strIntern2 = ((String) objArr11[0]).intern();
        Object objE8 = e.e(-1809090998);
        if (objE8 == null) {
            int iResolveSizeAndState = View.resolveSizeAndState(0, 0, 0) + 1293;
            int scrollBarSize = 19 - (ViewConfiguration.getScrollBarSize() >> 8);
            char gidForName = (char) ((-1) - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING));
            byte b2 = (byte) 0;
            Object[] objArr12 = new Object[1];
            l(b2, b2, (byte) $$a.length, objArr12);
            objE8 = e.a(iResolveSizeAndState, scrollBarSize, gidForName, 844058451, false, (String) objArr12[0], null);
        }
        long j2 = ((Field) objE8).getLong(null);
        int i10 = 3;
        int i11 = 2;
        if (j2 == -1 || j2 + 2040 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            try {
                Object[] objArr13 = {Integer.valueOf(str != null ? str.length() : 0), -729033085};
                Object objE9 = e.e(1971195958);
                if (objE9 == null) {
                    int iIndexOf2 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 1293;
                    int i12 = (SystemClock.elapsedRealtimeNanos() > r4 ? 1 : (SystemClock.elapsedRealtimeNanos() == r4 ? 0 : -1)) + 18;
                    char cGreen = (char) Color.green(0);
                    byte b3 = (byte) 0;
                    byte b4 = b3;
                    Object[] objArr14 = new Object[1];
                    l(b3, b4, (byte) (b4 | 7), objArr14);
                    String str2 = (String) objArr14[0];
                    Class cls = Integer.TYPE;
                    objE9 = e.a(iIndexOf2, i12, cGreen, -753260241, false, str2, new Class[]{cls, cls});
                }
                objArr = (Object[]) ((Method) objE9).invoke(null, objArr13);
                Object objE10 = e.e(-1812785082);
                if (objE10 == null) {
                    int iIndexOf3 = 1292 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
                    int minimumFlingVelocity = 19 - (ViewConfiguration.getMinimumFlingVelocity() >> 16);
                    char cCombineMeasuredStates = (char) View.combineMeasuredStates(0, 0);
                    byte b5 = (byte) 0;
                    byte b10 = b5;
                    Object[] objArr15 = new Object[1];
                    l(b5, b10, (byte) (b10 | 8), objArr15);
                    objE10 = e.a(iIndexOf3, minimumFlingVelocity, cCombineMeasuredStates, 899096927, false, (String) objArr15[0], null);
                }
                ((Field) objE10).set(null, objArr);
                try {
                    Long lValueOf2 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    Object objE11 = e.e(-1809090998);
                    if (objE11 == null) {
                        int iKeyCodeFromString = 1293 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING);
                        int iRed = 19 - Color.red(0);
                        char bitsPerPixel = (char) ((-1) - ImageFormat.getBitsPerPixel(0));
                        byte b11 = (byte) 0;
                        Object[] objArr16 = new Object[1];
                        l(b11, b11, (byte) $$a.length, objArr16);
                        objE11 = e.a(iKeyCodeFromString, iRed, bitsPerPixel, 844058451, false, (String) objArr16[0], null);
                    }
                    ((Field) objE11).set(null, lValueOf2);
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
            f = (n + 59) % 128;
            Object objE12 = e.e(-1812785082);
            if (objE12 == null) {
                int iCombineMeasuredStates = View.combineMeasuredStates(0, 0) + 1293;
                int capsMode = TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 19;
                char bitsPerPixel2 = (char) ((-1) - ImageFormat.getBitsPerPixel(0));
                byte b12 = (byte) 0;
                byte b13 = b12;
                c10 = 0;
                Object[] objArr17 = new Object[1];
                l(b12, b13, (byte) (b13 | 8), objArr17);
                objE12 = e.a(iCombineMeasuredStates, capsMode, bitsPerPixel2, 899096927, false, (String) objArr17[0], null);
            } else {
                c10 = 0;
            }
            Object[] objArr18 = (Object[]) ((Field) objE12).get(null);
            objArr = new Object[3];
            int[] iArr = new int[1];
            objArr[c10] = iArr;
            int[] iArr2 = new int[1];
            objArr[1] = iArr2;
            objArr[2] = new int[1];
            int i13 = ((int[]) objArr18[c10])[c10];
            int i14 = ((int[]) objArr18[1])[c10];
            iArr[c10] = i13;
            iArr2[c10] = i14;
            int iIdentityHashCode = System.identityHashCode(this);
            int i15 = ~iIdentityHashCode;
            int i16 = ((((-1615307400) + (((~((-2456189) | i15)) | 581063152) * 519)) + (((~(i15 | (-338445))) | (~(581401596 | iIdentityHashCode))) * (-519))) + (((~(iIdentityHashCode | 581063152)) | 2456188) * 519)) - 729033085;
            int i17 = (i16 << 13) ^ i16;
            int i18 = i17 ^ (i17 >>> 17);
            ((int[]) objArr[2])[c10] = i18 ^ (i18 << 5);
            i10 = 3;
            i11 = 2;
        }
        Object obj2 = objArr[1];
        int i19 = ((int[]) obj2)[0];
        Object obj3 = objArr[0];
        int i20 = ((int[]) obj3)[0];
        if (i20 != i19) {
            throw new RuntimeException(String.valueOf(i20));
        }
        Object[] objArr19 = {new int[1], new int[1], new int[1]};
        int i21 = ((int[]) objArr[i11])[0];
        int i22 = ((int[]) obj3)[0];
        int i23 = ((int[]) obj2)[0];
        ((int[]) objArr19[0])[0] = i22;
        ((int[]) objArr19[1])[0] = i23;
        int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
        int i24 = ~startElapsedRealtime;
        int i25 = i21 + 733057024 + ((startElapsedRealtime | 268509218) * 988) + (((~(407465507 | i24)) | 37097544) * (-1976)) + (((~(startElapsedRealtime | (-176053834))) | 268509218 | (~(176053833 | i24))) * 988);
        int i26 = (i25 << 13) ^ i25;
        int i27 = i26 ^ (i26 >>> 17);
        ((int[]) objArr19[i11])[0] = i27 ^ (i27 << 5);
        Object objE13 = e.e(-985596756);
        if (objE13 == null) {
            int modifierMetaStateMask = ((byte) KeyEvent.getModifierMetaStateMask()) + 1218;
            int jumpTapTimeout = 19 - (ViewConfiguration.getJumpTapTimeout() >> 16);
            char bitsPerPixel3 = (char) ((-1) - ImageFormat.getBitsPerPixel(0));
            byte b14 = (byte) 0;
            byte b15 = b14;
            Object[] objArr20 = new Object[1];
            l(b14, b15, (byte) (b15 | 8), objArr20);
            objE13 = e.a(modifierMetaStateMask, jumpTapTimeout, bitsPerPixel3, 1663354293, false, (String) objArr20[0], null);
        }
        long j3 = ((Field) objE13).getLong(null);
        int i28 = 4;
        if (j3 == -1 || j3 + 1934 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            c2 = '\t';
            c3 = 6;
            c4 = 7;
            int length4 = str != null ? str.length() : 0;
            Object[] objArr21 = new Object[i10];
            objArr21[i11] = 1167075478;
            objArr21[1] = 0;
            objArr21[0] = Integer.valueOf(length4);
            Object objE14 = e.e(249143945);
            if (objE14 == null) {
                int iMyPid = 1217 - (Process.myPid() >> 22);
                int threadPriority = 19 - ((Process.getThreadPriority(0) + 20) >> 6);
                char tapTimeout = (char) (ViewConfiguration.getTapTimeout() >> 16);
                byte b16 = (byte) 0;
                byte b17 = b16;
                Object[] objArr22 = new Object[1];
                l(b16, b17, (byte) (b17 | 7), objArr22);
                String str3 = (String) objArr22[0];
                Class cls2 = Integer.TYPE;
                objE14 = e.a(iMyPid, threadPriority, tapTimeout, -1463968880, false, str3, new Class[]{cls2, cls2, cls2});
            }
            objArr2 = (Object[]) ((Method) objE14).invoke(null, objArr21);
            Object objE15 = e.e(-981902672);
            if (objE15 == null) {
                int iResolveOpacity = Drawable.resolveOpacity(0, 0) + 1217;
                int iResolveSizeAndState2 = View.resolveSizeAndState(0, 0, 0) + 19;
                char tapTimeout2 = (char) (ViewConfiguration.getTapTimeout() >> 16);
                byte b18 = (byte) 0;
                Object[] objArr23 = new Object[1];
                l(b18, b18, (byte) $$a.length, objArr23);
                objE15 = e.a(iResolveOpacity, iResolveSizeAndState2, tapTimeout2, 1662870441, false, (String) objArr23[0], null);
            }
            ((Field) objE15).set(null, objArr2);
            try {
                Long lValueOf3 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                Object objE16 = e.e(-985596756);
                if (objE16 == null) {
                    int fadingEdgeLength = 1217 - (ViewConfiguration.getFadingEdgeLength() >> 16);
                    int iBlue = Color.blue(0) + 19;
                    char cIndexOf = (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 1);
                    byte b19 = (byte) 0;
                    byte b20 = b19;
                    Object[] objArr24 = new Object[1];
                    l(b19, b20, (byte) (b20 | 8), objArr24);
                    objE16 = e.a(fadingEdgeLength, iBlue, cIndexOf, 1663354293, false, (String) objArr24[0], null);
                }
                ((Field) objE16).set(null, lValueOf3);
            } catch (Exception unused2) {
                throw new RuntimeException();
            }
        } else {
            Object objE17 = e.e(-981902672);
            if (objE17 == null) {
                int maxKeyCode = 1217 - (KeyEvent.getMaxKeyCode() >> 16);
                int doubleTapTimeout3 = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 19;
                char c11 = (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                c2 = '\t';
                byte b21 = (byte) 0;
                c3 = 6;
                c4 = 7;
                Object[] objArr25 = new Object[1];
                l(b21, b21, (byte) $$a.length, objArr25);
                objE17 = e.a(maxKeyCode, doubleTapTimeout3, c11, 1662870441, false, (String) objArr25[0], null);
            } else {
                c2 = '\t';
                c3 = 6;
                c4 = 7;
            }
            Object[] objArr26 = (Object[]) ((Field) objE17).get(null);
            objArr2 = new Object[10];
            objArr2[4] = new int[]{i};
            objArr2[r13] = new int[]{i};
            objArr2[c2] = new int[1];
            int i29 = ((int[]) objArr26[4])[0];
            int i30 = ((int[]) objArr26[r13])[0];
            String str4 = (String) objArr26[5];
            String str5 = (String) objArr26[i10];
            String str6 = (String) objArr26[c4];
            String str7 = (String) objArr26[1];
            String str8 = (String) objArr26[0];
            String str9 = (String) objArr26[c3];
            String str10 = (String) objArr26[i11];
            objArr2[5] = str4;
            objArr2[i10] = str5;
            objArr2[c4] = str6;
            objArr2[1] = str7;
            objArr2[0] = str8;
            objArr2[c3] = str9;
            objArr2[i11] = str10;
            int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
            int i31 = 943228886 + (((~((~iElapsedRealtime) | (-849350193))) | (~(988065790 | iElapsedRealtime))) * (-302)) + ((~((-849350193) | iElapsedRealtime)) * (-604)) + (((~(iElapsedRealtime | 138715598)) | 138412362) * 302) + 1167075478;
            int i32 = (i31 << 13) ^ i31;
            int i33 = i32 ^ (i32 >>> 17);
            ((int[]) objArr2[c2])[0] = i33 ^ (i33 << 5);
            i28 = 4;
        }
        int i34 = ((int[]) objArr2[r13])[0];
        int i35 = ((int[]) objArr2[i28])[0];
        if (i35 == i34) {
            objArr3 = new Object[10];
            objArr3[i28] = new int[]{i};
            objArr3[r13] = new int[]{i};
            objArr3[c2] = new int[1];
            int i36 = ((int[]) objArr2[c2])[0];
            int i37 = ((int[]) objArr2[i28])[0];
            int i38 = ((int[]) objArr2[r13])[0];
            String str11 = (String) objArr2[5];
            String str12 = (String) objArr2[3];
            String str13 = (String) objArr2[c4];
            String str14 = (String) objArr2[1];
            String str15 = (String) objArr2[0];
            String str16 = (String) objArr2[c3];
            String str17 = (String) objArr2[i11];
            objArr3[5] = str11;
            objArr3[3] = str12;
            objArr3[c4] = str13;
            objArr3[1] = str14;
            objArr3[0] = str15;
            objArr3[c3] = str16;
            objArr3[i11] = str17;
            int i39 = (int) Runtime.getRuntime().totalMemory();
            int i40 = (~((-814550346) | i39)) | 786697;
            int i41 = ~i39;
            int i42 = i36 + (-379673496) + ((i40 | (~(987582329 | i41))) * 886) + (((~(i41 | 814550345)) | 173818681) * (-1772)) + ((~(i41 | 173818681)) * 886);
            int i43 = (i42 << 13) ^ i42;
            int i44 = i43 ^ (i43 >>> 17);
            ((int[]) objArr3[c2])[0] = i44 ^ (i44 << 5);
            i2 = 0;
        } else {
            ArrayList arrayList = new ArrayList();
            arrayList.add((String) objArr2[5]);
            arrayList.add((String) objArr2[3]);
            arrayList.add((String) objArr2[c4]);
            arrayList.add((String) objArr2[1]);
            arrayList.add((String) objArr2[0]);
            arrayList.add((String) objArr2[c3]);
            arrayList.add((String) objArr2[i11]);
            int[] iArr3 = new int[i35];
            int i45 = i35 - 1;
            iArr3[i45] = 1;
            Toast.makeText((Context) null, iArr3[((i35 * i45) % 2) - 1], 1).show();
            objArr3 = new Object[10];
            objArr3[i28] = new int[]{i};
            objArr3[r13] = new int[]{i};
            objArr3[c2] = new int[1];
            int i46 = ((int[]) objArr2[c2])[0];
            int i47 = ((int[]) objArr2[i28])[0];
            int i48 = ((int[]) objArr2[r13])[0];
            String str18 = (String) objArr2[5];
            String str19 = (String) objArr2[3];
            String str20 = (String) objArr2[c4];
            String str21 = (String) objArr2[1];
            String str22 = (String) objArr2[0];
            String str23 = (String) objArr2[c3];
            String str24 = (String) objArr2[i11];
            objArr3[5] = str18;
            objArr3[3] = str19;
            objArr3[c4] = str20;
            objArr3[1] = str21;
            objArr3[0] = str22;
            objArr3[c3] = str23;
            objArr3[i11] = str24;
            int iIdentityHashCode2 = System.identityHashCode(this);
            int i49 = ~((-321251171) | iIdentityHashCode2);
            int i50 = ~iIdentityHashCode2;
            int i51 = i46 + 1857497490 + ((i49 | (~(667117856 | i50))) * (-1808)) + (((~((-50422049) | iIdentityHashCode2)) | (~(i50 | 937946978))) * 904) + (((~(iIdentityHashCode2 | (-667117857))) | 270829122 | (~(321251170 | i50))) * 904);
            int i52 = (i51 << 13) ^ i51;
            int i53 = i52 ^ (i52 >>> 17);
            i2 = 0;
            ((int[]) objArr3[c2])[0] = i53 ^ (i53 << 5);
        }
        Object objE18 = e.e(1248209080);
        if (objE18 == null) {
            int absoluteGravity = Gravity.getAbsoluteGravity(i2, i2) + 1105;
            int deadChar = KeyEvent.getDeadChar(i2, i2) + 18;
            char mirror = (char) (AndroidCharacter.getMirror('0') + 3138);
            byte b22 = (byte) i2;
            byte b23 = b22;
            Object[] objArr27 = new Object[1];
            l(b22, b23, (byte) (b23 | 8), objArr27);
            objE18 = e.a(absoluteGravity, deadChar, mirror, -335408735, false, (String) objArr27[i2], null);
        }
        long j4 = ((Field) objE18).getLong(null);
        if (j4 != -1) {
            n = (f + 55) % 128;
            if (j4 + 2016 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                Object objE19 = e.e(1250979643);
                if (objE19 == null) {
                    int i54 = 1105 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                    int i55 = 18 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
                    char mode = (char) (View.MeasureSpec.getMode(0) + 3186);
                    byte b24 = (byte) 0;
                    byte b25 = b24;
                    Object[] objArr28 = new Object[1];
                    l(b24, b25, (byte) (b25 + 5), objArr28);
                    objE19 = e.a(i54, i55, mode, -319531486, false, (String) objArr28[0], null);
                }
                Object[] objArr29 = (Object[]) ((Field) objE19).get(null);
                objArr4 = new Object[i28];
                objArr4[0] = new int[]{i};
                objArr4[1] = new int[]{i};
                objArr4[3] = new int[1];
                int i56 = ((int[]) objArr29[0])[0];
                int i57 = ((int[]) objArr29[1])[0];
                objArr4[i11] = (String) objArr29[i11];
                int iUptimeMillis = (int) SystemClock.uptimeMillis();
                int i58 = ~iUptimeMillis;
                int i59 = 1001558056 + (((~((-71116743) | i58)) | 656596702) * 519) + (((~(i58 | (-1908993))) | (~(658505694 | iUptimeMillis))) * (-519)) + (((~(iUptimeMillis | 656596702)) | 71116742) * 519) + 811731896;
                int i60 = (i59 << 13) ^ i59;
                int i61 = i60 ^ (i60 >>> 17);
                ((int[]) objArr4[3])[0] = i61 ^ (i61 << 5);
            } else {
                Object[] objArr30 = new Object[1];
                k(null, 126 - ExpandableListView.getPackedPositionChild(r4), null, "\u0083\u0081\u008c\u0084\u0097\u0096\u008a\u008b\u0086\u0095\u0086\u008b\u0090\u0094\u0087\u0092\u0092\u0081\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081", objArr30);
                Class<?> cls3 = Class.forName(((String) objArr30[0]).intern());
                Object[] objArr31 = new Object[1];
                k(null, 128 - (SystemClock.elapsedRealtime() > r4 ? 1 : (SystemClock.elapsedRealtime() == r4 ? 0 : -1)), null, "\u0082\u0085\u0086\u008b\u0081\u0090\u0086\u008f\u0092\u0092\u0094\u008b\u0082\u008c\u0084\u0084\u0098\u0090", objArr31);
                applicationContext = (Context) cls3.getMethod(((String) objArr31[0]).intern(), null).invoke(null, null);
                if (applicationContext != null) {
                    if ((applicationContext instanceof ContextWrapper) || ((ContextWrapper) applicationContext).getBaseContext() != null) {
                        applicationContext = applicationContext.getApplicationContext();
                    } else {
                        applicationContext = null;
                    }
                }
                if (str != null) {
                    length = str.length();
                } else {
                    length = 0;
                }
                try {
                    Object[] objArr32 = new Object[4];
                    objArr32[3] = 811731896;
                    objArr32[i11] = 0;
                    objArr32[1] = Integer.valueOf(length);
                    objArr32[0] = applicationContext;
                    byte b26 = (byte) ($$e & 188);
                    byte[] bArr2 = $$d;
                    Object[] objArr33 = new Object[1];
                    p(b26, bArr2[22], (short) 141, objArr33);
                    Class<?> cls4 = Class.forName((String) objArr33[0]);
                    Object[] objArr34 = new Object[1];
                    p(bArr2[556], bArr2[22], (short) 77, objArr34);
                    String str25 = (String) objArr34[0];
                    Object[] objArr35 = new Object[1];
                    q(new int[]{0, 23, 0, 8}, true, "\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000", objArr35);
                    Class<?> cls5 = Class.forName((String) objArr35[0]);
                    Class cls6 = Integer.TYPE;
                    objArr4 = (Object[]) cls4.getMethod(str25, cls5, cls6, cls6, cls6).invoke(null, objArr32);
                    if (applicationContext != null) {
                        objE = e.e(1250979643);
                        if (objE == null) {
                            int packedPositionGroup = 1105 - ExpandableListView.getPackedPositionGroup(r4);
                            int iGreen = Color.green(0) + 18;
                            char offsetAfter = (char) (TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 3186);
                            byte b27 = (byte) 0;
                            byte b28 = b27;
                            Object[] objArr36 = new Object[1];
                            l(b27, b28, (byte) (b28 + 5), objArr36);
                            objE = e.a(packedPositionGroup, iGreen, offsetAfter, -319531486, false, (String) objArr36[0], null);
                        }
                        ((Field) objE).set(null, objArr4);
                        try {
                            Long lValueOf4 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                            objE2 = e.e(1248209080);
                            if (objE2 == null) {
                                int iLastIndexOf = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 1106;
                                int jumpTapTimeout2 = 18 - (ViewConfiguration.getJumpTapTimeout() >> 16);
                                char cAxisFromString = (char) (MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 3187);
                                byte b29 = (byte) 0;
                                byte b30 = b29;
                                Object[] objArr37 = new Object[1];
                                l(b29, b30, (byte) (b30 | 8), objArr37);
                                objE2 = e.a(iLastIndexOf, jumpTapTimeout2, cAxisFromString, -335408735, false, (String) objArr37[0], null);
                            }
                            ((Field) objE2).set(null, lValueOf4);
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
            }
        } else {
            Object[] objArr38 = new Object[1];
            k(null, 126 - ExpandableListView.getPackedPositionChild(r4), null, "\u0083\u0081\u008c\u0084\u0097\u0096\u008a\u008b\u0086\u0095\u0086\u008b\u0090\u0094\u0087\u0092\u0092\u0081\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081", objArr38);
            Class<?> cls7 = Class.forName(((String) objArr38[0]).intern());
            Object[] objArr39 = new Object[1];
            k(null, 128 - (SystemClock.elapsedRealtime() > r4 ? 1 : (SystemClock.elapsedRealtime() == r4 ? 0 : -1)), null, "\u0082\u0085\u0086\u008b\u0081\u0090\u0086\u008f\u0092\u0092\u0094\u008b\u0082\u008c\u0084\u0084\u0098\u0090", objArr39);
            applicationContext = (Context) cls7.getMethod(((String) objArr39[0]).intern(), null).invoke(null, null);
            if (applicationContext != null) {
                if (applicationContext instanceof ContextWrapper) {
                    applicationContext = applicationContext.getApplicationContext();
                } else {
                    applicationContext = applicationContext.getApplicationContext();
                }
            }
            if (str != null) {
                length = str.length();
            } else {
                length = 0;
            }
            Object[] objArr310 = new Object[4];
            objArr310[3] = 811731896;
            objArr310[i11] = 0;
            objArr310[1] = Integer.valueOf(length);
            objArr310[0] = applicationContext;
            byte b210 = (byte) ($$e & 188);
            byte[] bArr3 = $$d;
            Object[] objArr311 = new Object[1];
            p(b210, bArr3[22], (short) 141, objArr311);
            Class<?> cls8 = Class.forName((String) objArr311[0]);
            Object[] objArr312 = new Object[1];
            p(bArr3[556], bArr3[22], (short) 77, objArr312);
            String str26 = (String) objArr312[0];
            Object[] objArr313 = new Object[1];
            q(new int[]{0, 23, 0, 8}, true, "\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000", objArr313);
            Class<?> cls9 = Class.forName((String) objArr313[0]);
            Class cls10 = Integer.TYPE;
            objArr4 = (Object[]) cls8.getMethod(str26, cls9, cls10, cls10, cls10).invoke(null, objArr310);
            if (applicationContext != null) {
                objE = e.e(1250979643);
                if (objE == null) {
                    int packedPositionGroup2 = 1105 - ExpandableListView.getPackedPositionGroup(r4);
                    int iGreen2 = Color.green(0) + 18;
                    char offsetAfter2 = (char) (TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 3186);
                    byte b211 = (byte) 0;
                    byte b212 = b211;
                    Object[] objArr314 = new Object[1];
                    l(b211, b212, (byte) (b212 + 5), objArr314);
                    objE = e.a(packedPositionGroup2, iGreen2, offsetAfter2, -319531486, false, (String) objArr314[0], null);
                }
                ((Field) objE).set(null, objArr4);
                Long lValueOf5 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                objE2 = e.e(1248209080);
                if (objE2 == null) {
                    int iLastIndexOf2 = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 1106;
                    int jumpTapTimeout3 = 18 - (ViewConfiguration.getJumpTapTimeout() >> 16);
                    char cAxisFromString2 = (char) (MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 3187);
                    byte b213 = (byte) 0;
                    byte b31 = b213;
                    Object[] objArr315 = new Object[1];
                    l(b213, b31, (byte) (b31 | 8), objArr315);
                    objE2 = e.a(iLastIndexOf2, jumpTapTimeout3, cAxisFromString2, -335408735, false, (String) objArr315[0], null);
                }
                ((Field) objE2).set(null, lValueOf5);
            }
        }
        int i62 = ((int[]) objArr4[1])[0];
        int i63 = ((int[]) objArr4[0])[0];
        if (i63 == i62) {
            objArr5 = new Object[4];
            objArr5[0] = new int[]{i};
            objArr5[1] = new int[]{i};
            objArr5[3] = new int[1];
            int i64 = ((int[]) objArr4[3])[0];
            int i65 = ((int[]) objArr4[0])[0];
            int i66 = ((int[]) objArr4[1])[0];
            objArr5[i11] = (String) objArr4[i11];
            int iIdentityHashCode3 = System.identityHashCode(this);
            int i67 = ~iIdentityHashCode3;
            int i68 = i64 + ((((-601251924) + (((~((-520633100) | i67)) | (~((-207080346) | iIdentityHashCode3))) * (-370))) + ((((~(iIdentityHashCode3 | (-520633100))) | (~(i67 | (-207080346)))) | (-526384028)) * (-370))) - 1488562040);
            int i69 = (i68 << 13) ^ i68;
            int i70 = i69 ^ (i69 >>> 17);
            i3 = 0;
            ((int[]) objArr5[3])[0] = i70 ^ (i70 << 5);
        } else {
            Toast.makeText((Context) null, i63 / (((i63 - 1) * i63) % 2), 0).show();
            objArr5 = new Object[4];
            objArr5[0] = new int[]{i};
            objArr5[1] = new int[]{i};
            objArr5[3] = new int[1];
            int i71 = ((int[]) objArr4[3])[0];
            int i72 = ((int[]) objArr4[0])[0];
            int i73 = ((int[]) objArr4[1])[0];
            objArr5[i11] = (String) objArr4[i11];
            int i74 = (int) Runtime.getRuntime().totalMemory();
            int i75 = ~i74;
            int i76 = ~((-1072781989) | i75);
            int i77 = ~(345068543 | i74);
            int i78 = i71 + (-1095689144) + ((i76 | i77) * 1150) + (((~((-345068544) | i75)) | i77) * (-575)) + (((~(i74 | (-1072781989))) | (~(i75 | 1072781988))) * 575);
            int i79 = (i78 << 13) ^ i78;
            int i80 = i79 ^ (i79 >>> 17);
            i3 = 0;
            ((int[]) objArr5[3])[0] = i80 ^ (i80 << 5);
        }
        Object objE20 = e.e(1250056122);
        if (objE20 == null) {
            int iNormalizeMetaState = KeyEvent.normalizeMetaState(i3) + 1105;
            int i81 = 18 - (TypedValue.complexToFloat(i3) > 0.0f ? 1 : (TypedValue.complexToFloat(i3) == 0.0f ? 0 : -1));
            char c12 = (char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 3185);
            byte b32 = (byte) i3;
            byte b33 = b32;
            Object[] objArr40 = new Object[1];
            l(b32, b33, (byte) (b33 | 6), objArr40);
            objE20 = e.a(iNormalizeMetaState, i81, c12, -320442717, false, (String) objArr40[i3], null);
        }
        long j5 = ((Field) objE20).getLong(null);
        if (j5 != -1) {
            int i82 = f + 7;
            n = i82 % 128;
            if (i82 % 2 != 0 ? j5 + 1932 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue() : j5 / 1932 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, new Class[1]).invoke(null, new Object[1])).longValue()) {
                if (str != null) {
                    length2 = str.length();
                } else {
                    length2 = 0;
                }
                Object[] objArr41 = new Object[i11];
                objArr41[1] = 1216995253;
                objArr41[0] = Integer.valueOf(length2);
                Object[] objArr42 = new Object[1];
                r((byte) (View.combineMeasuredStates(0, 0) + 17), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 48, "\u00110\u0014(,  ,* &\u0003\r(\u001f\u0002,\u001f'0㘊㘊\u0002\u001f\"%\n+\u0012/\u0015\u0019(\u0006\n\u0003\u001c\u0010+\u0003\u0018\u0010'\u0004\u0017 \u0004\u0018", objArr42);
                Class<?> cls11 = Class.forName(((String) objArr42[0]).intern());
                byte[] bArr4 = $$d;
                Object[] objArr43 = new Object[1];
                p(bArr4[556], bArr4[22], (short) 77, objArr43);
                String str27 = (String) objArr43[0];
                Class cls12 = Integer.TYPE;
                objArr6 = (Object[]) cls11.getMethod(str27, cls12, cls12).invoke(null, objArr41);
                objE3 = e.e(1255597248);
                if (objE3 == null) {
                    int i83 = (ExpandableListView.getPackedPositionForChild(0, 0) > r4 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == r4 ? 0 : -1)) + 1106;
                    int maximumDrawingCacheSize = (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 18;
                    char deadChar2 = (char) (3186 - KeyEvent.getDeadChar(0, 0));
                    byte b34 = (byte) 0;
                    byte b35 = b34;
                    Object[] objArr44 = new Object[1];
                    l(b34, b35, b35, objArr44);
                    objE3 = e.a(i83, maximumDrawingCacheSize, deadChar2, -323822119, false, (String) objArr44[0], null);
                }
                ((Field) objE3).set(null, objArr6);
                try {
                    Long lValueOf6 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    objE4 = e.e(1250056122);
                    if (objE4 == null) {
                        int iMakeMeasureSpec = 1105 - View.MeasureSpec.makeMeasureSpec(0, 0);
                        int iIndexOf4 = 17 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0');
                        char jumpTapTimeout4 = (char) ((ViewConfiguration.getJumpTapTimeout() >> 16) + 3186);
                        byte b36 = (byte) 0;
                        byte b37 = b36;
                        Object[] objArr45 = new Object[1];
                        l(b36, b37, (byte) (b37 | 6), objArr45);
                        objE4 = e.a(iMakeMeasureSpec, iIndexOf4, jumpTapTimeout4, -320442717, false, (String) objArr45[0], null);
                    }
                    ((Field) objE4).set(null, lValueOf6);
                } catch (Exception unused4) {
                    throw new RuntimeException();
                }
            } else {
                Object objE21 = e.e(1255597248);
                if (objE21 == null) {
                    int iAxisFromString = MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 1106;
                    int scrollDefaultDelay = (ViewConfiguration.getScrollDefaultDelay() >> 16) + 18;
                    char jumpTapTimeout5 = (char) ((ViewConfiguration.getJumpTapTimeout() >> 16) + 3186);
                    byte b38 = (byte) 0;
                    byte b39 = b38;
                    Object[] objArr46 = new Object[1];
                    l(b38, b39, b39, objArr46);
                    objE21 = e.a(iAxisFromString, scrollDefaultDelay, jumpTapTimeout5, -323822119, false, (String) objArr46[0], null);
                }
                Object[] objArr47 = (Object[]) ((Field) objE21).get(null);
                objArr6 = new Object[4];
                objArr6[0] = new int[]{i};
                objArr6[1] = new int[]{i};
                objArr6[3] = new int[1];
                int i84 = ((int[]) objArr47[0])[0];
                int i85 = ((int[]) objArr47[1])[0];
                objArr6[i11] = (String) objArr47[i11];
                int iIdentityHashCode4 = System.identityHashCode(this);
                int i86 = ~iIdentityHashCode4;
                int i87 = (-1117535456) + (((~((-476162867) | i86)) | (~((-251550579) | iIdentityHashCode4))) * 210) + (((~(iIdentityHashCode4 | (-268541953))) | (~(i86 | (-43929665)))) * 210) + 1216995253;
                int i88 = (i87 << 13) ^ i87;
                int i89 = i88 ^ (i88 >>> 17);
                ((int[]) objArr6[3])[0] = i89 ^ (i89 << 5);
                objArr3 = objArr3;
            }
        } else {
            if (str != null) {
                length2 = str.length();
            } else {
                length2 = 0;
            }
            Object[] objArr48 = new Object[i11];
            objArr48[1] = 1216995253;
            objArr48[0] = Integer.valueOf(length2);
            Object[] objArr49 = new Object[1];
            r((byte) (View.combineMeasuredStates(0, 0) + 17), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 48, "\u00110\u0014(,  ,* &\u0003\r(\u001f\u0002,\u001f'0㘊㘊\u0002\u001f\"%\n+\u0012/\u0015\u0019(\u0006\n\u0003\u001c\u0010+\u0003\u0018\u0010'\u0004\u0017 \u0004\u0018", objArr49);
            Class<?> cls13 = Class.forName(((String) objArr49[0]).intern());
            byte[] bArr5 = $$d;
            Object[] objArr410 = new Object[1];
            p(bArr5[556], bArr5[22], (short) 77, objArr410);
            String str28 = (String) objArr410[0];
            Class cls14 = Integer.TYPE;
            objArr6 = (Object[]) cls13.getMethod(str28, cls14, cls14).invoke(null, objArr48);
            objE3 = e.e(1255597248);
            if (objE3 == null) {
                int i810 = (ExpandableListView.getPackedPositionForChild(0, 0) > r4 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == r4 ? 0 : -1)) + 1106;
                int maximumDrawingCacheSize2 = (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 18;
                char deadChar3 = (char) (3186 - KeyEvent.getDeadChar(0, 0));
                byte b310 = (byte) 0;
                byte b311 = b310;
                Object[] objArr411 = new Object[1];
                l(b310, b311, b311, objArr411);
                objE3 = e.a(i810, maximumDrawingCacheSize2, deadChar3, -323822119, false, (String) objArr411[0], null);
            }
            ((Field) objE3).set(null, objArr6);
            Long lValueOf7 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
            objE4 = e.e(1250056122);
            if (objE4 == null) {
                int iMakeMeasureSpec2 = 1105 - View.MeasureSpec.makeMeasureSpec(0, 0);
                int iIndexOf5 = 17 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0');
                char jumpTapTimeout6 = (char) ((ViewConfiguration.getJumpTapTimeout() >> 16) + 3186);
                byte b312 = (byte) 0;
                byte b313 = b312;
                Object[] objArr412 = new Object[1];
                l(b312, b313, (byte) (b313 | 6), objArr412);
                objE4 = e.a(iMakeMeasureSpec2, iIndexOf5, jumpTapTimeout6, -320442717, false, (String) objArr412[0], null);
            }
            ((Field) objE4).set(null, lValueOf7);
        }
        int i90 = ((int[]) objArr6[1])[0];
        int i91 = ((int[]) objArr6[0])[0];
        if (i91 != i90) {
            new ArrayList().add((String) objArr6[2]);
            throw new RuntimeException(String.valueOf(i91));
        }
        Object[] objArr50 = {new int[]{i}, new int[]{i}, str, new int[1]};
        int i92 = ((int[]) objArr6[3])[0];
        int i93 = ((int[]) objArr6[0])[0];
        int i94 = ((int[]) objArr6[1])[0];
        String str29 = (String) objArr6[2];
        int iMyPid2 = Process.myPid();
        int i95 = ~iMyPid2;
        int i96 = ~((-557046987) | i95);
        int i97 = ~((-170666459) | iMyPid2);
        int i98 = i92 + (-1095689144) + ((i96 | i97) * 1150) + (((~(170666458 | i95)) | i97) * (-575)) + (((~(iMyPid2 | (-557046987))) | (~(i95 | 557046986))) * 575);
        int i99 = (i98 << 13) ^ i98;
        int i100 = i99 ^ (i99 >>> 17);
        ((int[]) objArr50[3])[0] = i100 ^ (i100 << 5);
        Object objE22 = e.e(1249132601);
        if (objE22 == null) {
            int packedPositionType = ExpandableListView.getPackedPositionType(0L) + 1105;
            int iRed2 = Color.red(0) + 18;
            char cIndexOf2 = (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 3187);
            byte b40 = (byte) 0;
            byte b41 = b40;
            Object[] objArr51 = new Object[1];
            l(b40, b41, (byte) (b41 | 7), objArr51);
            objE22 = e.a(packedPositionType, iRed2, cIndexOf2, -334464736, false, (String) objArr51[0], null);
        }
        long j10 = ((Field) objE22).getLong(null);
        if (j10 != -1) {
            int i101 = n + 119;
            f = i101 % 128;
            if (i101 % 2 == 0 ? j10 + 1918 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue() : (j10 & 1918) < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                Object[] objArr52 = new Object[1];
                k(null, 127 - (Process.myTid() >> 22), null, "\u0083\u0081\u008c\u0084\u0097\u0096\u008a\u008b\u0086\u0095\u0086\u008b\u0090\u0094\u0087\u0092\u0092\u0081\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081", objArr52);
                Class<?> cls15 = Class.forName(((String) objArr52[0]).intern());
                Object[] objArr53 = new Object[1];
                k(null, TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 128, null, "\u0082\u0085\u0086\u008b\u0081\u0090\u0086\u008f\u0092\u0092\u0094\u008b\u0082\u008c\u0084\u0084\u0098\u0090", objArr53);
                applicationContext2 = (Context) cls15.getMethod(((String) objArr53[0]).intern(), null).invoke(null, null);
                if (applicationContext2 != null) {
                    i5 = f + 119;
                    n = i5 % 128;
                    if (i5 % 2 == 0) {
                        int i102 = 71 / 0;
                        if (applicationContext2 instanceof ContextWrapper) {
                            if (((ContextWrapper) applicationContext2).getBaseContext() != null) {
                                applicationContext2 = null;
                            }
                        }
                    } else if (applicationContext2 instanceof ContextWrapper) {
                        if (((ContextWrapper) applicationContext2).getBaseContext() != null) {
                            applicationContext2 = null;
                        }
                    }
                    applicationContext2 = applicationContext2.getApplicationContext();
                }
                if (str != null) {
                    length3 = str.length();
                } else {
                    length3 = 0;
                }
                Object[] objArr54 = {applicationContext2, Integer.valueOf(length3), -1750310289};
                Object[] objArr55 = new Object[1];
                k(null, (ViewConfiguration.getScrollDefaultDelay() >> 16) + SignalFilter.MAX_RSSI, null, "\u0084\u008c\u0088\u0084\u0081\u009a£\u0081\u008b\u0085\u0098¢\u008a\u0084\u0085\u008d\u008c¡\u0087\u0082\u0086\u0081\u008d\u0085\u0083\u0087\u0088\u0088\u008c\u0090\u0090\u0081\u0087\u0088\u0085\u008c\u0088\u0087\u008a\u0085\u008f\u0099\u0081\u0081\u0088\u0088\u0081\u0087\u008d\u0085\u0090", objArr55);
                Class<?> cls16 = Class.forName(((String) objArr55[0]).intern());
                byte[] bArr6 = $$d;
                Object[] objArr56 = new Object[1];
                p(bArr6[556], bArr6[22], (short) 77, objArr56);
                String str30 = (String) objArr56[0];
                Object[] objArr57 = new Object[1];
                q(new int[]{0, 23, 0, 8}, true, "\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000", objArr57);
                Class<?> cls17 = Class.forName((String) objArr57[0]);
                Class cls18 = Integer.TYPE;
                objArr7 = (Object[]) cls16.getMethod(str30, cls17, cls18, cls18).invoke(null, objArr54);
                if (applicationContext2 != null) {
                    i4 = f + 83;
                    n = i4 % 128;
                    try {
                        if (i4 % 2 == 0) {
                            objE7 = e.e(1251903164);
                            if (objE7 == null) {
                                int mode2 = View.MeasureSpec.getMode(0) + 1105;
                                int keyRepeatDelay = (ViewConfiguration.getKeyRepeatDelay() >> 16) + 18;
                                char c13 = (char) (3187 - (SystemClock.uptimeMillis() > r4 ? 1 : (SystemClock.uptimeMillis() == r4 ? 0 : -1)));
                                byte b42 = (byte) 0;
                                Object[] objArr58 = new Object[1];
                                l(b42, b42, (byte) $$a.length, objArr58);
                                objE7 = e.a(mode2, keyRepeatDelay, c13, -319111259, false, (String) objArr58[0], null);
                            }
                            ((Field) objE7).set(null, objArr7);
                            lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, new Class[1]).invoke(null, new Object[1])).longValue());
                            objE6 = e.e(1249132601);
                            if (objE6 == null) {
                                doubleTapTimeout = 1104 - (ExpandableListView.getPackedPositionForChild(0, 0) > r4 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == r4 ? 0 : -1));
                                iIndexOf = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 19;
                                doubleTapTimeout2 = (char) (3185 - ((byte) KeyEvent.getModifierMetaStateMask()));
                                byte b43 = (byte) 0;
                                byte b44 = b43;
                                Object[] objArr59 = new Object[1];
                                l(b43, b44, (byte) (b44 | 7), objArr59);
                                obj = objArr59[0];
                                objE6 = e.a(doubleTapTimeout, iIndexOf, doubleTapTimeout2, -334464736, false, (String) obj, null);
                            }
                        } else {
                            objE5 = e.e(1251903164);
                            if (objE5 == null) {
                                int mode3 = View.MeasureSpec.getMode(0) + 1105;
                                int absoluteGravity2 = Gravity.getAbsoluteGravity(0, 0) + 18;
                                char keyRepeatTimeout = (char) ((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 3186);
                                byte b45 = (byte) 0;
                                Object[] objArr60 = new Object[1];
                                l(b45, b45, (byte) $$a.length, objArr60);
                                objE5 = e.a(mode3, absoluteGravity2, keyRepeatTimeout, -319111259, false, (String) objArr60[0], null);
                            }
                            ((Field) objE5).set(null, objArr7);
                            lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                            objE6 = e.e(1249132601);
                            if (objE6 == null) {
                                doubleTapTimeout = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 1105;
                                iIndexOf = 17 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0);
                                doubleTapTimeout2 = (char) ((ViewConfiguration.getDoubleTapTimeout() >> 16) + 3186);
                                byte b46 = (byte) 0;
                                byte b47 = b46;
                                Object[] objArr61 = new Object[1];
                                l(b46, b47, (byte) (b47 | 7), objArr61);
                                obj = objArr61[0];
                                objE6 = e.a(doubleTapTimeout, iIndexOf, doubleTapTimeout2, -334464736, false, (String) obj, null);
                            }
                        }
                        ((Field) objE6).set(null, lValueOf);
                    } catch (Exception unused5) {
                        throw new RuntimeException();
                    }
                }
                objArr8 = objArr7;
            } else {
                Object objE23 = e.e(1251903164);
                if (objE23 == null) {
                    int iAxisFromString2 = MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 1106;
                    int i103 = 18 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                    char doubleTapTimeout4 = (char) (3186 - (ViewConfiguration.getDoubleTapTimeout() >> 16));
                    byte b48 = (byte) 0;
                    Object[] objArr62 = new Object[1];
                    l(b48, b48, (byte) $$a.length, objArr62);
                    objE23 = e.a(iAxisFromString2, i103, doubleTapTimeout4, -319111259, false, (String) objArr62[0], null);
                }
                Object[] objArr63 = (Object[]) ((Field) objE23).get(null);
                objArr8 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                int i104 = ((int[]) objArr63[0])[0];
                int i105 = ((int[]) objArr63[1])[0];
                String str31 = (String) objArr63[2];
                int iElapsedRealtime2 = (int) SystemClock.elapsedRealtime();
                int i106 = ~iElapsedRealtime2;
                int i107 = (((1380179946 + (((~(238543577 | i106)) | 285737218) * (-108))) + (((~(i106 | 489169867)) | ((~((-489169868) | iElapsedRealtime2)) | 35110928)) * 54)) + ((iElapsedRealtime2 | 35110928) * 54)) - 1750310289;
                int i108 = (i107 << 13) ^ i107;
                int i109 = i108 ^ (i108 >>> 17);
                ((int[]) objArr8[3])[0] = i109 ^ (i109 << 5);
            }
        } else {
            Object[] objArr510 = new Object[1];
            k(null, 127 - (Process.myTid() >> 22), null, "\u0083\u0081\u008c\u0084\u0097\u0096\u008a\u008b\u0086\u0095\u0086\u008b\u0090\u0094\u0087\u0092\u0092\u0081\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081", objArr510);
            Class<?> cls19 = Class.forName(((String) objArr510[0]).intern());
            Object[] objArr511 = new Object[1];
            k(null, TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 128, null, "\u0082\u0085\u0086\u008b\u0081\u0090\u0086\u008f\u0092\u0092\u0094\u008b\u0082\u008c\u0084\u0084\u0098\u0090", objArr511);
            applicationContext2 = (Context) cls19.getMethod(((String) objArr511[0]).intern(), null).invoke(null, null);
            if (applicationContext2 != null) {
                i5 = f + 119;
                n = i5 % 128;
                if (i5 % 2 == 0) {
                    int i1010 = 71 / 0;
                    if (applicationContext2 instanceof ContextWrapper) {
                        if (((ContextWrapper) applicationContext2).getBaseContext() != null) {
                            applicationContext2 = null;
                        }
                    }
                } else if (applicationContext2 instanceof ContextWrapper) {
                    if (((ContextWrapper) applicationContext2).getBaseContext() != null) {
                        applicationContext2 = null;
                    }
                }
                applicationContext2 = applicationContext2.getApplicationContext();
            }
            if (str != null) {
                length3 = str.length();
            } else {
                length3 = 0;
            }
            Object[] objArr512 = {applicationContext2, Integer.valueOf(length3), -1750310289};
            Object[] objArr513 = new Object[1];
            k(null, (ViewConfiguration.getScrollDefaultDelay() >> 16) + SignalFilter.MAX_RSSI, null, "\u0084\u008c\u0088\u0084\u0081\u009a£\u0081\u008b\u0085\u0098¢\u008a\u0084\u0085\u008d\u008c¡\u0087\u0082\u0086\u0081\u008d\u0085\u0083\u0087\u0088\u0088\u008c\u0090\u0090\u0081\u0087\u0088\u0085\u008c\u0088\u0087\u008a\u0085\u008f\u0099\u0081\u0081\u0088\u0088\u0081\u0087\u008d\u0085\u0090", objArr513);
            Class<?> cls110 = Class.forName(((String) objArr513[0]).intern());
            byte[] bArr7 = $$d;
            Object[] objArr514 = new Object[1];
            p(bArr7[556], bArr7[22], (short) 77, objArr514);
            String str32 = (String) objArr514[0];
            Object[] objArr515 = new Object[1];
            q(new int[]{0, 23, 0, 8}, true, "\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000", objArr515);
            Class<?> cls111 = Class.forName((String) objArr515[0]);
            Class cls112 = Integer.TYPE;
            objArr7 = (Object[]) cls110.getMethod(str32, cls111, cls112, cls112).invoke(null, objArr512);
            if (applicationContext2 != null) {
                i4 = f + 83;
                n = i4 % 128;
                if (i4 % 2 == 0) {
                    objE7 = e.e(1251903164);
                    if (objE7 == null) {
                        int mode4 = View.MeasureSpec.getMode(0) + 1105;
                        int keyRepeatDelay2 = (ViewConfiguration.getKeyRepeatDelay() >> 16) + 18;
                        char c14 = (char) (3187 - (SystemClock.uptimeMillis() > r4 ? 1 : (SystemClock.uptimeMillis() == r4 ? 0 : -1)));
                        byte b49 = (byte) 0;
                        Object[] objArr516 = new Object[1];
                        l(b49, b49, (byte) $$a.length, objArr516);
                        objE7 = e.a(mode4, keyRepeatDelay2, c14, -319111259, false, (String) objArr516[0], null);
                    }
                    ((Field) objE7).set(null, objArr7);
                    lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, new Class[1]).invoke(null, new Object[1])).longValue());
                    objE6 = e.e(1249132601);
                    if (objE6 == null) {
                        doubleTapTimeout = 1104 - (ExpandableListView.getPackedPositionForChild(0, 0) > r4 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == r4 ? 0 : -1));
                        iIndexOf = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 19;
                        doubleTapTimeout2 = (char) (3185 - ((byte) KeyEvent.getModifierMetaStateMask()));
                        byte b410 = (byte) 0;
                        byte b411 = b410;
                        Object[] objArr517 = new Object[1];
                        l(b410, b411, (byte) (b411 | 7), objArr517);
                        obj = objArr517[0];
                        objE6 = e.a(doubleTapTimeout, iIndexOf, doubleTapTimeout2, -334464736, false, (String) obj, null);
                    }
                } else {
                    objE5 = e.e(1251903164);
                    if (objE5 == null) {
                        int mode5 = View.MeasureSpec.getMode(0) + 1105;
                        int absoluteGravity3 = Gravity.getAbsoluteGravity(0, 0) + 18;
                        char keyRepeatTimeout2 = (char) ((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 3186);
                        byte b412 = (byte) 0;
                        Object[] objArr64 = new Object[1];
                        l(b412, b412, (byte) $$a.length, objArr64);
                        objE5 = e.a(mode5, absoluteGravity3, keyRepeatTimeout2, -319111259, false, (String) objArr64[0], null);
                    }
                    ((Field) objE5).set(null, objArr7);
                    lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    objE6 = e.e(1249132601);
                    if (objE6 == null) {
                        doubleTapTimeout = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 1105;
                        iIndexOf = 17 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0);
                        doubleTapTimeout2 = (char) ((ViewConfiguration.getDoubleTapTimeout() >> 16) + 3186);
                        byte b413 = (byte) 0;
                        byte b414 = b413;
                        Object[] objArr65 = new Object[1];
                        l(b413, b414, (byte) (b414 | 7), objArr65);
                        obj = objArr65[0];
                        objE6 = e.a(doubleTapTimeout, iIndexOf, doubleTapTimeout2, -334464736, false, (String) obj, null);
                    }
                }
                ((Field) objE6).set(null, lValueOf);
            }
            objArr8 = objArr7;
        }
        int i110 = ((int[]) objArr8[1])[0];
        int i111 = ((int[]) objArr8[0])[0];
        if (i111 == i110) {
            f = (n + 83) % 128;
            objArr9 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
            int i112 = ((int[]) objArr8[3])[0];
            int i113 = ((int[]) objArr8[0])[0];
            int i114 = ((int[]) objArr8[1])[0];
            String str33 = (String) objArr8[2];
            int iIdentityHashCode5 = System.identityHashCode(this);
            int i115 = ~iIdentityHashCode5;
            int i116 = i112 + 54446887 + (((~((-622823628) | i115)) | (~(iIdentityHashCode5 | 104889817))) * 333) + (((~(iIdentityHashCode5 | (-622823628))) | (~(i115 | 104889817))) * 333);
            int i117 = (i116 << 13) ^ i116;
            int i118 = i117 ^ (i117 >>> 17);
            ((int[]) objArr9[3])[0] = i118 ^ (i118 << 5);
            c5 = 0;
        } else {
            Toast.makeText((Context) null, i111 / (((i111 - 1) * i111) % 2), 0).show();
            Object[] objArr66 = {new int[]{i}, new int[]{i}, str, new int[1]};
            int i119 = ((int[]) objArr8[3])[0];
            int i120 = ((int[]) objArr8[0])[0];
            int i121 = ((int[]) objArr8[1])[0];
            String str34 = (String) objArr8[2];
            int i122 = (int) Runtime.getRuntime().totalMemory();
            int i123 = i119 + (-543354588) + (((~((-60819495) | (~i122))) | (~(666893950 | i122))) * (-272)) + (((~((-61504103) | i122)) | 684608) * (-272)) + (((~(i122 | 61504102)) | 666209342) * 272);
            int i124 = (i123 << 13) ^ i123;
            int i125 = i124 ^ (i124 >>> 17);
            c5 = 0;
            ((int[]) objArr66[3])[0] = i125 ^ (i125 << 5);
            objArr9 = objArr66;
        }
        Object[] objArr67 = new Object[1];
        k(null, 127 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), null, "¥¤", objArr67);
        String strIntern3 = ((String) objArr67[c5]).intern();
        Object[] objArr68 = new Object[1];
        k(null, (ViewConfiguration.getEdgeSlop() >> 16) + SignalFilter.MAX_RSSI, null, "\u0084\u008c\u0086\u009e\u0086\u008b\u0082\u008c\u0083\u0086", objArr68);
        String strConcat = strIntern3.concat(((String) objArr68[c5]).intern());
        int i126 = ((int[]) objArr5[3])[c5];
        int i127 = i126 * i126;
        int i128 = -(1057681181 * i126);
        int i129 = (i127 & i128) + (i127 | i128);
        int i130 = -(i126 * 1531083591);
        int i131 = ((i129 | i130) << 1) - (i130 ^ i129);
        int i132 = ((i131 | 1595391428) << 1) - (1595391428 ^ i131);
        int i133 = i132 >> 26;
        int i134 = (i132 - (~(((((i133 | SignalFilter.MIN_RSSI) << 1) - (i133 ^ SignalFilter.MIN_RSSI)) / 64) + 1))) - 1;
        int i135 = i132 >> 28;
        int i136 = ((i135 & (-31)) + (i135 | (-31))) / 16;
        int i137 = -(i134 ^ ((i136 & 1) + (i136 | 1)));
        int i138 = (i137 ^ 6) + ((i137 & 6) << 1);
        int i139 = i138 >> 20;
        int i140 = ((i139 & (-8191)) + (i139 | (-8191))) / RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT;
        int i141 = 865908 / (((-((((i140 | 1) << 1) - (i140 ^ 1)) + 1)) & i138) * 359);
        int i142 = ((int[]) objArr50[3])[0];
        int i143 = i142 * i142;
        int i144 = -(1578315912 * i142);
        int i145 = ((i143 | i144) << 1) - (i143 ^ i144);
        int i146 = -(i142 * (-123888094));
        int i147 = ((i145 | i146) << 1) - (i146 ^ i145);
        int i148 = (i147 & (-1037729223)) + ((-1037729223) | i147);
        int i149 = i148 >> 18;
        int i150 = (((i149 | (-32767)) << 1) - (i149 ^ (-32767))) / 16384;
        int i151 = ((i150 | 1) << 1) - (i150 ^ 1);
        int i152 = (i148 ^ i151) + ((i151 & i148) << 1);
        int i153 = ((i148 >> 15) - 262143) / 131072;
        int i154 = -(i152 ^ ((i153 & 1) + (i153 | 1)));
        int i155 = (i154 & 4) + (i154 | 4);
        Intrinsics.checkNotNullParameter(str, strConcat.substring(i141 + ((-2324800) / (((-((((i155 >> 27) - 63) / 32) + 2)) & i155) * 1453))));
        Object[] objArr69 = new Object[1];
        r((byte) (81 - (ViewConfiguration.getGlobalActionKeyTimeout() > r4 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r4 ? 0 : -1))), View.MeasureSpec.makeMeasureSpec(0, 0) + 12, "㗻㗻\u0014\u001e\u0017\u000f\u001c\u0006\u0017\t\u001e\u0014", objArr69);
        String strIntern4 = ((String) objArr69[0]).intern();
        Object[] objArr70 = new Object[1];
        k(null, 126 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'), null, "\u0088\u008c\u008b\u008a\u0099", objArr70);
        String strConcat2 = strIntern4.concat(((String) objArr70[0]).intern());
        int i156 = ((int[]) objArr19[2])[0];
        int i157 = i156 * i156;
        int i158 = -(443533855 * i156);
        int i159 = (((i157 & i158) + (i157 | i158)) - (~(-(i156 * 473928133)))) - 1;
        int i160 = (i159 ^ (-1129514812)) + (((-1129514812) & i159) << 1);
        int i161 = i160 >> 29;
        int i162 = (((i161 ^ (-15)) + ((i161 & (-15)) << 1)) / 8) + 1;
        int i163 = (-((((i161 - 15) / 8) + 1) ^ (((i160 | i162) << 1) - (i160 ^ i162)))) + 6;
        int i164 = i163 >> 22;
        int i165 = (((i164 & (-2047)) + (i164 | (-2047))) / 1024) + 1;
        int i166 = 3733686 / ((i163 & (-((i165 ^ 1) + ((i165 & 1) << 1)))) * 1903);
        int i167 = ((int[]) objArr3[c2])[0];
        int i168 = ((i167 * i167) - (~(-(491139820 * i167)))) - 1;
        int i169 = -(i167 * 227651272);
        int i170 = ((i168 | i169) << 1) - (i169 ^ i168);
        int i171 = (i170 & (-53118556)) + ((-53118556) | i170);
        int i172 = ((i171 >> 16) - 131071) / 65536;
        int i173 = (i171 - (~((i172 & 1) + (i172 | 1)))) - 1;
        int i174 = i171 >> 19;
        int i175 = ((i174 & (-16383)) + (i174 | (-16383))) / 8192;
        int i176 = -(i173 ^ (((i175 | 1) << 1) - (i175 ^ 1)));
        int i177 = ((i176 | 9) << 1) - (i176 ^ 9);
        int i178 = i177 >> 19;
        int i179 = (((i178 & (-16383)) + (i178 | (-16383))) / 8192) + 1;
        int i180 = i166 + (8493579 / (((-(((i179 | 1) << 1) - (i179 ^ 1))) & i177) * 1719));
        int i181 = ((int[]) objArr9[3])[0];
        int i182 = i181 * i181;
        int i183 = -(638902886 * i181);
        int i184 = (i182 & i183) + (i182 | i183);
        int i185 = -(i181 * (-1033604584));
        int i186 = (i184 ^ i185) + ((i185 & i184) << 1);
        int i187 = ((i186 | 1455405953) << 1) - (1455405953 ^ i186);
        int i188 = i187 >> 22;
        int i189 = ((i188 ^ (-2047)) + ((i188 & (-2047)) << 1)) / 1024;
        int i190 = (i189 ^ 1) + ((i189 & 1) << 1);
        int i191 = ((i187 | i190) << 1) - (i190 ^ i187);
        int i192 = i187 >> 16;
        int i193 = (((-131071) ^ i192) + ((i192 & (-131071)) << 1)) / 65536;
        int i194 = (-((((i193 | 1) << 1) - (i193 ^ 1)) ^ i191)) + 7;
        int i195 = i194 >> 28;
        int i196 = ((i195 ^ (-31)) + ((i195 & (-31)) << 1)) / 16;
        int i197 = ((i196 | 1) << 1) - (i196 ^ 1);
        Intrinsics.checkNotNullParameter(bArr, strConcat2.substring(i180 + ((-6900768) / ((i194 & (-((i197 ^ 1) + ((i197 & 1) << 1)))) * 1141))));
        try {
            try {
                KeyProtection keyProtectionBuild = new KeyProtection.Builder(4).setRandomizedEncryptionRequired(false).build();
                Intrinsics.checkNotNullExpressionValue(keyProtectionBuild, ResidentOffersDataFactory.EMPTY_STRING);
                Object[] objArr71 = new Object[1];
                r((byte) (116 - (ViewConfiguration.getEdgeSlop() >> 16)), ExpandableListView.getPackedPositionType(r4) + 8, "\u000f\u00140\u0012\u0000\u0013\u001e\u0001", objArr71);
                this.c.setEntry(str, new KeyStore.SecretKeyEntry(new SecretKeySpec(bArr, ((String) objArr71[0]).intern())), keyProtectionBuild);
                return true;
            } catch (KeyStoreException unused6) {
                return false;
            }
        } catch (KeyStoreException unused7) {
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x08af  */
    /* JADX WARN: Code duplicated, block: B:105:0x0909  */
    /* JADX WARN: Code duplicated, block: B:106:0x0941  */
    /* JADX WARN: Code duplicated, block: B:132:0x0b8d  */
    /* JADX WARN: Code duplicated, block: B:134:0x0b91  */
    /* JADX WARN: Code duplicated, block: B:138:0x0b9d  */
    /* JADX WARN: Code duplicated, block: B:140:0x0ba3  */
    /* JADX WARN: Code duplicated, block: B:142:0x0baa  */
    /* JADX WARN: Code duplicated, block: B:145:0x0c20  */
    /* JADX WARN: Code duplicated, block: B:147:0x0c31  */
    /* JADX WARN: Code duplicated, block: B:152:0x0c8b  */
    /* JADX WARN: Code duplicated, block: B:158:0x0ce3  */
    /* JADX WARN: Code duplicated, block: B:159:0x0d4f  */
    /* JADX WARN: Code duplicated, block: B:15:0x0194  */
    /* JADX WARN: Code duplicated, block: B:162:0x0dd6  */
    /* JADX WARN: Code duplicated, block: B:165:0x0e18  */
    /* JADX WARN: Code duplicated, block: B:171:0x0edd  */
    /* JADX WARN: Code duplicated, block: B:173:0x0ee0  */
    /* JADX WARN: Code duplicated, block: B:174:0x0ee5  */
    /* JADX WARN: Code duplicated, block: B:177:0x0f01 A[Catch: all -> 0x1358, TryCatch #3 {all -> 0x1358, blocks: (B:175:0x0ee6, B:177:0x0f01, B:178:0x0f3c, B:19:0x01a2, B:21:0x01be, B:23:0x01fd), top: B:220:0x01a2 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x019c  */
    /* JADX WARN: Code duplicated, block: B:181:0x0f4e  */
    /* JADX WARN: Code duplicated, block: B:186:0x0fa9  */
    /* JADX WARN: Code duplicated, block: B:18:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:190:0x0ff1  */
    /* JADX WARN: Code duplicated, block: B:191:0x105b  */
    /* JADX WARN: Code duplicated, block: B:21:0x01be A[Catch: all -> 0x1358, TryCatch #3 {all -> 0x1358, blocks: (B:175:0x0ee6, B:177:0x0f01, B:178:0x0f3c, B:19:0x01a2, B:21:0x01be, B:23:0x01fd), top: B:220:0x01a2 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:26:0x020f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0266  */
    /* JADX WARN: Code duplicated, block: B:32:0x029c  */
    /* JADX WARN: Code duplicated, block: B:93:0x083a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x083c  */
    /* JADX WARN: Code duplicated, block: B:96:0x084b  */
    public final void e(@NotNull String str) throws Throwable {
        int i2;
        int i3;
        int length;
        Object objE;
        Object[] objArr;
        Object objE2;
        Object objE3;
        Object[] objArr2;
        Object[] objArr3;
        int length2;
        Object[] objArr4;
        Object objE4;
        Object objE5;
        int i4;
        long j2;
        int i5;
        Object[] objArr5;
        int i10;
        int i11;
        Object[] objArr6;
        int i12;
        Object objE6;
        long j3;
        int length3;
        Object objE7;
        Object objE8;
        Object objE9;
        Object[] objArr7;
        int i13;
        int i14;
        Object[] objArr8;
        char c2;
        Context applicationContext;
        int length4;
        Object objE10;
        Object objE11;
        Object[] objArr9 = new Object[1];
        k(null, 127 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), null, "\u0091\u0090\u0085\u008f\u008e\u008d\u008c\u008b\u0088\u008a\u0089\u0087\u0088\u0085\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081", objArr9);
        String strIntern = ((String) objArr9[0]).intern();
        Object[] objArr10 = new Object[1];
        k(null, 126 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), null, "\u008c\u008d\u0086\u008b\u008f\u0081\u008c\u0093\u0083\u008c\u0088\u0092\u0081\u008f\u008c", objArr10);
        String strIntern2 = ((String) objArr10[0]).intern();
        Object objE12 = e.e(-985596756);
        float f2 = 0.0f;
        if (objE12 == null) {
            int i15 = (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1217;
            int i16 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 19;
            char edgeSlop = (char) (ViewConfiguration.getEdgeSlop() >> 16);
            byte b2 = (byte) 0;
            byte b3 = b2;
            Object[] objArr11 = new Object[1];
            l(b2, b3, (byte) (b3 | 8), objArr11);
            objE12 = e.a(i15, i16, edgeSlop, 1663354293, false, (String) objArr11[0], null);
        }
        long j4 = ((Field) objE12).getLong(null);
        int i17 = 4;
        int i18 = 3;
        if (j4 != -1) {
            f = (n + 113) % 128;
            if (j4 + 1879 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                Object objE13 = e.e(-981902672);
                if (objE13 == null) {
                    int size = 1217 - View.MeasureSpec.getSize(0);
                    int iIndexOf = 18 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0');
                    char pressedStateDuration = (char) (ViewConfiguration.getPressedStateDuration() >> 16);
                    byte b4 = (byte) 0;
                    i2 = 2;
                    i3 = 8;
                    Object[] objArr12 = new Object[1];
                    l(b4, b4, (byte) $$a.length, objArr12);
                    objE13 = e.a(size, iIndexOf, pressedStateDuration, 1662870441, false, (String) objArr12[0], null);
                } else {
                    i2 = 2;
                    i3 = 8;
                }
                Object[] objArr13 = (Object[]) ((Field) objE13).get(null);
                objArr = new Object[10];
                objArr[4] = new int[]{i};
                objArr[i3] = new int[]{i};
                objArr[9] = new int[1];
                int i19 = ((int[]) objArr13[4])[0];
                int i20 = ((int[]) objArr13[i3])[0];
                String str2 = (String) objArr13[5];
                String str3 = (String) objArr13[3];
                String str4 = (String) objArr13[7];
                String str5 = (String) objArr13[1];
                String str6 = (String) objArr13[0];
                String str7 = (String) objArr13[6];
                String str8 = (String) objArr13[i2];
                objArr[5] = str2;
                objArr[3] = str3;
                objArr[7] = str4;
                objArr[1] = str5;
                objArr[0] = str6;
                objArr[6] = str7;
                objArr[i2] = str8;
                int iIdentityHashCode = System.identityHashCode(this);
                int i21 = ~iIdentityHashCode;
                int i22 = 56840226 + (((~(585022039 | i21)) | 402654248) * 184) + ((iIdentityHashCode | 584329300) * (-184)) + ((~((-403346988) | i21)) * 184) + 716224351;
                int i23 = (i22 << 13) ^ i22;
                int i24 = i23 ^ (i23 >>> 17);
                ((int[]) objArr[9])[0] = i24 ^ (i24 << 5);
                i18 = 3;
                i17 = 4;
            } else {
                f2 = 0.0f;
                i2 = 2;
                i3 = 8;
                if (str != null) {
                    length = str.length();
                } else {
                    length = 0;
                }
                try {
                    Object[] objArr14 = {Integer.valueOf(length), 0, 716224351};
                    objE = e.e(249143945);
                    if (objE == null) {
                        int absoluteGravity = 1217 - Gravity.getAbsoluteGravity(0, 0);
                        int pressedStateDuration2 = (ViewConfiguration.getPressedStateDuration() >> 16) + 19;
                        char c3 = (char) ((SystemClock.uptimeMillis() > r8 ? 1 : (SystemClock.uptimeMillis() == r8 ? 0 : -1)) - 1);
                        byte b5 = (byte) 0;
                        byte b10 = b5;
                        Object[] objArr15 = new Object[1];
                        l(b5, b10, (byte) (b10 | 7), objArr15);
                        String str9 = (String) objArr15[0];
                        Class cls = Integer.TYPE;
                        objE = e.a(absoluteGravity, pressedStateDuration2, c3, -1463968880, false, str9, new Class[]{cls, cls, cls});
                    }
                    objArr = (Object[]) ((Method) objE).invoke(null, objArr14);
                    objE2 = e.e(-981902672);
                    if (objE2 == null) {
                        int iIndexOf2 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 1217;
                        int iMyTid = 19 - (Process.myTid() >> 22);
                        char packedPositionType = (char) ExpandableListView.getPackedPositionType(r8);
                        byte b11 = (byte) 0;
                        Object[] objArr16 = new Object[1];
                        l(b11, b11, (byte) $$a.length, objArr16);
                        objE2 = e.a(iIndexOf2, iMyTid, packedPositionType, 1662870441, false, (String) objArr16[0], null);
                    }
                    ((Field) objE2).set(null, objArr);
                    try {
                        Long lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        objE3 = e.e(-985596756);
                        if (objE3 == null) {
                            int iRed = Color.red(0) + 1217;
                            int longPressTimeout = (ViewConfiguration.getLongPressTimeout() >> 16) + 19;
                            char packedPositionChild = (char) (ExpandableListView.getPackedPositionChild(r8) + 1);
                            byte b12 = (byte) 0;
                            byte b13 = b12;
                            Object[] objArr17 = new Object[1];
                            l(b12, b13, (byte) (b13 | 8), objArr17);
                            objE3 = e.a(iRed, longPressTimeout, packedPositionChild, 1663354293, false, (String) objArr17[0], null);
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
            }
        } else {
            f2 = 0.0f;
            i2 = 2;
            i3 = 8;
            if (str != null) {
                length = str.length();
            } else {
                length = 0;
            }
            Object[] objArr18 = {Integer.valueOf(length), 0, 716224351};
            objE = e.e(249143945);
            if (objE == null) {
                int absoluteGravity2 = 1217 - Gravity.getAbsoluteGravity(0, 0);
                int pressedStateDuration3 = (ViewConfiguration.getPressedStateDuration() >> 16) + 19;
                char c4 = (char) ((SystemClock.uptimeMillis() > r8 ? 1 : (SystemClock.uptimeMillis() == r8 ? 0 : -1)) - 1);
                byte b14 = (byte) 0;
                byte b15 = b14;
                Object[] objArr19 = new Object[1];
                l(b14, b15, (byte) (b15 | 7), objArr19);
                String str10 = (String) objArr19[0];
                Class cls2 = Integer.TYPE;
                objE = e.a(absoluteGravity2, pressedStateDuration3, c4, -1463968880, false, str10, new Class[]{cls2, cls2, cls2});
            }
            objArr = (Object[]) ((Method) objE).invoke(null, objArr18);
            objE2 = e.e(-981902672);
            if (objE2 == null) {
                int iIndexOf3 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 1217;
                int iMyTid2 = 19 - (Process.myTid() >> 22);
                char packedPositionType2 = (char) ExpandableListView.getPackedPositionType(r8);
                byte b16 = (byte) 0;
                Object[] objArr110 = new Object[1];
                l(b16, b16, (byte) $$a.length, objArr110);
                objE2 = e.a(iIndexOf3, iMyTid2, packedPositionType2, 1662870441, false, (String) objArr110[0], null);
            }
            ((Field) objE2).set(null, objArr);
            Long lValueOf2 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
            objE3 = e.e(-985596756);
            if (objE3 == null) {
                int iRed2 = Color.red(0) + 1217;
                int longPressTimeout2 = (ViewConfiguration.getLongPressTimeout() >> 16) + 19;
                char packedPositionChild2 = (char) (ExpandableListView.getPackedPositionChild(r8) + 1);
                byte b17 = (byte) 0;
                byte b18 = b17;
                Object[] objArr111 = new Object[1];
                l(b17, b18, (byte) (b18 | 8), objArr111);
                objE3 = e.a(iRed2, longPressTimeout2, packedPositionChild2, 1663354293, false, (String) objArr111[0], null);
            }
            ((Field) objE3).set(null, lValueOf2);
        }
        int i25 = ((int[]) objArr[i3])[0];
        int i26 = ((int[]) objArr[i17])[0];
        if (i26 == i25) {
            objArr2 = new Object[10];
            objArr2[i17] = new int[]{i};
            objArr2[i3] = new int[]{i};
            objArr2[9] = new int[1];
            int i27 = ((int[]) objArr[9])[0];
            int i28 = ((int[]) objArr[i17])[0];
            int i29 = ((int[]) objArr[i3])[0];
            String str11 = (String) objArr[5];
            String str12 = (String) objArr[i18];
            String str13 = (String) objArr[7];
            String str14 = (String) objArr[1];
            String str15 = (String) objArr[0];
            String str16 = (String) objArr[6];
            String str17 = (String) objArr[i2];
            objArr2[5] = str11;
            objArr2[i18] = str12;
            objArr2[7] = str13;
            objArr2[1] = str14;
            objArr2[0] = str15;
            objArr2[6] = str16;
            objArr2[i2] = str17;
            int iIdentityHashCode2 = System.identityHashCode(this);
            int i30 = i27 + (((~(iIdentityHashCode2 | 350141380)) * 420) - 687847642) + (((~((~iIdentityHashCode2) | 350141380)) | 67801220) * 420);
            int i31 = (i30 << 13) ^ i30;
            int i32 = i31 ^ (i31 >>> 17);
            ((int[]) objArr2[9])[0] = i32 ^ (i32 << 5);
        } else {
            ArrayList arrayList = new ArrayList();
            arrayList.add((String) objArr[5]);
            arrayList.add((String) objArr[i18]);
            arrayList.add((String) objArr[7]);
            arrayList.add((String) objArr[1]);
            arrayList.add((String) objArr[0]);
            arrayList.add((String) objArr[6]);
            arrayList.add((String) objArr[i2]);
            Toast.makeText((Context) null, i26 / (((i26 - 1) * i26) % 2), 0).show();
            objArr2 = new Object[10];
            objArr2[i17] = new int[]{i};
            objArr2[i3] = new int[]{i};
            objArr2[9] = new int[1];
            int i33 = ((int[]) objArr[9])[0];
            int i34 = ((int[]) objArr[i17])[0];
            int i35 = ((int[]) objArr[i3])[0];
            String str18 = (String) objArr[5];
            String str19 = (String) objArr[i18];
            String str20 = (String) objArr[7];
            String str21 = (String) objArr[1];
            String str22 = (String) objArr[0];
            String str23 = (String) objArr[6];
            String str24 = (String) objArr[i2];
            objArr2[5] = str18;
            objArr2[i18] = str19;
            objArr2[7] = str20;
            objArr2[1] = str21;
            objArr2[0] = str22;
            objArr2[6] = str23;
            objArr2[i2] = str24;
            int startUptimeMillis = (int) Process.getStartUptimeMillis();
            int i36 = i33 + (-83037118) + ((~(970928097 | startUptimeMillis)) * (-301)) + (((~((-299773346) | startUptimeMillis)) | (~((~startUptimeMillis) | 688595681))) * (-301)) + (((~(startUptimeMillis | (-688595682))) | (-299773346)) * 301);
            int i37 = (i36 << 13) ^ i36;
            int i38 = i37 ^ (i37 >>> 17);
            ((int[]) objArr2[9])[0] = i38 ^ (i38 << 5);
        }
        Object objE14 = e.e(1248209080);
        if (objE14 == null) {
            int iRed3 = Color.red(0) + 1105;
            int i39 = 18 - (AudioTrack.getMinVolume() > f2 ? 1 : (AudioTrack.getMinVolume() == f2 ? 0 : -1));
            char capsMode = (char) (3186 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0));
            byte b19 = (byte) 0;
            byte b20 = b19;
            Object[] objArr20 = new Object[1];
            l(b19, b20, (byte) (b20 | 8), objArr20);
            objE14 = e.a(iRed3, i39, capsMode, -335408735, false, (String) objArr20[0], null);
        }
        long j5 = ((Field) objE14).getLong(null);
        if (j5 == -1 || j5 + 1896 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            Object[] objArr21 = new Object[1];
            k(null, (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + SignalFilter.MAX_RSSI, null, "\u0083\u0081\u008c\u0084\u0097\u0096\u008a\u008b\u0086\u0095\u0086\u008b\u0090\u0094\u0087\u0092\u0092\u0081\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081", objArr21);
            Class<?> cls3 = Class.forName(((String) objArr21[0]).intern());
            float f3 = f2;
            Object[] objArr22 = new Object[1];
            k(null, 127 - (TypedValue.complexToFraction(0, f3, f3) > f3 ? 1 : (TypedValue.complexToFraction(0, f3, f3) == f3 ? 0 : -1)), null, "\u0082\u0085\u0086\u008b\u0081\u0090\u0086\u008f\u0092\u0092\u0094\u008b\u0082\u008c\u0084\u0084\u0098\u0090", objArr22);
            Context applicationContext2 = (Context) cls3.getMethod(((String) objArr22[0]).intern(), null).invoke(null, null);
            if (applicationContext2 != null) {
                applicationContext2 = ((applicationContext2 instanceof ContextWrapper) && ((ContextWrapper) applicationContext2).getBaseContext() == null) ? null : applicationContext2.getApplicationContext();
            }
            int length5 = str != null ? str.length() : 0;
            f = (n + 35) % 128;
            try {
                Object[] objArr23 = new Object[4];
                objArr23[i18] = 711763504;
                objArr23[i2] = 0;
                objArr23[1] = Integer.valueOf(length5);
                objArr23[0] = applicationContext2;
                byte b21 = (byte) ($$e & 188);
                byte[] bArr = $$d;
                byte b22 = bArr[22];
                Object[] objArr24 = new Object[1];
                p(b21, b22, (short) (b22 | 336), objArr24);
                Class<?> cls4 = Class.forName((String) objArr24[0]);
                Object[] objArr25 = new Object[1];
                p(bArr[556], bArr[22], (short) 77, objArr25);
                String str25 = (String) objArr25[0];
                Object[] objArr26 = new Object[1];
                q(new int[]{0, 23, 0, i3}, true, "\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000", objArr26);
                Class<?> cls5 = Class.forName((String) objArr26[0]);
                Class cls6 = Integer.TYPE;
                objArr3 = (Object[]) cls4.getMethod(str25, cls5, cls6, cls6, cls6).invoke(null, objArr23);
                if (applicationContext2 != null) {
                    n = (f + 123) % 128;
                    Object objE15 = e.e(1250979643);
                    if (objE15 == null) {
                        int longPressTimeout3 = 1105 - (ViewConfiguration.getLongPressTimeout() >> 16);
                        int iBlue = 18 - Color.blue(0);
                        char cLastIndexOf = (char) (3185 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'));
                        byte b23 = (byte) 0;
                        byte b24 = b23;
                        Object[] objArr27 = new Object[1];
                        l(b23, b24, (byte) (b24 + 5), objArr27);
                        objE15 = e.a(longPressTimeout3, iBlue, cLastIndexOf, -319531486, false, (String) objArr27[0], null);
                    }
                    ((Field) objE15).set(null, objArr3);
                    try {
                        Long lValueOf3 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        Object objE16 = e.e(1248209080);
                        if (objE16 == null) {
                            int scrollDefaultDelay = 1105 - (ViewConfiguration.getScrollDefaultDelay() >> 16);
                            int iResolveSizeAndState = 18 - View.resolveSizeAndState(0, 0, 0);
                            char cIndexOf = (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 3187);
                            byte b25 = (byte) 0;
                            byte b26 = b25;
                            Object[] objArr28 = new Object[1];
                            l(b25, b26, (byte) (b26 | 8), objArr28);
                            objE16 = e.a(scrollDefaultDelay, iResolveSizeAndState, cIndexOf, -335408735, false, (String) objArr28[0], null);
                        }
                        ((Field) objE16).set(null, lValueOf3);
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
            Object objE17 = e.e(1250979643);
            if (objE17 == null) {
                int windowTouchSlop = (ViewConfiguration.getWindowTouchSlop() >> 8) + 1105;
                int pressedStateDuration4 = 18 - (ViewConfiguration.getPressedStateDuration() >> 16);
                char tapTimeout = (char) (3186 - (ViewConfiguration.getTapTimeout() >> 16));
                byte b27 = (byte) 0;
                byte b28 = b27;
                Object[] objArr29 = new Object[1];
                l(b27, b28, (byte) (b28 + 5), objArr29);
                objE17 = e.a(windowTouchSlop, pressedStateDuration4, tapTimeout, -319531486, false, (String) objArr29[0], null);
            }
            Object[] objArr30 = (Object[]) ((Field) objE17).get(null);
            objArr3 = new Object[i17];
            objArr3[0] = new int[]{i};
            objArr3[1] = new int[]{i};
            objArr3[i18] = new int[1];
            int i40 = ((int[]) objArr30[0])[0];
            int i41 = ((int[]) objArr30[1])[0];
            objArr3[i2] = (String) objArr30[i2];
            int iIdentityHashCode3 = System.identityHashCode(this);
            int i42 = ~iIdentityHashCode3;
            int i43 = ((((~(1034468335 | i42)) | (~((-10492577) | iIdentityHashCode3))) * 988) - 399625960) + (((~(iIdentityHashCode3 | 296262314)) | 738206021 | (~(i42 | (-10492577)))) * 988) + 711763504;
            int i44 = (i43 << 13) ^ i43;
            int i45 = i44 ^ (i44 >>> 17);
            ((int[]) objArr3[i18])[0] = i45 ^ (i45 << 5);
        }
        int i46 = ((int[]) objArr3[1])[0];
        int i47 = ((int[]) objArr3[0])[0];
        if (i47 != i46) {
            throw new RuntimeException(String.valueOf(i47));
        }
        Object[] objArr31 = new Object[4];
        objArr31[0] = new int[]{i};
        objArr31[1] = new int[]{i};
        objArr31[i18] = new int[1];
        int i48 = ((int[]) objArr3[i18])[0];
        int i49 = ((int[]) objArr3[0])[0];
        int i50 = ((int[]) objArr3[1])[0];
        objArr31[i2] = (String) objArr3[i2];
        int iIdentityHashCode4 = System.identityHashCode(this);
        int i51 = i48 + 474790404 + (((~(810681378 | iIdentityHashCode4)) | 77723997 | (~((-82967934) | iIdentityHashCode4))) * (-744)) + (((~iIdentityHashCode4) | 805437442) * 744) + ((iIdentityHashCode4 | (-77723998)) * 744);
        int i52 = (i51 << 13) ^ i51;
        int i53 = i52 ^ (i52 >>> 17);
        ((int[]) objArr31[i18])[0] = i53 ^ (i53 << 5);
        Object objE18 = e.e(1250056122);
        if (objE18 == null) {
            int keyRepeatTimeout = 1105 - (ViewConfiguration.getKeyRepeatTimeout() >> 16);
            int iLastIndexOf = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 19;
            char windowTouchSlop2 = (char) ((ViewConfiguration.getWindowTouchSlop() >> 8) + 3186);
            byte b29 = (byte) 0;
            byte b30 = b29;
            Object[] objArr32 = new Object[1];
            l(b29, b30, (byte) (b30 | 6), objArr32);
            objE18 = e.a(keyRepeatTimeout, iLastIndexOf, windowTouchSlop2, -320442717, false, (String) objArr32[0], null);
        }
        long j10 = ((Field) objE18).getLong(null);
        if (j10 != -1) {
            int i54 = f + 61;
            n = i54 % 128;
            if (i54 % 2 != 0 ? j10 + 2040 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue() : j10 / 2040 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                if (str != null) {
                    n = (f + 41) % 128;
                    length2 = str.length();
                } else {
                    length2 = 0;
                }
                Object[] objArr33 = new Object[i2];
                objArr33[1] = -768865769;
                objArr33[0] = Integer.valueOf(length2);
                Object[] objArr34 = new Object[1];
                r((byte) (TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 81), 50 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), "\u00110\u0014(,  ,* &\u0003\r(\u001f\u0002,\u001f'0㙊㙊\u0002\u001f\"%\u0006\u0013\u001a\u0015\u0016\u0002'\u0004 \u0004\u0011\u0005\u0002\u0004\u0017 \u0014\u0003\u0006\"\u001d\n\u0004\u0018", objArr34);
                Class<?> cls7 = Class.forName(((String) objArr34[0]).intern());
                byte[] bArr2 = $$d;
                Object[] objArr35 = new Object[1];
                p(bArr2[556], (byte) (-bArr2[5]), (short) 77, objArr35);
                String str26 = (String) objArr35[0];
                Class cls8 = Integer.TYPE;
                objArr4 = (Object[]) cls7.getMethod(str26, cls8, cls8).invoke(null, objArr33);
                objE4 = e.e(1255597248);
                if (objE4 == null) {
                    int tapTimeout2 = 1105 - (ViewConfiguration.getTapTimeout() >> 16);
                    int iAxisFromString = 17 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING);
                    char c5 = (char) (3187 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)));
                    byte b31 = (byte) 0;
                    byte b32 = b31;
                    Object[] objArr36 = new Object[1];
                    l(b31, b32, b32, objArr36);
                    objE4 = e.a(tapTimeout2, iAxisFromString, c5, -323822119, false, (String) objArr36[0], null);
                }
                ((Field) objE4).set(null, objArr4);
                try {
                    Long lValueOf4 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    objE5 = e.e(1250056122);
                    if (objE5 == null) {
                        int tapTimeout3 = 1105 - (ViewConfiguration.getTapTimeout() >> 16);
                        int modifierMetaStateMask = ((byte) KeyEvent.getModifierMetaStateMask()) + 19;
                        char size2 = (char) (View.MeasureSpec.getSize(0) + 3186);
                        byte b33 = (byte) 0;
                        byte b34 = b33;
                        i4 = 0;
                        Object[] objArr37 = new Object[1];
                        l(b33, b34, (byte) (b34 | 6), objArr37);
                        objE5 = e.a(tapTimeout3, modifierMetaStateMask, size2, -320442717, false, (String) objArr37[0], null);
                    } else {
                        i4 = 0;
                    }
                    ((Field) objE5).set(null, lValueOf4);
                } catch (Exception unused3) {
                    throw new RuntimeException();
                }
            } else {
                Object objE19 = e.e(1255597248);
                if (objE19 == null) {
                    int iArgb = 1105 - Color.argb(0, 0, 0, 0);
                    int i55 = 19 - (ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1));
                    char offsetBefore = (char) (3186 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0));
                    byte b35 = (byte) 0;
                    byte b36 = b35;
                    Object[] objArr38 = new Object[1];
                    l(b35, b36, b36, objArr38);
                    objE19 = e.a(iArgb, i55, offsetBefore, -323822119, false, (String) objArr38[0], null);
                }
                Object[] objArr39 = (Object[]) ((Field) objE19).get(null);
                objArr4 = new Object[4];
                objArr4[0] = new int[]{i};
                objArr4[1] = new int[]{i};
                objArr4[i18] = new int[1];
                int i56 = ((int[]) objArr39[0])[0];
                int i57 = ((int[]) objArr39[1])[0];
                objArr4[i2] = (String) objArr39[i2];
                int iIdentityHashCode5 = System.identityHashCode(this);
                int i58 = ~iIdentityHashCode5;
                int i59 = (((((~(i58 | (-152796179))) | ((~((-880509624) | i58)) | 1769490)) * (-397)) - 2069231108) + ((iIdentityHashCode5 | (-1029766822)) * 397)) - 768865769;
                int i60 = (i59 << 13) ^ i59;
                int i61 = i60 ^ (i60 >>> 17);
                ((int[]) objArr4[i18])[0] = i61 ^ (i61 << 5);
                i4 = 0;
            }
        } else {
            if (str != null) {
                n = (f + 41) % 128;
                length2 = str.length();
            } else {
                length2 = 0;
            }
            Object[] objArr310 = new Object[i2];
            objArr310[1] = -768865769;
            objArr310[0] = Integer.valueOf(length2);
            Object[] objArr311 = new Object[1];
            r((byte) (TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 81), 50 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), "\u00110\u0014(,  ,* &\u0003\r(\u001f\u0002,\u001f'0㙊㙊\u0002\u001f\"%\u0006\u0013\u001a\u0015\u0016\u0002'\u0004 \u0004\u0011\u0005\u0002\u0004\u0017 \u0014\u0003\u0006\"\u001d\n\u0004\u0018", objArr311);
            Class<?> cls9 = Class.forName(((String) objArr311[0]).intern());
            byte[] bArr3 = $$d;
            Object[] objArr312 = new Object[1];
            p(bArr3[556], (byte) (-bArr3[5]), (short) 77, objArr312);
            String str27 = (String) objArr312[0];
            Class cls10 = Integer.TYPE;
            objArr4 = (Object[]) cls9.getMethod(str27, cls10, cls10).invoke(null, objArr310);
            objE4 = e.e(1255597248);
            if (objE4 == null) {
                int tapTimeout4 = 1105 - (ViewConfiguration.getTapTimeout() >> 16);
                int iAxisFromString2 = 17 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING);
                char c10 = (char) (3187 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)));
                byte b37 = (byte) 0;
                byte b38 = b37;
                Object[] objArr313 = new Object[1];
                l(b37, b38, b38, objArr313);
                objE4 = e.a(tapTimeout4, iAxisFromString2, c10, -323822119, false, (String) objArr313[0], null);
            }
            ((Field) objE4).set(null, objArr4);
            Long lValueOf5 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
            objE5 = e.e(1250056122);
            if (objE5 == null) {
                int tapTimeout5 = 1105 - (ViewConfiguration.getTapTimeout() >> 16);
                int modifierMetaStateMask2 = ((byte) KeyEvent.getModifierMetaStateMask()) + 19;
                char size3 = (char) (View.MeasureSpec.getSize(0) + 3186);
                byte b39 = (byte) 0;
                byte b310 = b39;
                i4 = 0;
                Object[] objArr314 = new Object[1];
                l(b39, b310, (byte) (b310 | 6), objArr314);
                objE5 = e.a(tapTimeout5, modifierMetaStateMask2, size3, -320442717, false, (String) objArr314[0], null);
            } else {
                i4 = 0;
            }
            ((Field) objE5).set(null, lValueOf5);
        }
        if (((int[]) objArr4[i4])[i4] != ((int[]) objArr4[1])[i4]) {
            new ArrayList().add((String) objArr4[2]);
            throw null;
        }
        Object[] objArr40 = new Object[4];
        int[] iArr = new int[1];
        objArr40[i4] = iArr;
        int[] iArr2 = new int[1];
        objArr40[1] = iArr2;
        objArr40[i18] = new int[1];
        int i62 = ((int[]) objArr4[i18])[i4];
        int i63 = ((int[]) objArr4[i4])[i4];
        int i64 = ((int[]) objArr4[1])[i4];
        String str28 = (String) objArr4[2];
        iArr[i4] = i63;
        iArr2[i4] = i64;
        objArr40[2] = str28;
        int priority = Thread.currentThread().getPriority();
        int i65 = ~priority;
        int i66 = 1802741604 + (((~((-276826183) | i65)) | (~(282294878 | priority))) * 520);
        int i67 = ~((-282294879) | i65);
        int i68 = ~(priority | 445418566);
        int i69 = i62 + i66 + ((i67 | i68) * (-1040)) + ((i68 | (~(i65 | (-445418567))) | 5468696) * 520);
        int i70 = (i69 << 13) ^ i69;
        int i71 = i70 ^ (i70 >>> 17);
        ((int[]) objArr40[i18])[i4] = i71 ^ (i71 << 5);
        int i72 = n + 33;
        f = i72 % 128;
        if (i72 % 2 != 0) {
            Object objE20 = e.e(1249132601);
            if (objE20 == null) {
                int i73 = (SystemClock.elapsedRealtimeNanos() > r8 ? 1 : (SystemClock.elapsedRealtimeNanos() == r8 ? 0 : -1)) + 1104;
                int i74 = i4;
                int iIndexOf4 = 17 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i74, i74);
                char cIndexOf2 = (char) (3185 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i74));
                byte b40 = (byte) i74;
                byte b41 = b40;
                Object[] objArr41 = new Object[1];
                l(b40, b41, (byte) (b41 | 7), objArr41);
                objE20 = e.a(i73, iIndexOf4, cIndexOf2, -334464736, false, (String) objArr41[i74], null);
            }
            j2 = ((Field) objE20).getLong(null);
            i5 = 0;
            int i75 = 60 / 0;
            if (j2 == -1) {
                Object[] objArr42 = new Object[1];
                k(null, Drawable.resolveOpacity(i5, i5) + SignalFilter.MAX_RSSI, null, "\u0083\u0081\u008c\u0084\u0097\u0096\u008a\u008b\u0086\u0095\u0086\u008b\u0090\u0094\u0087\u0092\u0092\u0081\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081", objArr42);
                Class<?> cls11 = Class.forName(((String) objArr42[i5]).intern());
                Object[] objArr43 = new Object[1];
                k(null, 126 - ExpandableListView.getPackedPositionChild(r8), null, "\u0082\u0085\u0086\u008b\u0081\u0090\u0086\u008f\u0092\u0092\u0094\u008b\u0082\u008c\u0084\u0084\u0098\u0090", objArr43);
                applicationContext = (Context) cls11.getMethod(((String) objArr43[i5]).intern(), null).invoke(null, null);
                if (applicationContext != null) {
                    if ((applicationContext instanceof ContextWrapper) || ((ContextWrapper) applicationContext).getBaseContext() != null) {
                        applicationContext = applicationContext.getApplicationContext();
                    } else {
                        applicationContext = null;
                    }
                }
                if (str != null) {
                    length4 = str.length();
                } else {
                    length4 = 0;
                }
                Object[] objArr44 = new Object[i18];
                objArr44[2] = -1231070331;
                objArr44[1] = Integer.valueOf(length4);
                objArr44[0] = applicationContext;
                byte[] bArr4 = $$d;
                byte b42 = (byte) (bArr4[35] + 1);
                byte b43 = bArr4[22];
                Object[] objArr45 = new Object[1];
                p(b42, b43, (short) (b43 | 376), objArr45);
                Class<?> cls12 = Class.forName((String) objArr45[0]);
                byte b44 = bArr4[556];
                byte b45 = b44;
                Object[] objArr46 = new Object[1];
                p(b44, b45, (short) (b45 | 220), objArr46);
                String str29 = (String) objArr46[0];
                Object[] objArr47 = new Object[1];
                q(new int[]{0, 23, 0, 8}, true, "\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000", objArr47);
                Class<?> cls13 = Class.forName((String) objArr47[0]);
                Class cls14 = Integer.TYPE;
                objArr5 = (Object[]) cls12.getMethod(str29, cls13, cls14, cls14).invoke(null, objArr44);
                if (applicationContext != null) {
                    f = (n + 9) % 128;
                    objE10 = e.e(1251903164);
                    if (objE10 == null) {
                        int offsetAfter = 1105 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0);
                        int offsetBefore2 = 18 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
                        char deadChar = (char) (3186 - KeyEvent.getDeadChar(0, 0));
                        byte b46 = (byte) 0;
                        Object[] objArr48 = new Object[1];
                        l(b46, b46, (byte) $$a.length, objArr48);
                        objE10 = e.a(offsetAfter, offsetBefore2, deadChar, -319111259, false, (String) objArr48[0], null);
                    }
                    ((Field) objE10).set(null, objArr5);
                    try {
                        Long lValueOf6 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        objE11 = e.e(1249132601);
                        if (objE11 == null) {
                            int i76 = 1106 - (SystemClock.elapsedRealtime() > r8 ? 1 : (SystemClock.elapsedRealtime() == r8 ? 0 : -1));
                            int i77 = 19 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                            char defaultSize = (char) (3186 - View.getDefaultSize(0, 0));
                            byte b47 = (byte) 0;
                            byte b48 = b47;
                            Object[] objArr49 = new Object[1];
                            l(b47, b48, (byte) (b48 | 7), objArr49);
                            objE11 = e.a(i76, i77, defaultSize, -334464736, false, (String) objArr49[0], null);
                        }
                        ((Field) objE11).set(null, lValueOf6);
                    } catch (Exception unused4) {
                        throw new RuntimeException();
                    }
                }
            }
            i10 = ((int[]) objArr5[1])[0];
            i11 = ((int[]) objArr5[0])[0];
            if (i11 == i10) {
                objArr6 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                int i78 = ((int[]) objArr5[3])[0];
                int i79 = ((int[]) objArr5[0])[0];
                int i80 = ((int[]) objArr5[1])[0];
                String str30 = (String) objArr5[2];
                int iIdentityHashCode6 = System.identityHashCode(this);
                int i81 = i78 + ((((-1709935380) + (((~((~iIdentityHashCode6) | (-486741862))) | 201328421) * 446)) + (((~(iIdentityHashCode6 | (-285413441))) | 39643162) * 446)) - 401837450);
                int i82 = (i81 << 13) ^ i81;
                int i83 = i82 ^ (i82 >>> 17);
                i12 = 0;
                ((int[]) objArr6[3])[0] = i83 ^ (i83 << 5);
            } else {
                Toast.makeText((Context) null, i11 / (((i11 - 1) * i11) % 2), 0).show();
                objArr6 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                int i84 = ((int[]) objArr5[3])[0];
                int i85 = ((int[]) objArr5[0])[0];
                int i86 = ((int[]) objArr5[1])[0];
                String str31 = (String) objArr5[2];
                int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
                int i87 = ~iFreeMemory;
                int i88 = i84 + (-561053208) + ((~(291355971 | i87)) * 979) + ((iFreeMemory | 1019069416) * (-979)) + (((~(iFreeMemory | 291355971)) | (~(i87 | 1019069416))) * 979);
                int i89 = (i88 << 13) ^ i88;
                int i90 = i89 ^ (i89 >>> 17);
                i12 = 0;
                ((int[]) objArr6[3])[0] = i90 ^ (i90 << 5);
            }
            objE6 = e.e(-1809090998);
            if (objE6 == null) {
                int iResolveOpacity = 1293 - Drawable.resolveOpacity(i12, i12);
                int iIndexOf5 = 18 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i12, i12);
                char cAxisFromString = (char) ((-1) - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING));
                byte b49 = (byte) i12;
                Object[] objArr50 = new Object[1];
                l(b49, b49, (byte) $$a.length, objArr50);
                objE6 = e.a(iResolveOpacity, iIndexOf5, cAxisFromString, 844058451, false, (String) objArr50[i12], null);
            }
            j3 = ((Field) objE6).getLong(null);
            if (j3 != -1 || j3 + 1961 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                if (str != null) {
                    length3 = str.length();
                } else {
                    length3 = 0;
                }
                Object[] objArr51 = {Integer.valueOf(length3), -1662343882};
                objE7 = e.e(1971195958);
                if (objE7 == null) {
                    int i91 = (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 1292;
                    int i92 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 19;
                    char cNormalizeMetaState = (char) KeyEvent.normalizeMetaState(0);
                    byte b50 = (byte) 0;
                    byte b51 = b50;
                    Object[] objArr52 = new Object[1];
                    l(b50, b51, (byte) (b51 | 7), objArr52);
                    String str32 = (String) objArr52[0];
                    Class cls15 = Integer.TYPE;
                    objE7 = e.a(i91, i92, cNormalizeMetaState, -753260241, false, str32, new Class[]{cls15, cls15});
                }
                Object[] objArr53 = (Object[]) ((Method) objE7).invoke(null, objArr51);
                objE8 = e.e(-1812785082);
                if (objE8 == null) {
                    int modifierMetaStateMask3 = ((byte) KeyEvent.getModifierMetaStateMask()) + 1294;
                    int iIndexOf6 = 18 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0');
                    char edgeSlop2 = (char) (ViewConfiguration.getEdgeSlop() >> 16);
                    byte b52 = (byte) 0;
                    byte b53 = b52;
                    Object[] objArr54 = new Object[1];
                    l(b52, b53, (byte) (b53 | 8), objArr54);
                    objE8 = e.a(modifierMetaStateMask3, iIndexOf6, edgeSlop2, 899096927, false, (String) objArr54[0], null);
                }
                ((Field) objE8).set(null, objArr53);
                try {
                    Long lValueOf7 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    objE9 = e.e(-1809090998);
                    if (objE9 == null) {
                        int i93 = 1293 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                        int absoluteGravity3 = Gravity.getAbsoluteGravity(0, 0) + 19;
                        char pressedStateDuration5 = (char) (ViewConfiguration.getPressedStateDuration() >> 16);
                        byte b54 = (byte) 0;
                        Object[] objArr55 = new Object[1];
                        l(b54, b54, (byte) $$a.length, objArr55);
                        objE9 = e.a(i93, absoluteGravity3, pressedStateDuration5, 844058451, false, (String) objArr55[0], null);
                    }
                    ((Field) objE9).set(null, lValueOf7);
                    objArr7 = objArr53;
                } catch (Exception unused5) {
                    throw new RuntimeException();
                }
            } else {
                Object objE21 = e.e(-1812785082);
                if (objE21 == null) {
                    int modifierMetaStateMask4 = 1292 - ((byte) KeyEvent.getModifierMetaStateMask());
                    int scrollDefaultDelay2 = (ViewConfiguration.getScrollDefaultDelay() >> 16) + 19;
                    char tapTimeout6 = (char) (ViewConfiguration.getTapTimeout() >> 16);
                    byte b55 = (byte) 0;
                    byte b56 = b55;
                    Object[] objArr56 = new Object[1];
                    l(b55, b56, (byte) (b56 | 8), objArr56);
                    objE21 = e.a(modifierMetaStateMask4, scrollDefaultDelay2, tapTimeout6, 899096927, false, (String) objArr56[0], null);
                }
                Object[] objArr57 = (Object[]) ((Field) objE21).get(null);
                objArr7 = new Object[]{new int[]{i}, new int[]{i}, new int[1]};
                int i94 = ((int[]) objArr57[0])[0];
                int i95 = ((int[]) objArr57[1])[0];
                int iIdentityHashCode7 = System.identityHashCode(this);
                int i96 = ~iIdentityHashCode7;
                int i97 = ((((-1738628436) + ((931135487 | iIdentityHashCode7) * (-676))) + (((~(909508542 | i96)) | (-931135488)) * 676)) + (((~(iIdentityHashCode7 | (-21626946))) | ((~(i96 | 325989201)) | 605146286)) * 676)) - 1662343882;
                int i98 = (i97 << 13) ^ i97;
                int i99 = i98 ^ (i98 >>> 17);
                ((int[]) objArr7[2])[0] = i99 ^ (i99 << 5);
            }
            i13 = ((int[]) objArr7[1])[0];
            i14 = ((int[]) objArr7[0])[0];
            if (i14 == i13) {
                f = (n + 63) % 128;
                objArr8 = new Object[]{new int[]{i}, new int[]{i}, new int[1]};
                int i100 = ((int[]) objArr7[2])[0];
                int i101 = ((int[]) objArr7[0])[0];
                int i102 = ((int[]) objArr7[1])[0];
                int iIdentityHashCode8 = System.identityHashCode(this);
                int i103 = (-1995412692) + ((~(iIdentityHashCode8 | 275847866)) * 216);
                int i104 = ~iIdentityHashCode8;
                int i105 = i100 + i103 + (((-33988865) | i104) * (-216)) + (((~(i104 | 275847866)) | 307671474) * 216);
                int i106 = (i105 << 13) ^ i105;
                int i107 = i106 ^ (i106 >>> 17);
                ((int[]) objArr8[2])[0] = i107 ^ (i107 << 5);
                c2 = 0;
            } else {
                Toast.makeText((Context) null, i14 / (((i14 - 1) * i14) % 2), 0).show();
                objArr8 = new Object[]{new int[]{i}, new int[]{i}, new int[1]};
                int i108 = ((int[]) objArr7[2])[0];
                int i109 = ((int[]) objArr7[0])[0];
                int i110 = ((int[]) objArr7[1])[0];
                int id = (int) Thread.currentThread().getId();
                int i111 = ~id;
                int i112 = i108 + (-691185418) + (((~((-137099164) | i111)) | (-446420178)) * (-865)) + ((~(id | 137099163)) * 865) + (((~((-446420178) | i111)) | (~(i111 | 137099163))) * 865);
                int i113 = (i112 << 13) ^ i112;
                int i114 = i113 ^ (i113 >>> 17);
                c2 = 0;
                ((int[]) objArr8[2])[0] = i114 ^ (i114 << 5);
            }
            Object[] objArr58 = new Object[1];
            k(null, 128 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), null, "¥ª©¥¨", objArr58);
            String strIntern3 = ((String) objArr58[c2]).intern();
            Object[] objArr59 = new Object[1];
            k(null, (SystemClock.elapsedRealtime() > r8 ? 1 : (SystemClock.elapsedRealtime() == r8 ? 0 : -1)) + 126, null, "\u0088\u0081\u0086\u008f\u0081", objArr59);
            String strConcat = strIntern3.concat(((String) objArr59[c2]).intern());
            int i115 = ((int[]) objArr2[9])[c2];
            int i116 = i115 * i115;
            int i117 = -(1799764146 * i115);
            int i118 = (((i116 ^ i117) + ((i116 & i117) << 1)) - (~(-(i115 * 1089254240)))) - (-1345211472);
            int i119 = i118 >> 19;
            int i120 = (((i119 & (-16383)) + (i119 | (-16383))) / 8192) + 1;
            int i121 = ((i118 | i120) << 1) - (i120 ^ i118);
            int i122 = i118 >> 26;
            int i123 = ((i122 ^ SignalFilter.MIN_RSSI) + ((i122 & SignalFilter.MIN_RSSI) << 1)) / 64;
            int i124 = -(i121 ^ ((i123 & 1) + (i123 | 1)));
            int i125 = (i124 & 9) + (i124 | 9);
            int i126 = i125 >> 24;
            int i127 = (((i126 & (-511)) + (i126 | (-511))) / MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) + 1;
            int i128 = 5735952 / (((-(((i127 | 1) << 1) - (i127 ^ 1))) & i125) * 653);
            int i129 = ((int[]) objArr31[3])[0];
            int i130 = i129 * i129;
            int i131 = -(1205610960 * i129);
            int i132 = ((i130 | i131) << 1) - (i130 ^ i131);
            int i133 = -(i129 * 1686416240);
            int i134 = ((i132 ^ i133) + ((i133 & i132) << 1)) - 1469520896;
            int i135 = i134 >> 16;
            int i136 = (((((-131071) | i135) << 1) - (i135 ^ (-131071))) / 65536) + 1;
            int i137 = ((i134 | i136) << 1) - (i136 ^ i134);
            int i138 = i134 >> 21;
            int i139 = (((i138 | (-4095)) << 1) - (i138 ^ (-4095))) / RecyclerView.n.FLAG_MOVED;
            int i140 = -(i137 ^ (((i139 | 1) << 1) - (i139 ^ 1)));
            int i141 = ((i140 | 4) << 1) - (i140 ^ 4);
            int i142 = i141 >> 23;
            int i143 = ((i142 ^ (-1023)) + ((i142 & (-1023)) << 1)) / 512;
            int i144 = (i143 ^ 1) + ((i143 & 1) << 1);
            int i145 = i128 + (2741508 / (((-(((i144 | 1) << 1) - (i144 ^ 1))) & i141) * 989));
            int i146 = ((int[]) objArr40[3])[0];
            int i147 = ((i146 * i146) - (~(-(614855899 * i146)))) - 1;
            int i148 = -(i146 * 1747880849);
            int i149 = (i147 & i148) + (i148 | i147);
            int i150 = ((i149 | (-992801948)) << 1) - ((-992801948) ^ i149);
            int i151 = i150 >> 22;
            int i152 = (i150 - (~((((i151 ^ (-2047)) + ((i151 & (-2047)) << 1)) / 1024) + 1))) - 1;
            int i153 = ((i150 >> 28) - 31) / 16;
            int i154 = (-(i152 ^ (((i153 | 1) << 1) - (i153 ^ 1)))) + 4;
            int i155 = i154 >> 17;
            int i156 = ((((-65535) | i155) << 1) - (i155 ^ (-65535))) / 32768;
            int i157 = ((i156 | 1) << 1) - (i156 ^ 1);
            int i158 = i145 + (6161168 / ((i154 & (-((i157 & 1) + (i157 | 1)))) * 1559));
            int i159 = ((int[]) objArr6[3])[0];
            int i160 = i159 * i159;
            int i161 = -(1119396792 * i159);
            int i162 = (i160 ^ i161) + ((i160 & i161) << 1);
            int i163 = -(i159 * (-1512846200));
            int i164 = (i162 & i163) + (i163 | i162);
            int i165 = ((i164 | (-1110572032)) << 1) - ((-1110572032) ^ i164);
            int i166 = ((i165 >> 16) - 131071) / 65536;
            int i167 = (i166 & 1) + (i166 | 1);
            int i168 = (i165 & i167) + (i167 | i165);
            int i169 = ((i165 >> 22) - 2047) / 1024;
            int i170 = -(i168 ^ (((i169 | 1) << 1) - (i169 ^ 1)));
            int i171 = (i170 & 3) + (i170 | 3);
            int i172 = i171 >> 29;
            int i173 = ((i172 & (-15)) + (i172 | (-15))) / 8;
            int i174 = (i173 ^ 1) + ((i173 & 1) << 1);
            int i175 = i158 + (1525923 / (((-((i174 & 1) + (i174 | 1))) & i171) * 1371));
            int i176 = ((int[]) objArr8[2])[0];
            int i177 = i176 * i176;
            int i178 = -(2104306309 * i176);
            int i179 = (i177 ^ i178) + ((i177 & i178) << 1);
            int i180 = -(i176 * 259253235);
            int i181 = (i179 & i180) + (i180 | i179);
            int i182 = (i181 & 1810912784) + (1810912784 | i181);
            int i183 = i182 >> 15;
            int i184 = (((((-262143) | i183) << 1) - (i183 ^ (-262143))) / 131072) + 1;
            int i185 = ((i182 | i184) << 1) - (i184 ^ i182);
            int i186 = i182 >> 19;
            int i187 = ((i186 & (-16383)) + (i186 | (-16383))) / 8192;
            int i188 = -(i185 ^ ((i187 ^ 1) + ((i187 & 1) << 1)));
            int i189 = (i188 ^ 2) + ((i188 & 2) << 1);
            int i190 = i189 >> 16;
            Intrinsics.checkNotNullParameter(str, strConcat.substring(i175 + ((-2237020) / (((-((((((-131071) | i190) << 1) - (i190 ^ (-131071))) / 65536) + 2)) & i189) * 370))));
            this.c.deleteEntry(str);
        }
        int i191 = i4;
        Object objE22 = e.e(1249132601);
        if (objE22 == null) {
            int i192 = 1105 - (TypedValue.complexToFloat(i191) > 0.0f ? 1 : (TypedValue.complexToFloat(i191) == 0.0f ? 0 : -1));
            int iResolveSizeAndState2 = 18 - View.resolveSizeAndState(i191, i191, i191);
            char c11 = (char) (3186 - (TypedValue.complexToFloat(i191) > 0.0f ? 1 : (TypedValue.complexToFloat(i191) == 0.0f ? 0 : -1)));
            byte b57 = (byte) i191;
            byte b58 = b57;
            Object[] objArr60 = new Object[1];
            l(b57, b58, (byte) (b58 | 7), objArr60);
            objE22 = e.a(i192, iResolveSizeAndState2, c11, -334464736, false, (String) objArr60[i191], null);
        }
        j2 = ((Field) objE22).getLong(null);
        if (j2 != -1) {
        }
        i5 = 0;
        Object[] objArr410 = new Object[1];
        k(null, Drawable.resolveOpacity(i5, i5) + SignalFilter.MAX_RSSI, null, "\u0083\u0081\u008c\u0084\u0097\u0096\u008a\u008b\u0086\u0095\u0086\u008b\u0090\u0094\u0087\u0092\u0092\u0081\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081", objArr410);
        Class<?> cls16 = Class.forName(((String) objArr410[i5]).intern());
        Object[] objArr411 = new Object[1];
        k(null, 126 - ExpandableListView.getPackedPositionChild(r8), null, "\u0082\u0085\u0086\u008b\u0081\u0090\u0086\u008f\u0092\u0092\u0094\u008b\u0082\u008c\u0084\u0084\u0098\u0090", objArr411);
        applicationContext = (Context) cls16.getMethod(((String) objArr411[i5]).intern(), null).invoke(null, null);
        if (applicationContext != null) {
            if (applicationContext instanceof ContextWrapper) {
                applicationContext = applicationContext.getApplicationContext();
            } else {
                applicationContext = applicationContext.getApplicationContext();
            }
        }
        if (str != null) {
            length4 = str.length();
        } else {
            length4 = 0;
        }
        Object[] objArr412 = new Object[i18];
        objArr412[2] = -1231070331;
        objArr412[1] = Integer.valueOf(length4);
        objArr412[0] = applicationContext;
        byte[] bArr5 = $$d;
        byte b410 = (byte) (bArr5[35] + 1);
        byte b411 = bArr5[22];
        Object[] objArr413 = new Object[1];
        p(b410, b411, (short) (b411 | 376), objArr413);
        Class<?> cls17 = Class.forName((String) objArr413[0]);
        byte b412 = bArr5[556];
        byte b413 = b412;
        Object[] objArr414 = new Object[1];
        p(b412, b413, (short) (b413 | 220), objArr414);
        String str210 = (String) objArr414[0];
        Object[] objArr415 = new Object[1];
        q(new int[]{0, 23, 0, 8}, true, "\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000", objArr415);
        Class<?> cls18 = Class.forName((String) objArr415[0]);
        Class cls19 = Integer.TYPE;
        objArr5 = (Object[]) cls17.getMethod(str210, cls18, cls19, cls19).invoke(null, objArr412);
        if (applicationContext != null) {
            f = (n + 9) % 128;
            objE10 = e.e(1251903164);
            if (objE10 == null) {
                int offsetAfter2 = 1105 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0);
                int offsetBefore3 = 18 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
                char deadChar2 = (char) (3186 - KeyEvent.getDeadChar(0, 0));
                byte b414 = (byte) 0;
                Object[] objArr416 = new Object[1];
                l(b414, b414, (byte) $$a.length, objArr416);
                objE10 = e.a(offsetAfter2, offsetBefore3, deadChar2, -319111259, false, (String) objArr416[0], null);
            }
            ((Field) objE10).set(null, objArr5);
            Long lValueOf8 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
            objE11 = e.e(1249132601);
            if (objE11 == null) {
                int i710 = 1106 - (SystemClock.elapsedRealtime() > r8 ? 1 : (SystemClock.elapsedRealtime() == r8 ? 0 : -1));
                int i711 = 19 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                char defaultSize2 = (char) (3186 - View.getDefaultSize(0, 0));
                byte b415 = (byte) 0;
                byte b416 = b415;
                Object[] objArr417 = new Object[1];
                l(b415, b416, (byte) (b416 | 7), objArr417);
                objE11 = e.a(i710, i711, defaultSize2, -334464736, false, (String) objArr417[0], null);
            }
            ((Field) objE11).set(null, lValueOf8);
        }
        i10 = ((int[]) objArr5[1])[0];
        i11 = ((int[]) objArr5[0])[0];
        if (i11 == i10) {
            objArr6 = new Object[]{new int[]{i79}, new int[]{i80}, str30, new int[1]};
            int i712 = ((int[]) objArr5[3])[0];
            int i713 = ((int[]) objArr5[0])[0];
            int i810 = ((int[]) objArr5[1])[0];
            String str33 = (String) objArr5[2];
            int iIdentityHashCode9 = System.identityHashCode(this);
            int i811 = i712 + ((((-1709935380) + (((~((~iIdentityHashCode9) | (-486741862))) | 201328421) * 446)) + (((~(iIdentityHashCode9 | (-285413441))) | 39643162) * 446)) - 401837450);
            int i812 = (i811 << 13) ^ i811;
            int i813 = i812 ^ (i812 >>> 17);
            i12 = 0;
            ((int[]) objArr6[3])[0] = i813 ^ (i813 << 5);
        } else {
            Toast.makeText((Context) null, i11 / (((i11 - 1) * i11) % 2), 0).show();
            objArr6 = new Object[]{new int[]{i85}, new int[]{i86}, str31, new int[1]};
            int i814 = ((int[]) objArr5[3])[0];
            int i815 = ((int[]) objArr5[0])[0];
            int i816 = ((int[]) objArr5[1])[0];
            String str34 = (String) objArr5[2];
            int iFreeMemory2 = (int) Runtime.getRuntime().freeMemory();
            int i817 = ~iFreeMemory2;
            int i818 = i814 + (-561053208) + ((~(291355971 | i817)) * 979) + ((iFreeMemory2 | 1019069416) * (-979)) + (((~(iFreeMemory2 | 291355971)) | (~(i817 | 1019069416))) * 979);
            int i819 = (i818 << 13) ^ i818;
            int i910 = i819 ^ (i819 >>> 17);
            i12 = 0;
            ((int[]) objArr6[3])[0] = i910 ^ (i910 << 5);
        }
        objE6 = e.e(-1809090998);
        if (objE6 == null) {
            int iResolveOpacity2 = 1293 - Drawable.resolveOpacity(i12, i12);
            int iIndexOf7 = 18 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i12, i12);
            char cAxisFromString2 = (char) ((-1) - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING));
            byte b417 = (byte) i12;
            Object[] objArr510 = new Object[1];
            l(b417, b417, (byte) $$a.length, objArr510);
            objE6 = e.a(iResolveOpacity2, iIndexOf7, cAxisFromString2, 844058451, false, (String) objArr510[i12], null);
        }
        j3 = ((Field) objE6).getLong(null);
        if (j3 != -1) {
            if (str != null) {
                length3 = str.length();
            } else {
                length3 = 0;
            }
            Object[] objArr511 = {Integer.valueOf(length3), -1662343882};
            objE7 = e.e(1971195958);
            if (objE7 == null) {
                int i911 = (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 1292;
                int i912 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 19;
                char cNormalizeMetaState2 = (char) KeyEvent.normalizeMetaState(0);
                byte b59 = (byte) 0;
                byte b510 = b59;
                Object[] objArr512 = new Object[1];
                l(b59, b510, (byte) (b510 | 7), objArr512);
                String str35 = (String) objArr512[0];
                Class cls110 = Integer.TYPE;
                objE7 = e.a(i911, i912, cNormalizeMetaState2, -753260241, false, str35, new Class[]{cls110, cls110});
            }
            Object[] objArr513 = (Object[]) ((Method) objE7).invoke(null, objArr511);
            objE8 = e.e(-1812785082);
            if (objE8 == null) {
                int modifierMetaStateMask5 = ((byte) KeyEvent.getModifierMetaStateMask()) + 1294;
                int iIndexOf8 = 18 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0');
                char edgeSlop3 = (char) (ViewConfiguration.getEdgeSlop() >> 16);
                byte b511 = (byte) 0;
                byte b512 = b511;
                Object[] objArr514 = new Object[1];
                l(b511, b512, (byte) (b512 | 8), objArr514);
                objE8 = e.a(modifierMetaStateMask5, iIndexOf8, edgeSlop3, 899096927, false, (String) objArr514[0], null);
            }
            ((Field) objE8).set(null, objArr513);
            Long lValueOf9 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
            objE9 = e.e(-1809090998);
            if (objE9 == null) {
                int i913 = 1293 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                int absoluteGravity4 = Gravity.getAbsoluteGravity(0, 0) + 19;
                char pressedStateDuration6 = (char) (ViewConfiguration.getPressedStateDuration() >> 16);
                byte b513 = (byte) 0;
                Object[] objArr515 = new Object[1];
                l(b513, b513, (byte) $$a.length, objArr515);
                objE9 = e.a(i913, absoluteGravity4, pressedStateDuration6, 844058451, false, (String) objArr515[0], null);
            }
            ((Field) objE9).set(null, lValueOf9);
            objArr7 = objArr513;
        } else {
            if (str != null) {
                length3 = str.length();
            } else {
                length3 = 0;
            }
            Object[] objArr516 = {Integer.valueOf(length3), -1662343882};
            objE7 = e.e(1971195958);
            if (objE7 == null) {
                int i914 = (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 1292;
                int i915 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 19;
                char cNormalizeMetaState3 = (char) KeyEvent.normalizeMetaState(0);
                byte b514 = (byte) 0;
                byte b515 = b514;
                Object[] objArr517 = new Object[1];
                l(b514, b515, (byte) (b515 | 7), objArr517);
                String str36 = (String) objArr517[0];
                Class cls111 = Integer.TYPE;
                objE7 = e.a(i914, i915, cNormalizeMetaState3, -753260241, false, str36, new Class[]{cls111, cls111});
            }
            Object[] objArr518 = (Object[]) ((Method) objE7).invoke(null, objArr516);
            objE8 = e.e(-1812785082);
            if (objE8 == null) {
                int modifierMetaStateMask6 = ((byte) KeyEvent.getModifierMetaStateMask()) + 1294;
                int iIndexOf9 = 18 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0');
                char edgeSlop4 = (char) (ViewConfiguration.getEdgeSlop() >> 16);
                byte b516 = (byte) 0;
                byte b517 = b516;
                Object[] objArr519 = new Object[1];
                l(b516, b517, (byte) (b517 | 8), objArr519);
                objE8 = e.a(modifierMetaStateMask6, iIndexOf9, edgeSlop4, 899096927, false, (String) objArr519[0], null);
            }
            ((Field) objE8).set(null, objArr518);
            Long lValueOf10 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
            objE9 = e.e(-1809090998);
            if (objE9 == null) {
                int i916 = 1293 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                int absoluteGravity5 = Gravity.getAbsoluteGravity(0, 0) + 19;
                char pressedStateDuration7 = (char) (ViewConfiguration.getPressedStateDuration() >> 16);
                byte b518 = (byte) 0;
                Object[] objArr5110 = new Object[1];
                l(b518, b518, (byte) $$a.length, objArr5110);
                objE9 = e.a(i916, absoluteGravity5, pressedStateDuration7, 844058451, false, (String) objArr5110[0], null);
            }
            ((Field) objE9).set(null, lValueOf10);
            objArr7 = objArr518;
        }
        i13 = ((int[]) objArr7[1])[0];
        i14 = ((int[]) objArr7[0])[0];
        if (i14 == i13) {
            f = (n + 63) % 128;
            objArr8 = new Object[]{new int[]{i101}, new int[]{i102}, new int[1]};
            int i1010 = ((int[]) objArr7[2])[0];
            int i1011 = ((int[]) objArr7[0])[0];
            int i1012 = ((int[]) objArr7[1])[0];
            int iIdentityHashCode10 = System.identityHashCode(this);
            int i1013 = (-1995412692) + ((~(iIdentityHashCode10 | 275847866)) * 216);
            int i1014 = ~iIdentityHashCode10;
            int i1015 = i1010 + i1013 + (((-33988865) | i1014) * (-216)) + (((~(i1014 | 275847866)) | 307671474) * 216);
            int i1016 = (i1015 << 13) ^ i1015;
            int i1017 = i1016 ^ (i1016 >>> 17);
            ((int[]) objArr8[2])[0] = i1017 ^ (i1017 << 5);
            c2 = 0;
        } else {
            Toast.makeText((Context) null, i14 / (((i14 - 1) * i14) % 2), 0).show();
            objArr8 = new Object[]{new int[]{i109}, new int[]{i110}, new int[1]};
            int i1018 = ((int[]) objArr7[2])[0];
            int i1019 = ((int[]) objArr7[0])[0];
            int i1110 = ((int[]) objArr7[1])[0];
            int id2 = (int) Thread.currentThread().getId();
            int i1111 = ~id2;
            int i1112 = i1018 + (-691185418) + (((~((-137099164) | i1111)) | (-446420178)) * (-865)) + ((~(id2 | 137099163)) * 865) + (((~((-446420178) | i1111)) | (~(i1111 | 137099163))) * 865);
            int i1113 = (i1112 << 13) ^ i1112;
            int i1114 = i1113 ^ (i1113 >>> 17);
            c2 = 0;
            ((int[]) objArr8[2])[0] = i1114 ^ (i1114 << 5);
        }
        Object[] objArr520 = new Object[1];
        k(null, 128 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), null, "¥ª©¥¨", objArr520);
        String strIntern4 = ((String) objArr520[c2]).intern();
        Object[] objArr521 = new Object[1];
        k(null, (SystemClock.elapsedRealtime() > r8 ? 1 : (SystemClock.elapsedRealtime() == r8 ? 0 : -1)) + 126, null, "\u0088\u0081\u0086\u008f\u0081", objArr521);
        String strConcat2 = strIntern4.concat(((String) objArr521[c2]).intern());
        int i1115 = ((int[]) objArr2[9])[c2];
        int i1116 = i1115 * i1115;
        int i1117 = -(1799764146 * i1115);
        int i1118 = (((i1116 ^ i1117) + ((i1116 & i1117) << 1)) - (~(-(i1115 * 1089254240)))) - (-1345211472);
        int i1119 = i1118 >> 19;
        int i1210 = (((i1119 & (-16383)) + (i1119 | (-16383))) / 8192) + 1;
        int i1211 = ((i1118 | i1210) << 1) - (i1210 ^ i1118);
        int i1212 = i1118 >> 26;
        int i1213 = ((i1212 ^ SignalFilter.MIN_RSSI) + ((i1212 & SignalFilter.MIN_RSSI) << 1)) / 64;
        int i1214 = -(i1211 ^ ((i1213 & 1) + (i1213 | 1)));
        int i1215 = (i1214 & 9) + (i1214 | 9);
        int i1216 = i1215 >> 24;
        int i1217 = (((i1216 & (-511)) + (i1216 | (-511))) / MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) + 1;
        int i1218 = 5735952 / (((-(((i1217 | 1) << 1) - (i1217 ^ 1))) & i1215) * 653);
        int i1219 = ((int[]) objArr31[3])[0];
        int i1310 = i1219 * i1219;
        int i1311 = -(1205610960 * i1219);
        int i1312 = ((i1310 | i1311) << 1) - (i1310 ^ i1311);
        int i1313 = -(i1219 * 1686416240);
        int i1314 = ((i1312 ^ i1313) + ((i1313 & i1312) << 1)) - 1469520896;
        int i1315 = i1314 >> 16;
        int i1316 = (((((-131071) | i1315) << 1) - (i1315 ^ (-131071))) / 65536) + 1;
        int i1317 = ((i1314 | i1316) << 1) - (i1316 ^ i1314);
        int i1318 = i1314 >> 21;
        int i1319 = (((i1318 | (-4095)) << 1) - (i1318 ^ (-4095))) / RecyclerView.n.FLAG_MOVED;
        int i1410 = -(i1317 ^ (((i1319 | 1) << 1) - (i1319 ^ 1)));
        int i1411 = ((i1410 | 4) << 1) - (i1410 ^ 4);
        int i1412 = i1411 >> 23;
        int i1413 = ((i1412 ^ (-1023)) + ((i1412 & (-1023)) << 1)) / 512;
        int i1414 = (i1413 ^ 1) + ((i1413 & 1) << 1);
        int i1415 = i1218 + (2741508 / (((-(((i1414 | 1) << 1) - (i1414 ^ 1))) & i1411) * 989));
        int i1416 = ((int[]) objArr40[3])[0];
        int i1417 = ((i1416 * i1416) - (~(-(614855899 * i1416)))) - 1;
        int i1418 = -(i1416 * 1747880849);
        int i1419 = (i1417 & i1418) + (i1418 | i1417);
        int i1510 = ((i1419 | (-992801948)) << 1) - ((-992801948) ^ i1419);
        int i1511 = i1510 >> 22;
        int i1512 = (i1510 - (~((((i1511 ^ (-2047)) + ((i1511 & (-2047)) << 1)) / 1024) + 1))) - 1;
        int i1513 = ((i1510 >> 28) - 31) / 16;
        int i1514 = (-(i1512 ^ (((i1513 | 1) << 1) - (i1513 ^ 1)))) + 4;
        int i1515 = i1514 >> 17;
        int i1516 = ((((-65535) | i1515) << 1) - (i1515 ^ (-65535))) / 32768;
        int i1517 = ((i1516 | 1) << 1) - (i1516 ^ 1);
        int i1518 = i1415 + (6161168 / ((i1514 & (-((i1517 & 1) + (i1517 | 1)))) * 1559));
        int i1519 = ((int[]) objArr6[3])[0];
        int i1610 = i1519 * i1519;
        int i1611 = -(1119396792 * i1519);
        int i1612 = (i1610 ^ i1611) + ((i1610 & i1611) << 1);
        int i1613 = -(i1519 * (-1512846200));
        int i1614 = (i1612 & i1613) + (i1613 | i1612);
        int i1615 = ((i1614 | (-1110572032)) << 1) - ((-1110572032) ^ i1614);
        int i1616 = ((i1615 >> 16) - 131071) / 65536;
        int i1617 = (i1616 & 1) + (i1616 | 1);
        int i1618 = (i1615 & i1617) + (i1617 | i1615);
        int i1619 = ((i1615 >> 22) - 2047) / 1024;
        int i1710 = -(i1618 ^ (((i1619 | 1) << 1) - (i1619 ^ 1)));
        int i1711 = (i1710 & 3) + (i1710 | 3);
        int i1712 = i1711 >> 29;
        int i1713 = ((i1712 & (-15)) + (i1712 | (-15))) / 8;
        int i1714 = (i1713 ^ 1) + ((i1713 & 1) << 1);
        int i1715 = i1518 + (1525923 / (((-((i1714 & 1) + (i1714 | 1))) & i1711) * 1371));
        int i1716 = ((int[]) objArr8[2])[0];
        int i1717 = i1716 * i1716;
        int i1718 = -(2104306309 * i1716);
        int i1719 = (i1717 ^ i1718) + ((i1717 & i1718) << 1);
        int i1810 = -(i1716 * 259253235);
        int i1811 = (i1719 & i1810) + (i1810 | i1719);
        int i1812 = (i1811 & 1810912784) + (1810912784 | i1811);
        int i1813 = i1812 >> 15;
        int i1814 = (((((-262143) | i1813) << 1) - (i1813 ^ (-262143))) / 131072) + 1;
        int i1815 = ((i1812 | i1814) << 1) - (i1814 ^ i1812);
        int i1816 = i1812 >> 19;
        int i1817 = ((i1816 & (-16383)) + (i1816 | (-16383))) / 8192;
        int i1818 = -(i1815 ^ ((i1817 ^ 1) + ((i1817 & 1) << 1)));
        int i1819 = (i1818 ^ 2) + ((i1818 & 2) << 1);
        int i193 = i1819 >> 16;
        Intrinsics.checkNotNullParameter(str, strConcat2.substring(i1715 + ((-2237020) / (((-((((((-131071) | i193) << 1) - (i193 ^ (-131071))) / 65536) + 2)) & i1819) * 370))));
        this.c.deleteEntry(str);
        if (j2 + 1904 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            Object objE23 = e.e(1251903164);
            if (objE23 == null) {
                int tapTimeout7 = (ViewConfiguration.getTapTimeout() >> 16) + 1105;
                int i194 = 19 - (SystemClock.elapsedRealtime() > r8 ? 1 : (SystemClock.elapsedRealtime() == r8 ? 0 : -1));
                char scrollBarFadeDuration = (char) ((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 3186);
                byte b60 = (byte) 0;
                Object[] objArr61 = new Object[1];
                l(b60, b60, (byte) $$a.length, objArr61);
                objE23 = e.a(tapTimeout7, i194, scrollBarFadeDuration, -319111259, false, (String) objArr61[0], null);
            }
            Object[] objArr62 = (Object[]) ((Field) objE23).get(null);
            objArr5 = new Object[4];
            objArr5[0] = new int[]{i};
            objArr5[1] = new int[]{i};
            objArr5[i18] = new int[1];
            int i195 = ((int[]) objArr62[0])[0];
            int i196 = ((int[]) objArr62[1])[0];
            objArr5[2] = (String) objArr62[2];
            int iMyPid = Process.myPid();
            int i197 = ~iMyPid;
            int i198 = (-997790618) + (((~(7340345 | i197)) | 713032770) * (-1188));
            int i199 = (~(iMyPid | (-7340346))) | 713032770;
            int i200 = ~(720373099 | i197);
            int i201 = ((i198 + ((i199 | i200) * 594)) + ((((~((-7340346) | i197)) | 16) | i200) * 594)) - 1231070331;
            int i202 = (i201 << 13) ^ i201;
            int i203 = i202 ^ (i202 >>> 17);
            ((int[]) objArr5[i18])[0] = i203 ^ (i203 << 5);
        } else {
            i5 = 0;
            Object[] objArr418 = new Object[1];
            k(null, Drawable.resolveOpacity(i5, i5) + SignalFilter.MAX_RSSI, null, "\u0083\u0081\u008c\u0084\u0097\u0096\u008a\u008b\u0086\u0095\u0086\u008b\u0090\u0094\u0087\u0092\u0092\u0081\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081", objArr418);
            Class<?> cls112 = Class.forName(((String) objArr418[i5]).intern());
            Object[] objArr419 = new Object[1];
            k(null, 126 - ExpandableListView.getPackedPositionChild(r8), null, "\u0082\u0085\u0086\u008b\u0081\u0090\u0086\u008f\u0092\u0092\u0094\u008b\u0082\u008c\u0084\u0084\u0098\u0090", objArr419);
            applicationContext = (Context) cls112.getMethod(((String) objArr419[i5]).intern(), null).invoke(null, null);
            if (applicationContext != null) {
                if (applicationContext instanceof ContextWrapper) {
                    applicationContext = applicationContext.getApplicationContext();
                } else {
                    applicationContext = applicationContext.getApplicationContext();
                }
            }
            if (str != null) {
                length4 = str.length();
            } else {
                length4 = 0;
            }
            Object[] objArr4110 = new Object[i18];
            objArr4110[2] = -1231070331;
            objArr4110[1] = Integer.valueOf(length4);
            objArr4110[0] = applicationContext;
            byte[] bArr6 = $$d;
            byte b418 = (byte) (bArr6[35] + 1);
            byte b419 = bArr6[22];
            Object[] objArr4111 = new Object[1];
            p(b418, b419, (short) (b419 | 376), objArr4111);
            Class<?> cls113 = Class.forName((String) objArr4111[0]);
            byte b4110 = bArr6[556];
            byte b4111 = b4110;
            Object[] objArr4112 = new Object[1];
            p(b4110, b4111, (short) (b4111 | 220), objArr4112);
            String str211 = (String) objArr4112[0];
            Object[] objArr4113 = new Object[1];
            q(new int[]{0, 23, 0, 8}, true, "\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000", objArr4113);
            Class<?> cls114 = Class.forName((String) objArr4113[0]);
            Class cls115 = Integer.TYPE;
            objArr5 = (Object[]) cls113.getMethod(str211, cls114, cls115, cls115).invoke(null, objArr4110);
            if (applicationContext != null) {
                f = (n + 9) % 128;
                objE10 = e.e(1251903164);
                if (objE10 == null) {
                    int offsetAfter3 = 1105 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0);
                    int offsetBefore4 = 18 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
                    char deadChar3 = (char) (3186 - KeyEvent.getDeadChar(0, 0));
                    byte b4112 = (byte) 0;
                    Object[] objArr4114 = new Object[1];
                    l(b4112, b4112, (byte) $$a.length, objArr4114);
                    objE10 = e.a(offsetAfter3, offsetBefore4, deadChar3, -319111259, false, (String) objArr4114[0], null);
                }
                ((Field) objE10).set(null, objArr5);
                Long lValueOf11 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                objE11 = e.e(1249132601);
                if (objE11 == null) {
                    int i714 = 1106 - (SystemClock.elapsedRealtime() > r8 ? 1 : (SystemClock.elapsedRealtime() == r8 ? 0 : -1));
                    int i715 = 19 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                    char defaultSize3 = (char) (3186 - View.getDefaultSize(0, 0));
                    byte b4113 = (byte) 0;
                    byte b4114 = b4113;
                    Object[] objArr4115 = new Object[1];
                    l(b4113, b4114, (byte) (b4114 | 7), objArr4115);
                    objE11 = e.a(i714, i715, defaultSize3, -334464736, false, (String) objArr4115[0], null);
                }
                ((Field) objE11).set(null, lValueOf11);
            }
        }
        i10 = ((int[]) objArr5[1])[0];
        i11 = ((int[]) objArr5[0])[0];
        if (i11 == i10) {
            objArr6 = new Object[]{new int[]{i713}, new int[]{i810}, str33, new int[1]};
            int i716 = ((int[]) objArr5[3])[0];
            int i717 = ((int[]) objArr5[0])[0];
            int i8110 = ((int[]) objArr5[1])[0];
            String str37 = (String) objArr5[2];
            int iIdentityHashCode11 = System.identityHashCode(this);
            int i8111 = i716 + ((((-1709935380) + (((~((~iIdentityHashCode11) | (-486741862))) | 201328421) * 446)) + (((~(iIdentityHashCode11 | (-285413441))) | 39643162) * 446)) - 401837450);
            int i8112 = (i8111 << 13) ^ i8111;
            int i8113 = i8112 ^ (i8112 >>> 17);
            i12 = 0;
            ((int[]) objArr6[3])[0] = i8113 ^ (i8113 << 5);
        } else {
            Toast.makeText((Context) null, i11 / (((i11 - 1) * i11) % 2), 0).show();
            objArr6 = new Object[]{new int[]{i815}, new int[]{i816}, str34, new int[1]};
            int i8114 = ((int[]) objArr5[3])[0];
            int i8115 = ((int[]) objArr5[0])[0];
            int i8116 = ((int[]) objArr5[1])[0];
            String str38 = (String) objArr5[2];
            int iFreeMemory3 = (int) Runtime.getRuntime().freeMemory();
            int i8117 = ~iFreeMemory3;
            int i8118 = i8114 + (-561053208) + ((~(291355971 | i8117)) * 979) + ((iFreeMemory3 | 1019069416) * (-979)) + (((~(iFreeMemory3 | 291355971)) | (~(i8117 | 1019069416))) * 979);
            int i8119 = (i8118 << 13) ^ i8118;
            int i917 = i8119 ^ (i8119 >>> 17);
            i12 = 0;
            ((int[]) objArr6[3])[0] = i917 ^ (i917 << 5);
        }
        objE6 = e.e(-1809090998);
        if (objE6 == null) {
            int iResolveOpacity3 = 1293 - Drawable.resolveOpacity(i12, i12);
            int iIndexOf10 = 18 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i12, i12);
            char cAxisFromString3 = (char) ((-1) - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING));
            byte b4115 = (byte) i12;
            Object[] objArr5111 = new Object[1];
            l(b4115, b4115, (byte) $$a.length, objArr5111);
            objE6 = e.a(iResolveOpacity3, iIndexOf10, cAxisFromString3, 844058451, false, (String) objArr5111[i12], null);
        }
        j3 = ((Field) objE6).getLong(null);
        if (j3 != -1) {
            if (str != null) {
                length3 = str.length();
            } else {
                length3 = 0;
            }
            Object[] objArr5112 = {Integer.valueOf(length3), -1662343882};
            objE7 = e.e(1971195958);
            if (objE7 == null) {
                int i918 = (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 1292;
                int i919 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 19;
                char cNormalizeMetaState4 = (char) KeyEvent.normalizeMetaState(0);
                byte b519 = (byte) 0;
                byte b5110 = b519;
                Object[] objArr5113 = new Object[1];
                l(b519, b5110, (byte) (b5110 | 7), objArr5113);
                String str39 = (String) objArr5113[0];
                Class cls116 = Integer.TYPE;
                objE7 = e.a(i918, i919, cNormalizeMetaState4, -753260241, false, str39, new Class[]{cls116, cls116});
            }
            Object[] objArr5114 = (Object[]) ((Method) objE7).invoke(null, objArr5112);
            objE8 = e.e(-1812785082);
            if (objE8 == null) {
                int modifierMetaStateMask7 = ((byte) KeyEvent.getModifierMetaStateMask()) + 1294;
                int iIndexOf11 = 18 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0');
                char edgeSlop5 = (char) (ViewConfiguration.getEdgeSlop() >> 16);
                byte b5111 = (byte) 0;
                byte b5112 = b5111;
                Object[] objArr5115 = new Object[1];
                l(b5111, b5112, (byte) (b5112 | 8), objArr5115);
                objE8 = e.a(modifierMetaStateMask7, iIndexOf11, edgeSlop5, 899096927, false, (String) objArr5115[0], null);
            }
            ((Field) objE8).set(null, objArr5114);
            Long lValueOf12 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
            objE9 = e.e(-1809090998);
            if (objE9 == null) {
                int i9110 = 1293 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                int absoluteGravity6 = Gravity.getAbsoluteGravity(0, 0) + 19;
                char pressedStateDuration8 = (char) (ViewConfiguration.getPressedStateDuration() >> 16);
                byte b5113 = (byte) 0;
                Object[] objArr5116 = new Object[1];
                l(b5113, b5113, (byte) $$a.length, objArr5116);
                objE9 = e.a(i9110, absoluteGravity6, pressedStateDuration8, 844058451, false, (String) objArr5116[0], null);
            }
            ((Field) objE9).set(null, lValueOf12);
            objArr7 = objArr5114;
        } else {
            if (str != null) {
                length3 = str.length();
            } else {
                length3 = 0;
            }
            Object[] objArr5117 = {Integer.valueOf(length3), -1662343882};
            objE7 = e.e(1971195958);
            if (objE7 == null) {
                int i9111 = (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 1292;
                int i9112 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 19;
                char cNormalizeMetaState5 = (char) KeyEvent.normalizeMetaState(0);
                byte b5114 = (byte) 0;
                byte b5115 = b5114;
                Object[] objArr5118 = new Object[1];
                l(b5114, b5115, (byte) (b5115 | 7), objArr5118);
                String str310 = (String) objArr5118[0];
                Class cls117 = Integer.TYPE;
                objE7 = e.a(i9111, i9112, cNormalizeMetaState5, -753260241, false, str310, new Class[]{cls117, cls117});
            }
            Object[] objArr5119 = (Object[]) ((Method) objE7).invoke(null, objArr5117);
            objE8 = e.e(-1812785082);
            if (objE8 == null) {
                int modifierMetaStateMask8 = ((byte) KeyEvent.getModifierMetaStateMask()) + 1294;
                int iIndexOf12 = 18 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0');
                char edgeSlop6 = (char) (ViewConfiguration.getEdgeSlop() >> 16);
                byte b5116 = (byte) 0;
                byte b5117 = b5116;
                Object[] objArr51110 = new Object[1];
                l(b5116, b5117, (byte) (b5117 | 8), objArr51110);
                objE8 = e.a(modifierMetaStateMask8, iIndexOf12, edgeSlop6, 899096927, false, (String) objArr51110[0], null);
            }
            ((Field) objE8).set(null, objArr5119);
            Long lValueOf13 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
            objE9 = e.e(-1809090998);
            if (objE9 == null) {
                int i9113 = 1293 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                int absoluteGravity7 = Gravity.getAbsoluteGravity(0, 0) + 19;
                char pressedStateDuration9 = (char) (ViewConfiguration.getPressedStateDuration() >> 16);
                byte b5118 = (byte) 0;
                Object[] objArr51111 = new Object[1];
                l(b5118, b5118, (byte) $$a.length, objArr51111);
                objE9 = e.a(i9113, absoluteGravity7, pressedStateDuration9, 844058451, false, (String) objArr51111[0], null);
            }
            ((Field) objE9).set(null, lValueOf13);
            objArr7 = objArr5119;
        }
        i13 = ((int[]) objArr7[1])[0];
        i14 = ((int[]) objArr7[0])[0];
        if (i14 == i13) {
            f = (n + 63) % 128;
            objArr8 = new Object[]{new int[]{i1011}, new int[]{i1012}, new int[1]};
            int i10110 = ((int[]) objArr7[2])[0];
            int i10111 = ((int[]) objArr7[0])[0];
            int i10112 = ((int[]) objArr7[1])[0];
            int iIdentityHashCode12 = System.identityHashCode(this);
            int i10113 = (-1995412692) + ((~(iIdentityHashCode12 | 275847866)) * 216);
            int i10114 = ~iIdentityHashCode12;
            int i10115 = i10110 + i10113 + (((-33988865) | i10114) * (-216)) + (((~(i10114 | 275847866)) | 307671474) * 216);
            int i10116 = (i10115 << 13) ^ i10115;
            int i10117 = i10116 ^ (i10116 >>> 17);
            ((int[]) objArr8[2])[0] = i10117 ^ (i10117 << 5);
            c2 = 0;
        } else {
            Toast.makeText((Context) null, i14 / (((i14 - 1) * i14) % 2), 0).show();
            objArr8 = new Object[]{new int[]{i1019}, new int[]{i1110}, new int[1]};
            int i10118 = ((int[]) objArr7[2])[0];
            int i10119 = ((int[]) objArr7[0])[0];
            int i11110 = ((int[]) objArr7[1])[0];
            int id3 = (int) Thread.currentThread().getId();
            int i11111 = ~id3;
            int i11112 = i10118 + (-691185418) + (((~((-137099164) | i11111)) | (-446420178)) * (-865)) + ((~(id3 | 137099163)) * 865) + (((~((-446420178) | i11111)) | (~(i11111 | 137099163))) * 865);
            int i11113 = (i11112 << 13) ^ i11112;
            int i11114 = i11113 ^ (i11113 >>> 17);
            c2 = 0;
            ((int[]) objArr8[2])[0] = i11114 ^ (i11114 << 5);
        }
        Object[] objArr522 = new Object[1];
        k(null, 128 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), null, "¥ª©¥¨", objArr522);
        String strIntern5 = ((String) objArr522[c2]).intern();
        Object[] objArr523 = new Object[1];
        k(null, (SystemClock.elapsedRealtime() > r8 ? 1 : (SystemClock.elapsedRealtime() == r8 ? 0 : -1)) + 126, null, "\u0088\u0081\u0086\u008f\u0081", objArr523);
        String strConcat3 = strIntern5.concat(((String) objArr523[c2]).intern());
        int i11115 = ((int[]) objArr2[9])[c2];
        int i11116 = i11115 * i11115;
        int i11117 = -(1799764146 * i11115);
        int i11118 = (((i11116 ^ i11117) + ((i11116 & i11117) << 1)) - (~(-(i11115 * 1089254240)))) - (-1345211472);
        int i11119 = i11118 >> 19;
        int i12110 = (((i11119 & (-16383)) + (i11119 | (-16383))) / 8192) + 1;
        int i12111 = ((i11118 | i12110) << 1) - (i12110 ^ i11118);
        int i12112 = i11118 >> 26;
        int i12113 = ((i12112 ^ SignalFilter.MIN_RSSI) + ((i12112 & SignalFilter.MIN_RSSI) << 1)) / 64;
        int i12114 = -(i12111 ^ ((i12113 & 1) + (i12113 | 1)));
        int i12115 = (i12114 & 9) + (i12114 | 9);
        int i12116 = i12115 >> 24;
        int i12117 = (((i12116 & (-511)) + (i12116 | (-511))) / MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) + 1;
        int i12118 = 5735952 / (((-(((i12117 | 1) << 1) - (i12117 ^ 1))) & i12115) * 653);
        int i12119 = ((int[]) objArr31[3])[0];
        int i13110 = i12119 * i12119;
        int i13111 = -(1205610960 * i12119);
        int i13112 = ((i13110 | i13111) << 1) - (i13110 ^ i13111);
        int i13113 = -(i12119 * 1686416240);
        int i13114 = ((i13112 ^ i13113) + ((i13113 & i13112) << 1)) - 1469520896;
        int i13115 = i13114 >> 16;
        int i13116 = (((((-131071) | i13115) << 1) - (i13115 ^ (-131071))) / 65536) + 1;
        int i13117 = ((i13114 | i13116) << 1) - (i13116 ^ i13114);
        int i13118 = i13114 >> 21;
        int i13119 = (((i13118 | (-4095)) << 1) - (i13118 ^ (-4095))) / RecyclerView.n.FLAG_MOVED;
        int i14110 = -(i13117 ^ (((i13119 | 1) << 1) - (i13119 ^ 1)));
        int i14111 = ((i14110 | 4) << 1) - (i14110 ^ 4);
        int i14112 = i14111 >> 23;
        int i14113 = ((i14112 ^ (-1023)) + ((i14112 & (-1023)) << 1)) / 512;
        int i14114 = (i14113 ^ 1) + ((i14113 & 1) << 1);
        int i14115 = i12118 + (2741508 / (((-(((i14114 | 1) << 1) - (i14114 ^ 1))) & i14111) * 989));
        int i14116 = ((int[]) objArr40[3])[0];
        int i14117 = ((i14116 * i14116) - (~(-(614855899 * i14116)))) - 1;
        int i14118 = -(i14116 * 1747880849);
        int i14119 = (i14117 & i14118) + (i14118 | i14117);
        int i15110 = ((i14119 | (-992801948)) << 1) - ((-992801948) ^ i14119);
        int i15111 = i15110 >> 22;
        int i15112 = (i15110 - (~((((i15111 ^ (-2047)) + ((i15111 & (-2047)) << 1)) / 1024) + 1))) - 1;
        int i15113 = ((i15110 >> 28) - 31) / 16;
        int i15114 = (-(i15112 ^ (((i15113 | 1) << 1) - (i15113 ^ 1)))) + 4;
        int i15115 = i15114 >> 17;
        int i15116 = ((((-65535) | i15115) << 1) - (i15115 ^ (-65535))) / 32768;
        int i15117 = ((i15116 | 1) << 1) - (i15116 ^ 1);
        int i15118 = i14115 + (6161168 / ((i15114 & (-((i15117 & 1) + (i15117 | 1)))) * 1559));
        int i15119 = ((int[]) objArr6[3])[0];
        int i16110 = i15119 * i15119;
        int i16111 = -(1119396792 * i15119);
        int i16112 = (i16110 ^ i16111) + ((i16110 & i16111) << 1);
        int i16113 = -(i15119 * (-1512846200));
        int i16114 = (i16112 & i16113) + (i16113 | i16112);
        int i16115 = ((i16114 | (-1110572032)) << 1) - ((-1110572032) ^ i16114);
        int i16116 = ((i16115 >> 16) - 131071) / 65536;
        int i16117 = (i16116 & 1) + (i16116 | 1);
        int i16118 = (i16115 & i16117) + (i16117 | i16115);
        int i16119 = ((i16115 >> 22) - 2047) / 1024;
        int i17110 = -(i16118 ^ (((i16119 | 1) << 1) - (i16119 ^ 1)));
        int i17111 = (i17110 & 3) + (i17110 | 3);
        int i17112 = i17111 >> 29;
        int i17113 = ((i17112 & (-15)) + (i17112 | (-15))) / 8;
        int i17114 = (i17113 ^ 1) + ((i17113 & 1) << 1);
        int i17115 = i15118 + (1525923 / (((-((i17114 & 1) + (i17114 | 1))) & i17111) * 1371));
        int i17116 = ((int[]) objArr8[2])[0];
        int i17117 = i17116 * i17116;
        int i17118 = -(2104306309 * i17116);
        int i17119 = (i17117 ^ i17118) + ((i17117 & i17118) << 1);
        int i18110 = -(i17116 * 259253235);
        int i18111 = (i17119 & i18110) + (i18110 | i17119);
        int i18112 = (i18111 & 1810912784) + (1810912784 | i18111);
        int i18113 = i18112 >> 15;
        int i18114 = (((((-262143) | i18113) << 1) - (i18113 ^ (-262143))) / 131072) + 1;
        int i18115 = ((i18112 | i18114) << 1) - (i18114 ^ i18112);
        int i18116 = i18112 >> 19;
        int i18117 = ((i18116 & (-16383)) + (i18116 | (-16383))) / 8192;
        int i18118 = -(i18115 ^ ((i18117 ^ 1) + ((i18117 & 1) << 1)));
        int i18119 = (i18118 ^ 2) + ((i18118 & 2) << 1);
        int i1910 = i18119 >> 16;
        Intrinsics.checkNotNullParameter(str, strConcat3.substring(i17115 + ((-2237020) / (((-((((((-131071) | i1910) << 1) - (i1910 ^ (-131071))) / 65536) + 2)) & i18119) * 370))));
        this.c.deleteEntry(str);
    }

    static void b() {
        d = new char[]{10460, 10447, 10433, 10291, 10446, 10436, 10383, 10290, 10450, 10292, 10289, 10432, 10440, 10466, 10441, 10434, 10442, 10445, 10451, 10492, 10295, 10449, 10437, 10288, 10435, 10477, 10487, 10457, 10380, 10439, 10464, 10467, 10472, 10476, 10369, 10381, 10490, 10377, 10474, 10482, 10483, 10485, 10443, 10438, 10469, 10382};
        e = 359803069;
        b = true;
        i = true;
        g = new char[]{62885, 62951, 62882, 62966, 62884, 62912, 62929, 62936, 62967, 62940, 62959, 62905, 62954, 62880, 62939, 62928, 62927, 62903, 62907, 62974, 62960, 62883, 62891, 62947, 62973, 62945, 62964, 62970, 62961, 62930, 62944, 62975, 62915, 62968, 62881, 62949, 62886, 62904, 62908, 62887, 62971, 62909, 62911, 62969, 62941, 62972, 62962, 62935, 62950};
        h = (char) 49166;
    }

    /* JADX WARN: Code duplicated, block: B:126:0x0aa6  */
    /* JADX WARN: Code duplicated, block: B:136:0x0bc2  */
    /* JADX WARN: Code duplicated, block: B:138:0x0bc8  */
    /* JADX WARN: Code duplicated, block: B:141:0x0be9 A[Catch: all -> 0x1388, TryCatch #1 {all -> 0x1388, blocks: (B:171:0x0ea0, B:173:0x0ebb, B:174:0x0ef8, B:139:0x0bca, B:141:0x0be9, B:143:0x0c28), top: B:219:0x0bca }] */
    /* JADX WARN: Code duplicated, block: B:142:0x0c26  */
    /* JADX WARN: Code duplicated, block: B:146:0x0c3b  */
    /* JADX WARN: Code duplicated, block: B:151:0x0c96  */
    /* JADX WARN: Code duplicated, block: B:152:0x0cce  */
    /* JADX WARN: Code duplicated, block: B:16:0x0160  */
    /* JADX WARN: Code duplicated, block: B:18:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:24:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:26:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:27:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:30:0x0237  */
    /* JADX WARN: Code duplicated, block: B:32:0x0240  */
    /* JADX WARN: Code duplicated, block: B:37:0x029c  */
    /* JADX WARN: Code duplicated, block: B:38:0x02d3  */
    public final boolean e(@NotNull String str, @NotNull byte[] bArr) throws Throwable {
        int i2;
        int i3;
        Context applicationContext;
        int length;
        Object[] objArr;
        Object objE;
        Object objE2;
        int i4;
        int i5;
        Object[] objArr2;
        Object[] objArr3;
        Object[] objArr4;
        int length2;
        char c2;
        Object[] objArr5;
        char c3;
        int length3;
        Object objE3;
        Object[] objArr6;
        Object objE4;
        Object objE5;
        Object[] objArr7;
        Integer num = 0;
        Object[] objArr8 = new Object[1];
        k(null, Gravity.getAbsoluteGravity(0, 0) + SignalFilter.MAX_RSSI, null, "\u0091\u0090\u0085\u008f\u008e\u008d\u008c\u008b\u0088\u008a\u0089\u0087\u0088\u0085\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081", objArr8);
        String strIntern = ((String) objArr8[0]).intern();
        Object[] objArr9 = new Object[1];
        k(null, (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 128, null, "\u008c\u008d\u0086\u008b\u008f\u0081\u008c\u0093\u0083\u008c\u0088\u0092\u0081\u008f\u008c", objArr9);
        String strIntern2 = ((String) objArr9[0]).intern();
        Object objE6 = e.e(1248209080);
        if (objE6 == null) {
            int iMakeMeasureSpec = 1105 - View.MeasureSpec.makeMeasureSpec(0, 0);
            int i10 = 18 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1));
            char packedPositionChild = (char) (3185 - ExpandableListView.getPackedPositionChild(0L));
            byte b2 = (byte) 0;
            byte b3 = b2;
            Object[] objArr10 = new Object[1];
            l(b2, b3, (byte) (b3 | 8), objArr10);
            objE6 = e.a(iMakeMeasureSpec, i10, packedPositionChild, -335408735, false, (String) objArr10[0], null);
        }
        long j2 = ((Field) objE6).getLong(null);
        if (j2 != -1) {
            n = (f + 9) % 128;
            if (j2 + 1917 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                Object objE7 = e.e(1250979643);
                if (objE7 == null) {
                    int scrollDefaultDelay = 1105 - (ViewConfiguration.getScrollDefaultDelay() >> 16);
                    int packedPositionType = 18 - ExpandableListView.getPackedPositionType(0L);
                    char cArgb = (char) (3186 - Color.argb(0, 0, 0, 0));
                    byte b4 = (byte) 0;
                    i2 = 3;
                    byte b5 = b4;
                    i3 = 2;
                    Object[] objArr11 = new Object[1];
                    l(b4, b5, (byte) (b5 + 5), objArr11);
                    objE7 = e.a(scrollDefaultDelay, packedPositionType, cArgb, -319531486, false, (String) objArr11[0], null);
                } else {
                    i2 = 3;
                    i3 = 2;
                }
                Object[] objArr12 = (Object[]) ((Field) objE7).get(null);
                objArr = new Object[4];
                objArr[0] = new int[]{i};
                objArr[1] = new int[]{i};
                objArr[i2] = new int[1];
                int i11 = ((int[]) objArr12[0])[0];
                int i12 = ((int[]) objArr12[1])[0];
                objArr[i3] = (String) objArr12[i3];
                int elapsedCpuTime = (int) Process.getElapsedCpuTime();
                int i13 = 1737509456 + (((-547072091) | elapsedCpuTime) * (-627)) + (((~((-157570982) | elapsedCpuTime)) | 570142463) * (-627)) + (((~(elapsedCpuTime | 570142463)) | (~((~elapsedCpuTime) | 157570981))) * 627) + 1662094969;
                int i14 = (i13 << 13) ^ i13;
                int i15 = i14 ^ (i14 >>> 17);
                ((int[]) objArr[i2])[0] = i15 ^ (i15 << 5);
            } else {
                i2 = 3;
                i3 = 2;
                Object[] objArr13 = new Object[1];
                k(null, (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + SignalFilter.MAX_RSSI, null, "\u0083\u0081\u008c\u0084\u0097\u0096\u008a\u008b\u0086\u0095\u0086\u008b\u0090\u0094\u0087\u0092\u0092\u0081\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081", objArr13);
                Class<?> cls = Class.forName(((String) objArr13[0]).intern());
                Object[] objArr14 = new Object[1];
                k(null, 127 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0), null, "\u0082\u0085\u0086\u008b\u0081\u0090\u0086\u008f\u0092\u0092\u0094\u008b\u0082\u008c\u0084\u0084\u0098\u0090", objArr14);
                applicationContext = (Context) cls.getMethod(((String) objArr14[0]).intern(), null).invoke(null, null);
                if (applicationContext != null) {
                    f = (n + 55) % 128;
                    if ((applicationContext instanceof ContextWrapper) || ((ContextWrapper) applicationContext).getBaseContext() != null) {
                        applicationContext = applicationContext.getApplicationContext();
                    } else {
                        applicationContext = null;
                    }
                }
                if (str != null) {
                    length = str.length();
                } else {
                    length = 0;
                }
                try {
                    Object[] objArr15 = {applicationContext, Integer.valueOf(length), num, 1662094969};
                    byte b10 = (byte) ($$e & 189);
                    byte[] bArr2 = $$d;
                    Object[] objArr16 = new Object[1];
                    p(b10, bArr2[22], (short) 77, objArr16);
                    Class<?> cls2 = Class.forName((String) objArr16[0]);
                    Object[] objArr17 = new Object[1];
                    p(bArr2[556], bArr2[24], (short) 118, objArr17);
                    String str2 = (String) objArr17[0];
                    Object[] objArr18 = new Object[1];
                    q(new int[]{0, 23, 0, 8}, true, "\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000", objArr18);
                    Class<?> cls3 = Class.forName((String) objArr18[0]);
                    Class cls4 = Integer.TYPE;
                    objArr = (Object[]) cls2.getMethod(str2, cls3, cls4, cls4, cls4).invoke(null, objArr15);
                    if (applicationContext != null) {
                        objE = e.e(1250979643);
                        if (objE == null) {
                            int i16 = (ExpandableListView.getPackedPositionForChild(0, 0) > r10 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == r10 ? 0 : -1)) + 1106;
                            int offsetBefore = TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 18;
                            char scrollBarSize = (char) ((ViewConfiguration.getScrollBarSize() >> 8) + 3186);
                            byte b11 = (byte) 0;
                            byte b12 = b11;
                            Object[] objArr19 = new Object[1];
                            l(b11, b12, (byte) (b12 + 5), objArr19);
                            objE = e.a(i16, offsetBefore, scrollBarSize, -319531486, false, (String) objArr19[0], null);
                        }
                        ((Field) objE).set(null, objArr);
                        try {
                            Long lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                            objE2 = e.e(1248209080);
                            if (objE2 == null) {
                                int iArgb = Color.argb(0, 0, 0, 0) + 1105;
                                int iLastIndexOf = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 19;
                                char gidForName = (char) (3185 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING));
                                byte b13 = (byte) 0;
                                byte b14 = b13;
                                i4 = 0;
                                Object[] objArr20 = new Object[1];
                                l(b13, b14, (byte) (b14 | 8), objArr20);
                                objE2 = e.a(iArgb, iLastIndexOf, gidForName, -335408735, false, (String) objArr20[0], null);
                            } else {
                                i4 = 0;
                            }
                            ((Field) objE2).set(null, lValueOf);
                            f = (n + 125) % 128;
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
            i4 = 0;
        } else {
            i2 = 3;
            i3 = 2;
            Object[] objArr110 = new Object[1];
            k(null, (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + SignalFilter.MAX_RSSI, null, "\u0083\u0081\u008c\u0084\u0097\u0096\u008a\u008b\u0086\u0095\u0086\u008b\u0090\u0094\u0087\u0092\u0092\u0081\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081", objArr110);
            Class<?> cls5 = Class.forName(((String) objArr110[0]).intern());
            Object[] objArr111 = new Object[1];
            k(null, 127 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0), null, "\u0082\u0085\u0086\u008b\u0081\u0090\u0086\u008f\u0092\u0092\u0094\u008b\u0082\u008c\u0084\u0084\u0098\u0090", objArr111);
            applicationContext = (Context) cls5.getMethod(((String) objArr111[0]).intern(), null).invoke(null, null);
            if (applicationContext != null) {
                f = (n + 55) % 128;
                if (applicationContext instanceof ContextWrapper) {
                    applicationContext = applicationContext.getApplicationContext();
                } else {
                    applicationContext = applicationContext.getApplicationContext();
                }
            }
            if (str != null) {
                length = str.length();
            } else {
                length = 0;
            }
            Object[] objArr112 = {applicationContext, Integer.valueOf(length), num, 1662094969};
            byte b15 = (byte) ($$e & 189);
            byte[] bArr3 = $$d;
            Object[] objArr113 = new Object[1];
            p(b15, bArr3[22], (short) 77, objArr113);
            Class<?> cls6 = Class.forName((String) objArr113[0]);
            Object[] objArr114 = new Object[1];
            p(bArr3[556], bArr3[24], (short) 118, objArr114);
            String str3 = (String) objArr114[0];
            Object[] objArr115 = new Object[1];
            q(new int[]{0, 23, 0, 8}, true, "\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000", objArr115);
            Class<?> cls7 = Class.forName((String) objArr115[0]);
            Class cls8 = Integer.TYPE;
            objArr = (Object[]) cls6.getMethod(str3, cls7, cls8, cls8, cls8).invoke(null, objArr112);
            if (applicationContext != null) {
                objE = e.e(1250979643);
                if (objE == null) {
                    int i17 = (ExpandableListView.getPackedPositionForChild(0, 0) > r10 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == r10 ? 0 : -1)) + 1106;
                    int offsetBefore2 = TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 18;
                    char scrollBarSize2 = (char) ((ViewConfiguration.getScrollBarSize() >> 8) + 3186);
                    byte b16 = (byte) 0;
                    byte b17 = b16;
                    Object[] objArr116 = new Object[1];
                    l(b16, b17, (byte) (b17 + 5), objArr116);
                    objE = e.a(i17, offsetBefore2, scrollBarSize2, -319531486, false, (String) objArr116[0], null);
                }
                ((Field) objE).set(null, objArr);
                Long lValueOf2 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                objE2 = e.e(1248209080);
                if (objE2 == null) {
                    int iArgb2 = Color.argb(0, 0, 0, 0) + 1105;
                    int iLastIndexOf2 = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 19;
                    char gidForName2 = (char) (3185 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING));
                    byte b18 = (byte) 0;
                    byte b19 = b18;
                    i4 = 0;
                    Object[] objArr21 = new Object[1];
                    l(b18, b19, (byte) (b19 | 8), objArr21);
                    objE2 = e.a(iArgb2, iLastIndexOf2, gidForName2, -335408735, false, (String) objArr21[0], null);
                } else {
                    i4 = 0;
                }
                ((Field) objE2).set(null, lValueOf2);
                f = (n + 125) % 128;
            } else {
                i4 = 0;
            }
        }
        int i18 = ((int[]) objArr[1])[i4];
        int i19 = ((int[]) objArr[i4])[i4];
        if (i19 == i18) {
            objArr2 = new Object[4];
            int[] iArr = new int[1];
            objArr2[i4] = iArr;
            int[] iArr2 = new int[1];
            objArr2[1] = iArr2;
            objArr2[i2] = new int[1];
            int i20 = ((int[]) objArr[i2])[i4];
            int i21 = ((int[]) objArr[i4])[i4];
            int i22 = ((int[]) objArr[1])[i4];
            String str4 = (String) objArr[i3];
            iArr[i4] = i21;
            iArr2[i4] = i22;
            objArr2[i3] = str4;
            int iIdentityHashCode = System.identityHashCode(this);
            int i23 = i20 + ((((-1051949852) + (((~((-1029392755) | iIdentityHashCode)) | 738199858) * 1504)) + ((~(iIdentityHashCode | (-291192897))) * (-1504))) - 371360768);
            int i24 = (i23 << 13) ^ i23;
            int i25 = i24 ^ (i24 >>> 17);
            ((int[]) objArr2[i2])[i4] = i25 ^ (i25 << 5);
            i5 = i4;
        } else {
            int i26 = i4;
            Toast.makeText((Context) null, i19 / (((i19 - 1) * i19) % 2), i26).show();
            Object[] objArr22 = new Object[4];
            int[] iArr3 = new int[1];
            objArr22[i26] = iArr3;
            int[] iArr4 = new int[1];
            objArr22[1] = iArr4;
            objArr22[i2] = new int[1];
            int i27 = ((int[]) objArr[i2])[i26];
            int i28 = ((int[]) objArr[i26])[i26];
            int i29 = ((int[]) objArr[1])[i26];
            String str5 = (String) objArr[i3];
            iArr3[i26] = i28;
            iArr4[i26] = i29;
            objArr22[i3] = str5;
            int i30 = ~System.identityHashCode(this);
            int i31 = i27 + ((((~((-943902154) | i30)) | 805308617) * (-241)) - 1393685781) + (((~(i30 | (-138593537))) | (-1021497326)) * 241);
            int i32 = (i31 << 13) ^ i31;
            int i33 = i32 ^ (i32 >>> 17);
            i5 = 0;
            ((int[]) objArr22[i2])[0] = i33 ^ (i33 << 5);
            objArr2 = objArr22;
        }
        Object objE8 = e.e(1250056122);
        if (objE8 == null) {
            int defaultSize = 1105 - View.getDefaultSize(i5, i5);
            int i34 = (ExpandableListView.getPackedPositionForChild(i5, i5) > r10 ? 1 : (ExpandableListView.getPackedPositionForChild(i5, i5) == r10 ? 0 : -1)) + 19;
            char jumpTapTimeout = (char) ((ViewConfiguration.getJumpTapTimeout() >> 16) + 3186);
            byte b20 = (byte) i5;
            byte b21 = b20;
            Object[] objArr23 = new Object[1];
            l(b20, b21, (byte) (b21 | 6), objArr23);
            objE8 = e.a(defaultSize, i34, jumpTapTimeout, -320442717, false, (String) objArr23[i5], null);
        }
        long j3 = ((Field) objE8).getLong(null);
        if (j3 != -1 && j3 + 1959 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            Object objE9 = e.e(1255597248);
            if (objE9 == null) {
                int scrollDefaultDelay2 = (ViewConfiguration.getScrollDefaultDelay() >> 16) + 1105;
                int i35 = 18 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
                char cAxisFromString = (char) (MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 3187);
                byte b22 = (byte) 0;
                byte b23 = b22;
                Object[] objArr24 = new Object[1];
                l(b22, b23, b23, objArr24);
                objE9 = e.a(scrollDefaultDelay2, i35, cAxisFromString, -323822119, false, (String) objArr24[0], null);
            }
            Object[] objArr25 = (Object[]) ((Field) objE9).get(null);
            objArr3 = new Object[4];
            objArr3[0] = new int[]{i};
            objArr3[1] = new int[]{i};
            objArr3[i2] = new int[1];
            int i36 = ((int[]) objArr25[0])[0];
            int i37 = ((int[]) objArr25[1])[0];
            objArr3[i3] = (String) objArr25[i3];
            int iIdentityHashCode2 = System.identityHashCode(this);
            int i38 = (-2026114044) + (((~(464602349 | iIdentityHashCode2)) | 263111095) * 672);
            int i39 = ~iIdentityHashCode2;
            int i40 = i38 + (((~(iIdentityHashCode2 | 263111095)) | (~((-464602350) | i39))) * (-672)) + (((~((-263111096) | i39)) | 68059410) * 672) + 1482015390;
            int i41 = (i40 << 13) ^ i40;
            int i42 = i41 ^ (i41 >>> 17);
            ((int[]) objArr3[i2])[0] = i42 ^ (i42 << 5);
        } else {
            int length4 = str != null ? str.length() : 0;
            Object[] objArr26 = new Object[i3];
            objArr26[1] = 1482015390;
            objArr26[0] = Integer.valueOf(length4);
            byte[] bArr4 = $$d;
            byte b24 = (byte) (-bArr4[8]);
            byte b25 = bArr4[22];
            Object[] objArr27 = new Object[1];
            p(b24, b25, (short) (b25 | 116), objArr27);
            Class<?> cls9 = Class.forName((String) objArr27[0]);
            Object[] objArr28 = new Object[1];
            p(bArr4[556], bArr4[24], (short) 118, objArr28);
            String str6 = (String) objArr28[0];
            Class cls10 = Integer.TYPE;
            objArr3 = (Object[]) cls9.getMethod(str6, cls10, cls10).invoke(null, objArr26);
            Object objE10 = e.e(1255597248);
            if (objE10 == null) {
                int offsetAfter = 1105 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0);
                int iRgb = Color.rgb(0, 0, 0) + 16777234;
                char maximumDrawingCacheSize = (char) ((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 3186);
                byte b26 = (byte) 0;
                byte b27 = b26;
                Object[] objArr29 = new Object[1];
                l(b26, b27, b27, objArr29);
                objE10 = e.a(offsetAfter, iRgb, maximumDrawingCacheSize, -323822119, false, (String) objArr29[0], null);
            }
            ((Field) objE10).set(null, objArr3);
            try {
                Long lValueOf3 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                Object objE11 = e.e(1250056122);
                if (objE11 == null) {
                    int i43 = 1105 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1));
                    int keyRepeatTimeout = (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 18;
                    char packedPositionGroup = (char) (ExpandableListView.getPackedPositionGroup(r10) + 3186);
                    byte b28 = (byte) 0;
                    byte b29 = b28;
                    Object[] objArr30 = new Object[1];
                    l(b28, b29, (byte) (b29 | 6), objArr30);
                    objE11 = e.a(i43, keyRepeatTimeout, packedPositionGroup, -320442717, false, (String) objArr30[0], null);
                }
                ((Field) objE11).set(null, lValueOf3);
            } catch (Exception unused2) {
                throw new RuntimeException();
            }
        }
        int i44 = ((int[]) objArr3[1])[0];
        int i45 = ((int[]) objArr3[0])[0];
        if (i45 == i44) {
            objArr4 = new Object[4];
            objArr4[0] = new int[]{i};
            objArr4[1] = new int[]{i};
            objArr4[i2] = new int[1];
            int i46 = ((int[]) objArr3[i2])[0];
            int i47 = ((int[]) objArr3[0])[0];
            int i48 = ((int[]) objArr3[1])[0];
            objArr4[2] = (String) objArr3[2];
            int i49 = ~System.identityHashCode(this);
            int i50 = i46 + 1441552880 + (((~((-725605761) | i49)) | (-2107685)) * (-933)) + (((~(i49 | (-2107685))) | 8228) * 933) + 1606981031;
            int i51 = (i50 << 13) ^ i50;
            int i52 = i51 ^ (i51 >>> 17);
            ((int[]) objArr4[i2])[0] = i52 ^ (i52 << 5);
        } else {
            new ArrayList().add((String) objArr3[2]);
            Toast.makeText((Context) null, i45 / (((i45 - 1) * i45) % 2), 0).show();
            objArr4 = new Object[4];
            objArr4[0] = new int[]{i};
            objArr4[1] = new int[]{i};
            objArr4[i2] = new int[1];
            int i53 = ((int[]) objArr3[i2])[0];
            int i54 = ((int[]) objArr3[0])[0];
            int i55 = ((int[]) objArr3[1])[0];
            objArr4[2] = (String) objArr3[2];
            int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
            int i56 = i53 + (-2082667436) + ((~((~startElapsedRealtime) | 452982111)) * (-116)) + ((451745103 | startElapsedRealtime) * 116) + (((~(startElapsedRealtime | (-275968342))) | 274731333) * 116);
            int i57 = (i56 << 13) ^ i56;
            int i58 = i57 ^ (i57 >>> 17);
            ((int[]) objArr4[i2])[0] = i58 ^ (i58 << 5);
        }
        Object objE12 = e.e(1249132601);
        if (objE12 == null) {
            int longPressTimeout = 1105 - (ViewConfiguration.getLongPressTimeout() >> 16);
            int i59 = (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 18;
            char packedPositionType2 = (char) (3186 - ExpandableListView.getPackedPositionType(r10));
            byte b30 = (byte) 0;
            byte b31 = b30;
            Object[] objArr31 = new Object[1];
            l(b30, b31, (byte) (b31 | 7), objArr31);
            objE12 = e.a(longPressTimeout, i59, packedPositionType2, -334464736, false, (String) objArr31[0], null);
        }
        long j4 = ((Field) objE12).getLong(null);
        if (j4 != -1 && j4 + 1874 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            f = (n + 35) % 128;
            Object objE13 = e.e(1251903164);
            if (objE13 == null) {
                int iIndexOf = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 1106;
                int pressedStateDuration = 18 - (ViewConfiguration.getPressedStateDuration() >> 16);
                char cCombineMeasuredStates = (char) (3186 - View.combineMeasuredStates(0, 0));
                byte b32 = (byte) 0;
                Object[] objArr32 = new Object[1];
                l(b32, b32, (byte) $$a.length, objArr32);
                objE13 = e.a(iIndexOf, pressedStateDuration, cCombineMeasuredStates, -319111259, false, (String) objArr32[0], null);
            }
            Object[] objArr33 = (Object[]) ((Field) objE13).get(null);
            objArr5 = new Object[4];
            objArr5[0] = new int[]{i};
            objArr5[1] = new int[]{i};
            objArr5[i2] = new int[1];
            int i60 = ((int[]) objArr33[0])[0];
            int i61 = ((int[]) objArr33[1])[0];
            objArr5[2] = (String) objArr33[2];
            int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
            int i62 = ~iMaxMemory;
            int i63 = (~((-226427994) | i62)) | 1967120;
            int i64 = ~(iMaxMemory | (-276824579));
            int i65 = ((((-1972125790) + ((i63 | i64) * (-713))) + (i64 * 1426)) + ((~((-501285452) | i62)) * 713)) - 376419645;
            int i66 = (i65 << 13) ^ i65;
            int i67 = i66 ^ (i66 >>> 17);
            ((int[]) objArr5[i2])[0] = i67 ^ (i67 << 5);
            f = (n + 11) % 128;
            num = num;
            c2 = 5;
        } else {
            Object[] objArr34 = new Object[1];
            k(null, Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 128, null, "\u0083\u0081\u008c\u0084\u0097\u0096\u008a\u008b\u0086\u0095\u0086\u008b\u0090\u0094\u0087\u0092\u0092\u0081\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081", objArr34);
            Class<?> cls11 = Class.forName(((String) objArr34[0]).intern());
            Object[] objArr35 = new Object[1];
            k(null, 127 - (Process.myTid() >> 22), null, "\u0082\u0085\u0086\u008b\u0081\u0090\u0086\u008f\u0092\u0092\u0094\u008b\u0082\u008c\u0084\u0084\u0098\u0090", objArr35);
            Context applicationContext2 = (Context) cls11.getMethod(((String) objArr35[0]).intern(), null).invoke(null, null);
            if (applicationContext2 != null) {
                applicationContext2 = ((applicationContext2 instanceof ContextWrapper) && ((ContextWrapper) applicationContext2).getBaseContext() == null) ? null : applicationContext2.getApplicationContext();
            }
            if (str != null) {
                n = (f + 59) % 128;
                length2 = str.length();
            } else {
                length2 = 0;
            }
            Object[] objArr36 = new Object[i2];
            objArr36[2] = -376419645;
            objArr36[1] = Integer.valueOf(length2);
            objArr36[0] = applicationContext2;
            Object[] objArr37 = new Object[1];
            k(null, View.combineMeasuredStates(0, 0) + SignalFilter.MAX_RSSI, null, "\u0088\u0084\u008c\u008b\u008c\u008d\u0081\u0084\u0081\u009a\u008c\u0091\u0094\u008f\u0081\u0082\u0086\u008d\u0084\u008c\u0096\u0087\u0088\u0088\u008c\u0090\u0090\u0081\u0087\u0088\u0085\u008c\u0088\u0087\u008a\u0085\u008f\u0099\u0081\u0081\u0088\u0088\u0081\u0087\u008d\u0085\u0090", objArr37);
            Class<?> cls12 = Class.forName(((String) objArr37[0]).intern());
            byte[] bArr5 = $$d;
            c2 = 5;
            Object[] objArr38 = new Object[1];
            p(bArr5[556], (byte) (-bArr5[5]), (short) 77, objArr38);
            String str7 = (String) objArr38[0];
            Object[] objArr39 = new Object[1];
            q(new int[]{0, 23, 0, 8}, true, "\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000", objArr39);
            Class<?> cls13 = Class.forName((String) objArr39[0]);
            Class cls14 = Integer.TYPE;
            objArr5 = (Object[]) cls12.getMethod(str7, cls13, cls14, cls14).invoke(null, objArr36);
            if (applicationContext2 != null) {
                Object objE14 = e.e(1251903164);
                if (objE14 == null) {
                    int iAlpha = 1105 - Color.alpha(0);
                    int iIndexOf2 = 18 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING);
                    char keyRepeatDelay = (char) (3186 - (ViewConfiguration.getKeyRepeatDelay() >> 16));
                    byte b33 = (byte) 0;
                    Object[] objArr40 = new Object[1];
                    l(b33, b33, (byte) $$a.length, objArr40);
                    objE14 = e.a(iAlpha, iIndexOf2, keyRepeatDelay, -319111259, false, (String) objArr40[0], null);
                }
                ((Field) objE14).set(null, objArr5);
                try {
                    Long lValueOf4 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    Object objE15 = e.e(1249132601);
                    if (objE15 == null) {
                        int windowTouchSlop = 1105 - (ViewConfiguration.getWindowTouchSlop() >> 8);
                        int iMakeMeasureSpec2 = 18 - View.MeasureSpec.makeMeasureSpec(0, 0);
                        char keyRepeatDelay2 = (char) ((ViewConfiguration.getKeyRepeatDelay() >> 16) + 3186);
                        byte b34 = (byte) 0;
                        byte b35 = b34;
                        Object[] objArr41 = new Object[1];
                        l(b34, b35, (byte) (b35 | 7), objArr41);
                        objE15 = e.a(windowTouchSlop, iMakeMeasureSpec2, keyRepeatDelay2, -334464736, false, (String) objArr41[0], null);
                    }
                    ((Field) objE15).set(null, lValueOf4);
                } catch (Exception unused3) {
                    throw new RuntimeException();
                }
            } else {
                num = num;
            }
        }
        if (((int[]) objArr5[0])[0] == ((int[]) objArr5[1])[0]) {
            n = (f + 111) % 128;
            Object[] objArr42 = {new int[]{i}, new int[]{i}, str, new int[1]};
            int i68 = ((int[]) objArr5[3])[0];
            int i69 = ((int[]) objArr5[0])[0];
            int i70 = ((int[]) objArr5[1])[0];
            String str8 = (String) objArr5[2];
            int iIdentityHashCode3 = System.identityHashCode(this);
            int i71 = ~iIdentityHashCode3;
            int i72 = i68 + (((~((-384318473) | i71)) | (~(iIdentityHashCode3 | 343394972))) * 959) + 136783567 + (((~(iIdentityHashCode3 | (-384318473))) | (~(i71 | 343394972))) * 959);
            int i73 = (i72 << 13) ^ i72;
            int i74 = i73 ^ (i73 >>> 17);
            ((int[]) objArr42[3])[0] = i74 ^ (i74 << 5);
            Object objE16 = e.e(-985596756);
            if (objE16 == null) {
                int capsMode = 1217 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                int keyRepeatTimeout2 = (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 19;
                char deadChar = (char) KeyEvent.getDeadChar(0, 0);
                byte b36 = (byte) 0;
                byte b37 = b36;
                Object[] objArr43 = new Object[1];
                l(b36, b37, (byte) (b37 | 8), objArr43);
                objE16 = e.a(capsMode, keyRepeatTimeout2, deadChar, 1663354293, false, (String) objArr43[0], null);
            }
            long j5 = ((Field) objE16).getLong(null);
            char c4 = 7;
            if (j5 != -1) {
                int i75 = n + 91;
                f = i75 % 128;
                if (i75 % 2 == 0 ? j5 + 2037 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue() : j5 - 2037 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, new Class[1]).invoke(null, new Object[1])).longValue()) {
                    Object objE17 = e.e(-981902672);
                    if (objE17 == null) {
                        int longPressTimeout2 = (ViewConfiguration.getLongPressTimeout() >> 16) + 1217;
                        int scrollBarSize3 = (ViewConfiguration.getScrollBarSize() >> 8) + 19;
                        char bitsPerPixel = (char) (ImageFormat.getBitsPerPixel(0) + 1);
                        byte b38 = (byte) 0;
                        c3 = 6;
                        Object[] objArr44 = new Object[1];
                        l(b38, b38, (byte) $$a.length, objArr44);
                        objE17 = e.a(longPressTimeout2, scrollBarSize3, bitsPerPixel, 1662870441, false, (String) objArr44[0], null);
                    } else {
                        c3 = 6;
                    }
                    Object[] objArr45 = (Object[]) ((Field) objE17).get(null);
                    objArr6 = new Object[10];
                    objArr6[4] = new int[]{i};
                    objArr6[8] = new int[]{i};
                    objArr6[9] = new int[1];
                    int i76 = ((int[]) objArr45[4])[0];
                    int i77 = ((int[]) objArr45[8])[0];
                    String str9 = (String) objArr45[c2];
                    String str10 = (String) objArr45[3];
                    String str11 = (String) objArr45[7];
                    String str12 = (String) objArr45[1];
                    String str13 = (String) objArr45[0];
                    String str14 = (String) objArr45[c3];
                    String str15 = (String) objArr45[2];
                    objArr6[c2] = str9;
                    objArr6[3] = str10;
                    objArr6[7] = str11;
                    objArr6[1] = str12;
                    objArr6[0] = str13;
                    objArr6[c3] = str14;
                    objArr6[2] = str15;
                    int id = (int) Thread.currentThread().getId();
                    int i78 = ~id;
                    int i79 = (((1934035250 + (((~(803131391 | i78)) | 185237635) * 220)) + (((~(i78 | 726306215)) | 262062811) * (-440))) + ((id | 803131391) * 220)) - 111674381;
                    int i80 = (i79 << 13) ^ i79;
                    int i81 = i80 ^ (i80 >>> 17);
                    ((int[]) objArr6[9])[0] = i81 ^ (i81 << 5);
                    objArr42 = objArr42;
                    c4 = 7;
                } else {
                    c3 = 6;
                    if (str != null) {
                        length3 = str.length();
                    } else {
                        length3 = 0;
                    }
                    try {
                        Object[] objArr46 = {Integer.valueOf(length3), num, -111674381};
                        objE3 = e.e(249143945);
                        if (objE3 == null) {
                            int packedPositionGroup2 = 1217 - ExpandableListView.getPackedPositionGroup(r10);
                            int capsMode2 = TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 19;
                            char cIndexOf = (char) ((-1) - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0));
                            byte b39 = (byte) 0;
                            byte b40 = b39;
                            Object[] objArr47 = new Object[1];
                            l(b39, b40, (byte) (b40 | 7), objArr47);
                            String str16 = (String) objArr47[0];
                            Class cls15 = Integer.TYPE;
                            objE3 = e.a(packedPositionGroup2, capsMode2, cIndexOf, -1463968880, false, str16, new Class[]{cls15, cls15, cls15});
                        }
                        objArr6 = (Object[]) ((Method) objE3).invoke(null, objArr46);
                        objE4 = e.e(-981902672);
                        if (objE4 == null) {
                            int iAlpha2 = 1217 - Color.alpha(0);
                            int iIndexOf3 = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 20;
                            char cResolveSize = (char) View.resolveSize(0, 0);
                            byte b41 = (byte) 0;
                            Object[] objArr48 = new Object[1];
                            l(b41, b41, (byte) $$a.length, objArr48);
                            objE4 = e.a(iAlpha2, iIndexOf3, cResolveSize, 1662870441, false, (String) objArr48[0], null);
                        }
                        ((Field) objE4).set(null, objArr6);
                        try {
                            Long lValueOf5 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                            objE5 = e.e(-985596756);
                            if (objE5 == null) {
                                int iNormalizeMetaState = 1217 - KeyEvent.normalizeMetaState(0);
                                int edgeSlop = (ViewConfiguration.getEdgeSlop() >> 16) + 19;
                                char cResolveSizeAndState = (char) View.resolveSizeAndState(0, 0, 0);
                                byte b42 = (byte) 0;
                                byte b43 = b42;
                                Object[] objArr49 = new Object[1];
                                l(b42, b43, (byte) (b43 | 8), objArr49);
                                objE5 = e.a(iNormalizeMetaState, edgeSlop, cResolveSizeAndState, 1663354293, false, (String) objArr49[0], null);
                            }
                            ((Field) objE5).set(null, lValueOf5);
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
                }
            } else {
                c3 = 6;
                if (str != null) {
                    length3 = str.length();
                } else {
                    length3 = 0;
                }
                Object[] objArr410 = {Integer.valueOf(length3), num, -111674381};
                objE3 = e.e(249143945);
                if (objE3 == null) {
                    int packedPositionGroup3 = 1217 - ExpandableListView.getPackedPositionGroup(r10);
                    int capsMode3 = TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 19;
                    char cIndexOf2 = (char) ((-1) - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0));
                    byte b310 = (byte) 0;
                    byte b44 = b310;
                    Object[] objArr411 = new Object[1];
                    l(b310, b44, (byte) (b44 | 7), objArr411);
                    String str17 = (String) objArr411[0];
                    Class cls16 = Integer.TYPE;
                    objE3 = e.a(packedPositionGroup3, capsMode3, cIndexOf2, -1463968880, false, str17, new Class[]{cls16, cls16, cls16});
                }
                objArr6 = (Object[]) ((Method) objE3).invoke(null, objArr410);
                objE4 = e.e(-981902672);
                if (objE4 == null) {
                    int iAlpha3 = 1217 - Color.alpha(0);
                    int iIndexOf4 = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 20;
                    char cResolveSize2 = (char) View.resolveSize(0, 0);
                    byte b45 = (byte) 0;
                    Object[] objArr412 = new Object[1];
                    l(b45, b45, (byte) $$a.length, objArr412);
                    objE4 = e.a(iAlpha3, iIndexOf4, cResolveSize2, 1662870441, false, (String) objArr412[0], null);
                }
                ((Field) objE4).set(null, objArr6);
                Long lValueOf6 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                objE5 = e.e(-985596756);
                if (objE5 == null) {
                    int iNormalizeMetaState2 = 1217 - KeyEvent.normalizeMetaState(0);
                    int edgeSlop2 = (ViewConfiguration.getEdgeSlop() >> 16) + 19;
                    char cResolveSizeAndState2 = (char) View.resolveSizeAndState(0, 0, 0);
                    byte b46 = (byte) 0;
                    byte b47 = b46;
                    Object[] objArr413 = new Object[1];
                    l(b46, b47, (byte) (b47 | 8), objArr413);
                    objE5 = e.a(iNormalizeMetaState2, edgeSlop2, cResolveSizeAndState2, 1663354293, false, (String) objArr413[0], null);
                }
                ((Field) objE5).set(null, lValueOf6);
            }
            int i82 = ((int[]) objArr6[8])[0];
            int i83 = ((int[]) objArr6[4])[0];
            if (i83 == i82) {
                n = (f + 83) % 128;
                Object[] objArr50 = new Object[10];
                objArr50[4] = new int[]{i};
                objArr50[8] = new int[]{i};
                objArr50[9] = new int[1];
                int i84 = ((int[]) objArr6[9])[0];
                int i85 = ((int[]) objArr6[4])[0];
                int i86 = ((int[]) objArr6[8])[0];
                String str18 = (String) objArr6[c2];
                String str19 = (String) objArr6[3];
                String str20 = (String) objArr6[c4];
                String str21 = (String) objArr6[1];
                String str22 = (String) objArr6[0];
                String str23 = (String) objArr6[c3];
                String str24 = (String) objArr6[2];
                objArr50[c2] = str18;
                objArr50[3] = str19;
                objArr50[c4] = str20;
                objArr50[1] = str21;
                objArr50[0] = str22;
                objArr50[c3] = str23;
                objArr50[2] = str24;
                int priority = Thread.currentThread().getPriority();
                int i87 = i84 + 847323598 + (((~(priority | 484218633)) | (-504150394)) * (-668)) + ((484218633 | (~((-504150394) | priority))) * 1336) + ((priority | (-33564785)) * 668);
                int i88 = (i87 << 13) ^ i87;
                int i89 = i88 ^ (i88 >>> 17);
                ((int[]) objArr50[9])[0] = i89 ^ (i89 << 5);
                Object objE18 = e.e(-1809090998);
                if (objE18 == null) {
                    int absoluteGravity = 1293 - Gravity.getAbsoluteGravity(0, 0);
                    int i90 = 20 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
                    char cMyTid = (char) (Process.myTid() >> 22);
                    byte b48 = (byte) 0;
                    Object[] objArr51 = new Object[1];
                    l(b48, b48, (byte) $$a.length, objArr51);
                    objE18 = e.a(absoluteGravity, i90, cMyTid, 844058451, false, (String) objArr51[0], null);
                }
                long j10 = ((Field) objE18).getLong(null);
                if (j10 != -1 && j10 + 1928 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                    Object objE19 = e.e(-1812785082);
                    if (objE19 == null) {
                        int i91 = (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 1292;
                        int iRed = Color.red(0) + 19;
                        char bitsPerPixel2 = (char) ((-1) - ImageFormat.getBitsPerPixel(0));
                        byte b49 = (byte) 0;
                        byte b50 = b49;
                        Object[] objArr52 = new Object[1];
                        l(b49, b50, (byte) (b50 | 8), objArr52);
                        objE19 = e.a(i91, iRed, bitsPerPixel2, 899096927, false, (String) objArr52[0], null);
                    }
                    Object[] objArr53 = (Object[]) ((Field) objE19).get(null);
                    objArr7 = new Object[]{new int[]{i}, new int[]{i}, new int[1]};
                    int i92 = ((int[]) objArr53[0])[0];
                    int i93 = ((int[]) objArr53[1])[0];
                    int i94 = ~((~System.identityHashCode(this)) | 176805935);
                    int i95 = ((41945090 | i94) * (-970)) + 649550206 + ((i94 | 134860845) * 970) + 1345270033;
                    int i96 = (i95 << 13) ^ i95;
                    int i97 = i96 ^ (i96 >>> 17);
                    ((int[]) objArr7[2])[0] = i97 ^ (i97 << 5);
                } else {
                    Object[] objArr54 = {Integer.valueOf(str != null ? str.length() : 0), 1345270033};
                    Object objE20 = e.e(1971195958);
                    if (objE20 == null) {
                        int offsetBefore3 = TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 1293;
                        int i98 = (Process.getElapsedCpuTime() > r10 ? 1 : (Process.getElapsedCpuTime() == r10 ? 0 : -1)) + 18;
                        char scrollBarSize4 = (char) (ViewConfiguration.getScrollBarSize() >> 8);
                        byte b51 = (byte) 0;
                        byte b52 = b51;
                        Object[] objArr55 = new Object[1];
                        l(b51, b52, (byte) (b52 | 7), objArr55);
                        String str25 = (String) objArr55[0];
                        Class cls17 = Integer.TYPE;
                        objE20 = e.a(offsetBefore3, i98, scrollBarSize4, -753260241, false, str25, new Class[]{cls17, cls17});
                    }
                    Object[] objArr56 = (Object[]) ((Method) objE20).invoke(null, objArr54);
                    Object objE21 = e.e(-1812785082);
                    if (objE21 == null) {
                        int i99 = (ViewConfiguration.getGlobalActionKeyTimeout() > r10 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r10 ? 0 : -1)) + 1292;
                        int scrollBarSize5 = 19 - (ViewConfiguration.getScrollBarSize() >> 8);
                        char c5 = (char) ((Process.getElapsedCpuTime() > r10 ? 1 : (Process.getElapsedCpuTime() == r10 ? 0 : -1)) - 1);
                        byte b53 = (byte) 0;
                        byte b54 = b53;
                        Object[] objArr57 = new Object[1];
                        l(b53, b54, (byte) (b54 | 8), objArr57);
                        objE21 = e.a(i99, scrollBarSize5, c5, 899096927, false, (String) objArr57[0], null);
                    }
                    ((Field) objE21).set(null, objArr56);
                    try {
                        Long lValueOf7 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        Object objE22 = e.e(-1809090998);
                        if (objE22 == null) {
                            int gidForName3 = 1292 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING);
                            int i100 = (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 19;
                            char longPressTimeout3 = (char) (ViewConfiguration.getLongPressTimeout() >> 16);
                            byte b55 = (byte) 0;
                            Object[] objArr58 = new Object[1];
                            l(b55, b55, (byte) $$a.length, objArr58);
                            objE22 = e.a(gidForName3, i100, longPressTimeout3, 844058451, false, (String) objArr58[0], null);
                        }
                        ((Field) objE22).set(null, lValueOf7);
                        objArr7 = objArr56;
                    } catch (Exception unused5) {
                        throw new RuntimeException();
                    }
                }
                Object obj = objArr7[1];
                int i101 = ((int[]) obj)[0];
                Object obj2 = objArr7[0];
                if (((int[]) obj2)[0] == i101) {
                    Object[] objArr59 = {new int[1], new int[1], new int[1]};
                    int i102 = ((int[]) objArr7[2])[0];
                    int i103 = ((int[]) obj2)[0];
                    int i104 = ((int[]) obj)[0];
                    ((int[]) objArr59[0])[0] = i103;
                    ((int[]) objArr59[1])[0] = i104;
                    int priority2 = Thread.currentThread().getPriority();
                    int i105 = ~priority2;
                    int i106 = i102 + (-412713784) + (((~((-356098986) | i105)) | 268509184) * (-108)) + (((~(i105 | 939618326)) | (~((-939618327) | priority2)) | (-1027208128)) * 54) + ((priority2 | (-1027208128)) * 54);
                    int i107 = (i106 << 13) ^ i106;
                    int i108 = i107 ^ (i107 >>> 17);
                    ((int[]) objArr59[2])[0] = i108 ^ (i108 << 5);
                    Object[] objArr60 = new Object[1];
                    k(null, View.resolveSize(0, 0) + SignalFilter.MAX_RSSI, null, "\u009c\u009d\u009d\u009c\u009b", objArr60);
                    String strIntern3 = ((String) objArr60[0]).intern();
                    Object[] objArr61 = new Object[1];
                    k(null, 127 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), null, "\u0084\u008c\u0086\u009e\u0086\u008b\u0082\u008c\u0083\u0086", objArr61);
                    String strConcat = strIntern3.concat(((String) objArr61[0]).intern());
                    int i109 = ((int[]) objArr2[3])[0];
                    int i110 = ((i109 * i109) - (~(-(1482345049 * i109)))) - 1;
                    int i111 = -(i109 * 594720899);
                    int i112 = (i110 ^ i111) + ((i111 & i110) << 1);
                    int i113 = ((i112 | (-1882256572)) << 1) - ((-1882256572) ^ i112);
                    int i114 = i113 >> 20;
                    int i115 = ((i114 ^ (-8191)) + ((i114 & (-8191)) << 1)) / RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT;
                    int i116 = (i113 - (~((i115 ^ 1) + ((i115 & 1) << 1)))) - 1;
                    int i117 = ((i113 >> 19) - 16383) / 8192;
                    int i118 = -(i116 ^ ((i117 ^ 1) + ((i117 & 1) << 1)));
                    int i119 = (i118 ^ 7) + ((i118 & 7) << 1);
                    int i120 = i119 >> 21;
                    int i121 = (((i120 | (-4095)) << 1) - (i120 ^ (-4095))) / RecyclerView.n.FLAG_MOVED;
                    int i122 = (i121 ^ 1) + ((i121 & 1) << 1);
                    Intrinsics.checkNotNullParameter(str, strConcat.substring(51660 / (((-((i122 & 1) + (i122 | 1))) & i119) * 1476)));
                    Object[] objArr62 = new Object[1];
                    r((byte) ((ViewConfiguration.getWindowTouchSlop() >> 8) + 6), 3 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), "\u0004%㗌", objArr62);
                    String strIntern4 = ((String) objArr62[0]).intern();
                    Object[] objArr63 = new Object[1];
                    k(null, 126 - ImageFormat.getBitsPerPixel(0), null, "\u0088\u008c\u008b\u008a\u0099", objArr63);
                    String strConcat2 = strIntern4.concat(((String) objArr63[0]).intern());
                    int i123 = ((int[]) objArr4[3])[0];
                    int i124 = ((i123 * i123) - (~(-(424203403 * i123)))) - 1;
                    int i125 = -(i123 * 319999453);
                    int i126 = ((i124 | i125) << 1) - (i125 ^ i124);
                    int i127 = (i126 ^ 658371216) + ((658371216 & i126) << 1);
                    int i128 = i127 >> 22;
                    int i129 = ((i128 ^ (-2047)) + ((i128 & (-2047)) << 1)) / 1024;
                    int i130 = ((i129 | 1) << 1) - (i129 ^ 1);
                    int i131 = ((i127 | i130) << 1) - (i130 ^ i127);
                    int i132 = i127 >> 15;
                    int i133 = ((((-262143) | i132) << 1) - (i132 ^ (-262143))) / 131072;
                    int i134 = -(((i133 ^ 1) + ((i133 & 1) << 1)) ^ i131);
                    int i135 = (i134 ^ 3) + ((i134 & 3) << 1);
                    int i136 = i135 >> 21;
                    int i137 = (((i136 | (-4095)) << 1) - (i136 ^ (-4095))) / RecyclerView.n.FLAG_MOVED;
                    int i138 = 260307 / (((-((((i137 | 1) << 1) - (i137 ^ 1)) + 1)) & i135) * 93);
                    int i139 = ((int[]) objArr42[3])[0];
                    int i140 = i139 * i139;
                    int i141 = -(1796671408 * i139);
                    int i142 = (((i140 ^ i141) + ((i140 & i141) << 1)) - (~(-(i139 * (-1717128488))))) - 1;
                    int i143 = (i142 & 1294891536) + (1294891536 | i142);
                    int i144 = i143 >> 25;
                    int i145 = ((i144 ^ (-255)) + ((i144 & (-255)) << 1)) / 128;
                    int i146 = ((i145 | 1) << 1) - (i145 ^ 1);
                    int i147 = ((i143 | i146) << 1) - (i146 ^ i143);
                    int i148 = ((i143 >> 16) - 131071) / 65536;
                    int i149 = -(i147 ^ (((i148 | 1) << 1) - (i148 ^ 1)));
                    int i150 = (i149 ^ 1) + ((i149 & 1) << 1);
                    int i151 = ((i150 >> 16) - 131071) / 65536;
                    int i152 = i138 + (870675 / (((-(((i151 ^ 1) + ((i151 & 1) << 1)) + 1)) & i150) * 1425));
                    int i153 = ((int[]) objArr50[9])[0];
                    int i154 = ((i153 * i153) - (~(-(1418568158 * i153)))) - 1;
                    int i155 = -(i153 * (-554488704));
                    int i156 = ((i154 | i155) << 1) - (i155 ^ i154);
                    int i157 = (i156 ^ 504814241) + ((504814241 & i156) << 1);
                    int i158 = (i157 - (~((((i157 >> 22) - 2047) / 1024) + 1))) - 1;
                    int i159 = ((i157 >> 28) - 31) / 16;
                    int i160 = (-(i158 ^ ((i159 ^ 1) + ((i159 & 1) << 1)))) + 2;
                    int i161 = ((i160 >> 29) - 15) / 8;
                    int i162 = i152 + (479348 / ((i160 & (-((((i161 | 1) << 1) - (i161 ^ 1)) + 1))) * 293));
                    int i163 = ((int[]) objArr59[2])[0];
                    int i164 = i163 * i163;
                    int i165 = -(938566024 * i163);
                    int i166 = (((i164 & i165) + (i164 | i165)) - (~(-(i163 * (-939265368))))) - 1;
                    int i167 = ((i166 | 2011423296) << 1) - (2011423296 ^ i166);
                    int i168 = ((i167 >> 19) - 16383) / 8192;
                    int i169 = ((i168 | 1) << 1) - (i168 ^ 1);
                    int i170 = (i167 ^ i169) + ((i169 & i167) << 1);
                    int i171 = ((i167 >> 17) - 65535) / 32768;
                    int i172 = -(i170 ^ ((i171 ^ 1) + ((i171 & 1) << 1)));
                    int i173 = ((i172 | 2) << 1) - (i172 ^ 2);
                    int i174 = (((i173 >> 26) + SignalFilter.MIN_RSSI) / 64) + 1;
                    Intrinsics.checkNotNullParameter(bArr, strConcat2.substring(i162 + ((-4434920) / (((-((i174 ^ 1) + ((i174 & 1) << 1))) & i173) * 940))));
                    try {
                        KeyProtection.Builder builder = new KeyProtection.Builder(3);
                        Object[] objArr64 = new Object[1];
                        k(null, 127 - (ViewConfiguration.getScrollDefaultDelay() >> 16), null, " \u008e\u009f", objArr64);
                        String strIntern5 = ((String) objArr64[0]).intern();
                        Object[] objArr65 = new Object[1];
                        r((byte) ((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 72), 3 - (ExpandableListView.getPackedPositionForGroup(0) > r10 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == r10 ? 0 : -1)), "\u0014\u0001㘡", objArr65);
                        KeyProtection.Builder blockModes = builder.setBlockModes(strIntern5, ((String) objArr65[0]).intern());
                        try {
                            Object[] objArr66 = new Object[1];
                            r((byte) (TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 21), TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 10, "-.'\u0004㘓㘓\u0015\u0019㘒", objArr66);
                            KeyProtection keyProtectionBuild = blockModes.setEncryptionPaddings(((String) objArr66[0]).intern()).setRandomizedEncryptionRequired(false).build();
                            Intrinsics.checkNotNullExpressionValue(keyProtectionBuild, ResidentOffersDataFactory.EMPTY_STRING);
                            this.c.setEntry(str, new KeyStore.SecretKeyEntry(new SecretKeySpec(bArr, a)), keyProtectionBuild);
                            return true;
                        } catch (KeyStoreException unused6) {
                            return false;
                        }
                    } catch (KeyStoreException unused7) {
                        return false;
                    }
                }
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add((String) objArr6[c2]);
            arrayList.add((String) objArr6[3]);
            arrayList.add((String) objArr6[c4]);
            arrayList.add((String) objArr6[1]);
            arrayList.add((String) objArr6[0]);
            arrayList.add((String) objArr6[c3]);
            arrayList.add((String) objArr6[2]);
            throw new RuntimeException(String.valueOf(i83));
        }
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:138:0x0e82  */
    /* JADX WARN: Code duplicated, block: B:140:0x0ec5  */
    /* JADX WARN: Code duplicated, block: B:146:0x0edd  */
    /* JADX WARN: Code duplicated, block: B:150:0x0f73  */
    /* JADX WARN: Code duplicated, block: B:152:0x0f7c  */
    /* JADX WARN: Code duplicated, block: B:157:0x0fd8  */
    /* JADX WARN: Code duplicated, block: B:15:0x0195  */
    /* JADX WARN: Code duplicated, block: B:18:0x01cf A[Catch: all -> 0x141a, TryCatch #4 {all -> 0x141a, blocks: (B:46:0x04a7, B:48:0x04c4, B:50:0x0503, B:16:0x01b5, B:18:0x01cf, B:20:0x0211), top: B:196:0x01b5 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x020f  */
    /* JADX WARN: Code duplicated, block: B:23:0x0223  */
    /* JADX WARN: Code duplicated, block: B:28:0x027e  */
    /* JADX WARN: Code duplicated, block: B:29:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:45:0x0483  */
    /* JADX WARN: Code duplicated, block: B:48:0x04c4 A[Catch: all -> 0x141a, TryCatch #4 {all -> 0x141a, blocks: (B:46:0x04a7, B:48:0x04c4, B:50:0x0503, B:16:0x01b5, B:18:0x01cf, B:20:0x0211), top: B:196:0x01b5 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0501  */
    /* JADX WARN: Code duplicated, block: B:53:0x0515  */
    /* JADX WARN: Code duplicated, block: B:58:0x056e  */
    private final KeyStore d() throws Throwable {
        Object objE;
        Object[] objArr;
        Object objE2;
        Object objE3;
        char c2;
        char c3;
        char c4;
        Object objE4;
        Object[] objArr2;
        Object objE5;
        Object objE6;
        Object[] objArr3;
        Object[] objArr4;
        int i2;
        Object[] objArr5;
        Object[] objArr6;
        int i3;
        Context applicationContext;
        Object[] objArr7;
        Object[] objArr8;
        Object objE7;
        Object objE8;
        Object[] objArr9;
        char c5;
        Object[] objArr10 = new Object[1];
        k(null, ((Process.getThreadPriority(0) + 20) >> 6) + SignalFilter.MAX_RSSI, null, "\u0091\u0090\u0085\u008f\u008e\u008d\u008c\u008b\u0088\u008a\u0089\u0087\u0088\u0085\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081", objArr10);
        String strIntern = ((String) objArr10[0]).intern();
        Object[] objArr11 = new Object[1];
        k(null, 127 - Color.red(0), null, "\u008c\u008d\u0086\u008b\u008f\u0081\u008c\u0093\u0083\u008c\u0088\u0092\u0081\u008f\u008c", objArr11);
        String strIntern2 = ((String) objArr11[0]).intern();
        Object[] objArr12 = new Object[1];
        k(null, TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 128, null, "\u008d\u008c\u008b\u0088\u008a\u0089\u0087¬\u0082\u0081\u008f\u0087\u0081\u0095\u0081«", objArr12);
        String strIntern3 = ((String) objArr12[0]).intern();
        Object[] objArr13 = new Object[1];
        k(null, 128 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), null, "\u008c\u0083\u0085\u008e\u0097\u0088\u0081\u00ad\u008a\u008b\u0086\u008b\u0082\u008c\u0083\u0086", objArr13);
        String strIntern4 = ((String) objArr13[0]).intern();
        Object objE9 = e.e(-1809090998);
        if (objE9 == null) {
            int windowTouchSlop = (ViewConfiguration.getWindowTouchSlop() >> 8) + 1293;
            int iResolveSize = 19 - View.resolveSize(0, 0);
            char tapTimeout = (char) (ViewConfiguration.getTapTimeout() >> 16);
            byte b2 = (byte) 0;
            Object[] objArr14 = new Object[1];
            l(b2, b2, (byte) $$a.length, objArr14);
            objE9 = e.a(windowTouchSlop, iResolveSize, tapTimeout, 844058451, false, (String) objArr14[0], null);
        }
        long j2 = ((Field) objE9).getLong(null);
        long j3 = -1;
        int i4 = 3;
        int i5 = 2;
        if (j2 != -1) {
            n = (f + 33) % 128;
            if (j2 + 2027 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                Object objE10 = e.e(-1812785082);
                if (objE10 == null) {
                    int deadChar = KeyEvent.getDeadChar(0, 0) + 1293;
                    int i10 = 20 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1));
                    char modifierMetaStateMask = (char) ((-1) - ((byte) KeyEvent.getModifierMetaStateMask()));
                    byte b3 = (byte) 0;
                    byte b4 = b3;
                    c5 = 0;
                    Object[] objArr15 = new Object[1];
                    l(b3, b4, (byte) (b4 | 8), objArr15);
                    objE10 = e.a(deadChar, i10, modifierMetaStateMask, 899096927, false, (String) objArr15[0], null);
                } else {
                    c5 = 0;
                }
                Object[] objArr16 = (Object[]) ((Field) objE10).get(null);
                objArr = new Object[3];
                int[] iArr = new int[1];
                objArr[c5] = iArr;
                int[] iArr2 = new int[1];
                objArr[1] = iArr2;
                objArr[2] = new int[1];
                int i11 = ((int[]) objArr16[c5])[c5];
                int i12 = ((int[]) objArr16[1])[c5];
                iArr[c5] = i11;
                iArr2[c5] = i12;
                int i13 = ~((int) Process.getStartUptimeMillis());
                int i14 = ((590143180 + (((~(i13 | 804126591)) | (~((-178594573) | i13))) * (-184))) + (((604525680 | (~((-783120253) | i13))) | (~(199600911 | i13))) * 184)) - 1505011540;
                int i15 = (i14 << 13) ^ i14;
                int i16 = i15 ^ (i15 >>> 17);
                ((int[]) objArr[2])[c5] = i16 ^ (i16 << 5);
                i4 = 3;
                i5 = 2;
            } else {
                j3 = -1;
                try {
                    Object[] objArr17 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), -1934812276};
                    objE = e.e(1971195958);
                    if (objE == null) {
                        int defaultSize = View.getDefaultSize(0, 0) + 1293;
                        int edgeSlop = 19 - (ViewConfiguration.getEdgeSlop() >> 16);
                        char maximumDrawingCacheSize = (char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                        byte b5 = (byte) 0;
                        byte b10 = b5;
                        Object[] objArr18 = new Object[1];
                        l(b5, b10, (byte) (b10 | 7), objArr18);
                        String str = (String) objArr18[0];
                        Class cls = Integer.TYPE;
                        objE = e.a(defaultSize, edgeSlop, maximumDrawingCacheSize, -753260241, false, str, new Class[]{cls, cls});
                    }
                    objArr = (Object[]) ((Method) objE).invoke(null, objArr17);
                    objE2 = e.e(-1812785082);
                    if (objE2 == null) {
                        int i17 = (TypedValue.complexToFloat(0) > r10 ? 1 : (TypedValue.complexToFloat(0) == r10 ? 0 : -1)) + 1293;
                        int i18 = 19 - (AudioTrack.getMinVolume() > r10 ? 1 : (AudioTrack.getMinVolume() == r10 ? 0 : -1));
                        char cBlue = (char) Color.blue(0);
                        byte b11 = (byte) 0;
                        byte b12 = b11;
                        Object[] objArr19 = new Object[1];
                        l(b11, b12, (byte) (b12 | 8), objArr19);
                        objE2 = e.a(i17, i18, cBlue, 899096927, false, (String) objArr19[0], null);
                    }
                    ((Field) objE2).set(null, objArr);
                    try {
                        Long lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        objE3 = e.e(-1809090998);
                        if (objE3 == null) {
                            int scrollBarSize = (ViewConfiguration.getScrollBarSize() >> 8) + 1293;
                            int maximumFlingVelocity = (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 19;
                            char cArgb = (char) Color.argb(0, 0, 0, 0);
                            byte b13 = (byte) 0;
                            Object[] objArr20 = new Object[1];
                            l(b13, b13, (byte) $$a.length, objArr20);
                            objE3 = e.a(scrollBarSize, maximumFlingVelocity, cArgb, 844058451, false, (String) objArr20[0], null);
                        }
                        ((Field) objE3).set(null, lValueOf);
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
            }
        } else {
            j3 = -1;
            Object[] objArr110 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), -1934812276};
            objE = e.e(1971195958);
            if (objE == null) {
                int defaultSize2 = View.getDefaultSize(0, 0) + 1293;
                int edgeSlop2 = 19 - (ViewConfiguration.getEdgeSlop() >> 16);
                char maximumDrawingCacheSize2 = (char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                byte b14 = (byte) 0;
                byte b15 = b14;
                Object[] objArr111 = new Object[1];
                l(b14, b15, (byte) (b15 | 7), objArr111);
                String str2 = (String) objArr111[0];
                Class cls2 = Integer.TYPE;
                objE = e.a(defaultSize2, edgeSlop2, maximumDrawingCacheSize2, -753260241, false, str2, new Class[]{cls2, cls2});
            }
            objArr = (Object[]) ((Method) objE).invoke(null, objArr110);
            objE2 = e.e(-1812785082);
            if (objE2 == null) {
                int i19 = (TypedValue.complexToFloat(0) > r10 ? 1 : (TypedValue.complexToFloat(0) == r10 ? 0 : -1)) + 1293;
                int i110 = 19 - (AudioTrack.getMinVolume() > r10 ? 1 : (AudioTrack.getMinVolume() == r10 ? 0 : -1));
                char cBlue2 = (char) Color.blue(0);
                byte b16 = (byte) 0;
                byte b17 = b16;
                Object[] objArr112 = new Object[1];
                l(b16, b17, (byte) (b17 | 8), objArr112);
                objE2 = e.a(i19, i110, cBlue2, 899096927, false, (String) objArr112[0], null);
            }
            ((Field) objE2).set(null, objArr);
            Long lValueOf2 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
            objE3 = e.e(-1809090998);
            if (objE3 == null) {
                int scrollBarSize2 = (ViewConfiguration.getScrollBarSize() >> 8) + 1293;
                int maximumFlingVelocity2 = (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 19;
                char cArgb2 = (char) Color.argb(0, 0, 0, 0);
                byte b18 = (byte) 0;
                Object[] objArr21 = new Object[1];
                l(b18, b18, (byte) $$a.length, objArr21);
                objE3 = e.a(scrollBarSize2, maximumFlingVelocity2, cArgb2, 844058451, false, (String) objArr21[0], null);
            }
            ((Field) objE3).set(null, lValueOf2);
        }
        Object obj = objArr[1];
        int i20 = ((int[]) obj)[0];
        Object obj2 = objArr[0];
        if (((int[]) obj2)[0] == i20) {
            f = (n + 27) % 128;
            Object[] objArr22 = {new int[1], new int[1], new int[1]};
            int i21 = ((int[]) objArr[i5])[0];
            int i22 = ((int[]) obj2)[0];
            int i23 = ((int[]) obj)[0];
            ((int[]) objArr22[0])[0] = i22;
            ((int[]) objArr22[1])[0] = i23;
            int iMyUid = Process.myUid();
            int i24 = i21 + (((~((-37103713) | iMyUid)) | 402719232) * 449) + 239204364 + (((~((~iMyUid) | (-37103713))) | 402719232) * 449);
            int i25 = (i24 << 13) ^ i24;
            int i26 = i25 ^ (i25 >>> 17);
            ((int[]) objArr22[i5])[0] = i26 ^ (i26 << 5);
            Object objE11 = e.e(-985596756);
            if (objE11 == null) {
                int iMyTid = (Process.myTid() >> 22) + 1217;
                int mode = 19 - View.MeasureSpec.getMode(0);
                char windowTouchSlop2 = (char) (ViewConfiguration.getWindowTouchSlop() >> 8);
                byte b19 = (byte) 0;
                byte b20 = b19;
                Object[] objArr23 = new Object[1];
                l(b19, b20, (byte) (b20 | 8), objArr23);
                objE11 = e.a(iMyTid, mode, windowTouchSlop2, 1663354293, false, (String) objArr23[0], null);
            }
            long j4 = ((Field) objE11).getLong(null);
            int i27 = 4;
            if (j4 != j3) {
                n = (f + 85) % 128;
                if (j4 + 1987 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                    Object objE12 = e.e(-981902672);
                    if (objE12 == null) {
                        int jumpTapTimeout = (ViewConfiguration.getJumpTapTimeout() >> 16) + 1217;
                        int iMyPid = 19 - (Process.myPid() >> 22);
                        char cIndexOf = (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING);
                        c2 = '\t';
                        byte b21 = (byte) 0;
                        c3 = 7;
                        c4 = 5;
                        Object[] objArr24 = new Object[1];
                        l(b21, b21, (byte) $$a.length, objArr24);
                        objE12 = e.a(jumpTapTimeout, iMyPid, cIndexOf, 1662870441, false, (String) objArr24[0], null);
                    } else {
                        c2 = '\t';
                        c3 = 7;
                        c4 = 5;
                    }
                    Object[] objArr25 = (Object[]) ((Field) objE12).get(null);
                    objArr2 = new Object[10];
                    objArr2[4] = new int[]{i};
                    objArr2[r12] = new int[]{i};
                    objArr2[c2] = new int[1];
                    int i28 = ((int[]) objArr25[4])[0];
                    int i29 = ((int[]) objArr25[r12])[0];
                    String str3 = (String) objArr25[c4];
                    String str4 = (String) objArr25[i4];
                    String str5 = (String) objArr25[c3];
                    String str6 = (String) objArr25[1];
                    String str7 = (String) objArr25[0];
                    String str8 = (String) objArr25[r3];
                    String str9 = (String) objArr25[i5];
                    objArr2[c4] = str3;
                    objArr2[i4] = str4;
                    objArr2[c3] = str5;
                    objArr2[1] = str6;
                    objArr2[0] = str7;
                    objArr2[6] = str8;
                    objArr2[i5] = str9;
                    int iNextInt = new Random().nextInt();
                    int i30 = ~iNextInt;
                    int i31 = 265843434 + (((~((-18350082) | i30)) | 1006719108) * 220) + (((~(i30 | (-60566874))) | 1048935900) * (-440)) + ((iNextInt | (-18350082)) * 220) + 1060670992;
                    int i32 = (i31 << 13) ^ i31;
                    int i33 = i32 ^ (i32 >>> 17);
                    ((int[]) objArr2[c2])[0] = i33 ^ (i33 << 5);
                    i27 = 4;
                } else {
                    c2 = '\t';
                    c3 = 7;
                    c4 = 5;
                    int iIntValue = ((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue();
                    Object[] objArr26 = new Object[i4];
                    objArr26[i5] = 1060670992;
                    objArr26[1] = 0;
                    objArr26[0] = Integer.valueOf(iIntValue);
                    objE4 = e.e(249143945);
                    if (objE4 == null) {
                        int offsetBefore = 1217 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
                        int i34 = (ViewConfiguration.getScrollFriction() > r10 ? 1 : (ViewConfiguration.getScrollFriction() == r10 ? 0 : -1)) + 18;
                        char gidForName = (char) (Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 1);
                        byte b22 = (byte) 0;
                        byte b23 = b22;
                        Object[] objArr27 = new Object[1];
                        l(b22, b23, (byte) (b23 | 7), objArr27);
                        String str10 = (String) objArr27[0];
                        Class cls3 = Integer.TYPE;
                        objE4 = e.a(offsetBefore, i34, gidForName, -1463968880, false, str10, new Class[]{cls3, cls3, cls3});
                    }
                    objArr2 = (Object[]) ((Method) objE4).invoke(null, objArr26);
                    objE5 = e.e(-981902672);
                    if (objE5 == null) {
                        int iAxisFromString = MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 1218;
                        int iRed = Color.red(0) + 19;
                        char cAxisFromString = (char) (MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 1);
                        byte b24 = (byte) 0;
                        Object[] objArr28 = new Object[1];
                        l(b24, b24, (byte) $$a.length, objArr28);
                        objE5 = e.a(iAxisFromString, iRed, cAxisFromString, 1662870441, false, (String) objArr28[0], null);
                    }
                    ((Field) objE5).set(null, objArr2);
                    try {
                        Long lValueOf3 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        objE6 = e.e(-985596756);
                        if (objE6 == null) {
                            int packedPositionType = 1217 - ExpandableListView.getPackedPositionType(0L);
                            int iIndexOf = 19 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                            char cResolveSize = (char) View.resolveSize(0, 0);
                            byte b25 = (byte) 0;
                            byte b26 = b25;
                            Object[] objArr29 = new Object[1];
                            l(b25, b26, (byte) (b26 | 8), objArr29);
                            objE6 = e.a(packedPositionType, iIndexOf, cResolveSize, 1663354293, false, (String) objArr29[0], null);
                        }
                        ((Field) objE6).set(null, lValueOf3);
                    } catch (Exception unused2) {
                        throw new RuntimeException();
                    }
                }
            } else {
                c2 = '\t';
                c3 = 7;
                c4 = 5;
                int iIntValue2 = ((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue();
                Object[] objArr210 = new Object[i4];
                objArr210[i5] = 1060670992;
                objArr210[1] = 0;
                objArr210[0] = Integer.valueOf(iIntValue2);
                objE4 = e.e(249143945);
                if (objE4 == null) {
                    int offsetBefore2 = 1217 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
                    int i35 = (ViewConfiguration.getScrollFriction() > r10 ? 1 : (ViewConfiguration.getScrollFriction() == r10 ? 0 : -1)) + 18;
                    char gidForName2 = (char) (Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 1);
                    byte b27 = (byte) 0;
                    byte b28 = b27;
                    Object[] objArr211 = new Object[1];
                    l(b27, b28, (byte) (b28 | 7), objArr211);
                    String str11 = (String) objArr211[0];
                    Class cls4 = Integer.TYPE;
                    objE4 = e.a(offsetBefore2, i35, gidForName2, -1463968880, false, str11, new Class[]{cls4, cls4, cls4});
                }
                objArr2 = (Object[]) ((Method) objE4).invoke(null, objArr210);
                objE5 = e.e(-981902672);
                if (objE5 == null) {
                    int iAxisFromString2 = MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 1218;
                    int iRed2 = Color.red(0) + 19;
                    char cAxisFromString2 = (char) (MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 1);
                    byte b29 = (byte) 0;
                    Object[] objArr212 = new Object[1];
                    l(b29, b29, (byte) $$a.length, objArr212);
                    objE5 = e.a(iAxisFromString2, iRed2, cAxisFromString2, 1662870441, false, (String) objArr212[0], null);
                }
                ((Field) objE5).set(null, objArr2);
                Long lValueOf4 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                objE6 = e.e(-985596756);
                if (objE6 == null) {
                    int packedPositionType2 = 1217 - ExpandableListView.getPackedPositionType(0L);
                    int iIndexOf2 = 19 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                    char cResolveSize2 = (char) View.resolveSize(0, 0);
                    byte b210 = (byte) 0;
                    byte b211 = b210;
                    Object[] objArr213 = new Object[1];
                    l(b210, b211, (byte) (b211 | 8), objArr213);
                    objE6 = e.a(packedPositionType2, iIndexOf2, cResolveSize2, 1663354293, false, (String) objArr213[0], null);
                }
                ((Field) objE6).set(null, lValueOf4);
            }
            if (((int[]) objArr2[i27])[0] == ((int[]) objArr2[r12])[0]) {
                Object[] objArr30 = new Object[10];
                objArr30[i27] = new int[]{i};
                objArr30[r12] = new int[]{i};
                objArr30[c2] = new int[1];
                int i36 = ((int[]) objArr2[c2])[0];
                int i37 = ((int[]) objArr2[i27])[0];
                int i38 = ((int[]) objArr2[r12])[0];
                String str12 = (String) objArr2[c4];
                String str13 = (String) objArr2[3];
                String str14 = (String) objArr2[c3];
                String str15 = (String) objArr2[1];
                String str16 = (String) objArr2[0];
                String str17 = (String) objArr2[r3];
                String str18 = (String) objArr2[i5];
                objArr30[c4] = str12;
                objArr30[3] = str13;
                objArr30[c3] = str14;
                objArr30[1] = str15;
                objArr30[0] = str16;
                objArr30[r3] = str17;
                objArr30[i5] = str18;
                int startUptimeMillis = (int) Process.getStartUptimeMillis();
                int i39 = ~((-459939973) | startUptimeMillis);
                int i40 = ~startUptimeMillis;
                int i41 = i36 + (-2073035438) + ((i39 | (~((-68420185) | i40))) * 920) + (((~((-460008871) | i40)) | 459939972) * 920) + (((~(startUptimeMillis | (-68420185))) | (~((-459939973) | i40)) | (~((-68899) | startUptimeMillis))) * 920);
                int i42 = (i41 << 13) ^ i41;
                int i43 = i42 ^ (i42 >>> 17);
                ((int[]) objArr30[c2])[0] = i43 ^ (i43 << 5);
                Object objE13 = e.e(1248209080);
                if (objE13 == null) {
                    int jumpTapTimeout2 = 1105 - (ViewConfiguration.getJumpTapTimeout() >> 16);
                    int i44 = (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 18;
                    char c10 = (char) (3187 - (AudioTrack.getMaxVolume() > r10 ? 1 : (AudioTrack.getMaxVolume() == r10 ? 0 : -1)));
                    byte b30 = (byte) 0;
                    byte b31 = b30;
                    Object[] objArr31 = new Object[1];
                    l(b30, b31, (byte) (b31 | 8), objArr31);
                    objE13 = e.a(jumpTapTimeout2, i44, c10, -335408735, false, (String) objArr31[0], null);
                }
                long j5 = ((Field) objE13).getLong(null);
                if (j5 != j3 && j5 + 1996 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                    n = (f + 89) % 128;
                    Object objE14 = e.e(1250979643);
                    if (objE14 == null) {
                        int size = View.MeasureSpec.getSize(0) + 1105;
                        int packedPositionType3 = ExpandableListView.getPackedPositionType(0L) + 18;
                        char c11 = (char) ((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 3186);
                        byte b32 = (byte) 0;
                        byte b33 = b32;
                        Object[] objArr32 = new Object[1];
                        l(b32, b33, (byte) (b33 + 5), objArr32);
                        objE14 = e.a(size, packedPositionType3, c11, -319531486, false, (String) objArr32[0], null);
                    }
                    Object[] objArr33 = (Object[]) ((Field) objE14).get(null);
                    objArr3 = new Object[i27];
                    objArr3[0] = new int[]{i};
                    objArr3[1] = new int[]{i};
                    objArr3[3] = new int[1];
                    int i45 = ((int[]) objArr33[0])[0];
                    int i46 = ((int[]) objArr33[1])[0];
                    objArr3[i5] = (String) objArr33[i5];
                    int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
                    int i47 = 728527794 + (((~((-722951604) | iFreeMemory)) | 4761841) * (-366)) + (((~(iFreeMemory | (-722949379))) | 4759616) * 366) + 577884758;
                    int i48 = (i47 << 13) ^ i47;
                    int i49 = i48 ^ (i48 >>> 17);
                    ((int[]) objArr3[3])[0] = i49 ^ (i49 << 5);
                } else {
                    Object[] objArr34 = new Object[1];
                    k(null, TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + SignalFilter.MAX_RSSI, null, "\u0083\u0081\u008c\u0084\u0097\u0096\u008a\u008b\u0086\u0095\u0086\u008b\u0090\u0094\u0087\u0092\u0092\u0081\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081", objArr34);
                    Class<?> cls5 = Class.forName(((String) objArr34[0]).intern());
                    Object[] objArr35 = new Object[1];
                    k(null, 126 - ((byte) KeyEvent.getModifierMetaStateMask()), null, "\u0082\u0085\u0086\u008b\u0081\u0090\u0086\u008f\u0092\u0092\u0094\u008b\u0082\u008c\u0084\u0084\u0098\u0090", objArr35);
                    Context applicationContext2 = (Context) cls5.getMethod(((String) objArr35[0]).intern(), null).invoke(null, null);
                    if (applicationContext2 != null) {
                        applicationContext2 = ((applicationContext2 instanceof ContextWrapper) && ((ContextWrapper) applicationContext2).getBaseContext() == null) ? null : applicationContext2.getApplicationContext();
                    }
                    int iIntValue3 = ((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue();
                    try {
                        Object[] objArr36 = new Object[4];
                        objArr36[3] = 577884758;
                        objArr36[i5] = 0;
                        objArr36[1] = Integer.valueOf(iIntValue3);
                        objArr36[0] = applicationContext2;
                        Object[] objArr37 = new Object[1];
                        r((byte) (94 - Color.red(0)), 52 - Gravity.getAbsoluteGravity(0, 0), "\u00110\u0014(,  ,* &\u0003\r(\u001f\u0002,\u001f'0㙗㙗\u0002\u001f\"%/*\u0005$(0\u0017\"* &\n\u000b\u001d\u001a\u0015'*\u0013\r\n\u0000\t!\u0004\u0002", objArr37);
                        Class<?> cls6 = Class.forName(((String) objArr37[0]).intern());
                        byte[] bArr = $$d;
                        Object[] objArr38 = new Object[1];
                        p(bArr[556], bArr[471], bArr[1], objArr38);
                        String str19 = (String) objArr38[0];
                        Object[] objArr39 = new Object[1];
                        q(new int[]{0, 23, 0, 8}, true, "\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000", objArr39);
                        Class<?> cls7 = Class.forName((String) objArr39[0]);
                        Class cls8 = Integer.TYPE;
                        objArr3 = (Object[]) cls6.getMethod(str19, cls7, cls8, cls8, cls8).invoke(null, objArr36);
                        if (applicationContext2 != null) {
                            f = (n + 113) % 128;
                            Object objE15 = e.e(1250979643);
                            if (objE15 == null) {
                                int mirror = 1153 - AndroidCharacter.getMirror('0');
                                int iMyPid2 = 18 - (Process.myPid() >> 22);
                                char offsetBefore3 = (char) (3186 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0));
                                byte b34 = (byte) 0;
                                byte b35 = b34;
                                Object[] objArr40 = new Object[1];
                                l(b34, b35, (byte) (b35 + 5), objArr40);
                                objE15 = e.a(mirror, iMyPid2, offsetBefore3, -319531486, false, (String) objArr40[0], null);
                            }
                            ((Field) objE15).set(null, objArr3);
                            try {
                                Long lValueOf5 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                                Object objE16 = e.e(1248209080);
                                if (objE16 == null) {
                                    int packedPositionGroup = 1105 - ExpandableListView.getPackedPositionGroup(0L);
                                    int iArgb = Color.argb(0, 0, 0, 0) + 18;
                                    char c12 = (char) ((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 3186);
                                    byte b36 = (byte) 0;
                                    byte b37 = b36;
                                    Object[] objArr41 = new Object[1];
                                    l(b36, b37, (byte) (b37 | 8), objArr41);
                                    objE16 = e.a(packedPositionGroup, iArgb, c12, -335408735, false, (String) objArr41[0], null);
                                }
                                ((Field) objE16).set(null, lValueOf5);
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
                }
                int i50 = ((int[]) objArr3[1])[0];
                int i51 = ((int[]) objArr3[0])[0];
                if (i51 == i50) {
                    objArr4 = new Object[4];
                    objArr4[0] = new int[]{i};
                    objArr4[1] = new int[]{i};
                    objArr4[3] = new int[1];
                    int i52 = ((int[]) objArr3[3])[0];
                    int i53 = ((int[]) objArr3[0])[0];
                    int i54 = ((int[]) objArr3[1])[0];
                    objArr4[i5] = (String) objArr3[i5];
                    int iIdentityHashCode = System.identityHashCode(this);
                    int i55 = i52 + 925727704 + ((~((~iIdentityHashCode) | (-1180305))) * 433) + (((~((-701334541) | iIdentityHashCode)) | (-26378905)) * (-433)) + (((~(iIdentityHashCode | (-26378905))) | (-702514845)) * 433);
                    int i56 = (i55 << 13) ^ i55;
                    int i57 = i56 ^ (i56 >>> 17);
                    i2 = 0;
                    ((int[]) objArr4[3])[0] = i57 ^ (i57 << 5);
                } else {
                    Toast.makeText((Context) null, i51 / (((i51 - 1) * i51) % 2), 0).show();
                    objArr4 = new Object[4];
                    objArr4[0] = new int[]{i};
                    objArr4[1] = new int[]{i};
                    objArr4[3] = new int[1];
                    int i58 = ((int[]) objArr3[3])[0];
                    int i59 = ((int[]) objArr3[0])[0];
                    int i60 = ((int[]) objArr3[1])[0];
                    objArr4[i5] = (String) objArr3[i5];
                    int i61 = ~((~System.identityHashCode(this)) | 489002475);
                    int i62 = i58 + (((285574466 | i61) * (-970)) - 1194601890) + ((i61 | 203428009) * 970);
                    int i63 = (i62 << 13) ^ i62;
                    int i64 = i63 ^ (i63 >>> 17);
                    i2 = 0;
                    ((int[]) objArr4[3])[0] = i64 ^ (i64 << 5);
                }
                Object objE17 = e.e(1250056122);
                if (objE17 == null) {
                    int iResolveSize2 = View.resolveSize(i2, i2) + 1105;
                    int iAxisFromString3 = MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 19;
                    char offsetBefore4 = (char) (TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, i2) + 3186);
                    byte b38 = (byte) i2;
                    byte b39 = b38;
                    Object[] objArr42 = new Object[1];
                    l(b38, b39, (byte) (b39 | 6), objArr42);
                    objE17 = e.a(iResolveSize2, iAxisFromString3, offsetBefore4, -320442717, false, (String) objArr42[i2], null);
                }
                long j10 = ((Field) objE17).getLong(null);
                if (j10 != j3 && j10 + 1947 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                    Object objE18 = e.e(1255597248);
                    if (objE18 == null) {
                        int threadPriority = ((Process.getThreadPriority(0) + 20) >> 6) + 1105;
                        int i65 = (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 18;
                        char offsetBefore5 = (char) (TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 3186);
                        byte b40 = (byte) 0;
                        byte b41 = b40;
                        Object[] objArr43 = new Object[1];
                        l(b40, b41, b41, objArr43);
                        objE18 = e.a(threadPriority, i65, offsetBefore5, -323822119, false, (String) objArr43[0], null);
                    }
                    Object[] objArr44 = (Object[]) ((Field) objE18).get(null);
                    objArr5 = new Object[4];
                    objArr5[0] = new int[]{i};
                    objArr5[1] = new int[]{i};
                    objArr5[3] = new int[1];
                    int i66 = ((int[]) objArr44[0])[0];
                    int i67 = ((int[]) objArr44[1])[0];
                    objArr5[i5] = (String) objArr44[i5];
                    int iIdentityHashCode2 = System.identityHashCode(this);
                    int i68 = ~iIdentityHashCode2;
                    int i69 = ((((-1197132172) + ((~((-430646235) | i68)) * 979)) + ((iIdentityHashCode2 | 297067210) * (-979))) + (((~(iIdentityHashCode2 | (-430646235))) | (~(i68 | 297067210))) * 979)) - 656030954;
                    int i70 = (i69 << 13) ^ i69;
                    int i71 = i70 ^ (i70 >>> 17);
                    ((int[]) objArr5[3])[0] = i71 ^ (i71 << 5);
                    objArr30 = objArr30;
                } else {
                    int iIntValue4 = ((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue();
                    Object[] objArr45 = new Object[i5];
                    objArr45[1] = -656030954;
                    objArr45[0] = Integer.valueOf(iIntValue4);
                    byte[] bArr2 = $$d;
                    Object[] objArr46 = new Object[1];
                    p((byte) (bArr2[37] - 1), bArr2[22], (short) 429, objArr46);
                    Class<?> cls9 = Class.forName((String) objArr46[0]);
                    Object[] objArr47 = new Object[1];
                    p(bArr2[556], bArr2[471], bArr2[1], objArr47);
                    String str20 = (String) objArr47[0];
                    Class cls10 = Integer.TYPE;
                    objArr5 = (Object[]) cls9.getMethod(str20, cls10, cls10).invoke(null, objArr45);
                    Object objE19 = e.e(1255597248);
                    if (objE19 == null) {
                        int i72 = (SystemClock.currentThreadTimeMillis() > j3 ? 1 : (SystemClock.currentThreadTimeMillis() == j3 ? 0 : -1)) + 1104;
                        int iMyTid2 = 18 - (Process.myTid() >> 22);
                        char maximumFlingVelocity3 = (char) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 3186);
                        byte b42 = (byte) 0;
                        byte b43 = b42;
                        Object[] objArr48 = new Object[1];
                        l(b42, b43, b43, objArr48);
                        objE19 = e.a(i72, iMyTid2, maximumFlingVelocity3, -323822119, false, (String) objArr48[0], null);
                    }
                    ((Field) objE19).set(null, objArr5);
                    try {
                        Long lValueOf6 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        Object objE20 = e.e(1250056122);
                        if (objE20 == null) {
                            int defaultSize3 = 1105 - View.getDefaultSize(0, 0);
                            int edgeSlop3 = 18 - (ViewConfiguration.getEdgeSlop() >> 16);
                            char scrollBarSize3 = (char) (3186 - (ViewConfiguration.getScrollBarSize() >> 8));
                            byte b44 = (byte) 0;
                            byte b45 = b44;
                            Object[] objArr49 = new Object[1];
                            l(b44, b45, (byte) (b45 | 6), objArr49);
                            objE20 = e.a(defaultSize3, edgeSlop3, scrollBarSize3, -320442717, false, (String) objArr49[0], null);
                        }
                        ((Field) objE20).set(null, lValueOf6);
                    } catch (Exception unused4) {
                        throw new RuntimeException();
                    }
                }
                int i73 = ((int[]) objArr5[1])[0];
                int i74 = ((int[]) objArr5[0])[0];
                if (i74 == i73) {
                    n = (f + 69) % 128;
                    objArr6 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                    int i75 = ((int[]) objArr5[3])[0];
                    int i76 = ((int[]) objArr5[0])[0];
                    int i77 = ((int[]) objArr5[1])[0];
                    String str21 = (String) objArr5[2];
                    int iIdentityHashCode3 = System.identityHashCode(this);
                    int i78 = ~iIdentityHashCode3;
                    int i79 = (-169418704) + (((~(667268890 | i78)) | 1722496) * (-1188));
                    int i80 = (~(iIdentityHashCode3 | (-667268891))) | 1722496;
                    int i81 = ~(60444554 | i78);
                    int i82 = i75 + i79 + ((i80 | i81) * 594) + (((~((-667268891) | i78)) | 608546832 | i81) * 594);
                    int i83 = (i82 << 13) ^ i82;
                    int i84 = i83 ^ (i83 >>> 17);
                    ((int[]) objArr6[3])[0] = i84 ^ (i84 << 5);
                    i3 = 0;
                } else {
                    new ArrayList().add((String) objArr5[2]);
                    Toast.makeText((Context) null, i74 / (((i74 - 1) * i74) % 2), 0).show();
                    objArr6 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                    int i85 = ((int[]) objArr5[3])[0];
                    int i86 = ((int[]) objArr5[0])[0];
                    int i87 = ((int[]) objArr5[1])[0];
                    String str22 = (String) objArr5[2];
                    int iIdentityHashCode4 = System.identityHashCode(this);
                    int i88 = i85 + 1737509456 + (((-302753817) | iIdentityHashCode4) * (-627)) + (((~(315336889 | iIdentityHashCode4)) | 1043050334) * (-627)) + (((~(iIdentityHashCode4 | 1043050334)) | (~((~iIdentityHashCode4) | (-315336890)))) * 627);
                    int i89 = (i88 << 13) ^ i88;
                    int i90 = i89 ^ (i89 >>> 17);
                    i3 = 0;
                    ((int[]) objArr6[3])[0] = i90 ^ (i90 << 5);
                }
                Object objE21 = e.e(1249132601);
                if (objE21 == null) {
                    int iNormalizeMetaState = 1105 - KeyEvent.normalizeMetaState(i3);
                    int edgeSlop4 = 18 - (ViewConfiguration.getEdgeSlop() >> 16);
                    char offsetBefore6 = (char) (3186 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, i3));
                    byte b46 = (byte) i3;
                    byte b47 = b46;
                    Object[] objArr50 = new Object[1];
                    l(b46, b47, (byte) (b47 | 7), objArr50);
                    objE21 = e.a(iNormalizeMetaState, edgeSlop4, offsetBefore6, -334464736, false, (String) objArr50[i3], null);
                }
                long j11 = ((Field) objE21).getLong(null);
                if (j11 != j3) {
                    n = (f + 31) % 128;
                    if (j11 + 1883 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                        Object objE22 = e.e(1251903164);
                        if (objE22 == null) {
                            int defaultSize4 = 1105 - View.getDefaultSize(0, 0);
                            int defaultSize5 = View.getDefaultSize(0, 0) + 18;
                            char cLastIndexOf = (char) (3185 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0));
                            byte b48 = (byte) 0;
                            Object[] objArr51 = new Object[1];
                            l(b48, b48, (byte) $$a.length, objArr51);
                            objE22 = e.a(defaultSize4, defaultSize5, cLastIndexOf, -319111259, false, (String) objArr51[0], null);
                        }
                        Object[] objArr52 = (Object[]) ((Field) objE22).get(null);
                        objArr8 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                        int i91 = ((int[]) objArr52[0])[0];
                        int i92 = ((int[]) objArr52[1])[0];
                        String str23 = (String) objArr52[2];
                        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
                        int i93 = ~(161018251 | elapsedCpuTime);
                        int i94 = ~elapsedCpuTime;
                        int i95 = (-269003140) + ((i93 | (~((-150995340) | i94))) * (-406)) + ((~(1039727035 | i94)) * (-406)) + (((~(elapsedCpuTime | (-888731697))) | (~((-161018252) | i94))) * 406) + 51380939;
                        int i96 = (i95 << 13) ^ i95;
                        int i97 = i96 ^ (i96 >>> 17);
                        ((int[]) objArr8[3])[0] = i97 ^ (i97 << 5);
                    } else {
                        Object[] objArr53 = new Object[1];
                        k(null, 127 - Color.green(0), null, "\u0083\u0081\u008c\u0084\u0097\u0096\u008a\u008b\u0086\u0095\u0086\u008b\u0090\u0094\u0087\u0092\u0092\u0081\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081", objArr53);
                        Class<?> cls11 = Class.forName(((String) objArr53[0]).intern());
                        Object[] objArr54 = new Object[1];
                        k(null, 127 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), null, "\u0082\u0085\u0086\u008b\u0081\u0090\u0086\u008f\u0092\u0092\u0094\u008b\u0082\u008c\u0084\u0084\u0098\u0090", objArr54);
                        applicationContext = (Context) cls11.getMethod(((String) objArr54[0]).intern(), null).invoke(null, null);
                        if (applicationContext != null) {
                            n = (f + 17) % 128;
                            if ((applicationContext instanceof ContextWrapper) || ((ContextWrapper) applicationContext).getBaseContext() != null) {
                                applicationContext = applicationContext.getApplicationContext();
                            } else {
                                applicationContext = null;
                            }
                        }
                        Object[] objArr55 = {applicationContext, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 51380939};
                        Object[] objArr56 = new Object[1];
                        k(null, MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 128, null, "\u0090 \u008a\u008c§\u0090\u0086\u008f\u0099\u0098\u009a\u0090\u0090\u009f\u0087\u0085\u008b\u0092\u008a\u0084\u0090\u0087\u0088\u0088\u008c\u0090\u0090\u0081\u0087\u0088\u0085\u008c\u0088\u0087\u008a\u0085\u008f\u0099\u0081\u0081\u0088\u0088\u0081\u0087\u008d\u0085\u0090", objArr56);
                        Class<?> cls12 = Class.forName(((String) objArr56[0]).intern());
                        byte[] bArr3 = $$d;
                        Object[] objArr57 = new Object[1];
                        p(bArr3[556], (byte) (-bArr3[c4]), (short) 77, objArr57);
                        String str24 = (String) objArr57[0];
                        Object[] objArr58 = new Object[1];
                        q(new int[]{0, 23, 0, 8}, true, "\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000", objArr58);
                        Class<?> cls13 = Class.forName((String) objArr58[0]);
                        Class cls14 = Integer.TYPE;
                        objArr7 = (Object[]) cls12.getMethod(str24, cls13, cls14, cls14).invoke(null, objArr55);
                        if (applicationContext != null) {
                            objE7 = e.e(1251903164);
                            if (objE7 == null) {
                                int pressedStateDuration = (ViewConfiguration.getPressedStateDuration() >> 16) + 1105;
                                int i98 = (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 17;
                                char minimumFlingVelocity = (char) ((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 3186);
                                byte b49 = (byte) 0;
                                Object[] objArr59 = new Object[1];
                                l(b49, b49, (byte) $$a.length, objArr59);
                                objE7 = e.a(pressedStateDuration, i98, minimumFlingVelocity, -319111259, false, (String) objArr59[0], null);
                            }
                            ((Field) objE7).set(null, objArr7);
                            try {
                                Long lValueOf7 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                                objE8 = e.e(1249132601);
                                if (objE8 == null) {
                                    int i99 = (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 1104;
                                    int iLastIndexOf = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 19;
                                    char capsMode = (char) (3186 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0));
                                    byte b50 = (byte) 0;
                                    byte b51 = b50;
                                    Object[] objArr60 = new Object[1];
                                    l(b50, b51, (byte) (b51 | 7), objArr60);
                                    objE8 = e.a(i99, iLastIndexOf, capsMode, -334464736, false, (String) objArr60[0], null);
                                }
                                ((Field) objE8).set(null, lValueOf7);
                            } catch (Exception unused5) {
                                throw new RuntimeException();
                            }
                        }
                        objArr8 = objArr7;
                    }
                } else {
                    Object[] objArr510 = new Object[1];
                    k(null, 127 - Color.green(0), null, "\u0083\u0081\u008c\u0084\u0097\u0096\u008a\u008b\u0086\u0095\u0086\u008b\u0090\u0094\u0087\u0092\u0092\u0081\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081", objArr510);
                    Class<?> cls15 = Class.forName(((String) objArr510[0]).intern());
                    Object[] objArr511 = new Object[1];
                    k(null, 127 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), null, "\u0082\u0085\u0086\u008b\u0081\u0090\u0086\u008f\u0092\u0092\u0094\u008b\u0082\u008c\u0084\u0084\u0098\u0090", objArr511);
                    applicationContext = (Context) cls15.getMethod(((String) objArr511[0]).intern(), null).invoke(null, null);
                    if (applicationContext != null) {
                        n = (f + 17) % 128;
                        if (applicationContext instanceof ContextWrapper) {
                            applicationContext = applicationContext.getApplicationContext();
                        } else {
                            applicationContext = applicationContext.getApplicationContext();
                        }
                    }
                    Object[] objArr512 = {applicationContext, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 51380939};
                    Object[] objArr513 = new Object[1];
                    k(null, MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 128, null, "\u0090 \u008a\u008c§\u0090\u0086\u008f\u0099\u0098\u009a\u0090\u0090\u009f\u0087\u0085\u008b\u0092\u008a\u0084\u0090\u0087\u0088\u0088\u008c\u0090\u0090\u0081\u0087\u0088\u0085\u008c\u0088\u0087\u008a\u0085\u008f\u0099\u0081\u0081\u0088\u0088\u0081\u0087\u008d\u0085\u0090", objArr513);
                    Class<?> cls16 = Class.forName(((String) objArr513[0]).intern());
                    byte[] bArr4 = $$d;
                    Object[] objArr514 = new Object[1];
                    p(bArr4[556], (byte) (-bArr4[c4]), (short) 77, objArr514);
                    String str25 = (String) objArr514[0];
                    Object[] objArr515 = new Object[1];
                    q(new int[]{0, 23, 0, 8}, true, "\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000", objArr515);
                    Class<?> cls17 = Class.forName((String) objArr515[0]);
                    Class cls18 = Integer.TYPE;
                    objArr7 = (Object[]) cls16.getMethod(str25, cls17, cls18, cls18).invoke(null, objArr512);
                    if (applicationContext != null) {
                        objE7 = e.e(1251903164);
                        if (objE7 == null) {
                            int pressedStateDuration2 = (ViewConfiguration.getPressedStateDuration() >> 16) + 1105;
                            int i910 = (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 17;
                            char minimumFlingVelocity2 = (char) ((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 3186);
                            byte b410 = (byte) 0;
                            Object[] objArr516 = new Object[1];
                            l(b410, b410, (byte) $$a.length, objArr516);
                            objE7 = e.a(pressedStateDuration2, i910, minimumFlingVelocity2, -319111259, false, (String) objArr516[0], null);
                        }
                        ((Field) objE7).set(null, objArr7);
                        Long lValueOf8 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        objE8 = e.e(1249132601);
                        if (objE8 == null) {
                            int i911 = (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 1104;
                            int iLastIndexOf2 = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 19;
                            char capsMode2 = (char) (3186 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0));
                            byte b52 = (byte) 0;
                            byte b53 = b52;
                            Object[] objArr61 = new Object[1];
                            l(b52, b53, (byte) (b53 | 7), objArr61);
                            objE8 = e.a(i911, iLastIndexOf2, capsMode2, -334464736, false, (String) objArr61[0], null);
                        }
                        ((Field) objE8).set(null, lValueOf8);
                    }
                    objArr8 = objArr7;
                }
                int i100 = ((int[]) objArr8[1])[0];
                int i101 = ((int[]) objArr8[0])[0];
                if (i101 == i100) {
                    objArr9 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                    int i102 = ((int[]) objArr8[3])[0];
                    int i103 = ((int[]) objArr8[0])[0];
                    int i104 = ((int[]) objArr8[1])[0];
                    String str26 = (String) objArr8[2];
                    int iIdentityHashCode5 = System.identityHashCode(this);
                    int i105 = (-645457212) + ((~(iIdentityHashCode5 | 927375160)) * 216);
                    int i106 = ~iIdentityHashCode5;
                    int i107 = i102 + i105 + ((1072078779 | i106) * (-216)) + (((~(i106 | 927375160)) | (-199661716)) * 216);
                    int i108 = (i107 << 13) ^ i107;
                    int i109 = i108 ^ (i108 >>> 17);
                    ((int[]) objArr9[3])[0] = i109 ^ (i109 << 5);
                } else {
                    int[] iArr3 = new int[i101];
                    int i111 = i101 - 1;
                    iArr3[i111] = 1;
                    Toast.makeText((Context) null, iArr3[((i101 * i111) % 2) - 1], 1).show();
                    objArr9 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                    int i112 = ((int[]) objArr8[3])[0];
                    int i113 = ((int[]) objArr8[0])[0];
                    int i114 = ((int[]) objArr8[1])[0];
                    String str27 = (String) objArr8[2];
                    int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
                    int i115 = i112 + 426326404 + (((~((-286555131) | startElapsedRealtime)) | (-459275259)) * (-502)) + ((~((~startElapsedRealtime) | (-18116945))) * (-502)) + (((~(startElapsedRealtime | (-441158315))) | (-286555131)) * 502);
                    int i116 = (i115 << 13) ^ i115;
                    int i117 = i116 ^ (i116 >>> 17);
                    ((int[]) objArr9[3])[0] = i117 ^ (i117 << 5);
                }
                Object[] objArr62 = new Object[1];
                r((byte) (ExpandableListView.getPackedPositionGroup(0L) + 37), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 6, "\u0001%,\u0000\u001c0", objArr62);
                String strIntern5 = ((String) objArr62[0]).intern();
                Object[] objArr63 = new Object[1];
                k(null, 127 - Color.blue(0), null, "\u008c\u0084\u0085\u008b\u0089\u008a\u008c§\u0083\u0086\u0085\u0084\u0083\u0082\u0094", objArr63);
                String strConcat = strIntern5.concat(((String) objArr63[0]).intern());
                int i118 = ((int[]) objArr22[2])[0];
                int i119 = i118 * i118;
                int i120 = -(849193539 * i118);
                int i121 = ((((i119 | i120) << 1) - (i119 ^ i120)) - (~(-(i118 * 1662114411)))) - 1;
                int i122 = (i121 ^ 1302985105) + ((1302985105 & i121) << 1);
                int i123 = i122 >> 17;
                int i124 = (i123 - 65535) / 32768;
                int i125 = -(((i122 - (~((i124 ^ 1) + ((i124 & 1) << 1)))) - 1) ^ ((((((-65535) | i123) << 1) - (i123 ^ (-65535))) / 32768) + 1));
                int i126 = (i125 ^ 9) + ((i125 & 9) << 1);
                int i127 = ((i126 >> 28) - 31) / 16;
                int i128 = ((i127 | 1) << 1) - (i127 ^ 1);
                int i129 = 9541080 / (((-(((i128 | 1) << 1) - (i128 ^ 1))) & i126) * 1559);
                int i130 = ((int[]) objArr9[3])[0];
                int i131 = ((i130 * i130) - (~(-(2100033693 * i130)))) - 1;
                int i132 = -(i130 * (-1708885669));
                int i133 = (i131 ^ i132) + ((i132 & i131) << 1);
                int i134 = (i133 ^ 2137995280) + ((2137995280 & i133) << 1);
                int i135 = ((i134 >> 23) - 1023) / 512;
                int i136 = (i135 ^ 1) + ((i135 & 1) << 1);
                int i137 = (i134 ^ i136) + ((i136 & i134) << 1);
                int i138 = ((i134 >> 29) - 15) / 8;
                int i139 = -(i137 ^ ((i138 & 1) + (i138 | 1)));
                int i140 = (i139 ^ 7) + ((i139 & 7) << 1);
                int i141 = i140 >> 27;
                int i142 = (((i141 ^ (-63)) + ((i141 & (-63)) << 1)) / 32) + 1;
                KeyStore keyStore = KeyStore.getInstance(strConcat.substring(i129 + ((-4467946) / (((-(((i142 | 1) << 1) - (i142 ^ 1))) & i140) * 947))));
                keyStore.load(null);
                Object[] objArr64 = new Object[1];
                r((byte) (64 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))), (KeyEvent.getMaxKeyCode() >> 16) + 12, "\u001e\u00060\u001c#+\u0004%0\u0007\u001c\u0000", objArr64);
                String strIntern6 = ((String) objArr64[0]).intern();
                Object[] objArr65 = new Object[1];
                r((byte) (TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 110), (ViewConfiguration.getEdgeSlop() >> 16) + 8, "\u001f\u0005\u0013\f\u0003+\u0018\u0004", objArr65);
                String strConcat2 = strIntern6.concat(((String) objArr65[0]).intern());
                int i143 = ((int[]) objArr30[c2])[0];
                int i144 = i143 * i143;
                int i145 = -(32186910 * i143);
                int i146 = (((i144 & i145) + (i144 | i145)) - (~(-(i143 * (-2127215704))))) - 1887603384;
                int i147 = i146 >> 25;
                int i148 = ((i147 ^ (-255)) + ((i147 & (-255)) << 1)) / 128;
                int i149 = (i146 - (~(((i148 | 1) << 1) - (i148 ^ 1)))) - 1;
                int i150 = i146 >> 17;
                int i151 = (((-65535) ^ i150) + ((i150 & (-65535)) << 1)) / 32768;
                int i152 = -(i149 ^ (((i151 | 1) << 1) - (i151 ^ 1)));
                int i153 = (i152 & 4) + (i152 | 4);
                int i154 = i153 >> 15;
                int i155 = ((((-262143) | i154) << 1) - (i154 ^ (-262143))) / 131072;
                int i156 = ((i155 | 1) << 1) - (i155 ^ 1);
                int i157 = 1519232 / (((-((i156 ^ 1) + ((i156 & 1) << 1))) & i153) * 572);
                int i158 = ((int[]) objArr4[3])[0];
                int i159 = ((i158 * i158) - (~(-(1652847012 * i158)))) - 1;
                int i160 = -(i158 * (-967028672));
                int i161 = ((i159 ^ i160) + ((i160 & i159) << 1)) - 931765052;
                int i162 = i161 >> 28;
                int i163 = ((i162 ^ (-31)) + ((i162 & (-31)) << 1)) / 16;
                int i164 = ((i163 | 1) << 1) - (i163 ^ 1);
                int i165 = ((i161 | i164) << 1) - (i164 ^ i161);
                int i166 = ((i161 >> 17) - 65535) / 32768;
                int i167 = -(i165 ^ ((i166 ^ 1) + ((i166 & 1) << 1)));
                int i168 = (i167 & 9) + (i167 | 9);
                int i169 = ((i168 >> 25) - 255) / 128;
                int i170 = ((i169 | 1) << 1) - (i169 ^ 1);
                int i171 = i157 + (9308520 / (((-((i170 ^ 1) + ((i170 & 1) << 1))) & i168) * 1170));
                int i172 = ((int[]) objArr6[3])[0];
                int i173 = i172 * i172;
                int i174 = -(203095848 * i172);
                int i175 = (i173 & i174) + (i173 | i174);
                int i176 = -(i172 * 344338014);
                int i177 = (i175 ^ i176) + ((i176 & i175) << 1);
                int i178 = (i177 ^ (-223799159)) + (((-223799159) & i177) << 1);
                int i179 = i178 >> 23;
                int i180 = ((i179 ^ (-1023)) + ((i179 & (-1023)) << 1)) / 512;
                int i181 = (i180 ^ 1) + ((i180 & 1) << 1);
                int i182 = ((i178 | i181) << 1) - (i181 ^ i178);
                int i183 = i178 >> 18;
                int i184 = -(i182 ^ ((((i183 & (-32767)) + (i183 | (-32767))) / 16384) + 1));
                int i185 = (i184 ^ 2) + ((i184 & 2) << 1);
                int i186 = i185 >> 20;
                int i187 = (((i186 & (-8191)) + (i186 | (-8191))) / RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT) + 1;
                Intrinsics.checkNotNullExpressionValue(keyStore, strConcat2.substring(i171 + ((-1560576) / (((-((i187 & 1) + (1 | i187))) & i185) * 508))));
                return keyStore;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add((String) objArr2[c4]);
            arrayList.add((String) objArr2[3]);
            arrayList.add((String) objArr2[c3]);
            arrayList.add((String) objArr2[1]);
            arrayList.add((String) objArr2[0]);
            arrayList.add((String) objArr2[r3]);
            arrayList.add((String) objArr2[2]);
            throw null;
        }
        throw null;
    }

    static void e() {
        j = new char[]{31719, 31673, 31638, 31644, 31616, 31643, 31641, 31639, 31642, 31622, 31646, 31644, 31617, 31646, 31657, 31688, 31649, 31617, 31641, 31644, 31617, 31646, 31641};
    }
}
