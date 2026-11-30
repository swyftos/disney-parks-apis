package o6;

import android.os.SystemClock;
import android.util.Pair;
import com.google.common.collect.h1;
import h6.q0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class b {
    private final Map<String, Long> a;
    private final Map<Integer, Long> b;
    private final Map<List<Pair<String, Integer>>, p6.b> c;
    private final Random d;

    public b() {
        this(new Random());
    }

    private static <T> void b(T t, long j, Map<T, Long> map) {
        if (map.containsKey(t)) {
            j = Math.max(j, ((Long) q0.i(map.get(t))).longValue());
        }
        map.put(t, Long.valueOf(j));
    }

    private List<p6.b> c(List<p6.b> list) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        h(jElapsedRealtime, this.a);
        h(jElapsedRealtime, this.b);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            p6.b bVar = list.get(i);
            if (!this.a.containsKey(bVar.b) && !this.b.containsKey(Integer.valueOf(bVar.c))) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int d(p6.b bVar, p6.b bVar2) {
        int iCompare = Integer.compare(bVar.c, bVar2.c);
        return iCompare != 0 ? iCompare : bVar.b.compareTo(bVar2.b);
    }

    public static int f(List<p6.b> list) {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < list.size(); i++) {
            hashSet.add(Integer.valueOf(list.get(i).c));
        }
        return hashSet.size();
    }

    private static <T> void h(long j, Map<T, Long> map) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<T, Long> entry : map.entrySet()) {
            if (entry.getValue().longValue() <= j) {
                arrayList.add(entry.getKey());
            }
        }
        for (int i = 0; i < arrayList.size(); i++) {
            map.remove(arrayList.get(i));
        }
    }

    private p6.b k(List<p6.b> list) {
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            i += list.get(i2).d;
        }
        int iNextInt = this.d.nextInt(i);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            p6.b bVar = list.get(i4);
            i3 += bVar.d;
            if (iNextInt < i3) {
                return bVar;
            }
        }
        return (p6.b) h1.i(list);
    }

    public void e(p6.b bVar, long j) {
        long jElapsedRealtime = SystemClock.elapsedRealtime() + j;
        b(bVar.b, jElapsedRealtime, this.a);
        int i = bVar.c;
        if (i != Integer.MIN_VALUE) {
            b(Integer.valueOf(i), jElapsedRealtime, this.b);
        }
    }

    public int g(List<p6.b> list) {
        HashSet hashSet = new HashSet();
        List<p6.b> listC = c(list);
        for (int i = 0; i < listC.size(); i++) {
            hashSet.add(Integer.valueOf(listC.get(i).c));
        }
        return hashSet.size();
    }

    public void i() {
        this.a.clear();
        this.b.clear();
        this.c.clear();
    }

    public p6.b j(List<p6.b> list) {
        List<p6.b> listC = c(list);
        if (listC.size() < 2) {
            return (p6.b) h1.h(listC, (Object) null);
        }
        Collections.sort(listC, new Comparator() { // from class: o6.a
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return b.d((p6.b) obj, (p6.b) obj2);
            }
        });
        ArrayList arrayList = new ArrayList();
        int i = listC.get(0).c;
        for (int i2 = 0; i2 < listC.size(); i2++) {
            p6.b bVar = listC.get(i2);
            if (i != bVar.c) {
                if (arrayList.size() != 1) {
                    break;
                }
                return listC.get(0);
            }
            arrayList.add(new Pair(bVar.b, Integer.valueOf(bVar.d)));
        }
        p6.b bVar2 = this.c.get(arrayList);
        if (bVar2 != null) {
            return bVar2;
        }
        p6.b bVarK = k(listC.subList(0, arrayList.size()));
        this.c.put(arrayList, bVarK);
        return bVarK;
    }

    b(Random random) {
        this.c = new HashMap();
        this.d = random;
        this.a = new HashMap();
        this.b = new HashMap();
    }
}
