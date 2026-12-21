package p183o;

import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Size;
import java.util.HashMap;
import java.util.Map;
import p222r.m;
import p261u.O;

/* JADX INFO: compiled from: StreamConfigurationMapCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f49209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m f49210b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<Integer, Size[]> f49211c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<Integer, Size[]> f49212d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<Class<?>, Size[]> f49213e = new HashMap();

    /* JADX INFO: compiled from: StreamConfigurationMapCompat.java */
    interface a {
        StreamConfigurationMap a();

        Size[] b(int i10);

        int[] c();

        Size[] d(int i10);
    }

    private v(StreamConfigurationMap streamConfigurationMap, m mVar) {
        this.f49209a = new w(streamConfigurationMap);
        this.f49210b = mVar;
    }

    static v e(StreamConfigurationMap streamConfigurationMap, m mVar) {
        return new v(streamConfigurationMap, mVar);
    }

    public Size[] a(int i10) {
        if (this.f49212d.containsKey(Integer.valueOf(i10))) {
            if (this.f49212d.get(Integer.valueOf(i10)) == null) {
                return null;
            }
            return (Size[]) this.f49212d.get(Integer.valueOf(i10)).clone();
        }
        Size[] sizeArrD = this.f49209a.d(i10);
        if (sizeArrD != null && sizeArrD.length > 0) {
            sizeArrD = this.f49210b.b(sizeArrD, i10);
        }
        this.f49212d.put(Integer.valueOf(i10), sizeArrD);
        if (sizeArrD != null) {
            return (Size[]) sizeArrD.clone();
        }
        return null;
    }

    public int[] b() {
        int[] iArrC = this.f49209a.c();
        if (iArrC == null) {
            return null;
        }
        return (int[]) iArrC.clone();
    }

    public Size[] c(int i10) {
        if (this.f49211c.containsKey(Integer.valueOf(i10))) {
            if (this.f49211c.get(Integer.valueOf(i10)) == null) {
                return null;
            }
            return (Size[]) this.f49211c.get(Integer.valueOf(i10)).clone();
        }
        Size[] sizeArrB = this.f49209a.b(i10);
        if (sizeArrB != null && sizeArrB.length != 0) {
            Size[] sizeArrB2 = this.f49210b.b(sizeArrB, i10);
            this.f49211c.put(Integer.valueOf(i10), sizeArrB2);
            return (Size[]) sizeArrB2.clone();
        }
        O.l("StreamConfigurationMapCompat", "Retrieved output sizes array is null or empty for format " + i10);
        return sizeArrB;
    }

    public StreamConfigurationMap d() {
        return this.f49209a.a();
    }
}
