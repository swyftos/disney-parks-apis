package na;

import android.database.Cursor;
import androidx.coroutines.f0;
import androidx.coroutines.r0;
import androidx.coroutines.v0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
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
        public void bind(k9.g gVar, SystemIdInfo systemIdInfo) {
            gVar.L(1, systemIdInfo.workSpecId);
            gVar.d(2, systemIdInfo.getGeneration());
            gVar.d(3, systemIdInfo.systemId);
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

    @Override // na.j
    public void a(SystemIdInfo systemIdInfo) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.insert(systemIdInfo);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // na.j
    public SystemIdInfo c(String str, int i) {
        r0 r0VarF = r0.f("SELECT * FROM SystemIdInfo WHERE work_spec_id=? AND generation=?", 2);
        r0VarF.L(1, str);
        r0VarF.d(2, i);
        this.a.assertNotSuspendingTransaction();
        Cursor cursorG = f9.c.g(this.a, r0VarF, false, null);
        try {
            return cursorG.moveToFirst() ? new SystemIdInfo(cursorG.getString(f9.b.d(cursorG, "work_spec_id")), cursorG.getInt(f9.b.d(cursorG, "generation")), cursorG.getInt(f9.b.d(cursorG, "system_id"))) : null;
        } finally {
            cursorG.close();
            r0VarF.release();
        }
    }

    @Override // na.j
    public List<String> e() {
        r0 r0VarF = r0.f("SELECT DISTINCT work_spec_id FROM SystemIdInfo", 0);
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

    @Override // na.j
    public void f(String str, int i) {
        this.a.assertNotSuspendingTransaction();
        k9.g gVarAcquire = this.c.acquire();
        gVarAcquire.L(1, str);
        gVarAcquire.d(2, i);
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

    @Override // na.j
    public void g(String str) {
        this.a.assertNotSuspendingTransaction();
        k9.g gVarAcquire = this.d.acquire();
        gVarAcquire.L(1, str);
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
