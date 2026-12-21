package D3;

import C3.o;
import C3.p;
import C3.s;
import android.content.Context;
import android.net.Uri;
import com.bumptech.glide.load.resource.bitmap.C;
import java.io.InputStream;
import p291w3.h;

/* JADX INFO: compiled from: MediaStoreVideoThumbLoader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class c implements o<Uri, InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1478a;

    /* JADX INFO: compiled from: MediaStoreVideoThumbLoader.java */
    public static class a implements p<Uri, InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f1479a;

        public a(Context context) {
            this.f1479a = context;
        }

        @Override // C3.p
        public o<Uri, InputStream> d(s sVar) {
            return new c(this.f1479a);
        }
    }

    public c(Context context) {
        this.f1478a = context.getApplicationContext();
    }

    private boolean e(h hVar) {
        Long l10 = (Long) hVar.c(C.f25379d);
        return l10 != null && l10.longValue() == -1;
    }

    @Override // C3.o
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public o.a<InputStream> b(Uri uri, int i10, int i11, h hVar) {
        if (p304x3.b.e(i10, i11) && e(hVar)) {
            return new o.a<>(new P3.d(uri), p304x3.c.g(this.f1478a, uri));
        }
        return null;
    }

    @Override // C3.o
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(Uri uri) {
        return p304x3.b.d(uri);
    }
}
