package com.assaabloy.mobilekeys.api.internal.statistics;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Random;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class j implements aa {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static long a;
    private static char b;
    private static long c;
    private static int d;
    private static int g;
    private static int i;

    @NotNull
    private final Log4KeysLogger e;

    /* JADX WARN: Code duplicated, block: B:10:0x0021  */
    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0021 -> B:11:0x0025). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0021
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(short r5, byte r6, short r7) {
        /*
            int r6 = r6 * 4
            int r6 = 4 - r6
            int r5 = 122 - r5
            int r7 = r7 * 3
            int r0 = r7 + 1
            byte[] r1 = com.assaabloy.mobilekeys.api.internal.statistics.j.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L15
            r4 = r6
            r5 = r7
            r3 = r2
            goto L25
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r5
            r0[r3] = r4
            if (r3 != r7) goto L21
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            return r5
        L21:
            int r3 = r3 + 1
            r4 = r1[r6]
        L25:
            int r6 = r6 + 1
            int r5 = r5 + r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.statistics.j.$$c(short, byte, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        i = 0;
        g = 1;
        a = -5063132714524906105L;
        d = 1262279253;
        b = (char) 28039;
        c = -8665851649016128893L;
    }

    public j() throws Throwable {
        try {
            Object[] objArr = {j.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            this.e = (Log4KeysLogger) ((Method) (objE == null ? com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getLongPressTimeout() >> 16) + 704, 42 - (KeyEvent.getMaxKeyCode() >> 16), (char) (4770 - Color.red(0)), -1006623861, false, "b", new Class[]{Class.class}) : objE)).invoke(null, objArr);
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    @NotNull
    private List<z> b(@NotNull Iterable<? extends z> iterable) {
        int i2 = i + 35;
        g = i2 % 128;
        if (i2 % 2 != 0) {
            return aa.a.c(this, iterable);
        }
        aa.a.c(this, iterable);
        throw null;
    }

    private static void f(int i2, String str, String str2, char c2, String str3, Object[] objArr) throws Throwable {
        char[] charArray;
        $10 = ($11 + 81) % 128;
        if (str3 != null) {
            charArray = str3.toCharArray();
            $10 = ($11 + 99) % 128;
        } else {
            charArray = str3;
        }
        char[] cArr = charArray;
        char[] charArray2 = str2 != null ? str2.toCharArray() : str2;
        char[] charArray3 = str != null ? str.toCharArray() : str;
        com.e.b.h hVar = new com.e.b.h();
        int length = cArr.length;
        char[] cArr2 = new char[length];
        int length2 = charArray3.length;
        char[] cArr3 = new char[length2];
        int i3 = 0;
        System.arraycopy(cArr, 0, cArr2, 0, length);
        System.arraycopy(charArray3, 0, cArr3, 0, length2);
        cArr2[0] = (char) (cArr2[0] ^ c2);
        int i4 = 2;
        cArr3[2] = (char) (cArr3[2] + ((char) i2));
        int length3 = charArray2.length;
        char[] cArr4 = new char[length3];
        hVar.d = 0;
        while (hVar.d < length3) {
            try {
                Object[] objArr2 = {hVar};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(362015621);
                if (objE == null) {
                    objE = com.assaabloy.mobilekeys.api.internal.e.a((ExpandableListView.getPackedPositionForChild(i3, i3) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(i3, i3) == 0L ? 0 : -1)) + 841, Color.green(i3) + 16, (char) (59308 - (ViewConfiguration.getLongPressTimeout() >> 16)), -1275604324, false, "s", new Class[]{Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                Object[] objArr3 = {hVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-700690952);
                if (objE2 == null) {
                    byte b2 = (byte) i3;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1199 - (ViewConfiguration.getTapTimeout() >> 16), ExpandableListView.getPackedPositionType(0L) + 18, (char) TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, i3), 1884845281, false, $$c((byte) 9, b2, b2), new Class[]{Object.class});
                }
                int iIntValue2 = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                int i5 = cArr2[hVar.d % 4] * 32718;
                Object[] objArr4 = new Object[3];
                objArr4[i4] = Integer.valueOf(cArr3[iIntValue]);
                objArr4[1] = Integer.valueOf(i5);
                objArr4[i3] = hVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(2118440965);
                Class cls = Integer.TYPE;
                if (objE3 == null) {
                    byte b3 = (byte) i3;
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 2138, (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 19, (char) ExpandableListView.getPackedPositionType(0L), -668933860, false, $$c((byte) 10, b3, b3), new Class[]{Object.class, cls, cls});
                }
                ((Method) objE3).invoke(null, objArr4);
                int i10 = cArr2[iIntValue2] * 32718;
                int i11 = i4;
                Object[] objArr5 = new Object[i11];
                objArr5[1] = Integer.valueOf(cArr3[iIntValue]);
                objArr5[i3] = Integer.valueOf(i10);
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-378725242);
                if (objE4 == null) {
                    int iRed = 2040 - Color.red(i3);
                    int i12 = i3;
                    int deadChar = KeyEvent.getDeadChar(i12, i12) + 20;
                    char c3 = (char) (1 - (SystemClock.uptimeMillis() > r11 ? 1 : (SystemClock.uptimeMillis() == r11 ? 0 : -1)));
                    byte b4 = (byte) ($$b & 1);
                    byte b5 = (byte) (b4 - 1);
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(iRed, deadChar, c3, 1325999519, false, $$c(b4, b5, b5), new Class[]{cls, cls});
                }
                cArr3[iIntValue2] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                char c4 = hVar.e;
                cArr2[iIntValue2] = c4;
                int i13 = hVar.d;
                cArr4[i13] = (char) (((((long) (c4 ^ charArray2[i13])) ^ (a ^ (-5063132714524906105L))) ^ ((long) ((int) (((long) d) ^ (-5063132714524906105L))))) ^ ((long) ((char) (((long) b) ^ (-5063132714524906105L)))));
                hVar.d = i13 + 1;
                $10 = ($11 + 35) % 128;
                i4 = i11;
                i3 = 0;
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        }
        objArr[0] = new String(cArr4);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0149  */
    /* JADX WARN: Code duplicated, block: B:35:0x014a  */
    private static void h(String str, int i2, Object[] objArr) throws Throwable {
        Throwable cause;
        int i3;
        int i4 = $11 + 17;
        $10 = i4 % 128;
        int i5 = 2;
        if (i4 % 2 != 0) {
            throw null;
        }
        char[] charArray = str != null ? str.toCharArray() : str;
        com.e.b.j jVar = new com.e.b.j();
        jVar.c = i2;
        int length = charArray.length;
        long[] jArr = new long[length];
        jVar.d = 0;
        $11 = ($10 + 13) % 128;
        while (true) {
            int i10 = jVar.d;
            if (i10 >= charArray.length) {
                break;
            }
            try {
                Object[] objArr2 = {Integer.valueOf(charArray[i10]), jVar, jVar};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1881854752);
                if (objE == null) {
                    byte b2 = (byte) 0;
                    i3 = -1500649909;
                    byte b3 = b2;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(View.MeasureSpec.makeMeasureSpec(0, 0) + 1236, 20 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 1), 699471353, false, $$c(b2, b3, b3), new Class[]{Integer.TYPE, Object.class, Object.class});
                } else {
                    i3 = -1500649909;
                }
                jArr[i10] = ((Long) ((Method) objE).invoke(null, objArr2)).longValue() ^ (c ^ (-7096014240360990763L));
                Object[] objArr3 = {jVar, jVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i3);
                if (objE2 == null) {
                    byte b4 = (byte) 0;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 975, 19 - (ViewConfiguration.getFadingEdgeLength() >> 16), (char) (ImageFormat.getBitsPerPixel(0) + 8785), 15327058, false, $$c((byte) 57, b4, b4), new Class[]{Object.class, Object.class});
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
            int i11 = jVar.d;
            if (i11 >= charArray.length) {
                objArr[0] = new String(cArr);
                return;
            }
            cArr[i11] = (char) jArr[i11];
            Object[] objArr4 = new Object[i5];
            objArr4[1] = jVar;
            objArr4[0] = jVar;
            Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1500649909);
            if (objE3 == null) {
                byte b5 = (byte) 0;
                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(975 - ImageFormat.getBitsPerPixel(0), TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 20, (char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 8783), 15327058, false, $$c((byte) 57, b5, b5), new Class[]{Object.class, Object.class});
            }
            ((Method) objE3).invoke(null, objArr4);
            i5 = 2;
        }
    }

    static void init$0() {
        $$a = new byte[]{53, -94, -48, SeosApduFactory.INS_CORE_ADMINISTRATION};
        $$b = 87;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.statistics.aa
    @Nullable
    public final z c(@NotNull z zVar) throws Throwable {
        Intrinsics.checkNotNullParameter(zVar, ResidentOffersDataFactory.EMPTY_STRING);
        Log4KeysLogger log4KeysLogger = this.e;
        StringBuilder sb = new StringBuilder();
        Object[] objArr = new Object[1];
        f(1989269090 - (ViewConfiguration.getLongPressTimeout() >> 16), "\u0000\u0000\u0000\u0000", "\ue6d5哰֧㢶눝较絮\uf6b9僘", (char) (ViewConfiguration.getTouchSlop() >> 8), "扝釖\uf076ⲛ", objArr);
        sb.append(((String) objArr[0]).intern());
        sb.append(zVar.i().a());
        sb.append(zVar.h());
        log4KeysLogger.info(sb.toString());
        i = (g + 13) % 128;
        return zVar;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.statistics.k
    public final /* synthetic */ Iterable e(Iterable iterable) {
        i = (g + 113) % 128;
        List<z> listB = b(iterable);
        int i2 = i + 99;
        g = i2 % 128;
        if (i2 % 2 != 0) {
            return listB;
        }
        throw null;
    }

    public static Object[] b(Context context, int i2, int i3) {
        char c2;
        Object obj = null;
        int i4 = 0;
        if (context == null) {
            Object[] objArr = {new int[]{i2}, new int[]{i2}, null, new int[1]};
            int priority = Thread.currentThread().getPriority();
            int i5 = ~priority;
            int i10 = i3 + (-1269060860) + (((~((-6538565) | i5)) | 6308160) * 168) + ((~((-6308161) | priority)) * 168) + (((~(priority | (-230405))) | (~(i5 | (-721174881))) | 714866720) * 168);
            int i11 = i10 ^ (i10 << 13);
            int i12 = i11 ^ (i11 >>> 17);
            ((int[]) objArr[3])[0] = i12 ^ (i12 << 5);
            return objArr;
        }
        try {
            Object[] objArr2 = new Object[1];
            f(1 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), "\u0000\u0000\u0000\u0000", "\uebbc傿ಙ얂ᘊ칼楨ꭜഛ\u0b00銒\ue08dꎧ鱕㛑ϯṃ㠉膳턺\ua633헮\udfbd萃ং\ueddcἂ\ue97bᗑ脰헑샭ⱸ羼뾭ꔃ뭙ਿ", (char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), "巑穁鵼ᕵ", objArr2);
            Object[] objArr3 = (Object[]) Array.newInstance(Class.forName(((String) objArr2[0]).intern()), 2);
            c2 = 3;
            try {
                Object[] objArr4 = new Object[1];
                h("洕頛蝭눞뤴ꐽ팶\ude2c씧\uf029ｨ\uea33ᄗᰓଉ㘜㵊⠪坝䈮䤄琍捦湼長聹輴멄ꄿ걔\udb5f", 62723 - (ViewConfiguration.getJumpTapTimeout() >> 16), objArr4);
                try {
                    Object[] objArr5 = {((String) objArr4[0]).intern()};
                    Object[] objArr6 = new Object[1];
                    f(ViewConfiguration.getScrollDefaultDelay() >> 16, "\u0000\u0000\u0000\u0000", "\uebbc傿ಙ얂ᘊ칼楨ꭜഛ\u0b00銒\ue08dꎧ鱕㛑ϯṃ㠉膳턺\ua633헮\udfbd萃ং\ueddcἂ\ue97bᗑ脰헑샭ⱸ羼뾭ꔃ뭙ਿ", (char) Color.argb(0, 0, 0, 0), "巑穁鵼ᕵ", objArr6);
                    objArr3[0] = Class.forName(((String) objArr6[0]).intern()).getDeclaredConstructor(String.class).newInstance(objArr5);
                    Object[] objArr7 = new Object[1];
                    h("洕酜镭馠鶦耊萡袖貀냝뜂뭤뾫ꏹꙸꨬ깨틌훉픭\u6f9a7솃엎젚착\uf084\uf4feאּ８\ue343", 64568 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), objArr7);
                    try {
                        Object[] objArr8 = {((String) objArr7[0]).intern()};
                        float f = 0.0f;
                        Object[] objArr9 = new Object[1];
                        f(Color.green(0), "\u0000\u0000\u0000\u0000", "\uebbc傿ಙ얂ᘊ칼楨ꭜഛ\u0b00銒\ue08dꎧ鱕㛑ϯṃ㠉膳턺\ua633헮\udfbd萃ং\ueddcἂ\ue97bᗑ脰헑샭ⱸ羼뾭ꔃ뭙ਿ", (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), "巑穁鵼ᕵ", objArr9);
                        objArr3[1] = Class.forName(((String) objArr9[0]).intern()).getDeclaredConstructor(String.class).newInstance(objArr8);
                        try {
                            Object[] objArr10 = new Object[1];
                            h("洷䟥㢈\uedb3왍뭮氜䅳㯝\uecfc솚멝潯䀁㔴\uef8b샅떔溲䍅㑷\ue90f쏜", 10974 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), objArr10);
                            Class<?> cls = Class.forName(((String) objArr10[0]).intern());
                            Object[] objArr11 = new Object[1];
                            f(View.MeasureSpec.makeMeasureSpec(0, 0) - 787043335, "\u0000\u0000\u0000\u0000", "\ue46a㱌שּׂ\ue420砬歞깆㝼䛫坤놱횭\uf0ea\uf129Ὣ聐㸇", (char) (KeyEvent.normalizeMetaState(0) + 29889), "嶺ᚫ쇑\udc74", objArr11);
                            Object objInvoke = cls.getMethod(((String) objArr11[0]).intern(), null).invoke(context, null);
                            try {
                                Object[] objArr12 = new Object[1];
                                h("洷䟥㢈\uedb3왍뭮氜䅳㯝\uecfc솚멝潯䀁㔴\uef8b샅떔溲䍅㑷\ue90f쏜", 10973 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), objArr12);
                                Class<?> cls2 = Class.forName(((String) objArr12[0]).intern());
                                Object[] objArr13 = new Object[1];
                                h("洱\ud9a6Ј点뽣\uebdc噃鴤즙㐎惊꽐ᯇ䚢", (ViewConfiguration.getEdgeSlop() >> 16) + 46229, objArr13);
                                try {
                                    Object[] objArr14 = {cls2.getMethod(((String) objArr13[0]).intern(), null).invoke(context, null), 64};
                                    Object[] objArr15 = new Object[1];
                                    f((ViewConfiguration.getTouchSlop() >> 8) + 679909674, "\u0000\u0000\u0000\u0000", "侲ࡵ\uef2d祰籖湽헩觘ﳼ埡\udf0b阌ધ톝娺ቶ曺\udb34蝒䱱戜䥥䤻\uf17e耬菭珞襃둔寖夘퉠帕", (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16), "⨋蚙쌨贩", objArr15);
                                    Class<?> cls3 = Class.forName(((String) objArr15[0]).intern());
                                    Object[] objArr16 = new Object[1];
                                    h("洱ᅺ閰\u19dd鰓X蒋ࣈ轹㎢럅㨛빜⊌", 31818 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), objArr16);
                                    Object objInvoke2 = cls3.getMethod(((String) objArr16[0]).intern(), String.class, Integer.TYPE).invoke(objInvoke, objArr14);
                                    Object[] objArr17 = new Object[1];
                                    h("洷鏯邜醡陥霌鐸骙鮍颶饞鸟鼧鷓苠菡聖腼虦蓳藻誖譇衦褙迌賉趕늴덢", 65239 - (Process.myTid() >> 22), objArr17);
                                    Class<?> cls4 = Class.forName(((String) objArr17[0]).intern());
                                    Object[] objArr18 = new Object[1];
                                    h("津㠆읃銓㧓윿鉵㦫쓻鈤", 21816 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), objArr18);
                                    Object[] objArr19 = (Object[]) cls4.getField(((String) objArr18[0]).intern()).get(objInvoke2);
                                    int length = objArr19.length;
                                    int i13 = 0;
                                    while (i13 < length) {
                                        Object obj2 = objArr19[i13];
                                        Object[] objArr20 = new Object[1];
                                        f(1338441879 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, i4), "\u0000\u0000\u0000\u0000", "༰栌≎᳜䄒", (char) (Color.rgb(i4, i4, i4) + 16807304), "韣윀衏땵", objArr20);
                                        try {
                                            Object[] objArr21 = {((String) objArr20[i4]).intern()};
                                            Object[] objArr22 = new Object[1];
                                            h("洼弾लשּׁꕜ霈䄅㌊ﵫ꽵饥䭁㕃\ue70d텋莴䶴㾻\ue9da\udbbe薇瞙⇤Ᏸ\udde8连租⯄ᗞ옶뀞戠Ⱅḋ젋먟摫", 12809 - (ViewConfiguration.getPressedStateDuration() >> 16), objArr22);
                                            Class<?> cls5 = Class.forName(((String) objArr22[i4]).intern());
                                            int i14 = 2013404880 - (AudioTrack.getMinVolume() > f ? 1 : (AudioTrack.getMinVolume() == f ? 0 : -1));
                                            char defaultSize = (char) View.getDefaultSize(i4, i4);
                                            int i15 = i4;
                                            Object[] objArr23 = new Object[1];
                                            f(i14, "\u0000\u0000\u0000\u0000", "\uef3f彁박嗖鳔\udeb4薙ᚁ⣪槂뺛", defaultSize, "큉Ȟ湸ꏈ", objArr23);
                                            Object objInvoke3 = cls5.getMethod(((String) objArr23[i15]).intern(), String.class).invoke(obj, objArr21);
                                            try {
                                                Object[] objArr24 = new Object[1];
                                                f((TypedValue.complexToFraction(i15, f, f) > f ? 1 : (TypedValue.complexToFraction(i15, f, f) == f ? 0 : -1)), "\u0000\u0000\u0000\u0000", "㠁恌轭ﰵጌ绢阮珴ů逼쭯精角\u0fdb秋ᩁ諴͕\uf41e㵠\uece0䧫䠉䀊ꉑ豌꼨矕", (char) (28107 - View.MeasureSpec.makeMeasureSpec(i15, i15)), "⡋⥉쯕ꝭ", objArr24);
                                                Class<?> cls6 = Class.forName(((String) objArr24[i15]).intern());
                                                float f2 = f;
                                                Object[] objArr25 = new Object[1];
                                                h("洢稊䍲⢶\u31eeỌ\ue625콁풼뷼諑", 5939 - (ViewConfiguration.getPressedStateDuration() >> 16), objArr25);
                                                try {
                                                    Object[] objArr26 = {new ByteArrayInputStream((byte[]) cls6.getMethod(((String) objArr25[0]).intern(), null).invoke(obj2, null))};
                                                    Object[] objArr27 = new Object[1];
                                                    h("洼弾लשּׁꕜ霈䄅㌊ﵫ꽵饥䭁㕃\ue70d텋莴䶴㾻\ue9da\udbbe薇瞙⇤Ᏸ\udde8连租⯄ᗞ옶뀞戠Ⱅḋ젋먟摫", ImageFormat.getBitsPerPixel(0) + 12810, objArr27);
                                                    Class<?> cls7 = Class.forName(((String) objArr27[0]).intern());
                                                    Object[] objArr28 = new Object[1];
                                                    h("洱\ue612筺챐䆠\uda92\u2fe4ꃔ㐝褚ɮ靉\ue8b3綝\uf6f1䯚\udf27倓ꕡ", 35617 - (ViewConfiguration.getTouchSlop() >> 8), objArr28);
                                                    Object objInvoke4 = cls7.getMethod(((String) objArr28[0]).intern(), InputStream.class).invoke(objInvoke3, objArr26);
                                                    for (int i16 = 0; i16 < 2; i16++) {
                                                        Object obj3 = objArr3[i16];
                                                        try {
                                                            Object[] objArr29 = new Object[1];
                                                            f(1 - (ViewConfiguration.getScrollFriction() > f2 ? 1 : (ViewConfiguration.getScrollFriction() == f2 ? 0 : -1)), "\u0000\u0000\u0000\u0000", "䟛൛ﰆ農ꦼ澀뺣ﯭ曎祥ᾶ넴ꤲ\ude14嘠廽㽷䘶꼟쵺ख䎅Ӳ\u173f쳱詻\udfe6㓲淧ꊬ讛쭧ᨲ絣", (char) (Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 1), "\ue90a曏蒳㠝", objArr29);
                                                            Class<?> cls8 = Class.forName(((String) objArr29[0]).intern());
                                                            Object[] objArr30 = new Object[1];
                                                            f((-623898270) - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), "\u0000\u0000\u0000\u0000", "Ȿ쩿謜羀殱㡴ꗋ㡒⃦\ueb06䍨\uf221\ue936䙉ߥ鎑微⓶五䁯₇炶\uea64", (char) View.MeasureSpec.getSize(0), "戍퀑峚犡", objArr30);
                                                            if (obj3.equals(cls8.getMethod(((String) objArr30[0]).intern(), null).invoke(objInvoke4, null))) {
                                                                Object[] objArr31 = {new int[]{i2}, new int[]{i2 ^ 1}, null, new int[]{i ^ (i << 5)}};
                                                                int i17 = ~i2;
                                                                int i18 = i3 + 1620122611 + (((~((-375924791) | i17)) | (-351788655)) * (-983)) + (((~(i17 | (-351788655))) | 9950792) * 983) + 16;
                                                                int i19 = (i18 << 13) ^ i18;
                                                                int i20 = i19 ^ (i19 >>> 17);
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
                                                    f = f2;
                                                    obj = null;
                                                    i4 = 0;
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
            c2 = 3;
        }
        Object[] objArr32 = new Object[4];
        objArr32[0] = new int[]{i2};
        objArr32[1] = new int[]{i2};
        objArr32[c2] = new int[1];
        objArr32[2] = null;
        int iNextInt = new Random().nextInt(404439010);
        int i21 = i3 + (-1051949852) + (((~((-978353458) | iNextInt)) | 805308721) * 1504) + ((~(iNextInt | (-173044737))) * (-1504)) + 1776124384;
        int i22 = i21 ^ (i21 << 13);
        int i23 = i22 ^ (i22 >>> 17);
        ((int[]) objArr32[c2])[0] = i23 ^ (i23 << 5);
        return objArr32;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.statistics.k
    public final void c() {
        i = (g + 41) % 128;
    }
}
