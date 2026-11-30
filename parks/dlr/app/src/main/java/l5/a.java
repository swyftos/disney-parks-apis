package l5;

import android.content.Context;
import android.net.Uri;
import android.provider.DocumentsContract;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f18134a;

    a(a aVar) {
        this.f18134a = aVar;
    }

    public static a e(Context context, Uri uri) {
        String treeDocumentId = DocumentsContract.getTreeDocumentId(uri);
        if (DocumentsContract.isDocumentUri(context, uri)) {
            treeDocumentId = DocumentsContract.getDocumentId(uri);
        }
        return new c(null, context, DocumentsContract.buildDocumentUriUsingTree(uri, treeDocumentId));
    }

    public abstract boolean a();

    public abstract a b(String str, String str2);

    public abstract boolean c();

    public a d(String str) {
        for (a aVar : h()) {
            if (str.equals(aVar.f())) {
                return aVar;
            }
        }
        return null;
    }

    public abstract String f();

    public abstract Uri g();

    public abstract a[] h();
}
