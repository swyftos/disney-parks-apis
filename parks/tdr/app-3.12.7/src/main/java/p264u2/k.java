package p264u2;

import com.airbnb.lottie.a;
import p199p2.c;
import p199p2.p;
import p251t2.b;
import p251t2.l;

/* JADX INFO: compiled from: Repeater.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class k implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f54916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f54917b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f54918c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final l f54919d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f54920e;

    public k(String str, b bVar, b bVar2, l lVar, boolean z10) {
        this.f54916a = str;
        this.f54917b = bVar;
        this.f54918c = bVar2;
        this.f54919d = lVar;
        this.f54920e = z10;
    }

    @Override // p264u2.b
    public c a(a aVar, p277v2.a aVar2) {
        return new p(aVar, aVar2, this);
    }

    public b b() {
        return this.f54917b;
    }

    public String c() {
        return this.f54916a;
    }

    public b d() {
        return this.f54918c;
    }

    public l e() {
        return this.f54919d;
    }

    public boolean f() {
        return this.f54920e;
    }
}
