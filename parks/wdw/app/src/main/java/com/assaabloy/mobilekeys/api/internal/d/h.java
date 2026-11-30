package com.assaabloy.mobilekeys.api.internal.d;

import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
final class h {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static long c;
    private static char f;
    private static int g;
    private static long h;
    private static char[] i;
    private static int j;
    private static int n;
    private final int a;
    private final int b;
    private final TimeUnit d;
    private final int e;

    static final class e {
        private static final TimeUnit e = TimeUnit.MILLISECONDS;
        int c = 2;
        int a = 3000;
        int d = 3;
        TimeUnit b = e;

        e() {
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(int r6, short r7, short r8) {
        /*
            int r8 = 121 - r8
            int r6 = r6 + 4
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.d.h.$$a
            int r7 = r7 * 3
            int r1 = 1 - r7
            byte[] r1 = new byte[r1]
            r2 = 0
            int r7 = 0 - r7
            if (r0 != 0) goto L16
            r3 = r0
            r4 = r2
            r0 = r8
            r8 = r6
            goto L2d
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r8
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r7) goto L24
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L24:
            int r6 = r6 + 1
            r3 = r0[r6]
            r5 = r8
            r8 = r6
            r6 = r3
            r3 = r0
            r0 = r5
        L2d:
            int r6 = r6 + r0
            r0 = r8
            r8 = r6
            r6 = r0
            r0 = r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.d.h.$$c(int, short, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        g = 0;
        n = 1;
        c = -5063132714524906105L;
        j = 131125306;
        f = (char) 28039;
        i = new char[]{62624, 24340, 41944, 63389, 23124, 44598, 62166, 18062, 43381, 64769, 16857, 38298, 63591, 19473, 37059, 58515, 20318, 37641, 59353, 19339, 40541, 62637, 24349, 41936, 63387, 10433, 33619, 32659, 11227, 34304, 29274, 11924, 39640, 29973, 8539, 40414, 18895, 9308, 62647, 24339, 41966, 63370, 23117, 44561, 62167, 18077, 16131, 38077, 26747, 15407, 37372};
        h = -304216172719284356L;
    }

    private /* synthetic */ h(int i2, int i3, int i4, TimeUnit timeUnit, byte b) {
        this(i2, i3, i4, timeUnit);
    }

    static h c() {
        e eVar = new e();
        h hVar = new h(eVar.c, eVar.a, eVar.d, eVar.b, (byte) 0);
        n = (g + 21) % 128;
        return hVar;
    }

    static void init$0() {
        $$a = new byte[]{15, 7, -128, -1};
        $$b = 165;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0015  */
    /* JADX WARN: Code duplicated, block: B:9:0x001a  */
    private static void k(int i2, String str, String str2, char c2, String str3, Object[] objArr) throws Throwable {
        Object charArray;
        char[] charArray2;
        char[] charArray3;
        int i3 = $11 + 125;
        $10 = i3 % 128;
        int i4 = 2;
        int i5 = 0;
        if (i3 % 2 != 0) {
            int i10 = 54 / 0;
            if (str3 != null) {
                charArray = str3.toCharArray();
            } else {
                charArray = str3;
            }
        } else if (str3 != null) {
            charArray = str3.toCharArray();
        } else {
            charArray = str3;
        }
        char[] cArr = (char[]) charArray;
        if (str2 != null) {
            $10 = ($11 + 73) % 128;
            charArray2 = str2.toCharArray();
        } else {
            charArray2 = str2;
        }
        char[] cArr2 = charArray2;
        if (str != null) {
            int i11 = $11 + 21;
            $10 = i11 % 128;
            if (i11 % 2 != 0) {
                charArray3 = str.toCharArray();
                int i12 = 76 / 0;
            } else {
                charArray3 = str.toCharArray();
            }
            $11 = ($10 + 95) % 128;
        } else {
            charArray3 = str;
        }
        char[] cArr3 = charArray3;
        com.e.b.h hVar = new com.e.b.h();
        int length = cArr.length;
        char[] cArr4 = new char[length];
        int length2 = cArr3.length;
        char[] cArr5 = new char[length2];
        System.arraycopy(cArr, 0, cArr4, 0, length);
        System.arraycopy(cArr3, 0, cArr5, 0, length2);
        cArr4[0] = (char) (cArr4[0] ^ c2);
        cArr5[2] = (char) (cArr5[2] + ((char) i2));
        int length3 = cArr2.length;
        char[] cArr6 = new char[length3];
        hVar.d = 0;
        while (hVar.d < length3) {
            $11 = ($10 + 51) % 128;
            try {
                Object[] objArr2 = {hVar};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(362015621);
                if (objE == null) {
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(840 - (CdmaCellLocation.convertQuartSecToDecDegrees(i5) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(i5) == 0.0d ? 0 : -1)), KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 16, (char) (View.getDefaultSize(i5, i5) + 59308), -1275604324, false, "s", new Class[]{Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                Object[] objArr3 = {hVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-700690952);
                if (objE2 == null) {
                    int trimmedLength = 1199 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING);
                    int i13 = 18 - (CdmaCellLocation.convertQuartSecToDecDegrees(i5) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(i5) == 0.0d ? 0 : -1));
                    char minimumFlingVelocity = (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16);
                    byte b = $$a[3];
                    byte b2 = (byte) (b + 1);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(trimmedLength, i13, minimumFlingVelocity, 1884845281, false, $$c(b, b2, (byte) (b2 | 8)), new Class[]{Object.class});
                }
                int iIntValue2 = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                int i14 = cArr4[hVar.d % 4] * 32718;
                Object[] objArr4 = new Object[3];
                objArr4[i4] = Integer.valueOf(cArr5[iIntValue]);
                objArr4[1] = Integer.valueOf(i14);
                objArr4[i5] = hVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(2118440965);
                Class cls = Integer.TYPE;
                if (objE3 == null) {
                    int iLastIndexOf = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 2139;
                    int tapTimeout = (ViewConfiguration.getTapTimeout() >> 16) + 20;
                    int i15 = i5;
                    char cMakeMeasureSpec = (char) View.MeasureSpec.makeMeasureSpec(i15, i15);
                    byte b3 = $$a[3];
                    byte b4 = (byte) (b3 + 1);
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(iLastIndexOf, tapTimeout, cMakeMeasureSpec, -668933860, false, $$c(b3, b4, (byte) (b4 | 9)), new Class[]{Object.class, cls, cls});
                }
                ((Method) objE3).invoke(null, objArr4);
                int i16 = cArr4[iIntValue2] * 32718;
                int i17 = i4;
                Object[] objArr5 = new Object[i17];
                objArr5[1] = Integer.valueOf(cArr5[iIntValue]);
                objArr5[0] = Integer.valueOf(i16);
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-378725242);
                if (objE4 == null) {
                    int iResolveSize = 2040 - View.resolveSize(0, 0);
                    int scrollBarFadeDuration = (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 20;
                    char cMakeMeasureSpec2 = (char) View.MeasureSpec.makeMeasureSpec(0, 0);
                    byte b5 = $$a[3];
                    byte b10 = (byte) (b5 + 1);
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(iResolveSize, scrollBarFadeDuration, cMakeMeasureSpec2, 1325999519, false, $$c(b5, b10, b10), new Class[]{cls, cls});
                }
                cArr5[iIntValue2] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                char c3 = hVar.e;
                cArr4[iIntValue2] = c3;
                int i18 = hVar.d;
                cArr6[i18] = (char) (((((long) (c3 ^ cArr2[i18])) ^ (c ^ (-5063132714524906105L))) ^ ((long) ((int) (((long) j) ^ (-5063132714524906105L))))) ^ ((long) ((char) (((long) f) ^ (-5063132714524906105L)))));
                hVar.d = i18 + 1;
                i4 = i17;
                i5 = 0;
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        }
        objArr[0] = new String(cArr6);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:44:0x01c5  */
    private static void l(int i2, char c2, int i3, Object[] objArr) throws Throwable {
        Throwable cause;
        long j2;
        int i4;
        com.e.b.o oVar = new com.e.b.o();
        long[] jArr = new long[i2];
        oVar.a = 0;
        while (true) {
            int i5 = oVar.a;
            if (i5 >= i2) {
                break;
            }
            try {
                Object[] objArr2 = {Integer.valueOf(i[i3 + i5])};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-862709795);
                Class cls = Integer.TYPE;
                if (objE == null) {
                    int offsetBefore = 1217 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
                    int iIndexOf = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 19;
                    j2 = 0;
                    char cLastIndexOf = (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 1);
                    byte b = $$a[3];
                    byte b2 = (byte) (b + 1);
                    i4 = -171558535;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(offsetBefore, iIndexOf, cLastIndexOf, 1794125508, false, $$c(b, b2, (byte) (b2 | 11)), new Class[]{cls});
                } else {
                    j2 = 0;
                    i4 = -171558535;
                }
                Long l = (Long) ((Method) objE).invoke(null, objArr2);
                l.longValue();
                Object[] objArr3 = {l, Long.valueOf(i5), Long.valueOf(h), Integer.valueOf(c2)};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1318219869);
                if (objE2 == null) {
                    int iMyPid = 2099 - (Process.myPid() >> 22);
                    int mode = 19 - View.MeasureSpec.getMode(0);
                    char cNormalizeMetaState = (char) (KeyEvent.normalizeMetaState(0) + 60986);
                    byte b3 = $$a[3];
                    byte b4 = (byte) (b3 + 1);
                    String str$$c = $$c(b3, b4, (byte) (b4 | 10));
                    Class cls2 = Long.TYPE;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iMyPid, mode, cNormalizeMetaState, -386512572, false, str$$c, new Class[]{cls2, cls2, cls2, cls});
                }
                jArr[i5] = ((Long) ((Method) objE2).invoke(null, objArr3)).longValue();
                Object[] objArr4 = {oVar, oVar};
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(i4);
                if (objE3 == null) {
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 2385, 18 - (ViewConfiguration.getGlobalActionKeyTimeout() > j2 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == j2 ? 0 : -1)), (char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 4678), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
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
        char[] cArr = new char[i2];
        oVar.a = 0;
        $10 = ($11 + 113) % 128;
        while (true) {
            int i10 = oVar.a;
            if (i10 >= i2) {
                objArr[0] = new String(cArr);
                return;
            }
            int i11 = $10 + 21;
            $11 = i11 % 128;
            if (i11 % 2 == 0) {
                cArr[i10] = (char) jArr[i10];
                Object[] objArr5 = {oVar, oVar};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
                if (objE4 == null) {
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(2386 - Color.alpha(0), 17 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), (char) ((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
                throw null;
            }
            cArr[i10] = (char) jArr[i10];
            Object[] objArr6 = {oVar, oVar};
            Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
            if (objE5 == null) {
                objE5 = com.assaabloy.mobilekeys.api.internal.e.a(2386 - ExpandableListView.getPackedPositionGroup(0L), View.MeasureSpec.makeMeasureSpec(0, 0) + 17, (char) ((ViewConfiguration.getScrollDefaultDelay() >> 16) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
            }
            ((Method) objE5).invoke(null, objArr6);
        }
    }

    public final int a() {
        int i2 = n;
        int i3 = this.a;
        int i4 = i2 + 19;
        g = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 74 / 0;
        }
        return i3;
    }

    public final TimeUnit b() {
        int i2 = n;
        TimeUnit timeUnit = this.d;
        g = (i2 + 79) % 128;
        return timeUnit;
    }

    public final int d() {
        int i2 = g;
        int i3 = this.b;
        n = (i2 + 19) % 128;
        return i3;
    }

    public final int e() {
        int i2 = g;
        int i3 = i2 + 27;
        n = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.e;
        if (i4 == 0) {
            int i10 = 99 / 0;
        }
        n = (i2 + 25) % 128;
        return i5;
    }

    private h(int i2, int i3, int i4, TimeUnit timeUnit) {
        this.b = i2;
        this.a = i3;
        this.e = i4;
        this.d = timeUnit;
    }

    private static void a(long j2, long j3) throws Throwable {
        long j4 = j2 ^ (j3 << 32);
        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1284592905);
        if (objE == null) {
            objE = com.assaabloy.mobilekeys.api.internal.e.a(136 - ExpandableListView.getPackedPositionGroup(0L), 46 - (Process.myPid() >> 22), (char) (MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 57293), 353014766, false, "e", null);
        }
        ((Field) objE).get(null);
        Class cls = (Class) com.assaabloy.mobilekeys.api.internal.e.d(182 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 53, (char) ((-1) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0)));
        Object[] objArr = new Object[1];
        k(Drawable.resolveOpacity(0, 0) + 1060670940, "\u0000\u0000\u0000\u0000", "⻍癘ྂ阵ᶍ", (char) (57079 - (ViewConfiguration.getScrollBarSize() >> 8)), "\udc8c㢍\uf73f痞", objArr);
        String strIntern = ((String) objArr[0]).intern();
        n = (g + 1) % 128;
        try {
            Object[] objArr2 = {cls, strIntern};
            Object[] objArr3 = new Object[1];
            l(View.resolveSizeAndState(0, 0, 0) + 21, (char) (ViewConfiguration.getLongPressTimeout() >> 16), Color.blue(0), objArr3);
            Method method = Intrinsics.class.getMethod(((String) objArr3[0]).intern(), Object.class, String.class);
            method.setAccessible(true);
            method.invoke(null, objArr2);
            Object[] objArr4 = new Object[1];
            k(AndroidCharacter.getMirror('0') - 13058, "\u0000\u0000\u0000\u0000", "屈酪떈픏퀘\ue5da瑙", (char) ((-1) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0')), "⸢\u0dcd⒀꿴", objArr4);
            Method method2 = Class.class.getMethod(((String) objArr4[0]).intern(), null);
            method2.setAccessible(true);
            Object objInvoke = method2.invoke(cls, null);
            Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1556751084);
            if (objE2 == null) {
                objE2 = com.assaabloy.mobilekeys.api.internal.e.a(704 - Color.green(0), Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 43, (char) ((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 4770), -89252875, false, "d", null);
            }
            Object obj = ((Field) objE2).get(null);
            Object[] objArr5 = new Object[1];
            k((ViewConfiguration.getMaximumFlingVelocity() >> 16) - 727955202, "\u0000\u0000\u0000\u0000", "驒뼆\uf5fcᖥ啢⍍춵黑钗ֻ륭", (char) View.resolveSizeAndState(0, 0, 0), "︖鱈\ue9d4痫", objArr5);
            Method method3 = HashMap.class.getMethod(((String) objArr5[0]).intern(), Object.class);
            method3.setAccessible(true);
            if (!((Boolean) method3.invoke(obj, objInvoke)).booleanValue()) {
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1556751084);
                if (objE3 == null) {
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(704 - (ViewConfiguration.getPressedStateDuration() >> 16), 42 - Color.green(0), (char) ((ViewConfiguration.getJumpTapTimeout() >> 16) + 4770), -89252875, false, "d", null);
                }
                Map map = (Map) ((Field) objE3).get(null);
                Object[] objArr6 = new Object[1];
                l(4 - ((Process.getThreadPriority(0) + 20) >> 6), (char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), Color.argb(0, 0, 0, 0) + 21, objArr6);
                Object[] objArr7 = {objInvoke, ((String) objArr6[0]).intern()};
                Object[] objArr8 = new Object[1];
                k((ViewConfiguration.getJumpTapTimeout() >> 16) - 1893524454, "\u0000\u0000\u0000\u0000", "泚Ḱḹ᫆铫藋뽝斴쥾ꠧɪ䨽ᎡᪧꝬ钮ꏫപ溈\u0bbc嶽褲껻㸄᱔綸⇐", (char) (435 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0')), "\u1ad4⌜뒏\udc01", objArr8);
                Method method4 = Intrinsics.class.getMethod(((String) objArr8[0]).intern(), Object.class, String.class);
                method4.setAccessible(true);
                method4.invoke(null, objArr7);
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1557674605);
                if (objE4 == null) {
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(704 - KeyEvent.normalizeMetaState(0), View.resolveSize(0, 0) + 42, (char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 4769), -88341644, false, "e", null);
                }
                ((Field) objE4).get(null);
                Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1553980521);
                if (objE5 == null) {
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(704 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), Color.alpha(0) + 42, (char) (ExpandableListView.getPackedPositionGroup(0L) + 4770), -84155024, false, "a", null);
                }
                try {
                    Object[] objArr9 = {cls, ((Field) objE5).get(null)};
                    Object objE6 = com.assaabloy.mobilekeys.api.internal.e.e(1371415677);
                    if (objE6 == null) {
                        objE6 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getScrollDefaultDelay() >> 16) + 746, (ViewConfiguration.getLongPressTimeout() >> 16) + 43, (char) ((CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 1363), -136700572, false, null, new Class[]{Class.class, com.assaabloy.mobilekeys.common.c.a.e.class});
                    }
                    Object[] objArr10 = {objInvoke, ((Constructor) objE6).newInstance(objArr9)};
                    Object[] objArr11 = new Object[1];
                    k((-2121654037) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), "\u0000\u0000\u0000\u0000", "ﰸ㪂ᘑ", (char) (23087 - Color.argb(0, 0, 0, 0)), "\uecc2訠⾁祚", objArr11);
                    Method method5 = Map.class.getMethod(((String) objArr11[0]).intern(), Object.class, Object.class);
                    method5.setAccessible(true);
                    method5.invoke(map, objArr10);
                    g = (n + 41) % 128;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            Object objE7 = com.assaabloy.mobilekeys.api.internal.e.e(1556751084);
            if (objE7 == null) {
                objE7 = com.assaabloy.mobilekeys.api.internal.e.a(Color.blue(0) + 704, 42 - (ViewConfiguration.getTapTimeout() >> 16), (char) (4769 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING)), -89252875, false, "d", null);
            }
            Object obj2 = ((Field) objE7).get(null);
            Object[] objArr12 = {objInvoke};
            Object[] objArr13 = new Object[1];
            k(1662962071 - ((Process.getThreadPriority(0) + 20) >> 6), "\u0000\u0000\u0000\u0000", "⅘瘉˗", (char) (39618 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0)), "霔ỉ썣羚", objArr13);
            Method method6 = HashMap.class.getMethod(((String) objArr13[0]).intern(), Object.class);
            method6.setAccessible(true);
            Object objInvoke2 = method6.invoke(obj2, objArr12);
            Object[] objArr14 = new Object[1];
            k((-16777216) - Color.rgb(0, 0, 0), "\u0000\u0000\u0000\u0000", "똙ᛓ凑\uf6f5킲将\uf150\uf325䦈횢鏏\uddeb", (char) (ViewConfiguration.getJumpTapTimeout() >> 16), "峚\u245fﻀ朁", objArr14);
            Method method7 = Intrinsics.class.getMethod(((String) objArr14[0]).intern(), Object.class);
            method7.setAccessible(true);
            method7.invoke(null, objInvoke2);
            Log4KeysLogger log4KeysLogger = (Log4KeysLogger) objInvoke2;
            Constructor declaredConstructor = StringBuilder.class.getDeclaredConstructor(null);
            declaredConstructor.setAccessible(true);
            Object objNewInstance = declaredConstructor.newInstance(null);
            Object[] objArr15 = new Object[1];
            l(13 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), (char) (56395 - (ViewConfiguration.getJumpTapTimeout() >> 16)), 24 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0), objArr15);
            Object[] objArr16 = {((String) objArr15[0]).intern()};
            Object[] objArr17 = new Object[1];
            k(TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0), "\u0000\u0000\u0000\u0000", "댷鉵븛᷄Ꜩ\uf449", (char) (48299 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))), "乮Ԣꩳ宼", objArr17);
            Method method8 = StringBuilder.class.getMethod(((String) objArr17[0]).intern(), String.class);
            method8.setAccessible(true);
            Object objInvoke3 = method8.invoke(objNewInstance, objArr16);
            Object[] objArr18 = {Long.valueOf(j4)};
            Object[] objArr19 = new Object[1];
            k((-1) - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), "\u0000\u0000\u0000\u0000", "댷鉵븛᷄Ꜩ\uf449", (char) (Color.argb(0, 0, 0, 0) + 48298), "乮Ԣꩳ宼", objArr19);
            Method method9 = StringBuilder.class.getMethod(((String) objArr19[0]).intern(), Long.TYPE);
            method9.setAccessible(true);
            Object objInvoke4 = method9.invoke(objInvoke3, objArr18);
            Object[] objArr20 = new Object[1];
            l(7 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), (char) ((-1) - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0)), Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 39, objArr20);
            Method method10 = StringBuilder.class.getMethod(((String) objArr20[0]).intern(), null);
            method10.setAccessible(true);
            Object[] objArr21 = {method10.invoke(objInvoke4, null)};
            Object[] objArr22 = new Object[1];
            l(View.resolveSize(0, 0) + 5, (char) ((ViewConfiguration.getScrollDefaultDelay() >> 16) + 52132), KeyEvent.getDeadChar(0, 0) + 46, objArr22);
            Method method11 = Log4KeysLogger.class.getMethod(((String) objArr22[0]).intern(), String.class);
            method11.setAccessible(true);
            method11.invoke(log4KeysLogger, objArr21);
            com.assaabloy.mobilekeys.api.internal.b.j.class.getField("b").setBoolean(null, true);
        } catch (Throwable th3) {
            Throwable cause2 = th3.getCause();
            if (cause2 == null) {
                throw th3;
            }
            throw cause2;
        }
    }
}
