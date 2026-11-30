package com.assaabloy.mobilekeys.api.ble.b.c.d;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes13.dex */
public class a {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static char[] a;
    private static long b;
    private static int c;
    private static int d;
    private static char e;
    private static int f;
    private static boolean g;
    private static boolean h;
    private static int j;

    private static String $$c(short s, short s2, byte b2) {
        int i = b2 * 2;
        int i2 = 121 - s;
        byte[] bArr = $$a;
        int i3 = s2 + 4;
        byte[] bArr2 = new byte[1 - i];
        int i4 = 0 - i;
        int i5 = -1;
        if (bArr == null) {
            int i10 = i3 + (-i4);
            i3 = i3;
            i2 = i10;
        }
        while (true) {
            int i11 = i3 + 1;
            i5++;
            bArr2[i5] = (byte) i2;
            if (i5 == i4) {
                return new String(bArr2, 0);
            }
            i3 = i11;
            i2 += -bArr[i11];
        }
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        f = 0;
        j = 1;
        b = 1537048079508905112L;
        c = 739601799;
        e = (char) 28039;
        a = new char[]{10297, 10276, 10302, 10280, 10283, 10273, 10468, 10303, 10286, 10301, 10463, 10258, 10275, 10442, 10279, 10436, 10277, 10282, 10433, 10300, 10287, 10285};
        d = 359803034;
        h = true;
        g = true;
    }

    public static e b(Context context, com.assaabloy.mobilekeys.api.internal.e.h hVar, g gVar, d dVar) {
        com.assaabloy.mobilekeys.api.ble.b.c.d.c.c cVar = new com.assaabloy.mobilekeys.api.ble.b.c.d.c.c(context, hVar, gVar, dVar);
        int i = f + 1;
        j = i % 128;
        if (i % 2 == 0) {
            int i2 = 0 / 0;
        }
        return cVar;
    }

