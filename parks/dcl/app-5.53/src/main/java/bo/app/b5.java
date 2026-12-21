package bo.app;

import android.net.Uri;
import java.net.URL;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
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

    public b5(String str) {
        Intrinsics.checkNotNullParameter(str, "urlString");
        Uri uri = Uri.parse(str);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(urlString)");
        this.b = uri;
        this.a = str;
        this.c = new URL(str);
    }
}
