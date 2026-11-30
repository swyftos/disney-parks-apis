package org.bouncycastle.crypto.engines;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public class AESWrapPadEngine extends RFC5649WrapEngine {
    public AESWrapPadEngine() {
        super(new AESEngine());
    }
}
