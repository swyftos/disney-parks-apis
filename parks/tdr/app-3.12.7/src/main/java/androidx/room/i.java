package androidx.room;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: RoomSQLiteQuery.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class i implements S1.e, S1.d {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final TreeMap<Integer, i> f21997i = new TreeMap<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile String f21998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long[] f21999b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final double[] f22000c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final String[] f22001d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final byte[][] f22002e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int[] f22003f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final int f22004g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f22005h;

    private i(int i10) {
        this.f22004g = i10;
        int i11 = i10 + 1;
        this.f22003f = new int[i11];
        this.f21999b = new long[i11];
        this.f22000c = new double[i11];
        this.f22001d = new String[i11];
        this.f22002e = new byte[i11][];
    }

    public static i h(String str, int i10) {
        TreeMap<Integer, i> treeMap = f21997i;
        synchronized (treeMap) {
            try {
                Map.Entry<Integer, i> entryCeilingEntry = treeMap.ceilingEntry(Integer.valueOf(i10));
                if (entryCeilingEntry == null) {
                    i iVar = new i(i10);
                    iVar.i(str, i10);
                    return iVar;
                }
                treeMap.remove(entryCeilingEntry.getKey());
                i value = entryCeilingEntry.getValue();
                value.i(str, i10);
                return value;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void k() {
        TreeMap<Integer, i> treeMap = f21997i;
        if (treeMap.size() <= 15) {
            return;
        }
        int size = treeMap.size() - 10;
        Iterator<Integer> it = treeMap.descendingKeySet().iterator();
        while (true) {
            int i10 = size - 1;
            if (size <= 0) {
                return;
            }
            it.next();
            it.remove();
            size = i10;
        }
    }

    public void D() {
        TreeMap<Integer, i> treeMap = f21997i;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.f22004g), this);
            k();
        }
    }

    @Override // S1.d
    public void O0(int i10) {
        this.f22003f[i10] = 1;
    }

    @Override // S1.e
    public void a(S1.d dVar) {
        for (int i10 = 1; i10 <= this.f22005h; i10++) {
            int i11 = this.f22003f[i10];
            if (i11 == 1) {
                dVar.O0(i10);
            } else if (i11 == 2) {
                dVar.w0(i10, this.f21999b[i10]);
            } else if (i11 == 3) {
                dVar.y(i10, this.f22000c[i10]);
            } else if (i11 == 4) {
                dVar.n0(i10, this.f22001d[i10]);
            } else if (i11 == 5) {
                dVar.x0(i10, this.f22002e[i10]);
            }
        }
    }

    @Override // S1.e
    public String c() {
        return this.f21998a;
    }

    void i(String str, int i10) {
        this.f21998a = str;
        this.f22005h = i10;
    }

    @Override // S1.d
    public void n0(int i10, String str) {
        this.f22003f[i10] = 4;
        this.f22001d[i10] = str;
    }

    @Override // S1.d
    public void w0(int i10, long j10) {
        this.f22003f[i10] = 2;
        this.f21999b[i10] = j10;
    }

    @Override // S1.d
    public void x0(int i10, byte[] bArr) {
        this.f22003f[i10] = 5;
        this.f22002e[i10] = bArr;
    }

    @Override // S1.d
    public void y(int i10, double d10) {
        this.f22003f[i10] = 3;
        this.f22000c[i10] = d10;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
