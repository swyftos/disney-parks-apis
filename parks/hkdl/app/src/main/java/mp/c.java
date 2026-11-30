package mp;

import com.google.common.base.h;
import com.google.common.base.i;
import com.google.common.base.r;
import com.google.common.base.v;
import com.google.common.collect.u0;
import com.google.common.collect.x;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class c {
    private String constraints;
    public final String name;
    private final List<mp.a> columns = u0.h();
    private final List<String> indexFields = u0.h();

    class a implements h<mp.a, String> {
        a() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String apply(mp.a aVar) {
            return aVar.a() + " " + aVar.b();
        }
    }

    c(String str) {
        this.name = str;
    }

    public static String c(List<mp.a> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        return i.i(",").e(x.m(list).i(r.h()).r(new a()));
    }

    protected mp.a a(String str, String str2) {
        mp.a aVar = new mp.a(this.name, str, str2, this.columns.size() + 1);
        this.columns.add(aVar);
        return aVar;
    }

    protected void b(mp.a... aVarArr) {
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
        StringBuilder sb = new StringBuilder(50);
        sb.append("CREATE TABLE IF NOT EXISTS ");
        sb.append(this.name);
        sb.append("(_id INTEGER PRIMARY KEY AUTOINCREMENT,");
        sb.append(c(this.columns));
        if (!v.b(this.constraints)) {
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
