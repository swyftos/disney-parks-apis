package h8;

import android.annotation.SuppressLint;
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
import com.baidu.mapapi.http.HttpClient;
import com.google.common.base.p;
import java.util.ArrayDeque;
import java.util.Map;
import y5.i;
import z5.t0;
import z5.v;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class f {
    @SuppressLint({"WrongConstant"})
    public static void a(Spannable spannable, int i, int i2, g gVar, c cVar, Map<String, g> map, int i3) {
        c cVarE;
        g gVarF;
        int i4;
        if (gVar.n() != -1) {
            spannable.setSpan(new StyleSpan(gVar.n()), i, i2, 33);
        }
        if (gVar.u()) {
            spannable.setSpan(new StrikethroughSpan(), i, i2, 33);
        }
        if (gVar.v()) {
            spannable.setSpan(new UnderlineSpan(), i, i2, 33);
        }
        if (gVar.s()) {
            y5.h.b(spannable, new ForegroundColorSpan(gVar.d()), i, i2, 33);
        }
        if (gVar.r()) {
            y5.h.b(spannable, new BackgroundColorSpan(gVar.b()), i, i2, 33);
        }
        if (gVar.e() != null) {
            y5.h.b(spannable, new TypefaceSpan(gVar.e()), i, i2, 33);
        }
        if (gVar.q() != null) {
            b bVar = (b) p.s(gVar.q());
            int i5 = bVar.a;
            if (i5 == -1) {
                i5 = (i3 == 2 || i3 == 1) ? 3 : 1;
                i4 = 1;
            } else {
                i4 = bVar.b;
            }
            int i10 = bVar.c;
            if (i10 == -2) {
                i10 = 1;
            }
            y5.h.b(spannable, new i(i5, i4, i10), i, i2, 33);
        }
        int iL = gVar.l();
        if (iL == 2) {
            c cVarD = d(cVar, map);
            if (cVarD != null && (cVarE = e(cVarD, map)) != null) {
                if (cVarE.g() != 1 || cVarE.f(0).b == null) {
                    v.f("TtmlRenderUtil", "Skipping rubyText node without exactly one text child.");
                } else {
                    String str = (String) t0.i(cVarE.f(0).b);
                    g gVarF2 = f(cVarE.f, cVarE.l(), map);
                    int iK = gVarF2 != null ? gVarF2.k() : -1;
                    if (iK == -1 && (gVarF = f(cVarD.f, cVarD.l(), map)) != null) {
                        iK = gVarF.k();
                    }
                    spannable.setSpan(new y5.g(str, iK), i, i2, 33);
                }
            }
        } else if (iL == 3 || iL == 4) {
            spannable.setSpan(new a(), i, i2, 33);
        }
        if (gVar.p()) {
            y5.h.b(spannable, new y5.e(), i, i2, 33);
        }
        int iG = gVar.g();
        if (iG == 1) {
            y5.h.b(spannable, new AbsoluteSizeSpan((int) gVar.f(), true), i, i2, 33);
        } else if (iG == 2) {
            y5.h.b(spannable, new RelativeSizeSpan(gVar.f()), i, i2, 33);
        } else {
            if (iG != 3) {
                return;
            }
            y5.h.a(spannable, gVar.f() / 100.0f, i, i2, 33);
        }
    }

    static String b(String str) {
        return str.replaceAll(HttpClient.NEWLINE, "\n").replaceAll(" *\n *", "\n").replaceAll("\n", " ").replaceAll("[ \t\\x0B\f\r]+", " ");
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
            g gVarF = f(cVar.f, cVar.l(), map);
            if (gVarF != null && gVarF.l() == 1) {
                return cVar;
            }
            cVar = cVar.j;
        }
        return null;
    }

    private static c e(c cVar, Map<String, g> map) {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(cVar);
        while (!arrayDeque.isEmpty()) {
            c cVar2 = (c) arrayDeque.pop();
            g gVarF = f(cVar2.f, cVar2.l(), map);
            if (gVarF != null && gVarF.l() == 3) {
                return cVar2;
            }
            for (int iG = cVar2.g() - 1; iG >= 0; iG--) {
                arrayDeque.push(cVar2.f(iG));
            }
        }
        return null;
    }

    public static g f(g gVar, String[] strArr, Map<String, g> map) {
        int i = 0;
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
                while (i < length) {
                    gVar2.a(map.get(strArr[i]));
                    i++;
                }
                return gVar2;
            }
        } else {
            if (strArr != null && strArr.length == 1) {
                return gVar.a(map.get(strArr[0]));
            }
            if (strArr != null && strArr.length > 1) {
                int length2 = strArr.length;
                while (i < length2) {
                    gVar.a(map.get(strArr[i]));
                    i++;
                }
            }
        }
        return gVar;
    }
}
