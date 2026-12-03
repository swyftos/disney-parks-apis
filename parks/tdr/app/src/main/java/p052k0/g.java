package p052k0;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.Handler;
import java.util.Collections;
import java.util.List;
import p012c0.i;
import p062m0.h;

/* JADX INFO: compiled from: FontsContractCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class g {

    /* JADX INFO: compiled from: FontsContractCompat.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Uri f17971a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f17972b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f17973c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f17974d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f17975e;

        @Deprecated
        public b(Uri uri, int i5, int i6, boolean z4, int i7) {
            this.f17971a = (Uri) h.g(uri);
            this.f17972b = i5;
            this.f17973c = i6;
            this.f17974d = z4;
            this.f17975e = i7;
        }

        static b a(Uri uri, int i5, int i6, boolean z4, int i7) {
            return new b(uri, i5, i6, z4, i7);
        }

        public int b() {
            return this.f17975e;
        }

        public int c() {
            return this.f17972b;
        }

        public Uri d() {
            return this.f17971a;
        }

        public int e() {
            return this.f17973c;
        }

        public boolean f() {
            return this.f17974d;
        }
    }

    /* JADX INFO: compiled from: FontsContractCompat.java */
    public static class c {
        public void a(int i5) {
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

    public static Typeface c(Context context, List<e> list, int i5, boolean z4, int i6, Handler handler, c cVar) {
        p052k0.a aVar = new p052k0.a(cVar, h.b(handler));
        if (!z4) {
            return f.d(context, list, i5, null, aVar);
        }
        if (list.size() <= 1) {
            return f.e(context, list.get(0), aVar, i5, i6);
        }
        throw new IllegalArgumentException("Fallbacks with blocking fetches are not supported for performance reasons");
    }

    /* JADX INFO: compiled from: FontsContractCompat.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f17969a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<b[]> f17970b;

        @Deprecated
        public a(int i5, b[] bVarArr) {
            this.f17969a = i5;
            this.f17970b = Collections.singletonList(bVarArr);
        }

        static a a(int i5, List<b[]> list) {
            return new a(i5, list);
        }

        static a b(int i5, b[] bVarArr) {
            return new a(i5, bVarArr);
        }

        public b[] c() {
            return this.f17970b.get(0);
        }

        public List<b[]> d() {
            return this.f17970b;
        }

        public int e() {
            return this.f17969a;
        }

        boolean f() {
            return this.f17970b.size() > 1;
        }

        a(int i5, List<b[]> list) {
            this.f17969a = i5;
            this.f17970b = list;
        }
    }
}
