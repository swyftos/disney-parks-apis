package com.assaabloy.seos.c.b;

import android.graphics.Color;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: classes13.dex */
public final class t implements z {
    private static int b = 1;
    private static int d;
    private final byte[] a;
    private final boolean c;
    private final boolean e;

    public static class e implements ac<t> {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static int b;
        private static int c;
        private static int[] d;

        /* JADX WARN: Code duplicated, block: B:10:0x0020  */
        /* JADX WARN: Code duplicated, block: B:8:0x001a  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0020 -> B:11:0x0024). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0020
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(short r5, short r6, byte r7) {
            /*
                int r7 = r7 + 4
                int r6 = r6 + 66
                byte[] r0 = com.assaabloy.seos.c.b.t.e.$$a
                int r5 = r5 * 4
                int r1 = r5 + 1
                byte[] r1 = new byte[r1]
                r2 = 0
                if (r0 != 0) goto L12
                r4 = r5
                r3 = r2
                goto L24
            L12:
                r3 = r2
            L13:
                byte r4 = (byte) r6
                r1[r3] = r4
                int r7 = r7 + 1
                if (r3 != r5) goto L20
                java.lang.String r5 = new java.lang.String
                r5.<init>(r1, r2)
                return r5
            L20:
                int r3 = r3 + 1
                r4 = r0[r7]
            L24:
                int r6 = r6 + r4
                goto L13
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.b.t.e.$$c(short, short, byte):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            b = 0;
            c = 1;
            d = new int[]{-1523426445, -1104974412, 1062141340, -1441286660, -1111749427, -1634821949, -1757644709, -970970831, 202392699, -845372120, -1902136597, -1479586692, 311700590, 261703175, 2011715109, -229493758, 1067978994, -1754961151};
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ com.assaabloy.seos.c.a a() throws Throwable {
            Object obj;
            int i = c + 45;
            b = i % 128;
            if (i % 2 != 0) {
                Object[] objArr = new Object[1];
                f(new int[]{258795232, 1176562543, -626127787, -1434174429, -834063788, -1337790734, -1415364802, 1606477244, -374180293, 882758982, -2099636550, -779144644, 1209400818, -8666829, 1573148690, 1231961741}, 50 >>> (ViewConfiguration.getScrollBarFadeDuration() + 81), objArr);
                obj = objArr[0];
            } else {
                Object[] objArr2 = new Object[1];
                f(new int[]{258795232, 1176562543, -626127787, -1434174429, -834063788, -1337790734, -1415364802, 1606477244, -374180293, 882758982, -2099636550, -779144644, 1209400818, -8666829, 1573148690, 1231961741}, (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 29, objArr2);
                obj = objArr2[0];
            }
            com.assaabloy.seos.c.a aVarA = com.assaabloy.seos.c.j.x.a(((String) obj).intern());
            c = (b + 51) % 128;
            return aVarA;
        }

        private static t d(com.assaabloy.seos.c.d.b bVar, byte[] bArr) throws Throwable {
            if (bVar.b() != 64 || bVar.a() != 0) {
                throw com.assaabloy.seos.c.j.x.a(bVar.b(), bVar.a());
            }
            boolean z = false;
            byte[] bArrCopyOfRange = new byte[0];
            if (bArr.length != 0) {
                b = (c + 21) % 128;
                List<com.assaabloy.seos.c.j.d.c.a> listC = com.assaabloy.seos.c.j.d.c.b(bArr, bArr.length, 77).c(new com.assaabloy.seos.c.j.q() { // from class: com.assaabloy.seos.c.b.d1
                    @Override // com.assaabloy.seos.c.j.q
                    public final Object get() {
                        return t.e.a();
                    }
                });
                if (listC.size() <= 2) {
                    b = (c + 93) % 128;
                    if (!com.assaabloy.seos.c.j.p.d(listC, new com.assaabloy.seos.c.j.s() { // from class: com.assaabloy.seos.c.b.e1
                        @Override // com.assaabloy.seos.c.j.s
                        public final boolean test(Object obj) {
                            return t.e.a((com.assaabloy.seos.c.j.d.c.a) obj);
                        }
                    })) {
                        Iterator<com.assaabloy.seos.c.j.d.c.a> it = listC.iterator();
                        loop0: while (true) {
                            boolean z2 = false;
                            while (true) {
                                if (!it.hasNext()) {
                                    z = z2;
                                    break loop0;
                                }
                                b = (c + 1) % 128;
                                com.assaabloy.seos.c.j.d.c.a next = it.next();
                                if (next.d == 128) {
                                    int i = c;
                                    int i2 = (i + 43) % 128;
                                    b = i2;
                                    if (next.a != 1) {
                                        Object[] objArr = new Object[1];
                                        f(new int[]{258795232, 1176562543, -626127787, -1434174429, -834063788, -1337790734, -916185630, 2032483964, 1910740552, 387076186, -1903647552, 1277966624, -606998252, 1281213471, 6394892, -809855202, -379357415, -525832732, 104635911, -2069475296, 739299866, -5667392}, TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 44, objArr);
                                        throw com.assaabloy.seos.c.j.x.a(((String) objArr[0]).intern());
                                    }
                                    byte b2 = bArr[next.b];
                                    if (b2 != 0 && b2 != 1) {
                                        int i3 = i + 17;
                                        b = i3 % 128;
                                        if (i3 % 2 == 0) {
                                            Object[] objArr2 = new Object[1];
                                            f(new int[]{738406471, 597963352, -164357684, 2069151466, -1426238717, 1680047081, -1157945602, 1454159563, -322913797, -195795039, 318913744, -1865382804, 1991992945, -648678684, 623527767, 2140219493, -1742169634, -1941231409, -109390286, -2020060995, -184103718, 1924393771}, View.MeasureSpec.getSize(0) + 41, objArr2);
                                            throw com.assaabloy.seos.c.j.x.a(((String) objArr2[0]).intern());
                                        }
                                        Object[] objArr3 = new Object[1];
                                        f(new int[]{738406471, 597963352, -164357684, 2069151466, -1426238717, 1680047081, -1157945602, 1454159563, -322913797, -195795039, 318913744, -1865382804, 1991992945, -648678684, 623527767, 2140219493, -1742169634, -1941231409, -109390286, -2020060995, -184103718, 1924393771}, 6 >>> View.MeasureSpec.getSize(1), objArr3);
                                        throw com.assaabloy.seos.c.j.x.a(((String) objArr3[0]).intern());
                                    }
                                    if (b2 == 1) {
                                        c = (i2 + 15) % 128;
                                        z2 = true;
                                    }
                                } else {
                                    bArrCopyOfRange = Arrays.copyOfRange(bArr, next.b, next.e);
                                }
                            }
                        }
                    }
                }
                Object[] objArr4 = new Object[1];
                f(new int[]{258795232, 1176562543, -626127787, -1434174429, -834063788, -1337790734, -1415364802, 1606477244, -374180293, 882758982, -2099636550, -779144644, 1209400818, -8666829, 1573148690, 1231961741}, ExpandableListView.getPackedPositionType(0L) + 29, objArr4);
                throw com.assaabloy.seos.c.j.x.a(((String) objArr4[0]).intern());
            }
            return new t(bVar.m(), z, bArrCopyOfRange);
        }

        private static void f(int[] iArr, int i, Object[] objArr) throws Throwable {
            int length;
            int[] iArr2;
            com.e.b.n nVar = new com.e.b.n();
            char[] cArr = new char[4];
            int i2 = 2;
            char[] cArr2 = new char[iArr.length * 2];
            int[] iArr3 = d;
            int i3 = 451735595;
            Class cls = Integer.TYPE;
            int i4 = 0;
            if (iArr3 != null) {
                int length2 = iArr3.length;
                int[] iArr4 = new int[length2];
                int i5 = 0;
                while (i5 < length2) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(iArr3[i5])};
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(i3);
                        if (objE == null) {
                            int i10 = 2218 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1));
                            int offsetBefore = 20 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, i4);
                            char cGreen = (char) Color.green(i4);
                            byte b2 = (byte) i4;
                            byte b3 = (byte) (b2 + 2);
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(i10, offsetBefore, cGreen, -1131886286, false, $$c(b2, b3, (byte) (b3 - 3)), new Class[]{cls});
                        }
                        iArr4[i5] = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                        i5++;
                        i2 = i2;
                        i3 = i3;
                        i4 = 0;
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                }
                iArr3 = iArr4;
            }
            int i11 = i2;
            int i12 = i3;
            int length3 = iArr3.length;
            int[] iArr5 = new int[length3];
            int[] iArr6 = d;
            int i13 = 16;
            if (iArr6 != null) {
                int i14 = $10 + 11;
                $11 = i14 % 128;
                if (i14 % 2 == 0) {
                    length = iArr6.length;
                    iArr2 = new int[length];
                } else {
                    length = iArr6.length;
                    iArr2 = new int[length];
                }
                int i15 = 0;
                while (i15 < length) {
                    Object[] objArr3 = {Integer.valueOf(iArr6[i15])};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i12);
                    if (objE2 == null) {
                        byte b4 = (byte) 0;
                        byte b5 = (byte) (b4 + 2);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a((KeyEvent.getMaxKeyCode() >> i13) + 2217, 20 - (ViewConfiguration.getMinimumFlingVelocity() >> i13), (char) ((-16777216) - Color.rgb(0, 0, 0)), -1131886286, false, $$c(b4, b5, (byte) (b5 - 3)), new Class[]{cls});
                    }
                    iArr2[i15] = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                    i15++;
                    $10 = ($11 + 53) % 128;
                    cArr = cArr;
                    i13 = i13;
                    iArr6 = iArr6;
                }
                iArr6 = iArr2;
            }
            char[] cArr3 = cArr;
            int i16 = i13;
            char c2 = 0;
            System.arraycopy(iArr6, 0, iArr5, 0, length3);
            nVar.d = 0;
            while (true) {
                int i17 = nVar.d;
                if (i17 >= iArr.length) {
                    objArr[0] = new String(cArr2, 0, i);
                    return;
                }
                int i18 = iArr[i17];
                char c3 = (char) (i18 >> 16);
                cArr3[c2] = c3;
                char c4 = (char) i18;
                char c5 = 1;
                cArr3[1] = c4;
                char c10 = (char) (iArr[i17 + 1] >> 16);
                cArr3[i11] = c10;
                char c11 = (char) iArr[i17 + 1];
                cArr3[3] = c11;
                nVar.e = (c3 << 16) + c4;
                nVar.b = (c10 << 16) + c11;
                com.e.b.n.a(iArr5);
                int i19 = 0;
                while (i19 < i16) {
                    $10 = ($11 + 59) % 128;
                    int i20 = nVar.e ^ iArr5[i19];
                    nVar.e = i20;
                    int iD = com.e.b.n.d(i20);
                    Object[] objArr4 = new Object[4];
                    objArr4[3] = nVar;
                    objArr4[i11] = nVar;
                    objArr4[c5] = Integer.valueOf(iD);
                    objArr4[0] = nVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(92779548);
                    if (objE3 == null) {
                        byte b10 = (byte) 0;
                        byte b11 = b10;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1199 - (ViewConfiguration.getWindowTouchSlop() >> 8), 18 - (ViewConfiguration.getJumpTapTimeout() >> 16), (char) (ViewConfiguration.getTouchSlop() >> 8), -1545368315, false, $$c(b10, b11, (byte) (b11 - 1)), new Class[]{Object.class, cls, Object.class, Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                    nVar.e = nVar.b;
                    nVar.b = iIntValue;
                    i19++;
                    $11 = ($10 + 61) % 128;
                    c5 = c5;
                    i16 = 16;
                }
                char c12 = c5;
                int i21 = nVar.e;
                int i22 = nVar.b;
                nVar.e = i22;
                nVar.b = i21;
                int i23 = i21 ^ iArr5[16];
                nVar.b = i23;
                int i24 = i22 ^ iArr5[17];
                nVar.e = i24;
                cArr3[0] = (char) (i24 >>> 16);
                cArr3[c12] = (char) i24;
                cArr3[i11] = (char) (i23 >>> 16);
                cArr3[3] = (char) i23;
                com.e.b.n.a(iArr5);
                int i25 = nVar.d;
                cArr2[i25 * 2] = cArr3[0];
                cArr2[(i25 * 2) + 1] = cArr3[c12];
                cArr2[(i25 * 2) + 2] = cArr3[i11];
                cArr2[(i25 * 2) + 3] = cArr3[3];
                int i26 = i11;
                Object[] objArr5 = new Object[i26];
                objArr5[c12] = nVar;
                objArr5[0] = nVar;
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1813404730);
                if (objE4 == null) {
                    i16 = 16;
                    byte b12 = (byte) 0;
                    byte b13 = (byte) (b12 + 1);
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(1199 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 18, (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16), -898472669, false, $$c(b12, b13, (byte) (-b13)), new Class[]{Object.class, Object.class});
                } else {
                    i16 = 16;
                }
                ((Method) objE4).invoke(null, objArr5);
                i11 = i26;
                c2 = 0;
            }
        }

        static void init$0() {
            $$a = new byte[]{83, -75, 117, 11};
            $$b = 137;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ boolean a(com.assaabloy.seos.c.j.d.c.a aVar) {
            int i = c + 49;
            int i2 = i % 128;
            b = i2;
            if (i % 2 != 0) {
                if (aVar.d == 20258) {
                    return false;
                }
            } else if (aVar.d == 128) {
                return false;
            }
            if (aVar.d == 129) {
                return false;
            }
            c = (i2 + 7) % 128;
            return true;
        }

        @Override // com.assaabloy.seos.c.b.ac
        public final boolean b() {
            c = (b + 79) % 128;
            return true;
        }

        @Override // com.assaabloy.seos.c.b.ac
        public final /* synthetic */ z c(com.assaabloy.seos.c.d.b bVar, byte[] bArr) throws Throwable {
            int i = b + 45;
            c = i % 128;
            if (i % 2 == 0) {
                d(bVar, bArr);
                throw null;
            }
            t tVarD = d(bVar, bArr);
            c = (b + 21) % 128;
            return tVarD;
        }

