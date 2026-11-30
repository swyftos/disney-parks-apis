package com.assaabloy.seos.c.d;

import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.crypto.EccPrivateKey;
import com.assaabloy.seos.access.crypto.EcdsaSignature;
import com.assaabloy.seos.access.crypto.SymmetricKey;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import java.util.Map;

/* JADX INFO: loaded from: classes13.dex */
public final class f implements EccPrivateKey {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int a;
    private static long c;
    private static char d;
    private static int e;
    private static int j;
    private final byte[] b;

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(byte r6, byte r7, short r8) {
        /*
            int r8 = 121 - r8
            int r6 = r6 * 2
            int r6 = 3 - r6
            int r7 = r7 * 4
            int r0 = r7 + 1
            byte[] r1 = com.assaabloy.seos.c.d.f.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L15
            r3 = r8
            r4 = r2
            r8 = r6
            goto L2a
        L15:
            r3 = r2
        L16:
            int r6 = r6 + 1
            byte r4 = (byte) r8
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r7) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L25:
            r3 = r1[r6]
            r5 = r8
            r8 = r6
            r6 = r5
        L2a:
            int r6 = r6 + r3
            r3 = r8
            r8 = r6
            r6 = r3
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.d.f.$$c(byte, byte, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        a = 0;
        j = 1;
        c = -5063132714524906105L;
        e = 739601799;
        d = (char) 13312;
    }

    public f(byte[] bArr) {
        this.b = (byte[]) bArr.clone();
    }

    private static void f(int i, String str, String str2, char c2, String str3, Object[] objArr) throws Throwable {
        char[] charArray;
        char[] charArray2;
        char[] charArray3 = str3 != null ? str3.toCharArray() : str3;
        int i2 = 2;
        int i3 = 0;
        if (str2 != null) {
            int i4 = $10 + 63;
            $11 = i4 % 128;
            if (i4 % 2 == 0) {
                charArray = str2.toCharArray();
                int i5 = 35 / 0;
            } else {
                charArray = str2.toCharArray();
            }
        } else {
            charArray = str2;
        }
        char[] cArr = charArray;
        if (str != null) {
            $10 = ($11 + 119) % 128;
            charArray2 = str.toCharArray();
        } else {
            charArray2 = str;
        }
        char[] cArr2 = charArray2;
        com.e.b.h hVar = new com.e.b.h();
        int length = charArray3.length;
        char[] cArr3 = new char[length];
        int length2 = cArr2.length;
        char[] cArr4 = new char[length2];
        System.arraycopy(charArray3, 0, cArr3, 0, length);
        System.arraycopy(cArr2, 0, cArr4, 0, length2);
        cArr3[0] = (char) (cArr3[0] ^ c2);
        cArr4[2] = (char) (cArr4[2] + ((char) i));
        int length3 = cArr.length;
        char[] cArr5 = new char[length3];
        hVar.d = 0;
        while (hVar.d < length3) {
            try {
                Object[] objArr2 = {hVar};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(362015621);
                if (objE == null) {
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(View.resolveSizeAndState(i3, i3, i3) + 840, TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 17, (char) (View.MeasureSpec.getMode(i3) + 59308), -1275604324, false, "s", new Class[]{Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                Object[] objArr3 = {hVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-700690952);
                if (objE2 == null) {
                    byte b = (byte) i3;
                    byte b2 = b;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1199 - (ViewConfiguration.getEdgeSlop() >> 16), 18 - ((Process.getThreadPriority(i3) + 20) >> 6), (char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) - 1), 1884845281, false, $$c(b, b2, (byte) (b2 | 8)), new Class[]{Object.class});
                }
                int iIntValue2 = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                int i10 = cArr3[hVar.d % 4] * 32718;
                Object[] objArr4 = new Object[3];
                objArr4[i2] = Integer.valueOf(cArr4[iIntValue]);
                objArr4[1] = Integer.valueOf(i10);
                objArr4[i3] = hVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(2118440965);
                Class cls = Integer.TYPE;
                if (objE3 == null) {
                    byte b3 = (byte) i3;
                    byte b4 = b3;
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getScrollBarSize() >> 8) + 2138, 20 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (char) View.MeasureSpec.getMode(i3), -668933860, false, $$c(b3, b4, (byte) (b4 | 9)), new Class[]{Object.class, cls, cls});
                }
                ((Method) objE3).invoke(null, objArr4);
                int i11 = cArr3[iIntValue2] * 32718;
                char c3 = cArr4[iIntValue];
                int i12 = i2;
                Object[] objArr5 = new Object[i12];
                objArr5[1] = Integer.valueOf(c3);
                objArr5[0] = Integer.valueOf(i11);
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-378725242);
                if (objE4 == null) {
                    byte b5 = (byte) 0;
                    byte b10 = b5;
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(2039 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'), 21 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), (char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), 1325999519, false, $$c(b5, b10, b10), new Class[]{cls, cls});
                }
                cArr4[iIntValue2] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                char c4 = hVar.e;
                cArr3[iIntValue2] = c4;
                int i13 = hVar.d;
                cArr5[i13] = (char) (((((long) (c4 ^ cArr[i13])) ^ (c ^ (-5063132714524906105L))) ^ ((long) ((int) (((long) e) ^ (-5063132714524906105L))))) ^ ((long) ((char) (((long) d) ^ (-5063132714524906105L)))));
                hVar.d = i13 + 1;
                length3 = length3;
                i2 = i12;
                i3 = 0;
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

    static void init$0() {
        $$a = new byte[]{38, SeosApduFactory.INS_GET_DATA, -39, 62};
        $$b = 61;
    }

    @Override // com.assaabloy.seos.access.crypto.EccPrivateKey
    public final Map<Byte, SymmetricKey> deriveKeys(byte[] bArr, byte[] bArr2, byte... bArr3) throws Throwable {
        Object[] objArr = new Object[1];
        f(KeyEvent.getMaxKeyCode() >> 16, "\u0000\u0000\u0000\u0000", "頗㘨䓹댂⾿鮁肪睛덑\ueea9臯呵罒\uf2c1挩㪀㒀沁䅵ꪸ댴ꄇ咟罢Ƅ뼹\udf83㓸띐\uf418薆ퟂ쬿耸\u0080퇛灹ꞗ칩䷏", (char) (41251 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING)), "谓쫛␒务", objArr);
        throw new UnsupportedOperationException(((String) objArr[0]).intern());
    }

    @Override // com.assaabloy.seos.access.crypto.EccPrivateKey
    public final byte[] getBytes() {
        byte[] bArr;
        int i = j + 97;
        a = i % 128;
        int i2 = i % 2;
        byte[] bArr2 = this.b;
        if (i2 != 0) {
            bArr = (byte[]) bArr2.clone();
            int i3 = 36 / 0;
        } else {
            bArr = (byte[]) bArr2.clone();
        }
        j = (a + 21) % 128;
        return bArr;
    }

    @Override // com.assaabloy.seos.access.crypto.EccPrivateKey
    public final EcdsaSignature sign(byte[] bArr) throws Throwable {
        Object[] objArr = new Object[1];
        f((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) - 1032358780, "\u0000\u0000\u0000\u0000", "\uececຸ綰\ueb49㉉誐䪓摷實결姶ﱶ琵⢫ℛﯡㇿ\uea75踋䜬찺\uaad5㻃ꪁꕉ肑끂γ둯ᓦ⩮嫪\ue502", (char) (ViewConfiguration.getKeyRepeatDelay() >> 16), "蔨睴鯂\ue101", objArr);
        throw new UnsupportedOperationException(((String) objArr[0]).intern());
    }
}
