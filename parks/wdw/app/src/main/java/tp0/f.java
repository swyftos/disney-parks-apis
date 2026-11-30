package tp0;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
@FunctionalInterface
public interface f {
    public static final f a = new f() { // from class: tp0.e
        @Override // tp0.f
        public final void accept(int i) {
            f.a(i);
        }
    };

    static /* synthetic */ void a(int i) {
    }

    void accept(int i) throws IOException;
}
