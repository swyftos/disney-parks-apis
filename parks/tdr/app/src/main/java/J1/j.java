package J1;

import B1.k;
import N0.C0574a;
import N0.G;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: WebvttSubtitle.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class j implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<d> f1418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f1419b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long[] f1420c;

    public j(List<d> list) {
        this.f1418a = Collections.unmodifiableList(new ArrayList(list));
        this.f1419b = new long[list.size() * 2];
        for (int i5 = 0; i5 < list.size(); i5++) {
            d dVar = list.get(i5);
            int i6 = i5 * 2;
            long[] jArr = this.f1419b;
            jArr[i6] = dVar.f1389b;
            jArr[i6 + 1] = dVar.f1390c;
        }
        long[] jArr2 = this.f1419b;
        long[] jArrCopyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.f1420c = jArrCopyOf;
        Arrays.sort(jArrCopyOf);
    }

    @Override // B1.k
    public int a(long j5) {
        int iD = G.d(this.f1420c, j5, false, false);
        if (iD < this.f1420c.length) {
            return iD;
        }
        return -1;
    }

    @Override // B1.k
    public List<M0.a> b(long j5) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i5 = 0; i5 < this.f1418a.size(); i5++) {
            long[] jArr = this.f1419b;
            int i6 = i5 * 2;
            if (jArr[i6] <= j5 && j5 < jArr[i6 + 1]) {
                d dVar = this.f1418a.get(i5);
                M0.a aVar = dVar.f1388a;
                if (aVar.f2793e == -3.4028235E38f) {
                    arrayList2.add(dVar);
                } else {
                    arrayList.add(aVar);
                }
            }
        }
        Collections.sort(arrayList2, new Comparator() { // from class: J1.i
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Long.compare(((d) obj).f1389b, ((d) obj2).f1389b);
            }
        });
        for (int i7 = 0; i7 < arrayList2.size(); i7++) {
            arrayList.add(((d) arrayList2.get(i7)).f1388a.a().h((-1) - i7, 1).a());
        }
        return arrayList;
    }

    @Override // B1.k
    public long g(int i5) {
        C0574a.a(i5 >= 0);
        C0574a.a(i5 < this.f1420c.length);
        return this.f1420c[i5];
    }

    @Override // B1.k
    public int i() {
        return this.f1420c.length;
    }
}
