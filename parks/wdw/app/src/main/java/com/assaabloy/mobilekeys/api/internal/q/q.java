package com.assaabloy.mobilekeys.api.internal.q;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.MobileKeysApiAdditionalErrorCode;
import com.assaabloy.mobilekeys.api.internal.InternalErrorCode;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;
import com.assaabloy.mobilekeys.common.tools.HexUtils;
import com.assaabloy.seos.access.internal.util.FluentOutputStream;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import java.util.Arrays;
import org.bouncycastle.crypto.BufferedBlockCipher;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.engines.AESEngine;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.crypto.params.KeyParameter;

/* JADX INFO: loaded from: classes13.dex */
public abstract class q {
    private static final byte[] $$k = null;
    private static final int $$l = 0;
    private static int $10;
    private static int $11;
    private static int a;
    private static int b;
    static final byte[] c;
    private static long d;
    private static int e;
    private static int f;

    private static String $$m(int i, byte b2, short s) {
        int i2 = (s * 57) + 65;
        byte[] bArr = $$k;
        int i3 = 4 - (b2 * 4);
        int i4 = i * 2;
        byte[] bArr2 = new byte[1 - i4];
        int i5 = 0 - i4;
        int i10 = -1;
        if (bArr == null) {
            i2 = (-i2) + i5;
            i3++;
            bArr = bArr;
            i10 = -1;
        }
        while (true) {
            int i11 = i10 + 1;
            bArr2[i11] = (byte) i2;
            if (i11 == i5) {
                return new String(bArr2, 0);
            }
            i2 = (-bArr[i3]) + i2;
            i3++;
            bArr = bArr;
            i10 = i11;
        }
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        b = 0;
        f = 1;
        a = 0;
        e = 1;
        j();
        Object[] objArr = new Object[1];
        t("ᡅꀢ梋ㅰ慄艆䨯ኔ\udb7d揚ⱃ\uf428벑䕾෧홌鸵⚒\uef7b럠灉㠶삟褄凭ᩊꈳ檘㌁ﯮ著䰼", TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 47207, objArr);
        c = HexUtils.toBytes(((String) objArr[0]).intern());
        b = (f + 17) % 128;
    }

    static void init$0() {
        $$k = new byte[]{52, 17, -59, 1};
        $$l = 213;
    }

