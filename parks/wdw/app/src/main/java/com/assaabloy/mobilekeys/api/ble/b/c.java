package com.assaabloy.mobilekeys.api.ble.b;

import android.os.Process;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import com.assaabloy.mobilekeys.api.ble.OpeningType;
import com.assaabloy.mobilekeys.api.ble.ReaderConnectionParams;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.UUID;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class c implements com.assaabloy.mobilekeys.api.ble.b.a.d, com.assaabloy.mobilekeys.api.ble.b.c.e.d {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static char a;
    private static char c;
    private static char d;
    private static char e;
    private static int g;
    private static int h;

    @NotNull
    private final List<Integer> b;

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(byte r6, int r7, byte r8) {
        /*
            int r8 = r8 * 3
            int r0 = r8 + 1
            byte[] r1 = com.assaabloy.mobilekeys.api.ble.b.c.$$a
            int r6 = r6 * 2
            int r6 = 114 - r6
            int r7 = r7 * 2
            int r7 = 3 - r7
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L18
            r6 = r8
            r3 = r1
            r4 = r2
            r1 = r7
            goto L2f
        L18:
            r3 = r2
        L19:
            byte r4 = (byte) r6
            r0[r3] = r4
            if (r3 != r8) goto L24
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L24:
            int r3 = r3 + 1
            int r7 = r7 + 1
            r4 = r1[r7]
            r5 = r1
            r1 = r7
            r7 = r4
            r4 = r3
            r3 = r5
        L2f:
            int r6 = r6 + r7
            r7 = r1
            r1 = r3
            r3 = r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.c.$$c(byte, int, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        g = 0;
        h = 1;
        e = (char) 58324;
        d = (char) 12636;
        a = (char) 7942;
        c = (char) 7837;
    }

    public c(@NotNull List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, ResidentOffersDataFactory.EMPTY_STRING);
        this.b = list;
    }

    public static /* synthetic */ Object e(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i10) {
        int i11 = ~i4;
        int i12 = ~(i11 | i);
        int i13 = (~(i10 | i4)) | i12;
        int i14 = (~(i4 | (~i))) | (~((~i10) | i11)) | i12;
        int i15 = i11 | i10 | i;
        int i16 = i10 + i + i5 + (1050315579 * i3) + (2086215248 * i2);
        int i17 = i16 * i16;
        int i18 = (i10 * (-1156115713)) + 1671168000 + ((-1156115713) * i) + ((-1856302338) * i13) + (i14 * 1856302338) + (1856302338 * i15) + (700186624 * i5) + ((-1303117824) * i3) + (314572800 * i2) + (431423488 * i17);
        int i19 = ((i10 * (-961373039)) - 1316831794) + (i * (-961373039)) + (i13 * (-990)) + (i14 * 990) + (i15 * 990) + (i5 * (-961372049)) + (i3 * 755842709) + (i2 * (-1858722640)) + (i17 * (-2040987648));
        int i20 = i18 + (i19 * i19 * 1361641472);
        if (i20 == 1) {
            return c(objArr);
        }
        if (i20 == 2) {
            int i21 = (h + 113) % 128;
            g = i21;
            h = (i21 + 103) % 128;
            return 1000L;
        }
        if (i20 != 3) {
            int i22 = h + 91;
            g = i22 % 128;
            return Integer.valueOf(i22 % 2 != 0 ? 6446 : 2000);
        }
        int i23 = (g + 9) % 128;
        h = i23;
        g = (i23 + 49) % 128;
        return Boolean.TRUE;
    }

    static void init$0() {
        $$a = new byte[]{102, -23, -93, -18};
        $$b = 11;
    }

    private static void l(String str, int i, Object[] objArr) throws Throwable {
        char[] charArray = str != null ? str.toCharArray() : str;
        com.e.b.k kVar = new com.e.b.k();
        char[] cArr = new char[charArray.length];
        int i2 = 0;
        kVar.c = 0;
        int i3 = 2;
        char[] cArr2 = new char[2];
        while (true) {
            int i4 = kVar.c;
            if (i4 >= charArray.length) {
                objArr[0] = new String(cArr, 0, i);
                return;
            }
            cArr2[i2] = charArray[i4];
            char c2 = 1;
            cArr2[1] = charArray[i4 + 1];
            $10 = ($11 + 15) % 128;
            int i5 = 58224;
            int i10 = i2;
            while (i10 < 16) {
                $10 = ($11 + 25) % 128;
                char c3 = cArr2[c2];
                char c4 = cArr2[i2];
                char c5 = c2;
                int i11 = i3;
                char[] cArr3 = cArr2;
                int i12 = (c4 + i5) ^ ((c4 << 4) + ((char) (((long) a) ^ (-6802317001536085062L))));
                int i13 = c4 >>> 5;
                try {
                    Object[] objArr2 = new Object[4];
                    objArr2[3] = Integer.valueOf(c);
                    objArr2[i11] = Integer.valueOf(i13);
                    objArr2[c5] = Integer.valueOf(i12);
                    objArr2[i2] = Integer.valueOf(c3);
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                    Class cls = Integer.TYPE;
                    if (objE == null) {
                        byte b = (byte) i2;
                        byte b2 = b;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(2000 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'), (TypedValue.complexToFraction(i2, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(i2, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 19, (char) (KeyEvent.getDeadChar(i2, i2) + 36921), -1173732311, false, $$c(b, b2, b2), new Class[]{cls, cls, cls, cls});
                    }
                    char cCharValue = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    cArr3[c5] = cCharValue;
                    char c10 = cArr3[i2];
                    int i14 = (cCharValue + i5) ^ ((cCharValue << 4) + ((char) (((long) e) ^ (-6802317001536085062L))));
                    int i15 = cCharValue >>> 5;
                    Object[] objArr3 = new Object[4];
                    objArr3[3] = Integer.valueOf(d);
                    objArr3[i11] = Integer.valueOf(i15);
                    objArr3[c5] = Integer.valueOf(i14);
                    objArr3[i2] = Integer.valueOf(c10);
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                    if (objE2 == null) {
                        int i16 = i2;
                        int offsetBefore = TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, i16) + 2001;
                        int keyRepeatDelay = 19 - (ViewConfiguration.getKeyRepeatDelay() >> 16);
                        char deadChar = (char) (KeyEvent.getDeadChar(i16, i16) + 36921);
                        byte b3 = (byte) i16;
                        byte b4 = b3;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(offsetBefore, keyRepeatDelay, deadChar, -1173732311, false, $$c(b3, b4, b4), new Class[]{cls, cls, cls, cls});
                    }
                    cArr3[0] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                    i5 -= 40503;
                    i10++;
                    c2 = c5;
                    i3 = i11;
                    cArr2 = cArr3;
                    i2 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            int i17 = i3;
            char[] cArr4 = cArr2;
            char c11 = c2;
            int i18 = kVar.c;
            cArr[i18] = cArr4[0];
            cArr[i18 + 1] = cArr4[c11];
            Object[] objArr4 = new Object[i17];
            objArr4[c11] = kVar;
            objArr4[0] = kVar;
            Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-295223994);
            if (objE3 == null) {
                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(872 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING), 16 - (ViewConfiguration.getFadingEdgeLength() >> 16), (char) (52121 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING)), 1208157279, false, "t", new Class[]{Object.class, Object.class});
            }
            ((Method) objE3).invoke(null, objArr4);
            i3 = i17;
            cArr2 = cArr4;
            i2 = 0;
        }
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.c.e.d
    @NotNull
    public final String a() throws Throwable {
        Object obj;
        int i = h + 27;
        g = i % 128;
        if (i % 2 != 0) {
            Object[] objArr = new Object[1];
            l("a\ud86fa\ud86f鉘飬듼\ue4b8\ue1f8චa\ud86fⅸꓑ\ue409䟼a\ud86f⠊膹a\ud86fⅸꓑa\ud86f咣偦ﮩꔓ퀓謤漛\ue765罾蹤", 30 / (ViewConfiguration.getScrollBarFadeDuration() % 48), objArr);
            obj = objArr[0];
        } else {
            Object[] objArr2 = new Object[1];
            l("a\ud86fa\ud86f鉘飬듼\ue4b8\ue1f8චa\ud86fⅸꓑ\ue409䟼a\ud86f⠊膹a\ud86fⅸꓑa\ud86f咣偦ﮩꔓ퀓謤漛\ue765罾蹤", 36 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), objArr2);
            obj = objArr2[0];
        }
        String strIntern = ((String) obj).intern();
        h = (g + 15) % 128;
        return strIntern;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.a.d
    public final boolean autoConnect() {
        int i = (g + 105) % 128;
        h = i;
        int i2 = i + 43;
        g = i2 % 128;
        if (i2 % 2 == 0) {
            return false;
        }
        throw null;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.c.e.d
    @NotNull
    public final String b() throws Throwable {
        Object obj;
        int i = g + 115;
        h = i % 128;
        if (i % 2 == 0) {
            Object[] objArr = new Object[1];
            l("a\ud86fa\ud86f㉝䂠꜔용\ue1f8චa\ud86fⅸꓑ\ue409䟼a\ud86f⠊膹a\ud86fⅸꓑa\ud86f감惶斅國", 66 / TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), objArr);
            obj = objArr[0];
        } else {
            Object[] objArr2 = new Object[1];
            l("a\ud86fa\ud86f㉝䂠꜔용\ue1f8චa\ud86fⅸꓑ\ue409䟼a\ud86f⠊膹a\ud86fⅸꓑa\ud86f감惶斅國", TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 30, objArr2);
            obj = objArr2[0];
        }
        return ((String) obj).intern();
    }

    @NotNull
    public final com.assaabloy.mobilekeys.api.ble.b.c.d.a.e c() {
        com.assaabloy.mobilekeys.api.ble.b.c.d.a.e eVar = new com.assaabloy.mobilekeys.api.ble.b.c.d.a.e(UUID.randomUUID(), new com.assaabloy.mobilekeys.api.ble.b.a.d.a.e(1, f(), -65, -65, -75, false, false, false, false, false, null, null, null, null, h()), ResidentOffersDataFactory.EMPTY_STRING, 0);
        int i = h + 33;
        g = i % 128;
        if (i % 2 == 0) {
            return eVar;
        }
        throw null;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.c.e.d
    @Nullable
    public final String d() {
        Object[] objArr = {this};
        int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
        int iNextInt = new Random().nextInt(2065759442);
        return (String) e(objArr, 137225734, new Random().nextInt(1154341318), (int) Process.getStartElapsedRealtime(), startElapsedRealtime, iNextInt, -137225733);
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.c.e.d
    public final int f() {
        int i = h + 125;
        g = i % 128;
        return i % 2 != 0 ? 19 : -39;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.c.e.d
    public final int g() {
        int i = g + 35;
        int i2 = i % 128;
        h = i2;
        int i3 = i % 2 == 0 ? 21176 : 302;
        int i4 = i2 + 27;
        g = i4 % 128;
        if (i4 % 2 == 0) {
            return i3;
        }
        throw null;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.a.d
    public final int getApduFragmentTimeout() {
        int i = h + 107;
        g = i % 128;
        return i % 2 != 0 ? 106 : 100;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.a.d
    public final int getApduTimeout() {
        int i = h + 61;
        g = i % 128;
        return i % 2 != 0 ? 364 : 500;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.a.d
    public final int getConnectionPriority() {
        int i = g + 37;
        h = i % 128;
        if (i % 2 != 0) {
            return 0;
        }
        throw null;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.a.d
    public final int getConnectionTimeout() {
        Object[] objArr = {this};
        int i = (int) Runtime.getRuntime().totalMemory();
        int i2 = (int) Runtime.getRuntime().totalMemory();
        return ((Integer) e(objArr, -864235911, (int) Runtime.getRuntime().totalMemory(), (int) Process.getStartUptimeMillis(), i, i2, 864235911)).intValue();
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.a.d
    public final int getDisconnectionTimeout() {
        h = (g + 75) % 128;
        return ReaderConnectionParams.DEFAULT_CONNECTION_TIMEOUT;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.a.d
    @NotNull
    public final byte[] getEotPayload() {
        byte[] bArr = new byte[0];
        h = (g + 81) % 128;
        return bArr;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.c.e.d
    @NotNull
    public final Set<OpeningType> h() {
        int i = g + 95;
        h = i % 128;
        if (i % 2 == 0) {
            SetsKt.setOf(OpeningType.PROXIMITY);
            throw null;
        }
        Set<OpeningType> of2 = SetsKt.setOf(OpeningType.PROXIMITY);
        int i2 = g + 67;
        h = i2 % 128;
        if (i2 % 2 != 0) {
            return of2;
        }
        throw null;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.c.e.d
    @NotNull
    public final String i() throws Throwable {
        g = (h + 63) % 128;
        Object[] objArr = new Object[1];
        l("a\ud86fa\ud86f\u1b4f碷উ\ue5d5\ue1f8චa\ud86fⅸꓑ\ue409䟼a\ud86f⠊膹a\ud86fⅸꓑa\ud86f감惶斅國", (Process.myTid() >> 22) + 30, objArr);
        String strIntern = ((String) objArr[0]).intern();
        int i = h + 81;
        g = i % 128;
        if (i % 2 == 0) {
            return strIntern;
        }
        throw null;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.c.e.d
    @NotNull
    public final List<Integer> j() {
        int i = (g + 75) % 128;
        h = i;
        List<Integer> list = this.b;
        int i2 = i + 109;
        g = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 47 / 0;
        }
        return list;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.c.e.d
    public final int k() {
        int i = (h + 123) % 128;
        g = i;
        int i2 = i + 69;
        h = i2 % 128;
        if (i2 % 2 != 0) {
            return 2;
        }
        throw null;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.c.e.d
    public final int m() {
        int i = h;
        int i2 = i + 101;
        g = i2 % 128;
        int i3 = i2 % 2 != 0 ? 4 : 2;
        int i4 = i + 23;
        g = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 62 / 0;
        }
        return i3;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.a.d
    public final int physicalFlags() {
        int i = (h + 79) % 128;
        g = i;
        h = (i + 45) % 128;
        return 0;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.a.d
    public final boolean shouldNegotiateMtu() {
        int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
        int iActiveCount = Thread.activeCount();
        return ((Boolean) e(new Object[]{this}, 263178759, (int) Process.getElapsedCpuTime(), Process.myUid(), startElapsedRealtime, iActiveCount, -263178756)).booleanValue();
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.a.d
    public final int transportFlags() {
        h = (g + 61) % 128;
        return 0;
    }

    private static /* synthetic */ Object c(Object[] objArr) {
        int i = g + 75;
        int i2 = i % 128;
        h = i2;
        if (i % 2 == 0) {
            throw null;
        }
        int i3 = i2 + 111;
        g = i3 % 128;
        if (i3 % 2 == 0) {
            return null;
        }
        throw null;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.c.e.d
    public final long e() {
        Object[] objArr = {this};
        int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
        int iMyPid = Process.myPid();
        return ((Long) e(objArr, 1618070012, new Random().nextInt(), Process.myUid(), iMaxMemory, iMyPid, -1618070010)).longValue();
    }
}
