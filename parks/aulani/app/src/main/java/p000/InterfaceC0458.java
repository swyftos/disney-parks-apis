package p000;

import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.StatusWord;
import com.assaabloy.seos.access.commands.KekProtected;
import com.assaabloy.seos.access.crypto.SessionEstablishmentResult;
import com.assaabloy.seos.access.crypto.SymmetricKeyPair;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ψψϕψϕψψ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public interface InterfaceC0458 {
    /* JADX INFO: renamed from: о043E043E043E043E043Eо, reason: contains not printable characters */
    SessionEstablishmentResult mo1682043E043E043E043E043E();

    /* JADX INFO: renamed from: о043E043Eооо043E, reason: contains not printable characters */
    void mo1683043E043E043E(C0461 c0461, StatusWord statusWord);

    /* JADX INFO: renamed from: о043Eо043E043E043Eо, reason: contains not printable characters */
    byte[] mo1684043E043E043E043E(byte[] bArr);

    /* JADX INFO: renamed from: о043Eоо043E043Eо, reason: contains not printable characters */
    byte[] mo1685043E043E043E(byte[] bArr);

    /* JADX INFO: renamed from: о043Eоооо043E, reason: contains not printable characters */
    void mo1686043E043E();

    /* JADX INFO: renamed from: оо043E043E043E043Eо, reason: contains not printable characters */
    C0461 mo1687043E043E043E043E(ApduCommand apduCommand, byte[] bArr, Byte b);

    /* JADX INFO: renamed from: оо043Eооо043E, reason: contains not printable characters */
    void mo1688043E043E(SymmetricKeyPair symmetricKeyPair);

    /* JADX INFO: renamed from: ооо043E043E043Eо, reason: contains not printable characters */
    byte[] mo1689043E043E043E(byte[] bArr, byte[] bArr2);

    /* JADX INFO: renamed from: оооо043E043Eо, reason: contains not printable characters */
    byte[] mo1690043E043E(byte[] bArr);

    /* JADX INFO: renamed from: оооооо043E, reason: contains not printable characters */
    void mo1691043E(KekProtected kekProtected);
}
