package ta0;

import android.os.Bundle;
import java.util.Date;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public abstract class e {

    public static abstract class a {
        public abstract e a();

        public abstract a b(Integer num);

        public abstract a c(Integer num);

        public abstract a d(Integer num);

        public abstract a e(String str);

        public abstract a f(Date date);

        public abstract a g(Integer num);
    }

    public static a d() {
        return new m();
    }

    public static e h(Bundle bundle) {
        a aVarD = d();
        aVarD.c(i(bundle, "age.range.source"));
        aVarD.b(i(bundle, "age.range.lower"));
        aVarD.d(i(bundle, "age.range.upper"));
        aVarD.f(bundle.containsKey("significant.change.approval.date") ? new Date(bundle.getLong("significant.change.approval.date")) : null);
        aVarD.g(i(bundle, "significant.change.status"));
        aVarD.e(bundle.containsKey("install.id") ? bundle.getString("install.id") : null);
        return aVarD.a();
    }

    private static Integer i(Bundle bundle, String str) {
        if (bundle.containsKey(str)) {
            return Integer.valueOf(bundle.getInt(str));
        }
        return null;
    }

    public abstract Integer a();

    public abstract Integer b();

    public abstract Integer c();

    public abstract String e();

    public abstract Date f();

    public abstract Integer g();
}
