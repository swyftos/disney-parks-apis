package E3;

import D3.o;
import D3.p;
import D3.s;
import android.content.Context;
import android.net.Uri;
import java.io.InputStream;
import p116x3.h;

/* JADX INFO: compiled from: MediaStoreImageThumbLoader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class b implements o<Uri, InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f840a;

    /* JADX INFO: compiled from: MediaStoreImageThumbLoader.java */
    public static class a implements p<Uri, InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f841a;

        public a(Context context) {
            this.f841a = context;
        }

        @Override // D3.p
        public o<Uri, InputStream> d(s sVar) {
            return new b(this.f841a);
        }
    }

    public b(Context context) {
        this.f840a = context.getApplicationContext();
    }

    @Override // D3.o
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public o.a<InputStream> a(Uri uri, int i5, int i6, h hVar) {
        if (p121y3.b.e(i5, i6)) {
            return new o.a<>(new Q3.d(uri), p121y3.c.f(this.f840a, uri));
        }
        return null;
    }

    @Override // D3.o
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(Uri uri) {
        return p121y3.b.b(uri);
    }
}
