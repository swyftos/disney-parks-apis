package ua;

import android.database.Cursor;
import androidx.coroutines.f0;
import androidx.coroutines.r0;
import androidx.coroutines.v0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class k implements j {
    private final f0 a;
    private final androidx.coroutines.k<SystemIdInfo> b;
    private final v0 c;
    private final v0 d;

    class a extends androidx.coroutines.k<SystemIdInfo> {
        a(f0 f0Var) {
            super(f0Var);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.coroutines.k
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(r9.g gVar, SystemIdInfo systemIdInfo) {
            gVar.N(1, systemIdInfo.workSpecId);
            gVar.f(2, systemIdInfo.getGeneration());
            gVar.f(3, systemIdInfo.systemId);
        }

        @Override // androidx.coroutines.v0
        protected String createQuery() {
            return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`generation`,`system_id`) VALUES (?,?,?)";
        }
    }

    class b extends v0 {
        b(f0 f0Var) {
            super(f0Var);
        }

        @Override // androidx.coroutines.v0
        public String createQuery() {
            return "DELETE FROM SystemIdInfo where work_spec_id=? AND generation=?";
        }
    }

    class c extends v0 {
        c(f0 f0Var) {
            super(f0Var);
        }

        @Override // androidx.coroutines.v0
        public String createQuery() {
            return "DELETE FROM SystemIdInfo where work_spec_id=?";
        }
    }

    public k(f0 f0Var) {
        this.a = f0Var;
        this.b = new a(f0Var);
        this.c = new b(f0Var);
        this.d = new c(f0Var);
    }

    public static List<Class<?>> h() {
        return Collections.EMPTY_LIST;
    }

    @Override // ua.j
    public SystemIdInfo a(String str, int i) {
        r0 r0VarA = r0.a("SELECT * FROM SystemIdInfo WHERE work_spec_id=? AND generation=?", 2);
        r0VarA.N(1, str);
        r0VarA.f(2, i);
        this.a.assertNotSuspendingTransaction();
        Cursor cursorH = m9.c.h(this.a, r0VarA, false, null);
        try {
            return cursorH.moveToFirst() ? new SystemIdInfo(cursorH.getString(m9.b.d(cursorH, "work_spec_id")), cursorH.getInt(m9.b.d(cursorH, "generation")), cursorH.getInt(m9.b.d(cursorH, "system_id"))) : null;
        } finally {
            cursorH.close();
            r0VarA.release();
        }
    }

    @Override // ua.j
    public List<String> d() {
        r0 r0VarA = r0.a("SELECT DISTINCT work_spec_id FROM SystemIdInfo", 0);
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

    @Override // ua.j
    public void e(SystemIdInfo systemIdInfo) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.insert(systemIdInfo);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // ua.j
    public void f(String str, int i) {
        this.a.assertNotSuspendingTransaction();
        r9.g gVarAcquire = this.c.acquire();
        gVarAcquire.N(1, str);
        gVarAcquire.f(2, i);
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

    @Override // ua.j
    public void g(String str) {
        this.a.assertNotSuspendingTransaction();
        r9.g gVarAcquire = this.d.acquire();
        gVarAcquire.N(1, str);
        try {
            this.a.beginTransaction();
            try {
                gVarAcquire.v();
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
