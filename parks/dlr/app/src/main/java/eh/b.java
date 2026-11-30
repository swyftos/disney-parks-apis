package eh;

import android.content.Context;
import android.net.Uri;
import dh.n;
import dh.o;
import dh.r;
import java.io.InputStream;
import xg.h;

/* JADX INFO: loaded from: classes13.dex */
public class b implements n<Uri, InputStream> {
    private final Context a;

    public static class a implements o<Uri, InputStream> {
        private final Context a;

        public a(Context context) {
            this.a = context;
        }

        @Override // dh.o
        public void b() {
        }

        @Override // dh.o
        public n<Uri, InputStream> c(r rVar) {
            return new b(this.a);
        }
    }

    public b(Context context) {
        this.a = context.getApplicationContext();
    }

    @Override // dh.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a<InputStream> a(Uri uri, int i, int i2, h hVar) {
        if (yg.b.d(i, i2)) {
            return new n.a<>(new rh.d(uri), yg.c.f(this.a, uri));
        }
        return null;
    }

    @Override // dh.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(Uri uri) {
        return yg.b.a(uri);
    }
}
