package com.google.crypto.tink.hybrid;

import com.google.crypto.tink.Configuration;
import com.google.crypto.tink.ConfigurationV0$$ExternalSyntheticLambda15;
import com.google.crypto.tink.ConfigurationV0$$ExternalSyntheticLambda16;
import com.google.crypto.tink.ConfigurationV0$$ExternalSyntheticLambda17;
import com.google.crypto.tink.ConfigurationV0$$ExternalSyntheticLambda18;
import com.google.crypto.tink.HybridDecrypt;
import com.google.crypto.tink.HybridEncrypt;
import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.Key;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.hybrid.internal.HpkeDecrypt;
import com.google.crypto.tink.hybrid.internal.HpkeEncrypt;
import com.google.crypto.tink.internal.InternalConfiguration;
import com.google.crypto.tink.internal.LegacyProtoKey;
import com.google.crypto.tink.internal.MutableSerializationRegistry;
import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.internal.PrimitiveRegistry;
import com.google.crypto.tink.subtle.EciesAeadHkdfHybridDecrypt;
import com.google.crypto.tink.subtle.EciesAeadHkdfHybridEncrypt;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: aulani-dex\classes6.dex */
class HybridConfigurationV0 {
    private static final InternalConfiguration INTERNAL_CONFIGURATION = create();

    private HybridConfigurationV0() {
    }

    private static InternalConfiguration create() {
        try {
            PrimitiveRegistry.Builder builder = PrimitiveRegistry.builder();
            HybridEncryptWrapper.registerToInternalPrimitiveRegistry(builder);
            builder.registerPrimitiveConstructor(PrimitiveConstructor.create(new ConfigurationV0$$ExternalSyntheticLambda15(), EciesPublicKey.class, HybridEncrypt.class));
            builder.registerPrimitiveConstructor(PrimitiveConstructor.create(new ConfigurationV0$$ExternalSyntheticLambda17(), HpkePublicKey.class, HybridEncrypt.class));
            builder.registerPrimitiveConstructor(PrimitiveConstructor.create(new PrimitiveConstructor.PrimitiveConstructionFunction() { // from class: com.google.crypto.tink.hybrid.HybridConfigurationV0$$ExternalSyntheticLambda0
                @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
                public final Object constructPrimitive(Key key) {
                    return HybridConfigurationV0.createHybridEncryptFromLegacyProtoKey((LegacyProtoKey) key);
                }
            }, LegacyProtoKey.class, HybridEncrypt.class));
            HybridDecryptWrapper.registerToInternalPrimitiveRegistry(builder);
            builder.registerPrimitiveConstructor(PrimitiveConstructor.create(new ConfigurationV0$$ExternalSyntheticLambda16(), EciesPrivateKey.class, HybridDecrypt.class));
            builder.registerPrimitiveConstructor(PrimitiveConstructor.create(new ConfigurationV0$$ExternalSyntheticLambda18(), HpkePrivateKey.class, HybridDecrypt.class));
            builder.registerPrimitiveConstructor(PrimitiveConstructor.create(new PrimitiveConstructor.PrimitiveConstructionFunction() { // from class: com.google.crypto.tink.hybrid.HybridConfigurationV0$$ExternalSyntheticLambda1
                @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
                public final Object constructPrimitive(Key key) {
                    return HybridConfigurationV0.createHybridDecryptFromLegacyProtoKey((LegacyProtoKey) key);
                }
            }, LegacyProtoKey.class, HybridDecrypt.class));
            return InternalConfiguration.createFromPrimitiveRegistry(builder.build());
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static HybridEncrypt createHybridEncryptFromLegacyProtoKey(LegacyProtoKey key) throws GeneralSecurityException {
        try {
            Key key2 = MutableSerializationRegistry.globalInstance().parseKey(key.getSerialization(InsecureSecretKeyAccess.get()), InsecureSecretKeyAccess.get());
            if (key2 instanceof EciesPublicKey) {
                return EciesAeadHkdfHybridEncrypt.create((EciesPublicKey) key2);
            }
            if (key2 instanceof HpkePublicKey) {
                return HpkeEncrypt.create((HpkePublicKey) key2);
            }
            throw new GeneralSecurityException("Failed to re-parse LegacyProtoKey for HybridEncrypt: the parsed key type is" + key2.getClass().getName() + ", expected .");
        } catch (GeneralSecurityException e) {
            throw new GeneralSecurityException("Failed to re-parse LegacyProtoKey for HybridEncrypt", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static HybridDecrypt createHybridDecryptFromLegacyProtoKey(LegacyProtoKey key) throws GeneralSecurityException {
        try {
            Key key2 = MutableSerializationRegistry.globalInstance().parseKey(key.getSerialization(InsecureSecretKeyAccess.get()), InsecureSecretKeyAccess.get());
            if (key2 instanceof EciesPrivateKey) {
                return EciesAeadHkdfHybridDecrypt.create((EciesPrivateKey) key2);
            }
            if (key2 instanceof HpkePrivateKey) {
                return HpkeDecrypt.create((HpkePrivateKey) key2);
            }
            throw new GeneralSecurityException("Failed to re-parse LegacyProtoKey for HybridDecrypt: the parsed key type is" + key2.getClass().getName() + ", expected .");
        } catch (GeneralSecurityException e) {
            throw new GeneralSecurityException("Failed to re-parse LegacyProtoKey for HybridDecrypt", e);
        }
    }

    public static Configuration get() throws GeneralSecurityException {
        if (TinkFipsUtil.useOnlyFips()) {
            throw new GeneralSecurityException("Cannot use non-FIPS-compliant HybridConfigurationV0 in FIPS mode");
        }
        return INTERNAL_CONFIGURATION;
    }
}
