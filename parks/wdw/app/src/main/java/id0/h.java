package id0;

import android.content.Context;
import oc0.q;

/* JADX INFO: loaded from: classes35.dex */
public class h {

    public interface a<T> {
        String a(T t);
    }

    public static oc0.c<?> b(String str, String str2) {
        return oc0.c.l(f.a(str, str2), f.class);
    }

    public static oc0.c<?> c(final String str, final a<Context> aVar) {
        return oc0.c.m(f.class).b(q.j(Context.class)).e(new oc0.g() { // from class: id0.g
            @Override // oc0.g
            public final Object a(oc0.d dVar) {
                return f.a(str, aVar.a((Context) dVar.get(Context.class)));
            }
        }).d();
    }
}
