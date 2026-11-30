package q6;

import android.os.Looper;
import m6.k2;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public interface u {
    public static final u a = new a();

    class a implements u {
        a() {
        }

        @Override // q6.u
        public int b(androidx.media3.common.a aVar) {
            return aVar.s != null ? 1 : 0;
        }

        @Override // q6.u
        public void c(Looper looper, k2 k2Var) {
        }

        @Override // q6.u
        public m d(t.a aVar, androidx.media3.common.a aVar2) {
            if (aVar2.s == null) {
                return null;
            }
            return new z(new m.a(new l0(1), 6001));
        }
    }

    public interface b {
        public static final b a = new b() { // from class: q6.v
            @Override // q6.u.b
            public final void release() {
                u.b.a();
            }
        };

        static /* synthetic */ void a() {
        }

        void release();
    }

    default b a(t.a aVar, androidx.media3.common.a aVar2) {
        return b.a;
    }

    int b(androidx.media3.common.a aVar);

    void c(Looper looper, k2 k2Var);

    m d(t.a aVar, androidx.media3.common.a aVar2);

    default void prepare() {
    }

    default void release() {
    }
}
