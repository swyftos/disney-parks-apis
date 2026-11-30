package com.assaabloy.seos.c.b;

import android.graphics.PointF;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.view.ViewConfiguration;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.apdu.StatusWord;
import com.assaabloy.seos.access.domain.AuthenticationKeysetFlags;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: classes13.dex */
public class i {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static final List<ac<? extends z>> a;
    private static final List<ac<? extends z>> b;
    private static long d;
    private static int f;
    private static int h;
    private static int i;
    private static int j;
    private final d c = new d(0);
    private final boolean e;

    /* JADX INFO: renamed from: com.assaabloy.seos.c.b.i$4, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass4 {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$d = 0;
        private static int $10;
        private static int $11;
        private static int a;
        private static long d;
        private static int e;

        private static String $$e(int i, int i2, int i3) {
            int i4 = (i * 4) + 4;
            byte[] bArr = $$c;
            int i5 = 122 - (i3 * 57);
            int i10 = i2 * 4;
            byte[] bArr2 = new byte[i10 + 1];
            int i11 = -1;
            if (bArr == null) {
                i4++;
                i5 = (-i5) + i10;
                bArr = bArr;
                i11 = -1;
            }
            while (true) {
                int i12 = i11 + 1;
                bArr2[i12] = (byte) i5;
                if (i12 == i10) {
                    return new String(bArr2, 0);
                }
                byte b = bArr[i4];
                i4++;
                i5 = (-b) + i5;
                bArr = bArr;
                i11 = i12;
            }
        }

        static {
            init$1();
            $10 = 0;
            $11 = 1;
            init$0();
            e = 0;
            a = 1;
            d = 3754935603986252430L;
        }

        /* JADX WARN: Code duplicated, block: B:40:0x019d  */
        /* JADX WARN: Code duplicated, block: B:41:0x019e  */
        private static void c(String str, int i, Object[] objArr) throws Throwable {
            char[] charArray;
            Throwable cause;
            int i2;
            if (str != null) {
                charArray = str.toCharArray();
                $11 = ($10 + 63) % 128;
            } else {
                charArray = str;
            }
            char[] cArr = charArray;
            com.e.b.j jVar = new com.e.b.j();
            jVar.c = i;
            int length = cArr.length;
            long[] jArr = new long[length];
            int i3 = 0;
            jVar.d = 0;
            while (true) {
                int i4 = jVar.d;
                if (i4 >= cArr.length) {
                    break;
                }
                $11 = ($10 + 115) % 128;
                char c = cArr[i4];
                try {
                    Object[] objArr2 = new Object[3];
                    objArr2[2] = jVar;
                    objArr2[1] = jVar;
                    objArr2[i3] = Integer.valueOf(c);
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1881854752);
                    if (objE == null) {
                        i2 = -1500649909;
                        byte b = (byte) i3;
                        byte b2 = b;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(1236 - (ViewConfiguration.getEdgeSlop() >> 16), (ViewConfiguration.getDoubleTapTimeout() >> 16) + 19, (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), 699471353, false, $$e(b, b2, b2), new Class[]{Integer.TYPE, Object.class, Object.class});
                    } else {
                        i2 = -1500649909;
                    }
                    jArr[i4] = ((Long) ((Method) objE).invoke(null, objArr2)).longValue() ^ (d ^ (-7096014240360990763L));
                    Object[] objArr3 = new Object[2];
                    objArr3[1] = jVar;
                    objArr3[i3] = jVar;
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i2);
                    if (objE2 == null) {
                        int i5 = i3;
                        byte b3 = (byte) i5;
                        byte b4 = b3;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(((Process.getThreadPriority(i3) + 20) >> 6) + 976, 19 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, i5), (char) (8784 - (ViewConfiguration.getScrollBarFadeDuration() >> 16)), 15327058, false, $$e(b3, b4, (byte) (b4 + 1)), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE2).invoke(null, objArr3);
                    $11 = ($10 + 83) % 128;
                    i3 = 0;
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
                    objArr[0] = new String(cArr2);
                    return;
                }
                int i11 = $10 + 83;
                $11 = i11 % 128;
                if (i11 % 2 == 0) {
                    cArr2[i10] = (char) jArr[i10];
                    Object[] objArr4 = {jVar, jVar};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1500649909);
                    if (objE3 == null) {
                        byte b5 = (byte) 0;
                        byte b10 = b5;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 977, TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 19, (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 8785), 15327058, false, $$e(b5, b10, (byte) (b10 + 1)), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                    throw null;
                }
                cArr2[i10] = (char) jArr[i10];
                Object[] objArr5 = {jVar, jVar};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-1500649909);
                if (objE4 == null) {
                    byte b11 = (byte) 0;
                    byte b12 = b11;
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 976, 19 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0), (char) (8784 - (ViewConfiguration.getScrollDefaultDelay() >> 16)), 15327058, false, $$e(b11, b12, (byte) (b12 + 1)), new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r16v10 */
        /* JADX WARN: Type inference failed for: r16v11 */
        /* JADX WARN: Type inference failed for: r16v12 */
        /* JADX WARN: Type inference failed for: r16v22 */
        /* JADX WARN: Type inference failed for: r16v23 */
        /* JADX WARN: Type inference failed for: r16v24 */
        /* JADX WARN: Type inference failed for: r16v25 */
        /* JADX WARN: Type inference failed for: r16v26 */
        /* JADX WARN: Type inference failed for: r16v27 */
        /* JADX WARN: Type inference failed for: r16v3 */
        /* JADX WARN: Type inference failed for: r16v4 */
        /* JADX WARN: Type inference failed for: r16v5 */
        /* JADX WARN: Type inference failed for: r16v6 */
        /* JADX WARN: Type inference failed for: r16v7 */
        /* JADX WARN: Type inference failed for: r16v8 */
        /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
            java.util.NoSuchElementException
            	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
            	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
            	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
            	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
            	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
            */
        public static java.lang.Object[] e(android.content.Context r31, int r32, int r33, int r34) {
            /*
                Method dump skipped, instruction units count: 1303
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.b.i.AnonymousClass4.e(android.content.Context, int, int, int):java.lang.Object[]");
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0023  */
        /* JADX WARN: Code duplicated, block: B:8:0x001b  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x002e). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static void f(byte r6, short r7, short r8, java.lang.Object[] r9) {
            /*
                int r8 = r8 + 4
                int r6 = r6 * 2
                int r0 = 1 - r6
                byte[] r1 = com.assaabloy.seos.c.b.i.AnonymousClass4.$$a
                int r7 = r7 + 98
                byte[] r0 = new byte[r0]
                r2 = 0
                int r6 = 0 - r6
                if (r1 != 0) goto L15
                r3 = r1
                r4 = r2
                r1 = r8
                goto L2e
            L15:
                r3 = r2
            L16:
                byte r4 = (byte) r7
                r0[r3] = r4
                if (r3 != r6) goto L23
                java.lang.String r6 = new java.lang.String
                r6.<init>(r0, r2)
                r9[r2] = r6
                return
            L23:
                int r8 = r8 + 1
                int r3 = r3 + 1
                r4 = r1[r8]
                r5 = r1
                r1 = r8
                r8 = r4
                r4 = r3
                r3 = r5
            L2e:
                int r7 = r7 + r8
                r8 = r1
                r1 = r3
                r3 = r4
                goto L16
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.b.i.AnonymousClass4.f(byte, short, short, java.lang.Object[]):void");
        }

        static void init$0() {
            $$a = new byte[]{75, SeosApduFactory.INS_REMOVE, 82, -20};
            $$b = 235;
        }

        static void init$1() {
            $$c = new byte[]{85, 29, 8, -33};
            $$d = 22;
        }
    }

    static class d {
        private static int a = 0;
        private static /* synthetic */ boolean c = true;
        private static int e = 1;
        private static int f;
        private static int h;
        private ByteArrayOutputStream b;
        private com.assaabloy.seos.c.j.r<com.assaabloy.seos.c.d.b> d;

        static {
            int i = ((-2) - ((((80 - 1) % 128) + 58) ^ (-1))) % 128;
            h = i;
            int i2 = i ^ 67;
            int i3 = ((i & 67) | i2) << 1;
            int i4 = -i2;
            int i5 = (i3 ^ i4) + ((i3 & i4) << 1);
            f = i5 % 128;
            if (i5 % 2 == 0) {
                throw null;
            }
        }

        private d() {
            this.b = new ByteArrayOutputStream();
            this.d = com.assaabloy.seos.c.j.r.e();
        }

        private static /* synthetic */ Object a(Object[] objArr) {
            d dVar = (d) objArr[0];
            int i = e + 69;
            a = i % 128;
            int i2 = i % 2;
            com.assaabloy.seos.c.j.r<com.assaabloy.seos.c.d.b> rVar = dVar.d;
            if (i2 != 0) {
                int i3 = 88 / 0;
            }
            return rVar;
        }

        public static /* synthetic */ Object b(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i10) {
            int i11 = ~(i3 | i);
            int i12 = ~i3;
            int i13 = ~i;
            int i14 = i12 | i13;
            int i15 = i11 | (~(i14 | i2));
            int i16 = i13 | i3;
            int i17 = (~i14) | i2;
            int i18 = i2 + i3 + i10 + ((-1587644119) * i4) + (1302866265 * i5);
            int i19 = i18 * i18;
            int i20 = (i2 * (-1579585154)) + 1163788288 + ((-1579585154) * i3) + ((-914001539) * i15) + (i16 * 914001539) + (914001539 * i17) + ((-665583616) * i10) + (1500774400 * i4) + ((-1456209920) * i5) + ((-2144468992) * i19);
            int i21 = ((i2 * (-855313886)) - 1253577507) + (i3 * (-855313886)) + (i15 * (-13)) + (i16 * 13) + (i17 * 13) + (i10 * (-855313873)) + (i4 * (-1467678585)) + (i5 * 593082711) + (i19 * 74579968);
            int i22 = i20 + (i21 * i21 * (-1668153344));
            if (i22 == 1) {
                return e(objArr);
            }
            if (i22 != 2) {
                return i22 != 3 ? a(objArr) : d(objArr);
            }
            return b(objArr);
        }

        private static /* synthetic */ Object d(Object[] objArr) throws IOException {
            d dVar = (d) objArr[0];
            com.assaabloy.seos.c.d.b bVar = (com.assaabloy.seos.c.d.b) objArr[1];
            int i = e;
            int i2 = (i & (-72)) | ((~i) & 71);
            int i3 = -(-((i & 71) << 1));
            a = ((i2 & i3) + (i3 | i2)) % 128;
            dVar.b.write(bVar.e(), 0, bVar.e().length);
            dVar.d = com.assaabloy.seos.c.j.r.a(bVar.c(bVar.m(), bVar.g()));
            int i4 = a;
            int i5 = i4 & 101;
            int i10 = (i4 ^ 101) | i5;
            int i11 = (i5 ^ i10) + ((i10 & i5) << 1);
            e = i11 % 128;
            if (i11 % 2 != 0) {
                return null;
            }
            throw null;
        }

        private static /* synthetic */ Object e(Object[] objArr) {
            d dVar = (d) objArr[0];
            dVar.b = new ByteArrayOutputStream();
            dVar.d = com.assaabloy.seos.c.j.r.e();
            int i = e;
            int i2 = ((i & (-114)) | ((~i) & 113)) + ((i & 113) << 1);
            a = i2 % 128;
            if (i2 % 2 == 0) {
                return null;
            }
            throw null;
        }

        final void c() {
            b(new Object[]{this}, Thread.activeCount(), -1887189394, 1887189395, Process.myPid(), (int) Runtime.getRuntime().totalMemory(), (int) SystemClock.elapsedRealtime());
        }

        private static /* synthetic */ Object b(Object[] objArr) {
            byte[] byteArray;
            d dVar = (d) objArr[0];
            com.assaabloy.seos.c.c cVar = (com.assaabloy.seos.c.c) objArr[1];
            int i = e;
            int i2 = (-2) - ((i + 126) ^ (-1));
            a = i2 % 128;
            try {
                if (i2 % 2 != 0) {
                    throw null;
                }
                if (!c) {
                    int i3 = i & 49;
                    int i4 = -(-((i ^ 49) | i3));
                    int i5 = (i3 & i4) + (i4 | i3);
                    a = i5 % 128;
                    if (i5 % 2 == 0) {
                        if (dVar.d.b()) {
                        }
                        throw new AssertionError();
                    }
                    int i10 = 61 / 0;
                    if (dVar.d.b()) {
                    }
                    throw new AssertionError();
                }
                if (dVar.d.c().m()) {
                    int i11 = a;
                    int i12 = i11 & 85;
                    int i13 = ((i11 ^ 85) | i12) << 1;
                    int i14 = -((i11 | 85) & (~i12));
                    int i15 = ((i13 | i14) << 1) - (i14 ^ i13);
                    e = i15 % 128;
                    if (i15 % 2 == 0) {
                        cVar.e(dVar.d.c(), dVar.b.toByteArray());
                        throw null;
                    }
                    byteArray = cVar.e(dVar.d.c(), dVar.b.toByteArray());
                } else {
                    byteArray = dVar.b.toByteArray();
                    int i16 = a;
                    e = ((i16 ^ 97) + ((i16 & 97) << 1)) % 128;
                }
                b(new Object[]{dVar}, Thread.activeCount(), -1887189394, 1887189395, Process.myPid(), (int) Runtime.getRuntime().totalMemory(), (int) SystemClock.elapsedRealtime());
                int i17 = e;
                int i18 = ((i17 ^ 55) | (i17 & 55)) << 1;
                int i19 = -(((~i17) & 55) | (i17 & (-56)));
                int i20 = (((i18 | i19) << 1) - (i19 ^ i18)) % 128;
                a = i20;
                int i21 = i20 & 123;
                e = (((((i20 ^ 123) | i21) << 1) - (~(-((~i21) & (i20 | 123))))) - 1) % 128;
                return byteArray;
            } catch (Throwable th2) {
                b(new Object[]{dVar}, Thread.activeCount(), -1887189394, 1887189395, Process.myPid(), (int) Runtime.getRuntime().totalMemory(), (int) SystemClock.elapsedRealtime());
                throw th2;
            }
        }

        final byte[] a(com.assaabloy.seos.c.c cVar) {
            return (byte[]) b(new Object[]{this, cVar}, (int) SystemClock.uptimeMillis(), 1284491816, -1284491814, (int) SystemClock.uptimeMillis(), (int) Runtime.getRuntime().totalMemory(), (int) SystemClock.uptimeMillis());
        }

        final void c(com.assaabloy.seos.c.d.b bVar) {
            b(new Object[]{this, bVar}, (int) Thread.currentThread().getId(), 1269915074, -1269915071, new Random().nextInt(520797319), Process.myTid(), (int) Thread.currentThread().getId());
        }

        /* synthetic */ d(byte b) {
            this();
        }

        static /* synthetic */ com.assaabloy.seos.c.j.r e(d dVar) {
            return (com.assaabloy.seos.c.j.r) b(new Object[]{dVar}, Process.myPid(), 765636522, -765636522, new Random().nextInt(), new Random().nextInt(366267294), Process.myPid());
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(short r6, byte r7, int r8) {
        /*
            int r7 = r7 * 4
            int r0 = r7 + 1
            int r8 = r8 + 107
            int r6 = r6 * 4
            int r6 = 4 - r6
            byte[] r1 = com.assaabloy.seos.c.b.i.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L15
            r3 = r8
            r4 = r2
            r8 = r6
            goto L28
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r8
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r7) goto L23
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L23:
            r3 = r1[r6]
            r5 = r8
            r8 = r6
            r6 = r5
        L28:
            int r3 = -r3
            int r6 = r6 + r3
            int r8 = r8 + 1
            r3 = r8
            r8 = r6
            r6 = r3
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.b.i.$$c(short, byte, int):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        h = 0;
        j = 1;
        f = 0;
        i = 1;
        a();
        b = Arrays.asList(new u.b(), new v.b(), new x.b(), new g.d(), new f.a(), new l.e(), new q.c(), new n.b(), new y.d(), new t.e(), new k.b(), new j.b(), new a.b(), new r.e(), new w.b(), new s());
        a = Arrays.asList(new e.C0109e(), new p.d());
        h = (j + 1) % 128;
    }

    public i(boolean z) {
        this.e = z;
    }

    private static boolean a(com.assaabloy.seos.c.d.b bVar) {
        f = (i + 55) % 128;
        if (bVar.c() == -37 || bVar.c() == 65) {
            return true;
        }
        if (bVar.c() == -121) {
            i = (f + 61) % 128;
            if (bVar.b() == 65) {
                return true;
            }
        }
        f = (i + 17) % 128;
        return false;
    }

    private void d(com.assaabloy.seos.c.a aVar) {
        int i2 = i + 125;
        f = i2 % 128;
        if (i2 % 2 != 0) {
            d.b(new Object[]{this.c}, Thread.activeCount(), -1887189394, 1887189395, Process.myPid(), (int) Runtime.getRuntime().totalMemory(), (int) SystemClock.elapsedRealtime());
            throw null;
        }
        d.b(new Object[]{this.c}, Thread.activeCount(), -1887189394, 1887189395, Process.myPid(), (int) Runtime.getRuntime().totalMemory(), (int) SystemClock.elapsedRealtime());
        throw aVar;
    }

    private static void g(String str, int i2, Object[] objArr) throws Throwable {
        int i3 = $10 + 59;
        $11 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        char[] charArray = str != null ? str.toCharArray() : str;
        com.e.b.q qVar = new com.e.b.q();
        char[] cArrA = com.e.b.q.a(d ^ (-8505602535158831873L), charArray, i2);
        qVar.b = 4;
        while (true) {
            int i4 = qVar.b;
            if (i4 >= cArrA.length) {
                objArr[0] = new String(cArrA, 4, cArrA.length - 4);
                return;
            }
            $11 = ($10 + 61) % 128;
            int i5 = i4 - 4;
            qVar.e = i5;
            try {
                Object[] objArr2 = {Long.valueOf(cArrA[i4] ^ cArrA[i4 % 4]), Long.valueOf(i5), Long.valueOf(d)};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-783806121);
                if (objE == null) {
                    int i10 = (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 1981;
                    int iIndexOf = 19 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0);
                    char c = (char) (1 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)));
                    byte b2 = (byte) 0;
                    byte b3 = b2;
                    String str$$c = $$c(b2, b3, (byte) (b3 + 1));
                    Class cls = Long.TYPE;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(i10, iIndexOf, c, 1999382606, false, str$$c, new Class[]{cls, cls, cls});
                }
                cArrA[i4] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {qVar, qVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-113631497);
                if (objE2 == null) {
                    byte b4 = (byte) 0;
                    byte b5 = b4;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 2079, (ViewConfiguration.getScrollBarSize() >> 8) + 20, (char) (56878 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING)), 1600006126, false, $$c(b4, b5, b5), new Class[]{Object.class, Object.class});
                }
                ((Method) objE2).invoke(null, objArr3);
                $10 = ($11 + 97) % 128;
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
        $$a = new byte[]{16, -75, -60, -113};
        $$b = 183;
    }

    /* JADX WARN: Code duplicated, block: B:78:0x02f0  */
    public final z e(com.assaabloy.seos.c.d.b bVar, com.assaabloy.seos.c.g gVar, boolean z, boolean z2) throws Throwable {
        com.assaabloy.seos.c.c cVarG = gVar.g();
        if (!cVarG.i()) {
            i = (f + 33) % 128;
            if (bVar.m()) {
                Object[] objArr = new Object[1];
                g("鏱鎢羦翦揉揠潨錗罺挞渜銼纘拡溄鈪潲縢懆洫釄綰感涤酣糊悪氁郾籓恇泻韝篹柙歽靱笂板樉隭窚曰檥限稨斓椱闈祃", (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1, objArr);
                d(com.assaabloy.seos.c.j.x.d(((String) objArr[0]).intern()));
            }
        }
        if (((com.assaabloy.seos.c.j.r) d.b(new Object[]{this.c}, Process.myPid(), 765636522, -765636522, new Random().nextInt(), new Random().nextInt(366267294), Process.myPid())).b()) {
            com.assaabloy.seos.c.d.b bVar2 = (com.assaabloy.seos.c.d.b) ((com.assaabloy.seos.c.j.r) d.b(new Object[]{this.c}, Process.myPid(), 765636522, -765636522, new Random().nextInt(), new Random().nextInt(366267294), Process.myPid())).c();
            if (bVar2.f() != bVar.f() || bVar2.c() != bVar.c() || bVar2.b() != bVar.b() || bVar2.a() != bVar.a()) {
                Object[] objArr2 = new Object[1];
                g("纚绖ᓵᒱ\ueb16\ueb2f\ufff7縮ᐯ\ueb9eﺂ翟ᗙ\uea33\ufe1f缆￬ᕻ\ue94f\ufde7精ᛨ\ue9d0ﵳ簝ប\ue860ﳖ綌ᝈ\ue888ﱳ竦Ⴁ\uef1aﯣ穟ၔ", (ViewConfiguration.getKeyRepeatDelay() >> 16) + 1, objArr2);
                d(new com.assaabloy.seos.c.a(((String) objArr2[0]).intern(), StatusWord.parse(new byte[]{104, -125})));
            }
        }
        if (bVar.g() && !a(bVar)) {
            throw ((com.assaabloy.seos.c.a) com.assaabloy.seos.c.j.x.e(1406719817, (int) Runtime.getRuntime().totalMemory(), new Object[0], Thread.currentThread().getPriority(), Process.myPid(), (int) Process.getStartUptimeMillis(), -1406719817));
        }
        d.b(new Object[]{this.c, bVar}, (int) Thread.currentThread().getId(), 1269915074, -1269915071, new Random().nextInt(520797319), Process.myTid(), (int) Thread.currentThread().getId());
        if (bVar.g()) {
            return new c();
        }
        byte[] bArr = (byte[]) d.b(new Object[]{this.c, cVarG}, (int) SystemClock.uptimeMillis(), 1284491816, -1284491814, (int) SystemClock.uptimeMillis(), (int) Runtime.getRuntime().totalMemory(), (int) SystemClock.uptimeMillis());
        if (this.e) {
            for (ac<? extends z> acVar : a) {
                if (acVar.b(bVar)) {
                    return acVar.c(bVar, bArr);
                }
            }
        }
        for (ac<? extends z> acVar2 : b) {
            if (acVar2.b(bVar)) {
                if (!z) {
                    f = (i + 85) % 128;
                    if (!(acVar2 instanceof u.b)) {
                        Object[] objArr3 = new Object[1];
                        g("４ｕᓅᒐ甅甿䗚￩ᐟ疀䒮﹕ᗧ琣䑮ﻆ䗙ᕋ睍䟒ﴷᛕ矉䜃ﶓី癴䛮", 1 - ((Process.getThreadPriority(0) + 20) >> 6), objArr3);
                        d(new com.assaabloy.seos.c.a(((String) objArr3[0]).intern(), StatusWord.COMMAND_NOT_ALLOWED));
                    }
                }
                if (bVar.c() != -92) {
                    int i2 = i + 25;
                    f = i2 % 128;
                    if (i2 % 2 != 0) {
                        cVarG.o();
                        throw null;
                    }
                    if (cVarG.o() && bVar.c() != -121) {
                        i = (f + 113) % 128;
                        cVarG.f();
                        Object[] objArr4 = new Object[1];
                        g("䲬䳻ⵑⴆ䜿䜚윰䱟ⷈ䞧왝䷩ⱱ䘉웈䵴윱Ⲑ䕮앿亟⽁䗩엸中⸼䐔쐋侺⻬䒷쒸䣇⤏䌥쌤䡫⦴䎑쉋䧬⡠䈁싼䤐⣕䅫셧䪄⮹䇓솔", (ViewConfiguration.getJumpTapTimeout() >> 16) + 1, objArr4);
                        d(com.assaabloy.seos.c.j.x.c(((String) objArr4[0]).intern()));
                        i = (f + 77) % 128;
                    }
                }
                if (!z2) {
                    int i3 = i + 87;
                    f = i3 % 128;
                    if (i3 % 2 != 0) {
                        acVar2.e();
                        throw null;
                    }
                    if (!acVar2.e()) {
                        Object[] objArr5 = new Object[1];
                        g("稦穥덣댩빫빌ⶆ竓뎴뻶ⲧ筭뉏뽐ⱽ篵ⶄ닶뱪⿍砓넶벳⽃碧뀉봗⺣礻낚붮⸔繃뜦멲⦐绳럒몆⣌罖뙼", 1 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), objArr5);
                        d(com.assaabloy.seos.c.j.x.c(((String) objArr5[0]).intern()));
                    }
                }
                if (!bVar.m()) {
                    int i4 = i + 55;
                    f = i4 % 128;
                    if (i4 % 2 != 0) {
                        acVar2.b();
                        throw null;
                    }
                    if (acVar2.b()) {
                        if (cVarG.h()) {
                            gVar.s();
                            gVar.j();
                            Object[] objArr6 = new Object[1];
                            g("蟺螳㖑㗚鍒鍫\uea95蜍㕝鏇\uebf9蛲㒱鉼\ueb7b蘵\uea9f㐑鄊\ue8d1薊㞗醔\ue84e蕪㚸逬\ue9a2蒢㙭邉\ue90b莓㇃靈\uee96茿ㅴ韲\ueff5芽セ陼\uef53艜", -Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING), objArr6);
                            d(com.assaabloy.seos.c.j.x.d(((String) objArr6[0]).intern()));
                        } else if (cVarG.d().b()) {
                            Object[] objArr7 = {cVarG.d().c()};
                            int priority = Thread.currentThread().getPriority();
                            if (((AuthenticationKeysetFlags) com.assaabloy.seos.c.e.d(Thread.currentThread().getPriority(), objArr7, -1107864872, (int) Process.getStartUptimeMillis(), Thread.currentThread().getPriority(), 1107864872, priority)).isSecureMessagingRequired()) {
                                gVar.s();
                                gVar.j();
                                Object[] objArr8 = new Object[1];
                                g("蟺螳㖑㗚鍒鍫\uea95蜍㕝鏇\uebf9蛲㒱鉼\ueb7b蘵\uea9f㐑鄊\ue8d1薊㞗醔\ue84e蕪㚸逬\ue9a2蒢㙭邉\ue90b莓㇃靈\uee96茿ㅴ韲\ueff5芽セ陼\uef53艜", -Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING), objArr8);
                                d(com.assaabloy.seos.c.j.x.d(((String) objArr8[0]).intern()));
                            }
                        }
                    }
                }
                return acVar2.c(bVar, bArr);
            }
        }
        StringBuilder sb = new StringBuilder();
        Object[] objArr9 = new Object[1];
        g("삣샶ￃﾈ\u2066\u205f츛쁇＊⃮콰쇿ﻫⅉ쾶셼츁﹍∴챇슒\ufdd8⊡첄쉧", 1 - (ViewConfiguration.getKeyRepeatDelay() >> 16), objArr9);
        sb.append(((String) objArr9[0]).intern());
        sb.append(bVar.t());
        d(new com.assaabloy.seos.c.a(sb.toString(), StatusWord.INS_NOT_SUPPORTED));
        return null;
    }

    static void a() {
        d = -5543280399103089446L;
    }
}
