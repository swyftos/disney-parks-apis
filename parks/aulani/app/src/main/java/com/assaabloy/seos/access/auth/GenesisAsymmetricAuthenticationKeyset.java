package com.assaabloy.seos.access.auth;

import com.assaabloy.seos.access.crypto.EccKeyPair;
import com.assaabloy.seos.access.crypto.EccPrivateKey;
import com.assaabloy.seos.access.crypto.EccPublicKey;
import com.assaabloy.seos.access.domain.AkeCertificate;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class GenesisAsymmetricAuthenticationKeyset extends AsymmetricAuthenticationKeysetImpl {
    private static final byte AKE_GENESIS_KEYREF = -1;

    public GenesisAsymmetricAuthenticationKeyset(boolean z, EccPrivateKey eccPrivateKey, EccPublicKey eccPublicKey, EccKeyPair eccKeyPair, EccKeyPair eccKeyPair2) {
        super(AKE_GENESIS_KEYREF, z, eccPrivateKey, eccPublicKey, eccKeyPair, eccKeyPair2);
    }

    public GenesisAsymmetricAuthenticationKeyset(boolean z, AkeCertificate akeCertificate, EccPublicKey eccPublicKey, EccKeyPair eccKeyPair, EccKeyPair eccKeyPair2) {
        super(AKE_GENESIS_KEYREF, z, akeCertificate, eccPublicKey, eccKeyPair, eccKeyPair2);
    }
}
