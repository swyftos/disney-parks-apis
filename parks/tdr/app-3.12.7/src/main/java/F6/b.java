package F6;

import com.google.android.gms.common.internal.C2607l;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f2015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f2016b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f2017c;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f2018a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f2019b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Executor f2020c;

        public b a() {
            return new b(this.f2018a, this.f2019b, this.f2020c, null, null);
        }

        public a b(int i10, int... iArr) {
            this.f2018a = i10;
            if (iArr != null) {
                for (int i11 : iArr) {
                    this.f2018a = i11 | this.f2018a;
                }
            }
            return this;
        }
    }

    /* synthetic */ b(int i10, boolean z10, Executor executor, d dVar, e eVar) {
        this.f2015a = i10;
        this.f2016b = z10;
        this.f2017c = executor;
    }

    public final int a() {
        return this.f2015a;
    }

    public final d b() {
        return null;
    }

    public final Executor c() {
        return this.f2017c;
    }

    public final boolean d() {
        return this.f2016b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f2015a == bVar.f2015a && this.f2016b == bVar.f2016b && C2607l.a(this.f2017c, bVar.f2017c) && C2607l.a(null, null);
    }

    public int hashCode() {
        return C2607l.b(Integer.valueOf(this.f2015a), Boolean.valueOf(this.f2016b), this.f2017c, null);
    }
}
