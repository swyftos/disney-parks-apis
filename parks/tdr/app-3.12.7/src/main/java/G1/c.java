package G1;

import M0.C1466a;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: compiled from: TtmlNode.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2250b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f2251c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f2252d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f2253e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f2254f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String[] f2255g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f2256h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f2257i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final c f2258j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final HashMap<String, Integer> f2259k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final HashMap<String, Integer> f2260l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private List<c> f2261m;

    private c(String str, String str2, long j10, long j11, g gVar, String[] strArr, String str3, String str4, c cVar) {
        this.f2249a = str;
        this.f2250b = str2;
        this.f2257i = str4;
        this.f2254f = gVar;
        this.f2255g = strArr;
        this.f2251c = str2 != null;
        this.f2252d = j10;
        this.f2253e = j11;
        this.f2256h = (String) C1466a.e(str3);
        this.f2258j = cVar;
        this.f2259k = new HashMap<>();
        this.f2260l = new HashMap<>();
    }

    private void b(Map<String, g> map, L0.a.b bVar, int i10, int i11, int i12) {
        g gVarF = f.f(this.f2254f, this.f2255g, map);
        SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) bVar.e();
        if (spannableStringBuilder == null) {
            spannableStringBuilder = new SpannableStringBuilder();
            bVar.o(spannableStringBuilder);
        }
        SpannableStringBuilder spannableStringBuilder2 = spannableStringBuilder;
        if (gVarF != null) {
            f.a(spannableStringBuilder2, i10, i11, gVarF, this.f2258j, map, i12);
            if ("p".equals(this.f2249a)) {
                if (gVarF.k() != Float.MAX_VALUE) {
                    bVar.m((gVarF.k() * (-90.0f)) / 100.0f);
                }
                if (gVarF.m() != null) {
                    bVar.p(gVarF.m());
                }
                if (gVarF.h() != null) {
                    bVar.j(gVarF.h());
                }
            }
        }
    }

    public static c c(String str, long j10, long j11, g gVar, String[] strArr, String str2, String str3, c cVar) {
        return new c(str, null, j10, j11, gVar, strArr, str2, str3, cVar);
    }

    public static c d(String str) {
        return new c(null, f.b(str), -9223372036854775807L, -9223372036854775807L, null, null, "", null, null);
    }

    private static void e(SpannableStringBuilder spannableStringBuilder) {
        for (a aVar : (a[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), a.class)) {
            spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(aVar), spannableStringBuilder.getSpanEnd(aVar), "");
        }
        for (int i10 = 0; i10 < spannableStringBuilder.length(); i10++) {
            if (spannableStringBuilder.charAt(i10) == ' ') {
                int i11 = i10 + 1;
                int i12 = i11;
                while (i12 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i12) == ' ') {
                    i12++;
                }
                int i13 = i12 - i11;
                if (i13 > 0) {
                    spannableStringBuilder.delete(i10, i13 + i10);
                }
            }
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(0) == ' ') {
            spannableStringBuilder.delete(0, 1);
        }
        for (int i14 = 0; i14 < spannableStringBuilder.length() - 1; i14++) {
            if (spannableStringBuilder.charAt(i14) == '\n') {
                int i15 = i14 + 1;
                if (spannableStringBuilder.charAt(i15) == ' ') {
                    spannableStringBuilder.delete(i15, i14 + 2);
                }
            }
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == ' ') {
            spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
        }
        for (int i16 = 0; i16 < spannableStringBuilder.length() - 1; i16++) {
            if (spannableStringBuilder.charAt(i16) == ' ') {
                int i17 = i16 + 1;
                if (spannableStringBuilder.charAt(i17) == '\n') {
                    spannableStringBuilder.delete(i16, i17);
                }
            }
        }
        if (spannableStringBuilder.length() <= 0 || spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
            return;
        }
        spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
    }

    private void i(TreeSet<Long> treeSet, boolean z10) {
        boolean zEquals = "p".equals(this.f2249a);
        boolean zEquals2 = "div".equals(this.f2249a);
        if (z10 || zEquals || (zEquals2 && this.f2257i != null)) {
            long j10 = this.f2252d;
            if (j10 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j10));
            }
            long j11 = this.f2253e;
            if (j11 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j11));
            }
        }
        if (this.f2261m == null) {
            return;
        }
        for (int i10 = 0; i10 < this.f2261m.size(); i10++) {
            this.f2261m.get(i10).i(treeSet, z10 || zEquals);
        }
    }

    private static SpannableStringBuilder k(String str, Map<String, L0.a.b> map) {
        if (!map.containsKey(str)) {
            L0.a.b bVar = new L0.a.b();
            bVar.o(new SpannableStringBuilder());
            map.put(str, bVar);
        }
        return (SpannableStringBuilder) C1466a.e(map.get(str).e());
    }

    private void n(long j10, String str, List<Pair<String, String>> list) {
        if (!"".equals(this.f2256h)) {
            str = this.f2256h;
        }
        if (m(j10) && "div".equals(this.f2249a) && this.f2257i != null) {
            list.add(new Pair<>(str, this.f2257i));
            return;
        }
        for (int i10 = 0; i10 < g(); i10++) {
            f(i10).n(j10, str, list);
        }
    }

    private void o(long j10, Map<String, g> map, Map<String, e> map2, String str, Map<String, L0.a.b> map3) {
        if (m(j10)) {
            String str2 = "".equals(this.f2256h) ? str : this.f2256h;
            Iterator<Map.Entry<String, Integer>> it = this.f2260l.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<String, Integer> next = it.next();
                String key = next.getKey();
                int iIntValue = this.f2259k.containsKey(key) ? this.f2259k.get(key).intValue() : 0;
                int iIntValue2 = next.getValue().intValue();
                if (iIntValue != iIntValue2) {
                    b(map, (L0.a.b) C1466a.e(map3.get(key)), iIntValue, iIntValue2, ((e) C1466a.e(map2.get(str2))).f2285j);
                }
            }
            for (int i10 = 0; i10 < g(); i10++) {
                f(i10).o(j10, map, map2, str2, map3);
            }
        }
    }

    private void p(long j10, boolean z10, String str, Map<String, L0.a.b> map) {
        this.f2259k.clear();
        this.f2260l.clear();
        if ("metadata".equals(this.f2249a)) {
            return;
        }
        if (!"".equals(this.f2256h)) {
            str = this.f2256h;
        }
        String str2 = str;
        if (this.f2251c && z10) {
            k(str2, map).append((CharSequence) C1466a.e(this.f2250b));
            return;
        }
        if ("br".equals(this.f2249a) && z10) {
            k(str2, map).append('\n');
            return;
        }
        if (m(j10)) {
            for (Map.Entry<String, L0.a.b> entry : map.entrySet()) {
                this.f2259k.put(entry.getKey(), Integer.valueOf(((CharSequence) C1466a.e(entry.getValue().e())).length()));
            }
            boolean zEquals = "p".equals(this.f2249a);
            int i10 = 0;
            while (i10 < g()) {
                f(i10).p(j10, z10 || zEquals, str2, map);
                i10++;
                j10 = j10;
                map = map;
            }
            Map<String, L0.a.b> map2 = map;
            if (zEquals) {
                f.c(k(str2, map2));
            }
            for (Map.Entry<String, L0.a.b> entry2 : map2.entrySet()) {
                this.f2260l.put(entry2.getKey(), Integer.valueOf(((CharSequence) C1466a.e(entry2.getValue().e())).length()));
            }
        }
    }

    public void a(c cVar) {
        if (this.f2261m == null) {
            this.f2261m = new ArrayList();
        }
        this.f2261m.add(cVar);
    }

    public c f(int i10) {
        List<c> list = this.f2261m;
        if (list != null) {
            return list.get(i10);
        }
        throw new IndexOutOfBoundsException();
    }

    public int g() {
        List<c> list = this.f2261m;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public List<L0.a> h(long j10, Map<String, g> map, Map<String, e> map2, Map<String, String> map3) {
        List<Pair<String, String>> arrayList = new ArrayList<>();
        n(j10, this.f2256h, arrayList);
        TreeMap treeMap = new TreeMap();
        p(j10, false, this.f2256h, treeMap);
        o(j10, map, map2, this.f2256h, treeMap);
        ArrayList arrayList2 = new ArrayList();
        for (Pair<String, String> pair : arrayList) {
            String str = map3.get(pair.second);
            if (str != null) {
                byte[] bArrDecode = Base64.decode(str, 0);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                e eVar = (e) C1466a.e(map2.get(pair.first));
                arrayList2.add(new L0.a.b().f(bitmapDecodeByteArray).k(eVar.f2277b).l(0).h(eVar.f2278c, 0).i(eVar.f2280e).n(eVar.f2281f).g(eVar.f2282g).r(eVar.f2285j).a());
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            e eVar2 = (e) C1466a.e(map2.get(entry.getKey()));
            L0.a.b bVar = (L0.a.b) entry.getValue();
            e((SpannableStringBuilder) C1466a.e(bVar.e()));
            bVar.h(eVar2.f2278c, eVar2.f2279d);
            bVar.i(eVar2.f2280e);
            bVar.k(eVar2.f2277b);
            bVar.n(eVar2.f2281f);
            bVar.q(eVar2.f2284i, eVar2.f2283h);
            bVar.r(eVar2.f2285j);
            arrayList2.add(bVar.a());
        }
        return arrayList2;
    }

    public long[] j() {
        TreeSet<Long> treeSet = new TreeSet<>();
        int i10 = 0;
        i(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator<Long> it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i10] = it.next().longValue();
            i10++;
        }
        return jArr;
    }

    public String[] l() {
        return this.f2255g;
    }

    public boolean m(long j10) {
        long j11 = this.f2252d;
        if (j11 == -9223372036854775807L && this.f2253e == -9223372036854775807L) {
            return true;
        }
        if (j11 <= j10 && this.f2253e == -9223372036854775807L) {
            return true;
        }
        if (j11 != -9223372036854775807L || j10 >= this.f2253e) {
            return j11 <= j10 && j10 < this.f2253e;
        }
        return true;
    }
}
