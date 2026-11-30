package org.bouncycastle.crypto.prng;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public interface EntropySource {
    int entropySize();

    byte[] getEntropy();

    boolean isPredictionResistant();
}
