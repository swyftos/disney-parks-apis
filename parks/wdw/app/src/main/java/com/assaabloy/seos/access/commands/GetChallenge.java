package com.assaabloy.seos.access.commands;

import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.auth.SymmetricAuthenticationKeyset;
import com.assaabloy.seos.access.domain.SelectionResult;
import com.assaabloy.seos.access.domain.SeosTag;
import com.assaabloy.seos.access.internal.b.a;
import com.assaabloy.seos.access.internal.util.HexUtils;
import com.assaabloy.seos.access.util.SeosException;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.k;
import com.e.b.n;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes13.dex */
public class GetChallenge implements Command<byte[]> {
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10;
    private static int $11;
    private static int[] a;
    private static char b;
    private static char c;
    private static char d;
    private static char e;
    private static int g;
    private static int i;
    private final SymmetricAuthenticationKeyset symmetricAuthenticationKeyset;

    private static String $$e(byte b2, short s, byte b3) {
        int i2 = 3 - (b3 * 3);
        int i3 = 114 - b2;
        int i4 = s * 4;
        byte[] bArr = $$c;
        byte[] bArr2 = new byte[i4 + 1];
        int i5 = -1;
        if (bArr == null) {
            i3 = i4 + i3;
        }
        while (true) {
            i2++;
            i5++;
            bArr2[i5] = (byte) i3;
            if (i5 == i4) {
                return new String(bArr2, 0);
            }
            i3 += bArr[i2];
        }
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        i = 0;
        g = 1;
        d = (char) 2415;
        c = (char) 39964;
        e = (char) 10337;
        b = (char) 29847;
        a = new int[]{-589045894, 1937969396, -362091467, -121106704, -1748010855, -1278220717, 589335700, -1116061736, -1915799076, -951750330, -386323067, -1541595904, 109295881, 901812968, 1655475651, -673236503, 1205252570, 1831102084};
    }

    GetChallenge(SymmetricAuthenticationKeyset symmetricAuthenticationKeyset) {
        this.symmetricAuthenticationKeyset = symmetricAuthenticationKeyset;
    }

