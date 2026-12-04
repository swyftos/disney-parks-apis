package B0;

import android.content.Context;
import android.net.Uri;
import android.provider.DocumentsContract;

/* JADX INFO: compiled from: TreeDocumentFile.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class b extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f158b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Uri f159c;

    b(a aVar, Context context, Uri uri) {
        super(aVar);
        this.f158b = context;
        this.f159c = uri;
    }

    private static Uri d(Context context, Uri uri, String str, String str2) {
        try {
            return DocumentsContract.createDocument(context.getContentResolver(), uri, str, str2);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // B0.a
    public a a(String str, String str2) {
        Uri uriD = d(this.f158b, this.f159c, str, str2);
        if (uriD != null) {
            return new b(this, this.f158b, uriD);
        }
        return null;
    }

    @Override // B0.a
    public Uri c() {
        return this.f159c;
    }
}
