package com.assaabloy.mobilekeys.api.internal.l.e;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.drawable.Drawable;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.assaabloy.mobilekeys.api.securesession.SecureSessionException;
import com.assaabloy.mobilekeys.api.securesession.SeosSecureSession;
import com.assaabloy.seos.access.util.SeosException;
import com.assaabloy.seos.c.h;
import com.assaabloy.seos.c.o;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.n;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Random;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class j implements SeosSecureSession {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int a;
    private static int[] b;
    private static int f;

    @NotNull
    private final h c;

    @NotNull
    private final ue.a d;

    @NotNull
    private final com.assaabloy.seos.c.j e;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] e;

        static {
            int[] iArr = new int[o.values().length];
            try {
                iArr[o.e.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            e = iArr;
        }
    }

    public static final class b implements SeosSecureSession.PublicKeyPair {

        @NotNull
        private final byte[] a;

        @NotNull
        private final byte[] d;

        public b(@NotNull byte[] bArr, @NotNull byte[] bArr2) {
            Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
            Intrinsics.checkNotNullParameter(bArr2, ResidentOffersDataFactory.EMPTY_STRING);
            this.a = bArr;
            this.d = bArr2;
        }

        @Override // com.assaabloy.mobilekeys.api.securesession.SeosSecureSession.PublicKeyPair
        @NotNull
        public final byte[] otherPublicKey() {
            return this.d;
        }

        @Override // com.assaabloy.mobilekeys.api.securesession.SeosSecureSession.PublicKeyPair
        @NotNull
        public final byte[] selfPublicKey() {
            return this.a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0028  */
    /* JADX WARN: Code duplicated, block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0028
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(short r5, byte r6, byte r7) {
        /*
            int r7 = r7 * 3
            int r0 = 1 - r7
            int r6 = r6 * 2
            int r6 = 4 - r6
            int r5 = 68 - r5
            byte[] r1 = com.assaabloy.mobilekeys.api.internal.l.e.j.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            int r7 = 0 - r7
            if (r1 != 0) goto L17
            r5 = r6
            r3 = r7
            r4 = r2
            goto L2a
        L17:
            r3 = r6
            r6 = r5
            r5 = r3
            r3 = r2
        L1b:
            byte r4 = (byte) r6
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r7) goto L28
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            return r5
        L28:
            r3 = r1[r5]
        L2a:
            int r3 = -r3
            int r6 = r6 + r3
            int r5 = r5 + 1
            r3 = r4
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.l.e.j.$$c(short, byte, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        a = 0;
        f = 1;
        b = new int[]{-191310497, -2107151450, 2119398935, -1488048845, -1988826923, 1501028596, 526986452, -2120455677, 1194992871, 267076344, 983189180, -801439988, -1826000933, 109699192, 670802034, -401674392, 889660207, 186179583};
    }

    public j(@NotNull h hVar, @NotNull com.assaabloy.seos.c.j jVar, @NotNull ue.a aVar) {
        Intrinsics.checkNotNullParameter(hVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(jVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(aVar, ResidentOffersDataFactory.EMPTY_STRING);
        this.c = hVar;
        this.e = jVar;
        this.d = aVar;
    }

    private static void g(int[] iArr, int i, Object[] objArr) throws Throwable {
        n nVar = new n();
        char[] cArr = new char[4];
        int i2 = 2;
        char[] cArr2 = new char[iArr.length * 2];
        int[] iArr2 = b;
        Class cls = Integer.TYPE;
        int i3 = 16;
        int i4 = 0;
        if (iArr2 != null) {
            int length = iArr2.length;
            int[] iArr3 = new int[length];
            int i5 = 0;
            while (i5 < length) {
                int i10 = $10 + 33;
                i2 = i2;
                $11 = i10 % 128;
                if (i10 % 2 == 0) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(iArr2[i5])};
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(451735595);
                        if (objE == null) {
                            int iKeyCodeFromString = KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 2217;
                            int scrollDefaultDelay = (ViewConfiguration.getScrollDefaultDelay() >> 16) + 20;
                            char cResolveOpacity = (char) Drawable.resolveOpacity(i4, i4);
                            byte b2 = (byte) i4;
                            byte b3 = b2;
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(iKeyCodeFromString, scrollDefaultDelay, cResolveOpacity, -1131886286, false, $$c(b2, b3, b3), new Class[]{cls});
                        }
                        iArr3[i5] = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                        i5++;
                        i3 = i3;
                        i4 = i4;
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                } else {
                    int i11 = i3;
                    int i12 = i4;
                    Object[] objArr3 = {Integer.valueOf(iArr2[i5])};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(451735595);
                    if (objE2 == null) {
                        byte b4 = (byte) i12;
                        byte b5 = b4;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(ImageFormat.getBitsPerPixel(i12) + 2218, View.MeasureSpec.getSize(i12) + 20, (char) Color.blue(i12), -1131886286, false, $$c(b4, b5, b5), new Class[]{cls});
                    }
                    iArr3[i5] = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                    i5++;
                    i3 = i11;
                    i4 = 0;
                }
            }
            iArr2 = iArr3;
        }
        int i13 = i2;
        int i14 = i3;
        int length2 = iArr2.length;
        int[] iArr4 = new int[length2];
        int[] iArr5 = b;
        long j = -1;
        if (iArr5 != null) {
            $10 = ($11 + 11) % 128;
            int length3 = iArr5.length;
            int[] iArr6 = new int[length3];
            int i15 = 0;
            while (i15 < length3) {
                int i16 = $10 + 103;
                $11 = i16 % 128;
                if (i16 % 2 == 0) {
                    Object[] objArr4 = {Integer.valueOf(iArr5[i15])};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(451735595);
                    if (objE3 == null) {
                        byte b10 = (byte) 0;
                        byte b11 = b10;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 2216, 21 - (SystemClock.currentThreadTimeMillis() > j ? 1 : (SystemClock.currentThreadTimeMillis() == j ? 0 : -1)), (char) KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), -1131886286, false, $$c(b10, b11, b11), new Class[]{cls});
                    }
                    iArr6[i15] = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                    i15 <<= 1;
                } else {
                    cArr = cArr;
                    iArr5 = iArr5;
                    j = j;
                    Object[] objArr5 = {Integer.valueOf(iArr5[i15])};
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(451735595);
                    if (objE4 == null) {
                        byte b12 = (byte) 0;
                        byte b13 = b12;
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a((Process.myTid() >> 22) + 2217, 20 - Color.red(0), (char) TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), -1131886286, false, $$c(b12, b13, b13), new Class[]{cls});
                    }
                    iArr6[i15] = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                    i15++;
                }
                j = j;
                cArr = cArr;
                iArr5 = iArr5;
            }
            iArr5 = iArr6;
        }
        char[] cArr3 = cArr;
        long j2 = j;
        char c = 0;
        System.arraycopy(iArr5, 0, iArr4, 0, length2);
        nVar.d = 0;
        while (true) {
            int i17 = nVar.d;
            if (i17 >= iArr.length) {
                objArr[0] = new String(cArr2, 0, i);
                return;
            }
            int i18 = iArr[i17];
            char c2 = (char) (i18 >> 16);
            cArr3[c] = c2;
            char c3 = (char) i18;
            cArr3[1] = c3;
            char c4 = (char) (iArr[i17 + 1] >> 16);
            cArr3[i13] = c4;
            char c5 = (char) iArr[i17 + 1];
            cArr3[3] = c5;
            nVar.e = (c2 << 16) + c3;
            nVar.b = (c4 << 16) + c5;
            n.a(iArr4);
            $11 = ($10 + 101) % 128;
            int i19 = 0;
            while (i19 < i14) {
                $10 = ($11 + 59) % 128;
                int i20 = nVar.e ^ iArr4[i19];
                nVar.e = i20;
                int iD = n.d(i20);
                Object[] objArr6 = new Object[4];
                objArr6[3] = nVar;
                objArr6[i13] = nVar;
                objArr6[1] = Integer.valueOf(iD);
                objArr6[0] = nVar;
                Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(92779548);
                if (objE5 == null) {
                    byte b14 = (byte) i13;
                    byte b15 = (byte) (b14 - 2);
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(1199 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), 18 - Color.red(0), (char) (ViewConfiguration.getWindowTouchSlop() >> 8), -1545368315, false, $$c(b14, b15, b15), new Class[]{Object.class, cls, Object.class, Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE5).invoke(null, objArr6)).intValue();
                nVar.e = nVar.b;
                nVar.b = iIntValue;
                i19++;
                $11 = ($10 + 75) % 128;
                i13 = 2;
                i14 = 16;
            }
            int i21 = nVar.e;
            int i22 = nVar.b;
            nVar.e = i22;
            nVar.b = i21;
            i14 = 16;
            int i23 = i21 ^ iArr4[16];
            nVar.b = i23;
            int i24 = i22 ^ iArr4[17];
            nVar.e = i24;
            cArr3[0] = (char) (i24 >>> 16);
            cArr3[1] = (char) i24;
            cArr3[2] = (char) (i23 >>> 16);
            cArr3[3] = (char) i23;
            n.a(iArr4);
            int i25 = nVar.d;
            cArr2[i25 * 2] = cArr3[0];
            cArr2[(i25 * 2) + 1] = cArr3[1];
            cArr2[(i25 * 2) + 2] = cArr3[2];
            cArr2[(i25 * 2) + 3] = cArr3[3];
            Object[] objArr7 = {nVar, nVar};
            Object objE6 = com.assaabloy.mobilekeys.api.internal.e.e(1813404730);
            if (objE6 == null) {
                int i26 = (SystemClock.currentThreadTimeMillis() > j2 ? 1 : (SystemClock.currentThreadTimeMillis() == j2 ? 0 : -1)) + 1198;
                int iCombineMeasuredStates = View.combineMeasuredStates(0, 0) + 18;
                char modifierMetaStateMask = (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 1);
                byte b16 = (byte) ($$b & 3);
                byte b17 = (byte) (b16 - 1);
                objE6 = com.assaabloy.mobilekeys.api.internal.e.a(i26, iCombineMeasuredStates, modifierMetaStateMask, -898472669, false, $$c(b16, b17, b17), new Class[]{Object.class, Object.class});
            }
            ((Method) objE6).invoke(null, objArr7);
            i13 = 2;
            c = 0;
        }
    }

    static void init$0() {
        $$a = new byte[]{53, 95, -118, -67};
        $$b = 237;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        int i = f + 79;
        a = i % 128;
        if (i % 2 == 0) {
            this.d.close();
        } else {
            this.d.close();
            throw null;
        }
    }

    @Override // com.assaabloy.mobilekeys.api.securesession.SeosSecureSession
    @Nullable
    public final SeosSecureSession.PublicKeyPair getPublicKeys() {
        b bVar;
        com.assaabloy.seos.c.d.o oVar = (com.assaabloy.seos.c.d.o) this.c.c(this.e, new com.assaabloy.seos.c.d.a());
        if (oVar != null) {
            byte[] bArr = (byte[]) com.assaabloy.seos.c.d.o.a(new Random().nextInt(637957137), new Object[]{oVar}, (int) Runtime.getRuntime().maxMemory(), Process.myUid(), 408144245, (int) Process.getElapsedCpuTime(), -408144244);
            Intrinsics.checkNotNullExpressionValue(bArr, ResidentOffersDataFactory.EMPTY_STRING);
            byte[] bArr2 = (byte[]) com.assaabloy.seos.c.d.o.a(Thread.activeCount(), new Object[]{oVar}, Thread.activeCount(), Process.myTid(), -389672071, new Random().nextInt(674151995), 389672071);
            Intrinsics.checkNotNullExpressionValue(bArr2, ResidentOffersDataFactory.EMPTY_STRING);
            bVar = new b(bArr, bArr2);
        } else {
            f = (a + 5) % 128;
            bVar = null;
        }
        int i = a + 25;
        f = i % 128;
        if (i % 2 != 0) {
            return bVar;
        }
        throw null;
    }

    @Override // com.assaabloy.mobilekeys.api.securesession.SeosSecureSession
    public final boolean isOpen() throws Throwable {
        a = (f + 47) % 128;
        o oVarD = this.c.d(this.e);
        if ((oVarD == null ? -1 : a.e[oVarD.ordinal()]) == 1) {
            Object[] objArr = new Object[1];
            g(new int[]{108972502, 1095116995, -740878988, 257349626, -1108047485, -2018815406, 752493756, 1620102600, 1769606368, -34564864, -1660601074, -1359992928, 714056326, 2032496366, 1456644335, -343668164, 108132321, 178724787, -816973278, -1703875080, 144906436, 2072521334, 1396384108, 1787013352, -570550840, -1938413125, -1129653053, 555249526, 193582772, -559851151, -1822842800, -1692600184, 1229437439, 1501159765, 1389584806, 1353034280}, 72 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), objArr);
            throw new Error(((String) objArr[0]).intern());
        }
        if (oVarD != o.b) {
            return true;
        }
        int i = a + 101;
        f = i % 128;
        if (i % 2 != 0) {
            return false;
        }
        throw null;
    }

    @Override // com.assaabloy.mobilekeys.api.securesession.SeosSecureSession
    @Nullable
    public final byte[] read(long j) throws SecureSessionException {
        a = (f + 57) % 128;
        try {
            byte[] bArr = this.d.read(j);
            if (bArr == null) {
                return null;
            }
            byte[] bArr2 = (byte[]) this.c.c(this.e, new com.assaabloy.seos.c.d.e(bArr));
            f = (a + 77) % 128;
            return bArr2;
        } catch (SeosException e) {
            throw new SecureSessionException(e.getMessage());
        }
    }

    @Override // com.assaabloy.mobilekeys.api.securesession.SeosSecureSession
    public final void write(@NotNull byte[] bArr) throws Throwable {
        Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
        this.d.write((byte[]) this.c.c(this.e, new com.assaabloy.seos.c.d.c(bArr)));
        int i = f + 113;
        a = i % 128;
        if (i % 2 != 0) {
            int i2 = 75 / 0;
        }
    }
}
