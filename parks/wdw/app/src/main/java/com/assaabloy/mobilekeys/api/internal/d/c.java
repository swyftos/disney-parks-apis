package com.assaabloy.mobilekeys.api.internal.d;

import android.graphics.ImageFormat;
import android.os.Process;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes13.dex */
final class c implements Runnable {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int b;
    private static char[] c;
    private static boolean f;
    private static boolean h;
    private static int i;
    private static int j;
    private b a;
    private boolean d = false;
    private final Executor e;

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x0029). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(int r5, int r6, short r7) {
        /*
            int r6 = r6 * 3
            int r6 = 3 - r6
            int r7 = r7 * 2
            int r0 = r7 + 1
            byte[] r1 = com.assaabloy.mobilekeys.api.internal.d.c.$$a
            int r5 = r5 * 4
            int r5 = 103 - r5
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L17
            r4 = r5
            r5 = r7
            r3 = r2
            goto L29
        L17:
            r3 = r2
        L18:
            int r6 = r6 + 1
            byte r4 = (byte) r5
            r0[r3] = r4
            if (r3 != r7) goto L25
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            return r5
        L25:
            int r3 = r3 + 1
            r4 = r1[r6]
        L29:
            int r5 = r5 + r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.d.c.$$c(int, int, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        j = 0;
        i = 1;
        c = new char[]{10445, 10296, 10286, 10278, 10489, 10273, 10277, 10287, 10300, 10301, 10256, 10302, 10282, 10276, 10281, 10285, 10488};
        b = 359803033;
        h = true;
        f = true;
    }

    public c(b bVar, Executor executor) {
        this.a = bVar;
        this.e = executor;
    }

    private static void g(int[] iArr, int i2, String str, String str2, Object[] objArr) throws Throwable {
        String str3 = str2;
        int i3 = $11;
        $10 = (i3 + 13) % 128;
        Object bytes = str3;
        if (str3 != null) {
            int i4 = i3 + 103;
            $10 = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 21 / 0;
                bytes = str3.getBytes("ISO-8859-1");
            } else {
                bytes = str3.getBytes("ISO-8859-1");
            }
        }
        byte[] bArr = (byte[]) bytes;
        char[] charArray = str != null ? str.toCharArray() : str;
        com.e.b.i iVar = new com.e.b.i();
        char[] cArr = c;
        Class cls = Integer.TYPE;
        if (cArr != null) {
            int length = cArr.length;
            char[] cArr2 = new char[length];
            for (int i10 = 0; i10 < length; i10++) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr[i10])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1324525669);
                    if (objE == null) {
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(282 - (ViewConfiguration.getWindowTouchSlop() >> 8), 46 - (ViewConfiguration.getJumpTapTimeout() >> 16), (char) (1 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))), 392785538, false, "i", new Class[]{cls});
                    }
                    cArr2[i10] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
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
        Object[] objArr3 = {Integer.valueOf(b)};
        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1931699853);
        if (objE2 == null) {
            byte b2 = (byte) 0;
            byte b3 = b2;
            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1678 - (Process.myTid() >> 22), TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 21, (char) ((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 8384), 716742762, false, $$c(b2, b3, b3), new Class[]{cls});
        }
        int iIntValue = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
        if (f) {
            int length2 = bArr.length;
            iVar.d = length2;
            char[] cArr3 = new char[length2];
            iVar.a = 0;
            while (true) {
                int i11 = iVar.a;
                int i12 = iVar.d;
                if (i11 >= i12) {
                    objArr[0] = new String(cArr3);
                    return;
                }
                cArr3[i11] = (char) (cArr[bArr[(i12 - 1) - i11] + i2] - iIntValue);
                Object[] objArr4 = {iVar, iVar};
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                if (objE3 == null) {
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(236 - View.getDefaultSize(0, 0), 46 - (ViewConfiguration.getTapTimeout() >> 16), (char) (41136 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING)), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
            }
        } else if (h) {
            int length3 = charArray.length;
            iVar.d = length3;
            char[] cArr4 = new char[length3];
            iVar.a = 0;
            while (true) {
                int i13 = iVar.a;
                int i14 = iVar.d;
                if (i13 >= i14) {
                    objArr[0] = new String(cArr4);
                    return;
                }
                $10 = ($11 + 35) % 128;
                cArr4[i13] = (char) (cArr[charArray[(i14 - 1) - i13] - i2] - iIntValue);
                Object[] objArr5 = {iVar, iVar};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                if (objE4 == null) {
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getLongPressTimeout() >> 16) + 236, 45 - ImageFormat.getBitsPerPixel(0), (char) (41136 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0')), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
            }
        } else {
            int length4 = iArr.length;
            iVar.d = length4;
            char[] cArr5 = new char[length4];
            iVar.a = 0;
            while (true) {
                int i15 = iVar.a;
                int i16 = iVar.d;
                if (i15 >= i16) {
                    objArr[0] = new String(cArr5);
                    return;
                } else {
                    cArr5[i15] = (char) (cArr[iArr[(i16 - 1) - i15] - i2] - iIntValue);
                    iVar.a = i15 + 1;
                }
            }
        }
    }

    static void init$0() {
        $$a = new byte[]{68, -28, -128, 79};
        $$b = 162;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        int i2 = i + 71;
        j = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        if (this.d) {
            Object[] objArr = new Object[1];
            g(null, 126 - ((byte) KeyEvent.getModifierMetaStateMask()), null, "\u0091\u008a\u0089\u0090\u0089\u0087\u008f\u008e\u008d\u008c\u0085\u008b\u008a\u0082\u0089\u0088\u0087\u0082\u0085\u0083\u0082\u0086\u0085\u0084\u0083\u0082\u0081", objArr);
            throw new IllegalStateException(((String) objArr[0]).intern());
        }
        e eVarD = this.a.d();
        this.d = true;
        this.e.execute(new a(eVarD));
        this.a = null;
        i = (j + 43) % 128;
    }
}
