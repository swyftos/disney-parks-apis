package com.assaabloy.mobilekeys.api.internal.util;

import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.q;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class d {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static long a;
    private static int b;
    private static int c;
    private static final Log4KeysLogger d;
    private static int e;
    private static int i;

    private static String $$c(short s, byte b2, short s2) {
        int i2 = b2 + 107;
        byte[] bArr = $$a;
        int i3 = s + 4;
        int i4 = s2 * 4;
        byte[] bArr2 = new byte[i4 + 1];
        int i5 = -1;
        if (bArr == null) {
            i2 = i3 + i2;
            i3 = i3;
        }
        while (true) {
            i5++;
            bArr2[i5] = (byte) i2;
            int i10 = i3 + 1;
            if (i5 == i4) {
                return new String(bArr2, 0);
            }
            i2 += bArr[i10];
            i3 = i10;
        }
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        e = 0;
        i = 1;
        b = 0;
        c = 1;
        d();
        Intrinsics.checkNotNullParameter(d.class, ResidentOffersDataFactory.EMPTY_STRING);
        try {
            Object[] objArr = {d.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            if (objE == null) {
                objE = com.assaabloy.mobilekeys.api.internal.e.a(703 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'), 43 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), (char) (4771 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))), -1006623861, false, "b", new Class[]{Class.class});
            }
            d = (Log4KeysLogger) ((Method) objE).invoke(null, objArr);
            i = (e + 89) % 128;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    private d() {
    }

    static void d() {
        a = -6498374850107321880L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002b, code lost:
    
        if ((r4 % 2) == 0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x002d, code lost:
    
        r4 = 40 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0030, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0031, code lost:
    
        r0 = new java.lang.StringBuilder();
        r0.append(r5);
        r2 = new java.lang.Object[1];
        f("䇍䏞\udc85䇭ꥂ㚯㛊\uf66e闽ૈ扫髃\ue902幸丗껗㳹놦뮳畺\u10c9蔬\ue768ᦠ摮\ud94f팛Ⱪ믅", (android.util.TypedValue.complexToFloat(0) > 0.0f ? 1 : (android.util.TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 1, r2);
        r0.append(((java.lang.String) r2[0]).intern());
        r0.append(r4.statusWord());
        r5 = r0.toString();
        com.assaabloy.mobilekeys.api.internal.util.d.d.warn(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0070, code lost:
    
        throw new com.assaabloy.mobilekeys.api.secureelement.SecureElementException(r5, r4.statusWord(), com.assaabloy.mobilekeys.api.MobileKeysApiAdditionalErrorCode.REQUEST_FAILURE);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0016, code lost:
    
        if (r4.status() != com.assaabloy.seos.access.commands.CommandResult.Status.FAILED) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001f, code lost:
    
        if (r4.status() != com.assaabloy.seos.access.commands.CommandResult.Status.FAILED) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0021, code lost:
    
        r4 = com.assaabloy.mobilekeys.api.internal.util.d.c + 7;
        com.assaabloy.mobilekeys.api.internal.util.d.b = r4 % 128;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void e(com.assaabloy.seos.access.commands.CommandResult r4, java.lang.String r5) throws java.lang.Throwable {
        /*
            int r0 = com.assaabloy.mobilekeys.api.internal.util.d.c
            int r0 = r0 + 17
            int r1 = r0 % 128
            com.assaabloy.mobilekeys.api.internal.util.d.b = r1
            int r0 = r0 % 2
            r1 = 0
            if (r0 == 0) goto L19
            com.assaabloy.seos.access.commands.CommandResult$Status r0 = r4.status()
            com.assaabloy.seos.access.commands.CommandResult$Status r2 = com.assaabloy.seos.access.commands.CommandResult.Status.FAILED
            r3 = 19
            int r3 = r3 / r1
            if (r0 == r2) goto L31
            goto L21
        L19:
            com.assaabloy.seos.access.commands.CommandResult$Status r0 = r4.status()
            com.assaabloy.seos.access.commands.CommandResult$Status r2 = com.assaabloy.seos.access.commands.CommandResult.Status.FAILED
            if (r0 == r2) goto L31
        L21:
            int r4 = com.assaabloy.mobilekeys.api.internal.util.d.c
            int r4 = r4 + 7
            int r5 = r4 % 128
            com.assaabloy.mobilekeys.api.internal.util.d.b = r5
            int r4 = r4 % 2
            if (r4 == 0) goto L30
            r4 = 40
            int r4 = r4 / r1
        L30:
            return
        L31:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r5)
            float r5 = android.util.TypedValue.complexToFloat(r1)
            r2 = 0
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            r2 = 1
            int r5 = r5 + r2
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.String r3 = "䇍䏞\udc85䇭ꥂ㚯㛊\uf66e闽ૈ扫髃\ue902幸丗껗㳹놦뮳畺\u10c9蔬\ue768ᦠ摮\ud94f팛Ⱪ믅"
            f(r3, r5, r2)
            r5 = r2[r1]
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r5 = r5.intern()
            r0.append(r5)
            com.assaabloy.seos.access.apdu.StatusWord r5 = r4.statusWord()
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger r0 = com.assaabloy.mobilekeys.api.internal.util.d.d
            r0.warn(r5)
            com.assaabloy.mobilekeys.api.secureelement.SecureElementException r0 = new com.assaabloy.mobilekeys.api.secureelement.SecureElementException
            com.assaabloy.seos.access.apdu.StatusWord r4 = r4.statusWord()
            com.assaabloy.mobilekeys.api.MobileKeysApiAdditionalErrorCode r1 = com.assaabloy.mobilekeys.api.MobileKeysApiAdditionalErrorCode.REQUEST_FAILURE
            r0.<init>(r5, r4, r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.util.d.e(com.assaabloy.seos.access.commands.CommandResult, java.lang.String):void");
    }

    private static void f(String str, int i2, Object[] objArr) throws Throwable {
        char[] charArray;
        if (str != null) {
            int i3 = $10 + 23;
            $11 = i3 % 128;
            if (i3 % 2 == 0) {
                str.toCharArray();
                throw null;
            }
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        q qVar = new q();
        char[] cArrA = q.a(a ^ (-8505602535158831873L), charArray, i2);
        qVar.b = 4;
        while (true) {
            int i4 = qVar.b;
            if (i4 >= cArrA.length) {
                objArr[0] = new String(cArrA, 4, cArrA.length - 4);
                return;
            }
            $11 = ($10 + 57) % 128;
            int i5 = i4 - 4;
            qVar.e = i5;
            try {
                Object[] objArr2 = {Long.valueOf(cArrA[i4] ^ cArrA[i4 % 4]), Long.valueOf(i5), Long.valueOf(a)};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-783806121);
                if (objE == null) {
                    int i10 = 1983 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1));
                    int iAxisFromString = MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 20;
                    char absoluteGravity = (char) Gravity.getAbsoluteGravity(0, 0);
                    byte b2 = (byte) (-1);
                    byte b3 = (byte) (-b2);
                    String str$$c = $$c(b2, b3, (byte) (b3 - 1));
                    Class cls = Long.TYPE;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(i10, iAxisFromString, absoluteGravity, 1999382606, false, str$$c, new Class[]{cls, cls, cls});
                }
                cArrA[i4] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {qVar, qVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-113631497);
                if (objE2 == null) {
                    byte b4 = (byte) (-1);
                    byte b5 = (byte) (b4 + 1);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)) + 2078, 20 - Gravity.getAbsoluteGravity(0, 0), (char) (TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 56878), 1600006126, false, $$c(b4, b5, b5), new Class[]{Object.class, Object.class});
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
        $$a = new byte[]{24, -39, -118, 27};
        $$b = 45;
    }
}
