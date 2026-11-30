package f6;

import androidx.media3.exoplayer.h2;
import androidx.media3.exoplayer.i2;
import g6.k2;
import java.util.Arrays;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class e implements h0 {
    private final h2[] a;

    public static final class b {
        private final j0 a;

        class a implements c7.k0 {
            a() {
            }
        }

        /* JADX INFO: renamed from: f6.e$b$b, reason: collision with other inner class name */
        class C0166b implements h6.u {
            C0166b() {
            }
        }

        public b(j0 j0Var) {
            this.a = j0Var;
        }

        public static /* synthetic */ void a(x5.u uVar) {
        }

        public static /* synthetic */ void b(y5.c cVar) {
        }

        public e c() {
            return new e(this.a.createRenderers(t0.B(), new a(), new C0166b(), new b7.h() { // from class: f6.f
                @Override // b7.h
                public final void onCues(y5.c cVar) {
                    e.b.b(cVar);
                }
            }, new r6.b() { // from class: f6.g
                @Override // r6.b
                public final void onMetadata(x5.u uVar) {
                    e.b.a(uVar);
                }
            }));
        }
    }

    @Override // f6.h0
    public i2[] a() {
        i2[] i2VarArr = new i2[this.a.length];
        int i = 0;
        while (true) {
            h2[] h2VarArr = this.a;
            if (i >= h2VarArr.length) {
                return i2VarArr;
            }
            i2VarArr[i] = h2VarArr[i].N();
            i++;
        }
    }

    @Override // f6.h0
    public void release() {
        for (h2 h2Var : this.a) {
            h2Var.release();
        }
    }

    @Override // f6.h0
    public int size() {
        return this.a.length;
    }

    private e(h2[] h2VarArr) {
        this.a = (h2[]) Arrays.copyOf(h2VarArr, h2VarArr.length);
        for (int i = 0; i < h2VarArr.length; i++) {
            this.a[i].p(i, k2.c, z5.i.a);
        }
    }
}
