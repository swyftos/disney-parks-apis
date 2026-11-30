package org.bouncycastle.crypto.engines;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public class ARIAWrapPadEngine extends RFC5649WrapEngine {
    public ARIAWrapPadEngine() {
        super(new ARIAEngine());
    }
}
