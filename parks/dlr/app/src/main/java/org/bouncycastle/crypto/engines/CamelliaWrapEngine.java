package org.bouncycastle.crypto.engines;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public class CamelliaWrapEngine extends RFC3394WrapEngine {
    public CamelliaWrapEngine() {
        super(new CamelliaEngine());
    }
}
