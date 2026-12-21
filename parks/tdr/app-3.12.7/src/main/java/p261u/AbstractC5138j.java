package p261u;

import G.S;
import G.Z;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import p146l0.a;

/* JADX INFO: renamed from: u.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraEffect.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class AbstractC5138j {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final List<Integer> f54696h = Arrays.asList(1, 2, 3, 7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f54697a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f54698b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f54699c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Executor f54700d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d0 f54701e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final K f54702f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final a<Throwable> f54703g;

    public S a() {
        return new Z(this);
    }

    public a<Throwable> b() {
        return this.f54703g;
    }

    public Executor c() {
        return this.f54700d;
    }

    public K d() {
        return this.f54702f;
    }

    public int e() {
        return this.f54698b;
    }

    public d0 f() {
        return this.f54701e;
    }

    public int g() {
        return this.f54697a;
    }

    public int h() {
        return this.f54699c;
    }
}
