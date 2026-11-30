package com.assaabloy.mobilekeys.api.internal.readback;

import android.graphics.Color;
import android.os.SystemClock;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.assaabloy.mobilekeys.api.MobileKeysCallback;
import com.assaabloy.mobilekeys.api.MobileKeysException;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.k;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public class b implements MobileKeysCallback, com.assaabloy.mobilekeys.api.internal.c.a {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static final Log4KeysLogger b;
    private static char f;
    private static char g;
    private static char h;
    private static char i;
    private static int j;
    private static int k;
    private static int n;
    private static int o;
    private long a = 0;
    private final com.assaabloy.mobilekeys.api.internal.d.d c;
    private final com.assaabloy.mobilekeys.api.internal.c.c d;
    private final com.assaabloy.mobilekeys.api.internal.l.e.a e;

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(int r6, byte r7, byte r8) {
        /*
            int r8 = r8 * 4
            int r0 = r8 + 1
            int r6 = r6 * 4
            int r6 = r6 + 114
            int r7 = r7 * 4
            int r7 = r7 + 4
            byte[] r1 = com.assaabloy.mobilekeys.api.internal.readback.b.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L17
            r3 = r1
            r4 = r2
            r1 = r7
            goto L2b
        L17:
            r3 = r2
        L18:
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
            int r7 = r1 + 1
            r1 = r3
            r3 = r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.readback.b.$$c(int, byte, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        o = 0;
        n = 1;
        j = 0;
        k = 1;
        c();
        Intrinsics.checkNotNullParameter(b.class, ResidentOffersDataFactory.EMPTY_STRING);
        try {
            Object[] objArr = {b.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            if (objE == null) {
                objE = com.assaabloy.mobilekeys.api.internal.e.a(704 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 42, (char) (View.resolveSize(0, 0) + 4770), -1006623861, false, "b", new Class[]{Class.class});
            }
            b = (Log4KeysLogger) ((Method) objE).invoke(null, objArr);
            int i2 = n + 29;
            o = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    public b(com.assaabloy.mobilekeys.api.internal.d.d dVar, com.assaabloy.mobilekeys.api.internal.c.c cVar, com.assaabloy.mobilekeys.api.internal.l.e.a aVar) {
        this.c = dVar;
        this.d = cVar;
        this.e = aVar;
    }

    static void c() {
        h = (char) 18814;
        g = (char) 46009;
        i = (char) 56246;
        f = (char) 10837;
    }

    private void d() throws Throwable {
        k = (j + 97) % 128;
        if (this.d.d()) {
            k = (j + 71) % 128;
            i();
            return;
        }
        Log4KeysLogger log4KeysLogger = b;
        Object[] objArr = new Object[1];
        l("괿餈ﳷ䖋섳|愤ꃌ\uefb9진㭌놹鱈螗탬ꚰ됃둂錃０쉭\uf39d랅\uf22d꧳恵ᜩ岟\uef5f〽筭䕏汫㏋\ue716瀖㸅顫㌱\udff6ꬩ⩈隈ᗋ錃０쎜㳶筭䕏留鯍섳|Ḭː䕕֩龵摞猪伪닇冓\uf8ca钡", (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 65, objArr);
        log4KeysLogger.debug(((String) objArr[0]).intern());
        this.d.d(this);
    }

    private static long g() {
        j = (k + 125) % 128;
        long jCurrentTimeMillis = System.currentTimeMillis();
        k = (j + 57) % 128;
        return jCurrentTimeMillis;
    }

    private void i() throws Throwable {
        try {
            this.a = g();
            this.c.b(new e(this.e, this));
            k = (j + 113) % 128;
        } catch (Exception e) {
            this.a = 0L;
            Log4KeysLogger log4KeysLogger = b;
            Object[] objArr = new Object[1];
            l("渋আ閊퉠耈\uf785㒁렋챴㢥⺣檹砚ꦨ翹ꑓ쎜㳶봆\uf0a1ꃇ襩싖튤ֶ㚂⺣檹暫\ueaae⦕뭃쎜㳶筭䕏汫㏋\ue716瀖㸅顫㌱\udff6愤ꃌꉭ\ue3aa뮼鳮", 50 - Color.green(0), objArr);
            log4KeysLogger.error(((String) objArr[0]).intern(), (Throwable) e);
        }
    }

    static void init$0() {
        $$a = new byte[]{123, 88, -28, 122};
        $$b = 235;
    }

    private boolean j() {
        k = (j + 103) % 128;
        if (g() - this.a < 5000) {
            k = (j + 101) % 128;
            return true;
        }
        int i2 = k + 47;
        j = i2 % 128;
        if (i2 % 2 == 0) {
            return false;
        }
        throw null;
    }

    private static void l(String str, int i2, Object[] objArr) throws Throwable {
        char[] charArray;
        char c = 3;
        int i3 = $11 + 3;
        int i4 = i3 % 128;
        $10 = i4;
        int i5 = 2;
        if (i3 % 2 != 0) {
            throw null;
        }
        if (str != null) {
            int i10 = i4 + 47;
            $11 = i10 % 128;
            if (i10 % 2 == 0) {
                charArray = str.toCharArray();
                int i11 = 5 / 0;
            } else {
                charArray = str.toCharArray();
            }
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        k kVar = new k();
        char[] cArr2 = new char[cArr.length];
        kVar.c = 0;
        char[] cArr3 = new char[2];
        while (true) {
            int i12 = kVar.c;
            if (i12 >= cArr.length) {
                objArr[0] = new String(cArr2, 0, i2);
                return;
            }
            cArr3[0] = cArr[i12];
            char c2 = 1;
            cArr3[1] = cArr[i12 + 1];
            int i13 = 58224;
            int i14 = 0;
            while (i14 < 16) {
                $10 = ($11 + 39) % 128;
                char c3 = cArr3[c2];
                char c4 = cArr3[0];
                char c5 = c;
                char c10 = c2;
                int i15 = i14;
                int i16 = (c4 + i13) ^ ((c4 << 4) + ((char) (((long) i) ^ (-6802317001536085062L))));
                int i17 = c4 >>> 5;
                try {
                    Object[] objArr2 = new Object[4];
                    objArr2[c5] = Integer.valueOf(f);
                    objArr2[i5] = Integer.valueOf(i17);
                    objArr2[c10] = Integer.valueOf(i16);
                    objArr2[0] = Integer.valueOf(c3);
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                    Class cls = Integer.TYPE;
                    if (objE == null) {
                        byte b2 = (byte) 0;
                        byte b3 = b2;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(((byte) KeyEvent.getModifierMetaStateMask()) + 2002, View.MeasureSpec.makeMeasureSpec(0, 0) + 19, (char) (36922 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))), -1173732311, false, $$c(b2, b3, b3), new Class[]{cls, cls, cls, cls});
                    }
                    char cCharValue = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    cArr3[c10] = cCharValue;
                    char c11 = cArr3[0];
                    int i18 = (cCharValue + i13) ^ ((cCharValue << 4) + ((char) (((long) h) ^ (-6802317001536085062L))));
                    int i19 = cCharValue >>> 5;
                    Object[] objArr3 = new Object[4];
                    objArr3[c5] = Integer.valueOf(g);
                    objArr3[i5] = Integer.valueOf(i19);
                    objArr3[c10] = Integer.valueOf(i18);
                    objArr3[0] = Integer.valueOf(c11);
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                    if (objE2 == null) {
                        byte b4 = (byte) 0;
                        byte b5 = b4;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(2001 - (ViewConfiguration.getPressedStateDuration() >> 16), (-16777197) - Color.rgb(0, 0, 0), (char) (36920 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING)), -1173732311, false, $$c(b4, b5, b5), new Class[]{cls, cls, cls, cls});
                    }
                    cArr3[0] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                    i13 -= 40503;
                    i14 = i15 + 1;
                    c2 = c10;
                    c = c5;
                    i5 = i5;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            char c12 = c;
            int i20 = i5;
            char c13 = c2;
            int i21 = kVar.c;
            cArr2[i21] = cArr3[0];
            cArr2[i21 + 1] = cArr3[c13];
            Object[] objArr4 = new Object[i20];
            objArr4[c13] = kVar;
            objArr4[0] = kVar;
            Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-295223994);
            if (objE3 == null) {
                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(873 - (ViewConfiguration.getKeyRepeatDelay() >> 16), 16 - View.resolveSizeAndState(0, 0, 0), (char) (52122 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))), 1208157279, false, "t", new Class[]{Object.class, Object.class});
            }
            ((Method) objE3).invoke(null, objArr4);
            i5 = i20;
            c = c12;
        }
    }

    public final void a() throws Throwable {
        Log4KeysLogger log4KeysLogger;
        Object obj;
        int i2 = j + 73;
        k = i2 % 128;
        if (i2 % 2 == 0) {
            log4KeysLogger = b;
            Object[] objArr = new Object[1];
            l("Ꙑࣻ阭ꞎᜩ岟涋苳筭䕏汫㏋\ue716瀖㸅顫㌱\udff6愤ꃌ쓂ᙊ躓\uf04d踡挐䙪\ue916뚰뙾啊蠢", 35 - Color.red(1), objArr);
            obj = objArr[0];
        } else {
            log4KeysLogger = b;
            Object[] objArr2 = new Object[1];
            l("Ꙑࣻ阭ꞎᜩ岟涋苳筭䕏汫㏋\ue716瀖㸅顫㌱\udff6愤ꃌ쓂ᙊ躓\uf04d踡挐䙪\ue916뚰뙾啊蠢", 31 - Color.red(0), objArr2);
            obj = objArr2[0];
        }
        log4KeysLogger.debug(((String) obj).intern());
        d();
    }

    public final void b() throws Throwable {
        Log4KeysLogger log4KeysLogger;
        Object obj;
        if (j()) {
            Log4KeysLogger log4KeysLogger2 = b;
            Object[] objArr = new Object[1];
            l("\ue0a0ῤ⡭ừꅆ쭂כֿ杻䟽\ue389㓍矕篕㩿㊟䲢ᩛ\udeea\ue716瀖ే⏑\ue245\uedf6\udab8柾챴㢥\udf36鋑챴㢥汫㏋烙\ue7c9龈熖賟艪濫쭊ퟮ鬒儒灲섳|᳅㒀妉զ", 52 - (ViewConfiguration.getTapTimeout() >> 16), objArr);
            log4KeysLogger2.debug(((String) objArr[0]).intern());
            int i2 = k + 11;
            j = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
            return;
        }
        int i3 = k + 93;
        j = i3 % 128;
        if (i3 % 2 != 0) {
            log4KeysLogger = b;
            Object[] objArr2 = new Object[1];
            l("Ꙑࣻ阭ꞎᜩ岟涋苳筭䕏⺣檹旅隷灣뷺汫㏋\ue716瀖㸅顫㌱\udff6\uf50d舃", View.combineMeasuredStates(0, 0) * 19, objArr2);
            obj = objArr2[0];
        } else {
            log4KeysLogger = b;
            Object[] objArr3 = new Object[1];
            l("Ꙑࣻ阭ꞎᜩ岟涋苳筭䕏⺣檹旅隷灣뷺汫㏋\ue716瀖㸅顫㌱\udff6\uf50d舃", View.combineMeasuredStates(0, 0) + 25, objArr3);
            obj = objArr3[0];
        }
        log4KeysLogger.debug(((String) obj).intern());
        d();
    }

    @Override // com.assaabloy.mobilekeys.api.internal.c.a
    public final void e() throws Throwable {
        Log4KeysLogger log4KeysLogger;
        Object obj;
        int i2 = k + 1;
        j = i2 % 128;
        if (i2 % 2 != 0) {
            log4KeysLogger = b;
            Object[] objArr = new Object[1];
            l("괿餈ﳷ䖋섳|愤ꃌ\u1c8c纙ゞ낲躓\uf04d㊟䲢黋칄㺩阎-ࠇֶ㚂짏垇\uf226\uf3af䅇皚섳|挓\ue537筭䕏汫㏋\ue716瀖㸅顫㌱\udff6ꬩ⩈", (ViewConfiguration.getMaximumDrawingCacheSize() / 120) + 40, objArr);
            obj = objArr[0];
        } else {
            log4KeysLogger = b;
            Object[] objArr2 = new Object[1];
            l("괿餈ﳷ䖋섳|愤ꃌ\u1c8c纙ゞ낲躓\uf04d㊟䲢黋칄㺩阎-ࠇֶ㚂짏垇\uf226\uf3af䅇皚섳|挓\ue537筭䕏汫㏋\ue716瀖㸅顫㌱\udff6ꬩ⩈", (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 46, objArr2);
            obj = objArr2[0];
        }
        log4KeysLogger.debug(((String) obj).intern());
        i();
        this.d.a();
    }

    @Override // com.assaabloy.mobilekeys.api.MobileKeysCallback
    public void handleMobileKeysTransactionCompleted() throws Throwable {
        Log4KeysLogger log4KeysLogger;
        Object obj;
        int i2 = j + 49;
        k = i2 % 128;
        if (i2 % 2 == 0) {
            log4KeysLogger = b;
            Object[] objArr = new Object[1];
            l("혻茸䟽\ue389㓍矕篕㩿䁄忘謰竡뵬焨䕕֩챴㢥", (ViewConfiguration.getJumpTapTimeout() >>> 105) + 16, objArr);
            obj = objArr[0];
        } else {
            log4KeysLogger = b;
            Object[] objArr2 = new Object[1];
            l("혻茸䟽\ue389㓍矕篕㩿䁄忘謰竡뵬焨䕕֩챴㢥", (ViewConfiguration.getJumpTapTimeout() >> 16) + 18, objArr2);
            obj = objArr2[0];
        }
        log4KeysLogger.debug(((String) obj).intern());
    }

    @Override // com.assaabloy.mobilekeys.api.MobileKeysCallback
    public void handleMobileKeysTransactionFailed(MobileKeysException mobileKeysException) throws Throwable {
        Log4KeysLogger log4KeysLogger;
        Object obj;
        int i2 = k + 7;
        j = i2 % 128;
        if (i2 % 2 != 0) {
            log4KeysLogger = b;
            Object[] objArr = new Object[1];
            l("혻茸䟽\ue389㓍矕篕㩿留鯍錃０ֶ㚂萷\uf09e", 45 / (SystemClock.elapsedRealtimeNanos() > 1L ? 1 : (SystemClock.elapsedRealtimeNanos() == 1L ? 0 : -1)), objArr);
            obj = objArr[0];
        } else {
            log4KeysLogger = b;
            Object[] objArr2 = new Object[1];
            l("혻茸䟽\ue389㓍矕篕㩿留鯍錃０ֶ㚂萷\uf09e", 16 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), objArr2);
            obj = objArr2[0];
        }
        log4KeysLogger.warn(((String) obj).intern(), (Throwable) mobileKeysException);
        int i3 = k + 73;
        j = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 24 / 0;
        }
    }
}
