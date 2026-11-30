package com.assaabloy.mobilekeys.api.internal.r;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.os.Process;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.MobileKeysCallback;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class m extends e {
    private static final byte[] $$d = null;
    private static final int $$e = 0;
    private static int $10;
    private static int $11;
    private static int a;
    private static int b;
    private static boolean c;
    private static boolean d;
    private static char[] e;
    private static int f;
    private static short[] g;
    private static int h;
    private static byte[] i;
    private static int j;
    private static int o;

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$k(byte r7, int r8, short r9) {
        /*
            int r8 = 103 - r8
            int r7 = r7 * 3
            int r7 = 3 - r7
            int r9 = r9 * 3
            int r9 = r9 + 1
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.r.m.$$d
            byte[] r1 = new byte[r9]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r8
            r5 = r2
            r8 = r7
            goto L2a
        L15:
            r3 = r2
        L16:
            int r7 = r7 + 1
            byte r4 = (byte) r8
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r9) goto L25
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L25:
            r3 = r0[r7]
            r6 = r8
            r8 = r7
            r7 = r6
        L2a:
            int r7 = r7 + r3
            r3 = r8
            r8 = r7
            r7 = r3
            r3 = r5
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.r.m.$$k(byte, int, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        h = 0;
        o = 1;
        e = new char[]{10530, 10555, 10542, 10540, 10726, 10537, 10559, 10553, 10543, 10538, 10531, 10536, 10515, 10556, 10735, 10724, 10700, 10692, 10534, 10532, 10528, 10713, 10711, 10703, 10697, 10720, 10693, 10715, 10552, 10533, 10694, 10740, 10712, 10554, 10557, 10529, 10695, 10535, 10691, 10558, 10707, 10718, 10714};
        b = 359803284;
        c = true;
        d = true;
        a = 974941069;
        f = 1280141331;
        j = -1103815858;
        i = new byte[]{-46, 52, -42, 59, -28, -41, -42, -47, 34, -38, 1, 40, -62, 15, -23, -34, 63, -47, 13, 8, -112, -41, -42, -47, 34, -38, 1, 40, -61, 39, -48, 63, -35, 42, -45, 0, 57, -106, 42, 37, -35, 42, -45, 32, 25, SeosApduFactory.INS_FS_OPS, -41, -42, -47, 34, -38, 33, -44, 32, 63, -59, -46, 42, -38, 36, 46, 61, -16, 35, -46, 37, -44, 9, -56, -46, 42, -38, 36, 46, 61, -16, 35, -46, 44, 44, 44, 44};
    }

    public m(String str, String str2, com.assaabloy.mobilekeys.api.internal.b.a aVar, com.assaabloy.mobilekeys.api.internal.f.c cVar, com.assaabloy.mobilekeys.api.internal.l.e.a aVar2, MobileKeysCallback mobileKeysCallback, com.assaabloy.mobilekeys.api.internal.statistics.h hVar) {
        super(str, str2, aVar, cVar, aVar2, mobileKeysCallback, hVar);
    }

    static void init$0() {
        $$d = new byte[]{70, -45, 102, 25};
        $$e = 9;
    }

    private static void n(int[] iArr, int i2, String str, String str2, Object[] objArr) throws Throwable {
        char[] charArray;
        int length;
        char[] cArr;
        int i3;
        String str3 = str2;
        Object bytes = str3;
        if (str3 != null) {
            int i4 = $11 + 39;
            $10 = i4 % 128;
            if (i4 % 2 != 0) {
                str3.getBytes("ISO-8859-1");
                throw null;
            }
            bytes = str3.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        if (str != null) {
            $11 = ($10 + 19) % 128;
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr2 = charArray;
        com.e.b.i iVar = new com.e.b.i();
        char[] cArr3 = e;
        Class cls = Integer.TYPE;
        if (cArr3 != null) {
            int i5 = $11 + 85;
            $10 = i5 % 128;
            if (i5 % 2 != 0) {
                length = cArr3.length;
                cArr = new char[length];
                i3 = 1;
            } else {
                length = cArr3.length;
                cArr = new char[length];
                i3 = 0;
            }
            while (i3 < length) {
                int i10 = $11 + 91;
                $10 = i10 % 128;
                if (i10 % 2 != 0) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(cArr3[i3])};
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1324525669);
                        if (objE == null) {
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(((byte) KeyEvent.getModifierMetaStateMask()) + 283, 46 - KeyEvent.normalizeMetaState(0), (char) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 1), 392785538, false, "i", new Class[]{cls});
                        }
                        cArr[i3] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                        i3--;
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                } else {
                    Object[] objArr3 = {Integer.valueOf(cArr3[i3])};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1324525669);
                    if (objE2 == null) {
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 282, KeyEvent.keyCodeFromString("") + 46, (char) Color.green(0), 392785538, false, "i", new Class[]{cls});
                    }
                    cArr[i3] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                    i3++;
                }
            }
            cArr3 = cArr;
        }
        Object[] objArr4 = {Integer.valueOf(b)};
        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1931699853);
        if (objE3 == null) {
            byte b2 = (byte) 0;
            byte b3 = b2;
            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.indexOf("", "", 0) + 1678, MotionEvent.axisFromString("") + 21, (char) (8383 - ImageFormat.getBitsPerPixel(0)), 716742762, false, $$k(b2, b3, b3), new Class[]{cls});
        }
        int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
        if (d) {
            int length2 = bArr.length;
            iVar.d = length2;
            char[] cArr4 = new char[length2];
            iVar.a = 0;
            while (true) {
                int i11 = iVar.a;
                int i12 = iVar.d;
                if (i11 >= i12) {
                    objArr[0] = new String(cArr4);
                    return;
                }
                cArr4[i11] = (char) (cArr3[bArr[(i12 - 1) - i11] + i2] - iIntValue);
                Object[] objArr5 = {iVar, iVar};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                if (objE4 == null) {
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.lastIndexOf("", '0', 0) + 237, (-16777170) - Color.rgb(0, 0, 0), (char) (Color.alpha(0) + 41137), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
            }
        } else if (c) {
            int i13 = $10 + 125;
            $11 = i13 % 128;
            int i14 = i13 % 2;
            int length3 = cArr2.length;
            iVar.d = length3;
            char[] cArr5 = new char[length3];
            iVar.a = 0;
            while (true) {
                int i15 = iVar.a;
                int i16 = iVar.d;
                if (i15 >= i16) {
                    objArr[0] = new String(cArr5);
                    return;
                }
                cArr5[i15] = (char) (cArr3[cArr2[(i16 - 1) - i15] - i2] - iIntValue);
                Object[] objArr6 = {iVar, iVar};
                Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                if (objE5 == null) {
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(236 - ((Process.getThreadPriority(0) + 20) >> 6), 46 - (ViewConfiguration.getLongPressTimeout() >> 16), (char) (TextUtils.indexOf("", "", 0) + 41137), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                }
                ((Method) objE5).invoke(null, objArr6);
            }
        } else {
            int length4 = iArr.length;
            iVar.d = length4;
            char[] cArr6 = new char[length4];
            iVar.a = 0;
            while (true) {
                int i17 = iVar.a;
                int i18 = iVar.d;
                if (i17 >= i18) {
                    objArr[0] = new String(cArr6);
                    return;
                } else {
                    $10 = ($11 + 81) % 128;
                    cArr6[i17] = (char) (cArr3[iArr[(i18 - 1) - i17] - i2] - iIntValue);
                    iVar.a = i17 + 1;
                }
            }
        }
    }

    /* JADX WARN: Failed to calculate best type for var: r16v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r16v0 ??, new type: char
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r16v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r16v0 ??, new type: char
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r16v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r16v1 ??, new type: char
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r16v0 ??, new type: char
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    private static void p(byte r29, int r30, int r31, short r32, int r33, java.lang.Object[] r34) {
        /*
            Method dump skipped, instruction units count: 662
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.r.m.p(byte, int, int, short, int, java.lang.Object[]):void");
    }

    @Override // com.assaabloy.mobilekeys.api.internal.r.e, com.assaabloy.mobilekeys.api.internal.r.d
    protected final com.assaabloy.mobilekeys.api.internal.f.a d(com.assaabloy.mobilekeys.api.internal.f.c cVar) throws com.assaabloy.mobilekeys.api.internal.f.f {
        int i2 = h + 25;
        o = i2 % 128;
        if (i2 % 2 != 0) {
            return cVar.e(o.e(a(), e()), null, com.assaabloy.mobilekeys.api.internal.f.c.e.e, h());
        }
        cVar.e(o.e(a(), e()), null, com.assaabloy.mobilekeys.api.internal.f.c.e.e, h());
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v10, types: [short] */
    /* JADX WARN: Type inference failed for: r17v13, types: [int] */
    /* JADX WARN: Type inference failed for: r17v15, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r17v16 */
    /* JADX WARN: Type inference failed for: r17v19, types: [int] */
    /* JADX WARN: Type inference failed for: r17v20 */
    /* JADX WARN: Type inference failed for: r17v21 */
    /* JADX WARN: Type inference failed for: r17v3, types: [short] */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r6v59 */
    /* JADX WARN: Type inference failed for: r7v10, types: [int] */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
        java.util.NoSuchElementException
        	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
        	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
        	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
        	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
        	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
        */
    public static java.lang.Object[] d(android.content.Context r24, int r25, int r26) {
        /*
            Method dump skipped, instruction units count: 1300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.r.m.d(android.content.Context, int, int):java.lang.Object[]");
    }
}
