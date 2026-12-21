package p015b0;

import S.j;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.os.Handler;
import java.util.List;
import p001a0.d;
import p001a0.f;
import p119j0.g;

/* JADX INFO: compiled from: TypefaceCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final k f22490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final j<String, Typeface> f22491b;

    /* JADX INFO: compiled from: TypefaceCompat.java */
    public static class a extends g.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private f.e f22492a;

        public a(f.e eVar) {
            this.f22492a = eVar;
        }

        @Override // j0.g.c
        public void a(int i10) {
            f.e eVar = this.f22492a;
            if (eVar != null) {
                eVar.f(i10);
            }
        }

        @Override // j0.g.c
        public void b(Typeface typeface) {
            f.e eVar = this.f22492a;
            if (eVar != null) {
                eVar.g(typeface);
            }
        }
    }

    static {
        V1.a.a("TypefaceCompat static init");
        f22490a = new j();
        f22491b = new j<>(16);
        V1.a.b();
    }

    public static Typeface a(Context context, Typeface typeface, int i10) {
        if (context != null) {
            return Typeface.create(typeface, i10);
        }
        throw new IllegalArgumentException("Context cannot be null");
    }

    public static Typeface b(Context context, CancellationSignal cancellationSignal, g.b[] bVarArr, int i10) {
        V1.a.a("TypefaceCompat.createFromFontInfo");
        try {
            return f22490a.b(context, cancellationSignal, bVarArr, i10);
        } finally {
            V1.a.b();
        }
    }

    public static Typeface c(Context context, CancellationSignal cancellationSignal, List<g.b[]> list, int i10) {
        V1.a.a("TypefaceCompat.createFromFontInfoWithFallback");
        try {
            return f22490a.c(context, cancellationSignal, list, i10);
        } finally {
            V1.a.b();
        }
    }

    public static Typeface d(Context context, d.b bVar, Resources resources, int i10, String str, int i11, int i12, f.e eVar, Handler handler, boolean z10) {
        Typeface typefaceA;
        if (bVar instanceof d.e) {
            d.e eVar2 = (d.e) bVar;
            Typeface typefaceH = h(eVar2.d());
            if (typefaceH != null) {
                if (eVar != null) {
                    eVar.d(typefaceH, handler);
                }
                return typefaceH;
            }
            typefaceA = g.c(context, eVar2.a() != null ? List.of(eVar2.c(), eVar2.a()) : List.of(eVar2.c()), i12, !z10 ? eVar != null : eVar2.b() != 0, z10 ? eVar2.e() : -1, f.e.e(handler), new a(eVar));
        } else {
            typefaceA = f22490a.a(context, (d.c) bVar, resources, i12);
            if (eVar != null) {
                if (typefaceA != null) {
                    eVar.d(typefaceA, handler);
                } else {
                    eVar.c(-3, handler);
                }
            }
        }
        if (typefaceA != null) {
            f22491b.e(f(resources, i10, str, i11, i12), typefaceA);
        }
        return typefaceA;
    }

    public static Typeface e(Context context, Resources resources, int i10, String str, int i11, int i12) {
        Typeface typefaceD = f22490a.d(context, resources, i10, str, i12);
        if (typefaceD != null) {
            f22491b.e(f(resources, i10, str, i11, i12), typefaceD);
        }
        return typefaceD;
    }

    private static String f(Resources resources, int i10, String str, int i11, int i12) {
        return resources.getResourcePackageName(i10) + '-' + str + '-' + i11 + '-' + i10 + '-' + i12;
    }

    public static Typeface g(Resources resources, int i10, String str, int i11, int i12) {
        return f22491b.d(f(resources, i10, str, i11, i12));
    }

    private static Typeface h(String str) {
        if (str != null && !str.isEmpty()) {
            Typeface typefaceCreate = Typeface.create(str, 0);
            Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
            if (typefaceCreate != null && !typefaceCreate.equals(typefaceCreate2)) {
                return typefaceCreate;
            }
        }
        return null;
    }
}