        @Override // com.assaabloy.seos.c.b.ac
        public final boolean b(com.assaabloy.seos.c.d.b bVar) {
            b = (c + 113) % 128;
            if (bVar.d(b())) {
                c = (b + 61) % 128;
                if (bVar.c() == 112) {
                    int i = b + 103;
                    c = i % 128;
                    return i % 2 != 0;
                }
            }
            return false;
        }
    }

    public t(boolean z, boolean z2, byte[] bArr) {
        this.e = z;
        this.c = z2;
        this.a = bArr;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x007d  */
    @Override // com.assaabloy.seos.c.b.z
    public final com.assaabloy.seos.c.g.a a(com.assaabloy.seos.c.g gVar) {
        byte[] bArr;
        int i = d;
        b = ((i ^ 1) + ((i & 1) << 1)) % 128;
        if (this.e) {
            int i2 = ((i ^ 85) | (i & 85)) << 1;
            int i3 = -(((~i) & 85) | (i & (-86)));
            b = ((i2 & i3) + (i3 | i2)) % 128;
            if (this.c) {
                gVar.c(com.assaabloy.seos.c.o.d);
                com.assaabloy.seos.c.g.e((int) Process.getElapsedCpuTime(), new Object[]{gVar}, 437514843, new Random().nextInt(), new Random().nextInt(), -437514838, (int) Process.getElapsedCpuTime());
                bArr = new byte[]{0, 2};
                int i4 = b;
                d = (((((i4 ^ 107) | (i4 & 107)) << 1) - (~(-(((~i4) & 107) | (i4 & (-108)))))) - 1) % 128;
            } else {
                gVar.c(com.assaabloy.seos.c.o.b);
                bArr = new byte[2];
                int i5 = d;
                int i10 = i5 & 91;
                int i11 = -(-((i5 ^ 91) | i10));
                b = (((i10 | i11) << 1) - (i11 ^ i10)) % 128;
            }
        } else {
            gVar.c(com.assaabloy.seos.c.o.b);
            bArr = new byte[2];
            int i12 = d;
            int i13 = i12 & 91;
            int i14 = -(-((i12 ^ 91) | i13));
            b = (((i13 | i14) << 1) - (i14 ^ i13)) % 128;
        }
        com.assaabloy.seos.c.g.c cVar = new com.assaabloy.seos.c.g.c((byte[]) com.assaabloy.seos.c.j.a.d.a((int) Process.getStartUptimeMillis(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a(Process.myTid(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Runtime.getRuntime().totalMemory(), new Object[0], -599280738, 599280745, Thread.currentThread().getPriority(), Process.myUid(), (int) Process.getStartElapsedRealtime()), 77, (com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) SystemClock.uptimeMillis(), new Object[]{(com.assaabloy.seos.c.j.a.d) com.assaabloy.seos.c.j.a.d.a((int) Runtime.getRuntime().totalMemory(), new Object[0], -599280738, 599280745, Thread.currentThread().getPriority(), Process.myUid(), (int) Process.getStartElapsedRealtime()), 128, bArr}, -1081651442, 1081651454, (int) Thread.currentThread().getId(), new Random().nextInt(60876626), (int) Process.getStartUptimeMillis())}, -1054305327, 1054305338, new Random().nextInt(256431775), (int) SystemClock.uptimeMillis(), (int) SystemClock.elapsedRealtime())}, 1453502828, -1453502824, (int) Runtime.getRuntime().freeMemory(), (int) Process.getStartUptimeMillis(), Thread.currentThread().getPriority()));
        int i15 = b;
        d = (((i15 & (-66)) | ((~i15) & 65)) + ((i15 & 65) << 1)) % 128;
        return cVar;
    }
}
