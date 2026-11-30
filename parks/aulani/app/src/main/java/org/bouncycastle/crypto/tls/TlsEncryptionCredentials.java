package org.bouncycastle.crypto.tls;

import java.io.IOException;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public interface TlsEncryptionCredentials extends TlsCredentials {
    byte[] decryptPreMasterSecret(byte[] bArr) throws IOException;
}
