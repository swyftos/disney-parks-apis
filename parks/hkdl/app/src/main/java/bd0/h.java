package bd0;

import android.content.Context;
import hc0.q;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public class h {

    public interface a<T> {
        String a(T t);
    }

    public static hc0.c<?> b(String str, String str2) {
        return hc0.c.l(f.a(str, str2), f.class);
    }

    public static hc0.c<?> c(final String str, final a<Context> aVar) {
        return hc0.c.m(f.class).b(q.k(Context.class)).e(new hc0.g() { // from class: bd0.g
            @Override // hc0.g
            public final Object a(hc0.d dVar) {
                return f.a(str, aVar.a((Context) dVar.get(Context.class)));
            }
        }).d();
    }
}
