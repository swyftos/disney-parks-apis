package l6;

import androidx.media3.common.DrmInitData;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class h0 {
    public final com.google.common.collect.j0<z6.y> a;
    public final com.google.common.collect.j0<DrmInitData.SchemeData> b;

    public static final class b {
        private final com.google.common.collect.j0.a<z6.y> a = com.google.common.collect.j0.m();
        private com.google.common.collect.j0<DrmInitData.SchemeData> b;

        public b c(z6.y yVar) {
            this.a.i(yVar);
            return this;
        }

        public h0 d() {
            return new h0(this);
        }

        public b e(List<DrmInitData.SchemeData> list) {
            this.b = com.google.common.collect.j0.q(list);
            return this;
        }
    }

    private h0(b bVar) {
        this.a = bVar.a.m();
        this.b = bVar.b;
    }
}
