package com.assaabloy.mobilekeys.api.internal.statistics;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.os.Process;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class m extends ai {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static long c;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class b {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        public static final b a;
        private static b b;
        public static final b c;
        private static b d;
        public static final b e;
        private static b f;
        private static b g;
        private static char[] h;
        private static b i;
        private static final /* synthetic */ b[] j;
        private static int k;
        private static int l;
        private static int m;
        private static long n;
        private static int o;

        /* JADX WARN: Code duplicated, block: B:10:0x0023  */
        /* JADX WARN: Code duplicated, block: B:8:0x001d  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0028). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(short r6, int r7, byte r8) {
            /*
                int r8 = 111 - r8
                int r6 = r6 * 2
                int r0 = r6 + 1
                byte[] r1 = com.assaabloy.mobilekeys.api.internal.statistics.m.b.$$a
                int r7 = r7 * 3
                int r7 = 4 - r7
                byte[] r0 = new byte[r0]
                r2 = 0
                if (r1 != 0) goto L15
                r3 = r6
                r8 = r7
                r4 = r2
                goto L28
            L15:
                r3 = r2
            L16:
                byte r4 = (byte) r8
                r0[r3] = r4
                int r4 = r3 + 1
                if (r3 != r6) goto L23
                java.lang.String r6 = new java.lang.String
                r6.<init>(r0, r2)
                return r6
            L23:
                r3 = r1[r7]
                r5 = r8
                r8 = r7
                r7 = r5
            L28:
                int r3 = -r3
                int r7 = r7 + r3
                int r8 = r8 + 1
                r3 = r8
                r8 = r7
                r7 = r3
                r3 = r4
                goto L16
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.statistics.m.b.$$c(short, int, byte):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            o = 0;
            l = 1;
            m = 0;
            k = 1;
            c();
            Object[] objArr = new Object[1];
            p(16 - (ViewConfiguration.getLongPressTimeout() >> 16), (char) (ViewConfiguration.getPressedStateDuration() >> 16), AndroidCharacter.getMirror('0') - '0', objArr);
            c = new b(((String) objArr[0]).intern(), 0);
            Object[] objArr2 = new Object[1];
            p((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 16, (char) ((-1) - ExpandableListView.getPackedPositionChild(0L)), TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 17, objArr2);
            e = new b(((String) objArr2[0]).intern(), 1);
            Object[] objArr3 = new Object[1];
            p(Color.red(0) + 18, (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16), Color.red(0) + 32, objArr3);
            d = new b(((String) objArr3[0]).intern(), 2);
            Object[] objArr4 = new Object[1];
            p(17 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0), (char) (ViewConfiguration.getLongPressTimeout() >> 16), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 49, objArr4);
            b = new b(((String) objArr4[0]).intern(), 3);
            Object[] objArr5 = new Object[1];
            p(14 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), (char) (Color.blue(0) + 52240), 68 - (KeyEvent.getMaxKeyCode() >> 16), objArr5);
            f = new b(((String) objArr5[0]).intern(), 4);
            Object[] objArr6 = new Object[1];
            p((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 18, (char) (43863 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0)), 82 - (ViewConfiguration.getPressedStateDuration() >> 16), objArr6);
            g = new b(((String) objArr6[0]).intern(), 5);
            Object[] objArr7 = new Object[1];
            p(Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 19, (char) (56486 - (ViewConfiguration.getDoubleTapTimeout() >> 16)), 99 - ImageFormat.getBitsPerPixel(0), objArr7);
            i = new b(((String) objArr7[0]).intern(), 6);
            Object[] objArr8 = new Object[1];
            p(16 - Color.green(0), (char) (50042 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))), (ViewConfiguration.getJumpTapTimeout() >> 16) + 118, objArr8);
            a = new b(((String) objArr8[0]).intern(), 7);
            j = e();
            l = (o + 23) % 128;
        }

        private b(String str, int i2) {
            super(str, i2);
        }

        static void c() {
            h = new char[]{62599, 39374, 11792, 45897, 16826, 55035, 31527, 2162, 40652, 8965, 45132, 18078, 60401, 30777, 3452, 37801, 62598, 39365, 11792, 45897, 16826, 55035, 31527, 2162, 40652, 8965, 45132, 18078, 60401, 30777, 3452, 37801, 62605, 39364, 11788, 45904, 16806, 55026, 31520, 2148, 40647, 8974, 45136, 18057, 60410, 30779, 3431, 37810, 8204, 46405, 62605, 39364, 11788, 45904, 16806, 55026, 31520, 2148, 40646, 8965, 45136, 18057, 60410, 30779, 3431, 37810, 8204, 46405, 14487, 21982, 57877, 32578, 36272, 6910, 46908, 50274, 21207, 61188, 31819, 35462, 10226, 46136, 24533, 12954, 34119, 6172, 60144, 32182, 53362, 41788, 13727, 34902, 6920, 60881, 16546, 54115, 42559, 14570, 35668, 7709, 10283, 17764, 62137, 28642, 40206, 2632, 42892, 54466, 16992, 65443, 27894, 39471, 14172, 42141, 53697, 20244, 64682, 27107, 14319, 23216, 60796, 28717, 33485, 5518, 47178, 51982, 23979, 57443, 29500, 34289, 10381, 47960, 52742, 20687};
            n = -3905817942367037045L;
        }

        private static final /* synthetic */ b[] e() {
            int i2 = m;
            b[] bVarArr = {c, e, d, b, f, g, i, a};
            k = (i2 + 39) % 128;
            return bVarArr;
        }

        static void init$0() {
            $$a = new byte[]{59, 78, 0, -43};
            $$b = 12;
        }

        /* JADX WARN: Code duplicated, block: B:35:0x0182  */
        /* JADX WARN: Code duplicated, block: B:36:0x0183  */
        private static void p(int i2, char c2, int i3, Object[] objArr) throws Throwable {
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
                $11 = ($10 + 101) % 128;
                try {
                    Object[] objArr2 = {Integer.valueOf(h[i3 + i5])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-862709795);
                    Class cls = Integer.TYPE;
                    if (objE == null) {
                        int edgeSlop = (ViewConfiguration.getEdgeSlop() >> 16) + 1217;
                        int scrollBarFadeDuration = 19 - (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                        j2 = 0;
                        char cLastIndexOf = (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 1);
                        byte b2 = $$a[2];
                        i4 = -171558535;
                        byte b3 = b2;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(edgeSlop, scrollBarFadeDuration, cLastIndexOf, 1794125508, false, $$c(b2, b3, (byte) (b3 + 1)), new Class[]{cls});
                    } else {
                        j2 = 0;
                        i4 = -171558535;
                    }
                    Long l2 = (Long) ((Method) objE).invoke(null, objArr2);
                    l2.longValue();
                    Object[] objArr3 = {l2, Long.valueOf(i5), Long.valueOf(n), Integer.valueOf(c2)};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1318219869);
                    if (objE2 == null) {
                        int gidForName = 2098 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING);
                        int windowTouchSlop = (ViewConfiguration.getWindowTouchSlop() >> 8) + 19;
                        char cAxisFromString = (char) (MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 60987);
                        byte b4 = $$a[2];
                        byte b5 = b4;
                        String str$$c = $$c(b4, b5, b5);
                        Class cls2 = Long.TYPE;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(gidForName, windowTouchSlop, cAxisFromString, -386512572, false, str$$c, new Class[]{cls2, cls2, cls2, cls});
                    }
                    jArr[i5] = ((Long) ((Method) objE2).invoke(null, objArr3)).longValue();
                    Object[] objArr4 = {oVar, oVar};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(i4);
                    if (objE3 == null) {
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(2386 - ExpandableListView.getPackedPositionType(j2), 17 - Color.alpha(0), (char) (View.MeasureSpec.makeMeasureSpec(0, 0) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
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
            while (true) {
                int i10 = oVar.a;
                if (i10 >= i2) {
                    objArr[0] = new String(cArr);
                    return;
                }
                cArr[i10] = (char) jArr[i10];
                Object[] objArr5 = {oVar, oVar};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
                if (objE4 == null) {
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 2385, (ViewConfiguration.getScrollBarSize() >> 8) + 17, (char) (4679 - (ViewConfiguration.getTapTimeout() >> 16)), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
                $10 = ($11 + 77) % 128;
            }
        }

        public static b valueOf(String str) {
            k = (m + 61) % 128;
            b bVar = (b) Enum.valueOf(b.class, str);
            m = (k + 5) % 128;
            return bVar;
        }

        public static b[] values() {
            int i2 = m + 5;
            k = i2 % 128;
            if (i2 % 2 != 0) {
                return (b[]) j.clone();
            }
            int i3 = 34 / 0;
            return (b[]) j.clone();
        }
    }

    private static String $$c(short s, short s2, short s3) {
        byte[] bArr = $$a;
        int i = 4 - (s2 * 4);
        int i2 = s3 * 2;
        int i3 = s + 107;
        byte[] bArr2 = new byte[1 - i2];
        int i4 = 0 - i2;
        int i5 = -1;
        if (bArr == null) {
            i3 = i4 + i;
            i++;
            bArr = bArr;
            i5 = -1;
        }
        while (true) {
            int i10 = i5 + 1;
            bArr2[i10] = (byte) i3;
            if (i10 == i4) {
                return new String(bArr2, 0);
            }
            i3 += bArr[i];
            i++;
            bArr = bArr;
            i5 = i10;
        }
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        c = -3518601102422406461L;
    }

    public /* synthetic */ m(b bVar) {
        this(bVar, null);
    }

    private static void f(String str, int i, Object[] objArr) throws Throwable {
        char[] charArray;
        if (str != null) {
            $10 = ($11 + 55) % 128;
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        com.e.b.q qVar = new com.e.b.q();
        char[] cArrA = com.e.b.q.a(c ^ (-8505602535158831873L), charArray, i);
        qVar.b = 4;
        $10 = ($11 + 5) % 128;
        while (true) {
            int i2 = qVar.b;
            if (i2 >= cArrA.length) {
                objArr[0] = new String(cArrA, 4, cArrA.length - 4);
                return;
            }
            int i3 = i2 - 4;
            qVar.e = i3;
            try {
                Object[] objArr2 = {Long.valueOf(cArrA[i2] ^ cArrA[i2 % 4]), Long.valueOf(i3), Long.valueOf(c)};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-783806121);
                if (objE == null) {
                    int modifierMetaStateMask = ((byte) KeyEvent.getModifierMetaStateMask()) + 1983;
                    int i4 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 19;
                    char cIndexOf = (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 1);
                    byte b2 = (byte) 1;
                    byte b3 = (byte) (b2 - 1);
                    String str$$c = $$c(b2, b3, b3);
                    Class cls = Long.TYPE;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(modifierMetaStateMask, i4, cIndexOf, 1999382606, false, str$$c, new Class[]{cls, cls, cls});
                }
                cArrA[i2] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {qVar, qVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-113631497);
                if (objE2 == null) {
                    byte b4 = (byte) 0;
                    byte b5 = b4;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(ExpandableListView.getPackedPositionType(0L) + 2079, ((Process.getThreadPriority(0) + 20) >> 6) + 20, (char) (56878 - (ViewConfiguration.getScrollBarSize() >> 8)), 1600006126, false, $$c(b4, b5, b5), new Class[]{Object.class, Object.class});
                }
                ((Method) objE2).invoke(null, objArr3);
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        }
    }

    static void init$0() {
        $$a = new byte[]{99, 85, 114, 58};
        $$b = 202;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public m(@NotNull b bVar, @Nullable String str) throws Throwable {
        Pair[] pairArr;
        Intrinsics.checkNotNullParameter(bVar, ResidentOffersDataFactory.EMPTY_STRING);
        z.b bVar2 = z.b.m;
        if (str == null) {
            Object[] objArr = new Object[1];
            f("銊\udaee鋏璠ꄖ懝ﴜ欆⨈", (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), objArr);
            Object[] objArr2 = new Object[1];
            f("ꗌ偘ꖟ︰\ue798\uf2cd뮡\uf82bᵨ㜡꺙㯐푼瀌疸蓬轙", (-1) - ((byte) KeyEvent.getModifierMetaStateMask()), objArr2);
            pairArr = new Pair[]{TuplesKt.to(((String) objArr[0]).intern(), bVar.name()), TuplesKt.to(((String) objArr2[0]).intern(), Boolean.FALSE)};
        } else {
            Object[] objArr3 = new Object[1];
            f("銊\udaee鋏璠ꄖ懝ﴜ欆⨈", TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 1, objArr3);
            Object[] objArr4 = new Object[1];
            f("ꗌ偘ꖟ︰\ue798\uf2cd뮡\uf82bᵨ㜡꺙㯐푼瀌疸蓬轙", (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), objArr4);
            Object[] objArr5 = new Object[1];
            f("亚糀仓튒審\ue780ߧ\ued5d\uf61eᮍዻ⺐㼕岲즟醪搥ꖨ胊", (-1) - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), objArr5);
            pairArr = new Pair[]{TuplesKt.to(((String) objArr3[0]).intern(), bVar.name()), TuplesKt.to(((String) objArr4[0]).intern(), Boolean.FALSE), TuplesKt.to(((String) objArr5[0]).intern(), str)};
        }
        super(bVar2, (Pair[]) Arrays.copyOf(pairArr, pairArr.length));
    }
}
