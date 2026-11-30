package in;

import com.google.common.collect.q1;
import com.google.common.collect.y0;
import java.util.List;

/* JADX INFO: loaded from: classes35.dex */
public class b {
    public final int version;
    private final List<c> tables = q1.i();
    private final List<String> indexes = q1.i();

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
        return y0.s(this.indexes);
    }

    public List<c> d() {
        return y0.s(this.tables);
    }
}
