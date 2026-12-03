package p035m6;

import F5.c;
import F5.d;
import F5.g;
import F5.q;
import android.content.Context;

/* JADX INFO: compiled from: LibraryVersionComponent.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class h {

    /* JADX INFO: compiled from: LibraryVersionComponent.java */
    public interface a<T> {
        String a(T t);
    }

    public static c<?> b(String str, String str2) {
        return c.l(f.a(str, str2), f.class);
    }

    public static c<?> c(final String str, final a<Context> aVar) {
        return c.m(f.class).b(q.l(Context.class)).f(new g() { // from class: m6.g
            @Override // F5.g
            public final Object a(d dVar) {
                return f.a(str, aVar.a((Context) dVar.a(Context.class)));
            }
        }).d();
    }
}
