package p8;

import com.google.common.base.s;
import g8.k;
import h6.q0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class j implements k {
    private final List<d> a;
    private final long[] b;
    private final long[] c;

    public j(List<d> list) {
        this.a = Collections.unmodifiableList(new ArrayList(list));
        this.b = new long[list.size() * 2];
        for (int i = 0; i < list.size(); i++) {
            d dVar = list.get(i);
            int i2 = i * 2;
            long[] jArr = this.b;
            jArr[i2] = dVar.b;
            jArr[i2 + 1] = dVar.c;
        }
        long[] jArr2 = this.b;
        long[] jArrCopyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.c = jArrCopyOf;
        Arrays.sort(jArrCopyOf);
    }

    @Override // g8.k
    public List<g6.a> getCues(long j) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < this.a.size(); i++) {
            long[] jArr = this.b;
            int i2 = i * 2;
            if (jArr[i2] <= j && j < jArr[i2 + 1]) {
                d dVar = this.a.get(i);
                g6.a aVar = dVar.a;
                if (aVar.e == -3.4028235E38f) {
                    arrayList2.add(dVar);
                } else {
                    arrayList.add(aVar);
                }
            }
        }
        Collections.sort(arrayList2, new Comparator() { // from class: p8.i
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Long.compare(((d) obj).b, ((d) obj2).b);
            }
        });
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            arrayList.add(((d) arrayList2.get(i3)).a.a().h((-1) - i3, 1).a());
        }
        return arrayList;
    }

    @Override // g8.k
    public long getEventTime(int i) {
        s.d(i >= 0);
        s.d(i < this.c.length);
        return this.c[i];
    }

    @Override // g8.k
    public int getEventTimeCount() {
        return this.c.length;
    }

    @Override // g8.k
    public int getNextEventTimeIndex(long j) {
        int iD = q0.d(this.c, j, false, false);
        if (iD < this.c.length) {
            return iD;
        }
        return -1;
    }
}
