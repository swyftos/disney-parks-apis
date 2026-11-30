package com.assaabloy.mobilekeys.api.internal;

import android.graphics.Color;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import java.util.Date;

/* JADX INFO: loaded from: classes13.dex */
public class n {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$f = null;
    private static final int $$g = 0;
    private static int $10;
    private static int $11;
    private static int c;
    private static int d;
    private static int e;
    private int a;
    private Date b;

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0026). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$h(int r6, int r7, byte r8) {
        /*
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.n.$$f
            int r8 = r8 * 2
            int r8 = r8 + 102
            int r7 = r7 * 4
            int r7 = r7 + 1
            int r6 = r6 + 4
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L14
            r3 = r7
            r4 = r2
            goto L26
        L14:
            r3 = r2
        L15:
            int r6 = r6 + 1
            int r4 = r3 + 1
            byte r5 = (byte) r8
            r1[r3] = r5
            if (r4 != r7) goto L24
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L24:
            r3 = r0[r6]
        L26:
            int r8 = r8 + r3
            r3 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.n.$$h(int, int, byte):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        c = 0;
        e = 1;
        d = -2108220367;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x018d  */
    /* JADX WARN: Code duplicated, block: B:42:0x018e  */
    private static void B(int i, boolean z, String str, int i2, int i3, Object[] objArr) throws Throwable {
        char[] charArray;
        Throwable cause;
        long j;
        int i4 = $11;
        $10 = (i4 + 19) % 128;
        if (str != null) {
            int i5 = i4 + 3;
            $10 = i5 % 128;
            if (i5 % 2 != 0) {
                charArray = str.toCharArray();
                int i10 = 74 / 0;
            } else {
                charArray = str.toCharArray();
            }
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        com.e.b.m mVar = new com.e.b.m();
        char[] cArr2 = new char[i2];
        mVar.d = 0;
        while (true) {
            int i11 = mVar.d;
            if (i11 >= i2) {
                break;
            }
            $11 = ($10 + 39) % 128;
            char c2 = cArr[i11];
            mVar.e = c2;
            char c3 = (char) (i3 + c2);
            cArr2[i11] = c3;
            try {
                Object[] objArr2 = {Integer.valueOf(c3), Integer.valueOf(d)};
                Object objE = e.e(-1799938123);
                if (objE == null) {
                    j = 0;
                    int i12 = 1274 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                    int i13 = (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 19;
                    char cRgb = (char) (Color.rgb(0, 0, 0) + 16777216);
                    byte b = (byte) (-1);
                    byte b2 = (byte) (b + 1);
                    String str$$h = $$h(b, b2, b2);
                    Class cls = Integer.TYPE;
                    objE = e.a(i12, i13, cRgb, 852698796, false, str$$h, new Class[]{cls, cls});
                } else {
                    j = 0;
                }
                cArr2[i11] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {mVar, mVar};
                Object objE2 = e.e(224540892);
                if (objE2 == null) {
                    byte b3 = (byte) (-1);
                    byte b4 = (byte) (b3 + 1);
                    objE2 = e.a(1162 - (ViewConfiguration.getGlobalActionKeyTimeout() > j ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == j ? 0 : -1)), 19 - View.MeasureSpec.makeMeasureSpec(0, 0), (char) (4786 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)), -1425669691, false, $$h(b3, b4, (byte) (b4 + 1)), new Class[]{Object.class, Object.class});
                }
                ((Method) objE2).invoke(null, objArr3);
                $10 = ($11 + 37) % 128;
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
        if (i > 0) {
            $10 = ($11 + 115) % 128;
            mVar.c = i;
            char[] cArr3 = new char[i2];
            System.arraycopy(cArr2, 0, cArr3, 0, i2);
            int i14 = mVar.c;
            System.arraycopy(cArr3, 0, cArr2, i2 - i14, i14);
            int i15 = mVar.c;
            System.arraycopy(cArr3, i15, cArr2, 0, i2 - i15);
        }
        if (z) {
            char[] cArr4 = new char[i2];
            mVar.d = 0;
            while (true) {
                int i16 = mVar.d;
                if (i16 >= i2) {
                    break;
                }
                cArr4[i16] = cArr2[(i2 - i16) - 1];
                Object[] objArr4 = {mVar, mVar};
                Object objE3 = e.e(224540892);
                if (objE3 == null) {
                    byte b5 = (byte) (-1);
                    byte b10 = (byte) (b5 + 1);
                    objE3 = e.a(1162 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), 18 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0), (char) ((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 4786), -1425669691, false, $$h(b5, b10, (byte) (b10 + 1)), new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
            }
            cArr2 = cArr4;
        }
        objArr[0] = new String(cArr2);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0026). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void C(short r5, byte r6, short r7, java.lang.Object[] r8) {
        /*
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.n.$$a
            int r5 = r5 * 2
            int r5 = r5 + 4
            int r6 = 100 - r6
            int r7 = r7 * 3
            int r7 = 1 - r7
            byte[] r1 = new byte[r7]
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
            int r3 = r3 + 1
            if (r3 != r7) goto L24
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            r8[r2] = r5
            return
        L24:
            r4 = r0[r5]
        L26:
            int r6 = r6 + r4
            int r5 = r5 + 1
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.n.C(short, byte, short, java.lang.Object[]):void");
    }

    /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
        java.util.NoSuchElementException
        	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
        	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
        	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
        	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
        	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
        */
    public static java.lang.Object[] e(android.content.Context r32, int r33, int r34, int r35) {
        /*
            Method dump skipped, instruction units count: 1419
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.n.e(android.content.Context, int, int, int):java.lang.Object[]");
    }

    static void init$0() {
        $$a = new byte[]{74, 53, -122, 27};
        $$b = 132;
    }

    static void init$1() {
        $$f = new byte[]{83, 27, 107, -117};
        $$g = 218;
    }

    public final int b() {
        int i = (e + 103) % 128;
        c = i;
        int i2 = this.a;
        e = (i + 77) % 128;
        return i2;
    }

    public final void c(long j) {
        int i = e + 15;
        c = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
        if (j != -1) {
            this.b = new Date(j);
            e = (c + 117) % 128;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Date getLastServerSyncDate() {
        if (this.b != null) {
            Date date = new Date(this.b.getTime());
            e = (c + 35) % 128;
            return date;
        }
        int i = e + 57;
        c = i % 128;
        if (i % 2 != 0) {
            int i2 = 30 / 0;
        }
        return null;
    }

    protected final void c(int i) {
        int i2 = e;
        this.a = i;
        int i3 = i2 + 11;
        c = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }
}
