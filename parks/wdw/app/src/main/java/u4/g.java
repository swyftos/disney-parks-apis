package u4;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.Handler;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import m4.j;

/* JADX INFO: loaded from: classes.dex */
public class g {

    public static class c {
        public void a(int i6) {
            throw null;
        }

        public void b(Typeface typeface) {
            throw null;
        }
    }

    public static Typeface a(Context context, CancellationSignal cancellationSignal, b[] bVarArr) {
        return j.b(context, cancellationSignal, bVarArr, 0);
    }

    public static a b(Context context, CancellationSignal cancellationSignal, e eVar) throws PackageManager.NameNotFoundException {
        return d.e(context, androidx.camera.core.j.a(new Object[]{eVar}), cancellationSignal);
    }

    public static Typeface c(Context context, List<e> list, int i6, boolean z5, int i7, Handler handler, c cVar) {
        u4.a aVar = new u4.a(cVar, h.b(handler));
        if (!z5) {
            return f.d(context, list, i6, null, aVar);
        }
        if (list.size() <= 1) {
            return f.e(context, list.get(0), aVar, i6, i7);
        }
        throw new IllegalArgumentException("Fallbacks with blocking fetches are not supported for performance reasons");
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f21570a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<b[]> f21571b;

        @Deprecated
        public a(int i6, b[] bVarArr) {
            this.f21570a = i6;
            this.f21571b = Collections.singletonList(bVarArr);
        }

        static a a(int i6, List<b[]> list) {
            return new a(i6, list);
        }

        static a b(int i6, b[] bVarArr) {
            return new a(i6, bVarArr);
        }

        public b[] c() {
            return this.f21571b.get(0);
        }

        public List<b[]> d() {
            return this.f21571b;
        }

        public int e() {
            return this.f21570a;
        }

        boolean f() {
            return this.f21571b.size() > 1;
        }

        a(int i6, List<b[]> list) {
            this.f21570a = i6;
            this.f21571b = list;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Uri f21572a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f21573b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f21574c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f21575d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final String f21576e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f21577f;

        public b(Uri uri, int i6, int i7, boolean z5, String str, int i8) {
            this.f21572a = (Uri) x4.j.j(uri);
            this.f21573b = i6;
            this.f21574c = i7;
            this.f21575d = z5;
            this.f21576e = str;
            this.f21577f = i8;
        }

        public int a() {
            return this.f21577f;
        }

        public String b() {
            if (h()) {
                return this.f21572a.getAuthority();
            }
            return null;
        }

        public int c() {
            return this.f21573b;
        }

        public Uri d() {
            return this.f21572a;
        }

        public String e() {
            return this.f21576e;
        }

        public int f() {
            return this.f21574c;
        }

        public boolean g() {
            return this.f21575d;
        }

        public boolean h() {
            return Objects.equals(this.f21572a.getScheme(), "systemfont");
        }

        public b(String str, String str2) {
            this.f21572a = new Uri.Builder().scheme("systemfont").authority(str).build();
            this.f21573b = 0;
            this.f21574c = 400;
            this.f21575d = false;
            this.f21576e = str2;
            this.f21577f = 0;
        }
    }
}
