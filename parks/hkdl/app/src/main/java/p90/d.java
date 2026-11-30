package p90;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class d {
    private static final d c = new a().a();
    private final String a;
    private final List<c> b;

    public static final class a {
        private String a = "";
        private List<c> b = new ArrayList();

        a() {
        }

        public d a() {
            return new d(this.a, Collections.unmodifiableList(this.b));
        }

        public a b(List<c> list) {
            this.b = list;
            return this;
        }

        public a c(String str) {
            this.a = str;
            return this;
        }
    }

    d(String str, List<c> list) {
        this.a = str;
        this.b = list;
    }

    public static a c() {
        return new a();
    }

    @oc0.d(tag = 2)
    public List<c> a() {
        return this.b;
    }

    @oc0.d(tag = 1)
    public String b() {
        return this.a;
    }
}
