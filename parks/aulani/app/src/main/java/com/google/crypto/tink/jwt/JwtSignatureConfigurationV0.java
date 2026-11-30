package com.google.crypto.tink.jwt;

import com.google.crypto.tink.Configuration;
import com.google.crypto.tink.Key;
import com.google.crypto.tink.PublicKeySign;
import com.google.crypto.tink.PublicKeyVerify;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.internal.InternalConfiguration;
import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.internal.PrimitiveRegistry;
import com.google.crypto.tink.signature.EcdsaParameters;
import com.google.crypto.tink.signature.EcdsaPrivateKey;
import com.google.crypto.tink.signature.EcdsaPublicKey;
import com.google.crypto.tink.subtle.EcdsaSignJce;
import com.google.crypto.tink.subtle.EcdsaVerifyJce;
import com.google.gson.JsonObject;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: aulani-dex\classes6.dex */
class JwtSignatureConfigurationV0 {
    private static final InternalConfiguration INTERNAL_CONFIGURATION = create();
    private static final TinkFipsUtil.AlgorithmFipsCompatibility FIPS = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_REQUIRES_BORINGCRYPTO;

    private JwtSignatureConfigurationV0() {
    }

    private static InternalConfiguration create() {
        try {
            PrimitiveRegistry.Builder builder = PrimitiveRegistry.builder();
            JwtPublicKeySignWrapper.registerToInternalPrimitiveRegistry(builder);
            builder.registerPrimitiveConstructor(PrimitiveConstructor.create(new PrimitiveConstructor.PrimitiveConstructionFunction() { // from class: com.google.crypto.tink.jwt.JwtSignatureConfigurationV0$$ExternalSyntheticLambda1
                @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
                public final Object constructPrimitive(Key key) {
                    return JwtSignatureConfigurationV0.createJwtEcdsaSign((JwtEcdsaPrivateKey) key);
                }
            }, JwtEcdsaPrivateKey.class, JwtPublicKeySign.class));
            JwtPublicKeyVerifyWrapper.registerToInternalPrimitiveRegistry(builder);
            builder.registerPrimitiveConstructor(PrimitiveConstructor.create(new PrimitiveConstructor.PrimitiveConstructionFunction() { // from class: com.google.crypto.tink.jwt.JwtSignatureConfigurationV0$$ExternalSyntheticLambda2
                @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
                public final Object constructPrimitive(Key key) {
                    return JwtSignatureConfigurationV0.createJwtEcdsaVerify((JwtEcdsaPublicKey) key);
                }
            }, JwtEcdsaPublicKey.class, JwtPublicKeyVerify.class));
            return InternalConfiguration.createFromPrimitiveRegistry(builder.build());
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException(e);
        }
    }

    private static EcdsaParameters.CurveType getCurveType(JwtEcdsaParameters parameters) throws GeneralSecurityException {
        if (parameters.getAlgorithm().equals(JwtEcdsaParameters.Algorithm.ES256)) {
            return EcdsaParameters.CurveType.NIST_P256;
        }
        if (parameters.getAlgorithm().equals(JwtEcdsaParameters.Algorithm.ES384)) {
            return EcdsaParameters.CurveType.NIST_P384;
        }
        if (parameters.getAlgorithm().equals(JwtEcdsaParameters.Algorithm.ES512)) {
            return EcdsaParameters.CurveType.NIST_P521;
        }
        throw new GeneralSecurityException("unknown algorithm in parameters: " + parameters);
    }

    private static EcdsaParameters.HashType getHash(JwtEcdsaParameters parameters) throws GeneralSecurityException {
        if (parameters.getAlgorithm().equals(JwtEcdsaParameters.Algorithm.ES256)) {
            return EcdsaParameters.HashType.SHA256;
        }
        if (parameters.getAlgorithm().equals(JwtEcdsaParameters.Algorithm.ES384)) {
            return EcdsaParameters.HashType.SHA384;
        }
        if (parameters.getAlgorithm().equals(JwtEcdsaParameters.Algorithm.ES512)) {
            return EcdsaParameters.HashType.SHA512;
        }
        throw new GeneralSecurityException("unknown algorithm in parameters: " + parameters);
    }

