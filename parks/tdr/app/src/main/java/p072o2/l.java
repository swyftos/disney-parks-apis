package p072o2;

import A2.f;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p062m0.d;

/* JADX INFO: compiled from: PerformanceTracker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f19221a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<b> f19222b = new S.b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, f> f19223c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Comparator<d<String, Float>> f19224d = new a();

    /* JADX INFO: compiled from: PerformanceTracker.java */
    class a implements Comparator<d<String, Float>> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(d<String, Float> dVar, d<String, Float> dVar2) {
            float fFloatValue = dVar.f18203b.floatValue();
            float fFloatValue2 = dVar2.f18203b.floatValue();
            if (fFloatValue2 > fFloatValue) {
                return 1;
            }
            return fFloatValue > fFloatValue2 ? -1 : 0;
        }
    }

    /* JADX INFO: compiled from: PerformanceTracker.java */
    public interface b {
        void a(float f5);
    }

    public void a(String str, float f5) {
        if (this.f19221a) {
            f fVar = this.f19223c.get(str);
            if (fVar == null) {
                fVar = new f();
                this.f19223c.put(str, fVar);
            }
            fVar.a(f5);
            if (str.equals("__container")) {
                Iterator<b> it = this.f19222b.iterator();
                while (it.hasNext()) {
                    it.next().a(f5);
                }
            }
        }
    }

    void b(boolean z4) {
        this.f19221a = z4;
    }
}
