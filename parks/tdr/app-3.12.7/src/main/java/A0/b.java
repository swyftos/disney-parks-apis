package A0;

import android.content.Context;
import android.net.Uri;
import android.provider.DocumentsContract;

/* JADX INFO: compiled from: TreeDocumentFile.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class b extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f52b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Uri f53c;

    b(a aVar, Context context, Uri uri) {
        super(aVar);
        this.f52b = context;
        this.f53c = uri;
    }

    private static Uri d(Context context, Uri uri, String str, String str2) {
        try {
            return DocumentsContract.createDocument(context.getContentResolver(), uri, str, str2);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // A0.a
    public a a(String str, String str2) {
        Uri uriD = d(this.f52b, this.f53c, str, str2);
        if (uriD != null) {
            return new b(this, this.f52b, uriD);
        }
        return null;
    }

    @Override // A0.a
    public Uri c() {
        return this.f53c;
    }
}
