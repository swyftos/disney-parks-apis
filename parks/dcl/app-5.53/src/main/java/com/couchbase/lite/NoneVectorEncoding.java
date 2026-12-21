package com.couchbase.lite;

/* JADX INFO: compiled from: VectorEncoding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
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
