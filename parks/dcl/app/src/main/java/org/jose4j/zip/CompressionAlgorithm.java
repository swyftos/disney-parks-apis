package org.jose4j.zip;

import org.jose4j.jwa.Algorithm;
import org.jose4j.lang.JoseException;

/* JADX INFO: loaded from: classes7.dex */
public interface CompressionAlgorithm extends Algorithm {
    byte[] decompress(byte[] bArr) throws JoseException;
}
