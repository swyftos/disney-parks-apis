package o6;

import androidx.media3.common.StreamKey;
import androidx.media3.exoplayer.upstream.o;
import java.util.List;
import s6.n;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class e implements k {
    private final k a;
    private final List<StreamKey> b;

    public e(k kVar, List<StreamKey> list) {
        this.a = kVar;
        this.b = list;
    }

    @Override // o6.k
    public o.a<i> createPlaylistParser() {
        return new n(this.a.createPlaylistParser(), this.b);
    }

    @Override // o6.k
    public o.a<i> createPlaylistParser(h hVar, f fVar) {
        return new n(this.a.createPlaylistParser(hVar, fVar), this.b);
    }
}
