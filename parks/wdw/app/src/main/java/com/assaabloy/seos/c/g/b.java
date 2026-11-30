package com.assaabloy.seos.c.g;

import android.graphics.Color;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.j;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes13.dex */
public final class b implements a {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static long e;

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x0027). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(short r6, short r7, byte r8) {
        /*
            int r8 = r8 * 2
            int r8 = r8 + 1
            byte[] r0 = com.assaabloy.seos.c.g.b.$$a
            int r6 = r6 * 57
            int r6 = 122 - r6
            int r7 = r7 + 4
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r6
            r6 = r8
            r5 = r2
            goto L27
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r6
            int r7 = r7 + 1
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r8) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L25:
            r3 = r0[r7]
        L27:
            int r6 = r6 + r3
            r3 = r5
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.g.b.$$c(short, short, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        e = 4271945309504263309L;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0142  */
    /* JADX WARN: Code duplicated, block: B:33:0x0143  */
    private static void a(String str, int i, Object[] objArr) throws Throwable {
        char[] charArray;
        Throwable cause;
        long j;
        int i2;
        if (str != null) {
            $10 = ($11 + 47) % 128;
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        j jVar = new j();
        jVar.c = i;
        int length = cArr.length;
        long[] jArr = new long[length];
        jVar.d = 0;
        while (true) {
            int i3 = jVar.d;
            if (i3 >= cArr.length) {
                break;
            }
            try {
                Object[] objArr2 = {Integer.valueOf(cArr[i3]), jVar, jVar};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1881854752);
                if (objE == null) {
                    j = 0;
                    byte b = (byte) 0;
                    byte b2 = (byte) (b - 1);
                    i2 = -1500649909;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getWindowTouchSlop() >> 8) + 1236, 18 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), (char) (ViewConfiguration.getEdgeSlop() >> 16), 699471353, false, $$c(b, b2, (byte) (b2 + 1)), new Class[]{Integer.TYPE, Object.class, Object.class});
                } else {
                    j = 0;
                    i2 = -1500649909;
                }
                jArr[i3] = ((Long) ((Method) objE).invoke(null, objArr2)).longValue() ^ (e ^ (-7096014240360990763L));
                Object[] objArr3 = {jVar, jVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i2);
                if (objE2 == null) {
                    byte b3 = (byte) 1;
                    byte b4 = (byte) (-b3);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(975 - ExpandableListView.getPackedPositionChild(j), Color.alpha(0) + 19, (char) (8784 - (ViewConfiguration.getMaximumFlingVelocity() >> 16)), 15327058, false, $$c(b3, b4, (byte) (b4 + 1)), new Class[]{Object.class, Object.class});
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
            int i4 = jVar.d;
            if (i4 >= cArr.length) {
                break;
            }
            $10 = ($11 + 27) % 128;
            cArr2[i4] = (char) jArr[i4];
            Object[] objArr4 = {jVar, jVar};
            Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1500649909);
            if (objE3 == null) {
                byte b5 = (byte) 1;
                byte b10 = (byte) (-b5);
                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(ExpandableListView.getPackedPositionGroup(0L) + 976, TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 19, (char) ((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 8784), 15327058, false, $$c(b5, b10, (byte) (b10 + 1)), new Class[]{Object.class, Object.class});
            }
            ((Method) objE3).invoke(null, objArr4);
        }
        String str2 = new String(cArr2);
        int i5 = $10 + 55;
        $11 = i5 % 128;
        if (i5 % 2 != 0) {
            objArr[0] = str2;
        } else {
            int i10 = 75 / 0;
            objArr[0] = str2;
        }
    }

    static void init$0() {
        $$a = new byte[]{104, -108, 33, 122};
        $$b = 42;
    }

    @Override // com.assaabloy.seos.c.g.a
    public final d b(com.assaabloy.seos.c.g gVar, boolean z) throws Throwable {
        StringBuilder sb = new StringBuilder();
        Object[] objArr = new Object[1];
        a("ꌚໜ\uf8bdꨑᐼ옎뇟掁췷뽵楒퓓蛦炪≕谂縻⧊鯊", Color.green(0) + 44497, objArr);
        sb.append(((String) objArr[0]).intern());
        sb.append(b.class.getSimpleName());
        throw new IllegalStateException(sb.toString());
    }
}
