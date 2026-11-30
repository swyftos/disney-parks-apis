package com.couchbase.lite;

import com.couchbase.lite.internal.utils.Preconditions;

/* JADX INFO: compiled from: VectorEncoding.java */
/* JADX INFO: loaded from: classes3.dex */
final class ProductVectorEncoding extends VectorEncoding {
    private final long bits;
    private final long subquantizers;

    ProductVectorEncoding(long j, long j2) {
        Preconditions.assertUInt32(j, "subquantizers");
        if (j < 2) {
            throw new IllegalArgumentException("Subquantizers must be >= 2: " + j);
        }
        this.subquantizers = j;
        if (4 > j2 || j2 > 12) {
            throw new IllegalArgumentException("Bits must be 4 <= bits <= 12: " + j2);
        }
        this.bits = j2;
    }

    @Override // com.couchbase.lite.VectorEncoding
    int getTypeCode() {
        return VectorEncoding.EncodingType.PQ.getCode();
    }

    @Override // com.couchbase.lite.VectorEncoding
    long getSubQuantizers() {
        return this.subquantizers;
    }

    @Override // com.couchbase.lite.VectorEncoding
    long getBits() {
        return this.bits;
    }

    public int hashCode() {
        return (int) ((this.bits * 37) + this.subquantizers);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductVectorEncoding)) {
            return false;
        }
        ProductVectorEncoding productVectorEncoding = (ProductVectorEncoding) obj;
        return productVectorEncoding.bits == this.bits && productVectorEncoding.subquantizers == this.subquantizers;
    }
}