    /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
        java.util.NoSuchElementException
        	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
        	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
        	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
        	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
        	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
        */
    public static java.lang.Object[] c(android.content.Context r31, int r32, int r33) {
        /*
            Method dump skipped, instruction units count: 2512
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.commands.GetChallenge.c(android.content.Context, int, int):java.lang.Object[]");
    }

    private static void f(String str, int i2, Object[] objArr) throws Throwable {
        char[] charArray;
        int i3;
        int i4 = 2;
        if (str != null) {
            int i5 = $10 + 107;
            $11 = i5 % 128;
            if (i5 % 2 == 0) {
                str.toCharArray();
                throw null;
            }
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        k kVar = new k();
        char[] cArr2 = new char[cArr.length];
        int i10 = 0;
        kVar.c = 0;
        char[] cArr3 = new char[2];
        while (true) {
            int i11 = kVar.c;
            if (i11 >= cArr.length) {
                objArr[0] = new String(cArr2, 0, i2);
                return;
            }
            int i12 = $10 + 83;
            $11 = i12 % 128;
            char c2 = 1;
            if (i12 % i4 == 0) {
                cArr3[i10] = cArr[i11];
                cArr3[i10] = cArr[i11];
                i3 = 1;
            } else {
                cArr3[i10] = cArr[i11];
                cArr3[1] = cArr[i11 + 1];
                i3 = i10;
            }
            int i13 = 58224;
            while (i3 < 16) {
                $10 = ($11 + 117) % 128;
                char c3 = cArr3[c2];
                char c4 = cArr3[i10];
                char c5 = c2;
                int i14 = (c4 + i13) ^ ((c4 << 4) + ((char) (((long) e) ^ (-6802317001536085062L))));
                int i15 = c4 >>> 5;
                try {
                    Object[] objArr2 = new Object[4];
                    objArr2[3] = Integer.valueOf(b);
                    objArr2[i4] = Integer.valueOf(i15);
                    objArr2[c5] = Integer.valueOf(i14);
                    objArr2[i10] = Integer.valueOf(c3);
                    Object objE = e.e(477003056);
                    Class cls = Integer.TYPE;
                    if (objE == null) {
                        byte b2 = (byte) i10;
                        byte b3 = b2;
                        objE = e.a(2001 - (ViewConfiguration.getDoubleTapTimeout() >> 16), 18 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', i10, i10), (char) (36921 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING)), -1173732311, false, $$e(b2, b3, b3), new Class[]{cls, cls, cls, cls});
                    }
                    char cCharValue = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    cArr3[c5] = cCharValue;
                    char c10 = cArr3[i10];
                    int i16 = (cCharValue + i13) ^ ((cCharValue << 4) + ((char) (((long) d) ^ (-6802317001536085062L))));
                    int i17 = cCharValue >>> 5;
                    Object[] objArr3 = new Object[4];
                    objArr3[3] = Integer.valueOf(c);
                    objArr3[i4] = Integer.valueOf(i17);
                    objArr3[c5] = Integer.valueOf(i16);
                    objArr3[i10] = Integer.valueOf(c10);
                    Object objE2 = e.e(477003056);
                    if (objE2 == null) {
                        int iKeyCodeFromString = KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 2001;
                        int mode = 19 - View.MeasureSpec.getMode(i10);
                        int i18 = i10;
                        char offsetBefore = (char) (TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, i18) + 36921);
                        byte b4 = (byte) i18;
                        byte b5 = b4;
                        objE2 = e.a(iKeyCodeFromString, mode, offsetBefore, -1173732311, false, $$e(b4, b5, b5), new Class[]{cls, cls, cls, cls});
                    }
                    cArr3[0] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                    i13 -= 40503;
                    i3++;
                    c2 = c5;
                    i4 = i4;
                    i10 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            int i19 = i4;
            char c11 = c2;
            int i20 = kVar.c;
            cArr2[i20] = cArr3[0];
            cArr2[i20 + 1] = cArr3[c11];
            i4 = i19;
            Object[] objArr4 = new Object[i4];
            objArr4[c11] = kVar;
            objArr4[0] = kVar;
            Object objE3 = e.e(-295223994);
            if (objE3 == null) {
                objE3 = e.a(873 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), View.resolveSizeAndState(0, 0, 0) + 16, (char) (52121 - (ViewConfiguration.getMaximumFlingVelocity() >> 16)), 1208157279, false, "t", new Class[]{Object.class, Object.class});
            }
            ((Method) objE3).invoke(null, objArr4);
            $10 = ($11 + 67) % 128;
            i10 = 0;
        }
    }

    private static void h(int[] iArr, int i2, Object[] objArr) throws Throwable {
        long j;
        int length;
        int[] iArr2;
        int i3;
        n nVar = new n();
        char[] cArr = new char[4];
        int i4 = 2;
        char[] cArr2 = new char[iArr.length * 2];
        int[] iArr3 = a;
        char c2 = '0';
        Class cls = Integer.TYPE;
        int i5 = 0;
        if (iArr3 != null) {
            int length2 = iArr3.length;
            j = 0;
            int[] iArr4 = new int[length2];
            int i10 = 0;
            while (i10 < length2) {
                $11 = ($10 + 111) % 128;
                try {
                    Object[] objArr2 = {Integer.valueOf(iArr3[i10])};
                    Object objE = e.e(451735595);
                    if (objE == null) {
                        byte b2 = (byte) i5;
                        objE = e.a(TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, c2) + 2218, 20 - Color.alpha(i5), (char) (1 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1))), -1131886286, false, $$e((byte) ($$d >>> 2), b2, b2), new Class[]{cls});
                    }
                    iArr4[i10] = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                    i10++;
                    i4 = i4;
                    c2 = '0';
                    i5 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            iArr3 = iArr4;
        } else {
            j = 0;
        }
        int i11 = i4;
        int length3 = iArr3.length;
        int[] iArr5 = new int[length3];
        int[] iArr6 = a;
        int i12 = 16;
        if (iArr6 != null) {
            int i13 = $11 + 31;
            $10 = i13 % 128;
            if (i13 % 2 != 0) {
                length = iArr6.length;
                iArr2 = new int[length];
                i3 = 1;
            } else {
                length = iArr6.length;
                iArr2 = new int[length];
                i3 = 0;
            }
            while (i3 < length) {
                Object[] objArr3 = {Integer.valueOf(iArr6[i3])};
                Object objE2 = e.e(451735595);
                if (objE2 == null) {
                    byte b3 = (byte) 0;
                    objE2 = e.a(2216 - ((byte) KeyEvent.getModifierMetaStateMask()), 20 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) (ViewConfiguration.getKeyRepeatTimeout() >> i12), -1131886286, false, $$e((byte) ($$d >>> 2), b3, b3), new Class[]{cls});
                }
                iArr2[i3] = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                i3++;
                $11 = ($10 + 51) % 128;
                cArr = cArr;
                i12 = i12;
                iArr6 = iArr6;
            }
            iArr6 = iArr2;
        }
        char[] cArr3 = cArr;
        int i14 = i12;
        System.arraycopy(iArr6, 0, iArr5, 0, length3);
        nVar.d = 0;
        while (true) {
            int i15 = nVar.d;
            if (i15 >= iArr.length) {
                String str = new String(cArr2, 0, i2);
                $11 = ($10 + 27) % 128;
                objArr[0] = str;
                return;
            }
            $10 = ($11 + 91) % 128;
            int i16 = iArr[i15];
            char c3 = (char) (i16 >> 16);
            cArr3[0] = c3;
            char c4 = (char) i16;
            cArr3[1] = c4;
            char c5 = (char) (iArr[i15 + 1] >> 16);
            cArr3[i11] = c5;
            char c10 = (char) iArr[i15 + 1];
            cArr3[3] = c10;
            nVar.e = (c3 << 16) + c4;
            nVar.b = (c5 << 16) + c10;
            n.a(iArr5);
            int i17 = 0;
            while (i17 < i14) {
                int i18 = $11 + 77;
                $10 = i18 % 128;
                if (i18 % 2 != 0) {
                    int i19 = nVar.e ^ iArr5[i17];
                    nVar.e = i19;
                    int iD = n.d(i19);
                    Object[] objArr4 = new Object[4];
                    objArr4[3] = nVar;
                    objArr4[i11] = nVar;
                    objArr4[1] = Integer.valueOf(iD);
                    objArr4[0] = nVar;
                    Object objE3 = e.e(92779548);
                    if (objE3 == null) {
                        byte b4 = (byte) 0;
                        objE3 = e.a(ExpandableListView.getPackedPositionGroup(j) + 1199, ExpandableListView.getPackedPositionType(j) + 18, (char) (ViewConfiguration.getFadingEdgeLength() >> 16), -1545368315, false, $$e((byte) ($$d & 116), b4, b4), new Class[]{Object.class, cls, Object.class, Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                    nVar.e = nVar.b;
                    nVar.b = iIntValue;
                    i17 += 3;
                } else {
                    int i20 = nVar.e ^ iArr5[i17];
                    nVar.e = i20;
                    int iD2 = n.d(i20);
                    Object[] objArr5 = new Object[4];
                    objArr5[3] = nVar;
                    objArr5[i11] = nVar;
                    objArr5[1] = Integer.valueOf(iD2);
                    objArr5[0] = nVar;
                    Object objE4 = e.e(92779548);
                    if (objE4 == null) {
                        byte b5 = (byte) 0;
                        objE4 = e.a(1199 - View.MeasureSpec.getSize(0), 18 - Color.red(0), (char) (ViewConfiguration.getJumpTapTimeout() >> 16), -1545368315, false, $$e((byte) ($$d & 116), b5, b5), new Class[]{Object.class, cls, Object.class, Object.class});
                    }
                    int iIntValue2 = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                    nVar.e = nVar.b;
                    nVar.b = iIntValue2;
                    i17++;
                }
                i14 = 16;
            }
            int i21 = nVar.e;
            int i22 = nVar.b;
            nVar.e = i22;
            nVar.b = i21;
            int i23 = i21 ^ iArr5[16];
            nVar.b = i23;
            int i24 = i22 ^ iArr5[17];
            nVar.e = i24;
            cArr3[0] = (char) (i24 >>> 16);
            cArr3[1] = (char) i24;
            cArr3[i11] = (char) (i23 >>> 16);
            cArr3[3] = (char) i23;
            n.a(iArr5);
            int i25 = nVar.d;
            cArr2[i25 * 2] = cArr3[0];
            cArr2[(i25 * 2) + 1] = cArr3[1];
            cArr2[(i25 * 2) + 2] = cArr3[i11];
            cArr2[(i25 * 2) + 3] = cArr3[3];
            int i26 = i11;
            Object[] objArr6 = new Object[i26];
            objArr6[1] = nVar;
            objArr6[0] = nVar;
            Object objE5 = e.e(1813404730);
            if (objE5 == null) {
                i14 = 16;
                byte b10 = (byte) 0;
                objE5 = e.a(1199 - Drawable.resolveOpacity(0, 0), 17 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0), (char) (ViewConfiguration.getDoubleTapTimeout() >> 16), -898472669, false, $$e((byte) 47, b10, b10), new Class[]{Object.class, Object.class});
            } else {
                i14 = 16;
            }
            ((Method) objE5).invoke(null, objArr6);
            i11 = i26;
        }
    }

    static void init$0() {
        $$c = new byte[]{78, 74, -83, -43};
        $$d = 186;
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public ApduCommand createCommand(SelectionResult selectionResult) {
        ApduCommand challengeCommand = SeosApduFactory.getChallengeCommand(this.symmetricAuthenticationKeyset.keyReference(), new a(a.a).d());
        g = (i + 17) % 128;
        return challengeCommand;
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public /* bridge */ /* synthetic */ byte[] parseResponse(byte[] bArr) {
        int i2 = i + 67;
        g = i2 % 128;
        int i3 = i2 % 2;
        byte[] response = parseResponse(bArr);
        if (i3 == 0) {
            int i4 = 53 / 0;
        }
        return response;
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public boolean supportsSecureMessaging() {
        int i2 = g;
        int i3 = i2 + 23;
        i = i3 % 128;
        boolean z = i3 % 2 != 0;
        i = (i2 + 61) % 128;
        return z;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Get Challenge {symmetricAuthenticationKeyset=");
        sb.append(HexUtils.toHex(this.symmetricAuthenticationKeyset.keyReference()));
        sb.append('}');
        String string = sb.toString();
        i = (g + 39) % 128;
        return string;
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public byte[] parseResponse(byte[] bArr) {
        int i2 = g + 63;
        i = i2 % 128;
        if (i2 % 2 != 0) {
            a.c(bArr).c(a.a);
            throw null;
        }
        a aVarC = a.c(bArr);
        SeosTag seosTag = a.a;
        if (!aVarC.c(seosTag)) {
            throw new SeosException("Invalid response, expected challenge tag in the authentication template");
        }
        byte[] bArrD = aVarC.d(seosTag);
        i = (g + 69) % 128;
        return bArrD;
    }
}
