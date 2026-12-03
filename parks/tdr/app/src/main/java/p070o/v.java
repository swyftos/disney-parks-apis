package p070o;

import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Size;
import java.util.HashMap;
import java.util.Map;
import p084r.m;
import p098u.O;

/* JADX INFO: compiled from: StreamConfigurationMapCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f19070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m f19071b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<Integer, Size[]> f19072c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<Integer, Size[]> f19073d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<Class<?>, Size[]> f19074e = new HashMap();

    /* JADX INFO: compiled from: StreamConfigurationMapCompat.java */
    interface a {
        StreamConfigurationMap a();

        Size[] b(int i5);

        int[] c();

        Size[] d(int i5);
    }

    private v(StreamConfigurationMap streamConfigurationMap, m mVar) {
        this.f19070a = new w(streamConfigurationMap);
        this.f19071b = mVar;
    }

    static v e(StreamConfigurationMap streamConfigurationMap, m mVar) {
        return new v(streamConfigurationMap, mVar);
    }

    public Size[] a(int i5) {
        if (this.f19073d.containsKey(Integer.valueOf(i5))) {
            if (this.f19073d.get(Integer.valueOf(i5)) == null) {
                return null;
            }
            return (Size[]) this.f19073d.get(Integer.valueOf(i5)).clone();
        }
        Size[] sizeArrD = this.f19070a.d(i5);
        if (sizeArrD != null && sizeArrD.length > 0) {
            sizeArrD = this.f19071b.b(sizeArrD, i5);
        }
        this.f19073d.put(Integer.valueOf(i5), sizeArrD);
        if (sizeArrD != null) {
            return (Size[]) sizeArrD.clone();
        }
        return null;
    }

    public int[] b() {
        int[] iArrC = this.f19070a.c();
        if (iArrC == null) {
            return null;
        }
        return (int[]) iArrC.clone();
    }

    public Size[] c(int i5) {
        if (this.f19072c.containsKey(Integer.valueOf(i5))) {
            if (this.f19072c.get(Integer.valueOf(i5)) == null) {
                return null;
            }
            return (Size[]) this.f19072c.get(Integer.valueOf(i5)).clone();
        }
        Size[] sizeArrB = this.f19070a.b(i5);
        if (sizeArrB != null && sizeArrB.length != 0) {
            Size[] sizeArrB2 = this.f19071b.b(sizeArrB, i5);
            this.f19072c.put(Integer.valueOf(i5), sizeArrB2);
            return (Size[]) sizeArrB2.clone();
        }
        O.l("StreamConfigurationMapCompat", "Retrieved output sizes array is null or empty for format " + i5);
        return sizeArrB;
    }

    public StreamConfigurationMap d() {
        return this.f19070a.a();
    }
}
