package org.jivesoftware.smackx.ox.crypto;

import org.jivesoftware.smackx.ox.element.OpenPgpElement;
import org.pgpainless.decryption_verification.OpenPgpMetadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class OpenPgpElementAndMetadata {
    private final OpenPgpElement element;
    private final OpenPgpMetadata metadata;

    public OpenPgpElementAndMetadata(OpenPgpElement openPgpElement, OpenPgpMetadata openPgpMetadata) {
        this.element = openPgpElement;
        this.metadata = openPgpMetadata;
    }

    public OpenPgpElement getElement() {
        return this.element;
    }

    public OpenPgpMetadata getMetadata() {
        return this.metadata;
    }
}
