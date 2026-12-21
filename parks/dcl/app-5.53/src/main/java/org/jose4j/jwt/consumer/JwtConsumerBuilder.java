package org.jose4j.jwt.consumer;

import java.security.Key;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.jose4j.jca.ProviderContext;
import org.jose4j.jwa.AlgorithmConstraints;
import org.jose4j.keys.resolvers.DecryptionKeyResolver;
import org.jose4j.keys.resolvers.VerificationKeyResolver;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class JwtConsumerBuilder {
    private AudValidator audValidator;
    private String expectedSubject;
    private IssValidator issValidator;
    private AlgorithmConstraints jweAlgorithmConstraints;
    private AlgorithmConstraints jweContentEncryptionAlgorithmConstraints;
    private ProviderContext jweProviderContext;
    private AlgorithmConstraints jwsAlgorithmConstraints;
    private ProviderContext jwsProviderContext;
    private boolean liberalContentTypeHandling;
    private boolean relaxDecryptionKeyValidation;
    private boolean relaxVerificationKeyValidation;
    private boolean requireEncryption;
    private boolean requireIntegrity;
    private boolean requireJti;
    private boolean requireSubject;
    private boolean skipDefaultAudienceValidation;
    private boolean skipVerificationKeyResolutionOnNone;
    private VerificationKeyResolver verificationKeyResolver = new SimpleKeyResolver(null);
    private DecryptionKeyResolver decryptionKeyResolver = new SimpleKeyResolver(null);
    private NumericDateValidator dateClaimsValidator = new NumericDateValidator();
    private List<ErrorCodeValidator> customValidators = new ArrayList();
    private boolean requireSignature = true;
    private boolean skipSignatureVerification = false;
    private boolean skipAllValidators = false;
    private boolean skipAllDefaultValidators = false;

    public JwtConsumerBuilder setJwsAlgorithmConstraints(AlgorithmConstraints algorithmConstraints) {
        this.jwsAlgorithmConstraints = algorithmConstraints;
        return this;
    }

    public JwtConsumerBuilder setVerificationKey(Key key) {
        return setVerificationKeyResolver(new SimpleKeyResolver(key));
    }

    public JwtConsumerBuilder setVerificationKeyResolver(VerificationKeyResolver verificationKeyResolver) {
        this.verificationKeyResolver = verificationKeyResolver;
        return this;
    }

    public JwtConsumerBuilder setAllowedClockSkewInSeconds(int i) {
        this.dateClaimsValidator.setAllowedClockSkewSeconds(i);
        return this;
    }

    public JwtConsumer build() {
        ArrayList arrayList = new ArrayList();
        if (!this.skipAllValidators) {
            if (!this.skipAllDefaultValidators) {
                if (!this.skipDefaultAudienceValidation) {
                    if (this.audValidator == null) {
                        this.audValidator = new AudValidator(Collections.EMPTY_SET, false);
                    }
                    arrayList.add(this.audValidator);
                }
                if (this.issValidator == null) {
                    this.issValidator = new IssValidator(null, false);
                }
                arrayList.add(this.issValidator);
                arrayList.add(this.dateClaimsValidator);
                arrayList.add(this.expectedSubject == null ? new SubValidator(this.requireSubject) : new SubValidator(this.expectedSubject));
                arrayList.add(new JtiValidator(this.requireJti));
            }
            arrayList.addAll(this.customValidators);
        }
        JwtConsumer jwtConsumer = new JwtConsumer();
        jwtConsumer.setValidators(arrayList);
        jwtConsumer.setVerificationKeyResolver(this.verificationKeyResolver);
        jwtConsumer.setDecryptionKeyResolver(this.decryptionKeyResolver);
        jwtConsumer.setJwsAlgorithmConstraints(this.jwsAlgorithmConstraints);
        jwtConsumer.setJweAlgorithmConstraints(this.jweAlgorithmConstraints);
        jwtConsumer.setJweContentEncryptionAlgorithmConstraints(this.jweContentEncryptionAlgorithmConstraints);
        jwtConsumer.setRequireSignature(this.requireSignature);
        jwtConsumer.setRequireEncryption(this.requireEncryption);
        jwtConsumer.setRequireIntegrity(this.requireIntegrity);
        jwtConsumer.setLiberalContentTypeHandling(this.liberalContentTypeHandling);
        jwtConsumer.setSkipSignatureVerification(this.skipSignatureVerification);
        jwtConsumer.setSkipVerificationKeyResolutionOnNone(this.skipVerificationKeyResolutionOnNone);
        jwtConsumer.setRelaxVerificationKeyValidation(this.relaxVerificationKeyValidation);
        jwtConsumer.setRelaxDecryptionKeyValidation(this.relaxDecryptionKeyValidation);
        jwtConsumer.setJwsCustomizer(null);
        jwtConsumer.setJweCustomizer(null);
        jwtConsumer.setJwsProviderContext(this.jwsProviderContext);
        jwtConsumer.setJweProviderContext(this.jweProviderContext);
        return jwtConsumer;
    }
}
