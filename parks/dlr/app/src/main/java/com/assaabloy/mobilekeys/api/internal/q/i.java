package com.assaabloy.mobilekeys.api.internal.q;

import android.content.Context;
import android.content.SharedPreferences;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class i implements com.assaabloy.mobilekeys.api.internal.q.e.d {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static final int c;
    private static long e;
    private static int g;
    private static int h;
    private static int i;
    private static int j;

    @NotNull
    private final SharedPreferences a;

    @NotNull
    private final Context b;

    @NotNull
    private final Log4KeysLogger d;

    public static final class a {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$d = 0;
        private static int $10;
        private static int $11;
        private static char a;
        private static int c;
        private static int d;
        private static char[] e;

        /* JADX WARN: Code duplicated, block: B:10:0x0022  */
        /* JADX WARN: Code duplicated, block: B:8:0x001c  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0024). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0022
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$e(int r6, byte r7, short r8) {
            /*
                int r7 = r7 * 2
                int r7 = 1 - r7
                byte[] r0 = com.assaabloy.mobilekeys.api.internal.q.i.a.$$c
                int r6 = r6 + 69
                int r8 = r8 * 2
                int r8 = 4 - r8
                byte[] r1 = new byte[r7]
                r2 = 0
                if (r0 != 0) goto L14
                r3 = r7
                r5 = r2
                goto L24
            L14:
                r3 = r2
            L15:
                byte r4 = (byte) r6
                int r5 = r3 + 1
                r1[r3] = r4
                if (r5 != r7) goto L22
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L22:
                r3 = r0[r8]
            L24:
                int r3 = -r3
                int r6 = r6 + r3
                int r8 = r8 + 1
                r3 = r5
                goto L15
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.q.i.a.$$e(int, byte, short):java.lang.String");
        }

        static {
            init$1();
            $10 = 0;
            $11 = 1;
            init$0();
            d = 0;
            c = 1;
            e = new char[]{62961, 62974, 62968, 62908, 62955, 62990, 62950, 62972, 62965, 62975, 62951, 62962, 62988, 62882, 62910, 62977, 62945, 62964, 62985, 62966, 62973, 62947, 62970, 62963, 62909, 62986, 62991, 62930, 62938, 62960, 62987, 62984, 62928, 62944, 62967, 62989};
            a = (char) 49167;
        }

        private a() {
        }

        /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
            java.util.NoSuchElementException
            	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
            	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
            	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
            	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
            	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
            */
        public static java.lang.Object[] b(android.content.Context r34, int r35, int r36, int r37) {
            /*
                Method dump skipped, instruction units count: 1415
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.q.i.a.b(android.content.Context, int, int, int):java.lang.Object[]");
        }

        private static void f(byte b, int i, String str, Object[] objArr) throws Throwable {
            int i2;
            char[] charArray = str != null ? str.toCharArray() : str;
            com.e.b.f fVar = new com.e.b.f();
            char[] cArr = e;
            Class cls = Integer.TYPE;
            int i3 = -725354824;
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
                            int iNormalizeMetaState = 2118 - KeyEvent.normalizeMetaState(i5);
                            int iIndexOf = 20 - TextUtils.indexOf("", "");
                            char cIndexOf = (char) (15338 - TextUtils.indexOf("", "", i5, i5));
                            byte b2 = (byte) ($$d & 1);
                            byte b3 = (byte) (b2 - 1);
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(iNormalizeMetaState, iIndexOf, cIndexOf, 1923600289, false, $$e(b2, b3, b3), new Class[]{cls});
                        }
                        cArr2[i10] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                        i10++;
                        i3 = i3;
                        i4 = i4;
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
            int i12 = i4;
            Object[] objArr3 = {Integer.valueOf(a)};
            Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i11);
            if (objE2 == null) {
                int edgeSlop = (ViewConfiguration.getEdgeSlop() >> 16) + 2118;
                int i13 = 21 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1));
                char c2 = (char) (15339 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)));
                byte b4 = (byte) ($$d & 1);
                byte b5 = (byte) (b4 - 1);
                objE2 = com.assaabloy.mobilekeys.api.internal.e.a(edgeSlop, i13, c2, 1923600289, false, $$e(b4, b5, b5), new Class[]{cls});
            }
            char cCharValue = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
            char[] cArr3 = new char[i];
            if (i % 2 != 0) {
                i2 = i - 1;
                cArr3[i2] = (char) (charArray[i2] - b);
                $10 = ($11 + 55) % 128;
            } else {
                i2 = i;
            }
            if (i2 > i12) {
                int i14 = 0;
                while (true) {
                    fVar.a = i14;
                    int i15 = fVar.a;
                    if (i15 >= i2) {
                        break;
                    }
                    char c3 = charArray[i15];
                    fVar.c = c3;
                    char c4 = charArray[i15 + 1];
                    fVar.d = c4;
                    if (c3 == c4) {
                        $10 = ($11 + 17) % 128;
                        cArr3[i15] = (char) (c3 - b);
                        cArr3[i15 + 1] = (char) (c4 - b);
                    } else {
                        Object[] objArr4 = {fVar, fVar, Integer.valueOf(cCharValue), fVar, fVar, Integer.valueOf(cCharValue), fVar, fVar, Integer.valueOf(cCharValue), fVar, fVar, Integer.valueOf(cCharValue), fVar};
                        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1841057700);
                        if (objE3 == null) {
                            int iResolveSize = View.resolveSize(0, 0) + 2386;
                            int i16 = (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 16;
                            char mirror = (char) (4727 - AndroidCharacter.getMirror('0'));
                            Class cls2 = Integer.TYPE;
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(iResolveSize, i16, mirror, -875006275, false, "H", new Class[]{Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class});
                        }
                        int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                        int i17 = fVar.j;
                        if (iIntValue == i17) {
                            Object[] objArr5 = {fVar, fVar, Integer.valueOf(cCharValue), Integer.valueOf(cCharValue), fVar, fVar, Integer.valueOf(cCharValue), Integer.valueOf(cCharValue), fVar, Integer.valueOf(cCharValue), fVar};
                            Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(484423241);
                            if (objE4 == null) {
                                int iResolveSizeAndState = 1199 - View.resolveSizeAndState(0, 0, 0);
                                int iLastIndexOf = 17 - TextUtils.lastIndexOf("", '0', 0);
                                char scrollBarSize = (char) (ViewConfiguration.getScrollBarSize() >> 8);
                                byte b10 = (byte) 0;
                                byte b11 = b10;
                                String str$$e = $$e(b10, b11, b11);
                                Class cls3 = Integer.TYPE;
                                objE4 = com.assaabloy.mobilekeys.api.internal.e.a(iResolveSizeAndState, iLastIndexOf, scrollBarSize, -1162113200, false, str$$e, new Class[]{Object.class, Object.class, cls3, cls3, Object.class, Object.class, cls3, cls3, Object.class, cls3, Object.class});
                            }
                            int iIntValue2 = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                            int i18 = (fVar.e * cCharValue) + fVar.j;
                            int i19 = fVar.a;
                            cArr3[i19] = cArr[iIntValue2];
                            cArr3[i19 + 1] = cArr[i18];
                        } else {
                            int i20 = fVar.b;
                            int i21 = fVar.e;
                            if (i20 == i21) {
                                $10 = ($11 + 117) % 128;
                                int i22 = ((fVar.h + cCharValue) - 1) % cCharValue;
                                fVar.h = i22;
                                int i23 = ((i17 + cCharValue) - 1) % cCharValue;
                                fVar.j = i23;
                                int i24 = (i21 * cCharValue) + i23;
                                int i25 = fVar.a;
                                cArr3[i25] = cArr[(i20 * cCharValue) + i22];
                                cArr3[i25 + 1] = cArr[i24];
                            } else {
                                int i26 = (i20 * cCharValue) + i17;
                                int i27 = (i21 * cCharValue) + fVar.h;
                                int i28 = fVar.a;
                                cArr3[i28] = cArr[i26];
                                cArr3[i28 + 1] = cArr[i27];
                            }
                            i14 = fVar.a + 2;
                        }
                    }
                    i14 = fVar.a + 2;
                }
            }
            for (int i29 = 0; i29 < i; i29++) {
                cArr3[i29] = (char) (cArr3[i29] ^ 13722);
            }
            objArr[0] = new String(cArr3);
        }

        private static void g(byte b, int i, short s, Object[] objArr) {
            int i2 = 3 - (s * 3);
            byte[] bArr = $$a;
            int i3 = 100 - i;
            int i4 = b * 3;
            byte[] bArr2 = new byte[i4 + 1];
            int i5 = -1;
            if (bArr == null) {
                i3 = i4 + i3;
            }
            while (true) {
                i5++;
                bArr2[i5] = (byte) i3;
                if (i5 == i4) {
                    objArr[0] = new String(bArr2, 0);
                    return;
                } else {
                    i2++;
                    i3 += bArr[i2];
                }
            }
        }

        static void init$0() {
            $$a = new byte[]{53, 95, -118, -67};
            $$b = 218;
        }

        static void init$1() {
            $$c = new byte[]{70, -21, -62, -77};
            $$d = 207;
        }

        public /* synthetic */ a(byte b) {
            this();
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(short r6, byte r7, byte r8) {
        /*
            int r7 = r7 * 2
            int r0 = r7 + 1
            int r6 = r6 * 3
            int r6 = 3 - r6
            int r8 = 108 - r8
            byte[] r1 = com.assaabloy.mobilekeys.api.internal.q.i.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L15
            r3 = r1
            r4 = r2
            r1 = r7
            goto L2c
        L15:
            r3 = r2
        L16:
            int r6 = r6 + 1
            byte r4 = (byte) r8
            r0[r3] = r4
            if (r3 != r7) goto L23
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L23:
            int r3 = r3 + 1
            r4 = r1[r6]
            r5 = r1
            r1 = r8
            r8 = r4
            r4 = r3
            r3 = r5
        L2c:
            int r8 = -r8
            int r8 = r8 + r1
            r1 = r3
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.q.i.$$c(short, byte, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        g = 0;
        i = 1;
        j = 0;
        h = 1;
        c();
        KeyEvent.getModifierMetaStateMask();
        AudioTrack.getMaxVolume();
        KeyEvent.getMaxKeyCode();
        new a((byte) 0);
        c = 32767;
        int i2 = i + 29;
        g = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    public i(@NotNull Context context) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "");
        this.b = context;
        try {
            Object[] objArr = {i.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            this.d = (Log4KeysLogger) ((Method) (objE == null ? com.assaabloy.mobilekeys.api.internal.e.a(KeyEvent.getDeadChar(0, 0) + 704, 42 - ExpandableListView.getPackedPositionGroup(0L), (char) (4771 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))), -1006623861, false, "b", new Class[]{Class.class}) : objE)).invoke(null, objArr);
            Object[] objArr2 = new Object[1];
            f("檺붣櫉㳥\udf47秊茡ꓴ\ue0bb內珂", View.resolveSizeAndState(0, 0, 0) + 1, objArr2);
            SharedPreferences sharedPreferences = context.getSharedPreferences(((String) objArr2[0]).intern(), 0);
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "");
            this.a = sharedPreferences;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    @NotNull
    private b a() {
        v vVar = new v(new com.assaabloy.mobilekeys.api.internal.q.a(this.b));
        j = (h + 27) % 128;
        return vVar;
    }

    static void c() {
        e = 421566880659490420L;
    }

    private static void f(String str, int i2, Object[] objArr) throws Throwable {
        $10 = ($11 + 73) % 128;
        char[] charArray = str != null ? str.toCharArray() : str;
        com.e.b.q qVar = new com.e.b.q();
        char[] cArrA = com.e.b.q.a(e ^ (-8505602535158831873L), charArray, i2);
        qVar.b = 4;
        while (true) {
            int i3 = qVar.b;
            if (i3 >= cArrA.length) {
                objArr[0] = new String(cArrA, 4, cArrA.length - 4);
                return;
            }
            $10 = ($11 + 71) % 128;
            int i4 = i3 - 4;
            qVar.e = i4;
            try {
                Object[] objArr2 = {Long.valueOf(cArrA[i3] ^ cArrA[i3 % 4]), Long.valueOf(i4), Long.valueOf(e)};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-783806121);
                if (objE == null) {
                    int i5 = 1981 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1));
                    int capsMode = 19 - TextUtils.getCapsMode("", 0, 0);
                    char mode = (char) View.MeasureSpec.getMode(0);
                    byte b = (byte) 0;
                    byte b2 = b;
                    String str$$c = $$c(b, b2, b2);
                    Class cls = Long.TYPE;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(i5, capsMode, mode, 1999382606, false, str$$c, new Class[]{cls, cls, cls});
                }
                cArrA[i3] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {qVar, qVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-113631497);
                if (objE2 == null) {
                    byte b3 = (byte) 0;
                    byte b4 = b3;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.getCapsMode("", 0, 0) + 2079, 20 - (Process.myPid() >> 22), (char) (56877 - TextUtils.indexOf((CharSequence) "", '0', 0)), 1600006126, false, $$c(b3, b4, (byte) (b4 + 1)), new Class[]{Object.class, Object.class});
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
        $$a = new byte[]{42, 38, 105, -54};
        $$b = 192;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0066, code lost:
    
        if (r1.getString(((java.lang.String) r9[0]).intern(), null) == null) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0068, code lost:
    
        r1 = a();
        r5 = r17.a;
        r9 = new java.lang.Object[1];
        f("븵좌빓⾇ꩮ\ueafd\udafcﴸ㑪⑂悶䲁ꨈ븂", (android.os.SystemClock.currentThreadTimeMillis() > (-1) ? 1 : (android.os.SystemClock.currentThreadTimeMillis() == (-1) ? 0 : -1)), r9);
        r10 = r5.getString(((java.lang.String) r9[0]).intern(), null);
        r5 = r17.a;
        r9 = new java.lang.Object[1];
        f("啇뮺唡쀲\ud958Ո\u0b29Ⳮ\udf18坴較鵔䅺촴ᤒ\u177b쮭뫖ꏍ", 1 - android.widget.ExpandableListView.getPackedPositionGroup(0), r9);
        r12 = r5.getString(((java.lang.String) r9[0]).intern(), null);
        r11 = com.assaabloy.mobilekeys.api.internal.q.e.c.a;
        r8 = r1.d(new com.assaabloy.mobilekeys.api.internal.q.e(r10, r11, r12, r11, null));
        r9 = r8.length;
        r10 = com.assaabloy.mobilekeys.api.internal.q.i.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x00b6, code lost:
    
        if (r9 >= r10) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x00b8, code lost:
    
        r9 = r17.d;
        r12 = new java.lang.Object[1];
        f("葁䘉萌\ue9b5⓫Ⳅ診귩ฌ\uaacaꚞ\u1c4a遾ナゴ陼᪡䜦詉殥겝쵗Ѐﷁ㛮匚鸢矹륩\ud9e9\uebc2줺䌐澖斄䍁픁\uf596ﾬ퓈徣硻䥠껤\ue18a踣쌁⃕殅ᐝ崲", 1 - (android.os.Process.myTid() >> 22), r12);
        r9.warn(((java.lang.String) r12[0]).intern(), java.lang.Integer.valueOf(r8.length), java.lang.Integer.valueOf(r10));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, "");
        r8 = java.util.Arrays.copyOf(r8, r10);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, "");
        r1 = r1.d(r8, null);
        r0 = r17.a.edit();
        r7 = new java.lang.Object[1];
        f("븵좌빓⾇ꩮ\ueafd\udafcﴸ㑪⑂悶䲁ꨈ븂", (android.os.Process.getElapsedCpuTime() > 0 ? 1 : (android.os.Process.getElapsedCpuTime() == 0 ? 0 : -1)), r7);
        r0.putString(((java.lang.String) r7[0]).intern(), (java.lang.String) com.assaabloy.mobilekeys.api.internal.q.e.b(1436003024, new java.lang.Object[]{r1}, (int) android.os.Process.getElapsedCpuTime(), (int) android.os.Process.getStartUptimeMillis(), java.lang.Thread.currentThread().getPriority(), new java.util.Random().nextInt(), -1436003023));
        r4 = new java.lang.Object[1];
        f("啇뮺唡쀲\ud958Ո\u0b29Ⳮ\udf18坴較鵔䅺촴ᤒ\u177b쮭뫖ꏍ", 1 - android.view.View.resolveSizeAndState(0, 0, 0), r4);
        r0.putString(((java.lang.String) r4[0]).intern(), (java.lang.String) com.assaabloy.mobilekeys.api.internal.q.e.b(1860699291, new java.lang.Object[]{r1}, (int) java.lang.Thread.currentThread().getId(), (int) java.lang.Runtime.getRuntime().freeMemory(), (int) java.lang.Thread.currentThread().getId(), new java.util.Random().nextInt(), -1860699287));
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0181, code lost:
    
        if (r0.commit() == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0185, code lost:
    
        return com.assaabloy.mobilekeys.api.internal.q.e.d.EnumC0104d.d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0188, code lost:
    
        return com.assaabloy.mobilekeys.api.internal.q.e.d.EnumC0104d.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x018b, code lost:
    
        return com.assaabloy.mobilekeys.api.internal.q.e.d.EnumC0104d.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x004a, code lost:
    
        if (r1.getString(((java.lang.String) r8[0]).intern(), null) == null) goto L11;
     */
    @Override // com.assaabloy.mobilekeys.api.internal.q.e.d
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final com.assaabloy.mobilekeys.api.internal.q.e.d.EnumC0104d b() throws Throwable {
        SharedPreferences sharedPreferences = this.a;
        Object[] objArr = new Object[1];
        f("븵좌빓⾇ꩮ\ueafd\udafcﴸ㑪⑂悶䲁ꨈ븂", 1 - TextUtils.getTrimmedLength(""), objArr);
        if (sharedPreferences.getString(((String) objArr[0]).intern(), null) != null) {
            int i2 = h + 39;
            j = i2 % 128;
            if (i2 % 2 != 0) {
                SharedPreferences sharedPreferences2 = this.a;
                View.combineMeasuredStates(0, 0);
                Object[] objArr2 = new Object[1];
                f("ᩋᓉᨪኣ瘧ퟆ䯗氽适\uf807嶠\udd9c\u0e7a手쮾", 0, objArr2);
            } else {
                SharedPreferences sharedPreferences3 = this.a;
                Object[] objArr3 = new Object[1];
                f("ᩋᓉᨪኣ瘧ퟆ䯗氽适\uf807嶠\udd9c\u0e7a手쮾", 1 - View.combineMeasuredStates(0, 0), objArr3);
            }
        }
        com.assaabloy.mobilekeys.api.internal.q.e.d.EnumC0104d enumC0104d = com.assaabloy.mobilekeys.api.internal.q.e.d.EnumC0104d.c;
        j = (h + 33) % 128;
        return enumC0104d;
    }
}
