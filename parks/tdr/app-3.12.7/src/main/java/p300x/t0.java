package p300x;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: SurfaceCombination.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<u0> f60074a = new ArrayList();

    private static void b(List<int[]> list, int i10, int[] iArr, int i11) {
        if (i11 >= iArr.length) {
            list.add((int[]) iArr.clone());
            return;
        }
        for (int i12 = 0; i12 < i10; i12++) {
            int i13 = 0;
            while (true) {
                if (i13 >= i11) {
                    iArr[i11] = i12;
                    b(list, i10, iArr, i11 + 1);
                    break;
                } else if (i12 == iArr[i13]) {
                    break;
                } else {
                    i13++;
                }
            }
        }
    }

    private List<int[]> c(int i10) {
        ArrayList arrayList = new ArrayList();
        b(arrayList, i10, new int[i10], 0);
        return arrayList;
    }

    public boolean a(u0 u0Var) {
        return this.f60074a.add(u0Var);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0079  */
    /* JADX WARN: Code duplicated, block: B:27:0x007e A[RETURN] */
    public List<u0> d(List<u0> list) {
        int i10;
        boolean zG;
        if (list.isEmpty()) {
            return new ArrayList();
        }
        if (list.size() != this.f60074a.size()) {
            return null;
        }
        List<int[]> listC = c(this.f60074a.size());
        u0[] u0VarArr = new u0[list.size()];
        Iterator<int[]> it = listC.iterator();
        do {
            i10 = 0;
            if (it.hasNext()) {
                int[] next = it.next();
                zG = true;
                while (i10 < this.f60074a.size()) {
                    if (next[i10] < list.size()) {
                        zG &= this.f60074a.get(i10).g(list.get(next[i10]));
                        if (!zG) {
                            break;
                        }
                        u0VarArr[next[i10]] = this.f60074a.get(i10);
                    }
                    i10++;
                }
            }
            if (i10 != 0) {
                return Arrays.asList(u0VarArr);
            }
            return null;
        } while (!zG);
        i10 = 1;
        if (i10 != 0) {
            return Arrays.asList(u0VarArr);
        }
        return null;
    }
}
