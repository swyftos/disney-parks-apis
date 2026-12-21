package org.bouncycastle.oer.its;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes6.dex */
public class Certificate {
    private final CertificateBase certificateBase;

    public static class Builder {
        private CertificateBase certificateBase;

        public Certificate createCertificate() {
            return new Certificate(this.certificateBase);
        }

        public Builder setCertificateBase(CertificateBase certificateBase) {
            this.certificateBase = certificateBase;
            return this;
        }
    }

    public Certificate(CertificateBase certificateBase) {
        this.certificateBase = certificateBase;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static Certificate getInstance(Object obj) {
        return obj instanceof Certificate ? (Certificate) obj : new Builder().setCertificateBase(CertificateBase.getInstance(obj)).createCertificate();
    }

    public CertificateBase getCertificateBase() {
        return this.certificateBase;
    }
}
