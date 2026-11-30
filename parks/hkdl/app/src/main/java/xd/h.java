package xd;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class h {
    private final List<a<de.o, Path>> a;
    private final List<a<Integer, Integer>> b;
    private final List<de.i> c;

    public h(List<de.i> list) {
        this.c = list;
        this.a = new ArrayList(list.size());
        this.b = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            this.a.add(list.get(i).b().j());
            this.b.add(list.get(i).c().j());
        }
    }

    public List<a<de.o, Path>> a() {
        return this.a;
    }

    public List<de.i> b() {
        return this.c;
    }

    public List<a<Integer, Integer>> c() {
        return this.b;
    }
}
