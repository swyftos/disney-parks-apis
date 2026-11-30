package p000;

import com.assaabloy.mobilekeys.api.internal.InternalErrorCode;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;
import com.assaabloy.mobilekeys.common.tools.HexUtils;
import com.assaabloy.seos.access.internal.util.FluentOutputStream;
import java.util.Arrays;
import org.bouncycastle.crypto.BufferedBlockCipher;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.engines.AESEngine;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.crypto.params.KeyParameter;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.όόόόϕϕϕ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public abstract class AbstractC0494 {

    /* JADX INFO: renamed from: О041E041EОО041E041E, reason: contains not printable characters */
    public static final byte[] f2298041E041E041E041E = HexUtils.toBytes(C0441.m1557040F040F040F040F("\u0014V\u0014A>ZQ\u001cR6k<\\cd` /t9\u0012d\u0019\"g\u0017'\fVV\u000eM", (char) (C0418.m1516046D046D046D() ^ 1672317625), (char) (C0420.m1522046D046D() ^ 831682925), (char) (C0419.m1520046D046D046D() ^ 402053598)));

    /* JADX INFO: renamed from: О041EО041EО041E041E, reason: contains not printable characters */
    private static final int f2299041E041E041E041E = 16;

    /* JADX INFO: renamed from: ООО041EО041E041E, reason: contains not printable characters */
    public static final int f2300041E041E041E = 16;

    /* JADX INFO: renamed from: ј04580458ј0458јј, reason: contains not printable characters */
    public static int f2301045804580458 = 0;

    /* JADX INFO: renamed from: ј0458ј04580458јј, reason: contains not printable characters */
    public static int f2302045804580458 = 2;

    /* JADX INFO: renamed from: јј0458ј0458јј, reason: contains not printable characters */
    public static int f230304580458 = 97;

    /* JADX INFO: renamed from: јјј04580458јј, reason: contains not printable characters */
    public static int f230404580458 = 1;

    /* JADX INFO: renamed from: ј0458045804580458јј, reason: contains not printable characters */
    public static int m18990458045804580458() {
        return 1;
    }

    /* JADX INFO: renamed from: јј045804580458јј, reason: contains not printable characters */
    public static int m1900045804580458() {
        return 55;
    }

    /* JADX INFO: renamed from: ѱ047104710471ѱѱѱ, reason: contains not printable characters */
    private static byte[] m1901047104710471(BufferedBlockCipher bufferedBlockCipher, byte[] bArr) throws InvalidCipherTextException {
        byte[] bArr2 = new byte[bufferedBlockCipher.getOutputSize(bArr.length)];
        int i = f230304580458;
        if ((i * (f230404580458 + i)) % f2302045804580458 != 0) {
            f230304580458 = 94;
            f2301045804580458 = 49;
        }
        int iProcessBytes = bufferedBlockCipher.processBytes(bArr, 0, bArr.length, bArr2, 0);
        return Arrays.copyOf(bArr2, bufferedBlockCipher.doFinal(bArr2, iProcessBytes) + iProcessBytes);
    }

    /* JADX INFO: renamed from: ѱѱѱѱ0471ѱѱ, reason: contains not printable characters */
    private byte[] m19020471(byte[] bArr, boolean z) {
        BufferedBlockCipher bufferedBlockCipher = new BufferedBlockCipher(new CBCBlockCipher(new AESEngine()));
        byte[] bArrMo1903046804680468 = mo1903046804680468();
        if (Arrays.equals(f2298041E041E041E041E, bArrMo1903046804680468) && !(this instanceof C0500)) {
            throw new SecurityException(C0441.m1557040F040F040F040F("%>A\u000b\t((,\u000218\u001e'\tTzb\t5NVA\u0004e\u00133[p\rP@\u000b\u001e\u0007\u001f\u0002!Ag[\u0013Fg&\u007f!+a", (char) (C0419.m1520046D046D046D() ^ 402053569), (char) (C0421.m1523046D046D046D046D() ^ (-2116079762)), (char) (C0420.m1522046D046D() ^ 831682821)));
        }
        bufferedBlockCipher.init(z, new KeyParameter(bArrMo1903046804680468));
        try {
            try {
                byte[] bArrM1901047104710471 = m1901047104710471(bufferedBlockCipher, bArr);
                bufferedBlockCipher.init(true, new KeyParameter(new byte[16]));
                Arrays.fill(bArrMo1903046804680468, (byte) 0);
                return bArrM1901047104710471;
            } catch (InvalidCipherTextException e) {
                ApiException apiException = new ApiException(InternalErrorCode.DATA_STORAGE_ENCRYPTION_FAILED, e);
                if (((f230304580458 + f230404580458) * f230304580458) % f2302045804580458 == f2301045804580458) {
                    throw apiException;
                }
                f230304580458 = m1900045804580458();
                f2301045804580458 = m1900045804580458();
                throw apiException;
            }
        } catch (Throwable th) {
            bufferedBlockCipher.init(true, new KeyParameter(new byte[16]));
            Arrays.fill(bArrMo1903046804680468, (byte) 0);
            throw th;
        }
    }

    /* JADX INFO: renamed from: Ѩ04680468Ѩ0468ѨѨ, reason: contains not printable characters */
    public abstract byte[] mo1903046804680468();

    /* JADX INFO: renamed from: Ѩ0468Ѩ0468ѨѨѨ, reason: contains not printable characters */
    public abstract void mo190404680468();

    /* JADX INFO: renamed from: ѱ0471ѱѱ0471ѱѱ, reason: contains not printable characters */
    public byte[] m190504710471(byte[] bArr) {
        int length = bArr.length;
        int i = f230304580458;
        if ((i * (f230404580458 + i)) % f2302045804580458 != 0) {
            f230304580458 = 98;
            f2301045804580458 = m1900045804580458();
        }
        int i2 = length % 16;
        if (i2 == 0) {
            return m19020471(bArr, false);
        }
        byte[] bArrM19020471 = m19020471(Arrays.copyOfRange(bArr, bArr.length - 16, bArr.length), false);
        byte[] bArrCopyOf = Arrays.copyOf(bArrM19020471, i2);
        byte[] bArrM19020472 = m19020471(new FluentOutputStream().write(Arrays.copyOf(bArr, bArr.length - 16)).write(Arrays.copyOfRange(bArrM19020471, i2, bArrM19020471.length)).toByteArray(), false);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, (bArr.length - 16) - i2, bArr.length - 16);
        for (int i3 = 0; i3 < bArrCopyOfRange.length; i3++) {
            bArrCopyOfRange[i3] = (byte) (bArrCopyOfRange[i3] ^ bArrCopyOf[i3]);
        }
        return new FluentOutputStream().write(bArrM19020472).write(bArrCopyOfRange).toByteArray();
    }

    /* JADX INFO: renamed from: ѱѱ0471ѱ0471ѱѱ, reason: contains not printable characters */
    public byte[] m190604710471(byte[] bArr) {
        byte[] bArrCopyOf;
        int length = bArr.length % 16;
        if (length == 0) {
            return m19020471(bArr, true);
        }
        if (bArr.length % 16 != 0) {
            if (((f230304580458 + m18990458045804580458()) * f230304580458) % f2302045804580458 != f2301045804580458) {
                f230304580458 = m1900045804580458();
                f2301045804580458 = m1900045804580458();
            }
            bArrCopyOf = Arrays.copyOf(bArr, (((bArr.length - 1) / 16) + 1) * 16);
        } else {
            bArrCopyOf = bArr;
        }
        byte[] bArrM19020471 = m19020471(bArrCopyOf, true);
        int length2 = (bArr.length / 16) - 1;
        byte[] bArr2 = new byte[16];
        int length3 = bArrM19020471.length;
        int i = length3 - 16;
        int i2 = 0;
        while (i < length3) {
            bArr2[i2] = bArrM19020471[i];
            i++;
            i2++;
        }
        int i3 = (length2 * 16) + length;
        int i4 = 0;
        while (i4 < 16) {
            bArrM19020471[i3] = bArr2[i4];
            bArr2[i4] = 0;
            i4++;
            i3++;
        }
        return Arrays.copyOf(bArrM19020471, bArr.length);
    }
}
