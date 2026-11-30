package com.assaabloy.mobilekeys.api.internal.statistics;

import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import kotlin.Pair;
import kotlin.TuplesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class w extends ai {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int a;

    @NotNull
    private static final String b;

    @NotNull
    private static final String c;
    private static char[] d;
    private static int e;

    public static final class c {
        private c() {
        }

        public /* synthetic */ c(byte b) {
            this();
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0024). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0022
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(byte r6, int r7, byte r8) {
        /*
            int r7 = r7 + 117
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.statistics.w.$$a
            int r6 = r6 * 2
            int r6 = 1 - r6
            int r8 = r8 * 2
            int r8 = r8 + 4
            byte[] r1 = new byte[r6]
            r2 = 0
            if (r0 != 0) goto L14
            r3 = r6
            r5 = r2
            goto L24
        L14:
            r3 = r2
        L15:
            byte r4 = (byte) r7
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r6) goto L22
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L22:
            r3 = r0[r8]
        L24:
            int r7 = r7 + r3
            int r8 = r8 + 1
            r3 = r5
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.statistics.w.$$c(byte, int, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        a = 0;
        e = 1;
        e();
        new c((byte) 0);
        Object[] objArr = new Object[1];
        f(true, "\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0000", new int[]{1, 11, 0, 0}, objArr);
        b = ((String) objArr[0]).intern();
        Object[] objArr2 = new Object[1];
        f(true, "\u0001\u0000\u0001\u0001\u0001\u0001", new int[]{12, 6, 0, 0}, objArr2);
        c = ((String) objArr2[0]).intern();
        int i = a + 123;
        e = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public w(int i) throws Throwable {
        z.b bVar = z.b.f;
        Pair pair = TuplesKt.to(b, Integer.valueOf(i));
        String str = c;
        Object[] objArr = new Object[1];
        f(false, "\u0000", new int[]{0, 1, 52, 0}, objArr);
        super(bVar, pair, TuplesKt.to(str, ((String) objArr[0]).intern()));
    }

    static void e() {
        d = new char[]{31682, 31689, 31620, 31620, 31642, 31642, 31619, 31673, 31688, 31650, 31652, 31678, 31689, 31620, 31620, 31642, 31642, 31635};
    }

    private static void f(boolean z, String str, int[] iArr, Object[] objArr) throws Throwable {
        int i;
        String str2 = str;
        int i2 = $10 + 67;
        $11 = i2 % 128;
        Object bytes = str2;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (str2 != null) {
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        com.e.b.s sVar = new com.e.b.s();
        int i3 = 0;
        int i4 = iArr[0];
        int i5 = iArr[1];
        int i10 = iArr[2];
        int i11 = iArr[3];
        char[] cArr = d;
        Class cls = Integer.TYPE;
        if (cArr != null) {
            int length = cArr.length;
            char[] cArr2 = new char[length];
            int i12 = 0;
            while (i12 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr[i12])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(150973853);
                    if (objE == null) {
                        byte b2 = (byte) i3;
                        byte b3 = (byte) (b2 + 3);
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 1934, (ViewConfiguration.getKeyRepeatDelay() >> 16) + 20, (char) (ViewConfiguration.getFadingEdgeLength() >> 16), -1365535612, false, $$c(b2, b3, (byte) (b3 - 3)), new Class[]{cls});
                    }
                    cArr2[i12] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i12++;
                    bArr = bArr;
                    i3 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            cArr = cArr2;
        }
        byte[] bArr2 = bArr;
        char[] cArr3 = new char[i5];
        System.arraycopy(cArr, i4, cArr3, 0, i5);
        if (bArr2 != null) {
            char[] cArr4 = new char[i5];
            sVar.e = 0;
            char c2 = 0;
            while (true) {
                int i13 = sVar.e;
                if (i13 >= i5) {
                    break;
                }
                if (bArr2[i13] == 1) {
                    Object[] objArr3 = {Integer.valueOf(cArr3[i13]), Integer.valueOf(c2)};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-755456832);
                    if (objE2 == null) {
                        byte b4 = (byte) 0;
                        byte b5 = (byte) (b4 + 1);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1659 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), 18 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'), (char) ExpandableListView.getPackedPositionType(0L), 1956421081, false, $$c(b4, b5, (byte) (b5 - 1)), new Class[]{cls, cls});
                    }
                    cArr4[i13] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                    $11 = ($10 + 99) % 128;
                } else {
                    Object[] objArr4 = {Integer.valueOf(cArr3[i13]), Integer.valueOf(c2)};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(511204739);
                    if (objE3 == null) {
                        byte b10 = (byte) 0;
                        byte b11 = b10;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1621 - View.getDefaultSize(0, 0), ExpandableListView.getPackedPositionType(0L) + 18, (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16), -1206098790, false, $$c(b10, b11, b11), new Class[]{cls, cls});
                    }
                    cArr4[i13] = ((Character) ((Method) objE3).invoke(null, objArr4)).charValue();
                }
                c2 = cArr4[sVar.e];
                Object[] objArr5 = {sVar, sVar};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-258857249);
                if (objE4 == null) {
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getScrollBarSize() >> 8) + 421, 55 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), (char) (KeyEvent.getMaxKeyCode() >> 16), 1458970566, false, "w", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
            }
            cArr3 = cArr4;
        }
        if (i11 > 0) {
            char[] cArr5 = new char[i5];
            i = 0;
            System.arraycopy(cArr3, 0, cArr5, 0, i5);
            int i14 = i5 - i11;
            System.arraycopy(cArr5, 0, cArr3, i14, i11);
            System.arraycopy(cArr5, i11, cArr3, 0, i14);
        } else {
            i = 0;
        }
        if (z) {
            $10 = ($11 + 21) % 128;
            char[] cArr6 = new char[i5];
            sVar.e = i;
            while (true) {
                int i15 = sVar.e;
                if (i15 >= i5) {
                    break;
                }
                cArr6[i15] = cArr3[(i5 - i15) - 1];
                sVar.e = i15 + 1;
            }
            cArr3 = cArr6;
        }
        if (i10 > 0) {
            sVar.e = 0;
            while (true) {
                int i16 = sVar.e;
                if (i16 >= i5) {
                    break;
                }
                cArr3[i16] = (char) (cArr3[i16] - iArr[2]);
                sVar.e = i16 + 1;
            }
        }
        objArr[0] = new String(cArr3);
    }

    static void init$0() {
        $$a = new byte[]{100, 45, -127, -123};
        $$b = 209;
    }
}
