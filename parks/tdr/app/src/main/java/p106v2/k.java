package p106v2;

import com.airbnb.lottie.a;
import p082q2.c;
import p082q2.p;
import p101u2.b;
import p101u2.l;

/* JADX INFO: compiled from: Repeater.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class k implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f20338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f20339b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f20340c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final l f20341d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f20342e;

    public k(String str, b bVar, b bVar2, l lVar, boolean z4) {
        this.f20338a = str;
        this.f20339b = bVar;
        this.f20340c = bVar2;
        this.f20341d = lVar;
        this.f20342e = z4;
    }

    @Override // p106v2.b
    public c a(a aVar, p110w2.a aVar2) {
        return new p(aVar, aVar2, this);
    }

    public b b() {
        return this.f20339b;
    }

    public String c() {
        return this.f20338a;
    }

    public b d() {
        return this.f20340c;
    }

    public l e() {
        return this.f20341d;
    }

    public boolean f() {
        return this.f20342e;
    }
}
