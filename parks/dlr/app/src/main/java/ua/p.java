package ua;

import android.database.Cursor;
import androidx.coroutines.f0;
import androidx.coroutines.r0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class p implements o {
    private final f0 a;
    private final androidx.coroutines.k<n> b;

    class a extends androidx.coroutines.k<n> {
        a(f0 f0Var) {
            super(f0Var);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.coroutines.k
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(r9.g gVar, n nVar) {
            gVar.N(1, nVar.getName());
            gVar.N(2, nVar.getWorkSpecId());
        }

        @Override // androidx.coroutines.v0
        protected String createQuery() {
            return "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)";
        }
    }

    public p(f0 f0Var) {
        this.a = f0Var;
        this.b = new a(f0Var);
    }

    public static List<Class<?>> c() {
        return Collections.EMPTY_LIST;
    }

    @Override // ua.o
    public List<String> a(String str) {
        r0 r0VarA = r0.a("SELECT name FROM workname WHERE work_spec_id=?", 1);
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

    @Override // ua.o
    public void b(n nVar) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.insert(nVar);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }
}
