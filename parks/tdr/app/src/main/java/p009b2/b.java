package p009b2;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import android.webkit.WebResourceResponse;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: WebViewAssetLoader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<d> f13202a;

    /* JADX INFO: compiled from: WebViewAssetLoader.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f13203a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f13204b = "appassets.androidplatform.net";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private List<d> f13205c = new ArrayList();

        public a a(String str, c cVar) {
            this.f13205c.add(new d(this.f13204b, str, this.f13203a, cVar));
            return this;
        }

        public b b() {
            return new b(this.f13205c);
        }

        public a c(String str) {
            this.f13204b = str;
            return this;
        }
    }

    /* JADX INFO: renamed from: b2.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: WebViewAssetLoader.java */
    public static final class C0143b implements c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final String[] f13206b = {"app_webview/", "databases/", "lib/", "shared_prefs/", "code_cache/"};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final File f13207a;

        public C0143b(Context context, File file) {
            try {
                this.f13207a = new File(p014c2.a.a(file));
                if (b(context)) {
                    return;
                }
                throw new IllegalArgumentException("The given directory \"" + file + "\" doesn't exist under an allowed app internal storage directory");
            } catch (IOException e5) {
                throw new IllegalArgumentException("Failed to resolve the canonical path for the given directory: " + file.getPath(), e5);
            }
        }

        private boolean b(Context context) throws IOException {
            String strA = p014c2.a.a(this.f13207a);
            String strA2 = p014c2.a.a(context.getCacheDir());
            String strA3 = p014c2.a.a(p014c2.a.c(context));
            if ((!strA.startsWith(strA2) && !strA.startsWith(strA3)) || strA.equals(strA2) || strA.equals(strA3)) {
                return false;
            }
            for (String str : f13206b) {
                if (strA.startsWith(strA3 + str)) {
                    return false;
                }
            }
            return true;
        }

        @Override // b2.b.c
        public WebResourceResponse a(String str) {
            try {
                File fileB = p014c2.a.b(this.f13207a, str);
                if (fileB != null) {
                    return new WebResourceResponse(p014c2.a.d(str), null, p014c2.a.f(fileB));
                }
                Log.e("WebViewAssetLoader", String.format("The requested file: %s is outside the mounted directory: %s", str, this.f13207a));
                return new WebResourceResponse(null, null, null);
            } catch (IOException e5) {
                Log.e("WebViewAssetLoader", "Error opening the requested path: " + str, e5);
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
        final boolean f13208a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final String f13209b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final String f13210c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final c f13211d;

        d(String str, String str2, boolean z4, c cVar) {
            if (str2.isEmpty() || str2.charAt(0) != '/') {
                throw new IllegalArgumentException("Path should start with a slash '/'.");
            }
            if (!str2.endsWith("/")) {
                throw new IllegalArgumentException("Path should end with a slash '/'");
            }
            this.f13209b = str;
            this.f13210c = str2;
            this.f13208a = z4;
            this.f13211d = cVar;
        }

        public String a(String str) {
            return str.replaceFirst(this.f13210c, "");
        }

        public c b(Uri uri) {
            if (uri.getScheme().equals("http") && !this.f13208a) {
                return null;
            }
            if ((uri.getScheme().equals("http") || uri.getScheme().equals("https")) && uri.getAuthority().equals(this.f13209b) && uri.getPath().startsWith(this.f13210c)) {
                return this.f13211d;
            }
            return null;
        }
    }

    b(List<d> list) {
        this.f13202a = list;
    }

    public WebResourceResponse a(Uri uri) {
        WebResourceResponse webResourceResponseA;
        for (d dVar : this.f13202a) {
            c cVarB = dVar.b(uri);
            if (cVarB != null && (webResourceResponseA = cVarB.a(dVar.a(uri.getPath()))) != null) {
                return webResourceResponseA;
            }
        }
        return null;
    }
}
