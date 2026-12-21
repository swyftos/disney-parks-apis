package p264u2;

import p251t2.d;
import p251t2.h;

/* JADX INFO: compiled from: Mask.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f54879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f54880b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f54881c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f54882d;

    /* JADX INFO: compiled from: Mask.java */
    public enum a {
        MASK_MODE_ADD,
        MASK_MODE_SUBTRACT,
        MASK_MODE_INTERSECT,
        MASK_MODE_NONE
    }

    public g(a aVar, h hVar, d dVar, boolean z10) {
        this.f54879a = aVar;
        this.f54880b = hVar;
        this.f54881c = dVar;
        this.f54882d = z10;
    }

    public a a() {
        return this.f54879a;
    }

    public h b() {
        return this.f54880b;
    }

    public d c() {
        return this.f54881c;
    }

    public boolean d() {
        return this.f54882d;
    }
}
