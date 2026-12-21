package p267u5;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: renamed from: u5.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CompoundOrdering.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C5168n<T> extends L<T> implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Comparator<? super T>[] f55218a;

    C5168n(Comparator<? super T> comparator, Comparator<? super T> comparator2) {
        this.f55218a = new Comparator[]{comparator, comparator2};
    }

    @Override // p267u5.L, java.util.Comparator
    public int compare(T t10, T t11) {
        int i10 = 0;
        while (true) {
            Comparator<? super T>[] comparatorArr = this.f55218a;
            if (i10 >= comparatorArr.length) {
                return 0;
            }
            int iCompare = comparatorArr[i10].compare(t10, t11);
            if (iCompare != 0) {
                return iCompare;
            }
            i10++;
        }
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C5168n) {
            return Arrays.equals(this.f55218a, ((C5168n) obj).f55218a);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f55218a);
    }

    public String toString() {
        return "Ordering.compound(" + Arrays.toString(this.f55218a) + ")";
    }
}
