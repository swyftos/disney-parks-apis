package com.assaabloy.mobilekeys.common.c.e;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.common.tools.HexUtils;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class b {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10;
    private static int $11;
    private static long a;
    private static int b;
    private static char c;
    private static int d;
    private static int e;

    /* JADX WARN: Code duplicated, block: B:10:0x0020  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0020 -> B:11:0x0024). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0020
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$e(int r5, byte r6, byte r7) {
        /*
            int r7 = 121 - r7
            byte[] r0 = com.assaabloy.mobilekeys.common.c.e.b.$$c
            int r5 = r5 * 2
            int r5 = 4 - r5
            int r6 = r6 * 3
            int r1 = r6 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L14
            r4 = r5
            r3 = r2
            goto L24
        L14:
            r3 = r2
        L15:
            byte r4 = (byte) r7
            r1[r3] = r4
            if (r3 != r6) goto L20
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L20:
            int r3 = r3 + 1
            r4 = r0[r5]
        L24:
            int r5 = r5 + 1
            int r4 = -r4
            int r7 = r7 + r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.common.c.e.b.$$e(int, byte, byte):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        d = 0;
        b = 1;
        a = -5063132714524906105L;
        e = 552070274;
        c = (char) 28039;
    }

    public static final String a(@NotNull byte[] bArr) {
        d = (b + 17) % 128;
        Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
        String hex = HexUtils.toHex(bArr);
        int i = d + 87;
        b = i % 128;
        if (i % 2 == 0) {
            int i2 = 99 / 0;
        }
        return hex;
    }

    /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
        java.util.NoSuchElementException
        	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
        	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
        	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
        	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
        	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
        */
    public static java.lang.Object[] d(android.content.Context r30, int r31, int r32, int r33) {
        /*
            Method dump skipped, instruction units count: 1421
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.common.c.e.b.d(android.content.Context, int, int, int):java.lang.Object[]");
    }

    private static void f(int i, String str, String str2, char c2, String str3, Object[] objArr) throws Throwable {
        char[] charArray;
        char[] charArray2;
        if (str3 != null) {
            charArray = str3.toCharArray();
            $10 = ($11 + 99) % 128;
        } else {
            charArray = str3;
        }
        char[] cArr = charArray;
        char[] charArray3 = str2 != null ? str2.toCharArray() : str2;
        if (str != null) {
            $10 = ($11 + 89) % 128;
            charArray2 = str.toCharArray();
        } else {
            charArray2 = str;
        }
        char[] cArr2 = charArray2;
        com.e.b.h hVar = new com.e.b.h();
        int length = cArr.length;
        char[] cArr3 = new char[length];
        int length2 = cArr2.length;
        char[] cArr4 = new char[length2];
        int i2 = 0;
        System.arraycopy(cArr, 0, cArr3, 0, length);
        System.arraycopy(cArr2, 0, cArr4, 0, length2);
        cArr3[0] = (char) (cArr3[0] ^ c2);
        int i3 = 2;
        cArr4[2] = (char) (cArr4[2] + ((char) i));
        int length3 = charArray3.length;
        char[] cArr5 = new char[length3];
        hVar.d = 0;
        while (hVar.d < length3) {
            try {
                Object[] objArr2 = {hVar};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(362015621);
                if (objE == null) {
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i2) + 841, (ViewConfiguration.getLongPressTimeout() >> 16) + 16, (char) (59308 - (ViewConfiguration.getMaximumFlingVelocity() >> 16)), -1275604324, false, "s", new Class[]{Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                Object[] objArr3 = {hVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-700690952);
                if (objE2 == null) {
                    byte b2 = (byte) i2;
                    byte b3 = b2;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getEdgeSlop() >> 16) + 1199, (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 18, (char) (ViewConfiguration.getScrollDefaultDelay() >> 16), 1884845281, false, $$e(b2, b3, (byte) (b3 | 8)), new Class[]{Object.class});
                }
                int iIntValue2 = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                int i4 = cArr3[hVar.d % 4] * 32718;
                Object[] objArr4 = new Object[3];
                objArr4[i3] = Integer.valueOf(cArr4[iIntValue]);
                objArr4[1] = Integer.valueOf(i4);
                objArr4[i2] = hVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(2118440965);
                Class cls = Integer.TYPE;
                if (objE3 == null) {
                    byte b4 = (byte) i2;
                    byte b5 = b4;
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(2138 - ExpandableListView.getPackedPositionType(0L), 20 - ExpandableListView.getPackedPositionGroup(0L), (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), -668933860, false, $$e(b4, b5, (byte) (b5 | 9)), new Class[]{Object.class, cls, cls});
                }
                ((Method) objE3).invoke(null, objArr4);
                int i5 = cArr3[iIntValue2] * 32718;
                int i10 = i3;
                Object[] objArr5 = new Object[i10];
                objArr5[1] = Integer.valueOf(cArr4[iIntValue]);
                objArr5[0] = Integer.valueOf(i5);
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-378725242);
                if (objE4 == null) {
                    byte b10 = (byte) 0;
                    byte b11 = b10;
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(2040 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), 20 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), (char) Color.argb(0, 0, 0, 0), 1325999519, false, $$e(b10, b11, b11), new Class[]{cls, cls});
                }
                cArr4[iIntValue2] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                char c3 = hVar.e;
                cArr3[iIntValue2] = c3;
                int i11 = hVar.d;
                cArr5[i11] = (char) (((((long) (c3 ^ charArray3[i11])) ^ (a ^ (-5063132714524906105L))) ^ ((long) ((int) (((long) e) ^ (-5063132714524906105L))))) ^ ((long) ((char) (((long) c) ^ (-5063132714524906105L)))));
                hVar.d = i11 + 1;
                i3 = i10;
                i2 = 0;
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        }
        objArr[0] = new String(cArr5);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0026). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0022
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void g(int r5, int r6, int r7, java.lang.Object[] r8) {
        /*
            byte[] r0 = com.assaabloy.mobilekeys.common.c.e.b.$$a
            int r5 = r5 * 4
            int r1 = r5 + 1
            int r7 = r7 * 4
            int r7 = 4 - r7
            int r6 = 100 - r6
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L14
            r4 = r7
            r3 = r2
            goto L26
        L14:
            r3 = r2
        L15:
            byte r4 = (byte) r6
            r1[r3] = r4
            if (r3 != r5) goto L22
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            r8[r2] = r5
            return
        L22:
            int r3 = r3 + 1
            r4 = r0[r7]
        L26:
            int r7 = r7 + 1
            int r6 = r6 + r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.common.c.e.b.g(int, int, int, java.lang.Object[]):void");
    }

    static void init$0() {
        $$a = new byte[]{47, 108, 6, -120};
        $$b = 131;
    }

    static void init$1() {
        $$c = new byte[]{44, -21, -35, 109};
        $$d = 190;
    }
}
