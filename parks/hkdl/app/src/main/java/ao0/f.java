package ao0;

import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@FunctionalInterface
public interface f {
    public static final f a = new f() { // from class: ao0.e
        @Override // ao0.f
        public final void accept(int i) {
            f.a(i);
        }
    };

    static /* synthetic */ void a(int i) {
    }

    void accept(int i) throws IOException;
}
