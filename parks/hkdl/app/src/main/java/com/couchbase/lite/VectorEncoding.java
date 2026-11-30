package com.couchbase.lite;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public abstract class VectorEncoding {

    enum EncodingType {
        NONE(1),
        PQ(2),
        SQ(3);

        private final int code;

        EncodingType(int i) {
            this.code = i;
        }

        int getCode() {
            return this.code;
        }
    }

    public enum ScalarQuantizerType {
        SQ4(4),
        SQ6(6),
        SQ8(8);

        private final long bits;

        ScalarQuantizerType(long j) {
            this.bits = j;
        }

        long getBits() {
            return this.bits;
        }
    }

    VectorEncoding() {
    }

    public static VectorEncoding none() {
        return new NoneVectorEncoding();
    }

    public static VectorEncoding productQuantizer(long j, long j2) {
        return new ProductVectorEncoding(j, j2);
    }

    public static VectorEncoding scalarQuantizer(ScalarQuantizerType scalarQuantizerType) {
        return new ScalarVectorEncoding(scalarQuantizerType);
    }

    abstract long getBits();

    long getSubQuantizers() {
        return 0L;
    }

    abstract int getTypeCode();
}
