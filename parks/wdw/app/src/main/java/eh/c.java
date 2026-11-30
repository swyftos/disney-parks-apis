package eh;

import android.content.Context;
import android.net.Uri;
import dh.n;
import dh.o;
import dh.r;
import gh.c0;
import java.io.InputStream;
import xg.h;

/* JADX INFO: loaded from: classes13.dex */
public class c implements n<Uri, InputStream> {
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
            return new c(this.a);
        }
    }

    public c(Context context) {
        this.a = context.getApplicationContext();
    }

    private boolean e(h hVar) {
        Long l = (Long) hVar.c(c0.d);
        return l != null && l.longValue() == -1;
    }

    @Override // dh.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a<InputStream> a(Uri uri, int i, int i2, h hVar) {
        if (yg.b.d(i, i2) && e(hVar)) {
            return new n.a<>(new rh.d(uri), yg.c.g(this.a, uri));
        }
        return null;
    }

    @Override // dh.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(Uri uri) {
        return yg.b.c(uri);
    }
}
