package p119j0;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.Handler;
import java.util.Collections;
import java.util.List;
import p015b0.i;
import p146l0.h;

/* JADX INFO: compiled from: FontsContractCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class g {

    /* JADX INFO: compiled from: FontsContractCompat.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Uri f37564a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f37565b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f37566c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f37567d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f37568e;

        @Deprecated
        public b(Uri uri, int i10, int i11, boolean z10, int i12) {
            this.f37564a = (Uri) h.g(uri);
            this.f37565b = i10;
            this.f37566c = i11;
            this.f37567d = z10;
            this.f37568e = i12;
        }

        static b a(Uri uri, int i10, int i11, boolean z10, int i12) {
            return new b(uri, i10, i11, z10, i12);
        }

        public int b() {
            return this.f37568e;
        }

        public int c() {
            return this.f37565b;
        }

        public Uri d() {
            return this.f37564a;
        }

        public int e() {
            return this.f37566c;
        }

        public boolean f() {
            return this.f37567d;
        }
    }

    /* JADX INFO: compiled from: FontsContractCompat.java */
    public static class c {
        public void a(int i10) {
            throw null;
        }

        public void b(Typeface typeface) {
            throw null;
        }
    }

    public static Typeface a(Context context, CancellationSignal cancellationSignal, b[] bVarArr) {
        return i.b(context, cancellationSignal, bVarArr, 0);
    }

    public static a b(Context context, CancellationSignal cancellationSignal, e eVar) throws PackageManager.NameNotFoundException {
        return d.e(context, List.of(eVar), cancellationSignal);
    }

    public static Typeface c(Context context, List<e> list, int i10, boolean z10, int i11, Handler handler, c cVar) {
        p119j0.a aVar = new p119j0.a(cVar, h.b(handler));
        if (!z10) {
            return f.d(context, list, i10, null, aVar);
        }
        if (list.size() <= 1) {
            return f.e(context, list.get(0), aVar, i10, i11);
        }
        throw new IllegalArgumentException("Fallbacks with blocking fetches are not supported for performance reasons");
    }

    /* JADX INFO: compiled from: FontsContractCompat.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f37562a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<b[]> f37563b;

        @Deprecated
        public a(int i10, b[] bVarArr) {
            this.f37562a = i10;
            this.f37563b = Collections.singletonList(bVarArr);
        }

        static a a(int i10, List<b[]> list) {
            return new a(i10, list);
        }

        static a b(int i10, b[] bVarArr) {
            return new a(i10, bVarArr);
        }

        public b[] c() {
            return this.f37563b.get(0);
        }

        public List<b[]> d() {
            return this.f37563b;
        }

        public int e() {
            return this.f37562a;
        }

        boolean f() {
            return this.f37563b.size() > 1;
        }

        a(int i10, List<b[]> list) {
            this.f37562a = i10;
            this.f37563b = list;
        }
    }
}
