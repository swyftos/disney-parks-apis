package p059l2;

import androidx.room.f;
import androidx.room.m;

/* JADX INFO: compiled from: WorkProgressDao_Impl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class o implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f18066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.room.b<m> f18067b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m f18068c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final m f18069d;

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
        public void g(T1.f fVar, m mVar) throws Throwable {
            String str = mVar.f18064a;
            if (str == null) {
                fVar.O0(1);
            } else {
                fVar.k0(1, str);
            }
            byte[] bArrM = androidx.work.b.m(mVar.f18065b);
            if (bArrM == null) {
                fVar.O0(2);
            } else {
                fVar.v0(2, bArrM);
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
        this.f18066a = fVar;
        this.f18067b = new a(fVar);
        this.f18068c = new b(fVar);
        this.f18069d = new c(fVar);
    }

    @Override // p059l2.n
    public void a() {
        this.f18066a.b();
        T1.f fVarA = this.f18069d.a();
        this.f18066a.c();
        try {
            fVarA.t();
            this.f18066a.t();
        } finally {
            this.f18066a.g();
            this.f18069d.f(fVarA);
        }
    }

    @Override // p059l2.n
    public void delete(String str) {
        this.f18066a.b();
        T1.f fVarA = this.f18068c.a();
        if (str == null) {
            fVarA.O0(1);
        } else {
            fVarA.k0(1, str);
        }
        this.f18066a.c();
        try {
            fVarA.t();
            this.f18066a.t();
        } finally {
            this.f18066a.g();
            this.f18068c.f(fVarA);
        }
    }
}
