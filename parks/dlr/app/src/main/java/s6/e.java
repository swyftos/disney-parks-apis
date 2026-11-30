package s6;

import androidx.media3.common.StreamKey;
import f7.o;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class e implements k {
    private final k a;
    private final List<StreamKey> b;

    public e(k kVar, List<StreamKey> list) {
        this.a = kVar;
        this.b = list;
    }

    @Override // s6.k
    public o.a<i> a(h hVar, f fVar) {
        return new w6.b(this.a.a(hVar, fVar), this.b);
    }

    @Override // s6.k
    public o.a<i> b() {
        return new w6.b(this.a.b(), this.b);
    }
}
