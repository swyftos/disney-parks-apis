package com.assaabloy.seos.access.domain;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.internal.util.BitOperation;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.k;
import java.lang.reflect.Method;
import java.util.Arrays;

/* JADX INFO: loaded from: classes13.dex */
public class PrivacyKeysetFlags extends KeysetFlags {
    private static final byte[] $$d = null;
    private static final int $$e = 0;
    private static final byte[] $$h = null;
    private static final int $$i = 0;
    private static int $10 = 0;
    private static int $11 = 0;
    private static final int PRIVACY_ENABLED_BIT = 7;
    private static char a;
    private static char b;
    private static int c;
    private static char d;
    private static char e;
    private static int f;

    public static class Builder extends KeysetFlags.Builder<Builder> {
        private boolean privacyEnabled = true;

        public PrivacyKeysetFlags build() {
            return new PrivacyKeysetFlags(new byte[]{BitOperation.asByte(BitOperation.setBit(commonFlags(KeysetFlags.KeyType.PRIVACY_KEY), 7, this.privacyEnabled))});
        }

        public Builder withPrivacyDisabled() {
            this.privacyEnabled = false;
            return this;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0027  */
    /* JADX WARN: Code duplicated, block: B:8:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x002b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0027
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$j(short r5, byte r6, short r7) {
        /*
            byte[] r0 = com.assaabloy.seos.access.domain.PrivacyKeysetFlags.$$h
            int r6 = r6 * 3
            int r6 = 3 - r6
            int r7 = r7 * 2
            int r1 = 1 - r7
            int r5 = r5 * 2
            int r5 = r5 + 114
            byte[] r1 = new byte[r1]
            r2 = 0
            int r7 = 0 - r7
            if (r0 != 0) goto L19
            r4 = r5
            r5 = r7
            r3 = r2
            goto L2b
        L19:
            r3 = r2
        L1a:
            int r6 = r6 + 1
            byte r4 = (byte) r5
            r1[r3] = r4
            if (r3 != r7) goto L27
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L27:
            int r3 = r3 + 1
            r4 = r0[r6]
        L2b:
            int r5 = r5 + r4
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.domain.PrivacyKeysetFlags.$$j(short, byte, short):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        c = 0;
        f = 1;
        a = (char) 62144;
        d = (char) 21168;
        b = (char) 51041;
        e = (char) 28297;
    }

    PrivacyKeysetFlags(byte[] bArr) {
        super(bArr);
    }

    /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
        java.util.NoSuchElementException
        	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
        	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
        	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
        	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
        	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
        */
    public static java.lang.Object[] b(android.content.Context r35, int r36, int r37, int r38) {
        /*
            Method dump skipped, instruction units count: 2172
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.domain.PrivacyKeysetFlags.b(android.content.Context, int, int, int):java.lang.Object[]");
    }

    public static PrivacyKeysetFlags fromKeysetData(byte[] bArr) {
        PrivacyKeysetFlags privacyKeysetFlags = new PrivacyKeysetFlags(Arrays.copyOf(bArr, 1));
        int i = f + 113;
        c = i % 128;
        if (i % 2 != 0) {
            int i2 = 49 / 0;
        }
        return privacyKeysetFlags;
    }

    static void init$0() {
        $$d = new byte[]{44, -27, 107, SeosApduFactory.INS_CORE_ADMINISTRATION};
        $$e = 138;
    }

    static void init$1() {
        $$h = new byte[]{53, -94, -48, SeosApduFactory.INS_CORE_ADMINISTRATION};
        $$i = 87;
    }

    private static void j(String str, int i, Object[] objArr) throws Throwable {
        char[] charArray;
        char c2 = 1;
        int i2 = ($10 + 1) % 128;
        $11 = i2;
        if (str != null) {
            $10 = (i2 + 53) % 128;
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        k kVar = new k();
        char[] cArr2 = new char[cArr.length];
        int i3 = 0;
        kVar.c = 0;
        int i4 = 2;
        char[] cArr3 = new char[2];
        while (true) {
            int i5 = kVar.c;
            if (i5 >= cArr.length) {
                objArr[0] = new String(cArr2, 0, i);
                return;
            }
            $10 = ($11 + 47) % 128;
            cArr3[i3] = cArr[i5];
            cArr3[c2] = cArr[i5 + 1];
            int i10 = 58224;
            int i11 = i3;
            while (i11 < 16) {
                char c3 = cArr3[c2];
                char c4 = cArr3[i3];
                char c5 = c2;
                int i12 = (c4 + i10) ^ ((c4 << 4) + ((char) (((long) b) ^ (-6802317001536085062L))));
                int i13 = c4 >>> 5;
                try {
                    Object[] objArr2 = new Object[4];
                    objArr2[3] = Integer.valueOf(e);
                    objArr2[i4] = Integer.valueOf(i13);
                    objArr2[c5] = Integer.valueOf(i12);
                    objArr2[i3] = Integer.valueOf(c3);
                    Object objE = e.e(477003056);
                    Class cls = Integer.TYPE;
                    if (objE == null) {
                        byte b2 = (byte) i3;
                        byte b3 = b2;
                        objE = e.a(2001 - KeyEvent.getDeadChar(i3, i3), Color.green(i3) + 19, (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 36922), -1173732311, false, $$j(b2, b3, b3), new Class[]{cls, cls, cls, cls});
                    }
                    char cCharValue = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    cArr3[c5] = cCharValue;
                    char c10 = cArr3[i3];
                    int i14 = (cCharValue + i10) ^ ((cCharValue << 4) + ((char) (((long) a) ^ (-6802317001536085062L))));
                    int i15 = cCharValue >>> 5;
                    Object[] objArr3 = new Object[4];
                    objArr3[3] = Integer.valueOf(d);
                    objArr3[i4] = Integer.valueOf(i15);
                    objArr3[c5] = Integer.valueOf(i14);
                    objArr3[i3] = Integer.valueOf(c10);
                    Object objE2 = e.e(477003056);
                    if (objE2 == null) {
                        byte b4 = (byte) i3;
                        byte b5 = b4;
                        objE2 = e.a((ViewConfiguration.getDoubleTapTimeout() >> 16) + 2001, 19 - View.MeasureSpec.getSize(i3), (char) (36920 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0')), -1173732311, false, $$j(b4, b5, b5), new Class[]{cls, cls, cls, cls});
                    }
                    cArr3[0] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                    i10 -= 40503;
                    i11++;
                    c2 = c5;
                    i4 = i4;
                    i3 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            char c11 = c2;
            int i16 = i4;
            int i17 = kVar.c;
            cArr2[i17] = cArr3[0];
            cArr2[i17 + 1] = cArr3[c11];
            Object[] objArr4 = new Object[i16];
            objArr4[c11] = kVar;
            objArr4[0] = kVar;
            Object objE3 = e.e(-295223994);
            if (objE3 == null) {
                objE3 = e.a(View.getDefaultSize(0, 0) + 873, (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 15, (char) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 52121), 1208157279, false, "t", new Class[]{Object.class, Object.class});
            }
            ((Method) objE3).invoke(null, objArr4);
            i4 = i16;
            c2 = c11;
            i3 = 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x0027). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void k(int r5, byte r6, byte r7, java.lang.Object[] r8) {
        /*
            int r7 = r7 * 3
            int r7 = r7 + 1
            int r6 = r6 * 2
            int r6 = 4 - r6
            byte[] r0 = com.assaabloy.seos.access.domain.PrivacyKeysetFlags.$$d
            int r5 = r5 + 98
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L15
            r4 = r5
            r5 = r7
            r3 = r2
            goto L27
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r5
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r7) goto L25
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            r8[r2] = r5
            return
        L25:
            r4 = r0[r6]
        L27:
            int r5 = r5 + r4
            int r6 = r6 + 1
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.domain.PrivacyKeysetFlags.k(int, byte, byte, java.lang.Object[]):void");
    }

    public boolean isPrivacyEnabled() {
        byte b2;
        int i;
        int i2 = c + 13;
        f = i2 % 128;
        int i3 = i2 % 2;
        byte[] bArr = this.flags;
        if (i3 == 0) {
            b2 = bArr[1];
            i = 41;
        } else {
            b2 = bArr[0];
            i = 7;
        }
        boolean zIsBitSet = BitOperation.isBitSet(b2, i);
        int i4 = f + 105;
        c = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 43 / 0;
        }
        return zIsBitSet;
    }
}
