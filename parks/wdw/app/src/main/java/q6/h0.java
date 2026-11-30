package q6;

import androidx.media3.common.DrmInitData;
import com.google.common.collect.y0;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
public final class h0 {
    public final y0<b7.y> a;
    public final y0<DrmInitData.SchemeData> b;

    public static final class b {
        private final y0.a<b7.y> a = y0.o();
        private y0<DrmInitData.SchemeData> b;

        public b c(b7.y yVar) {
            this.a.i(yVar);
            return this;
        }

        public h0 d() {
            return new h0(this);
        }

        public b e(List<DrmInitData.SchemeData> list) {
            this.b = y0.s(list);
            return this;
        }
    }

    private h0(b bVar) {
        this.a = bVar.a.m();
        this.b = bVar.b;
    }
}
