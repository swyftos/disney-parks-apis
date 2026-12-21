package p300x;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: MultiValueSet.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class Z<C> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Set<C> f59963a = new HashSet();

    public void a(List<C> list) {
        this.f59963a.addAll(list);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public abstract Z<C> clone();

    public List<C> c() {
        return Collections.unmodifiableList(new ArrayList(this.f59963a));
    }
}
