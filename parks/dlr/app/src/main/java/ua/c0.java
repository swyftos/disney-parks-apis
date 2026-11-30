package ua;

import android.database.Cursor;
import androidx.coroutines.f0;
import androidx.coroutines.r0;
import androidx.coroutines.v0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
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
        public void bind(r9.g gVar, a0 a0Var) {
            gVar.N(1, a0Var.getTag());
            gVar.N(2, a0Var.getWorkSpecId());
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

    @Override // ua.b0
    public void a(String str) {
        this.a.assertNotSuspendingTransaction();
        r9.g gVarAcquire = this.c.acquire();
        gVarAcquire.N(1, str);
        try {
            this.a.beginTransaction();
            try {
                gVarAcquire.v();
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

    @Override // ua.b0
    public void c(a0 a0Var) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.insert(a0Var);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // ua.b0
    public List<String> d(String str) {
        r0 r0VarA = r0.a("SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?", 1);
        r0VarA.N(1, str);
        this.a.assertNotSuspendingTransaction();
        Cursor cursorH = m9.c.h(this.a, r0VarA, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorH.getCount());
            while (cursorH.moveToNext()) {
                arrayList.add(cursorH.getString(0));
            }
            cursorH.close();
            r0VarA.release();
            return arrayList;
        } catch (Throwable th2) {
            cursorH.close();
            r0VarA.release();
            throw th2;
        }
    }
}
