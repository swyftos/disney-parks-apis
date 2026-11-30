package com.assaabloy.mobilekeys.api.internal.b;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.os.Process;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.s;
import java.io.IOException;
import java.lang.reflect.Method;
import java.security.GeneralSecurityException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class i implements com.assaabloy.mobilekeys.api.internal.q.e.d {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;

    @NotNull
    private static final Log4KeysLogger a;
    private static char[] c;
    private static long d;
    private static int f;
    private static int h;
    private static int i;
    private static int j;

    @NotNull
    private final com.assaabloy.mobilekeys.api.internal.statistics.h b;

    @NotNull
    private final Context e;

    public static final class e {
        private e() {
        }

        public /* synthetic */ e(byte b) {
            this();
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(byte r5, short r6, byte r7) {
        /*
            int r5 = r5 + 4
            int r7 = r7 * 3
            int r0 = 1 - r7
            byte[] r1 = com.assaabloy.mobilekeys.api.internal.b.i.$$a
            int r6 = 122 - r6
            byte[] r0 = new byte[r0]
            r2 = 0
            int r7 = 0 - r7
            if (r1 != 0) goto L15
            r6 = r5
            r4 = r7
            r3 = r2
            goto L2a
        L15:
            r3 = r6
            r6 = r5
            r5 = r3
            r3 = r2
        L19:
            byte r4 = (byte) r5
            r0[r3] = r4
            int r6 = r6 + 1
            if (r3 != r7) goto L26
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            return r5
        L26:
            int r3 = r3 + 1
            r4 = r1[r6]
        L2a:
            int r4 = -r4
            int r5 = r5 + r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.b.i.$$c(byte, short, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        h = 0;
        j = 1;
        i = 0;
        f = 1;
        c();
        new e((byte) 0);
        try {
            Object[] objArr = {e.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            if (objE == null) {
                objE = com.assaabloy.mobilekeys.api.internal.e.a(704 - (ViewConfiguration.getTapTimeout() >> 16), Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 43, (char) (4770 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)), -1006623861, false, "b", new Class[]{Class.class});
            }
            a = (Log4KeysLogger) ((Method) objE).invoke(null, objArr);
            int i2 = j + 111;
            h = i2 % 128;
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

    public i(@NotNull Context context, @NotNull com.assaabloy.mobilekeys.api.internal.statistics.h hVar) {
        Intrinsics.checkNotNullParameter(context, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(hVar, ResidentOffersDataFactory.EMPTY_STRING);
        this.e = context;
        this.b = hVar;
    }

    private static void c(String str, SharedPreferences sharedPreferences, SharedPreferences.Editor editor, SharedPreferences.Editor editor2) {
        i = (f + 93) % 128;
        String string = sharedPreferences.getString(str, null);
        if (string != null) {
            int i2 = f + 103;
            i = i2 % 128;
            if (i2 % 2 != 0) {
                editor2.putString(str, string);
                editor.remove(str);
                throw null;
            }
            editor2.putString(str, string);
            editor.remove(str);
            int i3 = i + 85;
            f = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
        }
    }

    @NotNull
    private static SharedPreferences d(@NotNull Context context) throws Throwable {
        String strIntern;
        Object obj;
        int i2 = i + 39;
        f = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(context, ResidentOffersDataFactory.EMPTY_STRING);
            Object[] objArr = new Object[1];
            g(false, "\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0001\u0000\u0001", new int[]{65, 19, 96, 14}, objArr);
            strIntern = ((String) objArr[0]).intern();
            Object[] objArr2 = new Object[1];
            g(false, "\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0001", new int[]{84, 23, 66, 18}, objArr2);
            obj = objArr2[0];
        } else {
            Intrinsics.checkNotNullParameter(context, ResidentOffersDataFactory.EMPTY_STRING);
            Object[] objArr3 = new Object[1];
            g(false, "\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0001\u0000\u0001", new int[]{65, 19, 96, 14}, objArr3);
            strIntern = ((String) objArr3[0]).intern();
            Object[] objArr4 = new Object[1];
            g(false, "\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0001", new int[]{84, 23, 66, 18}, objArr4);
            obj = objArr4[0];
        }
        SharedPreferences sharedPreferencesA = d.a(context, strIntern, ((String) obj).intern());
        Intrinsics.checkNotNullExpressionValue(sharedPreferencesA, ResidentOffersDataFactory.EMPTY_STRING);
        int i3 = f + 7;
        i = i3 % 128;
        if (i3 % 2 == 0) {
            return sharedPreferencesA;
        }
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x002d A[PHI: r2
  0x002d: PHI (r2v5 android.content.SharedPreferences) = (r2v4 android.content.SharedPreferences), (r2v7 android.content.SharedPreferences) binds: [B:8:0x002b, B:5:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    @SuppressLint({"ApplySharedPref"})
    private final com.assaabloy.mobilekeys.api.internal.q.e.d.EnumC0104d e() throws Throwable {
        SharedPreferences sharedPreferencesE;
        int i2 = f + 11;
        i = i2 % 128;
        if (i2 % 2 != 0) {
            sharedPreferencesE = e(this.e);
            int i3 = 97 / 0;
            if (d(sharedPreferencesE)) {
                f = (i + 93) % 128;
                try {
                    SharedPreferences.Editor editorEdit = d(this.e).edit();
                    SharedPreferences.Editor editorEdit2 = sharedPreferencesE.edit();
                    Object[] objArr = new Object[1];
                    g(true, null, new int[]{0, 18, 172, 4}, objArr);
                    String strIntern = ((String) objArr[0]).intern();
                    Intrinsics.checkNotNullExpressionValue(editorEdit2, ResidentOffersDataFactory.EMPTY_STRING);
                    Intrinsics.checkNotNullExpressionValue(editorEdit, ResidentOffersDataFactory.EMPTY_STRING);
                    c(strIntern, sharedPreferencesE, editorEdit2, editorEdit);
                    Object[] objArr2 = new Object[1];
                    g(true, "\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001", new int[]{18, 15, 0, 0}, objArr2);
                    c(((String) objArr2[0]).intern(), sharedPreferencesE, editorEdit2, editorEdit);
                    Object[] objArr3 = new Object[1];
                    g(true, null, new int[]{33, 12, 29, 10}, objArr3);
                    c(((String) objArr3[0]).intern(), sharedPreferencesE, editorEdit2, editorEdit);
                    editorEdit.commit();
                    editorEdit2.commit();
                    com.assaabloy.mobilekeys.api.internal.q.e.d.EnumC0104d enumC0104d = com.assaabloy.mobilekeys.api.internal.q.e.d.EnumC0104d.d;
                    i = (f + 63) % 128;
                    return enumC0104d;
                } catch (Exception e2) {
                    if (e2 instanceof GeneralSecurityException ? true : e2 instanceof IOException) {
                        Log4KeysLogger log4KeysLogger = a;
                        Object[] objArr4 = new Object[1];
                        k("\ue4a7枭\ue2c3淳\ue81f欷\uf650煠ﶎ磫ﯻ䛡섏䰽콉䩩훒冃\udcc2忴\uda10┲ꁆ⍰꾔⪸뗝ス댳㸶륛ѯ肣ϗ軯ओ鑦ᝡ鉥Ẍ馦\ue4ce柬", TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 33569, objArr4);
                        log4KeysLogger.error(((String) objArr4[0]).intern(), (Throwable) e2);
                        com.assaabloy.mobilekeys.api.internal.statistics.h hVar = this.b;
                        com.assaabloy.mobilekeys.api.internal.statistics.e.d dVar = com.assaabloy.mobilekeys.api.internal.statistics.e.d.e;
                        Object[] objArr5 = new Object[1];
                        g(true, "\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001", new int[]{18, 15, 0, 0}, objArr5);
                        hVar.c(new com.assaabloy.mobilekeys.api.internal.statistics.e(e2, dVar, sharedPreferencesE.getString(((String) objArr5[0]).intern(), null)));
                    }
                }
            }
        } else {
            sharedPreferencesE = e(this.e);
            if (d(sharedPreferencesE)) {
                f = (i + 93) % 128;
                SharedPreferences.Editor editorEdit3 = d(this.e).edit();
                SharedPreferences.Editor editorEdit4 = sharedPreferencesE.edit();
                Object[] objArr6 = new Object[1];
                g(true, null, new int[]{0, 18, 172, 4}, objArr6);
                String strIntern2 = ((String) objArr6[0]).intern();
                Intrinsics.checkNotNullExpressionValue(editorEdit4, ResidentOffersDataFactory.EMPTY_STRING);
                Intrinsics.checkNotNullExpressionValue(editorEdit3, ResidentOffersDataFactory.EMPTY_STRING);
                c(strIntern2, sharedPreferencesE, editorEdit4, editorEdit3);
                Object[] objArr7 = new Object[1];
                g(true, "\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001", new int[]{18, 15, 0, 0}, objArr7);
                c(((String) objArr7[0]).intern(), sharedPreferencesE, editorEdit4, editorEdit3);
                Object[] objArr8 = new Object[1];
                g(true, null, new int[]{33, 12, 29, 10}, objArr8);
                c(((String) objArr8[0]).intern(), sharedPreferencesE, editorEdit4, editorEdit3);
                editorEdit3.commit();
                editorEdit4.commit();
                com.assaabloy.mobilekeys.api.internal.q.e.d.EnumC0104d enumC0104d2 = com.assaabloy.mobilekeys.api.internal.q.e.d.EnumC0104d.d;
                i = (f + 63) % 128;
                return enumC0104d2;
            }
        }
        return com.assaabloy.mobilekeys.api.internal.q.e.d.EnumC0104d.c;
    }

    private static void g(boolean z, String str, int[] iArr, Object[] objArr) throws Throwable {
        int i2;
        char[] cArr;
        String str2 = str;
        Object bytes = str2;
        if (str2 != null) {
            int i3 = $11 + 71;
            $10 = i3 % 128;
            if (i3 % 2 != 0) {
                str2.getBytes("ISO-8859-1");
                throw null;
            }
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        s sVar = new s();
        int i4 = iArr[0];
        int i5 = iArr[1];
        int i10 = iArr[2];
        int i11 = iArr[3];
        char[] cArr2 = c;
        Class cls = Integer.TYPE;
        int i12 = -1;
        if (cArr2 != null) {
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            int i13 = 0;
            while (i13 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr2[i13])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(150973853);
                    if (objE == null) {
                        byte b = (byte) i12;
                        byte b2 = (byte) (b + 3);
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(((byte) KeyEvent.getModifierMetaStateMask()) + 1935, 20 - (ViewConfiguration.getTapTimeout() >> 16), (char) (ViewConfiguration.getTapTimeout() >> 16), -1365535612, false, $$c(b, b2, (byte) (b2 - 2)), new Class[]{cls});
                    }
                    cArr3[i13] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i13++;
                    bArr = bArr;
                    i12 = i12;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            cArr2 = cArr3;
        }
        byte[] bArr2 = bArr;
        int i14 = i12;
        char[] cArr4 = new char[i5];
        System.arraycopy(cArr2, i4, cArr4, 0, i5);
        if (bArr2 != null) {
            char[] cArr5 = new char[i5];
            sVar.e = 0;
            char c2 = 0;
            while (true) {
                int i15 = sVar.e;
                if (i15 >= i5) {
                    break;
                }
                $10 = ($11 + 45) % 128;
                if (bArr2[i15] == 1) {
                    Object[] objArr3 = {Integer.valueOf(cArr4[i15]), Integer.valueOf(c2)};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-755456832);
                    if (objE2 == null) {
                        byte length2 = (byte) $$a.length;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(Color.rgb(0, 0, 0) + 16778875, TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 19, (char) ((-1) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0')), 1956421081, false, $$c((byte) i14, length2, (byte) (length2 - 4)), new Class[]{cls, cls});
                    }
                    cArr5[i15] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                } else {
                    Object[] objArr4 = {Integer.valueOf(cArr4[i15]), Integer.valueOf(c2)};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(511204739);
                    if (objE3 == null) {
                        byte b3 = (byte) (-1);
                        byte b4 = (byte) (b3 & 5);
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getWindowTouchSlop() >> 8) + 1621, 18 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), -1206098790, false, $$c(b3, b4, (byte) (b4 - 5)), new Class[]{cls, cls});
                    }
                    cArr5[i15] = ((Character) ((Method) objE3).invoke(null, objArr4)).charValue();
                }
                c2 = cArr5[sVar.e];
                Object[] objArr5 = {sVar, sVar};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-258857249);
                if (objE4 == null) {
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(422 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), Color.argb(0, 0, 0, 0) + 55, (char) (ImageFormat.getBitsPerPixel(0) + 1), 1458970566, false, "w", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
                i14 = -1;
            }
            cArr4 = cArr5;
        }
        if (i11 > 0) {
            char[] cArr6 = new char[i5];
            System.arraycopy(cArr4, 0, cArr6, 0, i5);
            int i16 = i5 - i11;
            System.arraycopy(cArr6, 0, cArr4, i16, i11);
            System.arraycopy(cArr6, i11, cArr4, 0, i16);
            $11 = ($10 + 55) % 128;
        }
        if (z) {
            int i17 = $10 + 5;
            $11 = i17 % 128;
            if (i17 % 2 == 0) {
                cArr = new char[i5];
                i2 = 1;
                sVar.e = 1;
            } else {
                i2 = 1;
                cArr = new char[i5];
                sVar.e = 0;
            }
            while (true) {
                int i18 = sVar.e;
                if (i18 >= i5) {
                    break;
                }
                cArr[i18] = cArr4[(i5 - i18) - i2];
                sVar.e = i18 + 1;
            }
            $11 = ($10 + 17) % 128;
            cArr4 = cArr;
        }
        if (i10 > 0) {
            sVar.e = 0;
            while (true) {
                int i19 = sVar.e;
                if (i19 >= i5) {
                    break;
                }
                cArr4[i19] = (char) (cArr4[i19] - iArr[2]);
                sVar.e = i19 + 1;
            }
        }
        objArr[0] = new String(cArr4);
    }

    static void init$0() {
        $$a = new byte[]{49, 8, 92, -15};
        $$b = 29;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0157  */
    /* JADX WARN: Code duplicated, block: B:39:0x0158  */
    private static void k(String str, int i2, Object[] objArr) throws Throwable {
        char[] charArray;
        long j2;
        Throwable cause;
        int i3 = 2;
        if (str != null) {
            int i4 = $10 + 23;
            $11 = i4 % 128;
            if (i4 % 2 == 0) {
                str.toCharArray();
                throw null;
            }
            charArray = str.toCharArray();
            $11 = ($10 + 83) % 128;
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        com.e.b.j jVar = new com.e.b.j();
        jVar.c = i2;
        int length = cArr.length;
        long[] jArr = new long[length];
        jVar.d = 0;
        while (true) {
            int i5 = jVar.d;
            j2 = 0;
            if (i5 >= cArr.length) {
                break;
            }
            try {
                Object[] objArr2 = {Integer.valueOf(cArr[i5]), jVar, jVar};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1881854752);
                if (objE == null) {
                    byte b = (byte) (-1);
                    byte b2 = (byte) (b + 1);
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(View.MeasureSpec.getMode(0) + 1236, (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 18, (char) ((-1) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0)), 699471353, false, $$c(b, b2, b2), new Class[]{Integer.TYPE, Object.class, Object.class});
                }
                jArr[i5] = ((Long) ((Method) objE).invoke(null, objArr2)).longValue() ^ (d ^ (-7096014240360990763L));
                Object[] objArr3 = {jVar, jVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1500649909);
                if (objE2 == null) {
                    byte b3 = (byte) (-1);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(976 - (Process.myPid() >> 22), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 19, (char) ((ViewConfiguration.getFadingEdgeLength() >> 16) + 8784), 15327058, false, $$c(b3, (byte) (b3 & 57), (byte) 0), new Class[]{Object.class, Object.class});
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
        char[] cArr2 = new char[length];
        jVar.d = 0;
        while (true) {
            int i10 = jVar.d;
            if (i10 >= cArr.length) {
                break;
            }
            cArr2[i10] = (char) jArr[i10];
            Object[] objArr4 = new Object[i3];
            objArr4[1] = jVar;
            objArr4[0] = jVar;
            Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1500649909);
            if (objE3 == null) {
                byte b4 = (byte) (-1);
                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(976 - ExpandableListView.getPackedPositionGroup(j2), 19 - (ViewConfiguration.getLongPressTimeout() >> 16), (char) (8783 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING)), 15327058, false, $$c(b4, (byte) (b4 & 57), (byte) 0), new Class[]{Object.class, Object.class});
            }
            ((Method) objE3).invoke(null, objArr4);
            i3 = i3;
            j2 = 0;
        }
        String str2 = new String(cArr2);
        int i11 = $10 + 91;
        $11 = i11 % 128;
        if (i11 % 2 == 0) {
            throw null;
        }
        objArr[0] = str2;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.q.e.d
    @NotNull
    public final com.assaabloy.mobilekeys.api.internal.q.e.d.EnumC0104d b() throws Throwable {
        int i2 = f + 47;
        i = i2 % 128;
        if (i2 % 2 == 0) {
            return e();
        }
        e();
        throw null;
    }

    private static boolean d(SharedPreferences sharedPreferences) throws Throwable {
        Object[] objArr = new Object[1];
        g(true, null, new int[]{33, 12, 29, 10}, objArr);
        if (sharedPreferences.getString(((String) objArr[0]).intern(), null) != null) {
            i = (f + 119) % 128;
        } else {
            f = (i + 11) % 128;
            Object[] objArr2 = new Object[1];
            g(true, null, new int[]{0, 18, 172, 4}, objArr2);
            if (sharedPreferences.getString(((String) objArr2[0]).intern(), null) != null) {
                f = (i + 101) % 128;
            } else {
                i = (f + 17) % 128;
                Object[] objArr3 = new Object[1];
                g(true, "\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001", new int[]{18, 15, 0, 0}, objArr3);
                if (sharedPreferences.getString(((String) objArr3[0]).intern(), null) == null) {
                    return false;
                }
            }
        }
        return true;
    }

    static void c() {
        c = new char[]{31440, 31471, 31485, 31464, 31457, 31456, 31467, 31519, 31466, 31467, 31461, 31440, 31485, 31440, 31461, 31442, 31466, 31493, 31690, 31617, 31641, 31641, 31645, 31646, 31616, 31645, 31647, 31618, 31657, 31660, 31619, 31642, 31638, 31640, 31644, 31617, 31628, 31616, 31616, 31634, 31632, 31632, 31662, 31643, 31634, 31689, 31619, 31646, 31639, 31644, 31616, 31646, 31640, 31637, 31642, 31640, 31656, 31656, 31647, 31622, 31633, 31633, 31616, 31647, 31642, 31657, 31579, 31573, 31554, 31552, 31574, 31578, 31573, 31578, 31561, 31561, 31580, 31578, 31553, 31580, 31577, 31576, 31553, 31559, 31651, 31594, 31594, 31553, 31560, 31571, 31571, 31554, 31553, 31580, 31581, 31557, 31552, 31577, 31582, 31598, 31595, 31578, 31578, 31552, 31578, 31575, 31580};
        d = -4733957975427345609L;
    }

    private static SharedPreferences e(Context context) throws Throwable {
        f = (i + 93) % 128;
        Object[] objArr = new Object[1];
        g(false, "\u0000\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0001", new int[]{45, 20, 0, 5}, objArr);
        SharedPreferences sharedPreferences = context.getSharedPreferences(((String) objArr[0]).intern(), 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, ResidentOffersDataFactory.EMPTY_STRING);
        int i2 = f + 3;
        i = i2 % 128;
        if (i2 % 2 == 0) {
            return sharedPreferences;
        }
        throw null;
    }
}
