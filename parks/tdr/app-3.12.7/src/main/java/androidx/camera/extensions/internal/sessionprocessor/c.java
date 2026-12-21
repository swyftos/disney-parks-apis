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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f17000a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LongSparseArray<List<TotalCaptureResult>> f17001b = new LongSparseArray<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Map<TotalCaptureResult, Integer> f17002c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final LongSparseArray<List<d>> f17003d = new LongSparseArray<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    a f17004e;

    /* JADX INFO: compiled from: CaptureResultImageMatcher.java */
    interface a {
        void a(d dVar, TotalCaptureResult totalCaptureResult, int i10);
    }

    c() {
    }

    private <T> void a(LongSparseArray<List<T>> longSparseArray, long j10, T t10) {
        List<T> arrayList = longSparseArray.get(j10);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            longSparseArray.put(j10, arrayList);
        }
        arrayList.add(t10);
    }

    private long f(TotalCaptureResult totalCaptureResult) {
        Long l10 = (Long) totalCaptureResult.get(CaptureResult.SENSOR_TIMESTAMP);
        if (l10 != null) {
            return l10.longValue();
        }
        return -1L;
    }

    private void h() {
        TotalCaptureResult totalCaptureResult;
        d dVar;
        synchronized (this.f17000a) {
            try {
                int size = this.f17001b.size() - 1;
                while (true) {
                    if (size < 0) {
                        totalCaptureResult = null;
                        dVar = null;
                        break;
                    }
                    List<TotalCaptureResult> listValueAt = this.f17001b.valueAt(size);
                    if (!listValueAt.isEmpty()) {
                        totalCaptureResult = listValueAt.get(0);
                        long jF = f(totalCaptureResult);
                        p146l0.h.i(jF == this.f17001b.keyAt(size));
                        List<d> list = this.f17003d.get(jF);
                        if (list != null && !list.isEmpty()) {
                            dVar = list.get(0);
                            j(this.f17003d, jF, dVar);
                            listValueAt.remove(totalCaptureResult);
                            if (!listValueAt.isEmpty()) {
                                break;
                            }
                            this.f17001b.removeAt(size);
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
        synchronized (this.f17000a) {
            try {
                aVar = this.f17004e;
                if (aVar != null) {
                    num = this.f17002c.get(totalCaptureResult);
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

    private <T> void j(LongSparseArray<List<T>> longSparseArray, long j10, T t10) {
        List<T> list = longSparseArray.get(j10);
        if (list != null) {
            list.remove(t10);
            if (list.isEmpty()) {
                longSparseArray.remove(j10);
            }
        }
    }

    private void k() {
        synchronized (this.f17000a) {
            try {
                if (this.f17003d.size() != 0 && this.f17001b.size() != 0) {
                    long jKeyAt = this.f17003d.keyAt(0);
                    Long lValueOf = Long.valueOf(jKeyAt);
                    long jKeyAt2 = this.f17001b.keyAt(0);
                    p146l0.h.a(!Long.valueOf(jKeyAt2).equals(lValueOf));
                    if (jKeyAt2 > jKeyAt) {
                        for (int size = this.f17003d.size() - 1; size >= 0; size--) {
                            if (this.f17003d.keyAt(size) < jKeyAt2) {
                                Iterator<d> it = this.f17003d.valueAt(size).iterator();
                                while (it.hasNext()) {
                                    it.next().b();
                                }
                                this.f17003d.removeAt(size);
                            }
                        }
                    } else {
                        for (int size2 = this.f17001b.size() - 1; size2 >= 0; size2--) {
                            if (this.f17001b.keyAt(size2) < jKeyAt) {
                                this.f17001b.removeAt(size2);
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

    void c(TotalCaptureResult totalCaptureResult, int i10) {
        synchronized (this.f17000a) {
            try {
                long jF = f(totalCaptureResult);
                if (jF == -1) {
                    return;
                }
                a(this.f17001b, jF, totalCaptureResult);
                this.f17002c.put(totalCaptureResult, Integer.valueOf(i10));
                h();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void d() {
        synchronized (this.f17000a) {
            try {
                this.f17001b.clear();
                for (int i10 = 0; i10 < this.f17003d.size(); i10++) {
                    Iterator<d> it = this.f17003d.get(this.f17003d.keyAt(i10)).iterator();
                    while (it.hasNext()) {
                        it.next().b();
                    }
                }
                this.f17003d.clear();
                this.f17002c.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void e() {
        synchronized (this.f17000a) {
            this.f17004e = null;
        }
    }

    void g(d dVar) {
        synchronized (this.f17000a) {
            a(this.f17003d, dVar.get().getTimestamp(), dVar);
        }
        h();
    }

    void l(a aVar) {
        synchronized (this.f17000a) {
            this.f17004e = aVar;
        }
    }
}
