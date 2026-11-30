package ee;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes24.dex */
public class h {
    private final List<a<ke.o, Path>> a;
    private final List<a<Integer, Integer>> b;
    private final List<ke.i> c;

    public h(List<ke.i> list) {
        this.c = list;
        this.a = new ArrayList(list.size());
        this.b = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            this.a.add(list.get(i).b().a());
            this.b.add(list.get(i).c().a());
        }
    }

    public List<a<ke.o, Path>> a() {
        return this.a;
    }

    public List<ke.i> b() {
        return this.c;
    }

    public List<a<Integer, Integer>> c() {
        return this.b;
    }
}
