package na;

import android.database.Cursor;
import androidx.coroutines.f0;
import androidx.coroutines.r0;
import androidx.coroutines.v0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class c0 implements b0 {
    private final f0 a;
    private final androidx.coroutines.k<a0> b;
    private final v0 c;

    class a extends androidx.coroutines.k<a0> {
        a(f0 f0Var) {
            super(f0Var);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.coroutines.k
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(k9.g gVar, a0 a0Var) {
            gVar.L(1, a0Var.getTag());
            gVar.L(2, a0Var.getWorkSpecId());
        }

        @Override // androidx.coroutines.v0
        protected String createQuery() {
            return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
        }
    }

    class b extends v0 {
        b(f0 f0Var) {
            super(f0Var);
        }

        @Override // androidx.coroutines.v0
        public String createQuery() {
            return "DELETE FROM worktag WHERE work_spec_id=?";
        }
    }

    public c0(f0 f0Var) {
        this.a = f0Var;
        this.b = new a(f0Var);
        this.c = new b(f0Var);
    }

    public static List<Class<?>> e() {
        return Collections.EMPTY_LIST;
    }

    @Override // na.b0
    public void a(a0 a0Var) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.insert(a0Var);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // na.b0
    public void b(String str) {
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

    @Override // na.b0
    public List<String> d(String str) {
        r0 r0VarF = r0.f("SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?", 1);
        r0VarF.L(1, str);
        this.a.assertNotSuspendingTransaction();
        Cursor cursorG = f9.c.g(this.a, r0VarF, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorG.getCount());
            while (cursorG.moveToNext()) {
                arrayList.add(cursorG.getString(0));
            }
            cursorG.close();
            r0VarF.release();
            return arrayList;
        } catch (Throwable th2) {
            cursorG.close();
            r0VarF.release();
            throw th2;
        }
    }
}
