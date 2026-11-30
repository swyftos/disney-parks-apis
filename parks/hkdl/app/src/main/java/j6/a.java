package j6;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class a {
    public final long a;
    public final int b;
    public final List<j> c;
    public final List<e> d;
    public final List<e> e;
    public final List<e> f;

    public a(long j, int i, List<j> list, List<e> list2, List<e> list3, List<e> list4) {
        this.a = j;
        this.b = i;
        this.c = Collections.unmodifiableList(list);
        this.d = Collections.unmodifiableList(list2);
        this.e = Collections.unmodifiableList(list3);
        this.f = Collections.unmodifiableList(list4);
    }
}
