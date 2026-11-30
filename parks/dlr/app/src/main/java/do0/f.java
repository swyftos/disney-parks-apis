package do0;

import java.io.IOException;

/* JADX INFO: loaded from: classes34.dex */
@FunctionalInterface
public interface f {
    public static final f a = new f() { // from class: do0.e
        @Override // do0.f
        public final void accept(int i) {
            f.a(i);
        }
    };

    static /* synthetic */ void a(int i) {
    }

    void accept(int i) throws IOException;
}
