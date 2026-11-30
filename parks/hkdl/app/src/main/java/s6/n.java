package s6;

import android.net.Uri;
import androidx.media3.common.StreamKey;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import s6.m;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class n<T extends m<T>> implements androidx.media3.exoplayer.upstream.o.a<T> {
    private final androidx.media3.exoplayer.upstream.o.a<? extends T> a;
    private final List<StreamKey> b;

    public n(androidx.media3.exoplayer.upstream.o.a<? extends T> aVar, List<StreamKey> list) {
        this.a = aVar;
        this.b = list;
    }

    @Override // androidx.media3.exoplayer.upstream.o.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public T parse(Uri uri, InputStream inputStream) throws IOException {
        T t = this.a.parse(uri, inputStream);
        List<StreamKey> list = this.b;
        return (list == null || list.isEmpty()) ? t : (T) t.a(this.b);
    }
}
