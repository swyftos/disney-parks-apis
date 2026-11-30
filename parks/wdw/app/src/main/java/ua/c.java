package ua;

import android.database.Cursor;
import androidx.coroutines.f0;
import androidx.coroutines.r0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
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
            gVar.P(1, aVar.getWorkSpecId());
            gVar.P(2, aVar.getPrerequisiteId());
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
        r0VarA.P(1, str);
        this.a.assertNotSuspendingTransaction();
        Cursor cursorI = m9.c.i(this.a, r0VarA, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorI.getCount());
            while (cursorI.moveToNext()) {
                arrayList.add(cursorI.getString(0));
            }
            cursorI.close();
            r0VarA.release();
            return arrayList;
        } catch (Throwable th2) {
            cursorI.close();
            r0VarA.release();
            throw th2;
        }
    }

    @Override // ua.b
    public boolean b(String str) {
        r0 r0VarA = r0.a("SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)", 1);
        r0VarA.P(1, str);
        this.a.assertNotSuspendingTransaction();
        boolean z = false;
        Cursor cursorI = m9.c.i(this.a, r0VarA, false, null);
        try {
            if (cursorI.moveToFirst()) {
                z = cursorI.getInt(0) != 0;
            }
            return z;
        } finally {
            cursorI.close();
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
        r0VarA.P(1, str);
        this.a.assertNotSuspendingTransaction();
        boolean z = false;
        Cursor cursorI = m9.c.i(this.a, r0VarA, false, null);
        try {
            if (cursorI.moveToFirst()) {
                z = cursorI.getInt(0) != 0;
            }
            return z;
        } finally {
            cursorI.close();
            r0VarA.release();
        }
    }
}
