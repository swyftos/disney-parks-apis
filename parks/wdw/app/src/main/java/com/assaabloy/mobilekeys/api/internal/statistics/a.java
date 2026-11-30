package com.assaabloy.mobilekeys.api.internal.statistics;

import android.graphics.PointF;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class a extends ai {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;

    @NotNull
    private static final String a;
    private static int b;
    private static int[] c;

    @NotNull
    private static final String d;
    private static int e;

    public static final class c {
        private c() {
        }

        public /* synthetic */ c(byte b) {
            this();
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(int r6, byte r7, int r8) {
        /*
            int r6 = r6 * 2
            int r6 = r6 + 4
            int r7 = r7 * 4
            int r0 = 1 - r7
            byte[] r1 = com.assaabloy.mobilekeys.api.internal.statistics.a.$$a
            int r8 = r8 + 66
            byte[] r0 = new byte[r0]
            r2 = 0
            int r7 = 0 - r7
            if (r1 != 0) goto L17
            r4 = r8
            r3 = r2
            r8 = r6
            goto L2d
        L17:
            r3 = r8
            r8 = r6
            r6 = r3
            r3 = r2
        L1b:
            byte r4 = (byte) r6
            r0[r3] = r4
            if (r3 != r7) goto L26
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L26:
            int r3 = r3 + 1
            r4 = r1[r8]
            r5 = r8
            r8 = r6
            r6 = r5
        L2d:
            int r6 = r6 + 1
            int r4 = -r4
            int r8 = r8 + r4
            r5 = r8
            r8 = r6
            r6 = r5
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.statistics.a.$$c(int, byte, int):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        b = 0;
        e = 1;
        a();
        new c((byte) 0);
        Object[] objArr = new Object[1];
        f(new int[]{-345031066, 1383466745, -987689549, 1220443099}, 7 - (ViewConfiguration.getWindowTouchSlop() >> 8), objArr);
        d = ((String) objArr[0]).intern();
        Object[] objArr2 = new Object[1];
        f(new int[]{536064754, 1409128431, -1143130063, 730400757, -499286552, -464763864, -82354372, -672456383, 1102956568, -1320867323, 727842915, 696859419}, (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 21, objArr2);
        a = ((String) objArr2[0]).intern();
        int i = e + 49;
        b = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public /* synthetic */ a(com.assaabloy.mobilekeys.api.internal.b bVar, Exception exc) {
        this(bVar, exc, (byte) 0);
    }

    static void a() {
        c = new int[]{1985418999, 1171239747, 681466048, -1252104810, 287531485, 1917546822, 426242729, -1293799959, 1081355225, 853986637, -1505280302, 1188970500, 1429797962, -1549454285, -287332321, 780691443, 286249036, 911981185};
    }

    private static void f(int[] iArr, int i, Object[] objArr) throws Throwable {
        com.e.b.n nVar = new com.e.b.n();
        char[] cArr = new char[4];
        int i2 = 2;
        char[] cArr2 = new char[iArr.length * 2];
        int[] iArr2 = c;
        int i3 = 451735595;
        Class cls = Integer.TYPE;
        int i4 = 16;
        int i5 = 0;
        if (iArr2 != null) {
            $10 = ($11 + 47) % 128;
            int length = iArr2.length;
            int[] iArr3 = new int[length];
            int i10 = 0;
            while (i10 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(iArr2[i10])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(i3);
                    if (objE == null) {
                        byte b2 = (byte) i5;
                        byte b3 = b2;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(2217 - (ViewConfiguration.getTouchSlop() >> 8), (ViewConfiguration.getJumpTapTimeout() >> 16) + 20, (char) (ViewConfiguration.getDoubleTapTimeout() >> 16), -1131886286, false, $$c(b2, b3, (byte) (b3 + 2)), new Class[]{cls});
                    }
                    iArr3[i10] = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                    i10++;
                    i3 = i3;
                    i2 = i2;
                    i4 = i4;
                    i5 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            iArr2 = iArr3;
        }
        int i11 = i2;
        int i12 = i3;
        int i13 = i4;
        int length2 = iArr2.length;
        int[] iArr4 = new int[length2];
        int[] iArr5 = c;
        if (iArr5 != null) {
            int length3 = iArr5.length;
            int[] iArr6 = new int[length3];
            int i14 = 0;
            while (i14 < length3) {
                $10 = ($11 + 89) % 128;
                Object[] objArr3 = {Integer.valueOf(iArr5[i14])};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i12);
                if (objE2 == null) {
                    byte b4 = (byte) 0;
                    byte b5 = b4;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(View.combineMeasuredStates(0, 0) + 2217, 20 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (char) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) - 1), -1131886286, false, $$c(b4, b5, (byte) (b5 + 2)), new Class[]{cls});
                }
                iArr6[i14] = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                i14++;
                cArr = cArr;
            }
            iArr5 = iArr6;
        }
        char[] cArr3 = cArr;
        char c2 = 0;
        System.arraycopy(iArr5, 0, iArr4, 0, length2);
        nVar.d = 0;
        while (true) {
            int i15 = nVar.d;
            if (i15 >= iArr.length) {
                objArr[0] = new String(cArr2, 0, i);
                return;
            }
            int i16 = iArr[i15];
            char c3 = (char) (i16 >> 16);
            cArr3[c2] = c3;
            char c4 = (char) i16;
            cArr3[1] = c4;
            char c5 = (char) (iArr[i15 + 1] >> 16);
            cArr3[i11] = c5;
            char c10 = (char) iArr[i15 + 1];
            cArr3[3] = c10;
            nVar.e = (c3 << 16) + c4;
            nVar.b = (c5 << 16) + c10;
            com.e.b.n.a(iArr4);
            int i17 = 0;
            while (i17 < i13) {
                int i18 = $11 + 81;
                $10 = i18 % 128;
                if (i18 % 2 != 0) {
                    int i19 = nVar.e ^ iArr4[i17];
                    nVar.e = i19;
                    int iD = com.e.b.n.d(i19);
                    Object[] objArr4 = new Object[4];
                    objArr4[3] = nVar;
                    objArr4[i11] = nVar;
                    objArr4[1] = Integer.valueOf(iD);
                    objArr4[0] = nVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(92779548);
                    if (objE3 == null) {
                        byte b10 = (byte) 0;
                        byte b11 = b10;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 1198, (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 18, (char) View.getDefaultSize(0, 0), -1545368315, false, $$c(b10, b11, b11), new Class[]{Object.class, cls, Object.class, Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                    nVar.e = nVar.b;
                    nVar.b = iIntValue;
                    i17 += 117;
                } else {
                    int i20 = nVar.e ^ iArr4[i17];
                    nVar.e = i20;
                    int iD2 = com.e.b.n.d(i20);
                    Object[] objArr5 = new Object[4];
                    objArr5[3] = nVar;
                    objArr5[i11] = nVar;
                    objArr5[1] = Integer.valueOf(iD2);
                    objArr5[0] = nVar;
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(92779548);
                    if (objE4 == null) {
                        byte b12 = (byte) 0;
                        byte b13 = b12;
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a((CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 1199, 17 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), (char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), -1545368315, false, $$c(b12, b13, b13), new Class[]{Object.class, cls, Object.class, Object.class});
                    }
                    int iIntValue2 = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                    nVar.e = nVar.b;
                    nVar.b = iIntValue2;
                    i17++;
                }
                i13 = 16;
            }
            int i21 = nVar.e;
            int i22 = nVar.b;
            nVar.e = i22;
            nVar.b = i21;
            i13 = 16;
            int i23 = i21 ^ iArr4[16];
            nVar.b = i23;
            int i24 = iArr4[17] ^ i22;
            nVar.e = i24;
            cArr3[0] = (char) (i24 >>> 16);
            cArr3[1] = (char) i24;
            cArr3[i11] = (char) (i23 >>> 16);
            cArr3[3] = (char) i23;
            com.e.b.n.a(iArr4);
            int i25 = nVar.d;
            cArr2[i25 * 2] = cArr3[0];
            cArr2[(i25 * 2) + 1] = cArr3[1];
            cArr2[(i25 * 2) + 2] = cArr3[i11];
            cArr2[(i25 * 2) + 3] = cArr3[3];
            int i26 = i11;
            Object[] objArr6 = new Object[i26];
            objArr6[1] = nVar;
            objArr6[0] = nVar;
            Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1813404730);
            if (objE5 == null) {
                byte b14 = (byte) 0;
                byte b15 = b14;
                objE5 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 1199, 18 - View.resolveSizeAndState(0, 0, 0), (char) KeyEvent.getDeadChar(0, 0), -898472669, false, $$c(b14, b15, (byte) (b15 + 1)), new Class[]{Object.class, Object.class});
            }
            ((Method) objE5).invoke(null, objArr6);
            i11 = i26;
            c2 = 0;
        }
    }

    static void init$0() {
        $$a = new byte[]{16, -5, SeosApduFactory.INS_FS_OPS, -44};
        $$b = 244;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private a(@NotNull com.assaabloy.mobilekeys.api.internal.b bVar, @NotNull Exception exc, byte b2) {
        super(z.b.s, (Pair[]) Arrays.copyOf(new Pair[]{TuplesKt.to(d, com.assaabloy.mobilekeys.api.internal.util.h.d(exc)), TuplesKt.to(a, bVar.a())}, 2));
        Intrinsics.checkNotNullParameter(bVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(exc, ResidentOffersDataFactory.EMPTY_STRING);
    }
}
