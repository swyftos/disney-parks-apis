package m4;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.text.PositionedGlyphs;
import android.graphics.text.TextRunShaper;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import android.text.TextUtils;
import androidx.collection.d0;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final m f19375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final d0<String, Typeface> f19376b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Paint f19377c;

    public static class a extends u4.g.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private l4.h.c f19378a;

        public a(l4.h.c cVar) {
            this.f19378a = cVar;
        }

        @Override // u4.g.c
        public void a(int i6) {
            l4.h.c cVar = this.f19378a;
            if (cVar != null) {
                cVar.f(i6);
            }
        }

        @Override // u4.g.c
        public void b(Typeface typeface) {
            l4.h.c cVar = this.f19378a;
            if (cVar != null) {
                cVar.g(typeface);
            }
        }
    }

    static {
        x9.a.b("TypefaceCompat static init");
        if (Build.VERSION.SDK_INT >= 31) {
            f19375a = new l();
        } else {
            f19375a = new k();
        }
        f19376b = new d0<>(16);
        f19377c = null;
        x9.a.d();
    }

    public static Typeface a(Context context, Typeface typeface, int i6) {
        if (context != null) {
            return Typeface.create(typeface, i6);
        }
        throw new IllegalArgumentException("Context cannot be null");
    }

    public static Typeface b(Context context, CancellationSignal cancellationSignal, u4.g.b[] bVarArr, int i6) {
        x9.a.b("TypefaceCompat.createFromFontInfo");
        try {
            return f19375a.b(context, cancellationSignal, bVarArr, i6);
        } finally {
            x9.a.d();
        }
    }

    public static Typeface c(Context context, CancellationSignal cancellationSignal, List<u4.g.b[]> list, int i6) {
        x9.a.b("TypefaceCompat.createFromFontInfoWithFallback");
        try {
            return f19375a.c(context, cancellationSignal, list, i6);
        } finally {
            x9.a.d();
        }
    }

    public static Typeface d(Context context, l4.e.a aVar, Resources resources, int i6, String str, int i7, int i8, l4.h.c cVar, Handler handler, boolean z5) {
        Typeface typefaceA;
        if (aVar instanceof l4.e.d) {
            l4.e.d dVar = (l4.e.d) aVar;
            Typeface typefaceI = i(dVar);
            if (typefaceI != null) {
                if (cVar != null) {
                    cVar.d(typefaceI, handler);
                }
                f19376b.put(f(resources, i6, str, i7, i8), typefaceI);
                return typefaceI;
            }
            typefaceA = u4.g.c(context, dVar.b(), i8, !z5 ? cVar != null : dVar.a() != 0, z5 ? dVar.d() : -1, l4.h.c.e(handler), new a(cVar));
        } else {
            typefaceA = f19375a.a(context, (l4.e.b) aVar, resources, i8);
            if (cVar != null) {
                if (typefaceA != null) {
                    cVar.d(typefaceA, handler);
                } else {
                    cVar.c(-3, handler);
                }
            }
        }
        if (typefaceA != null) {
            f19376b.put(f(resources, i6, str, i7, i8), typefaceA);
        }
        return typefaceA;
    }

    public static Typeface e(Context context, Resources resources, int i6, String str, int i7, int i8) {
        Typeface typefaceD = f19375a.d(context, resources, i6, str, i8);
        if (typefaceD != null) {
            f19376b.put(f(resources, i6, str, i7, i8), typefaceD);
        }
        return typefaceD;
    }

    private static String f(Resources resources, int i6, String str, int i7, int i8) {
        return resources.getResourcePackageName(i6) + '-' + str + '-' + i7 + '-' + i6 + '-' + i8;
    }

    public static Typeface g(Resources resources, int i6, String str, int i7, int i8) {
        return f19376b.get(f(resources, i6, str, i7, i8));
    }

    public static Typeface h(String str) {
        if (str != null && !str.isEmpty()) {
            Typeface typefaceCreate = Typeface.create(str, 0);
            Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
            if (typefaceCreate != null && !typefaceCreate.equals(typefaceCreate2)) {
                return typefaceCreate;
            }
        }
        return null;
    }

    private static Typeface i(l4.e.d dVar) {
        FontFamily fontFamilyBuild;
        Typeface typefaceH;
        String strC = dVar.c();
        if (!TextUtils.isEmpty(strC) && (typefaceH = h(strC)) != null) {
            return typefaceH;
        }
        List<u4.e> listB = dVar.b();
        if (listB.size() == 1) {
            return h(listB.get(0).h());
        }
        if (Build.VERSION.SDK_INT < 31) {
            return null;
        }
        for (int i6 = 0; i6 < listB.size(); i6++) {
            if (h(listB.get(i6).h()) == null) {
                return null;
            }
        }
        Typeface.CustomFallbackBuilder customFallbackBuilder = null;
        for (int i7 = 0; i7 < listB.size(); i7++) {
            u4.e eVar = listB.get(i7);
            if (i7 == listB.size() - 1 && TextUtils.isEmpty(eVar.i())) {
                customFallbackBuilder.setSystemFallback(eVar.h());
                break;
            }
            Font fontJ = j(h(eVar.h()));
            if (fontJ == null) {
                eVar.h();
                return null;
            }
            if (TextUtils.isEmpty(eVar.i())) {
                fontFamilyBuild = new FontFamily.Builder(fontJ).build();
            } else {
                try {
                    i.a();
                    fontFamilyBuild = new FontFamily.Builder(h.a(fontJ).setFontVariationSettings(eVar.i()).build()).build();
                } catch (IOException unused) {
                    return null;
                }
            }
            if (customFallbackBuilder == null) {
                customFallbackBuilder = new Typeface.CustomFallbackBuilder(fontFamilyBuild);
            } else {
                customFallbackBuilder.addCustomFallback(fontFamilyBuild);
            }
        }
        return customFallbackBuilder.build();
    }

    public static Font j(Typeface typeface) {
        if (f19377c == null) {
            f19377c = new Paint();
        }
        f19377c.setTextSize(10.0f);
        f19377c.setTypeface(typeface);
        PositionedGlyphs positionedGlyphsShapeTextRun = TextRunShaper.shapeTextRun((CharSequence) " ", 0, 1, 0, 1, 0.0f, 0.0f, false, f19377c);
        if (positionedGlyphsShapeTextRun.glyphCount() == 0) {
            return null;
        }
        return positionedGlyphsShapeTextRun.getFont(0);
    }
}
