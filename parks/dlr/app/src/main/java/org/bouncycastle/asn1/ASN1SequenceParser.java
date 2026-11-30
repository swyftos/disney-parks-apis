package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public interface ASN1SequenceParser extends ASN1Encodable, InMemoryRepresentable {
    ASN1Encodable readObject() throws IOException;
}
