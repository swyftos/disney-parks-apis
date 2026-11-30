package ac0;

import android.content.Context;
import gb0.q;

/* JADX INFO: loaded from: classes7.dex */
public class h {

    public interface a<T> {
        String a(T t);
    }

    public static gb0.c<?> b(String str, String str2) {
        return gb0.c.l(f.a(str, str2), f.class);
    }

    public static gb0.c<?> c(final String str, final a<Context> aVar) {
        return gb0.c.m(f.class).b(q.k(Context.class)).e(new gb0.g() { // from class: ac0.g
            @Override // gb0.g
            public final Object a(gb0.d dVar) {
                return f.a(str, aVar.a((Context) dVar.get(Context.class)));
            }
        }).d();
    }
}
