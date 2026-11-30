package in;

import com.google.common.base.k;
import com.google.common.base.l;
import com.google.common.base.u;
import com.google.common.base.y;
import com.google.common.collect.g0;
import com.google.common.collect.q1;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes35.dex */
public class c {
    private static final int BUILDER_SIZE = 50;
    private String constraints;
    public final String name;
    private final List<in.a> columns = q1.i();
    private final List<String> indexFields = q1.i();

    class a implements k<in.a, String> {
        a() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String apply(in.a aVar) {
            return aVar.a() + " " + aVar.b();
        }
    }

    c(String str) {
        this.name = str;
    }

    public static String c(List<in.a> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        return l.k(",").f(g0.q(list).k(u.j()).y(new a()));
    }

    protected in.a a(String str, String str2) {
        in.a aVar = new in.a(this.name, str, str2, this.columns.size() + 1);
        this.columns.add(aVar);
        return aVar;
    }

    protected void b(in.a... aVarArr) {
        StringBuilder sb = new StringBuilder(aVarArr[0].a());
        for (int i = 1; i < aVarArr.length; i++) {
            sb.append(',');
            sb.append(aVarArr[i].a());
        }
        this.indexFields.add(sb.toString());
    }

    public List<String> d() {
        ArrayList arrayList = new ArrayList();
        for (String str : this.indexFields) {
            arrayList.add(String.format("CREATE INDEX %s ON %s(%s);", "index_" + this.name + "_on_" + str.replace(",", "_"), this.name, str));
        }
        return arrayList;
    }

    public String e() {
        StringBuilder sb = new StringBuilder(BUILDER_SIZE);
        sb.append("CREATE TABLE IF NOT EXISTS ");
        sb.append(this.name);
        sb.append("(_id INTEGER PRIMARY KEY AUTOINCREMENT,");
        sb.append(c(this.columns));
        if (!y.b(this.constraints)) {
            sb.append(',');
            sb.append(this.constraints);
        }
        sb.append(')');
        return sb.toString();
    }

    c(String str, String str2) {
        this.name = str;
        this.constraints = str2;
    }
}
