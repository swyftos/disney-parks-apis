package K;

import p112x.EnumC1450k;
import p112x.EnumC1451l;
import p112x.EnumC1452m;
import p112x.EnumC1453n;
import p112x.EnumC1454o;
import p112x.EnumC1455p;
import p112x.EnumC1456q;
import p112x.r;
import p112x.w0;

/* JADX INFO: compiled from: VirtualCameraCaptureResult.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class j implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r f1524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final w0 f1525b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f1526c;

    public j(w0 w0Var, r rVar) {
        this(rVar, w0Var, -1L);
    }

    @Override // p112x.r
    public w0 b() {
        return this.f1525b;
    }

    @Override // p112x.r
    public long c() {
        r rVar = this.f1524a;
        if (rVar != null) {
            return rVar.c();
        }
        long j5 = this.f1526c;
        if (j5 != -1) {
            return j5;
        }
        throw new IllegalStateException("No timestamp is available.");
    }

    @Override // p112x.r
    public EnumC1456q d() {
        r rVar = this.f1524a;
        return rVar != null ? rVar.d() : EnumC1456q.UNKNOWN;
    }

    @Override // p112x.r
    public EnumC1454o e() {
        r rVar = this.f1524a;
        return rVar != null ? rVar.e() : EnumC1454o.UNKNOWN;
    }

    @Override // p112x.r
    public EnumC1450k g() {
        r rVar = this.f1524a;
        return rVar != null ? rVar.g() : EnumC1450k.UNKNOWN;
    }

    @Override // p112x.r
    public EnumC1453n h() {
        r rVar = this.f1524a;
        return rVar != null ? rVar.h() : EnumC1453n.UNKNOWN;
    }

    @Override // p112x.r
    public EnumC1455p i() {
        r rVar = this.f1524a;
        return rVar != null ? rVar.i() : EnumC1455p.UNKNOWN;
    }

    @Override // p112x.r
    public EnumC1452m j() {
        r rVar = this.f1524a;
        return rVar != null ? rVar.j() : EnumC1452m.UNKNOWN;
    }

    @Override // p112x.r
    public EnumC1451l k() {
        r rVar = this.f1524a;
        return rVar != null ? rVar.k() : EnumC1451l.UNKNOWN;
    }

    public j(w0 w0Var, long j5) {
        this(null, w0Var, j5);
    }

    private j(r rVar, w0 w0Var, long j5) {
        this.f1524a = rVar;
        this.f1525b = w0Var;
        this.f1526c = j5;
    }
}
