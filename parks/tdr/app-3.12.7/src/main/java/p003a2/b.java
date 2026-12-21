package p003a2;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import android.webkit.WebResourceResponse;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: WebViewAssetLoader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<d> f14423a;

    /* JADX INFO: compiled from: WebViewAssetLoader.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f14424a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f14425b = "appassets.androidplatform.net";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private List<d> f14426c = new ArrayList();

        public a a(String str, c cVar) {
            this.f14426c.add(new d(this.f14425b, str, this.f14424a, cVar));
            return this;
        }

        public b b() {
            return new b(this.f14426c);
        }

        public a c(String str) {
            this.f14425b = str;
            return this;
        }
    }

    /* JADX INFO: renamed from: a2.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: WebViewAssetLoader.java */
    public static final class C0172b implements c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final String[] f14427b = {"app_webview/", "databases/", "lib/", "shared_prefs/", "code_cache/"};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final File f14428a;

        public C0172b(Context context, File file) {
            try {
                this.f14428a = new File(p017b2.a.a(file));
                if (b(context)) {
                    return;
                }
                throw new IllegalArgumentException("The given directory \"" + file + "\" doesn't exist under an allowed app internal storage directory");
            } catch (IOException e10) {
                throw new IllegalArgumentException("Failed to resolve the canonical path for the given directory: " + file.getPath(), e10);
            }
        }

        private boolean b(Context context) throws IOException {
            String strA = p017b2.a.a(this.f14428a);
            String strA2 = p017b2.a.a(context.getCacheDir());
            String strA3 = p017b2.a.a(p017b2.a.c(context));
            if ((!strA.startsWith(strA2) && !strA.startsWith(strA3)) || strA.equals(strA2) || strA.equals(strA3)) {
                return false;
            }
            for (String str : f14427b) {
                if (strA.startsWith(strA3 + str)) {
                    return false;
                }
            }
            return true;
        }

        @Override // a2.b.c
        public WebResourceResponse a(String str) {
            try {
                File fileB = p017b2.a.b(this.f14428a, str);
                if (fileB != null) {
                    return new WebResourceResponse(p017b2.a.d(str), null, p017b2.a.f(fileB));
                }
                Log.e("WebViewAssetLoader", String.format("The requested file: %s is outside the mounted directory: %s", str, this.f14428a));
                return new WebResourceResponse(null, null, null);
            } catch (IOException e10) {
                Log.e("WebViewAssetLoader", "Error opening the requested path: " + str, e10);
            }
        }
    }

    /* JADX INFO: compiled from: WebViewAssetLoader.java */
    public interface c {
        WebResourceResponse a(String str);
    }

    /* JADX INFO: compiled from: WebViewAssetLoader.java */
    static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final boolean f14429a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final String f14430b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final String f14431c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final c f14432d;

        d(String str, String str2, boolean z10, c cVar) {
            if (str2.isEmpty() || str2.charAt(0) != '/') {
                throw new IllegalArgumentException("Path should start with a slash '/'.");
            }
            if (!str2.endsWith("/")) {
                throw new IllegalArgumentException("Path should end with a slash '/'");
            }
            this.f14430b = str;
            this.f14431c = str2;
            this.f14429a = z10;
            this.f14432d = cVar;
        }

        public String a(String str) {
            return str.replaceFirst(this.f14431c, "");
        }

        public c b(Uri uri) {
            if (uri.getScheme().equals("http") && !this.f14429a) {
                return null;
            }
            if ((uri.getScheme().equals("http") || uri.getScheme().equals("https")) && uri.getAuthority().equals(this.f14430b) && uri.getPath().startsWith(this.f14431c)) {
                return this.f14432d;
            }
            return null;
        }
    }

    b(List<d> list) {
        this.f14423a = list;
    }

    public WebResourceResponse a(Uri uri) {
        WebResourceResponse webResourceResponseA;
        for (d dVar : this.f14423a) {
            c cVarB = dVar.b(uri);
            if (cVarB != null && (webResourceResponseA = cVarB.a(dVar.a(uri.getPath()))) != null) {
                return webResourceResponseA;
            }
        }
        return null;
    }
}
