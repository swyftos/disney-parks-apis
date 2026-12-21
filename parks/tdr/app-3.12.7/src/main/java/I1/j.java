package I1;

import A1.k;
import M0.C1466a;
import M0.G;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: WebvttSubtitle.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class j implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<d> f2721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f2722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long[] f2723c;

    public j(List<d> list) {
        this.f2721a = Collections.unmodifiableList(new ArrayList(list));
        this.f2722b = new long[list.size() * 2];
        for (int i10 = 0; i10 < list.size(); i10++) {
            d dVar = list.get(i10);
            int i11 = i10 * 2;
            long[] jArr = this.f2722b;
            jArr[i11] = dVar.f2692b;
            jArr[i11 + 1] = dVar.f2693c;
        }
        long[] jArr2 = this.f2722b;
        long[] jArrCopyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.f2723c = jArrCopyOf;
        Arrays.sort(jArrCopyOf);
    }

    @Override // A1.k
    public int a(long j10) {
        int iD = G.d(this.f2723c, j10, false, false);
        if (iD < this.f2723c.length) {
            return iD;
        }
        return -1;
    }

    @Override // A1.k
    public List<L0.a> b(long j10) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i10 = 0; i10 < this.f2721a.size(); i10++) {
            long[] jArr = this.f2722b;
            int i11 = i10 * 2;
            if (jArr[i11] <= j10 && j10 < jArr[i11 + 1]) {
                d dVar = this.f2721a.get(i10);
                L0.a aVar = dVar.f2691a;
                if (aVar.f5116e == -3.4028235E38f) {
                    arrayList2.add(dVar);
                } else {
                    arrayList.add(aVar);
                }
            }
        }
        Collections.sort(arrayList2, new Comparator() { // from class: I1.i
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Long.compare(((d) obj).f2692b, ((d) obj2).f2692b);
            }
        });
        for (int i12 = 0; i12 < arrayList2.size(); i12++) {
            arrayList.add(((d) arrayList2.get(i12)).f2691a.a().h((-1) - i12, 1).a());
        }
        return arrayList;
    }

    @Override // A1.k
    public long g(int i10) {
        C1466a.a(i10 >= 0);
        C1466a.a(i10 < this.f2723c.length);
        return this.f2723c[i10];
    }

    @Override // A1.k
    public int i() {
        return this.f2723c.length;
    }
}
