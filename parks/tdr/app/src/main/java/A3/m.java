package A3;

import android.graphics.Bitmap;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: SizeConfigStrategy.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class m implements k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Bitmap.Config[] f119d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Bitmap.Config[] f120e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Bitmap.Config[] f121f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Bitmap.Config[] f122g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Bitmap.Config[] f123h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f124a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g<b, Bitmap> f125b = new g<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<Bitmap.Config, NavigableMap<Integer, Integer>> f126c = new HashMap();

    /* JADX INFO: compiled from: SizeConfigStrategy.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f127a;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            f127a = iArr;
            try {
                iArr[Bitmap.Config.ARGB_8888.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f127a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f127a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f127a[Bitmap.Config.ALPHA_8.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: SizeConfigStrategy.java */
    static final class b implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f128a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f129b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Bitmap.Config f130c;

        public b(c cVar) {
            this.f128a = cVar;
        }

        @Override // A3.l
        public void a() {
            this.f128a.c(this);
        }

        public void b(int i5, Bitmap.Config config) {
            this.f129b = i5;
            this.f130c = config;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (this.f129b == bVar.f129b && R3.l.e(this.f130c, bVar.f130c)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int i5 = this.f129b * 31;
            Bitmap.Config config = this.f130c;
            return i5 + (config != null ? config.hashCode() : 0);
        }

        public String toString() {
            return m.h(this.f129b, this.f130c);
        }
    }

    /* JADX INFO: compiled from: SizeConfigStrategy.java */
    static class c extends A3.c<b> {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // A3.c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public b a() {
            return new b(this);
        }

        public b e(int i5, Bitmap.Config config) {
            b bVarB = b();
            bVarB.b(i5, config);
            return bVarB;
        }
    }

    static {
        Bitmap.Config[] configArr = (Bitmap.Config[]) Arrays.copyOf(new Bitmap.Config[]{Bitmap.Config.ARGB_8888, null}, 3);
        configArr[configArr.length - 1] = Bitmap.Config.RGBA_F16;
        f119d = configArr;
        f120e = configArr;
        f121f = new Bitmap.Config[]{Bitmap.Config.RGB_565};
        f122g = new Bitmap.Config[]{Bitmap.Config.ARGB_4444};
        f123h = new Bitmap.Config[]{Bitmap.Config.ALPHA_8};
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

    private b g(int i5, Bitmap.Config config) {
        b bVarE = this.f124a.e(i5, config);
        for (Bitmap.Config config2 : i(config)) {
            Integer numCeilingKey = j(config2).ceilingKey(Integer.valueOf(i5));
            if (numCeilingKey != null && numCeilingKey.intValue() <= i5 * 8) {
                if (numCeilingKey.intValue() == i5 && (config2 != null ? config2.equals(config) : config == null)) {
                    break;
                    break;
                }
                this.f124a.c(bVarE);
                return this.f124a.e(numCeilingKey.intValue(), config2);
            }
        }
        return bVarE;
    }

    static String h(int i5, Bitmap.Config config) {
        return "[" + i5 + "](" + config + ")";
    }

    private static Bitmap.Config[] i(Bitmap.Config config) {
        if (Bitmap.Config.RGBA_F16.equals(config)) {
            return f120e;
        }
        int i5 = a.f127a[config.ordinal()];
        if (i5 == 1) {
            return f119d;
        }
        if (i5 == 2) {
            return f121f;
        }
        if (i5 != 3) {
            return i5 != 4 ? new Bitmap.Config[]{config} : f123h;
        }
        return f122g;
    }

    private NavigableMap<Integer, Integer> j(Bitmap.Config config) {
        NavigableMap<Integer, Integer> navigableMap = this.f126c.get(config);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f126c.put(config, treeMap);
        return treeMap;
    }

    @Override // A3.k
    public String a(Bitmap bitmap) {
        return h(R3.l.i(bitmap), bitmap.getConfig());
    }

    @Override // A3.k
    public String b(int i5, int i6, Bitmap.Config config) {
        return h(R3.l.h(i5, i6, config), config);
    }

    @Override // A3.k
    public void c(Bitmap bitmap) {
        b bVarE = this.f124a.e(R3.l.i(bitmap), bitmap.getConfig());
        this.f125b.d(bVarE, bitmap);
        NavigableMap<Integer, Integer> navigableMapJ = j(bitmap.getConfig());
        Integer num = navigableMapJ.get(Integer.valueOf(bVarE.f129b));
        navigableMapJ.put(Integer.valueOf(bVarE.f129b), Integer.valueOf(num != null ? 1 + num.intValue() : 1));
    }

    @Override // A3.k
    public Bitmap d(int i5, int i6, Bitmap.Config config) {
        b bVarG = g(R3.l.h(i5, i6, config), config);
        Bitmap bitmapA = this.f125b.a(bVarG);
        if (bitmapA != null) {
            f(Integer.valueOf(bVarG.f129b), bitmapA);
            bitmapA.reconfigure(i5, i6, config);
        }
        return bitmapA;
    }

    @Override // A3.k
    public int e(Bitmap bitmap) {
        return R3.l.i(bitmap);
    }

    @Override // A3.k
    public Bitmap removeLast() {
        Bitmap bitmapF = this.f125b.f();
        if (bitmapF != null) {
            f(Integer.valueOf(R3.l.i(bitmapF)), bitmapF);
        }
        return bitmapF;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("SizeConfigStrategy{groupedMap=");
        sb.append(this.f125b);
        sb.append(", sortedSizes=(");
        for (Map.Entry<Bitmap.Config, NavigableMap<Integer, Integer>> entry : this.f126c.entrySet()) {
            sb.append(entry.getKey());
            sb.append('[');
            sb.append(entry.getValue());
            sb.append("], ");
        }
        if (!this.f126c.isEmpty()) {
            sb.replace(sb.length() - 2, sb.length(), "");
        }
        sb.append(")}");
        return sb.toString();
    }
}
