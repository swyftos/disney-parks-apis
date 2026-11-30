package ua;

import android.database.Cursor;
import androidx.coroutines.f0;
import androidx.coroutines.r0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class c implements b {
    private final f0 a;
    private final androidx.coroutines.k<ua.a> b;

    class a extends androidx.coroutines.k<ua.a> {
        a(f0 f0Var) {
            super(f0Var);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.coroutines.k
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(r9.g gVar, ua.a aVar) {
            gVar.N(1, aVar.getWorkSpecId());
            gVar.N(2, aVar.getPrerequisiteId());
        }

        @Override // androidx.coroutines.v0
        protected String createQuery() {
            return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
        }
    }

    public c(f0 f0Var) {
        this.a = f0Var;
        this.b = new a(f0Var);
    }

    public static List<Class<?>> e() {
        return Collections.EMPTY_LIST;
    }

    @Override // ua.b
    public List<String> a(String str) {
        r0 r0VarA = r0.a("SELECT work_spec_id FROM dependency WHERE prerequisite_id=?", 1);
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

    @Override // ua.b
    public boolean b(String str) {
        r0 r0VarA = r0.a("SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)", 1);
        r0VarA.N(1, str);
        this.a.assertNotSuspendingTransaction();
        boolean z = false;
        Cursor cursorH = m9.c.h(this.a, r0VarA, false, null);
        try {
            if (cursorH.moveToFirst()) {
                z = cursorH.getInt(0) != 0;
            }
            return z;
        } finally {
            cursorH.close();
            r0VarA.release();
        }
    }

    @Override // ua.b
    public void c(ua.a aVar) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.insert(aVar);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // ua.b
    public boolean d(String str) {
        r0 r0VarA = r0.a("SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?", 1);
        r0VarA.N(1, str);
        this.a.assertNotSuspendingTransaction();
        boolean z = false;
        Cursor cursorH = m9.c.h(this.a, r0VarA, false, null);
        try {
            if (cursorH.moveToFirst()) {
                z = cursorH.getInt(0) != 0;
            }
            return z;
        } finally {
            cursorH.close();
            r0VarA.release();
        }
    }
}
