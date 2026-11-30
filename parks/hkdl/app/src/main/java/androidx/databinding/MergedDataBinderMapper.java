package androidx.databinding;

import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class MergedDataBinderMapper extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Set<Class<? extends a>> f7681a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<a> f7682b = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<String> f7683c = new CopyOnWriteArrayList();

    public void b(a aVar) {
        if (this.f7681a.add((Class<? extends a>) aVar.getClass())) {
            this.f7682b.add(aVar);
            Iterator<a> it = aVar.a().iterator();
            while (it.hasNext()) {
                b(it.next());
            }
        }
    }
}
