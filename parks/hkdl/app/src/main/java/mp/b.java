package mp;

import com.google.common.collect.j0;
import com.google.common.collect.u0;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class b {
    public final int version;
    private final List<c> tables = u0.h();
    private final List<String> indexes = u0.h();

    public b(int i) {
        this.version = i;
    }

    protected void a(List<String> list) {
        this.indexes.addAll(list);
    }

    protected <T extends c> T b(T t) {
        this.tables.add(t);
        return t;
    }

    public List<String> c() {
        return j0.q(this.indexes);
    }

    public List<c> d() {
        return j0.q(this.tables);
    }
}
