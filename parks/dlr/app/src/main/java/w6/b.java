package w6;

import android.net.Uri;
import androidx.media3.common.StreamKey;
import f7.o;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import w6.a;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class b<T extends a<T>> implements o.a<T> {
    private final o.a<? extends T> a;
    private final List<StreamKey> b;

    public b(o.a<? extends T> aVar, List<StreamKey> list) {
        this.a = aVar;
        this.b = list;
    }

    @Override // f7.o.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public T parse(Uri uri, InputStream inputStream) throws IOException {
        T t = this.a.parse(uri, inputStream);
        List<StreamKey> list = this.b;
        return (list == null || list.isEmpty()) ? t : (T) t.copy(this.b);
    }
}
