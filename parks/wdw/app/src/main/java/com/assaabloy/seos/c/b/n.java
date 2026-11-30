package com.assaabloy.seos.c.b;

import android.graphics.Color;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes13.dex */
public final class n implements z {
    private static int c = 1;
    private static int d;

    public static class b implements ac<n> {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$d = 0;
        private static int $10;
        private static int $11;
        private static long a;
        private static char b;
        private static int c;
        private static int d;
        private static int e;

        /* JADX WARN: Code duplicated, block: B:10:0x0026  */
        /* JADX WARN: Code duplicated, block: B:8:0x0020  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002b). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$e(short r6, byte r7, byte r8) {
            /*
                int r7 = r7 * 3
                int r7 = r7 + 4
                int r8 = 121 - r8
                byte[] r0 = com.assaabloy.seos.c.b.n.b.$$c
                int r6 = r6 * 2
                int r1 = r6 + 1
                byte[] r1 = new byte[r1]
                r2 = 0
                if (r0 != 0) goto L15
                r3 = r6
                r8 = r7
                r4 = r2
                goto L2b
            L15:
                r3 = r8
                r8 = r7
                r7 = r3
                r3 = r2
            L19:
                byte r4 = (byte) r7
                r1[r3] = r4
                int r4 = r3 + 1
                if (r3 != r6) goto L26
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L26:
                r3 = r0[r8]
                r5 = r8
                r8 = r7
                r7 = r5
            L2b:
                int r7 = r7 + 1
                int r8 = r8 + r3
                r3 = r8
                r8 = r7
                r7 = r3
                r3 = r4
                goto L19
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.b.n.b.$$e(short, byte, byte):java.lang.String");
        }

        static {
            init$1();
            $10 = 0;
            $11 = 1;
            init$0();
            c = 0;
            d = 1;
            a = -7233942025922541291L;
            e = 739601799;
            b = (char) 28039;
        }

        private static n a() {
            n nVar = new n();
            d = (c + 73) % 128;
            return nVar;
        }

        private static void f(int i, String str, String str2, char c2, String str3, Object[] objArr) throws Throwable {
            char[] charArray;
            char[] charArray2;
            char c3;
            int i2 = ($10 + 91) % 128;
            $11 = i2;
            int i3 = 2;
            Object obj = null;
            if (str3 != null) {
                int i4 = i2 + 87;
                $10 = i4 % 128;
                if (i4 % 2 != 0) {
                    str3.toCharArray();
                    throw null;
                }
                charArray = str3.toCharArray();
            } else {
                charArray = str3;
            }
            char[] cArr = charArray;
            char[] charArray3 = str2 != null ? str2.toCharArray() : str2;
            if (str != null) {
                int i5 = $11 + 55;
                $10 = i5 % 128;
                if (i5 % 2 != 0) {
                    str.toCharArray();
                    throw null;
                }
                charArray2 = str.toCharArray();
            } else {
                charArray2 = str;
            }
            char[] cArr2 = charArray2;
            com.e.b.h hVar = new com.e.b.h();
            int length = cArr.length;
            char[] cArr3 = new char[length];
            int length2 = cArr2.length;
            char[] cArr4 = new char[length2];
            int i10 = 0;
            System.arraycopy(cArr, 0, cArr3, 0, length);
            System.arraycopy(cArr2, 0, cArr4, 0, length2);
            cArr3[0] = (char) (cArr3[0] ^ c2);
            cArr4[2] = (char) (cArr4[2] + ((char) i));
            int length3 = charArray3.length;
            char[] cArr5 = new char[length3];
            hVar.d = 0;
            $11 = ($10 + 123) % 128;
            while (hVar.d < length3) {
                try {
                    Object[] objArr2 = {hVar};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(362015621);
                    if (objE == null) {
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(840 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 16, (char) (59308 - (ViewConfiguration.getDoubleTapTimeout() >> 16)), -1275604324, false, "s", new Class[]{Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE).invoke(obj, objArr2)).intValue();
                    Object[] objArr3 = {hVar};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-700690952);
                    if (objE2 == null) {
                        byte b2 = (byte) i10;
                        c3 = 1;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i10, i10) + 1200, (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 18, (char) (CdmaCellLocation.convertQuartSecToDecDegrees(i10) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(i10) == 0.0d ? 0 : -1)), 1884845281, false, $$e(b2, b2, (byte) (-$$c[1])), new Class[]{Object.class});
                    } else {
                        c3 = 1;
                    }
                    int iIntValue2 = ((Integer) ((Method) objE2).invoke(obj, objArr3)).intValue();
                    int i11 = cArr3[hVar.d % 4] * 32718;
                    Object[] objArr4 = new Object[3];
                    objArr4[i3] = Integer.valueOf(cArr4[iIntValue]);
                    objArr4[c3] = Integer.valueOf(i11);
                    objArr4[i10] = hVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(2118440965);
                    Class cls = Integer.TYPE;
                    if (objE3 == null) {
                        byte b3 = (byte) i10;
                        byte b4 = b3;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(2138 - (KeyEvent.getMaxKeyCode() >> 16), 20 - (ViewConfiguration.getScrollBarSize() >> 8), (char) (ViewConfiguration.getFadingEdgeLength() >> 16), -668933860, false, $$e(b3, b4, (byte) (b4 | 9)), new Class[]{Object.class, cls, cls});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                    int i12 = cArr3[iIntValue2] * 32718;
                    char c4 = cArr4[iIntValue];
                    int i13 = i3;
                    Object[] objArr5 = new Object[i13];
                    objArr5[c3] = Integer.valueOf(c4);
                    objArr5[i10] = Integer.valueOf(i12);
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-378725242);
                    if (objE4 == null) {
                        int i14 = i10;
                        int iArgb = 2040 - Color.argb(i14, i14, i14, i14);
                        int maximumFlingVelocity = (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 20;
                        char cResolveSize = (char) View.resolveSize(i14, i14);
                        byte b5 = (byte) i14;
                        byte b10 = b5;
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(iArgb, maximumFlingVelocity, cResolveSize, 1325999519, false, $$e(b5, b10, b10), new Class[]{cls, cls});
                    }
                    obj = null;
                    cArr4[iIntValue2] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                    char c5 = hVar.e;
                    cArr3[iIntValue2] = c5;
                    int i15 = hVar.d;
                    cArr5[i15] = (char) (((((long) (c5 ^ charArray3[i15])) ^ (a ^ (-5063132714524906105L))) ^ ((long) ((int) (((long) e) ^ (-5063132714524906105L))))) ^ ((long) ((char) (((long) b) ^ (-5063132714524906105L)))));
                    hVar.d = i15 + 1;
                    length3 = length3;
                    i3 = i13;
                    i10 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            objArr[0] = new String(cArr5);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0027  */
        /* JADX WARN: Code duplicated, block: B:8:0x001f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x0030). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0027
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static void g(short r6, int r7, int r8, java.lang.Object[] r9) {
            /*
                byte[] r0 = com.assaabloy.seos.c.b.n.b.$$a
                int r8 = r8 * 4
                int r8 = 4 - r8
                int r7 = r7 * 2
                int r7 = 99 - r7
                int r6 = r6 * 2
                int r1 = 1 - r6
                byte[] r1 = new byte[r1]
                r2 = 0
                int r6 = 0 - r6
                if (r0 != 0) goto L19
                r3 = r0
                r4 = r2
                r0 = r8
                goto L30
            L19:
                r3 = r2
            L1a:
                byte r4 = (byte) r7
                r1[r3] = r4
                if (r3 != r6) goto L27
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                r9[r2] = r6
                return
            L27:
                int r3 = r3 + 1
                r4 = r0[r8]
                r5 = r0
                r0 = r8
                r8 = r4
                r4 = r3
                r3 = r5
            L30:
                int r7 = r7 + r8
                int r8 = r0 + 1
                r0 = r3
                r3 = r4
                goto L1a
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.b.n.b.g(short, int, int, java.lang.Object[]):void");
        }

        static void init$0() {
            $$a = new byte[]{127, 82, -5, 64};
            $$b = 88;
        }

        static void init$1() {
            $$c = new byte[]{94, -8, 63, 64};
            $$d = 122;
        }

        @Override // com.assaabloy.seos.c.b.ac
        public final boolean b(com.assaabloy.seos.c.d.b bVar) {
            c = (d + 3) % 128;
            if (!bVar.o() || bVar.c() != -64) {
                return false;
            }
            d = (c + 15) % 128;
            return true;
        }

        @Override // com.assaabloy.seos.c.b.ac
        public final /* synthetic */ z c(com.assaabloy.seos.c.d.b bVar, byte[] bArr) {
            c = (d + 23) % 128;
            n nVarA = a();
            int i = d + 45;
            c = i % 128;
            if (i % 2 == 0) {
                return nVarA;
            }
            throw null;
        }

        /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
            java.util.NoSuchElementException
            	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
            	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
            	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
            	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
            	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
            */
        public static java.lang.Object[] b(int r27, int r28) {
            /*
                Method dump skipped, instruction units count: 1462
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.b.n.b.b(int, int):java.lang.Object[]");
        }
    }

    @Override // com.assaabloy.seos.c.b.z
    public final com.assaabloy.seos.c.g.a a(com.assaabloy.seos.c.g gVar) {
        com.assaabloy.seos.c.g.b bVar = new com.assaabloy.seos.c.g.b();
        int i = c;
        int i2 = i & 17;
        int i3 = -(-((i ^ 17) | i2));
        d = ((i2 & i3) + (i3 | i2)) % 128;
        return bVar;
    }
}
