package org.bouncycastle.crypto.engines;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public class AESWrapEngine extends RFC3394WrapEngine {
    public AESWrapEngine() {
        super(new AESEngine());
    }

    public AESWrapEngine(boolean z) {
        super(new AESEngine(), z);
    }
}
