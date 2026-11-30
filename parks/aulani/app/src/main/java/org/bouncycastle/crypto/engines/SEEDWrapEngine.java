package org.bouncycastle.crypto.engines;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public class SEEDWrapEngine extends RFC3394WrapEngine {
    public SEEDWrapEngine() {
        super(new SEEDEngine());
    }
}
