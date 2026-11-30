package com.assaabloy.mobilekeys.common.c.c;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.k;
import com.e.b.q;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ue.a;

/* JADX INFO: loaded from: classes13.dex */
public final class e implements a {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static char f;
    private static char g;
    private static char h;

    @NotNull
    private static final byte[] i;
    private static char j;
    private static int k;
    private static int l;
    private static int m;
    private static int o;

    @NotNull
    private final Function0<Unit> a;

    @NotNull
    private final Log4KeysLogger b;

    @NotNull
    private final LinkedBlockingDeque<byte[]> c;

    @NotNull
    private final Function1<byte[], Unit> d;
    private boolean e;

    public static final class c {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static char a;
        private static char b;
        private static char c;
        private static long d;
        private static char e;

        /* JADX WARN: Code duplicated, block: B:10:0x0025  */
        /* JADX WARN: Code duplicated, block: B:8:0x001f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002b). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(short r6, byte r7, int r8) {
            /*
                int r7 = 114 - r7
                int r8 = r8 * 2
                int r8 = 3 - r8
                int r6 = r6 * 2
                int r0 = r6 + 1
                byte[] r1 = com.assaabloy.mobilekeys.common.c.c.e.c.$$a
                byte[] r0 = new byte[r0]
                r2 = 0
                if (r1 != 0) goto L15
                r3 = r1
                r4 = r2
                r1 = r8
                goto L2b
            L15:
                r3 = r2
            L16:
                int r8 = r8 + 1
                byte r4 = (byte) r7
                r0[r3] = r4
                int r4 = r3 + 1
                if (r3 != r6) goto L25
                java.lang.String r6 = new java.lang.String
                r6.<init>(r0, r2)
                return r6
            L25:
                r3 = r1[r8]
                r5 = r1
                r1 = r8
                r8 = r3
                r3 = r5
            L2b:
                int r8 = -r8
                int r7 = r7 + r8
                r8 = r1
                r1 = r3
                r3 = r4
                goto L16
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.common.c.c.e.c.$$c(short, byte, int):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            a = (char) 16478;
            b = (char) 41168;
            c = (char) 50909;
            e = (char) 4340;
            d = 43653371459029437L;
        }

        private c() {
        }

        public static Object[] c(Context context, int i, int i2) {
            char c2;
            int i3;
            int i4 = 4;
            Object obj = null;
            int i5 = 0;
            if (context == null) {
                Object[] objArr = {new int[]{i}, new int[]{i}, null, new int[]{i ^ (i << 5)}};
                int i10 = i2 + (((~((-834449920) | i)) | 1876314) * (-566)) + 1789707168 + ((~(i | (-832573606))) * 566);
                int i11 = i10 ^ (i10 << 13);
                int i12 = i11 ^ (i11 >>> 17);
                return objArr;
            }
            try {
                Object[] objArr2 = new Object[1];
                f("ࡼ옆⫭汵ﾙ떀踷㷨꓄喒忭쎡ꁔ齵彽串\udc4c嬇貥\ue355껤肨恚⟳衳\u0ef7힖䀡\ue89a榭忭쎡際쑱瑪\ue411寷裮", 38 - View.MeasureSpec.getMode(0), objArr2);
                Object[] objArr3 = (Object[]) Array.newInstance(Class.forName(((String) objArr2[0]).intern()), 2);
                c2 = 3;
                try {
                    Object[] objArr4 = new Object[1];
                    f("ᝏ䍿없൝墎ퟁ帤珺戊⤬ꭠ\uf541੬ḩ\uf319ꚥὴ\ue872없൝墎ퟁ帤珺戊⤬뫂히褩괔嗊弩", 30 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), objArr4);
                    try {
                        Object[] objArr5 = {((String) objArr4[0]).intern()};
                        Object[] objArr6 = new Object[1];
                        f("ࡼ옆⫭汵ﾙ떀踷㷨꓄喒忭쎡ꁔ齵彽串\udc4c嬇貥\ue355껤肨恚⟳衳\u0ef7힖䀡\ue89a榭忭쎡際쑱瑪\ue411寷裮", (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 37, objArr6);
                        objArr3[0] = Class.forName(((String) objArr6[0]).intern()).getDeclaredConstructor(String.class).newInstance(objArr5);
                        Object[] objArr7 = new Object[1];
                        g("额飞魙꼤䪲\uf626痵ധⶹ륜ₕ똽\uf2e3䱯\uebc2\ufb0b蟬ᝧ嚔Ⱟ䳳\uda06ǁ儺ᇑ流쳧騵ꛉ》럔켡毇ﭖ拿", View.getDefaultSize(0, 0), objArr7);
                        try {
                            Object[] objArr8 = {((String) objArr7[0]).intern()};
                            Object[] objArr9 = new Object[1];
                            f("ࡼ옆⫭汵ﾙ떀踷㷨꓄喒忭쎡ꁔ齵彽串\udc4c嬇貥\ue355껤肨恚⟳衳\u0ef7힖䀡\ue89a榭忭쎡際쑱瑪\ue411寷裮", 38 - View.MeasureSpec.getMode(0), objArr9);
                            objArr3[1] = Class.forName(((String) objArr9[0]).intern()).getDeclaredConstructor(String.class).newInstance(objArr8);
                            try {
                                Object[] objArr10 = new Object[1];
                                f("䕚雗靟\ue5f6ڴ\uede4\ue0b8ଞ镞咯挥搜笳\udb96铑䩞ᇶ컔挥搜䯻⧇ꀱ꩒", 23 - Color.blue(0), objArr10);
                                Class<?> cls = Class.forName(((String) objArr10[0]).intern());
                                Object[] objArr11 = new Object[1];
                                g("\ue21f\ue278ꦁ吅詄쒦軵췒坶讨\udbe2盫表纶ნ㯳ﵩ►귾\uecff㙍", Color.red(0), objArr11);
                                Object objInvoke = cls.getMethod(((String) objArr11[0]).intern(), null).invoke(context, null);
                                try {
                                    Object[] objArr12 = new Object[1];
                                    f("䕚雗靟\ue5f6ڴ\uede4\ue0b8ଞ镞咯挥搜笳\udb96铑䩞ᇶ컔挥搜䯻⧇ꀱ꩒", (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 22, objArr12);
                                    Class<?> cls2 = Class.forName(((String) objArr12[0]).intern());
                                    Object[] objArr13 = new Object[1];
                                    g("\uf5d6\uf5b1駵ǀ度\uf4d2\udb30ᤰ䂿믜踧ꈉ龡仂䔚\uef11\ueaa3ᗊ", ViewConfiguration.getScrollBarFadeDuration() >> 16, objArr13);
                                    try {
                                        Object[] objArr14 = {cls2.getMethod(((String) objArr13[0]).intern(), null).invoke(context, null), 64};
                                        Object[] objArr15 = new Object[1];
                                        g("뚛뛺俢ܥ珢⋎\uddc5㑖ϼ淁裍輂\udce8食䏟쉀ꧦ쏖ﻍᔒ拋\u0eedꦯ桔㿒맫擢ꍭ裌\ue4f5\u1fdc\uf675䗍⿹쫾䥹ẩ", (Process.getThreadPriority(0) + 20) >> 6, objArr15);
                                        Class<?> cls3 = Class.forName(((String) objArr15[0]).intern());
                                        Object[] objArr16 = new Object[1];
                                        f("涳嬜璡펻ḋ⢺촯惝涳嬜杘\u0ad3耏汄", 14 - (ViewConfiguration.getDoubleTapTimeout() >> 16), objArr16);
                                        Object objInvoke2 = cls3.getMethod(((String) objArr16[0]).intern(), String.class, Integer.TYPE).invoke(objInvoke, objArr14);
                                        Object[] objArr17 = new Object[1];
                                        f("䕚雗靟\ue5f6ڴ\uede4\ue0b8ଞ镞咯挥搜笳\udb96铑䩞챰緡㦭\ueb45ḋ⢺촯惝涳嬜杘\u0ad3耏汄", 30 - (ViewConfiguration.getTapTimeout() >> 16), objArr17);
                                        Class<?> cls4 = Class.forName(((String) objArr17[0]).intern());
                                        Object[] objArr18 = new Object[1];
                                        g("ցײ鏻鏂\ue46dﻐ䤡ꏅ냨뇅᰻ᣑ濴䓚", ViewConfiguration.getMinimumFlingVelocity() >> 16, objArr18);
                                        Object[] objArr19 = (Object[]) cls4.getField(((String) objArr18[0]).intern()).get(objInvoke2);
                                        int length = objArr19.length;
                                        int i13 = 0;
                                        while (i13 < length) {
                                            Object obj2 = objArr19[i13];
                                            Object[] objArr20 = new Object[1];
                                            f("䍿壝힖䀡ꮷ毓", TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i5, i5) + 6, objArr20);
                                            try {
                                                Object[] objArr21 = {((String) objArr20[i5]).intern()};
                                                Object[] objArr22 = new Object[1];
                                                f("ࡼ옆⫭汵픕덫敡\uf6e8뫡嗣炅ﴢ鿍舋步㲒ꓷ큉윱理ޱؗꞅ䟨喜㹧鉌᱖\uebc9\uddee㷈ꘗ堂ᐉ귮羗節뻞", View.MeasureSpec.getMode(i5) + 37, objArr22);
                                                Class<?> cls5 = Class.forName(((String) objArr22[i5]).intern());
                                                int i14 = i5;
                                                Object[] objArr23 = new Object[1];
                                                f("涳嬜\ue707䁠ᘶ䋊縏\ue021際쑱꺶ἓ", TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 11, objArr23);
                                                Object objInvoke3 = cls5.getMethod(((String) objArr23[i14]).intern(), String.class).invoke(obj, objArr21);
                                                try {
                                                    Object[] objArr24 = new Object[1];
                                                    f("䕚雗靟\ue5f6ڴ\uede4\ue0b8ଞ镞咯挥搜笳\udb96铑䩞챰緡ଣ軏腮鉢勺ꛦ䭤\ue2bf籎\uedf5", (Process.myTid() >> 22) + 28, objArr24);
                                                    Class<?> cls6 = Class.forName(((String) objArr24[i14]).intern());
                                                    Object[] objArr25 = new Object[1];
                                                    f("㽲䱶⬶䳵\uebc9\uddee霷뭯\uf5b0ๆ節뻞", (CdmaCellLocation.convertQuartSecToDecDegrees(i14) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(i14) == 0.0d ? 0 : -1)) + 11, objArr25);
                                                    try {
                                                        Object[] objArr26 = {new ByteArrayInputStream((byte[]) cls6.getMethod(((String) objArr25[i14]).intern(), null).invoke(obj2, null))};
                                                        Object[] objArr27 = new Object[1];
                                                        f("ࡼ옆⫭汵픕덫敡\uf6e8뫡嗣炅ﴢ鿍舋步㲒ꓷ큉윱理ޱؗꞅ䟨喜㹧鉌᱖\uebc9\uddee㷈ꘗ堂ᐉ귮羗節뻞", 36 - (ExpandableListView.getPackedPositionForChild(i14, i14) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(i14, i14) == 0L ? 0 : -1)), objArr27);
                                                        Class<?> cls7 = Class.forName(((String) objArr27[i14]).intern());
                                                        Object[] objArr28 = new Object[1];
                                                        f("涳嬜۞店\uf5b0ๆ\uebc9\uddeeΫ蹄ꓷ큉➏ꔎ㏒餕ቭ癦꺶ἓ", 18 - ImageFormat.getBitsPerPixel(i14), objArr28);
                                                        Object objInvoke4 = cls7.getMethod(((String) objArr28[i14]).intern(), InputStream.class).invoke(objInvoke3, objArr26);
                                                        for (int i15 = 0; i15 < 2; i15++) {
                                                            Object obj3 = objArr3[i15];
                                                            try {
                                                                Object[] objArr29 = new Object[1];
                                                                f("ࡼ옆⫭汵픕덫敡\uf6e8뫡嗣炅ﴢ鿍舋步㲒ꓷ큉衳\u0ef7힖䀡哾눒ޱؗꞅ䟨喜㹧鉌᱖\uebc9\uddee", 35 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), objArr29);
                                                                Class<?> cls8 = Class.forName(((String) objArr29[0]).intern());
                                                                Object[] objArr30 = new Object[1];
                                                                g("拜抻\uf231鮃Ӕ鼖䅳䍁힡퀙ᑥ\uf87fࢯ┗\udf4f딷練繛扏扸뚕댽㕄Ὓ\ueb84к\uf843", (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), objArr30);
                                                                if (obj3.equals(cls8.getMethod(((String) objArr30[0]).intern(), null).invoke(objInvoke4, null))) {
                                                                    Object[] objArr31 = {new int[]{i}, new int[]{i ^ 1}, null, new int[]{i ^ (i << 5)}};
                                                                    int i16 = ~i;
                                                                    int i17 = i2 + ((((~(i16 | 657956864)) | ((~((-69756581) | i16)) | 542372)) * (-397)) - 1074887004) + ((589285028 | i) * 397) + 16;
                                                                    int i18 = i17 ^ (i17 << 13);
                                                                    int i19 = i18 ^ (i18 >>> 17);
                                                                    return objArr31;
                                                                }
                                                            } catch (Throwable th2) {
                                                                Throwable cause = th2.getCause();
                                                                if (cause != null) {
                                                                    throw cause;
                                                                }
                                                                throw th2;
                                                            }
                                                        }
                                                        i13++;
                                                        i4 = 4;
                                                        obj = null;
                                                        i5 = 0;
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
                                        i3 = i4;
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
                    i3 = 4;
                }
            } catch (Throwable unused2) {
                c2 = 3;
            }
            Object[] objArr32 = new Object[i3];
            objArr32[0] = new int[]{i};
            objArr32[1] = new int[]{i};
            objArr32[c2] = new int[1];
            objArr32[2] = null;
            int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
            int i20 = (~((-157562168) | startElapsedRealtime)) | 23073061;
            int i21 = ~startElapsedRealtime;
            int i22 = i2 + (-442664762) + ((i20 | (~(704640383 | i21))) * 886) + (((~(i21 | 157562167)) | 570151277) * (-1772)) + ((~(i21 | 570151277)) * 886);
            int i23 = i22 ^ (i22 << 13);
            int i24 = i23 ^ (i23 >>> 17);
            ((int[]) objArr32[c2])[0] = i24 ^ (i24 << 5);
            return objArr32;
        }

        private static void f(String str, int i, Object[] objArr) throws Throwable {
            char[] charArray;
            int i2 = 2;
            if (str != null) {
                int i3 = $10 + 45;
                $11 = i3 % 128;
                if (i3 % 2 == 0) {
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
            int i4 = 0;
            kVar.c = 0;
            char[] cArr3 = new char[2];
            $10 = ($11 + 121) % 128;
            while (true) {
                int i5 = kVar.c;
                if (i5 >= cArr.length) {
                    objArr[0] = new String(cArr2, 0, i);
                    return;
                }
                $11 = ($10 + 125) % 128;
                cArr3[i4] = cArr[i5];
                char c2 = 1;
                cArr3[1] = cArr[i5 + 1];
                int i10 = 58224;
                int i11 = i4;
                while (i11 < 16) {
                    $11 = ($10 + 41) % 128;
                    char c3 = cArr3[c2];
                    char c4 = cArr3[i4];
                    char c5 = c2;
                    int i12 = (c4 + i10) ^ ((c4 << 4) + ((char) (((long) c) ^ (-6802317001536085062L))));
                    int i13 = c4 >>> 5;
                    try {
                        Object[] objArr2 = new Object[4];
                        objArr2[3] = Integer.valueOf(e);
                        objArr2[i2] = Integer.valueOf(i13);
                        objArr2[c5] = Integer.valueOf(i12);
                        objArr2[i4] = Integer.valueOf(c3);
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                        Class cls = Integer.TYPE;
                        if (objE == null) {
                            byte b2 = (byte) i4;
                            byte b3 = b2;
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(2000 - ExpandableListView.getPackedPositionChild(0L), 19 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), (char) (36921 - (ViewConfiguration.getFadingEdgeLength() >> 16)), -1173732311, false, $$c(b2, b3, b3), new Class[]{cls, cls, cls, cls});
                        }
                        char cCharValue = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                        cArr3[c5] = cCharValue;
                        char c10 = cArr3[i4];
                        int i14 = (cCharValue + i10) ^ ((cCharValue << 4) + ((char) (((long) a) ^ (-6802317001536085062L))));
                        int i15 = cCharValue >>> 5;
                        Object[] objArr3 = new Object[4];
                        objArr3[3] = Integer.valueOf(b);
                        objArr3[i2] = Integer.valueOf(i15);
                        objArr3[c5] = Integer.valueOf(i14);
                        objArr3[i4] = Integer.valueOf(c10);
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                        if (objE2 == null) {
                            int scrollBarSize = (ViewConfiguration.getScrollBarSize() >> 8) + 2001;
                            int longPressTimeout = 19 - (ViewConfiguration.getLongPressTimeout() >> 16);
                            int i16 = i4;
                            char cIndexOf = (char) (36920 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i16, i16));
                            byte b4 = (byte) i16;
                            byte b5 = b4;
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(scrollBarSize, longPressTimeout, cIndexOf, -1173732311, false, $$c(b4, b5, b5), new Class[]{cls, cls, cls, cls});
                        }
                        cArr3[0] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                        i10 -= 40503;
                        i11++;
                        c2 = c5;
                        i2 = i2;
                        i4 = 0;
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                }
                int i17 = i2;
                char c11 = c2;
                int i18 = kVar.c;
                cArr2[i18] = cArr3[0];
                cArr2[i18 + 1] = cArr3[c11];
                i2 = i17;
                Object[] objArr4 = new Object[i2];
                objArr4[c11] = kVar;
                objArr4[0] = kVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-295223994);
                if (objE3 == null) {
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(873 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), 16 - Gravity.getAbsoluteGravity(0, 0), (char) (Gravity.getAbsoluteGravity(0, 0) + 52121), 1208157279, false, "t", new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
                i4 = 0;
            }
        }

        private static void g(String str, int i, Object[] objArr) throws Throwable {
            char[] charArray;
            int i2 = $11;
            int i3 = i2 + 89;
            $10 = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            if (str != null) {
                $10 = (i2 + 123) % 128;
                charArray = str.toCharArray();
            } else {
                charArray = str;
            }
            q qVar = new q();
            char[] cArrA = q.a(d ^ (-8505602535158831873L), charArray, i);
            qVar.b = 4;
            while (true) {
                int i4 = qVar.b;
                if (i4 >= cArrA.length) {
                    objArr[0] = new String(cArrA, 4, cArrA.length - 4);
                    return;
                }
                $11 = ($10 + 37) % 128;
                int i5 = i4 - 4;
                qVar.e = i5;
                try {
                    Object[] objArr2 = {Long.valueOf(cArrA[i4] ^ cArrA[i4 % 4]), Long.valueOf(i5), Long.valueOf(d)};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-783806121);
                    if (objE == null) {
                        int scrollDefaultDelay = (ViewConfiguration.getScrollDefaultDelay() >> 16) + 1982;
                        int maximumFlingVelocity = 19 - (ViewConfiguration.getMaximumFlingVelocity() >> 16);
                        char cIndexOf = (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                        byte b2 = (byte) 0;
                        String str$$c = $$c(b2, (byte) (b2 | 6), b2);
                        Class cls = Long.TYPE;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(scrollDefaultDelay, maximumFlingVelocity, cIndexOf, 1999382606, false, str$$c, new Class[]{cls, cls, cls});
                    }
                    cArrA[i4] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    Object[] objArr3 = {qVar, qVar};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-113631497);
                    if (objE2 == null) {
                        byte b3 = (byte) 0;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(2078 - ExpandableListView.getPackedPositionChild(0L), 20 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), (char) (56878 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING)), 1600006126, false, $$c(b3, (byte) (b3 | 7), b3), new Class[]{Object.class, Object.class});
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
            $$a = new byte[]{85, -66, 11, 93};
            $$b = 145;
        }

        public /* synthetic */ c(byte b2) {
            this();
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(byte r7, short r8, byte r9) {
        /*
            int r8 = r8 * 4
            int r8 = r8 + 1
            int r9 = r9 + 4
            byte[] r0 = com.assaabloy.mobilekeys.common.c.c.e.$$a
            int r7 = r7 * 3
            int r7 = r7 + 114
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r0
            r4 = r2
            r0 = r9
            goto L2b
        L15:
            r3 = r2
        L16:
            int r9 = r9 + 1
            int r4 = r3 + 1
            byte r5 = (byte) r7
            r1[r3] = r5
            if (r4 != r8) goto L25
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L25:
            r3 = r0[r9]
            r6 = r0
            r0 = r9
            r9 = r3
            r3 = r6
        L2b:
            int r7 = r7 + r9
            r9 = r0
            r0 = r3
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.common.c.c.e.$$c(byte, short, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        o = 0;
        k = 1;
        m = 0;
        l = 1;
        c();
        new c((byte) 0);
        i = new byte[0];
        int i2 = o + 79;
        k = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public e(@NotNull Function1<? super byte[], Unit> function1, @NotNull Function0<Unit> function0) throws Throwable {
        Intrinsics.checkNotNullParameter(function1, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(function0, ResidentOffersDataFactory.EMPTY_STRING);
        this.d = function1;
        this.a = function0;
        try {
            Object[] objArr = {e.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            this.b = (Log4KeysLogger) ((Method) (objE == null ? com.assaabloy.mobilekeys.api.internal.e.a(704 - (ViewConfiguration.getWindowTouchSlop() >> 8), 42 - Gravity.getAbsoluteGravity(0, 0), (char) (4770 - (ViewConfiguration.getFadingEdgeLength() >> 16)), -1006623861, false, "b", new Class[]{Class.class}) : objE)).invoke(null, objArr);
            this.c = new LinkedBlockingDeque<>();
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    static void init$0() {
        $$a = new byte[]{121, SeosApduFactory.INS_SELECT_ADF, -123, -2};
        $$b = 58;
    }

    private static void n(String str, int i2, Object[] objArr) throws Throwable {
        char[] charArray;
        int i3 = 2;
        if (str != null) {
            int i4 = $11 + 15;
            $10 = i4 % 128;
            if (i4 % 2 != 0) {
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
        int i5 = 0;
        kVar.c = 0;
        char[] cArr3 = new char[2];
        while (true) {
            int i10 = kVar.c;
            if (i10 >= cArr.length) {
                break;
            }
            cArr3[i5] = cArr[i10];
            char c2 = 1;
            cArr3[1] = cArr[i10 + 1];
            int i11 = 58224;
            int i12 = i5;
            while (i12 < 16) {
                char c3 = cArr3[c2];
                char c4 = cArr3[i5];
                char c5 = c2;
                int i13 = (c4 + i11) ^ ((c4 << 4) + ((char) (((long) h) ^ (-6802317001536085062L))));
                int i14 = c4 >>> 5;
                int i15 = i3;
                try {
                    Object[] objArr2 = new Object[4];
                    objArr2[3] = Integer.valueOf(j);
                    objArr2[i15] = Integer.valueOf(i14);
                    objArr2[c5] = Integer.valueOf(i13);
                    objArr2[i5] = Integer.valueOf(c3);
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                    Class cls = Integer.TYPE;
                    if (objE == null) {
                        byte b = (byte) i5;
                        byte b2 = b;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 2000, Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 20, (char) (36921 - (ViewConfiguration.getFadingEdgeLength() >> 16)), -1173732311, false, $$c(b, b2, (byte) (b2 - 1)), new Class[]{cls, cls, cls, cls});
                    }
                    char cCharValue = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    cArr3[c5] = cCharValue;
                    char c10 = cArr3[i5];
                    int i16 = (cCharValue + i11) ^ ((cCharValue << 4) + ((char) (((long) g) ^ (-6802317001536085062L))));
                    int i17 = cCharValue >>> 5;
                    Object[] objArr3 = new Object[4];
                    objArr3[3] = Integer.valueOf(f);
                    objArr3[i15] = Integer.valueOf(i17);
                    objArr3[c5] = Integer.valueOf(i16);
                    objArr3[i5] = Integer.valueOf(c10);
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                    if (objE2 == null) {
                        int i18 = i5;
                        byte b3 = (byte) i18;
                        byte b4 = b3;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(Color.alpha(i5) + 2001, TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i18) + 20, (char) ((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 36921), -1173732311, false, $$c(b3, b4, (byte) (b4 - 1)), new Class[]{cls, cls, cls, cls});
                    }
                    cArr3[0] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                    i11 -= 40503;
                    i12++;
                    c2 = c5;
                    i3 = i15;
                    i5 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            int i19 = i3;
            char c11 = c2;
            int i20 = kVar.c;
            cArr2[i20] = cArr3[0];
            cArr2[i20 + 1] = cArr3[c11];
            Object[] objArr4 = new Object[i19];
            objArr4[c11] = kVar;
            objArr4[0] = kVar;
            Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-295223994);
            if (objE3 == null) {
                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 874, 16 - (ViewConfiguration.getPressedStateDuration() >> 16), (char) (ExpandableListView.getPackedPositionGroup(0L) + 52121), 1208157279, false, "t", new Class[]{Object.class, Object.class});
            }
            ((Method) objE3).invoke(null, objArr4);
            i3 = 2;
            i5 = 0;
        }
        String str2 = new String(cArr2, 0, i2);
        int i21 = $10 + 35;
        $11 = i21 % 128;
        if (i21 % 2 != 0) {
            objArr[0] = str2;
        } else {
            int i22 = 34 / 0;
            objArr[0] = str2;
        }
    }

    public final void c(@NotNull byte[] bArr) {
        l = (m + 1) % 128;
        Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
        if (this.e) {
            return;
        }
        this.c.offer(bArr);
        l = (m + 93) % 128;
    }

    @Override // ue.a, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        m = (l + 99) % 128;
        this.e = true;
        this.c.offer(i);
        this.a.invoke();
        m = (l + 57) % 128;
    }

    @Override // ue.a
    @Nullable
    public final byte[] read(long j2) throws Throwable {
        byte[] bArrPoll;
        int i2 = l + 71;
        m = i2 % 128;
        try {
            if (i2 % 2 != 0) {
                bArrPoll = this.c.poll(j2, TimeUnit.MILLISECONDS);
                int i3 = 24 / 0;
            } else {
                bArrPoll = this.c.poll(j2, TimeUnit.MILLISECONDS);
            }
        } catch (InterruptedException unused) {
            Log4KeysLogger log4KeysLogger = this.b;
            Object[] objArr = new Object[1];
            n("ↄ䘼㌜\ued8f哷撃㢭雍\ue3f6줴\uf86aↈ菃毓﹇䞐튘掌ꬖഩ䤍씺淋ⷡ⺦贄윝֖覬ᗙ\ufdceʒ탍濫﹔\ue7db╥\uef46", Gravity.getAbsoluteGravity(0, 0) + 37, objArr);
            log4KeysLogger.info(((String) objArr[0]).intern());
            bArrPoll = null;
        }
        byte[] bArr = i;
        if (bArrPoll != bArr) {
            l = (m + 97) % 128;
        } else {
            m = (l + 39) % 128;
            bArrPoll = null;
        }
        if (bArrPoll != null) {
            return bArrPoll;
        }
        int i4 = m + 97;
        l = i4 % 128;
        if (i4 % 2 != 0) {
            this.c.offerFirst(bArr);
            return null;
        }
        this.c.offerFirst(bArr);
        throw null;
    }

    @Override // ue.a
    public final void write(@NotNull byte[] bArr) {
        m = (l + 15) % 128;
        Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
        this.d.invoke(bArr);
        int i2 = m + 57;
        l = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    static void c() {
        g = (char) 8700;
        f = (char) 61039;
        h = (char) 34274;
        j = (char) 13126;
    }
}
