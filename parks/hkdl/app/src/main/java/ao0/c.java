package ao0;

import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@FunctionalInterface
public interface c<T> {
    public static final c<?> a = new c() { // from class: ao0.b
        @Override // ao0.c
        public final void accept(Object obj) {
            c.a(obj);
        }
    };

    static /* synthetic */ void a(Object obj) {
    }

    static <T> c<T> b() {
        return (c<T>) a;
    }

    void accept(T t) throws IOException;
}
