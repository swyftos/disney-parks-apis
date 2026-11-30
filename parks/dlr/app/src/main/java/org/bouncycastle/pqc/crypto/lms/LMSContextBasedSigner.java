package org.bouncycastle.pqc.crypto.lms;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public interface LMSContextBasedSigner {
    LMSContext generateLMSContext();

    byte[] generateSignature(LMSContext lMSContext);

    long getUsagesRemaining();
}
