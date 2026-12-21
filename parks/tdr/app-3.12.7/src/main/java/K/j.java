package K;

import p300x.EnumC5663k;
import p300x.EnumC5664l;
import p300x.EnumC5665m;
import p300x.EnumC5666n;
import p300x.EnumC5667o;
import p300x.EnumC5668p;
import p300x.EnumC5669q;
import p300x.r;
import p300x.w0;

/* JADX INFO: compiled from: VirtualCameraCaptureResult.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class j implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r f4406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final w0 f4407b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f4408c;

    public j(w0 w0Var, r rVar) {
        this(rVar, w0Var, -1L);
    }

    @Override // p300x.r
    public w0 b() {
        return this.f4407b;
    }

    @Override // p300x.r
    public long c() {
        r rVar = this.f4406a;
        if (rVar != null) {
            return rVar.c();
        }
        long j10 = this.f4408c;
        if (j10 != -1) {
            return j10;
        }
        throw new IllegalStateException("No timestamp is available.");
    }

    @Override // p300x.r
    public EnumC5669q d() {
        r rVar = this.f4406a;
        return rVar != null ? rVar.d() : EnumC5669q.UNKNOWN;
    }

    @Override // p300x.r
    public EnumC5667o e() {
        r rVar = this.f4406a;
        return rVar != null ? rVar.e() : EnumC5667o.UNKNOWN;
    }

    @Override // p300x.r
    public EnumC5663k g() {
        r rVar = this.f4406a;
        return rVar != null ? rVar.g() : EnumC5663k.UNKNOWN;
    }

    @Override // p300x.r
    public EnumC5666n h() {
        r rVar = this.f4406a;
        return rVar != null ? rVar.h() : EnumC5666n.UNKNOWN;
    }

    @Override // p300x.r
    public EnumC5668p i() {
        r rVar = this.f4406a;
        return rVar != null ? rVar.i() : EnumC5668p.UNKNOWN;
    }

    @Override // p300x.r
    public EnumC5665m j() {
        r rVar = this.f4406a;
        return rVar != null ? rVar.j() : EnumC5665m.UNKNOWN;
    }

    @Override // p300x.r
    public EnumC5664l k() {
        r rVar = this.f4406a;
        return rVar != null ? rVar.k() : EnumC5664l.UNKNOWN;
    }

    public j(w0 w0Var, long j10) {
        this(null, w0Var, j10);
    }

    private j(r rVar, w0 w0Var, long j10) {
        this.f4406a = rVar;
        this.f4407b = w0Var;
        this.f4408c = j10;
    }
}
