package bh;

import ah.o;
import ah.p;
import ah.s;
import android.content.Context;
import android.net.Uri;
import dh.c0;
import java.io.InputStream;
import ug.i;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class c implements o<Uri, InputStream> {
    private final Context a;

    public static class a implements p<Uri, InputStream> {
        private final Context a;

        public a(Context context) {
            this.a = context;
        }

        @Override // ah.p
        public void d() {
        }

        @Override // ah.p
        public o<Uri, InputStream> e(s sVar) {
            return new c(this.a);
        }
    }

    public c(Context context) {
        this.a = context.getApplicationContext();
    }

    private boolean e(i iVar) {
        Long l = (Long) iVar.c(c0.d);
        return l != null && l.longValue() == -1;
    }

    @Override // ah.o
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public o.a<InputStream> a(Uri uri, int i, int i2, i iVar) {
        if (vg.b.e(i, i2) && e(iVar)) {
            return new o.a<>(new oh.d(uri), vg.c.g(this.a, uri));
        }
        return null;
    }

    @Override // ah.o
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(Uri uri) {
        return vg.b.d(uri);
    }
}
