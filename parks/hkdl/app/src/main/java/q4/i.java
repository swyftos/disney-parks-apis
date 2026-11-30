package q4;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.Handler;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class i {

    public static class c {
        public void a(int i6) {
            throw null;
        }

        public void b(Typeface typeface) {
            throw null;
        }
    }

    public static Typeface a(Context context, CancellationSignal cancellationSignal, b[] bVarArr) {
        return i4.j.b(context, cancellationSignal, bVarArr, 0);
    }

    public static a b(Context context, CancellationSignal cancellationSignal, e eVar) throws PackageManager.NameNotFoundException {
        return d.e(context, g.a(new Object[]{eVar}), cancellationSignal);
    }

    public static Typeface c(Context context, List<e> list, int i6, boolean z6, int i7, Handler handler, c cVar) {
        q4.a aVar = new q4.a(cVar, j.b(handler));
        if (!z6) {
            return h.d(context, list, i6, null, aVar);
        }
        if (list.size() <= 1) {
            return h.e(context, list.get(0), aVar, i6, i7);
        }
        throw new IllegalArgumentException("Fallbacks with blocking fetches are not supported for performance reasons");
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f21152a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<b[]> f21153b;

        @Deprecated
        public a(int i6, b[] bVarArr) {
            this.f21152a = i6;
            this.f21153b = Collections.singletonList(bVarArr);
        }

        static a a(int i6, List<b[]> list) {
            return new a(i6, list);
        }

        static a b(int i6, b[] bVarArr) {
            return new a(i6, bVarArr);
        }

        public b[] c() {
            return this.f21153b.get(0);
        }

        public List<b[]> d() {
            return this.f21153b;
        }

        public int e() {
            return this.f21152a;
        }

        boolean f() {
            return this.f21153b.size() > 1;
        }

        a(int i6, List<b[]> list) {
            this.f21152a = i6;
            this.f21153b = list;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Uri f21154a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f21155b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f21156c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f21157d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final String f21158e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f21159f;

        public b(Uri uri, int i6, int i7, boolean z6, String str, int i8) {
            this.f21154a = (Uri) t4.j.j(uri);
            this.f21155b = i6;
            this.f21156c = i7;
            this.f21157d = z6;
            this.f21158e = str;
            this.f21159f = i8;
        }

        public int a() {
            return this.f21159f;
        }

        public String b() {
            if (h()) {
                return this.f21154a.getAuthority();
            }
            return null;
        }

        public int c() {
            return this.f21155b;
        }

        public Uri d() {
            return this.f21154a;
        }

        public String e() {
            return this.f21158e;
        }

        public int f() {
            return this.f21156c;
        }

        public boolean g() {
            return this.f21157d;
        }

        public boolean h() {
            return Objects.equals(this.f21154a.getScheme(), "systemfont");
        }

        public b(String str, String str2) {
            this.f21154a = new Uri.Builder().scheme("systemfont").authority(str).build();
            this.f21155b = 0;
            this.f21156c = 400;
            this.f21157d = false;
            this.f21158e = str2;
            this.f21159f = 0;
        }
    }
}
