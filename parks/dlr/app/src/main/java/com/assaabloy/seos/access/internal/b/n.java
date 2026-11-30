package com.assaabloy.seos.access.internal.b;

import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.StatusWord;
import com.assaabloy.seos.access.commands.KekProtected;
import com.assaabloy.seos.access.crypto.EncryptionAlgorithm;
import com.assaabloy.seos.access.crypto.HashAlgorithm;
import com.assaabloy.seos.access.crypto.KeyDerivationResult;
import com.assaabloy.seos.access.crypto.SessionEstablishmentResult;
import com.assaabloy.seos.access.crypto.SymmetricKey;
import com.assaabloy.seos.access.crypto.SymmetricKeyBc;
import com.assaabloy.seos.access.crypto.SymmetricKeyPair;
import com.assaabloy.seos.access.internal.util.ArrayUtils;
import com.assaabloy.seos.access.internal.util.FluentOutputStream;
import com.assaabloy.seos.access.internal.util.HexUtils;
import com.assaabloy.seos.access.util.SeosException;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import org.bouncycastle.crypto.digests.SHA1Digest;
import org.bouncycastle.crypto.digests.SHA256Digest;
import org.bouncycastle.crypto.paddings.BlockCipherPadding;
import org.bouncycastle.crypto.paddings.ISO7816d4Padding;
import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class n extends m {
    private static final byte[] a;
    private final BlockCipherPadding b;
    private SymmetricKeyPair c;
    private final EncryptionAlgorithm d;
    private byte[] e;
    private byte[] f;
    private boolean g;
    private c h;
    private byte[] j;

    /* JADX INFO: renamed from: com.assaabloy.seos.access.internal.b.n$3, reason: invalid class name */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[HashAlgorithm.values().length];
            a = iArr;
            try {
                iArr[HashAlgorithm.SHA_1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[HashAlgorithm.SHA_256.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    enum c {
        INITIALIZED,
        COMMAND,
        RESPONSE
    }

    static {
        LoggerFactory.getLogger(n.class);
        a = HexUtils.toBytes("000000");
    }

    private n(EncryptionAlgorithm encryptionAlgorithm, SymmetricKey symmetricKey, SymmetricKey symmetricKey2, byte[] bArr) {
        this(encryptionAlgorithm, symmetricKey, symmetricKey2, null, null, bArr);
    }

    private byte[] h(byte[] bArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(bArr, 0, bArr.length);
        int iBlockSize = this.d.blockSize();
        if (bArr.length % iBlockSize != 0) {
            iBlockSize -= bArr.length % iBlockSize;
        }
        byte[] bArr2 = new byte[iBlockSize];
        this.b.addPadding(bArr2, 0);
        byteArrayOutputStream.write(bArr2, 0, iBlockSize);
        return byteArrayOutputStream.toByteArray();
    }

    @Override // com.assaabloy.seos.access.internal.b.o
    public final SessionEstablishmentResult a() {
        SymmetricKeyPair symmetricKeyPair = this.c;
        SymmetricKey symmetricKeyEncryptionKey = symmetricKeyPair != null ? symmetricKeyPair.encryptionKey() : null;
        SymmetricKeyPair symmetricKeyPair2 = this.c;
        return new SessionEstablishmentResult(this.d, new KeyDerivationResult(b(), d(), symmetricKeyEncryptionKey, symmetricKeyPair2 != null ? symmetricKeyPair2.macKey() : null), this.e);
    }

    @Override // com.assaabloy.seos.access.internal.b.o
    public final f b(ApduCommand apduCommand, byte[] bArr) {
        j jVarE = j.e(f.b.CRYPTOGRAM, b(bArr));
        j jVarB = j.b(f.b.LENGTH_EXPECTED);
        j jVar = new j(f.b.MAC, d(apduCommand.getHeader(), new FluentOutputStream().write(jVarE.e()).write(jVarB.e()).toByteArray(), this.f));
        HexUtils.toHex(bArr);
        return new f(jVarE, jVarB, jVar);
    }

    @Override // com.assaabloy.seos.access.internal.b.o
    public final void c() {
        this.f = ArrayUtils.copy(this.e);
        this.h = c.INITIALIZED;
    }

    @Override // com.assaabloy.seos.access.internal.b.o
    public final void d(SymmetricKeyPair symmetricKeyPair) {
        if (symmetricKeyPair != null) {
            this.c = symmetricKeyPair;
        }
    }

    @Override // com.assaabloy.seos.access.internal.b.o
    public final void e() {
        byte[] bArrCopy = ArrayUtils.copy(this.f);
        this.j = bArrCopy;
        this.f[0] = -128;
        bArrCopy[0] = 0;
        this.g = true;
    }

    @Override // com.assaabloy.seos.access.internal.b.o
    public final byte[] g(byte[] bArr) {
        f fVarD = f.d(bArr);
        j jVarB = fVarD.b(f.b.CRYPTOGRAM);
        d.d(b(jVarB, this.j), ArrayUtils.copy(fVarD.b(f.b.MAC).b));
        return d(ArrayUtils.copy(jVarB.b));
    }

    n(EncryptionAlgorithm encryptionAlgorithm, SymmetricKey symmetricKey, SymmetricKey symmetricKey2, SymmetricKey symmetricKey3, SymmetricKey symmetricKey4, byte[] bArr) {
        super(symmetricKey, symmetricKey2, new byte[encryptionAlgorithm.blockSize()]);
        this.b = new ISO7816d4Padding();
        this.h = c.INITIALIZED;
        this.g = false;
        this.d = encryptionAlgorithm;
        this.e = ArrayUtils.copy(bArr);
        this.f = ArrayUtils.copy(bArr);
        if (symmetricKey3 == null || symmetricKey4 == null) {
            return;
        }
        this.c = new SymmetricKeyPair(symmetricKey3, symmetricKey4);
    }

    @Override // com.assaabloy.seos.access.internal.b.o
    public final byte[] d(byte[] bArr, byte[] bArr2) {
        return d(bArr, bArr2, this.f);
    }

    private byte[] d(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        c cVar = c.COMMAND;
        b(a(cVar), bArr3);
        this.h = cVar;
        byte[] bArrE = e(new FluentOutputStream().write(bArr3).write(h(bArr)).write(h(bArr2)).toByteArray());
        if (bArrE != null) {
            return Arrays.copyOf(bArrE, 8);
        }
        return null;
    }

    @Override // com.assaabloy.seos.access.internal.b.o
    public final byte[] c(byte[] bArr) {
        j jVarE = j.e(f.b.CRYPTOGRAM, b(bArr));
        return new f(jVarE, j.e(f.b.MAC, b(jVarE, this.f))).d();
    }

    @Override // com.assaabloy.seos.access.internal.b.o
    public final byte[] a(byte[] bArr) {
        return b(bArr, this.f);
    }

    private int a(c cVar) {
        c cVar2 = c.INITIALIZED;
        if (cVar != cVar2) {
            if (this.g) {
                return 1;
            }
            c cVar3 = this.h;
            if (cVar3 == cVar2) {
                return cVar == c.RESPONSE ? 2 : 1;
            }
            return cVar3 == cVar ? 2 : 1;
        }
        throw new IllegalArgumentException("Can't go to INITIALIZED state");
    }

    private byte[] e(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        c cVar = c.COMMAND;
        b(a(cVar), bArr3);
        this.h = cVar;
        byte[] bArrE = e(h(new FluentOutputStream().write(bArr3).write(bArr).write(bArr2).toByteArray()));
        if (bArrE != null) {
            return Arrays.copyOf(bArrE, 8);
        }
        return null;
    }

    public static n c(EncryptionAlgorithm encryptionAlgorithm, HashAlgorithm hashAlgorithm, com.assaabloy.seos.access.internal.b.c cVar) throws IOException {
        SHA256Digest sHA1Digest;
        FluentOutputStream fluentOutputStream = new FluentOutputStream();
        byte b = 1;
        while (fluentOutputStream.size() < (encryptionAlgorithm.keySize() << 1)) {
            byte b2 = (byte) (b + 1);
            FluentOutputStream fluentOutputStreamWrite = new FluentOutputStream().write(a).write(b);
            byte[] bArr = cVar.c;
            FluentOutputStream fluentOutputStreamWrite2 = fluentOutputStreamWrite.write(Arrays.copyOf(Arrays.copyOf(bArr, bArr.length), encryptionAlgorithm.keySize() / 2));
            byte[] bArr2 = cVar.b;
            FluentOutputStream fluentOutputStreamWrite3 = fluentOutputStreamWrite2.write(Arrays.copyOf(Arrays.copyOf(bArr2, bArr2.length), encryptionAlgorithm.keySize() / 2)).write(encryptionAlgorithm.algorithmId()).write(encryptionAlgorithm.algorithmId());
            byte[] bArr3 = cVar.e;
            FluentOutputStream fluentOutputStreamWrite4 = fluentOutputStreamWrite3.write(Arrays.copyOf(bArr3, bArr3.length));
            byte[] bArr4 = cVar.d;
            byte[] byteArray = fluentOutputStreamWrite4.write(Arrays.copyOf(bArr4, bArr4.length)).toByteArray();
            int i = AnonymousClass3.a[hashAlgorithm.ordinal()];
            if (i == 1) {
                sHA1Digest = new SHA1Digest();
            } else if (i == 2) {
                sHA1Digest = new SHA256Digest();
            } else {
                throw new SeosException("Hash algorithm not supported: ".concat(String.valueOf(hashAlgorithm)));
            }
            sHA1Digest.update(byteArray, 0, byteArray.length);
            byte[] bArr5 = new byte[sHA1Digest.getDigestSize()];
            sHA1Digest.doFinal(bArr5, 0);
            fluentOutputStream.write(bArr5);
            b = b2;
        }
        byte[] byteArray2 = fluentOutputStream.toByteArray();
        KeyDerivationResult keyDerivationResult = new KeyDerivationResult(new SymmetricKeyBc(encryptionAlgorithm, Arrays.copyOfRange(byteArray2, 0, 16)), new SymmetricKeyBc(encryptionAlgorithm, Arrays.copyOfRange(byteArray2, 16, 32)));
        byte[] bArr6 = cVar.d;
        byte[] bArrCopyOf = Arrays.copyOf(bArr6, bArr6.length);
        byte[] bArr7 = cVar.e;
        byte[] bArrCopyOf2 = Arrays.copyOf(bArr7, bArr7.length);
        int iBlockSize = encryptionAlgorithm.blockSize() / 2;
        return new n(encryptionAlgorithm, keyDerivationResult.encryptionKey(), keyDerivationResult.macKey(), new FluentOutputStream().write(Arrays.copyOf(bArrCopyOf2, iBlockSize)).write(Arrays.copyOf(bArrCopyOf, iBlockSize)).toByteArray());
    }

    @Override // com.assaabloy.seos.access.internal.b.o
    public final void a(KekProtected kekProtected) {
        SymmetricKeyPair symmetricKeyPair = this.c;
        if (symmetricKeyPair != null) {
            kekProtected.protect(symmetricKeyPair);
        }
    }

    @Override // com.assaabloy.seos.access.internal.b.o
    public final void b(f fVar, StatusWord statusWord) {
        d.d(b(fVar.e(), this.f), ArrayUtils.copy(fVar.b(f.b.MAC).b));
        if (statusWord != null) {
            j jVarB = fVar.b(f.b.STATUS_WORD);
            StatusWord statusWord2 = jVarB != null ? StatusWord.parse(ArrayUtils.copy(jVarB.b)) : null;
            if (statusWord2 == null || !statusWord2.equals(statusWord)) {
                StringBuilder sb = new StringBuilder("Secured status word does not match plain SW, secured: ");
                sb.append(statusWord2 != null ? statusWord2.toHexString() : "null");
                sb.append(", plain: ");
                sb.append(statusWord.toHexString());
                throw new SeosException(sb.toString());
            }
        }
    }

    private byte[] b(j jVar, byte[] bArr) {
        return e(new FluentOutputStream().write(jVar.a.f).writeLength(jVar.b.length).toByteArray(), ArrayUtils.copy(jVar.b), bArr);
    }

    private static void b(int i, byte[] bArr) {
        int length = bArr.length;
        int i2 = length - 8;
        byte[] bArrArray = ByteBuffer.allocate(8).putLong(ByteBuffer.wrap(Arrays.copyOfRange(bArr, i2, length)).getLong() + ((long) i)).array();
        System.arraycopy(bArrArray, 0, bArr, i2, bArrArray.length);
    }

    private byte[] b(byte[] bArr, byte[] bArr2) {
        c cVar = c.RESPONSE;
        b(a(cVar), bArr2);
        this.h = cVar;
        byte[] bArrE = e(new FluentOutputStream().write(bArr2).write(h(bArr)).toByteArray());
        if (bArrE != null) {
            return Arrays.copyOf(bArrE, 8);
        }
        return null;
    }
}
