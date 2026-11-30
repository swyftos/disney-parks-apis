package com.assaabloy.seos.c.b;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import java.util.Random;

/* JADX INFO: loaded from: classes13.dex */
public final class u implements z {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static boolean b;
    private static boolean c;
    private static char[] d;
    private static int e;
    private static int h;
    private static int i;
    private final byte[] a;

    public static class b implements ac<u> {
        private static int b = 0;
        private static int e = 1;

        private static /* synthetic */ Object a(Object[] objArr) {
            b bVar = (b) objArr[0];
            com.assaabloy.seos.c.d.b bVar2 = (com.assaabloy.seos.c.d.b) objArr[1];
            int i = b;
            int i2 = i & 113;
            int i3 = -(-(i | 113));
            e = (((i2 | i3) << 1) - (i3 ^ i2)) % 128;
            if (bVar2.o()) {
                int i4 = b + 20;
                e = ((i4 ^ (-1)) + (i4 << 1)) % 128;
                if (bVar2.c() == -92) {
                    System.identityHashCode(bVar);
                    System.identityHashCode(bVar);
                    int i5 = e;
                    int i10 = ((i5 ^ 99) | (i5 & 99)) << 1;
                    int i11 = -(((~i5) & 99) | (i5 & (-100)));
                    int i12 = ((i10 | i11) << 1) - (i11 ^ i10);
                    b = i12 % 128;
                    if (i12 % 2 == 0) {
                        return Boolean.TRUE;
                    }
                    int i13 = 36 / 0;
                    return Boolean.TRUE;
                }
            }
            int i14 = e;
            int i15 = i14 & 5;
            int i16 = (i14 ^ 5) | i15;
            int i17 = ((i15 | i16) << 1) - (i16 ^ i15);
            b = i17 % 128;
            if (i17 % 2 == 0) {
                return Boolean.FALSE;
            }
            int i18 = 88 / 0;
            return Boolean.FALSE;
        }

        private static u b(byte[] bArr) {
            Object[] objArr = {bArr};
            int iNextInt = new Random().nextInt(1396298694);
            return (u) e(Thread.activeCount(), Thread.activeCount(), -2056367890, Process.myTid(), 2056367891, objArr, iNextInt);
        }

        private static /* synthetic */ Object c(Object[] objArr) {
            byte[] bArr = (byte[]) objArr[2];
            int i = e + 37;
            b = i % 128;
            if (i % 2 != 0) {
                int iNextInt = new Random().nextInt(1396298694);
                int iActiveCount = Thread.activeCount();
                int iMyTid = Process.myTid();
                throw null;
            }
            int iNextInt2 = new Random().nextInt(1396298694);
            int iActiveCount2 = Thread.activeCount();
            int iMyTid2 = Process.myTid();
            u uVar = (u) e(iActiveCount2, Thread.activeCount(), -2056367890, iMyTid2, 2056367891, new Object[]{bArr}, iNextInt2);
            int i2 = b;
            int i3 = i2 & 57;
            int i4 = ((i2 ^ 57) | i3) << 1;
            int i5 = -((i2 | 57) & (~i3));
            e = ((i4 ^ i5) + ((i5 & i4) << 1)) % 128;
            return uVar;
        }

        private static /* synthetic */ Object d(Object[] objArr) {
            int i = b;
            int i2 = i & 31;
            int i3 = (((i ^ 31) | i2) << 1) - ((i | 31) & (~i2));
            e = i3 % 128;
            if (i3 % 2 != 0) {
                return Boolean.TRUE;
            }
            throw null;
        }

        public static /* synthetic */ Object e(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i10) {
            int i11 = ~i3;
            int i12 = ~i5;
            int i13 = ~(i11 | i12 | i10);
            int i14 = ~((~i10) | i12 | i3);
            int i15 = i13 | i14;
            int i16 = ~(i12 | i3);
            int i17 = (~(i10 | i11)) | (~(i11 | i5)) | i14;
            int i18 = i3 + i5 + i + (1787548100 * i4) + (1101416392 * i2);
            int i19 = i18 * i18;
            int i20 = (((-61410478) * i3) - 623378432) + (561581232 * i5) + (i15 * (-311495855)) + ((-311495855) * i16) + (311495855 * i17) + (250085376 * i) + ((-778043392) * i4) + ((-46137344) * i2) + (324403200 * i19);
            int i21 = (i3 * (-930662234)) + 656878810 + (i5 * (-930660720)) + (i15 * (-757)) + (i16 * (-757)) + (i17 * 757) + (i * (-930661477)) + (i4 * 2052861356) + (i2 * 749768216) + (i19 * (-2028863488));
            int i22 = i20 + (i21 * i21 * (-1850081280));
            if (i22 != 1) {
                if (i22 != 2) {
                    return i22 != 3 ? a(objArr) : d(objArr);
                }
                return c(objArr);
            }
            u uVar = new u((byte[]) objArr[0]);
            int i23 = e;
            int i24 = i23 ^ 81;
            int i25 = ((i23 & 81) | i24) << 1;
            int i26 = -i24;
            b = (((i25 | i26) << 1) - (i25 ^ i26)) % 128;
            return uVar;
        }

