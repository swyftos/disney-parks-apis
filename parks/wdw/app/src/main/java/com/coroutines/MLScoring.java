package com.coroutines;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/inmobile/MLScoring;", "", "results", "", "Lcom/inmobile/MLScoringResults;", "(Ljava/util/List;)V", "getResults", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class MLScoring {

    /* JADX INFO: renamed from: т04420442тт0442т, reason: contains not printable characters */
    public static int f71044204420442 = 1;

    /* JADX INFO: renamed from: т0442ттт0442т, reason: contains not printable characters */
    public static int f7204420442 = 65;

    /* JADX INFO: renamed from: тт0442тт0442т, reason: contains not printable characters */
    public static int f7304420442 = 0;

    /* JADX INFO: renamed from: ттт0442т0442т, reason: contains not printable characters */
    public static int f7404420442 = 2;

    @NotNull
    private final List<MLScoringResults> results;

    public MLScoring(@NotNull List<MLScoringResults> list) {
        Intrinsics.checkNotNullParameter(list, "results");
        this.results = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MLScoring copy$default(MLScoring mLScoring, List list, int i, Object obj) {
        int i2 = f7204420442;
        int i3 = (f71044204420442 + i2) * i2;
        int i4 = f7404420442;
        if ((i2 * (m48404420442() + i2)) % f7404420442 != 0) {
            f7204420442 = m482044204420442();
            f7304420442 = 67;
        }
        if (i3 % i4 != f7304420442) {
            f7204420442 = 48;
            f7304420442 = 94;
        }
        if ((i & 1) != 0) {
            list = mLScoring.results;
        }
        return mLScoring.copy(list);
    }

    /* JADX INFO: renamed from: т044204420442т0442т, reason: contains not printable characters */
    public static int m4810442044204420442() {
        return 2;
    }

    /* JADX INFO: renamed from: т0442т0442т0442т, reason: contains not printable characters */
    public static int m482044204420442() {
        return 67;
    }

    /* JADX INFO: renamed from: тт04420442т0442т, reason: contains not printable characters */
    public static int m483044204420442() {
        return 0;
    }

    /* JADX INFO: renamed from: тттт04420442т, reason: contains not printable characters */
    public static int m48404420442() {
        return 1;
    }

    @NotNull
    public final List<MLScoringResults> component1() {
        if (((f7204420442 + m48404420442()) * f7204420442) % f7404420442 != f7304420442) {
            f7204420442 = 54;
            f7304420442 = m482044204420442();
        }
        return this.results;
    }

    @NotNull
    public final MLScoring copy(@NotNull List<MLScoringResults> results) {
        Intrinsics.checkNotNullParameter(results, "results");
        MLScoring mLScoring = new MLScoring(results);
        if (((f7204420442 + m48404420442()) * f7204420442) % f7404420442 != f7304420442) {
            f7204420442 = m482044204420442();
            f7304420442 = m482044204420442();
            int i = f7204420442;
            if ((i * (f71044204420442 + i)) % f7404420442 != 0) {
                f7204420442 = 31;
                f7304420442 = 6;
            }
        }
        return mLScoring;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MLScoring)) {
            return false;
        }
        boolean zAreEqual = Intrinsics.areEqual(this.results, ((MLScoring) other).results);
        if (((m482044204420442() + f71044204420442) * m482044204420442()) % f7404420442 != f7304420442) {
            f7204420442 = m482044204420442();
            f7304420442 = m482044204420442();
        }
        if (zAreEqual) {
            return true;
        }
        int i = f7204420442;
        if (((f71044204420442 + i) * i) % f7404420442 != f7304420442) {
            f7204420442 = m482044204420442();
            f7304420442 = m482044204420442();
        }
        return false;
    }

    @NotNull
    public final List<MLScoringResults> getResults() {
        int i = f7204420442;
        if (((f71044204420442 + i) * i) % f7404420442 != f7304420442) {
            f7204420442 = 40;
            f7304420442 = m482044204420442();
            if (((m482044204420442() + f71044204420442) * m482044204420442()) % m4810442044204420442() != m483044204420442()) {
                f7204420442 = m482044204420442();
                f7304420442 = m482044204420442();
            }
        }
        return this.results;
    }

    public int hashCode() {
        int i = f7204420442;
        if (((f71044204420442 + i) * i) % m4810442044204420442() != f7304420442) {
            f7204420442 = m482044204420442();
            f7304420442 = m482044204420442();
            int i2 = f7204420442;
            if (((f71044204420442 + i2) * i2) % f7404420442 != m483044204420442()) {
                f7204420442 = 3;
                f7304420442 = m482044204420442();
            }
        }
        return this.results.hashCode();
    }

    @NotNull
    public String toString() {
        return "MLScoring(results=" + this.results + ")";
    }
}
