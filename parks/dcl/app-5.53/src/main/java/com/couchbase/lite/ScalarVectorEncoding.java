package com.couchbase.lite;

/* JADX INFO: compiled from: VectorEncoding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
final class ScalarVectorEncoding extends VectorEncoding {
    private final VectorEncoding.ScalarQuantizerType type;

    ScalarVectorEncoding(VectorEncoding.ScalarQuantizerType scalarQuantizerType) {
        this.type = scalarQuantizerType;
    }

    @Override // com.couchbase.lite.VectorEncoding
    int getTypeCode() {
        return VectorEncoding.EncodingType.SQ.getCode();
    }

    @Override // com.couchbase.lite.VectorEncoding
    long getBits() {
        return this.type.getBits();
    }

    public int hashCode() {
        return (int) getBits();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ScalarVectorEncoding) && ((ScalarVectorEncoding) obj).getBits() == getBits();
    }
}
