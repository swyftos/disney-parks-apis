package p330z3;

import Q3.l;
import android.graphics.Bitmap;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: SizeConfigStrategy.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class m implements k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Bitmap.Config[] f61299d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Bitmap.Config[] f61300e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Bitmap.Config[] f61301f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Bitmap.Config[] f61302g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Bitmap.Config[] f61303h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f61304a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g<b, Bitmap> f61305b = new g<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<Bitmap.Config, NavigableMap<Integer, Integer>> f61306c = new HashMap();

    /* JADX INFO: compiled from: SizeConfigStrategy.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f61307a;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            f61307a = iArr;
            try {
                iArr[Bitmap.Config.ARGB_8888.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f61307a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f61307a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f61307a[Bitmap.Config.ALPHA_8.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: SizeConfigStrategy.java */
    static final class b implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f61308a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f61309b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Bitmap.Config f61310c;

        public b(c cVar) {
            this.f61308a = cVar;
        }

        @Override // p330z3.l
        public void a() {
            this.f61308a.c(this);
        }

        public void b(int i10, Bitmap.Config config) {
            this.f61309b = i10;
            this.f61310c = config;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (this.f61309b == bVar.f61309b && l.e(this.f61310c, bVar.f61310c)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int i10 = this.f61309b * 31;
            Bitmap.Config config = this.f61310c;
            return i10 + (config != null ? config.hashCode() : 0);
        }

        public String toString() {
            return m.h(this.f61309b, this.f61310c);
        }
    }

    /* JADX INFO: compiled from: SizeConfigStrategy.java */
    static class c extends p330z3.c<b> {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p330z3.c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public b a() {
            return new b(this);
        }

        public b e(int i10, Bitmap.Config config) {
            b bVarB = b();
            bVarB.b(i10, config);
            return bVarB;
        }
    }

    static {
        Bitmap.Config[] configArr = (Bitmap.Config[]) Arrays.copyOf(new Bitmap.Config[]{Bitmap.Config.ARGB_8888, null}, 3);
        configArr[configArr.length - 1] = Bitmap.Config.RGBA_F16;
        f61299d = configArr;
        f61300e = configArr;
        f61301f = new Bitmap.Config[]{Bitmap.Config.RGB_565};
        f61302g = new Bitmap.Config[]{Bitmap.Config.ARGB_4444};
        f61303h = new Bitmap.Config[]{Bitmap.Config.ALPHA_8};
    }

    private void f(Integer num, Bitmap bitmap) {
        NavigableMap<Integer, Integer> navigableMapJ = j(bitmap.getConfig());
        Integer num2 = navigableMapJ.get(num);
        if (num2 != null) {
            if (num2.intValue() == 1) {
                navigableMapJ.remove(num);
                return;
            } else {
                navigableMapJ.put(num, Integer.valueOf(num2.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + num + ", removed: " + a(bitmap) + ", this: " + this);
    }

    private b g(int i10, Bitmap.Config config) {
        b bVarE = this.f61304a.e(i10, config);
        for (Bitmap.Config config2 : i(config)) {
            Integer numCeilingKey = j(config2).ceilingKey(Integer.valueOf(i10));
            if (numCeilingKey != null && numCeilingKey.intValue() <= i10 * 8) {
                if (numCeilingKey.intValue() == i10 && (config2 != null ? config2.equals(config) : config == null)) {
                    break;
                    break;
                }
                this.f61304a.c(bVarE);
                return this.f61304a.e(numCeilingKey.intValue(), config2);
            }
        }
        return bVarE;
    }

    static String h(int i10, Bitmap.Config config) {
        return "[" + i10 + "](" + config + ")";
    }

    private static Bitmap.Config[] i(Bitmap.Config config) {
        if (Bitmap.Config.RGBA_F16.equals(config)) {
            return f61300e;
        }
        int i10 = a.f61307a[config.ordinal()];
        if (i10 == 1) {
            return f61299d;
        }
        if (i10 == 2) {
            return f61301f;
        }
        if (i10 != 3) {
            return i10 != 4 ? new Bitmap.Config[]{config} : f61303h;
        }
        return f61302g;
    }

    private NavigableMap<Integer, Integer> j(Bitmap.Config config) {
        NavigableMap<Integer, Integer> navigableMap = this.f61306c.get(config);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f61306c.put(config, treeMap);
        return treeMap;
    }

    @Override // p330z3.k
    public String a(Bitmap bitmap) {
        return h(l.i(bitmap), bitmap.getConfig());
    }

    @Override // p330z3.k
    public String b(int i10, int i11, Bitmap.Config config) {
        return h(l.h(i10, i11, config), config);
    }

    @Override // p330z3.k
    public void c(Bitmap bitmap) {
        b bVarE = this.f61304a.e(l.i(bitmap), bitmap.getConfig());
        this.f61305b.d(bVarE, bitmap);
        NavigableMap<Integer, Integer> navigableMapJ = j(bitmap.getConfig());
        Integer num = navigableMapJ.get(Integer.valueOf(bVarE.f61309b));
        navigableMapJ.put(Integer.valueOf(bVarE.f61309b), Integer.valueOf(num != null ? 1 + num.intValue() : 1));
    }

    @Override // p330z3.k
    public Bitmap d(int i10, int i11, Bitmap.Config config) {
        b bVarG = g(l.h(i10, i11, config), config);
        Bitmap bitmapA = this.f61305b.a(bVarG);
        if (bitmapA != null) {
            f(Integer.valueOf(bVarG.f61309b), bitmapA);
            bitmapA.reconfigure(i10, i11, config);
        }
        return bitmapA;
    }

    @Override // p330z3.k
    public int e(Bitmap bitmap) {
        return l.i(bitmap);
    }

    @Override // p330z3.k
    public Bitmap removeLast() {
        Bitmap bitmapF = this.f61305b.f();
        if (bitmapF != null) {
            f(Integer.valueOf(l.i(bitmapF)), bitmapF);
        }
        return bitmapF;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("SizeConfigStrategy{groupedMap=");
        sb2.append(this.f61305b);
        sb2.append(", sortedSizes=(");
        for (Map.Entry<Bitmap.Config, NavigableMap<Integer, Integer>> entry : this.f61306c.entrySet()) {
            sb2.append(entry.getKey());
            sb2.append('[');
            sb2.append(entry.getValue());
            sb2.append("], ");
        }
        if (!this.f61306c.isEmpty()) {
            sb2.replace(sb2.length() - 2, sb2.length(), "");
        }
        sb2.append(")}");
        return sb2.toString();
    }
}
