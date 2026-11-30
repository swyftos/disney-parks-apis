package com.couchbase.lite;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
final class NoneVectorEncoding extends VectorEncoding {
    NoneVectorEncoding() {
    }

    public boolean equals(Object obj) {
        return this == obj || (obj instanceof NoneVectorEncoding);
    }

    @Override // com.couchbase.lite.VectorEncoding
    long getBits() {
        return 0L;
    }

    @Override // com.couchbase.lite.VectorEncoding
    int getTypeCode() {
        return VectorEncoding.EncodingType.NONE.getCode();
    }

    public int hashCode() {
        return 1;
    }
}
