package org.jose4j.jca;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class ProviderContext {
    private Context suppliedKeyProviderContext = new Context();
    private Context generalProviderContext = new Context();

    public Context getSuppliedKeyProviderContext() {
        return this.suppliedKeyProviderContext;
    }

    public Context getGeneralProviderContext() {
        return this.generalProviderContext;
    }

    public class Context {
        private String cipherProvider;
        private String generalProvider;
        private String keyAgreementProvider;
        private String keyFactoryProvider;
        private String macProvider;
        private String messageDigestProvider;
        private String signatureProvider;

        public Context() {
        }

        public String getKeyAgreementProvider() {
            return select(this.keyAgreementProvider);
        }

        public String getCipherProvider() {
            return select(this.cipherProvider);
        }

        public String getSignatureProvider() {
            return select(this.signatureProvider);
        }

        public String getMacProvider() {
            return select(this.macProvider);
        }

        public String getMessageDigestProvider() {
            return select(this.messageDigestProvider);
        }

        public String getKeyFactoryProvider() {
            return select(this.keyFactoryProvider);
        }

        private String select(String str) {
            return str == null ? this.generalProvider : str;
        }
    }
}