    static void j() {
        d = -6916609636495036512L;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x019b  */
    /* JADX WARN: Code duplicated, block: B:43:0x019c  */
    private static void t(String str, int i, Object[] objArr) throws Throwable {
        char[] charArray;
        Throwable cause;
        int i2;
        if (str != null) {
            charArray = str.toCharArray();
            $10 = ($11 + 21) % 128;
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        com.e.b.j jVar = new com.e.b.j();
        jVar.c = i;
        int length = cArr.length;
        long[] jArr = new long[length];
        jVar.d = 0;
        while (true) {
            int i3 = jVar.d;
            if (i3 >= cArr.length) {
                break;
            }
            try {
                Object[] objArr2 = {Integer.valueOf(cArr[i3]), jVar, jVar};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1881854752);
                if (objE == null) {
                    int iIndexOf = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 1237;
                    int packedPositionType = 19 - ExpandableListView.getPackedPositionType(0L);
                    char scrollBarSize = (char) (ViewConfiguration.getScrollBarSize() >> 8);
                    i2 = -1500649909;
                    byte b2 = $$k[3];
                    byte b3 = (byte) (b2 - 1);
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf, packedPositionType, scrollBarSize, 699471353, false, $$m(b3, b3, b2), new Class[]{Integer.TYPE, Object.class, Object.class});
                } else {
                    i2 = -1500649909;
                }
                jArr[i3] = ((Long) ((Method) objE).invoke(null, objArr2)).longValue() ^ (d ^ (-7096014240360990763L));
                Object[] objArr3 = {jVar, jVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i2);
                if (objE2 == null) {
                    int iMakeMeasureSpec = 976 - View.MeasureSpec.makeMeasureSpec(0, 0);
                    int i4 = 20 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                    char cIndexOf = (char) (TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 8784);
                    byte b4 = (byte) ($$k[3] - 1);
                    byte b5 = b4;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iMakeMeasureSpec, i4, cIndexOf, 15327058, false, $$m(b4, b5, b5), new Class[]{Object.class, Object.class});
                }
                ((Method) objE2).invoke(null, objArr3);
            } catch (Throwable th2) {
                cause = th2.getCause();
                if (cause != null) {
                    throw th2;
                }
                throw cause;
            }
            cause = th2.getCause();
            if (cause != null) {
                throw th2;
            }
            throw cause;
        }
        char[] cArr2 = new char[length];
        jVar.d = 0;
        while (true) {
            int i5 = jVar.d;
            if (i5 >= cArr.length) {
                String str2 = new String(cArr2);
                $10 = ($11 + 19) % 128;
                objArr[0] = str2;
                return;
            }
            int i10 = $11 + 89;
            $10 = i10 % 128;
            if (i10 % 2 != 0) {
                cArr2[i5] = (char) jArr[i5];
                Object[] objArr4 = {jVar, jVar};
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1500649909);
                if (objE3 == null) {
                    int iResolveSize = View.resolveSize(0, 0) + 976;
                    int tapTimeout = (ViewConfiguration.getTapTimeout() >> 16) + 19;
                    char cRed = (char) (8784 - Color.red(0));
                    byte b10 = (byte) ($$k[3] - 1);
                    byte b11 = b10;
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(iResolveSize, tapTimeout, cRed, 15327058, false, $$m(b10, b11, b11), new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
                throw null;
            }
            cArr2[i5] = (char) jArr[i5];
            Object[] objArr5 = {jVar, jVar};
            Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-1500649909);
            if (objE4 == null) {
                int keyRepeatDelay = 976 - (ViewConfiguration.getKeyRepeatDelay() >> 16);
                int maxKeyCode = 19 - (KeyEvent.getMaxKeyCode() >> 16);
                char windowTouchSlop = (char) ((ViewConfiguration.getWindowTouchSlop() >> 8) + 8784);
                byte b12 = (byte) ($$k[3] - 1);
                byte b13 = b12;
                objE4 = com.assaabloy.mobilekeys.api.internal.e.a(keyRepeatDelay, maxKeyCode, windowTouchSlop, 15327058, false, $$m(b12, b13, b13), new Class[]{Object.class, Object.class});
            }
            ((Method) objE4).invoke(null, objArr5);
        }
    }

    abstract byte[] a();

    final byte[] a(byte[] bArr) throws Throwable {
        int length;
        int i = e;
        int i2 = i + 61;
        a = i2 % 128;
        if (i2 % 2 == 0 ? (length = bArr.length % 16) == 0 : (length = bArr.length << 70) == 0) {
            int i3 = i + 63;
            a = i3 % 128;
            return i3 % 2 != 0 ? b(bArr, true) : b(bArr, false);
        }
        byte[] bArrB = b(Arrays.copyOfRange(bArr, bArr.length - 16, bArr.length), false);
        byte[] bArrCopyOf = Arrays.copyOf(bArrB, length);
        byte[] bArrB2 = b(new FluentOutputStream().write(Arrays.copyOf(bArr, bArr.length - 16)).write(Arrays.copyOfRange(bArrB, length, bArrB.length)).toByteArray(), false);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, (bArr.length - 16) - length, bArr.length - 16);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) (bArrCopyOfRange[i4] ^ bArrCopyOf[i4]);
        }
        return new FluentOutputStream().write(bArrB2).write(bArrCopyOfRange).toByteArray();
    }

    final byte[] b(byte[] bArr) throws Throwable {
        e = (a + 105) % 128;
        int length = bArr.length % 16;
        if (length == 0) {
            return b(bArr, true);
        }
        byte[] bArrB = b(bArr.length % 16 != 0 ? Arrays.copyOf(bArr, (((bArr.length - 1) / 16) + 1) << 4) : bArr, true);
        int length2 = (bArr.length / 16) - 1;
        byte[] bArr2 = new byte[16];
        int length3 = bArrB.length;
        int i = length3 - 16;
        int i2 = 0;
        while (i < length3) {
            bArr2[i2] = bArrB[i];
            i++;
            i2++;
        }
        int i3 = (length2 << 4) + length;
        int i4 = 0;
        while (i4 < 16) {
            e = (a + 27) % 128;
            bArrB[i3] = bArr2[i4];
            bArr2[i4] = 0;
            i4++;
            i3++;
        }
        return Arrays.copyOf(bArrB, bArr.length);
    }

    private byte[] b(byte[] bArr, boolean z) throws Throwable {
        BufferedBlockCipher bufferedBlockCipher = new BufferedBlockCipher(new CBCBlockCipher(new AESEngine()));
        byte[] bArrA = a();
        if (Arrays.equals(c, bArrA)) {
            int i = a + 113;
            e = i % 128;
            if (i % 2 != 0) {
                if (!(this instanceof u)) {
                    Object[] objArr = new Object[1];
                    t("ᠬ꿑瞖㼴윸軰囒ỘꙈ游㗸ﶾ薈䵊ᔛ\udcf9撫Ⱪ\uf413밓䏀\u0ba6퍯魨⌜\ueaca늇稼Ȼ짯重妏\ue166ꥲ炣㣄삕衇倶\ue7eb꾨矖㽟윃軿国ṻꘞ", TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 47052, objArr);
                    throw new SecurityException(((String) objArr[0]).intern());
                }
            } else {
                throw null;
            }
        }
        bufferedBlockCipher.init(z, new KeyParameter(bArrA));
        try {
            try {
                byte[] bArrA2 = a(bufferedBlockCipher, bArr);
                bufferedBlockCipher.init(true, new KeyParameter(new byte[16]));
                Arrays.fill(bArrA, (byte) 0);
                int i2 = a + 57;
                e = i2 % 128;
                if (i2 % 2 == 0) {
                    int i3 = 13 / 0;
                }
                return bArrA2;
            } catch (InvalidCipherTextException e2) {
                InternalErrorCode internalErrorCode = InternalErrorCode.DATA_STORAGE_ENCRYPTION_FAILED;
                Object[] objArr2 = new Object[1];
                t("ᠳထࠖ\u0016㠄〈⡋•堲偸䠤䀫砹灜桖恌項遄衎聞롰", 2053 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), objArr2);
                throw new ApiException(internalErrorCode, (Throwable) e2, ((String) objArr2[0]).intern(), MobileKeysApiAdditionalErrorCode.CIPER_DATA_FAILED);
            }
        } catch (Throwable th2) {
            bufferedBlockCipher.init(true, new KeyParameter(new byte[16]));
            Arrays.fill(bArrA, (byte) 0);
            throw th2;
        }
    }

    private static byte[] a(BufferedBlockCipher bufferedBlockCipher, byte[] bArr) throws InvalidCipherTextException {
        e = (a + 117) % 128;
        byte[] bArr2 = new byte[bufferedBlockCipher.getOutputSize(bArr.length)];
        int iProcessBytes = bufferedBlockCipher.processBytes(bArr, 0, bArr.length, bArr2, 0);
        byte[] bArrCopyOf = Arrays.copyOf(bArr2, iProcessBytes + bufferedBlockCipher.doFinal(bArr2, iProcessBytes));
        e = (a + 85) % 128;
        return bArrCopyOf;
    }
}
