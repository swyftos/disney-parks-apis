package com.assaabloy.seos.access.commands;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.auth.SymmetricAuthenticationKeyset;
import com.assaabloy.seos.access.crypto.SymmetricKeyPair;
import com.assaabloy.seos.access.domain.SelectionResult;
import com.assaabloy.seos.access.internal.b.c;
import com.assaabloy.seos.access.internal.b.e;
import com.assaabloy.seos.access.internal.b.n;
import com.assaabloy.seos.access.internal.b.o;
import com.assaabloy.seos.access.internal.util.HexUtils;
import com.assaabloy.seos.access.util.SeosException;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.l;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Arrays;

/* JADX INFO: loaded from: classes13.dex */
public class MutualAuthentication implements Command<o> {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10 = 0;
    private static int $11 = 0;
    private static final int RANDOM_LENGTH = 8;
    private static byte[] a;
    private static int b;
    private static int c;
    private static short[] d;
    private static int e;
    private static int f;
    private static int h;
    private static long i;
    private static char[] j;
    private final SymmetricKeyPair authenticationKeys;
    private final byte[] keyIfd;
    private final byte keyReference;
    private final byte[] randomIcc;
    private final byte[] randomIfd;
    private final SelectionResult selectionResult;

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0024). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0022
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(short r6, short r7, short r8) {
        /*
            int r8 = 111 - r8
            int r6 = r6 * 4
            int r6 = 1 - r6
            byte[] r0 = com.assaabloy.seos.access.commands.MutualAuthentication.$$a
            int r7 = r7 * 2
            int r7 = r7 + 4
            byte[] r1 = new byte[r6]
            r2 = 0
            if (r0 != 0) goto L14
            r3 = r6
            r4 = r2
            goto L24
        L14:
            r3 = r2
        L15:
            int r4 = r3 + 1
            byte r5 = (byte) r8
            r1[r3] = r5
            if (r4 != r6) goto L22
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L22:
            r3 = r0[r7]
        L24:
            int r3 = -r3
            int r7 = r7 + 1
            int r8 = r8 + r3
            r3 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.commands.MutualAuthentication.$$c(short, short, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        f = 0;
        h = 1;
        e = -1839004796;
        b = 1280141381;
        c = -286116865;
        a = new byte[]{-111, 39, -35, 43, 42, -39, 41, SeosApduFactory.INS_PUT_DATA, 14, 12, 44, -41, -15, 6, -46, 44, -41, -111, 102, -22, -40, -45, 56, 31, -103, 41, 39, SeosApduFactory.INS_PUT_DATA, -47, 62, -46, -34, 105, -102, 59, -57, 57, SeosApduFactory.INS_PUT_DATA, -102, -34, 63, -47, 13, 8, -112, -41, -42, -47, 34, -38, 1, 40, -61, 39, 59, -28, -41, -42, -47, 34, -38, 1, 40, -62, 15, -11, -46, 52, -42, -126, -48, 63, -35, 42, -45, 0, 57, -106, 42, 37, -35, 42, -45, 32, 25, SeosApduFactory.INS_FS_OPS, -41, -42, -47, 34, -38, 33, -124, 33, -46, 42, -33, 33, 56, -60, -46, 42, -38, 36, 46, 61, -16, 35, -46, -119, -44, 32, 63, -59, -46, 42, -38, 36, 46, 61, -16, 35, -46, -103, 37, -44, 9, -56, -46, 42, -38, 36, 46, 61, 14, SeosApduFactory.INS_REMOVE, -47, 110, -106, 42, 37, -35, 42, -45, 32, 25, SeosApduFactory.INS_FS_OPS, -41, -42, -47, 34, -38, 33, -80, 37, -41, 43, -6, -112, 43, 47, -41, 61, 46, 55, -51, -35, 63, -46, -42, 47, -47, -39, 46, 33, 14, 57, -106, 46, 33, 46, 25, -103, 41, 39, SeosApduFactory.INS_PUT_DATA, -47, 62, -46, -34, 105, -31, -57, 57, SeosApduFactory.INS_PUT_DATA, -122, -35, 63, -46, -42, 47, -47, -39, 46, 33, 14, -14, -35, 63, -61, 33, SeosApduFactory.INS_PUT_DATA, 37, -46, -126, 39, -35, 43, 42, -39, 41, SeosApduFactory.INS_PUT_DATA, 14, 12, 44, -41, -15, -56, 61, -46, -41, 36, -63, 14, -13, 35, -46};
        j = new char[]{62592, 42413, 22206, 2018, 45101, 24839, 4721, 49996, 32170, 11911, 57251, 35047, 14630, 59905, 39798, 13380, 59119, 38828, 16574, 61922, 41517, 21255, 3185, 48460, 28586, 6279, 51631, 31456, 11134, 50230, 30032, 62626, 42381, 22247, 2001, 45100, 24842, 4711, 49933, 32160, 11916, 57325, 35031, 14630, 59917, 39799, 13325, 59059, 38798, 16557, 61939, 41506, 21248, 3176, 48450, 28580, 6278, 51662, 31426, 11053, 50178, 30052, 9798, 53425, 13427, 25937, 38432, 50980, 28917, 41431, 53951, 917, 48499, 61009, 7965, 18458, 63986, 10971, 62640, 42378, 22244, 1997, 45090, 24855, 4726, 50001, 32166, 11920, 32483, 12225, 56496, 36269, 14954, 60247, 38960, 18693, 63466, 42183, 21921, 921, 21174, 41436, 61674, 18199, 38449, 58716, 13366, 35483, 55735, 10454, 32748, 52765, 7478, 27724, 49974, 4488, 24757, 46998, 1739, 21777, 42047, 64342, 19065, 39052, 61357, 16074, 36349, 62647, 42380, 22209, 2010, 45111, 24838, 4674, 50001, 32177, 11906, 57338, 13464, 26035, 38596, 51187, 28764, 41249, 53847, 881, 48519, 61088, 8155, 18662, 63755, 10876, 23377, 62583, 9856, 22438, 32924, 12746, 25159, 37730, 52235, 32081, 44951, 55456, 2502, 47867, 60180, 1083, 46417, 58995, 4230, 16823};
        i = -277368784255212061L;
    }

    MutualAuthentication(SymmetricAuthenticationKeyset symmetricAuthenticationKeyset, byte[] bArr, SelectionResult selectionResult, boolean z) {
        if (symmetricAuthenticationKeyset == null) {
            throw new SeosException("Mutual authentication requires an authentication key");
        }
        if (bArr == null || bArr.length == 0) {
            throw new SeosException("Random ICC must be initialized");
        }
        if (selectionResult == null) {
            throw new SeosException("Mutual authentication requires a selectionResult");
        }
        this.randomIcc = Arrays.copyOf(bArr, bArr.length);
        this.selectionResult = selectionResult;
        this.keyReference = symmetricAuthenticationKeyset.keyReference();
        this.authenticationKeys = symmetricAuthenticationKeyset.authenticationKeys(selectionResult);
        this.keyIfd = e.d(z);
        this.randomIfd = e.b(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v10 */
    /* JADX WARN: Type inference failed for: r19v11 */
    /* JADX WARN: Type inference failed for: r19v12 */
    /* JADX WARN: Type inference failed for: r19v13 */
    /* JADX WARN: Type inference failed for: r19v14 */
    /* JADX WARN: Type inference failed for: r19v15 */
    /* JADX WARN: Type inference failed for: r19v16 */
    /* JADX WARN: Type inference failed for: r19v17 */
    /* JADX WARN: Type inference failed for: r19v18 */
    /* JADX WARN: Type inference failed for: r19v19 */
    /* JADX WARN: Type inference failed for: r19v2, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r19v20 */
    /* JADX WARN: Type inference failed for: r19v21 */
    /* JADX WARN: Type inference failed for: r19v22 */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r19v6 */
    /* JADX WARN: Type inference failed for: r19v7 */
    /* JADX WARN: Type inference failed for: r19v8 */
    /* JADX WARN: Type inference failed for: r19v9 */
    /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
        java.util.NoSuchElementException
        	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
        	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
        	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
        	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
        	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
        */
    public static java.lang.Object[] c(android.content.Context r42, int r43, int r44) {
        /*
            Method dump skipped, instruction units count: 3446
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.commands.MutualAuthentication.c(android.content.Context, int, int):java.lang.Object[]");
    }

    private static void g(int i2, short s, int i3, byte b2, int i4, Object[] objArr) throws Throwable {
        int i5;
        long j2;
        int i10;
        int i11;
        int i12;
        int i13;
        l lVar = new l();
        StringBuilder sb = new StringBuilder();
        int i14 = 2;
        try {
            int i15 = 1;
            Object[] objArr2 = {Integer.valueOf(i4), Integer.valueOf(b)};
            int i16 = 0;
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
            Class cls = Integer.TYPE;
            if (objE == null) {
                byte b3 = (byte) 0;
                byte b4 = b3;
                objE = com.assaabloy.mobilekeys.api.internal.e.a(1141 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING), 20 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), (char) (Process.myTid() >> 22), -1683136635, false, $$c(b3, b4, (byte) (b4 | 11)), new Class[]{cls, cls});
            }
            int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
            boolean z = iIntValue == -1;
            if (z) {
                byte[] bArr = a;
                if (bArr != null) {
                    int length = bArr.length;
                    byte[] bArr2 = new byte[length];
                    int i17 = 0;
                    while (i17 < length) {
                        Object[] objArr3 = {Integer.valueOf(bArr[i17])};
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1408393621);
                        if (objE2 == null) {
                            byte b5 = (byte) i16;
                            byte b10 = b5;
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(Color.red(i16) + 1348, ((Process.getThreadPriority(i16) + 20) >> 6) + 19, (char) ((ViewConfiguration.getPressedStateDuration() >> 16) + 40574), 174696306, false, $$c(b5, b10, (byte) (b10 | 10)), new Class[]{cls});
                        }
                        bArr2[i17] = ((Byte) ((Method) objE2).invoke(null, objArr3)).byteValue();
                        i17++;
                        i14 = i14;
                        i16 = i16;
                        i15 = i15;
                    }
                    bArr = bArr2;
                }
                int i18 = i14;
                i5 = i15;
                int i19 = i16;
                j2 = -4629929882874451924L;
                if (bArr != null) {
                    int i20 = $10 + 67;
                    $11 = i20 % 128;
                    if (i20 % 2 == 0) {
                        byte[] bArr3 = a;
                        Object[] objArr4 = new Object[i18];
                        objArr4[i5] = Integer.valueOf(e);
                        objArr4[i19] = Integer.valueOf(i2);
                        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
                        if (objE3 == null) {
                            byte b11 = (byte) i19;
                            byte b12 = b11;
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1142 - (ViewConfiguration.getWindowTouchSlop() >> 8), 19 - View.resolveSize(i19, i19), (char) (KeyEvent.getMaxKeyCode() >> 16), -1683136635, false, $$c(b11, b12, (byte) (b12 | 11)), new Class[]{cls, cls});
                        }
                        i13 = ((byte) (((long) bArr3[((Integer) ((Method) objE3).invoke(null, objArr4)).intValue()]) - 4629929882874451924L)) >>> ((int) (((long) b) * (-4629929882874451924L)));
                    } else {
                        byte[] bArr4 = a;
                        Object[] objArr5 = new Object[2];
                        objArr5[i5] = Integer.valueOf(e);
                        objArr5[0] = Integer.valueOf(i2);
                        Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(r3);
                        if (objE4 == null) {
                            byte b13 = (byte) 0;
                            byte b14 = b13;
                            objE4 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 1143, 18 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING), (char) (1 - (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1))), -1683136635, false, $$c(b13, b14, (byte) (b14 | 11)), new Class[]{cls, cls});
                        }
                        i13 = ((byte) (((long) bArr4[((Integer) ((Method) objE4).invoke(null, objArr5)).intValue()]) ^ (-4629929882874451924L))) + ((int) (((long) b) ^ (-4629929882874451924L)));
                    }
                    iIntValue = (byte) i13;
                } else {
                    iIntValue = (short) (((short) (((long) d[i2 + ((int) (((long) e) ^ (-4629929882874451924L)))]) ^ (-4629929882874451924L))) + ((int) (((long) b) ^ (-4629929882874451924L))));
                }
            } else {
                i5 = 1;
                j2 = -4629929882874451924L;
            }
            if (iIntValue > 0) {
                int i21 = ((i2 + iIntValue) - 2) + ((int) (((long) e) ^ j2));
                if (z) {
                    $11 = ($10 + 61) % 128;
                    i10 = i5;
                } else {
                    i10 = 0;
                }
                lVar.c = i21 + i10;
                int i22 = c;
                Object[] objArr6 = new Object[4];
                objArr6[3] = sb;
                objArr6[2] = Integer.valueOf(i22);
                objArr6[i5] = Integer.valueOf(i3);
                objArr6[0] = lVar;
                Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-1850415226);
                if (objE5 == null) {
                    byte b15 = (byte) 0;
                    byte b16 = b15;
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(2157 - ImageFormat.getBitsPerPixel(0), (ViewConfiguration.getDoubleTapTimeout() >> 16) + 20, (char) (9700 - KeyEvent.normalizeMetaState(0)), 936435359, false, $$c(b15, b16, (byte) (b16 | 13)), new Class[]{Object.class, cls, cls, Object.class});
                }
                ((StringBuilder) ((Method) objE5).invoke(null, objArr6)).append(lVar.b);
                lVar.a = lVar.b;
                byte[] bArr5 = a;
                if (bArr5 != null) {
                    int length2 = bArr5.length;
                    byte[] bArr6 = new byte[length2];
                    int i23 = 0;
                    while (i23 < length2) {
                        bArr6[i23] = (byte) (((long) bArr5[i23]) ^ j2);
                        i23++;
                        $11 = ($10 + 109) % 128;
                    }
                    bArr5 = bArr6;
                }
                if (bArr5 != null) {
                    i12 = i5;
                    i11 = i12;
                } else {
                    i11 = i5;
                    i12 = 0;
                }
                while (true) {
                    lVar.e = i11;
                    if (lVar.e >= iIntValue) {
                        break;
                    }
                    if (i12 != 0) {
                        byte[] bArr7 = a;
                        int i24 = lVar.c;
                        lVar.c = i24 - 1;
                        lVar.b = (char) (lVar.a + (((byte) (((byte) (((long) bArr7[i24]) ^ j2)) + s)) ^ b2));
                    } else {
                        short[] sArr = d;
                        int i25 = lVar.c;
                        lVar.c = i25 - 1;
                        lVar.b = (char) (lVar.a + (((short) (((short) (((long) sArr[i25]) ^ j2)) + s)) ^ b2));
                    }
                    sb.append(lVar.b);
                    lVar.a = lVar.b;
                    i11 = lVar.e + 1;
                }
            }
            objArr[0] = sb.toString();
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    static void init$0() {
        $$a = new byte[]{123, 88, -28, 122};
        $$b = 72;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0279  */
    /* JADX WARN: Code duplicated, block: B:53:0x027a  */
    private static void k(int i2, int i3, char c2, Object[] objArr) throws Throwable {
        Throwable cause;
        char c3;
        int i4;
        int i5;
        char c4;
        com.e.b.o oVar = new com.e.b.o();
        long[] jArr = new long[i3];
        oVar.a = 0;
        while (true) {
            int i10 = oVar.a;
            if (i10 >= i3) {
                break;
            }
            int i11 = $11 + 35;
            $10 = i11 % 128;
            int i12 = i11 % 2;
            Class cls = Long.TYPE;
            Class cls2 = Integer.TYPE;
            if (i12 != 0) {
                try {
                    Object[] objArr2 = {Integer.valueOf(j[i2 - i10])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-862709795);
                    if (objE == null) {
                        c3 = 1;
                        i4 = 60986;
                        i5 = 1318219869;
                        byte b2 = (byte) 0;
                        c4 = 3;
                        byte b3 = b2;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(1217 - (ViewConfiguration.getTouchSlop() >> 8), 19 - KeyEvent.normalizeMetaState(0), (char) (1 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), 1794125508, false, $$c(b2, b3, (byte) (b3 + 1)), new Class[]{cls2});
                    } else {
                        c3 = 1;
                        i4 = 60986;
                        i5 = 1318219869;
                        c4 = 3;
                    }
                    Long l = (Long) ((Method) objE).invoke(null, objArr2);
                    l.longValue();
                    long j2 = i10;
                    long j3 = i;
                    Object[] objArr3 = new Object[4];
                    objArr3[c4] = Integer.valueOf(c2);
                    objArr3[r7] = Long.valueOf(j3);
                    objArr3[c3] = Long.valueOf(j2);
                    objArr3[0] = l;
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i5);
                    if (objE2 == null) {
                        byte b4 = (byte) 0;
                        byte b5 = b4;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(View.MeasureSpec.getSize(0) + 2099, (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 18, (char) (ExpandableListView.getPackedPositionType(0L) + i4), -386512572, false, $$c(b4, b5, b5), new Class[]{cls, cls, cls, cls2});
                    }
                    jArr[i10] = ((Long) ((Method) objE2).invoke(null, objArr3)).longValue();
                    Object[] objArr4 = new Object[2];
                    objArr4[c3] = oVar;
                    objArr4[0] = oVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
                    if (objE3 == null) {
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(2385 - ExpandableListView.getPackedPositionChild(0L), 17 - (ViewConfiguration.getPressedStateDuration() >> 16), (char) (4679 - (ViewConfiguration.getScrollBarSize() >> 8)), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                } catch (Throwable th2) {
                    cause = th2.getCause();
                    if (cause != null) {
                        throw th2;
                    }
                    throw cause;
                }
            } else {
                Object[] objArr5 = {Integer.valueOf(j[i2 + i10])};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-862709795);
                if (objE4 == null) {
                    byte b10 = (byte) 0;
                    byte b11 = b10;
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 1217, 20 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 1), 1794125508, false, $$c(b10, b11, (byte) (b11 + 1)), new Class[]{cls2});
                }
                Long l2 = (Long) ((Method) objE4).invoke(null, objArr5);
                l2.longValue();
                Object[] objArr6 = {l2, Long.valueOf(i10), Long.valueOf(i), Integer.valueOf(c2)};
                Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1318219869);
                if (objE5 == null) {
                    byte b12 = (byte) 0;
                    byte b13 = b12;
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 2100, (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 18, (char) ((ViewConfiguration.getTapTimeout() >> 16) + 60986), -386512572, false, $$c(b12, b13, b13), new Class[]{cls, cls, cls, cls2});
                }
                jArr[i10] = ((Long) ((Method) objE5).invoke(null, objArr6)).longValue();
                Object[] objArr7 = {oVar, oVar};
                Object objE6 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
                if (objE6 == null) {
                    objE6 = com.assaabloy.mobilekeys.api.internal.e.a(2386 - View.resolveSize(0, 0), 17 - ExpandableListView.getPackedPositionGroup(0L), (char) (4679 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0)), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                }
                ((Method) objE6).invoke(null, objArr7);
            }
            cause = th2.getCause();
            if (cause != null) {
                throw th2;
            }
            throw cause;
        }
        char[] cArr = new char[i3];
        oVar.a = 0;
        while (true) {
            int i13 = oVar.a;
            if (i13 >= i3) {
                objArr[0] = new String(cArr);
                return;
            }
            $10 = ($11 + 79) % 128;
            cArr[i13] = (char) jArr[i13];
            Object[] objArr8 = {oVar, oVar};
            Object objE7 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
            if (objE7 == null) {
                objE7 = com.assaabloy.mobilekeys.api.internal.e.a(2386 - KeyEvent.normalizeMetaState(0), 17 - View.combineMeasuredStates(0, 0), (char) ((ViewConfiguration.getEdgeSlop() >> 16) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
            }
            ((Method) objE7).invoke(null, objArr8);
        }
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public ApduCommand createCommand(SelectionResult selectionResult) {
        h = (f + 37) % 128;
        ApduCommand apduCommandMutualAuthenticationCommand = SeosApduFactory.mutualAuthenticationCommand(this.keyReference, e.d(this.authenticationKeys, this.randomIfd, this.randomIcc, this.keyIfd).d());
        int i2 = h + 95;
        f = i2 % 128;
        if (i2 % 2 == 0) {
            return apduCommandMutualAuthenticationCommand;
        }
        throw null;
    }

    byte[] getKeyIfd() {
        int i2 = h + 69;
        f = i2 % 128;
        int i3 = i2 % 2;
        byte[] bArr = this.keyIfd;
        if (i3 != 0) {
            Arrays.copyOf(bArr, bArr.length);
            throw null;
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        int i4 = h + 13;
        f = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 49 / 0;
        }
        return bArrCopyOf;
    }

    byte[] getRandomIfd() {
        int i2 = h + 25;
        f = i2 % 128;
        int i3 = i2 % 2;
        byte[] bArr = this.randomIfd;
        if (i3 == 0) {
            return Arrays.copyOf(bArr, bArr.length);
        }
        Arrays.copyOf(bArr, bArr.length);
        throw null;
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public /* bridge */ /* synthetic */ o parseResponse(byte[] bArr) throws IOException {
        h = (f + 7) % 128;
        o response = parseResponse(bArr);
        f = (h + 79) % 128;
        return response;
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public boolean supportsSecureMessaging() {
        int i2 = h + 43;
        f = i2 % 128;
        if (i2 % 2 == 0) {
            return false;
        }
        throw null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Mutual Authentication {authenticationKeyset=");
        sb.append(HexUtils.toHex(this.keyReference));
        sb.append('}');
        String string = sb.toString();
        int i2 = h + 97;
        f = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 53 / 0;
        }
        return string;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.assaabloy.seos.access.commands.Command
    public o parseResponse(byte[] bArr) throws IOException {
        byte[] bArrE = e.e(bArr, this.authenticationKeys, this.randomIcc, this.randomIfd);
        n nVarC = n.c(this.selectionResult.encryptionAlgorithm(), this.selectionResult.hashAlgorithm(), new c(this.randomIfd, this.randomIcc, this.keyIfd, Arrays.copyOfRange(bArrE, 16, bArrE.length)));
        h = (f + 93) % 128;
        return nVarC;
    }
}
