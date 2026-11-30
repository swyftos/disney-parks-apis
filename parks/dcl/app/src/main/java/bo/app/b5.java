package bo.app;

import android.net.Uri;
import java.net.URL;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class b5 {
    private final String a;
    private final Uri b;
    private final URL c;

    public b5(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.b = uri;
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "uri.toString()");
        this.a = string;
        this.c = new URL(string);
    }

    public final Uri a() {
        return this.b;
    }

    public final URL b() {
        return this.c;
    }

    public final String c() {
        return this.a;
    }

    public String toString() {
        return this.a;
    }

    public b5(String urlString) {
        Intrinsics.checkNotNullParameter(urlString, "urlString");
        Uri uri = Uri.parse(urlString);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(urlString)");
        this.b = uri;
        this.a = urlString;
        this.c = new URL(urlString);
    }
}
