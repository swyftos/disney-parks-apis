package p173n2;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p146l0.d;
import p329z2.f;

/* JADX INFO: compiled from: PerformanceTracker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f48815a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<b> f48816b = new S.b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, f> f48817c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Comparator<d<String, Float>> f48818d = new a();

    /* JADX INFO: compiled from: PerformanceTracker.java */
    class a implements Comparator<d<String, Float>> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(d<String, Float> dVar, d<String, Float> dVar2) {
            float fFloatValue = dVar.f47325b.floatValue();
            float fFloatValue2 = dVar2.f47325b.floatValue();
            if (fFloatValue2 > fFloatValue) {
                return 1;
            }
            return fFloatValue > fFloatValue2 ? -1 : 0;
        }
    }

    /* JADX INFO: compiled from: PerformanceTracker.java */
    public interface b {
        void a(float f10);
    }

    public void a(String str, float f10) {
        if (this.f48815a) {
            f fVar = this.f48817c.get(str);
            if (fVar == null) {
                fVar = new f();
                this.f48817c.put(str, fVar);
            }
            fVar.a(f10);
            if (str.equals("__container")) {
                Iterator<b> it = this.f48816b.iterator();
                while (it.hasNext()) {
                    it.next().a(f10);
                }
            }
        }
    }

    void b(boolean z10) {
        this.f48815a = z10;
    }
}
