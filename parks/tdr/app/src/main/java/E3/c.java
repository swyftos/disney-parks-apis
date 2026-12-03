package E3;

import D3.o;
import D3.p;
import D3.s;
import android.content.Context;
import android.net.Uri;
import com.bumptech.glide.load.resource.bitmap.C;
import java.io.InputStream;
import p116x3.h;

/* JADX INFO: compiled from: MediaStoreVideoThumbLoader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class c implements o<Uri, InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f842a;

    /* JADX INFO: compiled from: MediaStoreVideoThumbLoader.java */
    public static class a implements p<Uri, InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f843a;

        public a(Context context) {
            this.f843a = context;
        }

        @Override // D3.p
        public o<Uri, InputStream> d(s sVar) {
            return new c(this.f843a);
        }
    }

    public c(Context context) {
        this.f842a = context.getApplicationContext();
    }

    private boolean e(h hVar) {
        Long l5 = (Long) hVar.c(C.f15901d);
        return l5 != null && l5.longValue() == -1;
    }

    @Override // D3.o
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public o.a<InputStream> a(Uri uri, int i5, int i6, h hVar) {
        if (p121y3.b.e(i5, i6) && e(hVar)) {
            return new o.a<>(new Q3.d(uri), p121y3.c.g(this.f842a, uri));
        }
        return null;
    }

    @Override // D3.o
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(Uri uri) {
        return p121y3.b.d(uri);
    }
}
