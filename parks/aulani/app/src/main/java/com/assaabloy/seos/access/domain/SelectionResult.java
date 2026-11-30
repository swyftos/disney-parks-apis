package com.assaabloy.seos.access.domain;

import com.android.tools.r8.GeneratedOutlineSupport;
import com.assaabloy.seos.access.crypto.EncryptionAlgorithm;
import com.assaabloy.seos.access.crypto.HashAlgorithm;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class SelectionResult {
    private final Diversifier diversifier;
    private final EncryptionAlgorithm encryptionAlgorithm;
    private final HashAlgorithm hashAlgorithm;
    private final Oid selectedAdf;

    public SelectionResult(EncryptionAlgorithm encryptionAlgorithm, HashAlgorithm hashAlgorithm, Oid oid, Diversifier diversifier) {
        this.selectedAdf = oid;
        this.diversifier = diversifier;
        this.hashAlgorithm = hashAlgorithm;
        this.encryptionAlgorithm = encryptionAlgorithm;
    }

    public AlgorithmInfo algorithmInfo() {
        return new AlgorithmInfo(this.encryptionAlgorithm, this.hashAlgorithm);
    }

    public Diversifier diversifier() {
        return this.diversifier;
    }

    public EncryptionAlgorithm encryptionAlgorithm() {
        return this.encryptionAlgorithm;
    }

    public HashAlgorithm hashAlgorithm() {
        return this.hashAlgorithm;
    }

    public Oid selectedAdf() {
        return this.selectedAdf;
    }

    public String toString() {
        return GeneratedOutlineSupport.outline1("SelectionResult{hashAlgorithm=").append(this.hashAlgorithm).append(", encryptionAlgorithm=").append(this.encryptionAlgorithm).append(", selectedAdf=").append(this.selectedAdf).append(", diversifier=").append(this.diversifier).append('}').toString();
    }
}
