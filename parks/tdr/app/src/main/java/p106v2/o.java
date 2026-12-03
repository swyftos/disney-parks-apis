package p106v2;

import com.airbnb.lottie.a;
import p082q2.c;
import p082q2.q;
import p101u2.h;

/* JADX INFO: compiled from: ShapePath.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class o implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f20355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f20356b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h f20357c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f20358d;

    public o(String str, int i5, h hVar, boolean z4) {
        this.f20355a = str;
        this.f20356b = i5;
        this.f20357c = hVar;
        this.f20358d = z4;
    }

    @Override // p106v2.b
    public c a(a aVar, p110w2.a aVar2) {
        return new q(aVar, aVar2, this);
    }

    public String b() {
        return this.f20355a;
    }

    public h c() {
        return this.f20357c;
    }

    public boolean d() {
        return this.f20358d;
    }

    public String toString() {
        return "ShapePath{name=" + this.f20355a + ", index=" + this.f20356b + '}';
    }
}
