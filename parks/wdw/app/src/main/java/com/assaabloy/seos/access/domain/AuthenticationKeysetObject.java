package com.assaabloy.seos.access.domain;

import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.os.Process;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.seos.access.crypto.EncryptionAlgorithm;
import com.assaabloy.seos.access.crypto.SymmetricKey;
import com.assaabloy.seos.access.crypto.SymmetricKeyPair;
import com.assaabloy.seos.access.internal.util.DataValidator;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.h;
import com.e.b.i;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
public final class AuthenticationKeysetObject extends SymmetricKeysetObject<AuthenticationKeysetFlags> {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static char[] a;
    private static int b;
    private static long c;
    private static boolean d;
    private static boolean e;
    private static int f;
    private static char g;
    private static int i;
    private static int j;
    private final SymmetricKey encryptionKey;
    private SymmetricKeyPair kekKeyPair;
    private final SymmetricKey macKey;

    /* JADX WARN: Code duplicated, block: B:10:0x0021  */
    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0021 -> B:11:0x0025). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0021
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(byte r5, short r6, int r7) {
        /*
            int r7 = r7 * 3
            int r0 = r7 + 1
            int r5 = r5 * 2
            int r5 = 4 - r5
            int r6 = r6 + 103
            byte[] r1 = com.assaabloy.seos.access.domain.AuthenticationKeysetObject.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L15
            r4 = r5
            r6 = r7
            r3 = r2
            goto L25
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r6
            r0[r3] = r4
            if (r3 != r7) goto L21
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            return r5
        L21:
            int r3 = r3 + 1
            r4 = r1[r5]
        L25:
            int r5 = r5 + 1
            int r6 = r6 + r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.domain.AuthenticationKeysetObject.$$c(byte, short, int):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        f = 0;
        i = 1;
        a = new char[]{10644, 10669, 10624, 10630, 10328, 10627, 10641, 10643, 10625, 10652, 10645, 10626, 10629, 10646, 10305, 10334, 10662, 10686, 10648, 10654, 10650, 10675, 10680, 10313, 10317, 10642, 10655, 10350, 10674, 10668, 10647, 10330, 10687, 10657, 10659, 10651, 10681, 10649, 10677, 10640};
        b = 359802894;
        d = true;
        e = true;
        c = -5063132714524906105L;
        j = 739601799;
        g = (char) 61242;
    }

    public AuthenticationKeysetObject(KeyNumber keyNumber, AuthenticationKeysetFlags authenticationKeysetFlags, SymmetricKey symmetricKey, SymmetricKey symmetricKey2) {
        this(keyNumber, authenticationKeysetFlags, symmetricKey, symmetricKey2, null, null);
    }

    /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
        java.util.NoSuchElementException
        	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
        	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
        	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
        	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
        	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
        */
    public static java.lang.Object[] d(android.content.Context r40, int r41, int r42) {
        /*
            Method dump skipped, instruction units count: 2757
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.domain.AuthenticationKeysetObject.d(android.content.Context, int, int):java.lang.Object[]");
    }

    private static void h(int[] iArr, int i2, String str, String str2, Object[] objArr) throws Throwable {
        String str3 = str2;
        $11 = ($10 + 113) % 128;
        Object bytes = str3;
        if (str3 != null) {
            bytes = str3.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        char[] charArray = str != null ? str.toCharArray() : str;
        i iVar = new i();
        char[] cArr = a;
        Class cls = Integer.TYPE;
        long j2 = 0;
        if (cArr != null) {
            $10 = ($11 + 9) % 128;
            int length = cArr.length;
            char[] cArr2 = new char[length];
            int i3 = 0;
            while (i3 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr[i3])};
                    Object objE = e.e(-1324525669);
                    if (objE == null) {
                        objE = e.a(283 - (ViewConfiguration.getGlobalActionKeyTimeout() > j2 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == j2 ? 0 : -1)), 46 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0), (char) ((-1) - ImageFormat.getBitsPerPixel(0)), 392785538, false, "i", new Class[]{cls});
                    }
                    cArr2[i3] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i3++;
                    j2 = j2;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            cArr = cArr2;
        }
        long j3 = j2;
        Object[] objArr3 = {Integer.valueOf(b)};
        Object objE2 = e.e(-1931699853);
        if (objE2 == null) {
            byte b2 = (byte) 0;
            byte b3 = b2;
            objE2 = e.a(Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 1679, (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 19, (char) (MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 8385), 716742762, false, $$c(b2, b3, b3), new Class[]{cls});
        }
        int iIntValue = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
        if (e) {
            int length2 = bArr.length;
            iVar.d = length2;
            char[] cArr3 = new char[length2];
            iVar.a = 0;
            while (true) {
                int i4 = iVar.a;
                int i5 = iVar.d;
                if (i4 >= i5) {
                    objArr[0] = new String(cArr3);
                    return;
                }
                cArr3[i4] = (char) (cArr[bArr[(i5 - 1) - i4] + i2] - iIntValue);
                Object[] objArr4 = {iVar, iVar};
                Object objE3 = e.e(451187971);
                if (objE3 == null) {
                    objE3 = e.a((ViewConfiguration.getLongPressTimeout() >> 16) + 236, KeyEvent.getDeadChar(0, 0) + 46, (char) (ExpandableListView.getPackedPositionChild(j3) + 41138), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
            }
        } else {
            if (d) {
                int length3 = charArray.length;
                iVar.d = length3;
                char[] cArr4 = new char[length3];
                iVar.a = 0;
                while (true) {
                    int i10 = iVar.a;
                    int i11 = iVar.d;
                    if (i10 >= i11) {
                        break;
                    }
                    cArr4[i10] = (char) (cArr[charArray[(i11 - 1) - i10] - i2] - iIntValue);
                    Object[] objArr5 = {iVar, iVar};
                    Object objE4 = e.e(451187971);
                    if (objE4 == null) {
                        objE4 = e.a(236 - View.MeasureSpec.makeMeasureSpec(0, 0), 46 - (ViewConfiguration.getWindowTouchSlop() >> 8), (char) ((ViewConfiguration.getScrollDefaultDelay() >> 16) + 41137), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE4).invoke(null, objArr5);
                }
                String str4 = new String(cArr4);
                int i12 = $11 + 113;
                $10 = i12 % 128;
                if (i12 % 2 != 0) {
                    throw null;
                }
                objArr[0] = str4;
                return;
            }
            int length4 = iArr.length;
            iVar.d = length4;
            char[] cArr5 = new char[length4];
            iVar.a = 0;
            while (true) {
                int i13 = iVar.a;
                int i14 = iVar.d;
                if (i13 >= i14) {
                    objArr[0] = new String(cArr5);
                    return;
                }
                int i15 = $11 + 117;
                $10 = i15 % 128;
                if (i15 % 2 != 0) {
                    cArr5[i13] = (char) (cArr[iArr[i14 / i13] >>> i2] >>> iIntValue);
                } else {
                    cArr5[i13] = (char) (cArr[iArr[(i14 - 1) - i13] - i2] - iIntValue);
                    i13++;
                }
                iVar.a = i13;
            }
        }
    }

    static void init$0() {
        $$a = new byte[]{27, -48, 39, -59};
        $$b = 58;
    }

    private static void k(String str, char c2, String str2, int i2, String str3, Object[] objArr) throws Throwable {
        char[] charArray;
        char[] charArray2;
        char[] charArray3;
        if (str3 != null) {
            $10 = ($11 + 33) % 128;
            charArray = str3.toCharArray();
        } else {
            charArray = str3;
        }
        char[] cArr = charArray;
        if (str2 != null) {
            $11 = ($10 + 29) % 128;
            charArray2 = str2.toCharArray();
        } else {
            charArray2 = str2;
        }
        char[] cArr2 = charArray2;
        if (str != null) {
            $11 = ($10 + 5) % 128;
            charArray3 = str.toCharArray();
        } else {
            charArray3 = str;
        }
        char[] cArr3 = charArray3;
        h hVar = new h();
        int length = cArr.length;
        char[] cArr4 = new char[length];
        int length2 = cArr2.length;
        char[] cArr5 = new char[length2];
        int i3 = 0;
        System.arraycopy(cArr, 0, cArr4, 0, length);
        System.arraycopy(cArr2, 0, cArr5, 0, length2);
        cArr4[0] = (char) (cArr4[0] ^ c2);
        int i4 = 2;
        cArr5[2] = (char) (cArr5[2] + ((char) i2));
        int length3 = cArr3.length;
        char[] cArr6 = new char[length3];
        hVar.d = 0;
        while (hVar.d < length3) {
            try {
                Object[] objArr2 = {hVar};
                Object objE = e.e(362015621);
                if (objE == null) {
                    objE = e.a(840 - KeyEvent.getDeadChar(i3, i3), 16 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), (char) (59307 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', i3, i3)), -1275604324, false, "s", new Class[]{Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                Object[] objArr3 = {hVar};
                Object objE2 = e.e(-700690952);
                if (objE2 == null) {
                    byte b2 = (byte) i3;
                    objE2 = e.a(View.combineMeasuredStates(i3, i3) + 1199, View.MeasureSpec.makeMeasureSpec(i3, i3) + 18, (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16), 1884845281, false, $$c(b2, (byte) (b2 | 10), b2), new Class[]{Object.class});
                }
                int iIntValue2 = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                int i5 = cArr4[hVar.d % 4] * 32718;
                Object[] objArr4 = new Object[3];
                objArr4[i4] = Integer.valueOf(cArr5[iIntValue]);
                objArr4[1] = Integer.valueOf(i5);
                objArr4[i3] = hVar;
                Object objE3 = e.e(2118440965);
                Class cls = Integer.TYPE;
                if (objE3 == null) {
                    byte b3 = (byte) i3;
                    objE3 = e.a(TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 2139, 20 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), (char) (KeyEvent.getMaxKeyCode() >> 16), -668933860, false, $$c(b3, (byte) (b3 | 9), b3), new Class[]{Object.class, cls, cls});
                }
                ((Method) objE3).invoke(null, objArr4);
                int i10 = cArr4[iIntValue2] * 32718;
                int i11 = i4;
                Object[] objArr5 = new Object[i11];
                objArr5[1] = Integer.valueOf(cArr5[iIntValue]);
                objArr5[0] = Integer.valueOf(i10);
                Object objE4 = e.e(-378725242);
                if (objE4 == null) {
                    byte b4 = (byte) 0;
                    objE4 = e.a(TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 2041, 19 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'), (char) ((-1) - ((byte) KeyEvent.getModifierMetaStateMask())), 1325999519, false, $$c(b4, (byte) (b4 | 18), b4), new Class[]{cls, cls});
                }
                cArr5[iIntValue2] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                char c3 = hVar.e;
                cArr4[iIntValue2] = c3;
                int i12 = hVar.d;
                cArr6[i12] = (char) (((((long) (c3 ^ cArr3[i12])) ^ (c ^ (-5063132714524906105L))) ^ ((long) ((int) (((long) j) ^ (-5063132714524906105L))))) ^ ((long) ((char) (((long) g) ^ (-5063132714524906105L)))));
                hVar.d = i12 + 1;
                i4 = i11;
                i3 = 0;
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        }
        objArr[0] = new String(cArr6);
    }

    public final SymmetricKey getEncryptionKey() {
        int i2 = (i + 83) % 128;
        f = i2;
        SymmetricKey symmetricKey = this.encryptionKey;
        i = (i2 + 21) % 128;
        return symmetricKey;
    }

    public final SymmetricKeyPair getKekKeyPair() {
        int i2 = f;
        SymmetricKeyPair symmetricKeyPair = this.kekKeyPair;
        i = (i2 + 103) % 128;
        return symmetricKeyPair;
    }

    public final SymmetricKey getMacKey() {
        int i2 = i;
        SymmetricKey symmetricKey = this.macKey;
        int i3 = i2 + 57;
        f = i3 % 128;
        if (i3 % 2 == 0) {
            return symmetricKey;
        }
        throw null;
    }

    @Override // com.assaabloy.seos.access.domain.SymmetricKeysetObject
    protected final List<SymmetricKey> keys(EncryptionAlgorithm encryptionAlgorithm) {
        ArrayList arrayList = new ArrayList();
        SymmetricKeyPair symmetricKeyPair = this.kekKeyPair;
        if (symmetricKeyPair != null) {
            int i2 = f + 99;
            i = i2 % 128;
            if (i2 % 2 == 0) {
                arrayList.add(symmetricKeyPair.encryptionKey());
                arrayList.add(this.kekKeyPair.macKey());
                int i3 = 92 / 0;
            } else {
                arrayList.add(symmetricKeyPair.encryptionKey());
                arrayList.add(this.kekKeyPair.macKey());
            }
            f = (i + 125) % 128;
        }
        arrayList.add(this.encryptionKey);
        arrayList.add(this.macKey);
        return arrayList;
    }

    public AuthenticationKeysetObject(KeyNumber keyNumber, AuthenticationKeysetFlags authenticationKeysetFlags, SymmetricKey symmetricKey, SymmetricKey symmetricKey2, SymmetricKey symmetricKey3, SymmetricKey symmetricKey4) {
        super(keyNumber, authenticationKeysetFlags);
        DataValidator.notNull(symmetricKey, "encryptionKey");
        this.encryptionKey = symmetricKey;
        DataValidator.notNull(symmetricKey2, "macKey");
        this.macKey = symmetricKey2;
        if ((symmetricKey3 == null) != (symmetricKey4 == null)) {
            throw new IllegalArgumentException("KEK keys must both be set or both null");
        }
        if (symmetricKey3 != null) {
            if (!authenticationKeysetFlags.isStaticKekRequired()) {
                throw new IllegalArgumentException("Static KEK flag must be set on keyset containing static KEK");
            }
            this.kekKeyPair = new SymmetricKeyPair(symmetricKey3, symmetricKey4);
        }
    }
}
