package androidx.room;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: RoomSQLiteQuery.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class i implements T1.e, T1.d {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final TreeMap<Integer, i> f12645i = new TreeMap<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile String f12646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long[] f12647b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final double[] f12648c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final String[] f12649d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final byte[][] f12650e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int[] f12651f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final int f12652g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f12653h;

    private i(int i5) {
        this.f12652g = i5;
        int i6 = i5 + 1;
        this.f12651f = new int[i6];
        this.f12647b = new long[i6];
        this.f12648c = new double[i6];
        this.f12649d = new String[i6];
        this.f12650e = new byte[i6][];
    }

    public static i h(String str, int i5) {
        TreeMap<Integer, i> treeMap = f12645i;
        synchronized (treeMap) {
            try {
                Map.Entry<Integer, i> entryCeilingEntry = treeMap.ceilingEntry(Integer.valueOf(i5));
                if (entryCeilingEntry == null) {
                    i iVar = new i(i5);
                    iVar.i(str, i5);
                    return iVar;
                }
                treeMap.remove(entryCeilingEntry.getKey());
                i value = entryCeilingEntry.getValue();
                value.i(str, i5);
                return value;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void k() {
        TreeMap<Integer, i> treeMap = f12645i;
        if (treeMap.size() <= 15) {
            return;
        }
        int size = treeMap.size() - 10;
        Iterator<Integer> it = treeMap.descendingKeySet().iterator();
        while (true) {
            int i5 = size - 1;
            if (size <= 0) {
                return;
            }
            it.next();
            it.remove();
            size = i5;
        }
    }

    public void E() {
        TreeMap<Integer, i> treeMap = f12645i;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.f12652g), this);
            k();
        }
    }

    @Override // T1.d
    public void O0(int i5) {
        this.f12651f[i5] = 1;
    }

    @Override // T1.e
    public void a(T1.d dVar) {
        for (int i5 = 1; i5 <= this.f12653h; i5++) {
            int i6 = this.f12651f[i5];
            if (i6 == 1) {
                dVar.O0(i5);
            } else if (i6 == 2) {
                dVar.u0(i5, this.f12647b[i5]);
            } else if (i6 == 3) {
                dVar.w(i5, this.f12648c[i5]);
            } else if (i6 == 4) {
                dVar.k0(i5, this.f12649d[i5]);
            } else if (i6 == 5) {
                dVar.v0(i5, this.f12650e[i5]);
            }
        }
    }

    @Override // T1.e
    public String c() {
        return this.f12646a;
    }

    void i(String str, int i5) {
        this.f12646a = str;
        this.f12653h = i5;
    }

    @Override // T1.d
    public void k0(int i5, String str) {
        this.f12651f[i5] = 4;
        this.f12649d[i5] = str;
    }

    @Override // T1.d
    public void u0(int i5, long j5) {
        this.f12651f[i5] = 2;
        this.f12647b[i5] = j5;
    }

    @Override // T1.d
    public void v0(int i5, byte[] bArr) {
        this.f12651f[i5] = 5;
        this.f12650e[i5] = bArr;
    }

    @Override // T1.d
    public void w(int i5, double d5) {
        this.f12651f[i5] = 3;
        this.f12648c[i5] = d5;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
