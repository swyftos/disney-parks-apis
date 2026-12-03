package p112x;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: MultiValueSet.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class Z<C> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Set<C> f21168a = new HashSet();

    public void a(List<C> list) {
        this.f21168a.addAll(list);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public abstract Z<C> clone();

    public List<C> c() {
        return Collections.unmodifiableList(new ArrayList(this.f21168a));
    }
}
