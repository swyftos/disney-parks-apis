package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public interface ASN1TaggedObjectParser extends ASN1Encodable, InMemoryRepresentable {
    ASN1Encodable getObjectParser(int i, boolean z) throws IOException;

    int getTagNo();
}
