package p125j6;

import C5.c;
import C5.d;
import C5.g;
import C5.q;
import android.content.Context;

/* JADX INFO: compiled from: LibraryVersionComponent.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class h {

    /* JADX INFO: compiled from: LibraryVersionComponent.java */
    public interface a<T> {
        String a(T t10);
    }

    public static c<?> b(String str, String str2) {
        return c.l(f.a(str, str2), f.class);
    }

    public static c<?> c(final String str, final a<Context> aVar) {
        return c.m(f.class).b(q.l(Context.class)).f(new g() { // from class: j6.g
            @Override // C5.g
            public final Object a(d dVar) {
                return f.a(str, aVar.a((Context) dVar.a(Context.class)));
            }
        }).d();
    }
}
