package com.assaabloy.seos.access.commands;

import android.graphics.Color;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.apdu.StatusWord;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.l;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes13.dex */
public class CommandResult<T> {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10;
    private static int $11;
    private static int a;
    private static short[] b;
    private static byte[] c;
    private static int d;
    private static int e;
    private static int f;
    private static int h;
    private T responseData;
    private String resultHex;
    private final Status status;
    private final StatusWord statusWord;

    public enum Status {
        SUCCESS,
        FAILED
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$e(int r7, byte r8, short r9) {
        /*
            int r8 = r8 * 2
            int r8 = r8 + 1
            int r7 = r7 + 4
            int r9 = r9 + 98
            byte[] r0 = com.assaabloy.seos.access.commands.CommandResult.$$c
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L13
            r3 = r0
            r4 = r2
            r0 = r7
            goto L2c
        L13:
            r3 = r9
            r9 = r7
            r7 = r3
            r3 = r2
        L17:
            int r4 = r3 + 1
            byte r5 = (byte) r7
            r1[r3] = r5
            int r9 = r9 + 1
            if (r4 != r8) goto L26
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L26:
            r3 = r0[r9]
            r6 = r0
            r0 = r9
            r9 = r3
            r3 = r6
        L2c:
            int r7 = r7 + r9
            r9 = r0
            r0 = r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.commands.CommandResult.$$e(int, byte, short):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        h = 0;
        f = 1;
        e = 843088881;
        a = 1280141417;
        d = 480738868;
        c = new byte[]{-30, -52, -10, 86, -51, -12, -89, -52, -125, -106, -94, -51, -89, -15, 80, -14, -122, -106, -71, -31, 76, -31, 119, -27, 70, -4, 80, -123, 118, -88, -126, -8, 116, -28, 78, 79, SeosApduFactory.INS_REMOVE, -25, 55, -48, 14, -62, SeosApduFactory.INS_PUT_DATA, 72, 37, -30, 127, 8, 15, 14, 35, 59, 62, -49, -102, -127, -127, 116, 69, -110, 120, -99, -98, 112, SeosApduFactory.INS_AUTHENTICATE, 74, -111, -77, 95, 78, -126, -99, -127, 116, 69, -62, 95, 113, -112, 74, -122, -78, 64, -100, 76, 75, -102, 73, -117, 11, 73, -99, -61, -110, -95, -95, -10, -95, -93, -84, 91, SeosApduFactory.INS_SELECT_ADF, 83, 88, -68, 84, 84, -79, -96, 80, 105, -107, 89, -87, -90, 87, -68, 102, SeosApduFactory.INS_FS_OPS, -68, 88, 30, -106, -82, -89, 84, 27, -112, -13, 66, -29, 75, 68, -24, -23, SeosApduFactory.INS_REMOVE, 114, SeosApduFactory.INS_AMR, 40, 91, 68, -24, -23, SeosApduFactory.INS_REMOVE, 114, SeosApduFactory.INS_AMR, 40, 91, 93, -2, 64, -20, -104, -82, -22, 90, SeosApduFactory.INS_GEN_ASYMMETRIC_KEY_PAIR, -112, 69, SeosApduFactory.INS_AUTHENTICATE, 7, 69, -23, 47};
    }

    public CommandResult(StatusWord statusWord) {
        this(statusWord, null);
    }

    /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
        java.util.NoSuchElementException
        	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
        	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
        	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
        	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
        	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
        */
    public static java.lang.Object[] d(int r31, int r32) {
        /*
            Method dump skipped, instruction units count: 3385
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.commands.CommandResult.d(int, int):java.lang.Object[]");
    }

    /* JADX WARN: Code duplicated, block: B:56:0x022b A[PHI: r4
  0x022b: PHI (r4v6 int) = (r4v5 int), (r4v17 int) binds: [B:55:0x0229, B:52:0x0219] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:57:0x0234 A[PHI: r4
  0x0234: PHI (r4v14 int) = (r4v5 int), (r4v17 int) binds: [B:55:0x0229, B:52:0x0219] A[DONT_GENERATE, DONT_INLINE]] */
    private static void g(int i, short s, int i2, byte b2, int i3, Object[] objArr) throws Throwable {
        boolean z;
        int i4;
        long j;
        int i5;
        int i10;
        int i11;
        int i12;
        int length;
        byte[] bArr;
        l lVar = new l();
        StringBuilder sb = new StringBuilder();
        int i13 = 2;
        try {
            int i14 = 1;
            Object[] objArr2 = {Integer.valueOf(i3), Integer.valueOf(a)};
            Object objE = e.e(1036609180);
            Class cls = Integer.TYPE;
            int i15 = -1;
            if (objE == null) {
                byte b3 = (byte) (-1);
                byte b4 = (byte) (b3 + 1);
                objE = e.a((KeyEvent.getMaxKeyCode() >> 16) + 1142, 19 - Color.blue(0), (char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) - 1), -1683136635, false, $$e(b3, b4, (byte) (b4 + 2)), new Class[]{cls, cls});
            }
            int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
            if (iIntValue == -1) {
                $10 = ($11 + 35) % 128;
                z = true;
            } else {
                z = false;
            }
            if (z) {
                byte[] bArr2 = c;
                if (bArr2 != null) {
                    int i16 = $10 + 113;
                    $11 = i16 % 128;
                    if (i16 % 2 == 0) {
                        length = bArr2.length;
                        bArr = new byte[length];
                    } else {
                        length = bArr2.length;
                        bArr = new byte[length];
                    }
                    int i17 = 0;
                    j = -4629929882874451924L;
                    while (i17 < length) {
                        int i18 = $10 + 7;
                        int i19 = i14;
                        $11 = i18 % 128;
                        if (i18 % i13 == 0) {
                            Object[] objArr3 = {Integer.valueOf(bArr2[i17])};
                            Object objE2 = e.e(-1408393621);
                            if (objE2 == null) {
                                byte b5 = (byte) i15;
                                byte b10 = (byte) (b5 + 1);
                                objE2 = e.a(1349 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), 19 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), (char) ((ViewConfiguration.getPressedStateDuration() >> 16) + 40574), 174696306, false, $$e(b5, b10, (byte) (b10 + 3)), new Class[]{cls});
                            }
                            bArr[i17] = ((Byte) ((Method) objE2).invoke(null, objArr3)).byteValue();
                            i17 /= 0;
                        } else {
                            Object[] objArr4 = {Integer.valueOf(bArr2[i17])};
                            Object objE3 = e.e(-1408393621);
                            if (objE3 == null) {
                                byte b11 = (byte) (-1);
                                byte b12 = (byte) (b11 + 1);
                                objE3 = e.a(ExpandableListView.getPackedPositionChild(0L) + 1349, 19 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), (char) (40575 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))), 174696306, false, $$e(b11, b12, (byte) (b12 + 3)), new Class[]{cls});
                            }
                            bArr[i17] = ((Byte) ((Method) objE3).invoke(null, objArr4)).byteValue();
                            i17++;
                        }
                        i14 = i19;
                        i13 = 2;
                        i15 = -1;
                    }
                    bArr2 = bArr;
                } else {
                    j = -4629929882874451924L;
                }
                i4 = i14;
                if (bArr2 != null) {
                    byte[] bArr3 = c;
                    Object[] objArr5 = new Object[2];
                    objArr5[i4] = Integer.valueOf(e);
                    objArr5[0] = Integer.valueOf(i);
                    Object objE4 = e.e(1036609180);
                    if (objE4 == null) {
                        byte b13 = (byte) (-1);
                        byte b14 = (byte) (b13 + 1);
                        objE4 = e.a(1142 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0), ExpandableListView.getPackedPositionChild(r9) + 20, (char) View.combineMeasuredStates(0, 0), -1683136635, false, $$e(b13, b14, (byte) (b14 + 2)), new Class[]{cls, cls});
                    }
                    iIntValue = (byte) (((byte) (((long) bArr3[((Integer) ((Method) objE4).invoke(null, objArr5)).intValue()]) ^ j)) + ((int) (((long) a) ^ j)));
                } else {
                    iIntValue = (short) (((short) (((long) b[i + ((int) (((long) e) ^ j))]) ^ j)) + ((int) (((long) a) ^ j)));
                }
            } else {
                i4 = 1;
                j = -4629929882874451924L;
            }
            if (iIntValue > 0) {
                int i20 = $10;
                int i21 = i20 + 59;
                $11 = i21 % 128;
                if (i21 % 2 == 0) {
                    i5 = ((i / iIntValue) * 3) >> ((int) (((long) e) + j));
                    if (z) {
                        $11 = (i20 + 103) % 128;
                        i10 = i4;
                    } else {
                        i10 = 0;
                    }
                } else {
                    i5 = ((i + iIntValue) - 2) + ((int) (((long) e) ^ j));
                    if (z) {
                        $11 = (i20 + 103) % 128;
                        i10 = i4;
                    } else {
                        i10 = 0;
                    }
                }
                lVar.c = i5 + i10;
                int i22 = d;
                Object[] objArr6 = new Object[4];
                objArr6[3] = sb;
                objArr6[2] = Integer.valueOf(i22);
                objArr6[i4] = Integer.valueOf(i2);
                objArr6[0] = lVar;
                Object objE5 = e.e(-1850415226);
                if (objE5 == null) {
                    byte b15 = (byte) (-1);
                    byte b16 = (byte) (b15 + 1);
                    objE5 = e.a(2206 - AndroidCharacter.getMirror('0'), (KeyEvent.getMaxKeyCode() >> 16) + 20, (char) (9700 - View.getDefaultSize(0, 0)), 936435359, false, $$e(b15, b16, b16), new Class[]{Object.class, cls, cls, Object.class});
                }
                ((StringBuilder) ((Method) objE5).invoke(null, objArr6)).append(lVar.b);
                lVar.a = lVar.b;
                byte[] bArr4 = c;
                if (bArr4 != null) {
                    int length2 = bArr4.length;
                    byte[] bArr5 = new byte[length2];
                    for (int i23 = 0; i23 < length2; i23++) {
                        bArr5[i23] = (byte) (((long) bArr4[i23]) ^ j);
                    }
                    bArr4 = bArr5;
                }
                if (bArr4 != null) {
                    i11 = i4;
                    i12 = i11;
                } else {
                    i11 = i4;
                    i12 = 0;
                }
                while (true) {
                    lVar.e = i11;
                    if (lVar.e >= iIntValue) {
                        break;
                    }
                    if (i12 != 0) {
                        byte[] bArr6 = c;
                        int i24 = lVar.c;
                        lVar.c = i24 - 1;
                        lVar.b = (char) (lVar.a + (((byte) (((byte) (((long) bArr6[i24]) ^ j)) + s)) ^ b2));
                    } else {
                        short[] sArr = b;
                        int i25 = lVar.c;
                        lVar.c = i25 - 1;
                        lVar.b = (char) (lVar.a + (((short) (((short) (((long) sArr[i25]) ^ j)) + s)) ^ b2));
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

    private static void i(short s, short s2, byte b2, Object[] objArr) {
        int i = s * 4;
        byte[] bArr = $$a;
        int i2 = (b2 * 3) + 99;
        int i3 = (s2 * 4) + 4;
        byte[] bArr2 = new byte[i + 1];
        int i4 = -1;
        if (bArr == null) {
            i3++;
            i2 = i + i3;
        }
        while (true) {
            i4++;
            bArr2[i4] = (byte) i2;
            if (i4 == i) {
                objArr[0] = new String(bArr2, 0);
                return;
            } else {
                byte b3 = bArr[i3];
                i3++;
                i2 += b3;
            }
        }
    }

    static void init$0() {
        $$a = new byte[]{99, SeosApduFactory.INS_GEN_ASYMMETRIC_KEY_PAIR, -46, -111};
        $$b = 202;
    }

    static void init$1() {
        $$c = new byte[]{87, 33, 40, SeosApduFactory.INS_CORE_ADMINISTRATION};
        $$d = 233;
    }

    private static Status statusFromStatusWord(StatusWord statusWord) {
        if (StatusWord.NO_ERROR.equals(statusWord)) {
            int i = f + 117;
            h = i % 128;
            if (i % 2 == 0) {
                return Status.SUCCESS;
            }
            Status status = Status.SUCCESS;
            throw null;
        }
        Status status2 = Status.FAILED;
        int i2 = f + 59;
        h = i2 % 128;
        if (i2 % 2 == 0) {
            return status2;
        }
        throw null;
    }

    public boolean hasResponseData() {
        int i = h;
        int i2 = i + 5;
        f = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (this.responseData != null) {
            return true;
        }
        f = (i + 17) % 128;
        return false;
    }

    public T responseData() {
        int i = (h + 69) % 128;
        f = i;
        T t = this.responseData;
        h = (i + 85) % 128;
        return t;
    }

    public Status status() {
        int i = h;
        int i2 = i + 11;
        f = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        Status status = this.status;
        int i3 = i + 7;
        f = i3 % 128;
        if (i3 % 2 != 0) {
            return status;
        }
        throw null;
    }

    public StatusWord statusWord() {
        int i = (h + 33) % 128;
        f = i;
        StatusWord statusWord = this.statusWord;
        h = (i + 63) % 128;
        return statusWord;
    }

    public String toHex() {
        int i = (f + 121) % 128;
        h = i;
        String str = this.resultHex;
        f = (i + 77) % 128;
        return str;
    }

    public CommandResult(StatusWord statusWord, T t) {
        this.statusWord = statusWord;
        this.status = statusFromStatusWord(statusWord);
        this.responseData = t;
    }

    public CommandResult(StatusWord statusWord, T t, String str) {
        this(statusWord, t);
        this.resultHex = str;
    }
}
