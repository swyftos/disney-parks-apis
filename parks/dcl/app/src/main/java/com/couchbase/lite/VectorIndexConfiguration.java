package com.couchbase.lite;

import com.couchbase.lite.internal.core.C4Collection;
import com.couchbase.lite.internal.utils.Preconditions;
import com.threatmetrix.TrustDefender.kxxkkk;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes3.dex */
public final class VectorIndexConfiguration extends IndexConfiguration {
    private VectorEncoding encoding;
    private boolean isLazy;
    private long maxTrainingSize;
    private DistanceMetric metric;
    private long minTrainingSize;
    private final long numCentroids;
    private final long numDimensions;
    private long numProbes;

    public enum DistanceMetric {
        EUCLIDEAN_SQUARED("EUCLIDEAN_SQUARED", 1),
        COSINE("COSINE", 2),
        EUCLIDEAN("EUCLIDEAN", 3),
        DOT("DOT", 4);

        private final int code;
        private final String name;

        DistanceMetric(String str, int i) {
            this.name = str;
            this.code = i;
        }

        public String getSQLName() {
            return this.name;
        }

        int getCode() {
            return this.code;
        }
    }

    public VectorIndexConfiguration(String str, long j, long j2) {
        super(str);
        this.encoding = VectorEncoding.scalarQuantizer(Defaults.VectorIndex.ENCODING);
        this.metric = Defaults.VectorIndex.DISTANCE_METRIC;
        this.minTrainingSize = 0L;
        this.maxTrainingSize = 0L;
        this.numProbes = 0L;
        this.isLazy = false;
        if (2 > j || j > kxxkkk.f2050b0410041004100410) {
            throw new IllegalArgumentException("Dimensions must be 2 <= dimensions <= 4096: " + j);
        }
        if (1 > j2 || j2 > 64000) {
            throw new IllegalArgumentException("Centroids must be 1 <= centroids <= 64000: " + j2);
        }
        this.numDimensions = j;
        this.numCentroids = j2;
    }

    public String getExpression() {
        return getExpressions().get(0);
    }

    public long getDimensions() {
        return this.numDimensions;
    }

    public long getCentroids() {
        return this.numCentroids;
    }

    public VectorEncoding getEncoding() {
        return this.encoding;
    }

    public VectorIndexConfiguration setEncoding(VectorEncoding vectorEncoding) {
        this.encoding = (VectorEncoding) Preconditions.assertNotNull(vectorEncoding, "encoding");
        return this;
    }

    public DistanceMetric getMetric() {
        return this.metric;
    }

    public VectorIndexConfiguration setMetric(DistanceMetric distanceMetric) {
        this.metric = (DistanceMetric) Preconditions.assertNotNull(distanceMetric, "metric");
        return this;
    }

    public long getMinTrainingSize() {
        return this.minTrainingSize;
    }

    public VectorIndexConfiguration setMinTrainingSize(long j) {
        this.minTrainingSize = Preconditions.assertUInt32(j, "min training size");
        return this;
    }

    public long getMaxTrainingSize() {
        return this.maxTrainingSize;
    }

    public VectorIndexConfiguration setMaxTrainingSize(long j) {
        this.maxTrainingSize = Preconditions.assertUInt32(j, "max training size");
        return this;
    }

    public long getNumProbes() {
        return this.numProbes;
    }

    public VectorIndexConfiguration setNumProbes(long j) {
        this.numProbes = Preconditions.assertUInt32(j, "num probes");
        return this;
    }

    public boolean isLazy() {
        return this.isLazy;
    }

    public VectorIndexConfiguration setLazy(boolean z) {
        this.isLazy = z;
        return this;
    }

    public String toString() {
        return "VectorIndexConfiguration{" + this.numDimensions + ", " + this.numCentroids + ", " + this.encoding + ", " + this.metric + ", " + this.isLazy + ", " + this.minTrainingSize + ", " + this.maxTrainingSize + ", " + this.numProbes + ", " + this.isLazy + AbstractJsonLexerKt.END_OBJ;
    }

    @Override // com.couchbase.lite.AbstractIndex
    void createIndex(String str, C4Collection c4Collection) throws Exception {
        long j = this.maxTrainingSize;
        if (j != 0 && this.minTrainingSize > j) {
            throw new IllegalArgumentException("Attempt to create a Vector Index with minTrainingSize > maxTrainingSize: " + this.minTrainingSize + ", " + this.maxTrainingSize);
        }
        long subQuantizers = this.encoding.getSubQuantizers();
        if (subQuantizers != 0 && this.numDimensions % subQuantizers != 0) {
            throw new IllegalArgumentException("Dimensions must be an integer multiple of subquantizers: " + this.numDimensions + ", " + subQuantizers);
        }
        c4Collection.createVectorIndex(str, getIndexSpec(), this.numDimensions, this.metric.getCode(), this.numCentroids, this.encoding.getTypeCode(), subQuantizers, this.encoding.getBits(), this.minTrainingSize, this.maxTrainingSize, this.numProbes, this.isLazy);
    }
}
