package org.bouncycastle.crypto.engines;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public class SEEDWrapEngine extends RFC3394WrapEngine {
    public SEEDWrapEngine() {
        super(new SEEDEngine());
    }
}
