package com.assaabloy.seos.access.util;

import android.graphics.Color;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.s;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes13.dex */
public class StrictByteArrayInputStream {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10;
    private static int $11;
    private static char[] b;
    private static int d;
    private static int e;
    private final ByteArrayInputStream input;

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$e(byte r6, short r7, short r8) {
        /*
            byte[] r0 = com.assaabloy.seos.access.util.StrictByteArrayInputStream.$$c
            int r6 = r6 + 117
            int r8 = r8 * 4
            int r8 = r8 + 1
            int r7 = r7 * 3
            int r7 = 3 - r7
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L16
            r6 = r8
            r3 = r0
            r4 = r2
            r0 = r7
            goto L2d
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r6
            r1[r3] = r4
            int r3 = r3 + 1
            int r7 = r7 + 1
            if (r3 != r8) goto L26
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L26:
            r4 = r0[r7]
            r5 = r0
            r0 = r7
            r7 = r4
            r4 = r3
            r3 = r5
        L2d:
            int r7 = -r7
            int r6 = r6 + r7
            r7 = r0
            r0 = r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.util.StrictByteArrayInputStream.$$e(byte, short, short):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        d = 0;
        e = 1;
        b = new char[]{31656, 31555, 31579, 31577, 31582, 31579, 31590, 31621, 31614, 31582, 31574, 31577, 31582, 31579, 31574, 31605, 31606, 31571, 31577, 31581, 31576, 31574, 31572, 31621, 31510, 31510, 31527, 31527, 31514, 31512, 31514, 31510, 31534, 31506, 31510, 31514, 31516, 31524, 31526, 31512, 31506, 31616, 31511, 31513, 31515, 31488, 31516, 31510, 31545, 31544, 31513, 31518, 31489, 31516, 31513, 31489, 31521, 31551, 31518, 31549, 31559, 31528, 31488, 31518, 31514, 31510, 31506, 31514, 31518, 31516, 31518, 31531, 31531, 31514, 31514, 31678, 31599, 31576, 31575, 31572, 31718, 31672, 31639, 31643, 31644, 31677, 31649, 31646, 31643, 31643, 31676, 31673, 31643, 31644, 31674, 31673, 31642, 31648, 31673, 31640, 31639, 31633, 31636, 31639, 31646, 31643, 31635, 31636, 31687, 31616, 31643, 31640, 31639, 31633, 31636, 31639, 31646, 31643, 31635, 31636, 31673, 31720};
    }

    private StrictByteArrayInputStream(ByteArrayInputStream byteArrayInputStream) {
        this.input = byteArrayInputStream;
    }

    /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
        java.util.NoSuchElementException
        	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
        	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
        	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
        	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
        	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
        */
    public static java.lang.Object[] b(android.content.Context r34, int r35, int r36, int r37) {
        /*
            Method dump skipped, instruction units count: 1922
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.util.StrictByteArrayInputStream.b(android.content.Context, int, int, int):java.lang.Object[]");
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0158 A[Catch: all -> 0x0245, TryCatch #0 {all -> 0x0245, blocks: (B:16:0x0052, B:18:0x0060, B:20:0x009c, B:24:0x00b8, B:26:0x00c6, B:27:0x00f7, B:45:0x0140, B:47:0x0158, B:48:0x0189, B:57:0x01fa, B:59:0x020d, B:60:0x023b, B:51:0x019c, B:53:0x01b6, B:54:0x01e6), top: B:88:0x0052 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0199  */
    /* JADX WARN: Code duplicated, block: B:53:0x01b6 A[Catch: all -> 0x0245, TryCatch #0 {all -> 0x0245, blocks: (B:16:0x0052, B:18:0x0060, B:20:0x009c, B:24:0x00b8, B:26:0x00c6, B:27:0x00f7, B:45:0x0140, B:47:0x0158, B:48:0x0189, B:57:0x01fa, B:59:0x020d, B:60:0x023b, B:51:0x019c, B:53:0x01b6, B:54:0x01e6), top: B:88:0x0052 }] */
    private static void c(int[] iArr, boolean z, String str, Object[] objArr) throws Throwable {
        long j;
        int i;
        char c;
        Object objE;
        Object objE2;
        int length;
        char[] cArr;
        String str2 = str;
        Object bytes = str2;
        if (str2 != null) {
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        s sVar = new s();
        int i2 = 0;
        int i3 = iArr[0];
        int i4 = iArr[1];
        int i5 = 2;
        int i10 = iArr[2];
        int i11 = iArr[3];
        char[] cArr2 = b;
        Class cls = Integer.TYPE;
        if (cArr2 != null) {
            j = 0;
            int i12 = $10 + 25;
            $11 = i12 % 128;
            if (i12 % 2 == 0) {
                length = cArr2.length;
                cArr = new char[length];
            } else {
                length = cArr2.length;
                cArr = new char[length];
            }
            int i13 = 0;
            while (i13 < length) {
                int i14 = $11 + 5;
                $10 = i14 % 128;
                if (i14 % 2 != 0) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(cArr2[i13])};
                        Object objE3 = e.e(150973853);
                        if (objE3 == null) {
                            int i15 = 1935 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1));
                            int i16 = 21 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1));
                            char offsetAfter = (char) TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, i2);
                            byte b2 = (byte) ($$d & 7);
                            byte b3 = (byte) (b2 - 3);
                            objE3 = e.a(i15, i16, offsetAfter, -1365535612, false, $$e(b2, b3, b3), new Class[]{cls});
                        }
                        cArr[i13] = ((Character) ((Method) objE3).invoke(null, objArr2)).charValue();
                        bArr = bArr;
                        i13 = i13;
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                } else {
                    byte[] bArr2 = bArr;
                    int i17 = i13;
                    Object[] objArr3 = {Integer.valueOf(cArr2[i17])};
                    Object objE4 = e.e(150973853);
                    if (objE4 == null) {
                        int packedPositionChild = ExpandableListView.getPackedPositionChild(0L) + 1935;
                        int scrollBarFadeDuration = (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 20;
                        char trimmedLength = (char) TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING);
                        byte b4 = (byte) ($$d & 7);
                        byte b5 = (byte) (b4 - 3);
                        objE4 = e.a(packedPositionChild, scrollBarFadeDuration, trimmedLength, -1365535612, false, $$e(b4, b5, b5), new Class[]{cls});
                    }
                    cArr[i17] = ((Character) ((Method) objE4).invoke(null, objArr3)).charValue();
                    i13 = i17 + 1;
                    bArr = bArr2;
                }
                i2 = 0;
            }
            cArr2 = cArr;
        } else {
            j = 0;
        }
        byte[] bArr3 = bArr;
        char[] cArr3 = new char[i4];
        System.arraycopy(cArr2, i3, cArr3, 0, i4);
        if (bArr3 != null) {
            char[] cArr4 = new char[i4];
            sVar.e = 0;
            char c2 = 0;
            while (true) {
                int i18 = sVar.e;
                if (i18 >= i4) {
                    break;
                }
                int i19 = $10 + 49;
                $11 = i19 % 128;
                if (i19 % 2 != 0) {
                    c = 1;
                    if (bArr3[i18] == 1) {
                        char c3 = cArr3[i18];
                        Object[] objArr4 = new Object[i5];
                        objArr4[c] = Integer.valueOf(c2);
                        objArr4[0] = Integer.valueOf(c3);
                        objE2 = e.e(-755456832);
                        if (objE2 == null) {
                            int iMyPid = 1659 - (Process.myPid() >> 22);
                            int size = 19 - View.MeasureSpec.getSize(0);
                            char cResolveSizeAndState = (char) View.resolveSizeAndState(0, 0, 0);
                            byte b10 = (byte) ($$d & 5);
                            byte b11 = (byte) (b10 - 1);
                            objE2 = e.a(iMyPid, size, cResolveSizeAndState, 1956421081, false, $$e(b10, b11, b11), new Class[]{cls, cls});
                        }
                        cArr4[i18] = ((Character) ((Method) objE2).invoke(null, objArr4)).charValue();
                    } else {
                        Object[] objArr5 = {Integer.valueOf(cArr3[i18]), Integer.valueOf(c2)};
                        objE = e.e(511204739);
                        if (objE == null) {
                            byte b12 = (byte) 0;
                            byte b13 = b12;
                            objE = e.a((Process.getElapsedCpuTime() > j ? 1 : (Process.getElapsedCpuTime() == j ? 0 : -1)) + 1620, 18 - Color.green(0), (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 1), -1206098790, false, $$e(b12, b13, b13), new Class[]{cls, cls});
                        }
                        cArr4[i18] = ((Character) ((Method) objE).invoke(null, objArr5)).charValue();
                    }
                } else if (bArr3[i18] == 0) {
                    c = 1;
                    char c4 = cArr3[i18];
                    Object[] objArr6 = new Object[i5];
                    objArr6[c] = Integer.valueOf(c2);
                    objArr6[0] = Integer.valueOf(c4);
                    objE2 = e.e(-755456832);
                    if (objE2 == null) {
                        int iMyPid2 = 1659 - (Process.myPid() >> 22);
                        int size2 = 19 - View.MeasureSpec.getSize(0);
                        char cResolveSizeAndState2 = (char) View.resolveSizeAndState(0, 0, 0);
                        byte b14 = (byte) ($$d & 5);
                        byte b15 = (byte) (b14 - 1);
                        objE2 = e.a(iMyPid2, size2, cResolveSizeAndState2, 1956421081, false, $$e(b14, b15, b15), new Class[]{cls, cls});
                    }
                    cArr4[i18] = ((Character) ((Method) objE2).invoke(null, objArr6)).charValue();
                } else {
                    Object[] objArr7 = {Integer.valueOf(cArr3[i18]), Integer.valueOf(c2)};
                    objE = e.e(511204739);
                    if (objE == null) {
                        byte b16 = (byte) 0;
                        byte b17 = b16;
                        objE = e.a((Process.getElapsedCpuTime() > j ? 1 : (Process.getElapsedCpuTime() == j ? 0 : -1)) + 1620, 18 - Color.green(0), (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 1), -1206098790, false, $$e(b16, b17, b17), new Class[]{cls, cls});
                    }
                    cArr4[i18] = ((Character) ((Method) objE).invoke(null, objArr7)).charValue();
                }
                c2 = cArr4[sVar.e];
                Object[] objArr8 = {sVar, sVar};
                Object objE5 = e.e(-258857249);
                if (objE5 == null) {
                    objE5 = e.a((Process.myPid() >> 22) + 421, (KeyEvent.getMaxKeyCode() >> 16) + 55, (char) ((-1) - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0)), 1458970566, false, "w", new Class[]{Object.class, Object.class});
                }
                ((Method) objE5).invoke(null, objArr8);
                i5 = 2;
            }
            cArr3 = cArr4;
        }
        if (i11 > 0) {
            char[] cArr5 = new char[i4];
            i = 0;
            System.arraycopy(cArr3, 0, cArr5, 0, i4);
            int i20 = i4 - i11;
            System.arraycopy(cArr5, 0, cArr3, i20, i11);
            System.arraycopy(cArr5, i11, cArr3, 0, i20);
        } else {
            i = 0;
        }
        if (z) {
            char[] cArr6 = new char[i4];
            loop2: while (true) {
                sVar.e = i;
                while (true) {
                    int i21 = sVar.e;
                    if (i21 >= i4) {
                        break loop2;
                    }
                    int i22 = $11 + 55;
                    $10 = i22 % 128;
                    if (i22 % 2 != 0) {
                        cArr6[i21] = cArr3[i4 - i21];
                        i = 0;
                    } else {
                        cArr6[i21] = cArr3[(i4 - i21) - 1];
                        sVar.e = i21 + 1;
                    }
                }
            }
            cArr3 = cArr6;
        }
        if (i10 > 0) {
            sVar.e = 0;
            while (true) {
                int i23 = sVar.e;
                if (i23 >= i4) {
                    break;
                }
                cArr3[i23] = (char) (cArr3[i23] - iArr[2]);
                sVar.e = i23 + 1;
            }
        }
        String str3 = new String(cArr3);
        $10 = ($11 + 49) % 128;
        objArr[0] = str3;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void f(byte r7, short r8, short r9, java.lang.Object[] r10) {
        /*
            int r9 = r9 * 3
            int r9 = 1 - r9
            int r8 = r8 + 4
            byte[] r0 = com.assaabloy.seos.access.util.StrictByteArrayInputStream.$$a
            int r7 = r7 + 98
            byte[] r1 = new byte[r9]
            r2 = 0
            if (r0 != 0) goto L13
            r3 = r0
            r4 = r2
            r0 = r8
            goto L2b
        L13:
            r3 = r2
        L14:
            int r8 = r8 + 1
            int r4 = r3 + 1
            byte r5 = (byte) r7
            r1[r3] = r5
            if (r4 != r9) goto L25
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            r10[r2] = r7
            return
        L25:
            r3 = r0[r8]
            r6 = r0
            r0 = r8
            r8 = r3
            r3 = r6
        L2b:
            int r7 = r7 + r8
            r8 = r0
            r0 = r3
            r3 = r4
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.util.StrictByteArrayInputStream.f(byte, short, short, java.lang.Object[]):void");
    }

    static void init$0() {
        $$a = new byte[]{121, SeosApduFactory.INS_SELECT_ADF, -123, -2};
        $$b = 23;
    }

    static void init$1() {
        $$c = new byte[]{85, -66, 11, 93};
        $$d = 155;
    }

    public int available() throws IOException {
        d = (e + 35) % 128;
        int iAvailable = this.input.available();
        int i = d + 39;
        e = i % 128;
        if (i % 2 != 0) {
            return iAvailable;
        }
        throw null;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v5 byte[], still in use, count: 2, list:
          (r0v5 byte[]) from 0x0011: INVOKE 
          (wrap java.io.ByteArrayInputStream:0x000e: IGET (r2v0 'this' com.assaabloy.seos.access.util.StrictByteArrayInputStream A[IMMUTABLE_TYPE, THIS]) A[WRAPPED] (LINE:3) com.assaabloy.seos.access.util.StrictByteArrayInputStream.input java.io.ByteArrayInputStream)
          (r0v5 byte[])
          (1 int)
          (r3v0 int)
         VIRTUAL call: java.io.InputStream.read(byte[], int, int):int A[MD:(byte[], int, int):int throws java.io.IOException (c), WRAPPED] (LINE:3)
          (r0v5 byte[]) from 0x0023: PHI (r0 I:??) = (r0v3 byte[]), (r0v5 byte[]) binds: [B:8:0x0021, B:5:0x0015] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    public byte[] read(int r3) {
        /*
            r2 = this;
            int r0 = com.assaabloy.seos.access.util.StrictByteArrayInputStream.d
            int r0 = r0 + 97
            int r1 = r0 % 128
            com.assaabloy.seos.access.util.StrictByteArrayInputStream.e = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L18
            byte[] r0 = new byte[r3]
            java.io.ByteArrayInputStream r2 = r2.input
            r1 = 1
            int r2 = r2.read(r0, r1, r3)
            if (r2 < r3) goto L32
            goto L23
        L18:
            byte[] r0 = new byte[r3]
            java.io.ByteArrayInputStream r2 = r2.input
            r1 = 0
            int r2 = r2.read(r0, r1, r3)
            if (r2 < r3) goto L32
        L23:
            int r2 = com.assaabloy.seos.access.util.StrictByteArrayInputStream.e
            int r2 = r2 + 119
            int r3 = r2 % 128
            com.assaabloy.seos.access.util.StrictByteArrayInputStream.d = r3
            int r2 = r2 % 2
            if (r2 != 0) goto L30
            return r0
        L30:
            r2 = 0
            throw r2
        L32:
            java.lang.ArrayIndexOutOfBoundsException r2 = new java.lang.ArrayIndexOutOfBoundsException
            r2.<init>()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.util.StrictByteArrayInputStream.read(int):byte[]");
    }

    public StrictByteArrayInputStream skip(long j) {
        e = (d + 97) % 128;
        if (this.input.skip(j) != j) {
            throw new ArrayIndexOutOfBoundsException();
        }
        d = (e + 15) % 128;
        return this;
    }

    public StrictByteArrayInputStream(byte[] bArr) {
        this(new ByteArrayInputStream(bArr));
    }

    public int read() throws IOException {
        int i = d + 91;
        e = i % 128;
        if (i % 2 != 0) {
            int i2 = this.input.read();
            if (i2 != -1) {
                d = (e + 1) % 128;
                return i2;
            }
            throw new ArrayIndexOutOfBoundsException();
        }
        this.input.read();
        throw null;
    }
}
