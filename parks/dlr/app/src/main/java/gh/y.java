package gh;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class y implements xg.j<Uri, Bitmap> {
    private final ih.e a;
    private final ah.d b;

    public y(ih.e eVar, ah.d dVar) {
        this.a = eVar;
        this.b = dVar;
    }

    @Override // xg.j
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public zg.v<Bitmap> a(Uri uri, int i, int i2, xg.h hVar) {
        zg.v<Drawable> vVarA = this.a.a(uri, i, i2, hVar);
        if (vVarA == null) {
            return null;
        }
        return o.a(this.b, vVarA.get(), i, i2);
    }

    @Override // xg.j
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(Uri uri, xg.h hVar) {
        return "android.resource".equals(uri.getScheme());
    }
}
