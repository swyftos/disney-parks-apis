package androidx.camera.extensions.internal.sessionprocessor;

import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.util.LongSparseArray;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: CaptureResultImageMatcher.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f7648a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LongSparseArray<List<TotalCaptureResult>> f7649b = new LongSparseArray<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Map<TotalCaptureResult, Integer> f7650c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final LongSparseArray<List<d>> f7651d = new LongSparseArray<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    a f7652e;

    /* JADX INFO: compiled from: CaptureResultImageMatcher.java */
    interface a {
        void a(d dVar, TotalCaptureResult totalCaptureResult, int i5);
    }

    c() {
    }

    private <T> void a(LongSparseArray<List<T>> longSparseArray, long j5, T t5) {
        List<T> arrayList = longSparseArray.get(j5);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            longSparseArray.put(j5, arrayList);
        }
        arrayList.add(t5);
    }

    private long f(TotalCaptureResult totalCaptureResult) {
        Long l5 = (Long) totalCaptureResult.get(CaptureResult.SENSOR_TIMESTAMP);
        if (l5 != null) {
            return l5.longValue();
        }
        return -1L;
    }

    private void h() {
        TotalCaptureResult totalCaptureResult;
        d dVar;
        synchronized (this.f7648a) {
            try {
                int size = this.f7649b.size() - 1;
                while (true) {
                    if (size < 0) {
                        totalCaptureResult = null;
                        dVar = null;
                        break;
                    }
                    List<TotalCaptureResult> listValueAt = this.f7649b.valueAt(size);
                    if (!listValueAt.isEmpty()) {
                        totalCaptureResult = listValueAt.get(0);
                        long jF = f(totalCaptureResult);
                        p062m0.h.i(jF == this.f7649b.keyAt(size));
                        List<d> list = this.f7651d.get(jF);
                        if (list != null && !list.isEmpty()) {
                            dVar = list.get(0);
                            j(this.f7651d, jF, dVar);
                            listValueAt.remove(totalCaptureResult);
                            if (!listValueAt.isEmpty()) {
                                break;
                            }
                            this.f7649b.removeAt(size);
                            break;
                        }
                    }
                    size--;
                }
                k();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (dVar == null || totalCaptureResult == null) {
            return;
        }
        i(dVar, totalCaptureResult);
    }

    private void i(d dVar, TotalCaptureResult totalCaptureResult) {
        a aVar;
        Integer num;
        synchronized (this.f7648a) {
            try {
                aVar = this.f7652e;
                if (aVar != null) {
                    num = this.f7650c.get(totalCaptureResult);
                } else {
                    dVar.b();
                    aVar = null;
                    num = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (aVar != null) {
            aVar.a(dVar, totalCaptureResult, num.intValue());
        }
    }

    private <T> void j(LongSparseArray<List<T>> longSparseArray, long j5, T t5) {
        List<T> list = longSparseArray.get(j5);
        if (list != null) {
            list.remove(t5);
            if (list.isEmpty()) {
                longSparseArray.remove(j5);
            }
        }
    }

    private void k() {
        synchronized (this.f7648a) {
            try {
                if (this.f7651d.size() != 0 && this.f7649b.size() != 0) {
                    long jKeyAt = this.f7651d.keyAt(0);
                    Long lValueOf = Long.valueOf(jKeyAt);
                    long jKeyAt2 = this.f7649b.keyAt(0);
                    p062m0.h.a(!Long.valueOf(jKeyAt2).equals(lValueOf));
                    if (jKeyAt2 > jKeyAt) {
                        for (int size = this.f7651d.size() - 1; size >= 0; size--) {
                            if (this.f7651d.keyAt(size) < jKeyAt2) {
                                Iterator<d> it = this.f7651d.valueAt(size).iterator();
                                while (it.hasNext()) {
                                    it.next().b();
                                }
                                this.f7651d.removeAt(size);
                            }
                        }
                    } else {
                        for (int size2 = this.f7649b.size() - 1; size2 >= 0; size2--) {
                            if (this.f7649b.keyAt(size2) < jKeyAt) {
                                this.f7649b.removeAt(size2);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void b(TotalCaptureResult totalCaptureResult) {
        c(totalCaptureResult, 0);
    }

    void c(TotalCaptureResult totalCaptureResult, int i5) {
        synchronized (this.f7648a) {
            try {
                long jF = f(totalCaptureResult);
                if (jF == -1) {
                    return;
                }
                a(this.f7649b, jF, totalCaptureResult);
                this.f7650c.put(totalCaptureResult, Integer.valueOf(i5));
                h();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void d() {
        synchronized (this.f7648a) {
            try {
                this.f7649b.clear();
                for (int i5 = 0; i5 < this.f7651d.size(); i5++) {
                    Iterator<d> it = this.f7651d.get(this.f7651d.keyAt(i5)).iterator();
                    while (it.hasNext()) {
                        it.next().b();
                    }
                }
                this.f7651d.clear();
                this.f7650c.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void e() {
        synchronized (this.f7648a) {
            this.f7652e = null;
        }
    }

    void g(d dVar) {
        synchronized (this.f7648a) {
            a(this.f7651d, dVar.get().getTimestamp(), dVar);
        }
        h();
    }

    void l(a aVar) {
        synchronized (this.f7648a) {
            this.f7652e = aVar;
        }
    }
}
