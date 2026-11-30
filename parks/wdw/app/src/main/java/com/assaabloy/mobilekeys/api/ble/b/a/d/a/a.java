package com.assaabloy.mobilekeys.api.ble.b.a.d.a;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import com.assaabloy.mobilekeys.api.ble.b.c.d.a.g;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.q;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class a {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int a;
    private static int b;
    private static int c;

    @NotNull
    private static final Log4KeysLogger d;
    private static long e;
    private static int f;

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x0027). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(int r6, int r7, byte r8) {
        /*
            byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.a.d.a.a.$$a
            int r6 = r6 + 107
            int r8 = r8 * 2
            int r8 = 1 - r8
            int r7 = r7 * 2
            int r7 = 3 - r7
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r6
            r6 = r8
            r4 = r2
            goto L27
        L15:
            r3 = r2
        L16:
            int r4 = r3 + 1
            byte r5 = (byte) r6
            int r7 = r7 + 1
            r1[r3] = r5
            if (r4 != r8) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L25:
            r3 = r0[r7]
        L27:
            int r6 = r6 + r3
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.a.d.a.a.$$c(int, int, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        b = 0;
        f = 1;
        a = 0;
        c = 1;
        a();
        new a();
        try {
            Object[] objArr = {a.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            if (objE == null) {
                objE = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 704, (ViewConfiguration.getEdgeSlop() >> 16) + 42, (char) (ImageFormat.getBitsPerPixel(0) + 4771), -1006623861, false, "b", new Class[]{Class.class});
            }
            d = (Log4KeysLogger) ((Method) objE).invoke(null, objArr);
            b = (f + 121) % 128;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    private a() {
    }

    private static boolean a(byte[] bArr, e.C0089e c0089e, com.assaabloy.mobilekeys.api.ble.b.c.d.a.b bVar) throws Throwable {
        int i = a + 107;
        c = i % 128;
        if (i % 2 == 0) {
            ByteBuffer.wrap(bArr, bVar.b, bVar.c);
            throw null;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, bVar.b, bVar.c);
        int i2 = bVar.a;
        if (i2 == 1) {
            c0089e.b(c.b(byteBufferWrap));
        } else if (i2 == 2) {
            b.c cVar = b.e;
            Intrinsics.checkNotNullExpressionValue(byteBufferWrap, ResidentOffersDataFactory.EMPTY_STRING);
            Intrinsics.checkNotNullParameter(byteBufferWrap, ResidentOffersDataFactory.EMPTY_STRING);
            int iRemaining = byteBufferWrap.remaining();
            Intrinsics.checkNotNullParameter(byteBufferWrap, ResidentOffersDataFactory.EMPTY_STRING);
            c0089e.b(new b(com.assaabloy.mobilekeys.common.c.e.e.a(byteBufferWrap, iRemaining)));
        } else if (i2 == 3) {
            d.b bVar2 = d.e;
            Intrinsics.checkNotNullExpressionValue(byteBufferWrap, ResidentOffersDataFactory.EMPTY_STRING);
            c0089e.c(d.b.e(byteBufferWrap));
        } else {
            if (i2 != 4) {
                Log4KeysLogger log4KeysLogger = d;
                StringBuilder sb = new StringBuilder();
                Object[] objArr = new Object[1];
                g("ﴮﵻ귵ᖱ㐁䐾떧鶷ᷩ㕐撓벡㰼퓃נ屉岹\uf7b5☧羴翭靋웕ọ鸇뛠\ue7bd", View.getDefaultSize(0, 0), objArr);
                sb.append(((String) objArr[0]).intern());
                sb.append(bVar.a);
                log4KeysLogger.warn(sb.toString());
                return false;
            }
            c0089e.a(f.e(byteBufferWrap));
        }
        int i3 = c + 47;
        a = i3 % 128;
        if (i3 % 2 == 0) {
            return true;
        }
        throw null;
    }

    @JvmStatic
    @NotNull
    public static final e d(@NotNull ByteBuffer byteBuffer, @NotNull e eVar) throws Throwable {
        Unit unit;
        Intrinsics.checkNotNullParameter(byteBuffer, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(eVar, ResidentOffersDataFactory.EMPTY_STRING);
        byte[] bArrArray = byteBuffer.array();
        Intrinsics.checkNotNullExpressionValue(bArrArray, ResidentOffersDataFactory.EMPTY_STRING);
        g gVar = new g(bArrArray, byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining());
        e.C0089e c0089e = new e.C0089e();
        com.assaabloy.mobilekeys.api.ble.b.c.d.a.b bVarB = gVar.b();
        if (bVarB != null) {
            a = (c + 91) % 128;
            if (a(bArrArray, c0089e, bVarB)) {
                c = (a + 115) % 128;
                do {
                    com.assaabloy.mobilekeys.api.ble.b.c.d.a.b bVarB2 = gVar.b();
                    if (bVarB2 != null) {
                        a(bArrArray, c0089e, bVarB2);
                        unit = Unit.INSTANCE;
                        a = (c + 111) % 128;
                    } else {
                        c = (a + 115) % 128;
                        unit = null;
                    }
                } while (unit != null);
                a = (c + 53) % 128;
                e eVarA = c0089e.a();
                Intrinsics.checkNotNullExpressionValue(eVarA, ResidentOffersDataFactory.EMPTY_STRING);
                return eVarA;
            }
        }
        Log4KeysLogger log4KeysLogger = d;
        Object[] objArr = new Object[1];
        g("煣然苁㪅⥤契ꝰ转醧᩶禸긢끜ﮛᢰ仟탩\ud890㭍洦\uf381롇\udbd5\u0c4eቊ駗搜ⳓ㋡纯鵉쭭喞幮뷭\uea08瑗㾋岀誯铨Ჸ缹ꥱ랖", (-1) - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING), objArr);
        log4KeysLogger.warn(((String) objArr[0]).intern());
        return eVar;
    }

    private static void g(String str, int i, Object[] objArr) throws Throwable {
        char[] charArray;
        if (str != null) {
            int i2 = $10 + 63;
            $11 = i2 % 128;
            if (i2 % 2 == 0) {
                charArray = str.toCharArray();
                int i3 = 12 / 0;
            } else {
                charArray = str.toCharArray();
            }
        } else {
            charArray = str;
        }
        q qVar = new q();
        char[] cArrA = q.a(e ^ (-8505602535158831873L), charArray, i);
        qVar.b = 4;
        $11 = ($10 + 25) % 128;
        while (true) {
            int i4 = qVar.b;
            if (i4 >= cArrA.length) {
                objArr[0] = new String(cArrA, 4, cArrA.length - 4);
                return;
            }
            $11 = ($10 + 59) % 128;
            int i5 = i4 - 4;
            qVar.e = i5;
            try {
                Object[] objArr2 = {Long.valueOf(cArrA[i4] ^ cArrA[i4 % 4]), Long.valueOf(i5), Long.valueOf(e)};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-783806121);
                if (objE == null) {
                    int iArgb = Color.argb(0, 0, 0, 0) + 1982;
                    int capsMode = 19 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                    char scrollBarFadeDuration = (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                    byte b2 = (byte) 1;
                    byte b3 = (byte) (b2 - 1);
                    String str$$c = $$c(b2, b3, b3);
                    Class cls = Long.TYPE;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(iArgb, capsMode, scrollBarFadeDuration, 1999382606, false, str$$c, new Class[]{cls, cls, cls});
                }
                cArrA[i4] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {qVar, qVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-113631497);
                if (objE2 == null) {
                    byte b4 = (byte) 0;
                    byte b5 = b4;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 2078, TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 21, (char) (56879 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), 1600006126, false, $$c(b4, b5, b5), new Class[]{Object.class, Object.class});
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
        $$a = new byte[]{16, -75, -60, -113};
        $$b = 150;
    }

    static void a() {
        e = 1763558558074313941L;
    }
}
