package F1;

import B1.r;
import N0.C0574a;
import N0.G;
import N0.InterfaceC0580g;
import N0.m;
import N0.v;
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
import p123z0.e;
import u5.d;

/* JADX INFO: compiled from: SsaParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class b implements r {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Pattern f883g = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f885b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map<String, c> f887d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f888e = -3.4028235E38f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f889f = -3.4028235E38f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final v f886c = new v();

    public b(List<byte[]> list) {
        if (list == null || list.isEmpty()) {
            this.f884a = false;
            this.f885b = null;
            return;
        }
        this.f884a = true;
        String strG = G.G(list.get(0));
        C0574a.a(strG.startsWith("Format:"));
        this.f885b = (a) C0574a.e(a.a(strG));
        l(new v(list.get(1)), d.c);
    }

    private static int a(long j5, List<Long> list, List<List<M0.a>> list2) {
        int i5;
        int size = list.size() - 1;
        while (true) {
            if (size < 0) {
                i5 = 0;
                break;
            }
            if (list.get(size).longValue() == j5) {
                return size;
            }
            if (list.get(size).longValue() < j5) {
                i5 = size + 1;
                break;
            }
            size--;
        }
        list.add(i5, Long.valueOf(j5));
        list2.add(i5, i5 == 0 ? new ArrayList() : new ArrayList(list2.get(i5 - 1)));
        return i5;
    }

    private static float b(int i5) {
        if (i5 == 0) {
            return 0.05f;
        }
        if (i5 != 1) {
            return i5 != 2 ? -3.4028235E38f : 0.95f;
        }
        return 0.5f;
    }

    private static M0.a h(String str, c cVar, c.b bVar, float f5, float f6) {
        SpannableString spannableString = new SpannableString(str);
        M0.a.b bVarO = new M0.a.b().o(spannableString);
        if (cVar != null) {
            if (cVar.f892c != null) {
                spannableString.setSpan(new ForegroundColorSpan(cVar.f892c.intValue()), 0, spannableString.length(), 33);
            }
            if (cVar.f899j == 3 && cVar.f893d != null) {
                spannableString.setSpan(new BackgroundColorSpan(cVar.f893d.intValue()), 0, spannableString.length(), 33);
            }
            float f7 = cVar.f894e;
            if (f7 != -3.4028235E38f && f6 != -3.4028235E38f) {
                bVarO.q(f7 / f6, 1);
            }
            boolean z4 = cVar.f895f;
            if (z4 && cVar.f896g) {
                spannableString.setSpan(new StyleSpan(3), 0, spannableString.length(), 33);
            } else if (z4) {
                spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
            } else if (cVar.f896g) {
                spannableString.setSpan(new StyleSpan(2), 0, spannableString.length(), 33);
            }
            if (cVar.f897h) {
                spannableString.setSpan(new UnderlineSpan(), 0, spannableString.length(), 33);
            }
            if (cVar.f898i) {
                spannableString.setSpan(new StrikethroughSpan(), 0, spannableString.length(), 33);
            }
        }
        int i5 = bVar.f915a;
        if (i5 == -1) {
            i5 = cVar != null ? cVar.f891b : -1;
        }
        bVarO.p(r(i5)).l(q(i5)).i(p(i5));
        PointF pointF = bVar.f916b;
        if (pointF == null || f6 == -3.4028235E38f || f5 == -3.4028235E38f) {
            bVarO.k(b(bVarO.d()));
            bVarO.h(b(bVarO.c()), 0);
        } else {
            bVarO.k(pointF.x / f5);
            bVarO.h(bVar.f916b.y / f6, 0);
        }
        return bVarO.a();
    }

    private Charset i(v vVar) {
        Charset charsetP = vVar.P();
        return charsetP != null ? charsetP : d.c;
    }

    private void j(String str, a aVar, List<List<M0.a>> list, List<Long> list2) {
        int i5;
        C0574a.a(str.startsWith("Dialogue:"));
        String[] strArrSplit = str.substring(9).split(",", aVar.f882e);
        if (strArrSplit.length != aVar.f882e) {
            m.h("SsaParser", "Skipping dialogue line with fewer columns than format: " + str);
            return;
        }
        long jO = o(strArrSplit[aVar.f878a]);
        if (jO == -9223372036854775807L) {
            m.h("SsaParser", "Skipping invalid timing: " + str);
            return;
        }
        long jO2 = o(strArrSplit[aVar.f879b]);
        if (jO2 == -9223372036854775807L) {
            m.h("SsaParser", "Skipping invalid timing: " + str);
            return;
        }
        Map<String, c> map = this.f887d;
        c cVar = (map == null || (i5 = aVar.f880c) == -1) ? null : map.get(strArrSplit[i5].trim());
        String str2 = strArrSplit[aVar.f881d];
        M0.a aVarH = h(c.b.d(str2).replace("\\N", "\n").replace("\\n", "\n").replace("\\h", " "), cVar, c.b.b(str2), this.f888e, this.f889f);
        int iA = a(jO2, list2, list);
        for (int iA2 = a(jO, list2, list); iA2 < iA; iA2++) {
            list.get(iA2).add(aVarH);
        }
    }

    private void k(v vVar, List<List<M0.a>> list, List<Long> list2, Charset charset) {
        a aVarA = this.f884a ? this.f885b : null;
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
                this.f887d = n(vVar, charset);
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
                String strE = u5.b.e(strArrSplit[0].trim());
                strE.getClass();
                if (strE.equals("playresx")) {
                    this.f888e = Float.parseFloat(strArrSplit[1].trim());
                } else if (strE.equals("playresy")) {
                    try {
                        this.f889f = Float.parseFloat(strArrSplit[1].trim());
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
                        linkedHashMap.put(cVarB.f890a, cVarB);
                    }
                }
            }
        }
        return linkedHashMap;
    }

    private static long o(String str) {
        Matcher matcher = f883g.matcher(str.trim());
        if (matcher.matches()) {
            return (Long.parseLong((String) G.h(matcher.group(1))) * 3600000000L) + (Long.parseLong((String) G.h(matcher.group(2))) * 60000000) + (Long.parseLong((String) G.h(matcher.group(3))) * 1000000) + (Long.parseLong((String) G.h(matcher.group(4))) * 10000);
        }
        return -9223372036854775807L;
    }

    private static int p(int i5) {
        switch (i5) {
            case BuildConfig.VERSION_CODE /* -1 */:
                return Integer.MIN_VALUE;
            case 0:
            default:
                m.h("SsaParser", "Unknown alignment: " + i5);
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

    private static int q(int i5) {
        switch (i5) {
            case BuildConfig.VERSION_CODE /* -1 */:
                return Integer.MIN_VALUE;
            case 0:
            default:
                m.h("SsaParser", "Unknown alignment: " + i5);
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

    private static Layout.Alignment r(int i5) {
        switch (i5) {
            case BuildConfig.VERSION_CODE /* -1 */:
                return null;
            case 0:
            default:
                m.h("SsaParser", "Unknown alignment: " + i5);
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

    @Override // B1.r
    public void f(byte[] bArr, int i5, int i6, r.b bVar, InterfaceC0580g<B1.e> interfaceC0580g) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        this.f886c.S(bArr, i6 + i5);
        this.f886c.U(i5);
        Charset charsetI = i(this.f886c);
        if (!this.f884a) {
            l(this.f886c, charsetI);
        }
        k(this.f886c, arrayList, arrayList2, charsetI);
        ArrayList arrayList3 = (bVar.f189a == -9223372036854775807L || !bVar.f190b) ? null : new ArrayList();
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            List<M0.a> list = arrayList.get(i7);
            if (!list.isEmpty() || i7 == 0) {
                if (i7 == arrayList.size() - 1) {
                    throw new IllegalStateException();
                }
                long jLongValue = arrayList2.get(i7).longValue();
                long jLongValue2 = arrayList2.get(i7 + 1).longValue() - arrayList2.get(i7).longValue();
                long j5 = bVar.f189a;
                if (j5 == -9223372036854775807L || jLongValue >= j5) {
                    interfaceC0580g.accept(new B1.e(list, jLongValue, jLongValue2));
                } else if (arrayList3 != null) {
                    arrayList3.add(new B1.e(list, jLongValue, jLongValue2));
                }
            }
        }
        if (arrayList3 != null) {
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                interfaceC0580g.accept((B1.e) it.next());
            }
        }
    }

    @Override // B1.r
    public int g() {
        return 1;
    }
}
