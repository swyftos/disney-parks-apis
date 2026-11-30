package com.coroutines;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/inmobile/MLScoring;", MMEConstants.EMPTY, "results", MMEConstants.EMPTY, "Lcom/inmobile/MLScoringResults;", "(Ljava/util/List;)V", "getResults", "()Ljava/util/List;", "component1", "copy", "equals", MMEConstants.EMPTY, "other", "hashCode", MMEConstants.EMPTY, "toString", MMEConstants.EMPTY, "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
public final /* data */ class MLScoring {

    /* JADX INFO: renamed from: т04420442тт0442т, reason: contains not printable characters */
    public static int f30044204420442 = 1;

    /* JADX INFO: renamed from: т0442ттт0442т, reason: contains not printable characters */
    public static int f3104420442 = 65;

    /* JADX INFO: renamed from: тт0442тт0442т, reason: contains not printable characters */
    public static int f3204420442 = 0;

    /* JADX INFO: renamed from: ттт0442т0442т, reason: contains not printable characters */
    public static int f3304420442 = 2;
    private final List<MLScoringResults> results;

    public MLScoring(List<MLScoringResults> list) {
        Intrinsics.checkNotNullParameter(list, "results");
        this.results = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MLScoring copy$default(MLScoring mLScoring, List list, int i, Object obj) {
        int i2 = f3104420442;
        int i3 = (f30044204420442 + i2) * i2;
        int i4 = f3304420442;
        if ((i2 * (m4604420442() + i2)) % f3304420442 != 0) {
            f3104420442 = m44044204420442();
            f3204420442 = 67;
        }
        if (i3 % i4 != f3204420442) {
            f3104420442 = 48;
            f3204420442 = 94;
        }
        if ((i & 1) != 0) {
            list = mLScoring.results;
        }
        return mLScoring.copy(list);
    }

    /* JADX INFO: renamed from: т044204420442т0442т, reason: contains not printable characters */
    public static int m430442044204420442() {
        return 2;
    }

    /* JADX INFO: renamed from: т0442т0442т0442т, reason: contains not printable characters */
    public static int m44044204420442() {
        return 67;
    }

    /* JADX INFO: renamed from: тт04420442т0442т, reason: contains not printable characters */
    public static int m45044204420442() {
        return 0;
    }

    /* JADX INFO: renamed from: тттт04420442т, reason: contains not printable characters */
    public static int m4604420442() {
        return 1;
    }

    public final List<MLScoringResults> component1() {
        if (((f3104420442 + m4604420442()) * f3104420442) % f3304420442 != f3204420442) {
            f3104420442 = 54;
            f3204420442 = m44044204420442();
        }
        return this.results;
    }

    public final MLScoring copy(List<MLScoringResults> results) {
        Intrinsics.checkNotNullParameter(results, "results");
        MLScoring mLScoring = new MLScoring(results);
        if (((f3104420442 + m4604420442()) * f3104420442) % f3304420442 != f3204420442) {
            f3104420442 = m44044204420442();
            f3204420442 = m44044204420442();
            int i = f3104420442;
            if ((i * (f30044204420442 + i)) % f3304420442 != 0) {
                f3104420442 = 31;
                f3204420442 = 6;
            }
        }
        return mLScoring;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MLScoring)) {
            return false;
        }
        boolean zAreEqual = Intrinsics.areEqual(this.results, ((MLScoring) other).results);
        if (((m44044204420442() + f30044204420442) * m44044204420442()) % f3304420442 != f3204420442) {
            f3104420442 = m44044204420442();
            f3204420442 = m44044204420442();
        }
        if (zAreEqual) {
            return true;
        }
        int i = f3104420442;
        if (((f30044204420442 + i) * i) % f3304420442 != f3204420442) {
            f3104420442 = m44044204420442();
            f3204420442 = m44044204420442();
        }
        return false;
    }

    public final List<MLScoringResults> getResults() {
        int i = f3104420442;
        if (((f30044204420442 + i) * i) % f3304420442 != f3204420442) {
            f3104420442 = 40;
            f3204420442 = m44044204420442();
            if (((m44044204420442() + f30044204420442) * m44044204420442()) % m430442044204420442() != m45044204420442()) {
                f3104420442 = m44044204420442();
                f3204420442 = m44044204420442();
            }
        }
        return this.results;
    }

    public int hashCode() {
        int i = f3104420442;
        if (((f30044204420442 + i) * i) % m430442044204420442() != f3204420442) {
            f3104420442 = m44044204420442();
            f3204420442 = m44044204420442();
            int i2 = f3104420442;
            if (((f30044204420442 + i2) * i2) % f3304420442 != m45044204420442()) {
                f3104420442 = 3;
                f3204420442 = m44044204420442();
            }
        }
        return this.results.hashCode();
    }

    public String toString() {
        return "MLScoring(results=" + this.results + ")";
    }
}
