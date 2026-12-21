package p264u2;

import p199p2.c;
import p199p2.s;
import p251t2.b;

/* JADX INFO: compiled from: ShapeTrimPath.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class q implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f54957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f54958b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f54959c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f54960d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b f54961e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f54962f;

    /* JADX INFO: compiled from: ShapeTrimPath.java */
    public enum a {
        SIMULTANEOUSLY,
        INDIVIDUALLY;

        public static a a(int i10) {
            if (i10 == 1) {
                return SIMULTANEOUSLY;
            }
            if (i10 == 2) {
                return INDIVIDUALLY;
            }
            throw new IllegalArgumentException("Unknown trim path type " + i10);
        }
    }

    public q(String str, a aVar, b bVar, b bVar2, b bVar3, boolean z10) {
        this.f54957a = str;
        this.f54958b = aVar;
        this.f54959c = bVar;
        this.f54960d = bVar2;
        this.f54961e = bVar3;
        this.f54962f = z10;
    }

    @Override // p264u2.b
    public c a(com.airbnb.lottie.a aVar, p277v2.a aVar2) {
        return new s(aVar2, this);
    }

    public b b() {
        return this.f54960d;
    }

    public String c() {
        return this.f54957a;
    }

    public b d() {
        return this.f54961e;
    }

    public b e() {
        return this.f54959c;
    }

    public a f() {
        return this.f54958b;
    }

    public boolean g() {
        return this.f54962f;
    }

    public String toString() {
        return "Trim Path: {start: " + this.f54959c + ", end: " + this.f54960d + ", offset: " + this.f54961e + "}";
    }
}
