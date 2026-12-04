package p012c0;

import S.j;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.os.Handler;
import java.util.List;
import p007b0.d;
import p007b0.f;
import p052k0.g;

/* JADX INFO: compiled from: TypefaceCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final k f13607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final j<String, Typeface> f13608b;

    /* JADX INFO: compiled from: TypefaceCompat.java */
    public static class a extends g.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private f.e f13609a;

        public a(f.e eVar) {
            this.f13609a = eVar;
        }

        @Override // k0.g.c
        public void a(int i5) {
            f.e eVar = this.f13609a;
            if (eVar != null) {
                eVar.f(i5);
            }
        }

        @Override // k0.g.c
        public void b(Typeface typeface) {
            f.e eVar = this.f13609a;
            if (eVar != null) {
                eVar.g(typeface);
            }
        }
    }

    static {
        W1.a.a("TypefaceCompat static init");
        f13607a = new j();
        f13608b = new j<>(16);
        W1.a.b();
    }

    public static Typeface a(Context context, Typeface typeface, int i5) {
        if (context != null) {
            return Typeface.create(typeface, i5);
        }
        throw new IllegalArgumentException("Context cannot be null");
    }

    public static Typeface b(Context context, CancellationSignal cancellationSignal, g.b[] bVarArr, int i5) {
        W1.a.a("TypefaceCompat.createFromFontInfo");
        try {
            return f13607a.b(context, cancellationSignal, bVarArr, i5);
        } finally {
            W1.a.b();
        }
    }

    public static Typeface c(Context context, CancellationSignal cancellationSignal, List<g.b[]> list, int i5) {
        W1.a.a("TypefaceCompat.createFromFontInfoWithFallback");
        try {
            return f13607a.c(context, cancellationSignal, list, i5);
        } finally {
            W1.a.b();
        }
    }

    public static Typeface d(Context context, d.b bVar, Resources resources, int i5, String str, int i6, int i7, f.e eVar, Handler handler, boolean z4) {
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
            typefaceA = g.c(context, eVar2.a() != null ? List.of(eVar2.c(), eVar2.a()) : List.of(eVar2.c()), i7, !z4 ? eVar != null : eVar2.b() != 0, z4 ? eVar2.e() : -1, f.e.e(handler), new a(eVar));
        } else {
            typefaceA = f13607a.a(context, (d.c) bVar, resources, i7);
            if (eVar != null) {
                if (typefaceA != null) {
                    eVar.d(typefaceA, handler);
                } else {
                    eVar.c(-3, handler);
                }
            }
        }
        if (typefaceA != null) {
            f13608b.e(f(resources, i5, str, i6, i7), typefaceA);
        }
        return typefaceA;
    }

    public static Typeface e(Context context, Resources resources, int i5, String str, int i6, int i7) {
        Typeface typefaceD = f13607a.d(context, resources, i5, str, i7);
        if (typefaceD != null) {
            f13608b.e(f(resources, i5, str, i6, i7), typefaceD);
        }
        return typefaceD;
    }

    private static String f(Resources resources, int i5, String str, int i6, int i7) {
        return resources.getResourcePackageName(i5) + '-' + str + '-' + i6 + '-' + i5 + '-' + i7;
    }

    public static Typeface g(Resources resources, int i5, String str, int i6, int i7) {
        return f13608b.d(f(resources, i5, str, i6, i7));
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
