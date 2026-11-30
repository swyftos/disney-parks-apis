package org.bouncycastle.crypto.engines;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public class AESWrapPadEngine extends RFC5649WrapEngine {
    public AESWrapPadEngine() {
        super(AESEngine.newInstance());
    }
}
