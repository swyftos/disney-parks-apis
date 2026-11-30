package com.couchbase.lite;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
final class ScalarVectorEncoding extends VectorEncoding {
    private final VectorEncoding.ScalarQuantizerType type;

    ScalarVectorEncoding(VectorEncoding.ScalarQuantizerType scalarQuantizerType) {
        this.type = scalarQuantizerType;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ScalarVectorEncoding) && ((ScalarVectorEncoding) obj).getBits() == getBits();
    }

    @Override // com.couchbase.lite.VectorEncoding
    long getBits() {
        return this.type.getBits();
    }

    @Override // com.couchbase.lite.VectorEncoding
    int getTypeCode() {
        return VectorEncoding.EncodingType.SQ.getCode();
    }

    public int hashCode() {
        return (int) getBits();
    }
}
