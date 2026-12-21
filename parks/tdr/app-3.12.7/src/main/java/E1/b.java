package E1;

import A1.r;
import M0.C1466a;
import M0.G;
import M0.InterfaceC1472g;
import M0.m;
import M0.v;
import android.graphics.PointF;
import android.text.Layout;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import com.densowave.qrdecodelib.BuildConfig;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p254t5.d;
import p314y0.e;

/* JADX INFO: compiled from: SsaParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class b implements r {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Pattern f1787g = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f1788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f1789b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map<String, c> f1791d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f1792e = -3.4028235E38f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f1793f = -3.4028235E38f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final v f1790c = new v();

    public b(List<byte[]> list) {
        if (list == null || list.isEmpty()) {
            this.f1788a = false;
            this.f1789b = null;
            return;
        }
        this.f1788a = true;
        String strG = G.G(list.get(0));
        C1466a.a(strG.startsWith("Format:"));
        this.f1789b = (a) C1466a.e(a.a(strG));
        l(new v(list.get(1)), d.f51847c);
    }

    private static int a(long j10, List<Long> list, List<List<L0.a>> list2) {
        int i10;
        int size = list.size() - 1;
        while (true) {
            if (size < 0) {
                i10 = 0;
                break;
            }
            if (list.get(size).longValue() == j10) {
                return size;
            }
            if (list.get(size).longValue() < j10) {
                i10 = size + 1;
                break;
            }
            size--;
        }
        list.add(i10, Long.valueOf(j10));
        list2.add(i10, i10 == 0 ? new ArrayList() : new ArrayList(list2.get(i10 - 1)));
        return i10;
    }

    private static float g(int i10) {
        if (i10 == 0) {
            return 0.05f;
        }
        if (i10 != 1) {
            return i10 != 2 ? -3.4028235E38f : 0.95f;
        }
        return 0.5f;
    }

    private static L0.a h(String str, c cVar, c.b bVar, float f10, float f11) {
        SpannableString spannableString = new SpannableString(str);
        L0.a.b bVarO = new L0.a.b().o(spannableString);
        if (cVar != null) {
            if (cVar.f1796c != null) {
                spannableString.setSpan(new ForegroundColorSpan(cVar.f1796c.intValue()), 0, spannableString.length(), 33);
            }
            if (cVar.f1803j == 3 && cVar.f1797d != null) {
                spannableString.setSpan(new BackgroundColorSpan(cVar.f1797d.intValue()), 0, spannableString.length(), 33);
            }
            float f12 = cVar.f1798e;
            if (f12 != -3.4028235E38f && f11 != -3.4028235E38f) {
                bVarO.q(f12 / f11, 1);
            }
            boolean z10 = cVar.f1799f;
            if (z10 && cVar.f1800g) {
                spannableString.setSpan(new StyleSpan(3), 0, spannableString.length(), 33);
            } else if (z10) {
                spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
            } else if (cVar.f1800g) {
                spannableString.setSpan(new StyleSpan(2), 0, spannableString.length(), 33);
            }
            if (cVar.f1801h) {
                spannableString.setSpan(new UnderlineSpan(), 0, spannableString.length(), 33);
            }
            if (cVar.f1802i) {
                spannableString.setSpan(new StrikethroughSpan(), 0, spannableString.length(), 33);
            }
        }
        int i10 = bVar.f1819a;
        if (i10 == -1) {
            i10 = cVar != null ? cVar.f1795b : -1;
        }
        bVarO.p(r(i10)).l(q(i10)).i(p(i10));
        PointF pointF = bVar.f1820b;
        if (pointF == null || f11 == -3.4028235E38f || f10 == -3.4028235E38f) {
            bVarO.k(g(bVarO.d()));
            bVarO.h(g(bVarO.c()), 0);
        } else {
            bVarO.k(pointF.x / f10);
            bVarO.h(bVar.f1820b.y / f11, 0);
        }
        return bVarO.a();
    }

    private Charset i(v vVar) {
        Charset charsetP = vVar.P();
        return charsetP != null ? charsetP : d.f51847c;
    }

    private void j(String str, a aVar, List<List<L0.a>> list, List<Long> list2) {
        int i10;
        C1466a.a(str.startsWith("Dialogue:"));
        String[] strArrSplit = str.substring(9).split(",", aVar.f1786e);
        if (strArrSplit.length != aVar.f1786e) {
            m.h("SsaParser", "Skipping dialogue line with fewer columns than format: " + str);
            return;
        }
        long jO = o(strArrSplit[aVar.f1782a]);
        if (jO == -9223372036854775807L) {
            m.h("SsaParser", "Skipping invalid timing: " + str);
            return;
        }
        long jO2 = o(strArrSplit[aVar.f1783b]);
        if (jO2 == -9223372036854775807L) {
            m.h("SsaParser", "Skipping invalid timing: " + str);
            return;
        }
        Map<String, c> map = this.f1791d;
        c cVar = (map == null || (i10 = aVar.f1784c) == -1) ? null : map.get(strArrSplit[i10].trim());
        String str2 = strArrSplit[aVar.f1785d];
        L0.a aVarH = h(c.b.d(str2).replace("\\N", "\n").replace("\\n", "\n").replace("\\h", " "), cVar, c.b.b(str2), this.f1792e, this.f1793f);
        int iA = a(jO2, list2, list);
        for (int iA2 = a(jO, list2, list); iA2 < iA; iA2++) {
            list.get(iA2).add(aVarH);
        }
    }

    private void k(v vVar, List<List<L0.a>> list, List<Long> list2, Charset charset) {
        a aVarA = this.f1788a ? this.f1789b : null;
        while (true) {
            String strT = vVar.t(charset);
            if (strT == null) {
                return;
            }
            if (strT.startsWith("Format:")) {
                aVarA = a.a(strT);
            } else if (strT.startsWith("Dialogue:")) {
                if (aVarA == null) {
                    m.h("SsaParser", "Skipping dialogue line before complete format: " + strT);
                } else {
                    j(strT, aVarA, list, list2);
                }
            }
        }
    }

    private void l(v vVar, Charset charset) {
        while (true) {
            String strT = vVar.t(charset);
            if (strT == null) {
                return;
            }
            if ("[Script Info]".equalsIgnoreCase(strT)) {
                m(vVar, charset);
            } else if ("[V4+ Styles]".equalsIgnoreCase(strT)) {
                this.f1791d = n(vVar, charset);
            } else if ("[V4 Styles]".equalsIgnoreCase(strT)) {
                m.f("SsaParser", "[V4 Styles] are not supported");
            } else if ("[Events]".equalsIgnoreCase(strT)) {
                return;
            }
        }
    }

    private void m(v vVar, Charset charset) {
        while (true) {
            String strT = vVar.t(charset);
            if (strT == null) {
                return;
            }
            if (vVar.a() != 0 && vVar.h(charset) == '[') {
                return;
            }
            String[] strArrSplit = strT.split(":");
            if (strArrSplit.length == 2) {
                String strE = p254t5.b.e(strArrSplit[0].trim());
                strE.getClass();
                if (strE.equals("playresx")) {
                    this.f1792e = Float.parseFloat(strArrSplit[1].trim());
                } else if (strE.equals("playresy")) {
                    try {
                        this.f1793f = Float.parseFloat(strArrSplit[1].trim());
                    } catch (NumberFormatException unused) {
                    }
                }
            }
        }
    }

    private static Map<String, c> n(v vVar, Charset charset) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        c.a aVarA = null;
        while (true) {
            String strT = vVar.t(charset);
            if (strT == null || (vVar.a() != 0 && vVar.h(charset) == '[')) {
                break;
            }
            if (strT.startsWith("Format:")) {
                aVarA = c.a.a(strT);
            } else if (strT.startsWith("Style:")) {
                if (aVarA == null) {
                    m.h("SsaParser", "Skipping 'Style:' line before 'Format:' line: " + strT);
                } else {
                    c cVarB = c.b(strT, aVarA);
                    if (cVarB != null) {
                        linkedHashMap.put(cVarB.f1794a, cVarB);
                    }
                }
            }
        }
        return linkedHashMap;
    }

    private static long o(String str) {
        Matcher matcher = f1787g.matcher(str.trim());
        if (matcher.matches()) {
            return (Long.parseLong((String) G.h(matcher.group(1))) * 3600000000L) + (Long.parseLong((String) G.h(matcher.group(2))) * 60000000) + (Long.parseLong((String) G.h(matcher.group(3))) * 1000000) + (Long.parseLong((String) G.h(matcher.group(4))) * 10000);
        }
        return -9223372036854775807L;
    }

    private static int p(int i10) {
        switch (i10) {
            case BuildConfig.VERSION_CODE /* -1 */:
                return Integer.MIN_VALUE;
            case 0:
            default:
                m.h("SsaParser", "Unknown alignment: " + i10);
                return Integer.MIN_VALUE;
            case 1:
            case 2:
            case 3:
                return 2;
            case 4:
            case 5:
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
                return 1;
            case e.DOUBLE_FIELD_NUMBER /* 7 */:
            case e.BYTES_FIELD_NUMBER /* 8 */:
            case 9:
                return 0;
        }
    }

    private static int q(int i10) {
        switch (i10) {
            case BuildConfig.VERSION_CODE /* -1 */:
                return Integer.MIN_VALUE;
            case 0:
            default:
                m.h("SsaParser", "Unknown alignment: " + i10);
                return Integer.MIN_VALUE;
            case 1:
            case 4:
            case e.DOUBLE_FIELD_NUMBER /* 7 */:
                return 0;
            case 2:
            case 5:
            case e.BYTES_FIELD_NUMBER /* 8 */:
                return 1;
            case 3:
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
            case 9:
                return 2;
        }
    }

    private static Layout.Alignment r(int i10) {
        switch (i10) {
            case BuildConfig.VERSION_CODE /* -1 */:
                return null;
            case 0:
            default:
                m.h("SsaParser", "Unknown alignment: " + i10);
                return null;
            case 1:
            case 4:
            case e.DOUBLE_FIELD_NUMBER /* 7 */:
                return Layout.Alignment.ALIGN_NORMAL;
            case 2:
            case 5:
            case e.BYTES_FIELD_NUMBER /* 8 */:
                return Layout.Alignment.ALIGN_CENTER;
            case 3:
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
            case 9:
                return Layout.Alignment.ALIGN_OPPOSITE;
        }
    }

    @Override // A1.r
    public void d(byte[] bArr, int i10, int i11, r.b bVar, InterfaceC1472g<A1.e> interfaceC1472g) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        this.f1790c.S(bArr, i11 + i10);
        this.f1790c.U(i10);
        Charset charsetI = i(this.f1790c);
        if (!this.f1788a) {
            l(this.f1790c, charsetI);
        }
        k(this.f1790c, arrayList, arrayList2, charsetI);
        ArrayList arrayList3 = (bVar.f83a == -9223372036854775807L || !bVar.f84b) ? null : new ArrayList();
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            List<L0.a> list = arrayList.get(i12);
            if (!list.isEmpty() || i12 == 0) {
                if (i12 == arrayList.size() - 1) {
                    throw new IllegalStateException();
                }
                long jLongValue = arrayList2.get(i12).longValue();
                long jLongValue2 = arrayList2.get(i12 + 1).longValue() - arrayList2.get(i12).longValue();
                long j10 = bVar.f83a;
                if (j10 == -9223372036854775807L || jLongValue >= j10) {
                    interfaceC1472g.accept(new A1.e(list, jLongValue, jLongValue2));
                } else if (arrayList3 != null) {
                    arrayList3.add(new A1.e(list, jLongValue, jLongValue2));
                }
            }
        }
        if (arrayList3 != null) {
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                interfaceC1472g.accept((A1.e) it.next());
            }
        }
    }

    @Override // A1.r
    public int f() {
        return 1;
    }
}
