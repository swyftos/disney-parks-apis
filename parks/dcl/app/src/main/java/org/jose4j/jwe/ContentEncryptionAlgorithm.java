package org.jose4j.jwe;

import org.jose4j.jca.ProviderContext;
import org.jose4j.jwa.Algorithm;
import org.jose4j.jwx.Headers;
import org.jose4j.lang.JoseException;

/* JADX INFO: loaded from: classes7.dex */
public interface ContentEncryptionAlgorithm extends Algorithm {
    byte[] decrypt(ContentEncryptionParts contentEncryptionParts, byte[] bArr, byte[] bArr2, Headers headers, ProviderContext providerContext) throws JoseException;

    ContentEncryptionKeyDescriptor getContentEncryptionKeyDescriptor();
}
