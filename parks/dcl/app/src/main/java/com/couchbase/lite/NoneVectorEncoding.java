package com.couchbase.lite;

/* JADX INFO: compiled from: VectorEncoding.java */
/* JADX INFO: loaded from: classes3.dex */
final class NoneVectorEncoding extends VectorEncoding {
    @Override // com.couchbase.lite.VectorEncoding
    long getBits() {
        return 0L;
    }

    public int hashCode() {
        return 1;
    }

    NoneVectorEncoding() {
    }

    @Override // com.couchbase.lite.VectorEncoding
    int getTypeCode() {
        return VectorEncoding.EncodingType.NONE.getCode();
    }

    public boolean equals(Object obj) {
        return this == obj || (obj instanceof NoneVectorEncoding);
    }
}