    private static EcdsaPublicKey toEcdsaPublicKey(JwtEcdsaPublicKey publicKey) throws GeneralSecurityException {
        return EcdsaPublicKey.builder().setParameters(EcdsaParameters.builder().setSignatureEncoding(EcdsaParameters.SignatureEncoding.IEEE_P1363).setCurveType(getCurveType(publicKey.getParameters())).setHashType(getHash(publicKey.getParameters())).build()).setPublicPoint(publicKey.getPublicPoint()).build();
    }

    private static EcdsaPrivateKey toEcdsaPrivateKey(JwtEcdsaPrivateKey privateKey) throws GeneralSecurityException {
        return EcdsaPrivateKey.builder().setPublicKey(toEcdsaPublicKey(privateKey.getPublicKey())).setPrivateValue(privateKey.getPrivateValue()).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static JwtPublicKeySign createJwtEcdsaSign(final JwtEcdsaPrivateKey privateKey) throws GeneralSecurityException {
        final PublicKeySign publicKeySignCreate = EcdsaSignJce.create(toEcdsaPrivateKey(privateKey));
        final String standardName = privateKey.getParameters().getAlgorithm().getStandardName();
        return new JwtPublicKeySign() { // from class: com.google.crypto.tink.jwt.JwtSignatureConfigurationV0$$ExternalSyntheticLambda3
            @Override // com.google.crypto.tink.jwt.JwtPublicKeySign
            public final String signAndEncode(RawJwt rawJwt) {
                return JwtSignatureConfigurationV0.lambda$createJwtEcdsaSign$0(standardName, privateKey, publicKeySignCreate, rawJwt);
            }
        };
    }

    static /* synthetic */ String lambda$createJwtEcdsaSign$0(String str, JwtEcdsaPrivateKey jwtEcdsaPrivateKey, PublicKeySign publicKeySign, RawJwt rawJwt) throws GeneralSecurityException {
        String strCreateUnsignedCompact = JwtFormat.createUnsignedCompact(str, jwtEcdsaPrivateKey.getPublicKey().getKid(), rawJwt);
        return JwtFormat.createSignedCompact(strCreateUnsignedCompact, publicKeySign.sign(strCreateUnsignedCompact.getBytes(StandardCharsets.US_ASCII)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static JwtPublicKeyVerify createJwtEcdsaVerify(final JwtEcdsaPublicKey publicKey) throws GeneralSecurityException {
        final PublicKeyVerify publicKeyVerifyCreate = EcdsaVerifyJce.create(toEcdsaPublicKey(publicKey));
        return new JwtPublicKeyVerify() { // from class: com.google.crypto.tink.jwt.JwtSignatureConfigurationV0$$ExternalSyntheticLambda0
            @Override // com.google.crypto.tink.jwt.JwtPublicKeyVerify
            public final VerifiedJwt verifyAndDecode(String str, JwtValidator jwtValidator) {
                return JwtSignatureConfigurationV0.lambda$createJwtEcdsaVerify$1(publicKeyVerifyCreate, publicKey, str, jwtValidator);
            }
        };
    }

    static /* synthetic */ VerifiedJwt lambda$createJwtEcdsaVerify$1(PublicKeyVerify publicKeyVerify, JwtEcdsaPublicKey jwtEcdsaPublicKey, String str, JwtValidator jwtValidator) throws GeneralSecurityException {
        JwtFormat.Parts partsSplitSignedCompact = JwtFormat.splitSignedCompact(str);
        publicKeyVerify.verify(partsSplitSignedCompact.signatureOrMac, partsSplitSignedCompact.unsignedCompact.getBytes(StandardCharsets.US_ASCII));
        JsonObject json = JsonUtil.parseJson(partsSplitSignedCompact.header);
        JwtFormat.validateHeader(json, jwtEcdsaPublicKey.getParameters().getAlgorithm().getStandardName(), jwtEcdsaPublicKey.getKid(), jwtEcdsaPublicKey.getParameters().allowKidAbsent());
        return jwtValidator.validate(RawJwt.fromJsonPayload(JwtFormat.getTypeHeader(json), partsSplitSignedCompact.payload));
    }

    public static Configuration get() throws GeneralSecurityException {
        if (!FIPS.isCompatible()) {
            throw new GeneralSecurityException("Cannot use JwtSignatureConfigurationV0, as BoringCrypto module is needed for FIPS compatibility");
        }
        return INTERNAL_CONFIGURATION;
    }
}
