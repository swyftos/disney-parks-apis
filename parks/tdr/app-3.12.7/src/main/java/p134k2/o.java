package p134k2;

import androidx.room.f;
import androidx.room.m;

/* JADX INFO: compiled from: WorkProgressDao_Impl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class o implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f47028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.room.b<m> f47029b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m f47030c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final m f47031d;

    /* JADX INFO: compiled from: WorkProgressDao_Impl.java */
    class a extends androidx.room.b<m> {
        a(f fVar) {
            super(fVar);
        }

        @Override // androidx.room.m
        public String d() {
            return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
        }

        @Override // androidx.room.b
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void g(S1.f fVar, m mVar) throws Throwable {
            String str = mVar.f47026a;
            if (str == null) {
                fVar.O0(1);
            } else {
                fVar.n0(1, str);
            }
            byte[] bArrM = androidx.work.b.m(mVar.f47027b);
            if (bArrM == null) {
                fVar.O0(2);
            } else {
                fVar.x0(2, bArrM);
            }
        }
    }

    /* JADX INFO: compiled from: WorkProgressDao_Impl.java */
    class b extends m {
        b(f fVar) {
            super(fVar);
        }

        @Override // androidx.room.m
        public String d() {
            return "DELETE from WorkProgress where work_spec_id=?";
        }
    }

    /* JADX INFO: compiled from: WorkProgressDao_Impl.java */
    class c extends m {
        c(f fVar) {
            super(fVar);
        }

        @Override // androidx.room.m
        public String d() {
            return "DELETE FROM WorkProgress";
        }
    }

    public o(f fVar) {
        this.f47028a = fVar;
        this.f47029b = new a(fVar);
        this.f47030c = new b(fVar);
        this.f47031d = new c(fVar);
    }

    @Override // p134k2.n
    public void a() {
        this.f47028a.b();
        S1.f fVarA = this.f47031d.a();
        this.f47028a.c();
        try {
            fVarA.u();
            this.f47028a.t();
        } finally {
            this.f47028a.g();
            this.f47031d.f(fVarA);
        }
    }

    @Override // p134k2.n
    public void delete(String str) {
        this.f47028a.b();
        S1.f fVarA = this.f47030c.a();
        if (str == null) {
            fVarA.O0(1);
        } else {
            fVarA.n0(1, str);
        }
        this.f47028a.c();
        try {
            fVarA.u();
            this.f47028a.t();
        } finally {
            this.f47028a.g();
            this.f47030c.f(fVarA);
        }
    }
}
