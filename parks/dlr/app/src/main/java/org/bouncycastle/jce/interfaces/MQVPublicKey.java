package org.bouncycastle.jce.interfaces;

import java.security.PublicKey;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public interface MQVPublicKey extends PublicKey {
    PublicKey getEphemeralKey();

    PublicKey getStaticKey();
}
