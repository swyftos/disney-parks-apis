package p264u2;

import com.airbnb.lottie.a;
import p199p2.c;
import p199p2.q;
import p251t2.h;

/* JADX INFO: compiled from: ShapePath.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class o implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f54933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f54934b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h f54935c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f54936d;

    public o(String str, int i10, h hVar, boolean z10) {
        this.f54933a = str;
        this.f54934b = i10;
        this.f54935c = hVar;
        this.f54936d = z10;
    }

    @Override // p264u2.b
    public c a(a aVar, p277v2.a aVar2) {
        return new q(aVar, aVar2, this);
    }

    public String b() {
        return this.f54933a;
    }

    public h c() {
        return this.f54935c;
    }

    public boolean d() {
        return this.f54936d;
    }

    public String toString() {
        return "ShapePath{name=" + this.f54933a + ", index=" + this.f54934b + '}';
    }
}
