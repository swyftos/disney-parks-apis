package A1;

import java.util.List;
import p267u5.AbstractC5173t;

/* JADX INFO: compiled from: CuesWithTiming.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC5173t<L0.a> f54a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f55b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f56c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f57d;

    public e(List<L0.a> list, long j10, long j11) {
        this.f54a = AbstractC5173t.v(list);
        this.f55b = j10;
        this.f56c = j11;
        long j12 = -9223372036854775807L;
        if (j10 != -9223372036854775807L && j11 != -9223372036854775807L) {
            j12 = j10 + j11;
        }
        this.f57d = j12;
    }
}
