package na;

import androidx.coroutines.f0;
import androidx.coroutines.v0;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class s implements r {
    private final f0 a;
    private final androidx.coroutines.k<q> b;
    private final v0 c;
    private final v0 d;

    class a extends androidx.coroutines.k<q> {
        a(f0 f0Var) {
            super(f0Var);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.coroutines.k
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(k9.g gVar, q qVar) {
            gVar.L(1, qVar.getWorkSpecId());
            gVar.e(2, androidx.p000work.f.j(qVar.getProgress()));
        }

        @Override // androidx.coroutines.v0
        protected String createQuery() {
            return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
        }
    }

    class b extends v0 {
        b(f0 f0Var) {
            super(f0Var);
        }

        @Override // androidx.coroutines.v0
        public String createQuery() {
            return "DELETE from WorkProgress where work_spec_id=?";
        }
    }

    class c extends v0 {
        c(f0 f0Var) {
            super(f0Var);
        }

        @Override // androidx.coroutines.v0
        public String createQuery() {
            return "DELETE FROM WorkProgress";
        }
    }

    public s(f0 f0Var) {
        this.a = f0Var;
        this.b = new a(f0Var);
        this.c = new b(f0Var);
        this.d = new c(f0Var);
    }

    public static List<Class<?>> b() {
        return Collections.EMPTY_LIST;
    }

    @Override // na.r
    public void a(q qVar) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.insert(qVar);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // na.r
    public void delete(String str) {
        this.a.assertNotSuspendingTransaction();
        k9.g gVarAcquire = this.c.acquire();
        gVarAcquire.L(1, str);
        try {
            this.a.beginTransaction();
            try {
                gVarAcquire.r();
                this.a.setTransactionSuccessful();
                this.a.endTransaction();
                this.c.release(gVarAcquire);
            } catch (Throwable th2) {
                this.a.endTransaction();
                throw th2;
            }
        } catch (Throwable th3) {
            this.c.release(gVarAcquire);
            throw th3;
        }
    }

    @Override // na.r
    public void deleteAll() {
        this.a.assertNotSuspendingTransaction();
        k9.g gVarAcquire = this.d.acquire();
        try {
            this.a.beginTransaction();
            try {
                gVarAcquire.r();
                this.a.setTransactionSuccessful();
                this.a.endTransaction();
                this.d.release(gVarAcquire);
            } catch (Throwable th2) {
                this.a.endTransaction();
                throw th2;
            }
        } catch (Throwable th3) {
            this.d.release(gVarAcquire);
            throw th3;
        }
    }
}