    private static void i(int i, String str, String str2, char c2, String str3, Object[] objArr) throws Throwable {
        char[] charArray;
        char[] charArray2;
        $10 = ($11 + 3) % 128;
        if (str3 != null) {
            charArray = str3.toCharArray();
            $10 = ($11 + 105) % 128;
        } else {
            charArray = str3;
        }
        char[] cArr = charArray;
        char[] charArray3 = str2 != null ? str2.toCharArray() : str2;
        if (str != null) {
            charArray2 = str.toCharArray();
            $11 = ($10 + 43) % 128;
        } else {
            charArray2 = str;
        }
        char[] cArr2 = charArray2;
        com.e.b.h hVar = new com.e.b.h();
        int length = cArr.length;
        char[] cArr3 = new char[length];
        int length2 = cArr2.length;
        char[] cArr4 = new char[length2];
        int i2 = 0;
        System.arraycopy(cArr, 0, cArr3, 0, length);
        System.arraycopy(cArr2, 0, cArr4, 0, length2);
        cArr3[0] = (char) (cArr3[0] ^ c2);
        int i3 = 2;
        cArr4[2] = (char) (cArr4[2] + ((char) i));
        int length3 = charArray3.length;
        char[] cArr5 = new char[length3];
        hVar.d = 0;
        while (hVar.d < length3) {
            $10 = ($11 + 43) % 128;
            try {
                Object[] objArr2 = {hVar};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(362015621);
                if (objE == null) {
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 841, TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 16, (char) (59308 - (ViewConfiguration.getKeyRepeatDelay() >> 16)), -1275604324, false, "s", new Class[]{Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                Object[] objArr3 = {hVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-700690952);
                if (objE2 == null) {
                    byte b2 = (byte) (-1);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1199 - View.resolveSize(i2, i2), 18 - (ViewConfiguration.getEdgeSlop() >> 16), (char) (ExpandableListView.getPackedPositionForGroup(i2) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(i2) == 0L ? 0 : -1)), 1884845281, false, $$c((byte) 8, b2, (byte) (b2 + 1)), new Class[]{Object.class});
                }
                int iIntValue2 = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                int i4 = cArr3[hVar.d % 4] * 32718;
                Object[] objArr4 = new Object[3];
                objArr4[i3] = Integer.valueOf(cArr4[iIntValue]);
                objArr4[1] = Integer.valueOf(i4);
                objArr4[i2] = hVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(2118440965);
                Class cls = Integer.TYPE;
                if (objE3 == null) {
                    int i5 = i2;
                    byte b3 = (byte) (-1);
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a((KeyEvent.getMaxKeyCode() >> 16) + 2138, (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 19, (char) Gravity.getAbsoluteGravity(i5, i5), -668933860, false, $$c((byte) 9, b3, (byte) (b3 + 1)), new Class[]{Object.class, cls, cls});
                }
                ((Method) objE3).invoke(null, objArr4);
                int i10 = cArr3[iIntValue2] * 32718;
                char c3 = cArr4[iIntValue];
                int i11 = i3;
                Object[] objArr5 = new Object[i11];
                objArr5[1] = Integer.valueOf(c3);
                objArr5[0] = Integer.valueOf(i10);
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-378725242);
                if (objE4 == null) {
                    byte b4 = (byte) 0;
                    byte b5 = (byte) (b4 - 1);
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(2039 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'), 20 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0), (char) TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0), 1325999519, false, $$c(b4, b5, (byte) (b5 + 1)), new Class[]{cls, cls});
                }
                cArr4[iIntValue2] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                char c4 = hVar.e;
                cArr3[iIntValue2] = c4;
                int i12 = hVar.d;
                cArr5[i12] = (char) (((((long) (c4 ^ charArray3[i12])) ^ (b ^ (-5063132714524906105L))) ^ ((long) ((int) (((long) c) ^ (-5063132714524906105L))))) ^ ((long) ((char) (((long) e) ^ (-5063132714524906105L)))));
                hVar.d = i12 + 1;
                i3 = i11;
                i2 = 0;
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        }
        objArr[0] = new String(cArr5);
    }

    static void init$0() {
        $$a = new byte[]{102, 79, -15, 122};
        $$b = 151;
    }

    private static void k(int[] iArr, int i, String str, String str2, Object[] objArr) throws Throwable {
        String str3 = str2;
        Object bytes = str3;
        if (str3 != null) {
            int i2 = $11 + 83;
            $10 = i2 % 128;
            if (i2 % 2 != 0) {
                str3.getBytes("ISO-8859-1");
                throw null;
            }
            bytes = str3.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        char[] charArray = str != null ? str.toCharArray() : str;
        com.e.b.i iVar = new com.e.b.i();
        char[] cArr = a;
        Class cls = Integer.TYPE;
        if (cArr != null) {
            $10 = ($11 + 105) % 128;
            int length = cArr.length;
            char[] cArr2 = new char[length];
            for (int i3 = 0; i3 < length; i3++) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr[i3])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1324525669);
                    if (objE == null) {
                        objE = com.assaabloy.mobilekeys.api.internal.e.a((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 282, 46 - View.resolveSize(0, 0), (char) Color.red(0), 392785538, false, "i", new Class[]{cls});
                    }
                    cArr2[i3] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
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
        Object[] objArr3 = {Integer.valueOf(d)};
        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1931699853);
        if (objE2 == null) {
            byte b2 = (byte) (-1);
            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1679 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), 20 - KeyEvent.getDeadChar(0, 0), (char) (Color.rgb(0, 0, 0) + 16785600), 716742762, false, $$c((byte) ($$b & 122), b2, (byte) (b2 + 1)), new Class[]{cls});
        }
        int iIntValue = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
        if (g) {
            $11 = ($10 + 27) % 128;
            int length2 = bArr.length;
            iVar.d = length2;
            char[] cArr3 = new char[length2];
            iVar.a = 0;
            while (true) {
                int i4 = iVar.a;
                int i5 = iVar.d;
                if (i4 >= i5) {
                    objArr[0] = new String(cArr3);
                    return;
                }
                cArr3[i4] = (char) (cArr[bArr[(i5 - 1) - i4] + i] - iIntValue);
                Object[] objArr4 = {iVar, iVar};
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                if (objE3 == null) {
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(237 - (ViewConfiguration.getGlobalActionKeyTimeout() > r11 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r11 ? 0 : -1)), (SystemClock.elapsedRealtimeNanos() > 0 ? 1 : (SystemClock.elapsedRealtimeNanos() == 0 ? 0 : -1)) + 45, (char) (41137 - Color.blue(0)), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
            }
        } else if (h) {
            int i10 = $11 + 37;
            $10 = i10 % 128;
            int i11 = i10 % 2;
            int length3 = charArray.length;
            iVar.d = length3;
            char[] cArr4 = new char[length3];
            iVar.a = 0;
            while (true) {
                int i12 = iVar.a;
                int i13 = iVar.d;
                if (i12 >= i13) {
                    objArr[0] = new String(cArr4);
                    return;
                }
                cArr4[i12] = (char) (cArr[charArray[(i13 - 1) - i12] - i] - iIntValue);
                Object[] objArr5 = {iVar, iVar};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                if (objE4 == null) {
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(236 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), 46 - (ViewConfiguration.getEdgeSlop() >> 16), (char) (Gravity.getAbsoluteGravity(0, 0) + 41137), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
                $10 = ($11 + 87) % 128;
            }
        } else {
            int length4 = iArr.length;
            iVar.d = length4;
            char[] cArr5 = new char[length4];
            iVar.a = 0;
            while (true) {
                int i14 = iVar.a;
                int i15 = iVar.d;
                if (i14 >= i15) {
                    objArr[0] = new String(cArr5);
                    return;
                } else {
                    $11 = ($10 + 55) % 128;
                    cArr5[i14] = (char) (cArr[iArr[(i15 - 1) - i14] - i] - iIntValue);
                    iVar.a = i14 + 1;
                }
            }
        }
    }

    public static Object[] b(Context context, int i, int i2) {
        char c2;
        int i3;
        int i4 = 4;
        int i5 = 0;
        if (context == null) {
            Object[] objArr = {new int[]{i}, new int[]{i}, null, new int[]{i ^ (i << 5)}};
            int i10 = ~i;
            int i11 = i2 + (-1738984060) + ((1023339007 | i10) * 184) + (((~(i10 | 878635155)) | 1017121149) * 184);
            int i12 = i11 ^ (i11 << 13);
            int i13 = i12 ^ (i12 >>> 17);
            return objArr;
        }
        char c3 = '0';
        try {
            c2 = 3;
            try {
                Object[] objArr2 = new Object[1];
                i((-1) - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0), "焟臆銊골", "帜돔퓫\u0b3a푪柙춝餇빕㣂\ue67b뻈䝬䇨衑⡶畓鏓遨婈ⓔ譚\uf86d⼘\ud9ea턬둸漢\udb16嶃燠褪ᓷ죋愕⾦掉\uf6f4", (char) (ViewConfiguration.getJumpTapTimeout() >> 16), "\ue58e䩒鉝䍁", objArr2);
                Object[] objArr3 = (Object[]) Array.newInstance(Class.forName(((String) objArr2[0]).intern()), 2);
                Object[] objArr4 = new Object[1];
                i((ViewConfiguration.getTapTimeout() >> 16) - 266834079, "焟臆銊골", "븴\uaa38—耰\u192f싰쿻謹び⢎ի㷹\ue979퍜⫭␙㷲桨㾽꜏㬶ϸ檩㬇럢럒∩\ud94b䩻\u20c6Ꮧ", (char) (56490 - Color.blue(0)), "慣ᡯ꫰⧜", objArr4);
                try {
                    Object[] objArr5 = {((String) objArr4[0]).intern()};
                    Object[] objArr6 = new Object[1];
                    i((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) - 1, "焟臆銊골", "帜돔퓫\u0b3a푪柙춝餇빕㣂\ue67b뻈䝬䇨衑⡶畓鏓遨婈ⓔ譚\uf86d⼘\ud9ea턬둸漢\udb16嶃燠褪ᓷ죋愕⾦掉\uf6f4", (char) (ViewConfiguration.getKeyRepeatDelay() >> 16), "\ue58e䩒鉝䍁", objArr6);
                    objArr3[0] = Class.forName(((String) objArr6[0]).intern()).getDeclaredConstructor(String.class).newInstance(objArr5);
                    Object[] objArr7 = new Object[1];
                    i((-1546846194) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0), "焟臆銊골", "瑟쑅\ud7fd鼎춗㒭㦽\ua83eἋꈛ毚뛤ﰻﶻꍱ䮋崹\uefbdᓹꎢ胹鼡穋ຘ␛붘쬁\uf200少卾袃", (char) (View.MeasureSpec.getMode(0) + 25504), "ཁ촀ꂣ뉣", objArr7);
                    try {
                        Object[] objArr8 = {((String) objArr7[0]).intern()};
                        Object[] objArr9 = new Object[1];
                        i(ViewConfiguration.getScrollBarSize() >> 8, "焟臆銊골", "帜돔퓫\u0b3a푪柙춝餇빕㣂\ue67b뻈䝬䇨衑⡶畓鏓遨婈ⓔ譚\uf86d⼘\ud9ea턬둸漢\udb16嶃燠褪ᓷ죋愕⾦掉\uf6f4", (char) (ExpandableListView.getPackedPositionChild(0L) + 1), "\ue58e䩒鉝䍁", objArr9);
                        objArr3[1] = Class.forName(((String) objArr9[0]).intern()).getDeclaredConstructor(String.class).newInstance(objArr8);
                        try {
                            Object[] objArr10 = new Object[1];
                            k(null, 127 - (ViewConfiguration.getDoubleTapTimeout() >> 16), null, "\u0089\u008c\u008a\u0089\u0082\u0085\u008b\u0087\u0089\u0082\u008a\u0089\u0082\u0085\u0088\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081", objArr10);
                            Class<?> cls = Class.forName(((String) objArr10[0]).intern());
                            Object[] objArr11 = new Object[1];
                            i(554887367 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), "焟臆銊골", "蓶\ud9ca嵂＄ꭆǝ⇯镳躪➐\ueed9솏틻坆א섭蔗", (char) (24561 - (ViewConfiguration.getScrollDefaultDelay() >> 16)), "읟የ\uf121ꅟ", objArr11);
                            Object objInvoke = cls.getMethod(((String) objArr11[0]).intern(), null).invoke(context, null);
                            try {
                                Object[] objArr12 = new Object[1];
                                k(null, 127 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), null, "\u0089\u008c\u008a\u0089\u0082\u0085\u008b\u0087\u0089\u0082\u008a\u0089\u0082\u0085\u0088\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081", objArr12);
                                Class<?> cls2 = Class.forName(((String) objArr12[0]).intern());
                                Object[] objArr13 = new Object[1];
                                k(null, Color.blue(0) + SignalFilter.MAX_RSSI, null, "\u008a\u0091\u0081\u0090\u008a\u008d\u0081\u008f\u0088\u0081\u008e\u0089\u008a\u008d", objArr13);
                                try {
                                    Object[] objArr14 = {cls2.getMethod(((String) objArr13[0]).intern(), null).invoke(context, null), 64};
                                    Object[] objArr15 = new Object[1];
                                    i((ViewConfiguration.getWindowTouchSlop() >> 8) - 1419843990, "焟臆銊골", "顀鹆㈆擛┌雎㗃몗䷩釻掞騘\u0be5葵ᡛꊬ摸霩繿퇂⾞斓雩\ude3f는霮홭\ue027뽥奔꥓ଃ隮", (char) (ViewConfiguration.getScrollDefaultDelay() >> 16), "橖廦⮫醿", objArr15);
                                    Class<?> cls3 = Class.forName(((String) objArr15[0]).intern());
                                    Object[] objArr16 = new Object[1];
                                    i((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), "焟臆銊골", "ꢫ䅄⇵구卯Ꝟ癓悑睓後ɻ⌱蔠䲺", (char) (55276 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)), "쳭\uf593\uec8a壗", objArr16);
                                    Object objInvoke2 = cls3.getMethod(((String) objArr16[0]).intern(), String.class, Integer.TYPE).invoke(objInvoke, objArr14);
                                    Object[] objArr17 = new Object[1];
                                    k(null, TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + SignalFilter.MAX_RSSI, null, "\u0085\u0094\u0082\u0093\u008a\u008d\u0081\u008f\u0088\u0081\u008e\u0087\u0091\u0092\u0087\u0089\u0082\u008a\u0089\u0082\u0085\u0088\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081", objArr17);
                                    Class<?> cls4 = Class.forName(((String) objArr17[0]).intern());
                                    Object[] objArr18 = new Object[1];
                                    k(null, TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + SignalFilter.MAX_RSSI, null, "\u0095\u008a\u0084\u0096\u0089\u0081\u0082\u008d\u0086\u0095", objArr18);
                                    Object[] objArr19 = (Object[]) cls4.getField(((String) objArr18[0]).intern()).get(objInvoke2);
                                    int length = objArr19.length;
                                    int i14 = 0;
                                    while (i14 < length) {
                                        Object obj = objArr19[i14];
                                        Object[] objArr20 = new Object[1];
                                        i((ViewConfiguration.getMinimumFlingVelocity() >> 16) - 2116331119, "焟臆銊골", "\uf49bࡎ斀况䶢", (char) (2932 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, c3)), "釔\udb59疁윋", objArr20);
                                        try {
                                            Object[] objArr21 = {((String) objArr20[i5]).intern()};
                                            Object[] objArr22 = new Object[1];
                                            i((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 361379122, "焟臆銊골", "☼뛜냧键\uf334켔佼췬\uecc9㏙顬势म䫎䊴䌧襥䦽釟啂櫂賎凧敄\uf7ab돋\ue78d迴錈\ue2ed堀瑵й茣ꅽ雘堏", (char) ((-1) - ImageFormat.getBitsPerPixel(i5)), "㍧訵㠕ǻ", objArr22);
                                            Class<?> cls5 = Class.forName(((String) objArr22[i5]).intern());
                                            int i15 = i5;
                                            Object[] objArr23 = new Object[1];
                                            k(null, (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 126, null, "\u008a\u0088\u0082\u0081\u0089\u0095\u0082\u0093\u0089\u008a\u008d", objArr23);
                                            Object objInvoke3 = cls5.getMethod(((String) objArr23[i15]).intern(), String.class).invoke(null, objArr21);
                                            try {
                                                Object[] objArr24 = new Object[1];
                                                i(1 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), "焟臆銊골", "謚欉\ue80f쳱㾵ꆀሓ\ue044螓鿓륧荑튑뮑퇖䃥优챙돰쵼疝蟏詵鲷堊গ燍豽", (char) (15322 - (ViewConfiguration.getKeyRepeatDelay() >> 16)), "鬕健\uda51䰻", objArr24);
                                                Class<?> cls6 = Class.forName(((String) objArr24[i15]).intern());
                                                Object[] objArr25 = new Object[1];
                                                i(1606475372 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), "焟臆銊골", "\uf8b1茋㮲짡篥㛷㮎殟眣ﲀ鲁", (char) (ViewConfiguration.getKeyRepeatDelay() >> 16), "氚샞\udb5f筋", objArr25);
                                                try {
                                                    Object[] objArr26 = {new ByteArrayInputStream((byte[]) cls6.getMethod(((String) objArr25[i15]).intern(), null).invoke(obj, null))};
                                                    Object[] objArr27 = new Object[1];
                                                    i(361379124 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), "焟臆銊골", "☼뛜냧键\uf334켔佼췬\uecc9㏙顬势म䫎䊴䌧襥䦽釟啂櫂賎凧敄\uf7ab돋\ue78d迴錈\ue2ed堀瑵й茣ꅽ雘堏", (char) (ViewConfiguration.getTouchSlop() >> 8), "㍧訵㠕ǻ", objArr27);
                                                    Class<?> cls7 = Class.forName(((String) objArr27[i15]).intern());
                                                    Object[] objArr28 = new Object[1];
                                                    k(null, 128 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), null, "\u008a\u0089\u0081\u0088\u0086\u0094\u0086\u0089\u0084\u008a\u008b\u008a\u0089\u0081\u0084\u008a\u0082\u008a\u008d", objArr28);
                                                    Object objInvoke4 = cls7.getMethod(((String) objArr28[i15]).intern(), InputStream.class).invoke(objInvoke3, objArr26);
                                                    int i16 = i15;
                                                    while (i16 < 2) {
                                                        Object obj2 = objArr3[i16];
                                                        try {
                                                            Object[] objArr29 = new Object[1];
                                                            i((-1) - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING), "焟臆銊골", "從\ude8d৻ඎ계뙵席ꁛ侎똞ͅ鼔⛮\ufb42뒪㵜䃗鯀慎됃㓬搨ⅺ뚵ꃧ\ue996鎡公㹑＝是厐睐喉", (char) (ViewConfiguration.getMaximumFlingVelocity() >> 16), "ᐝỡ읶儕", objArr29);
                                                            Class<?> cls8 = Class.forName(((String) objArr29[i15]).intern());
                                                            int i17 = i15;
                                                            Object[] objArr30 = new Object[1];
                                                            i(Gravity.getAbsoluteGravity(i17, i17) - 1712700743, "焟臆銊골", "\uf794뙅驅⽴Ạ뢴嫦ꚾ\udbf9㮱\udd6a\uedc2莭ﭣ뼬Î\ue1fe憷몌ח謁ꡦ詔", (char) (1 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1))), "뤭\uea42\ued99♯", objArr30);
                                                            if (obj2.equals(cls8.getMethod(((String) objArr30[0]).intern(), null).invoke(objInvoke4, null))) {
                                                                Object[] objArr31 = {new int[]{i}, new int[]{i ^ 1}, null, new int[]{i ^ (i << 5)}};
                                                                int i18 = i2 + 1427441384 + (((~((-348625892) | i)) | (-379087554)) * (-964)) + (((~((-348625892) | (~i))) | 4690210) * (-964)) + 16;
                                                                int i19 = (i18 << 13) ^ i18;
                                                                int i20 = i19 ^ (i19 >>> 17);
                                                                return objArr31;
                                                            }
                                                            i16++;
                                                            i15 = 0;
                                                        } catch (Throwable th2) {
                                                            Throwable cause = th2.getCause();
                                                            if (cause != null) {
                                                                throw cause;
                                                            }
                                                            throw th2;
                                                        }
                                                    }
                                                    i14++;
                                                    i4 = 4;
                                                    i5 = 0;
                                                    c3 = '0';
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
        int iUptimeMillis = (int) SystemClock.uptimeMillis();
        int i21 = ~iUptimeMillis;
        int i22 = i2 + (-884919944) + (((~(55013432 | i21)) | 782726877) * (-90)) + (((~(55013432 | iUptimeMillis)) | 20971552) * (-45)) + (((~(iUptimeMillis | (-782726878))) | 55013432 | (~(i21 | 782726877))) * 45);
        int i23 = i22 ^ (i22 << 13);
        int i24 = i23 ^ (i23 >>> 17);
        ((int[]) objArr32[c2])[0] = i24 ^ (i24 << 5);
        return objArr32;
    }
}
