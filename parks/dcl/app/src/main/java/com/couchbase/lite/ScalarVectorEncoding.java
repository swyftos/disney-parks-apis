package com.couchbase.lite;

/* JADX INFO: compiled from: VectorEncoding.java */
/* JADX INFO: loaded from: classes3.dex */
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
