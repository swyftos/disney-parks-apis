package com.assaabloy.seos.c.h;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.seos.access.crypto.EncryptionAlgorithm;
import com.assaabloy.seos.access.crypto.HashAlgorithm;
import com.assaabloy.seos.access.crypto.SymmetricKeyPair;
import com.assaabloy.seos.access.domain.AccessAdf;
import com.assaabloy.seos.access.domain.AdfAware;
import com.assaabloy.seos.access.domain.DataObject;
import com.assaabloy.seos.access.domain.DataObjectRaw;
import com.assaabloy.seos.access.domain.Diversifier;
import com.assaabloy.seos.access.domain.Oid;
import com.assaabloy.seos.access.domain.SeosInputStream;
import com.assaabloy.seos.access.domain.SeosObject;
import com.assaabloy.seos.access.domain.WritableSeosObject;
import com.assaabloy.seos.c.c.i;
import com.assaabloy.seos.c.j.d.c;
import com.assaabloy.seos.c.j.m;
import com.assaabloy.seos.c.j.r;
import com.assaabloy.seos.c.j.t;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.k;
import com.e.b.q;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;

/* JADX INFO: loaded from: classes13.dex */
public final class a {
    private static int b = 1;
    private static int c = 0;
    private static int g = 1;
    private static int h;
    private final boolean d;
    public static final a e = new a(false);
    public static final a a = new a(true);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class d {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        public static final d a;
        public static final d b;
        public static final d c;
        public static final d d;
        public static final d e;
        private static final /* synthetic */ d[] f;
        private static char g;
        private static char h;
        private static char i;
        private static char k;
        private static int l;
        private static long m;
        private static int n;
        private static int o;
        private static int t;
        public final String j;

        /* JADX WARN: Code duplicated, block: B:10:0x0020  */
        /* JADX WARN: Code duplicated, block: B:8:0x001a  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0020 -> B:11:0x0024). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0020
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(byte r6, byte r7, int r8) {
            /*
                int r6 = r6 + 4
                int r8 = 114 - r8
                byte[] r0 = com.assaabloy.seos.c.h.a.d.$$a
                int r7 = r7 * 4
                int r7 = r7 + 1
                byte[] r1 = new byte[r7]
                r2 = 0
                if (r0 != 0) goto L12
                r3 = r7
                r4 = r2
                goto L24
            L12:
                r3 = r2
            L13:
                int r4 = r3 + 1
                byte r5 = (byte) r8
                r1[r3] = r5
                if (r4 != r7) goto L20
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L20:
                int r6 = r6 + 1
                r3 = r0[r6]
            L24:
                int r8 = r8 + r3
                r3 = r4
                goto L13
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.h.a.d.$$c(byte, byte, int):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            o = 0;
            t = 1;
            l = 0;
            n = 1;
            c();
            Object[] objArr = new Object[1];
            p("텾駥羦袋\u086e\ud7fc\uf722Ṻ᧭ꎘ慪쐕", 11 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), objArr);
            String strIntern = ((String) objArr[0]).intern();
            Object[] objArr2 = new Object[1];
            p("諾\udebd↗涾쇌乐ቑ䱊茕ꄾ\uf214\uedf7\uf42aᝳ䢝뤇뮨ꊸ剺ꦅⲐ凗셎ꯓꓹ陊䓷梧訮亽\ud804㙀揋쏺攬⪱䝷愎ḁ⇟", MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 40, objArr2);
            d = new d(strIntern, 0, ((String) objArr2[0]).intern());
            Object[] objArr3 = new Object[1];
            p("塀弢堝퓻εᴋġ\ue18c䤩劽益옡", (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 11, objArr3);
            String strIntern2 = ((String) objArr3[0]).intern();
            Object[] objArr4 = new Object[1];
            p("塀弢ヘȨ猐ẋ櫚瑩ㅱ\uf3d5ᴟ룁腔承䓷梧訮亽茕ꄾ\ua97fﵪ둔ฎ\ud804㙀揋쏺囼귛ﲫਅ訮亽셎ꯓ뿴볂琭㴂澶\udaafࢦ\uedf0", ((byte) KeyEvent.getModifierMetaStateMask()) + 44, objArr4);
            b = new d(strIntern2, 1, ((String) objArr4[0]).intern());
            Object[] objArr5 = new Object[1];
            q("꠨ꡧ骆䢷\uf73e錑엕豙Ά틙ø쐌쟧⨘\ud82f糗輴扆", -TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'), objArr5);
            String strIntern3 = ((String) objArr5[0]).intern();
            Object[] objArr6 = new Object[1];
            q("订语妯홅㐗\u0de3偋ᦸ㰉ᇀ鸯冹\ue449\ue91a䚩\ue967겇ꅞລⅴ哅祤띾磆ᴑヲ缡낍앝袾➱졎趑䀮\ueffdT㖴ᠯ", 1 - (ViewConfiguration.getScrollBarSize() >> 8), objArr6);
            c = new d(strIntern3, 2, ((String) objArr6[0]).intern());
            Object[] objArr7 = new Object[1];
            q("赞贚륖\uef70퓮㓄ꖄ\uec12㫈\uf108ꜫꑕ\ue29f\u09d2翼ᲀ꩟䆚㞹퓈切馡蹱", View.resolveSizeAndState(0, 0, 0) + 1, objArr7);
            String strIntern4 = ((String) objArr7[0]).intern();
            Object[] objArr8 = new Object[1];
            q("㦰㧴韋쇸禎ᩬ菽쩋踆\udf95覣舌噑❏兴㪆ẓ漌ᤨ\uf287\ue6c3뜦ꂾꭳ꼍ﻥ梩挳睆䚽〶\u1bf9㾞踾\uf83b펼螰혶耆葫䱴᧱䯘㰥ᑶ憭Ꮖ\uf4f6\udcb3\ua97d\udb4b겶ꓩ\uf11d挐", 1 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), objArr8);
            a = new d(strIntern4, 3, ((String) objArr8[0]).intern());
            Object[] objArr9 = new Object[1];
            p("腜憋쎶\uedac駾썞\uecac챢\u086e\ud7fc흆햢益옡", 13 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), objArr9);
            String strIntern5 = ((String) objArr9[0]).intern();
            Object[] objArr10 = new Object[1];
            q("肢胣歨銍ڹ䤛舛쮩㜁⌬\udadc菼\uef5a\udba5Ȑ㬲Ꞌ鏠䨕\uf369忝䯊\uf38c\uaad8ᘂȔ㯌拒츚멟挏ᨓ蚛", 1 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0), objArr10);
            e = new d(strIntern5, 4, ((String) objArr10[0]).intern());
            f = d();
            t = (o + 87) % 128;
        }

        private d(String str, int i2, String str2) {
            super(str, i2);
            this.j = str2;
        }

        static void c() {
            h = (char) 2971;
            i = (char) 48667;
            g = (char) 57967;
            k = (char) 23219;
            m = 2569375074407106830L;
        }

        private static /* synthetic */ d[] d() {
            int i2 = (n + 63) % 128;
            l = i2;
            d[] dVarArr = {d, b, c, a, e};
            n = (i2 + 15) % 128;
            return dVarArr;
        }

        static void init$0() {
            $$a = new byte[]{117, -116, -123, 47};
            $$b = 187;
        }

        private static void p(String str, int i2, Object[] objArr) throws Throwable {
            char[] charArray;
            $11 = ($10 + 87) % 128;
            if (str != null) {
                charArray = str.toCharArray();
                $11 = ($10 + 119) % 128;
            } else {
                charArray = str;
            }
            char[] cArr = charArray;
            k kVar = new k();
            char[] cArr2 = new char[cArr.length];
            int i3 = 0;
            kVar.c = 0;
            int i4 = 2;
            char[] cArr3 = new char[2];
            while (true) {
                int i5 = kVar.c;
                if (i5 >= cArr.length) {
                    objArr[0] = new String(cArr2, 0, i2);
                    return;
                }
                $10 = ($11 + 77) % 128;
                cArr3[i3] = cArr[i5];
                char c2 = 1;
                cArr3[1] = cArr[i5 + 1];
                int i10 = 58224;
                int i11 = i3;
                while (i11 < 16) {
                    $10 = ($11 + 123) % 128;
                    char c3 = cArr3[c2];
                    char c4 = cArr3[i3];
                    char c5 = c2;
                    int i12 = i4;
                    char[] cArr4 = cArr3;
                    int i13 = (c4 + i10) ^ ((c4 << 4) + ((char) (((long) g) ^ (-6802317001536085062L))));
                    int i14 = c4 >>> 5;
                    try {
                        Object[] objArr2 = new Object[4];
                        objArr2[3] = Integer.valueOf(k);
                        objArr2[i12] = Integer.valueOf(i14);
                        objArr2[c5] = Integer.valueOf(i13);
                        objArr2[i3] = Integer.valueOf(c3);
                        Object objE = e.e(477003056);
                        Class cls = Integer.TYPE;
                        if (objE == null) {
                            byte b2 = (byte) (-1);
                            byte b3 = (byte) (b2 + 1);
                            objE = e.a(2001 - Color.red(i3), (ViewConfiguration.getScrollDefaultDelay() >> 16) + 19, (char) (MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 36922), -1173732311, false, $$c(b2, b3, b3), new Class[]{cls, cls, cls, cls});
                        }
                        char cCharValue = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                        cArr4[c5] = cCharValue;
                        char c10 = cArr4[i3];
                        int i15 = (cCharValue + i10) ^ ((cCharValue << 4) + ((char) (((long) h) ^ (-6802317001536085062L))));
                        int i16 = cCharValue >>> 5;
                        Object[] objArr3 = new Object[4];
                        objArr3[3] = Integer.valueOf(i);
                        objArr3[i12] = Integer.valueOf(i16);
                        objArr3[c5] = Integer.valueOf(i15);
                        objArr3[i3] = Integer.valueOf(c10);
                        Object objE2 = e.e(477003056);
                        if (objE2 == null) {
                            int i17 = i3;
                            byte b4 = (byte) (-1);
                            byte b5 = (byte) (b4 + 1);
                            objE2 = e.a(2001 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i17), 19 - Color.blue(i17), (char) (36920 - ImageFormat.getBitsPerPixel(i17)), -1173732311, false, $$c(b4, b5, b5), new Class[]{cls, cls, cls, cls});
                        }
                        cArr4[0] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                        i10 -= 40503;
                        i11++;
                        c2 = c5;
                        i4 = i12;
                        cArr3 = cArr4;
                        i3 = 0;
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                }
                int i18 = i4;
                char[] cArr5 = cArr3;
                char c11 = c2;
                int i19 = kVar.c;
                cArr2[i19] = cArr5[0];
                cArr2[i19 + 1] = cArr5[c11];
                Object[] objArr4 = new Object[i18];
                objArr4[c11] = kVar;
                objArr4[0] = kVar;
                Object objE3 = e.e(-295223994);
                if (objE3 == null) {
                    objE3 = e.a((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 872, 16 - Color.red(0), (char) (Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 52122), 1208157279, false, "t", new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
                i4 = i18;
                cArr3 = cArr5;
                i3 = 0;
            }
        }

        private static void q(String str, int i2, Object[] objArr) throws Throwable {
            $11 = ($10 + 115) % 128;
            char[] charArray = str != null ? str.toCharArray() : str;
            q qVar = new q();
            char[] cArrA = q.a(m ^ (-8505602535158831873L), charArray, i2);
            int i3 = 4;
            qVar.b = 4;
            while (true) {
                int i4 = qVar.b;
                if (i4 >= cArrA.length) {
                    objArr[0] = new String(cArrA, i3, cArrA.length - 4);
                    return;
                }
                $11 = ($10 + 15) % 128;
                int i5 = i4 - 4;
                qVar.e = i5;
                try {
                    Object[] objArr2 = {Long.valueOf(cArrA[i4] ^ cArrA[i4 % 4]), Long.valueOf(i5), Long.valueOf(m)};
                    Object objE = e.e(-783806121);
                    if (objE == null) {
                        int i10 = 1982 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                        int size = 19 - View.MeasureSpec.getSize(0);
                        char keyRepeatTimeout = (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16);
                        byte b2 = (byte) (-1);
                        byte b3 = (byte) (b2 + 1);
                        String str$$c = $$c(b2, b3, (byte) (b3 | 6));
                        Class cls = Long.TYPE;
                        objE = e.a(i10, size, keyRepeatTimeout, 1999382606, false, str$$c, new Class[]{cls, cls, cls});
                    }
                    cArrA[i4] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    Object[] objArr3 = {qVar, qVar};
                    Object objE2 = e.e(-113631497);
                    if (objE2 == null) {
                        byte b4 = (byte) (-1);
                        byte b5 = (byte) (b4 + 1);
                        objE2 = e.a((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 2079, TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 20, (char) (56878 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0)), 1600006126, false, $$c(b4, b5, (byte) (b5 | 7)), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE2).invoke(null, objArr3);
                    i3 = i3;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
        }

        public static d valueOf(String str) {
            int i2 = n + 99;
            l = i2 % 128;
            if (i2 % 2 != 0) {
                Enum.valueOf(d.class, str);
                throw null;
            }
            d dVar = (d) Enum.valueOf(d.class, str);
            int i3 = n + 97;
            l = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 92 / 0;
            }
            return dVar;
        }

        public static d[] values() throws CloneNotSupportedException {
            int i2 = n + 93;
            l = i2 % 128;
            if (i2 % 2 != 0) {
                f.clone();
                throw null;
            }
            d[] dVarArr = (d[]) f.clone();
            int i3 = n + 99;
            l = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 27 / 0;
            }
            return dVarArr;
        }
    }

    static {
        int i = g + 93;
        h = i % 128;
        if (i % 2 != 0) {
            int i2 = 77 / 0;
        }
    }

    private a(boolean z) {
        this.d = z;
    }

    private static /* synthetic */ Object a(Object[] objArr) {
        a aVar = (a) objArr[0];
        byte[] bArr = (byte[]) objArr[1];
        com.assaabloy.seos.c.c.a aVar2 = (com.assaabloy.seos.c.c.a) objArr[2];
        i iVar = (i) objArr[3];
        int i = c;
        int i2 = (((i & (-96)) | ((~i) & 95)) - (~(-(-((i & 95) << 1))))) - 1;
        b = i2 % 128;
        int i3 = i2 % 2;
        Object[] objArr2 = {aVar, bArr, aVar2, iVar, r.e()};
        int iUptimeMillis = (int) SystemClock.uptimeMillis();
        int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
        int iMyPid = Process.myPid();
        Thread threadCurrentThread = Thread.currentThread();
        if (i3 != 0) {
            return (m) c(iMaxMemory, threadCurrentThread.getPriority(), objArr2, iUptimeMillis, iMyPid, 2070661125, -2070661124);
        }
        throw null;
    }

    private static /* synthetic */ Object b(Object[] objArr) {
        com.assaabloy.seos.c.j.a.d dVar;
        Iterator<WritableSeosObject> it;
        com.assaabloy.seos.c.d.a aVar = (com.assaabloy.seos.c.d.a) objArr[0];
        int i = b;
        int i2 = i & 31;
        int i3 = i2 + ((i ^ 31) | i2);
        c = i3 % 128;
        if (i3 % 2 != 0) {
            int priority = Thread.currentThread().getPriority();
            dVar = (com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Runtime.getRuntime().totalMemory(), new Object[0], -599280738, 599280745, priority, Process.myUid(), (int) Process.getStartElapsedRealtime());
            it = aVar.getSeosObjects().values().iterator();
            int i4 = 96 / 0;
        } else {
            int priority2 = Thread.currentThread().getPriority();
            dVar = (com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Runtime.getRuntime().totalMemory(), new Object[0], -599280738, 599280745, priority2, Process.myUid(), (int) Process.getStartElapsedRealtime());
            it = aVar.getSeosObjects().values().iterator();
        }
        int i5 = c;
        int i10 = (i5 & (-80)) | ((~i5) & 79);
        int i11 = -(-((i5 & 79) << 1));
        int i12 = ((i10 | i11) << 1) - (i11 ^ i10);
        while (true) {
            b = i12 % 128;
            if (!it.hasNext()) {
                int priority3 = Thread.currentThread().getPriority();
                com.assaabloy.seos.c.j.a.d dVar2 = (com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Runtime.getRuntime().totalMemory(), new Object[0], -599280738, 599280745, priority3, Process.myUid(), (int) Process.getStartElapsedRealtime());
                int startUptimeMillis = (int) Process.getStartUptimeMillis();
                com.assaabloy.seos.c.j.a.d dVar3 = (com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a(new Random().nextInt(), new Object[]{dVar2, 97}, -2000334453, 2000334454, startUptimeMillis, Thread.activeCount(), (int) Runtime.getRuntime().freeMemory());
                int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
                Object[] objArr2 = {dVar3, Integer.valueOf(((Integer) com.assaabloy.seos.c.j.a.d.a(Thread.activeCount(), new Object[]{dVar}, 1817259787, -1817259781, iMaxMemory, (int) Runtime.getRuntime().freeMemory(), Process.myUid())).intValue()), 3};
                int iMyTid = Process.myTid();
                Object[] objArr3 = {(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Process.getStartUptimeMillis(), objArr2, -887943845, 887943853, iMyTid, (int) Process.getStartElapsedRealtime(), new Random().nextInt()), dVar};
                int startUptimeMillis2 = (int) Process.getStartUptimeMillis();
                int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
                int startUptimeMillis3 = (int) Process.getStartUptimeMillis();
                byte[] bArr = (byte[]) com.assaabloy.seos.c.j.a.d.a(startUptimeMillis3, new Object[]{dVar2}, 1453502828, -1453502824, iFreeMemory, (int) Process.getStartUptimeMillis(), Thread.currentThread().getPriority());
                b = (c + 51) % 128;
                return bArr;
            }
            int i13 = c;
            int i14 = i13 & 31;
            b = (i14 + ((i13 ^ 31) | i14)) % 128;
            WritableSeosObject next = it.next();
            if (next instanceof Oid) {
                int i15 = b;
                int i16 = i15 & 53;
                int i17 = (i15 | 53) & (~i16);
                int i18 = i16 << 1;
                int i19 = (i17 & i18) + (i17 | i18);
                c = i19 % 128;
                if (i19 % 2 != 0) {
                    Oid.stateAwareOid((Oid) next);
                    throw null;
                }
                next = Oid.stateAwareOid((Oid) next);
                int i20 = b;
                int i21 = (i20 & 118) + (i20 | 118);
                c = ((i21 ^ (-1)) + (i21 << 1)) % 128;
            }
            if (next instanceof AdfAware) {
                int i22 = c;
                int i23 = i22 & 121;
                int i24 = (i22 ^ 121) | i23;
                b = ((i23 & i24) + (i24 | i23)) % 128;
                ((AdfAware) next).writtenTo(aVar.oid(), aVar.diversifier(), EncryptionAlgorithm.AES_128, HashAlgorithm.SHA_256, 0);
                int i25 = b;
                int i26 = i25 & 111;
                c = (i26 + ((i25 ^ 111) | i26)) % 128;
            }
            Object[] objArr4 = {dVar, next.tlvEncode()};
            int i27 = (int) Runtime.getRuntime().totalMemory();
            int i28 = c;
            int i29 = ((i28 ^ 87) | (i28 & 87)) << 1;
            int i30 = -(((~i28) & 87) | (i28 & (-88)));
            i12 = (i29 ^ i30) + ((i30 & i29) << 1);
        }
    }

    public static /* synthetic */ Object c(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i10) {
        int i11 = ~i10;
        int i12 = ~i3;
        int i13 = (~(i11 | i12)) | (~(i11 | i5));
        int i14 = ~(i10 | i5);
        int i15 = ~i5;
        int i16 = (~(i3 | i11 | i15)) | i14;
        int i17 = i11 | (~(i12 | i15));
        int i18 = i10 + i5 + i + ((-1570926368) * i4) + ((-1409401439) * i2);
        int i19 = i18 * i18;
        int i20 = (((-543990125) * i10) - 657981440) + (821186744 * i5) + ((-1953193618) * i13) + ((-976596809) * i16) + (976596809 * i17) + (1797783552 * i) + (1124073472 * i4) + ((-332922880) * i2) + ((-1182662656) * i19);
        int i21 = (i10 * 1410161459) + 847508490 + (i5 * 1410159032) + (i13 * (-1618)) + (i16 * (-809)) + (i17 * 809) + (i * 1410159841) + (i4 * 1126552800) + (i2 * (-1948647807)) + (i19 * (-1287520256));
        int i22 = i20 + (i21 * i21 * (-1577189376));
        if (i22 != 1) {
            return i22 != 2 ? a(objArr) : b(objArr);
        }
        return e(objArr);
    }

    /* JADX WARN: Code duplicated, block: B:90:0x0373 A[Catch: Exception -> 0x04b3, TRY_ENTER, TRY_LEAVE, TryCatch #5 {Exception -> 0x04b3, blocks: (B:20:0x00d0, B:49:0x0186, B:51:0x018b, B:55:0x018f, B:66:0x02bc, B:69:0x02d7, B:70:0x02da, B:90:0x0373, B:91:0x0376, B:95:0x037a, B:110:0x0405, B:133:0x0490, B:134:0x0493, B:142:0x04b2, B:141:0x04af, B:22:0x00eb, B:26:0x0104, B:29:0x0114, B:32:0x012a, B:35:0x0140, B:39:0x015a, B:44:0x0169, B:46:0x0171, B:60:0x01aa, B:63:0x01c4, B:73:0x02dd, B:75:0x02ff, B:77:0x0318, B:82:0x0333, B:87:0x035f, B:85:0x034b, B:101:0x03b6, B:104:0x03c5, B:106:0x03d8, B:138:0x0498), top: B:154:0x00d0, inners: #1, #6 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x037a A[Catch: Exception -> 0x04b3, TRY_ENTER, TRY_LEAVE, TryCatch #5 {Exception -> 0x04b3, blocks: (B:20:0x00d0, B:49:0x0186, B:51:0x018b, B:55:0x018f, B:66:0x02bc, B:69:0x02d7, B:70:0x02da, B:90:0x0373, B:91:0x0376, B:95:0x037a, B:110:0x0405, B:133:0x0490, B:134:0x0493, B:142:0x04b2, B:141:0x04af, B:22:0x00eb, B:26:0x0104, B:29:0x0114, B:32:0x012a, B:35:0x0140, B:39:0x015a, B:44:0x0169, B:46:0x0171, B:60:0x01aa, B:63:0x01c4, B:73:0x02dd, B:75:0x02ff, B:77:0x0318, B:82:0x0333, B:87:0x035f, B:85:0x034b, B:101:0x03b6, B:104:0x03c5, B:106:0x03d8, B:138:0x0498), top: B:154:0x00d0, inners: #1, #6 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x03a1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:99:0x03a2  */
    private static /* synthetic */ Object e(Object[] objArr) throws Throwable {
        m mVarC;
        int i;
        int i2;
        a aVar = (a) objArr[0];
        byte[] bArr = (byte[]) objArr[1];
        com.assaabloy.seos.c.c.a aVar2 = (com.assaabloy.seos.c.c.a) objArr[2];
        i iVar = (i) objArr[3];
        r rVar = (r) objArr[4];
        ArrayList arrayList = new ArrayList();
        r<c.a> rVarD = c.d(bArr, 0);
        if (!rVarD.b()) {
            int i3 = c;
            int i4 = i3 & 91;
            b = (i4 + ((i3 ^ 91) | i4)) % 128;
            return m.c(d.d);
        }
        c.a aVarC = rVarD.c();
        if (aVarC.d != 97) {
            int i5 = b;
            int i10 = i5 & 79;
            int i11 = (i5 ^ 79) | i10;
            c = ((i10 ^ i11) + ((i11 & i10) << 1)) % 128;
            m mVarC2 = m.c(d.d);
            int i12 = b;
            c = (((i12 & (-6)) | ((~i12) & 5)) + ((i12 & 5) << 1)) % 128;
            return mVarC2;
        }
        int i13 = aVarC.e;
        if (i13 > bArr.length) {
            int i14 = c;
            int i15 = i14 | 3;
            b = ((i15 << 1) - ((~(i14 & 3)) & i15)) % 128;
            m mVarC3 = m.c(d.d);
            int i16 = b;
            int i17 = i16 ^ 3;
            int i18 = (i16 & 3) << 1;
            c = ((i17 & i18) + (i18 | i17)) % 128;
            return mVarC3;
        }
        int i19 = aVarC.b;
        int i20 = -aVarC.c;
        if (((((~i20) & i19) | ((~i19) & i20)) - (~((i20 & i19) << 1))) - 1 != 3) {
            int i21 = b;
            c = (((i21 ^ 59) - (~(-(-((i21 & 59) << 1))))) - 1) % 128;
            m mVarC4 = m.c(d.d);
            int i22 = b;
            int i23 = ((i22 & 92) + (i22 | 92)) - 1;
            c = i23 % 128;
            if (i23 % 2 != 0) {
                int i24 = 76 / 0;
            }
            return mVarC4;
        }
        try {
            SeosInputStream seosInputStreamE = t.e(new SeosInputStream(bArr, i19, i13, DataObject.Verifier.Asn1InputStream), (r<SymmetricKeyPair>) rVar, aVar2, iVar);
            int i25 = c;
            int i26 = i25 & 95;
            b = ((i26 - (~(-(-((i25 ^ 95) | i26))))) - 1) % 128;
            while (true) {
                try {
                    SeosObject object = seosInputStreamE.readObject();
                    if (object == null) {
                        int i27 = c;
                        int i28 = ((i27 | 43) << 1) - (i27 ^ 43);
                        b = i28 % 128;
                        if (i28 % 2 == 0) {
                            seosInputStreamE.close();
                            throw null;
                        }
                        seosInputStreamE.close();
                        if (arrayList.size() < 2) {
                            int i29 = c;
                            b = (((i29 | 53) << 1) - (i29 ^ 53)) % 128;
                            m mVarC5 = m.c(d.d);
                            int i30 = b + 55;
                            c = i30 % 128;
                            if (i30 % 2 == 0) {
                                return mVarC5;
                            }
                            throw null;
                        }
                        if (!(arrayList.get(0) instanceof Oid)) {
                            b = (c + 91) % 128;
                            return m.c(d.b);
                        }
                        if (!(arrayList.get(1) instanceof Diversifier)) {
                            int i31 = b;
                            int i32 = (i31 & (-40)) | ((~i31) & 39);
                            int i33 = (i31 & 39) << 1;
                            int i34 = (i32 & i33) + (i33 | i32);
                            c = i34 % 128;
                            if (i34 % 2 == 0) {
                                return m.c(d.a);
                            }
                            m.c(d.a);
                            throw null;
                        }
                        m mVarB = m.b(new AccessAdf(arrayList));
                        int i35 = b;
                        int i36 = i35 & 47;
                        int i37 = (i35 | 47) & (~i36);
                        int i38 = i36 << 1;
                        int i39 = ((i37 | i38) << 1) - (i37 ^ i38);
                        c = i39 % 128;
                        if (i39 % 2 == 0) {
                            return mVarB;
                        }
                        throw null;
                    }
                    int i40 = c;
                    int i41 = i40 | 15;
                    b = (((i41 << 1) - (~(-(i41 & (~(i40 & 15)))))) - 1) % 128;
                    if (object instanceof Oid) {
                        int i42 = i40 & 97;
                        b = ((i42 - (~((i40 ^ 97) | i42))) - 1) % 128;
                        Oid oid = (Oid) object;
                        if (arrayList.isEmpty()) {
                            int i43 = c;
                            int i44 = (((i43 ^ 32) + ((i43 & 32) << 1)) - 1) % 128;
                            b = i44;
                            if (aVar.d) {
                                c = ((((i44 | 125) << 1) - (~(-(((~i44) & 125) | (i44 & (-126)))))) - 1) % 128;
                                if (oid.oidState() == Oid.State.ENABLED) {
                                    int i45 = b;
                                    int i46 = i45 & 91;
                                    int i47 = i45 | 91;
                                    int i48 = (i46 ^ i47) + ((i47 & i46) << 1);
                                    c = i48 % 128;
                                    if (i48 % 2 != 0) {
                                        int i49 = 34 / 0;
                                        if (oid.oidType() != Oid.Type.FULL) {
                                        }
                                    } else if (oid.oidType() != Oid.Type.FULL) {
                                    }
                                }
                                m mVarC6 = m.c(d.c);
                                int i50 = (-2) - ((c + 60) ^ (-1));
                                b = i50 % 128;
                                if (i50 % 2 == 0) {
                                    seosInputStreamE.close();
                                    int i51 = 46 / 0;
                                } else {
                                    seosInputStreamE.close();
                                }
                                int i52 = c;
                                int i53 = i52 ^ 65;
                                int i54 = ((i52 & 65) | i53) << 1;
                                int i55 = -i53;
                                int i56 = ((i54 | i55) << 1) - (i54 ^ i55);
                                b = i56 % 128;
                                if (i56 % 2 != 0) {
                                    return mVarC6;
                                }
                                throw null;
                            }
                        } else {
                            if (oid.oidState() == Oid.State.ENABLED) {
                                int i57 = c;
                                int i58 = i57 & 105;
                                b = ((((i57 | 105) & (~i58)) - (~(-(-(i58 << 1))))) - 1) % 128;
                                m mVarC7 = m.c(d.e);
                                int priority = Thread.currentThread().getPriority();
                                int i59 = ~priority;
                                int i60 = 1934504683 & i59;
                                int i61 = ~(((1934504683 | i59) & (~i60)) | i60);
                                int i62 = 202476564 & i61;
                                int i63 = (((i61 | 202476564) & (~i62)) | i62) * 168;
                                int i64 = 1194787681 & i63;
                                int i65 = (i64 - (~((i63 ^ 1194787681) | i64))) - 1;
                                int i66 = -(-((~((-202476565) | priority)) * 168));
                                int i67 = (i65 & i66) + (i66 | i65);
                                int i68 = (~priority) & (i59 | priority);
                                int i69 = (-2081660470) & i68;
                                int i70 = (i68 | (-2081660470)) & (~i69);
                                int i71 = ~((i70 & i69) | (i70 ^ i69));
                                int i72 = i71 & 1879183905;
                                int i73 = (i71 | 1879183905) & (~i72);
                                int i74 = (i73 & i72) | (i73 ^ i72);
                                int i75 = (i59 & 2136981247) | ((-2136981248) & priority);
                                int i76 = priority & 2136981247;
                                int i77 = ~((i76 & i75) | (i75 ^ i76));
                                int i78 = i74 & i77;
                                int i79 = (((i77 | i74) & (~i78)) | i78) * 168;
                                int i80 = i67 | i79;
                                int i81 = i80 << 1;
                                int i82 = -((~(i79 & i67)) & i80);
                                int i83 = (i81 & i82) + (i82 | i81);
                                int elapsedCpuTime = (int) Process.getElapsedCpuTime();
                                int i84 = -(~(-(-(((elapsedCpuTime ^ (-2128213245)) | (elapsedCpuTime & (-2128213245))) * 988))));
                                int i85 = ((818915615 | i84) << 1) - (i84 ^ 818915615);
                                int i86 = (i85 ^ (-1)) + (i85 << 1);
                                int i87 = ~elapsedCpuTime;
                                int i88 = (1859777636 & i87) | ((~i87) & (-1859777637));
                                int i89 = i87 & (-1859777637);
                                int i90 = (i89 & i88) | (i88 ^ i89);
                                int i91 = (i90 | (~i90)) & (~i90);
                                int i92 = ((i91 & 1208049732) | (1208049732 ^ i91)) * (-1976);
                                int i93 = (((i86 ^ i92) | (i86 & i92)) << 1) - (((~i86) & i92) | ((~i92) & i86));
                                int i94 = ~elapsedCpuTime;
                                int i95 = ((-1476485341) & i94) | (elapsedCpuTime & 1476485340);
                                int i96 = elapsedCpuTime & (-1476485341);
                                int i97 = ~((i96 & i95) | (i95 ^ i96));
                                int i98 = (i97 & (-2128213245)) | ((-2128213245) ^ i97);
                                int i99 = i94 ^ 1476485340;
                                int i100 = i94 & 1476485340;
                                int i101 = ~((i99 & i100) | (i99 ^ i100));
                                int i102 = i98 & i101;
                                int i103 = (i98 | i101) & (~i102);
                                int i104 = -(-(((i103 & i102) | (i103 ^ i102)) * 988));
                                int i105 = i93 & i104;
                                if (i83 <= ((i104 | i93) & (~i105)) + (i105 << 1)) {
                                    seosInputStreamE.close();
                                    throw null;
                                }
                                seosInputStreamE.close();
                                int i106 = b;
                                int i107 = ((i106 ^ 89) | (i106 & 89)) << 1;
                                int i108 = -(((~i106) & 89) | (i106 & (-90)));
                                c = ((i107 & i108) + (i108 | i107)) % 128;
                                return mVarC7;
                            }
                            Oid oidStateAwareOid = Oid.stateAwareOid(oid);
                            DataObject dataObject = new DataObject(oidStateAwareOid.seosTag(), oidStateAwareOid.seosData());
                            int i109 = b;
                            c = ((-2) - (((i109 ^ 82) + ((i109 & 82) << 1)) ^ (-1))) % 128;
                            object = dataObject;
                        }
                    }
                    Iterator it = arrayList.iterator();
                    int i110 = b;
                    int i111 = (i110 & (-82)) | ((~i110) & 81);
                    int i112 = -(-((i110 & 81) << 1));
                    c = ((i111 & i112) + (i112 | i111)) % 128;
                    while (true) {
                        if (it.hasNext()) {
                            int i113 = c;
                            int i114 = i113 & 5;
                            int i115 = (i113 ^ 5) | i114;
                            int i116 = (i114 ^ i115) + ((i115 & i114) << 1);
                            b = i116 % 128;
                            if (i116 % 2 == 0) {
                                int i117 = 96 / 0;
                                if (((WritableSeosObject) it.next()).seosTag().equals(object.seosTag())) {
                                    mVarC = m.c(d.e);
                                    int i118 = c;
                                    i = (i118 & 107) + (i118 | 107);
                                    b = i % 128;
                                    if (i % 2 == 0) {
                                        seosInputStreamE.close();
                                        int i119 = 73 / 0;
                                    } else {
                                        seosInputStreamE.close();
                                    }
                                    int i120 = c;
                                    int i121 = i120 & 111;
                                    int i122 = ((i120 ^ 111) | i121) << 1;
                                    int i123 = -((i120 | 111) & (~i121));
                                    int i124 = (((i122 | i123) << 1) - (i123 ^ i122)) % 128;
                                    b = i124;
                                    i2 = ((i124 & 33) - (~(i124 | 33))) - 1;
                                    c = i2 % 128;
                                    if (i2 % 2 == 0) {
                                        return mVarC;
                                    }
                                    throw null;
                                }
                                int i125 = b;
                                int i126 = i125 & 55;
                                int i127 = (i125 | 55) & (~i126);
                                int i128 = i126 << 1;
                                c = ((i127 & i128) + (i127 | i128)) % 128;
                            } else {
                                if (((WritableSeosObject) it.next()).seosTag().equals(object.seosTag())) {
                                    mVarC = m.c(d.e);
                                    int i1110 = c;
                                    i = (i1110 & 107) + (i1110 | 107);
                                    b = i % 128;
                                    if (i % 2 == 0) {
                                        seosInputStreamE.close();
                                        int i1111 = 73 / 0;
                                    } else {
                                        seosInputStreamE.close();
                                    }
                                    int i129 = c;
                                    int i1210 = i129 & 111;
                                    int i1211 = ((i129 ^ 111) | i1210) << 1;
                                    int i1212 = -((i129 | 111) & (~i1210));
                                    int i1213 = (((i1211 | i1212) << 1) - (i1212 ^ i1211)) % 128;
                                    b = i1213;
                                    i2 = ((i1213 & 33) - (~(i1213 | 33))) - 1;
                                    c = i2 % 128;
                                    if (i2 % 2 == 0) {
                                        return mVarC;
                                    }
                                    throw null;
                                }
                                int i1214 = b;
                                int i1215 = i1214 & 55;
                                int i1216 = (i1214 | 55) & (~i1215);
                                int i1217 = i1215 << 1;
                                c = ((i1216 & i1217) + (i1216 | i1217)) % 128;
                            }
                        } else if (object instanceof WritableSeosObject) {
                            int i130 = b;
                            c = (((i130 | 73) << 1) - (i130 ^ 73)) % 128;
                            arrayList.add((WritableSeosObject) object);
                            int i131 = c;
                            b = ((i131 ^ 67) + ((i131 & 67) << 1)) % 128;
                        } else {
                            arrayList.add(new DataObjectRaw(object.seosTag(), object.seosData()));
                            int i132 = c;
                            b = (((i132 | 49) << 1) - (i132 ^ 49)) % 128;
                        }
                    }
                } catch (Throwable th2) {
                    if (seosInputStreamE != null) {
                        try {
                            seosInputStreamE.close();
                            int i133 = b;
                            int i134 = i133 & 119;
                            int i135 = -(-(i133 | 119));
                            c = (((i134 | i135) << 1) - (i135 ^ i134)) % 128;
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                    }
                    throw th2;
                }
            }
        } catch (Exception unused) {
            return m.c(d.d);
        }
    }

    public static byte[] a(com.assaabloy.seos.c.d.a aVar) {
        Object[] objArr = {aVar};
        int iMyPid = Process.myPid();
        return (byte[]) c((int) Process.getStartElapsedRealtime(), (int) Runtime.getRuntime().maxMemory(), objArr, iMyPid, Thread.currentThread().getPriority(), -525192764, 525192766);
    }

    public final m<d, com.assaabloy.seos.c.d.a> b(byte[] bArr, com.assaabloy.seos.c.c.a aVar, i iVar) {
        Object[] objArr = {this, bArr, aVar, iVar};
        int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
        return (m) c((int) Runtime.getRuntime().freeMemory(), (int) Runtime.getRuntime().freeMemory(), objArr, iFreeMemory, new Random().nextInt(232289259), 953669768, -953669768);
    }

    public final m<d, com.assaabloy.seos.c.d.a> e(byte[] bArr, com.assaabloy.seos.c.c.a aVar, i iVar, r<SymmetricKeyPair> rVar) {
        Object[] objArr = {this, bArr, aVar, iVar, rVar};
        int iUptimeMillis = (int) SystemClock.uptimeMillis();
        return (m) c((int) Runtime.getRuntime().maxMemory(), Thread.currentThread().getPriority(), objArr, iUptimeMillis, Process.myPid(), 2070661125, -2070661124);
    }
}
