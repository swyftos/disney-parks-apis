package androidx.media3.ui;

import N0.C0574a;
import android.text.Html;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: SpannedToHtmlConverter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f11861a = Pattern.compile("(&#13;)?&#10;");

    /* JADX INFO: compiled from: SpannedToHtmlConverter.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f11862a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Map<String, String> f11863b;

        private b(String str, Map<String, String> map) {
            this.f11862a = str;
            this.f11863b = map;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: SpannedToHtmlConverter.java */
    static final class c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final Comparator<c> f11864e = new Comparator() { // from class: androidx.media3.ui.A
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return z.c.b((z.c) obj, (z.c) obj2);
            }
        };

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final Comparator<c> f11865f = new Comparator() { // from class: androidx.media3.ui.B
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return z.c.a((z.c) obj, (z.c) obj2);
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f11866a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f11867b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f11868c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f11869d;

        public static /* synthetic */ int a(c cVar, c cVar2) {
            int iCompare = Integer.compare(cVar2.f11866a, cVar.f11866a);
            if (iCompare != 0) {
                return iCompare;
            }
            int iCompareTo = cVar2.f11868c.compareTo(cVar.f11868c);
            return iCompareTo != 0 ? iCompareTo : cVar2.f11869d.compareTo(cVar.f11869d);
        }

        public static /* synthetic */ int b(c cVar, c cVar2) {
            int iCompare = Integer.compare(cVar2.f11867b, cVar.f11867b);
            if (iCompare != 0) {
                return iCompare;
            }
            int iCompareTo = cVar.f11868c.compareTo(cVar2.f11868c);
            return iCompareTo != 0 ? iCompareTo : cVar.f11869d.compareTo(cVar2.f11869d);
        }

        private c(int i5, int i6, String str, String str2) {
            this.f11866a = i5;
            this.f11867b = i6;
            this.f11868c = str;
            this.f11869d = str2;
        }
    }

    /* JADX INFO: compiled from: SpannedToHtmlConverter.java */
    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<c> f11870a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<c> f11871b = new ArrayList();
    }

    public static b a(CharSequence charSequence, float f5) {
        if (charSequence == null) {
            return new b("", v5.u.l());
        }
        if (!(charSequence instanceof Spanned)) {
            return new b(b(charSequence), v5.u.l());
        }
        Spanned spanned = (Spanned) charSequence;
        HashSet hashSet = new HashSet();
        int i5 = 0;
        for (BackgroundColorSpan backgroundColorSpan : (BackgroundColorSpan[]) spanned.getSpans(0, spanned.length(), BackgroundColorSpan.class)) {
            hashSet.add(Integer.valueOf(backgroundColorSpan.getBackgroundColor()));
        }
        HashMap map = new HashMap();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            map.put(C0908c.a("bg_" + iIntValue), N0.G.F("background-color:%s;", C0908c.b(iIntValue)));
        }
        SparseArray<d> sparseArrayC = c(spanned, f5);
        StringBuilder sb = new StringBuilder(spanned.length());
        int i6 = 0;
        while (i5 < sparseArrayC.size()) {
            int iKeyAt = sparseArrayC.keyAt(i5);
            sb.append(b(spanned.subSequence(i6, iKeyAt)));
            d dVar = sparseArrayC.get(iKeyAt);
            Collections.sort(dVar.f11871b, c.f11865f);
            Iterator it2 = dVar.f11871b.iterator();
            while (it2.hasNext()) {
                sb.append(((c) it2.next()).f11869d);
            }
            Collections.sort(dVar.f11870a, c.f11864e);
            Iterator it3 = dVar.f11870a.iterator();
            while (it3.hasNext()) {
                sb.append(((c) it3.next()).f11868c);
            }
            i5++;
            i6 = iKeyAt;
        }
        sb.append(b(spanned.subSequence(i6, spanned.length())));
        return new b(sb.toString(), map);
    }

    private static String b(CharSequence charSequence) {
        return f11861a.matcher(Html.escapeHtml(charSequence)).replaceAll("<br>");
    }

    private static SparseArray<d> c(Spanned spanned, float f5) {
        SparseArray<d> sparseArray = new SparseArray<>();
        for (Object obj : spanned.getSpans(0, spanned.length(), Object.class)) {
            String strE = e(obj, f5);
            String strD = d(obj);
            int spanStart = spanned.getSpanStart(obj);
            int spanEnd = spanned.getSpanEnd(obj);
            if (strE != null) {
                C0574a.e(strD);
                c cVar = new c(spanStart, spanEnd, strE, strD);
                f(sparseArray, spanStart).f11870a.add(cVar);
                f(sparseArray, spanEnd).f11871b.add(cVar);
            }
        }
        return sparseArray;
    }

    private static String d(Object obj) {
        if ((obj instanceof StrikethroughSpan) || (obj instanceof ForegroundColorSpan) || (obj instanceof BackgroundColorSpan) || (obj instanceof M0.d) || (obj instanceof AbsoluteSizeSpan) || (obj instanceof RelativeSizeSpan) || (obj instanceof M0.h)) {
            return "</span>";
        }
        if (obj instanceof TypefaceSpan) {
            if (((TypefaceSpan) obj).getFamily() != null) {
                return "</span>";
            }
            return null;
        }
        if (obj instanceof StyleSpan) {
            int style = ((StyleSpan) obj).getStyle();
            if (style == 1) {
                return "</b>";
            }
            if (style == 2) {
                return "</i>";
            }
            if (style == 3) {
                return "</i></b>";
            }
        } else {
            if (obj instanceof M0.f) {
                return "<rt>" + b(((M0.f) obj).f2835a) + "</rt></ruby>";
            }
            if (obj instanceof UnderlineSpan) {
                return "</u>";
            }
        }
        return null;
    }

    private static String e(Object obj, float f5) {
        if (obj instanceof StrikethroughSpan) {
            return "<span style='text-decoration:line-through;'>";
        }
        if (obj instanceof ForegroundColorSpan) {
            return N0.G.F("<span style='color:%s;'>", C0908c.b(((ForegroundColorSpan) obj).getForegroundColor()));
        }
        if (obj instanceof BackgroundColorSpan) {
            return N0.G.F("<span class='bg_%s'>", Integer.valueOf(((BackgroundColorSpan) obj).getBackgroundColor()));
        }
        if (obj instanceof M0.d) {
            return "<span style='text-combine-upright:all;'>";
        }
        if (obj instanceof AbsoluteSizeSpan) {
            AbsoluteSizeSpan absoluteSizeSpan = (AbsoluteSizeSpan) obj;
            return N0.G.F("<span style='font-size:%.2fpx;'>", Float.valueOf(absoluteSizeSpan.getDip() ? absoluteSizeSpan.getSize() : absoluteSizeSpan.getSize() / f5));
        }
        if (obj instanceof RelativeSizeSpan) {
            return N0.G.F("<span style='font-size:%.2f%%;'>", Float.valueOf(((RelativeSizeSpan) obj).getSizeChange() * 100.0f));
        }
        if (obj instanceof TypefaceSpan) {
            String family = ((TypefaceSpan) obj).getFamily();
            if (family != null) {
                return N0.G.F("<span style='font-family:\"%s\";'>", family);
            }
            return null;
        }
        if (obj instanceof StyleSpan) {
            int style = ((StyleSpan) obj).getStyle();
            if (style == 1) {
                return "<b>";
            }
            if (style == 2) {
                return "<i>";
            }
            if (style != 3) {
                return null;
            }
            return "<b><i>";
        }
        if (!(obj instanceof M0.f)) {
            if (obj instanceof UnderlineSpan) {
                return "<u>";
            }
            if (!(obj instanceof M0.h)) {
                return null;
            }
            M0.h hVar = (M0.h) obj;
            return N0.G.F("<span style='-webkit-text-emphasis-style:%1$s;text-emphasis-style:%1$s;-webkit-text-emphasis-position:%2$s;text-emphasis-position:%2$s;display:inline-block;'>", h(hVar.f2840a, hVar.f2841b), g(hVar.f2842c));
        }
        int i5 = ((M0.f) obj).f2836b;
        if (i5 == -1) {
            return "<ruby style='ruby-position:unset;'>";
        }
        if (i5 == 1) {
            return "<ruby style='ruby-position:over;'>";
        }
        if (i5 != 2) {
            return null;
        }
        return "<ruby style='ruby-position:under;'>";
    }

    private static d f(SparseArray<d> sparseArray, int i5) {
        d dVar = sparseArray.get(i5);
        if (dVar != null) {
            return dVar;
        }
        d dVar2 = new d();
        sparseArray.put(i5, dVar2);
        return dVar2;
    }

    private static String g(int i5) {
        return i5 != 2 ? "over right" : "under left";
    }

    private static String h(int i5, int i6) {
        StringBuilder sb = new StringBuilder();
        if (i6 == 1) {
            sb.append("filled ");
        } else if (i6 == 2) {
            sb.append("open ");
        }
        if (i5 == 0) {
            sb.append("none");
        } else if (i5 == 1) {
            sb.append("circle");
        } else if (i5 == 2) {
            sb.append("dot");
        } else if (i5 != 3) {
            sb.append("unset");
        } else {
            sb.append("sesame");
        }
        return sb.toString();
    }
}
