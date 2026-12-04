package p106v2;

import android.graphics.Path;
import com.airbnb.lottie.a;
import p082q2.h;
import p101u2.b;
import p101u2.c;
import p101u2.f;

/* JADX INFO: compiled from: GradientFill.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class d implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f20275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Path.FillType f20276b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f20277c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p101u2.d f20278d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final f f20279e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final f f20280f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f20281g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final b f20282h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final b f20283i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f20284j;

    public d(String str, f fVar, Path.FillType fillType, c cVar, p101u2.d dVar, f fVar2, f fVar3, b bVar, b bVar2, boolean z4) {
        this.f20275a = fVar;
        this.f20276b = fillType;
        this.f20277c = cVar;
        this.f20278d = dVar;
        this.f20279e = fVar2;
        this.f20280f = fVar3;
        this.f20281g = str;
        this.f20282h = bVar;
        this.f20283i = bVar2;
        this.f20284j = z4;
    }

    @Override // p106v2.b
    public p082q2.c a(a aVar, p110w2.a aVar2) {
        return new h(aVar, aVar2, this);
    }

    public f b() {
        return this.f20280f;
    }

    public Path.FillType c() {
        return this.f20276b;
    }

    public c d() {
        return this.f20277c;
    }

    public f e() {
        return this.f20275a;
    }

    public String f() {
        return this.f20281g;
    }

    public p101u2.d g() {
        return this.f20278d;
    }

    public f h() {
        return this.f20279e;
    }

    public boolean i() {
        return this.f20284j;
    }
}
