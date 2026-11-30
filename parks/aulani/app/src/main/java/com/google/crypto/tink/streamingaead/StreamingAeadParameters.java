package com.google.crypto.tink.streamingaead;

import com.google.crypto.tink.Parameters;

/* JADX INFO: loaded from: aulani-dex\classes6.dex */
public abstract class StreamingAeadParameters extends Parameters {
    @Override // com.google.crypto.tink.Parameters
    public final boolean hasIdRequirement() {
        return false;
    }
}
