package p000;

import com.assaabloy.seos.access.crypto.EncryptionAlgorithm;
import com.assaabloy.seos.access.crypto.HashAlgorithm;
import com.assaabloy.seos.access.crypto.SessionEstablishmentResult;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ήςήςςςς, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class C0101 {
    private C0101() {
    }

    /* JADX INFO: renamed from: Ѽ047CѼѼ047C047C047C, reason: contains not printable characters */
    public static InterfaceC0458 m686047C047C047C047C(SessionEstablishmentResult sessionEstablishmentResult) {
        return new C0481(sessionEstablishmentResult.encryptionAlgorithm(), sessionEstablishmentResult.derivationResult().encryptionKey(), sessionEstablishmentResult.derivationResult().macKey(), sessionEstablishmentResult.derivationResult().kekEncryptionKey(), sessionEstablishmentResult.derivationResult().kekMacKey(), sessionEstablishmentResult.sendSequenceCounter());
    }

    /* JADX INFO: renamed from: ѼѼѼѼ047C047C047C, reason: contains not printable characters */
    public static InterfaceC0458 m687047C047C047C(EncryptionAlgorithm encryptionAlgorithm, HashAlgorithm hashAlgorithm, C0080 c0080) {
        return C0481.m1857043E043E043E043E(encryptionAlgorithm, hashAlgorithm, c0080);
    }
}
