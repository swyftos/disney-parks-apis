package org.bouncycastle.crypto.prng;

import org.bouncycastle.crypto.prng.drbg.SP80090DRBG;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
interface DRBGProvider {
    SP80090DRBG get(EntropySource entropySource);
}
