package p254t5;

import java.io.Serializable;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: Predicates.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class o {

    /* JADX INFO: compiled from: Predicates.java */
    private static class b<T> implements n<T>, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<? extends n<? super T>> f51862a;

        @Override // p254t5.n
        public boolean apply(T t10) {
            for (int i10 = 0; i10 < this.f51862a.size(); i10++) {
                if (!this.f51862a.get(i10).apply(t10)) {
                    return false;
                }
            }
            return true;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return this.f51862a.equals(((b) obj).f51862a);
            }
            return false;
        }

        public int hashCode() {
            return this.f51862a.hashCode() + 306654252;
        }

        public String toString() {
            return o.d("and", this.f51862a);
        }

        private b(List<? extends n<? super T>> list) {
            this.f51862a = list;
        }
    }

    public static <T> n<T> b(n<? super T> nVar, n<? super T> nVar2) {
        return new b(c((n) m.j(nVar), (n) m.j(nVar2)));
    }

    private static <T> List<n<? super T>> c(n<? super T> nVar, n<? super T> nVar2) {
        return Arrays.asList(nVar, nVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String d(String str, Iterable<?> iterable) {
        StringBuilder sb2 = new StringBuilder("Predicates.");
        sb2.append(str);
        sb2.append('(');
        boolean z10 = true;
        for (Object obj : iterable) {
            if (!z10) {
                sb2.append(',');
            }
            sb2.append(obj);
            z10 = false;
        }
        sb2.append(')');
        return sb2.toString();
    }
}
