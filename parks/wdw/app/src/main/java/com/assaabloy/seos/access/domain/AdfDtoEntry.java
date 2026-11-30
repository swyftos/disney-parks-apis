package com.assaabloy.seos.access.domain;

import android.graphics.Color;
import android.os.Process;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.internal.util.HexUtils;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.l;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
public class AdfDtoEntry {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10;
    private static int $11;
    private static int a;
    private static byte[] b;
    private static int c;
    private static short[] d;
    private static int e;
    private static int g;
    private static int h;
    private List<AdfKeysetProtectedKey> keys;
    private int tag;
    private Type type;
    private String value;

    public enum Type {
        DATA,
        KEYSET
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x002e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0022
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$e(byte r6, int r7, short r8) {
        /*
            int r7 = r7 * 4
            int r7 = 3 - r7
            byte[] r0 = com.assaabloy.seos.access.domain.AdfDtoEntry.$$c
            int r6 = r6 * 2
            int r1 = r6 + 1
            int r8 = 101 - r8
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L16
            r8 = r7
            r3 = r0
            r4 = r2
            r0 = r6
            goto L2e
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r8
            r1[r3] = r4
            if (r3 != r6) goto L22
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L22:
            int r7 = r7 + 1
            int r3 = r3 + 1
            r4 = r0[r7]
            r5 = r8
            r8 = r7
            r7 = r4
            r4 = r3
            r3 = r0
            r0 = r5
        L2e:
            int r7 = r7 + r0
            r0 = r8
            r8 = r7
            r7 = r0
            r0 = r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.domain.AdfDtoEntry.$$e(byte, int, short):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        h = 0;
        g = 1;
        a = -1278276140;
        c = 1280141410;
        e = 1369305965;
        b = new byte[]{-45, -35, 61, -46, SeosApduFactory.INS_PUT_DATA, 44, -45, 0, -3, 33, -46, 44, -34, 63, -47, 13, -3, 38, 33, -46, 44, -34, 63, -47, 13, -2, 47, 5, -13, -43, 41, -39, 39, 36, -58, -34, 63, -47, 13, 58, -105, 40, 109, SeosApduFactory.INS_FS_OPS, -41, -42, -47, 34, -38, 33, 33, 46, 46, -61, -46, 57, -57, 42, 37, -33, 44, -47, 62, 24, -28, -43, 41, 42, 46, -61, -46, 105, -28, -34, 63, -47, 45, 25, -17, 43, SeosApduFactory.INS_PUT_DATA, -48, 33, -42, 16, -112, -42, 42, 104, 45, 45, -45, -43, 38, 45, -33, 37, 42, -42, 46, 46, -61, -46, 34, 27, -17, 43, SeosApduFactory.INS_PUT_DATA, -48, 33, -42, 16, -112, -42, 42, 104, -32, -40, -47, 46, 109, -45, 60, -44, -43, 41, 42, 46, -61, -46, 105, -28, -43, 41, 42, 46, -61, -46, 105, -28, -34, 63, -47, 45, 25, -17, 43, SeosApduFactory.INS_PUT_DATA, -48, 33, -42, 16, -112, -42, 42, 104, 44, 44, 44, 44, 44, 44, 44, 44};
    }

    private AdfDtoEntry() {
    }

    public static AdfDtoEntry akeKeyset(SeosTag seosTag, byte[] bArr, AdfKeysetProtectedKey adfKeysetProtectedKey) {
        AdfDtoEntry adfDtoEntry = new AdfDtoEntry(Type.KEYSET, seosTag, bArr, Collections.singletonList(adfKeysetProtectedKey));
        int i = h + 73;
        g = i % 128;
        if (i % 2 == 0) {
            int i2 = 6 / 0;
        }
        return adfDtoEntry;
    }

    /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
        java.util.NoSuchElementException
        	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
        	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
        	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
        	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
        	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
        */
    public static java.lang.Object[] d(int r40, int r41) {
        /*
            Method dump skipped, instruction units count: 3289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.domain.AdfDtoEntry.d(int, int):java.lang.Object[]");
    }

    public static AdfDtoEntry data(SeosTag seosTag, byte[] bArr) {
        AdfDtoEntry adfDtoEntry = new AdfDtoEntry(Type.DATA, seosTag, bArr, Collections.EMPTY_LIST);
        h = (g + 13) % 128;
        return adfDtoEntry;
    }

    private static void f(int i, short s, int i2, byte b2, int i3, Object[] objArr) throws Throwable {
        int i4;
        int i5;
        long j;
        long j2;
        int i10;
        int i11;
        int i12;
        int i13;
        l lVar = new l();
        StringBuilder sb = new StringBuilder();
        try {
            int i14 = 1;
            Object[] objArr2 = {Integer.valueOf(i3), Integer.valueOf(c)};
            int i15 = 0;
            Object objE = e.e(1036609180);
            Class cls = Integer.TYPE;
            if (objE == null) {
                byte b3 = (byte) 0;
                byte b4 = b3;
                objE = e.a(1142 - Color.green(0), TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 20, (char) (ViewConfiguration.getTapTimeout() >> 16), -1683136635, false, $$e(b3, b4, (byte) (b4 + 1)), new Class[]{cls, cls});
            }
            int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
            if (iIntValue == -1) {
                $11 = ($10 + 7) % 128;
                i4 = 1;
            } else {
                i4 = 0;
            }
            if (i4 != 0) {
                byte[] bArr = b;
                if (bArr != null) {
                    j = 0;
                    int length = bArr.length;
                    byte[] bArr2 = new byte[length];
                    int i16 = 0;
                    j2 = -4629929882874451924L;
                    while (i16 < length) {
                        $11 = ($10 + 21) % 128;
                        Object[] objArr3 = {Integer.valueOf(bArr[i16])};
                        Object objE2 = e.e(-1408393621);
                        if (objE2 == null) {
                            byte b5 = (byte) i15;
                            byte b10 = b5;
                            objE2 = e.a((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 1347, View.combineMeasuredStates(i15, i15) + 19, (char) ((ViewConfiguration.getScrollBarSize() >> 8) + 40574), 174696306, false, $$e(b5, b10, b10), new Class[]{cls});
                        }
                        bArr2[i16] = ((Byte) ((Method) objE2).invoke(null, objArr3)).byteValue();
                        i16++;
                        i14 = i14;
                        i15 = i15;
                    }
                    i5 = i14;
                    i13 = i15;
                    $11 = ($10 + 75) % 128;
                    bArr = bArr2;
                } else {
                    i5 = 1;
                    i13 = 0;
                    j = 0;
                    j2 = -4629929882874451924L;
                }
                if (bArr != null) {
                    byte[] bArr3 = b;
                    Object[] objArr4 = new Object[2];
                    objArr4[i5] = Integer.valueOf(a);
                    objArr4[i13] = Integer.valueOf(i);
                    Object objE3 = e.e(1036609180);
                    if (objE3 == null) {
                        int iKeyCodeFromString = KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 1142;
                        int scrollBarSize = 19 - (ViewConfiguration.getScrollBarSize() >> 8);
                        int i17 = i13;
                        char cCombineMeasuredStates = (char) View.combineMeasuredStates(i17, i17);
                        byte b11 = (byte) i17;
                        byte b12 = b11;
                        objE3 = e.a(iKeyCodeFromString, scrollBarSize, cCombineMeasuredStates, -1683136635, false, $$e(b11, b12, (byte) (b12 + 1)), new Class[]{cls, cls});
                    }
                    iIntValue = (byte) (((byte) (((long) bArr3[((Integer) ((Method) objE3).invoke(null, objArr4)).intValue()]) ^ j2)) + ((int) (((long) c) ^ j2)));
                } else {
                    iIntValue = (short) (((short) (((long) d[i + ((int) (((long) a) ^ j2))]) ^ j2)) + ((int) (((long) c) ^ j2)));
                }
            } else {
                i5 = 1;
                j = 0;
                j2 = -4629929882874451924L;
            }
            if (iIntValue > 0) {
                lVar.c = ((i + iIntValue) - 2) + ((int) (((long) a) ^ j2)) + i4;
                int i18 = e;
                Object[] objArr5 = new Object[4];
                objArr5[3] = sb;
                objArr5[2] = Integer.valueOf(i18);
                objArr5[i5] = Integer.valueOf(i2);
                objArr5[0] = lVar;
                Object objE4 = e.e(-1850415226);
                if (objE4 == null) {
                    byte b13 = (byte) 0;
                    byte b14 = b13;
                    objE4 = e.a((ViewConfiguration.getGlobalActionKeyTimeout() > j ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == j ? 0 : -1)) + 2157, TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 21, (char) (Color.alpha(0) + 9700), 936435359, false, $$e(b13, b14, (byte) (b14 + 3)), new Class[]{Object.class, cls, cls, Object.class});
                }
                ((StringBuilder) ((Method) objE4).invoke(null, objArr5)).append(lVar.b);
                lVar.a = lVar.b;
                byte[] bArr4 = b;
                if (bArr4 != null) {
                    int length2 = bArr4.length;
                    byte[] bArr5 = new byte[length2];
                    for (int i19 = 0; i19 < length2; i19++) {
                        bArr5[i19] = (byte) (((long) bArr4[i19]) ^ j2);
                    }
                    bArr4 = bArr5;
                }
                if (bArr4 != null) {
                    $11 = ($10 + 21) % 128;
                    i11 = i5;
                    i10 = i11;
                } else {
                    i10 = i5;
                    i11 = 0;
                }
                while (true) {
                    lVar.e = i10;
                    if (lVar.e >= iIntValue) {
                        break;
                    }
                    if (i11 != 0) {
                        int i20 = $11 + 23;
                        $10 = i20 % 128;
                        if (i20 % 2 != 0) {
                            byte[] bArr6 = b;
                            int i21 = lVar.c;
                            lVar.c = 0;
                            i12 = lVar.a * (((byte) (((byte) (((long) bArr6[i21]) * j2)) >> s)) ^ b2);
                        } else {
                            byte[] bArr7 = b;
                            int i22 = lVar.c;
                            lVar.c = i22 - 1;
                            i12 = lVar.a + (((byte) (((byte) (((long) bArr7[i22]) ^ j2)) + s)) ^ b2);
                        }
                        lVar.b = (char) i12;
                    } else {
                        short[] sArr = d;
                        int i23 = lVar.c;
                        lVar.c = i23 - 1;
                        lVar.b = (char) (lVar.a + (((short) (((short) (((long) sArr[i23]) ^ j2)) + s)) ^ b2));
                    }
                    sb.append(lVar.b);
                    lVar.a = lVar.b;
                    i10 = lVar.e + 1;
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

    /* JADX WARN: Code duplicated, block: B:10:0x0029  */
    /* JADX WARN: Code duplicated, block: B:8:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0029 -> B:11:0x002f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0029
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void i(int r6, byte r7, byte r8, java.lang.Object[] r9) {
        /*
            int r8 = r8 * 4
            int r0 = 1 - r8
            int r6 = r6 * 2
            int r6 = r6 + 99
            byte[] r1 = com.assaabloy.seos.access.domain.AdfDtoEntry.$$a
            int r7 = r7 + 4
            byte[] r0 = new byte[r0]
            r2 = 0
            int r8 = 0 - r8
            if (r1 != 0) goto L17
            r3 = r1
            r4 = r2
            r1 = r7
            goto L2f
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r6
            r0[r3] = r4
            int r7 = r7 + 1
            int r4 = r3 + 1
            if (r3 != r8) goto L29
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            r9[r2] = r6
            return
        L29:
            r3 = r1[r7]
            r5 = r1
            r1 = r7
            r7 = r3
            r3 = r5
        L2f:
            int r7 = -r7
            int r6 = r6 + r7
            r7 = r1
            r1 = r3
            r3 = r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.domain.AdfDtoEntry.i(int, byte, byte, java.lang.Object[]):void");
    }

    static void init$0() {
        $$a = new byte[]{57, -58, 124, 45};
        $$b = 93;
    }

    static void init$1() {
        $$c = new byte[]{29, -127, -46, 6};
        $$d = 38;
    }

    public static AdfDtoEntry keyset(SeosTag seosTag, byte[] bArr, List<AdfKeysetProtectedKey> list) {
        AdfDtoEntry adfDtoEntry = new AdfDtoEntry(Type.KEYSET, seosTag, bArr, list);
        h = (g + 19) % 128;
        return adfDtoEntry;
    }

    public List<AdfKeysetProtectedKey> getKeys() {
        int i = g + 121;
        int i2 = i % 128;
        h = i2;
        if (i % 2 != 0) {
            throw null;
        }
        List<AdfKeysetProtectedKey> list = this.keys;
        g = (i2 + 45) % 128;
        return list;
    }

    public int getTag() {
        int i = (h + 97) % 128;
        g = i;
        int i2 = this.tag;
        h = (i + 87) % 128;
        return i2;
    }

    public Type getType() {
        int i = g + 121;
        int i2 = i % 128;
        h = i2;
        int i3 = i % 2;
        Type type = this.type;
        if (i3 != 0) {
            int i4 = 1 / 0;
        }
        g = (i2 + 43) % 128;
        return type;
    }

    public byte[] getValue() {
        g = (h + 41) % 128;
        byte[] bytes = HexUtils.toBytes(this.value);
        g = (h + 49) % 128;
        return bytes;
    }

    public SeosTag seosTag() {
        SeosTag seosTag = new SeosTag(this.tag);
        g = (h + 85) % 128;
        return seosTag;
    }

    public void setKeys(List<AdfKeysetProtectedKey> list) {
        int i = h + 125;
        int i2 = i % 128;
        g = i2;
        if (i % 2 == 0) {
            this.keys = list;
            int i3 = 51 / 0;
        } else {
            this.keys = list;
        }
        int i4 = i2 + 63;
        h = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public void setTag(int i) {
        int i2 = h;
        int i3 = i2 + 5;
        g = i3 % 128;
        if (i3 % 2 == 0) {
            this.tag = i;
            throw null;
        }
        this.tag = i;
        int i4 = i2 + 113;
        g = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public void setType(Type type) {
        int i = g + 35;
        h = i % 128;
        if (i % 2 == 0) {
            this.type = type;
        } else {
            this.type = type;
            throw null;
        }
    }

    public void setValue(byte[] bArr) {
        int i = g + 107;
        h = i % 128;
        if (i % 2 == 0) {
            this.value = HexUtils.toHex(bArr);
        } else {
            this.value = HexUtils.toHex(bArr);
            throw null;
        }
    }

    private AdfDtoEntry(Type type, SeosTag seosTag, byte[] bArr, List<AdfKeysetProtectedKey> list) {
        this.type = type;
        this.tag = seosTag.tag();
        this.value = HexUtils.toHex(bArr);
        this.keys = list;
    }
}
