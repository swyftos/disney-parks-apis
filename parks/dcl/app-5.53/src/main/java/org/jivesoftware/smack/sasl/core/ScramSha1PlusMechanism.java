package org.jivesoftware.smack.sasl.core;

import org.jivesoftware.smack.sasl.SASLMechanism;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class ScramSha1PlusMechanism extends ScramPlusMechanism {
    public static final String NAME = new ScramSha1PlusMechanism().getName();

    @Override // org.jivesoftware.smack.sasl.SASLMechanism
    public int getPriority() {
        return 100;
    }

    public ScramSha1PlusMechanism() {
        super(SCRAMSHA1Mechanism.SHA_1_SCRAM_HMAC);
    }

    @Override // org.jivesoftware.smack.sasl.SASLMechanism
    protected SASLMechanism newInstance() {
        return new ScramSha1PlusMechanism();
    }
}
