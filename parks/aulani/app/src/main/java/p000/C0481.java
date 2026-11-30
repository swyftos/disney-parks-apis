package p000;

import com.android.tools.r8.GeneratedOutlineSupport;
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
import java.nio.ByteBuffer;
import java.util.Arrays;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.digests.SHA1Digest;
import org.bouncycastle.crypto.digests.SHA256Digest;
import org.bouncycastle.crypto.paddings.BlockCipherPadding;
import org.bouncycastle.crypto.paddings.ISO7816d4Padding;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ψϕϕψϕψψ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class C0481 extends AbstractC0472 {

    /* JADX INFO: renamed from: Ѹ0478ѸѸ04780478Ѹ, reason: contains not printable characters */
    private static final int f2254047804780478 = 16;

    /* JADX INFO: renamed from: ѸѸѸѸ04780478Ѹ, reason: contains not printable characters */
    private static final int f225604780478 = 8;

    /* JADX INFO: renamed from: Ѹ04780478047804780478Ѹ, reason: contains not printable characters */
    private byte[] f225704780478047804780478;

    /* JADX INFO: renamed from: Ѹ04780478Ѹ04780478Ѹ, reason: contains not printable characters */
    private final BlockCipherPadding f22580478047804780478;

    /* JADX INFO: renamed from: Ѹ0478Ѹ047804780478Ѹ, reason: contains not printable characters */
    private SymmetricKeyPair f22590478047804780478;

    /* JADX INFO: renamed from: ѸѸ0478047804780478Ѹ, reason: contains not printable characters */
    private byte[] f22600478047804780478;

    /* JADX INFO: renamed from: ѸѸѸ047804780478Ѹ, reason: contains not printable characters */
    private final EncryptionAlgorithm f2261047804780478;

    /* JADX INFO: renamed from: ѸѸѸѸѸѸ0478, reason: contains not printable characters */
    private EnumC0482 f22620478;

    /* JADX INFO: renamed from: Ѹ047804780478Ѹ0478Ѹ, reason: contains not printable characters */
    private static final Logger f22530478047804780478 = LoggerFactory.getLogger((Class<?>) C0481.class);

    /* JADX INFO: renamed from: ѸѸ0478Ѹ04780478Ѹ, reason: contains not printable characters */
    private static final byte[] f2255047804780478 = HexUtils.toBytes("000000");

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ψϕϕψϕψψ$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: Ѹ0478ѸѸѸѸ0478, reason: contains not printable characters */
        public static final /* synthetic */ int[] f226304780478;

        static {
            int[] iArr = new int[HashAlgorithm.values().length];
            f226304780478 = iArr;
            try {
                iArr[HashAlgorithm.SHA_1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f226304780478[HashAlgorithm.SHA_256.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ψϕϕψϕψψ$ψϕψϕϕψψ, reason: contains not printable characters */
    public enum EnumC0482 {
        INITIALIZED,
        COMMAND,
        RESPONSE
    }

    public C0481(EncryptionAlgorithm encryptionAlgorithm, SymmetricKey symmetricKey, SymmetricKey symmetricKey2, SymmetricKey symmetricKey3, SymmetricKey symmetricKey4, byte[] bArr) {
        super(symmetricKey, symmetricKey2, true, new byte[encryptionAlgorithm.blockSize()]);
        this.f22580478047804780478 = new ISO7816d4Padding();
        this.f22620478 = EnumC0482.INITIALIZED;
        this.f2261047804780478 = encryptionAlgorithm;
        this.f22600478047804780478 = ArrayUtils.copy(bArr);
        this.f225704780478047804780478 = ArrayUtils.copy(bArr);
        if (symmetricKey3 == null || symmetricKey4 == null) {
            return;
        }
        this.f22590478047804780478 = new SymmetricKeyPair(symmetricKey3, symmetricKey4);
    }

    private C0481(EncryptionAlgorithm encryptionAlgorithm, SymmetricKey symmetricKey, SymmetricKey symmetricKey2, byte[] bArr) {
        this(encryptionAlgorithm, symmetricKey, symmetricKey2, null, null, bArr);
    }

    /* JADX INFO: renamed from: о043E043E043E043Eо043E, reason: contains not printable characters */
    public static byte[] m1856043E043E043E043E043E(long j) {
        return ByteBuffer.allocate(8).putLong(j).array();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.seos.access.util.SeosException */
    /* JADX INFO: renamed from: о043E043Eо043Eо043E, reason: contains not printable characters */
    public static C0481 m1857043E043E043E043E(EncryptionAlgorithm encryptionAlgorithm, HashAlgorithm hashAlgorithm, C0080 c0080) throws SeosException {
        KeyDerivationResult keyDerivationResultM1859043E043E043E = m1859043E043E043E(encryptionAlgorithm, hashAlgorithm, c0080);
        return new C0481(encryptionAlgorithm, keyDerivationResultM1859043E043E043E.encryptionKey(), keyDerivationResultM1859043E043E043E.macKey(), m1863043E043E(c0080.m614047C047C047C(), c0080.m613047C047C047C(), encryptionAlgorithm.blockSize()));
    }

    /* JADX INFO: renamed from: о043Eо043Eоо043E, reason: contains not printable characters */
    private byte[] m1858043E043E043E(byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(bArr, 0, bArr.length);
        int iBlockSize = this.f2261047804780478.blockSize();
        if (bArr.length % iBlockSize != 0) {
            iBlockSize -= bArr.length % iBlockSize;
        }
        byte[] bArr2 = new byte[iBlockSize];
        this.f22580478047804780478.addPadding(bArr2, 0);
        byteArrayOutputStream.write(bArr2, 0, iBlockSize);
        return byteArrayOutputStream.toByteArray();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.seos.access.util.SeosException */
    /* JADX INFO: renamed from: о043Eоо043Eо043E, reason: contains not printable characters */
    public static KeyDerivationResult m1859043E043E043E(EncryptionAlgorithm encryptionAlgorithm, HashAlgorithm hashAlgorithm, C0080 c0080) throws SeosException {
        FluentOutputStream fluentOutputStream = new FluentOutputStream();
        byte b = 1;
        while (fluentOutputStream.size() < encryptionAlgorithm.keySize() * 2) {
            byte b2 = (byte) (b + 1);
            byte[] byteArray = new FluentOutputStream().write(f2255047804780478).write(b).write(Arrays.copyOf(c0080.m615047C047C(), encryptionAlgorithm.keySize() / 2)).write(Arrays.copyOf(c0080.m612047C047C047C047C(), encryptionAlgorithm.keySize() / 2)).write(encryptionAlgorithm.algorithmId()).write(encryptionAlgorithm.algorithmId()).write(c0080.m613047C047C047C()).write(c0080.m614047C047C047C()).toByteArray();
            Digest digestM1861043E043E043E = m1861043E043E043E(hashAlgorithm);
            digestM1861043E043E043E.update(byteArray, 0, byteArray.length);
            byte[] bArr = new byte[digestM1861043E043E043E.getDigestSize()];
            digestM1861043E043E043E.doFinal(bArr, 0);
            fluentOutputStream.write(bArr);
            b = b2;
        }
        byte[] byteArray2 = fluentOutputStream.toByteArray();
        return new KeyDerivationResult(new SymmetricKeyBc(encryptionAlgorithm, Arrays.copyOfRange(byteArray2, 0, 16)), new SymmetricKeyBc(encryptionAlgorithm, Arrays.copyOfRange(byteArray2, 16, 32)));
    }

    /* JADX INFO: renamed from: оо043E043Eоо043E, reason: contains not printable characters */
    public static long m1860043E043E043E(byte[] bArr) {
        return ByteBuffer.wrap(bArr).getLong();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.seos.access.util.SeosException */
    /* JADX INFO: renamed from: оо043Eо043Eо043E, reason: contains not printable characters */
    public static Digest m1861043E043E043E(HashAlgorithm hashAlgorithm) throws SeosException {
        int iOrdinal = hashAlgorithm.ordinal();
        if (iOrdinal == 0) {
            return new SHA1Digest();
        }
        if (iOrdinal == 1) {
            return new SHA256Digest();
        }
        throw new SeosException("Hash algorithm not supported: " + hashAlgorithm);
    }

    /* JADX INFO: renamed from: оо043Eоо043E043E, reason: contains not printable characters */
    private boolean m1862043E043E043E() {
        return this.f22590478047804780478 != null;
    }

    /* JADX INFO: renamed from: оооо043Eо043E, reason: contains not printable characters */
    public static byte[] m1863043E043E(byte[] bArr, byte[] bArr2, int i) {
        int i2 = i / 2;
        return new FluentOutputStream().write(Arrays.copyOf(bArr2, i2)).write(Arrays.copyOf(bArr, i2)).toByteArray();
    }

    @Override // p000.InterfaceC0458
    /* JADX INFO: renamed from: о043E043E043E043E043Eо */
    public SessionEstablishmentResult mo1682043E043E043E043E043E() {
        SymmetricKeyPair symmetricKeyPair = this.f22590478047804780478;
        SymmetricKey symmetricKeyEncryptionKey = symmetricKeyPair != null ? symmetricKeyPair.encryptionKey() : null;
        SymmetricKeyPair symmetricKeyPair2 = this.f22590478047804780478;
        return new SessionEstablishmentResult(this.f2261047804780478, new KeyDerivationResult(m1829043E043E043E(), m1828043E043E043E043E(), symmetricKeyEncryptionKey, symmetricKeyPair2 != null ? symmetricKeyPair2.macKey() : null), this.f22600478047804780478);
    }

    /* JADX INFO: renamed from: о043E043E043Eоо043E, reason: contains not printable characters */
    public int m1864043E043E043E043E(EnumC0482 enumC0482) {
        EnumC0482 enumC0483 = EnumC0482.INITIALIZED;
        if (enumC0482 == enumC0483) {
            throw new IllegalArgumentException("Can't go to INITIALIZED state");
        }
        EnumC0482 enumC0484 = this.f22620478;
        if (enumC0484 == enumC0483) {
            return enumC0482 == EnumC0482.RESPONSE ? 2 : 1;
        }
        return enumC0484 == enumC0482 ? 2 : 1;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.seos.access.util.SeosException */
    @Override // p000.InterfaceC0458
    /* JADX INFO: renamed from: о043E043Eооо043E */
    public void mo1683043E043E043E(C0461 c0461, StatusWord statusWord) throws SeosException {
        C0084.m632047C047C047C047C(mo1684043E043E043E043E(c0461.m1712043E()), c0461.m1711043E043E(C0461.EnumC0462.MAC).m1635043E043E043E());
        C0445 c0445M1711043E043E = c0461.m1711043E043E(C0461.EnumC0462.STATUS_WORD);
        StatusWord statusWord2 = c0445M1711043E043E != null ? StatusWord.parse(c0445M1711043E043E.m1635043E043E043E()) : null;
        if (statusWord2 == null || !statusWord2.equals(statusWord)) {
            throw new SeosException(GeneratedOutlineSupport.outline1("Secured status word does not match plain SW, secured: ").append(statusWord2 != null ? statusWord2.toHexString() : "null").append(", plain: ").append(statusWord.toHexString()).toString());
        }
    }

    @Override // p000.InterfaceC0458
    /* JADX INFO: renamed from: о043Eо043E043E043Eо */
    public byte[] mo1684043E043E043E043E(byte[] bArr) {
        m1867043E043E043E043E(m1864043E043E043E043E(EnumC0482.RESPONSE));
        this.f22620478 = EnumC0482.RESPONSE;
        return C0084.m630047C047C047C047C047C(m1827043E043E043E043E(new FluentOutputStream().write(this.f225704780478047804780478).write(m1858043E043E043E(bArr)).toByteArray()));
    }

    /* JADX INFO: renamed from: о043Eо043E043Eо043E, reason: contains not printable characters */
    public EnumC0482 m1865043E043E043E043E() {
        return this.f22620478;
    }

    /* JADX INFO: renamed from: о043Eооо043E043E, reason: contains not printable characters */
    public void m1866043E043E043E(EnumC0482 enumC0482) {
        this.f22620478 = enumC0482;
    }

    @Override // p000.InterfaceC0458
    /* JADX INFO: renamed from: о043Eоооо043E */
    public void mo1686043E043E() {
        this.f225704780478047804780478 = ArrayUtils.copy(this.f22600478047804780478);
        this.f22620478 = EnumC0482.INITIALIZED;
    }

    @Override // p000.InterfaceC0458
    /* JADX INFO: renamed from: оо043E043E043E043Eо */
    public C0461 mo1687043E043E043E043E(ApduCommand apduCommand, byte[] bArr, Byte b) {
        C0445 c0445M1634043E043E = C0445.m1634043E043E(C0461.EnumC0462.CRYPTOGRAM, mo1685043E043E043E(bArr));
        C0445 c0445M1633043E043E = C0445.m1633043E043E(C0461.EnumC0462.LENGTH_EXPECTED);
        C0445 c0445 = new C0445(C0461.EnumC0462.MAC, mo1689043E043E043E(apduCommand.getHeader(), new FluentOutputStream().write(c0445M1634043E043E.m1637043E043E043E()).write(c0445M1633043E043E.m1637043E043E043E()).toByteArray()));
        new Object[]{HexUtils.toHex(bArr), c0445M1634043E043E, c0445};
        return new C0461(c0445M1634043E043E, c0445M1633043E043E, c0445);
    }

    /* JADX INFO: renamed from: оо043E043E043Eо043E, reason: contains not printable characters */
    public void m1867043E043E043E043E(int i) {
        byte[] bArr = this.f225704780478047804780478;
        int length = bArr.length;
        int i2 = length - 8;
        byte[] bArrM1856043E043E043E043E043E = m1856043E043E043E043E043E(m1860043E043E043E(Arrays.copyOfRange(bArr, i2, length)) + ((long) i));
        System.arraycopy(bArrM1856043E043E043E043E043E, 0, this.f225704780478047804780478, i2, bArrM1856043E043E043E043E043E.length);
    }

    @Override // p000.InterfaceC0458
    /* JADX INFO: renamed from: оо043Eооо043E */
    public void mo1688043E043E(SymmetricKeyPair symmetricKeyPair) {
        if (symmetricKeyPair != null) {
            this.f22590478047804780478 = symmetricKeyPair;
        }
    }

    @Override // p000.InterfaceC0458
    /* JADX INFO: renamed from: ооо043E043E043Eо */
    public byte[] mo1689043E043E043E(byte[] bArr, byte[] bArr2) {
        m1867043E043E043E043E(m1864043E043E043E043E(EnumC0482.COMMAND));
        this.f22620478 = EnumC0482.COMMAND;
        return C0084.m630047C047C047C047C047C(m1827043E043E043E043E(new FluentOutputStream().write(this.f225704780478047804780478).write(m1858043E043E043E(bArr)).write(m1858043E043E043E(bArr2)).toByteArray()));
    }

    /* JADX INFO: renamed from: ооо043E043Eо043E, reason: contains not printable characters */
    public byte[] m1868043E043E043E() {
        return ArrayUtils.copy(this.f225704780478047804780478);
    }

    /* JADX INFO: renamed from: ооооо043E043E, reason: contains not printable characters */
    public void m1869043E043E(byte[] bArr) {
        this.f225704780478047804780478 = ArrayUtils.copy(bArr);
    }

    @Override // p000.InterfaceC0458
    /* JADX INFO: renamed from: оооооо043E */
    public void mo1691043E(KekProtected kekProtected) {
        if (m1862043E043E043E()) {
            kekProtected.protect(this.f22590478047804780478);
        }
    }
}
