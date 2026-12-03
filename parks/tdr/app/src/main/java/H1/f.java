package H1;

import N0.C0574a;
import N0.G;
import N0.m;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import java.util.ArrayDeque;
import java.util.Map;

/* JADX INFO: compiled from: TtmlRenderUtil.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class f {
    public static void a(Spannable spannable, int i5, int i6, g gVar, c cVar, Map<String, g> map, int i7) {
        c cVarE;
        g gVarF;
        int i8;
        if (gVar.l() != -1) {
            spannable.setSpan(new StyleSpan(gVar.l()), i5, i6, 33);
        }
        if (gVar.s()) {
            spannable.setSpan(new StrikethroughSpan(), i5, i6, 33);
        }
        if (gVar.t()) {
            spannable.setSpan(new UnderlineSpan(), i5, i6, 33);
        }
        if (gVar.q()) {
            M0.g.a(spannable, new ForegroundColorSpan(gVar.c()), i5, i6, 33);
        }
        if (gVar.p()) {
            M0.g.a(spannable, new BackgroundColorSpan(gVar.b()), i5, i6, 33);
        }
        if (gVar.d() != null) {
            M0.g.a(spannable, new TypefaceSpan(gVar.d()), i5, i6, 33);
        }
        if (gVar.o() != null) {
            b bVar = (b) C0574a.e(gVar.o());
            int i9 = bVar.f1182a;
            if (i9 == -1) {
                i9 = (i7 == 2 || i7 == 1) ? 3 : 1;
                i8 = 1;
            } else {
                i8 = bVar.f1183b;
            }
            int i10 = bVar.f1184c;
            if (i10 == -2) {
                i10 = 1;
            }
            M0.g.a(spannable, new M0.h(i9, i8, i10), i5, i6, 33);
        }
        int iJ = gVar.j();
        if (iJ == 2) {
            c cVarD = d(cVar, map);
            if (cVarD != null && (cVarE = e(cVarD, map)) != null) {
                if (cVarE.g() != 1 || cVarE.f(0).f1186b == null) {
                    m.f("TtmlRenderUtil", "Skipping rubyText node without exactly one text child.");
                } else {
                    String str = (String) G.h(cVarE.f(0).f1186b);
                    g gVarF2 = f(cVarE.f1190f, cVarE.l(), map);
                    int i11 = gVarF2 != null ? gVarF2.i() : -1;
                    if (i11 == -1 && (gVarF = f(cVarD.f1190f, cVarD.l(), map)) != null) {
                        i11 = gVarF.i();
                    }
                    spannable.setSpan(new M0.f(str, i11), i5, i6, 33);
                }
            }
        } else if (iJ == 3 || iJ == 4) {
            spannable.setSpan(new a(), i5, i6, 33);
        }
        if (gVar.n()) {
            M0.g.a(spannable, new M0.d(), i5, i6, 33);
        }
        int iF = gVar.f();
        if (iF == 1) {
            M0.g.a(spannable, new AbsoluteSizeSpan((int) gVar.e(), true), i5, i6, 33);
        } else if (iF == 2) {
            M0.g.a(spannable, new RelativeSizeSpan(gVar.e()), i5, i6, 33);
        } else {
            if (iF != 3) {
                return;
            }
            M0.g.a(spannable, new RelativeSizeSpan(gVar.e() / 100.0f), i5, i6, 33);
        }
    }

    static String b(String str) {
        return str.replaceAll("\r\n", "\n").replaceAll(" *\n *", "\n").replaceAll("\n", " ").replaceAll("[ \t\\x0B\f\r]+", " ");
    }

    static void c(SpannableStringBuilder spannableStringBuilder) {
        int length = spannableStringBuilder.length() - 1;
        while (length >= 0 && spannableStringBuilder.charAt(length) == ' ') {
            length--;
        }
        if (length < 0 || spannableStringBuilder.charAt(length) == '\n') {
            return;
        }
        spannableStringBuilder.append('\n');
    }

    private static c d(c cVar, Map<String, g> map) {
        while (cVar != null) {
            g gVarF = f(cVar.f1190f, cVar.l(), map);
            if (gVarF != null && gVarF.j() == 1) {
                return cVar;
            }
            cVar = cVar.f1194j;
        }
        return null;
    }

    private static c e(c cVar, Map<String, g> map) {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(cVar);
        while (!arrayDeque.isEmpty()) {
            c cVar2 = (c) arrayDeque.pop();
            g gVarF = f(cVar2.f1190f, cVar2.l(), map);
            if (gVarF != null && gVarF.j() == 3) {
                return cVar2;
            }
            for (int iG = cVar2.g() - 1; iG >= 0; iG--) {
                arrayDeque.push(cVar2.f(iG));
            }
        }
        return null;
    }

    public static g f(g gVar, String[] strArr, Map<String, g> map) {
        int i5 = 0;
        if (gVar == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                g gVar2 = new g();
                int length = strArr.length;
                while (i5 < length) {
                    gVar2.a(map.get(strArr[i5]));
                    i5++;
                }
                return gVar2;
            }
        } else {
            if (strArr != null && strArr.length == 1) {
                return gVar.a(map.get(strArr[0]));
            }
            if (strArr != null && strArr.length > 1) {
                int length2 = strArr.length;
                while (i5 < length2) {
                    gVar.a(map.get(strArr[i5]));
                    i5++;
                }
            }
        }
        return gVar;
    }
}
