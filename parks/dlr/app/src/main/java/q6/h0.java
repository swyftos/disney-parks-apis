package q6;

import androidx.media3.common.DrmInitData;
import com.google.common.collect.v0;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class h0 {
    public final v0<b7.y> a;
    public final v0<DrmInitData.SchemeData> b;

    public static final class b {
        private final v0.a<b7.y> a = v0.m();
        private v0<DrmInitData.SchemeData> b;

        public b c(b7.y yVar) {
            this.a.i(yVar);
            return this;
        }

        public h0 d() {
            return new h0(this);
        }

        public b e(List<DrmInitData.SchemeData> list) {
            this.b = v0.r(list);
            return this;
        }
    }

    private h0(b bVar) {
        this.a = bVar.a.m();
        this.b = bVar.b;
    }
}
