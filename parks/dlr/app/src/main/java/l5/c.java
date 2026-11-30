package l5;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.DocumentsContract;
import androidx.p000activity.l0;
import java.util.ArrayList;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
class c extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f18135b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Uri f18136c;

    c(a aVar, Context context, Uri uri) {
        super(aVar);
        this.f18135b = context;
        this.f18136c = uri;
    }

    private static void i(AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                l0.a(autoCloseable);
            } catch (RuntimeException e6) {
                throw e6;
            } catch (Exception unused) {
            }
        }
    }

    private static Uri j(Context context, Uri uri, String str, String str2) {
        try {
            return DocumentsContract.createDocument(context.getContentResolver(), uri, str, str2);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // l5.a
    public boolean a() {
        return b.a(this.f18135b, this.f18136c);
    }

    @Override // l5.a
    public a b(String str, String str2) {
        Uri uriJ = j(this.f18135b, this.f18136c, str, str2);
        if (uriJ != null) {
            return new c(this, this.f18135b, uriJ);
        }
        return null;
    }

    @Override // l5.a
    public boolean c() {
        return b.c(this.f18135b, this.f18136c);
    }

    @Override // l5.a
    public String f() {
        return b.d(this.f18135b, this.f18136c);
    }

    @Override // l5.a
    public Uri g() {
        return this.f18136c;
    }

    @Override // l5.a
    public a[] h() {
        ContentResolver contentResolver = this.f18135b.getContentResolver();
        Uri uri = this.f18136c;
        Uri uriBuildChildDocumentsUriUsingTree = DocumentsContract.buildChildDocumentsUriUsingTree(uri, DocumentsContract.getDocumentId(uri));
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = contentResolver.query(uriBuildChildDocumentsUriUsingTree, new String[]{"document_id"}, null, null, null);
                while (cursorQuery.moveToNext()) {
                    arrayList.add(DocumentsContract.buildDocumentUriUsingTree(this.f18136c, cursorQuery.getString(0)));
                }
            } catch (Exception e6) {
                e6.toString();
            }
            i(cursorQuery);
            Uri[] uriArr = (Uri[]) arrayList.toArray(new Uri[arrayList.size()]);
            a[] aVarArr = new a[uriArr.length];
            for (int i6 = 0; i6 < uriArr.length; i6++) {
                aVarArr[i6] = new c(this, this.f18135b, uriArr[i6]);
            }
            return aVarArr;
        } catch (Throwable th) {
            i(cursorQuery);
            throw th;
        }
    }
}
