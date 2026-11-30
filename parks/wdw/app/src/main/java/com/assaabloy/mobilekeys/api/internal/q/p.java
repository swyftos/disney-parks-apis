package com.assaabloy.mobilekeys.api.internal.q;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.assaabloy.mobilekeys.api.MobileKeysApiAdditionalErrorCode;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.mobilekeys.api.internal.InternalErrorCode;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.io.IOException;
import java.lang.reflect.Method;
import java.security.GeneralSecurityException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public class p {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int a;
    private static long b;
    private static int c;
    private static int d;
    private static final Log4KeysLogger e;
    private static int i;

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(short r6, int r7, byte r8) {
        /*
            int r8 = r8 * 57
            int r8 = 122 - r8
            int r7 = r7 * 4
            int r7 = r7 + 1
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.q.p.$$a
            int r6 = r6 + 4
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L15
            r4 = r8
            r3 = r2
            r8 = r6
            goto L2a
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r8
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r7) goto L23
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L23:
            int r6 = r6 + 1
            r4 = r0[r6]
            r5 = r8
            r8 = r6
            r6 = r5
        L2a:
            int r6 = r6 + r4
            r5 = r8
            r8 = r6
            r6 = r5
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.q.p.$$c(short, int, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        d = 0;
        i = 1;
        c = 0;
        a = 1;
        a();
        Intrinsics.checkNotNullParameter(p.class, ResidentOffersDataFactory.EMPTY_STRING);
        try {
            Object[] objArr = {p.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            if (objE == null) {
                objE = com.assaabloy.mobilekeys.api.internal.e.a((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 703, 42 - (ViewConfiguration.getScrollBarSize() >> 8), (char) (View.MeasureSpec.makeMeasureSpec(0, 0) + 4770), -1006623861, false, "b", new Class[]{Class.class});
            }
            e = (Log4KeysLogger) ((Method) objE).invoke(null, objArr);
            i = (d + 29) % 128;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    static SharedPreferences a(Context context, String str, com.assaabloy.mobilekeys.api.internal.statistics.h hVar) throws Throwable {
        String str2;
        int i2 = c + 59;
        a = i2 % 128;
        try {
            if (i2 % 2 == 0) {
                Object[] objArr = new Object[1];
                f("콯\ufff1깃廇ധ㶓\uec00魼䯆穤⪰\ud90c覄룾杈១온\uf68aꔖ呠Ӝ㍖\ue3aa鈊䊗燴\u2063탘鼿侪縐\u2d68\uddcb豌", 18599 >>> TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, (char) 19, 1), objArr);
                str2 = (String) objArr[0];
            } else {
                Object[] objArr2 = new Object[1];
                f("콯\ufff1깃廇ധ㶓\uec00魼䯆穤⪰\ud90c覄룾杈១온\uf68aꔖ呠Ӝ㍖\ue3aa鈊䊗燴\u2063탘鼿侪縐\u2d68\uddcb豌", TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 12438, objArr2);
                str2 = (String) objArr2[0];
            }
            return com.assaabloy.mobilekeys.api.internal.b.d.a(context, str2.intern(), str);
        } catch (IOException | GeneralSecurityException e2) {
            if (hVar != null) {
                hVar.c(new com.assaabloy.mobilekeys.api.internal.statistics.e(e2, com.assaabloy.mobilekeys.api.internal.statistics.e.d.c, null));
                c = (a + 19) % 128;
            }
            InternalErrorCode internalErrorCode = InternalErrorCode.INTERNAL_ERROR;
            Object[] objArr3 = new Object[1];
            f("콌塘\ue105૿鎣㲑䐘\ued1b盽鿡⢘끔\ud90f拹诠ᒲ뱩씹", 38706 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING), objArr3);
            throw new ApiException(internalErrorCode, e2, ((String) objArr3[0]).intern(), MobileKeysApiAdditionalErrorCode.LOAD_ESP_FAILED);
        }
    }

    public static d d(Context context, String str, com.assaabloy.mobilekeys.api.internal.statistics.h hVar) throws Throwable {
        SharedPreferences sharedPreferencesA = a(context, str, hVar);
        Log4KeysLogger log4KeysLogger = e;
        Object[] objArr = new Object[1];
        f("콃\ue0c1逩䆑燷⅒트苠뉘掮\u1316썺\uf496ꐜ呥ו㔲\ue6df雵䙛瞍⟱흝袩렆桲\u19ac쥍掠\uaad3娽ஃ㯏\ueb2b鳀䳵籌ⶶ\udd12赌뺰渂Ṷ쿞Ｓ꽸", TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 12197, objArr);
        log4KeysLogger.debug(((String) objArr[0]).intern());
        d dVar = new d(sharedPreferencesA, hVar);
        int i2 = c + 69;
        a = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 8 / 0;
        }
        return dVar;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:48:0x01fc  */
    private static void f(String str, int i2, Object[] objArr) throws Throwable {
        Throwable cause;
        long j;
        $11 = ($10 + 65) % 128;
        char[] charArray = str != null ? str.toCharArray() : str;
        com.e.b.j jVar = new com.e.b.j();
        jVar.c = i2;
        int length = charArray.length;
        long[] jArr = new long[length];
        int i3 = 0;
        jVar.d = 0;
        while (true) {
            int i4 = jVar.d;
            if (i4 >= charArray.length) {
                break;
            }
            int i5 = $11 + 111;
            $10 = i5 % 128;
            int i10 = i5 % 2;
            Class cls = Integer.TYPE;
            if (i10 != 0) {
                char c2 = charArray[i4];
                try {
                    Object[] objArr2 = new Object[3];
                    objArr2[2] = jVar;
                    objArr2[1] = jVar;
                    objArr2[i3] = Integer.valueOf(c2);
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1881854752);
                    if (objE == null) {
                        int absoluteGravity = Gravity.getAbsoluteGravity(i3, i3) + 1236;
                        int iBlue = 19 - Color.blue(i3);
                        char cIndexOf = (char) ((-1) - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i3));
                        j = -7096014240360990763L;
                        byte b2 = (byte) (-1);
                        byte b3 = (byte) (b2 + 1);
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(absoluteGravity, iBlue, cIndexOf, 699471353, false, $$c(b2, b3, b3), new Class[]{cls, Object.class, Object.class});
                    } else {
                        j = -7096014240360990763L;
                    }
                    jArr[i4] = ((Long) ((Method) objE).invoke(null, objArr2)).longValue() + (b | j);
                    Object[] objArr3 = new Object[2];
                    objArr3[1] = jVar;
                    objArr3[i3] = jVar;
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1500649909);
                    if (objE2 == null) {
                        byte b4 = (byte) (-1);
                        byte b5 = (byte) (b4 + 1);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(977 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 19, (char) (8784 - (TypedValue.complexToFloat(i3) > 0.0f ? 1 : (TypedValue.complexToFloat(i3) == 0.0f ? 0 : -1))), 15327058, false, $$c(b4, b5, (byte) (b5 + 1)), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE2).invoke(null, objArr3);
                    i3 = i3;
                } catch (Throwable th2) {
                    cause = th2.getCause();
                    if (cause != null) {
                        throw th2;
                    }
                    throw cause;
                }
            } else {
                int i11 = i3;
                char c3 = charArray[i4];
                Object[] objArr4 = new Object[3];
                objArr4[2] = jVar;
                objArr4[1] = jVar;
                objArr4[i11] = Integer.valueOf(c3);
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1881854752);
                if (objE3 == null) {
                    byte b10 = (byte) (-1);
                    byte b11 = (byte) (b10 + 1);
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1236 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i11), (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 19, (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16), 699471353, false, $$c(b10, b11, b11), new Class[]{cls, Object.class, Object.class});
                }
                jArr[i4] = ((Long) ((Method) objE3).invoke(null, objArr4)).longValue() ^ (b ^ (-7096014240360990763L));
                Object[] objArr5 = {jVar, jVar};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-1500649909);
                if (objE4 == null) {
                    byte b12 = (byte) (-1);
                    byte b13 = (byte) (b12 + 1);
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(1024 - AndroidCharacter.getMirror('0'), Drawable.resolveOpacity(0, 0) + 19, (char) (View.resolveSizeAndState(0, 0, 0) + 8784), 15327058, false, $$c(b12, b13, (byte) (b13 + 1)), new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
                i3 = 0;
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
            int i12 = jVar.d;
            if (i12 >= charArray.length) {
                break;
            }
            cArr[i12] = (char) jArr[i12];
            Object[] objArr6 = {jVar, jVar};
            Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-1500649909);
            if (objE5 == null) {
                byte b14 = (byte) (-1);
                byte b15 = (byte) (b14 + 1);
                objE5 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 977, Color.argb(0, 0, 0, 0) + 19, (char) (8784 - KeyEvent.getDeadChar(0, 0)), 15327058, false, $$c(b14, b15, (byte) (b15 + 1)), new Class[]{Object.class, Object.class});
            }
            ((Method) objE5).invoke(null, objArr6);
        }
        String str2 = new String(cArr);
        int i13 = $11 + 51;
        $10 = i13 % 128;
        if (i13 % 2 == 0) {
            objArr[0] = str2;
        } else {
            int i14 = 5 / 0;
            objArr[0] = str2;
        }
    }

    static void init$0() {
        $$a = new byte[]{3, -86, -122, -41};
        $$b = 32;
    }

    static void a() {
        b = 3572647430017300703L;
    }
}
