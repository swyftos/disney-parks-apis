package Lb;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: RunningAverageRssiFilter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public class l implements k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static long f7346b = 20000;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList<b> f7347a = new ArrayList<>();

    /* JADX INFO: compiled from: RunningAverageRssiFilter.java */
    private class b implements Comparable<b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Integer f7348a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f7349b;

        private b() {
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            return this.f7348a.compareTo(bVar.f7348a);
        }
    }

    private synchronized void e() {
        try {
            ArrayList<b> arrayList = new ArrayList<>();
            for (b bVar : this.f7347a) {
                if (SystemClock.elapsedRealtime() - bVar.f7349b < f7346b) {
                    arrayList.add(bVar);
                }
            }
            this.f7347a = arrayList;
            Collections.sort(arrayList);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // Lb.k
    public double a() {
        int i10;
        e();
        int size = this.f7347a.size();
        int i11 = size - 1;
        if (size > 2) {
            int i12 = size / 10;
            i10 = i12 + 1;
            i11 = (size - i12) - 2;
        } else {
            i10 = 0;
        }
        double dIntValue = 0.0d;
        for (int i13 = i10; i13 <= i11; i13++) {
            dIntValue += (double) this.f7347a.get(i13).f7348a.intValue();
        }
        double d10 = dIntValue / ((double) ((i11 - i10) + 1));
        Jb.d.a("RunningAverageRssiFilter", "Running average mRssi based on %s measurements: %s", Integer.valueOf(size), Double.valueOf(d10));
        return d10;
    }

    @Override // Lb.k
    public void b(Integer num) {
        b bVar = new b();
        bVar.f7348a = num;
        bVar.f7349b = SystemClock.elapsedRealtime();
        this.f7347a.add(bVar);
    }

    @Override // Lb.k
    public int c() {
        return this.f7347a.size();
    }

    @Override // Lb.k
    public boolean d() {
        return this.f7347a.size() == 0;
    }
}
