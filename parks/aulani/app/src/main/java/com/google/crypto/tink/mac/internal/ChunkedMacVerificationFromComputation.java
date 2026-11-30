package com.google.crypto.tink.mac.internal;

import com.google.crypto.tink.mac.ChunkedMacComputation;
import com.google.crypto.tink.mac.ChunkedMacVerification;
import com.google.crypto.tink.util.Bytes;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: aulani-dex\classes6.dex */
final class ChunkedMacVerificationFromComputation implements ChunkedMacVerification {
    private final ChunkedMacComputation macComputation;
    private final Bytes tag;

    private ChunkedMacVerificationFromComputation(ChunkedMacComputation macComputation, byte[] tag) {
        this.macComputation = macComputation;
        this.tag = Bytes.copyFrom(tag);
    }

    @Override // com.google.crypto.tink.mac.ChunkedMacVerification
    public void update(ByteBuffer data) throws GeneralSecurityException {
        this.macComputation.update(data);
    }

    @Override // com.google.crypto.tink.mac.ChunkedMacVerification
    public void verifyMac() throws GeneralSecurityException {
        if (!this.tag.equals(Bytes.copyFrom(this.macComputation.computeMac()))) {
            throw new GeneralSecurityException("invalid MAC");
        }
    }

    static ChunkedMacVerification create(ChunkedMacComputation macComputation, byte[] tag) {
        return new ChunkedMacVerificationFromComputation(macComputation, tag);
    }
}
