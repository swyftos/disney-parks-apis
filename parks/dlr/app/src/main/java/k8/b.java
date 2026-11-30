package k8;

import android.graphics.PointF;
import android.text.Layout;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import com.assaabloy.mobilekeys.api.ble.ReaderScanningParams;
import g8.e;
import g8.s;
import h6.c0;
import h6.k;
import h6.q0;
import h6.t;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class b implements s {
    private static final Pattern g = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");
    private final boolean a;
    private final a b;
    private Map<String, c> d;
    private float e = -3.4028235E38f;
    private float f = -3.4028235E38f;
    private final c0 c = new c0();

    public b(List<byte[]> list) {
        if (list == null || list.isEmpty()) {
            this.a = false;
            this.b = null;
            return;
        }
        this.a = true;
        String strH = q0.H(list.get(0));
        com.google.common.base.s.d(strH.startsWith("Format:"));
        this.b = (a) com.google.common.base.s.s(a.a(strH));
        j(new c0(list.get(1)), StandardCharsets.UTF_8);
    }

    private static int d(long j, List<Long> list, List<List<g6.a>> list2) {
        int i;
        int size = list.size() - 1;
        while (true) {
            if (size < 0) {
                i = 0;
                break;
            }
            if (list.get(size).longValue() == j) {
                return size;
            }
            if (list.get(size).longValue() < j) {
                i = size + 1;
                break;
            }
            size--;
        }
        list.add(i, Long.valueOf(j));
        list2.add(i, i == 0 ? new ArrayList() : new ArrayList(list2.get(i - 1)));
        return i;
    }

    private static float e(int i) {
        if (i == 0) {
            return 0.05f;
        }
        if (i != 1) {
            return i != 2 ? -3.4028235E38f : 0.95f;
        }
        return 0.5f;
    }

    private static g6.a f(String str, int i, c cVar, c.b bVar, float f, float f2) {
        SpannableString spannableString = new SpannableString(str);
        g6.a.b bVarT = new g6.a.b().o(spannableString).t(i);
        if (cVar != null) {
            if (cVar.c != null) {
                spannableString.setSpan(new ForegroundColorSpan(cVar.c.intValue()), 0, spannableString.length(), 33);
            }
            if (cVar.j == 3 && cVar.d != null) {
                spannableString.setSpan(new BackgroundColorSpan(cVar.d.intValue()), 0, spannableString.length(), 33);
            }
            float f3 = cVar.e;
            if (f3 != -3.4028235E38f && f2 != -3.4028235E38f) {
                bVarT.q(f3 / f2, 1);
            }
            boolean z = cVar.f;
            if (z && cVar.g) {
                spannableString.setSpan(new StyleSpan(3), 0, spannableString.length(), 33);
            } else if (z) {
                spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
            } else if (cVar.g) {
                spannableString.setSpan(new StyleSpan(2), 0, spannableString.length(), 33);
            }
            if (cVar.h) {
                spannableString.setSpan(new UnderlineSpan(), 0, spannableString.length(), 33);
            }
            if (cVar.i) {
                spannableString.setSpan(new StrikethroughSpan(), 0, spannableString.length(), 33);
            }
        }
        int i2 = bVar.a;
        if (i2 == -1) {
            i2 = cVar != null ? cVar.b : -1;
        }
        bVarT.p(p(i2)).l(o(i2)).i(n(i2));
        PointF pointF = bVar.b;
        if (pointF == null || f2 == -3.4028235E38f || f == -3.4028235E38f) {
            bVarT.k(e(bVarT.d()));
            bVarT.h(e(bVarT.c()), 0);
        } else {
            bVarT.k(pointF.x / f);
            bVarT.h(bVar.b.y / f2, 0);
        }
        return bVarT.a();
    }

    private Charset g(c0 c0Var) {
        Charset charsetA0 = c0Var.a0();
        return charsetA0 != null ? charsetA0 : StandardCharsets.UTF_8;
    }

    private void h(String str, a aVar, List<List<g6.a>> list, List<Long> list2) {
        int i;
        int i2;
        com.google.common.base.s.d(str.startsWith("Dialogue:"));
        String[] strArrSplit = str.substring(9).split(",", aVar.f);
        if (strArrSplit.length != aVar.f) {
            t.h("SsaParser", "Skipping dialogue line with fewer columns than format: " + str);
            return;
        }
        int i3 = aVar.a;
        if (i3 != -1) {
            try {
                i = Integer.parseInt(strArrSplit[i3].trim());
            } catch (RuntimeException unused) {
                t.h("SsaParser", "Fail to parse layer: " + strArrSplit[aVar.a]);
                i = 0;
            }
        } else {
            i = 0;
        }
        int i4 = i;
        long jM = m(strArrSplit[aVar.b]);
        if (jM == -9223372036854775807L) {
            t.h("SsaParser", "Skipping invalid timing: " + str);
            return;
        }
        long jM2 = m(strArrSplit[aVar.c]);
        if (jM2 == -9223372036854775807L || jM2 <= jM) {
            t.h("SsaParser", "Skipping invalid timing: " + str);
            return;
        }
        Map<String, c> map = this.d;
        c cVar = (map == null || (i2 = aVar.d) == -1) ? null : map.get(strArrSplit[i2].trim());
        String str2 = strArrSplit[aVar.e];
        g6.a aVarF = f(c.b.d(str2).replace("\\N", "\n").replace("\\n", "\n").replace("\\h", " "), i4, cVar, c.b.b(str2), this.e, this.f);
        int iD = d(jM2, list2, list);
        for (int iD2 = d(jM, list2, list); iD2 < iD; iD2++) {
            list.get(iD2).add(aVarF);
        }
    }

    private void i(c0 c0Var, List<List<g6.a>> list, List<Long> list2, Charset charset) {
        a aVarA = this.a ? this.b : null;
        while (true) {
            String strC = c0Var.C(charset);
            if (strC == null) {
                return;
            }
            if (strC.startsWith("Format:")) {
                aVarA = a.a(strC);
            } else if (strC.startsWith("Dialogue:")) {
                if (aVarA == null) {
                    t.h("SsaParser", "Skipping dialogue line before complete format: " + strC);
                } else {
                    h(strC, aVarA, list, list2);
                }
            }
        }
    }

    private void j(c0 c0Var, Charset charset) {
        while (true) {
            String strC = c0Var.C(charset);
            if (strC == null) {
                return;
            }
            if ("[Script Info]".equalsIgnoreCase(strC)) {
                k(c0Var, charset);
            } else if ("[V4+ Styles]".equalsIgnoreCase(strC)) {
                this.d = l(c0Var, charset);
            } else if ("[V4 Styles]".equalsIgnoreCase(strC)) {
                t.f("SsaParser", "[V4 Styles] are not supported");
            } else if ("[Events]".equalsIgnoreCase(strC)) {
                return;
            }
        }
    }

    private void k(c0 c0Var, Charset charset) {
        while (true) {
            String strC = c0Var.C(charset);
            if (strC == null) {
                return;
            }
            if (c0Var.a() != 0 && c0Var.n(charset) == 91) {
                return;
            }
            String[] strArrSplit = strC.split(":");
            if (strArrSplit.length == 2) {
                String strF = com.google.common.base.c.f(strArrSplit[0].trim());
                strF.getClass();
                if (strF.equals("playresx")) {
                    this.e = Float.parseFloat(strArrSplit[1].trim());
                } else if (strF.equals("playresy")) {
                    try {
                        this.f = Float.parseFloat(strArrSplit[1].trim());
                    } catch (NumberFormatException unused) {
                    }
                }
            }
        }
    }

    private static Map<String, c> l(c0 c0Var, Charset charset) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        c.a aVarA = null;
        while (true) {
            String strC = c0Var.C(charset);
            if (strC == null || (c0Var.a() != 0 && c0Var.n(charset) == 91)) {
                break;
            }
            if (strC.startsWith("Format:")) {
                aVarA = c.a.a(strC);
            } else if (strC.startsWith("Style:")) {
                if (aVarA == null) {
                    t.h("SsaParser", "Skipping 'Style:' line before 'Format:' line: " + strC);
                } else {
                    c cVarB = c.b(strC, aVarA);
                    if (cVarB != null) {
                        linkedHashMap.put(cVarB.a, cVarB);
                    }
                }
            }
        }
        return linkedHashMap;
    }

    private static long m(String str) {
        Matcher matcher = g.matcher(str.trim());
        if (matcher.matches()) {
            return (Long.parseLong((String) q0.i(matcher.group(1))) * 3600000000L) + (Long.parseLong((String) q0.i(matcher.group(2))) * 60000000) + (Long.parseLong((String) q0.i(matcher.group(3))) * 1000000) + (Long.parseLong((String) q0.i(matcher.group(4))) * ReaderScanningParams.DEFAULT_READER_SCAN_TIMEOUT);
        }
        return -9223372036854775807L;
    }

    private static int n(int i) {
        switch (i) {
            case -1:
                return Integer.MIN_VALUE;
            case 0:
            default:
                t.h("SsaParser", "Unknown alignment: " + i);
                return Integer.MIN_VALUE;
            case 1:
            case 2:
            case 3:
                return 2;
            case 4:
            case 5:
            case 6:
                return 1;
            case 7:
            case 8:
            case 9:
                return 0;
        }
    }

    private static int o(int i) {
        switch (i) {
            case -1:
                return Integer.MIN_VALUE;
            case 0:
            default:
                t.h("SsaParser", "Unknown alignment: " + i);
                return Integer.MIN_VALUE;
            case 1:
            case 4:
            case 7:
                return 0;
            case 2:
            case 5:
            case 8:
                return 1;
            case 3:
            case 6:
            case 9:
                return 2;
        }
    }

    private static Layout.Alignment p(int i) {
        switch (i) {
            case -1:
                return null;
            case 0:
            default:
                t.h("SsaParser", "Unknown alignment: " + i);
                return null;
            case 1:
            case 4:
            case 7:
                return Layout.Alignment.ALIGN_NORMAL;
            case 2:
            case 5:
            case 8:
                return Layout.Alignment.ALIGN_CENTER;
            case 3:
            case 6:
            case 9:
                return Layout.Alignment.ALIGN_OPPOSITE;
        }
    }

    @Override // g8.s
    public int a() {
        return 1;
    }

    @Override // g8.s
    public void b(byte[] bArr, int i, int i2, s.b bVar, k<e> kVar) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        this.c.d0(bArr, i + i2);
        this.c.f0(i);
        Charset charsetG = g(this.c);
        if (!this.a) {
            j(this.c, charsetG);
        }
        i(this.c, arrayList, arrayList2, charsetG);
        ArrayList arrayList3 = (bVar.a == -9223372036854775807L || !bVar.b) ? null : new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            List<g6.a> list = arrayList.get(i3);
            if (!list.isEmpty() || i3 == 0) {
                if (i3 == arrayList.size() - 1) {
                    throw new IllegalStateException();
                }
                long jLongValue = arrayList2.get(i3).longValue();
                long jLongValue2 = arrayList2.get(i3 + 1).longValue();
                e eVar = new e(list, jLongValue, jLongValue2 - jLongValue);
                long j = bVar.a;
                if (j == -9223372036854775807L || jLongValue2 >= j) {
                    kVar.accept(eVar);
                } else if (arrayList3 != null) {
                    arrayList3.add(eVar);
                }
            }
        }
        if (arrayList3 != null) {
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                kVar.accept((e) it.next());
            }
        }
    }
}
