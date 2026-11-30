package org.bouncycastle.pqc.crypto.lms;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public interface LMSContextBasedVerifier {
    LMSContext generateLMSContext(byte[] bArr);

    boolean verify(LMSContext lMSContext);
}
