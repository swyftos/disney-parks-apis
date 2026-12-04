package p106v2;

import p101u2.d;
import p101u2.h;

/* JADX INFO: compiled from: Mask.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f20301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f20302b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f20303c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f20304d;

    /* JADX INFO: compiled from: Mask.java */
    public enum a {
        MASK_MODE_ADD,
        MASK_MODE_SUBTRACT,
        MASK_MODE_INTERSECT,
        MASK_MODE_NONE
    }

    public g(a aVar, h hVar, d dVar, boolean z4) {
        this.f20301a = aVar;
        this.f20302b = hVar;
        this.f20303c = dVar;
        this.f20304d = z4;
    }

    public a a() {
        return this.f20301a;
    }

    public h b() {
        return this.f20302b;
    }

    public d c() {
        return this.f20303c;
    }

    public boolean d() {
        return this.f20304d;
    }
}
