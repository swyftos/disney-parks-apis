package l6;

import android.os.Looper;
import g6.k2;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public interface u {
    public static final u a = new a();

    class a implements u {
        a() {
        }

        @Override // l6.u
        public m g(t.a aVar, androidx.media3.common.a aVar2) {
            if (aVar2.s == null) {
                return null;
            }
            return new z(new m.a(new l0(1), 6001));
        }

        @Override // l6.u
        public int i(androidx.media3.common.a aVar) {
            return aVar.s != null ? 1 : 0;
        }

        @Override // l6.u
        public void j(Looper looper, k2 k2Var) {
        }
    }

    public interface b {
        public static final b a = new b() { // from class: l6.v
            @Override // l6.u.b
            public final void release() {
                u.b.a();
            }
        };

        static /* synthetic */ void a() {
        }

        void release();
    }

    default void f() {
    }

    m g(t.a aVar, androidx.media3.common.a aVar2);

    default b h(t.a aVar, androidx.media3.common.a aVar2) {
        return b.a;
    }

    int i(androidx.media3.common.a aVar);

    void j(Looper looper, k2 k2Var);

    default void release() {
    }
}
