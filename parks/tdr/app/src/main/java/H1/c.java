package H1;

import N0.C0574a;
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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f1187c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f1188d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f1189e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f1190f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String[] f1191g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f1192h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f1193i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final c f1194j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final HashMap<String, Integer> f1195k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final HashMap<String, Integer> f1196l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private List<c> f1197m;

    private c(String str, String str2, long j5, long j6, g gVar, String[] strArr, String str3, String str4, c cVar) {
        this.f1185a = str;
        this.f1186b = str2;
        this.f1193i = str4;
        this.f1190f = gVar;
        this.f1191g = strArr;
        this.f1187c = str2 != null;
        this.f1188d = j5;
        this.f1189e = j6;
        this.f1192h = (String) C0574a.e(str3);
        this.f1194j = cVar;
        this.f1195k = new HashMap<>();
        this.f1196l = new HashMap<>();
    }

    private void b(Map<String, g> map, M0.a.b bVar, int i5, int i6, int i7) {
        g gVarF = f.f(this.f1190f, this.f1191g, map);
        SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) bVar.e();
        if (spannableStringBuilder == null) {
            spannableStringBuilder = new SpannableStringBuilder();
            bVar.o(spannableStringBuilder);
        }
        SpannableStringBuilder spannableStringBuilder2 = spannableStringBuilder;
        if (gVarF != null) {
            f.a(spannableStringBuilder2, i5, i6, gVarF, this.f1194j, map, i7);
            if ("p".equals(this.f1185a)) {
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

    public static c c(String str, long j5, long j6, g gVar, String[] strArr, String str2, String str3, c cVar) {
        return new c(str, null, j5, j6, gVar, strArr, str2, str3, cVar);
    }

    public static c d(String str) {
        return new c(null, f.b(str), -9223372036854775807L, -9223372036854775807L, null, null, "", null, null);
    }

    private static void e(SpannableStringBuilder spannableStringBuilder) {
        for (a aVar : (a[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), a.class)) {
            spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(aVar), spannableStringBuilder.getSpanEnd(aVar), "");
        }
        for (int i5 = 0; i5 < spannableStringBuilder.length(); i5++) {
            if (spannableStringBuilder.charAt(i5) == ' ') {
                int i6 = i5 + 1;
                int i7 = i6;
                while (i7 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i7) == ' ') {
                    i7++;
                }
                int i8 = i7 - i6;
                if (i8 > 0) {
                    spannableStringBuilder.delete(i5, i8 + i5);
                }
            }
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(0) == ' ') {
            spannableStringBuilder.delete(0, 1);
        }
        for (int i9 = 0; i9 < spannableStringBuilder.length() - 1; i9++) {
            if (spannableStringBuilder.charAt(i9) == '\n') {
                int i10 = i9 + 1;
                if (spannableStringBuilder.charAt(i10) == ' ') {
                    spannableStringBuilder.delete(i10, i9 + 2);
                }
            }
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == ' ') {
            spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
        }
        for (int i11 = 0; i11 < spannableStringBuilder.length() - 1; i11++) {
            if (spannableStringBuilder.charAt(i11) == ' ') {
                int i12 = i11 + 1;
                if (spannableStringBuilder.charAt(i12) == '\n') {
                    spannableStringBuilder.delete(i11, i12);
                }
            }
        }
        if (spannableStringBuilder.length() <= 0 || spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
            return;
        }
        spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
    }

    private void i(TreeSet<Long> treeSet, boolean z4) {
        boolean zEquals = "p".equals(this.f1185a);
        boolean zEquals2 = "div".equals(this.f1185a);
        if (z4 || zEquals || (zEquals2 && this.f1193i != null)) {
            long j5 = this.f1188d;
            if (j5 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j5));
            }
            long j6 = this.f1189e;
            if (j6 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j6));
            }
        }
        if (this.f1197m == null) {
            return;
        }
        for (int i5 = 0; i5 < this.f1197m.size(); i5++) {
            this.f1197m.get(i5).i(treeSet, z4 || zEquals);
        }
    }

    private static SpannableStringBuilder k(String str, Map<String, M0.a.b> map) {
        if (!map.containsKey(str)) {
            M0.a.b bVar = new M0.a.b();
            bVar.o(new SpannableStringBuilder());
            map.put(str, bVar);
        }
        return (SpannableStringBuilder) C0574a.e(map.get(str).e());
    }

    private void n(long j5, String str, List<Pair<String, String>> list) {
        if (!"".equals(this.f1192h)) {
            str = this.f1192h;
        }
        if (m(j5) && "div".equals(this.f1185a) && this.f1193i != null) {
            list.add(new Pair<>(str, this.f1193i));
            return;
        }
        for (int i5 = 0; i5 < g(); i5++) {
            f(i5).n(j5, str, list);
        }
    }

    private void o(long j5, Map<String, g> map, Map<String, e> map2, String str, Map<String, M0.a.b> map3) {
        if (m(j5)) {
            String str2 = "".equals(this.f1192h) ? str : this.f1192h;
            Iterator<Map.Entry<String, Integer>> it = this.f1196l.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<String, Integer> next = it.next();
                String key = next.getKey();
                int iIntValue = this.f1195k.containsKey(key) ? this.f1195k.get(key).intValue() : 0;
                int iIntValue2 = next.getValue().intValue();
                if (iIntValue != iIntValue2) {
                    b(map, (M0.a.b) C0574a.e(map3.get(key)), iIntValue, iIntValue2, ((e) C0574a.e(map2.get(str2))).f1221j);
                }
            }
            for (int i5 = 0; i5 < g(); i5++) {
                f(i5).o(j5, map, map2, str2, map3);
            }
        }
    }

    private void p(long j5, boolean z4, String str, Map<String, M0.a.b> map) {
        this.f1195k.clear();
        this.f1196l.clear();
        if ("metadata".equals(this.f1185a)) {
            return;
        }
        if (!"".equals(this.f1192h)) {
            str = this.f1192h;
        }
        String str2 = str;
        if (this.f1187c && z4) {
            k(str2, map).append((CharSequence) C0574a.e(this.f1186b));
            return;
        }
        if ("br".equals(this.f1185a) && z4) {
            k(str2, map).append('\n');
            return;
        }
        if (m(j5)) {
            for (Map.Entry<String, M0.a.b> entry : map.entrySet()) {
                this.f1195k.put(entry.getKey(), Integer.valueOf(((CharSequence) C0574a.e(entry.getValue().e())).length()));
            }
            boolean zEquals = "p".equals(this.f1185a);
            int i5 = 0;
            while (i5 < g()) {
                f(i5).p(j5, z4 || zEquals, str2, map);
                i5++;
                j5 = j5;
                map = map;
            }
            Map<String, M0.a.b> map2 = map;
            if (zEquals) {
                f.c(k(str2, map2));
            }
            for (Map.Entry<String, M0.a.b> entry2 : map2.entrySet()) {
                this.f1196l.put(entry2.getKey(), Integer.valueOf(((CharSequence) C0574a.e(entry2.getValue().e())).length()));
            }
        }
    }

    public void a(c cVar) {
        if (this.f1197m == null) {
            this.f1197m = new ArrayList();
        }
        this.f1197m.add(cVar);
    }

    public c f(int i5) {
        List<c> list = this.f1197m;
        if (list != null) {
            return list.get(i5);
        }
        throw new IndexOutOfBoundsException();
    }

    public int g() {
        List<c> list = this.f1197m;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public List<M0.a> h(long j5, Map<String, g> map, Map<String, e> map2, Map<String, String> map3) {
        List<Pair<String, String>> arrayList = new ArrayList<>();
        n(j5, this.f1192h, arrayList);
        TreeMap treeMap = new TreeMap();
        p(j5, false, this.f1192h, treeMap);
        o(j5, map, map2, this.f1192h, treeMap);
        ArrayList arrayList2 = new ArrayList();
        for (Pair<String, String> pair : arrayList) {
            String str = map3.get(pair.second);
            if (str != null) {
                byte[] bArrDecode = Base64.decode(str, 0);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                e eVar = (e) C0574a.e(map2.get(pair.first));
                arrayList2.add(new M0.a.b().f(bitmapDecodeByteArray).k(eVar.f1213b).l(0).h(eVar.f1214c, 0).i(eVar.f1216e).n(eVar.f1217f).g(eVar.f1218g).r(eVar.f1221j).a());
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            e eVar2 = (e) C0574a.e(map2.get(entry.getKey()));
            M0.a.b bVar = (M0.a.b) entry.getValue();
            e((SpannableStringBuilder) C0574a.e(bVar.e()));
            bVar.h(eVar2.f1214c, eVar2.f1215d);
            bVar.i(eVar2.f1216e);
            bVar.k(eVar2.f1213b);
            bVar.n(eVar2.f1217f);
            bVar.q(eVar2.f1220i, eVar2.f1219h);
            bVar.r(eVar2.f1221j);
            arrayList2.add(bVar.a());
        }
        return arrayList2;
    }

    public long[] j() {
        TreeSet<Long> treeSet = new TreeSet<>();
        int i5 = 0;
        i(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator<Long> it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i5] = it.next().longValue();
            i5++;
        }
        return jArr;
    }

    public String[] l() {
        return this.f1191g;
    }

    public boolean m(long j5) {
        long j6 = this.f1188d;
        if (j6 == -9223372036854775807L && this.f1189e == -9223372036854775807L) {
            return true;
        }
        if (j6 <= j5 && this.f1189e == -9223372036854775807L) {
            return true;
        }
        if (j6 != -9223372036854775807L || j5 >= this.f1189e) {
            return j6 <= j5 && j5 < this.f1189e;
        }
        return true;
    }
}
