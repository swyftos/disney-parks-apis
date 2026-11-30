package com.assaabloy.mobilekeys.api.internal.f;

import android.graphics.Color;
import android.os.Process;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import com.assaabloy.mobilekeys.api.MobileKeysApiAdditionalErrorCode;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.mobilekeys.api.internal.InternalErrorCode;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.q;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class d implements com.assaabloy.mobilekeys.api.internal.q.e.d {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int a;
    private static int c;
    private static long d;

    @NotNull
    private final com.assaabloy.mobilekeys.api.internal.b.a b;

    @NotNull
    private final Log4KeysLogger e;

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x0030). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(int r6, byte r7, short r8) {
        /*
            int r8 = r8 * 4
            int r0 = 1 - r8
            int r7 = r7 * 2
            int r7 = 4 - r7
            int r6 = 108 - r6
            byte[] r1 = com.assaabloy.mobilekeys.api.internal.f.d.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            int r8 = 0 - r8
            if (r1 != 0) goto L17
            r3 = r1
            r4 = r2
            r1 = r7
            goto L30
        L17:
            r3 = r7
            r7 = r6
            r6 = r3
            r3 = r2
        L1b:
            byte r4 = (byte) r7
            r0[r3] = r4
            if (r3 != r8) goto L26
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L26:
            r4 = r1[r6]
            int r3 = r3 + 1
            r5 = r7
            r7 = r6
            r6 = r4
            r4 = r3
            r3 = r1
            r1 = r5
        L30:
            int r7 = r7 + 1
            int r6 = -r6
            int r6 = r6 + r1
            r1 = r7
            r7 = r6
            r6 = r1
            r1 = r3
            r3 = r4
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.f.d.$$c(int, byte, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        a = 0;
        c = 1;
        d = -8245072565673221519L;
    }

    public d(@NotNull com.assaabloy.mobilekeys.api.internal.b.a aVar) throws Throwable {
        Intrinsics.checkNotNullParameter(aVar, ResidentOffersDataFactory.EMPTY_STRING);
        this.b = aVar;
        try {
            Object[] objArr = {d.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            this.e = (Log4KeysLogger) ((Method) (objE == null ? com.assaabloy.mobilekeys.api.internal.e.a(((Process.getThreadPriority(0) + 20) >> 6) + 704, 42 - (KeyEvent.getMaxKeyCode() >> 16), (char) ((ViewConfiguration.getDoubleTapTimeout() >> 16) + 4770), -1006623861, false, "b", new Class[]{Class.class}) : objE)).invoke(null, objArr);
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    private static void f(String str, int i, Object[] objArr) throws Throwable {
        char[] charArray;
        char c2 = 1;
        if (str != null) {
            $11 = ($10 + 1) % 128;
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        q qVar = new q();
        char[] cArrA = q.a(d ^ (-8505602535158831873L), charArray, i);
        qVar.b = 4;
        while (true) {
            int i2 = qVar.b;
            if (i2 >= cArrA.length) {
                objArr[0] = new String(cArrA, 4, cArrA.length - 4);
                return;
            }
            $10 = ($11 + 11) % 128;
            int i3 = i2 - 4;
            qVar.e = i3;
            long j = cArrA[i2] ^ cArrA[i2 % 4];
            long j2 = i3;
            try {
                Object[] objArr2 = new Object[3];
                objArr2[2] = Long.valueOf(d);
                objArr2[c2] = Long.valueOf(j2);
                objArr2[0] = Long.valueOf(j);
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-783806121);
                if (objE == null) {
                    int absoluteGravity = Gravity.getAbsoluteGravity(0, 0) + 1982;
                    int iArgb = Color.argb(0, 0, 0, 0) + 19;
                    char c3 = (char) (1 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)));
                    byte b = (byte) 0;
                    byte b2 = b;
                    String str$$c = $$c(b, b2, b2);
                    Class cls = Long.TYPE;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(absoluteGravity, iArgb, c3, 1999382606, false, str$$c, new Class[]{cls, cls, cls});
                }
                cArrA[i2] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = new Object[2];
                objArr3[c2] = qVar;
                objArr3[0] = qVar;
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-113631497);
                if (objE2 == null) {
                    int i4 = 2080 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1));
                    int iIndexOf = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 21;
                    char scrollBarFadeDuration = (char) ((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 56878);
                    byte b3 = (byte) (3 & $$b);
                    byte b4 = (byte) (b3 - 1);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(i4, iIndexOf, scrollBarFadeDuration, 1600006126, false, $$c(b3, b4, b4), new Class[]{Object.class, Object.class});
                }
                ((Method) objE2).invoke(null, objArr3);
                $10 = ($11 + 97) % 128;
                c2 = c2;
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
        $$a = new byte[]{110, 110, 92, -83};
        $$b = 29;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.q.e.d
    @NotNull
    public final com.assaabloy.mobilekeys.api.internal.q.e.d.EnumC0104d b() throws Throwable {
        if (this.b.r() != null) {
            c = (a + 117) % 128;
            if (!this.b.v()) {
                return com.assaabloy.mobilekeys.api.internal.q.e.d.EnumC0104d.c;
            }
        }
        a = (c + 91) % 128;
        Log4KeysLogger log4KeysLogger = this.e;
        Object[] objArr = new Object[1];
        f("\ue058\ue01bꋆᠽ␤ᕈ颁\u0b4e﨎蒖㈼㔐표麻咰僾껐\uf17b仿竳裌쬥悔摤挬ⷦ蕐蹣絫ޖ뽁ꠚ垢ᨒ톍폝ㇼ籊쯤ﶎ\u0bd2囑\uec33\ue74d\ue609ꣶ٭ġ쁕", ViewConfiguration.getScrollDefaultDelay() >> 16, objArr);
        log4KeysLogger.warn(((String) objArr[0]).intern());
        InternalErrorCode internalErrorCode = InternalErrorCode.ENDPOINT_ERROR;
        Object[] objArr2 = new Object[1];
        f("ᔇᕂ뿥礶㤅瑎ᲅ轟ཐ馪却넓⅗莺㖒퓖宏\uec5e\u2fe3ﺰ綕혊ǆ\ue066陰ネ\ue45aਵ蠲᪪\ude57Ⱆꋽݶ낎", ViewConfiguration.getJumpTapTimeout() >> 16, objArr2);
        throw new ApiException(internalErrorCode, ((String) objArr2[0]).intern(), MobileKeysApiAdditionalErrorCode.API_MIGRATION_REQUIRED);
    }
}
