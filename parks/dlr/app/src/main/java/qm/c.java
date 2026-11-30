package qm;

import com.google.common.base.k;
import com.google.common.base.l;
import com.google.common.base.u;
import com.google.common.base.y;
import com.google.common.collect.e0;
import com.google.common.collect.n1;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class c {
    private static final int BUILDER_SIZE = 50;
    private String constraints;
    public final String name;
    private final List<qm.a> columns = n1.i();
    private final List<String> indexFields = n1.i();

    class a implements k<qm.a, String> {
        a() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String apply(qm.a aVar) {
            return aVar.a() + " " + aVar.b();
        }
    }

    c(String str) {
        this.name = str;
    }

    public static String c(List<qm.a> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        return l.k(",").f(e0.p(list).k(u.j()).y(new a()));
    }

    protected qm.a a(String str, String str2) {
        qm.a aVar = new qm.a(this.name, str, str2, this.columns.size() + 1);
        this.columns.add(aVar);
        return aVar;
    }

    protected void b(qm.a... aVarArr) {
        StringBuilder sb = new StringBuilder(aVarArr[0].a());
        for (int i = 1; i < aVarArr.length; i++) {
            sb.append(AbstractJsonLexerKt.COMMA);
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
            sb.append(AbstractJsonLexerKt.COMMA);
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
