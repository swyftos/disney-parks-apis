package ba;

import android.content.Context;
import android.net.Uri;
import android.webkit.WebResourceResponse;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
public final class f {
    private final List<d> a;

    public static final class a {
        private boolean a;
        private String b = "appassets.androidplatform.net";
        private final List<x4.e<String, c>> c = new ArrayList();

        public a a(String str, c cVar) {
            this.c.add(x4.e.a(str, cVar));
            return this;
        }

        public f b() {
            ArrayList arrayList = new ArrayList();
            for (x4.e<String, c> eVar : this.c) {
                arrayList.add(new d(this.b, (String) eVar.a, this.a, (c) eVar.b));
            }
            return new f(arrayList);
        }

        public a c(String str) {
            this.b = str;
            return this;
        }
    }

    public static final class b implements c {
        private static final String[] b = {"app_webview/", "databases/", "lib/", "shared_prefs/", "code_cache/"};
        private final File a;

        public b(Context context, File file) {
            try {
                this.a = new File(ca.f.a(file));
                if (b(context)) {
                    return;
                }
                throw new IllegalArgumentException("The given directory \"" + file + "\" doesn't exist under an allowed app internal storage directory");
            } catch (IOException e) {
                throw new IllegalArgumentException("Failed to resolve the canonical path for the given directory: " + file.getPath(), e);
            }
        }

        private boolean b(Context context) throws IOException {
            String strA = ca.f.a(this.a);
            String strA2 = ca.f.a(context.getCacheDir());
            String strA3 = ca.f.a(ca.f.c(context));
            if ((!strA.startsWith(strA2) && !strA.startsWith(strA3)) || strA.equals(strA2) || strA.equals(strA3)) {
                return false;
            }
            for (String str : b) {
                if (strA.startsWith(strA3 + str)) {
                    return false;
                }
            }
            return true;
        }

        @Override // ba.f.c
        public WebResourceResponse a(String str) {
            try {
                File fileB = ca.f.b(this.a, str);
                if (fileB != null) {
                    return new WebResourceResponse(ca.f.d(str), null, ca.f.f(fileB));
                }
                String.format("The requested file: %s is outside the mounted directory: %s", str, this.a);
                return new WebResourceResponse(null, null, null);
            } catch (IOException unused) {
            }
        }
    }

    public interface c {
        WebResourceResponse a(String str);
    }

    static class d {
        final boolean a;
        final String b;
        final String c;
        final c d;

        d(String str, String str2, boolean z, c cVar) {
            if (str2.isEmpty() || str2.charAt(0) != '/') {
                throw new IllegalArgumentException("Path should start with a slash '/'.");
            }
            if (!str2.endsWith("/")) {
                throw new IllegalArgumentException("Path should end with a slash '/'");
            }
            this.b = str;
            this.c = str2;
            this.a = z;
            this.d = cVar;
        }

        public String a(String str) {
            return str.replaceFirst(this.c, ResidentOffersDataFactory.EMPTY_STRING);
        }

        public c b(Uri uri) {
            if (uri.getScheme().equals("http") && !this.a) {
                return null;
            }
            if ((uri.getScheme().equals("http") || uri.getScheme().equals("https")) && uri.getAuthority().equals(this.b) && uri.getPath().startsWith(this.c)) {
                return this.d;
            }
            return null;
        }
    }

    f(List<d> list) {
        this.a = list;
    }

    public WebResourceResponse a(Uri uri) {
        WebResourceResponse webResourceResponseA;
        for (d dVar : this.a) {
            c cVarB = dVar.b(uri);
            if (cVarB != null && (webResourceResponseA = cVarB.a(dVar.a(uri.getPath()))) != null) {
                return webResourceResponseA;
            }
        }
        return null;
    }
}
