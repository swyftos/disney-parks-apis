package org.bouncycastle.tsp.ers;

import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.operator.DigestCalculator;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
public abstract class ERSCachingData implements ERSData {
    private Map preCalcs = new HashMap();

    protected abstract byte[] calculateHash(DigestCalculator digestCalculator);

    @Override // org.bouncycastle.tsp.ers.ERSData
    public byte[] getHash(DigestCalculator digestCalculator) {
        AlgorithmIdentifier algorithmIdentifier = digestCalculator.getAlgorithmIdentifier();
        if (this.preCalcs.containsKey(algorithmIdentifier)) {
            return (byte[]) this.preCalcs.get(algorithmIdentifier);
        }
        byte[] bArrCalculateHash = calculateHash(digestCalculator);
        this.preCalcs.put(algorithmIdentifier, bArrCalculateHash);
        return bArrCalculateHash;
    }
}
