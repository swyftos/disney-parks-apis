package p264u2;

import android.graphics.Path;
import com.airbnb.lottie.a;
import p199p2.h;
import p251t2.b;
import p251t2.c;
import p251t2.f;

/* JADX INFO: compiled from: GradientFill.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class d implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f54853a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Path.FillType f54854b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f54855c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p251t2.d f54856d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final f f54857e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final f f54858f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f54859g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final b f54860h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final b f54861i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f54862j;

    public d(String str, f fVar, Path.FillType fillType, c cVar, p251t2.d dVar, f fVar2, f fVar3, b bVar, b bVar2, boolean z10) {
        this.f54853a = fVar;
        this.f54854b = fillType;
        this.f54855c = cVar;
        this.f54856d = dVar;
        this.f54857e = fVar2;
        this.f54858f = fVar3;
        this.f54859g = str;
        this.f54860h = bVar;
        this.f54861i = bVar2;
        this.f54862j = z10;
    }

    @Override // p264u2.b
    public p199p2.c a(a aVar, p277v2.a aVar2) {
        return new h(aVar, aVar2, this);
    }

    public f b() {
        return this.f54858f;
    }

    public Path.FillType c() {
        return this.f54854b;
    }

    public c d() {
        return this.f54855c;
    }

    public f e() {
        return this.f54853a;
    }

    public String f() {
        return this.f54859g;
    }

    public p251t2.d g() {
        return this.f54856d;
    }

    public f h() {
        return this.f54857e;
    }

    public boolean i() {
        return this.f54862j;
    }
}