        @Override // com.assaabloy.seos.c.b.ac
        public final boolean b(com.assaabloy.seos.c.d.b bVar) {
            Object[] objArr = {this, bVar};
            int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
            return ((Boolean) e((int) Thread.currentThread().getId(), Thread.activeCount(), -1686100918, Thread.activeCount(), 1686100918, objArr, iElapsedRealtime)).booleanValue();
        }

        @Override // com.assaabloy.seos.c.b.ac
        public final /* synthetic */ z c(com.assaabloy.seos.c.d.b bVar, byte[] bArr) {
            Object[] objArr = {this, bVar, bArr};
            int startUptimeMillis = (int) Process.getStartUptimeMillis();
            return (z) e((int) Process.getStartElapsedRealtime(), (int) Runtime.getRuntime().maxMemory(), 462007914, (int) Runtime.getRuntime().totalMemory(), -462007912, objArr, startUptimeMillis);
        }

        @Override // com.assaabloy.seos.c.b.ac
        public final boolean e() {
            Object[] objArr = {this};
            int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
            return ((Boolean) e((int) Runtime.getRuntime().totalMemory(), (int) Runtime.getRuntime().totalMemory(), -1760664862, Thread.currentThread().getPriority(), 1760664865, objArr, startElapsedRealtime)).booleanValue();
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0026). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(int r6, int r7, short r8) {
        /*
            int r6 = r6 * 3
            int r6 = 4 - r6
            int r7 = r7 * 4
            int r7 = 1 - r7
            byte[] r0 = com.assaabloy.seos.c.b.u.$$a
            int r8 = r8 * 4
            int r8 = 103 - r8
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L16
            r3 = r6
            r5 = r2
            goto L26
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r8
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r7) goto L24
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L24:
            r3 = r0[r6]
        L26:
            int r6 = r6 + 1
            int r8 = r8 + r3
            r3 = r5
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.b.u.$$c(int, int, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        h = 0;
        i = 1;
        d = new char[]{10643, 10651, 10640, 10316, 10736, 10749, 10743, 10721, 10750, 10720, 10751, 10739, 10737, 10740, 10625, 10666};
        e = 359802988;
        c = true;
        b = true;
    }

    u(byte[] bArr) {
        this.a = bArr;
    }

    private static void f(int[] iArr, int i2, String str, String str2, Object[] objArr) throws Throwable {
        String str3 = str2;
        int i3 = $11;
        $10 = (i3 + 83) % 128;
        Object bytes = str3;
        if (str3 != null) {
            int i4 = i3 + 7;
            $10 = i4 % 128;
            if (i4 % 2 != 0) {
                str3.getBytes("ISO-8859-1");
                throw null;
            }
            bytes = str3.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        char[] charArray = str != null ? str.toCharArray() : str;
        com.e.b.i iVar = new com.e.b.i();
        char[] cArr = d;
        Class cls = Integer.TYPE;
        if (cArr != null) {
            int length = cArr.length;
            char[] cArr2 = new char[length];
            for (int i5 = 0; i5 < length; i5++) {
                $11 = ($10 + 113) % 128;
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr[i5])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1324525669);
                    if (objE == null) {
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(ExpandableListView.getPackedPositionGroup(0L) + 282, 46 - (Process.myTid() >> 22), (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16), 392785538, false, "i", new Class[]{cls});
                    }
                    cArr2[i5] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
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
        Object[] objArr3 = {Integer.valueOf(e)};
        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1931699853);
        if (objE2 == null) {
            int iResolveOpacity = 1678 - Drawable.resolveOpacity(0, 0);
            int edgeSlop = (ViewConfiguration.getEdgeSlop() >> 16) + 20;
            char trimmedLength = (char) (8384 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING));
            byte b2 = $$a[1];
            byte b3 = b2;
            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iResolveOpacity, edgeSlop, trimmedLength, 716742762, false, $$c(b2, b3, b3), new Class[]{cls});
        }
        int iIntValue = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
        if (b) {
            int length2 = bArr.length;
            iVar.d = length2;
            char[] cArr3 = new char[length2];
            iVar.a = 0;
            while (true) {
                int i10 = iVar.a;
                int i11 = iVar.d;
                if (i10 >= i11) {
                    break;
                }
                cArr3[i10] = (char) (cArr[bArr[(i11 - 1) - i10] + i2] - iIntValue);
                Object[] objArr4 = {iVar, iVar};
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                if (objE3 == null) {
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 236, (-16777170) - Color.rgb(0, 0, 0), (char) (41137 - (ViewConfiguration.getWindowTouchSlop() >> 8)), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
                $10 = ($11 + 3) % 128;
            }
            String str4 = new String(cArr3);
            int i12 = $10 + 73;
            $11 = i12 % 128;
            if (i12 % 2 == 0) {
                throw null;
            }
            objArr[0] = str4;
            return;
        }
        if (c) {
            $11 = ($10 + 77) % 128;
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
                int i15 = $10 + 63;
                $11 = i15 % 128;
                if (i15 % 2 == 0) {
                    cArr4[i13] = (char) (cArr[charArray[(i14 - 1) >> i13] / i2] >> iIntValue);
                    Object[] objArr5 = {iVar, iVar};
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                    if (objE4 == null) {
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(236 - Color.argb(0, 0, 0, 0), 46 - KeyEvent.getDeadChar(0, 0), (char) (Drawable.resolveOpacity(0, 0) + 41137), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE4).invoke(null, objArr5);
                } else {
                    cArr4[i13] = (char) (cArr[charArray[(i14 - 1) - i13] - i2] - iIntValue);
                    Object[] objArr6 = {iVar, iVar};
                    Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                    if (objE5 == null) {
                        objE5 = com.assaabloy.mobilekeys.api.internal.e.a(236 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), 46 - KeyEvent.normalizeMetaState(0), (char) (41136 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0)), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE5).invoke(null, objArr6);
                }
            }
        } else {
            int length4 = iArr.length;
            iVar.d = length4;
            char[] cArr5 = new char[length4];
            iVar.a = 0;
            while (true) {
                int i16 = iVar.a;
                int i17 = iVar.d;
                if (i16 >= i17) {
                    objArr[0] = new String(cArr5);
                    return;
                } else {
                    cArr5[i16] = (char) (cArr[iArr[(i17 - 1) - i16] - i2] - iIntValue);
                    iVar.a = i16 + 1;
                }
            }
        }
    }

    static void init$0() {
        $$a = new byte[]{69, 0, -57, -62};
        $$b = 15;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0122, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0123, code lost:
    
        r4 = new java.lang.StringBuilder();
        r2 = new java.lang.Object[1];
        f(null, 127 - android.view.KeyEvent.keyCodeFromString(com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory.EMPTY_STRING), null, "\u0084\u0090\u0083\u0082\u0081\u0084\u0088\u0086\u0087\u008f\u0084\u008e\u008d\u008a\u008c\u008b\u0084\u008a\u0086\u0089\u0084\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081", r2);
        r4.append(((java.lang.String) r2[0]).intern());
        r4.append(com.assaabloy.seos.access.internal.util.HexUtils.toHex(r18.a));
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0158, code lost:
    
        throw new com.assaabloy.seos.c.a(r4.toString(), com.assaabloy.seos.access.apdu.StatusWord.APPLET_SELECT_FAILED);
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x001d, code lost:
    
        if (java.util.Arrays.equals(r19.a(), r18.a) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x002a, code lost:
    
        if (java.util.Arrays.equals(r19.a(), r18.a) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002c, code lost:
    
        r19.b(r19.p(), true, true);
        r8 = java.lang.Thread.currentThread().getPriority();
        r2 = (com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) java.lang.Runtime.getRuntime().totalMemory(), new java.lang.Object[0], -599280738, 599280745, r8, android.os.Process.myUid(), (int) android.os.Process.getStartElapsedRealtime());
        r15 = java.lang.Thread.currentThread().getPriority();
        r6 = new java.lang.Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) java.lang.Runtime.getRuntime().totalMemory(), new java.lang.Object[0], -599280738, 599280745, r15, android.os.Process.myUid(), (int) android.os.Process.getStartElapsedRealtime()), 132, r18.a};
        r9 = (int) java.lang.Thread.currentThread().getId();
        r5 = new java.lang.Object[]{r2, 111, (com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) android.os.SystemClock.uptimeMillis(), r6, -1081651442, 1081651454, r9, new java.util.Random().nextInt(60876626), (int) android.os.Process.getStartUptimeMillis())};
        r8 = new java.util.Random().nextInt(256431775);
        r3 = new java.lang.Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a(android.os.Process.myTid(), r5, -1054305327, 1054305338, r8, (int) android.os.SystemClock.uptimeMillis(), (int) android.os.SystemClock.elapsedRealtime())};
        r6 = (int) java.lang.Runtime.getRuntime().freeMemory();
        r1 = new com.assaabloy.seos.c.g.c((byte[]) com.assaabloy.seos.c.j.a.d.a((int) android.os.Process.getStartUptimeMillis(), r3, 1453502828, -1453502824, r6, (int) android.os.Process.getStartUptimeMillis(), java.lang.Thread.currentThread().getPriority()));
        com.assaabloy.seos.c.b.u.i = (com.assaabloy.seos.c.b.u.h + 5) % 128;
     */
    @Override // com.assaabloy.seos.c.b.z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.assaabloy.seos.c.g.a a(com.assaabloy.seos.c.g r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 345
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.b.u.a(com.assaabloy.seos.c.g):com.assaabloy.seos.c.g.a");
    }
}
