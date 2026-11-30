package com.assaabloy.mobilekeys.api.internal.q;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Process;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class x implements com.assaabloy.mobilekeys.api.internal.q.e.d {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static char[] a;
    private static char b;
    private static int c;
    private static int g;

    @NotNull
    private final Log4KeysLogger d;

    @NotNull
    private final Context e;

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x002b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0022
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(int r7, byte r8, int r9) {
        /*
            int r8 = 70 - r8
            int r7 = r7 * 4
            int r7 = 1 - r7
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.q.x.$$a
            int r9 = r9 + 4
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L14
            r3 = r0
            r4 = r2
            r0 = r9
            r9 = r7
            goto L2b
        L14:
            r3 = r2
        L15:
            int r4 = r3 + 1
            byte r5 = (byte) r8
            r1[r3] = r5
            if (r4 != r7) goto L22
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L22:
            int r9 = r9 + 1
            r3 = r0[r9]
            r6 = r9
            r9 = r8
            r8 = r3
            r3 = r0
            r0 = r6
        L2b:
            int r8 = -r8
            int r8 = r8 + r9
            r9 = r0
            r0 = r3
            r3 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.q.x.$$c(int, byte, int):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        c = 0;
        g = 1;
        a = new char[]{49165, 62970, 62954, 62944, 62942, 62930, 62975, 62912, 62910, 49162, 62916, 62972, 62947, 62973, 62951, 49160, 62962, 62966, 62945, 62974, 49163, 62964, 62899, 62965, 62936};
        b = (char) 49164;
    }

    public x(@NotNull Context context) throws Throwable {
        Intrinsics.checkNotNullParameter(context, ResidentOffersDataFactory.EMPTY_STRING);
        this.e = context;
        try {
            Object[] objArr = {x.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            this.d = (Log4KeysLogger) ((Method) (objE == null ? com.assaabloy.mobilekeys.api.internal.e.a(Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 705, 42 - (ViewConfiguration.getDoubleTapTimeout() >> 16), (char) ((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 4770), -1006623861, false, "b", new Class[]{Class.class}) : objE)).invoke(null, objArr);
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x007e, code lost:
    
        if (r7.getString(((java.lang.String) r6[0]).intern(), null) == null) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0080, code lost:
    
        r7 = com.assaabloy.mobilekeys.api.internal.q.x.c + 101;
        com.assaabloy.mobilekeys.api.internal.q.x.g = r7 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x008a, code lost:
    
        if ((r7 % 2) != 0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x008c, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x008d, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x008e, code lost:
    
        com.assaabloy.mobilekeys.api.internal.q.x.c = (com.assaabloy.mobilekeys.api.internal.q.x.g + 39) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x005d, code lost:
    
        if (r7.getString(((java.lang.String) r6[0]).intern(), null) == null) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean a(android.content.SharedPreferences r7) throws java.lang.Throwable {
        /*
            int r0 = com.assaabloy.mobilekeys.api.internal.q.x.g
            int r0 = r0 + 63
            int r0 = r0 % 128
            com.assaabloy.mobilekeys.api.internal.q.x.c = r0
            r0 = 0
            int r1 = android.graphics.Color.red(r0)
            int r1 = 111 - r1
            byte r1 = (byte) r1
            java.lang.String r2 = ""
            int r3 = android.text.TextUtils.indexOf(r2, r2, r0, r0)
            int r3 = 11 - r3
            r4 = 1
            java.lang.Object[] r5 = new java.lang.Object[r4]
            java.lang.String r6 = "\u0015\u0003\u0007\u0010\u0004\u0003\u0004\r\u0012\u000f㙘"
            f(r1, r3, r6, r5)
            r1 = r5[r0]
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r1 = r1.intern()
            r3 = 0
            java.lang.String r1 = r7.getString(r1, r3)
            if (r1 == 0) goto L96
            int r1 = com.assaabloy.mobilekeys.api.internal.q.x.c
            int r1 = r1 + 91
            int r5 = r1 % 128
            com.assaabloy.mobilekeys.api.internal.q.x.g = r5
            int r1 = r1 % 2
            java.lang.String r5 = "\u0011\u0012\u0004\u0017\u0016\u0007\u0006\u0007\u0006\u0015㘪"
            if (r1 != 0) goto L60
            r1 = 106(0x6a, float:1.49E-43)
            int r2 = android.text.TextUtils.indexOf(r2, r2, r0, r0)
            int r1 = r1 / r2
            byte r1 = (byte) r1
            r2 = 40
            int r6 = android.graphics.Color.blue(r4)
            int r2 = r2 >> r6
            java.lang.Object[] r6 = new java.lang.Object[r4]
            f(r1, r2, r5, r6)
            r1 = r6[r0]
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r1 = r1.intern()
            java.lang.String r7 = r7.getString(r1, r3)
            if (r7 != 0) goto L8e
            goto L80
        L60:
            int r1 = android.text.TextUtils.indexOf(r2, r2, r0, r0)
            int r1 = 65 - r1
            byte r1 = (byte) r1
            int r2 = android.graphics.Color.blue(r0)
            int r2 = 11 - r2
            java.lang.Object[] r6 = new java.lang.Object[r4]
            f(r1, r2, r5, r6)
            r1 = r6[r0]
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r1 = r1.intern()
            java.lang.String r7 = r7.getString(r1, r3)
            if (r7 != 0) goto L8e
        L80:
            int r7 = com.assaabloy.mobilekeys.api.internal.q.x.c
            int r7 = r7 + 101
            int r1 = r7 % 128
            com.assaabloy.mobilekeys.api.internal.q.x.g = r1
            int r7 = r7 % 2
            if (r7 != 0) goto L8d
            return r0
        L8d:
            return r4
        L8e:
            int r7 = com.assaabloy.mobilekeys.api.internal.q.x.g
            int r7 = r7 + 39
            int r7 = r7 % 128
            com.assaabloy.mobilekeys.api.internal.q.x.c = r7
        L96:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.q.x.a(android.content.SharedPreferences):boolean");
    }

    private static SharedPreferences d(Context context) throws Throwable {
        g = (c + 1) % 128;
        Object[] objArr = new Object[1];
        f((byte) (TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 59), (KeyEvent.getMaxKeyCode() >> 16) + 7, "\u0001\r\u0018\r\r\b㘺", objArr);
        SharedPreferences sharedPreferences = context.getSharedPreferences(((String) objArr[0]).intern(), 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, ResidentOffersDataFactory.EMPTY_STRING);
        int i = c + 97;
        g = i % 128;
        if (i % 2 != 0) {
            return sharedPreferences;
        }
        throw null;
    }

    @NotNull
    private static b e(@NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, ResidentOffersDataFactory.EMPTY_STRING);
        l lVar = new l(sharedPreferences);
        int i = g + 85;
        c = i % 128;
        if (i % 2 == 0) {
            return lVar;
        }
        throw null;
    }

    private static void f(byte b2, int i, String str, Object[] objArr) throws Throwable {
        int i2;
        int length;
        char[] cArr;
        int i3;
        char[] charArray = str != null ? str.toCharArray() : str;
        com.e.b.f fVar = new com.e.b.f();
        char[] cArr2 = a;
        Class cls = Integer.TYPE;
        char c2 = '0';
        char c3 = 2;
        int i4 = 0;
        if (cArr2 != null) {
            int i5 = $10 + 65;
            $11 = i5 % 128;
            if (i5 % 2 == 0) {
                length = cArr2.length;
                cArr = new char[length];
                i3 = 1;
            } else {
                length = cArr2.length;
                cArr = new char[length];
                i3 = 0;
            }
            while (i3 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr2[i3])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-725354824);
                    if (objE == null) {
                        byte b3 = (byte) i4;
                        byte b4 = b3;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i4) + 2118, TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, c2, i4) + 21, (char) (15338 - (ViewConfiguration.getScrollBarSize() >> 8)), 1923600289, false, $$c(b3, b4, (byte) (b4 - 1)), new Class[]{cls});
                    }
                    cArr[i3] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i3++;
                    c3 = c3;
                    c2 = '0';
                    i4 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            cArr2 = cArr;
        }
        char c4 = c3;
        Object[] objArr3 = {Integer.valueOf(b)};
        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-725354824);
        if (objE2 == null) {
            byte b5 = (byte) 0;
            byte b10 = b5;
            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(2118 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), 20 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0), (char) (15338 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0)), 1923600289, false, $$c(b5, b10, (byte) (b10 - 1)), new Class[]{cls});
        }
        char cCharValue = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
        char[] cArr3 = new char[i];
        if (i % 2 != 0) {
            $10 = ($11 + 19) % 128;
            i2 = i - 1;
            cArr3[i2] = (char) (charArray[i2] - b2);
        } else {
            i2 = i;
        }
        if (i2 > 1) {
            int i10 = 0;
            while (true) {
                fVar.a = i10;
                int i11 = fVar.a;
                if (i11 >= i2) {
                    break;
                }
                char c5 = charArray[i11];
                fVar.c = c5;
                char c10 = charArray[i11 + 1];
                fVar.d = c10;
                if (c5 == c10) {
                    cArr3[i11] = (char) (c5 - b2);
                    cArr3[i11 + 1] = (char) (c10 - b2);
                } else {
                    Object[] objArr4 = new Object[13];
                    objArr4[12] = fVar;
                    objArr4[11] = Integer.valueOf(cCharValue);
                    objArr4[10] = fVar;
                    objArr4[9] = fVar;
                    objArr4[8] = Integer.valueOf(cCharValue);
                    objArr4[7] = fVar;
                    objArr4[6] = fVar;
                    objArr4[5] = Integer.valueOf(cCharValue);
                    objArr4[4] = fVar;
                    objArr4[3] = fVar;
                    objArr4[c4] = Integer.valueOf(cCharValue);
                    objArr4[1] = fVar;
                    objArr4[0] = fVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1841057700);
                    if (objE3 == null) {
                        int iIndexOf = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 2386;
                        int iLastIndexOf = 16 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0');
                        char c11 = (char) (4678 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)));
                        Class cls2 = Integer.TYPE;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf, iLastIndexOf, c11, -875006275, false, "H", new Class[]{Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                    int i12 = fVar.j;
                    if (iIntValue == i12) {
                        $11 = ($10 + 1) % 128;
                        Object[] objArr5 = new Object[11];
                        objArr5[10] = fVar;
                        objArr5[9] = Integer.valueOf(cCharValue);
                        objArr5[8] = fVar;
                        objArr5[7] = Integer.valueOf(cCharValue);
                        objArr5[6] = Integer.valueOf(cCharValue);
                        objArr5[5] = fVar;
                        objArr5[4] = fVar;
                        objArr5[3] = Integer.valueOf(cCharValue);
                        objArr5[c4] = Integer.valueOf(cCharValue);
                        objArr5[1] = fVar;
                        objArr5[0] = fVar;
                        Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(484423241);
                        if (objE4 == null) {
                            int maxKeyCode = (KeyEvent.getMaxKeyCode() >> 16) + 1199;
                            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0) + 18;
                            char deadChar = (char) KeyEvent.getDeadChar(0, 0);
                            byte b11 = (byte) 0;
                            byte b12 = (byte) (b11 + 1);
                            String str$$c = $$c(b11, b12, (byte) (-b12));
                            Class cls3 = Integer.TYPE;
                            objE4 = com.assaabloy.mobilekeys.api.internal.e.a(maxKeyCode, iMakeMeasureSpec, deadChar, -1162113200, false, str$$c, new Class[]{Object.class, Object.class, cls3, cls3, Object.class, Object.class, cls3, cls3, Object.class, cls3, Object.class});
                        }
                        int iIntValue2 = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                        int i13 = (fVar.e * cCharValue) + fVar.j;
                        int i14 = fVar.a;
                        cArr3[i14] = cArr2[iIntValue2];
                        cArr3[i14 + 1] = cArr2[i13];
                    } else {
                        int i15 = fVar.b;
                        int i16 = fVar.e;
                        if (i15 == i16) {
                            int i17 = ($11 + 33) % 128;
                            $10 = i17;
                            int i18 = ((fVar.h + cCharValue) - 1) % cCharValue;
                            fVar.h = i18;
                            int i19 = ((i12 + cCharValue) - 1) % cCharValue;
                            fVar.j = i19;
                            int i20 = (i16 * cCharValue) + i19;
                            int i21 = fVar.a;
                            cArr3[i21] = cArr2[(i15 * cCharValue) + i18];
                            cArr3[i21 + 1] = cArr2[i20];
                            $11 = (i17 + 87) % 128;
                        } else {
                            int i22 = (i15 * cCharValue) + i12;
                            int i23 = (i16 * cCharValue) + fVar.h;
                            int i24 = fVar.a;
                            cArr3[i24] = cArr2[i22];
                            cArr3[i24 + 1] = cArr2[i23];
                        }
                        i10 = fVar.a + 2;
                    }
                }
                i10 = fVar.a + 2;
            }
        }
        for (int i25 = 0; i25 < i; i25++) {
            cArr3[i25] = (char) (cArr3[i25] ^ 13722);
        }
        objArr[0] = new String(cArr3);
    }

    static void init$0() {
        $$a = new byte[]{19, -18, 51, 48};
        $$b = 74;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.q.e.d
    @NotNull
    public final com.assaabloy.mobilekeys.api.internal.q.e.d.EnumC0104d b() throws Throwable {
        SharedPreferences sharedPreferencesD = d(this.e);
        if (!a(sharedPreferencesD)) {
            return com.assaabloy.mobilekeys.api.internal.q.e.d.EnumC0104d.c;
        }
        c = (g + 27) % 128;
        b bVarA = a();
        b bVarE = e(sharedPreferencesD);
        Log4KeysLogger log4KeysLogger = this.d;
        Object[] objArr = new Object[1];
        f((byte) (31 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)), KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 40, "\u0000\u0002\u0017\u0010\u0013\u000b\u0003\u000b\u0016\u0017\u0003\u0017\u000e\u0010\u0014\f\u0013\u0011㘉㘉\u0003\u000b\u0016\u0017\u0016\u0013\u0007\u0002\n\f\u0017\u0014\u0016\u0007\u0002\f\n\f\u0013\u0012", objArr);
        log4KeysLogger.warn(((String) objArr[0]).intern());
        if (t.c(bVarA, bVarE, sharedPreferencesD)) {
            g = (c + 29) % 128;
            return com.assaabloy.mobilekeys.api.internal.q.e.d.EnumC0104d.d;
        }
        com.assaabloy.mobilekeys.api.internal.q.e.d.EnumC0104d enumC0104d = com.assaabloy.mobilekeys.api.internal.q.e.d.EnumC0104d.a;
        int i = c + 45;
        g = i % 128;
        if (i % 2 == 0) {
            int i2 = 73 / 0;
        }
        return enumC0104d;
    }

    @NotNull
    private b a() {
        v vVar = new v(new a(this.e));
        int i = g + 109;
        c = i % 128;
        if (i % 2 == 0) {
            return vVar;
        }
        throw null;
    }
}
