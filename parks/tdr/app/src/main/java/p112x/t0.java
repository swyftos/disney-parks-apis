package p112x;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: SurfaceCombination.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<u0> f21279a = new ArrayList();

    private static void b(List<int[]> list, int i5, int[] iArr, int i6) {
        if (i6 >= iArr.length) {
            list.add((int[]) iArr.clone());
            return;
        }
        for (int i7 = 0; i7 < i5; i7++) {
            int i8 = 0;
            while (true) {
                if (i8 >= i6) {
                    iArr[i6] = i7;
                    b(list, i5, iArr, i6 + 1);
                    break;
                } else if (i7 == iArr[i8]) {
                    break;
                } else {
                    i8++;
                }
            }
        }
    }

    private List<int[]> c(int i5) {
        ArrayList arrayList = new ArrayList();
        b(arrayList, i5, new int[i5], 0);
        return arrayList;
    }

    public boolean a(u0 u0Var) {
        return this.f21279a.add(u0Var);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0079  */
    /* JADX WARN: Code duplicated, block: B:27:0x007e A[RETURN] */
    public List<u0> d(List<u0> list) {
        int i5;
        boolean zG;
        if (list.isEmpty()) {
            return new ArrayList();
        }
        if (list.size() != this.f21279a.size()) {
            return null;
        }
        List<int[]> listC = c(this.f21279a.size());
        u0[] u0VarArr = new u0[list.size()];
        Iterator<int[]> it = listC.iterator();
        do {
            i5 = 0;
            if (it.hasNext()) {
                int[] next = it.next();
                zG = true;
                while (i5 < this.f21279a.size()) {
                    if (next[i5] < list.size()) {
                        zG &= this.f21279a.get(i5).g(list.get(next[i5]));
                        if (!zG) {
                            break;
                        }
                        u0VarArr[next[i5]] = this.f21279a.get(i5);
                    }
                    i5++;
                }
            }
            if (i5 != 0) {
                return Arrays.asList(u0VarArr);
            }
            return null;
        } while (!zG);
        i5 = 1;
        if (i5 != 0) {
            return Arrays.asList(u0VarArr);
        }
        return null;
    }
}
