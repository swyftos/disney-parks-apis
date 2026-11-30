package qm;

import com.google.common.collect.n1;
import com.google.common.collect.v0;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class b {
    public final int version;
    private final List<c> tables = n1.i();
    private final List<String> indexes = n1.i();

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
        return v0.r(this.indexes);
    }

    public List<c> d() {
        return v0.r(this.tables);
    }
}
