package com.assaabloy.mobilekeys.api.securesession;

import java.io.Closeable;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public interface SeosSecureSession extends Closeable {

    public interface PublicKeyPair {
        byte[] otherPublicKey();

        byte[] selfPublicKey();
    }

    PublicKeyPair getPublicKeys();

    boolean isOpen();

    byte[] read(long j) throws SecureSessionException;

    void write(byte[] bArr) throws SecureSessionException;
}
