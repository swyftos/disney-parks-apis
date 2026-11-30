package com.assaabloy.seos.access.internal.b;

import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.StatusWord;
import com.assaabloy.seos.access.commands.KekProtected;
import com.assaabloy.seos.access.crypto.SessionEstablishmentResult;
import com.assaabloy.seos.access.crypto.SymmetricKeyPair;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public interface o {
    SessionEstablishmentResult a();

    void a(KekProtected kekProtected);

    byte[] a(byte[] bArr);

    f b(ApduCommand apduCommand, byte[] bArr);

    void b(f fVar, StatusWord statusWord);

    byte[] b(byte[] bArr);

    void c();

    byte[] c(byte[] bArr);

    void d(SymmetricKeyPair symmetricKeyPair);

    byte[] d(byte[] bArr);

    byte[] d(byte[] bArr, byte[] bArr2);

    void e();

    byte[] g(byte[] bArr);
}
